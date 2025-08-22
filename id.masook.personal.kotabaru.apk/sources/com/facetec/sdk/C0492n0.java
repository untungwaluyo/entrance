package com.facetec.sdk;

/* renamed from: com.facetec.sdk.n0  reason: case insensitive filesystem */
public final /* synthetic */ class C0492n0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11986a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bf f11987b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f11988c;

    public /* synthetic */ C0492n0(bf bfVar, String str, int i6) {
        this.f11986a = i6;
        this.f11987b = bfVar;
        this.f11988c = str;
    }

    public final void run() {
        switch (this.f11986a) {
            case 0:
                this.f11987b.f(this.f11988c);
                return;
            default:
                this.f11987b.i(this.f11988c);
                return;
        }
    }
}
