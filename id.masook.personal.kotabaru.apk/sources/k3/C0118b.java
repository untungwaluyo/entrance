package K3;

import android.animation.ValueAnimator;
import com.google.android.material.internal.CheckableImageButton;

/* renamed from: K3.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0118b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3417a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f3418b;

    public /* synthetic */ C0118b(d dVar, int i6) {
        this.f3417a = i6;
        this.f3418b = dVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f3417a) {
            case 0:
                d dVar = this.f3418b;
                dVar.getClass();
                dVar.f3479d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                d dVar2 = this.f3418b;
                dVar2.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CheckableImageButton checkableImageButton = dVar2.f3479d;
                checkableImageButton.setScaleX(floatValue);
                checkableImageButton.setScaleY(floatValue);
                return;
        }
    }
}
