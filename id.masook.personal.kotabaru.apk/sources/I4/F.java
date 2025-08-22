package I4;

import V.C0194d;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

public final class F implements Runnable {

    /* renamed from: f  reason: collision with root package name */
    public static final Object f2597f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public static Boolean f2598g;

    /* renamed from: h  reason: collision with root package name */
    public static Boolean f2599h;

    /* renamed from: a  reason: collision with root package name */
    public final Context f2600a;

    /* renamed from: b  reason: collision with root package name */
    public final C0194d f2601b;

    /* renamed from: c  reason: collision with root package name */
    public final PowerManager.WakeLock f2602c;

    /* renamed from: d  reason: collision with root package name */
    public final D f2603d;

    /* renamed from: e  reason: collision with root package name */
    public final long f2604e;

    public F(D d9, Context context, C0194d dVar, long j) {
        this.f2603d = d9;
        this.f2600a = context;
        this.f2604e = j;
        this.f2601b = dVar;
        this.f2602c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean z9;
        synchronized (f2597f) {
            try {
                Boolean bool = f2599h;
                if (bool != null) {
                    z9 = bool.booleanValue();
                } else if (bool != null) {
                    z9 = bool.booleanValue();
                } else {
                    if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        Log.isLoggable("FirebaseMessaging", 3);
                    }
                }
                f2599h = Boolean.valueOf(z9);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    public static boolean b(Context context) {
        boolean z9;
        synchronized (f2597f) {
            try {
                Boolean bool = f2598g;
                if (bool != null) {
                    z9 = bool.booleanValue();
                } else if (bool != null) {
                    z9 = bool.booleanValue();
                } else {
                    if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (!z9) {
                        Log.isLoggable("FirebaseMessaging", 3);
                    }
                }
                f2598g = Boolean.valueOf(z9);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    public final synchronized boolean c() {
        NetworkInfo networkInfo;
        boolean z9;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f2600a.getSystemService("connectivity");
            if (connectivityManager != null) {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } else {
                networkInfo = null;
            }
            if (networkInfo == null || !networkInfo.isConnected()) {
                z9 = false;
            } else {
                z9 = true;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return z9;
    }

    /* JADX WARNING: type inference failed for: r2v8, types: [I4.E, android.content.BroadcastReceiver] */
    public final void run() {
        D d9 = this.f2603d;
        Context context = this.f2600a;
        boolean b9 = b(context);
        PowerManager.WakeLock wakeLock = this.f2602c;
        if (b9) {
            wakeLock.acquire(C0092f.f2638a);
        }
        try {
            d9.f(true);
            if (!this.f2601b.e()) {
                d9.f(false);
                if (b(context)) {
                    try {
                        wakeLock.release();
                    } catch (RuntimeException unused) {
                    }
                }
            } else if (!a(context) || c()) {
                if (d9.g()) {
                    d9.f(false);
                } else {
                    d9.h(this.f2604e);
                }
                if (!b(context)) {
                    return;
                }
                try {
                    wakeLock.release();
                } catch (RuntimeException unused2) {
                }
            } else {
                ? broadcastReceiver = new BroadcastReceiver();
                broadcastReceiver.f2596a = this;
                if (!Log.isLoggable("FirebaseMessaging", 3) && Build.VERSION.SDK_INT == 23) {
                    Log.isLoggable("FirebaseMessaging", 3);
                }
                context.registerReceiver(broadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                if (b(context)) {
                    try {
                        wakeLock.release();
                    } catch (RuntimeException unused3) {
                    }
                }
            }
        } catch (IOException e9) {
            e9.getMessage();
            d9.f(false);
            if (!b(context)) {
            }
        } catch (Throwable th) {
            if (b(context)) {
                try {
                    wakeLock.release();
                } catch (RuntimeException unused4) {
                }
            }
            throw th;
        }
    }
}
