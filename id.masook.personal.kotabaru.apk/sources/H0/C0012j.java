package H0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: H0.j  reason: case insensitive filesystem */
public final class C0012j extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1677a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o0 f1678b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f1679c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1680d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0017o f1681e;

    public C0012j(C0017o oVar, o0 o0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1681e = oVar;
        this.f1678b = o0Var;
        this.f1680d = viewPropertyAnimator;
        this.f1679c = view;
    }

    public void onAnimationCancel(Animator animator) {
        switch (this.f1677a) {
            case 1:
                this.f1679c.setAlpha(1.0f);
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f1677a) {
            case 0:
                this.f1680d.setListener((Animator.AnimatorListener) null);
                this.f1679c.setAlpha(1.0f);
                C0017o oVar = this.f1681e;
                o0 o0Var = this.f1678b;
                oVar.c(o0Var);
                oVar.f1734q.remove(o0Var);
                oVar.i();
                return;
            default:
                this.f1680d.setListener((Animator.AnimatorListener) null);
                C0017o oVar2 = this.f1681e;
                o0 o0Var2 = this.f1678b;
                oVar2.c(o0Var2);
                oVar2.f1732o.remove(o0Var2);
                oVar2.i();
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        switch (this.f1677a) {
            case 0:
                this.f1681e.getClass();
                return;
            default:
                this.f1681e.getClass();
                return;
        }
    }

    public C0012j(C0017o oVar, o0 o0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1681e = oVar;
        this.f1678b = o0Var;
        this.f1679c = view;
        this.f1680d = viewPropertyAnimator;
    }
}
