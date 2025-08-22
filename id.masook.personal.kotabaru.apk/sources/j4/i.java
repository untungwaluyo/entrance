package j4;

import java.io.InputStream;

public final class i extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    public int f19688a;

    /* renamed from: b  reason: collision with root package name */
    public int f19689b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f19690c;

    public i(k kVar, h hVar) {
        this.f19690c = kVar;
        this.f19688a = kVar.n0(hVar.f19686a + 4);
        this.f19689b = hVar.f19687b;
    }

    public final int read(byte[] bArr, int i6, int i9) {
        if (bArr == null) {
            throw new NullPointerException("buffer");
        } else if ((i6 | i9) < 0 || i9 > bArr.length - i6) {
            throw new ArrayIndexOutOfBoundsException();
        } else {
            int i10 = this.f19689b;
            if (i10 <= 0) {
                return -1;
            }
            if (i9 > i10) {
                i9 = i10;
            }
            int i11 = this.f19688a;
            k kVar = this.f19690c;
            kVar.w(i11, bArr, i6, i9);
            this.f19688a = kVar.n0(this.f19688a + i9);
            this.f19689b -= i9;
            return i9;
        }
    }

    public final int read() {
        if (this.f19689b == 0) {
            return -1;
        }
        k kVar = this.f19690c;
        kVar.f19692a.seek((long) this.f19688a);
        int read = kVar.f19692a.read();
        this.f19688a = kVar.n0(this.f19688a + 1);
        this.f19689b--;
        return read;
    }
}
