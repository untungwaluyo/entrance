package io.sentry.android.replay.capture;

import E2.e;
import H7.j;
import O3.b;
import b3.u1;
import b8.C0420h;
import e7.c;
import io.sentry.C1255t1;
import io.sentry.S1;
import io.sentry.android.replay.i;
import io.sentry.android.replay.v;
import io.sentry.m2;
import io.sentry.n2;
import io.sentry.protocol.t;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import k4.u0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;

public abstract class d implements n {

    /* renamed from: q  reason: collision with root package name */
    public static final /* synthetic */ C0420h[] f18678q;

    /* renamed from: a  reason: collision with root package name */
    public final m2 f18679a;

    /* renamed from: b  reason: collision with root package name */
    public final C1255t1 f18680b;

    /* renamed from: c  reason: collision with root package name */
    public final io.sentry.transport.d f18681c;

    /* renamed from: d  reason: collision with root package name */
    public final ScheduledExecutorService f18682d;

    /* renamed from: e  reason: collision with root package name */
    public final j f18683e = new j(a.f18672h);

    /* renamed from: f  reason: collision with root package name */
    public final u1 f18684f;

    /* renamed from: g  reason: collision with root package name */
    public final AtomicBoolean f18685g;

    /* renamed from: h  reason: collision with root package name */
    public i f18686h;

    /* renamed from: i  reason: collision with root package name */
    public final b f18687i;
    public final b j;

    /* renamed from: k  reason: collision with root package name */
    public final AtomicLong f18688k;

    /* renamed from: l  reason: collision with root package name */
    public final b f18689l;

    /* renamed from: m  reason: collision with root package name */
    public final b f18690m;

    /* renamed from: n  reason: collision with root package name */
    public final b f18691n;

    /* renamed from: o  reason: collision with root package name */
    public final b f18692o;

    /* renamed from: p  reason: collision with root package name */
    public final ConcurrentLinkedDeque f18693p;

    static {
        m mVar = new m("recorderConfig", "getRecorderConfig()Lio/sentry/android/replay/ScreenshotRecorderConfig;");
        u.f20331a.getClass();
        f18678q = new C0420h[]{mVar, new m("segmentTimestamp", "getSegmentTimestamp()Ljava/util/Date;"), new m("screenAtStart", "getScreenAtStart()Ljava/lang/String;"), new m("currentReplayId", "getCurrentReplayId()Lio/sentry/protocol/SentryId;"), new m("currentSegment", "getCurrentSegment()I"), new m("replayType", "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;")};
    }

    public d(m2 m2Var, C1255t1 t1Var, io.sentry.transport.d dVar, ScheduledExecutorService scheduledExecutorService) {
        k.f(m2Var, "options");
        k.f(dVar, "dateProvider");
        this.f18679a = m2Var;
        this.f18680b = t1Var;
        this.f18681c = dVar;
        this.f18682d = scheduledExecutorService;
        this.f18684f = new u1(dVar);
        this.f18685g = new AtomicBoolean(false);
        this.f18687i = new b(this, this, 3);
        this.j = new b(this, this, 4);
        this.f18688k = new AtomicLong();
        this.f18689l = new b(this, this, 5);
        this.f18690m = new b(t.f19249b, this, this);
        this.f18691n = new b(this, this, 1);
        this.f18692o = new b(this, this, 2);
        this.f18693p = new ConcurrentLinkedDeque();
    }

    public static final ScheduledExecutorService h(d dVar) {
        Object value = dVar.f18683e.getValue();
        k.e(value, "<get-persistingExecutor>(...)");
        return (ScheduledExecutorService) value;
    }

