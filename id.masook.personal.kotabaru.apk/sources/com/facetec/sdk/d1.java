package com.facetec.sdk;

public final /* synthetic */ class d1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10757a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cu f10758b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f10759c;

    public /* synthetic */ d1(cu cuVar, Runnable runnable, int i6) {
        this.f10757a = i6;
        this.f10758b = cuVar;
        this.f10759c = runnable;
    }

    public final void run() {
        switch (this.f10757a) {
            case 0:
                this.f10758b.n(this.f10759c);
                return;
            case 1:
                this.f10758b.j(this.f10759c);
                return;
            case 2:
                this.f10758b.f(this.f10759c);
                return;
            case 3:
                this.f10758b.i(this.f10759c);
                return;
            case 4:
                this.f10758b.o(this.f10759c);
                return;
            default:
                this.f10758b.h(this.f10759c);
                return;
        }
    }
}
