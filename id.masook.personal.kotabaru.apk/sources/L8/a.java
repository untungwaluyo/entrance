package L8;

import K5.h;
import java.util.logging.Level;

public final class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final h f3823a = new h(10, false);

    /* renamed from: b  reason: collision with root package name */
    public final d f3824b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f3825c;

    public a(d dVar) {
        this.f3824b = dVar;
    }

    public final void run() {
        while (true) {
            try {
                i D9 = this.f3823a.D();
                if (D9 == null) {
                    synchronized (this) {
                        D9 = this.f3823a.C();
                        if (D9 == null) {
                            this.f3825c = false;
                            this.f3825c = false;
                            return;
                        }
                    }
                }
                this.f3824b.c(D9);
            } catch (InterruptedException e9) {
                try {
                    g gVar = this.f3824b.f3848p;
                    Level level = Level.WARNING;
                    gVar.q(level, Thread.currentThread().getName() + " was interruppted", e9);
                    this.f3825c = false;
                    return;
                } catch (Throwable th) {
                    this.f3825c = false;
                    throw th;
                }
            }
        }
    }
}
