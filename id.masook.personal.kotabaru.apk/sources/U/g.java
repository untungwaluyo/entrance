package u;

import I7.m;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import v.C1781a;

public final class g implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public /* synthetic */ boolean f23400a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ long[] f23401b;

    /* renamed from: c  reason: collision with root package name */
    public /* synthetic */ Object[] f23402c;

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ int f23403d;

    public g(int i6) {
        if (i6 == 0) {
            this.f23401b = C1781a.f23612b;
            this.f23402c = C1781a.f23613c;
            return;
        }
        int i9 = i6 * 8;
        int i10 = 4;
        while (true) {
            if (i10 >= 32) {
                break;
            }
            int i11 = (1 << i10) - 12;
            if (i9 <= i11) {
                i9 = i11;
                break;
            }
            i10++;
        }
        int i12 = i9 / 8;
        this.f23401b = new long[i12];
        this.f23402c = new Object[i12];
    }

    public final void a(long j, Long l5) {
        int i6 = this.f23403d;
        if (i6 == 0 || j > this.f23401b[i6 - 1]) {
            if (this.f23400a) {
                long[] jArr = this.f23401b;
                if (i6 >= jArr.length) {
                    Object[] objArr = this.f23402c;
                    int i9 = 0;
                    for (int i10 = 0; i10 < i6; i10++) {
                        Object obj = objArr[i10];
                        if (obj != h.f23404a) {
                            if (i10 != i9) {
                                jArr[i9] = jArr[i10];
                                objArr[i9] = obj;
                                objArr[i10] = null;
                            }
                            i9++;
                        }
                    }
                    this.f23400a = false;
                    this.f23403d = i9;
                }
            }
            int i11 = this.f23403d;
            if (i11 >= this.f23401b.length) {
                int i12 = (i11 + 1) * 8;
                int i13 = 4;
                while (true) {
                    if (i13 >= 32) {
                        break;
                    }
                    int i14 = (1 << i13) - 12;
                    if (i12 <= i14) {
                        i12 = i14;
                        break;
                    }
                    i13++;
                }
                int i15 = i12 / 8;
                long[] copyOf = Arrays.copyOf(this.f23401b, i15);
                k.e(copyOf, "copyOf(this, newSize)");
                this.f23401b = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.f23402c, i15);
                k.e(copyOf2, "copyOf(this, newSize)");
                this.f23402c = copyOf2;
            }
            this.f23401b[i11] = j;
            this.f23402c[i11] = l5;
            this.f23403d = i11 + 1;
            return;
        }
        h(j, l5);
    }

    public final void b() {
        int i6 = this.f23403d;
        Object[] objArr = this.f23402c;
        for (int i9 = 0; i9 < i6; i9++) {
            objArr[i9] = null;
        }
        this.f23403d = 0;
        this.f23400a = false;
    }

    /* renamed from: c */
    public final g clone() {
        Object clone = super.clone();
        k.d(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        g gVar = (g) clone;
        gVar.f23401b = (long[]) this.f23401b.clone();
        gVar.f23402c = (Object[]) this.f23402c.clone();
        return gVar;
    }

    public final Object d(long j) {
        Object obj;
        int b9 = C1781a.b(this.f23401b, this.f23403d, j);
        if (b9 < 0 || (obj = this.f23402c[b9]) == h.f23404a) {
            return null;
        }
        return obj;
    }

    public final Object e(long j) {
        Object obj;
        int b9 = C1781a.b(this.f23401b, this.f23403d, j);
        if (b9 < 0 || (obj = this.f23402c[b9]) == h.f23404a) {
            return -1L;
        }
        return obj;
    }

    public final int f(long j) {
        if (this.f23400a) {
            int i6 = this.f23403d;
            long[] jArr = this.f23401b;
            Object[] objArr = this.f23402c;
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                Object obj = objArr[i10];
                if (obj != h.f23404a) {
                    if (i10 != i9) {
                        jArr[i9] = jArr[i10];
                        objArr[i9] = obj;
                        objArr[i10] = null;
                    }
                    i9++;
                }
            }
            this.f23400a = false;
            this.f23403d = i9;
        }
        return C1781a.b(this.f23401b, this.f23403d, j);
    }

    public final long g(int i6) {
        boolean z9;
        if (i6 < 0 || i6 >= this.f23403d) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (z9) {
            if (this.f23400a) {
                int i9 = this.f23403d;
                long[] jArr = this.f23401b;
                Object[] objArr = this.f23402c;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    Object obj = objArr[i11];
                    if (obj != h.f23404a) {
                        if (i11 != i10) {
                            jArr[i10] = jArr[i11];
                            objArr[i10] = obj;
                            objArr[i11] = null;
                        }
                        i10++;
                    }
                }
                this.f23400a = false;
                this.f23403d = i10;
            }
            return this.f23401b[i6];
        }
        C1781a.c("Expected index to be within 0..size()-1, but was " + i6);
        throw null;
    }

    public final void h(long j, Object obj) {
        int b9 = C1781a.b(this.f23401b, this.f23403d, j);
        if (b9 >= 0) {
            this.f23402c[b9] = obj;
            return;
        }
        int i6 = ~b9;
        int i9 = this.f23403d;
        Object obj2 = h.f23404a;
        if (i6 < i9) {
            Object[] objArr = this.f23402c;
            if (objArr[i6] == obj2) {
                this.f23401b[i6] = j;
                objArr[i6] = obj;
                return;
            }
        }
        if (this.f23400a) {
            long[] jArr = this.f23401b;
            if (i9 >= jArr.length) {
                Object[] objArr2 = this.f23402c;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    Object obj3 = objArr2[i11];
                    if (obj3 != obj2) {
                        if (i11 != i10) {
                            jArr[i10] = jArr[i11];
                            objArr2[i10] = obj3;
                            objArr2[i11] = null;
                        }
                        i10++;
                    }
                }
                this.f23400a = false;
                this.f23403d = i10;
                i6 = ~C1781a.b(this.f23401b, i10, j);
            }
        }
        int i12 = this.f23403d;
        if (i12 >= this.f23401b.length) {
            int i13 = (i12 + 1) * 8;
            int i14 = 4;
            while (true) {
                if (i14 >= 32) {
                    break;
                }
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
                i14++;
            }
            int i16 = i13 / 8;
            long[] copyOf = Arrays.copyOf(this.f23401b, i16);
            k.e(copyOf, "copyOf(this, newSize)");
            this.f23401b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23402c, i16);
            k.e(copyOf2, "copyOf(this, newSize)");
            this.f23402c = copyOf2;
        }
        int i17 = this.f23403d - i6;
        if (i17 != 0) {
            long[] jArr2 = this.f23401b;
            int i18 = i6 + 1;
            k.f(jArr2, "<this>");
            System.arraycopy(jArr2, i6, jArr2, i18, i17);
            Object[] objArr3 = this.f23402c;
            m.Z(i18, i6, this.f23403d, objArr3, objArr3);
        }
        this.f23401b[i6] = j;
        this.f23402c[i6] = obj;
        this.f23403d++;
    }

    public final int i() {
        if (this.f23400a) {
            int i6 = this.f23403d;
            long[] jArr = this.f23401b;
            Object[] objArr = this.f23402c;
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                Object obj = objArr[i10];
                if (obj != h.f23404a) {
                    if (i10 != i9) {
                        jArr[i9] = jArr[i10];
                        objArr[i9] = obj;
                        objArr[i10] = null;
                    }
                    i9++;
                }
            }
            this.f23400a = false;
            this.f23403d = i9;
        }
        return this.f23403d;
    }

    public final Object j(int i6) {
        boolean z9;
        if (i6 < 0 || i6 >= this.f23403d) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (z9) {
            if (this.f23400a) {
                int i9 = this.f23403d;
                long[] jArr = this.f23401b;
                Object[] objArr = this.f23402c;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    Object obj = objArr[i11];
                    if (obj != h.f23404a) {
                        if (i11 != i10) {
                            jArr[i10] = jArr[i11];
                            objArr[i10] = obj;
                            objArr[i11] = null;
                        }
                        i10++;
                    }
                }
                this.f23400a = false;
                this.f23403d = i10;
            }
            return this.f23402c[i6];
        }
        C1781a.c("Expected index to be within 0..size()-1, but was " + i6);
        throw null;
    }

    public final String toString() {
        if (i() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f23403d * 28);
        sb.append('{');
        int i6 = this.f23403d;
        for (int i9 = 0; i9 < i6; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            sb.append(g(i9));
            sb.append('=');
            Object j = j(i9);
            if (j != sb) {
                sb.append(j);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        k.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public g() {
        this(10);
    }
}
