package id.jagr.mod.hanggar.expandableLayout;

import D5.b;
import D5.c;
import E5.a;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;

public class ExpandableLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public int f17588a = 300;

    /* renamed from: b  reason: collision with root package name */
    public float f17589b;

    /* renamed from: c  reason: collision with root package name */
    public float f17590c;

    /* renamed from: d  reason: collision with root package name */
    public int f17591d;

    /* renamed from: e  reason: collision with root package name */
    public int f17592e;

    /* renamed from: f  reason: collision with root package name */
    public Interpolator f17593f = new a(a.f1025c);

    /* renamed from: g  reason: collision with root package name */
    public ValueAnimator f17594g;

    public ExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float f9;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, A5.a.f130c);
            this.f17588a = obtainStyledAttributes.getInt(1, 300);
            int i6 = 0;
            if (obtainStyledAttributes.getBoolean(2, false)) {
                f9 = 1.0f;
            } else {
                f9 = 0.0f;
            }
            this.f17590c = f9;
            this.f17591d = obtainStyledAttributes.getInt(0, 1);
            this.f17589b = obtainStyledAttributes.getFloat(3, 1.0f);
            obtainStyledAttributes.recycle();
            this.f17592e = this.f17590c != 0.0f ? 3 : i6;
            setParallax(this.f17589b);
        }
    }

    public int getDuration() {
        return this.f17588a;
    }

    public float getExpansion() {
        return this.f17590c;
    }

    public int getOrientation() {
        return this.f17591d;
    }

    public float getParallax() {
        return this.f17589b;
    }

    public int getState() {
        return this.f17592e;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        ValueAnimator valueAnimator = this.f17594g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onConfigurationChanged(configuration);
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        int i11;
        super.onMeasure(i6, i9);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.f17591d == 0) {
            i10 = measuredWidth;
        } else {
            i10 = measuredHeight;
        }
        if (this.f17590c == 0.0f && i10 == 0) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        setVisibility(i11);
        int round = i10 - Math.round(((float) i10) * this.f17590c);
        float f9 = this.f17589b;
        if (f9 > 0.0f) {
            float f10 = ((float) round) * f9;
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (this.f17591d == 0) {
                    int i13 = 1;
                    if (getLayoutDirection() != 1) {
                        i13 = -1;
                    }
                    childAt.setTranslationX(((float) i13) * f10);
                } else {
                    childAt.setTranslationY(-f10);
                }
            }
        }
        if (this.f17591d == 0) {
            setMeasuredDimension(measuredWidth - round, measuredHeight);
        } else {
            setMeasuredDimension(measuredWidth, measuredHeight - round);
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i6;
        Bundle bundle = (Bundle) parcelable;
        float f9 = bundle.getFloat("expansion");
        this.f17590c = f9;
        if (f9 == 1.0f) {
            i6 = 3;
        } else {
            i6 = 0;
        }
        this.f17592e = i6;
        super.onRestoreInstanceState(bundle.getParcelable("super_state"));
    }

    public final Parcelable onSaveInstanceState() {
        float f9;
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        int i6 = this.f17592e;
        if (i6 == 2 || i6 == 3) {
            f9 = 1.0f;
        } else {
            f9 = 0.0f;
        }
        this.f17590c = f9;
        bundle.putFloat("expansion", f9);
        bundle.putParcelable("super_state", onSaveInstanceState);
        return bundle;
    }

    public void setDuration(int i6) {
        this.f17588a = i6;
    }

    public void setExpanded(boolean z9) {
        boolean z10;
        int i6 = this.f17592e;
        if (i6 == 2 || i6 == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z9 != z10) {
            ValueAnimator valueAnimator = this.f17594g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f17594g = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.f17590c, z9 ? 1.0f : 0.0f});
            this.f17594g = ofFloat;
            ofFloat.setInterpolator(this.f17593f);
            this.f17594g.setDuration((long) this.f17588a);
            this.f17594g.addUpdateListener(new D5.a(this, 0));
            this.f17594g.addListener(new b(this, z9));
            this.f17594g.start();
        }
    }

    public void setExpansion(float f9) {
        float f10 = this.f17590c;
        if (f10 != f9) {
            float f11 = f9 - f10;
            int i6 = 0;
            if (f9 == 0.0f) {
                this.f17592e = 0;
            } else if (f9 == 1.0f) {
                this.f17592e = 3;
            } else if (f11 < 0.0f) {
                this.f17592e = 1;
            } else if (f11 > 0.0f) {
                this.f17592e = 2;
            }
            if (this.f17592e == 0) {
                i6 = 8;
            }
            setVisibility(i6);
            this.f17590c = f9;
            requestLayout();
        }
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f17593f = interpolator;
    }

    public void setOrientation(int i6) {
        if (i6 < 0 || i6 > 1) {
            throw new IllegalArgumentException("Orientation must be either 0 (horizontal) or 1 (vertical)");
        }
        this.f17591d = i6;
    }

    public void setParallax(float f9) {
        this.f17589b = Math.min(1.0f, Math.max(0.0f, f9));
    }

    public void setOnExpansionUpdateListener(c cVar) {
    }
}
