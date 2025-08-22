package com.facetec.sdk;

import android.animation.ValueAnimator;

public final /* synthetic */ class N0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9495a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bx f9496b;

    public /* synthetic */ N0(bx bxVar, int i6) {
        this.f9495a = i6;
        this.f9496b = bxVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f9495a) {
            case 0:
                this.f9496b.d(valueAnimator);
                return;
            default:
                this.f9496b.e(valueAnimator);
                return;
        }
    }
}
