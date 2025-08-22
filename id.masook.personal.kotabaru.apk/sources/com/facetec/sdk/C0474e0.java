package com.facetec.sdk;

/* renamed from: com.facetec.sdk.e0  reason: case insensitive filesystem */
public final /* synthetic */ class C0474e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11048a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bc f11049b;

    public /* synthetic */ C0474e0(bc bcVar, int i6) {
        this.f11048a = i6;
        this.f11049b = bcVar;
    }

    public final void run() {
        switch (this.f11048a) {
            case 0:
                this.f11049b.B();
                return;
            case 1:
                this.f11049b.D();
                return;
            case 2:
                this.f11049b.z();
                return;
            case 3:
                this.f11049b.u();
                return;
            case 4:
                this.f11049b.A();
                return;
            default:
                this.f11049b.C();
                return;
        }
    }
}
