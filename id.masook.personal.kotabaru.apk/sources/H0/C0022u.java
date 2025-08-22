package H0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;

/* renamed from: H0.u  reason: case insensitive filesystem */
public final class C0022u extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1791a = 1;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1792b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1793c;

    public /* synthetic */ C0022u() {
    }

    public void onAnimationCancel(Animator animator) {
        switch (this.f1791a) {
            case 0:
                this.f1792b = true;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f1791a) {
            case 0:
                if (this.f1792b) {
                    this.f1792b = false;
                    return;
                }
                C0023v vVar = (C0023v) this.f1793c;
                if (((Float) vVar.f1825z.getAnimatedValue()).floatValue() == 0.0f) {
                    vVar.f1800A = 0;
                    vVar.f(0);
                    return;
                }
                vVar.f1800A = 2;
                vVar.f1819s.invalidate();
                return;
            case 1:
                if (!this.f1792b) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether((Animator[]) this.f1793c);
                    animatorSet.addListener(this);
                    animatorSet.start();
                    return;
                }
                return;
            default:
                if (!this.f1792b) {
                    ((View) this.f1793c).setVisibility(4);
                    return;
                }
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.f1791a) {
            case 2:
                if (this.f1792b) {
                    ((View) this.f1793c).setVisibility(0);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public C0022u(View view, boolean z9) {
        this.f1792b = z9;
        this.f1793c = view;
    }

    public C0022u(C0023v vVar) {
        this.f1793c = vVar;
        this.f1792b = false;
    }
}
