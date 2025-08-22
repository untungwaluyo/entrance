package r;

import java.util.Iterator;

/* renamed from: r.d  reason: case insensitive filesystem */
public final class C1664d extends C1665e implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public C1663c f22648a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f22649b = true;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1666f f22650c;

    public C1664d(C1666f fVar) {
        this.f22650c = fVar;
    }

    public final void a(C1663c cVar) {
        boolean z9;
        C1663c cVar2 = this.f22648a;
        if (cVar == cVar2) {
            C1663c cVar3 = cVar2.f22647d;
            this.f22648a = cVar3;
            if (cVar3 == null) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.f22649b = z9;
        }
    }

    public final boolean hasNext() {
        if (!this.f22649b) {
            C1663c cVar = this.f22648a;
            if (cVar == null || cVar.f22646c == null) {
                return false;
            }
            return true;
        } else if (this.f22650c.f22651a != null) {
            return true;
        } else {
            return false;
        }
    }

    public final Object next() {
        C1663c cVar;
        if (this.f22649b) {
            this.f22649b = false;
            this.f22648a = this.f22650c.f22651a;
        } else {
            C1663c cVar2 = this.f22648a;
            if (cVar2 != null) {
                cVar = cVar2.f22646c;
            } else {
                cVar = null;
            }
            this.f22648a = cVar;
        }
        return this.f22648a;
    }
}
