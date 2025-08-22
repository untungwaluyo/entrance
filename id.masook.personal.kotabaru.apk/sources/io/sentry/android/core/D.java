package io.sentry.android.core;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.transport.g;
import java.lang.ref.WeakReference;
import k4.u0;

public final class D implements g {

    /* renamed from: b  reason: collision with root package name */
    public static final D f18265b = new Object();

    /* renamed from: a  reason: collision with root package name */
    public Object f18266a;

    public D() {
        this.f18266a = new Handler(Looper.getMainLooper());
    }

    public boolean a() {
        int i6 = C1177s.f18616a[((SentryAndroidOptions) this.f18266a).getConnectionStatusProvider().a().ordinal()];
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            return true;
        }
        return false;
    }

    public Boolean b() {
        boolean z9;
        try {
            if (Build.BRAND.startsWith("generic")) {
                if (!Build.DEVICE.startsWith("generic")) {
                }
                z9 = true;
                return Boolean.valueOf(z9);
            }
            String str = Build.FINGERPRINT;
            if (!str.startsWith("generic") && !str.startsWith("unknown")) {
                String str2 = Build.HARDWARE;
                if (!str2.contains("goldfish") && !str2.contains("ranchu")) {
                    String str3 = Build.MODEL;
                    if (!str3.contains("google_sdk") && !str3.contains("Emulator") && !str3.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion")) {
                        String str4 = Build.PRODUCT;
                        if (!str4.contains("sdk_google") && !str4.contains("google_sdk") && !str4.contains("sdk") && !str4.contains("sdk_x86") && !str4.contains("vbox86p") && !str4.contains("emulator")) {
                            if (!str4.contains("simulator")) {
                                z9 = false;
                                return Boolean.valueOf(z9);
                            }
                        }
                    }
                }
            }
            z9 = true;
            return Boolean.valueOf(z9);
        } catch (Throwable th) {
            ((ILogger) this.f18266a).q(S1.ERROR, "Error checking whether application is running in an emulator.", th);
            return null;
        }
    }

    public void c(Runnable runnable) {
        ((Handler) this.f18266a).post(runnable);
    }

    public void d(Activity activity) {
        WeakReference weakReference = (WeakReference) this.f18266a;
        if (weakReference == null || weakReference.get() != activity) {
            this.f18266a = new WeakReference(activity);
        }
    }

    public D(SentryAndroidOptions sentryAndroidOptions) {
        this.f18266a = sentryAndroidOptions;
    }

    public D(ILogger iLogger) {
        u0.y(iLogger, "The ILogger object is required.");
        this.f18266a = iLogger;
    }
}
