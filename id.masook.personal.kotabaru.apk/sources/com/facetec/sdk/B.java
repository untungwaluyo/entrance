package com.facetec.sdk;

public final /* synthetic */ class B implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9322a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0465a f9323b;

    public /* synthetic */ B(C0465a aVar, int i6) {
        this.f9322a = i6;
        this.f9323b = aVar;
    }

    public final void run() {
        switch (this.f9322a) {
            case 0:
                this.f9323b.b();
                return;
            case 1:
                this.f9323b.a();
                return;
            case 2:
                this.f9323b.i();
                return;
            case 3:
                this.f9323b.d();
                return;
            default:
                this.f9323b.e();
                return;
        }
    }
}
