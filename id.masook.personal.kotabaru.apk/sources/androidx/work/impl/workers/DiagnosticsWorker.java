package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import c1.G;
import c1.u;
import com.facebook.stetho.server.http.HttpStatus;
import d1.r;
import g6.C0994j;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import l1.C1395h;
import l1.l;
import l1.v;

public final class DiagnosticsWorker extends Worker {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        k.f(context, "context");
        k.f(workerParameters, "parameters");
    }

    public final u c() {
        r F4 = r.F(this.f9053a);
        WorkDatabase workDatabase = F4.f15635e;
        k.e(workDatabase, "workManager.workDatabase");
        l1.r A9 = workDatabase.A();
        l y8 = workDatabase.y();
        v B9 = workDatabase.B();
        C1395h x = workDatabase.x();
        F4.f15634d.f9006d.getClass();
        C0994j jVar = (C0994j) A9;
        List recentlyCompletedWork = jVar.getRecentlyCompletedWork(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1));
        List runningWork = jVar.getRunningWork();
        List allEligibleWorkSpecsForScheduling = jVar.getAllEligibleWorkSpecsForScheduling(HttpStatus.HTTP_OK);
        ArrayList arrayList = (ArrayList) recentlyCompletedWork;
        if (!arrayList.isEmpty()) {
            G b9 = G.b();
            int i6 = o1.l.f21167a;
            b9.getClass();
            G b10 = G.b();
            o1.l.a(y8, B9, x, arrayList);
            b10.getClass();
        }
        ArrayList arrayList2 = (ArrayList) runningWork;
        if (!arrayList2.isEmpty()) {
            G b11 = G.b();
            int i9 = o1.l.f21167a;
            b11.getClass();
            G b12 = G.b();
            o1.l.a(y8, B9, x, arrayList2);
            b12.getClass();
        }
        ArrayList arrayList3 = (ArrayList) allEligibleWorkSpecsForScheduling;
        if (!arrayList3.isEmpty()) {
            G b13 = G.b();
            int i10 = o1.l.f21167a;
            b13.getClass();
            G b14 = G.b();
            o1.l.a(y8, B9, x, arrayList3);
            b14.getClass();
        }
        return new u();
    }
}
