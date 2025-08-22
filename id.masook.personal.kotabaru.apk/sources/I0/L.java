package I0;

import H0.J;
import H7.f;
import I7.s;
import I7.t;
import I7.u;
import L7.d;
import L7.i;
import N0.b;
import S0.a;
import S0.e;
import V7.p;
import android.os.Looper;
import com.google.android.gms.internal.measurement.C0540e2;
import f8.C0964u;
import io.sentry.internal.debugmeta.c;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import k8.C1377d;
import kotlin.jvm.internal.k;
import v7.C1806a;

public abstract class L {

    /* renamed from: a  reason: collision with root package name */
    public C1377d f2199a;

    /* renamed from: b  reason: collision with root package name */
    public i f2200b;

    /* renamed from: c  reason: collision with root package name */
    public Executor f2201c;

    /* renamed from: d  reason: collision with root package name */
    public Y f2202d;

    /* renamed from: e  reason: collision with root package name */
    public G f2203e;

    /* renamed from: f  reason: collision with root package name */
    public C0057n f2204f;

    /* renamed from: g  reason: collision with root package name */
    public final c f2205g = new c(new C0055l(0, this, L.class, "onClosed", "onClosed()V", 0, 1));

    /* renamed from: h  reason: collision with root package name */
    public boolean f2206h;

    /* renamed from: i  reason: collision with root package name */
    public b f2207i;
    public final ThreadLocal j = new ThreadLocal();

    /* renamed from: k  reason: collision with root package name */
    public final LinkedHashMap f2208k = new LinkedHashMap();

    /* renamed from: l  reason: collision with root package name */
    public boolean f2209l = true;

