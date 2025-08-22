package a6;

import H7.r;
import L7.d;
import N7.j;
import R8.P;
import V7.p;
import f8.C0964u;
import java.util.HashMap;

/* renamed from: a6.f  reason: case insensitive filesystem */
public final class C0269f extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public P f6736e;

    /* renamed from: f  reason: collision with root package name */
    public int f6737f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0270g f6738g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ HashMap f6739h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f6740i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0269f(C0270g gVar, HashMap hashMap, String str, d dVar) {
        super(2, dVar);
        this.f6738g = gVar;
        this.f6739h = hashMap;
        this.f6740i = str;
    }

    public final d d(d dVar, Object obj) {
        return new C0269f(this.f6738g, this.f6739h, this.f6740i, dVar);
    }

    /* JADX WARNING: type inference failed for: r9v2, types: [id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data] */
    /* JADX WARNING: type inference failed for: r2v36, types: [io.sentry.protocol.E, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x018d A[Catch:{ Exception -> 0x001f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            java.lang.String r0 = "message"
            M7.a r2 = M7.a.f4149a
            int r3 = r1.f6737f
            java.util.HashMap r4 = r1.f6739h
            r5 = 0
            java.lang.String r6 = "waktu_scan"
            r7 = 2
            r8 = 1
            r9 = 0
            a6.g r10 = r1.f6738g
            if (r3 == 0) goto L_0x0031
            if (r3 == r8) goto L_0x002a
            if (r3 != r7) goto L_0x0022
            R8.P r0 = r1.f6736e
            com.bumptech.glide.c.p(r18)     // Catch:{ Exception -> 0x001f }
            goto L_0x0185
        L_0x001f:
            r0 = move-exception
            goto L_0x01cf
        L_0x0022:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x002a:
            com.bumptech.glide.c.p(r18)     // Catch:{ Exception -> 0x001f }
            r3 = r18
            goto L_0x0105
        L_0x0031:
            com.bumptech.glide.c.p(r18)
            androidx.lifecycle.F r3 = r10.f6744d     // Catch:{ Exception -> 0x001f }
            M5.b r11 = r10.f6741a
            java.lang.Boolean r12 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x001f }
            r3.h(r12)     // Catch:{ Exception -> 0x001f }
            java.lang.String r3 = "keystoreStatus"
            android.content.SharedPreferences r12 = r11.f4130c     // Catch:{ Exception -> 0x001f }
            boolean r3 = r12.getBoolean(r3, r5)     // Catch:{ Exception -> 0x001f }
            if (r3 == 0) goto L_0x00f8
            java.lang.String r0 = "Keystore Invalid"
            if (r11 == 0) goto L_0x0061
            io.sentry.protocol.E r2 = new io.sentry.protocol.E     // Catch:{ Exception -> 0x001f }
            r2.<init>()     // Catch:{ Exception -> 0x001f }
            id.masook.masookpersonal.data.remote.models.User r3 = r11.i()     // Catch:{ Exception -> 0x001f }
            if (r3 == 0) goto L_0x005b
            java.lang.String r3 = r3.getEmail()     // Catch:{ Exception -> 0x001f }
            goto L_0x005c
        L_0x005b:
            r3 = r9
        L_0x005c:
            r2.f19094a = r3     // Catch:{ Exception -> 0x001f }
            io.sentry.C1267x1.g(r2)     // Catch:{ Exception -> 0x001f }
        L_0x0061:
            io.sentry.X r2 = io.sentry.C1267x1.b()     // Catch:{ Exception -> 0x001f }
            r2.K(r0)     // Catch:{ Exception -> 0x001f }
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data r0 = new id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data     // Catch:{ Exception -> 0x001f }
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse r2 = new id.masook.masookpersonal.data.remote.responses.PostPresensiResponse     // Catch:{ Exception -> 0x001f }
            r2.<init>()     // Catch:{ Exception -> 0x001f }
            r0.<init>()     // Catch:{ Exception -> 0x001f }
            java.lang.Object r2 = r4.get(r6)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x001f }
            r0.setWaktuScan(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = "tipe"
            java.lang.Object r2 = r4.get(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x001f }
            r0.setTipe(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = "label"
            java.lang.Object r2 = r4.get(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x001f }
            r0.setLabel(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = "latitude"
            java.lang.Object r2 = r4.get(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x001f }
            r0.setLatitude(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = "longitude"
            java.lang.Object r2 = r4.get(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x001f }
            r0.setLongitude(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = "user_id"
            java.lang.Object r2 = r4.get(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x001f }
            if (r2 == 0) goto L_0x00bb
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.Integer r3 = new java.lang.Integer     // Catch:{ Exception -> 0x001f }
            r3.<init>(r2)     // Catch:{ Exception -> 0x001f }
            goto L_0x00bc
        L_0x00bb:
            r3 = r9
        L_0x00bc:
            r0.setUserId(r3)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = "jadwal_detail_id"
            java.lang.Object r2 = r4.get(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x001f }
            if (r2 == 0) goto L_0x00d3
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ Exception -> 0x001f }
            java.lang.Integer r3 = new java.lang.Integer     // Catch:{ Exception -> 0x001f }
            r3.<init>(r2)     // Catch:{ Exception -> 0x001f }
            goto L_0x00d4
        L_0x00d3:
            r3 = r9
        L_0x00d4:
            r0.setJadwalDetailId(r3)     // Catch:{ Exception -> 0x001f }
            java.lang.Integer r2 = new java.lang.Integer     // Catch:{ Exception -> 0x001f }
            r2.<init>(r8)     // Catch:{ Exception -> 0x001f }
            r0.setPresensiId(r2)     // Catch:{ Exception -> 0x001f }
            id.masook.masookpersonal.data.remote.models.User r2 = r11.i()     // Catch:{ Exception -> 0x001f }
            if (r2 == 0) goto L_0x00e9
            java.lang.String r9 = r2.getNama()     // Catch:{ Exception -> 0x001f }
        L_0x00e9:
            r0.setNama(r9)     // Catch:{ Exception -> 0x001f }
            I7.s r2 = I7.s.f2836a     // Catch:{ Exception -> 0x001f }
            r0.setAttributes(r2)     // Catch:{ Exception -> 0x001f }
            androidx.lifecycle.F r2 = r10.f6745e     // Catch:{ Exception -> 0x001f }
            r2.h(r0)     // Catch:{ Exception -> 0x001f }
            goto L_0x01e0
        L_0x00f8:
            id.masook.masookpersonal.data.remote.api.APIServices r3 = r10.f6742b     // Catch:{ Exception -> 0x001f }
            java.lang.String r11 = r1.f6740i     // Catch:{ Exception -> 0x001f }
            r1.f6737f = r8     // Catch:{ Exception -> 0x001f }
            java.lang.Object r3 = r3.r(r11, r4, r1)     // Catch:{ Exception -> 0x001f }
            if (r3 != r2) goto L_0x0105
            return r2
        L_0x0105:
            R8.P r3 = (R8.P) r3     // Catch:{ Exception -> 0x001f }
            q8.L r8 = r3.f5164a     // Catch:{ Exception -> 0x001f }
            boolean r11 = r8.f22492p     // Catch:{ Exception -> 0x001f }
            if (r11 == 0) goto L_0x0195
            androidx.lifecycle.F r0 = r10.f6744d     // Catch:{ Exception -> 0x001f }
            M5.b r8 = r10.f6741a
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x001f }
            r0.h(r11)     // Catch:{ Exception -> 0x001f }
            J5.b r0 = r10.f6743c     // Catch:{ Exception -> 0x001f }
            L5.l r15 = new L5.l     // Catch:{ Exception -> 0x001f }
            id.masook.masookpersonal.data.remote.models.User r11 = r8.i()     // Catch:{ Exception -> 0x001f }
            if (r11 == 0) goto L_0x0132
            java.lang.Integer r11 = r11.getUserId()     // Catch:{ Exception -> 0x001f }
            if (r11 == 0) goto L_0x0132
            int r11 = r11.intValue()     // Catch:{ Exception -> 0x001f }
            long r11 = (long) r11     // Catch:{ Exception -> 0x001f }
            java.lang.Long r13 = new java.lang.Long     // Catch:{ Exception -> 0x001f }
            r13.<init>(r11)     // Catch:{ Exception -> 0x001f }
            r12 = r13
            goto L_0x0133
        L_0x0132:
            r12 = r9
        L_0x0133:
            id.masook.masookpersonal.data.remote.models.User r11 = r8.i()     // Catch:{ Exception -> 0x001f }
            if (r11 == 0) goto L_0x013e
            java.lang.Integer r11 = r11.getUserId()     // Catch:{ Exception -> 0x001f }
            goto L_0x013f
        L_0x013e:
            r11 = r9
        L_0x013f:
            java.lang.String r13 = java.lang.String.valueOf(r11)     // Catch:{ Exception -> 0x001f }
            id.masook.masookpersonal.data.remote.models.Organisasi r8 = r8.h()     // Catch:{ Exception -> 0x001f }
            if (r8 == 0) goto L_0x014e
            java.lang.Integer r8 = r8.getOrganisasiId()     // Catch:{ Exception -> 0x001f }
            goto L_0x014f
        L_0x014e:
            r8 = r9
        L_0x014f:
            java.lang.String r14 = java.lang.String.valueOf(r8)     // Catch:{ Exception -> 0x001f }
            java.lang.Object r4 = r4.get(r6)     // Catch:{ Exception -> 0x001f }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x001f }
            if (r4 == 0) goto L_0x0167
            r6 = 10
            java.lang.String r4 = r4.substring(r5, r6)     // Catch:{ Exception -> 0x001f }
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.k.e(r4, r5)     // Catch:{ Exception -> 0x001f }
            goto L_0x0168
        L_0x0167:
            r4 = r9
        L_0x0168:
            java.lang.String r16 = "1"
            r11 = r15
            r5 = r15
            r15 = r4
            r11.<init>(r12, r13, r14, r15, r16)     // Catch:{ Exception -> 0x001f }
            r1.f6736e = r3     // Catch:{ Exception -> 0x001f }
            r1.f6737f = r7     // Catch:{ Exception -> 0x001f }
            K5.x r0 = r0.f3172i     // Catch:{ Exception -> 0x001f }
            K5.h r0 = (K5.h) r0     // Catch:{ Exception -> 0x001f }
            java.lang.Object r0 = r0.replace(r5, r1)     // Catch:{ Exception -> 0x001f }
            if (r0 != r2) goto L_0x017f
            goto L_0x0181
        L_0x017f:
            H7.r r0 = H7.r.f2055a     // Catch:{ Exception -> 0x001f }
        L_0x0181:
            if (r0 != r2) goto L_0x0184
            return r2
        L_0x0184:
            r0 = r3
        L_0x0185:
            androidx.lifecycle.F r2 = r10.f6745e     // Catch:{ Exception -> 0x001f }
            java.lang.Object r0 = r0.f5165b     // Catch:{ Exception -> 0x001f }
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse r0 = (id.masook.masookpersonal.data.remote.responses.PostPresensiResponse) r0     // Catch:{ Exception -> 0x001f }
            if (r0 == 0) goto L_0x0191
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data r9 = r0.getData()     // Catch:{ Exception -> 0x001f }
        L_0x0191:
            r2.h(r9)     // Catch:{ Exception -> 0x001f }
            goto L_0x01e0
        L_0x0195:
            int r2 = r8.f22481d     // Catch:{ Exception -> 0x001f }
            r4 = 502(0x1f6, float:7.03E-43)
            if (r2 != r4) goto L_0x01a8
            L8.d r0 = L8.d.b()     // Catch:{ Exception -> 0x001f }
            P6.c r2 = new P6.c     // Catch:{ Exception -> 0x001f }
            r2.<init>()     // Catch:{ Exception -> 0x001f }
            r0.e(r2)     // Catch:{ Exception -> 0x001f }
            goto L_0x01e0
        L_0x01a8:
            androidx.lifecycle.F r2 = r10.f6744d     // Catch:{ Exception -> 0x001f }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x001f }
            r2.h(r4)     // Catch:{ Exception -> 0x001f }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x001f }
            q8.P r3 = r3.f5166c     // Catch:{ Exception -> 0x001f }
            if (r3 == 0) goto L_0x01b9
            java.lang.String r9 = r3.string()     // Catch:{ Exception -> 0x001f }
        L_0x01b9:
            r2.<init>(r9)     // Catch:{ Exception -> 0x001f }
            boolean r3 = r2.has(r0)     // Catch:{ Exception -> 0x001f }
            if (r3 == 0) goto L_0x01c7
            java.lang.String r0 = r2.getString(r0)     // Catch:{ Exception -> 0x001f }
            goto L_0x01c9
        L_0x01c7:
            java.lang.String r0 = "Terjadi kesalahan pada sistem, harap coba beberapa saat lagi"
        L_0x01c9:
            androidx.lifecycle.F r2 = r10.f6746f     // Catch:{ Exception -> 0x001f }
            r2.h(r0)     // Catch:{ Exception -> 0x001f }
            goto L_0x01e0
        L_0x01cf:
            androidx.lifecycle.F r2 = r10.f6744d
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.h(r3)
            androidx.lifecycle.F r2 = r10.f6746f
            java.lang.String r3 = "Jaringan internet Anda terputus, sehingga gagal menghubungi server"
            r2.h(r3)
            r0.printStackTrace()
        L_0x01e0:
            a6.b r0 = new a6.b
            androidx.lifecycle.F r2 = r10.f6745e
            androidx.lifecycle.F r3 = r10.f6746f
            androidx.lifecycle.F r4 = r10.f6744d
            r0.<init>(r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a6.C0269f.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C0269f) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
