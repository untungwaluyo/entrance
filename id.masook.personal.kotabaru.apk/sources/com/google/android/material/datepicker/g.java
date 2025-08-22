package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

public final class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13958a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w f13959b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ l f13960c;

    public /* synthetic */ g(l lVar, w wVar, int i6) {
        this.f13958a = i6;
        this.f13960c = lVar;
        this.f13959b = wVar;
    }

    public final void onClick(View view) {
        switch (this.f13958a) {
            case 0:
                l lVar = this.f13960c;
                int M02 = ((LinearLayoutManager) lVar.f13977s0.getLayoutManager()).M0() - 1;
                if (M02 >= 0) {
                    Calendar d9 = C.d(this.f13959b.f14042d.f13936a.f14024a);
                    d9.add(2, M02);
                    lVar.a0(new s(d9));
                    return;
                }
                return;
            default:
                l lVar2 = this.f13960c;
                int L02 = ((LinearLayoutManager) lVar2.f13977s0.getLayoutManager()).L0() + 1;
                if (L02 < lVar2.f13977s0.getAdapter().a()) {
                    Calendar d10 = C.d(this.f13959b.f14042d.f13936a.f14024a);
                    d10.add(2, L02);
                    lVar2.a0(new s(d10));
                    return;
                }
                return;
        }
    }
}
