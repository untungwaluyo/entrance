package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.gd;
import com.facetec.sdk.ns;
import com.facetec.sdk.nz;
import com.facetec.sdk.od;
import com.facetec.sdk.oo;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class of implements Cloneable {

    /* renamed from: c  reason: collision with root package name */
    static final List<oh> f12160c = or.e((T[]) new oh[]{oh.HTTP_2, oh.HTTP_1_1});

    /* renamed from: d  reason: collision with root package name */
    static final List<ns> f12161d = or.e((T[]) new ns[]{ns.f12049e, ns.f12048b});

    /* renamed from: A  reason: collision with root package name */
    private boolean f12162A;

    /* renamed from: B  reason: collision with root package name */
    private np f12163B;

    /* renamed from: C  reason: collision with root package name */
    private nq f12164C;

    /* renamed from: D  reason: collision with root package name */
    private nr f12165D;

    /* renamed from: a  reason: collision with root package name */
    final List<ob> f12166a;

    /* renamed from: b  reason: collision with root package name */
    final nz.e f12167b;

    /* renamed from: e  reason: collision with root package name */
    final List<ob> f12168e;

    /* renamed from: f  reason: collision with root package name */
    final nl f12169f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f12170g;

    /* renamed from: h  reason: collision with root package name */
    public final np f12171h;

    /* renamed from: i  reason: collision with root package name */
    final ou f12172i;
    public final boolean j;

    /* renamed from: k  reason: collision with root package name */
    final int f12173k;

    /* renamed from: l  reason: collision with root package name */
    final int f12174l;

    /* renamed from: m  reason: collision with root package name */
    final int f12175m;

    /* renamed from: n  reason: collision with root package name */
    public final int f12176n;

    /* renamed from: o  reason: collision with root package name */
    final int f12177o;

    /* renamed from: p  reason: collision with root package name */
    private List<oh> f12178p;

    /* renamed from: q  reason: collision with root package name */
    private Proxy f12179q;

    /* renamed from: r  reason: collision with root package name */
    private ny f12180r;

    /* renamed from: s  reason: collision with root package name */
    private ProxySelector f12181s;

    /* renamed from: t  reason: collision with root package name */
    private List<ns> f12182t;

    /* renamed from: u  reason: collision with root package name */
    private nv f12183u;

    /* renamed from: v  reason: collision with root package name */
    private HostnameVerifier f12184v;

    /* renamed from: w  reason: collision with root package name */
    private SSLSocketFactory f12185w;
    private SocketFactory x;

    /* renamed from: y  reason: collision with root package name */
    private qv f12186y;

    /* renamed from: z  reason: collision with root package name */
    private nx f12187z;

    public static final class a {

        /* renamed from: B  reason: collision with root package name */
        public static int f12198B;

        /* renamed from: C  reason: collision with root package name */
        public static int f12199C;

        /* renamed from: A  reason: collision with root package name */
        public int f12200A;

        /* renamed from: D  reason: collision with root package name */
        int f12201D;

        /* renamed from: a  reason: collision with root package name */
        List<ns> f12202a = of.f12161d;

        /* renamed from: b  reason: collision with root package name */
        Proxy f12203b;

        /* renamed from: c  reason: collision with root package name */
        final List<ob> f12204c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        List<oh> f12205d = of.f12160c;

        /* renamed from: e  reason: collision with root package name */
        ny f12206e = new ny();

        /* renamed from: f  reason: collision with root package name */
        nz.e f12207f = nz.d(nz.f12107b);

        /* renamed from: g  reason: collision with root package name */
        ProxySelector f12208g;

        /* renamed from: h  reason: collision with root package name */
        nv f12209h;

        /* renamed from: i  reason: collision with root package name */
        final List<ob> f12210i = new ArrayList();
        nl j;

        /* renamed from: k  reason: collision with root package name */
        qv f12211k;

        /* renamed from: l  reason: collision with root package name */
        SSLSocketFactory f12212l;

        /* renamed from: m  reason: collision with root package name */
        SocketFactory f12213m;

        /* renamed from: n  reason: collision with root package name */
        ou f12214n;

        /* renamed from: o  reason: collision with root package name */
        HostnameVerifier f12215o;

        /* renamed from: p  reason: collision with root package name */
        np f12216p;

        /* renamed from: q  reason: collision with root package name */
        public nq f12217q;

        /* renamed from: r  reason: collision with root package name */
        np f12218r;

        /* renamed from: s  reason: collision with root package name */
        nx f12219s;

        /* renamed from: t  reason: collision with root package name */
        nr f12220t;

        /* renamed from: u  reason: collision with root package name */
        public int f12221u;

        /* renamed from: v  reason: collision with root package name */
        boolean f12222v;

        /* renamed from: w  reason: collision with root package name */
        boolean f12223w;
        int x;

        /* renamed from: y  reason: collision with root package name */
        boolean f12224y;

        /* renamed from: z  reason: collision with root package name */
        public int f12225z;

        public a() {
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f12208g = proxySelector;
            if (proxySelector == null) {
                this.f12208g = new qo();
            }
            this.f12209h = nv.f12081e;
            this.f12213m = SocketFactory.getDefault();
            this.f12215o = qs.f12908b;
            this.f12217q = nq.f12027c;
            np npVar = np.f12026c;
            this.f12216p = npVar;
            this.f12218r = npVar;
            this.f12220t = new nr();
            this.f12219s = nx.f12098e;
            this.f12222v = true;
            this.f12224y = true;
            this.f12223w = true;
            this.x = 0;
            this.f12221u = 10000;
            this.f12200A = 10000;
            this.f12225z = 10000;
            this.f12201D = 0;
        }

        public static int c() {
            int i6 = f12198B;
            int i9 = i6 % 8171368;
            f12198B = i6 + 1;
            if (i9 != 0) {
                return f12199C;
            }
            int myUid = Process.myUid();
            f12199C = myUid;
            return myUid;
        }

        public final of d() {
            return new of(this);
        }
    }

    static {
        op.f12332d = new op() {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static int $10 = 0;
            private static int $11 = 1;

            /* renamed from: a  reason: collision with root package name */
            private static int f12188a = 1171865512;

            /* renamed from: b  reason: collision with root package name */
            private static int f12189b = -9578115;

            /* renamed from: f  reason: collision with root package name */
            private static char[] f12190f = {2580, 2561, 2578, 2582, 3041, 3067, 3045, 3040, 3070, 2615, 2587, 3066, 3061, 3050, 3064, 2595, 2560, 2570, 2564, 3062, 2593, 3060, 3051, 3055, 3044, 2581, 3054, 3065, 3069, 2575, 2602, 2599, 2567, 3047, 3043};

            /* renamed from: g  reason: collision with root package name */
            private static byte[] f12191g = {12, 27, 53, 7, 6, -55, 25, 55, 98, 100, 4, -53, -31, 122, -50, 4, -53, -127, 90, -58, -56, -49, 40, 115, -119, 25, 27, 55, -63, 18, -50, Framer.STDERR_FRAME_PREFIX, 89, -10, 23, 59, 41, 55, 119, 101, -126, 124, -112, -105, 63, 122, 125, 124, -127, 121, -84, -9, 110, -118, -122, 75, 122, 125, 124, -127, 121, -84, -9, 97, -110, 88, 113, -101, 125, 121, -77, 96, -72, 85, -77, 74, 94, 96, -72, 104, -66, -92, -73, 2, -79, 96, 100, -37, 55, Framer.STDERR_FRAME_PREFIX, -24, -39, -63, -47, -53, -59, 48, -25, 54, -39, 9, -114, -1, -9, -8, -114, -103, -27, -1, -9, -25, -123, -117, -102, -85, -54, -2, 75, 51, -9, -126, -6, -9, -4, -127, -90, -61, -16, -13, -2, -113, -25, -114, 100, 94, -17, -78, -13, -23, 81, -31, Framer.STDIN_REQUEST_FRAME_PREFIX, 85, 70, -117, 88, -23, 116, 94, 1, 74, 13, 7, 111, 31, 81, 107, 102, 75, 22, 2, -85, -61, 111, 94, 6, 111, 4, 85, 90, 19, 0, 3, 2, 87, 31, 82, 109, 115, 37, 121, -56, 13, 38, 34, 122, 16, 35, 26, 0, 112, 18, Byte.MAX_VALUE, 123, 34, 124, 116, 35, 44, -61, 20, -69, 35, 44, 35, 52, -76, 36, 42, 118, 124, 19, Byte.MAX_VALUE, 115, -28, 108, 10, 20, 118, 99, 55, 34, 58, 26, 54, Framer.STDERR_FRAME_PREFIX, -46, 2, 56, 43, 114, 84, 70, 2, 116, 84, 0, 91, 115, 46, 66, 70, -57, -97, 3, 10, 82, 3, 88, 9, 30, 79, 92, Framer.STDIN_REQUEST_FRAME_PREFIX, 70, 11, 83, 118, 8, 18, -80, 31, 27, 64, 30, 22, 67, 78, 99, 75, 74, 24, 126, 107, -37, 67, 78, 67, 86, -42, 70, 72, 20, 30, -77, 31, 19, -122, 14, 40, -74, 20};

            /* renamed from: h  reason: collision with root package name */
            private static int f12192h = 754630075;

            /* renamed from: i  reason: collision with root package name */
            private static int f12193i = 11143767;
            private static short[] j;

            /* renamed from: l  reason: collision with root package name */
            private static boolean f12194l = true;

            /* renamed from: m  reason: collision with root package name */
            private static int f12195m = 0;

            /* renamed from: n  reason: collision with root package name */
            private static boolean f12196n = true;

            /* renamed from: o  reason: collision with root package name */
            private static int f12197o = 1;

            /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String $$c(short r6, short r7, byte r8) {
                /*
                    int r6 = r6 * 4
                    int r6 = 3 - r6
                    int r7 = 76 - r7
                    int r8 = r8 * 3
                    int r8 = r8 + 1
                    byte[] r0 = $$a
                    byte[] r1 = new byte[r8]
                    r2 = 0
                    if (r0 != 0) goto L_0x0015
                    r4 = r7
                    r3 = 0
                    r7 = r6
                    goto L_0x002a
                L_0x0015:
                    r3 = 0
                L_0x0016:
                    int r6 = r6 + 1
                    byte r4 = (byte) r7
                    r1[r3] = r4
                    int r3 = r3 + 1
                    if (r3 != r8) goto L_0x0025
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    return r6
                L_0x0025:
                    byte r4 = r0[r6]
                    r5 = r7
                    r7 = r6
                    r6 = r5
                L_0x002a:
                    int r6 = r6 + r4
                    r5 = r7
                    r7 = r6
                    r6 = r5
                    goto L_0x0016
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.of.AnonymousClass4.$$c(short, short, byte):java.lang.String");
            }

            static {
                init$0();
            }

            public static /* synthetic */ Object a(int i6, int i9, Object[] objArr, int i10, int i11, int i12, int i13) {
                int i14 = ~i10;
                int i15 = ~i13;
                int i16 = ~(i14 | i15);
                int i17 = (i16 * -207299225) + (-2131549542 * i11) + (i10 * -2131549542) + 177471488;
                int i18 = ~(i14 | i13);
                int i19 = ~i11;
                int i20 = i18 | (~(i15 | i19 | i10));
                int i21 = (~(i13 | i19)) | (~(i14 | i19));
                int i22 = 1956118528 * i9;
                int i23 = -1363148800 * i6;
                int i24 = (2141716480 * i12) + i23 + i22 + (-207299225 * i21) + (i20 * -207299225) + i17;
                int i25 = (-555707305 * i12) + (1941422536 * i6) + i10 + i11 + i9;
                int i26 = i25 * i25;
                int i27 = i16 * 543;
                int i28 = i20 * 543;
                int i29 = i21 * 543;
                int i30 = i9 * 487361161;
                int i31 = i6 * -1188264952;
                int i32 = i12 * 624576655;
                int i33 = i26 * -25952256;
                int i34 = i33 + i32 + i31 + i30 + i29 + i28 + i27 + (i11 * 487360618) + ((i10 * 487360618) - 1291405921);
                if ((i34 * i34 * 74186752) + (-573308928 * i26) + i24 != 1) {
                    return a(objArr);
                }
                AnonymousClass4 r82 = objArr[0];
                f12195m = (f12197o + 19) % 128;
                boolean a3 = objArr[1].a(objArr[2]);
                f12197o = (f12195m + 79) % 128;
                return Boolean.valueOf(a3);
            }

            public static void init$0() {
                $$a = new byte[]{69, 99, 69, -96};
                $$b = 230;
            }

            /* JADX WARNING: Removed duplicated region for block: B:46:0x020f  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static void k(byte r25, int r26, short r27, int r28, int r29, java.lang.Object[] r30) {
                /*
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    com.facetec.sdk.hh r5 = new com.facetec.sdk.hh
                    r5.<init>()
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    r6.<init>()
                    int r7 = f12188a
                    java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0061 }
                    r8[r4] = r7     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r7 = java.lang.Integer.valueOf(r28)     // Catch:{ all -> 0x0061 }
                    r8[r2] = r7     // Catch:{ all -> 0x0061 }
                    r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                    java.lang.Object r9 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0061 }
                    if (r9 != 0) goto L_0x0064
                    int r9 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0061 }
                    int r9 = r9 >> 16
                    int r10 = r9 + 24
                    long r11 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0061 }
                    r13 = -1
                    r9 = 61915(0xf1db, float:8.6761E-41)
                    int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                    int r9 = r9 - r15
                    char r11 = (char) r9     // Catch:{ all -> 0x0061 }
                    int r9 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0061 }
                    int r9 = r9 >> 24
                    int r12 = 411 - r9
                    byte r9 = (byte) r2     // Catch:{ all -> 0x0061 }
                    int r13 = r9 + 1
                    byte r13 = (byte) r13     // Catch:{ all -> 0x0061 }
                    int r14 = r13 + -1
                    byte r14 = (byte) r14     // Catch:{ all -> 0x0061 }
                    java.lang.String r15 = $$c(r9, r13, r14)     // Catch:{ all -> 0x0061 }
                    java.lang.Class[] r9 = new java.lang.Class[r3]     // Catch:{ all -> 0x0061 }
                    java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0061 }
                    r9[r2] = r13     // Catch:{ all -> 0x0061 }
                    r9[r4] = r13     // Catch:{ all -> 0x0061 }
                    r13 = 1172566895(0x45e3f36f, float:7294.429)
                    r14 = 0
                    r16 = r9
                    java.lang.Object r9 = com.facetec.sdk.jf.c(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0061 }
                    goto L_0x0064
                L_0x0061:
                    r0 = move-exception
                    goto L_0x0325
                L_0x0064:
                    java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0061 }
                    r10 = 0
                    java.lang.Object r8 = r9.invoke(r10, r8)     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x0061 }
                    int r8 = r8.intValue()     // Catch:{ all -> 0x0061 }
                    r9 = -1
                    if (r8 != r9) goto L_0x0076
                    r9 = 1
                    goto L_0x0077
                L_0x0076:
                    r9 = 0
                L_0x0077:
                    if (r9 == 0) goto L_0x0176
                    byte[] r8 = f12191g
                    if (r8 == 0) goto L_0x00ee
                    int r15 = $11
                    int r15 = r15 + 37
                    int r15 = r15 % 128
                    $10 = r15
                    int r15 = r8.length
                    byte[] r0 = new byte[r15]
                    r1 = 0
                L_0x0089:
                    if (r1 >= r15) goto L_0x00ed
                    byte r17 = r8[r1]
                    java.lang.Integer r17 = java.lang.Integer.valueOf(r17)     // Catch:{ all -> 0x0061 }
                    java.lang.Object[] r13 = new java.lang.Object[r4]     // Catch:{ all -> 0x0061 }
                    r13[r2] = r17     // Catch:{ all -> 0x0061 }
                    r14 = 977406282(0x3a42094a, float:7.401897E-4)
                    java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x0061 }
                    if (r14 != 0) goto L_0x00d1
                    int r14 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0061 }
                    int r14 = r14 >> 16
                    int r18 = 23 - r14
                    int r14 = android.os.Process.myTid()     // Catch:{ all -> 0x0061 }
                    int r14 = r14 >> 22
                    int r14 = r14 + 19788
                    char r14 = (char) r14     // Catch:{ all -> 0x0061 }
                    int r11 = android.view.View.MeasureSpec.getMode(r2)     // Catch:{ all -> 0x0061 }
                    int r11 = 808 - r11
                    byte r12 = (byte) r2     // Catch:{ all -> 0x0061 }
                    byte r7 = (byte) r12     // Catch:{ all -> 0x0061 }
                    byte r3 = (byte) r7     // Catch:{ all -> 0x0061 }
                    java.lang.String r23 = $$c(r12, r7, r3)     // Catch:{ all -> 0x0061 }
                    java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x0061 }
                    java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0061 }
                    r3[r2] = r7     // Catch:{ all -> 0x0061 }
                    r21 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
                    r22 = 0
                    r19 = r14
                    r20 = r11
                    r24 = r3
                    java.lang.Object r14 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0061 }
                L_0x00d1:
                    java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x0061 }
                    java.lang.Object r3 = r14.invoke(r10, r13)     // Catch:{ all -> 0x0061 }
                    java.lang.Byte r3 = (java.lang.Byte) r3     // Catch:{ all -> 0x0061 }
                    byte r3 = r3.byteValue()     // Catch:{ all -> 0x0061 }
                    r0[r1] = r3
                    int r1 = r1 + r4
                    int r3 = $10
                    int r3 = r3 + 47
                    int r3 = r3 % 128
                    $11 = r3
                    r3 = 2
                    r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                    goto L_0x0089
                L_0x00ed:
                    r8 = r0
                L_0x00ee:
                    if (r8 == 0) goto L_0x01f2
                    int r0 = $10
                    int r0 = r0 + 49
                    int r1 = r0 % 128
                    $11 = r1
                    r1 = 2
                    int r0 = r0 % r1
                    r3 = 61914(0xf1da, float:8.676E-41)
                    if (r0 != 0) goto L_0x017d
                    byte[] r0 = f12191g
                    int r7 = f12189b
                    java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0061 }
                    r8[r4] = r1     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r29)     // Catch:{ all -> 0x0061 }
                    r8[r2] = r1     // Catch:{ all -> 0x0061 }
                    r1 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                    java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0061 }
                    if (r1 != 0) goto L_0x0157
                    long r11 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0061 }
                    r13 = 0
                    int r1 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                    int r18 = 25 - r1
                    int r1 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0061 }
                    int r1 = r1 >> 16
                    int r3 = r3 - r1
                    char r1 = (char) r3     // Catch:{ all -> 0x0061 }
                    int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0061 }
                    int r3 = r3 >> 16
                    int r3 = r3 + 411
                    byte r7 = (byte) r2     // Catch:{ all -> 0x0061 }
                    int r11 = r7 + 1
                    byte r11 = (byte) r11     // Catch:{ all -> 0x0061 }
                    int r12 = r11 + -1
                    byte r12 = (byte) r12     // Catch:{ all -> 0x0061 }
                    java.lang.String r23 = $$c(r7, r11, r12)     // Catch:{ all -> 0x0061 }
                    r7 = 2
                    java.lang.Class[] r11 = new java.lang.Class[r7]     // Catch:{ all -> 0x0061 }
                    java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0061 }
                    r11[r2] = r7     // Catch:{ all -> 0x0061 }
                    r11[r4] = r7     // Catch:{ all -> 0x0061 }
                    r21 = 1172566895(0x45e3f36f, float:7294.429)
                    r22 = 0
                    r19 = r1
                    r20 = r3
                    r24 = r11
                    java.lang.Object r1 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0061 }
                L_0x0157:
                    java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0061 }
                    java.lang.Object r1 = r1.invoke(r10, r8)     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0061 }
                    int r1 = r1.intValue()     // Catch:{ all -> 0x0061 }
                    byte r0 = r0[r1]
                    long r0 = (long) r0
                    r7 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                    long r0 = r0 / r7
                    int r1 = (int) r0
                    byte r0 = (byte) r1
                    int r1 = f12188a
                    long r11 = (long) r1
                    long r11 = r11 - r7
                    int r1 = (int) r11
                    int r0 = r0 * r1
                L_0x0175:
                    byte r8 = (byte) r0
                L_0x0176:
                    r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                    goto L_0x020d
                L_0x017d:
                    byte[] r0 = f12191g
                    int r1 = f12189b
                    r7 = 2
                    java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0061 }
                    r8[r4] = r1     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r29)     // Catch:{ all -> 0x0061 }
                    r8[r2] = r1     // Catch:{ all -> 0x0061 }
                    r1 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
                    java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0061 }
                    if (r1 != 0) goto L_0x01d4
                    int r1 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0061 }
                    int r1 = r1 >> 16
                    int r18 = 24 - r1
                    int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0061 }
                    int r1 = r1 >> 16
                    int r1 = r1 + r3
                    char r1 = (char) r1     // Catch:{ all -> 0x0061 }
                    int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0061 }
                    int r3 = r3 >> 16
                    int r3 = r3 + 411
                    byte r7 = (byte) r2     // Catch:{ all -> 0x0061 }
                    int r11 = r7 + 1
                    byte r11 = (byte) r11     // Catch:{ all -> 0x0061 }
                    int r12 = r11 + -1
                    byte r12 = (byte) r12     // Catch:{ all -> 0x0061 }
                    java.lang.String r23 = $$c(r7, r11, r12)     // Catch:{ all -> 0x0061 }
                    r7 = 2
                    java.lang.Class[] r11 = new java.lang.Class[r7]     // Catch:{ all -> 0x0061 }
                    java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0061 }
                    r11[r2] = r7     // Catch:{ all -> 0x0061 }
                    r11[r4] = r7     // Catch:{ all -> 0x0061 }
                    r21 = 1172566895(0x45e3f36f, float:7294.429)
                    r22 = 0
                    r19 = r1
                    r20 = r3
                    r24 = r11
                    java.lang.Object r1 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0061 }
                L_0x01d4:
                    java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0061 }
                    java.lang.Object r1 = r1.invoke(r10, r8)     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0061 }
                    int r1 = r1.intValue()     // Catch:{ all -> 0x0061 }
                    byte r0 = r0[r1]
                    long r0 = (long) r0
                    r7 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                    long r0 = r0 ^ r7
                    int r1 = (int) r0
                    byte r0 = (byte) r1
                    int r1 = f12188a
                    long r11 = (long) r1
                    long r11 = r11 ^ r7
                    int r1 = (int) r11
                    int r0 = r0 + r1
                    goto L_0x0175
                L_0x01f2:
                    short[] r0 = j
                    int r1 = f12189b
                    long r7 = (long) r1
                    r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                    long r7 = r7 ^ r11
                    int r1 = (int) r7
                    int r1 = r29 + r1
                    short r0 = r0[r1]
                    long r0 = (long) r0
                    long r0 = r0 ^ r11
                    int r1 = (int) r0
                    short r0 = (short) r1
                    int r1 = f12188a
                    long r7 = (long) r1
                    long r7 = r7 ^ r11
                    int r1 = (int) r7
                    int r0 = r0 + r1
                    short r8 = (short) r0
                L_0x020d:
                    if (r8 <= 0) goto L_0x031e
                    int r0 = r29 + r8
                    r1 = 2
                    int r0 = r0 - r1
                    int r1 = f12189b
                    long r13 = (long) r1
                    long r13 = r13 ^ r11
                    int r1 = (int) r13
                    int r0 = r0 + r1
                    if (r9 == r4) goto L_0x021d
                    r1 = 0
                    goto L_0x021e
                L_0x021d:
                    r1 = 1
                L_0x021e:
                    int r0 = r0 + r1
                    r5.f11806a = r0
                    int r0 = f12192h
                    r1 = 4
                    java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x0061 }
                    r1 = 3
                    r3[r1] = r6     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0061 }
                    r1 = 2
                    r3[r1] = r0     // Catch:{ all -> 0x0061 }
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r26)     // Catch:{ all -> 0x0061 }
                    r3[r4] = r0     // Catch:{ all -> 0x0061 }
                    r3[r2] = r5     // Catch:{ all -> 0x0061 }
                    r0 = 737241846(0x2bf16af6, float:1.7153768E-12)
                    java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0061 }
                    if (r0 != 0) goto L_0x0285
                    r11 = 0
                    int r0 = android.widget.ExpandableListView.getPackedPositionType(r11)     // Catch:{ all -> 0x0061 }
                    int r18 = 24 - r0
                    int r0 = android.graphics.Color.rgb(r2, r2, r2)     // Catch:{ all -> 0x0061 }
                    r1 = 16777216(0x1000000, float:2.3509887E-38)
                    int r0 = r0 + r1
                    char r0 = (char) r0     // Catch:{ all -> 0x0061 }
                    long r13 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0061 }
                    int r1 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                    int r1 = 1179 - r1
                    byte r7 = (byte) r2     // Catch:{ all -> 0x0061 }
                    r9 = 2
                    int r11 = r7 + 2
                    byte r11 = (byte) r11     // Catch:{ all -> 0x0061 }
                    int r12 = r11 + -2
                    byte r9 = (byte) r12     // Catch:{ all -> 0x0061 }
                    java.lang.String r23 = $$c(r7, r11, r9)     // Catch:{ all -> 0x0061 }
                    r7 = 4
                    java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch:{ all -> 0x0061 }
                    java.lang.Class<java.lang.Object> r9 = java.lang.Object.class
                    r7[r2] = r9     // Catch:{ all -> 0x0061 }
                    java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0061 }
                    r7[r4] = r11     // Catch:{ all -> 0x0061 }
                    r12 = 2
                    r7[r12] = r11     // Catch:{ all -> 0x0061 }
                    r11 = 3
                    r7[r11] = r9     // Catch:{ all -> 0x0061 }
                    r21 = -76927272(0xfffffffffb6a2ed8, float:-1.2159476E36)
                    r22 = 0
                    r19 = r0
                    r20 = r1
                    r24 = r7
                    java.lang.Object r0 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0061 }
                L_0x0285:
                    java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0061 }
                    java.lang.Object r0 = r0.invoke(r10, r3)     // Catch:{ all -> 0x0061 }
                    java.lang.StringBuilder r0 = (java.lang.StringBuilder) r0
                    char r1 = r5.f11809e
                    r0.append(r1)
                    char r0 = r5.f11809e
                    r5.f11808d = r0
                    byte[] r0 = f12191g
                    if (r0 == 0) goto L_0x02b8
                    int r1 = r0.length
                    byte[] r3 = new byte[r1]
                    int r7 = $10
                    int r7 = r7 + 67
                    int r7 = r7 % 128
                    $11 = r7
                    r7 = 0
                L_0x02a6:
                    if (r7 >= r1) goto L_0x02b7
                    byte r9 = r0[r7]
                    long r9 = (long) r9
                    r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                    long r9 = r9 ^ r11
                    int r10 = (int) r9
                    byte r9 = (byte) r10
                    r3[r7] = r9
                    int r7 = r7 + r4
                    goto L_0x02a6
                L_0x02b7:
                    r0 = r3
                L_0x02b8:
                    if (r0 == 0) goto L_0x02c4
                    int r0 = $11
                    int r0 = r0 + 65
                    int r0 = r0 % 128
                    $10 = r0
                    r0 = 1
                    goto L_0x02c5
                L_0x02c4:
                    r0 = 0
                L_0x02c5:
                    r5.f11807c = r4
                L_0x02c7:
                    int r1 = r5.f11807c
                    if (r1 >= r8) goto L_0x031e
                    if (r0 == 0) goto L_0x02f1
                    byte[] r1 = f12191g
                    int r3 = r5.f11806a
                    int r7 = r3 + -1
                    r5.f11806a = r7
                    byte r1 = r1[r3]
                    long r9 = (long) r1
                    r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                    long r9 = r9 ^ r11
                    int r1 = (int) r9
                    byte r1 = (byte) r1
                    char r3 = r5.f11808d
                    int r1 = r1 + r27
                    byte r1 = (byte) r1
                    r1 = r1 ^ r25
                    int r3 = r3 + r1
                    char r1 = (char) r3
                    r5.f11809e = r1
                    r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                    goto L_0x030f
                L_0x02f1:
                    short[] r1 = j
                    int r3 = r5.f11806a
                    int r7 = r3 + -1
                    r5.f11806a = r7
                    short r1 = r1[r3]
                    long r9 = (long) r1
                    r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
                    long r9 = r9 ^ r11
                    int r1 = (int) r9
                    short r1 = (short) r1
                    char r3 = r5.f11808d
                    int r1 = r1 + r27
                    short r1 = (short) r1
                    r1 = r1 ^ r25
                    int r3 = r3 + r1
                    char r1 = (char) r3
                    r5.f11809e = r1
                L_0x030f:
                    char r1 = r5.f11809e
                    r6.append(r1)
                    char r1 = r5.f11809e
                    r5.f11808d = r1
                    int r1 = r5.f11807c
                    int r1 = r1 + r4
                    r5.f11807c = r1
                    goto L_0x02c7
                L_0x031e:
                    java.lang.String r0 = r6.toString()
                    r30[r2] = r0
                    return
                L_0x0325:
                    java.lang.Throwable r1 = r0.getCause()
                    if (r1 == 0) goto L_0x032c
                    throw r1
                L_0x032c:
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.of.AnonymousClass4.k(byte, int, short, int, int, java.lang.Object[]):void");
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: byte[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.lang.String} */
            /* JADX WARNING: Code restructure failed: missing block: B:88:0x02dd, code lost:
                throw null;
             */
            /* JADX WARNING: Multi-variable type inference failed */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static void p(java.lang.String r25, int[] r26, int r27, java.lang.String r28, java.lang.Object[] r29) {
                /*
                    r0 = r26
                    r1 = r28
                    r2 = 2
                    r3 = 0
                    r4 = 1
                    int r5 = $10
                    int r5 = r5 + 81
                    int r6 = r5 % 128
                    $11 = r6
                    int r5 = r5 % r2
                    if (r5 == 0) goto L_0x02dc
                    if (r1 == 0) goto L_0x001a
                    java.lang.String r5 = "ISO-8859-1"
                    byte[] r1 = r1.getBytes(r5)
                L_0x001a:
                    byte[] r1 = (byte[]) r1
                    if (r25 == 0) goto L_0x0023
                    char[] r5 = r25.toCharArray()
                    goto L_0x0025
                L_0x0023:
                    r5 = r25
                L_0x0025:
                    char[] r5 = (char[]) r5
                    com.facetec.sdk.hj r7 = new com.facetec.sdk.hj
                    r7.<init>()
                    char[] r8 = f12190f
                    java.lang.String r9 = ""
                    if (r8 == 0) goto L_0x00f6
                    int r12 = r8.length
                    char[] r13 = new char[r12]
                    r14 = 0
                L_0x0036:
                    if (r14 >= r12) goto L_0x00f5
                    int r15 = $10
                    int r15 = r15 + 21
                    int r10 = r15 % 128
                    $11 = r10
                    int r15 = r15 % r2
                    r10 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
                    if (r15 != 0) goto L_0x009e
                    char r11 = r8[r14]
                    java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ all -> 0x0088 }
                    java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch:{ all -> 0x0088 }
                    r15[r3] = r11     // Catch:{ all -> 0x0088 }
                    java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0088 }
                    if (r10 != 0) goto L_0x008b
                    int r10 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x0088 }
                    int r18 = 23 - r10
                    int r10 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ all -> 0x0088 }
                    int r10 = r10 + 7054
                    char r10 = (char) r10     // Catch:{ all -> 0x0088 }
                    int r11 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0088 }
                    byte r11 = (byte) r11     // Catch:{ all -> 0x0088 }
                    int r11 = r11 + 1711
                    byte r2 = (byte) r3     // Catch:{ all -> 0x0088 }
                    r6 = r2 | 10
                    byte r6 = (byte) r6     // Catch:{ all -> 0x0088 }
                    java.lang.String r23 = $$c(r2, r6, r2)     // Catch:{ all -> 0x0088 }
                    java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x0088 }
                    java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0088 }
                    r2[r3] = r6     // Catch:{ all -> 0x0088 }
                    r21 = 327672258(0x1387e1c2, float:3.4301405E-27)
                    r22 = 0
                    r19 = r10
                    r20 = r11
                    r24 = r2
                    java.lang.Object r10 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0088 }
                    goto L_0x008b
                L_0x0088:
                    r0 = move-exception
                    goto L_0x02d4
                L_0x008b:
                    java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0088 }
                    r2 = 0
                    java.lang.Object r6 = r10.invoke(r2, r15)     // Catch:{ all -> 0x0088 }
                    java.lang.Character r6 = (java.lang.Character) r6     // Catch:{ all -> 0x0088 }
                    char r2 = r6.charValue()     // Catch:{ all -> 0x0088 }
                    r13[r14] = r2
                    int r2 = r14 << 1
                    r14 = r2
                    goto L_0x00f2
                L_0x009e:
                    char r2 = r8[r14]
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0088 }
                    java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0088 }
                    r6[r3] = r2     // Catch:{ all -> 0x0088 }
                    java.lang.Object r2 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0088 }
                    if (r2 != 0) goto L_0x00e2
                    int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0088 }
                    int r2 = r2 >> 16
                    int r18 = r2 + 23
                    r10 = 0
                    int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r10)     // Catch:{ all -> 0x0088 }
                    int r2 = 7054 - r2
                    char r2 = (char) r2     // Catch:{ all -> 0x0088 }
                    int r10 = android.view.KeyEvent.keyCodeFromString(r9)     // Catch:{ all -> 0x0088 }
                    int r10 = r10 + 1710
                    byte r11 = (byte) r3     // Catch:{ all -> 0x0088 }
                    r15 = r11 | 10
                    byte r15 = (byte) r15     // Catch:{ all -> 0x0088 }
                    java.lang.String r23 = $$c(r11, r15, r11)     // Catch:{ all -> 0x0088 }
                    java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x0088 }
                    java.lang.Class r15 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0088 }
                    r11[r3] = r15     // Catch:{ all -> 0x0088 }
                    r21 = 327672258(0x1387e1c2, float:3.4301405E-27)
                    r22 = 0
                    r19 = r2
                    r20 = r10
                    r24 = r11
                    java.lang.Object r2 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0088 }
                L_0x00e2:
                    java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0088 }
                    r10 = 0
                    java.lang.Object r2 = r2.invoke(r10, r6)     // Catch:{ all -> 0x0088 }
                    java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0088 }
                    char r2 = r2.charValue()     // Catch:{ all -> 0x0088 }
                    r13[r14] = r2
                    int r14 = r14 + r4
                L_0x00f2:
                    r2 = 2
                    goto L_0x0036
                L_0x00f5:
                    r8 = r13
                L_0x00f6:
                    int r2 = f12193i
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0088 }
                    java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0088 }
                    r6[r3] = r2     // Catch:{ all -> 0x0088 }
                    r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
                    java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0088 }
                    if (r2 != 0) goto L_0x0137
                    int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0088 }
                    int r2 = r2 >> 24
                    int r18 = 24 - r2
                    int r2 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0088 }
                    int r2 = r2 >> 8
                    int r2 = 10665 - r2
                    char r2 = (char) r2     // Catch:{ all -> 0x0088 }
                    int r10 = android.view.View.MeasureSpec.getMode(r3)     // Catch:{ all -> 0x0088 }
                    int r10 = r10 + 237
                    java.lang.String r23 = "D"
                    java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x0088 }
                    java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0088 }
                    r11[r3] = r12     // Catch:{ all -> 0x0088 }
                    r21 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
                    r22 = 0
                    r19 = r2
                    r20 = r10
                    r24 = r11
                    java.lang.Object r2 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0088 }
                L_0x0137:
                    java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0088 }
                    r10 = 0
                    java.lang.Object r2 = r2.invoke(r10, r6)     // Catch:{ all -> 0x0088 }
                    java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0088 }
                    int r2 = r2.intValue()     // Catch:{ all -> 0x0088 }
                    boolean r6 = f12196n
                    r10 = 2077780618(0x7bd86a8a, float:2.247394E36)
                    java.lang.Class<java.lang.Object> r11 = java.lang.Object.class
                    if (r6 == 0) goto L_0x022b
                    int r0 = $11
                    int r0 = r0 + 107
                    int r0 = r0 % 128
                    $10 = r0
                    int r0 = r1.length
                    r7.f11812c = r0
                    char[] r0 = new char[r0]
                    r7.f11811a = r3
                L_0x015c:
                    int r5 = r7.f11811a
                    int r6 = r7.f11812c
                    if (r5 >= r6) goto L_0x0223
                    int r12 = $10
                    int r12 = r12 + 109
                    int r13 = r12 % 128
                    $11 = r13
                    r13 = 2
                    int r12 = r12 % r13
                    if (r12 != 0) goto L_0x01cc
                    int r6 = r6 + r4
                    int r6 = r6 << r5
                    byte r6 = r1[r6]
                    int r6 = r6 / r27
                    char r6 = r8[r6]
                    int r6 = r6 % r2
                    char r6 = (char) r6
                    r0[r5] = r6
                    java.lang.Object[] r5 = new java.lang.Object[r13]     // Catch:{ all -> 0x0088 }
                    r5[r4] = r7     // Catch:{ all -> 0x0088 }
                    r5[r3] = r7     // Catch:{ all -> 0x0088 }
                    java.lang.Object r6 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0088 }
                    if (r6 != 0) goto L_0x01c2
                    int r6 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0088 }
                    int r6 = r6 >> 16
                    int r18 = 24 - r6
                    long r12 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0088 }
                    r14 = 0
                    int r6 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                    int r6 = r6 + -1
                    char r6 = (char) r6     // Catch:{ all -> 0x0088 }
                    long r12 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0088 }
                    int r10 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                    int r10 = 1490 - r10
                    byte r12 = (byte) r3     // Catch:{ all -> 0x0088 }
                    int r13 = r12 + 3
                    byte r13 = (byte) r13     // Catch:{ all -> 0x0088 }
                    int r14 = r13 + -3
                    byte r14 = (byte) r14     // Catch:{ all -> 0x0088 }
                    java.lang.String r23 = $$c(r12, r13, r14)     // Catch:{ all -> 0x0088 }
                    r12 = 2
                    java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0088 }
                    r13[r3] = r11     // Catch:{ all -> 0x0088 }
                    r13[r4] = r11     // Catch:{ all -> 0x0088 }
                    r21 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                    r22 = 0
                    r19 = r6
                    r20 = r10
                    r24 = r13
                    java.lang.Object r6 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0088 }
                L_0x01c2:
                    java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0088 }
                    r10 = 0
                    r6.invoke(r10, r5)     // Catch:{ all -> 0x0088 }
                L_0x01c8:
                    r10 = 2077780618(0x7bd86a8a, float:2.247394E36)
                    goto L_0x015c
                L_0x01cc:
                    int r6 = r6 - r4
                    int r6 = r6 - r5
                    byte r6 = r1[r6]
                    int r6 = r6 + r27
                    char r6 = r8[r6]
                    int r6 = r6 - r2
                    char r6 = (char) r6
                    r0[r5] = r6
                    r5 = 2
                    java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x0088 }
                    r6[r4] = r7     // Catch:{ all -> 0x0088 }
                    r6[r3] = r7     // Catch:{ all -> 0x0088 }
                    r5 = 2077780618(0x7bd86a8a, float:2.247394E36)
                    java.lang.Object r10 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0088 }
                    if (r10 != 0) goto L_0x021c
                    int r5 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x0088 }
                    int r18 = 24 - r5
                    int r5 = android.text.TextUtils.getTrimmedLength(r9)     // Catch:{ all -> 0x0088 }
                    char r5 = (char) r5     // Catch:{ all -> 0x0088 }
                    int r10 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0088 }
                    int r10 = r10 >> 24
                    int r10 = r10 + 1489
                    byte r12 = (byte) r3     // Catch:{ all -> 0x0088 }
                    int r13 = r12 + 3
                    byte r13 = (byte) r13     // Catch:{ all -> 0x0088 }
                    int r14 = r13 + -3
                    byte r14 = (byte) r14     // Catch:{ all -> 0x0088 }
                    java.lang.String r23 = $$c(r12, r13, r14)     // Catch:{ all -> 0x0088 }
                    r12 = 2
                    java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0088 }
                    r13[r3] = r11     // Catch:{ all -> 0x0088 }
                    r13[r4] = r11     // Catch:{ all -> 0x0088 }
                    r21 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                    r22 = 0
                    r19 = r5
                    r20 = r10
                    r24 = r13
                    java.lang.Object r10 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0088 }
                L_0x021c:
                    java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0088 }
                    r5 = 0
                    r10.invoke(r5, r6)     // Catch:{ all -> 0x0088 }
                    goto L_0x01c8
                L_0x0223:
                    java.lang.String r1 = new java.lang.String
                    r1.<init>(r0)
                    r29[r3] = r1
                    return
                L_0x022b:
                    boolean r1 = f12194l
                    if (r1 == 0) goto L_0x02a1
                    int r0 = r5.length
                    r7.f11812c = r0
                    char[] r0 = new char[r0]
                    r7.f11811a = r3
                L_0x0236:
                    int r1 = r7.f11811a
                    int r6 = r7.f11812c
                    if (r1 >= r6) goto L_0x0299
                    int r10 = $11
                    int r10 = r10 + 99
                    int r10 = r10 % 128
                    $10 = r10
                    int r6 = r6 - r4
                    int r6 = r6 - r1
                    char r6 = r5[r6]
                    int r6 = r6 - r27
                    char r6 = r8[r6]
                    int r6 = r6 - r2
                    char r6 = (char) r6
                    r0[r1] = r6
                    r1 = 2
                    java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch:{ all -> 0x0088 }
                    r6[r4] = r7     // Catch:{ all -> 0x0088 }
                    r6[r3] = r7     // Catch:{ all -> 0x0088 }
                    r1 = 2077780618(0x7bd86a8a, float:2.247394E36)
                    java.lang.Object r10 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0088 }
                    if (r10 != 0) goto L_0x0292
                    int r10 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0088 }
                    int r10 = r10 >> 16
                    int r12 = r10 + 24
                    int r10 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0088 }
                    int r10 = r10 >> 16
                    char r13 = (char) r10     // Catch:{ all -> 0x0088 }
                    int r10 = android.os.Process.getGidForName(r9)     // Catch:{ all -> 0x0088 }
                    int r14 = r10 + 1490
                    byte r10 = (byte) r3     // Catch:{ all -> 0x0088 }
                    int r15 = r10 + 3
                    byte r15 = (byte) r15     // Catch:{ all -> 0x0088 }
                    int r1 = r15 + -3
                    byte r1 = (byte) r1     // Catch:{ all -> 0x0088 }
                    java.lang.String r17 = $$c(r10, r15, r1)     // Catch:{ all -> 0x0088 }
                    r1 = 2
                    java.lang.Class[] r10 = new java.lang.Class[r1]     // Catch:{ all -> 0x0088 }
                    r10[r3] = r11     // Catch:{ all -> 0x0088 }
                    r10[r4] = r11     // Catch:{ all -> 0x0088 }
                    r15 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
                    r16 = 0
                    r18 = r10
                    java.lang.Object r10 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0088 }
                L_0x0292:
                    java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0088 }
                    r1 = 0
                    r10.invoke(r1, r6)     // Catch:{ all -> 0x0088 }
                    goto L_0x0236
                L_0x0299:
                    java.lang.String r1 = new java.lang.String
                    r1.<init>(r0)
                    r29[r3] = r1
                    return
                L_0x02a1:
                    int r1 = r0.length
                    r7.f11812c = r1
                    char[] r1 = new char[r1]
                    r7.f11811a = r3
                L_0x02a8:
                    int r5 = r7.f11811a
                    int r6 = r7.f11812c
                    if (r5 >= r6) goto L_0x02be
                    int r6 = r6 - r4
                    int r6 = r6 - r5
                    r6 = r0[r6]
                    int r6 = r6 - r27
                    char r6 = r8[r6]
                    int r6 = r6 - r2
                    char r6 = (char) r6
                    r1[r5] = r6
                    int r5 = r5 + r4
                    r7.f11811a = r5
                    goto L_0x02a8
                L_0x02be:
                    java.lang.String r0 = new java.lang.String
                    r0.<init>(r1)
                    int r1 = $10
                    int r1 = r1 + 35
                    int r2 = r1 % 128
                    $11 = r2
                    r2 = 2
                    int r1 = r1 % r2
                    if (r1 == 0) goto L_0x02d2
                    r29[r3] = r0
                    return
                L_0x02d2:
                    r0 = 0
                    throw r0
                L_0x02d4:
                    java.lang.Throwable r1 = r0.getCause()
                    if (r1 == 0) goto L_0x02db
                    throw r1
                L_0x02db:
                    throw r0
                L_0x02dc:
                    r0 = 0
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.of.AnonymousClass4.p(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
            }

            public final pd b(nr nrVar) {
                int i6 = (f12195m + 47) % 128;
                f12197o = i6;
                pd pdVar = nrVar.f12042b;
                f12195m = (i6 + 21) % 128;
                return pdVar;
            }

            public final IOException c(no noVar, IOException iOException) {
                f12197o = (f12195m + 91) % 128;
                IOException a3 = ((oj) noVar).a(iOException);
                int i6 = f12197o + 85;
                f12195m = i6 % 128;
                if (i6 % 2 != 0) {
                    int i9 = 7 / 0;
                }
                return a3;
            }

            public final void d(nr nrVar, pc pcVar) {
                boolean z9;
                f12197o = (f12195m + 117) % 128;
                if (nr.f12040f || Thread.holdsLock(nrVar)) {
                    if (!nrVar.j) {
                        int i6 = f12195m + 91;
                        f12197o = i6 % 128;
                        if (i6 % 2 == 0) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        nrVar.j = z9;
                        nr.f12039c.execute(nrVar.f12043d);
                    }
                    nrVar.f12041a.add(pcVar);
                    return;
                }
                throw new AssertionError();
            }

            public final pc e(nr nrVar, nm nmVar, pi piVar, ol olVar) {
                int i6 = f12197o + 5;
                f12195m = i6 % 128;
                if (i6 % 2 == 0) {
                    if (!nr.f12040f) {
                        int i9 = f12197o + 9;
                        f12195m = i9 % 128;
                        if (i9 % 2 != 0) {
                            Thread.holdsLock(nrVar);
                            throw null;
                        } else if (!Thread.holdsLock(nrVar)) {
                            throw new AssertionError();
                        }
                    }
                    for (pc next : nrVar.f12041a) {
                        if (next.a(nmVar, olVar)) {
                            f12197o = (f12195m + 3) % 128;
                            piVar.e(next, true);
                            return next;
                        }
                    }
                    return null;
                }
                Executor executor = nr.f12039c;
                throw null;
            }

            public final boolean b(nr nrVar, pc pcVar) {
                if (!nr.f12040f) {
                    f12197o = (f12195m + 27) % 128;
                    if (!Thread.holdsLock(nrVar)) {
                        throw new AssertionError();
                    }
                }
                if (pcVar.f12445f || nrVar.f12044e == 0) {
                    nrVar.f12041a.remove(pcVar);
                    f12197o = (f12195m + 39) % 128;
                    return true;
                }
                nrVar.notifyAll();
                return false;
            }

            public final void a(od.d dVar, String str, String str2) {
                int i6 = f12197o + 117;
                f12195m = i6 % 128;
                if (i6 % 2 == 0) {
                    dVar.b(str, str2);
                    int i9 = f12197o + 7;
                    f12195m = i9 % 128;
                    if (i9 % 2 != 0) {
                        throw null;
                    }
                    return;
                }
                dVar.b(str, str2);
                throw null;
            }

            private static /* synthetic */ Object a(Object[] objArr) {
                AnonymousClass4 r12 = objArr[0];
                nr nrVar = objArr[1];
                nm nmVar = objArr[2];
                pi piVar = objArr[3];
                if (nr.f12040f || Thread.holdsLock(nrVar)) {
                    for (pc next : nrVar.f12041a) {
                        if (next.a(nmVar, (ol) null) && next.e()) {
                            f12195m = (f12197o + 119) % 128;
                            if (next != piVar.b()) {
                                int i6 = f12197o + 115;
                                f12195m = i6 % 128;
                                if (i6 % 2 != 0) {
                                    boolean z9 = pi.f12477i;
                                    throw null;
                                } else if (pi.f12477i || Thread.holdsLock(piVar.f12482a)) {
                                    if (piVar.f12488g == null) {
                                        f12195m = (f12197o + 23) % 128;
                                        if (piVar.f12484c.f12450l.size() == 1) {
                                            Socket e9 = piVar.e(true, false, false);
                                            piVar.f12484c = next;
                                            next.f12450l.add(piVar.f12484c.f12450l.get(0));
                                            return e9;
                                        }
                                    }
                                    throw new IllegalStateException();
                                } else {
                                    throw new AssertionError();
                                }
                            }
                        }
                    }
                    return null;
                }
                throw new AssertionError();
            }

            public final void d(ns nsVar, SSLSocket sSLSocket, boolean z9) {
                String[] strArr;
                String[] strArr2;
                if (nsVar.f12052c != null) {
                    strArr = or.b((Comparator<? super String>) nt.f12064e, sSLSocket.getEnabledCipherSuites(), nsVar.f12052c);
                } else {
                    strArr = sSLSocket.getEnabledCipherSuites();
                }
                if (nsVar.f12054i != null) {
                    int i6 = f12197o + 119;
                    f12195m = i6 % 128;
                    if (i6 % 2 != 0) {
                        strArr2 = or.b((Comparator<? super String>) or.f12342f, sSLSocket.getEnabledProtocols(), nsVar.f12054i);
                        int i9 = 37 / 0;
                    } else {
                        strArr2 = or.b((Comparator<? super String>) or.f12342f, sSLSocket.getEnabledProtocols(), nsVar.f12054i);
                    }
                } else {
                    strArr2 = sSLSocket.getEnabledProtocols();
                }
                String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
                int c9 = or.c(nt.f12064e, supportedCipherSuites, "TLS_FALLBACK_SCSV");
                if (z9) {
                    f12197o = (f12195m + 85) % 128;
                    if (c9 != -1) {
                        strArr = or.a(strArr, supportedCipherSuites[c9]);
                    }
                }
                ns e9 = new ns.a(nsVar).c(strArr).e(strArr2).e();
                String[] strArr3 = e9.f12054i;
                if (strArr3 != null) {
                    sSLSocket.setEnabledProtocols(strArr3);
                }
                String[] strArr4 = e9.f12052c;
                if (strArr4 != null) {
                    sSLSocket.setEnabledCipherSuites(strArr4);
                    f12195m = (f12197o + 117) % 128;
                }
            }

            public final int e(oo.e eVar) {
                int i6 = (f12197o + 53) % 128;
                f12195m = i6;
                int i9 = eVar.f12321b;
                f12197o = (i6 + 19) % 128;
                return i9;
            }

            public final void e(od.d dVar, String str) {
                int indexOf = str.indexOf(":", 1);
                if (indexOf != -1) {
                    int i6 = f12197o + 109;
                    f12195m = i6 % 128;
                    if (i6 % 2 != 0) {
                        dVar.b(str.substring(1, indexOf), str.substring(indexOf % 0));
                    } else {
                        dVar.b(str.substring(0, indexOf), str.substring(indexOf + 1));
                    }
                } else if (!str.startsWith(":")) {
                    dVar.b("", str);
                    f12195m = (f12197o + 77) % 128;
                } else {
                    f12197o = (f12195m + 63) % 128;
                    dVar.b("", str.substring(1));
                }
            }

            public final boolean a(nm nmVar, nm nmVar2) {
                Object[] objArr = {this, nmVar, nmVar2};
                int b9 = FaceTecResultScreenCustomization.b();
                return ((Boolean) a(cd.b(), it.c(), objArr, 204803420, -204803419, is.b(), b9)).booleanValue();
            }

            /* JADX WARNING: Removed duplicated region for block: B:93:0x0d3d A[Catch:{ all -> 0x0d55, all -> 0x0d4b, all -> 0x0d3f, all -> 0x0d26, all -> 0x0d17, all -> 0x0d0c, all -> 0x0d01, all -> 0x0ce9, all -> 0x0d24 }] */
            /* JADX WARNING: Removed duplicated region for block: B:94:0x0d3e A[Catch:{ all -> 0x0d55, all -> 0x0d4b, all -> 0x0d3f, all -> 0x0d26, all -> 0x0d17, all -> 0x0d0c, all -> 0x0d01, all -> 0x0ce9, all -> 0x0d24 }] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public static java.lang.Object[] d(android.content.Context r33, int r34, int r35) {
                /*
                    r0 = r33
                    r1 = r34
                    r2 = r35
                    r10 = 120(0x78, float:1.68E-43)
                    java.lang.Class<java.lang.String> r11 = java.lang.String.class
                    java.lang.String r12 = ""
                    r13 = 3
                    r14 = 4
                    r15 = 2
                    r3 = 0
                    r4 = 0
                    r5 = 1
                    if (r0 != 0) goto L_0x0078
                    java.lang.Object[] r0 = new java.lang.Object[r14]
                    int[] r6 = new int[r5]
                    r0[r4] = r6
                    int[] r6 = new int[r5]
                    r0[r15] = r6
                    int[] r7 = new int[r5]
                    r0[r13] = r7
                    int[] r7 = (int[]) r7
                    r7[r4] = r1
                    int[] r6 = (int[]) r6
                    r6[r4] = r1
                    r0[r5] = r3
                    int r1 = android.os.Process.myPid()
                    int r3 = ~r1
                    r6 = 1021465966(0x3ce2556e, float:0.027628627)
                    r6 = r6 | r3
                    int r6 = ~r6
                    r7 = 50604033(0x3042801, float:3.8837236E-37)
                    r6 = r6 | r7
                    int r6 = r6 * -1188
                    r8 = -1552278181(0xffffffffa37a1d5b, float:-1.35587434E-17)
                    int r6 = r6 + r8
                    r8 = -1021465967(0xffffffffc31daa91, float:-157.66628)
                    r1 = r1 | r8
                    int r1 = ~r1
                    r1 = r1 | r7
                    r7 = 331622759(0x13c42967, float:4.951818E-27)
                    r7 = r7 | r3
                    int r7 = ~r7
                    r1 = r1 | r7
                    int r1 = r1 * 594
                    int r1 = r1 + r6
                    r3 = r3 | r8
                    int r3 = ~r3
                    r6 = 740447240(0x2c225408, float:2.3068231E-12)
                    r3 = r3 | r6
                    r3 = r3 | r7
                    int r3 = r3 * 594
                    int r3 = r3 + r1
                    int r1 = r3 << 1
                    int r1 = r1 - r3
                    r3 = r2 & r1
                    r1 = r1 | r2
                    int r3 = r3 + r1
                    int r1 = r3 << 13
                    int r2 = ~r1
                    r2 = r2 & r3
                    int r3 = ~r3
                    r1 = r1 & r3
                    r1 = r1 | r2
                    int r2 = r1 >>> 17
                    r1 = r1 ^ r2
                    int r2 = r1 << 5
                    r3 = r1 & r2
                    int r3 = ~r3
                    r1 = r1 | r2
                    r1 = r1 & r3
                    r2 = r0[r4]
                    int[] r2 = (int[]) r2
                    r2[r4] = r1
                    return r0
                L_0x0078:
                    r13 = 48
                    int r14 = android.text.TextUtils.indexOf(r12, r13, r4, r4)     // Catch:{ all -> 0x0d49 }
                    int r14 = -r14
                    int r14 = -r14
                    r19 = r14 ^ 100
                    r14 = r14 & 100
                    int r14 = r14 << r5
                    int r14 = r19 + r14
                    byte r14 = (byte) r14     // Catch:{ all -> 0x0d49 }
                    int r19 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0d49 }
                    int r13 = r19 >> 16
                    int r6 = com.facetec.sdk.cd.b()     // Catch:{ all -> 0x0d49 }
                    int r7 = r13 * -963
                    r19 = -1389964268(0xffffffffad26d414, float:-9.483098E-12)
                    int r7 = r7 + r19
                    int r8 = ~r13     // Catch:{ all -> 0x0d49 }
                    r25 = 1763934727(0x69238207, float:1.2354309E25)
                    r19 = r25 ^ r6
                    r20 = r25 & r6
                    r9 = r19 | r20
                    int r9 = ~r9     // Catch:{ all -> 0x0d49 }
                    r19 = r8 ^ r9
                    r8 = r8 & r9
                    r8 = r19 | r8
                    int r8 = r8 * -964
                    int r8 = r8 + r7
                    int r6 = ~r6     // Catch:{ all -> 0x0d49 }
                    r7 = r25 ^ r6
                    r6 = r25 & r6
                    r6 = r6 | r7
                    int r6 = ~r6     // Catch:{ all -> 0x0d49 }
                    r7 = r25 ^ r13
                    r9 = r25 & r13
                    r7 = r7 | r9
                    int r7 = ~r7     // Catch:{ all -> 0x0d49 }
                    r6 = r6 | r7
                    int r6 = r6 * -964
                    r7 = r8 & r6
                    r6 = r6 | r8
                    int r20 = r7 + r6
                    int r6 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0d49 }
                    int r6 = r6 >> 16
                    int r6 = -r6
                    int r6 = ~r6     // Catch:{ all -> 0x0d49 }
                    int r6 = -107 - r6
                    short r6 = (short) r6     // Catch:{ all -> 0x0d49 }
                    int r7 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x0d49 }
                    int r22 = -98 - r7
                    int r7 = android.graphics.Color.alpha(r4)     // Catch:{ all -> 0x0d49 }
                    int r7 = -r7
                    int r7 = -r7
                    int r7 = ~r7     // Catch:{ all -> 0x0d49 }
                    r8 = 1162549579(0x454b194b, float:3249.5808)
                    int r23 = r8 - r7
                    java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0d49 }
                    r19 = r14
                    r21 = r6
                    r24 = r7
                    k(r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0d49 }
                    r6 = r7[r4]     // Catch:{ all -> 0x0d49 }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0d49 }
                    java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0d49 }
                    java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r15)     // Catch:{ all -> 0x0d49 }
                    java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch:{ all -> 0x0d49 }
                    double r7 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r4)     // Catch:{ all -> 0x0d49 }
                    r13 = 0
                    int r9 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
                    int r7 = -r9
                    int r7 = -r7
                    r8 = r7 & 127(0x7f, float:1.78E-43)
                    r7 = r7 | 127(0x7f, float:1.78E-43)
                    int r8 = r8 + r7
                    java.lang.String r7 = ""
                    java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0d49 }
                    p(r3, r3, r8, r7, r9)     // Catch:{ all -> 0x0d49 }
                    r7 = r9[r4]     // Catch:{ all -> 0x0d49 }
                    java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0d49 }
                    java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x0d55 }
                    r8[r4] = r7     // Catch:{ all -> 0x0d55 }
                    int r7 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0d55 }
                    int r7 = r7 >> 16
                    int r7 = ~r7     // Catch:{ all -> 0x0d55 }
                    r9 = 98
                    int r7 = 98 - r7
                    byte r7 = (byte) r7     // Catch:{ all -> 0x0d55 }
                    int r13 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0d55 }
                    int r13 = r13 >> 16
                    int r14 = r13 * 319
                    r19 = 821560296(0x30f803e8, float:1.8045485E-9)
                    r20 = r14 & r19
                    r14 = r14 | r19
                    int r20 = r20 + r14
                    int r14 = ~r13     // Catch:{ all -> 0x0d55 }
                    r19 = r14 ^ r1
                    r14 = r14 & r1
                    r14 = r19 | r14
                    int r14 = ~r14     // Catch:{ all -> 0x0d55 }
                    r19 = r25 ^ r14
                    r14 = r25 & r14
                    r14 = r19 | r14
                    int r14 = r14 * -318
                    r19 = r20 ^ r14
                    r14 = r20 & r14
                    int r14 = r14 << r5
                    int r19 = r19 + r14
                    r14 = r25 | r1
                    int r14 = ~r14     // Catch:{ all -> 0x0d55 }
                    int r9 = ~r1     // Catch:{ all -> 0x0d55 }
                    r20 = r9 ^ r13
                    r21 = r9 & r13
                    r20 = r20 | r21
                    r26 = -1763934728(0xffffffff96dc7df8, float:-3.5622414E-25)
                    r15 = r20 | r26
                    int r15 = ~r15     // Catch:{ all -> 0x0d55 }
                    r14 = r14 | r15
                    int r14 = r14 * 318
                    int r14 = r14 + r19
                    r15 = r25 ^ r9
                    r19 = r25 & r9
                    r15 = r15 | r19
                    r19 = r15 ^ r13
                    r15 = r15 & r13
                    r15 = r19 | r15
                    int r15 = ~r15     // Catch:{ all -> 0x0d55 }
                    r19 = r13 ^ r26
                    r13 = r13 & r26
                    r13 = r19 | r13
                    r19 = r13 ^ r1
                    r13 = r13 & r1
                    r13 = r19 | r13
                    int r13 = ~r13     // Catch:{ all -> 0x0d55 }
                    r19 = r15 ^ r13
                    r13 = r13 & r15
                    r13 = r19 | r13
                    int r13 = r13 * 318
                    int r20 = r13 + r14
                    int r13 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x0d55 }
                    r14 = r13 & -106(0xffffffffffffff96, float:NaN)
                    r13 = r13 | -106(0xffffffffffffff96, float:NaN)
                    int r14 = r14 + r13
                    short r13 = (short) r14     // Catch:{ all -> 0x0d55 }
                    long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0d55 }
                    r21 = -1
                    int r3 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
                    int r3 = -r3
                    int r3 = ~r3     // Catch:{ all -> 0x0d55 }
                    int r22 = -98 - r3
                    int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0d55 }
                    int r3 = r3 >> 16
                    r14 = 1162549580(0x454b194c, float:3249.581)
                    r15 = r3 & r14
                    r3 = r3 | r14
                    int r23 = r15 + r3
                    java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch:{ all -> 0x0d55 }
                    r19 = r7
                    r21 = r13
                    r24 = r3
                    k(r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0d55 }
                    r3 = r3[r4]     // Catch:{ all -> 0x0d55 }
                    java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0d55 }
                    java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0d55 }
                    java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x0d55 }
                    r7[r4] = r11     // Catch:{ all -> 0x0d55 }
                    java.lang.reflect.Constructor r3 = r3.getDeclaredConstructor(r7)     // Catch:{ all -> 0x0d55 }
                    java.lang.Object r3 = r3.newInstance(r8)     // Catch:{ all -> 0x0d55 }
                    r6[r4] = r3     // Catch:{ all -> 0x0d49 }
                    int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0d49 }
                    int r3 = r3 >> 16
                    int r3 = -r3
                    r7 = r3 | -63
                    int r7 = r7 << r5
                    r3 = r3 ^ -63
                    int r7 = r7 - r3
                    byte r3 = (byte) r7     // Catch:{ all -> 0x0d49 }
                    int r7 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0d49 }
                    int r7 = r7 >> 8
                    int r7 = -r7
                    int r7 = -r7
                    int r7 = ~r7     // Catch:{ all -> 0x0d49 }
                    r8 = -1763934768(0xffffffff96dc7dd0, float:-3.5622316E-25)
                    int r20 = r8 - r7
                    int r7 = android.view.View.MeasureSpec.getMode(r4)     // Catch:{ all -> 0x0d49 }
                    int r7 = -r7
                    int r8 = com.facetec.sdk.gd.AnonymousClass18.d()     // Catch:{ all -> 0x0d49 }
                    int r13 = r7 * 51
                    int r13 = r13 + 5929
                    r14 = r7 ^ r8
                    r15 = r7 & r8
                    r14 = r14 | r15
                    int r14 = r14 * -50
                    int r14 = -r14
                    int r14 = -r14
                    r15 = r13 | r14
                    int r15 = r15 << r5
                    r13 = r13 ^ r14
                    int r15 = r15 - r13
                    int r13 = ~r7     // Catch:{ all -> 0x0d49 }
                    r14 = r13 ^ 120(0x78, float:1.68E-43)
                    r13 = r13 & r10
                    r13 = r13 | r14
                    r14 = r13 ^ r8
                    r13 = r13 & r8
                    r13 = r13 | r14
                    int r13 = ~r13     // Catch:{ all -> 0x0d49 }
                    int r14 = ~r8     // Catch:{ all -> 0x0d49 }
                    r19 = r10 ^ r14
                    r14 = r14 & r10
                    r14 = r19 | r14
                    r19 = r14 ^ r7
                    r21 = r14 & r7
                    r5 = r19 | r21
                    int r5 = ~r5     // Catch:{ all -> 0x0d49 }
                    r19 = r13 ^ r5
                    r5 = r5 & r13
                    r5 = r19 | r5
                    int r5 = r5 * 50
                    int r5 = r5 + r15
                    int r13 = ~r14     // Catch:{ all -> 0x0d49 }
                    r14 = r10 ^ r7
                    r10 = r10 & r7
                    r10 = r10 | r14
                    int r10 = ~r10     // Catch:{ all -> 0x0d49 }
                    r14 = r13 ^ r10
                    r10 = r10 & r13
                    r10 = r10 | r14
                    int r8 = ~r8     // Catch:{ all -> 0x0d49 }
                    r13 = r8 ^ r7
                    r7 = r7 & r8
                    r7 = r7 | r13
                    int r7 = ~r7     // Catch:{ all -> 0x0d49 }
                    r8 = r10 ^ r7
                    r7 = r7 & r10
                    r7 = r7 | r8
                    int r7 = r7 * 50
                    r8 = r5 & r7
                    r5 = r5 | r7
                    int r8 = r8 + r5
                    short r5 = (short) r8     // Catch:{ all -> 0x0d49 }
                    int r7 = android.view.KeyEvent.normalizeMetaState(r4)     // Catch:{ all -> 0x0d49 }
                    int r7 = -r7
                    int r7 = -r7
                    r8 = r7 | -98
                    r10 = 1
                    int r8 = r8 << r10
                    r7 = r7 ^ -98
                    int r22 = r8 - r7
                    int r7 = android.os.Process.getThreadPriority(r4)     // Catch:{ all -> 0x0d49 }
                    r8 = r7 & 20
                    r7 = r7 | 20
                    int r8 = r8 + r7
                    int r7 = r8 >> 6
                    r8 = 1162549618(0x454b1972, float:3249.5903)
                    r10 = r7 | r8
                    r13 = 1
                    int r10 = r10 << r13
                    r7 = r7 ^ r8
                    int r23 = r10 - r7
                    java.lang.Object[] r7 = new java.lang.Object[r13]     // Catch:{ all -> 0x0d49 }
                    r19 = r3
                    r21 = r5
                    r24 = r7
                    k(r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0d49 }
                    r3 = r7[r4]     // Catch:{ all -> 0x0d49 }
                    java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0d49 }
                    r5 = 1
                    java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0d4b }
                    r7[r4] = r3     // Catch:{ all -> 0x0d4b }
                    int r3 = android.view.View.resolveSizeAndState(r4, r4, r4)     // Catch:{ all -> 0x0d4b }
                    r8 = r3 | 99
                    int r8 = r8 << r5
                    r3 = r3 ^ 99
                    int r8 = r8 - r3
                    byte r3 = (byte) r8     // Catch:{ all -> 0x0d4b }
                    int r5 = android.view.View.resolveSizeAndState(r4, r4, r4)     // Catch:{ all -> 0x0d4b }
                    int r5 = -r5
                    int r8 = r5 * 765
                    r10 = -583835064(0xffffffffdd336248, float:-8.0787332E17)
                    int r8 = r8 - r10
                    r10 = r9 ^ r5
                    r13 = r9 & r5
                    r10 = r10 | r13
                    int r13 = ~r10     // Catch:{ all -> 0x0d4b }
                    r14 = r13 ^ r26
                    r13 = r13 & r26
                    r13 = r13 | r14
                    int r13 = r13 * 764
                    r14 = r8 ^ r13
                    r8 = r8 & r13
                    r13 = 1
                    int r8 = r8 << r13
                    int r14 = r14 + r8
                    int r8 = ~r5     // Catch:{ all -> 0x0d4b }
                    r13 = r8 ^ r26
                    r15 = r8 & r26
                    r13 = r13 | r15
                    int r13 = ~r13     // Catch:{ all -> 0x0d4b }
                    r15 = r9 ^ r26
                    r19 = r9 & r26
                    r15 = r15 | r19
                    int r15 = ~r15     // Catch:{ all -> 0x0d4b }
                    r19 = r13 ^ r15
                    r13 = r13 & r15
                    r13 = r19 | r13
                    int r13 = r13 * -1528
                    int r13 = r13 + r14
                    r14 = r8 ^ r26
                    r8 = r8 & r26
                    r8 = r8 | r14
                    int r8 = ~r8     // Catch:{ all -> 0x0d4b }
                    r14 = r25 ^ r5
                    r5 = r25 & r5
                    r5 = r5 | r14
                    int r5 = ~r5     // Catch:{ all -> 0x0d4b }
                    r14 = r8 ^ r5
                    r5 = r5 & r8
                    r5 = r5 | r14
                    int r8 = ~r10     // Catch:{ all -> 0x0d4b }
                    r10 = r5 ^ r8
                    r5 = r5 & r8
                    r5 = r5 | r10
                    int r5 = r5 * 764
                    int r5 = -r5
                    int r5 = -r5
                    r8 = r13 ^ r5
                    r5 = r5 & r13
                    r10 = 1
                    int r5 = r5 << r10
                    int r20 = r8 + r5
                    int r5 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0d4b }
                    int r5 = r5 >> 16
                    int r5 = -r5
                    r8 = r5 ^ -106(0xffffffffffffff96, float:NaN)
                    r5 = r5 & -106(0xffffffffffffff96, float:NaN)
                    int r5 = r5 << r10
                    int r8 = r8 + r5
                    short r5 = (short) r8     // Catch:{ all -> 0x0d4b }
                    int r8 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ all -> 0x0d4b }
                    int r22 = -98 - r8
                    int r8 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0d4b }
                    int r8 = r8 >> 16
                    int r10 = r8 * 989
                    r13 = -680167428(0xffffffffd77577fc, float:-2.69895678E14)
                    r14 = r10 | r13
                    r15 = 1
                    int r14 = r14 << r15
                    r10 = r10 ^ r13
                    int r14 = r14 - r10
                    int r10 = ~r1     // Catch:{ all -> 0x0d4b }
                    r13 = -1162549581(0xffffffffbab4e6b3, float:-0.0013801664)
                    r15 = r13 | r10
                    r13 = r15 ^ r8
                    r15 = r15 & r8
                    r13 = r13 | r15
                    int r13 = ~r13     // Catch:{ all -> 0x0d4b }
                    r15 = 1162549580(0x454b194c, float:3249.581)
                    r19 = r8 ^ r15
                    r21 = r8 & r15
                    r19 = r19 | r21
                    r21 = r19 ^ r1
                    r19 = r19 & r1
                    r4 = r21 | r19
                    int r4 = ~r4     // Catch:{ all -> 0x0d4b }
                    r19 = r13 ^ r4
                    r4 = r4 & r13
                    r4 = r19 | r4
                    int r4 = r4 * 988
                    int r4 = r4 + r14
                    r13 = -1162549581(0xffffffffbab4e6b3, float:-0.0013801664)
                    r14 = r8 ^ r13
                    r19 = r8 & r13
                    r14 = r14 | r19
                    int r14 = r14 * -988
                    r19 = r4 | r14
                    r21 = 1
                    int r19 = r19 << 1
                    r4 = r4 ^ r14
                    int r19 = r19 - r4
                    int r4 = ~r8     // Catch:{ all -> 0x0d4b }
                    r14 = r4 ^ r13
                    r4 = r4 & r13
                    r4 = r4 | r14
                    int r4 = ~r4     // Catch:{ all -> 0x0d4b }
                    r14 = r13 ^ r1
                    r13 = r13 & r1
                    r13 = r13 | r14
                    int r13 = ~r13     // Catch:{ all -> 0x0d4b }
                    r14 = r4 ^ r13
                    r4 = r4 & r13
                    r4 = r4 | r14
                    r8 = r8 | r9
                    r13 = r8 ^ r15
                    r8 = r8 & r15
                    r8 = r8 | r13
                    int r8 = ~r8     // Catch:{ all -> 0x0d4b }
                    r13 = r4 ^ r8
                    r4 = r4 & r8
                    r4 = r4 | r13
                    int r4 = r4 * 988
                    int r23 = r4 + r19
                    r4 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x0d4b }
                    r19 = r3
                    r21 = r5
                    r24 = r8
                    k(r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0d4b }
                    r3 = 0
                    r4 = r8[r3]     // Catch:{ all -> 0x0d4b }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0d4b }
                    java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x0d4b }
                    r5 = 1
                    java.lang.Class[] r8 = new java.lang.Class[r5]     // Catch:{ all -> 0x0d4b }
                    r8[r3] = r11     // Catch:{ all -> 0x0d4b }
                    java.lang.reflect.Constructor r3 = r4.getDeclaredConstructor(r8)     // Catch:{ all -> 0x0d4b }
                    java.lang.Object r3 = r3.newInstance(r7)     // Catch:{ all -> 0x0d4b }
                    r6[r5] = r3     // Catch:{ all -> 0x0d49 }
                    int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0d3f }
                    int r3 = r3 >> 16
                    int r3 = -r3
                    int r3 = ~r3     // Catch:{ all -> 0x0d3f }
                    int r3 = 126 - r3
                    java.lang.String r4 = ""
                    java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x0d3f }
                    r5 = 0
                    p(r5, r5, r3, r4, r7)     // Catch:{ all -> 0x0d3f }
                    r3 = 0
                    r4 = r7[r3]     // Catch:{ all -> 0x0d3f }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0d3f }
                    java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x0d3f }
                    int r5 = android.text.TextUtils.getCapsMode(r12, r3, r3)     // Catch:{ all -> 0x0d3f }
                    int r5 = -r5
                    r7 = r5 ^ -29
                    r5 = r5 & -29
                    r8 = 1
                    int r5 = r5 << r8
                    int r7 = r7 + r5
                    byte r5 = (byte) r7     // Catch:{ all -> 0x0d3f }
                    int r7 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x0d3f }
                    int r3 = -r7
                    int r3 = -r3
                    r7 = -1763934731(0xffffffff96dc7df5, float:-3.5622407E-25)
                    r13 = r3 | r7
                    int r13 = r13 << r8
                    r3 = r3 ^ r7
                    int r20 = r13 - r3
                    int r3 = android.view.MotionEvent.axisFromString(r12)     // Catch:{ all -> 0x0d3f }
                    r7 = r3 & 117(0x75, float:1.64E-43)
                    r3 = r3 | 117(0x75, float:1.64E-43)
                    int r7 = r7 + r3
                    short r3 = (short) r7     // Catch:{ all -> 0x0d3f }
                    int r7 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0d3f }
                    int r7 = r7 >> 16
                    int r7 = -r7
                    int r8 = com.facetec.sdk.fp.e.a()     // Catch:{ all -> 0x0d3f }
                    int r13 = r7 * -559
                    r14 = -54978(0xffffffffffff293e, float:NaN)
                    int r13 = r13 + r14
                    int r14 = ~r8     // Catch:{ all -> 0x0d3f }
                    r15 = r14 | r7
                    int r15 = ~r15     // Catch:{ all -> 0x0d3f }
                    int r15 = r15 * -560
                    int r15 = r15 + r13
                    r13 = 97
                    r19 = r13 ^ r7
                    r21 = r13 & r7
                    r19 = r19 | r21
                    r21 = r19 ^ r8
                    r8 = r19 & r8
                    r8 = r21 | r8
                    int r8 = ~r8     // Catch:{ all -> 0x0d3f }
                    int r8 = r8 * -560
                    int r8 = -r8
                    int r8 = -r8
                    r19 = r15 & r8
                    r8 = r8 | r15
                    int r19 = r19 + r8
                    int r7 = ~r7     // Catch:{ all -> 0x0d3f }
                    r8 = r7 ^ -98
                    r7 = r7 & -98
                    r7 = r7 | r8
                    int r7 = ~r7     // Catch:{ all -> 0x0d3f }
                    r8 = r14 ^ -98
                    r14 = r14 & -98
                    r8 = r8 | r14
                    int r8 = ~r8     // Catch:{ all -> 0x0d3f }
                    r14 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r14
                    int r7 = r7 * 560
                    int r7 = -r7
                    int r7 = -r7
                    r8 = r19 ^ r7
                    r7 = r19 & r7
                    r14 = 1
                    int r7 = r7 << r14
                    int r22 = r8 + r7
                    r7 = 0
                    int r14 = android.widget.ExpandableListView.getPackedPositionGroup(r7)     // Catch:{ all -> 0x0d3f }
                    int r15 = r14 * 673
                    r19 = 2063917137(0x7b04e051, float:6.899329E35)
                    r21 = r15 & r19
                    r15 = r15 | r19
                    int r21 = r21 + r15
                    r15 = r14 ^ r1
                    r19 = r14 & r1
                    r15 = r15 | r19
                    int r15 = ~r15     // Catch:{ all -> 0x0d3f }
                    r19 = 1162549649(0x454b1991, float:3249.598)
                    r23 = r15 ^ r19
                    r15 = r15 & r19
                    r15 = r23 | r15
                    int r15 = r15 * 672
                    int r15 = -r15
                    int r15 = -r15
                    r23 = r21 & r15
                    r15 = r21 | r15
                    int r23 = r23 + r15
                    int r15 = ~r14     // Catch:{ all -> 0x0d3f }
                    r21 = r15 ^ r9
                    r15 = r15 & r9
                    r15 = r21 | r15
                    int r15 = ~r15     // Catch:{ all -> 0x0d3f }
                    r21 = r1 ^ r19
                    r19 = r1 & r19
                    r13 = r21 | r19
                    int r13 = ~r13     // Catch:{ all -> 0x0d3f }
                    r13 = r13 | r15
                    int r13 = r13 * -672
                    int r13 = -r13
                    int r13 = -r13
                    r15 = r23 ^ r13
                    r13 = r23 & r13
                    r19 = 1
                    int r13 = r13 << 1
                    int r15 = r15 + r13
                    r13 = -1162549650(0xffffffffbab4e66e, float:-0.0013801584)
                    r19 = r13 ^ r9
                    r13 = r13 & r9
                    r13 = r19 | r13
                    int r13 = ~r13     // Catch:{ all -> 0x0d3f }
                    r19 = -1162549650(0xffffffffbab4e66e, float:-0.0013801584)
                    r21 = r19 ^ r14
                    r14 = r19 & r14
                    r14 = r21 | r14
                    int r14 = ~r14     // Catch:{ all -> 0x0d3f }
                    r19 = r13 ^ r14
                    r13 = r13 & r14
                    r13 = r19 | r13
                    int r13 = r13 * 672
                    int r13 = ~r13     // Catch:{ all -> 0x0d3f }
                    int r15 = r15 - r13
                    r13 = 1
                    int r23 = r15 + -1
                    java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0d3f }
                    r19 = r5
                    r21 = r3
                    r24 = r14
                    k(r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x0d3f }
                    r3 = 0
                    r5 = r14[r3]     // Catch:{ all -> 0x0d3f }
                    java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0d3f }
                    r3 = 0
                    java.lang.reflect.Method r4 = r4.getMethod(r5, r3)     // Catch:{ all -> 0x0d3f }
                    java.lang.Object r4 = r4.invoke(r0, r3)     // Catch:{ all -> 0x0d3f }
                    int r3 = android.text.TextUtils.getTrimmedLength(r12)     // Catch:{ all -> 0x0d35 }
                    int r3 = -r3
                    int r3 = -r3
                    int r3 = ~r3     // Catch:{ all -> 0x0d35 }
                    int r3 = 126 - r3
                    java.lang.String r5 = ""
                    r13 = 1
                    java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0d35 }
                    r13 = 0
                    p(r13, r13, r3, r5, r14)     // Catch:{ all -> 0x0d35 }
                    r3 = 0
                    r5 = r14[r3]     // Catch:{ all -> 0x0d35 }
                    java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0d35 }
                    java.lang.Class r3 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x0d35 }
                    float r5 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0d35 }
                    r13 = 0
                    int r5 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
                    int r5 = -r5
                    int r13 = com.facetec.sdk.gd.AnonymousClass25.b()     // Catch:{ all -> 0x0d35 }
                    int r14 = r5 * -589
                    r15 = r14 & -1773(0xfffffffffffff913, float:NaN)
                    r14 = r14 | -1773(0xfffffffffffff913, float:NaN)
                    int r15 = r15 + r14
                    int r14 = ~r13
                    r19 = 2
                    r20 = r19 ^ r14
                    r21 = r19 & r14
                    r7 = r20 | r21
                    int r7 = ~r7
                    r8 = r19 ^ r5
                    r20 = r19 & r5
                    r8 = r8 | r20
                    int r8 = ~r8
                    r19 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r19 | r7
                    int r8 = ~r13
                    r2 = r8 | r5
                    r19 = r6
                    int r6 = ~r2
                    r20 = r7 ^ r6
                    r6 = r6 & r7
                    r6 = r20 | r6
                    int r7 = ~r5
                    r20 = r7 ^ -3
                    r21 = r7 & -3
                    r20 = r20 | r21
                    r13 = r20 | r13
                    int r13 = ~r13
                    r20 = r6 ^ r13
                    r6 = r6 & r13
                    r6 = r20 | r6
                    int r6 = r6 * 590
                    int r6 = r6 + r15
                    r13 = 2
                    r15 = r13 ^ r8
                    r20 = r13 & r8
                    r15 = r15 | r20
                    int r15 = ~r15
                    r20 = r13 ^ r5
                    r5 = r5 & r13
                    r5 = r20 | r5
                    int r5 = ~r5
                    r5 = r5 | r15
                    int r2 = ~r2
                    r2 = r2 | r5
                    int r2 = r2 * -1180
                    int r2 = -r2
                    int r2 = -r2
                    r5 = r6 | r2
                    r13 = 1
                    int r5 = r5 << r13
                    r2 = r2 ^ r6
                    int r5 = r5 - r2
                    r2 = r7 ^ r8
                    r6 = r7 & r8
                    r2 = r2 | r6
                    int r2 = ~r2
                    r6 = r14 ^ -3
                    r7 = r14 & -3
                    r6 = r6 | r7
                    int r6 = ~r6
                    r7 = r2 ^ r6
                    r2 = r2 & r6
                    r2 = r2 | r7
                    int r2 = r2 * 590
                    int r2 = -r2
                    int r2 = -r2
                    int r2 = ~r2
                    int r5 = r5 - r2
                    r2 = 1
                    int r5 = r5 - r2
                    byte r5 = (byte) r5
                    r6 = 0
                    int r7 = android.text.TextUtils.getCapsMode(r12, r6, r6)     // Catch:{ all -> 0x0d31 }
                    r6 = -1763934731(0xffffffff96dc7df5, float:-3.5622407E-25)
                    int r28 = r6 - r7
                    r6 = 0
                    int r8 = android.widget.ExpandableListView.getPackedPositionChild(r6)     // Catch:{ all -> 0x0d31 }
                    int r6 = -r8
                    r7 = r6 | -14
                    int r7 = r7 << r2
                    r2 = r6 ^ -14
                    int r7 = r7 - r2
                    short r2 = (short) r7     // Catch:{ all -> 0x0d31 }
                    r6 = 0
                    int r7 = android.view.View.resolveSizeAndState(r6, r6, r6)     // Catch:{ all -> 0x0d31 }
                    int r6 = -r7
                    int r6 = -r6
                    r7 = r6 & -98
                    r6 = r6 | -98
                    int r30 = r7 + r6
                    int r6 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0d31 }
                    int r6 = r6 >> 16
                    int r6 = -r6
                    r7 = 1162549666(0x454b19a2, float:3249.602)
                    r8 = r6 ^ r7
                    r6 = r6 & r7
                    r7 = 1
                    int r6 = r6 << r7
                    int r31 = r8 + r6
                    java.lang.Object[] r6 = new java.lang.Object[r7]     // Catch:{ all -> 0x0d31 }
                    r27 = r5
                    r29 = r2
                    r32 = r6
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0d31 }
                    r2 = 0
                    r5 = r6[r2]     // Catch:{ all -> 0x0d31 }
                    java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0d31 }
                    r2 = 0
                    java.lang.reflect.Method r3 = r3.getMethod(r5, r2)     // Catch:{ all -> 0x0d31 }
                    java.lang.Object r0 = r3.invoke(r0, r2)     // Catch:{ all -> 0x0d31 }
                    r2 = 2
                    java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x0d26 }
                    r2 = 64
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0d26 }
                    r5 = 1
                    r3[r5] = r2     // Catch:{ all -> 0x0d26 }
                    r2 = 0
                    r3[r2] = r0     // Catch:{ all -> 0x0d26 }
                    int r0 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0d26 }
                    int r0 = r0 >> 16
                    int r0 = -r0
                    r2 = r0 | 7
                    int r2 = r2 << r5
                    r0 = r0 ^ 7
                    int r2 = r2 - r0
                    byte r0 = (byte) r2     // Catch:{ all -> 0x0d26 }
                    r2 = 0
                    double r5 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r2)     // Catch:{ all -> 0x0d26 }
                    r7 = 0
                    r13 = -1763934737(0xffffffff96dc7def, float:-3.5622392E-25)
                    int r14 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    int r28 = r13 - r14
                    int r5 = android.view.KeyEvent.getDeadChar(r2, r2)     // Catch:{ all -> 0x0d26 }
                    int r5 = -r5
                    int r5 = -r5
                    int r5 = ~r5     // Catch:{ all -> 0x0d26 }
                    int r5 = -62 - r5
                    short r5 = (short) r5     // Catch:{ all -> 0x0d26 }
                    int r6 = android.os.Process.getThreadPriority(r2)     // Catch:{ all -> 0x0d26 }
                    r2 = r6 | 20
                    r7 = 1
                    int r2 = r2 << r7
                    r6 = r6 ^ 20
                    int r2 = r2 - r6
                    int r2 = r2 >> 6
                    r6 = r2 & -98
                    r2 = r2 | -98
                    int r30 = r6 + r2
                    int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0d26 }
                    int r2 = r2 >> 16
                    int r6 = r2 * -661
                    r7 = 353807504(0x1516ac90, float:3.0428387E-26)
                    r8 = r6 | r7
                    r13 = 1
                    int r8 = r8 << r13
                    r6 = r6 ^ r7
                    int r8 = r8 - r6
                    int r6 = ~r2     // Catch:{ all -> 0x0d26 }
                    r7 = -1162549681(0xffffffffbab4e64f, float:-0.0013801547)
                    r6 = r6 | r7
                    int r6 = ~r6     // Catch:{ all -> 0x0d26 }
                    r6 = r6 | r10
                    int r6 = r6 * 1324
                    int r6 = -r6
                    int r6 = -r6
                    r7 = r8 | r6
                    r13 = 1
                    int r7 = r7 << r13
                    r6 = r6 ^ r8
                    int r7 = r7 - r6
                    r6 = r2 ^ r1
                    r8 = r2 & r1
                    r6 = r6 | r8
                    int r6 = ~r6     // Catch:{ all -> 0x0d26 }
                    r8 = 1162549680(0x454b19b0, float:3249.6055)
                    r13 = r1 ^ r8
                    r14 = r1 & r8
                    r13 = r13 | r14
                    int r13 = ~r13     // Catch:{ all -> 0x0d26 }
                    r14 = r6 ^ r13
                    r6 = r6 & r13
                    r6 = r6 | r14
                    int r6 = r6 * -1324
                    int r6 = r6 + r7
                    int r7 = ~r2     // Catch:{ all -> 0x0d26 }
                    r13 = r7 ^ r8
                    r7 = r7 & r8
                    r7 = r7 | r13
                    int r7 = ~r7     // Catch:{ all -> 0x0d26 }
                    r8 = -1162549681(0xffffffffbab4e64f, float:-0.0013801547)
                    r13 = r8 ^ r2
                    r2 = r2 & r8
                    r2 = r2 | r13
                    int r2 = ~r2     // Catch:{ all -> 0x0d26 }
                    r2 = r2 | r7
                    int r2 = r2 * 662
                    int r2 = ~r2     // Catch:{ all -> 0x0d26 }
                    int r6 = r6 - r2
                    r2 = 1
                    int r31 = r6 + -1
                    java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch:{ all -> 0x0d26 }
                    r27 = r0
                    r29 = r5
                    r32 = r6
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0d26 }
                    r2 = 0
                    r0 = r6[r2]     // Catch:{ all -> 0x0d26 }
                    java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0d26 }
                    java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x0d26 }
                    long r5 = android.widget.ExpandableListView.getPackedPositionForGroup(r2)     // Catch:{ all -> 0x0d26 }
                    r7 = 0
                    int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                    int r2 = -r2
                    int r2 = -r2
                    r5 = r2 ^ -66
                    r2 = r2 & -66
                    r6 = 1
                    int r2 = r2 << r6
                    int r5 = r5 + r2
                    byte r2 = (byte) r5     // Catch:{ all -> 0x0d26 }
                    float r5 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0d26 }
                    r6 = 0
                    int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
                    r6 = -1763934731(0xffffffff96dc7df5, float:-3.5622407E-25)
                    int r28 = r5 + r6
                    int r5 = android.os.Process.myPid()     // Catch:{ all -> 0x0d26 }
                    r6 = 22
                    int r5 = r5 >> r6
                    int r5 = -r5
                    int r5 = ~r5     // Catch:{ all -> 0x0d26 }
                    int r5 = 31 - r5
                    short r5 = (short) r5     // Catch:{ all -> 0x0d26 }
                    r6 = 0
                    int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)     // Catch:{ all -> 0x0d26 }
                    int r6 = -r7
                    int r6 = ~r6     // Catch:{ all -> 0x0d26 }
                    int r30 = -99 - r6
                    int r6 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0d26 }
                    int r6 = r6 >> 16
                    int r6 = -r6
                    int r7 = r6 * -661
                    r8 = 353785691(0x1516575b, float:3.036117E-26)
                    r13 = r7 | r8
                    r14 = 1
                    int r13 = r13 << r14
                    r7 = r7 ^ r8
                    int r13 = r13 - r7
                    int r7 = ~r6     // Catch:{ all -> 0x0d26 }
                    r8 = -1162549714(0xffffffffbab4e62e, float:-0.0013801509)
                    r14 = r7 ^ r8
                    r15 = r7 & r8
                    r14 = r14 | r15
                    int r14 = ~r14     // Catch:{ all -> 0x0d26 }
                    r15 = r9 ^ r14
                    r14 = r14 & r9
                    r14 = r14 | r15
                    int r14 = r14 * 1324
                    int r14 = -r14
                    int r14 = -r14
                    int r14 = ~r14     // Catch:{ all -> 0x0d26 }
                    int r13 = r13 - r14
                    r14 = 1
                    int r13 = r13 - r14
                    r14 = r6 | r1
                    int r14 = ~r14     // Catch:{ all -> 0x0d26 }
                    r15 = 1162549713(0x454b19d1, float:3249.6135)
                    r20 = r1 ^ r15
                    r21 = r1 & r15
                    r8 = r20 | r21
                    int r8 = ~r8     // Catch:{ all -> 0x0d26 }
                    r20 = r14 ^ r8
                    r8 = r8 & r14
                    r8 = r20 | r8
                    int r8 = r8 * -1324
                    r14 = r13 ^ r8
                    r8 = r8 & r13
                    r13 = 1
                    int r8 = r8 << r13
                    int r14 = r14 + r8
                    r7 = r7 | r15
                    int r7 = ~r7     // Catch:{ all -> 0x0d26 }
                    r8 = -1162549714(0xffffffffbab4e62e, float:-0.0013801509)
                    r13 = r8 ^ r6
                    r6 = r6 & r8
                    r6 = r6 | r13
                    int r6 = ~r6     // Catch:{ all -> 0x0d26 }
                    r8 = r7 ^ r6
                    r6 = r6 & r7
                    r6 = r6 | r8
                    int r6 = r6 * 662
                    int r6 = -r6
                    int r6 = -r6
                    r7 = r14 | r6
                    r8 = 1
                    int r7 = r7 << r8
                    r6 = r6 ^ r14
                    int r31 = r7 - r6
                    java.lang.Object[] r6 = new java.lang.Object[r8]     // Catch:{ all -> 0x0d26 }
                    r27 = r2
                    r29 = r5
                    r32 = r6
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0d26 }
                    r2 = 0
                    r5 = r6[r2]     // Catch:{ all -> 0x0d26 }
                    java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0d26 }
                    r6 = 2
                    java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch:{ all -> 0x0d26 }
                    r6[r2] = r11     // Catch:{ all -> 0x0d26 }
                    java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0d26 }
                    r7 = 1
                    r6[r7] = r2     // Catch:{ all -> 0x0d26 }
                    java.lang.reflect.Method r0 = r0.getMethod(r5, r6)     // Catch:{ all -> 0x0d26 }
                    java.lang.Object r0 = r0.invoke(r4, r3)     // Catch:{ all -> 0x0d26 }
                    int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0d22 }
                    int r2 = r2 >> 16
                    int r3 = r2 * 530
                    int r3 = ~r3     // Catch:{ all -> 0x0d22 }
                    int r3 = 1057 - r3
                    r4 = r3 ^ -12190(0xffffffffffffd062, float:NaN)
                    r3 = r3 & -12190(0xffffffffffffd062, float:NaN)
                    r5 = 1
                    int r3 = r3 << r5
                    int r4 = r4 + r3
                    r3 = r10 | r2
                    int r3 = ~r3     // Catch:{ all -> 0x0d22 }
                    r5 = r2 ^ -23
                    r6 = r2 & -23
                    r5 = r5 | r6
                    int r5 = ~r5     // Catch:{ all -> 0x0d22 }
                    r6 = r3 ^ r5
                    r3 = r3 & r5
                    r3 = r3 | r6
                    int r3 = r3 * 529
                    r5 = r4 & r3
                    r3 = r3 | r4
                    int r5 = r5 + r3
                    r2 = r2 | r1
                    int r2 = ~r2     // Catch:{ all -> 0x0d22 }
                    r3 = 22
                    r4 = r3 ^ r2
                    r2 = r2 & r3
                    r2 = r2 | r4
                    int r2 = r2 * 529
                    int r2 = -r2
                    int r2 = -r2
                    r3 = r5 | r2
                    r4 = 1
                    int r3 = r3 << r4
                    r2 = r2 ^ r5
                    int r3 = r3 - r2
                    byte r2 = (byte) r3     // Catch:{ all -> 0x0d22 }
                    int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0d22 }
                    int r3 = r3 >> 16
                    int r3 = -r3
                    int r4 = com.facetec.sdk.gd.AnonymousClass25.b()     // Catch:{ all -> 0x0d22 }
                    int r5 = r3 * -337
                    r6 = 973421699(0x3a053c83, float:5.0825643E-4)
                    int r5 = r5 - r6
                    int r6 = ~r3     // Catch:{ all -> 0x0d22 }
                    int r7 = ~r4     // Catch:{ all -> 0x0d22 }
                    r8 = r6 ^ r7
                    r6 = r6 & r7
                    r6 = r6 | r8
                    int r6 = ~r6     // Catch:{ all -> 0x0d22 }
                    r7 = 1763934736(0x69238210, float:1.235432E25)
                    r8 = r7 ^ r3
                    r7 = r7 & r3
                    r7 = r7 | r8
                    int r7 = ~r7     // Catch:{ all -> 0x0d22 }
                    r8 = r6 ^ r7
                    r6 = r6 & r7
                    r6 = r6 | r8
                    r7 = r3 | r4
                    int r7 = ~r7     // Catch:{ all -> 0x0d22 }
                    r8 = r6 ^ r7
                    r6 = r6 & r7
                    r6 = r6 | r8
                    int r6 = r6 * -338
                    r7 = r5 & r6
                    r5 = r5 | r6
                    int r7 = r7 + r5
                    int r5 = ~r3     // Catch:{ all -> 0x0d22 }
                    r6 = -1763934737(0xffffffff96dc7def, float:-3.5622392E-25)
                    r8 = r5 ^ r6
                    r10 = r5 & r6
                    r8 = r8 | r10
                    int r8 = ~r8     // Catch:{ all -> 0x0d22 }
                    int r8 = r8 * 338
                    int r8 = -r8
                    int r8 = -r8
                    r10 = r7 & r8
                    r7 = r7 | r8
                    int r10 = r10 + r7
                    int r7 = ~r4     // Catch:{ all -> 0x0d22 }
                    r5 = r5 | r7
                    int r5 = ~r5     // Catch:{ all -> 0x0d22 }
                    r7 = r3 ^ r6
                    r3 = r3 & r6
                    r3 = r3 | r7
                    r6 = r3 ^ r4
                    r3 = r3 & r4
                    r3 = r3 | r6
                    int r3 = ~r3     // Catch:{ all -> 0x0d22 }
                    r4 = r5 ^ r3
                    r3 = r3 & r5
                    r3 = r3 | r4
                    int r3 = r3 * 338
                    int r3 = -r3
                    int r3 = -r3
                    int r3 = ~r3     // Catch:{ all -> 0x0d22 }
                    int r10 = r10 - r3
                    r3 = 1
                    int r28 = r10 + -1
                    long r3 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0d22 }
                    r5 = 0
                    int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    int r3 = -r7
                    int r4 = com.facetec.sdk.cd.b()     // Catch:{ all -> 0x0d22 }
                    int r5 = r3 * -721
                    r6 = -53354(0xffffffffffff2f96, float:NaN)
                    r7 = r5 ^ r6
                    r5 = r5 & r6
                    r6 = 1
                    int r5 = r5 << r6
                    int r7 = r7 + r5
                    int r5 = ~r4     // Catch:{ all -> 0x0d22 }
                    int r6 = ~r3     // Catch:{ all -> 0x0d22 }
                    r8 = -75
                    r10 = r6 ^ -75
                    r13 = r6 & -75
                    r8 = r10 | r13
                    int r8 = ~r8     // Catch:{ all -> 0x0d22 }
                    r10 = r5 ^ r8
                    r5 = r5 & r8
                    r5 = r5 | r10
                    r8 = r3 ^ 74
                    r10 = r3 & 74
                    r8 = r8 | r10
                    int r8 = ~r8     // Catch:{ all -> 0x0d22 }
                    r10 = r5 ^ r8
                    r5 = r5 & r8
                    r5 = r5 | r10
                    int r5 = r5 * 1444
                    int r5 = r5 + r7
                    r7 = r3 ^ r4
                    r10 = r3 & r4
                    r7 = r7 | r10
                    int r7 = ~r7     // Catch:{ all -> 0x0d22 }
                    r10 = r8 ^ r7
                    r7 = r7 & r8
                    r7 = r7 | r10
                    r8 = r4 ^ 74
                    r4 = r4 & 74
                    r4 = r4 | r8
                    int r4 = ~r4     // Catch:{ all -> 0x0d22 }
                    r8 = r7 ^ r4
                    r4 = r4 & r7
                    r4 = r4 | r8
                    int r4 = r4 * -1444
                    r7 = r5 ^ r4
                    r4 = r4 & r5
                    r5 = 1
                    int r4 = r4 << r5
                    int r7 = r7 + r4
                    r4 = r6 ^ 74
                    r5 = r6 & 74
                    r4 = r4 | r5
                    int r4 = ~r4     // Catch:{ all -> 0x0d22 }
                    r5 = -75
                    r6 = r5 ^ r3
                    r3 = r3 & r5
                    r3 = r3 | r6
                    int r3 = ~r3     // Catch:{ all -> 0x0d22 }
                    r5 = r4 ^ r3
                    r3 = r3 & r4
                    r3 = r3 | r5
                    int r3 = r3 * 722
                    int r3 = -r3
                    int r3 = -r3
                    r4 = r7 | r3
                    r5 = 1
                    int r4 = r4 << r5
                    r3 = r3 ^ r7
                    int r4 = r4 - r3
                    short r3 = (short) r4     // Catch:{ all -> 0x0d22 }
                    r4 = 0
                    int r6 = android.graphics.Color.argb(r4, r4, r4, r4)     // Catch:{ all -> 0x0d22 }
                    int r6 = -r6
                    r7 = r6 | -98
                    int r7 = r7 << r5
                    r6 = r6 ^ -98
                    int r30 = r7 - r6
                    int r6 = android.graphics.Color.argb(r4, r4, r4, r4)     // Catch:{ all -> 0x0d22 }
                    int r4 = -r6
                    int r4 = ~r4     // Catch:{ all -> 0x0d22 }
                    r6 = 1162549726(0x454b19de, float:3249.6167)
                    int r31 = r6 - r4
                    java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x0d22 }
                    r27 = r2
                    r29 = r3
                    r32 = r4
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0d22 }
                    r2 = 0
                    r3 = r4[r2]     // Catch:{ all -> 0x0d22 }
                    java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0d22 }
                    java.lang.Class r2 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0d22 }
                    int r3 = android.view.MotionEvent.axisFromString(r12)     // Catch:{ all -> 0x0d22 }
                    int r3 = -r3
                    int r4 = com.facetec.sdk.ga.a.a()     // Catch:{ all -> 0x0d22 }
                    int r5 = r3 * 69
                    r6 = r5 | -8442(0xffffffffffffdf06, float:NaN)
                    r7 = 1
                    int r6 = r6 << r7
                    r5 = r5 ^ -8442(0xffffffffffffdf06, float:NaN)
                    int r6 = r6 - r5
                    int r5 = ~r3     // Catch:{ all -> 0x0d22 }
                    r7 = -127(0xffffffffffffff81, float:NaN)
                    r8 = r5 ^ -127(0xffffffffffffff81, float:NaN)
                    r10 = r5 & -127(0xffffffffffffff81, float:NaN)
                    r7 = r8 | r10
                    int r8 = ~r4     // Catch:{ all -> 0x0d22 }
                    r7 = r7 | r8
                    int r7 = ~r7     // Catch:{ all -> 0x0d22 }
                    r10 = r3 ^ 126(0x7e, float:1.77E-43)
                    r3 = r3 & 126(0x7e, float:1.77E-43)
                    r3 = r3 | r10
                    int r3 = ~r3     // Catch:{ all -> 0x0d22 }
                    r10 = r7 ^ r3
                    r3 = r3 & r7
                    r3 = r3 | r10
                    r7 = r4 ^ 126(0x7e, float:1.77E-43)
                    r10 = r4 & 126(0x7e, float:1.77E-43)
                    r7 = r7 | r10
                    int r7 = ~r7     // Catch:{ all -> 0x0d22 }
                    r3 = r3 | r7
                    int r3 = r3 * -68
                    int r3 = -r3
                    int r3 = -r3
                    r7 = r6 ^ r3
                    r3 = r3 & r6
                    r6 = 1
                    int r3 = r3 << r6
                    int r7 = r7 + r3
                    int r3 = ~r4     // Catch:{ all -> 0x0d22 }
                    r3 = r3 | r5
                    r3 = r3 | 126(0x7e, float:1.77E-43)
                    int r3 = ~r3     // Catch:{ all -> 0x0d22 }
                    int r3 = r3 * -68
                    r4 = r7 ^ r3
                    r3 = r3 & r7
                    int r3 = r3 << r6
                    int r4 = r4 + r3
                    r3 = -127(0xffffffffffffff81, float:NaN)
                    r3 = r3 | r8
                    int r3 = ~r3     // Catch:{ all -> 0x0d22 }
                    r6 = r5 ^ r3
                    r3 = r3 & r5
                    r3 = r3 | r6
                    int r3 = r3 * 68
                    r5 = r4 & r3
                    r3 = r3 | r4
                    int r5 = r5 + r3
                    java.lang.String r3 = ""
                    r4 = 1
                    java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0d22 }
                    r4 = 0
                    p(r4, r4, r5, r3, r6)     // Catch:{ all -> 0x0d22 }
                    r3 = 0
                    r4 = r6[r3]     // Catch:{ all -> 0x0d22 }
                    java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0d22 }
                    java.lang.reflect.Field r2 = r2.getField(r4)     // Catch:{ all -> 0x0d22 }
                    java.lang.Object r0 = r2.get(r0)     // Catch:{ all -> 0x0d22 }
                    java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x0d22 }
                    int r2 = r0.length     // Catch:{ all -> 0x0d22 }
                    r3 = 0
                L_0x084b:
                    if (r3 >= r2) goto L_0x0d22
                    r4 = r0[r3]     // Catch:{ all -> 0x0d22 }
                    r5 = 0
                    int r6 = android.graphics.Color.blue(r5)     // Catch:{ all -> 0x0d22 }
                    int r6 = r6 + 101
                    byte r6 = (byte) r6     // Catch:{ all -> 0x0d22 }
                    int r7 = android.graphics.ImageFormat.getBitsPerPixel(r5)     // Catch:{ all -> 0x0d22 }
                    int r5 = -r7
                    int r7 = com.facetec.sdk.FaceTecResultScreenCustomization.b()     // Catch:{ all -> 0x0d22 }
                    int r8 = r5 * -1965
                    r10 = 545003464(0x207c17c8, float:2.1353099E-19)
                    int r8 = r8 - r10
                    r10 = 1763934746(0x6923821a, float:1.2354331E25)
                    r13 = r5 ^ r10
                    r14 = r5 & r10
                    r13 = r13 | r14
                    int r13 = r13 * 983
                    r14 = r8 ^ r13
                    r8 = r8 & r13
                    r13 = 1
                    int r8 = r8 << r13
                    int r14 = r14 + r8
                    int r8 = ~r5     // Catch:{ all -> 0x0d22 }
                    int r7 = ~r7     // Catch:{ all -> 0x0d22 }
                    r13 = r10 ^ r7
                    r10 = r10 & r7
                    r10 = r10 | r13
                    int r10 = ~r10     // Catch:{ all -> 0x0d22 }
                    r13 = r8 ^ r10
                    r10 = r10 & r8
                    r10 = r10 | r13
                    int r10 = r10 * -983
                    int r10 = -r10
                    int r10 = -r10
                    r13 = r14 ^ r10
                    r10 = r10 & r14
                    r14 = 1
                    int r10 = r10 << r14
                    int r13 = r13 + r10
                    r10 = r8 ^ r7
                    r7 = r7 & r8
                    r7 = r7 | r10
                    int r7 = ~r7     // Catch:{ all -> 0x0d22 }
                    int r5 = ~r5     // Catch:{ all -> 0x0d22 }
                    r8 = -1763934747(0xffffffff96dc7de5, float:-3.5622368E-25)
                    r10 = r5 ^ r8
                    r5 = r5 & r8
                    r5 = r5 | r10
                    int r5 = ~r5     // Catch:{ all -> 0x0d22 }
                    r8 = r7 ^ r5
                    r5 = r5 & r7
                    r5 = r5 | r8
                    int r5 = r5 * 983
                    int r5 = -r5
                    int r5 = -r5
                    r7 = r13 ^ r5
                    r5 = r5 & r13
                    r8 = 1
                    int r5 = r5 << r8
                    int r28 = r7 + r5
                    long r7 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0d22 }
                    r13 = 0
                    int r5 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
                    int r5 = -r5
                    int r5 = -r5
                    int r5 = ~r5     // Catch:{ all -> 0x0d22 }
                    r7 = -80
                    int r5 = -80 - r5
                    short r5 = (short) r5     // Catch:{ all -> 0x0d22 }
                    int r7 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0d22 }
                    int r7 = r7 >> 16
                    int r30 = r7 + -98
                    r7 = 0
                    int r8 = android.text.TextUtils.getOffsetBefore(r12, r7)     // Catch:{ all -> 0x0d22 }
                    int r7 = -r8
                    r8 = 1162549757(0x454b19fd, float:3249.6243)
                    r10 = r7 | r8
                    r13 = 1
                    int r10 = r10 << r13
                    r7 = r7 ^ r8
                    int r31 = r10 - r7
                    java.lang.Object[] r7 = new java.lang.Object[r13]     // Catch:{ all -> 0x0d22 }
                    r27 = r6
                    r29 = r5
                    r32 = r7
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0d22 }
                    r5 = 0
                    r6 = r7[r5]     // Catch:{ all -> 0x0d22 }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0d22 }
                    r7 = 1
                    java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0d17 }
                    r8[r5] = r6     // Catch:{ all -> 0x0d17 }
                    r6 = 48
                    int r7 = android.text.TextUtils.indexOf(r12, r6)     // Catch:{ all -> 0x0d17 }
                    int r6 = -r7
                    r7 = r6 & -105(0xffffffffffffff97, float:NaN)
                    r6 = r6 | -105(0xffffffffffffff97, float:NaN)
                    int r7 = r7 + r6
                    byte r6 = (byte) r7     // Catch:{ all -> 0x0d17 }
                    int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)     // Catch:{ all -> 0x0d17 }
                    int r28 = r26 - r7
                    int r7 = android.view.View.MeasureSpec.getSize(r5)     // Catch:{ all -> 0x0d17 }
                    int r5 = -r7
                    r7 = -80
                    r10 = r5 ^ -80
                    r5 = r5 & r7
                    r7 = 1
                    int r5 = r5 << r7
                    int r10 = r10 + r5
                    short r5 = (short) r10     // Catch:{ all -> 0x0d17 }
                    long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0d17 }
                    r17 = 0
                    int r10 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
                    int r10 = -r10
                    r13 = r10 | -97
                    int r13 = r13 << r7
                    r10 = r10 ^ -97
                    int r30 = r13 - r10
                    r10 = 0
                    int r13 = android.text.TextUtils.indexOf(r12, r12, r10)     // Catch:{ all -> 0x0d17 }
                    int r10 = -r13
                    r13 = 1162549762(0x454b1a02, float:3249.6255)
                    r14 = r10 | r13
                    int r14 = r14 << r7
                    r10 = r10 ^ r13
                    int r31 = r14 - r10
                    java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch:{ all -> 0x0d17 }
                    r27 = r6
                    r29 = r5
                    r32 = r10
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0d17 }
                    r5 = 0
                    r6 = r10[r5]     // Catch:{ all -> 0x0d17 }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0d17 }
                    java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0d17 }
                    int r7 = android.graphics.Color.red(r5)     // Catch:{ all -> 0x0d17 }
                    int r5 = -r7
                    int r5 = -r5
                    r7 = r5 | -113(0xffffffffffffff8f, float:NaN)
                    r10 = 1
                    int r7 = r7 << r10
                    r5 = r5 ^ -113(0xffffffffffffff8f, float:NaN)
                    int r7 = r7 - r5
                    byte r5 = (byte) r7     // Catch:{ all -> 0x0d17 }
                    int r7 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0d17 }
                    byte r7 = (byte) r7     // Catch:{ all -> 0x0d17 }
                    int r7 = -r7
                    r10 = -1763934732(0xffffffff96dc7df4, float:-3.5622405E-25)
                    r13 = r7 & r10
                    r7 = r7 | r10
                    int r28 = r13 + r7
                    long r13 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0d17 }
                    r17 = 0
                    int r7 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
                    int r7 = r7 + -114
                    short r7 = (short) r7     // Catch:{ all -> 0x0d17 }
                    r10 = 0
                    int r13 = android.graphics.Color.alpha(r10)     // Catch:{ all -> 0x0d17 }
                    int r30 = -98 - r13
                    long r13 = android.widget.ExpandableListView.getPackedPositionForChild(r10, r10)     // Catch:{ all -> 0x0d17 }
                    r10 = 1162549798(0x454b1a26, float:3249.6343)
                    int r15 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
                    int r13 = -r15
                    r14 = r13 ^ r10
                    r10 = r10 & r13
                    r13 = 1
                    int r10 = r10 << r13
                    int r31 = r14 + r10
                    java.lang.Object[] r10 = new java.lang.Object[r13]     // Catch:{ all -> 0x0d17 }
                    r27 = r5
                    r29 = r7
                    r32 = r10
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0d17 }
                    r5 = 0
                    r7 = r10[r5]     // Catch:{ all -> 0x0d17 }
                    java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0d17 }
                    r10 = 1
                    java.lang.Class[] r13 = new java.lang.Class[r10]     // Catch:{ all -> 0x0d17 }
                    r13[r5] = r11     // Catch:{ all -> 0x0d17 }
                    java.lang.reflect.Method r5 = r6.getMethod(r7, r13)     // Catch:{ all -> 0x0d17 }
                    r6 = 0
                    java.lang.Object r5 = r5.invoke(r6, r8)     // Catch:{ all -> 0x0d17 }
                    java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0d22 }
                    long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0d0c }
                    r10 = 72814(0x11c6e, float:1.02034E-40)
                    r13 = 0
                    int r15 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
                    int r7 = -r15
                    int r8 = r7 * -743
                    r13 = r8 ^ r10
                    r8 = r8 & r10
                    r10 = 1
                    int r8 = r8 << r10
                    int r13 = r13 + r8
                    r8 = r7 ^ -98
                    r10 = r7 & -98
                    r8 = r8 | r10
                    int r8 = ~r8     // Catch:{ all -> 0x0d0c }
                    r10 = r7 ^ r1
                    r14 = r7 & r1
                    r10 = r10 | r14
                    int r10 = ~r10     // Catch:{ all -> 0x0d0c }
                    r8 = r8 | r10
                    r10 = r1 | -98
                    int r10 = ~r10     // Catch:{ all -> 0x0d0c }
                    r14 = r8 ^ r10
                    r8 = r8 & r10
                    r8 = r8 | r14
                    int r8 = r8 * -744
                    int r8 = -r8
                    int r8 = -r8
                    r10 = r13 ^ r8
                    r8 = r8 & r13
                    r13 = 1
                    int r8 = r8 << r13
                    int r10 = r10 + r8
                    int r8 = ~r7     // Catch:{ all -> 0x0d0c }
                    r13 = r8 ^ 97
                    r14 = 97
                    r8 = r8 & r14
                    r8 = r8 | r13
                    int r8 = ~r8     // Catch:{ all -> 0x0d0c }
                    r13 = r9 ^ r8
                    r8 = r8 & r9
                    r8 = r8 | r13
                    int r8 = r8 * 744
                    int r8 = ~r8     // Catch:{ all -> 0x0d0c }
                    int r10 = r10 - r8
                    r8 = 1
                    int r10 = r10 - r8
                    r7 = r7 | -98
                    r13 = r7 ^ r1
                    r7 = r7 & r1
                    r7 = r7 | r13
                    int r7 = r7 * 744
                    int r7 = ~r7     // Catch:{ all -> 0x0d0c }
                    int r10 = r10 - r7
                    int r10 = r10 - r8
                    byte r7 = (byte) r10     // Catch:{ all -> 0x0d0c }
                    int r8 = android.view.KeyEvent.keyCodeFromString(r12)     // Catch:{ all -> 0x0d0c }
                    int r8 = -r8
                    int r8 = ~r8     // Catch:{ all -> 0x0d0c }
                    r10 = -1763934738(0xffffffff96dc7dee, float:-3.562239E-25)
                    int r28 = r10 - r8
                    r8 = 0
                    r10 = 48
                    int r13 = android.text.TextUtils.indexOf(r12, r10, r8)     // Catch:{ all -> 0x0d0c }
                    int r8 = -r13
                    r10 = r8 ^ -48
                    r8 = r8 & -48
                    r13 = 1
                    int r8 = r8 << r13
                    int r10 = r10 + r8
                    short r8 = (short) r10     // Catch:{ all -> 0x0d0c }
                    int r10 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0d0c }
                    int r10 = r10 >> 16
                    int r30 = r10 + -98
                    r10 = 0
                    r13 = 48
                    int r15 = android.text.TextUtils.indexOf(r12, r13, r10)     // Catch:{ all -> 0x0d0c }
                    int r10 = -r15
                    r13 = 1162549809(0x454b1a31, float:3249.637)
                    r15 = r10 & r13
                    r10 = r10 | r13
                    int r31 = r15 + r10
                    r10 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0d0c }
                    r27 = r7
                    r29 = r8
                    r32 = r13
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0d0c }
                    r7 = 0
                    r8 = r13[r7]     // Catch:{ all -> 0x0d0c }
                    java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0d0c }
                    java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0d0c }
                    int r10 = android.graphics.Color.alpha(r7)     // Catch:{ all -> 0x0d0c }
                    int r7 = -r10
                    int r7 = -r7
                    int r7 = ~r7     // Catch:{ all -> 0x0d0c }
                    int r7 = 126 - r7
                    java.lang.String r10 = ""
                    r13 = 1
                    java.lang.Object[] r15 = new java.lang.Object[r13]     // Catch:{ all -> 0x0d0c }
                    r13 = 0
                    p(r13, r13, r7, r10, r15)     // Catch:{ all -> 0x0d0c }
                    r7 = 0
                    r10 = r15[r7]     // Catch:{ all -> 0x0d0c }
                    java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0d0c }
                    java.lang.reflect.Method r7 = r8.getMethod(r10, r13)     // Catch:{ all -> 0x0d0c }
                    java.lang.Object r4 = r7.invoke(r4, r13)     // Catch:{ all -> 0x0d0c }
                    byte[] r4 = (byte[]) r4     // Catch:{ all -> 0x0d0c }
                    r6.<init>(r4)     // Catch:{ all -> 0x0d22 }
                    r4 = 1
                    java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x0d01 }
                    r4 = 0
                    r7[r4] = r6     // Catch:{ all -> 0x0d01 }
                    long r17 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0d01 }
                    r20 = 0
                    int r4 = (r17 > r20 ? 1 : (r17 == r20 ? 0 : -1))
                    int r4 = -103 - r4
                    byte r4 = (byte) r4     // Catch:{ all -> 0x0d01 }
                    int r6 = android.os.Process.myPid()     // Catch:{ all -> 0x0d01 }
                    r8 = 22
                    int r6 = r6 >> r8
                    int r6 = -r6
                    int r6 = -r6
                    r10 = r6 ^ r26
                    r6 = r6 & r26
                    r13 = 1
                    int r6 = r6 << r13
                    int r28 = r10 + r6
                    int r6 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0d01 }
                    int r6 = r6 >> 16
                    int r6 = -r6
                    r10 = -80
                    r15 = r6 | -80
                    int r15 = r15 << r13
                    r6 = r6 ^ r10
                    int r15 = r15 - r6
                    short r6 = (short) r15     // Catch:{ all -> 0x0d01 }
                    r10 = 0
                    int r13 = android.graphics.Color.blue(r10)     // Catch:{ all -> 0x0d01 }
                    int r13 = ~r13     // Catch:{ all -> 0x0d01 }
                    int r30 = -99 - r13
                    int r13 = android.graphics.ImageFormat.getBitsPerPixel(r10)     // Catch:{ all -> 0x0d01 }
                    int r10 = -r13
                    int r13 = r10 * 471
                    r15 = 2100090839(0x7d2cd7d7, float:1.4359245E37)
                    r17 = r13 ^ r15
                    r13 = r13 & r15
                    r15 = 1
                    int r13 = r13 << r15
                    int r17 = r17 + r13
                    r13 = 1162549761(0x454b1a01, float:3249.6252)
                    r15 = r10 ^ r13
                    r18 = r10 & r13
                    r15 = r15 | r18
                    int r15 = r15 * -470
                    r18 = r17 & r15
                    r15 = r17 | r15
                    int r18 = r18 + r15
                    int r15 = ~r10     // Catch:{ all -> 0x0d01 }
                    r17 = -1162549762(0xffffffffbab4e5fe, float:-0.0013801453)
                    r15 = r15 | r17
                    int r15 = ~r15     // Catch:{ all -> 0x0d01 }
                    r8 = r17 | r1
                    int r8 = ~r8     // Catch:{ all -> 0x0d01 }
                    r17 = r15 ^ r8
                    r8 = r8 & r15
                    r8 = r17 | r8
                    r15 = r9 ^ r10
                    r17 = r9 & r10
                    r15 = r15 | r17
                    r17 = r15 ^ r13
                    r15 = r15 & r13
                    r15 = r17 | r15
                    int r15 = ~r15     // Catch:{ all -> 0x0d01 }
                    r8 = r8 | r15
                    int r8 = r8 * -470
                    int r8 = ~r8     // Catch:{ all -> 0x0d01 }
                    int r18 = r18 - r8
                    r8 = 1
                    int r18 = r18 + -1
                    r8 = -1162549762(0xffffffffbab4e5fe, float:-0.0013801453)
                    r15 = r8 ^ r10
                    r8 = r8 & r10
                    r8 = r8 | r15
                    r8 = r8 | r1
                    int r8 = ~r8     // Catch:{ all -> 0x0d01 }
                    r10 = r10 | r9
                    r10 = r10 | r13
                    int r10 = ~r10     // Catch:{ all -> 0x0d01 }
                    r13 = r8 ^ r10
                    r8 = r8 & r10
                    r8 = r8 | r13
                    int r8 = r8 * 470
                    int r8 = -r8
                    int r8 = -r8
                    r10 = r18 | r8
                    r13 = 1
                    int r10 = r10 << r13
                    r8 = r18 ^ r8
                    int r31 = r10 - r8
                    java.lang.Object[] r8 = new java.lang.Object[r13]     // Catch:{ all -> 0x0d01 }
                    r27 = r4
                    r29 = r6
                    r32 = r8
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0d01 }
                    r4 = 0
                    r6 = r8[r4]     // Catch:{ all -> 0x0d01 }
                    java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0d01 }
                    java.lang.Class r4 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0d01 }
                    int r6 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0d01 }
                    int r6 = r6 >> 16
                    int r6 = 127 - r6
                    java.lang.String r8 = ""
                    r10 = 1
                    java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0d01 }
                    r15 = 0
                    p(r15, r15, r6, r8, r13)     // Catch:{ all -> 0x0d01 }
                    r6 = 0
                    r8 = r13[r6]     // Catch:{ all -> 0x0d01 }
                    java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0d01 }
                    java.lang.Class[] r13 = new java.lang.Class[r10]     // Catch:{ all -> 0x0d01 }
                    java.lang.Class<java.io.InputStream> r10 = java.io.InputStream.class
                    r13[r6] = r10     // Catch:{ all -> 0x0d01 }
                    java.lang.reflect.Method r4 = r4.getMethod(r8, r13)     // Catch:{ all -> 0x0d01 }
                    java.lang.Object r4 = r4.invoke(r5, r7)     // Catch:{ all -> 0x0d01 }
                    r5 = 0
                    r6 = 2
                L_0x0b29:
                    if (r5 >= r6) goto L_0x0cf4
                    r6 = r19[r5]     // Catch:{ all -> 0x0d22 }
                    int r7 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0ce9 }
                    int r7 = r7 >> 16
                    r8 = r7 & -37
                    r7 = r7 | -37
                    int r8 = r8 + r7
                    byte r7 = (byte) r8     // Catch:{ all -> 0x0ce9 }
                    r8 = 0
                    r10 = 48
                    int r13 = android.text.TextUtils.indexOf(r12, r10, r8)     // Catch:{ all -> 0x0ce9 }
                    int r8 = -r13
                    r13 = -1763934729(0xffffffff96dc7df7, float:-3.5622412E-25)
                    r15 = r8 & r13
                    r8 = r8 | r13
                    int r28 = r15 + r8
                    int r8 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0ce9 }
                    int r8 = r8 >> 16
                    int r8 = -r8
                    int r13 = r8 * 50
                    r15 = r13 ^ -7663(0xffffffffffffe211, float:NaN)
                    r13 = r13 & -7663(0xffffffffffffe211, float:NaN)
                    r17 = 1
                    int r13 = r13 << 1
                    int r15 = r15 + r13
                    r13 = -80
                    r16 = r13 ^ r9
                    r17 = r13 & r9
                    r10 = r16 | r17
                    int r10 = ~r10     // Catch:{ all -> 0x0ce9 }
                    r17 = r13 ^ r8
                    r18 = r13 & r8
                    r13 = r17 | r18
                    int r13 = ~r13     // Catch:{ all -> 0x0ce9 }
                    r17 = r10 ^ r13
                    r10 = r10 & r13
                    r10 = r17 | r10
                    r13 = 98
                    int r10 = r10 * 98
                    r13 = r15 | r10
                    r17 = 1
                    int r13 = r13 << 1
                    r10 = r10 ^ r15
                    int r13 = r13 - r10
                    int r10 = ~r8     // Catch:{ all -> 0x0ce9 }
                    r15 = r10 ^ r9
                    r10 = r10 & r9
                    r10 = r10 | r15
                    int r10 = ~r10     // Catch:{ all -> 0x0ce9 }
                    r15 = -80
                    r10 = r10 | r15
                    r15 = r8 ^ r1
                    r17 = r8 & r1
                    r15 = r15 | r17
                    int r15 = ~r15     // Catch:{ all -> 0x0ce9 }
                    r17 = r10 ^ r15
                    r10 = r10 & r15
                    r10 = r17 | r10
                    int r10 = r10 * -49
                    int r10 = -r10
                    int r10 = -r10
                    int r10 = ~r10     // Catch:{ all -> 0x0ce9 }
                    int r13 = r13 - r10
                    r10 = 1
                    int r13 = r13 - r10
                    r10 = -80
                    r15 = r10 ^ r1
                    r16 = r10 & r1
                    r15 = r15 | r16
                    int r15 = ~r15     // Catch:{ all -> 0x0ce9 }
                    r16 = r8 ^ 79
                    r8 = r8 & 79
                    r8 = r16 | r8
                    int r8 = ~r8     // Catch:{ all -> 0x0ce9 }
                    r8 = r8 | r15
                    int r8 = r8 * 49
                    int r8 = -r8
                    int r8 = -r8
                    int r8 = ~r8     // Catch:{ all -> 0x0ce9 }
                    int r13 = r13 - r8
                    r8 = 1
                    int r13 = r13 - r8
                    short r13 = (short) r13     // Catch:{ all -> 0x0ce9 }
                    long r15 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0ce9 }
                    r17 = 0
                    int r10 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                    int r15 = com.facetec.sdk.or.AnonymousClass3.b()     // Catch:{ all -> 0x0ce9 }
                    int r14 = r10 * 399
                    r16 = -39501(0xffffffffffff65b3, float:NaN)
                    r20 = r14 | r16
                    int r20 = r20 << 1
                    r8 = r14 ^ r16
                    int r20 = r20 - r8
                    int r8 = ~r10     // Catch:{ all -> 0x0ce9 }
                    r14 = r8 ^ -99
                    r8 = r8 & -99
                    r8 = r8 | r14
                    int r8 = ~r8     // Catch:{ all -> 0x0ce9 }
                    r16 = r0
                    r14 = 98
                    r0 = r14 | r10
                    int r0 = ~r0     // Catch:{ all -> 0x0ce9 }
                    r21 = r8 ^ r0
                    r0 = r0 & r8
                    r0 = r21 | r0
                    r8 = r14 ^ r15
                    r21 = r14 & r15
                    r8 = r8 | r21
                    int r8 = ~r8     // Catch:{ all -> 0x0ce9 }
                    r14 = r0 ^ r8
                    r0 = r0 & r8
                    r0 = r0 | r14
                    int r0 = r0 * 398
                    int r0 = ~r0     // Catch:{ all -> 0x0ce9 }
                    int r20 = r20 - r0
                    r8 = 1
                    int r20 = r20 + -1
                    r0 = r10 ^ -99
                    r8 = r10 & -99
                    r0 = r0 | r8
                    int r0 = r0 * -1194
                    r8 = r20 & r0
                    r0 = r20 | r0
                    int r8 = r8 + r0
                    int r0 = ~r15     // Catch:{ all -> 0x0ce9 }
                    r14 = 98
                    r15 = r14 ^ r0
                    r0 = r0 & r14
                    r0 = r0 | r15
                    int r0 = ~r0     // Catch:{ all -> 0x0ce9 }
                    int r15 = ~r10     // Catch:{ all -> 0x0ce9 }
                    r20 = r15 ^ -99
                    r15 = r15 & -99
                    r15 = r20 | r15
                    int r15 = ~r15     // Catch:{ all -> 0x0ce9 }
                    r0 = r0 | r15
                    r15 = r14 ^ r10
                    r10 = r10 & r14
                    r10 = r10 | r15
                    int r10 = ~r10     // Catch:{ all -> 0x0ce9 }
                    r15 = r0 ^ r10
                    r0 = r0 & r10
                    r0 = r0 | r15
                    int r0 = r0 * 398
                    int r0 = -r0
                    int r0 = -r0
                    r10 = r8 | r0
                    r15 = 1
                    int r10 = r10 << r15
                    r0 = r0 ^ r8
                    int r30 = r10 - r0
                    r8 = 0
                    int r0 = android.graphics.drawable.Drawable.resolveOpacity(r8, r8)     // Catch:{ all -> 0x0ce9 }
                    r8 = 1162549838(0x454b1a4e, float:3249.644)
                    int r31 = r8 - r0
                    java.lang.Object[] r0 = new java.lang.Object[r15]     // Catch:{ all -> 0x0ce9 }
                    r27 = r7
                    r29 = r13
                    r32 = r0
                    k(r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x0ce9 }
                    r7 = 0
                    r0 = r0[r7]     // Catch:{ all -> 0x0ce9 }
                    java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0ce9 }
                    java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x0ce9 }
                    float r7 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0ce9 }
                    r8 = 0
                    int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                    int r7 = -r7
                    r10 = r7 & 128(0x80, float:1.794E-43)
                    r7 = r7 | 128(0x80, float:1.794E-43)
                    int r10 = r10 + r7
                    java.lang.String r7 = "£¢¡  "
                    r13 = 1
                    java.lang.Object[] r15 = new java.lang.Object[r13]     // Catch:{ all -> 0x0ce9 }
                    r13 = 0
                    p(r13, r13, r10, r7, r15)     // Catch:{ all -> 0x0ce9 }
                    r7 = 0
                    r10 = r15[r7]     // Catch:{ all -> 0x0ce9 }
                    java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0ce9 }
                    java.lang.reflect.Method r0 = r0.getMethod(r10, r13)     // Catch:{ all -> 0x0ce9 }
                    java.lang.Object r0 = r0.invoke(r4, r13)     // Catch:{ all -> 0x0ce9 }
                    boolean r0 = r6.equals(r0)     // Catch:{ all -> 0x0d22 }
                    if (r0 == 0) goto L_0x0cd7
                    r6 = 1
                    r0 = r1 & 1
                    int r0 = ~r0     // Catch:{ all -> 0x0d22 }
                    r2 = r1 | 1
                    r0 = r0 & r2
                    r2 = 4
                    java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x0d22 }
                    int[] r2 = new int[r6]     // Catch:{ all -> 0x0d22 }
                    r4 = 0
                    r3[r4] = r2     // Catch:{ all -> 0x0d22 }
                    int[] r4 = new int[r6]     // Catch:{ all -> 0x0d22 }
                    r5 = 2
                    r3[r5] = r4     // Catch:{ all -> 0x0d22 }
                    int[] r5 = new int[r6]     // Catch:{ all -> 0x0d22 }
                    r6 = 3
                    r3[r6] = r5     // Catch:{ all -> 0x0d22 }
                    int[] r5 = (int[]) r5     // Catch:{ all -> 0x0d22 }
                    r6 = 0
                    r5[r6] = r1     // Catch:{ all -> 0x0d22 }
                    int[] r4 = (int[]) r4     // Catch:{ all -> 0x0d22 }
                    r4[r6] = r0     // Catch:{ all -> 0x0d22 }
                    r4 = 0
                    r5 = 1
                    r3[r5] = r4     // Catch:{ all -> 0x0d22 }
                    r0 = 169086340(0xa140d84, float:7.128483E-33)
                    r0 = r0 | r9
                    int r0 = ~r0
                    int r0 = r0 * -560
                    r4 = -1524576443(0xffffffffa520cf45, float:-1.3948013E-16)
                    int r0 = r0 + r4
                    r4 = -1149399122(0xffffffffbb7d8fae, float:-0.0038690376)
                    r4 = r4 | r1
                    int r4 = ~r4
                    int r4 = r4 * -560
                    int r4 = r4 + r0
                    r0 = 1184002385(0x46927151, float:18744.658)
                    r0 = r0 | r9
                    int r0 = ~r0
                    r5 = 134483076(0x8040c84, float:3.9737017E-34)
                    r0 = r0 | r5
                    int r0 = r0 * 560
                    int r0 = r0 + r4
                    r4 = r0 ^ 16
                    r0 = r0 & 16
                    r5 = 1
                    int r0 = r0 << r5
                    int r4 = r4 + r0
                    r6 = r35
                    r0 = r6 & r4
                    r4 = r4 | r6
                    int r0 = r0 + r4
                    int r4 = r0 << 13
                    int r5 = ~r4
                    r5 = r5 & r0
                    int r0 = ~r0
                    r0 = r0 & r4
                    r0 = r0 | r5
                    int r4 = r0 >>> 17
                    int r5 = ~r4
                    r5 = r5 & r0
                    int r0 = ~r0
                    r0 = r0 & r4
                    r0 = r0 | r5
                    int r4 = r0 << 5
                    int r5 = ~r4
                    r5 = r5 & r0
                    int r0 = ~r0
                    r0 = r0 & r4
                    r0 = r0 | r5
                    int[] r2 = (int[]) r2     // Catch:{ all -> 0x0d24 }
                    r4 = 0
                    r2[r4] = r0     // Catch:{ all -> 0x0d24 }
                    return r3
                L_0x0cd7:
                    r6 = r35
                    r0 = r5 ^ -97
                    r5 = r5 & -97
                    r7 = 1
                    int r5 = r5 << r7
                    int r0 = r0 + r5
                    int r5 = r0 + 98
                    r0 = r16
                    r6 = 2
                    r14 = 97
                    goto L_0x0b29
                L_0x0ce9:
                    r0 = move-exception
                    r6 = r35
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0d24 }
                    if (r2 == 0) goto L_0x0cf3
                    throw r2     // Catch:{ all -> 0x0d24 }
                L_0x0cf3:
                    throw r0     // Catch:{ all -> 0x0d24 }
                L_0x0cf4:
                    r6 = r35
                    r16 = r0
                    r8 = 0
                    r14 = 98
                    r17 = 0
                    int r3 = r3 + 1
                    goto L_0x084b
                L_0x0d01:
                    r0 = move-exception
                    r6 = r35
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0d24 }
                    if (r2 == 0) goto L_0x0d0b
                    throw r2     // Catch:{ all -> 0x0d24 }
                L_0x0d0b:
                    throw r0     // Catch:{ all -> 0x0d24 }
                L_0x0d0c:
                    r0 = move-exception
                    r6 = r35
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0d24 }
                    if (r2 == 0) goto L_0x0d16
                    throw r2     // Catch:{ all -> 0x0d24 }
                L_0x0d16:
                    throw r0     // Catch:{ all -> 0x0d24 }
                L_0x0d17:
                    r0 = move-exception
                    r6 = r35
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0d24 }
                    if (r2 == 0) goto L_0x0d21
                    throw r2     // Catch:{ all -> 0x0d24 }
                L_0x0d21:
                    throw r0     // Catch:{ all -> 0x0d24 }
                L_0x0d22:
                    r6 = r35
                L_0x0d24:
                    r2 = 4
                    goto L_0x0d5f
                L_0x0d26:
                    r0 = move-exception
                    r6 = r35
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0d24 }
                    if (r2 == 0) goto L_0x0d30
                    throw r2     // Catch:{ all -> 0x0d24 }
                L_0x0d30:
                    throw r0     // Catch:{ all -> 0x0d24 }
                L_0x0d31:
                    r0 = move-exception
                    r6 = r35
                    goto L_0x0d37
                L_0x0d35:
                    r0 = move-exception
                    r6 = r2
                L_0x0d37:
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0d24 }
                    if (r2 == 0) goto L_0x0d3e
                    throw r2     // Catch:{ all -> 0x0d24 }
                L_0x0d3e:
                    throw r0     // Catch:{ all -> 0x0d24 }
                L_0x0d3f:
                    r0 = move-exception
                    r6 = r2
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0d24 }
                    if (r2 == 0) goto L_0x0d48
                    throw r2     // Catch:{ all -> 0x0d24 }
                L_0x0d48:
                    throw r0     // Catch:{ all -> 0x0d24 }
                L_0x0d49:
                    r6 = r2
                    goto L_0x0d24
                L_0x0d4b:
                    r0 = move-exception
                    r6 = r2
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0d24 }
                    if (r2 == 0) goto L_0x0d54
                    throw r2     // Catch:{ all -> 0x0d24 }
                L_0x0d54:
                    throw r0     // Catch:{ all -> 0x0d24 }
                L_0x0d55:
                    r0 = move-exception
                    r6 = r2
                    java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0d24 }
                    if (r2 == 0) goto L_0x0d5e
                    throw r2     // Catch:{ all -> 0x0d24 }
                L_0x0d5e:
                    throw r0     // Catch:{ all -> 0x0d24 }
                L_0x0d5f:
                    java.lang.Object[] r0 = new java.lang.Object[r2]
                    r2 = 1
                    int[] r3 = new int[r2]
                    r4 = 0
                    r0[r4] = r3
                    int[] r5 = new int[r2]
                    r7 = 2
                    r0[r7] = r5
                    int[] r7 = new int[r2]
                    r8 = 3
                    r0[r8] = r7
                    int[] r7 = (int[]) r7
                    r7[r4] = r1
                    int[] r5 = (int[]) r5
                    r5[r4] = r1
                    r4 = 0
                    r0[r2] = r4
                    r2 = -21168343(0xfffffffffebcff29, float:-1.2560987E38)
                    r2 = r2 | r1
                    int r2 = ~r2
                    int r4 = ~r1
                    r5 = -1310740490(0xffffffffb1dfaff6, float:-6.5101586E-9)
                    r5 = r5 | r4
                    int r5 = ~r5
                    r2 = r2 | r5
                    int r2 = r2 * 497
                    r5 = 813621958(0x307ee2c6, float:9.2726926E-10)
                    int r2 = r2 + r5
                    r5 = -21179895(0xfffffffffebcd209, float:-1.2549271E38)
                    r4 = r4 | r5
                    int r4 = ~r4
                    r4 = r4 | 11552(0x2d20, float:1.6188E-41)
                    r5 = -1310740490(0xffffffffb1dfaff6, float:-6.5101586E-9)
                    r1 = r1 | r5
                    int r1 = ~r1
                    r1 = r1 | r4
                    r4 = 497(0x1f1, float:6.96E-43)
                    int r1 = android.support.v4.media.session.h.k(r1, r4, r2, r6)
                    int r2 = r1 << 13
                    r1 = r1 ^ r2
                    int r2 = r1 >>> 17
                    r4 = r1 & r2
                    int r4 = ~r4
                    r1 = r1 | r2
                    r1 = r1 & r4
                    int r2 = r1 << 5
                    r1 = r1 ^ r2
                    int[] r3 = (int[]) r3
                    r2 = 0
                    r3[r2] = r1
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.of.AnonymousClass4.d(android.content.Context, int, int):java.lang.Object[]");
            }

            public final Socket d(nr nrVar, nm nmVar, pi piVar) {
                Object[] objArr = {this, nrVar, nmVar, piVar};
                int a3 = jd.a();
                return (Socket) a(jd.a(), gd.AnonymousClass25.b(), objArr, 602662062, -602662062, jd.a(), a3);
            }
        };
    }

    public of() {
        this(new a());
    }

    private static SSLSocketFactory e(X509TrustManager x509TrustManager) {
        try {
            SSLContext d9 = qp.f().d();
            d9.init((KeyManager[]) null, new TrustManager[]{x509TrustManager}, (SecureRandom) null);
            return d9.getSocketFactory();
        } catch (GeneralSecurityException e9) {
            throw or.b("No System TLS", (Exception) e9);
        }
    }

    public final SocketFactory a() {
        return this.x;
    }

    public final nv b() {
        return this.f12183u;
    }

    public final Proxy c() {
        return this.f12179q;
    }

    public final ProxySelector d() {
        return this.f12181s;
    }

    public final HostnameVerifier f() {
        return this.f12184v;
    }

    public final nq g() {
        return this.f12164C;
    }

    public final SSLSocketFactory h() {
        return this.f12185w;
    }

    public final nr i() {
        return this.f12165D;
    }

    public final np j() {
        return this.f12163B;
    }

    public final ny l() {
        return this.f12180r;
    }

    public final List<ns> m() {
        return this.f12182t;
    }

    public final List<oh> n() {
        return this.f12178p;
    }

    public final boolean o() {
        return this.f12162A;
    }

    public of(a aVar) {
        boolean z9;
        this.f12180r = aVar.f12206e;
        this.f12179q = aVar.f12203b;
        this.f12178p = aVar.f12205d;
        this.f12182t = aVar.f12202a;
        this.f12166a = or.e(aVar.f12204c);
        this.f12168e = or.e(aVar.f12210i);
        this.f12167b = aVar.f12207f;
        this.f12181s = aVar.f12208g;
        this.f12183u = aVar.f12209h;
        this.f12169f = aVar.j;
        this.f12172i = aVar.f12214n;
        this.x = aVar.f12213m;
        Iterator<ns> it = this.f12182t.iterator();
        loop0:
        while (true) {
            z9 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                ns next = it.next();
                if (z9 || next.f12053d) {
                    z9 = true;
                }
            }
        }
        SSLSocketFactory sSLSocketFactory = aVar.f12212l;
        if (sSLSocketFactory != null || !z9) {
            this.f12185w = sSLSocketFactory;
            this.f12186y = aVar.f12211k;
        } else {
            X509TrustManager c9 = or.c();
            this.f12185w = e(c9);
            this.f12186y = qp.f().c(c9);
        }
        if (this.f12185w != null) {
            qp.f().a(this.f12185w);
        }
        this.f12184v = aVar.f12215o;
        nq nqVar = aVar.f12217q;
        qv qvVar = this.f12186y;
        this.f12164C = !or.e((Object) nqVar.f12029d, (Object) qvVar) ? new nq(nqVar.f12028b, qvVar) : nqVar;
        this.f12163B = aVar.f12216p;
        this.f12171h = aVar.f12218r;
        this.f12165D = aVar.f12220t;
        this.f12187z = aVar.f12219s;
        this.f12170g = aVar.f12222v;
        this.j = aVar.f12224y;
        this.f12162A = aVar.f12223w;
        this.f12175m = aVar.x;
        this.f12174l = aVar.f12221u;
        this.f12177o = aVar.f12200A;
        this.f12173k = aVar.f12225z;
        this.f12176n = aVar.f12201D;
        if (this.f12166a.contains((Object) null)) {
            StringBuilder sb = new StringBuilder("Null interceptor: ");
            sb.append(this.f12166a);
            throw new IllegalStateException(sb.toString());
        } else if (this.f12168e.contains((Object) null)) {
            StringBuilder sb2 = new StringBuilder("Null network interceptor: ");
            sb2.append(this.f12168e);
            throw new IllegalStateException(sb2.toString());
        }
    }

    public final no b(on onVar) {
        return oj.a(this, onVar, false);
    }

    public final nx e() {
        return this.f12187z;
    }
}
