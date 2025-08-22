package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.fa;
import com.facetec.sdk.qw;

/* renamed from: com.facetec.sdk.x0  reason: case insensitive filesystem */
public final /* synthetic */ class C0512x0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f13111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f13112b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FaceTecSDK.InitializeCallback f13113c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f13114d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f13115e;

    public /* synthetic */ C0512x0(String str, Context context, FaceTecSDK.InitializeCallback initializeCallback, String str2, String str3) {
        this.f13111a = str;
        this.f13112b = context;
        this.f13113c = initializeCallback;
        this.f13114d = str2;
        this.f13115e = str3;
    }

    public final void run() {
        bh.b(-12984639, oo.o(), 12984641, new Object[]{this.f13111a, this.f13112b, this.f13113c, this.f13114d, this.f13115e}, fm.a(), qw.AnonymousClass1.c(), fa.AnonymousClass8.e());
    }
}
