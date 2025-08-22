package com.facetec.sdk;

import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;

final class rj {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: f  reason: collision with root package name */
    private static long f13016f = -2903899044647999177L;

    /* renamed from: h  reason: collision with root package name */
    private static char f13017h = 10907;

    /* renamed from: i  reason: collision with root package name */
    private static int f13018i = 1411967287;

    /* renamed from: a  reason: collision with root package name */
    boolean f13019a;

    /* renamed from: b  reason: collision with root package name */
    boolean f13020b;

    /* renamed from: c  reason: collision with root package name */
    int f13021c;

    /* renamed from: d  reason: collision with root package name */
    int f13022d;

    /* renamed from: e  reason: collision with root package name */
    final byte[] f13023e;

    /* renamed from: g  reason: collision with root package name */
    rj f13024g;
    rj j;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r5, int r6, short r7) {
        /*
            int r5 = r5 * 2
            int r0 = r5 + 1
            int r6 = r6 * 2
            int r6 = 83 - r6
            int r7 = r7 + 4
            byte[] r1 = $$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L_0x0014
            r4 = 0
            r3 = r5
            goto L_0x0026
        L_0x0014:
            r3 = 0
        L_0x0015:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L_0x0024
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L_0x0024:
            byte r3 = r1[r7]
        L_0x0026:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L_0x0015
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rj.$$c(byte, int, short):java.lang.String");
    }

    static {
        init$0();
    }

    public rj() {
        this.f13023e = new byte[8192];
        this.f13020b = true;
        this.f13019a = false;
    }

    public static void init$0() {
        $$a = new byte[]{18, -109, 83, -16};
        $$b = 34;
    }

    /* JADX WARNING: type inference failed for: r30v0, types: [java.lang.String] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void k(int r26, java.lang.String r27, char r28, java.lang.String r29, java.lang.String r30, java.lang.Object[] r31) {
        /*
            r0 = 3
            r1 = 2
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            if (r30 == 0) goto L_0x000d
            char[] r5 = r30.toCharArray()
            goto L_0x000f
        L_0x000d:
            r5 = r30
        L_0x000f:
            char[] r5 = (char[]) r5
            if (r29 == 0) goto L_0x0018
            char[] r6 = r29.toCharArray()
            goto L_0x001a
        L_0x0018:
            r6 = r29
        L_0x001a:
            char[] r6 = (char[]) r6
            if (r27 == 0) goto L_0x0023
            char[] r7 = r27.toCharArray()
            goto L_0x0025
        L_0x0023:
            r7 = r27
        L_0x0025:
            char[] r7 = (char[]) r7
            com.facetec.sdk.he r8 = new com.facetec.sdk.he
            r8.<init>()
            int r9 = r6.length
            char[] r10 = new char[r9]
            int r11 = r7.length
            char[] r12 = new char[r11]
            java.lang.System.arraycopy(r6, r2, r10, r2, r9)
            java.lang.System.arraycopy(r7, r2, r12, r2, r11)
            char r6 = r10[r2]
            r6 = r6 ^ r28
            char r6 = (char) r6
            r10[r2] = r6
            char r6 = r12[r1]
            r7 = r26
            char r7 = (char) r7
            int r6 = r6 + r7
            char r6 = (char) r6
            r12[r1] = r6
            int r6 = r5.length
            char[] r7 = new char[r6]
            r8.f11801c = r2
        L_0x004d:
            int r9 = r8.f11801c
            if (r9 >= r6) goto L_0x0205
            java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch:{ all -> 0x0089 }
            r9[r2] = r8     // Catch:{ all -> 0x0089 }
            r11 = 1595978595(0x5f20b363, float:1.1579708E19)
            java.lang.Object r11 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x0089 }
            java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
            if (r11 != 0) goto L_0x008c
            int r11 = android.text.TextUtils.getCapsMode(r4, r2, r2)     // Catch:{ all -> 0x0089 }
            int r14 = 24 - r11
            int r11 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ all -> 0x0089 }
            r15 = 36130(0x8d22, float:5.0629E-41)
            int r11 = r11 + r15
            char r15 = (char) r11     // Catch:{ all -> 0x0089 }
            r11 = 48
            int r11 = android.text.TextUtils.indexOf(r4, r11, r2)     // Catch:{ all -> 0x0089 }
            int r16 = 119 - r11
            java.lang.String r19 = "N"
            java.lang.Class[] r11 = new java.lang.Class[r3]     // Catch:{ all -> 0x0089 }
            r11[r2] = r13     // Catch:{ all -> 0x0089 }
            r17 = -1883506867(0xffffffff8fbbf74d, float:-1.853488E-29)
            r18 = 0
            r20 = r11
            java.lang.Object r11 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x0089 }
            goto L_0x008c
        L_0x0089:
            r0 = move-exception
            goto L_0x01fd
        L_0x008c:
            java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11     // Catch:{ all -> 0x0089 }
            r14 = 0
            java.lang.Object r9 = r11.invoke(r14, r9)     // Catch:{ all -> 0x0089 }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x0089 }
            int r9 = r9.intValue()     // Catch:{ all -> 0x0089 }
            java.lang.Object[] r11 = new java.lang.Object[r3]     // Catch:{ all -> 0x0089 }
            r11[r2] = r8     // Catch:{ all -> 0x0089 }
            r15 = 2112844323(0x7def7223, float:3.9784765E37)
            java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x0089 }
            r16 = 0
            if (r15 != 0) goto L_0x00dd
            r15 = 0
            float r18 = android.util.TypedValue.complexToFraction(r2, r15, r15)     // Catch:{ all -> 0x0089 }
            int r15 = (r18 > r15 ? 1 : (r18 == r15 ? 0 : -1))
            int r18 = r15 + 24
            int r15 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ all -> 0x0089 }
            char r15 = (char) r15     // Catch:{ all -> 0x0089 }
            long r19 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0089 }
            int r1 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            int r1 = 523 - r1
            byte r14 = (byte) r2     // Catch:{ all -> 0x0089 }
            int r2 = r14 + 3
            byte r2 = (byte) r2     // Catch:{ all -> 0x0089 }
            int r0 = r2 + -4
            byte r0 = (byte) r0     // Catch:{ all -> 0x0089 }
            java.lang.String r23 = $$c(r14, r2, r0)     // Catch:{ all -> 0x0089 }
            java.lang.Class[] r0 = new java.lang.Class[r3]     // Catch:{ all -> 0x0089 }
            r2 = 0
            r0[r2] = r13     // Catch:{ all -> 0x0089 }
            r21 = -1384892915(0xffffffffad74360d, float:-1.3881796E-11)
            r22 = 0
            r19 = r15
            r20 = r1
            r24 = r0
            java.lang.Object r15 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0089 }
        L_0x00dd:
            java.lang.reflect.Method r15 = (java.lang.reflect.Method) r15     // Catch:{ all -> 0x0089 }
            r0 = 0
            java.lang.Object r1 = r15.invoke(r0, r11)     // Catch:{ all -> 0x0089 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0089 }
            int r0 = r1.intValue()     // Catch:{ all -> 0x0089 }
            int r1 = r8.f11801c
            int r1 = r1 % 4
            char r1 = r10[r1]
            int r1 = r1 * 32718
            char r2 = r12[r9]
            r11 = 3
            java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ all -> 0x0089 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0089 }
            r11 = 2
            r14[r11] = r2     // Catch:{ all -> 0x0089 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0089 }
            r14[r3] = r1     // Catch:{ all -> 0x0089 }
            r1 = 0
            r14[r1] = r8     // Catch:{ all -> 0x0089 }
            r1 = 377803504(0x1684d2f0, float:2.145887E-25)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0089 }
            if (r1 != 0) goto L_0x0154
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0089 }
            int r1 = r1 >> 16
            int r18 = 24 - r1
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0089 }
            int r1 = r1 >> 16
            r2 = 65173(0xfe95, float:9.1327E-41)
            int r2 = r2 - r1
            char r1 = (char) r2     // Catch:{ all -> 0x0089 }
            int r2 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0089 }
            int r2 = r2 >> 8
            int r2 = 713 - r2
            r11 = 0
            byte r15 = (byte) r11     // Catch:{ all -> 0x0089 }
            byte r11 = (byte) r15     // Catch:{ all -> 0x0089 }
            r25 = r4
            int r4 = r11 + -1
            byte r4 = (byte) r4     // Catch:{ all -> 0x0089 }
            java.lang.String r23 = $$c(r15, r11, r4)     // Catch:{ all -> 0x0089 }
            r4 = 3
            java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x0089 }
            r4 = 0
            r11[r4] = r13     // Catch:{ all -> 0x0089 }
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0089 }
            r11[r3] = r4     // Catch:{ all -> 0x0089 }
            r13 = 2
            r11[r13] = r4     // Catch:{ all -> 0x0089 }
            r21 = -971008290(0xffffffffc61f96de, float:-10213.717)
            r22 = 0
            r19 = r1
            r20 = r2
            r24 = r11
            java.lang.Object r1 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0089 }
            goto L_0x0156
        L_0x0154:
            r25 = r4
        L_0x0156:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0089 }
            r2 = 0
            r1.invoke(r2, r14)     // Catch:{ all -> 0x0089 }
            char r1 = r10[r0]
            int r1 = r1 * 32718
            char r2 = r12[r9]
            r4 = 2
            java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch:{ all -> 0x0089 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0089 }
            r9[r3] = r2     // Catch:{ all -> 0x0089 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0089 }
            r2 = 0
            r9[r2] = r1     // Catch:{ all -> 0x0089 }
            r1 = 860370357(0x334835b5, float:4.6614975E-8)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0089 }
            if (r1 != 0) goto L_0x01b7
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0089 }
            int r1 = r1 >> 16
            int r18 = r1 + 24
            int r1 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0089 }
            int r1 = r1 >> 8
            char r1 = (char) r1     // Catch:{ all -> 0x0089 }
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r16)     // Catch:{ all -> 0x0089 }
            int r2 = r2 + 617
            r4 = 0
            byte r11 = (byte) r4     // Catch:{ all -> 0x0089 }
            r13 = 2
            int r14 = r11 + 2
            byte r14 = (byte) r14     // Catch:{ all -> 0x0089 }
            r15 = 3
            int r3 = r14 + -3
            byte r3 = (byte) r3     // Catch:{ all -> 0x0089 }
            java.lang.String r23 = $$c(r11, r14, r3)     // Catch:{ all -> 0x0089 }
            java.lang.Class[] r3 = new java.lang.Class[r13]     // Catch:{ all -> 0x0089 }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0089 }
            r3[r4] = r11     // Catch:{ all -> 0x0089 }
            r4 = 1
            r3[r4] = r11     // Catch:{ all -> 0x0089 }
            r21 = -472682085(0xffffffffe3d3719b, float:-7.800898E21)
            r22 = 0
            r19 = r1
            r20 = r2
            r24 = r3
            java.lang.Object r1 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0089 }
            goto L_0x01b9
        L_0x01b7:
            r13 = 2
            r15 = 3
        L_0x01b9:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0089 }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r9)     // Catch:{ all -> 0x0089 }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x0089 }
            char r1 = r1.charValue()     // Catch:{ all -> 0x0089 }
            r12[r0] = r1
            char r1 = r8.f11800b
            r10[r0] = r1
            int r0 = r8.f11801c
            char r2 = r5[r0]
            r1 = r1 ^ r2
            long r1 = (long) r1
            long r3 = f13016f
            r17 = -2903899044647999177(0xd7b347345428e937, double:-2.967177653669072E114)
            long r3 = r3 ^ r17
            long r1 = r1 ^ r3
            int r3 = f13018i
            long r3 = (long) r3
            long r3 = r3 ^ r17
            int r4 = (int) r3
            long r3 = (long) r4
            long r1 = r1 ^ r3
            char r3 = f13017h
            long r3 = (long) r3
            long r3 = r3 ^ r17
            int r4 = (int) r3
            char r3 = (char) r4
            long r3 = (long) r3
            long r1 = r1 ^ r3
            int r2 = (int) r1
            char r1 = (char) r2
            r7[r0] = r1
            r1 = 1
            int r0 = r0 + r1
            r8.f11801c = r0
            r4 = r25
            r0 = 3
            r1 = 2
            r2 = 0
            r3 = 1
            goto L_0x004d
        L_0x01fd:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0204
            throw r1
        L_0x0204:
            throw r0
        L_0x0205:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r7)
            r1 = 0
            r31[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.rj.k(int, java.lang.String, char, java.lang.String, java.lang.String, java.lang.Object[]):void");
    }

    public final rj a(rj rjVar) {
        rjVar.f13024g = this;
        rjVar.j = this.j;
        this.j.f13024g = rjVar;
        this.j = rjVar;
        return rjVar;
    }

    public final rj d() {
        rj rjVar = this.j;
        rj rjVar2 = rjVar != this ? rjVar : null;
        rj rjVar3 = this.f13024g;
        rjVar3.j = rjVar;
        this.j.f13024g = rjVar3;
        this.j = null;
        this.f13024g = null;
        return rjVar2;
    }

    public final rj e() {
        this.f13019a = true;
        return new rj(this.f13023e, this.f13021c, this.f13022d);
    }

    public rj(byte[] bArr, int i6, int i9) {
        this.f13023e = bArr;
        this.f13021c = i6;
        this.f13022d = i9;
        this.f13019a = true;
        this.f13020b = false;
    }

    public final void d(rj rjVar, int i6) {
        rj rjVar2 = rjVar;
        if (rjVar2.f13020b) {
            int i9 = rjVar2.f13022d;
            Class cls = Object.class;
            if (i9 + i6 > 8192) {
                if (!rjVar2.f13019a) {
                    int i10 = rjVar2.f13021c;
                    if ((i9 + i6) - i10 <= 8192) {
                        Object obj = rjVar2.f13023e;
                        try {
                            Object[] objArr = new Object[5];
                            objArr[4] = Integer.valueOf(i9 - i10);
                            objArr[3] = 0;
                            objArr[2] = obj;
                            objArr[1] = Integer.valueOf(i10);
                            objArr[0] = obj;
                            Object[] objArr2 = new Object[1];
                            k(TextUtils.getTrimmedLength(""), "\u0000\u0000\u0000\u0000", (char) (TextUtils.indexOf("", '0', 0) + 1133), "ᑼ谍永輄", "✢焊?쁤상⃬寻웴昞옢㐝绷駖", objArr2);
                            Class<?> cls2 = Class.forName((String) objArr2[0]);
                            Object[] objArr3 = new Object[1];
                            k(-417322679 - TextUtils.indexOf("", '0', 0), "\u0000\u0000\u0000\u0000", (char) Drawable.resolveOpacity(0, 0), "䫬 죧", "潔罓ཋ괱蓻䚅㜫道", objArr3);
                            Class cls3 = Integer.TYPE;
                            cls2.getMethod((String) objArr3[0], new Class[]{cls, cls3, cls, cls3, cls3}).invoke((Object) null, objArr);
                            rjVar2.f13022d -= rjVar2.f13021c;
                            rjVar2.f13021c = 0;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th;
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            Object obj2 = this.f13023e;
            int i11 = this.f13021c;
            Object obj3 = rjVar2.f13023e;
            int i12 = rjVar2.f13022d;
            Object[] objArr4 = new Object[5];
            objArr4[4] = Integer.valueOf(i6);
            objArr4[3] = Integer.valueOf(i12);
            objArr4[2] = obj3;
            objArr4[1] = Integer.valueOf(i11);
            objArr4[0] = obj2;
            Object[] objArr5 = new Object[1];
            k((Process.getThreadPriority(0) + 20) >> 6, "\u0000\u0000\u0000\u0000", (char) (View.resolveSize(0, 0) + 1132), "ᑼ谍永輄", "✢焊?쁤상⃬寻웴昞옢㐝绷駖", objArr5);
            Class<?> cls4 = Class.forName((String) objArr5[0]);
            Object[] objArr6 = new Object[1];
            k((ViewConfiguration.getLongPressTimeout() >> 16) - 417322678, "\u0000\u0000\u0000\u0000", (char) (ViewConfiguration.getEdgeSlop() >> 16), "䫬 죧", "潔罓ཋ괱蓻䚅㜫道", objArr6);
            Class cls5 = Integer.TYPE;
            cls4.getMethod((String) objArr6[0], new Class[]{cls, cls5, cls, cls5, cls5}).invoke((Object) null, objArr4);
            rjVar2.f13022d += i6;
            this.f13021c += i6;
            return;
        }
        throw new IllegalArgumentException();
    }
}
