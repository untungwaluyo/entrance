package c4;

import K4.c;

/* renamed from: c4.e  reason: case insensitive filesystem */
public final /* synthetic */ class C0452e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9088a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0454g f9089b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Runnable f9090c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f9091d;

    public /* synthetic */ C0452e(C0454g gVar, Runnable runnable, c cVar, int i6) {
        this.f9088a = i6;
        this.f9089b = gVar;
        this.f9090c = runnable;
        this.f9091d = cVar;
    }

    public final void run() {
        switch (this.f9088a) {
            case 0:
                C0454g gVar = this.f9089b;
                gVar.f9096a.execute(new C0450c(this.f9090c, this.f9091d, 0));
                return;
            case 1:
                C0454g gVar2 = this.f9089b;
                gVar2.f9096a.execute(new C0450c(this.f9090c, this.f9091d, 2));
                return;
            default:
                C0454g gVar3 = this.f9089b;
                gVar3.f9096a.execute(new C0450c(this.f9090c, this.f9091d, 1));
                return;
        }
    }
}
