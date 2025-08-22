package com.google.android.material.datepicker;

import android.view.View;

public final class D implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ F f13924b;

    public D(F f9, int i6) {
        this.f13924b = f9;
        this.f13923a = i6;
    }

    public final void onClick(View view) {
        F f9 = this.f13924b;
        s b9 = s.b(this.f13923a, f9.f13926d.f13973Z.f14025b);
        l lVar = f9.f13926d;
        C0647b bVar = lVar.f13972Y;
        s sVar = bVar.f13936a;
        if (b9.compareTo(sVar) < 0) {
            b9 = sVar;
        } else {
            s sVar2 = bVar.f13937b;
            if (b9.compareTo(sVar2) > 0) {
                b9 = sVar2;
            }
        }
        lVar.a0(b9);
        lVar.b0(1);
    }
}
