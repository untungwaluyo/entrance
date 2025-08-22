package io.sentry.cache.tape;

import A1.c;

public final class g {

    /* renamed from: c  reason: collision with root package name */
    public static final g f18870c = new g(0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final long f18871a;

    /* renamed from: b  reason: collision with root package name */
    public final int f18872b;

    public g(int i6, long j) {
        this.f18871a = j;
        this.f18872b = i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(g.class.getSimpleName());
        sb.append("[position=");
        sb.append(this.f18871a);
        sb.append(", length=");
        return c.l(sb, this.f18872b, "]");
    }
}
