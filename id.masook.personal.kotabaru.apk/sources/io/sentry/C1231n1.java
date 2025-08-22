package io.sentry;

import c1.K;
import com.bumptech.glide.c;
import g6.V;
import io.sentry.protocol.C1238a;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.E;
import io.sentry.protocol.n;
import io.sentry.protocol.t;
import io.sentry.util.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

/* renamed from: io.sentry.n1  reason: case insensitive filesystem */
public final class C1231n1 implements V {

    /* renamed from: a  reason: collision with root package name */
    public C1207g0 f19034a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f19035b = new WeakReference((Object) null);

    /* renamed from: c  reason: collision with root package name */
    public E f19036c;

    /* renamed from: d  reason: collision with root package name */
    public String f19037d;

    /* renamed from: e  reason: collision with root package name */
    public n f19038e;

    /* renamed from: f  reason: collision with root package name */
    public final ArrayList f19039f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    public volatile B2 f19040g;

    /* renamed from: h  reason: collision with root package name */
    public final ConcurrentHashMap f19041h = new ConcurrentHashMap();

    /* renamed from: i  reason: collision with root package name */
    public final ConcurrentHashMap f19042i = new ConcurrentHashMap();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    /* renamed from: k  reason: collision with root package name */
    public volatile m2 f19043k;

    /* renamed from: l  reason: collision with root package name */
    public volatile v2 f19044l;

    /* renamed from: m  reason: collision with root package name */
    public final a f19045m = new ReentrantLock();

    /* renamed from: n  reason: collision with root package name */
    public final a f19046n = new ReentrantLock();

    /* renamed from: o  reason: collision with root package name */
    public final a f19047o = new ReentrantLock();

    /* renamed from: p  reason: collision with root package name */
    public final C1240c f19048p = new C1240c();

    /* renamed from: q  reason: collision with root package name */
    public final CopyOnWriteArrayList f19049q = new CopyOnWriteArrayList();

    /* renamed from: r  reason: collision with root package name */
    public V f19050r;

    /* renamed from: s  reason: collision with root package name */
    public t f19051s = t.f19249b;

    /* renamed from: t  reason: collision with root package name */
    public Z f19052t = N0.f18128a;

    /* renamed from: u  reason: collision with root package name */
    public final Map f19053u = Collections.synchronizedMap(new WeakHashMap());

    /* JADX WARNING: type inference failed for: r0v5, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r0v6, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r0v7, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public C1231n1(m2 m2Var) {
        u0.y(m2Var, "SentryOptions is required.");
        this.f19043k = m2Var;
        this.f19040g = H(this.f19043k.getMaxBreadcrumbs());
        this.f19050r = new V(4);
    }

    public static B2 H(int i6) {
        if (i6 > 0) {
            return new B2(new C1206g(i6));
        }
        return new B2(new C1262w());
    }

    public final v2 A(C1225l1 l1Var) {
        v2 v2Var;
        C1245q a3 = this.f19045m.a();
        try {
            l1Var.a(this.f19044l);
            if (this.f19044l != null) {
                v2Var = this.f19044l.clone();
            } else {
                v2Var = null;
            }
            a3.close();
            return v2Var;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void B(V v9) {
        this.f19050r = v9;
        x2 x2Var = new x2((t) v9.f16482b, (z2) v9.f16483c, "default", (z2) null);
        x2Var.f19550i = "auto";
        for (W d9 : this.f19043k.getScopeObservers()) {
            d9.d(x2Var, this);
        }
    }

    public final CopyOnWriteArrayList C() {
        return c.s(this.j);
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [io.sentry.protocol.a, java.lang.Object] */
    public final void D(String str) {
        this.f19037d = str;
        C1240c cVar = this.f19048p;
        C1238a d9 = cVar.d();
        C1238a aVar = d9;
        if (d9 == null) {
            ? obj = new Object();
            cVar.l(obj);
            aVar = obj;
        }
        if (str == null) {
            aVar.f19124i = null;
        } else {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(str);
            aVar.f19124i = arrayList;
        }
        for (W e9 : this.f19043k.getScopeObservers()) {
            e9.e(cVar);
        }
    }

