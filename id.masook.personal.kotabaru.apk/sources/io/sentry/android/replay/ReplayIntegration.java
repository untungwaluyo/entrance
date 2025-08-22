package io.sentry.android.replay;

import H7.j;
import Q2.e;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.media.session.i;
import android.view.View;
import com.google.android.gms.internal.measurement.C0540e2;
import d8.l;
import d8.s;
import i.C1096w;
import io.sentry.C1157a0;
import io.sentry.C1204f1;
import io.sentry.C1208g1;
import io.sentry.C1226m;
import io.sentry.C1227m0;
import io.sentry.C1245q;
import io.sentry.C1255t1;
import io.sentry.G0;
import io.sentry.K;
import io.sentry.L;
import io.sentry.Q1;
import io.sentry.S1;
import io.sentry.android.core.Z;
import io.sentry.android.replay.capture.f;
import io.sentry.android.replay.capture.q;
import io.sentry.android.replay.gestures.b;
import io.sentry.m2;
import io.sentry.p2;
import io.sentry.protocol.t;
import io.sentry.q2;
import io.sentry.transport.d;
import io.sentry.transport.n;
import io.sentry.transport.o;
import io.sentry.util.a;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;
import kotlin.jvm.internal.k;

public final class ReplayIntegration implements C1227m0, Closeable, C1208g1, L, n {

    /* renamed from: q  reason: collision with root package name */
    public static final /* synthetic */ int f18638q = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f18639a;

    /* renamed from: b  reason: collision with root package name */
    public final d f18640b;

    /* renamed from: c  reason: collision with root package name */
    public m2 f18641c;

    /* renamed from: d  reason: collision with root package name */
    public C1255t1 f18642d;

    /* renamed from: e  reason: collision with root package name */
    public z f18643e;

    /* renamed from: f  reason: collision with root package name */
    public b f18644f;

    /* renamed from: g  reason: collision with root package name */
    public final j f18645g;

    /* renamed from: h  reason: collision with root package name */
    public final j f18646h;

    /* renamed from: i  reason: collision with root package name */
    public final j f18647i;
    public final AtomicBoolean j;

    /* renamed from: k  reason: collision with root package name */
    public final AtomicBoolean f18648k;

    /* renamed from: l  reason: collision with root package name */
    public io.sentry.android.replay.capture.n f18649l;

    /* renamed from: m  reason: collision with root package name */
    public C1204f1 f18650m;

    /* renamed from: n  reason: collision with root package name */
    public final C1096w f18651n;

    /* renamed from: o  reason: collision with root package name */
    public final a f18652o;

    /* renamed from: p  reason: collision with root package name */
    public final o f18653p;

    static {
        Q1.c().a("maven:io.sentry:sentry-android-replay", "8.16.0");
    }

    /* JADX WARNING: type inference failed for: r3v9, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    /* JADX WARNING: type inference failed for: r3v10, types: [java.lang.Object, io.sentry.android.replay.o] */
    public ReplayIntegration(Context context) {
        d dVar = d.f19428a;
        Context applicationContext = context.getApplicationContext();
        this.f18639a = applicationContext != null ? applicationContext : context;
        this.f18640b = dVar;
        this.f18645g = new j(C1185a.j);
        this.f18646h = new j(C1185a.f18656l);
        this.f18647i = new j(C1185a.f18655k);
        this.j = new AtomicBoolean(false);
        this.f18648k = new AtomicBoolean(false);
        this.f18650m = G0.f18058b;
        this.f18651n = new C1096w(2);
        this.f18652o = new ReentrantLock();
        ? obj = new Object();
        obj.f18761a = p.INITIAL;
        this.f18653p = obj;
    }

