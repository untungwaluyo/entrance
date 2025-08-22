package H2;

import E2.q;
import F2.b;
import G2.c;
import G2.f;
import G2.g;
import G2.h;
import I2.C0073e;
import I2.C0075g;
import I2.C0084p;
import I2.D;
import K2.d;
import S2.e;
import android.app.PendingIntent;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.SparseIntArray;
import c3.C0446a;
import com.google.android.gms.common.api.Status;
import d3.C0841a;
import f3.C0933j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import y1.C1867d;

public final class o implements g, h {

    /* renamed from: g  reason: collision with root package name */
    public final LinkedList f1934g = new LinkedList();

    /* renamed from: h  reason: collision with root package name */
    public final c f1935h;

    /* renamed from: i  reason: collision with root package name */
    public final C0029b f1936i;
    public final io.sentry.internal.debugmeta.c j;

    /* renamed from: k  reason: collision with root package name */
    public final HashSet f1937k = new HashSet();

    /* renamed from: l  reason: collision with root package name */
    public final HashMap f1938l = new HashMap();

    /* renamed from: m  reason: collision with root package name */
    public final int f1939m;

    /* renamed from: n  reason: collision with root package name */
    public final y f1940n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f1941o;

    /* renamed from: p  reason: collision with root package name */
    public final ArrayList f1942p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    public b f1943q = null;

    /* renamed from: r  reason: collision with root package name */
    public int f1944r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ e f1945s;

    public o(e eVar, f fVar) {
        this.f1945s = eVar;
        Looper looper = eVar.f1917n.getLooper();
        C.c a3 = fVar.a();
        C0075g gVar = new C0075g((Set) (u.f) a3.f463b, (String) a3.f464c, (String) a3.f465d);
        O3.b bVar = (O3.b) fVar.f1400c.f18995b;
        D.g(bVar);
        c c9 = bVar.c(fVar.f1398a, looper, gVar, fVar.f1401d, this, this);
        String str = fVar.f1399b;
        if (str != null && (c9 instanceof C0073e)) {
            ((C0073e) c9).f2492s = str;
        }
        if (str == null || !(c9 instanceof j)) {
            this.f1935h = c9;
            this.f1936i = fVar.f1402e;
            this.j = new io.sentry.internal.debugmeta.c(17);
            this.f1939m = fVar.f1403f;
            if (c9.m()) {
                Context context = eVar.f1909e;
                e eVar2 = eVar.f1917n;
                C.c a7 = fVar.a();
                this.f1940n = new y(context, eVar2, new C0075g((Set) (u.f) a7.f463b, (String) a7.f464c, (String) a7.f465d));
                return;
            }
            this.f1940n = null;
            return;
        }
        android.support.v4.media.session.h.w(c9);
        throw null;
    }

    public final void a(b bVar) {
        HashSet hashSet = this.f1937k;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else if (it.next() == null) {
            if (D.j(bVar, b.f1130e)) {
                this.f1935h.i();
            }
            throw null;
        } else {
            throw new ClassCastException();
        }
    }

    public final void b(Status status) {
        D.c(this.f1945s.f1917n);
        c(status, (RuntimeException) null, false);
    }

