package o1;

import H7.r;
import L7.d;
import N7.j;
import U3.b;
import V7.p;
import c1.w;
import f8.C0964u;
import f8.C0969z;
import h1.n;
import l1.q;

/* renamed from: o1.e  reason: case insensitive filesystem */
public final class C1484e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public b f21144e;

    /* renamed from: f  reason: collision with root package name */
    public C0969z f21145f;

    /* renamed from: g  reason: collision with root package name */
    public int f21146g;

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ Object f21147h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ w f21148i;
    public final /* synthetic */ n j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ q f21149k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1484e(w wVar, n nVar, q qVar, d dVar) {
        super(2, dVar);
        this.f21148i = wVar;
        this.j = nVar;
        this.f21149k = qVar;
    }

    public final d d(d dVar, Object obj) {
        C1484e eVar = new C1484e(this.f21148i, this.j, this.f21149k, dVar);
        eVar.f21147h = obj;
        return eVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: java.util.concurrent.atomic.AtomicInteger} */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0067, code lost:
        r8 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0069, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r4 = o1.k.f21166a;
        r4 = c1.G.b();
        r5.getClass().toString();
        r4.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007b, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0095, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a7, code lost:
        throw new o1.C1480a(r8.get());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0020, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0022, code lost:
        r0 = e;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:4:0x0019, B:12:0x004e] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0094 A[Catch:{ CancellationException -> 0x0064, all -> 0x0020, all -> 0x007c }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0095 A[Catch:{ CancellationException -> 0x0064, all -> 0x0020, all -> 0x007c }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009c A[ADDED_TO_REGION, Catch:{ CancellationException -> 0x0064, all -> 0x0020, all -> 0x007c }] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0020 A[ExcHandler: all (r0v6 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r2 
      PHI: (r2v5 f8.z) = (r2v1 f8.z), (r2v1 f8.z), (r2v4 f8.z), (r2v7 f8.z), (r2v7 f8.z) binds: [B:17:0x005e, B:18:?, B:12:0x004e, B:4:0x0019, B:5:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:4:0x0019] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r17) {
        /*
            r16 = this;
            r1 = r16
            M7.a r0 = M7.a.f4149a
            int r2 = r1.f21146g
            r3 = 0
            r4 = -256(0xffffffffffffff00, float:NaN)
            c1.w r5 = r1.f21148i
            r6 = 1
            if (r2 == 0) goto L_0x002c
            if (r2 != r6) goto L_0x0024
            f8.z r2 = r1.f21145f
            U3.b r7 = r1.f21144e
            java.lang.Object r0 = r1.f21147h
            r8 = r0
            java.util.concurrent.atomic.AtomicInteger r8 = (java.util.concurrent.atomic.AtomicInteger) r8
            com.bumptech.glide.c.p(r17)     // Catch:{ CancellationException -> 0x0022, all -> 0x0020 }
            r14 = r7
            r7 = r17
            goto L_0x005e
        L_0x0020:
            r0 = move-exception
            goto L_0x006b
        L_0x0022:
            r0 = move-exception
            goto L_0x007e
        L_0x0024:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x002c:
            com.bumptech.glide.c.p(r17)
            java.lang.Object r2 = r1.f21147h
            f8.u r2 = (f8.C0964u) r2
            java.util.concurrent.atomic.AtomicInteger r13 = new java.util.concurrent.atomic.AtomicInteger
            r13.<init>(r4)
            y.l r14 = r5.b()
            o1.d r15 = new o1.d
            r12 = 0
            h1.n r8 = r1.j
            l1.q r9 = r1.f21149k
            r7 = r15
            r10 = r13
            r11 = r14
            r7.<init>(r8, r9, r10, r11, r12)
            r7 = 3
            f8.z r2 = f8.C0966w.q(r2, r3, r3, r15, r7)
            r1.f21147h = r13     // Catch:{ CancellationException -> 0x0069, all -> 0x0020 }
            r1.f21144e = r14     // Catch:{ CancellationException -> 0x0069, all -> 0x0020 }
            r1.f21145f = r2     // Catch:{ CancellationException -> 0x0069, all -> 0x0020 }
            r1.f21146g = r6     // Catch:{ CancellationException -> 0x0069, all -> 0x0020 }
            java.lang.Object r7 = com.google.android.gms.internal.measurement.J1.a(r14, r1)     // Catch:{ CancellationException -> 0x0069, all -> 0x0020 }
            if (r7 != r0) goto L_0x005d
            return r0
        L_0x005d:
            r8 = r13
        L_0x005e:
            c1.v r7 = (c1.v) r7     // Catch:{ CancellationException -> 0x0064, all -> 0x0020 }
            r2.a(r3)
            return r7
        L_0x0064:
            r0 = move-exception
        L_0x0065:
            r7 = r14
            goto L_0x007e
        L_0x0067:
            r8 = r13
            goto L_0x0065
        L_0x0069:
            r0 = move-exception
            goto L_0x0067
        L_0x006b:
            int r4 = o1.k.f21166a     // Catch:{ all -> 0x007c }
            c1.G r4 = c1.G.b()     // Catch:{ all -> 0x007c }
            java.lang.Class r5 = r5.getClass()     // Catch:{ all -> 0x007c }
            r5.toString()     // Catch:{ all -> 0x007c }
            r4.getClass()     // Catch:{ all -> 0x007c }
            throw r0     // Catch:{ all -> 0x007c }
        L_0x007c:
            r0 = move-exception
            goto L_0x00a9
        L_0x007e:
            int r9 = o1.k.f21166a     // Catch:{ all -> 0x007c }
            c1.G r9 = c1.G.b()     // Catch:{ all -> 0x007c }
            java.lang.Class r5 = r5.getClass()     // Catch:{ all -> 0x007c }
            r5.toString()     // Catch:{ all -> 0x007c }
            r9.getClass()     // Catch:{ all -> 0x007c }
            int r5 = r8.get()     // Catch:{ all -> 0x007c }
            if (r5 == r4) goto L_0x0095
            goto L_0x0096
        L_0x0095:
            r6 = 0
        L_0x0096:
            boolean r4 = r7.isCancelled()     // Catch:{ all -> 0x007c }
            if (r4 == 0) goto L_0x00a8
            if (r6 == 0) goto L_0x00a8
            o1.a r0 = new o1.a     // Catch:{ all -> 0x007c }
            int r4 = r8.get()     // Catch:{ all -> 0x007c }
            r0.<init>(r4)     // Catch:{ all -> 0x007c }
            throw r0     // Catch:{ all -> 0x007c }
        L_0x00a8:
            throw r0     // Catch:{ all -> 0x007c }
        L_0x00a9:
            r2.a(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C1484e.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1484e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
