package P3;

import I0.C0063u;
import O3.g;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import f3.C0933j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

public final class o {

    /* renamed from: n  reason: collision with root package name */
    public static final HashMap f4558n = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final Context f4559a;

    /* renamed from: b  reason: collision with root package name */
    public final j f4560b;

    /* renamed from: c  reason: collision with root package name */
    public final String f4561c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f4562d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f4563e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public final Object f4564f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public boolean f4565g;

    /* renamed from: h  reason: collision with root package name */
    public final Intent f4566h;

    /* renamed from: i  reason: collision with root package name */
    public final WeakReference f4567i;
    public final l j = new l(this);

    /* renamed from: k  reason: collision with root package name */
    public final AtomicInteger f4568k = new AtomicInteger(0);

    /* renamed from: l  reason: collision with root package name */
    public C0063u f4569l;

    /* renamed from: m  reason: collision with root package name */
    public h f4570m;

    public o(Context context, j jVar, Intent intent) {
        this.f4559a = context;
        this.f4560b = jVar;
        this.f4561c = "AppUpdateService";
        this.f4566h = intent;
        this.f4567i = new WeakReference((Object) null);
    }

    public static void b(o oVar, g gVar) {
        h hVar = oVar.f4570m;
        ArrayList arrayList = oVar.f4562d;
        j jVar = oVar.f4560b;
        if (hVar == null && !oVar.f4565g) {
            jVar.a("Initiate binding to the service.", new Object[0]);
            arrayList.add(gVar);
            C0063u uVar = new C0063u(oVar, 2);
            oVar.f4569l = uVar;
            oVar.f4565g = true;
            if (!oVar.f4559a.bindService(oVar.f4566h, uVar, 1)) {
                jVar.a("Failed to bind to the service.", new Object[0]);
                oVar.f4565g = false;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    RuntimeException runtimeException = new RuntimeException("Failed to bind to the service.");
                    C0933j jVar2 = ((k) it.next()).f4552a;
                    if (jVar2 != null) {
                        jVar2.b(runtimeException);
                    }
                }
                arrayList.clear();
            }
        } else if (oVar.f4565g) {
            jVar.a("Waiting to bind to the service.", new Object[0]);
            arrayList.add(gVar);
        } else {
            gVar.run();
        }
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = f4558n;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.f4561c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f4561c, 10);
                    handlerThread.start();
                    hashMap.put(this.f4561c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.f4561c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(C0933j jVar) {
        synchronized (this.f4564f) {
            this.f4563e.remove(jVar);
        }
        a().post(new m(this, 0));
    }

    public final void d() {
        HashSet hashSet = this.f4563e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((C0933j) it.next()).b(new RemoteException(String.valueOf(this.f4561c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
