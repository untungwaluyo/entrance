package com.facetec.sdk;

public final /* synthetic */ class L0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9486a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bx f9487b;

    public /* synthetic */ L0(bx bxVar, int i6) {
        this.f9486a = i6;
        this.f9487b = bxVar;
    }

    public final void run() {
        switch (this.f9486a) {
            case 0:
                this.f9487b.j();
                return;
            case 1:
                this.f9487b.i();
                return;
            case 2:
                this.f9487b.d();
                return;
            default:
                this.f9487b.h();
                return;
        }
    }
}
