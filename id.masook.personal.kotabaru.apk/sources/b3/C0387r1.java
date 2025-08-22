package b3;

import java.util.Objects;

/* renamed from: b3.r1  reason: case insensitive filesystem */
public final class C0387r1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8717a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f8718b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v1 f8719c;

    public C0387r1(v1 v1Var, long j, int i6) {
        this.f8717a = i6;
        switch (i6) {
            case 1:
                this.f8718b = j;
                Objects.requireNonNull(v1Var);
                this.f8719c = v1Var;
                return;
            default:
                this.f8718b = j;
                Objects.requireNonNull(v1Var);
                this.f8719c = v1Var;
                return;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00b2, code lost:
        if (r1.f8599t.a() != false) goto L_0x00b4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            int r0 = r11.f8717a
            switch(r0) {
                case 0: goto L_0x0059;
                default: goto L_0x0005;
            }
        L_0x0005:
            b3.v1 r0 = r11.f8719c
            r0.m()
            r0.q()
            java.lang.Object r1 = r0.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.Y r2 = r1.f8737f
            b3.C0389s0.l(r2)
            long r7 = r11.f8718b
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            b3.W r2 = r2.f8428o
            java.lang.String r4 = "Activity paused, time"
            r2.b(r3, r4)
            b3.s1 r2 = new b3.s1
            V2.n r9 = r0.f8793h
            java.lang.Object r3 = r9.f5931c
            r10 = r3
            b3.v1 r10 = (b3.v1) r10
            java.lang.Object r3 = r10.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            M2.a r3 = r3.f8741k
            r3.getClass()
            long r5 = java.lang.System.currentTimeMillis()
            r3 = r2
            r4 = r9
            r3.<init>(r4, r5, r7)
            r9.f5930b = r2
            S2.e r3 = r10.f8789d
            r4 = 2000(0x7d0, double:9.88E-321)
            r3.postDelayed(r2, r4)
            b3.g r1 = r1.f8735d
            boolean r1 = r1.A()
            if (r1 == 0) goto L_0x0058
            b3.u1 r0 = r0.f8792g
            java.lang.Object r0 = r0.f8780c
            b3.t1 r0 = (b3.t1) r0
            r0.c()
        L_0x0058:
            return
        L_0x0059:
            b3.v1 r0 = r11.f8719c
            r0.m()
            r0.q()
            java.lang.Object r1 = r0.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.Y r2 = r1.f8737f
            b3.C0389s0.l(r2)
            long r3 = r11.f8718b
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
            b3.W r2 = r2.f8428o
            java.lang.String r6 = "Activity resumed, time"
            r2.b(r5, r6)
            b3.G r2 = b3.H.f8140V0
            b3.g r5 = r1.f8735d
            r6 = 0
            boolean r2 = r5.w(r6, r2)
            b3.u1 r7 = r0.f8792g
            if (r2 == 0) goto L_0x00a1
            boolean r1 = r5.A()
            if (r1 != 0) goto L_0x008e
            boolean r1 = r0.f8790e
            if (r1 == 0) goto L_0x00c6
        L_0x008e:
            java.lang.Object r1 = r7.f8781d
            b3.v1 r1 = (b3.v1) r1
            r1.m()
            java.lang.Object r1 = r7.f8780c
            b3.t1 r1 = (b3.t1) r1
            r1.c()
            r7.f8778a = r3
            r7.f8779b = r3
            goto L_0x00c6
        L_0x00a1:
            boolean r2 = r5.A()
            if (r2 != 0) goto L_0x00b4
            b3.h0 r1 = r1.f8736e
            b3.C0389s0.j(r1)
            b3.f0 r1 = r1.f8599t
            boolean r1 = r1.a()
            if (r1 == 0) goto L_0x00c6
        L_0x00b4:
            java.lang.Object r1 = r7.f8781d
            b3.v1 r1 = (b3.v1) r1
            r1.m()
            java.lang.Object r1 = r7.f8780c
            b3.t1 r1 = (b3.t1) r1
            r1.c()
            r7.f8778a = r3
            r7.f8779b = r3
        L_0x00c6:
            V2.n r1 = r0.f8793h
            java.lang.Object r2 = r1.f5931c
            b3.v1 r2 = (b3.v1) r2
            r2.m()
            java.lang.Object r1 = r1.f5930b
            b3.s1 r1 = (b3.C0390s1) r1
            if (r1 == 0) goto L_0x00da
            S2.e r3 = r2.f8789d
            r3.removeCallbacks(r1)
        L_0x00da:
            java.lang.Object r1 = r2.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.h0 r3 = r1.f8736e
            b3.C0389s0.j(r3)
            b3.f0 r3 = r3.f8599t
            r4 = 0
            r3.b(r4)
            r2.m()
            r2.f8790e = r4
            b3.G r2 = b3.H.f8138U0
            b3.g r3 = r1.f8735d
            boolean r2 = r3.w(r6, r2)
            if (r2 == 0) goto L_0x0113
            b3.R0 r2 = r1.f8743m
            b3.C0389s0.k(r2)
            boolean r3 = r2.f8338o
            if (r3 == 0) goto L_0x0113
            b3.Y r1 = r1.f8737f
            b3.C0389s0.l(r1)
            java.lang.String r3 = "Retrying trigger URI registration in foreground"
            b3.W r1 = r1.f8428o
            r1.a(r3)
            b3.C0389s0.k(r2)
            r2.K()
        L_0x0113:
            y1.d r0 = r0.f8791f
            java.lang.Object r1 = r0.f24375b
            b3.v1 r1 = (b3.v1) r1
            r1.m()
            java.lang.Object r1 = r1.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            boolean r2 = r1.b()
            if (r2 != 0) goto L_0x0127
            goto L_0x0133
        L_0x0127:
            M2.a r1 = r1.f8741k
            r1.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            r0.I(r1)
        L_0x0133:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0387r1.run():void");
    }
}
