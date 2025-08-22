package V5;

import H7.r;
import N7.j;
import R8.P;
import V7.p;
import androidx.lifecycle.F;
import f8.C0964u;

public final class d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public P f6112e;

    /* renamed from: f  reason: collision with root package name */
    public int f6113f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ h f6114g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ F f6115h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(h hVar, F f9, L7.d dVar) {
        super(2, dVar);
        this.f6114g = hVar;
        this.f6115h = f9;
    }

    public final L7.d d(L7.d dVar, Object obj) {
        return new d(this.f6114g, this.f6115h, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x00d5 A[Catch:{ Exception -> 0x001c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r17) {
        /*
            r16 = this;
            r1 = r16
            java.lang.String r0 = "message"
            M7.a r2 = M7.a.f4149a
            int r3 = r1.f6113f
            androidx.lifecycle.F r4 = r1.f6115h
            r5 = 2
            r6 = 1
            r7 = 0
            V5.h r8 = r1.f6114g
            if (r3 == 0) goto L_0x002d
            if (r3 == r6) goto L_0x0027
            if (r3 != r5) goto L_0x001f
            R8.P r0 = r1.f6112e
            com.bumptech.glide.c.p(r17)     // Catch:{ Exception -> 0x001c }
            goto L_0x00ce
        L_0x001c:
            r0 = move-exception
            goto L_0x010c
        L_0x001f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0027:
            com.bumptech.glide.c.p(r17)     // Catch:{ Exception -> 0x001c }
            r3 = r17
            goto L_0x0064
        L_0x002d:
            com.bumptech.glide.c.p(r17)
            androidx.lifecycle.F r3 = r8.f6132d     // Catch:{ Exception -> 0x001c }
            M5.b r9 = r8.f6129a
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x001c }
            r3.h(r10)     // Catch:{ Exception -> 0x001c }
            id.masook.masookpersonal.data.remote.api.APIServices r3 = r8.f6130b     // Catch:{ Exception -> 0x001c }
            id.masook.masookpersonal.data.remote.models.User r10 = r9.i()     // Catch:{ Exception -> 0x001c }
            if (r10 == 0) goto L_0x0046
            java.lang.Integer r10 = r10.getUserId()     // Catch:{ Exception -> 0x001c }
            goto L_0x0047
        L_0x0046:
            r10 = r7
        L_0x0047:
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch:{ Exception -> 0x001c }
            id.masook.masookpersonal.data.remote.models.Organisasi r9 = r9.h()     // Catch:{ Exception -> 0x001c }
            if (r9 == 0) goto L_0x0056
            java.lang.Integer r9 = r9.getOrganisasiId()     // Catch:{ Exception -> 0x001c }
            goto L_0x0057
        L_0x0056:
            r9 = r7
        L_0x0057:
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch:{ Exception -> 0x001c }
            r1.f6113f = r6     // Catch:{ Exception -> 0x001c }
            java.lang.Object r3 = r3.y(r10, r9, r1)     // Catch:{ Exception -> 0x001c }
            if (r3 != r2) goto L_0x0064
            return r2
        L_0x0064:
            R8.P r3 = (R8.P) r3     // Catch:{ Exception -> 0x001c }
            q8.L r6 = r3.f5164a     // Catch:{ Exception -> 0x001c }
            boolean r6 = r6.f22492p     // Catch:{ Exception -> 0x001c }
            if (r6 == 0) goto L_0x00e4
            java.lang.Object r0 = r3.f5165b     // Catch:{ Exception -> 0x001c }
            id.masook.masookpersonal.data.remote.responses.GetPresensiTodayResponse r0 = (id.masook.masookpersonal.data.remote.responses.GetPresensiTodayResponse) r0     // Catch:{ Exception -> 0x001c }
            if (r0 == 0) goto L_0x00cf
            id.masook.masookpersonal.data.remote.responses.DataPresensiToday r0 = r0.getData()     // Catch:{ Exception -> 0x001c }
            if (r0 == 0) goto L_0x00cf
            java.lang.String r0 = r0.getWaktuScan()     // Catch:{ Exception -> 0x001c }
            if (r0 == 0) goto L_0x00cf
            J5.b r6 = r8.f6131c     // Catch:{ Exception -> 0x001c }
            M5.b r9 = r8.f6129a
            L5.l r15 = new L5.l     // Catch:{ Exception -> 0x001c }
            id.masook.masookpersonal.data.remote.models.User r10 = r9.i()     // Catch:{ Exception -> 0x001c }
            if (r10 == 0) goto L_0x008f
            java.lang.Integer r10 = r10.getUserId()     // Catch:{ Exception -> 0x001c }
            goto L_0x0090
        L_0x008f:
            r10 = r7
        L_0x0090:
            java.lang.String r12 = java.lang.String.valueOf(r10)     // Catch:{ Exception -> 0x001c }
            id.masook.masookpersonal.data.remote.models.Organisasi r9 = r9.h()     // Catch:{ Exception -> 0x001c }
            if (r9 == 0) goto L_0x009f
            java.lang.Integer r9 = r9.getOrganisasiId()     // Catch:{ Exception -> 0x001c }
            goto L_0x00a0
        L_0x009f:
            r9 = r7
        L_0x00a0:
            java.lang.String r13 = java.lang.String.valueOf(r9)     // Catch:{ Exception -> 0x001c }
            r9 = 0
            r10 = 10
            java.lang.String r14 = r0.substring(r9, r10)     // Catch:{ Exception -> 0x001c }
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.k.e(r14, r0)     // Catch:{ Exception -> 0x001c }
            java.lang.String r0 = "1"
            r11 = 0
            r10 = r15
            r9 = r15
            r15 = r0
            r10.<init>(r11, r12, r13, r14, r15)     // Catch:{ Exception -> 0x001c }
            r1.f6112e = r3     // Catch:{ Exception -> 0x001c }
            r1.f6113f = r5     // Catch:{ Exception -> 0x001c }
            K5.x r0 = r6.f3172i     // Catch:{ Exception -> 0x001c }
            K5.h r0 = (K5.h) r0     // Catch:{ Exception -> 0x001c }
            java.lang.Object r0 = r0.replace(r9, r1)     // Catch:{ Exception -> 0x001c }
            if (r0 != r2) goto L_0x00c8
            goto L_0x00ca
        L_0x00c8:
            H7.r r0 = H7.r.f2055a     // Catch:{ Exception -> 0x001c }
        L_0x00ca:
            if (r0 != r2) goto L_0x00cd
            return r2
        L_0x00cd:
            r0 = r3
        L_0x00ce:
            r3 = r0
        L_0x00cf:
            java.lang.Object r0 = r3.f5165b     // Catch:{ Exception -> 0x001c }
            id.masook.masookpersonal.data.remote.responses.GetPresensiTodayResponse r0 = (id.masook.masookpersonal.data.remote.responses.GetPresensiTodayResponse) r0     // Catch:{ Exception -> 0x001c }
            if (r0 == 0) goto L_0x00d9
            id.masook.masookpersonal.data.remote.responses.DataPresensiToday r7 = r0.getData()     // Catch:{ Exception -> 0x001c }
        L_0x00d9:
            r4.h(r7)     // Catch:{ Exception -> 0x001c }
            androidx.lifecycle.F r0 = r8.f6132d     // Catch:{ Exception -> 0x001c }
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x001c }
            r0.h(r2)     // Catch:{ Exception -> 0x001c }
            goto L_0x011d
        L_0x00e4:
            androidx.lifecycle.F r2 = r8.f6132d     // Catch:{ Exception -> 0x001c }
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x001c }
            r2.h(r5)     // Catch:{ Exception -> 0x001c }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x001c }
            q8.P r3 = r3.f5166c     // Catch:{ Exception -> 0x001c }
            kotlin.jvm.internal.k.c(r3)     // Catch:{ Exception -> 0x001c }
            java.lang.String r3 = r3.string()     // Catch:{ Exception -> 0x001c }
            r2.<init>(r3)     // Catch:{ Exception -> 0x001c }
            boolean r3 = r2.has(r0)     // Catch:{ Exception -> 0x001c }
            if (r3 == 0) goto L_0x0104
            java.lang.String r0 = r2.getString(r0)     // Catch:{ Exception -> 0x001c }
            goto L_0x0106
        L_0x0104:
            java.lang.String r0 = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi"
        L_0x0106:
            androidx.lifecycle.F r2 = r8.f6133e     // Catch:{ Exception -> 0x001c }
            r2.h(r0)     // Catch:{ Exception -> 0x001c }
            goto L_0x011d
        L_0x010c:
            androidx.lifecycle.F r2 = r8.f6132d
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.h(r3)
            androidx.lifecycle.F r2 = r8.f6133e
            java.lang.String r3 = "Jaringan internet Anda terputus, sehingga gagal menghubungi server"
            r2.h(r3)
            r0.printStackTrace()
        L_0x011d:
            V5.b r0 = new V5.b
            androidx.lifecycle.F r2 = r8.f6133e
            androidx.lifecycle.F r3 = r8.f6132d
            r0.<init>(r4, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: V5.d.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((d) d((L7.d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
