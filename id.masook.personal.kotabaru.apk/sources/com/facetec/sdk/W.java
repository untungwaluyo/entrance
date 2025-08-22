package com.facetec.sdk;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.facetec.sdk.ce;

public final /* synthetic */ class W implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9531a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9532b;

    public /* synthetic */ W(Object obj, int i6) {
        this.f9531a = i6;
        this.f9532b = obj;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f9531a) {
            case 0:
                return ((C0467b) this.f9532b).a(view, motionEvent);
            case 1:
                return ((bc) this.f9532b).a(view, motionEvent);
            case 2:
                return ((ce.AnonymousClass2) this.f9532b).c(view, motionEvent);
            case 3:
                return dd.d((FaceTecSessionActivity) this.f9532b, view, motionEvent);
            case 4:
                return ay.e((Context) this.f9532b, view, motionEvent);
            case 5:
                return ((ay) this.f9532b).b(view, motionEvent);
            default:
                return ((ce) this.f9532b).c(view, motionEvent);
        }
    }
}
