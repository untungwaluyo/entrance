package com.facebook.stetho.dumpapp;

import com.facebook.stetho.common.LogUtil;
import com.facebook.stetho.common.Utf8Charset;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.Charset;

class Framer {
    public static final byte ENTER_FRAME_PREFIX = 33;
    public static final byte EXIT_FRAME_PREFIX = 120;
    public static final byte STDERR_FRAME_PREFIX = 50;
    public static final byte STDIN_FRAME_PREFIX = 45;
    public static final byte STDIN_REQUEST_FRAME_PREFIX = 95;
    public static final byte STDOUT_FRAME_PREFIX = 49;
    private static final String TAG = "FramingSocket";
    /* access modifiers changed from: private */
    public final DataInputStream mInput;
    /* access modifiers changed from: private */
    public final DataOutputStream mMultiplexedOutputStream;
    private final PrintStream mStderr = new PrintStream(new FramingOutputStream(STDERR_FRAME_PREFIX));
    private final InputStream mStdin = new FramingInputStream();
    private final PrintStream mStdout = new PrintStream(new BufferedOutputStream(new FramingOutputStream(STDOUT_FRAME_PREFIX)));

    public static class ClosedHelper {
        private volatile boolean mClosed;

        private ClosedHelper() {
        }

        public void close() {
            this.mClosed = true;
        }

        public void throwIfClosed() {
            if (this.mClosed) {
                throw new IOException("Stream is closed");
            }
        }
    }

    public Framer(InputStream inputStream, OutputStream outputStream) {
        this.mInput = new DataInputStream(inputStream);
        this.mMultiplexedOutputStream = new DataOutputStream(outputStream);
    }

    private static <T extends Throwable> T handleSuppression(T t2, T t4) {
        if (t2 == null) {
            return t4;
        }
        LogUtil.i(TAG, t4, "Suppressed while handling " + t2);
        return t2;
    }

    public PrintStream getStderr() {
        return this.mStderr;
    }

    public InputStream getStdin() {
        return this.mStdin;
    }

    public PrintStream getStdout() {
        return this.mStdout;
    }

    public byte readFrameType() {
        return this.mInput.readByte();
    }

    public int readInt() {
        return this.mInput.readInt();
    }

    public String readString() {
        byte[] bArr = new byte[this.mInput.readUnsignedShort()];
        this.mInput.readFully(bArr);
        return new String(bArr, Charset.forName(Utf8Charset.NAME));
    }

    public void writeBlob(byte[] bArr, int i6, int i9) {
        this.mMultiplexedOutputStream.write(bArr, i6, i9);
    }

    public void writeExitCode(int i6) {
        this.mStdout.flush();
        this.mStderr.flush();
        writeIntFrame(EXIT_FRAME_PREFIX, i6);
    }

    public void writeIntFrame(byte b9, int i6) {
        this.mMultiplexedOutputStream.write(b9);
        this.mMultiplexedOutputStream.writeInt(i6);
    }

    public class FramingInputStream extends InputStream {
        private final ClosedHelper mClosedHelper;

        private FramingInputStream() {
            this.mClosedHelper = new ClosedHelper();
        }

        public void close() {
            this.mClosedHelper.close();
        }

        public int read() {
            byte[] bArr = new byte[1];
            if (read(bArr) == 0) {
                return -1;
            }
            return bArr[0];
        }

        public long skip(long j) {
            long j5;
            byte[] bArr = new byte[((int) Math.min(j, 2048))];
            synchronized (Framer.this) {
                j5 = 0;
                while (true) {
                    if (j5 >= j) {
                        break;
                    }
                    try {
                        int read = read(bArr);
                        if (read < 0) {
                            break;
                        }
                        j5 += (long) read;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return j5;
        }

        public int read(byte[] bArr) {
            return read(bArr, 0, bArr.length);
        }

        public int read(byte[] bArr, int i6, int i9) {
            int readInt;
            this.mClosedHelper.throwIfClosed();
            synchronized (Framer.this) {
                try {
                    Framer.this.writeIntFrame(Framer.STDIN_REQUEST_FRAME_PREFIX, i9);
                    byte readFrameType = Framer.this.readFrameType();
                    if (readFrameType == 45) {
                        readInt = Framer.this.readInt();
                        if (readInt > 0) {
                            if (readInt <= i9) {
                                Framer.this.mInput.readFully(bArr, i6, readInt);
                            } else {
                                throw new DumpappFramingException("Expected at most " + i9 + " bytes, got: " + readInt);
                            }
                        }
                    } else {
                        throw new UnexpectedFrameException(Framer.STDIN_FRAME_PREFIX, readFrameType);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return readInt;
        }
    }

    public class FramingOutputStream extends OutputStream {
        private final ClosedHelper mClosedHelper = new ClosedHelper();
        private final byte mPrefix;

        public FramingOutputStream(byte b9) {
            this.mPrefix = b9;
        }

        public void close() {
            this.mClosedHelper.close();
        }

        public void write(byte[] bArr, int i6, int i9) {
            this.mClosedHelper.throwIfClosed();
            if (i9 > 0) {
                try {
                    synchronized (Framer.this) {
                        Framer.this.writeIntFrame(this.mPrefix, i9);
                        Framer.this.writeBlob(bArr, i6, i9);
                        Framer.this.mMultiplexedOutputStream.flush();
                    }
                } catch (IOException e9) {
                    throw new DumpappOutputBrokenException((Throwable) e9);
                }
            }
        }

        public void write(int i6) {
            write(new byte[]{(byte) i6}, 0, 1);
        }

        public void write(byte[] bArr) {
            write(bArr, 0, bArr.length);
        }
    }
}
