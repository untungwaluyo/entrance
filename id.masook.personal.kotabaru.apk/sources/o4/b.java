package o4;

import f3.C0933j;
import h4.C1045a;
import m2.g;

public final /* synthetic */ class b implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f21295a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0933j f21296b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f21297c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1045a f21298d;

    public /* synthetic */ b(c cVar, C0933j jVar, boolean z9, C1045a aVar) {
        this.f21295a = cVar;
        this.f21296b = jVar;
        this.f21297c = z9;
        this.f21298d = aVar;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0048 */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.Exception r9) {
        /*
            r8 = this;
            o4.c r0 = r8.f21295a
            r0.getClass()
            f3.j r1 = r8.f21296b
            if (r9 == 0) goto L_0x000d
            r1.b(r9)
            goto L_0x0063
        L_0x000d:
            boolean r9 = r8.f21297c
            if (r9 == 0) goto L_0x005e
            java.util.concurrent.CountDownLatch r9 = new java.util.concurrent.CountDownLatch
            r2 = 1
            r9.<init>(r2)
            java.lang.Thread r3 = new java.lang.Thread
            io.sentry.android.replay.capture.f r4 = new io.sentry.android.replay.capture.f
            r5 = 17
            r4.<init>(r0, r9, r5)
            r3.<init>(r4)
            r3.start()
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.ExecutorService r3 = h4.z.f17031a
            r3 = 2
            r5 = 0
            long r3 = r0.toNanos(r3)     // Catch:{ all -> 0x0052 }
            long r6 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0052 }
            long r6 = r6 + r3
        L_0x0036:
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ InterruptedException -> 0x0048, all -> 0x0045 }
            r9.await(r3, r0)     // Catch:{ InterruptedException -> 0x0048, all -> 0x0045 }
            if (r5 == 0) goto L_0x005e
            java.lang.Thread r9 = java.lang.Thread.currentThread()
            r9.interrupt()
            goto L_0x005e
        L_0x0045:
            r9 = move-exception
            r2 = r5
            goto L_0x0054
        L_0x0048:
            long r3 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0050 }
            long r3 = r6 - r3
            r5 = 1
            goto L_0x0036
        L_0x0050:
            r9 = move-exception
            goto L_0x0054
        L_0x0052:
            r9 = move-exception
            r2 = 0
        L_0x0054:
            if (r2 == 0) goto L_0x005d
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L_0x005d:
            throw r9
        L_0x005e:
            h4.a r9 = r8.f21298d
            r1.c(r9)
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o4.b.a(java.lang.Exception):void");
    }
}
