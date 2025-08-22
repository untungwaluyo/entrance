package com.facetec.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;

/* renamed from: com.facetec.sdk.h  reason: case insensitive filesystem */
final class C0479h extends TextureView {

    /* renamed from: c  reason: collision with root package name */
    private int f11768c;

    /* renamed from: e  reason: collision with root package name */
    private int f11769e;

    public C0479h(Context context) {
        this(context, (AttributeSet) null);
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        super.onMeasure(i6, i9);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i9);
        int i11 = this.f11768c;
        if (i11 == 0 || (i10 = this.f11769e) == 0) {
            setMeasuredDimension(size, size2);
        } else {
            setMeasuredDimension(size, (i10 * size) / i11);
        }
    }

    public final void setAspectRatio(int i6, int i9) {
        if (i6 < 0 || i9 < 0) {
            throw new IllegalArgumentException("Size cannot be negative.");
        }
        this.f11768c = i6;
        this.f11769e = i9;
        requestLayout();
    }

    public C0479h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C0479h(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f11768c = 0;
        this.f11769e = 0;
    }
}
