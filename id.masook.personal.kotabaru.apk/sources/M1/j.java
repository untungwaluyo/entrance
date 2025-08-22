package m1;

import android.content.Context;
import android.os.PowerManager;
import c1.G;
import kotlin.jvm.internal.k;

public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f20523a = 0;

    static {
        k.e(G.c("WakeLocks"), "tagWithPrefix(\"WakeLocks\")");
    }

    public static final PowerManager.WakeLock a(Context context, String str) {
        k.f(context, "context");
        k.f(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        k.d(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String concat = "WorkManager: ".concat(str);
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, concat);
        synchronized (k.f20524a) {
            String str2 = (String) k.f20525b.put(newWakeLock, concat);
        }
        k.e(newWakeLock, "wakeLock");
        return newWakeLock;
    }
}
