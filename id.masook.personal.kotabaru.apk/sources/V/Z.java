package V;

import A8.a;
import android.os.Build;
import android.view.animation.Interpolator;

public final class Z {

    /* renamed from: a  reason: collision with root package name */
    public Y f5820a;

    public Z(int i6, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f5820a = new X(a.k(i6, interpolator, j));
        } else {
            this.f5820a = new Y(i6, interpolator, j);
        }
    }
}
