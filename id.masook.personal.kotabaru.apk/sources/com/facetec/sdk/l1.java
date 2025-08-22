package com.facetec.sdk;

public final /* synthetic */ class l1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11959a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ dc f11960b;

    public /* synthetic */ l1(dc dcVar, int i6) {
        this.f11959a = i6;
        this.f11960b = dcVar;
    }

    public final void run() {
        switch (this.f11959a) {
            case 0:
                this.f11960b.a();
                return;
            default:
                this.f11960b.b();
                return;
        }
    }
}
