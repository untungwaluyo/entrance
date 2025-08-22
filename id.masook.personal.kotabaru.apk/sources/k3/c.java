package K3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3419a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f3420b;

    public /* synthetic */ c(d dVar, int i6) {
        this.f3419a = i6;
        this.f3420b = dVar;
    }

    public void onAnimationEnd(Animator animator) {
        switch (this.f3419a) {
            case 1:
                this.f3420b.f3477b.h(false);
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.f3419a) {
            case 0:
                this.f3420b.f3477b.h(true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
