package androidx.core.view;

import M.c;
import V.C0198h;
import V.b0;
import V.c0;
import V.d0;
import V.e0;
import V.f0;
import V.g0;
import V.h0;
import V.i0;
import V.j0;
import V.k0;
import V.l0;
import V.m0;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

public class WindowInsetsCompat {

    /* renamed from: b  reason: collision with root package name */
    public static final WindowInsetsCompat f7255b;

    /* renamed from: a  reason: collision with root package name */
    public final m0 f7256a;

    static {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            f7255b = l0.f5871s;
        } else if (i6 >= 30) {
            f7255b = k0.f5870r;
        } else {
            f7255b = m0.f5872b;
        }
    }

    public WindowInsetsCompat(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            this.f7256a = new l0(this, windowInsets);
        } else if (i6 >= 30) {
            this.f7256a = new k0(this, windowInsets);
        } else if (i6 >= 29) {
            this.f7256a = new j0(this, windowInsets);
        } else if (i6 >= 28) {
            this.f7256a = new i0(this, windowInsets);
        } else {
            this.f7256a = new h0(this, windowInsets);
        }
    }

    public static c n(c cVar, int i6, int i9, int i10, int i11) {
        int max = Math.max(0, cVar.f3877a - i6);
        int max2 = Math.max(0, cVar.f3878b - i9);
        int max3 = Math.max(0, cVar.f3879c - i10);
        int max4 = Math.max(0, cVar.f3880d - i11);
        if (max == i6 && max2 == i9 && max3 == i10 && max4 == i11) {
            return cVar;
        }
        return c.b(max, max2, max3, max4);
    }

    public static WindowInsetsCompat r(WindowInsets windowInsets) {
        return s(windowInsets, (View) null);
    }

    public static WindowInsetsCompat s(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WindowInsetsCompat z9 = ViewCompat.z(view);
            m0 m0Var = windowInsetsCompat.f7256a;
            m0Var.r(z9);
            m0Var.d(view.getRootView());
            m0Var.t(view.getWindowSystemUiVisibility());
        }
        return windowInsetsCompat;
    }

    @Deprecated
    public WindowInsetsCompat a() {
        return this.f7256a.a();
    }

    @Deprecated
    public WindowInsetsCompat b() {
        return this.f7256a.b();
    }

    @Deprecated
    public WindowInsetsCompat c() {
        return this.f7256a.c();
    }

    public C0198h d() {
        return this.f7256a.f();
    }

    public c e(int i6) {
        return this.f7256a.g(i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowInsetsCompat)) {
            return false;
        }
        return Objects.equals(this.f7256a, ((WindowInsetsCompat) obj).f7256a);
    }

    @Deprecated
    public c f() {
        return this.f7256a.i();
    }

    @Deprecated
    public c g() {
        return this.f7256a.j();
    }

    @Deprecated
    public int h() {
        return this.f7256a.k().f3880d;
    }

    public int hashCode() {
        m0 m0Var = this.f7256a;
        if (m0Var == null) {
            return 0;
        }
        return m0Var.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f7256a.k().f3877a;
    }

    @Deprecated
    public int j() {
        return this.f7256a.k().f3879c;
    }

    @Deprecated
    public int k() {
        return this.f7256a.k().f3878b;
    }

    @Deprecated
    public boolean l() {
        return !this.f7256a.k().equals(c.f3876e);
    }

    public WindowInsetsCompat m(int i6, int i9, int i10, int i11) {
        return this.f7256a.m(i6, i9, i10, i11);
    }

    public boolean o() {
        return this.f7256a.n();
    }

    @Deprecated
    public WindowInsetsCompat p(int i6, int i9, int i10, int i11) {
        f0 f0Var;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 34) {
            f0Var = new e0(this);
        } else if (i12 >= 30) {
            f0Var = new d0(this);
        } else if (i12 >= 29) {
            f0Var = new c0(this);
        } else {
            f0Var = new b0(this);
        }
        f0Var.g(c.b(i6, i9, i10, i11));
        return f0Var.b();
    }

    public WindowInsets q() {
        m0 m0Var = this.f7256a;
        if (m0Var instanceof g0) {
            return ((g0) m0Var).f5854c;
        }
        return null;
    }

    public WindowInsetsCompat(WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat != null) {
            m0 m0Var = windowInsetsCompat.f7256a;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 34 && (m0Var instanceof l0)) {
                this.f7256a = new l0(this, (l0) m0Var);
            } else if (i6 >= 30 && (m0Var instanceof k0)) {
                this.f7256a = new k0(this, (k0) m0Var);
            } else if (i6 >= 29 && (m0Var instanceof j0)) {
                this.f7256a = new j0(this, (j0) m0Var);
            } else if (i6 >= 28 && (m0Var instanceof i0)) {
                this.f7256a = new i0(this, (i0) m0Var);
            } else if (m0Var instanceof h0) {
                this.f7256a = new h0(this, (h0) m0Var);
            } else if (m0Var instanceof g0) {
                this.f7256a = new g0(this, (g0) m0Var);
            } else {
                this.f7256a = new m0(this);
            }
            m0Var.e(this);
            return;
        }
        this.f7256a = new m0(this);
    }
}
