package com.facetec.sdk;

import android.animation.ValueAnimator;

public final /* synthetic */ class R0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9512a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ce f9513b;

    public /* synthetic */ R0(ce ceVar, int i6) {
        this.f9512a = i6;
        this.f9513b = ceVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f9512a) {
            case 0:
                this.f9513b.d(valueAnimator);
                return;
            default:
                this.f9513b.c(valueAnimator);
                return;
        }
    }
}
