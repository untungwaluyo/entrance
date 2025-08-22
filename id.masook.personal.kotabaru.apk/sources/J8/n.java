package j8;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import f8.C0964u;
import h1.C1037l;
import h8.m;
import i8.C1136g;
import i8.C1137h;

public final class n extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public m f19767e;

    /* renamed from: f  reason: collision with root package name */
    public byte[] f19768f;

    /* renamed from: g  reason: collision with root package name */
    public int f19769g;

    /* renamed from: h  reason: collision with root package name */
    public int f19770h;

    /* renamed from: i  reason: collision with root package name */
    public int f19771i;
    public /* synthetic */ Object j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ C1136g[] f19772k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ C1037l f19773l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ h1.m f19774m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ C1137h f19775n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(C1136g[] gVarArr, C1037l lVar, h1.m mVar, C1137h hVar, d dVar) {
        super(2, dVar);
        this.f19772k = gVarArr;
        this.f19773l = lVar;
        this.f19774m = mVar;
        this.f19775n = hVar;
    }

    public final d d(d dVar, Object obj) {
        h1.m mVar = this.f19774m;
        n nVar = new n(this.f19772k, this.f19773l, mVar, this.f19775n, dVar);
        nVar.j = obj;
        return nVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: h8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v9, resolved type: I7.v} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: h8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: h8.i} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: h8.i} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b5 A[LOOP:1: B:27:0x00b5->B:36:0x00d5, LOOP_START, PHI: r9 r13 
      PHI: (r9v1 int) = (r9v0 int), (r9v2 int) binds: [B:25:0x00b2, B:36:0x00d5] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r13v3 I7.v) = (r13v2 I7.v), (r13v10 I7.v) binds: [B:25:0x00b2, B:36:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f19771i
            k8.u r3 = j8.C1305c.f19738c
            H7.r r4 = H7.r.f2055a
            r5 = 1
            r6 = 3
            r7 = 0
            r8 = 0
            if (r2 == 0) goto L_0x0057
            if (r2 == r5) goto L_0x0041
            r9 = 2
            if (r2 == r9) goto L_0x0031
            if (r2 != r6) goto L_0x0029
            int r2 = r0.f19770h
            int r9 = r0.f19769g
            byte[] r10 = r0.f19768f
            h8.m r11 = r0.f19767e
            java.lang.Object r12 = r0.j
            java.lang.Object[] r12 = (java.lang.Object[]) r12
            com.bumptech.glide.c.p(r21)
            r15 = 0
            goto L_0x0095
        L_0x0029:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0031:
            int r2 = r0.f19770h
            int r9 = r0.f19769g
            byte[] r10 = r0.f19768f
            h8.m r11 = r0.f19767e
            java.lang.Object r12 = r0.j
            java.lang.Object[] r12 = (java.lang.Object[]) r12
            com.bumptech.glide.c.p(r21)
            goto L_0x0095
        L_0x0041:
            int r2 = r0.f19770h
            int r9 = r0.f19769g
            byte[] r10 = r0.f19768f
            h8.m r11 = r0.f19767e
            java.lang.Object r12 = r0.j
            java.lang.Object[] r12 = (java.lang.Object[]) r12
            com.bumptech.glide.c.p(r21)
            r13 = r21
            h8.p r13 = (h8.p) r13
            java.lang.Object r13 = r13.f17206a
            goto L_0x00aa
        L_0x0057:
            com.bumptech.glide.c.p(r21)
            java.lang.Object r2 = r0.j
            f8.u r2 = (f8.C0964u) r2
            i8.g[] r9 = r0.f19772k
            int r9 = r9.length
            if (r9 != 0) goto L_0x0064
            return r4
        L_0x0064:
            java.lang.Object[] r12 = new java.lang.Object[r9]
            I7.m.e0(r12, r3, r7, r9)
            r10 = 6
            h8.i r11 = h8.c.a(r9, r8, r10)
            java.util.concurrent.atomic.AtomicInteger r10 = new java.util.concurrent.atomic.AtomicInteger
            r10.<init>(r9)
            r15 = 0
        L_0x0074:
            if (r15 >= r9) goto L_0x0092
            j8.m r14 = new j8.m
            i8.g[] r13 = r0.f19772k
            r18 = 0
            r16 = r13
            r13 = r14
            r7 = r14
            r14 = r16
            r19 = r15
            r16 = r10
            r17 = r11
            r13.<init>(r14, r15, r16, r17, r18)
            f8.C0966w.q(r2, r8, r8, r7, r6)
            int r15 = r19 + 1
            r7 = 0
            goto L_0x0074
        L_0x0092:
            byte[] r10 = new byte[r9]
            r2 = 0
        L_0x0095:
            int r2 = r2 + r5
            byte r2 = (byte) r2
            r0.j = r12
            r0.f19767e = r11
            r0.f19768f = r10
            r0.f19769g = r9
            r0.f19770h = r2
            r0.f19771i = r5
            java.lang.Object r13 = r11.g(r0)
            if (r13 != r1) goto L_0x00aa
            return r1
        L_0x00aa:
            boolean r7 = r13 instanceof h8.o
            if (r7 != 0) goto L_0x00af
            goto L_0x00b0
        L_0x00af:
            r13 = r8
        L_0x00b0:
            I7.v r13 = (I7.v) r13
            if (r13 != 0) goto L_0x00b5
            return r4
        L_0x00b5:
            int r7 = r13.f2839a
            r14 = r12[r7]
            java.lang.Object r13 = r13.f2840b
            r12[r7] = r13
            if (r14 != r3) goto L_0x00c1
            int r9 = r9 + -1
        L_0x00c1:
            byte r13 = r10[r7]
            if (r13 == r2) goto L_0x00d7
            byte r13 = (byte) r2
            r10[r7] = r13
            java.lang.Object r7 = r11.i()
            boolean r13 = r7 instanceof h8.o
            if (r13 != 0) goto L_0x00d1
            goto L_0x00d2
        L_0x00d1:
            r7 = r8
        L_0x00d2:
            r13 = r7
            I7.v r13 = (I7.v) r13
            if (r13 != 0) goto L_0x00b5
        L_0x00d7:
            if (r9 != 0) goto L_0x0095
            h1.l r7 = r0.f19773l
            java.lang.Object r7 = r7.f16892i
            i8.g[] r7 = (i8.C1136g[]) r7
            int r7 = r7.length
            h1.c[] r7 = new h1.C1028c[r7]
            h1.m r13 = r0.f19774m
            r14 = 14
            r15 = 0
            I7.m.b0(r15, r15, r14, r12, r7)
            r0.j = r12
            r0.f19767e = r11
            r0.f19768f = r10
            r0.f19769g = r9
            r0.f19770h = r2
            r0.f19771i = r6
            i8.h r14 = r0.f19775n
            java.lang.Object r7 = r13.a(r14, r7, r0)
            if (r7 != r1) goto L_0x0095
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j8.n.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((n) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
