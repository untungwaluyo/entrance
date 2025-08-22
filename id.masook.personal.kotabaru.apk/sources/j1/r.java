package J1;

import C.c;
import M1.d;
import Z1.g;
import d2.f;
import d4.C0846b;
import e2.C0864b;
import e2.C0867e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

public final class r implements C0864b {

    /* renamed from: w  reason: collision with root package name */
    public static final C0846b f3053w = new C0846b(6);

    /* renamed from: a  reason: collision with root package name */
    public final q f3054a = new q(new ArrayList(2));

    /* renamed from: b  reason: collision with root package name */
    public final C0867e f3055b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final n f3056c;

    /* renamed from: d  reason: collision with root package name */
    public final c f3057d;

    /* renamed from: e  reason: collision with root package name */
    public final C0846b f3058e;

    /* renamed from: f  reason: collision with root package name */
    public final n f3059f;

    /* renamed from: g  reason: collision with root package name */
    public final d f3060g;

    /* renamed from: h  reason: collision with root package name */
    public final d f3061h;

    /* renamed from: i  reason: collision with root package name */
    public final d f3062i;
    public final AtomicInteger j = new AtomicInteger();

    /* renamed from: k  reason: collision with root package name */
    public s f3063k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3064l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3065m;

    /* renamed from: n  reason: collision with root package name */
    public z f3066n;

    /* renamed from: o  reason: collision with root package name */
    public int f3067o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f3068p;

    /* renamed from: q  reason: collision with root package name */
    public v f3069q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f3070r;

    /* renamed from: s  reason: collision with root package name */
    public t f3071s;

    /* renamed from: t  reason: collision with root package name */
    public k f3072t;

