package H6;

import dagger.android.support.DaggerAppCompatActivity;
import k4.u0;

public final class o extends u0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2038a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DaggerAppCompatActivity f2039b;

    public /* synthetic */ o(DaggerAppCompatActivity daggerAppCompatActivity, int i6) {
        this.f2038a = i6;
        this.f2039b = daggerAppCompatActivity;
    }

    /* JADX WARNING: type inference failed for: r5v6, types: [d7.c] */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006f, code lost:
        if (r15 != null) goto L_0x0072;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004b A[ADDED_TO_REGION, Catch:{ Exception -> 0x0045 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x012a A[Catch:{ Exception -> 0x0045 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(d7.C0855b r15) {
        /*
            r14 = this;
            java.lang.String r0 = "internetAvailability"
            r1 = 3
            java.lang.String r2 = "getString(...)"
            java.lang.String r3 = "data"
            d7.b r4 = d7.C0855b.SUCCESS
            r5 = 0
            dagger.android.support.DaggerAppCompatActivity r6 = r14.f2039b
            java.lang.String r7 = "getApplicationContext(...)"
            r8 = 1
            r9 = 0
            int r10 = r14.f2038a
            switch(r10) {
                case 0: goto L_0x01da;
                default: goto L_0x0015;
            }
        L_0x0015:
            java.lang.String r10 = "toString(...)"
            java.lang.String r11 = "yyyy-MM-dd HH:mm:ss"
            id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity r6 = (id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity) r6
            W6.d r12 = r6.s()     // Catch:{ Exception -> 0x0045 }
            r12.b(r6)     // Catch:{ Exception -> 0x0045 }
            d7.d r12 = r6.f17895V     // Catch:{ Exception -> 0x0045 }
            if (r12 == 0) goto L_0x0029
            java.lang.String r12 = r12.f15763f     // Catch:{ Exception -> 0x0045 }
            goto L_0x002a
        L_0x0029:
            r12 = r5
        L_0x002a:
            if (r12 == 0) goto L_0x0048
            boolean r12 = d8.l.N(r12)     // Catch:{ Exception -> 0x0045 }
            if (r12 == 0) goto L_0x0033
            goto L_0x0048
        L_0x0033:
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ Exception -> 0x0045 }
            d7.d r13 = r6.f17895V     // Catch:{ Exception -> 0x0045 }
            if (r13 == 0) goto L_0x003c
            java.lang.String r13 = r13.f15763f     // Catch:{ Exception -> 0x0045 }
            goto L_0x003d
        L_0x003c:
            r13 = r5
        L_0x003d:
            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch:{ Exception -> 0x0045 }
            r12.<init>(r13)     // Catch:{ Exception -> 0x0045 }
            goto L_0x0049
        L_0x0045:
            r15 = move-exception
            goto L_0x01d6
        L_0x0048:
            r12 = r5
        L_0x0049:
            if (r15 != r4) goto L_0x012a
            if (r12 == 0) goto L_0x0059
            org.json.JSONObject r15 = r12.getJSONObject(r3)     // Catch:{ Exception -> 0x0045 }
            if (r15 == 0) goto L_0x0059
            java.lang.String r0 = "wtk_server"
            java.lang.String r5 = r15.getString(r0)     // Catch:{ Exception -> 0x0045 }
        L_0x0059:
            M5.b r15 = r6.u()     // Catch:{ Exception -> 0x0045 }
            id.masook.masookpersonal.data.remote.models.User r15 = r15.i()     // Catch:{ Exception -> 0x0045 }
            java.lang.String r0 = "Asia/Jakarta"
            if (r15 == 0) goto L_0x0071
            id.masook.masookpersonal.data.remote.models.Konfigurasi r15 = r15.getKonfigurasi()     // Catch:{ Exception -> 0x0045 }
            if (r15 == 0) goto L_0x0071
            java.lang.String r15 = r15.getTimezone()     // Catch:{ Exception -> 0x0045 }
            if (r15 != 0) goto L_0x0072
        L_0x0071:
            r15 = r0
        L_0x0072:
            org.joda.time.DateTime r1 = new org.joda.time.DateTime     // Catch:{ Exception -> 0x0045 }
            java.util.Date r15 = W6.e.d(r5, r15)     // Catch:{ Exception -> 0x0045 }
            r1.<init>((java.lang.Object) r15)     // Catch:{ Exception -> 0x0045 }
            android.content.Context r15 = r6.getApplicationContext()     // Catch:{ Exception -> 0x0045 }
            kotlin.jvm.internal.k.e(r15, r7)     // Catch:{ Exception -> 0x0045 }
            java.lang.String r1 = r1.g(r11)     // Catch:{ Exception -> 0x0045 }
            kotlin.jvm.internal.k.e(r1, r10)     // Catch:{ Exception -> 0x0045 }
            L5.f r3 = r6.f17889O     // Catch:{ Exception -> 0x0045 }
            b7.a r15 = V3.b.p(r15, r1, r3)     // Catch:{ Exception -> 0x0045 }
            java.lang.String r1 = r15.f8900a     // Catch:{ Exception -> 0x0045 }
            r6.Q = r1     // Catch:{ Exception -> 0x0045 }
            java.lang.String r1 = r15.f8901b     // Catch:{ Exception -> 0x0045 }
            r6.f17890P = r1     // Catch:{ Exception -> 0x0045 }
            java.lang.String r1 = r15.f8902c     // Catch:{ Exception -> 0x0045 }
            r6.f17892S = r1     // Catch:{ Exception -> 0x0045 }
            java.lang.String r1 = r15.f8903d     // Catch:{ Exception -> 0x0045 }
            r6.f17891R = r1     // Catch:{ Exception -> 0x0045 }
            boolean r15 = r15.f8904e     // Catch:{ Exception -> 0x0045 }
            if (r15 == 0) goto L_0x0114
            W6.d r15 = r6.s()     // Catch:{ Exception -> 0x0045 }
            double r3 = r15.f6268a     // Catch:{ Exception -> 0x0045 }
            r12 = 0
            int r15 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r15 != 0) goto L_0x00b0
            goto L_0x00ba
        L_0x00b0:
            W6.d r15 = r6.s()     // Catch:{ Exception -> 0x0045 }
            double r3 = r15.f6269b     // Catch:{ Exception -> 0x0045 }
            int r15 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r15 != 0) goto L_0x00ff
        L_0x00ba:
            r15 = 2131820916(0x7f110174, float:1.927456E38)
            java.lang.String r15 = r6.getString(r15)     // Catch:{ Exception -> 0x0045 }
            kotlin.jvm.internal.k.e(r15, r2)     // Catch:{ Exception -> 0x0045 }
            r0 = 2131820917(0x7f110175, float:1.9274562E38)
            java.lang.String r0 = r6.getString(r0)     // Catch:{ Exception -> 0x0045 }
            android.app.AlertDialog$Builder r1 = new android.app.AlertDialog$Builder     // Catch:{ Exception -> 0x0045 }
            r1.<init>(r6)     // Catch:{ Exception -> 0x0045 }
            if (r0 == 0) goto L_0x00d5
            r1.setTitle(r0)     // Catch:{ Exception -> 0x0045 }
        L_0x00d5:
            r1.setMessage(r15)     // Catch:{ Exception -> 0x0045 }
            r15 = 2131821309(0x7f1102fd, float:1.9275358E38)
            java.lang.String r15 = r6.getString(r15)     // Catch:{ Exception -> 0x0045 }
            kotlin.jvm.internal.k.e(r15, r2)     // Catch:{ Exception -> 0x0045 }
            P6.g r0 = new P6.g     // Catch:{ Exception -> 0x0045 }
            r2 = 9
            r0.<init>(r6, r2)     // Catch:{ Exception -> 0x0045 }
            B5.a r2 = new B5.a     // Catch:{ Exception -> 0x0045 }
            r2.<init>(r0, r8)     // Catch:{ Exception -> 0x0045 }
            r1.setPositiveButton(r15, r2)     // Catch:{ Exception -> 0x0045 }
            r1.setCancelable(r9)     // Catch:{ Exception -> 0x0045 }
            android.app.AlertDialog r15 = r1.show()     // Catch:{ Exception -> 0x0045 }
            java.lang.String r0 = "show(...)"
            kotlin.jvm.internal.k.e(r15, r0)     // Catch:{ Exception -> 0x0045 }
            goto L_0x01d9
        L_0x00ff:
            org.joda.time.DateTime r15 = new org.joda.time.DateTime     // Catch:{ Exception -> 0x0045 }
            java.util.Date r0 = W6.e.d(r5, r0)     // Catch:{ Exception -> 0x0045 }
            r15.<init>((java.lang.Object) r0)     // Catch:{ Exception -> 0x0045 }
            java.lang.String r15 = r15.g(r11)     // Catch:{ Exception -> 0x0045 }
            kotlin.jvm.internal.k.e(r15, r10)     // Catch:{ Exception -> 0x0045 }
            id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.r(r6, r15)     // Catch:{ Exception -> 0x0045 }
            goto L_0x01d9
        L_0x0114:
            android.content.Context r15 = r6.getApplicationContext()     // Catch:{ Exception -> 0x0045 }
            kotlin.jvm.internal.k.e(r15, r7)     // Catch:{ Exception -> 0x0045 }
            r0 = 2131820843(0x7f11012b, float:1.9274412E38)
            java.lang.String r0 = r6.getString(r0)     // Catch:{ Exception -> 0x0045 }
            kotlin.jvm.internal.k.e(r0, r2)     // Catch:{ Exception -> 0x0045 }
            W6.a.g(r15, r0)     // Catch:{ Exception -> 0x0045 }
            goto L_0x01d9
        L_0x012a:
            M5.b r15 = r6.u()     // Catch:{ Exception -> 0x0045 }
            int r15 = r15.p()     // Catch:{ Exception -> 0x0045 }
            java.lang.String r2 = "tipePresensiTerpilih"
            java.lang.String r3 = "longitude"
            java.lang.String r4 = "latitude"
            if (r15 != r1) goto L_0x0196
            M5.b r15 = r6.u()     // Catch:{ Exception -> 0x0045 }
            r15.o()     // Catch:{ Exception -> 0x0045 }
            java.lang.String r15 = "dariGagal3xScan"
            java.lang.String r5 = "ScanAbsenUserActivity"
            H7.g r7 = new H7.g     // Catch:{ Exception -> 0x0045 }
            r7.<init>(r15, r5)     // Catch:{ Exception -> 0x0045 }
            W6.d r15 = r6.s()     // Catch:{ Exception -> 0x0045 }
            double r10 = r15.f6268a     // Catch:{ Exception -> 0x0045 }
            java.lang.Double r15 = java.lang.Double.valueOf(r10)     // Catch:{ Exception -> 0x0045 }
            H7.g r5 = new H7.g     // Catch:{ Exception -> 0x0045 }
            r5.<init>(r4, r15)     // Catch:{ Exception -> 0x0045 }
            W6.d r15 = r6.s()     // Catch:{ Exception -> 0x0045 }
            double r10 = r15.f6269b     // Catch:{ Exception -> 0x0045 }
            java.lang.Double r15 = java.lang.Double.valueOf(r10)     // Catch:{ Exception -> 0x0045 }
            H7.g r4 = new H7.g     // Catch:{ Exception -> 0x0045 }
            r4.<init>(r3, r15)     // Catch:{ Exception -> 0x0045 }
            boolean r15 = r6.f17882H     // Catch:{ Exception -> 0x0045 }
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r15)     // Catch:{ Exception -> 0x0045 }
            H7.g r3 = new H7.g     // Catch:{ Exception -> 0x0045 }
            r3.<init>(r0, r15)     // Catch:{ Exception -> 0x0045 }
            java.lang.String r15 = r6.f17893T     // Catch:{ Exception -> 0x0045 }
            H7.g r0 = new H7.g     // Catch:{ Exception -> 0x0045 }
            r0.<init>(r2, r15)     // Catch:{ Exception -> 0x0045 }
            r15 = 5
            H7.g[] r15 = new H7.g[r15]     // Catch:{ Exception -> 0x0045 }
            r15[r9] = r7     // Catch:{ Exception -> 0x0045 }
            r15[r8] = r5     // Catch:{ Exception -> 0x0045 }
            r2 = 2
            r15[r2] = r4     // Catch:{ Exception -> 0x0045 }
            r15[r1] = r3     // Catch:{ Exception -> 0x0045 }
            r1 = 4
            r15[r1] = r0     // Catch:{ Exception -> 0x0045 }
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity> r0 = id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity.class
            android.content.Intent r15 = V3.b.f(r6, r0, r15)     // Catch:{ Exception -> 0x0045 }
            r6.startActivity(r15)     // Catch:{ Exception -> 0x0045 }
            r6.finish()     // Catch:{ Exception -> 0x0045 }
            goto L_0x01d9
        L_0x0196:
            d7.d r15 = r6.f17895V     // Catch:{ Exception -> 0x0045 }
            if (r15 == 0) goto L_0x019c
            d7.c r5 = r15.f15762e     // Catch:{ Exception -> 0x0045 }
        L_0x019c:
            java.lang.String r15 = java.lang.String.valueOf(r5)     // Catch:{ Exception -> 0x0045 }
            W6.d r1 = r6.s()     // Catch:{ Exception -> 0x0045 }
            double r7 = r1.f6268a     // Catch:{ Exception -> 0x0045 }
            W6.d r1 = r6.s()     // Catch:{ Exception -> 0x0045 }
            double r9 = r1.f6269b     // Catch:{ Exception -> 0x0045 }
            boolean r1 = r6.f17882H     // Catch:{ Exception -> 0x0045 }
            java.lang.String r5 = r6.f17893T     // Catch:{ Exception -> 0x0045 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ Exception -> 0x0045 }
            java.lang.String r11 = "errorMessage"
            P6.b r12 = new P6.b     // Catch:{ Exception -> 0x0045 }
            r12.<init>()     // Catch:{ Exception -> 0x0045 }
            android.os.Bundle r13 = new android.os.Bundle     // Catch:{ Exception -> 0x0045 }
            r13.<init>()     // Catch:{ Exception -> 0x0045 }
            r13.putString(r11, r15)     // Catch:{ Exception -> 0x0045 }
            r13.putDouble(r4, r7)     // Catch:{ Exception -> 0x0045 }
            r13.putDouble(r3, r9)     // Catch:{ Exception -> 0x0045 }
            r13.putBoolean(r0, r1)     // Catch:{ Exception -> 0x0045 }
            r13.putString(r2, r5)     // Catch:{ Exception -> 0x0045 }
            r12.V(r13)     // Catch:{ Exception -> 0x0045 }
            W6.a.s(r6, r12)     // Catch:{ Exception -> 0x0045 }
            goto L_0x01d9
        L_0x01d6:
            r15.printStackTrace()
        L_0x01d9:
            return
        L_0x01da:
            id.masook.masookpersonal.ui.enrollUser.EnrollUserActivity r6 = (id.masook.masookpersonal.ui.enrollUser.EnrollUserActivity) r6
            if (r15 != r4) goto L_0x0226
            org.json.JSONObject r15 = new org.json.JSONObject     // Catch:{ Exception -> 0x0224 }
            d7.d r0 = r6.f17812F     // Catch:{ Exception -> 0x0224 }
            if (r0 == 0) goto L_0x01e6
            java.lang.String r5 = r0.f15763f     // Catch:{ Exception -> 0x0224 }
        L_0x01e6:
            java.lang.String r0 = java.lang.String.valueOf(r5)     // Catch:{ Exception -> 0x0224 }
            r15.<init>(r0)     // Catch:{ Exception -> 0x0224 }
            org.json.JSONObject r15 = r15.getJSONObject(r3)     // Catch:{ Exception -> 0x0224 }
            java.lang.String r0 = "enroll_user"
            org.json.JSONObject r15 = r15.getJSONObject(r0)     // Catch:{ Exception -> 0x0224 }
            java.lang.String r0 = "user_id"
            int r15 = r15.getInt(r0)     // Catch:{ Exception -> 0x0224 }
            y1.e r0 = U8.a.f5785a     // Catch:{ Exception -> 0x0224 }
            java.lang.String r1 = java.lang.String.valueOf(r15)     // Catch:{ Exception -> 0x0224 }
            java.lang.Object[] r2 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x0224 }
            r2[r9] = r1     // Catch:{ Exception -> 0x0224 }
            r0.getClass()     // Catch:{ Exception -> 0x0224 }
            y1.C1868e.g(r2)     // Catch:{ Exception -> 0x0224 }
            android.content.Intent r0 = new android.content.Intent     // Catch:{ Exception -> 0x0224 }
            android.content.Context r1 = r6.getApplicationContext()     // Catch:{ Exception -> 0x0224 }
            java.lang.Class<id.masook.masookpersonal.ui.enrollUser.CapturePhotoProfileActivity> r2 = id.masook.masookpersonal.ui.enrollUser.CapturePhotoProfileActivity.class
            r0.<init>(r1, r2)     // Catch:{ Exception -> 0x0224 }
            java.lang.String r1 = "userId"
            r0.putExtra(r1, r15)     // Catch:{ Exception -> 0x0224 }
            r6.startActivity(r0)     // Catch:{ Exception -> 0x0224 }
            r6.finish()     // Catch:{ Exception -> 0x0224 }
            goto L_0x0272
        L_0x0224:
            r15 = move-exception
            goto L_0x026f
        L_0x0226:
            android.content.Context r15 = r6.getApplicationContext()     // Catch:{ Exception -> 0x0224 }
            kotlin.jvm.internal.k.e(r15, r7)     // Catch:{ Exception -> 0x0224 }
            android.content.res.Resources r1 = r6.getResources()     // Catch:{ Exception -> 0x0224 }
            r3 = 2131820850(0x7f110132, float:1.9274427E38)
            java.lang.String r1 = r1.getString(r3)     // Catch:{ Exception -> 0x0224 }
            kotlin.jvm.internal.k.e(r1, r2)     // Catch:{ Exception -> 0x0224 }
            W6.a.g(r15, r1)     // Catch:{ Exception -> 0x0224 }
            y1.e r15 = U8.a.f5785a     // Catch:{ Exception -> 0x0224 }
            java.lang.Object[] r1 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x0224 }
            r15.getClass()     // Catch:{ Exception -> 0x0224 }
            y1.C1868e.j(r1)     // Catch:{ Exception -> 0x0224 }
            r6.finish()     // Catch:{ Exception -> 0x0224 }
            boolean r15 = r6.f17814H     // Catch:{ Exception -> 0x0224 }
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r15)     // Catch:{ Exception -> 0x0224 }
            H7.g r1 = new H7.g     // Catch:{ Exception -> 0x0224 }
            r1.<init>(r0, r15)     // Catch:{ Exception -> 0x0224 }
            H7.g[] r15 = new H7.g[r8]     // Catch:{ Exception -> 0x0224 }
            r15[r9] = r1     // Catch:{ Exception -> 0x0224 }
            java.lang.Class<id.masook.masookpersonal.ui.MainActivity> r0 = id.masook.masookpersonal.ui.MainActivity.class
            android.content.Intent r15 = V3.b.f(r6, r0, r15)     // Catch:{ Exception -> 0x0224 }
            r0 = 32768(0x8000, float:4.5918E-41)
            r15.addFlags(r0)     // Catch:{ Exception -> 0x0224 }
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r15.addFlags(r0)     // Catch:{ Exception -> 0x0224 }
            r6.startActivity(r15)     // Catch:{ Exception -> 0x0224 }
            goto L_0x0272
        L_0x026f:
            r15.printStackTrace()
        L_0x0272:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H6.o.r(d7.b):void");
    }
}
