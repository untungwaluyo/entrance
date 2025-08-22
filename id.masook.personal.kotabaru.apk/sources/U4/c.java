package U4;

import S4.B;
import S4.n;
import Z4.a;
import a5.C0263a;
import a5.b;

public final class c extends B {

    /* renamed from: a  reason: collision with root package name */
    public volatile B f5576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f5577b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f5578c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ n f5579d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ a f5580e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d f5581f;

    public c(d dVar, boolean z9, boolean z10, n nVar, a aVar) {
        this.f5581f = dVar;
        this.f5577b = z9;
        this.f5578c = z10;
        this.f5579d = nVar;
        this.f5580e = aVar;
    }

    public final Object b(C0263a aVar) {
        if (this.f5577b) {
            aVar.G0();
            return null;
        }
        B b9 = this.f5576a;
        if (b9 == null) {
            b9 = this.f5579d.d(this.f5581f, this.f5580e);
            this.f5576a = b9;
        }
        return b9.b(aVar);
    }

    public final void c(b bVar, Object obj) {
        if (this.f5578c) {
            bVar.w();
            return;
        }
        B b9 = this.f5576a;
        if (b9 == null) {
            b9 = this.f5579d.d(this.f5581f, this.f5580e);
            this.f5576a = b9;
        }
        b9.c(bVar, obj);
    }
}
