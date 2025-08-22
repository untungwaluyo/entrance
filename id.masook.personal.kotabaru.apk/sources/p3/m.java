package P3;

import I0.C0063u;

public final class m extends k {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4554b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4555c;

    public /* synthetic */ m(Object obj, int i6) {
        this.f4554b = i6;
        this.f4555c = obj;
    }

    public final void a() {
        switch (this.f4554b) {
            case 0:
                synchronized (((o) this.f4555c).f4564f) {
                    try {
                        if (((o) this.f4555c).f4568k.get() > 0) {
                            if (((o) this.f4555c).f4568k.decrementAndGet() > 0) {
                                ((o) this.f4555c).f4560b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                                return;
                            }
                        }
                        o oVar = (o) this.f4555c;
                        if (oVar.f4570m != null) {
                            oVar.f4560b.a("Unbind from service.", new Object[0]);
                            o oVar2 = (o) this.f4555c;
                            oVar2.f4559a.unbindService(oVar2.f4569l);
                            o oVar3 = (o) this.f4555c;
                            oVar3.f4565g = false;
                            oVar3.f4570m = null;
                            oVar3.f4569l = null;
                        }
                        ((o) this.f4555c).d();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                o oVar4 = (o) ((C0063u) this.f4555c).f2402b;
                oVar4.f4560b.a("unlinkToDeath", new Object[0]);
                oVar4.f4570m.asBinder().unlinkToDeath(oVar4.j, 0);
                oVar4.f4570m = null;
                oVar4.f4565g = false;
                return;
        }
    }
}
