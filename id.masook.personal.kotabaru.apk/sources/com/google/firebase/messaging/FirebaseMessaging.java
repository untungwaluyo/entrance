package com.google.firebase.messaging;

import B4.b;
import C4.e;
import E1.c;
import E2.d;
import E2.i;
import E2.q;
import I2.C0075g;
import I4.C;
import I4.C0093g;
import I4.D;
import I4.k;
import I4.l;
import I4.m;
import I4.n;
import I4.o;
import I4.p;
import I4.x;
import I4.z;
import L8.h;
import N2.a;
import V.C0194d;
import V3.g;
import a.C0252a;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.datastore.preferences.protobuf.i0;
import f3.C0939p;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import y4.C1884c;

public class FirebaseMessaging {
    public static final long j = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: k  reason: collision with root package name */
    public static h f14325k;

    /* renamed from: l  reason: collision with root package name */
    public static b f14326l = new m(0);

    /* renamed from: m  reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f14327m;

    /* renamed from: a  reason: collision with root package name */
    public final g f14328a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f14329b;

    /* renamed from: c  reason: collision with root package name */
    public final C0075g f14330c;

    /* renamed from: d  reason: collision with root package name */
    public final k f14331d;

    /* renamed from: e  reason: collision with root package name */
    public final c f14332e;

    /* renamed from: f  reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f14333f;

    /* renamed from: g  reason: collision with root package name */
    public final ThreadPoolExecutor f14334g;

    /* renamed from: h  reason: collision with root package name */
    public final C0194d f14335h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f14336i = false;

    public FirebaseMessaging(g gVar, b bVar, b bVar2, e eVar, b bVar3, C1884c cVar) {
        g gVar2 = gVar;
        gVar.a();
        Context context = gVar2.f5977a;
        C0194d dVar = new C0194d(context);
        C0075g gVar3 = new C0075g(gVar, dVar, bVar, bVar2, eVar);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new a("Firebase-Messaging-Task"));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new a("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a("Firebase-Messaging-File-Io"));
        f14326l = bVar3;
        this.f14328a = gVar2;
        this.f14332e = new c(this, cVar);
        gVar.a();
        Context context2 = gVar2.f5977a;
        this.f14329b = context2;
        l lVar = new l();
        this.f14335h = dVar;
        this.f14330c = gVar3;
        this.f14331d = new k(newSingleThreadExecutor);
        this.f14333f = scheduledThreadPoolExecutor;
        this.f14334g = threadPoolExecutor;
        gVar.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(lVar);
        } else {
            Objects.toString(context);
        }
        scheduledThreadPoolExecutor.execute(new n(this, 0));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new a("Firebase-Messaging-Topics-Io"));
        int i6 = D.j;
        C0252a.g(scheduledThreadPoolExecutor2, new C(context2, scheduledThreadPoolExecutor2, this, dVar, gVar3)).d(scheduledThreadPoolExecutor, new o(this, 0));
        scheduledThreadPoolExecutor.execute(new n(this, 1));
    }

    public static void b(Runnable runnable, long j5) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f14327m == null) {
                    f14327m = new ScheduledThreadPoolExecutor(1, new a("TAG"));
                }
                f14327m.schedule(runnable, j5, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized h c(Context context) {
        h hVar;
        synchronized (FirebaseMessaging.class) {
            try {
                if (f14325k == null) {
                    f14325k = new h(context);
                }
                hVar = f14325k;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return hVar;
    }

    public static synchronized FirebaseMessaging getInstance(g gVar) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) gVar.b(FirebaseMessaging.class);
            I2.D.h(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        C0939p pVar;
        x d9 = d();
        if (!i(d9)) {
            return d9.f2689a;
        }
        String d10 = C0194d.d(this.f14328a);
        k kVar = this.f14331d;
        synchronized (kVar) {
            pVar = (C0939p) ((u.e) kVar.f2655b).get(d10);
            if (pVar != null) {
                Log.isLoggable("FirebaseMessaging", 3);
            } else {
                Log.isLoggable("FirebaseMessaging", 3);
                C0075g gVar = this.f14330c;
                pVar = gVar.i(gVar.t(C0194d.d((g) gVar.f2499a), "*", new Bundle())).k(this.f14334g, new p(this, d10, d9, 0)).f((ExecutorService) kVar.f2654a, new C0093g((Object) kVar, (Object) d10, 1));
                ((u.e) kVar.f2655b).put(d10, pVar);
            }
        }
        try {
            return (String) C0252a.e(pVar);
        } catch (InterruptedException | ExecutionException e9) {
            throw new IOException(e9);
        }
    }

    public final x d() {
        String str;
        x a3;
        h c9 = c(this.f14329b);
        g gVar = this.f14328a;
        gVar.a();
        if ("[DEFAULT]".equals(gVar.f5978b)) {
            str = "";
        } else {
            str = gVar.d();
        }
        String d9 = C0194d.d(this.f14328a);
        synchronized (c9) {
            a3 = x.a(((SharedPreferences) c9.f3856b).getString(str + "|T|" + d9 + "|*", (String) null));
        }
        return a3;
    }

    public final void e() {
        C0939p pVar;
        int i6;
        E2.b bVar = (E2.b) this.f14330c.f2501c;
        if (bVar.f942c.b() >= 241100000) {
            q d9 = q.d(bVar.f941b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (d9) {
                i6 = d9.f985a;
                d9.f985a = i6 + 1;
            }
            pVar = d9.e(new E2.o(i6, 5, bundle, 1)).e(i.f957c, d.f949c);
        } else {
            pVar = C0252a.p(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        pVar.d(this.f14333f, new o(this, 1));
    }

    public final synchronized void f(boolean z9) {
        this.f14336i = z9;
    }

    public final boolean g() {
        boolean z9;
        boolean z10;
        Context context = this.f14329b;
        i0.o(context);
        if (Build.VERSION.SDK_INT >= 29) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9) {
            Log.isLoggable("FirebaseMessaging", 3);
            return false;
        }
        if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            context.getPackageName();
            return false;
        } else if (!"com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
            return false;
        } else {
            Log.isLoggable("FirebaseMessaging", 3);
            if (this.f14328a.b(X3.a.class) != null) {
                return true;
            }
            if (!B8.g.e() || f14326l == null) {
                return false;
            }
            return true;
        }
    }

    public final synchronized void h(long j5) {
        b(new z(this, Math.min(Math.max(30, 2 * j5), j)), j5);
        this.f14336i = true;
    }

    public final boolean i(x xVar) {
        if (xVar != null) {
            String a3 = this.f14335h.a();
            if (System.currentTimeMillis() > xVar.f2691c + x.f2687d || !a3.equals(xVar.f2690b)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
