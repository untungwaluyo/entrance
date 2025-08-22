package com.facetec.sdk;

import android.view.View;

public final /* synthetic */ class D0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9333a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bn f9334b;

    public /* synthetic */ D0(bn bnVar, int i6) {
        this.f9333a = i6;
        this.f9334b = bnVar;
    }

    public final void onClick(View view) {
        switch (this.f9333a) {
            case 0:
                this.f9334b.d(view);
                return;
            default:
                this.f9334b.a(view);
                return;
        }
    }
}
