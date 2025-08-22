package com.facetec.sdk;

import android.animation.ValueAnimator;
import java.util.List;

/* renamed from: com.facetec.sdk.d0  reason: case insensitive filesystem */
public final /* synthetic */ class C0472d0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f10754a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f10755b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f10756c;

    public /* synthetic */ C0472d0(List list, List list2, ValueAnimator valueAnimator) {
        this.f10754a = list;
        this.f10755b = list2;
        this.f10756c = valueAnimator;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ba.a(this.f10754a, this.f10755b, this.f10756c, valueAnimator);
    }
}
