package io.sentry.android.core.performance;

import android.os.SystemClock;

public final class g implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public String f18593a;

    /* renamed from: b  reason: collision with root package name */
    public long f18594b;

    /* renamed from: c  reason: collision with root package name */
    public long f18595c;

    /* renamed from: d  reason: collision with root package name */
    public long f18596d;

    public final long a() {
        long j = this.f18596d;
        if (j != 0) {
            return j - this.f18595c;
        }
        return 0;
    }

    public final boolean b() {
        if (this.f18595c != 0) {
            return true;
        }
        return false;
    }

    public final void c(long j) {
        this.f18595c = j;
        this.f18594b = System.currentTimeMillis() - (SystemClock.uptimeMillis() - this.f18595c);
    }

    public final int compareTo(Object obj) {
        return Long.compare(this.f18594b, ((g) obj).f18594b);
    }
}
