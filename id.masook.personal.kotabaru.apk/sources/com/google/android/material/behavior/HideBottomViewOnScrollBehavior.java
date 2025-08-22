package com.google.android.material.behavior;

import A1.c;
import G.b;
import G3.f;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import l1.C1393f;

public class HideBottomViewOnScrollBehavior<V extends View> extends b {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f13773a = new LinkedHashSet();

    /* renamed from: b  reason: collision with root package name */
    public int f13774b;

    /* renamed from: c  reason: collision with root package name */
    public int f13775c;

    /* renamed from: d  reason: collision with root package name */
    public TimeInterpolator f13776d;

    /* renamed from: e  reason: collision with root package name */
    public TimeInterpolator f13777e;

    /* renamed from: f  reason: collision with root package name */
    public int f13778f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f13779g = 2;

    /* renamed from: h  reason: collision with root package name */
    public int f13780h = 0;

    /* renamed from: i  reason: collision with root package name */
    public ViewPropertyAnimator f13781i;

    public HideBottomViewOnScrollBehavior() {
    }

    public boolean k(CoordinatorLayout coordinatorLayout, View view, int i6) {
        this.f13778f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f13774b = C1393f.t(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f13775c = C1393f.t(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f13776d = C1393f.u(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, C1041a.f16921d);
        this.f13777e = C1393f.u(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, C1041a.f16920c);
        return false;
    }

    public final void o(CoordinatorLayout coordinatorLayout, View view, int i6, int i9, int i10, int[] iArr) {
        LinkedHashSet linkedHashSet = this.f13773a;
        if (i6 > 0) {
            if (this.f13779g != 1) {
                ViewPropertyAnimator viewPropertyAnimator = this.f13781i;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    view.clearAnimation();
                }
                this.f13779g = 1;
                Iterator it = linkedHashSet.iterator();
                if (!it.hasNext()) {
                    int i11 = this.f13778f + this.f13780h;
                    this.f13781i = view.animate().translationY((float) i11).setInterpolator(this.f13777e).setDuration((long) this.f13775c).setListener(new f((Object) this, 9));
                    return;
                }
                throw c.f(it);
            }
        } else if (i6 < 0 && this.f13779g != 2) {
            ViewPropertyAnimator viewPropertyAnimator2 = this.f13781i;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
                view.clearAnimation();
            }
            this.f13779g = 2;
            Iterator it2 = linkedHashSet.iterator();
            if (!it2.hasNext()) {
                this.f13781i = view.animate().translationY((float) 0).setInterpolator(this.f13776d).setDuration((long) this.f13774b).setListener(new f((Object) this, 9));
                return;
            }
            throw c.f(it2);
        }
    }

    public boolean s(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i9) {
        return i6 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
