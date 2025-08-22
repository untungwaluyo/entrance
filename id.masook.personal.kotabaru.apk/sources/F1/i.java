package f1;

import O3.b;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import c1.G;
import d1.C0838e;
import l1.j;
import l1.q;

public final class i implements C0838e {

    /* renamed from: a  reason: collision with root package name */
    public final Context f16148a;

    static {
        G.c("SystemAlarmScheduler");
    }

    public i(Context context) {
        this.f16148a = context.getApplicationContext();
    }

    public final void b(String str) {
        int i6 = C0920b.f16110f;
        Context context = this.f16148a;
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        context.startService(intent);
    }

    public final void c(q... qVarArr) {
        for (q qVar : qVarArr) {
            G b9 = G.b();
            String str = qVar.f20384a;
            b9.getClass();
            j l5 = b.l(qVar);
            int i6 = C0920b.f16110f;
            Context context = this.f16148a;
            Intent intent = new Intent(context, SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            C0920b.e(intent, l5);
            context.startService(intent);
        }
    }

    public final boolean e() {
        return true;
    }
}
