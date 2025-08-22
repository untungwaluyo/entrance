package r;

import java.util.Iterator;

/* renamed from: r.b  reason: case insensitive filesystem */
public final class C1662b extends C1665e implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public C1663c f22641a;

    /* renamed from: b  reason: collision with root package name */
    public C1663c f22642b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f22643c;

    public C1662b(C1663c cVar, C1663c cVar2, int i6) {
        this.f22643c = i6;
        this.f22641a = cVar2;
        this.f22642b = cVar;
    }

    public final void a(C1663c cVar) {
        C1663c cVar2;
        C1663c cVar3 = null;
        if (this.f22641a == cVar && cVar == this.f22642b) {
            this.f22642b = null;
            this.f22641a = null;
        }
        C1663c cVar4 = this.f22641a;
        if (cVar4 == cVar) {
            switch (this.f22643c) {
                case 0:
                    cVar2 = cVar4.f22647d;
                    break;
                default:
                    cVar2 = cVar4.f22646c;
                    break;
            }
            this.f22641a = cVar2;
        }
        C1663c cVar5 = this.f22642b;
        if (cVar5 == cVar) {
            C1663c cVar6 = this.f22641a;
            if (!(cVar5 == cVar6 || cVar6 == null)) {
                cVar3 = b(cVar5);
            }
            this.f22642b = cVar3;
        }
    }

    public final C1663c b(C1663c cVar) {
        switch (this.f22643c) {
            case 0:
                return cVar.f22646c;
            default:
                return cVar.f22647d;
        }
    }

    public final boolean hasNext() {
        if (this.f22642b != null) {
            return true;
        }
        return false;
    }

    public final Object next() {
        C1663c cVar;
        C1663c cVar2 = this.f22642b;
        C1663c cVar3 = this.f22641a;
        if (cVar2 == cVar3 || cVar3 == null) {
            cVar = null;
        } else {
            cVar = b(cVar2);
        }
        this.f22642b = cVar;
        return cVar2;
    }
}
