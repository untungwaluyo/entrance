package u0;

import android.support.v4.media.session.h;
import android.view.animation.Interpolator;

public abstract class b implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f23415a;

    /* renamed from: b  reason: collision with root package name */
    public final float f23416b;

    public b(float[] fArr) {
        this.f23415a = fArr;
        this.f23416b = 1.0f / ((float) (fArr.length - 1));
    }

    public final float getInterpolation(float f9) {
        if (f9 >= 1.0f) {
            return 1.0f;
        }
        if (f9 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f23415a;
        int min = Math.min((int) (((float) (fArr.length - 1)) * f9), fArr.length - 2);
        float f10 = this.f23416b;
        float f11 = fArr[min];
        return h.g(fArr[min + 1], f11, (f9 - (((float) min) * f10)) / f10, f11);
    }
}
