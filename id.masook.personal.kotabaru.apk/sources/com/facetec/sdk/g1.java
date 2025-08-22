package com.facetec.sdk;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class g1 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11466a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cu f11467b;

    public /* synthetic */ g1(cu cuVar, int i6) {
        this.f11466a = i6;
        this.f11467b = cuVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f11466a) {
            case 0:
                return this.f11467b.d(view, motionEvent);
            default:
                return this.f11467b.a(view, motionEvent);
        }
    }
}
