package J7;

import W7.b;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.k;

public final class i extends AbstractCollection implements Collection, b {

    /* renamed from: a  reason: collision with root package name */
    public final g f3219a;

    public i(g gVar) {
        this.f3219a = gVar;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final boolean addAll(Collection collection) {
        k.f(collection, "elements");
        throw new UnsupportedOperationException();
    }

    public final void clear() {
        this.f3219a.clear();
    }

    public final boolean contains(Object obj) {
        return this.f3219a.containsValue(obj);
    }

    public final boolean isEmpty() {
        return this.f3219a.isEmpty();
    }

    public final Iterator iterator() {
        g gVar = this.f3219a;
        gVar.getClass();
        return new d(gVar, 2);
    }

    public final boolean remove(Object obj) {
        g gVar = this.f3219a;
        gVar.c();
        int i6 = gVar.i(obj);
        if (i6 < 0) {
            return false;
        }
        gVar.l(i6);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        k.f(collection, "elements");
        this.f3219a.c();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        k.f(collection, "elements");
        this.f3219a.c();
        return super.retainAll(collection);
    }

    public final int size() {
        return this.f3219a.f3213i;
    }
}
