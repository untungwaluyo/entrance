package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.ao;
import com.facetec.sdk.fo;
import com.facetec.sdk.fw;

public final /* synthetic */ class L implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9484a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f9485b;

    public /* synthetic */ L(Context context, int i6) {
        this.f9484a = i6;
        this.f9485b = context;
    }

    public final void run() {
        switch (this.f9484a) {
            case 0:
                ao.c(this.f9485b);
                return;
            case 1:
                ap.g(this.f9485b);
                return;
            case 2:
                bb.c(this.f9485b);
                return;
            case 3:
                bh.p(this.f9485b);
                return;
            case 4:
                bh.t(this.f9485b);
                return;
            case 5:
                bh.s(this.f9485b);
                return;
            case 6:
                bh.r(this.f9485b);
                return;
            case 7:
                bz.a(nl.d(), 917806327, new Object[]{this.f9485b}, -917806326, fw.AnonymousClass3.a(), ao.AnonymousClass2.c(), fo.AnonymousClass2.a());
                return;
            case 8:
                ch.c(this.f9485b);
                return;
            case 9:
                ch.d(this.f9485b);
                return;
            case 10:
                cp.d(this.f9485b);
                return;
            case 11:
                du.a(this.f9485b);
                return;
            default:
                C0497q.a(this.f9485b);
                return;
        }
    }
}
