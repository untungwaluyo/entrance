package io.sentry.android.core.internal.util;

import W1.q;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.datastore.preferences.protobuf.i0;
import io.sentry.C1245q;
import io.sentry.ILogger;
import io.sentry.K;
import io.sentry.L;
import io.sentry.M;
import io.sentry.S1;
import io.sentry.android.core.C;
import io.sentry.android.core.D;
import io.sentry.util.d;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;

public final class a implements M {

    /* renamed from: a  reason: collision with root package name */
    public final Context f18498a;

    /* renamed from: b  reason: collision with root package name */
    public final ILogger f18499b;

    /* renamed from: c  reason: collision with root package name */
    public final D f18500c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f18501d;

    /* renamed from: e  reason: collision with root package name */
    public final io.sentry.util.a f18502e = new ReentrantLock();

    /* renamed from: f  reason: collision with root package name */
    public volatile q f18503f;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public a(Context context, ILogger iLogger, D d9) {
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f18498a = applicationContext != null ? applicationContext : context;
        this.f18499b = iLogger;
        this.f18500c = d9;
        this.f18501d = new ArrayList();
    }

    public static ConnectivityManager e(Context context, ILogger iLogger) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            iLogger.h(S1.INFO, "ConnectivityManager is null and cannot check network status", new Object[0]);
        }
        return connectivityManager;
    }

    public static boolean f(Context context, ILogger iLogger, D d9, ConnectivityManager.NetworkCallback networkCallback) {
        d9.getClass();
        if (Build.VERSION.SDK_INT < 24) {
            iLogger.h(S1.DEBUG, "NetworkCallbacks need Android N+.", new Object[0]);
            return false;
        }
        ConnectivityManager e9 = e(context, iLogger);
        if (e9 == null) {
            return false;
        }
        if (!i0.m(context)) {
            iLogger.h(S1.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return false;
        }
        try {
            e9.registerDefaultNetworkCallback(networkCallback);
            return true;
        } catch (Throwable th) {
            iLogger.q(S1.WARNING, "registerDefaultNetworkCallback failed", th);
            return false;
        }
    }

    public final K a() {
        Context context = this.f18498a;
        ILogger iLogger = this.f18499b;
        ConnectivityManager e9 = e(context, iLogger);
        if (e9 == null) {
            return K.UNKNOWN;
        }
        if (!i0.m(context)) {
            iLogger.h(S1.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return K.NO_PERMISSION;
        }
        try {
            NetworkInfo activeNetworkInfo = e9.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                iLogger.h(S1.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
                return K.DISCONNECTED;
            } else if (activeNetworkInfo.isConnected()) {
                return K.CONNECTED;
            } else {
                return K.DISCONNECTED;
            }
        } catch (Throwable th) {
            iLogger.q(S1.WARNING, "Could not retrieve Connection Status", th);
            return K.UNKNOWN;
        }
    }

    public final boolean b(L l5) {
        C1245q a3 = this.f18502e.a();
        try {
            this.f18501d.add(l5);
            a3.close();
            if (this.f18503f == null) {
                C1245q a7 = this.f18502e.a();
                try {
                    if (this.f18503f == null) {
                        q qVar = new q(this, 2);
                        if (f(this.f18498a, this.f18499b, this.f18500c, qVar)) {
                            this.f18503f = qVar;
                            a7.close();
                            return true;
                        }
                        a7.close();
                        return false;
                    }
                    a7.close();
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
            return true;
            throw th;
            throw th;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
    }

    public final String c() {
        boolean z9;
        D d9 = this.f18500c;
        Context context = this.f18498a;
        ILogger iLogger = this.f18499b;
        ConnectivityManager e9 = e(context, iLogger);
        if (e9 == null) {
            return null;
        }
        boolean z10 = false;
        if (!i0.m(context)) {
            iLogger.h(S1.INFO, "No permission (ACCESS_NETWORK_STATE) to check network status.", new Object[0]);
            return null;
        }
        try {
            d9.getClass();
            boolean z11 = true;
            if (Build.VERSION.SDK_INT >= 23) {
                Network b9 = e9.getActiveNetwork();
                if (b9 == null) {
                    iLogger.h(S1.INFO, "Network is null and cannot check network status", new Object[0]);
                    return null;
                }
                NetworkCapabilities networkCapabilities = e9.getNetworkCapabilities(b9);
                if (networkCapabilities == null) {
                    iLogger.h(S1.INFO, "NetworkCapabilities is null and cannot check network type", new Object[0]);
                    return null;
                }
                boolean hasTransport = networkCapabilities.hasTransport(3);
                z9 = networkCapabilities.hasTransport(1);
                z11 = networkCapabilities.hasTransport(0);
                z10 = hasTransport;
            } else {
                NetworkInfo activeNetworkInfo = e9.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    iLogger.h(S1.INFO, "NetworkInfo is null, there's no active network.", new Object[0]);
                    return null;
                }
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        z9 = true;
                    } else if (type != 9) {
                        z9 = false;
                    } else {
                        z9 = false;
                        z10 = true;
                    }
                    z11 = false;
                } else {
                    z9 = false;
                }
            }
            if (z10) {
                return "ethernet";
            }
            if (z9) {
                return "wifi";
            }
            if (z11) {
                return "cellular";
            }
            return null;
        } catch (Throwable th) {
            iLogger.q(S1.ERROR, "Failed to retrieve network info", th);
            return null;
        }
    }

    public final void d(L l5) {
        ILogger iLogger;
        C1245q a3 = this.f18502e.a();
        try {
            this.f18501d.remove(l5);
            if (this.f18501d.isEmpty() && this.f18503f != null) {
                Context context = this.f18498a;
                iLogger = this.f18499b;
                q qVar = this.f18503f;
                ConnectivityManager e9 = e(context, iLogger);
                if (e9 != null) {
                    e9.unregisterNetworkCallback(qVar);
                }
                this.f18503f = null;
            }
        } catch (Throwable th) {
            try {
                a3.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
        a3.close();
    }
}
