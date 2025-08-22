package V;

import M.c;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;

public class h0 extends g0 {

    /* renamed from: n  reason: collision with root package name */
    public c f5861n = null;

    public h0(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
    }

    public WindowInsetsCompat b() {
        return WindowInsetsCompat.r(this.f5854c.consumeStableInsets());
    }

    public WindowInsetsCompat c() {
        return WindowInsetsCompat.r(this.f5854c.consumeSystemWindowInsets());
    }

    public final c i() {
        if (this.f5861n == null) {
            WindowInsets windowInsets = this.f5854c;
            this.f5861n = c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f5861n;
    }

    public boolean n() {
        return this.f5854c.isConsumed();
    }

    public void s(c cVar) {
        this.f5861n = cVar;
    }

    public h0(WindowInsetsCompat windowInsetsCompat, h0 h0Var) {
        super(windowInsetsCompat, (g0) h0Var);
        this.f5861n = h0Var.f5861n;
    }
}
