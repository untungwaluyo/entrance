package h8;

import k8.u;

public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final u f17157a = new u("NO_ELEMENT", 0);

    public static i a(int i6, d dVar, int i9) {
        i sVar;
        int i10 = i9 & 2;
        d dVar2 = d.f17158a;
        if (i10 != 0) {
            dVar = dVar2;
        }
        if (i6 != -2) {
            if (i6 != -1) {
                if (i6 != 0) {
                    if (i6 == Integer.MAX_VALUE) {
                        return new i(Integer.MAX_VALUE);
                    }
                    if (dVar == dVar2) {
                        return new i(i6);
                    }
                    return new s(i6, dVar);
                } else if (dVar == dVar2) {
                    sVar = new i(0);
                } else {
                    sVar = new s(1, dVar);
                }
            } else if (dVar == dVar2) {
                return new s(1, d.f17159b);
            } else {
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
        } else if (dVar == dVar2) {
            m.f17203n0.getClass();
            sVar = new i(l.f17202b);
        } else {
            sVar = new s(1, dVar);
        }
        return sVar;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [N7.c] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(h8.w r4, V7.a r5, N7.c r6) {
        /*
            boolean r0 = r6 instanceof h8.t
            if (r0 == 0) goto L_0x0013
            r0 = r6
            h8.t r0 = (h8.t) r0
            int r1 = r0.f17212f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f17212f = r1
            goto L_0x0018
        L_0x0013:
            h8.t r0 = new h8.t
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.f17211e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f17212f
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            V7.a r4 = r0.f17210d
            r5 = r4
            V7.a r5 = (V7.a) r5
            com.bumptech.glide.c.p(r6)     // Catch:{ all -> 0x002c }
            goto L_0x0068
        L_0x002c:
            r4 = move-exception
            goto L_0x006e
        L_0x002e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0036:
            com.bumptech.glide.c.p(r6)
            L7.i r6 = r0.f4370b
            kotlin.jvm.internal.k.c(r6)
            f8.s r2 = f8.C0962s.f16272b
            L7.g r6 = r6.u(r2)
            if (r6 != r4) goto L_0x0072
            r0.f17210d = r5     // Catch:{ all -> 0x002c }
            r0.f17212f = r3     // Catch:{ all -> 0x002c }
            f8.h r6 = new f8.h     // Catch:{ all -> 0x002c }
            L7.d r0 = c1.K.p(r0)     // Catch:{ all -> 0x002c }
            r6.<init>(r3, r0)     // Catch:{ all -> 0x002c }
            r6.u()     // Catch:{ all -> 0x002c }
            h8.u r0 = new h8.u     // Catch:{ all -> 0x002c }
            r2 = 0
            r0.<init>(r6, r2)     // Catch:{ all -> 0x002c }
            h8.v r4 = (h8.v) r4     // Catch:{ all -> 0x002c }
            r4.h0(r0)     // Catch:{ all -> 0x002c }
            java.lang.Object r4 = r6.t()     // Catch:{ all -> 0x002c }
            if (r4 != r1) goto L_0x0068
            return r1
        L_0x0068:
            r5.invoke()
            H7.r r4 = H7.r.f2055a
            return r4
        L_0x006e:
            r5.invoke()
            throw r4
        L_0x0072:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.c.b(h8.w, V7.a, N7.c):java.lang.Object");
    }
}
