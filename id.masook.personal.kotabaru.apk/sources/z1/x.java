package z1;

import A1.d;
import B1.g;
import android.graphics.PointF;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.Collections;
import u1.C1751a;
import w1.C1819k;

public final class x implements C1898D {

    /* renamed from: a  reason: collision with root package name */
    public static final x f24649a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final c f24650b = c.z("c", "v", "i", "o");

    public final Object a(d dVar, float f9) {
        if (dVar.n0() == 1) {
            dVar.b();
        }
        dVar.e();
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        boolean z9 = false;
        while (dVar.t()) {
            int q02 = dVar.q0(f24650b);
            if (q02 == 0) {
                z9 = dVar.u();
            } else if (q02 == 1) {
                arrayList = n.c(dVar, f9);
            } else if (q02 == 2) {
                arrayList2 = n.c(dVar, f9);
            } else if (q02 != 3) {
                dVar.r0();
                dVar.s0();
            } else {
                arrayList3 = n.c(dVar, f9);
            }
        }
        dVar.p();
        if (dVar.n0() == 2) {
            dVar.n();
        }
        if (arrayList == null || arrayList2 == null || arrayList3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        } else if (arrayList.isEmpty()) {
            return new C1819k(new PointF(), false, Collections.emptyList());
        } else {
            int size = arrayList.size();
            PointF pointF = (PointF) arrayList.get(0);
            ArrayList arrayList4 = new ArrayList(size);
            for (int i6 = 1; i6 < size; i6++) {
                PointF pointF2 = (PointF) arrayList.get(i6);
                int i9 = i6 - 1;
                arrayList4.add(new C1751a(g.a((PointF) arrayList.get(i9), (PointF) arrayList3.get(i9)), g.a(pointF2, (PointF) arrayList2.get(i6)), pointF2));
            }
            if (z9) {
                PointF pointF3 = (PointF) arrayList.get(0);
                int i10 = size - 1;
                arrayList4.add(new C1751a(g.a((PointF) arrayList.get(i10), (PointF) arrayList3.get(i10)), g.a(pointF3, (PointF) arrayList2.get(0)), pointF3));
            }
            return new C1819k(pointF, z9, arrayList4);
        }
    }
}
