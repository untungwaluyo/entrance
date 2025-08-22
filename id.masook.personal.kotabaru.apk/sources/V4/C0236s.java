package V4;

import S4.B;
import V3.b;
import X4.c;
import a5.C0263a;
import java.util.Map;

/* renamed from: V4.s  reason: case insensitive filesystem */
public abstract class C0236s extends B {

    /* renamed from: a  reason: collision with root package name */
    public final C0238u f6074a;

    public C0236s(C0238u uVar) {
        this.f6074a = uVar;
    }

    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        Object d9 = d();
        Map map = this.f6074a.f6077a;
        try {
            aVar.e();
            while (aVar.x()) {
                r rVar = (r) map.get(aVar.t0());
                if (rVar == null) {
                    aVar.G0();
                } else {
                    f(d9, aVar, rVar);
                }
            }
            aVar.t();
            return e(d9);
        } catch (IllegalStateException e9) {
            throw new RuntimeException(e9);
        } catch (IllegalAccessException e10) {
            b bVar = c.f6378a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
        }
    }

    public final void c(a5.b bVar, Object obj) {
        if (obj == null) {
            bVar.w();
            return;
        }
        bVar.n();
        try {
            for (r a3 : this.f6074a.f6078b) {
                a3.a(bVar, obj);
            }
            bVar.r();
        } catch (IllegalAccessException e9) {
            b bVar2 = c.f6378a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.13.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e9);
        }
    }

    public abstract Object d();

    public abstract Object e(Object obj);

    public abstract void f(Object obj, C0263a aVar, r rVar);
}
