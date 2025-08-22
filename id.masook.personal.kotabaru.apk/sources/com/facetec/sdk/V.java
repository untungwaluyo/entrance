package com.facetec.sdk;

public final /* synthetic */ class V implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9527a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f9528b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f9529c;

    public /* synthetic */ V(Object obj, int i6, int i9) {
        this.f9527a = i9;
        this.f9529c = obj;
        this.f9528b = i6;
    }

    public final void run() {
        switch (this.f9527a) {
            case 0:
                ((az) this.f9529c).c(this.f9528b);
                return;
            case 1:
                ((bn) this.f9529c).a(this.f9528b);
                return;
            case 2:
                ((ce) this.f9529c).e(this.f9528b);
                return;
            case 3:
                ((cu) this.f9529c).d(this.f9528b);
                return;
            default:
                ((dc) this.f9529c).a(this.f9528b);
                return;
        }
    }
}
