package V;

import M.c;
import android.graphics.Rect;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public final class b0 extends f0 {

    /* renamed from: e  reason: collision with root package name */
    public static Field f5826e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f5827f = false;

    /* renamed from: g  reason: collision with root package name */
    public static Constructor f5828g = null;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f5829h = false;

    /* renamed from: c  reason: collision with root package name */
    public WindowInsets f5830c;

    /* renamed from: d  reason: collision with root package name */
    public c f5831d;

    public b0() {
        this.f5830c = i();
    }

    private static WindowInsets i() {
        Class<WindowInsets> cls = WindowInsets.class;
        if (!f5827f) {
            try {
                f5826e = cls.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f5827f = true;
        }
        Field field = f5826e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get((Object) null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!f5829h) {
            try {
                f5828g = cls.getConstructor(new Class[]{Rect.class});
            } catch (ReflectiveOperationException unused3) {
            }
            f5829h = true;
        }
        Constructor constructor = f5828g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Object[]{new Rect()});
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    public WindowInsetsCompat b() {
        a();
        WindowInsetsCompat r7 = WindowInsetsCompat.r(this.f5830c);
        r7.f7256a.p(this.f5841b);
        r7.f7256a.s(this.f5831d);
        return r7;
    }

    public void e(c cVar) {
        this.f5831d = cVar;
    }

    public void g(c cVar) {
        WindowInsets windowInsets = this.f5830c;
        if (windowInsets != null) {
            this.f5830c = windowInsets.replaceSystemWindowInsets(cVar.f3877a, cVar.f3878b, cVar.f3879c, cVar.f3880d);
        }
    }

    public b0(WindowInsetsCompat windowInsetsCompat) {
        super(windowInsetsCompat);
        this.f5830c = windowInsetsCompat.q();
    }
}
