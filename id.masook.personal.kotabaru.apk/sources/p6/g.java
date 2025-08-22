package P6;

import V7.l;
import id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity;

public final /* synthetic */ class g implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4606a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScanAbsenUserActivity f4607b;

    public /* synthetic */ g(ScanAbsenUserActivity scanAbsenUserActivity, int i6) {
        this.f4606a = i6;
        this.f4607b = scanAbsenUserActivity;
    }

    /* JADX WARNING: type inference failed for: r0v29, types: [java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r21) {
        /*
            r20 = this;
            r1 = r20
            r0 = 0
            r2 = 1
            java.lang.String r3 = "internetAvailability"
            java.lang.Class<id.masook.masookpersonal.ui.MainActivity> r4 = id.masook.masookpersonal.ui.MainActivity.class
            r5 = 0
            r6 = 268435456(0x10000000, float:2.5243549E-29)
            r7 = 32768(0x8000, float:4.5918E-41)
            java.lang.String r8 = "it"
            id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity r9 = r1.f4607b
            H7.r r10 = H7.r.f2055a
            int r11 = r1.f4606a
            switch(r11) {
                case 0: goto L_0x0254;
                case 1: goto L_0x022e;
                case 2: goto L_0x0208;
                case 3: goto L_0x01f5;
                case 4: goto L_0x01e9;
                case 5: goto L_0x017f;
                case 6: goto L_0x0054;
                case 7: goto L_0x004d;
                case 8: goto L_0x0030;
                default: goto L_0x0019;
            }
        L_0x0019:
            r0 = r21
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            kotlin.jvm.internal.k.f(r0, r8)
            H7.g[] r0 = new H7.g[r5]
            android.content.Intent r0 = V3.b.f(r9, r4, r0)
            r0.addFlags(r7)
            r0.addFlags(r6)
            r9.startActivity(r0)
            return r10
        L_0x0030:
            r0 = r21
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.f17875Y
            kotlin.jvm.internal.k.f(r0, r8)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r2 = "android.settings.LOCATION_SOURCE_SETTINGS"
            r0.<init>(r2)
            r0.addFlags(r7)
            r0.addFlags(r6)
            r9.startActivity(r0)
            r9.finish()
            return r10
        L_0x004d:
            r0 = r21
            java.util.List r0 = (java.util.List) r0
            r9.f17894U = r0
            return r10
        L_0x0054:
            r2 = r21
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data r2 = (id.masook.masookpersonal.data.remote.responses.PostPresensiResponse.Data) r2
            int r3 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.f17875Y
            java.lang.Integer r3 = r2.getPresensiId()
            r9.f17883I = r3
            java.util.List r3 = r2.getAttributes()
            kotlin.jvm.internal.k.c(r3)
            boolean r3 = r3.isEmpty()
            java.lang.String r4 = "yyyy-MM-dd HH:mm:ss"
            if (r3 != 0) goto L_0x012b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.util.List r5 = r2.getAttributes()
            kotlin.jvm.internal.k.c(r5)
            java.util.Iterator r5 = r5.iterator()
        L_0x007f:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x00d0
            java.lang.Object r6 = r5.next()
            S4.t r6 = (S4.t) r6
            java.lang.String r6 = r6.toString()
            S4.q r6 = l1.C1393f.r(r6)
            S4.t r6 = (S4.t) r6
            U4.n r6 = r6.f5324a
            java.util.Set r6 = r6.entrySet()
            U4.l r6 = (U4.l) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x00a1:
            r7 = r6
            U4.k r7 = (U4.k) r7
            boolean r7 = r7.hasNext()
            if (r7 == 0) goto L_0x007f
            r7 = r6
            U4.k r7 = (U4.k) r7
            U4.m r7 = r7.b()
            java.lang.Object r7 = r7.getValue()
            S4.q r7 = (S4.q) r7
            java.lang.String r7 = r7.a()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            java.lang.String r7 = "\n"
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r3.append(r7)
            goto L_0x00a1
        L_0x00d0:
            java.lang.String r14 = r3.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.k.e(r14, r3)
            java.lang.Integer r3 = r2.getUserId()
            java.lang.String r12 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r2.getNama()
            java.lang.String r13 = java.lang.String.valueOf(r3)
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            java.util.Locale r5 = java.util.Locale.getDefault()
            r3.<init>(r4, r5)
            java.lang.String r2 = r2.getWaktuScan()
            M5.b r4 = r9.u()
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()
            if (r4 == 0) goto L_0x010a
            id.masook.masookpersonal.data.remote.models.Konfigurasi r4 = r4.getKonfigurasi()
            if (r4 == 0) goto L_0x010a
            java.lang.String r0 = r4.getTimezone()
        L_0x010a:
            java.util.Date r0 = W6.e.d(r2, r0)
            java.lang.String r15 = r3.format(r0)
            java.lang.String r0 = r9.Q
            java.lang.String r16 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r9.f17892S
            java.lang.String r17 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.k.c(r15)
            boolean r11 = r9.f17882H
            P6.o r0 = Q2.e.t(r11, r12, r13, r14, r15, r16, r17)
            W6.a.s(r9, r0)
            goto L_0x017e
        L_0x012b:
            java.lang.Integer r3 = r2.getUserId()
            java.lang.String r12 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r2.getNama()
            java.lang.String r13 = java.lang.String.valueOf(r3)
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            java.util.Locale r5 = java.util.Locale.getDefault()
            r3.<init>(r4, r5)
            java.lang.String r2 = r2.getWaktuScan()
            M5.b r4 = r9.u()
            id.masook.masookpersonal.data.remote.models.User r4 = r4.i()
            if (r4 == 0) goto L_0x015c
            id.masook.masookpersonal.data.remote.models.Konfigurasi r4 = r4.getKonfigurasi()
            if (r4 == 0) goto L_0x015c
            java.lang.String r0 = r4.getTimezone()
        L_0x015c:
            java.util.Date r0 = W6.e.d(r2, r0)
            java.lang.String r15 = r3.format(r0)
            java.lang.String r0 = r9.Q
            java.lang.String r16 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r9.f17892S
            java.lang.String r17 = java.lang.String.valueOf(r0)
            kotlin.jvm.internal.k.c(r15)
            boolean r11 = r9.f17882H
            java.lang.String r14 = ""
            P6.o r0 = Q2.e.t(r11, r12, r13, r14, r15, r16, r17)
            W6.a.s(r9, r0)
        L_0x017e:
            return r10
        L_0x017f:
            r14 = r21
            java.lang.String r14 = (java.lang.String) r14
            int r2 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.f17875Y
            id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity r2 = r1.f4607b
            if (r14 == 0) goto L_0x01d0
            boolean r3 = d8.l.N(r14)
            if (r3 == 0) goto L_0x0190
            goto L_0x01d0
        L_0x0190:
            boolean r3 = l1.C1393f.v(r2)     // Catch:{ Exception -> 0x01ba }
            if (r3 == 0) goto L_0x01e8
            M5.b r3 = r2.u()     // Catch:{ Exception -> 0x01ba }
            boolean r4 = l1.C1393f.m(r2)     // Catch:{ Exception -> 0x01ba }
            r3.t(r4)     // Catch:{ Exception -> 0x01ba }
            d7.d r3 = new d7.d     // Catch:{ Exception -> 0x01ba }
            H6.o r12 = r2.f17897X     // Catch:{ Exception -> 0x01ba }
            java.lang.String r15 = r2.f17881G     // Catch:{ Exception -> 0x01ba }
            java.lang.String r4 = r2.f17896W     // Catch:{ Exception -> 0x01ba }
            d7.a r17 = d7.C0854a.f15735b     // Catch:{ Exception -> 0x01ba }
            M5.b r5 = r2.u()     // Catch:{ Exception -> 0x01ba }
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()     // Catch:{ Exception -> 0x01ba }
            if (r5 == 0) goto L_0x01bc
            java.lang.Integer r0 = r5.getUserId()     // Catch:{ Exception -> 0x01ba }
            goto L_0x01bc
        L_0x01ba:
            r0 = move-exception
            goto L_0x01cc
        L_0x01bc:
            java.lang.String r18 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x01ba }
            r19 = 0
            r11 = r3
            r13 = r2
            r16 = r4
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)     // Catch:{ Exception -> 0x01ba }
            r2.f17895V = r3     // Catch:{ Exception -> 0x01ba }
            goto L_0x01e8
        L_0x01cc:
            r0.printStackTrace()
            goto L_0x01e8
        L_0x01d0:
            android.content.Context r0 = r2.getApplicationContext()
            java.lang.String r3 = "getApplicationContext(...)"
            kotlin.jvm.internal.k.e(r0, r3)
            r3 = 2131820862(0x7f11013e, float:1.927445E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.k.e(r2, r3)
            W6.a.g(r0, r2)
        L_0x01e8:
            return r10
        L_0x01e9:
            r0 = r21
            L5.f r0 = (L5.f) r0
            if (r0 == 0) goto L_0x01f2
            r9.f17889O = r0
            goto L_0x01f4
        L_0x01f2:
            int r0 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.f17875Y
        L_0x01f4:
            return r10
        L_0x01f5:
            r0 = r21
            L5.f r0 = (L5.f) r0
            if (r0 == 0) goto L_0x01fe
            r9.f17889O = r0
            goto L_0x0207
        L_0x01fe:
            int r0 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.f17875Y
            P6.l r0 = r9.t()
            r0.f()
        L_0x0207:
            return r10
        L_0x0208:
            r0 = r21
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r11 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.f17875Y
            kotlin.jvm.internal.k.f(r0, r8)
            boolean r0 = r9.f17882H
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r8 = new H7.g
            r8.<init>(r3, r0)
            H7.g[] r0 = new H7.g[r2]
            r0[r5] = r8
            android.content.Intent r0 = V3.b.f(r9, r4, r0)
            r0.addFlags(r7)
            r0.addFlags(r6)
            r9.startActivity(r0)
            return r10
        L_0x022e:
            r0 = r21
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r11 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.f17875Y
            kotlin.jvm.internal.k.f(r0, r8)
            boolean r0 = r9.f17882H
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r8 = new H7.g
            r8.<init>(r3, r0)
            H7.g[] r0 = new H7.g[r2]
            r0[r5] = r8
            android.content.Intent r0 = V3.b.f(r9, r4, r0)
            r0.addFlags(r7)
            r0.addFlags(r6)
            r9.startActivity(r0)
            return r10
        L_0x0254:
            r0 = r21
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r11 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.f17875Y
            kotlin.jvm.internal.k.f(r0, r8)
            boolean r0 = r9.f17882H
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r8 = new H7.g
            r8.<init>(r3, r0)
            H7.g[] r0 = new H7.g[r2]
            r0[r5] = r8
            android.content.Intent r0 = V3.b.f(r9, r4, r0)
            r0.addFlags(r7)
            r0.addFlags(r6)
            r9.startActivity(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: P6.g.invoke(java.lang.Object):java.lang.Object");
    }
}
