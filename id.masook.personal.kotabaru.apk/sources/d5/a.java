package D5;

import F3.g;
import H0.C0023v;
import android.animation.ValueAnimator;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import id.jagr.mod.hanggar.expandableLayout.ExpandableLayout;
import kotlin.jvm.internal.k;

public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f641a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f642b;

    public /* synthetic */ a(Object obj, int i6) {
        this.f641a = i6;
        this.f642b = obj;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f641a) {
            case 0:
                ((ExpandableLayout) this.f642b).setExpansion(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                C0023v vVar = (C0023v) this.f642b;
                vVar.f1804c.setAlpha(floatValue);
                vVar.f1805d.setAlpha(floatValue);
                vVar.f1819s.invalidate();
                return;
            case 2:
                ((TabLayout) this.f642b).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                return;
            case 3:
                ((TextInputLayout) this.f642b).f14207K0.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g gVar = ((BottomSheetBehavior) this.f642b).f13848i;
                if (gVar != null) {
                    gVar.m(floatValue2);
                    return;
                }
                return;
            case 5:
                k.b(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (!(animatedValue instanceof Float)) {
                    animatedValue = null;
                }
                Float f9 = (Float) animatedValue;
                if (f9 != null) {
                    float floatValue3 = f9.floatValue();
                    CircularProgressBar circularProgressBar = (CircularProgressBar) this.f642b;
                    if (circularProgressBar.getIndeterminateMode()) {
                        circularProgressBar.setProgressIndeterminateMode(floatValue3);
                    } else {
                        circularProgressBar.setProgress(floatValue3);
                    }
                    if (circularProgressBar.getIndeterminateMode()) {
                        float f10 = (floatValue3 * ((float) 360)) / ((float) 100);
                        if (!CircularProgressBar.e(circularProgressBar.f15457y)) {
                            f10 = -f10;
                        }
                        circularProgressBar.setStartAngleIndeterminateMode(f10 + 270.0f);
                        return;
                    }
                    return;
                }
                return;
            default:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) this.f642b;
                textView.setScaleX(floatValue4);
                textView.setScaleY(floatValue4);
                return;
        }
    }
}