    public final void a() {
        boolean z9;
        if (!this.f2206h) {
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9) {
                throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
            }
        }
    }

    public final void b() {
        if (n() && !o() && this.j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public final void c() {
        a();
        b bVar = this.f2207i;
        if (bVar == null) {
            p();
            return;
        }
        try {
            k.f(bVar.c(), "it");
            p();
        } finally {
            bVar.a();
        }
    }

    public abstract C0057n d();

    public J e() {
        throw new f(0);
    }

    public e f(C0044a aVar) {
        k.f(aVar, "config");
        throw new f(0);
    }

    public final void g() {
        b bVar = this.f2207i;
        if (bVar == null) {
            k().i0().H();
            if (!o()) {
                C0057n j5 = j();
                j5.f2348c.e(j5.f2352g, j5.f2353h);
                return;
            }
            return;
        }
        bVar.b(new H(this, 0));
    }

    public List h(LinkedHashMap linkedHashMap) {
        return s.f2836a;
    }

    public final C0964u i() {
        C1377d dVar = this.f2199a;
        if (dVar != null) {
            return dVar;
        }
        k.m("coroutineScope");
        throw null;
    }

    public final C0057n j() {
        C0057n nVar = this.f2204f;
        if (nVar != null) {
            return nVar;
        }
        k.m("internalTracker");
        throw null;
    }

    public final e k() {
        G g5 = this.f2203e;
        if (g5 != null) {
            e c9 = g5.c();
            if (c9 != null) {
                return c9;
            }
            throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        }
        k.m("connectionManager");
        throw null;
    }

    public Set l() {
        return u.f2838a;
    }

    public Map m() {
        return t.f2837a;
    }

    public final boolean n() {
        G g5 = this.f2203e;
        if (g5 == null) {
            k.m("connectionManager");
            throw null;
        } else if (g5.c() != null) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean o() {
        if (!r() || !k().i0().T()) {
            return false;
        }
        return true;
    }

    public final void p() {
        a();
        a i02 = k().i0();
        if (!i02.T()) {
            C1806a.l(new C0056m(j(), (d) null));
        }
        if (i02.Y()) {
            i02.d0();
        } else {
            i02.I();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0094, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0095, code lost:
        android.support.v4.media.session.i.i(r2, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0098, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(R0.a r7) {
        /*
            r6 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.k.f(r7, r0)
            I0.n r0 = r6.j()
            I0.q0 r1 = r0.f2348c
            r1.getClass()
            java.lang.String r2 = "PRAGMA query_only"
            R0.c r2 = r7.C(r2)
            r2.e0()     // Catch:{ all -> 0x0092 }
            boolean r3 = r2.Z()     // Catch:{ all -> 0x0092 }
            r4 = 0
            android.support.v4.media.session.i.i(r2, r4)
            r2 = 1
            if (r3 != 0) goto L_0x005c
            java.lang.String r3 = "PRAGMA temp_store = MEMORY"
            com.google.android.gms.internal.measurement.A1.h(r7, r3)
            java.lang.String r3 = "PRAGMA recursive_triggers = 1"
            com.google.android.gms.internal.measurement.A1.h(r7, r3)
            java.lang.String r3 = "DROP TABLE IF EXISTS room_table_modification_log"
            com.google.android.gms.internal.measurement.A1.h(r7, r3)
            boolean r3 = r1.f2386d
            if (r3 == 0) goto L_0x003b
            java.lang.String r3 = "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)"
            com.google.android.gms.internal.measurement.A1.h(r7, r3)
            goto L_0x0048
        L_0x003b:
            java.lang.String r3 = "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)"
            java.lang.String r4 = "TEMP"
            java.lang.String r5 = ""
            java.lang.String r3 = d8.s.y(r3, r4, r5)
            com.google.android.gms.internal.measurement.A1.h(r7, r3)
        L_0x0048:
            E1.c r7 = r1.f2390h
            java.lang.Object r1 = r7.f908d
            java.util.concurrent.locks.ReentrantLock r1 = (java.util.concurrent.locks.ReentrantLock) r1
            r1.lock()
            r7.f907c = r2     // Catch:{ all -> 0x0057 }
            r1.unlock()
            goto L_0x005c
        L_0x0057:
            r7 = move-exception
            r1.unlock()
            throw r7
        L_0x005c:
            java.lang.Object r7 = r0.f2356l
            monitor-enter(r7)
            I0.v r1 = r0.f2355k     // Catch:{ all -> 0x008c }
            if (r1 == 0) goto L_0x008e
            android.content.Intent r0 = r0.j     // Catch:{ all -> 0x008c }
            if (r0 == 0) goto L_0x0084
            java.util.concurrent.atomic.AtomicBoolean r3 = r1.f2407e     // Catch:{ all -> 0x008c }
            r4 = 0
            boolean r3 = r3.compareAndSet(r2, r4)     // Catch:{ all -> 0x008c }
            if (r3 == 0) goto L_0x008e
            I0.u r3 = r1.f2412k     // Catch:{ all -> 0x008c }
            android.content.Context r4 = r1.f2405c     // Catch:{ all -> 0x008c }
            r4.bindService(r0, r3, r2)     // Catch:{ all -> 0x008c }
            I0.n r0 = r1.f2404b     // Catch:{ all -> 0x008c }
            java.lang.String r2 = "observer"
            I0.t r1 = r1.f2411i     // Catch:{ all -> 0x008c }
            kotlin.jvm.internal.k.f(r1, r2)     // Catch:{ all -> 0x008c }
            r0.a(r1)     // Catch:{ all -> 0x008c }
            goto L_0x008e
        L_0x0084:
            java.lang.String r0 = "Required value was null."
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ all -> 0x008c }
            r1.<init>(r0)     // Catch:{ all -> 0x008c }
            throw r1     // Catch:{ all -> 0x008c }
        L_0x008c:
            r0 = move-exception
            goto L_0x0090
        L_0x008e:
            monitor-exit(r7)
            return
        L_0x0090:
            monitor-exit(r7)
            throw r0
        L_0x0092:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0094 }
        L_0x0094:
            r0 = move-exception
            android.support.v4.media.session.i.i(r2, r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.L.q(R0.a):void");
    }

    public final boolean r() {
        G g5 = this.f2203e;
        if (g5 != null) {
            a aVar = g5.f2172g;
            if (aVar != null) {
                return aVar.isOpen();
            }
            return false;
        }
        k.m("connectionManager");
        throw null;
    }

    public final Object s(V7.a aVar) {
        if (!n()) {
            return C0540e2.x(this, false, true, new G6.c(aVar, 5));
        }
        c();
        try {
            Object invoke = aVar.invoke();
            t();
            return invoke;
        } finally {
            g();
        }
    }

    public final void t() {
        k().i0().b0();
    }

    public final Object u(boolean z9, p pVar, N7.c cVar) {
        G g5 = this.f2203e;
        if (g5 != null) {
            return g5.f2171f.z(z9, pVar, cVar);
        }
        k.m("connectionManager");
        throw null;
    }
}
