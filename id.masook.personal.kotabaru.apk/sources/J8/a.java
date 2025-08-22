package J8;

import I8.C;
import I8.C0109i;
import I8.l;
import I8.x;
import com.bumptech.glide.c;
import d8.C0857a;
import kotlin.jvm.internal.k;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f3222a;

    /* renamed from: b  reason: collision with root package name */
    public static final long[] f3223b = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    static {
        byte[] bytes = "0123456789abcdef".getBytes(C0857a.f15772a);
        k.e(bytes, "getBytes(...)");
        f3222a = bytes;
    }

    public static final long a(C0109i iVar, l lVar, long j, long j5, int i6) {
        C c9;
        C0109i iVar2 = iVar;
        l lVar2 = lVar;
        long j9 = j;
        long j10 = j5;
        int i9 = i6;
        k.f(iVar2, "<this>");
        k.f(lVar2, "bytes");
        byte[] bArr = lVar2.f2895a;
        long j11 = (long) i9;
        c.d((long) bArr.length, (long) 0, j11);
        if (i9 <= 0) {
            throw new IllegalArgumentException("byteCount == 0");
        } else if (j9 < 0) {
            throw new IllegalArgumentException(A1.c.h(j9, "fromIndex < 0: ").toString());
        } else if (j9 <= j10) {
            long j12 = iVar2.f2893b;
            if (j10 > j12) {
                j10 = j12;
            }
            if (j9 == j10 || (c9 = iVar2.f2892a) == null) {
                return -1;
            }
            if (j12 - j9 < j9) {
                while (j12 > j9) {
                    c9 = c9.f2859g;
                    k.c(c9);
                    j12 -= (long) (c9.f2855c - c9.f2854b);
                }
                byte b9 = bArr[0];
                long min = Math.min(j10, (iVar2.f2893b - j11) + 1);
                while (j12 < min) {
                    int min2 = (int) Math.min((long) c9.f2855c, (((long) c9.f2854b) + min) - j12);
                    for (int i10 = (int) ((((long) c9.f2854b) + j9) - j12); i10 < min2; i10++) {
                        if (c9.f2853a[i10] == b9 && b(c9, i10 + 1, bArr, 1, i9)) {
                            return ((long) (i10 - c9.f2854b)) + j12;
                        }
                    }
                    j12 += (long) (c9.f2855c - c9.f2854b);
                    c9 = c9.f2858f;
                    k.c(c9);
                    j9 = j12;
                }
                return -1;
            }
            long j13 = 0;
            while (true) {
                long j14 = j13 + ((long) (c9.f2855c - c9.f2854b));
                if (j14 > j9) {
                    break;
                }
                c9 = c9.f2858f;
                k.c(c9);
                j13 = j14;
            }
            byte b10 = bArr[0];
            long min3 = Math.min(j10, (iVar2.f2893b - j11) + 1);
            while (j13 < min3) {
                int min4 = (int) Math.min((long) c9.f2855c, (((long) c9.f2854b) + min3) - j13);
                for (int i11 = (int) ((((long) c9.f2854b) + j9) - j13); i11 < min4; i11++) {
                    if (c9.f2853a[i11] == b10 && b(c9, i11 + 1, bArr, 1, i9)) {
                        return ((long) (i11 - c9.f2854b)) + j13;
                    }
                }
                j13 += (long) (c9.f2855c - c9.f2854b);
                c9 = c9.f2858f;
                k.c(c9);
                j9 = j13;
            }
            return -1;
        } else {
            throw new IllegalArgumentException(("fromIndex > toIndex: " + j9 + " > " + j10).toString());
        }
    }

    public static final boolean b(C c9, int i6, byte[] bArr, int i9, int i10) {
        int i11 = c9.f2855c;
        byte[] bArr2 = c9.f2853a;
        while (i9 < i10) {
            if (i6 == i11) {
                c9 = c9.f2858f;
                k.c(c9);
                i6 = c9.f2854b;
                i11 = c9.f2855c;
                bArr2 = c9.f2853a;
            }
            if (bArr2[i6] != bArr[i9]) {
                return false;
            }
            i6++;
            i9++;
        }
        return true;
    }

    public static final String c(C0109i iVar, long j) {
        k.f(iVar, "<this>");
        if (j > 0) {
            long j5 = j - 1;
            if (iVar.t(j5) == 13) {
                String z0 = iVar.z0(j5, C0857a.f15772a);
                iVar.C0(2);
                return z0;
            }
        }
        String z02 = iVar.z0(j, C0857a.f15772a);
        iVar.C0(1);
        return z02;
    }

    public static final int d(C0109i iVar, x xVar, boolean z9) {
        int i6;
        int i9;
        boolean z10;
        byte[] bArr;
        C c9;
        int i10;
        C0109i iVar2 = iVar;
        x xVar2 = xVar;
        k.f(iVar2, "<this>");
        k.f(xVar2, "options");
        C c10 = iVar2.f2892a;
        int i11 = -2;
        if (c10 != null) {
            int i12 = c10.f2854b;
            int i13 = c10.f2855c;
            byte[] bArr2 = c10.f2853a;
            C c11 = c10;
            int i14 = 0;
            int i15 = -1;
            loop0:
            while (true) {
                int i16 = i14 + 1;
                int[] iArr = xVar2.f2923b;
                int i17 = iArr[i14];
                int i18 = i14 + 2;
                int i19 = iArr[i16];
                if (i19 != -1) {
                    i15 = i19;
                }
                if (c11 == null) {
                    break;
                }
                if (i17 < 0) {
                    int i20 = (i17 * -1) + i18;
                    while (true) {
                        int i21 = i12 + 1;
                        int i22 = i18 + 1;
                        if ((bArr2[i12] & 255) != iArr[i18]) {
                            return i15;
                        }
                        if (i22 == i20) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (i21 == i13) {
                            k.c(c11);
                            C c12 = c11.f2858f;
                            k.c(c12);
                            i10 = c12.f2854b;
                            int i23 = c12.f2855c;
                            bArr = c12.f2853a;
                            if (c12 == c10) {
                                if (!z10) {
                                    break loop0;
                                }
                                i13 = i23;
                                c9 = null;
                            } else {
                                int i24 = i23;
                                c9 = c12;
                                i13 = i24;
                            }
                        } else {
                            c9 = c11;
                            bArr = bArr2;
                            i10 = i21;
                        }
                        if (z10) {
                            i6 = iArr[i22];
                            i9 = i10;
                            bArr2 = bArr;
                            c11 = c9;
                            break;
                        }
                        i12 = i10;
                        bArr2 = bArr;
                        c11 = c9;
                        i18 = i22;
                    }
                } else {
                    int i25 = i12 + 1;
                    byte b9 = bArr2[i12] & 255;
                    int i26 = i18 + i17;
                    while (i18 != i26) {
                        if (b9 == iArr[i18]) {
                            i6 = iArr[i18 + i17];
                            if (i25 == i13) {
                                c11 = c11.f2858f;
                                k.c(c11);
                                i9 = c11.f2854b;
                                i13 = c11.f2855c;
                                bArr2 = c11.f2853a;
                                if (c11 == c10) {
                                    c11 = null;
                                }
                            } else {
                                i9 = i25;
                            }
                        } else {
                            i18++;
                        }
                    }
                    return i15;
                }
                if (i6 >= 0) {
                    return i6;
                }
                i14 = -i6;
                i12 = i9;
                i11 = -2;
            }
            if (z9) {
                return i11;
            }
            return i15;
        } else if (z9) {
            return -2;
        } else {
            return -1;
        }
    }
}
