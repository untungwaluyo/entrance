package q0;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;

public final class c extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final OutputStream f22254a;

    /* renamed from: b  reason: collision with root package name */
    public ByteOrder f22255b;

    public c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f22254a = outputStream;
        this.f22255b = byteOrder;
    }

    public final void a(int i6) {
        this.f22254a.write(i6);
    }

    public final void b(int i6) {
        ByteOrder byteOrder = this.f22255b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.f22254a;
        if (byteOrder == byteOrder2) {
            outputStream.write(i6 & 255);
            outputStream.write((i6 >>> 8) & 255);
            outputStream.write((i6 >>> 16) & 255);
            outputStream.write((i6 >>> 24) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((i6 >>> 24) & 255);
            outputStream.write((i6 >>> 16) & 255);
            outputStream.write((i6 >>> 8) & 255);
            outputStream.write(i6 & 255);
        }
    }

    public final void c(short s3) {
        ByteOrder byteOrder = this.f22255b;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.f22254a;
        if (byteOrder == byteOrder2) {
            outputStream.write(s3 & 255);
            outputStream.write((s3 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((s3 >>> 8) & 255);
            outputStream.write(s3 & 255);
        }
    }

    public final void write(byte[] bArr) {
        this.f22254a.write(bArr);
    }

    public final void write(byte[] bArr, int i6, int i9) {
        this.f22254a.write(bArr, i6, i9);
    }
}
