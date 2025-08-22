package I4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;

public final class y extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public z f2692a;

    /* renamed from: b  reason: collision with root package name */
    public Context f2693b;

    public final void a() {
        if (!Log.isLoggable("FirebaseMessaging", 3) && Build.VERSION.SDK_INT == 23) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        z zVar = this.f2692a;
        if (zVar != null) {
            Context context = zVar.f2696c.f14329b;
            this.f2693b = context;
            context.registerReceiver(this, intentFilter);
        }
    }

    public final void onReceive(Context context, Intent intent) {
        z zVar = this.f2692a;
        if (zVar != null && zVar.a()) {
            if (!Log.isLoggable("FirebaseMessaging", 3) && Build.VERSION.SDK_INT == 23) {
                Log.isLoggable("FirebaseMessaging", 3);
            }
            z zVar2 = this.f2692a;
            zVar2.f2696c.getClass();
            FirebaseMessaging.b(zVar2, 0);
            Context context2 = this.f2693b;
            if (context2 != null) {
                context2.unregisterReceiver(this);
            }
            this.f2692a = null;
        }
    }
}
