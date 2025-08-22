package androidx.work.impl.background.systemalarm;

import E2.j;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import c1.G;
import d1.r;

public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f7963a = 0;

    static {
        G.c("ConstrntProxyUpdtRecvr");
    }

    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(str)) {
            G.b().getClass();
            return;
        }
        BroadcastReceiver.PendingResult goAsync = goAsync();
        r F4 = r.F(context);
        F4.f15636f.i(new j(goAsync, context, intent));
    }
}
