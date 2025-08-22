package f8;

import L7.i;

public final class B extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f16195a;

    public B(Throwable th, r rVar, i iVar) {
        super("Coroutine dispatcher " + rVar + " threw an exception, context = " + iVar, th);
        this.f16195a = th;
    }

    public final Throwable getCause() {
        return this.f16195a;
    }
}
