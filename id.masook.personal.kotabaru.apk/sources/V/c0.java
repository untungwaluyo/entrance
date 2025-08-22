package V;

import B1.h;
import M.c;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;

public class c0 extends f0 {

    /* renamed from: c  reason: collision with root package name */
    public final WindowInsets.Builder f5832c;

    public c0() {
        this.f5832c = h.f();
    }

    public WindowInsetsCompat b() {
        a();
        WindowInsetsCompat r7 = WindowInsetsCompat.r(this.f5832c.build());
        r7.f7256a.p(this.f5841b);
        return r7;
    }

    public void d(c cVar) {
        this.f5832c.setMandatorySystemGestureInsets(cVar.d());
    }

    public void e(c cVar) {
        this.f5832c.setStableInsets(cVar.d());
    }

    public void f(c cVar) {
        this.f5832c.setSystemGestureInsets(cVar.d());
    }

    public void g(c cVar) {
        this.f5832c.setSystemWindowInsets(cVar.d());
    }

    public void h(c cVar) {
        this.f5832c.setTappableElementInsets(cVar.d());
    }

    public c0(WindowInsetsCompat windowInsetsCompat) {
        super(windowInsetsCompat);
        WindowInsets.Builder builder;
        WindowInsets q5 = windowInsetsCompat.q();
        if (q5 != null) {
            builder = h.g(q5);
        } else {
            builder = h.f();
        }
        this.f5832c = builder;
    }
}
