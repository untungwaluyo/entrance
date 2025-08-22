package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.view.ViewConfiguration;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;

final class rb {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f12977a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, Framer.EXIT_FRAME_PREFIX, 121, 122, 48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: b  reason: collision with root package name */
    private static char f12978b;

    /* renamed from: c  reason: collision with root package name */
    private static char f12979c;

    /* renamed from: d  reason: collision with root package name */
    private static char f12980d;

    /* renamed from: e  reason: collision with root package name */
    private static char f12981e;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(int r6, byte r7, int r8) {
        /*
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r0 = $$a
            int r8 = r8 * 2
            int r1 = r8 + 1
            int r6 = r6 * 4
            int r6 = 117 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r3 = r0
            r4 = 0
            r0 = r7
            goto L_0x002c
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L_0x0023
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0023:
            int r3 = r3 + 1
            byte r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L_0x002c:
            int r6 = r6 + r7
            int r7 = r0 + 1
            r0 = r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rb.$$c(int, byte, int):java.lang.String");
    }

    static {
        init$0();
        e();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] a(java.lang.String r19) {
        /*
            r0 = r19
            r2 = 65
            r5 = 2
            r6 = 4
            r7 = 1
            int r8 = r19.length()
        L_0x000b:
            r9 = 32
            r10 = 13
            r11 = 10
            r12 = 9
            if (r8 <= 0) goto L_0x002a
            int r13 = r8 + -1
            char r13 = r0.charAt(r13)
            r14 = 61
            if (r13 == r14) goto L_0x0027
            if (r13 == r11) goto L_0x0027
            if (r13 == r10) goto L_0x0027
            if (r13 == r9) goto L_0x0027
            if (r13 != r12) goto L_0x002a
        L_0x0027:
            int r8 = r8 + -1
            goto L_0x000b
        L_0x002a:
            long r13 = (long) r8
            r15 = 6
            long r13 = r13 * r15
            r15 = 8
            long r13 = r13 / r15
            int r14 = (int) r13
            byte[] r13 = new byte[r14]
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
        L_0x003c:
            r3 = 0
            if (r15 >= r8) goto L_0x00a4
            char r1 = r0.charAt(r15)
            if (r1 < r2) goto L_0x004b
            r4 = 90
            if (r1 > r4) goto L_0x004b
            int r1 = r1 - r2
            goto L_0x0080
        L_0x004b:
            r4 = 97
            if (r1 < r4) goto L_0x0056
            r4 = 122(0x7a, float:1.71E-43)
            if (r1 > r4) goto L_0x0056
            int r1 = r1 + -71
            goto L_0x0080
        L_0x0056:
            r4 = 48
            if (r1 < r4) goto L_0x0060
            r4 = 57
            if (r1 > r4) goto L_0x0060
            int r1 = r1 + r6
            goto L_0x0080
        L_0x0060:
            r4 = 43
            if (r1 == r4) goto L_0x007e
            r4 = 45
            if (r1 != r4) goto L_0x0069
            goto L_0x007e
        L_0x0069:
            r4 = 47
            if (r1 == r4) goto L_0x007b
            r4 = 95
            if (r1 != r4) goto L_0x0072
            goto L_0x007b
        L_0x0072:
            if (r1 == r11) goto L_0x00a0
            if (r1 == r10) goto L_0x00a0
            if (r1 == r9) goto L_0x00a0
            if (r1 == r12) goto L_0x00a0
            return r3
        L_0x007b:
            r1 = 63
            goto L_0x0080
        L_0x007e:
            r1 = 62
        L_0x0080:
            int r3 = r17 << 6
            byte r1 = (byte) r1
            r1 = r1 | r3
            int r16 = r16 + 1
            int r3 = r16 % 4
            if (r3 != 0) goto L_0x009e
            int r3 = r18 + 1
            int r4 = r1 >> 16
            byte r4 = (byte) r4
            r13[r18] = r4
            int r4 = r18 + 2
            int r2 = r1 >> 8
            byte r2 = (byte) r2
            r13[r3] = r2
            r2 = 3
            int r18 = r18 + 3
            byte r2 = (byte) r1
            r13[r4] = r2
        L_0x009e:
            r17 = r1
        L_0x00a0:
            int r15 = r15 + r7
            r2 = 65
            goto L_0x003c
        L_0x00a4:
            int r0 = r16 % 4
            if (r0 != r7) goto L_0x00a9
            return r3
        L_0x00a9:
            if (r0 != r5) goto L_0x00b5
            int r0 = r17 << 12
            int r1 = r18 + 1
            int r0 = r0 >> 16
            byte r0 = (byte) r0
            r13[r18] = r0
            goto L_0x00ca
        L_0x00b5:
            r1 = 3
            if (r0 != r1) goto L_0x00c8
            int r0 = r17 << 6
            int r1 = r18 + 1
            int r2 = r0 >> 16
            byte r2 = (byte) r2
            r13[r18] = r2
            int r18 = r18 + 2
            int r0 = r0 >> 8
            byte r0 = (byte) r0
            r13[r1] = r0
        L_0x00c8:
            r1 = r18
        L_0x00ca:
            if (r1 != r14) goto L_0x00cd
            return r13
        L_0x00cd:
            byte[] r0 = new byte[r1]
            r2 = 5
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x012f }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x012f }
            r4[r6] = r1     // Catch:{ all -> 0x012f }
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x012f }
            r8 = 3
            r4[r8] = r2     // Catch:{ all -> 0x012f }
            r4[r5] = r0     // Catch:{ all -> 0x012f }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x012f }
            r4[r7] = r2     // Catch:{ all -> 0x012f }
            r4[r1] = r13     // Catch:{ all -> 0x012f }
            java.lang.String r1 = "郝Ѣ䶴ꍞ㱺䷅薽蔻譑ꅘ㉪렂峜"
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x012f }
            int r2 = r2 >> 16
            int r2 = r2 + 16
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x012f }
            f(r1, r2, r8)     // Catch:{ all -> 0x012f }
            r1 = 0
            r2 = r8[r1]     // Catch:{ all -> 0x012f }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x012f }
            java.lang.Class r1 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x012f }
            java.lang.String r2 = "驟旸鴬诅龖㶆䳣ꌡ"
            int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x012f }
            int r8 = r8 >> 8
            int r8 = r8 + r12
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x012f }
            f(r2, r8, r9)     // Catch:{ all -> 0x012f }
            r2 = 0
            r8 = r9[r2]     // Catch:{ all -> 0x012f }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x012f }
            r9 = 5
            java.lang.Class[] r9 = new java.lang.Class[r9]     // Catch:{ all -> 0x012f }
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            r9[r2] = r10     // Catch:{ all -> 0x012f }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x012f }
            r9[r7] = r2     // Catch:{ all -> 0x012f }
            r9[r5] = r10     // Catch:{ all -> 0x012f }
            r5 = 3
            r9[r5] = r2     // Catch:{ all -> 0x012f }
            r9[r6] = r2     // Catch:{ all -> 0x012f }
            java.lang.reflect.Method r1 = r1.getMethod(r8, r9)     // Catch:{ all -> 0x012f }
            r1.invoke(r3, r4)     // Catch:{ all -> 0x012f }
            return r0
        L_0x012f:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0137
            throw r1
        L_0x0137:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rb.a(java.lang.String):byte[]");
    }

    public static String d(byte[] bArr) {
        return d(bArr, f12977a);
    }

    public static void e() {
        f12979c = 42746;
        f12981e = 8373;
        f12978b = 'Q';
        f12980d = 53449;
    }

    private static void f(String str, int i6, Object[] objArr) {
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
                    int i13 = (c10 + i11) ^ ((c10 << 4) + ((char) ((int) (((long) f12978b) ^ -3091661611424409753L))));
                    int i14 = c10 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f12980d);
                        objArr2[2] = Integer.valueOf(i14);
                        objArr2[i9] = Integer.valueOf(i13);
                        objArr2[0] = Integer.valueOf(c9);
                        Object c11 = jf.c(1517008257);
                        if (c11 == null) {
                            int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 96;
                            Class[] clsArr = new Class[4];
                            Class cls = Integer.TYPE;
                            clsArr[0] = cls;
                            clsArr[i9] = cls;
                            clsArr[2] = cls;
                            clsArr[3] = cls;
                            c11 = jf.c(Drawable.resolveOpacity(0, 0) + 24, (char) (636 - (ViewConfiguration.getPressedStateDuration() >> 16)), edgeSlop, -1963920977, false, "x", clsArr);
                        }
                        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                        cArr3[i9] = charValue;
                        char c12 = cArr3[0];
                        char[] cArr4 = cArr;
                        int i15 = (charValue + i11) ^ ((charValue << 4) + ((char) ((int) (((long) f12979c) ^ -3091661611424409753L))));
                        int i16 = charValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(f12981e);
                        objArr3[2] = Integer.valueOf(i16);
                        objArr3[1] = Integer.valueOf(i15);
                        objArr3[0] = Integer.valueOf(c12);
                        Object c13 = jf.c(1517008257);
                        if (c13 == null) {
                            int blue = Color.blue(0) + 96;
                            Class cls2 = Integer.TYPE;
                            c13 = jf.c(24 - (ViewConfiguration.getEdgeSlop() >> 16), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 636), blue, -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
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
                int i17 = hiVar.f11810a;
                cArr2[i17] = cArr3[0];
                cArr2[i17 + 1] = cArr3[1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = hiVar;
                objArr4[0] = hiVar;
                Object c14 = jf.c(-1573561634);
                if (c14 == null) {
                    int windowTouchSlop = 24 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    char bitsPerPixel = (char) (11926 - ImageFormat.getBitsPerPixel(0));
                    int i18 = 1972 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    byte b9 = (byte) 0;
                    byte b10 = (byte) b9;
                    String $$c = $$c(b9, b10, (byte) b10);
                    Class<Object> cls3 = Object.class;
                    c14 = jf.c(windowTouchSlop, bitsPerPixel, i18, 1924013808, false, $$c, new Class[]{cls3, cls3});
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

    public static void init$0() {
        $$a = new byte[]{101, -51, 30, 89};
        $$b = 137;
    }

    private static String d(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[(((bArr.length + 2) / 3) << 2)];
        int length = bArr.length - (bArr.length % 3);
        int i6 = 0;
        for (int i9 = 0; i9 < length; i9 += 3) {
            bArr3[i6] = bArr2[(bArr[i9] & 255) >> 2];
            int i10 = i9 + 1;
            bArr3[i6 + 1] = bArr2[((bArr[i9] & 3) << 4) | ((bArr[i10] & 255) >> 4)];
            int i11 = i6 + 3;
            int i12 = i9 + 2;
            bArr3[i6 + 2] = bArr2[((bArr[i10] & 15) << 2) | ((bArr[i12] & 255) >> 6)];
            i6 += 4;
            bArr3[i11] = bArr2[bArr[i12] & 63];
        }
        int length2 = bArr.length % 3;
        if (length2 == 1) {
            bArr3[i6] = bArr2[(bArr[length] & 255) >> 2];
            bArr3[i6 + 1] = bArr2[(bArr[length] & 3) << 4];
            bArr3[i6 + 2] = 61;
            bArr3[i6 + 3] = 61;
        } else if (length2 == 2) {
            bArr3[i6] = bArr2[(bArr[length] & 255) >> 2];
            int i13 = length + 1;
            bArr3[i6 + 1] = bArr2[((bArr[i13] & 255) >> 4) | ((bArr[length] & 3) << 4)];
            bArr3[i6 + 2] = bArr2[(bArr[i13] & 15) << 2];
            bArr3[i6 + 3] = 61;
        }
        try {
            return new String(bArr3, "US-ASCII");
        } catch (UnsupportedEncodingException e9) {
            throw new AssertionError(e9);
        }
    }
}
