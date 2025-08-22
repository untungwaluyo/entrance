package f8;

import java.util.concurrent.ScheduledFuture;

public final class G implements H {

    /* renamed from: a  reason: collision with root package name */
    public final ScheduledFuture f16200a;

    public G(ScheduledFuture scheduledFuture) {
        this.f16200a = scheduledFuture;
    }

    public final void dispose() {
        this.f16200a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f16200a + ']';
    }
}
