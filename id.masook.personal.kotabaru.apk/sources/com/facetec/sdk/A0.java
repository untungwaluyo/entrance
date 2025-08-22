package com.facetec.sdk;

public final /* synthetic */ class A0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9319a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bn f9320b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f9321c;

    public /* synthetic */ A0(bn bnVar, boolean z9, int i6) {
        this.f9319a = i6;
        this.f9320b = bnVar;
        this.f9321c = z9;
    }

    public final void run() {
        switch (this.f9319a) {
            case 0:
                this.f9320b.f(this.f9321c);
                return;
            case 1:
                this.f9320b.j(this.f9321c);
                return;
            case 2:
                this.f9320b.g(this.f9321c);
                return;
            default:
                this.f9320b.h(this.f9321c);
                return;
        }
    }
}