    public final void c(Status status, RuntimeException runtimeException, boolean z9) {
        boolean z10;
        D.c(this.f1945s.f1917n);
        boolean z11 = true;
        if (status != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (runtimeException != null) {
            z11 = false;
        }
        if (z10 != z11) {
            Iterator it = this.f1934g.iterator();
            while (it.hasNext()) {
                s sVar = (s) it.next();
                if (!z9 || sVar.f1954a == 2) {
                    if (status != null) {
                        sVar.c(status);
                    } else {
                        sVar.d(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    public final void d(int i6) {
        Looper myLooper = Looper.myLooper();
        e eVar = this.f1945s;
        if (myLooper == eVar.f1917n.getLooper()) {
            i(i6);
        } else {
            eVar.f1917n.post(new A3.f((Object) this, i6, 2));
        }
    }

    public final void e() {
        Looper myLooper = Looper.myLooper();
        e eVar = this.f1945s;
        if (myLooper == eVar.f1917n.getLooper()) {
            h();
        } else {
            eVar.f1917n.post(new E2.e((Object) this, 4));
        }
    }

    public final void f() {
        LinkedList linkedList = this.f1934g;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            s sVar = (s) arrayList.get(i6);
            if (this.f1935h.a()) {
                if (k(sVar)) {
                    linkedList.remove(sVar);
                }
                i6++;
            } else {
                return;
            }
        }
    }

    public final void g(b bVar) {
        o(bVar, (RuntimeException) null);
    }

    public final void h() {
        c cVar = this.f1935h;
        e eVar = this.f1945s;
        D.c(eVar.f1917n);
        this.f1943q = null;
        a(b.f1130e);
        if (this.f1941o) {
            e eVar2 = eVar.f1917n;
            C0029b bVar = this.f1936i;
            eVar2.removeMessages(11, bVar);
            eVar.f1917n.removeMessages(9, bVar);
            this.f1941o = false;
        }
        Iterator it = this.f1938l.values().iterator();
        while (it.hasNext()) {
            io.sentry.internal.debugmeta.c cVar2 = ((w) it.next()).f1967a;
            try {
                ((K5.h) ((q) cVar2.f18996c).f986b).q(cVar, new C0933j());
            } catch (DeadObjectException unused) {
                d(3);
                cVar.d("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException unused2) {
                it.remove();
            }
        }
        f();
        j();
    }

    public final void i(int i6) {
        e eVar = this.f1945s;
        D.c(eVar.f1917n);
        this.f1943q = null;
        this.f1941o = true;
        String j5 = this.f1935h.j();
        io.sentry.internal.debugmeta.c cVar = this.j;
        cVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i6 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i6 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (j5 != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(j5);
        }
        cVar.M(true, new Status(20, sb.toString(), (PendingIntent) null, (b) null));
        e eVar2 = eVar.f1917n;
        C0029b bVar = this.f1936i;
        eVar2.sendMessageDelayed(Message.obtain(eVar2, 9, bVar), 5000);
        e eVar3 = eVar.f1917n;
        eVar3.sendMessageDelayed(Message.obtain(eVar3, 11, bVar), 120000);
        ((SparseIntArray) eVar.f1911g.f18995b).clear();
        for (w wVar : this.f1938l.values()) {
            wVar.getClass();
        }
    }

    public final void j() {
        e eVar = this.f1945s;
        e eVar2 = eVar.f1917n;
        C0029b bVar = this.f1936i;
        eVar2.removeMessages(12, bVar);
        e eVar3 = eVar.f1917n;
        eVar3.sendMessageDelayed(eVar3.obtainMessage(12, bVar), eVar.f1905a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0088  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k(H2.s r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof H2.s
            java.lang.String r1 = "DeadObjectException thrown while running ApiCallRunner."
            r2 = 1
            if (r0 != 0) goto L_0x001d
            G2.c r0 = r14.f1935h
            boolean r3 = r0.m()
            io.sentry.internal.debugmeta.c r4 = r14.j
            r15.f(r4, r3)
            r15.e(r14)     // Catch:{ DeadObjectException -> 0x0016 }
            goto L_0x001c
        L_0x0016:
            r14.d(r2)
            r0.d(r1)
        L_0x001c:
            return r2
        L_0x001d:
            F2.d[] r0 = r15.b(r14)
            r3 = 0
            r4 = 0
            if (r0 == 0) goto L_0x006f
            int r5 = r0.length
            if (r5 != 0) goto L_0x0029
            goto L_0x006f
        L_0x0029:
            G2.c r5 = r14.f1935h
            F2.d[] r5 = r5.h()
            if (r5 != 0) goto L_0x0033
            F2.d[] r5 = new F2.d[r3]
        L_0x0033:
            u.e r6 = new u.e
            int r7 = r5.length
            r6.<init>(r7)
            r7 = 0
        L_0x003a:
            int r8 = r5.length
            if (r7 >= r8) goto L_0x004f
            r8 = r5[r7]
            java.lang.String r9 = r8.f1138a
            long r10 = r8.a()
            java.lang.Long r8 = java.lang.Long.valueOf(r10)
            r6.put(r9, r8)
            int r7 = r7 + 1
            goto L_0x003a
        L_0x004f:
            int r5 = r0.length
            r7 = 0
        L_0x0051:
            if (r7 >= r5) goto L_0x006f
            r8 = r0[r7]
            java.lang.String r9 = r8.f1138a
            java.lang.Object r9 = r6.get(r9)
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 == 0) goto L_0x0070
            long r9 = r9.longValue()
            long r11 = r8.a()
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 >= 0) goto L_0x006c
            goto L_0x0070
        L_0x006c:
            int r7 = r7 + 1
            goto L_0x0051
        L_0x006f:
            r8 = r4
        L_0x0070:
            if (r8 != 0) goto L_0x0088
            G2.c r0 = r14.f1935h
            boolean r3 = r0.m()
            io.sentry.internal.debugmeta.c r4 = r14.j
            r15.f(r4, r3)
            r15.e(r14)     // Catch:{ DeadObjectException -> 0x0081 }
            goto L_0x0087
        L_0x0081:
            r14.d(r2)
            r0.d(r1)
        L_0x0087:
            return r2
        L_0x0088:
            G2.c r0 = r14.f1935h
            r0.getClass()
            H2.e r0 = r14.f1945s
            boolean r0 = r0.f1918o
            if (r0 == 0) goto L_0x00fb
            boolean r0 = r15.a(r14)
            if (r0 == 0) goto L_0x00fb
            H2.b r15 = r14.f1936i
            H2.p r0 = new H2.p
            r0.<init>(r15, r8)
            java.util.ArrayList r15 = r14.f1942p
            int r15 = r15.indexOf(r0)
            r1 = 5000(0x1388, double:2.4703E-320)
            r5 = 15
            if (r15 < 0) goto L_0x00c7
            java.util.ArrayList r0 = r14.f1942p
            java.lang.Object r15 = r0.get(r15)
            H2.p r15 = (H2.p) r15
            H2.e r0 = r14.f1945s
            S2.e r0 = r0.f1917n
            r0.removeMessages(r5, r15)
            H2.e r0 = r14.f1945s
            S2.e r0 = r0.f1917n
            android.os.Message r15 = android.os.Message.obtain(r0, r5, r15)
            r0.sendMessageDelayed(r15, r1)
            goto L_0x00fa
        L_0x00c7:
            java.util.ArrayList r15 = r14.f1942p
            r15.add(r0)
            H2.e r15 = r14.f1945s
            S2.e r15 = r15.f1917n
            android.os.Message r5 = android.os.Message.obtain(r15, r5, r0)
            r15.sendMessageDelayed(r5, r1)
            H2.e r15 = r14.f1945s
            S2.e r15 = r15.f1917n
            r1 = 16
            android.os.Message r0 = android.os.Message.obtain(r15, r1, r0)
            r1 = 120000(0x1d4c0, double:5.9288E-319)
            r15.sendMessageDelayed(r0, r1)
            F2.b r15 = new F2.b
            r0 = 2
            r15.<init>(r0, r4)
            boolean r0 = r14.l(r15)
            if (r0 != 0) goto L_0x00fa
            H2.e r0 = r14.f1945s
            int r1 = r14.f1939m
            r0.c(r15, r1)
        L_0x00fa:
            return r3
        L_0x00fb:
            G2.k r0 = new G2.k
            r0.<init>(r8)
            r15.d(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: H2.o.k(H2.s):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0045, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004a, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean l(F2.b r7) {
        /*
            r6 = this;
            java.lang.Object r0 = H2.e.f1903r
            monitor-enter(r0)
            H2.e r1 = r6.f1945s     // Catch:{ all -> 0x0047 }
            H2.l r2 = r1.f1914k     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x0049
            u.f r1 = r1.f1915l     // Catch:{ all -> 0x0047 }
            H2.b r2 = r6.f1936i     // Catch:{ all -> 0x0047 }
            boolean r1 = r1.contains(r2)     // Catch:{ all -> 0x0047 }
            if (r1 == 0) goto L_0x0049
            H2.e r1 = r6.f1945s     // Catch:{ all -> 0x0047 }
            H2.l r1 = r1.f1914k     // Catch:{ all -> 0x0047 }
            int r2 = r6.f1939m     // Catch:{ all -> 0x0047 }
            r1.getClass()     // Catch:{ all -> 0x0047 }
            H2.B r3 = new H2.B     // Catch:{ all -> 0x0047 }
            r3.<init>(r7, r2)     // Catch:{ all -> 0x0047 }
        L_0x0021:
            java.util.concurrent.atomic.AtomicReference r7 = r1.f1926c     // Catch:{ all -> 0x0047 }
        L_0x0023:
            r2 = 0
            boolean r2 = r7.compareAndSet(r2, r3)     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x0038
            S2.e r7 = r1.f1927d     // Catch:{ all -> 0x0047 }
            U3.a r2 = new U3.a     // Catch:{ all -> 0x0047 }
            r4 = 8
            r5 = 0
            r2.<init>(r4, r1, r3, r5)     // Catch:{ all -> 0x0047 }
            r7.post(r2)     // Catch:{ all -> 0x0047 }
            goto L_0x0044
        L_0x0038:
            java.lang.Object r2 = r7.get()     // Catch:{ all -> 0x0047 }
            if (r2 == 0) goto L_0x0023
            java.lang.Object r7 = r7.get()     // Catch:{ all -> 0x0047 }
            if (r7 == 0) goto L_0x0021
        L_0x0044:
            monitor-exit(r0)     // Catch:{ all -> 0x0047 }
            r7 = 1
            return r7
        L_0x0047:
            r7 = move-exception
            goto L_0x004c
        L_0x0049:
            monitor-exit(r0)     // Catch:{ all -> 0x0047 }
            r7 = 0
            return r7
        L_0x004c:
            monitor-exit(r0)     // Catch:{ all -> 0x0047 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: H2.o.l(F2.b):boolean");
    }

    public final void m() {
        e eVar = this.f1945s;
        D.c(eVar.f1917n);
        c cVar = this.f1935h;
        if (!cVar.a() && !cVar.g()) {
            try {
                io.sentry.internal.debugmeta.c cVar2 = eVar.f1911g;
                Context context = eVar.f1909e;
                cVar2.getClass();
                D.g(context);
                int f9 = cVar.f();
                SparseIntArray sparseIntArray = (SparseIntArray) cVar2.f18995b;
                int i6 = sparseIntArray.get(f9, -1);
                if (i6 == -1) {
                    i6 = 0;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= sparseIntArray.size()) {
                            i6 = -1;
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i9);
                        if (keyAt > f9 && sparseIntArray.get(keyAt) == 0) {
                            break;
                        }
                        i9++;
                    }
                    if (i6 == -1) {
                        i6 = ((F2.e) cVar2.f18996c).b(context, f9);
                    }
                    sparseIntArray.put(f9, i6);
                }
                if (i6 != 0) {
                    b bVar = new b(i6, (PendingIntent) null);
                    bVar.toString();
                    o(bVar, (RuntimeException) null);
                    return;
                }
                q qVar = new q(eVar, cVar, this.f1936i);
                if (cVar.m()) {
                    y yVar = this.f1940n;
                    D.g(yVar);
                    C0841a aVar = yVar.f1975m;
                    if (aVar != null) {
                        aVar.k();
                    }
                    Integer valueOf = Integer.valueOf(System.identityHashCode(yVar));
                    C0075g gVar = yVar.f1974l;
                    gVar.f2504f = valueOf;
                    e eVar2 = yVar.f1972i;
                    Looper looper = eVar2.getLooper();
                    yVar.f1975m = (C0841a) yVar.j.c(yVar.f1971h, looper, gVar, (C0446a) gVar.f2503e, yVar, yVar);
                    yVar.f1976n = qVar;
                    Set set = yVar.f1973k;
                    if (set == null || set.isEmpty()) {
                        eVar2.post(new E2.e((Object) yVar, 6));
                    } else {
                        C0841a aVar2 = yVar.f1975m;
                        aVar2.getClass();
                        aVar2.l(new C0084p(aVar2));
                    }
                }
                try {
                    cVar.l(qVar);
                } catch (SecurityException e9) {
                    o(new b(10), e9);
                }
            } catch (IllegalStateException e10) {
                o(new b(10), e10);
            }
        }
    }

    public final void n(s sVar) {
        D.c(this.f1945s.f1917n);
        boolean a3 = this.f1935h.a();
        LinkedList linkedList = this.f1934g;
        if (!a3) {
            linkedList.add(sVar);
            b bVar = this.f1943q;
            if (bVar == null || bVar.f1132b == 0 || bVar.f1133c == null) {
                m();
            } else {
                o(bVar, (RuntimeException) null);
            }
        } else if (k(sVar)) {
            j();
        } else {
            linkedList.add(sVar);
        }
    }

    public final void o(b bVar, RuntimeException runtimeException) {
        C0841a aVar;
        D.c(this.f1945s.f1917n);
        y yVar = this.f1940n;
        if (!(yVar == null || (aVar = yVar.f1975m) == null)) {
            aVar.k();
        }
        D.c(this.f1945s.f1917n);
        this.f1943q = null;
        ((SparseIntArray) this.f1945s.f1911g.f18995b).clear();
        a(bVar);
        if ((this.f1935h instanceof d) && bVar.f1132b != 24) {
            e eVar = this.f1945s;
            eVar.f1906b = true;
            e eVar2 = eVar.f1917n;
            eVar2.sendMessageDelayed(eVar2.obtainMessage(19), 300000);
        }
        if (bVar.f1132b == 4) {
            b(e.f1902q);
        } else if (this.f1934g.isEmpty()) {
            this.f1943q = bVar;
        } else if (runtimeException != null) {
            D.c(this.f1945s.f1917n);
            c((Status) null, runtimeException, false);
        } else if (this.f1945s.f1918o) {
            c(e.d(this.f1936i, bVar), (RuntimeException) null, true);
            if (!this.f1934g.isEmpty() && !l(bVar) && !this.f1945s.c(bVar, this.f1939m)) {
                if (bVar.f1132b == 18) {
                    this.f1941o = true;
                }
                if (this.f1941o) {
                    e eVar3 = this.f1945s;
                    C0029b bVar2 = this.f1936i;
                    e eVar4 = eVar3.f1917n;
                    eVar4.sendMessageDelayed(Message.obtain(eVar4, 9, bVar2), 5000);
                    return;
                }
                b(e.d(this.f1936i, bVar));
            }
        } else {
            b(e.d(this.f1936i, bVar));
        }
    }

    public final void p(b bVar) {
        D.c(this.f1945s.f1917n);
        c cVar = this.f1935h;
        String name = cVar.getClass().getName();
        String valueOf = String.valueOf(bVar);
        cVar.d("onSignInFailed for " + name + " with " + valueOf);
        o(bVar, (RuntimeException) null);
    }

    public final void q() {
        D.c(this.f1945s.f1917n);
        Status status = e.f1901p;
        b(status);
        this.j.M(false, status);
        for (g zVar : (g[]) this.f1938l.keySet().toArray(new g[0])) {
            n(new z(zVar, new C0933j()));
        }
        a(new b(4));
        c cVar = this.f1935h;
        if (cVar.a()) {
            cVar.b(new C1867d(this, 6));
        }
    }
}
