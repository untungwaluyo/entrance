package I0;

import i8.C1137h;
import kotlin.jvm.internal.t;

public final class f0 implements C1137h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f2296a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1137h f2297b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String[] f2298c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int[] f2299d;

    public f0(t tVar, C1137h hVar, String[] strArr, int[] iArr) {
        this.f2296a = tVar;
        this.f2297b = hVar;
        this.f2298c = strArr;
        this.f2299d = iArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(int[] r14, L7.d r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof I0.e0
            if (r0 == 0) goto L_0x0013
            r0 = r15
            I0.e0 r0 = (I0.e0) r0
            int r1 = r0.f2294h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f2294h = r1
            goto L_0x0018
        L_0x0013:
            I0.e0 r0 = new I0.e0
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f2292f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f2294h
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L_0x0037
            if (r2 == r3) goto L_0x002f
            if (r2 != r4) goto L_0x0027
            goto L_0x002f
        L_0x0027:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x002f:
            int[] r14 = r0.f2291e
            I0.f0 r0 = r0.f2290d
            com.bumptech.glide.c.p(r15)
            goto L_0x009a
        L_0x0037:
            com.bumptech.glide.c.p(r15)
            kotlin.jvm.internal.t r15 = r13.f2296a
            java.lang.Object r2 = r15.f20330a
            java.lang.String[] r5 = r13.f2298c
            i8.h r6 = r13.f2297b
            if (r2 != 0) goto L_0x0055
            java.util.Set r15 = I7.m.l0(r5)
            r0.f2290d = r13
            r0.f2291e = r14
            r0.f2294h = r3
            java.lang.Object r15 = r6.c(r15, r0)
            if (r15 != r1) goto L_0x0099
            return r1
        L_0x0055:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r5.length
            r7 = 0
            r8 = 0
        L_0x005d:
            if (r7 >= r3) goto L_0x0082
            r9 = r5[r7]
            int r10 = r8 + 1
            java.lang.Object r11 = r15.f20330a
            if (r11 == 0) goto L_0x007a
            int[] r11 = (int[]) r11
            int[] r12 = r13.f2299d
            r8 = r12[r8]
            r11 = r11[r8]
            r8 = r14[r8]
            if (r11 == r8) goto L_0x0076
            r2.add(r9)
        L_0x0076:
            int r7 = r7 + 1
            r8 = r10
            goto L_0x005d
        L_0x007a:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "Required value was null."
            r14.<init>(r15)
            throw r14
        L_0x0082:
            boolean r15 = r2.isEmpty()
            if (r15 != 0) goto L_0x0099
            java.util.Set r15 = I7.n.s0(r2)
            r0.f2290d = r13
            r0.f2291e = r14
            r0.f2294h = r4
            java.lang.Object r15 = r6.c(r15, r0)
            if (r15 != r1) goto L_0x0099
            return r1
        L_0x0099:
            r0 = r13
        L_0x009a:
            kotlin.jvm.internal.t r15 = r0.f2296a
            r15.f20330a = r14
            H7.r r14 = H7.r.f2055a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.f0.c(int[], L7.d):java.lang.Object");
    }
}
