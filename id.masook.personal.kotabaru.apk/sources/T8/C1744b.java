package t8;

import B8.g;
import V7.a;
import i.C1096w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.k;
import r8.C1683e;
import s8.e;

/* renamed from: t8.b  reason: case insensitive filesystem */
public final class C1744b {

    /* renamed from: a  reason: collision with root package name */
    public final C1745c f23366a;

    /* renamed from: b  reason: collision with root package name */
    public final String f23367b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23368c;

    /* renamed from: d  reason: collision with root package name */
    public C1743a f23369d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f23370e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public boolean f23371f;

    public C1744b(C1745c cVar, String str) {
        k.f(cVar, "taskRunner");
        k.f(str, "name");
        this.f23366a = cVar;
        this.f23367b = str;
    }

    public static void c(C1744b bVar, String str, a aVar) {
        bVar.getClass();
        k.f(str, "name");
        k.f(aVar, "block");
        bVar.d(new e(str, aVar), 0);
    }

    public final void a() {
        C1745c cVar = this.f23366a;
        TimeZone timeZone = C1683e.f22887a;
        synchronized (cVar) {
            if (b()) {
                this.f23366a.c(this);
            }
        }
    }

    public final boolean b() {
        C1743a aVar = this.f23369d;
        if (aVar != null && aVar.f23363b) {
            this.f23371f = true;
        }
        ArrayList arrayList = this.f23370e;
        boolean z9 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((C1743a) arrayList.get(size)).f23363b) {
                Logger logger = this.f23366a.f23375b;
                C1743a aVar2 = (C1743a) arrayList.get(size);
                if (logger.isLoggable(Level.FINE)) {
                    g.a(logger, aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z9 = true;
            }
        }
        return z9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0025, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(t8.C1743a r3, long r4) {
        /*
            r2 = this;
            java.lang.String r0 = "task"
            kotlin.jvm.internal.k.f(r3, r0)
            t8.c r0 = r2.f23366a
            monitor-enter(r0)
            boolean r1 = r2.f23368c     // Catch:{ all -> 0x0022 }
            if (r1 == 0) goto L_0x003d
            boolean r4 = r3.f23363b     // Catch:{ all -> 0x0022 }
            if (r4 == 0) goto L_0x0026
            t8.c r4 = r2.f23366a     // Catch:{ all -> 0x0022 }
            java.util.logging.Logger r4 = r4.f23375b     // Catch:{ all -> 0x0022 }
            java.util.logging.Level r5 = java.util.logging.Level.FINE     // Catch:{ all -> 0x0022 }
            boolean r5 = r4.isLoggable(r5)     // Catch:{ all -> 0x0022 }
            if (r5 == 0) goto L_0x0024
            java.lang.String r5 = "schedule canceled (queue is shutdown)"
            B8.g.a(r4, r3, r2, r5)     // Catch:{ all -> 0x0022 }
            goto L_0x0024
        L_0x0022:
            r3 = move-exception
            goto L_0x004b
        L_0x0024:
            monitor-exit(r0)
            return
        L_0x0026:
            t8.c r4 = r2.f23366a     // Catch:{ all -> 0x0022 }
            java.util.logging.Logger r4 = r4.f23375b     // Catch:{ all -> 0x0022 }
            java.util.logging.Level r5 = java.util.logging.Level.FINE     // Catch:{ all -> 0x0022 }
            boolean r5 = r4.isLoggable(r5)     // Catch:{ all -> 0x0022 }
            if (r5 == 0) goto L_0x0037
            java.lang.String r5 = "schedule failed (queue is shutdown)"
            B8.g.a(r4, r3, r2, r5)     // Catch:{ all -> 0x0022 }
        L_0x0037:
            java.util.concurrent.RejectedExecutionException r3 = new java.util.concurrent.RejectedExecutionException     // Catch:{ all -> 0x0022 }
            r3.<init>()     // Catch:{ all -> 0x0022 }
            throw r3     // Catch:{ all -> 0x0022 }
        L_0x003d:
            r1 = 0
            boolean r3 = r2.f(r3, r4, r1)     // Catch:{ all -> 0x0022 }
            if (r3 == 0) goto L_0x0049
            t8.c r3 = r2.f23366a     // Catch:{ all -> 0x0022 }
            r3.c(r2)     // Catch:{ all -> 0x0022 }
        L_0x0049:
            monitor-exit(r0)
            return
        L_0x004b:
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: t8.C1744b.d(t8.a, long):void");
    }

    public final boolean f(C1743a aVar, long j, boolean z9) {
        String str;
        C1743a aVar2 = aVar;
        k.f(aVar, "task");
        C1744b bVar = aVar2.f23364c;
        if (bVar != this) {
            if (bVar == null) {
                aVar2.f23364c = this;
            } else {
                throw new IllegalStateException("task is in multiple queues");
            }
        }
        C1745c cVar = this.f23366a;
        C1096w wVar = cVar.f23374a;
        long nanoTime = System.nanoTime();
        long j5 = nanoTime + j;
        ArrayList arrayList = this.f23370e;
        int indexOf = arrayList.indexOf(aVar);
        Logger logger = cVar.f23375b;
        if (indexOf != -1) {
            if (aVar2.f23365d <= j5) {
                if (logger.isLoggable(Level.FINE)) {
                    g.a(logger, aVar, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(indexOf);
        }
        aVar2.f23365d = j5;
        if (logger.isLoggable(Level.FINE)) {
            if (z9) {
                str = "run again after ".concat(g.g(j5 - nanoTime));
            } else {
                str = "scheduled after ".concat(g.g(j5 - nanoTime));
            }
            g.a(logger, aVar, this, str);
        }
        Iterator it = arrayList.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i6 = -1;
                break;
            } else if (((C1743a) it.next()).f23365d - nanoTime > j) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 == -1) {
            i6 = arrayList.size();
        }
        arrayList.add(i6, aVar);
        if (i6 == 0) {
            return true;
        }
        return false;
    }

    public final void g() {
        C1745c cVar = this.f23366a;
        TimeZone timeZone = C1683e.f22887a;
        synchronized (cVar) {
            this.f23368c = true;
            if (b()) {
                this.f23366a.c(this);
            }
        }
    }

    public final String toString() {
        return this.f23367b;
    }
}
