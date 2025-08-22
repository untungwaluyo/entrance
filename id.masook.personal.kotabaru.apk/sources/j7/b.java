package J7;

import I7.g;
import I7.m;
import android.support.v4.media.session.h;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import k4.u0;
import kotlin.jvm.internal.k;

public final class b extends g implements RandomAccess, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public Object[] f3187a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3188b;

    /* renamed from: c  reason: collision with root package name */
    public int f3189c;

    /* renamed from: d  reason: collision with root package name */
    public final b f3190d;

    /* renamed from: e  reason: collision with root package name */
    public final c f3191e;

    public b(Object[] objArr, int i6, int i9, b bVar, c cVar) {
        k.f(objArr, "backing");
        k.f(cVar, "root");
        this.f3187a = objArr;
        this.f3188b = i6;
        this.f3189c = i9;
        this.f3190d = bVar;
        this.f3191e = cVar;
        this.modCount = cVar.modCount;
    }

    public final int a() {
        h();
        return this.f3189c;
    }

    public final boolean add(Object obj) {
        i();
        h();
        g(this.f3188b + this.f3189c, obj);
        return true;
    }

    public final boolean addAll(Collection collection) {
        k.f(collection, "elements");
        i();
        h();
        int size = collection.size();
        f(this.f3188b + this.f3189c, collection, size);
        return size > 0;
    }

    public final Object b(int i6) {
        i();
        h();
        int i9 = this.f3189c;
        if (i6 >= 0 && i6 < i9) {
            return j(this.f3188b + i6);
        }
        throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
    }

    public final void clear() {
        i();
        h();
        k(this.f3188b, this.f3189c);
    }

    public final boolean equals(Object obj) {
        h();
        if (obj != this) {
            if (obj instanceof List) {
                if (u0.a(this.f3187a, this.f3188b, this.f3189c, (List) obj)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void f(int i6, Collection collection, int i9) {
        this.modCount++;
        c cVar = this.f3191e;
        b bVar = this.f3190d;
        if (bVar != null) {
            bVar.f(i6, collection, i9);
        } else {
            c cVar2 = c.f3192d;
            cVar.f(i6, collection, i9);
        }
        this.f3187a = cVar.f3193a;
        this.f3189c += i9;
    }

    public final void g(int i6, Object obj) {
        this.modCount++;
        c cVar = this.f3191e;
        b bVar = this.f3190d;
        if (bVar != null) {
            bVar.g(i6, obj);
        } else {
            c cVar2 = c.f3192d;
            cVar.g(i6, obj);
        }
        this.f3187a = cVar.f3193a;
        this.f3189c++;
    }

    public final Object get(int i6) {
        h();
        int i9 = this.f3189c;
        if (i6 >= 0 && i6 < i9) {
            return this.f3187a[this.f3188b + i6];
        }
        throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
    }

    public final void h() {
        if (this.f3191e.modCount != this.modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final int hashCode() {
        int i6;
        h();
        Object[] objArr = this.f3187a;
        int i9 = this.f3189c;
        int i10 = 1;
        for (int i11 = 0; i11 < i9; i11++) {
            Object obj = objArr[this.f3188b + i11];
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

    public final void i() {
        if (this.f3191e.f3195c) {
            throw new UnsupportedOperationException();
        }
    }

    public final int indexOf(Object obj) {
        h();
        for (int i6 = 0; i6 < this.f3189c; i6++) {
            if (k.a(this.f3187a[this.f3188b + i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        h();
        if (this.f3189c == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return listIterator(0);
    }

    public final Object j(int i6) {
        Object obj;
        this.modCount++;
        b bVar = this.f3190d;
        if (bVar != null) {
            obj = bVar.j(i6);
        } else {
            c cVar = c.f3192d;
            obj = this.f3191e.j(i6);
        }
        this.f3189c--;
        return obj;
    }

    public final void k(int i6, int i9) {
        if (i9 > 0) {
            this.modCount++;
        }
        b bVar = this.f3190d;
        if (bVar != null) {
            bVar.k(i6, i9);
        } else {
            c cVar = c.f3192d;
            this.f3191e.k(i6, i9);
        }
        this.f3189c -= i9;
    }

    public final int l(int i6, int i9, Collection collection, boolean z9) {
        int i10;
        b bVar = this.f3190d;
        if (bVar != null) {
            i10 = bVar.l(i6, i9, collection, z9);
        } else {
            c cVar = c.f3192d;
            i10 = this.f3191e.l(i6, i9, collection, z9);
        }
        if (i10 > 0) {
            this.modCount++;
        }
        this.f3189c -= i10;
        return i10;
    }

    public final int lastIndexOf(Object obj) {
        h();
        for (int i6 = this.f3189c - 1; i6 >= 0; i6--) {
            if (k.a(this.f3187a[this.f3188b + i6], obj)) {
                return i6;
            }
        }
        return -1;
    }

    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final boolean remove(Object obj) {
        i();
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
        i();
        h();
        if (l(this.f3188b, this.f3189c, collection, false) > 0) {
            return true;
        }
        return false;
    }

    public final boolean retainAll(Collection collection) {
        k.f(collection, "elements");
        i();
        h();
        if (l(this.f3188b, this.f3189c, collection, true) > 0) {
            return true;
        }
        return false;
    }

    public final Object set(int i6, Object obj) {
        i();
        h();
        int i9 = this.f3189c;
        if (i6 < 0 || i6 >= i9) {
            throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
        }
        Object[] objArr = this.f3187a;
        int i10 = this.f3188b;
        Object obj2 = objArr[i10 + i6];
        objArr[i10 + i6] = obj;
        return obj2;
    }

    public final List subList(int i6, int i9) {
        O3.b.g(i6, i9, this.f3189c);
        return new b(this.f3187a, this.f3188b + i6, i9 - i6, this, this.f3191e);
    }

    public final Object[] toArray(Object[] objArr) {
        k.f(objArr, "array");
        h();
        int length = objArr.length;
        int i6 = this.f3189c;
        int i9 = this.f3188b;
        if (length < i6) {
            Object[] copyOfRange = Arrays.copyOfRange(this.f3187a, i9, i6 + i9, objArr.getClass());
            k.e(copyOfRange, "copyOfRange(...)");
            return copyOfRange;
        }
        m.Z(0, i9, i6 + i9, this.f3187a, objArr);
        int i10 = this.f3189c;
        if (i10 < objArr.length) {
            objArr[i10] = null;
        }
        return objArr;
    }

    public final String toString() {
        h();
        return u0.b(this.f3187a, this.f3188b, this.f3189c, this);
    }

    public final ListIterator listIterator(int i6) {
        h();
        int i9 = this.f3189c;
        if (i6 >= 0 && i6 <= i9) {
            return new a(this, i6);
        }
        throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
    }

    public final void add(int i6, Object obj) {
        i();
        h();
        int i9 = this.f3189c;
        if (i6 < 0 || i6 > i9) {
            throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
        }
        g(this.f3188b + i6, obj);
    }

    public final boolean addAll(int i6, Collection collection) {
        k.f(collection, "elements");
        i();
        h();
        int i9 = this.f3189c;
        if (i6 < 0 || i6 > i9) {
            throw new IndexOutOfBoundsException(h.m(i6, i9, "index: ", ", size: "));
        }
        int size = collection.size();
        f(this.f3188b + i6, collection, size);
        return size > 0;
    }

    public final Object[] toArray() {
        h();
        Object[] objArr = this.f3187a;
        int i6 = this.f3189c;
        int i9 = this.f3188b;
        return m.d0(objArr, i9, i6 + i9);
    }
}
