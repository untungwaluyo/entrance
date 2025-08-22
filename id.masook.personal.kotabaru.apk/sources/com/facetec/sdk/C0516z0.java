package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.facetec.sdk.bl;

/* renamed from: com.facetec.sdk.z0  reason: case insensitive filesystem */
public final /* synthetic */ class C0516z0 implements C0471d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bl f13150a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bl.b f13151b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f13152c;

    public /* synthetic */ C0516z0(bl blVar, bl.b bVar, ValueAnimator valueAnimator) {
        this.f13150a = blVar;
        this.f13151b = bVar;
        this.f13152c = valueAnimator;
    }

    public final /* synthetic */ void onAnimationCancel(Animator animator) {
        j1.a(this, animator);
    }

    public final void onAnimationEnd(Animator animator) {
        this.f13150a.e(this.f13151b, this.f13152c, animator);
    }

    public final /* synthetic */ void onAnimationRepeat(Animator animator) {
        j1.b(this, animator);
    }

    public final /* synthetic */ void onAnimationStart(Animator animator) {
        j1.c(this, animator);
    }
}
