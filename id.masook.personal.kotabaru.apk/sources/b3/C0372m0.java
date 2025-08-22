package b3;

import java.lang.Thread;
import java.util.Objects;

/* renamed from: b3.m0  reason: case insensitive filesystem */
public final class C0372m0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final String f8650a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0381p0 f8651b;

    public C0372m0(C0381p0 p0Var, String str) {
        Objects.requireNonNull(p0Var);
        this.f8651b = p0Var;
        this.f8650a = str;
    }

    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        Y y8 = ((C0389s0) this.f8651b.f2148b).f8737f;
        C0389s0.l(y8);
        y8.f8421g.b(th, this.f8650a);
    }
}
