package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facetec.sdk.r  reason: case insensitive filesystem */
final class C0499r {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: o  reason: collision with root package name */
    private static char[] f12946o = {51398, 59533, 34927, 61268, 52992, 12357, 4098, 28922, 20831, 45420, 24326, 32598, 8115, 15900, 56951, 46689, 38459, 63198, 55153, 14106, 32844, 40971, 49406, 57691, 357, 46702, 38441, 63196, 55161, 14149, 51494, 59695, 35228, 43062, 18512};

    /* renamed from: p  reason: collision with root package name */
    private static char f12947p = 56385;

    /* renamed from: q  reason: collision with root package name */
    private static char f12948q = 392;

    /* renamed from: r  reason: collision with root package name */
    private static long f12949r = -3132500001531128225L;

    /* renamed from: s  reason: collision with root package name */
    private static char f12950s = 33711;

    /* renamed from: t  reason: collision with root package name */
    private static char f12951t = 11834;

    /* renamed from: u  reason: collision with root package name */
    private static int f12952u = 1;

    /* renamed from: w  reason: collision with root package name */
    private static int f12953w = 0;

    /* renamed from: a  reason: collision with root package name */
    List<String> f12954a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    List<List<List<ad>>> f12955b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    List<List<Integer>> f12956c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    List<List<List<ad>>> f12957d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    List<ad> f12958e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    C0509w f12959f;

    /* renamed from: g  reason: collision with root package name */
    C0509w f12960g;

    /* renamed from: h  reason: collision with root package name */
    C0509w f12961h;

    /* renamed from: i  reason: collision with root package name */
    List<List<List<ad>>> f12962i = new ArrayList();
    private List<List<ad>> j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private C0509w f12963k;

    /* renamed from: l  reason: collision with root package name */
    private List<List<ad>> f12964l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private C0509w f12965m;

