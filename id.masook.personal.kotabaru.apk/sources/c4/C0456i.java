package c4;

import K4.c;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import y.C1849a;
import y.C1856h;

/* renamed from: c4.i  reason: case insensitive filesystem */
public final class C0456i extends C1856h implements ScheduledFuture {

    /* renamed from: h  reason: collision with root package name */
    public final ScheduledFuture f9098h;

    public C0456i(C0455h hVar) {
        this.f9098h = hVar.a(new c((Object) this, 25));
    }

    public final void c() {
        boolean z9;
        ScheduledFuture scheduledFuture = this.f9098h;
        Object obj = this.f24354a;
        if (!(obj instanceof C1849a) || !((C1849a) obj).f24335a) {
            z9 = false;
        } else {
            z9 = true;
        }
        scheduledFuture.cancel(z9);
    }

    public final int compareTo(Object obj) {
        return this.f9098h.compareTo((Delayed) obj);
    }

    public final long getDelay(TimeUnit timeUnit) {
        return this.f9098h.getDelay(timeUnit);
    }
}
