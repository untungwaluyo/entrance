package L2;

import I2.D;
import I2.M;
import O2.b;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

public final class a {

    /* renamed from: b  reason: collision with root package name */
    public static final Object f3705b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static volatile a f3706c;

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f3707a = new ConcurrentHashMap();

    public static a b() {
        if (f3706c == null) {
            synchronized (f3705b) {
                try {
                    if (f3706c == null) {
                        f3706c = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a aVar = f3706c;
        D.g(aVar);
        return aVar;
    }

    public final boolean a(Context context, Intent intent, ServiceConnection serviceConnection, int i6) {
        return d(context, context.getClass().getName(), intent, serviceConnection, i6, (Executor) null);
    }

    public final void c(Context context, ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof M)) {
            ConcurrentHashMap concurrentHashMap = this.f3707a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    try {
                        context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                    } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(serviceConnection);
                }
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    public final boolean d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i6, Executor executor) {
        boolean z9;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((b.a(context).a(0, packageName).flags & 2097152) != 0) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof M)) {
            ConcurrentHashMap concurrentHashMap = this.f3707a;
            ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
            if (!(serviceConnection2 == null || serviceConnection == serviceConnection2)) {
                String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", new Object[]{serviceConnection, str, intent.getAction()});
            }
            if (executor == null) {
                executor = null;
            }
            try {
                if (Build.VERSION.SDK_INT < 29 || executor == null) {
                    z9 = context.bindService(intent, serviceConnection, i6);
                } else {
                    z9 = context.bindService(intent, i6, executor, serviceConnection);
                }
                if (z9) {
                    return z9;
                }
                return false;
            } finally {
                concurrentHashMap.remove(serviceConnection, serviceConnection);
            }
        } else {
            if (executor == null) {
                executor = null;
            }
            if (Build.VERSION.SDK_INT < 29 || executor == null) {
                return context.bindService(intent, serviceConnection, i6);
            }
            return context.bindService(intent, i6, executor, serviceConnection);
        }
    }
}
