package io.sentry.util.thread;

public final class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public static final long f19473a = Thread.currentThread().getId();

    /* renamed from: b  reason: collision with root package name */
    public static final c f19474b = new Object();

    public final String a() {
        return Thread.currentThread().getName();
    }

    public final long b() {
        return Thread.currentThread().getId();
    }

    public final boolean c() {
        if (f19473a == Thread.currentThread().getId()) {
            return true;
        }
        return false;
    }
}
