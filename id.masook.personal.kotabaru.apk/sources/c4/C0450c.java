package c4;

import K4.c;

/* renamed from: c4.c  reason: case insensitive filesystem */
public final /* synthetic */ class C0450c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9079a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f9080b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c f9081c;

    public /* synthetic */ C0450c(Runnable runnable, c cVar, int i6) {
        this.f9079a = i6;
        this.f9080b = runnable;
        this.f9081c = cVar;
    }

    public final void run() {
        switch (this.f9079a) {
            case 0:
                try {
                    this.f9080b.run();
                    return;
                } catch (Exception e9) {
                    ((C0456i) this.f9081c.f3545b).k(e9);
                    throw e9;
                }
            case 1:
                try {
                    this.f9080b.run();
                    return;
                } catch (Exception e10) {
                    ((C0456i) this.f9081c.f3545b).k(e10);
                    return;
                }
            default:
                Runnable runnable = this.f9080b;
                C0456i iVar = (C0456i) this.f9081c.f3545b;
                try {
                    runnable.run();
                    iVar.j((Object) null);
                    return;
                } catch (Exception e11) {
                    iVar.k(e11);
                    return;
                }
        }
    }
}
