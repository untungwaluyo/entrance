package P8;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final b[] f4659a;

    /* renamed from: b  reason: collision with root package name */
    public d[] f4660b = new d[16];

    public e(b[] bVarArr) {
        this.f4659a = bVarArr;
    }

    public final e a(int i6) {
        b[] bVarArr = this.f4659a;
        int length = bVarArr.length;
        if (i6 < length) {
            b[] bVarArr2 = new b[(length - 1)];
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                if (i10 != i6) {
                    bVarArr2[i9] = bVarArr[i10];
                    i9++;
                }
            }
            return new e(bVarArr2);
        }
        throw new IndexOutOfBoundsException();
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0105 A[EDGE_INSN: B:93:0x0105->B:67:0x0105 ?: BREAK  , SYNTHETIC] */
    public final P8.b b(java.lang.Class r14) {
        /*
            r13 = this;
            P8.d[] r0 = r13.f4660b
            int r1 = r0.length
            r2 = 0
            if (r14 != 0) goto L_0x0007
            goto L_0x001d
        L_0x0007:
            int r3 = r14.hashCode()
            int r4 = r1 + -1
            r3 = r3 & r4
        L_0x000e:
            r4 = r0[r3]
            if (r4 == 0) goto L_0x001f
            java.lang.Class r5 = r4.f4657a
            if (r5 != r14) goto L_0x0019
            P8.b r14 = r4.f4658b
            return r14
        L_0x0019:
            int r3 = r3 + 1
            if (r3 < r1) goto L_0x000e
        L_0x001d:
            r3 = 0
            goto L_0x000e
        L_0x001f:
            P8.b[] r4 = r13.f4659a
            int r5 = r4.length
            r7 = r13
            r6 = r5
        L_0x0024:
            int r5 = r5 + -1
            if (r5 < 0) goto L_0x0044
            r8 = r4[r5]
            java.lang.Class r9 = r8.b()
            if (r9 != r14) goto L_0x0032
            goto L_0x00cc
        L_0x0032:
            if (r9 == 0) goto L_0x003c
            if (r14 == 0) goto L_0x0024
            boolean r8 = r9.isAssignableFrom(r14)
            if (r8 != 0) goto L_0x0024
        L_0x003c:
            P8.e r7 = r7.a(r5)
            P8.b[] r4 = r7.f4659a
            int r6 = r4.length
            goto L_0x0024
        L_0x0044:
            r8 = 0
            if (r14 == 0) goto L_0x00cc
            if (r6 != 0) goto L_0x004b
            goto L_0x00cc
        L_0x004b:
            r5 = 1
            if (r6 != r5) goto L_0x0052
            r8 = r4[r2]
            goto L_0x00cc
        L_0x0052:
            r9 = r7
            r7 = r6
        L_0x0054:
            int r6 = r6 + -1
            if (r6 < 0) goto L_0x007f
            r10 = r4[r6]
            java.lang.Class r10 = r10.b()
            r11 = r9
            r9 = r7
        L_0x0060:
            int r7 = r7 + -1
            if (r7 < 0) goto L_0x007c
            if (r7 == r6) goto L_0x0060
            r12 = r4[r7]
            java.lang.Class r12 = r12.b()
            boolean r12 = r12.isAssignableFrom(r10)
            if (r12 == 0) goto L_0x0060
            P8.e r11 = r11.a(r7)
            P8.b[] r4 = r11.f4659a
            int r9 = r4.length
            int r6 = r9 + -1
            goto L_0x0060
        L_0x007c:
            r7 = r9
            r9 = r11
            goto L_0x0054
        L_0x007f:
            if (r7 != r5) goto L_0x0084
            r8 = r4[r2]
            goto L_0x00cc
        L_0x0084:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to find best converter for type \""
            r0.<init>(r1)
            java.lang.String r14 = r14.getName()
            r0.append(r14)
            java.lang.String r14 = "\" from remaining set: "
            r0.append(r14)
        L_0x0097:
            if (r2 >= r7) goto L_0x00c2
            r14 = r4[r2]
            java.lang.Class r1 = r14.b()
            java.lang.Class r14 = r14.getClass()
            java.lang.String r14 = r14.getName()
            r0.append(r14)
            r14 = 91
            r0.append(r14)
            if (r1 != 0) goto L_0x00b3
            r14 = r8
            goto L_0x00b7
        L_0x00b3:
            java.lang.String r14 = r1.getName()
        L_0x00b7:
            r0.append(r14)
            java.lang.String r14 = "], "
            r0.append(r14)
            int r2 = r2 + 1
            goto L_0x0097
        L_0x00c2:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L_0x00cc:
            P8.d r4 = new P8.d
            r4.<init>(r14, r8)
            java.lang.Object r14 = r0.clone()
            P8.d[] r14 = (P8.d[]) r14
            r14[r3] = r4
            r0 = 0
        L_0x00da:
            if (r0 >= r1) goto L_0x00e6
            r3 = r14[r0]
            if (r3 != 0) goto L_0x00e3
            r13.f4660b = r14
            return r8
        L_0x00e3:
            int r0 = r0 + 1
            goto L_0x00da
        L_0x00e6:
            int r0 = r1 << 1
            P8.d[] r3 = new P8.d[r0]
            r4 = 0
        L_0x00eb:
            if (r4 >= r1) goto L_0x010a
            r5 = r14[r4]
            java.lang.Class r6 = r5.f4657a
            if (r6 != 0) goto L_0x00f4
            goto L_0x0103
        L_0x00f4:
            int r6 = r6.hashCode()
            int r7 = r0 + -1
            r6 = r6 & r7
        L_0x00fb:
            r7 = r3[r6]
            if (r7 == 0) goto L_0x0105
            int r6 = r6 + 1
            if (r6 < r0) goto L_0x00fb
        L_0x0103:
            r6 = 0
            goto L_0x00fb
        L_0x0105:
            r3[r6] = r5
            int r4 = r4 + 1
            goto L_0x00eb
        L_0x010a:
            r13.f4660b = r3
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: P8.e.b(java.lang.Class):P8.b");
    }
}
