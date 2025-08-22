package com.microsoft.clarity.f;

public final class c extends e {

    /* renamed from: f  reason: collision with root package name */
    public b[] f14721f;

    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00bf, code lost:
        r19 = r6;
        r4 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0180, code lost:
        throw new java.io.IOException("Invalid character code ".concat(java.lang.String.format("0x%X", new java.lang.Object[]{java.lang.Long.valueOf(r31)})));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.microsoft.clarity.d.d r37) {
        /*
            r36 = this;
            r1 = r36
            r2 = r37
            r0 = 2
            r3 = 8
            r4 = 1
            com.microsoft.clarity.e.a r5 = new com.microsoft.clarity.e.a
            byte[] r6 = r1.f14726d
            r5.<init>(r6)
            r5.d()
            int r6 = r5.d()
            com.microsoft.clarity.f.b[] r7 = new com.microsoft.clarity.f.b[r6]
            r1.f14721f = r7
            r7 = 0
            r8 = 0
        L_0x001c:
            if (r8 >= r6) goto L_0x0038
            com.microsoft.clarity.f.b r9 = new com.microsoft.clarity.f.b
            r9.<init>()
            int r10 = r5.d()
            r9.f14718a = r10
            r5.d()
            long r10 = r5.c()
            r9.f14719b = r10
            com.microsoft.clarity.f.b[] r10 = r1.f14721f
            r10[r8] = r9
            int r8 = r8 + r4
            goto L_0x001c
        L_0x0038:
            int r8 = r2.f14708a
            r9 = -1
            if (r8 != r9) goto L_0x0063
            java.lang.String r8 = "maxp"
            monitor-enter(r37)
            java.util.HashMap r9 = r2.f14709b     // Catch:{ all -> 0x0052 }
            java.lang.Object r8 = r9.get(r8)     // Catch:{ all -> 0x0052 }
            com.microsoft.clarity.f.e r8 = (com.microsoft.clarity.f.e) r8     // Catch:{ all -> 0x0052 }
            if (r8 == 0) goto L_0x0054
            boolean r9 = r8.f14727e     // Catch:{ all -> 0x0052 }
            if (r9 != 0) goto L_0x0054
            r8.a(r2)     // Catch:{ all -> 0x0052 }
            goto L_0x0054
        L_0x0052:
            r0 = move-exception
            goto L_0x0061
        L_0x0054:
            monitor-exit(r37)
            com.microsoft.clarity.f.d r8 = (com.microsoft.clarity.f.d) r8
            if (r8 == 0) goto L_0x005e
            int r8 = r8.f14722f
            r2.f14708a = r8
            goto L_0x0063
        L_0x005e:
            r2.f14708a = r7
            goto L_0x0063
        L_0x0061:
            monitor-exit(r37)
            throw r0
        L_0x0063:
            int r8 = r2.f14708a
            java.util.Set r2 = r2.f14710c
            r9 = 0
        L_0x0068:
            if (r9 >= r6) goto L_0x05f9
            com.microsoft.clarity.f.b[] r10 = r1.f14721f
            r10 = r10[r9]
            long r11 = r10.f14719b
            r5.a(r11)
            int r11 = r5.d()
            if (r11 >= r3) goto L_0x0080
            r5.d()
            r5.d()
            goto L_0x0089
        L_0x0080:
            r5.d()
            r5.c()
            r5.c()
        L_0x0089:
            r12 = 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L_0x05bb
            if (r11 == r0) goto L_0x04cb
            r12 = 4
            if (r11 == r12) goto L_0x03ee
            r12 = 6
            if (r11 == r12) goto L_0x03ae
            r12 = 2147483647(0x7fffffff, double:1.060997895E-314)
            r14 = 10
            r15 = 1
            r17 = 0
            if (r11 == r3) goto L_0x02c1
            r19 = 57343(0xdfff, double:2.8331E-319)
            r21 = 55296(0xd800, double:2.732E-319)
            r23 = 1114111(0x10ffff, double:5.50444E-318)
            if (r11 == r14) goto L_0x0271
            switch(r11) {
                case 12: goto L_0x019d;
                case 13: goto L_0x00c5;
                case 14: goto L_0x00ba;
                default: goto L_0x00ae;
            }
        L_0x00ae:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "Unknown cmap format:"
            java.lang.String r2 = kotlin.jvm.internal.j.e(r11, r2)
            r0.<init>(r2)
            throw r0
        L_0x00ba:
            java.lang.String r10 = "Format 14 cmap table is not supported and will be ignored"
            com.microsoft.clarity.q.l.e(r10)
        L_0x00bf:
            r19 = r6
            r4 = r8
        L_0x00c2:
            r1 = 1
            goto L_0x05ec
        L_0x00c5:
            long r25 = r5.c()
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>(r8)
            r10.f14720c = r11
            if (r8 != 0) goto L_0x00d8
            java.lang.String r10 = "Subtable has no glyphs"
            com.microsoft.clarity.q.l.e(r10)
            goto L_0x00bf
        L_0x00d8:
            r27 = r17
        L_0x00da:
            int r11 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r11 >= 0) goto L_0x00bf
            long r29 = r5.c()
            long r31 = r5.c()
            long r0 = r5.c()
            long r3 = (long) r8
            int r14 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r14 <= 0) goto L_0x00f5
            java.lang.String r0 = "Format 13 cmap contains an invalid glyph index"
            com.microsoft.clarity.q.l.e(r0)
            goto L_0x00bf
        L_0x00f5:
            int r3 = (r29 > r17 ? 1 : (r29 == r17 ? 0 : -1))
            if (r3 < 0) goto L_0x0181
            int r3 = (r29 > r23 ? 1 : (r29 == r23 ? 0 : -1))
            if (r3 > 0) goto L_0x0181
            int r3 = (r29 > r21 ? 1 : (r29 == r21 ? 0 : -1))
            if (r3 < 0) goto L_0x0105
            int r3 = (r29 > r19 ? 1 : (r29 == r19 ? 0 : -1))
            if (r3 <= 0) goto L_0x0181
        L_0x0105:
            int r3 = (r31 > r17 ? 1 : (r31 == r17 ? 0 : -1))
            if (r3 <= 0) goto L_0x010d
            int r3 = (r31 > r29 ? 1 : (r31 == r29 ? 0 : -1))
            if (r3 < 0) goto L_0x0165
        L_0x010d:
            int r3 = (r31 > r23 ? 1 : (r31 == r23 ? 0 : -1))
            if (r3 > 0) goto L_0x0165
            int r3 = (r31 > r21 ? 1 : (r31 == r21 ? 0 : -1))
            if (r3 < 0) goto L_0x0119
            int r3 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r3 <= 0) goto L_0x0165
        L_0x0119:
            r3 = r17
        L_0x011b:
            long r33 = r31 - r29
            int r14 = (r3 > r33 ? 1 : (r3 == r33 ? 0 : -1))
            if (r14 > 0) goto L_0x0158
            r34 = r8
            long r7 = r29 + r3
            int r14 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r14 > 0) goto L_0x0150
            int r14 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r14 <= 0) goto L_0x0132
            java.lang.String r14 = "Format 13 cmap contains character beyond UCS-4"
            com.microsoft.clarity.q.l.e(r14)
        L_0x0132:
            int r8 = (int) r7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            boolean r7 = r2.contains(r7)
            if (r7 == 0) goto L_0x014b
            java.util.HashMap r7 = r10.f14720c
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            int r14 = (int) r0
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r7.put(r8, r14)
        L_0x014b:
            long r3 = r3 + r15
            r8 = r34
            r7 = 0
            goto L_0x011b
        L_0x0150:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Character Code greater than Integer.MAX_VALUE"
            r0.<init>(r1)
            throw r0
        L_0x0158:
            r34 = r8
            long r27 = r27 + r15
            r0 = 2
            r3 = 8
            r4 = 1
            r7 = 0
            r1 = r36
            goto L_0x00da
        L_0x0165:
            java.io.IOException r0 = new java.io.IOException
            java.lang.Long r1 = java.lang.Long.valueOf(r31)
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "0x%X"
            java.lang.String r1 = java.lang.String.format(r1, r2)
            java.lang.String r2 = "Invalid character code "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x0181:
            java.io.IOException r0 = new java.io.IOException
            java.lang.Long r1 = java.lang.Long.valueOf(r29)
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "0x%X"
            java.lang.String r1 = java.lang.String.format(r1, r2)
            java.lang.String r2 = "Invalid character code "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x019d:
            r34 = r8
            long r0 = r5.c()
            java.util.HashMap r3 = new java.util.HashMap
            r4 = r34
            r3.<init>(r4)
            r10.f14720c = r3
            if (r4 != 0) goto L_0x01b7
            java.lang.String r0 = "Subtable has no glyphs"
            com.microsoft.clarity.q.l.e(r0)
        L_0x01b3:
            r19 = r6
            goto L_0x00c2
        L_0x01b7:
            r7 = r17
            r3 = 0
        L_0x01ba:
            int r12 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r12 >= 0) goto L_0x01b3
            long r12 = r5.c()
            long r25 = r5.c()
            long r27 = r5.c()
            int r14 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            if (r14 < 0) goto L_0x01db
            int r14 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r14 > 0) goto L_0x01db
            int r14 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            if (r14 < 0) goto L_0x01df
            int r14 = (r12 > r19 ? 1 : (r12 == r19 ? 0 : -1))
            if (r14 <= 0) goto L_0x01db
            goto L_0x01df
        L_0x01db:
            r31 = r12
            goto L_0x0255
        L_0x01df:
            int r14 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r14 <= 0) goto L_0x01e7
            int r14 = (r25 > r12 ? 1 : (r25 == r12 ? 0 : -1))
            if (r14 < 0) goto L_0x0239
        L_0x01e7:
            int r14 = (r25 > r23 ? 1 : (r25 == r23 ? 0 : -1))
            if (r14 > 0) goto L_0x0239
            int r14 = (r25 > r21 ? 1 : (r25 == r21 ? 0 : -1))
            if (r14 < 0) goto L_0x01f3
            int r14 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r14 <= 0) goto L_0x0239
        L_0x01f3:
            r29 = r17
        L_0x01f5:
            long r31 = r25 - r12
            int r14 = (r29 > r31 ? 1 : (r29 == r31 ? 0 : -1))
            if (r14 > 0) goto L_0x0237
            r31 = r12
            long r11 = r27 + r29
            long r13 = (long) r4
            int r34 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r34 < 0) goto L_0x020a
            java.lang.String r11 = "Format 12 cmap contains an invalid glyph index"
            com.microsoft.clarity.q.l.e(r11)
            goto L_0x0237
        L_0x020a:
            long r13 = r31 + r29
            int r34 = (r13 > r23 ? 1 : (r13 == r23 ? 0 : -1))
            if (r34 <= 0) goto L_0x0215
            java.lang.String r34 = "Format 12 cmap contains character beyond UCS-4"
            com.microsoft.clarity.q.l.e(r34)
        L_0x0215:
            int r12 = (int) r11
            int r3 = java.lang.Math.max(r3, r12)
            int r11 = (int) r13
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            boolean r13 = r2.contains(r13)
            if (r13 == 0) goto L_0x0232
            java.util.HashMap r13 = r10.f14720c
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r13.put(r11, r12)
        L_0x0232:
            long r29 = r29 + r15
            r12 = r31
            goto L_0x01f5
        L_0x0237:
            long r7 = r7 + r15
            goto L_0x01ba
        L_0x0239:
            java.io.IOException r0 = new java.io.IOException
            java.lang.Long r1 = java.lang.Long.valueOf(r25)
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "0x%X"
            java.lang.String r1 = java.lang.String.format(r1, r2)
            java.lang.String r2 = "Invalid character code "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x0255:
            java.io.IOException r0 = new java.io.IOException
            java.lang.Long r1 = java.lang.Long.valueOf(r31)
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            r2[r3] = r1
            java.lang.String r1 = "0x%X"
            java.lang.String r1 = java.lang.String.format(r1, r2)
            java.lang.String r2 = "Invalid character code "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x0271:
            r4 = r8
            long r0 = r5.c()
            long r7 = r5.c()
            int r3 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r3 > 0) goto L_0x02b9
            int r3 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r3 < 0) goto L_0x0296
            int r3 = (r0 > r23 ? 1 : (r0 == r23 ? 0 : -1))
            if (r3 > 0) goto L_0x0296
            long r10 = r0 + r7
            int r3 = (r10 > r23 ? 1 : (r10 == r23 ? 0 : -1))
            if (r3 > 0) goto L_0x0296
            int r3 = (r10 > r21 ? 1 : (r10 == r21 ? 0 : -1))
            if (r3 < 0) goto L_0x01b3
            int r3 = (r10 > r19 ? 1 : (r10 == r19 ? 0 : -1))
            if (r3 <= 0) goto L_0x0296
            goto L_0x01b3
        L_0x0296:
            java.io.IOException r2 = new java.io.IOException
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Long r1 = java.lang.Long.valueOf(r7)
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r7 = 0
            r3[r7] = r0
            r0 = 1
            r3[r0] = r1
            java.lang.String r0 = "startCode: 0x%X, numChars: %d"
            java.lang.String r0 = java.lang.String.format(r0, r3)
            java.lang.String r1 = "Invalid character codes, "
            java.lang.String r0 = r1.concat(r0)
            r2.<init>(r0)
            throw r2
        L_0x02b9:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Invalid number of Characters"
            r0.<init>(r1)
            throw r0
        L_0x02c1:
            r4 = r8
            r0 = 8192(0x2000, float:1.14794E-41)
            int[] r1 = new int[r0]
            r3 = 0
        L_0x02c7:
            if (r3 >= r0) goto L_0x02d2
            int r8 = r5.a()
            r1[r3] = r8
            r8 = 1
            int r3 = r3 + r8
            goto L_0x02c7
        L_0x02d2:
            long r19 = r5.c()
            r21 = 65536(0x10000, double:3.2379E-319)
            int r3 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
            if (r3 > 0) goto L_0x03a6
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>(r4)
            r10.f14720c = r3
            if (r4 != 0) goto L_0x02ed
            java.lang.String r0 = "Subtable has no glyphs"
            com.microsoft.clarity.q.l.e(r0)
            goto L_0x01b3
        L_0x02ed:
            r21 = r17
        L_0x02ef:
            int r3 = (r21 > r19 ? 1 : (r21 == r19 ? 0 : -1))
            if (r3 >= 0) goto L_0x01b3
            long r23 = r5.c()
            long r25 = r5.c()
            long r27 = r5.c()
            int r3 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            if (r3 > 0) goto L_0x039e
            int r3 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            if (r3 > 0) goto L_0x039e
            r7 = r23
        L_0x0309:
            int r3 = (r7 > r25 ? 1 : (r7 == r25 ? 0 : -1))
            if (r3 > 0) goto L_0x0390
            int r3 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r3 > 0) goto L_0x0384
            int r3 = (int) r7
            r29 = 8
            int r11 = r3 / 8
            if (r11 >= r0) goto L_0x0378
            r11 = r1[r11]
            int r30 = r3 % 8
            r29 = 1
            int r30 = r29 << r30
            r11 = r11 & r30
            if (r11 != 0) goto L_0x0327
            r11 = r1
            r1 = r3
            goto L_0x0342
        L_0x0327:
            long r29 = r7 >> r14
            r31 = 55232(0xd7c0, double:2.7288E-319)
            long r29 = r29 + r31
            r31 = 1023(0x3ff, double:5.054E-321)
            long r31 = r7 & r31
            r34 = 56320(0xdc00, double:2.7826E-319)
            long r31 = r31 + r34
            long r29 = r29 << r14
            long r29 = r29 + r31
            r31 = -56613888(0xfffffffffca02400, double:NaN)
            r11 = r1
            long r0 = r29 + r31
            int r1 = (int) r0
        L_0x0342:
            long r29 = r7 - r23
            long r12 = r29 + r27
            long r14 = (long) r4
            int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r16 > 0) goto L_0x0370
            java.lang.Integer r14 = java.lang.Integer.valueOf(r1)
            boolean r14 = r2.contains(r14)
            if (r14 == 0) goto L_0x0363
            java.util.HashMap r14 = r10.f14720c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r13 = (int) r12
            java.lang.Integer r12 = java.lang.Integer.valueOf(r13)
            r14.put(r1, r12)
        L_0x0363:
            r12 = 1
            long r7 = r7 + r12
            r1 = r11
            r15 = r12
            r0 = 8192(0x2000, float:1.14794E-41)
            r12 = 2147483647(0x7fffffff, double:1.060997895E-314)
            r14 = 10
            goto L_0x0309
        L_0x0370:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "CMap contains an invalid glyph index"
            r0.<init>(r1)
            throw r0
        L_0x0378:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "[Sub Format 8] Invalid character code "
            java.lang.String r1 = A1.c.h(r7, r1)
            r0.<init>(r1)
            throw r0
        L_0x0384:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "[Sub Format 8] Invalid character code "
            java.lang.String r1 = A1.c.h(r7, r1)
            r0.<init>(r1)
            throw r0
        L_0x0390:
            r11 = r1
            r7 = r15
            long r21 = r21 + r7
            r0 = 8192(0x2000, float:1.14794E-41)
            r7 = 0
            r12 = 2147483647(0x7fffffff, double:1.060997895E-314)
            r14 = 10
            goto L_0x02ef
        L_0x039e:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Range invalid"
            r0.<init>(r1)
            throw r0
        L_0x03a6:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "CMap ( Subtype8 ) is invalid"
            r0.<init>(r1)
            throw r0
        L_0x03ae:
            r4 = r8
            int r0 = r5.d()
            int r1 = r5.d()
            if (r1 != 0) goto L_0x03bb
            goto L_0x01b3
        L_0x03bb:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>(r4)
            r10.f14720c = r3
            int[] r3 = r5.b(r1)
            r7 = 0
            r8 = 0
        L_0x03c8:
            if (r7 >= r1) goto L_0x01b3
            r11 = r3[r7]
            int r8 = java.lang.Math.max(r8, r11)
            int r11 = r0 + r7
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            boolean r12 = r2.contains(r12)
            if (r12 == 0) goto L_0x03eb
            java.util.HashMap r12 = r10.f14720c
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r13 = r3[r7]
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r12.put(r11, r13)
        L_0x03eb:
            r11 = 1
            int r7 = r7 + r11
            goto L_0x03c8
        L_0x03ee:
            r4 = r8
            int r0 = r5.d()
            r1 = 2
            int r0 = r0 / r1
            r5.d()
            r5.d()
            r5.d()
            int[] r1 = r5.b(r0)
            r5.d()
            int[] r3 = r5.b(r0)
            int[] r7 = r5.b(r0)
            int r8 = r5.f14712b
            long r12 = (long) r8
            int[] r8 = r5.b(r0)
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>(r4)
            r10.f14720c = r14
            r14 = 0
            r15 = 0
        L_0x041d:
            if (r14 >= r0) goto L_0x04ba
            r11 = r3[r14]
            r16 = r0
            r0 = r1[r14]
            r17 = r7[r14]
            r18 = r1
            r1 = r8[r14]
            r19 = r6
            r20 = r7
            long r6 = (long) r14
            r21 = 2
            long r6 = r6 * r21
            long r6 = r6 + r12
            r23 = r12
            long r12 = (long) r1
            long r6 = r6 + r12
            r12 = 65535(0xffff, float:9.1834E-41)
            if (r11 == r12) goto L_0x04ac
            if (r0 == r12) goto L_0x04ac
            r13 = r11
        L_0x0441:
            if (r13 > r0) goto L_0x04ac
            if (r1 != 0) goto L_0x046d
            int r25 = r13 + r17
            r26 = r0
            r0 = r25 & r12
            int r15 = java.lang.Math.max(r0, r15)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r13)
            boolean r12 = r2.contains(r12)
            if (r12 == 0) goto L_0x0469
            java.util.HashMap r12 = r10.f14720c
            r27 = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r12.put(r1, r0)
            goto L_0x046b
        L_0x0469:
            r27 = r1
        L_0x046b:
            r0 = 1
            goto L_0x04a3
        L_0x046d:
            r26 = r0
            r27 = r1
            int r0 = r13 - r11
            long r0 = (long) r0
            long r0 = r0 * r21
            long r0 = r0 + r6
            r5.a(r0)
            int r0 = r5.d()
            if (r0 == 0) goto L_0x046b
            int r0 = r0 + r17
            r1 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r1
            int r12 = java.lang.Math.max(r0, r15)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r13)
            boolean r15 = r2.contains(r15)
            if (r15 == 0) goto L_0x04a1
            java.util.HashMap r15 = r10.f14720c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r15.put(r1, r0)
        L_0x04a1:
            r15 = r12
            goto L_0x046b
        L_0x04a3:
            int r13 = r13 + r0
            r0 = r26
            r1 = r27
            r12 = 65535(0xffff, float:9.1834E-41)
            goto L_0x0441
        L_0x04ac:
            r0 = 1
            int r14 = r14 + r0
            r0 = r16
            r1 = r18
            r6 = r19
            r7 = r20
            r12 = r23
            goto L_0x041d
        L_0x04ba:
            r19 = r6
            java.util.HashMap r0 = r10.f14720c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x00c2
            java.lang.String r0 = "Cmap format 4 subtable is empty"
            com.microsoft.clarity.q.l.e(r0)
            goto L_0x00c2
        L_0x04cb:
            r19 = r6
            r4 = r8
            int[] r0 = new int[r12]
            r1 = 0
            r3 = 0
        L_0x04d2:
            if (r3 >= r12) goto L_0x04e4
            int r6 = r5.d()
            r0[r3] = r6
            r7 = 8
            int r6 = r6 / r7
            int r1 = java.lang.Math.max(r1, r6)
            r6 = 1
            int r3 = r3 + r6
            goto L_0x04d2
        L_0x04e4:
            r6 = 1
            int r0 = r1 + 1
            com.microsoft.clarity.f.a[] r3 = new com.microsoft.clarity.f.a[r0]
            r6 = 0
        L_0x04ea:
            if (r6 > r1) goto L_0x0521
            int r7 = r5.d()
            int r8 = r5.d()
            int r11 = r5.a()
            int r12 = r5.a()
            r13 = r11 | r12
            if (r13 < 0) goto L_0x051b
            r13 = 8
            int r11 = r11 << r13
            int r11 = r11 + r12
            short r11 = (short) r11
            int r12 = r5.d()
            int r14 = r0 - r6
            r15 = 1
            int r14 = r14 - r15
            int r14 = r14 * 8
            int r12 = r12 - r14
            r13 = 2
            int r12 = r12 - r13
            com.microsoft.clarity.f.a r14 = new com.microsoft.clarity.f.a
            r14.<init>(r7, r8, r11, r12)
            r3[r6] = r14
            int r6 = r6 + r15
            goto L_0x04ea
        L_0x051b:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        L_0x0521:
            r13 = 2
            int r0 = r5.f14712b
            long r6 = (long) r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r4)
            r10.f14720c = r0
            if (r4 != 0) goto L_0x0535
            java.lang.String r0 = "Subtable has no glyphs"
            com.microsoft.clarity.q.l.e(r0)
            goto L_0x00c2
        L_0x0535:
            r0 = 0
        L_0x0536:
            if (r0 > r1) goto L_0x00c2
            r8 = r3[r0]
            int r11 = r8.f14714a
            int r12 = r8.f14717d
            short r14 = r8.f14716c
            int r8 = r8.f14715b
            r15 = r14
            long r13 = (long) r12
            long r13 = r13 + r6
            r5.a(r13)
            r12 = 0
        L_0x0549:
            if (r12 >= r8) goto L_0x05b0
            r13 = 8
            int r14 = r0 << 8
            int r16 = r11 + r12
            int r14 = r16 + r14
            int r16 = r5.d()
            if (r16 <= 0) goto L_0x0563
            int r16 = r16 + r15
            r17 = 65536(0x10000, float:9.18355E-41)
            int r16 = r16 % r17
            if (r16 >= 0) goto L_0x0563
            int r16 = r16 + r17
        L_0x0563:
            r13 = r16
            if (r13 < r4) goto L_0x058e
            r16 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r17 = r3
            java.lang.String r3 = "GlyphId "
            r1.<init>(r3)
            r1.append(r13)
            java.lang.String r3 = " for charcode "
            r1.append(r3)
            r1.append(r14)
            java.lang.String r3 = " ignored, numGlyphs is "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.microsoft.clarity.q.l.e(r1)
        L_0x058c:
            r1 = 1
            goto L_0x05aa
        L_0x058e:
            r16 = r1
            r17 = r3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r14)
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L_0x058c
            java.util.HashMap r1 = r10.f14720c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r1.put(r3, r13)
            goto L_0x058c
        L_0x05aa:
            int r12 = r12 + r1
            r1 = r16
            r3 = r17
            goto L_0x0549
        L_0x05b0:
            r16 = r1
            r17 = r3
            r1 = 1
            int r0 = r0 + r1
            r1 = r16
            r13 = 2
            goto L_0x0536
        L_0x05bb:
            r19 = r6
            r4 = r8
            byte[] r0 = r5.a(r12)
            java.util.HashMap r1 = new java.util.HashMap
            int r3 = r0.length
            r1.<init>(r3)
            r10.f14720c = r1
            r3 = 0
        L_0x05cb:
            int r1 = r0.length
            if (r3 >= r1) goto L_0x00c2
            byte r1 = r0[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r6 = r2.contains(r6)
            if (r6 == 0) goto L_0x05e9
            java.util.HashMap r6 = r10.f14720c
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6.put(r7, r1)
        L_0x05e9:
            r1 = 1
            int r3 = r3 + r1
            goto L_0x05cb
        L_0x05ec:
            int r9 = r9 + r1
            r8 = r4
            r6 = r19
            r0 = 2
            r3 = 8
            r4 = 1
            r7 = 0
            r1 = r36
            goto L_0x0068
        L_0x05f9:
            r3 = r1
            r1 = 1
            r3.f14727e = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.f.c.a(com.microsoft.clarity.d.d):void");
    }
}
