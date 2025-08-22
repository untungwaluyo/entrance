package z1;

import A1.d;
import android.graphics.Color;
import android.graphics.PointF;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import z.e;

public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static final c f24632a = c.z("x", "y");

    public static int a(d dVar) {
        dVar.b();
        int w7 = (int) (dVar.w() * 255.0d);
        int w9 = (int) (dVar.w() * 255.0d);
        int w10 = (int) (dVar.w() * 255.0d);
        while (dVar.t()) {
            dVar.s0();
        }
        dVar.n();
        return Color.argb(255, w7, w9, w10);
    }

    public static PointF b(d dVar, float f9) {
        int d9 = e.d(dVar.n0());
        if (d9 == 0) {
            dVar.b();
            float w7 = (float) dVar.w();
            float w9 = (float) dVar.w();
            while (dVar.n0() != 2) {
                dVar.s0();
            }
            dVar.n();
            return new PointF(w7 * f9, w9 * f9);
        } else if (d9 == 2) {
            dVar.e();
            float f10 = 0.0f;
            float f11 = 0.0f;
            while (dVar.t()) {
                int q02 = dVar.q0(f24632a);
                if (q02 == 0) {
                    f10 = d(dVar);
                } else if (q02 != 1) {
                    dVar.r0();
                    dVar.s0();
                } else {
                    f11 = d(dVar);
                }
            }
            dVar.p();
            return new PointF(f10 * f9, f11 * f9);
        } else if (d9 == 6) {
            float w10 = (float) dVar.w();
            float w11 = (float) dVar.w();
            while (dVar.t()) {
                dVar.s0();
            }
            return new PointF(w10 * f9, w11 * f9);
        } else {
            throw new IllegalArgumentException("Unknown point starts with ".concat(A1.c.r(dVar.n0())));
        }
    }

    public static ArrayList c(d dVar, float f9) {
        ArrayList arrayList = new ArrayList();
        dVar.b();
        while (dVar.n0() == 1) {
            dVar.b();
            arrayList.add(b(dVar, f9));
            dVar.n();
        }
        dVar.n();
        return arrayList;
    }

    public static float d(d dVar) {
        int n02 = dVar.n0();
        int d9 = e.d(n02);
        if (d9 == 0) {
            dVar.b();
            float w7 = (float) dVar.w();
            while (dVar.t()) {
                dVar.s0();
            }
            dVar.n();
            return w7;
        } else if (d9 == 6) {
            return (float) dVar.w();
        } else {
            throw new IllegalArgumentException("Unknown value for token of type ".concat(A1.c.r(n02)));
        }
    }
}
