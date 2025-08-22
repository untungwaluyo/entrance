package k1;

import I4.w;
import M.a;
import O3.b;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import c1.G;
import c1.o;
import d1.C0834a;
import d1.i;
import d1.r;
import f8.X;
import h1.C1027b;
import h1.C1028c;
import h1.C1034i;
import h1.n;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import l1.j;
import l1.q;
import l3.f;

/* renamed from: k1.a  reason: case insensitive filesystem */
public final class C1320a implements C1034i, C0834a {
    public static final /* synthetic */ int j = 0;

    /* renamed from: a  reason: collision with root package name */
    public final r f19866a;

    /* renamed from: b  reason: collision with root package name */
    public final w f19867b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f19868c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public j f19869d;

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashMap f19870e;

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f19871f;

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f19872g;

    /* renamed from: h  reason: collision with root package name */
    public final n f19873h;

    /* renamed from: i  reason: collision with root package name */
    public SystemForegroundService f19874i;

    static {
        G.c("SystemFgDispatcher");
    }

    public C1320a(Context context) {
        r F4 = r.F(context);
        this.f19866a = F4;
        this.f19867b = F4.f15636f;
        this.f19869d = null;
        this.f19870e = new LinkedHashMap();
        this.f19872g = new HashMap();
        this.f19871f = new HashMap();
        this.f19873h = new n(F4.f15641l);
        F4.f15638h.a(this);
    }

    public static Intent b(Context context, j jVar, o oVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", jVar.f20361a);
        intent.putExtra("KEY_GENERATION", jVar.f20362b);
        intent.putExtra("KEY_NOTIFICATION_ID", oVar.f9041a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", oVar.f9042b);
        intent.putExtra("KEY_NOTIFICATION", oVar.f9043c);
        return intent;
    }

    public final void a(j jVar, boolean z9) {
        X x;
        Map.Entry entry;
        synchronized (this.f19868c) {
            try {
                if (((q) this.f19871f.remove(jVar)) != null) {
                    x = (X) this.f19872g.remove(jVar);
                } else {
                    x = null;
                }
                if (x != null) {
                    x.a((CancellationException) null);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        o oVar = (o) this.f19870e.remove(jVar);
        if (jVar.equals(this.f19869d)) {
            if (this.f19870e.size() > 0) {
                Iterator it = this.f19870e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                }
                this.f19869d = (j) entry.getKey();
                if (this.f19874i != null) {
                    o oVar2 = (o) entry.getValue();
                    SystemForegroundService systemForegroundService = this.f19874i;
                    int i6 = oVar2.f9041a;
                    int i9 = oVar2.f9042b;
                    Notification notification = oVar2.f9043c;
                    systemForegroundService.getClass();
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 31) {
                        a.e(systemForegroundService, i6, notification, i9);
                    } else if (i10 >= 29) {
                        a.d(systemForegroundService, i6, notification, i9);
                    } else {
                        systemForegroundService.startForeground(i6, notification);
                    }
                    this.f19874i.f7975d.cancel(oVar2.f9041a);
                }
            } else {
                this.f19869d = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.f19874i;
        if (oVar != null && systemForegroundService2 != null) {
            G b9 = G.b();
            jVar.toString();
            b9.getClass();
            systemForegroundService2.f7975d.cancel(oVar.f9041a);
        }
    }

    public final void c(Intent intent) {
        if (this.f19874i != null) {
            int i6 = 0;
            int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
            int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
            j jVar = new j(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
            Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
            G.b().getClass();
            if (notification != null) {
                o oVar = new o(intExtra, notification, intExtra2);
                LinkedHashMap linkedHashMap = this.f19870e;
                linkedHashMap.put(jVar, oVar);
                o oVar2 = (o) linkedHashMap.get(this.f19869d);
                if (oVar2 == null) {
                    this.f19869d = jVar;
                } else {
                    this.f19874i.f7975d.notify(intExtra, notification);
                    if (Build.VERSION.SDK_INT >= 29) {
                        for (Map.Entry value : linkedHashMap.entrySet()) {
                            i6 |= ((o) value.getValue()).f9042b;
                        }
                        oVar = new o(oVar2.f9041a, oVar2.f9043c, i6);
                    } else {
                        oVar = oVar2;
                    }
                }
                SystemForegroundService systemForegroundService = this.f19874i;
                Notification notification2 = oVar.f9043c;
                systemForegroundService.getClass();
                int i9 = Build.VERSION.SDK_INT;
                int i10 = oVar.f9041a;
                int i11 = oVar.f9042b;
                if (i9 >= 31) {
                    a.e(systemForegroundService, i10, notification2, i11);
                } else if (i9 >= 29) {
                    a.d(systemForegroundService, i10, notification2, i11);
                } else {
                    systemForegroundService.startForeground(i10, notification2);
                }
            } else {
                throw new IllegalArgumentException("Notification passed in the intent was null.");
            }
        } else {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
    }

    public final void d(q qVar, C1028c cVar) {
        if (cVar instanceof C1027b) {
            G.b().getClass();
            j l5 = b.l(qVar);
            int i6 = ((C1027b) cVar).f16872a;
            r rVar = this.f19866a;
            rVar.getClass();
            rVar.f15636f.i(new f(rVar.f15638h, new i(l5), true, i6));
        }
    }

    public final void e() {
        this.f19874i = null;
        synchronized (this.f19868c) {
            try {
                for (X a3 : this.f19872g.values()) {
                    a3.a((CancellationException) null);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f19866a.f15638h.g(this);
    }

    public final void f(int i6) {
        G.b().getClass();
        for (Map.Entry entry : this.f19870e.entrySet()) {
            if (((o) entry.getValue()).f9042b == i6) {
                r rVar = this.f19866a;
                rVar.getClass();
                rVar.f15636f.i(new f(rVar.f15638h, new i((j) entry.getKey()), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.f19874i;
        if (systemForegroundService != null) {
            systemForegroundService.f7973b = true;
            G.b().getClass();
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
        }
    }
}
