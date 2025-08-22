package androidx.lifecycle;

import K5.h;
import d.e;
import kotlin.jvm.internal.k;

public final class O implements C0320t, AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final String f7575a;

    /* renamed from: b  reason: collision with root package name */
    public final N f7576b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7577c;

    public O(String str, N n5) {
        this.f7575a = str;
        this.f7576b = n5;
    }

    public final void a(C0322v vVar, C0315n nVar) {
        if (nVar == C0315n.ON_DESTROY) {
            this.f7577c = false;
            vVar.h().f(this);
        }
    }

    public final void b(h hVar, C0324x xVar) {
        k.f(hVar, "registry");
        k.f(xVar, "lifecycle");
        if (!this.f7577c) {
            this.f7577c = true;
            xVar.a(this);
            hVar.F(this.f7575a, (e) this.f7576b.f7574a.f670b);
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    public final void close() {
    }
}
