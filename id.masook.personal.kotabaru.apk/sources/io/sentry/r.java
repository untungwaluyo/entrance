package io.sentry;

public final class r implements Y {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f19318a = new ThreadLocal();

    public final C1187b0 a(X x) {
        X x9 = get();
        f19318a.set(x);
        return new C1245q(x9, 0);
    }

    public final void close() {
        f19318a.remove();
    }

    public final X get() {
        return (X) f19318a.get();
    }
}
