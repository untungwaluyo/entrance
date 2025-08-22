package z1;

import A1.e;
import B1.m;
import C1.a;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import k4.u0;
import p1.h;
import s1.l;
import v1.C1783b;
import v1.C1784c;

/* renamed from: z1.a  reason: case insensitive filesystem */
public abstract class C1899a {

    /* renamed from: a  reason: collision with root package name */
    public static final c f24598a = c.z("k", "x", "y");

    public static V1.c a(e eVar, h hVar) {
        boolean z9;
        ArrayList arrayList = new ArrayList();
        if (eVar.n0() == 1) {
            eVar.b();
            while (eVar.t()) {
                if (eVar.n0() == 3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                arrayList.add(new l(hVar, o.b(eVar, hVar, m.c(), C1904f.f24610e, z9, false)));
            }
            eVar.n();
            p.b(arrayList);
        } else {
            arrayList.add(new a(n.b(eVar, m.c())));
        }
        return new V1.c(arrayList);
    }

    public static v1.e b(e eVar, h hVar) {
        eVar.e();
        V1.c cVar = null;
        C1783b bVar = null;
        C1783b bVar2 = null;
        boolean z9 = false;
        while (eVar.n0() != 4) {
            int q02 = eVar.q0(f24598a);
            if (q02 != 0) {
                if (q02 != 1) {
                    if (q02 != 2) {
                        eVar.r0();
                        eVar.s0();
                    } else if (eVar.n0() == 6) {
                        eVar.s0();
                    } else {
                        bVar2 = u0.t(eVar, hVar, true);
                    }
                } else if (eVar.n0() == 6) {
                    eVar.s0();
                } else {
                    bVar = u0.t(eVar, hVar, true);
                }
                z9 = true;
            } else {
                cVar = a(eVar, hVar);
            }
        }
        eVar.p();
        if (z9) {
            hVar.a("Lottie doesn't support expressions.");
        }
        if (cVar != null) {
            return cVar;
        }
        return new C1784c(bVar, bVar2);
    }
}
