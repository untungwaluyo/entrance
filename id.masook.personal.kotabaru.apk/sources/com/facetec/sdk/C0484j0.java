package com.facetec.sdk;

/* renamed from: com.facetec.sdk.j0  reason: case insensitive filesystem */
public final /* synthetic */ class C0484j0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11907a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bf f11908b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FaceTecIDScanNextStep f11909c;

    public /* synthetic */ C0484j0(bf bfVar, FaceTecIDScanNextStep faceTecIDScanNextStep, int i6) {
        this.f11907a = i6;
        this.f11908b = bfVar;
        this.f11909c = faceTecIDScanNextStep;
    }

    public final void run() {
        switch (this.f11907a) {
            case 0:
                this.f11908b.d(this.f11909c);
                return;
            case 1:
                this.f11908b.e(this.f11909c);
                return;
            case 2:
                this.f11908b.i(this.f11909c);
                return;
            case 3:
                this.f11908b.f(this.f11909c);
                return;
            default:
                this.f11908b.h(this.f11909c);
                return;
        }
    }
}
