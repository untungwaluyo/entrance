package com.facetec.sdk;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

class dh extends RelativeLayout {

    /* renamed from: e  reason: collision with root package name */
    private int f10807e = b();

    public dh(Context context) {
        super(context);
    }

    private static int b() {
        return (int) (((float) dm.e().width) * di.e());
    }

    public void setXFraction(float f9) {
        float f10;
        int i6 = this.f10807e;
        if (i6 > 0) {
            f10 = f9 * ((float) i6);
        } else {
            f10 = -9999.0f;
        }
        setX(f10);
    }

    public dh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
