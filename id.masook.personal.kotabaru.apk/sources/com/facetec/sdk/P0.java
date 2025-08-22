package com.facetec.sdk;

public final /* synthetic */ class P0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9505a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ by f9506b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f9507c;

    public /* synthetic */ P0(by byVar, boolean z9, int i6) {
        this.f9505a = i6;
        this.f9506b = byVar;
        this.f9507c = z9;
    }

    public final void run() {
        switch (this.f9505a) {
            case 0:
                this.f9506b.h(this.f9507c);
                return;
            default:
                this.f9506b.g(this.f9507c);
                return;
        }
    }
}
