package O6;

import V7.l;
import id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity;

public final /* synthetic */ class b implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4515a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Presensi2DActivity f4516b;

    public /* synthetic */ b(Presensi2DActivity presensi2DActivity, int i6) {
        this.f4515a = i6;
        this.f4516b = presensi2DActivity;
    }

    /* JADX WARNING: Removed duplicated region for block: B:183:0x05de  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0611  */
    /* JADX WARNING: Removed duplicated region for block: B:247:0x0719  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r35) {
        /*
            r34 = this;
            r1 = r34
            java.lang.String r3 = "show(...)"
            r4 = 6
            java.lang.String r5 = "latitude"
            java.lang.String r6 = "longitude"
            java.lang.String r7 = "toString(...)"
            java.lang.String r8 = "yyyy-MM-dd HH:mm:ss"
            r11 = 2
            java.lang.Class<id.masook.masookpersonal.ui.MainActivity> r13 = id.masook.masookpersonal.ui.MainActivity.class
            java.lang.String r14 = "internetAvailability"
            java.lang.String r12 = "it"
            r9 = 1
            H7.r r18 = H7.r.f2055a
            id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity r15 = r1.f4516b
            int r0 = r1.f4515a
            switch(r0) {
                case 0: goto L_0x0880;
                case 1: goto L_0x086d;
                case 2: goto L_0x0861;
                case 3: goto L_0x085a;
                case 4: goto L_0x0838;
                case 5: goto L_0x07c1;
                case 6: goto L_0x07a2;
                case 7: goto L_0x0776;
                case 8: goto L_0x074a;
                case 9: goto L_0x071e;
                case 10: goto L_0x056d;
                case 11: goto L_0x0559;
                case 12: goto L_0x0522;
                case 13: goto L_0x014d;
                default: goto L_0x001e;
            }
        L_0x001e:
            r0 = r35
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data r0 = (id.masook.masookpersonal.data.remote.responses.PostPresensiResponse.Data) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            java.lang.Integer r2 = r0.getPresensiId()
            r15.f17864O = r2
            java.util.List r2 = r0.getAttributes()
            if (r2 == 0) goto L_0x00f5
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0038
            goto L_0x00f5
        L_0x0038:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.util.List r3 = r0.getAttributes()
            java.util.Iterator r3 = r3.iterator()
        L_0x0045:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0096
            java.lang.Object r4 = r3.next()
            S4.t r4 = (S4.t) r4
            java.lang.String r4 = r4.toString()
            S4.q r4 = l1.C1393f.r(r4)
            S4.t r4 = (S4.t) r4
            U4.n r4 = r4.f5324a
            java.util.Set r4 = r4.entrySet()
            U4.l r4 = (U4.l) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x0067:
            r5 = r4
            U4.k r5 = (U4.k) r5
            boolean r5 = r5.hasNext()
            if (r5 == 0) goto L_0x0045
            r5 = r4
            U4.k r5 = (U4.k) r5
            U4.m r5 = r5.b()
            java.lang.Object r5 = r5.getValue()
            S4.q r5 = (S4.q) r5
            java.lang.String r5 = r5.a()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r5)
            java.lang.String r5 = "\n"
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r2.append(r5)
            goto L_0x0067
        L_0x0096:
            java.lang.String r2 = r2.toString()
            kotlin.jvm.internal.k.e(r2, r7)
            java.lang.Integer r3 = r0.getUserId()
            java.lang.String r20 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r0.getNama()
            java.lang.String r21 = java.lang.String.valueOf(r3)
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            java.util.Locale r4 = java.util.Locale.getDefault()
            r3.<init>(r8, r4)
            java.lang.String r0 = r0.getWaktuScan()
            M5.b r4 = r15.t()
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()
            if (r4 == 0) goto L_0x00cf
            id.masook.masookpersonal.data.remote.models.Konfigurasi r4 = r4.getKonfigurasi()
            if (r4 == 0) goto L_0x00cf
            java.lang.String r12 = r4.getTimezone()
            goto L_0x00d0
        L_0x00cf:
            r12 = 0
        L_0x00d0:
            java.util.Date r0 = W6.e.d(r0, r12)
            java.lang.String r23 = r3.format(r0)
            java.lang.String r0 = r15.f17870V
            java.lang.String r24 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r15.f17872X
            java.lang.String r25 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.k.c(r23)
            boolean r0 = r15.f17858I
            r19 = r0
            r22 = r2
            P6.o r0 = Q2.e.t(r19, r20, r21, r22, r23, r24, r25)
            W6.a.s(r15, r0)
            goto L_0x014c
        L_0x00f5:
            java.lang.Integer r2 = r0.getUserId()
            java.lang.String r20 = java.lang.String.valueOf(r2)
            java.lang.String r2 = r0.getNama()
            java.lang.String r21 = java.lang.String.valueOf(r2)
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.util.Locale r3 = java.util.Locale.getDefault()
            r2.<init>(r8, r3)
            java.lang.String r0 = r0.getWaktuScan()
            M5.b r3 = r15.t()
            id.masook.masookpersonal.data.remote.models.User r3 = r3.i()
            if (r3 == 0) goto L_0x0127
            id.masook.masookpersonal.data.remote.models.Konfigurasi r3 = r3.getKonfigurasi()
            if (r3 == 0) goto L_0x0127
            java.lang.String r12 = r3.getTimezone()
            goto L_0x0128
        L_0x0127:
            r12 = 0
        L_0x0128:
            java.util.Date r0 = W6.e.d(r0, r12)
            java.lang.String r23 = r2.format(r0)
            java.lang.String r0 = r15.f17870V
            java.lang.String r24 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r15.f17872X
            java.lang.String r25 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.k.c(r23)
            boolean r0 = r15.f17858I
            java.lang.String r22 = ""
            r19 = r0
            P6.o r0 = Q2.e.t(r19, r20, r21, r22, r23, r24, r25)
            W6.a.s(r15, r0)
        L_0x014c:
            return r18
        L_0x014d:
            r0 = r35
            id.masook.masookpersonal.data.remote.responses.DataAuthenticate2D r0 = (id.masook.masookpersonal.data.remote.responses.DataAuthenticate2D) r0
            java.io.File r12 = r15.f17862M
            if (r12 == 0) goto L_0x051b
            r12.delete()
            java.lang.String r12 = r0.getWtkServer()
            M5.b r13 = r15.t()
            id.masook.masookpersonal.data.remote.models.User r13 = r13.i()
            java.lang.String r2 = "Asia/Jakarta"
            if (r13 == 0) goto L_0x0174
            id.masook.masookpersonal.data.remote.models.Konfigurasi r13 = r13.getKonfigurasi()
            if (r13 == 0) goto L_0x0174
            java.lang.String r13 = r13.getTimezone()
            if (r13 != 0) goto L_0x0175
        L_0x0174:
            r13 = r2
        L_0x0175:
            id.masook.masookpersonal.data.remote.responses.FacetecData r0 = r0.getFacetec()
            if (r0 == 0) goto L_0x0479
            boolean r0 = r0.getSuccess()
            if (r0 != r9) goto L_0x0479
            org.joda.time.DateTime r0 = new org.joda.time.DateTime
            java.util.Date r13 = W6.e.d(r12, r13)
            r0.<init>((java.lang.Object) r13)
            android.content.Context r13 = r15.getApplicationContext()
            java.lang.String r14 = "getApplicationContext(...)"
            kotlin.jvm.internal.k.e(r13, r14)
            java.lang.String r0 = r0.g(r8)
            kotlin.jvm.internal.k.e(r0, r7)
            L5.f r10 = r15.f17868T
            b7.a r0 = V3.b.p(r13, r0, r10)
            java.lang.String r10 = r0.f8900a
            r15.f17870V = r10
            java.lang.String r10 = r0.f8901b
            r15.f17869U = r10
            java.lang.String r10 = r0.f8902c
            r15.f17872X = r10
            java.lang.String r10 = r0.f8903d
            r15.f17871W = r10
            boolean r0 = r0.f8904e
            java.lang.String r10 = "getString(...)"
            if (r0 == 0) goto L_0x0463
            W6.d r0 = r15.r()
            double r13 = r0.f6268a
            r16 = 0
            int r0 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r0 != 0) goto L_0x01c3
            goto L_0x01cd
        L_0x01c3:
            W6.d r0 = r15.r()
            double r13 = r0.f6269b
            int r0 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r0 != 0) goto L_0x0209
        L_0x01cd:
            r0 = 2131820916(0x7f110174, float:1.927456E38)
            java.lang.String r0 = r15.getString(r0)
            kotlin.jvm.internal.k.e(r0, r10)
            r2 = 2131820917(0x7f110175, float:1.9274562E38)
            java.lang.String r2 = r15.getString(r2)
            B5.c r3 = new B5.c
            r3.<init>(r15)
            android.app.AlertDialog$Builder r5 = r3.f415a
            if (r2 == 0) goto L_0x01ea
            r5.setTitle(r2)
        L_0x01ea:
            r5.setMessage(r0)
            int r0 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            r0 = 2131821309(0x7f1102fd, float:1.9275358E38)
            java.lang.String r0 = r15.getString(r0)
            kotlin.jvm.internal.k.e(r0, r10)
            O6.b r2 = new O6.b
            r2.<init>(r15, r4)
            r3.c(r0, r2)
            r3.d()
            r3.e()
            goto L_0x051a
        L_0x0209:
            org.joda.time.DateTime r0 = new org.joda.time.DateTime
            java.util.Date r2 = W6.e.d(r12, r2)
            r0.<init>((java.lang.Object) r2)
            java.lang.String r0 = r0.g(r8)
            kotlin.jvm.internal.k.e(r0, r7)
            r15.Q = r0     // Catch:{ Exception -> 0x0258 }
            java.util.HashMap r2 = new java.util.HashMap     // Catch:{ Exception -> 0x0258 }
            r2.<init>()     // Catch:{ Exception -> 0x0258 }
            java.lang.String r4 = "waktu_scan"
            java.lang.String r7 = r15.Q     // Catch:{ Exception -> 0x0258 }
            if (r7 != 0) goto L_0x0227
            goto L_0x0228
        L_0x0227:
            r0 = r7
        L_0x0228:
            r2.put(r4, r0)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = "tipe"
            java.lang.String r4 = r15.f17871W     // Catch:{ Exception -> 0x0258 }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x0258 }
            r2.put(r0, r4)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = "label"
            java.lang.String r4 = r15.f17869U     // Catch:{ Exception -> 0x0258 }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x0258 }
            r2.put(r0, r4)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = r15.f17873Y     // Catch:{ Exception -> 0x0258 }
            if (r0 == 0) goto L_0x025b
            int r0 = r0.length()     // Catch:{ Exception -> 0x0258 }
            if (r0 != 0) goto L_0x024c
            goto L_0x025b
        L_0x024c:
            java.lang.String r0 = "kode"
            java.lang.String r4 = r15.f17873Y     // Catch:{ Exception -> 0x0258 }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x0258 }
            r2.put(r0, r4)     // Catch:{ Exception -> 0x0258 }
            goto L_0x025b
        L_0x0258:
            r0 = move-exception
            goto L_0x045e
        L_0x025b:
            W6.d r0 = r15.r()     // Catch:{ Exception -> 0x0258 }
            double r12 = r0.f6268a     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = java.lang.String.valueOf(r12)     // Catch:{ Exception -> 0x0258 }
            r2.put(r5, r0)     // Catch:{ Exception -> 0x0258 }
            W6.d r0 = r15.r()     // Catch:{ Exception -> 0x0258 }
            double r4 = r0.f6269b     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x0258 }
            r2.put(r6, r0)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = "user_id"
            M5.b r4 = r15.t()     // Catch:{ Exception -> 0x0258 }
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()     // Catch:{ Exception -> 0x0258 }
            if (r4 == 0) goto L_0x0286
            java.lang.Integer r4 = r4.getUserId()     // Catch:{ Exception -> 0x0258 }
            goto L_0x0287
        L_0x0286:
            r4 = 0
        L_0x0287:
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x0258 }
            r2.put(r0, r4)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = "jadwal_detail_id"
            L5.f r4 = r15.f17868T     // Catch:{ Exception -> 0x0258 }
            if (r4 == 0) goto L_0x0297
            java.lang.Long r4 = r4.f3743b     // Catch:{ Exception -> 0x0258 }
            goto L_0x0298
        L_0x0297:
            r4 = 0
        L_0x0298:
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x0258 }
            r2.put(r0, r4)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = "lokasi_presensi_id"
            W6.d r4 = r15.r()     // Catch:{ Exception -> 0x0258 }
            double r4 = r4.f6268a     // Catch:{ Exception -> 0x0258 }
            java.lang.String r6 = ""
            int r7 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r7 != 0) goto L_0x02ae
            goto L_0x02c7
        L_0x02ae:
            W6.d r4 = r15.r()     // Catch:{ Exception -> 0x0258 }
            double r4 = r4.f6269b     // Catch:{ Exception -> 0x0258 }
            int r7 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r7 != 0) goto L_0x02b9
            goto L_0x02c7
        L_0x02b9:
            android.content.Intent r4 = r15.getIntent()     // Catch:{ Exception -> 0x0258 }
            java.lang.String r5 = "lokasiPresensiId"
            java.lang.String r4 = r4.getStringExtra(r5)     // Catch:{ Exception -> 0x0258 }
            if (r4 != 0) goto L_0x02c6
            goto L_0x02c7
        L_0x02c6:
            r6 = r4
        L_0x02c7:
            r2.put(r0, r6)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = "nama_perangkat"
            java.lang.String r4 = android.os.Build.MANUFACTURER     // Catch:{ Exception -> 0x0258 }
            java.lang.String r5 = android.os.Build.MODEL     // Catch:{ Exception -> 0x0258 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0258 }
            r6.<init>()     // Catch:{ Exception -> 0x0258 }
            r6.append(r4)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r4 = "-"
            r6.append(r4)     // Catch:{ Exception -> 0x0258 }
            r6.append(r5)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r4 = r6.toString()     // Catch:{ Exception -> 0x0258 }
            r2.put(r0, r4)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = "percobaan_ke"
            M5.b r4 = r15.t()     // Catch:{ Exception -> 0x0258 }
            int r4 = r4.p()     // Catch:{ Exception -> 0x0258 }
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x0258 }
            r2.put(r0, r4)     // Catch:{ Exception -> 0x0258 }
            M5.b r0 = r15.t()     // Catch:{ Exception -> 0x0258 }
            id.masook.masookpersonal.data.remote.models.User r0 = r0.i()     // Catch:{ Exception -> 0x0258 }
            if (r0 == 0) goto L_0x0441
            id.masook.masookpersonal.data.remote.models.Konfigurasi r0 = r0.getKonfigurasi()     // Catch:{ Exception -> 0x0258 }
            if (r0 == 0) goto L_0x0441
            boolean r0 = r0.isRadius()     // Catch:{ Exception -> 0x0258 }
            if (r0 != r9) goto L_0x0441
            java.lang.String r0 = r15.f17873Y     // Catch:{ Exception -> 0x0258 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x0258 }
            java.lang.String r4 = "wfo"
            boolean r0 = r0.equals(r4)     // Catch:{ Exception -> 0x0258 }
            if (r0 == 0) goto L_0x0441
            java.lang.String r0 = r15.f17866R     // Catch:{ Exception -> 0x0258 }
            r4 = 2131821243(0x7f1102bb, float:1.9275224E38)
            if (r0 == 0) goto L_0x0413
            boolean r0 = d8.l.N(r0)     // Catch:{ Exception -> 0x0258 }
            r0 = r0 ^ r9
            if (r0 != r9) goto L_0x0413
            java.lang.String r0 = r15.f17866R     // Catch:{ Exception -> 0x0258 }
            Q8.a r5 = org.joda.time.format.a.a(r8)     // Catch:{ Exception -> 0x0258 }
            org.joda.time.LocalDateTime r0 = r5.a(r0)     // Catch:{ Exception -> 0x0258 }
            org.joda.time.LocalDateTime r5 = new org.joda.time.LocalDateTime     // Catch:{ Exception -> 0x0258 }
            r5.<init>()     // Catch:{ Exception -> 0x0258 }
            org.joda.time.Minutes r0 = org.joda.time.Minutes.e(r0, r5)     // Catch:{ Exception -> 0x0258 }
            int r0 = r0.c()     // Catch:{ Exception -> 0x0258 }
            if (r0 > r11) goto L_0x03e5
            L5.h r0 = r15.f17867S     // Catch:{ Exception -> 0x0258 }
            if (r0 == 0) goto L_0x034a
            java.lang.String r4 = r0.f3780f     // Catch:{ Exception -> 0x0258 }
            goto L_0x034b
        L_0x034a:
            r4 = 0
        L_0x034b:
            if (r4 == 0) goto L_0x035d
            if (r0 == 0) goto L_0x0352
            java.lang.String r0 = r0.f3780f     // Catch:{ Exception -> 0x0258 }
            goto L_0x0353
        L_0x0352:
            r0 = 0
        L_0x0353:
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0258 }
            double r4 = java.lang.Double.parseDouble(r0)     // Catch:{ Exception -> 0x0258 }
        L_0x035a:
            r31 = r4
            goto L_0x0360
        L_0x035d:
            r4 = 4632233691727265792(0x4049000000000000, double:50.0)
            goto L_0x035a
        L_0x0360:
            L5.h r0 = r15.f17867S     // Catch:{ Exception -> 0x0258 }
            if (r0 == 0) goto L_0x0367
            java.lang.String r0 = r0.f3781g     // Catch:{ Exception -> 0x0258 }
            goto L_0x0368
        L_0x0367:
            r0 = 0
        L_0x0368:
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0258 }
            double r23 = java.lang.Double.parseDouble(r0)     // Catch:{ Exception -> 0x0258 }
            L5.h r0 = r15.f17867S     // Catch:{ Exception -> 0x0258 }
            if (r0 == 0) goto L_0x0376
            java.lang.String r0 = r0.f3782h     // Catch:{ Exception -> 0x0258 }
            goto L_0x0377
        L_0x0376:
            r0 = 0
        L_0x0377:
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x0258 }
            double r25 = java.lang.Double.parseDouble(r0)     // Catch:{ Exception -> 0x0258 }
            W6.d r0 = r15.r()     // Catch:{ Exception -> 0x0258 }
            double r4 = r0.f6268a     // Catch:{ Exception -> 0x0258 }
            W6.d r0 = r15.r()     // Catch:{ Exception -> 0x0258 }
            double r6 = r0.f6269b     // Catch:{ Exception -> 0x0258 }
            M5.b r33 = r15.t()     // Catch:{ Exception -> 0x0258 }
            r27 = r4
            r29 = r6
            boolean r0 = a.C0252a.B(r23, r25, r27, r29, r31, r33)     // Catch:{ Exception -> 0x0258 }
            if (r0 == 0) goto L_0x03b5
            P6.l r0 = r15.s()     // Catch:{ Exception -> 0x0258 }
            M5.b r3 = r15.t()     // Catch:{ Exception -> 0x0258 }
            id.masook.masookpersonal.data.remote.models.Organisasi r3 = r3.h()     // Catch:{ Exception -> 0x0258 }
            if (r3 == 0) goto L_0x03ab
            java.lang.String r12 = r3.getOrganisasiKode()     // Catch:{ Exception -> 0x0258 }
            goto L_0x03ac
        L_0x03ab:
            r12 = 0
        L_0x03ac:
            java.lang.String r3 = java.lang.String.valueOf(r12)     // Catch:{ Exception -> 0x0258 }
            r0.h(r3, r2)     // Catch:{ Exception -> 0x0258 }
            goto L_0x051a
        L_0x03b5:
            r0 = 2131821281(0x7f1102e1, float:1.92753E38)
            java.lang.String r0 = r15.getString(r0)     // Catch:{ Exception -> 0x0258 }
            kotlin.jvm.internal.k.e(r0, r10)     // Catch:{ Exception -> 0x0258 }
            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder     // Catch:{ Exception -> 0x0258 }
            r2.<init>(r15)     // Catch:{ Exception -> 0x0258 }
            r2.setMessage(r0)     // Catch:{ Exception -> 0x0258 }
            O6.b r0 = new O6.b     // Catch:{ Exception -> 0x0258 }
            r4 = 7
            r0.<init>(r15, r4)     // Catch:{ Exception -> 0x0258 }
            B5.a r4 = new B5.a     // Catch:{ Exception -> 0x0258 }
            r5 = 0
            r4.<init>(r0, r5)     // Catch:{ Exception -> 0x0258 }
            r0 = 17039370(0x104000a, float:2.42446E-38)
            r2.setPositiveButton(r0, r4)     // Catch:{ Exception -> 0x0258 }
            r2.setCancelable(r5)     // Catch:{ Exception -> 0x0258 }
            android.app.AlertDialog r0 = r2.show()     // Catch:{ Exception -> 0x0258 }
            kotlin.jvm.internal.k.e(r0, r3)     // Catch:{ Exception -> 0x0258 }
            goto L_0x051a
        L_0x03e5:
            java.lang.String r0 = r15.getString(r4)     // Catch:{ Exception -> 0x0258 }
            kotlin.jvm.internal.k.e(r0, r10)     // Catch:{ Exception -> 0x0258 }
            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder     // Catch:{ Exception -> 0x0258 }
            r2.<init>(r15)     // Catch:{ Exception -> 0x0258 }
            r2.setMessage(r0)     // Catch:{ Exception -> 0x0258 }
            O6.b r0 = new O6.b     // Catch:{ Exception -> 0x0258 }
            r4 = 8
            r0.<init>(r15, r4)     // Catch:{ Exception -> 0x0258 }
            B5.a r4 = new B5.a     // Catch:{ Exception -> 0x0258 }
            r5 = 0
            r4.<init>(r0, r5)     // Catch:{ Exception -> 0x0258 }
            r0 = 17039370(0x104000a, float:2.42446E-38)
            r2.setPositiveButton(r0, r4)     // Catch:{ Exception -> 0x0258 }
            r2.setCancelable(r5)     // Catch:{ Exception -> 0x0258 }
            android.app.AlertDialog r0 = r2.show()     // Catch:{ Exception -> 0x0258 }
            kotlin.jvm.internal.k.e(r0, r3)     // Catch:{ Exception -> 0x0258 }
            goto L_0x051a
        L_0x0413:
            java.lang.String r0 = r15.getString(r4)     // Catch:{ Exception -> 0x0258 }
            kotlin.jvm.internal.k.e(r0, r10)     // Catch:{ Exception -> 0x0258 }
            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder     // Catch:{ Exception -> 0x0258 }
            r2.<init>(r15)     // Catch:{ Exception -> 0x0258 }
            r2.setMessage(r0)     // Catch:{ Exception -> 0x0258 }
            O6.b r0 = new O6.b     // Catch:{ Exception -> 0x0258 }
            r4 = 9
            r0.<init>(r15, r4)     // Catch:{ Exception -> 0x0258 }
            B5.a r4 = new B5.a     // Catch:{ Exception -> 0x0258 }
            r5 = 0
            r4.<init>(r0, r5)     // Catch:{ Exception -> 0x0258 }
            r0 = 17039370(0x104000a, float:2.42446E-38)
            r2.setPositiveButton(r0, r4)     // Catch:{ Exception -> 0x0258 }
            r2.setCancelable(r5)     // Catch:{ Exception -> 0x0258 }
            android.app.AlertDialog r0 = r2.show()     // Catch:{ Exception -> 0x0258 }
            kotlin.jvm.internal.k.e(r0, r3)     // Catch:{ Exception -> 0x0258 }
            goto L_0x051a
        L_0x0441:
            P6.l r0 = r15.s()     // Catch:{ Exception -> 0x0258 }
            M5.b r3 = r15.t()     // Catch:{ Exception -> 0x0258 }
            id.masook.masookpersonal.data.remote.models.Organisasi r3 = r3.h()     // Catch:{ Exception -> 0x0258 }
            if (r3 == 0) goto L_0x0454
            java.lang.String r12 = r3.getOrganisasiKode()     // Catch:{ Exception -> 0x0258 }
            goto L_0x0455
        L_0x0454:
            r12 = 0
        L_0x0455:
            java.lang.String r3 = java.lang.String.valueOf(r12)     // Catch:{ Exception -> 0x0258 }
            r0.h(r3, r2)     // Catch:{ Exception -> 0x0258 }
            goto L_0x051a
        L_0x045e:
            r0.printStackTrace()
            goto L_0x051a
        L_0x0463:
            android.content.Context r0 = r15.getApplicationContext()
            kotlin.jvm.internal.k.e(r0, r14)
            r2 = 2131820843(0x7f11012b, float:1.9274412E38)
            java.lang.String r2 = r15.getString(r2)
            kotlin.jvm.internal.k.e(r2, r10)
            W6.a.g(r0, r2)
            goto L_0x051a
        L_0x0479:
            M5.b r0 = r15.t()
            int r0 = r0.p()
            java.lang.String r2 = "tipePresensiTerpilih"
            r3 = 3
            if (r0 != r3) goto L_0x04e3
            M5.b r0 = r15.t()
            r0.o()
            H7.g r0 = new H7.g
            java.lang.String r3 = "dariGagal3xScan"
            java.lang.String r4 = "ScanAbsenUserActivity"
            r0.<init>(r3, r4)
            W6.d r3 = r15.r()
            double r3 = r3.f6268a
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            H7.g r4 = new H7.g
            r4.<init>(r5, r3)
            W6.d r3 = r15.r()
            double r7 = r3.f6269b
            java.lang.Double r3 = java.lang.Double.valueOf(r7)
            H7.g r5 = new H7.g
            r5.<init>(r6, r3)
            boolean r3 = r15.f17858I
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            H7.g r6 = new H7.g
            r6.<init>(r14, r3)
            java.lang.String r3 = r15.f17873Y
            H7.g r7 = new H7.g
            r7.<init>(r2, r3)
            r2 = 5
            H7.g[] r2 = new H7.g[r2]
            r3 = 0
            r2[r3] = r0
            r2[r9] = r4
            r2[r11] = r5
            r3 = 3
            r2[r3] = r6
            r3 = 4
            r2[r3] = r7
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity> r0 = id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity.class
            android.content.Intent r0 = V3.b.f(r15, r0, r2)
            r15.startActivity(r0)
            r15.finish()
            goto L_0x051a
        L_0x04e3:
            W6.d r0 = r15.r()
            double r3 = r0.f6268a
            W6.d r0 = r15.r()
            double r7 = r0.f6269b
            boolean r0 = r15.f17858I
            java.lang.String r9 = r15.f17873Y
            java.lang.String r9 = java.lang.String.valueOf(r9)
            P6.b r10 = new P6.b
            r10.<init>()
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.lang.String r12 = "errorMessage"
            java.lang.String r13 = "Gagal Autentikasi"
            r11.putString(r12, r13)
            r11.putDouble(r5, r3)
            r11.putDouble(r6, r7)
            r11.putBoolean(r14, r0)
            r11.putString(r2, r9)
            r10.V(r11)
            W6.a.s(r15, r10)
        L_0x051a:
            return r18
        L_0x051b:
            java.lang.String r0 = "dest"
            kotlin.jvm.internal.k.m(r0)
            r2 = 0
            throw r2
        L_0x0522:
            r0 = r35
            java.lang.String r0 = (java.lang.String) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            M5.b r2 = r15.t()
            r2.k()
            kotlin.jvm.internal.k.c(r0)
            android.app.AlertDialog$Builder r2 = new android.app.AlertDialog$Builder
            r2.<init>(r15)
            java.lang.String r4 = "Error"
            r2.setTitle(r4)
            r2.setMessage(r0)
            O6.b r0 = new O6.b
            r4 = 5
            r0.<init>(r15, r4)
            B5.a r4 = new B5.a
            r5 = 0
            r4.<init>(r0, r5)
            r0 = 17039370(0x104000a, float:2.42446E-38)
            r2.setPositiveButton(r0, r4)
            android.app.AlertDialog r0 = r2.show()
            kotlin.jvm.internal.k.e(r0, r3)
            return r18
        L_0x0559:
            r0 = r35
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x056c
            H5.b r0 = r15.f17863N
            if (r0 == 0) goto L_0x056c
            r0.dismiss()
        L_0x056c:
            return r18
        L_0x056d:
            r0 = r35
            y7.a r0 = (y7.C1889a) r0
            java.lang.String r2 = "dest"
            if (r0 == 0) goto L_0x057a
            int r3 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            android.graphics.Bitmap r0 = r0.f24542a
            goto L_0x057b
        L_0x057a:
            r0 = 0
        L_0x057b:
            r15.f17860K = r0
            q0.h r0 = new q0.h     // Catch:{ Exception -> 0x05ad }
            java.io.File r3 = r15.f17862M     // Catch:{ Exception -> 0x05ad }
            if (r3 == 0) goto L_0x05d2
            java.lang.String r3 = r3.getAbsolutePath()     // Catch:{ Exception -> 0x05ad }
            r0.<init>((java.lang.String) r3)     // Catch:{ Exception -> 0x05ad }
            int r0 = r0.d()     // Catch:{ Exception -> 0x05ad }
            r3 = 3
            if (r0 == r3) goto L_0x059f
            if (r0 == r4) goto L_0x059c
            r3 = 8
            if (r0 == r3) goto L_0x0599
            r3 = 0
            goto L_0x05a1
        L_0x0599:
            r3 = 270(0x10e, float:3.78E-43)
            goto L_0x05a1
        L_0x059c:
            r3 = 90
            goto L_0x05a1
        L_0x059f:
            r3 = 180(0xb4, float:2.52E-43)
        L_0x05a1:
            android.graphics.Matrix r4 = new android.graphics.Matrix     // Catch:{ Exception -> 0x05ad }
            r4.<init>()     // Catch:{ Exception -> 0x05ad }
            if (r0 == 0) goto L_0x05af
            float r0 = (float) r3     // Catch:{ Exception -> 0x05ad }
            r4.preRotate(r0)     // Catch:{ Exception -> 0x05ad }
            goto L_0x05af
        L_0x05ad:
            r0 = move-exception
            goto L_0x05d7
        L_0x05af:
            android.graphics.Bitmap r0 = r15.f17860K     // Catch:{ Exception -> 0x05ad }
            if (r0 == 0) goto L_0x05ce
            int r26 = r0.getWidth()     // Catch:{ Exception -> 0x05ad }
            android.graphics.Bitmap r3 = r15.f17860K     // Catch:{ Exception -> 0x05ad }
            if (r3 == 0) goto L_0x05ce
            int r27 = r3.getHeight()     // Catch:{ Exception -> 0x05ad }
            r29 = 1
            r24 = 0
            r25 = 0
            r23 = r0
            r28 = r4
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ Exception -> 0x05ad }
            goto L_0x05cf
        L_0x05ce:
            r0 = 0
        L_0x05cf:
            r15.f17860K = r0     // Catch:{ Exception -> 0x05ad }
            goto L_0x05da
        L_0x05d2:
            kotlin.jvm.internal.k.m(r2)     // Catch:{ Exception -> 0x05ad }
            r3 = 0
            throw r3     // Catch:{ Exception -> 0x05ad }
        L_0x05d7:
            r0.printStackTrace()
        L_0x05da:
            android.graphics.Bitmap r0 = r15.f17860K
            if (r0 == 0) goto L_0x060b
            int r3 = r0.getWidth()
            float r3 = (float) r3
            r4 = 1147207680(0x44610000, float:900.0)
            float r3 = r4 / r3
            int r5 = r0.getHeight()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 <= 0) goto L_0x05f2
            r3 = r4
        L_0x05f2:
            int r4 = r0.getWidth()
            float r4 = (float) r4
            float r4 = r4 * r3
            int r4 = android.support.v4.media.session.i.A(r4)
            int r5 = r0.getHeight()
            float r5 = (float) r5
            float r3 = r3 * r5
            int r3 = android.support.v4.media.session.i.A(r3)
            android.graphics.Bitmap.createScaledBitmap(r0, r4, r3, r9)
        L_0x060b:
            g6.B r0 = r15.f17852C
            java.lang.String r3 = "binding"
            if (r0 == 0) goto L_0x0719
            android.widget.ImageView r0 = r0.f16358y
            android.graphics.Bitmap r4 = r15.f17860K
            r0.setImageBitmap(r4)
            g6.B r0 = r15.f17852C
            if (r0 == 0) goto L_0x0714
            android.widget.ImageView r0 = r0.f16358y
            r4 = 0
            r0.setVisibility(r4)
            g6.B r0 = r15.f17852C
            if (r0 == 0) goto L_0x070f
            io.fotoapparat.view.CameraView r0 = r0.f16355u
            r4 = 4
            r0.setVisibility(r4)
            g6.B r0 = r15.f17852C
            if (r0 == 0) goto L_0x070a
            android.widget.ImageView r0 = r0.f16357w
            r0.setVisibility(r4)
            g6.B r0 = r15.f17852C
            if (r0 == 0) goto L_0x0705
            android.widget.ImageView r0 = r0.f16356v
            r5 = 0
            r0.setVisibility(r5)
            g6.B r0 = r15.f17852C
            if (r0 == 0) goto L_0x0700
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f16354t
            r0.setVisibility(r4)
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x065d }
            java.io.File r3 = r15.f17862M     // Catch:{ Exception -> 0x065d }
            if (r3 == 0) goto L_0x0666
            r0.<init>(r3)     // Catch:{ Exception -> 0x065d }
            android.graphics.Bitmap r3 = r15.f17860K     // Catch:{ Exception -> 0x065d }
            if (r3 == 0) goto L_0x065f
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ Exception -> 0x065d }
            r5 = 100
            r3.compress(r4, r5, r0)     // Catch:{ Exception -> 0x065d }
            goto L_0x065f
        L_0x065d:
            r0 = move-exception
            goto L_0x066b
        L_0x065f:
            r0.flush()     // Catch:{ Exception -> 0x065d }
            r0.close()     // Catch:{ Exception -> 0x065d }
            goto L_0x0679
        L_0x0666:
            kotlin.jvm.internal.k.m(r2)     // Catch:{ Exception -> 0x065d }
            r3 = 0
            throw r3     // Catch:{ Exception -> 0x065d }
        L_0x066b:
            y1.e r3 = U8.a.f5785a
            r0.toString()
            r4 = 0
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r3.getClass()
            y1.C1868e.g(r0)
        L_0x0679:
            e7.e r0 = r15.f17861L
            if (r0 == 0) goto L_0x06f9
            j7.c r3 = new j7.c
            D7.c r4 = com.google.android.gms.internal.measurement.C0540e2.v()
            r3.<init>(r4)
            r0.e(r3)
            H5.b r0 = r15.f17863N
            if (r0 == 0) goto L_0x0690
            r0.show()
        L_0x0690:
            W6.d r0 = r15.r()
            r0.b(r15)
            java.io.File r0 = new java.io.File
            java.io.File r3 = r15.f17862M
            if (r3 == 0) goto L_0x06f4
            java.lang.String r3 = r3.getPath()
            java.lang.String r4 = "getPath(...)"
            kotlin.jvm.internal.k.e(r3, r4)
            java.io.File r5 = r15.f17862M
            if (r5 == 0) goto L_0x06ef
            java.lang.String r5 = r5.getPath()
            W6.a.m(r15, r3, r5)
            java.io.File r3 = r15.f17862M
            if (r3 == 0) goto L_0x06ea
            java.lang.String r2 = r3.getPath()
            kotlin.jvm.internal.k.e(r2, r4)
            r0.<init>(r2)
            H7.j r2 = r15.f17854E
            java.lang.Object r2 = r2.getValue()
            O6.e r2 = (O6.e) r2
            W6.f r3 = r15.f17859J
            if (r3 == 0) goto L_0x06e3
            java.lang.String r3 = "file"
            q8.z r0 = W6.f.b(r0, r3)
            r2.getClass()
            x0.a r3 = androidx.lifecycle.Q.g(r2)
            O6.d r4 = new O6.d
            r5 = 0
            r4.<init>(r2, r0, r5)
            r2 = 3
            f8.C0966w.q(r3, r5, r5, r4, r2)
            return r18
        L_0x06e3:
            r5 = 0
            java.lang.String r0 = "multipartRequestUtils"
            kotlin.jvm.internal.k.m(r0)
            throw r5
        L_0x06ea:
            r5 = 0
            kotlin.jvm.internal.k.m(r2)
            throw r5
        L_0x06ef:
            r5 = 0
            kotlin.jvm.internal.k.m(r2)
            throw r5
        L_0x06f4:
            r5 = 0
            kotlin.jvm.internal.k.m(r2)
            throw r5
        L_0x06f9:
            r5 = 0
            java.lang.String r0 = "fotoapparat"
            kotlin.jvm.internal.k.m(r0)
            throw r5
        L_0x0700:
            r5 = 0
            kotlin.jvm.internal.k.m(r3)
            throw r5
        L_0x0705:
            r5 = 0
            kotlin.jvm.internal.k.m(r3)
            throw r5
        L_0x070a:
            r5 = 0
            kotlin.jvm.internal.k.m(r3)
            throw r5
        L_0x070f:
            r5 = 0
            kotlin.jvm.internal.k.m(r3)
            throw r5
        L_0x0714:
            r5 = 0
            kotlin.jvm.internal.k.m(r3)
            throw r5
        L_0x0719:
            r5 = 0
            kotlin.jvm.internal.k.m(r3)
            throw r5
        L_0x071e:
            r0 = r35
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            kotlin.jvm.internal.k.f(r0, r12)
            boolean r0 = r15.f17858I
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r2 = new H7.g
            r2.<init>(r14, r0)
            H7.g[] r0 = new H7.g[r9]
            r3 = 0
            r0[r3] = r2
            android.content.Intent r0 = V3.b.f(r15, r13, r0)
            r2 = 32768(0x8000, float:4.5918E-41)
            r0.addFlags(r2)
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r0.addFlags(r2)
            r15.startActivity(r0)
            return r18
        L_0x074a:
            r0 = r35
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            kotlin.jvm.internal.k.f(r0, r12)
            boolean r0 = r15.f17858I
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r2 = new H7.g
            r2.<init>(r14, r0)
            H7.g[] r0 = new H7.g[r9]
            r3 = 0
            r0[r3] = r2
            android.content.Intent r0 = V3.b.f(r15, r13, r0)
            r2 = 32768(0x8000, float:4.5918E-41)
            r0.addFlags(r2)
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r0.addFlags(r2)
            r15.startActivity(r0)
            return r18
        L_0x0776:
            r0 = r35
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            kotlin.jvm.internal.k.f(r0, r12)
            boolean r0 = r15.f17858I
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r2 = new H7.g
            r2.<init>(r14, r0)
            H7.g[] r0 = new H7.g[r9]
            r3 = 0
            r0[r3] = r2
            android.content.Intent r0 = V3.b.f(r15, r13, r0)
            r2 = 32768(0x8000, float:4.5918E-41)
            r0.addFlags(r2)
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r0.addFlags(r2)
            r15.startActivity(r0)
            return r18
        L_0x07a2:
            r0 = r35
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            kotlin.jvm.internal.k.f(r0, r12)
            r2 = 0
            H7.g[] r0 = new H7.g[r2]
            android.content.Intent r0 = V3.b.f(r15, r13, r0)
            r2 = 32768(0x8000, float:4.5918E-41)
            r0.addFlags(r2)
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r0.addFlags(r2)
            r15.startActivity(r0)
            return r18
        L_0x07c1:
            r0 = r35
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            kotlin.jvm.internal.k.f(r0, r12)
            M5.b r0 = r15.t()
            int r0 = r0.p()
            r2 = 3
            if (r0 != r2) goto L_0x0834
            M5.b r0 = r15.t()
            r0.o()
            H7.g r0 = new H7.g
            java.lang.String r2 = "dariGagal3xScan"
            java.lang.String r3 = "ScanAbsenUserActivity"
            r0.<init>(r2, r3)
            W6.d r2 = r15.r()
            double r2 = r2.f6268a
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            H7.g r3 = new H7.g
            r3.<init>(r5, r2)
            W6.d r2 = r15.r()
            double r4 = r2.f6269b
            java.lang.Double r2 = java.lang.Double.valueOf(r4)
            H7.g r4 = new H7.g
            r4.<init>(r6, r2)
            boolean r2 = r15.f17858I
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            H7.g r5 = new H7.g
            r5.<init>(r14, r2)
            java.lang.String r2 = r15.f17873Y
            H7.g r6 = new H7.g
            java.lang.String r7 = "tipePresensiTerpilih"
            r6.<init>(r7, r2)
            r2 = 5
            H7.g[] r2 = new H7.g[r2]
            r7 = 0
            r2[r7] = r0
            r2[r9] = r3
            r2[r11] = r4
            r3 = 3
            r2[r3] = r5
            r3 = 4
            r2[r3] = r6
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity> r0 = id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity.class
            android.content.Intent r0 = V3.b.f(r15, r0, r2)
            r15.startActivity(r0)
            r15.finish()
            goto L_0x0837
        L_0x0834:
            r15.v()
        L_0x0837:
            return r18
        L_0x0838:
            r0 = r35
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            kotlin.jvm.internal.k.f(r0, r12)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r2 = "android.settings.LOCATION_SOURCE_SETTINGS"
            r0.<init>(r2)
            r2 = 32768(0x8000, float:4.5918E-41)
            r0.addFlags(r2)
            r2 = 268435456(0x10000000, float:2.5243549E-29)
            r0.addFlags(r2)
            r15.startActivity(r0)
            r15.finish()
            return r18
        L_0x085a:
            r0 = r35
            java.util.List r0 = (java.util.List) r0
            r15.f17874Z = r0
            return r18
        L_0x0861:
            r0 = r35
            L5.f r0 = (L5.f) r0
            if (r0 == 0) goto L_0x086a
            r15.f17868T = r0
            goto L_0x086c
        L_0x086a:
            int r0 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
        L_0x086c:
            return r18
        L_0x086d:
            r0 = r35
            L5.f r0 = (L5.f) r0
            if (r0 == 0) goto L_0x0876
            r15.f17868T = r0
            goto L_0x087f
        L_0x0876:
            int r0 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            P6.l r0 = r15.s()
            r0.f()
        L_0x087f:
            return r18
        L_0x0880:
            r0 = r35
            java.lang.String r0 = (java.lang.String) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.f17850p0
            kotlin.jvm.internal.k.c(r0)
            int r2 = r0.length()
            if (r2 <= 0) goto L_0x0895
            W6.a.g(r15, r0)
            r15.finish()
        L_0x0895:
            return r18
        */
        throw new UnsupportedOperationException("Method not decompiled: O6.b.invoke(java.lang.Object):java.lang.Object");
    }
}
