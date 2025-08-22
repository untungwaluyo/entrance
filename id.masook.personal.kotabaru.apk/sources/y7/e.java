package Y7;

import java.io.Serializable;

public final class e extends d implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    public int f6563c;

    /* renamed from: d  reason: collision with root package name */
    public int f6564d;

    /* renamed from: e  reason: collision with root package name */
    public int f6565e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f6566f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f6567g;

    /* renamed from: h  reason: collision with root package name */
    public int f6568h;

    public e(int i6, int i9) {
        int i10 = ~i6;
        this.f6563c = i6;
        this.f6564d = i9;
        this.f6567g = i10;
        this.f6568h = (i6 << 10) ^ (i9 >>> 4);
        if ((i6 | i9 | i10) != 0) {
            for (int i11 = 0; i11 < 64; i11++) {
                b();
            }
            return;
        }
        throw new IllegalArgumentException("Initial state must have at least one non-zero element.");
    }

    public final int a(int i6) {
        return ((-i6) >> 31) & (b() >>> (32 - i6));
    }

    public final int b() {
        int i6 = this.f6563c;
        int i9 = i6 ^ (i6 >>> 2);
        this.f6563c = this.f6564d;
        this.f6564d = this.f6565e;
        this.f6565e = this.f6566f;
        int i10 = this.f6567g;
        this.f6566f = i10;
        int i11 = ((i9 ^ (i9 << 1)) ^ i10) ^ (i10 << 4);
        this.f6567g = i11;
        int i12 = this.f6568h + 362437;
        this.f6568h = i12;
        return i11 + i12;
    }
}
