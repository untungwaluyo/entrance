package io.sentry;

import E1.c;
import io.sentry.protocol.C;
import io.sentry.protocol.C1240c;
import io.sentry.protocol.t;
import io.sentry.util.a;
import java.util.ListIterator;
import java.util.Timer;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

public final class t2 implements C1207g0 {

    /* renamed from: a  reason: collision with root package name */
    public final t f19397a = new t();

    /* renamed from: b  reason: collision with root package name */
    public final w2 f19398b;

    /* renamed from: c  reason: collision with root package name */
    public final CopyOnWriteArrayList f19399c = new CopyOnWriteArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final C1252s1 f19400d;

    /* renamed from: e  reason: collision with root package name */
    public final String f19401e;

    /* renamed from: f  reason: collision with root package name */
    public s2 f19402f = s2.f19385c;

    /* renamed from: g  reason: collision with root package name */
    public volatile r2 f19403g;

    /* renamed from: h  reason: collision with root package name */
    public volatile r2 f19404h;

    /* renamed from: i  reason: collision with root package name */
    public volatile Timer f19405i = null;
    public final a j;

    /* renamed from: k  reason: collision with root package name */
    public final a f19406k;

    /* renamed from: l  reason: collision with root package name */
    public final AtomicBoolean f19407l;

    /* renamed from: m  reason: collision with root package name */
    public final AtomicBoolean f19408m;

    /* renamed from: n  reason: collision with root package name */
    public final C f19409n;

    /* renamed from: o  reason: collision with root package name */
    public final C1224l0 f19410o;

    /* renamed from: p  reason: collision with root package name */
    public final C1240c f19411p;

    /* renamed from: q  reason: collision with root package name */
    public final C1220k f19412q;

    /* renamed from: r  reason: collision with root package name */
    public final F2 f19413r;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r2v0, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public t2(E2 e22, C1252s1 s1Var, F2 f22, C1220k kVar) {
        ? reentrantLock = new ReentrantLock();
        this.j = reentrantLock;
        this.f19406k = new ReentrantLock();
        this.f19407l = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f19408m = atomicBoolean;
        C1240c cVar = new C1240c();
        this.f19411p = cVar;
        w2 w2Var = new w2(e22, this, s1Var, f22);
        this.f19398b = w2Var;
        this.f19401e = e22.f18041n;
        this.f19410o = e22.f19552l;
        this.f19400d = s1Var;
        this.f19412q = kVar;
        this.f19409n = e22.f18042o;
        this.f19413r = f22;
        y(w2Var);
        t r7 = s1Var.h().getContinuousProfiler().r();
        if (!r7.equals(t.f19249b) && Boolean.TRUE.equals(w2Var.v())) {
            cVar.j(new C1188b1(r7), "profile");
        }
        if (kVar != null) {
            kVar.b(this);
        }
        if (f22.f18054h != null || f22.f18055i != null) {
            boolean z9 = true;
            this.f19405i = new Timer(true);
            Long l5 = f22.f18055i;
            if (l5 != null) {
                C1245q a3 = reentrantLock.a();
                try {
                    if (this.f19405i != null) {
                        v();
                        atomicBoolean.set(true);
                        this.f19404h = new r2(this, 1);
                        this.f19405i.schedule(this.f19404h, l5.longValue());
                    }
                } catch (Throwable th) {
                    try {
                        a3.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                a3.close();
            }
            i();
        }
    }

    public final C1199e0 a() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.f19399c);
        ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
        while (listIterator.hasPrevious()) {
            w2 w2Var = (w2) listIterator.previous();
            if (!w2Var.f19525f) {
                return w2Var;
            }
        }
        return null;
    }

    public final String b() {
        return this.f19398b.f19522c.f19547f;
    }

