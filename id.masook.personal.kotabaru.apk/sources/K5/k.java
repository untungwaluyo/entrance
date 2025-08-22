package K5;

import V7.l;

public final /* synthetic */ class k implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3560a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3561b;

    public /* synthetic */ k(String str, int i6) {
        this.f3560a = i6;
        this.f3561b = str;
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
            int r0 = r1.f3560a
            switch(r0) {
                case 0: goto L_0x012d;
                case 1: goto L_0x0029;
                default: goto L_0x0007;
            }
        L_0x0007:
            r0 = r71
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r2 = "it"
            kotlin.jvm.internal.k.f(r0, r2)
            boolean r2 = d8.l.N(r0)
            java.lang.String r3 = r1.f3561b
            if (r2 == 0) goto L_0x0024
            int r2 = r0.length()
            int r4 = r3.length()
            if (r2 >= r4) goto L_0x0028
            r0 = r3
            goto L_0x0028
        L_0x0024:
            java.lang.String r0 = kotlin.jvm.internal.j.f(r3, r0)
        L_0x0028:
            return r0
        L_0x0029:
            r0 = r71
            R0.a r0 = (R0.a) r0
            java.lang.String r2 = "SELECT * FROM lokasi WHERE nama LIKE ? OR alamat LIKE ?"
            R0.c r2 = r0.C(r2)
            java.lang.String r0 = r1.f3561b
            r3 = 1
            if (r0 != 0) goto L_0x003f
            r2.i(r3)     // Catch:{ all -> 0x003c }
            goto L_0x0042
        L_0x003c:
            r0 = move-exception
            goto L_0x0129
        L_0x003f:
            r2.v(r3, r0)     // Catch:{ all -> 0x003c }
        L_0x0042:
            r3 = 2
            if (r0 != 0) goto L_0x0049
            r2.i(r3)     // Catch:{ all -> 0x003c }
            goto L_0x004c
        L_0x0049:
            r2.v(r3, r0)     // Catch:{ all -> 0x003c }
        L_0x004c:
            java.lang.String r0 = "id"
            int r0 = v7.C1806a.g(r2, r0)     // Catch:{ all -> 0x003c }
            java.lang.String r3 = "lokasi_presensi_id"
            int r3 = v7.C1806a.g(r2, r3)     // Catch:{ all -> 0x003c }
            java.lang.String r4 = "nama"
            int r4 = v7.C1806a.g(r2, r4)     // Catch:{ all -> 0x003c }
            java.lang.String r5 = "alamat"
            int r5 = v7.C1806a.g(r2, r5)     // Catch:{ all -> 0x003c }
            java.lang.String r6 = "organisasi_id"
            int r6 = v7.C1806a.g(r2, r6)     // Catch:{ all -> 0x003c }
            java.lang.String r7 = "radius"
            int r7 = v7.C1806a.g(r2, r7)     // Catch:{ all -> 0x003c }
            java.lang.String r8 = "latitude"
            int r8 = v7.C1806a.g(r2, r8)     // Catch:{ all -> 0x003c }
            java.lang.String r9 = "longitude"
            int r9 = v7.C1806a.g(r2, r9)     // Catch:{ all -> 0x003c }
            java.lang.String r10 = "area"
            int r10 = v7.C1806a.g(r2, r10)     // Catch:{ all -> 0x003c }
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ all -> 0x003c }
            r11.<init>()     // Catch:{ all -> 0x003c }
        L_0x0087:
            boolean r12 = r2.e0()     // Catch:{ all -> 0x003c }
            if (r12 == 0) goto L_0x0125
            boolean r12 = r2.isNull(r0)     // Catch:{ all -> 0x003c }
            r13 = 0
            if (r12 == 0) goto L_0x0096
            r15 = r13
            goto L_0x009f
        L_0x0096:
            long r14 = r2.getLong(r0)     // Catch:{ all -> 0x003c }
            java.lang.Long r12 = java.lang.Long.valueOf(r14)     // Catch:{ all -> 0x003c }
            r15 = r12
        L_0x009f:
            boolean r12 = r2.isNull(r3)     // Catch:{ all -> 0x003c }
            if (r12 == 0) goto L_0x00a8
            r16 = r13
            goto L_0x00b2
        L_0x00a8:
            long r16 = r2.getLong(r3)     // Catch:{ all -> 0x003c }
            java.lang.Long r12 = java.lang.Long.valueOf(r16)     // Catch:{ all -> 0x003c }
            r16 = r12
        L_0x00b2:
            boolean r12 = r2.isNull(r4)     // Catch:{ all -> 0x003c }
            if (r12 == 0) goto L_0x00bb
            r17 = r13
            goto L_0x00c1
        L_0x00bb:
            java.lang.String r12 = r2.m(r4)     // Catch:{ all -> 0x003c }
            r17 = r12
        L_0x00c1:
            boolean r12 = r2.isNull(r5)     // Catch:{ all -> 0x003c }
            if (r12 == 0) goto L_0x00ca
            r18 = r13
            goto L_0x00d0
        L_0x00ca:
            java.lang.String r12 = r2.m(r5)     // Catch:{ all -> 0x003c }
            r18 = r12
        L_0x00d0:
            boolean r12 = r2.isNull(r6)     // Catch:{ all -> 0x003c }
            if (r12 == 0) goto L_0x00d9
            r19 = r13
            goto L_0x00df
        L_0x00d9:
            java.lang.String r12 = r2.m(r6)     // Catch:{ all -> 0x003c }
            r19 = r12
        L_0x00df:
            boolean r12 = r2.isNull(r7)     // Catch:{ all -> 0x003c }
            if (r12 == 0) goto L_0x00e8
            r20 = r13
            goto L_0x00ee
        L_0x00e8:
            java.lang.String r12 = r2.m(r7)     // Catch:{ all -> 0x003c }
            r20 = r12
        L_0x00ee:
            boolean r12 = r2.isNull(r8)     // Catch:{ all -> 0x003c }
            if (r12 == 0) goto L_0x00f7
            r21 = r13
            goto L_0x00fd
        L_0x00f7:
            java.lang.String r12 = r2.m(r8)     // Catch:{ all -> 0x003c }
            r21 = r12
        L_0x00fd:
            boolean r12 = r2.isNull(r9)     // Catch:{ all -> 0x003c }
            if (r12 == 0) goto L_0x0106
            r22 = r13
            goto L_0x010c
        L_0x0106:
            java.lang.String r12 = r2.m(r9)     // Catch:{ all -> 0x003c }
            r22 = r12
        L_0x010c:
            boolean r12 = r2.isNull(r10)     // Catch:{ all -> 0x003c }
            if (r12 == 0) goto L_0x0115
        L_0x0112:
            r23 = r13
            goto L_0x011a
        L_0x0115:
            java.lang.String r13 = r2.m(r10)     // Catch:{ all -> 0x003c }
            goto L_0x0112
        L_0x011a:
            L5.h r12 = new L5.h     // Catch:{ all -> 0x003c }
            r14 = r12
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x003c }
            r11.add(r12)     // Catch:{ all -> 0x003c }
            goto L_0x0087
        L_0x0125:
            r2.close()
            return r11
        L_0x0129:
            r2.close()
            throw r0
        L_0x012d:
            r0 = r71
            R0.a r0 = (R0.a) r0
            java.lang.String r2 = "SELECT * FROM jadwal WHERE version=?"
            R0.c r2 = r0.C(r2)
            java.lang.String r0 = r1.f3561b
            r3 = 1
            if (r0 != 0) goto L_0x0143
            r2.i(r3)     // Catch:{ all -> 0x0140 }
            goto L_0x0146
        L_0x0140:
            r0 = move-exception
            goto L_0x04cf
        L_0x0143:
            r2.v(r3, r0)     // Catch:{ all -> 0x0140 }
        L_0x0146:
            java.lang.String r0 = "id"
            int r0 = v7.C1806a.g(r2, r0)     // Catch:{ all -> 0x0140 }
            java.lang.String r4 = "jadwal_detail_id"
            int r4 = v7.C1806a.g(r2, r4)     // Catch:{ all -> 0x0140 }
            java.lang.String r5 = "version"
            int r5 = v7.C1806a.g(r2, r5)     // Catch:{ all -> 0x0140 }
            java.lang.String r6 = "hari"
            int r6 = v7.C1806a.g(r2, r6)     // Catch:{ all -> 0x0140 }
            java.lang.String r7 = "jam_datang"
            int r7 = v7.C1806a.g(r2, r7)     // Catch:{ all -> 0x0140 }
            java.lang.String r8 = "jam_pulang"
            int r8 = v7.C1806a.g(r2, r8)     // Catch:{ all -> 0x0140 }
            java.lang.String r9 = "jam_istirahat_mulai"
            int r9 = v7.C1806a.g(r2, r9)     // Catch:{ all -> 0x0140 }
            java.lang.String r10 = "jam_istirahat_selesai"
            int r10 = v7.C1806a.g(r2, r10)     // Catch:{ all -> 0x0140 }
            java.lang.String r11 = "jam_toleransi_datang"
            int r11 = v7.C1806a.g(r2, r11)     // Catch:{ all -> 0x0140 }
            java.lang.String r12 = "jam_toleransi_pulang"
            int r12 = v7.C1806a.g(r2, r12)     // Catch:{ all -> 0x0140 }
            java.lang.String r13 = "toleransi_datang"
            int r13 = v7.C1806a.g(r2, r13)     // Catch:{ all -> 0x0140 }
            java.lang.String r14 = "toleransi_pulang"
            int r14 = v7.C1806a.g(r2, r14)     // Catch:{ all -> 0x0140 }
            java.lang.String r15 = "toleransi_istirahat_mulai"
            int r15 = v7.C1806a.g(r2, r15)     // Catch:{ all -> 0x0140 }
            java.lang.String r3 = "toleransi_istirahat_selesai"
            int r3 = v7.C1806a.g(r2, r3)     // Catch:{ all -> 0x0140 }
            java.lang.String r1 = "batas_jam_datang_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r16 = r1
            java.lang.String r1 = "batas_jam_datang_akhir"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r17 = r1
            java.lang.String r1 = "batas_jam_pulang_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r18 = r1
            java.lang.String r1 = "batas_jam_pulang_akhir"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r19 = r1
            java.lang.String r1 = "batas_awal_jam_istirahat_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r20 = r1
            java.lang.String r1 = "batas_awal_jam_istirahat_selesai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r21 = r1
            java.lang.String r1 = "batas_akhir_jam_istirahat_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r22 = r1
            java.lang.String r1 = "batas_akhir_jam_istirahat_selesai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r23 = r1
            java.lang.String r1 = "konfigurasi_jadwal_id"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r24 = r1
            java.lang.String r1 = "k_tipe_jadwal"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r25 = r1
            java.lang.String r1 = "user_id"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r26 = r1
            java.lang.String r1 = "latitude"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r27 = r1
            java.lang.String r1 = "longitude"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r28 = r1
            java.lang.String r1 = "is_radius"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r29 = r1
            java.lang.String r1 = "radius"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r30 = r1
            java.lang.String r1 = "jam_toleransi_istirahat_mulai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r31 = r1
            java.lang.String r1 = "jam_toleransi_istirahat_selesai"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r32 = r1
            java.lang.String r1 = "k_jenis_presensi"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            r33 = r1
            java.lang.String r1 = "is_jadwal_disable"
            int r1 = v7.C1806a.g(r2, r1)     // Catch:{ all -> 0x0140 }
            boolean r34 = r2.e0()     // Catch:{ all -> 0x0140 }
            r35 = 0
            if (r34 == 0) goto L_0x04cb
            boolean r34 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r34 == 0) goto L_0x0241
            r37 = r35
            goto L_0x024b
        L_0x0241:
            long r36 = r2.getLong(r0)     // Catch:{ all -> 0x0140 }
            java.lang.Long r0 = java.lang.Long.valueOf(r36)     // Catch:{ all -> 0x0140 }
            r37 = r0
        L_0x024b:
            boolean r0 = r2.isNull(r4)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x0254
            r38 = r35
            goto L_0x025e
        L_0x0254:
            long r38 = r2.getLong(r4)     // Catch:{ all -> 0x0140 }
            java.lang.Long r0 = java.lang.Long.valueOf(r38)     // Catch:{ all -> 0x0140 }
            r38 = r0
        L_0x025e:
            boolean r0 = r2.isNull(r5)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x0267
            r39 = r35
            goto L_0x026d
        L_0x0267:
            java.lang.String r0 = r2.m(r5)     // Catch:{ all -> 0x0140 }
            r39 = r0
        L_0x026d:
            boolean r0 = r2.isNull(r6)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x0276
            r40 = r35
            goto L_0x027c
        L_0x0276:
            java.lang.String r0 = r2.m(r6)     // Catch:{ all -> 0x0140 }
            r40 = r0
        L_0x027c:
            boolean r0 = r2.isNull(r7)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x0285
            r41 = r35
            goto L_0x028b
        L_0x0285:
            java.lang.String r0 = r2.m(r7)     // Catch:{ all -> 0x0140 }
            r41 = r0
        L_0x028b:
            boolean r0 = r2.isNull(r8)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x0294
            r42 = r35
            goto L_0x029a
        L_0x0294:
            java.lang.String r0 = r2.m(r8)     // Catch:{ all -> 0x0140 }
            r42 = r0
        L_0x029a:
            boolean r0 = r2.isNull(r9)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x02a3
            r43 = r35
            goto L_0x02a9
        L_0x02a3:
            java.lang.String r0 = r2.m(r9)     // Catch:{ all -> 0x0140 }
            r43 = r0
        L_0x02a9:
            boolean r0 = r2.isNull(r10)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x02b2
            r44 = r35
            goto L_0x02b8
        L_0x02b2:
            java.lang.String r0 = r2.m(r10)     // Catch:{ all -> 0x0140 }
            r44 = r0
        L_0x02b8:
            boolean r0 = r2.isNull(r11)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x02c1
            r45 = r35
            goto L_0x02c7
        L_0x02c1:
            java.lang.String r0 = r2.m(r11)     // Catch:{ all -> 0x0140 }
            r45 = r0
        L_0x02c7:
            boolean r0 = r2.isNull(r12)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x02d0
            r46 = r35
            goto L_0x02d6
        L_0x02d0:
            java.lang.String r0 = r2.m(r12)     // Catch:{ all -> 0x0140 }
            r46 = r0
        L_0x02d6:
            boolean r0 = r2.isNull(r13)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x02df
            r47 = r35
            goto L_0x02ea
        L_0x02df:
            long r4 = r2.getLong(r13)     // Catch:{ all -> 0x0140 }
            int r0 = (int) r4     // Catch:{ all -> 0x0140 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0140 }
            r47 = r0
        L_0x02ea:
            boolean r0 = r2.isNull(r14)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x02f3
            r48 = r35
            goto L_0x02fe
        L_0x02f3:
            long r4 = r2.getLong(r14)     // Catch:{ all -> 0x0140 }
            int r0 = (int) r4     // Catch:{ all -> 0x0140 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0140 }
            r48 = r0
        L_0x02fe:
            boolean r0 = r2.isNull(r15)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x0307
            r49 = r35
            goto L_0x0312
        L_0x0307:
            long r4 = r2.getLong(r15)     // Catch:{ all -> 0x0140 }
            int r0 = (int) r4     // Catch:{ all -> 0x0140 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0140 }
            r49 = r0
        L_0x0312:
            boolean r0 = r2.isNull(r3)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x031d
            r0 = r16
            r50 = r35
            goto L_0x032a
        L_0x031d:
            long r3 = r2.getLong(r3)     // Catch:{ all -> 0x0140 }
            int r0 = (int) r3     // Catch:{ all -> 0x0140 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0140 }
            r50 = r0
            r0 = r16
        L_0x032a:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x0335
            r0 = r17
            r51 = r35
            goto L_0x033d
        L_0x0335:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r51 = r0
            r0 = r17
        L_0x033d:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x0348
            r0 = r18
            r52 = r35
            goto L_0x0350
        L_0x0348:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r52 = r0
            r0 = r18
        L_0x0350:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x035b
            r0 = r19
            r53 = r35
            goto L_0x0363
        L_0x035b:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r53 = r0
            r0 = r19
        L_0x0363:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x036e
            r0 = r20
            r54 = r35
            goto L_0x0376
        L_0x036e:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r54 = r0
            r0 = r20
        L_0x0376:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x0381
            r0 = r21
            r55 = r35
            goto L_0x0389
        L_0x0381:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r55 = r0
            r0 = r21
        L_0x0389:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x0394
            r0 = r22
            r56 = r35
            goto L_0x039c
        L_0x0394:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r56 = r0
            r0 = r22
        L_0x039c:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x03a7
            r0 = r23
            r57 = r35
            goto L_0x03af
        L_0x03a7:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r57 = r0
            r0 = r23
        L_0x03af:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x03ba
            r0 = r24
            r58 = r35
            goto L_0x03c2
        L_0x03ba:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r58 = r0
            r0 = r24
        L_0x03c2:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x03cd
            r0 = r25
            r59 = r35
            goto L_0x03d9
        L_0x03cd:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x0140 }
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0140 }
            r59 = r0
            r0 = r25
        L_0x03d9:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x03e4
            r0 = r26
            r60 = r35
            goto L_0x03f1
        L_0x03e4:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x0140 }
            int r0 = (int) r3     // Catch:{ all -> 0x0140 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0140 }
            r60 = r0
            r0 = r26
        L_0x03f1:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x03fc
            r0 = r27
            r61 = r35
            goto L_0x0408
        L_0x03fc:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x0140 }
            java.lang.Long r0 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0140 }
            r61 = r0
            r0 = r27
        L_0x0408:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x0413
            r0 = r28
            r62 = r35
            goto L_0x041f
        L_0x0413:
            double r3 = r2.getDouble(r0)     // Catch:{ all -> 0x0140 }
            java.lang.Double r0 = java.lang.Double.valueOf(r3)     // Catch:{ all -> 0x0140 }
            r62 = r0
            r0 = r28
        L_0x041f:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x042a
            r0 = r29
            r63 = r35
            goto L_0x0436
        L_0x042a:
            double r3 = r2.getDouble(r0)     // Catch:{ all -> 0x0140 }
            java.lang.Double r0 = java.lang.Double.valueOf(r3)     // Catch:{ all -> 0x0140 }
            r63 = r0
            r0 = r29
        L_0x0436:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x043f
            r0 = r35
            goto L_0x0448
        L_0x043f:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x0140 }
            int r0 = (int) r3     // Catch:{ all -> 0x0140 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0140 }
        L_0x0448:
            if (r0 != 0) goto L_0x044f
            r0 = r30
            r64 = r35
            goto L_0x0460
        L_0x044f:
            int r0 = r0.intValue()     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x0457
            r3 = 1
            goto L_0x0458
        L_0x0457:
            r3 = 0
        L_0x0458:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)     // Catch:{ all -> 0x0140 }
            r64 = r0
            r0 = r30
        L_0x0460:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x046b
            r0 = r31
            r65 = r35
            goto L_0x0477
        L_0x046b:
            double r3 = r2.getDouble(r0)     // Catch:{ all -> 0x0140 }
            java.lang.Double r0 = java.lang.Double.valueOf(r3)     // Catch:{ all -> 0x0140 }
            r65 = r0
            r0 = r31
        L_0x0477:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x0482
            r0 = r32
            r66 = r35
            goto L_0x048a
        L_0x0482:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r66 = r0
            r0 = r32
        L_0x048a:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x0495
            r0 = r33
            r67 = r35
            goto L_0x049d
        L_0x0495:
            java.lang.String r0 = r2.m(r0)     // Catch:{ all -> 0x0140 }
            r67 = r0
            r0 = r33
        L_0x049d:
            boolean r3 = r2.isNull(r0)     // Catch:{ all -> 0x0140 }
            if (r3 == 0) goto L_0x04a6
            r68 = r35
            goto L_0x04b1
        L_0x04a6:
            long r3 = r2.getLong(r0)     // Catch:{ all -> 0x0140 }
            int r0 = (int) r3     // Catch:{ all -> 0x0140 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0140 }
            r68 = r0
        L_0x04b1:
            boolean r0 = r2.isNull(r1)     // Catch:{ all -> 0x0140 }
            if (r0 == 0) goto L_0x04ba
        L_0x04b7:
            r69 = r35
            goto L_0x04c4
        L_0x04ba:
            long r0 = r2.getLong(r1)     // Catch:{ all -> 0x0140 }
            int r1 = (int) r0     // Catch:{ all -> 0x0140 }
            java.lang.Integer r35 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0140 }
            goto L_0x04b7
        L_0x04c4:
            L5.f r35 = new L5.f     // Catch:{ all -> 0x0140 }
            r36 = r35
            r36.<init>(r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69)     // Catch:{ all -> 0x0140 }
        L_0x04cb:
            r2.close()
            return r35
        L_0x04cf:
            r2.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: K5.k.invoke(java.lang.Object):java.lang.Object");
    }
}
