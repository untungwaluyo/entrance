package Q4;

import kotlin.jvm.internal.k;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final o f4800a;

    /* renamed from: b  reason: collision with root package name */
    public final o f4801b;

    public j(o oVar, o oVar2) {
        k.f(oVar, "localOverrideSettings");
        k.f(oVar2, "remoteSettings");
        this.f4800a = oVar;
        this.f4801b = oVar2;
    }

    public final double a() {
        Double b9 = this.f4800a.b();
        if (b9 != null) {
            double doubleValue = b9.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return doubleValue;
            }
        }
        Double b10 = this.f4801b.b();
        if (b10 != null) {
            double doubleValue2 = b10.doubleValue();
            if (0.0d > doubleValue2 || doubleValue2 > 1.0d) {
                return 1.0d;
            }
            return doubleValue2;
        }
        return 1.0d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0056 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(N7.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof Q4.i
            if (r0 == 0) goto L_0x0013
            r0 = r6
            Q4.i r0 = (Q4.i) r0
            int r1 = r0.f4799g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f4799g = r1
            goto L_0x0018
        L_0x0013:
            Q4.i r0 = new Q4.i
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f4797e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f4799g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            com.bumptech.glide.c.p(r6)
            goto L_0x0057
        L_0x002a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0032:
            Q4.j r2 = r0.f4796d
            com.bumptech.glide.c.p(r6)
            goto L_0x0049
        L_0x0038:
            com.bumptech.glide.c.p(r6)
            r0.f4796d = r5
            r0.f4799g = r4
            Q4.o r6 = r5.f4800a
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            r2 = r5
        L_0x0049:
            Q4.o r6 = r2.f4801b
            r2 = 0
            r0.f4796d = r2
            r0.f4799g = r3
            java.lang.Object r6 = r6.d(r0)
            if (r6 != r1) goto L_0x0057
            return r1
        L_0x0057:
            H7.r r6 = H7.r.f2055a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Q4.j.b(N7.c):java.lang.Object");
    }
}
