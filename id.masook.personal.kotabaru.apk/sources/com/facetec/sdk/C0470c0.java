package com.facetec.sdk;

import android.animation.ValueAnimator;
import com.facetec.sdk.cx;
import java.util.List;

/* renamed from: com.facetec.sdk.c0  reason: case insensitive filesystem */
public final /* synthetic */ class C0470c0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10394a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f10395b;

    public /* synthetic */ C0470c0(Object obj, int i6) {
        this.f10394a = i6;
        this.f10395b = obj;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f10394a) {
            case 0:
                ba.e((List) this.f10395b, valueAnimator);
                return;
            case 1:
                bx.d((FaceTecSessionActivity) this.f10395b, valueAnimator);
                return;
            default:
                ((cx.d) this.f10395b).a(valueAnimator);
                return;
        }
    }
}
