package V;

import M.c;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

public class g0 extends m0 {

    /* renamed from: i  reason: collision with root package name */
    public static boolean f5850i = false;
    public static Method j;

    /* renamed from: k  reason: collision with root package name */
    public static Class f5851k;

    /* renamed from: l  reason: collision with root package name */
    public static Field f5852l;

    /* renamed from: m  reason: collision with root package name */
    public static Field f5853m;

    /* renamed from: c  reason: collision with root package name */
    public final WindowInsets f5854c;

    /* renamed from: d  reason: collision with root package name */
    public c[] f5855d;

    /* renamed from: e  reason: collision with root package name */
    public c f5856e;

    /* renamed from: f  reason: collision with root package name */
    public WindowInsetsCompat f5857f;

    /* renamed from: g  reason: collision with root package name */
    public c f5858g;

    /* renamed from: h  reason: collision with root package name */
    public int f5859h;

    public g0(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
        super(windowInsetsCompat);
        this.f5856e = null;
        this.f5854c = windowInsets;
    }

    private c u(int i6, boolean z9) {
        c cVar = c.f3876e;
        for (int i9 = 1; i9 <= 512; i9 <<= 1) {
            if ((i6 & i9) != 0) {
                cVar = c.a(cVar, v(i9, z9));
            }
        }
        return cVar;
    }

    private c w() {
        WindowInsetsCompat windowInsetsCompat = this.f5857f;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.f();
        }
        return c.f3876e;
    }

    private c x(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!f5850i) {
                y();
            }
            Method method = j;
            if (!(method == null || f5851k == null || f5852l == null)) {
                try {
                    Object invoke = method.invoke(view, new Object[0]);
                    if (invoke == null) {
                        return null;
                    }
                    Rect rect = (Rect) f5852l.get(f5853m.get(invoke));
                    if (rect != null) {
                        return c.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                    return null;
                } catch (ReflectiveOperationException e9) {
                    e9.getMessage();
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    private static void y() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f5851k = cls;
            f5852l = cls.getDeclaredField("mVisibleInsets");
            f5853m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f5852l.setAccessible(true);
            f5853m.setAccessible(true);
        } catch (ReflectiveOperationException e9) {
            e9.getMessage();
        }
        f5850i = true;
    }

    public static boolean z(int i6, int i9) {
        if ((i6 & 6) == (i9 & 6)) {
            return true;
        }
        return false;
    }

    public void d(View view) {
        c x = x(view);
        if (x == null) {
            x = c.f3876e;
        }
        q(x);
    }

    public void e(WindowInsetsCompat windowInsetsCompat) {
        windowInsetsCompat.f7256a.r(this.f5857f);
        c cVar = this.f5858g;
        m0 m0Var = windowInsetsCompat.f7256a;
        m0Var.q(cVar);
        m0Var.t(this.f5859h);
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (!Objects.equals(this.f5858g, g0Var.f5858g) || !z(this.f5859h, g0Var.f5859h)) {
            return false;
        }
        return true;
    }

    public c g(int i6) {
        return u(i6, false);
    }

    public final c k() {
        if (this.f5856e == null) {
            WindowInsets windowInsets = this.f5854c;
            this.f5856e = c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f5856e;
    }

    public WindowInsetsCompat m(int i6, int i9, int i10, int i11) {
        f0 f0Var;
        WindowInsetsCompat r7 = WindowInsetsCompat.r(this.f5854c);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 34) {
            f0Var = new e0(r7);
        } else if (i12 >= 30) {
            f0Var = new d0(r7);
        } else if (i12 >= 29) {
            f0Var = new c0(r7);
        } else {
            f0Var = new b0(r7);
        }
        f0Var.g(WindowInsetsCompat.n(k(), i6, i9, i10, i11));
        f0Var.e(WindowInsetsCompat.n(i(), i6, i9, i10, i11));
        return f0Var.b();
    }

    public boolean o() {
        return this.f5854c.isRound();
    }

    public void p(c[] cVarArr) {
        this.f5855d = cVarArr;
    }

    public void q(c cVar) {
        this.f5858g = cVar;
    }

    public void r(WindowInsetsCompat windowInsetsCompat) {
        this.f5857f = windowInsetsCompat;
    }

    public void t(int i6) {
        this.f5859h = i6;
    }

    public c v(int i6, boolean z9) {
        int i9;
        C0198h hVar;
        c cVar = c.f3876e;
        if (i6 != 1) {
            c cVar2 = null;
            if (i6 != 2) {
                if (i6 == 8) {
                    c[] cVarArr = this.f5855d;
                    if (cVarArr != null) {
                        cVar2 = cVarArr[n0.b(8)];
                    }
                    if (cVar2 != null) {
                        return cVar2;
                    }
                    c k2 = k();
                    c w7 = w();
                    int i10 = k2.f3880d;
                    if (i10 > w7.f3880d) {
                        return c.b(0, 0, 0, i10);
                    }
                    c cVar3 = this.f5858g;
                    if (cVar3 == null || cVar3.equals(cVar) || (i9 = this.f5858g.f3880d) <= w7.f3880d) {
                        return cVar;
                    }
                    return c.b(0, 0, 0, i9);
                } else if (i6 == 16) {
                    return j();
                } else {
                    if (i6 == 32) {
                        return h();
                    }
                    if (i6 == 64) {
                        return l();
                    }
                    if (i6 != 128) {
                        return cVar;
                    }
                    WindowInsetsCompat windowInsetsCompat = this.f5857f;
                    if (windowInsetsCompat != null) {
                        hVar = windowInsetsCompat.d();
                    } else {
                        hVar = f();
                    }
                    if (hVar != null) {
                        return c.b(hVar.b(), hVar.d(), hVar.c(), hVar.a());
                    }
                    return cVar;
                }
            } else if (z9) {
                c w9 = w();
                c i11 = i();
                return c.b(Math.max(w9.f3877a, i11.f3877a), 0, Math.max(w9.f3879c, i11.f3879c), Math.max(w9.f3880d, i11.f3880d));
            } else if ((this.f5859h & 2) != 0) {
                return cVar;
            } else {
                c k5 = k();
                WindowInsetsCompat windowInsetsCompat2 = this.f5857f;
                if (windowInsetsCompat2 != null) {
                    cVar2 = windowInsetsCompat2.f();
                }
                int i12 = k5.f3880d;
                if (cVar2 != null) {
                    i12 = Math.min(i12, cVar2.f3880d);
                }
                return c.b(k5.f3877a, 0, k5.f3879c, i12);
            }
        } else if (z9) {
            return c.b(0, Math.max(w().f3878b, k().f3878b), 0, 0);
        } else {
            if ((this.f5859h & 4) != 0) {
                return cVar;
            }
            return c.b(0, k().f3878b, 0, 0);
        }
    }

    public g0(WindowInsetsCompat windowInsetsCompat, g0 g0Var) {
        this(windowInsetsCompat, new WindowInsets(g0Var.f5854c));
    }
}
