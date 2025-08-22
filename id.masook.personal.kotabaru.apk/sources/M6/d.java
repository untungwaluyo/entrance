package M6;

import V7.l;
import id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity;

public final /* synthetic */ class d implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4138a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PresensiRebuildActivity f4139b;

    public /* synthetic */ d(PresensiRebuildActivity presensiRebuildActivity, int i6) {
        this.f4138a = i6;
        this.f4139b = presensiRebuildActivity;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0354, code lost:
        if (r7 == 0) goto L_0x035c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r29) {
        /*
            r28 = this;
            r1 = r28
            java.lang.String r0 = ""
            java.lang.String r2 = "show(...)"
            r3 = 17039370(0x104000a, float:2.42446E-38)
            r4 = 11
            r5 = 2131820897(0x7f110161, float:1.9274522E38)
            r6 = 2131034194(0x7f050052, float:1.7678899E38)
            r7 = 2131165355(0x7f0700ab, float:1.7944925E38)
            r8 = 4
            r10 = 3
            java.lang.String r11 = "it"
            java.lang.String r13 = "binding"
            r14 = 0
            r15 = 0
            id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity r9 = r1.f4139b
            H7.r r16 = H7.r.f2055a
            int r12 = r1.f4138a
            switch(r12) {
                case 0: goto L_0x02dd;
                case 1: goto L_0x02d0;
                case 2: goto L_0x02b7;
                case 3: goto L_0x022b;
                case 4: goto L_0x01dd;
                case 5: goto L_0x01cd;
                case 6: goto L_0x01bc;
                case 7: goto L_0x018f;
                case 8: goto L_0x0122;
                case 9: goto L_0x00f4;
                case 10: goto L_0x00b1;
                case 11: goto L_0x009a;
                case 12: goto L_0x007f;
                default: goto L_0x0025;
            }
        L_0x0025:
            r0 = r29
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            g6.s r2 = r9.f17828C
            if (r2 == 0) goto L_0x007b
            boolean r3 = r0.booleanValue()
            if (r3 != 0) goto L_0x0034
            r8 = 0
        L_0x0034:
            android.widget.ProgressBar r2 = r2.f16731i
            r2.setVisibility(r8)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L_0x0047
            I6.y r0 = r9.v()
            r0.f()
            goto L_0x006e
        L_0x0047:
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x0077
            android.graphics.drawable.Drawable r2 = K.e.e(r9, r7)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f16727e
            r0.setBackground(r2)
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x0073
            int r2 = K.e.c(r9, r6)
            android.widget.TextView r0 = r0.f16735n
            r0.setTextColor(r2)
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x006f
            java.lang.String r2 = r9.getString(r5)
            android.widget.TextView r0 = r0.f16735n
            r0.setText(r2)
        L_0x006e:
            return r16
        L_0x006f:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x0073:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x0077:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x007b:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x007f:
            r0 = r29
            java.lang.String r0 = (java.lang.String) r0
            int r2 = id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity.f17826Z
            kotlin.jvm.internal.k.f(r0, r11)
            java.util.Timer r2 = r9.f17845U
            r2.purge()
            M6.g r2 = new M6.g
            r2.<init>(r9, r0, r15)
            java.util.Timer r0 = r9.f17845U
            r3 = 1000(0x3e8, double:4.94E-321)
            r0.schedule(r2, r3)
            return r16
        L_0x009a:
            r0 = r29
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity.f17826Z
            kotlin.jvm.internal.k.f(r0, r11)
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<id.masook.masookpersonal.ui.MainActivity> r2 = id.masook.masookpersonal.ui.MainActivity.class
            r0.<init>(r9, r2)
            r9.startActivity(r0)
            r9.finishAffinity()
            return r16
        L_0x00b1:
            r0 = r29
            L5.j r0 = (L5.j) r0
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x00f0
            M6.e r5 = new M6.e
            r5.<init>(r9, r10)
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r0 = r0.f16723a
            r0.c(r5)
            android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder
            r0.<init>(r9)
            java.lang.String r5 = "Informasi!"
            r0.setTitle(r5)
            java.lang.String r5 = "Pengiriman data presensi Anda saat ini berkendala, salah satunya bisa karena tidak ada jaringan internet.\n\nData presensi Anda kami simpan di menu unggah data.\n\nSilakan klik UNGGAH di menu tersebut. Jika perangkat Anda telah terhubung internet."
            r0.setMessage(r5)
            M6.d r5 = new M6.d
            r5.<init>(r9, r4)
            B5.a r4 = new B5.a
            r4.<init>(r5, r15)
            r0.setPositiveButton(r3, r4)
            android.app.AlertDialog r0 = r0.show()
            kotlin.jvm.internal.k.e(r0, r2)
            n6.r r0 = r9.w()
            androidx.lifecycle.E r0 = r0.f20944z
            r0.j(r9)
            return r16
        L_0x00f0:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x00f4:
            r0 = r29
            java.lang.String r0 = (java.lang.String) r0
            g6.s r2 = r9.f17828C
            if (r2 == 0) goto L_0x011e
            M6.e r3 = new M6.e
            r4 = 6
            r3.<init>(r9, r4)
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r2 = r2.f16723a
            r2.c(r3)
            M5.b r2 = r9.x()
            r2.k()
            kotlin.jvm.internal.k.c(r0)
            W6.a.g(r9, r0)
            n6.r r0 = r9.w()
            androidx.lifecycle.E r0 = r0.f20943y
            r0.j(r9)
            return r16
        L_0x011e:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x0122:
            r2 = r29
            id.masook.masookpersonal.data.remote.responses.PostPresensiResponse$Data r2 = (id.masook.masookpersonal.data.remote.responses.PostPresensiResponse.Data) r2
            g6.s r3 = r9.f17828C
            if (r3 == 0) goto L_0x018b
            M6.e r4 = new M6.e
            r5 = 5
            r4.<init>(r9, r5)
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r3 = r3.f16723a
            r3.c(r4)
            M5.b r3 = r9.x()
            N5.b r4 = new N5.b
            java.lang.String r5 = r9.f17842R
            if (r5 != 0) goto L_0x0140
            r5 = r0
        L_0x0140:
            r4.<init>(r5, r0, r15)
            r3.q(r4)
            M5.b r0 = r9.x()
            r0.o()
            java.lang.String r0 = r2.getLatitude()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r2 = r2.getLongitude()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            n6.C r3 = new n6.C
            r3.<init>()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r5 = "latitude"
            r4.putString(r5, r0)
            java.lang.String r0 = "longitude"
            r4.putString(r0, r2)
            r3.V(r4)
            s0.F r0 = r9.n()
            java.lang.Class<n6.C> r2 = n6.C1447C.class
            java.lang.String r2 = r2.getSimpleName()
            r3.f0(r0, r2)
            n6.r r0 = r9.w()
            androidx.lifecycle.E r0 = r0.x
            r0.j(r9)
            return r16
        L_0x018b:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x018f:
            r0 = r29
            java.lang.String r0 = (java.lang.String) r0
            g6.s r2 = r9.f17828C
            if (r2 == 0) goto L_0x01b8
            M6.e r3 = new M6.e
            r3.<init>(r9, r8)
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r2 = r2.f16723a
            r2.c(r3)
            M5.b r2 = r9.x()
            r2.k()
            kotlin.jvm.internal.k.c(r0)
            W6.a.g(r9, r0)
            n6.r r0 = r9.w()
            androidx.lifecycle.E r0 = r0.f20942w
            r0.j(r9)
            return r16
        L_0x01b8:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x01bc:
            r0 = r29
            android.content.DialogInterface r0 = (android.content.DialogInterface) r0
            int r2 = id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity.f17826Z
            kotlin.jvm.internal.k.f(r0, r11)
            M5.b r0 = r9.x()
            r0.m()
            return r16
        L_0x01cd:
            r0 = r29
            java.util.List r0 = (java.util.List) r0
            int r2 = id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity.f17826Z
            java.lang.String r2 = "null cannot be cast to non-null type java.util.ArrayList<id.masook.masookpersonal.data.local.db.entites.HistoryPresensi>"
            kotlin.jvm.internal.k.d(r0, r2)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r9.f17844T = r0
            return r16
        L_0x01dd:
            r3 = r29
            java.util.List r3 = (java.util.List) r3
            int r0 = id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity.f17826Z
            boolean r0 = r3.isEmpty()
            id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity r9 = r1.f4139b
            if (r0 == 0) goto L_0x01f9
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x01f5
            androidx.appcompat.widget.AppCompatTextView r0 = r0.f16736o
            r0.setVisibility(r15)
            goto L_0x0204
        L_0x01f5:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x01f9:
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x0227
            androidx.appcompat.widget.AppCompatTextView r0 = r0.f16736o
            r2 = 8
            r0.setVisibility(r2)
        L_0x0204:
            r9.f17836K = r3
            R6.f r0 = new R6.f
            M5.b r5 = r9.x()
            long r6 = r9.s()
            java.util.ArrayList r8 = r9.u()
            r2 = r0
            r4 = r9
            r2.<init>(r3, r4, r5, r6, r8)
            g6.s r2 = r9.f17828C
            if (r2 == 0) goto L_0x0223
            androidx.recyclerview.widget.RecyclerView r2 = r2.j
            r2.setAdapter(r0)
            return r16
        L_0x0223:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x0227:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x022b:
            r0 = r29
            id.masook.masookpersonal.data.remote.responses.DataPresensiToday r0 = (id.masook.masookpersonal.data.remote.responses.DataPresensiToday) r0
            if (r0 != 0) goto L_0x0283
            int r0 = id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity.f17826Z
            I6.y r0 = r9.v()
            r0.getClass()
            x0.a r2 = androidx.lifecycle.Q.g(r0)
            I6.s r3 = new I6.s
            r3.<init>(r0, r14)
            f8.C0966w.q(r2, r14, r14, r3, r10)
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x027f
            r2 = 2131165397(0x7f0700d5, float:1.794501E38)
            android.graphics.drawable.Drawable r2 = K.e.e(r9, r2)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f16727e
            r0.setBackground(r2)
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x027b
            r2 = 2131034172(0x7f05003c, float:1.7678854E38)
            int r2 = K.e.c(r9, r2)
            android.widget.TextView r0 = r0.f16735n
            r0.setTextColor(r2)
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x0277
            r2 = 2131820878(0x7f11014e, float:1.9274483E38)
            java.lang.String r2 = r9.getString(r2)
            android.widget.TextView r0 = r0.f16735n
            r0.setText(r2)
            goto L_0x02aa
        L_0x0277:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x027b:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x027f:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x0283:
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x02b3
            android.graphics.drawable.Drawable r2 = K.e.e(r9, r7)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f16727e
            r0.setBackground(r2)
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x02af
            int r2 = K.e.c(r9, r6)
            android.widget.TextView r0 = r0.f16735n
            r0.setTextColor(r2)
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x02ab
            java.lang.String r2 = r9.getString(r5)
            android.widget.TextView r0 = r0.f16735n
            r0.setText(r2)
        L_0x02aa:
            return r16
        L_0x02ab:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x02af:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x02b3:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x02b7:
            r0 = r29
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            g6.s r2 = r9.f17828C
            if (r2 == 0) goto L_0x02cc
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x02c6
            r8 = 0
        L_0x02c6:
            android.widget.ProgressBar r0 = r2.f16731i
            r0.setVisibility(r8)
            return r16
        L_0x02cc:
            kotlin.jvm.internal.k.m(r13)
            throw r14
        L_0x02d0:
            r0 = r29
            java.lang.String r0 = (java.lang.String) r0
            int r2 = id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity.f17826Z
            kotlin.jvm.internal.k.c(r0)
            W6.a.g(r9, r0)
            return r16
        L_0x02dd:
            r5 = r29
            android.view.View r5 = (android.view.View) r5
            int r6 = id.masook.masookpersonal.ui.presensi.PresensiRebuildActivity.f17826Z
            kotlin.jvm.internal.k.f(r5, r11)
            java.util.ArrayList r5 = r9.f17844T
            java.util.Iterator r5 = r5.iterator()
        L_0x02ec:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x031e
            java.lang.Object r6 = r5.next()
            r7 = r6
            L5.d r7 = (L5.d) r7
            java.lang.String r8 = r7.f3730f
            W6.d r11 = r9.t()
            double r11 = r11.f6268a
            java.lang.String r11 = java.lang.String.valueOf(r11)
            boolean r8 = kotlin.jvm.internal.k.a(r8, r11)
            if (r8 == 0) goto L_0x02ec
            W6.d r8 = r9.t()
            double r11 = r8.f6269b
            java.lang.String r8 = java.lang.String.valueOf(r11)
            java.lang.String r7 = r7.f3731g
            boolean r7 = kotlin.jvm.internal.k.a(r7, r8)
            if (r7 == 0) goto L_0x02ec
            goto L_0x031f
        L_0x031e:
            r6 = r14
        L_0x031f:
            L5.d r6 = (L5.d) r6
            M5.b r5 = r9.x()
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()
            if (r5 == 0) goto L_0x035c
            id.masook.masookpersonal.data.remote.models.Konfigurasi r5 = r5.getKonfigurasi()
            if (r5 == 0) goto L_0x035c
            boolean r5 = r5.isRadius()
            r7 = 1
            if (r5 != r7) goto L_0x035c
            int r5 = android.os.Build.VERSION.SDK_INT
            r7 = 23
            if (r5 < r7) goto L_0x0357
            android.content.Context r5 = r9.getApplicationContext()
            java.lang.String r7 = "android.permission.ACCESS_FINE_LOCATION"
            int r5 = K.e.a(r5, r7)
            android.content.Context r7 = r9.getApplicationContext()
            java.lang.String r8 = "android.permission.ACCESS_COARSE_LOCATION"
            int r7 = K.e.a(r7, r8)
            if (r5 != 0) goto L_0x0357
            if (r7 != 0) goto L_0x0357
            goto L_0x035c
        L_0x0357:
            r9.r()
            goto L_0x06e8
        L_0x035c:
            M5.b r5 = r9.x()
            id.masook.masookpersonal.data.remote.models.User r5 = r5.i()
            if (r5 == 0) goto L_0x039a
            id.masook.masookpersonal.data.remote.models.Konfigurasi r5 = r5.getKonfigurasi()
            if (r5 == 0) goto L_0x039a
            boolean r5 = r5.isValidateUniqueCoordinate()
            r7 = 1
            if (r5 != r7) goto L_0x039a
            if (r6 == 0) goto L_0x039a
            android.app.AlertDialog$Builder r0 = new android.app.AlertDialog$Builder
            r0.<init>(r9)
            java.lang.String r5 = "Anda terdeteksi di titik koordinat sama!"
            r0.setTitle(r5)
            java.lang.String r5 = "Sistem pendeteksi lokasi Masook, mengindentifikasi jika Anda presensi di titik koordinat yang sama persis (lintang-bujur) nya. Bergeserlah sedikit ke lokasi presensi lainnya, lalu tekan ulang tanda refresh lokasi di kanan atas layar Anda agar dapat lanjut presensi."
            r0.setMessage(r5)
            K5.s r5 = new K5.s
            r5.<init>(r4)
            B5.a r4 = new B5.a
            r4.<init>(r5, r15)
            r0.setPositiveButton(r3, r4)
            android.app.AlertDialog r0 = r0.show()
            kotlin.jvm.internal.k.e(r0, r2)
            goto L_0x06e8
        L_0x039a:
            boolean r2 = r9.f17837L
            java.lang.String r3 = "metodePresensiNonBiometrik"
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity> r4 = id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity.class
            java.lang.Class<n6.g> r5 = n6.C1454g.class
            java.lang.String r6 = "dariHomeFragment"
            java.lang.String r11 = "tipePresensiTerpilih"
            java.lang.String r12 = "internetAvailability"
            java.lang.String r7 = "dinas-luar"
            java.lang.String r8 = "wfa"
            java.lang.String r14 = "wfh"
            if (r2 == 0) goto L_0x05a7
            java.lang.String r2 = r9.f17843S
            java.lang.String r10 = "metodePresensiBiometrik"
            boolean r2 = kotlin.jvm.internal.k.a(r2, r10)
            if (r2 == 0) goto L_0x0460
            M5.b r2 = r9.x()
            id.masook.masookpersonal.data.remote.models.User r2 = r2.i()
            if (r2 == 0) goto L_0x03f5
            id.masook.masookpersonal.data.remote.models.Konfigurasi r2 = r2.getKonfigurasi()
            if (r2 == 0) goto L_0x03f5
            boolean r2 = r2.isRadius()
            r3 = 1
            if (r2 != r3) goto L_0x03f5
            java.lang.String r2 = r9.f17842R
            boolean r2 = kotlin.jvm.internal.k.a(r2, r14)
            if (r2 != 0) goto L_0x03f5
            java.lang.String r2 = r9.f17842R
            boolean r2 = kotlin.jvm.internal.k.a(r2, r8)
            if (r2 != 0) goto L_0x03f5
            java.lang.String r2 = r9.f17842R
            boolean r2 = kotlin.jvm.internal.k.a(r2, r7)
            if (r2 != 0) goto L_0x03f5
            r9.z()     // Catch:{ Exception -> 0x03ee }
            goto L_0x06e8
        L_0x03ee:
            r0 = move-exception
            r2 = r0
            r2.printStackTrace()
            goto L_0x06e8
        L_0x03f5:
            M5.b r2 = r9.x()
            N5.b r3 = new N5.b
            java.lang.String r4 = r9.f17842R
            if (r4 != 0) goto L_0x0400
            r4 = r0
        L_0x0400:
            r3.<init>(r4, r0, r15)
            r2.q(r3)
            M5.b r0 = r9.x()
            r0.o()
            M5.b r0 = r9.x()
            id.masook.masookpersonal.data.remote.models.User r0 = r0.i()
            if (r0 == 0) goto L_0x043f
            boolean r0 = r0.is2dVerified()
            r2 = 1
            if (r0 != r2) goto L_0x043f
            boolean r0 = r9.f17837L
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r2 = new H7.g
            r2.<init>(r12, r0)
            java.lang.String r0 = r9.f17842R
            H7.g r3 = new H7.g
            r3.<init>(r11, r0)
            r0 = 2
            H7.g[] r0 = new H7.g[r0]
            r0[r15] = r2
            r2 = 1
            r0[r2] = r3
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity> r2 = id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity.class
            V3.b.D(r9, r2, r0)
            goto L_0x06e8
        L_0x043f:
            boolean r0 = r9.f17837L
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r2 = new H7.g
            r2.<init>(r12, r0)
            java.lang.String r0 = r9.f17842R
            H7.g r3 = new H7.g
            r3.<init>(r11, r0)
            r0 = 2
            H7.g[] r0 = new H7.g[r0]
            r0[r15] = r2
            r2 = 1
            r0[r2] = r3
            java.lang.Class<id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity> r2 = id.masook.masookpersonal.ui.presensi.presensi3D.ScanAbsenUserActivity.class
            V3.b.D(r9, r2, r0)
            goto L_0x06e8
        L_0x0460:
            java.lang.String r2 = r9.f17843S
            java.lang.String r10 = "metodePresensiSwafoto"
            boolean r2 = kotlin.jvm.internal.k.a(r2, r10)
            if (r2 == 0) goto L_0x04e5
            M5.b r2 = r9.x()
            id.masook.masookpersonal.data.remote.models.User r2 = r2.i()
            if (r2 == 0) goto L_0x04a5
            id.masook.masookpersonal.data.remote.models.Konfigurasi r2 = r2.getKonfigurasi()
            if (r2 == 0) goto L_0x04a5
            boolean r2 = r2.isRadius()
            r3 = 1
            if (r2 != r3) goto L_0x04a5
            java.lang.String r2 = r9.f17842R
            boolean r2 = kotlin.jvm.internal.k.a(r2, r14)
            if (r2 != 0) goto L_0x04a5
            java.lang.String r2 = r9.f17842R
            boolean r2 = kotlin.jvm.internal.k.a(r2, r8)
            if (r2 != 0) goto L_0x04a5
            java.lang.String r2 = r9.f17842R
            boolean r2 = kotlin.jvm.internal.k.a(r2, r7)
            if (r2 != 0) goto L_0x04a5
            r9.z()     // Catch:{ Exception -> 0x049e }
            goto L_0x06e8
        L_0x049e:
            r0 = move-exception
            r2 = r0
            r2.printStackTrace()
            goto L_0x06e8
        L_0x04a5:
            M5.b r2 = r9.x()
            N5.b r3 = new N5.b
            java.lang.String r7 = r9.f17842R
            if (r7 != 0) goto L_0x04b0
            r7 = r0
        L_0x04b0:
            r3.<init>(r7, r0, r15)
            r2.q(r3)
            java.lang.String r0 = r5.getSimpleName()
            H7.g r2 = new H7.g
            r2.<init>(r6, r0)
            boolean r0 = r9.f17837L
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r3 = new H7.g
            r3.<init>(r12, r0)
            java.lang.String r0 = r9.f17842R
            H7.g r5 = new H7.g
            r5.<init>(r11, r0)
            r0 = 3
            H7.g[] r0 = new H7.g[r0]
            r0[r15] = r2
            r2 = 1
            r0[r2] = r3
            r2 = 2
            r0[r2] = r5
            android.content.Intent r0 = V3.b.f(r9, r4, r0)
            r9.startActivity(r0)
            goto L_0x06e8
        L_0x04e5:
            java.lang.String r0 = r9.f17843S
            boolean r0 = kotlin.jvm.internal.k.a(r0, r3)
            if (r0 == 0) goto L_0x06e8
            M5.b r0 = r9.x()
            id.masook.masookpersonal.data.remote.models.User r0 = r0.i()
            if (r0 == 0) goto L_0x058e
            id.masook.masookpersonal.data.remote.models.Konfigurasi r0 = r0.getKonfigurasi()
            if (r0 == 0) goto L_0x058e
            boolean r0 = r0.isRadius()
            r2 = 1
            if (r0 != r2) goto L_0x058e
            java.lang.String r0 = r9.f17842R
            boolean r0 = kotlin.jvm.internal.k.a(r0, r14)
            if (r0 != 0) goto L_0x058e
            java.lang.String r0 = r9.f17842R
            boolean r0 = kotlin.jvm.internal.k.a(r0, r8)
            if (r0 != 0) goto L_0x058e
            java.lang.String r0 = r9.f17842R
            boolean r0 = kotlin.jvm.internal.k.a(r0, r7)
            if (r0 != 0) goto L_0x058e
            L5.h r0 = r9.f17840O     // Catch:{ Exception -> 0x052b }
            if (r0 == 0) goto L_0x052d
            java.lang.String r0 = r0.f3781g     // Catch:{ Exception -> 0x052b }
            if (r0 == 0) goto L_0x052d
            double r2 = java.lang.Double.parseDouble(r0)     // Catch:{ Exception -> 0x052b }
            r17 = r2
            goto L_0x052f
        L_0x052b:
            r0 = move-exception
            goto L_0x0581
        L_0x052d:
            r17 = 0
        L_0x052f:
            L5.h r0 = r9.f17840O     // Catch:{ Exception -> 0x052b }
            if (r0 == 0) goto L_0x053e
            java.lang.String r0 = r0.f3782h     // Catch:{ Exception -> 0x052b }
            if (r0 == 0) goto L_0x053e
            double r7 = java.lang.Double.parseDouble(r0)     // Catch:{ Exception -> 0x052b }
            r19 = r7
            goto L_0x0540
        L_0x053e:
            r19 = 0
        L_0x0540:
            W6.d r0 = r9.t()     // Catch:{ Exception -> 0x052b }
            double r2 = r0.f6268a     // Catch:{ Exception -> 0x052b }
            W6.d r0 = r9.t()     // Catch:{ Exception -> 0x052b }
            double r4 = r0.f6269b     // Catch:{ Exception -> 0x052b }
            double r6 = r9.f17839N     // Catch:{ Exception -> 0x052b }
            M5.b r27 = r9.x()     // Catch:{ Exception -> 0x052b }
            r21 = r2
            r23 = r4
            r25 = r6
            boolean r0 = a.C0252a.B(r17, r19, r21, r23, r25, r27)     // Catch:{ Exception -> 0x052b }
            if (r0 == 0) goto L_0x0577
            g6.s r0 = r9.f17828C     // Catch:{ Exception -> 0x052b }
            if (r0 == 0) goto L_0x0572
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r0 = r0.f16723a     // Catch:{ Exception -> 0x052b }
            r0.f()     // Catch:{ Exception -> 0x052b }
            java.lang.String r0 = r9.f17842R     // Catch:{ Exception -> 0x052b }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x052b }
            r9.A(r0)     // Catch:{ Exception -> 0x052b }
            goto L_0x06e8
        L_0x0572:
            kotlin.jvm.internal.k.m(r13)     // Catch:{ Exception -> 0x052b }
            r0 = 0
            throw r0     // Catch:{ Exception -> 0x052b }
        L_0x0577:
            R6.j r0 = new R6.j     // Catch:{ Exception -> 0x052b }
            r0.<init>()     // Catch:{ Exception -> 0x052b }
            W6.a.s(r9, r0)     // Catch:{ Exception -> 0x052b }
            goto L_0x06e8
        L_0x0581:
            R6.j r2 = new R6.j
            r2.<init>()
            W6.a.s(r9, r2)
            r0.printStackTrace()
            goto L_0x06e8
        L_0x058e:
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x05a2
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r0 = r0.f16723a
            r0.f()
            java.lang.String r0 = r9.f17842R
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r9.A(r0)
            goto L_0x06e8
        L_0x05a2:
            kotlin.jvm.internal.k.m(r13)
            r0 = 0
            throw r0
        L_0x05a7:
            java.lang.String r2 = r9.f17843S
            boolean r2 = kotlin.jvm.internal.k.a(r2, r3)
            if (r2 == 0) goto L_0x0669
            M5.b r0 = r9.x()
            id.masook.masookpersonal.data.remote.models.User r0 = r0.i()
            if (r0 == 0) goto L_0x0650
            id.masook.masookpersonal.data.remote.models.Konfigurasi r0 = r0.getKonfigurasi()
            if (r0 == 0) goto L_0x0650
            boolean r0 = r0.isRadius()
            r2 = 1
            if (r0 != r2) goto L_0x0650
            java.lang.String r0 = r9.f17842R
            boolean r0 = kotlin.jvm.internal.k.a(r0, r14)
            if (r0 != 0) goto L_0x0650
            java.lang.String r0 = r9.f17842R
            boolean r0 = kotlin.jvm.internal.k.a(r0, r8)
            if (r0 != 0) goto L_0x0650
            java.lang.String r0 = r9.f17842R
            boolean r0 = kotlin.jvm.internal.k.a(r0, r7)
            if (r0 != 0) goto L_0x0650
            L5.h r0 = r9.f17840O     // Catch:{ Exception -> 0x05ed }
            if (r0 == 0) goto L_0x05ef
            java.lang.String r0 = r0.f3781g     // Catch:{ Exception -> 0x05ed }
            if (r0 == 0) goto L_0x05ef
            double r2 = java.lang.Double.parseDouble(r0)     // Catch:{ Exception -> 0x05ed }
            r17 = r2
            goto L_0x05f1
        L_0x05ed:
            r0 = move-exception
            goto L_0x0643
        L_0x05ef:
            r17 = 0
        L_0x05f1:
            L5.h r0 = r9.f17840O     // Catch:{ Exception -> 0x05ed }
            if (r0 == 0) goto L_0x0600
            java.lang.String r0 = r0.f3782h     // Catch:{ Exception -> 0x05ed }
            if (r0 == 0) goto L_0x0600
            double r7 = java.lang.Double.parseDouble(r0)     // Catch:{ Exception -> 0x05ed }
            r19 = r7
            goto L_0x0602
        L_0x0600:
            r19 = 0
        L_0x0602:
            W6.d r0 = r9.t()     // Catch:{ Exception -> 0x05ed }
            double r2 = r0.f6268a     // Catch:{ Exception -> 0x05ed }
            W6.d r0 = r9.t()     // Catch:{ Exception -> 0x05ed }
            double r4 = r0.f6269b     // Catch:{ Exception -> 0x05ed }
            double r6 = r9.f17839N     // Catch:{ Exception -> 0x05ed }
            M5.b r27 = r9.x()     // Catch:{ Exception -> 0x05ed }
            r21 = r2
            r23 = r4
            r25 = r6
            boolean r0 = a.C0252a.B(r17, r19, r21, r23, r25, r27)     // Catch:{ Exception -> 0x05ed }
            if (r0 == 0) goto L_0x0639
            g6.s r0 = r9.f17828C     // Catch:{ Exception -> 0x05ed }
            if (r0 == 0) goto L_0x0634
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r0 = r0.f16723a     // Catch:{ Exception -> 0x05ed }
            r0.f()     // Catch:{ Exception -> 0x05ed }
            java.lang.String r0 = r9.f17842R     // Catch:{ Exception -> 0x05ed }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ Exception -> 0x05ed }
            r9.A(r0)     // Catch:{ Exception -> 0x05ed }
            goto L_0x06e8
        L_0x0634:
            kotlin.jvm.internal.k.m(r13)     // Catch:{ Exception -> 0x05ed }
            r0 = 0
            throw r0     // Catch:{ Exception -> 0x05ed }
        L_0x0639:
            R6.j r0 = new R6.j     // Catch:{ Exception -> 0x05ed }
            r0.<init>()     // Catch:{ Exception -> 0x05ed }
            W6.a.s(r9, r0)     // Catch:{ Exception -> 0x05ed }
            goto L_0x06e8
        L_0x0643:
            R6.j r2 = new R6.j
            r2.<init>()
            W6.a.s(r9, r2)
            r0.printStackTrace()
            goto L_0x06e8
        L_0x0650:
            g6.s r0 = r9.f17828C
            if (r0 == 0) goto L_0x0664
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r0 = r0.f16723a
            r0.f()
            java.lang.String r0 = r9.f17842R
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r9.A(r0)
            goto L_0x06e8
        L_0x0664:
            kotlin.jvm.internal.k.m(r13)
            r0 = 0
            throw r0
        L_0x0669:
            M5.b r2 = r9.x()
            id.masook.masookpersonal.data.remote.models.User r2 = r2.i()
            if (r2 == 0) goto L_0x06aa
            id.masook.masookpersonal.data.remote.models.Konfigurasi r2 = r2.getKonfigurasi()
            if (r2 == 0) goto L_0x06aa
            boolean r2 = r2.isRadius()
            r3 = 1
            if (r2 != r3) goto L_0x06aa
            java.lang.String r2 = r9.f17842R
            boolean r2 = kotlin.jvm.internal.k.a(r2, r14)
            if (r2 != 0) goto L_0x06aa
            java.lang.String r2 = r9.f17842R
            boolean r2 = kotlin.jvm.internal.k.a(r2, r8)
            if (r2 != 0) goto L_0x06aa
            java.lang.String r2 = r9.f17842R
            boolean r2 = kotlin.jvm.internal.k.a(r2, r7)
            if (r2 != 0) goto L_0x06aa
            r9.z()     // Catch:{ Exception -> 0x069c }
            goto L_0x06e8
        L_0x069c:
            r0 = move-exception
            r2 = r0
            R6.j r0 = new R6.j
            r0.<init>()
            W6.a.s(r9, r0)
            r2.printStackTrace()
            goto L_0x06e8
        L_0x06aa:
            M5.b r2 = r9.x()
            N5.b r3 = new N5.b
            java.lang.String r7 = r9.f17842R
            if (r7 != 0) goto L_0x06b5
            r7 = r0
        L_0x06b5:
            r3.<init>(r7, r0, r15)
            r2.q(r3)
            java.lang.String r0 = r5.getSimpleName()
            H7.g r2 = new H7.g
            r2.<init>(r6, r0)
            boolean r0 = r9.f17837L
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            H7.g r3 = new H7.g
            r3.<init>(r12, r0)
            java.lang.String r0 = r9.f17842R
            H7.g r5 = new H7.g
            r5.<init>(r11, r0)
            r0 = 3
            H7.g[] r0 = new H7.g[r0]
            r0[r15] = r2
            r2 = 1
            r0[r2] = r3
            r2 = 2
            r0[r2] = r5
            android.content.Intent r0 = V3.b.f(r9, r4, r0)
            r9.startActivity(r0)
        L_0x06e8:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: M6.d.invoke(java.lang.Object):java.lang.Object");
    }
}
