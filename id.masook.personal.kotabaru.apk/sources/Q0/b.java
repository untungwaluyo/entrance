package q0;

import A1.c;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

public class b extends InputStream implements DataInput {

    /* renamed from: e  reason: collision with root package name */
    public static final ByteOrder f22248e = ByteOrder.LITTLE_ENDIAN;

    /* renamed from: f  reason: collision with root package name */
    public static final ByteOrder f22249f = ByteOrder.BIG_ENDIAN;

    /* renamed from: a  reason: collision with root package name */
    public final DataInputStream f22250a;

    /* renamed from: b  reason: collision with root package name */
    public ByteOrder f22251b;

    /* renamed from: c  reason: collision with root package name */
    public int f22252c;

    /* renamed from: d  reason: collision with root package name */
    public byte[] f22253d;

    public b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
    }

    public final void a(int i6) {
        int i9 = 0;
        while (i9 < i6) {
            DataInputStream dataInputStream = this.f22250a;
            int i10 = i6 - i9;
            int skip = (int) dataInputStream.skip((long) i10);
            if (skip <= 0) {
                if (this.f22253d == null) {
                    this.f22253d = new byte[8192];
                }
                skip = dataInputStream.read(this.f22253d, 0, Math.min(8192, i10));
                if (skip == -1) {
                    throw new EOFException(c.g(i6, "Reached EOF while skipping ", " bytes."));
                }
            }
            i9 += skip;
        }
        this.f22252c += i9;
    }

    public final int available() {
        return this.f22250a.available();
    }

    public final void mark(int i6) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    public final int read() {
        this.f22252c++;
        return this.f22250a.read();
    }

    public final boolean readBoolean() {
        this.f22252c++;
        return this.f22250a.readBoolean();
    }

    public final byte readByte() {
        this.f22252c++;
        int read = this.f22250a.read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    public final char readChar() {
        this.f22252c += 2;
        return this.f22250a.readChar();
    }

    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public final void readFully(byte[] bArr, int i6, int i9) {
        this.f22252c += i9;
        this.f22250a.readFully(bArr, i6, i9);
    }

    public final int readInt() {
        this.f22252c += 4;
        DataInputStream dataInputStream = this.f22250a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        if ((read | read2 | read3 | read4) >= 0) {
            ByteOrder byteOrder = this.f22251b;
            if (byteOrder == f22248e) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == f22249f) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            throw new IOException("Invalid byte order: " + this.f22251b);
        }
        throw new EOFException();
    }

    public final String readLine() {
        return null;
    }

    public final long readLong() {
        this.f22252c += 8;
        DataInputStream dataInputStream = this.f22250a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        int read3 = dataInputStream.read();
        int read4 = dataInputStream.read();
        int read5 = dataInputStream.read();
        int read6 = dataInputStream.read();
        int read7 = dataInputStream.read();
        int read8 = dataInputStream.read();
        if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
            ByteOrder byteOrder = this.f22251b;
            if (byteOrder == f22248e) {
                return (((long) read8) << 56) + (((long) read7) << 48) + (((long) read6) << 40) + (((long) read5) << 32) + (((long) read4) << 24) + (((long) read3) << 16) + (((long) read2) << 8) + ((long) read);
            }
            int i6 = read;
            if (byteOrder == f22249f) {
                return (((long) i6) << 56) + (((long) read2) << 48) + (((long) read3) << 40) + (((long) read4) << 32) + (((long) read5) << 24) + (((long) read6) << 16) + (((long) read7) << 8) + ((long) read8);
            }
            throw new IOException("Invalid byte order: " + this.f22251b);
        }
        throw new EOFException();
    }

    public final short readShort() {
        this.f22252c += 2;
        DataInputStream dataInputStream = this.f22250a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f22251b;
            if (byteOrder == f22248e) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == f22249f) {
                return (short) ((read << 8) + read2);
            }
            throw new IOException("Invalid byte order: " + this.f22251b);
        }
        throw new EOFException();
    }

    public final String readUTF() {
        this.f22252c += 2;
        return this.f22250a.readUTF();
    }

    public final int readUnsignedByte() {
        this.f22252c++;
        return this.f22250a.readUnsignedByte();
    }

    public final int readUnsignedShort() {
        this.f22252c += 2;
        DataInputStream dataInputStream = this.f22250a;
        int read = dataInputStream.read();
        int read2 = dataInputStream.read();
        if ((read | read2) >= 0) {
            ByteOrder byteOrder = this.f22251b;
            if (byteOrder == f22248e) {
                return (read2 << 8) + read;
            }
            if (byteOrder == f22249f) {
                return (read << 8) + read2;
            }
            throw new IOException("Invalid byte order: " + this.f22251b);
        }
        throw new EOFException();
    }

    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    public final int skipBytes(int i6) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    public b(InputStream inputStream, ByteOrder byteOrder) {
        this.f22251b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f22250a = dataInputStream;
        dataInputStream.mark(0);
        this.f22252c = 0;
        this.f22251b = byteOrder;
    }

    public final int read(byte[] bArr, int i6, int i9) {
        int read = this.f22250a.read(bArr, i6, i9);
        this.f22252c += read;
        return read;
    }

    public final void readFully(byte[] bArr) {
        this.f22252c += bArr.length;
        this.f22250a.readFully(bArr);
    }
}
