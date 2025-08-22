package com.facetec.sdk;

import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;

public class aj {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static int f9673a = 1;

    /* renamed from: b  reason: collision with root package name */
    private static int[] f9674b = {946048713, -1329758297, 1893696663, -1782272735, -1500680248, 582586853, -141687518, 372754993, -113321654, 443897612, -334026153, 2126465053, 61286158, -1987784526, 565326933, 1364661927, 1065260044, -2001244449};

    /* renamed from: d  reason: collision with root package name */
    private static int f9675d = 0;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$e(int r6, int r7, short r8) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 1
            int r6 = r6 * 3
            int r6 = 4 - r6
            byte[] r1 = $$c
            int r8 = r8 * 2
            int r8 = r8 + 100
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L_0x0018
            r8 = r6
            r3 = r1
            r4 = 0
            r1 = r7
            goto L_0x002e
        L_0x0018:
            r3 = 0
        L_0x0019:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L_0x0024
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0024:
            int r3 = r3 + 1
            byte r4 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L_0x002e:
            int r6 = -r6
            int r6 = r6 + r1
            int r8 = r8 + 1
            r1 = r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.aj.$$e(int, int, short):java.lang.String");
    }

    static {
        init$1();
        init$0();
    }

    public static boolean b(String[] strArr) {
        int i6 = f9673a + 113;
        f9675d = i6 % 128;
        if (i6 % 2 != 0) {
            Build.MODEL.equals("Lenovo YT3-850F");
            throw null;
        } else if (!Build.MODEL.equals("Lenovo YT3-850F")) {
            return false;
        } else {
            int i9 = f9675d + 85;
            int i10 = i9 % 128;
            f9673a = i10;
            int i11 = i9 % 2;
            int length = strArr.length;
            if (i11 == 0) {
                if (length != 0) {
                    return false;
                }
            } else if (length != 1) {
                return false;
            }
            f9675d = (i10 + 89) % 128;
            return true;
        }
    }

    private static void c(int[] iArr, int i6, Object[] objArr) {
        Class<Object> cls;
        int[] iArr2;
        int i9;
        int[] iArr3;
        int[] iArr4 = iArr;
        int i10 = 0;
        int i11 = 1;
        gz gzVar = new gz();
        char[] cArr = new char[4];
        char[] cArr2 = new char[(iArr4.length * 2)];
        int[] iArr5 = f9674b;
        int i12 = -1061859755;
        if (iArr5 != null) {
            int length = iArr5.length;
            int[] iArr6 = new int[length];
            int i13 = 0;
            while (i13 < length) {
                $11 = ($10 + 17) % 128;
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i10] = Integer.valueOf(iArr5[i13]);
                    Object c9 = jf.c(i12);
                    if (c9 == null) {
                        byte b9 = (byte) i10;
                        byte b10 = (byte) b9;
                        c9 = jf.c(View.MeasureSpec.getSize(i10) + 24, (char) View.MeasureSpec.makeMeasureSpec(i10, i10), TextUtils.lastIndexOf("", '0') + 1179, 271452795, false, $$e(b9, b10, (byte) b10), new Class[]{Integer.TYPE});
                    }
                    iArr6[i13] = ((Integer) ((Method) c9).invoke((Object) null, objArr2)).intValue();
                    i13++;
                    i10 = 0;
                    i12 = -1061859755;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            iArr5 = iArr6;
        }
        int length2 = iArr5.length;
        int[] iArr7 = new int[length2];
        int[] iArr8 = f9674b;
        if (iArr8 != null) {
            int i14 = $11 + 95;
            $10 = i14 % 128;
            if (i14 % 2 != 0) {
                i9 = iArr8.length;
                iArr2 = new int[i9];
            } else {
                i9 = iArr8.length;
                iArr2 = new int[i9];
            }
            int i15 = 0;
            while (i15 < i9) {
                Object[] objArr3 = new Object[i11];
                objArr3[0] = Integer.valueOf(iArr8[i15]);
                Object c10 = jf.c(-1061859755);
                if (c10 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    iArr3 = iArr8;
                    c10 = jf.c((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 24, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + i11), TextUtils.indexOf("", "") + 1178, 271452795, false, $$e(b11, b12, (byte) b12), new Class[]{Integer.TYPE});
                } else {
                    iArr3 = iArr8;
                }
                iArr2[i15] = ((Integer) ((Method) c10).invoke((Object) null, objArr3)).intValue();
                i15++;
                $11 = ($10 + 23) % 128;
                iArr8 = iArr3;
                i11 = 1;
            }
            iArr8 = iArr2;
        } else {
            int[] iArr9 = iArr8;
        }
        System.arraycopy(iArr8, 0, iArr7, 0, length2);
        gzVar.f11767e = 0;
        while (true) {
            int i16 = gzVar.f11767e;
            if (i16 < iArr4.length) {
                $10 = ($11 + 99) % 128;
                int i17 = iArr4[i16];
                int i18 = 16;
                char c11 = (char) (i17 >> 16);
                cArr[0] = c11;
                char c12 = (char) i17;
                cArr[1] = c12;
                char c13 = (char) (iArr4[i16 + 1] >> 16);
                cArr[2] = c13;
                char c14 = (char) iArr4[i16 + 1];
                cArr[3] = c14;
                gzVar.f11765a = (c11 << 16) + c12;
                gzVar.f11766d = (c13 << 16) + c14;
                gz.c(iArr7);
                int i19 = 0;
                while (true) {
                    cls = Object.class;
                    if (i19 >= i18) {
                        break;
                    }
                    int i20 = gzVar.f11765a ^ iArr7[i19];
                    gzVar.f11765a = i20;
                    int b13 = gz.b(i20);
                    Object[] objArr4 = new Object[4];
                    objArr4[3] = gzVar;
                    objArr4[2] = gzVar;
                    objArr4[1] = Integer.valueOf(b13);
                    objArr4[0] = gzVar;
                    Object c15 = jf.c(1049675146);
                    if (c15 == null) {
                        byte b14 = (byte) 0;
                        byte b15 = (byte) b14;
                        c15 = jf.c(23 - ((byte) KeyEvent.getModifierMetaStateMask()), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), View.resolveSizeAndState(0, 0, 0) + 546, -301235804, false, $$e(b14, b15, (byte) (b15 + 5)), new Class[]{cls, Integer.TYPE, cls, cls});
                    }
                    int intValue = ((Integer) ((Method) c15).invoke((Object) null, objArr4)).intValue();
                    gzVar.f11765a = gzVar.f11766d;
                    gzVar.f11766d = intValue;
                    i19++;
                    i18 = 16;
                }
                int i21 = gzVar.f11765a;
                int i22 = gzVar.f11766d;
                gzVar.f11765a = i22;
                gzVar.f11766d = i21;
                int i23 = i21 ^ iArr7[16];
                gzVar.f11766d = i23;
                int i24 = i22 ^ iArr7[17];
                gzVar.f11765a = i24;
                cArr[0] = (char) (i24 >>> 16);
                cArr[1] = (char) i24;
                cArr[2] = (char) (i23 >>> 16);
                cArr[3] = (char) i23;
                gz.c(iArr7);
                int i25 = gzVar.f11767e;
                cArr2[i25 * 2] = cArr[0];
                cArr2[(i25 * 2) + 1] = cArr[1];
                cArr2[(i25 * 2) + 2] = cArr[2];
                cArr2[(i25 * 2) + 3] = cArr[3];
                Object[] objArr5 = new Object[2];
                objArr5[1] = gzVar;
                objArr5[0] = gzVar;
                Object c16 = jf.c(727041434);
                if (c16 == null) {
                    byte b16 = (byte) 0;
                    c16 = jf.c(-16777193 - Color.rgb(0, 0, 0), (char) (View.getDefaultSize(0, 0) + 32492), 2042 - TextUtils.getTrimmedLength(""), -70352460, false, $$e(b16, (byte) b16, (byte) $$c.length), new Class[]{cls, cls});
                }
                ((Method) c16).invoke((Object) null, objArr5);
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void e(byte r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            byte[] r0 = $$a
            int r7 = r7 * 4
            int r7 = r7 + 1
            int r9 = r9 + 4
            int r8 = r8 * 3
            int r8 = 99 - r8
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r5 = 0
            r3 = r7
            r8 = r9
            goto L_0x002c
        L_0x0015:
            r3 = 0
            r6 = r9
            r9 = r8
            r8 = r6
        L_0x0019:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L_0x0028
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L_0x0028:
            int r8 = r8 + 1
            byte r3 = r0[r8]
        L_0x002c:
            int r3 = -r3
            int r9 = r9 + r3
            r3 = r5
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.aj.e(byte, short, int, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{22, -11, 12, -109};
        $$b = 108;
    }

    public static void init$1() {
        $$c = new byte[]{126, -13, -80, -84};
        $$d = 122;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:122:0x080c, code lost:
        if (r12 != null) goto L_0x080e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x06dd  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x06f0 A[SYNTHETIC, Splitter:B:76:0x06f0] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0732 A[SYNTHETIC, Splitter:B:88:0x0732] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object[] b(int r34, int r35) {
        /*
            r1 = r34
            r2 = r35
            r3 = 2
            r4 = 8
            r5 = 10
            r6 = 20
            r7 = 18
            r8 = 1
            r11 = -37
            r12 = 0
            r14 = 0
            int[] r0 = new int[r5]     // Catch:{ Exception -> 0x027f }
            r0 = {-2143872667, -1280558132, -647658748, 967799277, -1528137454, 368197648, -1331338383, 926557754, 318595753, -825172126} // fill-array     // Catch:{ Exception -> 0x027f }
            long r16 = android.widget.ExpandableListView.getPackedPositionForChild(r14, r14)     // Catch:{ Exception -> 0x027f }
            int r15 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            int r12 = com.facetec.sdk.ri.c()     // Catch:{ Exception -> 0x027f }
            int r13 = r15 * 236
            r10 = r13 & 9420(0x24cc, float:1.32E-41)
            r13 = r13 | 9420(0x24cc, float:1.32E-41)
            int r10 = r10 + r13
            int r13 = ~r15     // Catch:{ Exception -> 0x027f }
            int r9 = ~r12     // Catch:{ Exception -> 0x027f }
            r19 = r13 ^ r9
            r9 = r9 & r13
            r9 = r19 | r9
            int r9 = ~r9     // Catch:{ Exception -> 0x027f }
            r9 = r9 | r6
            int r9 = r9 * -235
            r19 = r10 | r9
            int r19 = r19 << 1
            r9 = r9 ^ r10
            int r19 = r19 - r9
            int r9 = ~r15     // Catch:{ Exception -> 0x027f }
            r9 = r9 | r12
            int r9 = ~r9     // Catch:{ Exception -> 0x027f }
            r9 = r9 | r6
            int r9 = r9 * -470
            int r9 = r9 + r19
            r10 = -21
            r10 = r10 | r15
            int r10 = ~r10     // Catch:{ Exception -> 0x027f }
            r15 = r13 ^ 20
            r13 = r13 & r6
            r13 = r13 | r15
            r15 = r13 ^ r12
            r12 = r12 & r13
            r12 = r12 | r15
            int r12 = ~r12     // Catch:{ Exception -> 0x027f }
            r13 = r10 ^ r12
            r10 = r10 & r12
            r10 = r10 | r13
            int r10 = r10 * 235
            r12 = r9 & r10
            r9 = r9 | r10
            int r12 = r12 + r9
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x027f }
            c(r0, r12, r9)     // Catch:{ Exception -> 0x027f }
            r0 = r9[r14]     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x027f }
            int[] r9 = new int[r5]     // Catch:{ Exception -> 0x027f }
            r9 = {-976470919, 1661243007, -1205810240, 211507061, 1854097525, -1050768062, -647658748, 967799277, 812838986, -358872379} // fill-array     // Catch:{ Exception -> 0x027f }
            int r10 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x027f }
            int r10 = r10 >> r4
            int r10 = -r10
            int r12 = r10 * 302
            int r12 = r12 + 10854
            int r13 = ~r10     // Catch:{ Exception -> 0x027f }
            int r15 = ~r1     // Catch:{ Exception -> 0x027f }
            r6 = r13 | r15
            int r6 = ~r6     // Catch:{ Exception -> 0x027f }
            r6 = r6 | r7
            int r6 = r6 * -602
            r20 = r12 ^ r6
            r6 = r6 & r12
            int r6 = r6 << r8
            int r20 = r20 + r6
            int r6 = ~r10     // Catch:{ Exception -> 0x027f }
            r12 = r6 ^ -19
            r6 = r6 & -19
            r6 = r6 | r12
            int r6 = ~r6     // Catch:{ Exception -> 0x027f }
            r12 = r13 ^ r1
            r13 = r13 & r1
            r12 = r12 | r13
            int r12 = ~r12     // Catch:{ Exception -> 0x027f }
            r6 = r6 | r12
            r12 = r15 ^ r10
            r10 = r10 & r15
            r10 = r10 | r12
            r12 = r10 ^ 18
            r10 = r10 & r7
            r10 = r10 | r12
            int r10 = ~r10     // Catch:{ Exception -> 0x027f }
            r12 = r6 ^ r10
            r6 = r6 & r10
            r6 = r6 | r12
            int r6 = r6 * -301
            int r6 = -r6
            int r6 = -r6
            int r6 = ~r6     // Catch:{ Exception -> 0x027f }
            int r20 = r20 - r6
            int r20 = r20 + -1
            r6 = r15 ^ 18
            r10 = r15 & 18
            r6 = r6 | r10
            int r6 = ~r6     // Catch:{ Exception -> 0x027f }
            int r6 = r6 * 301
            int r6 = -r6
            int r6 = -r6
            int r6 = ~r6     // Catch:{ Exception -> 0x027f }
            int r20 = r20 - r6
            int r6 = r20 + -1
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x027f }
            c(r9, r6, r10)     // Catch:{ Exception -> 0x027f }
            r6 = r10[r14]     // Catch:{ Exception -> 0x027f }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x027f }
            java.lang.String[] r0 = new java.lang.String[]{r0, r6}     // Catch:{ Exception -> 0x027f }
            int r6 = f9675d
            int r6 = r6 - r11
            int r6 = r6 % 128
            f9673a = r6
            r6 = 0
        L_0x00c7:
            if (r6 >= r3) goto L_0x01fe
            int r9 = f9675d
            int r9 = r9 + 125
            int r10 = r9 % 128
            f9673a = r10
            int r9 = r9 % r3
            if (r9 != 0) goto L_0x0107
            r9 = r0[r6]     // Catch:{ Exception -> 0x027f }
            int[] r10 = new int[r4]     // Catch:{ Exception -> 0x027f }
            r10 = {-1491385666, 1682765666, 1562255248, -1157045158, -1701495081, -2027856403, -1304172207, 1706465857} // fill-array     // Catch:{ Exception -> 0x027f }
            int r12 = android.view.View.MeasureSpec.getMode(r8)     // Catch:{ Exception -> 0x027f }
            int r12 = -r12
            r13 = r12 | 31
            int r13 = r13 << r8
            r12 = r12 ^ 31
            int r13 = r13 - r12
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x027f }
            c(r10, r13, r12)     // Catch:{ Exception -> 0x027f }
            r10 = r12[r14]     // Catch:{ Exception -> 0x027f }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ Exception -> 0x027f }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ Exception -> 0x027f }
            java.lang.Class[] r12 = new java.lang.Class[r8]     // Catch:{ Exception -> 0x027f }
            java.lang.reflect.Method r9 = r10.getMethod(r9, r12)     // Catch:{ Exception -> 0x027f }
            r12 = 0
            java.lang.Object r9 = r9.invoke(r10, r12)     // Catch:{ Exception -> 0x027f }
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ Exception -> 0x027f }
            boolean r9 = r9.booleanValue()     // Catch:{ Exception -> 0x027f }
            if (r9 == 0) goto L_0x01f8
            goto L_0x013c
        L_0x0107:
            r9 = r0[r6]     // Catch:{ Exception -> 0x027f }
            int[] r10 = new int[r4]     // Catch:{ Exception -> 0x027f }
            r10 = {-1491385666, 1682765666, 1562255248, -1157045158, -1701495081, -2027856403, -1304172207, 1706465857} // fill-array     // Catch:{ Exception -> 0x027f }
            int r12 = android.view.View.MeasureSpec.getMode(r14)     // Catch:{ Exception -> 0x027f }
            int r12 = -r12
            r13 = 16
            r18 = r12 | 16
            int r20 = r18 << 1
            r12 = r12 ^ r13
            int r12 = r20 - r12
            java.lang.Object[] r13 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x027f }
            c(r10, r12, r13)     // Catch:{ Exception -> 0x027f }
            r10 = r13[r14]     // Catch:{ Exception -> 0x027f }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ Exception -> 0x027f }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ Exception -> 0x027f }
            java.lang.Class[] r12 = new java.lang.Class[r14]     // Catch:{ Exception -> 0x027f }
            java.lang.reflect.Method r9 = r10.getMethod(r9, r12)     // Catch:{ Exception -> 0x027f }
            r12 = 0
            java.lang.Object r9 = r9.invoke(r10, r12)     // Catch:{ Exception -> 0x027f }
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ Exception -> 0x027f }
            boolean r9 = r9.booleanValue()     // Catch:{ Exception -> 0x027f }
            if (r9 == 0) goto L_0x01f8
        L_0x013c:
            int r0 = f9675d
            int r0 = r0 + 39
            int r0 = r0 % 128
            f9673a = r0
            r0 = r1 & -2
            r4 = r15 & 1
            r0 = r0 | r4
            r4 = 4
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x027f }
            int[] r4 = new int[r8]     // Catch:{ Exception -> 0x027f }
            r6[r14] = r4     // Catch:{ Exception -> 0x027f }
            int[] r4 = new int[r8]     // Catch:{ Exception -> 0x027f }
            r6[r3] = r4     // Catch:{ Exception -> 0x027f }
            int[] r9 = new int[r8]     // Catch:{ Exception -> 0x027f }
            r10 = 3
            r6[r10] = r9     // Catch:{ Exception -> 0x027f }
            int[] r9 = (int[]) r9     // Catch:{ Exception -> 0x027f }
            r9[r14] = r1     // Catch:{ Exception -> 0x027f }
            int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x027f }
            r4[r14] = r0     // Catch:{ Exception -> 0x027f }
            r4 = 0
            r6[r8] = r4     // Catch:{ Exception -> 0x027f }
            r0 = 263950147(0xfbb8f43, float:1.8494806E-29)
            r0 = r0 | r15
            int r0 = ~r0     // Catch:{ Exception -> 0x027f }
            r4 = 1077960848(0x40406090, float:3.0058937)
            r4 = r4 | r0
            int r4 = r4 * -712
            r9 = 476732045(0x1c6a5a8d, float:7.754114E-22)
            int r4 = r4 + r9
            r9 = -1077960849(0xffffffffbfbf9f6f, float:-1.497053)
            r9 = r9 | r15
            int r9 = ~r9     // Catch:{ Exception -> 0x027f }
            r10 = 1341910995(0x4ffbefd3, float:8.4535967E9)
            r10 = r10 | r1
            int r10 = ~r10     // Catch:{ Exception -> 0x027f }
            r9 = r9 | r10
            int r9 = r9 * -712
            int r9 = r9 + r4
            r4 = -1089138579(0xffffffffbf15106d, float:-0.5822819)
            r0 = r0 | r4
            int r0 = r0 * 712
            int r0 = r0 + r9
            r4 = 16
            r9 = r0 | 16
            int r9 = r9 << r8
            r0 = r0 ^ r4
            int r9 = r9 - r0
            int r0 = com.facetec.sdk.ch.e.e()     // Catch:{ Exception -> 0x027f }
            int r4 = r9 * -209
            int r10 = r2 * -209
            int r10 = -r10
            int r10 = -r10
            r12 = r4 & r10
            r4 = r4 | r10
            int r12 = r12 + r4
            int r4 = ~r9     // Catch:{ Exception -> 0x027f }
            int r10 = ~r2     // Catch:{ Exception -> 0x027f }
            r13 = r4 ^ r10
            r15 = r4 & r10
            r13 = r13 | r15
            int r13 = ~r13     // Catch:{ Exception -> 0x027f }
            int r13 = r13 * 210
            int r13 = -r13
            int r13 = -r13
            int r13 = ~r13     // Catch:{ Exception -> 0x027f }
            int r12 = r12 - r13
            int r12 = r12 - r8
            int r13 = ~r2     // Catch:{ Exception -> 0x027f }
            int r15 = ~r0     // Catch:{ Exception -> 0x027f }
            r20 = r13 ^ r15
            r13 = r13 & r15
            r13 = r20 | r13
            int r13 = ~r13     // Catch:{ Exception -> 0x027f }
            int r15 = ~r9     // Catch:{ Exception -> 0x027f }
            r20 = r15 ^ r0
            r15 = r15 & r0
            r15 = r20 | r15
            int r15 = ~r15     // Catch:{ Exception -> 0x027f }
            r20 = r13 ^ r15
            r13 = r13 & r15
            r13 = r20 | r13
            int r13 = r13 * 210
            int r13 = ~r13     // Catch:{ Exception -> 0x027f }
            int r12 = r12 - r13
            int r12 = r12 - r8
            int r13 = ~r0     // Catch:{ Exception -> 0x027f }
            r15 = r4 ^ r13
            r4 = r4 & r13
            r4 = r4 | r15
            r4 = r4 | r2
            int r4 = ~r4     // Catch:{ Exception -> 0x027f }
            r13 = r10 ^ r9
            r9 = r9 & r10
            r9 = r9 | r13
            r0 = r0 | r9
            int r0 = ~r0     // Catch:{ Exception -> 0x027f }
            r9 = r4 ^ r0
            r0 = r0 & r4
            r0 = r0 | r9
            int r0 = r0 * 210
            int r0 = -r0
            int r0 = -r0
            r4 = r12 | r0
            int r4 = r4 << r8
            r0 = r0 ^ r12
            int r4 = r4 - r0
            int r0 = r4 << 13
            int r9 = ~r0     // Catch:{ Exception -> 0x027f }
            r9 = r9 & r4
            int r4 = ~r4     // Catch:{ Exception -> 0x027f }
            r0 = r0 & r4
            r0 = r0 | r9
            int r4 = r0 >>> 17
            r0 = r0 ^ r4
            int r4 = r0 << 5
            r9 = r0 & r4
            int r9 = ~r9     // Catch:{ Exception -> 0x027f }
            r0 = r0 | r4
            r0 = r0 & r9
            r4 = r6[r14]     // Catch:{ Exception -> 0x027f }
            int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x027f }
            r4[r14] = r0     // Catch:{ Exception -> 0x027f }
            goto L_0x02e5
        L_0x01f8:
            r9 = r6 & 1
            r6 = r6 | r8
            int r6 = r6 + r9
            goto L_0x00c7
        L_0x01fe:
            r4 = 4
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x027f }
            int[] r0 = new int[r8]     // Catch:{ Exception -> 0x027f }
            r6[r14] = r0     // Catch:{ Exception -> 0x027f }
            int[] r0 = new int[r8]     // Catch:{ Exception -> 0x027f }
            r6[r3] = r0     // Catch:{ Exception -> 0x027f }
            int[] r4 = new int[r8]     // Catch:{ Exception -> 0x027f }
            r9 = 3
            r6[r9] = r4     // Catch:{ Exception -> 0x027f }
            int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x027f }
            r4[r14] = r1     // Catch:{ Exception -> 0x027f }
            int[] r0 = (int[]) r0     // Catch:{ Exception -> 0x027f }
            r0[r14] = r1     // Catch:{ Exception -> 0x027f }
            r4 = 0
            r6[r8] = r4     // Catch:{ Exception -> 0x027f }
            r0 = -301990145(0xffffffffedfffeff, float:-9.9033686E27)
            r0 = r0 | r15
            int r0 = ~r0     // Catch:{ Exception -> 0x027f }
            r4 = -1051098582(0xffffffffc159822a, float:-13.594278)
            r0 = r0 | r4
            int r0 = r0 * -591
            r4 = 1011633946(0x3c4c4f1a, float:0.012470031)
            int r0 = r0 + r4
            r4 = -301990145(0xffffffffedfffeff, float:-9.9033686E27)
            r4 = r4 | r1
            int r4 = r4 * 591
            int r4 = r4 + r0
            int r0 = com.facetec.sdk.qc.b.AnonymousClass1.c()     // Catch:{ Exception -> 0x027f }
            int r9 = r4 * 131
            int r9 = -r9
            int r9 = -r9
            int r10 = r9 << 1
            int r10 = r10 - r9
            int r9 = ~r4     // Catch:{ Exception -> 0x027f }
            int r12 = ~r0     // Catch:{ Exception -> 0x027f }
            r13 = r9 ^ r12
            r12 = r12 & r9
            r12 = r12 | r13
            int r12 = ~r12     // Catch:{ Exception -> 0x027f }
            int r12 = r12 * 130
            int r12 = r12 + r10
            int r10 = ~r4     // Catch:{ Exception -> 0x027f }
            int r10 = ~r10     // Catch:{ Exception -> 0x027f }
            int r10 = r10 * -260
            r13 = r12 & r10
            r10 = r10 | r12
            int r13 = r13 + r10
            r10 = -1
            r12 = r10 ^ r4
            r4 = r4 | r12
            int r4 = ~r4     // Catch:{ Exception -> 0x027f }
            r10 = r9 ^ r0
            r0 = r0 & r9
            r0 = r0 | r10
            int r0 = ~r0     // Catch:{ Exception -> 0x027f }
            r0 = r0 | r4
            int r0 = r0 * 130
            int r0 = -r0
            int r0 = -r0
            r4 = r13 ^ r0
            r0 = r0 & r13
            int r0 = r0 << r8
            int r4 = r4 + r0
            int r0 = -r4
            int r0 = -r0
            r4 = r2 | r0
            int r4 = r4 << r8
            r0 = r0 ^ r2
            int r4 = r4 - r0
            int r0 = r4 << 13
            int r9 = ~r0     // Catch:{ Exception -> 0x027f }
            r9 = r9 & r4
            int r4 = ~r4     // Catch:{ Exception -> 0x027f }
            r0 = r0 & r4
            r0 = r0 | r9
            int r4 = r0 >>> 17
            r9 = r0 & r4
            int r9 = ~r9     // Catch:{ Exception -> 0x027f }
            r0 = r0 | r4
            r0 = r0 & r9
            int r4 = r0 << 5
            r0 = r0 ^ r4
            r4 = r6[r14]     // Catch:{ Exception -> 0x027f }
            int[] r4 = (int[]) r4     // Catch:{ Exception -> 0x027f }
            r4[r14] = r0     // Catch:{ Exception -> 0x027f }
            goto L_0x02e5
        L_0x027f:
            r0 = r1 ^ 2
            r4 = 4
            java.lang.Object[] r6 = new java.lang.Object[r4]
            int[] r4 = new int[r8]
            r6[r14] = r4
            int[] r4 = new int[r8]
            r6[r3] = r4
            int[] r9 = new int[r8]
            r10 = 3
            r6[r10] = r9
            int[] r9 = (int[]) r9
            r9[r14] = r1
            int[] r4 = (int[]) r4
            r4[r14] = r0
            r4 = 0
            r6[r8] = r4
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            int r0 = r0.getPriority()
            int r4 = ~r0
            r9 = -824392178(0xffffffffcedcc60e, float:-1.85198362E9)
            r10 = r9 | r4
            int r10 = ~r10
            r12 = 528696548(0x1f8344e4, float:5.559463E-20)
            r13 = r0 | r12
            int r13 = ~r13
            r10 = r10 | r13
            int r10 = r10 * 333
            r13 = 1670692409(0x6394be39, float:5.48765E21)
            int r10 = r10 + r13
            r0 = r0 | r9
            int r0 = ~r0
            r4 = r4 | r12
            int r4 = ~r4
            r0 = r0 | r4
            int r0 = r0 * 333
            int r0 = r0 + r10
            r4 = 16
            r9 = r0 | 16
            int r9 = r9 << r8
            r0 = r0 ^ r4
            int r9 = r9 - r0
            int r0 = -r9
            int r0 = -r0
            r4 = r2 | r0
            int r4 = r4 << r8
            r0 = r0 ^ r2
            int r4 = r4 - r0
            int r0 = r4 << 13
            r0 = r0 ^ r4
            int r4 = r0 >>> 17
            r9 = r0 & r4
            int r9 = ~r9
            r0 = r0 | r4
            r0 = r0 & r9
            int r4 = r0 << 5
            r9 = r0 & r4
            int r9 = ~r9
            r0 = r0 | r4
            r0 = r0 & r9
            r4 = r6[r14]
            int[] r4 = (int[]) r4
            r4[r14] = r0
        L_0x02e5:
            r0 = r6[r3]
            int[] r0 = (int[]) r0
            r0 = r0[r14]
            if (r1 == r0) goto L_0x02f1
            com.facetec.sdk.fu.e()
            return r6
        L_0x02f1:
            r0 = 784632420(0x2ec48a64, float:8.937631E-11)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0338 }
            java.lang.String r4 = ""
            if (r0 != 0) goto L_0x033b
            r0 = 0
            float r6 = android.util.TypedValue.complexToFraction(r14, r0, r0)     // Catch:{ all -> 0x0338 }
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            int r20 = r0 + 24
            int r0 = android.os.Process.myTid()     // Catch:{ all -> 0x0338 }
            int r0 = r0 >> 22
            r6 = 44502(0xadd6, float:6.236E-41)
            int r0 = r0 + r6
            char r0 = (char) r0     // Catch:{ all -> 0x0338 }
            int r6 = android.os.Process.getGidForName(r4)     // Catch:{ all -> 0x0338 }
            int r6 = 1661 - r6
            byte r9 = (byte) r14     // Catch:{ all -> 0x0338 }
            byte r10 = (byte) r9     // Catch:{ all -> 0x0338 }
            int r12 = r10 + -1
            byte r12 = (byte) r12     // Catch:{ all -> 0x0338 }
            java.lang.Object[] r13 = new java.lang.Object[r8]     // Catch:{ all -> 0x0338 }
            e(r9, r10, r12, r13)     // Catch:{ all -> 0x0338 }
            r9 = r13[r14]     // Catch:{ all -> 0x0338 }
            r25 = r9
            java.lang.String r25 = (java.lang.String) r25     // Catch:{ all -> 0x0338 }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x0338 }
            r23 = -27275702(0xfffffffffe5fce4a, float:-7.437224E37)
            r24 = 0
            r21 = r0
            r22 = r6
            r26 = r9
            java.lang.Object r0 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0338 }
            goto L_0x033b
        L_0x0338:
            r0 = move-exception
            goto L_0x0913
        L_0x033b:
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0338 }
            r6 = 0
            java.lang.Object r0 = r0.invoke(r6, r6)     // Catch:{ all -> 0x0338 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x0338 }
            long r9 = r0.longValue()     // Catch:{ all -> 0x0338 }
            r0 = -754662294(0xffffffffd304c46a, float:-5.7023096E11)
            long r12 = (long) r0
            r0 = r4
            long r3 = android.os.SystemClock.elapsedRealtime()
            int r4 = (int) r3
            r3 = -405(0xfffffffffffffe6b, float:NaN)
            long r6 = (long) r3
            long r6 = r6 * r12
            r3 = 407(0x197, float:5.7E-43)
            long r14 = (long) r3
            long r14 = r14 * r9
            long r14 = r14 + r6
            r3 = -406(0xfffffffffffffe6a, float:NaN)
            long r6 = (long) r3
            r24 = r6
            r3 = -1
            long r5 = (long) r3
            long r26 = r9 ^ r5
            long r3 = (long) r4
            long r28 = r26 | r3
            long r28 = r28 ^ r5
            long r30 = r3 ^ r5
            long r32 = r30 | r12
            long r32 = r32 | r9
            long r32 = r32 ^ r5
            long r28 = r28 | r32
            long r28 = r28 * r24
            long r28 = r28 + r14
            long r14 = r26 | r30
            long r14 = r14 | r12
            long r14 = r14 ^ r5
            long r14 = r14 * r24
            long r14 = r14 + r28
            r7 = 406(0x196, float:5.69E-43)
            r25 = r9
            long r8 = (long) r7
            long r12 = r12 ^ r5
            long r3 = r3 | r12
            long r3 = r3 ^ r5
            long r12 = r30 | r25
            long r5 = r5 ^ r12
            long r3 = r3 | r5
            long r8 = r8 * r3
            long r8 = r8 + r14
            r3 = -497212373(0xffffffffe25d242b, float:-1.01983415E21)
            long r3 = (long) r3
            long r8 = r8 + r3
            r3 = 32
            long r3 = r8 >> r3
            int r4 = (int) r3
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            long r5 = r3.freeMemory()
            int r3 = (int) r5
            int r5 = ~r3
            r6 = 1670902912(0x6397f480, float:5.606153E21)
            r7 = r6 | r5
            int r7 = ~r7
            r10 = -1186837973(0xffffffffb9424a2b, float:-1.8528911E-4)
            r12 = r10 | r3
            int r12 = ~r12
            r7 = r7 | r12
            int r7 = r7 * 959
            r12 = 1799036861(0x6b3b1fbd, float:2.26219E26)
            int r7 = r7 + r12
            r3 = r3 | r6
            int r3 = ~r3
            r5 = r5 | r10
            int r5 = ~r5
            r3 = r3 | r5
            int r3 = r3 * 959
            int r3 = r3 + r7
            r3 = r3 & r4
            int r4 = (int) r8
            int r5 = ~r1
            r6 = -1153537704(0xffffffffbb3e6958, float:-0.002905449)
            r6 = r6 | r5
            int r6 = ~r6
            r7 = 1149244070(0x448012a6, float:1024.5828)
            r6 = r6 | r7
            r7 = 1708496815(0x65d597af, float:1.2608277E23)
            r7 = r7 | r1
            int r7 = ~r7
            r6 = r6 | r7
            int r6 = r6 * -502
            r8 = -42320935(0xfffffffffd7a3bd9, float:-2.0788609E37)
            int r6 = r6 + r8
            r8 = -4293634(0xffffffffffbe7bfe, float:NaN)
            r8 = r8 | r5
            int r8 = ~r8
            r7 = r7 | r8
            int r7 = r7 * 502
            int r7 = r7 + r6
            r4 = r4 & r7
            r6 = r3 ^ r4
            r3 = r3 & r4
            r3 = r3 | r6
            r4 = 1
            if (r3 != r4) goto L_0x049d
            r3 = r1 & -11
            r6 = 10
            r6 = r6 & r5
            r3 = r3 | r6
            r6 = 4
            java.lang.Object[] r7 = new java.lang.Object[r6]
            int[] r6 = new int[r4]
            r8 = 0
            r7[r8] = r6
            int[] r9 = new int[r4]
            r6 = 2
            r7[r6] = r9
            int[] r10 = new int[r4]
            r12 = 3
            r7[r12] = r10
            int[] r10 = (int[]) r10
            r10[r8] = r1
            int[] r9 = (int[]) r9
            r9[r8] = r3
            r3 = 0
            r7[r4] = r3
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            long r3 = r3.totalMemory()
            int r4 = (int) r3
            r3 = -342855548(0xffffffffeb907084, float:-3.492333E26)
            r8 = r3 | r4
            int r8 = ~r8
            r9 = 338071386(0x14268f5a, float:8.409129E-27)
            r8 = r8 | r9
            int r8 = r8 * 345
            r9 = -1606053432(0xffffffffa04591c8, float:-1.6734784E-19)
            int r8 = r8 + r9
            int r9 = ~r4
            r3 = r3 | r9
            int r3 = ~r3
            r9 = 672161792(0x28106000, float:8.0144225E-15)
            r3 = r3 | r9
            int r3 = r3 * 345
            int r3 = r3 + r8
            r8 = -338071387(0xffffffffebd970a5, float:-5.257377E26)
            r4 = r4 | r8
            int r4 = ~r4
            int r4 = r4 * 345
            int r4 = r4 + r3
            r3 = 16
            r8 = r4 & 16
            r4 = r4 | r3
            int r8 = r8 + r4
            int r3 = r8 * -112
            int r4 = r2 * -112
            int r4 = -r4
            int r4 = -r4
            r9 = r3 ^ r4
            r3 = r3 & r4
            r4 = 1
            int r3 = r3 << r4
            int r9 = r9 + r3
            int r3 = ~r2
            r4 = r3 ^ r5
            r3 = r3 & r5
            r3 = r3 | r4
            int r3 = ~r3
            r4 = r8 ^ r3
            r3 = r3 & r8
            r3 = r3 | r4
            int r3 = r3 * 226
            int r3 = r3 + r9
            int r4 = ~r8
            r9 = r4 ^ r2
            r4 = r4 & r2
            r4 = r4 | r9
            int r4 = ~r4
            int r9 = ~r8
            r10 = r9 ^ r1
            r9 = r9 & r1
            r9 = r9 | r10
            int r9 = ~r9
            r10 = r4 ^ r9
            r4 = r4 & r9
            r4 = r4 | r10
            int r9 = ~r2
            r10 = r9 | r5
            r8 = r8 | r10
            int r8 = ~r8
            r4 = r4 | r8
            int r4 = r4 * -113
            int r4 = -r4
            int r4 = -r4
            r8 = r3 | r4
            r10 = 1
            int r8 = r8 << r10
            r3 = r3 ^ r4
            int r8 = r8 - r3
            r3 = r9 ^ r1
            r4 = r9 & r1
            r3 = r3 | r4
            int r3 = ~r3
            int r3 = r3 * 113
            int r3 = r3 + r8
            int r4 = r3 << 13
            int r8 = ~r4
            r8 = r8 & r3
            int r3 = ~r3
            r3 = r3 & r4
            r3 = r3 | r8
            int r4 = r3 >>> 17
            int r8 = ~r4
            r8 = r8 & r3
            int r3 = ~r3
            r3 = r3 & r4
            r3 = r3 | r8
            int r4 = r3 << 5
            r8 = r3 & r4
            int r8 = ~r8
            r3 = r3 | r4
            r3 = r3 & r8
            r4 = 0
            r8 = r7[r4]
            int[] r8 = (int[]) r8
            r8[r4] = r3
        L_0x049a:
            r3 = 2
            goto L_0x057e
        L_0x049d:
            r3 = 4
            r4 = 0
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r3 = 1
            int[] r8 = new int[r3]
            r7[r4] = r8
            int[] r8 = new int[r3]
            r6 = 2
            r7[r6] = r8
            int[] r9 = new int[r3]
            r10 = 3
            r7[r10] = r9
            int[] r9 = (int[]) r9
            r9[r4] = r1
            int[] r8 = (int[]) r8
            r8[r4] = r1
            r4 = 0
            r7[r3] = r4
            int r3 = android.os.Process.myUid()
            r4 = -1337350372(0xffffffffb049a71c, float:-7.336085E-10)
            r8 = r4 | r3
            int r8 = ~r8
            r9 = 1330019601(0x4f467d11, float:3.33008512E9)
            r8 = r8 | r9
            int r8 = r8 * 262
            r9 = 1480431805(0x583d98bd, float:8.3385481E14)
            int r8 = r8 + r9
            int r3 = ~r3
            r3 = r3 | r4
            int r3 = ~r3
            r4 = 1330019601(0x4f467d11, float:3.33008512E9)
            r3 = r3 | r4
            int r3 = r3 * 262
            int r3 = r3 + r8
            int r4 = r3 * -574
            r8 = -1
            r9 = r8 ^ r5
            r8 = r9 | r5
            int r8 = ~r8
            int r9 = ~r3
            r10 = r9 ^ r1
            r12 = r9 & r1
            r10 = r10 | r12
            int r10 = ~r10
            r12 = r8 ^ r10
            r8 = r8 & r10
            r8 = r8 | r12
            int r8 = r8 * 1150
            r10 = r4 ^ r8
            r4 = r4 & r8
            r8 = 1
            int r4 = r4 << r8
            int r10 = r10 + r4
            r4 = r9 | r1
            int r4 = ~r4
            r8 = r5 ^ r3
            r3 = r3 & r5
            r3 = r3 | r8
            int r3 = ~r3
            r8 = r4 ^ r3
            r3 = r3 & r4
            r3 = r3 | r8
            int r3 = r3 * -575
            int r3 = r3 + r10
            r4 = -1
            r4 = r4 ^ r1
            r4 = r4 | r1
            int r4 = ~r4
            int r8 = ~r1
            int r9 = ~r8
            r10 = r4 ^ r9
            r4 = r4 & r9
            r4 = r4 | r10
            int r4 = r4 * 575
            int r4 = -r4
            int r4 = -r4
            r9 = r3 ^ r4
            r3 = r3 & r4
            r4 = 1
            int r3 = r3 << r4
            int r9 = r9 + r3
            int r3 = r9 * 471
            int r10 = r2 * 471
            int r10 = -r10
            int r10 = -r10
            int r10 = ~r10
            int r3 = r3 - r10
            int r3 = r3 - r4
            r10 = r9 | r2
            int r10 = r10 * -470
            r12 = r3 | r10
            int r12 = r12 << r4
            r3 = r3 ^ r10
            int r12 = r12 - r3
            int r3 = ~r9
            int r4 = ~r2
            r10 = r3 ^ r4
            r3 = r3 & r4
            r3 = r3 | r10
            int r3 = ~r3
            int r4 = ~r2
            r10 = r4 ^ r1
            r13 = r4 & r1
            r10 = r10 | r13
            int r10 = ~r10
            r3 = r3 | r10
            r10 = r8 ^ r9
            r8 = r8 & r9
            r8 = r8 | r10
            r10 = r8 ^ r2
            r8 = r8 & r2
            r8 = r8 | r10
            int r10 = ~r8
            r13 = r3 ^ r10
            r3 = r3 & r10
            r3 = r3 | r13
            int r3 = r3 * -470
            r10 = r12 ^ r3
            r3 = r3 & r12
            r12 = 1
            int r3 = r3 << r12
            int r10 = r10 + r3
            r3 = r4 ^ r9
            r4 = r4 & r9
            r3 = r3 | r4
            r4 = r3 ^ r1
            r3 = r3 & r1
            r3 = r3 | r4
            int r3 = ~r3
            int r4 = ~r8
            r3 = r3 | r4
            int r3 = r3 * 470
            r4 = r10 | r3
            r8 = 1
            int r4 = r4 << r8
            r3 = r3 ^ r10
            int r4 = r4 - r3
            int r3 = r4 << 13
            r8 = r4 & r3
            int r8 = ~r8
            r3 = r3 | r4
            r3 = r3 & r8
            int r4 = r3 >>> 17
            int r8 = ~r4
            r8 = r8 & r3
            int r3 = ~r3
            r3 = r3 & r4
            r3 = r3 | r8
            int r4 = r3 << 5
            int r8 = ~r4
            r8 = r8 & r3
            int r3 = ~r3
            r3 = r3 & r4
            r3 = r3 | r8
            r4 = 0
            r8 = r7[r4]
            int[] r8 = (int[]) r8
            r8[r4] = r3
            goto L_0x049a
        L_0x057e:
            r6 = r7[r3]
            int[] r6 = (int[]) r6
            r6 = r6[r4]
            if (r1 == r6) goto L_0x0594
            int r0 = f9673a
            int r0 = r0 + 79
            int r1 = r0 % 128
            f9675d = r1
            int r0 = r0 % r3
            if (r0 != 0) goto L_0x0592
            return r7
        L_0x0592:
            r1 = 0
            throw r1
        L_0x0594:
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x0619 }
            r4 = 20
            int[] r7 = new int[r4]     // Catch:{ Exception -> 0x0619 }
            r7 = {-1916726628, -1551112502, -1500790440, 897500971, -2124546596, 384408411, -2045376617, 19457775, 767986474, -1426751941, -1846119410, -1361467781, -1572546468, 2042319038, 1796844571, -341536349, -1073067134, 2043250842, -1271012286, 186871363} // fill-array     // Catch:{ Exception -> 0x0619 }
            int r0 = android.text.TextUtils.indexOf(r0, r0)     // Catch:{ Exception -> 0x0619 }
            int r4 = r0 * 471
            int r4 = r4 + 18840
            r8 = r0 ^ 40
            r9 = r0 & 40
            r8 = r8 | r9
            int r8 = r8 * -470
            int r8 = -r8
            int r8 = -r8
            int r8 = ~r8     // Catch:{ Exception -> 0x0619 }
            int r4 = r4 - r8
            r8 = 1
            int r4 = r4 - r8
            int r8 = ~r0     // Catch:{ Exception -> 0x0619 }
            r9 = -41
            r10 = r8 ^ -41
            r8 = r8 & r9
            r8 = r8 | r10
            int r8 = ~r8     // Catch:{ Exception -> 0x0619 }
            r10 = r9 ^ r1
            r12 = r9 & r1
            r9 = r10 | r12
            int r9 = ~r9     // Catch:{ Exception -> 0x0619 }
            r10 = r8 ^ r9
            r8 = r8 & r9
            r8 = r8 | r10
            r9 = r5 | r0
            r10 = r9 ^ 40
            r9 = r9 & 40
            r9 = r9 | r10
            int r9 = ~r9     // Catch:{ Exception -> 0x0619 }
            r10 = r8 ^ r9
            r8 = r8 & r9
            r8 = r8 | r10
            int r8 = r8 * -470
            r9 = r4 & r8
            r4 = r4 | r8
            int r9 = r9 + r4
            r4 = -41
            r8 = r4 ^ r0
            r4 = r4 & r0
            r4 = r4 | r8
            r8 = r4 ^ r1
            r4 = r4 & r1
            r4 = r4 | r8
            int r4 = ~r4     // Catch:{ Exception -> 0x0619 }
            r8 = r5 ^ r0
            r0 = r0 & r5
            r0 = r0 | r8
            r8 = r0 ^ 40
            r0 = r0 & 40
            r0 = r0 | r8
            int r0 = ~r0     // Catch:{ Exception -> 0x0619 }
            r8 = r4 ^ r0
            r0 = r0 & r4
            r0 = r0 | r8
            int r0 = r0 * 470
            int r0 = -r0
            int r0 = -r0
            r4 = r9 | r0
            r8 = 1
            int r4 = r4 << r8
            r0 = r0 ^ r9
            int r4 = r4 - r0
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x0619 }
            c(r7, r4, r0)     // Catch:{ Exception -> 0x0619 }
            r4 = 0
            r0 = r0[r4]     // Catch:{ Exception -> 0x0619 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0619 }
            r3.<init>(r0)     // Catch:{ Exception -> 0x0619 }
            boolean r0 = r3.canRead()     // Catch:{ Exception -> 0x0619 }
            if (r0 != 0) goto L_0x0621
            int r0 = f9673a
            int r0 = r0 + 53
            int r3 = r0 % 128
            f9675d = r3
            r3 = 2
            int r0 = r0 % r3
            if (r0 != 0) goto L_0x061c
        L_0x0619:
            r12 = 0
            goto L_0x06b4
        L_0x061c:
            r3 = 0
            throw r3     // Catch:{ all -> 0x061e }
        L_0x061e:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x0621:
            java.io.FileReader r4 = new java.io.FileReader     // Catch:{ Exception -> 0x0619 }
            r4.<init>(r3)     // Catch:{ Exception -> 0x0619 }
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0619 }
            r3.<init>(r4)     // Catch:{ Exception -> 0x0619 }
            java.lang.String r12 = r3.readLine()     // Catch:{ all -> 0x06ac }
            r0 = -129949718(0xfffffffff8411fea, float:-1.5668134E34)
            r7 = 1745296738(0x68071d62, float:2.552246E24)
            int[] r0 = new int[]{r7, r0}     // Catch:{ all -> 0x06ac }
            r7 = 0
            int r9 = android.widget.ExpandableListView.getPackedPositionGroup(r7)     // Catch:{ all -> 0x06ac }
            int r7 = -r9
            int r8 = com.facetec.sdk.fu.e()     // Catch:{ all -> 0x06ac }
            int r9 = r7 * 522
            r10 = r9 | -1560(0xfffffffffffff9e8, float:NaN)
            r13 = 1
            int r10 = r10 << r13
            r9 = r9 ^ -1560(0xfffffffffffff9e8, float:NaN)
            int r10 = r10 - r9
            int r9 = ~r8     // Catch:{ all -> 0x06ac }
            r13 = 3
            r14 = r9 ^ 3
            r15 = r9 & 3
            r14 = r14 | r15
            int r14 = ~r14     // Catch:{ all -> 0x06ac }
            r14 = r14 | r7
            int r14 = r14 * -1042
            r15 = r10 & r14
            r10 = r10 | r14
            int r15 = r15 + r10
            r10 = r8 ^ 3
            r14 = r8 & 3
            r10 = r10 | r14
            int r10 = r10 * 521
            r13 = r15 ^ r10
            r10 = r10 & r15
            r14 = 1
            int r10 = r10 << r14
            int r13 = r13 + r10
            int r10 = ~r7     // Catch:{ all -> 0x06ac }
            r14 = r10 ^ -4
            r10 = r10 & -4
            r10 = r10 | r14
            int r10 = ~r10     // Catch:{ all -> 0x06ac }
            int r14 = ~r7     // Catch:{ all -> 0x06ac }
            r15 = r14 ^ r8
            r8 = r8 & r14
            r8 = r8 | r15
            int r8 = ~r8     // Catch:{ all -> 0x06ac }
            r14 = r10 ^ r8
            r8 = r8 & r10
            r8 = r8 | r14
            r10 = r9 ^ r7
            r7 = r7 & r9
            r7 = r7 | r10
            r9 = 3
            r10 = r7 ^ 3
            r7 = r7 & r9
            r7 = r7 | r10
            int r7 = ~r7     // Catch:{ all -> 0x06ac }
            r7 = r7 | r8
            int r7 = r7 * 521
            r8 = r13 | r7
            r9 = 1
            int r8 = r8 << r9
            r7 = r7 ^ r13
            int r8 = r8 - r7
            java.lang.Object[] r7 = new java.lang.Object[r9]     // Catch:{ all -> 0x06ac }
            c(r0, r8, r7)     // Catch:{ all -> 0x06ac }
            r8 = 0
            r0 = r7[r8]     // Catch:{ all -> 0x06ac }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x06ac }
            boolean r0 = r12.equals(r0)     // Catch:{ all -> 0x06ac }
            if (r0 != 0) goto L_0x06a4
            r4.close()     // Catch:{ Exception -> 0x0619 }
            r3.close()     // Catch:{ Exception -> 0x0619 }
            goto L_0x06b4
        L_0x06a4:
            r4.close()     // Catch:{ Exception -> 0x0619 }
            r3.close()     // Catch:{ Exception -> 0x0619 }
            goto L_0x0619
        L_0x06ac:
            r0 = move-exception
            r4.close()     // Catch:{ Exception -> 0x0619 }
            r3.close()     // Catch:{ Exception -> 0x0619 }
            throw r0     // Catch:{ Exception -> 0x0619 }
        L_0x06b4:
            java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x0726 }
            r3 = 16
            int[] r4 = new int[r3]     // Catch:{ Exception -> 0x0726 }
            r4 = {-901118751, -320780550, 901071347, 1272323597, -1142142181, 498796105, -821570245, 987088034, -266324233, 425493650, -248171961, -1749331775, 1737316234, -1436878912, 1330584243, -204530120} // fill-array     // Catch:{ Exception -> 0x0726 }
            int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ Exception -> 0x0726 }
            int r3 = r7 >> 16
            int r3 = -r3
            r7 = r3 & 31
            r3 = r3 | 31
            int r7 = r7 + r3
            r3 = 1
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0726 }
            c(r4, r7, r8)     // Catch:{ Exception -> 0x0726 }
            r3 = 0
            r4 = r8[r3]     // Catch:{ Exception -> 0x0726 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x0726 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x0726 }
            boolean r3 = r0.canRead()     // Catch:{ Exception -> 0x0726 }
            if (r3 != 0) goto L_0x06f0
            int r0 = f9673a
            int r3 = r0 + 9
            int r3 = r3 % 128
            f9675d = r3
            r3 = r0 & 73
            r0 = r0 | 73
            int r3 = r3 + r0
            int r3 = r3 % 128
            f9675d = r3
        L_0x06ee:
            r0 = 0
            goto L_0x0730
        L_0x06f0:
            java.io.FileReader r3 = new java.io.FileReader     // Catch:{ Exception -> 0x0726 }
            r3.<init>(r0)     // Catch:{ Exception -> 0x0726 }
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0726 }
            r4.<init>(r3)     // Catch:{ Exception -> 0x0726 }
            java.lang.String r0 = r4.readLine()     // Catch:{ all -> 0x0728 }
            r7 = -1825341837(0xffffffff93337e73, float:-2.265532E-27)
            r8 = -835362205(0xffffffffce356263, float:-7.6078099E8)
            int[] r7 = new int[]{r8, r7}     // Catch:{ all -> 0x0728 }
            long r8 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0728 }
            r13 = 0
            int r10 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0728 }
            c(r7, r10, r9)     // Catch:{ all -> 0x0728 }
            r7 = 0
            r8 = r9[r7]     // Catch:{ all -> 0x0728 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0728 }
            boolean r0 = r0.equals(r8)     // Catch:{ all -> 0x0728 }
            r3.close()     // Catch:{ Exception -> 0x0726 }
            r4.close()     // Catch:{ Exception -> 0x0726 }
            goto L_0x0730
        L_0x0726:
            goto L_0x06ee
        L_0x0728:
            r0 = move-exception
            r3.close()     // Catch:{ Exception -> 0x0726 }
            r4.close()     // Catch:{ Exception -> 0x0726 }
            throw r0     // Catch:{ Exception -> 0x0726 }
        L_0x0730:
            if (r0 == 0) goto L_0x086d
            java.io.File r0 = new java.io.File     // Catch:{ Exception -> 0x07d0 }
            r3 = 18
            int[] r3 = new int[r3]     // Catch:{ Exception -> 0x07d0 }
            r3 = {-1916726628, -1551112502, -1500790440, 897500971, -2124546596, 384408411, -2045376617, 19457775, 767986474, -1426751941, -1846119410, -1361467781, 767986474, -1426751941, -1846119410, -1361467781, 1353564362, 386396497} // fill-array     // Catch:{ Exception -> 0x07d0 }
            r4 = 0
            int r7 = android.view.View.MeasureSpec.getMode(r4)     // Catch:{ Exception -> 0x07d0 }
            int r4 = -r7
            int r7 = com.facetec.sdk.ri.c()     // Catch:{ Exception -> 0x07d0 }
            int r8 = r4 * 477
            r9 = r8 | -17100(0xffffffffffffbd34, float:NaN)
            r10 = 1
            int r9 = r9 << r10
            r8 = r8 ^ -17100(0xffffffffffffbd34, float:NaN)
            int r9 = r9 - r8
            int r8 = ~r4     // Catch:{ Exception -> 0x07d0 }
            r10 = r8 ^ 36
            r8 = r8 & 36
            r8 = r8 | r10
            int r8 = ~r8     // Catch:{ Exception -> 0x07d0 }
            r10 = r11 ^ r4
            r13 = r11 & r4
            r10 = r10 | r13
            r13 = r10 ^ r7
            r10 = r10 & r7
            r10 = r10 | r13
            int r10 = ~r10     // Catch:{ Exception -> 0x07d0 }
            r13 = r8 ^ r10
            r8 = r8 & r10
            r8 = r8 | r13
            int r8 = r8 * -476
            int r8 = r8 + r9
            r9 = r11 ^ r4
            r10 = r11 & r4
            r9 = r9 | r10
            r10 = r9 ^ r7
            r9 = r9 & r7
            r9 = r9 | r10
            int r9 = ~r9     // Catch:{ Exception -> 0x07d0 }
            int r9 = r9 * 952
            int r9 = r9 + r8
            int r7 = ~r7     // Catch:{ Exception -> 0x07d0 }
            r7 = r7 | r11
            r8 = r7 ^ r4
            r4 = r4 & r7
            r4 = r4 | r8
            int r4 = ~r4     // Catch:{ Exception -> 0x07d0 }
            int r4 = r4 * 476
            r7 = r9 ^ r4
            r4 = r4 & r9
            r8 = 1
            int r4 = r4 << r8
            int r7 = r7 + r4
            java.lang.Object[] r4 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x07d0 }
            c(r3, r7, r4)     // Catch:{ Exception -> 0x07d0 }
            r3 = 0
            r4 = r4[r3]     // Catch:{ Exception -> 0x07d0 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x07d0 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x07d0 }
            boolean r3 = r0.canRead()     // Catch:{ Exception -> 0x07d0 }
            if (r3 != 0) goto L_0x0798
            r3 = 4
        L_0x0796:
            r4 = 4
            goto L_0x079b
        L_0x0798:
            r3 = 65
            goto L_0x0796
        L_0x079b:
            if (r3 == r4) goto L_0x07da
            java.io.FileReader r3 = new java.io.FileReader     // Catch:{ Exception -> 0x07d0 }
            r3.<init>(r0)     // Catch:{ Exception -> 0x07d0 }
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch:{ Exception -> 0x07d0 }
            r4.<init>(r3)     // Catch:{ Exception -> 0x07d0 }
            java.lang.String r0 = r4.readLine()     // Catch:{ all -> 0x07d2 }
            r7 = -1825341837(0xffffffff93337e73, float:-2.265532E-27)
            r8 = -835362205(0xffffffffce356263, float:-7.6078099E8)
            int[] r7 = new int[]{r8, r7}     // Catch:{ all -> 0x07d2 }
            r8 = 0
            int r9 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x07d2 }
            r10 = 1
            int r9 = r9 + r10
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x07d2 }
            c(r7, r9, r11)     // Catch:{ all -> 0x07d2 }
            r7 = r11[r8]     // Catch:{ all -> 0x07d2 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x07d2 }
            boolean r0 = r0.equals(r7)     // Catch:{ all -> 0x07d2 }
            r3.close()     // Catch:{ Exception -> 0x07d0 }
            r4.close()     // Catch:{ Exception -> 0x07d0 }
            goto L_0x07e9
        L_0x07d0:
            goto L_0x07e8
        L_0x07d2:
            r0 = move-exception
            r3.close()     // Catch:{ Exception -> 0x07d0 }
            r4.close()     // Catch:{ Exception -> 0x07d0 }
            throw r0     // Catch:{ Exception -> 0x07d0 }
        L_0x07da:
            int r0 = f9673a
            int r0 = r0 + 43
            int r3 = r0 % 128
            f9675d = r3
            r3 = 2
            int r0 = r0 % r3
            if (r0 == 0) goto L_0x07e8
            r0 = 1
            goto L_0x07e9
        L_0x07e8:
            r0 = 0
        L_0x07e9:
            if (r0 == 0) goto L_0x086d
            int r0 = f9673a
            int r0 = r0 + 69
            int r3 = r0 % 128
            f9675d = r3
            r3 = 2
            int r0 = r0 % r3
            if (r0 == 0) goto L_0x07fa
            r0 = 0
        L_0x07f8:
            r3 = 1
            goto L_0x07fc
        L_0x07fa:
            r0 = 1
            goto L_0x07f8
        L_0x07fc:
            if (r0 == r3) goto L_0x080c
            r0 = 24
            r3 = 0
            int r0 = r0 / r3
            if (r12 == 0) goto L_0x0806
            r0 = 0
            goto L_0x0807
        L_0x0806:
            r0 = 1
        L_0x0807:
            if (r0 == 0) goto L_0x080e
            r3 = 4
            r4 = 0
            goto L_0x086f
        L_0x080c:
            if (r12 == 0) goto L_0x086d
        L_0x080e:
            r0 = r1 & -21
            r3 = 20
            r3 = r3 & r5
            r0 = r0 | r3
            r3 = 4
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r4 = 1
            int[] r7 = new int[r4]
            r8 = 0
            r3[r8] = r7
            int[] r9 = new int[r4]
            r6 = 2
            r3[r6] = r9
            int[] r6 = new int[r4]
            r10 = 3
            r3[r10] = r6
            int[] r6 = (int[]) r6
            r6[r8] = r1
            int[] r9 = (int[]) r9
            r9[r8] = r0
            r3[r4] = r12
            r0 = -289833177(0xffffffffeeb97f27, float:-2.8704222E28)
            r0 = r0 | r5
            int r0 = r0 * -490
            r4 = 1111767127(0x42443857, float:49.05502)
            int r0 = r0 + r4
            r4 = -860860637(0xffffffffccb04f23, float:-9.243676E7)
            r1 = r1 | r4
            int r1 = ~r1
            r4 = 571027460(0x22093004, float:1.8592381E-18)
            r1 = r1 | r4
            r4 = 490(0x1ea, float:6.87E-43)
            r5 = -673595508(0xffffffffd7d9bf8c, float:-4.78833422E14)
            int r0 = android.support.v4.media.session.h.k(r1, r4, r0, r5)
            int r0 = ~r0
            int r0 = r2 - r0
            r1 = 1
            int r0 = r0 - r1
            int r1 = r0 << 13
            int r2 = ~r1
            r2 = r2 & r0
            int r0 = ~r0
            r0 = r0 & r1
            r0 = r0 | r2
            int r1 = r0 >>> 17
            r2 = r0 & r1
            int r2 = ~r2
            r0 = r0 | r1
            r0 = r0 & r2
            int r1 = r0 << 5
            r2 = r0 & r1
            int r2 = ~r2
            r0 = r0 | r1
            r0 = r0 & r2
            int[] r7 = (int[]) r7
            r4 = 0
            r7[r4] = r0
            return r3
        L_0x086d:
            r4 = 0
            r3 = 4
        L_0x086f:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r3 = 1
            int[] r5 = new int[r3]
            r0[r4] = r5
            int[] r5 = new int[r3]
            r6 = 2
            r0[r6] = r5
            int[] r6 = new int[r3]
            r7 = 3
            r0[r7] = r6
            int[] r6 = (int[]) r6
            r6[r4] = r1
            int[] r5 = (int[]) r5
            r5[r4] = r1
            r1 = 0
            r0[r3] = r1
            int r1 = android.os.Process.myPid()
            r3 = -69228713(0xfffffffffbdfa757, float:-2.3225525E36)
            r3 = r3 | r1
            int r3 = ~r3
            r4 = 168109569(0xa052601, float:6.410865E-33)
            r3 = r3 | r4
            int r3 = r3 * 449
            r5 = -304369493(0xffffffffeddbb0ab, float:-8.4988495E27)
            int r3 = r3 + r5
            int r1 = ~r1
            r5 = -69228713(0xfffffffffbdfa757, float:-2.3225525E36)
            r1 = r1 | r5
            int r1 = ~r1
            r1 = r1 | r4
            int r1 = r1 * 449
            int r1 = r1 + r3
            int r3 = com.facetec.sdk.aw.a()
            int r4 = r1 * -711
            int r5 = r2 * 713
            int r5 = r5 + r4
            int r4 = ~r2
            r6 = r4 ^ r1
            r7 = r4 & r1
            r6 = r6 | r7
            int r6 = ~r6
            int r7 = ~r3
            r8 = r7 ^ r1
            r7 = r7 & r1
            r7 = r7 | r8
            int r7 = ~r7
            r8 = r6 ^ r7
            r6 = r6 & r7
            r6 = r6 | r8
            int r6 = r6 * -712
            int r6 = ~r6
            int r5 = r5 - r6
            r6 = 1
            int r5 = r5 - r6
            int r6 = ~r3
            r7 = r4 ^ r6
            r8 = r4 & r6
            r7 = r7 | r8
            r8 = r7 ^ r1
            r7 = r7 & r1
            r7 = r7 | r8
            int r7 = ~r7
            r8 = r1 ^ r2
            r2 = r2 & r1
            r2 = r2 | r8
            r8 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r8
            int r2 = ~r2
            r2 = r2 | r7
            int r2 = r2 * -712
            int r2 = -r2
            int r2 = -r2
            r3 = r5 ^ r2
            r2 = r2 & r5
            r5 = 1
            int r2 = r2 << r5
            int r3 = r3 + r2
            r2 = r6 ^ r1
            r1 = r1 & r6
            r1 = r1 | r2
            int r1 = ~r1
            r2 = r4 ^ r1
            r1 = r1 & r4
            r1 = r1 | r2
            int r1 = r1 * 712
            int r1 = ~r1
            int r3 = r3 - r1
            r1 = 1
            int r3 = r3 - r1
            int r1 = r3 << 13
            r2 = r3 & r1
            int r2 = ~r2
            r1 = r1 | r3
            r1 = r1 & r2
            int r2 = r1 >>> 17
            int r3 = ~r2
            r3 = r3 & r1
            int r1 = ~r1
            r1 = r1 & r2
            r1 = r1 | r3
            int r2 = r1 << 5
            r3 = r1 & r2
            int r3 = ~r3
            r1 = r1 | r2
            r1 = r1 & r3
            r2 = 0
            r3 = r0[r2]
            int[] r3 = (int[]) r3
            r3[r2] = r1
            return r0
        L_0x0913:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x091a
            throw r1
        L_0x091a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.aj.b(int, int):java.lang.Object[]");
    }
}
