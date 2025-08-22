package V2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import l1.C1393f;

public abstract class v extends s implements List, RandomAccess {

    /* renamed from: b  reason: collision with root package name */
    public static final t f5954b = new t(w.f5955e, 0);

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
        Object next2;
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
                t i9 = listIterator(0);
                Iterator it = list.iterator();
                while (true) {
                    if (i9.hasNext()) {
                        if (!it.hasNext() || ((next = i9.next()) != (next2 = it.next()) && (next == null || !next.equals(next2)))) {
                            break;
                        }
                    } else if (!it.hasNext()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int g(Object[] objArr) {
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            objArr[i6] = get(i6);
        }
        return size;
    }

    /* renamed from: h */
    public v subList(int i6, int i9) {
        C1393f.z(i6, i9, size());
        int i10 = i9 - i6;
        if (i10 == size()) {
            return this;
        }
        if (i10 == 0) {
            return w.f5955e;
        }
        return new u(this, i6, i10);
    }

    public final int hashCode() {
        int size = size();
        int i6 = 1;
        for (int i9 = 0; i9 < size; i9++) {
            i6 = (i6 * 31) + get(i9).hashCode();
        }
        return i6;
    }

    /* renamed from: i */
    public final t listIterator(int i6) {
        int size = size();
        if (i6 < 0 || i6 > size) {
            throw new IndexOutOfBoundsException(C1393f.A("index", i6, size));
        } else if (isEmpty()) {
            return f5954b;
        } else {
            return new t(this, i6);
        }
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

    public final /* synthetic */ Iterator iterator() {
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

    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object remove(int i6) {
        throw new UnsupportedOperationException();
    }

    public final Object set(int i6, Object obj) {
        throw new UnsupportedOperationException();
    }
}
