package J7;

import W7.c;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import k4.u0;
import kotlin.jvm.internal.k;

public final class g implements Map, Serializable, c {

    /* renamed from: n  reason: collision with root package name */
    public static final g f3204n;

    /* renamed from: a  reason: collision with root package name */
    public Object[] f3205a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f3206b;

    /* renamed from: c  reason: collision with root package name */
    public int[] f3207c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f3208d;

    /* renamed from: e  reason: collision with root package name */
    public int f3209e;

    /* renamed from: f  reason: collision with root package name */
    public int f3210f;

    /* renamed from: g  reason: collision with root package name */
    public int f3211g;

    /* renamed from: h  reason: collision with root package name */
    public int f3212h;

    /* renamed from: i  reason: collision with root package name */
    public int f3213i;
    public h j;

    /* renamed from: k  reason: collision with root package name */
    public i f3214k;

    /* renamed from: l  reason: collision with root package name */
    public h f3215l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3216m;

    static {
        g gVar = new g(0);
        gVar.f3216m = true;
        f3204n = gVar;
    }

    public g() {
        this(8);
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int j5 = j(obj);
            int i6 = this.f3209e * 2;
            int length = this.f3208d.length / 2;
            if (i6 > length) {
                i6 = length;
            }
            int i9 = 0;
            while (true) {
                int[] iArr = this.f3208d;
                int i10 = iArr[j5];
                if (i10 <= 0) {
                    int i11 = this.f3210f;
                    Object[] objArr = this.f3205a;
                    if (i11 >= objArr.length) {
                        g(1);
                    } else {
                        int i12 = i11 + 1;
                        this.f3210f = i12;
                        objArr[i11] = obj;
                        this.f3207c[i11] = j5;
                        iArr[j5] = i12;
                        this.f3213i++;
                        this.f3212h++;
                        if (i9 > this.f3209e) {
                            this.f3209e = i9;
                        }
                        return i11;
                    }
                } else if (k.a(this.f3205a[i10 - 1], obj)) {
                    return -i10;
                } else {
                    i9++;
                    if (i9 > i6) {
                        k(this.f3208d.length * 2);
                        break;
                    }
                    int i13 = j5 - 1;
                    if (j5 == 0) {
                        j5 = this.f3208d.length - 1;
                    } else {
                        j5 = i13;
                    }
                }
            }
        }
    }

    public final g b() {
        c();
        this.f3216m = true;
        if (this.f3213i > 0) {
            return this;
        }
        g gVar = f3204n;
        k.d(gVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return gVar;
    }

    public final void c() {
        if (this.f3216m) {
            throw new UnsupportedOperationException();
        }
    }

    public final void clear() {
        c();
        int i6 = this.f3210f - 1;
        if (i6 >= 0) {
            int i9 = 0;
            while (true) {
                int[] iArr = this.f3207c;
                int i10 = iArr[i9];
                if (i10 >= 0) {
                    this.f3208d[i10] = 0;
                    iArr[i9] = -1;
                }
                if (i9 == i6) {
                    break;
                }
                i9++;
            }
        }
        u0.z(this.f3205a, 0, this.f3210f);
        Object[] objArr = this.f3206b;
        if (objArr != null) {
            u0.z(objArr, 0, this.f3210f);
        }
        this.f3213i = 0;
        this.f3210f = 0;
        this.f3212h++;
    }

    public final boolean containsKey(Object obj) {
        if (h(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsValue(Object obj) {
        if (i(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final void d(boolean z9) {
        int i6;
        Object[] objArr = this.f3206b;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i6 = this.f3210f;
            if (i9 >= i6) {
                break;
            }
            int[] iArr = this.f3207c;
            int i11 = iArr[i9];
            if (i11 >= 0) {
                Object[] objArr2 = this.f3205a;
                objArr2[i10] = objArr2[i9];
                if (objArr != null) {
                    objArr[i10] = objArr[i9];
                }
                if (z9) {
                    iArr[i10] = i11;
                    this.f3208d[i11] = i10 + 1;
                }
                i10++;
            }
            i9++;
        }
        u0.z(this.f3205a, i10, i6);
        if (objArr != null) {
            u0.z(objArr, i10, this.f3210f);
        }
        this.f3210f = i10;
    }

    public final boolean e(Collection collection) {
        k.f(collection, "m");
        for (Object next : collection) {
            if (next != null) {
                try {
                    if (!f((Map.Entry) next)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final Set entrySet() {
        h hVar = this.f3215l;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this, 0);
        this.f3215l = hVar2;
        return hVar2;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.f3213i != map.size() || !e(map.entrySet())) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f(Map.Entry entry) {
        k.f(entry, "entry");
        int h5 = h(entry.getKey());
        if (h5 < 0) {
            return false;
        }
        Object[] objArr = this.f3206b;
        k.c(objArr);
        return k.a(objArr[h5], entry.getValue());
    }

    public final void g(int i6) {
        Object[] objArr;
        Object[] objArr2 = this.f3205a;
        int length = objArr2.length;
        int i9 = this.f3210f;
        int i10 = length - i9;
        int i11 = i9 - this.f3213i;
        int i12 = 1;
        if (i10 >= i6 || i10 + i11 < i6 || i11 < objArr2.length / 4) {
            int i13 = i9 + i6;
            if (i13 < 0) {
                throw new OutOfMemoryError();
            } else if (i13 > objArr2.length) {
                int length2 = objArr2.length;
                int i14 = length2 + (length2 >> 1);
                if (i14 - i13 < 0) {
                    i14 = i13;
                }
                if (i14 - 2147483639 > 0) {
                    if (i13 > 2147483639) {
                        i14 = Integer.MAX_VALUE;
                    } else {
                        i14 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr2, i14);
                k.e(copyOf, "copyOf(...)");
                this.f3205a = copyOf;
                Object[] objArr3 = this.f3206b;
                if (objArr3 != null) {
                    objArr = Arrays.copyOf(objArr3, i14);
                    k.e(objArr, "copyOf(...)");
                } else {
                    objArr = null;
                }
                this.f3206b = objArr;
                int[] copyOf2 = Arrays.copyOf(this.f3207c, i14);
                k.e(copyOf2, "copyOf(...)");
                this.f3207c = copyOf2;
                if (i14 >= 1) {
                    i12 = i14;
                }
                int highestOneBit = Integer.highestOneBit(i12 * 3);
                if (highestOneBit > this.f3208d.length) {
                    k(highestOneBit);
                }
            }
        } else {
            d(true);
        }
    }

    public final Object get(Object obj) {
        int h5 = h(obj);
        if (h5 < 0) {
            return null;
        }
        Object[] objArr = this.f3206b;
        k.c(objArr);
        return objArr[h5];
    }

    public final int h(Object obj) {
        int j5 = j(obj);
        int i6 = this.f3209e;
        while (true) {
            int i9 = this.f3208d[j5];
            if (i9 == 0) {
                return -1;
            }
            if (i9 > 0) {
                int i10 = i9 - 1;
                if (k.a(this.f3205a[i10], obj)) {
                    return i10;
                }
            }
            i6--;
            if (i6 < 0) {
                return -1;
            }
            int i11 = j5 - 1;
            if (j5 == 0) {
                j5 = this.f3208d.length - 1;
            } else {
                j5 = i11;
            }
        }
    }

    public final int hashCode() {
        int i6;
        int i9;
        d dVar = new d(this, 0);
        int i10 = 0;
        while (dVar.hasNext()) {
            int i11 = dVar.f3200a;
            g gVar = (g) dVar.f3203d;
            if (i11 < gVar.f3210f) {
                dVar.f3200a = i11 + 1;
                dVar.f3201b = i11;
                Object obj = gVar.f3205a[i11];
                if (obj != null) {
                    i6 = obj.hashCode();
                } else {
                    i6 = 0;
                }
                Object[] objArr = gVar.f3206b;
                k.c(objArr);
                Object obj2 = objArr[dVar.f3201b];
                if (obj2 != null) {
                    i9 = obj2.hashCode();
                } else {
                    i9 = 0;
                }
                dVar.e();
                i10 += i6 ^ i9;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i10;
    }

    public final int i(Object obj) {
        int i6 = this.f3210f;
        while (true) {
            i6--;
            if (i6 < 0) {
                return -1;
            }
            if (this.f3207c[i6] >= 0) {
                Object[] objArr = this.f3206b;
                k.c(objArr);
                if (k.a(objArr[i6], obj)) {
                    return i6;
                }
            }
        }
    }

    public final boolean isEmpty() {
        if (this.f3213i == 0) {
            return true;
        }
        return false;
    }

    public final int j(Object obj) {
        int i6;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        return (i6 * -1640531527) >>> this.f3211g;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0032, code lost:
        r3[r0] = r6;
        r5.f3207c[r2] = r0;
        r2 = r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(int r6) {
        /*
            r5 = this;
            int r0 = r5.f3212h
            int r0 = r0 + 1
            r5.f3212h = r0
            int r0 = r5.f3210f
            int r1 = r5.f3213i
            r2 = 0
            if (r0 <= r1) goto L_0x0010
            r5.d(r2)
        L_0x0010:
            int[] r0 = new int[r6]
            r5.f3208d = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.f3211g = r6
        L_0x001c:
            int r6 = r5.f3210f
            if (r2 >= r6) goto L_0x0050
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.f3205a
            r0 = r0[r2]
            int r0 = r5.j(r0)
            int r1 = r5.f3209e
        L_0x002c:
            int[] r3 = r5.f3208d
            r4 = r3[r0]
            if (r4 != 0) goto L_0x003a
            r3[r0] = r6
            int[] r1 = r5.f3207c
            r1[r2] = r0
            r2 = r6
            goto L_0x001c
        L_0x003a:
            int r1 = r1 + -1
            if (r1 < 0) goto L_0x0048
            int r4 = r0 + -1
            if (r0 != 0) goto L_0x0046
            int r0 = r3.length
            int r0 = r0 + -1
            goto L_0x002c
        L_0x0046:
            r0 = r4
            goto L_0x002c
        L_0x0048:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r6.<init>(r0)
            throw r6
        L_0x0050:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: J7.g.k(int):void");
    }

    public final Set keySet() {
        h hVar = this.j;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this, 1);
        this.j = hVar2;
        return hVar2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0068 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f3205a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.k.f(r0, r1)
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.f3206b
            if (r0 == 0) goto L_0x0010
            r0[r12] = r1
        L_0x0010:
            int[] r0 = r11.f3207c
            r0 = r0[r12]
            int r1 = r11.f3209e
            int r1 = r1 * 2
            int[] r2 = r11.f3208d
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L_0x0020
            r1 = r2
        L_0x0020:
            r2 = 0
            r3 = r1
            r4 = 0
            r1 = r0
        L_0x0024:
            int r5 = r0 + -1
            if (r0 != 0) goto L_0x002e
            int[] r0 = r11.f3208d
            int r0 = r0.length
            int r0 = r0 + -1
            goto L_0x002f
        L_0x002e:
            r0 = r5
        L_0x002f:
            int r4 = r4 + 1
            int r5 = r11.f3209e
            r6 = -1
            if (r4 <= r5) goto L_0x003b
            int[] r0 = r11.f3208d
            r0[r1] = r2
            goto L_0x006c
        L_0x003b:
            int[] r5 = r11.f3208d
            r7 = r5[r0]
            if (r7 != 0) goto L_0x0044
            r5[r1] = r2
            goto L_0x006c
        L_0x0044:
            if (r7 >= 0) goto L_0x004b
            r5[r1] = r6
        L_0x0048:
            r1 = r0
            r4 = 0
            goto L_0x0065
        L_0x004b:
            java.lang.Object[] r5 = r11.f3205a
            int r8 = r7 + -1
            r5 = r5[r8]
            int r5 = r11.j(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f3208d
            int r10 = r9.length
            int r10 = r10 + -1
            r5 = r5 & r10
            if (r5 < r4) goto L_0x0065
            r9[r1] = r7
            int[] r4 = r11.f3207c
            r4[r8] = r1
            goto L_0x0048
        L_0x0065:
            int r3 = r3 + r6
            if (r3 >= 0) goto L_0x0024
            int[] r0 = r11.f3208d
            r0[r1] = r6
        L_0x006c:
            int[] r0 = r11.f3207c
            r0[r12] = r6
            int r12 = r11.f3213i
            int r12 = r12 + r6
            r11.f3213i = r12
            int r12 = r11.f3212h
            int r12 = r12 + 1
            r11.f3212h = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: J7.g.l(int):void");
    }

    public final Object put(Object obj, Object obj2) {
        c();
        int a3 = a(obj);
        Object[] objArr = this.f3206b;
        if (objArr == null) {
            int length = this.f3205a.length;
            if (length >= 0) {
                objArr = new Object[length];
                this.f3206b = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        if (a3 < 0) {
            int i6 = (-a3) - 1;
            Object obj3 = objArr[i6];
            objArr[i6] = obj2;
            return obj3;
        }
        objArr[a3] = obj2;
        return null;
    }

    public final void putAll(Map map) {
        k.f(map, "from");
        c();
        Set<Map.Entry> entrySet = map.entrySet();
        if (!entrySet.isEmpty()) {
            g(entrySet.size());
            for (Map.Entry entry : entrySet) {
                int a3 = a(entry.getKey());
                Object[] objArr = this.f3206b;
                if (objArr == null) {
                    int length = this.f3205a.length;
                    if (length >= 0) {
                        objArr = new Object[length];
                        this.f3206b = objArr;
                    } else {
                        throw new IllegalArgumentException("capacity must be non-negative.");
                    }
                }
                if (a3 >= 0) {
                    objArr[a3] = entry.getValue();
                } else {
                    int i6 = (-a3) - 1;
                    if (!k.a(entry.getValue(), objArr[i6])) {
                        objArr[i6] = entry.getValue();
                    }
                }
            }
        }
    }

    public final Object remove(Object obj) {
        c();
        int h5 = h(obj);
        if (h5 < 0) {
            return null;
        }
        Object[] objArr = this.f3206b;
        k.c(objArr);
        Object obj2 = objArr[h5];
        l(h5);
        return obj2;
    }

    public final int size() {
        return this.f3213i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.f3213i * 3) + 2);
        sb.append("{");
        d dVar = new d(this, 0);
        int i6 = 0;
        while (dVar.hasNext()) {
            if (i6 > 0) {
                sb.append(", ");
            }
            int i9 = dVar.f3200a;
            g gVar = (g) dVar.f3203d;
            if (i9 < gVar.f3210f) {
                dVar.f3200a = i9 + 1;
                dVar.f3201b = i9;
                Object obj = gVar.f3205a[i9];
                if (obj == gVar) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj);
                }
                sb.append('=');
                Object[] objArr = gVar.f3206b;
                k.c(objArr);
                Object obj2 = objArr[dVar.f3201b];
                if (obj2 == gVar) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj2);
                }
                dVar.e();
                i6++;
            } else {
                throw new NoSuchElementException();
            }
        }
        sb.append("}");
        String sb2 = sb.toString();
        k.e(sb2, "toString(...)");
        return sb2;
    }

    public final Collection values() {
        i iVar = this.f3214k;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this);
        this.f3214k = iVar2;
        return iVar2;
    }

    public g(int i6) {
        if (i6 >= 0) {
            Object[] objArr = new Object[i6];
            int[] iArr = new int[i6];
            int highestOneBit = Integer.highestOneBit((i6 < 1 ? 1 : i6) * 3);
            this.f3205a = objArr;
            this.f3206b = null;
            this.f3207c = iArr;
            this.f3208d = new int[highestOneBit];
            this.f3209e = 2;
            this.f3210f = 0;
            this.f3211g = Integer.numberOfLeadingZeros(highestOneBit) + 1;
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }
}
