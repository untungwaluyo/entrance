package f0;

import L7.d;
import L7.i;
import N7.j;
import V7.l;
import V7.p;
import java.io.Serializable;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;

/* renamed from: f0.E  reason: case insensitive filesystem */
public final class C0887E extends j implements l {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f15957e = 1;

    /* renamed from: f  reason: collision with root package name */
    public int f15958f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ M f15959g;

    /* renamed from: h  reason: collision with root package name */
    public Object f15960h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f15961i;
    public final /* synthetic */ Serializable j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0887E(M m4, i iVar, p pVar, d dVar) {
        super(1, dVar);
        this.f15959g = m4;
        this.f15961i = iVar;
        this.j = (j) pVar;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r6v3, types: [N7.j, V7.p] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.f15957e
            switch(r0) {
                case 0: goto L_0x0083;
                default: goto L_0x0005;
            }
        L_0x0005:
            M7.a r0 = M7.a.f4149a
            int r1 = r8.f15958f
            f0.M r2 = r8.f15959g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0030
            if (r1 == r5) goto L_0x002c
            if (r1 == r4) goto L_0x0024
            if (r1 != r3) goto L_0x001c
            java.lang.Object r0 = r8.f15960h
            com.bumptech.glide.c.p(r9)
            goto L_0x007a
        L_0x001c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0024:
            java.lang.Object r1 = r8.f15960h
            f0.c r1 = (f0.C0896c) r1
            com.bumptech.glide.c.p(r9)
            goto L_0x0058
        L_0x002c:
            com.bumptech.glide.c.p(r9)
            goto L_0x003c
        L_0x0030:
            com.bumptech.glide.c.p(r9)
            r8.f15958f = r5
            java.lang.Object r9 = f0.M.g(r2, r5, r8)
            if (r9 != r0) goto L_0x003c
            goto L_0x007a
        L_0x003c:
            r1 = r9
            f0.c r1 = (f0.C0896c) r1
            f0.G r9 = new f0.G
            java.io.Serializable r6 = r8.j
            N7.j r6 = (N7.j) r6
            r7 = 0
            r9.<init>(r6, r1, r7)
            r8.f15960h = r1
            r8.f15958f = r4
            java.lang.Object r4 = r8.f15961i
            L7.i r4 = (L7.i) r4
            java.lang.Object r9 = f8.C0966w.z(r4, r9, r8)
            if (r9 != r0) goto L_0x0058
            goto L_0x007a
        L_0x0058:
            java.lang.Object r4 = r1.f16028b
            if (r4 == 0) goto L_0x0061
            int r4 = r4.hashCode()
            goto L_0x0062
        L_0x0061:
            r4 = 0
        L_0x0062:
            int r6 = r1.f16029c
            if (r4 != r6) goto L_0x007b
            java.lang.Object r1 = r1.f16028b
            boolean r1 = kotlin.jvm.internal.k.a(r1, r9)
            if (r1 != 0) goto L_0x0079
            r8.f15960h = r9
            r8.f15958f = r3
            java.lang.Object r1 = r2.k(r9, r5, r8)
            if (r1 != r0) goto L_0x0079
            goto L_0x007a
        L_0x0079:
            r0 = r9
        L_0x007a:
            return r0
        L_0x007b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data in DataStore was mutated but DataStore is only compatible with Immutable types."
            r9.<init>(r0)
            throw r9
        L_0x0083:
            M7.a r0 = M7.a.f4149a
            int r1 = r8.f15958f
            java.io.Serializable r2 = r8.j
            kotlin.jvm.internal.r r2 = (kotlin.jvm.internal.r) r2
            java.lang.Object r3 = r8.f15961i
            kotlin.jvm.internal.t r3 = (kotlin.jvm.internal.t) r3
            r4 = 3
            r5 = 2
            f0.M r6 = r8.f15959g
            r7 = 1
            if (r1 == 0) goto L_0x00c5
            if (r1 == r7) goto L_0x00bb
            if (r1 == r5) goto L_0x00af
            if (r1 != r4) goto L_0x00a7
            java.lang.Object r0 = r8.f15960h
            java.io.Serializable r0 = (java.io.Serializable) r0
            r2 = r0
            kotlin.jvm.internal.r r2 = (kotlin.jvm.internal.r) r2
            com.bumptech.glide.c.p(r9)
            goto L_0x00fc
        L_0x00a7:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x00af:
            java.lang.Object r1 = r8.f15960h
            java.io.Serializable r1 = (java.io.Serializable) r1
            kotlin.jvm.internal.r r1 = (kotlin.jvm.internal.r) r1
            com.bumptech.glide.c.p(r9)     // Catch:{ b -> 0x00b9 }
            goto L_0x00e6
        L_0x00b9:
            goto L_0x00ef
        L_0x00bb:
            java.lang.Object r1 = r8.f15960h
            java.io.Serializable r1 = (java.io.Serializable) r1
            kotlin.jvm.internal.t r1 = (kotlin.jvm.internal.t) r1
            com.bumptech.glide.c.p(r9)     // Catch:{ b -> 0x00b9 }
            goto L_0x00d4
        L_0x00c5:
            com.bumptech.glide.c.p(r9)
            r8.f15960h = r3     // Catch:{ b -> 0x00b9 }
            r8.f15958f = r7     // Catch:{ b -> 0x00b9 }
            java.lang.Object r9 = r6.j(r8)     // Catch:{ b -> 0x00b9 }
            if (r9 != r0) goto L_0x00d3
            goto L_0x0106
        L_0x00d3:
            r1 = r3
        L_0x00d4:
            r1.f20330a = r9     // Catch:{ b -> 0x00b9 }
            f0.W r9 = r6.h()     // Catch:{ b -> 0x00b9 }
            r8.f15960h = r2     // Catch:{ b -> 0x00b9 }
            r8.f15958f = r5     // Catch:{ b -> 0x00b9 }
            java.lang.Integer r9 = r9.a()     // Catch:{ b -> 0x00b9 }
            if (r9 != r0) goto L_0x00e5
            goto L_0x0106
        L_0x00e5:
            r1 = r2
        L_0x00e6:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch:{ b -> 0x00b9 }
            int r9 = r9.intValue()     // Catch:{ b -> 0x00b9 }
            r1.f20328a = r9     // Catch:{ b -> 0x00b9 }
            goto L_0x0104
        L_0x00ef:
            java.lang.Object r9 = r3.f20330a
            r8.f15960h = r2
            r8.f15958f = r4
            java.lang.Object r9 = r6.k(r9, r7, r8)
            if (r9 != r0) goto L_0x00fc
            goto L_0x0106
        L_0x00fc:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r2.f20328a = r9
        L_0x0104:
            H7.r r0 = H7.r.f2055a
        L_0x0106:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.C0887E.g(java.lang.Object):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [N7.j, V7.p] */
    public final Object invoke(Object obj) {
        d dVar = (d) obj;
        switch (this.f15957e) {
            case 0:
                return new C0887E((t) this.f15961i, this.f15959g, (r) this.j, dVar).g(H7.r.f2055a);
            default:
                return new C0887E(this.f15959g, (i) this.f15961i, (p) (j) this.j, dVar).g(H7.r.f2055a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0887E(t tVar, M m4, r rVar, d dVar) {
        super(1, dVar);
        this.f15961i = tVar;
        this.f15959g = m4;
        this.j = rVar;
    }
}
