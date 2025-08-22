package com.facetec.sdk;

import android.content.Context;

public final /* synthetic */ class K implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f9476a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f9477b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f9478c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f9479d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f9480e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Runnable f9481f;

    public /* synthetic */ K(Context context, String str, String str2, String str3, long j, Runnable runnable) {
        this.f9476a = context;
        this.f9477b = str;
        this.f9478c = str2;
        this.f9479d = str3;
        this.f9480e = j;
        this.f9481f = runnable;
    }

    public final void run() {
        ao.e(this.f9476a, this.f9477b, this.f9478c, this.f9479d, true, this.f9480e, this.f9481f);
    }
}
