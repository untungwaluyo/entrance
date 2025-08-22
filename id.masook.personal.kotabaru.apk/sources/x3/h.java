package x3;

import F3.g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public boolean f24103a;

    /* renamed from: b  reason: collision with root package name */
    public float f24104b;

    /* renamed from: c  reason: collision with root package name */
    public float f24105c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ k f24106d;

    public h(k kVar) {
        this.f24106d = kVar;
    }

    public abstract float a();

    public final void onAnimationEnd(Animator animator) {
        float f9 = (float) ((int) this.f24105c);
        g gVar = this.f24106d.f24121b;
        if (gVar != null) {
            gVar.k(f9);
        }
        this.f24103a = false;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f9;
        boolean z9 = this.f24103a;
        k kVar = this.f24106d;
        if (!z9) {
            g gVar = kVar.f24121b;
            if (gVar == null) {
                f9 = 0.0f;
            } else {
                f9 = gVar.f1209a.f1202m;
            }
            this.f24104b = f9;
            this.f24105c = a();
            this.f24103a = true;
        }
        float f10 = this.f24104b;
        float animatedFraction = (float) ((int) ((valueAnimator.getAnimatedFraction() * (this.f24105c - f10)) + f10));
        g gVar2 = kVar.f24121b;
        if (gVar2 != null) {
            gVar2.k(animatedFraction);
        }
    }
}
