package g6;

import N5.c;
import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

public final class E extends C0980D {
    public static final SparseIntArray x;

    /* renamed from: w  reason: collision with root package name */
    public long f16373w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(R.id.infoJadwalTitle, 2);
        sparseIntArray.put(R.id.imgAlertWarningKuesioner, 3);
        sparseIntArray.put(R.id.tvInfoJadwal, 4);
        sparseIntArray.put(R.id.cl_info_jadwal_masuk, 5);
        sparseIntArray.put(R.id.info_jam_masuk, 6);
        sparseIntArray.put(R.id.info_jadwal_masuk_desc, 7);
        sparseIntArray.put(R.id.info_card_presensi_datang, 8);
        sparseIntArray.put(R.id.iv_info_jam_masuk, 9);
        sparseIntArray.put(R.id.img_alert_masuk, 10);
        sparseIntArray.put(R.id.cl_info_jadwal_istirahat, 11);
        sparseIntArray.put(R.id.info_jadwal_istirahat_desc, 12);
        sparseIntArray.put(R.id.info_jam_istirahat, 13);
        sparseIntArray.put(R.id.info_jam_istirahat_kjenis2, 14);
        sparseIntArray.put(R.id.img_alert_istirahat_mulai, 15);
        sparseIntArray.put(R.id.info_card_awal_istirahat, 16);
        sparseIntArray.put(R.id.iv_info_jam_istirahat, 17);
        sparseIntArray.put(R.id.cl_info_jadwal_kembali_istirahat, 18);
        sparseIntArray.put(R.id.info_jadwal_kembali_istirahat_desc, 19);
        sparseIntArray.put(R.id.info_jam_kembali_istirahat, 20);
        sparseIntArray.put(R.id.img_alert_istirahat_selesai, 21);
        sparseIntArray.put(R.id.info_card_akhir_istirahat, 22);
        sparseIntArray.put(R.id.iv_info_jam_kembali_istirahat, 23);
        sparseIntArray.put(R.id.cl_info_jadwal_pulang, 24);
        sparseIntArray.put(R.id.info_jadwal_pulang_desc, 25);
        sparseIntArray.put(R.id.info_jam_pulang, 26);
        sparseIntArray.put(R.id.img_alert_pulang, 27);
        sparseIntArray.put(R.id.info_card_presensi_pulang, 28);
        sparseIntArray.put(R.id.iv_info_jam_pulang, 29);
    }

    public final void A() {
        synchronized (this) {
            this.f16373w = 2;
        }
        D();
    }

    public final void G(c cVar) {
        this.f16370v = cVar;
        synchronized (this) {
            this.f16373w |= 1;
        }
        o();
        D();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:150:0x04a6, code lost:
        if (r40.intValue() != 3) goto L_0x04a8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0598  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x05cf  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x05e1  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0652  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0662  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x068b  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0697  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x0706  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x0716  */
    /* JADX WARNING: Removed duplicated region for block: B:205:0x072a  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0795  */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x07c6  */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x07d4  */
    /* JADX WARNING: Removed duplicated region for block: B:241:0x0843  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x086d  */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x08dc  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x08e9  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x08f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v() {
        /*
            r52 = this;
            r1 = r52
            monitor-enter(r52)
            long r2 = r1.f16373w     // Catch:{ all -> 0x09f6 }
            r4 = 0
            r1.f16373w = r4     // Catch:{ all -> 0x09f6 }
            monitor-exit(r52)     // Catch:{ all -> 0x09f6 }
            N5.c r0 = r1.f16370v
            r6 = 3
            long r2 = r2 & r6
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L_0x09f5
            androidx.appcompat.widget.LinearLayoutCompat r2 = r1.f16368t
            java.lang.String r3 = "view"
            kotlin.jvm.internal.k.f(r2, r3)
            if (r0 == 0) goto L_0x0021
            L5.f r4 = r0.a()
            goto L_0x0022
        L_0x0021:
            r4 = 0
        L_0x0022:
            android.content.Context r5 = r2.getContext()
            r6 = 2131231032(0x7f080138, float:1.8078134E38)
            android.view.View r6 = r2.findViewById(r6)
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r7 = 2131231344(0x7f080270, float:1.8078766E38)
            android.view.View r7 = r6.findViewById(r7)
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r8 = 2131231376(0x7f080290, float:1.8078831E38)
            android.view.View r8 = r6.findViewById(r8)
            android.widget.TextView r8 = (android.widget.TextView) r8
            r9 = 2131231372(0x7f08028c, float:1.8078823E38)
            android.view.View r9 = r6.findViewById(r9)
            android.widget.TextView r9 = (android.widget.TextView) r9
            r10 = 2131231381(0x7f080295, float:1.8078841E38)
            android.view.View r10 = r6.findViewById(r10)
            android.widget.TextView r10 = (android.widget.TextView) r10
            r11 = 2131231438(0x7f0802ce, float:1.8078957E38)
            android.view.View r11 = r6.findViewById(r11)
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            r12 = 2131231030(0x7f080136, float:1.807813E38)
            android.view.View r12 = r2.findViewById(r12)
            androidx.constraintlayout.widget.ConstraintLayout r12 = (androidx.constraintlayout.widget.ConstraintLayout) r12
            r13 = 2131231342(0x7f08026e, float:1.8078762E38)
            android.view.View r13 = r12.findViewById(r13)
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            r14 = 2131231374(0x7f08028e, float:1.8078827E38)
            android.view.View r14 = r12.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r15 = 2131231378(0x7f080292, float:1.8078835E38)
            android.view.View r15 = r12.findViewById(r15)
            android.widget.TextView r15 = (android.widget.TextView) r15
            r3 = 2131231379(0x7f080293, float:1.8078837E38)
            android.view.View r3 = r12.findViewById(r3)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r16 = r13
            r13 = 2131231436(0x7f0802cc, float:1.8078953E38)
            android.view.View r13 = r12.findViewById(r13)
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            r17 = r13
            r13 = 2131231371(0x7f08028b, float:1.8078821E38)
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r18 = r3
            r3 = 2131231031(0x7f080137, float:1.8078132E38)
            android.view.View r3 = r2.findViewById(r3)
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r19 = r15
            r15 = 2131231343(0x7f08026f, float:1.8078764E38)
            android.view.View r15 = r3.findViewById(r15)
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            r20 = r15
            r15 = 2131231375(0x7f08028f, float:1.807883E38)
            android.view.View r15 = r3.findViewById(r15)
            android.widget.TextView r15 = (android.widget.TextView) r15
            r21 = r15
            r15 = 2131231380(0x7f080294, float:1.807884E38)
            android.view.View r15 = r3.findViewById(r15)
            android.widget.TextView r15 = (android.widget.TextView) r15
            r22 = r15
            r15 = 2131231437(0x7f0802cd, float:1.8078955E38)
            android.view.View r15 = r3.findViewById(r15)
            android.widget.ImageView r15 = (android.widget.ImageView) r15
            r23 = r15
            r15 = 2131231370(0x7f08028a, float:1.807882E38)
            android.view.View r15 = r3.findViewById(r15)
            android.widget.TextView r15 = (android.widget.TextView) r15
            r24 = r14
            r14 = 2131231033(0x7f080139, float:1.8078136E38)
            android.view.View r14 = r2.findViewById(r14)
            androidx.constraintlayout.widget.ConstraintLayout r14 = (androidx.constraintlayout.widget.ConstraintLayout) r14
            r25 = r2
            r2 = 2131231377(0x7f080291, float:1.8078833E38)
            android.view.View r2 = r14.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r26 = r2
            r2 = 2131231345(0x7f080271, float:1.8078768E38)
            android.view.View r2 = r14.findViewById(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r27 = r2
            r2 = 2131231382(0x7f080296, float:1.8078843E38)
            android.view.View r2 = r14.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r28 = r2
            r2 = 2131231439(0x7f0802cf, float:1.807896E38)
            android.view.View r2 = r14.findViewById(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r29 = r2
            r2 = 2131231373(0x7f08028d, float:1.8078825E38)
            android.view.View r2 = r14.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r30 = r2
            if (r4 == 0) goto L_0x09a3
            java.lang.Integer r2 = r4.f3741G
            if (r2 != 0) goto L_0x0133
        L_0x012b:
            r41 = r0
            r0 = r25
            r2 = 8
            goto L_0x099f
        L_0x0133:
            int r2 = r2.intValue()
            if (r2 != 0) goto L_0x012b
            java.lang.String r2 = "00:00:00"
            java.lang.String r31 = "Presensi Masuk : -- : <b>--</b>"
            r32 = r15
            java.lang.String r15 = "JADWAL MASUK ("
            r33 = r13
            java.lang.String r13 = ")"
            r34 = r14
            java.lang.String r14 = " - "
            r35 = r3
            java.lang.Integer r3 = r4.f3740F
            r36 = r12
            java.lang.String r12 = r4.f3750i
            r37 = r6
            java.lang.String r6 = r4.f3746e
            r38 = r2
            java.lang.String r2 = r4.f3755o
            r39 = r4
            if (r3 != 0) goto L_0x0169
            r41 = r0
            r40 = r3
        L_0x0161:
            r3 = r34
            r4 = r37
            r0 = r38
            goto L_0x031f
        L_0x0169:
            int r4 = r3.intValue()
            r40 = r3
            r3 = 1
            if (r4 != r3) goto L_0x031b
            kotlin.jvm.internal.k.c(r5)
            kotlin.jvm.internal.k.c(r8)
            kotlin.jvm.internal.k.c(r10)
            kotlin.jvm.internal.k.c(r9)
            kotlin.jvm.internal.k.c(r11)
            N5.e r3 = r0.c()
            kotlin.jvm.internal.k.c(r7)
            int r4 = r0.b()
            r41 = r0
            org.joda.time.LocalTime r0 = new org.joda.time.LocalTime
            r0.<init>()
            if (r2 == 0) goto L_0x01a1
            int r16 = r2.length()
            if (r16 != 0) goto L_0x019c
            goto L_0x01a1
        L_0x019c:
            org.joda.time.LocalTime r2 = org.joda.time.LocalTime.n(r2)
            goto L_0x01a2
        L_0x01a1:
            r2 = 0
        L_0x01a2:
            org.joda.time.LocalTime.n(r6)
            if (r12 == 0) goto L_0x01b1
            int r16 = r12.length()
            if (r16 != 0) goto L_0x01ae
            goto L_0x01b1
        L_0x01ae:
            org.joda.time.LocalTime.n(r12)
        L_0x01b1:
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r6 = W6.e.l(r6)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            java.lang.String r12 = W6.e.l(r12)
            java.lang.String r6 = kotlin.jvm.internal.j.g(r6, r14, r12)
            r12 = 4
            if (r4 != r12) goto L_0x01dd
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r14 = "JADWAL PRESENSI ("
            r12.<init>(r14)
            r12.append(r6)
            r12.append(r13)
            java.lang.String r6 = r12.toString()
            r10.setText(r6)
            goto L_0x01ef
        L_0x01dd:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r15)
            r12.append(r6)
            r12.append(r13)
            java.lang.String r6 = r12.toString()
            r10.setText(r6)
        L_0x01ef:
            boolean r0 = r0.g(r2)
            java.lang.String r2 = "Presensi Anda : -- : <b>--</b>"
            if (r0 == 0) goto L_0x02be
            r0 = 2131165509(0x7f070145, float:1.7945237E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r5, r0)
            r11.setImageDrawable(r0)
            java.lang.String r0 = r3.a()
            r6 = r38
            boolean r0 = kotlin.jvm.internal.k.a(r0, r6)
            if (r0 != 0) goto L_0x02ac
            r0 = 2131165393(0x7f0700d1, float:1.7945002E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r5, r0)
            r6 = r37
            r6.setBackground(r0)
            boolean r0 = r3.f()
            if (r0 == 0) goto L_0x023e
            r0 = 2131165355(0x7f0700ab, float:1.7944925E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r5, r0)
            r9.setBackground(r0)
            r0 = 2131821133(0x7f11024d, float:1.9275E38)
            java.lang.String r0 = r5.getString(r0)
            r9.setText(r0)
            r0 = 2131034173(0x7f05003d, float:1.7678856E38)
            int r0 = K.e.c(r5, r0)
            r9.setTextColor(r0)
            goto L_0x025c
        L_0x023e:
            r0 = 2131165397(0x7f0700d5, float:1.794501E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r5, r0)
            r9.setBackground(r0)
            r0 = 2131820922(0x7f11017a, float:1.9274573E38)
            java.lang.String r0 = r5.getString(r0)
            r9.setText(r0)
            r0 = 2131034188(0x7f05004c, float:1.7678886E38)
            int r0 = K.e.c(r5, r0)
            r9.setTextColor(r0)
        L_0x025c:
            android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.<init>(r2)
            java.lang.String r0 = "</b>"
            r2 = 4
            if (r4 != r2) goto L_0x0286
            java.lang.String r2 = r3.a()
            java.lang.String r2 = W6.e.l(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "Presensi Anda : <b>"
            r3.<init>(r7)
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            goto L_0x02a3
        L_0x0286:
            java.lang.String r2 = r3.a()
            java.lang.String r2 = W6.e.l(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "Presensi Masuk : <b>"
            r3.<init>(r7)
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
        L_0x02a3:
            android.text.SpannableString r2 = new android.text.SpannableString
            r2.<init>(r0)
            r8.setText(r2)
            goto L_0x02f1
        L_0x02ac:
            r6 = r37
            r0 = 4
            if (r4 != r0) goto L_0x02b6
            android.text.Spanned r2 = android.text.Html.fromHtml(r2)
            goto L_0x02ba
        L_0x02b6:
            android.text.Spanned r2 = android.text.Html.fromHtml(r31)
        L_0x02ba:
            r8.setText(r2)
            goto L_0x02f1
        L_0x02be:
            r6 = r37
            r0 = 4
            r3 = 0
            r7.setVisibility(r3)
            if (r4 != r0) goto L_0x02cc
            android.text.Spanned r0 = android.text.Html.fromHtml(r2)
            goto L_0x02d0
        L_0x02cc:
            android.text.Spanned r0 = android.text.Html.fromHtml(r31)
        L_0x02d0:
            r8.setText(r0)
            r0 = 2131165421(0x7f0700ed, float:1.7945059E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r5, r0)
            r6.setBackground(r0)
            r0 = 2131034167(0x7f050037, float:1.7678844E38)
            int r0 = K.e.c(r5, r0)
            r10.setTextColor(r0)
            r0 = 2131165510(0x7f070146, float:1.794524E38)
            android.graphics.drawable.Drawable r0 = K.e.e(r5, r0)
            r11.setImageDrawable(r0)
        L_0x02f1:
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2131100416(0x7f060300, float:1.7813213E38)
            int r0 = r0.getDimensionPixelSize(r2)
            r6.setPadding(r0, r0, r0, r0)
            r0 = r36
            r2 = 8
            r0.setVisibility(r2)
            r3 = r35
            r3.setVisibility(r2)
            r0 = r34
            r0.setVisibility(r2)
            r0 = 4
            if (r4 != r0) goto L_0x0316
            r9.setVisibility(r2)
        L_0x0316:
            r0 = r25
            r2 = 0
            goto L_0x099b
        L_0x031b:
            r41 = r0
            goto L_0x0161
        L_0x031f:
            kotlin.jvm.internal.k.c(r5)
            kotlin.jvm.internal.k.c(r8)
            kotlin.jvm.internal.k.c(r10)
            kotlin.jvm.internal.k.c(r9)
            kotlin.jvm.internal.k.c(r33)
            kotlin.jvm.internal.k.c(r32)
            kotlin.jvm.internal.k.c(r30)
            kotlin.jvm.internal.k.c(r11)
            kotlin.jvm.internal.k.c(r24)
            kotlin.jvm.internal.k.c(r19)
            kotlin.jvm.internal.k.c(r18)
            kotlin.jvm.internal.k.c(r17)
            kotlin.jvm.internal.k.c(r21)
            kotlin.jvm.internal.k.c(r22)
            kotlin.jvm.internal.k.c(r23)
            kotlin.jvm.internal.k.c(r26)
            kotlin.jvm.internal.k.c(r28)
            kotlin.jvm.internal.k.c(r29)
            N5.e r34 = r41.c()
            kotlin.jvm.internal.k.c(r7)
            kotlin.jvm.internal.k.c(r16)
            kotlin.jvm.internal.k.c(r20)
            kotlin.jvm.internal.k.c(r27)
            r37 = r3
            org.joda.time.LocalTime r3 = new org.joda.time.LocalTime
            r3.<init>()
            r38 = r8
            org.joda.time.LocalTime r8 = org.joda.time.LocalTime.n(r6)
            r42 = r9
            r9 = r39
            r39 = r11
            java.lang.String r11 = r9.f3747f
            org.joda.time.LocalTime r11 = org.joda.time.LocalTime.n(r11)
            r43 = r4
            org.joda.time.DateTimeFieldType r4 = org.joda.time.DateTimeFieldType.f21380r
            int r44 = r11.b(r4)
            int r4 = r8.b(r4)
            int r44 = r44 - r4
            r4 = 2
            r45 = r11
            int r11 = r44 / 2
            org.joda.time.LocalTime r8 = r8.o(r11)
            if (r12 == 0) goto L_0x03a1
            int r11 = r12.length()
            if (r11 != 0) goto L_0x039e
            goto L_0x03a1
        L_0x039e:
            org.joda.time.LocalTime.n(r12)
        L_0x03a1:
            java.lang.String r11 = r9.j
            if (r11 == 0) goto L_0x03b1
            int r11 = r11.length()
            if (r11 != 0) goto L_0x03ac
            goto L_0x03b1
        L_0x03ac:
            java.lang.String r11 = r9.j
            org.joda.time.LocalTime.n(r11)
        L_0x03b1:
            java.lang.String r11 = r9.f3759s
            if (r11 == 0) goto L_0x03c3
            boolean r11 = d8.l.N(r11)
            if (r11 == 0) goto L_0x03bc
            goto L_0x03c3
        L_0x03bc:
            java.lang.String r11 = r9.f3759s
            org.joda.time.LocalTime r11 = org.joda.time.LocalTime.n(r11)
            goto L_0x03c4
        L_0x03c3:
            r11 = 0
        L_0x03c4:
            java.lang.String r12 = r9.f3738D
            if (r12 == 0) goto L_0x03d4
            boolean r12 = d8.l.N(r12)
            if (r12 == 0) goto L_0x03cf
            goto L_0x03d4
        L_0x03cf:
            java.lang.String r12 = r9.f3738D
            org.joda.time.LocalTime.n(r12)
        L_0x03d4:
            java.lang.String r12 = r9.f3761u
            if (r12 == 0) goto L_0x03e6
            boolean r12 = d8.l.N(r12)
            if (r12 == 0) goto L_0x03df
            goto L_0x03e6
        L_0x03df:
            java.lang.String r12 = r9.f3761u
            org.joda.time.LocalTime r12 = org.joda.time.LocalTime.n(r12)
            goto L_0x03e7
        L_0x03e6:
            r12 = 0
        L_0x03e7:
            java.lang.String r4 = r9.f3760t
            if (r4 == 0) goto L_0x03fb
            boolean r4 = d8.l.N(r4)
            if (r4 == 0) goto L_0x03f2
            goto L_0x03fb
        L_0x03f2:
            java.lang.String r4 = r9.f3760t
            org.joda.time.LocalTime r4 = org.joda.time.LocalTime.n(r4)
            r46 = r8
            goto L_0x03fe
        L_0x03fb:
            r46 = r8
            r4 = 0
        L_0x03fe:
            java.lang.String r8 = r9.f3739E
            if (r8 == 0) goto L_0x040e
            boolean r8 = d8.l.N(r8)
            if (r8 == 0) goto L_0x0409
            goto L_0x040e
        L_0x0409:
            java.lang.String r8 = r9.f3739E
            org.joda.time.LocalTime.n(r8)
        L_0x040e:
            java.lang.String r8 = r9.f3762v
            if (r8 == 0) goto L_0x0422
            boolean r8 = d8.l.N(r8)
            if (r8 == 0) goto L_0x0419
            goto L_0x0422
        L_0x0419:
            java.lang.String r8 = r9.f3762v
            org.joda.time.LocalTime r8 = org.joda.time.LocalTime.n(r8)
            r47 = r8
            goto L_0x0424
        L_0x0422:
            r47 = 0
        L_0x0424:
            java.lang.String r8 = r9.f3748g
            if (r8 == 0) goto L_0x0438
            boolean r8 = d8.l.N(r8)
            if (r8 == 0) goto L_0x042f
            goto L_0x0438
        L_0x042f:
            java.lang.String r8 = r9.f3748g
            org.joda.time.LocalTime r8 = org.joda.time.LocalTime.n(r8)
            r48 = r4
            goto L_0x043c
        L_0x0438:
            r48 = r4
            r8 = r46
        L_0x043c:
            java.lang.String r4 = r9.f3749h
            if (r4 == 0) goto L_0x044e
            boolean r4 = d8.l.N(r4)
            if (r4 == 0) goto L_0x0447
            goto L_0x044e
        L_0x0447:
            java.lang.String r4 = r9.f3749h
            org.joda.time.LocalTime r4 = org.joda.time.LocalTime.n(r4)
            goto L_0x0450
        L_0x044e:
            r4 = r46
        L_0x0450:
            boolean r46 = r8.g(r4)
            if (r46 == 0) goto L_0x0457
            r4 = r8
        L_0x0457:
            if (r2 == 0) goto L_0x0467
            int r46 = r2.length()
            if (r46 != 0) goto L_0x0460
            goto L_0x0467
        L_0x0460:
            org.joda.time.LocalTime r2 = org.joda.time.LocalTime.n(r2)
            r46 = r5
            goto L_0x046a
        L_0x0467:
            r46 = r5
            r2 = 0
        L_0x046a:
            java.lang.String r5 = r9.f3756p
            if (r5 == 0) goto L_0x0478
            int r49 = r5.length()
            if (r49 != 0) goto L_0x0475
            goto L_0x0478
        L_0x0475:
            org.joda.time.LocalTime.n(r5)
        L_0x0478:
            r49 = r7
            java.lang.String r7 = r9.f3757q
            if (r7 == 0) goto L_0x048a
            int r7 = r7.length()
            if (r7 != 0) goto L_0x0485
            goto L_0x048a
        L_0x0485:
            java.lang.String r7 = r9.f3757q
            org.joda.time.LocalTime.n(r7)
        L_0x048a:
            java.lang.String r7 = r9.f3758r
            if (r7 == 0) goto L_0x0498
            int r50 = r7.length()
            if (r50 != 0) goto L_0x0495
            goto L_0x0498
        L_0x0495:
            org.joda.time.LocalTime.n(r7)
        L_0x0498:
            r50 = r0
            if (r40 != 0) goto L_0x049f
            r51 = r2
            goto L_0x04a8
        L_0x049f:
            int r0 = r40.intValue()
            r51 = r2
            r2 = 3
            if (r0 == r2) goto L_0x04b2
        L_0x04a8:
            if (r40 != 0) goto L_0x04ab
            goto L_0x04b5
        L_0x04ab:
            int r0 = r40.intValue()
            r2 = 5
            if (r0 != r2) goto L_0x04b5
        L_0x04b2:
            r4 = r19
            goto L_0x04d8
        L_0x04b5:
            java.lang.String r0 = r8.p()
            java.lang.String r2 = r4.p()
            java.lang.String r0 = kotlin.jvm.internal.j.g(r0, r14, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "JADWAL ISTIRAHAT ("
            r2.<init>(r4)
            r2.append(r0)
            r2.append(r13)
            java.lang.String r2 = r2.toString()
            r4 = r19
            r4.setText(r2)
            goto L_0x0500
        L_0x04d8:
            if (r11 == 0) goto L_0x04df
            java.lang.String r0 = r11.p()
            goto L_0x04e0
        L_0x04df:
            r0 = 0
        L_0x04e0:
            if (r12 == 0) goto L_0x04e7
            java.lang.String r2 = r12.p()
            goto L_0x04e8
        L_0x04e7:
            r2 = 0
        L_0x04e8:
            java.lang.String r0 = kotlin.jvm.internal.j.g(r0, r14, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r12 = "JADWAL AWAL ISTIRAHAT ("
            r2.<init>(r12)
            r2.append(r0)
            r2.append(r13)
            java.lang.String r2 = r2.toString()
            r4.setText(r2)
        L_0x0500:
            if (r40 != 0) goto L_0x0503
            goto L_0x0533
        L_0x0503:
            int r2 = r40.intValue()
            r12 = 2
            if (r2 != r12) goto L_0x0533
            r2 = r24
            r12 = 8
            r2.setVisibility(r12)
            r2 = r33
            r2.setVisibility(r12)
            r4.setVisibility(r12)
            r4 = r18
            r12 = 0
            r4.setVisibility(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "JADWAL ISTIRAHAT ("
            r12.<init>(r2)
            r12.append(r0)
            r12.append(r13)
            java.lang.String r0 = r12.toString()
            r4.setText(r0)
        L_0x0533:
            java.lang.String r0 = r9.f3747f
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r0 = W6.e.l(r0)
            java.lang.String r2 = java.lang.String.valueOf(r7)
            java.lang.String r2 = W6.e.l(r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "JADWAL PULANG ("
            r4.<init>(r7)
            r4.append(r0)
            r4.append(r14)
            r4.append(r2)
            r4.append(r13)
            java.lang.String r0 = r4.toString()
            r2 = r28
            r2.setText(r0)
            java.lang.String r0 = java.lang.String.valueOf(r6)
            java.lang.String r0 = W6.e.l(r0)
            java.lang.String r2 = java.lang.String.valueOf(r5)
            java.lang.String r2 = W6.e.l(r2)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r15)
            r4.append(r0)
            r4.append(r14)
            r4.append(r2)
            r4.append(r13)
            java.lang.String r0 = r4.toString()
            r10.setText(r0)
            android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.<init>(r2)
            r2 = r51
            boolean r0 = r3.g(r2)
            if (r0 == 0) goto L_0x05cf
            java.lang.String r0 = r34.a()
            r2 = r50
            boolean r0 = kotlin.jvm.internal.k.a(r0, r2)
            if (r0 == 0) goto L_0x05aa
            r7 = r49
            r0 = 0
            r7.setVisibility(r0)
        L_0x05aa:
            r0 = r46
            r4 = 2131165393(0x7f0700d1, float:1.7945002E38)
            android.graphics.drawable.Drawable r5 = K.e.e(r0, r4)
            r6 = r43
            r6.setBackground(r5)
            r4 = 2131034167(0x7f050037, float:1.7678844E38)
            int r4 = K.e.c(r0, r4)
            r10.setTextColor(r4)
            r4 = 2131165509(0x7f070145, float:1.7945237E38)
            android.graphics.drawable.Drawable r4 = K.e.e(r0, r4)
            r5 = r39
            r5.setImageDrawable(r4)
            goto L_0x05d5
        L_0x05cf:
            r6 = r43
            r0 = r46
            r2 = r50
        L_0x05d5:
            java.lang.String r4 = r34.a()
            boolean r4 = kotlin.jvm.internal.k.a(r4, r2)
            java.lang.String r5 = "</b>"
            if (r4 != 0) goto L_0x0652
            boolean r4 = r34.f()
            if (r4 == 0) goto L_0x0608
            r4 = 2131165355(0x7f0700ab, float:1.7944925E38)
            android.graphics.drawable.Drawable r7 = K.e.e(r0, r4)
            r9 = r42
            r9.setBackground(r7)
            r4 = 2131821133(0x7f11024d, float:1.9275E38)
            java.lang.String r7 = r0.getString(r4)
            r9.setText(r7)
            r4 = 2131034173(0x7f05003d, float:1.7678856E38)
            int r7 = K.e.c(r0, r4)
            r9.setTextColor(r7)
            goto L_0x0628
        L_0x0608:
            r9 = r42
            r4 = 2131165397(0x7f0700d5, float:1.794501E38)
            android.graphics.drawable.Drawable r7 = K.e.e(r0, r4)
            r9.setBackground(r7)
            r4 = 2131820922(0x7f11017a, float:1.9274573E38)
            java.lang.String r7 = r0.getString(r4)
            r9.setText(r7)
            r4 = 2131034188(0x7f05004c, float:1.7678886E38)
            int r7 = K.e.c(r0, r4)
            r9.setTextColor(r7)
        L_0x0628:
            java.lang.String r4 = r34.a()
            java.lang.String r4 = W6.e.l(r4)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "Presensi Masuk : <b>"
            r7.<init>(r9)
            r7.append(r4)
            r7.append(r5)
            java.lang.String r4 = r7.toString()
            android.text.Spanned r4 = android.text.Html.fromHtml(r4)
            android.text.SpannableString r7 = new android.text.SpannableString
            r7.<init>(r4)
            r4 = r38
            r4.setText(r7)
        L_0x064f:
            r4 = r45
            goto L_0x065c
        L_0x0652:
            r4 = r38
            android.text.Spanned r7 = android.text.Html.fromHtml(r31)
            r4.setText(r7)
            goto L_0x064f
        L_0x065c:
            boolean r4 = r3.g(r4)
            if (r4 == 0) goto L_0x068b
            java.lang.String r4 = r34.d()
            boolean r4 = kotlin.jvm.internal.k.a(r4, r2)
            if (r4 == 0) goto L_0x0672
            r4 = r27
            r7 = 0
            r4.setVisibility(r7)
        L_0x0672:
            r4 = 2131165393(0x7f0700d1, float:1.7945002E38)
            android.graphics.drawable.Drawable r7 = K.e.e(r0, r4)
            r4 = r37
            r4.setBackground(r7)
            r7 = 2131165511(0x7f070147, float:1.7945241E38)
            android.graphics.drawable.Drawable r7 = K.e.e(r0, r7)
            r9 = r29
            r9.setImageDrawable(r7)
            goto L_0x068d
        L_0x068b:
            r4 = r37
        L_0x068d:
            java.lang.String r7 = r34.d()
            boolean r7 = kotlin.jvm.internal.k.a(r7, r2)
            if (r7 != 0) goto L_0x0706
            boolean r7 = r34.g()
            if (r7 == 0) goto L_0x06be
            r7 = 2131165355(0x7f0700ab, float:1.7944925E38)
            android.graphics.drawable.Drawable r9 = K.e.e(r0, r7)
            r7 = r30
            r7.setBackground(r9)
            r9 = 2131821133(0x7f11024d, float:1.9275E38)
            java.lang.String r10 = r0.getString(r9)
            r7.setText(r10)
            r9 = 2131034173(0x7f05003d, float:1.7678856E38)
            int r10 = K.e.c(r0, r9)
            r7.setTextColor(r10)
            goto L_0x06de
        L_0x06be:
            r7 = r30
            r9 = 2131165397(0x7f0700d5, float:1.794501E38)
            android.graphics.drawable.Drawable r10 = K.e.e(r0, r9)
            r7.setBackground(r10)
            r9 = 2131821201(0x7f110291, float:1.9275138E38)
            java.lang.String r9 = r0.getString(r9)
            r7.setText(r9)
            r9 = 2131034188(0x7f05004c, float:1.7678886E38)
            int r10 = K.e.c(r0, r9)
            r7.setTextColor(r10)
        L_0x06de:
            java.lang.String r7 = r34.d()
            java.lang.String r7 = W6.e.l(r7)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Presensi Pulang : <b>"
            r9.<init>(r10)
            r9.append(r7)
            r9.append(r5)
            java.lang.String r7 = r9.toString()
            android.text.Spanned r7 = android.text.Html.fromHtml(r7)
            android.text.SpannableString r9 = new android.text.SpannableString
            r9.<init>(r7)
            r7 = r26
            r7.setText(r9)
            goto L_0x0711
        L_0x0706:
            r7 = r26
            java.lang.String r9 = "Presensi Pulang : -- : <b>--</b>"
            android.text.Spanned r9 = android.text.Html.fromHtml(r9)
            r7.setText(r9)
        L_0x0711:
            r7 = 2131165590(0x7f070196, float:1.7945401E38)
            if (r40 != 0) goto L_0x071d
        L_0x0716:
            r8 = r16
            r10 = r17
            r12 = r36
            goto L_0x075b
        L_0x071d:
            int r9 = r40.intValue()
            r10 = 2
            if (r9 != r10) goto L_0x0716
            boolean r8 = r3.g(r8)
            if (r8 == 0) goto L_0x0716
            java.lang.String r8 = r34.b()
            java.lang.String r9 = "d00:00:00"
            boolean r8 = kotlin.jvm.internal.k.a(r8, r9)
            if (r8 == 0) goto L_0x0746
            int r8 = r40.intValue()
            if (r8 == r10) goto L_0x0746
            r8 = r16
            r9 = 0
            r8.setVisibility(r9)
        L_0x0742:
            r9 = 2131165393(0x7f0700d1, float:1.7945002E38)
            goto L_0x0749
        L_0x0746:
            r8 = r16
            goto L_0x0742
        L_0x0749:
            android.graphics.drawable.Drawable r10 = K.e.e(r0, r9)
            r12 = r36
            r12.setBackground(r10)
            android.graphics.drawable.Drawable r9 = K.e.e(r0, r7)
            r10 = r17
            r10.setImageDrawable(r9)
        L_0x075b:
            if (r40 != 0) goto L_0x075e
            goto L_0x0793
        L_0x075e:
            int r9 = r40.intValue()
            r15 = 3
            if (r9 != r15) goto L_0x0793
            if (r11 == 0) goto L_0x0793
            boolean r9 = r3.g(r11)
            if (r9 == 0) goto L_0x0793
            java.lang.String r9 = r34.b()
            boolean r9 = kotlin.jvm.internal.k.a(r9, r2)
            if (r9 == 0) goto L_0x0782
            int r9 = r40.intValue()
            r11 = 2
            if (r9 == r11) goto L_0x0782
            r9 = 0
            r8.setVisibility(r9)
        L_0x0782:
            r8 = 2131165393(0x7f0700d1, float:1.7945002E38)
            android.graphics.drawable.Drawable r9 = K.e.e(r0, r8)
            r12.setBackground(r9)
            android.graphics.drawable.Drawable r8 = K.e.e(r0, r7)
            r10.setImageDrawable(r8)
        L_0x0793:
            if (r48 == 0) goto L_0x07c6
            r8 = r48
            boolean r3 = r3.g(r8)
            if (r3 == 0) goto L_0x07c3
            java.lang.String r3 = r34.c()
            boolean r3 = kotlin.jvm.internal.k.a(r3, r2)
            if (r3 == 0) goto L_0x07ad
            r15 = r20
            r3 = 0
            r15.setVisibility(r3)
        L_0x07ad:
            r3 = 2131165393(0x7f0700d1, float:1.7945002E38)
            android.graphics.drawable.Drawable r3 = K.e.e(r0, r3)
            r9 = r35
            r9.setBackground(r3)
            android.graphics.drawable.Drawable r3 = K.e.e(r0, r7)
            r15 = r23
            r15.setImageDrawable(r3)
            goto L_0x07ca
        L_0x07c3:
            r9 = r35
            goto L_0x07ca
        L_0x07c6:
            r9 = r35
            r8 = r48
        L_0x07ca:
            java.lang.String r3 = r34.b()
            boolean r3 = kotlin.jvm.internal.k.a(r3, r2)
            if (r3 != 0) goto L_0x0843
            boolean r3 = r34.f()
            if (r3 == 0) goto L_0x07fb
            r3 = 2131165355(0x7f0700ab, float:1.7944925E38)
            android.graphics.drawable.Drawable r7 = K.e.e(r0, r3)
            r3 = r33
            r3.setBackground(r7)
            r7 = 2131821133(0x7f11024d, float:1.9275E38)
            java.lang.String r10 = r0.getString(r7)
            r3.setText(r10)
            r7 = 2131034173(0x7f05003d, float:1.7678856E38)
            int r10 = K.e.c(r0, r7)
            r3.setTextColor(r10)
            goto L_0x081b
        L_0x07fb:
            r3 = r33
            r7 = 2131165397(0x7f0700d5, float:1.794501E38)
            android.graphics.drawable.Drawable r10 = K.e.e(r0, r7)
            r3.setBackground(r10)
            r7 = 2131820922(0x7f11017a, float:1.9274573E38)
            java.lang.String r10 = r0.getString(r7)
            r3.setText(r10)
            r7 = 2131034188(0x7f05004c, float:1.7678886E38)
            int r10 = K.e.c(r0, r7)
            r3.setTextColor(r10)
        L_0x081b:
            java.lang.String r3 = r34.b()
            java.lang.String r3 = W6.e.l(r3)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r10 = "Presensi Mulai Istirahat : <b>"
            r7.<init>(r10)
            r7.append(r3)
            r7.append(r5)
            java.lang.String r3 = r7.toString()
            android.text.Spanned r3 = android.text.Html.fromHtml(r3)
            android.text.SpannableString r7 = new android.text.SpannableString
            r7.<init>(r3)
            r3 = r24
            r3.setText(r7)
            goto L_0x084e
        L_0x0843:
            r3 = r24
            java.lang.String r7 = "Presensi Mulai Istirahat : -- : <b>--</b>"
            android.text.Spanned r7 = android.text.Html.fromHtml(r7)
            r3.setText(r7)
        L_0x084e:
            if (r40 != 0) goto L_0x0851
            goto L_0x0858
        L_0x0851:
            int r3 = r40.intValue()
            r7 = 4
            if (r3 == r7) goto L_0x0863
        L_0x0858:
            if (r40 != 0) goto L_0x085c
            goto L_0x08e7
        L_0x085c:
            int r3 = r40.intValue()
            r7 = 5
            if (r3 != r7) goto L_0x08e7
        L_0x0863:
            java.lang.String r3 = r34.c()
            boolean r2 = kotlin.jvm.internal.k.a(r3, r2)
            if (r2 != 0) goto L_0x08dc
            boolean r2 = r34.i()
            if (r2 == 0) goto L_0x0894
            r2 = 2131165355(0x7f0700ab, float:1.7944925E38)
            android.graphics.drawable.Drawable r2 = K.e.e(r0, r2)
            r15 = r32
            r15.setBackground(r2)
            r2 = 2131821133(0x7f11024d, float:1.9275E38)
            java.lang.String r2 = r0.getString(r2)
            r15.setText(r2)
            r2 = 2131034173(0x7f05003d, float:1.7678856E38)
            int r2 = K.e.c(r0, r2)
            r15.setTextColor(r2)
            goto L_0x08b4
        L_0x0894:
            r15 = r32
            r2 = 2131165397(0x7f0700d5, float:1.794501E38)
            android.graphics.drawable.Drawable r2 = K.e.e(r0, r2)
            r15.setBackground(r2)
            r2 = 2131820922(0x7f11017a, float:1.9274573E38)
            java.lang.String r2 = r0.getString(r2)
            r15.setText(r2)
            r2 = 2131034188(0x7f05004c, float:1.7678886E38)
            int r2 = K.e.c(r0, r2)
            r15.setTextColor(r2)
        L_0x08b4:
            java.lang.String r2 = r34.c()
            java.lang.String r2 = W6.e.l(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r7 = "Presensi Selesai Istirahat : <b>"
            r3.<init>(r7)
            r3.append(r2)
            r3.append(r5)
            java.lang.String r2 = r3.toString()
            android.text.Spanned r2 = android.text.Html.fromHtml(r2)
            android.text.SpannableString r3 = new android.text.SpannableString
            r3.<init>(r2)
            r15 = r21
            r15.setText(r3)
            goto L_0x08e7
        L_0x08dc:
            r15 = r21
            java.lang.String r2 = "Presensi Selesai Istirahat : -- : <b>--</b>"
            android.text.Spanned r2 = android.text.Html.fromHtml(r2)
            r15.setText(r2)
        L_0x08e7:
            if (r40 != 0) goto L_0x08ec
        L_0x08e9:
            r15 = r22
            goto L_0x0925
        L_0x08ec:
            int r2 = r40.intValue()
            r3 = 5
            if (r2 != r3) goto L_0x08e9
            r2 = 0
            r12.setVisibility(r2)
            r9.setVisibility(r2)
            if (r8 == 0) goto L_0x0901
            java.lang.String r2 = r8.p()
            goto L_0x0902
        L_0x0901:
            r2 = 0
        L_0x0902:
            if (r47 == 0) goto L_0x0909
            java.lang.String r3 = r47.p()
            goto L_0x090a
        L_0x0909:
            r3 = 0
        L_0x090a:
            java.lang.String r2 = kotlin.jvm.internal.j.g(r2, r14, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "JADWAL KEMBALI DARI ISTIRAHAT\n("
            r3.<init>(r5)
            r3.append(r2)
            r3.append(r13)
            java.lang.String r2 = r3.toString()
            r15 = r22
            r15.setText(r2)
            goto L_0x096a
        L_0x0925:
            if (r40 != 0) goto L_0x0929
        L_0x0927:
            r2 = 0
            goto L_0x0962
        L_0x0929:
            int r2 = r40.intValue()
            r3 = 4
            if (r2 != r3) goto L_0x0927
            r2 = 8
            r12.setVisibility(r2)
            r2 = 0
            r9.setVisibility(r2)
            if (r8 == 0) goto L_0x0940
            java.lang.String r2 = r8.p()
            goto L_0x0941
        L_0x0940:
            r2 = 0
        L_0x0941:
            if (r47 == 0) goto L_0x0948
            java.lang.String r3 = r47.p()
            goto L_0x0949
        L_0x0948:
            r3 = 0
        L_0x0949:
            java.lang.String r2 = kotlin.jvm.internal.j.g(r2, r14, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "JADWAL KEMBALI DARI ISTIRAHAT\n("
            r3.<init>(r5)
            r3.append(r2)
            r3.append(r13)
            java.lang.String r2 = r3.toString()
            r15.setText(r2)
            goto L_0x096a
        L_0x0962:
            r12.setVisibility(r2)
            r2 = 8
            r9.setVisibility(r2)
        L_0x096a:
            android.content.res.Resources r2 = r0.getResources()
            r3 = 2131100416(0x7f060300, float:1.7813213E38)
            int r2 = r2.getDimensionPixelSize(r3)
            r6.setPadding(r2, r2, r2, r2)
            android.content.res.Resources r2 = r0.getResources()
            int r2 = r2.getDimensionPixelSize(r3)
            r12.setPadding(r2, r2, r2, r2)
            android.content.res.Resources r2 = r0.getResources()
            int r2 = r2.getDimensionPixelSize(r3)
            r9.setPadding(r2, r2, r2, r2)
            android.content.res.Resources r0 = r0.getResources()
            int r0 = r0.getDimensionPixelSize(r3)
            r4.setPadding(r0, r0, r0, r0)
            goto L_0x0316
        L_0x099b:
            r0.setVisibility(r2)
            goto L_0x09ac
        L_0x099f:
            r0.setVisibility(r2)
            goto L_0x09ac
        L_0x09a3:
            r41 = r0
            r0 = r25
            r2 = 8
            r0.setVisibility(r2)
        L_0x09ac:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f16369u
            java.lang.String r2 = "view"
            kotlin.jvm.internal.k.f(r0, r2)
            if (r41 == 0) goto L_0x09ba
            L5.f r3 = r41.a()
            goto L_0x09bb
        L_0x09ba:
            r3 = 0
        L_0x09bb:
            if (r3 == 0) goto L_0x09ec
            java.lang.Integer r2 = r3.f3741G     // Catch:{ Exception -> 0x09de }
            if (r2 != 0) goto L_0x09c4
        L_0x09c1:
            r2 = 8
            goto L_0x09e8
        L_0x09c4:
            int r2 = r2.intValue()     // Catch:{ Exception -> 0x09de }
            if (r2 != 0) goto L_0x09c1
            java.lang.Integer r2 = r3.f3740F     // Catch:{ Exception -> 0x09de }
            if (r2 != 0) goto L_0x09cf
            goto L_0x09e0
        L_0x09cf:
            int r2 = r2.intValue()     // Catch:{ Exception -> 0x09de }
            r4 = 1
            if (r2 != r4) goto L_0x09e0
            int r2 = r41.b()     // Catch:{ Exception -> 0x09de }
            W6.a.o(r0, r3, r2)     // Catch:{ Exception -> 0x09de }
            goto L_0x09f5
        L_0x09de:
            r0 = move-exception
            goto L_0x09f2
        L_0x09e0:
            int r2 = r41.b()     // Catch:{ Exception -> 0x09de }
            W6.a.q(r0, r3, r2)     // Catch:{ Exception -> 0x09de }
            goto L_0x09f5
        L_0x09e8:
            r0.setVisibility(r2)     // Catch:{ Exception -> 0x09de }
            goto L_0x09f5
        L_0x09ec:
            r2 = 8
            r0.setVisibility(r2)     // Catch:{ Exception -> 0x09de }
            goto L_0x09f5
        L_0x09f2:
            r0.printStackTrace()
        L_0x09f5:
            return
        L_0x09f6:
            r0 = move-exception
            monitor-exit(r52)     // Catch:{ all -> 0x09f6 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.E.v():void");
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16373w != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
