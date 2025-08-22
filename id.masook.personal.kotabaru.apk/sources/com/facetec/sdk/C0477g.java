package com.facetec.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.on;

/* renamed from: com.facetec.sdk.g  reason: case insensitive filesystem */
final class C0477g {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static int f11452a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static final og f11453b;

    /* renamed from: c  reason: collision with root package name */
    private static long f11454c;

    /* renamed from: d  reason: collision with root package name */
    private static char[] f11455d;

    /* renamed from: e  reason: collision with root package name */
    private static char[] f11456e;

    /* renamed from: f  reason: collision with root package name */
    private static int f11457f = 1;

    /* renamed from: h  reason: collision with root package name */
    private static int f11458h;

    /* renamed from: i  reason: collision with root package name */
    private static int f11459i = 1;

    /* renamed from: com.facetec.sdk.g$b */
    public static class b extends Exception {

        /* renamed from: a  reason: collision with root package name */
        public static int f11460a;

        /* renamed from: d  reason: collision with root package name */
        public static int f11461d;

        public b(String str) {
            super(str);
        }

        public static int d() {
            int i6 = f11461d;
            int i9 = i6 % 9470106;
            f11461d = i6 + 1;
            if (i9 != 0) {
                return f11460a;
            }
            int myPid = Process.myPid();
            f11460a = myPid;
            return myPid;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(int r6, int r7, byte r8) {
        /*
            int r6 = r6 * 2
            int r6 = 1 - r6
            byte[] r0 = $$a
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r8 = 119 - r8
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r4 = 0
            r3 = r8
            r8 = r6
            goto L_0x0025
        L_0x0015:
            r3 = 0
        L_0x0016:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r6) goto L_0x0023
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0023:
            byte r3 = r0[r7]
        L_0x0025:
            int r8 = r8 + r3
            int r7 = r7 + 1
            r3 = r4
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0477g.$$c(int, int, byte):java.lang.String");
    }

    static {
        init$0();
        f11458h = 0;
        d();
        AudioTrack.getMaxVolume();
        ExpandableListView.getPackedPositionForGroup(0);
        Drawable.resolveOpacity(0, 0);
        Object[] objArr = new Object[1];
        j(new int[]{62, 31, 109, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001", objArr);
        f11453b = og.a(((String) objArr[0]).intern());
        int i6 = f11459i + 107;
        f11458h = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public static on a(Context context, String str, Object obj) {
        int i6 = f11457f + 115;
        f11452a = i6 % 128;
        if (i6 % 2 == 0) {
            return d(context, str, obj, Boolean.TRUE);
        }
        d(context, str, obj, Boolean.TRUE);
        throw null;
    }

    public static on.c c(Context context, String str) {
        int i6 = f11452a + 43;
        f11457f = i6 % 128;
        if (i6 % 2 != 0) {
            return d(context, str, Boolean.TRUE);
        }
        on.c d9 = d(context, str, Boolean.TRUE);
        int i9 = 78 / 0;
        return d9;
    }

    public static on d(Context context, String str, Object obj, Boolean bool) {
        on a3 = d(context, str, bool).e(om.a(f11453b, new ec().d().e().c(obj))).a();
        f11452a = (f11457f + 35) % 128;
        return a3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0157, code lost:
        r1[r3] = (char) ((int) r7[r3]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r0 = new java.lang.Object[2];
        r0[1] = r6;
        r0[0] = r6;
        r1 = com.facetec.sdk.jf.c(-16574455);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x016a, code lost:
        if (r1 != null) goto L_0x01a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x016c, code lost:
        r1 = (byte) 0;
        r3 = (byte) r1;
        r1 = com.facetec.sdk.jf.c((android.view.ViewConfiguration.getFadingEdgeLength() >> 16) + 24, (char) (44502 - (android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16)), (android.os.SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (android.os.SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 1661, 798514215, false, $$c(r1, r3, (byte) (3 + r3)), new java.lang.Class[]{r14, r14});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x01a1, code lost:
        ((java.lang.reflect.Method) r1).invoke((java.lang.Object) null, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x01a6, code lost:
        throw null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void g(int r26, int r27, char r28, java.lang.Object[] r29) {
        /*
            r0 = r27
            r1 = 4
            r2 = 3
            r4 = 1
            r5 = 0
            com.facetec.sdk.gx r6 = new com.facetec.sdk.gx
            r6.<init>()
            long[] r7 = new long[r0]
            r6.f11764b = r5
            int r8 = $10
            int r8 = r8 + 45
            int r8 = r8 % 128
            $11 = r8
        L_0x0017:
            int r8 = r6.f11764b
            r13 = 0
            java.lang.Class<java.lang.Object> r14 = java.lang.Object.class
            if (r8 >= r0) goto L_0x0143
            int r15 = $11
            int r15 = r15 + 43
            int r15 = r15 % 128
            $10 = r15
            char[] r15 = f11455d
            int r16 = r26 + r8
            char r15 = r15[r16]
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ all -> 0x0073 }
            java.lang.Object[] r11 = new java.lang.Object[r4]     // Catch:{ all -> 0x0073 }
            r11[r5] = r15     // Catch:{ all -> 0x0073 }
            r15 = -1537301439(0xffffffffa45ea441, float:-4.8277705E-17)
            java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x0073 }
            if (r15 != 0) goto L_0x0076
            java.lang.String r15 = ""
            r9 = 48
            int r9 = android.text.TextUtils.indexOf(r15, r9, r5, r5)     // Catch:{ all -> 0x0073 }
            int r19 = 23 - r9
            int r9 = android.view.View.combineMeasuredStates(r5, r5)     // Catch:{ all -> 0x0073 }
            char r9 = (char) r9     // Catch:{ all -> 0x0073 }
            int r10 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0073 }
            int r10 = r10 >> 24
            int r10 = 855 - r10
            byte r15 = (byte) r5     // Catch:{ all -> 0x0073 }
            byte r12 = (byte) r15     // Catch:{ all -> 0x0073 }
            r3 = r12 | 12
            byte r3 = (byte) r3     // Catch:{ all -> 0x0073 }
            java.lang.String r24 = $$c(r15, r12, r3)     // Catch:{ all -> 0x0073 }
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x0073 }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0073 }
            r3[r5] = r12     // Catch:{ all -> 0x0073 }
            r22 = 1959125103(0x74c5e06f, float:1.2541925E32)
            r23 = 0
            r20 = r9
            r21 = r10
            r25 = r3
            java.lang.Object r15 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0073 }
            goto L_0x0076
        L_0x0073:
            r0 = move-exception
            goto L_0x0203
        L_0x0076:
            java.lang.reflect.Method r15 = (java.lang.reflect.Method) r15     // Catch:{ all -> 0x0073 }
            java.lang.Object r3 = r15.invoke(r13, r11)     // Catch:{ all -> 0x0073 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0073 }
            r3.longValue()     // Catch:{ all -> 0x0073 }
            long r9 = (long) r8
            long r11 = f11454c
            java.lang.Object[] r15 = new java.lang.Object[r1]     // Catch:{ all -> 0x0073 }
            java.lang.Integer r19 = java.lang.Integer.valueOf(r28)     // Catch:{ all -> 0x0073 }
            r15[r2] = r19     // Catch:{ all -> 0x0073 }
            java.lang.Long r11 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x0073 }
            r12 = 2
            r15[r12] = r11     // Catch:{ all -> 0x0073 }
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x0073 }
            r15[r4] = r9     // Catch:{ all -> 0x0073 }
            r15[r5] = r3     // Catch:{ all -> 0x0073 }
            r3 = -1648189374(0xffffffff9dc2a042, float:-5.1517075E-21)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0073 }
            if (r3 != 0) goto L_0x00e1
            int r3 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0073 }
            int r3 = r3 >> 16
            int r19 = r3 + 23
            int r3 = android.graphics.Color.blue(r5)     // Catch:{ all -> 0x0073 }
            char r3 = (char) r3     // Catch:{ all -> 0x0073 }
            float r9 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0073 }
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            int r9 = r9 + 1899
            byte r10 = (byte) r5     // Catch:{ all -> 0x0073 }
            byte r11 = (byte) r10     // Catch:{ all -> 0x0073 }
            r12 = r11 | 7
            byte r12 = (byte) r12     // Catch:{ all -> 0x0073 }
            java.lang.String r24 = $$c(r10, r11, r12)     // Catch:{ all -> 0x0073 }
            java.lang.Class[] r10 = new java.lang.Class[r1]     // Catch:{ all -> 0x0073 }
            java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ all -> 0x0073 }
            r10[r5] = r11     // Catch:{ all -> 0x0073 }
            r10[r4] = r11     // Catch:{ all -> 0x0073 }
            r12 = 2
            r10[r12] = r11     // Catch:{ all -> 0x0073 }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0073 }
            r10[r2] = r11     // Catch:{ all -> 0x0073 }
            r22 = 1297736812(0x4d59e46c, float:2.28476608E8)
            r23 = 0
            r20 = r3
            r21 = r9
            r25 = r10
            java.lang.Object r3 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0073 }
        L_0x00e1:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0073 }
            java.lang.Object r3 = r3.invoke(r13, r15)     // Catch:{ all -> 0x0073 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0073 }
            long r9 = r3.longValue()     // Catch:{ all -> 0x0073 }
            r7[r8] = r9
            r3 = 2
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0073 }
            r8[r4] = r6     // Catch:{ all -> 0x0073 }
            r8[r5] = r6     // Catch:{ all -> 0x0073 }
            r3 = -16574455(0xffffffffff031809, float:-1.7425367E38)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0073 }
            if (r3 != 0) goto L_0x013c
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0073 }
            int r3 = r3 >> 16
            int r19 = r3 + 24
            long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x0073 }
            r11 = 0
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            r9 = 44502(0xadd6, float:6.236E-41)
            int r11 = r9 - r3
            char r3 = (char) r11     // Catch:{ all -> 0x0073 }
            int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0073 }
            int r9 = r9 >> 16
            int r9 = r9 + 1662
            byte r10 = (byte) r5     // Catch:{ all -> 0x0073 }
            byte r11 = (byte) r10     // Catch:{ all -> 0x0073 }
            int r12 = r11 + 3
            byte r12 = (byte) r12     // Catch:{ all -> 0x0073 }
            java.lang.String r24 = $$c(r10, r11, r12)     // Catch:{ all -> 0x0073 }
            r10 = 2
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0073 }
            r11[r5] = r14     // Catch:{ all -> 0x0073 }
            r11[r4] = r14     // Catch:{ all -> 0x0073 }
            r22 = 798514215(0x2f985c27, float:2.7714117E-10)
            r23 = 0
            r20 = r3
            r21 = r9
            r25 = r11
            java.lang.Object r3 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0073 }
        L_0x013c:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0073 }
            r3.invoke(r13, r8)     // Catch:{ all -> 0x0073 }
            goto L_0x0017
        L_0x0143:
            char[] r1 = new char[r0]
            r6.f11764b = r5
        L_0x0147:
            int r3 = r6.f11764b
            if (r3 >= r0) goto L_0x020b
            int r8 = $10
            int r8 = r8 + 95
            int r9 = r8 % 128
            $11 = r9
            r9 = 2
            int r8 = r8 % r9
            if (r8 != 0) goto L_0x01a7
            r10 = r7[r3]
            int r0 = (int) r10
            char r0 = (char) r0
            r1[r3] = r0
            java.lang.Object[] r0 = new java.lang.Object[r9]     // Catch:{ all -> 0x0073 }
            r0[r4] = r6     // Catch:{ all -> 0x0073 }
            r0[r5] = r6     // Catch:{ all -> 0x0073 }
            r1 = -16574455(0xffffffffff031809, float:-1.7425367E38)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0073 }
            if (r1 != 0) goto L_0x01a1
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0073 }
            int r1 = r1 >> 16
            int r6 = r1 + 24
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0073 }
            int r1 = r1 >> 16
            r3 = 44502(0xadd6, float:6.236E-41)
            int r11 = r3 - r1
            char r7 = (char) r11     // Catch:{ all -> 0x0073 }
            long r8 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0073 }
            r10 = 0
            int r1 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r8 = r1 + 1661
            byte r1 = (byte) r5     // Catch:{ all -> 0x0073 }
            byte r3 = (byte) r1     // Catch:{ all -> 0x0073 }
            int r2 = r2 + r3
            byte r2 = (byte) r2     // Catch:{ all -> 0x0073 }
            java.lang.String r11 = $$c(r1, r3, r2)     // Catch:{ all -> 0x0073 }
            r1 = 2
            java.lang.Class[] r12 = new java.lang.Class[r1]     // Catch:{ all -> 0x0073 }
            r12[r5] = r14     // Catch:{ all -> 0x0073 }
            r12[r4] = r14     // Catch:{ all -> 0x0073 }
            r9 = 798514215(0x2f985c27, float:2.7714117E-10)
            r10 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0073 }
        L_0x01a1:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0073 }
            r1.invoke(r13, r0)     // Catch:{ all -> 0x0073 }
            throw r13
        L_0x01a7:
            r10 = 0
            r8 = r7[r3]
            int r9 = (int) r8
            char r8 = (char) r9
            r1[r3] = r8
            r3 = 2
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0073 }
            r8[r4] = r6     // Catch:{ all -> 0x0073 }
            r8[r5] = r6     // Catch:{ all -> 0x0073 }
            r3 = -16574455(0xffffffffff031809, float:-1.7425367E38)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0073 }
            if (r9 != 0) goto L_0x01f8
            int r9 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0073 }
            int r9 = r9 >> 16
            int r17 = r9 + 24
            int r9 = android.graphics.Color.red(r5)     // Catch:{ all -> 0x0073 }
            r12 = 44502(0xadd6, float:6.236E-41)
            int r9 = r9 + r12
            char r9 = (char) r9     // Catch:{ all -> 0x0073 }
            int r15 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0073 }
            int r15 = r15 >> 16
            int r15 = 1662 - r15
            byte r3 = (byte) r5     // Catch:{ all -> 0x0073 }
            byte r10 = (byte) r3     // Catch:{ all -> 0x0073 }
            int r11 = r10 + 3
            byte r11 = (byte) r11     // Catch:{ all -> 0x0073 }
            java.lang.String r22 = $$c(r3, r10, r11)     // Catch:{ all -> 0x0073 }
            r3 = 2
            java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch:{ all -> 0x0073 }
            r10[r5] = r14     // Catch:{ all -> 0x0073 }
            r10[r4] = r14     // Catch:{ all -> 0x0073 }
            r20 = 798514215(0x2f985c27, float:2.7714117E-10)
            r21 = 0
            r18 = r9
            r19 = r15
            r23 = r10
            java.lang.Object r9 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0073 }
            goto L_0x01fc
        L_0x01f8:
            r3 = 2
            r12 = 44502(0xadd6, float:6.236E-41)
        L_0x01fc:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0073 }
            r9.invoke(r13, r8)     // Catch:{ all -> 0x0073 }
            goto L_0x0147
        L_0x0203:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x020a
            throw r1
        L_0x020a:
            throw r0
        L_0x020b:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r29[r5] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0477g.g(int, int, char, java.lang.Object[]):void");
    }

    public static void init$0() {
        $$a = new byte[]{75, 105, 38, 113};
        $$b = 57;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v15, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: java.lang.String} */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003f, code lost:
        r12 = r9.length;
        r13 = new char[r12];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0042, code lost:
        r14 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0044, code lost:
        r12 = r9.length;
        r13 = new char[r12];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0048, code lost:
        if (r14 >= r12) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r1 = new java.lang.Object[r3];
        r1[r2] = java.lang.Integer.valueOf(r9[r14]);
        r15 = com.facetec.sdk.jf.c(127723732);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005b, code lost:
        if (r15 != null) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005d, code lost:
        r11 = (byte) r2;
        r2 = (byte) r11;
        r15 = com.facetec.sdk.jf.c(30 - android.text.TextUtils.lastIndexOf("", r10), (char) ((android.view.ViewConfiguration.getScrollBarSize() >> 8) + 16304), 1100 - android.graphics.Color.green(r2), -687362822, false, $$c(r11, r2, (byte) (r2 + 5)), new java.lang.Class[]{java.lang.Integer.TYPE});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0095, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a5, code lost:
        r13[r14] = ((java.lang.Character) ((java.lang.reflect.Method) r15).invoke((java.lang.Object) null, r1)).charValue();
        r14 = r14 + 1;
        r2 = 0;
        r3 = 1;
        r10 = '0';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00af, code lost:
        r9 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00b0, code lost:
        r1 = new char[r6];
        java.lang.System.arraycopy(r9, r5, r1, 0, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b6, code lost:
        if (r0 == null) goto L_0x01fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00b8, code lost:
        r3 = new char[r6];
        r4.f11799a = 0;
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00bd, code lost:
        r5 = r4.f11799a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00bf, code lost:
        if (r5 >= r6) goto L_0x01fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c1, code lost:
        r9 = $10 + 47;
        $11 = r9 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00cb, code lost:
        if ((r9 % 2) != 0) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00cd, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00d0, code lost:
        if (r0[r5] != 1) goto L_0x00d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00d6, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00d9, code lost:
        if (r0[r5] != 1) goto L_0x00d3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00db, code lost:
        r9 = r1[r5];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r12 = new java.lang.Object[2];
        r12[r10] = java.lang.Integer.valueOf(r2);
        r12[0] = java.lang.Integer.valueOf(r9);
        r2 = com.facetec.sdk.jf.c(1156791717);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f4, code lost:
        if (r2 != null) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0013, code lost:
        if (r0 != null) goto L_0x0018;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00f6, code lost:
        r18 = 48 - (android.view.KeyEvent.getMaxKeyCode() >> 16);
        r9 = java.lang.Integer.TYPE;
        r2 = com.facetec.sdk.jf.c(23 - ((byte) android.view.KeyEvent.getModifierMetaStateMask()), (char) ((android.os.Process.getThreadPriority(0) + 20) >> 6), r18, -1805092469, false, "s", new java.lang.Class[]{r9, r9});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x013a, code lost:
        r3[r5] = ((java.lang.Character) ((java.lang.reflect.Method) r2).invoke((java.lang.Object) null, r12)).charValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x013d, code lost:
        r9 = r1[r5];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        r12 = new java.lang.Object[2];
        r12[1] = java.lang.Integer.valueOf(r2);
        r12[0] = java.lang.Integer.valueOf(r9);
        r2 = com.facetec.sdk.jf.c(-618215645);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0157, code lost:
        if (r2 != null) goto L_0x018b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0159, code lost:
        r18 = -16777168 - android.graphics.Color.rgb(0, 0, 0);
        r11 = java.lang.Integer.TYPE;
        r2 = com.facetec.sdk.jf.c(android.view.KeyEvent.normalizeMetaState(0) + 24, (char) ((android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), r18, 196969229, false, "q", new java.lang.Class[]{r11, r11});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0016, code lost:
        if (r0 == null) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0198, code lost:
        r3[r5] = ((java.lang.Character) ((java.lang.reflect.Method) r2).invoke((java.lang.Object) null, r12)).charValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x019a, code lost:
        r2 = r3[r4.f11799a];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        r9 = new java.lang.Object[2];
        r9[1] = r4;
        r9[0] = r4;
        r11 = com.facetec.sdk.jf.c(-1772808291);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x01ae, code lost:
        if (r11 != null) goto L_0x01eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01b0, code lost:
        r16 = 24 - (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1));
        r11 = (char) (android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1));
        r13 = (byte) 0;
        r14 = (byte) r13;
        r21 = $$c(r13, r14, (byte) r14);
        r13 = java.lang.Object.class;
        r11 = com.facetec.sdk.jf.c(r16, r11, 617 - (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16), 1187926963, false, r21, new java.lang.Class[]{r13, r13});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01eb, code lost:
        ((java.lang.reflect.Method) r11).invoke((java.lang.Object) null, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01f3, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01f7, code lost:
        if (r1 != null) goto L_0x01f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x01f9, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        r0 = r0.getBytes("ISO-8859-1");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x01fa, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01fb, code lost:
        r1 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x01fc, code lost:
        if (r8 <= 0) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01fe, code lost:
        r0 = new char[r6];
        r2 = 0;
        java.lang.System.arraycopy(r1, 0, r0, 0, r6);
        r3 = r6 - r8;
        java.lang.System.arraycopy(r0, 0, r1, r3, r8);
        java.lang.System.arraycopy(r0, r8, r1, 0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x020c, code lost:
        r3 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0210, code lost:
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0212, code lost:
        if (r24 == true) goto L_0x0215;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0215, code lost:
        r0 = new char[r6];
        r4.f11799a = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0219, code lost:
        r2 = r4.f11799a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x021b, code lost:
        if (r2 >= r6) goto L_0x0229;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001e, code lost:
        r0 = (byte[]) r0;
        r4 = new com.facetec.sdk.hd();
        r5 = r23[0];
        r6 = r23[1];
        r7 = r23[2];
        r8 = r23[3];
        r9 = f11456e;
        r10 = '0';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x021d, code lost:
        r0[r2] = r1[(r6 - r2) - r3];
        r4.f11799a = r2 + r3;
        r3 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0229, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x022a, code lost:
        if (r7 <= 0) goto L_0x0247;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x022c, code lost:
        $11 = ($10 + 109) % 128;
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0235, code lost:
        r4.f11799a = r0;
        r0 = r4.f11799a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0239, code lost:
        if (r0 >= r6) goto L_0x0247;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x023b, code lost:
        r1[r0] = (char) (r1[r0] - r23[2]);
        r0 = r0 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0247, code lost:
        r26[0] = new java.lang.String(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x024f, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0032, code lost:
        if (r9 == null) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0034, code lost:
        r12 = $10 + 119;
        $11 = r12 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003d, code lost:
        if ((r12 % 2) != 0) goto L_0x0044;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void j(int[] r23, boolean r24, java.lang.String r25, java.lang.Object[] r26) {
        /*
            r0 = r25
            r1 = 2
            r2 = 0
            r3 = 1
            int r4 = $10
            int r4 = r4 + 91
            int r5 = r4 % 128
            $11 = r5
            int r4 = r4 % r1
            if (r4 != 0) goto L_0x0016
            r4 = 56
            int r4 = r4 / r2
            if (r0 == 0) goto L_0x001e
            goto L_0x0018
        L_0x0016:
            if (r0 == 0) goto L_0x001e
        L_0x0018:
            java.lang.String r4 = "ISO-8859-1"
            byte[] r0 = r0.getBytes(r4)
        L_0x001e:
            byte[] r0 = (byte[]) r0
            com.facetec.sdk.hd r4 = new com.facetec.sdk.hd
            r4.<init>()
            r5 = r23[r2]
            r6 = r23[r3]
            r7 = r23[r1]
            r8 = 3
            r8 = r23[r8]
            char[] r9 = f11456e
            r10 = 48
            if (r9 == 0) goto L_0x00b0
            int r12 = $10
            int r12 = r12 + 119
            int r13 = r12 % 128
            $11 = r13
            int r12 = r12 % r1
            if (r12 != 0) goto L_0x0044
            int r12 = r9.length
            char[] r13 = new char[r12]
        L_0x0042:
            r14 = 0
            goto L_0x0048
        L_0x0044:
            int r12 = r9.length
            char[] r13 = new char[r12]
            goto L_0x0042
        L_0x0048:
            if (r14 >= r12) goto L_0x00af
            char r15 = r9[r14]
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ all -> 0x0095 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ all -> 0x0095 }
            r1[r2] = r15     // Catch:{ all -> 0x0095 }
            r15 = 127723732(0x79ce8d4, float:2.3609115E-34)
            java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x0095 }
            if (r15 != 0) goto L_0x0098
            java.lang.String r15 = ""
            int r15 = android.text.TextUtils.lastIndexOf(r15, r10)     // Catch:{ all -> 0x0095 }
            int r16 = 30 - r15
            int r15 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0095 }
            int r15 = r15 >> 8
            int r15 = r15 + 16304
            char r15 = (char) r15     // Catch:{ all -> 0x0095 }
            int r10 = android.graphics.Color.green(r2)     // Catch:{ all -> 0x0095 }
            int r10 = 1100 - r10
            byte r11 = (byte) r2     // Catch:{ all -> 0x0095 }
            byte r2 = (byte) r11     // Catch:{ all -> 0x0095 }
            int r3 = r2 + 5
            byte r3 = (byte) r3     // Catch:{ all -> 0x0095 }
            java.lang.String r21 = $$c(r11, r2, r3)     // Catch:{ all -> 0x0095 }
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x0095 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0095 }
            r11 = 0
            r3[r11] = r2     // Catch:{ all -> 0x0095 }
            r19 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
            r20 = 0
            r17 = r15
            r18 = r10
            r22 = r3
            java.lang.Object r15 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0095 }
            goto L_0x0098
        L_0x0095:
            r0 = move-exception
            goto L_0x01f3
        L_0x0098:
            java.lang.reflect.Method r15 = (java.lang.reflect.Method) r15     // Catch:{ all -> 0x0095 }
            r2 = 0
            java.lang.Object r1 = r15.invoke(r2, r1)     // Catch:{ all -> 0x0095 }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x0095 }
            char r1 = r1.charValue()     // Catch:{ all -> 0x0095 }
            r13[r14] = r1
            r1 = 1
            int r14 = r14 + r1
            r1 = 2
            r2 = 0
            r3 = 1
            r10 = 48
            goto L_0x0048
        L_0x00af:
            r9 = r13
        L_0x00b0:
            char[] r1 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r9, r5, r1, r2, r6)
            if (r0 == 0) goto L_0x01fc
            char[] r3 = new char[r6]
            r4.f11799a = r2
            r2 = 0
        L_0x00bd:
            int r5 = r4.f11799a
            if (r5 >= r6) goto L_0x01fb
            int r9 = $10
            int r9 = r9 + 47
            int r10 = r9 % 128
            $11 = r10
            r10 = 2
            int r9 = r9 % r10
            if (r9 != 0) goto L_0x00d6
            byte r9 = r0[r5]
            r10 = 1
            if (r9 != r10) goto L_0x00d3
            goto L_0x00db
        L_0x00d3:
            r10 = 48
            goto L_0x013d
        L_0x00d6:
            r10 = 1
            byte r9 = r0[r5]
            if (r9 != r10) goto L_0x00d3
        L_0x00db:
            char r9 = r1[r5]
            r11 = 2
            java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0095 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0095 }
            r12[r10] = r2     // Catch:{ all -> 0x0095 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0095 }
            r9 = 0
            r12[r9] = r2     // Catch:{ all -> 0x0095 }
            r2 = 1156791717(0x44f33da5, float:1945.9264)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0095 }
            if (r2 != 0) goto L_0x012b
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0095 }
            byte r2 = (byte) r2     // Catch:{ all -> 0x0095 }
            int r16 = 23 - r2
            int r2 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0095 }
            int r2 = r2 + 20
            int r2 = r2 >> 6
            char r2 = (char) r2     // Catch:{ all -> 0x0095 }
            int r9 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0095 }
            int r9 = r9 >> 16
            r10 = 48
            int r18 = 48 - r9
            java.lang.String r21 = "s"
            r9 = 2
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x0095 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0095 }
            r13 = 0
            r11[r13] = r9     // Catch:{ all -> 0x0095 }
            r13 = 1
            r11[r13] = r9     // Catch:{ all -> 0x0095 }
            r19 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
            r20 = 0
            r17 = r2
            r22 = r11
            java.lang.Object r2 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0095 }
            goto L_0x012d
        L_0x012b:
            r10 = 48
        L_0x012d:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0095 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r12)     // Catch:{ all -> 0x0095 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0095 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0095 }
            r3[r5] = r2
            goto L_0x019a
        L_0x013d:
            char r9 = r1[r5]
            r11 = 2
            java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0095 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0095 }
            r11 = 1
            r12[r11] = r2     // Catch:{ all -> 0x0095 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0095 }
            r9 = 0
            r12[r9] = r2     // Catch:{ all -> 0x0095 }
            r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0095 }
            if (r2 != 0) goto L_0x018b
            int r2 = android.view.KeyEvent.normalizeMetaState(r9)     // Catch:{ all -> 0x0095 }
            int r16 = r2 + 24
            float r2 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0095 }
            r11 = 0
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            int r2 = r2 + -1
            char r2 = (char) r2     // Catch:{ all -> 0x0095 }
            int r11 = android.graphics.Color.rgb(r9, r9, r9)     // Catch:{ all -> 0x0095 }
            r13 = -16777168(0xffffffffff000030, float:-1.7014216E38)
            int r18 = r13 - r11
            java.lang.String r21 = "q"
            r11 = 2
            java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x0095 }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0095 }
            r13[r9] = r11     // Catch:{ all -> 0x0095 }
            r9 = 1
            r13[r9] = r11     // Catch:{ all -> 0x0095 }
            r19 = 196969229(0xbbd830d, float:7.2997335E-32)
            r20 = 0
            r17 = r2
            r22 = r13
            java.lang.Object r2 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0095 }
        L_0x018b:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0095 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r12)     // Catch:{ all -> 0x0095 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0095 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0095 }
            r3[r5] = r2
        L_0x019a:
            int r2 = r4.f11799a
            char r2 = r3[r2]
            r5 = 2
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0095 }
            r5 = 1
            r9[r5] = r4     // Catch:{ all -> 0x0095 }
            r5 = 0
            r9[r5] = r4     // Catch:{ all -> 0x0095 }
            r11 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
            java.lang.Object r11 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x0095 }
            if (r11 != 0) goto L_0x01eb
            double r11 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r5)     // Catch:{ all -> 0x0095 }
            r13 = 0
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r16 = 24 - r15
            long r11 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x0095 }
            r13 = 0
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            char r11 = (char) r15     // Catch:{ all -> 0x0095 }
            int r12 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0095 }
            int r12 = r12 >> 16
            int r12 = 617 - r12
            byte r13 = (byte) r5     // Catch:{ all -> 0x0095 }
            byte r14 = (byte) r13     // Catch:{ all -> 0x0095 }
            byte r15 = (byte) r14     // Catch:{ all -> 0x0095 }
            java.lang.String r21 = $$c(r13, r14, r15)     // Catch:{ all -> 0x0095 }
            r13 = 2
            java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x0095 }
            java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
            r14[r5] = r13     // Catch:{ all -> 0x0095 }
            r5 = 1
            r14[r5] = r13     // Catch:{ all -> 0x0095 }
            r19 = 1187926963(0x46ce53b3, float:26409.85)
            r20 = 0
            r17 = r11
            r18 = r12
            r22 = r14
            java.lang.Object r11 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0095 }
        L_0x01eb:
            java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11     // Catch:{ all -> 0x0095 }
            r5 = 0
            r11.invoke(r5, r9)     // Catch:{ all -> 0x0095 }
            goto L_0x00bd
        L_0x01f3:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01fa
            throw r1
        L_0x01fa:
            throw r0
        L_0x01fb:
            r1 = r3
        L_0x01fc:
            if (r8 <= 0) goto L_0x0210
            char[] r0 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            int r3 = r6 - r8
            java.lang.System.arraycopy(r0, r2, r1, r3, r8)
            java.lang.System.arraycopy(r0, r8, r1, r2, r3)
        L_0x020c:
            r0 = r24
            r3 = 1
            goto L_0x0212
        L_0x0210:
            r2 = 0
            goto L_0x020c
        L_0x0212:
            if (r0 == r3) goto L_0x0215
            goto L_0x022a
        L_0x0215:
            char[] r0 = new char[r6]
            r4.f11799a = r2
        L_0x0219:
            int r2 = r4.f11799a
            if (r2 >= r6) goto L_0x0229
            int r5 = r6 - r2
            int r5 = r5 - r3
            char r5 = r1[r5]
            r0[r2] = r5
            int r2 = r2 + r3
            r4.f11799a = r2
            r3 = 1
            goto L_0x0219
        L_0x0229:
            r1 = r0
        L_0x022a:
            if (r7 <= 0) goto L_0x0247
            int r0 = $10
            int r0 = r0 + 109
            int r0 = r0 % 128
            $11 = r0
            r0 = 0
        L_0x0235:
            r4.f11799a = r0
            int r0 = r4.f11799a
            if (r0 >= r6) goto L_0x0247
            char r2 = r1[r0]
            r3 = 2
            r5 = r23[r3]
            int r2 = r2 - r5
            char r2 = (char) r2
            r1[r0] = r2
            r2 = 1
            int r0 = r0 + r2
            goto L_0x0235
        L_0x0247:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r26[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0477g.j(int[], boolean, java.lang.String, java.lang.Object[]):void");
    }

    public static on.c d(Context context, String str, Boolean bool) {
        Object obj;
        int i6 = f11457f + 73;
        f11452a = i6 % 128;
        if (i6 % 2 == 0) {
            String str2 = bh.f10061b;
            if (str2 == null) {
                f11452a = (f11457f + 33) % 128;
                str2 = "";
            }
            on.c b9 = new on.c().b(str);
            Object[] objArr = new Object[1];
            g(View.MeasureSpec.getSize(0), 11 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (38649 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1))), objArr);
            on.c b10 = b9.b(((String) objArr[0]).intern(), str2);
            Object[] objArr2 = new Object[1];
            g(View.MeasureSpec.makeMeasureSpec(0, 0) + 11, 10 - TextUtils.indexOf("", ""), (char) Color.red(0), objArr2);
            on.c b11 = b10.b(((String) objArr2[0]).intern(), au.a(bh.f10061b));
            Object[] objArr3 = new Object[1];
            j(new int[]{0, 12, 0, 0}, false, "\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000", objArr3);
            on.c b12 = b11.b(((String) objArr3[0]).intern(), au.a(bh.f10061b));
            Object[] objArr4 = new Object[1];
            j(new int[]{12, 15, 3, 1}, true, "\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001", objArr4);
            String intern = ((String) objArr4[0]).intern();
            Object[] objArr5 = new Object[1];
            g((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 20, 'P' - AndroidCharacter.getMirror('0'), (char) (54855 - (Process.myPid() >> 22)), objArr5);
            on.c b13 = b12.b(intern, ((String) objArr5[0]).intern());
            Object[] objArr6 = new Object[1];
            g(52 - TextUtils.indexOf("", '0'), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 17, (char) (62026 - TextUtils.lastIndexOf("", '0', 0, 0)), objArr6);
            SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr6[0]).intern(), 0);
            Object[] objArr7 = new Object[1];
            g(70 - (ViewConfiguration.getPressedStateDuration() >> 16), 29 - Process.getGidForName(""), (char) (TextUtils.lastIndexOf("", '0') + 30429), objArr7);
            String string = sharedPreferences.getString(((String) objArr7[0]).intern(), "");
            if (!string.equals("")) {
                int i9 = f11457f + 93;
                f11452a = i9 % 128;
                if (i9 % 2 != 0) {
                    Object[] objArr8 = new Object[1];
                    g(TextUtils.getOffsetBefore("", 1) + 67, 125 << (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) (65482 / ((Process.getThreadPriority(1) / 50) / 126)), objArr8);
                    obj = objArr8[0];
                } else {
                    Object[] objArr9 = new Object[1];
                    g(TextUtils.getOffsetBefore("", 0) + 100, 13 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) (65482 - ((Process.getThreadPriority(0) + 20) >> 6)), objArr9);
                    obj = objArr9[0];
                }
                b13.b(((String) obj).intern(), string);
            }
            if (bool.booleanValue()) {
                if (au.f9836c != null) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        Object[] objArr10 = new Object[1];
                        g(21 - TextUtils.getTrimmedLength(""), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 32, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 54856), objArr10);
                        sb.append(((String) objArr10[0]).intern());
                        sb.append(au.f9836c);
                        String lowerCase = bk.b(sb.toString()).toLowerCase();
                        Object[] objArr11 = new Object[1];
                        j(new int[]{49, 13, 138, 9}, false, "\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000", objArr11);
                        b13.b(((String) objArr11[0]).intern(), lowerCase);
                    } catch (Exception unused) {
                        Object[] objArr12 = new Object[1];
                        g(ExpandableListView.getPackedPositionChild(0) + 113, 26 - (Process.myTid() >> 22), (char) TextUtils.getOffsetBefore("", 0), objArr12);
                        throw new b(((String) objArr12[0]).intern());
                    }
                } else {
                    Object[] objArr13 = new Object[1];
                    j(new int[]{27, 22, 0, 0}, false, "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001", objArr13);
                    throw new b(((String) objArr13[0]).intern());
                }
            }
            f11452a = (f11457f + 121) % 128;
            return b13;
        }
        String str3 = bh.f10063d;
        throw null;
    }

    public static void d() {
        f11455d = new char[]{8355, 9391, 10312, 11744, 12655, 13963, 14969, 16347, 856, 2271, 3119, 46679, 45576, 48789, 47899, 42955, 40990, 44211, 43304, 38308, 40503, 24675, 25681, 26875, 27929, 29166, 30297, 31433, 32616, 17405, 18487, 19596, 20803, 21978, 23124, 24296, 8980, 10208, 11310, 12463, 13555, 14716, 15851, 585, 1736, 2893, 4017, 5206, 6360, 7450, 57763, 58888, 60075, 17455, 16465, 19672, 18759, 21977, 21105, 24316, 23336, 26610, 27756, 26776, 30036, 29077, 32286, 31410, 1848, 938, 49336, 50374, 51279, 52688, 53582, 55014, 55915, 57279, 58213, 59643, 60431, 61891, 62722, 64137, 65061, 33711, 34621, 36089, 36900, 37896, 39391, 40256, 41693, 42611, 43947, 44906, 46329, 47228, 48523, 16647, 18832, 19868, 16751, 17616, 22601, 24551, 21299, 22210, 27245, 25064, 25883, 30871, 46657, 45588, 48773, 47877, 42882, 41009, 44275, 43321, 38378, 40480, 39639, 34652, 33758, 35922, 35048, 62832, 61874, 64106, 59120, 57993, 61270, 60315, 54283, 53430, 56639, 55741};
        f11454c = -6055368403784781189L;
        f11456e = new char[]{25550, 25504, 25507, 25478, 25486, 25481, 25517, 25557, 25526, 25476, 25483, 25491, 25542, 25530, 25485, 25487, 25479, 25483, 25491, 25494, 25486, 25483, 25491, 25493, 25532, 25560, 25505, 25555, 25472, 25472, 25479, 25476, 25530, 25530, 25485, 25518, 25509, 25484, 25491, 25512, 25506, 25481, 25481, 25479, 25480, 25476, 25475, 25477, 25482, 25492, 25357, 25362, 25393, 25384, 25353, 25365, 25360, 25361, 25359, 25390, 25376, 25406, 25477, 25399, 25407, 25401, 25397, 25393, 25389, 25397, 25401, 25403, 25401, 25433, 25435, 25401, 25404, 25401, 25379, 25464, 25420, 25392, 25395, 25396, 25405, 25403, 25403, 25383, 25380, 25347, 25400, 25428, 25469};
    }
}
