package I8;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;

public final class r extends I {

    /* renamed from: e  reason: collision with root package name */
    public I f2907e;

    public r(I i6) {
        k.f(i6, "delegate");
        this.f2907e = i6;
    }

    public final I a() {
        return this.f2907e.a();
    }

    public final I b() {
        return this.f2907e.b();
    }

    public final long c() {
        return this.f2907e.c();
    }

    public final I d(long j) {
        return this.f2907e.d(j);
    }

    public final boolean e() {
        return this.f2907e.e();
    }

    public final void f() {
        this.f2907e.f();
    }

    public final I g(long j, TimeUnit timeUnit) {
        k.f(timeUnit, "unit");
        return this.f2907e.g(j, timeUnit);
    }
}
