package i8;

import L7.d;
import L7.i;
import f0.C0909p;
import j8.y;
import k8.C1375b;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.t;

/* renamed from: i8.e  reason: case insensitive filesystem */
public final class C1134e implements C1137h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17493a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f17494b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f17495c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f17496d;

    public C1134e(C1135f fVar, t tVar, C1137h hVar) {
        this.f17495c = fVar;
        this.f17496d = tVar;
        this.f17494b = hVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00d8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(java.lang.Object r8, L7.d r9) {
        /*
            r7 = this;
            int r0 = r7.f17493a
            switch(r0) {
                case 0: goto L_0x00a7;
                case 1: goto L_0x001b;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r7.f17495c
            L7.i r0 = (L7.i) r0
            java.lang.Object r1 = r7.f17496d
            java.lang.Object r2 = r7.f17494b
            j8.y r2 = (j8.y) r2
            java.lang.Object r8 = j8.C1305c.a(r0, r8, r1, r2, r9)
            M7.a r9 = M7.a.f4149a
            if (r8 != r9) goto L_0x0018
            goto L_0x001a
        L_0x0018:
            H7.r r8 = H7.r.f2055a
        L_0x001a:
            return r8
        L_0x001b:
            boolean r0 = r9 instanceof i8.C1148s
            if (r0 == 0) goto L_0x002e
            r0 = r9
            i8.s r0 = (i8.C1148s) r0
            int r1 = r0.f17544h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x002e
            int r1 = r1 - r2
            r0.f17544h = r1
            goto L_0x0033
        L_0x002e:
            i8.s r0 = new i8.s
            r0.<init>(r7, r9)
        L_0x0033:
            java.lang.Object r9 = r0.f17542f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17544h
            H7.r r3 = H7.r.f2055a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L_0x005b
            if (r2 == r6) goto L_0x0057
            if (r2 == r5) goto L_0x004f
            if (r2 != r4) goto L_0x0047
            goto L_0x0057
        L_0x0047:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x004f:
            java.lang.Object r8 = r0.f17541e
            i8.e r2 = r0.f17540d
            com.bumptech.glide.c.p(r9)
            goto L_0x0087
        L_0x0057:
            com.bumptech.glide.c.p(r9)
            goto L_0x0073
        L_0x005b:
            com.bumptech.glide.c.p(r9)
            java.lang.Object r9 = r7.f17495c
            kotlin.jvm.internal.q r9 = (kotlin.jvm.internal.q) r9
            boolean r9 = r9.f20327a
            if (r9 == 0) goto L_0x0075
            r0.f17544h = r6
            java.lang.Object r9 = r7.f17494b
            i8.h r9 = (i8.C1137h) r9
            java.lang.Object r8 = r9.c(r8, r0)
            if (r8 != r1) goto L_0x0073
            goto L_0x00a6
        L_0x0073:
            r1 = r3
            goto L_0x00a6
        L_0x0075:
            r0.f17540d = r7
            r0.f17541e = r8
            r0.f17544h = r5
            java.lang.Object r9 = r7.f17496d
            f0.p r9 = (f0.C0909p) r9
            java.lang.Object r9 = r9.invoke(r8, r0)
            if (r9 != r1) goto L_0x0086
            goto L_0x00a6
        L_0x0086:
            r2 = r7
        L_0x0087:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L_0x0073
            java.lang.Object r9 = r2.f17495c
            kotlin.jvm.internal.q r9 = (kotlin.jvm.internal.q) r9
            r9.f20327a = r6
            r9 = 0
            r0.f17540d = r9
            r0.f17541e = r9
            r0.f17544h = r4
            java.lang.Object r9 = r2.f17494b
            i8.h r9 = (i8.C1137h) r9
            java.lang.Object r8 = r9.c(r8, r0)
            if (r8 != r1) goto L_0x0073
        L_0x00a6:
            return r1
        L_0x00a7:
            boolean r0 = r9 instanceof i8.C1133d
            if (r0 == 0) goto L_0x00ba
            r0 = r9
            i8.d r0 = (i8.C1133d) r0
            int r1 = r0.f17492f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x00ba
            int r1 = r1 - r2
            r0.f17492f = r1
            goto L_0x00bf
        L_0x00ba:
            i8.d r0 = new i8.d
            r0.<init>(r7, r9)
        L_0x00bf:
            java.lang.Object r9 = r0.f17490d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17492f
            H7.r r3 = H7.r.f2055a
            r4 = 1
            if (r2 == 0) goto L_0x00d8
            if (r2 != r4) goto L_0x00d0
            com.bumptech.glide.c.p(r9)
            goto L_0x00f3
        L_0x00d0:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x00d8:
            com.bumptech.glide.c.p(r9)
            java.lang.Object r9 = r7.f17495c
            i8.f r9 = (i8.C1135f) r9
            r9.getClass()
            java.lang.Object r9 = r7.f17496d
            kotlin.jvm.internal.t r9 = (kotlin.jvm.internal.t) r9
            java.lang.Object r2 = r9.f20330a
            k8.u r5 = j8.C1305c.f19737b
            if (r2 == r5) goto L_0x00f5
            boolean r2 = kotlin.jvm.internal.k.a(r2, r8)
            if (r2 != 0) goto L_0x00f3
            goto L_0x00f5
        L_0x00f3:
            r1 = r3
            goto L_0x0103
        L_0x00f5:
            r9.f20330a = r8
            r0.f17492f = r4
            java.lang.Object r9 = r7.f17494b
            i8.h r9 = (i8.C1137h) r9
            java.lang.Object r8 = r9.c(r8, r0)
            if (r8 != r1) goto L_0x00f3
        L_0x0103:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i8.C1134e.c(java.lang.Object, L7.d):java.lang.Object");
    }

    public C1134e(q qVar, C1137h hVar, C0909p pVar) {
        this.f17495c = qVar;
        this.f17494b = hVar;
        this.f17496d = pVar;
    }

    public C1134e(C1137h hVar, i iVar) {
        this.f17495c = iVar;
        this.f17496d = C1375b.m(iVar);
        this.f17494b = new y(hVar, (d) null);
    }
}
