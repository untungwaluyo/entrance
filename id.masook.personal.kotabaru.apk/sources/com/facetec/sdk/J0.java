package com.facetec.sdk;

import android.animation.Animator;
import android.view.View;

public final /* synthetic */ class J0 implements C0471d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9468a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f9469b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f9470c;

    public /* synthetic */ J0(View view, Runnable runnable, int i6) {
        this.f9468a = i6;
        this.f9470c = view;
        this.f9469b = runnable;
    }

    public final /* synthetic */ void onAnimationCancel(Animator animator) {
        int i6 = this.f9468a;
        j1.a(this, animator);
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f9468a) {
            case 0:
                ((br) this.f9470c).c(this.f9469b, animator);
                return;
            default:
                ((cx) this.f9470c).c(this.f9469b, animator);
                return;
        }
    }

    public final /* synthetic */ void onAnimationRepeat(Animator animator) {
        int i6 = this.f9468a;
        j1.b(this, animator);
    }

    public final /* synthetic */ void onAnimationStart(Animator animator) {
        int i6 = this.f9468a;
        j1.c(this, animator);
    }
}
