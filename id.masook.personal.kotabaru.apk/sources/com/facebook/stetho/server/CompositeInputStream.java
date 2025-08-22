package com.facebook.stetho.server;

import com.facebook.stetho.common.LogUtil;
import java.io.IOException;
import java.io.InputStream;

public class CompositeInputStream extends InputStream {
    private int mCurrentIndex;
    private final InputStream[] mStreams;

    public CompositeInputStream(InputStream[] inputStreamArr) {
        if (inputStreamArr == null || inputStreamArr.length < 2) {
            throw new IllegalArgumentException("Streams must be non-null and have more than 1 entry");
        }
        this.mStreams = inputStreamArr;
        this.mCurrentIndex = 0;
    }

    private void closeAll(int i6) {
        IOException iOException = null;
        int i9 = 0;
        while (true) {
            InputStream[] inputStreamArr = this.mStreams;
            if (i9 < inputStreamArr.length) {
                try {
                    inputStreamArr[i9].close();
                } catch (IOException e9) {
                    e = e9;
                    if (!(i9 == i6 || iOException == null)) {
                        e = iOException;
                    }
                    if (!(iOException == null || iOException == e)) {
                        LogUtil.w((Throwable) iOException, "Suppressing exception");
                    }
                    iOException = e;
                }
                i9++;
            } else {
                return;
            }
        }
    }

    private boolean tryMoveToNextStream() {
        int i6 = this.mCurrentIndex;
        if (i6 + 1 >= this.mStreams.length) {
            return false;
        }
        this.mCurrentIndex = i6 + 1;
        return true;
    }

    public int available() {
        return this.mStreams[this.mCurrentIndex].available();
    }

    public void close() {
        closeAll(this.mCurrentIndex);
    }

    public void mark(int i6) {
        throw new UnsupportedOperationException();
    }

    public boolean markSupported() {
        return false;
    }

    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public void reset() {
        throw new UnsupportedOperationException();
    }

    public long skip(long j) {
        int read = read(new byte[((int) j)]);
        if (read >= 0) {
            return (long) read;
        }
        return -1;
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public int read(byte[] r3, int r4, int r5) {
        /*
            r2 = this;
        L_0x0000:
            java.io.InputStream[] r0 = r2.mStreams
            int r1 = r2.mCurrentIndex
            r0 = r0[r1]
            int r0 = r0.read(r3, r4, r5)
            r1 = -1
            if (r0 != r1) goto L_0x0013
            boolean r1 = r2.tryMoveToNextStream()
            if (r1 != 0) goto L_0x0000
        L_0x0013:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.server.CompositeInputStream.read(byte[], int, int):int");
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public int read() {
        /*
            r2 = this;
        L_0x0000:
            java.io.InputStream[] r0 = r2.mStreams
            int r1 = r2.mCurrentIndex
            r0 = r0[r1]
            int r0 = r0.read()
            r1 = -1
            if (r0 != r1) goto L_0x0013
            boolean r1 = r2.tryMoveToNextStream()
            if (r1 != 0) goto L_0x0000
        L_0x0013:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.stetho.server.CompositeInputStream.read():int");
    }
}
