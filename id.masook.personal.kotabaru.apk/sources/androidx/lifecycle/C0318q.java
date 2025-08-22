package androidx.lifecycle;

import L7.i;
import f8.C0964u;
import f8.C0966w;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;

/* renamed from: androidx.lifecycle.q  reason: case insensitive filesystem */
public final class C0318q implements C0320t, C0964u {

    /* renamed from: a  reason: collision with root package name */
    public final C0324x f7634a;

    /* renamed from: b  reason: collision with root package name */
    public final i f7635b;

    public C0318q(C0324x xVar, i iVar) {
        k.f(iVar, "coroutineContext");
        this.f7634a = xVar;
        this.f7635b = iVar;
        if (xVar.f7642d == C0316o.f7626a) {
            C0966w.f(iVar, (CancellationException) null);
        }
    }

    public final void a(C0322v vVar, C0315n nVar) {
        C0324x xVar = this.f7634a;
        if (xVar.f7642d.compareTo(C0316o.f7626a) <= 0) {
            xVar.f(this);
            C0966w.f(this.f7635b, (CancellationException) null);
        }
    }

    public final i n() {
        return this.f7635b;
    }
}
