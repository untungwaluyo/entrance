package io.sentry.android.core;

import F2.h;
import X0.l;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.util.d;

public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public static final d f18259a = new d(new l(18));

    /* renamed from: b  reason: collision with root package name */
    public static final h f18260b = new h(new l(19));

    /* renamed from: c  reason: collision with root package name */
    public static final h f18261c = new h(new l(20));

    /* renamed from: d  reason: collision with root package name */
    public static final h f18262d = new h(new l(15));

    /* renamed from: e  reason: collision with root package name */
    public static final h f18263e = new h(new l(16));

    /* renamed from: f  reason: collision with root package name */
    public static final h f18264f = new h(new l(17));

    public static String a(ILogger iLogger) {
        try {
            return Build.MODEL.split(" ", -1)[0];
        } catch (Throwable th) {
            iLogger.q(S1.ERROR, "Error getting device family.", th);
            return null;
        }
    }

    public static ActivityManager.MemoryInfo b(Context context, ILogger iLogger) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
                return memoryInfo;
            }
            iLogger.h(S1.INFO, "Error getting MemoryInfo.", new Object[0]);
            return null;
        } catch (Throwable th) {
            iLogger.q(S1.ERROR, "Error getting MemoryInfo.", th);
            return null;
        }
    }

    public static PackageInfo c(Context context, D d9) {
        d9.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            return (PackageInfo) f18260b.c(context);
        }
        return (PackageInfo) f18261c.c(context);
    }

    public static String d(PackageInfo packageInfo, D d9) {
        d9.getClass();
        if (Build.VERSION.SDK_INT >= 28) {
            return Long.toString(packageInfo.getLongVersionCode());
        }
        return Integer.toString(packageInfo.versionCode);
    }
}
