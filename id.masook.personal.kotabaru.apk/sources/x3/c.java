package x3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import c1.K;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import io.sentry.C1219j1;

public final class c extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f24084a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f24085b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C1219j1 f24086c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i f24087d;

    public c(i iVar, boolean z9, C1219j1 j1Var) {
        this.f24087d = iVar;
        this.f24085b = z9;
        this.f24086c = j1Var;
    }

    public final void onAnimationCancel(Animator animator) {
        this.f24084a = true;
    }

    public final void onAnimationEnd(Animator animator) {
        int i6;
        i iVar = this.f24087d;
        iVar.f24136r = 0;
        iVar.f24130l = null;
        if (!this.f24084a) {
            boolean z9 = this.f24085b;
            if (z9) {
                i6 = 8;
            } else {
                i6 = 4;
            }
            iVar.f24140v.a(i6, z9);
            C1219j1 j1Var = this.f24086c;
            if (j1Var != null) {
                ((K) j1Var.f19015b).v((FloatingActionButton) j1Var.f19016c);
            }
        }
    }

    public final void onAnimationStart(Animator animator) {
        i iVar = this.f24087d;
        iVar.f24140v.a(0, this.f24085b);
        iVar.f24136r = 1;
        iVar.f24130l = animator;
        this.f24084a = false;
    }
}
