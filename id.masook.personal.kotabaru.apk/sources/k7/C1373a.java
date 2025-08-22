package k7;

import I0.C0053j;
import L7.d;
import L7.g;
import L7.h;
import L7.i;
import Q2.e;
import V7.l;
import V7.p;
import f8.C0955k;
import f8.C0957m;
import f8.C0958n;
import f8.C0962s;
import f8.C0966w;
import f8.H;
import f8.X;
import f8.e0;
import h8.b;
import h8.z;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;
import y1.C1867d;

/* renamed from: k7.a  reason: case insensitive filesystem */
public final class C1373a implements z, X {

    /* renamed from: a  reason: collision with root package name */
    public final C1867d f20263a;

    /* renamed from: b  reason: collision with root package name */
    public final C0957m f20264b;

    public C1373a() {
        C1867d dVar = new C1867d(29);
        C0958n a3 = C0966w.a();
        this.f20263a = dVar;
        this.f20264b = a3;
    }

    public final boolean b() {
        return ((e0) this.f20264b).b();
    }

    public final H c(boolean z9, boolean z10, C0053j jVar) {
        return ((e0) this.f20264b).c(z9, z10, jVar);
    }

    public final H d(l lVar) {
        return ((e0) this.f20264b).d(lVar);
    }

    public final boolean f(Throwable th) {
        return ((b) this.f20263a.f24375b).f((Throwable) null);
    }

    public final h getKey() {
        this.f20264b.getClass();
        return C0962s.f16272b;
    }

    public final boolean isCancelled() {
        return ((e0) this.f20264b).isCancelled();
    }

    public final Object j(d dVar, Object obj) {
        ((C0958n) this.f20264b).R(Boolean.TRUE);
        return ((b) this.f20263a.f24375b).j(dVar, obj);
    }

    public final i o(i iVar) {
        k.g(iVar, "context");
        e0 e0Var = (e0) this.f20264b;
        e0Var.getClass();
        return e.w(e0Var, iVar);
    }

    public final C0955k p(e0 e0Var) {
        return ((e0) this.f20264b).p(e0Var);
    }

    public final i r(h hVar) {
        k.g(hVar, "key");
        e0 e0Var = (e0) this.f20264b;
        e0Var.getClass();
        return e.s(e0Var, hVar);
    }

    public final boolean start() {
        return ((e0) this.f20264b).start();
    }

    public final CancellationException t() {
        return ((e0) this.f20264b).t();
    }

    public final g u(h hVar) {
        k.g(hVar, "key");
        e0 e0Var = (e0) this.f20264b;
        e0Var.getClass();
        return e.f(e0Var, hVar);
    }

    public final Object w(Object obj, p pVar) {
        e0 e0Var = (e0) this.f20264b;
        e0Var.getClass();
        return pVar.invoke(obj, e0Var);
    }
}
