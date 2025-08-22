package V;

import android.view.animation.Interpolator;

public abstract class Y {

    /* renamed from: a  reason: collision with root package name */
    public final int f5816a;

    /* renamed from: b  reason: collision with root package name */
    public float f5817b;

    /* renamed from: c  reason: collision with root package name */
    public final Interpolator f5818c;

    /* renamed from: d  reason: collision with root package name */
    public final long f5819d;

    public Y(int i6, Interpolator interpolator, long j) {
        this.f5816a = i6;
        this.f5818c = interpolator;
        this.f5819d = j;
    }

    public long a() {
        return this.f5819d;
    }

    public float b() {
        Interpolator interpolator = this.f5818c;
        if (interpolator != null) {
            return interpolator.getInterpolation(this.f5817b);
        }
        return this.f5817b;
    }

    public int c() {
        return this.f5816a;
    }

    public void d(float f9) {
        this.f5817b = f9;
    }
}
