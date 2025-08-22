package f8;

import c1.K;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import k8.C1375b;
import k8.r;

public final class C extends r {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16196e = AtomicIntegerFieldUpdater.newUpdater(C.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public final void v(Object obj) {
        x(obj);
    }

    public final void x(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f16196e;
            int i6 = atomicIntegerFieldUpdater.get(this);
            if (i6 != 0) {
                if (i6 == 1) {
                    C1375b.h(K.p(this.f20304d), C0966w.s(obj));
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
