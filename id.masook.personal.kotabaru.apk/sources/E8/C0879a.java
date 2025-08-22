package e8;

import O2.a;
import com.facebook.stetho.websocket.CloseCodes;
import d8.l;
import kotlin.jvm.internal.k;
import l1.C1393f;

/* renamed from: e8.a  reason: case insensitive filesystem */
public final class C0879a implements Comparable {

    /* renamed from: b  reason: collision with root package name */
    public static final long f15901b = a.d(4611686018427387903L);

    /* renamed from: c  reason: collision with root package name */
    public static final long f15902c = a.d(-4611686018427387903L);

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f15903d = 0;

    /* renamed from: a  reason: collision with root package name */
    public final long f15904a;

    static {
        int i6 = C0880b.f15905a;
    }

    public /* synthetic */ C0879a(long j) {
        this.f15904a = j;
    }

    public static final long a(long j, long j5) {
        long j9 = (long) 1000000;
        long j10 = j5 / j9;
        long j11 = j + j10;
        if (-4611686018426L > j11 || j11 >= 4611686018427L) {
            return a.d(C1393f.f(j11, -4611686018427387903L, 4611686018427387903L));
        }
        long j12 = ((j11 * j9) + (j5 - (j10 * j9))) << 1;
        int i6 = C0880b.f15905a;
        return j12;
    }

    public static final void b(StringBuilder sb, int i6, int i9, int i10, String str) {
        sb.append(i6);
        if (i9 != 0) {
            sb.append('.');
            String R4 = l.R(i10, String.valueOf(i9));
            int i11 = -1;
            int length = R4.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i12 = length - 1;
                    if (R4.charAt(length) != '0') {
                        i11 = length;
                        break;
                    } else if (i12 < 0) {
                        break;
                    } else {
                        length = i12;
                    }
                }
            }
            int i13 = i11 + 1;
            if (i13 < 3) {
                sb.append(R4, 0, i13);
            } else {
                sb.append(R4, 0, ((i11 + 3) / 3) * 3);
            }
        }
        sb.append(str);
    }

    public static final boolean c(long j) {
        if (j == f15901b || j == f15902c) {
            return true;
        }
        return false;
    }

    public static final long d(long j, C0881c cVar) {
        C0881c cVar2;
        k.f(cVar, "unit");
        if (j == f15901b) {
            return Long.MAX_VALUE;
        }
        if (j == f15902c) {
            return Long.MIN_VALUE;
        }
        long j5 = j >> 1;
        if ((((int) j) & 1) == 0) {
            cVar2 = C0881c.NANOSECONDS;
        } else {
            cVar2 = C0881c.MILLISECONDS;
        }
        k.f(cVar2, "sourceUnit");
        return cVar.f15913a.convert(j5, cVar2.f15913a);
    }

    public final int compareTo(Object obj) {
        long j = ((C0879a) obj).f15904a;
        long j5 = this.f15904a;
        long j9 = j5 ^ j;
        int i6 = 1;
        if (j9 < 0 || (((int) j9) & 1) == 0) {
            int i9 = (j5 > j ? 1 : (j5 == j ? 0 : -1));
            if (i9 < 0) {
                i6 = -1;
            } else if (i9 == 0) {
                i6 = 0;
            }
            return i6;
        }
        int i10 = (((int) j5) & 1) - (1 & ((int) j));
        if (j5 < 0) {
            return -i10;
        }
        return i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0879a)) {
            return false;
        }
        if (this.f15904a != ((C0879a) obj).f15904a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.f15904a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        boolean z9;
        boolean z10;
        boolean z11;
        int i6;
        int i9;
        int i10;
        long j;
        int i11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i12;
        long j5 = this.f15904a;
        int i13 = (j5 > 0 ? 1 : (j5 == 0 ? 0 : -1));
        if (i13 == 0) {
            return "0s";
        }
        if (j5 == f15901b) {
            return "Infinity";
        }
        if (j5 == f15902c) {
            return "-Infinity";
        }
        if (i13 < 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        StringBuilder sb = new StringBuilder();
        if (z9) {
            sb.append('-');
        }
        if (i13 < 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            j5 = ((long) (((int) j5) & 1)) + ((-(j5 >> 1)) << 1);
            int i14 = C0880b.f15905a;
        }
        long d9 = d(j5, C0881c.DAYS);
        if (c(j5)) {
            z11 = z9;
            i6 = 0;
        } else {
            z11 = z9;
            i6 = (int) (d(j5, C0881c.HOURS) % ((long) 24));
        }
        if (c(j5)) {
            i9 = 0;
        } else {
            i9 = (int) (d(j5, C0881c.MINUTES) % ((long) 60));
        }
        if (c(j5)) {
            i10 = 0;
        } else {
            i10 = (int) (d(j5, C0881c.SECONDS) % ((long) 60));
        }
        if (c(j5)) {
            i11 = 0;
        } else {
            if ((((int) j5) & 1) == 1) {
                j = ((j5 >> 1) % ((long) CloseCodes.NORMAL_CLOSURE)) * ((long) 1000000);
            } else {
                j = (j5 >> 1) % ((long) 1000000000);
            }
            i11 = (int) j;
        }
        if (d9 != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (i6 != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (i9 != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (i10 == 0 && i11 == 0) {
            z15 = false;
        } else {
            z15 = true;
        }
        if (z12) {
            sb.append(d9);
            sb.append('d');
            i12 = 1;
        } else {
            i12 = 0;
        }
        if (z13 || (z12 && (z14 || z15))) {
            int i15 = i12 + 1;
            if (i12 > 0) {
                sb.append(' ');
            }
            sb.append(i6);
            sb.append('h');
            i12 = i15;
        }
        if (z14 || (z15 && (z13 || z12))) {
            int i16 = i12 + 1;
            if (i12 > 0) {
                sb.append(' ');
            }
            sb.append(i9);
            sb.append('m');
            i12 = i16;
        }
        if (z15) {
            int i17 = i12 + 1;
            if (i12 > 0) {
                sb.append(' ');
            }
            if (i10 != 0 || z12 || z13 || z14) {
                b(sb, i10, i11, 9, "s");
            } else if (i11 >= 1000000) {
                b(sb, i11 / 1000000, i11 % 1000000, 6, "ms");
            } else if (i11 >= 1000) {
                b(sb, i11 / CloseCodes.NORMAL_CLOSURE, i11 % CloseCodes.NORMAL_CLOSURE, 3, "us");
            } else {
                sb.append(i11);
                sb.append("ns");
            }
            i12 = i17;
        }
        if (z11 && i12 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
