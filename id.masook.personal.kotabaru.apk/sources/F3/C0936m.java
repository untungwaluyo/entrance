package f3;

import b3.C0367k1;
import java.util.concurrent.Executor;

/* renamed from: f3.m  reason: case insensitive filesystem */
public final class C0936m implements C0938o, C0929f, C0928e, C0926c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16162a;

    /* renamed from: b  reason: collision with root package name */
    public final Executor f16163b;

    /* renamed from: c  reason: collision with root package name */
    public final C0924a f16164c;

    /* renamed from: d  reason: collision with root package name */
    public final C0939p f16165d;

    public /* synthetic */ C0936m(Executor executor, C0924a aVar, C0939p pVar, int i6) {
        this.f16162a = i6;
        this.f16163b = executor;
        this.f16164c = aVar;
        this.f16165d = pVar;
    }

    public final void a(C0939p pVar) {
        switch (this.f16162a) {
            case 0:
                this.f16163b.execute(new C0367k1((Object) this, (Object) pVar, 6));
                return;
            default:
                this.f16163b.execute(new C0367k1((Object) this, (Object) pVar, 7));
                return;
        }
    }

    public void b() {
        this.f16165d.n();
    }

    public void i(Object obj) {
        this.f16165d.m(obj);
    }

    public void o(Exception exc) {
        this.f16165d.l(exc);
    }
}
