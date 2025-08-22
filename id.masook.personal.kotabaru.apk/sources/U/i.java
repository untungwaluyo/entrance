package u;

import I7.m;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.k;
import v.C1781a;

public class i {

    /* renamed from: a  reason: collision with root package name */
    public int[] f23406a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f23407b;

    /* renamed from: c  reason: collision with root package name */
    public int f23408c;

    public i(int i6) {
        int[] iArr;
        Object[] objArr;
        if (i6 == 0) {
            iArr = C1781a.f23611a;
        } else {
            iArr = new int[i6];
        }
        this.f23406a = iArr;
        if (i6 == 0) {
            objArr = C1781a.f23613c;
        } else {
            objArr = new Object[(i6 << 1)];
        }
        this.f23407b = objArr;
    }

    public final int a(Object obj) {
        int i6 = this.f23408c * 2;
        Object[] objArr = this.f23407b;
        if (obj == null) {
            for (int i9 = 1; i9 < i6; i9 += 2) {
                if (objArr[i9] == null) {
                    return i9 >> 1;
                }
            }
            return -1;
        }
        for (int i10 = 1; i10 < i6; i10 += 2) {
            if (obj.equals(objArr[i10])) {
                return i10 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i6) {
        int i9 = this.f23408c;
        int[] iArr = this.f23406a;
        if (iArr.length < i6) {
            int[] copyOf = Arrays.copyOf(iArr, i6);
            k.e(copyOf, "copyOf(this, newSize)");
            this.f23406a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23407b, i6 * 2);
            k.e(copyOf2, "copyOf(this, newSize)");
            this.f23407b = copyOf2;
        }
        if (this.f23408c != i9) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i6, Object obj) {
        int i9 = this.f23408c;
        if (i9 == 0) {
            return -1;
        }
        int a3 = C1781a.a(i9, i6, this.f23406a);
        if (a3 < 0 || k.a(obj, this.f23407b[a3 << 1])) {
            return a3;
        }
        int i10 = a3 + 1;
        while (i10 < i9 && this.f23406a[i10] == i6) {
            if (k.a(obj, this.f23407b[i10 << 1])) {
                return i10;
            }
            i10++;
        }
        int i11 = a3 - 1;
        while (i11 >= 0 && this.f23406a[i11] == i6) {
            if (k.a(obj, this.f23407b[i11 << 1])) {
                return i11;
            }
            i11--;
        }
        return ~i10;
    }

    public void clear() {
        if (this.f23408c > 0) {
            this.f23406a = C1781a.f23611a;
            this.f23407b = C1781a.f23613c;
            this.f23408c = 0;
        }
        if (this.f23408c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        if (d(obj) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(Object obj) {
        if (a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final int d(Object obj) {
        if (obj == null) {
            return e();
        }
        return c(obj.hashCode(), obj);
    }

    public final int e() {
        int i6 = this.f23408c;
        if (i6 == 0) {
            return -1;
        }
        int a3 = C1781a.a(i6, 0, this.f23406a);
        if (a3 < 0 || this.f23407b[a3 << 1] == null) {
            return a3;
        }
        int i9 = a3 + 1;
        while (i9 < i6 && this.f23406a[i9] == 0) {
            if (this.f23407b[i9 << 1] == null) {
                return i9;
            }
            i9++;
        }
        int i10 = a3 - 1;
        while (i10 >= 0 && this.f23406a[i10] == 0) {
            if (this.f23407b[i10 << 1] == null) {
                return i10;
            }
            i10--;
        }
        return ~i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof i) {
                int i6 = this.f23408c;
                if (i6 != ((i) obj).f23408c) {
                    return false;
                }
                i iVar = (i) obj;
                for (int i9 = 0; i9 < i6; i9++) {
                    Object f9 = f(i9);
                    Object j = j(i9);
                    Object obj2 = iVar.get(f9);
                    if (j == null) {
                        if (obj2 != null || !iVar.containsKey(f9)) {
                            return false;
                        }
                    } else if (!j.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            } else if (!(obj instanceof Map) || this.f23408c != ((Map) obj).size()) {
                return false;
            } else {
                int i10 = this.f23408c;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object f10 = f(i11);
                    Object j5 = j(i11);
                    Object obj3 = ((Map) obj).get(f10);
                    if (j5 == null) {
                        if (obj3 != null || !((Map) obj).containsKey(f10)) {
                            return false;
                        }
                    } else if (!j5.equals(obj3)) {
                        return false;
                    }
                }
                return true;
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i6) {
        boolean z9 = false;
        if (i6 >= 0 && i6 < this.f23408c) {
            z9 = true;
        }
        if (z9) {
            return this.f23407b[i6 << 1];
        }
        C1781a.c("Expected index to be within 0..size()-1, but was " + i6);
        throw null;
    }

    public void g(e eVar) {
        int i6 = eVar.f23408c;
        b(this.f23408c + i6);
        if (this.f23408c != 0) {
            for (int i9 = 0; i9 < i6; i9++) {
                put(eVar.f(i9), eVar.j(i9));
            }
        } else if (i6 > 0) {
            m.Y(0, 0, i6, eVar.f23406a, this.f23406a);
            m.Z(0, 0, i6 << 1, eVar.f23407b, this.f23407b);
            this.f23408c = i6;
        }
    }

    public Object get(Object obj) {
        int d9 = d(obj);
        if (d9 >= 0) {
            return this.f23407b[(d9 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d9 = d(obj);
        if (d9 >= 0) {
            return this.f23407b[(d9 << 1) + 1];
        }
        return obj2;
    }

    public Object h(int i6) {
        boolean z9;
        if (i6 < 0 || i6 >= this.f23408c) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (z9) {
            Object[] objArr = this.f23407b;
            int i9 = i6 << 1;
            Object obj = objArr[i9 + 1];
            int i10 = this.f23408c;
            if (i10 <= 1) {
                clear();
            } else {
                int i11 = i10 - 1;
                int[] iArr = this.f23406a;
                int i12 = 8;
                if (iArr.length <= 8 || i10 >= iArr.length / 3) {
                    if (i6 < i11) {
                        int i13 = i6 + 1;
                        m.Y(i6, i13, i10, iArr, iArr);
                        Object[] objArr2 = this.f23407b;
                        m.Z(i9, i13 << 1, i10 << 1, objArr2, objArr2);
                    }
                    Object[] objArr3 = this.f23407b;
                    int i14 = i11 << 1;
                    objArr3[i14] = null;
                    objArr3[i14 + 1] = null;
                } else {
                    if (i10 > 8) {
                        i12 = i10 + (i10 >> 1);
                    }
                    int[] copyOf = Arrays.copyOf(iArr, i12);
                    k.e(copyOf, "copyOf(this, newSize)");
                    this.f23406a = copyOf;
                    Object[] copyOf2 = Arrays.copyOf(this.f23407b, i12 << 1);
                    k.e(copyOf2, "copyOf(this, newSize)");
                    this.f23407b = copyOf2;
                    if (i10 == this.f23408c) {
                        if (i6 > 0) {
                            m.Y(0, 0, i6, iArr, this.f23406a);
                            m.Z(0, 0, i9, objArr, this.f23407b);
                        }
                        if (i6 < i11) {
                            int i15 = i6 + 1;
                            m.Y(i6, i15, i10, iArr, this.f23406a);
                            m.Z(i9, i15 << 1, i10 << 1, objArr, this.f23407b);
                        }
                    } else {
                        throw new ConcurrentModificationException();
                    }
                }
                if (i10 == this.f23408c) {
                    this.f23408c = i11;
                } else {
                    throw new ConcurrentModificationException();
                }
            }
            return obj;
        }
        C1781a.c("Expected index to be within 0..size()-1, but was " + i6);
        throw null;
    }

    public int hashCode() {
        int i6;
        int[] iArr = this.f23406a;
        Object[] objArr = this.f23407b;
        int i9 = this.f23408c;
        int i10 = 1;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i9) {
            Object obj = objArr[i10];
            int i13 = iArr[i11];
            if (obj != null) {
                i6 = obj.hashCode();
            } else {
                i6 = 0;
            }
            i12 += i6 ^ i13;
            i11++;
            i10 += 2;
        }
        return i12;
    }

    public Object i(int i6, Object obj) {
        boolean z9 = false;
        if (i6 >= 0 && i6 < this.f23408c) {
            z9 = true;
        }
        if (z9) {
            int i9 = (i6 << 1) + 1;
            Object[] objArr = this.f23407b;
            Object obj2 = objArr[i9];
            objArr[i9] = obj;
            return obj2;
        }
        C1781a.c("Expected index to be within 0..size()-1, but was " + i6);
        throw null;
    }

    public final boolean isEmpty() {
        if (this.f23408c <= 0) {
            return true;
        }
        return false;
    }

    public final Object j(int i6) {
        boolean z9 = false;
        if (i6 >= 0 && i6 < this.f23408c) {
            z9 = true;
        }
        if (z9) {
            return this.f23407b[(i6 << 1) + 1];
        }
        C1781a.c("Expected index to be within 0..size()-1, but was " + i6);
        throw null;
    }

    public Object put(Object obj, Object obj2) {
        int i6;
        int i9;
        int i10 = this.f23408c;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        if (obj != null) {
            i9 = c(i6, obj);
        } else {
            i9 = e();
        }
        if (i9 >= 0) {
            int i11 = (i9 << 1) + 1;
            Object[] objArr = this.f23407b;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~i9;
        int[] iArr = this.f23406a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i13);
            k.e(copyOf, "copyOf(this, newSize)");
            this.f23406a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f23407b, i13 << 1);
            k.e(copyOf2, "copyOf(this, newSize)");
            this.f23407b = copyOf2;
            if (i10 != this.f23408c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f23406a;
            int i14 = i12 + 1;
            m.Y(i14, i12, i10, iArr2, iArr2);
            Object[] objArr2 = this.f23407b;
            m.Z(i14 << 1, i12 << 1, this.f23408c << 1, objArr2, objArr2);
        }
        int i15 = this.f23408c;
        if (i10 == i15) {
            int[] iArr3 = this.f23406a;
            if (i12 < iArr3.length) {
                iArr3[i12] = i6;
                Object[] objArr3 = this.f23407b;
                int i16 = i12 << 1;
                objArr3[i16] = obj;
                objArr3[i16 + 1] = obj2;
                this.f23408c = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 == null) {
            return put(obj, obj2);
        }
        return obj3;
    }

    public Object remove(Object obj) {
        int d9 = d(obj);
        if (d9 >= 0) {
            return h(d9);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d9 = d(obj);
        if (d9 >= 0) {
            return i(d9, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f23408c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f23408c * 28);
        sb.append('{');
        int i6 = this.f23408c;
        for (int i9 = 0; i9 < i6; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            Object f9 = f(i9);
            if (f9 != sb) {
                sb.append(f9);
            } else {
                sb.append("(this Map)");
            }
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

    public final boolean remove(Object obj, Object obj2) {
        int d9 = d(obj);
        if (d9 < 0 || !k.a(obj2, j(d9))) {
            return false;
        }
        h(d9);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d9 = d(obj);
        if (d9 < 0 || !k.a(obj2, j(d9))) {
            return false;
        }
        i(d9, obj3);
        return true;
    }
}
