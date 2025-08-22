package com.facetec.sdk;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

final class JNI {

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f9471a = null;

    /* renamed from: b  reason: collision with root package name */
    private static int f9472b = 1;

    /* renamed from: c  reason: collision with root package name */
    private static final int f9473c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static int f9474d = 0;

    /* renamed from: e  reason: collision with root package name */
    private static final Map<Object, String> f9475e;

    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        long c();
    }

    static {
        c();
        HashMap hashMap = new HashMap();
        f9475e = hashMap;
        hashMap.put(Boolean.TYPE, "Z");
        hashMap.put(Byte.TYPE, "B");
        hashMap.put(Character.TYPE, "C");
        hashMap.put(Double.TYPE, "D");
        hashMap.put(Float.TYPE, "F");
        hashMap.put(Integer.TYPE, "I");
        hashMap.put(Long.TYPE, "J");
        hashMap.put(Short.TYPE, "S");
        hashMap.put(Void.TYPE, "V");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void a(long r16, java.lang.String r18, java.lang.String r19) {
        /*
            com.facetec.sdk.ds r1 = new com.facetec.sdk.ds
            r2 = r16
            r0 = r18
            r4 = r19
            r1.<init>(r2, r0, r4)
            r0 = 73
            byte r0 = (byte) r0
            int r2 = f9473c
            r3 = 3
            int r4 = r2 + 3
            short r4 = (short) r4
            byte[] r5 = f9471a
            r6 = 32
            byte r6 = r5[r6]
            short r6 = (short) r6
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]
            f(r0, r4, r6, r8)
            r0 = 0
            r4 = r8[r0]
            java.lang.String r4 = (java.lang.String) r4
            r6 = 74
            byte r6 = (byte) r6
            r8 = r6 | 160(0xa0, float:2.24E-43)
            short r8 = (short) r8
            int r9 = r2 + -2
            short r9 = (short) r9
            java.lang.Object[] r10 = new java.lang.Object[r7]
            f(r6, r8, r9, r10)
            r6 = r10[r0]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            r8[r0] = r6     // Catch:{ all -> 0x0122 }
            r6 = 23
            byte r9 = r5[r6]     // Catch:{ all -> 0x0122 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x0122 }
            r10 = 219(0xdb, float:3.07E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x0122 }
            int r11 = r2 + -2
            short r11 = (short) r11     // Catch:{ all -> 0x0122 }
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            f(r9, r10, r11, r12)     // Catch:{ all -> 0x0122 }
            r9 = r12[r0]     // Catch:{ all -> 0x0122 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0122 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x0122 }
            r11 = 44
            byte r11 = r5[r11]     // Catch:{ all -> 0x0122 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0122 }
            r12 = 230(0xe6, float:3.22E-43)
            short r12 = (short) r12     // Catch:{ all -> 0x0122 }
            r13 = 129(0x81, float:1.81E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x0122 }
            java.lang.Object[] r14 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            f(r11, r12, r13, r14)     // Catch:{ all -> 0x0122 }
            r11 = r14[r0]     // Catch:{ all -> 0x0122 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0122 }
            byte r5 = r5[r6]     // Catch:{ all -> 0x0122 }
            byte r5 = (byte) r5     // Catch:{ all -> 0x0122 }
            int r2 = r2 + -2
            short r2 = (short) r2     // Catch:{ all -> 0x0122 }
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            f(r5, r10, r2, r12)     // Catch:{ all -> 0x0122 }
            r2 = r12[r0]     // Catch:{ all -> 0x0122 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0122 }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x0122 }
            java.lang.Class[] r5 = new java.lang.Class[r7]     // Catch:{ all -> 0x0122 }
            r5[r0] = r2     // Catch:{ all -> 0x0122 }
            java.lang.reflect.Method r2 = r9.getMethod(r11, r5)     // Catch:{ all -> 0x0122 }
            java.lang.Object r2 = r2.invoke(r4, r8)     // Catch:{ all -> 0x0122 }
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x0122 }
            int r4 = r2.length
            int[] r4 = new int[r4]
            r5 = 0
        L_0x008d:
            int r8 = r2.length
            r9 = 35
            if (r5 >= r8) goto L_0x0125
            r8 = r2[r5]
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            r11[r0] = r8     // Catch:{ all -> 0x0122 }
            byte[] r8 = f9471a     // Catch:{ all -> 0x0122 }
            byte r12 = r8[r6]     // Catch:{ all -> 0x0122 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0122 }
            r13 = 218(0xda, float:3.05E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x0122 }
            r14 = 133(0x85, float:1.86E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x0122 }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            f(r12, r13, r14, r15)     // Catch:{ all -> 0x0122 }
            r12 = r15[r0]     // Catch:{ all -> 0x0122 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0122 }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x0122 }
            byte r9 = r8[r9]     // Catch:{ all -> 0x0122 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x0122 }
            r15 = r9 | 228(0xe4, float:3.2E-43)
            short r15 = (short) r15     // Catch:{ all -> 0x0122 }
            r3 = 149(0x95, float:2.09E-43)
            short r3 = (short) r3     // Catch:{ all -> 0x0122 }
            java.lang.Object[] r6 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            f(r9, r15, r3, r6)     // Catch:{ all -> 0x0122 }
            r3 = r6[r0]     // Catch:{ all -> 0x0122 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0122 }
            r6 = 23
            byte r9 = r8[r6]     // Catch:{ all -> 0x0122 }
            byte r6 = (byte) r9     // Catch:{ all -> 0x0122 }
            int r9 = f9473c     // Catch:{ all -> 0x0122 }
            int r9 = r9 + -2
            short r9 = (short) r9     // Catch:{ all -> 0x0122 }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            f(r6, r10, r9, r15)     // Catch:{ all -> 0x0122 }
            r6 = r15[r0]     // Catch:{ all -> 0x0122 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0122 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0122 }
            java.lang.Class[] r9 = new java.lang.Class[r7]     // Catch:{ all -> 0x0122 }
            r9[r0] = r6     // Catch:{ all -> 0x0122 }
            java.lang.reflect.Method r3 = r12.getMethod(r3, r9)     // Catch:{ all -> 0x0122 }
            r6 = 0
            java.lang.Object r3 = r3.invoke(r6, r11)     // Catch:{ all -> 0x0122 }
            r9 = 23
            byte r11 = r8[r9]     // Catch:{ all -> 0x0122 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0122 }
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            f(r11, r13, r14, r12)     // Catch:{ all -> 0x0122 }
            r11 = r12[r0]     // Catch:{ all -> 0x0122 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0122 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0122 }
            r12 = 125(0x7d, float:1.75E-43)
            byte r8 = r8[r12]     // Catch:{ all -> 0x0122 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x0122 }
            r12 = 227(0xe3, float:3.18E-43)
            short r12 = (short) r12     // Catch:{ all -> 0x0122 }
            r13 = 155(0x9b, float:2.17E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x0122 }
            java.lang.Object[] r14 = new java.lang.Object[r7]     // Catch:{ all -> 0x0122 }
            f(r8, r12, r13, r14)     // Catch:{ all -> 0x0122 }
            r8 = r14[r0]     // Catch:{ all -> 0x0122 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0122 }
            java.lang.reflect.Method r8 = r11.getMethod(r8, r6)     // Catch:{ all -> 0x0122 }
            java.lang.Object r3 = r8.invoke(r3, r6)     // Catch:{ all -> 0x0122 }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x0122 }
            int r3 = r3.intValue()     // Catch:{ all -> 0x0122 }
            r4[r5] = r3
            int r5 = r5 + r7
            r3 = 3
            r6 = 23
            goto L_0x008d
        L_0x0122:
            r0 = move-exception
            goto L_0x01d7
        L_0x0125:
            int r2 = r0 + 1
            r3 = 33
            r0 = r4[r0]     // Catch:{ all -> 0x015b }
            int r0 = r1.a(r0)     // Catch:{ all -> 0x015b }
            r5 = 19
            r6 = 16
            r8 = 21
            r10 = 5
            switch(r0) {
                case -16: goto L_0x01c1;
                case -15: goto L_0x01b1;
                case -14: goto L_0x01a8;
                case -13: goto L_0x01a3;
                case -12: goto L_0x019f;
                case -11: goto L_0x0194;
                case -10: goto L_0x0192;
                case -9: goto L_0x018e;
                case -8: goto L_0x0183;
                case -7: goto L_0x0170;
                case -6: goto L_0x0166;
                case -5: goto L_0x0165;
                case -4: goto L_0x0162;
                case -3: goto L_0x015f;
                case -2: goto L_0x013d;
                case -1: goto L_0x013b;
                default: goto L_0x0139;
            }     // Catch:{ all -> 0x015b }
        L_0x0139:
            r10 = 3
            goto L_0x017f
        L_0x013b:
            r0 = 5
            goto L_0x0125
        L_0x013d:
            r5 = 3
            r1.f10919d = r5     // Catch:{ all -> 0x015b }
            r1.a(r5)     // Catch:{ all -> 0x015b }
            r0 = 4
            r1.a(r0)     // Catch:{ all -> 0x015b }
            long r5 = r1.f10917b     // Catch:{ all -> 0x015b }
            r1.a(r10)     // Catch:{ all -> 0x015b }
            java.lang.Object r0 = r1.f10922g     // Catch:{ all -> 0x015b }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x015b }
            r1.a(r10)     // Catch:{ all -> 0x015b }
            java.lang.Object r8 = r1.f10922g     // Catch:{ all -> 0x015b }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x015b }
            rnm(r5, r0, r8)     // Catch:{ all -> 0x015b }
            goto L_0x0139
        L_0x015b:
            r0 = move-exception
            r10 = 3
            goto L_0x01c5
        L_0x015f:
            r0 = 21
            goto L_0x0125
        L_0x0162:
            r0 = 10
            goto L_0x0125
        L_0x0165:
            return
        L_0x0166:
            int r0 = f9472b     // Catch:{ all -> 0x015b }
            r1.f10919d = r0     // Catch:{ all -> 0x015b }
            r0 = 9
            r1.a(r0)     // Catch:{ all -> 0x015b }
            goto L_0x0139
        L_0x0170:
            r1.f10919d = r7     // Catch:{ all -> 0x015b }
            r10 = 3
            r1.a(r10)     // Catch:{ all -> 0x0181 }
            r0 = 13
            r1.a(r0)     // Catch:{ all -> 0x0181 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0181 }
            f9474d = r0     // Catch:{ all -> 0x0181 }
        L_0x017f:
            r0 = r2
            goto L_0x0125
        L_0x0181:
            r0 = move-exception
            goto L_0x01c5
        L_0x0183:
            r10 = 3
            r1.a(r6)     // Catch:{ all -> 0x0181 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0181 }
            if (r0 != 0) goto L_0x017f
            r0 = 19
            goto L_0x0125
        L_0x018e:
            r10 = 3
            r0 = 20
            goto L_0x0125
        L_0x0192:
            r0 = 1
            goto L_0x0125
        L_0x0194:
            r10 = 3
            r1.a(r6)     // Catch:{ all -> 0x0181 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0181 }
            if (r0 != 0) goto L_0x017f
            r0 = 28
            goto L_0x0125
        L_0x019f:
            r10 = 3
            r0 = 36
            goto L_0x0125
        L_0x01a3:
            r10 = 3
            r0 = 34
            goto L_0x0125
        L_0x01a8:
            r10 = 3
            r1.a(r5)     // Catch:{ all -> 0x0181 }
            java.lang.Object r0 = r1.f10922g     // Catch:{ all -> 0x0181 }
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x0181 }
            throw r0     // Catch:{ all -> 0x0181 }
        L_0x01b1:
            r10 = 3
            r1.a(r8)     // Catch:{ all -> 0x0181 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0181 }
            if (r0 == r9) goto L_0x01bd
            r0 = 8
            goto L_0x0125
        L_0x01bd:
            r0 = 30
            goto L_0x0125
        L_0x01c1:
            r0 = 33
            goto L_0x0125
        L_0x01c5:
            r5 = 31
            if (r2 < r5) goto L_0x01d6
            if (r2 > r3) goto L_0x01d6
            r1.f10924i = r0
            r0 = 24
            r1.a(r0)
            r0 = 29
            goto L_0x0125
        L_0x01d6:
            throw r0
        L_0x01d7:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01de
            throw r1
        L_0x01de:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.JNI.a(long, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0168, code lost:
        r1.a(9);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(java.lang.Class<com.facetec.sdk.cp> r16, java.lang.Class<com.facetec.sdk.dy> r17) {
        /*
            com.facetec.sdk.ds r1 = new com.facetec.sdk.ds
            r0 = r16
            r2 = r17
            r1.<init>((java.lang.Object) r0, (java.lang.Object) r2)
            r0 = 73
            byte r0 = (byte) r0
            short r2 = (short) r0
            r3 = 162(0xa2, float:2.27E-43)
            short r3 = (short) r3
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            f(r0, r2, r3, r5)
            r0 = 0
            r2 = r5[r0]
            java.lang.String r2 = (java.lang.String) r2
            r3 = 74
            byte r3 = (byte) r3
            r5 = r3 | 160(0xa0, float:2.24E-43)
            short r5 = (short) r5
            int r6 = f9473c
            r7 = 2
            int r8 = r6 + -2
            short r8 = (short) r8
            java.lang.Object[] r9 = new java.lang.Object[r4]
            f(r3, r5, r8, r9)
            r3 = r9[r0]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            r5[r0] = r3     // Catch:{ all -> 0x011d }
            byte[] r3 = f9471a     // Catch:{ all -> 0x011d }
            r8 = 23
            byte r9 = r3[r8]     // Catch:{ all -> 0x011d }
            byte r9 = (byte) r9     // Catch:{ all -> 0x011d }
            r10 = 219(0xdb, float:3.07E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x011d }
            int r11 = r6 + -2
            short r11 = (short) r11     // Catch:{ all -> 0x011d }
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            f(r9, r10, r11, r12)     // Catch:{ all -> 0x011d }
            r9 = r12[r0]     // Catch:{ all -> 0x011d }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x011d }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x011d }
            r11 = 44
            byte r12 = r3[r11]     // Catch:{ all -> 0x011d }
            byte r12 = (byte) r12     // Catch:{ all -> 0x011d }
            r13 = 230(0xe6, float:3.22E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x011d }
            r14 = 129(0x81, float:1.81E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x011d }
            java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            f(r12, r13, r14, r15)     // Catch:{ all -> 0x011d }
            r12 = r15[r0]     // Catch:{ all -> 0x011d }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x011d }
            byte r3 = r3[r8]     // Catch:{ all -> 0x011d }
            byte r3 = (byte) r3     // Catch:{ all -> 0x011d }
            int r6 = r6 - r7
            short r6 = (short) r6     // Catch:{ all -> 0x011d }
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            f(r3, r10, r6, r13)     // Catch:{ all -> 0x011d }
            r3 = r13[r0]     // Catch:{ all -> 0x011d }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x011d }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x011d }
            java.lang.Class[] r6 = new java.lang.Class[r4]     // Catch:{ all -> 0x011d }
            r6[r0] = r3     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r3 = r9.getMethod(r12, r6)     // Catch:{ all -> 0x011d }
            java.lang.Object r2 = r3.invoke(r2, r5)     // Catch:{ all -> 0x011d }
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x011d }
            int r3 = r2.length
            int[] r3 = new int[r3]
            r5 = 0
        L_0x0086:
            int r6 = r2.length
            r9 = 35
            if (r5 >= r6) goto L_0x0120
            r6 = r2[r5]
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            r12[r0] = r6     // Catch:{ all -> 0x011d }
            byte[] r6 = f9471a     // Catch:{ all -> 0x011d }
            byte r13 = r6[r8]     // Catch:{ all -> 0x011d }
            byte r13 = (byte) r13     // Catch:{ all -> 0x011d }
            r14 = 218(0xda, float:3.05E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x011d }
            r15 = 133(0x85, float:1.86E-43)
            short r15 = (short) r15     // Catch:{ all -> 0x011d }
            java.lang.Object[] r11 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            f(r13, r14, r15, r11)     // Catch:{ all -> 0x011d }
            r11 = r11[r0]     // Catch:{ all -> 0x011d }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x011d }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x011d }
            byte r9 = r6[r9]     // Catch:{ all -> 0x011d }
            byte r9 = (byte) r9     // Catch:{ all -> 0x011d }
            r13 = r9 | 228(0xe4, float:3.2E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x011d }
            r7 = 149(0x95, float:2.09E-43)
            short r7 = (short) r7     // Catch:{ all -> 0x011d }
            java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            f(r9, r13, r7, r8)     // Catch:{ all -> 0x011d }
            r7 = r8[r0]     // Catch:{ all -> 0x011d }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x011d }
            r8 = 23
            byte r9 = r6[r8]     // Catch:{ all -> 0x011d }
            byte r8 = (byte) r9     // Catch:{ all -> 0x011d }
            int r9 = f9473c     // Catch:{ all -> 0x011d }
            r13 = 2
            int r9 = r9 - r13
            short r9 = (short) r9     // Catch:{ all -> 0x011d }
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            f(r8, r10, r9, r13)     // Catch:{ all -> 0x011d }
            r8 = r13[r0]     // Catch:{ all -> 0x011d }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x011d }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x011d }
            java.lang.Class[] r9 = new java.lang.Class[r4]     // Catch:{ all -> 0x011d }
            r9[r0] = r8     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r7 = r11.getMethod(r7, r9)     // Catch:{ all -> 0x011d }
            r8 = 0
            java.lang.Object r7 = r7.invoke(r8, r12)     // Catch:{ all -> 0x011d }
            r9 = 23
            byte r11 = r6[r9]     // Catch:{ all -> 0x011d }
            byte r11 = (byte) r11     // Catch:{ all -> 0x011d }
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            f(r11, r14, r15, r12)     // Catch:{ all -> 0x011d }
            r11 = r12[r0]     // Catch:{ all -> 0x011d }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x011d }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x011d }
            r12 = 125(0x7d, float:1.75E-43)
            byte r6 = r6[r12]     // Catch:{ all -> 0x011d }
            byte r6 = (byte) r6     // Catch:{ all -> 0x011d }
            r12 = 227(0xe3, float:3.18E-43)
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            r13 = 155(0x9b, float:2.17E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x011d }
            java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch:{ all -> 0x011d }
            f(r6, r12, r13, r14)     // Catch:{ all -> 0x011d }
            r6 = r14[r0]     // Catch:{ all -> 0x011d }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r6 = r11.getMethod(r6, r8)     // Catch:{ all -> 0x011d }
            java.lang.Object r6 = r6.invoke(r7, r8)     // Catch:{ all -> 0x011d }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ all -> 0x011d }
            int r6 = r6.intValue()     // Catch:{ all -> 0x011d }
            r3[r5] = r6
            int r5 = r5 + r4
            r7 = 2
            r8 = 23
            r11 = 44
            goto L_0x0086
        L_0x011d:
            r0 = move-exception
            goto L_0x0209
        L_0x0120:
            int r2 = r0 + 1
            r5 = 24
            r6 = 41
            r7 = 25
            r0 = r3[r0]     // Catch:{ all -> 0x01ef }
            int r0 = r1.a(r0)     // Catch:{ all -> 0x01ef }
            r8 = 21
            r10 = 13
            r11 = 9
            r12 = 19
            r13 = 3
            switch(r0) {
                case -20: goto L_0x01ea;
                case -19: goto L_0x01d8;
                case -18: goto L_0x01d4;
                case -17: goto L_0x01c5;
                case -16: goto L_0x01c0;
                case -15: goto L_0x01bc;
                case -14: goto L_0x01ae;
                case -13: goto L_0x019e;
                case -12: goto L_0x0198;
                case -11: goto L_0x018f;
                case -10: goto L_0x018b;
                case -9: goto L_0x0187;
                case -8: goto L_0x017a;
                case -7: goto L_0x016c;
                case -6: goto L_0x0163;
                case -5: goto L_0x0162;
                case -4: goto L_0x015f;
                case -3: goto L_0x015b;
                case -2: goto L_0x013f;
                case -1: goto L_0x013d;
                default: goto L_0x013a;
            }
        L_0x013a:
            r14 = 2
            goto L_0x01ab
        L_0x013d:
            r0 = 4
            goto L_0x0120
        L_0x013f:
            r14 = 2
            r1.f10919d = r14     // Catch:{ all -> 0x0158 }
            r1.a(r13)     // Catch:{ all -> 0x0158 }
            r0 = 5
            r1.a(r0)     // Catch:{ all -> 0x0158 }
            java.lang.Object r8 = r1.f10922g     // Catch:{ all -> 0x0158 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x0158 }
            r1.a(r0)     // Catch:{ all -> 0x0158 }
            java.lang.Object r0 = r1.f10922g     // Catch:{ all -> 0x0158 }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x0158 }
            fnm(r8, r0)     // Catch:{ all -> 0x0158 }
            goto L_0x01ab
        L_0x0158:
            r0 = move-exception
            goto L_0x01f1
        L_0x015b:
            r14 = 2
            r0 = 10
            goto L_0x0120
        L_0x015f:
            r0 = 25
            goto L_0x0120
        L_0x0162:
            return
        L_0x0163:
            r14 = 2
            int r0 = f9474d     // Catch:{ all -> 0x0158 }
            r1.f10919d = r0     // Catch:{ all -> 0x0158 }
        L_0x0168:
            r1.a(r11)     // Catch:{ all -> 0x0158 }
            goto L_0x01ab
        L_0x016c:
            r14 = 2
            r1.f10919d = r4     // Catch:{ all -> 0x0158 }
            r1.a(r13)     // Catch:{ all -> 0x0158 }
            r1.a(r10)     // Catch:{ all -> 0x0158 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0158 }
            f9472b = r0     // Catch:{ all -> 0x0158 }
            goto L_0x01ab
        L_0x017a:
            r14 = 2
            r0 = 29
            r1.a(r0)     // Catch:{ all -> 0x0158 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0158 }
            if (r0 != 0) goto L_0x01ab
            r0 = 17
            goto L_0x0120
        L_0x0187:
            r14 = 2
            r0 = 49
            goto L_0x0120
        L_0x018b:
            r14 = 2
            r0 = 47
            goto L_0x0120
        L_0x018f:
            r14 = 2
            r1.a(r12)     // Catch:{ all -> 0x0158 }
            java.lang.Object r0 = r1.f10922g     // Catch:{ all -> 0x0158 }
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x0158 }
            throw r0     // Catch:{ all -> 0x0158 }
        L_0x0198:
            r14 = 2
            int r0 = f9472b     // Catch:{ all -> 0x0158 }
            r1.f10919d = r0     // Catch:{ all -> 0x0158 }
            goto L_0x0168
        L_0x019e:
            r14 = 2
            r1.f10919d = r4     // Catch:{ all -> 0x0158 }
            r1.a(r13)     // Catch:{ all -> 0x0158 }
            r1.a(r10)     // Catch:{ all -> 0x0158 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0158 }
            f9474d = r0     // Catch:{ all -> 0x0158 }
        L_0x01ab:
            r0 = r2
            goto L_0x0120
        L_0x01ae:
            r14 = 2
            r0 = 16
            r1.a(r0)     // Catch:{ all -> 0x0158 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0158 }
            if (r0 != 0) goto L_0x01ab
            r0 = 33
            goto L_0x0120
        L_0x01bc:
            r0 = 44
            goto L_0x0120
        L_0x01c0:
            r14 = 2
            r0 = 42
            goto L_0x0120
        L_0x01c5:
            r14 = 2
            r1.a(r8)     // Catch:{ all -> 0x0158 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0158 }
            if (r0 == 0) goto L_0x01d0
            r0 = 1
            goto L_0x0120
        L_0x01d0:
            r0 = 35
            goto L_0x0120
        L_0x01d4:
            r0 = 41
            goto L_0x0120
        L_0x01d8:
            r14 = 2
            r1.a(r8)     // Catch:{ all -> 0x0158 }
            int r0 = r1.f10920e     // Catch:{ all -> 0x0158 }
            if (r0 == r5) goto L_0x01e2
            if (r0 == r9) goto L_0x01e6
        L_0x01e2:
            r0 = 19
            goto L_0x0120
        L_0x01e6:
            r0 = 8
            goto L_0x0120
        L_0x01ea:
            r14 = 2
            r0 = 46
            goto L_0x0120
        L_0x01ef:
            r0 = move-exception
            r14 = 2
        L_0x01f1:
            r8 = 20
            if (r2 < r8) goto L_0x01fa
            if (r2 > r7) goto L_0x01fa
            r2 = 18
            goto L_0x0202
        L_0x01fa:
            r7 = 37
            if (r2 < r7) goto L_0x0208
            if (r2 > r6) goto L_0x0208
            r2 = 34
        L_0x0202:
            r1.f10924i = r0
            r1.a(r5)
            goto L_0x01ab
        L_0x0208:
            throw r0
        L_0x0209:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0210
            throw r1
        L_0x0210:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.JNI.b(java.lang.Class, java.lang.Class):void");
    }

    public static void c() {
        byte[] bArr = new byte[1069];
        System.arraycopy("sÙõ\u0004û\u0005û\u0006ú\u0001\u0005ú\u0001\u0006ù\nö\u000bõ\u0001\u0007ø\fô\u0001\b÷\u0001\tö\u0005ÿü\u0005\u0000û\u0005\u0001ú\u0001\nõ\u0005\u0003ø\u0005\u0004÷\u0001\u000bô\u0001\fó\u0001\u0004ÿü\u0001\u0004ÿü\u0001\tö\u0005\u0006õ\u0005\u0001ú\u0001\nõ\u0005\u0007ô\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0001\u0004\u0002ù\u0001\u0004\u0003ø\fô\u0006þü\u0001\b÷\u0001\u0004\u0004÷\u0006\u0000ú\u0001\u0004\u0005ö\u0006\u0001ù\u0001\u0004\u0005÷\u0015ëÍ>õ\rùÇ%!þ÷\u0005ùýüý\u000b÷\u0015ëÍ>õ\rùÇ\u001b%\u0006ñ\u0002þ\rë\u000b\tðê\u0017\u0005\u0006â\u000b\u000b\tð\u0004û\u0006\u0003÷\u0001\u0005ú\u0001\u0006ù\u0005\u0003ø\u0005\u0003ø\u0006\u0004ö\u0001\u0007ø\fô\u0001\b÷\u0001\tö\u0006\u0005õ\u0006\u0006ô\u0001\nõ\u0005\u0007ô\u0001\u000bô\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\fô\u0007ýü\u0007þû\u0007ÿú\u000bõ\u0001\b÷\u0001\u0004\u0001ú\u0007\u0000ù\u0007\u0001ø\u0005\u0001ú\u0001\u0004\u0002ù\u0005\u0007ô\u0001\u0004\u0003ø\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0000û\u0006\u0003÷\u0001\u0005ú\u0007\u0002÷\u0007\u0003ö\u000bõ\u0001\u0006ù\u0001\u0004\u0006õ\u0007\u0004õ\u0001\u0004\u0007ô\u0007\u0005ô\u0001\u0004\u0007ô\u0001\u0004\bó\u0006\u0001ù\u0001\u0005þü\u0007\u0006ó\u0001\u0005þ\u0004û\býû\u0001\u0005ú\bþú\býû\u0001\u0006ù\bÿù\u0001\u0007ø\u0001\b÷\nö\u000bõ\u0001\tö\fô\u0001\nõ\u0001\u000bô\b\u0000ø\b\u0001÷\u0005\u0004÷\u0001\fó\u0005\u0007ô\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0001\u0004\u0001ú\u0001\u0004\u0002ù\b\u0002ö\b\u0001÷\u0005\u0004÷\u0001\u0004\u0003ø\u0005\u0007ô\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0006õ\u0001\u0004\u0007ô\býû\u0001\u0005ú\bþú\býû\u0001\u0006ù\bÿù\u0001\u0007ø\b\u0003õ\b\u0004ô\u0001\b÷\u0001\u0004\bó\u0007\u0004õ\u0001\u0005þü\u0007\u0005ô\u0001\u0005þ÷\u0015ëÍ>õ\rùÇDó\u0001\u0006ùþ\u0011º\u001f\u0018\u000fô\u0007õþ\u000fÚ\u0013\fø\u0004û\u0001\u0005ú\u0001\u0006ù\b\u0005ó\tûü\u0001\u0007ø\tüû\týú\tþù\tÿø\u0001\b÷\t\u0001ö\u0001\tö\u0001\nõ\u0001\u000bô\býû\t\u0002õ\t\u0003ô\t\u0004ó\u0001\fó\u0001\u0004ÿü\u000bõ\núü\u0001\u0004\u0000û\nûû\u0001\u0004\u0001ú\tûü\u0001\u0004\u0002ù\u0001\fó\u0001\u0004ÿü\u000bõ\nüú\u0001\u0004\u0003ø\u0001\u0004\u0004÷\nýù\u0006\u0004ö\u0001\u0004\u0005ö\nýù\u0006\u0004ö\u0001\u0004\u0006õ\u0005\u0003ø\u0005\u0007ô\u000bõ\u0001\u0004\u0006õ\u0001\u0004\u0007ô\nþø\b\u0001÷\u0005\u0004÷\u0001\u0004\bó\u0005\u0003ø\u0005\u0004÷\u0001\u0005þü\u0001\u0005ÿû\u0001\u0005\u0000ú\u0001\u0005\u0000ú\u0001\u0004\u0007ô\nÿ÷\n\u0000ö\u0005\u0004÷\u0001\u0004\bó\u0005\u0003ø\u0005\u0004÷\u0001\u0005\u0001ù\u0001\u0005\u0002ø\u0001\u0005\u0003÷\u0001\u0005\u0003÷\u0001\u0005\u0004ö\u0007\u0005ô\u0001\u0005\u0005õ\u0007\u0004õ\u0001\u0005\u0005÷\u0015ëÍ>õ\rùÇ%!þ÷\u0005ùÛ3ô\u0003ø\u0001\rþ\u000fÜ\u0011\u0011ï\fø\u000fñ\râ%÷õ\u000e\u000f\u0000õ\töþ\u000fÞ\u0013\u000f\u0001ýüæ%÷õ\u0004û\tûü\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\tûü\u0001\tö\n\u0001õ\u0001\nõ\u0001\u000bô\tûü\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\tûü\u0001\u0004\u0002ù\u0001\u0004\u0003ø\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0006õ\tûü\u0001\u0004\u0007ô\u0001\u0004\bó\u0001\u0005þü\u0001\u0005ÿû\u0001\u000bô\tûü\u0001\u0005\u0000ú\n\u0002ô\u0001\u0005\u0001ù\u0001\u0004ÿü\n\u0003ó\u0001\u0005\u0002ø\u0001\u0004\u0000û\u0001\u0004\u0001ú\nö\u000bõ\u0001\u0005\u0003÷\fô\u0001\u0004\u0001ú\u0001\u0005\u0004ö\u000bùü\u000búû\u0006\u0006ô\u0001\u0005\u0005õ\u0005\u0007ô\u0001\u0005\u0006ô\u0001\u0005\u0007ó\u0001\u0006ýü\u0001\u0006ýü\u0001\u0006þû\u000bûú\b\u0001÷\u0005\u0004÷\u0001\u0006ÿú\u0005\u0003ø\u0005\u0004÷\u0001\u0006\u0000ù\u0001\u0006\u0001ø\u0001\u0006\u0002÷\u0001\u0006\u0002÷\u0001\u0006\u0003ö\u000büù\u0001\u0006\u0004õ\u000býø\u0001\u0006\u0004÷\u0015ëÍGÿõ\u0003Â\u001f\u0014\u000fþ\u000f÷\u0015ëÍ>õ\rùÇ!\u0013\bûþ\u0011ó\u000büõ\u0002\u0002".getBytes("ISO-8859-1"), 0, bArr, 0, 1069);
        f9471a = bArr;
        f9473c = 116;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0151, code lost:
        r0.f10919d = r2;
        r0.a(9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0176, code lost:
        r0.f10924i = r2;
        r0.a(40);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String d(java.lang.Class<?> r16) {
        /*
            com.facetec.sdk.ds r0 = new com.facetec.sdk.ds
            r1 = r16
            r0.<init>(r1)
            r1 = 73
            byte r1 = (byte) r1
            byte[] r2 = f9471a
            r3 = 35
            byte r4 = r2[r3]
            short r4 = (short) r4
            r5 = r4 | 795(0x31b, float:1.114E-42)
            short r5 = (short) r5
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            f(r1, r4, r5, r7)
            r1 = 0
            r4 = r7[r1]
            java.lang.String r4 = (java.lang.String) r4
            r5 = 74
            byte r5 = (byte) r5
            r7 = r5 | 160(0xa0, float:2.24E-43)
            short r7 = (short) r7
            int r8 = f9473c
            r9 = 2
            int r10 = r8 + -2
            short r10 = (short) r10
            java.lang.Object[] r11 = new java.lang.Object[r6]
            f(r5, r7, r10, r11)
            r5 = r11[r1]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            r7[r1] = r5     // Catch:{ all -> 0x011d }
            r5 = 23
            byte r10 = r2[r5]     // Catch:{ all -> 0x011d }
            byte r10 = (byte) r10     // Catch:{ all -> 0x011d }
            r11 = 219(0xdb, float:3.07E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x011d }
            int r12 = r8 + -2
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r10, r11, r12, r13)     // Catch:{ all -> 0x011d }
            r10 = r13[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x011d }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x011d }
            r12 = 44
            byte r12 = r2[r12]     // Catch:{ all -> 0x011d }
            byte r12 = (byte) r12     // Catch:{ all -> 0x011d }
            r13 = 230(0xe6, float:3.22E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x011d }
            r14 = 129(0x81, float:1.81E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x011d }
            java.lang.Object[] r15 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r12, r13, r14, r15)     // Catch:{ all -> 0x011d }
            r12 = r15[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x011d }
            byte r2 = r2[r5]     // Catch:{ all -> 0x011d }
            byte r2 = (byte) r2     // Catch:{ all -> 0x011d }
            int r8 = r8 - r9
            short r8 = (short) r8     // Catch:{ all -> 0x011d }
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r2, r11, r8, r13)     // Catch:{ all -> 0x011d }
            r2 = r13[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x011d }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x011d }
            java.lang.Class[] r8 = new java.lang.Class[r6]     // Catch:{ all -> 0x011d }
            r8[r1] = r2     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r2 = r10.getMethod(r12, r8)     // Catch:{ all -> 0x011d }
            java.lang.Object r2 = r2.invoke(r4, r7)     // Catch:{ all -> 0x011d }
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x011d }
            int r4 = r2.length
            int[] r4 = new int[r4]
            r7 = 0
        L_0x0088:
            int r8 = r2.length
            if (r7 >= r8) goto L_0x0120
            r8 = r2[r7]
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            r10[r1] = r8     // Catch:{ all -> 0x011d }
            byte[] r8 = f9471a     // Catch:{ all -> 0x011d }
            byte r12 = r8[r5]     // Catch:{ all -> 0x011d }
            byte r12 = (byte) r12     // Catch:{ all -> 0x011d }
            r13 = 218(0xda, float:3.05E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x011d }
            r14 = 133(0x85, float:1.86E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x011d }
            java.lang.Object[] r15 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r12, r13, r14, r15)     // Catch:{ all -> 0x011d }
            r12 = r15[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x011d }
            java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x011d }
            byte r15 = r8[r3]     // Catch:{ all -> 0x011d }
            byte r15 = (byte) r15     // Catch:{ all -> 0x011d }
            r3 = r15 | 228(0xe4, float:3.2E-43)
            short r3 = (short) r3     // Catch:{ all -> 0x011d }
            r9 = 149(0x95, float:2.09E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x011d }
            java.lang.Object[] r5 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r15, r3, r9, r5)     // Catch:{ all -> 0x011d }
            r3 = r5[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x011d }
            r5 = 23
            byte r9 = r8[r5]     // Catch:{ all -> 0x011d }
            byte r5 = (byte) r9     // Catch:{ all -> 0x011d }
            int r9 = f9473c     // Catch:{ all -> 0x011d }
            r15 = 2
            int r9 = r9 - r15
            short r9 = (short) r9     // Catch:{ all -> 0x011d }
            java.lang.Object[] r15 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r5, r11, r9, r15)     // Catch:{ all -> 0x011d }
            r5 = r15[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x011d }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x011d }
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x011d }
            r9[r1] = r5     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r3 = r12.getMethod(r3, r9)     // Catch:{ all -> 0x011d }
            r5 = 0
            java.lang.Object r3 = r3.invoke(r5, r10)     // Catch:{ all -> 0x011d }
            r9 = 23
            byte r10 = r8[r9]     // Catch:{ all -> 0x011d }
            byte r9 = (byte) r10     // Catch:{ all -> 0x011d }
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r9, r13, r14, r10)     // Catch:{ all -> 0x011d }
            r9 = r10[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x011d }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x011d }
            r10 = 125(0x7d, float:1.75E-43)
            byte r8 = r8[r10]     // Catch:{ all -> 0x011d }
            byte r8 = (byte) r8     // Catch:{ all -> 0x011d }
            r10 = 227(0xe3, float:3.18E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x011d }
            r12 = 155(0x9b, float:2.17E-43)
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r8, r10, r12, r13)     // Catch:{ all -> 0x011d }
            r8 = r13[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r8 = r9.getMethod(r8, r5)     // Catch:{ all -> 0x011d }
            java.lang.Object r3 = r8.invoke(r3, r5)     // Catch:{ all -> 0x011d }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x011d }
            int r3 = r3.intValue()     // Catch:{ all -> 0x011d }
            r4[r7] = r3
            int r7 = r7 + r6
            r3 = 35
            r5 = 23
            r9 = 2
            goto L_0x0088
        L_0x011d:
            r0 = move-exception
            goto L_0x0428
        L_0x0120:
            r2 = 0
        L_0x0121:
            int r3 = r2 + 1
            r2 = r4[r2]
            int r2 = r0.a(r2)
            r8 = 229(0xe5, float:3.21E-43)
            r9 = 120(0x78, float:1.68E-43)
            r10 = 740(0x2e4, float:1.037E-42)
            r12 = 212(0xd4, float:2.97E-43)
            r13 = 16
            r14 = 9
            r5 = 40
            r15 = 5
            r7 = 3
            switch(r2) {
                case -37: goto L_0x0424;
                case -36: goto L_0x0411;
                case -35: goto L_0x040d;
                case -34: goto L_0x0409;
                case -33: goto L_0x03fc;
                case -32: goto L_0x03eb;
                case -31: goto L_0x03e7;
                case -30: goto L_0x03e4;
                case -29: goto L_0x03e0;
                case -28: goto L_0x03d5;
                case -27: goto L_0x03c6;
                case -26: goto L_0x03c2;
                case -25: goto L_0x03be;
                case -24: goto L_0x036d;
                case -23: goto L_0x0307;
                case -22: goto L_0x02f5;
                case -21: goto L_0x02f1;
                case -20: goto L_0x02ed;
                case -19: goto L_0x02e1;
                case -18: goto L_0x027b;
                case -17: goto L_0x0277;
                case -16: goto L_0x0273;
                case -15: goto L_0x026f;
                case -14: goto L_0x0264;
                case -13: goto L_0x0252;
                case -12: goto L_0x0248;
                case -11: goto L_0x0238;
                case -10: goto L_0x01d9;
                case -9: goto L_0x01c8;
                case -8: goto L_0x0180;
                case -7: goto L_0x017d;
                case -6: goto L_0x0166;
                case -5: goto L_0x0163;
                case -4: goto L_0x0161;
                case -3: goto L_0x0158;
                case -2: goto L_0x0141;
                case -1: goto L_0x013e;
                default: goto L_0x013c;
            }
        L_0x013c:
            goto L_0x03f9
        L_0x013e:
            r2 = 37
            goto L_0x0121
        L_0x0141:
            r0.f10919d = r6
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            java.lang.Class r2 = (java.lang.Class) r2
            boolean r2 = r2.isArray()
        L_0x0151:
            r0.f10919d = r2
            r0.a(r14)
            goto L_0x03f9
        L_0x0158:
            r0.a(r13)
            int r2 = r0.f10920e
            if (r2 != 0) goto L_0x03f9
            r2 = 5
            goto L_0x0121
        L_0x0161:
            r2 = 6
            goto L_0x0121
        L_0x0163:
            r2 = 16
            goto L_0x0121
        L_0x0166:
            r0.f10919d = r6
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.Class r2 = r2.getComponentType()
        L_0x0176:
            r0.f10924i = r2
            r0.a(r5)
            goto L_0x03f9
        L_0x017d:
            java.lang.String r2 = "["
            goto L_0x0176
        L_0x0180:
            r0.f10919d = r6
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            r7[r1] = r2     // Catch:{ all -> 0x011d }
            byte[] r2 = f9471a     // Catch:{ all -> 0x011d }
            r8 = 23
            byte r9 = r2[r8]     // Catch:{ all -> 0x011d }
            byte r8 = (byte) r9     // Catch:{ all -> 0x011d }
            short r9 = (short) r12     // Catch:{ all -> 0x011d }
            short r10 = (short) r10     // Catch:{ all -> 0x011d }
            java.lang.Object[] r12 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r8, r9, r10, r12)     // Catch:{ all -> 0x011d }
            r8 = r12[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x011d }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x011d }
            r9 = 23
            byte r2 = r2[r9]     // Catch:{ all -> 0x011d }
            byte r2 = (byte) r2     // Catch:{ all -> 0x011d }
            int r9 = f9473c     // Catch:{ all -> 0x011d }
            r10 = 2
            int r9 = r9 - r10
            short r9 = (short) r9     // Catch:{ all -> 0x011d }
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r2, r11, r9, r10)     // Catch:{ all -> 0x011d }
            r2 = r10[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x011d }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x011d }
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x011d }
            r9[r1] = r2     // Catch:{ all -> 0x011d }
            java.lang.reflect.Constructor r2 = r8.getDeclaredConstructor(r9)     // Catch:{ all -> 0x011d }
            java.lang.Object r2 = r2.newInstance(r7)     // Catch:{ all -> 0x011d }
            goto L_0x0176
        L_0x01c8:
            r0.f10919d = r6
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.String r2 = d(r2)
            goto L_0x0176
        L_0x01d9:
            r2 = 2
            r0.f10919d = r2
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            r0.a(r15)
            java.lang.Object r7 = r0.f10922g
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            r13[r1] = r7     // Catch:{ all -> 0x011d }
            byte[] r7 = f9471a     // Catch:{ all -> 0x011d }
            r14 = 23
            byte r15 = r7[r14]     // Catch:{ all -> 0x011d }
            byte r14 = (byte) r15     // Catch:{ all -> 0x011d }
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            short r10 = (short) r10     // Catch:{ all -> 0x011d }
            java.lang.Object[] r15 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r14, r12, r10, r15)     // Catch:{ all -> 0x011d }
            r10 = r15[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x011d }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x011d }
            byte r9 = r7[r9]     // Catch:{ all -> 0x011d }
            byte r9 = (byte) r9     // Catch:{ all -> 0x011d }
            short r8 = (short) r8     // Catch:{ all -> 0x011d }
            r12 = 778(0x30a, float:1.09E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            java.lang.Object[] r14 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r9, r8, r12, r14)     // Catch:{ all -> 0x011d }
            r8 = r14[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x011d }
            r9 = 23
            byte r7 = r7[r9]     // Catch:{ all -> 0x011d }
            byte r7 = (byte) r7     // Catch:{ all -> 0x011d }
            int r9 = f9473c     // Catch:{ all -> 0x011d }
            r12 = 2
            int r9 = r9 - r12
            short r9 = (short) r9     // Catch:{ all -> 0x011d }
            java.lang.Object[] r12 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r7, r11, r9, r12)     // Catch:{ all -> 0x011d }
            r7 = r12[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x011d }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x011d }
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x011d }
            r9[r1] = r7     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r7 = r10.getMethod(r8, r9)     // Catch:{ all -> 0x011d }
            java.lang.Object r2 = r7.invoke(r2, r13)     // Catch:{ all -> 0x011d }
            goto L_0x0176
        L_0x0238:
            r0.f10919d = r6
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            java.lang.String r2 = r2.toString()
            goto L_0x0176
        L_0x0248:
            r1 = 19
            r0.a(r1)
            java.lang.Object r0 = r0.f10922g
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L_0x0252:
            r0.f10919d = r6
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            java.lang.Class r2 = (java.lang.Class) r2
            boolean r2 = r2.isPrimitive()
            goto L_0x0151
        L_0x0264:
            r0.a(r13)
            int r2 = r0.f10920e
            if (r2 != 0) goto L_0x03f9
            r2 = 20
            goto L_0x0121
        L_0x026f:
            r2 = 66
            goto L_0x0121
        L_0x0273:
            r2 = 64
            goto L_0x0121
        L_0x0277:
            java.util.Map<java.lang.Object, java.lang.String> r2 = f9475e
            goto L_0x0176
        L_0x027b:
            r2 = 2
            r0.f10919d = r2
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            r0.a(r15)
            java.lang.Object r7 = r0.f10922g
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            r8[r1] = r7     // Catch:{ all -> 0x011d }
            byte[] r7 = f9471a     // Catch:{ all -> 0x011d }
            r9 = 23
            byte r10 = r7[r9]     // Catch:{ all -> 0x011d }
            byte r9 = (byte) r10     // Catch:{ all -> 0x011d }
            r10 = r9 | 210(0xd2, float:2.94E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x011d }
            r12 = 1029(0x405, float:1.442E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r9, r10, r12, r13)     // Catch:{ all -> 0x011d }
            r9 = r13[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x011d }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x011d }
            r10 = 502(0x1f6, float:7.03E-43)
            byte r10 = r7[r10]     // Catch:{ all -> 0x011d }
            byte r10 = (byte) r10     // Catch:{ all -> 0x011d }
            int r12 = f9473c     // Catch:{ all -> 0x011d }
            int r12 = r12 << r6
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            r13 = 1041(0x411, float:1.459E-42)
            short r13 = (short) r13     // Catch:{ all -> 0x011d }
            java.lang.Object[] r14 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r10, r12, r13, r14)     // Catch:{ all -> 0x011d }
            r10 = r14[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x011d }
            r12 = 23
            byte r7 = r7[r12]     // Catch:{ all -> 0x011d }
            byte r7 = (byte) r7     // Catch:{ all -> 0x011d }
            r12 = 1043(0x413, float:1.462E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r7, r11, r12, r13)     // Catch:{ all -> 0x011d }
            r7 = r13[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x011d }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x011d }
            java.lang.Class[] r12 = new java.lang.Class[r6]     // Catch:{ all -> 0x011d }
            r12[r1] = r7     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r7 = r9.getMethod(r10, r12)     // Catch:{ all -> 0x011d }
            java.lang.Object r2 = r7.invoke(r2, r8)     // Catch:{ all -> 0x011d }
            goto L_0x0176
        L_0x02e1:
            r0.f10919d = r6
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            goto L_0x0176
        L_0x02ed:
            r2 = 40
            goto L_0x0121
        L_0x02f1:
            java.lang.String r2 = "L"
            goto L_0x0176
        L_0x02f5:
            r0.f10919d = r6
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.String r2 = r2.getName()
            goto L_0x0176
        L_0x0307:
            r0.f10919d = r7
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r2 = r0.f10922g
            r7 = 13
            r0.a(r7)
            int r8 = r0.f10920e
            char r8 = (char) r8
            r0.a(r7)
            int r7 = r0.f10920e
            char r7 = (char) r7
            r9 = 2
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x011d }
            java.lang.Character r7 = java.lang.Character.valueOf(r7)     // Catch:{ all -> 0x011d }
            r10[r6] = r7     // Catch:{ all -> 0x011d }
            java.lang.Character r7 = java.lang.Character.valueOf(r8)     // Catch:{ all -> 0x011d }
            r10[r1] = r7     // Catch:{ all -> 0x011d }
            byte[] r7 = f9471a     // Catch:{ all -> 0x011d }
            r8 = 23
            byte r9 = r7[r8]     // Catch:{ all -> 0x011d }
            byte r8 = (byte) r9     // Catch:{ all -> 0x011d }
            int r9 = f9473c     // Catch:{ all -> 0x011d }
            r12 = 2
            int r9 = r9 - r12
            short r9 = (short) r9     // Catch:{ all -> 0x011d }
            java.lang.Object[] r12 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r8, r11, r9, r12)     // Catch:{ all -> 0x011d }
            r8 = r12[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x011d }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x011d }
            r9 = 4
            byte r7 = r7[r9]     // Catch:{ all -> 0x011d }
            byte r7 = (byte) r7     // Catch:{ all -> 0x011d }
            r9 = r7 | 224(0xe0, float:3.14E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x011d }
            r12 = 1058(0x422, float:1.483E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r7, r9, r12, r13)     // Catch:{ all -> 0x011d }
            r7 = r13[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x011d }
            r9 = 2
            java.lang.Class[] r12 = new java.lang.Class[r9]     // Catch:{ all -> 0x011d }
            java.lang.Class r9 = java.lang.Character.TYPE     // Catch:{ all -> 0x011d }
            r12[r1] = r9     // Catch:{ all -> 0x011d }
            r12[r6] = r9     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r7 = r8.getMethod(r7, r12)     // Catch:{ all -> 0x011d }
            java.lang.Object r2 = r7.invoke(r2, r10)     // Catch:{ all -> 0x011d }
            goto L_0x0176
        L_0x036d:
            r2 = 2
            r0.f10919d = r2
            r0.a(r7)
            r0.a(r15)
            java.lang.Object r7 = r0.f10922g
            r13 = 13
            r0.a(r13)
            int r13 = r0.f10920e
            char r13 = (char) r13
            java.lang.Character r13 = java.lang.Character.valueOf(r13)     // Catch:{ all -> 0x011d }
            java.lang.Object[] r14 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            r14[r1] = r13     // Catch:{ all -> 0x011d }
            byte[] r13 = f9471a     // Catch:{ all -> 0x011d }
            r15 = 23
            byte r2 = r13[r15]     // Catch:{ all -> 0x011d }
            byte r2 = (byte) r2     // Catch:{ all -> 0x011d }
            short r12 = (short) r12     // Catch:{ all -> 0x011d }
            short r10 = (short) r10     // Catch:{ all -> 0x011d }
            java.lang.Object[] r15 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r2, r12, r10, r15)     // Catch:{ all -> 0x011d }
            r2 = r15[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x011d }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x011d }
            byte r9 = r13[r9]     // Catch:{ all -> 0x011d }
            byte r9 = (byte) r9     // Catch:{ all -> 0x011d }
            short r8 = (short) r8     // Catch:{ all -> 0x011d }
            r10 = 778(0x30a, float:1.09E-42)
            short r10 = (short) r10     // Catch:{ all -> 0x011d }
            java.lang.Object[] r12 = new java.lang.Object[r6]     // Catch:{ all -> 0x011d }
            f(r9, r8, r10, r12)     // Catch:{ all -> 0x011d }
            r8 = r12[r1]     // Catch:{ all -> 0x011d }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x011d }
            java.lang.Class[] r9 = new java.lang.Class[r6]     // Catch:{ all -> 0x011d }
            java.lang.Class r10 = java.lang.Character.TYPE     // Catch:{ all -> 0x011d }
            r9[r1] = r10     // Catch:{ all -> 0x011d }
            java.lang.reflect.Method r2 = r2.getMethod(r8, r9)     // Catch:{ all -> 0x011d }
            java.lang.Object r2 = r2.invoke(r7, r14)     // Catch:{ all -> 0x011d }
            goto L_0x0176
        L_0x03be:
            r2 = 42
            goto L_0x0121
        L_0x03c2:
            int r2 = f9472b
            goto L_0x0151
        L_0x03c6:
            r0.f10919d = r6
            r0.a(r7)
            r2 = 13
            r0.a(r2)
            int r2 = r0.f10920e
            f9474d = r2
            goto L_0x03f9
        L_0x03d5:
            r0.a(r13)
            int r2 = r0.f10920e
            if (r2 != 0) goto L_0x03f9
            r2 = 50
            goto L_0x0121
        L_0x03e0:
            r2 = 51
            goto L_0x0121
        L_0x03e4:
            r2 = 1
            goto L_0x0121
        L_0x03e7:
            int r2 = f9474d
            goto L_0x0151
        L_0x03eb:
            r0.f10919d = r6
            r0.a(r7)
            r2 = 13
            r0.a(r2)
            int r2 = r0.f10920e
            f9472b = r2
        L_0x03f9:
            r2 = r3
            goto L_0x0121
        L_0x03fc:
            r2 = 29
            r0.a(r2)
            int r2 = r0.f10920e
            if (r2 != 0) goto L_0x03f9
            r2 = 61
            goto L_0x0121
        L_0x0409:
            r2 = 62
            goto L_0x0121
        L_0x040d:
            r2 = 21
            goto L_0x0121
        L_0x0411:
            r2 = 21
            r0.a(r2)
            int r2 = r0.f10920e
            r3 = 81
            if (r2 == r3) goto L_0x0420
            r2 = 26
            goto L_0x0121
        L_0x0420:
            r2 = 52
            goto L_0x0121
        L_0x0424:
            r2 = 63
            goto L_0x0121
        L_0x0428:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x042f
            throw r1
        L_0x042f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.JNI.d(java.lang.Class):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(byte r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = 235 - r7
            int r8 = r8 + 4
            byte[] r0 = f9471a
            int r6 = 118 - r6
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0011
            r3 = r6
            r6 = r7
            r4 = 0
            goto L_0x0025
        L_0x0011:
            r3 = 0
        L_0x0012:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            int r8 = r8 + 1
            if (r4 != r7) goto L_0x0023
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L_0x0023:
            byte r3 = r0[r8]
        L_0x0025:
            int r6 = r6 + r3
            r3 = r4
            goto L_0x0012
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.JNI.f(byte, short, short, java.lang.Object[]):void");
    }

    private static native void fnm(Class<cp> cls, Class<dy> cls2);

    private static native void rnm(long j, String str, String str2);

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0148, code lost:
        r0.f10924i = r2;
        r0.a(40);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x02f9, code lost:
        r0.f10924i = r6;
        r0.a(40);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0349, code lost:
        r2 = r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c(java.lang.reflect.Method r17) {
        /*
            com.facetec.sdk.ds r0 = new com.facetec.sdk.ds
            r1 = r17
            r0.<init>(r1)
            r1 = 73
            byte r1 = (byte) r1
            byte[] r2 = f9471a
            r3 = 10
            byte r3 = r2[r3]
            short r3 = (short) r3
            r4 = r3 | 506(0x1fa, float:7.09E-43)
            short r4 = (short) r4
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            f(r1, r3, r4, r6)
            r1 = 0
            r3 = r6[r1]
            java.lang.String r3 = (java.lang.String) r3
            r4 = 74
            byte r4 = (byte) r4
            r6 = r4 | 160(0xa0, float:2.24E-43)
            short r6 = (short) r6
            int r7 = f9473c
            r8 = 2
            int r9 = r7 + -2
            short r9 = (short) r9
            java.lang.Object[] r10 = new java.lang.Object[r5]
            f(r4, r6, r9, r10)
            r4 = r10[r1]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            r6[r1] = r4     // Catch:{ all -> 0x0120 }
            r4 = 23
            byte r9 = r2[r4]     // Catch:{ all -> 0x0120 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x0120 }
            r10 = 219(0xdb, float:3.07E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x0120 }
            int r11 = r7 + -2
            short r11 = (short) r11     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r9, r10, r11, r12)     // Catch:{ all -> 0x0120 }
            r9 = r12[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0120 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x0120 }
            r11 = 44
            byte r12 = r2[r11]     // Catch:{ all -> 0x0120 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0120 }
            r13 = 230(0xe6, float:3.22E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x0120 }
            r14 = 129(0x81, float:1.81E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r12, r13, r14, r15)     // Catch:{ all -> 0x0120 }
            r12 = r15[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0120 }
            byte r2 = r2[r4]     // Catch:{ all -> 0x0120 }
            byte r2 = (byte) r2     // Catch:{ all -> 0x0120 }
            int r7 = r7 - r8
            short r7 = (short) r7     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r2, r10, r7, r13)     // Catch:{ all -> 0x0120 }
            r2 = r13[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0120 }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x0120 }
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x0120 }
            r7[r1] = r2     // Catch:{ all -> 0x0120 }
            java.lang.reflect.Method r2 = r9.getMethod(r12, r7)     // Catch:{ all -> 0x0120 }
            java.lang.Object r2 = r2.invoke(r3, r6)     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x0120 }
            int r3 = r2.length
            int[] r3 = new int[r3]
            r6 = 0
        L_0x0088:
            int r7 = r2.length
            r9 = 218(0xda, float:3.05E-43)
            if (r6 >= r7) goto L_0x0123
            r7 = r2[r6]
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            r13[r1] = r7     // Catch:{ all -> 0x0120 }
            byte[] r7 = f9471a     // Catch:{ all -> 0x0120 }
            byte r14 = r7[r4]     // Catch:{ all -> 0x0120 }
            byte r14 = (byte) r14     // Catch:{ all -> 0x0120 }
            short r9 = (short) r9     // Catch:{ all -> 0x0120 }
            r15 = 133(0x85, float:1.86E-43)
            short r15 = (short) r15     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r14, r9, r15, r11)     // Catch:{ all -> 0x0120 }
            r11 = r11[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0120 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0120 }
            r14 = 35
            byte r14 = r7[r14]     // Catch:{ all -> 0x0120 }
            byte r14 = (byte) r14     // Catch:{ all -> 0x0120 }
            r12 = r14 | 228(0xe4, float:3.2E-43)
            short r12 = (short) r12     // Catch:{ all -> 0x0120 }
            r8 = 149(0x95, float:2.09E-43)
            short r8 = (short) r8     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r14, r12, r8, r4)     // Catch:{ all -> 0x0120 }
            r4 = r4[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0120 }
            r8 = 23
            byte r12 = r7[r8]     // Catch:{ all -> 0x0120 }
            byte r8 = (byte) r12     // Catch:{ all -> 0x0120 }
            int r12 = f9473c     // Catch:{ all -> 0x0120 }
            r14 = 2
            int r12 = r12 - r14
            short r12 = (short) r12     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r8, r10, r12, r14)     // Catch:{ all -> 0x0120 }
            r8 = r14[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0120 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0120 }
            java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0120 }
            r12[r1] = r8     // Catch:{ all -> 0x0120 }
            java.lang.reflect.Method r4 = r11.getMethod(r4, r12)     // Catch:{ all -> 0x0120 }
            r8 = 0
            java.lang.Object r4 = r4.invoke(r8, r13)     // Catch:{ all -> 0x0120 }
            r8 = 23
            byte r11 = r7[r8]     // Catch:{ all -> 0x0120 }
            byte r8 = (byte) r11     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r8, r9, r15, r11)     // Catch:{ all -> 0x0120 }
            r8 = r11[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0120 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0120 }
            r9 = 125(0x7d, float:1.75E-43)
            byte r7 = r7[r9]     // Catch:{ all -> 0x0120 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0120 }
            r9 = 227(0xe3, float:3.18E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x0120 }
            r11 = 155(0x9b, float:2.17E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r7, r9, r11, r12)     // Catch:{ all -> 0x0120 }
            r7 = r12[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0120 }
            r9 = 0
            java.lang.reflect.Method r7 = r8.getMethod(r7, r9)     // Catch:{ all -> 0x0120 }
            java.lang.Object r4 = r7.invoke(r4, r9)     // Catch:{ all -> 0x0120 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x0120 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x0120 }
            r3[r6] = r4
            int r6 = r6 + r5
            r4 = 23
            r8 = 2
            r11 = 44
            goto L_0x0088
        L_0x0120:
            r0 = move-exception
            goto L_0x03b3
        L_0x0123:
            r2 = 0
        L_0x0124:
            int r4 = r2 + 1
            r2 = r3[r2]
            int r2 = r0.a(r2)
            r14 = 502(0x1f6, float:7.03E-43)
            r15 = 478(0x1de, float:6.7E-43)
            r6 = 211(0xd3, float:2.96E-43)
            r7 = 740(0x2e4, float:1.037E-42)
            r8 = 212(0xd4, float:2.97E-43)
            r11 = 5
            r12 = 3
            r13 = 40
            switch(r2) {
                case -27: goto L_0x03ab;
                case -26: goto L_0x0394;
                case -25: goto L_0x038a;
                case -24: goto L_0x0380;
                case -23: goto L_0x0370;
                case -22: goto L_0x0366;
                case -21: goto L_0x035c;
                case -20: goto L_0x034c;
                case -19: goto L_0x0337;
                case -18: goto L_0x0329;
                case -17: goto L_0x031f;
                case -16: goto L_0x031c;
                case -15: goto L_0x0312;
                case -14: goto L_0x02ff;
                case -13: goto L_0x02bd;
                case -12: goto L_0x0263;
                case -11: goto L_0x025f;
                case -10: goto L_0x01fc;
                case -9: goto L_0x01ea;
                case -8: goto L_0x01e6;
                case -7: goto L_0x01e2;
                case -6: goto L_0x01d5;
                case -5: goto L_0x01d1;
                case -4: goto L_0x0196;
                case -3: goto L_0x014e;
                case -2: goto L_0x0146;
                case -1: goto L_0x0143;
                default: goto L_0x013d;
            }
        L_0x013d:
            r2 = 2
        L_0x013e:
            r14 = 0
            r16 = 23
            goto L_0x0349
        L_0x0143:
            r2 = 34
            goto L_0x0124
        L_0x0146:
            java.lang.String r2 = "("
        L_0x0148:
            r0.f10924i = r2
            r0.a(r13)
            goto L_0x013d
        L_0x014e:
            r0.f10919d = r5
            r0.a(r12)
            r0.a(r11)
            java.lang.Object r2 = r0.f10922g
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            r6[r1] = r2     // Catch:{ all -> 0x0120 }
            byte[] r2 = f9471a     // Catch:{ all -> 0x0120 }
            r11 = 23
            byte r12 = r2[r11]     // Catch:{ all -> 0x0120 }
            byte r11 = (byte) r12     // Catch:{ all -> 0x0120 }
            short r8 = (short) r8     // Catch:{ all -> 0x0120 }
            short r7 = (short) r7     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r11, r8, r7, r12)     // Catch:{ all -> 0x0120 }
            r7 = r12[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0120 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0120 }
            r8 = 23
            byte r2 = r2[r8]     // Catch:{ all -> 0x0120 }
            byte r2 = (byte) r2     // Catch:{ all -> 0x0120 }
            int r8 = f9473c     // Catch:{ all -> 0x0120 }
            r11 = 2
            int r8 = r8 - r11
            short r8 = (short) r8     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r2, r10, r8, r11)     // Catch:{ all -> 0x0120 }
            r2 = r11[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0120 }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x0120 }
            java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch:{ all -> 0x0120 }
            r8[r1] = r2     // Catch:{ all -> 0x0120 }
            java.lang.reflect.Constructor r2 = r7.getDeclaredConstructor(r8)     // Catch:{ all -> 0x0120 }
            java.lang.Object r2 = r2.newInstance(r6)     // Catch:{ all -> 0x0120 }
            goto L_0x0148
        L_0x0196:
            r0.f10919d = r5
            r0.a(r12)
            r0.a(r11)
            java.lang.Object r2 = r0.f10922g
            byte[] r7 = f9471a     // Catch:{ all -> 0x0120 }
            r8 = 23
            byte r11 = r7[r8]     // Catch:{ all -> 0x0120 }
            byte r8 = (byte) r11     // Catch:{ all -> 0x0120 }
            short r6 = (short) r6     // Catch:{ all -> 0x0120 }
            short r11 = (short) r15     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r8, r6, r11, r12)     // Catch:{ all -> 0x0120 }
            r6 = r12[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0120 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0120 }
            byte r7 = r7[r14]     // Catch:{ all -> 0x0120 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0120 }
            short r8 = (short) r9     // Catch:{ all -> 0x0120 }
            r11 = r8 | 544(0x220, float:7.62E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r7, r8, r11, r12)     // Catch:{ all -> 0x0120 }
            r7 = r12[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0120 }
            r8 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r7, r8)     // Catch:{ all -> 0x0120 }
            java.lang.Object r2 = r6.invoke(r2, r8)     // Catch:{ all -> 0x0120 }
            goto L_0x0148
        L_0x01d1:
            r2 = 40
            goto L_0x0124
        L_0x01d5:
            r2 = 55
            r0.a(r2)
            int r2 = r0.f10920e
            if (r2 != 0) goto L_0x0349
            r2 = 14
            goto L_0x0124
        L_0x01e2:
            r2 = 69
            goto L_0x0124
        L_0x01e6:
            r2 = 67
            goto L_0x0124
        L_0x01ea:
            r0.f10919d = r5
            r0.a(r12)
            r0.a(r11)
            java.lang.Object r2 = r0.f10922g
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.String r2 = d(r2)
            goto L_0x0148
        L_0x01fc:
            r2 = 2
            r0.f10919d = r2
            r0.a(r12)
            r0.a(r11)
            java.lang.Object r2 = r0.f10922g
            r0.a(r11)
            java.lang.Object r6 = r0.f10922g
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            r11[r1] = r6     // Catch:{ all -> 0x0120 }
            byte[] r6 = f9471a     // Catch:{ all -> 0x0120 }
            r12 = 23
            byte r14 = r6[r12]     // Catch:{ all -> 0x0120 }
            byte r12 = (byte) r14     // Catch:{ all -> 0x0120 }
            short r8 = (short) r8     // Catch:{ all -> 0x0120 }
            short r7 = (short) r7     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r12, r8, r7, r14)     // Catch:{ all -> 0x0120 }
            r7 = r14[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0120 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0120 }
            r8 = 120(0x78, float:1.68E-43)
            byte r8 = r6[r8]     // Catch:{ all -> 0x0120 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x0120 }
            r12 = 229(0xe5, float:3.21E-43)
            short r12 = (short) r12     // Catch:{ all -> 0x0120 }
            r14 = 778(0x30a, float:1.09E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r8, r12, r14, r15)     // Catch:{ all -> 0x0120 }
            r8 = r15[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0120 }
            r12 = 23
            byte r6 = r6[r12]     // Catch:{ all -> 0x0120 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0120 }
            int r12 = f9473c     // Catch:{ all -> 0x0120 }
            r14 = 2
            int r12 = r12 - r14
            short r12 = (short) r12     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r6, r10, r12, r14)     // Catch:{ all -> 0x0120 }
            r6 = r14[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0120 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0120 }
            java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0120 }
            r12[r1] = r6     // Catch:{ all -> 0x0120 }
            java.lang.reflect.Method r6 = r7.getMethod(r8, r12)     // Catch:{ all -> 0x0120 }
            java.lang.Object r2 = r6.invoke(r2, r11)     // Catch:{ all -> 0x0120 }
            goto L_0x0148
        L_0x025f:
            r2 = 44
            goto L_0x0124
        L_0x0263:
            r2 = 2
            r0.f10919d = r2
            r0.a(r12)
            r0.a(r11)
            java.lang.Object r6 = r0.f10922g
            r11 = 13
            r0.a(r11)
            int r11 = r0.f10920e
            char r11 = (char) r11
            java.lang.Character r11 = java.lang.Character.valueOf(r11)     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            r12[r1] = r11     // Catch:{ all -> 0x0120 }
            byte[] r11 = f9471a     // Catch:{ all -> 0x0120 }
            r14 = 23
            byte r15 = r11[r14]     // Catch:{ all -> 0x0120 }
            byte r14 = (byte) r15     // Catch:{ all -> 0x0120 }
            short r8 = (short) r8     // Catch:{ all -> 0x0120 }
            short r7 = (short) r7     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r14, r8, r7, r15)     // Catch:{ all -> 0x0120 }
            r7 = r15[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0120 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0120 }
            r8 = 120(0x78, float:1.68E-43)
            byte r8 = r11[r8]     // Catch:{ all -> 0x0120 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x0120 }
            r11 = 229(0xe5, float:3.21E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x0120 }
            r14 = 778(0x30a, float:1.09E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r8, r11, r14, r15)     // Catch:{ all -> 0x0120 }
            r8 = r15[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0120 }
            java.lang.Class[] r11 = new java.lang.Class[r5]     // Catch:{ all -> 0x0120 }
            java.lang.Class r14 = java.lang.Character.TYPE     // Catch:{ all -> 0x0120 }
            r11[r1] = r14     // Catch:{ all -> 0x0120 }
            java.lang.reflect.Method r7 = r7.getMethod(r8, r11)     // Catch:{ all -> 0x0120 }
            java.lang.Object r6 = r7.invoke(r6, r12)     // Catch:{ all -> 0x0120 }
            r0.f10924i = r6
            r0.a(r13)
            goto L_0x013e
        L_0x02bd:
            r2 = 2
            r0.f10919d = r5
            r0.a(r12)
            r0.a(r11)
            java.lang.Object r7 = r0.f10922g
            byte[] r8 = f9471a     // Catch:{ all -> 0x0120 }
            r16 = 23
            byte r11 = r8[r16]     // Catch:{ all -> 0x0120 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0120 }
            short r6 = (short) r6     // Catch:{ all -> 0x0120 }
            short r12 = (short) r15     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r11, r6, r12, r15)     // Catch:{ all -> 0x0120 }
            r6 = r15[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0120 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0120 }
            byte r8 = r8[r14]     // Catch:{ all -> 0x0120 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x0120 }
            r11 = 222(0xde, float:3.11E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x0120 }
            r12 = 783(0x30f, float:1.097E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x0120 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0120 }
            f(r8, r11, r12, r14)     // Catch:{ all -> 0x0120 }
            r8 = r14[r1]     // Catch:{ all -> 0x0120 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0120 }
            r14 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r8, r14)     // Catch:{ all -> 0x0120 }
            java.lang.Object r6 = r6.invoke(r7, r14)     // Catch:{ all -> 0x0120 }
        L_0x02f9:
            r0.f10924i = r6
            r0.a(r13)
            goto L_0x0349
        L_0x02ff:
            r2 = 2
            r14 = 0
            r16 = 23
            r0.f10919d = r5
            r0.a(r12)
            r0.a(r11)
            java.lang.Object r6 = r0.f10922g
            java.lang.String r6 = r6.toString()
            goto L_0x02f9
        L_0x0312:
            r1 = 19
            r0.a(r1)
            java.lang.Object r0 = r0.f10922g
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L_0x031c:
            r2 = 1
            goto L_0x0124
        L_0x031f:
            r2 = 2
            r14 = 0
            r16 = 23
            r4 = 11
            r2 = 11
            goto L_0x0124
        L_0x0329:
            r2 = 2
            r14 = 0
            r16 = 23
            int r6 = f9474d
            r0.f10919d = r6
            r6 = 9
            r0.a(r6)
            goto L_0x0349
        L_0x0337:
            r2 = 2
            r14 = 0
            r16 = 23
            r0.f10919d = r5
            r0.a(r12)
            r6 = 13
            r0.a(r6)
            int r6 = r0.f10920e
            f9472b = r6
        L_0x0349:
            r2 = r4
            goto L_0x0124
        L_0x034c:
            r2 = 2
            r6 = 29
            r14 = 0
            r16 = 23
            r0.a(r6)
            int r6 = r0.f10920e
            if (r6 != 0) goto L_0x0349
            r4 = 53
            goto L_0x0349
        L_0x035c:
            r2 = 2
            r14 = 0
            r16 = 23
            r4 = 54
            r2 = 54
            goto L_0x0124
        L_0x0366:
            r2 = 2
            r14 = 0
            r16 = 23
            r4 = 37
            r2 = 37
            goto L_0x0124
        L_0x0370:
            r2 = 2
            r6 = 29
            r14 = 0
            r16 = 23
            r0.a(r6)
            int r6 = r0.f10920e
            if (r6 != 0) goto L_0x0349
            r4 = 64
            goto L_0x0349
        L_0x0380:
            r2 = 2
            r14 = 0
            r16 = 23
            r4 = 65
            r2 = 65
            goto L_0x0124
        L_0x038a:
            r2 = 2
            r14 = 0
            r16 = 23
            r4 = 15
            r2 = 15
            goto L_0x0124
        L_0x0394:
            r2 = 55
            r4 = 2
            r14 = 0
            r16 = 23
            r6 = 21
            r0.a(r6)
            int r6 = r0.f10920e
            r7 = 24
            if (r6 == 0) goto L_0x03a7
            if (r6 == r5) goto L_0x0124
        L_0x03a7:
            r2 = 24
            goto L_0x0124
        L_0x03ab:
            r4 = 2
            r14 = 0
            r16 = 23
            r2 = 66
            goto L_0x0124
        L_0x03b3:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x03ba
            throw r1
        L_0x03ba:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.JNI.c(java.lang.reflect.Method):java.lang.String");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01fd, code lost:
        r2.a(9);
     */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01c2 A[Catch:{ all -> 0x01af, all -> 0x01ac }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x01c3 A[Catch:{ all -> 0x01af, all -> 0x01ac }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x02ac  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x02b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(long r16, java.lang.reflect.Method r18) {
        /*
            r1 = 228(0xe4, float:3.2E-43)
            com.facetec.sdk.ds r2 = new com.facetec.sdk.ds
            r3 = r16
            r0 = r18
            r2.<init>((long) r3, (java.lang.Object) r0)
            r0 = 73
            byte r0 = (byte) r0
            r3 = r0 | 6
            short r3 = (short) r3
            r4 = 323(0x143, float:4.53E-43)
            short r4 = (short) r4
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            f(r0, r3, r4, r6)
            r3 = 0
            r0 = r6[r3]
            java.lang.String r0 = (java.lang.String) r0
            r4 = 74
            byte r4 = (byte) r4
            r6 = r4 | 160(0xa0, float:2.24E-43)
            short r6 = (short) r6
            int r7 = f9473c
            int r8 = r7 + -2
            short r8 = (short) r8
            java.lang.Object[] r9 = new java.lang.Object[r5]
            f(r4, r6, r8, r9)
            r4 = r9[r3]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            r6[r3] = r4     // Catch:{ all -> 0x0123 }
            byte[] r4 = f9471a     // Catch:{ all -> 0x0123 }
            r8 = 23
            byte r9 = r4[r8]     // Catch:{ all -> 0x0123 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x0123 }
            r10 = 219(0xdb, float:3.07E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x0123 }
            int r11 = r7 + -2
            short r11 = (short) r11     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            f(r9, r10, r11, r12)     // Catch:{ all -> 0x0123 }
            r9 = r12[r3]     // Catch:{ all -> 0x0123 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0123 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x0123 }
            r11 = 44
            byte r12 = r4[r11]     // Catch:{ all -> 0x0123 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0123 }
            r13 = 230(0xe6, float:3.22E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x0123 }
            r14 = 129(0x81, float:1.81E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            f(r12, r13, r14, r15)     // Catch:{ all -> 0x0123 }
            r12 = r15[r3]     // Catch:{ all -> 0x0123 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x0123 }
            byte r4 = r4[r8]     // Catch:{ all -> 0x0123 }
            byte r4 = (byte) r4     // Catch:{ all -> 0x0123 }
            int r7 = r7 + -2
            short r7 = (short) r7     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            f(r4, r10, r7, r13)     // Catch:{ all -> 0x0123 }
            r4 = r13[r3]     // Catch:{ all -> 0x0123 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0123 }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x0123 }
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x0123 }
            r7[r3] = r4     // Catch:{ all -> 0x0123 }
            java.lang.reflect.Method r4 = r9.getMethod(r12, r7)     // Catch:{ all -> 0x0123 }
            java.lang.Object r0 = r4.invoke(r0, r6)     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x0123 }
            int r4 = r0.length
            int[] r4 = new int[r4]
            r6 = 0
        L_0x008a:
            int r7 = r0.length
            if (r6 >= r7) goto L_0x0126
            r7 = r0[r6]
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            r12[r3] = r7     // Catch:{ all -> 0x0123 }
            byte[] r7 = f9471a     // Catch:{ all -> 0x0123 }
            byte r13 = r7[r8]     // Catch:{ all -> 0x0123 }
            byte r13 = (byte) r13     // Catch:{ all -> 0x0123 }
            r14 = 218(0xda, float:3.05E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x0123 }
            r15 = 133(0x85, float:1.86E-43)
            short r15 = (short) r15     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            f(r13, r14, r15, r11)     // Catch:{ all -> 0x0123 }
            r11 = r11[r3]     // Catch:{ all -> 0x0123 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0123 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0123 }
            r13 = 35
            byte r13 = r7[r13]     // Catch:{ all -> 0x0123 }
            byte r13 = (byte) r13     // Catch:{ all -> 0x0123 }
            r9 = r13 | 228(0xe4, float:3.2E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x0123 }
            r1 = 149(0x95, float:2.09E-43)
            short r1 = (short) r1     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            f(r13, r9, r1, r8)     // Catch:{ all -> 0x0123 }
            r1 = r8[r3]     // Catch:{ all -> 0x0123 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0123 }
            r8 = 23
            byte r9 = r7[r8]     // Catch:{ all -> 0x0123 }
            byte r8 = (byte) r9     // Catch:{ all -> 0x0123 }
            int r9 = f9473c     // Catch:{ all -> 0x0123 }
            int r9 = r9 + -2
            short r9 = (short) r9     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            f(r8, r10, r9, r13)     // Catch:{ all -> 0x0123 }
            r8 = r13[r3]     // Catch:{ all -> 0x0123 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0123 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0123 }
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch:{ all -> 0x0123 }
            r9[r3] = r8     // Catch:{ all -> 0x0123 }
            java.lang.reflect.Method r1 = r11.getMethod(r1, r9)     // Catch:{ all -> 0x0123 }
            r8 = 0
            java.lang.Object r1 = r1.invoke(r8, r12)     // Catch:{ all -> 0x0123 }
            r8 = 23
            byte r9 = r7[r8]     // Catch:{ all -> 0x0123 }
            byte r8 = (byte) r9     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            f(r8, r14, r15, r9)     // Catch:{ all -> 0x0123 }
            r8 = r9[r3]     // Catch:{ all -> 0x0123 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0123 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0123 }
            r9 = 125(0x7d, float:1.75E-43)
            byte r7 = r7[r9]     // Catch:{ all -> 0x0123 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0123 }
            r9 = 227(0xe3, float:3.18E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x0123 }
            r11 = 155(0x9b, float:2.17E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x0123 }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x0123 }
            f(r7, r9, r11, r12)     // Catch:{ all -> 0x0123 }
            r7 = r12[r3]     // Catch:{ all -> 0x0123 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0123 }
            r9 = 0
            java.lang.reflect.Method r7 = r8.getMethod(r7, r9)     // Catch:{ all -> 0x0123 }
            java.lang.Object r1 = r7.invoke(r1, r9)     // Catch:{ all -> 0x0123 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0123 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0123 }
            r4[r6] = r1
            int r6 = r6 + r5
            r1 = 228(0xe4, float:3.2E-43)
            r8 = 23
            r11 = 44
            goto L_0x008a
        L_0x0123:
            r0 = move-exception
            goto L_0x02b6
        L_0x0126:
            r8 = 0
        L_0x0127:
            int r1 = r8 + 1
            r6 = 24
            r0 = r4[r8]     // Catch:{ all -> 0x015c }
            int r0 = r2.a(r0)     // Catch:{ all -> 0x015c }
            r7 = 13
            r8 = 40
            r9 = 9
            r10 = 5
            r11 = 3
            switch(r0) {
                case -20: goto L_0x02a0;
                case -19: goto L_0x0289;
                case -18: goto L_0x027a;
                case -17: goto L_0x0271;
                case -16: goto L_0x0268;
                case -15: goto L_0x0254;
                case -14: goto L_0x0240;
                case -13: goto L_0x0236;
                case -12: goto L_0x022d;
                case -11: goto L_0x0227;
                case -10: goto L_0x0213;
                case -9: goto L_0x0201;
                case -8: goto L_0x01f4;
                case -7: goto L_0x01f3;
                case -6: goto L_0x01ef;
                case -5: goto L_0x01e6;
                case -4: goto L_0x01c4;
                case -3: goto L_0x0164;
                case -2: goto L_0x0146;
                case -1: goto L_0x0143;
                default: goto L_0x013c;
            }     // Catch:{ all -> 0x015c }
        L_0x013c:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            goto L_0x0251
        L_0x0143:
            r8 = 9
            goto L_0x0127
        L_0x0146:
            r2.f10919d = r5     // Catch:{ all -> 0x015c }
            r2.a(r11)     // Catch:{ all -> 0x015c }
            r2.a(r10)     // Catch:{ all -> 0x015c }
            java.lang.Object r0 = r2.f10922g     // Catch:{ all -> 0x015c }
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x015c }
            java.lang.String r0 = c(r0)     // Catch:{ all -> 0x015c }
            r2.f10924i = r0     // Catch:{ all -> 0x015c }
            r2.a(r8)     // Catch:{ all -> 0x015c }
            goto L_0x013c
        L_0x015c:
            r0 = move-exception
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            goto L_0x02a4
        L_0x0164:
            r2.f10919d = r5     // Catch:{ all -> 0x015c }
            r2.a(r11)     // Catch:{ all -> 0x015c }
            r2.a(r10)     // Catch:{ all -> 0x015c }
            java.lang.Object r0 = r2.f10922g     // Catch:{ all -> 0x015c }
            byte[] r7 = f9471a     // Catch:{ all -> 0x01b8 }
            r12 = 23
            byte r9 = r7[r12]     // Catch:{ all -> 0x01b4 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x01b4 }
            r10 = 211(0xd3, float:2.96E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x01b4 }
            r11 = 478(0x1de, float:6.7E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x01b4 }
            java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x01b4 }
            f(r9, r10, r11, r13)     // Catch:{ all -> 0x01b4 }
            r9 = r13[r3]     // Catch:{ all -> 0x01b4 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x01b4 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x01b4 }
            r10 = 502(0x1f6, float:7.03E-43)
            byte r7 = r7[r10]     // Catch:{ all -> 0x01b4 }
            byte r7 = (byte) r7
            r13 = 228(0xe4, float:3.2E-43)
            short r10 = (short) r13
            r11 = r10 | 273(0x111, float:3.83E-43)
            short r11 = (short) r11
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x01b1 }
            f(r7, r10, r11, r14)     // Catch:{ all -> 0x01b1 }
            r7 = r14[r3]     // Catch:{ all -> 0x01b1 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x01b1 }
            r14 = 0
            java.lang.reflect.Method r7 = r9.getMethod(r7, r14)     // Catch:{ all -> 0x01af }
            java.lang.Object r0 = r7.invoke(r0, r14)     // Catch:{ all -> 0x01af }
            r2.f10924i = r0     // Catch:{ all -> 0x01ac }
            r2.a(r8)     // Catch:{ all -> 0x01ac }
            goto L_0x0251
        L_0x01ac:
            r0 = move-exception
            goto L_0x02a4
        L_0x01af:
            r0 = move-exception
            goto L_0x01bc
        L_0x01b1:
            r0 = move-exception
        L_0x01b2:
            r14 = 0
            goto L_0x01bc
        L_0x01b4:
            r0 = move-exception
        L_0x01b5:
            r13 = 228(0xe4, float:3.2E-43)
            goto L_0x01b2
        L_0x01b8:
            r0 = move-exception
            r12 = 23
            goto L_0x01b5
        L_0x01bc:
            java.lang.Throwable r7 = r0.getCause()     // Catch:{ all -> 0x01ac }
            if (r7 == 0) goto L_0x01c3
            throw r7     // Catch:{ all -> 0x01ac }
        L_0x01c3:
            throw r0     // Catch:{ all -> 0x01ac }
        L_0x01c4:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r2.f10919d = r11     // Catch:{ all -> 0x01ac }
            r2.a(r11)     // Catch:{ all -> 0x01ac }
            r0 = 4
            r2.a(r0)     // Catch:{ all -> 0x01ac }
            long r7 = r2.f10917b     // Catch:{ all -> 0x01ac }
            r2.a(r10)     // Catch:{ all -> 0x01ac }
            java.lang.Object r0 = r2.f10922g     // Catch:{ all -> 0x01ac }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x01ac }
            r2.a(r10)     // Catch:{ all -> 0x01ac }
            java.lang.Object r9 = r2.f10922g     // Catch:{ all -> 0x01ac }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x01ac }
            a(r7, r0, r9)     // Catch:{ all -> 0x01ac }
            goto L_0x0251
        L_0x01e6:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r8 = 14
            goto L_0x0127
        L_0x01ef:
            r8 = 24
            goto L_0x0127
        L_0x01f3:
            return
        L_0x01f4:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            int r0 = f9472b     // Catch:{ all -> 0x01ac }
            r2.f10919d = r0     // Catch:{ all -> 0x01ac }
        L_0x01fd:
            r2.a(r9)     // Catch:{ all -> 0x01ac }
            goto L_0x0251
        L_0x0201:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r2.f10919d = r5     // Catch:{ all -> 0x01ac }
            r2.a(r11)     // Catch:{ all -> 0x01ac }
            r2.a(r7)     // Catch:{ all -> 0x01ac }
            int r0 = r2.f10920e     // Catch:{ all -> 0x01ac }
            f9474d = r0     // Catch:{ all -> 0x01ac }
            goto L_0x0251
        L_0x0213:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r0 = 16
            r2.a(r0)     // Catch:{ all -> 0x01ac }
            int r0 = r2.f10920e     // Catch:{ all -> 0x01ac }
            if (r0 != 0) goto L_0x0251
            r0 = 22
            r8 = 22
            goto L_0x0127
        L_0x0227:
            r12 = 23
            r8 = 23
            goto L_0x0127
        L_0x022d:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r8 = 12
            goto L_0x0127
        L_0x0236:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            int r0 = f9474d     // Catch:{ all -> 0x01ac }
            r2.f10919d = r0     // Catch:{ all -> 0x01ac }
            goto L_0x01fd
        L_0x0240:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r2.f10919d = r5     // Catch:{ all -> 0x01ac }
            r2.a(r11)     // Catch:{ all -> 0x01ac }
            r2.a(r7)     // Catch:{ all -> 0x01ac }
            int r0 = r2.f10920e     // Catch:{ all -> 0x01ac }
            f9472b = r0     // Catch:{ all -> 0x01ac }
        L_0x0251:
            r8 = r1
            goto L_0x0127
        L_0x0254:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r0 = 29
            r2.a(r0)     // Catch:{ all -> 0x01ac }
            int r0 = r2.f10920e     // Catch:{ all -> 0x01ac }
            if (r0 != 0) goto L_0x0251
            r0 = 32
            r8 = 32
            goto L_0x0127
        L_0x0268:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r8 = 47
            goto L_0x0127
        L_0x0271:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r8 = 45
            goto L_0x0127
        L_0x027a:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r0 = 19
            r2.a(r0)     // Catch:{ all -> 0x01ac }
            java.lang.Object r0 = r2.f10922g     // Catch:{ all -> 0x01ac }
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x01ac }
            throw r0     // Catch:{ all -> 0x01ac }
        L_0x0289:
            r12 = 23
            r13 = 228(0xe4, float:3.2E-43)
            r14 = 0
            r0 = 21
            r2.a(r0)     // Catch:{ all -> 0x01ac }
            int r0 = r2.f10920e     // Catch:{ all -> 0x01ac }
            if (r0 == 0) goto L_0x029a
            r8 = 1
            goto L_0x0127
        L_0x029a:
            r0 = 34
            r8 = 34
            goto L_0x0127
        L_0x02a0:
            r8 = 44
            goto L_0x0127
        L_0x02a4:
            r7 = 41
            if (r1 < r7) goto L_0x02b5
            r7 = 44
            if (r1 > r7) goto L_0x02b5
            r2.f10924i = r0
            r2.a(r6)
            r8 = 33
            goto L_0x0127
        L_0x02b5:
            throw r0
        L_0x02b6:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x02bd
            throw r1
        L_0x02bd:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.JNI.d(long, java.lang.reflect.Method):void");
    }
}
