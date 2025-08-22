package com.facetec.sdk;

import com.facetec.sdk.aq;

public final /* synthetic */ class k1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11955a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ dc f11956b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ aq.c f11957c;

    public /* synthetic */ k1(dc dcVar, aq.c cVar, int i6) {
        this.f11955a = i6;
        this.f11956b = dcVar;
        this.f11957c = cVar;
    }

    public final void run() {
        switch (this.f11955a) {
            case 0:
                this.f11956b.a(this.f11957c);
                return;
            case 1:
                this.f11956b.b(this.f11957c);
                return;
            default:
                this.f11956b.d(this.f11957c);
                return;
        }
    }
}
