package k8;

import L7.i;
import N7.c;
import N7.d;
import f8.C0960p;
import f8.C0966w;
import f8.D;
import f8.O;
import f8.m0;
import f8.r;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class g extends D implements d, L7.d {

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f20278h = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: d  reason: collision with root package name */
    public final r f20279d;

    /* renamed from: e  reason: collision with root package name */
    public final c f20280e;

    /* renamed from: f  reason: collision with root package name */
    public Object f20281f = C1375b.f20267b;

    /* renamed from: g  reason: collision with root package name */
    public final Object f20282g;

    public g(r rVar, c cVar) {
        super(-1);
        this.f20279d = rVar;
        this.f20280e = cVar;
        this.f20282g = C1375b.m(cVar.getContext());
    }

    public final d e() {
        return this.f20280e;
    }

    public final i getContext() {
        return this.f20280e.getContext();
    }

    public final void h(Object obj) {
        Object obj2;
        i context;
        Object n5;
        Throwable a3 = H7.i.a(obj);
        if (a3 == null) {
            obj2 = obj;
        } else {
            obj2 = new C0960p(a3, false);
        }
        c cVar = this.f20280e;
        i context2 = cVar.getContext();
        r rVar = this.f20279d;
        if (C1375b.j(rVar, context2)) {
            this.f20281f = obj2;
            this.f16197c = 0;
            C1375b.i(rVar, cVar.getContext(), this);
            return;
        }
        O a7 = m0.a();
        if (a7.u0()) {
            this.f20281f = obj2;
            this.f16197c = 0;
            a7.r0(this);
            return;
        }
        a7.t0(true);
        try {
            context = cVar.getContext();
            n5 = C1375b.n(context, this.f20282g);
            cVar.h(obj);
            C1375b.g(context, n5);
            do {
            } while (a7.w0());
        } catch (Throwable th) {
            a7.q0(true);
            throw th;
        }
        a7.q0(true);
    }

    public final Object i() {
        Object obj = this.f20281f;
        this.f20281f = C1375b.f20267b;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f20279d + ", " + C0966w.w(this.f20280e) + ']';
    }

    public final L7.d c() {
        return this;
    }
}
