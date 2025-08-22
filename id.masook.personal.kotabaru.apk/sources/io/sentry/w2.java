package io.sentry;

import C0.a;
import E1.c;
import io.sentry.protocol.j;
import io.sentry.util.i;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;

public final class w2 implements C1199e0 {

    /* renamed from: a  reason: collision with root package name */
    public final E1 f19520a;

    /* renamed from: b  reason: collision with root package name */
    public E1 f19521b;

    /* renamed from: c  reason: collision with root package name */
    public final x2 f19522c;

    /* renamed from: d  reason: collision with root package name */
    public final t2 f19523d;

    /* renamed from: e  reason: collision with root package name */
    public final C1252s1 f19524e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f19525f = false;

    /* renamed from: g  reason: collision with root package name */
    public final AtomicBoolean f19526g = new AtomicBoolean(false);

    /* renamed from: h  reason: collision with root package name */
    public final c f19527h;

    /* renamed from: i  reason: collision with root package name */
    public y2 f19528i;
    public final ConcurrentHashMap j = new ConcurrentHashMap();

    /* renamed from: k  reason: collision with root package name */
    public final ConcurrentHashMap f19529k = new ConcurrentHashMap();

    public w2(t2 t2Var, C1252s1 s1Var, x2 x2Var, c cVar, a aVar) {
        new ConcurrentHashMap();
        new ReentrantLock();
        this.f19522c = x2Var;
        x2Var.f19550i = (String) cVar.f909e;
        u0.y(t2Var, "transaction is required");
        this.f19523d = t2Var;
        u0.y(s1Var, "Scopes are required");
        this.f19524e = s1Var;
        this.f19527h = cVar;
        this.f19528i = aVar;
        E1 e12 = (E1) cVar.f908d;
        if (e12 != null) {
            this.f19520a = e12;
        } else {
            this.f19520a = s1Var.h().getDateProvider().a();
        }
    }

    public final String b() {
        return this.f19522c.f19547f;
    }

    public final void d(String str) {
        this.f19522c.f19547f = str;
    }

    public final C1199e0 e(String str, E1 e12, C1224l0 l0Var) {
        return s("activity.load", str, e12, l0Var, new c());
    }

    public final boolean f() {
        return this.f19525f;
    }

