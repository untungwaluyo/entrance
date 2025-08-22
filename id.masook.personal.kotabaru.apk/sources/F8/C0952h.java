package f8;

import H7.r;
import L7.i;
import M7.a;
import N7.d;
import V7.l;
import V7.q;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k8.C1375b;
import k8.g;
import k8.s;
import k8.u;
import kotlin.jvm.internal.k;

/* renamed from: f8.h  reason: case insensitive filesystem */
public class C0952h extends D implements C0950f, d, s0 {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16244f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16245g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f16246h;
    private volatile /* synthetic */ int _decisionAndIndex$volatile = 536870911;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile = C0946b.f16225a;

    /* renamed from: d  reason: collision with root package name */
    public final L7.d f16247d;

    /* renamed from: e  reason: collision with root package name */
    public final i f16248e;

    static {
        Class<C0952h> cls = C0952h.class;
        f16244f = AtomicIntegerFieldUpdater.newUpdater(cls, "_decisionAndIndex$volatile");
        Class<Object> cls2 = Object.class;
        f16245g = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state$volatile");
        f16246h = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_parentHandle$volatile");
    }

    public C0952h(int i6, L7.d dVar) {
        super(i6);
        this.f16247d = dVar;
        this.f16248e = dVar.getContext();
    }

    public static Object E(j0 j0Var, Object obj, int i6, q qVar) {
        C0949e eVar;
        if ((obj instanceof C0960p) || !C0966w.p(i6)) {
            return obj;
        }
        if (qVar == null && !(j0Var instanceof C0949e)) {
            return obj;
        }
        if (j0Var instanceof C0949e) {
            eVar = (C0949e) j0Var;
        } else {
            eVar = null;
        }
        return new C0959o(obj, eVar, qVar, (CancellationException) null, 16);
    }

