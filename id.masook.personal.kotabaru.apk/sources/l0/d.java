package L0;

import I0.Z;
import I0.a0;
import K0.y;
import N7.j;
import R0.a;
import V7.p;

public final class d implements a0, y {

    /* renamed from: a  reason: collision with root package name */
    public final a f3675a;

    public d(a aVar) {
        this.f3675a = aVar;
    }

    public final Object a(Z z9, p pVar, j jVar) {
        return e(z9, pVar, jVar);
    }

    public final Object b(j jVar) {
        return Boolean.valueOf(this.f3675a.f3668a.T());
    }

    public final a c() {
        return this.f3675a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0015, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0011, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        android.support.v4.media.session.i.i(r1, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object d(java.lang.String r1, V7.l r2, N7.c r3) {
        /*
            r0 = this;
            L0.a r3 = r0.f3675a
            L0.g r1 = r3.C(r1)
            java.lang.Object r2 = r2.invoke(r1)     // Catch:{ all -> 0x000f }
            r3 = 0
            android.support.v4.media.session.i.i(r1, r3)
            return r2
        L_0x000f:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0011 }
        L_0x0011:
            r3 = move-exception
            android.support.v4.media.session.i.i(r1, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.d.d(java.lang.String, V7.l, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(I0.Z r6, V7.p r7, N7.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof L0.c
            if (r0 == 0) goto L_0x0013
            r0 = r8
            L0.c r0 = (L0.c) r0
            int r1 = r0.f3674h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f3674h = r1
            goto L_0x0018
        L_0x0013:
            L0.c r0 = new L0.c
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f3672f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f3674h
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            S0.a r6 = r0.f3671e
            L0.d r7 = r0.f3670d
            com.bumptech.glide.c.p(r8)     // Catch:{ all -> 0x002b }
            goto L_0x0072
        L_0x002b:
            r8 = move-exception
            goto L_0x0087
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            com.bumptech.glide.c.p(r8)
            L0.a r8 = r5.f3675a
            S0.a r8 = r8.f3668a
            r8.T()
            int r6 = r6.ordinal()
            if (r6 == 0) goto L_0x0058
            if (r6 == r3) goto L_0x0054
            r2 = 2
            if (r6 != r2) goto L_0x004e
            r8.I()
            goto L_0x005b
        L_0x004e:
            A1.a r6 = new A1.a
            r6.<init>()
            throw r6
        L_0x0054:
            r8.d0()
            goto L_0x005b
        L_0x0058:
            r8.Q()
        L_0x005b:
            K0.r r6 = new K0.r     // Catch:{ all -> 0x0082 }
            r2 = 1
            r6.<init>(r5, r2)     // Catch:{ all -> 0x0082 }
            r0.f3670d = r5     // Catch:{ all -> 0x0082 }
            r0.f3671e = r8     // Catch:{ all -> 0x0082 }
            r0.f3674h = r3     // Catch:{ all -> 0x0082 }
            java.lang.Object r6 = r7.invoke(r6, r0)     // Catch:{ all -> 0x0082 }
            if (r6 != r1) goto L_0x006e
            return r1
        L_0x006e:
            r7 = r5
            r4 = r8
            r8 = r6
            r6 = r4
        L_0x0072:
            r6.b0()     // Catch:{ all -> 0x002b }
            r6.H()
            boolean r6 = r6.T()
            if (r6 != 0) goto L_0x0081
            r7.getClass()
        L_0x0081:
            return r8
        L_0x0082:
            r6 = move-exception
            r7 = r5
            r4 = r8
            r8 = r6
            r6 = r4
        L_0x0087:
            r6.H()
            boolean r6 = r6.T()
            if (r6 != 0) goto L_0x0093
            r7.getClass()
        L_0x0093:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: L0.d.e(I0.Z, V7.p, N7.c):java.lang.Object");
    }
}
