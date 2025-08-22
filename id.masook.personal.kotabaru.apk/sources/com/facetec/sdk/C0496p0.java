package com.facetec.sdk;

/* renamed from: com.facetec.sdk.p0  reason: case insensitive filesystem */
public final /* synthetic */ class C0496p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12425a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bf f12426b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f12427c;

    public /* synthetic */ C0496p0(bf bfVar, Runnable runnable, int i6) {
        this.f12425a = i6;
        this.f12426b = bfVar;
        this.f12427c = runnable;
    }

    public final void run() {
        switch (this.f12425a) {
            case 0:
                this.f12426b.c(this.f12427c);
                return;
            default:
                this.f12426b.d(true, this.f12427c);
                return;
        }
    }
}
