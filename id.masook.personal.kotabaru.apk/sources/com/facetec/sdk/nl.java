package com.facetec.sdk;

import android.os.SystemClock;
import java.io.Closeable;
import java.io.Flushable;

public final class nl implements Closeable, Flushable {

    /* renamed from: a  reason: collision with root package name */
    public static int f11989a;

    /* renamed from: c  reason: collision with root package name */
    public static int f11990c;

    /* renamed from: b  reason: collision with root package name */
    final ou f11991b;

    /* renamed from: e  reason: collision with root package name */
    private ox f11992e;

    public static int d() {
        int i6 = f11989a;
        int i9 = i6 % 8571966;
        f11989a = i6 + 1;
        if (i9 != 0) {
            return f11990c;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f11990c = elapsedRealtime;
        return elapsedRealtime;
    }

    public final void close() {
        this.f11992e.close();
    }

    public final void flush() {
        this.f11992e.flush();
    }
}
