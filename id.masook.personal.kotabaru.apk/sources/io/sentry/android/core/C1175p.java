package io.sentry.android.core;

import A3.u;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import b3.C0354g0;
import d2.j;
import io.sentry.C1157a0;
import io.sentry.C1223l;
import io.sentry.C1245q;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.X0;
import io.sentry.Y1;
import io.sentry.android.core.internal.util.o;
import io.sentry.profilemeasurements.b;
import io.sentry.util.a;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import k4.u0;
import w.C1807a;

/* renamed from: io.sentry.android.core.p  reason: case insensitive filesystem */
public final class C1175p {

    /* renamed from: a  reason: collision with root package name */
    public long f18554a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final File f18555b;

    /* renamed from: c  reason: collision with root package name */
    public final int f18556c;

    /* renamed from: d  reason: collision with root package name */
    public Future f18557d = null;

    /* renamed from: e  reason: collision with root package name */
    public File f18558e = null;

    /* renamed from: f  reason: collision with root package name */
    public String f18559f;

    /* renamed from: g  reason: collision with root package name */
    public final o f18560g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayDeque f18561h = new ArrayDeque();

    /* renamed from: i  reason: collision with root package name */
    public final ArrayDeque f18562i = new ArrayDeque();
    public final ArrayDeque j = new ArrayDeque();

    /* renamed from: k  reason: collision with root package name */
    public final HashMap f18563k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    public final C1157a0 f18564l;

    /* renamed from: m  reason: collision with root package name */
    public final ILogger f18565m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f18566n = false;

    /* renamed from: o  reason: collision with root package name */
    public final a f18567o = new ReentrantLock();

    /* JADX WARNING: type inference failed for: r0v7, types: [java.util.concurrent.locks.ReentrantLock, io.sentry.util.a] */
    public C1175p(String str, int i6, o oVar, C1157a0 a0Var, ILogger iLogger) {
        u0.y(str, "TracesFilesDirPath is required");
        this.f18555b = new File(str);
        this.f18556c = i6;
        u0.y(iLogger, "Logger is required");
        this.f18565m = iLogger;
        this.f18564l = a0Var;
        u0.y(oVar, "SentryFrameMetricsCollector is required");
        this.f18560g = oVar;
    }

