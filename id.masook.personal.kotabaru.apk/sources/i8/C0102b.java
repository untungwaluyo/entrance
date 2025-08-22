package I8;

/* renamed from: I8.b  reason: case insensitive filesystem */
public final class C0102b extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2874a = 1;

    public /* synthetic */ C0102b(Runnable runnable) {
        super(runnable);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:14|15|16|17|(4:19|20|21|22)(2:25|(2:27|33)(1:32))|30) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0034, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x003f, code lost:
        r0.unlock();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0042, code lost:
        throw r1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:14:0x001e */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0011 */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x001e A[LOOP:1: B:14:0x001e->B:30:0x001e, LOOP_START, SYNTHETIC, Splitter:B:14:0x001e] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r3 = this;
            int r0 = r3.f2874a
            switch(r0) {
                case 0: goto L_0x001e;
                case 1: goto L_0x0015;
                default: goto L_0x0005;
            }
        L_0x0005:
            r0 = 19
            android.os.Process.setThreadPriority(r0)
            monitor-enter(r3)
        L_0x000b:
            r3.wait()     // Catch:{ InterruptedException -> 0x0011 }
            goto L_0x000b
        L_0x000f:
            r0 = move-exception
            goto L_0x0013
        L_0x0011:
            monitor-exit(r3)     // Catch:{ all -> 0x000f }
            return
        L_0x0013:
            monitor-exit(r3)     // Catch:{ all -> 0x000f }
            throw r0
        L_0x0015:
            r0 = 9
            android.os.Process.setThreadPriority(r0)
            super.run()
            return
        L_0x001e:
            java.util.concurrent.locks.ReentrantLock r0 = I8.C0105e.f2881h     // Catch:{ InterruptedException -> 0x001e }
            java.util.concurrent.locks.ReentrantLock r0 = I8.C0105e.f2881h     // Catch:{ InterruptedException -> 0x001e }
            r0.lock()     // Catch:{ InterruptedException -> 0x001e }
            I8.e r1 = d4.C0846b.i()     // Catch:{ all -> 0x0034 }
            I8.e r2 = I8.C0105e.f2884l     // Catch:{ all -> 0x0034 }
            if (r1 != r2) goto L_0x0036
            r1 = 0
            I8.C0105e.f2884l = r1     // Catch:{ all -> 0x0034 }
            r0.unlock()     // Catch:{ InterruptedException -> 0x001e }
            return
        L_0x0034:
            r1 = move-exception
            goto L_0x003f
        L_0x0036:
            r0.unlock()     // Catch:{ InterruptedException -> 0x001e }
            if (r1 == 0) goto L_0x001e
            r1.j()     // Catch:{ InterruptedException -> 0x001e }
            goto L_0x001e
        L_0x003f:
            r0.unlock()     // Catch:{ InterruptedException -> 0x001e }
            throw r1     // Catch:{ InterruptedException -> 0x001e }
        */
        throw new UnsupportedOperationException("Method not decompiled: I8.C0102b.run():void");
    }

    public /* synthetic */ C0102b(String str) {
        super(str);
    }

    public /* synthetic */ C0102b(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
