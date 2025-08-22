package com.facetec.sdk;

import java.util.HashMap;

final class av {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static char[] f9867a;

    /* renamed from: e  reason: collision with root package name */
    private static HashMap<String, Long> f9868e = new HashMap<>();

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r5, short r6, short r7) {
        /*
            byte[] r0 = $$a
            int r6 = r6 * 5
            int r6 = r6 + 114
            int r5 = r5 * 3
            int r5 = 3 - r5
            int r7 = r7 * 3
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            r3 = -1
            if (r0 != 0) goto L_0x0018
            r4 = r7
            goto L_0x0029
        L_0x0018:
            int r3 = r3 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r5 = r5 + 1
            if (r3 != r7) goto L_0x0027
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L_0x0027:
            byte r4 = r0[r5]
        L_0x0029:
            int r6 = r6 + r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.av.$$c(short, short, short):java.lang.String");
    }

    static {
        init$0();
        c();
    }

    private static String a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("__S");
        return sb.toString();
    }

    public static void b(String str) {
        if (f9868e.containsKey(a(str)) && !f9868e.containsKey(d(str))) {
            HashMap<String, Long> hashMap = f9868e;
            String d9 = d(str);
            try {
                Object[] objArr = new Object[1];
                f(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 16, 0, 0}, objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                f(false, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{16, 8, 30, 0}, objArr2);
                Long l5 = (Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null);
                l5.longValue();
                hashMap.put(d9, l5);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
    }

    public static void c(String str) {
        f9868e.remove(a(str));
        f9868e.remove(d(str));
        HashMap<String, Long> hashMap = f9868e;
        String a3 = a(str);
        try {
            Object[] objArr = new Object[1];
            f(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 16, 0, 0}, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            f(false, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{16, 8, 30, 0}, objArr2);
            Long l5 = (Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null);
            l5.longValue();
            hashMap.put(a3, l5);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static String d(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("__E");
        return sb.toString();
    }

    public static long e(String str) {
        long j;
        long j5;
        if (f9868e.containsKey(a(str))) {
            j = f9868e.get(a(str)).longValue();
        } else {
            j = -1;
        }
        if (f9868e.containsKey(d(str))) {
            j5 = f9868e.get(d(str)).longValue();
        } else {
            j5 = -1;
        }
        if (j == -1) {
            return 0;
        }
        if (j5 != -1) {
            return j5 - j;
        }
        try {
            Object[] objArr = new Object[1];
            f(false, "\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000", new int[]{0, 16, 0, 0}, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            f(false, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{16, 8, 30, 0}, objArr2);
            return ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() - j;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(boolean r24, java.lang.String r25, int[] r26, java.lang.Object[] r27) {
        /*
            r0 = r25
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x000d
            java.lang.String r4 = "ISO-8859-1"
            byte[] r0 = r0.getBytes(r4)
        L_0x000d:
            byte[] r0 = (byte[]) r0
            com.facetec.sdk.hd r4 = new com.facetec.sdk.hd
            r4.<init>()
            r5 = r26[r2]
            r6 = r26[r3]
            r7 = r26[r1]
            r8 = 3
            r8 = r26[r8]
            char[] r9 = f9867a
            r10 = 0
            if (r9 == 0) goto L_0x008d
            int r13 = r9.length
            char[] r14 = new char[r13]
            r15 = 0
        L_0x0027:
            if (r15 >= r13) goto L_0x008c
            char r16 = r9[r15]
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)     // Catch:{ all -> 0x0070 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ all -> 0x0070 }
            r1[r2] = r16     // Catch:{ all -> 0x0070 }
            r16 = 127723732(0x79ce8d4, float:2.3609115E-34)
            java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x0070 }
            if (r16 != 0) goto L_0x0073
            int r16 = android.graphics.Color.red(r2)     // Catch:{ all -> 0x0070 }
            int r17 = r16 + 31
            long r18 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0070 }
            int r12 = (r18 > r10 ? 1 : (r18 == r10 ? 0 : -1))
            int r12 = r12 + 16303
            char r12 = (char) r12     // Catch:{ all -> 0x0070 }
            int r10 = android.view.View.resolveSizeAndState(r2, r2, r2)     // Catch:{ all -> 0x0070 }
            int r10 = 1100 - r10
            byte r11 = (byte) r2     // Catch:{ all -> 0x0070 }
            byte r2 = (byte) r11     // Catch:{ all -> 0x0070 }
            byte r3 = (byte) r2     // Catch:{ all -> 0x0070 }
            java.lang.String r22 = $$c(r11, r2, r3)     // Catch:{ all -> 0x0070 }
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x0070 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0070 }
            r11 = 0
            r3[r11] = r2     // Catch:{ all -> 0x0070 }
            r20 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
            r21 = 0
            r18 = r12
            r19 = r10
            r23 = r3
            java.lang.Object r16 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0070 }
            goto L_0x0073
        L_0x0070:
            r0 = move-exception
            goto L_0x01b2
        L_0x0073:
            r2 = r16
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0070 }
            r3 = 0
            java.lang.Object r1 = r2.invoke(r3, r1)     // Catch:{ all -> 0x0070 }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x0070 }
            char r1 = r1.charValue()     // Catch:{ all -> 0x0070 }
            r14[r15] = r1
            r1 = 1
            int r15 = r15 + r1
            r1 = 2
            r2 = 0
            r3 = 1
            r10 = 0
            goto L_0x0027
        L_0x008c:
            r9 = r14
        L_0x008d:
            char[] r1 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r9, r5, r1, r2, r6)
            if (r0 == 0) goto L_0x01bb
            char[] r3 = new char[r6]
            r4.f11799a = r2
            r2 = 0
        L_0x009a:
            int r5 = r4.f11799a
            if (r5 >= r6) goto L_0x01ba
            byte r9 = r0[r5]
            r10 = 48
            java.lang.String r11 = ""
            r12 = 1
            if (r9 != r12) goto L_0x0101
            char r9 = r1[r5]
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0070 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0070 }
            r14[r12] = r2     // Catch:{ all -> 0x0070 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0070 }
            r9 = 0
            r14[r9] = r2     // Catch:{ all -> 0x0070 }
            r2 = 1156791717(0x44f33da5, float:1945.9264)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0070 }
            if (r2 != 0) goto L_0x00f1
            int r2 = android.text.TextUtils.indexOf(r11, r11)     // Catch:{ all -> 0x0070 }
            int r17 = r2 + 24
            r12 = 0
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r12)     // Catch:{ all -> 0x0070 }
            int r2 = -1 - r2
            char r2 = (char) r2     // Catch:{ all -> 0x0070 }
            r9 = 0
            int r10 = android.text.TextUtils.lastIndexOf(r11, r10, r9)     // Catch:{ all -> 0x0070 }
            int r19 = r10 + 49
            java.lang.String r22 = "s"
            r10 = 2
            java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x0070 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0070 }
            r12[r9] = r10     // Catch:{ all -> 0x0070 }
            r9 = 1
            r12[r9] = r10     // Catch:{ all -> 0x0070 }
            r20 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
            r21 = 0
            r18 = r2
            r23 = r12
            java.lang.Object r2 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0070 }
        L_0x00f1:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0070 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r14)     // Catch:{ all -> 0x0070 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0070 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0070 }
            r3[r5] = r2
            goto L_0x015d
        L_0x0101:
            char r9 = r1[r5]
            r12 = 2
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0070 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0070 }
            r12 = 1
            r13[r12] = r2     // Catch:{ all -> 0x0070 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0070 }
            r9 = 0
            r13[r9] = r2     // Catch:{ all -> 0x0070 }
            r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0070 }
            if (r2 != 0) goto L_0x014e
            float r2 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0070 }
            r9 = 0
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            int r17 = 24 - r2
            r2 = 0
            int r9 = android.text.TextUtils.getCapsMode(r11, r2, r2)     // Catch:{ all -> 0x0070 }
            char r2 = (char) r9     // Catch:{ all -> 0x0070 }
            int r9 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0070 }
            int r9 = r9 >> 16
            int r19 = r9 + 48
            java.lang.String r22 = "q"
            r9 = 2
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0070 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0070 }
            r12 = 0
            r10[r12] = r9     // Catch:{ all -> 0x0070 }
            r12 = 1
            r10[r12] = r9     // Catch:{ all -> 0x0070 }
            r20 = 196969229(0xbbd830d, float:7.2997335E-32)
            r21 = 0
            r18 = r2
            r23 = r10
            java.lang.Object r2 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0070 }
        L_0x014e:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0070 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r13)     // Catch:{ all -> 0x0070 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0070 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0070 }
            r3[r5] = r2
        L_0x015d:
            int r2 = r4.f11799a
            char r2 = r3[r2]
            r5 = 2
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0070 }
            r5 = 1
            r9[r5] = r4     // Catch:{ all -> 0x0070 }
            r5 = 0
            r9[r5] = r4     // Catch:{ all -> 0x0070 }
            r10 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0070 }
            if (r10 != 0) goto L_0x01aa
            r12 = 0
            int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r12)     // Catch:{ all -> 0x0070 }
            int r17 = 24 - r10
            int r10 = android.text.TextUtils.getOffsetBefore(r11, r5)     // Catch:{ all -> 0x0070 }
            char r10 = (char) r10     // Catch:{ all -> 0x0070 }
            int r11 = android.view.KeyEvent.normalizeMetaState(r5)     // Catch:{ all -> 0x0070 }
            int r11 = r11 + 617
            byte r14 = (byte) r5     // Catch:{ all -> 0x0070 }
            r15 = 1
            int r12 = r14 + 1
            byte r12 = (byte) r12     // Catch:{ all -> 0x0070 }
            int r13 = r12 + -1
            byte r13 = (byte) r13     // Catch:{ all -> 0x0070 }
            java.lang.String r22 = $$c(r14, r12, r13)     // Catch:{ all -> 0x0070 }
            r12 = 2
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0070 }
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            r13[r5] = r12     // Catch:{ all -> 0x0070 }
            r13[r15] = r12     // Catch:{ all -> 0x0070 }
            r20 = 1187926963(0x46ce53b3, float:26409.85)
            r21 = 0
            r18 = r10
            r19 = r11
            r23 = r13
            java.lang.Object r10 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0070 }
        L_0x01aa:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0070 }
            r5 = 0
            r10.invoke(r5, r9)     // Catch:{ all -> 0x0070 }
            goto L_0x009a
        L_0x01b2:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01b9
            throw r1
        L_0x01b9:
            throw r0
        L_0x01ba:
            r1 = r3
        L_0x01bb:
            if (r8 <= 0) goto L_0x01cc
            char[] r0 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            int r3 = r6 - r8
            java.lang.System.arraycopy(r0, r2, r1, r3, r8)
            java.lang.System.arraycopy(r0, r8, r1, r2, r3)
            goto L_0x01cd
        L_0x01cc:
            r2 = 0
        L_0x01cd:
            if (r24 == 0) goto L_0x01e2
            char[] r0 = new char[r6]
        L_0x01d1:
            r4.f11799a = r2
            int r2 = r4.f11799a
            if (r2 >= r6) goto L_0x01e1
            int r3 = r6 - r2
            r5 = 1
            int r3 = r3 - r5
            char r3 = r1[r3]
            r0[r2] = r3
            int r2 = r2 + r5
            goto L_0x01d1
        L_0x01e1:
            r1 = r0
        L_0x01e2:
            if (r7 <= 0) goto L_0x01f7
            r0 = 0
        L_0x01e5:
            r4.f11799a = r0
            int r0 = r4.f11799a
            if (r0 >= r6) goto L_0x01f7
            char r2 = r1[r0]
            r3 = 2
            r5 = r26[r3]
            int r2 = r2 - r5
            char r2 = (char) r2
            r1[r0] = r2
            r2 = 1
            int r0 = r0 + r2
            goto L_0x01e5
        L_0x01f7:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r27[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.av.f(boolean, java.lang.String, int[], java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{6, Framer.STDIN_FRAME_PREFIX, 105, -37};
        $$b = 190;
    }

    public static void c() {
        f9867a = new char[]{25559, 25479, 25481, 25481, 25509, 25519, 25476, 25477, 25480, 25512, 25506, 25476, 25492, 25489, 25486, 25483, 25508, 25447, 25447, 25454, 25501, 25502, 25451, 25445};
    }
}
