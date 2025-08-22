package com.facetec.sdk;

import com.facetec.sdk.aq;

public final /* synthetic */ class c1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10396a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cu f10397b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ aq.c f10398c;

    public /* synthetic */ c1(cu cuVar, aq.c cVar, int i6) {
        this.f10396a = i6;
        this.f10397b = cuVar;
        this.f10398c = cVar;
    }

    public final void run() {
        switch (this.f10396a) {
            case 0:
                this.f10397b.d(this.f10398c);
                return;
            case 1:
                this.f10397b.j(this.f10398c);
                return;
            default:
                this.f10397b.c(this.f10398c);
                return;
        }
    }
}
