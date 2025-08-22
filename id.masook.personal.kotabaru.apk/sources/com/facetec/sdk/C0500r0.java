package com.facetec.sdk;

/* renamed from: com.facetec.sdk.r0  reason: case insensitive filesystem */
public final /* synthetic */ class C0500r0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12967a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bf f12968b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f12969c;

    public /* synthetic */ C0500r0(bf bfVar, boolean z9, int i6) {
        this.f12967a = i6;
        this.f12968b = bfVar;
        this.f12969c = z9;
    }

    public final void run() {
        switch (this.f12967a) {
            case 0:
                this.f12968b.g(this.f12969c);
                return;
            case 1:
                this.f12968b.i(this.f12969c);
                return;
            default:
                this.f12968b.h(this.f12969c);
                return;
        }
    }
}
