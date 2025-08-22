package com.google.protobuf;

public final class z1 extends C0676i {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f14598c;

    public /* synthetic */ z1(int i6) {
        this.f14598c = i6;
    }

    public static int b0(long j, byte[] bArr, int i6, int i9) {
        if (i9 == 0) {
            C0676i iVar = B1.f14347a;
            if (i6 > -12) {
                return -1;
            }
            return i6;
        } else if (i9 == 1) {
            return B1.c(i6, y1.g(bArr, j));
        } else {
            if (i9 == 2) {
                return B1.d(i6, y1.g(bArr, j), y1.g(bArr, j + 1));
            }
            throw new AssertionError();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String K(byte[] r13, int r14, int r15) {
        /*
            r12 = this;
            r0 = 0
            r1 = 3
            r2 = 2
            r3 = 1
            int r4 = r12.f14598c
            switch(r4) {
                case 0: goto L_0x002e;
                default: goto L_0x0009;
            }
        L_0x0009:
            java.lang.String r0 = new java.lang.String
            java.nio.charset.Charset r1 = com.google.protobuf.C0690n0.f14517a
            r0.<init>(r13, r14, r15, r1)
            java.lang.String r2 = "�"
            boolean r2 = r0.contains(r2)
            if (r2 != 0) goto L_0x0019
            goto L_0x0028
        L_0x0019:
            byte[] r1 = r0.getBytes(r1)
            int r15 = r15 + r14
            byte[] r13 = java.util.Arrays.copyOfRange(r13, r14, r15)
            boolean r13 = java.util.Arrays.equals(r1, r13)
            if (r13 == 0) goto L_0x0029
        L_0x0028:
            return r0
        L_0x0029:
            com.google.protobuf.p0 r13 = com.google.protobuf.C0694p0.b()
            throw r13
        L_0x002e:
            r4 = r14 | r15
            int r5 = r13.length
            int r5 = r5 - r14
            int r5 = r5 - r15
            r4 = r4 | r5
            if (r4 < 0) goto L_0x00cb
            int r4 = r14 + r15
            char[] r15 = new char[r15]
            r5 = 0
        L_0x003b:
            if (r14 >= r4) goto L_0x004e
            byte r6 = r13[r14]
            boolean r7 = com.google.protobuf.C0676i.b(r6)
            if (r7 != 0) goto L_0x0046
            goto L_0x004e
        L_0x0046:
            int r14 = r14 + r3
            int r7 = r5 + 1
            char r6 = (char) r6
            r15[r5] = r6
            r5 = r7
            goto L_0x003b
        L_0x004e:
            r11 = r5
        L_0x004f:
            if (r14 >= r4) goto L_0x00c5
            int r5 = r14 + 1
            byte r6 = r13[r14]
            boolean r7 = com.google.protobuf.C0676i.b(r6)
            if (r7 == 0) goto L_0x0076
            int r14 = r11 + 1
            char r6 = (char) r6
            r15[r11] = r6
        L_0x0060:
            if (r5 >= r4) goto L_0x0073
            byte r6 = r13[r5]
            boolean r7 = com.google.protobuf.C0676i.b(r6)
            if (r7 != 0) goto L_0x006b
            goto L_0x0073
        L_0x006b:
            int r5 = r5 + r3
            int r7 = r14 + 1
            char r6 = (char) r6
            r15[r14] = r6
            r14 = r7
            goto L_0x0060
        L_0x0073:
            r11 = r14
            r14 = r5
            goto L_0x004f
        L_0x0076:
            r7 = -32
            if (r6 >= r7) goto L_0x008b
            if (r5 >= r4) goto L_0x0086
            int r14 = r14 + r2
            byte r5 = r13[r5]
            int r7 = r11 + 1
            com.google.protobuf.C0676i.c(r6, r5, r15, r11)
            r11 = r7
            goto L_0x004f
        L_0x0086:
            com.google.protobuf.p0 r13 = com.google.protobuf.C0694p0.b()
            throw r13
        L_0x008b:
            r7 = -16
            if (r6 >= r7) goto L_0x00a6
            int r7 = r4 + -1
            if (r5 >= r7) goto L_0x00a1
            int r7 = r14 + 2
            byte r5 = r13[r5]
            int r14 = r14 + r1
            byte r7 = r13[r7]
            int r8 = r11 + 1
            com.google.protobuf.C0676i.d(r6, r5, r7, r15, r11)
            r11 = r8
            goto L_0x004f
        L_0x00a1:
            com.google.protobuf.p0 r13 = com.google.protobuf.C0694p0.b()
            throw r13
        L_0x00a6:
            int r7 = r4 + -2
            if (r5 >= r7) goto L_0x00c0
            int r7 = r14 + 2
            byte r8 = r13[r5]
            int r5 = r14 + 3
            byte r7 = r13[r7]
            int r14 = r14 + 4
            byte r9 = r13[r5]
            r5 = r6
            r6 = r8
            r8 = r9
            r9 = r15
            r10 = r11
            com.google.protobuf.C0676i.a(r5, r6, r7, r8, r9, r10)
            int r11 = r11 + r2
            goto L_0x004f
        L_0x00c0:
            com.google.protobuf.p0 r13 = com.google.protobuf.C0694p0.b()
            throw r13
        L_0x00c5:
            java.lang.String r13 = new java.lang.String
            r13.<init>(r15, r0, r11)
            return r13
        L_0x00cb:
            java.lang.ArrayIndexOutOfBoundsException r4 = new java.lang.ArrayIndexOutOfBoundsException
            int r13 = r13.length
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r13
            r1[r3] = r14
            r1[r2] = r15
            java.lang.String r13 = "buffer length=%d, index=%d, size=%d"
            java.lang.String r13 = java.lang.String.format(r13, r1)
            r4.<init>(r13)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.z1.K(byte[], int, int):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String M(java.nio.ByteBuffer r24, int r25, int r26) {
        /*
            r23 = this;
            r0 = r25
            r1 = r26
            r2 = 2
            r3 = 0
            r4 = 1
            r5 = r23
            int r6 = r5.f14598c
            switch(r6) {
                case 0: goto L_0x0120;
                default: goto L_0x000e;
            }
        L_0x000e:
            r6 = r0 | r1
            int r7 = r24.limit()
            int r7 = r7 - r0
            int r7 = r7 - r1
            r6 = r6 | r7
            if (r6 < 0) goto L_0x00f8
            com.google.protobuf.x1 r6 = com.google.protobuf.y1.f14590c
            long r7 = com.google.protobuf.y1.f14594g
            r9 = r24
            long r6 = r6.j(r7, r9)
            long r8 = (long) r0
            long r6 = r6 + r8
            long r8 = (long) r1
            long r8 = r8 + r6
            char[] r0 = new char[r1]
            r1 = 0
        L_0x002a:
            r16 = 1
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 >= 0) goto L_0x0046
            com.google.protobuf.x1 r10 = com.google.protobuf.y1.f14590c
            byte r10 = r10.e(r6)
            boolean r11 = com.google.protobuf.C0676i.b(r10)
            if (r11 != 0) goto L_0x003d
            goto L_0x0046
        L_0x003d:
            long r6 = r6 + r16
            int r11 = r1 + 1
            char r10 = (char) r10
            r0[r1] = r10
            r1 = r11
            goto L_0x002a
        L_0x0046:
            int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r10 >= 0) goto L_0x00f2
            long r10 = r6 + r16
            com.google.protobuf.x1 r12 = com.google.protobuf.y1.f14590c
            byte r13 = r12.e(r6)
            boolean r14 = com.google.protobuf.C0676i.b(r13)
            if (r14 == 0) goto L_0x007b
            int r6 = r1 + 1
            char r7 = (char) r13
            r0[r1] = r7
        L_0x005d:
            int r1 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r1 >= 0) goto L_0x0077
            com.google.protobuf.x1 r1 = com.google.protobuf.y1.f14590c
            byte r1 = r1.e(r10)
            boolean r7 = com.google.protobuf.C0676i.b(r1)
            if (r7 != 0) goto L_0x006e
            goto L_0x0077
        L_0x006e:
            long r10 = r10 + r16
            int r7 = r6 + 1
            char r1 = (char) r1
            r0[r6] = r1
            r6 = r7
            goto L_0x005d
        L_0x0077:
            r1 = r6
            r6 = r10
            goto L_0x00e8
        L_0x007b:
            r14 = -32
            if (r13 >= r14) goto L_0x0081
            r14 = 1
            goto L_0x0082
        L_0x0081:
            r14 = 0
        L_0x0082:
            r18 = 2
            if (r14 == 0) goto L_0x009c
            int r14 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r14 >= 0) goto L_0x0097
            long r6 = r6 + r18
            byte r10 = r12.e(r10)
            int r11 = r1 + 1
            com.google.protobuf.C0676i.c(r13, r10, r0, r1)
            r1 = r11
            goto L_0x00e8
        L_0x0097:
            com.google.protobuf.p0 r0 = com.google.protobuf.C0694p0.b()
            throw r0
        L_0x009c:
            r14 = -16
            if (r13 >= r14) goto L_0x00a2
            r14 = 1
            goto L_0x00a3
        L_0x00a2:
            r14 = 0
        L_0x00a3:
            r20 = 3
            if (r14 == 0) goto L_0x00c5
            long r14 = r8 - r16
            int r22 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r22 >= 0) goto L_0x00c0
            long r14 = r6 + r18
            byte r10 = r12.e(r10)
            long r6 = r6 + r20
            byte r11 = r12.e(r14)
            int r12 = r1 + 1
            com.google.protobuf.C0676i.d(r13, r10, r11, r0, r1)
            r1 = r12
            goto L_0x00e8
        L_0x00c0:
            com.google.protobuf.p0 r0 = com.google.protobuf.C0694p0.b()
            throw r0
        L_0x00c5:
            long r14 = r8 - r18
            int r22 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r22 >= 0) goto L_0x00ed
            long r14 = r6 + r18
            byte r11 = r12.e(r10)
            long r4 = r6 + r20
            byte r14 = r12.e(r14)
            r19 = 4
            long r6 = r6 + r19
            byte r4 = r12.e(r4)
            r10 = r13
            r12 = r14
            r13 = r4
            r14 = r0
            r15 = r1
            com.google.protobuf.C0676i.a(r10, r11, r12, r13, r14, r15)
            int r1 = r1 + r2
        L_0x00e8:
            r5 = r23
            r4 = 1
            goto L_0x0046
        L_0x00ed:
            com.google.protobuf.p0 r0 = com.google.protobuf.C0694p0.b()
            throw r0
        L_0x00f2:
            java.lang.String r2 = new java.lang.String
            r2.<init>(r0, r3, r1)
            return r2
        L_0x00f8:
            r9 = r24
            java.lang.ArrayIndexOutOfBoundsException r4 = new java.lang.ArrayIndexOutOfBoundsException
            int r5 = r24.limit()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r25)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r26)
            r6 = 3
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r6[r3] = r5
            r3 = 1
            r6[r3] = r0
            r6[r2] = r1
            java.lang.String r0 = "buffer limit=%d, index=%d, limit=%d"
            java.lang.String r0 = java.lang.String.format(r0, r6)
            r4.<init>(r0)
            throw r4
        L_0x0120:
            r9 = r24
            java.lang.String r0 = com.google.protobuf.C0676i.L(r24, r25, r26)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.z1.M(java.nio.ByteBuffer, int, int):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003b A[LOOP:1: B:14:0x003b->B:38:0x00f6, LOOP_START, PHI: r2 r5 r10 r11 r12 
      PHI: (r2v10 int) = (r2v9 int), (r2v12 int) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r5v19 long) = (r5v18 long), (r5v20 long) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v15 java.lang.String) = (r10v14 java.lang.String), (r10v16 java.lang.String) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v2 java.lang.String) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r12v3 long) = (r12v2 long), (r12v4 long) binds: [B:12:0x0036, B:38:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int S(java.lang.String r24, byte[] r25, int r26, int r27) {
        /*
            r23 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r23
            r4 = r27
            int r5 = r3.f14598c
            switch(r5) {
                case 0: goto L_0x0160;
                default: goto L_0x000f;
            }
        L_0x000f:
            long r5 = (long) r2
            long r7 = (long) r4
            long r7 = r7 + r5
            int r9 = r24.length()
            java.lang.String r10 = " at index "
            java.lang.String r11 = "Failed writing "
            if (r9 > r4) goto L_0x013e
            int r12 = r1.length
            int r12 = r12 - r4
            if (r12 < r2) goto L_0x013e
            r2 = 0
        L_0x0021:
            r12 = 1
            r4 = 128(0x80, float:1.794E-43)
            if (r2 >= r9) goto L_0x0036
            char r14 = r0.charAt(r2)
            if (r14 >= r4) goto L_0x0036
            long r12 = r12 + r5
            byte r4 = (byte) r14
            com.google.protobuf.y1.l(r1, r5, r4)
            int r2 = r2 + 1
            r5 = r12
            goto L_0x0021
        L_0x0036:
            if (r2 != r9) goto L_0x003b
        L_0x0038:
            int r0 = (int) r5
            goto L_0x013d
        L_0x003b:
            if (r2 >= r9) goto L_0x0038
            char r14 = r0.charAt(r2)
            if (r14 >= r4) goto L_0x0053
            int r15 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r15 >= 0) goto L_0x0053
            long r15 = r5 + r12
            byte r14 = (byte) r14
            com.google.protobuf.y1.l(r1, r5, r14)
            r18 = r11
            r5 = r15
            r15 = r10
            goto L_0x00f6
        L_0x0053:
            r15 = 2048(0x800, float:2.87E-42)
            r16 = 2
            if (r14 >= r15) goto L_0x0077
            long r18 = r7 - r16
            int r15 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r15 > 0) goto L_0x0077
            r15 = r10
            r18 = r11
            long r10 = r5 + r12
            int r12 = r14 >>> 6
            r12 = r12 | 960(0x3c0, float:1.345E-42)
            byte r12 = (byte) r12
            com.google.protobuf.y1.l(r1, r5, r12)
            long r5 = r5 + r16
            r12 = r14 & 63
            r12 = r12 | r4
            byte r12 = (byte) r12
            com.google.protobuf.y1.l(r1, r10, r12)
            goto L_0x00f6
        L_0x0077:
            r15 = r10
            r18 = r11
            r10 = 57343(0xdfff, float:8.0355E-41)
            r11 = 55296(0xd800, float:7.7486E-41)
            r12 = 3
            if (r14 < r11) goto L_0x0086
            if (r10 >= r14) goto L_0x00ae
        L_0x0086:
            long r19 = r7 - r12
            int r21 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r21 > 0) goto L_0x00ae
            r19 = 1
            long r10 = r5 + r19
            int r12 = r14 >>> 12
            r12 = r12 | 480(0x1e0, float:6.73E-43)
            byte r12 = (byte) r12
            com.google.protobuf.y1.l(r1, r5, r12)
            long r12 = r5 + r16
            int r16 = r14 >>> 6
            r3 = r16 & 63
            r3 = r3 | r4
            byte r3 = (byte) r3
            com.google.protobuf.y1.l(r1, r10, r3)
            r10 = 3
            long r5 = r5 + r10
            r3 = r14 & 63
            r3 = r3 | r4
            byte r3 = (byte) r3
            com.google.protobuf.y1.l(r1, r12, r3)
            goto L_0x00f6
        L_0x00ae:
            r12 = 4
            long r21 = r7 - r12
            int r3 = (r5 > r21 ? 1 : (r5 == r21 ? 0 : -1))
            if (r3 > 0) goto L_0x010a
            int r3 = r2 + 1
            if (r3 == r9) goto L_0x0102
            char r2 = r0.charAt(r3)
            boolean r10 = java.lang.Character.isSurrogatePair(r14, r2)
            if (r10 == 0) goto L_0x0101
            int r2 = java.lang.Character.toCodePoint(r14, r2)
            r10 = 1
            long r12 = r5 + r10
            int r14 = r2 >>> 18
            r14 = r14 | 240(0xf0, float:3.36E-43)
            byte r14 = (byte) r14
            com.google.protobuf.y1.l(r1, r5, r14)
            long r10 = r5 + r16
            int r14 = r2 >>> 12
            r14 = r14 & 63
            r14 = r14 | r4
            byte r14 = (byte) r14
            com.google.protobuf.y1.l(r1, r12, r14)
            r12 = 3
            long r12 = r12 + r5
            int r14 = r2 >>> 6
            r14 = r14 & 63
            r14 = r14 | r4
            byte r14 = (byte) r14
            com.google.protobuf.y1.l(r1, r10, r14)
            r10 = 4
            long r5 = r5 + r10
            r2 = r2 & 63
            r2 = r2 | r4
            byte r2 = (byte) r2
            com.google.protobuf.y1.l(r1, r12, r2)
            r2 = r3
        L_0x00f6:
            int r2 = r2 + 1
            r3 = r23
            r10 = r15
            r11 = r18
            r12 = 1
            goto L_0x003b
        L_0x0101:
            r2 = r3
        L_0x0102:
            com.google.protobuf.A1 r0 = new com.google.protobuf.A1
            int r2 = r2 + -1
            r0.<init>(r2, r9)
            throw r0
        L_0x010a:
            if (r11 > r14) goto L_0x0122
            if (r14 > r10) goto L_0x0122
            int r1 = r2 + 1
            if (r1 == r9) goto L_0x011c
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isSurrogatePair(r14, r0)
            if (r0 != 0) goto L_0x0122
        L_0x011c:
            com.google.protobuf.A1 r0 = new com.google.protobuf.A1
            r0.<init>(r2, r9)
            throw r0
        L_0x0122:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r3 = r18
            r1.<init>(r3)
            r1.append(r14)
            r7 = r15
            r1.append(r7)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x013d:
            return r0
        L_0x013e:
            r7 = r10
            r3 = r11
            java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r3)
            int r9 = r9 + -1
            char r0 = r0.charAt(r9)
            r5.append(r0)
            r5.append(r7)
            int r0 = r2 + r4
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r1.<init>(r0)
            throw r1
        L_0x0160:
            int r3 = r24.length()
            int r4 = r4 + r2
            r5 = 0
        L_0x0166:
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r3) goto L_0x017a
            int r7 = r5 + r2
            if (r7 >= r4) goto L_0x017a
            char r8 = r0.charAt(r5)
            if (r8 >= r6) goto L_0x017a
            byte r6 = (byte) r8
            r1[r7] = r6
            int r5 = r5 + 1
            goto L_0x0166
        L_0x017a:
            if (r5 != r3) goto L_0x0180
            int r0 = r2 + r3
            goto L_0x025d
        L_0x0180:
            int r2 = r2 + r5
        L_0x0181:
            if (r5 >= r3) goto L_0x025c
            char r7 = r0.charAt(r5)
            if (r7 >= r6) goto L_0x0193
            if (r2 >= r4) goto L_0x0193
            int r8 = r2 + 1
            byte r7 = (byte) r7
            r1[r2] = r7
            r2 = r8
            goto L_0x0217
        L_0x0193:
            r8 = 2048(0x800, float:2.87E-42)
            if (r7 >= r8) goto L_0x01ad
            int r8 = r4 + -2
            if (r2 > r8) goto L_0x01ad
            int r8 = r2 + 1
            int r9 = r7 >>> 6
            r9 = r9 | 960(0x3c0, float:1.345E-42)
            byte r9 = (byte) r9
            r1[r2] = r9
            int r2 = r2 + 2
            r7 = r7 & 63
            r7 = r7 | r6
            byte r7 = (byte) r7
            r1[r8] = r7
            goto L_0x0217
        L_0x01ad:
            r8 = 57343(0xdfff, float:8.0355E-41)
            r9 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r9) goto L_0x01b7
            if (r8 >= r7) goto L_0x01d7
        L_0x01b7:
            int r10 = r4 + -3
            if (r2 > r10) goto L_0x01d7
            int r8 = r2 + 1
            int r9 = r7 >>> 12
            r9 = r9 | 480(0x1e0, float:6.73E-43)
            byte r9 = (byte) r9
            r1[r2] = r9
            int r9 = r2 + 2
            int r10 = r7 >>> 6
            r10 = r10 & 63
            r10 = r10 | r6
            byte r10 = (byte) r10
            r1[r8] = r10
            int r2 = r2 + 3
            r7 = r7 & 63
            r7 = r7 | r6
            byte r7 = (byte) r7
            r1[r9] = r7
            goto L_0x0217
        L_0x01d7:
            int r10 = r4 + -4
            if (r2 > r10) goto L_0x0224
            int r8 = r5 + 1
            int r9 = r24.length()
            if (r8 == r9) goto L_0x021c
            char r5 = r0.charAt(r8)
            boolean r9 = java.lang.Character.isSurrogatePair(r7, r5)
            if (r9 == 0) goto L_0x021b
            int r5 = java.lang.Character.toCodePoint(r7, r5)
            int r7 = r2 + 1
            int r9 = r5 >>> 18
            r9 = r9 | 240(0xf0, float:3.36E-43)
            byte r9 = (byte) r9
            r1[r2] = r9
            int r9 = r2 + 2
            int r10 = r5 >>> 12
            r10 = r10 & 63
            r10 = r10 | r6
            byte r10 = (byte) r10
            r1[r7] = r10
            int r7 = r2 + 3
            int r10 = r5 >>> 6
            r10 = r10 & 63
            r10 = r10 | r6
            byte r10 = (byte) r10
            r1[r9] = r10
            int r2 = r2 + 4
            r5 = r5 & 63
            r5 = r5 | r6
            byte r5 = (byte) r5
            r1[r7] = r5
            r5 = r8
        L_0x0217:
            int r5 = r5 + 1
            goto L_0x0181
        L_0x021b:
            r5 = r8
        L_0x021c:
            com.google.protobuf.A1 r0 = new com.google.protobuf.A1
            int r5 = r5 + -1
            r0.<init>(r5, r3)
            throw r0
        L_0x0224:
            if (r9 > r7) goto L_0x0240
            if (r7 > r8) goto L_0x0240
            int r1 = r5 + 1
            int r4 = r24.length()
            if (r1 == r4) goto L_0x023a
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isSurrogatePair(r7, r0)
            if (r0 != 0) goto L_0x0240
        L_0x023a:
            com.google.protobuf.A1 r0 = new com.google.protobuf.A1
            r0.<init>(r5, r3)
            throw r0
        L_0x0240:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed writing "
            r1.<init>(r3)
            r1.append(r7)
            java.lang.String r3 = " at index "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x025c:
            r0 = r2
        L_0x025d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.z1.S(java.lang.String, byte[], int, int):int");
    }

    public final int X(byte[] bArr, int i6, int i9) {
        int i10;
        int i11;
        byte b9;
        byte[] bArr2 = bArr;
        int i12 = i6;
        int i13 = i9;
        int i14 = -1;
        int i15 = 2;
        switch (this.f14598c) {
            case 0:
                while (i10 < i13 && bArr2[i10] >= 0) {
                    i12 = i10 + 1;
                }
                if (i10 < i13) {
                    while (i10 < i13) {
                        int i16 = i10 + 1;
                        byte b10 = bArr2[i10];
                        if (b10 >= 0) {
                            i10 = i16;
                        } else if (b10 >= -32) {
                            if (b10 < -16) {
                                if (i16 >= i13 - 1) {
                                    return B1.a(bArr2, i16, i13);
                                }
                                int i17 = i10 + 2;
                                byte b11 = bArr2[i16];
                                if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                                    i10 += 3;
                                    if (bArr2[i17] > -65) {
                                    }
                                }
                            } else if (i16 >= i13 - 2) {
                                return B1.a(bArr2, i16, i13);
                            } else {
                                int i18 = i10 + 2;
                                byte b12 = bArr2[i16];
                                if (b12 <= -65) {
                                    if ((((b12 + 112) + (b10 << 28)) >> 30) == 0) {
                                        int i19 = i10 + 3;
                                        if (bArr2[i18] <= -65) {
                                            i10 += 4;
                                            if (bArr2[i19] > -65) {
                                            }
                                        }
                                    }
                                }
                            }
                            return -1;
                        } else if (i16 >= i13) {
                            return b10;
                        } else {
                            if (b10 >= -62) {
                                i10 += 2;
                                if (bArr2[i16] > -65) {
                                }
                            }
                            return -1;
                        }
                    }
                }
                return 0;
            default:
                if (((bArr2.length - i13) | i12 | i13) >= 0) {
                    long j = (long) i12;
                    int i20 = (int) (((long) i13) - j);
                    if (i20 < 16) {
                        i11 = 0;
                    } else {
                        int i21 = 8 - (((int) j) & 7);
                        long j5 = j;
                        i11 = 0;
                        while (true) {
                            if (i11 < i21) {
                                long j9 = j5 + 1;
                                if (y1.g(bArr2, j5) >= 0) {
                                    i11++;
                                    j5 = j9;
                                }
                            } else {
                                while (true) {
                                    int i22 = i11 + 8;
                                    if (i22 <= i20) {
                                        if ((y1.f14590c.j(y1.f14593f + j5, bArr2) & -9187201950435737472L) == 0) {
                                            j5 += 8;
                                            i11 = i22;
                                        }
                                    }
                                }
                                while (true) {
                                    if (i11 < i20) {
                                        long j10 = j5 + 1;
                                        if (y1.g(bArr2, j5) >= 0) {
                                            i11++;
                                            j5 = j10;
                                        }
                                    } else {
                                        i11 = i20;
                                    }
                                }
                            }
                        }
                    }
                    int i23 = i20 - i11;
                    long j11 = j + ((long) i11);
                    while (true) {
                        byte b13 = 0;
                        while (true) {
                            if (i23 > 0) {
                                long j12 = j11 + 1;
                                b13 = y1.g(bArr2, j11);
                                if (b13 >= 0) {
                                    i23 += i14;
                                    j11 = j12;
                                } else {
                                    j11 = j12;
                                }
                            }
                        }
                        if (i23 == 0) {
                            return 0;
                        }
                        int i24 = i23 - 1;
                        if (b13 < -32) {
                            if (i24 == 0) {
                                return b13;
                            }
                            i23 -= 2;
                            if (b13 >= -62) {
                                long j13 = j11 + 1;
                                if (y1.g(bArr2, j11) <= -65) {
                                    j11 = j13;
                                    i14 = -1;
                                    i15 = 2;
                                }
                            }
                        } else if (b13 < -16) {
                            if (i24 < i15) {
                                return b0(j11, bArr2, b13, i24);
                            }
                            i23 -= 3;
                            long j14 = j11 + 1;
                            byte g5 = y1.g(bArr2, j11);
                            if (g5 <= -65) {
                                if (b13 == -32) {
                                    b9 = -96;
                                    if (g5 < -96) {
                                    }
                                } else {
                                    b9 = -96;
                                }
                                long j15 = j14;
                                if (b13 != -19 || g5 < b9) {
                                    j11 += 2;
                                    if (y1.g(bArr2, j15) <= -65) {
                                        i14 = -1;
                                        i15 = 2;
                                    }
                                }
                            }
                        } else if (i24 < 3) {
                            return b0(j11, bArr2, b13, i24);
                        } else {
                            i23 -= 4;
                            long j16 = j11 + 1;
                            byte g9 = y1.g(bArr2, j11);
                            if (g9 <= -65) {
                                if ((((g9 + 112) + (b13 << 28)) >> 30) == 0) {
                                    long j17 = 2 + j11;
                                    if (y1.g(bArr2, j16) <= -65) {
                                        j11 += 3;
                                        if (y1.g(bArr2, j17) <= -65) {
                                            i14 = -1;
                                            i15 = 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return -1;
                }
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(bArr2.length), Integer.valueOf(i6), Integer.valueOf(i9)}));
        }
    }
}
