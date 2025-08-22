package h2;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.k;

/* renamed from: h2.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1038a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16902a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1039b f16903b;

    public /* synthetic */ C1038a(C1039b bVar, int i6) {
        this.f16902a = i6;
        this.f16903b = bVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f16902a) {
            case 0:
                C1039b bVar = this.f16903b;
                k.f(bVar, "this$0");
                k.f(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                k.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                bVar.f16909f = ((Float) animatedValue).floatValue();
                return;
            default:
                C1039b bVar2 = this.f16903b;
                k.f(bVar2, "this$0");
                k.f(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                k.d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue2).floatValue();
                bVar2.f16910g = floatValue;
                if (floatValue < 5.0f) {
                    bVar2.j = true;
                }
                if (bVar2.j) {
                    bVar2.f16904a.invalidate();
                    return;
                }
                return;
        }
    }
}
