package V;

import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

public final class X extends Y {

    /* renamed from: e  reason: collision with root package name */
    public final WindowInsetsAnimation f5815e;

    public X(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, (Interpolator) null, 0);
        this.f5815e = windowInsetsAnimation;
    }

    public final long a() {
        return this.f5815e.getDurationMillis();
    }

    public final float b() {
        return this.f5815e.getInterpolatedFraction();
    }

    public final int c() {
        return this.f5815e.getTypeMask();
    }

    public final void d(float f9) {
        this.f5815e.setFraction(f9);
    }
}
