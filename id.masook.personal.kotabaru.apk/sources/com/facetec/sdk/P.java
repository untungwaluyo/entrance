package com.facetec.sdk;

import android.view.View;

public final /* synthetic */ class P implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9502a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9503b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f9504c;

    public /* synthetic */ P(Object obj, Object obj2, int i6) {
        this.f9502a = i6;
        this.f9503b = obj;
        this.f9504c = obj2;
    }

    public final void onClick(View view) {
        switch (this.f9502a) {
            case 0:
                ((ay) this.f9503b).e((bg) this.f9504c, view);
                return;
            case 1:
                ((C0467b) this.f9503b).e((Runnable) this.f9504c, view);
                return;
            default:
                ((C0481i) this.f9503b).d((Runnable) this.f9504c, view);
                return;
        }
    }
}
