package com.facetec.sdk;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;

public final /* synthetic */ class U0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ce f9525a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EditText f9526b;

    public /* synthetic */ U0(ce ceVar, EditText editText) {
        this.f9525a = ceVar;
        this.f9526b = editText;
    }

    public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
        return this.f9525a.c(this.f9526b, textView, i6, keyEvent);
    }
}
