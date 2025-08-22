package com.facetec.sdk;

public final /* synthetic */ class Y0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9545a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0491n f9546b;

    public /* synthetic */ Y0(C0491n nVar, int i6) {
        this.f9545a = i6;
        this.f9546b = nVar;
    }

    public final void run() {
        switch (this.f9545a) {
            case 0:
                ch.d(this.f9546b);
                return;
            default:
                ch.c(this.f9546b);
                return;
        }
    }
}
