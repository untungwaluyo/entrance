package f0;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import i8.C1137h;

/* renamed from: f0.t  reason: case insensitive filesystem */
public final class C0912t extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public C0896c f16080e;

    /* renamed from: f  reason: collision with root package name */
    public int f16081f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ Object f16082g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ M f16083h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0912t(M m4, d dVar) {
        super(2, dVar);
        this.f16083h = m4;
    }

    public final d d(d dVar, Object obj) {
        C0912t tVar = new C0912t(this.f16083h, dVar);
        tVar.f16082g = obj;
        return tVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r12) {
        /*
            r11 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r11.f16081f
            H7.r r2 = H7.r.f2055a
            r3 = 3
            r4 = 1
            f0.M r5 = r11.f16083h
            r6 = 2
            r7 = 0
            if (r1 == 0) goto L_0x0034
            if (r1 == r4) goto L_0x002b
            if (r1 == r6) goto L_0x0021
            if (r1 != r3) goto L_0x0019
            com.bumptech.glide.c.p(r12)
            goto L_0x00c8
        L_0x0019:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0021:
            f0.c r1 = r11.f16080e
            java.lang.Object r4 = r11.f16082g
            i8.h r4 = (i8.C1137h) r4
            com.bumptech.glide.c.p(r12)
            goto L_0x007c
        L_0x002b:
            java.lang.Object r1 = r11.f16082g
            i8.h r1 = (i8.C1137h) r1
            com.bumptech.glide.c.p(r12)
            r4 = r1
            goto L_0x0053
        L_0x0034:
            com.bumptech.glide.c.p(r12)
            java.lang.Object r12 = r11.f16082g
            i8.h r12 = (i8.C1137h) r12
            r11.f16082g = r12
            r11.f16081f = r4
            f8.u r1 = r5.f15987c
            L7.i r1 = r1.n()
            f0.F r4 = new f0.F
            r4.<init>(r5, r7)
            java.lang.Object r1 = f8.C0966w.z(r1, r4, r11)
            if (r1 != r0) goto L_0x0051
            return r0
        L_0x0051:
            r4 = r12
            r12 = r1
        L_0x0053:
            r1 = r12
            f0.X r1 = (f0.X) r1
            boolean r12 = r1 instanceof f0.C0896c
            if (r12 == 0) goto L_0x006f
            r12 = r1
            f0.c r12 = (f0.C0896c) r12
            java.lang.Object r12 = r12.f16028b
            r11.f16082g = r4
            r8 = r1
            f0.c r8 = (f0.C0896c) r8
            r11.f16080e = r8
            r11.f16081f = r6
            java.lang.Object r12 = r4.c(r12, r11)
            if (r12 != r0) goto L_0x007c
            return r0
        L_0x006f:
            boolean r12 = r1 instanceof f0.Y
            if (r12 != 0) goto L_0x00d3
            boolean r12 = r1 instanceof f0.P
            if (r12 != 0) goto L_0x00ce
            boolean r12 = r1 instanceof f0.N
            if (r12 == 0) goto L_0x007c
            return r2
        L_0x007c:
            y1.e r12 = r5.f15992h
            java.lang.Object r12 = r12.f24377b
            i8.F r12 = (i8.C1127F) r12
            f0.n r8 = new f0.n
            r8.<init>(r5, r7)
            I0.q r9 = new I0.q
            r10 = 2
            r9.<init>(r8, r12, r10)
            f0.o r12 = new f0.o
            r12.<init>(r6, r7)
            I0.q r6 = new I0.q
            r8 = 6
            r6.<init>(r9, r12, r8)
            f0.p r12 = new f0.p
            r12.<init>(r1, r7)
            I0.q r1 = new I0.q
            r8 = 5
            r1.<init>(r6, r12, r8)
            f0.s r12 = new f0.s
            r6 = 0
            r12.<init>(r1, r6)
            M4.H r1 = new M4.H
            r1.<init>(r5, r7)
            i8.m r5 = new i8.m
            r5.<init>(r12, r1)
            r11.f16082g = r7
            r11.f16080e = r7
            r11.f16081f = r3
            boolean r12 = r4 instanceof i8.C1129H
            if (r12 != 0) goto L_0x00c9
            java.lang.Object r12 = r5.b(r4, r11)
            if (r12 != r0) goto L_0x00c4
            goto L_0x00c5
        L_0x00c4:
            r12 = r2
        L_0x00c5:
            if (r12 != r0) goto L_0x00c8
            return r0
        L_0x00c8:
            return r2
        L_0x00c9:
            i8.H r4 = (i8.C1129H) r4
            java.lang.Throwable r12 = r4.f17479a
            throw r12
        L_0x00ce:
            f0.P r1 = (f0.P) r1
            java.lang.Throwable r12 = r1.f16001b
            throw r12
        L_0x00d3:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.C0912t.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0912t) d((d) obj2, (C1137h) obj)).g(r.f2055a);
    }
}