    public static void z(j0 j0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + j0Var + ", already has " + obj).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        g gVar;
        L7.d dVar = this.f16247d;
        Throwable th = null;
        if (dVar instanceof g) {
            gVar = (g) dVar;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            loop0:
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g.f20278h;
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                u uVar = C1375b.f20268c;
                if (obj == uVar) {
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(gVar, uVar, this)) {
                            break loop0;
                        } else if (atomicReferenceFieldUpdater.get(gVar) != uVar) {
                        }
                    }
                } else if (obj instanceof Throwable) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, (Object) null)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = obj;
                } else {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
            }
            if (th != null) {
                o();
                n(th);
            }
        }
    }

    public final void C(Object obj, int i6, q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16245g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof j0) {
                Object E9 = E((j0) obj2, obj, i6, qVar);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, E9)) {
                        if (!y()) {
                            o();
                        }
                        p(i6);
                        return;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
            } else {
                if (obj2 instanceof C0953i) {
                    C0953i iVar = (C0953i) obj2;
                    iVar.getClass();
                    if (C0953i.f16250c.compareAndSet(iVar, 0, 1)) {
                        if (qVar != null) {
                            k(qVar, iVar.f16264a, obj);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        }
    }

    public final void D(r rVar) {
        g gVar;
        r rVar2;
        int i6;
        r rVar3 = r.f2055a;
        L7.d dVar = this.f16247d;
        if (dVar instanceof g) {
            gVar = (g) dVar;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            rVar2 = gVar.f20279d;
        } else {
            rVar2 = null;
        }
        if (rVar2 == rVar) {
            i6 = 4;
        } else {
            i6 = this.f16197c;
        }
        C(rVar3, i6, (q) null);
    }

    public final void a(s sVar, int i6) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        do {
            atomicIntegerFieldUpdater = f16244f;
            i9 = atomicIntegerFieldUpdater.get(this);
            if ((i9 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, ((i9 >> 29) << 29) + i6));
        x(sVar);
    }

    public final void b(CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16245g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof j0) {
                throw new IllegalStateException("Not completed");
            } else if (!(obj instanceof C0960p)) {
                if (obj instanceof C0959o) {
                    C0959o oVar = (C0959o) obj;
                    if (oVar.f16261e == null) {
                        C0959o a3 = C0959o.a(oVar, (C0949e) null, cancellationException, 15);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a3)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                            }
                        }
                        C0949e eVar = oVar.f16258b;
                        if (eVar != null) {
                            j(eVar, cancellationException);
                        }
                        q qVar = oVar.f16259c;
                        if (qVar != null) {
                            k(qVar, cancellationException, oVar.f16257a);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("Must be called at most once");
                }
                C0959o oVar2 = new C0959o(obj, (C0949e) null, (q) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            } else {
                return;
            }
        }
    }

    public final L7.d c() {
        return this.f16247d;
    }

    public final Throwable d(Object obj) {
        Throwable d9 = super.d(obj);
        if (d9 != null) {
            return d9;
        }
        return null;
    }

    public final d e() {
        L7.d dVar = this.f16247d;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public final Object f(Object obj) {
        if (obj instanceof C0959o) {
            return ((C0959o) obj).f16257a;
        }
        return obj;
    }

    public final i getContext() {
        return this.f16248e;
    }

    public final void h(Object obj) {
        Throwable a3 = H7.i.a(obj);
        if (a3 != null) {
            obj = new C0960p(a3, false);
        }
        C(obj, this.f16197c, (q) null);
    }

    public final Object i() {
        return f16245g.get(this);
    }

    public final void j(C0949e eVar, Throwable th) {
        try {
            switch (eVar.f16237a) {
                case 0:
                    ((ScheduledFuture) eVar.f16238b).cancel(false);
                    return;
                case 1:
                    ((l) eVar.f16238b).invoke(th);
                    return;
                default:
                    ((H) eVar.f16238b).dispose();
                    return;
            }
        } catch (Throwable th2) {
            C0966w.n(this.f16248e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(q qVar, Throwable th, Object obj) {
        i iVar = this.f16248e;
        try {
            qVar.a(th, obj, iVar);
        } catch (Throwable th2) {
            C0966w.n(iVar, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final u l(Object obj, q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16245g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z9 = obj2 instanceof j0;
            u uVar = C0966w.f16281a;
            if (z9) {
                Object E9 = E((j0) obj2, obj, this.f16197c, qVar);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, E9)) {
                        if (y()) {
                            return uVar;
                        }
                        o();
                        return uVar;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
            } else {
                boolean z10 = obj2 instanceof C0959o;
                return null;
            }
        }
    }

    public final void m(s sVar, Throwable th) {
        i iVar = this.f16248e;
        int i6 = f16244f.get(this) & 536870911;
        if (i6 != 536870911) {
            try {
                sVar.g(i6, iVar);
            } catch (Throwable th2) {
                C0966w.n(iVar, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
            }
        } else {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
    }

    public final boolean n(Throwable th) {
        Throwable th2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16245g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z9 = false;
            if (!(obj instanceof j0)) {
                return false;
            }
            if ((obj instanceof C0949e) || (obj instanceof s)) {
                z9 = true;
            }
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            C0960p pVar = new C0960p(th2, z9);
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, pVar)) {
                    j0 j0Var = (j0) obj;
                    if (j0Var instanceof C0949e) {
                        j((C0949e) obj, th);
                    } else if (j0Var instanceof s) {
                        m((s) obj, th);
                    }
                    if (!y()) {
                        o();
                    }
                    p(this.f16197c);
                    return true;
                } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
        }
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16246h;
        H h5 = (H) atomicReferenceFieldUpdater.get(this);
        if (h5 != null) {
            h5.dispose();
            atomicReferenceFieldUpdater.set(this, i0.f16251a);
        }
    }

    public final void p(int i6) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        boolean z9;
        do {
            atomicIntegerFieldUpdater = f16244f;
            i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = i9 >> 29;
            if (i10 != 0) {
                if (i10 == 1) {
                    L7.d dVar = this.f16247d;
                    if (i6 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z9 || !(dVar instanceof g) || C0966w.p(i6) != C0966w.p(this.f16197c)) {
                        C0966w.t(this, dVar, z9);
                        return;
                    }
                    g gVar = (g) dVar;
                    r rVar = gVar.f20279d;
                    i context = gVar.f20280e.getContext();
                    if (C1375b.j(rVar, context)) {
                        C1375b.i(rVar, context, this);
                        return;
                    }
                    O a3 = m0.a();
                    if (a3.u0()) {
                        a3.r0(this);
                        return;
                    }
                    a3.t0(true);
                    try {
                        C0966w.t(this, dVar, true);
                        do {
                        } while (a3.w0());
                    } catch (Throwable th) {
                        a3.q0(true);
                        throw th;
                    }
                    a3.q0(true);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i9, 1073741824 + (536870911 & i9)));
    }

    public final void q(Object obj, q qVar) {
        C(obj, this.f16197c, qVar);
    }

    public Throwable r(e0 e0Var) {
        return e0Var.t();
    }

    public final void s(Object obj) {
        p(this.f16197c);
    }

    public final Object t() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        boolean y8 = y();
        do {
            atomicIntegerFieldUpdater = f16244f;
            i6 = atomicIntegerFieldUpdater.get(this);
            int i9 = i6 >> 29;
            if (i9 != 0) {
                if (i9 == 2) {
                    if (y8) {
                        B();
                    }
                    Object obj = f16245g.get(this);
                    if (!(obj instanceof C0960p)) {
                        if (C0966w.p(this.f16197c)) {
                            X x = (X) this.f16248e.u(C0962s.f16272b);
                            if (x != null && !x.b()) {
                                CancellationException t2 = x.t();
                                b(t2);
                                throw t2;
                            }
                        }
                        return f(obj);
                    }
                    throw ((C0960p) obj).f16264a;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 536870912 + (536870911 & i6)));
        if (((H) f16246h.get(this)) == null) {
            v();
        }
        if (y8) {
            B();
        }
        return a.f4149a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(A());
        sb.append('(');
        sb.append(C0966w.w(this.f16247d));
        sb.append("){");
        Object obj = f16245g.get(this);
        if (obj instanceof j0) {
            str = "Active";
        } else if (obj instanceof C0953i) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(C0966w.l(this));
        return sb.toString();
    }

    public final void u() {
        H v9 = v();
        if (v9 != null && !(f16245g.get(this) instanceof j0)) {
            v9.dispose();
            f16246h.set(this, i0.f16251a);
        }
    }

    public final H v() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        X x = (X) this.f16248e.u(C0962s.f16272b);
        if (x == null) {
            return null;
        }
        H o5 = C0966w.o(x, true, new C0954j(this, 0));
        do {
            atomicReferenceFieldUpdater = f16246h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, o5) || atomicReferenceFieldUpdater.get(this) != null) {
                return o5;
            }
            atomicReferenceFieldUpdater = f16246h;
            break;
        } while (atomicReferenceFieldUpdater.get(this) != null);
        return o5;
    }

    public final void w(l lVar) {
        x(new C0949e(lVar, 1));
    }

    public final void x(j0 j0Var) {
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f16245g;
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0946b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, j0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            Throwable th = null;
            if ((obj instanceof C0949e) || (obj instanceof s)) {
                z(j0Var, obj);
            } else if (obj instanceof C0960p) {
                C0960p pVar = (C0960p) obj;
                pVar.getClass();
                if (!C0960p.f16263b.compareAndSet(pVar, 0, 1)) {
                    z(j0Var, obj);
                    throw null;
                } else if (obj instanceof C0953i) {
                    if (!(obj instanceof C0960p)) {
                        pVar = null;
                    }
                    if (pVar != null) {
                        th = pVar.f16264a;
                    }
                    if (j0Var instanceof C0949e) {
                        j((C0949e) j0Var, th);
                        return;
                    }
                    k.d(j0Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                    m((s) j0Var, th);
                    return;
                } else {
                    return;
                }
            } else if (obj instanceof C0959o) {
                C0959o oVar = (C0959o) obj;
                if (oVar.f16258b != null) {
                    z(j0Var, obj);
                    throw null;
                } else if (!(j0Var instanceof s)) {
                    k.d(j0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    C0949e eVar = (C0949e) j0Var;
                    Throwable th2 = oVar.f16261e;
                    if (th2 != null) {
                        j(eVar, th2);
                        return;
                    }
                    C0959o a3 = C0959o.a(oVar, eVar, (CancellationException) null, 29);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a3)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    return;
                } else {
                    return;
                }
            } else if (!(j0Var instanceof s)) {
                k.d(j0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C0959o oVar2 = new C0959o(obj, (C0949e) j0Var, (q) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            } else {
                return;
            }
        }
        z(j0Var, obj);
        throw null;
    }

    public final boolean y() {
        if (this.f16197c == 2) {
            L7.d dVar = this.f16247d;
            k.d(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (g.f20278h.get((g) dVar) != null) {
                return true;
            }
        }
        return false;
    }
}
