package j8;

import i8.C1137h;
import java.util.concurrent.CancellationException;

/* renamed from: j8.a  reason: case insensitive filesystem */
public final class C1303a extends CancellationException {

    /* renamed from: a  reason: collision with root package name */
    public final transient C1137h f19732a;

    public C1303a(C1137h hVar) {
        super("Flow was aborted, no more elements needed");
        this.f19732a = hVar;
    }

    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
