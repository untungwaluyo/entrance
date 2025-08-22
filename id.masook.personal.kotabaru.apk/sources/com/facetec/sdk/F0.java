package com.facetec.sdk;

import com.facetec.sdk.bn;

public final /* synthetic */ class F0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9339a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f9340b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f9341c;

    public /* synthetic */ F0(int i6, Object obj, boolean z9) {
        this.f9339a = i6;
        this.f9341c = obj;
        this.f9340b = z9;
    }

    public final void run() {
        switch (this.f9339a) {
            case 0:
                ((bn.AnonymousClass3) this.f9341c).e(this.f9340b);
                return;
            case 1:
                ((ch) this.f9341c).c(this.f9340b);
                return;
            default:
                ((cu) this.f9341c).d(this.f9340b);
                return;
        }
    }
}
