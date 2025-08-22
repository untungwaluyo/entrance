package com.google.android.material.transformation;

import H0.C0022u;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bumptech.glide.c;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import h3.e;
import java.util.ArrayList;

@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: c  reason: collision with root package name */
    public final e f14305c = new e(75);

    /* renamed from: d  reason: collision with root package name */
    public final e f14306d = new e(0);

    public FabTransformationScrimBehavior() {
    }

    public final boolean f(View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    public final boolean u(View view, MotionEvent motionEvent) {
        return false;
    }

    public final AnimatorSet w(View view, View view2, boolean z9, boolean z10) {
        e eVar;
        ObjectAnimator objectAnimator;
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        if (z9) {
            eVar = this.f14305c;
        } else {
            eVar = this.f14306d;
        }
        if (z9) {
            if (!z10) {
                view2.setAlpha(0.0f);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.ALPHA, new float[]{1.0f});
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.ALPHA, new float[]{0.0f});
        }
        eVar.a(objectAnimator);
        arrayList.add(objectAnimator);
        AnimatorSet animatorSet = new AnimatorSet();
        c.k(animatorSet, arrayList);
        animatorSet.addListener(new C0022u(view2, z9));
        return animatorSet;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
