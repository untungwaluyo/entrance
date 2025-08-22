package M4;

import C4.g;
import H7.r;
import I0.C0063u;
import I4.w;
import L7.d;
import L7.i;
import M7.a;
import N7.j;
import V7.p;
import android.content.Context;
import android.content.Intent;
import android.os.Messenger;
import android.os.Process;
import com.bumptech.glide.c;
import com.google.firebase.sessions.SessionLifecycleService;
import f8.C0964u;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.k;

/* renamed from: M4.o  reason: case insensitive filesystem */
public final class C0133o extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f4099e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0134p f4100f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ i f4101g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ f0 f4102h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0133o(C0134p pVar, i iVar, f0 f0Var, d dVar) {
        super(2, dVar);
        this.f4100f = pVar;
        this.f4101g = iVar;
        this.f4102h = f0Var;
    }

    public final d d(d dVar, Object obj) {
        return new C0133o(this.f4100f, this.f4101g, this.f4102h, dVar);
    }

    public final Object g(Object obj) {
        boolean z9;
        boolean z10;
        a aVar = a.f4149a;
        int i6 = this.f4099e;
        C0134p pVar = this.f4100f;
        if (i6 == 0) {
            c.p(obj);
            N4.c cVar = N4.c.f4282a;
            this.f4099e = 1;
            obj = cVar.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i6 == 1) {
            c.p(obj);
        } else if (i6 == 2) {
            c.p(obj);
            Q4.j jVar = pVar.f4104b;
            Boolean a3 = jVar.f4800a.a();
            if (a3 != null) {
                z9 = a3.booleanValue();
            } else {
                Boolean a7 = jVar.f4801b.a();
                if (a7 != null) {
                    z9 = a7.booleanValue();
                } else {
                    z9 = true;
                }
            }
            if (z9) {
                i iVar = this.f4101g;
                w wVar = new w(iVar);
                f0 f0Var = this.f4102h;
                k.f(f0Var, "sessionLifecycleServiceBinder");
                Messenger messenger = new Messenger(new a0(iVar));
                C0063u uVar = (C0063u) wVar.f2686e;
                k.f(uVar, "serviceConnection");
                Context context = f0Var.f4055a;
                Intent intent = new Intent(context, SessionLifecycleService.class);
                intent.setAction(String.valueOf(Process.myPid()));
                intent.putExtra("ClientCallbackMessenger", messenger);
                intent.setPackage(context.getPackageName());
                try {
                    z10 = context.bindService(intent, uVar, 65);
                } catch (SecurityException unused) {
                    z10 = false;
                }
                if (!z10) {
                    try {
                        context.unbindService(uVar);
                    } catch (IllegalArgumentException unused2) {
                    }
                }
                g0.f4062c = wVar;
                if (g0.f4061b) {
                    g0.f4061b = false;
                    wVar.w(1);
                }
                g gVar = new g(7);
                V3.g gVar2 = pVar.f4103a;
                gVar2.a();
                gVar2.j.add(gVar);
            }
            return r.f2055a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Collection values = ((Map) obj).values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            Iterator it = values.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((h4.j) it.next()).f16953a.n()) {
                    Q4.j jVar2 = pVar.f4104b;
                    this.f4099e = 2;
                    if (jVar2.b(this) == aVar) {
                        return aVar;
                    }
                }
            }
        }
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0133o) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
