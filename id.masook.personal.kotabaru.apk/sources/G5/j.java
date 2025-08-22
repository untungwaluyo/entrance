package G5;

public final class j {

    /* renamed from: e  reason: collision with root package name */
    public static final double[] f1498e = new double[128];

    /* renamed from: a  reason: collision with root package name */
    public char f1499a;

    /* renamed from: b  reason: collision with root package name */
    public String f1500b;

    /* renamed from: c  reason: collision with root package name */
    public int f1501c;

    /* renamed from: d  reason: collision with root package name */
    public int f1502d;

    static {
        int i6 = 0;
        while (true) {
            double[] dArr = f1498e;
            if (i6 < dArr.length) {
                dArr[i6] = Math.pow(10.0d, (double) i6);
                i6++;
            } else {
                return;
            }
        }
    }

    public static void c(char c9) {
        throw new RuntimeException("Unexpected char '" + c9 + "'.");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002e, code lost:
        r6 = b();
        r0.f1499a = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0034, code lost:
        if (r6 == '.') goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0036, code lost:
        if (r6 == 'E') goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0038, code lost:
        if (r6 == 'e') goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003a, code lost:
        switch(r6) {
            case 48: goto L_0x002e;
            case 49: goto L_0x003f;
            case 50: goto L_0x003f;
            case 51: goto L_0x003f;
            case 52: goto L_0x003f;
            case 53: goto L_0x003f;
            case 54: goto L_0x003f;
            case 55: goto L_0x003f;
            case 56: goto L_0x003f;
            case 57: goto L_0x003f;
            default: goto L_0x003d;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003f, code lost:
        r6 = 0;
        r12 = 0;
        r13 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0042, code lost:
        if (r6 >= 9) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0044, code lost:
        r6 = r6 + 1;
        r13 = (r13 * 10) + (r0.f1499a - '0');
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004e, code lost:
        r12 = r12 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0050, code lost:
        r14 = b();
        r0.f1499a = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0056, code lost:
        switch(r14) {
            case 48: goto L_0x0042;
            case 49: goto L_0x0042;
            case 50: goto L_0x0042;
            case 51: goto L_0x0042;
            case 52: goto L_0x0042;
            case 53: goto L_0x0042;
            case 54: goto L_0x0042;
            case 55: goto L_0x0042;
            case 56: goto L_0x0042;
            case 57: goto L_0x0042;
            default: goto L_0x0059;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0059, code lost:
        r14 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005b, code lost:
        r6 = 0;
        r12 = 0;
        r13 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0086, code lost:
        if (r14 == false) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00cd, code lost:
        r3 = b();
        r0.f1499a = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00d3, code lost:
        switch(r3) {
            case 48: goto L_0x00cd;
            case 49: goto L_0x00d7;
            case 50: goto L_0x00d7;
            case 51: goto L_0x00d7;
            case 52: goto L_0x00d7;
            case 53: goto L_0x00d7;
            case 54: goto L_0x00d7;
            case 55: goto L_0x00d7;
            case 56: goto L_0x00d7;
            case 57: goto L_0x00d7;
            default: goto L_0x00d6;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00d7, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00d9, code lost:
        if (r5 >= 3) goto L_0x00e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00db, code lost:
        r5 = r5 + 1;
        r3 = (r0.f1499a - '0') + (r3 * 10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00e5, code lost:
        r4 = b();
        r0.f1499a = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00eb, code lost:
        switch(r4) {
            case 48: goto L_0x00d8;
            case 49: goto L_0x00d8;
            case 50: goto L_0x00d8;
            case 51: goto L_0x00d8;
            case 52: goto L_0x00d8;
            case 53: goto L_0x00d8;
            case 54: goto L_0x00d8;
            case 55: goto L_0x00d8;
            case 56: goto L_0x00d8;
            case 57: goto L_0x00d8;
            default: goto L_0x00ee;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00ee, code lost:
        r5 = r3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007b A[LOOP_START, PHI: r12 
      PHI: (r12v6 int) = (r12v0 int), (r12v7 int) binds: [B:31:0x0079, B:33:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008a A[LOOP_START, PHI: r6 r12 r13 
      PHI: (r6v4 int) = (r6v1 int), (r6v5 int) binds: [B:98:0x008a, B:38:0x009e] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r12v3 int) = (r12v2 int), (r12v4 int) binds: [B:98:0x008a, B:38:0x009e] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r13v6 int) = (r13v0 int), (r13v7 int) binds: [B:98:0x008a, B:38:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float a() {
        /*
            r17 = this;
            r0 = r17
            r17.e()
            char r1 = r0.f1499a
            r2 = 1
            r3 = 45
            r4 = 43
            r5 = 0
            if (r1 == r4) goto L_0x0015
            if (r1 == r3) goto L_0x0013
            r1 = 1
            goto L_0x001c
        L_0x0013:
            r1 = 0
            goto L_0x0016
        L_0x0015:
            r1 = 1
        L_0x0016:
            char r6 = r17.b()
            r0.f1499a = r6
        L_0x001c:
            char r6 = r0.f1499a
            r7 = 9
            r8 = 101(0x65, float:1.42E-43)
            r9 = 69
            r10 = 46
            r11 = 0
            switch(r6) {
                case 46: goto L_0x005f;
                case 47: goto L_0x002a;
                case 48: goto L_0x002e;
                case 49: goto L_0x003f;
                case 50: goto L_0x003f;
                case 51: goto L_0x003f;
                case 52: goto L_0x003f;
                case 53: goto L_0x003f;
                case 54: goto L_0x003f;
                case 55: goto L_0x003f;
                case 56: goto L_0x003f;
                case 57: goto L_0x003f;
                default: goto L_0x002a;
            }
        L_0x002a:
            r11 = 2143289344(0x7fc00000, float:NaN)
            goto L_0x0126
        L_0x002e:
            char r6 = r17.b()
            r0.f1499a = r6
            if (r6 == r10) goto L_0x005b
            if (r6 == r9) goto L_0x005b
            if (r6 == r8) goto L_0x005b
            switch(r6) {
                case 48: goto L_0x002e;
                case 49: goto L_0x003f;
                case 50: goto L_0x003f;
                case 51: goto L_0x003f;
                case 52: goto L_0x003f;
                case 53: goto L_0x003f;
                case 54: goto L_0x003f;
                case 55: goto L_0x003f;
                case 56: goto L_0x003f;
                case 57: goto L_0x003f;
                default: goto L_0x003d;
            }
        L_0x003d:
            goto L_0x0126
        L_0x003f:
            r6 = 0
            r12 = 0
            r13 = 0
        L_0x0042:
            if (r6 >= r7) goto L_0x004e
            int r6 = r6 + 1
            int r13 = r13 * 10
            char r14 = r0.f1499a
            int r14 = r14 + -48
            int r13 = r13 + r14
            goto L_0x0050
        L_0x004e:
            int r12 = r12 + 1
        L_0x0050:
            char r14 = r17.b()
            r0.f1499a = r14
            switch(r14) {
                case 48: goto L_0x0042;
                case 49: goto L_0x0042;
                case 50: goto L_0x0042;
                case 51: goto L_0x0042;
                case 52: goto L_0x0042;
                case 53: goto L_0x0042;
                case 54: goto L_0x0042;
                case 55: goto L_0x0042;
                case 56: goto L_0x0042;
                case 57: goto L_0x0042;
                default: goto L_0x0059;
            }
        L_0x0059:
            r14 = 1
            goto L_0x0063
        L_0x005b:
            r6 = 0
            r12 = 0
            r13 = 0
            goto L_0x0059
        L_0x005f:
            r6 = 0
            r12 = 0
            r13 = 0
            r14 = 0
        L_0x0063:
            char r15 = r0.f1499a
            r16 = 0
            if (r15 != r10) goto L_0x00a1
            char r10 = r17.b()
            r0.f1499a = r10
            switch(r10) {
                case 48: goto L_0x0079;
                case 49: goto L_0x008a;
                case 50: goto L_0x008a;
                case 51: goto L_0x008a;
                case 52: goto L_0x008a;
                case 53: goto L_0x008a;
                case 54: goto L_0x008a;
                case 55: goto L_0x008a;
                case 56: goto L_0x008a;
                case 57: goto L_0x008a;
                default: goto L_0x0072;
            }
        L_0x0072:
            if (r14 == 0) goto L_0x0075
            goto L_0x00a1
        L_0x0075:
            c(r10)
            throw r16
        L_0x0079:
            if (r6 != 0) goto L_0x008a
        L_0x007b:
            char r10 = r17.b()
            r0.f1499a = r10
            int r12 = r12 + -1
            switch(r10) {
                case 48: goto L_0x007b;
                case 49: goto L_0x008a;
                case 50: goto L_0x008a;
                case 51: goto L_0x008a;
                case 52: goto L_0x008a;
                case 53: goto L_0x008a;
                case 54: goto L_0x008a;
                case 55: goto L_0x008a;
                case 56: goto L_0x008a;
                case 57: goto L_0x008a;
                default: goto L_0x0086;
            }
        L_0x0086:
            if (r14 != 0) goto L_0x00a1
            goto L_0x0126
        L_0x008a:
            if (r6 >= r7) goto L_0x0098
            int r6 = r6 + 1
            int r13 = r13 * 10
            char r10 = r0.f1499a
            int r10 = r10 + -48
            int r10 = r10 + r13
            int r12 = r12 + -1
            r13 = r10
        L_0x0098:
            char r10 = r17.b()
            r0.f1499a = r10
            switch(r10) {
                case 48: goto L_0x008a;
                case 49: goto L_0x008a;
                case 50: goto L_0x008a;
                case 51: goto L_0x008a;
                case 52: goto L_0x008a;
                case 53: goto L_0x008a;
                case 54: goto L_0x008a;
                case 55: goto L_0x008a;
                case 56: goto L_0x008a;
                case 57: goto L_0x008a;
                default: goto L_0x00a1;
            }
        L_0x00a1:
            char r6 = r0.f1499a
            if (r6 == r9) goto L_0x00a8
            if (r6 == r8) goto L_0x00a8
            goto L_0x00ef
        L_0x00a8:
            char r6 = r17.b()
            r0.f1499a = r6
            if (r6 == r4) goto L_0x00ba
            if (r6 == r3) goto L_0x00b9
            switch(r6) {
                case 48: goto L_0x00c7;
                case 49: goto L_0x00c7;
                case 50: goto L_0x00c7;
                case 51: goto L_0x00c7;
                case 52: goto L_0x00c7;
                case 53: goto L_0x00c7;
                case 54: goto L_0x00c7;
                case 55: goto L_0x00c7;
                case 56: goto L_0x00c7;
                case 57: goto L_0x00c7;
                default: goto L_0x00b5;
            }
        L_0x00b5:
            c(r6)
            throw r16
        L_0x00b9:
            r2 = 0
        L_0x00ba:
            char r3 = r17.b()
            r0.f1499a = r3
            switch(r3) {
                case 48: goto L_0x00c7;
                case 49: goto L_0x00c7;
                case 50: goto L_0x00c7;
                case 51: goto L_0x00c7;
                case 52: goto L_0x00c7;
                case 53: goto L_0x00c7;
                case 54: goto L_0x00c7;
                case 55: goto L_0x00c7;
                case 56: goto L_0x00c7;
                case 57: goto L_0x00c7;
                default: goto L_0x00c3;
            }
        L_0x00c3:
            c(r3)
            throw r16
        L_0x00c7:
            char r3 = r0.f1499a
            switch(r3) {
                case 48: goto L_0x00cd;
                case 49: goto L_0x00d7;
                case 50: goto L_0x00d7;
                case 51: goto L_0x00d7;
                case 52: goto L_0x00d7;
                case 53: goto L_0x00d7;
                case 54: goto L_0x00d7;
                case 55: goto L_0x00d7;
                case 56: goto L_0x00d7;
                case 57: goto L_0x00d7;
                default: goto L_0x00cc;
            }
        L_0x00cc:
            goto L_0x00ef
        L_0x00cd:
            char r3 = r17.b()
            r0.f1499a = r3
            switch(r3) {
                case 48: goto L_0x00cd;
                case 49: goto L_0x00d7;
                case 50: goto L_0x00d7;
                case 51: goto L_0x00d7;
                case 52: goto L_0x00d7;
                case 53: goto L_0x00d7;
                case 54: goto L_0x00d7;
                case 55: goto L_0x00d7;
                case 56: goto L_0x00d7;
                case 57: goto L_0x00d7;
                default: goto L_0x00d6;
            }
        L_0x00d6:
            goto L_0x00ef
        L_0x00d7:
            r3 = 0
        L_0x00d8:
            r4 = 3
            if (r5 >= r4) goto L_0x00e5
            int r5 = r5 + 1
            int r3 = r3 * 10
            char r4 = r0.f1499a
            int r4 = r4 + -48
            int r4 = r4 + r3
            r3 = r4
        L_0x00e5:
            char r4 = r17.b()
            r0.f1499a = r4
            switch(r4) {
                case 48: goto L_0x00d8;
                case 49: goto L_0x00d8;
                case 50: goto L_0x00d8;
                case 51: goto L_0x00d8;
                case 52: goto L_0x00d8;
                case 53: goto L_0x00d8;
                case 54: goto L_0x00d8;
                case 55: goto L_0x00d8;
                case 56: goto L_0x00d8;
                case 57: goto L_0x00d8;
                default: goto L_0x00ee;
            }
        L_0x00ee:
            r5 = r3
        L_0x00ef:
            if (r2 != 0) goto L_0x00f2
            int r5 = -r5
        L_0x00f2:
            int r5 = r5 + r12
            if (r1 != 0) goto L_0x00f6
            int r13 = -r13
        L_0x00f6:
            r1 = -125(0xffffffffffffff83, float:NaN)
            if (r5 < r1) goto L_0x0126
            if (r13 != 0) goto L_0x00fd
            goto L_0x0126
        L_0x00fd:
            r1 = 128(0x80, float:1.794E-43)
            if (r5 < r1) goto L_0x010d
            if (r13 <= 0) goto L_0x0108
            r1 = 2139095040(0x7f800000, float:Infinity)
            r11 = 2139095040(0x7f800000, float:Infinity)
            goto L_0x0126
        L_0x0108:
            r1 = -8388608(0xffffffffff800000, float:-Infinity)
            r11 = -8388608(0xffffffffff800000, float:-Infinity)
            goto L_0x0126
        L_0x010d:
            if (r5 != 0) goto L_0x0111
            float r11 = (float) r13
            goto L_0x0126
        L_0x0111:
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            if (r13 < r1) goto L_0x0117
            int r13 = r13 + 1
        L_0x0117:
            double[] r1 = f1498e
            double r2 = (double) r13
            if (r5 <= 0) goto L_0x0121
            r4 = r1[r5]
            double r2 = r2 * r4
            goto L_0x0125
        L_0x0121:
            int r4 = -r5
            r4 = r1[r4]
            double r2 = r2 / r4
        L_0x0125:
            float r11 = (float) r2
        L_0x0126:
            r17.d()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: G5.j.a():float");
    }

    public final char b() {
        int i6 = this.f1501c;
        int i9 = this.f1502d;
        if (i6 < i9) {
            this.f1501c = i6 + 1;
        }
        int i10 = this.f1501c;
        if (i10 == i9) {
            return 0;
        }
        return this.f1500b.charAt(i10);
    }

    public final void d() {
        while (true) {
            int i6 = this.f1501c;
            if (i6 < this.f1502d) {
                char charAt = this.f1500b.charAt(i6);
                if (charAt == 9 || charAt == 10 || charAt == ' ' || charAt == ',') {
                    this.f1499a = b();
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void e() {
        while (true) {
            int i6 = this.f1501c;
            if (i6 < this.f1502d && Character.isWhitespace(this.f1500b.charAt(i6))) {
                this.f1499a = b();
            } else {
                return;
            }
        }
    }
}
