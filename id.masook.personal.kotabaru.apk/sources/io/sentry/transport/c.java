package io.sentry.transport;

import V2.n;
import com.google.android.gms.internal.measurement.A1;
import g6.C1006w;
import io.sentry.C1219j1;
import io.sentry.C1226m;
import io.sentry.C1253t;
import io.sentry.E1;
import io.sentry.F;
import io.sentry.F1;
import io.sentry.G1;
import io.sentry.G2;
import io.sentry.H;
import io.sentry.ILogger;
import io.sentry.K1;
import io.sentry.S1;
import io.sentry.hints.d;
import io.sentry.hints.g;
import io.sentry.hints.j;
import io.sentry.m2;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import k4.u0;

public final class c implements f {

    /* renamed from: a  reason: collision with root package name */
    public final m f19421a;

    /* renamed from: b  reason: collision with root package name */
    public final io.sentry.cache.c f19422b;

    /* renamed from: c  reason: collision with root package name */
    public final m2 f19423c;

    /* renamed from: d  reason: collision with root package name */
    public final o f19424d;

    /* renamed from: e  reason: collision with root package name */
    public final g f19425e;

    /* renamed from: f  reason: collision with root package name */
    public final e f19426f;

    /* renamed from: g  reason: collision with root package name */
    public volatile b f19427g = null;

    public c(m2 m2Var, o oVar, g gVar, n nVar) {
        int maxQueueSize = m2Var.getMaxQueueSize();
        io.sentry.cache.c envelopeDiskCache = m2Var.getEnvelopeDiskCache();
        ILogger logger = m2Var.getLogger();
        F1 dateProvider = m2Var.getDateProvider();
        m mVar = new m(maxQueueSize, new H(5), new a(envelopeDiskCache, logger), logger, dateProvider);
        e eVar = new e(m2Var, nVar, oVar);
        this.f19421a = mVar;
        io.sentry.cache.c envelopeDiskCache2 = m2Var.getEnvelopeDiskCache();
        u0.y(envelopeDiskCache2, "envelopeCache is required");
        this.f19422b = envelopeDiskCache2;
        this.f19423c = m2Var;
        this.f19424d = oVar;
        u0.y(gVar, "transportGate is required");
        this.f19425e = gVar;
        this.f19426f = eVar;
    }

    public final o A() {
        return this.f19424d;
    }

