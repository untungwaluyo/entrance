package f0;

import L7.d;
import N7.j;
import V7.p;
import h0.C1025k;
import kotlin.jvm.internal.r;

public final class L extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public r f15979e;

    /* renamed from: f  reason: collision with root package name */
    public int f15980f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ Object f15981g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ r f15982h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ M f15983i;
    public final /* synthetic */ Object j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ boolean f15984k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public L(r rVar, M m4, Object obj, boolean z9, d dVar) {
        super(2, dVar);
        this.f15982h = rVar;
        this.f15983i = m4;
        this.j = obj;
        this.f15984k = z9;
    }

    public final d d(d dVar, Object obj) {
        L l5 = new L(this.f15982h, this.f15983i, this.j, this.f15984k, dVar);
        l5.f15981g = obj;
        return l5;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0069  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r9) {
        /*
            r8 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r8.f15980f
            kotlin.jvm.internal.r r2 = r8.f15982h
            java.lang.Object r3 = r8.j
            f0.M r4 = r8.f15983i
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L_0x0028
            if (r1 == r6) goto L_0x001e
            if (r1 != r5) goto L_0x0016
            com.bumptech.glide.c.p(r9)
            goto L_0x0065
        L_0x0016:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x001e:
            kotlin.jvm.internal.r r1 = r8.f15979e
            java.lang.Object r6 = r8.f15981g
            h0.k r6 = (h0.C1025k) r6
            com.bumptech.glide.c.p(r9)
            goto L_0x004f
        L_0x0028:
            com.bumptech.glide.c.p(r9)
            java.lang.Object r9 = r8.f15981g
            h0.k r9 = (h0.C1025k) r9
            f0.W r1 = r4.h()
            r8.f15981g = r9
            r8.f15979e = r2
            r8.f15980f = r6
            y1.d r1 = r1.f16021b
            java.lang.Object r1 = r1.f24375b
            java.util.concurrent.atomic.AtomicInteger r1 = (java.util.concurrent.atomic.AtomicInteger) r1
            int r1 = r1.incrementAndGet()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r1)
            if (r6 != r0) goto L_0x004b
            return r0
        L_0x004b:
            r1 = r2
            r7 = r6
            r6 = r9
            r9 = r7
        L_0x004f:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r1.f20328a = r9
            r9 = 0
            r8.f15981g = r9
            r8.f15979e = r9
            r8.f15980f = r5
            java.lang.Object r9 = r6.b(r3, r8)
            if (r9 != r0) goto L_0x0065
            return r0
        L_0x0065:
            boolean r9 = r8.f15984k
            if (r9 == 0) goto L_0x007d
            y1.e r9 = r4.f15992h
            f0.c r0 = new f0.c
            if (r3 == 0) goto L_0x0074
            int r1 = r3.hashCode()
            goto L_0x0075
        L_0x0074:
            r1 = 0
        L_0x0075:
            int r2 = r2.f20328a
            r0.<init>(r3, r1, r2)
            r9.s(r0)
        L_0x007d:
            H7.r r9 = H7.r.f2055a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.L.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((L) d((d) obj2, (C1025k) obj)).g(H7.r.f2055a);
    }
}
