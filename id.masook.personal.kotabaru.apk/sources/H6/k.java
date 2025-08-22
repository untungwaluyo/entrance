package H6;

import H7.r;
import J7.j;
import L5.d;
import L5.f;
import L5.g;
import L5.h;
import R0.a;
import R0.c;
import V7.l;
import Z5.b;
import android.support.v4.media.session.i;
import java.util.ArrayList;
import v7.C1806a;

public final /* synthetic */ class k implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2026a;

    public /* synthetic */ k(int i6) {
        this.f2026a = i6;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v0, resolved type: L5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v1, resolved type: L5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v3, resolved type: L5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r68v0, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v4, resolved type: L5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v2, resolved type: L5.f} */
    /* JADX WARNING: type inference failed for: r34v2, types: [java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object c(java.lang.Object r70) {
        /*
            r69 = this;
            r0 = r70
            R0.a r0 = (R0.a) r0
            java.lang.String r1 = "SELECT * FROM jadwal WHERE user_id IS NULL"
            R0.c r1 = r0.C(r1)
            java.lang.String r0 = "id"
            int r0 = v7.C1806a.g(r1, r0)     // Catch:{ all -> 0x0390 }
            java.lang.String r2 = "jadwal_detail_id"
            int r2 = v7.C1806a.g(r1, r2)     // Catch:{ all -> 0x0390 }
            java.lang.String r3 = "version"
            int r3 = v7.C1806a.g(r1, r3)     // Catch:{ all -> 0x0390 }
            java.lang.String r4 = "hari"
            int r4 = v7.C1806a.g(r1, r4)     // Catch:{ all -> 0x0390 }
            java.lang.String r5 = "jam_datang"
            int r5 = v7.C1806a.g(r1, r5)     // Catch:{ all -> 0x0390 }
            java.lang.String r6 = "jam_pulang"
            int r6 = v7.C1806a.g(r1, r6)     // Catch:{ all -> 0x0390 }
            java.lang.String r7 = "jam_istirahat_mulai"
            int r7 = v7.C1806a.g(r1, r7)     // Catch:{ all -> 0x0390 }
            java.lang.String r8 = "jam_istirahat_selesai"
            int r8 = v7.C1806a.g(r1, r8)     // Catch:{ all -> 0x0390 }
            java.lang.String r9 = "jam_toleransi_datang"
            int r9 = v7.C1806a.g(r1, r9)     // Catch:{ all -> 0x0390 }
            java.lang.String r10 = "jam_toleransi_pulang"
            int r10 = v7.C1806a.g(r1, r10)     // Catch:{ all -> 0x0390 }
            java.lang.String r11 = "toleransi_datang"
            int r11 = v7.C1806a.g(r1, r11)     // Catch:{ all -> 0x0390 }
            java.lang.String r12 = "toleransi_pulang"
            int r12 = v7.C1806a.g(r1, r12)     // Catch:{ all -> 0x0390 }
            java.lang.String r13 = "toleransi_istirahat_mulai"
            int r13 = v7.C1806a.g(r1, r13)     // Catch:{ all -> 0x0390 }
            java.lang.String r14 = "toleransi_istirahat_selesai"
            int r14 = v7.C1806a.g(r1, r14)     // Catch:{ all -> 0x0390 }
            java.lang.String r15 = "batas_jam_datang_mulai"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r70 = r15
            java.lang.String r15 = "batas_jam_datang_akhir"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r16 = r15
            java.lang.String r15 = "batas_jam_pulang_mulai"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r17 = r15
            java.lang.String r15 = "batas_jam_pulang_akhir"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r18 = r15
            java.lang.String r15 = "batas_awal_jam_istirahat_mulai"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r19 = r15
            java.lang.String r15 = "batas_awal_jam_istirahat_selesai"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r20 = r15
            java.lang.String r15 = "batas_akhir_jam_istirahat_mulai"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r21 = r15
            java.lang.String r15 = "batas_akhir_jam_istirahat_selesai"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r22 = r15
            java.lang.String r15 = "konfigurasi_jadwal_id"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r23 = r15
            java.lang.String r15 = "k_tipe_jadwal"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r24 = r15
            java.lang.String r15 = "user_id"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r25 = r15
            java.lang.String r15 = "latitude"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r26 = r15
            java.lang.String r15 = "longitude"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r27 = r15
            java.lang.String r15 = "is_radius"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r28 = r15
            java.lang.String r15 = "radius"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r29 = r15
            java.lang.String r15 = "jam_toleransi_istirahat_mulai"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r30 = r15
            java.lang.String r15 = "jam_toleransi_istirahat_selesai"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r31 = r15
            java.lang.String r15 = "k_jenis_presensi"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            r32 = r15
            java.lang.String r15 = "is_jadwal_disable"
            int r15 = v7.C1806a.g(r1, r15)     // Catch:{ all -> 0x0390 }
            boolean r33 = r1.e0()     // Catch:{ all -> 0x0390 }
            r34 = 0
            if (r33 == 0) goto L_0x0392
            boolean r33 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r33 == 0) goto L_0x0105
            r36 = r34
            goto L_0x010f
        L_0x0105:
            long r35 = r1.getLong(r0)     // Catch:{ all -> 0x0390 }
            java.lang.Long r0 = java.lang.Long.valueOf(r35)     // Catch:{ all -> 0x0390 }
            r36 = r0
        L_0x010f:
            boolean r0 = r1.isNull(r2)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x0118
            r37 = r34
            goto L_0x0122
        L_0x0118:
            long r37 = r1.getLong(r2)     // Catch:{ all -> 0x0390 }
            java.lang.Long r0 = java.lang.Long.valueOf(r37)     // Catch:{ all -> 0x0390 }
            r37 = r0
        L_0x0122:
            boolean r0 = r1.isNull(r3)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x012b
            r38 = r34
            goto L_0x0131
        L_0x012b:
            java.lang.String r0 = r1.m(r3)     // Catch:{ all -> 0x0390 }
            r38 = r0
        L_0x0131:
            boolean r0 = r1.isNull(r4)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x013a
            r39 = r34
            goto L_0x0140
        L_0x013a:
            java.lang.String r0 = r1.m(r4)     // Catch:{ all -> 0x0390 }
            r39 = r0
        L_0x0140:
            boolean r0 = r1.isNull(r5)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x0149
            r40 = r34
            goto L_0x014f
        L_0x0149:
            java.lang.String r0 = r1.m(r5)     // Catch:{ all -> 0x0390 }
            r40 = r0
        L_0x014f:
            boolean r0 = r1.isNull(r6)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x0158
            r41 = r34
            goto L_0x015e
        L_0x0158:
            java.lang.String r0 = r1.m(r6)     // Catch:{ all -> 0x0390 }
            r41 = r0
        L_0x015e:
            boolean r0 = r1.isNull(r7)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x0167
            r42 = r34
            goto L_0x016d
        L_0x0167:
            java.lang.String r0 = r1.m(r7)     // Catch:{ all -> 0x0390 }
            r42 = r0
        L_0x016d:
            boolean r0 = r1.isNull(r8)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x0176
            r43 = r34
            goto L_0x017c
        L_0x0176:
            java.lang.String r0 = r1.m(r8)     // Catch:{ all -> 0x0390 }
            r43 = r0
        L_0x017c:
            boolean r0 = r1.isNull(r9)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x0185
            r44 = r34
            goto L_0x018b
        L_0x0185:
            java.lang.String r0 = r1.m(r9)     // Catch:{ all -> 0x0390 }
            r44 = r0
        L_0x018b:
            boolean r0 = r1.isNull(r10)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x0194
            r45 = r34
            goto L_0x019a
        L_0x0194:
            java.lang.String r0 = r1.m(r10)     // Catch:{ all -> 0x0390 }
            r45 = r0
        L_0x019a:
            boolean r0 = r1.isNull(r11)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x01a3
            r46 = r34
            goto L_0x01ae
        L_0x01a3:
            long r2 = r1.getLong(r11)     // Catch:{ all -> 0x0390 }
            int r0 = (int) r2     // Catch:{ all -> 0x0390 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0390 }
            r46 = r0
        L_0x01ae:
            boolean r0 = r1.isNull(r12)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x01b7
            r47 = r34
            goto L_0x01c2
        L_0x01b7:
            long r2 = r1.getLong(r12)     // Catch:{ all -> 0x0390 }
            int r0 = (int) r2     // Catch:{ all -> 0x0390 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0390 }
            r47 = r0
        L_0x01c2:
            boolean r0 = r1.isNull(r13)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x01cb
            r48 = r34
            goto L_0x01d6
        L_0x01cb:
            long r2 = r1.getLong(r13)     // Catch:{ all -> 0x0390 }
            int r0 = (int) r2     // Catch:{ all -> 0x0390 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0390 }
            r48 = r0
        L_0x01d6:
            boolean r0 = r1.isNull(r14)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x01e1
            r0 = r70
            r49 = r34
            goto L_0x01ee
        L_0x01e1:
            long r2 = r1.getLong(r14)     // Catch:{ all -> 0x0390 }
            int r0 = (int) r2     // Catch:{ all -> 0x0390 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0390 }
            r49 = r0
            r0 = r70
        L_0x01ee:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x01f9
            r0 = r16
            r50 = r34
            goto L_0x0201
        L_0x01f9:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r50 = r0
            r0 = r16
        L_0x0201:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x020c
            r0 = r17
            r51 = r34
            goto L_0x0214
        L_0x020c:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r51 = r0
            r0 = r17
        L_0x0214:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x021f
            r0 = r18
            r52 = r34
            goto L_0x0227
        L_0x021f:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r52 = r0
            r0 = r18
        L_0x0227:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x0232
            r0 = r19
            r53 = r34
            goto L_0x023a
        L_0x0232:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r53 = r0
            r0 = r19
        L_0x023a:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x0245
            r0 = r20
            r54 = r34
            goto L_0x024d
        L_0x0245:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r54 = r0
            r0 = r20
        L_0x024d:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x0258
            r0 = r21
            r55 = r34
            goto L_0x0260
        L_0x0258:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r55 = r0
            r0 = r21
        L_0x0260:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x026b
            r0 = r22
            r56 = r34
            goto L_0x0273
        L_0x026b:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r56 = r0
            r0 = r22
        L_0x0273:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x027e
            r0 = r23
            r57 = r34
            goto L_0x0286
        L_0x027e:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r57 = r0
            r0 = r23
        L_0x0286:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x0291
            r0 = r24
            r58 = r34
            goto L_0x029d
        L_0x0291:
            long r2 = r1.getLong(r0)     // Catch:{ all -> 0x0390 }
            java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0390 }
            r58 = r0
            r0 = r24
        L_0x029d:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x02a8
            r0 = r25
            r59 = r34
            goto L_0x02b5
        L_0x02a8:
            long r2 = r1.getLong(r0)     // Catch:{ all -> 0x0390 }
            int r0 = (int) r2     // Catch:{ all -> 0x0390 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0390 }
            r59 = r0
            r0 = r25
        L_0x02b5:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x02c0
            r0 = r26
            r60 = r34
            goto L_0x02cc
        L_0x02c0:
            long r2 = r1.getLong(r0)     // Catch:{ all -> 0x0390 }
            java.lang.Long r0 = java.lang.Long.valueOf(r2)     // Catch:{ all -> 0x0390 }
            r60 = r0
            r0 = r26
        L_0x02cc:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x02d7
            r0 = r27
            r61 = r34
            goto L_0x02e3
        L_0x02d7:
            double r2 = r1.getDouble(r0)     // Catch:{ all -> 0x0390 }
            java.lang.Double r0 = java.lang.Double.valueOf(r2)     // Catch:{ all -> 0x0390 }
            r61 = r0
            r0 = r27
        L_0x02e3:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x02ee
            r0 = r28
            r62 = r34
            goto L_0x02fa
        L_0x02ee:
            double r2 = r1.getDouble(r0)     // Catch:{ all -> 0x0390 }
            java.lang.Double r0 = java.lang.Double.valueOf(r2)     // Catch:{ all -> 0x0390 }
            r62 = r0
            r0 = r28
        L_0x02fa:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x0303
            r0 = r34
            goto L_0x030c
        L_0x0303:
            long r2 = r1.getLong(r0)     // Catch:{ all -> 0x0390 }
            int r0 = (int) r2     // Catch:{ all -> 0x0390 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0390 }
        L_0x030c:
            if (r0 != 0) goto L_0x0313
            r0 = r29
            r63 = r34
            goto L_0x0324
        L_0x0313:
            int r0 = r0.intValue()     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x031b
            r0 = 1
            goto L_0x031c
        L_0x031b:
            r0 = 0
        L_0x031c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x0390 }
            r63 = r0
            r0 = r29
        L_0x0324:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x032f
            r0 = r30
            r64 = r34
            goto L_0x033b
        L_0x032f:
            double r2 = r1.getDouble(r0)     // Catch:{ all -> 0x0390 }
            java.lang.Double r0 = java.lang.Double.valueOf(r2)     // Catch:{ all -> 0x0390 }
            r64 = r0
            r0 = r30
        L_0x033b:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x0346
            r0 = r31
            r65 = r34
            goto L_0x034e
        L_0x0346:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r65 = r0
            r0 = r31
        L_0x034e:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x0359
            r0 = r32
            r66 = r34
            goto L_0x0361
        L_0x0359:
            java.lang.String r0 = r1.m(r0)     // Catch:{ all -> 0x0390 }
            r66 = r0
            r0 = r32
        L_0x0361:
            boolean r2 = r1.isNull(r0)     // Catch:{ all -> 0x0390 }
            if (r2 == 0) goto L_0x036a
            r67 = r34
            goto L_0x0375
        L_0x036a:
            long r2 = r1.getLong(r0)     // Catch:{ all -> 0x0390 }
            int r0 = (int) r2     // Catch:{ all -> 0x0390 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0390 }
            r67 = r0
        L_0x0375:
            boolean r0 = r1.isNull(r15)     // Catch:{ all -> 0x0390 }
            if (r0 == 0) goto L_0x037e
        L_0x037b:
            r68 = r34
            goto L_0x0388
        L_0x037e:
            long r2 = r1.getLong(r15)     // Catch:{ all -> 0x0390 }
            int r0 = (int) r2     // Catch:{ all -> 0x0390 }
            java.lang.Integer r34 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0390 }
            goto L_0x037b
        L_0x0388:
            L5.f r34 = new L5.f     // Catch:{ all -> 0x0390 }
            r35 = r34
            r35.<init>(r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68)     // Catch:{ all -> 0x0390 }
            goto L_0x0392
        L_0x0390:
            r0 = move-exception
            goto L_0x0396
        L_0x0392:
            r1.close()
            return r34
        L_0x0396:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: H6.k.c(java.lang.Object):java.lang.Object");
    }

    private final Object d(Object obj) {
        Long l5;
        Long l7;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        int i6;
        Integer num;
        int i9;
        Integer num2;
        Integer num3;
        Integer num4;
        int i10;
        String str9;
        int i11;
        int i12;
        String str10;
        int i13;
        String str11;
        int i14;
        String str12;
        int i15;
        String str13;
        int i16;
        String str14;
        int i17;
        String str15;
        int i18;
        String str16;
        int i19;
        Long l8;
        int i20;
        Integer num5;
        int i21;
        int i22;
        int i23;
        Long l9;
        int i24;
        Double d9;
        int i25;
        int i26;
        Double d10;
        int i27;
        int i28;
        int i29;
        Integer num6;
        Boolean bool;
        int i30;
        Double d11;
        int i31;
        String str17;
        int i32;
        int i33;
        String str18;
        int i34;
        Integer num7;
        int i35;
        int i36;
        int i37;
        int i38;
        boolean z9;
        c C2 = ((a) obj).C("SELECT * FROM jadwal");
        try {
            int g5 = C1806a.g(C2, "id");
            int g9 = C1806a.g(C2, "jadwal_detail_id");
            int g10 = C1806a.g(C2, "version");
            int g11 = C1806a.g(C2, "hari");
            int g12 = C1806a.g(C2, "jam_datang");
            int g13 = C1806a.g(C2, "jam_pulang");
            int g14 = C1806a.g(C2, "jam_istirahat_mulai");
            int g15 = C1806a.g(C2, "jam_istirahat_selesai");
            int g16 = C1806a.g(C2, "jam_toleransi_datang");
            int g17 = C1806a.g(C2, "jam_toleransi_pulang");
            int g18 = C1806a.g(C2, "toleransi_datang");
            int g19 = C1806a.g(C2, "toleransi_pulang");
            int g20 = C1806a.g(C2, "toleransi_istirahat_mulai");
            int g21 = C1806a.g(C2, "toleransi_istirahat_selesai");
            int g22 = C1806a.g(C2, "batas_jam_datang_mulai");
            int g23 = C1806a.g(C2, "batas_jam_datang_akhir");
            int g24 = C1806a.g(C2, "batas_jam_pulang_mulai");
            int g25 = C1806a.g(C2, "batas_jam_pulang_akhir");
            int g26 = C1806a.g(C2, "batas_awal_jam_istirahat_mulai");
            int g27 = C1806a.g(C2, "batas_awal_jam_istirahat_selesai");
            int g28 = C1806a.g(C2, "batas_akhir_jam_istirahat_mulai");
            int g29 = C1806a.g(C2, "batas_akhir_jam_istirahat_selesai");
            int g30 = C1806a.g(C2, "konfigurasi_jadwal_id");
            int g31 = C1806a.g(C2, "k_tipe_jadwal");
            int g32 = C1806a.g(C2, "user_id");
            int g33 = C1806a.g(C2, "latitude");
            int g34 = C1806a.g(C2, "longitude");
            int g35 = C1806a.g(C2, "is_radius");
            int g36 = C1806a.g(C2, "radius");
            int g37 = C1806a.g(C2, "jam_toleransi_istirahat_mulai");
            int g38 = C1806a.g(C2, "jam_toleransi_istirahat_selesai");
            int g39 = C1806a.g(C2, "k_jenis_presensi");
            int g40 = C1806a.g(C2, "is_jadwal_disable");
            ArrayList arrayList = new ArrayList();
            while (C2.e0()) {
                Integer num8 = null;
                if (C2.isNull(g5)) {
                    l5 = null;
                } else {
                    l5 = Long.valueOf(C2.getLong(g5));
                }
                if (C2.isNull(g9)) {
                    l7 = null;
                } else {
                    l7 = Long.valueOf(C2.getLong(g9));
                }
                if (C2.isNull(g10)) {
                    str = null;
                } else {
                    str = C2.m(g10);
                }
                if (C2.isNull(g11)) {
                    str2 = null;
                } else {
                    str2 = C2.m(g11);
                }
                if (C2.isNull(g12)) {
                    str3 = null;
                } else {
                    str3 = C2.m(g12);
                }
                if (C2.isNull(g13)) {
                    str4 = null;
                } else {
                    str4 = C2.m(g13);
                }
                if (C2.isNull(g14)) {
                    str5 = null;
                } else {
                    str5 = C2.m(g14);
                }
                if (C2.isNull(g15)) {
                    str6 = null;
                } else {
                    str6 = C2.m(g15);
                }
                if (C2.isNull(g16)) {
                    str7 = null;
                } else {
                    str7 = C2.m(g16);
                }
                if (C2.isNull(g17)) {
                    str8 = null;
                } else {
                    str8 = C2.m(g17);
                }
                if (C2.isNull(g18)) {
                    i9 = g9;
                    i6 = g10;
                    num = null;
                } else {
                    i9 = g9;
                    i6 = g10;
                    num = Integer.valueOf((int) C2.getLong(g18));
                }
                if (C2.isNull(g19)) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf((int) C2.getLong(g19));
                }
                if (C2.isNull(g20)) {
                    num3 = null;
                } else {
                    num3 = Integer.valueOf((int) C2.getLong(g20));
                }
                if (C2.isNull(g21)) {
                    i10 = g22;
                    num4 = null;
                } else {
                    num4 = Integer.valueOf((int) C2.getLong(g21));
                    i10 = g22;
                }
                if (C2.isNull(i10)) {
                    i11 = g23;
                    str9 = null;
                } else {
                    str9 = C2.m(i10);
                    i11 = g23;
                }
                if (C2.isNull(i11)) {
                    i12 = g5;
                    i13 = g24;
                    str10 = null;
                } else {
                    i12 = g5;
                    str10 = C2.m(i11);
                    i13 = g24;
                }
                if (C2.isNull(i13)) {
                    g24 = i13;
                    i14 = g25;
                    str11 = null;
                } else {
                    g24 = i13;
                    str11 = C2.m(i13);
                    i14 = g25;
                }
                if (C2.isNull(i14)) {
                    g25 = i14;
                    i15 = g26;
                    str12 = null;
                } else {
                    g25 = i14;
                    str12 = C2.m(i14);
                    i15 = g26;
                }
                if (C2.isNull(i15)) {
                    g26 = i15;
                    i16 = g27;
                    str13 = null;
                } else {
                    g26 = i15;
                    str13 = C2.m(i15);
                    i16 = g27;
                }
                if (C2.isNull(i16)) {
                    g27 = i16;
                    i17 = g28;
                    str14 = null;
                } else {
                    g27 = i16;
                    str14 = C2.m(i16);
                    i17 = g28;
                }
                if (C2.isNull(i17)) {
                    g28 = i17;
                    i18 = g29;
                    str15 = null;
                } else {
                    g28 = i17;
                    str15 = C2.m(i17);
                    i18 = g29;
                }
                if (C2.isNull(i18)) {
                    g29 = i18;
                    i19 = g30;
                    str16 = null;
                } else {
                    g29 = i18;
                    str16 = C2.m(i18);
                    i19 = g30;
                }
                if (C2.isNull(i19)) {
                    g30 = i19;
                    i20 = g31;
                    l8 = null;
                } else {
                    g30 = i19;
                    l8 = Long.valueOf(C2.getLong(i19));
                    i20 = g31;
                }
                if (C2.isNull(i20)) {
                    i22 = i10;
                    i21 = i11;
                    i23 = g32;
                    num5 = null;
                } else {
                    i22 = i10;
                    i21 = i11;
                    num5 = Integer.valueOf((int) C2.getLong(i20));
                    i23 = g32;
                }
                if (C2.isNull(i23)) {
                    i24 = g33;
                    l9 = null;
                } else {
                    l9 = Long.valueOf(C2.getLong(i23));
                    i24 = g33;
                }
                if (C2.isNull(i24)) {
                    i25 = i20;
                    i26 = g34;
                    d9 = null;
                } else {
                    d9 = Double.valueOf(C2.getDouble(i24));
                    i25 = i20;
                    i26 = g34;
                }
                if (C2.isNull(i26)) {
                    g34 = i26;
                    i27 = g35;
                    d10 = null;
                } else {
                    g34 = i26;
                    d10 = Double.valueOf(C2.getDouble(i26));
                    i27 = g35;
                }
                if (C2.isNull(i27)) {
                    i29 = i23;
                    i28 = i24;
                    num6 = null;
                } else {
                    i29 = i23;
                    i28 = i24;
                    num6 = Integer.valueOf((int) C2.getLong(i27));
                }
                if (num6 == null) {
                    i30 = g36;
                    bool = null;
                } else {
                    if (num6.intValue() != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    bool = Boolean.valueOf(z9);
                    i30 = g36;
                }
                if (C2.isNull(i30)) {
                    i31 = g37;
                    d11 = null;
                } else {
                    d11 = Double.valueOf(C2.getDouble(i30));
                    i31 = g37;
                }
                if (C2.isNull(i31)) {
                    i32 = i27;
                    i33 = g38;
                    str17 = null;
                } else {
                    str17 = C2.m(i31);
                    i32 = i27;
                    i33 = g38;
                }
                if (C2.isNull(i33)) {
                    g38 = i33;
                    i34 = g39;
                    str18 = null;
                } else {
                    g38 = i33;
                    str18 = C2.m(i33);
                    i34 = g39;
                }
                if (C2.isNull(i34)) {
                    i36 = i30;
                    i35 = i31;
                    i37 = g40;
                    num7 = null;
                } else {
                    i36 = i30;
                    i35 = i31;
                    num7 = Integer.valueOf((int) C2.getLong(i34));
                    i37 = g40;
                }
                if (C2.isNull(i37)) {
                    i38 = g11;
                } else {
                    i38 = g11;
                    num8 = Integer.valueOf((int) C2.getLong(i37));
                }
                arrayList.add(new f(l5, l7, str, str2, str3, str4, str5, str6, str7, str8, num, num2, num3, num4, str9, str10, str11, str12, str13, str14, str15, str16, l8, num5, l9, d9, d10, bool, d11, str17, str18, num7, num8));
                g11 = i38;
                g10 = i6;
                g40 = i37;
                g9 = i9;
                int i39 = i34;
                g5 = i12;
                g22 = i22;
                g23 = i21;
                g31 = i25;
                g32 = i29;
                g33 = i28;
                g35 = i32;
                g36 = i36;
                g37 = i35;
                g39 = i39;
            }
            return arrayList;
        } finally {
            C2.close();
        }
    }

    private final Object e(Object obj) {
        Long l5;
        String str;
        Integer num;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Integer num2;
        Integer num3;
        c C2 = ((a) obj).C("SELECT * from kuesioner");
        try {
            int g5 = C1806a.g(C2, "id");
            int g9 = C1806a.g(C2, "wkt_selesai");
            int g10 = C1806a.g(C2, "periode_id");
            int g11 = C1806a.g(C2, "nama");
            int g12 = C1806a.g(C2, "deskripsi");
            int g13 = C1806a.g(C2, "persentase");
            int g14 = C1806a.g(C2, "url");
            int g15 = C1806a.g(C2, "mode_kuesioner");
            int g16 = C1806a.g(C2, "is_required");
            int g17 = C1806a.g(C2, "is_sebelum_presensi");
            ArrayList arrayList = new ArrayList();
            while (C2.e0()) {
                if (C2.isNull(g5)) {
                    l5 = null;
                } else {
                    l5 = Long.valueOf(C2.getLong(g5));
                }
                if (C2.isNull(g9)) {
                    str = null;
                } else {
                    str = C2.m(g9);
                }
                if (C2.isNull(g10)) {
                    num = null;
                } else {
                    num = Integer.valueOf((int) C2.getLong(g10));
                }
                if (C2.isNull(g11)) {
                    str2 = null;
                } else {
                    str2 = C2.m(g11);
                }
                if (C2.isNull(g12)) {
                    str3 = null;
                } else {
                    str3 = C2.m(g12);
                }
                if (C2.isNull(g13)) {
                    str4 = null;
                } else {
                    str4 = C2.m(g13);
                }
                if (C2.isNull(g14)) {
                    str5 = null;
                } else {
                    str5 = C2.m(g14);
                }
                if (C2.isNull(g15)) {
                    str6 = null;
                } else {
                    str6 = C2.m(g15);
                }
                if (C2.isNull(g16)) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf((int) C2.getLong(g16));
                }
                if (C2.isNull(g17)) {
                    num3 = null;
                } else {
                    num3 = Integer.valueOf((int) C2.getLong(g17));
                }
                arrayList.add(new g(l5, str, num, str2, str3, str4, str5, str6, num2, num3));
            }
            return arrayList;
        } finally {
            C2.close();
        }
    }

    private final Object f(Object obj) {
        Long l5;
        Long l7;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        c C2 = ((a) obj).C("SELECT * FROM lokasi");
        try {
            int g5 = C1806a.g(C2, "id");
            int g9 = C1806a.g(C2, "lokasi_presensi_id");
            int g10 = C1806a.g(C2, "nama");
            int g11 = C1806a.g(C2, "alamat");
            int g12 = C1806a.g(C2, "organisasi_id");
            int g13 = C1806a.g(C2, "radius");
            int g14 = C1806a.g(C2, "latitude");
            int g15 = C1806a.g(C2, "longitude");
            int g16 = C1806a.g(C2, "area");
            ArrayList arrayList = new ArrayList();
            while (C2.e0()) {
                String str7 = null;
                if (C2.isNull(g5)) {
                    l5 = null;
                } else {
                    l5 = Long.valueOf(C2.getLong(g5));
                }
                if (C2.isNull(g9)) {
                    l7 = null;
                } else {
                    l7 = Long.valueOf(C2.getLong(g9));
                }
                if (C2.isNull(g10)) {
                    str = null;
                } else {
                    str = C2.m(g10);
                }
                if (C2.isNull(g11)) {
                    str2 = null;
                } else {
                    str2 = C2.m(g11);
                }
                if (C2.isNull(g12)) {
                    str3 = null;
                } else {
                    str3 = C2.m(g12);
                }
                if (C2.isNull(g13)) {
                    str4 = null;
                } else {
                    str4 = C2.m(g13);
                }
                if (C2.isNull(g14)) {
                    str5 = null;
                } else {
                    str5 = C2.m(g14);
                }
                if (C2.isNull(g15)) {
                    str6 = null;
                } else {
                    str6 = C2.m(g15);
                }
                if (!C2.isNull(g16)) {
                    str7 = C2.m(g16);
                }
                arrayList.add(new h(l5, l7, str, str2, str3, str4, str5, str6, str7));
            }
            return arrayList;
        } finally {
            C2.close();
        }
    }

    public final Object invoke(Object obj) {
        Long l5;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Long l7;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Integer num;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        Integer num2;
        String str19;
        String str20;
        Integer num3;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        Integer num4;
        String str27;
        String str28;
        Integer num5;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        Integer num6;
        String str35;
        String str36;
        Integer num7;
        String str37;
        String str38;
        String str39;
        String str40;
        String str41;
        String str42;
        Integer num8;
        String str43;
        String str44;
        Long l8;
        Long l9;
        String str45;
        String str46;
        String str47;
        String str48;
        String str49;
        String str50;
        String str51;
        String str52;
        switch (this.f2026a) {
            case 0:
                return ((b) obj).f6654b;
            case 1:
                return ((b) obj).f6653a;
            case 2:
                return ((b) obj).f6655c;
            case 3:
                c cVar = (c) obj;
                kotlin.jvm.internal.k.f(cVar, "it");
                return Boolean.valueOf(cVar.e0());
            case 4:
                c cVar2 = (c) obj;
                kotlin.jvm.internal.k.f(cVar2, "statement");
                j jVar = new j();
                while (cVar2.e0()) {
                    jVar.add(Integer.valueOf((int) cVar2.getLong(0)));
                }
                return i.f(jVar);
            case 5:
                return ((V5.j) obj).f6141c;
            case 6:
                return ((V5.j) obj).f6140b;
            case 7:
                return ((V5.j) obj).f6139a;
            case 8:
                return ((V5.b) obj).f6102c;
            case 9:
                return ((V5.b) obj).f6101b;
            case 10:
                return ((V5.b) obj).f6100a;
            case 11:
                return ((V5.a) obj).f6099c;
            case 12:
                return ((V5.a) obj).f6098b;
            case 13:
                return ((V5.a) obj).f6097a;
            case 14:
                c C2 = ((a) obj).C("SELECT * from aktivitas_manual ORDER BY waktu DESC");
                try {
                    int g5 = C1806a.g(C2, "id");
                    int g9 = C1806a.g(C2, "user_id");
                    int g10 = C1806a.g(C2, "aktivitas");
                    int g11 = C1806a.g(C2, "waktu");
                    int g12 = C1806a.g(C2, "lokasi_presensi_id");
                    int g13 = C1806a.g(C2, "presensi_id");
                    int g14 = C1806a.g(C2, "presensi_manual_id");
                    int g15 = C1806a.g(C2, "is_manual");
                    ArrayList arrayList = new ArrayList();
                    while (C2.e0()) {
                        String str53 = null;
                        if (C2.isNull(g5)) {
                            l5 = null;
                        } else {
                            l5 = Long.valueOf(C2.getLong(g5));
                        }
                        if (C2.isNull(g9)) {
                            str = null;
                        } else {
                            str = C2.m(g9);
                        }
                        if (C2.isNull(g10)) {
                            str2 = null;
                        } else {
                            str2 = C2.m(g10);
                        }
                        if (C2.isNull(g11)) {
                            str3 = null;
                        } else {
                            str3 = C2.m(g11);
                        }
                        if (C2.isNull(g12)) {
                            str4 = null;
                        } else {
                            str4 = C2.m(g12);
                        }
                        if (C2.isNull(g13)) {
                            str5 = null;
                        } else {
                            str5 = C2.m(g13);
                        }
                        if (C2.isNull(g14)) {
                            str6 = null;
                        } else {
                            str6 = C2.m(g14);
                        }
                        if (!C2.isNull(g15)) {
                            str53 = C2.m(g15);
                        }
                        arrayList.add(new L5.a(l5, str, str2, str3, str4, str5, str6, str53));
                    }
                    return arrayList;
                } finally {
                    C2.close();
                }
            case 15:
                c C9 = ((a) obj).C("SELECT * from aktivitas_manual ORDER BY waktu DESC");
                try {
                    int g16 = C1806a.g(C9, "id");
                    int g17 = C1806a.g(C9, "user_id");
                    int g18 = C1806a.g(C9, "aktivitas");
                    int g19 = C1806a.g(C9, "waktu");
                    int g20 = C1806a.g(C9, "lokasi_presensi_id");
                    int g21 = C1806a.g(C9, "presensi_id");
                    int g22 = C1806a.g(C9, "presensi_manual_id");
                    int g23 = C1806a.g(C9, "is_manual");
                    ArrayList arrayList2 = new ArrayList();
                    while (C9.e0()) {
                        String str54 = null;
                        if (C9.isNull(g16)) {
                            l7 = null;
                        } else {
                            l7 = Long.valueOf(C9.getLong(g16));
                        }
                        if (C9.isNull(g17)) {
                            str7 = null;
                        } else {
                            str7 = C9.m(g17);
                        }
                        if (C9.isNull(g18)) {
                            str8 = null;
                        } else {
                            str8 = C9.m(g18);
                        }
                        if (C9.isNull(g19)) {
                            str9 = null;
                        } else {
                            str9 = C9.m(g19);
                        }
                        if (C9.isNull(g20)) {
                            str10 = null;
                        } else {
                            str10 = C9.m(g20);
                        }
                        if (C9.isNull(g21)) {
                            str11 = null;
                        } else {
                            str11 = C9.m(g21);
                        }
                        if (C9.isNull(g22)) {
                            str12 = null;
                        } else {
                            str12 = C9.m(g22);
                        }
                        if (!C9.isNull(g23)) {
                            str54 = C9.m(g23);
                        }
                        arrayList2.add(new L5.a(l7, str7, str8, str9, str10, str11, str12, str54));
                    }
                    return arrayList2;
                } finally {
                    C9.close();
                }
            case 16:
                c C10 = ((a) obj).C("SELECT * from daftar_cuti ORDER BY nama DESC");
                try {
                    int g24 = C1806a.g(C10, "cutiId");
                    int g25 = C1806a.g(C10, "tglAkhir");
                    int g26 = C1806a.g(C10, "tglAwal");
                    int g27 = C1806a.g(C10, "keterangan");
                    int g28 = C1806a.g(C10, "fileLampiran");
                    int g29 = C1806a.g(C10, "nama");
                    int g30 = C1806a.g(C10, "lampiran");
                    int g31 = C1806a.g(C10, "kStatus");
                    int g32 = C1806a.g(C10, "status");
                    int g33 = C1806a.g(C10, "tingkat");
                    ArrayList arrayList3 = new ArrayList();
                    while (C10.e0()) {
                        if (C10.isNull(g24)) {
                            num = null;
                        } else {
                            num = Integer.valueOf((int) C10.getLong(g24));
                        }
                        if (C10.isNull(g25)) {
                            str13 = null;
                        } else {
                            str13 = C10.m(g25);
                        }
                        if (C10.isNull(g26)) {
                            str14 = null;
                        } else {
                            str14 = C10.m(g26);
                        }
                        if (C10.isNull(g27)) {
                            str15 = null;
                        } else {
                            str15 = C10.m(g27);
                        }
                        if (C10.isNull(g28)) {
                            str16 = null;
                        } else {
                            str16 = C10.m(g28);
                        }
                        if (C10.isNull(g29)) {
                            str17 = null;
                        } else {
                            str17 = C10.m(g29);
                        }
                        if (C10.isNull(g30)) {
                            str18 = null;
                        } else {
                            str18 = C10.m(g30);
                        }
                        if (C10.isNull(g31)) {
                            num2 = null;
                        } else {
                            num2 = Integer.valueOf((int) C10.getLong(g31));
                        }
                        if (C10.isNull(g32)) {
                            str19 = null;
                        } else {
                            str19 = C10.m(g32);
                        }
                        if (C10.isNull(g33)) {
                            str20 = null;
                        } else {
                            str20 = C10.m(g33);
                        }
                        arrayList3.add(new L5.b(num, str13, str14, str15, str16, str17, str18, num2, str19, str20));
                    }
                    return arrayList3;
                } finally {
                    C10.close();
                }
            case 17:
                c C11 = ((a) obj).C("SELECT * FROM daftar_cuti WHERE kStatus = '5' ORDER BY nama DESC");
                try {
                    int g34 = C1806a.g(C11, "cutiId");
                    int g35 = C1806a.g(C11, "tglAkhir");
                    int g36 = C1806a.g(C11, "tglAwal");
                    int g37 = C1806a.g(C11, "keterangan");
                    int g38 = C1806a.g(C11, "fileLampiran");
                    int g39 = C1806a.g(C11, "nama");
                    int g40 = C1806a.g(C11, "lampiran");
                    int g41 = C1806a.g(C11, "kStatus");
                    int g42 = C1806a.g(C11, "status");
                    int g43 = C1806a.g(C11, "tingkat");
                    ArrayList arrayList4 = new ArrayList();
                    while (C11.e0()) {
                        if (C11.isNull(g34)) {
                            num3 = null;
                        } else {
                            num3 = Integer.valueOf((int) C11.getLong(g34));
                        }
                        if (C11.isNull(g35)) {
                            str21 = null;
                        } else {
                            str21 = C11.m(g35);
                        }
                        if (C11.isNull(g36)) {
                            str22 = null;
                        } else {
                            str22 = C11.m(g36);
                        }
                        if (C11.isNull(g37)) {
                            str23 = null;
                        } else {
                            str23 = C11.m(g37);
                        }
                        if (C11.isNull(g38)) {
                            str24 = null;
                        } else {
                            str24 = C11.m(g38);
                        }
                        if (C11.isNull(g39)) {
                            str25 = null;
                        } else {
                            str25 = C11.m(g39);
                        }
                        if (C11.isNull(g40)) {
                            str26 = null;
                        } else {
                            str26 = C11.m(g40);
                        }
                        if (C11.isNull(g41)) {
                            num4 = null;
                        } else {
                            num4 = Integer.valueOf((int) C11.getLong(g41));
                        }
                        if (C11.isNull(g42)) {
                            str27 = null;
                        } else {
                            str27 = C11.m(g42);
                        }
                        if (C11.isNull(g43)) {
                            str28 = null;
                        } else {
                            str28 = C11.m(g43);
                        }
                        arrayList4.add(new L5.b(num3, str21, str22, str23, str24, str25, str26, num4, str27, str28));
                    }
                    return arrayList4;
                } finally {
                    C11.close();
                }
            case 18:
                c C12 = ((a) obj).C("SELECT * FROM daftar_cuti WHERE kStatus = '3' OR kStatus = '4' ORDER BY nama DESC");
                try {
                    int g44 = C1806a.g(C12, "cutiId");
                    int g45 = C1806a.g(C12, "tglAkhir");
                    int g46 = C1806a.g(C12, "tglAwal");
                    int g47 = C1806a.g(C12, "keterangan");
                    int g48 = C1806a.g(C12, "fileLampiran");
                    int g49 = C1806a.g(C12, "nama");
                    int g50 = C1806a.g(C12, "lampiran");
                    int g51 = C1806a.g(C12, "kStatus");
                    int g52 = C1806a.g(C12, "status");
                    int g53 = C1806a.g(C12, "tingkat");
                    ArrayList arrayList5 = new ArrayList();
                    while (C12.e0()) {
                        if (C12.isNull(g44)) {
                            num5 = null;
                        } else {
                            num5 = Integer.valueOf((int) C12.getLong(g44));
                        }
                        if (C12.isNull(g45)) {
                            str29 = null;
                        } else {
                            str29 = C12.m(g45);
                        }
                        if (C12.isNull(g46)) {
                            str30 = null;
                        } else {
                            str30 = C12.m(g46);
                        }
                        if (C12.isNull(g47)) {
                            str31 = null;
                        } else {
                            str31 = C12.m(g47);
                        }
                        if (C12.isNull(g48)) {
                            str32 = null;
                        } else {
                            str32 = C12.m(g48);
                        }
                        if (C12.isNull(g49)) {
                            str33 = null;
                        } else {
                            str33 = C12.m(g49);
                        }
                        if (C12.isNull(g50)) {
                            str34 = null;
                        } else {
                            str34 = C12.m(g50);
                        }
                        if (C12.isNull(g51)) {
                            num6 = null;
                        } else {
                            num6 = Integer.valueOf((int) C12.getLong(g51));
                        }
                        if (C12.isNull(g52)) {
                            str35 = null;
                        } else {
                            str35 = C12.m(g52);
                        }
                        if (C12.isNull(g53)) {
                            str36 = null;
                        } else {
                            str36 = C12.m(g53);
                        }
                        arrayList5.add(new L5.b(num5, str29, str30, str31, str32, str33, str34, num6, str35, str36));
                    }
                    return arrayList5;
                } finally {
                    C12.close();
                }
            case 19:
                c C13 = ((a) obj).C("DELETE FROM daftar_cuti");
                try {
                    C13.e0();
                    C13.close();
                    return r.f2055a;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    C13.close();
                    throw th2;
                }
            case 20:
                c C14 = ((a) obj).C("SELECT * FROM daftar_cuti WHERE kStatus = '6'  ORDER BY nama DESC");
                try {
                    int g54 = C1806a.g(C14, "cutiId");
                    int g55 = C1806a.g(C14, "tglAkhir");
                    int g56 = C1806a.g(C14, "tglAwal");
                    int g57 = C1806a.g(C14, "keterangan");
                    int g58 = C1806a.g(C14, "fileLampiran");
                    int g59 = C1806a.g(C14, "nama");
                    int g60 = C1806a.g(C14, "lampiran");
                    int g61 = C1806a.g(C14, "kStatus");
                    int g62 = C1806a.g(C14, "status");
                    int g63 = C1806a.g(C14, "tingkat");
                    ArrayList arrayList6 = new ArrayList();
                    while (C14.e0()) {
                        if (C14.isNull(g54)) {
                            num7 = null;
                        } else {
                            num7 = Integer.valueOf((int) C14.getLong(g54));
                        }
                        if (C14.isNull(g55)) {
                            str37 = null;
                        } else {
                            str37 = C14.m(g55);
                        }
                        if (C14.isNull(g56)) {
                            str38 = null;
                        } else {
                            str38 = C14.m(g56);
                        }
                        if (C14.isNull(g57)) {
                            str39 = null;
                        } else {
                            str39 = C14.m(g57);
                        }
                        if (C14.isNull(g58)) {
                            str40 = null;
                        } else {
                            str40 = C14.m(g58);
                        }
                        if (C14.isNull(g59)) {
                            str41 = null;
                        } else {
                            str41 = C14.m(g59);
                        }
                        if (C14.isNull(g60)) {
                            str42 = null;
                        } else {
                            str42 = C14.m(g60);
                        }
                        if (C14.isNull(g61)) {
                            num8 = null;
                        } else {
                            num8 = Integer.valueOf((int) C14.getLong(g61));
                        }
                        if (C14.isNull(g62)) {
                            str43 = null;
                        } else {
                            str43 = C14.m(g62);
                        }
                        if (C14.isNull(g63)) {
                            str44 = null;
                        } else {
                            str44 = C14.m(g63);
                        }
                        arrayList6.add(new L5.b(num7, str37, str38, str39, str40, str41, str42, num8, str43, str44));
                    }
                    return arrayList6;
                } finally {
                    C14.close();
                }
            case 21:
                c C15 = ((a) obj).C("SELECT * FROM history_presensi ORDER BY waktu_scan DESC");
                try {
                    int g64 = C1806a.g(C15, "id");
                    int g65 = C1806a.g(C15, "presensi_id");
                    int g66 = C1806a.g(C15, "waktu_scan");
                    int g67 = C1806a.g(C15, "kode");
                    int g68 = C1806a.g(C15, "label");
                    int g69 = C1806a.g(C15, "latitude");
                    int g70 = C1806a.g(C15, "longitude");
                    int g71 = C1806a.g(C15, "nama_perangkat");
                    int g72 = C1806a.g(C15, "nama_lokasi");
                    int g73 = C1806a.g(C15, "alamat");
                    int g74 = C1806a.g(C15, "is_manual");
                    ArrayList arrayList7 = new ArrayList();
                    while (C15.e0()) {
                        Integer num9 = null;
                        if (C15.isNull(g64)) {
                            l8 = null;
                        } else {
                            l8 = Long.valueOf(C15.getLong(g64));
                        }
                        if (C15.isNull(g65)) {
                            l9 = null;
                        } else {
                            l9 = Long.valueOf(C15.getLong(g65));
                        }
                        if (C15.isNull(g66)) {
                            str45 = null;
                        } else {
                            str45 = C15.m(g66);
                        }
                        if (C15.isNull(g67)) {
                            str46 = null;
                        } else {
                            str46 = C15.m(g67);
                        }
                        if (C15.isNull(g68)) {
                            str47 = null;
                        } else {
                            str47 = C15.m(g68);
                        }
                        if (C15.isNull(g69)) {
                            str48 = null;
                        } else {
                            str48 = C15.m(g69);
                        }
                        if (C15.isNull(g70)) {
                            str49 = null;
                        } else {
                            str49 = C15.m(g70);
                        }
                        if (C15.isNull(g71)) {
                            str50 = null;
                        } else {
                            str50 = C15.m(g71);
                        }
                        if (C15.isNull(g72)) {
                            str51 = null;
                        } else {
                            str51 = C15.m(g72);
                        }
                        if (C15.isNull(g73)) {
                            str52 = null;
                        } else {
                            str52 = C15.m(g73);
                        }
                        if (!C15.isNull(g74)) {
                            num9 = Integer.valueOf((int) C15.getLong(g74));
                        }
                        arrayList7.add(new d(l8, l9, str45, str46, str47, str48, str49, str50, str51, str52, num9));
                    }
                    return arrayList7;
                } finally {
                    C15.close();
                }
            case 22:
                c C16 = ((a) obj).C("DELETE FROM history_presensi");
                try {
                    C16.e0();
                    C16.close();
                    return r.f2055a;
                } catch (Throwable th3) {
                    Throwable th4 = th3;
                    C16.close();
                    throw th4;
                }
            case 23:
                return c(obj);
            case 24:
                c C17 = ((a) obj).C("DELETE FROM jadwal");
                try {
                    C17.e0();
                    C17.close();
                    return r.f2055a;
                } catch (Throwable th5) {
                    Throwable th6 = th5;
                    C17.close();
                    throw th6;
                }
            case 25:
                return d(obj);
            case 26:
                c C18 = ((a) obj).C("DELETE FROM kuesioner");
                try {
                    C18.e0();
                    C18.close();
                    return null;
                } catch (Throwable th7) {
                    Throwable th8 = th7;
                    C18.close();
                    throw th8;
                }
            case 27:
                return e(obj);
            case 28:
                return f(obj);
            default:
                c C19 = ((a) obj).C("DELETE FROM lokasi");
                try {
                    C19.e0();
                    C19.close();
                    return r.f2055a;
                } catch (Throwable th9) {
                    Throwable th10 = th9;
                    C19.close();
                    throw th10;
                }
        }
    }
}
