package com.google.android.gms.internal.measurement;

import java.util.Arrays;

public final class M2 {

    /* renamed from: f  reason: collision with root package name */
    public static final M2 f13286f = new M2(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    public int f13287a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f13288b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f13289c;

    /* renamed from: d  reason: collision with root package name */
    public int f13290d = -1;

    /* renamed from: e  reason: collision with root package name */
    public boolean f13291e;

    public M2(int i6, int[] iArr, Object[] objArr, boolean z9) {
        this.f13287a = i6;
        this.f13288b = iArr;
        this.f13289c = objArr;
        this.f13291e = z9;
    }

    public static M2 a() {
        return new M2(0, new int[8], new Object[8], true);
    }

    public final void b(C0624v2 v2Var) {
        if (this.f13287a != 0) {
            for (int i6 = 0; i6 < this.f13287a; i6++) {
                int i9 = this.f13288b[i6];
                Object obj = this.f13289c[i6];
                int i10 = i9 & 7;
                int i11 = i9 >>> 3;
                if (i10 == 0) {
                    v2Var.h(i11, ((Long) obj).longValue());
                } else if (i10 == 1) {
                    v2Var.o(i11, ((Long) obj).longValue());
                } else if (i10 == 2) {
                    v2Var.r(i11, (Y1) obj);
                } else if (i10 == 3) {
                    ((Z1) v2Var.f13659a).P(i11, 3);
                    ((M2) obj).b(v2Var);
                    ((Z1) v2Var.f13659a).P(i11, 4);
                } else if (i10 == 5) {
                    v2Var.p(i11, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(new C0595p2());
                }
            }
        }
    }

    public final int c() {
        int e0;
        int L9;
        int e02;
        int i6 = this.f13290d;
        if (i6 != -1) {
            return i6;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f13287a; i10++) {
            int i11 = this.f13288b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 == 1) {
                    ((Long) this.f13289c[i10]).getClass();
                    e02 = Z1.e0(i12 << 3) + 8;
                } else if (i13 == 2) {
                    int e03 = Z1.e0(i12 << 3);
                    int c9 = ((Y1) this.f13289c[i10]).c();
                    i9 = Z1.e0(c9) + c9 + e03 + i9;
                } else if (i13 == 3) {
                    int e04 = Z1.e0(i12 << 3);
                    e0 = e04 + e04;
                    L9 = ((M2) this.f13289c[i10]).c();
                } else if (i13 == 5) {
                    ((Integer) this.f13289c[i10]).getClass();
                    e02 = Z1.e0(i12 << 3) + 4;
                } else {
                    throw new IllegalStateException(new C0595p2());
                }
                i9 = e02 + i9;
            } else {
                int i14 = i12 << 3;
                long longValue = ((Long) this.f13289c[i10]).longValue();
                e0 = Z1.e0(i14);
                L9 = Z1.L(longValue);
            }
            i9 = L9 + e0 + i9;
        }
        this.f13290d = i9;
        return i9;
    }

    public final void d(int i6, Object obj) {
        if (this.f13291e) {
            e(this.f13287a + 1);
            int[] iArr = this.f13288b;
            int i9 = this.f13287a;
            iArr[i9] = i6;
            this.f13289c[i9] = obj;
            this.f13287a = i9 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void e(int i6) {
        int[] iArr = this.f13288b;
        if (i6 > iArr.length) {
            int i9 = this.f13287a;
            int i10 = (i9 / 2) + i9;
            if (i10 >= i6) {
                i6 = i10;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f13288b = Arrays.copyOf(iArr, i6);
            this.f13289c = Arrays.copyOf(this.f13289c, i6);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof M2)) {
            return false;
        }
        M2 m22 = (M2) obj;
        int i6 = this.f13287a;
        if (i6 == m22.f13287a) {
            int[] iArr = this.f13288b;
            int[] iArr2 = m22.f13288b;
            int i9 = 0;
            while (true) {
                if (i9 >= i6) {
                    Object[] objArr = this.f13289c;
                    Object[] objArr2 = m22.f13289c;
                    int i10 = this.f13287a;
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
        int i6 = this.f13287a;
        int i9 = i6 + 527;
        int[] iArr = this.f13288b;
        int i10 = 17;
        int i11 = 17;
        for (int i12 = 0; i12 < i6; i12++) {
            i11 = (i11 * 31) + iArr[i12];
        }
        int i13 = ((i9 * 31) + i11) * 31;
        Object[] objArr = this.f13289c;
        int i14 = this.f13287a;
        for (int i15 = 0; i15 < i14; i15++) {
            i10 = (i10 * 31) + objArr[i15].hashCode();
        }
        return i13 + i10;
    }
}
