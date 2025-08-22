package m1;

import K.e;
import O3.b;
import V7.a;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.foreground.SystemForegroundService;
import c1.G;
import c1.o;
import d1.C0836c;
import d1.E;
import g6.C0994j;
import java.util.UUID;
import k1.C1320a;
import l1.j;
import l1.q;

public final /* synthetic */ class n implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f20532a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UUID f20533b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ o f20534c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f20535d;

    public /* synthetic */ n(o oVar, UUID uuid, o oVar2, Context context) {
        this.f20532a = oVar;
        this.f20533b = uuid;
        this.f20534c = oVar2;
        this.f20535d = context;
    }

    public final Object invoke() {
        o oVar = this.f20532a;
        UUID uuid = this.f20533b;
        o oVar2 = this.f20534c;
        Context context = this.f20535d;
        String uuid2 = uuid.toString();
        q workSpec = ((C0994j) oVar.f20538c).getWorkSpec(uuid2);
        if (workSpec == null || workSpec.f20385b.a()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        C0836c cVar = oVar.f20537b;
        synchronized (cVar.f15597k) {
            try {
                G.b().getClass();
                E e9 = (E) cVar.f15594g.remove(uuid2);
                if (e9 != null) {
                    if (cVar.f15588a == null) {
                        PowerManager.WakeLock a3 = j.a(cVar.f15589b, "ProcessorForegroundLck");
                        cVar.f15588a = a3;
                        a3.acquire();
                    }
                    cVar.f15593f.put(uuid2, e9);
                    e.p(cVar.f15589b, C1320a.b(cVar.f15589b, b.l(e9.f15565a), oVar2));
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        j l5 = b.l(workSpec);
        int i6 = C1320a.j;
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", oVar2.f9041a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", oVar2.f9042b);
        intent.putExtra("KEY_NOTIFICATION", oVar2.f9043c);
        intent.putExtra("KEY_WORKSPEC_ID", l5.f20361a);
        intent.putExtra("KEY_GENERATION", l5.f20362b);
        context.startService(intent);
        return null;
    }
}
