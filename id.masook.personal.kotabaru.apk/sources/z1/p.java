package z1;

import A1.d;
import C1.a;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import p1.h;
import s1.l;

public abstract class p {

    /* renamed from: a  reason: collision with root package name */
    public static final c f24636a = c.z("k");

    public static ArrayList a(d dVar, h hVar, float f9, C1898D d9, boolean z9) {
        ArrayList arrayList = new ArrayList();
        if (dVar.n0() == 6) {
            hVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        dVar.e();
        while (dVar.t()) {
            if (dVar.q0(f24636a) != 0) {
                dVar.s0();
            } else if (dVar.n0() == 1) {
                dVar.b();
                if (dVar.n0() == 7) {
                    arrayList.add(o.b(dVar, hVar, f9, d9, false, z9));
                } else {
                    while (dVar.t()) {
                        arrayList.add(o.b(dVar, hVar, f9, d9, true, z9));
                    }
                }
                dVar.n();
            } else {
                arrayList.add(o.b(dVar, hVar, f9, d9, false, z9));
            }
        }
        dVar.p();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i6;
        Object obj;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            i6 = size - 1;
            if (i9 >= i6) {
                break;
            }
            a aVar = (a) arrayList.get(i9);
            i9++;
            a aVar2 = (a) arrayList.get(i9);
            aVar.f521h = Float.valueOf(aVar2.f520g);
            if (aVar.f516c == null && (obj = aVar2.f515b) != null) {
                aVar.f516c = obj;
                if (aVar instanceof l) {
                    ((l) aVar).d();
                }
            }
        }
        a aVar3 = (a) arrayList.get(i6);
        if ((aVar3.f515b == null || aVar3.f516c == null) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
