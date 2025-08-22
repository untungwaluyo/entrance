package I0;

import K0.r;
import L7.d;
import N7.j;
import V7.p;

public final class o0 extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public C0067y[] f2364e;

    /* renamed from: f  reason: collision with root package name */
    public q0 f2365f;

    /* renamed from: g  reason: collision with root package name */
    public a0 f2366g;

    /* renamed from: h  reason: collision with root package name */
    public int f2367h;

    /* renamed from: i  reason: collision with root package name */
    public int f2368i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f2369k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ C0067y[] f2370l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ q0 f2371m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ a0 f2372n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0(C0067y[] yVarArr, q0 q0Var, a0 a0Var, d dVar) {
        super(2, dVar);
        this.f2370l = yVarArr;
        this.f2371m = q0Var;
        this.f2372n = a0Var;
    }

    public final d d(d dVar, Object obj) {
        return new o0(this.f2370l, this.f2371m, this.f2372n, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0034  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r11) {
        /*
            r10 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r10.f2369k
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L_0x0024
            if (r1 == r2) goto L_0x000c
            if (r1 != r3) goto L_0x001c
        L_0x000c:
            int r1 = r10.j
            int r4 = r10.f2368i
            int r5 = r10.f2367h
            I0.a0 r6 = r10.f2366g
            I0.q0 r7 = r10.f2365f
            I0.y[] r8 = r10.f2364e
            com.bumptech.glide.c.p(r11)
            goto L_0x0058
        L_0x001c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0024:
            com.bumptech.glide.c.p(r11)
            I0.y[] r11 = r10.f2370l
            int r1 = r11.length
            r4 = 0
            I0.q0 r5 = r10.f2371m
            I0.a0 r6 = r10.f2372n
            r8 = r11
            r7 = r5
            r11 = 0
        L_0x0032:
            if (r4 >= r1) goto L_0x0078
            r5 = r8[r4]
            int r9 = r11 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L_0x0075
            if (r5 == r2) goto L_0x0060
            if (r5 != r3) goto L_0x005a
            r10.f2364e = r8
            r10.f2365f = r7
            r10.f2366g = r6
            r10.f2367h = r9
            r10.f2368i = r4
            r10.j = r1
            r10.f2369k = r3
            java.lang.Object r11 = I0.q0.d(r7, r6, r11, r10)
            if (r11 != r0) goto L_0x0057
            return r0
        L_0x0057:
            r5 = r9
        L_0x0058:
            r11 = r5
            goto L_0x0076
        L_0x005a:
            A1.a r11 = new A1.a
            r11.<init>()
            throw r11
        L_0x0060:
            r10.f2364e = r8
            r10.f2365f = r7
            r10.f2366g = r6
            r10.f2367h = r9
            r10.f2368i = r4
            r10.j = r1
            r10.f2369k = r2
            java.lang.Object r11 = I0.q0.c(r7, r6, r11, r10)
            if (r11 != r0) goto L_0x0057
            return r0
        L_0x0075:
            r11 = r9
        L_0x0076:
            int r4 = r4 + r2
            goto L_0x0032
        L_0x0078:
            H7.r r11 = H7.r.f2055a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.o0.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((o0) d((d) obj2, (r) obj)).g(H7.r.f2055a);
    }
}
