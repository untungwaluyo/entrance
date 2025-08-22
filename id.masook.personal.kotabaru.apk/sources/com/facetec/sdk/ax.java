package com.facetec.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

class ax extends TextView {

    /* renamed from: b  reason: collision with root package name */
    private boolean f9871b = false;

    public ax(Context context) {
        super(context);
        e();
    }

    private void e() {
        if (!this.f9871b) {
            this.f9871b = true;
            setIncludeFontPadding(ba.e(as.f9808a));
        }
    }

    public ax(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }

    public ax(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        e();
    }
}
