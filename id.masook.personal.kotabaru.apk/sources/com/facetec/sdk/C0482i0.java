package com.facetec.sdk;

import android.view.View;
import com.facetec.sdk.ce;

/* renamed from: com.facetec.sdk.i0  reason: case insensitive filesystem */
public final /* synthetic */ class C0482i0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11845a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f11846b;

    public /* synthetic */ C0482i0(Object obj, int i6) {
        this.f11845a = i6;
        this.f11846b = obj;
    }

    public final void onClick(View view) {
        switch (this.f11845a) {
            case 0:
                ((bc) this.f11846b).b(view);
                return;
            case 1:
                ((ce.AnonymousClass2) this.f11846b).d(view);
                return;
            default:
                dd.e((FaceTecSessionActivity) this.f11846b, view);
                return;
        }
    }
}
