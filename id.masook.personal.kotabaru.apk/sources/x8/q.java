package x8;

import I8.A;
import I8.B;
import i.C1069F;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.k;
import p.h1;
import r8.C1681c;
import t8.C1744b;
import t8.C1745c;

public final class q implements Closeable {

    /* renamed from: z  reason: collision with root package name */
    public static final C f24262z;

    /* renamed from: a  reason: collision with root package name */
    public final n f24263a;

    /* renamed from: b  reason: collision with root package name */
    public final LinkedHashMap f24264b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    public final String f24265c;

    /* renamed from: d  reason: collision with root package name */
    public int f24266d;

    /* renamed from: e  reason: collision with root package name */
    public int f24267e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f24268f;

    /* renamed from: g  reason: collision with root package name */
    public final C1745c f24269g;

    /* renamed from: h  reason: collision with root package name */
    public final C1744b f24270h;

    /* renamed from: i  reason: collision with root package name */
    public final C1744b f24271i;
    public final C1744b j;

    /* renamed from: k  reason: collision with root package name */
    public final B f24272k;

    /* renamed from: l  reason: collision with root package name */
    public long f24273l;

    /* renamed from: m  reason: collision with root package name */
    public long f24274m;

    /* renamed from: n  reason: collision with root package name */
    public long f24275n;

    /* renamed from: o  reason: collision with root package name */
    public long f24276o;

    /* renamed from: p  reason: collision with root package name */
    public final C1847c f24277p;

    /* renamed from: q  reason: collision with root package name */
    public final C f24278q;

    /* renamed from: r  reason: collision with root package name */
    public C f24279r;

    /* renamed from: s  reason: collision with root package name */
    public final C1069F f24280s;

    /* renamed from: t  reason: collision with root package name */
    public long f24281t;

    /* renamed from: u  reason: collision with root package name */
    public long f24282u;

    /* renamed from: v  reason: collision with root package name */
    public final Socket f24283v;

    /* renamed from: w  reason: collision with root package name */
    public final z f24284w;
    public final p x;

    /* renamed from: y  reason: collision with root package name */
    public final LinkedHashSet f24285y;

    static {
        C c9 = new C();
        c9.c(4, 65535);
        c9.c(5, 16384);
        f24262z = c9;
    }

