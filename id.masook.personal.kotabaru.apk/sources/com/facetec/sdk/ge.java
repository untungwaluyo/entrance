package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.C0497q;
import com.facetec.sdk.ao;
import com.facetec.sdk.fm;
import com.facetec.sdk.of;
import com.facetec.sdk.oo;
import com.facetec.sdk.qm;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

public final class ge {

    /* renamed from: c  reason: collision with root package name */
    private static final e f11660c;

    public static class a extends e {
        private static final byte[] $$f = null;
        private static final int $$g = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: e  reason: collision with root package name */
        private static char[] f11661e = {3040, 3065, 3052, 3026, 2596, 3055, 3069, 3071, 3053, 3048, 3041, 3054, 3025, 3042, 2605, 2602, 3058, 2570, 3044, 3050, 3046, 3070, 3051, 2591, 3043, 3047, 2565, 2561, 3068, 3045, 2577, 2588, 2575, 2584, 2585};

        /* renamed from: f  reason: collision with root package name */
        private static int f11662f = 1411967287;

        /* renamed from: g  reason: collision with root package name */
        private static boolean f11663g = true;

        /* renamed from: h  reason: collision with root package name */
        private static int f11664h = 11143770;

        /* renamed from: i  reason: collision with root package name */
        private static long f11665i = 7376837142534583926L;
        private static boolean j = true;

        /* renamed from: k  reason: collision with root package name */
        private static int f11666k = 0;

        /* renamed from: l  reason: collision with root package name */
        private static char f11667l = 59703;

        /* renamed from: o  reason: collision with root package name */
        private static int f11668o = 1;

        /* renamed from: a  reason: collision with root package name */
        private final Method f11669a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f11670b;

        /* renamed from: c  reason: collision with root package name */
        private final Method f11671c;

        /* renamed from: d  reason: collision with root package name */
        private final Method f11672d;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$h(short r5, short r6, int r7) {
            /*
                int r5 = r5 + 66
                byte[] r0 = $$f
                int r7 = r7 * 4
                int r7 = 4 - r7
                int r6 = r6 * 3
                int r6 = r6 + 1
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L_0x0014
                r4 = r6
                r3 = 0
                goto L_0x0024
            L_0x0014:
                r3 = 0
            L_0x0015:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L_0x0022
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L_0x0022:
                byte r4 = r0[r7]
            L_0x0024:
                int r5 = r5 + r4
                int r7 = r7 + 1
                goto L_0x0015
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ge.a.$$h(short, short, int):java.lang.String");
        }

        static {
            init$0();
        }

        public /* synthetic */ a(byte b9) {
            this();
        }

        public static void init$0() {
            $$f = new byte[]{108, Framer.STDOUT_FRAME_PREFIX, -9, -25};
            $$g = 236;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: java.lang.String} */
        /* JADX WARNING: Code restructure failed: missing block: B:10:0x002a, code lost:
            r5 = (char[]) r5;
            r6 = new com.facetec.sdk.hj();
            r7 = f11661e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
            if (r7 == null) goto L_0x009a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0035, code lost:
            r9 = r7.length;
            r10 = new char[r9];
            r11 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0039, code lost:
            if (r11 >= r9) goto L_0x0099;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
            r13 = new java.lang.Object[1];
            r13[r3] = java.lang.Integer.valueOf(r7[r11]);
            r12 = com.facetec.sdk.jf.c(-1021532692);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x004c, code lost:
            if (r12 != null) goto L_0x0086;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x004e, code lost:
            r2 = (byte) r3;
            r8 = (byte) r2;
            r12 = com.facetec.sdk.jf.c(24 - (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (char) ((android.os.Process.myPid() >> 22) + 7054), 1710 - android.graphics.Color.red(r3), 327672258, false, $$h(r2, r8, (byte) r8), new java.lang.Class[]{java.lang.Integer.TYPE});
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0083, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0093, code lost:
            r10[r11] = ((java.lang.Character) ((java.lang.reflect.Method) r12).invoke((java.lang.Object) null, r13)).charValue();
            r11 = r11 + 1;
            r3 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0099, code lost:
            r7 = r10;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
            r3 = new java.lang.Object[]{java.lang.Integer.valueOf(f11664h)};
            r2 = com.facetec.sdk.jf.c(1780075504);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x00ad, code lost:
            if (r2 != null) goto L_0x00d7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x00af, code lost:
            r2 = com.facetec.sdk.jf.c(((byte) android.view.KeyEvent.getModifierMetaStateMask()) + 25, (char) (((byte) android.view.KeyEvent.getModifierMetaStateMask()) + 10666), (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 237, -1165848610, false, "D", new java.lang.Class[]{java.lang.Integer.TYPE});
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x00d7, code lost:
            r2 = ((java.lang.Integer) ((java.lang.reflect.Method) r2).invoke((java.lang.Object) null, r3)).intValue();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x00e4, code lost:
            r9 = 7;
            r11 = java.lang.Object.class;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ec, code lost:
            if (f11663g == true) goto L_0x019e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x00f0, code lost:
            if (j == true) goto L_0x0131;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00f2, code lost:
            r1 = r0.length;
            r6.f11812c = r1;
            r1 = new char[r1];
            r3 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x00f8, code lost:
            r6.f11811a = r3;
            r3 = r6.f11811a;
            r5 = r6.f11812c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x00fe, code lost:
            if (r3 >= r5) goto L_0x0128;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x0100, code lost:
            r8 = $10 + 71;
            $11 = r8 % 128;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x010a, code lost:
            if ((r8 % 2) != 0) goto L_0x011a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:0x010c, code lost:
            r1[r3] = (char) (r7[r0[(r5 + 1) - r3] >> r23] >> r2);
            r3 = r3 << 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
            if (r1 != null) goto L_0x0019;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x011a, code lost:
            r1[r3] = (char) (r7[r0[(r5 - 1) - r3] - r23] - r2);
            r3 = r3 + 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x0128, code lost:
            r25[0] = new java.lang.String(r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x0130, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x0131, code lost:
            $10 = ($11 + 119) % 128;
            r0 = r5.length;
            r6.f11812c = r0;
            r0 = new char[r0];
            r6.f11811a = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x0141, code lost:
            r1 = r6.f11811a;
            r3 = r6.f11812c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:45:0x0145, code lost:
            if (r1 >= r3) goto L_0x0195;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x0147, code lost:
            r0[r1] = (char) (r7[r5[(r3 - 1) - r1] - r23] - r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
            r3 = new java.lang.Object[2];
            r3[1] = r6;
            r3[0] = r6;
            r8 = com.facetec.sdk.jf.c(2077780618);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:49:0x015f, code lost:
            if (r8 != null) goto L_0x018d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:4:0x0017, code lost:
            if (r1 == null) goto L_0x001f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0161, code lost:
            r15 = (byte) 0;
            r8 = com.facetec.sdk.jf.c(24 - android.view.View.resolveSizeAndState(0, 0, 0), (char) (android.view.ViewConfiguration.getTapTimeout() >> 16), android.graphics.Color.red(0) + 1489, -1421660508, false, $$h((byte) r9, r15, (byte) r15), new java.lang.Class[]{r11, r11});
         */
        /* JADX WARNING: Code restructure failed: missing block: B:51:0x018d, code lost:
            ((java.lang.reflect.Method) r8).invoke((java.lang.Object) null, r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0193, code lost:
            r9 = 7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x0195, code lost:
            r25[0] = new java.lang.String(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:0x019d, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x019e, code lost:
            r3 = r1.length;
            r6.f11812c = r3;
            r3 = new char[r3];
            r6.f11811a = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x01a6, code lost:
            r0 = r6.f11811a;
            r5 = r6.f11812c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:57:0x01aa, code lost:
            if (r0 >= r5) goto L_0x025e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x01ac, code lost:
            r9 = $10 + 89;
            $11 = r9 % 128;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:59:0x01b6, code lost:
            if ((r9 % 2) != 0) goto L_0x0208;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
            r1 = r1.getBytes("ISO-8859-1");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:0x01b8, code lost:
            r3[r0] = (char) (r7[r1[r5 * r0] - r23] % r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
            r0 = new java.lang.Object[2];
            r0[1] = r6;
            r0[0] = r6;
            r9 = com.facetec.sdk.jf.c(2077780618);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:63:0x01cf, code lost:
            if (r9 != null) goto L_0x0200;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:64:0x01d1, code lost:
            r9 = (byte) 0;
            r9 = com.facetec.sdk.jf.c(24 - android.graphics.Color.argb(0, 0, 0, 0), (char) android.graphics.drawable.Drawable.resolveOpacity(0, 0), ((android.os.Process.getThreadPriority(0) + 20) >> 6) + 1489, -1421660508, false, $$h((byte) 7, r9, (byte) r9), new java.lang.Class[]{r11, r11});
         */
        /* JADX WARNING: Code restructure failed: missing block: B:65:0x0200, code lost:
            ((java.lang.reflect.Method) r9).invoke((java.lang.Object) null, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:67:0x0208, code lost:
            r3[r0] = (char) (r7[r1[(r5 - 1) - r0] + r23] - r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
            r5 = new java.lang.Object[2];
            r5[1] = r6;
            r5[0] = r6;
            r0 = com.facetec.sdk.jf.c(2077780618);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x001f, code lost:
            r1 = (byte[]) r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:70:0x0220, code lost:
            if (r0 != null) goto L_0x0256;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:0x0222, code lost:
            r8 = (byte) 0;
            r0 = com.facetec.sdk.jf.c((android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 24, (char) (-1 - android.view.MotionEvent.axisFromString("")), android.view.View.MeasureSpec.makeMeasureSpec(0, 0) + 1489, -1421660508, false, $$h((byte) 7, r8, (byte) r8), new java.lang.Class[]{r11, r11});
         */
        /* JADX WARNING: Code restructure failed: missing block: B:73:0x0257, code lost:
            ((java.lang.reflect.Method) r0).invoke((java.lang.Object) null, r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x025e, code lost:
            r25[0] = new java.lang.String(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:75:0x0266, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x0267, code lost:
            r1 = r0.getCause();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x026b, code lost:
            if (r1 != null) goto L_0x026d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:78:0x026d, code lost:
            throw r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x026e, code lost:
            throw r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0021, code lost:
            if (r21 == null) goto L_0x0028;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
            r5 = r21.toCharArray();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0028, code lost:
            r5 = r21;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void p(java.lang.String r21, int[] r22, int r23, java.lang.String r24, java.lang.Object[] r25) {
            /*
                r0 = r22
                r1 = r24
                r2 = 2
                r3 = 0
                r4 = 1
                int r5 = $10
                int r5 = r5 + 73
                int r6 = r5 % 128
                $11 = r6
                int r5 = r5 % r2
                if (r5 != 0) goto L_0x0017
                r5 = 3
                int r5 = r5 / r3
                if (r1 == 0) goto L_0x001f
                goto L_0x0019
            L_0x0017:
                if (r1 == 0) goto L_0x001f
            L_0x0019:
                java.lang.String r5 = "ISO-8859-1"
                byte[] r1 = r1.getBytes(r5)
            L_0x001f:
                byte[] r1 = (byte[]) r1
                if (r21 == 0) goto L_0x0028
                char[] r5 = r21.toCharArray()
                goto L_0x002a
            L_0x0028:
                r5 = r21
            L_0x002a:
                char[] r5 = (char[]) r5
                com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
                r6.<init>()
                char[] r7 = f11661e
                if (r7 == 0) goto L_0x009a
                int r9 = r7.length
                char[] r10 = new char[r9]
                r11 = 0
            L_0x0039:
                if (r11 >= r9) goto L_0x0099
                char r12 = r7[r11]
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x0083 }
                java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x0083 }
                r13[r3] = r12     // Catch:{ all -> 0x0083 }
                r12 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
                java.lang.Object r12 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x0083 }
                if (r12 != 0) goto L_0x0086
                long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0083 }
                r16 = 0
                int r12 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                int r14 = 24 - r12
                int r12 = android.os.Process.myPid()     // Catch:{ all -> 0x0083 }
                int r12 = r12 >> 22
                int r12 = r12 + 7054
                char r15 = (char) r12     // Catch:{ all -> 0x0083 }
                int r12 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x0083 }
                int r12 = 1710 - r12
                byte r2 = (byte) r3     // Catch:{ all -> 0x0083 }
                byte r8 = (byte) r2     // Catch:{ all -> 0x0083 }
                byte r3 = (byte) r8     // Catch:{ all -> 0x0083 }
                java.lang.String r19 = $$h(r2, r8, r3)     // Catch:{ all -> 0x0083 }
                java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x0083 }
                java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0083 }
                r8 = 0
                r2[r8] = r3     // Catch:{ all -> 0x0083 }
                r17 = 327672258(0x1387e1c2, float:3.4301405E-27)
                r18 = 0
                r16 = r12
                r20 = r2
                java.lang.Object r12 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x0083 }
                goto L_0x0086
            L_0x0083:
                r0 = move-exception
                goto L_0x0267
            L_0x0086:
                java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x0083 }
                r2 = 0
                java.lang.Object r3 = r12.invoke(r2, r13)     // Catch:{ all -> 0x0083 }
                java.lang.Character r3 = (java.lang.Character) r3     // Catch:{ all -> 0x0083 }
                char r2 = r3.charValue()     // Catch:{ all -> 0x0083 }
                r10[r11] = r2
                int r11 = r11 + r4
                r2 = 2
                r3 = 0
                goto L_0x0039
            L_0x0099:
                r7 = r10
            L_0x009a:
                int r2 = f11664h
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0083 }
                java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x0083 }
                r8 = 0
                r3[r8] = r2     // Catch:{ all -> 0x0083 }
                r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0083 }
                r8 = 0
                if (r2 != 0) goto L_0x00d7
                int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0083 }
                byte r2 = (byte) r2     // Catch:{ all -> 0x0083 }
                int r9 = r2 + 25
                int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0083 }
                byte r2 = (byte) r2     // Catch:{ all -> 0x0083 }
                int r2 = r2 + 10666
                char r10 = (char) r2     // Catch:{ all -> 0x0083 }
                r2 = 0
                float r11 = android.util.TypedValue.complexToFloat(r2)     // Catch:{ all -> 0x0083 }
                int r11 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                int r11 = r11 + 237
                java.lang.String r14 = "D"
                java.lang.Class[] r15 = new java.lang.Class[r4]     // Catch:{ all -> 0x0083 }
                java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0083 }
                r15[r2] = r12     // Catch:{ all -> 0x0083 }
                r12 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
                r13 = 0
                java.lang.Object r2 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0083 }
            L_0x00d7:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0083 }
                r9 = 0
                java.lang.Object r2 = r2.invoke(r9, r3)     // Catch:{ all -> 0x0083 }
                java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0083 }
                int r2 = r2.intValue()     // Catch:{ all -> 0x0083 }
                boolean r3 = f11663g
                r9 = 7
                r10 = 2077780618(0x7bd86a8a, float:2.247394E36)
                java.lang.Class<java.lang.Object> r11 = java.lang.Object.class
                if (r3 == r4) goto L_0x019e
                boolean r1 = j
                if (r1 == r4) goto L_0x0131
                int r1 = r0.length
                r6.f11812c = r1
                char[] r1 = new char[r1]
                r3 = 0
            L_0x00f8:
                r6.f11811a = r3
                int r3 = r6.f11811a
                int r5 = r6.f11812c
                if (r3 >= r5) goto L_0x0128
                int r8 = $10
                int r8 = r8 + 71
                int r9 = r8 % 128
                $11 = r9
                r9 = 2
                int r8 = r8 % r9
                if (r8 != 0) goto L_0x011a
                int r5 = r5 + r4
                int r5 = r5 - r3
                r5 = r0[r5]
                int r5 = r5 >> r23
                char r5 = r7[r5]
                int r5 = r5 >> r2
                char r5 = (char) r5
                r1[r3] = r5
                int r3 = r3 << r4
                goto L_0x00f8
            L_0x011a:
                int r5 = r5 - r4
                int r5 = r5 - r3
                r5 = r0[r5]
                int r5 = r5 - r23
                char r5 = r7[r5]
                int r5 = r5 - r2
                char r5 = (char) r5
                r1[r3] = r5
                int r3 = r3 + r4
                goto L_0x00f8
            L_0x0128:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                r1 = 0
                r25[r1] = r0
                return
            L_0x0131:
                r1 = 0
                int r0 = $11
                int r0 = r0 + 119
                int r0 = r0 % 128
                $10 = r0
                int r0 = r5.length
                r6.f11812c = r0
                char[] r0 = new char[r0]
                r6.f11811a = r1
            L_0x0141:
                int r1 = r6.f11811a
                int r3 = r6.f11812c
                if (r1 >= r3) goto L_0x0195
                int r3 = r3 - r4
                int r3 = r3 - r1
                char r3 = r5[r3]
                int r3 = r3 - r23
                char r3 = r7[r3]
                int r3 = r3 - r2
                char r3 = (char) r3
                r0[r1] = r3
                r1 = 2
                java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0083 }
                r3[r4] = r6     // Catch:{ all -> 0x0083 }
                r1 = 0
                r3[r1] = r6     // Catch:{ all -> 0x0083 }
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0083 }
                if (r8 != 0) goto L_0x018d
                int r8 = android.view.View.resolveSizeAndState(r1, r1, r1)     // Catch:{ all -> 0x0083 }
                int r12 = 24 - r8
                int r8 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0083 }
                int r8 = r8 >> 16
                char r13 = (char) r8     // Catch:{ all -> 0x0083 }
                int r8 = android.graphics.Color.red(r1)     // Catch:{ all -> 0x0083 }
                int r14 = r8 + 1489
                byte r8 = (byte) r9     // Catch:{ all -> 0x0083 }
                byte r15 = (byte) r1     // Catch:{ all -> 0x0083 }
                byte r9 = (byte) r15     // Catch:{ all -> 0x0083 }
                java.lang.String r17 = $$h(r8, r15, r9)     // Catch:{ all -> 0x0083 }
                r8 = 2
                java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x0083 }
                r9[r1] = r11     // Catch:{ all -> 0x0083 }
                r9[r4] = r11     // Catch:{ all -> 0x0083 }
                r15 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r16 = 0
                r18 = r9
                java.lang.Object r8 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0083 }
            L_0x018d:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0083 }
                r1 = 0
                r8.invoke(r1, r3)     // Catch:{ all -> 0x0083 }
                r9 = 7
                goto L_0x0141
            L_0x0195:
                java.lang.String r1 = new java.lang.String
                r1.<init>(r0)
                r0 = 0
                r25[r0] = r1
                return
            L_0x019e:
                r0 = 0
                int r3 = r1.length
                r6.f11812c = r3
                char[] r3 = new char[r3]
                r6.f11811a = r0
            L_0x01a6:
                int r0 = r6.f11811a
                int r5 = r6.f11812c
                if (r0 >= r5) goto L_0x025e
                int r9 = $10
                int r9 = r9 + 89
                int r12 = r9 % 128
                $11 = r12
                r12 = 2
                int r9 = r9 % r12
                if (r9 != 0) goto L_0x0208
                int r5 = r5 * r0
                byte r5 = r1[r5]
                int r5 = r5 - r23
                char r5 = r7[r5]
                int r5 = r5 % r2
                char r5 = (char) r5
                r3[r0] = r5
                java.lang.Object[] r0 = new java.lang.Object[r12]     // Catch:{ all -> 0x0083 }
                r0[r4] = r6     // Catch:{ all -> 0x0083 }
                r5 = 0
                r0[r5] = r6     // Catch:{ all -> 0x0083 }
                java.lang.Object r9 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0083 }
                if (r9 != 0) goto L_0x0200
                int r9 = android.graphics.Color.argb(r5, r5, r5, r5)     // Catch:{ all -> 0x0083 }
                int r12 = 24 - r9
                int r9 = android.graphics.drawable.Drawable.resolveOpacity(r5, r5)     // Catch:{ all -> 0x0083 }
                char r13 = (char) r9     // Catch:{ all -> 0x0083 }
                int r9 = android.os.Process.getThreadPriority(r5)     // Catch:{ all -> 0x0083 }
                int r9 = r9 + 20
                int r9 = r9 >> 6
                int r14 = r9 + 1489
                r9 = 7
                byte r15 = (byte) r9     // Catch:{ all -> 0x0083 }
                byte r9 = (byte) r5     // Catch:{ all -> 0x0083 }
                byte r8 = (byte) r9     // Catch:{ all -> 0x0083 }
                java.lang.String r17 = $$h(r15, r9, r8)     // Catch:{ all -> 0x0083 }
                r8 = 2
                java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x0083 }
                r9[r5] = r11     // Catch:{ all -> 0x0083 }
                r9[r4] = r11     // Catch:{ all -> 0x0083 }
                r15 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r16 = 0
                r18 = r9
                java.lang.Object r9 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0083 }
            L_0x0200:
                java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0083 }
                r5 = 0
                r9.invoke(r5, r0)     // Catch:{ all -> 0x0083 }
            L_0x0206:
                r8 = 0
                goto L_0x01a6
            L_0x0208:
                int r5 = r5 - r4
                int r5 = r5 - r0
                byte r5 = r1[r5]
                int r5 = r5 + r23
                char r5 = r7[r5]
                int r5 = r5 - r2
                char r5 = (char) r5
                r3[r0] = r5
                r0 = 2
                java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch:{ all -> 0x0083 }
                r5[r4] = r6     // Catch:{ all -> 0x0083 }
                r0 = 0
                r5[r0] = r6     // Catch:{ all -> 0x0083 }
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0083 }
                if (r0 != 0) goto L_0x0256
                float r0 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0083 }
                r8 = 0
                int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                int r12 = r0 + 24
                java.lang.String r0 = ""
                int r0 = android.view.MotionEvent.axisFromString(r0)     // Catch:{ all -> 0x0083 }
                int r0 = -1 - r0
                char r13 = (char) r0     // Catch:{ all -> 0x0083 }
                r0 = 0
                int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r0)     // Catch:{ all -> 0x0083 }
                int r14 = r9 + 1489
                r9 = 7
                byte r15 = (byte) r9     // Catch:{ all -> 0x0083 }
                byte r8 = (byte) r0     // Catch:{ all -> 0x0083 }
                byte r9 = (byte) r8     // Catch:{ all -> 0x0083 }
                java.lang.String r17 = $$h(r15, r8, r9)     // Catch:{ all -> 0x0083 }
                r8 = 2
                java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x0083 }
                r9[r0] = r11     // Catch:{ all -> 0x0083 }
                r9[r4] = r11     // Catch:{ all -> 0x0083 }
                r15 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                r16 = 0
                r18 = r9
                java.lang.Object r0 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0083 }
                goto L_0x0257
            L_0x0256:
                r8 = 2
            L_0x0257:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0083 }
                r9 = 0
                r0.invoke(r9, r5)     // Catch:{ all -> 0x0083 }
                goto L_0x0206
            L_0x025e:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r3)
                r1 = 0
                r25[r1] = r0
                return
            L_0x0267:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x026e
                throw r1
            L_0x026e:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ge.a.p(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
        }

        /* JADX WARNING: type inference failed for: r36v0, types: [java.lang.String] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void q(int r32, java.lang.String r33, char r34, java.lang.String r35, java.lang.String r36, java.lang.Object[] r37) {
            /*
                r1 = 2
                r2 = 1
                r3 = 0
                r4 = 0
                if (r36 == 0) goto L_0x001a
                int r5 = $10
                int r5 = r5 + 45
                int r6 = r5 % 128
                $11 = r6
                int r5 = r5 % r1
                if (r5 == 0) goto L_0x0016
                char[] r5 = r36.toCharArray()
                goto L_0x001c
            L_0x0016:
                r36.toCharArray()
                throw r4
            L_0x001a:
                r5 = r36
            L_0x001c:
                char[] r5 = (char[]) r5
                if (r35 == 0) goto L_0x002d
                int r6 = $11
                int r6 = r6 + 25
                int r6 = r6 % 128
                $10 = r6
                char[] r6 = r35.toCharArray()
                goto L_0x002f
            L_0x002d:
                r6 = r35
            L_0x002f:
                char[] r6 = (char[]) r6
                if (r33 == 0) goto L_0x0040
                int r7 = $10
                int r7 = r7 + 61
                int r7 = r7 % 128
                $11 = r7
                char[] r7 = r33.toCharArray()
                goto L_0x0042
            L_0x0040:
                r7 = r33
            L_0x0042:
                char[] r7 = (char[]) r7
                com.facetec.sdk.he r8 = new com.facetec.sdk.he
                r8.<init>()
                int r9 = r6.length
                char[] r10 = new char[r9]
                int r11 = r7.length
                char[] r12 = new char[r11]
                java.lang.System.arraycopy(r6, r3, r10, r3, r9)
                java.lang.System.arraycopy(r7, r3, r12, r3, r11)
                char r6 = r10[r3]
                r6 = r6 ^ r34
                char r6 = (char) r6
                r10[r3] = r6
                char r6 = r12[r1]
                r7 = r32
                char r7 = (char) r7
                int r6 = r6 + r7
                char r6 = (char) r6
                r12[r1] = r6
                int r6 = r5.length
                char[] r7 = new char[r6]
                r8.f11801c = r3
            L_0x006a:
                int r9 = r8.f11801c
                if (r9 >= r6) goto L_0x0222
                java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x00b1 }
                r9[r3] = r8     // Catch:{ all -> 0x00b1 }
                r11 = 1595978595(0x5f20b363, float:1.1579708E19)
                java.lang.Object r11 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x00b1 }
                java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
                r14 = 0
                if (r11 != 0) goto L_0x00b4
                long r16 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00b1 }
                int r11 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1))
                int r16 = 25 - r11
                long r17 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x00b1 }
                r11 = 36131(0x8d23, float:5.063E-41)
                int r19 = (r17 > r14 ? 1 : (r17 == r14 ? 0 : -1))
                int r11 = r11 - r19
                char r11 = (char) r11     // Catch:{ all -> 0x00b1 }
                long r17 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x00b1 }
                r19 = -1
                int r21 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
                int r18 = r21 + 119
                java.lang.String r21 = "N"
                java.lang.Class[] r1 = new java.lang.Class[r2]     // Catch:{ all -> 0x00b1 }
                r1[r3] = r13     // Catch:{ all -> 0x00b1 }
                r19 = -1883506867(0xffffffff8fbbf74d, float:-1.853488E-29)
                r20 = 0
                r17 = r11
                r22 = r1
                java.lang.Object r11 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x00b1 }
                goto L_0x00b4
            L_0x00b1:
                r0 = move-exception
                goto L_0x021a
            L_0x00b4:
                java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11     // Catch:{ all -> 0x00b1 }
                java.lang.Object r1 = r11.invoke(r4, r9)     // Catch:{ all -> 0x00b1 }
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x00b1 }
                int r1 = r1.intValue()     // Catch:{ all -> 0x00b1 }
                java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x00b1 }
                r9[r3] = r8     // Catch:{ all -> 0x00b1 }
                r11 = 2112844323(0x7def7223, float:3.9784765E37)
                java.lang.Object r11 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x00b1 }
                r16 = 0
                java.lang.String r0 = ""
                if (r11 != 0) goto L_0x0101
                float r11 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x00b1 }
                int r11 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
                int r23 = 25 - r11
                int r11 = android.text.TextUtils.getOffsetBefore(r0, r3)     // Catch:{ all -> 0x00b1 }
                char r11 = (char) r11     // Catch:{ all -> 0x00b1 }
                int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r14)     // Catch:{ all -> 0x00b1 }
                int r4 = r4 + 522
                r14 = 11
                byte r14 = (byte) r14     // Catch:{ all -> 0x00b1 }
                byte r15 = (byte) r3     // Catch:{ all -> 0x00b1 }
                byte r3 = (byte) r15     // Catch:{ all -> 0x00b1 }
                java.lang.String r28 = $$h(r14, r15, r3)     // Catch:{ all -> 0x00b1 }
                java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x00b1 }
                r14 = 0
                r3[r14] = r13     // Catch:{ all -> 0x00b1 }
                r26 = -1384892915(0xffffffffad74360d, float:-1.3881796E-11)
                r27 = 0
                r24 = r11
                r25 = r4
                r29 = r3
                java.lang.Object r11 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ all -> 0x00b1 }
            L_0x0101:
                java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11     // Catch:{ all -> 0x00b1 }
                r3 = 0
                java.lang.Object r4 = r11.invoke(r3, r9)     // Catch:{ all -> 0x00b1 }
                java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x00b1 }
                int r3 = r4.intValue()     // Catch:{ all -> 0x00b1 }
                int r4 = r8.f11801c
                int r4 = r4 % 4
                char r4 = r10[r4]
                int r4 = r4 * 32718
                char r9 = r12[r1]
                r11 = 3
                java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ all -> 0x00b1 }
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x00b1 }
                r11 = 2
                r14[r11] = r9     // Catch:{ all -> 0x00b1 }
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x00b1 }
                r14[r2] = r4     // Catch:{ all -> 0x00b1 }
                r4 = 0
                r14[r4] = r8     // Catch:{ all -> 0x00b1 }
                r4 = 377803504(0x1684d2f0, float:2.145887E-25)
                java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x00b1 }
                if (r4 != 0) goto L_0x0177
                long r20 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x00b1 }
                r23 = 0
                int r4 = (r20 > r23 ? 1 : (r20 == r23 ? 0 : -1))
                int r25 = r4 + 23
                int r4 = android.widget.ExpandableListView.getPackedPositionType(r23)     // Catch:{ all -> 0x00b1 }
                r9 = 65173(0xfe95, float:9.1327E-41)
                int r9 = r9 - r4
                char r4 = (char) r9     // Catch:{ all -> 0x00b1 }
                r9 = 48
                r11 = 0
                int r9 = android.text.TextUtils.indexOf(r0, r9, r11)     // Catch:{ all -> 0x00b1 }
                int r9 = r9 + 714
                r15 = 17
                byte r15 = (byte) r15     // Catch:{ all -> 0x00b1 }
                byte r2 = (byte) r11     // Catch:{ all -> 0x00b1 }
                byte r11 = (byte) r2     // Catch:{ all -> 0x00b1 }
                java.lang.String r30 = $$h(r15, r2, r11)     // Catch:{ all -> 0x00b1 }
                r2 = 3
                java.lang.Class[] r11 = new java.lang.Class[r2]     // Catch:{ all -> 0x00b1 }
                r15 = 0
                r11[r15] = r13     // Catch:{ all -> 0x00b1 }
                java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00b1 }
                r15 = 1
                r11[r15] = r13     // Catch:{ all -> 0x00b1 }
                r15 = 2
                r11[r15] = r13     // Catch:{ all -> 0x00b1 }
                r28 = -971008290(0xffffffffc61f96de, float:-10213.717)
                r29 = 0
                r26 = r4
                r27 = r9
                r31 = r11
                java.lang.Object r4 = com.facetec.sdk.jf.c(r25, r26, r27, r28, r29, r30, r31)     // Catch:{ all -> 0x00b1 }
                goto L_0x0178
            L_0x0177:
                r2 = 3
            L_0x0178:
                java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x00b1 }
                r9 = 0
                r4.invoke(r9, r14)     // Catch:{ all -> 0x00b1 }
                char r4 = r10[r3]
                int r4 = r4 * 32718
                char r1 = r12[r1]
                r9 = 2
                java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x00b1 }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00b1 }
                r9 = 1
                r11[r9] = r1     // Catch:{ all -> 0x00b1 }
                java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x00b1 }
                r4 = 0
                r11[r4] = r1     // Catch:{ all -> 0x00b1 }
                r1 = 860370357(0x334835b5, float:4.6614975E-8)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00b1 }
                if (r1 != 0) goto L_0x01d7
                int r0 = android.text.TextUtils.indexOf(r0, r0, r4, r4)     // Catch:{ all -> 0x00b1 }
                int r23 = 24 - r0
                float r0 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x00b1 }
                int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
                int r0 = r0 + -1
                char r0 = (char) r0     // Catch:{ all -> 0x00b1 }
                int r1 = android.graphics.Color.rgb(r4, r4, r4)     // Catch:{ all -> 0x00b1 }
                r9 = -16776599(0xffffffffff000269, float:-1.701537E38)
                int r25 = r9 - r1
                r1 = 13
                byte r1 = (byte) r1     // Catch:{ all -> 0x00b1 }
                byte r9 = (byte) r4     // Catch:{ all -> 0x00b1 }
                byte r13 = (byte) r9     // Catch:{ all -> 0x00b1 }
                java.lang.String r28 = $$h(r1, r9, r13)     // Catch:{ all -> 0x00b1 }
                r9 = 2
                java.lang.Class[] r1 = new java.lang.Class[r9]     // Catch:{ all -> 0x00b1 }
                java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00b1 }
                r1[r4] = r13     // Catch:{ all -> 0x00b1 }
                r4 = 1
                r1[r4] = r13     // Catch:{ all -> 0x00b1 }
                r26 = -472682085(0xffffffffe3d3719b, float:-7.800898E21)
                r27 = 0
                r24 = r0
                r29 = r1
                java.lang.Object r1 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ all -> 0x00b1 }
                goto L_0x01d8
            L_0x01d7:
                r9 = 2
            L_0x01d8:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x00b1 }
                r0 = 0
                java.lang.Object r1 = r1.invoke(r0, r11)     // Catch:{ all -> 0x00b1 }
                java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x00b1 }
                char r1 = r1.charValue()     // Catch:{ all -> 0x00b1 }
                r12[r3] = r1
                char r1 = r8.f11800b
                r10[r3] = r1
                int r3 = r8.f11801c
                char r4 = r5[r3]
                r1 = r1 ^ r4
                long r13 = (long) r1
                long r15 = f11665i
                r17 = -2903899044647999177(0xd7b347345428e937, double:-2.967177653669072E114)
                long r15 = r15 ^ r17
                long r13 = r13 ^ r15
                int r1 = f11662f
                long r0 = (long) r1
                long r0 = r0 ^ r17
                int r1 = (int) r0
                long r0 = (long) r1
                long r0 = r0 ^ r13
                char r11 = f11667l
                long r13 = (long) r11
                long r13 = r13 ^ r17
                int r11 = (int) r13
                char r11 = (char) r11
                long r13 = (long) r11
                long r0 = r0 ^ r13
                int r1 = (int) r0
                char r0 = (char) r1
                r7[r3] = r0
                r0 = 1
                int r3 = r3 + r0
                r8.f11801c = r3
                r1 = 2
                r2 = 1
                r3 = 0
                r4 = 0
                goto L_0x006a
            L_0x021a:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x0221
                throw r1
            L_0x0221:
                throw r0
            L_0x0222:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r7)
                r1 = 0
                r37[r1] = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ge.a.q(int, java.lang.String, char, java.lang.String, java.lang.String, java.lang.Object[]):void");
        }

        public final <T> Constructor<T> b(Class<T> cls) {
            int i6;
            Class[] clsArr;
            Object[] objArr;
            int i9 = f11666k + 3;
            f11668o = i9 % 128;
            if (i9 % 2 == 0) {
                try {
                    objArr = (Object[]) this.f11671c.invoke(cls, new Object[0]);
                    clsArr = new Class[objArr.length];
                    i6 = 1;
                } catch (ReflectiveOperationException e9) {
                    throw ge.a(e9);
                }
            } else {
                objArr = (Object[]) this.f11671c.invoke(cls, new Object[0]);
                clsArr = new Class[objArr.length];
                i6 = 0;
            }
            while (i6 < objArr.length) {
                f11666k = (f11668o + 79) % 128;
                clsArr[i6] = (Class) this.f11672d.invoke(objArr[i6], new Object[0]);
                i6++;
                f11666k = (f11668o + 17) % 128;
            }
            return cls.getDeclaredConstructor(clsArr);
        }

        public final String[] c(Class<?> cls) {
            try {
                Object[] objArr = (Object[]) this.f11671c.invoke(cls, new Object[0]);
                String[] strArr = new String[objArr.length];
                f11668o = (f11666k + 103) % 128;
                for (int i6 = 0; i6 < objArr.length; i6++) {
                    f11668o = (f11666k + 15) % 128;
                    strArr[i6] = (String) this.f11669a.invoke(objArr[i6], new Object[0]);
                }
                f11668o = (f11666k + 19) % 128;
                return strArr;
            } catch (ReflectiveOperationException e9) {
                throw ge.a(e9);
            }
        }

        public final Method d(Class<?> cls, Field field) {
            Method method;
            int i6 = f11666k + 31;
            f11668o = i6 % 128;
            if (i6 % 2 == 0) {
                try {
                    method = cls.getMethod(field.getName(), new Class[1]);
                } catch (ReflectiveOperationException e9) {
                    throw ge.a(e9);
                }
            } else {
                method = cls.getMethod(field.getName(), new Class[0]);
            }
            f11668o = (f11666k + 45) % 128;
            return method;
        }

        public final boolean e(Class<?> cls) {
            Boolean bool;
            int i6 = f11666k + 51;
            f11668o = i6 % 128;
            if (i6 % 2 == 0) {
                try {
                    bool = (Boolean) this.f11670b.invoke(cls, new Object[1]);
                } catch (ReflectiveOperationException e9) {
                    throw ge.a(e9);
                }
            } else {
                bool = (Boolean) this.f11670b.invoke(cls, new Object[0]);
            }
            return bool.booleanValue();
        }

        private a() {
            super((byte) 0);
            Class<Class> cls = Class.class;
            this.f11670b = cls.getMethod("isRecord", new Class[0]);
            Method method = cls.getMethod("getRecordComponents", new Class[0]);
            this.f11671c = method;
            Class<?> componentType = method.getReturnType().getComponentType();
            this.f11669a = componentType.getMethod("getName", new Class[0]);
            this.f11672d = componentType.getMethod("getType", new Class[0]);
        }

        public static Object[] e(Context context, int i6, int i9) {
            Context context2 = context;
            int i10 = i6;
            int i11 = i9;
            Class<String> cls = String.class;
            int i12 = 1;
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
                int elapsedRealtime = (int) SystemClock.elapsedRealtime();
                int i13 = ((elapsedRealtime | 446753619) * 104) + ((~((~elapsedRealtime) | 1051065299)) * -104) + ((((~(-906335107 | elapsedRealtime)) | 302023426) * 104) - 1929185203);
                int c9 = C0497q.b.c();
                int i14 = ~c9;
                int i15 = ~(i14 | (-1 ^ i14));
                int i16 = ~((i13 ^ c9) | (i13 & c9));
                int i17 = ((332 - (~(i13 * 334))) - (~(((i15 & i16) | (i15 ^ i16)) * 333))) - 1;
                int i18 = ~((-1 ^ c9) | c9);
                int i19 = ~c9;
                int i20 = ~((i13 & i19) | (i19 ^ i13));
                int i21 = ((i20 & i18) | (i18 ^ i20)) * 333;
                int i22 = (i17 ^ i21) + ((i21 & i17) << 1);
                int i23 = (i11 ^ i22) + ((i11 & i22) << 1);
                int i24 = i23 << 13;
                int i25 = (i23 | i24) & (~(i23 & i24));
                int i26 = i25 >>> 17;
                int i27 = ((~i25) & i26) | ((~i26) & i25);
                ((int[]) objArr[0])[0] = i27 ^ (i27 << 5);
                return objArr;
            }
            try {
                int axisFromString = MotionEvent.axisFromString("");
                int e9 = qm.a.e();
                int i28 = axisFromString * -755;
                int i29 = (i28 ^ -96640) + ((i28 & -96640) << 1);
                int i30 = ~axisFromString;
                int i31 = ~((i30 ^ -129) | (i30 & -129));
                int i32 = (i31 * 1512) + i29;
                int i33 = (axisFromString ^ 128) | (axisFromString & 128);
                int i34 = ~((i33 & e9) | (i33 ^ e9));
                int i35 = -(-(((i31 & i34) | (i31 ^ i34)) * -756));
                int i36 = (i32 ^ i35) + ((i35 & i32) << 1);
                int i37 = axisFromString | 128;
                int i38 = ~e9;
                int i39 = -(-(((i37 & i38) | (i37 ^ i38)) * 756));
                int i40 = (i36 & i39) + (i39 | i36);
                Object[] objArr2 = new Object[1];
                p((String) null, (int[]) null, i40, "", objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                int lastIndexOf = TextUtils.lastIndexOf("", '0');
                int a3 = oo.e.a();
                int i41 = lastIndexOf * -661;
                int i42 = (i41 ^ -896113452) + ((i41 & -896113452) << 1);
                int i43 = ~a3;
                int i44 = ~lastIndexOf;
                int i45 = ~((i44 ^ 596430979) | (i44 & 596430979));
                int i46 = -(-(((i43 ^ i45) | (i45 & i43)) * 1324));
                int i47 = (i42 & i46) + (i46 | i42);
                int i48 = ~(lastIndexOf | a3);
                int i49 = ~((a3 ^ -596430980) | (a3 & -596430980));
                int i50 = (((i48 ^ i49) | (i49 & i48)) * -1324) + i47;
                int i51 = ~(i44 | -596430980);
                int i52 = ~(lastIndexOf | 596430979);
                int i53 = ((i51 & i52) | (i51 ^ i52)) * 662;
                int i54 = ((i50 | i53) << 1) - (i50 ^ i53);
                int i55 = -Color.blue(0);
                int c10 = of.a.c();
                int i56 = i55 * 960;
                int i57 = (i56 ^ -18127152) + ((i56 & -18127152) << 1);
                int i58 = ~c10;
                int i59 = ~((-9457 ^ i58) | (-9457 & i58));
                int i60 = ~((i55 ^ c10) | (i55 & c10));
                int i61 = ((i59 ^ i60) | (i59 & i60)) * 959;
                int i62 = ~((c10 & -9457) | (-9457 ^ c10));
                int i63 = ~((i55 & i58) | (i58 ^ i55));
                int i64 = ((i63 & i62) | (i62 ^ i63)) * 959;
                Object[] objArr4 = new Object[1];
                q(i54, "齁劆赸뇬", (char) (i64 + (i57 ^ i61) + ((i61 & i57) << 1) + 9069263), "箕猯茤", "嗛Λὤ᜚ᅙⰫ궨ୣ裡檼◼叶嬿嶗凅榏鬏禁⸞ز䂭⁄䞅考䫈蹇", objArr4);
                Object[] objArr5 = {(String) objArr4[0]};
                int lastIndexOf2 = TextUtils.lastIndexOf("", '0', 0, 0);
                int i65 = lastIndexOf2 * 399;
                int i66 = (i65 & 51072) + (i65 | 51072);
                int i67 = ~((~lastIndexOf2) | 128);
                int i68 = -129 | lastIndexOf2;
                int i69 = ~i68;
                int i70 = (i67 ^ i69) | (i69 & i67);
                int i71 = ~((-129 ^ i10) | (-129 & i10));
                int i72 = (((((i70 & i71) | (i70 ^ i71)) * 398) + i66) - (~(-(-(((lastIndexOf2 ^ 128) | (lastIndexOf2 & 128)) * -1194))))) - 1;
                int i73 = ~i10;
                int i74 = ~((-129 ^ i73) | (-129 & i73));
                int i75 = ~lastIndexOf2;
                int i76 = ~((i75 & 128) | (i75 ^ 128));
                int i77 = -(-(((i76 & i74) | (i74 ^ i76) | (~i68)) * 398));
                int i78 = (i72 & i77) + (i72 | i77);
                Object[] objArr6 = new Object[1];
                p((String) null, (int[]) null, i78, "", objArr6);
                objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(new Class[]{cls}).newInstance(objArr5);
                int i79 = -(ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1));
                int d9 = fm.b.d();
                int i80 = (i79 * -109) + 1287456981;
                int i81 = ~i79;
                int i82 = (d9 ^ 1520641275) | (d9 & 1520641275);
                int i83 = ~i82;
                int i84 = -(-(((i83 & i81) | (i81 ^ i83)) * -220));
                int i85 = (i80 ^ i84) + ((i80 & i84) << 1);
                int i86 = ~((i79 ^ 1520641275) | (i79 & 1520641275));
                int i87 = ~i82;
                int i88 = (((i87 & i86) | (i86 ^ i87)) * 220) + i85;
                int i89 = ~((i81 ^ 1520641275) | (i81 & 1520641275));
                int i90 = ~((i79 & -1520641276) | (-1520641276 ^ i79));
                int i91 = -(-(((i90 & i89) | (i89 ^ i90)) * 110));
                int i92 = (i88 & i91) + (i91 | i88);
                int i93 = 16;
                Object[] objArr7 = new Object[1];
                q(i92, "齁劆赸뇬", (char) (8933 - (~(-(-(ViewConfiguration.getKeyRepeatDelay() >> 16))))), "見ꌤ눢", "徤別纬踦ꅎ◠趈珟籂輵႘쁶읻ࡂ꺎爠몝ڴꇪ珨?᭒쨯Ɍ赹℗䵣", objArr7);
                Object[] objArr8 = {(String) objArr7[0]};
                int i94 = -TextUtils.getCapsMode("", 0, 0);
                int i95 = (i94 & 127) + (i94 | 127);
                Object[] objArr9 = new Object[1];
                p((String) null, (int[]) null, i95, "", objArr9);
                objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(new Class[]{cls}).newInstance(objArr8);
                int i96 = (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1));
                int b9 = FaceTecOvalCustomization.b();
                int i97 = i96 * -755;
                int i98 = ((i97 | -95885) << 1) - (i97 ^ -95885);
                int i99 = ~i96;
                int i100 = (~((i99 & -128) | (i99 ^ -128))) * 1512;
                int i101 = (i98 & i100) + (i100 | i98);
                int i102 = ~i96;
                int i103 = ~((i102 & -128) | (i102 ^ -128));
                int i104 = (i96 & 127) | (i96 ^ 127);
                int i105 = ~((i104 ^ b9) | (i104 & b9));
                int i106 = (i101 - (~(((i103 & i105) | (i103 ^ i105)) * -756))) - 1;
                int i107 = ~b9;
                int i108 = ((i104 & i107) | (i104 ^ i107)) * 756;
                int i109 = ((i106 | i108) << 1) - (i108 ^ i106);
                Object[] objArr10 = new Object[1];
                p((String) null, (int[]) null, i109, "", objArr10);
                Class<?> cls2 = Class.forName((String) objArr10[0]);
                Object[] objArr11 = new Object[1];
                p((String) null, (int[]) null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), "", objArr11);
                Object invoke = cls2.getMethod((String) objArr11[0], (Class[]) null).invoke(context2, (Object[]) null);
                int i110 = -TextUtils.getTrimmedLength("");
                int i111 = i110 * 71;
                int i112 = (i111 & -8763) + (i111 | -8763);
                int i113 = ~i110;
                int i114 = ~((i113 & 127) | (i113 ^ 127));
                int i115 = ~((i10 ^ 127) | (i10 & 127));
                int i116 = -(-(((i115 & i114) | (i114 ^ i115)) * -140));
                int i117 = ((i112 | i116) << 1) - (i112 ^ i116);
                int i118 = -(-((~((i110 ^ 127) | (i110 & 127) | i10)) * 70));
                int i119 = (i117 ^ i118) + ((i118 & i117) << 1);
                int i120 = ~((-128 ^ i110) | (-128 & i110));
                int i121 = (i114 & i120) | (i114 ^ i120);
                int i122 = ~((i110 & i10) | (i110 ^ i10));
                int i123 = i121 ^ i122;
                Object[] objArr12 = new Object[1];
                p((String) null, (int[]) null, (i119 - (~(-(-(((i122 & i121) | i123) * 70))))) - 1, "", objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                int deadChar = KeyEvent.getDeadChar(0, 0);
                int offsetBefore = TextUtils.getOffsetBefore("", 0);
                Object[] objArr13 = new Object[1];
                q(deadChar, "齁劆赸뇬", (char) ((offsetBefore ^ 41899) + ((41899 & offsetBefore) << 1)), "⣼ᤃꭱ⊣", "茭␕ 뽇㱙味菧걇ꃲꃗ樃⧶ꌌ⋿", objArr13);
                Object invoke2 = cls3.getMethod((String) objArr13[0], (Class[]) null).invoke(context2, (Object[]) null);
                Object[] objArr14 = new Object[2];
                objArr14[1] = 64;
                objArr14[0] = invoke2;
                Object[] objArr15 = new Object[1];
                q(546503960 - (~(-(-TextUtils.getOffsetAfter("", 0)))), "齁劆赸뇬", (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), "ᦾ鋽픠䩑", "཯꘽䠥绌﹏⩊皦衭서ᚲ碉꒰ﭩ?䘓┫쀽묄먑ᖘ䴓飅ꁟ狳ꎭ㻙ᠸ理㓍懜윔ᯎ", objArr15);
                Class<?> cls4 = Class.forName((String) objArr15[0]);
                Object[] objArr16 = new Object[1];
                p((String) null, (int[]) null, 126 - (~(-ExpandableListView.getPackedPositionType(0))), "", objArr16);
                Object invoke3 = cls4.getMethod((String) objArr16[0], new Class[]{cls, Integer.TYPE}).invoke(invoke, objArr14);
                Object[] objArr17 = new Object[1];
                p((String) null, (int[]) null, View.MeasureSpec.makeMeasureSpec(0, 0) + 127, "", objArr17);
                Class<?> cls5 = Class.forName((String) objArr17[0]);
                int i124 = -(TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int i125 = i124 * -112;
                int i126 = (((~((-128 ^ i73) | (-128 & i73))) | i124) * 226) + (i125 & -14224) + (i125 | -14224);
                int i127 = ~i124;
                int i128 = ~((i127 & 127) | (i127 ^ 127));
                int i129 = ~((~i124) | i10);
                int i130 = (i128 & i129) | (i128 ^ i129);
                int i131 = ~i10;
                int i132 = -128 | i131;
                int i133 = ~((i132 ^ i124) | (i124 & i132));
                int i134 = i130 ^ i133;
                Object[] objArr18 = new Object[1];
                p((String) null, (int[]) null, (((((i133 & i130) | i134) * -113) + i126) - (~(-(-((~((-128 ^ i10) | (-128 & i10))) * 113))))) - 1, "", objArr18);
                Object[] objArr19 = (Object[]) cls5.getField((String) objArr18[0]).get(invoke3);
                int length = objArr19.length;
                int i135 = 0;
                while (i135 < length) {
                    Object obj = objArr19[i135];
                    int i136 = -(ViewConfiguration.getMinimumFlingVelocity() >> i93);
                    Object[] objArr20 = new Object[i12];
                    p((String) null, (int[]) null, (i136 & 127) + (i136 | 127), "", objArr20);
                    Object[] objArr21 = new Object[i12];
                    objArr21[0] = (String) objArr20[0];
                    int i137 = -(SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1));
                    int i138 = i137 * 881;
                    int i139 = (i138 ^ 112768) + ((112768 & i138) << i12);
                    int i140 = ~i137;
                    int i141 = ~((i140 & -129) | (i140 ^ -129));
                    int i142 = ~((i140 ^ i10) | (i140 & i10));
                    int i143 = (i141 & i142) | (i141 ^ i142);
                    int i144 = ~(-129 | i10);
                    int i145 = -(-(((i143 & i144) | (i143 ^ i144)) * -880));
                    int i146 = ((i139 | i145) << 1) - (i139 ^ i145);
                    int i147 = ~i137;
                    int i148 = ~((i147 & i73) | (i147 ^ i73));
                    int i149 = (i148 & 128) | (i148 ^ 128);
                    int i150 = (i137 ^ i10) | (i137 & i10);
                    int i151 = ~i150;
                    int i152 = -(-(((i149 & i151) | (i149 ^ i151)) * -880));
                    int i153 = ((i146 | i152) << 1) - (i152 ^ i146);
                    int i154 = -(-((~i150) * 880));
                    Object[] objArr22 = new Object[1];
                    p((String) null, (int[]) null, (i153 & i154) + (i154 | i153), " ", objArr22);
                    Class<?> cls6 = Class.forName((String) objArr22[0]);
                    Object[] objArr23 = new Object[1];
                    q(-1254882106 - ExpandableListView.getPackedPositionGroup(0), "齁劆赸뇬", (char) View.MeasureSpec.getMode(0), "옊㐄릵ࡻ", "?橏攏䡴席僗켘೟麞䊢", objArr23);
                    Object invoke4 = cls6.getMethod((String) objArr23[0], new Class[]{cls}).invoke((Object) null, objArr21);
                    Object[] objArr24 = new Object[1];
                    p((String) null, (int[]) null, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 127, "¡", objArr24);
                    Class<?> cls7 = Class.forName((String) objArr24[0]);
                    int deadChar2 = KeyEvent.getDeadChar(0, 0);
                    int i155 = deadChar2 * -337;
                    int i156 = ((i155 | 43053) << 1) - (i155 ^ 43053);
                    int i157 = ~deadChar2;
                    int i158 = ~((i157 ^ i73) | (i157 & i73));
                    Object[] objArr25 = objArr19;
                    int i159 = ~((-128 ^ deadChar2) | (-128 & deadChar2));
                    int i160 = (i158 ^ i159) | (i159 & i158);
                    int i161 = ~((deadChar2 ^ i10) | (deadChar2 & i10));
                    int i162 = (i156 - (~(((i160 ^ i161) | (i160 & i161)) * -338))) - 1;
                    int i163 = -(-((~((i157 ^ 127) | (i157 & 127))) * 338));
                    int i164 = ((i162 | i163) << 1) - (i162 ^ i163);
                    int i165 = ~((~deadChar2) | i131);
                    int i166 = deadChar2 | 127;
                    int i167 = ~((i166 & i10) | (i166 ^ i10));
                    int i168 = ((i165 & i167) | (i165 ^ i167)) * 338;
                    Object[] objArr26 = new Object[1];
                    p((String) null, (int[]) null, (i164 ^ i168) + ((i168 & i164) << 1), "£¢", objArr26);
                    Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls7.getMethod((String) objArr26[0], (Class[]) null).invoke(obj, (Object[]) null))};
                    int i169 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
                    Object[] objArr28 = new Object[1];
                    p((String) null, (int[]) null, ((i169 | 127) << 1) - (i169 ^ 127), " ", objArr28);
                    Class<?> cls8 = Class.forName((String) objArr28[0]);
                    int i170 = -(AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    int b10 = FaceTecOvalCustomization.b();
                    int i171 = i170 * -1975;
                    int i172 = (i171 ^ 126592) + ((i171 & 126592) << 1);
                    int i173 = ~i170;
                    int i174 = (((~((i173 & 128) | (i173 ^ 128))) | b10) * 988) + i172;
                    int i175 = ~((-129 ^ i170) | (-129 & i170));
                    int i176 = ~((~b10) | i170);
                    int i177 = (((i175 ^ i176) | (i176 & i175)) * -1976) + i174;
                    int i178 = ~i170;
                    int i179 = ~((i178 & 128) | (i178 ^ 128));
                    int i180 = ~((-129 ^ b10) | (-129 & b10));
                    int i181 = (i179 ^ i180) | (i179 & i180);
                    int i182 = ~b10;
                    int i183 = ~((i182 & 128) | (i182 ^ 128));
                    Object[] objArr29 = new Object[1];
                    p((String) null, (int[]) null, (i177 - (~(((i181 & i183) | (i181 ^ i183)) * 988))) - 1, "", objArr29);
                    int i184 = 0;
                    Object invoke5 = cls8.getMethod((String) objArr29[0], new Class[]{InputStream.class}).invoke(invoke4, objArr27);
                    int i185 = 0;
                    int i186 = 2;
                    while (i185 < i186) {
                        Object obj2 = objArr3[i185];
                        Object[] objArr30 = new Object[1];
                        p((String) null, (int[]) null, 126 - (~(-(-View.MeasureSpec.getSize(i184)))), "", objArr30);
                        Class<?> cls9 = Class.forName((String) objArr30[0]);
                        int resolveSizeAndState = View.resolveSizeAndState(0, 0, 0);
                        int a7 = ao.d.a();
                        int i187 = resolveSizeAndState * 989;
                        int i188 = (i187 ^ 2004604477) + ((i187 & 2004604477) << 1);
                        int i189 = ~a7;
                        int i190 = (-1712474682 ^ i189) | (-1712474682 & i189);
                        int i191 = ~((i190 ^ resolveSizeAndState) | (i190 & resolveSizeAndState));
                        int i192 = length;
                        int i193 = ~((resolveSizeAndState ^ 1712474681) | (resolveSizeAndState & 1712474681) | a7);
                        int i194 = ((i191 ^ i193) | (i193 & i191)) * 988;
                        int i195 = (((resolveSizeAndState ^ -1712474682) | (resolveSizeAndState & -1712474682)) * -988) + (((i188 | i194) << 1) - (i188 ^ i194));
                        int i196 = ~resolveSizeAndState;
                        int i197 = ~((i196 ^ -1712474682) | (i196 & -1712474682));
                        int i198 = ~((-1712474682 ^ a7) | (-1712474682 & a7));
                        int i199 = (i197 ^ i198) | (i198 & i197);
                        int i200 = (resolveSizeAndState & i189) | (i189 ^ resolveSizeAndState);
                        int i201 = ~((i200 & 1712474681) | (i200 ^ 1712474681));
                        Object[] objArr31 = new Object[1];
                        q((i195 - (~(-(-(((i199 & i201) | (i199 ^ i201)) * 988))))) - 1, "齁劆赸뇬", (char) Drawable.resolveOpacity(0, 0), "㦵ቊ蕦偽", "뀁Ǹ칉ᗄ줣茜퐏ୂ쾀봉숝锉ⲅݺ闸ﷹ鍃岶⾳ŏＱＵ", objArr31);
                        if (obj2.equals(cls9.getMethod((String) objArr31[0], (Class[]) null).invoke(invoke5, (Object[]) null))) {
                            Object[] objArr32 = new Object[4];
                            int[] iArr3 = new int[1];
                            objArr32[0] = iArr3;
                            int[] iArr4 = new int[1];
                            objArr32[2] = iArr4;
                            int[] iArr5 = new int[1];
                            objArr32[3] = iArr5;
                            iArr5[0] = i10;
                            iArr4[0] = (i10 & -2) | (i73 & 1);
                            objArr32[1] = null;
                            int k2 = h.k(~(-279642395 | i10), 566, (((~(-921401659 | i10)) | 641759264) * -566) - 483388011, 16);
                            int i202 = ~i11;
                            int i203 = ~((i202 ^ k2) | (i202 & k2));
                            int i204 = ~k2;
                            int i205 = (i204 & i11) | (i204 ^ i11);
                            int i206 = ((i203 | (~((i205 & i10) | (i205 ^ i10)))) * HttpStatus.HTTP_NOT_IMPLEMENTED) + (i11 * -500) + (k2 * -500);
                            int i207 = ~k2;
                            int i208 = -(-((~(i202 | i207)) * 1002));
                            int i209 = ((i206 | i208) << 1) - (i208 ^ i206);
                            int i210 = (i207 & i131) | (i207 ^ i131);
                            int i211 = (~((i210 & i11) | (i210 ^ i11))) * HttpStatus.HTTP_NOT_IMPLEMENTED;
                            int i212 = ((i209 | i211) << 1) - (i211 ^ i209);
                            int i213 = i212 << 13;
                            int i214 = (i213 & (~i212)) | ((~i213) & i212);
                            int i215 = i214 >>> 17;
                            int i216 = (i214 | i215) & (~(i214 & i215));
                            int i217 = i216 << 5;
                            iArr3[0] = (i216 | i217) & (~(i216 & i217));
                            return objArr32;
                        }
                        int i218 = i185 + 95;
                        i185 = ((i218 | -94) << 1) - (i218 ^ -94);
                        length = i192;
                        i186 = 2;
                        i184 = 0;
                    }
                    i93 = 16;
                    i135 = (((i135 | -97) << 1) - (i135 ^ -97)) + 98;
                    objArr19 = objArr25;
                    length = length;
                    i12 = 1;
                }
            } catch (Throwable unused) {
            }
            Object[] objArr33 = new Object[4];
            objArr33[0] = new int[1];
            int[] iArr6 = new int[1];
            objArr33[2] = iArr6;
            int[] iArr7 = new int[1];
            objArr33[3] = iArr7;
            iArr7[0] = i10;
            iArr6[0] = i10;
            objArr33[1] = null;
            int i219 = ~i10;
            int i220 = ~(590333369 | i219);
            int i221 = (((~(i219 | -762755357)) | 206583812 | i220) * 594) + (((~(i10 | -762755357)) | 34161825 | i220) * 594) + ((((~(762755356 | i219)) | 34161825) * -1188) - 91471833);
            int a9 = oo.e.a();
            int i222 = ~a9;
            int i223 = ((((i221 * -163) - (~(-(-((~((i222 & i221) | (i222 ^ i221))) * -328))))) - 1) - (~(a9 * 164))) - 1;
            int i224 = ~i221;
            int i225 = ~((-1 ^ i224) | i224);
            int i226 = ~((i224 & a9) | (i224 ^ a9));
            int i227 = (i226 & i225) | (i225 ^ i226);
            int i228 = ~((~a9) | i221);
            int i229 = -(-(((i228 & i227) | (i227 ^ i228)) * 164));
            int i230 = -(-((i223 & i229) + (i229 | i223)));
            int i231 = (i11 & i230) + (i230 | i11);
            int i232 = i231 << 13;
            int i233 = (i232 & (~i231)) | ((~i232) & i231);
            int i234 = i233 >>> 17;
            int i235 = ((~i233) & i234) | ((~i234) & i233);
            int i236 = i235 << 5;
            ((int[]) objArr33[0])[0] = (i235 | i236) & (~(i235 & i236));
            return objArr33;
        }
    }

    public static class c extends e {
        private c() {
            super((byte) 0);
        }

        public final <T> Constructor<T> b(Class<T> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        public final String[] c(Class<?> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        public final Method d(Class<?> cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        public final boolean e(Class<?> cls) {
            return false;
        }

        public /* synthetic */ c(byte b9) {
            this();
        }
    }

    public static abstract class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: a  reason: collision with root package name */
        private static char[] f11673a;

        /* renamed from: b  reason: collision with root package name */
        private static long f11674b = -9129347458428053846L;

        /* renamed from: d  reason: collision with root package name */
        private static int f11675d = 0;

        /* renamed from: e  reason: collision with root package name */
        private static int f11676e = 1;

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$e(short r7, byte r8, byte r9) {
            /*
                byte[] r0 = $$c
                int r8 = r8 * 2
                int r8 = r8 + 4
                int r7 = r7 * 3
                int r7 = 1 - r7
                int r9 = r9 + 107
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L_0x0015
                r3 = r9
                r4 = 0
                r9 = r8
                goto L_0x0028
            L_0x0015:
                r3 = 0
                r6 = r9
                r9 = r8
                r8 = r6
            L_0x0019:
                int r4 = r3 + 1
                byte r5 = (byte) r8
                r1[r3] = r5
                if (r4 != r7) goto L_0x0026
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L_0x0026:
                byte r3 = r0[r9]
            L_0x0028:
                int r3 = -r3
                int r8 = r8 + r3
                int r9 = r9 + 1
                r3 = r4
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ge.e.$$e(short, byte, byte):java.lang.String");
        }

        static {
            init$1();
            init$0();
            char[] cArr = new char[1897];
            ByteBuffer.wrap("(¸H[é¢\t\u0019ª\u0018Ë¸k\bc-³M\u0019în\u000fÜ¯\u001fÀ@aÆ+\"sCÍã\"\u0004¥ÄÅ\u0000fÿ'6Xùâ,ïÏN6®\rl,Ì+÷'êIú¨H\bgÔÆC&²óäND£\u001f\u0002Sb¹Á\u0010 o§sò\u0013\u0011²èRSñRò0B×)vù\u0016Sµ$TôU\n:Ú|y3\u0018¶-ÖÙw+4U'õ\u0012þ³7Óp÷\u00151^åÿ^\u001f¾¼äÝC}¡\u0012;}[¨ø\u0013\u0019n¹¶Æ\u000fg`Ãõì\u000e4çÔXwL\u0016ï¶TQuðóY3<ÒÒ±²S\u0013ºó\u0005P\u00111¥\u0007vk×ð·\u0006\u0014|õÉU\u000e\u0017²wFÖ©6\u0006\\ô§T\t³*\u0012r3Ñ@0Ê\u000bÿp^é¾$\u001di|ÔLÐ,$ÖmtÎ+¯Ò\u000fbèHIÓ)~\rkèËs¤\u001e\u0005­åIF\u001d'ù\\`èèôW)¡É\u0000jY\u000b¦¶-ÖÙw+4ÖU/õ\u0012µ³ Ópü\u00151^ïÿ_\u001f¯¼ÔÝg}ÿ\u0014;G[§ø\u0007\u00197¹¡Æ\u0005g|Î$\u0010EeåÞ¶-ÖÙw+4ÖU/õ\u0012µ³ Ópü\u00151^ïÿ_\u001f¯¼ÔÝg}ÿ\n;P[¥ø\u0002&²FFç´\u0007\u0016¤IÅ°e\u0000*#±C\u001cào\u0001¡\u0011Î|oÏ+,xMØí8\n³«ðË%hê)-VÛ÷þ\u0017J¶-ÖÎw74U$õ\u0012÷³7Ópç_1^þ¶pÖÅw|4×U#õ\u0012þ³lÓpýI1¶lÖÏw34ÇUdõ\u0012ÿ³6ìø\u000f-õÍ@n\u0014\u000f°¯AH&éûZ*4ËkD\u0004+¥Ebæ$¢¬Â\u000fcÿO \u0011AìdI\u0004ü¥EE³æé\u001c'¯ÀÖa\u0018\u0001§¢CnãºÝ-~ÍnÚ\u000fp¯H6éi*9\bh-ÉÞ)a¶rÖÏw 4ËU9õ\u0012´³1Ópá\u00141^îÿ\u001c\u001f¾¼çÝH}§\u001d;\f[­ø\u0002\u0019o¹ìÆ\fgsÑ$\u0007EUåÕ\u0002*£wÃõ` !ÌN.î\u000fè¬'Ì¶rÖÏw 4ËU9õ\u0012´³1Ópá\u00141^îÿ\u001c\u001f¾¼çÝH}§\u001d;\f[­ø\u0002\u0019o¹ìÆ\fgsÑ$\u0007EUåÕ\u0002*£wÃõ`$!ÌN.î\u000fè¶rÖÏw 4ËU9õ\u0012´³1Ópá\u00141^îÿ\u001c\u001f¾¼çÝH}§\u001d;\f[¸ø\u001d\u00194¹¡Æ\u001bg{\f[læÍ\t- âï\u0010O¯¨\t\u0018iºÊÈ+=©äÇE5¥\u0006ÎgaÇ 4%áB4£\u001d\u0003|\"ÝX¶rÖÏw 4ËU9õ\u0012´³1Ópá\u00141^îÿ\u001c\u001f¾¼çÝH}§\u001d;\f[¸ø\u001d\u00194¹¯Æ\tgqPÄ0yq?Ò}³\u00130ô\u0002U5%Ww¢×6¸X\u0019ªù\bZQ;þ\u0011|«Ýº½\u000e\u001e«ÿ_\u0019 ²Çá2 ÇÀxc+\u0002Ö¶-ÖÚw 4ÁUeõ\u0012õ³&Ópþ_1¶tÖÈw=4ÅU?õ\u0012é³64äTnõ\u0015\"¶n×w'R1Q%¶wÖÄw94ÍU=õïº\u0019.ûÎNm\u0014\fø¬\\K,¶pÖÅw|4ÐU%õ\u0012ï³!Óp¼^1^üÿ[\u001f¹¼ç\u001fxÄÞ1>üp\\¶eÖÏw<4ÐU#õ¶eÖÏw<4ÐU#õ\u0012Å³:ÓÒp¤¨\u0012È¸iKè*§KTëæ\f²­MÍ¥nÓ\u0012/£@É¾ÈÞ}Ä2<h]ý.\u001aW»Û&x\u0004ï95VV÷ï\u0017\u000ep\u000f\u0010°±G´!ÔuaÐ6Wx÷Û\u0010®\u0001îO`¯\f²m}ÍÞ*¬iëÅHµ©X\tÆf§Ç\u0002'¸å\u0000Eâ¢W\u0003\rcí1õQrð\u0010>³{Òr \f4§T\u0018÷o\u0016¬¶6ÙIxí\u0000;@Z¼ú\u0002\u001d£¼æÜ\\¼>B¶CÖÄw64ÍU#õ\u0012º³\u0011Ó®pÙ\u001a1^ÿÿ[\u001f¶¼öÝ\n}´\u0015;P[êø\n\u0019\"¹ôÆ5g$À +\u0001á|B-#Öxd\u0003ÅÍ¥v\u0006\u0019\u00125rÓn3ÎñsQÑ¶¢¶tÖÈw=4U| %ÀaiÌ\"CjM/-#lÕÏ®z\u000eÉé°H~(Áãj\u0007ÊÏ¥´\u0004\u0003äá¶pÖÅw|4ÇU8õ\u0012ÿ³.ÓÄpã_1^ÿg\f¶pÖÅw|4ÇU)õ\u0012è³'¶2¶pÖÅw|4×U#õ\u0012þ³lÓpàU1^ÿÿQ\u001f®hÖ\bm©I$êO+xÌ\u001etá\u0014TµíU\töF²7\u000fÐoqý\u0011\u001d²jSÅó\u0014~=ÑÝ;~a\u001fÒ¿-X¶eÖÏw<4ÐU#õ\u0012µ³1Ópù\u00151^ïÿ\\\u001f¿¼ðÝC}±\u0011sqÙÐ*0Æò5RµÓ\u0014,tÄ×²6\u0003ùøXO¸\u001bìz\u0004Úò=CSü¹_\n¾i\u001e¦a\u0015Àg ó\fâ$B¶eÖÏw<4ÐU#õ\u0012µ³%Ópý]1^ïÿm\u001f©¼æÝA}ý\u001d;G[¤ø\u0017\u0019h¹«Æ\t²öÒ\\s¯\f0CQ°ñ\u0002\u0016&·§×\u001btnÑ5IZ/ûÑ\u001bf¸gÙÛy.?_oü¶eÖÅw=4ÎU/õÝ\u0012é³&ÓpÍ]1^âÿ]\u001f´¼çÝu}ªB;\u0014[åø\u0015\u0019¹¬Æ\u000fg`Ó$\u0001EUåÊ\u0002b£4øÔa9ØÙ<zi\u001b»\"\\Rý/>Rßû4¶pÖÅw|4ÍU%õ\u0012ó³/Ópõ_1Ì^èÿG\u001f³¼îÝN}ü\u001c;K[¤ø\u0015\u0019¹°Æ\u001ag`Ó$\fE~¶CÖÄw64ÍU#õ\u0012·³:ÓÒp¤¶pÖÅw|4×U#õ\u0012þ³lÓpûI1^æÿS\u001f£¼¬ÝC}¶¶vÖÏw!4¶kÖÄw;4U9õ\u0012ù³lÓp÷W1^§ÿB\u001f¨¼íÝZ}¡Ye9Ù)xÛº4\u001aý¢\\9<í~BÞ±ù\u0010]ð¿Ç§)\u0006ÙæiEj$ßrcRÂÂ¢m\u0001\u001fà¹@[/\u000fµnQÍ\u0001¬¾\fU3\rS±òA\u0012ñ±òÐGpêÊ6PV÷õ\u0014\u001b´øÛz\"×9X øÕ¶pÖÅw|4ÇU8õ\u0012ÿ³.ÓÄpóT1^øÿ]\u001f³¼æÝ\u0004}£\u001f;O[¿ø\u0016¶pÖÅw|4ÍU%õ\u0012´³3ÓpÿO1Ì^ëÿD\u001f¾¼ÝÝD}³\u0017;G\u0018ÄxqÙÈ9!rû[h¼L\u001d}7ÞJ?êxðXQï±\u0000\u0012QsûÓ\u00144¾äõ\u0017V¨·Ú¶pÖÅw|4ÐU%õ\u0012ï³!Óp¼X1^ãÿ^\u001f¾¼¬ÝL}»\u0014;E[¯ø\u0000\u0019j¹°Æ\u0003g|Î·È×}vÄ15cTô>\u0013G²Ò|qH÷03_^þî\u001eL½\\Üû|\u0004¥:ÿZ\u0000ùº\u0018Ð¸\u0013Ç¼fÞ¶pÖÅw|4ÛU9õ\u0012ÿ³/Óµp÷B1^¤ÿP\u001f¯¼ëÝF}¶T;D[£ø\u001c\u0019}¹§Æ\u0018gbÈ$\u000bEdåÆ¶pÖÅw|4ÇU$õ\u0012õ³0ÓÄpðO1^æÿV\u001fô¼äÝC}¼\u001d;G[¸ø\u0002\u0019h¹«Æ\u0004gf¶pÖÅw|4ÇU$õ\u0012õ³0ÓµpöV1^çÿ\u001c\u001f¸¼÷ÝC}¾\u001e;\f[¬ø\u001b\u0019t¹¥Æ\u000fg`Ê$\u0010EcåÜ\u0002.¡¶-ÖÎw74U;õ\u0012÷³7ÓµpâS1^ïaôU{µÀ\u0016Áwu×Ñ0µeñÃRª³Y\u0013Ì|§Ý\r=ó¬ÿ\u0007_ð¸R\u00191yáÚ[;8÷äB¸Øfy$:%[û5\u001cQ½Ý'~N½?-PGñô\u0011\u000b²N¶-ÖÎw74U9õ\u0012ù³)Ópæ\u00151^ïÿ_\u001f¯¼æ¶-ÖÙw+4U;õ\u0012÷³7ÓµpæH1^éÿW8¤XPù¢\u0019\u0000º_Û¦{\u0016<=§]\nþy\u001f¿\u0007ÐjqÙ02TSÎó:\u0014µÇÕ,vÌ7/Héù\tFªËÜkJ¶-æMVîõ\u000e\u0000¯D¶-ÖÎw74U(õ\u0012î³\u001dÓpâI«KË¨jQê)ëHNèç\u000f®{Îøm1,á¶-ÖÎw74U9õ\u0012ù³)Ópæ\u00151^ùÿF\u001f¼¼íÝF}¶\u001f;P[®¶-ÖÙw+4ÖU/õ\u0012µ³.Ópð\u00151^ãÿP\u001f¸¼ñÝ^}´\u0015;N[®ø\u0017\u0019h¹Æ\u0000g|Ó$LEyåÝ¶-ÖÎw74U(õ\u0012î³#Ópñ_²AÒ¢s[à0áQDñí\u0016·I×ÿt98]X¾ùG\u0019üºýÛX{ñ=_]ÿþ\u001f$¶-ÖÎw74U(õ\u0012î³-Ópû_¸rØyhÓ:Ò[wûÞ\u001c±½kÝØ~¾\u0002¶-ÖÎw74U(õ\u0012î³2ÓpóS1^é¶-ÖÎw74U(õ\u0012î³\u001dÓpÿ_\u000fobÎ.\"oìÉL:«Y\nj(ÉR(ù/çBFí¦Y\u0005\u0000dþÄ\u001c#ùìâ\u0015Aª Ý7\u000bWáö\u001a\u0016¨µ«Ô\u001bt½Ò2\u0000R£ñÃ\u0010o°ëßî~g=÷\\dü\u001b.ºaÚy\u0012S8G(æQ\u0006îNÜ.+ÑodÌ0­\rjê\u0004KÃ+t\u0011i¿É`¶2ÖÌw4Ú4¶-ÖÚw 4ÁUeõ\u0012ÿ³.Óp½W1^úÿA\u001d\u001e}£ÜH<íµþ^^ê¹Ï\u0018^xþÛ:%ÿõT:´É\u0017×v\"ÖÆ¶nÖÃw0½4îU\u000fõ¡\u0012Å³ Ópæ\u00141^å¶-ÖÏw&4U'õ\u0012þ³+ÓpÍY1^îÿW\u001f¹¼ñÝ\u0004}ª\u0017;N¶`ÖÆw'4ÑU>õ\u0012ù³)ÓÓï³\r\u0012äò[QO0å_w-Öî¶\\\u0015#¶-ÖÎw34ÃUeõ\u0012õ³5ÓpþU1^îÿA\u001fõ¼¬ÝN}¢U;C[ºø\u0002\u0019i¹ìÆ\u0012gÖ¶^Öë¶-ÖÚw 4ÁUeõ\u0012ê³7Ópü\\1¶EÖÅw>4ÄU#õ\u0012ò¶-ÖÎw34ÃUeõ\u0012ó³1Óp½J1^åÿT\u001f³¼îÝO}¡U;A[¿ø\u0000\u00195¹òÆEgqÕ$\u000fE$åß\u00023£aÃØ`=!ËN8î\u000f´¬/ÌmÿO*KçèW".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1897);
            f11673a = cArr;
        }

        private e() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:130:?, code lost:
            r1 = new java.lang.Object[]{r2[r7]};
            r0 = com.facetec.sdk.jf.c(-1951557535);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:131:0x11ca, code lost:
            if (r0 != null) goto L_0x1205;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:132:0x11cc, code lost:
            r6 = 24 - (android.widget.ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1));
            r7 = (char) (52382 - (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
            r8 = 1923 - android.graphics.Color.argb(0, 0, 0, 0);
            r0 = (byte) 0;
            r9 = new java.lang.Object[1];
            n(r0, (byte) r0, (byte) $$a.length, r9);
            r0 = com.facetec.sdk.jf.c(r6, r7, r8, 1530321999, false, (java.lang.String) r9[0], new java.lang.Class[]{r36});
         */
        /* JADX WARNING: Code restructure failed: missing block: B:133:0x1205, code lost:
            r0 = (java.lang.String) ((java.lang.reflect.Method) r0).invoke((java.lang.Object) null, r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:134:0x120e, code lost:
            throw null;
         */
        /* JADX WARNING: Removed duplicated region for block: B:254:0x29a4 A[Catch:{ all -> 0x0143 }] */
        /* JADX WARNING: Removed duplicated region for block: B:257:0x29ef  */
        /* JADX WARNING: Removed duplicated region for block: B:258:0x29f5  */
        /* JADX WARNING: Removed duplicated region for block: B:272:0x2f26  */
        /* JADX WARNING: Removed duplicated region for block: B:366:0x37c4  */
        /* JADX WARNING: Removed duplicated region for block: B:368:0x3828  */
        /* JADX WARNING: Removed duplicated region for block: B:402:0x32ee A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:94:0x0bf3  */
        /* JADX WARNING: Removed duplicated region for block: B:96:0x0c74  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object[] c(android.content.Context r73, int r74, int r75, int r76) {
            /*
                r0 = r74
                r1 = r76
                r5 = 18
                r6 = -1
                r12 = 9
                r16 = 23
                r17 = 17
                r2 = 16
                r18 = 13
                r8 = 0
                r3 = 1
                long r21 = android.os.SystemClock.currentThreadTimeMillis()
                r14 = 24
                r13 = 48
                r10 = 0
                java.lang.String r15 = ""
                r25 = 40597(0x9e95, float:5.6889E-41)
                r26 = 50654(0xc5de, float:7.0981E-41)
                int r11 = (r21 > r6 ? 1 : (r21 == r6 ? 0 : -1))
                int r11 = -r11
                r21 = r11 & 9
                r11 = r11 | r12
                int r11 = r21 + r11
                int r12 = android.graphics.Color.green(r8)
                int r12 = ~r12
                int r12 = 581 - r12
                char r12 = (char) r12
                int r22 = android.view.KeyEvent.getMaxKeyCode()
                int r9 = r22 >> 16
                int r9 = -r9
                r4 = r9 ^ 653(0x28d, float:9.15E-43)
                r9 = r9 & 653(0x28d, float:9.15E-43)
                int r9 = r9 << r3
                int r4 = r4 + r9
                java.lang.Object[] r9 = new java.lang.Object[r3]
                m(r11, r12, r4, r9)
                r4 = r9[r8]
                java.lang.String r4 = (java.lang.String) r4
                int r9 = android.view.View.resolveSize(r8, r8)
                int r9 = r9 + 27
                int r11 = android.text.TextUtils.indexOf(r15, r15, r8, r8)
                int r11 = -r11
                r12 = r11 | r25
                int r12 = r12 << r3
                r11 = r11 ^ r25
                int r12 = r12 - r11
                char r11 = (char) r12
                float r12 = android.media.AudioTrack.getMinVolume()
                int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
                java.lang.Object[] r6 = new java.lang.Object[r3]
                m(r9, r11, r12, r6)
                r6 = r6[r8]
                java.lang.String r6 = (java.lang.String) r6
                int r7 = android.text.TextUtils.getCapsMode(r15, r8, r8)
                int r7 = -r7
                int r7 = -r7
                int r7 = ~r7
                int r7 = 24 - r7
                int r9 = android.view.View.MeasureSpec.getMode(r8)
                int r9 = ~r9
                int r9 = 14592 - r9
                char r9 = (char) r9
                float r11 = android.graphics.PointF.length(r10, r10)
                int r11 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
                int r11 = -r11
                r12 = r11 | 27
                int r12 = r12 << r3
                r11 = r11 ^ 27
                int r12 = r12 - r11
                java.lang.Object[] r11 = new java.lang.Object[r3]
                m(r7, r9, r12, r11)
                r7 = r11[r8]
                java.lang.String r7 = (java.lang.String) r7
                int r9 = android.view.ViewConfiguration.getScrollBarSize()
                int r9 = r9 >> 8
                int r9 = -r9
                r11 = r9 ^ 18
                r9 = r9 & r5
                int r9 = r9 << r3
                int r11 = r11 + r9
                int r9 = android.text.TextUtils.lastIndexOf(r15, r13, r8)
                int r9 = -r9
                r12 = r9 & r26
                r9 = r9 | r26
                int r12 = r12 + r9
                char r9 = (char) r12
                int r12 = android.graphics.Color.rgb(r8, r8, r8)
                int r12 = -r12
                int r12 = -r12
                int r12 = ~r12
                r25 = 16777267(0x1000033, float:2.351003E-38)
                int r12 = r25 - r12
                java.lang.Object[] r10 = new java.lang.Object[r3]
                m(r11, r9, r12, r10)
                r9 = r10[r8]
                java.lang.String r9 = (java.lang.String) r9
                int r10 = android.text.TextUtils.getTrimmedLength(r15)
                int r10 = -r10
                r11 = r10 & 28
                r10 = r10 | 28
                int r11 = r11 + r10
                int r10 = android.os.Process.myPid()
                int r10 = r10 >> 22
                char r10 = (char) r10
                int r12 = android.view.ViewConfiguration.getJumpTapTimeout()
                int r12 = r12 >> r2
                int r12 = -r12
                int r12 = -r12
                int r12 = ~r12
                int r12 = 69 - r12
                java.lang.Object[] r14 = new java.lang.Object[r3]
                m(r11, r10, r12, r14)
                r10 = r14[r8]
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String[] r6 = new java.lang.String[]{r6, r7, r9, r10}
                r7 = 0
            L_0x00e8:
                java.lang.Class<java.lang.String> r11 = java.lang.String.class
                r12 = 4
                if (r7 >= r12) goto L_0x021d
                int r27 = f11675d
                int r5 = r27 + 77
                int r5 = r5 % 128
                f11676e = r5
                r5 = r6[r7]
                java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                r2[r8] = r5     // Catch:{ all -> 0x0143 }
                r5 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0143 }
                if (r5 != 0) goto L_0x0146
                int r5 = android.os.Process.myTid()     // Catch:{ all -> 0x0143 }
                int r5 = r5 >> 22
                int r27 = 23 - r5
                int r5 = android.os.Process.getGidForName(r15)     // Catch:{ all -> 0x0143 }
                int r5 = r5 + 24220
                char r5 = (char) r5     // Catch:{ all -> 0x0143 }
                long r28 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0143 }
                r30 = -1
                int r13 = (r28 > r30 ? 1 : (r28 == r30 ? 0 : -1))
                int r13 = r13 + 2018
                byte r12 = (byte) r8     // Catch:{ all -> 0x0143 }
                byte r10 = (byte) r12     // Catch:{ all -> 0x0143 }
                r22 = 3
                int r9 = r10 + 3
                byte r9 = (byte) r9     // Catch:{ all -> 0x0143 }
                java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                n(r12, r10, r9, r14)     // Catch:{ all -> 0x0143 }
                r9 = r14[r8]     // Catch:{ all -> 0x0143 }
                r32 = r9
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r9 = new java.lang.Class[r3]     // Catch:{ all -> 0x0143 }
                r9[r8] = r11     // Catch:{ all -> 0x0143 }
                r30 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r31 = 0
                r28 = r5
                r29 = r13
                r33 = r9
                java.lang.Object r5 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
                goto L_0x0146
            L_0x0143:
                r0 = move-exception
                goto L_0x3a1f
            L_0x0146:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0143 }
                r9 = 0
                java.lang.Object r2 = r5.invoke(r9, r2)     // Catch:{ all -> 0x0143 }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0143 }
                long r9 = r2.longValue()     // Catch:{ all -> 0x0143 }
                r2 = 733812673(0x2bbd17c1, float:1.3435851E-12)
                long r12 = (long) r2
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                r14 = r4
                long r3 = r2.freeMemory()
                int r2 = (int) r3
                r3 = 755(0x2f3, float:1.058E-42)
                long r3 = (long) r3
                long r3 = r3 * r12
                r5 = -753(0xfffffffffffffd0f, float:NaN)
                r28 = r6
                long r5 = (long) r5
                long r5 = r5 * r9
                long r5 = r5 + r3
                r3 = -754(0xfffffffffffffd0e, float:NaN)
                long r3 = (long) r3
                r37 = r14
                r36 = r15
                r8 = -1
                long r14 = (long) r8
                long r29 = r12 ^ r14
                long r31 = r29 | r9
                long r38 = r31 ^ r14
                long r1 = (long) r2
                long r40 = r29 | r1
                long r40 = r40 ^ r14
                long r38 = r38 | r40
                long r40 = r9 | r1
                long r40 = r40 ^ r14
                long r38 = r38 | r40
                long r38 = r38 * r3
                long r38 = r38 + r5
                long r5 = r31 | r1
                long r5 = r5 ^ r14
                long r1 = r1 ^ r14
                long r12 = r12 | r1
                long r8 = r12 | r9
                long r8 = r8 ^ r14
                long r5 = r5 | r8
                long r3 = r3 * r5
                long r3 = r3 + r38
                r5 = 754(0x2f2, float:1.057E-42)
                long r5 = (long) r5
                long r1 = r29 | r1
                long r5 = r5 * r1
                long r5 = r5 + r3
                r1 = -1031921301(0xffffffffc27e216b, float:-63.532635)
                long r1 = (long) r1
                long r5 = r5 + r1
                r1 = 32
                long r2 = r5 >> r1
                int r1 = (int) r2
                int r2 = android.os.Process.myUid()
                int r3 = ~r2
                r4 = -118381866(0xfffffffff8f1a2d6, float:-3.9207695E34)
                r4 = r4 | r3
                int r4 = ~r4
                r8 = 17040680(0x1040528, float:2.424827E-38)
                r4 = r4 | r8
                r9 = 1318844545(0x4e9bf881, float:1.30837722E9)
                r3 = r3 | r9
                int r3 = ~r3
                r3 = r3 | r4
                int r3 = r3 * 464
                r4 = 106161450(0x653e52a, float:3.9853052E-35)
                int r3 = r3 + r4
                r4 = -101341186(0xfffffffff9f5a7fe, float:-1.5944E35)
                r4 = r4 | r2
                int r4 = r4 * -464
                int r4 = r4 + r3
                r2 = r2 | r9
                int r2 = ~r2
                r2 = r2 | r8
                int r2 = r2 * 464
                int r2 = r2 + r4
                r1 = r1 & r2
                int r2 = (int) r5
                int r3 = android.os.Process.myTid()
                int r4 = ~r3
                r5 = -956868742(0xffffffffc6f7577a, float:-31659.738)
                r6 = r4 | r5
                int r6 = ~r6
                r8 = 402696196(0x1800a804, float:1.6628438E-24)
                r6 = r6 | r8
                r9 = 1034530213(0x3da9ada5, float:0.08285073)
                r10 = r9 | r3
                int r10 = ~r10
                r6 = r6 | r10
                int r6 = r6 * 717
                r10 = 1736078478(0x677a748e, float:1.1827417E24)
                int r6 = r6 + r10
                r4 = r4 | r9
                int r4 = ~r4
                r4 = r4 | r8
                r3 = r3 | r5
                int r3 = ~r3
                r3 = r3 | r4
                int r3 = r3 * 717
                int r3 = r3 + r6
                r2 = r2 & r3
                r1 = r1 | r2
                if (r1 == 0) goto L_0x0204
                int r7 = r7 + 190
                r1 = r0 ^ r7
                goto L_0x0222
            L_0x0204:
                r1 = 1
                r2 = r7 & 1
                r3 = r7 | 1
                int r7 = r2 + r3
                r1 = r76
                r6 = r28
                r15 = r36
                r4 = r37
                r2 = 16
                r3 = 1
                r5 = 18
                r8 = 0
                r13 = 48
                goto L_0x00e8
            L_0x021d:
                r37 = r4
                r36 = r15
                r1 = r0
            L_0x0222:
                if (r1 == r0) goto L_0x02a0
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r4 = new int[r2]
                r6 = 0
                r3[r6] = r4
                int[] r7 = new int[r2]
                r3[r2] = r7
                int[] r8 = new int[r2]
                r2 = 4
                r3[r2] = r8
                int[] r7 = (int[]) r7
                r7[r6] = r0
                int[] r4 = (int[]) r4
                r4[r6] = r1
                r1 = 0
                r2 = 2
                r3[r2] = r1
                r2 = 3
                r3[r2] = r1
                int r1 = ~r0
                r2 = -50432025(0xfffffffffcfe77e7, float:-1.05702025E37)
                r2 = r2 | r1
                int r2 = ~r2
                r4 = -880820449(0xffffffffcb7fbf1f, float:-1.6760607E7)
                r4 = r4 | r0
                int r4 = ~r4
                r2 = r2 | r4
                r4 = 932445694(0x3793fdfe, float:1.764204E-5)
                r4 = r4 | r0
                int r4 = ~r4
                r2 = r2 | r4
                int r2 = r2 * 765
                r4 = 1592691756(0x5eee8c2c, float:8.5945811E18)
                int r2 = r2 + r4
                r4 = -931252473(0xffffffffc87e3707, float:-260316.11)
                r6 = r4 | r1
                int r6 = ~r6
                r7 = 50432024(0x3018818, float:3.806592E-37)
                r6 = r6 | r7
                int r6 = r6 * 1530
                int r6 = r6 + r2
                r0 = r0 | r4
                int r0 = ~r0
                r2 = 932445694(0x3793fdfe, float:1.764204E-5)
                r1 = r1 | r2
                int r1 = ~r1
                r0 = r0 | r1
                r1 = 765(0x2fd, float:1.072E-42)
                r2 = -16
                int r0 = android.support.v4.media.session.h.z(r0, r1, r6, r2)
                int r0 = -r0
                int r0 = -r0
                r1 = r76
                r2 = r1 ^ r0
                r0 = r0 & r1
                r1 = 1
                int r0 = r0 << r1
                int r2 = r2 + r0
                int r0 = r2 << 13
                r1 = r2 & r0
                int r1 = ~r1
                r0 = r0 | r2
                r0 = r0 & r1
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int[] r8 = (int[]) r8
                r2 = 0
                r8[r2] = r0
                return r3
            L_0x02a0:
                r1 = r76
                r4 = r36
                r2 = 0
                r3 = 48
                int r6 = android.text.TextUtils.lastIndexOf(r4, r3, r2, r2)
                int r3 = -r6
                r6 = 11
                r7 = r3 | 11
                r5 = 1
                int r7 = r7 << r5
                r3 = r3 ^ r6
                int r7 = r7 - r3
                int r3 = android.text.TextUtils.indexOf(r4, r4, r2)
                int r3 = 17345 - r3
                char r3 = (char) r3
                int r6 = android.text.TextUtils.getOffsetBefore(r4, r2)
                int r6 = -r6
                r8 = r6 & 98
                r6 = r6 | 98
                int r8 = r8 + r6
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]
                m(r7, r3, r8, r6)
                r3 = r6[r2]
                java.lang.String r3 = (java.lang.String) r3
                int r2 = android.os.Process.myTid()
                int r2 = r2 >> 22
                int r2 = r2 + 13
                int r6 = android.view.KeyEvent.getMaxKeyCode()
                r7 = 16
                int r6 = r6 >> r7
                int r6 = -r6
                r7 = r6 & 25756(0x649c, float:3.6092E-41)
                r6 = r6 | 25756(0x649c, float:3.6092E-41)
                int r7 = r7 + r6
                char r6 = (char) r7
                r7 = 48
                int r8 = android.text.TextUtils.indexOf(r4, r7)
                int r7 = -r8
                int r7 = -r7
                r8 = r7 & 111(0x6f, float:1.56E-43)
                r7 = r7 | 111(0x6f, float:1.56E-43)
                int r8 = r8 + r7
                r5 = 1
                java.lang.Object[] r7 = new java.lang.Object[r5]
                m(r2, r6, r8, r7)
                r2 = 0
                r6 = r7[r2]
                java.lang.String r6 = (java.lang.String) r6
                int r2 = android.view.MotionEvent.axisFromString(r4)
                int r2 = ~r2
                r7 = 18
                int r2 = 18 - r2
                int r7 = android.view.ViewConfiguration.getLongPressTimeout()
                r8 = 16
                int r7 = r7 >> r8
                int r7 = -r7
                int r7 = -r7
                r9 = 41375(0xa19f, float:5.7979E-41)
                r10 = r7 ^ r9
                r7 = r7 & r9
                r5 = 1
                int r7 = r7 << r5
                int r10 = r10 + r7
                char r7 = (char) r10
                int r9 = android.view.ViewConfiguration.getPressedStateDuration()
                int r9 = r9 >> r8
                int r8 = -r9
                int r8 = -r8
                r9 = r8 | 123(0x7b, float:1.72E-43)
                int r9 = r9 << r5
                r8 = r8 ^ 123(0x7b, float:1.72E-43)
                int r9 = r9 - r8
                java.lang.Object[] r8 = new java.lang.Object[r5]
                m(r2, r7, r9, r8)
                r2 = 0
                r7 = r8[r2]
                java.lang.String r7 = (java.lang.String) r7
                java.lang.String[] r2 = new java.lang.String[]{r3, r6, r7}
                r3 = 0
            L_0x0335:
                r6 = 0
                r8 = 3
                if (r3 >= r8) goto L_0x0459
                int r8 = f11676e
                r9 = r8 | 75
                int r9 = r9 << r5
                r8 = r8 ^ 75
                int r9 = r9 - r8
                int r9 = r9 % 128
                f11675d = r9
                r8 = r2[r3]
                java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0143 }
                r10 = 0
                r9[r10] = r8     // Catch:{ all -> 0x0143 }
                r8 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0143 }
                if (r8 != 0) goto L_0x0390
                int r8 = android.widget.ExpandableListView.getPackedPositionChild(r6)     // Catch:{ all -> 0x0143 }
                int r27 = 22 - r8
                int r8 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0143 }
                r10 = 16
                int r8 = r8 >> r10
                int r8 = 24219 - r8
                char r8 = (char) r8     // Catch:{ all -> 0x0143 }
                int r12 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0143 }
                int r12 = r12 >> r10
                int r10 = 2019 - r12
                r12 = 0
                byte r13 = (byte) r12     // Catch:{ all -> 0x0143 }
                byte r14 = (byte) r13     // Catch:{ all -> 0x0143 }
                byte r15 = (byte) r14     // Catch:{ all -> 0x0143 }
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0143 }
                n(r13, r14, r15, r6)     // Catch:{ all -> 0x0143 }
                r6 = r6[r12]     // Catch:{ all -> 0x0143 }
                r32 = r6
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x0143 }
                r6[r12] = r11     // Catch:{ all -> 0x0143 }
                r30 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r31 = 0
                r28 = r8
                r29 = r10
                r33 = r6
                java.lang.Object r8 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
            L_0x0390:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0143 }
                r6 = 0
                java.lang.Object r7 = r8.invoke(r6, r9)     // Catch:{ all -> 0x0143 }
                java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0143 }
                long r6 = r7.longValue()     // Catch:{ all -> 0x0143 }
                r8 = 414438194(0x18b3d332, float:4.648367E-24)
                long r8 = (long) r8
                r10 = -55
                long r12 = (long) r10
                long r14 = r12 * r8
                long r12 = r12 * r6
                long r12 = r12 + r14
                r10 = 56
                long r14 = (long) r10
                r28 = r6
                long r5 = (long) r0
                long r30 = r8 | r5
                r36 = r11
                r7 = -1
                long r10 = (long) r7
                long r30 = r30 ^ r10
                long r30 = r28 | r30
                long r30 = r30 * r14
                long r30 = r30 + r12
                r7 = -56
                long r12 = (long) r7
                long r32 = r8 | r28
                long r32 = r32 ^ r10
                long r12 = r12 * r32
                long r12 = r12 + r30
                long r5 = r5 ^ r10
                long r5 = r5 | r28
                long r5 = r5 ^ r10
                long r5 = r5 | r8
                long r14 = r14 * r5
                long r14 = r14 + r12
                r5 = -1158490834(0xffffffffbaf2d52e, float:-0.0018526667)
                long r5 = (long) r5
                long r14 = r14 + r5
                r5 = 32
                long r6 = r14 >> r5
                int r5 = (int) r6
                int r6 = ~r0
                r7 = -1455579218(0xffffffffa93d9fae, float:-4.210493E-14)
                r7 = r7 | r6
                int r7 = r7 * -490
                r8 = 191031386(0xb62e85a, float:4.370082E-32)
                int r7 = r7 + r8
                r8 = -2126705754(0xffffffff813d0ba6, float:-3.4722175E-38)
                r8 = r8 | r0
                int r8 = ~r8
                r9 = 671126536(0x28009408, float:7.1375265E-15)
                r8 = r8 | r9
                r9 = 490(0x1ea, float:6.87E-43)
                r10 = -1457538804(0xffffffffa91fb90c, float:-3.5465595E-14)
                int r7 = android.support.v4.media.session.h.k(r8, r9, r7, r10)
                r5 = r5 & r7
                int r7 = (int) r14
                r8 = 364206610(0x15b55a12, float:7.3247424E-26)
                r8 = r8 | r6
                int r8 = ~r8
                r9 = -2147483583(0xffffffff80000041, float:-9.1E-44)
                r8 = r8 | r9
                int r8 = r8 * -1188
                r10 = -927339965(0xffffffffc8b9ea43, float:-380754.1)
                int r8 = r8 + r10
                r10 = -364206611(0xffffffffea4aa5ed, float:-6.1246644E25)
                r11 = r10 | r0
                int r11 = ~r11
                r9 = r9 | r11
                r11 = -1801433021(0xffffffff94a05043, float:-1.6187529E-26)
                r11 = r11 | r6
                int r11 = ~r11
                r9 = r9 | r11
                int r9 = r9 * 594
                int r9 = r9 + r8
                r8 = r10 | r6
                int r8 = ~r8
                r10 = 18156048(0x1150a10, float:2.7374197E-38)
                r8 = r8 | r10
                r8 = r8 | r11
                int r8 = r8 * 594
                int r8 = r8 + r9
                r7 = r7 & r8
                r8 = r5 ^ r7
                r5 = r5 & r7
                r5 = r5 | r8
                if (r5 == 0) goto L_0x0444
                int r2 = f11675d
                int r2 = r2 + 61
                int r5 = r2 % 128
                f11676e = r5
                r5 = 2
                int r2 = r2 % r5
                if (r2 != 0) goto L_0x043d
                int r3 = r3 / 7342
                int r2 = ~r3
                r2 = r2 & r0
                r3 = r3 & r6
                r2 = r2 | r3
                goto L_0x045c
            L_0x043d:
                r2 = r3 & 270(0x10e, float:3.78E-43)
                r3 = r3 | 270(0x10e, float:3.78E-43)
                int r2 = r2 + r3
                r2 = r2 ^ r0
                goto L_0x045c
            L_0x0444:
                r5 = r3 | -112(0xffffffffffffff90, float:NaN)
                r6 = 1
                int r5 = r5 << r6
                r3 = r3 ^ -112(0xffffffffffffff90, float:NaN)
                int r3 = r5 - r3
                r5 = r3 | 113(0x71, float:1.58E-43)
                int r7 = r5 << 1
                r3 = r3 ^ 113(0x71, float:1.58E-43)
                int r3 = r7 - r3
                r11 = r36
                r5 = 1
                goto L_0x0335
            L_0x0459:
                r36 = r11
                r2 = r0
            L_0x045c:
                if (r2 == r0) goto L_0x04d0
                r3 = 5
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r3 = 1
                int[] r6 = new int[r3]
                r7 = 0
                r4[r7] = r6
                int[] r8 = new int[r3]
                r4[r3] = r8
                int[] r9 = new int[r3]
                r3 = 4
                r4[r3] = r9
                int[] r8 = (int[]) r8
                r8[r7] = r0
                int[] r6 = (int[]) r6
                r6[r7] = r2
                r2 = 0
                r3 = 2
                r4[r3] = r2
                r3 = 3
                r4[r3] = r2
                int r2 = ~r0
                r3 = -74473795(0xfffffffffb8f9ebd, float:-1.4914361E36)
                r3 = r3 | r2
                int r3 = ~r3
                r6 = -327261746(0xffffffffec7e61ce, float:-1.2301161E27)
                r6 = r6 | r0
                int r6 = ~r6
                r3 = r3 | r6
                int r3 = r3 * 520
                r6 = -834933399(0xffffffffce3bed69, float:-7.8822458E8)
                int r3 = r3 + r6
                r6 = 327261745(0x13819e31, float:3.2720167E-27)
                r6 = r6 | r2
                int r6 = ~r6
                r7 = 376500547(0x1670f143, float:1.9463174E-25)
                r0 = r0 | r7
                int r0 = ~r0
                r6 = r6 | r0
                int r6 = r6 * -1040
                int r6 = r6 + r3
                r3 = -376500548(0xffffffffe98f0ebc, float:-2.1618247E25)
                r2 = r2 | r3
                int r2 = ~r2
                r3 = -401735540(0xffffffffe80e008c, float:-2.6823445E24)
                r2 = r2 | r3
                r0 = r0 | r2
                r2 = 520(0x208, float:7.29E-43)
                r3 = -16
                int r0 = android.support.v4.media.session.h.z(r0, r2, r6, r3)
                int r0 = -r0
                int r0 = -r0
                int r0 = ~r0
                int r0 = r1 - r0
                r1 = 1
                int r0 = r0 - r1
                int r1 = r0 << 13
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int r1 = r0 >>> 17
                r0 = r0 ^ r1
                r1 = 5
                int r1 = r0 << 5
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int[] r9 = (int[]) r9
                r1 = 0
                r9[r1] = r0
                return r4
            L_0x04d0:
                r2 = -765271583(0xffffffffd262e1e1, float:-2.43613057E11)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0143 }
                if (r2 != 0) goto L_0x0509
                int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0143 }
                r3 = 16
                int r2 = r2 >> r3
                int r6 = r2 + 23
                int r2 = android.os.Process.getGidForName(r4)     // Catch:{ all -> 0x0143 }
                r3 = 1
                int r2 = r2 + r3
                char r7 = (char) r2     // Catch:{ all -> 0x0143 }
                int r2 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x0143 }
                int r8 = 1900 - r2
                r2 = 0
                byte r9 = (byte) r2     // Catch:{ all -> 0x0143 }
                byte r10 = (byte) r9     // Catch:{ all -> 0x0143 }
                int r5 = r10 + 1
                byte r11 = (byte) r5     // Catch:{ all -> 0x0143 }
                java.lang.Object[] r12 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                n(r9, r10, r11, r12)     // Catch:{ all -> 0x0143 }
                r3 = r12[r2]     // Catch:{ all -> 0x0143 }
                r11 = r3
                java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r12 = new java.lang.Class[r2]     // Catch:{ all -> 0x0143 }
                r9 = 49915343(0x2f9a5cf, float:3.6682431E-37)
                r10 = 0
                java.lang.Object r2 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0143 }
            L_0x0509:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0143 }
                r3 = 0
                java.lang.Object r2 = r2.invoke(r3, r3)     // Catch:{ all -> 0x0143 }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0143 }
                long r2 = r2.longValue()     // Catch:{ all -> 0x0143 }
                r6 = 160347985(0x98eb751, float:3.4357646E-33)
                long r6 = (long) r6
                int r8 = android.os.Process.myTid()
                r9 = -743(0xfffffffffffffd19, float:NaN)
                long r9 = (long) r9
                long r11 = r9 * r6
                long r9 = r9 * r2
                long r9 = r9 + r11
                r11 = -744(0xfffffffffffffd18, float:NaN)
                long r11 = (long) r11
                long r13 = r6 | r2
                r28 = r6
                r15 = -1
                long r5 = (long) r15
                long r30 = r13 ^ r5
                long r7 = (long) r8
                long r32 = r28 | r7
                long r32 = r32 ^ r5
                long r30 = r30 | r32
                long r32 = r2 | r7
                long r32 = r32 ^ r5
                long r30 = r30 | r32
                long r11 = r11 * r30
                long r11 = r11 + r9
                r9 = 744(0x2e8, float:1.043E-42)
                long r9 = (long) r9
                long r30 = r7 ^ r5
                long r28 = r28 ^ r5
                long r2 = r2 ^ r5
                long r2 = r28 | r2
                long r2 = r2 ^ r5
                long r2 = r30 | r2
                long r2 = r2 * r9
                long r2 = r2 + r11
                long r7 = r7 | r13
                long r9 = r9 * r7
                long r9 = r9 + r2
                r2 = 211661603(0xc9db323, float:2.4297494E-31)
                long r2 = (long) r2
                long r9 = r9 + r2
                r2 = 32
                long r7 = r9 >> r2
                int r2 = (int) r7
                int r3 = android.support.v4.media.session.h.h()
                r7 = -537018633(0xffffffffdffdbef7, float:-3.6568646E19)
                r7 = r7 | r3
                int r7 = ~r7
                r8 = 83891328(0x5001480, float:6.022296E-36)
                r8 = r8 | r7
                int r8 = r8 * -476
                r11 = 496994506(0x1d9f88ca, float:4.2228386E-21)
                int r8 = r8 + r11
                int r7 = r7 * 952
                int r7 = r7 + r8
                int r3 = ~r3
                r8 = -537018633(0xffffffffdffdbef7, float:-3.6568646E19)
                r3 = r3 | r8
                int r3 = ~r3
                int r3 = r3 * 476
                int r3 = r3 + r7
                r2 = r2 & r3
                int r3 = (int) r9
                int r7 = java.lang.Thread.activeCount()
                r8 = 731795193(0x2b9e4ef9, float:1.1248495E-12)
                r8 = r8 | r7
                int r8 = ~r8
                r9 = -705431217(0xffffffffd5f3f94f, float:-3.35315122E13)
                r9 = r9 | r7
                int r9 = ~r9
                r8 = r8 | r9
                int r8 = r8 * 69
                r9 = 219086504(0xd0efea8, float:4.406366E-31)
                int r8 = r8 + r9
                r9 = 706610937(0x2a1e06f9, float:1.4035638E-13)
                r9 = r9 | r7
                int r9 = ~r9
                r10 = 25184256(0x1804800, float:4.712309E-38)
                r9 = r9 | r10
                r10 = -730615473(0xffffffffd473b14f, float:-4.18660719E12)
                r7 = r7 | r10
                int r7 = ~r7
                r7 = r7 | r9
                r9 = -69
                r10 = 81400749(0x4da13ad, float:5.1269623E-36)
                int r7 = android.support.v4.media.session.h.k(r7, r9, r8, r10)
                r3 = r3 & r7
                r7 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r7
                if (r2 == 0) goto L_0x0617
                int r3 = f11675d
                r7 = r3 | 59
                r8 = 1
                int r7 = r7 << r8
                r3 = r3 ^ 59
                int r7 = r7 - r3
                int r7 = r7 % 128
                f11676e = r7
                r3 = r2 ^ -1
                int r2 = r2 << r8
                int r3 = r3 + r2
                int r2 = r3 * 881
                r8 = 176200(0x2b048, float:2.46909E-40)
                r9 = r2 & r8
                r2 = r2 | r8
                int r9 = r9 + r2
                int r2 = ~r3
                r8 = r2 ^ -201(0xffffffffffffff37, float:NaN)
                r10 = r2 & -201(0xffffffffffffff37, float:NaN)
                r8 = r8 | r10
                int r8 = ~r8
                r10 = r2 ^ r0
                r2 = r2 & r0
                r2 = r2 | r10
                int r2 = ~r2
                r10 = r8 ^ r2
                r2 = r2 & r8
                r2 = r2 | r10
                r8 = -201(0xffffffffffffff37, float:NaN)
                r10 = r8 ^ r0
                r8 = r8 & r0
                r8 = r8 | r10
                int r8 = ~r8
                r2 = r2 | r8
                int r2 = r2 * -880
                int r2 = -r2
                int r2 = -r2
                r8 = r9 ^ r2
                r2 = r2 & r9
                r7 = 1
                int r2 = r2 << r7
                int r8 = r8 + r2
                int r2 = ~r3
                int r9 = ~r0
                r10 = r2 ^ r9
                r2 = r2 & r9
                r2 = r2 | r10
                int r2 = ~r2
                r9 = r2 ^ 200(0xc8, float:2.8E-43)
                r2 = r2 & 200(0xc8, float:2.8E-43)
                r2 = r2 | r9
                r9 = r3 ^ r0
                r3 = r3 & r0
                r3 = r3 | r9
                int r9 = ~r3
                r2 = r2 | r9
                int r2 = r2 * -880
                r9 = r8 & r2
                r2 = r2 | r8
                int r9 = r9 + r2
                int r2 = ~r3
                int r2 = r2 * 880
                r3 = r9 ^ r2
                r2 = r2 & r9
                r7 = 1
                int r2 = r2 << r7
                int r3 = r3 + r2
                int r2 = ~r3
                r2 = r2 & r0
                int r8 = ~r0
                r3 = r3 & r8
                r2 = r2 | r3
                goto L_0x0619
            L_0x0617:
                r7 = 1
                r2 = r0
            L_0x0619:
                if (r2 == r0) goto L_0x0687
                r3 = 5
                java.lang.Object[] r4 = new java.lang.Object[r3]
                int[] r3 = new int[r7]
                r5 = 0
                r4[r5] = r3
                int[] r6 = new int[r7]
                r4[r7] = r6
                int[] r7 = new int[r7]
                r8 = 4
                r4[r8] = r7
                int[] r6 = (int[]) r6
                r6[r5] = r0
                int[] r3 = (int[]) r3
                r3[r5] = r2
                r0 = 0
                r2 = 2
                r4[r2] = r0
                r2 = 3
                r4[r2] = r0
                r0 = 1960817120(0x74dfb1e0, float:1.4178344E32)
                int r0 = android.support.v4.media.session.h.i(r0)
                int r2 = ~r0
                r3 = 437770587(0x1a17d95b, float:3.1401646E-23)
                r5 = r3 | r2
                int r5 = ~r5
                int r5 = r5 * 979
                r6 = -829263172(0xffffffffce9272bc, float:-1.22849638E9)
                int r5 = r5 + r6
                r6 = 487009389(0x1d072c6d, float:1.7890069E-21)
                r7 = r0 | r6
                int r7 = r7 * -979
                int r7 = r7 + r5
                r0 = r0 | r3
                int r0 = ~r0
                r2 = r2 | r6
                int r2 = ~r2
                r0 = r0 | r2
                r2 = 979(0x3d3, float:1.372E-42)
                r3 = -16
                int r0 = android.support.v4.media.session.h.z(r0, r2, r7, r3)
                r2 = r1 & r0
                r0 = r0 | r1
                int r2 = r2 + r0
                int r0 = r2 << 13
                int r1 = ~r0
                r1 = r1 & r2
                int r2 = ~r2
                r0 = r0 & r2
                r0 = r0 | r1
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 4
                r1 = r4[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r4
            L_0x0687:
                int r3 = android.view.MotionEvent.axisFromString(r4)
                int r7 = com.facetec.sdk.fy.c()
                int r8 = r3 * 677
                int r8 = r8 + -14175
                r9 = r3 ^ r7
                r10 = r3 & r7
                r9 = r9 | r10
                r10 = -22
                r9 = r9 | r10
                int r9 = r9 * -676
                r11 = r8 | r9
                r2 = 1
                int r11 = r11 << r2
                r8 = r8 ^ r9
                int r11 = r11 - r8
                r8 = r10 ^ r3
                r9 = r10 & r3
                r8 = r8 | r9
                int r8 = ~r8
                int r9 = ~r7
                r12 = r9 ^ r3
                r13 = r9 & r3
                r12 = r12 | r13
                int r12 = ~r12
                r13 = r8 ^ r12
                r8 = r8 & r12
                r8 = r8 | r13
                int r8 = r8 * 676
                int r8 = -r8
                int r8 = -r8
                int r8 = ~r8
                int r11 = r11 - r8
                r2 = 1
                int r11 = r11 - r2
                int r8 = ~r3
                r8 = r8 | -22
                int r8 = ~r8
                r12 = r10 ^ r9
                r9 = r9 & r10
                r9 = r9 | r12
                int r9 = ~r9
                r8 = r8 | r9
                r9 = r3 ^ 21
                r3 = r3 & 21
                r3 = r3 | r9
                r3 = r3 | r7
                int r3 = ~r3
                r3 = r3 | r8
                int r3 = r3 * 676
                r7 = r11 & r3
                r3 = r3 | r11
                int r7 = r7 + r3
                r3 = 0
                int r8 = android.view.View.getDefaultSize(r3, r3)
                int r8 = -r8
                int r8 = ~r8
                r9 = 64252(0xfafc, float:9.0036E-41)
                int r9 = r9 - r8
                char r8 = (char) r9
                int r9 = android.view.View.resolveSizeAndState(r3, r3, r3)
                r10 = r9 & 141(0x8d, float:1.98E-43)
                r9 = r9 | 141(0x8d, float:1.98E-43)
                int r10 = r10 + r9
                r2 = 1
                java.lang.Object[] r9 = new java.lang.Object[r2]
                m(r7, r8, r10, r9)
                r7 = r9[r3]
                java.lang.String r7 = (java.lang.String) r7
                int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
                r8 = 16
                int r3 = r3 >> r8
                int r3 = -r3
                int r8 = r3 * 765
                r9 = r8 | -9162(0xffffffffffffdc36, float:NaN)
                int r9 = r9 << r2
                r8 = r8 ^ -9162(0xffffffffffffdc36, float:NaN)
                int r9 = r9 - r8
                int r8 = ~r0
                r10 = r8 | r3
                int r10 = ~r10
                r11 = 6
                r12 = r10 ^ 6
                r10 = r10 & r11
                r10 = r10 | r12
                int r10 = r10 * 764
                int r10 = -r10
                int r10 = -r10
                r12 = r9 ^ r10
                r9 = r9 & r10
                r2 = 1
                int r9 = r9 << r2
                int r12 = r12 + r9
                int r9 = ~r3
                r10 = r9 ^ 6
                r13 = r9 & 6
                r10 = r10 | r13
                int r10 = ~r10
                int r13 = ~r0
                r14 = r13 ^ 6
                r15 = r13 & 6
                r14 = r14 | r15
                int r14 = ~r14
                r15 = r10 ^ r14
                r10 = r10 & r14
                r10 = r10 | r15
                int r10 = r10 * -1528
                int r10 = r10 + r12
                r12 = r9 ^ 6
                r9 = r9 & r11
                r9 = r9 | r12
                int r9 = ~r9
                r11 = -7
                r11 = r11 | r3
                int r11 = ~r11
                r12 = r9 ^ r11
                r9 = r9 & r11
                r9 = r9 | r12
                r3 = r3 | r8
                int r3 = ~r3
                r11 = r9 ^ r3
                r3 = r3 & r9
                r3 = r3 | r11
                int r3 = r3 * 764
                int r3 = -r3
                int r3 = -r3
                r9 = r10 | r3
                r2 = 1
                int r9 = r9 << r2
                r3 = r3 ^ r10
                int r9 = r9 - r3
                r3 = 0
                int r10 = android.view.View.MeasureSpec.getSize(r3)
                int r3 = 24212 - r10
                char r3 = (char) r3
                long r10 = android.os.SystemClock.currentThreadTimeMillis()
                r14 = -1
                int r12 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
                int r10 = -r12
                int r10 = -r10
                r11 = r10 & 160(0xa0, float:2.24E-43)
                r10 = r10 | 160(0xa0, float:2.24E-43)
                int r11 = r11 + r10
                r2 = 1
                java.lang.Object[] r10 = new java.lang.Object[r2]
                m(r9, r3, r11, r10)
                r3 = 0
                r9 = r10[r3]
                java.lang.String r9 = (java.lang.String) r9
                r10 = 2
                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0143 }
                r11[r2] = r9     // Catch:{ all -> 0x0143 }
                r11[r3] = r7     // Catch:{ all -> 0x0143 }
                r7 = -1088402540(0xffffffffbf204b94, float:-0.62615323)
                java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0143 }
                if (r7 != 0) goto L_0x07bc
                double r9 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r3)     // Catch:{ all -> 0x0143 }
                r14 = 0
                int r7 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
                r9 = 24
                int r27 = 24 - r7
                int r7 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x0143 }
                char r7 = (char) r7     // Catch:{ all -> 0x0143 }
                float r9 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0143 }
                r10 = 0
                int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                int r9 = r9 + 1274
                byte r10 = (byte) r3     // Catch:{ all -> 0x0143 }
                byte r12 = (byte) r10     // Catch:{ all -> 0x0143 }
                byte[] r14 = $$a     // Catch:{ all -> 0x0143 }
                int r14 = r14.length     // Catch:{ all -> 0x0143 }
                byte r14 = (byte) r14     // Catch:{ all -> 0x0143 }
                r2 = 1
                java.lang.Object[] r15 = new java.lang.Object[r2]     // Catch:{ all -> 0x0143 }
                n(r10, r12, r14, r15)     // Catch:{ all -> 0x0143 }
                r10 = r15[r3]     // Catch:{ all -> 0x0143 }
                r32 = r10
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                r10 = 2
                java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x0143 }
                r12[r3] = r36     // Catch:{ all -> 0x0143 }
                r2 = 1
                r12[r2] = r36     // Catch:{ all -> 0x0143 }
                r30 = 1874530234(0x6fbb0fba, float:1.1578542E29)
                r31 = 0
                r28 = r7
                r29 = r9
                r33 = r12
                java.lang.Object r7 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
            L_0x07bc:
                java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0143 }
                r3 = 0
                java.lang.Object r7 = r7.invoke(r3, r11)     // Catch:{ all -> 0x0143 }
                java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0143 }
                long r9 = r7.longValue()     // Catch:{ all -> 0x0143 }
                r3 = 889800116(0x350945b4, float:5.113791E-7)
                long r11 = (long) r3
                r3 = 1816609160(0x6c474188, float:9.635428E26)
                int r3 = android.support.v4.media.session.h.i(r3)
                r7 = -661(0xfffffffffffffd6b, float:NaN)
                long r14 = (long) r7
                long r27 = r14 * r11
                long r14 = r14 * r9
                long r14 = r14 + r27
                r7 = 1324(0x52c, float:1.855E-42)
                r40 = r8
                long r7 = (long) r7
                long r2 = (long) r3
                long r28 = r2 ^ r5
                long r30 = r11 ^ r5
                long r32 = r9 ^ r5
                long r41 = r30 | r32
                long r41 = r41 ^ r5
                long r28 = r28 | r41
                long r7 = r7 * r28
                long r7 = r7 + r14
                r14 = -1324(0xfffffffffffffad4, float:NaN)
                long r14 = (long) r14
                long r28 = r11 | r2
                long r28 = r28 ^ r5
                long r2 = r2 | r9
                long r2 = r2 ^ r5
                long r2 = r28 | r2
                long r14 = r14 * r2
                long r14 = r14 + r7
                r2 = 662(0x296, float:9.28E-43)
                long r2 = (long) r2
                long r7 = r30 | r9
                long r7 = r7 ^ r5
                long r9 = r32 | r11
                long r9 = r9 ^ r5
                long r7 = r7 | r9
                long r2 = r2 * r7
                long r2 = r2 + r14
                r7 = -2058538875(0xffffffff854d3085, float:-9.647965E-36)
                long r7 = (long) r7
                long r2 = r2 + r7
                r7 = 32
                long r8 = r2 >> r7
                int r7 = (int) r8
                java.lang.Thread r8 = java.lang.Thread.currentThread()
                int r8 = r8.getPriority()
                int r9 = ~r8
                r10 = 189200544(0xb46f8a0, float:3.8320458E-32)
                r10 = r10 | r9
                int r10 = ~r10
                r11 = -1626426956(0xffffffff9f0eb1b4, float:-3.0216662E-20)
                r11 = r11 | r8
                int r11 = ~r11
                r10 = r10 | r11
                int r10 = r10 * 1900
                r11 = 1871737038(0x6f9070ce, float:8.940443E28)
                int r10 = r10 + r11
                r11 = 1626426955(0x60f14e4b, float:1.3910334E20)
                r12 = r9 | r11
                int r12 = ~r12
                r14 = -189200545(0xfffffffff4b9075f, float:-1.1727593E32)
                r15 = r14 | r8
                int r15 = ~r15
                r12 = r12 | r15
                int r12 = r12 * -950
                int r12 = r12 + r10
                r9 = r9 | r14
                int r9 = ~r9
                r8 = r8 | r11
                int r8 = ~r8
                r8 = r8 | r9
                int r8 = r8 * 950
                int r8 = r8 + r12
                r7 = r7 & r8
                int r3 = (int) r2
                int r2 = android.support.v4.media.session.h.h()
                r8 = 189473758(0xb4b23de, float:3.912336E-32)
                r8 = r8 | r2
                int r8 = ~r8
                r9 = -1264530400(0xffffffffb4a0cc20, float:-2.9950843E-7)
                r8 = r8 | r9
                int r8 = r8 * 576
                r9 = 1771465493(0x69966b15, float:2.273057E25)
                int r8 = r8 + r9
                int r2 = ~r2
                r9 = -1075056642(0xffffffffbfebeffe, float:-1.8432615)
                r2 = r2 | r9
                int r2 = ~r2
                r9 = 16777748(0x1000214, float:2.3511378E-38)
                r2 = r2 | r9
                r9 = 576(0x240, float:8.07E-43)
                r10 = 1774929920(0x69cb4800, float:3.0718994E25)
                int r2 = android.support.v4.media.session.h.k(r2, r9, r8, r10)
                r2 = r2 & r3
                r3 = r7 ^ r2
                r2 = r2 & r7
                r2 = r2 | r3
                if (r2 == 0) goto L_0x087f
                r2 = r0 & 262(0x106, float:3.67E-43)
                int r2 = ~r2
                r3 = r0 | 262(0x106, float:3.67E-43)
                r2 = r2 & r3
                goto L_0x0880
            L_0x087f:
                r2 = r0
            L_0x0880:
                if (r2 == r0) goto L_0x0924
                r3 = 5
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r3 = 1
                int[] r6 = new int[r3]
                r7 = 0
                r4[r7] = r6
                int[] r8 = new int[r3]
                r4[r3] = r8
                int[] r9 = new int[r3]
                r3 = 4
                r4[r3] = r9
                int[] r8 = (int[]) r8
                r8[r7] = r0
                int[] r6 = (int[]) r6
                r6[r7] = r2
                r2 = 0
                r3 = 2
                r4[r3] = r2
                r3 = 3
                r4[r3] = r2
                r2 = -606948881(0xffffffffdbd2b1ef, float:-1.1861077E17)
                r2 = r2 | r0
                int r2 = ~r2
                r3 = 539838992(0x202d4a10, float:1.4678175E-19)
                r2 = r2 | r3
                int r2 = r2 * -283
                r3 = -1795149119(0xffffffff950032c1, float:-2.5889432E-26)
                int r2 = r2 + r3
                r3 = -67109889(0xfffffffffbfffbff, float:-2.6582936E36)
                r0 = r0 | r3
                int r0 = ~r0
                int r0 = r0 * 283
                int r0 = r0 + r2
                int r2 = com.facetec.sdk.gd.AnonymousClass22.a()
                int r3 = r0 * -1917
                int r3 = r3 + 15360
                int r0 = ~r0
                int r6 = ~r2
                r7 = r0 ^ r6
                r6 = r6 & r0
                r6 = r6 | r7
                int r6 = ~r6
                r7 = 16
                r8 = r2 ^ 16
                r9 = r2 & 16
                r7 = r8 | r9
                int r7 = ~r7
                r8 = r6 ^ r7
                r6 = r6 & r7
                r6 = r6 | r8
                int r6 = r6 * 959
                int r6 = ~r6
                int r3 = r3 - r6
                r5 = 1
                int r3 = r3 - r5
                int r6 = r0 * -959
                int r6 = -r6
                int r6 = -r6
                r7 = r3 & r6
                r3 = r3 | r6
                int r7 = r7 + r3
                r3 = r0 ^ r2
                r0 = r0 & r2
                r0 = r0 | r3
                int r0 = ~r0
                int r2 = ~r2
                r3 = 16
                r6 = r2 ^ 16
                r2 = r2 & r3
                r2 = r2 | r6
                int r2 = ~r2
                r3 = r0 ^ r2
                r0 = r0 & r2
                r0 = r0 | r3
                int r0 = r0 * 959
                int r0 = -r0
                int r0 = -r0
                r2 = r7 ^ r0
                r0 = r0 & r7
                r3 = 1
                int r0 = r0 << r3
                int r2 = r2 + r0
                int r0 = -r2
                int r0 = -r0
                int r0 = ~r0
                int r0 = r1 - r0
                int r0 = r0 - r3
                int r1 = r0 << 13
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 4
                r1 = r4[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r4
            L_0x0924:
                r2 = 0
                int r7 = android.view.Gravity.getAbsoluteGravity(r2, r2)
                int r7 = r7 + 31
                int r8 = android.text.TextUtils.getOffsetBefore(r4, r2)
                char r8 = (char) r8
                int r9 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r9 = (byte) r9
                int r9 = r9 + 168
                r3 = 1
                java.lang.Object[] r10 = new java.lang.Object[r3]
                m(r7, r8, r9, r10)
                r7 = r10[r2]
                java.lang.String r7 = (java.lang.String) r7
                int r8 = android.view.ViewConfiguration.getScrollBarSize()
                int r8 = r8 >> 8
                int r8 = r8 + 23
                int r9 = android.graphics.drawable.Drawable.resolveOpacity(r2, r2)
                char r2 = (char) r9
                int r9 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r10 = 16
                int r9 = r9 >> r10
                int r9 = -r9
                r10 = r9 & 198(0xc6, float:2.77E-43)
                r9 = r9 | 198(0xc6, float:2.77E-43)
                int r10 = r10 + r9
                r3 = 1
                java.lang.Object[] r9 = new java.lang.Object[r3]
                m(r8, r2, r10, r9)
                r2 = 0
                r8 = r9[r2]
                java.lang.String r8 = (java.lang.String) r8
                int r9 = android.text.TextUtils.indexOf(r4, r4, r2, r2)
                int r9 = r9 + 28
                int r10 = android.view.KeyEvent.getDeadChar(r2, r2)
                int r10 = -r10
                r11 = 37023(0x909f, float:5.188E-41)
                r12 = r10 | r11
                int r12 = r12 << r3
                r10 = r10 ^ r11
                int r12 = r12 - r10
                char r10 = (char) r12
                int r11 = android.view.View.getDefaultSize(r2, r2)
                int r11 = 221 - r11
                java.lang.Object[] r12 = new java.lang.Object[r3]
                m(r9, r10, r11, r12)
                r9 = r12[r2]
                java.lang.String r9 = (java.lang.String) r9
                int r10 = android.graphics.Color.argb(r2, r2, r2, r2)
                int r10 = -r10
                r11 = 14
                r12 = r10 & 14
                r10 = r10 | r11
                int r12 = r12 + r10
                int r10 = android.view.View.combineMeasuredStates(r2, r2)
                char r10 = (char) r10
                int r11 = android.text.TextUtils.indexOf(r4, r4)
                int r11 = -r11
                int r11 = -r11
                int r11 = ~r11
                int r11 = 248 - r11
                r3 = 1
                java.lang.Object[] r14 = new java.lang.Object[r3]
                m(r12, r10, r11, r14)
                r10 = r14[r2]
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String[] r7 = new java.lang.String[]{r7, r8, r9, r10}
                r8 = 0
            L_0x09b1:
                r9 = 4
                if (r8 >= r9) goto L_0x0ac9
                r9 = r7[r8]
                java.lang.Object[] r10 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                r10[r2] = r9     // Catch:{ all -> 0x0143 }
                r9 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r9 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0143 }
                if (r9 != 0) goto L_0x0a02
                int r9 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0143 }
                r11 = 16
                int r9 = r9 >> r11
                int r27 = 23 - r9
                int r9 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ all -> 0x0143 }
                int r9 = 24219 - r9
                char r9 = (char) r9     // Catch:{ all -> 0x0143 }
                float r11 = android.util.TypedValue.complexToFloat(r2)     // Catch:{ all -> 0x0143 }
                r12 = 0
                int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
                int r11 = r11 + 2019
                byte r12 = (byte) r2     // Catch:{ all -> 0x0143 }
                byte r14 = (byte) r12     // Catch:{ all -> 0x0143 }
                r15 = 2
                int r3 = r14 + 2
                byte r3 = (byte) r3     // Catch:{ all -> 0x0143 }
                r15 = 1
                java.lang.Object[] r2 = new java.lang.Object[r15]     // Catch:{ all -> 0x0143 }
                n(r12, r14, r3, r2)     // Catch:{ all -> 0x0143 }
                r3 = 0
                r2 = r2[r3]     // Catch:{ all -> 0x0143 }
                r32 = r2
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r2 = new java.lang.Class[r15]     // Catch:{ all -> 0x0143 }
                r2[r3] = r36     // Catch:{ all -> 0x0143 }
                r30 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r31 = 0
                r28 = r9
                r29 = r11
                r33 = r2
                java.lang.Object r9 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
            L_0x0a02:
                java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0143 }
                r2 = 0
                java.lang.Object r3 = r9.invoke(r2, r10)     // Catch:{ all -> 0x0143 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0143 }
                long r2 = r3.longValue()     // Catch:{ all -> 0x0143 }
                r9 = -94433430(0xfffffffffa5f0f6a, float:-2.895487E35)
                long r9 = (long) r9
                long r14 = android.os.SystemClock.elapsedRealtime()
                int r11 = (int) r14
                r14 = -574(0xfffffffffffffdc2, float:NaN)
                long r14 = (long) r14
                long r27 = r14 * r9
                long r14 = r14 * r2
                long r14 = r14 + r27
                r12 = 1150(0x47e, float:1.611E-42)
                r41 = r13
                long r12 = (long) r12
                long r28 = r9 ^ r5
                r30 = r7
                r31 = r8
                long r7 = (long) r11
                long r32 = r7 ^ r5
                long r42 = r28 | r32
                long r42 = r42 ^ r5
                long r44 = r2 ^ r5
                long r44 = r44 | r7
                long r44 = r44 ^ r5
                long r42 = r42 | r44
                long r12 = r12 * r42
                long r12 = r12 + r14
                r11 = -575(0xfffffffffffffdc1, float:NaN)
                long r14 = (long) r11
                long r2 = r32 | r2
                long r2 = r2 ^ r5
                long r2 = r44 | r2
                long r14 = r14 * r2
                long r14 = r14 + r12
                r2 = 575(0x23f, float:8.06E-43)
                long r2 = (long) r2
                long r7 = r28 | r7
                long r7 = r7 ^ r5
                long r9 = r32 | r9
                long r9 = r9 ^ r5
                long r7 = r7 | r9
                long r2 = r2 * r7
                long r2 = r2 + r14
                r7 = -772067550(0xffffffffd1fb2f22, float:-1.34853444E11)
                long r7 = (long) r7
                long r2 = r2 + r7
                r7 = 32
                long r8 = r2 >> r7
                int r7 = (int) r8
                r8 = -621909419(0xffffffffdaee6a55, float:-3.35539789E16)
                r8 = r40 | r8
                int r8 = r8 * 1444
                r9 = -1153123274(0xffffffffbb44bc36, float:-0.003001941)
                int r8 = r8 + r9
                r9 = -1185091416(0xffffffffb95cf0a8, float:-2.1070486E-4)
                r9 = r9 | r0
                int r9 = ~r9
                r10 = 1117915733(0x42a20a55, float:81.02018)
                r9 = r9 | r10
                r10 = -1672649470(0xffffffff9c4d6502, float:-6.795936E-22)
                r10 = r10 | r0
                int r10 = ~r10
                r9 = r9 | r10
                r10 = -1444(0xfffffffffffffa5c, float:NaN)
                r11 = -1952966284(0xffffffff8b981974, float:-5.858657E-32)
                int r8 = android.support.v4.media.session.h.k(r9, r10, r8, r11)
                r7 = r7 & r8
                int r3 = (int) r2
                r2 = 1720155657(0x66877e09, float:3.199222E23)
                r2 = r2 | r40
                int r2 = ~r2
                r8 = 274202710(0x10580056, float:4.2598748E-29)
                r2 = r2 | r8
                int r2 = r2 * -241
                r8 = -1881978158(0xffffffff8fd34ad2, float:-2.0835026E-29)
                int r2 = r2 + r8
                r8 = 1994358367(0x76df7e5f, float:2.2664947E33)
                r8 = r40 | r8
                int r8 = ~r8
                r9 = 8726537(0x852809, float:1.2228483E-38)
                r8 = r8 | r9
                int r8 = r8 * 241
                int r8 = r8 + r2
                r2 = r3 & r8
                r3 = r7 ^ r2
                r2 = r2 & r7
                r2 = r2 | r3
                if (r2 == 0) goto L_0x0ab9
                r2 = r31
                r3 = r2 ^ 252(0xfc, float:3.53E-43)
                r2 = r2 & 252(0xfc, float:3.53E-43)
                r7 = 1
                int r2 = r2 << r7
                int r3 = r3 + r2
                r2 = r0 & r3
                int r2 = ~r2
                r3 = r3 | r0
                r2 = r2 & r3
                goto L_0x0acc
            L_0x0ab9:
                r2 = r31
                r7 = 1
                r3 = r2 & 1
                r2 = r2 | r7
                int r8 = r3 + r2
                r7 = r30
                r13 = r41
                r2 = 0
                r3 = 1
                goto L_0x09b1
            L_0x0ac9:
                r41 = r13
                r2 = r0
            L_0x0acc:
                if (r2 == r0) goto L_0x0b37
                r3 = 5
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r3 = 1
                int[] r6 = new int[r3]
                r7 = 0
                r4[r7] = r6
                int[] r8 = new int[r3]
                r4[r3] = r8
                int[] r9 = new int[r3]
                r3 = 4
                r4[r3] = r9
                int[] r8 = (int[]) r8
                r8[r7] = r0
                int[] r6 = (int[]) r6
                r6[r7] = r2
                r0 = 0
                r2 = 2
                r4[r2] = r0
                r2 = 3
                r4[r2] = r0
                long r2 = android.os.SystemClock.uptimeMillis()
                int r0 = (int) r2
                int r2 = ~r0
                r3 = -19415663(0xfffffffffed7bd91, float:-1.4338415E38)
                r2 = r2 | r3
                int r2 = ~r2
                int r2 = r2 * -116
                r3 = -1367494819(0xffffffffae7daf5d, float:-5.7681294E-11)
                int r2 = r2 + r3
                r3 = 345480577(0x14979d81, float:1.5309228E-26)
                r3 = r3 | r0
                int r3 = r3 * 116
                int r3 = r3 + r2
                r2 = 296241775(0x11a84a6f, float:2.65516E-28)
                r0 = r0 | r2
                int r0 = ~r0
                r2 = 68654464(0x4179580, float:1.7818612E-36)
                r0 = r0 | r2
                int r0 = r0 * 116
                int r0 = r0 + r3
                r2 = 16
                r3 = r0 ^ 16
                r0 = r0 & r2
                r2 = 1
                int r0 = r0 << r2
                int r3 = r3 + r0
                int r3 = r3 + r1
                int r0 = r3 << 13
                int r1 = ~r0
                r1 = r1 & r3
                int r2 = ~r3
                r0 = r0 & r2
                r0 = r0 | r1
                int r1 = r0 >>> 17
                r0 = r0 ^ r1
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 4
                r1 = r4[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r4
            L_0x0b37:
                r2 = 0
                long r7 = android.view.ViewConfiguration.getZoomControlsTimeout()
                r9 = 0
                int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                int r7 = -r11
                int r7 = ~r7
                int r7 = 13 - r7
                int r8 = android.view.View.getDefaultSize(r2, r2)
                char r2 = (char) r8
                int r8 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r8 = (byte) r8
                int r8 = -r8
                int r8 = -r8
                r9 = r8 | 264(0x108, float:3.7E-43)
                r3 = 1
                int r9 = r9 << r3
                r8 = r8 ^ 264(0x108, float:3.7E-43)
                int r9 = r9 - r8
                java.lang.Object[] r8 = new java.lang.Object[r3]
                m(r7, r2, r9, r8)
                r2 = 0
                r7 = r8[r2]
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                r8[r2] = r7     // Catch:{ all -> 0x0143 }
                r2 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0143 }
                if (r2 != 0) goto L_0x0ba8
                int r2 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0143 }
                int r2 = r2 >> 8
                r7 = 24
                int r9 = 24 - r2
                float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0143 }
                r7 = 52381(0xcc9d, float:7.3401E-41)
                r10 = 0
                int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
                int r2 = r2 + r7
                char r10 = (char) r2     // Catch:{ all -> 0x0143 }
                r2 = 0
                int r7 = android.graphics.Color.argb(r2, r2, r2, r2)     // Catch:{ all -> 0x0143 }
                int r11 = r7 + 1923
                byte r7 = (byte) r2     // Catch:{ all -> 0x0143 }
                byte r12 = (byte) r7     // Catch:{ all -> 0x0143 }
                byte[] r13 = $$a     // Catch:{ all -> 0x0143 }
                int r13 = r13.length     // Catch:{ all -> 0x0143 }
                byte r13 = (byte) r13     // Catch:{ all -> 0x0143 }
                r3 = 1
                java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                n(r7, r12, r13, r14)     // Catch:{ all -> 0x0143 }
                r7 = r14[r2]     // Catch:{ all -> 0x0143 }
                r14 = r7
                java.lang.String r14 = (java.lang.String) r14     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r15 = new java.lang.Class[r3]     // Catch:{ all -> 0x0143 }
                r15[r2] = r36     // Catch:{ all -> 0x0143 }
                r12 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r13 = 0
                java.lang.Object r2 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0143 }
            L_0x0ba8:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0143 }
                r7 = 0
                java.lang.Object r2 = r2.invoke(r7, r8)     // Catch:{ all -> 0x0143 }
                java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0143 }
                if (r2 == 0) goto L_0x0bf0
                int r7 = android.view.KeyEvent.getMaxKeyCode()
                r8 = 16
                int r7 = r7 >> r8
                r9 = 9
                int r7 = r7 + r9
                int r9 = android.view.ViewConfiguration.getLongPressTimeout()
                int r9 = r9 >> r8
                char r8 = (char) r9
                r9 = 48
                r10 = 0
                int r11 = android.text.TextUtils.lastIndexOf(r4, r9, r10)
                int r9 = -r11
                r11 = r9 ^ 275(0x113, float:3.85E-43)
                r9 = r9 & 275(0x113, float:3.85E-43)
                r3 = 1
                int r9 = r9 << r3
                int r11 = r11 + r9
                java.lang.Object[] r9 = new java.lang.Object[r3]
                m(r7, r8, r11, r9)
                r7 = r9[r10]
                java.lang.String r7 = (java.lang.String) r7
                boolean r2 = r2.contains(r7)
                if (r2 == 0) goto L_0x0bf0
                r2 = r0 & 250(0xfa, float:3.5E-43)
                int r2 = ~r2
                r7 = r0 | 250(0xfa, float:3.5E-43)
                r2 = r2 & r7
                int r7 = f11676e
                int r7 = r7 + 71
                int r7 = r7 % 128
                f11675d = r7
                goto L_0x0bf1
            L_0x0bf0:
                r2 = r0
            L_0x0bf1:
                if (r2 == r0) goto L_0x0c74
                int r4 = f11675d
                int r4 = r4 + 45
                int r4 = r4 % 128
                f11676e = r4
                r4 = 5
                java.lang.Object[] r6 = new java.lang.Object[r4]
                r3 = 1
                int[] r4 = new int[r3]
                r7 = 0
                r6[r7] = r4
                int[] r8 = new int[r3]
                r6[r3] = r8
                int[] r9 = new int[r3]
                r3 = 4
                r6[r3] = r9
                int[] r8 = (int[]) r8
                r8[r7] = r0
                int[] r4 = (int[]) r4
                r4[r7] = r2
                r2 = 0
                r3 = 2
                r6[r3] = r2
                r3 = 3
                r6[r3] = r2
                r2 = 444552691(0x1a7f55f3, float:5.2802193E-23)
                r2 = r2 | r40
                int r2 = ~r2
                r3 = -34690291(0xfffffffffdeeab0d, float:-3.965555E37)
                r3 = r3 | r0
                int r3 = ~r3
                r2 = r2 | r3
                int r2 = r2 * -831
                r3 = 1969268938(0x7560a8ca, float:2.8478954E32)
                int r2 = r2 + r3
                r3 = 528481783(0x1f7ffdf7, float:5.4208425E-20)
                r3 = r3 | r0
                int r3 = ~r3
                int r3 = r3 * -1662
                int r3 = r3 + r2
                r2 = -493791494(0xffffffffe29156fa, float:-1.3405226E21)
                r2 = r2 | r40
                int r2 = ~r2
                r4 = 493791493(0x1d6ea905, float:3.1586419E-21)
                r4 = r4 | r0
                int r4 = ~r4
                r2 = r2 | r4
                r4 = -444552692(0xffffffffe580aa0c, float:-7.5949965E22)
                r0 = r0 | r4
                int r0 = ~r0
                r0 = r0 | r2
                int r0 = r0 * 831
                int r0 = r0 + r3
                r2 = 16
                r3 = r0 ^ 16
                r0 = r0 & r2
                r2 = 1
                int r0 = r0 << r2
                int r3 = r3 + r0
                r0 = r1 | r3
                int r0 = r0 << r2
                r1 = r1 ^ r3
                int r0 = r0 - r1
                int r1 = r0 << 13
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                int[] r9 = (int[]) r9
                r2 = 0
                r9[r2] = r0
                return r6
            L_0x0c74:
                r2 = 0
                r3 = 48
                int r8 = android.text.TextUtils.lastIndexOf(r4, r3)
                int r3 = -r8
                r8 = 16
                r9 = r3 | 16
                r7 = 1
                int r9 = r9 << r7
                r3 = r3 ^ r8
                int r9 = r9 - r3
                int r3 = android.text.TextUtils.indexOf(r4, r4, r2, r2)
                int r2 = -r3
                r3 = r2 ^ 23253(0x5ad5, float:3.2584E-41)
                r2 = r2 & 23253(0x5ad5, float:3.2584E-41)
                int r2 = r2 << r7
                int r3 = r3 + r2
                char r2 = (char) r3
                int r3 = android.text.TextUtils.indexOf(r4, r4)
                int r3 = 285 - r3
                java.lang.Object[] r8 = new java.lang.Object[r7]
                m(r9, r2, r3, r8)
                r2 = 0
                r3 = r8[r2]
                java.lang.String r3 = (java.lang.String) r3
                int r8 = android.view.View.combineMeasuredStates(r2, r2)
                int r8 = -r8
                r9 = 6
                r10 = r8 | 6
                int r10 = r10 << r7
                r8 = r8 ^ r9
                int r10 = r10 - r8
                long r8 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r11 = 0
                int r13 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                int r8 = 5313 - r13
                char r8 = (char) r8
                int r9 = android.text.TextUtils.getOffsetBefore(r4, r2)
                int r9 = -r9
                int r9 = -r9
                int r9 = ~r9
                int r9 = 301 - r9
                r7 = 1
                java.lang.Object[] r11 = new java.lang.Object[r7]
                m(r10, r8, r9, r11)
                r8 = r11[r2]
                java.lang.String r8 = (java.lang.String) r8
                r9 = 2
                java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0143 }
                r10[r7] = r8     // Catch:{ all -> 0x0143 }
                r10[r2] = r3     // Catch:{ all -> 0x0143 }
                r3 = -1088402540(0xffffffffbf204b94, float:-0.62615323)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0143 }
                if (r3 != 0) goto L_0x0d1e
                int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0143 }
                r8 = 24
                int r3 = r3 >> r8
                int r27 = 24 - r3
                long r8 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)     // Catch:{ all -> 0x0143 }
                r11 = 0
                int r3 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                r8 = -1
                int r9 = -1 - r3
                char r3 = (char) r9     // Catch:{ all -> 0x0143 }
                int r8 = android.graphics.Color.rgb(r2, r2, r2)     // Catch:{ all -> 0x0143 }
                r9 = -16775942(0xffffffffff0004fa, float:-1.7016702E38)
                int r29 = r9 - r8
                byte r8 = (byte) r2     // Catch:{ all -> 0x0143 }
                byte r9 = (byte) r8     // Catch:{ all -> 0x0143 }
                byte[] r11 = $$a     // Catch:{ all -> 0x0143 }
                int r11 = r11.length     // Catch:{ all -> 0x0143 }
                byte r11 = (byte) r11     // Catch:{ all -> 0x0143 }
                r7 = 1
                java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x0143 }
                n(r8, r9, r11, r12)     // Catch:{ all -> 0x0143 }
                r8 = r12[r2]     // Catch:{ all -> 0x0143 }
                r32 = r8
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                r8 = 2
                java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x0143 }
                r9[r2] = r36     // Catch:{ all -> 0x0143 }
                r2 = 1
                r9[r2] = r36     // Catch:{ all -> 0x0143 }
                r30 = 1874530234(0x6fbb0fba, float:1.1578542E29)
                r31 = 0
                r28 = r3
                r33 = r9
                java.lang.Object r3 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
            L_0x0d1e:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0143 }
                r7 = 0
                java.lang.Object r3 = r3.invoke(r7, r10)     // Catch:{ all -> 0x0143 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0143 }
                long r7 = r3.longValue()     // Catch:{ all -> 0x0143 }
                r3 = 921684137(0x36efc8a9, float:7.146115E-6)
                long r9 = (long) r3
                r3 = 610(0x262, float:8.55E-43)
                long r11 = (long) r3
                r3 = 306(0x132, float:4.29E-43)
                long r13 = (long) r3
                long r27 = r13 * r9
                long r27 = r27 + r11
                long r13 = r13 * r7
                long r13 = r13 + r27
                r3 = 305(0x131, float:4.27E-43)
                long r11 = (long) r3
                long r27 = r9 | r7
                long r27 = r27 ^ r5
                long r2 = (long) r0
                long r29 = r9 | r2
                long r29 = r29 ^ r5
                long r27 = r27 | r29
                long r27 = r27 * r11
                long r27 = r27 + r13
                long r7 = r7 ^ r5
                long r13 = r2 ^ r5
                long r9 = r9 | r13
                long r9 = r9 ^ r5
                long r7 = r7 | r9
                long r11 = r11 * r7
                long r11 = r11 + r27
                r7 = -2090422896(0xffffffff8366ad90, float:-6.7790165E-37)
                long r7 = (long) r7
                long r11 = r11 + r7
                r7 = 32
                long r8 = r11 >> r7
                int r7 = (int) r8
                r8 = 436198943(0x19ffde1f, float:2.6456096E-23)
                int r8 = android.support.v4.media.session.h.i(r8)
                int r9 = ~r8
                r10 = -779260542(0xffffffffd18d6d82, float:-7.5928453E10)
                r10 = r10 | r9
                int r10 = ~r10
                int r10 = r10 * -560
                r27 = -276389686(0xffffffffef86a0ca, float:-8.333075E28)
                int r10 = r10 + r27
                r27 = -68190249(0xfffffffffbef7fd7, float:-2.4871037E36)
                r8 = r27 | r8
                int r8 = ~r8
                int r8 = r8 * -560
                int r8 = r8 + r10
                r10 = -2078480344(0xffffffff841ce828, float:-1.8444313E-36)
                r9 = r9 | r10
                int r9 = ~r9
                r10 = 1367410050(0x51810582, float:6.9267898E10)
                r9 = r9 | r10
                int r9 = r9 * 560
                int r9 = r9 + r8
                r7 = r7 & r9
                int r8 = (int) r11
                long r9 = android.os.Process.getElapsedCpuTime()
                int r10 = (int) r9
                r9 = -396363586(0xffffffffe85ff8be, float:-4.2307048E24)
                r9 = r9 | r10
                int r9 = ~r9
                r11 = 1833589995(0x6d4a5ceb, float:3.914269E27)
                r9 = r9 | r11
                int r9 = r9 * -948
                r11 = -565141255(0xffffffffde50a0f9, float:-3.75832233E18)
                int r9 = r9 + r11
                r11 = -312476417(0xffffffffed5ffcff, float:-4.3325632E27)
                int r10 = ~r10
                r10 = r10 | r11
                int r10 = ~r10
                r11 = -948(0xfffffffffffffc4c, float:NaN)
                r12 = 2079341464(0x7bf03b98, float:2.4947199E36)
                int r9 = android.support.v4.media.session.h.k(r10, r11, r9, r12)
                r8 = r8 & r9
                r9 = r7 ^ r8
                r7 = r7 & r8
                r7 = r7 | r9
                if (r7 == 0) goto L_0x0dcc
                int r7 = f11675d
                r8 = r7 ^ 111(0x6f, float:1.56E-43)
                r7 = r7 & 111(0x6f, float:1.56E-43)
                r9 = 1
                int r7 = r7 << r9
                int r8 = r8 + r7
                int r8 = r8 % 128
                f11676e = r8
                r7 = r0 & 251(0xfb, float:3.52E-43)
                int r7 = ~r7
                r8 = r0 | 251(0xfb, float:3.52E-43)
                r7 = r7 & r8
                goto L_0x0dcd
            L_0x0dcc:
                r7 = r0
            L_0x0dcd:
                if (r7 == r0) goto L_0x0e44
                r8 = 5
                java.lang.Object[] r2 = new java.lang.Object[r8]
                r3 = 1
                int[] r4 = new int[r3]
                r6 = 0
                r2[r6] = r4
                int[] r8 = new int[r3]
                r2[r3] = r8
                int[] r9 = new int[r3]
                r3 = 4
                r2[r3] = r9
                int[] r8 = (int[]) r8
                r8[r6] = r0
                int[] r4 = (int[]) r4
                r4[r6] = r7
                r0 = 0
                r3 = 2
                r2[r3] = r0
                r3 = 3
                r2[r3] = r0
                int r0 = android.os.Process.myTid()
                int r3 = ~r0
                r4 = 534602951(0x1fdd64c7, float:9.376386E-20)
                r4 = r4 | r3
                int r4 = r4 * -757
                r6 = -929779022(0xffffffffc894b2b2, float:-304533.56)
                int r4 = r4 + r6
                r6 = 536835575(0x1fff75f7, float:1.0819186E-19)
                r6 = r6 | r0
                int r6 = ~r6
                int r6 = r6 * 1514
                int r6 = r6 + r4
                r4 = 485364149(0x1cee11b5, float:1.5754096E-21)
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 51471426(0x3116442, float:4.272676E-37)
                r3 = r3 | r4
                r4 = -2232625(0xffffffffffddeecf, float:NaN)
                r0 = r0 | r4
                int r0 = ~r0
                r0 = r0 | r3
                int r0 = r0 * 757
                int r0 = r0 + r6
                r3 = 16
                r4 = r0 ^ 16
                r0 = r0 & r3
                r3 = 1
                int r0 = r0 << r3
                int r4 = r4 + r0
                int r0 = -r4
                int r0 = -r0
                r4 = r1 | r0
                int r3 = r4 << 1
                r0 = r0 ^ r1
                int r3 = r3 - r0
                int r0 = r3 << 13
                r1 = r3 & r0
                int r1 = ~r1
                r0 = r0 | r3
                r0 = r0 & r1
                int r1 = r0 >>> 17
                r3 = r0 & r1
                int r3 = ~r3
                r0 = r0 | r1
                r0 = r0 & r3
                r1 = 5
                int r1 = r0 << 5
                r0 = r0 ^ r1
                r1 = 4
                r1 = r2[r1]
                int[] r1 = (int[]) r1
                r7 = 0
                r1[r7] = r0
                return r2
            L_0x0e44:
                r7 = 0
                int r9 = android.os.Process.getThreadPriority(r7)
                r10 = 20
                r11 = r9 | 20
                r8 = 1
                int r11 = r11 << r8
                r9 = r9 ^ r10
                int r11 = r11 - r9
                r9 = 6
                int r10 = r11 >> 6
                r9 = r10 & 23
                r10 = r10 | 23
                int r9 = r9 + r10
                int r10 = android.text.TextUtils.indexOf(r4, r4, r7)
                int r10 = -r10
                r11 = 53817(0xd239, float:7.5414E-41)
                r12 = r10 & r11
                r10 = r10 | r11
                int r12 = r12 + r10
                char r10 = (char) r12
                r11 = 48
                int r12 = android.text.TextUtils.lastIndexOf(r4, r11, r7, r7)
                int r11 = -r12
                r12 = r11 & 307(0x133, float:4.3E-43)
                r11 = r11 | 307(0x133, float:4.3E-43)
                int r12 = r12 + r11
                r8 = 1
                java.lang.Object[] r11 = new java.lang.Object[r8]
                m(r9, r10, r12, r11)
                r9 = r11[r7]
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x0143 }
                r10[r7] = r9     // Catch:{ all -> 0x0143 }
                r9 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r9 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0143 }
                if (r9 != 0) goto L_0x0ed1
                int r9 = android.text.TextUtils.indexOf(r4, r4, r7)     // Catch:{ all -> 0x0143 }
                r11 = 24
                int r27 = 24 - r9
                long r11 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0143 }
                r9 = 52383(0xcc9f, float:7.3404E-41)
                r28 = -1
                int r15 = (r11 > r28 ? 1 : (r11 == r28 ? 0 : -1))
                int r9 = r9 - r15
                char r9 = (char) r9     // Catch:{ all -> 0x0143 }
                double r11 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r7)     // Catch:{ all -> 0x0143 }
                r28 = 0
                int r15 = (r11 > r28 ? 1 : (r11 == r28 ? 0 : -1))
                int r11 = r15 + 1923
                byte r12 = (byte) r7     // Catch:{ all -> 0x0143 }
                byte r15 = (byte) r12     // Catch:{ all -> 0x0143 }
                byte[] r8 = $$a     // Catch:{ all -> 0x0143 }
                int r8 = r8.length     // Catch:{ all -> 0x0143 }
                byte r8 = (byte) r8     // Catch:{ all -> 0x0143 }
                r42 = r2
                r7 = 1
                java.lang.Object[] r2 = new java.lang.Object[r7]     // Catch:{ all -> 0x0143 }
                n(r12, r15, r8, r2)     // Catch:{ all -> 0x0143 }
                r3 = 0
                r2 = r2[r3]     // Catch:{ all -> 0x0143 }
                r32 = r2
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r2 = new java.lang.Class[r7]     // Catch:{ all -> 0x0143 }
                r2[r3] = r36     // Catch:{ all -> 0x0143 }
                r30 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r31 = 0
                r28 = r9
                r29 = r11
                r33 = r2
                java.lang.Object r9 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
                goto L_0x0ed3
            L_0x0ed1:
                r42 = r2
            L_0x0ed3:
                java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0143 }
                r2 = 0
                java.lang.Object r3 = r9.invoke(r2, r10)     // Catch:{ all -> 0x0143 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0143 }
                java.lang.String r2 = r3.toLowerCase()
                int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                r8 = 16
                int r3 = r3 >> r8
                int r3 = -r3
                r8 = r3 & 4
                r9 = 4
                r3 = r3 | r9
                int r8 = r8 + r3
                r3 = 48866(0xbee2, float:6.8476E-41)
                r9 = 0
                int r10 = android.graphics.Color.alpha(r9)
                int r3 = r3 - r10
                char r3 = (char) r3
                int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r9)
                int r10 = -r10
                int r10 = ~r10
                int r10 = 330 - r10
                r7 = 1
                java.lang.Object[] r11 = new java.lang.Object[r7]
                m(r8, r3, r10, r11)
                r3 = r11[r9]
                java.lang.String r3 = (java.lang.String) r3
                boolean r2 = r2.contains(r3)
                if (r2 == 0) goto L_0x0f16
                r2 = r0 & 264(0x108, float:3.7E-43)
                int r2 = ~r2
                r3 = r0 | 264(0x108, float:3.7E-43)
                r2 = r2 & r3
                goto L_0x0f17
            L_0x0f16:
                r2 = r0
            L_0x0f17:
                if (r2 == r0) goto L_0x0f85
                r3 = 5
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r3 = 1
                int[] r6 = new int[r3]
                r7 = 0
                r4[r7] = r6
                int[] r8 = new int[r3]
                r4[r3] = r8
                int[] r9 = new int[r3]
                r3 = 4
                r4[r3] = r9
                int[] r8 = (int[]) r8
                r8[r7] = r0
                int[] r6 = (int[]) r6
                r6[r7] = r2
                r0 = 0
                r2 = 2
                r4[r2] = r0
                r2 = 3
                r4[r2] = r0
                r0 = 734867585(0x2bcd3081, float:1.4579589E-12)
                int r0 = android.support.v4.media.session.h.i(r0)
                int r2 = ~r0
                r3 = -204275656(0xfffffffff3d30038, float:-3.343442E31)
                r6 = r3 | r2
                int r6 = ~r6
                r7 = -155036854(0xfffffffff6c2534a, float:-1.9706932E33)
                r8 = r0 | r7
                int r8 = ~r8
                r6 = r6 | r8
                int r6 = r6 * 333
                r8 = 657257925(0x272cf5c5, float:2.4003027E-15)
                int r6 = r6 + r8
                r0 = r0 | r3
                int r0 = ~r0
                r2 = r2 | r7
                int r2 = ~r2
                r0 = r0 | r2
                int r0 = r0 * 333
                int r0 = r0 + r6
                r2 = 16
                r3 = r0 ^ 16
                r0 = r0 & r2
                r2 = 1
                int r0 = r0 << r2
                int r3 = r3 + r0
                int r3 = r3 + r1
                int r0 = r3 << 13
                int r1 = ~r0
                r1 = r1 & r3
                int r2 = ~r3
                r0 = r0 & r2
                r0 = r0 | r1
                int r1 = r0 >>> 17
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 5
                int r1 = r0 << 5
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 4
                r1 = r4[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r4
            L_0x0f85:
                r2 = 0
                int r7 = android.view.KeyEvent.normalizeMetaState(r2)
                int r2 = -r7
                int r7 = com.facetec.sdk.C0497q.AnonymousClass4.d()
                int r8 = r2 * 615
                r9 = r8 ^ -25746(0xffffffffffff9b6e, float:NaN)
                r8 = r8 & -25746(0xffffffffffff9b6e, float:NaN)
                r3 = 1
                int r8 = r8 << r3
                int r9 = r9 + r8
                int r8 = ~r2
                r10 = 42
                r11 = r8 ^ 42
                r12 = r8 & 42
                r10 = r11 | r12
                int r10 = ~r10
                r11 = r7 ^ r10
                r10 = r10 & r7
                r10 = r10 | r11
                r11 = -43
                r11 = r11 | r2
                int r11 = ~r11
                r10 = r10 | r11
                int r10 = r10 * 614
                int r10 = -r10
                int r10 = -r10
                int r10 = ~r10
                int r9 = r9 - r10
                r3 = 1
                int r9 = r9 - r3
                int r10 = ~r7
                r11 = r8 | r10
                int r11 = ~r11
                r12 = 42
                r15 = r8 ^ 42
                r8 = r8 & r12
                r8 = r8 | r15
                int r8 = ~r8
                r8 = r8 | r11
                r11 = r10 ^ 42
                r10 = r10 & r12
                r10 = r10 | r11
                int r10 = ~r10
                r11 = r8 ^ r10
                r8 = r8 & r10
                r8 = r8 | r11
                int r8 = r8 * -1228
                int r8 = r8 + r9
                int r9 = ~r2
                r10 = r9 ^ -43
                r9 = r9 & -43
                r9 = r9 | r10
                int r7 = ~r7
                r9 = r9 | r7
                int r9 = ~r9
                r10 = r7 ^ r2
                r2 = r2 & r7
                r2 = r2 | r10
                r7 = 42
                r10 = r2 ^ 42
                r2 = r2 & r7
                r2 = r2 | r10
                int r2 = ~r2
                r7 = r9 ^ r2
                r2 = r2 & r9
                r2 = r2 | r7
                int r2 = r2 * 614
                r7 = r8 & r2
                r2 = r2 | r8
                int r7 = r7 + r2
                int r2 = android.view.ViewConfiguration.getJumpTapTimeout()
                r8 = 16
                int r2 = r2 >> r8
                char r2 = (char) r2
                r8 = 0
                int r9 = android.view.View.MeasureSpec.getMode(r8)
                r10 = r9 & 335(0x14f, float:4.7E-43)
                r9 = r9 | 335(0x14f, float:4.7E-43)
                int r10 = r10 + r9
                r3 = 1
                java.lang.Object[] r9 = new java.lang.Object[r3]
                m(r7, r2, r10, r9)
                r2 = r9[r8]
                r27 = r2
                java.lang.String r27 = (java.lang.String) r27
                r9 = 0
                int r2 = android.widget.ExpandableListView.getPackedPositionChild(r9)
                int r2 = -r2
                int r2 = ~r2
                int r2 = 38 - r2
                int r7 = android.view.ViewConfiguration.getTouchSlop()
                int r7 = r7 >> 8
                char r7 = (char) r7
                int r9 = android.view.KeyEvent.getDeadChar(r8, r8)
                int r9 = 377 - r9
                r3 = 1
                java.lang.Object[] r10 = new java.lang.Object[r3]
                m(r2, r7, r9, r10)
                r2 = r10[r8]
                r28 = r2
                java.lang.String r28 = (java.lang.String) r28
                int r2 = android.view.ViewConfiguration.getEdgeSlop()
                r7 = 16
                int r2 = r2 >> r7
                int r2 = 27 - r2
                r7 = 0
                float r8 = android.graphics.PointF.length(r7, r7)
                r7 = -418(0xfffffffffffffe5e, float:NaN)
                r9 = -418(0xfffffffffffffe5e, float:NaN)
                r10 = -418(0xfffffffffffffe5e, float:NaN)
                r25 = 0
                int r8 = (r8 > r25 ? 1 : (r8 == r25 ? 0 : -1))
                char r8 = (char) r8
                r3 = 0
                int r15 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)
                int r3 = -r15
                int r15 = r3 * 868
                r31 = -361956(0xfffffffffffa7a1c, float:NaN)
                int r15 = r15 - r31
                int r12 = ~r3
                r32 = r12 ^ r40
                r33 = r12 & r40
                r11 = r32 | r33
                int r11 = ~r11
                r32 = r9 ^ r40
                r9 = r9 & r40
                r9 = r32 | r9
                int r9 = ~r9
                r32 = r11 ^ r9
                r9 = r9 & r11
                r9 = r32 | r9
                int r9 = r9 * -867
                r11 = r15 | r9
                r29 = 1
                int r11 = r11 << 1
                r9 = r9 ^ r15
                int r11 = r11 - r9
                r9 = r12 ^ -418(0xfffffffffffffe5e, float:NaN)
                r15 = r12 & -418(0xfffffffffffffe5e, float:NaN)
                r9 = r9 | r15
                int r9 = ~r9
                r15 = r12 | r0
                int r15 = ~r15
                r32 = r9 ^ r15
                r9 = r9 & r15
                r9 = r32 | r9
                r15 = r10 ^ r0
                r10 = r10 & r0
                r10 = r10 | r15
                int r10 = ~r10
                r15 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r15
                int r9 = r9 * -1734
                r10 = r11 & r9
                r9 = r9 | r11
                int r10 = r10 + r9
                r9 = r12 ^ -418(0xfffffffffffffe5e, float:NaN)
                r11 = r12 & -418(0xfffffffffffffe5e, float:NaN)
                r9 = r9 | r11
                r9 = r9 | r40
                int r9 = ~r9
                r11 = r12 ^ 417(0x1a1, float:5.84E-43)
                r12 = r12 & 417(0x1a1, float:5.84E-43)
                r11 = r11 | r12
                r12 = r11 ^ r0
                r11 = r11 & r0
                r11 = r11 | r12
                int r11 = ~r11
                r12 = r9 ^ r11
                r9 = r9 & r11
                r9 = r9 | r12
                r3 = r3 | r7
                r7 = r3 ^ r0
                r3 = r3 & r0
                r3 = r3 | r7
                int r3 = ~r3
                r7 = r9 ^ r3
                r3 = r3 & r9
                r3 = r3 | r7
                int r3 = r3 * 867
                int r3 = ~r3
                int r10 = r10 - r3
                r3 = 1
                int r10 = r10 - r3
                java.lang.Object[] r7 = new java.lang.Object[r3]
                m(r2, r8, r10, r7)
                r2 = 0
                r7 = r7[r2]
                r29 = r7
                java.lang.String r29 = (java.lang.String) r29
                int r7 = android.text.TextUtils.indexOf(r4, r4, r2, r2)
                r8 = r7 | 27
                int r8 = r8 << r3
                r7 = r7 ^ 27
                int r8 = r8 - r7
                r7 = 48
                int r9 = android.text.TextUtils.lastIndexOf(r4, r7, r2, r2)
                r7 = 47658(0xba2a, float:6.6783E-41)
                r10 = r9 & r7
                r7 = r7 | r9
                int r10 = r10 + r7
                char r7 = (char) r10
                int r9 = android.view.View.combineMeasuredStates(r2, r2)
                int r9 = -r9
                r10 = r9 ^ 444(0x1bc, float:6.22E-43)
                r9 = r9 & 444(0x1bc, float:6.22E-43)
                r3 = 1
                int r9 = r9 << r3
                int r10 = r10 + r9
                java.lang.Object[] r9 = new java.lang.Object[r3]
                m(r8, r7, r10, r9)
                r7 = r9[r2]
                r2 = r7
                java.lang.String r2 = (java.lang.String) r2
                int r7 = android.view.ViewConfiguration.getLongPressTimeout()
                r8 = 16
                int r7 = r7 >> r8
                int r7 = -r7
                int r8 = com.facetec.sdk.C0497q.AnonymousClass4.d()
                int r9 = r7 * -949
                r10 = r9 ^ -25623(0xffffffffffff9be9, float:NaN)
                r9 = r9 & -25623(0xffffffffffff9be9, float:NaN)
                r3 = 1
                int r9 = r9 << r3
                int r10 = r10 + r9
                int r9 = ~r8
                r11 = -28
                r12 = r11 ^ r9
                r11 = r11 & r9
                r11 = r11 | r12
                int r11 = ~r11
                int r12 = ~r7
                r15 = r12 ^ r8
                r12 = r12 & r8
                r12 = r12 | r15
                int r12 = ~r12
                r15 = r11 ^ r12
                r11 = r11 & r12
                r11 = r11 | r15
                int r11 = r11 * 1900
                int r11 = -r11
                int r11 = -r11
                r12 = r10 | r11
                r3 = 1
                int r12 = r12 << r3
                r10 = r10 ^ r11
                int r12 = r12 - r10
                r10 = r9 | r7
                int r10 = ~r10
                r11 = r8 ^ 27
                r15 = r8 & 27
                r11 = r11 | r15
                int r11 = ~r11
                r15 = r10 ^ r11
                r10 = r10 & r11
                r10 = r10 | r15
                int r10 = r10 * -950
                r11 = r12 ^ r10
                r10 = r10 & r12
                r3 = 1
                int r10 = r10 << r3
                int r11 = r11 + r10
                r10 = r9 ^ 27
                r9 = r9 & 27
                r9 = r9 | r10
                int r9 = ~r9
                r10 = r7 ^ r8
                r7 = r7 & r8
                r7 = r7 | r10
                int r7 = ~r7
                r8 = r9 ^ r7
                r7 = r7 & r9
                r7 = r7 | r8
                int r7 = r7 * 950
                int r7 = r7 + r11
                int r8 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r8 = r8 >> 8
                char r8 = (char) r8
                r9 = 0
                int r10 = android.graphics.Color.red(r9)
                int r10 = -r10
                int r10 = -r10
                r11 = r10 ^ 471(0x1d7, float:6.6E-43)
                r10 = r10 & 471(0x1d7, float:6.6E-43)
                r3 = 1
                int r10 = r10 << r3
                int r11 = r11 + r10
                java.lang.Object[] r10 = new java.lang.Object[r3]
                m(r7, r8, r11, r10)
                r7 = r10[r9]
                r31 = r7
                java.lang.String r31 = (java.lang.String) r31
                float r7 = android.view.ViewConfiguration.getScrollFriction()
                r8 = 0
                int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                int r7 = -r7
                int r7 = -r7
                int r7 = ~r7
                int r7 = 25 - r7
                int r8 = android.os.Process.getThreadPriority(r9)
                r9 = 20
                r10 = r8 & 20
                r8 = r8 | r9
                int r10 = r10 + r8
                r8 = 6
                int r9 = r10 >> 6
                int r8 = -r9
                r9 = 59062(0xe6b6, float:8.2763E-41)
                r10 = r8 | r9
                r3 = 1
                int r10 = r10 << r3
                r8 = r8 ^ r9
                int r10 = r10 - r8
                char r8 = (char) r10
                int r9 = android.view.ViewConfiguration.getTapTimeout()
                r10 = 16
                int r9 = r9 >> r10
                int r9 = -r9
                r10 = r9 | 498(0x1f2, float:6.98E-43)
                int r10 = r10 << r3
                r9 = r9 ^ 498(0x1f2, float:6.98E-43)
                int r10 = r10 - r9
                java.lang.Object[] r9 = new java.lang.Object[r3]
                m(r7, r8, r10, r9)
                r7 = 0
                r8 = r9[r7]
                r32 = r8
                java.lang.String r32 = (java.lang.String) r32
                r30 = r2
                java.lang.String[] r2 = new java.lang.String[]{r27, r28, r29, r30, r31, r32}
                r7 = 0
            L_0x11a8:
                r8 = 6
                if (r7 >= r8) goto L_0x129a
                int r8 = f11676e
                r9 = r8 | 93
                r3 = 1
                int r9 = r9 << r3
                r8 = r8 ^ 93
                int r9 = r9 - r8
                int r8 = r9 % 128
                f11675d = r8
                r8 = 2
                int r9 = r9 % r8
                if (r9 == 0) goto L_0x120f
                r0 = r2[r7]
                java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                r2 = 0
                r1[r2] = r0     // Catch:{ all -> 0x0143 }
                r0 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0143 }
                if (r0 != 0) goto L_0x1205
                long r3 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)     // Catch:{ all -> 0x0143 }
                r6 = 0
                int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                r3 = 24
                int r6 = 24 - r0
                int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0143 }
                int r0 = r0 >> r3
                r3 = 52382(0xcc9e, float:7.3403E-41)
                int r3 = r3 - r0
                char r7 = (char) r3     // Catch:{ all -> 0x0143 }
                int r0 = android.graphics.Color.argb(r2, r2, r2, r2)     // Catch:{ all -> 0x0143 }
                int r8 = 1923 - r0
                byte r0 = (byte) r2     // Catch:{ all -> 0x0143 }
                byte r3 = (byte) r0     // Catch:{ all -> 0x0143 }
                byte[] r4 = $$a     // Catch:{ all -> 0x0143 }
                int r4 = r4.length     // Catch:{ all -> 0x0143 }
                byte r4 = (byte) r4     // Catch:{ all -> 0x0143 }
                r5 = 1
                java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0143 }
                n(r0, r3, r4, r9)     // Catch:{ all -> 0x0143 }
                r0 = r9[r2]     // Catch:{ all -> 0x0143 }
                r11 = r0
                java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r12 = new java.lang.Class[r5]     // Catch:{ all -> 0x0143 }
                r12[r2] = r36     // Catch:{ all -> 0x0143 }
                r9 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r10 = 0
                java.lang.Object r0 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0143 }
            L_0x1205:
                java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0143 }
                r2 = 0
                java.lang.Object r0 = r0.invoke(r2, r1)     // Catch:{ all -> 0x0143 }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0143 }
                throw r2
            L_0x120f:
                r8 = r2[r7]
                r3 = 1
                java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                r10 = 0
                r9[r10] = r8     // Catch:{ all -> 0x0143 }
                r8 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0143 }
                if (r8 != 0) goto L_0x1265
                int r8 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0143 }
                r10 = 16
                int r8 = r8 >> r10
                r11 = 24
                int r27 = 24 - r8
                int r8 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x0143 }
                r11 = 52382(0xcc9e, float:7.3403E-41)
                int r8 = r8 + r11
                char r8 = (char) r8     // Catch:{ all -> 0x0143 }
                int r11 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0143 }
                int r11 = r11 >> r10
                int r10 = r11 + 1923
                r11 = 0
                byte r12 = (byte) r11     // Catch:{ all -> 0x0143 }
                byte r15 = (byte) r12     // Catch:{ all -> 0x0143 }
                byte[] r3 = $$a     // Catch:{ all -> 0x0143 }
                int r3 = r3.length     // Catch:{ all -> 0x0143 }
                byte r3 = (byte) r3     // Catch:{ all -> 0x0143 }
                r44 = r2
                r11 = 1
                java.lang.Object[] r2 = new java.lang.Object[r11]     // Catch:{ all -> 0x0143 }
                n(r12, r15, r3, r2)     // Catch:{ all -> 0x0143 }
                r3 = 0
                r2 = r2[r3]     // Catch:{ all -> 0x0143 }
                r32 = r2
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r2 = new java.lang.Class[r11]     // Catch:{ all -> 0x0143 }
                r2[r3] = r36     // Catch:{ all -> 0x0143 }
                r30 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r31 = 0
                r28 = r8
                r29 = r10
                r33 = r2
                java.lang.Object r8 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
                goto L_0x1267
            L_0x1265:
                r44 = r2
            L_0x1267:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0143 }
                r2 = 0
                java.lang.Object r3 = r8.invoke(r2, r9)     // Catch:{ all -> 0x0143 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0143 }
                if (r3 == 0) goto L_0x128b
                int r2 = r3.length()
                if (r2 == 0) goto L_0x128b
                int r2 = f11676e
                r3 = r2 & 25
                r2 = r2 | 25
                int r3 = r3 + r2
                int r3 = r3 % 128
                f11675d = r3
                r2 = r0 & -266(0xfffffffffffffef6, float:NaN)
                r3 = r40
                r7 = r3 & 265(0x109, float:3.71E-43)
                r2 = r2 | r7
                goto L_0x129d
            L_0x128b:
                r3 = r40
                int r7 = r7 + 118
                r2 = r7 & -117(0xffffffffffffff8b, float:NaN)
                r7 = r7 | -117(0xffffffffffffff8b, float:NaN)
                int r7 = r7 + r2
                r40 = r3
                r2 = r44
                goto L_0x11a8
            L_0x129a:
                r3 = r40
                r2 = r0
            L_0x129d:
                if (r2 == r0) goto L_0x1311
                r7 = 5
                java.lang.Object[] r3 = new java.lang.Object[r7]
                r4 = 1
                int[] r5 = new int[r4]
                r6 = 0
                r3[r6] = r5
                int[] r7 = new int[r4]
                r3[r4] = r7
                int[] r4 = new int[r4]
                r8 = 4
                r3[r8] = r4
                int[] r7 = (int[]) r7
                r7[r6] = r0
                int[] r5 = (int[]) r5
                r5[r6] = r2
                r0 = 0
                r2 = 2
                r3[r2] = r0
                r2 = 3
                r3[r2] = r0
                int r0 = android.os.Process.myUid()
                int r2 = ~r0
                r4 = 965054944(0x398591e0, float:2.5476422E-4)
                r4 = r4 | r2
                int r4 = ~r4
                r5 = -1014293747(0xffffffffc38b1b0d, float:-278.21133)
                r4 = r4 | r5
                r6 = -965054945(0xffffffffc67a6e1f, float:-16027.53)
                r6 = r6 | r0
                int r6 = ~r6
                r4 = r4 | r6
                int r4 = r4 * -564
                r6 = 388074037(0x17218a35, float:5.2196348E-25)
                int r4 = r4 + r6
                r6 = -939819233(0xffffffffc7fb7f1f, float:-128766.24)
                r0 = r0 | r6
                int r0 = ~r0
                int r0 = r0 * 1128
                int r0 = r0 + r4
                r2 = r2 | r5
                int r2 = ~r2
                r4 = 25235712(0x1811100, float:4.741151E-38)
                r2 = r2 | r4
                int r2 = r2 * 564
                int r2 = r2 + r0
                r0 = 16
                r4 = r2 & 16
                r0 = r0 | r2
                int r4 = r4 + r0
                int r4 = r4 + r1
                int r0 = r4 << 13
                r1 = r4 & r0
                int r1 = ~r1
                r0 = r0 | r4
                r0 = r0 & r1
                int r1 = r0 >>> 17
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 4
                r1 = r3[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r3
            L_0x1311:
                r2 = 0
                int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
                int r8 = -r8
                int r8 = -r8
                r9 = r8 & 17
                r8 = r8 | 17
                int r9 = r9 + r8
                r8 = -16753963(0xffffffffff005ad5, float:-1.7061281E38)
                int r10 = android.graphics.Color.rgb(r2, r2, r2)
                int r8 = r8 - r10
                char r2 = (char) r8
                float r8 = android.view.ViewConfiguration.getScrollFriction()
                r10 = 0
                int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                int r8 = -r8
                r10 = r8 ^ 286(0x11e, float:4.01E-43)
                r8 = r8 & 286(0x11e, float:4.01E-43)
                r7 = 1
                int r8 = r8 << r7
                int r10 = r10 + r8
                java.lang.Object[] r8 = new java.lang.Object[r7]
                m(r9, r2, r10, r8)
                r2 = 0
                r8 = r8[r2]
                java.lang.String r8 = (java.lang.String) r8
                long r9 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)
                r11 = 0
                int r15 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                int r9 = -r15
                int r9 = ~r9
                r10 = 4
                int r12 = 4 - r9
                r9 = 48
                int r10 = android.text.TextUtils.lastIndexOf(r4, r9, r2, r2)
                int r9 = -r10
                int r9 = -r9
                r10 = r9 & 22523(0x57fb, float:3.1561E-41)
                r9 = r9 | 22523(0x57fb, float:3.1561E-41)
                int r10 = r10 + r9
                char r9 = (char) r10
                int r10 = android.graphics.Color.green(r2)
                int r10 = -r10
                r11 = r10 | 525(0x20d, float:7.36E-43)
                r7 = 1
                int r11 = r11 << r7
                r10 = r10 ^ 525(0x20d, float:7.36E-43)
                int r11 = r11 - r10
                java.lang.Object[] r10 = new java.lang.Object[r7]
                m(r12, r9, r11, r10)
                r9 = r10[r2]
                java.lang.String r9 = (java.lang.String) r9
                r10 = 2
                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0143 }
                r11[r7] = r9     // Catch:{ all -> 0x0143 }
                r11[r2] = r8     // Catch:{ all -> 0x0143 }
                r8 = -1088402540(0xffffffffbf204b94, float:-0.62615323)
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0143 }
                if (r8 != 0) goto L_0x13be
                r9 = 0
                int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r9)     // Catch:{ all -> 0x0143 }
                r9 = 24
                int r27 = r8 + 24
                int r8 = android.view.View.MeasureSpec.getMode(r2)     // Catch:{ all -> 0x0143 }
                char r8 = (char) r8     // Catch:{ all -> 0x0143 }
                int r9 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x0143 }
                int r9 = 1274 - r9
                byte r10 = (byte) r2     // Catch:{ all -> 0x0143 }
                byte r12 = (byte) r10     // Catch:{ all -> 0x0143 }
                byte[] r15 = $$a     // Catch:{ all -> 0x0143 }
                int r15 = r15.length     // Catch:{ all -> 0x0143 }
                byte r15 = (byte) r15     // Catch:{ all -> 0x0143 }
                r7 = 1
                java.lang.Object[] r2 = new java.lang.Object[r7]     // Catch:{ all -> 0x0143 }
                n(r10, r12, r15, r2)     // Catch:{ all -> 0x0143 }
                r10 = 0
                r2 = r2[r10]     // Catch:{ all -> 0x0143 }
                r32 = r2
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                r2 = 2
                java.lang.Class[] r12 = new java.lang.Class[r2]     // Catch:{ all -> 0x0143 }
                r12[r10] = r36     // Catch:{ all -> 0x0143 }
                r2 = 1
                r12[r2] = r36     // Catch:{ all -> 0x0143 }
                r30 = 1874530234(0x6fbb0fba, float:1.1578542E29)
                r31 = 0
                r28 = r8
                r29 = r9
                r33 = r12
                java.lang.Object r8 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
            L_0x13be:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0143 }
                r7 = 0
                java.lang.Object r8 = r8.invoke(r7, r11)     // Catch:{ all -> 0x0143 }
                java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0143 }
                long r7 = r8.longValue()     // Catch:{ all -> 0x0143 }
                r9 = 343014616(0x1471fcd8, float:1.2217255E-26)
                long r9 = (long) r9
                int r11 = java.lang.Thread.activeCount()
                r12 = 477(0x1dd, float:6.68E-43)
                r40 = r3
                long r2 = (long) r12
                long r2 = r2 * r9
                r12 = -475(0xfffffffffffffe25, float:NaN)
                r44 = r13
                long r12 = (long) r12
                long r12 = r12 * r7
                long r12 = r12 + r2
                r2 = -476(0xfffffffffffffe24, float:NaN)
                long r2 = (long) r2
                long r27 = r9 ^ r5
                long r27 = r27 | r7
                long r27 = r27 ^ r5
                long r7 = r7 ^ r5
                long r29 = r7 | r9
                long r14 = (long) r11
                long r29 = r29 | r14
                long r29 = r29 ^ r5
                long r27 = r27 | r29
                long r2 = r2 * r27
                long r2 = r2 + r12
                r11 = 952(0x3b8, float:1.334E-42)
                long r11 = (long) r11
                long r11 = r11 * r29
                long r11 = r11 + r2
                r2 = 476(0x1dc, float:6.67E-43)
                long r2 = (long) r2
                long r13 = r14 ^ r5
                long r7 = r7 | r13
                long r7 = r7 | r9
                long r7 = r7 ^ r5
                long r2 = r2 * r7
                long r2 = r2 + r11
                r7 = -1511753375(0xffffffffa5e47961, float:-3.9633945E-16)
                long r7 = (long) r7
                long r2 = r2 + r7
                r7 = 32
                long r8 = r2 >> r7
                int r7 = (int) r8
                r8 = 1611704209(0x6010a791, float:4.1693837E19)
                r9 = r8 | r40
                int r9 = ~r9
                r10 = -1783998420(0xffffffff95aa582c, float:-6.8801564E-26)
                r9 = r9 | r10
                r10 = 1246036675(0x4a4502c3, float:3227824.8)
                r11 = r10 | r40
                int r11 = ~r11
                r9 = r9 | r11
                int r9 = r9 * -1136
                r11 = 1738041050(0x679866da, float:1.439394E24)
                int r9 = r9 + r11
                r8 = r8 | r0
                int r8 = ~r8
                r10 = r10 | r0
                int r10 = ~r10
                r8 = r8 | r10
                r10 = -1611704210(0xffffffff9fef586e, float:-1.0136673E-19)
                r10 = r40 | r10
                r11 = -1073742466(0xffffffffbffffd7e, float:-1.9999235)
                r11 = r40 | r11
                int r11 = ~r11
                r8 = r8 | r11
                int r8 = r8 * -568
                int r8 = r8 + r9
                int r9 = ~r10
                r10 = -1246036676(0xffffffffb5bafd3c, float:-1.3931781E-6)
                r10 = r40 | r10
                int r10 = ~r10
                r9 = r9 | r10
                r10 = 1783998419(0x6a55a7d3, float:6.457343E25)
                r10 = r10 | r0
                int r10 = ~r10
                r9 = r9 | r10
                int r9 = r9 * 568
                int r9 = r9 + r8
                r7 = r7 & r9
                int r3 = (int) r2
                r2 = -1122161486(0xffffffffbd1d2cb2, float:-0.038372703)
                r8 = r2 | r0
                int r8 = r8 * -859
                r9 = 1051529642(0x3ead11aa, float:0.3380254)
                int r8 = r8 + r9
                r2 = r40 | r2
                int r2 = ~r2
                r9 = 1390924637(0x52e7d35d, float:4.97841766E11)
                r9 = r9 | r0
                int r9 = ~r9
                r2 = r2 | r9
                int r2 = r2 * 859
                int r2 = r2 + r8
                r8 = 315064924(0x12c7825c, float:1.2590802E-27)
                r8 = r8 | r40
                int r8 = ~r8
                r9 = 1075859713(0x40205101, float:2.504944)
                r8 = r8 | r9
                int r8 = r8 * 859
                int r8 = r8 + r2
                r2 = r3 & r8
                r3 = r7 ^ r2
                r2 = r2 & r7
                r2 = r2 | r3
                if (r2 == 0) goto L_0x1494
                int r2 = f11676e
                r3 = r2 ^ 73
                r2 = r2 & 73
                r7 = 1
                int r2 = r2 << r7
                int r3 = r3 + r2
                int r3 = r3 % 128
                f11675d = r3
                r2 = r0 & -261(0xfffffffffffffefb, float:NaN)
                r3 = r40
                r8 = r3 & 260(0x104, float:3.64E-43)
                r2 = r2 | r8
                r7 = r2
                goto L_0x15e4
            L_0x1494:
                r3 = r40
                r2 = 0
                int r8 = android.view.View.resolveSize(r2, r2)
                r9 = r8 | 13
                r7 = 1
                int r9 = r9 << r7
                r8 = r8 ^ 13
                int r9 = r9 - r8
                r8 = 48
                int r10 = android.text.TextUtils.indexOf(r4, r8)
                r8 = -1
                int r10 = -1 - r10
                char r8 = (char) r10
                long r10 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)
                r12 = 0
                int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                int r2 = -r2
                int r2 = -r2
                r10 = r2 & 531(0x213, float:7.44E-43)
                r2 = r2 | 531(0x213, float:7.44E-43)
                int r10 = r10 + r2
                r2 = 1
                java.lang.Object[] r7 = new java.lang.Object[r2]
                m(r9, r8, r10, r7)
                r8 = 0
                r7 = r7[r8]
                java.lang.String r7 = (java.lang.String) r7
                int r9 = android.view.ViewConfiguration.getEdgeSlop()
                r10 = 16
                int r9 = r9 >> r10
                r10 = 9
                r11 = r9 ^ 9
                r9 = r9 & r10
                int r9 = r9 << r2
                int r11 = r11 + r9
                int r9 = android.text.TextUtils.getOffsetBefore(r4, r8)
                char r9 = (char) r9
                r10 = 48
                int r12 = android.text.TextUtils.indexOf(r4, r10)
                r10 = r12 ^ 545(0x221, float:7.64E-43)
                r12 = r12 & 545(0x221, float:7.64E-43)
                int r12 = r12 << r2
                int r10 = r10 + r12
                java.lang.Object[] r12 = new java.lang.Object[r2]
                m(r11, r9, r10, r12)
                r9 = r12[r8]
                java.lang.String r9 = (java.lang.String) r9
                r10 = 2
                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0143 }
                r11[r2] = r9     // Catch:{ all -> 0x0143 }
                r11[r8] = r7     // Catch:{ all -> 0x0143 }
                r7 = -1088402540(0xffffffffbf204b94, float:-0.62615323)
                java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0143 }
                if (r7 != 0) goto L_0x153d
                int r7 = android.view.KeyEvent.normalizeMetaState(r8)     // Catch:{ all -> 0x0143 }
                r9 = 24
                int r27 = r7 + 24
                r7 = 0
                float r9 = android.util.TypedValue.complexToFraction(r8, r7, r7)     // Catch:{ all -> 0x0143 }
                int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                char r7 = (char) r9     // Catch:{ all -> 0x0143 }
                int r9 = android.graphics.Color.red(r8)     // Catch:{ all -> 0x0143 }
                int r9 = r9 + 1274
                byte r10 = (byte) r8     // Catch:{ all -> 0x0143 }
                byte r12 = (byte) r10     // Catch:{ all -> 0x0143 }
                byte[] r13 = $$a     // Catch:{ all -> 0x0143 }
                int r13 = r13.length     // Catch:{ all -> 0x0143 }
                byte r13 = (byte) r13     // Catch:{ all -> 0x0143 }
                r2 = 1
                java.lang.Object[] r14 = new java.lang.Object[r2]     // Catch:{ all -> 0x0143 }
                n(r10, r12, r13, r14)     // Catch:{ all -> 0x0143 }
                r10 = r14[r8]     // Catch:{ all -> 0x0143 }
                r32 = r10
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                r10 = 2
                java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x0143 }
                r12[r8] = r36     // Catch:{ all -> 0x0143 }
                r2 = 1
                r12[r2] = r36     // Catch:{ all -> 0x0143 }
                r30 = 1874530234(0x6fbb0fba, float:1.1578542E29)
                r31 = 0
                r28 = r7
                r29 = r9
                r33 = r12
                java.lang.Object r7 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
            L_0x153d:
                java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0143 }
                r8 = 0
                java.lang.Object r7 = r7.invoke(r8, r11)     // Catch:{ all -> 0x0143 }
                java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0143 }
                long r7 = r7.longValue()     // Catch:{ all -> 0x0143 }
                r9 = -685540437(0xffffffffd7237bab, float:-1.79751545E14)
                long r9 = (long) r9
                r11 = -183(0xffffffffffffff49, float:NaN)
                long r11 = (long) r11
                long r11 = r11 * r9
                r13 = 185(0xb9, float:2.59E-43)
                long r13 = (long) r13
                long r13 = r13 * r7
                long r13 = r13 + r11
                r11 = 184(0xb8, float:2.58E-43)
                long r11 = (long) r11
                long r27 = r9 ^ r5
                long r29 = r27 | r7
                long r29 = r29 ^ r5
                long r31 = r44 | r7
                long r31 = r31 ^ r5
                long r29 = r29 | r31
                long r29 = r29 * r11
                long r29 = r29 + r13
                r13 = -184(0xffffffffffffff48, float:NaN)
                long r13 = (long) r13
                long r7 = r7 ^ r5
                long r7 = r7 | r9
                long r7 = r7 ^ r5
                long r7 = r42 | r7
                long r13 = r13 * r7
                long r13 = r13 + r29
                long r7 = r27 | r44
                long r7 = r7 ^ r5
                long r11 = r11 * r7
                long r11 = r11 + r13
                r7 = -483198322(0xffffffffe332fa8e, float:-3.3015748E21)
                long r7 = (long) r7
                long r11 = r11 + r7
                r7 = 32
                long r8 = r11 >> r7
                int r7 = (int) r8
                r8 = 132229725(0x7e1aa5d, float:3.3954368E-34)
                r8 = r8 | r3
                r9 = 1340713821(0x4fe9ab5d, float:7.8406436E9)
                r9 = r9 | r3
                int r9 = ~r9
                int r9 = r9 * 52
                r10 = -2003401110(0xffffffff8896866a, float:-9.059397E-34)
                int r9 = r9 + r10
                r10 = -1304996686(0xffffffffb23754b2, float:-1.0671259E-8)
                r10 = r10 | r3
                int r10 = ~r10
                r13 = 1208484096(0x48080100, float:139268.0)
                r10 = r10 | r13
                int r8 = ~r8
                r8 = r8 | r10
                int r8 = r8 * -52
                int r8 = r8 + r9
                r9 = -132229726(0xfffffffff81e55a2, float:-1.2845621E34)
                r9 = r9 | r3
                int r9 = ~r9
                r10 = 35717136(0x2210010, float:1.182843E-37)
                r9 = r9 | r10
                int r9 = r9 * 52
                int r9 = r9 + r8
                r7 = r7 & r9
                int r8 = (int) r11
                int r9 = android.os.Process.myPid()
                int r10 = ~r9
                r11 = -2000689917(0xffffffff88bfe503, float:-1.1549235E-33)
                r10 = r10 | r11
                int r10 = ~r10
                r12 = 857050969(0x33158f59, float:3.482214E-8)
                r10 = r10 | r12
                int r10 = r10 * -235
                r13 = -339501809(0xffffffffebc39d0f, float:-4.7296445E26)
                int r10 = r10 + r13
                r11 = r11 | r9
                int r11 = ~r11
                r11 = r11 | r12
                int r11 = r11 * -470
                int r11 = r11 + r10
                r10 = -1145049253(0xffffffffbbbfef5b, float:-0.005857391)
                r9 = r9 | r10
                int r9 = ~r9
                r10 = 1410305(0x158501, float:1.976258E-39)
                r9 = r9 | r10
                int r9 = r9 * 235
                int r9 = r9 + r11
                r8 = r8 & r9
                r9 = r7 ^ r8
                r7 = r7 & r8
                r7 = r7 | r9
                if (r7 == 0) goto L_0x15e3
                r7 = r0 ^ 261(0x105, float:3.66E-43)
                goto L_0x15e4
            L_0x15e3:
                r7 = r0
            L_0x15e4:
                if (r7 == r0) goto L_0x1667
                int r3 = f11675d
                int r3 = r3 + 97
                int r3 = r3 % 128
                f11676e = r3
                r3 = 5
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r2 = 1
                int[] r3 = new int[r2]
                r6 = 0
                r4[r6] = r3
                int[] r8 = new int[r2]
                r4[r2] = r8
                int[] r9 = new int[r2]
                r2 = 4
                r4[r2] = r9
                int[] r8 = (int[]) r8
                r8[r6] = r0
                int[] r3 = (int[]) r3
                r3[r6] = r7
                r0 = 0
                r2 = 2
                r4[r2] = r0
                r2 = 3
                r4[r2] = r0
                java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
                long r2 = r0.totalMemory()
                int r0 = (int) r2
                int r2 = ~r0
                r3 = 1046837774(0x3e657a0e, float:0.22409841)
                r3 = r3 | r2
                int r3 = ~r3
                int r3 = r3 * -560
                r6 = 1920928513(0x727f0b01, float:5.0516467E30)
                int r3 = r3 + r6
                r6 = 1064795902(0x3f777efe, float:0.9667815)
                r0 = r0 | r6
                int r0 = ~r0
                int r0 = r0 * -560
                int r0 = r0 + r3
                r3 = -997598973(0xffffffffc489d903, float:-1102.7816)
                r2 = r2 | r3
                int r2 = ~r2
                r3 = 979640844(0x3a64220c, float:8.702583E-4)
                r2 = r2 | r3
                r3 = 560(0x230, float:7.85E-43)
                r6 = 16
                int r0 = android.support.v4.media.session.h.k(r2, r3, r0, r6)
                int r0 = -r0
                int r0 = -r0
                r2 = r1 & r0
                r0 = r0 | r1
                int r2 = r2 + r0
                int r0 = r2 << 13
                int r1 = ~r0
                r1 = r1 & r2
                int r2 = ~r2
                r0 = r0 & r2
                r0 = r0 | r1
                int r1 = r0 >>> 17
                r0 = r0 ^ r1
                r1 = 5
                int r1 = r0 << 5
                r0 = r0 ^ r1
                r1 = 4
                r1 = r4[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                int r0 = f11676e
                r1 = 3
                r2 = r0 ^ 3
                r0 = r0 & r1
                r1 = 1
                int r0 = r0 << r1
                int r2 = r2 + r0
                int r2 = r2 % 128
                f11675d = r2
                return r4
            L_0x1667:
                r7 = 914966534(0x36894806, float:4.091303E-6)
                java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0143 }
                if (r7 != 0) goto L_0x16aa
                r8 = 0
                int r7 = android.text.TextUtils.indexOf(r4, r4, r8)     // Catch:{ all -> 0x0143 }
                r9 = 24
                int r27 = r7 + 24
                int r7 = android.text.TextUtils.getCapsMode(r4, r8, r8)     // Catch:{ all -> 0x0143 }
                r9 = 61914(0xf1da, float:8.676E-41)
                int r9 = r9 - r7
                char r7 = (char) r9     // Catch:{ all -> 0x0143 }
                int r9 = android.view.View.MeasureSpec.getSize(r8)     // Catch:{ all -> 0x0143 }
                int r9 = r9 + 411
                byte r10 = (byte) r8     // Catch:{ all -> 0x0143 }
                byte r11 = (byte) r10     // Catch:{ all -> 0x0143 }
                r2 = 1
                int r12 = r11 + 1
                byte r12 = (byte) r12     // Catch:{ all -> 0x0143 }
                java.lang.Object[] r13 = new java.lang.Object[r2]     // Catch:{ all -> 0x0143 }
                n(r10, r11, r12, r13)     // Catch:{ all -> 0x0143 }
                r10 = r13[r8]     // Catch:{ all -> 0x0143 }
                r32 = r10
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x0143 }
                r30 = -435024856(0xffffffffe6120c28, float:-1.7242244E23)
                r31 = 0
                r28 = r7
                r29 = r9
                r33 = r10
                java.lang.Object r7 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
            L_0x16aa:
                java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0143 }
                r8 = 0
                java.lang.Object r7 = r7.invoke(r8, r8)     // Catch:{ all -> 0x0143 }
                java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0143 }
                long r7 = r7.longValue()     // Catch:{ all -> 0x0143 }
                r9 = 636221652(0x25ebf8d4, float:4.0934614E-16)
                long r9 = (long) r9
                r11 = -112(0xffffffffffffff90, float:NaN)
                long r11 = (long) r11
                long r13 = r11 * r9
                long r11 = r11 * r7
                long r11 = r11 + r13
                r13 = 226(0xe2, float:3.17E-43)
                long r13 = (long) r13
                long r27 = r7 ^ r5
                long r29 = r27 | r44
                long r31 = r29 ^ r5
                long r31 = r9 | r31
                long r13 = r13 * r31
                long r13 = r13 + r11
                r11 = -113(0xffffffffffffff8f, float:NaN)
                long r11 = (long) r11
                long r31 = r9 ^ r5
                long r7 = r31 | r7
                long r7 = r7 ^ r5
                long r31 = r31 | r42
                long r31 = r31 ^ r5
                long r7 = r7 | r31
                long r9 = r29 | r9
                long r9 = r9 ^ r5
                long r7 = r7 | r9
                long r11 = r11 * r7
                long r11 = r11 + r13
                r7 = 113(0x71, float:1.58E-43)
                long r7 = (long) r7
                long r9 = r27 | r42
                long r9 = r9 ^ r5
                long r7 = r7 * r9
                long r7 = r7 + r11
                r9 = 1101711786(0x41aac9aa, float:21.348469)
                long r9 = (long) r9
                long r7 = r7 + r9
                r9 = 32
                long r10 = r7 >> r9
                int r9 = (int) r10
                int r10 = java.lang.Thread.activeCount()
                int r10 = ~r10
                r11 = 2029932487(0x78fe4fc7, float:4.126442E34)
                r11 = r11 | r10
                int r11 = ~r11
                r12 = -2046779344(0xffffffff8600a030, float:-2.4191811E-35)
                r11 = r11 | r12
                int r11 = r11 * -241
                r12 = 370421688(0x16142fb8, float:1.1970402E-25)
                int r11 = r11 + r12
                r12 = -16846857(0xfffffffffefeeff7, float:-1.6943494E38)
                r10 = r10 | r12
                int r10 = ~r10
                r12 = 1218970946(0x48a80542, float:344106.06)
                r10 = r10 | r12
                int r10 = r10 * 241
                int r10 = r10 + r11
                r9 = r9 & r10
                int r8 = (int) r7
                r7 = -275892705(0xffffffffef8e361f, float:-8.80246E28)
                r7 = r7 | r3
                int r7 = ~r7
                r10 = 274841696(0x1061c060, float:4.4521626E-29)
                r7 = r7 | r10
                r10 = 1713119114(0x661c1f8a, float:1.8431774E23)
                r11 = r10 | r3
                int r11 = ~r11
                r7 = r7 | r11
                r11 = -1712068107(0xffffffff99f3e9f5, float:-2.5220106E-23)
                r11 = r11 | r0
                int r11 = ~r11
                r7 = r7 | r11
                int r7 = r7 * -84
                r11 = -1905160647(0xffffffff8e718e39, float:-2.9774021E-30)
                int r7 = r7 + r11
                r10 = r10 | r0
                int r10 = ~r10
                r11 = 275892704(0x1071c9e0, float:4.7684388E-29)
                r10 = r10 | r11
                r11 = -1713119115(0xffffffff99e3e075, float:-2.3561907E-23)
                r11 = r11 | r3
                int r11 = ~r11
                r10 = r10 | r11
                int r10 = r10 * -84
                int r10 = r10 + r7
                r7 = 1712068106(0x660c160a, float:1.6538446E23)
                r7 = r7 | r11
                int r7 = r7 * 84
                int r7 = r7 + r10
                r7 = r7 & r8
                r8 = r9 ^ r7
                r7 = r7 & r9
                r7 = r7 | r8
                r2 = 1
                if (r7 != r2) goto L_0x17af
                r7 = 5
                java.lang.Object[] r3 = new java.lang.Object[r7]
                int[] r4 = new int[r2]
                r5 = 0
                r3[r5] = r4
                int[] r6 = new int[r2]
                r3[r2] = r6
                int[] r2 = new int[r2]
                r7 = 4
                r3[r7] = r2
                int[] r6 = (int[]) r6
                r6[r5] = r0
                int[] r4 = (int[]) r4
                r4[r5] = r0
                r0 = 0
                r2 = 2
                r3[r2] = r0
                r2 = 3
                r3[r2] = r0
                long r4 = android.os.SystemClock.uptimeMillis()
                int r0 = (int) r4
                int r0 = ~r0
                r2 = 70033333(0x42c9fb5, float:2.0291837E-36)
                r0 = r0 | r2
                int r0 = ~r0
                r2 = 2886817(0x2c0ca1, float:4.045292E-39)
                r2 = r2 | r0
                int r2 = r2 * -374
                r4 = 1785915151(0x6a72e70f, float:7.34128E25)
                int r2 = r2 + r4
                r4 = 67146516(0x4009314, float:1.5113863E-36)
                r0 = r0 | r4
                r4 = 374(0x176, float:5.24E-43)
                int r0 = android.support.v4.media.session.h.k(r0, r4, r2, r1)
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
                r1 = 5
                int r1 = r0 << 5
                r0 = r0 ^ r1
                r1 = 4
                r1 = r3[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r3
            L_0x17af:
                r2 = 0
                r7 = 1
                java.lang.Integer r8 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0143 }
                java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x0143 }
                r9[r2] = r8     // Catch:{ all -> 0x0143 }
                r8 = -1061919337(0xffffffffc0b46597, float:-5.637401)
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0143 }
                if (r8 != 0) goto L_0x1808
                int r8 = android.os.Process.getThreadPriority(r2)     // Catch:{ all -> 0x0143 }
                r10 = 20
                int r8 = r8 + r10
                r10 = 6
                int r8 = r8 >> r10
                r10 = 24
                int r27 = r8 + 24
                long r10 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)     // Catch:{ all -> 0x0143 }
                r12 = 0
                int r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                r7 = 1
                int r8 = r8 + r7
                char r8 = (char) r8     // Catch:{ all -> 0x0143 }
                int r10 = android.os.Process.myPid()     // Catch:{ all -> 0x0143 }
                int r10 = r10 >> 22
                int r10 = 1178 - r10
                byte r11 = (byte) r2     // Catch:{ all -> 0x0143 }
                byte r12 = (byte) r11     // Catch:{ all -> 0x0143 }
                r13 = 3
                int r14 = r12 + 3
                byte r13 = (byte) r14     // Catch:{ all -> 0x0143 }
                java.lang.Object[] r14 = new java.lang.Object[r7]     // Catch:{ all -> 0x0143 }
                n(r11, r12, r13, r14)     // Catch:{ all -> 0x0143 }
                r11 = r14[r2]     // Catch:{ all -> 0x0143 }
                r32 = r11
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r11 = new java.lang.Class[r7]     // Catch:{ all -> 0x0143 }
                java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0143 }
                r11[r2] = r12     // Catch:{ all -> 0x0143 }
                r30 = 271524281(0x102f21b9, float:3.4538644E-29)
                r31 = 0
                r28 = r8
                r29 = r10
                r33 = r11
                java.lang.Object r8 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
            L_0x1808:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0143 }
                r2 = 0
                java.lang.Object r8 = r8.invoke(r2, r9)     // Catch:{ all -> 0x0143 }
                java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0143 }
                long r8 = r8.longValue()     // Catch:{ all -> 0x0143 }
                r2 = 621270219(0x2507d4cb, float:1.178148E-16)
                long r10 = (long) r2
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r12 = r2.maxMemory()
                int r2 = (int) r12
                r12 = -751(0xfffffffffffffd11, float:NaN)
                long r12 = (long) r12
                long r14 = r12 * r10
                long r27 = r12 * r8
                long r27 = r27 + r14
                r14 = 1504(0x5e0, float:2.108E-42)
                long r14 = (long) r14
                long r29 = r10 ^ r5
                long r31 = r8 ^ r5
                long r46 = r29 | r31
                long r46 = r46 ^ r5
                r48 = r8
                long r7 = (long) r2
                long r50 = r29 | r7
                long r50 = r50 ^ r5
                long r46 = r46 | r50
                long r46 = r46 * r14
                long r46 = r46 + r27
                r2 = -1504(0xfffffffffffffa20, float:NaN)
                r50 = r14
                long r14 = (long) r2
                long r27 = r29 | r48
                long r7 = r27 | r7
                long r7 = r7 ^ r5
                long r7 = r7 * r14
                long r7 = r7 + r46
                r2 = 752(0x2f0, float:1.054E-42)
                r46 = r14
                long r14 = (long) r2
                long r27 = r27 ^ r5
                long r9 = r31 | r10
                long r9 = r9 ^ r5
                long r9 = r27 | r9
                long r9 = r9 * r14
                long r9 = r9 + r7
                r2 = -1887313000(0xffffffff8f81e398, float:-1.2808048E-29)
                long r7 = (long) r2
                long r9 = r9 + r7
                r2 = 32
                long r7 = r9 >> r2
                int r2 = (int) r7
                r7 = 1115793194(0x4281a72a, float:64.82649)
                int r7 = android.support.v4.media.session.h.i(r7)
                r8 = -229917702(0xfffffffff24bbbfa, float:-4.0353732E30)
                r11 = r8 | r7
                int r11 = ~r11
                r27 = 1245861280(0x4a4255a0, float:3183976.0)
                r11 = r27 | r11
                int r11 = r11 * 398
                r27 = -1852829596(0xffffffff91901064, float:-2.2729296E-28)
                int r11 = r11 + r27
                int r7 = ~r7
                r7 = r7 | r8
                int r7 = ~r7
                r8 = 1245861280(0x4a4255a0, float:3183976.0)
                r7 = r7 | r8
                int r7 = r7 * 398
                int r7 = r7 + r11
                r2 = r2 & r7
                int r7 = (int) r9
                int r8 = android.os.Process.myUid()
                int r9 = ~r8
                r10 = -1274959254(0xffffffffb401aa6a, float:-1.2076057E-7)
                r9 = r9 | r10
                int r9 = r9 * 1324
                r10 = 818885255(0x30cf3287, float:1.5075593E-9)
                int r9 = r9 + r10
                r10 = -195970453(0xfffffffff451ba6b, float:-6.646552E31)
                r10 = r10 | r8
                int r10 = ~r10
                r11 = -1241255958(0xffffffffb603efea, float:-1.966017E-6)
                r8 = r8 | r11
                int r8 = ~r8
                r8 = r8 | r10
                r10 = -1324(0xfffffffffffffad4, float:NaN)
                r11 = -2132206698(0xffffffff80e91b96, float:-2.1407567E-38)
                int r8 = android.support.v4.media.session.h.k(r8, r10, r9, r11)
                r7 = r7 & r8
                r8 = r2 ^ r7
                r2 = r2 & r7
                r2 = r2 | r8
                if (r2 == 0) goto L_0x18c0
                r2 = r0 & 220(0xdc, float:3.08E-43)
                int r2 = ~r2
                r7 = r0 | 220(0xdc, float:3.08E-43)
                r2 = r2 & r7
                goto L_0x18c1
            L_0x18c0:
                r2 = r0
            L_0x18c1:
                if (r2 == r0) goto L_0x1928
                r7 = 5
                java.lang.Object[] r3 = new java.lang.Object[r7]
                r4 = 1
                int[] r5 = new int[r4]
                r6 = 0
                r3[r6] = r5
                int[] r7 = new int[r4]
                r3[r4] = r7
                int[] r4 = new int[r4]
                r8 = 4
                r3[r8] = r4
                int[] r7 = (int[]) r7
                r7[r6] = r0
                int[] r5 = (int[]) r5
                r5[r6] = r2
                r0 = 0
                r2 = 2
                r3[r2] = r0
                r2 = 3
                r3[r2] = r0
                long r4 = android.os.Process.getElapsedCpuTime()
                int r0 = (int) r4
                int r2 = ~r0
                r4 = -917645657(0xffffffffc94dd6a7, float:-843114.44)
                r4 = r4 | r2
                int r4 = ~r4
                r5 = 868406854(0x33c2d646, float:9.072805E-8)
                r4 = r4 | r5
                int r4 = r4 * -865
                r6 = -1203565744(0xffffffffb8430b50, float:-4.650216E-5)
                int r4 = r4 + r6
                r6 = 917645656(0x36b22958, float:5.3096264E-6)
                r0 = r0 | r6
                int r0 = ~r0
                int r0 = r0 * 865
                int r0 = r0 + r4
                r4 = r5 | r2
                int r4 = ~r4
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r4
                int r2 = r2 * 865
                int r2 = r2 + r0
                int r2 = r2 + 16
                int r2 = r2 + r1
                int r0 = r2 << 13
                int r1 = ~r0
                r1 = r1 & r2
                int r2 = ~r2
                r0 = r0 & r2
                r0 = r0 | r1
                int r1 = r0 >>> 17
                r0 = r0 ^ r1
                r1 = 5
                int r1 = r0 << 5
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 4
                r1 = r3[r1]
                int[] r1 = (int[]) r1
                r2 = 0
                r1[r2] = r0
                return r3
            L_0x1928:
                r2 = 0
                int r8 = android.text.TextUtils.getOffsetBefore(r4, r2)
                r9 = r8 | 23
                r7 = 1
                int r9 = r9 << r7
                r8 = r8 ^ 23
                int r9 = r9 - r8
                int r8 = android.os.Process.getThreadPriority(r2)
                r10 = 20
                r11 = r8 ^ 20
                r8 = r8 & r10
                int r8 = r8 << r7
                int r11 = r11 + r8
                r8 = 6
                int r10 = r11 >> 6
                r8 = 53817(0xd239, float:7.5414E-41)
                int r10 = r10 + r8
                char r8 = (char) r10
                int r10 = android.view.KeyEvent.normalizeMetaState(r2)
                int r10 = -r10
                int r10 = -r10
                r11 = r10 & 308(0x134, float:4.32E-43)
                r10 = r10 | 308(0x134, float:4.32E-43)
                int r11 = r11 + r10
                r7 = 1
                java.lang.Object[] r10 = new java.lang.Object[r7]
                m(r9, r8, r11, r10)
                r8 = r10[r2]
                java.lang.String r8 = (java.lang.String) r8
                java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x0143 }
                r9[r2] = r8     // Catch:{ all -> 0x0143 }
                r8 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0143 }
                if (r8 != 0) goto L_0x19ae
                r10 = 0
                int r8 = android.widget.ExpandableListView.getPackedPositionType(r10)     // Catch:{ all -> 0x0143 }
                r10 = 24
                int r27 = r8 + 24
                int r8 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ all -> 0x0143 }
                r10 = 52382(0xcc9e, float:7.3403E-41)
                int r8 = r8 + r10
                char r8 = (char) r8     // Catch:{ all -> 0x0143 }
                int r10 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0143 }
                r11 = 16
                int r10 = r10 >> r11
                int r10 = r10 + 1923
                byte r11 = (byte) r2     // Catch:{ all -> 0x0143 }
                byte r7 = (byte) r11     // Catch:{ all -> 0x0143 }
                byte[] r2 = $$a     // Catch:{ all -> 0x0143 }
                int r2 = r2.length     // Catch:{ all -> 0x0143 }
                byte r2 = (byte) r2     // Catch:{ all -> 0x0143 }
                r48 = r14
                r14 = 1
                java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x0143 }
                n(r11, r7, r2, r15)     // Catch:{ all -> 0x0143 }
                r2 = 0
                r7 = r15[r2]     // Catch:{ all -> 0x0143 }
                r32 = r7
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r7 = new java.lang.Class[r14]     // Catch:{ all -> 0x0143 }
                r7[r2] = r36     // Catch:{ all -> 0x0143 }
                r30 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r31 = 0
                r28 = r8
                r29 = r10
                r33 = r7
                java.lang.Object r8 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
                goto L_0x19b0
            L_0x19ae:
                r48 = r14
            L_0x19b0:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0143 }
                r2 = 0
                java.lang.Object r7 = r8.invoke(r2, r9)     // Catch:{ all -> 0x0143 }
                if (r7 == 0) goto L_0x1ae5
                r2 = 2
                java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x0143 }
                r2 = 42
                java.lang.Integer r9 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0143 }
                r2 = 1
                r8[r2] = r9     // Catch:{ all -> 0x0143 }
                r9 = 0
                r8[r9] = r7     // Catch:{ all -> 0x0143 }
                r7 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0143 }
                if (r7 != 0) goto L_0x1a14
                int r7 = android.text.TextUtils.indexOf(r4, r4, r9, r9)     // Catch:{ all -> 0x0143 }
                r10 = 24
                int r27 = 24 - r7
                r7 = 48
                int r10 = android.text.TextUtils.indexOf(r4, r7, r9)     // Catch:{ all -> 0x0143 }
                r2 = 1
                int r10 = r10 + r2
                char r10 = (char) r10     // Catch:{ all -> 0x0143 }
                int r11 = android.text.TextUtils.lastIndexOf(r4, r7, r9, r9)     // Catch:{ all -> 0x0143 }
                int r7 = 688 - r11
                byte r11 = (byte) r9     // Catch:{ all -> 0x0143 }
                byte r14 = (byte) r11     // Catch:{ all -> 0x0143 }
                byte[] r15 = $$a     // Catch:{ all -> 0x0143 }
                int r15 = r15.length     // Catch:{ all -> 0x0143 }
                byte r15 = (byte) r15     // Catch:{ all -> 0x0143 }
                r2 = 1
                java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x0143 }
                n(r11, r14, r15, r9)     // Catch:{ all -> 0x0143 }
                r11 = 0
                r9 = r9[r11]     // Catch:{ all -> 0x0143 }
                r32 = r9
                java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x0143 }
                r9 = 2
                java.lang.Class[] r14 = new java.lang.Class[r9]     // Catch:{ all -> 0x0143 }
                r14[r11] = r36     // Catch:{ all -> 0x0143 }
                java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0143 }
                r2 = 1
                r14[r2] = r9     // Catch:{ all -> 0x0143 }
                r30 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r31 = 0
                r28 = r10
                r29 = r7
                r33 = r14
                java.lang.Object r7 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x0143 }
            L_0x1a14:
                java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0143 }
                r9 = 0
                java.lang.Object r7 = r7.invoke(r9, r8)     // Catch:{ all -> 0x0143 }
                java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0143 }
                long r7 = r7.longValue()     // Catch:{ all -> 0x0143 }
                r9 = 725824544(0x2b433420, float:6.9350255E-13)
                long r9 = (long) r9
                r11 = 375(0x177, float:5.25E-43)
                long r14 = (long) r11
                long r14 = r14 * r9
                r11 = -747(0xfffffffffffffd15, float:NaN)
                r40 = r3
                long r2 = (long) r11
                long r2 = r2 * r7
                long r2 = r2 + r14
                r11 = -374(0xfffffffffffffe8a, float:NaN)
                long r14 = (long) r11
                long r27 = r9 ^ r5
                long r30 = r27 | r7
                long r30 = r30 ^ r5
                long r32 = r44 | r9
                long r32 = r32 ^ r5
                long r30 = r30 | r32
                long r14 = r14 * r30
                long r14 = r14 + r2
                r2 = 748(0x2ec, float:1.048E-42)
                long r2 = (long) r2
                long r7 = r7 ^ r5
                long r9 = r9 | r7
                long r9 = r9 ^ r5
                long r2 = r2 * r9
                long r2 = r2 + r14
                r9 = 374(0x176, float:5.24E-43)
                long r9 = (long) r9
                long r7 = r27 | r7
                long r7 = r7 ^ r5
                long r7 = r7 | r32
                long r9 = r9 * r7
                long r9 = r9 + r2
                r2 = 911823003(0x3659509b, float:3.2382438E-6)
                long r2 = (long) r2
                long r9 = r9 + r2
                r2 = 32
                long r7 = r9 >> r2
                int r2 = (int) r7
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r7 = r3.totalMemory()
                int r3 = (int) r7
                int r7 = ~r3
                r8 = -758079171(0xffffffffd2d0a13d, float:-4.48029164E11)
                r11 = r8 | r7
                int r11 = ~r11
                r14 = -679147241(0xffffffffd7850917, float:-2.92548174E14)
                r15 = r14 | r3
                int r15 = ~r15
                r11 = r11 | r15
                r15 = 679147240(0x287af6e8, float:1.3931327E-14)
                r8 = r7 | r15
                int r8 = ~r8
                r8 = r8 | r11
                int r8 = r8 * 959
                r11 = -552640471(0xffffffffdf0f6029, float:-1.0331303E19)
                int r8 = r8 + r11
                r7 = r7 | r14
                int r7 = ~r7
                r11 = -758079171(0xffffffffd2d0a13d, float:-4.48029164E11)
                r11 = r11 | r3
                int r11 = ~r11
                r7 = r7 | r11
                r3 = r3 | r15
                int r3 = ~r3
                r3 = r3 | r7
                int r3 = r3 * 959
                int r3 = r3 + r8
                r2 = r2 & r3
                int r3 = (int) r9
                java.lang.Runtime r7 = java.lang.Runtime.getRuntime()
                long r7 = r7.freeMemory()
                int r8 = (int) r7
                int r7 = ~r8
                r9 = 1006239103(0x3bf9fd7f, float:0.007629096)
                r9 = r9 | r7
                int r9 = ~r9
                r10 = -575144278(0xffffffffddb7feaa, float:-1.65727766E18)
                r10 = r10 | r8
                int r10 = ~r10
                r9 = r9 | r10
                r10 = -107521(0xfffffffffffe5bff, float:NaN)
                r10 = r10 | r8
                int r10 = ~r10
                r9 = r9 | r10
                int r9 = r9 * 765
                r10 = 1899378387(0x713636d3, float:9.022808E29)
                int r9 = r9 + r10
                r10 = 431094826(0x19b1fc2a, float:1.840322E-23)
                r11 = r10 | r7
                int r11 = ~r11
                r14 = -1006239104(0xffffffffc4060280, float:-536.03906)
                r11 = r11 | r14
                int r11 = r11 * 1530
                int r11 = r11 + r9
                r8 = r8 | r10
                int r8 = ~r8
                r9 = -107521(0xfffffffffffe5bff, float:NaN)
                r7 = r7 | r9
                int r7 = ~r7
                r7 = r7 | r8
                int r7 = r7 * 765
                int r7 = r7 + r11
                r3 = r3 & r7
                r7 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r7
                r3 = 1986687685(0x766a72c5, float:1.1887942E33)
                if (r2 != r3) goto L_0x1ae7
                r7 = r0
                r11 = r4
                r52 = r12
                r28 = r40
                r27 = r41
                r40 = r5
                goto L_0x2963
            L_0x1ae5:
                r40 = r3
            L_0x1ae7:
                float r2 = android.view.ViewConfiguration.getScrollFriction()
                r3 = 0
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                int r2 = r2 + 22
                int r7 = android.text.TextUtils.getTrimmedLength(r4)
                r8 = 53817(0xd239, float:7.5414E-41)
                r8 = r8 & r7
                r9 = 53817(0xd239, float:7.5414E-41)
                r7 = r7 | r9
                int r8 = r8 + r7
                char r7 = (char) r8
                float r8 = android.graphics.PointF.length(r3, r3)
                int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                int r3 = -r8
                r8 = r3 & 308(0x134, float:4.32E-43)
                r3 = r3 | 308(0x134, float:4.32E-43)
                int r8 = r8 + r3
                r3 = 1
                java.lang.Object[] r9 = new java.lang.Object[r3]
                m(r2, r7, r8, r9)
                r2 = 0
                r7 = r9[r2]
                java.lang.String r7 = (java.lang.String) r7
                int r8 = android.os.Process.myPid()
                int r8 = r8 >> 22
                int r8 = -r8
                r9 = 10
                r10 = r8 | 10
                int r10 = r10 << r3
                r8 = r8 ^ r9
                int r10 = r10 - r8
                int r8 = android.text.TextUtils.indexOf(r4, r4, r2, r2)
                int r8 = -r8
                int r8 = -r8
                r9 = 33441(0x82a1, float:4.6861E-41)
                r9 = r9 ^ r8
                r11 = 33441(0x82a1, float:4.6861E-41)
                r8 = r8 & r11
                int r8 = r8 << r3
                int r9 = r9 + r8
                char r8 = (char) r9
                int r9 = android.text.TextUtils.getCapsMode(r4, r2, r2)
                int r9 = -r9
                r11 = r9 | 553(0x229, float:7.75E-43)
                int r11 = r11 << r3
                r9 = r9 ^ 553(0x229, float:7.75E-43)
                int r11 = r11 - r9
                java.lang.Object[] r9 = new java.lang.Object[r3]
                m(r10, r8, r11, r9)
                r8 = r9[r2]
                java.lang.String r8 = (java.lang.String) r8
                int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                r9 = 16
                int r2 = r2 >> r9
                int r2 = -r2
                r9 = 7
                r10 = r2 ^ 7
                r2 = r2 & r9
                int r2 = r2 << r3
                int r10 = r10 + r2
                long r14 = android.os.SystemClock.elapsedRealtimeNanos()
                r27 = 0
                int r2 = (r14 > r27 ? 1 : (r14 == r27 ? 0 : -1))
                r9 = -1
                int r2 = r2 + r9
                char r2 = (char) r2
                int r9 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r9 = r9 >> 8
                int r9 = -r9
                int r9 = ~r9
                int r9 = 562 - r9
                r3 = 1
                java.lang.Object[] r11 = new java.lang.Object[r3]
                m(r10, r2, r9, r11)
                r2 = 0
                r9 = r11[r2]
                java.lang.String r9 = (java.lang.String) r9
                int r10 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r10 = (byte) r10
                r11 = 9
                r14 = r10 ^ 9
                r10 = r10 & r11
                int r10 = r10 << r3
                int r14 = r14 + r10
                int r10 = android.graphics.Color.alpha(r2)
                int r2 = -r10
                r10 = r2 | 23003(0x59db, float:3.2234E-41)
                int r10 = r10 << r3
                r2 = r2 ^ 23003(0x59db, float:3.2234E-41)
                int r10 = r10 - r2
                char r2 = (char) r10
                long r10 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r27 = 0
                int r15 = (r10 > r27 ? 1 : (r10 == r27 ? 0 : -1))
                int r10 = -r15
                int r10 = ~r10
                int r10 = 570 - r10
                java.lang.Object[] r11 = new java.lang.Object[r3]
                m(r14, r2, r10, r11)
                r2 = 0
                r10 = r11[r2]
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String[] r7 = new java.lang.String[]{r7, r8, r9, r10}
                int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r27)
                r9 = r8 | 17
                int r9 = r9 << r3
                r8 = r8 ^ 17
                int r9 = r9 - r8
                int r8 = android.text.TextUtils.indexOf(r4, r4, r2, r2)
                char r8 = (char) r8
                int r10 = android.text.TextUtils.getOffsetBefore(r4, r2)
                int r2 = com.facetec.sdk.fa.AnonymousClass16.b()
                int r11 = r10 * -1939
                r14 = 561238(0x89056, float:7.86462E-40)
                r14 = r14 & r11
                r15 = 561238(0x89056, float:7.86462E-40)
                r11 = r11 | r15
                int r14 = r14 + r11
                r11 = -579(0xfffffffffffffdbd, float:NaN)
                r11 = r11 ^ r10
                r15 = -579(0xfffffffffffffdbd, float:NaN)
                r15 = r15 & r10
                r11 = r11 | r15
                int r11 = ~r11
                int r2 = ~r2
                r15 = r2 | 578(0x242, float:8.1E-43)
                int r15 = ~r15
                r27 = r11 ^ r15
                r11 = r11 & r15
                r11 = r27 | r11
                int r11 = r11 * -970
                int r11 = r11 + r14
                int r14 = ~r10
                r15 = r14 ^ 578(0x242, float:8.1E-43)
                r14 = r14 & 578(0x242, float:8.1E-43)
                r14 = r14 | r15
                int r14 = ~r14
                int r14 = r14 * 1940
                int r14 = ~r14
                int r11 = r11 - r14
                r3 = 1
                int r11 = r11 - r3
                int r10 = ~r10
                r14 = r10 ^ -579(0xfffffffffffffdbd, float:NaN)
                r10 = r10 & -579(0xfffffffffffffdbd, float:NaN)
                r10 = r10 | r14
                int r10 = ~r10
                r14 = r2 ^ 578(0x242, float:8.1E-43)
                r2 = r2 & 578(0x242, float:8.1E-43)
                r2 = r2 | r14
                int r2 = ~r2
                r2 = r2 | r10
                int r2 = r2 * 970
                int r2 = -r2
                int r2 = -r2
                int r2 = ~r2
                int r11 = r11 - r2
                r2 = 1
                int r11 = r11 - r2
                java.lang.Object[] r3 = new java.lang.Object[r2]
                m(r9, r8, r11, r3)
                r8 = 0
                r3 = r3[r8]
                java.lang.String r3 = (java.lang.String) r3
                int r9 = android.graphics.Color.rgb(r8, r8, r8)
                int r9 = -r9
                int r9 = -r9
                r10 = 16777223(0x1000007, float:2.3509907E-38)
                r10 = r10 ^ r9
                r11 = 16777223(0x1000007, float:2.3509907E-38)
                r9 = r9 & r11
                int r9 = r9 << r2
                int r10 = r10 + r9
                int r9 = android.graphics.Color.blue(r8)
                int r9 = -r9
                r11 = 43276(0xa90c, float:6.0643E-41)
                r11 = r11 ^ r9
                r14 = 43276(0xa90c, float:6.0643E-41)
                r9 = r9 & r14
                int r9 = r9 << r2
                int r11 = r11 + r9
                char r9 = (char) r11
                int r11 = android.view.View.MeasureSpec.getSize(r8)
                int r11 = -r11
                int r11 = ~r11
                int r11 = 594 - r11
                java.lang.Object[] r14 = new java.lang.Object[r2]
                m(r10, r9, r11, r14)
                r9 = r14[r8]
                java.lang.String r9 = (java.lang.String) r9
                int r10 = android.view.View.combineMeasuredStates(r8, r8)
                r11 = 7
                int r10 = r10 + r11
                r11 = 48
                int r14 = android.text.TextUtils.lastIndexOf(r4, r11, r8)
                int r11 = -r14
                int r11 = ~r11
                int r11 = -2 - r11
                char r11 = (char) r11
                int r14 = android.view.View.getDefaultSize(r8, r8)
                int r14 = -r14
                int r14 = -r14
                r15 = r14 ^ 602(0x25a, float:8.44E-43)
                r14 = r14 & 602(0x25a, float:8.44E-43)
                r2 = 1
                int r14 = r14 << r2
                int r15 = r15 + r14
                java.lang.Object[] r14 = new java.lang.Object[r2]
                m(r10, r11, r15, r14)
                r10 = r14[r8]
                java.lang.String r10 = (java.lang.String) r10
                int r11 = android.graphics.drawable.Drawable.resolveOpacity(r8, r8)
                r14 = 11
                int r15 = 11 - r11
                int r11 = android.view.View.MeasureSpec.getMode(r8)
                char r11 = (char) r11
                int r14 = android.view.View.getDefaultSize(r8, r8)
                int r14 = -r14
                r2 = r14 & 609(0x261, float:8.53E-43)
                r14 = r14 | 609(0x261, float:8.53E-43)
                int r2 = r2 + r14
                r52 = r12
                r14 = 1
                java.lang.Object[] r12 = new java.lang.Object[r14]
                m(r15, r11, r2, r12)
                r2 = r12[r8]
                java.lang.String r2 = (java.lang.String) r2
                int r11 = android.view.View.resolveSizeAndState(r8, r8, r8)
                int r11 = -r11
                r12 = 14
                r13 = r11 | 14
                int r13 = r13 << r14
                r11 = r11 ^ r12
                int r13 = r13 - r11
                int r11 = android.view.Gravity.getAbsoluteGravity(r8, r8)
                int r8 = -r11
                int r11 = r8 * 784
                r12 = -6098818(0xffffffffffa2f07e, float:NaN)
                int r11 = r11 + r12
                r12 = 6107400(0x5d3108, float:8.55829E-39)
                r12 = r12 ^ r11
                r15 = 6107400(0x5d3108, float:8.55829E-39)
                r11 = r11 & r15
                r14 = 1
                int r11 = r11 << r14
                int r12 = r12 + r11
                int r8 = ~r8
                r11 = r8 ^ r41
                r15 = r8 & r41
                r11 = r11 | r15
                r11 = r11 | 7799(0x1e77, float:1.0929E-41)
                int r11 = ~r11
                int r11 = r11 * -783
                int r11 = -r11
                int r11 = -r11
                r15 = r12 | r11
                r14 = 1
                int r15 = r15 << r14
                r11 = r11 ^ r12
                int r15 = r15 - r11
                r11 = r40
                r12 = r11 ^ 7799(0x1e77, float:1.0929E-41)
                r14 = r11 & 7799(0x1e77, float:1.0929E-41)
                r12 = r12 | r14
                int r12 = ~r12
                r14 = r8 ^ r12
                r8 = r8 & r12
                r8 = r8 | r14
                int r8 = r8 * 783
                int r8 = r8 + r15
                char r8 = (char) r8
                int r12 = android.view.KeyEvent.keyCodeFromString(r4)
                int r12 = -r12
                r14 = r12 ^ 620(0x26c, float:8.69E-43)
                r12 = r12 & 620(0x26c, float:8.69E-43)
                r15 = 1
                int r12 = r12 << r15
                int r14 = r14 + r12
                java.lang.Object[] r12 = new java.lang.Object[r15]
                m(r13, r8, r14, r12)
                r8 = 0
                r12 = r12[r8]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r2 = new java.lang.String[]{r3, r9, r10, r2, r12}
                int r3 = android.view.View.MeasureSpec.getMode(r8)
                int r3 = -r3
                int r3 = -r3
                r9 = 16
                r10 = r3 ^ 16
                r3 = r3 & r9
                int r3 = r3 << r15
                int r10 = r10 + r3
                long r12 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)
                r14 = 0
                int r3 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                int r3 = -r3
                int r8 = r3 * -1975
                r12 = 2207448(0x21aed8, float:3.093293E-39)
                int r8 = r8 + r12
                int r12 = ~r3
                r13 = r12 ^ 2232(0x8b8, float:3.128E-42)
                r12 = r12 & 2232(0x8b8, float:3.128E-42)
                r12 = r12 | r13
                int r12 = ~r12
                r12 = r12 | r0
                int r12 = r12 * 988
                r13 = r8 ^ r12
                r8 = r8 & r12
                r9 = 1
                int r8 = r8 << r9
                int r13 = r13 + r8
                r8 = -2233(0xfffffffffffff747, float:NaN)
                r8 = r8 | r3
                int r8 = ~r8
                r12 = r11 ^ r3
                r14 = r11 & r3
                r12 = r12 | r14
                int r12 = ~r12
                r14 = r8 ^ r12
                r8 = r8 & r12
                r8 = r8 | r14
                int r8 = r8 * -1976
                int r8 = ~r8
                int r13 = r13 - r8
                r8 = 1
                int r13 = r13 - r8
                int r3 = ~r3
                r9 = r3 ^ 2232(0x8b8, float:3.128E-42)
                r3 = r3 & 2232(0x8b8, float:3.128E-42)
                r3 = r3 | r9
                int r3 = ~r3
                r9 = -2233(0xfffffffffffff747, float:NaN)
                r9 = r9 | r0
                int r9 = ~r9
                r12 = r3 ^ r9
                r3 = r3 & r9
                r3 = r3 | r12
                r9 = r41
                r12 = r9 ^ 2232(0x8b8, float:3.128E-42)
                r14 = r9 & 2232(0x8b8, float:3.128E-42)
                r12 = r12 | r14
                int r12 = ~r12
                r14 = r3 ^ r12
                r3 = r3 & r12
                r3 = r3 | r14
                int r3 = r3 * 988
                int r3 = -r3
                int r3 = -r3
                int r3 = ~r3
                int r13 = r13 - r3
                r3 = 1
                int r13 = r13 - r3
                char r8 = (char) r13
                int r12 = android.view.KeyEvent.keyCodeFromString(r4)
                int r12 = -r12
                r13 = r12 ^ 634(0x27a, float:8.88E-43)
                r12 = r12 & 634(0x27a, float:8.88E-43)
                int r12 = r12 << r3
                int r13 = r13 + r12
                java.lang.Object[] r12 = new java.lang.Object[r3]
                m(r10, r8, r13, r12)
                r8 = 0
                r10 = r12[r8]
                r27 = r10
                java.lang.String r27 = (java.lang.String) r27
                int r10 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                r12 = 24
                int r10 = r10 >> r12
                r12 = 3
                int r10 = r10 + r12
                int r12 = android.view.KeyEvent.keyCodeFromString(r4)
                int r12 = -r12
                int r12 = ~r12
                r13 = 50813(0xc67d, float:7.1204E-41)
                int r13 = r13 - r12
                char r12 = (char) r13
                r13 = 48
                int r14 = android.text.TextUtils.indexOf(r4, r13, r8, r8)
                int r13 = -r14
                r14 = r13 ^ 649(0x289, float:9.1E-43)
                r13 = r13 & 649(0x289, float:9.1E-43)
                r3 = 1
                int r13 = r13 << r3
                int r14 = r14 + r13
                java.lang.Object[] r13 = new java.lang.Object[r3]
                m(r10, r12, r14, r13)
                r10 = r13[r8]
                r28 = r10
                java.lang.String r28 = (java.lang.String) r28
                int r10 = android.os.Process.myTid()
                int r10 = r10 >> 22
                int r10 = -r10
                int r10 = -r10
                r12 = r10 & 22
                r10 = r10 | 22
                int r12 = r12 + r10
                r10 = 48
                int r13 = android.text.TextUtils.lastIndexOf(r4, r10, r8, r8)
                int r10 = -r13
                r13 = r10 & 14401(0x3841, float:2.018E-41)
                r10 = r10 | 14401(0x3841, float:2.018E-41)
                int r13 = r13 + r10
                char r10 = (char) r13
                int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r8)
                int r13 = -r13
                r14 = r13 & 661(0x295, float:9.26E-43)
                r13 = r13 | 661(0x295, float:9.26E-43)
                int r14 = r14 + r13
                r3 = 1
                java.lang.Object[] r13 = new java.lang.Object[r3]
                m(r12, r10, r14, r13)
                r10 = r13[r8]
                r30 = r10
                java.lang.String r30 = (java.lang.String) r30
                int r10 = android.text.TextUtils.getOffsetAfter(r4, r8)
                int r10 = -r10
                int r10 = -r10
                r12 = r10 & 25
                r10 = r10 | 25
                int r12 = r12 + r10
                r10 = 34741(0x87b5, float:4.8683E-41)
                r13 = 48
                int r14 = android.text.TextUtils.lastIndexOf(r4, r13, r8, r8)
                int r10 = r10 - r14
                char r8 = (char) r10
                r10 = 0
                float r13 = android.graphics.PointF.length(r10, r10)
                int r13 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
                int r10 = -r13
                int r13 = com.facetec.sdk.C0497q.AnonymousClass4.d()
                int r14 = r10 * -381
                r15 = -131136(0xfffffffffffdffc0, float:NaN)
                int r14 = r14 - r15
                int r15 = ~r10
                int r3 = r15 * -191
                int r3 = r3 + r14
                r14 = r13 | 683(0x2ab, float:9.57E-43)
                int r14 = ~r14
                r10 = r10 | r14
                int r10 = r10 * 191
                r14 = r3 | r10
                r29 = 1
                int r14 = r14 << 1
                r3 = r3 ^ r10
                int r14 = r14 - r3
                r3 = r15 ^ 683(0x2ab, float:9.57E-43)
                r10 = r15 & 683(0x2ab, float:9.57E-43)
                r3 = r3 | r10
                int r3 = ~r3
                int r10 = ~r13
                r13 = r10 ^ 683(0x2ab, float:9.57E-43)
                r10 = r10 & 683(0x2ab, float:9.57E-43)
                r10 = r10 | r13
                int r10 = ~r10
                r13 = r3 ^ r10
                r3 = r3 & r10
                r3 = r3 | r13
                int r3 = r3 * 191
                int r3 = r3 + r14
                r10 = 1
                java.lang.Object[] r13 = new java.lang.Object[r10]
                m(r12, r8, r3, r13)
                r3 = 0
                r8 = r13[r3]
                r31 = r8
                java.lang.String r31 = (java.lang.String) r31
                int r8 = android.graphics.ImageFormat.getBitsPerPixel(r3)
                int r3 = 27 - r8
                int r8 = android.view.ViewConfiguration.getScrollBarSize()
                int r8 = r8 >> 8
                char r8 = (char) r8
                r12 = 48
                int r13 = android.text.TextUtils.lastIndexOf(r4, r12)
                int r12 = -r13
                int r12 = ~r12
                int r12 = 706 - r12
                r10 = 1
                java.lang.Object[] r13 = new java.lang.Object[r10]
                m(r3, r8, r12, r13)
                r3 = 0
                r8 = r13[r3]
                r32 = r8
                java.lang.String r32 = (java.lang.String) r32
                r29 = r37
                java.lang.String[] r3 = new java.lang.String[]{r27, r28, r29, r30, r31, r32}
                r8 = 48
                int r12 = android.text.TextUtils.indexOf(r4, r8)
                int r8 = -r12
                r12 = 10
                r13 = r8 ^ 10
                r8 = r8 & r12
                r10 = 1
                int r8 = r8 << r10
                int r13 = r13 + r8
                int r8 = android.view.ViewConfiguration.getTapTimeout()
                r12 = 16
                int r8 = r8 >> r12
                int r8 = -r8
                r12 = r8 | 30446(0x76ee, float:4.2664E-41)
                int r12 = r12 << r10
                r8 = r8 ^ 30446(0x76ee, float:4.2664E-41)
                int r12 = r12 - r8
                char r8 = (char) r12
                int r12 = android.view.ViewConfiguration.getTouchSlop()
                int r12 = r12 >> 8
                int r12 = -r12
                int r12 = -r12
                r14 = r12 ^ 736(0x2e0, float:1.031E-42)
                r12 = r12 & 736(0x2e0, float:1.031E-42)
                r10 = 1
                int r12 = r12 << r10
                int r14 = r14 + r12
                java.lang.Object[] r12 = new java.lang.Object[r10]
                m(r13, r8, r14, r12)
                r8 = 0
                r12 = r12[r8]
                java.lang.String r12 = (java.lang.String) r12
                int r13 = android.view.ViewConfiguration.getKeyRepeatDelay()
                r14 = 16
                int r13 = r13 >> r14
                int r13 = -r13
                r14 = r13 | 8
                int r14 = r14 << r10
                r13 = r13 ^ 8
                int r14 = r14 - r13
                double r27 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r8)
                r29 = 0
                int r8 = (r27 > r29 ? 1 : (r27 == r29 ? 0 : -1))
                int r8 = -r8
                r13 = 42064(0xa450, float:5.8944E-41)
                r13 = r13 & r8
                r15 = 42064(0xa450, float:5.8944E-41)
                r8 = r8 | r15
                int r13 = r13 + r8
                char r8 = (char) r13
                long r27 = android.os.SystemClock.currentThreadTimeMillis()
                r29 = -1
                int r13 = (r27 > r29 ? 1 : (r27 == r29 ? 0 : -1))
                int r13 = -r13
                int r13 = -r13
                r15 = r13 | 746(0x2ea, float:1.045E-42)
                r10 = 1
                int r15 = r15 << r10
                r13 = r13 ^ 746(0x2ea, float:1.045E-42)
                int r15 = r15 - r13
                java.lang.Object[] r13 = new java.lang.Object[r10]
                m(r14, r8, r15, r13)
                r8 = 0
                r13 = r13[r8]
                java.lang.String r13 = (java.lang.String) r13
                int r14 = android.view.KeyEvent.normalizeMetaState(r8)
                r15 = 6
                int r14 = 6 - r14
                int r15 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                r27 = 16
                int r15 = r15 >> 16
                char r15 = (char) r15
                int r10 = android.graphics.drawable.Drawable.resolveOpacity(r8, r8)
                r8 = r10 | 755(0x2f3, float:1.058E-42)
                r40 = r5
                r5 = 1
                int r6 = r8 << 1
                r8 = r10 ^ 755(0x2f3, float:1.058E-42)
                int r6 = r6 - r8
                java.lang.Object[] r8 = new java.lang.Object[r5]
                m(r14, r15, r6, r8)
                r6 = 0
                r8 = r8[r6]
                java.lang.String r8 = (java.lang.String) r8
                int r6 = android.text.TextUtils.indexOf(r4, r4)
                r10 = 6
                r14 = r6 | 6
                int r14 = r14 << r5
                r6 = r6 ^ r10
                int r14 = r14 - r6
                r6 = 0
                float r10 = android.graphics.PointF.length(r6, r6)
                int r10 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
                int r6 = 5717 - r10
                char r6 = (char) r6
                r10 = 0
                long r27 = android.widget.ExpandableListView.getPackedPositionForGroup(r10)
                r29 = 0
                int r15 = (r27 > r29 ? 1 : (r27 == r29 ? 0 : -1))
                int r15 = -r15
                r5 = r15 | 761(0x2f9, float:1.066E-42)
                r10 = 1
                int r5 = r5 << r10
                r15 = r15 ^ 761(0x2f9, float:1.066E-42)
                int r5 = r5 - r15
                java.lang.Object[] r15 = new java.lang.Object[r10]
                m(r14, r6, r5, r15)
                r5 = 0
                r6 = r15[r5]
                java.lang.String r6 = (java.lang.String) r6
                java.lang.String[] r6 = new java.lang.String[]{r12, r13, r8, r6}
                int r8 = android.view.View.getDefaultSize(r5, r5)
                int r5 = -r8
                int r8 = r5 * 755
                int r8 = r8 + -12048
                int r12 = ~r5
                r13 = 16
                r14 = r12 ^ 16
                r15 = r12 & 16
                r14 = r14 | r15
                int r14 = ~r14
                r15 = r12 ^ r0
                r12 = r12 & r0
                r12 = r12 | r15
                int r12 = ~r12
                r15 = r14 ^ r12
                r12 = r12 & r14
                r12 = r12 | r15
                r14 = r0 ^ 16
                r15 = r0 & 16
                r13 = r14 | r15
                int r13 = ~r13
                r12 = r12 | r13
                int r12 = r12 * -754
                int r12 = -r12
                int r12 = -r12
                r13 = r8 & r12
                r8 = r8 | r12
                int r13 = r13 + r8
                int r8 = ~r5
                r12 = 16
                r14 = r8 ^ 16
                r15 = r8 & 16
                r14 = r14 | r15
                r15 = r14 ^ r0
                r14 = r14 & r0
                r14 = r14 | r15
                int r14 = ~r14
                r15 = r11 ^ r5
                r5 = r5 & r11
                r5 = r5 | r15
                r15 = r5 ^ 16
                r5 = r5 & r12
                r5 = r5 | r15
                int r5 = ~r5
                r12 = r14 ^ r5
                r5 = r5 & r14
                r5 = r5 | r12
                int r5 = r5 * -754
                int r5 = r5 + r13
                r8 = r8 | r11
                int r8 = r8 * 754
                r12 = r5 ^ r8
                r5 = r5 & r8
                r8 = 1
                int r5 = r5 << r8
                int r12 = r12 + r5
                r5 = 48
                r10 = 0
                int r13 = android.text.TextUtils.lastIndexOf(r4, r5, r10)
                int r5 = -r13
                r10 = 64350(0xfb5e, float:9.0174E-41)
                r10 = r10 & r5
                r13 = 64350(0xfb5e, float:9.0174E-41)
                r5 = r5 | r13
                int r10 = r10 + r5
                char r5 = (char) r10
                int r10 = android.os.Process.myPid()
                int r10 = r10 >> 22
                r13 = r10 ^ 767(0x2ff, float:1.075E-42)
                r10 = r10 & 767(0x2ff, float:1.075E-42)
                r8 = 1
                int r10 = r10 << r8
                int r13 = r13 + r10
                java.lang.Object[] r10 = new java.lang.Object[r8]
                m(r12, r5, r13, r10)
                r5 = 0
                r10 = r10[r5]
                java.lang.String r10 = (java.lang.String) r10
                float r12 = android.media.AudioTrack.getMinVolume()
                r13 = 0
                int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
                int r12 = ~r12
                r13 = 6
                int r12 = 6 - r12
                int r13 = android.text.TextUtils.getOffsetAfter(r4, r5)
                char r13 = (char) r13
                int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)
                int r14 = -r14
                r15 = r14 & 602(0x25a, float:8.44E-43)
                r14 = r14 | 602(0x25a, float:8.44E-43)
                int r15 = r15 + r14
                r8 = 1
                java.lang.Object[] r14 = new java.lang.Object[r8]
                m(r12, r13, r15, r14)
                r12 = r14[r5]
                java.lang.String r12 = (java.lang.String) r12
                long r13 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)
                r27 = 0
                int r15 = (r13 > r27 ? 1 : (r13 == r27 ? 0 : -1))
                r13 = 9
                int r15 = r15 + r13
                r13 = 48
                int r14 = android.text.TextUtils.indexOf(r4, r13, r5, r5)
                int r13 = 23002 - r14
                char r13 = (char) r13
                long r29 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)
                int r14 = (r29 > r27 ? 1 : (r29 == r27 ? 0 : -1))
                int r14 = r14 + 571
                r8 = 1
                java.lang.Object[] r1 = new java.lang.Object[r8]
                m(r15, r13, r14, r1)
                r1 = r1[r5]
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String[] r1 = new java.lang.String[]{r10, r12, r1}
                int r10 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r10 = (byte) r10
                int r10 = -r10
                r12 = r10 & 13
                r10 = r10 | 13
                int r12 = r12 + r10
                int r10 = android.view.View.MeasureSpec.getSize(r5)
                char r10 = (char) r10
                int r13 = android.graphics.ImageFormat.getBitsPerPixel(r5)
                r14 = r13 & 784(0x310, float:1.099E-42)
                r13 = r13 | 784(0x310, float:1.099E-42)
                int r14 = r14 + r13
                r8 = 1
                java.lang.Object[] r13 = new java.lang.Object[r8]
                m(r12, r10, r14, r13)
                r10 = r13[r5]
                java.lang.String r10 = (java.lang.String) r10
                int r12 = android.view.View.MeasureSpec.getSize(r5)
                int r5 = -r12
                int r5 = -r5
                r12 = r5 & 1
                r5 = r5 | r8
                int r12 = r12 + r5
                float r5 = android.media.AudioTrack.getMaxVolume()
                r13 = 0
                int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
                int r5 = -r5
                int r5 = ~r5
                r13 = 53567(0xd13f, float:7.5063E-41)
                int r13 = r13 - r5
                char r5 = (char) r13
                int r13 = android.view.ViewConfiguration.getTouchSlop()
                int r13 = r13 >> 8
                int r13 = 797 - r13
                r8 = 1
                java.lang.Object[] r14 = new java.lang.Object[r8]
                m(r12, r5, r13, r14)
                r5 = 0
                r12 = r14[r5]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r10 = new java.lang.String[]{r10, r12}
                r12 = 0
                float r13 = android.graphics.PointF.length(r12, r12)
                int r13 = (r13 > r12 ? 1 : (r13 == r12 ? 0 : -1))
                int r12 = -r13
                r13 = 9
                r14 = r12 & 9
                r12 = r12 | r13
                int r14 = r14 + r12
                int r12 = android.graphics.ImageFormat.getBitsPerPixel(r5)
                r8 = 1
                r13 = r12 ^ 1
                r12 = r12 & r8
                int r12 = r12 << r8
                int r13 = r13 + r12
                char r12 = (char) r13
                r13 = 48
                int r15 = android.text.TextUtils.indexOf(r4, r13, r5, r5)
                int r13 = 797 - r15
                java.lang.Object[] r15 = new java.lang.Object[r8]
                m(r14, r12, r13, r15)
                r12 = r15[r5]
                java.lang.String r12 = (java.lang.String) r12
                int r13 = android.graphics.drawable.Drawable.resolveOpacity(r5, r5)
                int r13 = -r13
                r14 = r13 | 1
                int r14 = r14 << r8
                r13 = r13 ^ r8
                int r14 = r14 - r13
                int r13 = android.view.Gravity.getAbsoluteGravity(r5, r5)
                char r13 = (char) r13
                int r15 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                r27 = 16
                int r15 = r15 >> 16
                int r15 = ~r15
                int r15 = 806 - r15
                r54 = r10
                java.lang.Object[] r10 = new java.lang.Object[r8]
                m(r14, r13, r15, r10)
                r10 = r10[r5]
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String[] r10 = new java.lang.String[]{r12, r10}
                int r12 = android.view.View.resolveSize(r5, r5)
                r5 = r12 & 16
                r12 = r12 | 16
                int r5 = r5 + r12
                int r12 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r12 = r12 >> 8
                char r12 = (char) r12
                int r13 = android.text.TextUtils.getTrimmedLength(r4)
                int r13 = 808 - r13
                r8 = 1
                java.lang.Object[] r14 = new java.lang.Object[r8]
                m(r5, r12, r13, r14)
                r5 = 0
                r12 = r14[r5]
                r27 = r12
                java.lang.String r27 = (java.lang.String) r27
                int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r5 = r5 >> 8
                int r5 = -r5
                r12 = 3
                r13 = r5 ^ 3
                r5 = r5 & r12
                int r5 = r5 << r8
                int r13 = r13 + r5
                long r14 = android.os.SystemClock.elapsedRealtimeNanos()
                r28 = 0
                int r5 = (r14 > r28 ? 1 : (r14 == r28 ? 0 : -1))
                r12 = 50815(0xc67f, float:7.1207E-41)
                int r12 = r12 - r5
                char r5 = (char) r12
                r12 = 48
                r14 = 0
                int r15 = android.text.TextUtils.indexOf(r4, r12, r14)
                int r12 = -r15
                int r12 = ~r12
                int r12 = 648 - r12
                r8 = 1
                java.lang.Object[] r15 = new java.lang.Object[r8]
                m(r13, r5, r12, r15)
                r5 = r15[r14]
                r28 = r5
                java.lang.String r28 = (java.lang.String) r28
                int r5 = android.view.ViewConfiguration.getFadingEdgeLength()
                r12 = 16
                int r5 = r5 >> r12
                int r5 = -r5
                r12 = 7
                r13 = r5 | 7
                int r13 = r13 << r8
                r5 = r5 ^ r12
                int r13 = r13 - r5
                int r5 = android.text.TextUtils.getCapsMode(r4, r14, r14)
                r12 = 43276(0xa90c, float:6.0643E-41)
                r12 = r12 | r5
                int r12 = r12 << r8
                r14 = 43276(0xa90c, float:6.0643E-41)
                r5 = r5 ^ r14
                int r12 = r12 - r5
                char r5 = (char) r12
                long r14 = android.os.SystemClock.uptimeMillis()
                r29 = 0
                int r12 = (r14 > r29 ? 1 : (r14 == r29 ? 0 : -1))
                int r12 = 596 - r12
                java.lang.Object[] r14 = new java.lang.Object[r8]
                m(r13, r5, r12, r14)
                r5 = 0
                r12 = r14[r5]
                r29 = r12
                java.lang.String r29 = (java.lang.String) r29
                int r12 = android.graphics.drawable.Drawable.resolveOpacity(r5, r5)
                int r5 = -r12
                r12 = r5 | 8
                int r12 = r12 << r8
                r5 = r5 ^ 8
                int r12 = r12 - r5
                long r13 = android.os.SystemClock.elapsedRealtime()
                r30 = 0
                int r5 = (r13 > r30 ? 1 : (r13 == r30 ? 0 : -1))
                int r5 = -r5
                int r5 = ~r5
                r13 = 57010(0xdeb2, float:7.9888E-41)
                int r13 = r13 - r5
                char r5 = (char) r13
                long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()
                int r15 = (r13 > r30 ? 1 : (r13 == r30 ? 0 : -1))
                int r13 = -r15
                int r13 = ~r13
                int r13 = 824 - r13
                r8 = 1
                java.lang.Object[] r14 = new java.lang.Object[r8]
                m(r12, r5, r13, r14)
                r5 = 0
                r12 = r14[r5]
                r30 = r12
                java.lang.String r30 = (java.lang.String) r30
                int r12 = android.graphics.Color.red(r5)
                int r12 = -r12
                r13 = 11
                r14 = r12 & 11
                r12 = r12 | r13
                int r14 = r14 + r12
                int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)
                char r12 = (char) r12
                long r31 = android.os.SystemClock.uptimeMillis()
                r38 = 0
                int r13 = (r31 > r38 ? 1 : (r31 == r38 ? 0 : -1))
                int r13 = r13 + 608
                r8 = 1
                java.lang.Object[] r15 = new java.lang.Object[r8]
                m(r14, r12, r13, r15)
                r12 = r15[r5]
                r31 = r12
                java.lang.String r31 = (java.lang.String) r31
                int r5 = android.view.ViewConfiguration.getLongPressTimeout()
                r12 = 16
                int r5 = r5 >> r12
                int r5 = -r5
                int r5 = ~r5
                int r5 = 13 - r5
                int r12 = android.view.MotionEvent.axisFromString(r4)
                int r12 = 7798 - r12
                char r12 = (char) r12
                int r13 = android.view.KeyEvent.keyCodeFromString(r4)
                int r13 = -r13
                r14 = r13 | 620(0x26c, float:8.69E-43)
                r8 = 1
                int r14 = r14 << r8
                r13 = r13 ^ 620(0x26c, float:8.69E-43)
                int r14 = r14 - r13
                java.lang.Object[] r13 = new java.lang.Object[r8]
                m(r5, r12, r14, r13)
                r5 = 0
                r12 = r13[r5]
                r32 = r12
                java.lang.String r32 = (java.lang.String) r32
                java.lang.String[] r5 = new java.lang.String[]{r27, r28, r29, r30, r31, r32}
                int r12 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r13 = 16
                int r12 = r12 >> r13
                r13 = 20
                r14 = r12 | 20
                r8 = 1
                int r14 = r14 << r8
                r12 = r12 ^ r13
                int r14 = r14 - r12
                long r12 = android.os.SystemClock.currentThreadTimeMillis()
                r27 = -1
                int r15 = (r12 > r27 ? 1 : (r12 == r27 ? 0 : -1))
                r12 = 49810(0xc292, float:6.9799E-41)
                int r12 = r12 - r15
                char r12 = (char) r12
                r13 = 48
                r15 = 0
                int r8 = android.text.TextUtils.lastIndexOf(r4, r13, r15, r15)
                int r8 = ~r8
                int r8 = 832 - r8
                r55 = r5
                r13 = 1
                java.lang.Object[] r5 = new java.lang.Object[r13]
                m(r14, r12, r8, r5)
                r5 = r5[r15]
                r27 = r5
                java.lang.String r27 = (java.lang.String) r27
                int r5 = android.text.TextUtils.getOffsetBefore(r4, r15)
                int r5 = -r5
                r8 = r5 & 19
                r5 = r5 | 19
                int r8 = r8 + r5
                int r5 = android.graphics.Color.green(r15)
                char r5 = (char) r5
                int r12 = android.graphics.Color.rgb(r15, r15, r15)
                int r12 = -r12
                int r12 = -r12
                int r12 = ~r12
                r14 = 16778067(0x1000353, float:2.3512272E-38)
                int r14 = r14 - r12
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]
                m(r8, r5, r14, r13)
                r5 = r13[r15]
                r28 = r5
                java.lang.String r28 = (java.lang.String) r28
                int r5 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r8 = 16
                int r5 = r5 >> r8
                int r5 = -r5
                r8 = r5 & 31
                r5 = r5 | 31
                int r8 = r8 + r5
                int r5 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r5 = (byte) r5
                int r5 = -r5
                r13 = 42773(0xa715, float:5.9938E-41)
                r13 = r13 | r5
                r12 = 1
                int r13 = r13 << r12
                r14 = 42773(0xa715, float:5.9938E-41)
                r5 = r5 ^ r14
                int r13 = r13 - r5
                char r5 = (char) r13
                int r13 = android.view.MotionEvent.axisFromString(r4)
                int r13 = -r13
                int r14 = com.facetec.sdk.FaceTecFrameCustomization.d()
                int r15 = r13 * 450
                r29 = -389760(0xfffffffffffa0d80, float:NaN)
                r29 = r15 | r29
                r12 = 1
                int r29 = r29 << 1
                r30 = -389760(0xfffffffffffa0d80, float:NaN)
                r15 = r15 ^ r30
                int r29 = r29 - r15
                int r15 = ~r13
                r12 = r15 | 870(0x366, float:1.219E-42)
                r56 = r10
                int r10 = ~r12
                r30 = -871(0xfffffffffffffc99, float:NaN)
                r30 = r30 ^ r13
                r32 = -871(0xfffffffffffffc99, float:NaN)
                r32 = r32 & r13
                r30 = r30 | r32
                r32 = r30 ^ r14
                r30 = r30 & r14
                r57 = r1
                r1 = r32 | r30
                int r1 = ~r1
                r30 = r10 ^ r1
                r1 = r1 & r10
                r1 = r30 | r1
                int r1 = r1 * 449
                int r1 = r1 + r29
                int r10 = ~r12
                int r10 = r10 * -1347
                int r10 = -r10
                int r10 = -r10
                int r10 = ~r10
                int r1 = r1 - r10
                r10 = 1
                int r1 = r1 - r10
                r12 = r15 ^ 870(0x366, float:1.219E-42)
                r15 = r15 & 870(0x366, float:1.219E-42)
                r12 = r12 | r15
                int r12 = ~r12
                int r14 = ~r14
                r15 = -871(0xfffffffffffffc99, float:NaN)
                r15 = r15 ^ r14
                r29 = -871(0xfffffffffffffc99, float:NaN)
                r14 = r29 & r14
                r14 = r14 | r15
                r15 = r14 ^ r13
                r13 = r13 & r14
                r13 = r13 | r15
                int r13 = ~r13
                r14 = r12 ^ r13
                r12 = r12 & r13
                r12 = r12 | r14
                int r12 = r12 * 449
                int r12 = -r12
                int r12 = -r12
                int r12 = ~r12
                int r1 = r1 - r12
                r10 = 1
                int r1 = r1 - r10
                java.lang.Object[] r12 = new java.lang.Object[r10]
                m(r8, r5, r1, r12)
                r1 = 0
                r5 = r12[r1]
                r29 = r5
                java.lang.String r29 = (java.lang.String) r29
                long r12 = android.widget.ExpandableListView.getPackedPositionForChild(r1, r1)
                r14 = 0
                int r1 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                r5 = r1 & 27
                r1 = r1 | 27
                int r5 = r5 + r1
                int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                r8 = 16
                int r1 = r1 >> r8
                char r1 = (char) r1
                int r12 = android.view.KeyEvent.getMaxKeyCode()
                int r12 = r12 >> r8
                int r12 = r12 + 902
                r8 = 1
                java.lang.Object[] r10 = new java.lang.Object[r8]
                m(r5, r1, r12, r10)
                r1 = 0
                r5 = r10[r1]
                r30 = r5
                java.lang.String r30 = (java.lang.String) r30
                int r1 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r1 = (byte) r1
                int r1 = -r1
                r5 = r1 | 22
                int r5 = r5 << r8
                r1 = r1 ^ 22
                int r5 = r5 - r1
                float r1 = android.view.ViewConfiguration.getScrollFriction()
                r10 = 0
                int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
                int r1 = 1172 - r1
                char r1 = (char) r1
                r10 = 48
                int r12 = android.text.TextUtils.lastIndexOf(r4, r10)
                int r10 = -r12
                int r10 = -r10
                r12 = r10 | 929(0x3a1, float:1.302E-42)
                r8 = 1
                int r12 = r12 << r8
                r10 = r10 ^ 929(0x3a1, float:1.302E-42)
                int r12 = r12 - r10
                java.lang.Object[] r10 = new java.lang.Object[r8]
                m(r5, r1, r12, r10)
                r1 = 0
                r5 = r10[r1]
                r31 = r5
                java.lang.String r31 = (java.lang.String) r31
                long r12 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r14 = 0
                int r5 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                int r5 = -r5
                int r5 = -r5
                r10 = r5 & 32
                r12 = 32
                r5 = r5 | r12
                int r10 = r10 + r5
                int r5 = android.graphics.drawable.Drawable.resolveOpacity(r1, r1)
                char r5 = (char) r5
                int r12 = android.text.TextUtils.indexOf(r4, r4, r1, r1)
                int r1 = r12 * 471
                r13 = 447921(0x6d5b1, float:6.27671E-40)
                r13 = r13 & r1
                r14 = 447921(0x6d5b1, float:6.27671E-40)
                r1 = r1 | r14
                int r13 = r13 + r1
                r1 = r12 ^ 951(0x3b7, float:1.333E-42)
                r14 = r12 & 951(0x3b7, float:1.333E-42)
                r1 = r1 | r14
                int r1 = r1 * -470
                int r1 = -r1
                int r1 = -r1
                r14 = r13 ^ r1
                r1 = r1 & r13
                r8 = 1
                int r1 = r1 << r8
                int r14 = r14 + r1
                int r1 = ~r12
                r13 = r1 ^ -952(0xfffffffffffffc48, float:NaN)
                r1 = r1 & -952(0xfffffffffffffc48, float:NaN)
                r1 = r1 | r13
                int r1 = ~r1
                r13 = -952(0xfffffffffffffc48, float:NaN)
                r13 = r13 ^ r0
                r15 = -952(0xfffffffffffffc48, float:NaN)
                r15 = r15 & r0
                r13 = r13 | r15
                int r13 = ~r13
                r1 = r1 | r13
                r13 = r11 ^ r12
                r15 = r11 & r12
                r13 = r13 | r15
                r15 = r13 ^ 951(0x3b7, float:1.333E-42)
                r13 = r13 & 951(0x3b7, float:1.333E-42)
                r13 = r13 | r15
                int r13 = ~r13
                r15 = r1 ^ r13
                r1 = r1 & r13
                r1 = r1 | r15
                int r1 = r1 * -470
                int r1 = r1 + r14
                r13 = -952(0xfffffffffffffc48, float:NaN)
                r13 = r13 ^ r12
                r14 = -952(0xfffffffffffffc48, float:NaN)
                r14 = r14 & r12
                r13 = r13 | r14
                r14 = r13 ^ r0
                r13 = r13 & r0
                r13 = r13 | r14
                int r13 = ~r13
                r14 = r9 ^ r12
                r12 = r12 & r9
                r12 = r12 | r14
                r12 = r12 | 951(0x3b7, float:1.333E-42)
                int r12 = ~r12
                r12 = r12 | r13
                int r12 = r12 * 470
                int r12 = -r12
                int r12 = -r12
                r13 = r1 ^ r12
                r1 = r1 & r12
                r8 = 1
                int r1 = r1 << r8
                int r13 = r13 + r1
                java.lang.Object[] r1 = new java.lang.Object[r8]
                m(r10, r5, r13, r1)
                r5 = 0
                r1 = r1[r5]
                r32 = r1
                java.lang.String r32 = (java.lang.String) r32
                r33 = r37
                java.lang.String[] r1 = new java.lang.String[]{r27, r28, r29, r30, r31, r32, r33}
                int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r10 = 16
                int r5 = r5 >> r10
                int r5 = r5 + 13
                int r12 = android.view.ViewConfiguration.getDoubleTapTimeout()
                int r12 = r12 >> r10
                int r10 = -r12
                r12 = r10 & 20132(0x4ea4, float:2.8211E-41)
                r10 = r10 | 20132(0x4ea4, float:2.8211E-41)
                int r12 = r12 + r10
                char r10 = (char) r12
                int r12 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r12 = (byte) r12
                int r12 = -r12
                int r12 = ~r12
                int r12 = 982 - r12
                r8 = 1
                java.lang.Object[] r13 = new java.lang.Object[r8]
                m(r5, r10, r12, r13)
                r5 = 0
                r10 = r13[r5]
                java.lang.String r10 = (java.lang.String) r10
                int r12 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                r13 = 16
                int r12 = r12 >> r13
                int r12 = -r12
                r13 = 7
                r14 = r12 ^ 7
                r12 = r12 & r13
                int r12 = r12 << r8
                int r14 = r14 + r12
                int r12 = android.view.View.resolveSize(r5, r5)
                char r12 = (char) r12
                int r13 = android.view.View.combineMeasuredStates(r5, r5)
                int r13 = 563 - r13
                java.lang.Object[] r15 = new java.lang.Object[r8]
                m(r14, r12, r13, r15)
                r12 = r15[r5]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r10 = new java.lang.String[]{r10, r12}
                int r12 = android.view.ViewConfiguration.getJumpTapTimeout()
                r13 = 16
                int r12 = r12 >> r13
                int r12 = -r12
                r13 = r12 & 30
                r12 = r12 | 30
                int r13 = r13 + r12
                int r12 = android.view.View.resolveSizeAndState(r5, r5, r5)
                char r12 = (char) r12
                long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r27 = 0
                int r8 = (r14 > r27 ? 1 : (r14 == r27 ? 0 : -1))
                int r8 = ~r8
                int r8 = 995 - r8
                r14 = 1
                java.lang.Object[] r15 = new java.lang.Object[r14]
                m(r13, r12, r8, r15)
                r8 = r15[r5]
                java.lang.String r8 = (java.lang.String) r8
                int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)
                int r12 = -r12
                r13 = 11
                r15 = r12 ^ 11
                r12 = r12 & r13
                int r12 = r12 << r14
                int r15 = r15 + r12
                int r12 = android.view.View.MeasureSpec.getSize(r5)
                char r12 = (char) r12
                long r27 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)
                r29 = 0
                int r13 = (r27 > r29 ? 1 : (r27 == r29 ? 0 : -1))
                r5 = r13 | 1027(0x403, float:1.439E-42)
                int r5 = r5 << r14
                r13 = r13 ^ 1027(0x403, float:1.439E-42)
                int r5 = r5 - r13
                java.lang.Object[] r13 = new java.lang.Object[r14]
                m(r15, r12, r5, r13)
                r5 = 0
                r12 = r13[r5]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r8 = new java.lang.String[]{r8, r12}
                long r12 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r27 = 0
                int r15 = (r12 > r27 ? 1 : (r12 == r27 ? 0 : -1))
                r12 = 20
                int r13 = 20 - r15
                int r15 = android.view.View.resolveSizeAndState(r5, r5, r5)
                char r15 = (char) r15
                int r23 = android.os.Process.getThreadPriority(r5)
                r5 = r23 ^ 20
                r27 = r23 & 20
                r12 = 1
                int r14 = r27 << 1
                int r5 = r5 + r14
                r14 = 6
                int r5 = r5 >> r14
                int r5 = -r5
                r14 = r5 ^ 1038(0x40e, float:1.455E-42)
                r5 = r5 & 1038(0x40e, float:1.455E-42)
                int r5 = r5 << r12
                int r14 = r14 + r5
                java.lang.Object[] r5 = new java.lang.Object[r12]
                m(r13, r15, r14, r5)
                r13 = 0
                r5 = r5[r13]
                java.lang.String r5 = (java.lang.String) r5
                int r14 = android.view.KeyEvent.normalizeMetaState(r13)
                r15 = 5
                int r14 = r14 + r15
                r15 = 48
                int r27 = android.text.TextUtils.lastIndexOf(r4, r15)
                int r15 = r27 + 1
                char r15 = (char) r15
                int r12 = android.view.View.MeasureSpec.getMode(r13)
                int r12 = -r12
                r13 = r12 & 1057(0x421, float:1.481E-42)
                r12 = r12 | 1057(0x421, float:1.481E-42)
                int r13 = r13 + r12
                r27 = r9
                r12 = 1
                java.lang.Object[] r9 = new java.lang.Object[r12]
                m(r14, r15, r13, r9)
                r13 = 0
                r9 = r9[r13]
                java.lang.String r9 = (java.lang.String) r9
                java.lang.String[] r5 = new java.lang.String[]{r5, r9}
                int r9 = android.view.Gravity.getAbsoluteGravity(r13, r13)
                int r9 = -r9
                int r9 = ~r9
                r14 = 18
                int r9 = 18 - r9
                float r14 = android.media.AudioTrack.getMaxVolume()
                r15 = 0
                int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
                int r14 = 1 - r14
                char r14 = (char) r14
                int r15 = android.graphics.Color.red(r13)
                int r15 = -r15
                int r15 = -r15
                r13 = r15 | 1062(0x426, float:1.488E-42)
                int r13 = r13 << r12
                r15 = r15 ^ 1062(0x426, float:1.488E-42)
                int r13 = r13 - r15
                java.lang.Object[] r15 = new java.lang.Object[r12]
                m(r9, r14, r13, r15)
                r9 = 0
                r13 = r15[r9]
                java.lang.String r13 = (java.lang.String) r13
                java.lang.String[] r9 = new java.lang.String[]{r13}
                int r13 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r14 = 16
                int r13 = r13 >> r14
                int r13 = -r13
                r15 = r13 | 16
                int r15 = r15 << r12
                r13 = r13 ^ r14
                int r15 = r15 - r13
                int r13 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r13 = (byte) r13
                int r13 = -r13
                r14 = 61205(0xef15, float:8.5766E-41)
                r14 = r14 & r13
                r28 = 61205(0xef15, float:8.5766E-41)
                r13 = r13 | r28
                int r14 = r14 + r13
                char r13 = (char) r14
                int r14 = android.view.ViewConfiguration.getKeyRepeatDelay()
                r28 = 16
                int r14 = r14 >> 16
                int r14 = -r14
                r12 = r14 & 1081(0x439, float:1.515E-42)
                r14 = r14 | 1081(0x439, float:1.515E-42)
                int r12 = r12 + r14
                r28 = r11
                r14 = 1
                java.lang.Object[] r11 = new java.lang.Object[r14]
                m(r15, r13, r12, r11)
                r12 = 0
                r11 = r11[r12]
                java.lang.String r11 = (java.lang.String) r11
                java.lang.String[] r11 = new java.lang.String[]{r11}
                long r12 = android.os.SystemClock.uptimeMillis()
                r29 = 0
                int r15 = (r12 > r29 ? 1 : (r12 == r29 ? 0 : -1))
                r12 = 18
                int r15 = r15 + r12
                int r12 = android.view.ViewConfiguration.getFadingEdgeLength()
                r13 = 16
                int r12 = r12 >> r13
                int r12 = -r12
                r13 = r12 ^ 29158(0x71e6, float:4.0859E-41)
                r12 = r12 & 29158(0x71e6, float:4.0859E-41)
                r14 = 1
                int r12 = r12 << r14
                int r13 = r13 + r12
                char r12 = (char) r13
                int r13 = android.os.Process.myPid()
                int r13 = r13 >> 22
                int r13 = 1097 - r13
                java.lang.Object[] r0 = new java.lang.Object[r14]
                m(r15, r12, r13, r0)
                r12 = 0
                r0 = r0[r12]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String[] r0 = new java.lang.String[]{r0}
                float r12 = android.view.ViewConfiguration.getScrollFriction()
                r13 = 0
                int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
                int r12 = -r12
                int r12 = ~r12
                int r12 = 19 - r12
                int r13 = android.view.ViewConfiguration.getScrollBarSize()
                int r13 = r13 >> 8
                int r13 = -r13
                r15 = 34174(0x857e, float:4.7888E-41)
                r15 = r15 ^ r13
                r29 = 34174(0x857e, float:4.7888E-41)
                r13 = r13 & r29
                r14 = 1
                int r13 = r13 << r14
                int r15 = r15 + r13
                char r13 = (char) r15
                r30 = r0
                r14 = 0
                r15 = 48
                int r0 = android.text.TextUtils.lastIndexOf(r4, r15, r14)
                r15 = r0 ^ 1117(0x45d, float:1.565E-42)
                r0 = r0 & 1117(0x45d, float:1.565E-42)
                r14 = 1
                int r0 = r0 << r14
                int r15 = r15 + r0
                java.lang.Object[] r0 = new java.lang.Object[r14]
                m(r12, r13, r15, r0)
                r12 = 0
                r0 = r0[r12]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String[] r0 = new java.lang.String[]{r0}
                int r13 = android.view.ViewConfiguration.getTapTimeout()
                r15 = 16
                int r13 = r13 >> r15
                int r13 = r13 + 23
                int r29 = android.view.ViewConfiguration.getKeyRepeatDelay()
                int r14 = r29 >> 16
                char r14 = (char) r14
                int r15 = android.text.TextUtils.indexOf(r4, r4, r12, r12)
                int r15 = 1135 - r15
                r29 = r0
                r12 = 1
                java.lang.Object[] r0 = new java.lang.Object[r12]
                m(r13, r14, r15, r0)
                r13 = 0
                r0 = r0[r13]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String[] r0 = new java.lang.String[]{r0}
                int r14 = android.text.TextUtils.indexOf(r4, r4)
                int r14 = r14 + 21
                long r31 = android.widget.ExpandableListView.getPackedPositionForGroup(r13)
                r38 = 0
                int r15 = (r31 > r38 ? 1 : (r31 == r38 ? 0 : -1))
                char r15 = (char) r15
                long r31 = android.view.ViewConfiguration.getZoomControlsTimeout()
                int r12 = (r31 > r38 ? 1 : (r31 == r38 ? 0 : -1))
                int r12 = r12 + 1157
                r31 = r0
                r13 = 1
                java.lang.Object[] r0 = new java.lang.Object[r13]
                m(r14, r15, r12, r0)
                r12 = 0
                r0 = r0[r12]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String[] r0 = new java.lang.String[]{r0}
                int r14 = android.graphics.Color.alpha(r12)
                r15 = 24
                int r14 = 24 - r14
                int r15 = android.view.ViewConfiguration.getLongPressTimeout()
                r32 = 16
                int r15 = r15 >> 16
                int r15 = -r15
                int r15 = ~r15
                r32 = 44723(0xaeb3, float:6.267E-41)
                int r15 = r32 - r15
                char r15 = (char) r15
                float r32 = android.util.TypedValue.complexToFloat(r12)
                r25 = 0
                int r13 = (r32 > r25 ? 1 : (r32 == r25 ? 0 : -1))
                int r13 = -r13
                int r13 = -r13
                int r13 = ~r13
                int r13 = 1178 - r13
                r32 = r0
                r12 = 1
                java.lang.Object[] r0 = new java.lang.Object[r12]
                m(r14, r15, r13, r0)
                r13 = 0
                r0 = r0[r13]
                java.lang.String r0 = (java.lang.String) r0
                r14 = r37
                java.lang.String[] r0 = new java.lang.String[]{r0, r14}
                r15 = 48
                int r12 = android.text.TextUtils.indexOf(r4, r15)
                int r12 = ~r12
                int r12 = 28 - r12
                int r15 = android.view.View.resolveSizeAndState(r13, r13, r13)
                char r13 = (char) r15
                int r15 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r15 = r15 >> 8
                int r15 = -r15
                int r15 = -r15
                r37 = r0
                r0 = r15 | 1203(0x4b3, float:1.686E-42)
                r58 = r11
                r11 = 1
                int r0 = r0 << r11
                r15 = r15 ^ 1203(0x4b3, float:1.686E-42)
                int r0 = r0 - r15
                java.lang.Object[] r15 = new java.lang.Object[r11]
                m(r12, r13, r0, r15)
                r0 = 0
                r12 = r15[r0]
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String[] r12 = new java.lang.String[]{r12, r14}
                int r13 = android.view.View.MeasureSpec.getSize(r0)
                int r13 = -r13
                r15 = r13 | 27
                int r15 = r15 << r11
                r13 = r13 ^ 27
                int r15 = r15 - r13
                int r13 = android.text.TextUtils.getCapsMode(r4, r0, r0)
                int r0 = -r13
                r13 = r0 & 440(0x1b8, float:6.17E-43)
                r0 = r0 | 440(0x1b8, float:6.17E-43)
                int r13 = r13 + r0
                char r0 = (char) r13
                int r13 = android.view.KeyEvent.getMaxKeyCode()
                r33 = 16
                int r13 = r13 >> 16
                int r13 = -r13
                r11 = r13 & 1231(0x4cf, float:1.725E-42)
                r13 = r13 | 1231(0x4cf, float:1.725E-42)
                int r11 = r11 + r13
                r33 = r12
                r13 = 1
                java.lang.Object[] r12 = new java.lang.Object[r13]
                m(r15, r0, r11, r12)
                r0 = 0
                r11 = r12[r0]
                java.lang.String r11 = (java.lang.String) r11
                java.lang.String[] r11 = new java.lang.String[]{r11, r14}
                int r12 = android.view.View.MeasureSpec.getSize(r0)
                int r0 = -r12
                r12 = r0 & 31
                r0 = r0 | 31
                int r12 = r12 + r0
                int r0 = android.os.Process.getGidForName(r4)
                int r0 = -r0
                int r0 = -r0
                r13 = 1
                r15 = r0 ^ 1
                r0 = r0 & r13
                int r0 = r0 << r13
                int r15 = r15 + r0
                char r0 = (char) r15
                int r15 = android.view.MotionEvent.axisFromString(r4)
                int r15 = -r15
                r59 = r11
                r11 = r15 | 1257(0x4e9, float:1.761E-42)
                int r11 = r11 << r13
                r15 = r15 ^ 1257(0x4e9, float:1.761E-42)
                int r11 = r11 - r15
                java.lang.Object[] r15 = new java.lang.Object[r13]
                m(r12, r0, r11, r15)
                r0 = 0
                r11 = r15[r0]
                java.lang.String r11 = (java.lang.String) r11
                java.lang.String[] r0 = new java.lang.String[]{r11, r14}
                int r11 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r12 = 16
                int r11 = r11 >> r12
                int r11 = -r11
                r12 = r11 & 27
                r11 = r11 | 27
                int r12 = r12 + r11
                int r11 = android.view.KeyEvent.keyCodeFromString(r4)
                char r11 = (char) r11
                r38 = 0
                int r15 = android.widget.ExpandableListView.getPackedPositionType(r38)
                r13 = r15 & 1289(0x509, float:1.806E-42)
                r15 = r15 | 1289(0x509, float:1.806E-42)
                int r13 = r13 + r15
                r60 = r4
                r15 = 1
                java.lang.Object[] r4 = new java.lang.Object[r15]
                m(r12, r11, r13, r4)
                r11 = 0
                r4 = r4[r11]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String[] r4 = new java.lang.String[]{r4, r14}
                int r11 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r12 = 16
                int r11 = r11 >> r12
                int r11 = -r11
                r13 = r11 ^ 32
                r34 = 32
                r11 = r11 & 32
                int r11 = r11 << r15
                int r13 = r13 + r11
                int r11 = android.view.ViewConfiguration.getJumpTapTimeout()
                int r11 = r11 >> r12
                char r11 = (char) r11
                r61 = r4
                r12 = 0
                int r4 = android.graphics.ImageFormat.getBitsPerPixel(r12)
                int r4 = r4 + 1317
                r62 = r0
                java.lang.Object[] r0 = new java.lang.Object[r15]
                m(r13, r11, r4, r0)
                r0 = r0[r12]
                java.lang.String r0 = (java.lang.String) r0
                java.lang.String[] r0 = new java.lang.String[]{r0, r14}
                r4 = 24
                java.lang.String[][] r4 = new java.lang.String[r4][]
                r4[r12] = r7
                r4[r15] = r2
                r7 = 2
                r4[r7] = r3
                r3 = 3
                r4[r3] = r6
                r3 = 4
                r4[r3] = r57
                r3 = 5
                r4[r3] = r54
                r3 = 6
                r4[r3] = r56
                r3 = 7
                r4[r3] = r55
                r3 = 8
                r4[r3] = r1
                r1 = 9
                r4[r1] = r10
                r1 = 10
                r4[r1] = r8
                r1 = 11
                r4[r1] = r5
                r1 = 12
                r4[r1] = r9
                r4[r18] = r58
                r1 = 14
                r4[r1] = r30
                r1 = 15
                r4[r1] = r29
                r1 = 16
                r4[r1] = r31
                r4[r17] = r32
                r1 = 18
                r4[r1] = r37
                r1 = 19
                r4[r1] = r33
                r1 = 20
                r4[r1] = r59
                r1 = 21
                r4[r1] = r62
                r1 = 22
                r4[r1] = r61
                r4[r16] = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r6 = r74
                r1 = 0
                r3 = 0
            L_0x26fe:
                r5 = 24
                if (r1 >= r5) goto L_0x2819
                r5 = r4[r1]
                r7 = 0
                r8 = r5[r7]
                r2 = 1
                java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x0143 }
                r9[r7] = r8     // Catch:{ all -> 0x0143 }
                r8 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0143 }
                if (r8 != 0) goto L_0x2757
                r11 = r60
                r10 = 48
                int r8 = android.text.TextUtils.lastIndexOf(r11, r10, r7, r7)     // Catch:{ all -> 0x0143 }
                int r54 = r8 + 25
                float r8 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0143 }
                r10 = 52381(0xcc9d, float:7.3401E-41)
                r12 = 0
                int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
                int r8 = r8 + r10
                char r8 = (char) r8     // Catch:{ all -> 0x0143 }
                int r10 = android.text.TextUtils.getOffsetBefore(r11, r7)     // Catch:{ all -> 0x0143 }
                int r10 = 1923 - r10
                byte r12 = (byte) r7     // Catch:{ all -> 0x0143 }
                byte r13 = (byte) r12     // Catch:{ all -> 0x0143 }
                byte[] r14 = $$a     // Catch:{ all -> 0x0143 }
                int r14 = r14.length     // Catch:{ all -> 0x0143 }
                byte r14 = (byte) r14     // Catch:{ all -> 0x0143 }
                r2 = 1
                java.lang.Object[] r15 = new java.lang.Object[r2]     // Catch:{ all -> 0x0143 }
                n(r12, r13, r14, r15)     // Catch:{ all -> 0x0143 }
                r12 = r15[r7]     // Catch:{ all -> 0x0143 }
                r59 = r12
                java.lang.String r59 = (java.lang.String) r59     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r12 = new java.lang.Class[r2]     // Catch:{ all -> 0x0143 }
                r12[r7] = r36     // Catch:{ all -> 0x0143 }
                r57 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r58 = 0
                r55 = r8
                r56 = r10
                r60 = r12
                java.lang.Object r8 = com.facetec.sdk.jf.c(r54, r55, r56, r57, r58, r59, r60)     // Catch:{ all -> 0x0143 }
                goto L_0x2759
            L_0x2757:
                r11 = r60
            L_0x2759:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0143 }
                r7 = 0
                java.lang.Object r8 = r8.invoke(r7, r9)     // Catch:{ all -> 0x0143 }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0143 }
                int r7 = r5.length
                r2 = 1
                java.lang.Object[] r7 = java.util.Arrays.copyOfRange(r5, r2, r7)
                java.lang.String[] r7 = (java.lang.String[]) r7
                if (r8 == 0) goto L_0x27a2
                int r9 = f11675d
                int r9 = r9 + 101
                int r10 = r9 % 128
                f11676e = r10
                r10 = 2
                int r9 = r9 % r10
                if (r9 == 0) goto L_0x27fd
                int r9 = r8.length()
                if (r9 == 0) goto L_0x27a2
                int r5 = r5.length
                r2 = 1
                if (r5 == r2) goto L_0x27a5
                int r5 = r7.length
                r9 = 0
            L_0x2784:
                if (r9 >= r5) goto L_0x27a1
                r10 = r7[r9]
                boolean r10 = r8.contains(r10)
                if (r10 != 0) goto L_0x2799
                int r9 = r9 + 68
                r10 = r9 | -67
                r2 = 1
                int r10 = r10 << r2
                r9 = r9 ^ -67
                int r9 = r10 - r9
                goto L_0x2784
            L_0x2799:
                r2 = 1
                com.facetec.sdk.fa.AnonymousClass16.b()
                com.facetec.sdk.qc.d.a()
                goto L_0x27a5
            L_0x27a1:
                r2 = 1
            L_0x27a2:
                r7 = r74
                goto L_0x2802
            L_0x27a5:
                r5 = r3 | 1
                int r5 = r5 << r2
                r3 = r3 ^ r2
                int r5 = r5 - r3
                r3 = 10
                r6 = r1 & 10
                r7 = r1 | 10
                int r6 = r6 + r7
                int r3 = ~r6
                r7 = r74
                r3 = r3 & r7
                r6 = r6 & r28
                r6 = r6 | r3
                java.lang.StringBuilder r3 = z.e.b(r8)
                int r9 = android.view.ViewConfiguration.getLongPressTimeout()
                r10 = 16
                int r9 = r9 >> r10
                int r9 = -r9
                int r9 = -r9
                r2 = 1
                r10 = r9 ^ 1
                r9 = r9 & r2
                int r9 = r9 << r2
                int r10 = r10 + r9
                r9 = 0
                int r12 = android.graphics.ImageFormat.getBitsPerPixel(r9)
                r9 = r12 | 8858(0x229a, float:1.2413E-41)
                int r9 = r9 << r2
                r12 = r12 ^ 8858(0x229a, float:1.2413E-41)
                int r9 = r9 - r12
                char r9 = (char) r9
                int r12 = android.os.Process.myPid()
                int r12 = r12 >> 22
                int r12 = -r12
                r13 = r12 & 1348(0x544, float:1.889E-42)
                r12 = r12 | 1348(0x544, float:1.889E-42)
                int r13 = r13 + r12
                r2 = 1
                java.lang.Object[] r12 = new java.lang.Object[r2]
                m(r10, r9, r13, r12)
                r9 = 0
                r10 = r12[r9]
                java.lang.String r10 = (java.lang.String) r10
                r3.append(r10)
                r3.append(r8)
                java.lang.String r3 = r3.toString()
                r0.add(r3)
                r3 = r5
                goto L_0x2802
            L_0x27fd:
                r8.length()
                r0 = 0
                throw r0
            L_0x2802:
                r5 = r1 ^ -54
                r1 = r1 & -54
                r2 = 1
                int r1 = r1 << r2
                int r5 = r5 + r1
                int r1 = r5 + 55
                int r5 = f11675d
                r8 = r5 & 1
                r5 = r5 | r2
                int r8 = r8 + r5
                int r8 = r8 % 128
                f11676e = r8
                r60 = r11
                goto L_0x26fe
            L_0x2819:
                r7 = r74
                r11 = r60
                r1 = 2
                if (r3 <= r1) goto L_0x2884
                r1 = 5
                java.lang.Object[] r3 = new java.lang.Object[r1]
                r1 = 1
                int[] r2 = new int[r1]
                r4 = 0
                r3[r4] = r2
                int[] r5 = new int[r1]
                r3[r1] = r5
                int[] r8 = new int[r1]
                r1 = 4
                r3[r1] = r8
                int[] r5 = (int[]) r5
                r5[r4] = r7
                int[] r2 = (int[]) r2
                r2[r4] = r6
                r1 = 2
                r3[r1] = r0
                r0 = 0
                r1 = 3
                r3[r1] = r0
                r0 = -436249090(0xffffffffe5ff5dfe, float:-1.5074216E23)
                r0 = r0 | r7
                int r0 = r0 * -627
                r1 = 857195956(0x3317c5b4, float:3.5337237E-8)
                int r0 = r0 + r1
                r1 = 454206257(0x1b12a331, float:1.2129567E-22)
                r1 = r1 | r7
                int r1 = ~r1
                r2 = 503445059(0x1e01f643, float:6.880129E-21)
                r1 = r1 | r2
                int r1 = r1 * -627
                int r1 = r1 + r0
                r0 = -454206258(0xffffffffe4ed5cce, float:-3.5028525E22)
                r0 = r28 | r0
                int r0 = ~r0
                r2 = r2 | r7
                int r2 = ~r2
                r0 = r0 | r2
                int r0 = r0 * 627
                int r0 = r0 + r1
                r1 = 1
                int r2 = r0 << 1
                int r2 = r2 - r0
                int r0 = r2 << 13
                int r4 = ~r0
                r4 = r4 & r2
                int r2 = ~r2
                r0 = r0 & r2
                r0 = r0 | r4
                int r2 = r0 >>> 17
                r4 = r0 & r2
                int r4 = ~r4
                r0 = r0 | r2
                r0 = r0 & r4
                r2 = 5
                int r4 = r0 << 5
                int r5 = ~r4
                r5 = r5 & r0
                int r0 = ~r0
                r0 = r0 & r4
                r0 = r0 | r5
                int[] r8 = (int[]) r8
                r4 = 0
                r8[r4] = r0
                r2 = 0
                goto L_0x28f0
            L_0x2884:
                r2 = 5
                r4 = 0
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r0 = 1
                int[] r1 = new int[r0]
                r3[r4] = r1
                int[] r2 = new int[r0]
                r3[r0] = r2
                int[] r5 = new int[r0]
                r0 = 4
                r3[r0] = r5
                int[] r2 = (int[]) r2
                r2[r4] = r7
                int[] r1 = (int[]) r1
                r1[r4] = r7
                r0 = 0
                r1 = 2
                r3[r1] = r0
                r1 = 3
                r3[r1] = r0
                long r0 = android.os.SystemClock.uptimeMillis()
                int r1 = (int) r0
                r0 = 648446000(0x26a68030, float:1.1553309E-15)
                r0 = r0 | r1
                int r0 = ~r0
                r2 = 152130370(0x9115342, float:1.7492888E-33)
                r0 = r0 | r2
                int r2 = ~r1
                r4 = -102891569(0xfffffffff9ddffcf, float:-1.4408575E35)
                r2 = r2 | r4
                int r2 = ~r2
                r0 = r0 | r2
                int r0 = r0 * -470
                r4 = -1463931331(0xffffffffa8be2e3d, float:-2.111429E-14)
                int r0 = r0 + r4
                r4 = 800576370(0x2fb7d372, float:3.3437747E-10)
                r1 = r1 | r4
                int r1 = ~r1
                r1 = r1 | r2
                int r1 = r1 * 470
                int r1 = r1 + r0
                r0 = 1
                int r2 = r1 << 1
                int r2 = r2 - r1
                int r1 = -r2
                int r1 = -r1
                int r2 = r1 << 1
                int r2 = r2 - r1
                int r1 = r2 << 13
                r4 = r2 & r1
                int r4 = ~r4
                r1 = r1 | r2
                r1 = r1 & r4
                int r2 = r1 >>> 17
                int r4 = ~r2
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r4
                r2 = 5
                int r4 = r1 << 5
                r2 = r1 & r4
                int r2 = ~r2
                r1 = r1 | r4
                r1 = r1 & r2
                r2 = 4
                r4 = r3[r2]
                int[] r4 = (int[]) r4
                r2 = 0
                r4[r2] = r1
            L_0x28f0:
                r1 = r3[r2]
                int[] r1 = (int[]) r1
                r1 = r1[r2]
                if (r1 == r7) goto L_0x2963
                int r4 = f11675d
                int r4 = r4 + 85
                int r4 = r4 % 128
                f11676e = r4
                r4 = 5
                java.lang.Object[] r5 = new java.lang.Object[r4]
                r0 = 1
                int[] r4 = new int[r0]
                r5[r2] = r4
                int[] r6 = new int[r0]
                r5[r0] = r6
                int[] r0 = new int[r0]
                r8 = 4
                r5[r8] = r0
                r8 = 2
                r3 = r3[r8]
                java.util.List r3 = (java.util.List) r3
                int[] r6 = (int[]) r6
                r6[r2] = r7
                int[] r4 = (int[]) r4
                r4[r2] = r1
                r5[r8] = r3
                r1 = 0
                r2 = 3
                r5[r2] = r1
                r1 = 655587119(0x2713772f, float:2.0464958E-15)
                r1 = r1 | r7
                int r1 = ~r1
                r2 = 604110849(0x24020001, float:2.818926E-17)
                r2 = r2 | r1
                int r2 = r2 * -476
                r3 = -1629949395(0xffffffff9ed8f22d, float:-2.2970051E-20)
                int r2 = r2 + r3
                int r1 = r1 * 952
                int r1 = r1 + r2
                r2 = 655587119(0x2713772f, float:2.0464958E-15)
                r2 = r28 | r2
                int r2 = ~r2
                r3 = 476(0x1dc, float:6.67E-43)
                r4 = 16
                int r1 = android.support.v4.media.session.h.k(r2, r3, r1, r4)
                int r1 = -r1
                int r1 = -r1
                r2 = r76 & r1
                r1 = r76 | r1
                int r2 = r2 + r1
                int r1 = r2 << 13
                int r3 = ~r1
                r3 = r3 & r2
                int r2 = ~r2
                r1 = r1 & r2
                r1 = r1 | r3
                int r2 = r1 >>> 17
                r3 = r1 & r2
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                r2 = 5
                int r2 = r1 << 5
                r1 = r1 ^ r2
                int[] r0 = (int[]) r0
                r2 = 0
                r0[r2] = r1
                return r5
            L_0x2963:
                long r1 = android.view.ViewConfiguration.getZoomControlsTimeout()
                r3 = 0
                int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                int r1 = -r5
                int r1 = -r1
                r2 = r1 & 15
                r1 = r1 | 15
                int r2 = r2 + r1
                r1 = 0
                r3 = 0
                float r4 = android.util.TypedValue.complexToFraction(r3, r1, r1)
                int r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                int r1 = -r3
                int r1 = ~r1
                int r1 = 2231 - r1
                char r1 = (char) r1
                int r3 = android.os.Process.myPid()
                int r3 = r3 >> 22
                int r3 = -r3
                r4 = r3 ^ 634(0x27a, float:8.88E-43)
                r3 = r3 & 634(0x27a, float:8.88E-43)
                r0 = 1
                int r3 = r3 << r0
                int r4 = r4 + r3
                java.lang.Object[] r3 = new java.lang.Object[r0]
                m(r2, r1, r4, r3)
                r1 = 0
                r2 = r3[r1]
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch:{ all -> 0x0143 }
                r3[r1] = r2     // Catch:{ all -> 0x0143 }
                r2 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0143 }
                if (r2 != 0) goto L_0x29e6
                int r2 = android.view.KeyEvent.getDeadChar(r1, r1)     // Catch:{ all -> 0x0143 }
                r4 = 24
                int r54 = 24 - r2
                int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0143 }
                r4 = 16
                int r2 = r2 >> r4
                r4 = 52382(0xcc9e, float:7.3403E-41)
                int r4 = r4 - r2
                char r2 = (char) r4     // Catch:{ all -> 0x0143 }
                r4 = 0
                float r5 = android.util.TypedValue.complexToFraction(r1, r4, r4)     // Catch:{ all -> 0x0143 }
                int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
                int r4 = r5 + 1923
                byte r5 = (byte) r1     // Catch:{ all -> 0x0143 }
                byte r6 = (byte) r5     // Catch:{ all -> 0x0143 }
                byte[] r8 = $$a     // Catch:{ all -> 0x0143 }
                int r8 = r8.length     // Catch:{ all -> 0x0143 }
                byte r8 = (byte) r8     // Catch:{ all -> 0x0143 }
                r0 = 1
                java.lang.Object[] r9 = new java.lang.Object[r0]     // Catch:{ all -> 0x0143 }
                n(r5, r6, r8, r9)     // Catch:{ all -> 0x0143 }
                r5 = r9[r1]     // Catch:{ all -> 0x0143 }
                r59 = r5
                java.lang.String r59 = (java.lang.String) r59     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch:{ all -> 0x0143 }
                r5[r1] = r36     // Catch:{ all -> 0x0143 }
                r57 = 1530321999(0x5b36dc4f, float:5.1470678E16)
                r58 = 0
                r55 = r2
                r56 = r4
                r60 = r5
                java.lang.Object r2 = com.facetec.sdk.jf.c(r54, r55, r56, r57, r58, r59, r60)     // Catch:{ all -> 0x0143 }
            L_0x29e6:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0143 }
                r1 = 0
                java.lang.Object r2 = r2.invoke(r1, r3)     // Catch:{ all -> 0x0143 }
                if (r2 != 0) goto L_0x29f5
                com.facetec.sdk.nq.e.b()
                r1 = 0
                goto L_0x2aec
            L_0x29f5:
                r1 = 2
                java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0143 }
                r1 = 42
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0143 }
                r0 = 1
                r3[r0] = r1     // Catch:{ all -> 0x0143 }
                r1 = 0
                r3[r1] = r2     // Catch:{ all -> 0x0143 }
                r2 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0143 }
                if (r2 != 0) goto L_0x2a52
                r4 = 48
                int r2 = android.text.TextUtils.lastIndexOf(r11, r4, r1)     // Catch:{ all -> 0x0143 }
                int r54 = 23 - r2
                long r4 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0143 }
                r8 = 0
                int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                r0 = 1
                int r2 = 1 - r2
                char r2 = (char) r2     // Catch:{ all -> 0x0143 }
                int r4 = android.view.View.MeasureSpec.getMode(r1)     // Catch:{ all -> 0x0143 }
                int r4 = 689 - r4
                byte r5 = (byte) r1     // Catch:{ all -> 0x0143 }
                byte r6 = (byte) r5     // Catch:{ all -> 0x0143 }
                byte[] r8 = $$a     // Catch:{ all -> 0x0143 }
                int r8 = r8.length     // Catch:{ all -> 0x0143 }
                byte r8 = (byte) r8     // Catch:{ all -> 0x0143 }
                r0 = 1
                java.lang.Object[] r9 = new java.lang.Object[r0]     // Catch:{ all -> 0x0143 }
                n(r5, r6, r8, r9)     // Catch:{ all -> 0x0143 }
                r5 = r9[r1]     // Catch:{ all -> 0x0143 }
                r59 = r5
                java.lang.String r59 = (java.lang.String) r59     // Catch:{ all -> 0x0143 }
                r5 = 2
                java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x0143 }
                r6[r1] = r36     // Catch:{ all -> 0x0143 }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0143 }
                r0 = 1
                r6[r0] = r1     // Catch:{ all -> 0x0143 }
                r57 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r58 = 0
                r55 = r2
                r56 = r4
                r60 = r6
                java.lang.Object r2 = com.facetec.sdk.jf.c(r54, r55, r56, r57, r58, r59, r60)     // Catch:{ all -> 0x0143 }
            L_0x2a52:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0143 }
                r1 = 0
                java.lang.Object r2 = r2.invoke(r1, r3)     // Catch:{ all -> 0x0143 }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0143 }
                long r1 = r2.longValue()     // Catch:{ all -> 0x0143 }
                r3 = -219599467(0xfffffffff2e92d95, float:-9.2371344E30)
                long r3 = (long) r3
                r5 = -375(0xfffffffffffffe89, float:NaN)
                long r5 = (long) r5
                long r8 = r5 * r3
                long r5 = r5 * r1
                long r5 = r5 + r8
                r8 = 376(0x178, float:5.27E-43)
                long r8 = (long) r8
                long r12 = r3 ^ r40
                long r14 = r1 ^ r40
                long r14 = r14 | r12
                long r14 = r14 ^ r40
                long r14 = r42 | r14
                long r20 = r3 | r1
                long r20 = r20 ^ r40
                long r14 = r14 | r20
                long r14 = r14 * r8
                long r14 = r14 + r5
                r5 = -376(0xfffffffffffffe88, float:NaN)
                long r5 = (long) r5
                long r3 = r44 | r3
                long r3 = r3 ^ r40
                long r3 = r3 | r20
                long r5 = r5 * r3
                long r5 = r5 + r14
                long r3 = r12 | r42
                long r3 = r3 ^ r40
                long r1 = r1 | r3
                long r8 = r8 * r1
                long r8 = r8 + r5
                r1 = 1857247014(0x6eb35726, float:2.7751586E28)
                long r1 = (long) r1
                long r8 = r8 + r1
                r1 = 32
                long r2 = r8 >> r1
                int r1 = (int) r2
                r2 = 1107660043(0x42058d0b, float:33.387737)
                r2 = r2 | r28
                int r2 = ~r2
                r3 = -1783995724(0xffffffff95aa62b4, float:-6.881818E-26)
                r2 = r2 | r3
                r3 = -1073745162(0xffffffffbffff2f6, float:-1.9996021)
                r3 = r3 | r7
                int r3 = ~r3
                r2 = r2 | r3
                int r2 = r2 * -502
                r4 = -775429470(0xffffffffd1c7e2a2, float:-1.07312595E11)
                int r2 = r2 + r4
                r4 = -676335681(0xffffffffd7afefbf, float:-3.86888473E14)
                r4 = r28 | r4
                int r4 = ~r4
                r3 = r3 | r4
                int r3 = r3 * 502
                int r3 = r3 + r2
                r1 = r1 & r3
                int r2 = (int) r8
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r3 = r3.maxMemory()
                int r4 = (int) r3
                int r3 = ~r4
                r5 = -904481470(0xffffffffca16b542, float:-2469200.5)
                r5 = r5 | r3
                int r5 = ~r5
                r6 = 25231397(0x1810025, float:4.7387323E-38)
                r5 = r5 | r6
                r6 = -1074009345(0xffffffffbffbeaff, float:-1.968109)
                r4 = r4 | r6
                int r4 = ~r4
                r5 = r5 | r4
                int r5 = r5 * -713
                r6 = -1891593118(0xffffffff8f409462, float:-9.494908E-30)
                int r5 = r5 + r6
                int r4 = r4 * 1426
                int r4 = r4 + r5
                r5 = -1953259417(0xffffffff8b93a067, float:-5.6863687E-32)
                r3 = r3 | r5
                int r3 = ~r3
                int r3 = r3 * 713
                int r3 = r3 + r4
                r2 = r2 & r3
                r1 = r1 | r2
            L_0x2aec:
                r2 = 1986687685(0x766a72c5, float:1.1887942E33)
                if (r1 == r2) goto L_0x3372
                r2 = -1514516938(0xffffffffa5ba4e36, float:-3.2318854E-16)
                if (r1 != r2) goto L_0x2af8
                goto L_0x3372
            L_0x2af8:
                int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                r2 = 24
                int r1 = r1 >> r2
                r3 = 14
                r4 = r1 | 14
                r0 = 1
                int r4 = r4 << r0
                r1 = r1 ^ r3
                int r4 = r4 - r1
                int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                int r1 = r1 >> r2
                char r1 = (char) r1
                int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r3 = 16
                int r2 = r2 >> r3
                int r2 = -r2
                r3 = r2 ^ 1349(0x545, float:1.89E-42)
                r2 = r2 & 1349(0x545, float:1.89E-42)
                r0 = 1
                int r2 = r2 << r0
                int r3 = r3 + r2
                java.lang.Object[] r2 = new java.lang.Object[r0]
                m(r4, r1, r3, r2)
                r1 = 0
                r2 = r2[r1]
                r54 = r2
                java.lang.String r54 = (java.lang.String) r54
                int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
                r2 = 24
                int r1 = r1 >> r2
                int r1 = 26 - r1
                int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r3 = 16
                int r2 = r2 >> r3
                int r2 = 8780 - r2
                char r2 = (char) r2
                int r4 = android.view.ViewConfiguration.getEdgeSlop()
                int r4 = r4 >> r3
                int r3 = -r4
                r4 = r3 | 1363(0x553, float:1.91E-42)
                r0 = 1
                int r4 = r4 << r0
                r3 = r3 ^ 1363(0x553, float:1.91E-42)
                int r4 = r4 - r3
                java.lang.Object[] r3 = new java.lang.Object[r0]
                m(r1, r2, r4, r3)
                r1 = 0
                r2 = r3[r1]
                r55 = r2
                java.lang.String r55 = (java.lang.String) r55
                long r1 = android.os.SystemClock.currentThreadTimeMillis()
                r3 = -32
                r4 = -32
                r5 = -32
                r6 = 990356(0xf1c94, float:1.387784E-39)
                r8 = -1578(0xfffffffffffff9d6, float:NaN)
                r9 = 33062(0x8126, float:4.633E-41)
                r10 = -1663(0xfffffffffffff981, float:NaN)
                r12 = -1
                int r14 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
                int r1 = -r14
                r2 = 18
                r12 = r1 ^ 18
                r1 = r1 & r2
                r0 = 1
                int r1 = r1 << r0
                int r12 = r12 + r1
                r1 = 0
                int r2 = android.text.TextUtils.indexOf(r11, r11, r1)
                int r2 = r2 + 3752
                char r2 = (char) r2
                int r13 = android.view.View.MeasureSpec.getSize(r1)
                int r13 = -r13
                r14 = r13 & 1389(0x56d, float:1.946E-42)
                r13 = r13 | 1389(0x56d, float:1.946E-42)
                int r14 = r14 + r13
                r0 = 1
                java.lang.Object[] r13 = new java.lang.Object[r0]
                m(r12, r2, r14, r13)
                r2 = r13[r1]
                r56 = r2
                java.lang.String r56 = (java.lang.String) r56
                r1 = 48
                int r2 = android.text.TextUtils.indexOf(r11, r1)
                int r1 = -r2
                r2 = 16
                r12 = r1 ^ 16
                r1 = r1 & r2
                int r1 = r1 << r0
                int r12 = r12 + r1
                int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
                int r1 = r1 >> r2
                char r1 = (char) r1
                int r13 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                int r13 = r13 >> r2
                int r2 = -r13
                r13 = r2 ^ 1406(0x57e, float:1.97E-42)
                r2 = r2 & 1406(0x57e, float:1.97E-42)
                int r2 = r2 << r0
                int r13 = r13 + r2
                java.lang.Object[] r2 = new java.lang.Object[r0]
                m(r12, r1, r13, r2)
                r1 = 0
                r2 = r2[r1]
                r57 = r2
                java.lang.String r57 = (java.lang.String) r57
                int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                r2 = 16
                int r1 = r1 >> r2
                int r1 = -r1
                int r1 = -r1
                r2 = r1 | 15
                int r2 = r2 << r0
                r1 = r1 ^ 15
                int r2 = r2 - r1
                r1 = 48
                r12 = 0
                int r13 = android.text.TextUtils.indexOf(r11, r1, r12)
                int r1 = -r13
                int r1 = ~r1
                int r1 = -2 - r1
                char r1 = (char) r1
                r12 = 0
                int r14 = android.widget.ExpandableListView.getPackedPositionGroup(r12)
                int r12 = -r14
                int r12 = -r12
                r13 = r12 ^ 1423(0x58f, float:1.994E-42)
                r12 = r12 & 1423(0x58f, float:1.994E-42)
                r0 = 1
                int r12 = r12 << r0
                int r13 = r13 + r12
                java.lang.Object[] r12 = new java.lang.Object[r0]
                m(r2, r1, r13, r12)
                r1 = 0
                r2 = r12[r1]
                r58 = r2
                java.lang.String r58 = (java.lang.String) r58
                int r2 = android.view.KeyEvent.getDeadChar(r1, r1)
                int r2 = r2 + 37
                r12 = 0
                int r14 = android.widget.ExpandableListView.getPackedPositionType(r12)
                int r12 = -r14
                int r12 = -r12
                int r12 = ~r12
                r13 = 36488(0x8e88, float:5.113E-41)
                int r13 = r13 - r12
                char r12 = (char) r13
                int r13 = android.view.View.MeasureSpec.getSize(r1)
                int r13 = 1438 - r13
                r0 = 1
                java.lang.Object[] r14 = new java.lang.Object[r0]
                m(r2, r12, r13, r14)
                r2 = r14[r1]
                r59 = r2
                java.lang.String r59 = (java.lang.String) r59
                int r2 = android.graphics.Color.alpha(r1)
                r12 = 12
                int r2 = 12 - r2
                int r12 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r12 = (byte) r12
                r13 = r12 ^ 1
                r12 = r12 & r0
                int r12 = r12 << r0
                int r13 = r13 + r12
                char r12 = (char) r13
                int r13 = android.text.TextUtils.getOffsetBefore(r11, r1)
                int r13 = -r13
                int r13 = -r13
                int r13 = ~r13
                int r13 = 1474 - r13
                java.lang.Object[] r14 = new java.lang.Object[r0]
                m(r2, r12, r13, r14)
                r2 = r14[r1]
                r60 = r2
                java.lang.String r60 = (java.lang.String) r60
                int r2 = android.os.Process.myTid()
                int r2 = r2 >> 22
                int r2 = ~r2
                r12 = 12
                int r2 = 12 - r2
                int r12 = android.text.TextUtils.getCapsMode(r11, r1, r1)
                int r1 = 7526 - r12
                char r1 = (char) r1
                int r12 = android.view.ViewConfiguration.getFadingEdgeLength()
                r13 = 16
                int r12 = r12 >> r13
                int r12 = -r12
                int r12 = -r12
                int r12 = ~r12
                int r12 = 1486 - r12
                r0 = 1
                java.lang.Object[] r13 = new java.lang.Object[r0]
                m(r2, r1, r12, r13)
                r1 = 0
                r2 = r13[r1]
                r61 = r2
                java.lang.String r61 = (java.lang.String) r61
                int r2 = android.view.View.MeasureSpec.getMode(r1)
                int r2 = -r2
                int r2 = -r2
                r12 = r2 | 22
                int r12 = r12 << r0
                r2 = r2 ^ 22
                int r12 = r12 - r2
                int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r13 = 16
                int r2 = r2 >> r13
                char r2 = (char) r2
                int r13 = android.view.View.combineMeasuredStates(r1, r1)
                int r13 = -r13
                int r13 = ~r13
                int r13 = 1499 - r13
                java.lang.Object[] r14 = new java.lang.Object[r0]
                m(r12, r2, r13, r14)
                r2 = r14[r1]
                r62 = r2
                java.lang.String r62 = (java.lang.String) r62
                int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
                r2 = 16
                int r1 = r1 >> r2
                int r2 = com.facetec.sdk.au.e.d()
                int r12 = r1 * -711
                int r12 = r12 + 22103
                r13 = r4 ^ r1
                r4 = r4 & r1
                r4 = r4 | r13
                int r4 = ~r4
                int r13 = ~r2
                r14 = r13 ^ r1
                r13 = r13 & r1
                r13 = r13 | r14
                int r13 = ~r13
                r14 = r4 ^ r13
                r4 = r4 & r13
                r4 = r4 | r14
                int r4 = r4 * -712
                int r4 = r4 + r12
                int r12 = ~r2
                r13 = r3 ^ r12
                r3 = r3 & r12
                r3 = r3 | r13
                r13 = r3 ^ r1
                r3 = r3 & r1
                r3 = r3 | r13
                int r3 = ~r3
                r13 = r1 ^ 31
                r14 = r1 & 31
                r13 = r13 | r14
                r14 = r13 ^ r2
                r2 = r2 & r13
                r2 = r2 | r14
                int r2 = ~r2
                r13 = r3 ^ r2
                r2 = r2 & r3
                r2 = r2 | r13
                int r2 = r2 * -712
                r3 = r4 | r2
                r0 = 1
                int r3 = r3 << r0
                r2 = r2 ^ r4
                int r3 = r3 - r2
                r1 = r1 | r12
                int r1 = ~r1
                r2 = r5 ^ r1
                r1 = r1 & r5
                r1 = r1 | r2
                int r1 = r1 * 712
                r2 = r3 ^ r1
                r1 = r1 & r3
                int r1 = r1 << r0
                int r2 = r2 + r1
                r3 = 0
                int r1 = android.widget.ExpandableListView.getPackedPositionType(r3)
                char r1 = (char) r1
                long r12 = android.os.SystemClock.uptimeMillis()
                int r5 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
                int r3 = -r5
                r4 = r3 ^ 1523(0x5f3, float:2.134E-42)
                r3 = r3 & 1523(0x5f3, float:2.134E-42)
                int r3 = r3 << r0
                int r4 = r4 + r3
                java.lang.Object[] r3 = new java.lang.Object[r0]
                m(r2, r1, r4, r3)
                r1 = 0
                r2 = r3[r1]
                r63 = r2
                java.lang.String r63 = (java.lang.String) r63
                r2 = 48
                int r3 = android.text.TextUtils.indexOf(r11, r2, r1, r1)
                int r2 = -r3
                int r2 = -r2
                r3 = r2 ^ 13
                r2 = r2 & 13
                int r2 = r2 << r0
                int r3 = r3 + r2
                long r4 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r12 = 0
                int r2 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
                r4 = -1
                int r2 = r2 + r4
                char r2 = (char) r2
                int r5 = android.view.View.combineMeasuredStates(r1, r1)
                int r5 = -r5
                r12 = r5 | 1553(0x611, float:2.176E-42)
                int r12 = r12 << r0
                r5 = r5 ^ 1553(0x611, float:2.176E-42)
                int r12 = r12 - r5
                java.lang.Object[] r5 = new java.lang.Object[r0]
                m(r3, r2, r12, r5)
                r2 = r5[r1]
                r64 = r2
                java.lang.String r64 = (java.lang.String) r64
                int r2 = android.os.Process.myPid()
                int r2 = r2 >> 22
                int r2 = -r2
                r3 = 12
                r5 = r2 ^ 12
                r2 = r2 & r3
                int r2 = r2 << r0
                int r5 = r5 + r2
                int r2 = android.view.KeyEvent.getDeadChar(r1, r1)
                int r1 = -r2
                r2 = r1 | 1132(0x46c, float:1.586E-42)
                int r2 = r2 << r0
                r1 = r1 ^ 1132(0x46c, float:1.586E-42)
                int r2 = r2 - r1
                char r1 = (char) r2
                int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r3 = 16
                int r2 = r2 >> r3
                int r2 = -r2
                int r2 = ~r2
                int r2 = 1564 - r2
                java.lang.Object[] r3 = new java.lang.Object[r0]
                m(r5, r1, r2, r3)
                r1 = 0
                r2 = r3[r1]
                r65 = r2
                java.lang.String r65 = (java.lang.String) r65
                long r1 = android.view.ViewConfiguration.getZoomControlsTimeout()
                r12 = 0
                int r3 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
                r1 = 11
                int r3 = r3 + r1
                r1 = 0
                float r2 = android.graphics.PointF.length(r1, r1)
                int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                int r1 = ~r2
                r2 = 36463(0x8e6f, float:5.1096E-41)
                int r2 = r2 - r1
                char r1 = (char) r2
                int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r12)
                int r2 = -r2
                int r5 = com.facetec.sdk.fa.AnonymousClass16.b()
                int r12 = r2 * 628
                r13 = r12 ^ r6
                r6 = r6 & r12
                r0 = 1
                int r6 = r6 << r0
                int r13 = r13 + r6
                r6 = r5 ^ 1577(0x629, float:2.21E-42)
                r12 = r5 & 1577(0x629, float:2.21E-42)
                r6 = r6 | r12
                int r12 = ~r2
                r14 = r6 ^ r12
                r6 = r6 & r12
                r6 = r6 | r14
                int r6 = r6 * -627
                int r6 = -r6
                int r6 = -r6
                r12 = r13 | r6
                r0 = 1
                int r12 = r12 << r0
                r6 = r6 ^ r13
                int r12 = r12 - r6
                r6 = r8 ^ r5
                r8 = r8 & r5
                r6 = r6 | r8
                int r6 = ~r6
                r8 = r2 ^ r6
                r6 = r6 & r2
                r6 = r6 | r8
                int r6 = r6 * -627
                int r6 = -r6
                int r6 = -r6
                r8 = r12 & r6
                r6 = r6 | r12
                int r8 = r8 + r6
                int r6 = ~r5
                r6 = r6 | 1577(0x629, float:2.21E-42)
                int r6 = ~r6
                r2 = r2 | r5
                int r2 = ~r2
                r5 = r6 ^ r2
                r2 = r2 & r6
                r2 = r2 | r5
                int r2 = r2 * 627
                int r2 = -r2
                int r2 = -r2
                r5 = r8 | r2
                r0 = 1
                int r5 = r5 << r0
                r2 = r2 ^ r8
                int r5 = r5 - r2
                java.lang.Object[] r2 = new java.lang.Object[r0]
                m(r3, r1, r5, r2)
                r1 = 0
                r2 = r2[r1]
                r66 = r2
                java.lang.String r66 = (java.lang.String) r66
                long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r1)
                r5 = 0
                int r1 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                int r1 = -r1
                int r1 = -r1
                r2 = 12
                r3 = r1 | 12
                int r3 = r3 << r0
                r1 = r1 ^ r2
                int r3 = r3 - r1
                int r1 = android.widget.ExpandableListView.getPackedPositionType(r5)
                char r1 = (char) r1
                int r2 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r2 = r2 >> 8
                int r2 = -r2
                int r2 = ~r2
                int r2 = 1588 - r2
                java.lang.Object[] r5 = new java.lang.Object[r0]
                m(r3, r1, r2, r5)
                r1 = 0
                r2 = r5[r1]
                r67 = r2
                java.lang.String r67 = (java.lang.String) r67
                int r2 = android.view.ViewConfiguration.getTouchSlop()
                int r2 = r2 >> 8
                int r2 = -r2
                r3 = 12
                r5 = r2 & 12
                r2 = r2 | r3
                int r5 = r5 + r2
                r2 = 48
                int r3 = android.text.TextUtils.lastIndexOf(r11, r2, r1)
                int r1 = 3678 - r3
                char r1 = (char) r1
                int r2 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                r3 = 16
                int r2 = r2 >> r3
                int r2 = -r2
                r3 = r2 ^ 1601(0x641, float:2.243E-42)
                r2 = r2 & 1601(0x641, float:2.243E-42)
                r0 = 1
                int r2 = r2 << r0
                int r3 = r3 + r2
                java.lang.Object[] r2 = new java.lang.Object[r0]
                m(r5, r1, r3, r2)
                r1 = 0
                r2 = r2[r1]
                r68 = r2
                java.lang.String r68 = (java.lang.String) r68
                int r1 = android.os.Process.myTid()
                int r1 = r1 >> 22
                int r1 = -r1
                int r1 = -r1
                r2 = 14
                r3 = r1 ^ 14
                r1 = r1 & r2
                int r1 = r1 << r0
                int r3 = r3 + r1
                float r1 = android.media.AudioTrack.getMinVolume()
                r2 = 0
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                char r1 = (char) r1
                r2 = 0
                int r5 = android.view.Gravity.getAbsoluteGravity(r2, r2)
                int r5 = -r5
                int r5 = -r5
                r6 = r5 | 1613(0x64d, float:2.26E-42)
                int r6 = r6 << r0
                r5 = r5 ^ 1613(0x64d, float:2.26E-42)
                int r6 = r6 - r5
                java.lang.Object[] r5 = new java.lang.Object[r0]
                m(r3, r1, r6, r5)
                r1 = r5[r2]
                r69 = r1
                java.lang.String r69 = (java.lang.String) r69
                int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                r3 = 16
                int r1 = r1 >> r3
                int r1 = -r1
                int r1 = -r1
                int r1 = ~r1
                r5 = 11
                int r15 = 11 - r1
                int r1 = android.graphics.ImageFormat.getBitsPerPixel(r2)
                r0 = 1
                int r1 = r1 + r0
                char r1 = (char) r1
                int r5 = android.view.ViewConfiguration.getFadingEdgeLength()
                int r5 = r5 >> r3
                int r3 = -r5
                int r3 = ~r3
                int r3 = 1626 - r3
                java.lang.Object[] r5 = new java.lang.Object[r0]
                m(r15, r1, r3, r5)
                r1 = r5[r2]
                r70 = r1
                java.lang.String r70 = (java.lang.String) r70
                r1 = 0
                float r2 = android.graphics.PointF.length(r1, r1)
                int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                r3 = r2 | 24
                int r3 = r3 << r0
                r0 = 24
                r2 = r2 ^ r0
                int r3 = r3 - r2
                float r0 = android.media.AudioTrack.getMinVolume()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                int r0 = -r0
                int r0 = -r0
                int r0 = ~r0
                r1 = 47531(0xb9ab, float:6.6605E-41)
                int r1 = r1 - r0
                char r0 = (char) r1
                r1 = 0
                int r2 = android.graphics.Color.alpha(r1)
                int r2 = -r2
                r6 = r2 ^ 1639(0x667, float:2.297E-42)
                r2 = r2 & 1639(0x667, float:2.297E-42)
                r5 = 1
                int r2 = r2 << r5
                int r6 = r6 + r2
                java.lang.Object[] r2 = new java.lang.Object[r5]
                m(r3, r0, r6, r2)
                r0 = r2[r1]
                r71 = r0
                java.lang.String r71 = (java.lang.String) r71
                int r0 = android.view.View.combineMeasuredStates(r1, r1)
                int r0 = r0 + 28
                int r2 = android.graphics.Color.alpha(r1)
                int r1 = -r2
                r2 = r1 & r9
                r1 = r1 | r9
                int r2 = r2 + r1
                char r1 = (char) r2
                int r2 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r2 = (byte) r2
                int r2 = -r2
                int r3 = com.facetec.sdk.C0497q.AnonymousClass4.d()
                int r6 = r2 * -751
                r8 = 1248162(0x130ba2, float:1.749047E-39)
                int r6 = r6 - r8
                int r8 = ~r2
                r9 = r8 ^ -1663(0xfffffffffffff981, float:NaN)
                r12 = r8 & -1663(0xfffffffffffff981, float:NaN)
                r9 = r9 | r12
                int r9 = ~r9
                r12 = r8 | r3
                int r12 = ~r12
                r13 = r9 ^ r12
                r9 = r9 & r12
                r9 = r9 | r13
                int r9 = r9 * 1504
                int r9 = r9 + r6
                int r6 = ~r2
                r6 = r6 | 1662(0x67e, float:2.329E-42)
                r12 = r6 ^ r3
                r3 = r3 & r6
                r3 = r3 | r12
                int r3 = ~r3
                int r3 = r3 * -1504
                r6 = r9 & r3
                r3 = r3 | r9
                int r6 = r6 + r3
                r3 = r8 ^ 1662(0x67e, float:2.329E-42)
                r8 = r8 & 1662(0x67e, float:2.329E-42)
                r3 = r3 | r8
                int r3 = ~r3
                r8 = r10 ^ r2
                r2 = r2 & r10
                r2 = r2 | r8
                int r2 = ~r2
                r8 = r3 ^ r2
                r2 = r2 & r3
                r2 = r2 | r8
                int r2 = r2 * 752
                int r2 = -r2
                int r2 = -r2
                r3 = r6 | r2
                r5 = 1
                int r3 = r3 << r5
                r2 = r2 ^ r6
                int r3 = r3 - r2
                java.lang.Object[] r2 = new java.lang.Object[r5]
                m(r0, r1, r3, r2)
                r0 = 0
                r1 = r2[r0]
                r72 = r1
                java.lang.String r72 = (java.lang.String) r72
                java.lang.String[] r0 = new java.lang.String[]{r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72}
                r1 = 0
            L_0x2f22:
                r2 = 19
                if (r1 >= r2) goto L_0x32ee
                r2 = -439700316(0xffffffffe5cab4a4, float:-1.1965628E23)
                r3 = r2 ^ r7
                r2 = r2 & r7
                r2 = r2 | r3
                int r2 = ~r2
                r3 = -49704714(0xfffffffffd0990f6, float:-1.1428557E37)
                r2 = r2 | r3
                int r2 = r2 * -318
                r6 = -46045120(0xfffffffffd416840, float:-1.6067644E37)
                int r2 = r2 + r6
                r6 = -49704714(0xfffffffffd0990f6, float:-1.1428557E37)
                r8 = r6 ^ r7
                r6 = r6 & r7
                r6 = r6 | r8
                int r6 = ~r6
                r8 = 439700315(0x1a354b5b, float:3.7490794E-23)
                r9 = r28 ^ r8
                r10 = r28 & r8
                r9 = r9 | r10
                r10 = 49704713(0x2f66f09, float:3.6210182E-37)
                r12 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r12
                int r9 = ~r9
                r10 = r6 ^ r9
                r6 = r6 & r9
                r6 = r6 | r10
                int r6 = r6 * 318
                int r6 = -r6
                int r6 = -r6
                r9 = r2 & r6
                r2 = r2 | r6
                int r9 = r9 + r2
                r2 = r3 ^ r28
                r3 = r3 & r28
                r2 = r2 | r3
                r3 = r2 ^ r8
                r2 = r2 & r8
                r2 = r2 | r3
                int r2 = ~r2
                r3 = 452423515(0x1af76f5b, float:1.0233671E-22)
                r3 = r3 | r7
                int r3 = ~r3
                r6 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r6
                int r2 = r2 * 318
                int r2 = -r2
                int r2 = -r2
                r3 = r9 & r2
                r2 = r2 | r9
                int r3 = r3 + r2
                r2 = 960999731(0x3947b133, float:1.9044131E-4)
                r6 = r2 ^ r27
                r2 = r2 & r27
                r2 = r2 | r6
                int r6 = r2 * 495
                r8 = -1195053320(0xffffffffb8c4eef8, float:-9.39052E-5)
                r9 = r8 & r6
                r6 = r6 | r8
                int r9 = r9 + r6
                r6 = 4591635(0x461013, float:6.434251E-39)
                int r2 = ~r2
                r2 = r2 | r6
                int r2 = r2 * 495
                r6 = r9 & r2
                r2 = r2 | r9
                int r6 = r6 + r2
                if (r3 <= r6) goto L_0x30a3
                r2 = r0[r1]
                r3 = 1
                java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                r6 = 0
                r5[r6] = r2     // Catch:{ all -> 0x0143 }
                r8 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0143 }
                if (r8 != 0) goto L_0x2fdd
                int r8 = android.view.View.resolveSizeAndState(r6, r6, r6)     // Catch:{ all -> 0x0143 }
                int r54 = 23 - r8
                int r8 = android.graphics.Color.argb(r6, r6, r6, r6)     // Catch:{ all -> 0x0143 }
                int r8 = 24219 - r8
                char r8 = (char) r8     // Catch:{ all -> 0x0143 }
                r9 = 48
                int r10 = android.text.TextUtils.lastIndexOf(r11, r9, r6, r6)     // Catch:{ all -> 0x0143 }
                int r9 = 2018 - r10
                byte r10 = (byte) r6     // Catch:{ all -> 0x0143 }
                byte r12 = (byte) r10     // Catch:{ all -> 0x0143 }
                byte r13 = (byte) r12     // Catch:{ all -> 0x0143 }
                r3 = 1
                java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                n(r10, r12, r13, r14)     // Catch:{ all -> 0x0143 }
                r10 = r14[r6]     // Catch:{ all -> 0x0143 }
                r59 = r10
                java.lang.String r59 = (java.lang.String) r59     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch:{ all -> 0x0143 }
                r10[r6] = r36     // Catch:{ all -> 0x0143 }
                r57 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r58 = 0
                r55 = r8
                r56 = r9
                r60 = r10
                java.lang.Object r8 = com.facetec.sdk.jf.c(r54, r55, r56, r57, r58, r59, r60)     // Catch:{ all -> 0x0143 }
            L_0x2fdd:
                java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0143 }
                r6 = 0
                java.lang.Object r5 = r8.invoke(r6, r5)     // Catch:{ all -> 0x0143 }
                java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0143 }
                long r5 = r5.longValue()     // Catch:{ all -> 0x0143 }
                r8 = 459378801(0x1b619071, float:1.8658235E-22)
                long r8 = (long) r8
                long r12 = android.os.Process.getElapsedCpuTime()
                int r10 = (int) r12
                r12 = 371(0x173, float:5.2E-43)
                long r12 = (long) r12
                long r14 = r12 * r8
                long r12 = r12 * r5
                long r12 = r12 + r14
                r14 = -370(0xfffffffffffffe8e, float:NaN)
                long r14 = (long) r14
                long r20 = r5 ^ r40
                long r3 = (long) r10
                long r30 = r3 ^ r40
                long r32 = r20 | r30
                long r32 = r32 ^ r40
                long r54 = r8 ^ r40
                long r56 = r54 | r3
                long r56 = r56 ^ r40
                long r32 = r32 | r56
                long r32 = r32 * r14
                long r32 = r32 + r12
                long r12 = r54 | r30
                long r12 = r12 ^ r40
                long r3 = r20 | r3
                long r3 = r3 ^ r40
                long r3 = r3 | r12
                long r5 = r5 | r8
                long r5 = r5 ^ r40
                long r3 = r3 | r5
                long r14 = r14 * r3
                long r14 = r14 + r32
                r3 = 370(0x172, float:5.18E-43)
                long r3 = (long) r3
                long r3 = r3 * r5
                long r3 = r3 + r14
                r5 = -1203431441(0xffffffffb84517ef, float:-4.699075E-5)
                long r5 = (long) r5
                long r3 = r3 + r5
                r5 = 25
                long r5 = r3 >> r5
                int r6 = (int) r5
                r5 = 380895187(0x16b3ffd3, float:2.9080457E-25)
                r5 = r28 | r5
                int r5 = ~r5
                r8 = 1056331223(0x3ef655d7, float:0.48112366)
                r5 = r5 | r8
                int r5 = r5 * -328
                r9 = 539586618(0x2029703a, float:1.435199E-19)
                int r5 = r5 + r9
                r8 = r8 | r7
                int r8 = r8 * 164
                int r8 = r8 + r5
                r5 = -380895188(0xffffffffe94c002c, float:-1.5413855E25)
                r5 = r5 | r7
                int r5 = ~r5
                r9 = 380786131(0x16b255d3, float:2.8811614E-25)
                r5 = r5 | r9
                r9 = 1056440279(0x3ef7ffd7, float:0.48437378)
                r9 = r28 | r9
                int r9 = ~r9
                r5 = r5 | r9
                int r5 = r5 * 164
                int r5 = r5 + r8
                r5 = r5 & r6
                int r4 = (int) r3
                r3 = 1681501(0x19a85d, float:2.356285E-39)
                r6 = r3 | r28
                int r6 = ~r6
                r8 = -1436134750(0xffffffffaa6652a2, float:-2.0456773E-13)
                r6 = r6 | r8
                r8 = 1435544908(0x5590ad4c, float:1.98842474E13)
                r9 = r8 | r28
                int r9 = ~r9
                r6 = r6 | r9
                int r6 = r6 * -1136
                r9 = -1738041619(0xffffffff986796ed, float:-2.9932248E-24)
                int r6 = r6 + r9
                r3 = r3 | r7
                int r3 = ~r3
                r8 = r8 | r7
                int r8 = ~r8
                r3 = r3 | r8
                r8 = -1681502(0xffffffffffe657a2, float:NaN)
                r8 = r28 | r8
                r9 = -1091661(0xffffffffffef57b3, float:NaN)
                r9 = r28 | r9
                int r9 = ~r9
                r3 = r3 | r9
                int r3 = r3 * -568
                int r3 = r3 + r6
                int r6 = ~r8
                r8 = -1435544909(0xffffffffaa6f52b3, float:-2.1256156E-13)
                r8 = r28 | r8
                int r8 = ~r8
                r6 = r6 | r8
                r8 = 1436134749(0x5599ad5d, float:2.11212336E13)
                r8 = r8 | r7
                int r8 = ~r8
                r6 = r6 | r8
                int r6 = r6 * 568
                int r6 = r6 + r3
                r3 = r4 & r6
                r4 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r4
                if (r3 == 0) goto L_0x31b0
                goto L_0x32e7
            L_0x30a3:
                r2 = r0[r1]
                r3 = 1
                java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                r5 = 0
                r4[r5] = r2     // Catch:{ all -> 0x0143 }
                r6 = 1072162292(0x3fe7e5f4, float:1.8117051)
                java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0143 }
                if (r6 != 0) goto L_0x30ee
                r8 = 48
                int r6 = android.text.TextUtils.lastIndexOf(r11, r8, r5, r5)     // Catch:{ all -> 0x0143 }
                int r54 = 22 - r6
                int r6 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0143 }
                r8 = 16
                int r6 = r6 >> r8
                int r6 = 24219 - r6
                char r6 = (char) r6     // Catch:{ all -> 0x0143 }
                int r8 = android.view.Gravity.getAbsoluteGravity(r5, r5)     // Catch:{ all -> 0x0143 }
                int r8 = r8 + 2019
                byte r9 = (byte) r5     // Catch:{ all -> 0x0143 }
                byte r10 = (byte) r9     // Catch:{ all -> 0x0143 }
                byte r12 = (byte) r10     // Catch:{ all -> 0x0143 }
                r3 = 1
                java.lang.Object[] r13 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                n(r9, r10, r12, r13)     // Catch:{ all -> 0x0143 }
                r9 = r13[r5]     // Catch:{ all -> 0x0143 }
                r59 = r9
                java.lang.String r59 = (java.lang.String) r59     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r9 = new java.lang.Class[r3]     // Catch:{ all -> 0x0143 }
                r9[r5] = r36     // Catch:{ all -> 0x0143 }
                r57 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
                r58 = 0
                r55 = r6
                r56 = r8
                r60 = r9
                java.lang.Object r6 = com.facetec.sdk.jf.c(r54, r55, r56, r57, r58, r59, r60)     // Catch:{ all -> 0x0143 }
            L_0x30ee:
                java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0143 }
                r5 = 0
                java.lang.Object r4 = r6.invoke(r5, r4)     // Catch:{ all -> 0x0143 }
                java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0143 }
                long r4 = r4.longValue()     // Catch:{ all -> 0x0143 }
                r6 = -687303681(0xffffffffd70893ff, float:-1.5016922E14)
                long r8 = (long) r6
                r6 = 569(0x239, float:7.97E-43)
                long r12 = (long) r6
                long r14 = r12 * r8
                long r12 = r12 * r4
                long r12 = r12 + r14
                r6 = -1136(0xfffffffffffffb90, float:NaN)
                long r14 = (long) r6
                long r20 = r8 ^ r40
                long r29 = r4 ^ r40
                long r31 = r20 | r29
                long r54 = r31 ^ r40
                long r56 = r20 | r44
                long r56 = r56 ^ r40
                long r54 = r54 | r56
                long r56 = r29 | r44
                long r56 = r56 ^ r40
                long r54 = r54 | r56
                long r14 = r14 * r54
                long r14 = r14 + r12
                r6 = -568(0xfffffffffffffdc8, float:NaN)
                long r12 = (long) r6
                long r20 = r20 | r42
                long r20 = r20 ^ r40
                long r29 = r29 | r42
                long r29 = r29 ^ r40
                long r20 = r20 | r29
                long r8 = r44 | r8
                long r29 = r8 | r4
                long r29 = r29 ^ r40
                long r20 = r20 | r29
                long r12 = r12 * r20
                long r12 = r12 + r14
                r6 = 568(0x238, float:7.96E-43)
                long r14 = (long) r6
                long r8 = r8 ^ r40
                long r4 = r44 | r4
                long r4 = r4 ^ r40
                long r4 = r4 | r8
                long r8 = r31 | r42
                long r8 = r8 ^ r40
                long r4 = r4 | r8
                long r14 = r14 * r4
                long r14 = r14 + r12
                r4 = -56748959(0xfffffffffc9e1461, float:-6.56637E36)
                long r4 = (long) r4
                long r14 = r14 + r4
                r4 = 32
                long r5 = r14 >> r4
                int r4 = (int) r5
                java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                long r5 = r5.freeMemory()
                int r6 = (int) r5
                int r5 = ~r6
                r6 = 945839064(0x38605bd8, float:5.3491298E-5)
                r5 = r5 | r6
                int r5 = ~r5
                r6 = 538968584(0x20200208, float:1.3553199E-19)
                r6 = r6 | r5
                int r6 = r6 * -374
                r8 = -697690246(0xffffffffd66a177a, float:-6.4346638E13)
                int r6 = r6 + r8
                r8 = 406870480(0x184059d0, float:2.4860762E-24)
                r5 = r5 | r8
                int r5 = r5 * 374
                int r5 = r5 + r6
                r4 = r4 & r5
                int r5 = (int) r14
                long r8 = android.os.Process.getElapsedCpuTime()
                int r6 = (int) r8
                int r8 = ~r6
                r9 = 537935872(0x20104000, float:1.221845E-19)
                r9 = r9 | r8
                int r9 = r9 * -192
                r10 = 1788176917(0x6a956a15, float:9.031545E25)
                int r9 = r9 + r10
                r10 = 979025940(0x3a5ac014, float:8.344662E-4)
                r10 = r10 | r8
                int r10 = ~r10
                r12 = -996136342(0xffffffffc4a02a6a, float:-1281.3254)
                r10 = r10 | r12
                int r10 = r10 * -384
                int r10 = r10 + r9
                r9 = 996136341(0x3b5fd595, float:0.0034154404)
                r9 = r9 | r6
                int r9 = ~r9
                r12 = -17110402(0xfffffffffefaea7e, float:-1.6676228E38)
                r8 = r8 | r12
                int r8 = ~r8
                r8 = r8 | r9
                r9 = -441090069(0xffffffffe5b57feb, float:-1.071385E23)
                r6 = r6 | r9
                int r6 = ~r6
                r6 = r6 | r8
                int r6 = r6 * 192
                int r6 = r6 + r10
                r5 = r5 & r6
                r6 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r6
                if (r4 == 0) goto L_0x31b0
                goto L_0x32e7
            L_0x31b0:
                int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                r5 = 16
                int r4 = r4 >> r5
                int r4 = -r4
                r6 = 14
                r8 = r4 & 14
                r4 = r4 | r6
                int r8 = r8 + r4
                int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                int r4 = r4 >> r5
                char r4 = (char) r4
                long r5 = android.os.SystemClock.elapsedRealtime()
                r9 = 0
                int r12 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
                int r5 = -r12
                r6 = r5 ^ 1614(0x64e, float:2.262E-42)
                r5 = r5 & 1614(0x64e, float:2.262E-42)
                r3 = 1
                int r5 = r5 << r3
                int r6 = r6 + r5
                java.lang.Object[] r5 = new java.lang.Object[r3]
                m(r8, r4, r6, r5)
                r4 = 0
                r5 = r5[r4]
                java.lang.String r5 = (java.lang.String) r5
                boolean r4 = r2.equals(r5)
                if (r4 == 0) goto L_0x32e9
                int r4 = f11676e
                r5 = 5
                r6 = r4 & 5
                r4 = r4 | r5
                int r6 = r6 + r4
                int r6 = r6 % 128
                f11675d = r6
                r3 = 1
                java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                r5 = 0
                r4[r5] = r2     // Catch:{ all -> 0x0143 }
                r2 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0143 }
                if (r2 != 0) goto L_0x323e
                int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0143 }
                r5 = 16
                int r2 = r2 >> r5
                int r54 = 23 - r2
                long r5 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0143 }
                r8 = 0
                int r2 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                int r2 = 24220 - r2
                char r2 = (char) r2     // Catch:{ all -> 0x0143 }
                r5 = 0
                int r6 = android.view.View.resolveSize(r5, r5)     // Catch:{ all -> 0x0143 }
                int r6 = 2019 - r6
                byte r8 = (byte) r5     // Catch:{ all -> 0x0143 }
                byte r9 = (byte) r8     // Catch:{ all -> 0x0143 }
                r10 = 2
                int r12 = r9 + 2
                byte r10 = (byte) r12     // Catch:{ all -> 0x0143 }
                r3 = 1
                java.lang.Object[] r12 = new java.lang.Object[r3]     // Catch:{ all -> 0x0143 }
                n(r8, r9, r10, r12)     // Catch:{ all -> 0x0143 }
                r8 = r12[r5]     // Catch:{ all -> 0x0143 }
                r59 = r8
                java.lang.String r59 = (java.lang.String) r59     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r8 = new java.lang.Class[r3]     // Catch:{ all -> 0x0143 }
                r8[r5] = r36     // Catch:{ all -> 0x0143 }
                r57 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r58 = 0
                r55 = r2
                r56 = r6
                r60 = r8
                java.lang.Object r2 = com.facetec.sdk.jf.c(r54, r55, r56, r57, r58, r59, r60)     // Catch:{ all -> 0x0143 }
            L_0x323e:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0143 }
                r5 = 0
                java.lang.Object r2 = r2.invoke(r5, r4)     // Catch:{ all -> 0x0143 }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0143 }
                long r4 = r2.longValue()     // Catch:{ all -> 0x0143 }
                r2 = -217077273(0xfffffffff30fa9e7, float:-1.138221E31)
                long r8 = (long) r2
                long r12 = android.os.SystemClock.elapsedRealtime()
                int r2 = (int) r12
                long r12 = r52 * r8
                long r14 = r52 * r4
                long r14 = r14 + r12
                long r12 = r8 ^ r40
                long r20 = r4 ^ r40
                long r29 = r12 | r20
                long r29 = r29 ^ r40
                r31 = r4
                long r3 = (long) r2
                long r54 = r12 | r3
                long r54 = r54 ^ r40
                long r29 = r29 | r54
                long r29 = r29 * r50
                long r29 = r29 + r14
                long r12 = r12 | r31
                long r2 = r12 | r3
                long r2 = r2 ^ r40
                long r14 = r46 * r2
                long r14 = r14 + r29
                long r2 = r12 ^ r40
                long r4 = r20 | r8
                long r4 = r4 ^ r40
                long r2 = r2 | r4
                long r2 = r2 * r48
                long r2 = r2 + r14
                r4 = -649423707(0xffffffffd94a94a5, float:-3.56383636E15)
                long r4 = (long) r4
                long r2 = r2 + r4
                r4 = 32
                long r8 = r2 >> r4
                int r4 = (int) r8
                r5 = -48730374(0xfffffffffd186efa, float:-1.266368E37)
                r8 = r5 | r28
                int r8 = ~r8
                r9 = 2429184(0x251100, float:3.404012E-39)
                r8 = r8 | r9
                int r8 = r8 * 98
                r9 = 273446229(0x104c7555, float:4.0322295E-29)
                int r8 = r8 + r9
                r9 = -1388496038(0xffffffffad3d3b5a, float:-1.0756585E-11)
                r9 = r9 | r28
                int r9 = ~r9
                r9 = r9 | r5
                r10 = 1388496037(0x52c2c4a5, float:4.18261402E11)
                r10 = r10 | r7
                int r10 = ~r10
                r9 = r9 | r10
                int r9 = r9 * -49
                int r9 = r9 + r8
                r5 = r5 | r7
                int r5 = ~r5
                r8 = -1390925222(0xffffffffad182a5a, float:-8.649604E-12)
                r5 = r5 | r8
                int r5 = r5 * 49
                int r5 = r5 + r9
                r4 = r4 & r5
                int r3 = (int) r2
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r8 = r2.maxMemory()
                int r2 = (int) r8
                r5 = -1064883649(0xffffffffc0872a3f, float:-4.223907)
                r5 = r5 | r2
                int r5 = ~r5
                r8 = 692617216(0x29488000, float:4.4519943E-14)
                r5 = r5 | r8
                int r5 = r5 * -140
                r8 = -204004577(0xfffffffff3d7231f, float:-3.4089849E31)
                int r5 = r5 + r8
                r8 = -372266433(0xffffffffe9cfaa3f, float:-3.138145E25)
                r8 = r8 | r2
                int r8 = ~r8
                int r8 = r8 * 70
                int r8 = r8 + r5
                r5 = -372342762(0xffffffffe9ce8016, float:-3.1205448E25)
                r2 = r2 | r5
                int r2 = ~r2
                r5 = 692693545(0x2949aa29, float:4.4778556E-14)
                r2 = r2 | r5
                int r2 = r2 * 70
                int r2 = r2 + r8
                r2 = r2 & r3
                r2 = r2 | r4
                if (r2 == 0) goto L_0x32e9
            L_0x32e7:
                r8 = r1
                goto L_0x32ef
            L_0x32e9:
                int r1 = r1 + 1
                r4 = -1
                goto L_0x2f22
            L_0x32ee:
                r8 = -1
            L_0x32ef:
                if (r8 < 0) goto L_0x3372
                r0 = r8 ^ 130(0x82, float:1.82E-43)
                r1 = r8 & 130(0x82, float:1.82E-43)
                r2 = 1
                int r1 = r1 << r2
                int r0 = r0 + r1
                r0 = r0 ^ r7
                if (r0 == r7) goto L_0x3372
                int r1 = f11676e
                r3 = r1 | 51
                int r3 = r3 << r2
                r1 = r1 ^ 51
                int r3 = r3 - r1
                int r3 = r3 % 128
                f11675d = r3
                r1 = 5
                java.lang.Object[] r3 = new java.lang.Object[r1]
                int[] r1 = new int[r2]
                r4 = 0
                r3[r4] = r1
                int[] r6 = new int[r2]
                r3[r2] = r6
                int[] r8 = new int[r2]
                r2 = 4
                r3[r2] = r8
                int[] r6 = (int[]) r6
                r6[r4] = r7
                int[] r1 = (int[]) r1
                r1[r4] = r0
                r0 = 0
                r1 = 2
                r3[r1] = r0
                r1 = 3
                r3[r1] = r0
                r0 = 492893294(0x1d60f46e, float:2.977252E-21)
                r1 = r0 | r28
                int r1 = ~r1
                r2 = -542132097(0xffffffffdfafb87f, float:-2.532402E19)
                r4 = r2 | r7
                int r4 = ~r4
                r1 = r1 | r4
                int r1 = r1 * -370
                r4 = 1087725987(0x40d561a3, float:6.6681685)
                int r1 = r1 + r4
                r2 = r2 | r28
                int r2 = ~r2
                r0 = r0 | r7
                int r0 = ~r0
                r0 = r0 | r2
                r2 = 488681582(0x1d20b06e, float:2.1267036E-21)
                r0 = r0 | r2
                r2 = -370(0xfffffffffffffe8e, float:NaN)
                r4 = 423558924(0x193eff0c, float:9.874276E-24)
                int r0 = android.support.v4.media.session.h.k(r0, r2, r1, r4)
                int r0 = -r0
                int r0 = -r0
                r1 = r76 | r0
                r2 = 1
                int r1 = r1 << r2
                r0 = r76 ^ r0
                int r1 = r1 - r0
                int r0 = r1 << 13
                r2 = r1 & r0
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int r1 = r0 >>> 17
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                r1 = 5
                int r1 = r0 << 5
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int[] r8 = (int[]) r8
                r1 = 0
                r8[r1] = r0
                return r3
            L_0x3372:
                r1 = 0
                int r2 = android.text.TextUtils.indexOf(r11, r11, r1, r1)
                int r2 = r2 + 13
                int r1 = android.os.Process.getGidForName(r11)
                r3 = 63730(0xf8f2, float:8.9305E-41)
                r4 = r1 | r3
                r0 = 1
                int r4 = r4 << r0
                r1 = r1 ^ r3
                int r4 = r4 - r1
                char r1 = (char) r4
                long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()
                r5 = 625001(0x98969, float:8.75813E-40)
                r6 = -1704(0xfffffffffffff958, float:NaN)
                r8 = 43898(0xab7a, float:6.1514E-41)
                r9 = 0
                int r12 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
                r3 = r12 & 1690(0x69a, float:2.368E-42)
                r4 = r12 | 1690(0x69a, float:2.368E-42)
                int r3 = r3 + r4
                r0 = 1
                java.lang.Object[] r4 = new java.lang.Object[r0]
                m(r2, r1, r3, r4)
                r1 = 0
                r2 = r4[r1]
                java.lang.String r2 = (java.lang.String) r2
                int r3 = android.view.View.resolveSizeAndState(r1, r1, r1)
                int r1 = -r3
                int r1 = -r1
                int r1 = ~r1
                r3 = 4
                int r12 = 4 - r1
                long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r9 = 0
                int r1 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
                int r1 = -r1
                r0 = 1
                r3 = r1 | 1
                int r3 = r3 << r0
                r1 = r1 ^ r0
                int r3 = r3 - r1
                char r1 = (char) r3
                long r3 = android.os.SystemClock.currentThreadTimeMillis()
                r9 = -1
                int r13 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
                int r3 = r13 * 367
                r4 = r3 | r5
                int r4 = r4 << r0
                r3 = r3 ^ r5
                int r4 = r4 - r3
                r3 = r13 ^ 1703(0x6a7, float:2.386E-42)
                r5 = r13 & 1703(0x6a7, float:2.386E-42)
                r3 = r3 | r5
                int r3 = r3 * -366
                r5 = r4 | r3
                int r5 = r5 << r0
                r3 = r3 ^ r4
                int r5 = r5 - r3
                r3 = r6 ^ r7
                r4 = r6 & r7
                r3 = r3 | r4
                int r3 = ~r3
                r3 = r3 | r13
                int r3 = r3 * -366
                r4 = r5 | r3
                int r4 = r4 << r0
                r3 = r3 ^ r5
                int r4 = r4 - r3
                int r3 = ~r13
                r5 = r3 ^ 1703(0x6a7, float:2.386E-42)
                r3 = r3 & 1703(0x6a7, float:2.386E-42)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = r6 ^ r13
                r6 = r6 & r13
                r5 = r5 | r6
                r6 = r5 ^ r7
                r5 = r5 & r7
                r5 = r5 | r6
                int r5 = ~r5
                r6 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r6
                int r3 = r3 * 366
                r5 = r4 ^ r3
                r3 = r3 & r4
                r0 = 1
                int r3 = r3 << r0
                int r5 = r5 + r3
                java.lang.Object[] r3 = new java.lang.Object[r0]
                m(r12, r1, r5, r3)
                r1 = 0
                r3 = r3[r1]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.String[] r1 = new java.lang.String[]{r2, r3}
                r2 = 0
                int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r2)
                r5 = r4 & 15
                r4 = r4 | 15
                int r5 = r5 + r4
                int r4 = android.view.ViewConfiguration.getDoubleTapTimeout()
                r6 = 16
                int r4 = r4 >> r6
                char r4 = (char) r4
                long r9 = android.os.Process.getElapsedCpuTime()
                int r6 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
                int r2 = -r6
                int r2 = ~r2
                int r2 = 1709 - r2
                r0 = 1
                java.lang.Object[] r3 = new java.lang.Object[r0]
                m(r5, r4, r2, r3)
                r2 = 0
                r3 = r3[r2]
                java.lang.String r3 = (java.lang.String) r3
                r4 = 48
                int r5 = android.text.TextUtils.indexOf(r11, r4, r2)
                r2 = 20
                int r5 = r5 + r2
                float r2 = android.media.AudioTrack.getMaxVolume()
                r4 = 0
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                int r2 = -r2
                int r2 = -r2
                r6 = r2 & r8
                r2 = r2 | r8
                int r6 = r6 + r2
                char r2 = (char) r6
                float r6 = android.graphics.PointF.length(r4, r4)
                int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                int r4 = -r6
                r6 = r4 & 1724(0x6bc, float:2.416E-42)
                r4 = r4 | 1724(0x6bc, float:2.416E-42)
                int r6 = r6 + r4
                r0 = 1
                java.lang.Object[] r4 = new java.lang.Object[r0]
                m(r5, r2, r6, r4)
                r2 = 0
                r4 = r4[r2]
                java.lang.String r4 = (java.lang.String) r4
                int r2 = android.view.ViewConfiguration.getJumpTapTimeout()
                r5 = 16
                int r2 = r2 >> r5
                int r2 = -r2
                r6 = 14
                r8 = r2 ^ 14
                r2 = r2 & r6
                int r2 = r2 << r0
                int r8 = r8 + r2
                int r2 = android.view.ViewConfiguration.getEdgeSlop()
                int r2 = r2 >> r5
                char r2 = (char) r2
                r5 = 0
                int r6 = android.text.TextUtils.indexOf(r11, r11, r5)
                r9 = r6 & 1743(0x6cf, float:2.442E-42)
                r6 = r6 | 1743(0x6cf, float:2.442E-42)
                int r9 = r9 + r6
                java.lang.Object[] r6 = new java.lang.Object[r0]
                m(r8, r2, r9, r6)
                r2 = r6[r5]
                java.lang.String r2 = (java.lang.String) r2
                java.lang.String[] r2 = new java.lang.String[]{r3, r4, r2}
                long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r5 = 0
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                r3 = 20
                r4 = r8 ^ 20
                r3 = r3 & r8
                int r3 = r3 << r0
                int r4 = r4 + r3
                r3 = 48
                int r5 = android.text.TextUtils.lastIndexOf(r11, r3)
                int r3 = -r5
                int r3 = -r3
                r5 = r3 | 1
                int r5 = r5 << r0
                r3 = r3 ^ r0
                int r5 = r5 - r3
                char r3 = (char) r5
                r5 = 0
                int r6 = android.view.View.resolveSize(r5, r5)
                int r6 = r6 + 1757
                java.lang.Object[] r8 = new java.lang.Object[r0]
                m(r4, r3, r6, r8)
                r3 = r8[r5]
                java.lang.String r3 = (java.lang.String) r3
                int r4 = android.view.ViewConfiguration.getJumpTapTimeout()
                r6 = 16
                int r4 = r4 >> r6
                int r4 = -r4
                int r4 = -r4
                r6 = 10
                r8 = r4 & 10
                r4 = r4 | r6
                int r8 = r8 + r4
                r4 = 0
                float r6 = android.util.TypedValue.complexToFraction(r5, r4, r4)
                int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                char r4 = (char) r6
                long r9 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)
                r12 = 0
                int r6 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
                int r6 = -r6
                int r6 = -r6
                r9 = r6 | 1779(0x6f3, float:2.493E-42)
                r0 = 1
                int r9 = r9 << r0
                r6 = r6 ^ 1779(0x6f3, float:2.493E-42)
                int r9 = r9 - r6
                java.lang.Object[] r6 = new java.lang.Object[r0]
                m(r8, r4, r9, r6)
                r4 = r6[r5]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String[] r3 = new java.lang.String[]{r3, r4}
                int r4 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r4 = r4 >> 8
                int r4 = -r4
                r6 = 11
                r8 = r4 ^ 11
                r4 = r4 & r6
                int r4 = r4 << r0
                int r8 = r8 + r4
                r4 = 48
                int r6 = android.text.TextUtils.indexOf(r11, r4, r5)
                int r4 = -r6
                int r4 = -r4
                int r4 = ~r4
                int r4 = 26050 - r4
                char r4 = (char) r4
                float r5 = android.media.AudioTrack.getMinVolume()
                r6 = 0
                int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                int r5 = -r5
                r6 = r5 ^ 1788(0x6fc, float:2.506E-42)
                r5 = r5 & 1788(0x6fc, float:2.506E-42)
                r0 = 1
                int r5 = r5 << r0
                int r6 = r6 + r5
                java.lang.Object[] r5 = new java.lang.Object[r0]
                m(r8, r4, r6, r5)
                r4 = 0
                r5 = r5[r4]
                java.lang.String r5 = (java.lang.String) r5
                int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                r6 = 16
                int r4 = r4 >> r6
                r8 = 6
                int r4 = r4 + r8
                float r8 = android.media.AudioTrack.getMaxVolume()
                r9 = 0
                int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
                int r8 = -r8
                int r8 = ~r8
                int r8 = 22522 - r8
                char r8 = (char) r8
                int r9 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                int r9 = r9 >> r6
                int r6 = 525 - r9
                r0 = 1
                java.lang.Object[] r9 = new java.lang.Object[r0]
                m(r4, r8, r6, r9)
                r4 = 0
                r6 = r9[r4]
                java.lang.String r6 = (java.lang.String) r6
                java.lang.String[] r5 = new java.lang.String[]{r5, r6}
                int r6 = android.view.ViewConfiguration.getWindowTouchSlop()
                int r6 = r6 >> 8
                int r6 = 28 - r6
                float r8 = android.util.TypedValue.complexToFloat(r4)
                r4 = 0
                int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                char r4 = (char) r8
                int r8 = android.view.MotionEvent.axisFromString(r11)
                int r8 = -r8
                r9 = r8 ^ 1798(0x706, float:2.52E-42)
                r8 = r8 & 1798(0x706, float:2.52E-42)
                r0 = 1
                int r8 = r8 << r0
                int r9 = r9 + r8
                java.lang.Object[] r8 = new java.lang.Object[r0]
                m(r6, r4, r9, r8)
                r4 = 0
                r6 = r8[r4]
                java.lang.String r6 = (java.lang.String) r6
                r8 = 0
                int r4 = android.widget.ExpandableListView.getPackedPositionChild(r8)
                r10 = 11
                r12 = r4 | 11
                int r12 = r12 << r0
                r4 = r4 ^ r10
                int r12 = r12 - r4
                int r4 = android.view.ViewConfiguration.getKeyRepeatDelay()
                r10 = 16
                int r4 = r4 >> r10
                char r4 = (char) r4
                int r10 = android.widget.ExpandableListView.getPackedPositionGroup(r8)
                int r10 = r10 + 1778
                java.lang.Object[] r8 = new java.lang.Object[r0]
                m(r12, r4, r10, r8)
                r4 = 0
                r8 = r8[r4]
                java.lang.String r8 = (java.lang.String) r8
                java.lang.String[] r6 = new java.lang.String[]{r6, r8}
                r8 = 5
                java.lang.String[][] r9 = new java.lang.String[r8][]
                r9[r4] = r1
                r9[r0] = r2
                r1 = 2
                r9[r1] = r3
                r1 = 3
                r9[r1] = r5
                r1 = 4
                r9[r1] = r6
                r1 = 0
                r35 = -1
            L_0x35b8:
                if (r1 >= r8) goto L_0x366b
                int r2 = f11676e
                r3 = r2 & 21
                r2 = r2 | 21
                int r3 = r3 + r2
                int r3 = r3 % 128
                f11675d = r3
                r2 = r9[r1]
                r3 = 0
                r4 = r2[r3]
                int r3 = r2.length
                r0 = 1
                java.lang.Object[] r2 = java.util.Arrays.copyOfRange(r2, r0, r3)
                java.lang.String[] r2 = (java.lang.String[]) r2
                int r3 = r2.length
                r5 = 0
            L_0x35d4:
                if (r5 >= r3) goto L_0x3667
                r6 = r2[r5]
                r8 = r35 | 1
                int r8 = r8 << r0
                r10 = r35 ^ 1
                int r8 = r8 - r10
                java.io.File r10 = new java.io.File
                r10.<init>(r4)
                boolean r12 = r10.exists()
                if (r12 == 0) goto L_0x3654
                int r12 = f11676e
                r13 = r12 | 121(0x79, float:1.7E-43)
                int r13 = r13 << r0
                r12 = r12 ^ 121(0x79, float:1.7E-43)
                int r13 = r13 - r12
                int r13 = r13 % 128
                f11675d = r13
                boolean r12 = r10.isFile()
                if (r12 == 0) goto L_0x3654
                java.util.Scanner r12 = new java.util.Scanner     // Catch:{ IOException -> 0x3654 }
                java.io.FileInputStream r13 = new java.io.FileInputStream     // Catch:{ IOException -> 0x3654 }
                r13.<init>(r10)     // Catch:{ IOException -> 0x3654 }
                r12.<init>(r13)     // Catch:{ IOException -> 0x3654 }
                int r10 = android.text.TextUtils.getTrimmedLength(r11)     // Catch:{ IOException -> 0x3654 }
                int r10 = -r10
                int r10 = -r10
                int r10 = ~r10     // Catch:{ IOException -> 0x3654 }
                r0 = 1
                int r10 = 1 - r10
                int r13 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ IOException -> 0x3654 }
                r14 = 16
                int r13 = r13 >> r14
                char r13 = (char) r13     // Catch:{ IOException -> 0x3654 }
                int r14 = android.os.Process.myTid()     // Catch:{ IOException -> 0x3654 }
                int r14 = r14 >> 22
                r15 = r14 & 1827(0x723, float:2.56E-42)
                r14 = r14 | 1827(0x723, float:2.56E-42)
                int r15 = r15 + r14
                r0 = 1
                java.lang.Object[] r14 = new java.lang.Object[r0]     // Catch:{ IOException -> 0x3654 }
                m(r10, r13, r15, r14)     // Catch:{ IOException -> 0x3654 }
                r10 = 0
                r13 = r14[r10]     // Catch:{ IOException -> 0x3654 }
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ IOException -> 0x3654 }
                java.util.Scanner r10 = r12.useDelimiter(r13)     // Catch:{ IOException -> 0x3654 }
                boolean r12 = r10.hasNext()     // Catch:{ IOException -> 0x3654 }
                if (r12 == 0) goto L_0x363c
                java.lang.String r12 = r10.next()     // Catch:{ IOException -> 0x3654 }
                goto L_0x363d
            L_0x363c:
                r12 = r11
            L_0x363d:
                r10.close()     // Catch:{ IOException -> 0x3654 }
                boolean r6 = r12.contains(r6)     // Catch:{ IOException -> 0x3654 }
                if (r6 == 0) goto L_0x3654
                r1 = r8 ^ 170(0xaa, float:2.38E-43)
                r2 = r8 & 170(0xaa, float:2.38E-43)
                r0 = 1
                int r2 = r2 << r0
                int r1 = r1 + r2
                int r2 = ~r1
                r2 = r2 & r7
                r1 = r1 & r28
                r1 = r1 | r2
                r0 = 1
                goto L_0x366d
            L_0x3654:
                int r5 = r5 + 1
                int r6 = f11676e
                r10 = r6 ^ 53
                r6 = r6 & 53
                r0 = 1
                int r6 = r6 << r0
                int r10 = r10 + r6
                int r10 = r10 % 128
                f11675d = r10
                r35 = r8
                goto L_0x35d4
            L_0x3667:
                int r1 = r1 + r0
                r8 = 5
                goto L_0x35b8
            L_0x366b:
                r0 = 1
                r1 = r7
            L_0x366d:
                if (r1 == r7) goto L_0x36e4
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                int[] r2 = new int[r0]
                r4 = 0
                r3[r4] = r2
                int[] r6 = new int[r0]
                r3[r0] = r6
                int[] r8 = new int[r0]
                r0 = 4
                r3[r0] = r8
                int[] r6 = (int[]) r6
                r6[r4] = r7
                int[] r2 = (int[]) r2
                r2[r4] = r1
                r0 = 0
                r1 = 2
                r3[r1] = r0
                r1 = 3
                r3[r1] = r0
                r0 = 172064825(0xa418039, float:9.316728E-33)
                r1 = r7 | r0
                int r1 = ~r1
                r2 = 122826023(0x7522d27, float:1.5811913E-34)
                r1 = r1 | r2
                int r1 = r1 * -668
                r4 = -1752695303(0xffffffff9787fdf9, float:-8.788282E-25)
                int r1 = r1 + r4
                r2 = r2 | r7
                int r2 = ~r2
                r0 = r0 | r2
                int r0 = r0 * 1336
                int r0 = r0 + r1
                r1 = 257142079(0xf53ad3f, float:1.0436469E-29)
                r1 = r1 | r7
                int r1 = r1 * 668
                int r1 = r1 + r0
                r0 = 16
                r2 = r1 & 16
                r0 = r0 | r1
                int r2 = r2 + r0
                r0 = r76 | r2
                r1 = 1
                int r0 = r0 << r1
                r1 = r76 ^ r2
                int r0 = r0 - r1
                int r1 = r0 << 13
                r0 = r0 ^ r1
                int r1 = r0 >>> 17
                int r2 = ~r1
                r2 = r2 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r2
                r1 = 5
                int r1 = r0 << 5
                r2 = r0 & r1
                int r2 = ~r2
                r0 = r0 | r1
                r0 = r0 & r2
                int[] r8 = (int[]) r8
                r1 = 0
                r8[r1] = r0
                int r0 = f11675d
                r1 = r0 ^ 75
                r0 = r0 & 75
                r2 = 1
                int r0 = r0 << r2
                int r1 = r1 + r0
                int r0 = r1 % 128
                f11676e = r0
                r0 = 2
                int r1 = r1 % r0
                if (r1 == 0) goto L_0x36e2
                return r3
            L_0x36e2:
                r0 = 0
                throw r0
            L_0x36e4:
                r0 = 48
                int r0 = android.text.TextUtils.indexOf(r11, r0)     // Catch:{ Exception -> 0x37bb }
                r2 = 12
                int r9 = 12 - r0
                r0 = 0
                int r2 = android.view.Gravity.getAbsoluteGravity(r0, r0)     // Catch:{ Exception -> 0x37bb }
                char r2 = (char) r2     // Catch:{ Exception -> 0x37bb }
                float r3 = android.util.TypedValue.complexToFloat(r0)     // Catch:{ Exception -> 0x37bb }
                r0 = 0
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                int r0 = -r0
                r3 = r0 ^ 1829(0x725, float:2.563E-42)
                r0 = r0 & 1829(0x725, float:2.563E-42)
                r1 = 1
                int r0 = r0 << r1
                int r3 = r3 + r0
                java.lang.Object[] r0 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x37bb }
                m(r9, r2, r3, r0)     // Catch:{ Exception -> 0x37bb }
                r2 = 0
                r0 = r0[r2]     // Catch:{ Exception -> 0x37bb }
                java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x37bb }
                int r3 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x37bb }
                int r3 = r3 >> 8
                int r3 = 8 - r3
                int r4 = android.graphics.Color.rgb(r2, r2, r2)     // Catch:{ Exception -> 0x37bb }
                r2 = 16777216(0x1000000, float:2.3509887E-38)
                r5 = r4 & r2
                r2 = r2 | r4
                int r5 = r5 + r2
                char r2 = (char) r5     // Catch:{ Exception -> 0x37bb }
                int r4 = android.os.Process.getGidForName(r11)     // Catch:{ Exception -> 0x37bb }
                int r4 = -r4
                int r4 = ~r4     // Catch:{ Exception -> 0x37bb }
                int r4 = 1840 - r4
                r1 = 1
                java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x37bb }
                m(r3, r2, r4, r5)     // Catch:{ Exception -> 0x37bb }
                r2 = 0
                r3 = r5[r2]     // Catch:{ Exception -> 0x37bb }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x37bb }
                java.io.File r2 = new java.io.File     // Catch:{ Exception -> 0x37bb }
                r2.<init>(r0)     // Catch:{ Exception -> 0x37bb }
                boolean r0 = r2.exists()     // Catch:{ Exception -> 0x37bb }
                if (r0 == 0) goto L_0x37b9
                boolean r0 = r2.isFile()     // Catch:{ Exception -> 0x37bb }
                if (r0 == 0) goto L_0x37b9
                java.util.Scanner r0 = new java.util.Scanner     // Catch:{ IOException -> 0x379d }
                java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ IOException -> 0x379d }
                r4.<init>(r2)     // Catch:{ IOException -> 0x379d }
                r0.<init>(r4)     // Catch:{ IOException -> 0x379d }
                r2 = 0
                int r4 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ IOException -> 0x379d }
                int r4 = -r4
                int r4 = ~r4     // Catch:{ IOException -> 0x379d }
                r1 = 1
                int r4 = 1 - r4
                long r5 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ IOException -> 0x379d }
                r8 = 0
                int r10 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                int r5 = -r10
                int r5 = ~r5     // Catch:{ IOException -> 0x379d }
                int r8 = 0 - r5
                char r5 = (char) r8     // Catch:{ IOException -> 0x379d }
                int r6 = android.view.View.getDefaultSize(r2, r2)     // Catch:{ IOException -> 0x379d }
                int r2 = -r6
                r6 = r2 ^ 1827(0x723, float:2.56E-42)
                r2 = r2 & 1827(0x723, float:2.56E-42)
                r1 = 1
                int r2 = r2 << r1
                int r6 = r6 + r2
                java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ IOException -> 0x379d }
                m(r4, r5, r6, r2)     // Catch:{ IOException -> 0x379d }
                r4 = 0
                r2 = r2[r4]     // Catch:{ IOException -> 0x379d }
                java.lang.String r2 = (java.lang.String) r2     // Catch:{ IOException -> 0x379d }
                java.util.Scanner r0 = r0.useDelimiter(r2)     // Catch:{ IOException -> 0x379d }
                boolean r2 = r0.hasNext()     // Catch:{ IOException -> 0x379d }
                if (r2 == 0) goto L_0x37a4
                int r2 = f11675d
                int r2 = r2 + 75
                int r4 = r2 % 128
                f11676e = r4
                r4 = 2
                int r2 = r2 % r4
                if (r2 != 0) goto L_0x379f
                java.lang.String r15 = r0.next()     // Catch:{ IOException -> 0x379d }
                r2 = 81
                r4 = 0
                int r2 = r2 / r4
                goto L_0x37a5
            L_0x379a:
                r0 = move-exception
                r1 = r0
                throw r1
            L_0x379d:
                goto L_0x37b9
            L_0x379f:
                java.lang.String r15 = r0.next()     // Catch:{ IOException -> 0x379d }
                goto L_0x37a5
            L_0x37a4:
                r15 = r11
            L_0x37a5:
                r0.close()     // Catch:{ IOException -> 0x379d }
                boolean r0 = r15.contains(r3)     // Catch:{ IOException -> 0x379d }
                r1 = 1
                if (r0 == r1) goto L_0x37b0
                goto L_0x37b9
            L_0x37b0:
                r1 = r7 & 150(0x96, float:2.1E-43)
                int r1 = ~r1
                r2 = r7 | 150(0x96, float:2.1E-43)
                r1 = r1 & r2
            L_0x37b6:
                r2 = r28
                goto L_0x37c2
            L_0x37b9:
                r1 = r7
                goto L_0x37b6
            L_0x37bb:
                r1 = r7 & -152(0xffffffffffffff68, float:NaN)
                r2 = r28
                r3 = r2 & 151(0x97, float:2.12E-43)
                r1 = r1 | r3
            L_0x37c2:
                if (r1 == r7) goto L_0x3828
                r3 = 5
                java.lang.Object[] r2 = new java.lang.Object[r3]
                r0 = 1
                int[] r3 = new int[r0]
                r4 = 0
                r2[r4] = r3
                int[] r6 = new int[r0]
                r2[r0] = r6
                int[] r8 = new int[r0]
                r0 = 4
                r2[r0] = r8
                int[] r6 = (int[]) r6
                r6[r4] = r7
                int[] r3 = (int[]) r3
                r3[r4] = r1
                r0 = 0
                r1 = 2
                r2[r1] = r0
                r1 = 3
                r2[r1] = r0
                int r0 = java.lang.Thread.activeCount()
                r1 = 449471042(0x1aca6242, float:8.3703986E-23)
                r3 = r0 | r1
                int r3 = ~r3
                r4 = -400232241(0xffffffffe824f0cf, float:-3.115641E24)
                r3 = r3 | r4
                int r3 = r3 * 56
                r6 = 1121600729(0x42da44d9, float:109.13447)
                int r3 = r3 + r6
                int r0 = ~r0
                r0 = r0 | r4
                int r0 = ~r0
                r0 = r0 | r1
                int r0 = r0 * 56
                int r0 = r0 + r3
                r1 = 16
                r3 = r0 & 16
                r0 = r0 | r1
                int r3 = r3 + r0
                int r0 = -r3
                int r0 = -r0
                int r0 = ~r0
                int r0 = r76 - r0
                r1 = 1
                int r0 = r0 - r1
                int r1 = r0 << 13
                int r3 = ~r1
                r3 = r3 & r0
                int r0 = ~r0
                r0 = r0 & r1
                r0 = r0 | r3
                int r1 = r0 >>> 17
                r3 = r0 & r1
                int r3 = ~r3
                r0 = r0 | r1
                r0 = r0 & r3
                r1 = 5
                int r1 = r0 << 5
                r0 = r0 ^ r1
                r1 = 4
                r1 = r2[r1]
                int[] r1 = (int[]) r1
                r3 = 0
                r1[r3] = r0
                return r2
            L_0x3828:
                r3 = 0
                int r1 = android.view.KeyEvent.getDeadChar(r3, r3)
                int r1 = -r1
                int r1 = ~r1
                int r1 = 46 - r1
                int r3 = android.view.ViewConfiguration.getLongPressTimeout()
                r4 = 16
                int r3 = r3 >> r4
                char r3 = (char) r3
                int r4 = android.view.ViewConfiguration.getTouchSlop()
                int r4 = r4 >> 8
                int r4 = -r4
                r5 = r4 & 1850(0x73a, float:2.592E-42)
                r4 = r4 | 1850(0x73a, float:2.592E-42)
                int r5 = r5 + r4
                r0 = 1
                java.lang.Object[] r4 = new java.lang.Object[r0]
                m(r1, r3, r5, r4)
                r1 = 0
                r3 = r4[r1]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch:{ all -> 0x0143 }
                r4[r1] = r3     // Catch:{ all -> 0x0143 }
                r3 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0143 }
                if (r3 != 0) goto L_0x3894
                int r3 = android.view.View.MeasureSpec.getSize(r1)     // Catch:{ all -> 0x0143 }
                int r8 = 23 - r3
                int r1 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0143 }
                r3 = 24
                int r1 = r1 >> r3
                int r1 = r1 + 24219
                char r9 = (char) r1     // Catch:{ all -> 0x0143 }
                int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0143 }
                r3 = 16
                int r1 = r1 >> r3
                int r10 = 2019 - r1
                r1 = 0
                byte r3 = (byte) r1     // Catch:{ all -> 0x0143 }
                byte r5 = (byte) r3     // Catch:{ all -> 0x0143 }
                r6 = 3
                int r11 = r5 + 3
                byte r6 = (byte) r11     // Catch:{ all -> 0x0143 }
                r0 = 1
                java.lang.Object[] r11 = new java.lang.Object[r0]     // Catch:{ all -> 0x0143 }
                n(r3, r5, r6, r11)     // Catch:{ all -> 0x0143 }
                r3 = r11[r1]     // Catch:{ all -> 0x0143 }
                r13 = r3
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x0143 }
                java.lang.Class[] r14 = new java.lang.Class[r0]     // Catch:{ all -> 0x0143 }
                r14[r1] = r36     // Catch:{ all -> 0x0143 }
                r11 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r12 = 0
                java.lang.Object r3 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0143 }
            L_0x3894:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0143 }
                r1 = 0
                java.lang.Object r3 = r3.invoke(r1, r4)     // Catch:{ all -> 0x0143 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0143 }
                long r3 = r3.longValue()     // Catch:{ all -> 0x0143 }
                r1 = 1757591873(0x68c2b941, float:7.3564514E24)
                long r5 = (long) r1
                r1 = 624(0x270, float:8.74E-43)
                long r8 = (long) r1
                long r8 = r8 * r5
                r1 = -622(0xfffffffffffffd92, float:NaN)
                long r10 = (long) r1
                long r10 = r10 * r3
                long r10 = r10 + r8
                r1 = 623(0x26f, float:8.73E-43)
                long r8 = (long) r1
                long r12 = r3 ^ r40
                long r14 = r12 | r5
                long r19 = r14 | r42
                long r19 = r19 ^ r40
                long r19 = r19 * r8
                long r19 = r19 + r10
                r1 = -623(0xfffffffffffffd91, float:NaN)
                long r10 = (long) r1
                long r23 = r5 ^ r40
                long r3 = r23 | r3
                long r3 = r3 ^ r40
                long r3 = r44 | r3
                long r10 = r10 * r3
                long r10 = r10 + r19
                long r3 = r14 ^ r40
                long r12 = r12 | r42
                long r12 = r12 ^ r40
                long r3 = r3 | r12
                long r5 = r5 | r42
                long r5 = r5 ^ r40
                long r3 = r3 | r5
                long r8 = r8 * r3
                long r8 = r8 + r10
                r1 = -2055700501(0xffffffff85787feb, float:-1.1684399E-35)
                long r3 = (long) r1
                long r8 = r8 + r3
                r1 = 32
                long r3 = r8 >> r1
                int r1 = (int) r3
                int r3 = android.support.v4.media.session.h.h()
                r4 = -840399834(0xffffffffcde88426, float:-4.87621824E8)
                r3 = r3 | r4
                int r3 = ~r3
                r4 = 1210582050(0x48280422, float:172048.53)
                r4 = r4 | r3
                int r4 = r4 * -196
                r5 = 753630370(0x2ceb7ca2, float:6.6929387E-12)
                int r4 = r4 + r5
                r5 = -2050981884(0xffffffff85c08004, float:-1.8102619E-35)
                r3 = r3 | r5
                int r3 = r3 * 196
                int r3 = r3 + r4
                r1 = r1 & r3
                int r3 = (int) r8
                int r4 = android.support.v4.media.session.h.h()
                int r5 = ~r4
                r6 = 1725628696(0x66db0118, float:5.171092E23)
                r8 = r6 | r5
                int r8 = ~r8
                r9 = -2012982143(0xffffffff88045481, float:-3.982164E-34)
                r8 = r8 | r9
                int r8 = r8 * 98
                r9 = 1417471477(0x547ce5f5, float:4.34475919E12)
                int r8 = r8 + r9
                r9 = -288402287(0xffffffffeecf5491, float:-3.2082816E28)
                r5 = r5 | r9
                int r5 = ~r5
                r5 = r5 | r6
                r9 = 288402286(0x1130ab6e, float:1.3936778E-28)
                r9 = r9 | r4
                int r9 = ~r9
                r5 = r5 | r9
                int r5 = r5 * -49
                int r5 = r5 + r8
                r4 = r4 | r6
                int r4 = ~r4
                r6 = 1724579856(0x66cb0010, float:4.7932077E23)
                r4 = r4 | r6
                int r4 = r4 * 49
                int r4 = r4 + r5
                r3 = r3 & r4
                r1 = r1 | r3
                int r1 = r1 * 263
                int r3 = ~r1
                r3 = r3 & r7
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == r7) goto L_0x39a6
                r3 = 5
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r0 = 1
                int[] r3 = new int[r0]
                r5 = 0
                r4[r5] = r3
                int[] r6 = new int[r0]
                r4[r0] = r6
                int[] r0 = new int[r0]
                r8 = 4
                r4[r8] = r0
                int[] r6 = (int[]) r6
                r6[r5] = r7
                int[] r3 = (int[]) r3
                r3[r5] = r1
                r1 = 0
                r3 = 2
                r4[r3] = r1
                r3 = 3
                r4[r3] = r1
                r1 = -50340897(0xfffffffffcffdbdf, float:-1.0627962E37)
                r1 = r1 | r7
                int r1 = ~r1
                r3 = 870315887(0x33dff76f, float:1.04292546E-7)
                r3 = r3 | r2
                int r3 = ~r3
                r1 = r1 | r3
                int r1 = r1 * 497
                r3 = 596980016(0x23953130, float:1.6175444E-17)
                int r1 = r1 + r3
                r3 = -869213794(0xffffffffcc30d99e, float:-4.6360184E7)
                r2 = r2 | r3
                int r2 = ~r2
                r3 = 818872897(0x30cf0241, float:1.5061873E-9)
                r2 = r2 | r3
                r3 = 870315887(0x33dff76f, float:1.04292546E-7)
                r3 = r3 | r7
                int r3 = ~r3
                r2 = r2 | r3
                r3 = 497(0x1f1, float:6.96E-43)
                r5 = -16
                int r1 = android.support.v4.media.session.h.z(r2, r3, r1, r5)
                int r1 = -r1
                int r1 = -r1
                r2 = r76 & r1
                r1 = r76 | r1
                int r2 = r2 + r1
                int r1 = r2 << 13
                r3 = r2 & r1
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                int r2 = r1 >>> 17
                int r3 = ~r2
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = 5
                int r2 = r1 << 5
                int r3 = ~r2
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r3
                int[] r0 = (int[]) r0
                r3 = 0
                r0[r3] = r1
                return r4
            L_0x39a6:
                r2 = 5
                r3 = 0
                java.lang.Object[] r0 = new java.lang.Object[r2]
                r1 = 1
                int[] r2 = new int[r1]
                r0[r3] = r2
                int[] r4 = new int[r1]
                r0[r1] = r4
                int[] r6 = new int[r1]
                r1 = 4
                r0[r1] = r6
                int[] r4 = (int[]) r4
                r4[r3] = r7
                int[] r2 = (int[]) r2
                r2[r3] = r7
                r1 = 0
                r2 = 2
                r0[r2] = r1
                r2 = 3
                r0[r2] = r1
                int r1 = android.support.v4.media.session.h.h()
                int r2 = ~r1
                r3 = 583485577(0x22c74889, float:5.4015858E-18)
                r3 = r3 | r2
                int r3 = r3 * -192
                r4 = 913154001(0x366d9fd1, float:3.5408777E-6)
                int r3 = r3 + r4
                r4 = 802683545(0x2fd7fa99, float:3.9286333E-10)
                r4 = r4 | r2
                int r4 = ~r4
                r6 = 268436770(0x10000522, float:2.5247503E-29)
                r4 = r4 | r6
                int r4 = r4 * -384
                int r4 = r4 + r3
                r3 = -268436771(0xffffffffeffffadd, float:-1.58443905E29)
                r3 = r3 | r1
                int r3 = ~r3
                r6 = 1071120315(0x3fd7ffbb, float:1.6874918)
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r3
                r3 = -219197969(0xfffffffff2ef4def, float:-9.479825E30)
                r1 = r1 | r3
                int r1 = ~r1
                r1 = r1 | r2
                int r1 = r1 * 192
                int r1 = r1 + r4
                r2 = 1
                int r3 = r1 << 1
                int r3 = r3 - r1
                r1 = r76 | r3
                int r1 = r1 << r2
                r2 = r76 ^ r3
                int r1 = r1 - r2
                int r2 = r1 << 13
                r3 = r1 & r2
                int r3 = ~r3
                r1 = r1 | r2
                r1 = r1 & r3
                int r2 = r1 >>> 17
                int r3 = ~r2
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = 5
                int r2 = r1 << 5
                int r3 = ~r2
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = 4
                r2 = r0[r2]
                int[] r2 = (int[]) r2
                r3 = 0
                r2[r3] = r1
                return r0
            L_0x3a1f:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x3a26
                throw r1
            L_0x3a26:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ge.e.c(android.content.Context, int, int, int):java.lang.Object[]");
        }

        public static void init$0() {
            $$a = new byte[]{32, -48, -111, 47};
            $$b = 122;
        }

        public static void init$1() {
            $$c = new byte[]{89, -68, -34, -6};
            $$d = 180;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0150, code lost:
            r1[r2] = (char) ((int) r7[r2]);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
            r0 = new java.lang.Object[2];
            r0[1] = r6;
            r0[0] = r6;
            r1 = com.facetec.sdk.jf.c(-16574455);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0163, code lost:
            if (r1 != null) goto L_0x019b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x0165, code lost:
            r3 = (byte) 0;
            r6 = (byte) r3;
            r1 = com.facetec.sdk.jf.c(android.widget.ExpandableListView.getPackedPositionChild(0) + 25, (char) (android.text.TextUtils.getCapsMode("", 0, 0) + 44502), 1662 - android.view.Gravity.getAbsoluteGravity(0, 0), 798514215, false, $$e(r3, r6, (byte) (r6 | 9)), new java.lang.Class[]{r15, r15});
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x019b, code lost:
            ((java.lang.reflect.Method) r1).invoke((java.lang.Object) null, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x01a0, code lost:
            throw null;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void m(int r27, char r28, int r29, java.lang.Object[] r30) {
            /*
                r0 = r27
                r2 = 4
                r4 = 1
                r5 = 0
                com.facetec.sdk.gx r6 = new com.facetec.sdk.gx
                r6.<init>()
                long[] r7 = new long[r0]
                r6.f11764b = r5
                int r8 = $11
                int r8 = r8 + 41
                int r8 = r8 % 128
                $10 = r8
            L_0x0016:
                int r8 = r6.f11764b
                r14 = 0
                java.lang.Class<java.lang.Object> r15 = java.lang.Object.class
                java.lang.String r10 = ""
                if (r8 >= r0) goto L_0x013c
                char[] r17 = f11673a
                int r18 = r29 + r8
                char r17 = r17[r18]
                java.lang.Integer r17 = java.lang.Integer.valueOf(r17)     // Catch:{ all -> 0x006a }
                java.lang.Object[] r11 = new java.lang.Object[r4]     // Catch:{ all -> 0x006a }
                r11[r5] = r17     // Catch:{ all -> 0x006a }
                r12 = -1537301439(0xffffffffa45ea441, float:-4.8277705E-17)
                java.lang.Object r12 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x006a }
                if (r12 != 0) goto L_0x006d
                int r12 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x006a }
                int r12 = r12 >> 16
                int r20 = 24 - r12
                int r12 = android.os.Process.getThreadPriority(r5)     // Catch:{ all -> 0x006a }
                int r12 = r12 + 20
                int r12 = r12 >> 6
                char r12 = (char) r12     // Catch:{ all -> 0x006a }
                int r13 = android.text.TextUtils.indexOf(r10, r10, r5, r5)     // Catch:{ all -> 0x006a }
                int r13 = 855 - r13
                byte r9 = (byte) r5     // Catch:{ all -> 0x006a }
                byte r3 = (byte) r9     // Catch:{ all -> 0x006a }
                byte r1 = (byte) r3     // Catch:{ all -> 0x006a }
                java.lang.String r25 = $$e(r9, r3, r1)     // Catch:{ all -> 0x006a }
                java.lang.Class[] r1 = new java.lang.Class[r4]     // Catch:{ all -> 0x006a }
                java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x006a }
                r1[r5] = r3     // Catch:{ all -> 0x006a }
                r23 = 1959125103(0x74c5e06f, float:1.2541925E32)
                r24 = 0
                r21 = r12
                r22 = r13
                r26 = r1
                java.lang.Object r12 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x006a }
                goto L_0x006d
            L_0x006a:
                r0 = move-exception
                goto L_0x0201
            L_0x006d:
                java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x006a }
                java.lang.Object r1 = r12.invoke(r14, r11)     // Catch:{ all -> 0x006a }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x006a }
                r1.longValue()     // Catch:{ all -> 0x006a }
                long r11 = (long) r8
                long r20 = f11674b
                java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x006a }
                java.lang.Integer r9 = java.lang.Integer.valueOf(r28)     // Catch:{ all -> 0x006a }
                r13 = 3
                r3[r13] = r9     // Catch:{ all -> 0x006a }
                java.lang.Long r9 = java.lang.Long.valueOf(r20)     // Catch:{ all -> 0x006a }
                r13 = 2
                r3[r13] = r9     // Catch:{ all -> 0x006a }
                java.lang.Long r9 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x006a }
                r3[r4] = r9     // Catch:{ all -> 0x006a }
                r3[r5] = r1     // Catch:{ all -> 0x006a }
                r1 = -1648189374(0xffffffff9dc2a042, float:-5.1517075E-21)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x006a }
                if (r1 != 0) goto L_0x00dc
                int r1 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x006a }
                int r1 = r1 >> 8
                int r20 = 23 - r1
                r1 = 48
                int r1 = android.text.TextUtils.lastIndexOf(r10, r1, r5, r5)     // Catch:{ all -> 0x006a }
                int r1 = -1 - r1
                char r1 = (char) r1     // Catch:{ all -> 0x006a }
                int r9 = android.text.TextUtils.indexOf(r10, r10, r5)     // Catch:{ all -> 0x006a }
                int r9 = r9 + 1900
                byte r11 = (byte) r5     // Catch:{ all -> 0x006a }
                byte r12 = (byte) r11     // Catch:{ all -> 0x006a }
                int r13 = r12 + 5
                byte r13 = (byte) r13     // Catch:{ all -> 0x006a }
                java.lang.String r25 = $$e(r11, r12, r13)     // Catch:{ all -> 0x006a }
                java.lang.Class[] r11 = new java.lang.Class[r2]     // Catch:{ all -> 0x006a }
                java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ all -> 0x006a }
                r11[r5] = r12     // Catch:{ all -> 0x006a }
                r11[r4] = r12     // Catch:{ all -> 0x006a }
                r13 = 2
                r11[r13] = r12     // Catch:{ all -> 0x006a }
                java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x006a }
                r13 = 3
                r11[r13] = r12     // Catch:{ all -> 0x006a }
                r23 = 1297736812(0x4d59e46c, float:2.28476608E8)
                r24 = 0
                r21 = r1
                r22 = r9
                r26 = r11
                java.lang.Object r1 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x006a }
                goto L_0x00dd
            L_0x00dc:
                r13 = 3
            L_0x00dd:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x006a }
                java.lang.Object r1 = r1.invoke(r14, r3)     // Catch:{ all -> 0x006a }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x006a }
                long r11 = r1.longValue()     // Catch:{ all -> 0x006a }
                r7[r8] = r11
                r1 = 2
                java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x006a }
                r3[r4] = r6     // Catch:{ all -> 0x006a }
                r3[r5] = r6     // Catch:{ all -> 0x006a }
                r1 = -16574455(0xffffffffff031809, float:-1.7425367E38)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x006a }
                if (r1 != 0) goto L_0x0135
                long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x006a }
                r11 = 0
                int r1 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                int r17 = r1 + 24
                int r1 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x006a }
                int r1 = r1 >> 8
                r8 = 44502(0xadd6, float:6.236E-41)
                int r1 = r1 + r8
                char r1 = (char) r1     // Catch:{ all -> 0x006a }
                int r8 = android.view.MotionEvent.axisFromString(r10)     // Catch:{ all -> 0x006a }
                int r8 = 1661 - r8
                byte r9 = (byte) r5     // Catch:{ all -> 0x006a }
                byte r10 = (byte) r9     // Catch:{ all -> 0x006a }
                r11 = r10 | 9
                byte r11 = (byte) r11     // Catch:{ all -> 0x006a }
                java.lang.String r22 = $$e(r9, r10, r11)     // Catch:{ all -> 0x006a }
                r9 = 2
                java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x006a }
                r10[r5] = r15     // Catch:{ all -> 0x006a }
                r10[r4] = r15     // Catch:{ all -> 0x006a }
                r20 = 798514215(0x2f985c27, float:2.7714117E-10)
                r21 = 0
                r18 = r1
                r19 = r8
                r23 = r10
                java.lang.Object r1 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x006a }
            L_0x0135:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x006a }
                r1.invoke(r14, r3)     // Catch:{ all -> 0x006a }
                goto L_0x0016
            L_0x013c:
                char[] r1 = new char[r0]
                r6.f11764b = r5
            L_0x0140:
                int r2 = r6.f11764b
                if (r2 >= r0) goto L_0x0209
                int r3 = $11
                int r3 = r3 + 65
                int r8 = r3 % 128
                $10 = r8
                r8 = 2
                int r3 = r3 % r8
                if (r3 == 0) goto L_0x01a1
                r11 = r7[r2]
                int r0 = (int) r11
                char r0 = (char) r0
                r1[r2] = r0
                java.lang.Object[] r0 = new java.lang.Object[r8]     // Catch:{ all -> 0x006a }
                r0[r4] = r6     // Catch:{ all -> 0x006a }
                r0[r5] = r6     // Catch:{ all -> 0x006a }
                r1 = -16574455(0xffffffffff031809, float:-1.7425367E38)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x006a }
                if (r1 != 0) goto L_0x019b
                r2 = 0
                int r1 = android.widget.ExpandableListView.getPackedPositionChild(r2)     // Catch:{ all -> 0x006a }
                int r17 = r1 + 25
                int r1 = android.text.TextUtils.getCapsMode(r10, r5, r5)     // Catch:{ all -> 0x006a }
                r3 = 44502(0xadd6, float:6.236E-41)
                int r1 = r1 + r3
                char r1 = (char) r1     // Catch:{ all -> 0x006a }
                int r2 = android.view.Gravity.getAbsoluteGravity(r5, r5)     // Catch:{ all -> 0x006a }
                int r2 = 1662 - r2
                byte r3 = (byte) r5     // Catch:{ all -> 0x006a }
                byte r6 = (byte) r3     // Catch:{ all -> 0x006a }
                r7 = r6 | 9
                byte r7 = (byte) r7     // Catch:{ all -> 0x006a }
                java.lang.String r22 = $$e(r3, r6, r7)     // Catch:{ all -> 0x006a }
                r3 = 2
                java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch:{ all -> 0x006a }
                r3[r5] = r15     // Catch:{ all -> 0x006a }
                r3[r4] = r15     // Catch:{ all -> 0x006a }
                r20 = 798514215(0x2f985c27, float:2.7714117E-10)
                r21 = 0
                r18 = r1
                r19 = r2
                r23 = r3
                java.lang.Object r1 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x006a }
            L_0x019b:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x006a }
                r1.invoke(r14, r0)     // Catch:{ all -> 0x006a }
                throw r14
            L_0x01a1:
                r3 = 44502(0xadd6, float:6.236E-41)
                r8 = r7[r2]
                int r9 = (int) r8
                char r8 = (char) r9
                r1[r2] = r8
                r2 = 2
                java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x006a }
                r8[r4] = r6     // Catch:{ all -> 0x006a }
                r8[r5] = r6     // Catch:{ all -> 0x006a }
                r2 = -16574455(0xffffffffff031809, float:-1.7425367E38)
                java.lang.Object r9 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x006a }
                if (r9 != 0) goto L_0x01f5
                int r9 = android.view.View.getDefaultSize(r5, r5)     // Catch:{ all -> 0x006a }
                int r20 = r9 + 24
                r11 = 48
                int r9 = android.text.TextUtils.lastIndexOf(r10, r11, r5, r5)     // Catch:{ all -> 0x006a }
                r12 = 44501(0xadd5, float:6.2359E-41)
                int r12 = r12 - r9
                char r9 = (char) r12     // Catch:{ all -> 0x006a }
                long r12 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x006a }
                r16 = 0
                int r2 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
                int r2 = 1663 - r2
                byte r12 = (byte) r5     // Catch:{ all -> 0x006a }
                byte r13 = (byte) r12     // Catch:{ all -> 0x006a }
                r3 = r13 | 9
                byte r3 = (byte) r3     // Catch:{ all -> 0x006a }
                java.lang.String r25 = $$e(r12, r13, r3)     // Catch:{ all -> 0x006a }
                r3 = 2
                java.lang.Class[] r12 = new java.lang.Class[r3]     // Catch:{ all -> 0x006a }
                r12[r5] = r15     // Catch:{ all -> 0x006a }
                r12[r4] = r15     // Catch:{ all -> 0x006a }
                r23 = 798514215(0x2f985c27, float:2.7714117E-10)
                r24 = 0
                r21 = r9
                r22 = r2
                r26 = r12
                java.lang.Object r9 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x006a }
                goto L_0x01fa
            L_0x01f5:
                r3 = 2
                r11 = 48
                r16 = 0
            L_0x01fa:
                java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x006a }
                r9.invoke(r14, r8)     // Catch:{ all -> 0x006a }
                goto L_0x0140
            L_0x0201:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x0208
                throw r1
            L_0x0208:
                throw r0
            L_0x0209:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                r30[r5] = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ge.e.m(int, char, int, java.lang.Object[]):void");
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void n(int r6, int r7, byte r8, java.lang.Object[] r9) {
            /*
                int r6 = r6 * 4
                int r0 = r6 + 1
                int r7 = r7 * 4
                int r7 = r7 + 4
                byte[] r1 = $$a
                int r8 = 101 - r8
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L_0x0015
                r4 = r8
                r3 = 0
                r8 = r7
                goto L_0x002a
            L_0x0015:
                r3 = 0
                r5 = r8
                r8 = r7
                r7 = r5
            L_0x0019:
                byte r4 = (byte) r7
                r0[r3] = r4
                if (r3 != r6) goto L_0x0026
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L_0x0026:
                int r3 = r3 + 1
                byte r4 = r1[r8]
            L_0x002a:
                int r4 = -r4
                int r7 = r7 + r4
                int r8 = r8 + 1
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ge.e.n(int, int, byte, java.lang.Object[]):void");
        }

        public abstract <T> Constructor<T> b(Class<T> cls);

        public abstract String[] c(Class<?> cls);

        public abstract Method d(Class<?> cls, Field field);

        public abstract boolean e(Class<?> cls);

        public /* synthetic */ e(byte b9) {
            this();
        }
    }

    static {
        e eVar;
        try {
            eVar = new a((byte) 0);
        } catch (NoSuchMethodException unused) {
            eVar = new c((byte) 0);
        }
        f11660c = eVar;
    }

    public static String a(AccessibleObject accessibleObject, boolean z9) {
        String str;
        if (accessibleObject instanceof Field) {
            Field field = (Field) accessibleObject;
            StringBuilder sb = new StringBuilder("field '");
            sb.append(field.getDeclaringClass().getName());
            sb.append("#");
            sb.append(field.getName());
            sb.append("'");
            str = sb.toString();
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb2 = new StringBuilder(method.getName());
            b(method, sb2);
            String obj = sb2.toString();
            StringBuilder sb3 = new StringBuilder("method '");
            sb3.append(method.getDeclaringClass().getName());
            sb3.append("#");
            sb3.append(obj);
            sb3.append("'");
            str = sb3.toString();
        } else if (accessibleObject instanceof Constructor) {
            StringBuilder sb4 = new StringBuilder("constructor '");
            sb4.append(e((Constructor) accessibleObject));
            sb4.append("'");
            str = sb4.toString();
        } else {
            StringBuilder sb5 = new StringBuilder("<unknown AccessibleObject> ");
            sb5.append(accessibleObject.toString());
            str = sb5.toString();
        }
        if (!z9 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Character.toUpperCase(str.charAt(0)));
        sb6.append(str.substring(1));
        return sb6.toString();
    }

    private static void b(AccessibleObject accessibleObject, StringBuilder sb) {
        Class[] clsArr;
        sb.append('(');
        if (accessibleObject instanceof Method) {
            clsArr = ((Method) accessibleObject).getParameterTypes();
        } else {
            clsArr = ((Constructor) accessibleObject).getParameterTypes();
        }
        for (int i6 = 0; i6 < clsArr.length; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(clsArr[i6].getSimpleName());
        }
        sb.append(')');
    }

    public static String c(Constructor<?> constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e9) {
            StringBuilder sb = new StringBuilder("Failed making constructor '");
            sb.append(e(constructor));
            sb.append("' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: ");
            sb.append(e9.getMessage());
            return sb.toString();
        }
    }

    public static void d(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e9) {
            String a3 = a(accessibleObject, false);
            StringBuilder sb = new StringBuilder("Failed making ");
            sb.append(a3);
            sb.append(" accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.");
            throw new eg(sb.toString(), e9);
        }
    }

    public static String e(Constructor<?> constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        b(constructor, sb);
        return sb.toString();
    }

    public static boolean c(Class<?> cls) {
        return f11660c.e(cls);
    }

    public static <T> Constructor<T> d(Class<T> cls) {
        return f11660c.b(cls);
    }

    public static String[] b(Class<?> cls) {
        return f11660c.c(cls);
    }

    public static RuntimeException b(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    public static Method a(Class<?> cls, Field field) {
        return f11660c.d(cls, field);
    }

    public static /* synthetic */ RuntimeException a(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }
}
