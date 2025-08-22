package com.facetec.sdk;

import com.facebook.stetho.server.http.HttpHeaders;

public final class ov implements ob {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static char f12368a = 59703;

    /* renamed from: d  reason: collision with root package name */
    private static int f12369d = 627828275;

    /* renamed from: e  reason: collision with root package name */
    private static long f12370e = -2903899044647999177L;

    /* renamed from: b  reason: collision with root package name */
    private ou f12371b;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r5, int r6, byte r7) {
        /*
            byte[] r0 = $$a
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r6 = r6 * 3
            int r1 = r6 + 1
            int r5 = r5 * 2
            int r5 = r5 + 77
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r4 = r5
            r5 = r6
            r3 = 0
            goto L_0x0027
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L_0x0023
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L_0x0023:
            int r3 = r3 + 1
            byte r4 = r0[r7]
        L_0x0027:
            int r5 = r5 + r4
            int r7 = r7 + 1
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ov.$$c(byte, int, byte):java.lang.String");
    }

    static {
        init$0();
    }

    public ov(ou ouVar) {
        this.f12371b = ouVar;
    }

    private static boolean a(String str) {
        if (HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || HttpHeaders.CONTENT_TYPE.equalsIgnoreCase(str)) {
            return true;
        }
        return false;
    }

    private static boolean c(String str) {
        if ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    private static oo e(oo ooVar) {
        if (ooVar == null || ooVar.c() == null) {
            return ooVar;
        }
        return ooVar.j().a((ok) null).c();
    }

    /* JADX WARNING: type inference failed for: r27v0, types: [java.lang.String] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(int r23, java.lang.String r24, char r25, java.lang.String r26, java.lang.String r27, java.lang.Object[] r28) {
        /*
            r1 = 2
            r2 = 0
            r3 = 1
            if (r27 == 0) goto L_0x000a
            char[] r4 = r27.toCharArray()
            goto L_0x000c
        L_0x000a:
            r4 = r27
        L_0x000c:
            char[] r4 = (char[]) r4
            if (r26 == 0) goto L_0x0015
            char[] r5 = r26.toCharArray()
            goto L_0x0017
        L_0x0015:
            r5 = r26
        L_0x0017:
            char[] r5 = (char[]) r5
            if (r24 == 0) goto L_0x0020
            char[] r6 = r24.toCharArray()
            goto L_0x0022
        L_0x0020:
            r6 = r24
        L_0x0022:
            char[] r6 = (char[]) r6
            com.facetec.sdk.he r7 = new com.facetec.sdk.he
            r7.<init>()
            int r8 = r5.length
            char[] r9 = new char[r8]
            int r10 = r6.length
            char[] r11 = new char[r10]
            java.lang.System.arraycopy(r5, r2, r9, r2, r8)
            java.lang.System.arraycopy(r6, r2, r11, r2, r10)
            char r5 = r9[r2]
            r5 = r5 ^ r25
            char r5 = (char) r5
            r9[r2] = r5
            char r5 = r11[r1]
            r6 = r23
            char r6 = (char) r6
            int r5 = r5 + r6
            char r5 = (char) r5
            r11[r1] = r5
            int r5 = r4.length
            char[] r6 = new char[r5]
            r7.f11801c = r2
        L_0x004a:
            int r8 = r7.f11801c
            if (r8 >= r5) goto L_0x01ee
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x008a }
            r8[r2] = r7     // Catch:{ all -> 0x008a }
            r10 = 1595978595(0x5f20b363, float:1.1579708E19)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x008a }
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            if (r10 != 0) goto L_0x008d
            long r13 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x008a }
            r15 = -1
            int r10 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            int r13 = r10 + 23
            int r10 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x008a }
            int r10 = r10 >> 16
            r14 = 36130(0x8d22, float:5.0629E-41)
            int r10 = r10 + r14
            char r14 = (char) r10     // Catch:{ all -> 0x008a }
            int r10 = android.view.View.MeasureSpec.getSize(r2)     // Catch:{ all -> 0x008a }
            int r15 = r10 + 120
            java.lang.String r18 = "N"
            java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch:{ all -> 0x008a }
            r10[r2] = r12     // Catch:{ all -> 0x008a }
            r16 = -1883506867(0xffffffff8fbbf74d, float:-1.853488E-29)
            r17 = 0
            r19 = r10
            java.lang.Object r10 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x008a }
            goto L_0x008d
        L_0x008a:
            r0 = move-exception
            goto L_0x01e6
        L_0x008d:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x008a }
            r13 = 0
            java.lang.Object r8 = r10.invoke(r13, r8)     // Catch:{ all -> 0x008a }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x008a }
            int r8 = r8.intValue()     // Catch:{ all -> 0x008a }
            java.lang.Object[] r10 = new java.lang.Object[r3]     // Catch:{ all -> 0x008a }
            r10[r2] = r7     // Catch:{ all -> 0x008a }
            r14 = 2112844323(0x7def7223, float:3.9784765E37)
            java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x008a }
            java.lang.String r15 = ""
            if (r14 != 0) goto L_0x00d5
            int r14 = android.view.View.MeasureSpec.getSize(r2)     // Catch:{ all -> 0x008a }
            int r16 = r14 + 24
            int r14 = android.graphics.Color.blue(r2)     // Catch:{ all -> 0x008a }
            char r14 = (char) r14     // Catch:{ all -> 0x008a }
            int r1 = android.text.TextUtils.getTrimmedLength(r15)     // Catch:{ all -> 0x008a }
            int r1 = r1 + 522
            byte r0 = (byte) r2     // Catch:{ all -> 0x008a }
            byte r13 = (byte) r0     // Catch:{ all -> 0x008a }
            byte r2 = (byte) r13     // Catch:{ all -> 0x008a }
            java.lang.String r21 = $$c(r0, r13, r2)     // Catch:{ all -> 0x008a }
            java.lang.Class[] r0 = new java.lang.Class[r3]     // Catch:{ all -> 0x008a }
            r2 = 0
            r0[r2] = r12     // Catch:{ all -> 0x008a }
            r19 = -1384892915(0xffffffffad74360d, float:-1.3881796E-11)
            r20 = 0
            r17 = r14
            r18 = r1
            r22 = r0
            java.lang.Object r14 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x008a }
        L_0x00d5:
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x008a }
            r0 = 0
            java.lang.Object r1 = r14.invoke(r0, r10)     // Catch:{ all -> 0x008a }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x008a }
            int r0 = r1.intValue()     // Catch:{ all -> 0x008a }
            int r1 = r7.f11801c
            int r1 = r1 % 4
            char r1 = r9[r1]
            int r1 = r1 * 32718
            char r2 = r11[r8]
            r10 = 3
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x008a }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x008a }
            r10 = 2
            r13[r10] = r2     // Catch:{ all -> 0x008a }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x008a }
            r13[r3] = r1     // Catch:{ all -> 0x008a }
            r1 = 0
            r13[r1] = r7     // Catch:{ all -> 0x008a }
            r2 = 377803504(0x1684d2f0, float:2.145887E-25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x008a }
            r10 = 48
            if (r2 != 0) goto L_0x0147
            int r2 = android.text.TextUtils.lastIndexOf(r15, r10, r1)     // Catch:{ all -> 0x008a }
            int r16 = 23 - r2
            int r2 = android.text.TextUtils.getOffsetAfter(r15, r1)     // Catch:{ all -> 0x008a }
            r14 = 65173(0xfe95, float:9.1327E-41)
            int r14 = r14 - r2
            char r2 = (char) r14     // Catch:{ all -> 0x008a }
            int r14 = android.text.TextUtils.lastIndexOf(r15, r10, r1, r1)     // Catch:{ all -> 0x008a }
            int r1 = r14 + 714
            r14 = 3
            byte r10 = (byte) r14     // Catch:{ all -> 0x008a }
            int r3 = r10 + -3
            byte r3 = (byte) r3     // Catch:{ all -> 0x008a }
            byte r14 = (byte) r3     // Catch:{ all -> 0x008a }
            java.lang.String r21 = $$c(r10, r3, r14)     // Catch:{ all -> 0x008a }
            r3 = 3
            java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch:{ all -> 0x008a }
            r14 = 0
            r10[r14] = r12     // Catch:{ all -> 0x008a }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x008a }
            r14 = 1
            r10[r14] = r12     // Catch:{ all -> 0x008a }
            r14 = 2
            r10[r14] = r12     // Catch:{ all -> 0x008a }
            r19 = -971008290(0xffffffffc61f96de, float:-10213.717)
            r20 = 0
            r17 = r2
            r18 = r1
            r22 = r10
            java.lang.Object r2 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x008a }
            goto L_0x0148
        L_0x0147:
            r3 = 3
        L_0x0148:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x008a }
            r1 = 0
            r2.invoke(r1, r13)     // Catch:{ all -> 0x008a }
            char r1 = r9[r0]
            int r1 = r1 * 32718
            char r2 = r11[r8]
            r8 = 2
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x008a }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x008a }
            r8 = 1
            r10[r8] = r2     // Catch:{ all -> 0x008a }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x008a }
            r2 = 0
            r10[r2] = r1     // Catch:{ all -> 0x008a }
            r1 = 860370357(0x334835b5, float:4.6614975E-8)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x008a }
            if (r1 != 0) goto L_0x01a7
            int r1 = android.graphics.drawable.Drawable.resolveOpacity(r2, r2)     // Catch:{ all -> 0x008a }
            int r16 = 24 - r1
            r12 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r12)     // Catch:{ all -> 0x008a }
            char r1 = (char) r1     // Catch:{ all -> 0x008a }
            r8 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r15, r8, r2)     // Catch:{ all -> 0x008a }
            int r2 = r8 + 618
            r8 = 1
            byte r12 = (byte) r8     // Catch:{ all -> 0x008a }
            int r13 = r12 + -1
            byte r13 = (byte) r13     // Catch:{ all -> 0x008a }
            byte r14 = (byte) r13     // Catch:{ all -> 0x008a }
            java.lang.String r21 = $$c(r12, r13, r14)     // Catch:{ all -> 0x008a }
            r12 = 2
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x008a }
            java.lang.Class r14 = java.lang.Integer.TYPE     // Catch:{ all -> 0x008a }
            r15 = 0
            r13[r15] = r14     // Catch:{ all -> 0x008a }
            r13[r8] = r14     // Catch:{ all -> 0x008a }
            r19 = -472682085(0xffffffffe3d3719b, float:-7.800898E21)
            r20 = 0
            r17 = r1
            r18 = r2
            r22 = r13
            java.lang.Object r1 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x008a }
            goto L_0x01a8
        L_0x01a7:
            r12 = 2
        L_0x01a8:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x008a }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r10)     // Catch:{ all -> 0x008a }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x008a }
            char r1 = r1.charValue()     // Catch:{ all -> 0x008a }
            r11[r0] = r1
            char r1 = r7.f11800b
            r9[r0] = r1
            int r0 = r7.f11801c
            char r2 = r4[r0]
            r1 = r1 ^ r2
            long r1 = (long) r1
            long r13 = f12370e
            r15 = -2903899044647999177(0xd7b347345428e937, double:-2.967177653669072E114)
            long r13 = r13 ^ r15
            long r1 = r1 ^ r13
            int r8 = f12369d
            long r13 = (long) r8
            long r13 = r13 ^ r15
            int r8 = (int) r13
            long r13 = (long) r8
            long r1 = r1 ^ r13
            char r8 = f12368a
            long r13 = (long) r8
            long r13 = r13 ^ r15
            int r8 = (int) r13
            char r8 = (char) r8
            long r13 = (long) r8
            long r1 = r1 ^ r13
            int r2 = (int) r1
            char r1 = (char) r2
            r6[r0] = r1
            r1 = 1
            int r0 = r0 + r1
            r7.f11801c = r0
            r1 = 2
            r2 = 0
            r3 = 1
            goto L_0x004a
        L_0x01e6:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01ed
            throw r1
        L_0x01ed:
            throw r0
        L_0x01ee:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r6)
            r1 = 0
            r28[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ov.f(int, java.lang.String, char, java.lang.String, java.lang.String, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{101, -51, 30, 89};
        $$b = 120;
    }

    /* JADX WARNING: type inference failed for: r4v6, types: [com.facetec.sdk.on, com.facetec.sdk.oo] */
    /* JADX WARNING: type inference failed for: r4v18 */
    /* JADX WARNING: type inference failed for: r4v29 */
    /* JADX WARNING: type inference failed for: r4v30 */
    /* JADX WARNING: type inference failed for: r4v33 */
    /* JADX WARNING: type inference failed for: r4v45 */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x028b A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x031e  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x032f  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01a1  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x021a  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x021c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.facetec.sdk.oo b(com.facetec.sdk.ob.b r23) {
        /*
            r22 = this;
            r1 = r22
            java.lang.String r0 = ""
            com.facetec.sdk.ou r2 = r1.f12371b
            r3 = 0
            if (r2 == 0) goto L_0x0011
            r23.c()
            com.facetec.sdk.oo r2 = r2.b()
            goto L_0x0012
        L_0x0011:
            r2 = r3
        L_0x0012:
            r4 = 48
            r5 = 0
            int r4 = android.text.TextUtils.indexOf(r0, r4, r5)     // Catch:{ all -> 0x0318 }
            r6 = -1
            int r7 = -1 - r4
            java.lang.String r8 = "\u0000\u0000\u0000\u0000"
            float r4 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0318 }
            r9 = 0
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            int r4 = 30880 - r4
            char r9 = (char) r4     // Catch:{ all -> 0x0318 }
            java.lang.String r10 = "柆೩龇彸"
            java.lang.String r11 = "缪㿼릞幓支혮欧听⨻?줉ʁ렠╮ꂜ"
            r4 = 1
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x0318 }
            r12 = r13
            f(r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0318 }
            r7 = r13[r5]     // Catch:{ all -> 0x0318 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0318 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0318 }
            int r0 = android.text.TextUtils.getCapsMode(r0, r5, r5)     // Catch:{ all -> 0x0318 }
            r8 = 1999670266(0x77308bfa, float:3.5807942E33)
            int r9 = r8 - r0
            java.lang.String r10 = "\u0000\u0000\u0000\u0000"
            int r0 = android.graphics.drawable.Drawable.resolveOpacity(r5, r5)     // Catch:{ all -> 0x0318 }
            int r0 = r0 + 19689
            char r11 = (char) r0     // Catch:{ all -> 0x0318 }
            java.lang.String r12 = "﫣るꁌ"
            java.lang.String r13 = "垏扬륄퐼﻾珇缟뉀?乞⚢煁俟쎋떕ḉ"
            java.lang.Object[] r0 = new java.lang.Object[r4]     // Catch:{ all -> 0x0318 }
            r14 = r0
            f(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0318 }
            r0 = r0[r5]     // Catch:{ all -> 0x0318 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0318 }
            java.lang.reflect.Method r0 = r7.getMethod(r0, r3)     // Catch:{ all -> 0x0318 }
            java.lang.Object r0 = r0.invoke(r3, r3)     // Catch:{ all -> 0x0318 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0318 }
            long r9 = r0.longValue()     // Catch:{ all -> 0x0318 }
            com.facetec.sdk.oy$a r0 = new com.facetec.sdk.oy$a
            com.facetec.sdk.on r7 = r23.c()
            r0.<init>(r9, r7, r2)
            com.facetec.sdk.oo r7 = r0.f12413e
            java.lang.String r9 = "Warning"
            if (r7 != 0) goto L_0x0083
            com.facetec.sdk.oy r6 = new com.facetec.sdk.oy
            com.facetec.sdk.on r7 = r0.f12409a
            r6.<init>(r7, r3)
        L_0x007f:
            r4 = r3
            r5 = r9
            goto L_0x0267
        L_0x0083:
            com.facetec.sdk.on r7 = r0.f12409a
            boolean r7 = r7.j()
            if (r7 == 0) goto L_0x0099
            com.facetec.sdk.oo r7 = r0.f12413e
            com.facetec.sdk.oe r7 = r7.f12306a
            if (r7 != 0) goto L_0x0099
            com.facetec.sdk.oy r6 = new com.facetec.sdk.oy
            com.facetec.sdk.on r7 = r0.f12409a
            r6.<init>(r7, r3)
            goto L_0x007f
        L_0x0099:
            com.facetec.sdk.oo r7 = r0.f12413e
            com.facetec.sdk.on r10 = r0.f12409a
            boolean r7 = com.facetec.sdk.oy.d(r7, r10)
            if (r7 != 0) goto L_0x00ab
            com.facetec.sdk.oy r6 = new com.facetec.sdk.oy
            com.facetec.sdk.on r7 = r0.f12409a
            r6.<init>(r7, r3)
            goto L_0x007f
        L_0x00ab:
            com.facetec.sdk.on r7 = r0.f12409a
            com.facetec.sdk.nn r7 = r7.g()
            boolean r10 = r7.d()
            if (r10 != 0) goto L_0x025e
            com.facetec.sdk.on r10 = r0.f12409a
            java.lang.String r11 = "If-Modified-Since"
            java.lang.String r12 = r10.e(r11)
            if (r12 != 0) goto L_0x025e
            java.lang.String r12 = "If-None-Match"
            java.lang.String r10 = r10.e(r12)
            if (r10 == 0) goto L_0x00cb
            goto L_0x025e
        L_0x00cb:
            com.facetec.sdk.oo r10 = r0.f12413e
            com.facetec.sdk.nn r10 = r10.f()
            java.util.Date r13 = r0.f12412d
            r14 = 0
            if (r13 == 0) goto L_0x00e4
            long r4 = r0.j
            long r16 = r13.getTime()
            long r4 = r4 - r16
            long r4 = java.lang.Math.max(r14, r4)
            goto L_0x00e5
        L_0x00e4:
            r4 = r14
        L_0x00e5:
            int r13 = r0.f12418k
            if (r13 == r6) goto L_0x00f4
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.SECONDS
            long r14 = (long) r13
            long r13 = r8.toMillis(r14)
            long r4 = java.lang.Math.max(r4, r13)
        L_0x00f4:
            long r13 = r0.j
            r15 = r7
            long r6 = r0.f12416h
            long r6 = r13 - r6
            r19 = r9
            long r8 = r0.f12410b
            long r8 = r8 - r13
            long r4 = r4 + r6
            long r4 = r4 + r8
            com.facetec.sdk.oo r6 = r0.f12413e
            com.facetec.sdk.nn r6 = r6.f()
            int r7 = r6.c()
            r8 = -1
            if (r7 == r8) goto L_0x011e
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS
            int r6 = r6.c()
            long r13 = (long) r6
            long r6 = r7.toMillis(r13)
        L_0x011a:
            r13 = 0
            goto L_0x0185
        L_0x011e:
            java.util.Date r6 = r0.f12414f
            if (r6 == 0) goto L_0x013f
            java.util.Date r6 = r0.f12412d
            if (r6 == 0) goto L_0x012b
            long r6 = r6.getTime()
            goto L_0x012d
        L_0x012b:
            long r6 = r0.j
        L_0x012d:
            java.util.Date r9 = r0.f12414f
            long r13 = r9.getTime()
            long r6 = r13 - r6
            r13 = 0
            int r9 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r9 <= 0) goto L_0x013c
            goto L_0x011a
        L_0x013c:
            r6 = 0
            goto L_0x011a
        L_0x013f:
            java.util.Date r6 = r0.f12417i
            if (r6 == 0) goto L_0x0182
            com.facetec.sdk.oo r6 = r0.f12413e
            com.facetec.sdk.on r6 = r6.d()
            com.facetec.sdk.oc r6 = r6.e()
            java.util.List<java.lang.String> r7 = r6.f12132e
            if (r7 != 0) goto L_0x0153
            r6 = r3
            goto L_0x0161
        L_0x0153:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.util.List<java.lang.String> r6 = r6.f12132e
            com.facetec.sdk.oc.b((java.lang.StringBuilder) r7, (java.util.List<java.lang.String>) r6)
            java.lang.String r6 = r7.toString()
        L_0x0161:
            if (r6 != 0) goto L_0x0182
            java.util.Date r6 = r0.f12412d
            if (r6 == 0) goto L_0x016c
            long r6 = r6.getTime()
            goto L_0x016e
        L_0x016c:
            long r6 = r0.f12416h
        L_0x016e:
            java.util.Date r9 = r0.f12417i
            long r13 = r9.getTime()
            long r6 = r6 - r13
            r13 = 0
            int r9 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r9 <= 0) goto L_0x0180
            r17 = 10
            long r6 = r6 / r17
            goto L_0x0185
        L_0x0180:
            r6 = r13
            goto L_0x0185
        L_0x0182:
            r13 = 0
            goto L_0x0180
        L_0x0185:
            int r9 = r15.c()
            r8 = -1
            if (r9 == r8) goto L_0x019b
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            int r13 = r15.c()
            long r13 = (long) r13
            long r13 = r9.toMillis(r13)
            long r6 = java.lang.Math.min(r6, r13)
        L_0x019b:
            int r9 = r15.i()
            if (r9 == r8) goto L_0x01ad
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            int r13 = r15.i()
            long r13 = (long) r13
            long r13 = r9.toMillis(r13)
            goto L_0x01af
        L_0x01ad:
            r13 = 0
        L_0x01af:
            boolean r9 = r10.f12005a
            if (r9 != 0) goto L_0x01c7
            int r9 = r15.g()
            if (r9 == r8) goto L_0x01c7
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
            int r15 = r15.g()
            r20 = r4
            long r3 = (long) r15
            long r3 = r9.toMillis(r3)
            goto L_0x01cb
        L_0x01c7:
            r20 = r4
            r3 = 0
        L_0x01cb:
            boolean r5 = r10.d()
            if (r5 != 0) goto L_0x0214
            long r9 = r20 + r13
            long r3 = r3 + r6
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 >= 0) goto L_0x0214
            com.facetec.sdk.oo r3 = r0.f12413e
            com.facetec.sdk.oo$e r3 = r3.j()
            int r4 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r4 < 0) goto L_0x01ea
            java.lang.String r4 = "110 HttpURLConnection \"Response is stale\""
            r5 = r19
            r3.c(r5, r4)
            goto L_0x01ec
        L_0x01ea:
            r5 = r19
        L_0x01ec:
            r6 = 86400000(0x5265c00, double:4.2687272E-316)
            int r4 = (r20 > r6 ? 1 : (r20 == r6 ? 0 : -1))
            if (r4 <= 0) goto L_0x0209
            com.facetec.sdk.oo r4 = r0.f12413e
            com.facetec.sdk.nn r4 = r4.f()
            int r4 = r4.c()
            r6 = -1
            if (r4 != r6) goto L_0x0209
            java.util.Date r4 = r0.f12414f
            if (r4 != 0) goto L_0x0209
            java.lang.String r4 = "113 HttpURLConnection \"Heuristic expiration\""
            r3.c(r5, r4)
        L_0x0209:
            com.facetec.sdk.oy r6 = new com.facetec.sdk.oy
            com.facetec.sdk.oo r3 = r3.c()
            r4 = 0
            r6.<init>(r4, r3)
            goto L_0x0267
        L_0x0214:
            r5 = r19
            java.lang.String r3 = r0.f12419m
            if (r3 == 0) goto L_0x021c
            r11 = r12
            goto L_0x0229
        L_0x021c:
            java.util.Date r3 = r0.f12417i
            if (r3 == 0) goto L_0x0223
            java.lang.String r3 = r0.f12415g
            goto L_0x0229
        L_0x0223:
            java.util.Date r3 = r0.f12412d
            if (r3 == 0) goto L_0x0255
            java.lang.String r3 = r0.f12411c
        L_0x0229:
            com.facetec.sdk.on r4 = r0.f12409a
            com.facetec.sdk.od r4 = r4.a()
            com.facetec.sdk.od$d r4 = r4.d()
            com.facetec.sdk.op r6 = com.facetec.sdk.op.f12332d
            r6.a(r4, r11, r3)
            com.facetec.sdk.on r3 = r0.f12409a
            com.facetec.sdk.on$c r3 = r3.c()
            com.facetec.sdk.od r4 = r4.c()
            com.facetec.sdk.od$d r4 = r4.d()
            r3.f12299a = r4
            com.facetec.sdk.on r3 = r3.a()
            com.facetec.sdk.oy r6 = new com.facetec.sdk.oy
            com.facetec.sdk.oo r4 = r0.f12413e
            r6.<init>(r3, r4)
            r4 = 0
            goto L_0x0267
        L_0x0255:
            com.facetec.sdk.oy r6 = new com.facetec.sdk.oy
            com.facetec.sdk.on r3 = r0.f12409a
            r4 = 0
            r6.<init>(r3, r4)
            goto L_0x0267
        L_0x025e:
            r4 = r3
            r5 = r9
            com.facetec.sdk.oy r6 = new com.facetec.sdk.oy
            com.facetec.sdk.on r3 = r0.f12409a
            r6.<init>(r3, r4)
        L_0x0267:
            com.facetec.sdk.on r3 = r6.f12406b
            if (r3 == 0) goto L_0x027a
            com.facetec.sdk.on r0 = r0.f12409a
            com.facetec.sdk.nn r0 = r0.g()
            boolean r0 = r0.f12006b
            if (r0 == 0) goto L_0x027a
            com.facetec.sdk.oy r6 = new com.facetec.sdk.oy
            r6.<init>(r4, r4)
        L_0x027a:
            com.facetec.sdk.on r0 = r6.f12406b
            com.facetec.sdk.oo r3 = r6.f12405a
            if (r2 == 0) goto L_0x0289
            if (r3 != 0) goto L_0x0289
            com.facetec.sdk.ok r4 = r2.c()
            com.facetec.sdk.or.b((java.io.Closeable) r4)
        L_0x0289:
            if (r0 != 0) goto L_0x031b
            if (r3 != 0) goto L_0x031b
            com.facetec.sdk.oo$e r0 = new com.facetec.sdk.oo$e
            r0.<init>()
            com.facetec.sdk.on r2 = r23.c()
            com.facetec.sdk.oo$e r0 = r0.d((com.facetec.sdk.on) r2)
            com.facetec.sdk.oh r2 = com.facetec.sdk.oh.HTTP_1_1
            com.facetec.sdk.oo$e r0 = r0.e((com.facetec.sdk.oh) r2)
            r2 = 504(0x1f8, float:7.06E-43)
            com.facetec.sdk.oo$e r0 = r0.c((int) r2)
            java.lang.String r2 = "Unsatisfiable Request (only-if-cached)"
            com.facetec.sdk.oo$e r0 = r0.c((java.lang.String) r2)
            com.facetec.sdk.ok r2 = com.facetec.sdk.or.f12341e
            com.facetec.sdk.oo$e r0 = r0.a((com.facetec.sdk.ok) r2)
            r2 = -1
            com.facetec.sdk.oo$e r0 = r0.a((long) r2)
            int r2 = android.os.Process.myTid()     // Catch:{ all -> 0x0318 }
            int r3 = r2 >> 22
            java.lang.String r4 = "\u0000\u0000\u0000\u0000"
            r2 = 0
            int r5 = android.graphics.Color.green(r2)     // Catch:{ all -> 0x0318 }
            int r5 = r5 + 30879
            char r5 = (char) r5     // Catch:{ all -> 0x0318 }
            java.lang.String r6 = "柆೩龇彸"
            java.lang.String r7 = "缪㿼릞幓支혮欧听⨻?줉ʁ렠╮ꂜ"
            r2 = 1
            java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x0318 }
            r8 = r9
            f(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0318 }
            r2 = 0
            r3 = r9[r2]     // Catch:{ all -> 0x0318 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0318 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0318 }
            int r4 = android.graphics.Color.red(r2)     // Catch:{ all -> 0x0318 }
            r2 = 1999670266(0x77308bfa, float:3.5807942E33)
            int r5 = r4 + r2
            java.lang.String r6 = "\u0000\u0000\u0000\u0000"
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0318 }
            int r2 = r2 >> 16
            int r2 = 19689 - r2
            char r7 = (char) r2     // Catch:{ all -> 0x0318 }
            java.lang.String r8 = "﫣るꁌ"
            java.lang.String r9 = "垏扬륄퐼﻾珇缟뉀?乞⚢煁俟쎋떕ḉ"
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x0318 }
            r10 = r2
            f(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0318 }
            r4 = 0
            r2 = r2[r4]     // Catch:{ all -> 0x0318 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0318 }
            r4 = 0
            java.lang.reflect.Method r2 = r3.getMethod(r2, r4)     // Catch:{ all -> 0x0318 }
            java.lang.Object r2 = r2.invoke(r4, r4)     // Catch:{ all -> 0x0318 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0318 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0318 }
            com.facetec.sdk.oo$e r0 = r0.e((long) r2)
            com.facetec.sdk.oo r0 = r0.c()
            return r0
        L_0x0318:
            r0 = move-exception
            goto L_0x0493
        L_0x031b:
            r4 = 0
            if (r0 != 0) goto L_0x032f
            com.facetec.sdk.oo$e r0 = r3.j()
            com.facetec.sdk.oo r2 = e(r3)
            com.facetec.sdk.oo$e r0 = r0.d((com.facetec.sdk.oo) r2)
            com.facetec.sdk.oo r0 = r0.c()
            return r0
        L_0x032f:
            r6 = r23
            com.facetec.sdk.oo r6 = r6.c(r0)     // Catch:{ all -> 0x0487 }
            if (r6 != 0) goto L_0x0340
            if (r2 == 0) goto L_0x0340
            com.facetec.sdk.ok r2 = r2.c()
            com.facetec.sdk.or.b((java.io.Closeable) r2)
        L_0x0340:
            if (r3 == 0) goto L_0x03f0
            int r2 = r6.b()
            r7 = 304(0x130, float:4.26E-43)
            if (r2 != r7) goto L_0x03e9
            com.facetec.sdk.oo$e r0 = r3.j()
            com.facetec.sdk.od r2 = r3.e()
            com.facetec.sdk.od r7 = r6.e()
            com.facetec.sdk.od$d r8 = new com.facetec.sdk.od$d
            r8.<init>()
            int r9 = r2.a()
            r10 = 0
        L_0x0360:
            if (r10 >= r9) goto L_0x0392
            java.lang.String r11 = r2.d(r10)
            java.lang.String r12 = r2.c(r10)
            boolean r13 = r5.equalsIgnoreCase(r11)
            if (r13 == 0) goto L_0x0378
            java.lang.String r13 = "1"
            boolean r13 = r12.startsWith(r13)
            if (r13 != 0) goto L_0x038f
        L_0x0378:
            boolean r13 = a(r11)
            if (r13 != 0) goto L_0x038a
            boolean r13 = c(r11)
            if (r13 == 0) goto L_0x038a
            java.lang.String r13 = r7.b(r11)
            if (r13 != 0) goto L_0x038f
        L_0x038a:
            com.facetec.sdk.op r13 = com.facetec.sdk.op.f12332d
            r13.a(r8, r11, r12)
        L_0x038f:
            int r10 = r10 + 1
            goto L_0x0360
        L_0x0392:
            int r2 = r7.a()
            r5 = 0
        L_0x0397:
            if (r5 >= r2) goto L_0x03b5
            java.lang.String r4 = r7.d(r5)
            boolean r9 = a(r4)
            if (r9 != 0) goto L_0x03b2
            boolean r9 = c(r4)
            if (r9 == 0) goto L_0x03b2
            com.facetec.sdk.op r9 = com.facetec.sdk.op.f12332d
            java.lang.String r10 = r7.c(r5)
            r9.a(r8, r4, r10)
        L_0x03b2:
            int r5 = r5 + 1
            goto L_0x0397
        L_0x03b5:
            com.facetec.sdk.od r2 = r8.c()
            com.facetec.sdk.oo$e r0 = r0.d((com.facetec.sdk.od) r2)
            long r4 = r6.i()
            com.facetec.sdk.oo$e r0 = r0.a((long) r4)
            long r4 = r6.h()
            com.facetec.sdk.oo$e r0 = r0.e((long) r4)
            com.facetec.sdk.oo r2 = e(r3)
            com.facetec.sdk.oo$e r0 = r0.d((com.facetec.sdk.oo) r2)
            com.facetec.sdk.oo r2 = e(r6)
            com.facetec.sdk.oo$e r0 = r0.c((com.facetec.sdk.oo) r2)
            com.facetec.sdk.oo r0 = r0.c()
            com.facetec.sdk.ok r2 = r6.c()
            r2.close()
            return r0
        L_0x03e9:
            com.facetec.sdk.ok r2 = r3.c()
            com.facetec.sdk.or.b((java.io.Closeable) r2)
        L_0x03f0:
            com.facetec.sdk.oo$e r2 = r6.j()
            com.facetec.sdk.oo r3 = e(r3)
            com.facetec.sdk.oo$e r2 = r2.d((com.facetec.sdk.oo) r3)
            com.facetec.sdk.oo r3 = e(r6)
            com.facetec.sdk.oo$e r2 = r2.c((com.facetec.sdk.oo) r3)
            com.facetec.sdk.oo r2 = r2.c()
            com.facetec.sdk.ou r3 = r1.f12371b
            if (r3 == 0) goto L_0x0486
            boolean r3 = com.facetec.sdk.pm.a(r2)
            if (r3 == 0) goto L_0x045d
            boolean r3 = com.facetec.sdk.oy.d(r2, r0)
            if (r3 == 0) goto L_0x045d
            com.facetec.sdk.ou r0 = r1.f12371b
            com.facetec.sdk.ow r0 = r0.e()
            if (r0 != 0) goto L_0x0421
            return r2
        L_0x0421:
            com.facetec.sdk.ro r3 = r0.e()
            if (r3 != 0) goto L_0x0428
            return r2
        L_0x0428:
            com.facetec.sdk.ok r4 = r2.c()
            com.facetec.sdk.qy r4 = r4.a()
            com.facetec.sdk.ra r3 = com.facetec.sdk.rl.a((com.facetec.sdk.ro) r3)
            com.facetec.sdk.ov$2 r5 = new com.facetec.sdk.ov$2
            r5.<init>(r4, r0, r3)
            java.lang.String r0 = "Content-Type"
            java.lang.String r0 = r2.e(r0)
            com.facetec.sdk.ok r3 = r2.c()
            long r3 = r3.b()
            com.facetec.sdk.oo$e r2 = r2.j()
            com.facetec.sdk.pl r6 = new com.facetec.sdk.pl
            com.facetec.sdk.qy r5 = com.facetec.sdk.rl.c((com.facetec.sdk.rq) r5)
            r6.<init>(r0, r3, r5)
            com.facetec.sdk.oo$e r0 = r2.a((com.facetec.sdk.ok) r6)
            com.facetec.sdk.oo r0 = r0.c()
            return r0
        L_0x045d:
            java.lang.String r0 = r0.d()
            java.lang.String r3 = "POST"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0486
            java.lang.String r3 = "PATCH"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0486
            java.lang.String r3 = "PUT"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0486
            java.lang.String r3 = "DELETE"
            boolean r3 = r0.equals(r3)
            if (r3 != 0) goto L_0x0486
            java.lang.String r3 = "MOVE"
            r0.equals(r3)
        L_0x0486:
            return r2
        L_0x0487:
            r0 = move-exception
            r3 = r0
            if (r2 == 0) goto L_0x0492
            com.facetec.sdk.ok r0 = r2.c()
            com.facetec.sdk.or.b((java.io.Closeable) r0)
        L_0x0492:
            throw r3
        L_0x0493:
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x049a
            throw r2
        L_0x049a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ov.b(com.facetec.sdk.ob$b):com.facetec.sdk.oo");
    }
}
