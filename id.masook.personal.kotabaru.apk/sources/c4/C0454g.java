package c4;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: c4.g  reason: case insensitive filesystem */
public final class C0454g implements ScheduledExecutorService {

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f9096a;

    /* renamed from: b  reason: collision with root package name */
    public final ScheduledExecutorService f9097b;

    public C0454g(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f9096a = executorService;
        this.f9097b = scheduledExecutorService;
    }

    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f9096a.awaitTermination(j, timeUnit);
    }

    public final void execute(Runnable runnable) {
        this.f9096a.execute(runnable);
    }

    public final List invokeAll(Collection collection) {
        return this.f9096a.invokeAll(collection);
    }

    public final Object invokeAny(Collection collection) {
        return this.f9096a.invokeAny(collection);
    }

    public final boolean isShutdown() {
        return this.f9096a.isShutdown();
    }

    public final boolean isTerminated() {
        return this.f9096a.isTerminated();
    }

    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return new C0456i(new C0449b(this, runnable, j, timeUnit, 0));
    }

    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j5, TimeUnit timeUnit) {
        return new C0456i(new C0451d(this, runnable, j, j5, timeUnit, 0));
    }

    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j5, TimeUnit timeUnit) {
        return new C0456i(new C0451d(this, runnable, j, j5, timeUnit, 1));
    }

    public final void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    public final List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    public final Future submit(Callable callable) {
        return this.f9096a.submit(callable);
    }

    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.f9096a.invokeAll(collection, j, timeUnit);
    }

    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.f9096a.invokeAny(collection, j, timeUnit);
    }

    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        return new C0456i(new C0449b(this, callable, j, timeUnit, 1));
    }

    public final Future submit(Runnable runnable, Object obj) {
        return this.f9096a.submit(runnable, obj);
    }

    public final Future submit(Runnable runnable) {
        return this.f9096a.submit(runnable);
    }
}
