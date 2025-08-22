package f1;

import A6.f;
import I4.w;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import c1.G;
import g6.C1006w;
import h4.o;
import kotlin.jvm.internal.k;
import l1.C1394g;
import l1.j;

/* renamed from: f1.a  reason: case insensitive filesystem */
public abstract class C0919a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f16109a = 0;

    static {
        G.c("Alarms");
    }

    public static void a(Context context, j jVar, int i6) {
        int i9;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i10 = C0920b.f16110f;
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        C0920b.e(intent, jVar);
        if (Build.VERSION.SDK_INT >= 23) {
            i9 = 603979776;
        } else {
            i9 = 536870912;
        }
        PendingIntent service = PendingIntent.getService(context, i6, intent, i9);
        if (service != null && alarmManager != null) {
            G b9 = G.b();
            jVar.toString();
            b9.getClass();
            alarmManager.cancel(service);
        }
    }

    public static void b(Context context, WorkDatabase workDatabase, j jVar, long j) {
        w wVar = (w) workDatabase.x();
        C1394g l5 = wVar.l(jVar);
        if (l5 != null) {
            int i6 = l5.f20359c;
            a(context, jVar, i6);
            c(context, jVar, i6, j);
            return;
        }
        Object s3 = workDatabase.s(new f(new o(new C1006w(workDatabase), 2), 7));
        k.e(s3, "workDatabase.runInTransa…NAGER_ID_KEY) }\n        )");
        int intValue = ((Number) s3).intValue();
        wVar.insertSystemIdInfo(new C1394g(jVar.f20361a, jVar.f20362b, intValue));
        c(context, jVar, intValue, j);
    }

    public static void c(Context context, j jVar, int i6, long j) {
        int i9;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 23) {
            i9 = 201326592;
        } else {
            i9 = 134217728;
        }
        int i10 = C0920b.f16110f;
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        C0920b.e(intent, jVar);
        PendingIntent service = PendingIntent.getService(context, i6, intent, i9);
        if (alarmManager != null) {
            alarmManager.setExact(0, j, service);
        }
    }
}