    public final void a(Boolean bool) {
        t tVar;
        if (this.j.get() && r()) {
            t tVar2 = t.f19249b;
            io.sentry.android.replay.capture.n nVar = this.f18649l;
            io.sentry.android.replay.capture.n nVar2 = null;
            if (nVar != null) {
                tVar = ((io.sentry.android.replay.capture.d) nVar).j();
            } else {
                tVar = null;
            }
            if (tVar2.equals(tVar)) {
                m2 m2Var = this.f18641c;
                if (m2Var != null) {
                    m2Var.getLogger().h(S1.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
                } else {
                    k.m("options");
                    throw null;
                }
            } else {
                io.sentry.android.replay.capture.n nVar3 = this.f18649l;
                if (nVar3 != null) {
                    nVar3.d(bool.equals(Boolean.TRUE), new B7.b(this, 6));
                }
                io.sentry.android.replay.capture.n nVar4 = this.f18649l;
                if (nVar4 != null) {
                    nVar2 = nVar4.e();
                }
                this.f18649l = nVar2;
            }
        }
    }

    public final void b() {
        this.f18648k.set(true);
        x();
    }

    public final void c(K k2) {
        k.f(k2, "status");
        if (this.f18649l instanceof q) {
            if (k2 == K.DISCONNECTED) {
                x();
            } else {
                y();
            }
        }
    }

    public final void close() {
        o A9;
        o oVar = this.f18653p;
        C1245q a3 = this.f18652o.a();
        try {
            if (this.j.get()) {
                p pVar = p.CLOSED;
                if (oVar.a(pVar)) {
                    m2 m2Var = this.f18641c;
                    if (m2Var != null) {
                        m2Var.getConnectionStatusProvider().d(this);
                        C1255t1 t1Var = this.f18642d;
                        if (!(t1Var == null || (A9 = t1Var.A()) == null)) {
                            ((CopyOnWriteArrayList) A9.f19448e).remove(this);
                        }
                        stop();
                        z zVar = this.f18643e;
                        if (zVar != null) {
                            zVar.close();
                        }
                        this.f18643e = null;
                        ((s) this.f18646h.getValue()).close();
                        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f18647i.getValue();
                        k.e(scheduledExecutorService, "replayExecutor");
                        m2 m2Var2 = this.f18641c;
                        if (m2Var2 != null) {
                            O3.b.n(scheduledExecutorService, m2Var2);
                            oVar.f18761a = pVar;
                            i.i(a3, (Throwable) null);
                            return;
                        }
                        k.m("options");
                        throw null;
                    }
                    k.m("options");
                    throw null;
                }
            }
            i.i(a3, (Throwable) null);
        } catch (Throwable th) {
            i.i(a3, th);
            throw th;
        }
    }

    public final void d(o oVar) {
        k.f(oVar, "rateLimiter");
        if (this.f18649l instanceof q) {
            if (oVar.b(C1226m.All) || oVar.b(C1226m.Replay)) {
                x();
            } else {
                y();
            }
        }
    }

    public final void e() {
        this.f18648k.set(false);
        y();
    }

    /* JADX WARNING: type inference failed for: r2v10, types: [io.sentry.android.replay.capture.q] */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0134, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0135, code lost:
        android.support.v4.media.session.i.i(r1, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0138, code lost:
        throw r2;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n() {
        /*
            r15 = this;
            io.sentry.android.replay.o r0 = r15.f18653p
            io.sentry.util.a r1 = r15.f18652o
            io.sentry.q r1 = r1.a()
            java.util.concurrent.atomic.AtomicBoolean r2 = r15.j     // Catch:{ all -> 0x0035 }
            boolean r2 = r2.get()     // Catch:{ all -> 0x0035 }
            r3 = 0
            if (r2 != 0) goto L_0x0015
            android.support.v4.media.session.i.i(r1, r3)
            return
        L_0x0015:
            io.sentry.android.replay.p r2 = io.sentry.android.replay.p.STARTED     // Catch:{ all -> 0x0035 }
            boolean r4 = r0.a(r2)     // Catch:{ all -> 0x0035 }
            r5 = 0
            java.lang.String r6 = "options"
            if (r4 != 0) goto L_0x003c
            io.sentry.m2 r0 = r15.f18641c     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0038
            io.sentry.ILogger r0 = r0.getLogger()     // Catch:{ all -> 0x0035 }
            io.sentry.S1 r2 = io.sentry.S1.DEBUG     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "Session replay is already being recorded, not starting a new one"
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch:{ all -> 0x0035 }
            r0.h(r2, r4, r5)     // Catch:{ all -> 0x0035 }
            android.support.v4.media.session.i.i(r1, r3)
            return
        L_0x0035:
            r0 = move-exception
            goto L_0x0133
        L_0x0038:
            kotlin.jvm.internal.k.m(r6)     // Catch:{ all -> 0x0035 }
            throw r3     // Catch:{ all -> 0x0035 }
        L_0x003c:
            H7.j r4 = r15.f18645g     // Catch:{ all -> 0x0035 }
            java.lang.Object r4 = r4.getValue()     // Catch:{ all -> 0x0035 }
            io.sentry.util.g r4 = (io.sentry.util.g) r4     // Catch:{ all -> 0x0035 }
            io.sentry.m2 r7 = r15.f18641c     // Catch:{ all -> 0x0035 }
            if (r7 == 0) goto L_0x012f
            io.sentry.q2 r7 = r7.getSessionReplay()     // Catch:{ all -> 0x0035 }
            java.lang.Double r7 = r7.f19307a     // Catch:{ all -> 0x0035 }
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.k.f(r4, r8)     // Catch:{ all -> 0x0035 }
            r8 = 1
            if (r7 == 0) goto L_0x0064
            double r9 = r7.doubleValue()     // Catch:{ all -> 0x0035 }
            double r11 = r4.c()     // Catch:{ all -> 0x0035 }
            int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r4 < 0) goto L_0x0064
            r4 = 1
            goto L_0x0065
        L_0x0064:
            r4 = 0
        L_0x0065:
            if (r4 != 0) goto L_0x009f
            io.sentry.m2 r7 = r15.f18641c     // Catch:{ all -> 0x0035 }
            if (r7 == 0) goto L_0x009b
            io.sentry.q2 r7 = r7.getSessionReplay()     // Catch:{ all -> 0x0035 }
            java.lang.Double r7 = r7.f19308b     // Catch:{ all -> 0x0035 }
            if (r7 == 0) goto L_0x007f
            double r9 = r7.doubleValue()     // Catch:{ all -> 0x0035 }
            r11 = 0
            int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r7 <= 0) goto L_0x007f
            r7 = 1
            goto L_0x0080
        L_0x007f:
            r7 = 0
        L_0x0080:
            if (r7 != 0) goto L_0x009f
            io.sentry.m2 r0 = r15.f18641c     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0097
            io.sentry.ILogger r0 = r0.getLogger()     // Catch:{ all -> 0x0035 }
            io.sentry.S1 r2 = io.sentry.S1.INFO     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified"
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch:{ all -> 0x0035 }
            r0.h(r2, r4, r5)     // Catch:{ all -> 0x0035 }
            android.support.v4.media.session.i.i(r1, r3)
            return
        L_0x0097:
            kotlin.jvm.internal.k.m(r6)     // Catch:{ all -> 0x0035 }
            throw r3     // Catch:{ all -> 0x0035 }
        L_0x009b:
            kotlin.jvm.internal.k.m(r6)     // Catch:{ all -> 0x0035 }
            throw r3     // Catch:{ all -> 0x0035 }
        L_0x009f:
            r0.f18761a = r2     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = "replayExecutor"
            if (r4 == 0) goto L_0x00c2
            io.sentry.android.replay.capture.q r2 = new io.sentry.android.replay.capture.q     // Catch:{ all -> 0x0035 }
            io.sentry.m2 r4 = r15.f18641c     // Catch:{ all -> 0x0035 }
            if (r4 == 0) goto L_0x00be
            io.sentry.t1 r6 = r15.f18642d     // Catch:{ all -> 0x0035 }
            io.sentry.transport.d r7 = r15.f18640b     // Catch:{ all -> 0x0035 }
            H7.j r9 = r15.f18647i     // Catch:{ all -> 0x0035 }
            java.lang.Object r9 = r9.getValue()     // Catch:{ all -> 0x0035 }
            java.util.concurrent.ScheduledExecutorService r9 = (java.util.concurrent.ScheduledExecutorService) r9     // Catch:{ all -> 0x0035 }
            kotlin.jvm.internal.k.e(r9, r0)     // Catch:{ all -> 0x0035 }
            r2.<init>(r4, r6, r7, r9)     // Catch:{ all -> 0x0035 }
            goto L_0x00e5
        L_0x00be:
            kotlin.jvm.internal.k.m(r6)     // Catch:{ all -> 0x0035 }
            throw r3     // Catch:{ all -> 0x0035 }
        L_0x00c2:
            io.sentry.android.replay.capture.h r2 = new io.sentry.android.replay.capture.h     // Catch:{ all -> 0x0035 }
            io.sentry.m2 r10 = r15.f18641c     // Catch:{ all -> 0x0035 }
            if (r10 == 0) goto L_0x012b
            io.sentry.t1 r11 = r15.f18642d     // Catch:{ all -> 0x0035 }
            io.sentry.transport.d r12 = r15.f18640b     // Catch:{ all -> 0x0035 }
            H7.j r4 = r15.f18645g     // Catch:{ all -> 0x0035 }
            java.lang.Object r4 = r4.getValue()     // Catch:{ all -> 0x0035 }
            r13 = r4
            io.sentry.util.g r13 = (io.sentry.util.g) r13     // Catch:{ all -> 0x0035 }
            H7.j r4 = r15.f18647i     // Catch:{ all -> 0x0035 }
            java.lang.Object r4 = r4.getValue()     // Catch:{ all -> 0x0035 }
            r14 = r4
            java.util.concurrent.ScheduledExecutorService r14 = (java.util.concurrent.ScheduledExecutorService) r14     // Catch:{ all -> 0x0035 }
            kotlin.jvm.internal.k.e(r14, r0)     // Catch:{ all -> 0x0035 }
            r9 = r2
            r9.<init>(r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0035 }
        L_0x00e5:
            r15.f18649l = r2     // Catch:{ all -> 0x0035 }
            io.sentry.android.replay.z r0 = r15.f18643e     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x00f0
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.f18831f     // Catch:{ all -> 0x0035 }
            r0.getAndSet(r8)     // Catch:{ all -> 0x0035 }
        L_0x00f0:
            io.sentry.android.replay.capture.n r0 = r15.f18649l     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x00fc
            io.sentry.protocol.t r2 = new io.sentry.protocol.t     // Catch:{ all -> 0x0035 }
            r2.<init>()     // Catch:{ all -> 0x0035 }
            r0.f(r5, r2, r3)     // Catch:{ all -> 0x0035 }
        L_0x00fc:
            io.sentry.android.replay.z r0 = r15.f18643e     // Catch:{ all -> 0x0035 }
            boolean r0 = r0 instanceof io.sentry.android.replay.e     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0118
            H7.j r0 = r15.f18646h     // Catch:{ all -> 0x0035 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x0035 }
            io.sentry.android.replay.s r0 = (io.sentry.android.replay.s) r0     // Catch:{ all -> 0x0035 }
            io.sentry.android.replay.r r0 = r0.f18766c     // Catch:{ all -> 0x0035 }
            io.sentry.android.replay.z r2 = r15.f18643e     // Catch:{ all -> 0x0035 }
            java.lang.String r4 = "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener"
            kotlin.jvm.internal.k.d(r2, r4)     // Catch:{ all -> 0x0035 }
            io.sentry.android.replay.e r2 = (io.sentry.android.replay.e) r2     // Catch:{ all -> 0x0035 }
            r0.add(r2)     // Catch:{ all -> 0x0035 }
        L_0x0118:
            H7.j r0 = r15.f18646h     // Catch:{ all -> 0x0035 }
            java.lang.Object r0 = r0.getValue()     // Catch:{ all -> 0x0035 }
            io.sentry.android.replay.s r0 = (io.sentry.android.replay.s) r0     // Catch:{ all -> 0x0035 }
            io.sentry.android.replay.r r0 = r0.f18766c     // Catch:{ all -> 0x0035 }
            io.sentry.android.replay.gestures.b r2 = r15.f18644f     // Catch:{ all -> 0x0035 }
            r0.add(r2)     // Catch:{ all -> 0x0035 }
            android.support.v4.media.session.i.i(r1, r3)
            return
        L_0x012b:
            kotlin.jvm.internal.k.m(r6)     // Catch:{ all -> 0x0035 }
            throw r3     // Catch:{ all -> 0x0035 }
        L_0x012f:
            kotlin.jvm.internal.k.m(r6)     // Catch:{ all -> 0x0035 }
            throw r3     // Catch:{ all -> 0x0035 }
        L_0x0133:
            throw r0     // Catch:{ all -> 0x0134 }
        L_0x0134:
            r2 = move-exception
            android.support.v4.media.session.i.i(r1, r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.ReplayIntegration.n():void");
    }

    public final void n0(b bVar) {
        this.f18650m = bVar;
    }

    public final void o(m2 m2Var) {
        Double d9;
        C1255t1 t1Var = C1255t1.f19396a;
        this.f18641c = m2Var;
        if (Build.VERSION.SDK_INT < 26) {
            m2Var.getLogger().h(S1.INFO, "Session replay is only supported on API 26 and above", new Object[0]);
            return;
        }
        Double d10 = m2Var.getSessionReplay().f19307a;
        if ((d10 == null || d10.doubleValue() <= 0.0d) && ((d9 = m2Var.getSessionReplay().f19308b) == null || d9.doubleValue() <= 0.0d)) {
            m2Var.getLogger().h(S1.INFO, "Session replay is disabled, no sample rate specified", new Object[0]);
            return;
        }
        this.f18642d = t1Var;
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f18647i.getValue();
        k.e(scheduledExecutorService, "replayExecutor");
        this.f18643e = new z(m2Var, this, this, this.f18651n, scheduledExecutorService);
        this.f18644f = new b(m2Var, this);
        this.j.set(true);
        m2Var.getConnectionStatusProvider().b(this);
        o A9 = t1Var.A();
        if (A9 != null) {
            ((CopyOnWriteArrayList) A9.f19448e).add(this);
        }
        C0540e2.d("Replay");
        m2 m2Var2 = this.f18641c;
        if (m2Var2 != null) {
            C1157a0 executorService = m2Var2.getExecutorService();
            k.e(executorService, "options.executorService");
            m2 m2Var3 = this.f18641c;
            if (m2Var3 != null) {
                try {
                    executorService.submit(new f(new Z(this, 2), m2Var3, 1));
                } catch (Throwable th) {
                    m2Var3.getLogger().q(S1.ERROR, "Failed to submit task ReplayIntegration.finalize_previous_replay to executor", th);
                }
            } else {
                k.m("options");
                throw null;
            }
        } else {
            k.m("options");
            throw null;
        }
    }

    public final void p(String str) {
        File[] listFiles;
        t tVar;
        m2 m2Var = this.f18641c;
        if (m2Var != null) {
            String cacheDirPath = m2Var.getCacheDirPath();
            if (cacheDirPath != null && (listFiles = new File(cacheDirPath).listFiles()) != null) {
                for (File file : listFiles) {
                    String name = file.getName();
                    k.e(name, "name");
                    if (s.A(name, "replay_", false)) {
                        io.sentry.android.replay.capture.n nVar = this.f18649l;
                        if (nVar == null || (tVar = ((io.sentry.android.replay.capture.d) nVar).j()) == null) {
                            tVar = t.f19249b;
                            k.e(tVar, "EMPTY_ID");
                        }
                        String tVar2 = tVar.toString();
                        k.e(tVar2, "replayId.toString()");
                        if (!l.D(name, tVar2, false) && (l.N(str) || !l.D(name, str, false))) {
                            com.bumptech.glide.d.h(file);
                        }
                    }
                }
                return;
            }
            return;
        }
        k.m("options");
        throw null;
    }

    public final boolean r() {
        if (this.f18653p.f18761a.compareTo(p.STARTED) < 0 || this.f18653p.f18761a.compareTo(p.STOPPED) >= 0) {
            return false;
        }
        return true;
    }

    public final void stop() {
        o oVar = this.f18653p;
        C1245q a3 = this.f18652o.a();
        try {
            if (this.j.get()) {
                p pVar = p.STOPPED;
                if (oVar.a(pVar)) {
                    if (this.f18643e instanceof e) {
                        r rVar = ((s) this.f18646h.getValue()).f18766c;
                        z zVar = this.f18643e;
                        k.d(zVar, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
                        rVar.remove(zVar);
                    }
                    ((s) this.f18646h.getValue()).f18766c.remove(this.f18644f);
                    z zVar2 = this.f18643e;
                    if (zVar2 != null) {
                        zVar2.reset();
                    }
                    z zVar3 = this.f18643e;
                    if (zVar3 != null) {
                        zVar3.e();
                    }
                    b bVar = this.f18644f;
                    if (bVar != null) {
                        bVar.b();
                    }
                    io.sentry.android.replay.capture.n nVar = this.f18649l;
                    if (nVar != null) {
                        nVar.stop();
                    }
                    this.f18649l = null;
                    oVar.f18761a = pVar;
                    i.i(a3, (Throwable) null);
                    return;
                }
            }
            i.i(a3, (Throwable) null);
        } catch (Throwable th) {
            i.i(a3, th);
            throw th;
        }
    }

    public final C1204f1 t() {
        return this.f18650m;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [kotlin.jvm.internal.t, java.lang.Object] */
    public final void u(Bitmap bitmap) {
        k.f(bitmap, "bitmap");
        ? obj = new Object();
        C1255t1 t1Var = this.f18642d;
        if (t1Var != null) {
            t1Var.I(new k(obj, 0));
        }
        io.sentry.android.replay.capture.n nVar = this.f18649l;
        if (nVar != null) {
            nVar.g(new m(bitmap, obj, this));
        }
    }

    public final void w(int i6, int i9) {
        int i10;
        int i11;
        z zVar;
        u uVar;
        View view;
        ScheduledFuture<?> scheduledFuture;
        u uVar2;
        if (this.j.get() && r()) {
            m2 m2Var = this.f18641c;
            View view2 = null;
            if (m2Var == null) {
                k.m("options");
                throw null;
            } else if (m2Var.getSessionReplay().j) {
                Context context = this.f18639a;
                m2 m2Var2 = this.f18641c;
                if (m2Var2 != null) {
                    q2 sessionReplay = m2Var2.getSessionReplay();
                    k.e(sessionReplay, "options.sessionReplay");
                    k.f(context, "context");
                    float f9 = (float) i9;
                    p2 p2Var = sessionReplay.f19311e;
                    int A9 = i.A((f9 / context.getResources().getDisplayMetrics().density) * p2Var.sizeScale);
                    int i12 = A9 % 16;
                    if (i12 <= 8) {
                        i10 = A9 - i12;
                    } else {
                        i10 = A9 + (16 - i12);
                    }
                    int i13 = i10;
                    float f10 = (float) i6;
                    int A10 = i.A((f10 / context.getResources().getDisplayMetrics().density) * p2Var.sizeScale);
                    int i14 = A10 % 16;
                    if (i14 <= 8) {
                        i11 = A10 - i14;
                    } else {
                        i11 = (16 - i14) + A10;
                    }
                    int i15 = p2Var.bitRate;
                    int i16 = sessionReplay.f19312f;
                    v vVar = new v(i11, i13, ((float) i11) / f10, ((float) i13) / f9, i16, i15);
                    if (this.j.get() && r()) {
                        io.sentry.android.replay.capture.n nVar = this.f18649l;
                        if (nVar != null) {
                            nVar.c(vVar);
                        }
                        z zVar2 = this.f18643e;
                        if (zVar2 != null && zVar2.f18831f.get()) {
                            zVar2.j = new u(vVar, zVar2.f18826a, zVar2.f18829d, zVar2.f18830e, zVar2.f18827b);
                            WeakReference weakReference = (WeakReference) I7.n.d0(zVar2.f18832g);
                            if (weakReference != null) {
                                view = (View) weakReference.get();
                            } else {
                                view = null;
                            }
                            if (!(view == null || (uVar2 = zVar2.j) == null)) {
                                uVar2.a(view);
                            }
                            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) zVar2.f18836l.getValue();
                            k.e(scheduledExecutorService, "capturer");
                            long j5 = 1000 / ((long) i16);
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            Z z9 = new Z(zVar2, 4);
                            m2 m2Var3 = zVar2.f18826a;
                            k.f(timeUnit, "unit");
                            try {
                                scheduledFuture = scheduledExecutorService.scheduleAtFixedRate(new f(z9, m2Var3, 2), 100, j5, timeUnit);
                            } catch (Throwable th) {
                                m2Var3.getLogger().q(S1.ERROR, "Failed to submit task WindowRecorder.capture to executor", th);
                                scheduledFuture = null;
                            }
                            zVar2.f18835k = scheduledFuture;
                        }
                        if (this.f18653p.f18761a == p.PAUSED && (zVar = this.f18643e) != null && (uVar = zVar.j) != null) {
                            uVar.f18781m.set(false);
                            WeakReference weakReference2 = uVar.f18775f;
                            if (weakReference2 != null) {
                                view2 = (View) weakReference2.get();
                            }
                            uVar.b(view2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                k.m("options");
                throw null;
            }
        }
    }

    public final void x() {
        u uVar;
        View view;
        o oVar = this.f18653p;
        C1245q a3 = this.f18652o.a();
        try {
            if (this.j.get()) {
                p pVar = p.PAUSED;
                if (oVar.a(pVar)) {
                    z zVar = this.f18643e;
                    if (!(zVar == null || (uVar = zVar.j) == null)) {
                        uVar.f18781m.set(false);
                        WeakReference weakReference = uVar.f18775f;
                        if (weakReference != null) {
                            view = (View) weakReference.get();
                        } else {
                            view = null;
                        }
                        uVar.b(view);
                    }
                    io.sentry.android.replay.capture.n nVar = this.f18649l;
                    if (nVar != null) {
                        nVar.b();
                    }
                    oVar.f18761a = pVar;
                    i.i(a3, (Throwable) null);
                    return;
                }
            }
            i.i(a3, (Throwable) null);
        } catch (Throwable th) {
            i.i(a3, th);
            throw th;
        }
    }

    public final void y() {
        u uVar;
        View view;
        o A9;
        o A10;
        o oVar = this.f18653p;
        C1245q a3 = this.f18652o.a();
        try {
            if (this.j.get()) {
                p pVar = p.RESUMED;
                if (oVar.a(pVar)) {
                    if (!this.f18648k.get()) {
                        m2 m2Var = this.f18641c;
                        if (m2Var == null) {
                            k.m("options");
                            throw null;
                        } else if (m2Var.getConnectionStatusProvider().a() != K.DISCONNECTED) {
                            C1255t1 t1Var = this.f18642d;
                            if (t1Var == null || (A10 = t1Var.A()) == null || !A10.b(C1226m.All)) {
                                C1255t1 t1Var2 = this.f18642d;
                                if (t1Var2 == null || (A9 = t1Var2.A()) == null || !A9.b(C1226m.Replay)) {
                                    oVar.f18761a = pVar;
                                    io.sentry.android.replay.capture.n nVar = this.f18649l;
                                    if (nVar != null) {
                                        ((io.sentry.android.replay.capture.d) nVar).n(u0.f());
                                    }
                                    z zVar = this.f18643e;
                                    if (!(zVar == null || (uVar = zVar.j) == null)) {
                                        WeakReference weakReference = uVar.f18775f;
                                        if (!(weakReference == null || (view = (View) weakReference.get()) == null)) {
                                            e.a(view, uVar);
                                        }
                                        uVar.f18781m.set(true);
                                    }
                                    i.i(a3, (Throwable) null);
                                    return;
                                }
                            }
                        }
                    }
                    i.i(a3, (Throwable) null);
                    return;
                }
            }
            i.i(a3, (Throwable) null);
        } catch (Throwable th) {
            i.i(a3, th);
            throw th;
        }
    }
}
