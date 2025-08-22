package com.facetec.sdk;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.facetec.sdk.bl;

/* renamed from: com.facetec.sdk.a0  reason: case insensitive filesystem */
public final /* synthetic */ class C0466a0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9556a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9557b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f9558c;

    public /* synthetic */ C0466a0(View view, ValueAnimator valueAnimator) {
        this.f9556a = 3;
        this.f9557b = view;
        this.f9558c = valueAnimator;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f9556a) {
            case 0:
                ba.d((Paint) this.f9558c, (View) this.f9557b, valueAnimator);
                return;
            case 1:
                ba.a((Drawable) this.f9558c, (View) this.f9557b, valueAnimator);
                return;
            case 2:
                ba.d((ImageView) this.f9558c, (ValueAnimator) this.f9557b, valueAnimator);
                return;
            case 3:
                ba.b((View) this.f9557b, (ValueAnimator) this.f9558c, valueAnimator);
                return;
            case 4:
                ((bl) this.f9558c).a((bl.b) this.f9557b, valueAnimator);
                return;
            default:
                ((bx) this.f9558c).c((FaceTecSessionActivity) this.f9557b, valueAnimator);
                return;
        }
    }

    public /* synthetic */ C0466a0(Object obj, Object obj2, int i6) {
        this.f9556a = i6;
        this.f9558c = obj;
        this.f9557b = obj2;
    }
}
