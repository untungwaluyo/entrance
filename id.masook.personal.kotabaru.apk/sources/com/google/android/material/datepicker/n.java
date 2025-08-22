package com.google.android.material.datepicker;

import V.C0204n;
import V.n0;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;

public final class n implements C0204n {

    /* renamed from: a  reason: collision with root package name */
    public final View f13983a;

    /* renamed from: b  reason: collision with root package name */
    public int f13984b;

    /* renamed from: c  reason: collision with root package name */
    public int f13985c;

    public n(View view) {
        this.f13983a = view;
    }

    public WindowInsetsCompat l(View view, WindowInsetsCompat windowInsetsCompat) {
        int i6 = windowInsetsCompat.e(n0.d()).f3878b;
        View view2 = this.f13983a;
        int i9 = this.f13984b;
        if (i9 >= 0) {
            view2.getLayoutParams().height = i9 + i6;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f13985c + i6, view2.getPaddingRight(), view2.getPaddingBottom());
        return windowInsetsCompat;
    }

    public n(View view, int i6, int i9) {
        this.f13984b = i6;
        this.f13983a = view;
        this.f13985c = i9;
    }
}
