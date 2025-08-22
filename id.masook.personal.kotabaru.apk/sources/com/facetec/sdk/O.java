package com.facetec.sdk;

public final /* synthetic */ class O implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9497a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ay f9498b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ bg f9499c;

    public /* synthetic */ O(ay ayVar, bg bgVar, int i6) {
        this.f9497a = i6;
        this.f9498b = ayVar;
        this.f9499c = bgVar;
    }

    public final void run() {
        switch (this.f9497a) {
            case 0:
                this.f9498b.b(this.f9499c);
                return;
            case 1:
                this.f9498b.i(this.f9499c);
                return;
            default:
                this.f9498b.a(this.f9499c);
                return;
        }
    }
}
