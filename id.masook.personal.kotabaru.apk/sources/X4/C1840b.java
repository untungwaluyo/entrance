package x4;

import java.io.OutputStream;

/* renamed from: x4.b  reason: case insensitive filesystem */
public final class C1840b extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public long f24146a;

    public final void write(int i6) {
        this.f24146a++;
    }

    public final void write(byte[] bArr) {
        this.f24146a += (long) bArr.length;
    }

    public final void write(byte[] bArr, int i6, int i9) {
        int i10;
        if (i6 < 0 || i6 > bArr.length || i9 < 0 || (i10 = i6 + i9) > bArr.length || i10 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f24146a += (long) i9;
    }
}
