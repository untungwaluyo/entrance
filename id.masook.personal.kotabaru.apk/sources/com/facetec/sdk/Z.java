package com.facetec.sdk;

import android.animation.Animator;
import com.facetec.sdk.aq;

public final /* synthetic */ class Z implements C0471d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9547a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9548b;

    public /* synthetic */ Z(Object obj, int i6) {
        this.f9547a = i6;
        this.f9548b = obj;
    }

    public final /* synthetic */ void onAnimationCancel(Animator animator) {
        int i6 = this.f9547a;
        j1.a(this, animator);
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f9547a) {
            case 0:
                ((C0467b) this.f9548b).a(animator);
                return;
            case 1:
                br.a((Runnable) (D) this.f9548b, animator);
                return;
            case 2:
                ((cr) this.f9548b).b(animator);
                return;
            default:
                cu.c((aq.c) this.f9548b, animator);
                return;
        }
    }

    public final /* synthetic */ void onAnimationRepeat(Animator animator) {
        int i6 = this.f9547a;
        j1.b(this, animator);
    }

    public final /* synthetic */ void onAnimationStart(Animator animator) {
        int i6 = this.f9547a;
        j1.c(this, animator);
    }
}
