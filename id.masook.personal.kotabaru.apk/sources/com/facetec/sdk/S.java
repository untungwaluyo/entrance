package com.facetec.sdk;

import android.animation.ValueAnimator;

public final /* synthetic */ class S implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9514a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ az f9515b;

    public /* synthetic */ S(az azVar, int i6) {
        this.f9514a = i6;
        this.f9515b = azVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f9514a) {
            case 0:
                this.f9515b.c(valueAnimator);
                return;
            case 1:
                this.f9515b.d(valueAnimator);
                return;
            case 2:
                this.f9515b.b(valueAnimator);
                return;
            case 3:
                this.f9515b.e(valueAnimator);
                return;
            default:
                this.f9515b.a(valueAnimator);
                return;
        }
    }
}
