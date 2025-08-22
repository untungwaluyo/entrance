package com.facetec.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;

/* renamed from: com.facetec.sdk.f  reason: case insensitive filesystem */
final class C0475f extends SurfaceView {

    /* renamed from: a  reason: collision with root package name */
    private int f11172a;

    /* renamed from: e  reason: collision with root package name */
    private int f11173e;

    public C0475f(Context context) {
        this(context, (AttributeSet) null);
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        super.onMeasure(i6, i9);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i9);
        int i11 = this.f11173e;
        if (i11 == 0 || (i10 = this.f11172a) == 0) {
            setMeasuredDimension(size, size2);
        } else {
            setMeasuredDimension(size, (i10 * size) / i11);
        }
    }

    public final void setAspectRatio(int i6, int i9) {
        if (i6 < 0 || i9 < 0) {
            throw new IllegalArgumentException("Size cannot be negative.");
        }
        this.f11173e = i6;
        this.f11172a = i9;
        requestLayout();
    }

    public C0475f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C0475f(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f11173e = 0;
        this.f11172a = 0;
    }
}
