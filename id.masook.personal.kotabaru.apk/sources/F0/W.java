package f0;

import L7.d;
import N7.j;
import java.util.concurrent.atomic.AtomicInteger;
import n8.C1472d;
import n8.C1473e;
import y1.C1867d;

public final class W {

    /* renamed from: a  reason: collision with root package name */
    public final C1472d f16020a = C1473e.a();

    /* renamed from: b  reason: collision with root package name */
    public final C1867d f16021b = new C1867d(24);

    /* renamed from: c  reason: collision with root package name */
    public final C0911s f16022c = new C0911s(new j(2, (d) null));

    /* JADX WARNING: type inference failed for: r3v3, types: [N7.j, V7.p] */
    public W(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.f16021b.f24375b).get());
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0063 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(V7.l r8, N7.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof f0.T
            if (r0 == 0) goto L_0x0013
            r0 = r9
            f0.T r0 = (f0.T) r0
            int r1 = r0.f16014h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f16014h = r1
            goto L_0x0018
        L_0x0013:
            f0.T r0 = new f0.T
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f16012f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f16014h
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0045
            if (r2 == r4) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r8 = r0.f16010d
            n8.a r8 = (n8.C1469a) r8
            com.bumptech.glide.c.p(r9)     // Catch:{ all -> 0x002f }
            goto L_0x0067
        L_0x002f:
            r9 = move-exception
            goto L_0x006f
        L_0x0031:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0039:
            n8.d r8 = r0.f16011e
            java.lang.Object r2 = r0.f16010d
            V7.l r2 = (V7.l) r2
            com.bumptech.glide.c.p(r9)
            r9 = r8
            r8 = r2
            goto L_0x0057
        L_0x0045:
            com.bumptech.glide.c.p(r9)
            r0.f16010d = r8
            n8.d r9 = r7.f16020a
            r0.f16011e = r9
            r0.f16014h = r4
            java.lang.Object r2 = r9.b(r0)
            if (r2 != r1) goto L_0x0057
            return r1
        L_0x0057:
            r0.f16010d = r9     // Catch:{ all -> 0x006b }
            r0.f16011e = r5     // Catch:{ all -> 0x006b }
            r0.f16014h = r3     // Catch:{ all -> 0x006b }
            java.lang.Object r8 = r8.invoke(r0)     // Catch:{ all -> 0x006b }
            if (r8 != r1) goto L_0x0064
            return r1
        L_0x0064:
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x0067:
            r8.a(r5)
            return r9
        L_0x006b:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x006f:
            r8.a(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.W.b(V7.l, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(V7.p r7, N7.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof f0.U
            if (r0 == 0) goto L_0x0013
            r0 = r8
            f0.U r0 = (f0.U) r0
            int r1 = r0.f16019h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f16019h = r1
            goto L_0x0018
        L_0x0013:
            f0.U r0 = new f0.U
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f16017f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f16019h
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            boolean r7 = r0.f16016e
            n8.d r0 = r0.f16015d
            com.bumptech.glide.c.p(r8)     // Catch:{ all -> 0x002c }
            goto L_0x0053
        L_0x002c:
            r8 = move-exception
            goto L_0x005d
        L_0x002e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0036:
            com.bumptech.glide.c.p(r8)
            n8.d r8 = r6.f16020a
            boolean r2 = r8.f()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)     // Catch:{ all -> 0x0059 }
            r0.f16015d = r8     // Catch:{ all -> 0x0059 }
            r0.f16016e = r2     // Catch:{ all -> 0x0059 }
            r0.f16019h = r3     // Catch:{ all -> 0x0059 }
            java.lang.Object r7 = r7.invoke(r5, r0)     // Catch:{ all -> 0x0059 }
            if (r7 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r0 = r8
            r8 = r7
            r7 = r2
        L_0x0053:
            if (r7 == 0) goto L_0x0058
            r0.a(r4)
        L_0x0058:
            return r8
        L_0x0059:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r2
        L_0x005d:
            if (r7 == 0) goto L_0x0062
            r0.a(r4)
        L_0x0062:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.W.c(V7.p, N7.c):java.lang.Object");
    }
}
