package io.sentry.android.core.internal.util;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final long f18511a;

    /* renamed from: b  reason: collision with root package name */
    public final b f18512b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicInteger f18513c = new AtomicInteger(0);

    /* renamed from: d  reason: collision with root package name */
    public final int f18514d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicLong f18515e = new AtomicLong(0);

    public f(int i6, long j) {
        b bVar = b.f18504a;
        this.f18512b = bVar;
        this.f18511a = j;
        this.f18514d = i6 <= 0 ? 1 : i6;
    }

    public final boolean a() {
        this.f18512b.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        AtomicLong atomicLong = this.f18515e;
        long j = atomicLong.get();
        AtomicInteger atomicInteger = this.f18513c;
        if (j == 0 || atomicLong.get() + this.f18511a <= uptimeMillis) {
            atomicInteger.set(0);
            atomicLong.set(uptimeMillis);
            return false;
        } else if (atomicInteger.incrementAndGet() < this.f18514d) {
            return false;
        } else {
            atomicInteger.set(0);
            return true;
        }
    }
}
