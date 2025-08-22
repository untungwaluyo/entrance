package f8;

import V7.l;
import java.util.concurrent.ScheduledFuture;

/* renamed from: f8.e  reason: case insensitive filesystem */
public final class C0949e implements j0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16237a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f16238b;

    public /* synthetic */ C0949e(Object obj, int i6) {
        this.f16237a = i6;
        this.f16238b = obj;
    }

    public final String toString() {
        switch (this.f16237a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.f16238b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((l) this.f16238b).getClass().getSimpleName() + '@' + C0966w.l(this) + ']';
            default:
                return "DisposeOnCancel[" + ((H) this.f16238b) + ']';
        }
    }
}
