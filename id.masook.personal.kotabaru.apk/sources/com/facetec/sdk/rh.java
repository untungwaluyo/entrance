package com.facetec.sdk;

import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.fa;
import com.facetec.sdk.gd;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public final class rh implements qy {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static int f13001a = 1411967287;

    /* renamed from: c  reason: collision with root package name */
    private static long f13002c = -2903899044647999177L;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f13003f = true;

    /* renamed from: g  reason: collision with root package name */
    private static char[] f13004g = {2991, 2962, 2985, 2968, 2975, 2989, 2974, 3050, 3013, 2964, 2973, 2966, 2961, 2965, 3014, 3034, 3008, 2982, 2971, 2988, 2990, 2993, 2946, 3053, 2984, 3026, 3025, 2947, 2963, 3020, 3022, 3035, 2945, 2967, 2987};

    /* renamed from: h  reason: collision with root package name */
    private static boolean f13005h = true;

    /* renamed from: i  reason: collision with root package name */
    private static char f13006i = 53116;
    private static int j = 11143690;

    /* renamed from: k  reason: collision with root package name */
    private static int f13007k = 1;

    /* renamed from: l  reason: collision with root package name */
    private static int f13008l = 0;

    /* renamed from: b  reason: collision with root package name */
    private boolean f13009b;

    /* renamed from: d  reason: collision with root package name */
    private rq f13010d;

    /* renamed from: e  reason: collision with root package name */
    private qx f13011e = new qx();

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$e(byte r5, int r6, short r7) {
        /*
            int r7 = 83 - r7
            byte[] r0 = $$c
            int r5 = r5 * 4
            int r5 = r5 + 4
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r3 = r5
            r7 = r6
            r4 = 0
            goto L_0x0025
        L_0x0015:
            r3 = 0
        L_0x0016:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L_0x0023
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L_0x0023:
            byte r3 = r0[r5]
        L_0x0025:
            int r5 = r5 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rh.$$e(byte, int, short):java.lang.String");
    }

    static {
        init$1();
        init$0();
    }

    public rh(rq rqVar) {
        if (rqVar != null) {
            this.f13010d = rqVar;
            return;
        }
        Object[] objArr = new Object[1];
        m(TextUtils.indexOf("", '0', 0, 0) + 1, "\u0000\u0000\u0000\u0000", (char) (5760 - ((byte) KeyEvent.getModifierMetaStateMask())), "쒄臌笖", "佑ᯣ礀ꘃ痬ቭளꢄ", objArr);
        throw new NullPointerException((String) objArr[0]);
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        rh rhVar = objArr[0];
        int i6 = f13007k + 25;
        f13008l = i6 % 128;
        if (i6 % 2 != 0) {
            boolean z9 = rhVar.f13009b;
            throw null;
        } else if (rhVar.f13009b) {
            return null;
        } else {
            rhVar.f13009b = true;
            rhVar.f13010d.close();
            rhVar.f13011e.p();
            f13007k = (f13008l + 77) % 128;
            return null;
        }
    }

    public static /* synthetic */ Object d(int i6, int i9, int i10, int i11, Object[] objArr, int i12, int i13) {
        int i14 = ~i12;
        int i15 = ~i9;
        int i16 = i6 | i14 | i15;
        int i17 = (-1711230735 * i16) + (-962678542 * i12) + ((-1835184368 * i6) - 666828800);
        int i18 = (~(i14 | i9)) | (~(i15 | i6));
        int i19 = (~(i9 | i6)) | (~(i14 | (~i6) | i15));
        int i20 = 748552192 * i13;
        int i21 = -1967783936 * i10;
        int i22 = (-2092695552 * i11) + i21 + i20 + (1711230735 * i19) + (i18 * 1711230735) + i17;
        int i23 = (1883135422 * i11) + (-160716491 * i10) + i6 + i12 + i13;
        int i24 = i23 * i23;
        int i25 = i16 * -867;
        int i26 = i18 * 867;
        int i27 = i19 * 867;
        int i28 = i13 * 1975846509;
        int i29 = i10 * -526956143;
        int i30 = i11 * 972447206;
        int i31 = i24 * -1341325312;
        int i32 = i31 + i30 + i29 + i28 + i27 + i26 + i25 + (i12 * 1975845642) + (i6 * 1975847376) + 750996803;
        int i33 = (i32 * i32 * 1929838592) + (-870252544 * i24) + i22;
        if (i33 == 1) {
            return d(objArr);
        }
        if (i33 == 2) {
            return e(objArr);
        }
        if (i33 == 3) {
            return a(objArr);
        }
        if (i33 == 4) {
            return b(objArr);
        }
        rh rhVar = objArr[0];
        Charset charset = objArr[1];
        f13007k = (f13008l + 97) % 128;
        if (charset != null) {
            rhVar.f13011e.e(rhVar.f13010d);
            String c9 = rhVar.f13011e.c(charset);
            f13007k = (f13008l + 29) % 128;
            return c9;
        }
        Object[] objArr2 = new Object[1];
        n((String) null, (int[]) null, 127 - (ViewConfiguration.getFadingEdgeLength() >> 16), "", objArr2);
        throw new IllegalArgumentException((String) objArr2[0]);
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        rh rhVar = objArr[0];
        if (rhVar.f13009b) {
            throw new IllegalStateException("closed");
        } else if (!rhVar.f13011e.a() || rhVar.f13010d.a(rhVar.f13011e, 8192) != -1) {
            int i6 = f13008l + 19;
            f13007k = i6 % 128;
            if (i6 % 2 != 0) {
                return Boolean.FALSE;
            }
            int i9 = 51 / 0;
            return Boolean.FALSE;
        } else {
            f13008l = (f13007k + 3) % 128;
            return Boolean.TRUE;
        }
    }

    public static void init$0() {
        $$a = new byte[]{117, 35, -79, -32};
        $$b = 13;
    }

    public static void init$1() {
        $$c = new byte[]{96, -56, -110, -56};
        $$d = 42;
    }

    /* JADX WARNING: type inference failed for: r29v0, types: [java.lang.String] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void m(int r25, java.lang.String r26, char r27, java.lang.String r28, java.lang.String r29, java.lang.Object[] r30) {
        /*
            r1 = 2
            r2 = 1
            r3 = 0
            int r4 = $10
            int r4 = r4 + 105
            int r4 = r4 % 128
            $11 = r4
            if (r29 == 0) goto L_0x0012
            char[] r4 = r29.toCharArray()
            goto L_0x0014
        L_0x0012:
            r4 = r29
        L_0x0014:
            char[] r4 = (char[]) r4
            if (r28 == 0) goto L_0x0025
            char[] r5 = r28.toCharArray()
            int r6 = $10
            int r6 = r6 + 119
            int r6 = r6 % 128
            $11 = r6
            goto L_0x0027
        L_0x0025:
            r5 = r28
        L_0x0027:
            char[] r5 = (char[]) r5
            if (r26 == 0) goto L_0x0038
            int r6 = $10
            int r6 = r6 + 107
            int r6 = r6 % 128
            $11 = r6
            char[] r6 = r26.toCharArray()
            goto L_0x003a
        L_0x0038:
            r6 = r26
        L_0x003a:
            char[] r6 = (char[]) r6
            com.facetec.sdk.he r7 = new com.facetec.sdk.he
            r7.<init>()
            int r8 = r5.length
            char[] r9 = new char[r8]
            int r10 = r6.length
            char[] r11 = new char[r10]
            java.lang.System.arraycopy(r5, r3, r9, r3, r8)
            java.lang.System.arraycopy(r6, r3, r11, r3, r10)
            char r5 = r9[r3]
            r5 = r5 ^ r27
            char r5 = (char) r5
            r9[r3] = r5
            char r5 = r11[r1]
            r6 = r25
            char r6 = (char) r6
            int r5 = r5 + r6
            char r5 = (char) r5
            r11[r1] = r5
            int r5 = r4.length
            char[] r6 = new char[r5]
            r7.f11801c = r3
        L_0x0062:
            int r8 = r7.f11801c
            if (r8 >= r5) goto L_0x0217
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x00a3 }
            r8[r3] = r7     // Catch:{ all -> 0x00a3 }
            r10 = 1595978595(0x5f20b363, float:1.1579708E19)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x00a3 }
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            java.lang.String r13 = ""
            if (r10 != 0) goto L_0x00a6
            float r10 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x00a3 }
            r14 = 0
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            int r14 = r10 + 23
            int r10 = android.os.Process.getGidForName(r13)     // Catch:{ all -> 0x00a3 }
            r15 = 36131(0x8d23, float:5.063E-41)
            int r10 = r10 + r15
            char r15 = (char) r10     // Catch:{ all -> 0x00a3 }
            int r10 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00a3 }
            int r10 = r10 >> 16
            int r16 = r10 + 120
            java.lang.String r19 = "N"
            java.lang.Class[] r10 = new java.lang.Class[r2]     // Catch:{ all -> 0x00a3 }
            r10[r3] = r12     // Catch:{ all -> 0x00a3 }
            r17 = -1883506867(0xffffffff8fbbf74d, float:-1.853488E-29)
            r18 = 0
            r20 = r10
            java.lang.Object r10 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x00a3 }
            goto L_0x00a6
        L_0x00a3:
            r0 = move-exception
            goto L_0x020f
        L_0x00a6:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x00a3 }
            r14 = 0
            java.lang.Object r8 = r10.invoke(r14, r8)     // Catch:{ all -> 0x00a3 }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x00a3 }
            int r8 = r8.intValue()     // Catch:{ all -> 0x00a3 }
            java.lang.Object[] r10 = new java.lang.Object[r2]     // Catch:{ all -> 0x00a3 }
            r10[r3] = r7     // Catch:{ all -> 0x00a3 }
            r15 = 2112844323(0x7def7223, float:3.9784765E37)
            java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x00a3 }
            r16 = 0
            if (r15 != 0) goto L_0x00f6
            long r18 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x00a3 }
            int r15 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            int r18 = r15 + 23
            int r15 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00a3 }
            int r15 = r15 >> 16
            char r15 = (char) r15     // Catch:{ all -> 0x00a3 }
            r1 = 48
            int r1 = android.text.TextUtils.lastIndexOf(r13, r1, r3, r3)     // Catch:{ all -> 0x00a3 }
            int r1 = r1 + 523
            byte r0 = (byte) r3     // Catch:{ all -> 0x00a3 }
            byte r14 = (byte) r0     // Catch:{ all -> 0x00a3 }
            r3 = r14 | 6
            byte r3 = (byte) r3     // Catch:{ all -> 0x00a3 }
            java.lang.String r23 = $$e(r0, r14, r3)     // Catch:{ all -> 0x00a3 }
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch:{ all -> 0x00a3 }
            r3 = 0
            r0[r3] = r12     // Catch:{ all -> 0x00a3 }
            r21 = -1384892915(0xffffffffad74360d, float:-1.3881796E-11)
            r22 = 0
            r19 = r15
            r20 = r1
            r24 = r0
            java.lang.Object r15 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x00a3 }
        L_0x00f6:
            java.lang.reflect.Method r15 = (java.lang.reflect.Method) r15     // Catch:{ all -> 0x00a3 }
            r0 = 0
            java.lang.Object r1 = r15.invoke(r0, r10)     // Catch:{ all -> 0x00a3 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x00a3 }
            int r0 = r1.intValue()     // Catch:{ all -> 0x00a3 }
            int r1 = r7.f11801c
            int r1 = r1 % 4
            char r1 = r9[r1]
            int r1 = r1 * 32718
            char r3 = r11[r8]
            r10 = 3
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch:{ all -> 0x00a3 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x00a3 }
            r10 = 2
            r14[r10] = r3     // Catch:{ all -> 0x00a3 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00a3 }
            r14[r2] = r1     // Catch:{ all -> 0x00a3 }
            r1 = 0
            r14[r1] = r7     // Catch:{ all -> 0x00a3 }
            r1 = 377803504(0x1684d2f0, float:2.145887E-25)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00a3 }
            if (r1 != 0) goto L_0x0168
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x00a3 }
            int r1 = r1 >> 16
            int r18 = r1 + 24
            int r1 = android.view.KeyEvent.keyCodeFromString(r13)     // Catch:{ all -> 0x00a3 }
            r3 = 65173(0xfe95, float:9.1327E-41)
            int r1 = r1 + r3
            char r1 = (char) r1     // Catch:{ all -> 0x00a3 }
            int r3 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x00a3 }
            int r3 = r3 >> 16
            int r3 = r3 + 713
            r10 = 0
            byte r15 = (byte) r10     // Catch:{ all -> 0x00a3 }
            byte r2 = (byte) r15     // Catch:{ all -> 0x00a3 }
            byte r10 = (byte) r2     // Catch:{ all -> 0x00a3 }
            java.lang.String r23 = $$e(r15, r2, r10)     // Catch:{ all -> 0x00a3 }
            r2 = 3
            java.lang.Class[] r10 = new java.lang.Class[r2]     // Catch:{ all -> 0x00a3 }
            r15 = 0
            r10[r15] = r12     // Catch:{ all -> 0x00a3 }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00a3 }
            r15 = 1
            r10[r15] = r12     // Catch:{ all -> 0x00a3 }
            r15 = 2
            r10[r15] = r12     // Catch:{ all -> 0x00a3 }
            r21 = -971008290(0xffffffffc61f96de, float:-10213.717)
            r22 = 0
            r19 = r1
            r20 = r3
            r24 = r10
            java.lang.Object r1 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x00a3 }
            goto L_0x0169
        L_0x0168:
            r2 = 3
        L_0x0169:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x00a3 }
            r3 = 0
            r1.invoke(r3, r14)     // Catch:{ all -> 0x00a3 }
            char r1 = r9[r0]
            int r1 = r1 * 32718
            char r3 = r11[r8]
            r8 = 2
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x00a3 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x00a3 }
            r8 = 1
            r10[r8] = r3     // Catch:{ all -> 0x00a3 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00a3 }
            r3 = 0
            r10[r3] = r1     // Catch:{ all -> 0x00a3 }
            r1 = 860370357(0x334835b5, float:4.6614975E-8)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00a3 }
            if (r1 != 0) goto L_0x01cd
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x00a3 }
            int r1 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            int r18 = r1 + 23
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00a3 }
            int r1 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            r3 = 1
            int r1 = 1 - r1
            char r1 = (char) r1     // Catch:{ all -> 0x00a3 }
            int r3 = android.view.MotionEvent.axisFromString(r13)     // Catch:{ all -> 0x00a3 }
            int r3 = 616 - r3
            r8 = 0
            byte r12 = (byte) r8     // Catch:{ all -> 0x00a3 }
            byte r8 = (byte) r12     // Catch:{ all -> 0x00a3 }
            byte[] r13 = $$c     // Catch:{ all -> 0x00a3 }
            int r13 = r13.length     // Catch:{ all -> 0x00a3 }
            byte r13 = (byte) r13     // Catch:{ all -> 0x00a3 }
            java.lang.String r23 = $$e(r12, r8, r13)     // Catch:{ all -> 0x00a3 }
            r8 = 2
            java.lang.Class[] r12 = new java.lang.Class[r8]     // Catch:{ all -> 0x00a3 }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00a3 }
            r14 = 0
            r12[r14] = r13     // Catch:{ all -> 0x00a3 }
            r14 = 1
            r12[r14] = r13     // Catch:{ all -> 0x00a3 }
            r21 = -472682085(0xffffffffe3d3719b, float:-7.800898E21)
            r22 = 0
            r19 = r1
            r20 = r3
            r24 = r12
            java.lang.Object r1 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x00a3 }
            goto L_0x01ce
        L_0x01cd:
            r8 = 2
        L_0x01ce:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x00a3 }
            r3 = 0
            java.lang.Object r1 = r1.invoke(r3, r10)     // Catch:{ all -> 0x00a3 }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x00a3 }
            char r1 = r1.charValue()     // Catch:{ all -> 0x00a3 }
            r11[r0] = r1
            char r1 = r7.f11800b
            r9[r0] = r1
            int r0 = r7.f11801c
            char r3 = r4[r0]
            r1 = r1 ^ r3
            long r12 = (long) r1
            long r14 = f13002c
            r16 = -2903899044647999177(0xd7b347345428e937, double:-2.967177653669072E114)
            long r14 = r14 ^ r16
            long r12 = r12 ^ r14
            int r1 = f13001a
            long r14 = (long) r1
            long r14 = r14 ^ r16
            int r1 = (int) r14
            long r14 = (long) r1
            long r12 = r12 ^ r14
            char r1 = f13006i
            long r14 = (long) r1
            long r14 = r14 ^ r16
            int r1 = (int) r14
            char r1 = (char) r1
            long r14 = (long) r1
            long r12 = r12 ^ r14
            int r1 = (int) r12
            char r1 = (char) r1
            r6[r0] = r1
            r1 = 1
            int r0 = r0 + r1
            r7.f11801c = r0
            r1 = 2
            r2 = 1
            r3 = 0
            goto L_0x0062
        L_0x020f:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0216
            throw r1
        L_0x0216:
            throw r0
        L_0x0217:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r6)
            r1 = 0
            r30[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rh.m(int, java.lang.String, char, java.lang.String, java.lang.String, java.lang.Object[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void n(java.lang.String r28, int[] r29, int r30, java.lang.String r31, java.lang.Object[] r32) {
        /*
            r0 = r29
            r1 = r31
            r2 = 2
            r3 = 0
            r4 = 1
            int r5 = $10
            int r5 = r5 + 19
            int r5 = r5 % 128
            $11 = r5
            if (r1 == 0) goto L_0x001f
            java.lang.String r5 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r5)
            int r5 = $10
            int r5 = r5 + 101
            int r5 = r5 % 128
            $11 = r5
        L_0x001f:
            byte[] r1 = (byte[]) r1
            r5 = 0
            if (r28 == 0) goto L_0x0038
            int r6 = $11
            int r6 = r6 + 107
            int r7 = r6 % 128
            $10 = r7
            int r6 = r6 % r2
            if (r6 != 0) goto L_0x0034
            char[] r6 = r28.toCharArray()
            goto L_0x003a
        L_0x0034:
            r28.toCharArray()
            throw r5
        L_0x0038:
            r6 = r28
        L_0x003a:
            char[] r6 = (char[]) r6
            com.facetec.sdk.hj r7 = new com.facetec.sdk.hj
            r7.<init>()
            char[] r8 = f13004g
            if (r8 == 0) goto L_0x00ab
            int r9 = r8.length
            char[] r10 = new char[r9]
            r11 = 0
        L_0x0049:
            if (r11 >= r9) goto L_0x00aa
            char r12 = r8[r11]
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x0093 }
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x0093 }
            r13[r3] = r12     // Catch:{ all -> 0x0093 }
            r12 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
            java.lang.Object r12 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x0093 }
            if (r12 != 0) goto L_0x0096
            int r12 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0093 }
            int r12 = r12 >> 16
            int r14 = 23 - r12
            int r12 = android.graphics.Color.alpha(r3)     // Catch:{ all -> 0x0093 }
            int r12 = r12 + 7054
            char r15 = (char) r12     // Catch:{ all -> 0x0093 }
            int r12 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0093 }
            int r12 = r12 >> 16
            int r12 = r12 + 1710
            byte r2 = (byte) r3     // Catch:{ all -> 0x0093 }
            byte r5 = (byte) r2     // Catch:{ all -> 0x0093 }
            r3 = r5 | 17
            byte r3 = (byte) r3     // Catch:{ all -> 0x0093 }
            java.lang.String r19 = $$e(r2, r5, r3)     // Catch:{ all -> 0x0093 }
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x0093 }
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0093 }
            r5 = 0
            r2[r5] = r3     // Catch:{ all -> 0x0093 }
            r17 = 327672258(0x1387e1c2, float:3.4301405E-27)
            r18 = 0
            r16 = r12
            r20 = r2
            java.lang.Object r12 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x0093 }
            goto L_0x0096
        L_0x0093:
            r0 = move-exception
            goto L_0x0271
        L_0x0096:
            java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x0093 }
            r2 = 0
            java.lang.Object r3 = r12.invoke(r2, r13)     // Catch:{ all -> 0x0093 }
            java.lang.Character r3 = (java.lang.Character) r3     // Catch:{ all -> 0x0093 }
            char r2 = r3.charValue()     // Catch:{ all -> 0x0093 }
            r10[r11] = r2
            int r11 = r11 + r4
            r2 = 2
            r3 = 0
            r5 = 0
            goto L_0x0049
        L_0x00aa:
            r8 = r10
        L_0x00ab:
            int r2 = j
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0093 }
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x0093 }
            r5 = 0
            r3[r5] = r2     // Catch:{ all -> 0x0093 }
            r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0093 }
            if (r2 != 0) goto L_0x00ea
            int r2 = android.os.Process.myTid()     // Catch:{ all -> 0x0093 }
            int r2 = r2 >> 22
            int r9 = r2 + 24
            java.lang.String r2 = ""
            r5 = 0
            int r2 = android.text.TextUtils.getOffsetBefore(r2, r5)     // Catch:{ all -> 0x0093 }
            int r2 = 10665 - r2
            char r10 = (char) r2     // Catch:{ all -> 0x0093 }
            int r2 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0093 }
            int r2 = r2 >> 16
            int r11 = r2 + 237
            java.lang.String r14 = "D"
            java.lang.Class[] r15 = new java.lang.Class[r4]     // Catch:{ all -> 0x0093 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0093 }
            r5 = 0
            r15[r5] = r2     // Catch:{ all -> 0x0093 }
            r12 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
            r13 = 0
            java.lang.Object r2 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0093 }
        L_0x00ea:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0093 }
            r5 = 0
            java.lang.Object r2 = r2.invoke(r5, r3)     // Catch:{ all -> 0x0093 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0093 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0093 }
            boolean r3 = f13003f
            r9 = 0
            r5 = 2077780618(0x7bd86a8a, float:2.247394E36)
            r11 = 0
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            if (r3 == 0) goto L_0x016f
            int r0 = r1.length
            r7.f11812c = r0
            char[] r0 = new char[r0]
            r3 = 0
            r7.f11811a = r3
        L_0x010b:
            int r3 = r7.f11811a
            int r6 = r7.f11812c
            if (r3 >= r6) goto L_0x0166
            int r6 = r6 - r4
            int r6 = r6 - r3
            byte r6 = r1[r6]
            int r6 = r6 + r30
            char r6 = r8[r6]
            int r6 = r6 - r2
            char r6 = (char) r6
            r0[r3] = r6
            r3 = 2
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x0093 }
            r6[r4] = r7     // Catch:{ all -> 0x0093 }
            r3 = 0
            r6[r3] = r7     // Catch:{ all -> 0x0093 }
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0093 }
            if (r3 != 0) goto L_0x015c
            long r13 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0093 }
            int r3 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            int r13 = 25 - r3
            float r3 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0093 }
            int r3 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            char r14 = (char) r3     // Catch:{ all -> 0x0093 }
            r3 = 0
            int r15 = android.view.View.MeasureSpec.getSize(r3)     // Catch:{ all -> 0x0093 }
            int r15 = 1489 - r15
            byte r11 = (byte) r3     // Catch:{ all -> 0x0093 }
            byte r9 = (byte) r11     // Catch:{ all -> 0x0093 }
            r10 = r9 | 10
            byte r10 = (byte) r10     // Catch:{ all -> 0x0093 }
            java.lang.String r18 = $$e(r11, r9, r10)     // Catch:{ all -> 0x0093 }
            r9 = 2
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0093 }
            r10[r3] = r12     // Catch:{ all -> 0x0093 }
            r10[r4] = r12     // Catch:{ all -> 0x0093 }
            r16 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r17 = 0
            r19 = r10
            java.lang.Object r3 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0093 }
        L_0x015c:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0093 }
            r9 = 0
            r3.invoke(r9, r6)     // Catch:{ all -> 0x0093 }
            r9 = 0
            r11 = 0
            goto L_0x010b
        L_0x0166:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r3 = 0
            r32[r3] = r1
            return
        L_0x016f:
            r3 = 0
            boolean r1 = f13005h
            if (r1 == 0) goto L_0x024d
            int r0 = r6.length
            r7.f11812c = r0
            char[] r0 = new char[r0]
            r7.f11811a = r3
        L_0x017b:
            int r1 = r7.f11811a
            int r3 = r7.f11812c
            if (r1 >= r3) goto L_0x0244
            int r9 = $11
            int r9 = r9 + 23
            int r10 = r9 % 128
            $10 = r10
            r10 = 2
            int r9 = r9 % r10
            if (r9 == 0) goto L_0x01e1
            int r3 = r3 + r1
            char r3 = r6[r3]
            int r3 = r3 % r30
            char r3 = r8[r3]
            int r3 = r3 - r2
            char r3 = (char) r3
            r0[r1] = r3
            java.lang.Object[] r1 = new java.lang.Object[r10]     // Catch:{ all -> 0x0093 }
            r1[r4] = r7     // Catch:{ all -> 0x0093 }
            r3 = 0
            r1[r3] = r7     // Catch:{ all -> 0x0093 }
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0093 }
            if (r9 != 0) goto L_0x01d6
            int r9 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x0093 }
            int r13 = r9 + 24
            int r3 = android.os.Process.myTid()     // Catch:{ all -> 0x0093 }
            int r3 = r3 >> 22
            char r14 = (char) r3     // Catch:{ all -> 0x0093 }
            int r3 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0093 }
            int r3 = r3 >> 8
            int r15 = r3 + 1489
            r3 = 0
            byte r9 = (byte) r3     // Catch:{ all -> 0x0093 }
            byte r10 = (byte) r9     // Catch:{ all -> 0x0093 }
            r11 = r10 | 10
            byte r11 = (byte) r11     // Catch:{ all -> 0x0093 }
            java.lang.String r18 = $$e(r9, r10, r11)     // Catch:{ all -> 0x0093 }
            r9 = 2
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0093 }
            r10[r3] = r12     // Catch:{ all -> 0x0093 }
            r10[r4] = r12     // Catch:{ all -> 0x0093 }
            r16 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r17 = 0
            r19 = r10
            java.lang.Object r9 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0093 }
        L_0x01d6:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0093 }
            r3 = 0
            r9.invoke(r3, r1)     // Catch:{ all -> 0x0093 }
            r1 = 0
            r5 = 2
            r13 = 0
            goto L_0x023f
        L_0x01e1:
            int r3 = r3 - r4
            int r3 = r3 - r1
            char r3 = r6[r3]
            int r3 = r3 - r30
            char r3 = r8[r3]
            int r3 = r3 - r2
            char r3 = (char) r3
            r0[r1] = r3
            r1 = 2
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0093 }
            r3[r4] = r7     // Catch:{ all -> 0x0093 }
            r1 = 0
            r3[r1] = r7     // Catch:{ all -> 0x0093 }
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0093 }
            if (r9 != 0) goto L_0x0236
            long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r1)     // Catch:{ all -> 0x0093 }
            r13 = 0
            int r1 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            int r21 = r1 + 24
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0093 }
            int r1 = r1 >> 16
            char r1 = (char) r1     // Catch:{ all -> 0x0093 }
            r10 = 0
            float r9 = android.graphics.PointF.length(r10, r10)     // Catch:{ all -> 0x0093 }
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            int r9 = 1489 - r9
            r11 = 0
            byte r15 = (byte) r11     // Catch:{ all -> 0x0093 }
            byte r5 = (byte) r15     // Catch:{ all -> 0x0093 }
            r10 = r5 | 10
            byte r10 = (byte) r10     // Catch:{ all -> 0x0093 }
            java.lang.String r26 = $$e(r15, r5, r10)     // Catch:{ all -> 0x0093 }
            r5 = 2
            java.lang.Class[] r10 = new java.lang.Class[r5]     // Catch:{ all -> 0x0093 }
            r10[r11] = r12     // Catch:{ all -> 0x0093 }
            r10[r4] = r12     // Catch:{ all -> 0x0093 }
            r24 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r25 = 0
            r22 = r1
            r23 = r9
            r27 = r10
            java.lang.Object r9 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x0093 }
            goto L_0x0239
        L_0x0236:
            r5 = 2
            r13 = 0
        L_0x0239:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0093 }
            r1 = 0
            r9.invoke(r1, r3)     // Catch:{ all -> 0x0093 }
        L_0x023f:
            r5 = 2077780618(0x7bd86a8a, float:2.247394E36)
            goto L_0x017b
        L_0x0244:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r3 = 0
            r32[r3] = r1
            return
        L_0x024d:
            int r1 = r0.length
            r7.f11812c = r1
            char[] r1 = new char[r1]
        L_0x0252:
            r7.f11811a = r3
            int r3 = r7.f11811a
            int r5 = r7.f11812c
            if (r3 >= r5) goto L_0x0268
            int r5 = r5 - r4
            int r5 = r5 - r3
            r5 = r0[r5]
            int r5 = r5 - r30
            char r5 = r8[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r1[r3] = r5
            int r3 = r3 + r4
            goto L_0x0252
        L_0x0268:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r32[r1] = r0
            return
        L_0x0271:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0278
            throw r1
        L_0x0278:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rh.n(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void p(int r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 4
            int r7 = r7 + 99
            byte[] r0 = $$a
            int r6 = r6 * 2
            int r6 = 3 - r6
            int r8 = r8 * 4
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L_0x0018
            r7 = r6
            r3 = r0
            r4 = 0
            r0 = r8
            goto L_0x0032
        L_0x0018:
            r3 = 0
        L_0x0019:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r6 = r6 + 1
            int r3 = r3 + 1
            if (r3 != r8) goto L_0x002a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L_0x002a:
            byte r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L_0x0032:
            int r6 = -r6
            int r6 = r6 + r0
            r0 = r3
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rh.p(int, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0036, code lost:
        if (r10.f13010d.a(r1, 8192) == -1) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0041, code lost:
        if (r10.f13010d.a(r1, 8192) == -1) goto L_0x0043;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long a(com.facetec.sdk.qx r11, long r12) {
        /*
            r10 = this;
            int r0 = f13007k
            int r1 = r0 + 13
            int r1 = r1 % 128
            f13008l = r1
            r1 = 1
            r2 = 0
            if (r11 == 0) goto L_0x0093
            r3 = 0
            int r5 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x0063
            boolean r1 = r10.f13009b
            if (r1 != 0) goto L_0x005b
            com.facetec.sdk.qx r1 = r10.f13011e
            long r5 = r1.f12938b
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 != 0) goto L_0x004c
            int r0 = r0 + 77
            int r3 = r0 % 128
            f13008l = r3
            int r0 = r0 % 2
            r3 = 8192(0x2000, double:4.0474E-320)
            r5 = -1
            if (r0 == 0) goto L_0x0039
            com.facetec.sdk.rq r0 = r10.f13010d
            long r0 = r0.a(r1, r3)
            int r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r0 = 5
            int r0 = r0 / r2
            if (r3 != 0) goto L_0x004c
            goto L_0x0043
        L_0x0039:
            com.facetec.sdk.rq r0 = r10.f13010d
            long r0 = r0.a(r1, r3)
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x004c
        L_0x0043:
            int r11 = f13008l
            int r11 = r11 + 3
            int r11 = r11 % 128
            f13007k = r11
            return r5
        L_0x004c:
            com.facetec.sdk.qx r0 = r10.f13011e
            long r0 = r0.f12938b
            long r12 = java.lang.Math.min(r12, r0)
            com.facetec.sdk.qx r0 = r10.f13011e
            long r11 = r0.a(r11, r12)
            return r11
        L_0x005b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "closed"
            r11.<init>(r12)
            throw r11
        L_0x0063:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            r0 = -795319587(0xffffffffd09862dd, float:-2.04529275E10)
            int r3 = android.graphics.Color.argb(r2, r2, r2, r2)
            int r4 = r0 - r3
            java.lang.String r0 = ""
            int r0 = android.text.TextUtils.getTrimmedLength(r0)
            int r0 = r0 + 3851
            char r6 = (char) r0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r5 = "\u0000\u0000\u0000\u0000"
            java.lang.String r7 = "?顢ௐ式"
            java.lang.String r8 = "豹鹖ٖ答硤뚗滛闎낦칸ｌ顈?"
            r9 = r0
            m(r4, r5, r6, r7, r8, r9)
            r0 = r0[r2]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r12 = java.lang.String.valueOf(r12)
            java.lang.String r12 = r0.concat(r12)
            r11.<init>(r12)
            throw r11
        L_0x0093:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            int r3 = android.view.KeyEvent.normalizeMetaState(r2)
            int r12 = android.view.ViewConfiguration.getLongPressTimeout()
            int r12 = r12 >> 16
            char r5 = (char) r12
            java.lang.Object[] r12 = new java.lang.Object[r1]
            java.lang.String r4 = "\u0000\u0000\u0000\u0000"
            java.lang.String r6 = "輾䤌㟝꟔"
            java.lang.String r7 = "歟ᗋ?諞될胝锻퇧꣦鎌䴥"
            r8 = r12
            m(r3, r4, r5, r6, r7, r8)
            r12 = r12[r2]
            java.lang.String r12 = (java.lang.String) r12
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rh.a(com.facetec.sdk.qx, long):long");
    }

    public final qx c() {
        int i6 = f13007k;
        qx qxVar = this.f13011e;
        f13008l = (i6 + 99) % 128;
        return qxVar;
    }

    public final void close() {
        int b9 = gd.AnonymousClass24.b();
        d(1348918199, b9, jj.c(), jc.d(), new Object[]{this}, -1348918195, fa.AnonymousClass2.c());
    }

    public final byte f() {
        long j5;
        int i6 = f13008l + 71;
        f13007k = i6 % 128;
        if (i6 % 2 == 0) {
            j5 = 0;
        } else {
            j5 = 1;
        }
        d(j5);
        byte f9 = this.f13011e.f();
        f13008l = (f13007k + 9) % 128;
        return f9;
    }

    public final int g() {
        f13007k = (f13008l + 65) % 128;
        d(4);
        int g5 = this.f13011e.g();
        int i6 = f13007k + 125;
        f13008l = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 49 / 0;
        }
        return g5;
    }

    public final short h() {
        int i6 = f13008l + 3;
        f13007k = i6 % 128;
        if (i6 % 2 != 0) {
            d(2);
            return this.f13011e.h();
        }
        d(2);
        this.f13011e.h();
        throw null;
    }

    public final byte[] i(long j5) {
        f13007k = (f13008l + 79) % 128;
        d(j5);
        byte[] i6 = this.f13011e.i(j5);
        int i9 = f13008l + 13;
        f13007k = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 31 / 0;
        }
        return i6;
    }

    public final boolean isOpen() {
        if (!this.f13009b) {
            int i6 = f13008l + 47;
            f13007k = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            return true;
        }
        int i9 = f13007k + 85;
        f13008l = i9 % 128;
        if (i9 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final int j() {
        f13008l = (f13007k + 23) % 128;
        d(4);
        int j5 = this.f13011e.j();
        int i6 = f13008l + 123;
        f13007k = i6 % 128;
        if (i6 % 2 != 0) {
            return j5;
        }
        throw null;
    }

    public final String k() {
        int i6 = f13007k + 77;
        f13008l = i6 % 128;
        if (i6 % 2 == 0) {
            String a3 = a(Long.MAX_VALUE);
            f13007k = (f13008l + 77) % 128;
            return a3;
        }
        a(Long.MAX_VALUE);
        throw null;
    }

    public final long o() {
        d(1);
        int i6 = 0;
        while (true) {
            int i9 = i6 + 1;
            Object[] objArr = {this, Long.valueOf((long) i9)};
            if (!((Boolean) d(-2039856496, iz.b(), gd.AnonymousClass24.b(), iw.b(), objArr, 2039856497, iw.b())).booleanValue()) {
                break;
            }
            byte b9 = this.f13011e.b((long) i6);
            if (b9 >= 48) {
                int i10 = f13008l + 87;
                f13007k = i10 % 128;
                if (i10 % 2 == 0) {
                    if (b9 <= 118) {
                        continue;
                        i6 = i9;
                    }
                } else if (b9 <= 57) {
                    continue;
                    i6 = i9;
                }
            }
            if (b9 >= 97) {
                int i11 = f13007k + 113;
                f13008l = i11 % 128;
                if (i11 % 2 != 0) {
                    if (b9 <= 93) {
                        continue;
                        i6 = i9;
                    }
                } else if (b9 <= 102) {
                    continue;
                    i6 = i9;
                }
            }
            if (b9 >= 65 && b9 <= 70) {
                i6 = i9;
            } else if (i6 == 0) {
                Object[] objArr2 = new Object[1];
                m(1 - (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)), "\u0000\u0000\u0000\u0000", (char) (ViewConfiguration.getJumpTapTimeout() >> 16), "ᒃ瓙쒠", "꺩퐋ꡩ蛋䧽䩟響貄﹄❷軡ブ뒂溃⦮??濶搔迦耹籔逺轌䕢㺲儀蛂뚚뱶죗首兆㌲᰿祔Ꝣモ觡?຀㰠稺峒域鲢", objArr2);
                throw new NumberFormatException(String.format((String) objArr2[0], new Object[]{Byte.valueOf(b9)}));
            }
        }
        long o5 = this.f13011e.o();
        int i12 = f13007k + 15;
        f13008l = i12 % 128;
        if (i12 % 2 == 0) {
            return o5;
        }
        throw null;
    }

    public final int read(ByteBuffer byteBuffer) {
        f13007k = (f13008l + 119) % 128;
        qx qxVar = this.f13011e;
        if (qxVar.f12938b != 0 || this.f13010d.a(qxVar, 8192) != -1) {
            return this.f13011e.read(byteBuffer);
        }
        int i6 = f13007k + 51;
        f13008l = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 57 / 0;
        }
        return -1;
    }

    public final long s() {
        Object d9;
        int i6 = f13007k + 91;
        f13008l = i6 % 128;
        if (i6 % 2 != 0) {
            int a3 = jg.a();
            d9 = d(-1635186835, a3, fj.d(), gd.AnonymousClass3.d(), new Object[]{this, (byte) 1, 1L, Long.MAX_VALUE}, 1635186838, fa.AnonymousClass2.c());
        } else {
            int a7 = jg.a();
            d9 = d(-1635186835, a7, fj.d(), gd.AnonymousClass3.d(), new Object[]{this, (byte) 0, 0L, Long.MAX_VALUE}, 1635186838, fa.AnonymousClass2.c());
        }
        return ((Long) d9).longValue();
    }

    public final String toString() {
        Object[] objArr = new Object[1];
        n((String) null, (int[]) null, 128 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), "", objArr);
        StringBuilder sb = new StringBuilder((String) objArr[0]);
        sb.append(this.f13010d);
        Object[] objArr2 = new Object[1];
        n((String) null, (int[]) null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, "", objArr2);
        sb.append((String) objArr2[0]);
        String obj = sb.toString();
        f13008l = (f13007k + 125) % 128;
        return obj;
    }

    public final qz c(long j5) {
        int i6 = f13007k + 71;
        f13008l = i6 % 128;
        if (i6 % 2 == 0) {
            d(j5);
            qz c9 = this.f13011e.c(j5);
            f13008l = (f13007k + 43) % 128;
            return c9;
        }
        d(j5);
        this.f13011e.c(j5);
        throw null;
    }

    public final boolean e(qz qzVar) {
        int i6 = qzVar.i();
        if (!this.f13009b) {
            if (i6 >= 0) {
                int i9 = f13007k + 49;
                f13008l = i9 % 128;
                if (i9 % 2 != 0) {
                    qz qzVar2 = qzVar;
                    qzVar.i();
                    throw null;
                } else if (qzVar.i() >= i6) {
                    int i10 = 0;
                    while (i10 < i6) {
                        long j5 = (long) i10;
                        Object[] objArr = {this, Long.valueOf(1 + j5)};
                        if (!((Boolean) d(-2039856496, iz.b(), gd.AnonymousClass24.b(), iw.b(), objArr, 2039856497, iw.b())).booleanValue()) {
                            f13008l = (f13007k + 15) % 128;
                            return false;
                        } else if (this.f13011e.b(j5) != qzVar.a(i10)) {
                            return false;
                        } else {
                            i10++;
                            f13008l = (f13007k + 29) % 128;
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        throw new IllegalStateException("closed");
    }

    public final void g(long j5) {
        int i6 = f13008l + 31;
        f13007k = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        } else if (!this.f13009b) {
            while (j5 > 0) {
                qx qxVar = this.f13011e;
                if (qxVar.f12938b == 0) {
                    int i9 = f13007k + 63;
                    f13008l = i9 % 128;
                    if (i9 % 2 != 0) {
                        this.f13010d.a(qxVar, 8192);
                        throw null;
                    } else if (this.f13010d.a(qxVar, 8192) == -1) {
                        throw new EOFException();
                    }
                }
                long min = Math.min(j5, this.f13011e.e());
                this.f13011e.g(min);
                j5 -= min;
            }
            int i10 = f13007k + 73;
            f13008l = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    public final short i() {
        f13007k = (f13008l + 31) % 128;
        d(2);
        short i6 = this.f13011e.i();
        f13007k = (f13008l + 113) % 128;
        return i6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:111:0x0938  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0841 A[Catch:{ all -> 0x0887, Exception -> 0x0885 }] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x088f  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x08a0 A[SYNTHETIC, Splitter:B:90:0x08a0] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object[] c(int r27, int r28) {
        /*
            r1 = r27
            r2 = r28
            java.lang.String r3 = ""
            int r0 = f13007k
            r4 = r0 | 13
            r5 = 1
            int r4 = r4 << r5
            r0 = r0 ^ 13
            int r4 = r4 - r0
            int r4 = r4 % 128
            f13008l = r4
            r7 = 2
            r8 = 0
            r9 = 0
            int r10 = android.view.MotionEvent.axisFromString(r3)     // Catch:{ Exception -> 0x031d }
            int r10 = -r10
            int r10 = ~r10     // Catch:{ Exception -> 0x031d }
            r11 = 1977510609(0x75de6ad1, float:5.6389472E32)
            int r12 = r11 - r10
            java.lang.String r13 = "\u0000\u0000\u0000\u0000"
            int r10 = android.os.Process.getGidForName(r3)     // Catch:{ Exception -> 0x031d }
            int r10 = -r10
            r11 = 46367(0xb51f, float:6.4974E-41)
            r14 = r10 & r11
            r10 = r10 | r11
            int r14 = r14 + r10
            char r14 = (char) r14     // Catch:{ Exception -> 0x031d }
            java.lang.String r15 = "팄?⁵ࢵ"
            java.lang.String r16 = "賫⒗䩗켥⵴䐔垥ꖵ弈랡ᣛ㲖낇䕓厓捸皻⅛"
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x031d }
            r17 = r10
            m(r12, r13, r14, r15, r16, r17)     // Catch:{ Exception -> 0x031d }
            r10 = r10[r9]     // Catch:{ Exception -> 0x031d }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ Exception -> 0x031d }
            int r11 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ Exception -> 0x031d }
            int r11 = r11 >> 16
            int r12 = r11 * -55
            r13 = r12 | -6985(0xffffffffffffe4b7, float:NaN)
            int r13 = r13 << r5
            r12 = r12 ^ -6985(0xffffffffffffe4b7, float:NaN)
            int r13 = r13 - r12
            r12 = r11 ^ r1
            r14 = r11 & r1
            r12 = r12 | r14
            int r12 = ~r12     // Catch:{ Exception -> 0x031d }
            r12 = r12 | 127(0x7f, float:1.78E-43)
            int r12 = r12 * 56
            int r12 = r12 + r13
            r13 = r11 ^ 127(0x7f, float:1.78E-43)
            r14 = r11 & 127(0x7f, float:1.78E-43)
            r13 = r13 | r14
            int r13 = ~r13     // Catch:{ Exception -> 0x031d }
            int r13 = r13 * -56
            int r13 = -r13
            int r13 = -r13
            int r13 = ~r13     // Catch:{ Exception -> 0x031d }
            int r12 = r12 - r13
            int r12 = r12 - r5
            int r13 = ~r1     // Catch:{ Exception -> 0x031d }
            r14 = r13 | 127(0x7f, float:1.78E-43)
            int r14 = ~r14     // Catch:{ Exception -> 0x031d }
            r11 = r11 | r14
            int r11 = r11 * 56
            int r11 = ~r11     // Catch:{ Exception -> 0x031d }
            int r12 = r12 - r11
            int r12 = r12 - r5
            java.lang.String r11 = ""
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x031d }
            n(r8, r8, r12, r11, r14)     // Catch:{ Exception -> 0x031d }
            r11 = r14[r9]     // Catch:{ Exception -> 0x031d }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x031d }
            java.lang.String[] r10 = new java.lang.String[]{r10, r11}     // Catch:{ Exception -> 0x031d }
            r11 = 0
        L_0x007f:
            if (r11 >= r7) goto L_0x027d
            r12 = r10[r11]     // Catch:{ Exception -> 0x031d }
            r14 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r3, r14)     // Catch:{ Exception -> 0x031d }
            int r15 = com.facetec.sdk.gd.AnonymousClass3.d()     // Catch:{ Exception -> 0x031d }
            int r0 = r14 * -495
            r4 = r0 ^ -495(0xfffffffffffffe11, float:NaN)
            r0 = r0 & -495(0xfffffffffffffe11, float:NaN)
            int r0 = r0 << r5
            int r4 = r4 + r0
            int r0 = ~r14     // Catch:{ Exception -> 0x031d }
            r18 = r0 ^ -2
            r19 = r0 & -2
            r7 = r18 | r19
            int r7 = ~r7     // Catch:{ Exception -> 0x031d }
            int r6 = ~r14     // Catch:{ Exception -> 0x031d }
            r6 = r6 | r15
            int r6 = ~r6     // Catch:{ Exception -> 0x031d }
            r19 = r7 ^ r6
            r6 = r6 & r7
            r6 = r19 | r6
            int r6 = r6 * 992
            int r6 = r6 + r4
            r4 = r0 ^ -2
            r7 = r0 & -2
            r4 = r4 | r7
            int r4 = ~r4     // Catch:{ Exception -> 0x031d }
            r7 = r0 ^ r15
            r0 = r0 & r15
            r0 = r0 | r7
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r7 = r4 ^ r0
            r0 = r0 & r4
            r0 = r0 | r7
            int r4 = ~r15     // Catch:{ Exception -> 0x031d }
            r7 = r4 ^ r14
            r4 = r4 & r14
            r4 = r4 | r7
            r7 = r4 ^ 1
            r4 = r4 & r5
            r4 = r4 | r7
            int r4 = ~r4     // Catch:{ Exception -> 0x031d }
            r7 = r0 ^ r4
            r0 = r0 & r4
            r0 = r0 | r7
            int r0 = r0 * -496
            int r0 = -r0
            int r0 = -r0
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            int r6 = r6 - r0
            int r6 = r6 - r5
            r0 = r15 ^ 1
            r4 = r15 & 1
            r0 = r0 | r4
            int r0 = r0 * 496
            r4 = r6 | r0
            int r4 = r4 << r5
            r0 = r0 ^ r6
            int r20 = r4 - r0
            java.lang.String r21 = "\u0000\u0000\u0000\u0000"
            r6 = 0
            int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r6)     // Catch:{ Exception -> 0x031d }
            int r4 = r0 * 85
            r6 = 5348965(0x519e65, float:7.495496E-39)
            r7 = r4 & r6
            r4 = r4 | r6
            int r7 = r7 + r4
            int r4 = ~r0     // Catch:{ Exception -> 0x031d }
            r6 = -62930(0xffffffffffff0a2e, float:NaN)
            r14 = r4 | r6
            int r14 = ~r14     // Catch:{ Exception -> 0x031d }
            r15 = r4 ^ r13
            r4 = r4 & r13
            r4 = r4 | r15
            int r4 = ~r4     // Catch:{ Exception -> 0x031d }
            r15 = r14 ^ r4
            r4 = r4 & r14
            r4 = r4 | r15
            r14 = r6 ^ r13
            r15 = r6 & r13
            r14 = r14 | r15
            int r14 = ~r14     // Catch:{ Exception -> 0x031d }
            r4 = r4 | r14
            r14 = 62929(0xf5d1, float:8.8182E-41)
            r15 = r0 | r14
            r19 = r15 ^ r1
            r15 = r15 & r1
            r15 = r19 | r15
            int r15 = ~r15     // Catch:{ Exception -> 0x031d }
            r19 = r4 ^ r15
            r4 = r4 & r15
            r4 = r19 | r4
            int r4 = r4 * -84
            r15 = r7 & r4
            r4 = r4 | r7
            int r15 = r15 + r4
            r4 = r6 ^ r1
            r6 = r6 & r1
            r4 = r4 | r6
            int r4 = ~r4     // Catch:{ Exception -> 0x031d }
            r6 = r0 ^ r4
            r4 = r4 & r0
            r4 = r4 | r6
            r6 = r13 ^ r14
            r7 = r13 & r14
            r6 = r6 | r7
            int r6 = ~r6     // Catch:{ Exception -> 0x031d }
            r7 = r4 ^ r6
            r4 = r4 & r6
            r4 = r4 | r7
            int r4 = r4 * -84
            int r4 = -r4
            int r4 = -r4
            r6 = r15 | r4
            int r6 = r6 << r5
            r4 = r4 ^ r15
            int r6 = r6 - r4
            r4 = r13 | r14
            int r4 = ~r4     // Catch:{ Exception -> 0x031d }
            r7 = r0 ^ r14
            r0 = r0 & r14
            r0 = r0 | r7
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r0 = r0 | r4
            int r0 = r0 * 84
            int r0 = -r0
            int r0 = -r0
            r4 = r6 | r0
            int r4 = r4 << r5
            r0 = r0 ^ r6
            int r4 = r4 - r0
            char r0 = (char) r4     // Catch:{ Exception -> 0x031d }
            java.lang.String r23 = "ꔭ艹텘揵"
            java.lang.String r24 = "焜诮맅߄㒵勫ᆍ嫔?턝ᬽ绍希৔"
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x031d }
            r22 = r0
            r25 = r4
            m(r20, r21, r22, r23, r24, r25)     // Catch:{ Exception -> 0x031d }
            r0 = r4[r9]     // Catch:{ Exception -> 0x031d }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x031d }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x031d }
            java.lang.Class[] r4 = new java.lang.Class[r9]     // Catch:{ Exception -> 0x031d }
            java.lang.reflect.Method r4 = r0.getMethod(r12, r4)     // Catch:{ Exception -> 0x031d }
            java.lang.Object r0 = r4.invoke(r0, r8)     // Catch:{ Exception -> 0x031d }
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Exception -> 0x031d }
            boolean r0 = r0.booleanValue()     // Catch:{ Exception -> 0x031d }
            if (r0 == 0) goto L_0x0278
            int r0 = f13008l
            r4 = r0 & 85
            r0 = r0 | 85
            int r4 = r4 + r0
            int r4 = r4 % 128
            f13007k = r4
            r0 = r1 & -2
            r4 = r13 & 1
            r0 = r0 | r4
            r4 = 4
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x031d }
            int[] r4 = new int[r5]     // Catch:{ Exception -> 0x031d }
            r6[r9] = r4     // Catch:{ Exception -> 0x031d }
            int[] r4 = new int[r5]     // Catch:{ Exception -> 0x031d }
            r7 = 2
            r6[r7] = r4     // Catch:{ Exception -> 0x031d }
            int[] r7 = new int[r5]     // Catch:{ Exception -> 0x031d }
            r10 = 3
            r6[r10] = r7     // Catch:{ Exception -> 0x031d }
            int[] r7 = (int[]) r7     // Catch:{ Exception -> 0x031d }
            r7[r9] = r1     // Catch:{ Exception -> 0x031d }
            int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x031d }
            r4[r9] = r0     // Catch:{ Exception -> 0x031d }
            r6[r5] = r8     // Catch:{ Exception -> 0x031d }
            long r10 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x031d }
            int r0 = (int) r10     // Catch:{ Exception -> 0x031d }
            r4 = 941822060(0x3823106c, float:3.8877522E-5)
            r7 = r0 | r4
            int r7 = ~r7     // Catch:{ Exception -> 0x031d }
            int r7 = r7 * 216
            r10 = -11062947(0xffffffffff57315d, float:-2.8604033E38)
            int r7 = r7 + r10
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r10 = -8416770(0xffffffffff7f91fe, float:-3.3971117E38)
            r10 = r10 | r0
            int r10 = r10 * -216
            int r10 = r10 + r7
            r0 = r0 | r4
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r4 = 411266665(0x18836e69, float:3.3974192E-24)
            r0 = r0 | r4
            int r0 = r0 * 216
            int r0 = r0 + r10
            int r4 = r0 * -344
            r7 = -5504(0xffffffffffffea80, float:NaN)
            r10 = r7 & r4
            r4 = r4 | r7
            int r10 = r10 + r4
            int r4 = ~r0     // Catch:{ Exception -> 0x031d }
            r7 = -17
            r11 = r7 | r4
            int r11 = ~r11     // Catch:{ Exception -> 0x031d }
            r12 = r7 ^ r1
            r14 = r7 & r1
            r7 = r12 | r14
            int r7 = ~r7     // Catch:{ Exception -> 0x031d }
            r12 = r11 ^ r7
            r7 = r7 & r11
            r7 = r7 | r12
            int r7 = r7 * 345
            int r7 = -r7
            int r7 = -r7
            r11 = r10 ^ r7
            r7 = r7 & r10
            int r7 = r7 << r5
            int r11 = r11 + r7
            r7 = -17
            r10 = r7 ^ r13
            r12 = r7 & r13
            r7 = r10 | r12
            int r7 = ~r7     // Catch:{ Exception -> 0x031d }
            r10 = r4 ^ 16
            r4 = r4 & 16
            r4 = r4 | r10
            int r4 = ~r4     // Catch:{ Exception -> 0x031d }
            r10 = r7 ^ r4
            r4 = r4 & r7
            r4 = r4 | r10
            int r4 = r4 * 345
            r7 = r11 & r4
            r4 = r4 | r11
            int r7 = r7 + r4
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r4 = -17
            r10 = r4 ^ r0
            r0 = r0 & r4
            r0 = r0 | r10
            r4 = r0 ^ r1
            r0 = r0 & r1
            r0 = r0 | r4
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            int r0 = r0 * 345
            int r0 = -r0
            int r0 = -r0
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            int r7 = r7 - r0
            int r7 = r7 - r5
            int r0 = com.facetec.sdk.gd.AnonymousClass24.b()     // Catch:{ Exception -> 0x031d }
            int r4 = r7 * 55
            int r10 = r2 * -107
            r11 = r4 | r10
            int r11 = r11 << r5
            r4 = r4 ^ r10
            int r11 = r11 - r4
            int r4 = ~r7     // Catch:{ Exception -> 0x031d }
            r10 = r4 ^ r2
            r12 = r4 & r2
            r10 = r10 | r12
            int r10 = ~r10     // Catch:{ Exception -> 0x031d }
            int r12 = ~r0     // Catch:{ Exception -> 0x031d }
            r13 = r12 ^ r2
            r12 = r12 & r2
            r12 = r12 | r13
            int r12 = ~r12     // Catch:{ Exception -> 0x031d }
            r13 = r10 ^ r12
            r10 = r10 & r12
            r10 = r10 | r13
            int r10 = r10 * -108
            int r10 = r10 + r11
            r11 = r4 ^ r0
            r4 = r4 & r0
            r4 = r4 | r11
            int r4 = ~r4     // Catch:{ Exception -> 0x031d }
            int r11 = ~r2     // Catch:{ Exception -> 0x031d }
            r12 = r11 ^ r7
            r11 = r11 & r7
            r11 = r11 | r12
            int r12 = ~r11     // Catch:{ Exception -> 0x031d }
            r13 = r4 ^ r12
            r4 = r4 & r12
            r4 = r4 | r13
            int r12 = ~r0     // Catch:{ Exception -> 0x031d }
            r7 = r7 | r12
            int r7 = ~r7     // Catch:{ Exception -> 0x031d }
            r12 = r4 ^ r7
            r4 = r4 & r7
            r4 = r4 | r12
            int r4 = r4 * 54
            r7 = r10 ^ r4
            r4 = r4 & r10
            int r4 = r4 << r5
            int r7 = r7 + r4
            int r4 = ~r11     // Catch:{ Exception -> 0x031d }
            r10 = r0 ^ r4
            r0 = r0 & r4
            r0 = r0 | r10
            int r0 = r0 * 54
            int r0 = r0 + r7
            int r4 = r0 << 13
            int r7 = ~r4     // Catch:{ Exception -> 0x031d }
            r7 = r7 & r0
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r0 = r0 & r4
            r0 = r0 | r7
            int r4 = r0 >>> 17
            int r7 = ~r4     // Catch:{ Exception -> 0x031d }
            r7 = r7 & r0
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r0 = r0 & r4
            r0 = r0 | r7
            int r4 = r0 << 5
            int r7 = ~r4     // Catch:{ Exception -> 0x031d }
            r7 = r7 & r0
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r0 = r0 & r4
            r0 = r0 | r7
            r4 = r6[r9]     // Catch:{ Exception -> 0x031d }
            int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x031d }
            r4[r9] = r0     // Catch:{ Exception -> 0x031d }
            int r0 = f13007k
            r4 = r0 | 79
            int r4 = r4 << r5
            r0 = r0 ^ 79
            int r4 = r4 - r0
            int r4 = r4 % 128
            f13008l = r4
        L_0x0275:
            r4 = 2
            goto L_0x03ee
        L_0x0278:
            int r11 = r11 + 1
            r7 = 2
            goto L_0x007f
        L_0x027d:
            r4 = 4
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x031d }
            int[] r0 = new int[r5]     // Catch:{ Exception -> 0x031d }
            r6[r9] = r0     // Catch:{ Exception -> 0x031d }
            int[] r0 = new int[r5]     // Catch:{ Exception -> 0x031d }
            r4 = 2
            r6[r4] = r0     // Catch:{ Exception -> 0x031d }
            int[] r4 = new int[r5]     // Catch:{ Exception -> 0x031d }
            r7 = 3
            r6[r7] = r4     // Catch:{ Exception -> 0x031d }
            int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x031d }
            r4[r9] = r1     // Catch:{ Exception -> 0x031d }
            int[] r0 = (int[]) r0     // Catch:{ Exception -> 0x031d }
            r0[r9] = r1     // Catch:{ Exception -> 0x031d }
            r6[r5] = r8     // Catch:{ Exception -> 0x031d }
            long r10 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x031d }
            int r0 = (int) r10     // Catch:{ Exception -> 0x031d }
            int r4 = ~r0     // Catch:{ Exception -> 0x031d }
            r7 = 991127826(0x3b136912, float:0.0022493047)
            r7 = r7 | r4
            int r7 = ~r7     // Catch:{ Exception -> 0x031d }
            r10 = 75502785(0x48014c1, float:3.0111715E-36)
            r7 = r7 | r10
            int r7 = r7 * -1188
            r11 = 970679747(0x39db65c3, float:4.1846753E-4)
            int r7 = r7 + r11
            r11 = -991127827(0xffffffffc4ec96ed, float:-1892.7164)
            r0 = r0 | r11
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r0 = r0 | r10
            r10 = 361960899(0x159315c3, float:5.940716E-26)
            r10 = r10 | r4
            int r10 = ~r10     // Catch:{ Exception -> 0x031d }
            r0 = r0 | r10
            int r0 = r0 * 594
            int r0 = r0 + r7
            r4 = r4 | r11
            int r4 = ~r4     // Catch:{ Exception -> 0x031d }
            r7 = 704669712(0x2a006810, float:1.1404788E-13)
            r4 = r4 | r7
            r4 = r4 | r10
            int r4 = r4 * 594
            int r4 = r4 + r0
            int r0 = com.facetec.sdk.fa.AnonymousClass2.c()     // Catch:{ Exception -> 0x031d }
            int r7 = r4 * -947
            int r10 = r2 * 949
            int r10 = -r10
            int r10 = -r10
            r11 = r7 & r10
            r7 = r7 | r10
            int r11 = r11 + r7
            int r7 = ~r4     // Catch:{ Exception -> 0x031d }
            int r10 = ~r2     // Catch:{ Exception -> 0x031d }
            r12 = r10 ^ r0
            r13 = r10 & r0
            r12 = r12 | r13
            int r12 = ~r12     // Catch:{ Exception -> 0x031d }
            r13 = r7 ^ r12
            r12 = r12 & r7
            r12 = r12 | r13
            int r12 = r12 * -948
            int r12 = -r12
            int r12 = -r12
            int r12 = ~r12     // Catch:{ Exception -> 0x031d }
            int r11 = r11 - r12
            int r11 = r11 - r5
            r12 = r7 ^ r10
            r7 = r7 & r10
            r7 = r7 | r12
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r10 = r7 ^ r0
            r0 = r0 & r7
            r0 = r0 | r10
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            int r0 = r0 * -948
            r7 = r11 | r0
            int r7 = r7 << r5
            r0 = r0 ^ r11
            int r7 = r7 - r0
            int r0 = ~r2     // Catch:{ Exception -> 0x031d }
            r10 = r4 ^ r0
            r0 = r0 & r4
            r0 = r0 | r10
            int r0 = r0 * 948
            int r0 = r0 + r7
            int r4 = r0 << 13
            int r7 = ~r4     // Catch:{ Exception -> 0x031d }
            r7 = r7 & r0
            int r0 = ~r0     // Catch:{ Exception -> 0x031d }
            r0 = r0 & r4
            r0 = r0 | r7
            int r4 = r0 >>> 17
            r7 = r0 & r4
            int r7 = ~r7     // Catch:{ Exception -> 0x031d }
            r0 = r0 | r4
            r0 = r0 & r7
            int r4 = r0 << 5
            r7 = r0 & r4
            int r7 = ~r7     // Catch:{ Exception -> 0x031d }
            r0 = r0 | r4
            r0 = r0 & r7
            r4 = r6[r9]     // Catch:{ Exception -> 0x031d }
            int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x031d }
            r4[r9] = r0     // Catch:{ Exception -> 0x031d }
            goto L_0x0275
        L_0x031d:
            r0 = r1 & 2
            int r0 = ~r0
            r4 = r1 | 2
            r0 = r0 & r4
            r4 = 4
            java.lang.Object[] r6 = new java.lang.Object[r4]
            int[] r4 = new int[r5]
            r6[r9] = r4
            int[] r4 = new int[r5]
            r7 = 2
            r6[r7] = r4
            int[] r7 = new int[r5]
            r10 = 3
            r6[r10] = r7
            int[] r7 = (int[]) r7
            r7[r9] = r1
            int[] r4 = (int[]) r4
            r4[r9] = r0
            r6[r5] = r8
            r0 = -82797685(0xfffffffffb109b8b, float:-7.508455E35)
            r0 = r0 | r1
            int r0 = ~r0
            r4 = 71853076(0x4486414, float:2.355584E-36)
            r0 = r0 | r4
            int r0 = r0 * -283
            r4 = 212672753(0xcad20f1, float:2.6674696E-31)
            int r0 = r0 + r4
            r4 = -10944609(0xffffffffff58ff9f, float:-2.884405E38)
            r4 = r4 | r1
            int r4 = ~r4
            int r4 = r4 * 283
            int r4 = r4 + r0
            int r0 = com.facetec.sdk.fj.d()
            int r7 = r4 * 591
            r10 = -9424(0xffffffffffffdb30, float:NaN)
            r11 = r10 ^ r7
            r7 = r7 & r10
            int r7 = r7 << r5
            int r11 = r11 + r7
            int r7 = ~r4
            int r10 = ~r0
            r12 = r7 | r10
            int r12 = ~r12
            int r13 = ~r4
            r14 = r13 ^ 16
            r15 = r13 & 16
            r14 = r14 | r15
            int r14 = ~r14
            r15 = r12 ^ r14
            r12 = r12 & r14
            r12 = r12 | r15
            r14 = r10 ^ 16
            r15 = r10 & 16
            r14 = r14 | r15
            int r14 = ~r14
            r15 = r12 ^ r14
            r12 = r12 & r14
            r12 = r12 | r15
            r14 = -17
            r15 = r14 ^ r4
            r19 = r14 & r4
            r14 = r15 | r19
            r15 = r14 ^ r0
            r14 = r14 & r0
            r14 = r14 | r15
            int r14 = ~r14
            r15 = r12 ^ r14
            r12 = r12 & r14
            r12 = r12 | r15
            int r12 = r12 * 590
            int r12 = -r12
            int r12 = -r12
            r14 = r11 & r12
            r11 = r11 | r12
            int r14 = r14 + r11
            r11 = r13 ^ r10
            r12 = r13 & r10
            r11 = r11 | r12
            int r11 = ~r11
            r7 = r7 | 16
            int r7 = ~r7
            r12 = r11 ^ r7
            r7 = r7 & r11
            r7 = r7 | r12
            int r0 = ~r0
            r11 = r0 ^ 16
            r0 = r0 & 16
            r0 = r0 | r11
            int r0 = ~r0
            r11 = r7 ^ r0
            r0 = r0 & r7
            r0 = r0 | r11
            int r0 = r0 * -1180
            int r0 = -r0
            int r0 = -r0
            r7 = r14 ^ r0
            r0 = r0 & r14
            int r0 = r0 << r5
            int r7 = r7 + r0
            r0 = -17
            r11 = r0 | r10
            int r0 = ~r11
            r11 = r10 ^ r4
            r4 = r4 & r10
            r4 = r4 | r11
            int r4 = ~r4
            r10 = r0 ^ r4
            r0 = r0 & r4
            r0 = r0 | r10
            int r0 = r0 * 590
            r4 = r7 ^ r0
            r0 = r0 & r7
            int r0 = r0 << r5
            int r4 = r4 + r0
            int r0 = -r4
            int r0 = -r0
            r4 = r2 & r0
            r0 = r0 | r2
            int r4 = r4 + r0
            int r0 = r4 << 13
            int r7 = ~r0
            r7 = r7 & r4
            int r4 = ~r4
            r0 = r0 & r4
            r0 = r0 | r7
            int r4 = r0 >>> 17
            r7 = r0 & r4
            int r7 = ~r7
            r0 = r0 | r4
            r0 = r0 & r7
            int r4 = r0 << 5
            r7 = r0 & r4
            int r7 = ~r7
            r0 = r0 | r4
            r0 = r0 & r7
            r4 = r6[r9]
            int[] r4 = (int[]) r4
            r4[r9] = r0
            goto L_0x0275
        L_0x03ee:
            r0 = r6[r4]
            int[] r0 = (int[]) r0
            r0 = r0[r9]
            if (r1 == r0) goto L_0x0408
            int r0 = f13007k
            r1 = r0 | 105(0x69, float:1.47E-43)
            int r1 = r1 << r5
            r0 = r0 ^ 105(0x69, float:1.47E-43)
            int r1 = r1 - r0
            int r0 = r1 % 128
            f13008l = r0
            r2 = 2
            int r1 = r1 % r2
            if (r1 != 0) goto L_0x0407
            return r6
        L_0x0407:
            throw r8
        L_0x0408:
            r0 = 784632420(0x2ec48a64, float:8.937631E-11)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x044f }
            r4 = 0
            if (r0 != 0) goto L_0x0452
            int r0 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x044f }
            int r0 = r0 >> 16
            int r20 = r0 + 24
            int r0 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x044f }
            int r0 = r0 + 20
            int r0 = r0 >> 6
            r6 = 44502(0xadd6, float:6.236E-41)
            int r0 = r0 + r6
            char r0 = (char) r0     // Catch:{ all -> 0x044f }
            float r6 = android.graphics.PointF.length(r4, r4)     // Catch:{ all -> 0x044f }
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            int r6 = 1662 - r6
            byte r7 = (byte) r9     // Catch:{ all -> 0x044f }
            byte r10 = (byte) r7     // Catch:{ all -> 0x044f }
            byte r11 = (byte) r10     // Catch:{ all -> 0x044f }
            java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x044f }
            p(r7, r10, r11, r12)     // Catch:{ all -> 0x044f }
            r7 = r12[r9]     // Catch:{ all -> 0x044f }
            r25 = r7
            java.lang.String r25 = (java.lang.String) r25     // Catch:{ all -> 0x044f }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x044f }
            r23 = -27275702(0xfffffffffe5fce4a, float:-7.437224E37)
            r24 = 0
            r21 = r0
            r22 = r6
            r26 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x044f }
            goto L_0x0452
        L_0x044f:
            r0 = move-exception
            goto L_0x0a60
        L_0x0452:
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x044f }
            java.lang.Object r0 = r0.invoke(r8, r8)     // Catch:{ all -> 0x044f }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x044f }
            long r6 = r0.longValue()     // Catch:{ all -> 0x044f }
            r0 = -789222545(0xffffffffd0f56b6f, float:-3.29396695E10)
            long r10 = (long) r0
            r0 = 483(0x1e3, float:6.77E-43)
            long r12 = (long) r0
            long r12 = r12 * r10
            r0 = 242(0xf2, float:3.39E-43)
            long r14 = (long) r0
            long r14 = r14 * r6
            long r14 = r14 + r12
            r0 = -241(0xffffffffffffff0f, float:NaN)
            long r12 = (long) r0
            r0 = -1
            long r8 = (long) r0
            long r21 = r10 ^ r8
            long r23 = r6 ^ r8
            long r25 = r21 | r23
            long r25 = r25 ^ r8
            long r4 = (long) r1
            long r4 = r4 ^ r8
            long r4 = r21 | r4
            long r21 = r4 ^ r8
            long r21 = r25 | r21
            long r12 = r12 * r21
            long r12 = r12 + r14
            r0 = -482(0xfffffffffffffe1e, float:NaN)
            long r14 = (long) r0
            long r21 = r10 | r6
            long r14 = r14 * r21
            long r14 = r14 + r12
            r0 = 241(0xf1, float:3.38E-43)
            long r12 = (long) r0
            long r10 = r23 | r10
            long r10 = r10 ^ r8
            long r4 = r4 | r6
            long r4 = r4 ^ r8
            long r4 = r4 | r10
            long r12 = r12 * r4
            long r12 = r12 + r14
            r0 = -462652122(0xffffffffe46c7d26, float:-1.7449798E22)
            long r4 = (long) r0
            long r12 = r12 + r4
            r0 = 32
            long r4 = r12 >> r0
            int r0 = (int) r4
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            long r4 = r4.freeMemory()
            int r5 = (int) r4
            int r4 = ~r5
            r6 = 1370825112(0x51b52198, float:9.7244086E10)
            r6 = r6 | r4
            int r6 = ~r6
            r7 = -1505077693(0xffffffffa64a5643, float:-7.0199735E-16)
            r6 = r6 | r7
            r7 = -1352663193(0xffffffffaf5fff67, float:-2.0372469E-10)
            r5 = r5 | r7
            int r5 = ~r5
            r6 = r6 | r5
            int r6 = r6 * -502
            r7 = 1802468620(0x6b6f7d0c, float:2.8952379E26)
            int r6 = r6 + r7
            r7 = -134252581(0xfffffffff7ff77db, float:-1.0363021E34)
            r4 = r4 | r7
            int r4 = ~r4
            r4 = r4 | r5
            int r4 = r4 * 502
            int r4 = r4 + r6
            r0 = r0 & r4
            int r4 = (int) r12
            int r5 = ~r1
            r6 = 28541133(0x1b380cd, float:6.5939035E-38)
            r7 = r5 | r6
            int r7 = ~r7
            r8 = 1447843378(0x564c5632, float:5.6167645E13)
            r7 = r7 | r8
            int r7 = r7 * -160
            r8 = -1982133899(0xffffffff89db0975, float:-5.2731226E-33)
            int r7 = r7 + r8
            r8 = 1465767543(0x575dd677, float:2.43913189E14)
            r8 = r8 | r5
            int r8 = ~r8
            r6 = r6 | r8
            int r6 = r6 * 160
            int r6 = r6 + r7
            r4 = r4 & r6
            r6 = r0 ^ r4
            r0 = r0 & r4
            r0 = r0 | r6
            r4 = 1
            if (r0 != r4) goto L_0x05e8
            int r0 = f13008l
            int r0 = r0 + 45
            int r0 = r0 % 128
            f13007k = r0
            r0 = r1 ^ 10
            r6 = 4
            java.lang.Object[] r7 = new java.lang.Object[r6]
            int[] r6 = new int[r4]
            r8 = 0
            r7[r8] = r6
            int[] r6 = new int[r4]
            r9 = 2
            r7[r9] = r6
            int[] r9 = new int[r4]
            r10 = 3
            r7[r10] = r9
            int[] r9 = (int[]) r9
            r9[r8] = r1
            int[] r6 = (int[]) r6
            r6[r8] = r0
            r6 = 0
            r7[r4] = r6
            long r8 = android.os.Process.getElapsedCpuTime()
            int r0 = (int) r8
            r4 = 730067106(0x2b83f0a2, float:9.374899E-13)
            r6 = r0 | r4
            int r6 = ~r6
            r8 = -623021620(0xffffffffdadd71cc, float:-3.11655454E16)
            r6 = r6 | r8
            int r6 = r6 * -668
            r9 = 1374397521(0x51eba451, float:1.26509261E11)
            int r6 = r6 + r9
            r8 = r8 | r0
            int r8 = ~r8
            r4 = r4 | r8
            int r4 = r4 * 1336
            int r4 = r4 + r6
            r6 = -69209618(0xfffffffffbdff1ee, float:-2.3255782E36)
            r0 = r0 | r6
            int r0 = r0 * 668
            int r0 = r0 + r4
            int r4 = r0 * -958
            r6 = -15328(0xffffffffffffc420, float:NaN)
            r8 = r6 & r4
            r4 = r4 | r6
            int r8 = r8 + r4
            int r4 = ~r0
            r4 = r4 | r5
            int r4 = ~r4
            r6 = -17
            r9 = r6 | r1
            int r6 = ~r9
            r4 = r4 | r6
            r6 = r5 | 16
            int r6 = ~r6
            r9 = r4 ^ r6
            r4 = r4 & r6
            r4 = r4 | r9
            int r4 = r4 * 959
            int r4 = -r4
            int r4 = -r4
            r6 = r8 & r4
            r4 = r4 | r8
            int r6 = r6 + r4
            r4 = r0 ^ 16
            r8 = r0 & 16
            r4 = r4 | r8
            int r4 = ~r4
            int r4 = r4 * -959
            int r4 = -r4
            int r4 = -r4
            int r4 = ~r4
            int r6 = r6 - r4
            r4 = 1
            int r6 = r6 - r4
            r4 = -17
            r4 = r4 | r5
            int r4 = ~r4
            int r0 = ~r0
            r8 = r0 ^ r1
            r0 = r0 & r1
            r0 = r0 | r8
            int r0 = ~r0
            r8 = r4 ^ r0
            r0 = r0 & r4
            r0 = r0 | r8
            r4 = r1 ^ 16
            r8 = r1 & 16
            r4 = r4 | r8
            int r4 = ~r4
            r8 = r0 ^ r4
            r0 = r0 & r4
            r0 = r0 | r8
            int r0 = r0 * 959
            int r0 = -r0
            int r0 = -r0
            int r0 = ~r0
            int r6 = r6 - r0
            r4 = 1
            int r6 = r6 - r4
            int r0 = com.facetec.sdk.fa.AnonymousClass2.c()
            int r8 = r6 * 236
            int r9 = r2 * 471
            int r9 = ~r9
            int r8 = r8 - r9
            int r8 = r8 - r4
            int r4 = ~r6
            int r9 = ~r0
            r10 = r4 ^ r9
            r9 = r9 & r4
            r9 = r9 | r10
            int r9 = ~r9
            r10 = r2 ^ r9
            r9 = r9 & r2
            r9 = r9 | r10
            int r9 = r9 * -235
            int r9 = r9 + r8
            int r8 = ~r6
            r10 = r8 ^ r0
            r8 = r8 & r0
            r8 = r8 | r10
            int r8 = ~r8
            r8 = r8 | r2
            int r8 = r8 * -470
            int r8 = -r8
            int r8 = -r8
            r10 = r9 & r8
            r8 = r8 | r9
            int r10 = r10 + r8
            int r8 = ~r2
            r9 = r8 ^ r6
            r6 = r6 & r8
            r6 = r6 | r9
            int r6 = ~r6
            r8 = r4 ^ r2
            r4 = r4 & r2
            r4 = r4 | r8
            r8 = r4 ^ r0
            r0 = r0 & r4
            r0 = r0 | r8
            int r0 = ~r0
            r4 = r6 ^ r0
            r0 = r0 & r6
            r0 = r0 | r4
            int r0 = r0 * 235
            r4 = r10 ^ r0
            r0 = r0 & r10
            r6 = 1
            int r0 = r0 << r6
            int r4 = r4 + r0
            int r0 = r4 << 13
            r6 = r4 & r0
            int r6 = ~r6
            r0 = r0 | r4
            r0 = r0 & r6
            int r4 = r0 >>> 17
            int r6 = ~r4
            r6 = r6 & r0
            int r0 = ~r0
            r0 = r0 & r4
            r0 = r0 | r6
            int r4 = r0 << 5
            int r6 = ~r4
            r6 = r6 & r0
            int r0 = ~r0
            r0 = r0 & r4
            r0 = r0 | r6
            r4 = 0
            r6 = r7[r4]
            int[] r6 = (int[]) r6
            r6[r4] = r0
        L_0x05e5:
            r6 = 2
            goto L_0x0681
        L_0x05e8:
            r4 = 0
            r6 = 4
            java.lang.Object[] r7 = new java.lang.Object[r6]
            r6 = 1
            int[] r0 = new int[r6]
            r7[r4] = r0
            int[] r0 = new int[r6]
            r8 = 2
            r7[r8] = r0
            int[] r8 = new int[r6]
            r9 = 3
            r7[r9] = r8
            int[] r8 = (int[]) r8
            r8[r4] = r1
            int[] r0 = (int[]) r0
            r0[r4] = r1
            r4 = 0
            r7[r6] = r4
            long r8 = android.os.SystemClock.uptimeMillis()
            int r0 = (int) r8
            r4 = -532822302(0xffffffffe03dc6e2, float:-5.4699463E19)
            r4 = r4 | r0
            int r4 = ~r4
            r6 = 281018648(0x10c00118, float:7.573233E-29)
            r4 = r4 | r6
            int r4 = r4 * 576
            r6 = -636936299(0xffffffffda091f95, float:-9.6491992E15)
            int r4 = r4 + r6
            int r0 = ~r0
            r6 = -251803654(0xfffffffff0fdc7fa, float:-6.283317E29)
            r0 = r0 | r6
            int r0 = ~r0
            r6 = 539247776(0x202444a0, float:1.3914046E-19)
            r0 = r0 | r6
            r6 = 576(0x240, float:8.07E-43)
            r8 = -1342016000(0xffffffffb0027600, float:-4.746141E-10)
            int r0 = android.support.v4.media.session.h.k(r0, r6, r4, r8)
            int r4 = r0 * 832
            int r4 = -r4
            int r4 = -r4
            int r6 = ~r0
            int r8 = ~r1
            r9 = r6 ^ r8
            r6 = r6 & r8
            r6 = r6 | r9
            int r6 = ~r6
            r8 = r0 ^ r1
            r9 = r0 & r1
            r8 = r8 | r9
            int r8 = ~r8
            r6 = r6 | r8
            int r6 = r6 * -831
            int r6 = -r6
            int r6 = -r6
            r8 = r4 | r6
            r9 = 1
            int r8 = r8 << r9
            r4 = r4 ^ r6
            int r8 = r8 - r4
            int r4 = ~r0
            r4 = r4 | r1
            int r4 = ~r4
            int r4 = r4 * -1662
            int r4 = -r4
            int r4 = -r4
            int r4 = ~r4
            int r8 = r8 - r4
            r4 = 1
            int r8 = r8 - r4
            int r4 = ~r1
            r6 = r0 ^ r1
            r0 = r0 & r1
            r0 = r0 | r6
            int r0 = ~r0
            r6 = r4 ^ r0
            r0 = r0 & r4
            r0 = r0 | r6
            int r0 = r0 * 831
            int r0 = r0 + r8
            int r0 = -r0
            int r0 = -r0
            r4 = r2 & r0
            r0 = r0 | r2
            int r4 = r4 + r0
            int r0 = r4 << 13
            r6 = r4 & r0
            int r6 = ~r6
            r0 = r0 | r4
            r0 = r0 & r6
            int r4 = r0 >>> 17
            int r6 = ~r4
            r6 = r6 & r0
            int r0 = ~r0
            r0 = r0 & r4
            r0 = r0 | r6
            int r4 = r0 << 5
            r0 = r0 ^ r4
            r4 = 0
            r6 = r7[r4]
            int[] r6 = (int[]) r6
            r6[r4] = r0
            goto L_0x05e5
        L_0x0681:
            r0 = r7[r6]
            int[] r0 = (int[]) r0
            r0 = r0[r4]
            if (r1 == r0) goto L_0x06a2
            int r0 = f13008l
            r1 = r0 & 55
            r0 = r0 | 55
            int r1 = r1 + r0
            int r0 = r1 % 128
            f13007k = r0
            r2 = 2
            int r1 = r1 % r2
            if (r1 != 0) goto L_0x069a
            r5 = 1
            goto L_0x069b
        L_0x069a:
            r5 = 0
        L_0x069b:
            if (r5 == 0) goto L_0x06a1
            r0 = 61
            r1 = 0
            int r0 = r0 / r1
        L_0x06a1:
            return r7
        L_0x06a2:
            java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x071d }
            int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ Exception -> 0x071d }
            int r4 = r4 >> 16
            int r4 = -r4
            int r6 = r4 * -495
            r7 = -62865(0xffffffffffff0a6f, float:NaN)
            int r6 = r6 + r7
            int r7 = ~r4     // Catch:{ Exception -> 0x071d }
            r8 = r7 ^ -128(0xffffffffffffff80, float:NaN)
            r9 = r7 & -128(0xffffffffffffff80, float:NaN)
            r8 = r8 | r9
            int r8 = ~r8     // Catch:{ Exception -> 0x071d }
            r9 = r7 ^ r1
            r10 = r7 & r1
            r9 = r9 | r10
            int r9 = ~r9     // Catch:{ Exception -> 0x071d }
            r10 = r8 ^ r9
            r8 = r8 & r9
            r8 = r8 | r10
            int r8 = r8 * 992
            int r8 = r8 + r6
            r6 = r7 ^ -128(0xffffffffffffff80, float:NaN)
            r7 = r7 & -128(0xffffffffffffff80, float:NaN)
            r6 = r6 | r7
            int r6 = ~r6     // Catch:{ Exception -> 0x071d }
            int r7 = ~r4     // Catch:{ Exception -> 0x071d }
            r9 = r7 ^ r1
            r7 = r7 & r1
            r7 = r7 | r9
            int r7 = ~r7     // Catch:{ Exception -> 0x071d }
            r9 = r6 ^ r7
            r6 = r6 & r7
            r6 = r6 | r9
            r7 = r5 ^ r4
            r4 = r4 & r5
            r4 = r4 | r7
            r7 = r4 ^ 127(0x7f, float:1.78E-43)
            r4 = r4 & 127(0x7f, float:1.78E-43)
            r4 = r4 | r7
            int r4 = ~r4     // Catch:{ Exception -> 0x071d }
            r7 = r6 ^ r4
            r4 = r4 & r6
            r4 = r4 | r7
            int r4 = r4 * -496
            int r4 = r4 + r8
            r6 = r1 | 127(0x7f, float:1.78E-43)
            int r6 = r6 * 496
            int r6 = -r6
            int r6 = -r6
            r7 = r4 ^ r6
            r4 = r4 & r6
            r6 = 1
            int r4 = r4 << r6
            int r7 = r7 + r4
            java.lang.String r4 = "£   ¢ ¡ "
            java.lang.Object[] r8 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x071d }
            r6 = 0
            n(r6, r6, r7, r4, r8)     // Catch:{ Exception -> 0x071d }
            r4 = 0
            r6 = r8[r4]     // Catch:{ Exception -> 0x071d }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x071d }
            r0.<init>(r6)     // Catch:{ Exception -> 0x071d }
            boolean r4 = r0.canRead()     // Catch:{ Exception -> 0x071d }
            r6 = 1
            if (r4 == r6) goto L_0x0722
            int r0 = f13007k
            r4 = r0 | 85
            int r4 = r4 << r6
            r0 = r0 ^ 85
            int r4 = r4 - r0
            int r0 = r4 % 128
            f13008l = r0
            r6 = 2
            int r4 = r4 % r6
            if (r4 == 0) goto L_0x071d
            r0 = 67
            r4 = 0
            int r0 = r0 / r4
        L_0x071d:
            r6 = 0
            goto L_0x0787
        L_0x071f:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x0722:
            java.io.FileReader r4 = new java.io.FileReader     // Catch:{ Exception -> 0x071d }
            r4.<init>(r0)     // Catch:{ Exception -> 0x071d }
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch:{ Exception -> 0x071d }
            r6.<init>(r4)     // Catch:{ Exception -> 0x071d }
            java.lang.String r0 = r6.readLine()     // Catch:{ all -> 0x077f }
            int r7 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x077f }
            int r7 = r7 >> 16
            int r7 = -r7
            r8 = -367944652(0xffffffffea119c34, float:-4.4007973E25)
            r9 = r7 ^ r8
            r7 = r7 & r8
            r8 = 1
            int r7 = r7 << r8
            int r10 = r9 + r7
            java.lang.String r11 = "\u0000\u0000\u0000\u0000"
            int r7 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x077f }
            int r7 = r7 >> 16
            int r7 = ~r7     // Catch:{ all -> 0x077f }
            r8 = 49729(0xc241, float:6.9685E-41)
            int r8 = r8 - r7
            char r12 = (char) r8     // Catch:{ all -> 0x077f }
            java.lang.String r13 = "㑺ᆜ䋪ࣂ"
            java.lang.String r14 = "☔몕겛"
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x077f }
            r15 = r8
            m(r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x077f }
            r7 = 0
            r8 = r8[r7]     // Catch:{ all -> 0x077f }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x077f }
            boolean r7 = r0.equals(r8)     // Catch:{ all -> 0x077f }
            if (r7 == 0) goto L_0x076c
            r4.close()     // Catch:{ Exception -> 0x071d }
            r6.close()     // Catch:{ Exception -> 0x071d }
            goto L_0x071d
        L_0x076c:
            r4.close()     // Catch:{ Exception -> 0x071d }
            r6.close()     // Catch:{ Exception -> 0x071d }
            int r4 = f13008l
            r6 = r4 & 21
            r4 = r4 | 21
            int r6 = r6 + r4
            int r6 = r6 % 128
            f13007k = r6
            r6 = r0
            goto L_0x0787
        L_0x077f:
            r0 = move-exception
            r4.close()     // Catch:{ Exception -> 0x071d }
            r6.close()     // Catch:{ Exception -> 0x071d }
            throw r0     // Catch:{ Exception -> 0x071d }
        L_0x0787:
            java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x0885 }
            r4 = 0
            int r7 = android.text.TextUtils.getCapsMode(r3, r4, r4)     // Catch:{ Exception -> 0x0885 }
            int r4 = com.facetec.sdk.gd.AnonymousClass3.d()     // Catch:{ Exception -> 0x0885 }
            int r8 = r7 * 483
            r9 = -699264236(0xffffffffd6521314, float:-5.7744845E13)
            int r8 = r8 - r9
            int r9 = ~r7     // Catch:{ Exception -> 0x0885 }
            r10 = 1754142553(0x688e1759, float:5.368054E24)
            r11 = r9 ^ r10
            r12 = r9 & r10
            r11 = r11 | r12
            int r11 = ~r11     // Catch:{ Exception -> 0x0885 }
            int r4 = ~r4     // Catch:{ Exception -> 0x0885 }
            r12 = r9 ^ r4
            r9 = r9 & r4
            r9 = r9 | r12
            int r9 = ~r9     // Catch:{ Exception -> 0x0885 }
            r12 = r11 ^ r9
            r9 = r9 & r11
            r9 = r9 | r12
            int r9 = r9 * -241
            int r9 = -r9
            int r9 = -r9
            r11 = r8 ^ r9
            r8 = r8 & r9
            r9 = 1
            int r8 = r8 << r9
            int r11 = r11 + r8
            r8 = -1754142554(0xffffffff9771e8a6, float:-7.8164943E-25)
            r12 = r7 ^ r8
            r13 = r7 & r8
            r12 = r12 | r13
            int r12 = r12 * -482
            int r12 = -r12
            int r12 = -r12
            r13 = r11 | r12
            int r13 = r13 << r9
            r9 = r11 ^ r12
            int r13 = r13 - r9
            r9 = r10 ^ r7
            r10 = r10 & r7
            r9 = r9 | r10
            int r9 = ~r9     // Catch:{ Exception -> 0x0885 }
            int r7 = ~r7     // Catch:{ Exception -> 0x0885 }
            r10 = r7 ^ r4
            r4 = r4 & r7
            r4 = r4 | r10
            r7 = r4 ^ r8
            r4 = r4 & r8
            r4 = r4 | r7
            int r4 = ~r4     // Catch:{ Exception -> 0x0885 }
            r7 = r9 ^ r4
            r4 = r4 & r9
            r4 = r4 | r7
            int r4 = r4 * 241
            int r4 = -r4
            int r4 = -r4
            r7 = r13 & r4
            r4 = r4 | r13
            int r8 = r7 + r4
            java.lang.String r9 = "\u0000\u0000\u0000\u0000"
            r4 = 0
            float r7 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ Exception -> 0x0885 }
            r4 = 65114(0xfe5a, float:9.1244E-41)
            r10 = -65115(0xffffffffffff01a5, float:NaN)
            r11 = 0
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            int r11 = r7 * -1939
            r12 = 63225694(0x3c4bf5e, float:1.156378E-36)
            int r11 = r11 + r12
            r12 = r10 ^ r7
            r13 = r10 & r7
            r12 = r12 | r13
            int r12 = ~r12     // Catch:{ Exception -> 0x0885 }
            r13 = r5 ^ r4
            r14 = r5 & r4
            r13 = r13 | r14
            int r13 = ~r13     // Catch:{ Exception -> 0x0885 }
            r14 = r12 ^ r13
            r12 = r12 & r13
            r12 = r12 | r14
            int r12 = r12 * -970
            int r12 = r12 + r11
            int r11 = ~r7     // Catch:{ Exception -> 0x0885 }
            r13 = r11 ^ r4
            r11 = r11 & r4
            r11 = r11 | r13
            int r11 = ~r11     // Catch:{ Exception -> 0x0885 }
            int r11 = r11 * 1940
            int r11 = -r11
            int r11 = -r11
            r13 = r12 & r11
            r11 = r11 | r12
            int r13 = r13 + r11
            int r7 = ~r7     // Catch:{ Exception -> 0x0885 }
            r11 = r7 ^ r10
            r7 = r7 & r10
            r7 = r7 | r11
            int r7 = ~r7     // Catch:{ Exception -> 0x0885 }
            r4 = r4 | r5
            int r4 = ~r4     // Catch:{ Exception -> 0x0885 }
            r4 = r4 | r7
            int r4 = r4 * 970
            int r4 = r4 + r13
            char r10 = (char) r4     // Catch:{ Exception -> 0x0885 }
            java.lang.String r11 = "ꛓ燨媗㛾"
            java.lang.String r12 = "汼㌸ǖ쌏묉쩚Ჸ៝?树഼ﶛറ褬浖넲⻯굴룭坸﷝穓憻ﻝⶻ꤄鱮섬"
            r4 = 1
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x0885 }
            r13 = r7
            m(r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x0885 }
            r4 = 0
            r7 = r7[r4]     // Catch:{ Exception -> 0x0885 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0885 }
            r0.<init>(r7)     // Catch:{ Exception -> 0x0885 }
            boolean r4 = r0.canRead()     // Catch:{ Exception -> 0x0885 }
            if (r4 == 0) goto L_0x088f
            java.io.FileReader r4 = new java.io.FileReader     // Catch:{ Exception -> 0x0885 }
            r4.<init>(r0)     // Catch:{ Exception -> 0x0885 }
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0885 }
            r7.<init>(r4)     // Catch:{ Exception -> 0x0885 }
            java.lang.String r0 = r7.readLine()     // Catch:{ all -> 0x0887 }
            int r8 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0887 }
            int r8 = r8 >> 16
            r9 = -528468059(0xffffffffe08037a5, float:-7.391228E19)
            int r10 = r8 + r9
            java.lang.String r11 = "\u0000\u0000\u0000\u0000"
            long r8 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0887 }
            r12 = -1
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            int r8 = -r14
            int r8 = -r8
            int r8 = ~r8     // Catch:{ all -> 0x0887 }
            int r8 = 11495 - r8
            char r12 = (char) r8     // Catch:{ all -> 0x0887 }
            java.lang.String r13 = "ꖸ耷鸬"
            java.lang.String r14 = "ఛ"
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0887 }
            r15 = r9
            m(r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0887 }
            r8 = 0
            r9 = r9[r8]     // Catch:{ all -> 0x0887 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0887 }
            boolean r0 = r0.equals(r9)     // Catch:{ all -> 0x0887 }
            r4.close()     // Catch:{ Exception -> 0x0885 }
            r7.close()     // Catch:{ Exception -> 0x0885 }
            goto L_0x089e
        L_0x0885:
            goto L_0x089d
        L_0x0887:
            r0 = move-exception
            r4.close()     // Catch:{ Exception -> 0x0885 }
            r7.close()     // Catch:{ Exception -> 0x0885 }
            throw r0     // Catch:{ Exception -> 0x0885 }
        L_0x088f:
            int r0 = f13007k
            int r0 = r0 + 89
            int r4 = r0 % 128
            f13008l = r4
            r4 = 2
            int r0 = r0 % r4
            if (r0 == 0) goto L_0x089d
            r0 = 1
            goto L_0x089e
        L_0x089d:
            r0 = 0
        L_0x089e:
            if (r0 == 0) goto L_0x0941
            java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x091e }
            int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ Exception -> 0x091e }
            int r7 = r4 >> 24
            java.lang.String r8 = "\u0000\u0000\u0000\u0000"
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ Exception -> 0x091e }
            int r4 = r4 >> 16
            char r9 = (char) r4     // Catch:{ Exception -> 0x091e }
            java.lang.String r10 = "脴꿌᪑"
            java.lang.String r11 = "∽⤗㒺⚶‼䫼쨰햃紁ɞ罽揢쨙唶㔺?䘠䩯ᗐή튘繣픗愈奟셩샍췉㰊笱"
            r4 = 1
            java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x091e }
            r12 = r13
            m(r7, r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x091e }
            r4 = 0
            r7 = r13[r4]     // Catch:{ Exception -> 0x091e }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x091e }
            r0.<init>(r7)     // Catch:{ Exception -> 0x091e }
            boolean r4 = r0.canRead()     // Catch:{ Exception -> 0x091e }
            if (r4 != 0) goto L_0x08cd
            r4 = 43
            goto L_0x08ce
        L_0x08cd:
            r4 = 5
        L_0x08ce:
            r7 = 43
            if (r4 == r7) goto L_0x0928
            java.io.FileReader r4 = new java.io.FileReader     // Catch:{ Exception -> 0x091e }
            r4.<init>(r0)     // Catch:{ Exception -> 0x091e }
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch:{ Exception -> 0x091e }
            r7.<init>(r4)     // Catch:{ Exception -> 0x091e }
            java.lang.String r0 = r7.readLine()     // Catch:{ all -> 0x0920 }
            r8 = 48
            r9 = 0
            int r3 = android.text.TextUtils.lastIndexOf(r3, r8, r9)     // Catch:{ all -> 0x0920 }
            int r3 = -r3
            r8 = -528468060(0xffffffffe08037a4, float:-7.391227E19)
            r9 = r3 ^ r8
            r3 = r3 & r8
            r8 = 1
            int r3 = r3 << r8
            int r10 = r9 + r3
            java.lang.String r11 = "\u0000\u0000\u0000\u0000"
            float r3 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0920 }
            r8 = 0
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            int r3 = -r3
            int r3 = ~r3     // Catch:{ all -> 0x0920 }
            int r3 = 11496 - r3
            char r12 = (char) r3     // Catch:{ all -> 0x0920 }
            java.lang.String r13 = "ꖸ耷鸬"
            java.lang.String r14 = "ఛ"
            r3 = 1
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0920 }
            r15 = r8
            m(r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0920 }
            r3 = 0
            r8 = r8[r3]     // Catch:{ all -> 0x0920 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0920 }
            boolean r0 = r0.equals(r8)     // Catch:{ all -> 0x0920 }
            r4.close()     // Catch:{ Exception -> 0x091e }
            r7.close()     // Catch:{ Exception -> 0x091e }
            com.facetec.sdk.gd.AnonymousClass24.b()
            goto L_0x0936
        L_0x091e:
            goto L_0x0935
        L_0x0920:
            r0 = move-exception
            r4.close()     // Catch:{ Exception -> 0x091e }
            r7.close()     // Catch:{ Exception -> 0x091e }
            throw r0     // Catch:{ Exception -> 0x091e }
        L_0x0928:
            int r0 = f13007k
            r3 = r0 | 7
            r4 = 1
            int r3 = r3 << r4
            r0 = r0 ^ 7
            int r3 = r3 - r0
            int r3 = r3 % 128
            f13008l = r3
        L_0x0935:
            r0 = 0
        L_0x0936:
            if (r0 == 0) goto L_0x0941
            if (r6 == 0) goto L_0x093d
            r0 = 1
        L_0x093b:
            r3 = 1
            goto L_0x093f
        L_0x093d:
            r0 = 0
            goto L_0x093b
        L_0x093f:
            if (r0 == r3) goto L_0x0944
        L_0x0941:
            r3 = 0
            r4 = 4
            goto L_0x09b6
        L_0x0944:
            r0 = r1 & 20
            int r0 = ~r0
            r4 = r1 | 20
            r0 = r0 & r4
            r4 = 4
            java.lang.Object[] r4 = new java.lang.Object[r4]
            int[] r5 = new int[r3]
            r7 = 0
            r4[r7] = r5
            int[] r5 = new int[r3]
            r8 = 2
            r4[r8] = r5
            int[] r8 = new int[r3]
            r9 = 3
            r4[r9] = r8
            int[] r8 = (int[]) r8
            r8[r7] = r1
            int[] r5 = (int[]) r5
            r5[r7] = r0
            r4[r3] = r6
            long r0 = android.os.SystemClock.uptimeMillis()
            int r1 = (int) r0
            int r0 = ~r1
            r3 = -484945835(0xffffffffe3185055, float:-2.8096936E21)
            r5 = r3 | r0
            int r5 = ~r5
            r6 = 868142891(0x33becf2b, float:8.885248E-8)
            r5 = r5 | r6
            int r5 = r5 * -602
            r7 = -71093035(0xfffffffffbc334d5, float:-2.0271389E36)
            int r5 = r5 + r7
            r1 = r1 | r3
            int r1 = ~r1
            r3 = 279351082(0x10a68f2a, float:6.5696034E-29)
            r1 = r1 | r3
            r3 = 1073737643(0x3fffefab, float:1.9995016)
            r3 = r3 | r0
            int r3 = ~r3
            r1 = r1 | r3
            int r1 = r1 * -301
            int r1 = r1 + r5
            r0 = r0 | r6
            int r0 = ~r0
            r3 = 301(0x12d, float:4.22E-43)
            r5 = -16
            int r0 = android.support.v4.media.session.h.z(r0, r3, r1, r5)
            int r0 = -r0
            int r0 = -r0
            r1 = r2 ^ r0
            r0 = r0 & r2
            r2 = 1
            int r0 = r0 << r2
            int r1 = r1 + r0
            int r0 = r1 << 13
            r0 = r0 ^ r1
            int r1 = r0 >>> 17
            r2 = r0 & r1
            int r2 = ~r2
            r0 = r0 | r1
            r0 = r0 & r2
            int r1 = r0 << 5
            int r2 = ~r1
            r2 = r2 & r0
            int r0 = ~r0
            r0 = r0 & r1
            r0 = r0 | r2
            r3 = 0
            r1 = r4[r3]
            int[] r1 = (int[]) r1
            r1[r3] = r0
            return r4
        L_0x09b6:
            java.lang.Object[] r0 = new java.lang.Object[r4]
            r4 = 1
            int[] r6 = new int[r4]
            r0[r3] = r6
            int[] r7 = new int[r4]
            r8 = 2
            r0[r8] = r7
            int[] r8 = new int[r4]
            r9 = 3
            r0[r9] = r8
            int[] r8 = (int[]) r8
            r8[r3] = r1
            int[] r7 = (int[]) r7
            r7[r3] = r1
            r3 = 0
            r0[r4] = r3
            r3 = 850996034(0x32b92b42, float:2.1556506E-8)
            r3 = r3 | r5
            int r3 = ~r3
            r4 = 571484224(0x22102840, float:1.9536947E-18)
            r4 = r4 | r3
            int r4 = r4 * -970
            r7 = 1098488769(0x41799bc1, float:15.600526)
            int r4 = r4 + r7
            r7 = 279511810(0x10a90302, float:6.666338E-29)
            r3 = r3 | r7
            int r3 = r3 * 970
            int r3 = r3 + r4
            int r4 = r3 * -589
            int r7 = r2 * 591
            int r7 = r7 + r4
            int r4 = ~r2
            int r8 = ~r1
            r9 = r4 ^ r8
            r10 = r4 & r8
            r9 = r9 | r10
            int r9 = ~r9
            r10 = r4 ^ r3
            r11 = r4 & r3
            r10 = r10 | r11
            int r10 = ~r10
            r11 = r9 ^ r10
            r9 = r9 & r10
            r9 = r9 | r11
            r10 = r5 | r3
            int r10 = ~r10
            r11 = r9 ^ r10
            r9 = r9 & r10
            r9 = r9 | r11
            int r10 = ~r3
            r11 = r10 ^ r2
            r10 = r10 & r2
            r10 = r10 | r11
            r11 = r10 ^ r1
            r1 = r1 & r10
            r1 = r1 | r11
            int r1 = ~r1
            r10 = r9 ^ r1
            r1 = r1 & r9
            r1 = r1 | r10
            int r1 = r1 * 590
            int r1 = -r1
            int r1 = -r1
            int r1 = ~r1
            int r7 = r7 - r1
            r1 = 1
            int r7 = r7 - r1
            r1 = r4 | r5
            int r1 = ~r1
            r4 = r4 | r3
            int r4 = ~r4
            r9 = r1 ^ r4
            r1 = r1 & r4
            r1 = r1 | r9
            r4 = r8 ^ r3
            r9 = r8 & r3
            r4 = r4 | r9
            int r4 = ~r4
            r9 = r1 ^ r4
            r1 = r1 & r4
            r1 = r1 | r9
            int r1 = r1 * -1180
            int r1 = ~r1
            int r7 = r7 - r1
            r1 = 1
            int r7 = r7 - r1
            int r1 = ~r3
            r3 = r1 ^ r8
            r1 = r1 & r8
            r1 = r1 | r3
            int r1 = ~r1
            r3 = r5 ^ r2
            r2 = r2 & r5
            r2 = r2 | r3
            int r2 = ~r2
            r1 = r1 | r2
            int r1 = r1 * 590
            r2 = r7 ^ r1
            r1 = r1 & r7
            r3 = 1
            int r1 = r1 << r3
            int r2 = r2 + r1
            int r1 = r2 << 13
            int r3 = ~r1
            r3 = r3 & r2
            int r2 = ~r2
            r1 = r1 & r2
            r1 = r1 | r3
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r3 = r1 & r2
            int r3 = ~r3
            r1 = r1 | r2
            r1 = r1 & r3
            int[] r6 = (int[]) r6
            r2 = 0
            r6[r2] = r1
            return r0
        L_0x0a60:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0a67
            throw r1
        L_0x0a67:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rh.c(int, int):java.lang.Object[]");
    }

    public final void d(long j5) {
        int i6 = f13008l + 11;
        f13007k = i6 % 128;
        if (i6 % 2 != 0) {
            Object[] objArr = {this, Long.valueOf(j5)};
            if (((Boolean) d(-2039856496, iz.b(), gd.AnonymousClass24.b(), iw.b(), objArr, 2039856497, iw.b())).booleanValue()) {
                int i9 = f13007k + 13;
                f13008l = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 83 / 0;
                    return;
                }
                return;
            }
            throw new EOFException();
        }
        int b9 = iz.b();
        ((Boolean) d(-2039856496, b9, gd.AnonymousClass24.b(), iw.b(), new Object[]{this, Long.valueOf(j5)}, 2039856497, iw.b())).booleanValue();
        throw null;
    }

    public final String c(Charset charset) {
        Object[] objArr = {this, charset};
        return (String) d(-1849916156, ir.e(), iy.e(), iy.e(), objArr, 1849916156, iu.c());
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        qx qxVar;
        rh rhVar = objArr[0];
        long longValue = objArr[1].longValue();
        int i6 = f13007k + 77;
        f13008l = i6 % 128;
        if (i6 % 2 == 0 ? longValue < 0 : longValue < 0) {
            Object[] objArr2 = new Object[1];
            m(-795319587 - Gravity.getAbsoluteGravity(0, 0), "\u0000\u0000\u0000\u0000", (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 3852), "?顢ௐ式", "豹鹖ٖ答硤뚗滛闎낦칸ｌ顈?", objArr2);
            throw new IllegalArgumentException(((String) objArr2[0]).concat(String.valueOf(longValue)));
        } else if (!rhVar.f13009b) {
            do {
                qxVar = rhVar.f13011e;
                if (qxVar.f12938b >= longValue) {
                    return Boolean.TRUE;
                }
                int i9 = f13008l + 71;
                f13007k = i9 % 128;
                if (i9 % 2 == 0) {
                    rhVar.f13010d.a(qxVar, 8192);
                    throw null;
                }
            } while (rhVar.f13010d.a(qxVar, 8192) != -1);
            return Boolean.FALSE;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    private long e(byte b9, long j5, long j9) {
        Object[] objArr = {this, Byte.valueOf(b9), Long.valueOf(j5), Long.valueOf(j9)};
        return ((Long) d(-1635186835, jg.a(), fj.d(), gd.AnonymousClass3.d(), objArr, 1635186838, fa.AnonymousClass2.c())).longValue();
    }

    private boolean e(long j5) {
        Object[] objArr = {this, Long.valueOf(j5)};
        return ((Boolean) d(-2039856496, iz.b(), gd.AnonymousClass24.b(), iw.b(), objArr, 2039856497, iw.b())).booleanValue();
    }

    public final void a(byte[] bArr) {
        int i6 = f13007k + 89;
        f13008l = i6 % 128;
        if (i6 % 2 == 0) {
            try {
                d((long) bArr.length);
                int i9 = (f13007k + 17) % 128;
                f13008l = i9;
                int i10 = i9 + 5;
                f13007k = i10 % 128;
                if (i10 % 2 != 0) {
                    this.f13011e.a(bArr);
                } else {
                    this.f13011e.a(bArr);
                    throw null;
                }
            } catch (EOFException e9) {
                int i11 = 0;
                while (true) {
                    qx qxVar = this.f13011e;
                    long j5 = qxVar.f12938b;
                    if (j5 > 0) {
                        int b9 = qxVar.b(bArr, i11, (int) j5);
                        if (b9 != -1) {
                            i11 += b9;
                        } else {
                            throw new AssertionError();
                        }
                    } else {
                        throw e9;
                    }
                }
            }
        } else {
            d((long) bArr.length);
            throw null;
        }
    }

    public final rn d() {
        int i6 = f13007k + 97;
        f13008l = i6 % 128;
        if (i6 % 2 == 0) {
            return this.f13010d.d();
        }
        this.f13010d.d();
        throw null;
    }

    public final String a(long j5) {
        long j9 = j5;
        int i6 = f13008l + 77;
        f13007k = i6 % 128;
        if (i6 % 2 != 0 ? j9 < 0 : j9 < 1) {
            Object[] objArr = new Object[1];
            n((String) null, (int[]) null, 127 - (ViewConfiguration.getPressedStateDuration() >> 16), "", objArr);
            throw new IllegalArgumentException(((String) objArr[0]).concat(String.valueOf(j5)));
        }
        long j10 = j9 == Long.MAX_VALUE ? Long.MAX_VALUE : j9 + 1;
        long longValue = ((Long) d(-1635186835, jg.a(), fj.d(), gd.AnonymousClass3.d(), new Object[]{this, (byte) 10, 0L, Long.valueOf(j10)}, 1635186838, fa.AnonymousClass2.c())).longValue();
        if (longValue != -1) {
            f13007k = (f13008l + 69) % 128;
            return this.f13011e.e(longValue);
        }
        if (j10 < Long.MAX_VALUE) {
            if (((Boolean) d(-2039856496, iz.b(), gd.AnonymousClass24.b(), iw.b(), new Object[]{this, Long.valueOf(j10)}, 2039856497, iw.b())).booleanValue() && this.f13011e.b(j10 - 1) == 13) {
                if (((Boolean) d(-2039856496, iz.b(), gd.AnonymousClass24.b(), iw.b(), new Object[]{this, Long.valueOf(1 + j10)}, 2039856497, iw.b())).booleanValue()) {
                    f13008l = (f13007k + 77) % 128;
                    if (this.f13011e.b(j10) == 10) {
                        f13007k = (f13008l + 81) % 128;
                        return this.f13011e.e(j10);
                    }
                }
            }
        }
        qx qxVar = new qx();
        qx qxVar2 = this.f13011e;
        qxVar2.d(qxVar, 0, Math.min(32, qxVar2.e()));
        Object[] objArr2 = new Object[1];
        n((String) null, (int[]) null, 126 - MotionEvent.axisFromString(""), "", objArr2);
        StringBuilder sb = new StringBuilder((String) objArr2[0]);
        sb.append(Math.min(this.f13011e.e(), j9));
        Object[] objArr3 = new Object[1];
        m((ViewConfiguration.getWindowTouchSlop() >> 8) - 333235688, "\u0000\u0000\u0000\u0000", (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "᠅⌺嫬?", "㍷뮛兮?ख?툚묨麛", objArr3);
        sb.append((String) objArr3[0]);
        sb.append(qxVar.m().c());
        sb.append(8230);
        throw new EOFException(sb.toString());
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        rh rhVar = objArr[0];
        byte byteValue = objArr[1].byteValue();
        long longValue = objArr[2].longValue();
        long longValue2 = objArr[3].longValue();
        if (!rhVar.f13009b) {
            int i6 = f13008l + 75;
            f13007k = i6 % 128;
            if (i6 % 2 != 0 ? longValue2 < 0 : longValue2 < 1) {
                Object[] objArr2 = new Object[1];
                n((String) null, (int[]) null, 126 - TextUtils.lastIndexOf("", '0', 0, 0), "", objArr2);
                throw new IllegalArgumentException(String.format((String) objArr2[0], new Object[]{0L, Long.valueOf(longValue2)}));
            }
            long j5 = longValue;
            while (j5 < longValue2) {
                long j9 = j5;
                long d9 = rhVar.f13011e.d(byteValue, j5, longValue2);
                if (d9 != -1) {
                    return Long.valueOf(d9);
                }
                qx qxVar = rhVar.f13011e;
                long j10 = qxVar.f12938b;
                if (j10 < longValue2) {
                    f13008l = (f13007k + 81) % 128;
                    if (rhVar.f13010d.a(qxVar, 8192) != -1) {
                        j5 = Math.max(j9, j10);
                    }
                }
                int i9 = f13007k + 3;
                f13008l = i9 % 128;
                if (i9 % 2 == 0) {
                    return -1L;
                }
                throw null;
            }
            return -1L;
        }
        throw new IllegalStateException("closed");
    }

    public final boolean a() {
        Object[] objArr = {this};
        return ((Boolean) d(1126712826, jc.d(), gd.AnonymousClass24.b(), jg.a(), objArr, -1126712824, jc.d())).booleanValue();
    }
}
