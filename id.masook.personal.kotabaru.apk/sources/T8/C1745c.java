package t8;

import i.C1096w;
import io.sentry.android.replay.capture.c;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import r8.C1681c;
import r8.C1682d;
import r8.C1683e;

/* renamed from: t8.c  reason: case insensitive filesystem */
public final class C1745c {

    /* renamed from: k  reason: collision with root package name */
    public static final Logger f23372k;

    /* renamed from: l  reason: collision with root package name */
    public static final C1745c f23373l;

    /* renamed from: a  reason: collision with root package name */
    public final C1096w f23374a;

    /* renamed from: b  reason: collision with root package name */
    public final Logger f23375b;

    /* renamed from: c  reason: collision with root package name */
    public int f23376c = 10000;

    /* renamed from: d  reason: collision with root package name */
    public boolean f23377d;

    /* renamed from: e  reason: collision with root package name */
    public long f23378e;

    /* renamed from: f  reason: collision with root package name */
    public int f23379f;

    /* renamed from: g  reason: collision with root package name */
    public int f23380g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f23381h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final ArrayList f23382i = new ArrayList();
    public final c j = new c(this, 13);

    static {
        Logger logger = Logger.getLogger(C1745c.class.getName());
        k.e(logger, "getLogger(...)");
        f23372k = logger;
        String str = C1683e.f22888b + " TaskRunner";
        k.f(str, "name");
        f23373l = new C1745c(new C1096w(new C1682d(str, true)));
    }

    public C1745c(C1096w wVar) {
        Logger logger = f23372k;
        k.f(logger, "logger");
        this.f23374a = wVar;
        this.f23375b = logger;
    }

