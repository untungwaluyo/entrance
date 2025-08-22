package y;

import java.util.concurrent.Executor;

/* renamed from: y.m  reason: case insensitive filesystem */
public enum C1861m implements Executor {
    ;

    public final void execute(Runnable runnable) {
        runnable.run();
    }

    public final String toString() {
        return "DirectExecutor";
    }
}
