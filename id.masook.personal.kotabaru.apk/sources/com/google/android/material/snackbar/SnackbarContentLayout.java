package com.google.android.material.snackbar;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import l1.C1393f;

public class SnackbarContentLayout extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public TextView f14135a;

    /* renamed from: b  reason: collision with root package name */
    public Button f14136b;

    /* renamed from: c  reason: collision with root package name */
    public int f14137c;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1393f.u(context, R.attr.motionEasingEmphasizedInterpolator, C1041a.f16919b);
    }

    public final boolean a(int i6, int i9, int i10) {
        boolean z9;
        if (i6 != getOrientation()) {
            setOrientation(i6);
            z9 = true;
        } else {
            z9 = false;
        }
        if (this.f14135a.getPaddingTop() == i9 && this.f14135a.getPaddingBottom() == i10) {
            return z9;
        }
        TextView textView = this.f14135a;
        if (ViewCompat.K(textView)) {
            ViewCompat.n0(textView, ViewCompat.x(textView), i9, ViewCompat.w(textView), i10);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i9, textView.getPaddingRight(), i10);
        return true;
    }

    public Button getActionView() {
        return this.f14136b;
    }

    public TextView getMessageView() {
        return this.f14135a;
    }

    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f14135a = (TextView) findViewById(R.id.snackbar_text);
        this.f14136b = (Button) findViewById(R.id.snackbar_action);
    }

    public final void onMeasure(int i6, int i9) {
        boolean z9;
        super.onMeasure(i6, i9);
        if (getOrientation() != 1) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
            Layout layout = this.f14135a.getLayout();
            if (layout == null || layout.getLineCount() <= 1) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (!z9 || this.f14137c <= 0 || this.f14136b.getMeasuredWidth() <= this.f14137c) {
                if (!z9) {
                    dimensionPixelSize = dimensionPixelSize2;
                }
                if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                    return;
                }
            } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
                return;
            }
            super.onMeasure(i6, i9);
        }
    }

    public void setMaxInlineActionWidth(int i6) {
        this.f14137c = i6;
    }
}
