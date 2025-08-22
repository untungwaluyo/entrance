package d6;

import J5.b;
import kotlin.jvm.internal.k;

/* renamed from: d6.c  reason: case insensitive filesystem */
public final class C0853c {

    /* renamed from: a  reason: collision with root package name */
    public final b f15733a;

    public C0853c(b bVar) {
        k.f(bVar, "localdb");
        this.f15733a = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(N7.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof d6.C0851a
            if (r0 == 0) goto L_0x0013
            r0 = r5
            d6.a r0 = (d6.C0851a) r0
            int r1 = r0.f15729f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f15729f = r1
            goto L_0x0018
        L_0x0013:
            d6.a r0 = new d6.a
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f15727d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f15729f
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            com.bumptech.glide.c.p(r5)     // Catch:{ Exception -> 0x0027 }
            goto L_0x0043
        L_0x0027:
            r5 = move-exception
            goto L_0x0046
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            com.bumptech.glide.c.p(r5)
            J5.b r5 = r4.f15733a     // Catch:{ Exception -> 0x0027 }
            r0.f15729f = r3     // Catch:{ Exception -> 0x0027 }
            K5.p r5 = r5.f3168e     // Catch:{ Exception -> 0x0027 }
            I4.w r5 = (I4.w) r5     // Catch:{ Exception -> 0x0027 }
            java.lang.Object r5 = r5.getAll(r0)     // Catch:{ Exception -> 0x0027 }
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            java.util.List r5 = (java.util.List) r5     // Catch:{ Exception -> 0x0027 }
            goto L_0x004a
        L_0x0046:
            r5.printStackTrace()
            r5 = 0
        L_0x004a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d6.C0853c.a(N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(java.lang.String r5, N7.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof d6.C0852b
            if (r0 == 0) goto L_0x0013
            r0 = r6
            d6.b r0 = (d6.C0852b) r0
            int r1 = r0.f15732f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f15732f = r1
            goto L_0x0018
        L_0x0013:
            d6.b r0 = new d6.b
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f15730d
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f15732f
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            com.bumptech.glide.c.p(r6)     // Catch:{ Exception -> 0x0027 }
            goto L_0x0066
        L_0x0027:
            r5 = move-exception
            goto L_0x0069
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            com.bumptech.glide.c.p(r6)
            J5.b r6 = r4.f15733a     // Catch:{ Exception -> 0x0027 }
            r0.f15732f = r3     // Catch:{ Exception -> 0x0027 }
            r6.getClass()     // Catch:{ Exception -> 0x0027 }
            boolean r2 = d8.l.N(r5)     // Catch:{ Exception -> 0x0027 }
            K5.p r6 = r6.f3168e     // Catch:{ Exception -> 0x0027 }
            if (r2 == 0) goto L_0x004b
            I4.w r6 = (I4.w) r6     // Catch:{ Exception -> 0x0027 }
            java.lang.Object r5 = r6.getAll(r0)     // Catch:{ Exception -> 0x0027 }
        L_0x0049:
            r6 = r5
            goto L_0x0063
        L_0x004b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0027 }
            java.lang.String r3 = "%"
            r2.<init>(r3)     // Catch:{ Exception -> 0x0027 }
            r2.append(r5)     // Catch:{ Exception -> 0x0027 }
            r2.append(r3)     // Catch:{ Exception -> 0x0027 }
            java.lang.String r5 = r2.toString()     // Catch:{ Exception -> 0x0027 }
            I4.w r6 = (I4.w) r6     // Catch:{ Exception -> 0x0027 }
            java.lang.Object r5 = r6.searchLokasi(r5, r0)     // Catch:{ Exception -> 0x0027 }
            goto L_0x0049
        L_0x0063:
            if (r6 != r1) goto L_0x0066
            return r1
        L_0x0066:
            java.util.List r6 = (java.util.List) r6     // Catch:{ Exception -> 0x0027 }
            goto L_0x006d
        L_0x0069:
            r5.printStackTrace()
            r6 = 0
        L_0x006d:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: d6.C0853c.b(java.lang.String, N7.c):java.lang.Object");
    }
}