    public final C2 c() {
        C1252s1 s1Var = this.f19400d;
        if (s1Var.h().isTraceSampling()) {
            w2 w2Var = this.f19398b;
            C1190c cVar = w2Var.f19522c.f19553m;
            if (cVar != null) {
                C1245q a3 = this.f19406k.a();
                try {
                    if (cVar.f18851e) {
                        AtomicReference atomicReference = new AtomicReference();
                        if (!s1Var.isEnabled()) {
                            s1Var.h().getLogger().h(S1.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
                        } else {
                            atomicReference.set(s1Var.f19384e.T((C1249r1) null).y());
                        }
                        x2 x2Var = w2Var.f19522c;
                        cVar.c(x2Var.f19542a, (t) atomicReference.get(), s1Var.h(), x2Var.f19545d, this.f19401e, this.f19409n);
                        cVar.f18851e = false;
                    }
                } catch (Throwable th) {
                    try {
                        a3.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                a3.close();
                return cVar.d();
            }
        }
        return null;
    }

    public final void d(String str) {
        w2 w2Var = this.f19398b;
        if (w2Var.f19525f) {
            this.f19400d.h().getLogger().h(S1.DEBUG, "The transaction is already finished. Description %s cannot be set", str);
            return;
        }
        w2Var.f19522c.f19547f = str;
    }

    public final C1199e0 e(String str, E1 e12, C1224l0 l0Var) {
        return s("activity.load", str, e12, l0Var, new c());
    }

    public final boolean f() {
        return this.f19398b.f19525f;
    }

    public final t g() {
        return this.f19397a;
    }

    public final String getName() {
        return this.f19401e;
    }

    public final void h(A2 a22, boolean z9, F f9) {
        if (!this.f19398b.f19525f) {
            E1 a3 = this.f19400d.h().getDateProvider().a();
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(this.f19399c);
            ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
            while (listIterator.hasPrevious()) {
                w2 w2Var = (w2) listIterator.previous();
                w2Var.f19528i = null;
                w2Var.p(a22, a3);
            }
            x(a22, a3, z9, f9);
        }
    }

    public final void i() {
        Long l5;
        C1245q a3 = this.j.a();
        try {
            if (!(this.f19405i == null || (l5 = this.f19413r.f18054h) == null)) {
                w();
                this.f19407l.set(true);
                this.f19403g = new r2(this, 0);
                this.f19405i.schedule(this.f19403g, l5.longValue());
            }
        } catch (Throwable th) {
            try {
                a3.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
        a3.close();
    }

    public final void j(String str, Long l5, C0 c02) {
        this.f19398b.j(str, l5, c02);
    }

    public final x2 k() {
        return this.f19398b.f19522c;
    }

    public final void l(A2 a22) {
        p(a22, (E1) null);
    }

    public final A2 m() {
        return this.f19398b.f19522c.f19548g;
    }

    public final E1 n() {
        return this.f19398b.f19521b;
    }

    public final void o(String str, Number number) {
        this.f19398b.o(str, number);
    }

    public final void p(A2 a22, E1 e12) {
        x(a22, e12, true, (F) null);
    }

    public final void q() {
        p(m(), (E1) null);
    }

    public final void r(Object obj, String str) {
        w2 w2Var = this.f19398b;
        if (w2Var.f19525f) {
            this.f19400d.h().getLogger().h(S1.DEBUG, "The transaction is already finished. Data %s cannot be set", str);
            return;
        }
        w2Var.r(obj, str);
    }

    public final C1199e0 s(String str, String str2, E1 e12, C1224l0 l0Var, c cVar) {
        boolean z9 = this.f19398b.f19525f;
        Q0 q02 = Q0.f18139a;
        if (z9 || !this.f19410o.equals(l0Var)) {
            return q02;
        }
        int size = this.f19399c.size();
        C1252s1 s1Var = this.f19400d;
        if (size < s1Var.h().getMaxSpans()) {
            return this.f19398b.s(str, str2, e12, l0Var, cVar);
        }
        s1Var.h().getLogger().h(S1.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str, str2);
        return q02;
    }

    public final void t() {
        C1252s1 s1Var = this.f19400d;
        if (!s1Var.isEnabled()) {
            s1Var.h().getLogger().h(S1.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            s1Var.f19384e.T((C1249r1) null).s(this);
        } catch (Throwable th) {
            s1Var.h().getLogger().q(S1.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    public final E1 u() {
        return this.f19398b.f19520a;
    }

    public final void v() {
        C1245q a3 = this.j.a();
        try {
            if (this.f19404h != null) {
                this.f19404h.cancel();
                this.f19408m.set(false);
                this.f19404h = null;
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public final void w() {
        C1245q a3 = this.j.a();
        try {
            if (this.f19403g != null) {
                this.f19403g.cancel();
                this.f19407l.set(false);
                this.f19403g = null;
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0108 A[SYNTHETIC, Splitter:B:41:0x0108] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0181  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(io.sentry.A2 r7, io.sentry.E1 r8, boolean r9, io.sentry.F r10) {
        /*
            r6 = this;
            r0 = 0
            r1 = 1
            io.sentry.w2 r2 = r6.f19398b
            io.sentry.E1 r2 = r2.f19521b
            if (r8 == 0) goto L_0x0009
            goto L_0x000a
        L_0x0009:
            r8 = r2
        L_0x000a:
            if (r8 != 0) goto L_0x001a
            io.sentry.s1 r8 = r6.f19400d
            io.sentry.m2 r8 = r8.h()
            io.sentry.F1 r8 = r8.getDateProvider()
            io.sentry.E1 r8 = r8.a()
        L_0x001a:
            java.util.concurrent.CopyOnWriteArrayList r2 = r6.f19399c
            java.util.Iterator r2 = r2.iterator()
        L_0x0020:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0032
            java.lang.Object r3 = r2.next()
            io.sentry.w2 r3 = (io.sentry.w2) r3
            E1.c r3 = r3.f19527h
            r3.getClass()
            goto L_0x0020
        L_0x0032:
            io.sentry.s2 r2 = new io.sentry.s2
            r2.<init>(r1, r7)
            r6.f19402f = r2
            io.sentry.w2 r7 = r6.f19398b
            boolean r7 = r7.f19525f
            if (r7 != 0) goto L_0x0193
            io.sentry.F2 r7 = r6.f19413r
            boolean r7 = r7.f18053g
            if (r7 == 0) goto L_0x0061
            java.util.concurrent.CopyOnWriteArrayList r7 = r6.f19399c
            java.util.ListIterator r7 = r7.listIterator()
        L_0x004b:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L_0x0061
            java.lang.Object r2 = r7.next()
            io.sentry.w2 r2 = (io.sentry.w2) r2
            boolean r3 = r2.f19525f
            if (r3 != 0) goto L_0x004b
            io.sentry.E1 r2 = r2.f19521b
            if (r2 != 0) goto L_0x004b
            goto L_0x0193
        L_0x0061:
            java.util.concurrent.atomic.AtomicReference r7 = new java.util.concurrent.atomic.AtomicReference
            r7.<init>()
            io.sentry.w2 r2 = r6.f19398b
            io.sentry.y2 r3 = r2.f19528i
            I4.p r4 = new I4.p
            r5 = 4
            r4.<init>(r6, r3, r7, r5)
            r2.f19528i = r4
            io.sentry.s2 r3 = r6.f19402f
            io.sentry.A2 r3 = r3.f19387b
            r2.p(r3, r8)
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            io.sentry.w2 r2 = r6.f19398b
            java.lang.Boolean r2 = r2.v()
            boolean r2 = r8.equals(r2)
            r3 = 0
            if (r2 == 0) goto L_0x00b7
            io.sentry.w2 r2 = r6.f19398b
            io.sentry.x2 r2 = r2.f19522c
            D8.a r2 = r2.f19545d
            if (r2 != 0) goto L_0x0092
            r2 = r3
            goto L_0x0096
        L_0x0092:
            java.lang.Object r2 = r2.f674f
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L_0x0096:
            boolean r8 = r8.equals(r2)
            if (r8 == 0) goto L_0x00b7
            io.sentry.s1 r8 = r6.f19400d
            io.sentry.m2 r8 = r8.h()
            io.sentry.h0 r8 = r8.getTransactionProfiler()
            java.lang.Object r2 = r7.get()
            java.util.List r2 = (java.util.List) r2
            io.sentry.s1 r4 = r6.f19400d
            io.sentry.m2 r4 = r4.h()
            io.sentry.d1 r8 = r8.c(r6, r2, r4)
            goto L_0x00b8
        L_0x00b7:
            r8 = r3
        L_0x00b8:
            io.sentry.s1 r2 = r6.f19400d
            io.sentry.m2 r2 = r2.h()
            boolean r2 = r2.isContinuousProfilingEnabled()
            if (r2 == 0) goto L_0x00df
            io.sentry.s1 r2 = r6.f19400d
            io.sentry.m2 r2 = r2.h()
            io.sentry.c1 r2 = r2.getProfileLifecycle()
            io.sentry.c1 r4 = io.sentry.C1192c1.TRACE
            if (r2 != r4) goto L_0x00df
            io.sentry.s1 r2 = r6.f19400d
            io.sentry.m2 r2 = r2.h()
            io.sentry.N r2 = r2.getContinuousProfiler()
            r2.g(r4)
        L_0x00df:
            java.lang.Object r2 = r7.get()
            if (r2 == 0) goto L_0x00ee
            java.lang.Object r7 = r7.get()
            java.util.List r7 = (java.util.List) r7
            r7.clear()
        L_0x00ee:
            io.sentry.s1 r7 = r6.f19400d
            boolean r2 = r7.isEnabled()
            if (r2 != 0) goto L_0x0108
            io.sentry.m2 r7 = r7.h()
            io.sentry.ILogger r7 = r7.getLogger()
            io.sentry.S1 r2 = io.sentry.S1.WARNING
            java.lang.Object[] r4 = new java.lang.Object[r0]
            java.lang.String r5 = "Instance is disabled and this 'configureScope' call is a no-op."
            r7.h(r2, r5, r4)
            goto L_0x0129
        L_0x0108:
            g6.V r2 = r7.f19384e     // Catch:{ all -> 0x0119 }
            io.sentry.V r2 = r2.T(r3)     // Catch:{ all -> 0x0119 }
            I4.g r4 = new I4.g     // Catch:{ all -> 0x0119 }
            r5 = 8
            r4.<init>((java.lang.Object) r6, (java.lang.Object) r2, (int) r5)     // Catch:{ all -> 0x0119 }
            r2.p(r4)     // Catch:{ all -> 0x0119 }
            goto L_0x0129
        L_0x0119:
            r2 = move-exception
            io.sentry.m2 r7 = r7.h()
            io.sentry.ILogger r7 = r7.getLogger()
            io.sentry.S1 r4 = io.sentry.S1.ERROR
            java.lang.String r5 = "Error in the 'configureScope' callback."
            r7.q(r4, r5, r2)
        L_0x0129:
            io.sentry.protocol.A r7 = new io.sentry.protocol.A
            r7.<init>(r6)
            java.util.Timer r2 = r6.f19405i
            if (r2 == 0) goto L_0x0159
            io.sentry.util.a r2 = r6.j
            io.sentry.q r2 = r2.a()
            java.util.Timer r4 = r6.f19405i     // Catch:{ all -> 0x014a }
            if (r4 == 0) goto L_0x014c
            r6.w()     // Catch:{ all -> 0x014a }
            r6.v()     // Catch:{ all -> 0x014a }
            java.util.Timer r4 = r6.f19405i     // Catch:{ all -> 0x014a }
            r4.cancel()     // Catch:{ all -> 0x014a }
            r6.f19405i = r3     // Catch:{ all -> 0x014a }
            goto L_0x014c
        L_0x014a:
            r7 = move-exception
            goto L_0x0150
        L_0x014c:
            r2.close()
            goto L_0x0159
        L_0x0150:
            r2.close()     // Catch:{ all -> 0x0154 }
            goto L_0x0158
        L_0x0154:
            r8 = move-exception
            r7.addSuppressed(r8)
        L_0x0158:
            throw r7
        L_0x0159:
            if (r9 == 0) goto L_0x0181
            java.util.concurrent.CopyOnWriteArrayList r9 = r6.f19399c
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L_0x0181
            io.sentry.F2 r9 = r6.f19413r
            java.lang.Long r9 = r9.f18054h
            if (r9 == 0) goto L_0x0181
            io.sentry.s1 r7 = r6.f19400d
            io.sentry.m2 r7 = r7.h()
            io.sentry.ILogger r7 = r7.getLogger()
            io.sentry.S1 r8 = io.sentry.S1.DEBUG
            java.lang.String r9 = r6.f19401e
            java.lang.Object[] r10 = new java.lang.Object[r1]
            r10[r0] = r9
            java.lang.String r9 = "Dropping idle transaction %s because it has no child spans"
            r7.h(r8, r9, r10)
            return
        L_0x0181:
            java.util.HashMap r9 = r7.f19088t
            io.sentry.w2 r0 = r6.f19398b
            java.util.concurrent.ConcurrentHashMap r0 = r0.f19529k
            r9.putAll(r0)
            io.sentry.s1 r9 = r6.f19400d
            io.sentry.C2 r0 = r6.c()
            r9.M(r7, r0, r10, r8)
        L_0x0193:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.t2.x(io.sentry.A2, io.sentry.E1, boolean, io.sentry.F):void");
    }

    public final void y(w2 w2Var) {
        C1252s1 s1Var = this.f19400d;
        io.sentry.util.thread.a threadChecker = s1Var.h().getThreadChecker();
        t r7 = s1Var.h().getContinuousProfiler().r();
        if (!r7.equals(t.f19249b) && Boolean.TRUE.equals(w2Var.v())) {
            w2Var.r(r7.toString(), "profiler_id");
        }
        w2Var.r(String.valueOf(threadChecker.b()), "thread.id");
        w2Var.r(threadChecker.a(), "thread.name");
    }
}
