package u;

import I7.m;
import I7.n;
import W7.b;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.k;
import v.C1781a;

public final class f implements Collection, Set, b {

    /* renamed from: a  reason: collision with root package name */
    public int[] f23397a = C1781a.f23611a;

    /* renamed from: b  reason: collision with root package name */
    public Object[] f23398b = C1781a.f23613c;

    /* renamed from: c  reason: collision with root package name */
    public int f23399c;

    public f(int i6) {
        if (i6 > 0) {
            h.a(this, i6);
        }
    }

    public final Object a(int i6) {
        int i9 = this.f23399c;
        Object[] objArr = this.f23398b;
        Object obj = objArr[i6];
        if (i9 <= 1) {
            clear();
        } else {
            int i10 = i9 - 1;
            int[] iArr = this.f23397a;
            int i11 = 8;
            if (iArr.length <= 8 || i9 >= iArr.length / 3) {
                if (i6 < i10) {
                    int i12 = i6 + 1;
                    m.Y(i6, i12, i9, iArr, iArr);
                    Object[] objArr2 = this.f23398b;
                    m.Z(i6, i12, i9, objArr2, objArr2);
                }
                this.f23398b[i10] = null;
            } else {
                if (i9 > 8) {
                    i11 = i9 + (i9 >> 1);
                }
                h.a(this, i11);
                if (i6 > 0) {
                    m.Y(0, 0, i6, iArr, this.f23397a);
                    m.b0(0, i6, 6, objArr, this.f23398b);
                }
                if (i6 < i10) {
                    int i13 = i6 + 1;
                    m.Y(i6, i13, i9, iArr, this.f23397a);
                    m.Z(i6, i13, i9, objArr, this.f23398b);
                }
            }
            if (i9 == this.f23399c) {
                this.f23399c = i10;
            } else {
                throw new ConcurrentModificationException();
            }
        }
        return obj;
    }

    public final boolean add(Object obj) {
        int i6;
        int i9;
        int i10 = this.f23399c;
        if (obj == null) {
            i9 = h.b(this, (Object) null, 0);
            i6 = 0;
        } else {
            int hashCode = obj.hashCode();
            i6 = hashCode;
            i9 = h.b(this, obj, hashCode);
        }
        if (i9 >= 0) {
            return false;
        }
        int i11 = ~i9;
        int[] iArr = this.f23397a;
        if (i10 >= iArr.length) {
            int i12 = 8;
            if (i10 >= 8) {
                i12 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i12 = 4;
            }
            Object[] objArr = this.f23398b;
            h.a(this, i12);
            if (i10 == this.f23399c) {
                int[] iArr2 = this.f23397a;
                if (iArr2.length != 0) {
                    m.Y(0, 0, iArr.length, iArr, iArr2);
                    m.b0(0, objArr.length, 6, objArr, this.f23398b);
                }
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i11 < i10) {
            int[] iArr3 = this.f23397a;
            int i13 = i11 + 1;
            m.Y(i13, i11, i10, iArr3, iArr3);
            Object[] objArr2 = this.f23398b;
            m.Z(i13, i11, i10, objArr2, objArr2);
        }
        int i14 = this.f23399c;
        if (i10 == i14) {
            int[] iArr4 = this.f23397a;
            if (i11 < iArr4.length) {
                iArr4[i11] = i6;
                this.f23398b[i11] = obj;
                this.f23399c = i14 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean addAll(Collection collection) {
        k.f(collection, "elements");
        int size = collection.size() + this.f23399c;
        int i6 = this.f23399c;
        int[] iArr = this.f23397a;
        boolean z9 = false;
        if (iArr.length < size) {
            Object[] objArr = this.f23398b;
            h.a(this, size);
            int i9 = this.f23399c;
            if (i9 > 0) {
                m.Y(0, 0, i9, iArr, this.f23397a);
                m.b0(0, this.f23399c, 6, objArr, this.f23398b);
            }
        }
        if (this.f23399c == i6) {
            for (Object add : collection) {
                z9 |= add(add);
            }
            return z9;
        }
        throw new ConcurrentModificationException();
    }

    public final void clear() {
        if (this.f23399c != 0) {
            this.f23397a = C1781a.f23611a;
            this.f23398b = C1781a.f23613c;
            this.f23399c = 0;
        }
        if (this.f23399c != 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean contains(Object obj) {
        int i6;
        if (obj == null) {
            i6 = h.b(this, (Object) null, 0);
        } else {
            i6 = h.b(this, obj, obj.hashCode());
        }
        if (i6 >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        k.f(collection, "elements");
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.f23399c == ((Set) obj).size()) {
            try {
                int i6 = this.f23399c;
                int i9 = 0;
                while (i9 < i6) {
                    if (((Set) obj).contains(this.f23398b[i9])) {
                        i9++;
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f23397a;
        int i6 = this.f23399c;
        int i9 = 0;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 += iArr[i10];
        }
        return i9;
    }

    public final boolean isEmpty() {
        if (this.f23399c <= 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return new C1746a(this);
    }

    public final boolean remove(Object obj) {
        int i6;
        if (obj == null) {
            i6 = h.b(this, (Object) null, 0);
        } else {
            i6 = h.b(this, obj, obj.hashCode());
        }
        if (i6 < 0) {
            return false;
        }
        a(i6);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        k.f(collection, "elements");
        boolean z9 = false;
        for (Object remove : collection) {
            z9 |= remove(remove);
        }
        return z9;
    }

    public final boolean retainAll(Collection collection) {
        k.f(collection, "elements");
        boolean z9 = false;
        for (int i6 = this.f23399c - 1; -1 < i6; i6--) {
            if (!n.U(collection, this.f23398b[i6])) {
                a(i6);
                z9 = true;
            }
        }
        return z9;
    }

    public final int size() {
        return this.f23399c;
    }

    public final Object[] toArray() {
        return m.d0(this.f23398b, 0, this.f23399c);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f23399c * 14);
        sb.append('{');
        int i6 = this.f23399c;
        for (int i9 = 0; i9 < i6; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            Object obj = this.f23398b[i9];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        k.e(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public final Object[] toArray(Object[] objArr) {
        k.f(objArr, "array");
        int i6 = this.f23399c;
        if (objArr.length < i6) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
        } else if (objArr.length > i6) {
            objArr[i6] = null;
        }
        m.Z(0, 0, this.f23399c, this.f23398b, objArr);
        return objArr;
    }
}
