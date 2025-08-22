package h3;

import android.support.v4.media.session.h;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import u0.C1750a;
import u0.b;

/* renamed from: h3.a  reason: case insensitive filesystem */
public abstract class C1041a {

    /* renamed from: a  reason: collision with root package name */
    public static final LinearInterpolator f16918a = new LinearInterpolator();

    /* renamed from: b  reason: collision with root package name */
    public static final C1750a f16919b = new C1750a(1);

    /* renamed from: c  reason: collision with root package name */
    public static final C1750a f16920c = new C1750a(0);

    /* renamed from: d  reason: collision with root package name */
    public static final C1750a f16921d = new b(C1750a.f23414e);

    /* JADX WARNING: type inference failed for: r0v3, types: [u0.b, u0.a] */
    static {
        new DecelerateInterpolator();
    }

    public static float a(float f9, float f10, float f11) {
        return h.g(f10, f9, f11, f9);
    }

    public static float b(float f9, float f10, float f11, float f12, float f13) {
        if (f13 <= f11) {
            return f9;
        }
        if (f13 >= f12) {
            return f10;
        }
        return a(f9, f10, (f13 - f11) / (f12 - f11));
    }

    public static int c(float f9, int i6, int i9) {
        return Math.round(f9 * ((float) (i9 - i6))) + i6;
    }
}
