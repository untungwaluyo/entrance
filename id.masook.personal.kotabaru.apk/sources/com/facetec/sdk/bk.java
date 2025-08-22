package com.facetec.sdk;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

final class bk {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static char[] f10099a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f10100b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f10101c;

    /* renamed from: d  reason: collision with root package name */
    private static final char[] f10102d = "0123456789ABCDEF".toCharArray();

    /* renamed from: e  reason: collision with root package name */
    private static int f10103e;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r6, int r7, short r8) {
        /*
            int r7 = r7 * 4
            int r0 = r7 + 1
            int r6 = r6 * 7
            int r6 = 73 - r6
            byte[] r1 = $$a
            int r8 = r8 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L_0x0015
            r3 = r1
            r4 = 0
            r1 = r8
            goto L_0x002c
        L_0x0015:
            r3 = 0
        L_0x0016:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L_0x0021
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0021:
            int r8 = r8 + 1
            byte r4 = r1[r8]
            int r3 = r3 + 1
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L_0x002c:
            int r6 = r6 + r8
            r8 = r1
            r1 = r3
            r3 = r4
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bk.$$c(short, int, short):java.lang.String");
    }

    static {
        init$0();
        c();
    }

    private static byte[] a(byte[] bArr, byte[]... bArr2) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA256");
        Mac instance = Mac.getInstance("HmacSHA256");
        instance.init(secretKeySpec);
        return instance.doFinal(c(bArr2));
    }

    public static String b(String str) {
        return b(e(str.getBytes(StandardCharsets.UTF_8)));
    }

    public static String c(byte[] bArr, String str) {
        return b(a(bArr, str.getBytes(StandardCharsets.UTF_8)));
    }

    public static byte[] d(byte[] bArr, String str) {
        return a(bArr, str.getBytes(StandardCharsets.UTF_8));
    }

    public static byte[] e(String str) {
        return e(str.getBytes(StandardCharsets.UTF_8));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(java.lang.String r29, int[] r30, int r31, java.lang.String r32, java.lang.Object[] r33) {
        /*
            r0 = r30
            r1 = r32
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x000e
            java.lang.String r5 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r5)
        L_0x000e:
            byte[] r1 = (byte[]) r1
            if (r29 == 0) goto L_0x0017
            char[] r5 = r29.toCharArray()
            goto L_0x0019
        L_0x0017:
            r5 = r29
        L_0x0019:
            char[] r5 = (char[]) r5
            com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
            r6.<init>()
            char[] r7 = f10099a
            java.lang.String r8 = ""
            if (r7 == 0) goto L_0x009b
            int r10 = r7.length
            char[] r11 = new char[r10]
            r12 = 0
        L_0x002a:
            if (r12 >= r10) goto L_0x0099
            char r13 = r7[r12]
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x0080 }
            java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch:{ all -> 0x0080 }
            r14[r3] = r13     // Catch:{ all -> 0x0080 }
            r13 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
            java.lang.Object r13 = com.facetec.sdk.jf.c((int) r13)     // Catch:{ all -> 0x0080 }
            if (r13 != 0) goto L_0x0083
            r13 = 48
            int r13 = android.text.TextUtils.indexOf(r8, r13, r3, r3)     // Catch:{ all -> 0x0080 }
            int r15 = r13 + 24
            int r13 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0080 }
            int r13 = r13 >> 16
            int r13 = r13 + 7054
            char r13 = (char) r13     // Catch:{ all -> 0x0080 }
            int r16 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0080 }
            int r2 = r16 >> 8
            int r2 = 1710 - r2
            int r16 = $$b     // Catch:{ all -> 0x0080 }
            r9 = r16 & 5
            byte r9 = (byte) r9     // Catch:{ all -> 0x0080 }
            int r3 = r9 + -1
            byte r3 = (byte) r3     // Catch:{ all -> 0x0080 }
            r32 = r7
            int r7 = r3 + -1
            byte r7 = (byte) r7     // Catch:{ all -> 0x0080 }
            java.lang.String r20 = $$c(r9, r3, r7)     // Catch:{ all -> 0x0080 }
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x0080 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0080 }
            r9 = 0
            r3[r9] = r7     // Catch:{ all -> 0x0080 }
            r18 = 327672258(0x1387e1c2, float:3.4301405E-27)
            r19 = 0
            r16 = r13
            r17 = r2
            r21 = r3
            java.lang.Object r13 = com.facetec.sdk.jf.c(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x0080 }
            goto L_0x0085
        L_0x0080:
            r0 = move-exception
            goto L_0x01f5
        L_0x0083:
            r32 = r7
        L_0x0085:
            java.lang.reflect.Method r13 = (java.lang.reflect.Method) r13     // Catch:{ all -> 0x0080 }
            r2 = 0
            java.lang.Object r3 = r13.invoke(r2, r14)     // Catch:{ all -> 0x0080 }
            java.lang.Character r3 = (java.lang.Character) r3     // Catch:{ all -> 0x0080 }
            char r2 = r3.charValue()     // Catch:{ all -> 0x0080 }
            r11[r12] = r2
            int r12 = r12 + r4
            r7 = r32
            r3 = 0
            goto L_0x002a
        L_0x0099:
            r7 = r11
            goto L_0x009d
        L_0x009b:
            r32 = r7
        L_0x009d:
            int r2 = f10103e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0080 }
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x0080 }
            r9 = 0
            r3[r9] = r2     // Catch:{ all -> 0x0080 }
            r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0080 }
            if (r2 != 0) goto L_0x00db
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0080 }
            int r2 = r2 >> 16
            int r10 = 24 - r2
            float r2 = android.util.TypedValue.complexToFloat(r9)     // Catch:{ all -> 0x0080 }
            r11 = 0
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            int r2 = r2 + 10665
            char r11 = (char) r2     // Catch:{ all -> 0x0080 }
            int r2 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x0080 }
            int r12 = r2 + 237
            java.lang.String r15 = "D"
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x0080 }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0080 }
            r2[r9] = r13     // Catch:{ all -> 0x0080 }
            r13 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
            r14 = 0
            r16 = r2
            java.lang.Object r2 = com.facetec.sdk.jf.c(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0080 }
        L_0x00db:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0080 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r3)     // Catch:{ all -> 0x0080 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0080 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0080 }
            boolean r3 = f10100b
            r9 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            if (r3 == 0) goto L_0x015c
            int r0 = r1.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r3 = 0
            r6.f11811a = r3
        L_0x00f9:
            int r3 = r6.f11811a
            int r5 = r6.f11812c
            if (r3 >= r5) goto L_0x0153
            int r5 = r5 - r4
            int r5 = r5 - r3
            byte r5 = r1[r5]
            int r5 = r5 + r31
            char r5 = r7[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r0[r3] = r5
            r3 = 2
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x0080 }
            r5[r4] = r6     // Catch:{ all -> 0x0080 }
            r3 = 0
            r5[r3] = r6     // Catch:{ all -> 0x0080 }
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0080 }
            if (r3 != 0) goto L_0x0149
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0080 }
            int r3 = r3 >> 16
            int r11 = r3 + 24
            int r3 = android.text.TextUtils.getTrimmedLength(r8)     // Catch:{ all -> 0x0080 }
            char r12 = (char) r3     // Catch:{ all -> 0x0080 }
            r3 = 0
            int r13 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x0080 }
            int r13 = 1489 - r13
            byte r14 = (byte) r3     // Catch:{ all -> 0x0080 }
            byte r15 = (byte) r14     // Catch:{ all -> 0x0080 }
            int r9 = r15 + -1
            byte r9 = (byte) r9     // Catch:{ all -> 0x0080 }
            java.lang.String r16 = $$c(r14, r15, r9)     // Catch:{ all -> 0x0080 }
            r9 = 2
            java.lang.Class[] r15 = new java.lang.Class[r9]     // Catch:{ all -> 0x0080 }
            r15[r3] = r10     // Catch:{ all -> 0x0080 }
            r15[r4] = r10     // Catch:{ all -> 0x0080 }
            r14 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r3 = 0
            r9 = r15
            r15 = r3
            r17 = r9
            java.lang.Object r3 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0080 }
        L_0x0149:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0080 }
            r9 = 0
            r3.invoke(r9, r5)     // Catch:{ all -> 0x0080 }
            r9 = 2077780618(0x7bd86a8a, float:2.247394E36)
            goto L_0x00f9
        L_0x0153:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r3 = 0
            r33[r3] = r1
            return
        L_0x015c:
            r3 = 0
            boolean r1 = f10101c
            if (r1 == 0) goto L_0x01d1
            int r0 = r5.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r3
        L_0x0168:
            int r1 = r6.f11811a
            int r3 = r6.f11812c
            if (r1 >= r3) goto L_0x01c8
            int r3 = r3 - r4
            int r3 = r3 - r1
            char r3 = r5[r3]
            int r3 = r3 - r31
            char r3 = r7[r3]
            int r3 = r3 - r2
            char r3 = (char) r3
            r0[r1] = r3
            r1 = 2
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0080 }
            r3[r4] = r6     // Catch:{ all -> 0x0080 }
            r1 = 0
            r3[r1] = r6     // Catch:{ all -> 0x0080 }
            r9 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Object r11 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0080 }
            if (r11 != 0) goto L_0x01c0
            double r11 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r1)     // Catch:{ all -> 0x0080 }
            r13 = 0
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r22 = r15 + 24
            int r11 = android.text.TextUtils.getOffsetBefore(r8, r1)     // Catch:{ all -> 0x0080 }
            char r11 = (char) r11     // Catch:{ all -> 0x0080 }
            int r12 = android.graphics.Color.red(r1)     // Catch:{ all -> 0x0080 }
            int r12 = 1489 - r12
            byte r13 = (byte) r1     // Catch:{ all -> 0x0080 }
            byte r14 = (byte) r13     // Catch:{ all -> 0x0080 }
            int r15 = r14 + -1
            byte r15 = (byte) r15     // Catch:{ all -> 0x0080 }
            java.lang.String r27 = $$c(r13, r14, r15)     // Catch:{ all -> 0x0080 }
            r13 = 2
            java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x0080 }
            r14[r1] = r10     // Catch:{ all -> 0x0080 }
            r14[r4] = r10     // Catch:{ all -> 0x0080 }
            r25 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r26 = 0
            r23 = r11
            r24 = r12
            r28 = r14
            java.lang.Object r11 = com.facetec.sdk.jf.c(r22, r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x0080 }
            goto L_0x01c1
        L_0x01c0:
            r13 = 2
        L_0x01c1:
            java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11     // Catch:{ all -> 0x0080 }
            r1 = 0
            r11.invoke(r1, r3)     // Catch:{ all -> 0x0080 }
            goto L_0x0168
        L_0x01c8:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r3 = 0
            r33[r3] = r1
            return
        L_0x01d1:
            int r1 = r0.length
            r6.f11812c = r1
            char[] r1 = new char[r1]
        L_0x01d6:
            r6.f11811a = r3
            int r3 = r6.f11811a
            int r5 = r6.f11812c
            if (r3 >= r5) goto L_0x01ec
            int r5 = r5 - r4
            int r5 = r5 - r3
            r5 = r0[r5]
            int r5 = r5 - r31
            char r5 = r7[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r1[r3] = r5
            int r3 = r3 + r4
            goto L_0x01d6
        L_0x01ec:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r33[r1] = r0
            return
        L_0x01f5:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01fc
            throw r1
        L_0x01fc:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bk.f(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{5, -22, 64, -46};
        $$b = 203;
    }

    public static byte[] e(byte[]... bArr) {
        return MessageDigest.getInstance("SHA-256").digest(c(bArr));
    }

    public static String b(byte[] bArr) {
        char[] cArr = new char[(bArr.length << 1)];
        for (int i6 = 0; i6 < bArr.length; i6++) {
            byte b9 = bArr[i6];
            int i9 = i6 << 1;
            char[] cArr2 = f10102d;
            cArr[i9] = cArr2[(b9 & 255) >>> 4];
            cArr[i9 + 1] = cArr2[b9 & 15];
        }
        return new String(cArr);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static byte[] c(byte[]... r19) {
        /*
            r0 = r19
            r1 = 2
            r2 = 3
            r3 = 4
            r4 = 5
            r5 = 1
            int r6 = r0.length
            r7 = 0
            r8 = 0
            r9 = 0
        L_0x000b:
            if (r8 >= r6) goto L_0x0013
            r10 = r0[r8]
            int r10 = r10.length
            int r9 = r9 + r10
            int r8 = r8 + r5
            goto L_0x000b
        L_0x0013:
            byte[] r6 = new byte[r9]
            int r8 = r0.length
            r9 = 0
            r10 = 0
        L_0x0018:
            if (r9 >= r8) goto L_0x008b
            r11 = r0[r9]
            int r12 = r11.length
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x0082 }
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x0082 }
            r13[r3] = r12     // Catch:{ all -> 0x0082 }
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0082 }
            r13[r2] = r12     // Catch:{ all -> 0x0082 }
            r13[r1] = r6     // Catch:{ all -> 0x0082 }
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0082 }
            r13[r5] = r12     // Catch:{ all -> 0x0082 }
            r13[r7] = r11     // Catch:{ all -> 0x0082 }
            int r12 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0082 }
            int r12 = r12 >> 16
            int r12 = r12 + 127
            java.lang.String r14 = ""
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0082 }
            r3 = 0
            f(r3, r3, r12, r14, r15)     // Catch:{ all -> 0x0082 }
            r12 = r15[r7]     // Catch:{ all -> 0x0082 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0082 }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x0082 }
            long r14 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0082 }
            r17 = 0
            int r2 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r2 = 128 - r2
            java.lang.String r14 = ""
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0082 }
            f(r3, r3, r2, r14, r15)     // Catch:{ all -> 0x0082 }
            r2 = r15[r7]     // Catch:{ all -> 0x0082 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0082 }
            java.lang.Class[] r14 = new java.lang.Class[r4]     // Catch:{ all -> 0x0082 }
            java.lang.Class<java.lang.Object> r15 = java.lang.Object.class
            r14[r7] = r15     // Catch:{ all -> 0x0082 }
            java.lang.Class r17 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0082 }
            r14[r5] = r17     // Catch:{ all -> 0x0082 }
            r14[r1] = r15     // Catch:{ all -> 0x0082 }
            r15 = 3
            r14[r15] = r17     // Catch:{ all -> 0x0082 }
            r16 = 4
            r14[r16] = r17     // Catch:{ all -> 0x0082 }
            java.lang.reflect.Method r2 = r12.getMethod(r2, r14)     // Catch:{ all -> 0x0082 }
            r2.invoke(r3, r13)     // Catch:{ all -> 0x0082 }
            int r2 = r11.length
            int r10 = r10 + r2
            int r9 = r9 + r5
            r2 = 3
            r3 = 4
            goto L_0x0018
        L_0x0082:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x008a
            throw r1
        L_0x008a:
            throw r0
        L_0x008b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bk.c(byte[][]):byte[]");
    }

    public static void c() {
        f10099a = new char[]{2967, 2984, 2947, 3035, 2965, 2971, 2962, 3006, 2944, 2974, 2973, 2988, 2964, 2975, 2990, 2970, 2969};
        f10103e = 11143689;
        f10101c = true;
        f10100b = true;
    }
}
