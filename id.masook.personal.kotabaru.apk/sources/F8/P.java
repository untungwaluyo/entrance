package f8;

import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;

public abstract class P extends r implements Closeable, AutoCloseable {
    static {
        k.f(r.f16269b, "baseKey");
    }

    public abstract Executor q0();
}
