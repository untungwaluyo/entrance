package c1;

import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;

/* renamed from: c1.n  reason: case insensitive filesystem */
public enum C0445n implements Executor {
    ;

    public final void execute(Runnable runnable) {
        k.f(runnable, "command");
        runnable.run();
    }

    public final String toString() {
        return "DirectExecutor";
    }
}
