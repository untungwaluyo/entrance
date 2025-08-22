package f8;

import V7.l;
import com.bumptech.glide.c;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.C1375b;
import k8.g;
import k8.u;
import kotlin.jvm.internal.k;

/* renamed from: f8.j  reason: case insensitive filesystem */
public final class C0954j extends a0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f16252e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f16253f;

    public /* synthetic */ C0954j(Object obj, int i6) {
        this.f16252e = i6;
        this.f16253f = obj;
    }

    public final boolean j() {
        switch (this.f16252e) {
            case 0:
                return true;
            case 1:
                return false;
            case 2:
                return false;
            default:
                return false;
        }
    }

    public final void k(Throwable th) {
        switch (this.f16252e) {
            case 0:
                e0 i6 = i();
                C0952h hVar = (C0952h) this.f16253f;
                Throwable r7 = hVar.r(i6);
                if (hVar.y()) {
                    g gVar = (g) hVar.f16247d;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g.f20278h;
                        Object obj = atomicReferenceFieldUpdater.get(gVar);
                        u uVar = C1375b.f20268c;
                        if (k.a(obj, uVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, uVar, r7)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != uVar) {
                                }
                            }
                            return;
                        } else if (!(obj instanceof Throwable)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, (Object) null)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                                }
                            }
                        } else {
                            return;
                        }
                    }
                }
                hVar.n(r7);
                if (!hVar.y()) {
                    hVar.o();
                    return;
                }
                return;
            case 1:
                ((H) this.f16253f).dispose();
                return;
            case 2:
                ((l) this.f16253f).invoke(th);
                return;
            default:
                Object obj2 = e0.f16239a.get(i());
                boolean z9 = obj2 instanceof C0960p;
                b0 b0Var = (b0) this.f16253f;
                if (z9) {
                    b0Var.h(c.f(((C0960p) obj2).f16264a));
                    return;
                } else {
                    b0Var.h(C0966w.x(obj2));
                    return;
                }
        }
    }
}
