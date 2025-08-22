package f8;

import I0.C0053j;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class W extends a0 {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16219f = AtomicIntegerFieldUpdater.newUpdater(W.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: e  reason: collision with root package name */
    public final C0053j f16220e;

    public W(C0053j jVar) {
        this.f16220e = jVar;
    }

    public final boolean j() {
        return true;
    }

    public final void k(Throwable th) {
        if (f16219f.compareAndSet(this, 0, 1)) {
            this.f16220e.invoke(th);
        }
    }
}