    public final String E() {
        C1207g0 g0Var = this.f19034a;
        if (g0Var != null) {
            return g0Var.getName();
        }
        return null;
    }

    public final Z F() {
        return this.f19052t;
    }

    public final ConcurrentHashMap G() {
        return K.s(this.f19041h);
    }

    public final void a(E e9) {
        this.f19036c = e9;
        for (W a3 : this.f19043k.getScopeObservers()) {
            a3.a(e9);
        }
    }

    public final C1207g0 b() {
        return this.f19034a;
    }

    public final void c(C1198e eVar, F f9) {
        if (eVar != null) {
            if (f9 == null) {
                new F();
            }
            this.f19043k.getBeforeBreadcrumb();
            this.f19040g.add(eVar);
            for (W next : this.f19043k.getScopeObservers()) {
                next.c(eVar);
                next.f(this.f19040g);
            }
        }
    }

    public final void clear() {
        this.f19036c = null;
        this.f19038e = null;
        this.f19037d = null;
        this.f19039f.clear();
        this.f19040g.clear();
        for (W f9 : this.f19043k.getScopeObservers()) {
            f9.f(this.f19040g);
        }
        this.f19041h.clear();
        this.f19042i.clear();
        this.j.clear();
        k();
        this.f19049q.clear();
    }

    public final Object clone() {
        return new C1231n1(this);
    }

