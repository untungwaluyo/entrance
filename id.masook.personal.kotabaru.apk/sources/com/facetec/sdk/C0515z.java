package com.facetec.sdk;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.facetec.sdk.z  reason: case insensitive filesystem */
final class C0515z {

    /* renamed from: a  reason: collision with root package name */
    private Context f13123a;

    /* renamed from: b  reason: collision with root package name */
    List<C0507v> f13124b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    int f13125c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f13126d = 2;

    /* renamed from: e  reason: collision with root package name */
    int f13127e = 0;

    /* renamed from: f  reason: collision with root package name */
    private boolean f13128f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f13129g = false;
    private int j = 0;

    /* renamed from: com.facetec.sdk.z$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f13130c;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.z$a[] r0 = com.facetec.sdk.C0515z.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f13130c = r0
                com.facetec.sdk.z$a r1 = com.facetec.sdk.C0515z.a.HASH_SET_ARRAY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f13130c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.z$a r1 = com.facetec.sdk.C0515z.a.VERSION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f13130c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.z$a r1 = com.facetec.sdk.C0515z.a.REVISION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f13130c     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.z$a r1 = com.facetec.sdk.C0515z.a.SIZE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f13130c     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.z$a r1 = com.facetec.sdk.C0515z.a.SESSION_COUNT     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f13130c     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.z$a r1 = com.facetec.sdk.C0515z.a.TAMPERING_DETECTED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0515z.AnonymousClass5.<clinit>():void");
        }
    }

    /* renamed from: com.facetec.sdk.z$a */
    public enum a {
        HASH_SET_ARRAY("haia"),
        VERSION("v"),
        REVISION(((String) r1[0]).intern()),
        SIZE("s"),
        SESSION_COUNT("sc"),
        TAMPERING_DETECTED("td");
        
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;

        /* renamed from: h  reason: collision with root package name */
        private static char[] f13138h;
        private static int j;

        /* renamed from: k  reason: collision with root package name */
        private static int f13139k;

        /* renamed from: l  reason: collision with root package name */
        private static int f13140l;

        /* renamed from: m  reason: collision with root package name */
        private static int f13141m;

        /* renamed from: n  reason: collision with root package name */
        private static boolean f13142n;

        /* renamed from: o  reason: collision with root package name */
        private static boolean f13143o;

        /* renamed from: t  reason: collision with root package name */
        private static int f13144t;

