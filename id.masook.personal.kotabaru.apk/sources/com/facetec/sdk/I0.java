package com.facetec.sdk;

import android.animation.ValueAnimator;

public final /* synthetic */ class I0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9465a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ br f9466b;

    public /* synthetic */ I0(br brVar, int i6) {
        this.f9465a = i6;
        this.f9466b = brVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f9465a) {
            case 0:
                this.f9466b.a(valueAnimator);
                return;
            case 1:
                this.f9466b.b(valueAnimator);
                return;
            default:
                this.f9466b.e(valueAnimator);
                return;
        }
    }
}
