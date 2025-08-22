package b3;

import I2.D;
import android.os.Process;
import java.util.AbstractQueue;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;

/* renamed from: b3.o0  reason: case insensitive filesystem */
public final class C0378o0 extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final Object f8680a;

    /* renamed from: b  reason: collision with root package name */
    public final AbstractQueue f8681b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f8682c = false;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0381p0 f8683d;

    public C0378o0(C0381p0 p0Var, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(p0Var);
        this.f8683d = p0Var;
        D.g(blockingQueue);
        this.f8680a = new Object();
        this.f8681b = (AbstractQueue) blockingQueue;
        setName(str);
    }

    public final void a() {
        Object obj = this.f8680a;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    public final void b() {
        C0381p0 p0Var = this.f8683d;
        synchronized (p0Var.j) {
            try {
                if (!this.f8682c) {
                    p0Var.f8698k.release();
                    p0Var.j.notifyAll();
                    if (this == p0Var.f8692d) {
                        p0Var.f8692d = null;
                    } else if (this == p0Var.f8693e) {
                        p0Var.f8693e = null;
                    } else {
                        Y y8 = ((C0389s0) p0Var.f2148b).f8737f;
                        C0389s0.l(y8);
                        y8.f8421g.a("Current scheduler thread is neither worker nor network");
                    }
                    this.f8682c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void run() {
        int i6;
        boolean z9 = false;
        while (!z9) {
            try {
                this.f8683d.f8698k.acquire();
                z9 = true;
            } catch (InterruptedException e9) {
                Y y8 = ((C0389s0) this.f8683d.f2148b).f8737f;
                C0389s0.l(y8);
                y8.j.b(e9, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                AbstractQueue abstractQueue = this.f8681b;
                C0375n0 n0Var = (C0375n0) abstractQueue.poll();
                if (n0Var != null) {
                    if (true != n0Var.f8658b) {
                        i6 = 10;
                    } else {
                        i6 = threadPriority;
                    }
                    Process.setThreadPriority(i6);
                    n0Var.run();
                } else {
                    Object obj = this.f8680a;
                    synchronized (obj) {
                        if (abstractQueue.peek() == null) {
                            this.f8683d.getClass();
                            try {
                                obj.wait(30000);
                            } catch (InterruptedException e10) {
                                Y y9 = ((C0389s0) this.f8683d.f2148b).f8737f;
                                C0389s0.l(y9);
                                y9.j.b(e10, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.f8683d.j) {
                        if (this.f8681b.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
