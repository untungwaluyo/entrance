package W1;

import F2.h;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.util.Log;
import java.util.concurrent.Executor;

public final class t implements o {

    /* renamed from: g  reason: collision with root package name */
    public static final Executor f6182g = AsyncTask.SERIAL_EXECUTOR;

    /* renamed from: a  reason: collision with root package name */
    public final Context f6183a;

    /* renamed from: b  reason: collision with root package name */
    public final n f6184b;

    /* renamed from: c  reason: collision with root package name */
    public final h f6185c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f6186d;

    /* renamed from: e  reason: collision with root package name */
    public volatile boolean f6187e;

    /* renamed from: f  reason: collision with root package name */
    public final r f6188f = new r(this, 0);

    public t(Context context, h hVar, n nVar) {
        this.f6183a = context.getApplicationContext();
        this.f6185c = hVar;
        this.f6184b = nVar;
    }

    public final void a() {
        f6182g.execute(new s(this, 1));
    }

    public final boolean b() {
        f6182g.execute(new s(this, 0));
        return true;
    }

    public final boolean c() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f6185c.get()).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (RuntimeException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
            return true;
        }
    }
}
