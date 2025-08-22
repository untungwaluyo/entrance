package com.facetec.sdk;

/* renamed from: com.facetec.sdk.t0  reason: case insensitive filesystem */
public final /* synthetic */ class C0504t0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13062a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f13063b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f13064c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f13065d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f13066e;

    public /* synthetic */ C0504t0(bf bfVar, boolean z9, boolean z10, FaceTecIDScanNextStep faceTecIDScanNextStep) {
        this.f13065d = bfVar;
        this.f13063b = z9;
        this.f13064c = z10;
        this.f13066e = faceTecIDScanNextStep;
    }

    public final void run() {
        switch (this.f13062a) {
            case 0:
                ((bf) this.f13065d).b(this.f13063b, this.f13064c, (FaceTecIDScanNextStep) this.f13066e);
                return;
            default:
                ((cu) this.f13065d).b(this.f13063b, (Runnable) this.f13066e, this.f13064c);
                return;
        }
    }

    public /* synthetic */ C0504t0(cu cuVar, boolean z9, Runnable runnable, boolean z10) {
        this.f13065d = cuVar;
        this.f13063b = z9;
        this.f13066e = runnable;
        this.f13064c = z10;
    }
}
