package b3;

import I2.D;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: b3.p0  reason: case insensitive filesystem */
public final class C0381p0 extends C0404z0 {

    /* renamed from: l  reason: collision with root package name */
    public static final AtomicLong f8691l = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: d  reason: collision with root package name */
    public C0378o0 f8692d;

    /* renamed from: e  reason: collision with root package name */
    public C0378o0 f8693e;

    /* renamed from: f  reason: collision with root package name */
    public final PriorityBlockingQueue f8694f = new PriorityBlockingQueue();

    /* renamed from: g  reason: collision with root package name */
    public final LinkedBlockingQueue f8695g = new LinkedBlockingQueue();

    /* renamed from: h  reason: collision with root package name */
    public final C0372m0 f8696h = new C0372m0(this, "Thread death: Uncaught exception on worker thread");

    /* renamed from: i  reason: collision with root package name */
    public final C0372m0 f8697i = new C0372m0(this, "Thread death: Uncaught exception on network thread");
    public final Object j = new Object();

    /* renamed from: k  reason: collision with root package name */
    public final Semaphore f8698k = new Semaphore(2);

    public C0381p0(C0389s0 s0Var) {
        super(s0Var);
    }

    public final void m() {
        if (Thread.currentThread() != this.f8692d) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final boolean n() {
        return false;
    }

    public final void q() {
        if (Thread.currentThread() != this.f8693e) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final void r() {
        if (Thread.currentThread() == this.f8692d) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final boolean s() {
        if (Thread.currentThread() == this.f8692d) {
            return true;
        }
        return false;
    }

    public final C0375n0 t(Callable callable) {
        o();
        C0375n0 n0Var = new C0375n0(this, callable, false);
        if (Thread.currentThread() == this.f8692d) {
            if (!this.f8694f.isEmpty()) {
                Y y8 = ((C0389s0) this.f2148b).f8737f;
                C0389s0.l(y8);
                y8.j.a("Callable skipped the worker queue.");
            }
            n0Var.run();
        } else {
            z(n0Var);
        }
        return n0Var;
    }

    public final C0375n0 u(Callable callable) {
        o();
        C0375n0 n0Var = new C0375n0(this, callable, true);
        if (Thread.currentThread() == this.f8692d) {
            n0Var.run();
        } else {
            z(n0Var);
        }
        return n0Var;
    }

    public final void v(Runnable runnable) {
        o();
        D.g(runnable);
        z(new C0375n0(this, runnable, false, "Task exception on worker thread"));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:13|14|15|16) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0019, code lost:
        r4 = ((b3.C0389s0) r2.f2148b).f8737f;
        b3.C0389s0.l(r4);
        r4.j.a("Timed out waiting for ".concat(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002d, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r4 = ((b3.C0389s0) r2.f2148b).f8737f;
        b3.C0389s0.l(r4);
        r4 = r4.j;
        r7 = new java.lang.StringBuilder(r6.length() + 24);
        r7.append("Interrupted waiting for ");
        r7.append(r6);
        r4.a(r7.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0054, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0013, code lost:
        r3 = r3.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
        if (r3 != null) goto L_0x002d;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0030 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object w(java.util.concurrent.atomic.AtomicReference r3, long r4, java.lang.String r6, java.lang.Runnable r7) {
        /*
            r2 = this;
            java.lang.String r0 = "Interrupted waiting for "
            monitor-enter(r3)
            java.lang.Object r1 = r2.f2148b     // Catch:{ all -> 0x002e }
            b3.s0 r1 = (b3.C0389s0) r1     // Catch:{ all -> 0x002e }
            b3.p0 r1 = r1.f8738g     // Catch:{ all -> 0x002e }
            b3.C0389s0.l(r1)     // Catch:{ all -> 0x002e }
            r1.v(r7)     // Catch:{ all -> 0x002e }
            r3.wait(r4)     // Catch:{ InterruptedException -> 0x0030 }
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            java.lang.Object r3 = r3.get()
            if (r3 != 0) goto L_0x002d
            java.lang.Object r4 = r2.f2148b
            b3.s0 r4 = (b3.C0389s0) r4
            b3.Y r4 = r4.f8737f
            b3.C0389s0.l(r4)
            b3.W r4 = r4.j
            java.lang.String r5 = "Timed out waiting for "
            java.lang.String r5 = r5.concat(r6)
            r4.a(r5)
        L_0x002d:
            return r3
        L_0x002e:
            r4 = move-exception
            goto L_0x0056
        L_0x0030:
            java.lang.Object r4 = r2.f2148b     // Catch:{ all -> 0x002e }
            b3.s0 r4 = (b3.C0389s0) r4     // Catch:{ all -> 0x002e }
            b3.Y r4 = r4.f8737f     // Catch:{ all -> 0x002e }
            b3.C0389s0.l(r4)     // Catch:{ all -> 0x002e }
            b3.W r4 = r4.j     // Catch:{ all -> 0x002e }
            int r5 = r6.length()     // Catch:{ all -> 0x002e }
            int r5 = r5 + 24
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x002e }
            r7.<init>(r5)     // Catch:{ all -> 0x002e }
            r7.append(r0)     // Catch:{ all -> 0x002e }
            r7.append(r6)     // Catch:{ all -> 0x002e }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x002e }
            r4.a(r5)     // Catch:{ all -> 0x002e }
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            r3 = 0
            return r3
        L_0x0056:
            monitor-exit(r3)     // Catch:{ all -> 0x002e }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0381p0.w(java.util.concurrent.atomic.AtomicReference, long, java.lang.String, java.lang.Runnable):java.lang.Object");
    }

    public final void x(Runnable runnable) {
        o();
        z(new C0375n0(this, runnable, true, "Task exception on worker thread"));
    }

    public final void y(Runnable runnable) {
        o();
        C0375n0 n0Var = new C0375n0(this, runnable, false, "Task exception on network thread");
        synchronized (this.j) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.f8695g;
                linkedBlockingQueue.add(n0Var);
                C0378o0 o0Var = this.f8693e;
                if (o0Var == null) {
                    C0378o0 o0Var2 = new C0378o0(this, "Measurement Network", linkedBlockingQueue);
                    this.f8693e = o0Var2;
                    o0Var2.setUncaughtExceptionHandler(this.f8697i);
                    this.f8693e.start();
                } else {
                    o0Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(C0375n0 n0Var) {
        synchronized (this.j) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f8694f;
                priorityBlockingQueue.add(n0Var);
                C0378o0 o0Var = this.f8692d;
                if (o0Var == null) {
                    C0378o0 o0Var2 = new C0378o0(this, "Measurement Worker", priorityBlockingQueue);
                    this.f8692d = o0Var2;
                    o0Var2.setUncaughtExceptionHandler(this.f8696h);
                    this.f8692d.start();
                } else {
                    o0Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
