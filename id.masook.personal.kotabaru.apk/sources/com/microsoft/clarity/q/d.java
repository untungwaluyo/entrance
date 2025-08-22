package com.microsoft.clarity.q;

import android.app.ActivityManager;
import android.content.Context;
import android.support.v4.media.session.i;
import kotlin.jvm.internal.k;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final Runtime f15411a;

    static {
        Runtime runtime = Runtime.getRuntime();
        k.e(runtime, "getRuntime()");
        f15411a = runtime;
    }

    public static int a(Context context) {
        k.f(context, "context");
        Object systemService = context.getSystemService("activity");
        k.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return Math.max(i.z(((double) memoryInfo.totalMem) / 1.0E9d), 1);
    }
}
