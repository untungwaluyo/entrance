package U5;

import H7.r;
import L7.d;
import N7.j;
import R8.P;
import V7.p;
import f8.C0964u;

public final class e extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public P f5642e;

    /* renamed from: f  reason: collision with root package name */
    public int f5643f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ k f5644g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f5645h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(k kVar, String str, d dVar) {
        super(2, dVar);
        this.f5644g = kVar;
        this.f5645h = str;
    }

    public final d d(d dVar, Object obj) {
        return new e(this.f5644g, this.f5645h, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x006e A[Catch:{ Exception -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007a A[Catch:{ Exception -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007f A[Catch:{ Exception -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008a A[Catch:{ Exception -> 0x0016 }, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r7) {
        /*
            r6 = this;
            M7.a r0 = M7.a.f4149a
            int r1 = r6.f5643f
            r2 = 3
            r3 = 2
            r4 = 1
            U5.k r5 = r6.f5644g
            if (r1 == 0) goto L_0x002b
            if (r1 == r4) goto L_0x0027
            if (r1 == r3) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            com.bumptech.glide.c.p(r7)     // Catch:{ Exception -> 0x0016 }
            goto L_0x00bd
        L_0x0016:
            r7 = move-exception
            goto L_0x00ac
        L_0x0019:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0021:
            R8.P r1 = r6.f5642e
            com.bumptech.glide.c.p(r7)     // Catch:{ Exception -> 0x0016 }
            goto L_0x0061
        L_0x0027:
            com.bumptech.glide.c.p(r7)     // Catch:{ Exception -> 0x0016 }
            goto L_0x0042
        L_0x002b:
            com.bumptech.glide.c.p(r7)
            androidx.lifecycle.F r7 = r5.f5676c     // Catch:{ Exception -> 0x0016 }
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0016 }
            r7.h(r1)     // Catch:{ Exception -> 0x0016 }
            id.masook.masookpersonal.data.remote.api.APIServices r7 = r5.f5674a     // Catch:{ Exception -> 0x0016 }
            java.lang.String r1 = r6.f5645h     // Catch:{ Exception -> 0x0016 }
            r6.f5643f = r4     // Catch:{ Exception -> 0x0016 }
            java.lang.Object r7 = r7.A(r1, r6)     // Catch:{ Exception -> 0x0016 }
            if (r7 != r0) goto L_0x0042
            return r0
        L_0x0042:
            r1 = r7
            R8.P r1 = (R8.P) r1     // Catch:{ Exception -> 0x0016 }
            q8.L r7 = r1.f5164a     // Catch:{ Exception -> 0x0016 }
            boolean r7 = r7.f22492p     // Catch:{ Exception -> 0x0016 }
            if (r7 == 0) goto L_0x008b
            J5.b r7 = r5.f5675b     // Catch:{ Exception -> 0x0016 }
            r6.f5642e = r1     // Catch:{ Exception -> 0x0016 }
            r6.f5643f = r3     // Catch:{ Exception -> 0x0016 }
            K5.u r7 = r7.f3171h     // Catch:{ Exception -> 0x0016 }
            K5.h r7 = (K5.h) r7     // Catch:{ Exception -> 0x0016 }
            java.lang.Object r7 = r7.deleteAllSaldoCuti(r6)     // Catch:{ Exception -> 0x0016 }
            if (r7 != r0) goto L_0x005c
            goto L_0x005e
        L_0x005c:
            H7.r r7 = H7.r.f2055a     // Catch:{ Exception -> 0x0016 }
        L_0x005e:
            if (r7 != r0) goto L_0x0061
            return r0
        L_0x0061:
            androidx.lifecycle.F r7 = r5.f5676c     // Catch:{ Exception -> 0x0016 }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0016 }
            r7.h(r3)     // Catch:{ Exception -> 0x0016 }
            java.lang.Object r7 = r1.f5165b     // Catch:{ Exception -> 0x0016 }
            id.masook.masookpersonal.data.remote.responses.GetSaldoCuitResponse r7 = (id.masook.masookpersonal.data.remote.responses.GetSaldoCuitResponse) r7     // Catch:{ Exception -> 0x0016 }
            if (r7 == 0) goto L_0x0073
            androidx.lifecycle.F r3 = r5.f5679f     // Catch:{ Exception -> 0x0016 }
            r3.h(r7)     // Catch:{ Exception -> 0x0016 }
        L_0x0073:
            java.lang.Object r7 = r1.f5165b     // Catch:{ Exception -> 0x0016 }
            id.masook.masookpersonal.data.remote.responses.GetSaldoCuitResponse r7 = (id.masook.masookpersonal.data.remote.responses.GetSaldoCuitResponse) r7     // Catch:{ Exception -> 0x0016 }
            r1 = 0
            if (r7 == 0) goto L_0x007f
            java.util.ArrayList r7 = r7.getData()     // Catch:{ Exception -> 0x0016 }
            goto L_0x0080
        L_0x007f:
            r7 = r1
        L_0x0080:
            r6.f5642e = r1     // Catch:{ Exception -> 0x0016 }
            r6.f5643f = r2     // Catch:{ Exception -> 0x0016 }
            java.lang.Object r7 = U5.k.a(r5, r7, r6)     // Catch:{ Exception -> 0x0016 }
            if (r7 != r0) goto L_0x00bd
            return r0
        L_0x008b:
            androidx.lifecycle.F r7 = r5.f5676c     // Catch:{ Exception -> 0x0016 }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0016 }
            r7.h(r0)     // Catch:{ Exception -> 0x0016 }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ Exception -> 0x0016 }
            q8.P r0 = r1.f5166c     // Catch:{ Exception -> 0x0016 }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0016 }
            java.lang.String r0 = r0.string()     // Catch:{ Exception -> 0x0016 }
            r7.<init>(r0)     // Catch:{ Exception -> 0x0016 }
            androidx.lifecycle.F r0 = r5.f5677d     // Catch:{ Exception -> 0x0016 }
            java.lang.String r1 = "message"
            java.lang.String r7 = r7.getString(r1)     // Catch:{ Exception -> 0x0016 }
            r0.h(r7)     // Catch:{ Exception -> 0x0016 }
            goto L_0x00bd
        L_0x00ac:
            androidx.lifecycle.F r0 = r5.f5676c
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.h(r1)
            androidx.lifecycle.F r0 = r5.f5677d
            java.lang.String r1 = "Jaringan internet Anda terputus, sehingga gagal menghubungi server"
            r0.h(r1)
            r7.printStackTrace()
        L_0x00bd:
            U5.p r7 = new U5.p
            androidx.lifecycle.F r0 = r5.f5677d
            androidx.lifecycle.F r1 = r5.f5676c
            androidx.lifecycle.F r2 = r5.f5679f
            r7.<init>(r0, r1, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: U5.e.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((e) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
