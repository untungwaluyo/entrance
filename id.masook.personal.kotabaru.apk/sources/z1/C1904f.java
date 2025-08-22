package z1;

import A1.c;
import A1.d;
import android.graphics.Color;
import android.graphics.PointF;

/* renamed from: z1.f  reason: case insensitive filesystem */
public final class C1904f implements C1898D {

    /* renamed from: b  reason: collision with root package name */
    public static final C1904f f24607b = new C1904f(0);

    /* renamed from: c  reason: collision with root package name */
    public static final C1904f f24608c = new C1904f(1);

    /* renamed from: d  reason: collision with root package name */
    public static final C1904f f24609d = new C1904f(2);

    /* renamed from: e  reason: collision with root package name */
    public static final C1904f f24610e = new C1904f(3);

    /* renamed from: f  reason: collision with root package name */
    public static final C1904f f24611f = new C1904f(4);

    /* renamed from: g  reason: collision with root package name */
    public static final C1904f f24612g = new C1904f(5);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24613a;

    public /* synthetic */ C1904f(int i6) {
        this.f24613a = i6;
    }

    public final Object a(d dVar, float f9) {
        double d9;
        switch (this.f24613a) {
            case 0:
                boolean z9 = true;
                if (dVar.n0() != 1) {
                    z9 = false;
                }
                if (z9) {
                    dVar.b();
                }
                double w7 = dVar.w();
                double w9 = dVar.w();
                double w10 = dVar.w();
                if (dVar.n0() == 7) {
                    d9 = dVar.w();
                } else {
                    d9 = 1.0d;
                }
                if (z9) {
                    dVar.n();
                }
                if (w7 <= 1.0d && w9 <= 1.0d && w10 <= 1.0d) {
                    w7 *= 255.0d;
                    w9 *= 255.0d;
                    w10 *= 255.0d;
                    if (d9 <= 1.0d) {
                        d9 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) d9, (int) w7, (int) w9, (int) w10));
            case 1:
                return Float.valueOf(n.d(dVar) * f9);
            case 2:
                return Integer.valueOf(Math.round(n.d(dVar) * f9));
            case 3:
                return n.b(dVar, f9);
            case 4:
                int n02 = dVar.n0();
                if (n02 == 1) {
                    return n.b(dVar, f9);
                }
                if (n02 == 3) {
                    return n.b(dVar, f9);
                }
                if (n02 == 7) {
                    PointF pointF = new PointF(((float) dVar.w()) * f9, ((float) dVar.w()) * f9);
                    while (dVar.t()) {
                        dVar.s0();
                    }
                    return pointF;
                }
                throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(c.r(n02)));
            default:
                boolean z10 = true;
                if (dVar.n0() != 1) {
                    z10 = false;
                }
                if (z10) {
                    dVar.b();
                }
                float w11 = (float) dVar.w();
                float w12 = (float) dVar.w();
                while (dVar.t()) {
                    dVar.s0();
                }
                if (z10) {
                    dVar.n();
                }
                return new C1.c((w11 / 100.0f) * f9, (w12 / 100.0f) * f9);
        }
    }
}
