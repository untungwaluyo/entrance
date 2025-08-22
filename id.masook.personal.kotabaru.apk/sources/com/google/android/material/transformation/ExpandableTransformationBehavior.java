package com.google.android.material.transformation;

import G3.f;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {

    /* renamed from: b  reason: collision with root package name */
    public AnimatorSet f14298b;

    public ExpandableTransformationBehavior() {
    }

    public void v(View view, View view2, boolean z9, boolean z10) {
        boolean z11;
        AnimatorSet animatorSet = this.f14298b;
        if (animatorSet != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            animatorSet.cancel();
        }
        AnimatorSet w7 = w(view, view2, z9, z11);
        this.f14298b = w7;
        w7.addListener(new f((Object) this, 3));
        this.f14298b.start();
        if (!z10) {
            this.f14298b.end();
        }
    }

    public abstract AnimatorSet w(View view, View view2, boolean z9, boolean z10);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
