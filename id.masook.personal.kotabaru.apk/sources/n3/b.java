package N3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import c1.K;
import io.sentry.C1219j1;
import x3.i;

public final class b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4268a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f4269b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4270c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4271d;

    public b(boolean z9, View view, View view2) {
        this.f4269b = z9;
        this.f4270c = view;
        this.f4271d = view2;
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f4268a) {
            case 0:
                if (!this.f4269b) {
                    ((View) this.f4270c).setVisibility(4);
                    View view = (View) this.f4271d;
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                    return;
                }
                return;
            default:
                i iVar = (i) this.f4271d;
                iVar.f24136r = 0;
                iVar.f24130l = null;
                C1219j1 j1Var = (C1219j1) this.f4270c;
                if (j1Var != null) {
                    ((K) j1Var.f19015b).w();
                    return;
                }
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        switch (this.f4268a) {
            case 0:
                if (this.f4269b) {
                    ((View) this.f4270c).setVisibility(0);
                    View view = (View) this.f4271d;
                    view.setAlpha(0.0f);
                    view.setVisibility(4);
                    return;
                }
                return;
            default:
                i iVar = (i) this.f4271d;
                iVar.f24140v.a(0, this.f4269b);
                iVar.f24136r = 2;
                iVar.f24130l = animator;
                return;
        }
    }

    public b(i iVar, boolean z9, C1219j1 j1Var) {
        this.f4271d = iVar;
        this.f4269b = z9;
        this.f4270c = j1Var;
    }
}
