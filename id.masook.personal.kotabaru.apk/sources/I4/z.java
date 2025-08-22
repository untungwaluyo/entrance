package I4;

import N2.a;
import android.content.BroadcastReceiver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final long f2694a;

    /* renamed from: b  reason: collision with root package name */
    public final PowerManager.WakeLock f2695b;

    /* renamed from: c  reason: collision with root package name */
    public final FirebaseMessaging f2696c;

    /* renamed from: d  reason: collision with root package name */
    public final ThreadPoolExecutor f2697d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a("firebase-iid-executor"));

    public z(FirebaseMessaging firebaseMessaging, long j) {
        this.f2696c = firebaseMessaging;
        this.f2694a = j;
        PowerManager.WakeLock newWakeLock = ((PowerManager) firebaseMessaging.f14329b.getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f2695b = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f2696c.f14329b.getSystemService("connectivity");
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            networkInfo = null;
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        try {
            if (this.f2696c.a() == null) {
                return false;
            }
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        } catch (IOException e9) {
            String message = e9.getMessage();
            if ("SERVICE_NOT_AVAILABLE".equals(message) || "INTERNAL_SERVER_ERROR".equals(message) || "InternalServerError".equals(message)) {
                e9.getMessage();
                return false;
            } else if (e9.getMessage() == null) {
                return false;
            } else {
                throw e9;
            }
        } catch (SecurityException unused) {
            return false;
        }
    }

    /* JADX WARNING: type inference failed for: r3v11, types: [I4.y, android.content.BroadcastReceiver] */
    public final void run() {
        w k2 = w.k();
        FirebaseMessaging firebaseMessaging = this.f2696c;
        boolean n5 = k2.n(firebaseMessaging.f14329b);
        PowerManager.WakeLock wakeLock = this.f2695b;
        if (n5) {
            wakeLock.acquire();
        }
        try {
            synchronized (firebaseMessaging) {
                firebaseMessaging.f14336i = true;
            }
            if (!firebaseMessaging.f14335h.e()) {
                firebaseMessaging.f(false);
                if (w.k().n(firebaseMessaging.f14329b)) {
                    wakeLock.release();
                }
            } else if (!w.k().m(firebaseMessaging.f14329b) || a()) {
                if (b()) {
                    firebaseMessaging.f(false);
                } else {
                    firebaseMessaging.h(this.f2694a);
                }
                if (!w.k().n(firebaseMessaging.f14329b)) {
                    return;
                }
                wakeLock.release();
            } else {
                ? broadcastReceiver = new BroadcastReceiver();
                broadcastReceiver.f2692a = this;
                broadcastReceiver.a();
                if (w.k().n(firebaseMessaging.f14329b)) {
                    wakeLock.release();
                }
            }
        } catch (IOException e9) {
            e9.getMessage();
            firebaseMessaging.f(false);
            if (!w.k().n(firebaseMessaging.f14329b)) {
            }
        } catch (Throwable th) {
            if (w.k().n(firebaseMessaging.f14329b)) {
                wakeLock.release();
            }
            throw th;
        }
    }
}
