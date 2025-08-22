package dagger.android;

import K5.e;
import V3.b;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.j;
import w5.C1830c;

public abstract class DaggerBroadcastReceiver extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        e.e(context, "context");
        Application application = (Application) context.getApplicationContext();
        if (application instanceof C1830c) {
            b.C(this, (C1830c) application);
            return;
        }
        throw new RuntimeException(j.g(application.getClass().getCanonicalName(), " does not implement ", C1830c.class.getCanonicalName()));
    }
}