    public final v2 d() {
        C1245q a3 = this.f19045m.a();
        try {
            v2 v2Var = null;
            if (this.f19044l != null) {
                v2 v2Var2 = this.f19044l;
                v2Var2.getClass();
                v2Var2.b(u0.f());
                this.f19043k.getContinuousProfiler().o();
                v2 a7 = this.f19044l.clone();
                this.f19044l = null;
                v2Var = a7;
            }
            a3.close();
            return v2Var;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    /* JADX WARNING: type inference failed for: r4v4, types: [io.sentry.v2] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.sentry.C1219j1 e() {
        /*
            r20 = this;
            r1 = r20
            io.sentry.util.a r0 = r1.f19045m
            io.sentry.q r2 = r0.a()
            io.sentry.v2 r0 = r1.f19044l     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0025
            io.sentry.v2 r0 = r1.f19044l     // Catch:{ all -> 0x0022 }
            r0.getClass()     // Catch:{ all -> 0x0022 }
            java.util.Date r3 = k4.u0.f()     // Catch:{ all -> 0x0022 }
            r0.b(r3)     // Catch:{ all -> 0x0022 }
            io.sentry.m2 r0 = r1.f19043k     // Catch:{ all -> 0x0022 }
            io.sentry.N r0 = r0.getContinuousProfiler()     // Catch:{ all -> 0x0022 }
            r0.o()     // Catch:{ all -> 0x0022 }
            goto L_0x0025
        L_0x0022:
            r0 = move-exception
            r3 = r0
            goto L_0x0092
        L_0x0025:
            io.sentry.v2 r0 = r1.f19044l     // Catch:{ all -> 0x0022 }
            io.sentry.m2 r3 = r1.f19043k     // Catch:{ all -> 0x0022 }
            java.lang.String r3 = r3.getRelease()     // Catch:{ all -> 0x0022 }
            r4 = 0
            if (r3 == 0) goto L_0x007e
            io.sentry.v2 r3 = new io.sentry.v2     // Catch:{ all -> 0x0022 }
            io.sentry.m2 r5 = r1.f19043k     // Catch:{ all -> 0x0022 }
            java.lang.String r10 = r5.getDistinctId()     // Catch:{ all -> 0x0022 }
            io.sentry.protocol.E r5 = r1.f19036c     // Catch:{ all -> 0x0022 }
            io.sentry.m2 r6 = r1.f19043k     // Catch:{ all -> 0x0022 }
            java.lang.String r17 = r6.getEnvironment()     // Catch:{ all -> 0x0022 }
            io.sentry.m2 r6 = r1.f19043k     // Catch:{ all -> 0x0022 }
            java.lang.String r18 = r6.getRelease()     // Catch:{ all -> 0x0022 }
            io.sentry.u2 r6 = io.sentry.u2.Ok     // Catch:{ all -> 0x0022 }
            java.util.Date r7 = k4.u0.f()     // Catch:{ all -> 0x0022 }
            java.util.Date r8 = k4.u0.f()     // Catch:{ all -> 0x0022 }
            java.lang.String r11 = w.C1807a.m()     // Catch:{ all -> 0x0022 }
            java.lang.Boolean r12 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0022 }
            if (r5 == 0) goto L_0x005c
            java.lang.String r5 = r5.f19097d     // Catch:{ all -> 0x0022 }
            r15 = r5
            goto L_0x005d
        L_0x005c:
            r15 = r4
        L_0x005d:
            r19 = 0
            r9 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0022 }
            r1.f19044l = r3     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0070
            io.sentry.v2 r4 = r0.clone()     // Catch:{ all -> 0x0022 }
        L_0x0070:
            io.sentry.j1 r0 = new io.sentry.j1     // Catch:{ all -> 0x0022 }
            io.sentry.v2 r3 = r1.f19044l     // Catch:{ all -> 0x0022 }
            io.sentry.v2 r3 = r3.clone()     // Catch:{ all -> 0x0022 }
            r5 = 1
            r0.<init>((java.lang.Object) r3, (java.lang.Object) r4, (int) r5)     // Catch:{ all -> 0x0022 }
            r4 = r0
            goto L_0x008e
        L_0x007e:
            io.sentry.m2 r0 = r1.f19043k     // Catch:{ all -> 0x0022 }
            io.sentry.ILogger r0 = r0.getLogger()     // Catch:{ all -> 0x0022 }
            io.sentry.S1 r3 = io.sentry.S1.WARNING     // Catch:{ all -> 0x0022 }
            java.lang.String r5 = "Release is not set on SentryOptions. Session could not be started"
            r6 = 0
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch:{ all -> 0x0022 }
            r0.h(r3, r5, r6)     // Catch:{ all -> 0x0022 }
        L_0x008e:
            r2.close()
            return r4
        L_0x0092:
            r2.close()     // Catch:{ all -> 0x0096 }
            goto L_0x009b
        L_0x0096:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)
        L_0x009b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C1231n1.e():io.sentry.j1");
    }

    public final n f() {
        return this.f19038e;
    }

    public final void g(t tVar) {
        this.f19051s = tVar;
        for (W g5 : this.f19043k.getScopeObservers()) {
            g5.g(tVar);
        }
    }

    public final Map getExtras() {
        return this.f19042i;
    }

    public final m2 h() {
        return this.f19043k;
    }

    public final List i() {
        return this.j;
    }

    public final CopyOnWriteArrayList j() {
        return new CopyOnWriteArrayList(this.f19049q);
    }

    public final void k() {
        C1245q a3 = this.f19046n.a();
        try {
            this.f19034a = null;
            a3.close();
            for (W next : this.f19043k.getScopeObservers()) {
                next.b((String) null);
                next.d((x2) null, this);
            }
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final C1240c l() {
        return this.f19048p;
    }

    public final V m(C1222k1 k1Var) {
        C1245q a3 = this.f19047o.a();
        try {
            k1Var.a(this.f19050r);
            V v9 = new V(this.f19050r);
            a3.close();
            return v9;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final String n() {
        return this.f19037d;
    }

    public final C1199e0 o() {
        C1199e0 a3;
        C1199e0 e0Var = (C1199e0) this.f19035b.get();
        if (e0Var != null) {
            return e0Var;
        }
        C1207g0 g0Var = this.f19034a;
        if (g0Var == null || (a3 = g0Var.a()) == null) {
            return g0Var;
        }
        return a3;
    }

    public final void p(C1228m1 m1Var) {
        C1245q a3 = this.f19046n.a();
        try {
            m1Var.d(this.f19034a);
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void q(t tVar) {
    }

    public final V r() {
        return new C1231n1(this);
    }

    public final void s(C1207g0 g0Var) {
        C1245q a3 = this.f19046n.a();
        try {
            this.f19034a = g0Var;
            for (W next : this.f19043k.getScopeObservers()) {
                if (g0Var != null) {
                    next.b(g0Var.getName());
                    next.d(g0Var.k(), this);
                } else {
                    next.b((String) null);
                    next.d((x2) null, this);
                }
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final List t() {
        return this.f19039f;
    }

    public final v2 u() {
        return this.f19044l;
    }

    public final Queue v() {
        return this.f19040g;
    }

    public final E w() {
        return this.f19036c;
    }

    public final S1 x() {
        return null;
    }

    public final t y() {
        return this.f19051s;
    }

    public final V z() {
        return this.f19050r;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r0v6, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r0v7, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r1v11, types: [java.lang.Object, io.sentry.protocol.n] */
    /* JADX WARNING: type inference failed for: r2v30, types: [io.sentry.protocol.E, java.lang.Object] */
    public C1231n1(C1231n1 n1Var) {
        E e9;
        n nVar = null;
        this.f19034a = n1Var.f19034a;
        this.f19044l = n1Var.f19044l;
        this.f19043k = n1Var.f19043k;
        this.f19052t = n1Var.f19052t;
        E e10 = n1Var.f19036c;
        if (e10 != null) {
            ? obj = new Object();
            obj.f19094a = e10.f19094a;
            obj.f19096c = e10.f19096c;
            obj.f19095b = e10.f19095b;
            obj.f19097d = e10.f19097d;
            obj.f19098e = e10.f19098e;
            obj.f19099f = e10.f19099f;
            obj.f19100g = K.s(e10.f19100g);
            obj.f19101h = K.s(e10.f19101h);
            e9 = obj;
        } else {
            e9 = null;
        }
        this.f19036c = e9;
        this.f19037d = n1Var.f19037d;
        this.f19051s = n1Var.f19051s;
        n nVar2 = n1Var.f19038e;
        if (nVar2 != null) {
            ? obj2 = new Object();
            obj2.f19215a = nVar2.f19215a;
            obj2.f19219e = nVar2.f19219e;
            obj2.f19216b = nVar2.f19216b;
            obj2.f19217c = nVar2.f19217c;
            obj2.f19220f = K.s(nVar2.f19220f);
            obj2.f19221g = K.s(nVar2.f19221g);
            obj2.f19223i = K.s(nVar2.f19223i);
            obj2.f19225l = K.s(nVar2.f19225l);
            obj2.f19218d = nVar2.f19218d;
            obj2.j = nVar2.j;
            obj2.f19222h = nVar2.f19222h;
            obj2.f19224k = nVar2.f19224k;
            nVar = obj2;
        }
        this.f19038e = nVar;
        this.f19039f = new ArrayList(n1Var.f19039f);
        this.j = new CopyOnWriteArrayList(n1Var.j);
        C1198e[] eVarArr = (C1198e[]) n1Var.f19040g.toArray(new C1198e[0]);
        B2 H8 = H(n1Var.f19043k.getMaxBreadcrumbs());
        for (C1198e eVar : eVarArr) {
            H8.add(new C1198e(eVar));
        }
        this.f19040g = H8;
        ConcurrentHashMap concurrentHashMap = n1Var.f19041h;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (entry != null) {
                concurrentHashMap2.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        this.f19041h = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = n1Var.f19042i;
        ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
        for (Map.Entry entry2 : concurrentHashMap3.entrySet()) {
            if (entry2 != null) {
                concurrentHashMap4.put((String) entry2.getKey(), entry2.getValue());
            }
        }
        this.f19042i = concurrentHashMap4;
        this.f19048p = new C1240c(n1Var.f19048p);
        this.f19049q = new CopyOnWriteArrayList(n1Var.f19049q);
        this.f19050r = new V(n1Var.f19050r);
    }
}
