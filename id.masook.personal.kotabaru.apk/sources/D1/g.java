package d1;

import java.util.List;
import java.util.Map;
import n4.C1444b;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15604a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15605b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f15606c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f15607d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f15608e;

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f15604a = i6;
        this.f15605b = obj;
        this.f15606c = obj2;
        this.f15607d = obj3;
        this.f15608e = obj4;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x0131 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r8 = this;
            int r0 = r8.f15604a
            switch(r0) {
                case 0: goto L_0x0180;
                case 1: goto L_0x0163;
                case 2: goto L_0x013d;
                case 3: goto L_0x0076;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r8.f15606c
            p2.i r0 = (p2.i) r0
            java.lang.String r1 = r0.f22165a
            java.lang.Object r2 = r8.f15607d
            m2.g r2 = (m2.g) r2
            java.lang.Object r3 = r8.f15608e
            p2.h r3 = (p2.h) r3
            java.lang.Object r4 = r8.f15605b
            u2.a r4 = (u2.C1759a) r4
            r4.getClass()
            java.util.logging.Logger r5 = u2.C1759a.f23449f
            java.lang.String r6 = "Transport backend '"
            q2.f r7 = r4.f23452c     // Catch:{ Exception -> 0x0043 }
            q2.h r7 = r7.a(r1)     // Catch:{ Exception -> 0x0043 }
            if (r7 != 0) goto L_0x0045
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0043 }
            r0.<init>(r6)     // Catch:{ Exception -> 0x0043 }
            r0.append(r1)     // Catch:{ Exception -> 0x0043 }
            java.lang.String r1 = "' is not registered"
            r0.append(r1)     // Catch:{ Exception -> 0x0043 }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x0043 }
            r5.warning(r0)     // Catch:{ Exception -> 0x0043 }
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ Exception -> 0x0043 }
            r1.<init>(r0)     // Catch:{ Exception -> 0x0043 }
            r2.a(r1)     // Catch:{ Exception -> 0x0043 }
            goto L_0x0075
        L_0x0043:
            r0 = move-exception
            goto L_0x005d
        L_0x0045:
            n2.c r7 = (n2.c) r7     // Catch:{ Exception -> 0x0043 }
            p2.h r1 = r7.a(r3)     // Catch:{ Exception -> 0x0043 }
            x2.c r3 = r4.f23454e     // Catch:{ Exception -> 0x0043 }
            I4.p r6 = new I4.p     // Catch:{ Exception -> 0x0043 }
            r7 = 6
            r6.<init>(r4, r0, r1, r7)     // Catch:{ Exception -> 0x0043 }
            w2.h r3 = (w2.h) r3     // Catch:{ Exception -> 0x0043 }
            r3.o(r6)     // Catch:{ Exception -> 0x0043 }
            r0 = 0
            r2.a(r0)     // Catch:{ Exception -> 0x0043 }
            goto L_0x0075
        L_0x005d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Error scheduling event "
            r1.<init>(r3)
            java.lang.String r3 = r0.getMessage()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r5.warning(r1)
            r2.a(r0)
        L_0x0075:
            return
        L_0x0076:
            java.lang.Object r0 = r8.f15606c
            n4.b r0 = (n4.C1444b) r0
            java.lang.Object r1 = r0.f20841g
            java.util.concurrent.atomic.AtomicMarkableReference r1 = (java.util.concurrent.atomic.AtomicMarkableReference) r1
            java.lang.Object r1 = r1.getReference()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r8.f15607d
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
            java.lang.Object r4 = r0.f20836b
            j4.g r4 = (j4.g) r4
            if (r1 == 0) goto L_0x00d5
            java.lang.Object r0 = r0.f20841g
            java.util.concurrent.atomic.AtomicMarkableReference r0 = (java.util.concurrent.atomic.AtomicMarkableReference) r0
            java.lang.Object r0 = r0.getReference()
            java.lang.String r0 = (java.lang.String) r0
            n4.b r1 = r4.f19684a
            java.lang.String r5 = "user-data"
            java.io.File r1 = r1.b(r2, r5)
            j4.f r5 = new j4.f     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            r5.<init>()     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            java.lang.String r6 = "userId"
            r5.put(r6, r0)     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            java.lang.String r0 = r5.toString()     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            java.io.BufferedWriter r5 = new java.io.BufferedWriter     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            java.io.OutputStreamWriter r6 = new java.io.OutputStreamWriter     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            r7.<init>(r1)     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            java.nio.charset.Charset r1 = j4.g.f19683b     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            r6.<init>(r7, r1)     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            r5.<init>(r6)     // Catch:{ Exception -> 0x00cf, all -> 0x00cd }
            r5.write(r0)     // Catch:{ Exception -> 0x00c6, all -> 0x00ca }
            r5.flush()     // Catch:{ Exception -> 0x00c6, all -> 0x00ca }
        L_0x00c6:
            h4.g.b(r5)
            goto L_0x00d5
        L_0x00ca:
            r0 = move-exception
            r3 = r5
            goto L_0x00d1
        L_0x00cd:
            r0 = move-exception
            goto L_0x00d1
        L_0x00cf:
            r5 = r3
            goto L_0x00c6
        L_0x00d1:
            h4.g.b(r3)
            throw r0
        L_0x00d5:
            java.lang.Object r0 = r8.f15608e
            java.util.Map r0 = (java.util.Map) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x00e3
            r1 = 0
            r4.g(r2, r0, r1)
        L_0x00e3:
            java.lang.Object r0 = r8.f15605b
            java.util.List r0 = (java.util.List) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x013c
            n4.b r1 = r4.f19684a
            java.lang.String r4 = "rollouts-state"
            java.io.File r1 = r1.b(r2, r4)
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L_0x010b
            boolean r0 = r1.exists()
            if (r0 == 0) goto L_0x013c
            boolean r0 = r1.delete()
            if (r0 == 0) goto L_0x013c
            r1.getAbsolutePath()
            goto L_0x013c
        L_0x010b:
            java.lang.String r0 = j4.g.e(r0)     // Catch:{ Exception -> 0x0131 }
            java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch:{ Exception -> 0x0131 }
            java.io.OutputStreamWriter r4 = new java.io.OutputStreamWriter     // Catch:{ Exception -> 0x0131 }
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0131 }
            r5.<init>(r1)     // Catch:{ Exception -> 0x0131 }
            java.nio.charset.Charset r6 = j4.g.f19683b     // Catch:{ Exception -> 0x0131 }
            r4.<init>(r5, r6)     // Catch:{ Exception -> 0x0131 }
            r2.<init>(r4)     // Catch:{ Exception -> 0x0131 }
            r2.write(r0)     // Catch:{ Exception -> 0x012d, all -> 0x012a }
            r2.flush()     // Catch:{ Exception -> 0x012d, all -> 0x012a }
            h4.g.b(r2)
            goto L_0x013c
        L_0x012a:
            r0 = move-exception
            r3 = r2
            goto L_0x0138
        L_0x012d:
            r3 = r2
            goto L_0x0131
        L_0x012f:
            r0 = move-exception
            goto L_0x0138
        L_0x0131:
            j4.g.f(r1)     // Catch:{ all -> 0x012f }
            h4.g.b(r3)
            goto L_0x013c
        L_0x0138:
            h4.g.b(r3)
            throw r0
        L_0x013c:
            return
        L_0x013d:
            java.lang.Object r0 = r8.f15605b
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r1 = r8.f15606c
            android.graphics.Canvas r1 = (android.graphics.Canvas) r1
            java.lang.Object r2 = r8.f15607d
            io.sentry.ILogger r2 = (io.sentry.ILogger) r2
            java.lang.Object r3 = r8.f15608e
            java.util.concurrent.CountDownLatch r3 = (java.util.concurrent.CountDownLatch) r3
            r0.draw(r1)     // Catch:{ all -> 0x0154 }
        L_0x0150:
            r3.countDown()
            goto L_0x015d
        L_0x0154:
            r0 = move-exception
            io.sentry.S1 r1 = io.sentry.S1.ERROR     // Catch:{ all -> 0x015e }
            java.lang.String r4 = "Taking screenshot failed (view.draw)."
            r2.q(r1, r4, r0)     // Catch:{ all -> 0x015e }
            goto L_0x0150
        L_0x015d:
            return
        L_0x015e:
            r0 = move-exception
            r3.countDown()
            throw r0
        L_0x0163:
            java.lang.Object r0 = r8.f15605b
            android.view.Window r0 = (android.view.Window) r0
            android.view.View r1 = r0.peekDecorView()
            if (r1 == 0) goto L_0x017f
            java.lang.Object r2 = r8.f15606c
            android.view.Window$Callback r2 = (android.view.Window.Callback) r2
            r0.setCallback(r2)
            java.lang.Object r0 = r8.f15607d
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            java.lang.Object r2 = r8.f15608e
            io.sentry.android.core.D r2 = (io.sentry.android.core.D) r2
            io.sentry.android.core.internal.util.h.b(r1, r0, r2)
        L_0x017f:
            return
        L_0x0180:
            java.lang.Object r0 = r8.f15605b
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r1 = r0.iterator()
        L_0x0188:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x019e
            java.lang.Object r2 = r1.next()
            d1.e r2 = (d1.C0838e) r2
            java.lang.Object r3 = r8.f15606c
            l1.j r3 = (l1.j) r3
            java.lang.String r3 = r3.f20361a
            r2.b(r3)
            goto L_0x0188
        L_0x019e:
            java.lang.Object r1 = r8.f15607d
            c1.b r1 = (c1.C0433b) r1
            java.lang.Object r2 = r8.f15608e
            androidx.work.impl.WorkDatabase r2 = (androidx.work.impl.WorkDatabase) r2
            d1.h.b(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.g.run():void");
    }

    public /* synthetic */ g(C1444b bVar, String str, Map map, List list) {
        this.f15604a = 3;
        this.f15606c = bVar;
        this.f15607d = str;
        this.f15608e = map;
        this.f15605b = list;
    }
}
