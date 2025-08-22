package J1;

import Z1.g;
import d2.f;

public final class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3047a;

    /* renamed from: b  reason: collision with root package name */
    public final g f3048b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f3049c;

    public /* synthetic */ o(r rVar, g gVar, int i6) {
        this.f3047a = i6;
        this.f3049c = rVar;
        this.f3048b = gVar;
    }

    private final void a() {
        g gVar = this.f3048b;
        gVar.f6611a.a();
        synchronized (gVar.f6612b) {
            synchronized (this.f3049c) {
                try {
                    q qVar = this.f3049c.f3054a;
                    g gVar2 = this.f3048b;
                    qVar.getClass();
                    if (qVar.f3052a.contains(new p(gVar2, f.f15661b))) {
                        r rVar = this.f3049c;
                        g gVar3 = this.f3048b;
                        rVar.getClass();
                        gVar3.h(rVar.f3069q, 5);
                    }
                    this.f3049c.d();
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void run() {
        switch (this.f3047a) {
            case 0:
                a();
                return;
            default:
                g gVar = this.f3048b;
                gVar.f6611a.a();
                synchronized (gVar.f6612b) {
                    synchronized (this.f3049c) {
                        try {
                            q qVar = this.f3049c.f3054a;
                            g gVar2 = this.f3048b;
                            qVar.getClass();
                            if (qVar.f3052a.contains(new p(gVar2, f.f15661b))) {
                                this.f3049c.f3071s.a();
                                r rVar = this.f3049c;
                                g gVar3 = this.f3048b;
                                rVar.getClass();
                                gVar3.i(rVar.f3071s, rVar.f3067o, rVar.f3074v);
                                this.f3049c.j(this.f3048b);
                            }
                            this.f3049c.d();
                        } catch (Throwable th) {
                            while (true) {
                                throw th;
                                break;
                            }
                        }
                    }
                }
                return;
        }
    }
}
