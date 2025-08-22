package L7;

import V7.p;
import java.io.Serializable;
import kotlin.jvm.internal.k;

public final class c implements i, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final i f3819a;

    /* renamed from: b  reason: collision with root package name */
    public final g f3820b;

    public c(g gVar, i iVar) {
        k.f(iVar, "left");
        k.f(gVar, "element");
        this.f3819a = iVar;
        this.f3820b = gVar;
    }

    public final boolean equals(Object obj) {
        boolean z9;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            cVar.getClass();
            int i6 = 2;
            c cVar2 = cVar;
            int i9 = 2;
            while (true) {
                i iVar = cVar2.f3819a;
                if (iVar instanceof c) {
                    cVar2 = (c) iVar;
                } else {
                    cVar2 = null;
                }
                if (cVar2 == null) {
                    break;
                }
                i9++;
            }
            c cVar3 = this;
            while (true) {
                i iVar2 = cVar3.f3819a;
                if (iVar2 instanceof c) {
                    cVar3 = (c) iVar2;
                } else {
                    cVar3 = null;
                }
                if (cVar3 == null) {
                    break;
                }
                i6++;
            }
            if (i9 != i6) {
                return false;
            }
            c cVar4 = this;
            while (true) {
                g gVar = cVar4.f3820b;
                if (k.a(cVar.u(gVar.getKey()), gVar)) {
                    i iVar3 = cVar4.f3819a;
                    if (!(iVar3 instanceof c)) {
                        k.d(iVar3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                        g gVar2 = (g) iVar3;
                        z9 = k.a(cVar.u(gVar2.getKey()), gVar2);
                        break;
                    }
                    cVar4 = (c) iVar3;
                } else {
                    z9 = false;
                    break;
                }
            }
            if (z9) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f3820b.hashCode() + this.f3819a.hashCode();
    }

    public final i o(i iVar) {
        k.f(iVar, "context");
        if (iVar == j.f3822a) {
            return this;
        }
        return (i) iVar.w(this, new b(1));
    }

    public final i r(h hVar) {
        k.f(hVar, "key");
        g gVar = this.f3820b;
        g u9 = gVar.u(hVar);
        i iVar = this.f3819a;
        if (u9 != null) {
            return iVar;
        }
        i r7 = iVar.r(hVar);
        if (r7 == iVar) {
            return this;
        }
        if (r7 == j.f3822a) {
            return gVar;
        }
        return new c(gVar, r7);
    }

    public final String toString() {
        return "[" + ((String) w("", new b(0))) + ']';
    }

    public final g u(h hVar) {
        k.f(hVar, "key");
        c cVar = this;
        while (true) {
            g u9 = cVar.f3820b.u(hVar);
            if (u9 != null) {
                return u9;
            }
            i iVar = cVar.f3819a;
            if (!(iVar instanceof c)) {
                return iVar.u(hVar);
            }
            cVar = (c) iVar;
        }
    }

    public final Object w(Object obj, p pVar) {
        return pVar.invoke(this.f3819a.w(obj, pVar), this.f3820b);
    }
}
