package com.facetec.sdk;

import com.facetec.sdk.aq;

public final /* synthetic */ class i1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11847a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ aq f11848b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f11849c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f11850d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Runnable f11851e;

    public /* synthetic */ i1(aq aqVar, int i6, int i9, Runnable runnable, int i10) {
        this.f11847a = i10;
        this.f11848b = aqVar;
        this.f11849c = i6;
        this.f11850d = i9;
        this.f11851e = runnable;
    }

    public final void run() {
        switch (this.f11847a) {
            case 0:
                ((cz) this.f11848b).c(this.f11849c, this.f11850d, this.f11851e);
                return;
            case 1:
                ((cz) this.f11848b).e(this.f11849c, this.f11850d, this.f11851e);
                return;
            default:
                ((cu) this.f11848b).c(this.f11849c, this.f11850d, (aq.c) this.f11851e);
                return;
        }
    }
}
