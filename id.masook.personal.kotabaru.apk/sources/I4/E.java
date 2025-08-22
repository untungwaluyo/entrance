package I4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.TimeUnit;

public final class E extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public F f2596a;

    public final synchronized void onReceive(Context context, Intent intent) {
        F f9 = this.f2596a;
        if (f9 != null) {
            if (f9.c()) {
                if (!Log.isLoggable("FirebaseMessaging", 3) && Build.VERSION.SDK_INT == 23) {
                    Log.isLoggable("FirebaseMessaging", 3);
                }
                F f10 = this.f2596a;
                f10.f2603d.f2593f.schedule(f10, 0, TimeUnit.SECONDS);
                context.unregisterReceiver(this);
                this.f2596a = null;
            }
        }
    }
}
