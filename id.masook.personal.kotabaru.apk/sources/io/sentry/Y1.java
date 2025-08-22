package io.sentry;

import java.util.Date;
import k4.u0;

public final class Y1 extends E1 {

    /* renamed from: a  reason: collision with root package name */
    public final Date f18186a;

    /* renamed from: b  reason: collision with root package name */
    public final long f18187b;

    public Y1(Date date, long j) {
        this.f18186a = date;
        this.f18187b = j;
    }

    /* renamed from: a */
    public final int compareTo(E1 e12) {
        if (!(e12 instanceof Y1)) {
            return super.compareTo(e12);
        }
        Y1 y12 = (Y1) e12;
        long time = this.f18186a.getTime();
        long time2 = y12.f18186a.getTime();
        if (time == time2) {
            return Long.valueOf(this.f18187b).compareTo(Long.valueOf(y12.f18187b));
        }
        return Long.valueOf(time).compareTo(Long.valueOf(time2));
    }

    public final long b(E1 e12) {
        if (e12 instanceof Y1) {
            return this.f18187b - ((Y1) e12).f18187b;
        }
        return super.b(e12);
    }

    public final long c(E1 e12) {
        if (e12 == null || !(e12 instanceof Y1)) {
            return super.c(e12);
        }
        Y1 y12 = (Y1) e12;
        int a3 = compareTo(e12);
        long j = this.f18187b;
        long j5 = y12.f18187b;
        if (a3 < 0) {
            return d() + (j5 - j);
        }
        return y12.d() + (j - j5);
    }

    public final long d() {
        return this.f18186a.getTime() * 1000000;
    }

    public Y1() {
        this(u0.f(), System.nanoTime());
    }
}