    public final boolean D() {
        boolean z9;
        boolean z10;
        o oVar = this.f19424d;
        oVar.getClass();
        ((d) oVar.f19445b).getClass();
        Date date = new Date(System.currentTimeMillis());
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) oVar.f19447d;
        Iterator it = concurrentHashMap.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                z9 = false;
                break;
            }
            Date date2 = (Date) concurrentHashMap.get((C1226m) it.next());
            if (date2 != null && !date.after(date2)) {
                z9 = true;
                break;
            }
        }
        m mVar = this.f19421a;
        E1 e12 = mVar.f19440b;
        if (e12 != null && mVar.f19442d.a().b(e12) < 2000000000) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z9 || z10) {
            return false;
        }
        return true;
    }

    public final void close() {
        f(false);
    }

    public final void f(boolean z9) {
        long j;
        this.f19424d.close();
        this.f19421a.shutdown();
        this.f19423c.getLogger().h(S1.DEBUG, "Shutting down", new Object[0]);
        if (z9) {
            j = 0;
        } else {
            try {
                j = this.f19423c.getFlushTimeoutMillis();
            } catch (InterruptedException unused) {
                this.f19423c.getLogger().h(S1.DEBUG, "Thread interrupted while closing the connection.", new Object[0]);
                Thread.currentThread().interrupt();
                return;
            }
        }
        if (!this.f19421a.awaitTermination(j, TimeUnit.MILLISECONDS)) {
            ILogger logger = this.f19423c.getLogger();
            S1 s12 = S1.WARNING;
            logger.h(s12, "Failed to shutdown the async connection async sender  within " + j + " ms. Trying to force it now.", new Object[0]);
            this.f19421a.shutdownNow();
            if (this.f19427g != null) {
                this.f19421a.getRejectedExecutionHandler().rejectedExecution(this.f19427g, this.f19421a);
            }
        }
    }

    public final void k(long j) {
        m mVar = this.f19421a;
        mVar.getClass();
        try {
            C1006w wVar = mVar.f19443e;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            wVar.getClass();
            ((p) wVar.f16763a).tryAcquireSharedNanos(1, timeUnit.toNanos(j));
        } catch (InterruptedException e9) {
            mVar.f19441c.q(S1.ERROR, "Failed to wait till idle", e9);
            Thread.currentThread().interrupt();
        }
    }

    public final void q(C1219j1 j1Var) {
        s(j1Var, new F());
    }

    public final void s(C1219j1 j1Var, F f9) {
        boolean z9;
        io.sentry.cache.c cVar;
        C1219j1 j1Var2;
        C1226m mVar;
        C1219j1 j1Var3 = j1Var;
        F f10 = f9;
        boolean o5 = A1.o(f10, d.class);
        m2 m2Var = this.f19423c;
        io.sentry.cache.c cVar2 = this.f19422b;
        if (o5) {
            cVar = h.f19434a;
            m2Var.getLogger().h(S1.DEBUG, "Captured Envelope is already cached", new Object[0]);
            z9 = true;
        } else {
            cVar = cVar2;
            z9 = false;
        }
        o oVar = this.f19424d;
        oVar.getClass();
        List<K1> list = (List) j1Var3.f19016c;
        Iterator it = list.iterator();
        ArrayList arrayList = null;
        while (true) {
            boolean hasNext = it.hasNext();
            m2 m2Var2 = (m2) oVar.f19446c;
            if (hasNext) {
                K1 k12 = (K1) it.next();
                String itemType = k12.f18105a.f18113e.getItemType();
                itemType.getClass();
                char c9 = 65535;
                switch (itemType.hashCode()) {
                    case -1963501277:
                        if (itemType.equals("attachment")) {
                            c9 = 0;
                            break;
                        }
                        break;
                    case -1639516637:
                        if (itemType.equals("replay_video")) {
                            c9 = 1;
                            break;
                        }
                        break;
                    case -729715625:
                        if (itemType.equals("profile_chunk")) {
                            c9 = 2;
                            break;
                        }
                        break;
                    case -309425751:
                        if (itemType.equals("profile")) {
                            c9 = 3;
                            break;
                        }
                        break;
                    case -191501435:
                        if (itemType.equals("feedback")) {
                            c9 = 4;
                            break;
                        }
                        break;
                    case 107332:
                        if (itemType.equals("log")) {
                            c9 = 5;
                            break;
                        }
                        break;
                    case 96891546:
                        if (itemType.equals("event")) {
                            c9 = 6;
                            break;
                        }
                        break;
                    case 1536888764:
                        if (itemType.equals("check_in")) {
                            c9 = 7;
                            break;
                        }
                        break;
                    case 1984987798:
                        if (itemType.equals("session")) {
                            c9 = 8;
                            break;
                        }
                        break;
                    case 2141246174:
                        if (itemType.equals("transaction")) {
                            c9 = 9;
                            break;
                        }
                        break;
                }
                switch (c9) {
                    case 0:
                        mVar = C1226m.Attachment;
                        break;
                    case 1:
                        mVar = C1226m.Replay;
                        break;
                    case 2:
                        mVar = C1226m.ProfileChunkUi;
                        break;
                    case 3:
                        mVar = C1226m.Profile;
                        break;
                    case 4:
                        mVar = C1226m.Feedback;
                        break;
                    case 5:
                        mVar = C1226m.LogItem;
                        break;
                    case 6:
                        mVar = C1226m.Error;
                        break;
                    case 7:
                        mVar = C1226m.Monitor;
                        break;
                    case 8:
                        mVar = C1226m.Session;
                        break;
                    case 9:
                        mVar = C1226m.Transaction;
                        break;
                    default:
                        mVar = C1226m.Unknown;
                        break;
                }
                if (oVar.b(mVar)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(k12);
                    m2Var2.getClientReportRecorder().h(io.sentry.clientreport.d.RATELIMIT_BACKOFF, k12);
                }
            } else {
                if (arrayList != null) {
                    m2Var2.getLogger().h(S1.WARNING, "%d envelope items will be dropped due rate limiting.", Integer.valueOf(arrayList.size()));
                    ArrayList arrayList2 = new ArrayList();
                    for (K1 k13 : list) {
                        if (!arrayList.contains(k13)) {
                            arrayList2.add(k13);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        m2Var2.getLogger().h(S1.WARNING, "Envelope discarded due all items rate limited.", new Object[0]);
                        Object m4 = A1.m(f9);
                        if (j.class.isInstance(A1.m(f9)) && m4 != null) {
                            ((j) m4).b(false);
                        }
                        Object m9 = A1.m(f9);
                        if (g.class.isInstance(A1.m(f9)) && m9 != null) {
                            ((g) m9).e(false);
                        }
                        Object m10 = A1.m(f9);
                        if (io.sentry.hints.c.class.isInstance(A1.m(f9)) && m10 != null) {
                            ((io.sentry.hints.c) m10).f18967a.countDown();
                            m2Var2.getLogger().h(S1.DEBUG, "Disk flush envelope fired due to rate limit", new Object[0]);
                        }
                        j1Var2 = null;
                    } else {
                        j1Var2 = new C1219j1((G1) j1Var3.f19015b, (List) arrayList2);
                    }
                } else {
                    j1Var2 = j1Var3;
                }
                if (j1Var2 != null) {
                    if (G2.class.isInstance(A1.m(f9))) {
                        j1Var2 = m2Var.getClientReportRecorder().j(j1Var2);
                    }
                    Future submit = this.f19421a.submit(new b(this, j1Var2, f10, cVar));
                    if (submit == null || !submit.isCancelled()) {
                        Object m11 = A1.m(f9);
                        if (C1253t.class.isInstance(A1.m(f9)) && m11 != null) {
                            C1253t tVar = (C1253t) m11;
                            tVar.f19394g.add(tVar.f19393f);
                            m2Var.getLogger().h(S1.DEBUG, "Envelope enqueued", new Object[0]);
                            return;
                        }
                        return;
                    }
                    m2Var.getClientReportRecorder().k(io.sentry.clientreport.d.QUEUE_OVERFLOW, j1Var2);
                    return;
                } else if (z9) {
                    cVar2.e(j1Var3);
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
