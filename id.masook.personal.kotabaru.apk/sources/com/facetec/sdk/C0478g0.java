package com.facetec.sdk;

import android.content.Context;
import android.widget.ImageView;
import com.facetec.sdk.FaceTecSDK;

/* renamed from: com.facetec.sdk.g0  reason: case insensitive filesystem */
public final /* synthetic */ class C0478g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11462a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f11463b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f11464c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f11465d;

    public /* synthetic */ C0478g0(int i6, Object obj, Object obj2, boolean z9) {
        this.f11462a = i6;
        this.f11463b = obj;
        this.f11464c = z9;
        this.f11465d = obj2;
    }

    public final void run() {
        switch (this.f11462a) {
            case 0:
                ((bc) this.f11463b).b(this.f11464c, (ImageView) this.f11465d);
                return;
            case 1:
                ((bc) this.f11463b).c((Context) this.f11465d, this.f11464c);
                return;
            case 2:
                ((bf) this.f11463b).c(this.f11464c, (String) this.f11465d);
                return;
            default:
                bh.c(this.f11464c, (Context) this.f11463b, (FaceTecSDK.InitializeCallback) this.f11465d);
                return;
        }
    }

    public /* synthetic */ C0478g0(bc bcVar, Context context, boolean z9) {
        this.f11462a = 1;
        this.f11463b = bcVar;
        this.f11465d = context;
        this.f11464c = z9;
    }

    public /* synthetic */ C0478g0(boolean z9, Context context, FaceTecSDK.InitializeCallback initializeCallback) {
        this.f11462a = 3;
        this.f11464c = z9;
        this.f11463b = context;
        this.f11465d = initializeCallback;
    }
}
