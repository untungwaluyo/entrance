package I7;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.k;

public abstract class f extends C0099a implements List {
    public final void add(int i6, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(int i6, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection collection = (Collection) obj;
        k.f(collection, "other");
        if (size() != collection.size()) {
            return false;
        }
        Iterator it = collection.iterator();
        for (Object a3 : this) {
            if (!k.a(a3, it.next())) {
            }
        }
        return true;
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9 = 1;
        for (Object next : this) {
            int i10 = i9 * 31;
            if (next != null) {
                i6 = next.hashCode();
            } else {
                i6 = 0;
            }
            i9 = i10 + i6;
        }
        return i9;
    }

    public int indexOf(Object obj) {
        int i6 = 0;
        for (Object a3 : this) {
            if (k.a(a3, obj)) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    public Iterator iterator() {
        return new c(this, 0);
    }

    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (k.a(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    public final ListIterator listIterator() {
        return new d(this, 0);
    }

    public final Object remove(int i6) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final Object set(int i6, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public List subList(int i6, int i9) {
        return new e(this, i6, i9);
    }

    public final ListIterator listIterator(int i6) {
        return new d(this, i6);
    }
}
