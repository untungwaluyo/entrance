package androidx.work.impl.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import c1.G;
import m1.C1404c;

public class ForceStopRunnable$BroadcastReceiver extends BroadcastReceiver {
    static {
        G.c("ForceStopRunnable$Rcvr");
    }

    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
            G.b().getClass();
            C1404c.b(context);
        }
    }
}
