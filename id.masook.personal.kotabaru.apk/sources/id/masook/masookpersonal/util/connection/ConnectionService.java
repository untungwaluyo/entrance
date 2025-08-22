package id.masook.masookpersonal.util.connection;

import M6.h;
import android.app.Service;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.IBinder;
import java.util.Timer;
import kotlin.jvm.internal.k;

public final class ConnectionService extends Service {

    /* renamed from: a  reason: collision with root package name */
    public Timer f17952a;

    /* renamed from: b  reason: collision with root package name */
    public final h f17953b = new h(this, 5);

    public static final boolean a(ConnectionService connectionService) {
        try {
            Object systemService = connectionService.getSystemService("connectivity");
            k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            if (Build.VERSION.SDK_INT >= 23) {
                Network b9 = connectivityManager.getActiveNetwork();
                if (b9 == null) {
                    return false;
                }
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(b9);
                if (networkCapabilities == null) {
                    return false;
                }
                if (!networkCapabilities.hasTransport(1)) {
                    if (!networkCapabilities.hasTransport(0)) {
                        if (!networkCapabilities.hasTransport(3)) {
                            return false;
                        }
                    }
                }
            } else {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    return false;
                }
                int type = activeNetworkInfo.getType();
                if (!(type == 0 || type == 1 || type == 9)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e9) {
            e9.printStackTrace();
            return false;
        }
    }

    public final IBinder onBind(Intent intent) {
        return null;
    }

    public final void onCreate() {
        super.onCreate();
        try {
            Timer timer = new Timer();
            this.f17952a = timer;
            timer.scheduleAtFixedRate(this.f17953b, 0, 3000);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onDestroy() {
        try {
            Timer timer = this.f17952a;
            k.c(timer);
            timer.cancel();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        super.onDestroy();
    }

    public final boolean onUnbind(Intent intent) {
        return false;
    }
}
