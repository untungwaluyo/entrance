package M1;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class d implements ExecutorService {

    /* renamed from: b  reason: collision with root package name */
    public static final long f3909b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: c  reason: collision with root package name */
    public static volatile int f3910c;

    /* renamed from: a  reason: collision with root package name */
    public final ThreadPoolExecutor f3911a;

    public d(ThreadPoolExecutor threadPoolExecutor) {
        this.f3911a = threadPoolExecutor;
    }

    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f3911a.awaitTermination(j, timeUnit);
    }

    public final void execute(Runnable runnable) {
        this.f3911a.execute(runnable);
    }

    public final List invokeAll(Collection collection) {
        return this.f3911a.invokeAll(collection);
    }

    public final Object invokeAny(Collection collection) {
        return this.f3911a.invokeAny(collection);
    }

    public final boolean isShutdown() {
        return this.f3911a.isShutdown();
    }

    public final boolean isTerminated() {
        return this.f3911a.isTerminated();
    }

    public final void shutdown() {
        this.f3911a.shutdown();
    }

    public final List shutdownNow() {
        return this.f3911a.shutdownNow();
    }

    public final Future submit(Runnable runnable) {
        return this.f3911a.submit(runnable);
    }

    public final String toString() {
        return this.f3911a.toString();
    }

    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.f3911a.invokeAll(collection, j, timeUnit);
    }

    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.f3911a.invokeAny(collection, j, timeUnit);
    }

    public final Future submit(Runnable runnable, Object obj) {
        return this.f3911a.submit(runnable, obj);
    }

    public final Future submit(Callable callable) {
        return this.f3911a.submit(callable);
    }
}
