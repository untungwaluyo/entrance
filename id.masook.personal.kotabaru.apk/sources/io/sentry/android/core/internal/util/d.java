package io.sentry.android.core.internal.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import io.sentry.util.thread.a;

public final class d implements a {

    /* renamed from: a  reason: collision with root package name */
    public static final d f18506a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile long f18507b = ((long) Process.myTid());

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, io.sentry.android.core.internal.util.d] */
    static {
        ? obj = new Object();
        new Handler(Looper.getMainLooper()).post(new c(0));
        f18506a = obj;
    }

    public static d d() {
        return f18506a;
    }

    public final String a() {
        if (c()) {
            return "main";
        }
        return Thread.currentThread().getName();
    }

    public final long b() {
        return (long) Process.myTid();
    }

    public final boolean c() {
        if (Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId()) {
            return true;
        }
        return false;
    }
}
