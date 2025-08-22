package R8;

import K5.h;
import java.util.concurrent.Executor;
import q8.C1621E;

/* renamed from: R8.l  reason: case insensitive filesystem */
public final class C0176l implements C0168d {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f5188a;

    /* renamed from: b  reason: collision with root package name */
    public final C0168d f5189b;

    public C0176l(Executor executor, C0168d dVar) {
        this.f5188a = executor;
        this.f5189b = dVar;
    }

    public final void cancel() {
        this.f5189b.cancel();
    }

    public final void n0(C0171g gVar) {
        this.f5189b.n0(new h((C0168d) this, gVar, 21));
    }

    /* renamed from: r */
    public final C0168d clone() {
        return new C0176l(this.f5188a, this.f5189b.r());
    }

    public final boolean u() {
        return this.f5189b.u();
    }

    public final C1621E x() {
        return this.f5189b.x();
    }
}
