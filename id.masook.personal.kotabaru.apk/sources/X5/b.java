package X5;

import H7.r;
import L7.d;
import N7.j;
import V7.p;
import f8.C0964u;

public final class b extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public Object f6382e;

    /* renamed from: f  reason: collision with root package name */
    public int f6383f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ e f6384g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f6385h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(e eVar, String str, d dVar) {
        super(2, dVar);
        this.f6384g = eVar;
        this.f6385h = str;
    }

    public final d d(d dVar, Object obj) {
        return new b(this.f6384g, this.f6385h, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x010d A[Catch:{ Exception -> 0x0021 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0120 A[Catch:{ Exception -> 0x0021 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0121 A[Catch:{ Exception -> 0x0021 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(java.lang.Object r25) {
        /*
            r24 = this;
            r1 = r24
            M7.a r0 = M7.a.f4149a
            int r2 = r1.f6383f
            r3 = 1
            r4 = 4
            r5 = 3
            r6 = 2
            X5.e r7 = r1.f6384g
            if (r2 == 0) goto L_0x0044
            if (r2 == r3) goto L_0x003e
            if (r2 == r6) goto L_0x0035
            if (r2 == r5) goto L_0x002c
            if (r2 != r4) goto L_0x0024
            java.lang.Object r0 = r1.f6382e
            androidx.lifecycle.F r0 = (androidx.lifecycle.F) r0
            com.bumptech.glide.c.p(r25)     // Catch:{ Exception -> 0x0021 }
            r2 = r25
            goto L_0x0122
        L_0x0021:
            r0 = move-exception
            goto L_0x014a
        L_0x0024:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x002c:
            java.lang.Object r2 = r1.f6382e
            X5.e r2 = (X5.e) r2
            com.bumptech.glide.c.p(r25)     // Catch:{ Exception -> 0x0021 }
            goto L_0x010e
        L_0x0035:
            java.lang.Object r2 = r1.f6382e
            X5.e r2 = (X5.e) r2
            com.bumptech.glide.c.p(r25)     // Catch:{ Exception -> 0x0021 }
            goto L_0x0101
        L_0x003e:
            com.bumptech.glide.c.p(r25)     // Catch:{ Exception -> 0x0021 }
            r2 = r25
            goto L_0x005b
        L_0x0044:
            com.bumptech.glide.c.p(r25)
            androidx.lifecycle.F r2 = r7.f6394c     // Catch:{ Exception -> 0x0021 }
            java.lang.Boolean r8 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0021 }
            r2.h(r8)     // Catch:{ Exception -> 0x0021 }
            id.masook.masookpersonal.data.remote.api.APIServices r2 = r7.f6392a     // Catch:{ Exception -> 0x0021 }
            java.lang.String r8 = r1.f6385h     // Catch:{ Exception -> 0x0021 }
            r1.f6383f = r3     // Catch:{ Exception -> 0x0021 }
            java.lang.Object r2 = r2.E(r8, r1)     // Catch:{ Exception -> 0x0021 }
            if (r2 != r0) goto L_0x005b
            return r0
        L_0x005b:
            R8.P r2 = (R8.P) r2     // Catch:{ Exception -> 0x0021 }
            q8.L r3 = r2.f5164a     // Catch:{ Exception -> 0x0021 }
            boolean r3 = r3.f22492p     // Catch:{ Exception -> 0x0021 }
            r8 = 0
            if (r3 == 0) goto L_0x0126
            androidx.lifecycle.F r3 = r7.f6394c     // Catch:{ Exception -> 0x0021 }
            java.lang.Boolean r9 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0021 }
            r3.h(r9)     // Catch:{ Exception -> 0x0021 }
            java.lang.Object r2 = r2.f5165b     // Catch:{ Exception -> 0x0021 }
            id.masook.masookpersonal.data.remote.responses.GetAllKuesionerResponse r2 = (id.masook.masookpersonal.data.remote.responses.GetAllKuesionerResponse) r2     // Catch:{ Exception -> 0x0021 }
            if (r2 == 0) goto L_0x015b
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ Exception -> 0x0021 }
            r3.<init>()     // Catch:{ Exception -> 0x0021 }
            java.util.List r2 = r2.getKuesioners()     // Catch:{ Exception -> 0x0021 }
            if (r2 == 0) goto L_0x00ee
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ Exception -> 0x0021 }
            int r10 = I7.o.L(r2)     // Catch:{ Exception -> 0x0021 }
            r9.<init>(r10)     // Catch:{ Exception -> 0x0021 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x0021 }
            r10 = 0
        L_0x008a:
            boolean r11 = r2.hasNext()     // Catch:{ Exception -> 0x0021 }
            if (r11 == 0) goto L_0x00ee
            java.lang.Object r11 = r2.next()     // Catch:{ Exception -> 0x0021 }
            int r12 = r10 + 1
            if (r10 < 0) goto L_0x00ea
            id.masook.masookpersonal.data.remote.models.KuesionersItem r11 = (id.masook.masookpersonal.data.remote.models.KuesionersItem) r11     // Catch:{ Exception -> 0x0021 }
            L5.g r10 = new L5.g     // Catch:{ Exception -> 0x0021 }
            long r13 = (long) r12     // Catch:{ Exception -> 0x0021 }
            java.lang.Long r15 = new java.lang.Long     // Catch:{ Exception -> 0x0021 }
            r15.<init>(r13)     // Catch:{ Exception -> 0x0021 }
            java.lang.String r16 = r11.getWktSelesai()     // Catch:{ Exception -> 0x0021 }
            java.lang.Integer r17 = r11.getPeriodeId()     // Catch:{ Exception -> 0x0021 }
            java.lang.String r18 = r11.getNama()     // Catch:{ Exception -> 0x0021 }
            java.lang.String r19 = r11.getDeskripsi()     // Catch:{ Exception -> 0x0021 }
            java.lang.String r20 = r11.getPersentase()     // Catch:{ Exception -> 0x0021 }
            java.lang.String r21 = r11.getUrl()     // Catch:{ Exception -> 0x0021 }
            java.lang.String r22 = r11.getModeKuesioner()     // Catch:{ Exception -> 0x0021 }
            java.lang.Integer r23 = r11.isRequired()     // Catch:{ Exception -> 0x0021 }
            java.lang.Integer r11 = r11.isSebelumPresensi()     // Catch:{ Exception -> 0x0021 }
            r13 = r10
            r14 = r15
            r15 = r16
            r16 = r17
            r17 = r18
            r18 = r19
            r19 = r20
            r20 = r21
            r21 = r22
            r22 = r23
            r23 = r11
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)     // Catch:{ Exception -> 0x0021 }
            boolean r10 = r3.add(r10)     // Catch:{ Exception -> 0x0021 }
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch:{ Exception -> 0x0021 }
            r9.add(r10)     // Catch:{ Exception -> 0x0021 }
            r10 = r12
            goto L_0x008a
        L_0x00ea:
            V3.b.K()     // Catch:{ Exception -> 0x0021 }
            throw r8     // Catch:{ Exception -> 0x0021 }
        L_0x00ee:
            J5.b r2 = r7.f6393b     // Catch:{ Exception -> 0x0021 }
            r1.f6382e = r7     // Catch:{ Exception -> 0x0021 }
            r1.f6383f = r6     // Catch:{ Exception -> 0x0021 }
            K5.n r2 = r2.f3167d     // Catch:{ Exception -> 0x0021 }
            K5.h r2 = (K5.h) r2     // Catch:{ Exception -> 0x0021 }
            r2.replace(r3)     // Catch:{ Exception -> 0x0021 }
            H7.r r2 = H7.r.f2055a     // Catch:{ Exception -> 0x0021 }
            if (r2 != r0) goto L_0x0100
            return r0
        L_0x0100:
            r2 = r7
        L_0x0101:
            r1.f6382e = r2     // Catch:{ Exception -> 0x0021 }
            r1.f6383f = r5     // Catch:{ Exception -> 0x0021 }
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r3 = f8.C0966w.g(r5, r1)     // Catch:{ Exception -> 0x0021 }
            if (r3 != r0) goto L_0x010e
            return r0
        L_0x010e:
            androidx.lifecycle.F r3 = r2.f6397f     // Catch:{ Exception -> 0x0021 }
            J5.b r2 = r2.f6393b     // Catch:{ Exception -> 0x0021 }
            r1.f6382e = r3     // Catch:{ Exception -> 0x0021 }
            r1.f6383f = r4     // Catch:{ Exception -> 0x0021 }
            K5.n r2 = r2.f3167d     // Catch:{ Exception -> 0x0021 }
            K5.h r2 = (K5.h) r2     // Catch:{ Exception -> 0x0021 }
            java.util.List r2 = r2.getAll()     // Catch:{ Exception -> 0x0021 }
            if (r2 != r0) goto L_0x0121
            return r0
        L_0x0121:
            r0 = r3
        L_0x0122:
            r0.h(r2)     // Catch:{ Exception -> 0x0021 }
            goto L_0x015b
        L_0x0126:
            androidx.lifecycle.F r0 = r7.f6394c     // Catch:{ Exception -> 0x0021 }
            java.lang.Boolean r3 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0021 }
            r0.h(r3)     // Catch:{ Exception -> 0x0021 }
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x0021 }
            q8.P r2 = r2.f5166c     // Catch:{ Exception -> 0x0021 }
            if (r2 == 0) goto L_0x0137
            java.lang.String r8 = r2.string()     // Catch:{ Exception -> 0x0021 }
        L_0x0137:
            java.lang.String r2 = java.lang.String.valueOf(r8)     // Catch:{ Exception -> 0x0021 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0021 }
            androidx.lifecycle.F r2 = r7.f6395d     // Catch:{ Exception -> 0x0021 }
            java.lang.String r3 = "message"
            java.lang.String r0 = r0.getString(r3)     // Catch:{ Exception -> 0x0021 }
            r2.h(r0)     // Catch:{ Exception -> 0x0021 }
            goto L_0x015b
        L_0x014a:
            androidx.lifecycle.F r2 = r7.f6394c
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r2.h(r3)
            androidx.lifecycle.F r2 = r7.f6395d
            java.lang.String r3 = "Jaringan internet Anda terputus, sehingga gagal menghubungi server"
            r2.h(r3)
            r0.printStackTrace()
        L_0x015b:
            X5.a r0 = new X5.a
            androidx.lifecycle.F r2 = r7.f6395d
            androidx.lifecycle.F r3 = r7.f6394c
            androidx.lifecycle.F r4 = r7.f6397f
            r0.<init>(r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X5.b.g(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((b) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
