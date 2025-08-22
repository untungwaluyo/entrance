package O0;

import H7.r;
import I0.L;
import I0.Z;
import I0.a0;
import L7.d;
import N7.j;
import V7.l;
import V7.p;

public final class m extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public Z f4429e;

    /* renamed from: f  reason: collision with root package name */
    public int f4430f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ Object f4431g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f4432h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ boolean f4433i;
    public final /* synthetic */ L j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ l f4434k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(L l5, d dVar, l lVar, boolean z9, boolean z10) {
        super(2, dVar);
        this.f4432h = z9;
        this.f4433i = z10;
        this.j = l5;
        this.f4434k = lVar;
    }

    public final d d(d dVar, Object obj) {
        d dVar2 = dVar;
        m mVar = new m(this.j, dVar2, this.f4434k, this.f4432h, this.f4433i);
        mVar.f4431g = obj;
        return mVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x009d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r11) {
        /*
            r10 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r10.f4430f
            V7.l r2 = r10.f4434k
            I0.L r3 = r10.j
            boolean r4 = r10.f4433i
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            if (r1 == 0) goto L_0x0044
            if (r1 == r8) goto L_0x003a
            if (r1 == r7) goto L_0x0030
            if (r1 == r6) goto L_0x0027
            if (r1 != r5) goto L_0x001f
            java.lang.Object r0 = r10.f4431g
            com.bumptech.glide.c.p(r11)
            goto L_0x00ad
        L_0x001f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0027:
            java.lang.Object r1 = r10.f4431g
            I0.a0 r1 = (I0.a0) r1
            com.bumptech.glide.c.p(r11)
            goto L_0x009e
        L_0x0030:
            I0.Z r1 = r10.f4429e
            java.lang.Object r7 = r10.f4431g
            I0.a0 r7 = (I0.a0) r7
            com.bumptech.glide.c.p(r11)
            goto L_0x0082
        L_0x003a:
            I0.Z r1 = r10.f4429e
            java.lang.Object r8 = r10.f4431g
            I0.a0 r8 = (I0.a0) r8
            com.bumptech.glide.c.p(r11)
            goto L_0x0068
        L_0x0044:
            com.bumptech.glide.c.p(r11)
            java.lang.Object r11 = r10.f4431g
            I0.a0 r11 = (I0.a0) r11
            boolean r1 = r10.f4432h
            if (r1 == 0) goto L_0x00c4
            if (r4 == 0) goto L_0x0054
            I0.Z r1 = I0.Z.f2256a
            goto L_0x0056
        L_0x0054:
            I0.Z r1 = I0.Z.f2257b
        L_0x0056:
            if (r4 != 0) goto L_0x0088
            r10.f4431g = r11
            r10.f4429e = r1
            r10.f4430f = r8
            java.lang.Object r8 = r11.b(r10)
            if (r8 != r0) goto L_0x0065
            return r0
        L_0x0065:
            r9 = r8
            r8 = r11
            r11 = r9
        L_0x0068:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L_0x0085
            I0.n r11 = r3.j()
            r10.f4431g = r8
            r10.f4429e = r1
            r10.f4430f = r7
            java.lang.Object r11 = r11.e(r10)
            if (r11 != r0) goto L_0x0081
            return r0
        L_0x0081:
            r7 = r8
        L_0x0082:
            r11 = r1
            r1 = r7
            goto L_0x008b
        L_0x0085:
            r11 = r1
            r1 = r8
            goto L_0x008b
        L_0x0088:
            r9 = r1
            r1 = r11
            r11 = r9
        L_0x008b:
            O0.l r7 = new O0.l
            r8 = 0
            r7.<init>(r8, r2)
            r10.f4431g = r1
            r10.f4429e = r8
            r10.f4430f = r6
            java.lang.Object r11 = r1.a(r11, r7, r10)
            if (r11 != r0) goto L_0x009e
            return r0
        L_0x009e:
            if (r4 != 0) goto L_0x00d3
            r10.f4431g = r11
            r10.f4430f = r5
            java.lang.Object r1 = r1.b(r10)
            if (r1 != r0) goto L_0x00ab
            return r0
        L_0x00ab:
            r0 = r11
            r11 = r1
        L_0x00ad:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L_0x00c2
            I0.n r11 = r3.j()
            I0.q0 r1 = r11.f2348c
            I0.g r2 = r11.f2352g
            I0.g r11 = r11.f2353h
            r1.e(r2, r11)
        L_0x00c2:
            r11 = r0
            goto L_0x00d3
        L_0x00c4:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor"
            kotlin.jvm.internal.k.d(r11, r0)
            K0.y r11 = (K0.y) r11
            R0.a r11 = r11.c()
            java.lang.Object r11 = r2.invoke(r11)
        L_0x00d3:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: O0.m.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((m) d((d) obj2, (a0) obj)).g(r.f2055a);
    }
}
