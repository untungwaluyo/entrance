package H0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: H0.k  reason: case insensitive filesystem */
public final class C0013k extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o0 f1682a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1683b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f1684c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1685d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f1686e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0017o f1687f;

    public C0013k(C0017o oVar, o0 o0Var, int i6, View view, int i9, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1687f = oVar;
        this.f1682a = o0Var;
        this.f1683b = i6;
        this.f1684c = view;
        this.f1685d = i9;
        this.f1686e = viewPropertyAnimator;
    }

    public final void onAnimationCancel(Animator animator) {
        int i6 = this.f1683b;
        View view = this.f1684c;
        if (i6 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f1685d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    public final void onAnimationEnd(Animator animator) {
        this.f1686e.setListener((Animator.AnimatorListener) null);
        C0017o oVar = this.f1687f;
        o0 o0Var = this.f1682a;
        oVar.c(o0Var);
        oVar.f1733p.remove(o0Var);
        oVar.i();
    }

    public final void onAnimationStart(Animator animator) {
        this.f1687f.getClass();
    }
}