    public final C0354g0 a(List list, boolean z9) {
        Throwable th;
        C1245q a3 = this.f18567o.a();
        try {
            boolean z10 = this.f18566n;
            ILogger iLogger = this.f18565m;
            if (!z10) {
                iLogger.h(S1.WARNING, "Profiler not running", new Object[0]);
                a3.close();
                return null;
            }
            try {
                Debug.stopMethodTracing();
            } catch (Throwable th2) {
                this.f18566n = false;
                throw th2;
            }
            this.f18566n = false;
            this.f18560g.a(this.f18559f);
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            long elapsedCpuTime = Process.getElapsedCpuTime();
            if (this.f18558e == null) {
                iLogger.h(S1.ERROR, "Trace file does not exists", new Object[0]);
                a3.close();
                return null;
            }
            ArrayDeque arrayDeque = this.f18562i;
            boolean isEmpty = arrayDeque.isEmpty();
            HashMap hashMap = this.f18563k;
            if (!isEmpty) {
                hashMap.put("slow_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", arrayDeque));
            }
            ArrayDeque arrayDeque2 = this.j;
            if (!arrayDeque2.isEmpty()) {
                hashMap.put("frozen_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", arrayDeque2));
            }
            ArrayDeque arrayDeque3 = this.f18561h;
            if (!arrayDeque3.isEmpty()) {
                hashMap.put("screen_frame_rates", new io.sentry.profilemeasurements.a("hz", arrayDeque3));
            }
            b(list);
            Future future = this.f18557d;
            if (future != null) {
                future.cancel(true);
                this.f18557d = null;
            }
            C0354g0 g0Var = new C0354g0(elapsedRealtimeNanos, elapsedCpuTime, z9, this.f18558e, hashMap);
            a3.close();
            return g0Var;
        } catch (Throwable th3) {
            th.addSuppressed(th3);
        }
        throw th;
    }

    public final void b(List list) {
        long elapsedRealtimeNanos = (SystemClock.elapsedRealtimeNanos() - this.f18554a) - TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        if (list != null) {
            ArrayDeque arrayDeque = new ArrayDeque(list.size());
            ArrayDeque arrayDeque2 = new ArrayDeque(list.size());
            ArrayDeque arrayDeque3 = new ArrayDeque(list.size());
            synchronized (list) {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        X0 x02 = (X0) it.next();
                        C1223l lVar = x02.f18182b;
                        j jVar = x02.f18181a;
                        if (lVar != null) {
                            arrayDeque3.add(new b(Long.valueOf(lVar.f19022b.d() + elapsedRealtimeNanos), Double.valueOf(lVar.f19021a), lVar.f19022b));
                        }
                        if (jVar != null && jVar.f15665a > -1) {
                            arrayDeque.add(new b(Long.valueOf(((Y1) jVar.f15667c).d() + elapsedRealtimeNanos), Long.valueOf(jVar.f15665a), (Y1) jVar.f15667c));
                        }
                        if (jVar != null && jVar.f15666b > -1) {
                            arrayDeque2.add(new b(Long.valueOf(((Y1) jVar.f15667c).d() + elapsedRealtimeNanos), Long.valueOf(jVar.f15666b), (Y1) jVar.f15667c));
                        }
                    }
                } finally {
                    while (true) {
                    }
                }
            }
            if (!arrayDeque3.isEmpty()) {
                this.f18563k.put("cpu_usage", new io.sentry.profilemeasurements.a("percent", arrayDeque3));
            }
            if (!arrayDeque.isEmpty()) {
                this.f18563k.put("memory_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque));
            }
            if (!arrayDeque2.isEmpty()) {
                this.f18563k.put("memory_native_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque2));
            }
        }
    }

    public final j c() {
        String str;
        C1245q a3 = this.f18567o.a();
        int i6 = this.f18556c;
        ILogger iLogger = this.f18565m;
        if (i6 == 0) {
            try {
                iLogger.h(S1.WARNING, "Disabling profiling because intervaUs is set to %d", Integer.valueOf(i6));
                a3.close();
                return null;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        } else if (this.f18566n) {
            iLogger.h(S1.WARNING, "Profiling has already started...", new Object[0]);
            a3.close();
            return null;
        } else {
            this.f18558e = new File(this.f18555b, C1807a.m().concat(".trace"));
            this.f18563k.clear();
            this.f18561h.clear();
            this.f18562i.clear();
            this.j.clear();
            o oVar = this.f18560g;
            C1174o oVar2 = new C1174o(this);
            if (!oVar.f18543g) {
                str = null;
            } else {
                str = C1807a.m();
                oVar.f18542f.put(str, oVar2);
                oVar.c();
            }
            this.f18559f = str;
            try {
                C1157a0 a0Var = this.f18564l;
                if (a0Var != null) {
                    this.f18557d = a0Var.p(new u((Object) this, 28), 30000);
                }
            } catch (RejectedExecutionException e9) {
                iLogger.q(S1.ERROR, "Failed to call the executor. Profiling will not be automatically finished. Did you call Sentry.close()?", e9);
            }
            this.f18554a = SystemClock.elapsedRealtimeNanos();
            Date f9 = u0.f();
            long elapsedCpuTime = Process.getElapsedCpuTime();
            try {
                Debug.startMethodTracingSampling(this.f18558e.getPath(), 3000000, i6);
                this.f18566n = true;
                j jVar = new j(this.f18554a, elapsedCpuTime, f9);
                a3.close();
                return jVar;
            } catch (Throwable th2) {
                a((List) null, false);
                iLogger.q(S1.ERROR, "Unable to start a profile: ", th2);
                this.f18566n = false;
                a3.close();
                return null;
            }
        }
        throw th;
    }
}
