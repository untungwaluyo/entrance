package V;

import M.c;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;

public class j0 extends i0 {

    /* renamed from: o  reason: collision with root package name */
    public c f5862o = null;

    /* renamed from: p  reason: collision with root package name */
    public c f5863p = null;

    /* renamed from: q  reason: collision with root package name */
    public c f5864q = null;

    public j0(WindowInsetsCompat windowInsetsCompat, WindowInsets windowInsets) {
        super(windowInsetsCompat, windowInsets);
    }

    public c h() {
        if (this.f5863p == null) {
            this.f5863p = c.c(this.f5854c.getMandatorySystemGestureInsets());
        }
        return this.f5863p;
    }

    public c j() {
        if (this.f5862o == null) {
            this.f5862o = c.c(this.f5854c.getSystemGestureInsets());
        }
        return this.f5862o;
    }

    public c l() {
        if (this.f5864q == null) {
            this.f5864q = c.c(this.f5854c.getTappableElementInsets());
        }
        return this.f5864q;
    }

    public WindowInsetsCompat m(int i6, int i9, int i10, int i11) {
        return WindowInsetsCompat.r(this.f5854c.inset(i6, i9, i10, i11));
    }

    public j0(WindowInsetsCompat windowInsetsCompat, j0 j0Var) {
        super(windowInsetsCompat, (i0) j0Var);
    }

    public void s(c cVar) {
    }
}
