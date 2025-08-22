package io.sentry;

import d2.j;

/* renamed from: io.sentry.n0  reason: case insensitive filesystem */
public final class C1230n0 implements U {

    /* renamed from: a  reason: collision with root package name */
    public final Runtime f19033a = Runtime.getRuntime();

    public final void a(X0 x02) {
        Runtime runtime = this.f19033a;
        x02.f18181a = new j(runtime.totalMemory() - runtime.freeMemory(), -1, new Y1());
    }

    public final void b() {
    }
}
