package com.facetec.sdk;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import java.util.List;

/* renamed from: com.facetec.sdk.b0  reason: case insensitive filesystem */
public final /* synthetic */ class C0468b0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GradientDrawable f9942a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f9943b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f9944c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f9945d;

    public /* synthetic */ C0468b0(GradientDrawable gradientDrawable, int i6, ValueAnimator valueAnimator, List list) {
        this.f9942a = gradientDrawable;
        this.f9943b = i6;
        this.f9944c = valueAnimator;
        this.f9945d = list;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ba.b(this.f9942a, this.f9943b, this.f9944c, this.f9945d, valueAnimator);
    }
}
