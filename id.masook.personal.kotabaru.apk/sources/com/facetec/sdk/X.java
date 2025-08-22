package com.facetec.sdk;

import android.animation.ValueAnimator;

public final /* synthetic */ class X implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9535a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0467b f9536b;

    public /* synthetic */ X(C0467b bVar, int i6) {
        this.f9535a = i6;
        this.f9536b = bVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f9535a) {
            case 0:
                this.f9536b.b(valueAnimator);
                return;
            default:
                this.f9536b.a(valueAnimator);
                return;
        }
    }
}
