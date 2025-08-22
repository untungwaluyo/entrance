package M4;

import C4.e;
import L7.i;
import Q4.j;
import V3.g;
import kotlin.jvm.internal.k;

public final class U implements Q {

    /* renamed from: f  reason: collision with root package name */
    public static final double f3984f = Math.random();

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f3985g = 0;

    /* renamed from: a  reason: collision with root package name */
    public final g f3986a;

    /* renamed from: b  reason: collision with root package name */
    public final e f3987b;

    /* renamed from: c  reason: collision with root package name */
    public final j f3988c;

    /* renamed from: d  reason: collision with root package name */
    public final C0130l f3989d;

    /* renamed from: e  reason: collision with root package name */
    public final i f3990e;

    public U(g gVar, e eVar, j jVar, C0130l lVar, i iVar) {
        k.f(gVar, "firebaseApp");
        k.f(eVar, "firebaseInstallations");
        k.f(jVar, "sessionSettings");
        k.f(lVar, "eventGDTLogger");
        k.f(iVar, "backgroundDispatcher");
        this.f3986a = gVar;
        this.f3987b = eVar;
        this.f3988c = jVar;
        this.f3989d = lVar;
        this.f3990e = iVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(M4.U r4, N7.c r5) {
        /*
            boolean r0 = r5 instanceof M4.T
            if (r0 == 0) goto L_0x0013
            r0 = r5
            M4.T r0 = (M4.T) r0
            int r1 = r0.f3983g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f3983g = r1
            goto L_0x0018
        L_0x0013:
            M4.T r0 = new M4.T
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f3981e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f3983g
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            M4.U r4 = r0.f3980d
            com.bumptech.glide.c.p(r5)
            goto L_0x0041
        L_0x0029:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0031:
            com.bumptech.glide.c.p(r5)
            r0.f3980d = r4
            r0.f3983g = r3
            Q4.j r5 = r4.f3988c
            java.lang.Object r5 = r5.b(r0)
            if (r5 != r1) goto L_0x0041
            goto L_0x0072
        L_0x0041:
            Q4.j r5 = r4.f3988c
            Q4.o r0 = r5.f4800a
            java.lang.Boolean r0 = r0.a()
            if (r0 == 0) goto L_0x0050
            boolean r3 = r0.booleanValue()
            goto L_0x005c
        L_0x0050:
            Q4.o r5 = r5.f4801b
            java.lang.Boolean r5 = r5.a()
            if (r5 == 0) goto L_0x005c
            boolean r3 = r5.booleanValue()
        L_0x005c:
            if (r3 != 0) goto L_0x0061
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L_0x0072
        L_0x0061:
            Q4.j r4 = r4.f3988c
            double r4 = r4.a()
            double r0 = f3984f
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 > 0) goto L_0x0070
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            goto L_0x0072
        L_0x0070:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
        L_0x0072:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.U.a(M4.U, N7.c):java.lang.Object");
    }
}
