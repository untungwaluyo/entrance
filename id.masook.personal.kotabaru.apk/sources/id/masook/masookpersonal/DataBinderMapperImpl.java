package id.masook.masookpersonal;

import android.util.SparseIntArray;
import android.view.View;
import d0.C0827a;
import d0.g;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;

public class DataBinderMapperImpl extends C0827a {

    /* renamed from: a  reason: collision with root package name */
    public static final SparseIntArray f17614a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(36);
        f17614a = sparseIntArray;
        sparseIntArray.put(R.layout.activity_buat_kata_sandi_baru, 1);
        sparseIntArray.put(R.layout.activity_enroll_user, 2);
        sparseIntArray.put(R.layout.activity_form_email_reset_password, 3);
        sparseIntArray.put(R.layout.activity_login, 4);
        sparseIntArray.put(R.layout.activity_manual_absensi, 5);
        sparseIntArray.put(R.layout.activity_preferensi, 6);
        sparseIntArray.put(R.layout.activity_scan_absen_user, 7);
        sparseIntArray.put(R.layout.activity_verifikasi_otp, 8);
        sparseIntArray.put(R.layout.calendar_day_layout, 9);
        sparseIntArray.put(R.layout.capture_2d_layout, 10);
        sparseIntArray.put(R.layout.content_info_jadwal, 11);
        sparseIntArray.put(R.layout.content_info_presensi_ditolak, 12);
        sparseIntArray.put(R.layout.fragment_cuti, 13);
        sparseIntArray.put(R.layout.fragment_dialog_filter_jenis_cuti, 14);
        sparseIntArray.put(R.layout.fragment_dialog_filter_status_cuti, 15);
        sparseIntArray.put(R.layout.fragment_dialog_filter_tanggal_cuti, 16);
        sparseIntArray.put(R.layout.fragment_dialog_kuesioner, 17);
        sparseIntArray.put(R.layout.fragment_history_aktivitas, 18);
        sparseIntArray.put(R.layout.fragment_home, 19);
        sparseIntArray.put(R.layout.fragment_info_layanan_gratis, 20);
        sparseIntArray.put(R.layout.fragment_info_status_lisensi, 21);
        sparseIntArray.put(R.layout.fragment_notif_sebelum_scan, 22);
        sparseIntArray.put(R.layout.fragment_notifikasi_enroll_2d, 23);
        sparseIntArray.put(R.layout.fragment_pilihan_tipe_presensi, 24);
        sparseIntArray.put(R.layout.fragment_success_enroll_2d, 25);
        sparseIntArray.put(R.layout.fragment_success_presensi_non_biometrik, 26);
        sparseIntArray.put(R.layout.item_aktivitas, 27);
        sparseIntArray.put(R.layout.item_filter_jenis_cuti, 28);
        sparseIntArray.put(R.layout.item_list_aktivitas_manual, 29);
        sparseIntArray.put(R.layout.item_list_kuesioners, 30);
        sparseIntArray.put(R.layout.item_pilihan_kuesioner, 31);
        sparseIntArray.put(R.layout.item_pilihan_tipe_presensi, 32);
        sparseIntArray.put(R.layout.item_presensi_ditolak, 33);
        sparseIntArray.put(R.layout.item_search_organisasi, 34);
        sparseIntArray.put(R.layout.item_upload_presensi_manual, 35);
        sparseIntArray.put(R.layout.item_upload_presensi_non_biometrik, 36);
    }

    public final List a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new id.jagr.mod.hanggar.DataBinderMapperImpl());
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v0, resolved type: g6.n} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: g6.o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v146, resolved type: g6.x} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: g6.y} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v368, resolved type: g6.T} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v20, resolved type: g6.U} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v49, resolved type: g6.k0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v24, resolved type: g6.l0} */
    /* JADX WARNING: type inference failed for: r0v128, types: [g6.u, d0.g] */
    /* JADX WARNING: type inference failed for: r0v152, types: [g6.z, d0.g, g6.A] */
    /* JADX WARNING: type inference failed for: r1v56, types: [g6.E, g6.D, java.lang.Object, d0.g] */
    /* JADX WARNING: type inference failed for: r0v222, types: [g6.G, g6.F, java.lang.Object, d0.g] */
    /* JADX WARNING: type inference failed for: r0v406, types: [g6.X, g6.W, d0.g] */
    /* JADX WARNING: type inference failed for: r0v506, types: [g6.j0, g6.i0, java.lang.Object, d0.g] */
    /* JADX WARNING: type inference failed for: r0v549, types: [g6.r0, d0.g] */
    /* JADX WARNING: type inference failed for: r0v588, types: [g6.z0, g6.y0, d0.g] */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x07f8, code lost:
        if (((android.widget.TextView) com.google.android.gms.internal.measurement.C0540e2.n(r0, id.masook.personal.kotabaru.R.id.legendText7)) != null) goto L_0x080f;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final d0.g b(android.view.View r35, int r36) {
        /*
            r34 = this;
            r15 = r35
            android.util.SparseIntArray r0 = f17614a
            r1 = r36
            int r0 = r0.get(r1)
            r14 = 0
            if (r0 <= 0) goto L_0x0030
            java.lang.Object r1 = r35.getTag()
            if (r1 == 0) goto L_0x0fc9
            r16 = 13
            r17 = 14
            r10 = 11
            r9 = 10
            r8 = 6
            r7 = 7
            r5 = 8
            r4 = 9
            r3 = 2
            r2 = 4
            r18 = 3
            r6 = 5
            r11 = -1
            r13 = 0
            r25 = 19
            r26 = 18
            switch(r0) {
                case 1: goto L_0x0f48;
                case 2: goto L_0x0f2d;
                case 3: goto L_0x0eb8;
                case 4: goto L_0x0e9d;
                case 5: goto L_0x0ddf;
                case 6: goto L_0x0d28;
                case 7: goto L_0x0ce4;
                case 8: goto L_0x0c61;
                case 9: goto L_0x0c27;
                case 10: goto L_0x0b9f;
                case 11: goto L_0x0abb;
                case 12: goto L_0x0a78;
                case 13: goto L_0x0a5d;
                case 14: goto L_0x09ee;
                case 15: goto L_0x0971;
                case 16: goto L_0x08d4;
                case 17: goto L_0x0864;
                case 18: goto L_0x0759;
                case 19: goto L_0x064f;
                case 20: goto L_0x05f6;
                case 21: goto L_0x0599;
                case 22: goto L_0x051d;
                case 23: goto L_0x04bd;
                case 24: goto L_0x0434;
                case 25: goto L_0x03f0;
                case 26: goto L_0x0367;
                case 27: goto L_0x030d;
                case 28: goto L_0x02bf;
                case 29: goto L_0x0290;
                case 30: goto L_0x0234;
                case 31: goto L_0x01de;
                case 32: goto L_0x0183;
                case 33: goto L_0x0169;
                case 34: goto L_0x011e;
                case 35: goto L_0x009c;
                case 36: goto L_0x0033;
                default: goto L_0x0030;
            }
        L_0x0030:
            r0 = r14
            goto L_0x0fd1
        L_0x0033:
            java.lang.String r0 = "layout/item_upload_presensi_non_biometrik_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0090
            g6.D0 r13 = new g6.D0
            android.util.SparseIntArray r0 = g6.D0.f16371z
            java.lang.Object[] r10 = d0.g.C(r15, r10, r14, r0)
            r0 = r10[r9]
            r9 = r0
            android.widget.TextView r9 = (android.widget.TextView) r9
            r0 = r10[r6]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r10[r8]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = r10[r4]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = r10[r18]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = r10[r7]
            r4 = r0
            android.widget.TextView r4 = (android.widget.TextView) r4
            r0 = r10[r2]
            r6 = r0
            android.widget.TextView r6 = (android.widget.TextView) r6
            r0 = r10[r5]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r10[r3]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = 1
            r0 = r10[r0]
            r7 = r0
            android.widget.TextView r7 = (android.widget.TextView) r7
            r1 = 0
            r0 = r13
            r2 = r35
            r3 = r9
            r5 = r6
            r6 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13.f16372y = r11
            r0 = 0
            r0 = r10[r0]
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r0.setTag(r14)
            android.widget.TextView r0 = r13.f16367w
            r0.setTag(r14)
            r13.F(r15)
            r13.A()
            return r13
        L_0x0090:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_upload_presensi_non_biometrik is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x009c:
            java.lang.String r0 = "layout/item_upload_presensi_manual_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0112
            g6.B0 r13 = new g6.B0
            android.util.SparseIntArray r0 = g6.B0.f16360D
            java.lang.Object[] r16 = d0.g.C(r15, r4, r14, r0)
            r0 = r16[r5]
            r4 = r0
            androidx.appcompat.widget.AppCompatButton r4 = (androidx.appcompat.widget.AppCompatButton) r4
            r0 = r16[r7]
            r5 = r0
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r0 = r16[r6]
            r6 = r0
            android.widget.TextView r6 = (android.widget.TextView) r6
            r0 = r16[r3]
            r7 = r0
            android.widget.TextView r7 = (android.widget.TextView) r7
            r0 = r16[r18]
            r9 = r0
            android.widget.TextView r9 = (android.widget.TextView) r9
            r0 = 1
            r0 = r16[r0]
            r10 = r0
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            r0 = r16[r2]
            r17 = r0
            android.widget.TextView r17 = (android.widget.TextView) r17
            r0 = r16[r8]
            r18 = r0
            android.view.View r18 = (android.view.View) r18
            r1 = 0
            r0 = r13
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r9
            r8 = r10
            r9 = r17
            r10 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r13.f16361C = r11
            r0 = 0
            r0 = r16[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0.setTag(r14)
            android.widget.TextView r0 = r13.f16349v
            r0.setTag(r14)
            android.widget.TextView r0 = r13.f16350w
            r0.setTag(r14)
            android.widget.TextView r0 = r13.x
            r0.setTag(r14)
            android.widget.ImageView r0 = r13.f16351y
            r0.setTag(r14)
            android.widget.TextView r0 = r13.f16352z
            r0.setTag(r14)
            r13.F(r15)
            r13.A()
            return r13
        L_0x0112:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_upload_presensi_manual is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x011e:
            java.lang.String r0 = "layout/item_search_organisasi_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x015d
            g6.z0 r0 = new g6.z0
            android.util.SparseIntArray r1 = g6.z0.f16792w
            java.lang.Object[] r1 = d0.g.C(r15, r6, r14, r1)
            r2 = r1[r2]
            android.view.View r2 = (android.view.View) r2
            r2 = r1[r18]
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            r2 = 1
            r2 = r1[r2]
            de.hdodenhof.circleimageview.CircleImageView r2 = (de.hdodenhof.circleimageview.CircleImageView) r2
            r3 = r1[r3]
            android.widget.TextView r3 = (android.widget.TextView) r3
            r0.<init>(r14, r15, r2, r3)
            r0.f16793v = r11
            r2 = 0
            r1 = r1[r2]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1.setTag(r14)
            de.hdodenhof.circleimageview.CircleImageView r1 = r0.f16788t
            r1.setTag(r14)
            android.widget.TextView r1 = r0.f16789u
            r1.setTag(r14)
            r0.F(r15)
            r0.A()
            return r0
        L_0x015d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_search_organisasi is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0169:
            java.lang.String r0 = "layout/item_presensi_ditolak_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0177
            g6.x0 r0 = new g6.x0
            r0.<init>(r15)
            return r0
        L_0x0177:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_presensi_ditolak is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0183:
            java.lang.String r0 = "layout/item_pilihan_tipe_presensi_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x01d2
            g6.w0 r7 = new g6.w0
            java.lang.Object[] r0 = d0.g.C(r15, r2, r14, r14)
            r1 = 0
            r1 = r0[r1]
            r4 = r1
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1 = 1
            r1 = r0[r1]
            r5 = r1
            androidx.appcompat.widget.AppCompatImageView r5 = (androidx.appcompat.widget.AppCompatImageView) r5
            r1 = r0[r18]
            r6 = r1
            android.widget.TextView r6 = (android.widget.TextView) r6
            r0 = r0[r3]
            r8 = r0
            android.widget.TextView r8 = (android.widget.TextView) r8
            r0 = r7
            r1 = r13
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f16769y = r11
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.f16765t
            r0.setTag(r14)
            androidx.appcompat.widget.AppCompatImageView r0 = r7.f16766u
            r0.setTag(r14)
            android.widget.TextView r0 = r7.f16767v
            r0.setTag(r14)
            android.widget.TextView r0 = r7.f16768w
            r0.setTag(r14)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r15.setTag(r0, r7)
            r7.A()
            return r7
        L_0x01d2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_pilihan_tipe_presensi is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x01de:
            java.lang.String r0 = "layout/item_pilihan_kuesioner_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0228
            g6.v0 r6 = new g6.v0
            android.util.SparseIntArray r0 = g6.v0.f16762y
            java.lang.Object[] r0 = d0.g.C(r15, r2, r14, r0)
            r1 = 1
            r1 = r0[r1]
            r4 = r1
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r1 = 0
            r1 = r0[r1]
            r5 = r1
            androidx.appcompat.widget.LinearLayoutCompat r5 = (androidx.appcompat.widget.LinearLayoutCompat) r5
            r1 = r0[r18]
            androidx.appcompat.widget.LinearLayoutCompat r1 = (androidx.appcompat.widget.LinearLayoutCompat) r1
            r0 = r0[r3]
            r7 = r0
            android.widget.TextView r7 = (android.widget.TextView) r7
            r0 = r6
            r1 = r13
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r6.x = r11
            android.widget.ImageView r0 = r6.f16748t
            r0.setTag(r14)
            androidx.appcompat.widget.LinearLayoutCompat r0 = r6.f16749u
            r0.setTag(r14)
            android.widget.TextView r0 = r6.f16750v
            r0.setTag(r14)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r15.setTag(r0, r6)
            r6.A()
            return r6
        L_0x0228:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_pilihan_kuesioner is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0234:
            java.lang.String r0 = "layout/item_list_kuesioners_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0284
            g6.t0 r9 = new g6.t0
            android.util.SparseIntArray r0 = g6.t0.f16744A
            java.lang.Object[] r0 = d0.g.C(r15, r8, r14, r0)
            r1 = 1
            r1 = r0[r1]
            r4 = r1
            com.mikhaellopez.circularprogressbar.CircularProgressBar r4 = (com.mikhaellopez.circularprogressbar.CircularProgressBar) r4
            r1 = 0
            r1 = r0[r1]
            r5 = r1
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1 = r0[r2]
            r7 = r1
            android.widget.TextView r7 = (android.widget.TextView) r7
            r1 = r0[r3]
            r8 = r1
            android.widget.TextView r8 = (android.widget.TextView) r8
            r1 = r0[r6]
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            r0 = r0[r18]
            r16 = r0
            android.widget.TextView r16 = (android.widget.TextView) r16
            r0 = r9
            r1 = r13
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r7
            r6 = r8
            r7 = r10
            r8 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f16745z = r11
            androidx.constraintlayout.widget.ConstraintLayout r0 = r9.f16740u
            r0.setTag(r14)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r15.setTag(r0, r9)
            r9.A()
            return r9
        L_0x0284:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_list_kuesioners is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0290:
            java.lang.String r0 = "layout/item_list_aktivitas_manual_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x02b3
            g6.r0 r0 = new g6.r0
            r1 = 1
            java.lang.Object[] r1 = d0.g.C(r15, r1, r14, r14)
            r2 = 0
            r0.<init>(r14, r15, r2)
            r0.f16722t = r11
            r1 = r1[r2]
            androidx.appcompat.widget.LinearLayoutCompat r1 = (androidx.appcompat.widget.LinearLayoutCompat) r1
            r1.setTag(r14)
            r0.F(r15)
            r0.A()
            return r0
        L_0x02b3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_list_aktivitas_manual is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x02bf:
            java.lang.String r0 = "layout/item_filter_jenis_cuti_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0301
            g6.p0 r6 = new g6.p0
            android.util.SparseIntArray r0 = g6.p0.f16689z
            java.lang.Object[] r0 = d0.g.C(r15, r2, r14, r0)
            r1 = r0[r3]
            r3 = r1
            androidx.appcompat.widget.AppCompatCheckBox r3 = (androidx.appcompat.widget.AppCompatCheckBox) r3
            r1 = 0
            r1 = r0[r1]
            r4 = r1
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1 = 1
            r1 = r0[r1]
            r5 = r1
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            r0 = r0[r18]
            android.view.View r0 = (android.view.View) r0
            r0 = r6
            r1 = r13
            r2 = r35
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f16690y = r11
            androidx.constraintlayout.widget.ConstraintLayout r0 = r6.f16677u
            r0.setTag(r14)
            androidx.appcompat.widget.AppCompatTextView r0 = r6.f16678v
            r0.setTag(r14)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r15.setTag(r0, r6)
            r6.A()
            return r6
        L_0x0301:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_filter_jenis_cuti is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x030d:
            java.lang.String r0 = "layout/item_aktivitas_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x035b
            g6.n0 r7 = new g6.n0
            android.util.SparseIntArray r0 = g6.n0.f16672z
            java.lang.Object[] r6 = d0.g.C(r15, r6, r14, r0)
            r0 = r6[r18]
            r4 = r0
            android.widget.TextView r4 = (android.widget.TextView) r4
            r0 = r6[r2]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r6[r3]
            r5 = r0
            android.widget.TextView r5 = (android.widget.TextView) r5
            r0 = 1
            r0 = r6[r0]
            r8 = r0
            android.widget.TextView r8 = (android.widget.TextView) r8
            r1 = 0
            r0 = r7
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r7.f16673y = r11
            android.widget.TextView r0 = r7.f16655t
            r0.setTag(r14)
            android.widget.TextView r0 = r7.f16656u
            r0.setTag(r14)
            r0 = 0
            r0 = r6[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0.setTag(r14)
            android.widget.TextView r0 = r7.f16657v
            r0.setTag(r14)
            r7.F(r15)
            r7.A()
            return r7
        L_0x035b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for item_aktivitas is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0367:
            java.lang.String r0 = "layout/fragment_success_presensi_non_biometrik_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03e4
            g6.l0 r1 = new g6.l0
            android.util.SparseIntArray r0 = g6.l0.f16641C
            r11 = 15
            java.lang.Object[] r0 = d0.g.C(r15, r11, r14, r0)
            r11 = 1
            r11 = r0[r11]
            androidx.appcompat.widget.AppCompatImageView r11 = (androidx.appcompat.widget.AppCompatImageView) r11
            r11 = r0[r16]
            androidx.appcompat.widget.AppCompatButton r11 = (androidx.appcompat.widget.AppCompatButton) r11
            r10 = r0[r10]
            androidx.appcompat.widget.AppCompatButton r10 = (androidx.appcompat.widget.AppCompatButton) r10
            r12 = r0[r17]
            androidx.appcompat.widget.AppCompatButton r12 = (androidx.appcompat.widget.AppCompatButton) r12
            r16 = 0
            r16 = r0[r16]
            androidx.constraintlayout.widget.ConstraintLayout r16 = (androidx.constraintlayout.widget.ConstraintLayout) r16
            r5 = r0[r5]
            r17 = r5
            androidx.constraintlayout.widget.ConstraintLayout r17 = (androidx.constraintlayout.widget.ConstraintLayout) r17
            r3 = r0[r3]
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r3 = r0[r18]
            androidx.appcompat.widget.AppCompatImageView r3 = (androidx.appcompat.widget.AppCompatImageView) r3
            r3 = r0[r4]
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r2 = r0[r2]
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            r2 = 12
            r2 = r0[r2]
            r18 = r2
            androidx.appcompat.widget.LinearLayoutCompat r18 = (androidx.appcompat.widget.LinearLayoutCompat) r18
            r2 = r0[r9]
            r9 = r2
            android.widget.TextView r9 = (android.widget.TextView) r9
            r2 = r0[r8]
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2 = r0[r6]
            android.widget.TextView r2 = (android.widget.TextView) r2
            r0 = r0[r7]
            android.view.View r0 = (android.view.View) r0
            r0 = r1
            r8 = r1
            r1 = r13
            r2 = r35
            r3 = r11
            r4 = r10
            r5 = r12
            r6 = r16
            r7 = r17
            r10 = r8
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = -1
            r10.f16642B = r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r10.f16636w
            r0.setTag(r14)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r15.setTag(r0, r10)
            r10.A()
            return r10
        L_0x03e4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_success_presensi_non_biometrik is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x03f0:
            java.lang.String r0 = "layout/fragment_success_enroll_2d_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0428
            g6.j0 r0 = new g6.j0
            android.util.SparseIntArray r1 = g6.j0.x
            java.lang.Object[] r1 = d0.g.C(r15, r2, r14, r1)
            r2 = r1[r18]
            androidx.appcompat.widget.AppCompatButton r2 = (androidx.appcompat.widget.AppCompatButton) r2
            r4 = 0
            r4 = r1[r4]
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r5 = 1
            r5 = r1[r5]
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r1 = r1[r3]
            android.widget.TextView r1 = (android.widget.TextView) r1
            r0.<init>(r13, r15, r2, r4)
            r1 = -1
            r0.f16624w = r1
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f16606u
            r1.setTag(r14)
            r1 = 2131231091(0x7f080173, float:1.8078253E38)
            r15.setTag(r1, r0)
            r0.A()
            return r0
        L_0x0428:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_success_enroll_2d is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0434:
            java.lang.String r0 = "layout/fragment_pilihan_tipe_presensi_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x04b1
            g6.h0 r11 = new g6.h0
            android.util.SparseIntArray r0 = g6.h0.f16600A
            r13 = 17
            java.lang.Object[] r12 = d0.g.C(r15, r13, r14, r0)
            r0 = 15
            r0 = r12[r0]
            androidx.appcompat.widget.AppCompatButton r0 = (androidx.appcompat.widget.AppCompatButton) r0
            r0 = 16
            r0 = r12[r0]
            androidx.appcompat.widget.AppCompatButton r0 = (androidx.appcompat.widget.AppCompatButton) r0
            r0 = 1
            r0 = r12[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r12[r10]
            r10 = r0
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            r0 = r12[r5]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r12[r3]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r12[r6]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r12[r2]
            r5 = r0
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r20 = 12
            r0 = r12[r20]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = r12[r4]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = r12[r18]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = r12[r17]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0 = r12[r7]
            r6 = r0
            androidx.appcompat.widget.LinearLayoutCompat r6 = (androidx.appcompat.widget.LinearLayoutCompat) r6
            r0 = r12[r8]
            r7 = r0
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            r0 = r12[r16]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = r12[r9]
            r8 = r0
            android.widget.TextView r8 = (android.widget.TextView) r8
            r1 = 0
            r0 = r11
            r2 = r35
            r3 = r10
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0 = -1
            r11.f16601z = r0
            r0 = 0
            r0 = r12[r0]
            android.widget.ScrollView r0 = (android.widget.ScrollView) r0
            r0.setTag(r14)
            r11.F(r15)
            r11.A()
            return r11
        L_0x04b1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_pilihan_tipe_presensi is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x04bd:
            java.lang.String r0 = "layout/fragment_notifikasi_enroll_2d_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0511
            g6.f0 r9 = new g6.f0
            android.util.SparseIntArray r0 = g6.f0.f16586z
            java.lang.Object[] r0 = d0.g.C(r15, r5, r14, r0)
            r1 = r0[r7]
            r4 = r1
            androidx.appcompat.widget.AppCompatButton r4 = (androidx.appcompat.widget.AppCompatButton) r4
            r1 = r0[r8]
            r5 = r1
            androidx.appcompat.widget.AppCompatButton r5 = (androidx.appcompat.widget.AppCompatButton) r5
            r1 = 0
            r1 = r0[r1]
            r7 = r1
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            r1 = r0[r3]
            r8 = r1
            androidx.appcompat.widget.AppCompatImageView r8 = (androidx.appcompat.widget.AppCompatImageView) r8
            r1 = 1
            r1 = r0[r1]
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
            r1 = r0[r6]
            androidx.appcompat.widget.LinearLayoutCompat r1 = (androidx.appcompat.widget.LinearLayoutCompat) r1
            r1 = r0[r2]
            androidx.appcompat.widget.AppCompatTextView r1 = (androidx.appcompat.widget.AppCompatTextView) r1
            r0 = r0[r18]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = r9
            r1 = r13
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r7
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = -1
            r9.f16587y = r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r9.f16584v
            r0.setTag(r14)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r15.setTag(r0, r9)
            r9.A()
            return r9
        L_0x0511:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_notifikasi_enroll_2d is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x051d:
            java.lang.String r0 = "layout/fragment_notif_sebelum_scan_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x058d
            g6.d0 r11 = new g6.d0
            android.util.SparseIntArray r0 = g6.C0988d0.f16559F
            java.lang.Object[] r12 = d0.g.C(r15, r9, r14, r0)
            r0 = r12[r4]
            r4 = r0
            android.widget.Button r4 = (android.widget.Button) r4
            r0 = r12[r7]
            r7 = r0
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            r0 = r12[r2]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r12[r6]
            r6 = r0
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0 = 1
            r0 = r12[r0]
            r9 = r0
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r0 = r12[r8]
            r8 = r0
            android.widget.ProgressBar r8 = (android.widget.ProgressBar) r8
            r0 = r12[r5]
            r10 = r0
            android.widget.TextView r10 = (android.widget.TextView) r10
            r0 = r12[r18]
            r13 = r0
            android.widget.TextView r13 = (android.widget.TextView) r13
            r0 = r12[r3]
            r16 = r0
            android.widget.TextView r16 = (android.widget.TextView) r16
            r1 = 0
            r0 = r11
            r2 = r35
            r3 = r4
            r4 = r7
            r5 = r6
            r6 = r9
            r7 = r8
            r8 = r10
            r9 = r13
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = -1
            r11.f16560E = r0
            android.widget.ImageView r0 = r11.f16554w
            r0.setTag(r14)
            r0 = 0
            r0 = r12[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0.setTag(r14)
            android.widget.TextView r0 = r11.f16556z
            r0.setTag(r14)
            android.widget.TextView r0 = r11.f16548A
            r0.setTag(r14)
            r11.F(r15)
            r11.A()
            return r11
        L_0x058d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_notif_sebelum_scan is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0599:
            java.lang.String r0 = "layout/fragment_info_status_lisensi_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x05ea
            g6.b0 r7 = new g6.b0
            android.util.SparseIntArray r0 = g6.C0984b0.f16539z
            java.lang.Object[] r0 = d0.g.C(r15, r8, r14, r0)
            r1 = r0[r6]
            r4 = r1
            androidx.appcompat.widget.AppCompatButton r4 = (androidx.appcompat.widget.AppCompatButton) r4
            r1 = 0
            r1 = r0[r1]
            r5 = r1
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1 = r0[r18]
            r6 = r1
            androidx.appcompat.widget.AppCompatImageView r6 = (androidx.appcompat.widget.AppCompatImageView) r6
            r1 = r0[r3]
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
            r1 = 1
            r1 = r0[r1]
            r8 = r1
            androidx.appcompat.widget.AppCompatTextView r8 = (androidx.appcompat.widget.AppCompatTextView) r8
            r0 = r0[r2]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = r7
            r1 = r13
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = -1
            r7.f16540y = r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.f16523u
            r0.setTag(r14)
            androidx.appcompat.widget.AppCompatTextView r0 = r7.f16525w
            r0.setTag(r14)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r15.setTag(r0, r7)
            r7.A()
            return r7
        L_0x05ea:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_info_status_lisensi is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x05f6:
            java.lang.String r0 = "layout/fragment_info_layanan_gratis_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0643
            g6.Z r7 = new g6.Z
            android.util.SparseIntArray r0 = g6.Z.f16511z
            java.lang.Object[] r0 = d0.g.C(r15, r8, r14, r0)
            r1 = r0[r6]
            r4 = r1
            androidx.appcompat.widget.AppCompatButton r4 = (androidx.appcompat.widget.AppCompatButton) r4
            r21 = 0
            r1 = r0[r21]
            r5 = r1
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1 = r0[r3]
            r6 = r1
            androidx.appcompat.widget.AppCompatImageView r6 = (androidx.appcompat.widget.AppCompatImageView) r6
            r12 = 1
            r1 = r0[r12]
            androidx.appcompat.widget.AppCompatImageView r1 = (androidx.appcompat.widget.AppCompatImageView) r1
            r1 = r0[r2]
            r8 = r1
            androidx.appcompat.widget.AppCompatTextView r8 = (androidx.appcompat.widget.AppCompatTextView) r8
            r0 = r0[r18]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = r7
            r1 = r13
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = -1
            r7.f16512y = r0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r7.f16508u
            r0.setTag(r14)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r15.setTag(r0, r7)
            r7.A()
            return r7
        L_0x0643:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_info_layanan_gratis is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x064f:
            r22 = r11
            r0 = 15
            r12 = 1
            r13 = 17
            r20 = 12
            r21 = 0
            java.lang.String r11 = "layout/fragment_home_0"
            boolean r11 = r11.equals(r1)
            if (r11 == 0) goto L_0x074d
            g6.X r1 = new g6.X
            C.c r11 = g6.X.f16504O
            android.util.SparseIntArray r0 = g6.X.f16505P
            r3 = 26
            java.lang.Object[] r25 = d0.g.C(r15, r3, r11, r0)
            r0 = 20
            r0 = r25[r0]
            r3 = r0
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r0 = 2
            r11 = 19
            r11 = r25[r11]
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r27 = 9
            r4 = r11
            r11 = 23
            r11 = r25[r11]
            androidx.appcompat.widget.AppCompatImageButton r11 = (androidx.appcompat.widget.AppCompatImageButton) r11
            r28 = 8
            r5 = r11
            r11 = 16
            r11 = r25[r11]
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r29 = 5
            r6 = r11
            r11 = 22
            r11 = r25[r11]
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            r12 = 7
            r7 = r11
            r11 = r25[r18]
            g6.D r11 = (g6.C0980D) r11
            r30 = 6
            r8 = r11
            r2 = r25[r2]
            g6.F r2 = (g6.F) r2
            r11 = 10
            r9 = r2
            r2 = r25[r30]
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            r2 = r25[r27]
            android.widget.TextView r2 = (android.widget.TextView) r2
            r14 = 11
            r10 = r2
            r2 = r25[r12]
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r2 = r25[r17]
            me.relex.circleindicator.CircleIndicator2 r2 = (me.relex.circleindicator.CircleIndicator2) r2
            r12 = 10
            r22 = 15
            r11 = r2
            r2 = r25[r14]
            androidx.appcompat.widget.LinearLayoutCompat r2 = (androidx.appcompat.widget.LinearLayoutCompat) r2
            r0 = 10
            r14 = 12
            r23 = 1
            r12 = r2
            r2 = r25[r14]
            androidx.appcompat.widget.LinearLayoutCompat r2 = (androidx.appcompat.widget.LinearLayoutCompat) r2
            r21 = 17
            r24 = 0
            r13 = r2
            r0 = r25[r0]
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
            r0 = r25[r16]
            r14 = r0
            androidx.recyclerview.widget.RecyclerView r14 = (androidx.recyclerview.widget.RecyclerView) r14
            r2 = 0
            r0 = r25[r21]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r15 = r0
            r0 = r25[r22]
            r16 = r0
            androidx.constraintlayout.widget.ConstraintLayout r16 = (androidx.constraintlayout.widget.ConstraintLayout) r16
            r0 = r25[r29]
            r17 = r0
            android.widget.ScrollView r17 = (android.widget.ScrollView) r17
            r0 = 2
            r0 = r25[r0]
            r18 = r0
            android.widget.TextView r18 = (android.widget.TextView) r18
            r0 = 21
            r0 = r25[r0]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = 24
            r0 = r25[r0]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = 18
            r0 = r25[r0]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = 25
            r0 = r25[r0]
            r19 = r0
            android.widget.TextView r19 = (android.widget.TextView) r19
            r0 = r25[r28]
            r20 = r0
            android.widget.TextView r20 = (android.widget.TextView) r20
            r0 = 0
            r36 = r1
            r1 = r0
            r0 = r36
            r2 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r10 = -1
            r0.f16506N = r10
            g6.D r1 = r0.f16502y
            if (r1 == 0) goto L_0x072a
            r1.f15549n = r0
        L_0x072a:
            g6.F r1 = r0.f16503z
            if (r1 == 0) goto L_0x0730
            r1.f15549n = r0
        L_0x0730:
            r1 = r25[r24]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r15 = 0
            r1.setTag(r15)
            r1 = r25[r23]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1.setTag(r15)
            android.widget.TextView r1 = r0.f16494I
            r1.setTag(r15)
            r13 = r35
            r0.F(r13)
            r0.A()
            return r0
        L_0x074d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_home is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0759:
            r10 = r11
            r13 = r15
            r0 = 10
            r3 = 12
            r12 = 7
            r22 = 15
            r23 = 1
            r24 = 0
            r27 = 9
            r28 = 8
            r29 = 5
            r30 = 6
            r15 = r14
            r14 = 11
            java.lang.String r4 = "layout/fragment_history_aktivitas_0"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L_0x0858
            g6.U r9 = new g6.U
            android.util.SparseIntArray r1 = g6.U.f16478D
            r4 = 16
            java.lang.Object[] r19 = d0.g.C(r13, r4, r15, r1)
            r0 = r19[r0]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = r19[r28]
            r4 = r0
            com.kizitonwose.calendarview.CalendarView r4 = (com.kizitonwose.calendarview.CalendarView) r4
            r0 = r19[r27]
            r5 = r0
            androidx.cardview.widget.CardView r5 = (androidx.cardview.widget.CardView) r5
            r0 = r19[r12]
            androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
            r0 = r19[r17]
            r6 = r0
            androidx.cardview.widget.CardView r6 = (androidx.cardview.widget.CardView) r6
            r0 = r19[r16]
            r7 = r0
            com.google.android.material.floatingactionbutton.FloatingActionButton r7 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r7
            r0 = r19[r22]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = 2
            r0 = r19[r0]
            if (r0 == 0) goto L_0x080f
            android.view.View r0 = (android.view.View) r0
            r1 = r0
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1 = 2131231455(0x7f0802df, float:1.8078991E38)
            android.view.View r8 = com.google.android.gms.internal.measurement.C0540e2.n(r0, r1)
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x07fb
            r1 = 2131231456(0x7f0802e0, float:1.8078994E38)
            android.view.View r8 = com.google.android.gms.internal.measurement.C0540e2.n(r0, r1)
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x07fb
            r1 = 2131231457(0x7f0802e1, float:1.8078996E38)
            android.view.View r8 = com.google.android.gms.internal.measurement.C0540e2.n(r0, r1)
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x07fb
            r1 = 2131231458(0x7f0802e2, float:1.8078998E38)
            android.view.View r8 = com.google.android.gms.internal.measurement.C0540e2.n(r0, r1)
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x07fb
            r1 = 2131231459(0x7f0802e3, float:1.8079E38)
            android.view.View r8 = com.google.android.gms.internal.measurement.C0540e2.n(r0, r1)
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x07fb
            r1 = 2131231460(0x7f0802e4, float:1.8079002E38)
            android.view.View r8 = com.google.android.gms.internal.measurement.C0540e2.n(r0, r1)
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x07fb
            r1 = 2131231461(0x7f0802e5, float:1.8079004E38)
            android.view.View r8 = com.google.android.gms.internal.measurement.C0540e2.n(r0, r1)
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L_0x07fb
            goto L_0x080f
        L_0x07fb:
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r0 = r0.getResourceName(r1)
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "Missing required view with ID: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x080f:
            r0 = r19[r29]
            r8 = r0
            android.widget.TextView r8 = (android.widget.TextView) r8
            r0 = r19[r18]
            androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
            r0 = r19[r30]
            r12 = r0
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r0 = r19[r2]
            r16 = r0
            android.widget.ImageView r16 = (android.widget.ImageView) r16
            r0 = r19[r3]
            r17 = r0
            androidx.recyclerview.widget.RecyclerView r17 = (androidx.recyclerview.widget.RecyclerView) r17
            r0 = r19[r14]
            android.view.View r0 = (android.view.View) r0
            r1 = 0
            r0 = r9
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r12
            r12 = r9
            r9 = r16
            r14 = r10
            r10 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r12.f16479C = r14
            r0 = r19[r24]
            android.widget.ScrollView r0 = (android.widget.ScrollView) r0
            r1 = 0
            r0.setTag(r1)
            r0 = r19[r23]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0.setTag(r1)
            r12.F(r13)
            r12.A()
            return r12
        L_0x0858:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_history_aktivitas is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0864:
            r23 = 1
            r24 = 0
            r29 = 5
            r30 = 6
            r32 = r11
            r11 = r15
            r14 = r32
            r12 = 7
            java.lang.String r0 = "layout/fragment_dialog_kuesioner_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x08c8
            g6.S r8 = new g6.S
            android.util.SparseIntArray r0 = g6.S.f16468B
            r1 = 0
            java.lang.Object[] r0 = d0.g.C(r11, r12, r1, r0)
            r1 = r0[r30]
            r3 = r1
            android.widget.Button r3 = (android.widget.Button) r3
            r1 = r0[r24]
            r4 = r1
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1 = 2
            r1 = r0[r1]
            r5 = r1
            androidx.appcompat.widget.LinearLayoutCompat r5 = (androidx.appcompat.widget.LinearLayoutCompat) r5
            r1 = r0[r29]
            r6 = r1
            android.widget.ProgressBar r6 = (android.widget.ProgressBar) r6
            r1 = r0[r2]
            android.widget.ScrollView r1 = (android.widget.ScrollView) r1
            r1 = r0[r18]
            android.view.View r1 = (android.view.View) r1
            r0 = r0[r23]
            r7 = r0
            android.widget.TextView r7 = (android.widget.TextView) r7
            r0 = r8
            r1 = r13
            r2 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f16469A = r14
            androidx.constraintlayout.widget.ConstraintLayout r0 = r8.f16464u
            r1 = 0
            r0.setTag(r1)
            androidx.appcompat.widget.LinearLayoutCompat r0 = r8.f16465v
            r0.setTag(r1)
            android.widget.TextView r0 = r8.x
            r0.setTag(r1)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r11.setTag(r0, r8)
            r8.A()
            return r8
        L_0x08c8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_dialog_kuesioner is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x08d4:
            r11 = r15
            java.lang.String r0 = "layout/fragment_dialog_filter_tanggal_cuti_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0965
            g6.P r13 = new g6.P
            android.util.SparseIntArray r0 = g6.P.f16460F
            r1 = 16
            r14 = 0
            java.lang.Object[] r15 = d0.g.C(r11, r1, r14, r0)
            r0 = 15
            r0 = r15[r0]
            r3 = r0
            androidx.appcompat.widget.AppCompatButton r3 = (androidx.appcompat.widget.AppCompatButton) r3
            r0 = 2
            r0 = r15[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = 14
            r0 = r15[r0]
            r4 = r0
            com.google.android.material.textfield.TextInputEditText r4 = (com.google.android.material.textfield.TextInputEditText) r4
            r0 = 12
            r0 = r15[r0]
            r5 = r0
            com.google.android.material.textfield.TextInputEditText r5 = (com.google.android.material.textfield.TextInputEditText) r5
            r0 = 3
            r0 = r15[r0]
            r6 = r0
            androidx.appcompat.widget.AppCompatImageView r6 = (androidx.appcompat.widget.AppCompatImageView) r6
            r0 = 1
            r0 = r15[r0]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0 = 10
            r0 = r15[r0]
            r7 = r0
            androidx.appcompat.widget.LinearLayoutCompat r7 = (androidx.appcompat.widget.LinearLayoutCompat) r7
            r0 = 8
            r0 = r15[r0]
            r8 = r0
            android.widget.RadioButton r8 = (android.widget.RadioButton) r8
            r0 = 9
            r0 = r15[r0]
            r9 = r0
            android.widget.RadioButton r9 = (android.widget.RadioButton) r9
            r0 = 7
            r0 = r15[r0]
            r10 = r0
            android.widget.RadioButton r10 = (android.widget.RadioButton) r10
            r0 = 6
            r0 = r15[r0]
            r12 = r0
            android.widget.RadioGroup r12 = (android.widget.RadioGroup) r12
            r0 = 13
            r0 = r15[r0]
            com.google.android.material.textfield.TextInputLayout r0 = (com.google.android.material.textfield.TextInputLayout) r0
            r0 = 11
            r0 = r15[r0]
            com.google.android.material.textfield.TextInputLayout r0 = (com.google.android.material.textfield.TextInputLayout) r0
            r0 = 4
            r0 = r15[r0]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = 5
            r0 = r15[r0]
            r16 = r0
            androidx.appcompat.widget.AppCompatTextView r16 = (androidx.appcompat.widget.AppCompatTextView) r16
            r1 = 0
            r0 = r13
            r2 = r35
            r11 = r12
            r12 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0 = -1
            r13.f16461E = r0
            r0 = 0
            r0 = r15[r0]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0.setTag(r14)
            r11 = r35
            r13.F(r11)
            r13.A()
            return r13
        L_0x0965:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_dialog_filter_tanggal_cuti is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0971:
            r11 = r15
            java.lang.String r0 = "layout/fragment_dialog_filter_status_cuti_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x09e2
            g6.N r12 = new g6.N
            android.util.SparseIntArray r0 = g6.N.f16448D
            r1 = 12
            r13 = 0
            java.lang.Object[] r14 = d0.g.C(r11, r1, r13, r0)
            r0 = 11
            r0 = r14[r0]
            r3 = r0
            androidx.appcompat.widget.AppCompatButton r3 = (androidx.appcompat.widget.AppCompatButton) r3
            r0 = 2
            r0 = r14[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = 3
            r0 = r14[r0]
            r4 = r0
            androidx.appcompat.widget.AppCompatImageView r4 = (androidx.appcompat.widget.AppCompatImageView) r4
            r0 = 1
            r0 = r14[r0]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0 = 7
            r0 = r14[r0]
            r5 = r0
            android.widget.RadioButton r5 = (android.widget.RadioButton) r5
            r0 = 10
            r0 = r14[r0]
            r6 = r0
            android.widget.RadioButton r6 = (android.widget.RadioButton) r6
            r0 = 8
            r0 = r14[r0]
            r7 = r0
            android.widget.RadioButton r7 = (android.widget.RadioButton) r7
            r0 = 9
            r0 = r14[r0]
            r8 = r0
            android.widget.RadioButton r8 = (android.widget.RadioButton) r8
            r0 = 6
            r0 = r14[r0]
            r9 = r0
            android.widget.RadioGroup r9 = (android.widget.RadioGroup) r9
            r0 = 4
            r0 = r14[r0]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = 5
            r0 = r14[r0]
            r10 = r0
            androidx.appcompat.widget.AppCompatTextView r10 = (androidx.appcompat.widget.AppCompatTextView) r10
            r1 = 0
            r0 = r12
            r2 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = -1
            r12.f16449C = r0
            r0 = 0
            r0 = r14[r0]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0.setTag(r13)
            r12.F(r11)
            r12.A()
            return r12
        L_0x09e2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_dialog_filter_status_cuti is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x09ee:
            r11 = r15
            java.lang.String r0 = "layout/fragment_dialog_filter_jenis_cuti_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0a51
            g6.L r9 = new g6.L
            android.util.SparseIntArray r0 = g6.L.f16438B
            r1 = 10
            r10 = 0
            java.lang.Object[] r12 = d0.g.C(r11, r1, r10, r0)
            r0 = 9
            r0 = r12[r0]
            r3 = r0
            androidx.appcompat.widget.AppCompatButton r3 = (androidx.appcompat.widget.AppCompatButton) r3
            r0 = 2
            r0 = r12[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = 3
            r0 = r12[r0]
            r4 = r0
            androidx.appcompat.widget.AppCompatImageView r4 = (androidx.appcompat.widget.AppCompatImageView) r4
            r0 = 1
            r0 = r12[r0]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0 = 8
            r0 = r12[r0]
            r5 = r0
            android.widget.ProgressBar r5 = (android.widget.ProgressBar) r5
            r0 = 6
            r0 = r12[r0]
            r6 = r0
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            r0 = 4
            r0 = r12[r0]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = 7
            r0 = r12[r0]
            r7 = r0
            androidx.appcompat.widget.AppCompatTextView r7 = (androidx.appcompat.widget.AppCompatTextView) r7
            r0 = 5
            r0 = r12[r0]
            r8 = r0
            androidx.appcompat.widget.AppCompatTextView r8 = (androidx.appcompat.widget.AppCompatTextView) r8
            r1 = 0
            r0 = r9
            r2 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = -1
            r9.f16439A = r0
            r0 = 0
            r0 = r12[r0]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0.setTag(r10)
            r9.F(r11)
            r9.A()
            return r9
        L_0x0a51:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_dialog_filter_jenis_cuti is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0a5d:
            r11 = r15
            java.lang.String r0 = "layout/fragment_cuti_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0a6c
            g6.I r0 = new g6.I
            r0.<init>(r11)
            return r0
        L_0x0a6c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for fragment_cuti is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0a78:
            r23 = 1
            r24 = 0
            r32 = r11
            r11 = r15
            r14 = r32
            java.lang.String r0 = "layout/content_info_presensi_ditolak_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0aaf
            g6.G r0 = new g6.G
            android.util.SparseIntArray r1 = g6.G.f16376w
            r2 = 0
            r3 = 2
            java.lang.Object[] r1 = d0.g.C(r11, r3, r2, r1)
            r3 = r1[r24]
            androidx.appcompat.widget.LinearLayoutCompat r3 = (androidx.appcompat.widget.LinearLayoutCompat) r3
            r1 = r1[r23]
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            r0.<init>(r13, r11, r3, r1)
            r0.f16377v = r14
            androidx.appcompat.widget.LinearLayoutCompat r1 = r0.f16374t
            r1.setTag(r2)
            r1 = 2131231091(0x7f080173, float:1.8078253E38)
            r11.setTag(r1, r0)
            r0.A()
            return r0
        L_0x0aaf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for content_info_presensi_ditolak is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0abb:
            r0 = 10
            r3 = 12
            r4 = 11
            r21 = 17
            r22 = 15
            r23 = 1
            r24 = 0
            r27 = 9
            r28 = 8
            r29 = 5
            r30 = 6
            r32 = r11
            r11 = r15
            r14 = r32
            r12 = 7
            java.lang.String r5 = "layout/content_info_jadwal_0"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x0b93
            g6.E r1 = new g6.E
            android.util.SparseIntArray r5 = g6.E.x
            r6 = 30
            r7 = 0
            java.lang.Object[] r5 = d0.g.C(r11, r6, r7, r5)
            r4 = r5[r4]
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r4 = r5[r26]
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r4 = r5[r29]
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r4 = 24
            r4 = r5[r4]
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r4 = r5[r22]
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r4 = 21
            r4 = r5[r4]
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r0 = r5[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = 27
            r0 = r5[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = r5[r18]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = 22
            r0 = r5[r0]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = 16
            r0 = r5[r0]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = r5[r28]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = 28
            r0 = r5[r0]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = r5[r24]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r3 = r5[r3]
            android.widget.TextView r3 = (android.widget.TextView) r3
            r3 = r5[r25]
            android.widget.TextView r3 = (android.widget.TextView) r3
            r3 = r5[r12]
            android.widget.TextView r3 = (android.widget.TextView) r3
            r3 = 25
            r3 = r5[r3]
            android.widget.TextView r3 = (android.widget.TextView) r3
            r3 = 2
            r3 = r5[r3]
            android.widget.TextView r3 = (android.widget.TextView) r3
            r3 = r5[r23]
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r4 = r5[r16]
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4 = r5[r17]
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4 = 20
            r4 = r5[r4]
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4 = r5[r30]
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4 = 26
            r4 = r5[r4]
            android.widget.TextView r4 = (android.widget.TextView) r4
            r4 = r5[r21]
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r4 = 23
            r4 = r5[r4]
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r4 = r5[r27]
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r4 = 29
            r4 = r5[r4]
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r2 = r5[r2]
            android.widget.TextView r2 = (android.widget.TextView) r2
            r1.<init>(r13, r11, r0, r3)
            r1.f16373w = r14
            androidx.appcompat.widget.LinearLayoutCompat r0 = r1.f16368t
            r2 = 0
            r0.setTag(r2)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f16369u
            r0.setTag(r2)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r11.setTag(r0, r1)
            r1.A()
            return r1
        L_0x0b93:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for content_info_jadwal is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0b9f:
            r11 = r15
            java.lang.String r0 = "layout/capture_2d_layout_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c1b
            g6.C r10 = new g6.C
            android.util.SparseIntArray r0 = g6.C0979C.f16362C
            r1 = 14
            r12 = 0
            java.lang.Object[] r13 = d0.g.C(r11, r1, r12, r0)
            r0 = 8
            r0 = r13[r0]
            r3 = r0
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r0 = 1
            r0 = r13[r0]
            r4 = r0
            io.fotoapparat.view.CameraView r4 = (io.fotoapparat.view.CameraView) r4
            r0 = 11
            r0 = r13[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = 13
            r0 = r13[r0]
            r5 = r0
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r0 = 12
            r0 = r13[r0]
            r6 = r0
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0 = 9
            r0 = r13[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = 2
            r0 = r13[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = 4
            r0 = r13[r0]
            r7 = r0
            androidx.appcompat.widget.LinearLayoutCompat r7 = (androidx.appcompat.widget.LinearLayoutCompat) r7
            r0 = 7
            r0 = r13[r0]
            android.widget.ProgressBar r0 = (android.widget.ProgressBar) r0
            r0 = 6
            r0 = r13[r0]
            r8 = r0
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r0 = 10
            r0 = r13[r0]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = 5
            r0 = r13[r0]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = 3
            r0 = r13[r0]
            r9 = r0
            android.widget.TextView r9 = (android.widget.TextView) r9
            r1 = 0
            r0 = r10
            r2 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = -1
            r10.f16363B = r0
            r0 = 0
            r0 = r13[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0.setTag(r12)
            r10.F(r11)
            r10.A()
            return r10
        L_0x0c1b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for capture_2d_layout is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0c27:
            r11 = r15
            java.lang.String r0 = "layout/calendar_day_layout_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0c55
            g6.A r0 = new g6.A
            android.util.SparseIntArray r1 = g6.C0977A.f16343w
            r2 = 2
            r3 = 0
            java.lang.Object[] r1 = d0.g.C(r11, r2, r3, r1)
            r2 = 1
            r2 = r1[r2]
            android.widget.TextView r2 = (android.widget.TextView) r2
            r0.<init>(r3, r11, r2)
            r4 = -1
            r0.f16344v = r4
            r2 = 0
            r1 = r1[r2]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1.setTag(r3)
            r0.F(r11)
            r0.A()
            return r0
        L_0x0c55:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for calendar_day_layout is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0c61:
            r0 = 10
            r4 = 11
            r23 = 1
            r24 = 0
            r27 = 9
            r28 = 8
            r29 = 5
            r30 = 6
            r32 = r11
            r11 = r15
            r14 = r32
            r12 = 7
            java.lang.String r3 = "layout/activity_verifikasi_otp_0"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0cd8
            g6.y r10 = new g6.y
            android.util.SparseIntArray r1 = g6.C1008y.f16786D
            r3 = 0
            java.lang.Object[] r1 = d0.g.C(r11, r4, r3, r1)
            r0 = r1[r0]
            r3 = r0
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r3 = (com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton) r3
            r0 = r1[r27]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r1[r23]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r1[r29]
            r4 = r0
            androidx.appcompat.widget.AppCompatEditText r4 = (androidx.appcompat.widget.AppCompatEditText) r4
            r0 = 2
            r0 = r1[r0]
            r5 = r0
            androidx.appcompat.widget.AppCompatImageView r5 = (androidx.appcompat.widget.AppCompatImageView) r5
            r0 = r1[r24]
            r6 = r0
            androidx.appcompat.widget.LinearLayoutCompat r6 = (androidx.appcompat.widget.LinearLayoutCompat) r6
            r0 = r1[r18]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0 = r1[r30]
            r7 = r0
            androidx.appcompat.widget.LinearLayoutCompat r7 = (androidx.appcompat.widget.LinearLayoutCompat) r7
            r0 = r1[r28]
            r8 = r0
            androidx.appcompat.widget.AppCompatTextView r8 = (androidx.appcompat.widget.AppCompatTextView) r8
            r0 = r1[r12]
            r9 = r0
            androidx.appcompat.widget.AppCompatTextView r9 = (androidx.appcompat.widget.AppCompatTextView) r9
            r0 = r1[r2]
            r12 = r0
            androidx.appcompat.widget.AppCompatTextView r12 = (androidx.appcompat.widget.AppCompatTextView) r12
            r0 = r10
            r1 = r13
            r2 = r35
            r13 = r10
            r10 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r13.f16787C = r14
            androidx.appcompat.widget.LinearLayoutCompat r0 = r13.f16775w
            r1 = 0
            r0.setTag(r1)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r11.setTag(r0, r13)
            r13.A()
            return r13
        L_0x0cd8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for activity_verifikasi_otp is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0ce4:
            r11 = r15
            java.lang.String r0 = "layout/activity_scan_absen_user_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0d1c
            g6.u r0 = new g6.u
            android.util.SparseIntArray r1 = g6.C1004u.f16746u
            r2 = 4
            r3 = 0
            java.lang.Object[] r1 = d0.g.C(r11, r2, r3, r1)
            r2 = 1
            r2 = r1[r2]
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            r2 = 3
            r2 = r1[r2]
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2 = 2
            r2 = r1[r2]
            android.widget.ProgressBar r2 = (android.widget.ProgressBar) r2
            r2 = 0
            r0.<init>(r3, r11, r2)
            r4 = -1
            r0.f16747t = r4
            r1 = r1[r2]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1.setTag(r3)
            r0.F(r11)
            r0.A()
            return r0
        L_0x0d1c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for activity_scan_absen_user is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0d28:
            r0 = 10
            r3 = 12
            r4 = 11
            r21 = 17
            r22 = 15
            r23 = 1
            r24 = 0
            r27 = 9
            r28 = 8
            r29 = 5
            r30 = 6
            r32 = r11
            r11 = r15
            r14 = r32
            r12 = 7
            java.lang.String r5 = "layout/activity_preferensi_0"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x0dd3
            g6.r r10 = new g6.r
            android.util.SparseIntArray r1 = g6.r.f16720C
            r5 = 0
            r6 = 20
            java.lang.Object[] r1 = d0.g.C(r11, r6, r5, r1)
            r5 = r1[r30]
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r5 = r1[r29]
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r4 = r1[r4]
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r4 = r1[r21]
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r0 = r1[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r1[r17]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r1[r24]
            r4 = r0
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r0 = r1[r2]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r1[r23]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r1[r27]
            r5 = r0
            id.jagr.mod.hanggar.expandableLayout.ExpandableLayout r5 = (id.jagr.mod.hanggar.expandableLayout.ExpandableLayout) r5
            r0 = 2
            r0 = r1[r0]
            r6 = r0
            androidx.appcompat.widget.AppCompatImageView r6 = (androidx.appcompat.widget.AppCompatImageView) r6
            r0 = r1[r28]
            r7 = r0
            androidx.appcompat.widget.SwitchCompat r7 = (androidx.appcompat.widget.SwitchCompat) r7
            r0 = r1[r16]
            r8 = r0
            androidx.appcompat.widget.SwitchCompat r8 = (androidx.appcompat.widget.SwitchCompat) r8
            r0 = r1[r25]
            r9 = r0
            androidx.appcompat.widget.SwitchCompat r9 = (androidx.appcompat.widget.SwitchCompat) r9
            r0 = 16
            r0 = r1[r0]
            r16 = r0
            androidx.appcompat.widget.SwitchCompat r16 = (androidx.appcompat.widget.SwitchCompat) r16
            r0 = r1[r12]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = r1[r3]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = r1[r26]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = r1[r22]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = r1[r18]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = r10
            r1 = r13
            r2 = r35
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f16721B = r14
            androidx.constraintlayout.widget.ConstraintLayout r0 = r10.f16692t
            r1 = 0
            r0.setTag(r1)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r11.setTag(r0, r10)
            r10.A()
            return r10
        L_0x0dd3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for activity_preferensi is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0ddf:
            r11 = r15
            java.lang.String r0 = "layout/activity_manual_absensi_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0e91
            g6.o r15 = new g6.o
            android.util.SparseIntArray r0 = g6.C0999o.f16674I
            r1 = 19
            r14 = 0
            java.lang.Object[] r16 = d0.g.C(r11, r1, r14, r0)
            r0 = 7
            r0 = r16[r0]
            r3 = r0
            androidx.constraintlayout.widget.ConstraintLayout r3 = (androidx.constraintlayout.widget.ConstraintLayout) r3
            r0 = 1
            r0 = r16[r0]
            r4 = r0
            io.fotoapparat.view.CameraView r4 = (io.fotoapparat.view.CameraView) r4
            r0 = 10
            r0 = r16[r0]
            r5 = r0
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r0 = 5
            r0 = r16[r0]
            r6 = r0
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r0 = 14
            r0 = r16[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = 16
            r0 = r16[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = 11
            r0 = r16[r0]
            r7 = r0
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r0 = 12
            r0 = r16[r0]
            r8 = r0
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r0 = 13
            r0 = r16[r0]
            r9 = r0
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r0 = 15
            r0 = r16[r0]
            r10 = r0
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            r0 = 18
            r0 = r16[r0]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0 = 2
            r0 = r16[r0]
            r12 = r0
            android.widget.ImageView r12 = (android.widget.ImageView) r12
            r0 = 6
            r0 = r16[r0]
            r13 = r0
            android.widget.ProgressBar r13 = (android.widget.ProgressBar) r13
            r0 = 4
            r0 = r16[r0]
            r17 = r0
            android.widget.ImageView r17 = (android.widget.ImageView) r17
            r0 = 8
            r0 = r16[r0]
            r18 = r0
            android.widget.TextView r18 = (android.widget.TextView) r18
            r0 = 3
            r0 = r16[r0]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0 = 9
            r0 = r16[r0]
            r19 = r0
            android.widget.TextView r19 = (android.widget.TextView) r19
            r0 = 17
            r0 = r16[r0]
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            r0 = r15
            r2 = r35
            r11 = r12
            r12 = r13
            r13 = r17
            r14 = r18
            r31 = r15
            r15 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = -1
            r2 = r31
            r2.f16675H = r0
            r0 = 0
            r0 = r16[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r1 = 0
            r0.setTag(r1)
            r9 = r35
            r2.F(r9)
            r2.A()
            return r2
        L_0x0e91:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for activity_manual_absensi is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0e9d:
            r9 = r15
            java.lang.String r0 = "layout/activity_login_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0eac
            g6.l r0 = new g6.l
            r0.<init>(r9)
            return r0
        L_0x0eac:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for activity_login is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0eb8:
            r9 = r15
            r0 = 10
            r23 = 1
            r24 = 0
            r27 = 9
            r28 = 8
            r29 = 5
            r30 = 6
            r14 = r11
            r12 = 7
            java.lang.String r3 = "layout/activity_form_email_reset_password_0"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0f21
            g6.i r8 = new g6.i
            android.util.SparseIntArray r1 = g6.C0993i.f16602A
            r3 = 0
            java.lang.Object[] r0 = d0.g.C(r9, r0, r3, r1)
            r1 = r0[r28]
            r3 = r1
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r3 = (com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton) r3
            r1 = r0[r12]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1 = r0[r23]
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            r1 = r0[r30]
            r4 = r1
            com.google.android.material.textfield.TextInputEditText r4 = (com.google.android.material.textfield.TextInputEditText) r4
            r1 = 2
            r1 = r0[r1]
            r5 = r1
            androidx.appcompat.widget.AppCompatImageView r5 = (androidx.appcompat.widget.AppCompatImageView) r5
            r1 = r0[r24]
            r6 = r1
            androidx.appcompat.widget.LinearLayoutCompat r6 = (androidx.appcompat.widget.LinearLayoutCompat) r6
            r1 = r0[r18]
            androidx.appcompat.widget.LinearLayoutCompat r1 = (androidx.appcompat.widget.LinearLayoutCompat) r1
            r1 = r0[r27]
            r7 = r1
            androidx.appcompat.widget.LinearLayoutCompat r7 = (androidx.appcompat.widget.LinearLayoutCompat) r7
            r1 = r0[r29]
            com.google.android.material.textfield.TextInputLayout r1 = (com.google.android.material.textfield.TextInputLayout) r1
            r0 = r0[r2]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = r8
            r1 = r13
            r2 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f16603z = r14
            androidx.appcompat.widget.LinearLayoutCompat r0 = r8.f16599w
            r1 = 0
            r0.setTag(r1)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r9.setTag(r0, r8)
            r8.A()
            return r8
        L_0x0f21:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for activity_form_email_reset_password is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0f2d:
            r9 = r15
            java.lang.String r0 = "layout/activity_enroll_user_0"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0f3c
            g6.g r0 = new g6.g
            r0.<init>(r9)
            return r0
        L_0x0f3c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for activity_enroll_user is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0f48:
            r9 = r15
            r0 = 10
            r3 = 12
            r4 = 11
            r23 = 1
            r24 = 0
            r27 = 9
            r28 = 8
            r29 = 5
            r30 = 6
            r14 = r11
            r12 = 7
            java.lang.String r5 = "layout/activity_buat_kata_sandi_baru_0"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x0fbd
            g6.d r10 = new g6.d
            android.util.SparseIntArray r1 = g6.C0987d.f16557B
            r5 = 0
            java.lang.Object[] r1 = d0.g.C(r9, r3, r5, r1)
            r3 = r1[r4]
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r3 = (com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton) r3
            r0 = r1[r0]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r1[r23]
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0 = r1[r28]
            r4 = r0
            com.google.android.material.textfield.TextInputEditText r4 = (com.google.android.material.textfield.TextInputEditText) r4
            r0 = r1[r30]
            r5 = r0
            com.google.android.material.textfield.TextInputEditText r5 = (com.google.android.material.textfield.TextInputEditText) r5
            r0 = 2
            r0 = r1[r0]
            r6 = r0
            androidx.appcompat.widget.AppCompatImageView r6 = (androidx.appcompat.widget.AppCompatImageView) r6
            r0 = r1[r24]
            r7 = r0
            androidx.appcompat.widget.LinearLayoutCompat r7 = (androidx.appcompat.widget.LinearLayoutCompat) r7
            r0 = r1[r18]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0 = r1[r12]
            com.google.android.material.textfield.TextInputLayout r0 = (com.google.android.material.textfield.TextInputLayout) r0
            r0 = r1[r29]
            com.google.android.material.textfield.TextInputLayout r0 = (com.google.android.material.textfield.TextInputLayout) r0
            r0 = r1[r27]
            r8 = r0
            androidx.appcompat.widget.AppCompatTextView r8 = (androidx.appcompat.widget.AppCompatTextView) r8
            r0 = r1[r2]
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            r0 = r10
            r1 = r13
            r2 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.f16558A = r14
            androidx.appcompat.widget.LinearLayoutCompat r0 = r10.x
            r1 = 0
            r0.setTag(r1)
            r0 = 2131231091(0x7f080173, float:1.8078253E38)
            r9.setTag(r0, r10)
            r10.A()
            return r10
        L_0x0fbd:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The tag for activity_buat_kata_sandi_baru is invalid. Received: "
            java.lang.String r1 = android.support.v4.media.session.h.n(r1, r2)
            r0.<init>(r1)
            throw r0
        L_0x0fc9:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "view must have a tag"
            r0.<init>(r1)
            throw r0
        L_0x0fd1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: id.masook.masookpersonal.DataBinderMapperImpl.b(android.view.View, int):d0.g");
    }

    public final g c(View[] viewArr, int i6) {
        if (viewArr.length == 0 || f17614a.get(i6) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