    public static m i(d dVar, long j5, Date date, t tVar, int i6, int i9, int i10, int i11, int i12) {
        d dVar2 = dVar;
        b bVar = dVar2.f18692o;
        C0420h[] hVarArr = f18678q;
        C0420h hVar = hVarArr[5];
        bVar.getClass();
        k.f(hVar, "property");
        n2 n2Var = (n2) bVar.f18673a.get();
        i iVar = dVar2.f18686h;
        b bVar2 = dVar2.f18689l;
        C0420h hVar2 = hVarArr[2];
        bVar2.getClass();
        k.f(hVar2, "property");
        ConcurrentLinkedDeque concurrentLinkedDeque = dVar2.f18693p;
        dVar.getClass();
        k.f(tVar, "replayId");
        k.f(n2Var, "replayType");
        k.f(concurrentLinkedDeque, "events");
        return j.a(dVar2.f18680b, dVar2.f18679a, j5, date, tVar, i6, i9, i10, n2Var, iVar, i11, i12, (String) bVar2.f18673a.get(), (List) null, concurrentLinkedDeque);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v15, resolved type: java.util.ArrayList} */
    /* JADX WARNING: type inference failed for: r13v6, types: [io.sentry.rrweb.h, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0030, code lost:
        if (r4 != 6) goto L_0x0079;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01f4  */
    /* JADX WARNING: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(android.view.MotionEvent r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            io.sentry.android.replay.v r2 = r19.l()
            if (r2 == 0) goto L_0x01f9
            b3.u1 r3 = r0.f18684f
            r3.getClass()
            int r4 = r20.getActionMasked()
            java.lang.Object r5 = r3.f8781d
            java.util.LinkedHashMap r5 = (java.util.LinkedHashMap) r5
            r6 = -1
            java.lang.Object r7 = r3.f8780c
            io.sentry.transport.d r7 = (io.sentry.transport.d) r7
            r8 = 0
            float r10 = r2.f18792d
            float r2 = r2.f18791c
            if (r4 == 0) goto L_0x01a8
            r11 = 1
            if (r4 == r11) goto L_0x0164
            r11 = 2
            if (r4 == r11) goto L_0x0062
            r3 = 3
            if (r4 == r3) goto L_0x0033
            r3 = 5
            if (r4 == r3) goto L_0x01a8
            r3 = 6
            if (r4 == r3) goto L_0x0164
            goto L_0x0079
        L_0x0033:
            r5.clear()
            io.sentry.rrweb.g r3 = new io.sentry.rrweb.g
            r3.<init>()
            r7.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            r3.f19331b = r4
            float r4 = r20.getX()
            float r4 = r4 * r2
            r3.f19335f = r4
            float r1 = r20.getY()
            float r1 = r1 * r10
            r3.f19336g = r1
            r3.f19334e = r8
            r3.f19338i = r8
            io.sentry.rrweb.f r1 = io.sentry.rrweb.f.TouchCancel
            r3.f19333d = r1
            java.util.List r9 = V3.b.F(r3)
            goto L_0x01f2
        L_0x0062:
            r7.getClass()
            long r11 = java.lang.System.currentTimeMillis()
            long r13 = r3.f8779b
            r8 = 0
            int r7 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r7 == 0) goto L_0x007c
            r7 = 50
            long r8 = (long) r7
            long r13 = r13 + r8
            int r7 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r7 <= 0) goto L_0x007c
        L_0x0079:
            r9 = 0
            goto L_0x01f2
        L_0x007c:
            r3.f8779b = r11
            java.util.Set r7 = r5.keySet()
            java.lang.String r8 = "currentPositions.keys"
            kotlin.jvm.internal.k.e(r7, r8)
            java.util.Iterator r7 = r7.iterator()
        L_0x008b:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x00e0
            java.lang.Object r8 = r7.next()
            java.lang.Integer r8 = (java.lang.Integer) r8
            java.lang.String r9 = "pId"
            kotlin.jvm.internal.k.e(r8, r9)
            int r9 = r8.intValue()
            int r9 = r1.findPointerIndex(r9)
            if (r9 != r6) goto L_0x00a8
            r14 = r7
            goto L_0x00dd
        L_0x00a8:
            long r13 = r3.f8778a
            r16 = 0
            int r18 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r18 != 0) goto L_0x00b2
            r3.f8778a = r11
        L_0x00b2:
            java.lang.Object r8 = r5.get(r8)
            kotlin.jvm.internal.k.c(r8)
            java.util.Collection r8 = (java.util.Collection) r8
            io.sentry.rrweb.h r13 = new io.sentry.rrweb.h
            r13.<init>()
            float r14 = r1.getX(r9)
            float r14 = r14 * r2
            r13.f19341b = r14
            float r9 = r1.getY(r9)
            float r9 = r9 * r10
            r13.f19342c = r9
            r9 = 0
            r13.f19340a = r9
            r14 = r7
            long r6 = r3.f8778a
            long r6 = r11 - r6
            r13.f19343d = r6
            r8.add(r13)
        L_0x00dd:
            r7 = r14
            r6 = -1
            goto L_0x008b
        L_0x00e0:
            long r1 = r3.f8778a
            long r1 = r11 - r1
            r6 = 500(0x1f4, double:2.47E-321)
            int r8 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r8 <= 0) goto L_0x0079
            java.util.ArrayList r9 = new java.util.ArrayList
            int r4 = r5.size()
            r9.<init>(r4)
            java.util.Set r4 = r5.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x00fb:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x015e
            java.lang.Object r6 = r4.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.lang.Object r6 = r6.getValue()
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            boolean r8 = r6.isEmpty()
            if (r8 != 0) goto L_0x00fb
            io.sentry.rrweb.i r8 = new io.sentry.rrweb.i
            r8.<init>()
            r8.f19331b = r11
            java.util.ArrayList r10 = new java.util.ArrayList
            int r13 = I7.o.L(r6)
            r10.<init>(r13)
            java.util.Iterator r6 = r6.iterator()
        L_0x0131:
            boolean r13 = r6.hasNext()
            if (r13 == 0) goto L_0x0146
            java.lang.Object r13 = r6.next()
            io.sentry.rrweb.h r13 = (io.sentry.rrweb.h) r13
            long r14 = r13.f19343d
            long r14 = r14 - r1
            r13.f19343d = r14
            r10.add(r13)
            goto L_0x0131
        L_0x0146:
            r8.f19346e = r10
            r8.f19345d = r7
            r9.add(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            java.lang.Object r6 = r5.get(r6)
            kotlin.jvm.internal.k.c(r6)
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            r6.clear()
            goto L_0x00fb
        L_0x015e:
            r6 = 0
            r3.f8778a = r6
            goto L_0x01f2
        L_0x0164:
            int r3 = r20.getActionIndex()
            int r3 = r1.getPointerId(r3)
            int r6 = r1.findPointerIndex(r3)
            r8 = -1
            if (r6 != r8) goto L_0x0175
            goto L_0x0079
        L_0x0175:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.remove(r4)
            io.sentry.rrweb.g r4 = new io.sentry.rrweb.g
            r4.<init>()
            r7.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            r4.f19331b = r7
            float r5 = r1.getX(r6)
            float r5 = r5 * r2
            r4.f19335f = r5
            float r1 = r1.getY(r6)
            float r1 = r1 * r10
            r4.f19336g = r1
            r1 = 0
            r4.f19334e = r1
            r4.f19338i = r3
            io.sentry.rrweb.f r1 = io.sentry.rrweb.f.TouchEnd
            r4.f19333d = r1
            java.util.List r9 = V3.b.F(r4)
            goto L_0x01f2
        L_0x01a8:
            int r3 = r20.getActionIndex()
            int r3 = r1.getPointerId(r3)
            int r6 = r1.findPointerIndex(r3)
            r8 = -1
            if (r6 != r8) goto L_0x01b9
            goto L_0x0079
        L_0x01b9:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.util.ArrayList r8 = new java.util.ArrayList
            r9 = 10
            r8.<init>(r9)
            r5.put(r4, r8)
            io.sentry.rrweb.g r4 = new io.sentry.rrweb.g
            r4.<init>()
            r7.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            r4.f19331b = r7
            float r5 = r1.getX(r6)
            float r5 = r5 * r2
            r4.f19335f = r5
            float r1 = r1.getY(r6)
            float r1 = r1 * r10
            r4.f19336g = r1
            r1 = 0
            r4.f19334e = r1
            r4.f19338i = r3
            io.sentry.rrweb.f r1 = io.sentry.rrweb.f.TouchStart
            r4.f19333d = r1
            java.util.List r9 = V3.b.F(r4)
        L_0x01f2:
            if (r9 == 0) goto L_0x01f9
            java.util.concurrent.ConcurrentLinkedDeque r1 = r0.f18693p
            I7.n.R(r9, r1)
        L_0x01f9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.capture.d.a(android.view.MotionEvent):void");
    }

    public void f(int i6, t tVar, n2 n2Var) {
        k.f(tVar, "replayId");
        this.f18686h = new i(this.f18679a, tVar);
        C0420h[] hVarArr = f18678q;
        C0420h hVar = hVarArr[3];
        b bVar = this.f18690m;
        bVar.getClass();
        k.f(hVar, "property");
        Object andSet = bVar.f18673a.getAndSet(tVar);
        if (!k.a(andSet, tVar)) {
            c cVar = new c(andSet, tVar, bVar.f18675c, 3);
            d dVar = bVar.f18674b;
            boolean c9 = dVar.f18679a.getThreadChecker().c();
            m2 m2Var = dVar.f18679a;
            if (c9) {
                b.s(h(dVar), m2Var, "CaptureStrategy.runInBackground", new e((Object) cVar, 26));
            } else {
                try {
                    cVar.invoke();
                } catch (Throwable th) {
                    m2Var.getLogger().q(S1.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                }
            }
        }
        m(i6);
        if (n2Var == null) {
            if (this instanceof q) {
                n2Var = n2.SESSION;
            } else {
                n2Var = n2.BUFFER;
            }
        }
        k.f(n2Var, "<set-?>");
        C0420h hVar2 = hVarArr[5];
        b bVar2 = this.f18692o;
        bVar2.getClass();
        k.f(hVar2, "property");
        Object andSet2 = bVar2.f18673a.getAndSet(n2Var);
        if (!k.a(andSet2, n2Var)) {
            c cVar2 = new c(andSet2, n2Var, bVar2.f18675c, 5);
            d dVar2 = bVar2.f18674b;
            boolean c10 = dVar2.f18679a.getThreadChecker().c();
            m2 m2Var2 = dVar2.f18679a;
            if (c10) {
                b.s(h(dVar2), m2Var2, "CaptureStrategy.runInBackground", new e((Object) cVar2, 28));
            } else {
                try {
                    cVar2.invoke();
                } catch (Throwable th2) {
                    m2Var2.getLogger().q(S1.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th2);
                }
            }
        }
        n(u0.f());
        AtomicLong atomicLong = this.f18688k;
        this.f18681c.getClass();
        atomicLong.set(System.currentTimeMillis());
    }

    public final t j() {
        C0420h hVar = f18678q[3];
        b bVar = this.f18690m;
        bVar.getClass();
        k.f(hVar, "property");
        return (t) bVar.f18673a.get();
    }

    public final int k() {
        C0420h hVar = f18678q[4];
        b bVar = this.f18691n;
        bVar.getClass();
        k.f(hVar, "property");
        return ((Number) bVar.f18673a.get()).intValue();
    }

    public final v l() {
        C0420h hVar = f18678q[0];
        b bVar = this.f18687i;
        bVar.getClass();
        k.f(hVar, "property");
        return (v) bVar.f18673a.get();
    }

    public final void m(int i6) {
        C0420h hVar = f18678q[4];
        Integer valueOf = Integer.valueOf(i6);
        b bVar = this.f18691n;
        bVar.getClass();
        k.f(hVar, "property");
        Object andSet = bVar.f18673a.getAndSet(valueOf);
        if (!k.a(andSet, valueOf)) {
            c cVar = new c(andSet, valueOf, bVar.f18675c, 4);
            d dVar = bVar.f18674b;
            boolean c9 = dVar.f18679a.getThreadChecker().c();
            m2 m2Var = dVar.f18679a;
            if (c9) {
                b.s(h(dVar), m2Var, "CaptureStrategy.runInBackground", new e((Object) cVar, 27));
                return;
            }
            try {
                cVar.invoke();
            } catch (Throwable th) {
                m2Var.getLogger().q(S1.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }
    }

    public final void n(Date date) {
        C0420h hVar = f18678q[1];
        b bVar = this.j;
        bVar.getClass();
        k.f(hVar, "property");
        Object andSet = bVar.f18673a.getAndSet(date);
        if (!k.a(andSet, date)) {
            c cVar = new c(andSet, date, bVar.f18675c, 7);
            d dVar = bVar.f18674b;
            boolean c9 = dVar.f18679a.getThreadChecker().c();
            m2 m2Var = dVar.f18679a;
            if (c9) {
                b.s(h(dVar), m2Var, "CaptureStrategy.runInBackground", new c(cVar, 0));
                return;
            }
            try {
                cVar.invoke();
            } catch (Throwable th) {
                m2Var.getLogger().q(S1.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }
    }

    public void stop() {
        i iVar = this.f18686h;
        if (iVar != null) {
            iVar.close();
        }
        this.f18688k.set(0);
        n((Date) null);
        t tVar = t.f19249b;
        k.e(tVar, "EMPTY_ID");
        C0420h hVar = f18678q[3];
        b bVar = this.f18690m;
        bVar.getClass();
        k.f(hVar, "property");
        Object andSet = bVar.f18673a.getAndSet(tVar);
        if (!k.a(andSet, tVar)) {
            c cVar = new c(andSet, tVar, bVar.f18675c, 3);
            d dVar = bVar.f18674b;
            boolean c9 = dVar.f18679a.getThreadChecker().c();
            m2 m2Var = dVar.f18679a;
            if (c9) {
                b.s(h(dVar), m2Var, "CaptureStrategy.runInBackground", new e((Object) cVar, 26));
                return;
            }
            try {
                cVar.invoke();
            } catch (Throwable th) {
                m2Var.getLogger().q(S1.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
            }
        }
    }
}
