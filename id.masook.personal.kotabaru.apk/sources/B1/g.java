package B1;

import android.graphics.Path;
import android.graphics.PointF;
import android.support.v4.media.session.h;
import java.util.ArrayList;
import r1.k;
import u1.C1751a;
import u1.C1755e;
import w1.C1819k;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public static final PointF f358a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f9, float f10, float f11) {
        return Math.max(f10, Math.min(f11, f9));
    }

    public static int c(int i6) {
        return Math.max(0, Math.min(255, i6));
    }

    public static int d(float f9, float f10) {
        boolean z9;
        int i6 = (int) f9;
        int i9 = (int) f10;
        int i10 = i6 / i9;
        if ((i6 ^ i9) >= 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        int i11 = i6 % i9;
        if (!z9 && i11 != 0) {
            i10--;
        }
        return i6 - (i9 * i10);
    }

    public static void e(C1819k kVar, Path path) {
        path.reset();
        PointF pointF = kVar.f23855b;
        path.moveTo(pointF.x, pointF.y);
        PointF pointF2 = f358a;
        pointF2.set(pointF.x, pointF.y);
        int i6 = 0;
        while (true) {
            ArrayList arrayList = kVar.f23854a;
            if (i6 >= arrayList.size()) {
                break;
            }
            C1751a aVar = (C1751a) arrayList.get(i6);
            PointF pointF3 = aVar.f23417a;
            boolean equals = pointF3.equals(pointF2);
            PointF pointF4 = aVar.f23418b;
            PointF pointF5 = aVar.f23419c;
            if (!equals || !pointF4.equals(pointF5)) {
                path.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            } else {
                path.lineTo(pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i6++;
        }
        if (kVar.f23856c) {
            path.close();
        }
    }

    public static float f(float f9, float f10, float f11) {
        return h.g(f10, f9, f11, f9);
    }

    public static void g(C1755e eVar, int i6, ArrayList arrayList, C1755e eVar2, k kVar) {
        if (eVar.a(i6, kVar.getName())) {
            String name = kVar.getName();
            C1755e eVar3 = new C1755e(eVar2);
            eVar3.f23442a.add(name);
            C1755e eVar4 = new C1755e(eVar3);
            eVar4.f23443b = kVar;
            arrayList.add(eVar4);
        }
    }
}
