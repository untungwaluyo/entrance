package I7;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.k;

public final class y extends g {

    /* renamed from: a  reason: collision with root package name */
    public final List f2843a;

    public y(List list) {
        k.f(list, "delegate");
        this.f2843a = list;
    }

    public final int a() {
        return this.f2843a.size();
    }

    public final void add(int i6, Object obj) {
        this.f2843a.add(n.Q(this, i6), obj);
    }

    public final Object b(int i6) {
        return this.f2843a.remove(n.P(this, i6));
    }

    public final void clear() {
        this.f2843a.clear();
    }

    public final Object get(int i6) {
        return this.f2843a.get(n.P(this, i6));
    }

    public final Iterator iterator() {
        return new x(this, 0);
    }

    public final ListIterator listIterator() {
        return new x(this, 0);
    }

    public final Object set(int i6, Object obj) {
        return this.f2843a.set(n.P(this, i6), obj);
    }

    public final ListIterator listIterator(int i6) {
        return new x(this, i6);
    }
}
