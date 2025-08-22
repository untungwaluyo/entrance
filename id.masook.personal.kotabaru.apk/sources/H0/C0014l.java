package H0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: H0.l  reason: case insensitive filesystem */
public final class C0014l extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1701a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0015m f1702b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1703c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View f1704d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0017o f1705e;

    public /* synthetic */ C0014l(C0017o oVar, C0015m mVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i6) {
        this.f1701a = i6;
        this.f1705e = oVar;
        this.f1702b = mVar;
        this.f1703c = viewPropertyAnimator;
        this.f1704d = view;
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f1701a) {
            case 0:
                this.f1703c.setListener((Animator.AnimatorListener) null);
                View view = this.f1704d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                C0015m mVar = this.f1702b;
                o0 o0Var = mVar.f1706a;
                C0017o oVar = this.f1705e;
                oVar.c(o0Var);
                oVar.f1735r.remove(mVar.f1706a);
                oVar.i();
                return;
            default:
                this.f1703c.setListener((Animator.AnimatorListener) null);
                View view2 = this.f1704d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                C0015m mVar2 = this.f1702b;
                o0 o0Var2 = mVar2.f1707b;
                C0017o oVar2 = this.f1705e;
                oVar2.c(o0Var2);
                oVar2.f1735r.remove(mVar2.f1707b);
                oVar2.i();
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        switch (this.f1701a) {
            case 0:
                o0 o0Var = this.f1702b.f1706a;
                this.f1705e.getClass();
                return;
            default:
                o0 o0Var2 = this.f1702b.f1707b;
                this.f1705e.getClass();
                return;
        }
    }
}
