package x8;

import i.C1069F;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.TimeZone;
import kotlin.jvm.internal.k;
import q8.C1654t;
import r8.C1683e;

public final class y {

    /* renamed from: a  reason: collision with root package name */
    public final int f24315a;

    /* renamed from: b  reason: collision with root package name */
    public final q f24316b;

    /* renamed from: c  reason: collision with root package name */
    public final C1069F f24317c;

    /* renamed from: d  reason: collision with root package name */
    public long f24318d;

    /* renamed from: e  reason: collision with root package name */
    public long f24319e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayDeque f24320f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f24321g;

    /* renamed from: h  reason: collision with root package name */
    public final w f24322h;

    /* renamed from: i  reason: collision with root package name */
    public final v f24323i;
    public final x j = new x(this);

    /* renamed from: k  reason: collision with root package name */
    public final x f24324k = new x(this);

    /* renamed from: l  reason: collision with root package name */
    public C1846b f24325l;

    /* renamed from: m  reason: collision with root package name */
    public IOException f24326m;

    public y(int i6, q qVar, boolean z9, boolean z10, C1654t tVar) {
        k.f(qVar, "connection");
        this.f24315a = i6;
        this.f24316b = qVar;
        this.f24317c = new C1069F(i6);
        this.f24319e = (long) qVar.f24279r.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f24320f = arrayDeque;
        this.f24322h = new w(this, (long) qVar.f24278q.a(), z10);
        this.f24323i = new v(this, z9);
        if (tVar != null) {
            if (!g()) {
                arrayDeque.add(tVar);
                return;
            }
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        } else if (!g()) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    public final void a() {
        boolean z9;
        boolean h5;
        TimeZone timeZone = C1683e.f22887a;
        synchronized (this) {
            w wVar = this.f24322h;
            if (!wVar.f24309b && wVar.f24312e) {
                v vVar = this.f24323i;
                if (vVar.f24304a || vVar.f24306c) {
                    z9 = true;
                    h5 = h();
                }
            }
            z9 = false;
            h5 = h();
        }
        if (z9) {
            c(C1846b.CANCEL, (IOException) null);
        } else if (!h5) {
            this.f24316b.n(this.f24315a);
        }
    }

    public final void b() {
        v vVar = this.f24323i;
        if (vVar.f24306c) {
            throw new IOException("stream closed");
        } else if (vVar.f24304a) {
            throw new IOException("stream finished");
        } else if (f() != null) {
            Throwable th = this.f24326m;
            if (th == null) {
                C1846b f9 = f();
                k.c(f9);
                th = new D(f9);
            }
            throw th;
        }
    }

    public final void c(C1846b bVar, IOException iOException) {
        if (d(bVar, iOException)) {
            this.f24316b.f24284w.o(this.f24315a, bVar);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        r2.f24316b.n(r2.f24315a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(x8.C1846b r3, java.io.IOException r4) {
        /*
            r2 = this;
            java.util.TimeZone r0 = r8.C1683e.f22887a
            monitor-enter(r2)
            x8.b r0 = r2.f()     // Catch:{ all -> 0x002b }
            r1 = 0
            if (r0 == 0) goto L_0x000c
            monitor-exit(r2)
            return r1
        L_0x000c:
            r2.f24325l = r3     // Catch:{ all -> 0x002b }
            r2.f24326m = r4     // Catch:{ all -> 0x002b }
            r2.notifyAll()     // Catch:{ all -> 0x002b }
            x8.w r3 = r2.f24322h     // Catch:{ all -> 0x002b }
            boolean r3 = r3.f24309b     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x0021
            x8.v r3 = r2.f24323i     // Catch:{ all -> 0x002b }
            boolean r3 = r3.f24304a     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x0021
            monitor-exit(r2)
            return r1
        L_0x0021:
            monitor-exit(r2)
            x8.q r3 = r2.f24316b
            int r4 = r2.f24315a
            r3.n(r4)
            r3 = 1
            return r3
        L_0x002b:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.y.d(x8.b, java.io.IOException):boolean");
    }

    public final void e(C1846b bVar) {
        if (d(bVar, (IOException) null)) {
            this.f24316b.t(this.f24315a, bVar);
        }
    }

    public final C1846b f() {
        C1846b bVar;
        synchronized (this) {
            bVar = this.f24325l;
        }
        return bVar;
    }

    public final boolean g() {
        boolean z9;
        if ((this.f24315a & 1) == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f24316b.getClass();
        if (true == z9) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0025, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h() {
        /*
            r3 = this;
            monitor-enter(r3)
            x8.b r0 = r3.f()     // Catch:{ all -> 0x0027 }
            r1 = 0
            if (r0 == 0) goto L_0x000a
            monitor-exit(r3)
            return r1
        L_0x000a:
            x8.w r0 = r3.f24322h     // Catch:{ all -> 0x0027 }
            boolean r2 = r0.f24309b     // Catch:{ all -> 0x0027 }
            if (r2 != 0) goto L_0x0014
            boolean r0 = r0.f24312e     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0024
        L_0x0014:
            x8.v r0 = r3.f24323i     // Catch:{ all -> 0x0027 }
            boolean r2 = r0.f24304a     // Catch:{ all -> 0x0027 }
            if (r2 != 0) goto L_0x001e
            boolean r0 = r0.f24306c     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0024
        L_0x001e:
            boolean r0 = r3.f24321g     // Catch:{ all -> 0x0027 }
            if (r0 == 0) goto L_0x0024
            monitor-exit(r3)
            return r1
        L_0x0024:
            monitor-exit(r3)
            r0 = 1
            return r0
        L_0x0027:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.y.h():boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002f A[Catch:{ all -> 0x0024 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(q8.C1654t r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.k.f(r3, r0)
            java.util.TimeZone r0 = r8.C1683e.f22887a
            monitor-enter(r2)
            boolean r0 = r2.f24321g     // Catch:{ all -> 0x0024 }
            r1 = 1
            if (r0 == 0) goto L_0x0026
            java.lang.String r0 = ":status"
            java.lang.String r0 = r3.a(r0)     // Catch:{ all -> 0x0024 }
            if (r0 != 0) goto L_0x0026
            java.lang.String r0 = ":method"
            java.lang.String r0 = r3.a(r0)     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x001e
            goto L_0x0026
        L_0x001e:
            x8.w r3 = r2.f24322h     // Catch:{ all -> 0x0024 }
            r3.getClass()     // Catch:{ all -> 0x0024 }
            goto L_0x002d
        L_0x0024:
            r3 = move-exception
            goto L_0x0045
        L_0x0026:
            r2.f24321g = r1     // Catch:{ all -> 0x0024 }
            java.util.ArrayDeque r0 = r2.f24320f     // Catch:{ all -> 0x0024 }
            r0.add(r3)     // Catch:{ all -> 0x0024 }
        L_0x002d:
            if (r4 == 0) goto L_0x0033
            x8.w r3 = r2.f24322h     // Catch:{ all -> 0x0024 }
            r3.f24309b = r1     // Catch:{ all -> 0x0024 }
        L_0x0033:
            boolean r3 = r2.h()     // Catch:{ all -> 0x0024 }
            r2.notifyAll()     // Catch:{ all -> 0x0024 }
            monitor-exit(r2)
            if (r3 != 0) goto L_0x0044
            x8.q r3 = r2.f24316b
            int r4 = r2.f24315a
            r3.n(r4)
        L_0x0044:
            return
        L_0x0045:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.y.i(q8.t, boolean):void");
    }

    public final void j(C1846b bVar) {
        synchronized (this) {
            if (f() == null) {
                this.f24325l = bVar;
                notifyAll();
            }
        }
    }

    public final void k() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
