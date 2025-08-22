package V;

import M.c;
import android.os.Build;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import java.util.Objects;

public class m0 {

    /* renamed from: b  reason: collision with root package name */
    public static final WindowInsetsCompat f5872b;

    /* renamed from: a  reason: collision with root package name */
    public final WindowInsetsCompat f5873a;

    static {
        f0 f0Var;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            f0Var = new e0();
        } else if (i6 >= 30) {
            f0Var = new d0();
        } else if (i6 >= 29) {
            f0Var = new c0();
        } else {
            f0Var = new b0();
        }
        f5872b = f0Var.b().a().b().c();
    }

    public m0(WindowInsetsCompat windowInsetsCompat) {
        this.f5873a = windowInsetsCompat;
    }

    public WindowInsetsCompat a() {
        return this.f5873a;
    }

    public WindowInsetsCompat b() {
        return this.f5873a;
    }

    public WindowInsetsCompat c() {
        return this.f5873a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        if (o() != m0Var.o() || n() != m0Var.n() || !Objects.equals(k(), m0Var.k()) || !Objects.equals(i(), m0Var.i()) || !Objects.equals(f(), m0Var.f())) {
            return false;
        }
        return true;
    }

    public C0198h f() {
        return null;
    }

    public c g(int i6) {
        return c.f3876e;
    }

    public c h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f()});
    }

    public c i() {
        return c.f3876e;
    }

    public c j() {
        return k();
    }

    public c k() {
        return c.f3876e;
    }

    public c l() {
        return k();
    }

    public WindowInsetsCompat m(int i6, int i9, int i10, int i11) {
        return f5872b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public void d(View view) {
    }

    public void e(WindowInsetsCompat windowInsetsCompat) {
    }

    public void p(c[] cVarArr) {
    }

    public void q(c cVar) {
    }

    public void r(WindowInsetsCompat windowInsetsCompat) {
    }

    public void s(c cVar) {
    }

    public void t(int i6) {
    }
}
