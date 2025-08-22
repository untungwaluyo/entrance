package H0;

import android.view.animation.Interpolator;

public final class N implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1581a;

    public /* synthetic */ N(int i6) {
        this.f1581a = i6;
    }

    public final float getInterpolation(float f9) {
        switch (this.f1581a) {
            case 0:
                float f10 = f9 - 1.0f;
                return (f10 * f10 * f10 * f10 * f10) + 1.0f;
            case 1:
                if (((double) f9) < 0.5d) {
                    return ((float) Math.pow((double) (f9 * 2.0f), 0.5d)) * 0.5f;
                }
                return (((float) Math.pow((double) ((1.0f - f9) * 2.0f), 0.5d)) * -0.5f) + 1.0f;
            case 2:
                float f11 = f9 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
            case 3:
                float f12 = f9 - 1.0f;
                return (f12 * f12 * f12 * f12 * f12) + 1.0f;
            default:
                return Math.abs(1.0f - f9);
        }
    }
}
