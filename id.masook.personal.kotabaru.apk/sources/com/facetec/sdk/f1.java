package com.facetec.sdk;

import android.view.View;

public final /* synthetic */ class f1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11175a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cu f11176b;

    public /* synthetic */ f1(cu cuVar, int i6) {
        this.f11175a = i6;
        this.f11176b = cuVar;
    }

    public final void onClick(View view) {
        switch (this.f11175a) {
            case 0:
                this.f11176b.a(view);
                return;
            default:
                this.f11176b.d(view);
                return;
        }
    }
}
