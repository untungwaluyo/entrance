package K0;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import f8.C0958n;
import f8.C0964u;

public final class z extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f3373e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f3374f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0958n f3375g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ j f3376h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z(C0958n nVar, p pVar, d dVar) {
        super(2, dVar);
        this.f3375g = nVar;
        this.f3376h = (j) pVar;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [N7.j, V7.p] */
    public final d d(d dVar, Object obj) {
        z zVar = new z(this.f3375g, this.f3376h, dVar);
        zVar.f3374f = obj;
        return zVar;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [N7.j, V7.p] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r5) {
        /*
            r4 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r4.f3373e
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            java.lang.Object r0 = r4.f3374f
            f8.m r0 = (f8.C0957m) r0
            com.bumptech.glide.c.p(r5)     // Catch:{ all -> 0x0011 }
            goto L_0x0039
        L_0x0011:
            r5 = move-exception
            goto L_0x0035
        L_0x0013:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x001b:
            com.bumptech.glide.c.p(r5)
            java.lang.Object r5 = r4.f3374f
            f8.u r5 = (f8.C0964u) r5
            f8.n r1 = r4.f3375g
            N7.j r3 = r4.f3376h
            r4.f3374f = r1     // Catch:{ all -> 0x0033 }
            r4.f3373e = r2     // Catch:{ all -> 0x0033 }
            java.lang.Object r5 = r3.invoke(r5, r4)     // Catch:{ all -> 0x0033 }
            if (r5 != r0) goto L_0x0031
            return r0
        L_0x0031:
            r0 = r1
            goto L_0x0039
        L_0x0033:
            r5 = move-exception
            r0 = r1
        L_0x0035:
            H7.h r5 = com.bumptech.glide.c.f(r5)
        L_0x0039:
            java.lang.Throwable r1 = H7.i.a(r5)
            f8.n r0 = (f8.C0958n) r0
            if (r1 != 0) goto L_0x0045
            r0.R(r5)
            goto L_0x0051
        L_0x0045:
            r0.getClass()
            f8.p r5 = new f8.p
            r2 = 0
            r5.<init>(r1, r2)
            r0.R(r5)
        L_0x0051:
            H7.r r5 = H7.r.f2055a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: K0.z.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((z) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
