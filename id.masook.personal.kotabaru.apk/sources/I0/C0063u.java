package I0;

import I4.w;
import L7.d;
import L7.i;
import M4.c0;
import P3.m;
import P3.n;
import P3.o;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.RemoteException;
import f8.C0965v;
import f8.C0966w;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.jvm.internal.k;

/* renamed from: I0.u  reason: case insensitive filesystem */
public final class C0063u implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2401a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2402b;

    public /* synthetic */ C0063u(Object obj, int i6) {
        this.f2401a = i6;
        this.f2402b = obj;
    }

    /* JADX WARNING: type inference failed for: r5v7, types: [java.lang.Object, I0.e] */
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C0049f fVar;
        Object obj = this.f2402b;
        switch (this.f2401a) {
            case 0:
                k.f(componentName, "name");
                k.f(iBinder, "service");
                int i6 = C0065w.f2413h;
                IInterface queryLocalInterface = iBinder.queryLocalInterface(C0049f.f2295b);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof C0049f)) {
                    ? obj2 = new Object();
                    obj2.f2289g = iBinder;
                    fVar = obj2;
                } else {
                    fVar = (C0049f) queryLocalInterface;
                }
                C0064v vVar = (C0064v) obj;
                vVar.f2409g = fVar;
                try {
                    vVar.f2408f = fVar.t(vVar.j, vVar.f2403a);
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            case 1:
                w wVar = (w) obj;
                ((LinkedBlockingDeque) wVar.f2685d).size();
                wVar.f2684c = new Messenger(iBinder);
                ArrayList arrayList = new ArrayList();
                ((LinkedBlockingDeque) wVar.f2685d).drainTo(arrayList);
                C0966w.q(C0966w.b((i) wVar.f2683b), (i) null, (C0965v) null, new c0(wVar, arrayList, (d) null), 3);
                return;
            default:
                o oVar = (o) obj;
                oVar.f4560b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                oVar.a().post(new n(this, iBinder));
                return;
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        Object obj = this.f2402b;
        switch (this.f2401a) {
            case 0:
                k.f(componentName, "name");
                ((C0064v) obj).f2409g = null;
                return;
            case 1:
                w wVar = (w) obj;
                wVar.f2684c = null;
                wVar.getClass();
                return;
            default:
                o oVar = (o) obj;
                oVar.f4560b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                oVar.a().post(new m(this, 1));
                return;
        }
    }
}
