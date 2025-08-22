package com.facetec.sdk;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class T0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ce f9521a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f9522b;

    public /* synthetic */ T0(ce ceVar, EditText editText) {
        this.f9521a = ceVar;
        this.f9522b = editText;
    }

    public final void onFocusChange(View view, boolean z9) {
        this.f9521a.a(this.f9522b, view, z9);
    }
}