    /* renamed from: n  reason: collision with root package name */
    private C0503t f12966n;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r6, short r7, short r8) {
        /*
            int r8 = r8 + 107
            byte[] r0 = $$a
            int r7 = r7 * 4
            int r1 = r7 + 1
            int r6 = r6 * 3
            int r6 = 3 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r4 = r8
            r3 = 0
            r8 = r6
            goto L_0x002a
        L_0x0015:
            r3 = 0
        L_0x0016:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L_0x0021
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0021:
            int r6 = r6 + 1
            int r3 = r3 + 1
            byte r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L_0x002a:
            int r4 = -r4
            int r6 = r6 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0499r.$$c(byte, short, short):java.lang.String");
    }

    static {
        init$0();
    }

    public C0499r() {
        C0509w wVar = C0509w.NOT_RAN;
        this.f12963k = wVar;
        this.f12965m = wVar;
        this.f12959f = wVar;
        this.f12961h = wVar;
        this.f12960g = wVar;
        this.f12966n = new C0503t();
    }

    public static void init$0() {
        $$a = new byte[]{116, 104, 46, -44};
        $$b = 103;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0159, code lost:
        r1[r2] = (char) ((int) r7[r2]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        r0 = new java.lang.Object[2];
        r0[1] = r6;
        r0[0] = r6;
        r1 = com.facetec.sdk.jf.c(-16574455);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x016c, code lost:
        if (r1 != null) goto L_0x01a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x016e, code lost:
        r3 = (byte) 0;
        r6 = (byte) r3;
        r1 = com.facetec.sdk.jf.c(24 - android.graphics.Color.blue(0), (char) (android.text.TextUtils.indexOf("", '0', 0) + 44503), android.text.TextUtils.indexOf("", "", 0) + 1662, 798514215, false, $$c(r3, r6, (byte) (r6 | 9)), new java.lang.Class[]{r15, r15});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x01a4, code lost:
        ((java.lang.reflect.Method) r1).invoke((java.lang.Object) null, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x01a9, code lost:
        throw null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void v(int r29, int r30, char r31, java.lang.Object[] r32) {
        /*
            r0 = r30
            r2 = 4
            r4 = 1
            r5 = 0
            com.facetec.sdk.gx r6 = new com.facetec.sdk.gx
            r6.<init>()
            long[] r7 = new long[r0]
            r6.f11764b = r5
        L_0x000e:
            int r8 = r6.f11764b
            java.lang.Class<java.lang.Object> r15 = java.lang.Object.class
            java.lang.String r11 = ""
            r9 = 0
            if (r8 >= r0) goto L_0x013d
            int r10 = $11
            int r10 = r10 + 37
            int r10 = r10 % 128
            $10 = r10
            char[] r10 = f12946o
            int r19 = r29 + r8
            char r10 = r10[r19]
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x006d }
            java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch:{ all -> 0x006d }
            r14[r5] = r10     // Catch:{ all -> 0x006d }
            r10 = -1537301439(0xffffffffa45ea441, float:-4.8277705E-17)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x006d }
            if (r10 != 0) goto L_0x0070
            float r10 = android.util.TypedValue.complexToFloat(r5)     // Catch:{ all -> 0x006d }
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            int r22 = 24 - r10
            float r10 = android.util.TypedValue.complexToFraction(r5, r12, r12)     // Catch:{ all -> 0x006d }
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            char r10 = (char) r10     // Catch:{ all -> 0x006d }
            long r12 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x006d }
            r23 = -1
            int r3 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            int r3 = 856 - r3
            byte r12 = (byte) r5     // Catch:{ all -> 0x006d }
            byte r13 = (byte) r12     // Catch:{ all -> 0x006d }
            byte r1 = (byte) r13     // Catch:{ all -> 0x006d }
            java.lang.String r27 = $$c(r12, r13, r1)     // Catch:{ all -> 0x006d }
            java.lang.Class[] r1 = new java.lang.Class[r4]     // Catch:{ all -> 0x006d }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x006d }
            r1[r5] = r12     // Catch:{ all -> 0x006d }
            r25 = 1959125103(0x74c5e06f, float:1.2541925E32)
            r26 = 0
            r23 = r10
            r24 = r3
            r28 = r1
            java.lang.Object r10 = com.facetec.sdk.jf.c(r22, r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x006d }
            goto L_0x0070
        L_0x006d:
            r0 = move-exception
            goto L_0x020c
        L_0x0070:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x006d }
            java.lang.Object r1 = r10.invoke(r9, r14)     // Catch:{ all -> 0x006d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x006d }
            r1.longValue()     // Catch:{ all -> 0x006d }
            long r12 = (long) r8
            long r22 = f12949r
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x006d }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r31)     // Catch:{ all -> 0x006d }
            r14 = 3
            r3[r14] = r10     // Catch:{ all -> 0x006d }
            java.lang.Long r10 = java.lang.Long.valueOf(r22)     // Catch:{ all -> 0x006d }
            r14 = 2
            r3[r14] = r10     // Catch:{ all -> 0x006d }
            java.lang.Long r10 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x006d }
            r3[r4] = r10     // Catch:{ all -> 0x006d }
            r3[r5] = r1     // Catch:{ all -> 0x006d }
            r1 = -1648189374(0xffffffff9dc2a042, float:-5.1517075E-21)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x006d }
            if (r1 != 0) goto L_0x00df
            r12 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r12)     // Catch:{ all -> 0x006d }
            int r20 = 23 - r1
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x006d }
            int r1 = r1 >> 16
            char r1 = (char) r1     // Catch:{ all -> 0x006d }
            int r10 = android.os.Process.myTid()     // Catch:{ all -> 0x006d }
            int r10 = r10 >> 22
            int r10 = 1900 - r10
            byte r12 = (byte) r5     // Catch:{ all -> 0x006d }
            byte r13 = (byte) r12     // Catch:{ all -> 0x006d }
            int r14 = r13 + 5
            byte r14 = (byte) r14     // Catch:{ all -> 0x006d }
            java.lang.String r25 = $$c(r12, r13, r14)     // Catch:{ all -> 0x006d }
            java.lang.Class[] r12 = new java.lang.Class[r2]     // Catch:{ all -> 0x006d }
            java.lang.Class r13 = java.lang.Long.TYPE     // Catch:{ all -> 0x006d }
            r12[r5] = r13     // Catch:{ all -> 0x006d }
            r12[r4] = r13     // Catch:{ all -> 0x006d }
            r14 = 2
            r12[r14] = r13     // Catch:{ all -> 0x006d }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x006d }
            r14 = 3
            r12[r14] = r13     // Catch:{ all -> 0x006d }
            r23 = 1297736812(0x4d59e46c, float:2.28476608E8)
            r24 = 0
            r21 = r1
            r22 = r10
            r26 = r12
            java.lang.Object r1 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x006d }
            goto L_0x00e0
        L_0x00df:
            r14 = 3
        L_0x00e0:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x006d }
            java.lang.Object r1 = r1.invoke(r9, r3)     // Catch:{ all -> 0x006d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x006d }
            long r12 = r1.longValue()     // Catch:{ all -> 0x006d }
            r7[r8] = r12
            r1 = 2
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x006d }
            r3[r4] = r6     // Catch:{ all -> 0x006d }
            r3[r5] = r6     // Catch:{ all -> 0x006d }
            r1 = -16574455(0xffffffffff031809, float:-1.7425367E38)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x006d }
            if (r1 != 0) goto L_0x0136
            int r1 = android.text.TextUtils.indexOf(r11, r11, r5, r5)     // Catch:{ all -> 0x006d }
            int r19 = r1 + 24
            double r12 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r5)     // Catch:{ all -> 0x006d }
            r17 = 0
            int r1 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            r8 = 44502(0xadd6, float:6.236E-41)
            int r1 = r1 + r8
            char r1 = (char) r1     // Catch:{ all -> 0x006d }
            int r8 = android.view.MotionEvent.axisFromString(r11)     // Catch:{ all -> 0x006d }
            int r8 = 1661 - r8
            byte r10 = (byte) r5     // Catch:{ all -> 0x006d }
            byte r11 = (byte) r10     // Catch:{ all -> 0x006d }
            r12 = r11 | 9
            byte r12 = (byte) r12     // Catch:{ all -> 0x006d }
            java.lang.String r24 = $$c(r10, r11, r12)     // Catch:{ all -> 0x006d }
            r10 = 2
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x006d }
            r11[r5] = r15     // Catch:{ all -> 0x006d }
            r11[r4] = r15     // Catch:{ all -> 0x006d }
            r22 = 798514215(0x2f985c27, float:2.7714117E-10)
            r23 = 0
            r20 = r1
            r21 = r8
            r25 = r11
            java.lang.Object r1 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x006d }
        L_0x0136:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x006d }
            r1.invoke(r9, r3)     // Catch:{ all -> 0x006d }
            goto L_0x000e
        L_0x013d:
            char[] r1 = new char[r0]
            r6.f11764b = r5
            int r2 = $10
            int r2 = r2 + 25
            int r2 = r2 % 128
            $11 = r2
        L_0x0149:
            int r2 = r6.f11764b
            if (r2 >= r0) goto L_0x0214
            int r3 = $11
            int r3 = r3 + 5
            int r8 = r3 % 128
            $10 = r8
            r8 = 2
            int r3 = r3 % r8
            if (r3 == 0) goto L_0x01aa
            r12 = r7[r2]
            int r0 = (int) r12
            char r0 = (char) r0
            r1[r2] = r0
            java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch:{ all -> 0x006d }
            r0[r4] = r6     // Catch:{ all -> 0x006d }
            r0[r5] = r6     // Catch:{ all -> 0x006d }
            r1 = -16574455(0xffffffffff031809, float:-1.7425367E38)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x006d }
            if (r1 != 0) goto L_0x01a4
            int r1 = android.graphics.Color.blue(r5)     // Catch:{ all -> 0x006d }
            int r16 = 24 - r1
            r1 = 48
            int r1 = android.text.TextUtils.indexOf(r11, r1, r5)     // Catch:{ all -> 0x006d }
            r2 = 44503(0xadd7, float:6.2362E-41)
            int r1 = r1 + r2
            char r1 = (char) r1     // Catch:{ all -> 0x006d }
            int r2 = android.text.TextUtils.indexOf(r11, r11, r5)     // Catch:{ all -> 0x006d }
            int r2 = r2 + 1662
            byte r3 = (byte) r5     // Catch:{ all -> 0x006d }
            byte r6 = (byte) r3     // Catch:{ all -> 0x006d }
            r7 = r6 | 9
            byte r7 = (byte) r7     // Catch:{ all -> 0x006d }
            java.lang.String r21 = $$c(r3, r6, r7)     // Catch:{ all -> 0x006d }
            r3 = 2
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x006d }
            r3[r5] = r15     // Catch:{ all -> 0x006d }
            r3[r4] = r15     // Catch:{ all -> 0x006d }
            r19 = 798514215(0x2f985c27, float:2.7714117E-10)
            r20 = 0
            r17 = r1
            r18 = r2
            r22 = r3
            java.lang.Object r1 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x006d }
        L_0x01a4:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x006d }
            r1.invoke(r9, r0)     // Catch:{ all -> 0x006d }
            throw r9
        L_0x01aa:
            r12 = r7[r2]
            int r3 = (int) r12
            char r3 = (char) r3
            r1[r2] = r3
            r2 = 2
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x006d }
            r3[r4] = r6     // Catch:{ all -> 0x006d }
            r3[r5] = r6     // Catch:{ all -> 0x006d }
            r2 = -16574455(0xffffffffff031809, float:-1.7425367E38)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x006d }
            if (r8 != 0) goto L_0x01fd
            double r12 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r5)     // Catch:{ all -> 0x006d }
            r17 = 0
            int r8 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            int r22 = 24 - r8
            int r8 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ all -> 0x006d }
            r10 = 44502(0xadd6, float:6.236E-41)
            int r8 = r8 + r10
            char r8 = (char) r8     // Catch:{ all -> 0x006d }
            long r12 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x006d }
            r19 = 0
            int r14 = (r12 > r19 ? 1 : (r12 == r19 ? 0 : -1))
            int r12 = r14 + 1662
            byte r13 = (byte) r5     // Catch:{ all -> 0x006d }
            byte r14 = (byte) r13     // Catch:{ all -> 0x006d }
            r2 = r14 | 9
            byte r2 = (byte) r2     // Catch:{ all -> 0x006d }
            java.lang.String r27 = $$c(r13, r14, r2)     // Catch:{ all -> 0x006d }
            r2 = 2
            java.lang.Class[] r13 = new java.lang.Class[r2]     // Catch:{ all -> 0x006d }
            r13[r5] = r15     // Catch:{ all -> 0x006d }
            r13[r4] = r15     // Catch:{ all -> 0x006d }
            r25 = 798514215(0x2f985c27, float:2.7714117E-10)
            r26 = 0
            r23 = r8
            r24 = r12
            r28 = r13
            java.lang.Object r8 = com.facetec.sdk.jf.c(r22, r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x006d }
            goto L_0x0205
        L_0x01fd:
            r2 = 2
            r10 = 44502(0xadd6, float:6.236E-41)
            r17 = 0
            r19 = 0
        L_0x0205:
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x006d }
            r8.invoke(r9, r3)     // Catch:{ all -> 0x006d }
            goto L_0x0149
        L_0x020c:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0213
            throw r1
        L_0x0213:
            throw r0
        L_0x0214:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r32[r5] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0499r.v(int, int, char, java.lang.Object[]):void");
    }

    private static void x(String str, int i6, Object[] objArr) {
        Object obj;
        int i9 = 1;
        int i10 = $10;
        $11 = (i10 + 43) % 128;
        if (str != null) {
            $11 = (i10 + 51) % 128;
            obj = str.toCharArray();
            $11 = ($10 + 9) % 128;
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hi hiVar = new hi();
        char[] cArr2 = new char[cArr.length];
        hiVar.f11810a = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i11 = hiVar.f11810a;
            if (i11 < cArr.length) {
                cArr3[0] = cArr[i11];
                cArr3[i9] = cArr[i11 + i9];
                int i12 = 58224;
                int i13 = 0;
                while (i13 < 16) {
                    $10 = ($11 + 11) % 128;
                    char c9 = cArr3[i9];
                    char c10 = cArr3[0];
                    int i14 = (c10 + i12) ^ ((c10 << 4) + ((char) ((int) (((long) f12947p) ^ -3091661611424409753L))));
                    int i15 = c10 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f12951t);
                        objArr2[2] = Integer.valueOf(i15);
                        objArr2[i9] = Integer.valueOf(i14);
                        objArr2[0] = Integer.valueOf(c9);
                        Object c11 = jf.c(1517008257);
                        if (c11 == null) {
                            int i16 = (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 23;
                            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 96;
                            Class[] clsArr = new Class[4];
                            Class cls = Integer.TYPE;
                            clsArr[0] = cls;
                            clsArr[i9] = cls;
                            clsArr[2] = cls;
                            clsArr[3] = cls;
                            c11 = jf.c(i16, (char) (636 - (ViewConfiguration.getTapTimeout() >> 16)), maximumFlingVelocity, -1963920977, false, "x", clsArr);
                        }
                        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                        cArr3[i9] = charValue;
                        char c12 = cArr3[0];
                        char[] cArr4 = cArr;
                        int i17 = (charValue + i12) ^ ((charValue << 4) + ((char) ((int) (((long) f12948q) ^ -3091661611424409753L))));
                        int i18 = charValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(f12950s);
                        objArr3[2] = Integer.valueOf(i18);
                        objArr3[1] = Integer.valueOf(i17);
                        objArr3[0] = Integer.valueOf(c12);
                        Object c13 = jf.c(1517008257);
                        if (c13 == null) {
                            int maximumFlingVelocity2 = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 96;
                            Class cls2 = Integer.TYPE;
                            c13 = jf.c((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24, (char) (635 - TextUtils.lastIndexOf("", '0', 0, 0)), maximumFlingVelocity2, -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
                        }
                        cArr3[0] = ((Character) ((Method) c13).invoke((Object) null, objArr3)).charValue();
                        i12 -= 40503;
                        i9 = 1;
                        i13++;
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
                int i19 = hiVar.f11810a;
                cArr2[i19] = cArr3[0];
                cArr2[i19 + 1] = cArr3[1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = hiVar;
                objArr4[0] = hiVar;
                Object c14 = jf.c(-1573561634);
                if (c14 == null) {
                    int i20 = 24 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    char normalizeMetaState = (char) (11927 - KeyEvent.normalizeMetaState(0));
                    int edgeSlop = 1971 - (ViewConfiguration.getEdgeSlop() >> 16);
                    byte b9 = (byte) 0;
                    byte b10 = (byte) b9;
                    String $$c = $$c(b9, b10, (byte) (b10 | 10));
                    Class<Object> cls3 = Object.class;
                    c14 = jf.c(i20, normalizeMetaState, edgeSlop, 1924013808, false, $$c, new Class[]{cls3, cls3});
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

    public final JSONObject a() {
        List<ad> list = this.f12958e;
        JSONArray jSONArray = new JSONArray();
        f12952u = (f12953w + 23) % 128;
        for (int i6 = 0; i6 < list.size(); i6++) {
            f12953w = (f12952u + 77) % 128;
            jSONArray.put(list.get(i6).e());
        }
        JSONArray c9 = ac.c(this.j);
        JSONArray c10 = ac.c(this.f12964l);
        JSONArray e9 = ac.e(this.f12955b);
        JSONArray e10 = ac.e(this.f12957d);
        JSONArray e11 = ac.e(this.f12962i);
        JSONObject jSONObject = new JSONObject();
        try {
            Object[] objArr = new Object[1];
            v(ExpandableListView.getPackedPositionGroup(0), (ViewConfiguration.getTapTimeout() >> 16) + 3, (char) (View.resolveSizeAndState(0, 0, 0) + 32438), objArr);
            jSONObject.put(((String) objArr[0]).intern(), jSONArray.toString());
            Object[] objArr2 = new Object[1];
            x("崛地ኄ亏", 3 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr2);
            jSONObject.put(((String) objArr2[0]).intern(), this.f12954a.toString());
            Object[] objArr3 = new Object[1];
            v(2 - TextUtils.lastIndexOf("", '0'), (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 1, (char) (Drawable.resolveOpacity(0, 0) + 22846), objArr3);
            jSONObject.put(((String) objArr3[0]).intern(), this.f12956c.toString());
            Object[] objArr4 = new Object[1];
            x("ﭯ倧爲ኄ亏", 5 - Color.green(0), objArr4);
            jSONObject.put(((String) objArr4[0]).intern(), c9.toString());
            Object[] objArr5 = new Object[1];
            x("◵⊬爲ኄ亏", 5 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), objArr5);
            jSONObject.put(((String) objArr5[0]).intern(), c10.toString());
            Object[] objArr6 = new Object[1];
            v(5 - KeyEvent.getDeadChar(0, 0), 5 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (Color.red(0) + 34347), objArr6);
            jSONObject.put(((String) objArr6[0]).intern(), e9.toString());
            Object[] objArr7 = new Object[1];
            x("ᧆ礮䑢觩㞰쁭", 5 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr7);
            jSONObject.put(((String) objArr7[0]).intern(), e10.toString());
            Object[] objArr8 = new Object[1];
            x("ᧆ礮䑢觩騣墇", 5 - Color.alpha(0), objArr8);
            jSONObject.put(((String) objArr8[0]).intern(), e11.toString());
            Object[] objArr9 = new Object[1];
            v(10 - ExpandableListView.getPackedPositionType(0), 4 - MotionEvent.axisFromString(""), (char) (59757 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), objArr9);
            jSONObject.put(((String) objArr9[0]).intern(), String.valueOf(this.f12963k.f13104c));
            Object[] objArr10 = new Object[1];
            v(14 - TextUtils.lastIndexOf("", '0', 0, 0), 5 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (char) (ViewConfiguration.getJumpTapTimeout() >> 16), objArr10);
            jSONObject.put(((String) objArr10[0]).intern(), String.valueOf(this.f12965m.f13104c));
            Object[] objArr11 = new Object[1];
            v(20 - Color.blue(0), 6 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 13859), objArr11);
            jSONObject.put(((String) objArr11[0]).intern(), String.valueOf(this.f12959f.f13104c));
            Object[] objArr12 = new Object[1];
            x("ᧆ礮ށ쬂㞰쁭", ((Process.getThreadPriority(0) + 20) >> 6) + 5, objArr12);
            jSONObject.put(((String) objArr12[0]).intern(), String.valueOf(this.f12961h.f13104c));
            Object[] objArr13 = new Object[1];
            v(25 - View.combineMeasuredStates(0, 0), 5 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (char) (ViewConfiguration.getPressedStateDuration() >> 16), objArr13);
            jSONObject.put(((String) objArr13[0]).intern(), String.valueOf(this.f12960g.f13104c));
            Object[] objArr14 = new Object[1];
            v(ExpandableListView.getPackedPositionGroup(0) + 30, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 5, (char) (View.MeasureSpec.getSize(0) + 32578), objArr14);
            jSONObject.put(((String) objArr14[0]).intern(), new JSONObject().toString());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
