package O3;

import K5.h;
import P3.j;
import P3.k;
import P3.o;
import android.os.RemoteException;
import android.util.Log;
import f3.C0933j;

public final class g extends k {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4491b = 0;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0933j f4492c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4493d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f4494e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(i iVar, C0933j jVar, String str, C0933j jVar2) {
        super(jVar);
        this.f4494e = iVar;
        this.f4493d = str;
        this.f4492c = jVar2;
    }

    public final void a() {
        switch (this.f4491b) {
            case 0:
                C0933j jVar = this.f4492c;
                i iVar = (i) this.f4494e;
                String str = (String) this.f4493d;
                try {
                    iVar.f4500a.f4570m.h(iVar.f4501b, i.a(iVar, str), new h(iVar, jVar, str));
                    return;
                } catch (RemoteException e9) {
                    j jVar2 = i.f4498e;
                    Object[] objArr = {str};
                    jVar2.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        j.b(jVar2.f4551a, "requestUpdateInfo(%s)", objArr);
                    }
                    jVar.b(new RuntimeException(e9));
                    return;
                }
            default:
                synchronized (((o) this.f4494e).f4564f) {
                    try {
                        o oVar = (o) this.f4494e;
                        C0933j jVar3 = this.f4492c;
                        oVar.f4563e.add(jVar3);
                        jVar3.f16151a.a(new h((Object) oVar, (Object) jVar3, 16));
                        if (((o) this.f4494e).f4568k.getAndIncrement() > 0) {
                            ((o) this.f4494e).f4560b.a("Already connected to the service.", new Object[0]);
                        }
                        o.b((o) this.f4494e, (g) this.f4493d);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(o oVar, C0933j jVar, C0933j jVar2, g gVar) {
        super(jVar);
        this.f4494e = oVar;
        this.f4492c = jVar2;
        this.f4493d = gVar;
    }
}