    public static final void a(C1745c cVar, C1743a aVar, long j5, boolean z9) {
        cVar.getClass();
        TimeZone timeZone = C1683e.f22887a;
        C1744b bVar = aVar.f23364c;
        k.c(bVar);
        if (bVar.f23369d == aVar) {
            boolean z10 = bVar.f23371f;
            bVar.f23371f = false;
            bVar.f23369d = null;
            cVar.f23381h.remove(bVar);
            if (j5 != -1 && !z10 && !bVar.f23368c) {
                bVar.f(aVar, j5, true);
            }
            if (!bVar.f23370e.isEmpty()) {
                cVar.f23382i.add(bVar);
                if (!z9) {
                    cVar.e();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:44:0x00af */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00b8 A[Catch:{ all -> 0x00ac }, LOOP:2: B:46:0x00b6->B:47:0x00b8, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ca A[Catch:{ all -> 0x00ac }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final t8.C1743a b() {
        /*
            r17 = this;
            r1 = r17
            r0 = -1
            java.util.TimeZone r2 = r8.C1683e.f22887a
        L_0x0005:
            java.util.ArrayList r2 = r1.f23382i
            boolean r3 = r2.isEmpty()
            r4 = 0
            if (r3 == 0) goto L_0x000f
            return r4
        L_0x000f:
            long r5 = java.lang.System.nanoTime()
            java.util.Iterator r3 = r2.iterator()
            r7 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9 = r4
        L_0x001d:
            boolean r10 = r3.hasNext()
            r11 = 1
            r12 = 0
            r14 = 0
            if (r10 == 0) goto L_0x004b
            java.lang.Object r10 = r3.next()
            t8.b r10 = (t8.C1744b) r10
            java.util.ArrayList r10 = r10.f23370e
            java.lang.Object r10 = r10.get(r14)
            t8.a r10 = (t8.C1743a) r10
            long r14 = r10.f23365d
            long r14 = r14 - r5
            long r14 = java.lang.Math.max(r12, r14)
            int r16 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r16 <= 0) goto L_0x0045
            long r7 = java.lang.Math.min(r14, r7)
            goto L_0x001d
        L_0x0045:
            if (r9 == 0) goto L_0x0049
            r3 = 1
            goto L_0x004c
        L_0x0049:
            r9 = r10
            goto L_0x001d
        L_0x004b:
            r3 = 0
        L_0x004c:
            java.util.ArrayList r10 = r1.f23381h
            if (r9 == 0) goto L_0x0078
            java.util.TimeZone r0 = r8.C1683e.f22887a
            r4 = -1
            r9.f23365d = r4
            t8.b r0 = r9.f23364c
            kotlin.jvm.internal.k.c(r0)
            java.util.ArrayList r4 = r0.f23370e
            r4.remove(r9)
            r2.remove(r0)
            r0.f23369d = r9
            r10.add(r0)
            if (r3 != 0) goto L_0x0074
            boolean r0 = r1.f23377d
            if (r0 != 0) goto L_0x0077
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L_0x0077
        L_0x0074:
            r17.e()
        L_0x0077:
            return r9
        L_0x0078:
            boolean r3 = r1.f23377d
            if (r3 == 0) goto L_0x0087
            long r2 = r1.f23378e
            long r2 = r2 - r5
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x0086
            r17.notify()
        L_0x0086:
            return r4
        L_0x0087:
            r1.f23377d = r11
            long r5 = r5 + r7
            r1.f23378e = r5
            java.util.TimeZone r3 = r8.C1683e.f22887a     // Catch:{ InterruptedException -> 0x00af }
            int r3 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r3 <= 0) goto L_0x00e0
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r14 = r7 / r4
            java.lang.Long.signum(r14)
            long r4 = r4 * r14
            long r7 = r7 - r4
            int r4 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r4 > 0) goto L_0x00a3
            if (r3 <= 0) goto L_0x00e0
        L_0x00a3:
            int r3 = (int) r7
            r1.wait(r14, r3)     // Catch:{ InterruptedException -> 0x00af }
            goto L_0x00e0
        L_0x00a8:
            r1.f23377d = r2
            goto L_0x0005
        L_0x00ac:
            r0 = move-exception
            r2 = 0
            goto L_0x00e2
        L_0x00af:
            java.util.TimeZone r3 = r8.C1683e.f22887a     // Catch:{ all -> 0x00ac }
            int r3 = r10.size()     // Catch:{ all -> 0x00ac }
            int r3 = r3 - r11
        L_0x00b6:
            if (r0 >= r3) goto L_0x00c3
            java.lang.Object r4 = r10.get(r3)     // Catch:{ all -> 0x00ac }
            t8.b r4 = (t8.C1744b) r4     // Catch:{ all -> 0x00ac }
            r4.b()     // Catch:{ all -> 0x00ac }
            int r3 = r3 + r0
            goto L_0x00b6
        L_0x00c3:
            int r3 = r2.size()     // Catch:{ all -> 0x00ac }
            int r3 = r3 - r11
        L_0x00c8:
            if (r0 >= r3) goto L_0x00e0
            java.lang.Object r4 = r2.get(r3)     // Catch:{ all -> 0x00ac }
            t8.b r4 = (t8.C1744b) r4     // Catch:{ all -> 0x00ac }
            r4.b()     // Catch:{ all -> 0x00ac }
            java.util.ArrayList r4 = r4.f23370e     // Catch:{ all -> 0x00ac }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x00ac }
            if (r4 == 0) goto L_0x00de
            r2.remove(r3)     // Catch:{ all -> 0x00ac }
        L_0x00de:
            int r3 = r3 + r0
            goto L_0x00c8
        L_0x00e0:
            r2 = 0
            goto L_0x00a8
        L_0x00e2:
            r1.f23377d = r2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t8.C1745c.b():t8.a");
    }

    public final void c(C1744b bVar) {
        k.f(bVar, "taskQueue");
        TimeZone timeZone = C1683e.f22887a;
        if (bVar.f23369d == null) {
            boolean isEmpty = bVar.f23370e.isEmpty();
            ArrayList arrayList = this.f23382i;
            if (!isEmpty) {
                byte[] bArr = C1681c.f22883a;
                k.f(arrayList, "<this>");
                if (!arrayList.contains(bVar)) {
                    arrayList.add(bVar);
                }
            } else {
                arrayList.remove(bVar);
            }
        }
        if (this.f23377d) {
            notify();
        } else {
            e();
        }
    }

    public final C1744b d() {
        int i6;
        synchronized (this) {
            i6 = this.f23376c;
            this.f23376c = i6 + 1;
        }
        return new C1744b(this, j.e(i6, "Q"));
    }

    public final void e() {
        TimeZone timeZone = C1683e.f22887a;
        int i6 = this.f23379f;
        if (i6 <= this.f23380g) {
            this.f23379f = i6 + 1;
            C1096w wVar = this.f23374a;
            c cVar = this.j;
            k.f(cVar, "runnable");
            ((ThreadPoolExecutor) wVar.f17359b).execute(cVar);
        }
    }
}
