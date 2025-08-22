package com.facetec.sdk;

public final /* synthetic */ class H0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9461a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bq f9462b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f9463c;

    public /* synthetic */ H0(bq bqVar, Runnable runnable, int i6) {
        this.f9461a = i6;
        this.f9462b = bqVar;
        this.f9463c = runnable;
    }

    public final void run() {
        switch (this.f9461a) {
            case 0:
                this.f9462b.c(this.f9463c);
                return;
            default:
                this.f9462b.d(this.f9463c);
                return;
        }
    }
}
