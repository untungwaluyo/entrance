package J3;

import android.animation.ValueAnimator;
import android.view.View;

public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f3111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f3112b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g f3113c;

    public f(g gVar, View view, View view2) {
        this.f3113c = gVar;
        this.f3111a = view;
        this.f3112b = view2;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f3113c.c(this.f3111a, this.f3112b, valueAnimator.getAnimatedFraction());
    }
}