    public q(h1 h1Var) {
        this.f24263a = (n) h1Var.f21816f;
        String str = (String) h1Var.f21813c;
        if (str != null) {
            this.f24265c = str;
            this.f24267e = 3;
            C1745c cVar = (C1745c) h1Var.f21811a;
            this.f24269g = cVar;
            this.f24270h = cVar.d();
            this.f24271i = cVar.d();
            this.j = cVar.d();
            this.f24272k = B.f24199a;
            this.f24277p = (C1847c) h1Var.f21817g;
            C c9 = new C();
            c9.c(4, 16777216);
            this.f24278q = c9;
            C c10 = f24262z;
            this.f24279r = c10;
            this.f24280s = new C1069F(0);
            this.f24282u = (long) c10.a();
            Socket socket = (Socket) h1Var.f21812b;
            if (socket != null) {
                this.f24283v = socket;
                A a3 = (A) h1Var.f21815e;
                if (a3 != null) {
                    this.f24284w = new z(a3);
                    B b9 = (B) h1Var.f21814d;
                    if (b9 != null) {
                        this.x = new p(this, new u(b9));
                        this.f24285y = new LinkedHashSet();
                        return;
                    }
                    k.m("source");
                    throw null;
                }
                k.m("sink");
                throw null;
            }
            k.m("socket");
            throw null;
        }
        k.m("connectionName");
        throw null;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0039 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(x8.C1846b r4, x8.C1846b r5, java.io.IOException r6) {
        /*
            r3 = this;
            java.util.TimeZone r0 = r8.C1683e.f22887a
            r3.o(r4)     // Catch:{ IOException -> 0x0005 }
        L_0x0005:
            monitor-enter(r3)
            java.util.LinkedHashMap r4 = r3.f24264b     // Catch:{ all -> 0x0021 }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x0021 }
            r0 = 0
            if (r4 != 0) goto L_0x0023
            java.util.LinkedHashMap r4 = r3.f24264b     // Catch:{ all -> 0x0021 }
            java.util.Collection r4 = r4.values()     // Catch:{ all -> 0x0021 }
            x8.y[] r1 = new x8.y[r0]     // Catch:{ all -> 0x0021 }
            java.lang.Object[] r4 = r4.toArray(r1)     // Catch:{ all -> 0x0021 }
            java.util.LinkedHashMap r1 = r3.f24264b     // Catch:{ all -> 0x0021 }
            r1.clear()     // Catch:{ all -> 0x0021 }
            goto L_0x0024
        L_0x0021:
            r4 = move-exception
            goto L_0x004e
        L_0x0023:
            r4 = 0
        L_0x0024:
            monitor-exit(r3)
            x8.y[] r4 = (x8.y[]) r4
            if (r4 == 0) goto L_0x0034
            int r1 = r4.length
        L_0x002a:
            if (r0 >= r1) goto L_0x0034
            r2 = r4[r0]
            r2.c(r5, r6)     // Catch:{ IOException -> 0x0031 }
        L_0x0031:
            int r0 = r0 + 1
            goto L_0x002a
        L_0x0034:
            x8.z r4 = r3.f24284w     // Catch:{ IOException -> 0x0039 }
            r4.close()     // Catch:{ IOException -> 0x0039 }
        L_0x0039:
            java.net.Socket r4 = r3.f24283v     // Catch:{ IOException -> 0x003e }
            r4.close()     // Catch:{ IOException -> 0x003e }
        L_0x003e:
            t8.b r4 = r3.f24270h
            r4.g()
            t8.b r4 = r3.f24271i
            r4.g()
            t8.b r4 = r3.j
            r4.g()
            return
        L_0x004e:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.q.a(x8.b, x8.b, java.io.IOException):void");
    }

    public final y b(int i6) {
        y yVar;
        synchronized (this) {
            yVar = (y) this.f24264b.get(Integer.valueOf(i6));
        }
        return yVar;
    }

    public final void close() {
        a(C1846b.NO_ERROR, C1846b.CANCEL, (IOException) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001b, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(long r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.f24268f     // Catch:{ all -> 0x0018 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r6)
            return r1
        L_0x0008:
            long r2 = r6.f24275n     // Catch:{ all -> 0x0018 }
            long r4 = r6.f24274m     // Catch:{ all -> 0x0018 }
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x001a
            long r2 = r6.f24276o     // Catch:{ all -> 0x0018 }
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 < 0) goto L_0x001a
            monitor-exit(r6)
            return r1
        L_0x0018:
            r7 = move-exception
            goto L_0x001d
        L_0x001a:
            monitor-exit(r6)
            r7 = 1
            return r7
        L_0x001d:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.q.e(long):boolean");
    }

    public final void flush() {
        this.f24284w.flush();
    }

    public final y n(int i6) {
        y yVar;
        synchronized (this) {
            yVar = (y) this.f24264b.remove(Integer.valueOf(i6));
            notifyAll();
        }
        return yVar;
    }

    public final void o(C1846b bVar) {
        synchronized (this.f24284w) {
            synchronized (this) {
                if (!this.f24268f) {
                    this.f24268f = true;
                    int i6 = this.f24266d;
                    this.f24284w.d(i6, bVar, C1681c.f22883a);
                }
            }
        }
    }

    public final void p(long j5) {
        synchronized (this) {
            try {
                C1069F.c(this.f24280s, j5, 0, 2);
                long b9 = this.f24280s.b();
                if (b9 >= ((long) (this.f24278q.a() / 2))) {
                    u(0, b9);
                    C1069F.c(this.f24280s, 0, b9, 1);
                }
                C1847c cVar = this.f24277p;
                C1069F f9 = this.f24280s;
                cVar.getClass();
                k.f(f9, "windowCounter");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:28|29|30) */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002a, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.f24284w.f24330c);
        r6 = (long) r3;
        r8.f24281t += r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0065, code lost:
        throw new java.io.InterruptedIOException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0067, code lost:
        throw r9;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x0059 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(int r9, boolean r10, I8.C0109i r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x000d
            x8.z r12 = r8.f24284w
            r12.b(r10, r9, r11, r0)
            return
        L_0x000d:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x0068
            monitor-enter(r8)
        L_0x0012:
            long r3 = r8.f24281t     // Catch:{ InterruptedException -> 0x0059 }
            long r5 = r8.f24282u     // Catch:{ InterruptedException -> 0x0059 }
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L_0x0034
            java.util.LinkedHashMap r3 = r8.f24264b     // Catch:{ InterruptedException -> 0x0059 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch:{ InterruptedException -> 0x0059 }
            boolean r3 = r3.containsKey(r4)     // Catch:{ InterruptedException -> 0x0059 }
            if (r3 == 0) goto L_0x002c
            r8.wait()     // Catch:{ InterruptedException -> 0x0059 }
            goto L_0x0012
        L_0x002a:
            r9 = move-exception
            goto L_0x0066
        L_0x002c:
            java.io.IOException r9 = new java.io.IOException     // Catch:{ InterruptedException -> 0x0059 }
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch:{ InterruptedException -> 0x0059 }
            throw r9     // Catch:{ InterruptedException -> 0x0059 }
        L_0x0034:
            long r5 = r5 - r3
            long r3 = java.lang.Math.min(r12, r5)     // Catch:{ all -> 0x002a }
            int r4 = (int) r3     // Catch:{ all -> 0x002a }
            x8.z r3 = r8.f24284w     // Catch:{ all -> 0x002a }
            int r3 = r3.f24330c     // Catch:{ all -> 0x002a }
            int r3 = java.lang.Math.min(r4, r3)     // Catch:{ all -> 0x002a }
            long r4 = r8.f24281t     // Catch:{ all -> 0x002a }
            long r6 = (long) r3     // Catch:{ all -> 0x002a }
            long r4 = r4 + r6
            r8.f24281t = r4     // Catch:{ all -> 0x002a }
            monitor-exit(r8)
            long r12 = r12 - r6
            x8.z r4 = r8.f24284w
            if (r10 == 0) goto L_0x0054
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x0054
            r5 = 1
            goto L_0x0055
        L_0x0054:
            r5 = 0
        L_0x0055:
            r4.b(r5, r9, r11, r3)
            goto L_0x000d
        L_0x0059:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x002a }
            r9.interrupt()     // Catch:{ all -> 0x002a }
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch:{ all -> 0x002a }
            r9.<init>()     // Catch:{ all -> 0x002a }
            throw r9     // Catch:{ all -> 0x002a }
        L_0x0066:
            monitor-exit(r8)
            throw r9
        L_0x0068:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.q.r(int, boolean, I8.i, long):void");
    }

    public final void t(int i6, C1846b bVar) {
        C1744b.c(this.f24270h, this.f24265c + '[' + i6 + "] writeSynReset", new k(this, i6, (Object) bVar, 2));
    }

    public final void u(int i6, long j5) {
        C1744b.c(this.f24270h, this.f24265c + '[' + i6 + "] windowUpdate", new i(this, i6, j5));
    }
}
