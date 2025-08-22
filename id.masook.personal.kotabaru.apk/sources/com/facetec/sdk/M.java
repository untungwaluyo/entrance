package com.facetec.sdk;

public final /* synthetic */ class M implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9488a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bg f9489b;

    public /* synthetic */ M(bg bgVar, int i6) {
        this.f9488a = i6;
        this.f9489b = bgVar;
    }

    public final void run() {
        switch (this.f9488a) {
            case 0:
                ay.c(this.f9489b);
                return;
            case 1:
                ay.e(this.f9489b);
                return;
            case 2:
                ay.d(this.f9489b);
                return;
            case 3:
                ay.g(this.f9489b);
                return;
            default:
                this.f9489b.w();
                return;
        }
    }
}
