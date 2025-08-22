package J7;

import I7.g;
import I7.m;
import O3.b;
import android.support.v4.media.session.h;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import k4.u0;
import kotlin.jvm.internal.k;

public final class c extends g implements RandomAccess, Serializable {

    /* renamed from: d  reason: collision with root package name */
    public static final c f3192d;

    /* renamed from: a  reason: collision with root package name */
    public Object[] f3193a;

    /* renamed from: b  reason: collision with root package name */
    public int f3194b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3195c;

    static {
        c cVar = new c(0);
        cVar.f3195c = true;
        f3192d = cVar;
    }

    public c(int i6) {
        if (i6 >= 0) {
            this.f3193a = new Object[i6];
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    public final int a() {
        return this.f3194b;
    }

    public final boolean add(Object obj) {
        h();
        int i6 = this.f3194b;
        this.modCount++;
        i(i6, 1);
        this.f3193a[i6] = obj;
        return true;
    }

    public final boolean addAll(Collection collection) {
        k.f(collection, "elements");
        h();
        int size = collection.size();
        f(this.f3194b, collection, size);
        return size > 0;
    }

    public final Object b(int i6) {
        h();
        int i9 = this.f3194b;
        if (i6 >= 0 && i6 < i9) {
            return j(i6);
        }
        throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
    }

    public final void clear() {
        h();
        k(0, this.f3194b);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            if (u0.a(this.f3193a, 0, this.f3194b, (List) obj)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void f(int i6, Collection collection, int i9) {
        this.modCount++;
        i(i6, i9);
        Iterator it = collection.iterator();
        for (int i10 = 0; i10 < i9; i10++) {
            this.f3193a[i6 + i10] = it.next();
        }
    }

    public final void g(int i6, Object obj) {
        this.modCount++;
        i(i6, 1);
        this.f3193a[i6] = obj;
    }

    public final Object get(int i6) {
        int i9 = this.f3194b;
        if (i6 >= 0 && i6 < i9) {
            return this.f3193a[i6];
        }
        throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
    }

    public final void h() {
        if (this.f3195c) {
            throw new UnsupportedOperationException();
        }
    }

    public final int hashCode() {
        int i6;
        Object[] objArr = this.f3193a;
        int i9 = this.f3194b;
        int i10 = 1;
        for (int i11 = 0; i11 < i9; i11++) {
            Object obj = objArr[i11];
            int i12 = i10 * 31;
            if (obj != null) {
                i6 = obj.hashCode();
            } else {
                i6 = 0;
            }
            i10 = i12 + i6;
        }
        return i10;
    }

    public final void i(int i6, int i9) {
        int i10 = this.f3194b + i9;
        if (i10 >= 0) {
            Object[] objArr = this.f3193a;
            if (i10 > objArr.length) {
                int length = objArr.length;
                int i11 = length + (length >> 1);
                if (i11 - i10 < 0) {
                    i11 = i10;
                }
                if (i11 - 2147483639 > 0) {
                    if (i10 > 2147483639) {
                        i11 = Integer.MAX_VALUE;
                    } else {
                        i11 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr, i11);
                k.e(copyOf, "copyOf(...)");
                this.f3193a = copyOf;
            }
            Object[] objArr2 = this.f3193a;
            m.Z(i6 + i9, i6, this.f3194b, objArr2, objArr2);
            this.f3194b += i9;
            return;
        }
        throw new OutOfMemoryError();
    }

    public final int indexOf(Object obj) {
        for (int i6 = 0; i6 < this.f3194b; i6++) {
            if (k.a(this.f3193a[i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        if (this.f3194b == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object j(int i6) {
        this.modCount++;
        Object[] objArr = this.f3193a;
        Object obj = objArr[i6];
        m.Z(i6, i6 + 1, this.f3194b, objArr, objArr);
        Object[] objArr2 = this.f3193a;
        k.f(objArr2, "<this>");
        objArr2[this.f3194b - 1] = null;
        this.f3194b--;
        return obj;
    }

    public final void k(int i6, int i9) {
        if (i9 > 0) {
            this.modCount++;
        }
        Object[] objArr = this.f3193a;
        m.Z(i6, i6 + i9, this.f3194b, objArr, objArr);
        Object[] objArr2 = this.f3193a;
        int i10 = this.f3194b;
        u0.z(objArr2, i10 - i9, i10);
        this.f3194b -= i9;
    }

    public final int l(int i6, int i9, Collection collection, boolean z9) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < i9) {
            int i12 = i6 + i10;
            if (collection.contains(this.f3193a[i12]) == z9) {
                Object[] objArr = this.f3193a;
                i10++;
                objArr[i11 + i6] = objArr[i12];
                i11++;
            } else {
                i10++;
            }
        }
        int i13 = i9 - i11;
        Object[] objArr2 = this.f3193a;
        m.Z(i6 + i11, i9 + i6, this.f3194b, objArr2, objArr2);
        Object[] objArr3 = this.f3193a;
        int i14 = this.f3194b;
        u0.z(objArr3, i14 - i13, i14);
        if (i13 > 0) {
            this.modCount++;
        }
        this.f3194b -= i13;
        return i13;
    }

    public final int lastIndexOf(Object obj) {
        for (int i6 = this.f3194b - 1; i6 >= 0; i6--) {
            if (k.a(this.f3193a[i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final boolean remove(Object obj) {
        h();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            b(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    public final boolean removeAll(Collection collection) {
        k.f(collection, "elements");
        h();
        if (l(0, this.f3194b, collection, false) > 0) {
            return true;
        }
        return false;
    }

    public final boolean retainAll(Collection collection) {
        k.f(collection, "elements");
        h();
        if (l(0, this.f3194b, collection, true) > 0) {
            return true;
        }
        return false;
    }

    public final Object set(int i6, Object obj) {
        h();
        int i9 = this.f3194b;
        if (i6 < 0 || i6 >= i9) {
            throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
        }
        Object[] objArr = this.f3193a;
        Object obj2 = objArr[i6];
        objArr[i6] = obj;
        return obj2;
    }

    public final List subList(int i6, int i9) {
        b.g(i6, i9, this.f3194b);
        return new b(this.f3193a, i6, i9 - i6, (b) null, this);
    }

    public final Object[] toArray(Object[] objArr) {
        k.f(objArr, "array");
        int length = objArr.length;
        int i6 = this.f3194b;
        if (length < i6) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f3193a, 0, i6, objArr.getClass());
            k.e(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        m.Z(0, 0, i6, this.f3193a, objArr);
        int i9 = this.f3194b;
        if (i9 < objArr.length) {
            objArr[i9] = null;
        }
        return objArr;
    }

    public final String toString() {
        return u0.b(this.f3193a, 0, this.f3194b, this);
    }

    public final ListIterator listIterator(int i6) {
        int i9 = this.f3194b;
        if (i6 >= 0 && i6 <= i9) {
            return new a(this, i6);
        }
        throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
    }

    public final boolean addAll(int i6, Collection collection) {
        k.f(collection, "elements");
        h();
        int i9 = this.f3194b;
        if (i6 < 0 || i6 > i9) {
            throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
        }
        int size = collection.size();
        f(i6, collection, size);
        return size > 0;
    }

    public final void add(int i6, Object obj) {
        h();
        int i9 = this.f3194b;
        if (i6 < 0 || i6 > i9) {
            throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
        }
        this.modCount++;
        i(i6, 1);
        this.f3193a[i6] = obj;
    }

    public final Object[] toArray() {
        return m.d0(this.f3193a, 0, this.f3194b);
    }
}
