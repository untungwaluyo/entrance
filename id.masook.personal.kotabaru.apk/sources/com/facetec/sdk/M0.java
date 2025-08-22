package com.facetec.sdk;

import android.animation.Animator;

public final /* synthetic */ class M0 implements C0471d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bx f9490a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f9491b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f9492c;

    public /* synthetic */ M0(bx bxVar, float f9, float f10) {
        this.f9490a = bxVar;
        this.f9491b = f9;
        this.f9492c = f10;
    }

    public final /* synthetic */ void onAnimationCancel(Animator animator) {
        j1.a(this, animator);
    }

    public final void onAnimationEnd(Animator animator) {
        this.f9490a.d(this.f9491b, this.f9492c, animator);
    }

    public final /* synthetic */ void onAnimationRepeat(Animator animator) {
        j1.b(this, animator);
    }

    public final /* synthetic */ void onAnimationStart(Animator animator) {
        j1.c(this, animator);
    }
}
