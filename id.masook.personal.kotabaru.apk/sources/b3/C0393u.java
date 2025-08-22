package b3;

import java.util.Iterator;

/* renamed from: b3.u  reason: case insensitive filesystem */
public final class C0393u implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final Iterator f8774a;

    public C0393u(C0395v vVar) {
        this.f8774a = vVar.f8782a.keySet().iterator();
    }

    public final boolean hasNext() {
        return this.f8774a.hasNext();
    }

    public final Object next() {
        return (String) this.f8774a.next();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
