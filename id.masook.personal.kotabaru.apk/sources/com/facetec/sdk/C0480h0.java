package com.facetec.sdk;

import android.animation.Animator;

/* renamed from: com.facetec.sdk.h0  reason: case insensitive filesystem */
public final /* synthetic */ class C0480h0 implements C0471d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11770a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f11771b;

    public /* synthetic */ C0480h0(Runnable runnable, int i6) {
        this.f11770a = i6;
        this.f11771b = runnable;
    }

    public final /* synthetic */ void onAnimationCancel(Animator animator) {
        int i6 = this.f11770a;
        j1.a(this, animator);
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f11770a) {
            case 0:
                this.f11771b.run();
                return;
            case 1:
                br.d(this.f11771b, animator);
                return;
            default:
                dm.a(this.f11771b, animator);
                return;
        }
    }

    public final /* synthetic */ void onAnimationRepeat(Animator animator) {
        int i6 = this.f11770a;
        j1.b(this, animator);
    }

    public final /* synthetic */ void onAnimationStart(Animator animator) {
        int i6 = this.f11770a;
        j1.c(this, animator);
    }
}
