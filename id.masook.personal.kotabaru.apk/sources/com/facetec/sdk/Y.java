package com.facetec.sdk;

import android.animation.ValueAnimator;

public final /* synthetic */ class Y implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0467b f9543a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f9544b;

    public /* synthetic */ Y(C0467b bVar, float f9) {
        this.f9543a = bVar;
        this.f9544b = f9;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f9543a.e(this.f9544b, valueAnimator);
    }
}
