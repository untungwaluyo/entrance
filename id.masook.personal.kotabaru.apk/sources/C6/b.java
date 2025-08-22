package c6;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import f8.C0964u;
import java.util.HashMap;

public final class b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public Object f9141e;

    /* renamed from: f  reason: collision with root package name */
    public int f9142f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f9143g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ HashMap f9144h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f9145i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(e eVar, HashMap hashMap, String str, d dVar) {
        super(2, dVar);
        this.f9143g = eVar;
        this.f9144h = hashMap;
        this.f9145i = str;
    }

    public final d d(d dVar, Object obj) {
        return new b(this.f9143g, this.f9144h, this.f9145i, dVar);
    }

    /* JADX WARNING: type inference failed for: r3v49, types: [io.sentry.protocol.E, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01aa A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01af A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01d5 A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01da A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01e4 A[Catch:{ Exception -> 0x0038 }] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01e9 A[Catch:{ Exception -> 0x0038 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r20) {
        /*
            r19 = this;
            r1 = r19
            java.lang.String r0 = "message"
            M7.a r2 = M7.a.f4149a
            int r3 = r1.f9142f
            java.util.HashMap r4 = r1.f9144h
            r5 = 0
            r6 = 0
            java.lang.String r7 = "waktu_scan"
            r8 = 4
            r9 = 3
            r10 = 2
            r11 = 1
            c6.e r12 = r1.f9143g
            if (r3 == 0) goto L_0x004b
            if (r3 == r11) goto L_0x0044
            if (r3 == r10) goto L_0x003b
            if (r3 == r9) goto L_0x002f
            if (r3 != r8) goto L_0x0027
            java.lang.Object r0 = r1.f9141e
            java.lang.Exception r0 = (java.lang.Exception) r0
            com.bumptech.glide.c.p(r20)
            goto L_0x020c
        L_0x0027:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x002f:
            java.lang.Object r3 = r1.f9141e
            R8.P r3 = (R8.P) r3
            com.bumptech.glide.c.p(r20)     // Catch:{ Exception -> 0x0038 }
            goto L_0x01cf
        L_0x0038:
            r0 = move-exception
            goto L_0x01f1
        L_0x003b:
            java.lang.Object r0 = r1.f9141e
            R8.P r0 = (R8.P) r0
            com.bumptech.glide.c.p(r20)     // Catch:{ Exception -> 0x0038 }
            goto L_0x01a2
        L_0x0044:
            com.bumptech.glide.c.p(r20)     // Catch:{ Exception -> 0x0038 }
            r3 = r20
            goto L_0x0121
        L_0x004b:
            com.bumptech.glide.c.p(r20)
            androidx.lifecycle.F r3 = r12.f9166d     // Catch:{ Exception -> 0x0038 }
            M5.b r13 = r12.f9163a
            java.lang.Boolean r14 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0038 }
            r3.h(r14)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "keystoreStatus"
            android.content.SharedPreferences r14 = r13.f4130c     // Catch:{ Exception -> 0x0038 }
            boolean r3 = r14.getBoolean(r3, r5)     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x0114
            java.lang.String r0 = "Keystore Invalid"
            if (r13 == 0) goto L_0x007b
            io.sentry.protocol.E r3 = new io.sentry.protocol.E     // Catch:{ Exception -> 0x0038 }
            r3.<init>()     // Catch:{ Exception -> 0x0038 }
            id.masook.masookpersonal.data.remote.models.User r5 = r13.i()     // Catch:{ Exception -> 0x0038 }
            if (r5 == 0) goto L_0x0075
            java.lang.String r5 = r5.getEmail()     // Catch:{ Exception -> 0x0038 }
            goto L_0x0076
        L_0x0075:
            r5 = r6
        L_0x0076:
            r3.f19094a = r5     // Catch:{ Exception -> 0x0038 }
            io.sentry.C1267x1.g(r3)     // Catch:{ Exception -> 0x0038 }
        L_0x007b:
            io.sentry.X r3 = io.sentry.C1267x1.b()     // Catch:{ Exception -> 0x0038 }
            r3.K(r0)     // Catch:{ Exception -> 0x0038 }
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data r0 = new id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data     // Catch:{ Exception -> 0x0038 }
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse r3 = new id.masook.masookpersonal.data.remote.responses.PostPresensiResponse     // Catch:{ Exception -> 0x0038 }
            r3.<init>()     // Catch:{ Exception -> 0x0038 }
            r0.<init>()     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r3 = r4.get(r7)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0038 }
            r0.setWaktuScan(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "tipe"
            java.lang.Object r3 = r4.get(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0038 }
            r0.setTipe(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "label"
            java.lang.Object r3 = r4.get(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0038 }
            r0.setLabel(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "latitude"
            java.lang.Object r3 = r4.get(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0038 }
            r0.setLatitude(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "longitude"
            java.lang.Object r3 = r4.get(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0038 }
            r0.setLongitude(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "user_id"
            java.lang.Object r3 = r4.get(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x00d5
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.Integer r5 = new java.lang.Integer     // Catch:{ Exception -> 0x0038 }
            r5.<init>(r3)     // Catch:{ Exception -> 0x0038 }
            goto L_0x00d6
        L_0x00d5:
            r5 = r6
        L_0x00d6:
            r0.setUserId(r5)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = "jadwal_detail_id"
            java.lang.Object r3 = r4.get(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x00ed
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ Exception -> 0x0038 }
            java.lang.Integer r5 = new java.lang.Integer     // Catch:{ Exception -> 0x0038 }
            r5.<init>(r3)     // Catch:{ Exception -> 0x0038 }
            goto L_0x00ee
        L_0x00ed:
            r5 = r6
        L_0x00ee:
            r0.setJadwalDetailId(r5)     // Catch:{ Exception -> 0x0038 }
            java.lang.Integer r3 = new java.lang.Integer     // Catch:{ Exception -> 0x0038 }
            r3.<init>(r11)     // Catch:{ Exception -> 0x0038 }
            r0.setPresensiId(r3)     // Catch:{ Exception -> 0x0038 }
            id.masook.masookpersonal.data.remote.models.User r3 = r13.i()     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x0104
            java.lang.String r3 = r3.getNama()     // Catch:{ Exception -> 0x0038 }
            goto L_0x0105
        L_0x0104:
            r3 = r6
        L_0x0105:
            r0.setNama(r3)     // Catch:{ Exception -> 0x0038 }
            I7.s r3 = I7.s.f2836a     // Catch:{ Exception -> 0x0038 }
            r0.setAttributes(r3)     // Catch:{ Exception -> 0x0038 }
            androidx.lifecycle.F r3 = r12.f9168f     // Catch:{ Exception -> 0x0038 }
            r3.h(r0)     // Catch:{ Exception -> 0x0038 }
            goto L_0x0216
        L_0x0114:
            id.masook.masookpersonal.data.remote.api.APIServices r3 = r12.f9164b     // Catch:{ Exception -> 0x0038 }
            java.lang.String r13 = r1.f9145i     // Catch:{ Exception -> 0x0038 }
            r1.f9142f = r11     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r3 = r3.e(r13, r4, r1)     // Catch:{ Exception -> 0x0038 }
            if (r3 != r2) goto L_0x0121
            return r2
        L_0x0121:
            R8.P r3 = (R8.P) r3     // Catch:{ Exception -> 0x0038 }
            q8.L r11 = r3.f5164a     // Catch:{ Exception -> 0x0038 }
            boolean r11 = r11.f22492p     // Catch:{ Exception -> 0x0038 }
            if (r11 == 0) goto L_0x01b4
            androidx.lifecycle.F r0 = r12.f9166d     // Catch:{ Exception -> 0x0038 }
            M5.b r9 = r12.f9163a
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0038 }
            r0.h(r11)     // Catch:{ Exception -> 0x0038 }
            J5.b r0 = r12.f9165c     // Catch:{ Exception -> 0x0038 }
            L5.l r11 = new L5.l     // Catch:{ Exception -> 0x0038 }
            id.masook.masookpersonal.data.remote.models.User r13 = r9.i()     // Catch:{ Exception -> 0x0038 }
            if (r13 == 0) goto L_0x014e
            java.lang.Integer r13 = r13.getUserId()     // Catch:{ Exception -> 0x0038 }
            if (r13 == 0) goto L_0x014e
            int r13 = r13.intValue()     // Catch:{ Exception -> 0x0038 }
            long r13 = (long) r13     // Catch:{ Exception -> 0x0038 }
            java.lang.Long r15 = new java.lang.Long     // Catch:{ Exception -> 0x0038 }
            r15.<init>(r13)     // Catch:{ Exception -> 0x0038 }
            r14 = r15
            goto L_0x014f
        L_0x014e:
            r14 = r6
        L_0x014f:
            id.masook.masookpersonal.data.remote.models.User r13 = r9.i()     // Catch:{ Exception -> 0x0038 }
            if (r13 == 0) goto L_0x015a
            java.lang.Integer r13 = r13.getUserId()     // Catch:{ Exception -> 0x0038 }
            goto L_0x015b
        L_0x015a:
            r13 = r6
        L_0x015b:
            java.lang.String r15 = java.lang.String.valueOf(r13)     // Catch:{ Exception -> 0x0038 }
            id.masook.masookpersonal.data.remote.models.Organisasi r9 = r9.h()     // Catch:{ Exception -> 0x0038 }
            if (r9 == 0) goto L_0x016a
            java.lang.Integer r9 = r9.getOrganisasiId()     // Catch:{ Exception -> 0x0038 }
            goto L_0x016b
        L_0x016a:
            r9 = r6
        L_0x016b:
            java.lang.String r16 = java.lang.String.valueOf(r9)     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r7 = r4.get(r7)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0038 }
            if (r7 == 0) goto L_0x0185
            r9 = 10
            java.lang.String r5 = r7.substring(r5, r9)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r7 = "substring(...)"
            kotlin.jvm.internal.k.e(r5, r7)     // Catch:{ Exception -> 0x0038 }
            r17 = r5
            goto L_0x0187
        L_0x0185:
            r17 = r6
        L_0x0187:
            java.lang.String r18 = "1"
            r13 = r11
            r13.<init>(r14, r15, r16, r17, r18)     // Catch:{ Exception -> 0x0038 }
            r1.f9141e = r3     // Catch:{ Exception -> 0x0038 }
            r1.f9142f = r10     // Catch:{ Exception -> 0x0038 }
            K5.x r0 = r0.f3172i     // Catch:{ Exception -> 0x0038 }
            K5.h r0 = (K5.h) r0     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r0 = r0.replace(r11, r1)     // Catch:{ Exception -> 0x0038 }
            if (r0 != r2) goto L_0x019c
            goto L_0x019e
        L_0x019c:
            H7.r r0 = H7.r.f2055a     // Catch:{ Exception -> 0x0038 }
        L_0x019e:
            if (r0 != r2) goto L_0x01a1
            return r2
        L_0x01a1:
            r0 = r3
        L_0x01a2:
            androidx.lifecycle.F r3 = r12.f9168f     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r0 = r0.f5165b     // Catch:{ Exception -> 0x0038 }
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse r0 = (id.masook.masookpersonal.data.remote.responses.PostPresensiResponse) r0     // Catch:{ Exception -> 0x0038 }
            if (r0 == 0) goto L_0x01af
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data r0 = r0.getData()     // Catch:{ Exception -> 0x0038 }
            goto L_0x01b0
        L_0x01af:
            r0 = r6
        L_0x01b0:
            r3.h(r0)     // Catch:{ Exception -> 0x0038 }
            goto L_0x0216
        L_0x01b4:
            androidx.lifecycle.F r5 = r12.f9166d     // Catch:{ Exception -> 0x0038 }
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0038 }
            r5.h(r7)     // Catch:{ Exception -> 0x0038 }
            r1.f9141e = r3     // Catch:{ Exception -> 0x0038 }
            r1.f9142f = r9     // Catch:{ Exception -> 0x0038 }
            m8.e r5 = f8.F.f16199a     // Catch:{ Exception -> 0x0038 }
            m8.d r5 = m8.d.f20640c     // Catch:{ Exception -> 0x0038 }
            c6.c r7 = new c6.c     // Catch:{ Exception -> 0x0038 }
            r7.<init>(r12, r4, r6)     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r5 = f8.C0966w.z(r5, r7, r1)     // Catch:{ Exception -> 0x0038 }
            if (r5 != r2) goto L_0x01cf
            return r2
        L_0x01cf:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x0038 }
            q8.P r3 = r3.f5166c     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x01da
            java.lang.String r3 = r3.string()     // Catch:{ Exception -> 0x0038 }
            goto L_0x01db
        L_0x01da:
            r3 = r6
        L_0x01db:
            r5.<init>(r3)     // Catch:{ Exception -> 0x0038 }
            boolean r3 = r5.has(r0)     // Catch:{ Exception -> 0x0038 }
            if (r3 == 0) goto L_0x01e9
            java.lang.String r0 = r5.getString(r0)     // Catch:{ Exception -> 0x0038 }
            goto L_0x01eb
        L_0x01e9:
            java.lang.String r0 = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi"
        L_0x01eb:
            androidx.lifecycle.F r3 = r12.f9167e     // Catch:{ Exception -> 0x0038 }
            r3.h(r0)     // Catch:{ Exception -> 0x0038 }
            goto L_0x0216
        L_0x01f1:
            androidx.lifecycle.F r3 = r12.f9166d
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r3.h(r5)
            r1.f9141e = r0
            r1.f9142f = r8
            m8.e r3 = f8.F.f16199a
            m8.d r3 = m8.d.f20640c
            c6.c r5 = new c6.c
            r5.<init>(r12, r4, r6)
            java.lang.Object r3 = f8.C0966w.z(r3, r5, r1)
            if (r3 != r2) goto L_0x020c
            return r2
        L_0x020c:
            androidx.lifecycle.F r2 = r12.f9167e
            java.lang.String r3 = "Jaringan internet Anda terputus, sehingga gagal menghubungi server"
            r2.h(r3)
            r0.printStackTrace()
        L_0x0216:
            c6.a r0 = new c6.a
            androidx.lifecycle.F r2 = r12.f9167e
            androidx.lifecycle.F r3 = r12.f9166d
            androidx.lifecycle.F r4 = r12.f9168f
            r0.<init>(r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c6.b.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
