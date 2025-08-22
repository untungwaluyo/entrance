package io.sentry.android.core;

import android.content.Context;
import android.content.IntentFilter;
import androidx.lifecycle.ProcessLifecycleOwner;
import io.sentry.C1227m0;
import io.sentry.C1245q;
import io.sentry.C1255t1;
import io.sentry.S1;
import io.sentry.m2;
import io.sentry.util.a;
import io.sentry.util.d;
import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

public final class SystemEventsBreadcrumbsIntegration implements C1227m0, Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final Context f18351a;

    /* renamed from: b  reason: collision with root package name */
    public volatile c0 f18352b;

    /* renamed from: c  reason: collision with root package name */
    public volatile a0 f18353c;

    /* renamed from: d  reason: collision with root package name */
    public final D f18354d;

    /* renamed from: e  reason: collision with root package name */
    public SentryAndroidOptions f18355e;

    /* renamed from: f  reason: collision with root package name */
    public C1255t1 f18356f;

    /* renamed from: g  reason: collision with root package name */
    public final String[] f18357g;

    /* renamed from: h  reason: collision with root package name */
    public volatile boolean f18358h = false;

    /* renamed from: i  reason: collision with root package name */
    public volatile boolean f18359i = false;
    public volatile IntentFilter j = null;

    /* renamed from: k  reason: collision with root package name */
    public final a f18360k = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r3v3, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public SystemEventsBreadcrumbsIntegration(Context context) {
        String[] strArr = {"android.intent.action.ACTION_SHUTDOWN", "android.intent.action.AIRPLANE_MODE", "android.intent.action.BATTERY_CHANGED", "android.intent.action.CAMERA_BUTTON", "android.intent.action.CONFIGURATION_CHANGED", "android.intent.action.DATE_CHANGED", "android.intent.action.DEVICE_STORAGE_LOW", "android.intent.action.DEVICE_STORAGE_OK", "android.intent.action.DOCK_EVENT", "android.intent.action.DREAMING_STARTED", "android.intent.action.DREAMING_STOPPED", "android.intent.action.INPUT_METHOD_CHANGED", "android.intent.action.LOCALE_CHANGED", "android.intent.action.SCREEN_OFF", "android.intent.action.SCREEN_ON", "android.intent.action.TIMEZONE_CHANGED", "android.intent.action.TIME_SET", "android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.POWER_SAVE_MODE_CHANGED"};
        D d9 = new D();
        d dVar = C.f18259a;
        Context applicationContext = context.getApplicationContext();
        this.f18351a = applicationContext == null ? context : applicationContext;
        this.f18357g = strArr;
        this.f18354d = d9;
    }

    public final void a(SentryAndroidOptions sentryAndroidOptions) {
        this.f18353c = new a0(this);
        try {
            ProcessLifecycleOwner.f7580i.f7586f.a(this.f18353c);
        } catch (Throwable th) {
            this.f18353c = null;
            sentryAndroidOptions.getLogger().q(S1.ERROR, "SystemEventsBreadcrumbsIntegration failed to get Lifecycle and could not install lifecycle observer.", th);
        }
    }

    public final void b(C1255t1 t1Var, SentryAndroidOptions sentryAndroidOptions, boolean z9) {
        if (sentryAndroidOptions.isEnableSystemEventBreadcrumbs()) {
            C1245q a3 = this.f18360k.a();
            try {
                if (this.f18358h || this.f18359i || this.f18352b != null) {
                    a3.close();
                    return;
                }
                a3.close();
                try {
                    sentryAndroidOptions.getExecutorService().submit(new Y(this, t1Var, sentryAndroidOptions, z9));
                    return;
                } catch (Throwable unused) {
                    sentryAndroidOptions.getLogger().h(S1.WARNING, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", new Object[0]);
                    return;
                }
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else {
            return;
        }
        throw th;
    }

    public final void close() {
        C1245q a3 = this.f18360k.a();
        try {
            this.f18358h = true;
            this.j = null;
            a3.close();
            if (this.f18353c != null) {
                if (io.sentry.android.core.internal.util.d.f18506a.c()) {
                    a0 a0Var = this.f18353c;
                    if (a0Var != null) {
                        ProcessLifecycleOwner.f7580i.f7586f.f(a0Var);
                    }
                    this.f18353c = null;
                } else {
                    this.f18354d.c(new Z(this, 0));
                }
            }
            e();
            SentryAndroidOptions sentryAndroidOptions = this.f18355e;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().h(S1.DEBUG, "SystemEventsBreadcrumbsIntegration remove.", new Object[0]);
                return;
            }
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void e() {
        C1245q a3 = this.f18360k.a();
        try {
            this.f18359i = true;
            c0 c0Var = this.f18352b;
            this.f18352b = null;
            a3.close();
            if (c0Var != null) {
                this.f18351a.unregisterReceiver(c0Var);
                return;
            }
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void o(m2 m2Var) {
        SentryAndroidOptions sentryAndroidOptions;
        C1255t1 t1Var = C1255t1.f19396a;
        if (m2Var instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) m2Var;
        } else {
            sentryAndroidOptions = null;
        }
        u0.y(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.f18355e = sentryAndroidOptions;
        this.f18356f = t1Var;
        sentryAndroidOptions.getLogger().h(S1.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f18355e.isEnableSystemEventBreadcrumbs()));
        if (this.f18355e.isEnableSystemEventBreadcrumbs()) {
            SentryAndroidOptions sentryAndroidOptions2 = this.f18355e;
            try {
                ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.f7580i;
                if (io.sentry.android.core.internal.util.d.f18506a.c()) {
                    a(sentryAndroidOptions2);
                } else {
                    this.f18354d.c(new B5.d((Object) this, (Object) sentryAndroidOptions2, 24));
                }
            } catch (ClassNotFoundException unused) {
                sentryAndroidOptions2.getLogger().h(S1.WARNING, "androidx.lifecycle is not available, SystemEventsBreadcrumbsIntegration won't be able to register/unregister an internal BroadcastReceiver. This may result in an increased ANR rate on Android 14 and above.", new Object[0]);
            } catch (Throwable th) {
                sentryAndroidOptions2.getLogger().q(S1.ERROR, "SystemEventsBreadcrumbsIntegration could not register lifecycle observer", th);
            }
            b(this.f18356f, this.f18355e, true);
        }
    }
}
