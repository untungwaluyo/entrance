package com.facetec.sdk;

import android.os.Process;
import android.os.SystemClock;
import com.facetec.sdk.qa;
import com.facetec.sdk.qb;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class qc implements Closeable {

    /* renamed from: B  reason: collision with root package name */
    private static /* synthetic */ boolean f12741B = true;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static final ExecutorService f12742r = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), or.b("OkHttp Http2Connection", true));

    /* renamed from: C  reason: collision with root package name */
    private Socket f12743C;

    /* renamed from: a  reason: collision with root package name */
    final a f12744a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f12745b;

    /* renamed from: c  reason: collision with root package name */
    final String f12746c;

    /* renamed from: d  reason: collision with root package name */
    int f12747d;

    /* renamed from: e  reason: collision with root package name */
    final Map<Integer, qa> f12748e = new LinkedHashMap();
    /* access modifiers changed from: package-private */

    /* renamed from: f  reason: collision with root package name */
    public final ScheduledExecutorService f12749f;

    /* renamed from: g  reason: collision with root package name */
    long f12750g = 0;

    /* renamed from: h  reason: collision with root package name */
    final qd f12751h;

    /* renamed from: i  reason: collision with root package name */
    long f12752i = 0;
    int j;

    /* renamed from: k  reason: collision with root package name */
    long f12753k = 0;

    /* renamed from: l  reason: collision with root package name */
    public final py f12754l;

    /* renamed from: m  reason: collision with root package name */
    final qf f12755m;

    /* renamed from: n  reason: collision with root package name */
    public qf f12756n = new qf();

    /* renamed from: o  reason: collision with root package name */
    long f12757o;

    /* renamed from: p  reason: collision with root package name */
    public b f12758p;

    /* renamed from: q  reason: collision with root package name */
    private final ExecutorService f12759q;

    /* renamed from: s  reason: collision with root package name */
    final Set<Integer> f12760s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public boolean f12761t;

    /* renamed from: u  reason: collision with root package name */
    private long f12762u = 0;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public long f12763v = 0;

    /* renamed from: w  reason: collision with root package name */
    private long f12764w = 0;
    /* access modifiers changed from: private */
    public long x = 0;

    /* renamed from: y  reason: collision with root package name */
    private long f12765y = 0;

    public static abstract class a {

        /* renamed from: n  reason: collision with root package name */
        public static final a f12798n = new a() {
            public final void d(qa qaVar) {
                qaVar.e(pv.REFUSED_STREAM);
            }
        };

        public abstract void d(qa qaVar);

        public void e(qc qcVar) {
        }
    }

    public static class c {

        /* renamed from: g  reason: collision with root package name */
        public static int f12815g;
        public static int j;

        /* renamed from: a  reason: collision with root package name */
        public qy f12816a;

        /* renamed from: b  reason: collision with root package name */
        public a f12817b = a.f12798n;

        /* renamed from: c  reason: collision with root package name */
        public String f12818c;

        /* renamed from: d  reason: collision with root package name */
        public ra f12819d;

        /* renamed from: e  reason: collision with root package name */
        public Socket f12820e;

        /* renamed from: f  reason: collision with root package name */
        boolean f12821f = true;

        /* renamed from: h  reason: collision with root package name */
        qd f12822h = qd.f12832b;

        /* renamed from: i  reason: collision with root package name */
        public int f12823i;

        public static int a() {
            int i6 = f12815g;
            int i9 = i6 % 6406010;
            f12815g = i6 + 1;
            if (i9 != 0) {
                return j;
            }
            int activeCount = Thread.activeCount();
            j = activeCount;
            return activeCount;
        }
    }

    public final class d extends oq {

        /* renamed from: b  reason: collision with root package name */
        public static int f12824b;

        /* renamed from: e  reason: collision with root package name */
        public static int f12825e;

        /* renamed from: c  reason: collision with root package name */
        private boolean f12826c = true;

        /* renamed from: h  reason: collision with root package name */
        private int f12828h;
        private int j;

        public d(int i6, int i9) {
            super("OkHttp %s ping %08x%08x", qc.this.f12746c, Integer.valueOf(i6), Integer.valueOf(i9));
            this.j = i6;
            this.f12828h = i9;
        }

        public static int a() {
            int i6 = f12824b;
            int i9 = i6 % 7288034;
            f12824b = i6 + 1;
            if (i9 != 0) {
                return f12825e;
            }
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            f12825e = elapsedCpuTime;
            return elapsedCpuTime;
        }

        public final void b() {
            qc.this.a(this.f12826c, this.j, this.f12828h);
        }
    }

    public final class e extends oq {

        /* renamed from: c  reason: collision with root package name */
        public static int f12829c;

        /* renamed from: e  reason: collision with root package name */
        public static int f12830e;

        public e() {
            super("OkHttp %s ping", qc.this.f12746c);
        }

        public static int a() {
            int i6 = f12829c;
            int i9 = i6 % 7789759;
            f12829c = i6 + 1;
            if (i9 != 0) {
                return f12830e;
            }
            int uptimeMillis = (int) SystemClock.uptimeMillis();
            f12830e = uptimeMillis;
            return uptimeMillis;
        }

        public final void b() {
            boolean z9;
            synchronized (qc.this) {
                if (qc.this.x < qc.this.f12763v) {
                    z9 = true;
                } else {
                    qc.b(qc.this);
                    z9 = false;
                }
            }
            if (z9) {
                qc.this.a();
            } else {
                qc.this.a(false, 1, 0);
            }
        }
    }

    public qc(c cVar) {
        int i6;
        c cVar2 = cVar;
        qf qfVar = new qf();
        this.f12755m = qfVar;
        this.f12760s = new LinkedHashSet();
        this.f12751h = cVar2.f12822h;
        boolean z9 = cVar2.f12821f;
        this.f12745b = z9;
        this.f12744a = cVar2.f12817b;
        if (z9) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        this.j = i6;
        if (z9) {
            this.j = i6 + 2;
        }
        if (z9) {
            this.f12756n.e(7, 16777216);
        }
        String str = cVar2.f12818c;
        this.f12746c = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, or.b(or.b("OkHttp %s Writer", str), false));
        this.f12749f = scheduledThreadPoolExecutor;
        if (cVar2.f12823i != 0) {
            e eVar = new e();
            int i9 = cVar2.f12823i;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(eVar, (long) i9, (long) i9, TimeUnit.MILLISECONDS);
        }
        this.f12759q = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), or.b(or.b("OkHttp %s Push Observer", str), true));
        qfVar.e(7, 65535);
        qfVar.e(5, 16384);
        this.f12757o = (long) qfVar.e();
        this.f12743C = cVar2.f12820e;
        this.f12754l = new py(cVar2.f12819d, z9);
        this.f12758p = new b(new qb(cVar2.f12816a, z9));
    }

    public static /* synthetic */ long b(qc qcVar) {
        long j5 = qcVar.f12763v;
        qcVar.f12763v = 1 + j5;
        return j5;
    }

    public static boolean e(int i6) {
        return i6 != 0 && (i6 & 1) == 0;
    }

    public static /* synthetic */ long f(qc qcVar) {
        long j5 = qcVar.f12762u;
        qcVar.f12762u = 1 + j5;
        return j5;
    }

    public static /* synthetic */ long h(qc qcVar) {
        long j5 = qcVar.x;
        qcVar.x = 1 + j5;
        return j5;
    }

    public static /* synthetic */ long i(qc qcVar) {
        long j5 = qcVar.f12752i;
        qcVar.f12752i = 1 + j5;
        return j5;
    }

    public final void close() {
        d(pv.NO_ERROR, pv.CANCEL);
    }

    public final synchronized qa a(int i6) {
        return this.f12748e.get(Integer.valueOf(i6));
    }

    public final synchronized qa b(int i6) {
        qa remove;
        remove = this.f12748e.remove(Integer.valueOf(i6));
        notifyAll();
        return remove;
    }

    public final synchronized int c() {
        qf qfVar = this.f12755m;
        if ((qfVar.f12838e & 16) == 0) {
            return Integer.MAX_VALUE;
        }
        return qfVar.f12837c[4];
    }

    public final void d(int i6, pv pvVar) {
        try {
            final int i9 = i6;
            final pv pvVar2 = pvVar;
            this.f12749f.execute(new oq("OkHttp %s stream %d", new Object[]{this.f12746c, Integer.valueOf(i6)}) {

                /* renamed from: b  reason: collision with root package name */
                public static int f12766b;

                /* renamed from: e  reason: collision with root package name */
                public static int f12767e;

                public static int c() {
                    int i6 = f12766b;
                    int i9 = i6 % 9464933;
                    f12766b = i6 + 1;
                    if (i9 != 0) {
                        return f12767e;
                    }
                    int freeMemory = (int) Runtime.getRuntime().freeMemory();
                    f12767e = freeMemory;
                    return freeMemory;
                }

                public final void b() {
                    try {
                        qc.this.b(i9, pvVar2);
                    } catch (IOException unused) {
                        qc.this.a();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0044 A[Catch:{ all -> 0x0013 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.facetec.sdk.qa a(java.util.List<com.facetec.sdk.pt> r11, boolean r12) {
        /*
            r10 = this;
            r6 = r12 ^ 1
            com.facetec.sdk.py r7 = r10.f12754l
            monitor-enter(r7)
            monitor-enter(r10)     // Catch:{ all -> 0x005c }
            int r0 = r10.j     // Catch:{ all -> 0x0013 }
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L_0x0015
            com.facetec.sdk.pv r0 = com.facetec.sdk.pv.REFUSED_STREAM     // Catch:{ all -> 0x0013 }
            r10.c((com.facetec.sdk.pv) r0)     // Catch:{ all -> 0x0013 }
            goto L_0x0015
        L_0x0013:
            r11 = move-exception
            goto L_0x0064
        L_0x0015:
            boolean r0 = r10.f12761t     // Catch:{ all -> 0x0013 }
            if (r0 != 0) goto L_0x005e
            int r8 = r10.j     // Catch:{ all -> 0x0013 }
            int r0 = r8 + 2
            r10.j = r0     // Catch:{ all -> 0x0013 }
            com.facetec.sdk.qa r9 = new com.facetec.sdk.qa     // Catch:{ all -> 0x0013 }
            r4 = 0
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0013 }
            if (r12 == 0) goto L_0x003d
            long r0 = r10.f12757o     // Catch:{ all -> 0x0013 }
            r2 = 0
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 == 0) goto L_0x003d
            long r0 = r9.f12703d     // Catch:{ all -> 0x0013 }
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 != 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r12 = 0
            goto L_0x003e
        L_0x003d:
            r12 = 1
        L_0x003e:
            boolean r0 = r9.e()     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x004d
            java.util.Map<java.lang.Integer, com.facetec.sdk.qa> r0 = r10.f12748e     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0013 }
            r0.put(r1, r9)     // Catch:{ all -> 0x0013 }
        L_0x004d:
            monitor-exit(r10)     // Catch:{ all -> 0x0013 }
            com.facetec.sdk.py r0 = r10.f12754l     // Catch:{ all -> 0x005c }
            r0.a(r6, r8, r11)     // Catch:{ all -> 0x005c }
            monitor-exit(r7)     // Catch:{ all -> 0x005c }
            if (r12 == 0) goto L_0x005b
            com.facetec.sdk.py r11 = r10.f12754l
            r11.b()
        L_0x005b:
            return r9
        L_0x005c:
            r11 = move-exception
            goto L_0x0066
        L_0x005e:
            com.facetec.sdk.pu r11 = new com.facetec.sdk.pu     // Catch:{ all -> 0x0013 }
            r11.<init>()     // Catch:{ all -> 0x0013 }
            throw r11     // Catch:{ all -> 0x0013 }
        L_0x0064:
            monitor-exit(r10)     // Catch:{ all -> 0x005c }
            throw r11     // Catch:{ all -> 0x005c }
        L_0x0066:
            monitor-exit(r7)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qc.a(java.util.List, boolean):com.facetec.sdk.qa");
    }

    public final void d(pv pvVar, pv pvVar2) {
        if (f12741B || !Thread.holdsLock(this)) {
            qa[] qaVarArr = null;
            try {
                c(pvVar);
                e = null;
            } catch (IOException e9) {
                e = e9;
            }
            synchronized (this) {
                try {
                    if (!this.f12748e.isEmpty()) {
                        qaVarArr = (qa[]) this.f12748e.values().toArray(new qa[this.f12748e.size()]);
                        this.f12748e.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (qaVarArr != null) {
                for (qa e10 : qaVarArr) {
                    try {
                        e10.e(pvVar2);
                    } catch (IOException e11) {
                        if (e != null) {
                            e = e11;
                        }
                    }
                }
            }
            try {
                this.f12754l.close();
            } catch (IOException e12) {
                if (e == null) {
                    e = e12;
                }
            }
            try {
                this.f12743C.close();
            } catch (IOException e13) {
                e = e13;
            }
            this.f12749f.shutdown();
            this.f12759q.shutdown();
            if (e != null) {
                throw e;
            }
            return;
        }
        throw new AssertionError();
    }

    public final synchronized void e(long j5) {
        long j9 = this.f12765y + j5;
        this.f12765y = j9;
        if (j9 >= ((long) (this.f12756n.e() / 2))) {
            c(0, this.f12765y);
            this.f12765y = 0;
        }
    }

    public class b extends oq implements qb.c {

        /* renamed from: c  reason: collision with root package name */
        public static int f12799c;

        /* renamed from: e  reason: collision with root package name */
        public static int f12800e;

        /* renamed from: g  reason: collision with root package name */
        private qb f12802g;

        public b(qb qbVar) {
            super("OkHttp %s", qc.this.f12746c);
            this.f12802g = qbVar;
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(4:34|35|36|37) */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0062, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0063, code lost:
            r9 = r1;
            r1 = r0;
            r0 = r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
            r0 = com.facetec.sdk.pv.f12587c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            r10.f12801b.d(r0, r0);
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:34:0x0077 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b() {
            /*
                r10 = this;
                r0 = 1
                r1 = 0
                com.facetec.sdk.pv r2 = com.facetec.sdk.pv.INTERNAL_ERROR
                com.facetec.sdk.qb r3 = r10.f12802g     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                boolean r4 = r3.f12729a     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                if (r4 == 0) goto L_0x001d
                boolean r0 = r3.a(r0, r10)     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                if (r0 == 0) goto L_0x0011
                goto L_0x004b
            L_0x0011:
                java.lang.String r0 = "Required SETTINGS preface not received"
                java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                java.io.IOException r0 = com.facetec.sdk.px.a(r0, r1)     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                throw r0     // Catch:{ IOException -> 0x0076, all -> 0x001a }
            L_0x001a:
                r0 = move-exception
                r1 = r2
                goto L_0x007f
            L_0x001d:
                com.facetec.sdk.qy r3 = r3.f12732e     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                com.facetec.sdk.qz r4 = com.facetec.sdk.px.f12629d     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                int r5 = r4.i()     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                long r5 = (long) r5     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                com.facetec.sdk.qz r3 = r3.c((long) r5)     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                java.util.logging.Logger r5 = com.facetec.sdk.qb.f12728d     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                java.util.logging.Level r6 = java.util.logging.Level.FINE     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                boolean r6 = r5.isLoggable(r6)     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                if (r6 == 0) goto L_0x0045
                java.lang.String r6 = "<< CONNECTION %s"
                java.lang.String r7 = r3.c()     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                java.lang.Object[] r8 = new java.lang.Object[r0]     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                r8[r1] = r7     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                java.lang.String r6 = com.facetec.sdk.or.b((java.lang.String) r6, (java.lang.Object[]) r8)     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                r5.fine(r6)     // Catch:{ IOException -> 0x0076, all -> 0x001a }
            L_0x0045:
                boolean r4 = r4.equals(r3)     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                if (r4 == 0) goto L_0x0067
            L_0x004b:
                com.facetec.sdk.qb r0 = r10.f12802g     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                boolean r0 = r0.a(r1, r10)     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                if (r0 != 0) goto L_0x004b
                com.facetec.sdk.pv r0 = com.facetec.sdk.pv.NO_ERROR     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                com.facetec.sdk.pv r1 = com.facetec.sdk.pv.CANCEL     // Catch:{ IOException -> 0x0077 }
                com.facetec.sdk.qc r2 = com.facetec.sdk.qc.this     // Catch:{ IOException -> 0x005c }
                r2.d((com.facetec.sdk.pv) r0, (com.facetec.sdk.pv) r1)     // Catch:{ IOException -> 0x005c }
            L_0x005c:
                com.facetec.sdk.qb r0 = r10.f12802g
                com.facetec.sdk.or.b((java.io.Closeable) r0)
                return
            L_0x0062:
                r1 = move-exception
                r9 = r1
                r1 = r0
                r0 = r9
                goto L_0x007f
            L_0x0067:
                java.lang.String r4 = "Expected a connection header but was %s"
                java.lang.String r3 = r3.b()     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                r0[r1] = r3     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                java.io.IOException r0 = com.facetec.sdk.px.a(r4, r0)     // Catch:{ IOException -> 0x0076, all -> 0x001a }
                throw r0     // Catch:{ IOException -> 0x0076, all -> 0x001a }
            L_0x0076:
                r0 = r2
            L_0x0077:
                com.facetec.sdk.pv r0 = com.facetec.sdk.pv.PROTOCOL_ERROR     // Catch:{ all -> 0x0062 }
                com.facetec.sdk.qc r1 = com.facetec.sdk.qc.this     // Catch:{ IOException -> 0x005c }
                r1.d((com.facetec.sdk.pv) r0, (com.facetec.sdk.pv) r0)     // Catch:{ IOException -> 0x005c }
                goto L_0x005c
            L_0x007f:
                com.facetec.sdk.qc r3 = com.facetec.sdk.qc.this     // Catch:{ IOException -> 0x0084 }
                r3.d((com.facetec.sdk.pv) r1, (com.facetec.sdk.pv) r2)     // Catch:{ IOException -> 0x0084 }
            L_0x0084:
                com.facetec.sdk.qb r1 = r10.f12802g
                com.facetec.sdk.or.b((java.io.Closeable) r1)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qc.b.b():void");
        }

        public final void c(int i6, pv pvVar) {
            if (qc.e(i6)) {
                qc qcVar = qc.this;
                qcVar.a((oq) new oq("OkHttp %s Push Reset[%s]", new Object[]{qcVar.f12746c, Integer.valueOf(i6)}, i6, pvVar) {

                    /* renamed from: c  reason: collision with root package name */
                    public static int f12794c;

                    /* renamed from: e  reason: collision with root package name */
                    public static int f12795e;

                    /* renamed from: b  reason: collision with root package name */
                    private /* synthetic */ int f12796b;

                    /* renamed from: h  reason: collision with root package name */
                    private /* synthetic */ pv f12797h;

                    {
                        this.f12796b = r4;
                        this.f12797h = r5;
                    }

                    public static int a() {
                        int i6 = f12794c;
                        int i9 = i6 % 5762609;
                        f12794c = i6 + 1;
                        if (i9 != 0) {
                            return f12795e;
                        }
                        int priority = Thread.currentThread().getPriority();
                        f12795e = priority;
                        return priority;
                    }

                    public final void b() {
                        qc qcVar = qc.this;
                        qd qdVar = qcVar.f12751h;
                        synchronized (qcVar) {
                            qc.this.f12760s.remove(Integer.valueOf(this.f12796b));
                        }
                    }
                });
                return;
            }
            qa b9 = qc.this.b(i6);
            if (b9 != null) {
                b9.b(pvVar);
            }
        }

        public final void d(int i6, long j) {
            if (i6 == 0) {
                synchronized (qc.this) {
                    qc qcVar = qc.this;
                    qcVar.f12757o += j;
                    qcVar.notifyAll();
                }
                return;
            }
            qa a3 = qc.this.a(i6);
            if (a3 != null) {
                synchronized (a3) {
                    a3.e(j);
                }
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:30:0x008d, code lost:
            if (com.facetec.sdk.qa.f12699m != false) goto L_0x009c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0093, code lost:
            if (java.lang.Thread.holdsLock(r4) != false) goto L_0x0096;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x009b, code lost:
            throw new java.lang.AssertionError();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x009c, code lost:
            monitor-enter(r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            r4.j = true;
            r4.f12704e.add(com.facetec.sdk.or.c(r15));
            r14 = r4.e();
            r4.notifyAll();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00af, code lost:
            monitor-exit(r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b0, code lost:
            if (r14 != false) goto L_0x00b9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x00b2, code lost:
            r4.f12701b.b(r4.f12702c);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x00b9, code lost:
            if (r13 == false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00bb, code lost:
            r4.j();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void e(boolean r13, int r14, java.util.List<com.facetec.sdk.pt> r15) {
            /*
                r12 = this;
                r0 = 0
                r1 = 1
                r2 = 2
                boolean r3 = com.facetec.sdk.qc.e((int) r14)
                if (r3 == 0) goto L_0x0027
                com.facetec.sdk.qc r3 = com.facetec.sdk.qc.this
                com.facetec.sdk.qc$3 r11 = new com.facetec.sdk.qc$3     // Catch:{ RejectedExecutionException -> 0x0026 }
                java.lang.String r6 = "OkHttp %s Push Headers[%s]"
                java.lang.String r4 = r3.f12746c     // Catch:{ RejectedExecutionException -> 0x0026 }
                java.lang.Integer r5 = java.lang.Integer.valueOf(r14)     // Catch:{ RejectedExecutionException -> 0x0026 }
                java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ RejectedExecutionException -> 0x0026 }
                r7[r0] = r4     // Catch:{ RejectedExecutionException -> 0x0026 }
                r7[r1] = r5     // Catch:{ RejectedExecutionException -> 0x0026 }
                r4 = r11
                r5 = r3
                r8 = r14
                r9 = r15
                r10 = r13
                r4.<init>(r6, r7, r8, r9, r10)     // Catch:{ RejectedExecutionException -> 0x0026 }
                r3.a((com.facetec.sdk.oq) r11)     // Catch:{ RejectedExecutionException -> 0x0026 }
            L_0x0026:
                return
            L_0x0027:
                com.facetec.sdk.qc r3 = com.facetec.sdk.qc.this
                monitor-enter(r3)
                com.facetec.sdk.qc r4 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x003c }
                com.facetec.sdk.qa r4 = r4.a((int) r14)     // Catch:{ all -> 0x003c }
                if (r4 != 0) goto L_0x008a
                com.facetec.sdk.qc r4 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x003c }
                boolean r4 = r4.f12761t     // Catch:{ all -> 0x003c }
                if (r4 == 0) goto L_0x003f
                monitor-exit(r3)     // Catch:{ all -> 0x003c }
                return
            L_0x003c:
                r13 = move-exception
                goto L_0x00c2
            L_0x003f:
                com.facetec.sdk.qc r4 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x003c }
                int r5 = r4.f12747d     // Catch:{ all -> 0x003c }
                if (r14 > r5) goto L_0x0047
                monitor-exit(r3)     // Catch:{ all -> 0x003c }
                return
            L_0x0047:
                int r5 = r14 % 2
                int r4 = r4.j     // Catch:{ all -> 0x003c }
                int r4 = r4 % r2
                if (r5 != r4) goto L_0x0050
                monitor-exit(r3)     // Catch:{ all -> 0x003c }
                return
            L_0x0050:
                com.facetec.sdk.od r9 = com.facetec.sdk.or.c((java.util.List<com.facetec.sdk.pt>) r15)     // Catch:{ all -> 0x003c }
                com.facetec.sdk.qa r15 = new com.facetec.sdk.qa     // Catch:{ all -> 0x003c }
                com.facetec.sdk.qc r6 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x003c }
                r7 = 0
                r4 = r15
                r5 = r14
                r8 = r13
                r4.<init>(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x003c }
                com.facetec.sdk.qc r13 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x003c }
                r13.f12747d = r14     // Catch:{ all -> 0x003c }
                java.util.Map<java.lang.Integer, com.facetec.sdk.qa> r13 = r13.f12748e     // Catch:{ all -> 0x003c }
                java.lang.Integer r4 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x003c }
                r13.put(r4, r15)     // Catch:{ all -> 0x003c }
                java.util.concurrent.ExecutorService r13 = com.facetec.sdk.qc.f12742r     // Catch:{ all -> 0x003c }
                com.facetec.sdk.qc$b$1 r4 = new com.facetec.sdk.qc$b$1     // Catch:{ all -> 0x003c }
                java.lang.String r5 = "OkHttp %s stream %d"
                com.facetec.sdk.qc r6 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x003c }
                java.lang.String r6 = r6.f12746c     // Catch:{ all -> 0x003c }
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x003c }
                java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x003c }
                r2[r0] = r6     // Catch:{ all -> 0x003c }
                r2[r1] = r14     // Catch:{ all -> 0x003c }
                r4.<init>(r5, r2, r15)     // Catch:{ all -> 0x003c }
                r13.execute(r4)     // Catch:{ all -> 0x003c }
                monitor-exit(r3)     // Catch:{ all -> 0x003c }
                return
            L_0x008a:
                monitor-exit(r3)
                boolean r14 = com.facetec.sdk.qa.f12699m
                if (r14 != 0) goto L_0x009c
                boolean r14 = java.lang.Thread.holdsLock(r4)
                if (r14 != 0) goto L_0x0096
                goto L_0x009c
            L_0x0096:
                java.lang.AssertionError r13 = new java.lang.AssertionError
                r13.<init>()
                throw r13
            L_0x009c:
                monitor-enter(r4)
                r4.j = r1     // Catch:{ all -> 0x00bf }
                java.util.Deque<com.facetec.sdk.od> r14 = r4.f12704e     // Catch:{ all -> 0x00bf }
                com.facetec.sdk.od r15 = com.facetec.sdk.or.c((java.util.List<com.facetec.sdk.pt>) r15)     // Catch:{ all -> 0x00bf }
                r14.add(r15)     // Catch:{ all -> 0x00bf }
                boolean r14 = r4.e()     // Catch:{ all -> 0x00bf }
                r4.notifyAll()     // Catch:{ all -> 0x00bf }
                monitor-exit(r4)     // Catch:{ all -> 0x00bf }
                if (r14 != 0) goto L_0x00b9
                com.facetec.sdk.qc r14 = r4.f12701b
                int r15 = r4.f12702c
                r14.b((int) r15)
            L_0x00b9:
                if (r13 == 0) goto L_0x00be
                r4.j()
            L_0x00be:
                return
            L_0x00bf:
                r13 = move-exception
                monitor-exit(r4)
                throw r13
            L_0x00c2:
                monitor-exit(r3)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qc.b.e(boolean, int, java.util.List):void");
        }

        public final void c(final qf qfVar) {
            try {
                qc.this.f12749f.execute(new oq("OkHttp %s ACK Settings", new Object[]{qc.this.f12746c}) {

                    /* renamed from: c  reason: collision with root package name */
                    public static int f12811c;

                    /* renamed from: e  reason: collision with root package name */
                    public static int f12812e;

                    /* renamed from: b  reason: collision with root package name */
                    private /* synthetic */ boolean f12813b = false;

                    public static int d() {
                        int i6 = f12811c;
                        int i9 = i6 % 8205181;
                        f12811c = i6 + 1;
                        if (i9 != 0) {
                            return f12812e;
                        }
                        int uptimeMillis = (int) SystemClock.uptimeMillis();
                        f12812e = uptimeMillis;
                        return uptimeMillis;
                    }

                    /* JADX WARNING: type inference failed for: r7v11, types: [java.lang.Object[]] */
                    /* JADX WARNING: Can't wrap try/catch for region: R(8:2|3|f|26|27|29|30|31) */
                    /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0084 */
                    /* JADX WARNING: Multi-variable type inference failed */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final void b() {
                        /*
                            r10 = this;
                            r0 = 0
                            r1 = 1
                            com.facetec.sdk.qc$b r2 = com.facetec.sdk.qc.b.this
                            boolean r3 = r10.f12813b
                            com.facetec.sdk.qf r4 = r7
                            com.facetec.sdk.qc r5 = com.facetec.sdk.qc.this
                            com.facetec.sdk.py r5 = r5.f12754l
                            monitor-enter(r5)
                            com.facetec.sdk.qc r6 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x0082 }
                            monitor-enter(r6)     // Catch:{ all -> 0x0082 }
                            com.facetec.sdk.qc r7 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x0026 }
                            com.facetec.sdk.qf r7 = r7.f12755m     // Catch:{ all -> 0x0026 }
                            int r7 = r7.e()     // Catch:{ all -> 0x0026 }
                            if (r3 == 0) goto L_0x0029
                            com.facetec.sdk.qc r3 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x0026 }
                            com.facetec.sdk.qf r3 = r3.f12755m     // Catch:{ all -> 0x0026 }
                            r3.f12838e = r0     // Catch:{ all -> 0x0026 }
                            int[] r3 = r3.f12837c     // Catch:{ all -> 0x0026 }
                            java.util.Arrays.fill(r3, r0)     // Catch:{ all -> 0x0026 }
                            goto L_0x0029
                        L_0x0026:
                            r0 = move-exception
                            goto L_0x00b3
                        L_0x0029:
                            com.facetec.sdk.qc r3 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x0026 }
                            com.facetec.sdk.qf r3 = r3.f12755m     // Catch:{ all -> 0x0026 }
                            r8 = 0
                        L_0x002e:
                            r9 = 10
                            if (r8 >= r9) goto L_0x0041
                            boolean r9 = r4.a(r8)     // Catch:{ all -> 0x0026 }
                            if (r9 == 0) goto L_0x003f
                            int r9 = r4.c(r8)     // Catch:{ all -> 0x0026 }
                            r3.e(r8, r9)     // Catch:{ all -> 0x0026 }
                        L_0x003f:
                            int r8 = r8 + r1
                            goto L_0x002e
                        L_0x0041:
                            com.facetec.sdk.qc r3 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x0026 }
                            com.facetec.sdk.qf r3 = r3.f12755m     // Catch:{ all -> 0x0026 }
                            int r3 = r3.e()     // Catch:{ all -> 0x0026 }
                            r4 = -1
                            r8 = 0
                            if (r3 == r4) goto L_0x0075
                            if (r3 == r7) goto L_0x0075
                            int r3 = r3 - r7
                            long r3 = (long) r3     // Catch:{ all -> 0x0026 }
                            com.facetec.sdk.qc r7 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x0026 }
                            java.util.Map<java.lang.Integer, com.facetec.sdk.qa> r7 = r7.f12748e     // Catch:{ all -> 0x0026 }
                            boolean r7 = r7.isEmpty()     // Catch:{ all -> 0x0026 }
                            if (r7 != 0) goto L_0x0077
                            com.facetec.sdk.qc r7 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x0026 }
                            java.util.Map<java.lang.Integer, com.facetec.sdk.qa> r7 = r7.f12748e     // Catch:{ all -> 0x0026 }
                            java.util.Collection r7 = r7.values()     // Catch:{ all -> 0x0026 }
                            com.facetec.sdk.qc r8 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x0026 }
                            java.util.Map<java.lang.Integer, com.facetec.sdk.qa> r8 = r8.f12748e     // Catch:{ all -> 0x0026 }
                            int r8 = r8.size()     // Catch:{ all -> 0x0026 }
                            com.facetec.sdk.qa[] r8 = new com.facetec.sdk.qa[r8]     // Catch:{ all -> 0x0026 }
                            java.lang.Object[] r7 = r7.toArray(r8)     // Catch:{ all -> 0x0026 }
                            r8 = r7
                            com.facetec.sdk.qa[] r8 = (com.facetec.sdk.qa[]) r8     // Catch:{ all -> 0x0026 }
                            goto L_0x0077
                        L_0x0075:
                            r3 = 0
                        L_0x0077:
                            monitor-exit(r6)     // Catch:{ all -> 0x0026 }
                            com.facetec.sdk.qc r6 = com.facetec.sdk.qc.this     // Catch:{ IOException -> 0x0084 }
                            com.facetec.sdk.py r7 = r6.f12754l     // Catch:{ IOException -> 0x0084 }
                            com.facetec.sdk.qf r6 = r6.f12755m     // Catch:{ IOException -> 0x0084 }
                            r7.e(r6)     // Catch:{ IOException -> 0x0084 }
                            goto L_0x0089
                        L_0x0082:
                            r0 = move-exception
                            goto L_0x00b5
                        L_0x0084:
                            com.facetec.sdk.qc r6 = com.facetec.sdk.qc.this     // Catch:{ all -> 0x0082 }
                            r6.a()     // Catch:{ all -> 0x0082 }
                        L_0x0089:
                            monitor-exit(r5)     // Catch:{ all -> 0x0082 }
                            if (r8 == 0) goto L_0x009c
                            int r5 = r8.length
                            r6 = 0
                        L_0x008e:
                            if (r6 >= r5) goto L_0x009c
                            r7 = r8[r6]
                            monitor-enter(r7)
                            r7.e((long) r3)     // Catch:{ all -> 0x0099 }
                            monitor-exit(r7)     // Catch:{ all -> 0x0099 }
                            int r6 = r6 + r1
                            goto L_0x008e
                        L_0x0099:
                            r0 = move-exception
                            monitor-exit(r7)
                            throw r0
                        L_0x009c:
                            java.util.concurrent.ExecutorService r3 = com.facetec.sdk.qc.f12742r
                            com.facetec.sdk.qc$b$2 r4 = new com.facetec.sdk.qc$b$2
                            java.lang.String r5 = "OkHttp %s settings"
                            com.facetec.sdk.qc r6 = com.facetec.sdk.qc.this
                            java.lang.String r6 = r6.f12746c
                            java.lang.Object[] r1 = new java.lang.Object[r1]
                            r1[r0] = r6
                            r4.<init>(r5, r1)
                            r3.execute(r4)
                            return
                        L_0x00b3:
                            monitor-exit(r6)     // Catch:{ all -> 0x0082 }
                            throw r0     // Catch:{ all -> 0x0082 }
                        L_0x00b5:
                            monitor-exit(r5)
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qc.b.AnonymousClass4.b():void");
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        public final void c(boolean z9, int i6, int i9) {
            if (z9) {
                synchronized (qc.this) {
                    if (i6 == 1) {
                        try {
                            qc.h(qc.this);
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else if (i6 == 2) {
                        qc.i(qc.this);
                    } else if (i6 == 3) {
                        qc.f(qc.this);
                        qc.this.notifyAll();
                    }
                }
                return;
            }
            try {
                qc.this.f12749f.execute(new d(i6, i9));
            } catch (RejectedExecutionException unused) {
            }
        }

        public final void c(int i6, qz qzVar) {
            qa[] qaVarArr;
            qzVar.i();
            synchronized (qc.this) {
                qaVarArr = (qa[]) qc.this.f12748e.values().toArray(new qa[qc.this.f12748e.size()]);
                boolean unused = qc.this.f12761t = true;
            }
            for (qa qaVar : qaVarArr) {
                if (qaVar.b() > i6 && qaVar.a()) {
                    qaVar.b(pv.REFUSED_STREAM);
                    qc.this.b(qaVar.b());
                }
            }
        }

        public final void b(boolean z9, int i6, qy qyVar, int i9) {
            boolean z10;
            boolean z11;
            long j;
            int i10 = i6;
            qy qyVar2 = qyVar;
            int i11 = i9;
            if (qc.e(i6)) {
                qc qcVar = qc.this;
                qx qxVar = new qx();
                long j5 = (long) i11;
                qyVar2.d(j5);
                qyVar2.a(qxVar, j5);
                if (qxVar.e() == j5) {
                    qcVar.a((oq) new oq("OkHttp %s Push Data[%s]", new Object[]{qcVar.f12746c, Integer.valueOf(i6)}, i6, qxVar, i9, z9) {

                        /* renamed from: b  reason: collision with root package name */
                        public static int f12787b;

                        /* renamed from: e  reason: collision with root package name */
                        public static int f12788e;

                        /* renamed from: c  reason: collision with root package name */
                        private /* synthetic */ int f12789c;

                        /* renamed from: f  reason: collision with root package name */
                        private /* synthetic */ qx f12790f;

                        /* renamed from: g  reason: collision with root package name */
                        private /* synthetic */ int f12791g;

                        /* renamed from: h  reason: collision with root package name */
                        private /* synthetic */ boolean f12792h;

                        {
                            this.f12789c = r4;
                            this.f12790f = r5;
                            this.f12791g = r6;
                            this.f12792h = r7;
                        }

                        public static int a() {
                            int i6 = f12788e;
                            int i9 = i6 % 9669361;
                            f12788e = i6 + 1;
                            if (i9 != 0) {
                                return f12787b;
                            }
                            int priority = Thread.currentThread().getPriority();
                            f12787b = priority;
                            return priority;
                        }

                        public final void b() {
                            try {
                                qc.this.f12751h.d(this.f12790f, this.f12791g);
                                qc.this.f12754l.a(this.f12789c, pv.CANCEL);
                                synchronized (qc.this) {
                                    qc.this.f12760s.remove(Integer.valueOf(this.f12789c));
                                }
                            } catch (IOException unused) {
                            }
                        }
                    });
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(qxVar.e());
                sb.append(" != ");
                sb.append(i11);
                throw new IOException(sb.toString());
            }
            qa a3 = qc.this.a(i10);
            if (a3 == null) {
                qc.this.d(i10, pv.PROTOCOL_ERROR);
                long j9 = (long) i11;
                qc.this.e(j9);
                qyVar2.g(j9);
            } else if (qa.f12699m || !Thread.holdsLock(a3)) {
                qa.c cVar = a3.f12705f;
                long j10 = (long) i11;
                if (qa.c.f12721g || !Thread.holdsLock(qa.this)) {
                    while (true) {
                        if (j10 <= 0) {
                            break;
                        }
                        synchronized (qa.this) {
                            z10 = cVar.f12725d;
                            z11 = cVar.f12723b.e() + j10 > cVar.f12722a;
                        }
                        if (z11) {
                            qyVar2.g(j10);
                            qa.this.c(pv.FLOW_CONTROL_ERROR);
                            break;
                        } else if (z10) {
                            qyVar2.g(j10);
                            break;
                        } else {
                            long a7 = qyVar2.a(cVar.f12724c, j10);
                            if (a7 != -1) {
                                j10 -= a7;
                                synchronized (qa.this) {
                                    try {
                                        if (cVar.f12726e) {
                                            j = cVar.f12724c.e();
                                            cVar.f12724c.p();
                                        } else {
                                            boolean z12 = cVar.f12723b.e() == 0;
                                            cVar.f12723b.e((rq) cVar.f12724c);
                                            if (z12) {
                                                qa.this.notifyAll();
                                            }
                                            j = 0;
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (j > 0) {
                                    cVar.b(j);
                                }
                            } else {
                                throw new EOFException();
                            }
                        }
                    }
                    if (z9) {
                        a3.j();
                        return;
                    }
                    return;
                }
                throw new AssertionError();
            } else {
                throw new AssertionError();
            }
        }

        public static int c() {
            int i6 = f12800e;
            int i9 = i6 % 5051725;
            f12800e = i6 + 1;
            if (i9 != 0) {
                return f12799c;
            }
            int id2 = (int) Thread.currentThread().getId();
            f12799c = id2;
            return id2;
        }

        public final void b(int i6, List<pt> list) {
            qc qcVar = qc.this;
            synchronized (qcVar) {
                try {
                    if (qcVar.f12760s.contains(Integer.valueOf(i6))) {
                        qcVar.d(i6, pv.PROTOCOL_ERROR);
                        return;
                    }
                    qcVar.f12760s.add(Integer.valueOf(i6));
                    try {
                        qcVar.a((oq) new oq("OkHttp %s Push Request[%s]", new Object[]{qcVar.f12746c, Integer.valueOf(i6)}, i6, list) {

                            /* renamed from: b  reason: collision with root package name */
                            public static int f12782b;

                            /* renamed from: c  reason: collision with root package name */
                            public static int f12783c;

                            /* renamed from: e  reason: collision with root package name */
                            private /* synthetic */ int f12784e;

                            /* renamed from: f  reason: collision with root package name */
                            private /* synthetic */ List f12785f;

                            {
                                this.f12784e = r4;
                                this.f12785f = r5;
                            }

                            public static int d() {
                                int i6 = f12782b;
                                int i9 = i6 % 5374381;
                                f12782b = i6 + 1;
                                if (i9 != 0) {
                                    return f12783c;
                                }
                                int i10 = (int) Runtime.getRuntime().totalMemory();
                                f12783c = i10;
                                return i10;
                            }

                            public final void b() {
                                qc qcVar = qc.this;
                                qd qdVar = qcVar.f12751h;
                                try {
                                    qcVar.f12754l.a(this.f12784e, pv.CANCEL);
                                    synchronized (qc.this) {
                                        qc.this.f12760s.remove(Integer.valueOf(this.f12784e));
                                    }
                                } catch (IOException unused) {
                                }
                            }
                        });
                    } catch (RejectedExecutionException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void b(int i6, pv pvVar) {
        this.f12754l.a(i6, pvVar);
    }

    public final void c(int i6, long j5) {
        try {
            final int i9 = i6;
            final long j9 = j5;
            this.f12749f.execute(new oq("OkHttp Window Update %s stream %d", new Object[]{this.f12746c, Integer.valueOf(i6)}) {

                /* renamed from: c  reason: collision with root package name */
                public static int f12778c;

                /* renamed from: e  reason: collision with root package name */
                public static int f12779e;

                public static int d() {
                    int i6 = f12778c;
                    int i9 = i6 % 5241206;
                    f12778c = i6 + 1;
                    if (i9 != 0) {
                        return f12779e;
                    }
                    int id2 = (int) Thread.currentThread().getId();
                    f12779e = id2;
                    return id2;
                }

                public final void b() {
                    try {
                        qc.this.f12754l.a(i9, j9);
                    } catch (IOException unused) {
                        qc.this.a();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void b() {
        this.f12754l.b();
    }

    private void c(pv pvVar) {
        synchronized (this.f12754l) {
            synchronized (this) {
                if (!this.f12761t) {
                    this.f12761t = true;
                    int i6 = this.f12747d;
                    this.f12754l.c(i6, pvVar, or.f12337a);
                }
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:27|28|29) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.f12754l.f12633b);
        r6 = (long) r3;
        r8.f12757o -= r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0062, code lost:
        throw new java.io.InterruptedIOException();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0056 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(int r9, boolean r10, com.facetec.sdk.qx r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x000d
            com.facetec.sdk.py r12 = r8.f12754l
            r12.e(r10, r9, r11, r0)
            return
        L_0x000d:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x0065
            monitor-enter(r8)
        L_0x0012:
            long r3 = r8.f12757o     // Catch:{ InterruptedException -> 0x0056 }
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 > 0) goto L_0x0032
            java.util.Map<java.lang.Integer, com.facetec.sdk.qa> r3 = r8.f12748e     // Catch:{ InterruptedException -> 0x0056 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch:{ InterruptedException -> 0x0056 }
            boolean r3 = r3.containsKey(r4)     // Catch:{ InterruptedException -> 0x0056 }
            if (r3 == 0) goto L_0x002a
            r8.wait()     // Catch:{ InterruptedException -> 0x0056 }
            goto L_0x0012
        L_0x0028:
            r9 = move-exception
            goto L_0x0063
        L_0x002a:
            java.io.IOException r9 = new java.io.IOException     // Catch:{ InterruptedException -> 0x0056 }
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch:{ InterruptedException -> 0x0056 }
            throw r9     // Catch:{ InterruptedException -> 0x0056 }
        L_0x0032:
            long r3 = java.lang.Math.min(r12, r3)     // Catch:{ all -> 0x0028 }
            int r4 = (int) r3     // Catch:{ all -> 0x0028 }
            com.facetec.sdk.py r3 = r8.f12754l     // Catch:{ all -> 0x0028 }
            int r3 = r3.f12633b     // Catch:{ all -> 0x0028 }
            int r3 = java.lang.Math.min(r4, r3)     // Catch:{ all -> 0x0028 }
            long r4 = r8.f12757o     // Catch:{ all -> 0x0028 }
            long r6 = (long) r3     // Catch:{ all -> 0x0028 }
            long r4 = r4 - r6
            r8.f12757o = r4     // Catch:{ all -> 0x0028 }
            monitor-exit(r8)     // Catch:{ all -> 0x0028 }
            long r12 = r12 - r6
            com.facetec.sdk.py r4 = r8.f12754l
            if (r10 == 0) goto L_0x0051
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L_0x0051
            r5 = 1
            goto L_0x0052
        L_0x0051:
            r5 = 0
        L_0x0052:
            r4.e(r5, r9, r11, r3)
            goto L_0x000d
        L_0x0056:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0028 }
            r9.interrupt()     // Catch:{ all -> 0x0028 }
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch:{ all -> 0x0028 }
            r9.<init>()     // Catch:{ all -> 0x0028 }
            throw r9     // Catch:{ all -> 0x0028 }
        L_0x0063:
            monitor-exit(r8)
            throw r9
        L_0x0065:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qc.e(int, boolean, com.facetec.sdk.qx, long):void");
    }

    public final void a(boolean z9, int i6, int i9) {
        try {
            this.f12754l.d(z9, i6, i9);
        } catch (IOException unused) {
            a();
        }
    }

    /* access modifiers changed from: private */
    public void a() {
        try {
            pv pvVar = pv.PROTOCOL_ERROR;
            d(pvVar, pvVar);
        } catch (IOException unused) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001b, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean a(long r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.f12761t     // Catch:{ all -> 0x0018 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r6)
            return r1
        L_0x0008:
            long r2 = r6.f12752i     // Catch:{ all -> 0x0018 }
            long r4 = r6.f12750g     // Catch:{ all -> 0x0018 }
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x001a
            long r2 = r6.f12753k     // Catch:{ all -> 0x0018 }
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 < 0) goto L_0x001a
            monitor-exit(r6)
            return r1
        L_0x0018:
            r7 = move-exception
            goto L_0x001d
        L_0x001a:
            monitor-exit(r6)
            r7 = 1
            return r7
        L_0x001d:
            monitor-exit(r6)     // Catch:{ all -> 0x0018 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qc.a(long):boolean");
    }

    public final synchronized void a(oq oqVar) {
        if (!this.f12761t) {
            this.f12759q.execute(oqVar);
        }
    }
}
