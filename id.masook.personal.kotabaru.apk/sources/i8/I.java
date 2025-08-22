package I8;

import A1.c;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;

public class I {

    /* renamed from: d  reason: collision with root package name */
    public static final H f2865d = new Object();

    /* renamed from: a  reason: collision with root package name */
    public boolean f2866a;

    /* renamed from: b  reason: collision with root package name */
    public long f2867b;

    /* renamed from: c  reason: collision with root package name */
    public long f2868c;

    public I a() {
        this.f2866a = false;
        return this;
    }

    public I b() {
        this.f2868c = 0;
        return this;
    }

    public long c() {
        if (this.f2866a) {
            return this.f2867b;
        }
        throw new IllegalStateException("No deadline");
    }

    public I d(long j) {
        this.f2866a = true;
        this.f2867b = j;
        return this;
    }

    public boolean e() {
        return this.f2866a;
    }

    public void f() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        } else if (this.f2866a && this.f2867b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public I g(long j, TimeUnit timeUnit) {
        k.f(timeUnit, "unit");
        if (j >= 0) {
            this.f2868c = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(c.h(j, "timeout < 0: ").toString());
    }
}
