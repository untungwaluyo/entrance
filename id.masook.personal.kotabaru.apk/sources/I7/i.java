package I7;

import W7.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;

public final class i implements Collection, a {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f2825a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2826b;

    public i(Object[] objArr, boolean z9) {
        this.f2825a = objArr;
        this.f2826b = z9;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean contains(Object obj) {
        int i6;
        Object[] objArr = this.f2825a;
        k.f(objArr, "<this>");
        if (obj != null) {
            int length = objArr.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    break;
                } else if (obj.equals(objArr[i9])) {
                    i6 = i9;
                    break;
                } else {
                    i9++;
                }
            }
        } else {
            int length2 = objArr.length;
            i6 = 0;
            while (true) {
                if (i6 >= length2) {
                    break;
                } else if (objArr[i6] == null) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        i6 = -1;
        if (i6 >= 0) {
            return true;
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        k.f(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEmpty() {
        if (this.f2825a.length == 0) {
            return true;
        }
        return false;
    }

    public final Iterator iterator() {
        return w.d(this.f2825a);
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.f2825a.length;
    }

    public final Object[] toArray(Object[] objArr) {
        k.f(objArr, "array");
        return k.o(this, objArr);
    }

    public final Object[] toArray() {
        Object[] objArr = this.f2825a;
        Class<Object[]> cls = Object[].class;
        if (this.f2826b && objArr.getClass().equals(cls)) {
            return objArr;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length, cls);
        k.e(copyOf, "copyOf(...)");
        return copyOf;
    }
}
