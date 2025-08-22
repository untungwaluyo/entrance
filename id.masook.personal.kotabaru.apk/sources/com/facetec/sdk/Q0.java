package com.facetec.sdk;

public final /* synthetic */ class Q0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9510a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cb f9511b;

    public /* synthetic */ Q0(cb cbVar, int i6) {
        this.f9510a = i6;
        this.f9511b = cbVar;
    }

    public final void run() {
        switch (this.f9510a) {
            case 0:
                this.f9511b.f();
                return;
            default:
                this.f9511b.a();
                return;
        }
    }
}
