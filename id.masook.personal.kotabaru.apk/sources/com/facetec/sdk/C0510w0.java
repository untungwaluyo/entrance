package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.C0515z;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.au;
import com.facetec.sdk.fa;
import com.facetec.sdk.ok;

/* renamed from: com.facetec.sdk.w0  reason: case insensitive filesystem */
public final /* synthetic */ class C0510w0 implements au.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f13105a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FaceTecSDK.InitializeCallback f13106b;

    public /* synthetic */ C0510w0(Context context, FaceTecSDK.InitializeCallback initializeCallback) {
        this.f13105a = context;
        this.f13106b = initializeCallback;
    }

    public final void onCompletion(au.c cVar, String str) {
        bh.b(-1428041540, bw.d(), 1428041545, new Object[]{this.f13105a, this.f13106b, cVar, str}, ok.AnonymousClass2.g(), fa.AnonymousClass7.b(), C0515z.c.c());
    }
}
