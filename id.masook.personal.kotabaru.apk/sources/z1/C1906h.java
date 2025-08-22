package z1;

import A1.d;
import android.graphics.PointF;
import io.sentry.internal.debugmeta.c;
import z.e;

/* renamed from: z1.h  reason: case insensitive filesystem */
public final class C1906h implements C1898D {

    /* renamed from: a  reason: collision with root package name */
    public static final C1906h f24615a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final c f24616b = c.z("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    /* JADX WARNING: type inference failed for: r0v0, types: [u1.b, java.lang.Object] */
    public final Object a(d dVar, float f9) {
        String str;
        dVar.e();
        String str2 = null;
        String str3 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        int i6 = 0;
        int i9 = 0;
        int i10 = 0;
        boolean z9 = true;
        while (true) {
            int i11 = 3;
            while (dVar.t()) {
                switch (dVar.q0(f24616b)) {
                    case 0:
                        str2 = dVar.y();
                        break;
                    case 1:
                        str = str2;
                        str3 = dVar.y();
                        break;
                    case 2:
                        str = str2;
                        f10 = (float) dVar.w();
                        break;
                    case 3:
                        str = str2;
                        int x = dVar.x();
                        if (x <= 2 && x >= 0) {
                            i11 = e.e(3)[x];
                            break;
                        } else {
                            str2 = str;
                        }
                        break;
                    case 4:
                        String str4 = str2;
                        i6 = dVar.x();
                        break;
                    case 5:
                        String str5 = str2;
                        f11 = (float) dVar.w();
                        break;
                    case 6:
                        String str6 = str2;
                        f12 = (float) dVar.w();
                        break;
                    case 7:
                        String str7 = str2;
                        i9 = n.a(dVar);
                        break;
                    case 8:
                        String str8 = str2;
                        i10 = n.a(dVar);
                        break;
                    case 9:
                        String str9 = str2;
                        f13 = (float) dVar.w();
                        break;
                    case 10:
                        String str10 = str2;
                        z9 = dVar.u();
                        break;
                    case 11:
                        String str11 = str2;
                        dVar.b();
                        pointF = new PointF(((float) dVar.w()) * f9, ((float) dVar.w()) * f9);
                        dVar.n();
                        break;
                    case 12:
                        dVar.b();
                        str = str2;
                        pointF2 = new PointF(((float) dVar.w()) * f9, ((float) dVar.w()) * f9);
                        dVar.n();
                        break;
                    default:
                        dVar.r0();
                        dVar.s0();
                        break;
                }
                str2 = str;
            }
            dVar.p();
            ? obj = new Object();
            obj.f23420a = str2;
            obj.f23421b = str3;
            obj.f23422c = f10;
            obj.f23423d = i11;
            obj.f23424e = i6;
            obj.f23425f = f11;
            obj.f23426g = f12;
            obj.f23427h = i9;
            obj.f23428i = i10;
            obj.j = f13;
            obj.f23429k = z9;
            obj.f23430l = pointF;
            obj.f23431m = pointF2;
            return obj;
        }
    }
}
