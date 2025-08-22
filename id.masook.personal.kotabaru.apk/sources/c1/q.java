package c1;

import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9045a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f9046b;

    public /* synthetic */ q(AtomicBoolean atomicBoolean, int i6) {
        this.f9045a = i6;
        this.f9046b = atomicBoolean;
    }

    public final void run() {
        switch (this.f9045a) {
            case 0:
                this.f9046b.set(true);
                return;
            default:
                this.f9046b.set(true);
                return;
        }
    }
}
