package com.facetec.sdk;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class C0 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9328a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bn f9329b;

    public /* synthetic */ C0(bn bnVar, int i6) {
        this.f9328a = i6;
        this.f9329b = bnVar;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f9328a) {
            case 0:
                return this.f9329b.d(view, motionEvent);
            default:
                return this.f9329b.c(view, motionEvent);
        }
    }
}
