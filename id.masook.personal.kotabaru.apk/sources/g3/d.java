package G3;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;
import h3.C1041a;

public final /* synthetic */ class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f1414a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.MarginLayoutParams f1415b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1416c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View f1417d;

    public /* synthetic */ d(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i6, View view) {
        this.f1414a = sideSheetBehavior;
        this.f1415b = marginLayoutParams;
        this.f1416c = i6;
        this.f1417d = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f1414a.f14112a.D(this.f1415b, C1041a.c(valueAnimator.getAnimatedFraction(), this.f1416c, 0));
        this.f1417d.requestLayout();
    }
}
