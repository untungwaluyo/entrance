package i2;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.k;

/* renamed from: i2.e  reason: case insensitive filesystem */
public final /* synthetic */ class C1115e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17430a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f17431b;

    public /* synthetic */ C1115e(View view, int i6) {
        this.f17430a = i6;
        this.f17431b = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f17430a) {
            case 0:
                View view = this.f17431b;
                k.f(view, "$view");
                k.f(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                k.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) animatedValue).intValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = intValue;
                view.setLayoutParams(layoutParams);
                return;
            default:
                View view2 = this.f17431b;
                k.f(view2, "$view");
                k.f(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                k.d(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
                int intValue2 = ((Integer) animatedValue2).intValue();
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                layoutParams2.width = intValue2;
                view2.setLayoutParams(layoutParams2);
                return;
        }
    }
}
