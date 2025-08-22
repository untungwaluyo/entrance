package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.fh;
import com.facetec.sdk.fq;
import com.facetec.sdk.gd;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class pw {

    /* renamed from: b  reason: collision with root package name */
    static final pt[] f12597b;

    /* renamed from: e  reason: collision with root package name */
    static final Map<qz, Integer> f12598e;

    public static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: k  reason: collision with root package name */
        private static long f12599k;

        /* renamed from: l  reason: collision with root package name */
        private static char[] f12600l;

        /* renamed from: m  reason: collision with root package name */
        private static char[] f12601m = {25476, 25387, 25390, 25393, 25396, 25380, 25410, 25416, 25384, 25381, 25380, 25423, 25413, 25385, 25385, 25383, 25315, 25328, 25328, 25315, 25339, 25330, 25325, 25313, 25339};

        /* renamed from: n  reason: collision with root package name */
        private static char f12602n;

        /* renamed from: o  reason: collision with root package name */
        private static char f12603o;

        /* renamed from: p  reason: collision with root package name */
        private static char f12604p;

        /* renamed from: q  reason: collision with root package name */
        private static char f12605q;

        /* renamed from: r  reason: collision with root package name */
        private static int f12606r = 0;

        /* renamed from: s  reason: collision with root package name */
        private static int f12607s = 1;

        /* renamed from: t  reason: collision with root package name */
        private static int f12608t = 0;

        /* renamed from: u  reason: collision with root package name */
        private static int f12609u;

        /* renamed from: a  reason: collision with root package name */
        int f12610a;

        /* renamed from: b  reason: collision with root package name */
        final qx f12611b;

        /* renamed from: c  reason: collision with root package name */
        int f12612c;

        /* renamed from: d  reason: collision with root package name */
        boolean f12613d;

        /* renamed from: e  reason: collision with root package name */
        int f12614e;

        /* renamed from: f  reason: collision with root package name */
        int f12615f;

        /* renamed from: g  reason: collision with root package name */
        private int f12616g;

        /* renamed from: h  reason: collision with root package name */
        int f12617h;

        /* renamed from: i  reason: collision with root package name */
        private final boolean f12618i;
        pt[] j;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$c(short r7, short r8, short r9) {
            /*
                int r8 = 119 - r8
                int r7 = r7 * 2
                int r7 = 1 - r7
                int r9 = r9 * 2
                int r9 = r9 + 4
                byte[] r0 = $$a
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L_0x0016
                r3 = r0
                r4 = 0
                r0 = r9
                r9 = r7
                goto L_0x002b
            L_0x0016:
                r3 = 0
            L_0x0017:
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r7) goto L_0x0024
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L_0x0024:
                byte r3 = r0[r9]
                r6 = r9
                r9 = r8
                r8 = r3
                r3 = r0
                r0 = r6
            L_0x002b:
                int r8 = -r8
                int r8 = r8 + r9
                int r9 = r0 + 1
                r0 = r3
                r3 = r4
                goto L_0x0017
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pw.a.$$c(short, short, short):java.lang.String");
        }

        static {
            init$0();
            f12609u = 1;
            c();
            int i6 = f12608t + 107;
            f12609u = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
        }

        public a(qx qxVar) {
            this(qxVar, (byte) 0);
        }

        public static void c() {
            f12600l = new char[]{46696, 8669, 39176, 29017, 59522, 16538, 14341, 36949, 2961, 58329, 23324, 13121, 43678, 733, 64072, 21057, 52631, 42472, 7478, 62774, 27810, 50337, 48230, 5152, 36860, 26580, 57211, 46904, 12026, 34516, 32308, 54889, 16812, 14623, 37207, 2184, 57563, 22552, 46657, 8577, 39211, 29035, 59606, 16635, 14411, 36977, 2972, 58312, 23324, 13127, 43651, 704, 64074, 21091, 52652, 42401, 7455, 62838, 27838, 50406, 48185, 5241, 36790, 26540, 57098, 46957, 11944, 34545, 32289, 11925, 47396, 492, 59836, 28771, 55339, 41188, 2280, 37735, 31541, 50166, 43946, 12921, 39484, 25316, 51960, 21860, 15623, 34182, 28094, 62541, 23553, 9419, 35975, 5955, 65311, 18421, 12191, 46674, 7699, 59095, 20115, 55622, 62704, 25409, 56201, 13273, 43526, 590, 31361, 53901, 18690, 41296, 6547, 29135, 59420, 16473, 47233, 4253, 36609, 59234, 24547, 47067, 11816, 34404, 65198, 22242, 52518, 9594, 40340, 62965, 27711, 50296, 46696, 8669, 39176, 29017, 59604, 16583, 14355, 36947, 2951, 58334, 23303, 13148, 43667, 650, 64005, 21061, 52624, 42472, 7536, 62811, 27839, 50406, 48162, 5241, 36788, 26597, 57133, 46953, 11966, 34529, 32256, 54881, 16801, 14600, 37201, 2186, 57539, 58980, 29141, 51485, 8525, 47250, 4314, 26645, 49177, 23446, 46020, 2823, 25435, 64136, 21197, 43541, 521, 40341, 62966, 19831, 42316, 15540, 38132, 60479, 17526, 57249, 14334, 36667, 59242, 30560, 57541, 22570, 45143, 10648, 33223, 63777, 20820, 51862, 8923, 39425, 46696, 8669, 39176, 29017, 59604, 16583, 14355, 36947, 2951, 58334, 23303, 13148, 43667, 650, 64005, 21061, 52624, 42472, 7536, 62784, 27887, 50340, 48239, 5203, 36791, 26622, 57146, 46945, 11948, 34541, 32293, 54881, 16822, 14617, 42495, 12867, 35472, 25329, 64277, 21324, 11142, 33743, 6155, 61506, 18604, 8327, 47424, 4366, 59820, 16840, 56849, 46696, 3751, 59115, 32560, 55151, 44960};
            f12599k = -5279127172829994564L;
            f12603o = 45792;
            f12602n = 8917;
            f12604p = 60146;
            f12605q = 5079;
        }

        public static void init$0() {
            $$a = new byte[]{103, -24, 58, -98};
            $$b = 51;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: java.lang.String} */
        /* JADX WARNING: CFG modification limit reached, blocks count: 176 */
        /* JADX WARNING: Code restructure failed: missing block: B:69:0x0227, code lost:
            r1[r0] = (char) (r1[r0] - r25[2]);
            r0 = r0 + 1;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void v(boolean r23, java.lang.String r24, int[] r25, java.lang.Object[] r26) {
            /*
                r0 = r24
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
                r5 = r25[r2]
                r6 = r25[r3]
                r7 = r25[r1]
                r8 = 3
                r8 = r25[r8]
                char[] r9 = f12601m
                if (r9 == 0) goto L_0x0089
                int r11 = r9.length
                char[] r12 = new char[r11]
                r13 = 0
            L_0x0025:
                if (r13 >= r11) goto L_0x0088
                char r14 = r9[r13]
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x0070 }
                java.lang.Object[] r15 = new java.lang.Object[r3]     // Catch:{ all -> 0x0070 }
                r15[r2] = r14     // Catch:{ all -> 0x0070 }
                r14 = 127723732(0x79ce8d4, float:2.3609115E-34)
                java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x0070 }
                if (r14 != 0) goto L_0x0073
                int r14 = android.graphics.Color.alpha(r2)     // Catch:{ all -> 0x0070 }
                int r16 = r14 + 31
                int r14 = android.view.View.combineMeasuredStates(r2, r2)     // Catch:{ all -> 0x0070 }
                int r14 = r14 + 16304
                char r14 = (char) r14     // Catch:{ all -> 0x0070 }
                int r1 = android.view.View.MeasureSpec.getSize(r2)     // Catch:{ all -> 0x0070 }
                int r1 = r1 + 1100
                byte r10 = (byte) r2     // Catch:{ all -> 0x0070 }
                int r2 = r10 + 5
                byte r2 = (byte) r2     // Catch:{ all -> 0x0070 }
                int r3 = r2 + -5
                byte r3 = (byte) r3     // Catch:{ all -> 0x0070 }
                java.lang.String r21 = $$c(r10, r2, r3)     // Catch:{ all -> 0x0070 }
                r2 = 1
                java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x0070 }
                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0070 }
                r10 = 0
                r3[r10] = r2     // Catch:{ all -> 0x0070 }
                r19 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
                r20 = 0
                r17 = r14
                r18 = r1
                r22 = r3
                java.lang.Object r14 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0070 }
                goto L_0x0073
            L_0x0070:
                r0 = move-exception
                goto L_0x01a6
            L_0x0073:
                java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x0070 }
                r1 = 0
                java.lang.Object r2 = r14.invoke(r1, r15)     // Catch:{ all -> 0x0070 }
                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0070 }
                char r1 = r2.charValue()     // Catch:{ all -> 0x0070 }
                r12[r13] = r1
                r1 = 1
                int r13 = r13 + r1
                r1 = 2
                r2 = 0
                r3 = 1
                goto L_0x0025
            L_0x0088:
                r9 = r12
            L_0x0089:
                char[] r1 = new char[r6]
                r2 = 0
                java.lang.System.arraycopy(r9, r5, r1, r2, r6)
                if (r0 == 0) goto L_0x01af
                int r3 = $10
                int r3 = r3 + 43
                int r3 = r3 % 128
                $11 = r3
                char[] r3 = new char[r6]
                r4.f11799a = r2
                r2 = 0
            L_0x009e:
                int r5 = r4.f11799a
                if (r5 >= r6) goto L_0x01ae
                byte r9 = r0[r5]
                r10 = 1
                if (r9 != r10) goto L_0x00fd
                char r9 = r1[r5]
                r11 = 2
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0070 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0070 }
                r12[r10] = r2     // Catch:{ all -> 0x0070 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0070 }
                r9 = 0
                r12[r9] = r2     // Catch:{ all -> 0x0070 }
                r2 = 1156791717(0x44f33da5, float:1945.9264)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0070 }
                if (r2 != 0) goto L_0x00ed
                int r2 = android.graphics.Color.alpha(r9)     // Catch:{ all -> 0x0070 }
                int r13 = r2 + 24
                int r2 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x0070 }
                char r14 = (char) r2     // Catch:{ all -> 0x0070 }
                java.lang.String r2 = ""
                int r2 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x0070 }
                int r15 = r2 + 49
                java.lang.String r18 = "s"
                r2 = 2
                java.lang.Class[] r9 = new java.lang.Class[r2]     // Catch:{ all -> 0x0070 }
                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0070 }
                r10 = 0
                r9[r10] = r2     // Catch:{ all -> 0x0070 }
                r10 = 1
                r9[r10] = r2     // Catch:{ all -> 0x0070 }
                r16 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
                r17 = 0
                r19 = r9
                java.lang.Object r2 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0070 }
            L_0x00ed:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0070 }
                r9 = 0
                java.lang.Object r2 = r2.invoke(r9, r12)     // Catch:{ all -> 0x0070 }
                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0070 }
                char r2 = r2.charValue()     // Catch:{ all -> 0x0070 }
                r3[r5] = r2
                goto L_0x0156
            L_0x00fd:
                char r9 = r1[r5]
                r10 = 2
                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0070 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0070 }
                r10 = 1
                r11[r10] = r2     // Catch:{ all -> 0x0070 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0070 }
                r9 = 0
                r11[r9] = r2     // Catch:{ all -> 0x0070 }
                r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0070 }
                if (r2 != 0) goto L_0x0147
                int r2 = android.view.KeyEvent.getDeadChar(r9, r9)     // Catch:{ all -> 0x0070 }
                int r12 = 24 - r2
                int r2 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0070 }
                int r2 = r2 >> 16
                char r13 = (char) r2     // Catch:{ all -> 0x0070 }
                float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0070 }
                r9 = 0
                int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                int r14 = r2 + 47
                java.lang.String r17 = "q"
                r2 = 2
                java.lang.Class[] r9 = new java.lang.Class[r2]     // Catch:{ all -> 0x0070 }
                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0070 }
                r10 = 0
                r9[r10] = r2     // Catch:{ all -> 0x0070 }
                r10 = 1
                r9[r10] = r2     // Catch:{ all -> 0x0070 }
                r15 = 196969229(0xbbd830d, float:7.2997335E-32)
                r16 = 0
                r18 = r9
                java.lang.Object r2 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0070 }
            L_0x0147:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0070 }
                r9 = 0
                java.lang.Object r2 = r2.invoke(r9, r11)     // Catch:{ all -> 0x0070 }
                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0070 }
                char r2 = r2.charValue()     // Catch:{ all -> 0x0070 }
                r3[r5] = r2
            L_0x0156:
                int r2 = r4.f11799a
                char r2 = r3[r2]
                r5 = 2
                java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0070 }
                r5 = 1
                r9[r5] = r4     // Catch:{ all -> 0x0070 }
                r5 = 0
                r9[r5] = r4     // Catch:{ all -> 0x0070 }
                r5 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0070 }
                if (r5 != 0) goto L_0x019e
                int r5 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0070 }
                int r5 = r5 >> 16
                int r10 = 24 - r5
                int r5 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0070 }
                int r5 = r5 >> 8
                char r11 = (char) r5     // Catch:{ all -> 0x0070 }
                r5 = 0
                int r12 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ all -> 0x0070 }
                int r12 = 617 - r12
                byte r13 = (byte) r5     // Catch:{ all -> 0x0070 }
                byte r14 = (byte) r13     // Catch:{ all -> 0x0070 }
                byte r15 = (byte) r14     // Catch:{ all -> 0x0070 }
                java.lang.String r15 = $$c(r13, r14, r15)     // Catch:{ all -> 0x0070 }
                r13 = 2
                java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x0070 }
                java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
                r14[r5] = r13     // Catch:{ all -> 0x0070 }
                r5 = 1
                r14[r5] = r13     // Catch:{ all -> 0x0070 }
                r13 = 1187926963(0x46ce53b3, float:26409.85)
                r5 = 0
                r16 = r14
                r14 = r5
                java.lang.Object r5 = com.facetec.sdk.jf.c(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0070 }
            L_0x019e:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0070 }
                r10 = 0
                r5.invoke(r10, r9)     // Catch:{ all -> 0x0070 }
                goto L_0x009e
            L_0x01a6:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x01ad
                throw r1
            L_0x01ad:
                throw r0
            L_0x01ae:
                r1 = r3
            L_0x01af:
                if (r8 <= 0) goto L_0x01de
                int r0 = $11
                int r0 = r0 + 103
                int r2 = r0 % 128
                $10 = r2
                r2 = 2
                int r0 = r0 % r2
                if (r0 == 0) goto L_0x01cf
                char[] r0 = new char[r6]
                r2 = 1
                r3 = 0
                java.lang.System.arraycopy(r1, r3, r0, r2, r6)
                int r2 = r6 % r8
                java.lang.System.arraycopy(r0, r3, r1, r2, r8)
                int r2 = r6 - r8
                java.lang.System.arraycopy(r0, r8, r1, r3, r2)
                goto L_0x01df
            L_0x01cf:
                r3 = 0
                char[] r0 = new char[r6]
                java.lang.System.arraycopy(r1, r3, r0, r3, r6)
                int r2 = r6 - r8
                java.lang.System.arraycopy(r0, r3, r1, r2, r8)
                java.lang.System.arraycopy(r0, r8, r1, r3, r2)
                goto L_0x01df
            L_0x01de:
                r3 = 0
            L_0x01df:
                if (r23 == 0) goto L_0x01fe
                char[] r0 = new char[r6]
                r4.f11799a = r3
            L_0x01e5:
                int r2 = r4.f11799a
                if (r2 >= r6) goto L_0x01fd
                int r3 = $11
                int r3 = r3 + 13
                int r3 = r3 % 128
                $10 = r3
                int r3 = r6 - r2
                r5 = 1
                int r3 = r3 - r5
                char r3 = r1[r3]
                r0[r2] = r3
                int r2 = r2 + r5
                r4.f11799a = r2
                goto L_0x01e5
            L_0x01fd:
                r1 = r0
            L_0x01fe:
                if (r7 <= 0) goto L_0x0232
                int r0 = $10
                int r0 = r0 + 125
                int r2 = r0 % 128
                $11 = r2
                r2 = 2
                int r0 = r0 % r2
                r0 = 0
                goto L_0x0224
            L_0x020c:
                int r0 = r4.f11799a
                if (r0 >= r6) goto L_0x0232
                int r2 = $10
                int r2 = r2 + 121
                int r3 = r2 % 128
                $11 = r3
                r3 = 2
                int r2 = r2 % r3
                if (r2 != 0) goto L_0x0227
                char r2 = r1[r0]
                r5 = r25[r3]
                int r2 = r2 << r5
                char r2 = (char) r2
                r1[r0] = r2
            L_0x0224:
                r4.f11799a = r0
                goto L_0x020c
            L_0x0227:
                char r2 = r1[r0]
                r5 = r25[r3]
                int r2 = r2 - r5
                char r2 = (char) r2
                r1[r0] = r2
                r2 = 1
                int r0 = r0 + r2
                goto L_0x0224
            L_0x0232:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                r1 = 0
                r26[r1] = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pw.a.v(boolean, java.lang.String, int[], java.lang.Object[]):void");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0140, code lost:
            r1[r2] = (char) ((int) r7[r2]);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
            r0 = new java.lang.Object[2];
            r0[1] = r6;
            r0[0] = r6;
            r1 = com.facetec.sdk.jf.c(-16574455);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0153, code lost:
            if (r1 != null) goto L_0x018f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0155, code lost:
            r2 = (byte) 0;
            r6 = (byte) (r2 + 3);
            r1 = com.facetec.sdk.jf.c(24 - android.view.View.resolveSize(0, 0), (char) (44502 - (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (android.util.TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), android.widget.ExpandableListView.getPackedPositionChild(0) + 1663, 798514215, false, $$c(r2, r6, (byte) (r6 - 3)), new java.lang.Class[]{r12, r12});
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x018f, code lost:
            ((java.lang.reflect.Method) r1).invoke(r13, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x0194, code lost:
            throw r13;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void w(int r23, char r24, int r25, java.lang.Object[] r26) {
            /*
                r0 = r23
                r1 = 4
                r3 = 1
                r4 = 0
                r5 = 3
                com.facetec.sdk.gx r6 = new com.facetec.sdk.gx
                r6.<init>()
                long[] r7 = new long[r0]
                r6.f11764b = r4
            L_0x000f:
                int r8 = r6.f11764b
                java.lang.String r10 = ""
                java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
                r13 = 0
                if (r8 >= r0) goto L_0x012d
                int r14 = $11
                int r14 = r14 + 49
                int r14 = r14 % 128
                $10 = r14
                char[] r14 = f12600l
                int r15 = r25 + r8
                char r14 = r14[r15]
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x006a }
                java.lang.Object[] r15 = new java.lang.Object[r3]     // Catch:{ all -> 0x006a }
                r15[r4] = r14     // Catch:{ all -> 0x006a }
                r14 = -1537301439(0xffffffffa45ea441, float:-4.8277705E-17)
                java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x006a }
                if (r14 != 0) goto L_0x006d
                int r14 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ all -> 0x006a }
                int r16 = r14 + 24
                int r14 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x006a }
                int r14 = r14 >> 8
                char r14 = (char) r14     // Catch:{ all -> 0x006a }
                int r17 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x006a }
                int r9 = r17 >> 8
                int r9 = r9 + 855
                byte r11 = (byte) r4     // Catch:{ all -> 0x006a }
                r2 = r11 | 12
                byte r2 = (byte) r2     // Catch:{ all -> 0x006a }
                java.lang.String r21 = $$c(r11, r2, r11)     // Catch:{ all -> 0x006a }
                java.lang.Class[] r2 = new java.lang.Class[r3]     // Catch:{ all -> 0x006a }
                java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x006a }
                r2[r4] = r11     // Catch:{ all -> 0x006a }
                r19 = 1959125103(0x74c5e06f, float:1.2541925E32)
                r20 = 0
                r17 = r14
                r18 = r9
                r22 = r2
                java.lang.Object r14 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x006a }
                goto L_0x006d
            L_0x006a:
                r0 = move-exception
                goto L_0x01ed
            L_0x006d:
                java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x006a }
                java.lang.Object r2 = r14.invoke(r13, r15)     // Catch:{ all -> 0x006a }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x006a }
                r2.longValue()     // Catch:{ all -> 0x006a }
                long r14 = (long) r8
                long r16 = f12599k
                java.lang.Object[] r9 = new java.lang.Object[r1]     // Catch:{ all -> 0x006a }
                java.lang.Integer r11 = java.lang.Integer.valueOf(r24)     // Catch:{ all -> 0x006a }
                r9[r5] = r11     // Catch:{ all -> 0x006a }
                java.lang.Long r11 = java.lang.Long.valueOf(r16)     // Catch:{ all -> 0x006a }
                r16 = 2
                r9[r16] = r11     // Catch:{ all -> 0x006a }
                java.lang.Long r11 = java.lang.Long.valueOf(r14)     // Catch:{ all -> 0x006a }
                r9[r3] = r11     // Catch:{ all -> 0x006a }
                r9[r4] = r2     // Catch:{ all -> 0x006a }
                r2 = -1648189374(0xffffffff9dc2a042, float:-5.1517075E-21)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x006a }
                if (r2 != 0) goto L_0x00d4
                int r2 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x006a }
                int r2 = r2 >> 16
                int r14 = r2 + 23
                int r2 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x006a }
                char r15 = (char) r2     // Catch:{ all -> 0x006a }
                int r2 = android.view.KeyEvent.keyCodeFromString(r10)     // Catch:{ all -> 0x006a }
                int r2 = r2 + 1900
                byte r10 = (byte) r4     // Catch:{ all -> 0x006a }
                r11 = r10 | 7
                byte r11 = (byte) r11     // Catch:{ all -> 0x006a }
                java.lang.String r19 = $$c(r10, r11, r10)     // Catch:{ all -> 0x006a }
                java.lang.Class[] r10 = new java.lang.Class[r1]     // Catch:{ all -> 0x006a }
                java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ all -> 0x006a }
                r10[r4] = r11     // Catch:{ all -> 0x006a }
                r10[r3] = r11     // Catch:{ all -> 0x006a }
                r16 = 2
                r10[r16] = r11     // Catch:{ all -> 0x006a }
                java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x006a }
                r10[r5] = r11     // Catch:{ all -> 0x006a }
                r17 = 1297736812(0x4d59e46c, float:2.28476608E8)
                r18 = 0
                r16 = r2
                r20 = r10
                java.lang.Object r2 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x006a }
            L_0x00d4:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x006a }
                java.lang.Object r2 = r2.invoke(r13, r9)     // Catch:{ all -> 0x006a }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x006a }
                long r9 = r2.longValue()     // Catch:{ all -> 0x006a }
                r7[r8] = r9
                r2 = 2
                java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x006a }
                r8[r3] = r6     // Catch:{ all -> 0x006a }
                r8[r4] = r6     // Catch:{ all -> 0x006a }
                r2 = -16574455(0xffffffffff031809, float:-1.7425367E38)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x006a }
                if (r2 != 0) goto L_0x0126
                int r2 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x006a }
                int r14 = 24 - r2
                int r2 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x006a }
                r9 = 44502(0xadd6, float:6.236E-41)
                int r2 = r2 + r9
                char r15 = (char) r2     // Catch:{ all -> 0x006a }
                int r2 = android.graphics.Color.green(r4)     // Catch:{ all -> 0x006a }
                int r2 = r2 + 1662
                byte r9 = (byte) r4     // Catch:{ all -> 0x006a }
                int r10 = r9 + 3
                byte r10 = (byte) r10     // Catch:{ all -> 0x006a }
                int r11 = r10 + -3
                byte r11 = (byte) r11     // Catch:{ all -> 0x006a }
                java.lang.String r19 = $$c(r9, r10, r11)     // Catch:{ all -> 0x006a }
                r9 = 2
                java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x006a }
                r10[r4] = r12     // Catch:{ all -> 0x006a }
                r10[r3] = r12     // Catch:{ all -> 0x006a }
                r17 = 798514215(0x2f985c27, float:2.7714117E-10)
                r18 = 0
                r16 = r2
                r20 = r10
                java.lang.Object r2 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x006a }
            L_0x0126:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x006a }
                r2.invoke(r13, r8)     // Catch:{ all -> 0x006a }
                goto L_0x000f
            L_0x012d:
                char[] r1 = new char[r0]
                r6.f11764b = r4
            L_0x0131:
                int r2 = r6.f11764b
                if (r2 >= r0) goto L_0x01f5
                int r8 = $11
                int r8 = r8 + r3
                int r9 = r8 % 128
                $10 = r9
                r9 = 2
                int r8 = r8 % r9
                if (r8 == 0) goto L_0x0195
                r10 = r7[r2]
                int r0 = (int) r10
                char r0 = (char) r0
                r1[r2] = r0
                java.lang.Object[] r0 = new java.lang.Object[r9]     // Catch:{ all -> 0x006a }
                r0[r3] = r6     // Catch:{ all -> 0x006a }
                r0[r4] = r6     // Catch:{ all -> 0x006a }
                r1 = -16574455(0xffffffffff031809, float:-1.7425367E38)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x006a }
                if (r1 != 0) goto L_0x018f
                int r1 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x006a }
                int r14 = 24 - r1
                r1 = 0
                float r2 = android.util.TypedValue.complexToFraction(r4, r1, r1)     // Catch:{ all -> 0x006a }
                int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                r8 = 44502(0xadd6, float:6.236E-41)
                int r9 = r8 - r1
                char r15 = (char) r9     // Catch:{ all -> 0x006a }
                r1 = 0
                int r1 = android.widget.ExpandableListView.getPackedPositionChild(r1)     // Catch:{ all -> 0x006a }
                int r1 = r1 + 1663
                byte r2 = (byte) r4     // Catch:{ all -> 0x006a }
                int r6 = r2 + 3
                byte r6 = (byte) r6     // Catch:{ all -> 0x006a }
                int r5 = r6 + -3
                byte r5 = (byte) r5     // Catch:{ all -> 0x006a }
                java.lang.String r19 = $$c(r2, r6, r5)     // Catch:{ all -> 0x006a }
                r2 = 2
                java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x006a }
                r2[r4] = r12     // Catch:{ all -> 0x006a }
                r2[r3] = r12     // Catch:{ all -> 0x006a }
                r17 = 798514215(0x2f985c27, float:2.7714117E-10)
                r18 = 0
                r16 = r1
                r20 = r2
                java.lang.Object r1 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x006a }
            L_0x018f:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x006a }
                r1.invoke(r13, r0)     // Catch:{ all -> 0x006a }
                throw r13
            L_0x0195:
                r8 = 44502(0xadd6, float:6.236E-41)
                r14 = r7[r2]
                int r9 = (int) r14
                char r9 = (char) r9
                r1[r2] = r9
                r2 = 2
                java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x006a }
                r9[r3] = r6     // Catch:{ all -> 0x006a }
                r9[r4] = r6     // Catch:{ all -> 0x006a }
                r2 = -16574455(0xffffffffff031809, float:-1.7425367E38)
                java.lang.Object r11 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x006a }
                if (r11 != 0) goto L_0x01e4
                int r11 = android.graphics.Color.argb(r4, r4, r4, r4)     // Catch:{ all -> 0x006a }
                int r14 = 24 - r11
                int r11 = android.view.MotionEvent.axisFromString(r10)     // Catch:{ all -> 0x006a }
                r15 = 44501(0xadd5, float:6.2359E-41)
                int r15 = r15 - r11
                char r15 = (char) r15     // Catch:{ all -> 0x006a }
                r11 = 48
                int r11 = android.text.TextUtils.indexOf(r10, r11, r4)     // Catch:{ all -> 0x006a }
                int r11 = 1661 - r11
                byte r2 = (byte) r4     // Catch:{ all -> 0x006a }
                int r8 = r2 + 3
                byte r8 = (byte) r8     // Catch:{ all -> 0x006a }
                int r13 = r8 + -3
                byte r13 = (byte) r13     // Catch:{ all -> 0x006a }
                java.lang.String r19 = $$c(r2, r8, r13)     // Catch:{ all -> 0x006a }
                r2 = 2
                java.lang.Class[] r8 = new java.lang.Class[r2]     // Catch:{ all -> 0x006a }
                r8[r4] = r12     // Catch:{ all -> 0x006a }
                r8[r3] = r12     // Catch:{ all -> 0x006a }
                r17 = 798514215(0x2f985c27, float:2.7714117E-10)
                r18 = 0
                r16 = r11
                r20 = r8
                java.lang.Object r11 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x006a }
            L_0x01e4:
                java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11     // Catch:{ all -> 0x006a }
                r2 = 0
                r11.invoke(r2, r9)     // Catch:{ all -> 0x006a }
                r13 = 0
                goto L_0x0131
            L_0x01ed:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x01f4
                throw r1
            L_0x01f4:
                throw r0
            L_0x01f5:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                int r1 = $11
                int r1 = r1 + 45
                int r2 = r1 % 128
                $10 = r2
                r2 = 2
                int r1 = r1 % r2
                if (r1 != 0) goto L_0x0209
                r26[r4] = r0
                return
            L_0x0209:
                r0 = 0
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pw.a.w(int, char, int, java.lang.Object[]):void");
        }

        private static void x(String str, int i6, Object[] objArr) {
            Object obj;
            int i9 = 1;
            char c9 = 2;
            if (str != null) {
                int i10 = $10 + 121;
                $11 = i10 % 128;
                if (i10 % 2 != 0) {
                    obj = str.toCharArray();
                } else {
                    str.toCharArray();
                    throw null;
                }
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
                    $10 = ($11 + 81) % 128;
                    cArr3[0] = cArr[i11];
                    cArr3[i9] = cArr[i11 + i9];
                    int i12 = 58224;
                    int i13 = 0;
                    while (i13 < 16) {
                        $10 = ($11 + 67) % 128;
                        char c10 = cArr3[i9];
                        char c11 = cArr3[0];
                        CharSequence charSequence = "";
                        int i14 = (c11 + i12) ^ ((c11 << 4) + ((char) ((int) (((long) f12604p) ^ -3091661611424409753L))));
                        int i15 = c11 >>> 5;
                        try {
                            Object[] objArr2 = new Object[4];
                            objArr2[3] = Integer.valueOf(f12605q);
                            objArr2[c9] = Integer.valueOf(i15);
                            objArr2[i9] = Integer.valueOf(i14);
                            objArr2[0] = Integer.valueOf(c10);
                            Object c12 = jf.c(1517008257);
                            if (c12 == null) {
                                int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 96;
                                Class[] clsArr = new Class[4];
                                Class cls = Integer.TYPE;
                                clsArr[0] = cls;
                                clsArr[i9] = cls;
                                clsArr[c9] = cls;
                                clsArr[3] = cls;
                                c12 = jf.c((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 24, (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 636), touchSlop, -1963920977, false, "x", clsArr);
                            }
                            char charValue = ((Character) ((Method) c12).invoke((Object) null, objArr2)).charValue();
                            cArr3[i9] = charValue;
                            char c13 = cArr3[0];
                            int i16 = (charValue + i12) ^ ((charValue << 4) + ((char) ((int) (((long) f12603o) ^ -3091661611424409753L))));
                            int i17 = charValue >>> 5;
                            Object[] objArr3 = new Object[4];
                            objArr3[3] = Integer.valueOf(f12602n);
                            objArr3[2] = Integer.valueOf(i17);
                            objArr3[1] = Integer.valueOf(i16);
                            objArr3[0] = Integer.valueOf(c13);
                            Object c14 = jf.c(1517008257);
                            if (c14 == null) {
                                int i18 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 25;
                                CharSequence charSequence2 = charSequence;
                                Class cls2 = Integer.TYPE;
                                c14 = jf.c(i18, (char) (TextUtils.indexOf(charSequence2, charSequence2) + 636), 144 - AndroidCharacter.getMirror('0'), -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
                            }
                            cArr3[0] = ((Character) ((Method) c14).invoke((Object) null, objArr3)).charValue();
                            i12 -= 40503;
                            i13++;
                            $10 = ($11 + 47) % 128;
                            i9 = 1;
                            c9 = 2;
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th;
                        }
                    }
                    CharSequence charSequence3 = "";
                    int i19 = hiVar.f11810a;
                    cArr2[i19] = cArr3[0];
                    cArr2[i19 + 1] = cArr3[1];
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = hiVar;
                    objArr4[0] = hiVar;
                    Object c15 = jf.c(-1573561634);
                    if (c15 == null) {
                        byte b9 = (byte) 0;
                        byte b10 = (byte) (b9 + 2);
                        String $$c = $$c(b9, b10, (byte) (b10 - 2));
                        Class<Object> cls3 = Object.class;
                        c15 = jf.c(View.resolveSize(0, 0) + 24, (char) (11927 - TextUtils.indexOf(charSequence3, charSequence3)), (Process.myPid() >> 22) + 1971, 1924013808, false, $$c, new Class[]{cls3, cls3});
                    }
                    ((Method) c15).invoke((Object) null, objArr4);
                    i9 = 1;
                    c9 = 2;
                } else {
                    objArr[0] = new String(cArr2, 0, i6);
                    return;
                }
            }
        }

        public final void a(int i6, int i9, int i10) {
            if (i6 < i9) {
                this.f12611b.h(i6 | i10);
                int i11 = f12606r + 87;
                f12607s = i11 % 128;
                if (i11 % 2 == 0) {
                    int i12 = 19 / 0;
                    return;
                }
                return;
            }
            this.f12611b.h(i10 | i9);
            int i13 = i6 - i9;
            f12606r = (f12607s + 19) % 128;
            while (i13 >= 128) {
                this.f12611b.h((i13 & 127) | 128);
                i13 >>>= 7;
            }
            this.f12611b.h(i13);
        }

        public final int b(int i6) {
            int i9;
            if (i6 <= 0) {
                return 0;
            }
            int i10 = (f12607s + 69) % 128;
            f12606r = i10;
            int length = this.j.length - 1;
            f12607s = (i10 + 75) % 128;
            int i11 = 0;
            while (true) {
                i9 = this.f12617h;
                if (length < i9 || i6 <= 0) {
                    Object obj = this.j;
                    int i12 = i9 + 1;
                    int i13 = i9 + 1 + i11;
                } else {
                    int i14 = this.j[length].f12580g;
                    i6 -= i14;
                    this.f12615f -= i14;
                    this.f12616g--;
                    i11++;
                    length--;
                }
            }
            Object obj2 = this.j;
            int i122 = i9 + 1;
            int i132 = i9 + 1 + i11;
            try {
                Object[] objArr = new Object[5];
                objArr[4] = Integer.valueOf(this.f12616g);
                objArr[3] = Integer.valueOf(i132);
                objArr[2] = obj2;
                objArr[1] = Integer.valueOf(i122);
                objArr[0] = obj2;
                Object[] objArr2 = new Object[1];
                v(true, "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001", new int[]{0, 16, 96, 0}, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                v(true, (String) null, new int[]{16, 9, 160, 4}, objArr3);
                Class<Object> cls2 = Object.class;
                Class cls3 = Integer.TYPE;
                cls.getMethod((String) objArr3[0], new Class[]{cls2, cls3, cls2, cls3, cls3}).invoke((Object) null, objArr);
                pt[] ptVarArr = this.j;
                int i15 = this.f12617h;
                Arrays.fill(ptVarArr, i15 + 1, i15 + 1 + i11, (Object) null);
                this.f12617h += i11;
                return i11;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }

        public final void d(qz qzVar) {
            int i6 = f12606r;
            int i9 = i6 + 63;
            f12607s = i9 % 128;
            if (i9 % 2 != 0) {
                if (this.f12618i) {
                    f12607s = (i6 + 93) % 128;
                    qh.a();
                    if (qh.e(qzVar) < qzVar.i()) {
                        qx qxVar = new qx();
                        qh.a();
                        qh.e(qzVar, qxVar);
                        qz m4 = qxVar.m();
                        a(m4.i(), 127, 128);
                        this.f12611b.d(m4);
                        return;
                    }
                }
                a(qzVar.i(), 127, 0);
                this.f12611b.d(qzVar);
                int i10 = f12607s + 109;
                f12606r = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
                return;
            }
            throw null;
        }

        public final void e() {
            int i6 = f12606r + 17;
            f12607s = i6 % 128;
            if (i6 % 2 == 0) {
                Arrays.fill(this.j, (Object) null);
                this.f12617h = this.j.length;
                this.f12616g = 0;
                this.f12615f = 1;
            } else {
                Arrays.fill(this.j, (Object) null);
                this.f12617h = this.j.length - 1;
                this.f12616g = 0;
                this.f12615f = 0;
            }
            f12606r = (f12607s + 1) % 128;
        }

        private a(qx qxVar, byte b9) {
            this.f12610a = Integer.MAX_VALUE;
            pt[] ptVarArr = new pt[8];
            this.j = ptVarArr;
            this.f12617h = ptVarArr.length - 1;
            this.f12616g = 0;
            this.f12615f = 0;
            this.f12614e = 4096;
            this.f12612c = 4096;
            this.f12618i = true;
            this.f12611b = qxVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: java.lang.Object[]} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(com.facetec.sdk.pt r14) {
            /*
                r13 = this;
                r0 = 0
                r1 = 3
                r2 = 4
                r3 = 5
                r4 = 2
                r5 = 1
                int r6 = r14.f12580g
                int r7 = r13.f12612c
                if (r6 <= r7) goto L_0x0018
                int r14 = f12607s
                int r14 = r14 + 111
                int r14 = r14 % 128
                f12606r = r14
                r13.e()
                return
            L_0x0018:
                int r8 = r13.f12615f
                int r8 = r8 + r6
                int r8 = r8 - r7
                r13.b((int) r8)
                int r7 = r13.f12616g
                int r7 = r7 + r5
                com.facetec.sdk.pt[] r8 = r13.j
                int r9 = r8.length
                if (r7 <= r9) goto L_0x00ab
                int r7 = f12606r
                int r9 = r7 + 125
                int r10 = r9 % 128
                f12607s = r10
                int r9 = r9 % r4
                if (r9 != 0) goto L_0x0038
                int r9 = r8.length
            L_0x0033:
                com.facetec.sdk.pt[] r9 = new com.facetec.sdk.pt[r9]
                int r10 = r8.length
                int r11 = r8.length
                goto L_0x003b
            L_0x0038:
                int r9 = r8.length
                int r9 = r9 << r5
                goto L_0x0033
            L_0x003b:
                int r7 = r7 + 45
                int r7 = r7 % 128
                f12607s = r7
                java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch:{ all -> 0x00a2 }
                java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x00a2 }
                r7[r2] = r11     // Catch:{ all -> 0x00a2 }
                java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x00a2 }
                r7[r1] = r10     // Catch:{ all -> 0x00a2 }
                r7[r4] = r9     // Catch:{ all -> 0x00a2 }
                java.lang.Integer r10 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x00a2 }
                r7[r5] = r10     // Catch:{ all -> 0x00a2 }
                r7[r0] = r8     // Catch:{ all -> 0x00a2 }
                java.lang.String r8 = "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001"
                r10 = 16
                r11 = 96
                int[] r11 = new int[]{r0, r10, r11, r0}     // Catch:{ all -> 0x00a2 }
                java.lang.Object[] r12 = new java.lang.Object[r5]     // Catch:{ all -> 0x00a2 }
                v(r5, r8, r11, r12)     // Catch:{ all -> 0x00a2 }
                r8 = r12[r0]     // Catch:{ all -> 0x00a2 }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x00a2 }
                java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x00a2 }
                r11 = 9
                r12 = 160(0xa0, float:2.24E-43)
                int[] r10 = new int[]{r10, r11, r12, r2}     // Catch:{ all -> 0x00a2 }
                java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x00a2 }
                r12 = 0
                v(r5, r12, r10, r11)     // Catch:{ all -> 0x00a2 }
                r10 = r11[r0]     // Catch:{ all -> 0x00a2 }
                java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x00a2 }
                java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x00a2 }
                java.lang.Class<java.lang.Object> r11 = java.lang.Object.class
                r3[r0] = r11     // Catch:{ all -> 0x00a2 }
                java.lang.Class r0 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00a2 }
                r3[r5] = r0     // Catch:{ all -> 0x00a2 }
                r3[r4] = r11     // Catch:{ all -> 0x00a2 }
                r3[r1] = r0     // Catch:{ all -> 0x00a2 }
                r3[r2] = r0     // Catch:{ all -> 0x00a2 }
                java.lang.reflect.Method r0 = r8.getMethod(r10, r3)     // Catch:{ all -> 0x00a2 }
                r0.invoke(r12, r7)     // Catch:{ all -> 0x00a2 }
                com.facetec.sdk.pt[] r0 = r13.j
                int r0 = r0.length
                int r0 = r0 - r5
                r13.f12617h = r0
                r13.j = r9
                goto L_0x00ab
            L_0x00a2:
                r14 = move-exception
                java.lang.Throwable r0 = r14.getCause()
                if (r0 == 0) goto L_0x00aa
                throw r0
            L_0x00aa:
                throw r14
            L_0x00ab:
                int r0 = r13.f12617h
                int r1 = r0 + -1
                r13.f12617h = r1
                com.facetec.sdk.pt[] r1 = r13.j
                r1[r0] = r14
                int r14 = r13.f12616g
                int r14 = r14 + r5
                r13.f12616g = r14
                int r14 = r13.f12615f
                int r14 = r14 + r6
                r13.f12615f = r14
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pw.a.b(com.facetec.sdk.pt):void");
        }

        public static Object[] b(Context context, int i6, int i9) {
            Context context2 = context;
            int i10 = i6;
            int i11 = i9;
            Class<String> cls = String.class;
            String str = "";
            if (context2 == null) {
                Object[] objArr = new Object[4];
                objArr[0] = new int[1];
                int[] iArr = new int[1];
                objArr[2] = iArr;
                int[] iArr2 = new int[1];
                objArr[3] = iArr2;
                iArr2[0] = i10;
                iArr[0] = i10;
                objArr[1] = null;
                int i12 = h.i(393715812);
                int i13 = ~i12;
                int i14 = (((~(i12 | -67174497)) | (~(i13 | 1275143777)) | (~(77944948 | i13))) * 568) + (((~(-77944949 | i12)) | (~(-1275143778 | i12)) | (~(1285914229 | i13))) * -568) + (((~(-77944949 | i13)) | 67174496 | (~(-1275143778 | i13))) * -1136) + 1108338541;
                int c9 = fq.AnonymousClass1.c();
                int i15 = -(-(i14 * -500));
                int i16 = (i15 << 1) - i15;
                int i17 = ~(~i14);
                int i18 = (-1 ^ i14) | i14;
                int i19 = ~((i18 & c9) | (i18 ^ c9));
                int i20 = -(-(((i17 & i19) | (i17 ^ i19)) * HttpStatus.HTTP_NOT_IMPLEMENTED));
                int i21 = (i16 ^ i20) + ((i20 & i16) << 1);
                int i22 = (i21 << 1) - i21;
                int i23 = ~c9;
                int i24 = i23 | (-1 ^ i23);
                int i25 = -(-((~((i14 & i24) | (i24 ^ i14))) * HttpStatus.HTTP_NOT_IMPLEMENTED));
                int i26 = (i11 - (~(-(-((i22 & i25) + (i25 | i22)))))) - 1;
                int i27 = i26 << 13;
                int i28 = (i26 | i27) & (~(i26 & i27));
                int i29 = i28 >>> 17;
                int i30 = (i28 | i29) & (~(i28 & i29));
                int i31 = i30 << 5;
                ((int[]) objArr[0])[0] = ((~i30) & i31) | ((~i31) & i30);
                return objArr;
            }
            try {
                int i32 = -KeyEvent.keyCodeFromString(str);
                int i33 = (i32 * 46) + 1748;
                int i34 = ~i10;
                int i35 = ~((-39 ^ i34) | (-39 & i34));
                int i36 = ((i32 ^ i35) | (i35 & i32)) * -90;
                int i37 = ((i33 | i36) << 1) - (i36 ^ i33);
                int i38 = -(-(((~(-39 | i10)) | (~((i32 ^ 38) | (i32 & 38)))) * -45));
                int i39 = ((i37 | i38) << 1) - (i37 ^ i38);
                int i40 = ~i32;
                int i41 = ~((i40 ^ i10) | (i40 & i10));
                int i42 = (-39 ^ i41) | (i41 & -39);
                int i43 = ~(i32 | i34);
                byte modifierMetaStateMask = (byte) KeyEvent.getModifierMetaStateMask();
                int i44 = modifierMetaStateMask * -947;
                int i45 = ((i44 | 949) << 1) - (i44 ^ 949);
                int i46 = ~modifierMetaStateMask;
                int i47 = -2 & i10;
                int i48 = -(-(((~((-2 ^ i10) | i47)) | i46) * -948));
                int i49 = (i45 ^ i48) + ((i48 & i45) << 1);
                int i50 = (i46 ^ -2) | (i46 & -2);
                Object[] objArr2 = new Object[1];
                w((i39 - (~(((i42 ^ i43) | (i42 & i43)) * 45))) - 1, (char) (ViewConfiguration.getPressedStateDuration() >> 16), ((((~((i50 & i34) | (i50 ^ i34))) * -948) + i49) - (~(((modifierMetaStateMask ^ -2) | (modifierMetaStateMask & -2)) * 948))) - 1, objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                int i51 = -(-Color.green(0));
                int i52 = ((i51 | 31) << 1) - (i51 ^ 31);
                Object[] objArr4 = new Object[1];
                x("ድ㰎镝끼㉎꺎씖䒐씣䪫觘Ŧ燚鯅㴯窈룫镝끼㉎꺎씖䒐씣䪫頏᮳纚仆", i52, objArr4);
                Object[] objArr5 = {(String) objArr4[0]};
                int i53 = -(-TextUtils.indexOf(str, str, 0, 0));
                Object[] objArr6 = new Object[1];
                w((i53 & 38) + (i53 | 38), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), objArr6);
                objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(new Class[]{cls}).newInstance(objArr5);
                int i54 = -(-TextUtils.indexOf(str, '0', 0, 0));
                int i55 = (i54 & 32) + (i54 | 32);
                int axisFromString = MotionEvent.axisFromString(str);
                int i56 = axisFromString * -244;
                int i57 = (i56 ^ 246) + ((i56 & 246) << 1);
                int i58 = ~(-2 | i34);
                int i59 = ~(-2 | axisFromString);
                int i60 = -(-(((i58 ^ i59) | (i59 & i58)) * -245));
                int i61 = ((~((-2 ^ i10) | (-2 & i10))) * -245) + (((i57 | i60) << 1) - (i60 ^ i57));
                int i62 = ~((-2 & i10) | (-2 ^ i10));
                int i63 = axisFromString ^ i62;
                Object[] objArr7 = new Object[1];
                w(i55, (char) ((i61 - (~(((i62 & axisFromString) | i63) * 245))) - 1), ((byte) KeyEvent.getModifierMetaStateMask()) + 39, objArr7);
                Object[] objArr8 = {(String) objArr7[0]};
                int i64 = -TextUtils.getCapsMode(str, 0, 0);
                int b9 = ph.b();
                int i65 = (i64 * 758) - 28728;
                int i66 = ~b9;
                int i67 = -(-(((i66 & i64) | (i64 ^ i66)) * -757));
                int i68 = ((((i65 | i67) << 1) - (i65 ^ i67)) - (~(-(-((~((-39 | i64) | b9)) * 1514))))) - 1;
                int i69 = ~((~i64) | -39);
                int i70 = ~(-39 | (~b9));
                int i71 = (i64 & 38) | (i64 ^ 38);
                int i72 = -(-(((~((i71 & b9) | (i71 ^ b9))) | (i70 & i69) | (i69 ^ i70)) * 757));
                int i73 = ((i68 | i72) << 1) - (i72 ^ i68);
                int i74 = -(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                Object[] objArr9 = new Object[1];
                w(i73, (char) ((i74 ^ 1) + ((i74 & 1) << 1)), (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) - 1, objArr9);
                objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(new Class[]{cls}).newInstance(objArr8);
                int i75 = -(Process.myPid() >> 22);
                int i76 = (i75 ^ 23) + ((i75 & 23) << 1);
                Object[] objArr10 = new Object[1];
                x("ӻᅪ㠟ﳿ쓝醗렱셭걍쭃᥽륂뺿蠌둹͐걍쭃㛸㒽偋אּ", i76, objArr10);
                Class<?> cls2 = Class.forName((String) objArr10[0]);
                int i77 = -(KeyEvent.getMaxKeyCode() >> 16);
                int i78 = (i77 & 17) + (i77 | 17);
                Object[] objArr11 = new Object[1];
                x("㚃␯寧꺮ጏట╖ꗋ㚃␯㌧跤郏㚃␯䅫姪", i78, objArr11);
                Object invoke = cls2.getMethod((String) objArr11[0], (Class[]) null).invoke(context2, (Object[]) null);
                Object[] objArr12 = new Object[1];
                x("ӻᅪ㠟ﳿ쓝醗렱셭걍쭃᥽륂뺿蠌둹͐걍쭃㛸㒽偋אּ", (ViewConfiguration.getTapTimeout() >> 16) + 23, objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                int indexOf = TextUtils.indexOf(str, str, 0);
                int c10 = gd.AnonymousClass2.c();
                int i79 = indexOf * 659;
                int i80 = ((i79 | -9198) << 1) - (i79 ^ -9198);
                int i81 = ~((~indexOf) | 14);
                int i82 = ~((-15 ^ indexOf) | (-15 & indexOf));
                int i83 = (c10 & indexOf) | (indexOf ^ c10);
                int i84 = ((i81 ^ i82) | (i82 & i81) | (~i83)) * -658;
                int i85 = ((~((-15 ^ indexOf) | (-15 & indexOf))) * 658) + (i80 & i84) + (i84 | i80);
                int i86 = ~((-15 & indexOf) | (-15 ^ indexOf));
                int i87 = ~i83;
                int i88 = ((i86 & i87) | (i86 ^ i87)) * 658;
                int i89 = ((i85 | i88) << 1) - (i88 ^ i85);
                Object[] objArr13 = new Object[1];
                x("㚃␯寧꺮ጏట╖ꗋ㚃␯끿듩焖킣", i89, objArr13);
                Object invoke2 = cls3.getMethod((String) objArr13[0], (Class[]) null).invoke(context2, (Object[]) null);
                Object[] objArr14 = new Object[2];
                objArr14[1] = 64;
                objArr14[0] = invoke2;
                int size = View.MeasureSpec.getSize(0);
                int i90 = (size * 905) - 29799;
                int i91 = ~size;
                int i92 = -(-(((~((i91 ^ i10) | (i91 & i10))) | (~((i34 ^ 33) | (i34 & 33)))) * -1808));
                int i93 = (i90 ^ i92) + ((i90 & i92) << 1);
                int i94 = ~((i91 ^ -34) | (i91 & -34) | i10);
                int i95 = ~i10;
                int i96 = (size & i95) | (i95 ^ size);
                int i97 = -(-((i94 | (~((i96 ^ 33) | (i96 & 33)))) * 904));
                int i98 = ((i93 | i97) << 1) - (i97 ^ i93);
                int i99 = ~((i91 ^ 33) | (i91 & 33));
                int i100 = ~((-34 & i10) | (-34 ^ i10));
                int i101 = (i99 & i100) | (i99 ^ i100);
                int i102 = ~i96;
                int i103 = i101 ^ i102;
                int i104 = -(SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1));
                int c11 = C0513y.c();
                int i105 = i104 * -515;
                int i106 = (i105 ^ 20245203) + ((i105 & 20245203) << 1);
                int i107 = ~(-39160 | c11);
                int i108 = ~c11;
                int i109 = ~((i108 ^ i104) | (i108 & i104));
                int i110 = (i107 ^ i109) | (i109 & i107);
                int i111 = ~c11;
                int i112 = ~((i111 ^ 39159) | (i111 & 39159));
                int i113 = -(-(((i110 ^ i112) | (i110 & i112)) * -516));
                int i114 = (i106 ^ i113) + ((i113 & i106) << 1);
                int i115 = ~i104;
                int i116 = (-39160 & i115) | (i115 ^ -39160);
                int i117 = ~((i116 & c11) | (i116 ^ c11));
                int i118 = (i115 ^ i108) | (i108 & i115);
                int i119 = ~((i118 & 39159) | (i118 ^ 39159));
                int i120 = ((i117 & i119) | (i117 ^ i119)) * 516;
                int i121 = ((i114 | i120) << 1) - (i114 ^ i120);
                int i122 = ~((i115 & 39159) | (i115 ^ 39159));
                int i123 = ((i122 & i112) | (i122 ^ i112)) * 516;
                int i124 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
                Object[] objArr15 = new Object[1];
                w((i98 - (~(-(-(((i102 & i101) | i103) * 904))))) - 1, (char) ((i121 & i123) + (i123 | i121)), (i124 & 69) + (i124 | 69), objArr15);
                Class<?> cls4 = Class.forName((String) objArr15[0]);
                Object[] objArr16 = new Object[1];
                x("㚃␯寧꺮ጏట╖ꗋ㚃␯됽Ⱪ譆恌", TextUtils.lastIndexOf(str, '0', 0, 0) + 15, objArr16);
                Object invoke3 = cls4.getMethod((String) objArr16[0], new Class[]{cls, Integer.TYPE}).invoke(invoke, objArr14);
                int resolveSize = View.resolveSize(0, 0);
                int c12 = fq.AnonymousClass1.c();
                int i125 = (resolveSize * -419) + 12630;
                int i126 = -(-((~((c12 ^ 30) | (c12 & 30))) * 420));
                int i127 = ((i125 | i126) << 1) - (i125 ^ i126);
                int i128 = ~resolveSize;
                int i129 = (((i128 & 30) | (i128 ^ 30)) * -420) + i127;
                int i130 = ~resolveSize;
                int i131 = ~((i130 & -31) | (i130 ^ -31));
                int i132 = ~c12;
                int i133 = ((~((i132 & 30) | (i132 ^ 30))) | i131) * 420;
                int i134 = -(-(Process.myTid() >> 22));
                Object[] objArr17 = new Object[1];
                w((i129 & i133) + (i133 | i129), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 17042), (i134 & 102) + (i134 | 102), objArr17);
                Class<?> cls5 = Class.forName((String) objArr17[0]);
                Object[] objArr18 = new Object[1];
                x("탞ꫲ䘷鋗殊?ԑ銊", 9 - (~(-View.MeasureSpec.getMode(0))), objArr18);
                Object[] objArr19 = (Object[]) cls5.getField((String) objArr18[0]).get(invoke3);
                int length = objArr19.length;
                int i135 = 0;
                while (i135 < length) {
                    Object obj = objArr19[i135];
                    int tapTimeout = ViewConfiguration.getTapTimeout() >> 16;
                    int a3 = gd.AnonymousClass14.a();
                    int i136 = tapTimeout * -112;
                    int i137 = (i136 ^ -560) + ((i136 & -560) << 1);
                    int i138 = ~a3;
                    int i139 = ~((-6 ^ i138) | (-6 & i138));
                    int i140 = ((tapTimeout ^ i139) | (i139 & tapTimeout)) * 226;
                    int i141 = ((i137 | i140) << 1) - (i140 ^ i137);
                    int i142 = ~tapTimeout;
                    int i143 = (~((i142 ^ a3) | (i142 & a3))) | (~(i142 | 5));
                    Object[] objArr20 = objArr19;
                    int i144 = (~a3) | -6;
                    int i145 = ~((i144 & tapTimeout) | (i144 ^ tapTimeout));
                    int i146 = ((i145 & i143) | (i143 ^ i145)) * -113;
                    int i147 = ((i141 | i146) << 1) - (i141 ^ i146);
                    int i148 = (~((-6 ^ a3) | (-6 & a3))) * 113;
                    int i149 = ((i147 | i148) << 1) - (i148 ^ i147);
                    Object[] objArr21 = new Object[1];
                    x("薧퍷櫻", i149, objArr21);
                    Object[] objArr22 = {(String) objArr21[0]};
                    char c13 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int i150 = -(-(ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)));
                    int i151 = ((i150 | 132) << 1) - (i150 ^ 132);
                    Object[] objArr23 = new Object[1];
                    w((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 37, c13, i151, objArr23);
                    Class<?> cls6 = Class.forName((String) objArr23[0]);
                    int i152 = (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1));
                    int i153 = ((~((i10 ^ 10) | (i10 & 10))) * 420) + (i152 * -419) + 4210;
                    int i154 = ~i152;
                    int i155 = -(-(((i154 ^ 10) | (i154 & 10)) * -420));
                    int i156 = (i153 ^ i155) + ((i153 & i155) << 1);
                    int i157 = ~(i154 | -11);
                    int i158 = ~((i95 ^ 10) | (i95 & 10));
                    Object[] objArr24 = new Object[1];
                    x("㚃␯醑蛔労N絜ꋪ멆碅评遣", (i156 - (~(((i157 & i158) | (i157 ^ i158)) * 420))) - 1, objArr24);
                    Object invoke4 = cls6.getMethod((String) objArr24[0], new Class[]{cls}).invoke((Object) null, objArr22);
                    int i159 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int i160 = (i159 * 375) - 20916;
                    int i161 = ~i159;
                    int i162 = length;
                    int i163 = (i95 ^ i159) | (i95 & i159);
                    Class<String> cls7 = cls;
                    int i164 = ((~i163) | (~((i161 ^ 28) | (i161 & 28)))) * -374;
                    int i165 = (i160 ^ i164) + ((i164 & i160) << 1);
                    int i166 = -(-((~((-29 ^ i159) | (i159 & -29))) * 748));
                    int i167 = ((i165 | i166) << 1) - (i166 ^ i165);
                    int i168 = ~((i161 ^ -29) | (-29 & i161));
                    int i169 = ~i163;
                    int i170 = ((i169 & i168) | (i168 ^ i169)) * 374;
                    int i171 = (i167 & i170) + (i170 | i167);
                    int i172 = -(ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int e9 = bs.e();
                    int i173 = i172 * 960;
                    int i174 = (i173 & -39273579) + (i173 | -39273579);
                    int i175 = ~e9;
                    int i176 = i135;
                    int i177 = (i174 - (~(-(-(((~((i172 ^ e9) | (i172 & e9))) | (~((-20488 ^ i175) | (-20488 & i175)))) * 959))))) - 1;
                    int i178 = ((i177 | 19647992) << 1) - (i177 ^ 19647992);
                    int i179 = ~((-20488 & e9) | (-20488 ^ e9));
                    int i180 = ~((i172 & i175) | (i175 ^ i172));
                    int i181 = -(-(((i180 & i179) | (i179 ^ i180)) * 959));
                    int i182 = -(TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    Object[] objArr25 = new Object[1];
                    w(i171, (char) ((i178 & i181) + (i178 | i181)), (i182 & 169) + (i182 | 169), objArr25);
                    Class<?> cls8 = Class.forName((String) objArr25[0]);
                    int offsetBefore = TextUtils.getOffsetBefore(str, 0);
                    int i183 = ((offsetBefore | 11) << 1) - (offsetBefore ^ 11);
                    int i184 = -(ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    int myTid = Process.myTid() >> 22;
                    int i185 = (myTid & 197) + (myTid | 197);
                    Object[] objArr26 = new Object[1];
                    w(i183, (char) ((i184 ^ 49431) + ((i184 & 49431) << 1)), i185, objArr26);
                    Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls8.getMethod((String) objArr26[0], (Class[]) null).invoke(obj, (Object[]) null))};
                    int i186 = -Color.green(0);
                    int i187 = i186 * -515;
                    int i188 = (i187 & 19129) + (i187 | 19129);
                    int i189 = (~((-38 ^ i10) | (-38 & i10))) | (~(i95 | i186));
                    int i190 = ~((i95 ^ 37) | (i95 & 37));
                    int i191 = ((i189 & i190) | (i189 ^ i190)) * -516;
                    int i192 = ~i186;
                    int i193 = (i192 ^ -38) | (i192 & -38);
                    int i194 = ~((i193 & i10) | (i193 ^ i10));
                    int i195 = (i192 ^ i34) | (i192 & i34);
                    int i196 = ~((i195 & 37) | (i195 ^ 37));
                    int i197 = ((((i188 | i191) << 1) - (i191 ^ i188)) - (~(((i194 & i196) | (i194 ^ i196)) * 516))) - 1;
                    int i198 = ((~((i192 & 37) | (i192 ^ 37))) | (~(i34 | 37))) * 516;
                    int indexOf2 = TextUtils.indexOf(str, str, 0);
                    int e10 = bs.e();
                    int i199 = (indexOf2 * 758) - 99792;
                    int i200 = ~e10;
                    int i201 = -(-(((indexOf2 ^ i200) | (indexOf2 & i200)) * -757));
                    int i202 = (i199 ^ i201) + ((i201 & i199) << 1);
                    int i203 = -133 | indexOf2;
                    int i204 = i203 ^ e10;
                    int i205 = ~((~indexOf2) | -133);
                    int i206 = ~((-133 ^ i200) | (-133 & i200));
                    int i207 = (i205 & i206) | (i205 ^ i206);
                    int i208 = (indexOf2 & 132) | (indexOf2 ^ 132);
                    int i209 = ~((e10 & i208) | (i208 ^ e10));
                    Object[] objArr28 = new Object[1];
                    w(((i197 | i198) << 1) - (i198 ^ i197), (char) View.getDefaultSize(0, 0), (((i209 & i207) | (i207 ^ i209)) * 757) + ((i202 - (~((~((i203 & e10) | i204)) * 1514))) - 1), objArr28);
                    Class<?> cls9 = Class.forName((String) objArr28[0]);
                    Object[] objArr29 = new Object[1];
                    x("㚃␯瓈㑪パ襐ﴣ푧鿊༆楥駵⭃벞ⲭ﵍殊?评遣", 19 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr29);
                    int i210 = 0;
                    Object invoke5 = cls9.getMethod((String) objArr29[0], new Class[]{InputStream.class}).invoke(invoke4, objArr27);
                    int i211 = 0;
                    int i212 = 2;
                    while (i211 < i212) {
                        Object obj2 = objArr3[i211];
                        int lastIndexOf = TextUtils.lastIndexOf(str, '0', i210, i210);
                        int i213 = -Color.alpha(i210);
                        int i214 = ~i213;
                        int i215 = ((i214 | 208) * -1434) + ((i213 * -716) - -298480);
                        int i216 = ~(i34 | 208);
                        int i217 = ~(i213 | 208);
                        int i218 = (i216 ^ i217) | (i216 & i217);
                        int i219 = ~((i214 ^ -209) | (i214 & -209) | i10);
                        int i220 = i218 ^ i219;
                        int i221 = ~i213;
                        int i222 = (i221 & -209) | (i221 ^ -209);
                        int i223 = (~((i213 & 208) | (i213 ^ 208))) | (~((i222 & i34) | (i222 ^ i34)));
                        int i224 = ~((i10 ^ 208) | (i10 & 208));
                        int i225 = ((i223 & i224) | (i223 ^ i224)) * 717;
                        Object[] objArr30 = new Object[1];
                        w((lastIndexOf & 35) + (lastIndexOf | 35), (char) ('0' - AndroidCharacter.getMirror('0')), i225 + ((i215 - (~(((i218 & i219) | i220) * 717))) - 1), objArr30);
                        Class<?> cls10 = Class.forName((String) objArr30[0]);
                        int doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() >> 16;
                        int i226 = (doubleTapTimeout & 23) + (doubleTapTimeout | 23);
                        int i227 = -(ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int i228 = ~i227;
                        Object[] objArr31 = objArr3;
                        int i229 = (i228 & -5019) | (i228 ^ -5019);
                        int i230 = ~((i229 & i95) | (i229 ^ i95));
                        int i231 = ~i227;
                        String str2 = str;
                        int i232 = ~((i231 & 5018) | (i231 ^ 5018) | i10);
                        int i233 = (i230 & i232) | (i230 ^ i232);
                        int i234 = (-5019 ^ i227) | (-5019 & i227);
                        int i235 = ~((i234 & i10) | (i234 ^ i10));
                        int i236 = (((i233 & i235) | (i233 ^ i235)) * 765) + ((i227 * -1529) - 3833752);
                        int i237 = ((~((i231 ^ -5019) | (i231 & -5019))) | (~(i228 | i34))) * 1530;
                        int i238 = ((i236 | i237) << 1) - (i236 ^ i237);
                        int i239 = ~((i231 ^ i10) | (i231 & i10));
                        int i240 = (-5019 ^ i34) | (-5019 & i34);
                        int i241 = ~((i227 & i240) | (i240 ^ i227));
                        char c14 = (char) ((i238 - (~(-(-(((i239 & i241) | (i239 ^ i241)) * 765))))) - 1);
                        int i242 = -View.getDefaultSize(0, 0);
                        int i243 = (i242 ^ 242) + ((i242 & 242) << 1);
                        Object[] objArr32 = new Object[1];
                        w(i226, c14, i243, objArr32);
                        if (obj2.equals(cls10.getMethod((String) objArr32[0], (Class[]) null).invoke(invoke5, (Object[]) null))) {
                            Object[] objArr33 = new Object[4];
                            objArr33[0] = new int[1];
                            int[] iArr3 = new int[1];
                            objArr33[2] = iArr3;
                            int[] iArr4 = new int[1];
                            objArr33[3] = iArr4;
                            iArr4[0] = i10;
                            iArr3[0] = i47 | (i34 & 1);
                            objArr33[1] = null;
                            int k2 = h.k(~(-1233516795 | i10), 113, (((~(-119571932 | i10)) | 102761729 | (~(i34 | -1216706593))) * -113) + ((((~(-1233516795 | i34)) | 119571931) * 226) - 1222081840), 16);
                            int d9 = fn.d();
                            int i244 = (i11 * -712) + (k2 * 714);
                            int i245 = ~k2;
                            int i246 = ~d9;
                            int i247 = ~((i245 & i246) | (i245 ^ i246));
                            int i248 = ~k2;
                            int i249 = ~((i248 & i11) | (i248 ^ i11));
                            int i250 = (i247 & i249) | (i247 ^ i249);
                            int i251 = ~i11;
                            int i252 = (k2 & i251) | (i251 ^ k2);
                            int i253 = ~((i252 & d9) | (i252 ^ d9));
                            int i254 = (((i244 - (~((i250 | i253) * -713))) - 1) - (~(i253 * 1426))) - 1;
                            int i255 = ~i11;
                            int i256 = ~d9;
                            int i257 = (~((i255 & i256) | (i255 ^ i256))) * 713;
                            int i258 = (i254 & i257) + (i257 | i254);
                            int i259 = i258 << 13;
                            int i260 = (i259 & (~i258)) | ((~i259) & i258);
                            int i261 = i260 >>> 17;
                            int i262 = ((~i260) & i261) | ((~i261) & i260);
                            int i263 = i262 << 5;
                            ((int[]) objArr33[0])[0] = ((~i262) & i263) | ((~i263) & i262);
                            return objArr33;
                        }
                        i211 = ((i211 | 1) << 1) - (i211 ^ 1);
                        objArr3 = objArr31;
                        str = str2;
                        i212 = 2;
                        i210 = 0;
                    }
                    String str3 = str;
                    i135 = i176 + 1;
                    objArr19 = objArr20;
                    cls = cls7;
                    objArr3 = objArr3;
                    length = i162;
                }
            } catch (Throwable unused) {
            }
            Object[] objArr34 = new Object[4];
            objArr34[0] = new int[1];
            int[] iArr5 = new int[1];
            objArr34[2] = iArr5;
            int[] iArr6 = new int[1];
            objArr34[3] = iArr6;
            iArr6[0] = i10;
            iArr5[0] = i10;
            objArr34[1] = null;
            int freeMemory = (int) Runtime.getRuntime().freeMemory();
            int i264 = ((~(freeMemory | -575144227)) * 283) + ((((~(-777928996 | freeMemory)) | 202784769) * -283) - 1388363792);
            int b10 = fh.a.b();
            int i265 = i264 * 881;
            int i266 = ~i264;
            int i267 = (~((-1 ^ b10) | b10)) | (~((-1 ^ i266) | i266));
            int i268 = ~((i266 & b10) | (i266 ^ b10));
            int i269 = -(-(((i268 & i267) | (i267 ^ i268)) * -880));
            int i270 = (i265 & i269) + (i265 | i269);
            int i271 = ~b10;
            int i272 = ~(i271 | (-1 ^ i271));
            int i273 = (i264 & i272) | (i264 ^ i272);
            int i274 = ~b10;
            int i275 = -(-(((i273 & i274) | (i273 ^ i274)) * -880));
            int i276 = ((i270 | i275) << 1) - (i275 ^ i270);
            int i277 = (~b10) * 880;
            int i278 = ((i276 | i277) << 1) - (i277 ^ i276);
            int i279 = (i11 ^ i278) + ((i11 & i278) << 1);
            int i280 = i279 << 13;
            int i281 = (i279 | i280) & (~(i279 & i280));
            int i282 = i281 >>> 17;
            int i283 = ((~i281) & i282) | ((~i282) & i281);
            int i284 = i283 << 5;
            ((int[]) objArr34[0])[0] = ((~i283) & i284) | ((~i284) & i283);
            return objArr34;
        }
    }

    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;

        /* renamed from: i  reason: collision with root package name */
        private static int f12619i = -697709125;

        /* renamed from: a  reason: collision with root package name */
        private pt[] f12620a;

        /* renamed from: b  reason: collision with root package name */
        private final qy f12621b;

        /* renamed from: c  reason: collision with root package name */
        private final int f12622c;

        /* renamed from: d  reason: collision with root package name */
        private int f12623d;

        /* renamed from: e  reason: collision with root package name */
        private final List<pt> f12624e;

        /* renamed from: g  reason: collision with root package name */
        private int f12625g;

        /* renamed from: h  reason: collision with root package name */
        private int f12626h;
        private int j;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$c(int r5, byte r6, byte r7) {
            /*
                int r6 = r6 * 2
                int r6 = r6 + 69
                int r5 = r5 * 3
                int r0 = r5 + 1
                byte[] r1 = $$a
                int r7 = r7 * 2
                int r7 = 4 - r7
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L_0x0016
                r4 = 0
                r3 = r5
                goto L_0x0026
            L_0x0016:
                r3 = 0
            L_0x0017:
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
                int r6 = r6 + r3
                int r7 = r7 + 1
                r3 = r4
                goto L_0x0017
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pw.c.$$c(int, byte, byte):java.lang.String");
        }

        static {
            init$0();
        }

        public c(rq rqVar, byte b9) {
            this(rqVar);
        }

        private int c() {
            return this.f12621b.f() & 255;
        }

        private void d() {
            Arrays.fill(this.f12620a, (Object) null);
            this.j = this.f12620a.length - 1;
            this.f12626h = 0;
            this.f12625g = 0;
        }

        private qz e(int i6) {
            if (a(i6)) {
                return pw.f12597b[i6].f12582i;
            }
            int b9 = b(i6 - pw.f12597b.length);
            if (b9 >= 0) {
                pt[] ptVarArr = this.f12620a;
                if (b9 < ptVarArr.length) {
                    return ptVarArr[b9].f12582i;
                }
            }
            StringBuilder sb = new StringBuilder("Header index too large ");
            sb.append(i6 + 1);
            throw new IOException(sb.toString());
        }

        private static void f(int i6, boolean z9, int i9, int i10, String str, Object[] objArr) {
            Object obj;
            Class<Object> cls;
            int i11 = i6;
            int i12 = i9;
            if (str != null) {
                obj = str.toCharArray();
            } else {
                obj = str;
            }
            char[] cArr = (char[]) obj;
            ha haVar = new ha();
            char[] cArr2 = new char[i12];
            haVar.f11776d = 0;
            while (true) {
                int i13 = haVar.f11776d;
                cls = Object.class;
                if (i13 >= i12) {
                    break;
                }
                char c9 = cArr[i13];
                haVar.f11774a = c9;
                char c10 = (char) (i10 + c9);
                cArr2[i13] = c10;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(f12619i);
                    objArr2[0] = Integer.valueOf(c10);
                    Object c11 = jf.c(-46826885);
                    if (c11 == null) {
                        byte b9 = (byte) ($$b - 4);
                        byte b10 = (byte) (b9 + 1);
                        String $$c = $$c(b9, b10, (byte) (b10 - 1));
                        Class cls2 = Integer.TYPE;
                        c11 = jf.c(24 - TextUtils.getTrimmedLength(""), (char) ExpandableListView.getPackedPositionType(0), 593 - KeyEvent.getDeadChar(0, 0), 766393941, false, $$c, new Class[]{cls2, cls2});
                    }
                    cArr2[i13] = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = haVar;
                    objArr3[0] = haVar;
                    Object c12 = jf.c(857350968);
                    if (c12 == null) {
                        int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 24;
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 641;
                        byte b11 = (byte) ($$b - 4);
                        byte b12 = (byte) b11;
                        c12 = jf.c(threadPriority, deadChar, jumpTapTimeout, -478058730, false, $$c(b11, b12, (byte) b12), new Class[]{cls, cls});
                    }
                    ((Method) c12).invoke((Object) null, objArr3);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            if (i11 > 0) {
                haVar.f11775c = i11;
                char[] cArr3 = new char[i12];
                System.arraycopy(cArr2, 0, cArr3, 0, i12);
                int i14 = haVar.f11775c;
                System.arraycopy(cArr3, 0, cArr2, i12 - i14, i14);
                int i15 = haVar.f11775c;
                System.arraycopy(cArr3, i15, cArr2, 0, i12 - i15);
            }
            if (z9) {
                char[] cArr4 = new char[i12];
                haVar.f11776d = 0;
                while (true) {
                    int i16 = haVar.f11776d;
                    if (i16 >= i12) {
                        break;
                    }
                    cArr4[i16] = cArr2[(i12 - i16) - 1];
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = haVar;
                    objArr4[0] = haVar;
                    Object c13 = jf.c(857350968);
                    if (c13 == null) {
                        int mirror = 'H' - AndroidCharacter.getMirror('0');
                        char indexOf = (char) (-1 - TextUtils.indexOf("", '0', 0, 0));
                        int indexOf2 = 640 - TextUtils.indexOf("", '0');
                        byte b13 = (byte) ($$b - 4);
                        byte b14 = (byte) b13;
                        c13 = jf.c(mirror, indexOf, indexOf2, -478058730, false, $$c(b13, b14, (byte) b14), new Class[]{cls, cls});
                    }
                    ((Method) c13).invoke((Object) null, objArr4);
                }
                cArr2 = cArr4;
            }
            objArr[0] = new String(cArr2);
        }

        public static void init$0() {
            $$a = new byte[]{6, Framer.STDIN_FRAME_PREFIX, 105, -37};
            $$b = 4;
        }

        public final void a() {
            while (!this.f12621b.a()) {
                byte f9 = this.f12621b.f();
                byte b9 = f9 & 255;
                if (b9 == 128) {
                    throw new IOException("index == 0");
                } else if ((f9 & 128) == 128) {
                    int d9 = d(b9, 127);
                    int i6 = d9 - 1;
                    if (a(i6)) {
                        this.f12624e.add(pw.f12597b[i6]);
                    } else {
                        int b10 = b(i6 - pw.f12597b.length);
                        if (b10 >= 0) {
                            pt[] ptVarArr = this.f12620a;
                            if (b10 < ptVarArr.length) {
                                this.f12624e.add(ptVarArr[b10]);
                            }
                        }
                        StringBuilder sb = new StringBuilder("Header index too large ");
                        sb.append(d9);
                        throw new IOException(sb.toString());
                    }
                } else if (b9 == 64) {
                    a(new pt(pw.e(e()), e()));
                } else if ((f9 & 64) == 64) {
                    a(new pt(e(d(b9, 63) - 1), e()));
                } else if ((f9 & 32) == 32) {
                    int d10 = d(b9, 31);
                    this.f12623d = d10;
                    if (d10 < 0 || d10 > this.f12622c) {
                        StringBuilder sb2 = new StringBuilder("Invalid dynamic table size update ");
                        sb2.append(this.f12623d);
                        throw new IOException(sb2.toString());
                    }
                    int i9 = this.f12625g;
                    if (d10 < i9) {
                        if (d10 == 0) {
                            d();
                        } else {
                            d(i9 - d10);
                        }
                    }
                } else if (b9 == 16 || b9 == 0) {
                    this.f12624e.add(new pt(pw.e(e()), e()));
                } else {
                    this.f12624e.add(new pt(e(d(b9, 15) - 1), e()));
                }
            }
        }

        public final List<pt> b() {
            ArrayList arrayList = new ArrayList(this.f12624e);
            this.f12624e.clear();
            return arrayList;
        }

        private c(rq rqVar) {
            this.f12624e = new ArrayList();
            pt[] ptVarArr = new pt[8];
            this.f12620a = ptVarArr;
            this.j = ptVarArr.length - 1;
            this.f12626h = 0;
            this.f12625g = 0;
            this.f12622c = 4096;
            this.f12623d = 4096;
            this.f12621b = rl.c(rqVar);
        }

        private int b(int i6) {
            return this.j + 1 + i6;
        }

        private int d(int i6) {
            int i9;
            if (i6 <= 0) {
                return 0;
            }
            int length = this.f12620a.length - 1;
            int i10 = 0;
            int i11 = i6;
            while (true) {
                i9 = this.j;
                if (length < i9 || i11 <= 0) {
                    Object obj = this.f12620a;
                    int i12 = i9 + 1;
                    int i13 = i9 + 1 + i10;
                } else {
                    int i14 = this.f12620a[length].f12580g;
                    i11 -= i14;
                    this.f12625g -= i14;
                    this.f12626h--;
                    i10++;
                    length--;
                }
            }
            Object obj2 = this.f12620a;
            int i122 = i9 + 1;
            int i132 = i9 + 1 + i10;
            try {
                Object[] objArr = new Object[5];
                objArr[4] = Integer.valueOf(this.f12626h);
                objArr[3] = Integer.valueOf(i132);
                objArr[2] = obj2;
                objArr[1] = Integer.valueOf(i122);
                objArr[0] = obj2;
                Object[] objArr2 = new Object[1];
                f(Drawable.resolveOpacity(0, 0) + 3, false, Color.argb(0, 0, 0, 0) + 16, 177 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\u0012\u0003\u000b\b￿\u0014￿ￌ\n￿\f\u0005ￌ￱\u0017\u0011", objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                f(2 - ((byte) KeyEvent.getModifierMetaStateMask()), false, 9 - TextUtils.getCapsMode("", 0, 0), ExpandableListView.getPackedPositionChild(0) + 189, "\u0002\u0003\f￴\u0005\u0005￴\f￶", objArr3);
                Class<Object> cls2 = Object.class;
                Class cls3 = Integer.TYPE;
                cls.getMethod((String) objArr3[0], new Class[]{cls2, cls3, cls2, cls3, cls3}).invoke((Object) null, objArr);
                this.j += i10;
                return i10;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }

        private qz e() {
            int c9 = c();
            boolean z9 = (c9 & 128) == 128;
            int d9 = d(c9, 127);
            if (z9) {
                return qz.a(qh.a().c(this.f12621b.i((long) d9)));
            }
            return this.f12621b.c((long) d9);
        }

        private int d(int i6, int i9) {
            int i10 = i6 & i9;
            if (i10 < i9) {
                return i10;
            }
            int i11 = 0;
            while (true) {
                int c9 = c();
                if ((c9 & 128) == 0) {
                    return i9 + (c9 << i11);
                }
                i9 += (c9 & 127) << i11;
                i11 += 7;
            }
        }

        private static boolean a(int i6) {
            return i6 >= 0 && i6 <= pw.f12597b.length - 1;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v0, resolved type: java.lang.Object[]} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void a(com.facetec.sdk.pt r23) {
            /*
                r22 = this;
                r1 = r22
                r0 = r23
                r2 = 0
                r3 = 2
                r4 = 3
                r5 = 4
                r6 = 5
                r7 = 1
                java.util.List<com.facetec.sdk.pt> r8 = r1.f12624e
                r8.add(r0)
                int r8 = r0.f12580g
                int r9 = r1.f12623d
                if (r8 <= r9) goto L_0x0019
                r22.d()
                return
            L_0x0019:
                int r10 = r1.f12625g
                int r10 = r10 + r8
                int r10 = r10 - r9
                r1.d(r10)
                int r9 = r1.f12626h
                int r9 = r9 + r7
                com.facetec.sdk.pt[] r10 = r1.f12620a
                int r11 = r10.length
                if (r9 <= r11) goto L_0x00c7
                int r9 = r10.length
                int r9 = r9 << r7
                com.facetec.sdk.pt[] r9 = new com.facetec.sdk.pt[r9]
                int r11 = r10.length
                int r12 = r10.length
                java.lang.Object[] r13 = new java.lang.Object[r6]     // Catch:{ all -> 0x00be }
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x00be }
                r13[r5] = r12     // Catch:{ all -> 0x00be }
                java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x00be }
                r13[r4] = r11     // Catch:{ all -> 0x00be }
                r13[r3] = r9     // Catch:{ all -> 0x00be }
                java.lang.Integer r11 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x00be }
                r13[r7] = r11     // Catch:{ all -> 0x00be }
                r13[r2] = r10     // Catch:{ all -> 0x00be }
                int r10 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x00be }
                int r10 = r10 >> 16
                int r14 = 3 - r10
                int r10 = android.graphics.Color.alpha(r2)     // Catch:{ all -> 0x00be }
                int r16 = r10 + 16
                long r10 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x00be }
                r20 = 0
                int r12 = (r10 > r20 ? 1 : (r10 == r20 ? 0 : -1))
                int r10 = 178 - r12
                java.lang.String r18 = "\u0012\u0003\u000b\b￿\u0014￿ￌ\n￿\f\u0005ￌ￱\u0017\u0011"
                java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x00be }
                r15 = 0
                r17 = r10
                r19 = r11
                f(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x00be }
                r10 = r11[r2]     // Catch:{ all -> 0x00be }
                java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x00be }
                java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x00be }
                java.lang.String r11 = ""
                r12 = 48
                int r11 = android.text.TextUtils.indexOf(r11, r12, r2)     // Catch:{ all -> 0x00be }
                int r14 = r11 + 4
                long r11 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x00be }
                int r15 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
                int r16 = r15 + 8
                float r11 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x00be }
                r12 = 0
                int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
                int r11 = r11 + 187
                java.lang.String r18 = "\u0002\u0003\f￴\u0005\u0005￴\f￶"
                java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x00be }
                r15 = 0
                r17 = r11
                r19 = r12
                f(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x00be }
                r11 = r12[r2]     // Catch:{ all -> 0x00be }
                java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x00be }
                java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch:{ all -> 0x00be }
                java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
                r6[r2] = r12     // Catch:{ all -> 0x00be }
                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00be }
                r6[r7] = r2     // Catch:{ all -> 0x00be }
                r6[r3] = r12     // Catch:{ all -> 0x00be }
                r6[r4] = r2     // Catch:{ all -> 0x00be }
                r6[r5] = r2     // Catch:{ all -> 0x00be }
                java.lang.reflect.Method r2 = r10.getMethod(r11, r6)     // Catch:{ all -> 0x00be }
                r3 = 0
                r2.invoke(r3, r13)     // Catch:{ all -> 0x00be }
                com.facetec.sdk.pt[] r2 = r1.f12620a
                int r2 = r2.length
                int r2 = r2 - r7
                r1.j = r2
                r1.f12620a = r9
                goto L_0x00c7
            L_0x00be:
                r0 = move-exception
                java.lang.Throwable r2 = r0.getCause()
                if (r2 == 0) goto L_0x00c6
                throw r2
            L_0x00c6:
                throw r0
            L_0x00c7:
                int r2 = r1.j
                int r3 = r2 + -1
                r1.j = r3
                com.facetec.sdk.pt[] r3 = r1.f12620a
                r3[r2] = r0
                int r0 = r1.f12626h
                int r0 = r0 + r7
                r1.f12626h = r0
                int r0 = r1.f12625g
                int r0 = r0 + r8
                r1.f12625g = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pw.c.a(com.facetec.sdk.pt):void");
        }
    }

    static {
        pt ptVar = new pt(pt.j, "");
        qz qzVar = pt.f12576b;
        pt ptVar2 = new pt(qzVar, "GET");
        pt ptVar3 = new pt(qzVar, "POST");
        qz qzVar2 = pt.f12577c;
        pt ptVar4 = new pt(qzVar2, "/");
        pt ptVar5 = new pt(qzVar2, "/index.html");
        qz qzVar3 = pt.f12578d;
        pt ptVar6 = new pt(qzVar3, "http");
        pt ptVar7 = new pt(qzVar3, "https");
        qz qzVar4 = pt.f12575a;
        pt ptVar8 = new pt(qzVar4, "200");
        pt ptVar9 = new pt(qzVar4, "204");
        pt ptVar10 = new pt(qzVar4, "206");
        pt ptVar11 = new pt(qzVar4, "304");
        pt ptVar12 = new pt(qzVar4, "400");
        pt ptVar13 = new pt(qzVar4, "404");
        pt ptVar14 = new pt(qzVar4, "500");
        pt ptVar15 = ptVar14;
        int i6 = 0;
        pt[] ptVarArr = {ptVar, ptVar2, ptVar3, ptVar4, ptVar5, ptVar6, ptVar7, ptVar8, ptVar9, ptVar10, ptVar11, ptVar12, ptVar13, ptVar15, new pt("accept-charset", ""), new pt("accept-encoding", "gzip, deflate"), new pt("accept-language", ""), new pt("accept-ranges", ""), new pt("accept", ""), new pt("access-control-allow-origin", ""), new pt("age", ""), new pt("allow", ""), new pt("authorization", ""), new pt("cache-control", ""), new pt("content-disposition", ""), new pt("content-encoding", ""), new pt("content-language", ""), new pt("content-length", ""), new pt("content-location", ""), new pt("content-range", ""), new pt("content-type", ""), new pt("cookie", ""), new pt("date", ""), new pt("etag", ""), new pt("expect", ""), new pt("expires", ""), new pt("from", ""), new pt("host", ""), new pt("if-match", ""), new pt("if-modified-since", ""), new pt("if-none-match", ""), new pt("if-range", ""), new pt("if-unmodified-since", ""), new pt("last-modified", ""), new pt("link", ""), new pt("location", ""), new pt("max-forwards", ""), new pt("proxy-authenticate", ""), new pt("proxy-authorization", ""), new pt("range", ""), new pt("referer", ""), new pt("refresh", ""), new pt("retry-after", ""), new pt("server", ""), new pt("set-cookie", ""), new pt("strict-transport-security", ""), new pt("transfer-encoding", ""), new pt("user-agent", ""), new pt("vary", ""), new pt("via", ""), new pt("www-authenticate", "")};
        f12597b = ptVarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ptVarArr.length);
        while (true) {
            pt[] ptVarArr2 = f12597b;
            if (i6 < ptVarArr2.length) {
                if (!linkedHashMap.containsKey(ptVarArr2[i6].f12582i)) {
                    linkedHashMap.put(ptVarArr2[i6].f12582i, Integer.valueOf(i6));
                }
                i6++;
            } else {
                f12598e = Collections.unmodifiableMap(linkedHashMap);
                return;
            }
        }
    }

    public static qz e(qz qzVar) {
        int i6 = qzVar.i();
        int i9 = 0;
        while (i9 < i6) {
            byte a3 = qzVar.a(i9);
            if (a3 < 65 || a3 > 90) {
                i9++;
            } else {
                StringBuilder sb = new StringBuilder("PROTOCOL_ERROR response malformed: mixed case name: ");
                sb.append(qzVar.b());
                throw new IOException(sb.toString());
            }
        }
        return qzVar;
    }
}
