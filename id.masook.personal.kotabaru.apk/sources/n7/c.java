package N7;

import L7.d;
import L7.e;
import L7.f;
import L7.g;
import L7.i;
import f8.C0952h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.C1375b;
import kotlin.jvm.internal.k;

public abstract class c extends a {

    /* renamed from: b  reason: collision with root package name */
    public final i f4370b;

    /* renamed from: c  reason: collision with root package name */
    public transient d f4371c;

    public c(d dVar, i iVar) {
        super(dVar);
        this.f4370b = iVar;
    }

    public i getContext() {
        i iVar = this.f4370b;
        k.c(iVar);
        return iVar;
    }

    public void i() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0952h hVar;
        d dVar = this.f4371c;
        if (!(dVar == null || dVar == this)) {
            g u9 = getContext().u(e.f3821a);
            k.c(u9);
            f fVar = (f) u9;
            k8.g gVar = (k8.g) dVar;
            do {
                atomicReferenceFieldUpdater = k8.g.f20278h;
            } while (atomicReferenceFieldUpdater.get(gVar) == C1375b.f20268c);
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            if (obj instanceof C0952h) {
                hVar = (C0952h) obj;
            } else {
                hVar = null;
            }
            if (hVar != null) {
                hVar.o();
            }
        }
        this.f4371c = b.f4369a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }
}
