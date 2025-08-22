package io.sentry;

import h4.o;
import io.sentry.util.a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

public final class I {

    /* renamed from: g  reason: collision with root package name */
    public static final long f18078g = TimeUnit.HOURS.toMillis(5);

    /* renamed from: h  reason: collision with root package name */
    public static final long f18079h = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: i  reason: collision with root package name */
    public static volatile I f18080i;
    public static final a j = new ReentrantLock();

    /* renamed from: a  reason: collision with root package name */
    public final long f18081a = f18078g;

    /* renamed from: b  reason: collision with root package name */
    public volatile String f18082b;

    /* renamed from: c  reason: collision with root package name */
    public volatile long f18083c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicBoolean f18084d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    public final G f18085e;

    /* renamed from: f  reason: collision with root package name */
    public final ExecutorService f18086f = Executors.newSingleThreadExecutor(new H(0));

    public I() {
        G g5 = new G(0);
        this.f18085e = g5;
        a();
    }

    public final void a() {
        try {
            this.f18086f.submit(new o(this, 1)).get(f18079h, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            this.f18083c = TimeUnit.SECONDS.toMillis(1) + System.currentTimeMillis();
        } catch (RuntimeException | ExecutionException | TimeoutException unused2) {
            this.f18083c = TimeUnit.SECONDS.toMillis(1) + System.currentTimeMillis();
        }
    }
}
