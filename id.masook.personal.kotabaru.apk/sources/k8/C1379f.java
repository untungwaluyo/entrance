package k8;

import L7.i;

/* renamed from: k8.f  reason: case insensitive filesystem */
public final class C1379f extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public final transient i f20277a;

    public C1379f(i iVar) {
        this.f20277a = iVar;
    }

    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final String getLocalizedMessage() {
        return String.valueOf(this.f20277a);
    }
}
