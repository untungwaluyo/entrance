package com.facetec.sdk;

import android.os.SystemClock;

public abstract class oq implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public static int f12334a;

    /* renamed from: d  reason: collision with root package name */
    public static int f12335d;

    /* renamed from: e  reason: collision with root package name */
    private String f12336e;

    public oq(String str, Object... objArr) {
        this.f12336e = or.b(str, objArr);
    }

    public static int e() {
        int i6 = f12334a;
        int i9 = i6 % 9466338;
        f12334a = i6 + 1;
        if (i9 != 0) {
            return f12335d;
        }
        int uptimeMillis = (int) SystemClock.uptimeMillis();
        f12335d = uptimeMillis;
        return uptimeMillis;
    }

    public abstract void b();

    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f12336e);
        try {
            b();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
