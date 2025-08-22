package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

public final class b0 {

    /* renamed from: f  reason: collision with root package name */
    public static final b0 f7410f = new b0(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    public int f7411a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f7412b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f7413c;

    /* renamed from: d  reason: collision with root package name */
    public int f7414d = -1;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7415e;

    public b0(int i6, int[] iArr, Object[] objArr, boolean z9) {
        this.f7411a = i6;
        this.f7412b = iArr;
        this.f7413c = objArr;
        this.f7415e = z9;
    }

    public final void a(int i6) {
        int[] iArr = this.f7412b;
        if (i6 > iArr.length) {
            int i9 = this.f7411a;
            int i10 = (i9 / 2) + i9;
            if (i10 >= i6) {
                i6 = i10;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f7412b = Arrays.copyOf(iArr, i6);
            this.f7413c = Arrays.copyOf(this.f7413c, i6);
        }
    }

    public final int b() {
        int O9;
        int i6 = this.f7414d;
        if (i6 != -1) {
            return i6;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f7411a; i10++) {
            int i11 = this.f7412b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                O9 = C0287k.O(i12, ((Long) this.f7413c[i10]).longValue());
            } else if (i13 == 1) {
                ((Long) this.f7413c[i10]).getClass();
                O9 = C0287k.A(i12);
            } else if (i13 == 2) {
                O9 = C0287k.w(i12, (C0283g) this.f7413c[i10]);
            } else if (i13 == 3) {
                i9 = ((b0) this.f7413c[i10]).b() + (C0287k.L(i12) * 2) + i9;
            } else if (i13 == 5) {
                ((Integer) this.f7413c[i10]).getClass();
                O9 = C0287k.z(i12);
            } else {
                throw new IllegalStateException(C0300y.b());
            }
            i9 = O9 + i9;
        }
        this.f7414d = i9;
        return i9;
    }

    public final void c(int i6, Object obj) {
        if (this.f7415e) {
            a(this.f7411a + 1);
            int[] iArr = this.f7412b;
            int i9 = this.f7411a;
            iArr[i9] = i6;
            this.f7413c[i9] = obj;
            this.f7411a = i9 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void d(D d9) {
        if (this.f7411a != 0) {
            d9.getClass();
            for (int i6 = 0; i6 < this.f7411a; i6++) {
                int i9 = this.f7412b[i6];
                Object obj = this.f7413c[i6];
                int i10 = i9 >>> 3;
                int i11 = i9 & 7;
                if (i11 == 0) {
                    d9.j(i10, ((Long) obj).longValue());
                } else if (i11 == 1) {
                    d9.f(i10, ((Long) obj).longValue());
                } else if (i11 == 2) {
                    d9.b(i10, (C0283g) obj);
                } else if (i11 == 3) {
                    C0287k kVar = (C0287k) d9.f7351a;
                    kVar.f0(i10, 3);
                    ((b0) obj).d(d9);
                    kVar.f0(i10, 4);
                } else if (i11 == 5) {
                    d9.e(i10, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(C0300y.b());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        int i6 = this.f7411a;
        if (i6 == b0Var.f7411a) {
            int[] iArr = this.f7412b;
            int[] iArr2 = b0Var.f7412b;
            int i9 = 0;
            while (true) {
                if (i9 >= i6) {
                    Object[] objArr = this.f7413c;
                    Object[] objArr2 = b0Var.f7413c;
                    int i10 = this.f7411a;
                    int i11 = 0;
                    while (i11 < i10) {
                        if (objArr[i11].equals(objArr2[i11])) {
                            i11++;
                        }
                    }
                    return true;
                } else if (iArr[i9] != iArr2[i9]) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.f7411a;
        int i9 = (527 + i6) * 31;
        int[] iArr = this.f7412b;
        int i10 = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i6; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = (i9 + i11) * 31;
        Object[] objArr = this.f7413c;
        int i14 = this.f7411a;
        for (int i15 = 0; i15 < i14; i15++) {
            i10 = (i10 * 31) + objArr[i15].hashCode();
        }
        return i13 + i10;
    }
}
