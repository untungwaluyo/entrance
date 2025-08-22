package A3;

import android.animation.ValueAnimator;

public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float f39a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f40b;

    public g(i iVar, float f9) {
        this.f40b = iVar;
        this.f39a = f9;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f40b.e(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f39a);
    }
}
