package I7;

import V3.b;
import W7.a;
import java.util.ListIterator;

public final class x implements ListIterator, a {

    /* renamed from: a  reason: collision with root package name */
    public final ListIterator f2841a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y f2842b;

    public x(y yVar, int i6) {
        this.f2842b = yVar;
        this.f2841a = yVar.f2843a.listIterator(n.Q(yVar, i6));
    }

    public final void add(Object obj) {
        ListIterator listIterator = this.f2841a;
        listIterator.add(obj);
        listIterator.previous();
    }

    public final boolean hasNext() {
        return this.f2841a.hasPrevious();
    }

    public final boolean hasPrevious() {
        return this.f2841a.hasNext();
    }

    public final Object next() {
        return this.f2841a.previous();
    }

    public final int nextIndex() {
        return b.s(this.f2842b) - this.f2841a.previousIndex();
    }

    public final Object previous() {
        return this.f2841a.next();
    }

    public final int previousIndex() {
        return b.s(this.f2842b) - this.f2841a.nextIndex();
    }

    public final void remove() {
        this.f2841a.remove();
    }

    public final void set(Object obj) {
        this.f2841a.set(obj);
    }
}
