package H0;

public final class x0 {

    /* renamed from: a  reason: collision with root package name */
    public int f1852a;

    /* renamed from: b  reason: collision with root package name */
    public int f1853b;

    /* renamed from: c  reason: collision with root package name */
    public int f1854c;

    /* renamed from: d  reason: collision with root package name */
    public int f1855d;

    /* renamed from: e  reason: collision with root package name */
    public int f1856e;

    public final boolean a() {
        int i6;
        int i9;
        int i10;
        int i11 = this.f1852a;
        int i12 = 2;
        if ((i11 & 7) != 0) {
            int i13 = this.f1855d;
            int i14 = this.f1853b;
            if (i13 > i14) {
                i10 = 1;
            } else if (i13 == i14) {
                i10 = 2;
            } else {
                i10 = 4;
            }
            if ((i10 & i11) == 0) {
                return false;
            }
        }
        if ((i11 & 112) != 0) {
            int i15 = this.f1855d;
            int i16 = this.f1854c;
            if (i15 > i16) {
                i9 = 1;
            } else if (i15 == i16) {
                i9 = 2;
            } else {
                i9 = 4;
            }
            if (((i9 << 4) & i11) == 0) {
                return false;
            }
        }
        if ((i11 & 1792) != 0) {
            int i17 = this.f1856e;
            int i18 = this.f1853b;
            if (i17 > i18) {
                i6 = 1;
            } else if (i17 == i18) {
                i6 = 2;
            } else {
                i6 = 4;
            }
            if (((i6 << 8) & i11) == 0) {
                return false;
            }
        }
        if ((i11 & 28672) != 0) {
            int i19 = this.f1856e;
            int i20 = this.f1854c;
            if (i19 > i20) {
                i12 = 1;
            } else if (i19 != i20) {
                i12 = 4;
            }
            if ((i11 & (i12 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
