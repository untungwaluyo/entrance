package V;

import I7.c;
import I7.n;
import W7.a;
import c8.i;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: V.v  reason: case insensitive filesystem */
public final class C0211v implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5883a;

    /* renamed from: b  reason: collision with root package name */
    public Iterator f5884b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f5885c;

    public C0211v(c cVar) {
        this.f5883a = 0;
        this.f5885c = new ArrayList();
        this.f5884b = cVar;
    }

    public final boolean hasNext() {
        switch (this.f5883a) {
            case 0:
                return this.f5884b.hasNext();
            default:
                return this.f5884b.hasNext();
        }
    }

    public final Object next() {
        switch (this.f5883a) {
            case 0:
                Object next = this.f5884b.next();
                Iterator it = (Iterator) N.f5794h.invoke(next);
                ArrayList arrayList = (ArrayList) this.f5885c;
                if (it == null || !it.hasNext()) {
                    while (!this.f5884b.hasNext() && !arrayList.isEmpty()) {
                        this.f5884b = (Iterator) n.c0(arrayList);
                        n.j0(arrayList);
                    }
                } else {
                    arrayList.add(this.f5884b);
                    this.f5884b = it;
                }
                return next;
            default:
                return ((i) this.f5885c).f9200b.invoke(this.f5884b.next());
        }
    }

    public final void remove() {
        switch (this.f5883a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0211v(i iVar) {
        this.f5883a = 1;
        this.f5885c = iVar;
        this.f5884b = iVar.f9199a.iterator();
    }
}
