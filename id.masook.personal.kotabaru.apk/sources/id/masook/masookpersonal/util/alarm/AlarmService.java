package id.masook.masookpersonal.util.alarm;

import H7.g;
import V3.b;
import android.app.AlarmManager;
import android.app.IntentService;
import android.app.PendingIntent;
import android.content.Intent;
import kotlin.jvm.internal.k;

public final class AlarmService extends IntentService {
    public AlarmService() {
        super("MasookAlarmService");
    }

    public final void onHandleIntent(Intent intent) {
        String str;
        String str2;
        Integer num;
        Long l5;
        PendingIntent pendingIntent;
        Object systemService = getSystemService("alarm");
        k.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        if (intent != null) {
            str = intent.getStringExtra("alarmTitle");
        } else {
            str = null;
        }
        g gVar = new g("alarmTitle", str);
        if (intent != null) {
            str2 = intent.getStringExtra("alarmBody");
        } else {
            str2 = null;
        }
        g gVar2 = new g("alarmBody", str2);
        if (intent != null) {
            num = Integer.valueOf(intent.getIntExtra("triggerRequestCode", 0));
        } else {
            num = null;
        }
        g gVar3 = new g("triggerRequestCode", num);
        if (intent != null) {
            l5 = Long.valueOf(intent.getLongExtra("triggerTime", 0));
        } else {
            l5 = null;
        }
        Intent f9 = b.f(this, AlarmBroadcastReceiver.class, new g[]{gVar, gVar2, gVar3, new g("triggerTime", l5)});
        if (intent != null) {
            pendingIntent = PendingIntent.getBroadcast(this, intent.getIntExtra("triggerRequestCode", 0), f9, 33554432);
        } else {
            pendingIntent = null;
        }
        if (intent != null && pendingIntent != null) {
            alarmManager.setInexactRepeating(0, intent.getLongExtra("triggerTime", 0), 86400000, pendingIntent);
        }
    }
}
