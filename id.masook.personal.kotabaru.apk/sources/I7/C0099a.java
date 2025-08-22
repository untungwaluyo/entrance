package I7;

import G6.c;
import W7.a;
import java.util.Collection;
import kotlin.jvm.internal.k;

/* renamed from: I7.a  reason: case insensitive filesystem */
public abstract class C0099a implements Collection, a {
    public abstract int a();

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        for (Object a3 : this) {
            if (k.a(a3, obj)) {
                return true;
            }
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

    public boolean isEmpty() {
        if (a() == 0) {
            return true;
        }
        return false;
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

    public final /* bridge */ int size() {
        return a();
    }

    public Object[] toArray() {
        return k.n(this);
    }

    public final String toString() {
        return n.b0(this, ", ", "[", "]", new c(this, 7), 24);
    }

    public Object[] toArray(Object[] objArr) {
        k.f(objArr, "array");
        return k.o(this, objArr);
    }
}