    public final void j(String str, Long l5, C0 c02) {
        if (this.f19525f) {
            this.f19524e.h().getLogger().h(S1.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f19529k.put(str, new j(c02.apiName(), l5));
        t2 t2Var = this.f19523d;
        w2 w2Var = t2Var.f19398b;
        if (w2Var != this && !w2Var.f19529k.containsKey(str)) {
            t2Var.j(str, l5, c02);
        }
    }

    public final x2 k() {
        return this.f19522c;
    }

    public final void l(A2 a22) {
        p(a22, this.f19524e.h().getDateProvider().a());
    }

    public final A2 m() {
        return this.f19522c.f19548g;
    }

    public final E1 n() {
        return this.f19521b;
    }

    public final void o(String str, Number number) {
        if (this.f19525f) {
            this.f19524e.h().getLogger().h(S1.DEBUG, "The span is already finished. Measurement %s cannot be set", str);
            return;
        }
        this.f19529k.put(str, new j((String) null, number));
        t2 t2Var = this.f19523d;
        w2 w2Var = t2Var.f19398b;
        if (w2Var != this && !w2Var.f19529k.containsKey(str)) {
            t2Var.o(str, number);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: java.util.concurrent.CopyOnWriteArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: java.util.concurrent.CopyOnWriteArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: java.util.concurrent.CopyOnWriteArrayList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(io.sentry.A2 r10, io.sentry.E1 r11) {
        /*
            r9 = this;
            boolean r0 = r9.f19525f
            if (r0 != 0) goto L_0x00bc
            java.util.concurrent.atomic.AtomicBoolean r0 = r9.f19526g
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 != 0) goto L_0x0010
            goto L_0x00bc
        L_0x0010:
            io.sentry.x2 r0 = r9.f19522c
            r0.f19548g = r10
            if (r11 != 0) goto L_0x0024
            io.sentry.s1 r10 = r9.f19524e
            io.sentry.m2 r10 = r10.h()
            io.sentry.F1 r10 = r10.getDateProvider()
            io.sentry.E1 r11 = r10.a()
        L_0x0024:
            r9.f19521b = r11
            E1.c r10 = r9.f19527h
            r10.getClass()
            boolean r11 = r10.f907c
            if (r11 == 0) goto L_0x00b3
            io.sentry.t2 r11 = r9.f19523d
            io.sentry.w2 r1 = r11.f19398b
            io.sentry.x2 r1 = r1.f19522c
            io.sentry.z2 r1 = r1.f19543b
            io.sentry.z2 r0 = r0.f19543b
            boolean r1 = r1.equals(r0)
            java.util.concurrent.CopyOnWriteArrayList r11 = r11.f19399c
            if (r1 == 0) goto L_0x0042
            goto L_0x0068
        L_0x0042:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r11 = r11.iterator()
        L_0x004b:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L_0x0067
            java.lang.Object r3 = r11.next()
            io.sentry.w2 r3 = (io.sentry.w2) r3
            io.sentry.x2 r4 = r3.f19522c
            io.sentry.z2 r4 = r4.f19544c
            if (r4 == 0) goto L_0x004b
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L_0x004b
            r1.add(r3)
            goto L_0x004b
        L_0x0067:
            r11 = r1
        L_0x0068:
            java.util.Iterator r11 = r11.iterator()
            r0 = 0
            r1 = r0
        L_0x006e:
            boolean r3 = r11.hasNext()
            r4 = 0
            if (r3 == 0) goto L_0x009b
            java.lang.Object r3 = r11.next()
            io.sentry.w2 r3 = (io.sentry.w2) r3
            if (r0 == 0) goto L_0x0088
            io.sentry.E1 r6 = r3.f19520a
            long r6 = r6.b(r0)
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x008a
        L_0x0088:
            io.sentry.E1 r0 = r3.f19520a
        L_0x008a:
            if (r1 == 0) goto L_0x0098
            io.sentry.E1 r6 = r3.f19521b
            if (r6 == 0) goto L_0x006e
            long r6 = r6.b(r1)
            int r8 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r8 <= 0) goto L_0x006e
        L_0x0098:
            io.sentry.E1 r1 = r3.f19521b
            goto L_0x006e
        L_0x009b:
            boolean r10 = r10.f907c
            if (r10 == 0) goto L_0x00b3
            if (r1 == 0) goto L_0x00b3
            io.sentry.E1 r10 = r9.f19521b
            if (r10 == 0) goto L_0x00ad
            long r10 = r10.b(r1)
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x00b3
        L_0x00ad:
            io.sentry.E1 r10 = r9.f19521b
            if (r10 == 0) goto L_0x00b3
            r9.f19521b = r1
        L_0x00b3:
            io.sentry.y2 r10 = r9.f19528i
            if (r10 == 0) goto L_0x00ba
            r10.e(r9)
        L_0x00ba:
            r9.f19525f = r2
        L_0x00bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.w2.p(io.sentry.A2, io.sentry.E1):void");
    }

    public final void q() {
        l(this.f19522c.f19548g);
    }

    public final void r(Object obj, String str) {
        ConcurrentHashMap concurrentHashMap = this.j;
        if (obj == null) {
            concurrentHashMap.remove(str);
        } else {
            concurrentHashMap.put(str, obj);
        }
    }

    public final C1199e0 s(String str, String str2, E1 e12, C1224l0 l0Var, c cVar) {
        C1224l0 l0Var2 = l0Var;
        c cVar2 = cVar;
        boolean z9 = this.f19525f;
        Q0 q02 = Q0.f18139a;
        if (z9) {
            return q02;
        }
        z2 z2Var = this.f19522c.f19543b;
        t2 t2Var = this.f19523d;
        w2 w2Var = t2Var.f19398b;
        x2 x2Var = w2Var.f19522c;
        x2Var.getClass();
        x2 x2Var2 = r6;
        x2 x2Var3 = new x2(x2Var.f19542a, new z2(), z2Var, str, (String) null, x2Var.f19545d, (A2) null, "manual");
        x2Var2.f19547f = str2;
        x2Var2.f19552l = l0Var2;
        cVar2.f908d = e12;
        if (w2Var.f19525f || !t2Var.f19410o.equals(l0Var2)) {
            return q02;
        }
        C1252s1 s1Var = t2Var.f19400d;
        if (i.a((String) cVar2.f909e, s1Var.h().getIgnoredSpanOrigins())) {
            return q02;
        }
        String str3 = x2Var2.f19547f;
        CopyOnWriteArrayList copyOnWriteArrayList = t2Var.f19399c;
        int size = copyOnWriteArrayList.size();
        int maxSpans = s1Var.h().getMaxSpans();
        String str4 = x2Var2.f19546e;
        if (size < maxSpans) {
            u0.y(x2Var2.f19544c, "parentSpanId is required");
            u0.y(str4, "operation is required");
            t2Var.w();
            t2 t2Var2 = t2Var;
            w2 w2Var2 = new w2(t2Var2, t2Var.f19400d, x2Var2, cVar, new a(t2Var, 19));
            t2Var.y(w2Var2);
            copyOnWriteArrayList.add(w2Var2);
            C1220k kVar = t2Var.f19412q;
            if (kVar != null) {
                kVar.a(w2Var2);
            }
            return w2Var2;
        }
        s1Var.h().getLogger().h(S1.WARNING, "Span operation: %s, description: %s dropped due to limit reached. Returning NoOpSpan.", str4, str3);
        return q02;
    }

    public final E1 u() {
        return this.f19520a;
    }

    public final Boolean v() {
        D8.a aVar = this.f19522c.f19545d;
        if (aVar == null) {
            return null;
        }
        return (Boolean) aVar.f671c;
    }

    public w2(E2 e22, t2 t2Var, C1252s1 s1Var, F2 f22) {
        new ConcurrentHashMap();
        new ReentrantLock();
        this.f19522c = e22;
        e22.f19550i = (String) f22.f909e;
        u0.y(t2Var, "sentryTracer is required");
        this.f19523d = t2Var;
        this.f19524e = s1Var;
        this.f19528i = null;
        E1 e12 = (E1) f22.f908d;
        if (e12 != null) {
            this.f19520a = e12;
        } else {
            this.f19520a = s1Var.h().getDateProvider().a();
        }
        this.f19527h = f22;
    }
}
