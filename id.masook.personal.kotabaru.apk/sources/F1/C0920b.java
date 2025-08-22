package f1;

import H2.m;
import I.C0032a;
import I4.w;
import O3.b;
import V2.n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import c1.C0436e;
import c1.G;
import c1.x;
import d1.C0834a;
import d1.i;
import g6.C0994j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.k;
import l1.C1394g;
import l1.j;
import l1.q;

/* renamed from: f1.b  reason: case insensitive filesystem */
public final class C0920b implements C0834a {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f16110f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f16111a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f16112b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final Object f16113c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final G f16114d;

    /* renamed from: e  reason: collision with root package name */
    public final n f16115e;

    static {
        G.c("CommandHandler");
    }

    public C0920b(Context context, G g5, n nVar) {
        this.f16111a = context;
        this.f16114d = g5;
        this.f16115e = nVar;
    }

    public static j d(Intent intent) {
        return new j(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void e(Intent intent, j jVar) {
        intent.putExtra("KEY_WORKSPEC_ID", jVar.f20361a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", jVar.f20362b);
    }

    public final void a(j jVar, boolean z9) {
        synchronized (this.f16113c) {
            try {
                f fVar = (f) this.f16112b.remove(jVar);
                this.f16115e.w(jVar);
                if (fVar != null) {
                    fVar.f(z9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean z9;
        synchronized (this.f16113c) {
            z9 = !this.f16112b.isEmpty();
        }
        return z9;
    }

    public final void c(Intent intent, int i6, h hVar) {
        List<i> list;
        boolean z9;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            G b9 = G.b();
            Objects.toString(intent);
            b9.getClass();
            C0922d dVar = new C0922d(this.f16111a, this.f16114d, i6, hVar);
            List scheduledWork = ((C0994j) hVar.f16143e.f15635e.A()).getScheduledWork();
            int i9 = C0921c.f16116a;
            ArrayList arrayList = (ArrayList) scheduledWork;
            Iterator it = arrayList.iterator();
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            while (it.hasNext()) {
                C0436e eVar = ((q) it.next()).j;
                z10 |= eVar.f9022e;
                z11 |= eVar.f9020c;
                z12 |= eVar.f9023f;
                if (eVar.f9018a != x.f9057a) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z13 |= z9;
                if (z10 && z11 && z12 && z13) {
                    break;
                }
            }
            int i10 = ConstraintProxyUpdateReceiver.f7963a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = dVar.f16117a;
            intent2.setComponent(new ComponentName(context, ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
            context.sendBroadcast(intent2);
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            dVar.f16118b.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                q qVar = (q) it2.next();
                if (currentTimeMillis >= qVar.a() && (!qVar.c() || dVar.f16120d.b(qVar))) {
                    arrayList2.add(qVar);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                q qVar2 = (q) it3.next();
                String str = qVar2.f20384a;
                j l5 = b.l(qVar2);
                Intent intent3 = new Intent(context, SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                e(intent3, l5);
                G.b().getClass();
                ((m) hVar.f16140b.f2686e).execute(new C0032a(dVar.f16119c, 1, hVar, intent3));
            }
        } else if ("ACTION_RESCHEDULE".equals(action)) {
            G b10 = G.b();
            Objects.toString(intent);
            b10.getClass();
            hVar.f16143e.I();
        } else {
            Bundle extras = intent.getExtras();
            String[] strArr = {"KEY_WORKSPEC_ID"};
            if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
                G.b().getClass();
            } else if ("ACTION_SCHEDULE_WORK".equals(action)) {
                j d9 = d(intent);
                G b11 = G.b();
                d9.toString();
                b11.getClass();
                WorkDatabase workDatabase = hVar.f16143e.f15635e;
                workDatabase.c();
                try {
                    q workSpec = ((C0994j) workDatabase.A()).getWorkSpec(d9.f20361a);
                    if (workSpec == null) {
                        G b12 = G.b();
                        d9.toString();
                        b12.getClass();
                    } else if (workSpec.f20385b.a()) {
                        G b13 = G.b();
                        d9.toString();
                        b13.getClass();
                    } else {
                        long a3 = workSpec.a();
                        boolean c9 = workSpec.c();
                        Context context2 = this.f16111a;
                        if (!c9) {
                            G b14 = G.b();
                            d9.toString();
                            b14.getClass();
                            C0919a.b(context2, workDatabase, d9, a3);
                        } else {
                            G b15 = G.b();
                            d9.toString();
                            b15.getClass();
                            C0919a.b(context2, workDatabase, d9, a3);
                            Intent intent4 = new Intent(context2, SystemAlarmService.class);
                            intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                            ((m) hVar.f16140b.f2686e).execute(new C0032a(i6, 1, hVar, intent4));
                        }
                        workDatabase.t();
                    }
                } finally {
                    workDatabase.g();
                }
            } else if ("ACTION_DELAY_MET".equals(action)) {
                synchronized (this.f16113c) {
                    try {
                        j d10 = d(intent);
                        G b16 = G.b();
                        d10.toString();
                        b16.getClass();
                        if (!this.f16112b.containsKey(d10)) {
                            f fVar = new f(this.f16111a, i6, hVar, this.f16115e.B(d10));
                            this.f16112b.put(d10, fVar);
                            fVar.e();
                        } else {
                            G b17 = G.b();
                            d10.toString();
                            b17.getClass();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if ("ACTION_STOP_WORK".equals(action)) {
                Bundle extras2 = intent.getExtras();
                String string = extras2.getString("KEY_WORKSPEC_ID");
                boolean containsKey = extras2.containsKey("KEY_WORKSPEC_GENERATION");
                n nVar = this.f16115e;
                if (containsKey) {
                    int i11 = extras2.getInt("KEY_WORKSPEC_GENERATION");
                    ArrayList arrayList3 = new ArrayList(1);
                    i w7 = nVar.w(new j(string, i11));
                    list = arrayList3;
                    if (w7 != null) {
                        arrayList3.add(w7);
                        list = arrayList3;
                    }
                } else {
                    list = nVar.x(string);
                }
                for (i iVar : list) {
                    G.b().getClass();
                    n nVar2 = hVar.j;
                    nVar2.getClass();
                    k.f(iVar, "workSpecId");
                    nVar2.A(iVar, -512);
                    WorkDatabase workDatabase2 = hVar.f16143e.f15635e;
                    int i12 = C0919a.f16109a;
                    w wVar = (w) workDatabase2.x();
                    j jVar = iVar.f15610a;
                    C1394g l7 = wVar.l(jVar);
                    if (l7 != null) {
                        C0919a.a(this.f16111a, jVar, l7.f20359c);
                        G b18 = G.b();
                        jVar.toString();
                        b18.getClass();
                        wVar.removeSystemIdInfo(jVar.f20361a, jVar.f20362b);
                    }
                    hVar.a(jVar, false);
                }
            } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
                j d11 = d(intent);
                boolean z14 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
                G b19 = G.b();
                intent.toString();
                b19.getClass();
                a(d11, z14);
            } else {
                G b20 = G.b();
                intent.toString();
                b20.getClass();
            }
        }
    }
}
