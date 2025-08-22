package B2;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class d extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f405a;

    /* renamed from: b  reason: collision with root package name */
    public final long f406b;

    /* renamed from: c  reason: collision with root package name */
    public final CountDownLatch f407c = new CountDownLatch(1);

    /* renamed from: d  reason: collision with root package name */
    public boolean f408d = false;

    public d(b bVar, long j) {
        this.f405a = new WeakReference(bVar);
        this.f406b = j;
        start();
    }

    public final void run() {
        b bVar;
        WeakReference weakReference = this.f405a;
        try {
            if (!this.f407c.await(this.f406b, TimeUnit.MILLISECONDS) && (bVar = (b) weakReference.get()) != null) {
                bVar.b();
                this.f408d = true;
            }
        } catch (InterruptedException unused) {
            b bVar2 = (b) weakReference.get();
            if (bVar2 != null) {
                bVar2.b();
                this.f408d = true;
            }
        }
    }
}
