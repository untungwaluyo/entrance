package com.facetec.sdk;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class o1 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ bf f12117a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f12118b;

    public /* synthetic */ o1(Context context, bf bfVar) {
        this.f12117a = bfVar;
        this.f12118b = context;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return du.e(this.f12117a, this.f12118b, view, motionEvent);
    }
}