        /* renamed from: i  reason: collision with root package name */
        final String f13145i;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$c(short r7, int r8, int r9) {
            /*
                int r8 = r8 * 2
                int r8 = 4 - r8
                byte[] r0 = $$a
                int r9 = r9 * 2
                int r9 = 1 - r9
                int r7 = r7 * 7
                int r7 = 73 - r7
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L_0x0018
                r7 = r9
                r3 = r0
                r4 = 0
                r0 = r8
                goto L_0x002c
            L_0x0018:
                r3 = 0
            L_0x0019:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r1[r3] = r5
                if (r4 != r9) goto L_0x0026
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L_0x0026:
                byte r3 = r0[r8]
                r6 = r0
                r0 = r8
                r8 = r3
                r3 = r6
            L_0x002c:
                int r8 = -r8
                int r7 = r7 + r8
                int r8 = r0 + 1
                r0 = r3
                r3 = r4
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0515z.a.$$c(short, int, int):java.lang.String");
        }

        static {
            f13144t = (f13140l + 57) % 128;
        }

        private a(String str) {
            this.f13145i = str;
        }

        public static void e() {
            f13138h = new char[]{3025};
            j = 11143747;
            f13142n = true;
            f13143o = true;
        }

        public static void init$0() {
            $$a = new byte[]{71, 100, 91, -53};
            $$b = 128;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void p(int[] r26, java.lang.String r27, int r28, java.lang.String r29, java.lang.Object[] r30) {
            /*
                r0 = r26
                r1 = r29
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L_0x000f
                java.lang.String r5 = "ISO-8859-1"
                byte[] r1 = r1.getBytes(r5)
            L_0x000f:
                byte[] r1 = (byte[]) r1
                if (r27 == 0) goto L_0x0020
                char[] r5 = r27.toCharArray()
                int r6 = $11
                int r6 = r6 + 81
                int r6 = r6 % 128
                $10 = r6
                goto L_0x0022
            L_0x0020:
                r5 = r27
            L_0x0022:
                char[] r5 = (char[]) r5
                com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
                r6.<init>()
                char[] r7 = f13138h
                r10 = 48
                java.lang.String r11 = ""
                if (r7 == 0) goto L_0x0103
                int r13 = $11
                int r13 = r13 + 29
                int r13 = r13 % 128
                $10 = r13
                int r13 = r7.length
                char[] r14 = new char[r13]
                r15 = 0
            L_0x003d:
                if (r15 >= r13) goto L_0x0102
                int r16 = $11
                int r8 = r16 + 107
                int r9 = r8 % 128
                $10 = r9
                int r8 = r8 % r2
                r9 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
                if (r8 == 0) goto L_0x00a8
                char r8 = r7[r15]
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0090 }
                java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ all -> 0x0090 }
                r2[r3] = r8     // Catch:{ all -> 0x0090 }
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0090 }
                if (r8 != 0) goto L_0x0093
                int r8 = android.text.TextUtils.lastIndexOf(r11, r10)     // Catch:{ all -> 0x0090 }
                int r19 = 22 - r8
                int r8 = android.text.TextUtils.getTrimmedLength(r11)     // Catch:{ all -> 0x0090 }
                int r8 = 7054 - r8
                char r8 = (char) r8     // Catch:{ all -> 0x0090 }
                int r9 = android.text.TextUtils.getOffsetBefore(r11, r3)     // Catch:{ all -> 0x0090 }
                int r9 = 1710 - r9
                byte r10 = (byte) r4     // Catch:{ all -> 0x0090 }
                int r12 = r10 + -1
                byte r12 = (byte) r12     // Catch:{ all -> 0x0090 }
                byte r3 = (byte) r12     // Catch:{ all -> 0x0090 }
                java.lang.String r24 = $$c(r10, r12, r3)     // Catch:{ all -> 0x0090 }
                java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x0090 }
                java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0090 }
                r12 = 0
                r3[r12] = r10     // Catch:{ all -> 0x0090 }
                r22 = 327672258(0x1387e1c2, float:3.4301405E-27)
                r23 = 0
                r20 = r8
                r21 = r9
                r25 = r3
                java.lang.Object r8 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0090 }
                goto L_0x0093
            L_0x0090:
                r0 = move-exception
                goto L_0x02eb
            L_0x0093:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0090 }
                r3 = 0
                java.lang.Object r2 = r8.invoke(r3, r2)     // Catch:{ all -> 0x0090 }
                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0090 }
                char r2 = r2.charValue()     // Catch:{ all -> 0x0090 }
                r14[r15] = r2
                int r15 = r15 >>> r4
            L_0x00a3:
                r2 = 2
                r3 = 0
                r10 = 48
                goto L_0x003d
            L_0x00a8:
                char r2 = r7[r15]
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0090 }
                java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x0090 }
                r8 = 0
                r3[r8] = r2     // Catch:{ all -> 0x0090 }
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0090 }
                if (r2 != 0) goto L_0x00f1
                int r2 = android.view.MotionEvent.axisFromString(r11)     // Catch:{ all -> 0x0090 }
                int r19 = 22 - r2
                double r9 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r8)     // Catch:{ all -> 0x0090 }
                r20 = 0
                int r2 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
                int r2 = r2 + 7054
                char r2 = (char) r2     // Catch:{ all -> 0x0090 }
                r8 = 0
                int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r8)     // Catch:{ all -> 0x0090 }
                int r8 = 1710 - r10
                byte r9 = (byte) r4     // Catch:{ all -> 0x0090 }
                int r10 = r9 + -1
                byte r10 = (byte) r10     // Catch:{ all -> 0x0090 }
                byte r12 = (byte) r10     // Catch:{ all -> 0x0090 }
                java.lang.String r24 = $$c(r9, r10, r12)     // Catch:{ all -> 0x0090 }
                java.lang.Class[] r9 = new java.lang.Class[r4]     // Catch:{ all -> 0x0090 }
                java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0090 }
                r12 = 0
                r9[r12] = r10     // Catch:{ all -> 0x0090 }
                r22 = 327672258(0x1387e1c2, float:3.4301405E-27)
                r23 = 0
                r20 = r2
                r21 = r8
                r25 = r9
                java.lang.Object r2 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0090 }
            L_0x00f1:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0090 }
                r8 = 0
                java.lang.Object r2 = r2.invoke(r8, r3)     // Catch:{ all -> 0x0090 }
                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0090 }
                char r2 = r2.charValue()     // Catch:{ all -> 0x0090 }
                r14[r15] = r2
                int r15 = r15 + r4
                goto L_0x00a3
            L_0x0102:
                r7 = r14
            L_0x0103:
                int r2 = j
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0090 }
                java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x0090 }
                r8 = 0
                r3[r8] = r2     // Catch:{ all -> 0x0090 }
                r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0090 }
                if (r2 != 0) goto L_0x0143
                int r2 = android.graphics.Color.blue(r8)     // Catch:{ all -> 0x0090 }
                int r19 = 24 - r2
                int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0090 }
                int r2 = r2 >> 16
                int r2 = 10665 - r2
                char r2 = (char) r2     // Catch:{ all -> 0x0090 }
                int r9 = android.view.Gravity.getAbsoluteGravity(r8, r8)     // Catch:{ all -> 0x0090 }
                int r9 = 237 - r9
                java.lang.String r24 = "D"
                java.lang.Class[] r10 = new java.lang.Class[r4]     // Catch:{ all -> 0x0090 }
                java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0090 }
                r10[r8] = r12     // Catch:{ all -> 0x0090 }
                r22 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
                r23 = 0
                r20 = r2
                r21 = r9
                r25 = r10
                java.lang.Object r2 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0090 }
            L_0x0143:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0090 }
                r8 = 0
                java.lang.Object r2 = r2.invoke(r8, r3)     // Catch:{ all -> 0x0090 }
                java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0090 }
                int r2 = r2.intValue()     // Catch:{ all -> 0x0090 }
                boolean r3 = f13143o
                r8 = 2077780618(0x7bd86a8a, float:2.247394E36)
                java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
                if (r3 == 0) goto L_0x01cd
                int r0 = r1.length
                r6.f11812c = r0
                char[] r0 = new char[r0]
                r3 = 0
                r6.f11811a = r3
            L_0x0161:
                int r3 = r6.f11811a
                int r5 = r6.f11812c
                if (r3 >= r5) goto L_0x01c4
                int r5 = r5 - r4
                int r5 = r5 - r3
                byte r5 = r1[r5]
                int r5 = r5 + r28
                char r5 = r7[r5]
                int r5 = r5 - r2
                char r5 = (char) r5
                r0[r3] = r5
                r3 = 2
                java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x0090 }
                r5[r4] = r6     // Catch:{ all -> 0x0090 }
                r3 = 0
                r5[r3] = r6     // Catch:{ all -> 0x0090 }
                java.lang.Object r10 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0090 }
                if (r10 != 0) goto L_0x01b5
                r12 = 0
                int r10 = android.widget.ExpandableListView.getPackedPositionChild(r12)     // Catch:{ all -> 0x0090 }
                int r17 = 23 - r10
                r14 = 48
                int r10 = android.text.TextUtils.lastIndexOf(r11, r14, r3, r3)     // Catch:{ all -> 0x0090 }
                int r10 = -1 - r10
                char r10 = (char) r10     // Catch:{ all -> 0x0090 }
                int r15 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x0090 }
                int r15 = 1489 - r15
                byte r12 = (byte) r3     // Catch:{ all -> 0x0090 }
                byte r13 = (byte) r12     // Catch:{ all -> 0x0090 }
                byte r14 = (byte) r13     // Catch:{ all -> 0x0090 }
                java.lang.String r22 = $$c(r12, r13, r14)     // Catch:{ all -> 0x0090 }
                r12 = 2
                java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0090 }
                r13[r3] = r9     // Catch:{ all -> 0x0090 }
                r13[r4] = r9     // Catch:{ all -> 0x0090 }
                r20 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r21 = 0
                r18 = r10
                r19 = r15
                r23 = r13
                java.lang.Object r10 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0090 }
            L_0x01b5:
                java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0090 }
                r3 = 0
                r10.invoke(r3, r5)     // Catch:{ all -> 0x0090 }
                int r3 = $10
                int r3 = r3 + 5
                int r3 = r3 % 128
                $11 = r3
                goto L_0x0161
            L_0x01c4:
                java.lang.String r1 = new java.lang.String
                r1.<init>(r0)
                r0 = 0
                r30[r0] = r1
                return
            L_0x01cd:
                boolean r1 = f13142n
                r1 = r1 ^ r4
                if (r1 == r4) goto L_0x02bc
                int r0 = $11
                int r0 = r0 + 37
                int r1 = r0 % 128
                $10 = r1
                r1 = 2
                int r0 = r0 % r1
                if (r0 == 0) goto L_0x01e6
                int r0 = r5.length
                r6.f11812c = r0
                char[] r0 = new char[r0]
                r6.f11811a = r4
                goto L_0x01ee
            L_0x01e6:
                int r0 = r5.length
                r6.f11812c = r0
                char[] r0 = new char[r0]
                r1 = 0
                r6.f11811a = r1
            L_0x01ee:
                int r1 = r6.f11811a
                int r3 = r6.f11812c
                if (r1 >= r3) goto L_0x02b3
                int r10 = $11
                int r10 = r10 + 55
                int r11 = r10 % 128
                $10 = r11
                r11 = 2
                int r10 = r10 % r11
                if (r10 == 0) goto L_0x0255
                int r3 = r3 >>> r4
                int r3 = r3 >> r1
                char r3 = r5[r3]
                int r3 = r3 - r28
                char r3 = r7[r3]
                int r3 = r3 / r2
                char r3 = (char) r3
                r0[r1] = r3
                java.lang.Object[] r1 = new java.lang.Object[r11]     // Catch:{ all -> 0x0090 }
                r1[r4] = r6     // Catch:{ all -> 0x0090 }
                r3 = 0
                r1[r3] = r6     // Catch:{ all -> 0x0090 }
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0090 }
                if (r3 != 0) goto L_0x024c
                int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0090 }
                int r3 = r3 >> 16
                int r17 = r3 + 24
                int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0090 }
                int r3 = r3 >> 16
                char r3 = (char) r3     // Catch:{ all -> 0x0090 }
                r10 = 0
                int r11 = android.view.View.combineMeasuredStates(r10, r10)     // Catch:{ all -> 0x0090 }
                int r11 = r11 + 1489
                byte r12 = (byte) r10     // Catch:{ all -> 0x0090 }
                byte r13 = (byte) r12     // Catch:{ all -> 0x0090 }
                byte r14 = (byte) r13     // Catch:{ all -> 0x0090 }
                java.lang.String r22 = $$c(r12, r13, r14)     // Catch:{ all -> 0x0090 }
                r12 = 2
                java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0090 }
                r13[r10] = r9     // Catch:{ all -> 0x0090 }
                r13[r4] = r9     // Catch:{ all -> 0x0090 }
                r20 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r21 = 0
                r18 = r3
                r19 = r11
                r23 = r13
                java.lang.Object r3 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0090 }
            L_0x024c:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0090 }
                r10 = 0
                r3.invoke(r10, r1)     // Catch:{ all -> 0x0090 }
                r1 = 0
                r12 = 2
                goto L_0x02a9
            L_0x0255:
                int r3 = r3 - r4
                int r3 = r3 - r1
                char r3 = r5[r3]
                int r3 = r3 - r28
                char r3 = r7[r3]
                int r3 = r3 - r2
                char r3 = (char) r3
                r0[r1] = r3
                r1 = 2
                java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0090 }
                r3[r4] = r6     // Catch:{ all -> 0x0090 }
                r1 = 0
                r3[r1] = r6     // Catch:{ all -> 0x0090 }
                java.lang.Object r10 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0090 }
                if (r10 != 0) goto L_0x02a2
                int r10 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0090 }
                int r10 = r10 >> 16
                int r17 = 24 - r10
                int r10 = android.view.KeyEvent.getDeadChar(r1, r1)     // Catch:{ all -> 0x0090 }
                char r10 = (char) r10     // Catch:{ all -> 0x0090 }
                int r11 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0090 }
                int r11 = r11 >> 16
                int r11 = 1489 - r11
                byte r12 = (byte) r1     // Catch:{ all -> 0x0090 }
                byte r13 = (byte) r12     // Catch:{ all -> 0x0090 }
                byte r14 = (byte) r13     // Catch:{ all -> 0x0090 }
                java.lang.String r22 = $$c(r12, r13, r14)     // Catch:{ all -> 0x0090 }
                r12 = 2
                java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0090 }
                r13[r1] = r9     // Catch:{ all -> 0x0090 }
                r13[r4] = r9     // Catch:{ all -> 0x0090 }
                r20 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r21 = 0
                r18 = r10
                r19 = r11
                r23 = r13
                java.lang.Object r10 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0090 }
                goto L_0x02a3
            L_0x02a2:
                r12 = 2
            L_0x02a3:
                java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0090 }
                r1 = 0
                r10.invoke(r1, r3)     // Catch:{ all -> 0x0090 }
            L_0x02a9:
                int r3 = $10
                int r3 = r3 + 79
                int r3 = r3 % 128
                $11 = r3
                goto L_0x01ee
            L_0x02b3:
                java.lang.String r1 = new java.lang.String
                r1.<init>(r0)
                r3 = 0
                r30[r3] = r1
                return
            L_0x02bc:
                r3 = 0
                int r1 = r0.length
                r6.f11812c = r1
                char[] r1 = new char[r1]
                r6.f11811a = r3
            L_0x02c4:
                int r3 = r6.f11811a
                int r5 = r6.f11812c
                if (r3 >= r5) goto L_0x02e2
                int r5 = r5 - r4
                int r5 = r5 - r3
                r5 = r0[r5]
                int r5 = r5 - r28
                char r5 = r7[r5]
                int r5 = r5 - r2
                char r5 = (char) r5
                r1[r3] = r5
                int r3 = r3 + r4
                r6.f11811a = r3
                int r3 = $10
                int r3 = r3 + 105
                int r3 = r3 % 128
                $11 = r3
                goto L_0x02c4
            L_0x02e2:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                r1 = 0
                r30[r1] = r0
                return
            L_0x02eb:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x02f2
                throw r1
            L_0x02f2:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.C0515z.a.p(int[], java.lang.String, int, java.lang.String, java.lang.Object[]):void");
        }
    }

    /* renamed from: com.facetec.sdk.z$c */
    public static class c {

        /* renamed from: c  reason: collision with root package name */
        public static int f13146c;

        /* renamed from: d  reason: collision with root package name */
        public static int f13147d;

        /* renamed from: a  reason: collision with root package name */
        int f13148a;

        /* renamed from: b  reason: collision with root package name */
        int f13149b;

        public c(int i6, int i9) {
            this.f13149b = i6;
            this.f13148a = i9;
        }

        public static int c() {
            int i6 = f13146c;
            int i9 = i6 % 9167125;
            f13146c = i6 + 1;
            if (i9 != 0) {
                return f13147d;
            }
            int uptimeMillis = (int) SystemClock.uptimeMillis();
            f13147d = uptimeMillis;
            return uptimeMillis;
        }
    }

    public C0515z(Context context) {
        this.f13123a = context.getApplicationContext();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int d(c cVar, c cVar2) {
        return cVar.f13148a - cVar2.f13148a;
    }

    public final List<c> c() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < this.f13124b.size(); i6++) {
            c cVar = new c(i6, i6);
            C0509w wVar = this.f13124b.get(i6).f13081d;
            C0509w wVar2 = C0509w.DETECTED;
            if (wVar == wVar2) {
                cVar.f13148a -= this.f13124b.size();
            }
            if (this.f13124b.get(i6).f13082e == wVar2) {
                cVar.f13148a -= this.f13124b.size();
            }
            if (this.f13124b.get(i6).f13083h == wVar2) {
                cVar.f13148a -= this.f13124b.size();
            }
            arrayList.add(cVar);
        }
        Collections.sort(arrayList, new E(6));
        return arrayList;
    }

