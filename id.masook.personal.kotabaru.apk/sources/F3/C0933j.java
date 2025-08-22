package f3;

import I2.D;
import V2.C0217b;
import y1.C1868e;

/* renamed from: f3.j  reason: case insensitive filesystem */
public final class C0933j {

    /* renamed from: a  reason: collision with root package name */
    public final C0939p f16151a = new C0939p();

    public C0933j() {
    }

    public final void a(Object obj) {
        this.f16151a.m(obj);
    }

    public final void b(Exception exc) {
        C0939p pVar = this.f16151a;
        pVar.getClass();
        D.h(exc, "Exception must not be null");
        synchronized (pVar.f16170a) {
            try {
                if (!pVar.f16172c) {
                    pVar.f16172c = true;
                    pVar.f16175f = exc;
                    pVar.f16171b.f(pVar);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final void c(Object obj) {
        this.f16151a.o(obj);
    }

    public C0933j(C1868e eVar) {
        eVar.r(new C0217b(this));
    }
}
