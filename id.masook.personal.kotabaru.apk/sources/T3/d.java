package T3;

import K5.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

public abstract class d extends a implements List, RandomAccess {

    /* renamed from: b  reason: collision with root package name */
    public static final b f5457b = new b(h.f5465e, 0);

    public static h g(int i6, Object[] objArr) {
        if (i6 == 0) {
            return h.f5465e;
        }
        return new h(i6, objArr);
    }

    public int a(Object[] objArr) {
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            objArr[i6] = get(i6);
        }
        return size;
    }

    public final void add(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException();
    }

    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        Object next;
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj2 = get(i6);
                        Object obj3 = list.get(i6);
                        if (obj2 == obj3 || (obj2 != null && obj2.equals(obj3))) {
                            i6++;
                        }
                    }
                    return true;
                }
                Iterator it = list.iterator();
                for (Object obj4 : this) {
                    if (it.hasNext() && (obj4 == (next = it.next()) || (obj4 != null && obj4.equals(next)))) {
                    }
                }
                return !it.hasNext();
            }
        }
        return false;
    }

    /* renamed from: h */
    public final b listIterator(int i6) {
        e.g(i6, size());
        if (isEmpty()) {
            return f5457b;
        }
        return new b(this, i6);
    }

    public final int hashCode() {
        int size = size();
        int i6 = 1;
        for (int i9 = 0; i9 < size; i9++) {
            i6 = ~(~(get(i9).hashCode() + (i6 * 31)));
        }
        return i6;
    }

    /* renamed from: i */
    public d subList(int i6, int i9) {
        e.h(i6, i9, size());
        int i10 = i9 - i6;
        if (i10 == size()) {
            return this;
        }
        if (i10 == 0) {
            return h.f5465e;
        }
        return new c(this, i6, i10);
    }

    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (obj.equals(get(i6))) {
                return i6;
            }
        }
        return -1;
    }

    public Iterator iterator() {
        return listIterator(0);
    }

    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public final Object remove(int i6) {
        throw new UnsupportedOperationException();
    }

    public final Object set(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }
}
