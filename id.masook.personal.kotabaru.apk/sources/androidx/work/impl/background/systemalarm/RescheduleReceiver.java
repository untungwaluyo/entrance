package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import c1.G;
import d1.r;
import f1.C0920b;
import java.util.Objects;

public class RescheduleReceiver extends BroadcastReceiver {
    static {
        G.c("RescheduleReceiver");
    }

    public final void onReceive(Context context, Intent intent) {
        G b9 = G.b();
        Objects.toString(intent);
        b9.getClass();
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                r F4 = r.F(context);
                BroadcastReceiver.PendingResult goAsync = goAsync();
                synchronized (r.f15632o) {
                    BroadcastReceiver.PendingResult pendingResult = F4.f15640k;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    F4.f15640k = goAsync;
                    if (F4.j) {
                        goAsync.finish();
                        F4.f15640k = null;
                    }
                }
            } catch (IllegalStateException unused) {
                G.b().getClass();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            int i6 = C0920b.f16110f;
            Intent intent2 = new Intent(context, SystemAlarmService.class);
            intent2.setAction("ACTION_RESCHEDULE");
            context.startService(intent2);
        }
    }
}
