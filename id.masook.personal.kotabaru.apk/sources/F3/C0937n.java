package f3;

import E2.e;
import V2.d;
import b3.C0367k1;
import java.util.concurrent.Executor;

/* renamed from: f3.n  reason: case insensitive filesystem */
public final class C0937n implements C0938o, C0929f, C0928e, C0926c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16166a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f16167b;

    /* renamed from: c  reason: collision with root package name */
    public final Executor f16168c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f16169d;

    public C0937n(d dVar, C0926c cVar) {
        this.f16166a = 0;
        this.f16167b = new Object();
        this.f16168c = dVar;
        this.f16169d = cVar;
    }

    private final void c(C0939p pVar) {
        synchronized (this.f16167b) {
        }
        this.f16168c.execute(new C0367k1((Object) this, (Object) pVar, 8));
    }

    private final void d(C0939p pVar) {
        if (!pVar.j() && !pVar.f16173d) {
            synchronized (this.f16167b) {
                try {
                    if (((C0928e) this.f16169d) != null) {
                        this.f16168c.execute(new C0367k1((Object) this, (Object) pVar, 9));
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
    }

    private final void e(C0939p pVar) {
        if (pVar.j()) {
            synchronized (this.f16167b) {
                try {
                    if (((C0929f) this.f16169d) != null) {
                        this.f16168c.execute(new C0367k1((Object) this, (Object) pVar, 10));
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void a(C0939p pVar) {
        switch (this.f16166a) {
            case 0:
                if (pVar.f16173d) {
                    synchronized (this.f16167b) {
                        try {
                            if (((C0926c) this.f16169d) != null) {
                                e eVar = new e((Object) this, 24);
                                ((d) this.f16168c).getClass();
                                eVar.run();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            while (true) {
                                throw th;
                                break;
                            }
                        }
                    }
                } else {
                    return;
                }
            case 1:
                c(pVar);
                return;
            case 2:
                d(pVar);
                return;
            case 3:
                e(pVar);
                return;
            default:
                this.f16168c.execute(new C0367k1((Object) this, (Object) pVar, 11));
                return;
        }
    }

    public void b() {
        ((C0939p) this.f16169d).n();
    }

    public void i(Object obj) {
        ((C0939p) this.f16169d).m(obj);
    }

    public void o(Exception exc) {
        ((C0939p) this.f16169d).l(exc);
    }

    public C0937n(Executor executor, C0927d dVar) {
        this.f16166a = 1;
        this.f16167b = new Object();
        this.f16168c = executor;
        this.f16169d = dVar;
    }

    public C0937n(Executor executor, C0928e eVar) {
        this.f16166a = 2;
        this.f16167b = new Object();
        this.f16168c = executor;
        this.f16169d = eVar;
    }

    public C0937n(Executor executor, C0929f fVar) {
        this.f16166a = 3;
        this.f16167b = new Object();
        this.f16168c = executor;
        this.f16169d = fVar;
    }

    public C0937n(Executor executor, C0932i iVar, C0939p pVar) {
        this.f16166a = 4;
        this.f16168c = executor;
        this.f16167b = iVar;
        this.f16169d = pVar;
    }
}
