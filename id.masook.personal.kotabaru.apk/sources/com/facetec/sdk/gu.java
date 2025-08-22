package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public final class gu implements gt {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static char[] f11751a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f11752b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f11753c;

    /* renamed from: d  reason: collision with root package name */
    private static int f11754d;

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, Integer> f11755e;

    /* renamed from: f  reason: collision with root package name */
    private static char f11756f;

    /* renamed from: g  reason: collision with root package name */
    private static char f11757g;

    /* renamed from: h  reason: collision with root package name */
    private static char f11758h;

    /* renamed from: i  reason: collision with root package name */
    private static char f11759i;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r6, short r7, byte r8) {
        /*
            int r7 = r7 * 2
            int r0 = 1 - r7
            byte[] r1 = $$a
            int r8 = 117 - r8
            int r6 = r6 * 4
            int r6 = 3 - r6
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L_0x0017
            r8 = r6
            r3 = r7
            r4 = 0
            goto L_0x002c
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L_0x0025
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0025:
            int r6 = r6 + 1
            byte r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L_0x002c:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gu.$$c(short, short, byte):java.lang.String");
    }

    static {
        init$0();
        b();
        HashMap hashMap = new HashMap();
        Object[] objArr = new Object[1];
        j((int[]) null, (String) null, Color.rgb(0, 0, 0) + 16777343, "", objArr);
        hashMap.put((String) objArr[0], 5);
        Object[] objArr2 = new Object[1];
        j((int[]) null, (String) null, 126 - ((byte) KeyEvent.getModifierMetaStateMask()), "", objArr2);
        hashMap.put((String) objArr2[0], 10);
        Object[] objArr3 = new Object[1];
        j((int[]) null, (String) null, 127 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "", objArr3);
        hashMap.put((String) objArr3[0], 12);
        Object[] objArr4 = new Object[1];
        k("⺴팕㺝ꅘ㌅旣驌뱏ꋅꪓ殞빖㿃꬜方鎔揨亹", (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 20, objArr4);
        hashMap.put((String) objArr4[0], 4);
        Object[] objArr5 = new Object[1];
        k("ϗ꯭ꨢ㝻낉뤠焹ថ胼䑑荿擂閾ꄠ݀ꍉ䒖ᇗ泮亹", View.resolveSizeAndState(0, 0, 0) + 21, objArr5);
        hashMap.put((String) objArr5[0], 6);
        Object[] objArr6 = new Object[1];
        j((int[]) null, (String) null, 127 - View.MeasureSpec.getSize(0), "", objArr6);
        hashMap.put((String) objArr6[0], 3);
        Object[] objArr7 = new Object[1];
        j((int[]) null, (String) null, 127 - (Process.myTid() >> 22), "", objArr7);
        hashMap.put((String) objArr7[0], 8);
        Object[] objArr8 = new Object[1];
        k("〯鞥畵缸ﺹ漆쁙꾊䢡齼篔躷䋐", 14 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr8);
        hashMap.put((String) objArr8[0], 7);
        Object[] objArr9 = new Object[1];
        j((int[]) null, (String) null, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 127, "", objArr9);
        hashMap.put((String) objArr9[0], 9);
        Object[] objArr10 = new Object[1];
        j((int[]) null, (String) null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), "", objArr10);
        hashMap.put((String) objArr10[0], 0);
        Object[] objArr11 = new Object[1];
        j((int[]) null, (String) null, Color.alpha(0) + 127, "", objArr11);
        hashMap.put((String) objArr11[0], 2);
        Object[] objArr12 = new Object[1];
        j((int[]) null, (String) null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "", objArr12);
        hashMap.put((String) objArr12[0], 11);
        Object[] objArr13 = new Object[1];
        k("哵蕱귪㾜", 5 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), objArr13);
        hashMap.put((String) objArr13[0], 1);
        f11755e = hashMap;
    }

    public static void b() {
        f11751a = new char[]{2943, 2917, 2915, 2913, 2939, 2918, 2947, 2935, 2937, 2938, 2916, 2932, 2949, 2933, 2914, 2964, 2975, 2955, 2912, 2940, 2950, 2927, 2965, 2923};
        f11754d = 11144144;
        f11752b = true;
        f11753c = true;
        f11758h = 61120;
        f11757g = 22471;
        f11756f = 57186;
        f11759i = 4871;
    }

    public static void init$0() {
        $$a = new byte[]{14, 20, 43, 8};
        $$b = 123;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void j(int[] r23, java.lang.String r24, int r25, java.lang.String r26, java.lang.Object[] r27) {
        /*
            r0 = r23
            r1 = r26
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x000e
            java.lang.String r5 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r5)
        L_0x000e:
            byte[] r1 = (byte[]) r1
            if (r24 == 0) goto L_0x0017
            char[] r5 = r24.toCharArray()
            goto L_0x0019
        L_0x0017:
            r5 = r24
        L_0x0019:
            char[] r5 = (char[]) r5
            com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
            r6.<init>()
            char[] r7 = f11751a
            r8 = 0
            if (r7 == 0) goto L_0x008e
            int r11 = r7.length
            char[] r12 = new char[r11]
            r13 = 0
        L_0x002a:
            if (r13 >= r11) goto L_0x008d
            char r14 = r7[r13]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x0077 }
            java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch:{ all -> 0x0077 }
            r15[r3] = r14     // Catch:{ all -> 0x0077 }
            r14 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
            java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x0077 }
            if (r14 != 0) goto L_0x007a
            long r16 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)     // Catch:{ all -> 0x0077 }
            int r14 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
            int r16 = 23 - r14
            int r14 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0077 }
            int r14 = r14 >> 8
            int r14 = r14 + 7054
            char r14 = (char) r14     // Catch:{ all -> 0x0077 }
            java.lang.String r8 = ""
            int r8 = android.text.TextUtils.getOffsetBefore(r8, r3)     // Catch:{ all -> 0x0077 }
            int r8 = r8 + 1710
            byte r9 = (byte) r3     // Catch:{ all -> 0x0077 }
            byte r2 = (byte) r9     // Catch:{ all -> 0x0077 }
            r10 = r2 | 51
            byte r10 = (byte) r10     // Catch:{ all -> 0x0077 }
            java.lang.String r21 = $$c(r9, r2, r10)     // Catch:{ all -> 0x0077 }
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x0077 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0077 }
            r2[r3] = r9     // Catch:{ all -> 0x0077 }
            r19 = 327672258(0x1387e1c2, float:3.4301405E-27)
            r20 = 0
            r17 = r14
            r18 = r8
            r22 = r2
            java.lang.Object r14 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0077 }
            goto L_0x007a
        L_0x0077:
            r0 = move-exception
            goto L_0x01e2
        L_0x007a:
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x0077 }
            r2 = 0
            java.lang.Object r8 = r14.invoke(r2, r15)     // Catch:{ all -> 0x0077 }
            java.lang.Character r8 = (java.lang.Character) r8     // Catch:{ all -> 0x0077 }
            char r2 = r8.charValue()     // Catch:{ all -> 0x0077 }
            r12[r13] = r2
            int r13 = r13 + r4
            r8 = 0
            goto L_0x002a
        L_0x008d:
            r7 = r12
        L_0x008e:
            int r2 = f11754d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0077 }
            java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x0077 }
            r8[r3] = r2     // Catch:{ all -> 0x0077 }
            r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0077 }
            if (r2 != 0) goto L_0x00cb
            int r2 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0077 }
            int r2 = r2 >> 8
            int r9 = 24 - r2
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0077 }
            int r2 = r2 >> 16
            int r2 = 10665 - r2
            char r10 = (char) r2     // Catch:{ all -> 0x0077 }
            float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0077 }
            r11 = 0
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            int r11 = 238 - r2
            java.lang.String r14 = "D"
            java.lang.Class[] r15 = new java.lang.Class[r4]     // Catch:{ all -> 0x0077 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0077 }
            r15[r3] = r2     // Catch:{ all -> 0x0077 }
            r12 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
            r13 = 0
            java.lang.Object r2 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0077 }
        L_0x00cb:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0077 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r8)     // Catch:{ all -> 0x0077 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0077 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0077 }
            boolean r8 = f11753c
            r9 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            if (r8 == 0) goto L_0x0146
            int r0 = r1.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r3
        L_0x00e8:
            int r5 = r6.f11811a
            int r8 = r6.f11812c
            if (r5 >= r8) goto L_0x013e
            int r8 = r8 - r4
            int r8 = r8 - r5
            byte r8 = r1[r8]
            int r8 = r8 + r25
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r0[r5] = r8
            r5 = 2
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x0077 }
            r8[r4] = r6     // Catch:{ all -> 0x0077 }
            r8[r3] = r6     // Catch:{ all -> 0x0077 }
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0077 }
            if (r5 != 0) goto L_0x0137
            int r5 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x0077 }
            int r11 = r5 + 24
            int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0077 }
            int r5 = r5 >> 16
            char r12 = (char) r5     // Catch:{ all -> 0x0077 }
            int r5 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0077 }
            int r5 = r5 >> 16
            int r13 = r5 + 1489
            byte r5 = (byte) r3     // Catch:{ all -> 0x0077 }
            byte r14 = (byte) r5     // Catch:{ all -> 0x0077 }
            r15 = r14 | 44
            byte r15 = (byte) r15     // Catch:{ all -> 0x0077 }
            java.lang.String r16 = $$c(r5, r14, r15)     // Catch:{ all -> 0x0077 }
            r5 = 2
            java.lang.Class[] r15 = new java.lang.Class[r5]     // Catch:{ all -> 0x0077 }
            r15[r3] = r10     // Catch:{ all -> 0x0077 }
            r15[r4] = r10     // Catch:{ all -> 0x0077 }
            r14 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r5 = 0
            r17 = r15
            r15 = r5
            java.lang.Object r5 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0077 }
        L_0x0137:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0077 }
            r11 = 0
            r5.invoke(r11, r8)     // Catch:{ all -> 0x0077 }
            goto L_0x00e8
        L_0x013e:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r27[r3] = r1
            return
        L_0x0146:
            boolean r1 = f11752b
            if (r1 == 0) goto L_0x01bd
            int r0 = r5.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r3
        L_0x0151:
            int r1 = r6.f11811a
            int r8 = r6.f11812c
            if (r1 >= r8) goto L_0x01b5
            int r8 = r8 - r4
            int r8 = r8 - r1
            char r8 = r5[r8]
            int r8 = r8 - r25
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r0[r1] = r8
            r1 = 2
            java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch:{ all -> 0x0077 }
            r8[r4] = r6     // Catch:{ all -> 0x0077 }
            r8[r3] = r6     // Catch:{ all -> 0x0077 }
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0077 }
            if (r1 != 0) goto L_0x01ab
            int r1 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x0077 }
            int r11 = 24 - r1
            long r12 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0077 }
            r18 = 0
            int r1 = (r12 > r18 ? 1 : (r12 == r18 ? 0 : -1))
            int r1 = r1 + -1
            char r12 = (char) r1     // Catch:{ all -> 0x0077 }
            long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0077 }
            int r1 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            int r13 = 1490 - r1
            byte r1 = (byte) r3     // Catch:{ all -> 0x0077 }
            byte r14 = (byte) r1     // Catch:{ all -> 0x0077 }
            r15 = r14 | 44
            byte r15 = (byte) r15     // Catch:{ all -> 0x0077 }
            java.lang.String r16 = $$c(r1, r14, r15)     // Catch:{ all -> 0x0077 }
            r1 = 2
            java.lang.Class[] r15 = new java.lang.Class[r1]     // Catch:{ all -> 0x0077 }
            r15[r3] = r10     // Catch:{ all -> 0x0077 }
            r15[r4] = r10     // Catch:{ all -> 0x0077 }
            r14 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r17 = 0
            r20 = r15
            r15 = r17
            r17 = r20
            java.lang.Object r11 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0077 }
            r1 = r11
            r11 = 2
            goto L_0x01ae
        L_0x01ab:
            r11 = 2
            r18 = 0
        L_0x01ae:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0077 }
            r12 = 0
            r1.invoke(r12, r8)     // Catch:{ all -> 0x0077 }
            goto L_0x0151
        L_0x01b5:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r27[r3] = r1
            return
        L_0x01bd:
            int r1 = r0.length
            r6.f11812c = r1
            char[] r1 = new char[r1]
            r6.f11811a = r3
        L_0x01c4:
            int r5 = r6.f11811a
            int r8 = r6.f11812c
            if (r5 >= r8) goto L_0x01da
            int r8 = r8 - r4
            int r8 = r8 - r5
            r8 = r0[r8]
            int r8 = r8 - r25
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r1[r5] = r8
            int r5 = r5 + r4
            r6.f11811a = r5
            goto L_0x01c4
        L_0x01da:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r27[r3] = r0
            return
        L_0x01e2:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01e9
            throw r1
        L_0x01e9:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gu.j(int[], java.lang.String, int, java.lang.String, java.lang.Object[]):void");
    }

    private static void k(String str, int i6, Object[] objArr) {
        Object obj;
        int i9 = 1;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hi hiVar = new hi();
        char[] cArr2 = new char[cArr.length];
        hiVar.f11810a = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = hiVar.f11810a;
            if (i10 < cArr.length) {
                cArr3[0] = cArr[i10];
                cArr3[i9] = cArr[i10 + i9];
                int i11 = 58224;
                int i12 = 0;
                while (i12 < 16) {
                    char c9 = cArr3[i9];
                    char c10 = cArr3[0];
                    int i13 = (c10 + i11) ^ ((c10 << 4) + ((char) ((int) (((long) f11756f) ^ -3091661611424409753L))));
                    int i14 = c10 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f11759i);
                        objArr2[2] = Integer.valueOf(i14);
                        objArr2[i9] = Integer.valueOf(i13);
                        objArr2[0] = Integer.valueOf(c9);
                        Object c11 = jf.c(1517008257);
                        if (c11 == null) {
                            int i15 = 96 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            Class[] clsArr = new Class[4];
                            Class cls = Integer.TYPE;
                            clsArr[0] = cls;
                            clsArr[i9] = cls;
                            clsArr[2] = cls;
                            clsArr[3] = cls;
                            c11 = jf.c(24 - (Process.myTid() >> 22), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 636), i15, -1963920977, false, "x", clsArr);
                        }
                        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                        cArr3[i9] = charValue;
                        char c12 = cArr3[0];
                        char[] cArr4 = cArr;
                        int i16 = (charValue + i11) ^ ((charValue << 4) + ((char) ((int) (((long) f11758h) ^ -3091661611424409753L))));
                        int i17 = charValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(f11757g);
                        objArr3[2] = Integer.valueOf(i17);
                        objArr3[1] = Integer.valueOf(i16);
                        objArr3[0] = Integer.valueOf(c12);
                        Object c13 = jf.c(1517008257);
                        if (c13 == null) {
                            int lastIndexOf = 95 - TextUtils.lastIndexOf("", '0', 0);
                            Class cls2 = Integer.TYPE;
                            c13 = jf.c(24 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (636 - View.MeasureSpec.getMode(0)), lastIndexOf, -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
                        }
                        cArr3[0] = ((Character) ((Method) c13).invoke((Object) null, objArr3)).charValue();
                        i11 -= 40503;
                        i9 = 1;
                        i12++;
                        cArr = cArr4;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                }
                char[] cArr5 = cArr;
                int i18 = hiVar.f11810a;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = hiVar;
                objArr4[0] = hiVar;
                Object c14 = jf.c(-1573561634);
                if (c14 == null) {
                    int i19 = 25 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1));
                    char combineMeasuredStates = (char) (View.combineMeasuredStates(0, 0) + 11927);
                    int i20 = 1971 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    byte b9 = (byte) 0;
                    byte b10 = (byte) b9;
                    String $$c = $$c(b9, b10, (byte) b10);
                    Class<Object> cls3 = Object.class;
                    c14 = jf.c(i19, combineMeasuredStates, i20, 1924013808, false, $$c, new Class[]{cls3, cls3});
                }
                ((Method) c14).invoke((Object) null, objArr4);
                cArr = cArr5;
                i9 = 1;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    public final int a(gm gmVar) {
        Integer num = f11755e.get(gmVar.j());
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int c(gm gmVar) {
        Integer num = f11755e.get(gmVar.f());
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }
}