    public static C0515z a(Context context, String str) {
        C0515z zVar = new C0515z(context);
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArray = jSONObject.getJSONArray(a.HASH_SET_ARRAY.f13145i);
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                    arrayList.add(C0507v.b(jSONArray.getJSONObject(i6).toString()));
                }
                for (a aVar : a.values()) {
                    switch (AnonymousClass5.f13130c[aVar.ordinal()]) {
                        case 1:
                            zVar.f13124b = arrayList;
                            break;
                        case 2:
                            zVar.f13126d = jSONObject.getInt(aVar.f13145i);
                            break;
                        case 3:
                            zVar.j = jSONObject.getInt(aVar.f13145i);
                            break;
                        case 4:
                            zVar.f13127e = jSONObject.getInt(aVar.f13145i);
                            break;
                        case 5:
                            zVar.f13125c = jSONObject.getInt(aVar.f13145i);
                            break;
                        case 6:
                            zVar.f13128f = jSONObject.getBoolean(aVar.f13145i);
                            break;
                    }
                }
                zVar.f13129g = true;
                zVar.j++;
            } catch (Exception e9) {
                zVar.f13128f = true;
                C0469c cVar = C0469c.F2F_ERROR;
                StringBuilder sb = new StringBuilder("Error 4471: ");
                sb.append(e9.getMessage());
                C0497q.d(context, cVar, sb.toString(), (Throwable) e9);
            }
        }
        return zVar;
    }

    public final JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (C0507v a3 : this.f13124b) {
            jSONArray.put(a3.a());
        }
        try {
            for (a aVar : a.values()) {
                switch (AnonymousClass5.f13130c[aVar.ordinal()]) {
                    case 1:
                        jSONObject.put(aVar.f13145i, jSONArray);
                        break;
                    case 2:
                        jSONObject.put(aVar.f13145i, this.f13126d);
                        break;
                    case 3:
                        jSONObject.put(aVar.f13145i, this.j);
                        break;
                    case 4:
                        jSONObject.put(aVar.f13145i, this.f13127e);
                        break;
                    case 5:
                        jSONObject.put(aVar.f13145i, this.f13125c);
                        break;
                    case 6:
                        jSONObject.put(aVar.f13145i, this.f13128f);
                        break;
                }
            }
        } catch (JSONException e9) {
            Context context = this.f13123a;
            C0469c cVar = C0469c.F2F_ERROR;
            StringBuilder sb = new StringBuilder("Error 4470: ");
            sb.append(e9.getMessage());
            C0497q.d(context, cVar, sb.toString(), (Throwable) e9);
        }
        return jSONObject;
    }
}
