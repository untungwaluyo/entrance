package K5;

import V7.l;

public final /* synthetic */ class c implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3548a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3549b;

    public /* synthetic */ c(int i6, int i9) {
        this.f3548a = i9;
        this.f3549b = i6;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v0, resolved type: L5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v1, resolved type: L5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v3, resolved type: L5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r69v0, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v4, resolved type: L5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v2, resolved type: L5.f} */
    /* JADX WARNING: type inference failed for: r35v2, types: [java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invoke(java.lang.Object r71) {
        /*
            r70 = this;
            r1 = r70
            int r0 = r1.f3548a
            switch(r0) {
                case 0: goto L_0x03d7;
                case 1: goto L_0x0036;
                default: goto L_0x0007;
            }
        L_0x0007:
            int r0 = r1.f3549b
            r2 = r71
            R0.a r2 = (R0.a) r2
            java.lang.String r3 = "SELECT photo_path from presensi_manual where id=?"
            R0.c r2 = r2.C(r3)
            r3 = 1
            long r4 = (long) r0
            r2.l(r3, r4)     // Catch:{ all -> 0x002c }
            boolean r0 = r2.e0()     // Catch:{ all -> 0x002c }
            r3 = 0
            if (r0 == 0) goto L_0x002e
            r0 = 0
            boolean r4 = r2.isNull(r0)     // Catch:{ all -> 0x002c }
            if (r4 == 0) goto L_0x0027
            goto L_0x002e
        L_0x0027:
            java.lang.String r3 = r2.m(r0)     // Catch:{ all -> 0x002c }
            goto L_0x002e
        L_0x002c:
            r0 = move-exception
            goto L_0x0032
        L_0x002e:
            r2.close()
            return r3
        L_0x0032:
            r2.close()
            throw r0
        L_0x0036:
            int r0 = r1.f3549b
            r2 = r71
            R0.a r2 = (R0.a) r2
            java.lang.String r3 = "SELECT * FROM jadwal WHERE user_id=?"
            R0.c r2 = r2.C(r3)
            long r3 = (long) r0
            r0 = 1
            r2.l(r0, r3)     // Catch:{ all -> 0x03cd }
            java.lang.String r3 = "id"
            int r3 = v7.C1806a.g(r2, r3)     // Catch:{ all -> 0x03cd }
            java.lang.String r4 = "jadwal_detail_id"
            int r4 = v7.C1806a.g(r2, r4)     // Catch:{ all -> 0x03cd }
            java.lang.String r5 = "version"
            int r5 = v7.C1806a.g(r2, r5)     // Catch:{ all -> 0x03cd }
            java.lang.String r6 = "hari"
            int r6 = v7.C1806a.g(r2, r6)     // Catch:{ all -> 0x03cd }
            java.lang.String r7 = "jam_datang"
            int r7 = v7.C1806a.g(r2, r7)     // Catch:{ all -> 0x03cd }
            java.lang.String r8 = "jam_pulang"
            int r8 = v7.C1806a.g(r2, r8)     // Catch:{ all -> 0x03cd }
            java.lang.String r9 = "jam_istirahat_mulai"
            int r9 = v7.C1806a.g(r2, r9)     // Catch:{ all -> 0x03cd }
            java.lang.String r10 = "jam_istirahat_selesai"
            int r10 = v7.C1806a.g(r2, r10)     // Catch:{ all -> 0x03cd }
            java.lang.String r11 = "jam_toleransi_datang"
            int r11 = v7.C1806a.g(r2, r11)     // Catch:{ all -> 0x03cd }
            java.lang.String r12 = "jam_toleransi_pulang"
            int r12 = v7.C1806a.g(r2, r12)     // Catch:{ all -> 0x03cd }
            java.lang.String r13 = "toleransi_datang"
            int r13 = v7.C1806a.g(r2, r13)     // Catch:{ all -> 0x03cd }
            java.lang.String r14 = "toleransi_pulang"
            int r14 = v7.C1806a.g(r2, r14)     // Catch:{ all -> 0x03cd }
            java.lang.String r15 = "toleransi_istirahat_mulai"
            int r15 = v7.C1806a.g(r2, r15)     // Catch:{ all -> 0x03cd }
            java.lang.String r0 = "toleransi_istirahat_selesai"
            int r0 = v7.C1806a.g(r2, r0)     // Catch:{ all -> 0x03cd }
            java.lang.String r1 = "batas_jam_datang_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r16 = r1
            java.lang.String r1 = "batas_jam_datang_akhir"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r17 = r1
            java.lang.String r1 = "batas_jam_pulang_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r18 = r1
            java.lang.String r1 = "batas_jam_pulang_akhir"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r19 = r1
            java.lang.String r1 = "batas_awal_jam_istirahat_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r20 = r1
            java.lang.String r1 = "batas_awal_jam_istirahat_selesai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r21 = r1
            java.lang.String r1 = "batas_akhir_jam_istirahat_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r22 = r1
            java.lang.String r1 = "batas_akhir_jam_istirahat_selesai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r23 = r1
            java.lang.String r1 = "konfigurasi_jadwal_id"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r24 = r1
            java.lang.String r1 = "k_tipe_jadwal"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r25 = r1
            java.lang.String r1 = "user_id"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r26 = r1
            java.lang.String r1 = "latitude"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r27 = r1
            java.lang.String r1 = "longitude"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r28 = r1
            java.lang.String r1 = "is_radius"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r29 = r1
            java.lang.String r1 = "radius"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r30 = r1
            java.lang.String r1 = "jam_toleransi_istirahat_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r31 = r1
            java.lang.String r1 = "jam_toleransi_istirahat_selesai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r32 = r1
            java.lang.String r1 = "k_jenis_presensi"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            r33 = r1
            java.lang.String r1 = "is_jadwal_disable"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x03cd }
            boolean r34 = r2.e0()     // Catch:{ all -> 0x03cd }
            r35 = 0
            if (r34 == 0) goto L_0x03cf
            boolean r34 = r2.isNull(r3)     // Catch:{ all -> 0x03cd }
            if (r34 == 0) goto L_0x0142
            r37 = r35
            goto L_0x014c
        L_0x0142:
            long r36 = r2.getLong(r3)     // Catch:{ all -> 0x03cd }
            java.lang.Long r3 = java.lang.Long.valueOf(r36)     // Catch:{ all -> 0x03cd }
            r37 = r3
        L_0x014c:
            boolean r3 = r2.isNull(r4)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0155
            r38 = r35
            goto L_0x015f
        L_0x0155:
            long r3 = r2.getLong(r4)     // Catch:{ all -> 0x03cd }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x03cd }
            r38 = r3
        L_0x015f:
            boolean r3 = r2.isNull(r5)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0168
            r39 = r35
            goto L_0x016e
        L_0x0168:
            java.lang.String r3 = r2.m(r5)     // Catch:{ all -> 0x03cd }
            r39 = r3
        L_0x016e:
            boolean r3 = r2.isNull(r6)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0177
            r40 = r35
            goto L_0x017d
        L_0x0177:
            java.lang.String r3 = r2.m(r6)     // Catch:{ all -> 0x03cd }
            r40 = r3
        L_0x017d:
            boolean r3 = r2.isNull(r7)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0186
            r41 = r35
            goto L_0x018c
        L_0x0186:
            java.lang.String r3 = r2.m(r7)     // Catch:{ all -> 0x03cd }
            r41 = r3
        L_0x018c:
            boolean r3 = r2.isNull(r8)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0195
            r42 = r35
            goto L_0x019b
        L_0x0195:
            java.lang.String r3 = r2.m(r8)     // Catch:{ all -> 0x03cd }
            r42 = r3
        L_0x019b:
            boolean r3 = r2.isNull(r9)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x01a4
            r43 = r35
            goto L_0x01aa
        L_0x01a4:
            java.lang.String r3 = r2.m(r9)     // Catch:{ all -> 0x03cd }
            r43 = r3
        L_0x01aa:
            boolean r3 = r2.isNull(r10)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x01b3
            r44 = r35
            goto L_0x01b9
        L_0x01b3:
            java.lang.String r3 = r2.m(r10)     // Catch:{ all -> 0x03cd }
            r44 = r3
        L_0x01b9:
            boolean r3 = r2.isNull(r11)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x01c2
            r45 = r35
            goto L_0x01c8
        L_0x01c2:
            java.lang.String r3 = r2.m(r11)     // Catch:{ all -> 0x03cd }
            r45 = r3
        L_0x01c8:
            boolean r3 = r2.isNull(r12)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x01d1
            r46 = r35
            goto L_0x01d7
        L_0x01d1:
            java.lang.String r3 = r2.m(r12)     // Catch:{ all -> 0x03cd }
            r46 = r3
        L_0x01d7:
            boolean r3 = r2.isNull(r13)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x01e0
            r47 = r35
            goto L_0x01eb
        L_0x01e0:
            long r3 = r2.getLong(r13)     // Catch:{ all -> 0x03cd }
            int r4 = (int) r3     // Catch:{ all -> 0x03cd }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x03cd }
            r47 = r3
        L_0x01eb:
            boolean r3 = r2.isNull(r14)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x01f4
            r48 = r35
            goto L_0x01ff
        L_0x01f4:
            long r3 = r2.getLong(r14)     // Catch:{ all -> 0x03cd }
            int r4 = (int) r3     // Catch:{ all -> 0x03cd }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x03cd }
            r48 = r3
        L_0x01ff:
            boolean r3 = r2.isNull(r15)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0208
            r49 = r35
            goto L_0x0213
        L_0x0208:
            long r3 = r2.getLong(r15)     // Catch:{ all -> 0x03cd }
            int r4 = (int) r3     // Catch:{ all -> 0x03cd }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x03cd }
            r49 = r3
        L_0x0213:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x021e
            r0 = r16
            r50 = r35
            goto L_0x022b
        L_0x021e:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x03cd }
            int r0 = (int) r3     // Catch:{ all -> 0x03cd }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x03cd }
            r50 = r0
            r0 = r16
        L_0x022b:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0236
            r0 = r17
            r51 = r35
            goto L_0x023e
        L_0x0236:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r51 = r0
            r0 = r17
        L_0x023e:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0249
            r0 = r18
            r52 = r35
            goto L_0x0251
        L_0x0249:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r52 = r0
            r0 = r18
        L_0x0251:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x025c
            r0 = r19
            r53 = r35
            goto L_0x0264
        L_0x025c:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r53 = r0
            r0 = r19
        L_0x0264:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x026f
            r0 = r20
            r54 = r35
            goto L_0x0277
        L_0x026f:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r54 = r0
            r0 = r20
        L_0x0277:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0282
            r0 = r21
            r55 = r35
            goto L_0x028a
        L_0x0282:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r55 = r0
            r0 = r21
        L_0x028a:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0295
            r0 = r22
            r56 = r35
            goto L_0x029d
        L_0x0295:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r56 = r0
            r0 = r22
        L_0x029d:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x02a8
            r0 = r23
            r57 = r35
            goto L_0x02b0
        L_0x02a8:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r57 = r0
            r0 = r23
        L_0x02b0:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x02bb
            r0 = r24
            r58 = r35
            goto L_0x02c3
        L_0x02bb:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r58 = r0
            r0 = r24
        L_0x02c3:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x02ce
            r0 = r25
            r59 = r35
            goto L_0x02da
        L_0x02ce:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x03cd }
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x03cd }
            r59 = r0
            r0 = r25
        L_0x02da:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x02e5
            r0 = r26
            r60 = r35
            goto L_0x02f2
        L_0x02e5:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x03cd }
            int r0 = (int) r3     // Catch:{ all -> 0x03cd }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x03cd }
            r60 = r0
            r0 = r26
        L_0x02f2:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x02fd
            r0 = r27
            r61 = r35
            goto L_0x0309
        L_0x02fd:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x03cd }
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x03cd }
            r61 = r0
            r0 = r27
        L_0x0309:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0314
            r0 = r28
            r62 = r35
            goto L_0x0320
        L_0x0314:
            double r3 = r2.getDouble(r0)     // Catch:{ all -> 0x03cd }
            java.lang.Double r0 = java.lang.Double.valueOf(r3)     // Catch:{ all -> 0x03cd }
            r62 = r0
            r0 = r28
        L_0x0320:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x032b
            r0 = r29
            r63 = r35
            goto L_0x0337
        L_0x032b:
            double r3 = r2.getDouble(r0)     // Catch:{ all -> 0x03cd }
            java.lang.Double r0 = java.lang.Double.valueOf(r3)     // Catch:{ all -> 0x03cd }
            r63 = r0
            r0 = r29
        L_0x0337:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0340
            r0 = r35
            goto L_0x0349
        L_0x0340:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x03cd }
            int r0 = (int) r3     // Catch:{ all -> 0x03cd }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x03cd }
        L_0x0349:
            if (r0 != 0) goto L_0x0350
            r0 = r30
            r64 = r35
            goto L_0x0361
        L_0x0350:
            int r0 = r0.intValue()     // Catch:{ all -> 0x03cd }
            if (r0 == 0) goto L_0x0358
            r0 = 1
            goto L_0x0359
        L_0x0358:
            r0 = 0
        L_0x0359:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{ all -> 0x03cd }
            r64 = r0
            r0 = r30
        L_0x0361:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x036c
            r0 = r31
            r65 = r35
            goto L_0x0378
        L_0x036c:
            double r3 = r2.getDouble(r0)     // Catch:{ all -> 0x03cd }
            java.lang.Double r0 = java.lang.Double.valueOf(r3)     // Catch:{ all -> 0x03cd }
            r65 = r0
            r0 = r31
        L_0x0378:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0383
            r0 = r32
            r66 = r35
            goto L_0x038b
        L_0x0383:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r66 = r0
            r0 = r32
        L_0x038b:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x0396
            r0 = r33
            r67 = r35
            goto L_0x039e
        L_0x0396:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x03cd }
            r67 = r0
            r0 = r33
        L_0x039e:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x03cd }
            if (r3 == 0) goto L_0x03a7
            r68 = r35
            goto L_0x03b2
        L_0x03a7:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x03cd }
            int r0 = (int) r3     // Catch:{ all -> 0x03cd }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x03cd }
            r68 = r0
        L_0x03b2:
            boolean r0 = r2.isNull(r1)     // Catch:{ all -> 0x03cd }
            if (r0 == 0) goto L_0x03bb
        L_0x03b8:
            r69 = r35
            goto L_0x03c5
        L_0x03bb:
            long r0 = r2.getLong(r1)     // Catch:{ all -> 0x03cd }
            int r1 = (int) r0     // Catch:{ all -> 0x03cd }
            java.lang.Integer r35 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x03cd }
            goto L_0x03b8
        L_0x03c5:
            L5.f r35 = new L5.f     // Catch:{ all -> 0x03cd }
            r36 = r35
            r36.<init>(r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69)     // Catch:{ all -> 0x03cd }
            goto L_0x03cf
        L_0x03cd:
            r0 = move-exception
            goto L_0x03d3
        L_0x03cf:
            r2.close()
            return r35
        L_0x03d3:
            r2.close()
            throw r0
        L_0x03d7:
            int r0 = r1.f3549b
            r2 = r71
            R0.a r2 = (R0.a) r2
            java.lang.String r3 = "SELECT * from aktivitas_manual WHERE presensi_manual_id=? ORDER BY waktu DESC"
            R0.c r2 = r2.C(r3)
            r3 = 1
            long r4 = (long) r0
            r2.l(r3, r4)     // Catch:{ all -> 0x04a6 }
            java.lang.String r0 = "id"
            int r0 = v7.C1806a.g(r2, r0)     // Catch:{ all -> 0x04a6 }
            java.lang.String r3 = "user_id"
            int r3 = v7.C1806a.g(r2, r3)     // Catch:{ all -> 0x04a6 }
            java.lang.String r4 = "aktivitas"
            int r4 = v7.C1806a.g(r2, r4)     // Catch:{ all -> 0x04a6 }
            java.lang.String r5 = "waktu"
            int r5 = v7.C1806a.g(r2, r5)     // Catch:{ all -> 0x04a6 }
            java.lang.String r6 = "lokasi_presensi_id"
            int r6 = v7.C1806a.g(r2, r6)     // Catch:{ all -> 0x04a6 }
            java.lang.String r7 = "presensi_id"
            int r7 = v7.C1806a.g(r2, r7)     // Catch:{ all -> 0x04a6 }
            java.lang.String r8 = "presensi_manual_id"
            int r8 = v7.C1806a.g(r2, r8)     // Catch:{ all -> 0x04a6 }
            java.lang.String r9 = "is_manual"
            int r9 = v7.C1806a.g(r2, r9)     // Catch:{ all -> 0x04a6 }
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ all -> 0x04a6 }
            r10.<init>()     // Catch:{ all -> 0x04a6 }
        L_0x041d:
            boolean r11 = r2.e0()     // Catch:{ all -> 0x04a6 }
            if (r11 == 0) goto L_0x04a8
            boolean r11 = r2.isNull(r0)     // Catch:{ all -> 0x04a6 }
            r12 = 0
            if (r11 == 0) goto L_0x042c
            r14 = r12
            goto L_0x0435
        L_0x042c:
            long r13 = r2.getLong(r0)     // Catch:{ all -> 0x04a6 }
            java.lang.Long r11 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x04a6 }
            r14 = r11
        L_0x0435:
            boolean r11 = r2.isNull(r3)     // Catch:{ all -> 0x04a6 }
            if (r11 == 0) goto L_0x043d
            r15 = r12
            goto L_0x0442
        L_0x043d:
            java.lang.String r11 = r2.m(r3)     // Catch:{ all -> 0x04a6 }
            r15 = r11
        L_0x0442:
            boolean r11 = r2.isNull(r4)     // Catch:{ all -> 0x04a6 }
            if (r11 == 0) goto L_0x044b
            r16 = r12
            goto L_0x0451
        L_0x044b:
            java.lang.String r11 = r2.m(r4)     // Catch:{ all -> 0x04a6 }
            r16 = r11
        L_0x0451:
            boolean r11 = r2.isNull(r5)     // Catch:{ all -> 0x04a6 }
            if (r11 == 0) goto L_0x045a
            r17 = r12
            goto L_0x0460
        L_0x045a:
            java.lang.String r11 = r2.m(r5)     // Catch:{ all -> 0x04a6 }
            r17 = r11
        L_0x0460:
            boolean r11 = r2.isNull(r6)     // Catch:{ all -> 0x04a6 }
            if (r11 == 0) goto L_0x0469
            r18 = r12
            goto L_0x046f
        L_0x0469:
            java.lang.String r11 = r2.m(r6)     // Catch:{ all -> 0x04a6 }
            r18 = r11
        L_0x046f:
            boolean r11 = r2.isNull(r7)     // Catch:{ all -> 0x04a6 }
            if (r11 == 0) goto L_0x0478
            r19 = r12
            goto L_0x047e
        L_0x0478:
            java.lang.String r11 = r2.m(r7)     // Catch:{ all -> 0x04a6 }
            r19 = r11
        L_0x047e:
            boolean r11 = r2.isNull(r8)     // Catch:{ all -> 0x04a6 }
            if (r11 == 0) goto L_0x0487
            r20 = r12
            goto L_0x048d
        L_0x0487:
            java.lang.String r11 = r2.m(r8)     // Catch:{ all -> 0x04a6 }
            r20 = r11
        L_0x048d:
            boolean r11 = r2.isNull(r9)     // Catch:{ all -> 0x04a6 }
            if (r11 == 0) goto L_0x0496
        L_0x0493:
            r21 = r12
            goto L_0x049b
        L_0x0496:
            java.lang.String r12 = r2.m(r9)     // Catch:{ all -> 0x04a6 }
            goto L_0x0493
        L_0x049b:
            L5.a r11 = new L5.a     // Catch:{ all -> 0x04a6 }
            r13 = r11
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x04a6 }
            r10.add(r11)     // Catch:{ all -> 0x04a6 }
            goto L_0x041d
        L_0x04a6:
            r0 = move-exception
            goto L_0x04ac
        L_0x04a8:
            r2.close()
            return r10
        L_0x04ac:
            r2.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K5.c.invoke(java.lang.Object):java.lang.Object");
    }
}
