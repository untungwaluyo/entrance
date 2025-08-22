package V3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import u.C1749d;

public final class f extends BroadcastReceiver {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReference f5973b = new AtomicReference();

    /* renamed from: a  reason: collision with root package name */
    public final Context f5974a;

    public f(Context context) {
        this.f5974a = context;
    }

    public final void onReceive(Context context, Intent intent) {
        synchronized (g.f5975k) {
            try {
                Iterator it = ((C1749d) g.f5976l.values()).iterator();
                while (it.hasNext()) {
                    ((g) it.next()).e();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f5974a.unregisterReceiver(this);
    }
}
