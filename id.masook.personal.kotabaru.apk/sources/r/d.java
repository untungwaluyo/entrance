package R;

import android.os.OutcomeReceiver;
import com.bumptech.glide.c;
import f8.C0952h;
import java.util.concurrent.atomic.AtomicBoolean;

public final class d extends AtomicBoolean implements OutcomeReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final C0952h f5009a;

    public d(C0952h hVar) {
        super(false);
        this.f5009a = hVar;
    }

    public final void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            this.f5009a.h(c.f(th));
        }
    }

    public final void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f5009a.h(obj);
        }
    }

    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
