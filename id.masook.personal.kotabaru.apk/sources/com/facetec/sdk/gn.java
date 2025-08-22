package com.facetec.sdk;

import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;

public final class gn implements go {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f11733c;

    /* renamed from: d  reason: collision with root package name */
    private static long f11734d;

    /* renamed from: e  reason: collision with root package name */
    private static char[] f11735e;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r6, short r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r8 = r8 + 4
            byte[] r0 = $$a
            int r6 = r6 * 3
            int r1 = 1 - r6
            int r7 = 119 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            r3 = 0
            if (r0 != 0) goto L_0x0017
            r4 = r6
            r7 = r8
            goto L_0x0029
        L_0x0017:
            r5 = r8
            r8 = r7
            r7 = r5
        L_0x001a:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L_0x0025
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0025:
            byte r4 = r0[r7]
            int r3 = r3 + 1
        L_0x0029:
            int r4 = -r4
            int r8 = r8 + r4
            int r7 = r7 + 1
            goto L_0x001a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gn.$$c(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        c();
        String[] strArr = new String[13];
        Object[] objArr = new Object[1];
        f(new int[]{0, 3, 0, 0}, true, "\u0001\u0000\u0000", objArr);
        strArr[9] = (String) objArr[0];
        Object[] objArr2 = new Object[1];
        f(new int[]{3, 3, 0, 2}, false, "\u0001\u0000\u0000", objArr2);
        strArr[0] = (String) objArr2[0];
        Object[] objArr3 = new Object[1];
        g("浪累ব攂㦂ⷧ駠霛ꣳ蓖㠩㙏젩⑸", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr3);
        strArr[4] = (String) objArr3[0];
        Object[] objArr4 = new Object[1];
        g("㔯㕊뻄吐Ꚅ䭮搾΋嗻?ꪬ置閡ਔ᝴鲡㛓楖랡㷃흦", ViewConfiguration.getEdgeSlop() >> 16, objArr4);
        strArr[8] = (String) objArr4[0];
        Object[] objArr5 = new Object[1];
        f(new int[]{6, 21, 178, 12}, false, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001", objArr5);
        strArr[12] = (String) objArr5[0];
        Object[] objArr6 = new Object[1];
        g("萦葀▵㷨륙ꗳ", AndroidCharacter.getMirror('0') - '0', objArr6);
        strArr[3] = (String) objArr6[0];
        Object[] objArr7 = new Object[1];
        g("紎絺⒙彇㳖鷧潼픞", ViewConfiguration.getPressedStateDuration() >> 16, objArr7);
        strArr[7] = (String) objArr7[0];
        Object[] objArr8 = new Object[1];
        f(new int[]{27, 14, 0, 1}, true, "\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000", objArr8);
        strArr[1] = (String) objArr8[0];
        Object[] objArr9 = new Object[1];
        g("تك췣ꎛ햩鎔뢆曳괡˄ᆭ윻౐戶넓⑱셹퉗蒃仃", View.resolveSizeAndState(0, 0, 0), objArr9);
        strArr[6] = (String) objArr9[0];
        Object[] objArr10 = new Object[1];
        g("垉埭喖捸䷑稇卅㋪㝟㕘숢鯜隐鐬ꋜ㭠痍矨Ơ堼픻횺鱗둨뙔䃞ẽᎷᇛ", ViewConfiguration.getLongPressTimeout() >> 16, objArr10);
        strArr[11] = (String) objArr10[0];
        Object[] objArr11 = new Object[1];
        g("뇻놟ທᛐ꽪퇠턭湙䂇亱烢켭ⁿ鎠⳵茍赚㍵趗抸", -1 - MotionEvent.axisFromString(""), objArr11);
        strArr[10] = (String) objArr11[0];
        Object[] objArr12 = new Object[1];
        f(new int[]{41, 12, 94, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001", objArr12);
        strArr[5] = (String) objArr12[0];
        Object[] objArr13 = new Object[1];
        g("졈젢䋉턍媔喃ᵧ", View.MeasureSpec.getMode(0), objArr13);
        strArr[2] = (String) objArr13[0];
        f11733c = strArr;
    }

    public static void c() {
        f11735e = new char[]{25556, 25490, 25484, 25563, 25491, 25486, 25503, 25370, 25375, 25327, 25334, 25339, 25329, 25334, 25282, 25341, 25336, 25334, 25338, 25282, 25330, 25327, 25343, 25282, 25282, 25333, 25338, 25552, 25478, 25480, 25494, 25476, 25529, 25476, 25484, 25489, 25491, 25484, 25480, 25478, 25479, 25475, 25382, 25377, 25376, 25386, 25390, 25389, 25395, 25390, 25382, 25430, 25430};
        f11734d = -6537083052096103311L;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f(int[] r24, boolean r25, java.lang.String r26, java.lang.Object[] r27) {
        /*
            r0 = r26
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
            r5 = r24[r2]
            r6 = r24[r3]
            r7 = r24[r1]
            r8 = 3
            r8 = r24[r8]
            char[] r9 = f11735e
            java.lang.String r11 = ""
            if (r9 == 0) goto L_0x0096
            int r12 = r9.length
            char[] r13 = new char[r12]
            r14 = 0
        L_0x0027:
            if (r14 >= r12) goto L_0x0094
            char r15 = r9[r14]
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ all -> 0x0078 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ all -> 0x0078 }
            r1[r2] = r15     // Catch:{ all -> 0x0078 }
            r15 = 127723732(0x79ce8d4, float:2.3609115E-34)
            java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x0078 }
            if (r15 != 0) goto L_0x007b
            int r15 = android.text.TextUtils.getTrimmedLength(r11)     // Catch:{ all -> 0x0078 }
            int r16 = r15 + 31
            int r15 = android.text.TextUtils.getTrimmedLength(r11)     // Catch:{ all -> 0x0078 }
            int r15 = 16304 - r15
            char r15 = (char) r15     // Catch:{ all -> 0x0078 }
            long r17 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)     // Catch:{ all -> 0x0078 }
            r19 = 0
            int r10 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            int r10 = 1100 - r10
            byte r3 = (byte) r2     // Catch:{ all -> 0x0078 }
            int r2 = r3 + 5
            byte r2 = (byte) r2     // Catch:{ all -> 0x0078 }
            r23 = r9
            int r9 = r2 + -5
            byte r9 = (byte) r9     // Catch:{ all -> 0x0078 }
            java.lang.String r21 = $$c(r3, r2, r9)     // Catch:{ all -> 0x0078 }
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x0078 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0078 }
            r9 = 0
            r3[r9] = r2     // Catch:{ all -> 0x0078 }
            r19 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
            r20 = 0
            r17 = r15
            r18 = r10
            r22 = r3
            java.lang.Object r15 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0078 }
            goto L_0x007d
        L_0x0078:
            r0 = move-exception
            goto L_0x01b8
        L_0x007b:
            r23 = r9
        L_0x007d:
            java.lang.reflect.Method r15 = (java.lang.reflect.Method) r15     // Catch:{ all -> 0x0078 }
            r2 = 0
            java.lang.Object r1 = r15.invoke(r2, r1)     // Catch:{ all -> 0x0078 }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x0078 }
            char r1 = r1.charValue()     // Catch:{ all -> 0x0078 }
            r13[r14] = r1
            r1 = 1
            int r14 = r14 + r1
            r9 = r23
            r1 = 2
            r2 = 0
            r3 = 1
            goto L_0x0027
        L_0x0094:
            r9 = r13
            goto L_0x0098
        L_0x0096:
            r23 = r9
        L_0x0098:
            char[] r1 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r9, r5, r1, r2, r6)
            if (r0 == 0) goto L_0x01c1
            char[] r3 = new char[r6]
            r4.f11799a = r2
            r2 = 0
        L_0x00a5:
            int r5 = r4.f11799a
            if (r5 >= r6) goto L_0x01c0
            byte r9 = r0[r5]
            r10 = 48
            r12 = 1
            if (r9 != r12) goto L_0x0105
            char r9 = r1[r5]
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0078 }
            r14[r12] = r2     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0078 }
            r9 = 0
            r14[r9] = r2     // Catch:{ all -> 0x0078 }
            r2 = 1156791717(0x44f33da5, float:1945.9264)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0078 }
            if (r2 != 0) goto L_0x00f5
            int r2 = android.view.View.MeasureSpec.getMode(r9)     // Catch:{ all -> 0x0078 }
            int r16 = 24 - r2
            int r2 = android.text.TextUtils.indexOf(r11, r11, r9)     // Catch:{ all -> 0x0078 }
            char r2 = (char) r2     // Catch:{ all -> 0x0078 }
            int r10 = android.text.TextUtils.lastIndexOf(r11, r10, r9)     // Catch:{ all -> 0x0078 }
            int r18 = r10 + 49
            java.lang.String r21 = "s"
            r10 = 2
            java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x0078 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0078 }
            r12[r9] = r10     // Catch:{ all -> 0x0078 }
            r9 = 1
            r12[r9] = r10     // Catch:{ all -> 0x0078 }
            r19 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
            r20 = 0
            r17 = r2
            r22 = r12
            java.lang.Object r2 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0078 }
        L_0x00f5:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0078 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r14)     // Catch:{ all -> 0x0078 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0078 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0078 }
            r3[r5] = r2
            goto L_0x0164
        L_0x0105:
            char r9 = r1[r5]
            r12 = 2
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0078 }
            r12 = 1
            r13[r12] = r2     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0078 }
            r9 = 0
            r13[r9] = r2     // Catch:{ all -> 0x0078 }
            r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0078 }
            if (r2 != 0) goto L_0x0155
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0078 }
            r16 = -1
            int r2 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r16 = 25 - r2
            r2 = 0
            int r9 = android.graphics.ImageFormat.getBitsPerPixel(r2)     // Catch:{ all -> 0x0078 }
            int r2 = -1 - r9
            char r2 = (char) r2     // Catch:{ all -> 0x0078 }
            int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0078 }
            int r9 = r9 >> 16
            int r18 = 48 - r9
            java.lang.String r21 = "q"
            r9 = 2
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0078 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0078 }
            r12 = 0
            r10[r12] = r9     // Catch:{ all -> 0x0078 }
            r12 = 1
            r10[r12] = r9     // Catch:{ all -> 0x0078 }
            r19 = 196969229(0xbbd830d, float:7.2997335E-32)
            r20 = 0
            r17 = r2
            r22 = r10
            java.lang.Object r2 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0078 }
        L_0x0155:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0078 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r13)     // Catch:{ all -> 0x0078 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0078 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0078 }
            r3[r5] = r2
        L_0x0164:
            int r2 = r4.f11799a
            char r2 = r3[r2]
            r5 = 2
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0078 }
            r5 = 1
            r9[r5] = r4     // Catch:{ all -> 0x0078 }
            r5 = 0
            r9[r5] = r4     // Catch:{ all -> 0x0078 }
            r10 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0078 }
            if (r10 != 0) goto L_0x01b0
            int r10 = android.text.TextUtils.indexOf(r11, r11, r5)     // Catch:{ all -> 0x0078 }
            int r16 = 24 - r10
            int r5 = android.view.MotionEvent.axisFromString(r11)     // Catch:{ all -> 0x0078 }
            int r5 = -1 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x0078 }
            int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0078 }
            int r10 = r10 >> 16
            int r10 = 617 - r10
            r12 = 0
            byte r13 = (byte) r12     // Catch:{ all -> 0x0078 }
            byte r14 = (byte) r13     // Catch:{ all -> 0x0078 }
            byte r15 = (byte) r14     // Catch:{ all -> 0x0078 }
            java.lang.String r21 = $$c(r13, r14, r15)     // Catch:{ all -> 0x0078 }
            r13 = 2
            java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x0078 }
            java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
            r14[r12] = r13     // Catch:{ all -> 0x0078 }
            r12 = 1
            r14[r12] = r13     // Catch:{ all -> 0x0078 }
            r19 = 1187926963(0x46ce53b3, float:26409.85)
            r20 = 0
            r17 = r5
            r18 = r10
            r22 = r14
            java.lang.Object r10 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0078 }
        L_0x01b0:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0078 }
            r5 = 0
            r10.invoke(r5, r9)     // Catch:{ all -> 0x0078 }
            goto L_0x00a5
        L_0x01b8:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01bf
            throw r1
        L_0x01bf:
            throw r0
        L_0x01c0:
            r1 = r3
        L_0x01c1:
            if (r8 <= 0) goto L_0x01d2
            char[] r0 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            int r3 = r6 - r8
            java.lang.System.arraycopy(r0, r2, r1, r3, r8)
            java.lang.System.arraycopy(r0, r8, r1, r2, r3)
            goto L_0x01d3
        L_0x01d2:
            r2 = 0
        L_0x01d3:
            if (r25 == 0) goto L_0x01e8
            char[] r0 = new char[r6]
        L_0x01d7:
            r4.f11799a = r2
            int r2 = r4.f11799a
            if (r2 >= r6) goto L_0x01e7
            int r3 = r6 - r2
            r5 = 1
            int r3 = r3 - r5
            char r3 = r1[r3]
            r0[r2] = r3
            int r2 = r2 + r5
            goto L_0x01d7
        L_0x01e7:
            r1 = r0
        L_0x01e8:
            if (r7 <= 0) goto L_0x01fd
            r0 = 0
        L_0x01eb:
            r4.f11799a = r0
            int r0 = r4.f11799a
            if (r0 >= r6) goto L_0x01fd
            char r2 = r1[r0]
            r3 = 2
            r5 = r24[r3]
            int r2 = r2 - r5
            char r2 = (char) r2
            r1[r0] = r2
            r2 = 1
            int r0 = r0 + r2
            goto L_0x01eb
        L_0x01fd:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r27[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gn.f(int[], boolean, java.lang.String, java.lang.Object[]):void");
    }

    private static void g(String str, int i6, Object[] objArr) {
        Object obj;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        hg hgVar = new hg();
        char[] b9 = hg.b(f11734d ^ -2999983094288759713L, (char[]) obj, i6);
        hgVar.f11805e = 4;
        while (true) {
            int i9 = hgVar.f11805e;
            if (i9 < b9.length) {
                int i10 = i9 - 4;
                hgVar.f11804d = i10;
                long j = (long) (b9[i9] ^ b9[i9 % 4]);
                long j5 = (long) i10;
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = Long.valueOf(f11734d);
                    objArr2[1] = Long.valueOf(j5);
                    objArr2[0] = Long.valueOf(j);
                    Object c9 = jf.c(-797244403);
                    if (c9 == null) {
                        int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 24;
                        char resolveSize = (char) View.resolveSize(0, 0);
                        int trimmedLength = TextUtils.getTrimmedLength("") + 364;
                        byte b10 = (byte) 0;
                        byte b11 = (byte) (b10 + 1);
                        String $$c = $$c(b10, b11, (byte) (b11 - 1));
                        Class cls = Long.TYPE;
                        c9 = jf.c(pressedStateDuration, resolveSize, trimmedLength, 14696483, false, $$c, new Class[]{cls, cls, cls});
                    }
                    b9[i9] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = hgVar;
                    objArr3[0] = hgVar;
                    Object c10 = jf.c(789480839);
                    if (c10 == null) {
                        Class<Object> cls2 = Object.class;
                        c10 = jf.c(ExpandableListView.getPackedPositionType(0) + 22, (char) (61294 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), View.combineMeasuredStates(0, 0) + 191, -6962775, false, "y", new Class[]{cls2, cls2});
                    }
                    ((Method) c10).invoke((Object) null, objArr3);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            } else {
                objArr[0] = new String(b9, 4, b9.length - 4);
                return;
            }
        }
    }

    public static void init$0() {
        $$a = new byte[]{31, -124, -20, 30};
        $$b = 93;
    }

    public final void b(gr grVar, int i6) {
        grVar.e(f11733c[i6]);
    }

    public final void e(gr grVar, int i6) {
        grVar.b(f11733c[i6]);
    }
}
