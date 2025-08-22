package com.facetec.sdk;

public final /* synthetic */ class H implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9459a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ak f9460b;

    public /* synthetic */ H(ak akVar, int i6) {
        this.f9459a = i6;
        this.f9460b = akVar;
    }

    public final void run() {
        switch (this.f9459a) {
            case 0:
                this.f9460b.y();
                return;
            case 1:
                this.f9460b.w();
                return;
            case 2:
                this.f9460b.v();
                return;
            default:
                this.f9460b.x();
                return;
        }
    }
}