    /* renamed from: u  reason: collision with root package name */
    public volatile boolean f3073u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f3074v;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, e2.e] */
    public r(d dVar, d dVar2, d dVar3, d dVar4, n nVar, n nVar2, c cVar) {
        C0846b bVar = f3053w;
        this.f3060g = dVar;
        this.f3061h = dVar2;
        this.f3062i = dVar4;
        this.f3059f = nVar;
        this.f3056c = nVar2;
        this.f3057d = cVar;
        this.f3058e = bVar;
    }

    public final synchronized void a(g gVar, Executor executor) {
        try {
            this.f3055b.a();
            q qVar = this.f3054a;
            qVar.getClass();
            qVar.f3052a.add(new p(gVar, executor));
            if (this.f3068p) {
                e(1);
                executor.execute(new o(this, gVar, 1));
            } else if (this.f3070r) {
                e(1);
                executor.execute(new o(this, gVar, 0));
            } else {
                f.a("Cannot add callbacks to a cancelled EngineJob", !this.f3073u);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final C0867e b() {
        return this.f3055b;
    }

    public final void c() {
        if (!f()) {
            this.f3073u = true;
            k kVar = this.f3072t;
            kVar.f3029z = true;
            h hVar = kVar.x;
            if (hVar != null) {
                hVar.cancel();
            }
            n nVar = this.f3059f;
            s sVar = this.f3063k;
            synchronized (nVar) {
                G5.d dVar = nVar.f3040a;
                dVar.getClass();
                HashMap hashMap = dVar.f1452a;
                if (equals(hashMap.get(sVar))) {
                    hashMap.remove(sVar);
                }
            }
        }
    }

    public final void d() {
        boolean z9;
        t tVar;
        synchronized (this) {
            try {
                this.f3055b.a();
                f.a("Not yet complete!", f());
                int decrementAndGet = this.j.decrementAndGet();
                if (decrementAndGet >= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                f.a("Can't decrement below 0", z9);
                if (decrementAndGet == 0) {
                    tVar = this.f3071s;
                    i();
                } else {
                    tVar = null;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (tVar != null) {
            tVar.b();
        }
    }

    public final synchronized void e(int i6) {
        t tVar;
        f.a("Not yet complete!", f());
        if (this.j.getAndAdd(i6) == 0 && (tVar = this.f3071s) != null) {
            tVar.a();
        }
    }

    public final boolean f() {
        if (this.f3070r || this.f3068p || this.f3073u) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        r5.f3059f.d(r5, r1, (J1.t) null);
        r0 = r3.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0047, code lost:
        if (r0.hasNext() == false) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0049, code lost:
        r1 = (J1.p) r0.next();
        r1.f3051b.execute(new J1.o(r5, r1.f3050a, 0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005d, code lost:
        d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0060, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g() {
        /*
            r5 = this;
            monitor-enter(r5)
            e2.e r0 = r5.f3055b     // Catch:{ all -> 0x000f }
            r0.a()     // Catch:{ all -> 0x000f }
            boolean r0 = r5.f3073u     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0011
            r5.i()     // Catch:{ all -> 0x000f }
            monitor-exit(r5)     // Catch:{ all -> 0x000f }
            return
        L_0x000f:
            r0 = move-exception
            goto L_0x0071
        L_0x0011:
            J1.q r0 = r5.f3054a     // Catch:{ all -> 0x000f }
            java.util.ArrayList r0 = r0.f3052a     // Catch:{ all -> 0x000f }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x000f }
            if (r0 != 0) goto L_0x0069
            boolean r0 = r5.f3070r     // Catch:{ all -> 0x000f }
            if (r0 != 0) goto L_0x0061
            r0 = 1
            r5.f3070r = r0     // Catch:{ all -> 0x000f }
            J1.s r1 = r5.f3063k     // Catch:{ all -> 0x000f }
            J1.q r2 = r5.f3054a     // Catch:{ all -> 0x000f }
            r2.getClass()     // Catch:{ all -> 0x000f }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x000f }
            java.util.ArrayList r2 = r2.f3052a     // Catch:{ all -> 0x000f }
            r3.<init>(r2)     // Catch:{ all -> 0x000f }
            int r2 = r3.size()     // Catch:{ all -> 0x000f }
            int r2 = r2 + r0
            r5.e(r2)     // Catch:{ all -> 0x000f }
            monitor-exit(r5)     // Catch:{ all -> 0x000f }
            J1.n r0 = r5.f3059f
            r2 = 0
            r0.d(r5, r1, r2)
            java.util.Iterator r0 = r3.iterator()
        L_0x0043:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x005d
            java.lang.Object r1 = r0.next()
            J1.p r1 = (J1.p) r1
            java.util.concurrent.Executor r2 = r1.f3051b
            J1.o r3 = new J1.o
            Z1.g r1 = r1.f3050a
            r4 = 0
            r3.<init>(r5, r1, r4)
            r2.execute(r3)
            goto L_0x0043
        L_0x005d:
            r5.d()
            return
        L_0x0061:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x000f }
            java.lang.String r1 = "Already failed once"
            r0.<init>(r1)     // Catch:{ all -> 0x000f }
            throw r0     // Catch:{ all -> 0x000f }
        L_0x0069:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x000f }
            java.lang.String r1 = "Received an exception without any callbacks to notify"
            r0.<init>(r1)     // Catch:{ all -> 0x000f }
            throw r0     // Catch:{ all -> 0x000f }
        L_0x0071:
            monitor-exit(r5)     // Catch:{ all -> 0x000f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: J1.r.g():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0057, code lost:
        r7.f3059f.d(r7, r0, r1);
        r0 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0064, code lost:
        if (r0.hasNext() == false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0066, code lost:
        r1 = (J1.p) r0.next();
        r1.f3051b.execute(new J1.o(r7, r1.f3050a, 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007a, code lost:
        d();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
            r7 = this;
            monitor-enter(r7)
            e2.e r0 = r7.f3055b     // Catch:{ all -> 0x0014 }
            r0.a()     // Catch:{ all -> 0x0014 }
            boolean r0 = r7.f3073u     // Catch:{ all -> 0x0014 }
            if (r0 == 0) goto L_0x0017
            J1.z r0 = r7.f3066n     // Catch:{ all -> 0x0014 }
            r0.e()     // Catch:{ all -> 0x0014 }
            r7.i()     // Catch:{ all -> 0x0014 }
            monitor-exit(r7)     // Catch:{ all -> 0x0014 }
            return
        L_0x0014:
            r0 = move-exception
            goto L_0x008e
        L_0x0017:
            J1.q r0 = r7.f3054a     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r0 = r0.f3052a     // Catch:{ all -> 0x0014 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0014 }
            if (r0 != 0) goto L_0x0086
            boolean r0 = r7.f3068p     // Catch:{ all -> 0x0014 }
            if (r0 != 0) goto L_0x007e
            d4.b r0 = r7.f3058e     // Catch:{ all -> 0x0014 }
            J1.z r2 = r7.f3066n     // Catch:{ all -> 0x0014 }
            boolean r3 = r7.f3064l     // Catch:{ all -> 0x0014 }
            J1.s r5 = r7.f3063k     // Catch:{ all -> 0x0014 }
            J1.n r6 = r7.f3056c     // Catch:{ all -> 0x0014 }
            r0.getClass()     // Catch:{ all -> 0x0014 }
            J1.t r0 = new J1.t     // Catch:{ all -> 0x0014 }
            r4 = 1
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0014 }
            r7.f3071s = r0     // Catch:{ all -> 0x0014 }
            r0 = 1
            r7.f3068p = r0     // Catch:{ all -> 0x0014 }
            J1.q r1 = r7.f3054a     // Catch:{ all -> 0x0014 }
            r1.getClass()     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0014 }
            java.util.ArrayList r1 = r1.f3052a     // Catch:{ all -> 0x0014 }
            r2.<init>(r1)     // Catch:{ all -> 0x0014 }
            int r1 = r2.size()     // Catch:{ all -> 0x0014 }
            int r1 = r1 + r0
            r7.e(r1)     // Catch:{ all -> 0x0014 }
            J1.s r0 = r7.f3063k     // Catch:{ all -> 0x0014 }
            J1.t r1 = r7.f3071s     // Catch:{ all -> 0x0014 }
            monitor-exit(r7)     // Catch:{ all -> 0x0014 }
            J1.n r3 = r7.f3059f
            r3.d(r7, r0, r1)
            java.util.Iterator r0 = r2.iterator()
        L_0x0060:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x007a
            java.lang.Object r1 = r0.next()
            J1.p r1 = (J1.p) r1
            java.util.concurrent.Executor r2 = r1.f3051b
            J1.o r3 = new J1.o
            Z1.g r1 = r1.f3050a
            r4 = 1
            r3.<init>(r7, r1, r4)
            r2.execute(r3)
            goto L_0x0060
        L_0x007a:
            r7.d()
            return
        L_0x007e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0014 }
            java.lang.String r1 = "Already have resource"
            r0.<init>(r1)     // Catch:{ all -> 0x0014 }
            throw r0     // Catch:{ all -> 0x0014 }
        L_0x0086:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0014 }
            java.lang.String r1 = "Received a resource without any callbacks to notify"
            r0.<init>(r1)     // Catch:{ all -> 0x0014 }
            throw r0     // Catch:{ all -> 0x0014 }
        L_0x008e:
            monitor-exit(r7)     // Catch:{ all -> 0x0014 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: J1.r.h():void");
    }

    public final synchronized void i() {
        if (this.f3063k != null) {
            this.f3054a.f3052a.clear();
            this.f3063k = null;
            this.f3071s = null;
            this.f3066n = null;
            this.f3070r = false;
            this.f3073u = false;
            this.f3068p = false;
            this.f3074v = false;
            this.f3072t.l();
            this.f3072t = null;
            this.f3069q = null;
            this.f3067o = 0;
            this.f3057d.A(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public final synchronized void j(g gVar) {
        try {
            this.f3055b.a();
            q qVar = this.f3054a;
            qVar.f3052a.remove(new p(gVar, f.f15661b));
            if (this.f3054a.f3052a.isEmpty()) {
                c();
                if (!this.f3068p) {
                    if (this.f3070r) {
                    }
                }
                if (this.j.get() == 0) {
                    i();
                }
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final synchronized void k(k kVar) {
        d dVar;
        this.f3072t = kVar;
        int h5 = kVar.h(1);
        if (h5 != 2) {
            if (h5 != 3) {
                if (this.f3065m) {
                    dVar = this.f3062i;
                } else {
                    dVar = this.f3061h;
                }
                dVar.execute(kVar);
            }
        }
        dVar = this.f3060g;
        dVar.execute(kVar);
    }
}
