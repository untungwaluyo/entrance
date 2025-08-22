package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.C0497q;
import com.facetec.sdk.ay;
import com.facetec.sdk.gd;
import com.facetec.sdk.oi;
import com.facetec.sdk.qc;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

public final class bu {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static int f10251a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f10252b = false;

    /* renamed from: c  reason: collision with root package name */
    private static final List<String> f10253c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private static int f10254d = 0;

    /* renamed from: e  reason: collision with root package name */
    private static int f10255e = 0;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f10256f = false;

    /* renamed from: g  reason: collision with root package name */
    private static boolean f10257g = false;

    /* renamed from: h  reason: collision with root package name */
    private static int f10258h;

    /* renamed from: i  reason: collision with root package name */
    private static int f10259i;
    private static final String[] j;

    /* renamed from: k  reason: collision with root package name */
    private static short[] f10260k;

    /* renamed from: l  reason: collision with root package name */
    private static int f10261l = 0;

    /* renamed from: m  reason: collision with root package name */
    private static byte[] f10262m;

    /* renamed from: n  reason: collision with root package name */
    private static int f10263n;

    /* renamed from: o  reason: collision with root package name */
    private static int f10264o;

    /* renamed from: p  reason: collision with root package name */
    private static int f10265p = 1;

    /* renamed from: r  reason: collision with root package name */
    private static int f10266r = 1;

    /* renamed from: t  reason: collision with root package name */
    private static int f10267t;

    public enum a {
        EmulatorAbiDetected(1),
        DexGuardEmulatorDetected(2),
        DexGuardRootDetected(4),
        DexGuardHookDetected(8),
        DexGuardVirtualEnvDetected(16),
        DexGuardApkTamper(32),
        DexGuardDebuggerAttached(64),
        Next(128);
        

        /* renamed from: k  reason: collision with root package name */
        private static int f10278k = 0;

        /* renamed from: l  reason: collision with root package name */
        private static int f10279l = 0;

        /* renamed from: n  reason: collision with root package name */
        private static int f10280n = 1;

        /* renamed from: o  reason: collision with root package name */
        private static int f10281o = 1;

        /* renamed from: g  reason: collision with root package name */
        final int f10282g;

        static {
            int i6 = f10281o;
            f10279l = ((i6 ^ 119) + ((i6 & 119) << 1)) % 128;
        }

        private a(int i6) {
            this.f10282g = i6;
        }
    }

    public enum b {
        InvalidCamera2OutputSizesDetected(1),
        InvalidCamera1PreviewSizesDetected(2),
        AllocationCopyToDuplicateBufferDetected(4),
        Camera1SuspiciousFrameCallerDetected(8),
        UnConfiguredCamera2CaptureRequestSurfaceDetected(16),
        UnexpectedLikelyHookingExceptionDetected(32),
        VirtualCamFilesDetected(64);
        

        /* renamed from: f  reason: collision with root package name */
        private static int f10288f = 0;

        /* renamed from: l  reason: collision with root package name */
        private static int f10291l = 1;

        /* renamed from: m  reason: collision with root package name */
        private static int f10292m = 1;

        /* renamed from: n  reason: collision with root package name */
        private static int f10293n;

        /* renamed from: i  reason: collision with root package name */
        final int f10294i;

        static {
            f10292m = (f10293n + 75) % 128;
        }

        private b(int i6) {
            this.f10294i = i6;
        }
    }

    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        private static int f10295a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static int f10296b;

        /* renamed from: c  reason: collision with root package name */
        public static int f10297c;

        /* renamed from: d  reason: collision with root package name */
        private static int f10298d = 1;

        /* renamed from: e  reason: collision with root package name */
        private static Boolean f10299e;

        /* renamed from: g  reason: collision with root package name */
        private static final int f10300g = 0;

        /* renamed from: h  reason: collision with root package name */
        private static final byte[] f10301h = null;

        static {
            a();
        }

        public static void a() {
            f10301h = new byte[]{9, 20, 12, 112, 2, -7, -1, 3, -8, -1, 4, -9, -1, 5, -10, -1, 6, -11, -1, 3, -8, -1, 7, -12, -1, 8, -13, -1, 9, -14, 8, -12, -1, 10, -15, -1, 7, -12, -1, 2, -3, -6, 10, -14, 11, -15, -1, 2, -2, -7, 3, -3, -6, -1, 2, -3, -6, -1, 2, -1, -8, 3, -2, -7, 3, -1, -8, 3, 0, -9, -1, 2, 0, -9, 3, 2, -11, -1, 2, 1, -10, -1, 2, 2, -11, -1, 2, 3, -12, -1, 2, 3, -12, -1, 2, 4, -13, 3, 4, -13, 3, 5, -14, 3, 0, -9, -1, 2, 5, -14, 3, 6, -15, 3, 0, -9, -1, 2, 6, -15, -1, 3, -4, -6, -1, 3, -3, -7, -1, 3, -3, -7, -1, 3, -2, -8, 4, -2, -8, -1, 3, -1, -9, 4, -1, -9, -1, 3, -1, -11, 19, -23, -53, 60, -13, 11, -9, -59, 35, 31, -4, -11, 3, -9, -5, -6, -5, 9, -11, 19, -23, -53, 60, -13, 11, -9, -59, 25, 35, 4, -17, 0, -4, 11, -23, 9, 7, -18, -24, 21, 3, 4, -32, 9, 9, 7, -18, -11, 19, -23, -53, 60, -13, 11, -9, -59, 18, 43, -2, -5, -9, -6, 11, 11, -2, -5, -9, -6, 11, -26, 9, 9, 7, -18, -4, 1, -18};
            f10300g = 94;
        }

        public static int d() {
            int i6 = f10297c;
            int i9 = i6 % 5340925;
            f10297c = i6 + 1;
            if (i9 != 0) {
                return f10296b;
            }
            int myUid = Process.myUid();
            f10296b = myUid;
            return myUid;
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0020  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void f(short r5, short r6, int r7, java.lang.Object[] r8) {
            /*
                int r0 = 146 - r6
                int r7 = 224 - r7
                int r5 = r5 + 44
                byte[] r1 = f10301h
                byte[] r0 = new byte[r0]
                int r6 = 145 - r6
                r2 = 0
                if (r1 != 0) goto L_0x0012
                r4 = r6
                r3 = 0
                goto L_0x0024
            L_0x0012:
                r3 = 0
            L_0x0013:
                byte r4 = (byte) r5
                r0[r3] = r4
                if (r3 != r6) goto L_0x0020
                java.lang.String r5 = new java.lang.String
                r5.<init>(r0, r2)
                r8[r2] = r5
                return
            L_0x0020:
                byte r4 = r1[r7]
                int r3 = r3 + 1
            L_0x0024:
                int r7 = r7 + 1
                int r5 = r5 + r4
                int r5 = r5 + 2
                goto L_0x0013
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.e.f(short, short, int, java.lang.Object[]):void");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0142, code lost:
            r0 = r1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x01d0, code lost:
            r10 = r9;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static synchronized boolean a(android.content.Context r18) {
            /*
                r1 = 0
                r2 = 1
                java.lang.Class<com.facetec.sdk.bu$e> r3 = com.facetec.sdk.bu.e.class
                monitor-enter(r3)
                com.facetec.sdk.dq r4 = new com.facetec.sdk.dq     // Catch:{ all -> 0x010c }
                r5 = r18
                r4.<init>(r5)     // Catch:{ all -> 0x010c }
                byte[] r5 = f10301h     // Catch:{ all -> 0x010c }
                r6 = 79
                byte r6 = r5[r6]     // Catch:{ all -> 0x010c }
                byte r6 = (byte) r6     // Catch:{ all -> 0x010c }
                r7 = 68
                byte r8 = r5[r7]     // Catch:{ all -> 0x010c }
                short r8 = (short) r8     // Catch:{ all -> 0x010c }
                r9 = r8 | 220(0xdc, float:3.08E-43)
                short r9 = (short) r9     // Catch:{ all -> 0x010c }
                java.lang.Object[] r10 = new java.lang.Object[r2]     // Catch:{ all -> 0x010c }
                f(r6, r8, r9, r10)     // Catch:{ all -> 0x010c }
                r6 = r10[r1]     // Catch:{ all -> 0x010c }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x010c }
                byte r8 = r5[r7]     // Catch:{ all -> 0x010c }
                byte r8 = (byte) r8     // Catch:{ all -> 0x010c }
                r9 = r8 | 145(0x91, float:2.03E-43)
                short r9 = (short) r9     // Catch:{ all -> 0x010c }
                r10 = 75
                short r10 = (short) r10     // Catch:{ all -> 0x010c }
                java.lang.Object[] r11 = new java.lang.Object[r2]     // Catch:{ all -> 0x010c }
                f(r8, r9, r10, r11)     // Catch:{ all -> 0x010c }
                r8 = r11[r1]     // Catch:{ all -> 0x010c }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x010c }
                java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                r9[r1] = r8     // Catch:{ all -> 0x010f }
                r8 = 62
                byte r8 = (byte) r8     // Catch:{ all -> 0x010f }
                r11 = 130(0x82, float:1.82E-43)
                short r11 = (short) r11     // Catch:{ all -> 0x010f }
                java.lang.Object[] r12 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r8, r11, r10, r12)     // Catch:{ all -> 0x010f }
                r12 = r12[r1]     // Catch:{ all -> 0x010f }
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x010f }
                java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x010f }
                r13 = 71
                byte r13 = (byte) r13     // Catch:{ all -> 0x010f }
                r14 = 141(0x8d, float:1.98E-43)
                short r14 = (short) r14     // Catch:{ all -> 0x010f }
                r15 = 153(0x99, float:2.14E-43)
                byte r5 = r5[r15]     // Catch:{ all -> 0x010f }
                short r5 = (short) r5     // Catch:{ all -> 0x010f }
                java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r13, r14, r5, r7)     // Catch:{ all -> 0x010f }
                r5 = r7[r1]     // Catch:{ all -> 0x010f }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x010f }
                java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r8, r11, r10, r7)     // Catch:{ all -> 0x010f }
                r7 = r7[r1]     // Catch:{ all -> 0x010f }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x010f }
                java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x010f }
                java.lang.Class[] r13 = new java.lang.Class[r2]     // Catch:{ all -> 0x010f }
                r13[r1] = r7     // Catch:{ all -> 0x010f }
                java.lang.reflect.Method r5 = r12.getMethod(r5, r13)     // Catch:{ all -> 0x010f }
                java.lang.Object r5 = r5.invoke(r6, r9)     // Catch:{ all -> 0x010f }
                java.lang.Object[] r5 = (java.lang.Object[]) r5     // Catch:{ all -> 0x010f }
                int r6 = r5.length     // Catch:{ all -> 0x010c }
                int[] r6 = new int[r6]     // Catch:{ all -> 0x010c }
                r7 = 0
            L_0x0080:
                int r9 = r5.length     // Catch:{ all -> 0x010c }
                r12 = 40
                r13 = 129(0x81, float:1.81E-43)
                if (r7 >= r9) goto L_0x0112
                r9 = r5[r7]     // Catch:{ all -> 0x010c }
                java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                r0[r1] = r9     // Catch:{ all -> 0x010f }
                short r9 = (short) r13     // Catch:{ all -> 0x010f }
                r13 = 56
                short r13 = (short) r13     // Catch:{ all -> 0x010f }
                java.lang.Object[] r15 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r8, r9, r13, r15)     // Catch:{ all -> 0x010f }
                r15 = r15[r1]     // Catch:{ all -> 0x010f }
                java.lang.String r15 = (java.lang.String) r15     // Catch:{ all -> 0x010f }
                java.lang.Class r15 = java.lang.Class.forName(r15)     // Catch:{ all -> 0x010f }
                int r14 = f10300g     // Catch:{ all -> 0x010f }
                r14 = r14 & 491(0x1eb, float:6.88E-43)
                byte r14 = (byte) r14     // Catch:{ all -> 0x010f }
                r1 = 139(0x8b, float:1.95E-43)
                short r1 = (short) r1     // Catch:{ all -> 0x010f }
                short r12 = (short) r12     // Catch:{ all -> 0x010f }
                r17 = r5
                java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r14, r1, r12, r5)     // Catch:{ all -> 0x010f }
                r1 = 0
                r5 = r5[r1]     // Catch:{ all -> 0x010f }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x010f }
                java.lang.Object[] r12 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r8, r11, r10, r12)     // Catch:{ all -> 0x010f }
                r12 = r12[r1]     // Catch:{ all -> 0x010f }
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x010f }
                java.lang.Class r12 = java.lang.Class.forName(r12)     // Catch:{ all -> 0x010f }
                java.lang.Class[] r14 = new java.lang.Class[r2]     // Catch:{ all -> 0x010f }
                r14[r1] = r12     // Catch:{ all -> 0x010f }
                java.lang.reflect.Method r5 = r15.getMethod(r5, r14)     // Catch:{ all -> 0x010f }
                r12 = 0
                java.lang.Object r0 = r5.invoke(r12, r0)     // Catch:{ all -> 0x010f }
                java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r8, r9, r13, r5)     // Catch:{ all -> 0x010f }
                r5 = r5[r1]     // Catch:{ all -> 0x010f }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x010f }
                java.lang.Class r1 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x010f }
                byte[] r5 = f10301h     // Catch:{ all -> 0x010f }
                r9 = 153(0x99, float:2.14E-43)
                byte r5 = r5[r9]     // Catch:{ all -> 0x010f }
                int r5 = r5 + r2
                byte r5 = (byte) r5     // Catch:{ all -> 0x010f }
                r12 = 138(0x8a, float:1.93E-43)
                short r12 = (short) r12     // Catch:{ all -> 0x010f }
                r13 = 2
                int r14 = r12 >>> 2
                short r13 = (short) r14     // Catch:{ all -> 0x010f }
                java.lang.Object[] r14 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r5, r12, r13, r14)     // Catch:{ all -> 0x010f }
                r5 = 0
                r12 = r14[r5]     // Catch:{ all -> 0x010f }
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x010f }
                r5 = 0
                java.lang.reflect.Method r1 = r1.getMethod(r12, r5)     // Catch:{ all -> 0x010f }
                java.lang.Object r0 = r1.invoke(r0, r5)     // Catch:{ all -> 0x010f }
                java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x010f }
                int r0 = r0.intValue()     // Catch:{ all -> 0x010f }
                r6[r7] = r0     // Catch:{ all -> 0x010c }
                int r7 = r7 + r2
                r5 = r17
                r1 = 0
                r15 = 153(0x99, float:2.14E-43)
                goto L_0x0080
            L_0x010c:
                r0 = move-exception
                goto L_0x02a4
            L_0x010f:
                r0 = move-exception
                goto L_0x029c
            L_0x0112:
                r0 = 0
            L_0x0113:
                int r1 = r0 + 1
                r0 = r6[r0]     // Catch:{ all -> 0x010c }
                int r0 = r4.a(r0)     // Catch:{ all -> 0x010c }
                r5 = 16
                r7 = 14
                r9 = 27
                r10 = 4
                r11 = 5
                r14 = 3
                switch(r0) {
                    case -23: goto L_0x0290;
                    case -22: goto L_0x0279;
                    case -21: goto L_0x0275;
                    case -20: goto L_0x0269;
                    case -19: goto L_0x0256;
                    case -18: goto L_0x0242;
                    case -17: goto L_0x0233;
                    case -16: goto L_0x0230;
                    case -15: goto L_0x022c;
                    case -14: goto L_0x021b;
                    case -13: goto L_0x0208;
                    case -12: goto L_0x01fa;
                    case -11: goto L_0x01f7;
                    case -10: goto L_0x01e8;
                    case -9: goto L_0x01d3;
                    case -8: goto L_0x019b;
                    case -7: goto L_0x0194;
                    case -6: goto L_0x014d;
                    case -5: goto L_0x014a;
                    case -4: goto L_0x0144;
                    case -3: goto L_0x0139;
                    case -2: goto L_0x0131;
                    case -1: goto L_0x012e;
                    default: goto L_0x0127;
                }     // Catch:{ all -> 0x010c }
            L_0x0127:
                r0 = 2
            L_0x0128:
                r10 = 0
                r15 = 68
                r16 = 0
                goto L_0x0142
            L_0x012e:
                r0 = 13
                goto L_0x0113
            L_0x0131:
                java.lang.Boolean r0 = f10299e     // Catch:{ all -> 0x010c }
                r4.f10890g = r0     // Catch:{ all -> 0x010c }
                r4.a(r2)     // Catch:{ all -> 0x010c }
                goto L_0x0127
            L_0x0139:
                r0 = 2
                r4.a(r0)     // Catch:{ all -> 0x010c }
                int r5 = r4.f10886c     // Catch:{ all -> 0x010c }
                if (r5 != 0) goto L_0x0142
                r1 = 4
            L_0x0142:
                r0 = r1
                goto L_0x0113
            L_0x0144:
                r0 = 2
                r1 = 42
                r0 = 42
                goto L_0x0113
            L_0x014a:
                r0 = 40
                goto L_0x0113
            L_0x014d:
                r0 = 2
                r4.f10888e = r2     // Catch:{ all -> 0x010c }
                r4.a(r14)     // Catch:{ all -> 0x010c }
                r4.a(r10)     // Catch:{ all -> 0x010c }
                java.lang.Object r5 = r4.f10891h     // Catch:{ all -> 0x010c }
                short r7 = (short) r13
                short r9 = (short) r9
                java.lang.Object[] r10 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r8, r7, r9, r10)     // Catch:{ all -> 0x010f }
                r7 = 0
                r9 = r10[r7]     // Catch:{ all -> 0x010f }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x010f }
                java.lang.Class r7 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x010f }
                r9 = 54
                byte r9 = (byte) r9     // Catch:{ all -> 0x010f }
                r10 = 134(0x86, float:1.88E-43)
                short r10 = (short) r10     // Catch:{ all -> 0x010f }
                byte[] r14 = f10301h     // Catch:{ all -> 0x010f }
                r15 = 44
                byte r14 = r14[r15]     // Catch:{ all -> 0x010f }
                short r14 = (short) r14     // Catch:{ all -> 0x010f }
                java.lang.Object[] r15 = new java.lang.Object[r2]     // Catch:{ all -> 0x010f }
                f(r9, r10, r14, r15)     // Catch:{ all -> 0x010f }
                r9 = 0
                r10 = r15[r9]     // Catch:{ all -> 0x010f }
                java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x010f }
                r9 = 0
                java.lang.reflect.Method r7 = r7.getMethod(r10, r9)     // Catch:{ all -> 0x010f }
                java.lang.Object r5 = r7.invoke(r5, r9)     // Catch:{ all -> 0x010f }
                java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x010f }
                boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x010f }
                r4.f10888e = r5     // Catch:{ all -> 0x010c }
                r4.a(r11)     // Catch:{ all -> 0x010c }
                goto L_0x0128
            L_0x0194:
                r0 = 2
                r1 = 28
                r0 = 28
                goto L_0x0113
            L_0x019b:
                r0 = 2
                short r5 = (short) r13     // Catch:{ all -> 0x010c }
                short r7 = (short) r9     // Catch:{ all -> 0x010c }
                java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x010c }
                f(r8, r5, r7, r9)     // Catch:{ all -> 0x010c }
                r5 = 0
                r7 = r9[r5]     // Catch:{ all -> 0x010c }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x010c }
                java.lang.Class r5 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x010c }
                byte r7 = (byte) r12     // Catch:{ all -> 0x010c }
                r9 = 142(0x8e, float:1.99E-43)
                short r9 = (short) r9     // Catch:{ all -> 0x010c }
                byte[] r10 = f10301h     // Catch:{ all -> 0x010c }
                r15 = 68
                byte r10 = r10[r15]     // Catch:{ all -> 0x010c }
                short r10 = (short) r10     // Catch:{ all -> 0x010c }
                java.lang.Object[] r11 = new java.lang.Object[r2]     // Catch:{ all -> 0x010c }
                f(r7, r9, r10, r11)     // Catch:{ all -> 0x010c }
                r16 = 0
                r7 = r11[r16]     // Catch:{ all -> 0x010c }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x010c }
                java.lang.reflect.Field r5 = r5.getField(r7)     // Catch:{ all -> 0x010c }
                r9 = 0
                java.lang.Object r5 = r5.get(r9)     // Catch:{ all -> 0x010c }
                r4.f10890g = r5     // Catch:{ all -> 0x010c }
                r4.a(r2)     // Catch:{ all -> 0x010c }
            L_0x01d0:
                r10 = r9
                goto L_0x0142
            L_0x01d3:
                r0 = 2
                r9 = 0
                r15 = 68
                r16 = 0
                r4.f10888e = r2     // Catch:{ all -> 0x010c }
                r4.a(r14)     // Catch:{ all -> 0x010c }
                r4.a(r10)     // Catch:{ all -> 0x010c }
                java.lang.Object r5 = r4.f10891h     // Catch:{ all -> 0x010c }
                java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x010c }
                f10299e = r5     // Catch:{ all -> 0x010c }
                goto L_0x01d0
            L_0x01e8:
                r16 = 0
                r0 = 7
                r4.a(r0)     // Catch:{ all -> 0x010c }
                int r0 = r4.f10886c     // Catch:{ all -> 0x010c }
                if (r0 == 0) goto L_0x01f4
                r1 = 1
                goto L_0x01f5
            L_0x01f4:
                r1 = 0
            L_0x01f5:
                monitor-exit(r3)
                return r1
            L_0x01f7:
                r0 = 1
                goto L_0x0113
            L_0x01fa:
                r0 = 2
                r9 = 0
                r15 = 68
                r16 = 0
                int r5 = f10295a     // Catch:{ all -> 0x010c }
                r4.f10888e = r5     // Catch:{ all -> 0x010c }
                r4.a(r11)     // Catch:{ all -> 0x010c }
                goto L_0x01d0
            L_0x0208:
                r0 = 2
                r9 = 0
                r15 = 68
                r16 = 0
                r4.f10888e = r2     // Catch:{ all -> 0x010c }
                r4.a(r14)     // Catch:{ all -> 0x010c }
                r4.a(r7)     // Catch:{ all -> 0x010c }
                int r5 = r4.f10886c     // Catch:{ all -> 0x010c }
                f10298d = r5     // Catch:{ all -> 0x010c }
                goto L_0x01d0
            L_0x021b:
                r0 = 2
                r9 = 0
                r15 = 68
                r16 = 0
                r4.a(r5)     // Catch:{ all -> 0x010c }
                int r5 = r4.f10886c     // Catch:{ all -> 0x010c }
                if (r5 != 0) goto L_0x0142
                r1 = 26
                goto L_0x0142
            L_0x022c:
                r0 = 27
                goto L_0x0113
            L_0x0230:
                r0 = 5
                goto L_0x0113
            L_0x0233:
                r0 = 2
                r10 = 0
                r15 = 68
                r16 = 0
                int r5 = f10298d     // Catch:{ all -> 0x010c }
                r4.f10888e = r5     // Catch:{ all -> 0x010c }
                r4.a(r11)     // Catch:{ all -> 0x010c }
                goto L_0x0142
            L_0x0242:
                r0 = 2
                r10 = 0
                r15 = 68
                r16 = 0
                r4.f10888e = r2     // Catch:{ all -> 0x010c }
                r4.a(r14)     // Catch:{ all -> 0x010c }
                r4.a(r7)     // Catch:{ all -> 0x010c }
                int r5 = r4.f10886c     // Catch:{ all -> 0x010c }
                f10295a = r5     // Catch:{ all -> 0x010c }
                goto L_0x0142
            L_0x0256:
                r0 = 2
                r10 = 0
                r15 = 68
                r16 = 0
                r5 = 20
                r4.a(r5)     // Catch:{ all -> 0x010c }
                int r5 = r4.f10886c     // Catch:{ all -> 0x010c }
                if (r5 != 0) goto L_0x0142
                r1 = 37
                goto L_0x0142
            L_0x0269:
                r0 = 2
                r10 = 0
                r15 = 68
                r16 = 0
                r1 = 38
                r0 = 38
                goto L_0x0113
            L_0x0275:
                r0 = 16
                goto L_0x0113
            L_0x0279:
                r0 = 2
                r10 = 0
                r15 = 68
                r16 = 0
                r1 = 21
                r4.a(r1)     // Catch:{ all -> 0x010c }
                int r1 = r4.f10886c     // Catch:{ all -> 0x010c }
                if (r1 == 0) goto L_0x028c
                r1 = 18
                goto L_0x0142
            L_0x028c:
                r1 = 8
                goto L_0x0142
            L_0x0290:
                r0 = 2
                r10 = 0
                r15 = 68
                r16 = 0
                r1 = 39
                r0 = 39
                goto L_0x0113
            L_0x029c:
                java.lang.Throwable r1 = r0.getCause()     // Catch:{ all -> 0x010c }
                if (r1 == 0) goto L_0x02a3
                throw r1     // Catch:{ all -> 0x010c }
            L_0x02a3:
                throw r0     // Catch:{ all -> 0x010c }
            L_0x02a4:
                monitor-exit(r3)     // Catch:{ all -> 0x010c }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.e.a(android.content.Context):boolean");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$g(byte r5, byte r6, short r7) {
        /*
            int r6 = r6 * 3
            int r6 = 4 - r6
            int r7 = r7 * 2
            int r0 = 1 - r7
            byte[] r1 = $$c
            int r5 = 76 - r5
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            r3 = -1
            if (r1 != 0) goto L_0x0016
            r4 = r6
            goto L_0x0025
        L_0x0016:
            int r3 = r3 + 1
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r7) goto L_0x0023
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L_0x0023:
            byte r4 = r1[r6]
        L_0x0025:
            int r6 = r6 + 1
            int r5 = r5 + r4
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.$$g(byte, byte, short):java.lang.String");
    }

    static {
        init$2();
        init$1();
        init$0();
        f10267t = 0;
        d();
        Color.rgb(0, 0, 0);
        TextUtils.indexOf("", '0');
        TextUtils.getOffsetBefore("", 0);
        TextUtils.indexOf("", "");
        TextUtils.indexOf("", "", 0);
        Object[] objArr = new Object[1];
        q((byte) (-80 - Color.green(0)), -2009472918 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 60, (short) (-101 - TextUtils.indexOf("", "", 0, 0)), -120820028 - Color.alpha(0), objArr);
        String intern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        s((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1, "\u001b\u0018\u0015\u000e￯￴￹￼￠ￚ\u001f", 222 - Process.getGidForName(""), 12 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), false, objArr2);
        String intern2 = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        s(5 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), "\u0000￺\u0001\u0004\u0007\u000bￆ\u0011\u0010\u0007\n￨\u0003\u0007\u0007", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 243, 16 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), true, objArr3);
        j = new String[]{intern, intern2, ((String) objArr3[0]).intern()};
        int i6 = f10265p + 111;
        f10267t = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 37 / 0;
        }
    }

    public static synchronized void a() {
        synchronized (bu.class) {
            try {
                f10266r = (f10261l + 31) % 128;
                if (!cp.a()) {
                    int i6 = f10266r + 33;
                    f10261l = i6 % 128;
                    if (i6 % 2 != 0) {
                        throw null;
                    }
                    return;
                }
                cp.L(as.am, 2);
                cp.L(as.aj, f10251a);
                cp.L(as.ai, f10255e);
                cp.K(as.al, new JSONArray(f10253c).toString());
                cp.J(as.ak, f10252b);
                f10261l = (f10266r + 55) % 128;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public static void b() {
        String[] strArr;
        int length;
        if (!c(b.VirtualCamFilesDetected)) {
            boolean z9 = true;
            Object[] objArr = new Object[1];
            q((byte) ((Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 61), -2009472929 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0) - 63, (short) (20 - View.resolveSizeAndState(0, 0, 0)), -120820088 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), objArr);
            File file = new File(((String) objArr[0]).intern());
            if (file.exists() && file.isDirectory()) {
                int i6 = f10261l + 71;
                f10266r = i6 % 128;
                if (i6 % 2 == 0) {
                    strArr = j;
                    length = strArr.length;
                } else {
                    strArr = j;
                    length = strArr.length;
                }
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        break;
                    } else if (new File(file, strArr[i9]).exists()) {
                        f10261l = (f10266r + 113) % 128;
                        break;
                    } else {
                        i9++;
                    }
                }
            }
            z9 = false;
            e(b.VirtualCamFilesDetected, z9);
            int i10 = f10266r + 79;
            f10261l = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 52 / 0;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized boolean c(com.facetec.sdk.bu.b r3) {
        /*
            java.lang.Class<com.facetec.sdk.bu> r0 = com.facetec.sdk.bu.class
            monitor-enter(r0)
            int r1 = f10266r     // Catch:{ all -> 0x0021 }
            int r1 = r1 + 13
            int r1 = r1 % 128
            f10261l = r1     // Catch:{ all -> 0x0021 }
            int r2 = f10255e     // Catch:{ all -> 0x0021 }
            int r3 = r3.f10294i     // Catch:{ all -> 0x0021 }
            r3 = r3 & r2
            r2 = 0
            if (r3 <= 0) goto L_0x0023
            int r1 = r1 + 39
            int r3 = r1 % 128
            f10266r = r3     // Catch:{ all -> 0x0021 }
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x001e
            goto L_0x001f
        L_0x001e:
            r2 = 1
        L_0x001f:
            monitor-exit(r0)
            return r2
        L_0x0021:
            r3 = move-exception
            goto L_0x0025
        L_0x0023:
            monitor-exit(r0)
            return r2
        L_0x0025:
            monitor-exit(r0)     // Catch:{ all -> 0x0021 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.c(com.facetec.sdk.bu$b):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0015, code lost:
        if (r3 == null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0018, code lost:
        if (r3 == null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001b, code lost:
        a(r3, (com.facetec.sdk.bu.a) com.facetec.sdk.bu.a.class.getField("h").get((java.lang.Object) null));
        r3 = f10266r + 55;
        f10261l = r3 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0036, code lost:
        if ((r3 % 2) != 0) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0038, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0039, code lost:
        throw null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object d(java.lang.Object[] r3) {
        /*
            r0 = 0
            r3 = r3[r0]
            android.content.Context r3 = (android.content.Context) r3
            int r1 = f10261l
            int r1 = r1 + 71
            int r2 = r1 % 128
            f10266r = r2
            int r1 = r1 % 2
            r2 = 0
            if (r1 != 0) goto L_0x0018
            r1 = 75
            int r1 = r1 / r0
            if (r3 != 0) goto L_0x001b
            goto L_0x001a
        L_0x0018:
            if (r3 != 0) goto L_0x001b
        L_0x001a:
            return r2
        L_0x001b:
            java.lang.Class<com.facetec.sdk.bu$a> r0 = com.facetec.sdk.bu.a.class
            java.lang.String r1 = "h"
            java.lang.reflect.Field r0 = r0.getField(r1)
            java.lang.Object r0 = r0.get(r2)
            com.facetec.sdk.bu$a r0 = (com.facetec.sdk.bu.a) r0
            a(r3, r0)
            int r3 = f10266r
            int r3 = r3 + 55
            int r0 = r3 % 128
            f10261l = r0
            int r3 = r3 % 2
            if (r3 != 0) goto L_0x0039
            return r2
        L_0x0039:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.d(java.lang.Object[]):java.lang.Object");
    }

    public static /* synthetic */ Object e(Object[] objArr, int i6, int i9, int i10, int i11, int i12, int i13) {
        int i14 = (-1100352524 * i10) + (-1552544754 * i11) + 1566572544;
        int i15 = ~i10;
        int i16 = ~i13;
        int i17 = (~(i15 | i16)) | (~(i15 | i11)) | (~(i16 | i11));
        int i18 = ~(i13 | i15);
        int i19 = i11 | i18 | (~(i16 | i10));
        int i20 = 226096115 * i19;
        int i21 = -1326448640 * i6;
        int i22 = (-877658112 * i12) + (2076180480 * i9) + i21 + i20 + (-226096115 * i18) + (i17 * -226096115) + i14;
        int i23 = (1728320405 * i12) + (-393945980 * i9) + i11 + i10 + i6;
        int i24 = i23 * i23;
        int i25 = i17 * -493;
        int i26 = i18 * -493;
        int i27 = i19 * 493;
        int i28 = i6 * -252835169;
        int i29 = i9 * 1574575612;
        int i30 = i12 * 147979147;
        int i31 = i24 * -1426456576;
        int i32 = i31 + i30 + i29 + i28 + i27 + i26 + i25 + (i10 * -252834676) + ((i11 * -252835662) - 192251156);
        int i33 = (i32 * i32 * 2075787264) + (214302720 * i24) + i22;
        if (i33 == 1) {
            return d(objArr);
        }
        if (i33 != 2) {
            return c(objArr);
        }
        f10266r = (f10261l + 91) % 128;
        db.d(new C0514y0(7));
        f10266r = (f10261l + 71) % 128;
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v169, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v226, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v282, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v235, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v286, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v259, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v251, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v253, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v280, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v222, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0a70  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0af6  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0c79  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x0cdd  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x0d92  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x0f42  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0f9f  */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x1086  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x10eb  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x11b3  */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x131a  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x1397  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x148f  */
    /* JADX WARNING: Removed duplicated region for block: B:237:0x14f0  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x15b8  */
    /* JADX WARNING: Removed duplicated region for block: B:254:0x1654  */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x171b  */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x1789  */
    /* JADX WARNING: Removed duplicated region for block: B:291:0x18b0  */
    /* JADX WARNING: Removed duplicated region for block: B:296:0x1918  */
    /* JADX WARNING: Removed duplicated region for block: B:301:0x19d1  */
    /* JADX WARNING: Removed duplicated region for block: B:316:0x1ae4  */
    /* JADX WARNING: Removed duplicated region for block: B:317:0x1b4d  */
    /* JADX WARNING: Removed duplicated region for block: B:338:0x1c84  */
    /* JADX WARNING: Removed duplicated region for block: B:343:0x1ced  */
    /* JADX WARNING: Removed duplicated region for block: B:348:0x1dad  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0337  */
    /* JADX WARNING: Removed duplicated region for block: B:376:0x1f09  */
    /* JADX WARNING: Removed duplicated region for block: B:378:0x1f6c  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x03ab  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x04a8  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x050a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x05bc  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x06e1  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0745  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x07fd  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x085c  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x091e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void f() {
        /*
            r2 = 46014(0xb3be, float:6.448E-41)
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r7 = 4
            r8 = 2
            r9 = 3
            r10 = 0
            r12 = 1
            int r13 = android.view.View.MeasureSpec.getMode(r10)
            int r14 = 1 - r13
            double r15 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r10)
            r17 = 0
            r13 = 48
            r20 = 0
            java.lang.String r3 = ""
            java.lang.String r19 = "\b￾\u000b\u0001\u000f\f\u0006\u0001ￋ\f\u0010ￋ￰\u0016\u0010\u0011\u0002\n￠\t\f\u0000"
            r22 = 0
            r23 = -2009472982(0xffffffff8839e02a, float:-5.5934916E-34)
            r24 = -120820036(0xfffffffff8cc6ebc, float:-3.3171079E34)
            r25 = -2009472969(0xffffffff8839e037, float:-5.5934976E-34)
            java.lang.String r27 = "\b\b￻\u0004\nￗ\u0006\u0006\u0002￿￹￷\n￿\u0005\u0004￹\u000b"
            r30 = 0
            int r4 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            int r4 = 238 - r4
            long r15 = android.os.SystemClock.elapsedRealtime()
            int r17 = (r15 > r20 ? 1 : (r15 == r20 ? 0 : -1))
            int r17 = r17 + 21
            java.lang.Object[] r15 = new java.lang.Object[r12]
            r26 = r15
            r15 = r19
            r16 = r4
            r18 = r22
            r19 = r26
            s(r14, r15, r16, r17, r18, r19)
            r4 = r26[r10]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            int r14 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)
            int r14 = r14 + 64
            byte r14 = (byte) r14
            int r15 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r15 = r15 >> 16
            int r34 = r15 + r23
            int r15 = android.text.TextUtils.lastIndexOf(r3, r13)
            int r35 = -61 - r15
            int r15 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r15 = r15 >> 16
            int r15 = r15 + -120
            short r15 = (short) r15
            long r16 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r18 = (r16 > r20 ? 1 : (r16 == r20 ? 0 : -1))
            int r37 = r18 + r24
            java.lang.Object[] r1 = new java.lang.Object[r12]
            r33 = r14
            r36 = r15
            r38 = r1
            q(r33, r34, r35, r36, r37, r38)
            r1 = r1[r10]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            int r14 = android.text.TextUtils.getTrimmedLength(r3)
            int r14 = 67 - r14
            byte r14 = (byte) r14
            long r17 = android.os.Process.getElapsedCpuTime()
            int r15 = (r17 > r20 ? 1 : (r17 == r20 ? 0 : -1))
            int r34 = r15 + r25
            int r15 = android.text.TextUtils.getOffsetBefore(r3, r10)
            int r35 = -49 - r15
            int r15 = android.view.View.resolveSize(r10, r10)
            int r15 = 127 - r15
            short r15 = (short) r15
            r17 = -120820087(0xfffffffff8cc6e89, float:-3.3170952E34)
            char r18 = android.text.AndroidCharacter.getMirror(r13)
            int r37 = r18 + r17
            java.lang.Object[] r5 = new java.lang.Object[r12]
            r33 = r14
            r36 = r15
            r38 = r5
            q(r33, r34, r35, r36, r37, r38)
            r5 = r5[r10]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            int r14 = android.text.TextUtils.lastIndexOf(r3, r13, r10)
            int r26 = 15 - r14
            int r14 = android.widget.ExpandableListView.getPackedPositionType(r20)
            int r14 = 245 - r14
            int r15 = android.text.TextUtils.getCapsMode(r3, r10, r10)
            int r29 = 18 - r15
            java.lang.Object[] r15 = new java.lang.Object[r12]
            r28 = r14
            r31 = r15
            s(r26, r27, r28, r29, r30, r31)
            r14 = r15[r10]
            java.lang.String r14 = (java.lang.String) r14
            java.lang.String r14 = r14.intern()
            r15 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)
            if (r15 != 0) goto L_0x0122
            int r15 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r15 = r15 >> 16
            int r22 = 23 - r15
            int r15 = android.text.TextUtils.indexOf(r3, r3)
            int r15 = r15 + r2
            char r15 = (char) r15
            int r0 = android.graphics.ImageFormat.getBitsPerPixel(r10)
            int r0 = r0 + 902
            byte r13 = (byte) r9
            int r11 = r13 + -4
            byte r11 = (byte) r11
            int r7 = r11 + 1
            byte r7 = (byte) r7
            java.lang.Object[] r9 = new java.lang.Object[r12]
            u(r13, r11, r7, r9)
            r7 = r9[r10]
            r27 = r7
            java.lang.String r27 = (java.lang.String) r27
            r28 = 0
            r25 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r26 = 0
            r23 = r15
            r24 = r0
            java.lang.Object r15 = com.facetec.sdk.jf.c(r22, r23, r24, r25, r26, r27, r28)
        L_0x0122:
            java.lang.reflect.Field r15 = (java.lang.reflect.Field) r15
            r0 = 0
            long r22 = r15.getLong(r0)
            r24 = -1
            int r7 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r7 == 0) goto L_0x0232
            int r7 = f10261l
            int r7 = r7 + 7
            int r9 = r7 % 128
            f10266r = r9
            int r7 = r7 % r8
            if (r7 != 0) goto L_0x0159
            r26 = 2024(0x7e8, double:1.0E-320)
            long r22 = r22 & r26
            java.lang.Class r7 = java.lang.Class.forName(r4)
            java.lang.Class[] r9 = new java.lang.Class[r12]
            java.lang.reflect.Method r7 = r7.getDeclaredMethod(r1, r9)
            java.lang.Object[] r9 = new java.lang.Object[r12]
            java.lang.Object r7 = r7.invoke(r0, r9)
            java.lang.Long r7 = (java.lang.Long) r7
            long r26 = r7.longValue()
            int r7 = (r22 > r26 ? 1 : (r22 == r26 ? 0 : -1))
            if (r7 < 0) goto L_0x0232
            goto L_0x0177
        L_0x0159:
            r26 = 2024(0x7e8, double:1.0E-320)
            long r22 = r22 + r26
            java.lang.Class r7 = java.lang.Class.forName(r4)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r7 = r7.getDeclaredMethod(r1, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r7 = r7.invoke(r0, r9)
            java.lang.Long r7 = (java.lang.Long) r7
            long r26 = r7.longValue()
            int r7 = (r22 > r26 ? 1 : (r22 == r26 ? 0 : -1))
            if (r7 < 0) goto L_0x0232
        L_0x0177:
            r7 = 1708790370(0x65da1262, float:1.28726875E23)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)
            if (r7 != 0) goto L_0x01b6
            long r22 = android.widget.ExpandableListView.getPackedPositionForGroup(r10)
            r36 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r37 = 0
            int r7 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            int r33 = r7 + 23
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r10)
            int r2 = r2 - r7
            char r2 = (char) r2
            int r7 = android.view.KeyEvent.normalizeMetaState(r10)
            int r7 = 901 - r7
            byte r9 = (byte) r8
            r11 = 3
            int r13 = r9 + -3
            byte r11 = (byte) r13
            int r13 = r11 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r9, r11, r13, r15)
            r9 = r15[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r2
            r35 = r7
            java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x01b6:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            java.lang.Object r2 = r7.get(r0)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r7 = 4
            java.lang.Object[] r9 = new java.lang.Object[r7]
            int[] r7 = new int[r12]
            r9[r12] = r7
            int[] r7 = new int[r12]
            r9[r8] = r7
            int[] r11 = new int[r12]
            r13 = 3
            r9[r13] = r11
            r15 = r2[r13]
            int[] r15 = (int[]) r15
            r13 = r15[r10]
            r15 = r2[r8]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r2 = r2[r10]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r11 = (int[]) r11
            r11[r10] = r13
            int[] r7 = (int[]) r7
            r7[r10] = r15
            r9[r10] = r2
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            int r2 = r2.getPriority()
            int r7 = ~r2
            r11 = -587604859(0xffffffffdcf9dc85, float:-5.62637864E17)
            r11 = r11 | r7
            int r11 = ~r11
            r13 = 570819442(0x22060372, float:1.816221E-18)
            r11 = r11 | r13
            int r11 = r11 * -1188
            r15 = -151963961(0xfffffffff6f136c7, float:-2.4462003E33)
            int r11 = r11 + r15
            r15 = 587604858(0x2306237a, float:7.271667E-18)
            r2 = r2 | r15
            int r2 = ~r2
            r2 = r2 | r13
            r13 = 841440242(0x32275bf2, float:9.741585E-9)
            r13 = r13 | r7
            int r13 = ~r13
            r2 = r2 | r13
            int r2 = r2 * 594
            int r2 = r2 + r11
            r7 = r7 | r15
            int r7 = ~r7
            r11 = -858225659(0xffffffffccd88405, float:-1.13516584E8)
            r7 = r7 | r11
            r7 = r7 | r13
            r11 = 594(0x252, float:8.32E-43)
            r13 = 745564202(0x2c70682a, float:3.4163874E-12)
            int r2 = android.support.v4.media.session.h.k(r7, r11, r2, r13)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r11 = r2 << 5
            r2 = r2 ^ r11
            r7 = r9[r12]
            int[] r7 = (int[]) r7
            r7[r10] = r2
        L_0x022f:
            r0 = 2
            goto L_0x0328
        L_0x0232:
            r7 = -1521222092(0xffffffffa553fe34, float:-1.838746E-16)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0271 }
            java.lang.Object[] r9 = new java.lang.Object[r12]     // Catch:{ all -> 0x0271 }
            r9[r10] = r7     // Catch:{ all -> 0x0271 }
            r7 = -1014050091(0xffffffffc38ed2d5, float:-285.64713)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0271 }
            if (r7 != 0) goto L_0x0274
            r11 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r11)     // Catch:{ all -> 0x0271 }
            int r33 = r7 + -26
            int r7 = android.text.TextUtils.getCapsMode(r3, r10, r10)     // Catch:{ all -> 0x0271 }
            char r7 = (char) r7     // Catch:{ all -> 0x0271 }
            int r11 = android.widget.ExpandableListView.getPackedPositionChild(r20)     // Catch:{ all -> 0x0271 }
            int r11 = 878 - r11
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0271 }
            java.lang.Class r15 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0271 }
            r13[r10] = r15     // Catch:{ all -> 0x0271 }
            r36 = 320182011(0x131596fb, float:1.8880883E-27)
            r37 = 0
            r38 = 0
            r34 = r7
            r35 = r11
            r39 = r13
            java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0271 }
            goto L_0x0274
        L_0x0271:
            r0 = move-exception
            goto L_0x209c
        L_0x0274:
            java.lang.reflect.Constructor r7 = (java.lang.reflect.Constructor) r7     // Catch:{ all -> 0x0271 }
            java.lang.Object r7 = r7.newInstance(r9)     // Catch:{ all -> 0x0271 }
            java.lang.Object[] r9 = com.facetec.sdk.gd.AnonymousClass1.a$596e44df(r7)
            r7 = 1708790370(0x65da1262, float:1.28726875E23)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)
            if (r7 != 0) goto L_0x02bd
            int r7 = android.view.View.MeasureSpec.getMode(r10)
            int r33 = r7 + 23
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r10)
            int r7 = r7 + r2
            char r2 = (char) r7
            int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r7 = r7 >> 16
            int r7 = r7 + 901
            byte r11 = (byte) r8
            r13 = 3
            int r15 = r11 + -3
            byte r13 = (byte) r15
            int r15 = r13 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r8 = new java.lang.Object[r12]
            u(r11, r13, r15, r8)
            r8 = r8[r10]
            r38 = r8
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r37 = 0
            r34 = r2
            r35 = r7
            java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x02bd:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r7.set(r0, r9)
            java.lang.Class r2 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x2096 }
            java.lang.Class[] r7 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x2096 }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r1, r7)     // Catch:{ Exception -> 0x2096 }
            java.lang.Object[] r7 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x2096 }
            java.lang.Object r2 = r2.invoke(r0, r7)     // Catch:{ Exception -> 0x2096 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x2096 }
            long r7 = r2.longValue()     // Catch:{ Exception -> 0x2096 }
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            r7 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)
            if (r7 != 0) goto L_0x0320
            int r7 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r7 = r7 >> 16
            int r33 = r7 + 23
            int r7 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r7 = (byte) r7
            r8 = 46013(0xb3bd, float:6.4478E-41)
            int r8 = r8 - r7
            char r7 = (char) r8
            int r8 = android.graphics.Color.green(r10)
            int r8 = r8 + 901
            r11 = 3
            byte r13 = (byte) r11
            r11 = 4
            int r15 = r13 + -4
            byte r11 = (byte) r15
            int r15 = r11 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r0 = new java.lang.Object[r12]
            u(r13, r11, r15, r0)
            r0 = r0[r10]
            r38 = r0
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r37 = 0
            r34 = r7
            r35 = r8
            java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x0320:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r0 = 0
            r7.set(r0, r2)
            goto L_0x022f
        L_0x0328:
            r2 = r9[r0]
            int[] r2 = (int[]) r2
            r0 = r2[r10]
            r2 = 3
            r7 = r9[r2]
            int[] r7 = (int[]) r7
            r2 = r7[r10]
            if (r2 != r0) goto L_0x03ab
            int r0 = f10261l
            int r0 = r0 + 91
            int r0 = r0 % 128
            f10266r = r0
            r0 = 4
            java.lang.Object[] r2 = new java.lang.Object[r0]
            int[] r0 = new int[r12]
            r2[r12] = r0
            int[] r0 = new int[r12]
            r11 = 2
            r2[r11] = r0
            int[] r13 = new int[r12]
            r15 = 3
            r2[r15] = r13
            r22 = r9[r12]
            int[] r22 = (int[]) r22
            r26 = r22[r10]
            r22 = r9[r15]
            int[] r22 = (int[]) r22
            r15 = r22[r10]
            r27 = r9[r11]
            int[] r27 = (int[]) r27
            r11 = r27[r10]
            r9 = r9[r10]
            java.lang.String[] r9 = (java.lang.String[]) r9
            int[] r13 = (int[]) r13
            r13[r10] = r15
            int[] r0 = (int[]) r0
            r0[r10] = r11
            r2[r10] = r9
            r0 = 1787628851(0x6a8d0d33, float:8.526044E25)
            int r0 = android.support.v4.media.session.h.i(r0)
            r9 = 818129698(0x30c3ab22, float:1.4236756E-9)
            r9 = r9 | r0
            int r9 = ~r9
            r11 = 254034072(0xf244098, float:8.0982646E-30)
            r9 = r9 | r11
            int r9 = r9 * 576
            r11 = 73542839(0x4622cb7, float:2.6586704E-36)
            int r9 = r9 + r11
            int r0 = ~r0
            r11 = 1072163770(0x3fe7ebba, float:1.8118813)
            r0 = r0 | r11
            int r0 = ~r0
            r11 = 817931010(0x30c0a302, float:1.4016168E-9)
            r0 = r0 | r11
            int r0 = r0 * 576
            int r0 = r0 + r9
            r9 = 294737408(0x11915600, float:2.2929968E-28)
            int r0 = r0 + r9
            int r0 = r0 + r26
            int r9 = r0 << 13
            r0 = r0 ^ r9
            int r9 = r0 >>> 17
            r0 = r0 ^ r9
            r9 = 5
            int r11 = r0 << 5
            r0 = r0 ^ r11
            r2 = r2[r12]
            int[] r2 = (int[]) r2
            r2[r10] = r0
            goto L_0x049f
        L_0x03ab:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r13 = r9[r10]
            java.lang.String[] r13 = (java.lang.String[]) r13
            if (r13 == 0) goto L_0x03c1
            r15 = 0
        L_0x03b7:
            int r7 = r13.length
            if (r15 >= r7) goto L_0x03c1
            r7 = r13[r15]
            r11.add(r7)
            int r15 = r15 + r12
            goto L_0x03b7
        L_0x03c1:
            r0 = r0 ^ r2
            r7 = r9
            long r8 = (long) r0
            r27 = 2537443575847714816(0x2336cf7d00000000, double:4.788691260379319E-139)
            long r8 = r8 ^ r27
            r0 = 2
            java.lang.Object[] r11 = new java.lang.Object[r0]     // Catch:{ all -> 0x2070 }
            r27 = 590794623(0x2336cf7f, double:2.91891327E-315)
            java.lang.Long r0 = java.lang.Long.valueOf(r27)     // Catch:{ all -> 0x2070 }
            r11[r12] = r0     // Catch:{ all -> 0x2070 }
            java.lang.Long r0 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x2070 }
            r11[r10] = r0     // Catch:{ all -> 0x2070 }
            byte[] r0 = $$d     // Catch:{ all -> 0x2070 }
            r2 = 8
            byte r8 = r0[r2]     // Catch:{ all -> 0x2070 }
            int r8 = -r8
            byte r8 = (byte) r8     // Catch:{ all -> 0x2070 }
            r9 = 284(0x11c, float:3.98E-43)
            byte r13 = r0[r9]     // Catch:{ all -> 0x2070 }
            short r9 = (short) r13     // Catch:{ all -> 0x2070 }
            r13 = 5
            byte r15 = r0[r13]     // Catch:{ all -> 0x2070 }
            int r13 = -r15
            byte r13 = (byte) r13     // Catch:{ all -> 0x2070 }
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ all -> 0x2070 }
            v(r8, r9, r13, r15)     // Catch:{ all -> 0x2070 }
            r8 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x2070 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x2070 }
            r9 = 56
            byte r13 = r0[r9]     // Catch:{ all -> 0x2070 }
            int r13 = r13 - r12
            byte r9 = (byte) r13     // Catch:{ all -> 0x2070 }
            r13 = 111(0x6f, float:1.56E-43)
            byte r15 = r0[r13]     // Catch:{ all -> 0x2070 }
            int r13 = -r15
            short r13 = (short) r13     // Catch:{ all -> 0x2070 }
            r15 = 11
            byte r0 = r0[r15]     // Catch:{ all -> 0x2070 }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x2070 }
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ all -> 0x2070 }
            v(r9, r13, r0, r15)     // Catch:{ all -> 0x2070 }
            r0 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x2070 }
            r9 = 2
            java.lang.Class[] r13 = new java.lang.Class[r9]     // Catch:{ all -> 0x2070 }
            java.lang.Class r9 = java.lang.Long.TYPE     // Catch:{ all -> 0x2070 }
            r13[r10] = r9     // Catch:{ all -> 0x2070 }
            r13[r12] = r9     // Catch:{ all -> 0x2070 }
            java.lang.reflect.Method r0 = r8.getMethod(r0, r13)     // Catch:{ all -> 0x2070 }
            r8 = 0
            r0.invoke(r8, r11)     // Catch:{ all -> 0x2070 }
            r0 = 4
            java.lang.Object[] r8 = new java.lang.Object[r0]
            int[] r0 = new int[r12]
            r8[r12] = r0
            int[] r0 = new int[r12]
            r9 = 2
            r8[r9] = r0
            int[] r11 = new int[r12]
            r13 = 3
            r8[r13] = r11
            r15 = r7[r12]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r22 = r7[r13]
            int[] r22 = (int[]) r22
            r13 = r22[r10]
            r27 = r7[r9]
            int[] r27 = (int[]) r27
            r9 = r27[r10]
            r7 = r7[r10]
            java.lang.String[] r7 = (java.lang.String[]) r7
            int[] r11 = (int[]) r11
            r11[r10] = r13
            int[] r0 = (int[]) r0
            r0[r10] = r9
            r8[r10] = r7
            int r0 = java.lang.Thread.activeCount()
            int r7 = ~r0
            r9 = -132494784(0xfffffffff81a4a40, float:-1.2517495E34)
            r9 = r9 | r7
            int r9 = ~r9
            r11 = 121340600(0x73b82b8, float:1.4106731E-34)
            r9 = r9 | r11
            int r9 = r9 * 519
            r13 = 1657257782(0x62c7bf36, float:1.8423401E21)
            int r9 = r9 + r13
            r13 = -12858632(0xffffffffff3bcaf8, float:-2.496195E38)
            r7 = r7 | r13
            int r7 = ~r7
            r13 = 134199231(0x7ffb7bf, float:3.8476132E-34)
            r13 = r13 | r0
            int r13 = ~r13
            r7 = r7 | r13
            int r7 = r7 * -519
            int r7 = r7 + r9
            r0 = r0 | r11
            int r0 = ~r0
            r9 = 132494783(0x7e5b5bf, float:3.4562911E-34)
            r0 = r0 | r9
            r9 = 519(0x207, float:7.27E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r9, r7, r15)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r9 = r0 << 5
            r0 = r0 ^ r9
            r7 = r8[r12]
            int[] r7 = (int[]) r7
            r7[r10] = r0
            int r0 = f10261l
            int r0 = r0 + 69
            int r0 = r0 % 128
            f10266r = r0
        L_0x049f:
            r0 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x04e0
            r7 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r3, r7, r10, r10)
            int r33 = 23 - r0
            int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r0 = r0 >> 24
            char r0 = (char) r0
            int r7 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r7 = r7 >> 16
            int r7 = 617 - r7
            byte r8 = (byte) r10
            int r9 = r8 + -1
            byte r9 = (byte) r9
            int r11 = r9 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r13 = new java.lang.Object[r12]
            u(r8, r9, r11, r13)
            r8 = r13[r10]
            r38 = r8
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r37 = 0
            r34 = r0
            r35 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x04e0:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r7 = 0
            long r8 = r0.getLong(r7)
            r0 = 0
            int r11 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            if (r11 == 0) goto L_0x05bc
            r27 = 1997(0x7cd, double:9.866E-321)
            long r8 = r8 + r27
            java.lang.Class r11 = java.lang.Class.forName(r4)
            java.lang.Class[] r13 = new java.lang.Class[r10]
            java.lang.reflect.Method r11 = r11.getDeclaredMethod(r1, r13)
            java.lang.Object[] r13 = new java.lang.Object[r10]
            java.lang.Object r11 = r11.invoke(r7, r13)
            java.lang.Long r11 = (java.lang.Long) r11
            long r27 = r11.longValue()
            int r7 = (r8 > r27 ? 1 : (r8 == r27 ? 0 : -1))
            if (r7 < 0) goto L_0x05bc
            r7 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)
            if (r7 != 0) goto L_0x054b
            int r7 = android.graphics.Color.green(r10)
            int r33 = 24 - r7
            int r7 = android.view.View.MeasureSpec.getMode(r10)
            char r7 = (char) r7
            int r8 = android.os.Process.getThreadPriority(r10)
            int r8 = r8 + 20
            r9 = 6
            int r8 = r8 >> r9
            int r8 = 617 - r8
            r9 = 2
            byte r11 = (byte) r9
            r9 = 3
            int r13 = r11 + -3
            byte r9 = (byte) r13
            int r13 = r9 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r11, r9, r13, r15)
            r9 = r15[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r37 = 0
            r34 = r7
            r35 = r8
            java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x054b:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r8 = 0
            java.lang.Object r7 = r7.get(r8)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            r8 = 4
            java.lang.Object[] r9 = new java.lang.Object[r8]
            int[] r8 = new int[r12]
            r9[r12] = r8
            int[] r11 = new int[r12]
            r13 = 2
            r9[r13] = r11
            int[] r11 = new int[r12]
            r13 = 3
            r9[r13] = r11
            r15 = r7[r12]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r27 = r7[r13]
            int[] r27 = (int[]) r27
            r13 = r27[r10]
            r7 = r7[r10]
            java.lang.String[] r7 = (java.lang.String[]) r7
            int[] r8 = (int[]) r8
            r8[r10] = r15
            int[] r11 = (int[]) r11
            r11[r10] = r13
            r9[r10] = r7
            java.lang.Runtime r7 = java.lang.Runtime.getRuntime()
            long r7 = r7.maxMemory()
            int r8 = (int) r7
            r7 = -974115213(0xffffffffc5f02e73, float:-7685.806)
            r11 = r7 | r8
            int r11 = ~r11
            r13 = 799663551(0x2fa9e5bf, float:3.0904165E-10)
            r11 = r11 | r13
            int r11 = r11 * 398
            r13 = 839043035(0x3202c7db, float:7.612438E-9)
            int r11 = r11 + r13
            int r8 = ~r8
            r7 = r7 | r8
            int r7 = ~r7
            r8 = 799663551(0x2fa9e5bf, float:3.0904165E-10)
            r7 = r7 | r8
            r8 = 398(0x18e, float:5.58E-43)
            r13 = -912462587(0xffffffffc99ced05, float:-1285536.6)
            int r7 = android.support.v4.media.session.h.k(r7, r8, r11, r13)
            int r8 = r7 << 13
            r7 = r7 ^ r8
            int r8 = r7 >>> 17
            r7 = r7 ^ r8
            r8 = 5
            int r11 = r7 << 5
            r7 = r7 ^ r11
            r8 = 2
            r11 = r9[r8]
            int[] r11 = (int[]) r11
            r11[r10] = r7
        L_0x05b9:
            r2 = 3
            goto L_0x06d3
        L_0x05bc:
            r8 = 2
            r7 = 3
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x0271 }
            r7 = -912462587(0xffffffffc99ced05, float:-1285536.6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0271 }
            r9[r8] = r7     // Catch:{ all -> 0x0271 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0271 }
            r9[r12] = r7     // Catch:{ all -> 0x0271 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0271 }
            r9[r10] = r7     // Catch:{ all -> 0x0271 }
            r7 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0271 }
            if (r7 != 0) goto L_0x0620
            int r7 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0271 }
            int r7 = r7 >> 16
            int r33 = 24 - r7
            int r7 = android.graphics.Color.alpha(r10)     // Catch:{ all -> 0x0271 }
            char r7 = (char) r7     // Catch:{ all -> 0x0271 }
            int r8 = android.widget.ExpandableListView.getPackedPositionChild(r20)     // Catch:{ all -> 0x0271 }
            int r8 = 616 - r8
            r11 = 2
            byte r13 = (byte) r11     // Catch:{ all -> 0x0271 }
            r11 = 3
            int r15 = r13 + -3
            byte r11 = (byte) r15     // Catch:{ all -> 0x0271 }
            int r15 = r11 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x0271 }
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch:{ all -> 0x0271 }
            u(r13, r11, r15, r2)     // Catch:{ all -> 0x0271 }
            r2 = r2[r10]     // Catch:{ all -> 0x0271 }
            r38 = r2
            java.lang.String r38 = (java.lang.String) r38     // Catch:{ all -> 0x0271 }
            r2 = 3
            java.lang.Class[] r11 = new java.lang.Class[r2]     // Catch:{ all -> 0x0271 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0271 }
            r11[r10] = r2     // Catch:{ all -> 0x0271 }
            r11[r12] = r2     // Catch:{ all -> 0x0271 }
            r13 = 2
            r11[r13] = r2     // Catch:{ all -> 0x0271 }
            r36 = 89278354(0x5524792, float:9.887298E-36)
            r37 = 0
            r34 = r7
            r35 = r8
            r39 = r11
            java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0271 }
        L_0x0620:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0271 }
            r2 = 0
            java.lang.Object r7 = r7.invoke(r2, r9)     // Catch:{ all -> 0x0271 }
            r9 = r7
            java.lang.Object[] r9 = (java.lang.Object[]) r9     // Catch:{ all -> 0x0271 }
            r2 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x066b
            float r2 = android.util.TypedValue.complexToFraction(r10, r0, r0)
            r36 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r37 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            int r33 = 24 - r2
            int r2 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r2 = r2 >> 16
            char r2 = (char) r2
            int r7 = android.graphics.Color.alpha(r10)
            int r7 = r7 + 617
            r8 = 2
            byte r11 = (byte) r8
            r8 = 3
            int r13 = r11 + -3
            byte r8 = (byte) r13
            int r13 = r8 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r11, r8, r13, r15)
            r8 = r15[r10]
            r38 = r8
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r2
            r35 = r7
            java.lang.Object r2 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x066b:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r7 = 0
            r2.set(r7, r9)
            java.lang.Class r2 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x2088 }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x2088 }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r1, r8)     // Catch:{ Exception -> 0x2088 }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x2088 }
            java.lang.Object r2 = r2.invoke(r7, r8)     // Catch:{ Exception -> 0x2088 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x2088 }
            long r7 = r2.longValue()     // Catch:{ Exception -> 0x2088 }
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            r7 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)
            if (r7 != 0) goto L_0x06cb
            long r7 = android.os.SystemClock.currentThreadTimeMillis()
            r36 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r37 = 0
            int r11 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            int r33 = r11 + 23
            long r7 = android.widget.ExpandableListView.getPackedPositionForGroup(r10)
            int r11 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            char r7 = (char) r11
            r8 = 16777833(0x1000269, float:2.3511616E-38)
            int r11 = android.graphics.Color.rgb(r10, r10, r10)
            int r35 = r11 + r8
            byte r8 = (byte) r10
            int r11 = r8 + -1
            byte r11 = (byte) r11
            int r13 = r11 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r8, r11, r13, r15)
            r8 = r15[r10]
            r38 = r8
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r7
            java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x06cb:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r8 = 0
            r7.set(r8, r2)
            goto L_0x05b9
        L_0x06d3:
            r7 = r9[r2]
            int[] r7 = (int[]) r7
            r2 = r7[r10]
            r7 = r9[r12]
            int[] r7 = (int[]) r7
            r7 = r7[r10]
            if (r7 != r2) goto L_0x0745
            r2 = 4
            java.lang.Object[] r7 = new java.lang.Object[r2]
            int[] r2 = new int[r12]
            r7[r12] = r2
            int[] r8 = new int[r12]
            r11 = 2
            r7[r11] = r8
            int[] r8 = new int[r12]
            r13 = 3
            r7[r13] = r8
            r15 = r9[r11]
            int[] r15 = (int[]) r15
            r11 = r15[r10]
            r15 = r9[r12]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r28 = r9[r13]
            int[] r28 = (int[]) r28
            r13 = r28[r10]
            r9 = r9[r10]
            java.lang.String[] r9 = (java.lang.String[]) r9
            int[] r2 = (int[]) r2
            r2[r10] = r15
            int[] r8 = (int[]) r8
            r8[r10] = r13
            r7[r10] = r9
            int r2 = java.lang.Thread.activeCount()
            r8 = -268830145(0xffffffffeff9fa3f, float:-1.5472859E29)
            int r9 = ~r2
            r8 = r8 | r9
            int r8 = r8 * -490
            r9 = -1915786139(0xffffffff8dcf6c65, float:-1.2783455E-30)
            int r8 = r8 + r9
            r9 = -514209741(0xffffffffe159c833, float:-2.5108558E20)
            r2 = r2 | r9
            int r2 = ~r2
            r9 = 245379596(0xea0320c, float:3.949124E-30)
            r2 = r2 | r9
            int r2 = r2 * 490
            int r2 = r2 + r8
            r8 = 398445304(0x17bfcaf8, float:1.2394322E-24)
            int r2 = r2 + r8
            int r2 = r2 + r11
            int r8 = r2 << 13
            r2 = r2 ^ r8
            int r8 = r2 >>> 17
            r2 = r2 ^ r8
            r8 = 5
            int r9 = r2 << 5
            r2 = r2 ^ r9
            r8 = 2
            r7 = r7[r8]
            int[] r7 = (int[]) r7
            r7[r10] = r2
            goto L_0x07f3
        L_0x0745:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r8 = r9[r10]
            java.lang.String[] r8 = (java.lang.String[]) r8
            if (r8 == 0) goto L_0x076f
            r11 = 0
        L_0x0751:
            int r13 = r8.length
            if (r11 >= r13) goto L_0x076f
            int r13 = f10261l
            int r13 = r13 + 63
            int r15 = r13 % 128
            f10266r = r15
            r15 = 2
            int r13 = r13 % r15
            if (r13 != 0) goto L_0x0768
            r13 = r8[r11]
            r2.add(r13)
            int r11 = r11 + 22
            goto L_0x0751
        L_0x0768:
            r13 = r8[r11]
            r2.add(r13)
            int r11 = r11 + r12
            goto L_0x0751
        L_0x076f:
            int[] r2 = new int[r7]
            int r8 = r7 + -1
            r2[r8] = r12
            int r7 = r7 * r8
            r8 = 2
            int r7 = r7 % r8
            int r7 = r7 - r12
            r2 = r2[r7]
            r7 = 0
            android.widget.Toast r2 = android.widget.Toast.makeText(r7, r2, r12)
            r2.show()
            r2 = 4
            java.lang.Object[] r7 = new java.lang.Object[r2]
            int[] r2 = new int[r12]
            r7[r12] = r2
            int[] r11 = new int[r12]
            r7[r8] = r11
            int[] r11 = new int[r12]
            r13 = 3
            r7[r13] = r11
            r15 = r9[r8]
            int[] r15 = (int[]) r15
            r8 = r15[r10]
            r15 = r9[r12]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r28 = r9[r13]
            int[] r28 = (int[]) r28
            r13 = r28[r10]
            r9 = r9[r10]
            java.lang.String[] r9 = (java.lang.String[]) r9
            int[] r2 = (int[]) r2
            r2[r10] = r15
            int[] r11 = (int[]) r11
            r11[r10] = r13
            r7[r10] = r9
            int r2 = java.lang.Thread.activeCount()
            r9 = 709988505(0x2a519099, float:1.8613096E-13)
            r9 = r9 | r2
            int r9 = ~r9
            r11 = 627340582(0x25647526, float:1.9815539E-16)
            r9 = r9 | r11
            int r9 = r9 * 672
            r13 = 376082399(0x166a8fdf, float:1.8947767E-25)
            int r9 = r9 + r13
            int r13 = ~r2
            r15 = -709988506(0xffffffffd5ae6f66, float:-2.39741845E13)
            r15 = r15 | r13
            int r15 = ~r15
            r2 = r2 | r11
            int r2 = ~r2
            r2 = r2 | r15
            int r2 = r2 * -672
            int r2 = r2 + r9
            r9 = -627340583(0xffffffffda9b8ad9, float:-2.1890643E16)
            r9 = r9 | r13
            int r9 = ~r9
            r11 = 86271270(0x5246526, float:7.729821E-36)
            r9 = r9 | r11
            r11 = 672(0x2a0, float:9.42E-43)
            int r2 = android.support.v4.media.session.h.k(r9, r11, r2, r8)
            int r8 = r2 << 13
            r2 = r2 ^ r8
            int r8 = r2 >>> 17
            r2 = r2 ^ r8
            r8 = 5
            int r9 = r2 << 5
            r2 = r2 ^ r9
            r8 = 2
            r7 = r7[r8]
            int[] r7 = (int[]) r7
            r7[r10] = r2
        L_0x07f3:
            r2 = -1931538801(0xffffffff8cdf0e8f, float:-3.4367352E-31)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            r7 = -1
            if (r2 != 0) goto L_0x0833
            int r2 = android.view.KeyEvent.getDeadChar(r10, r10)
            int r33 = 24 - r2
            r2 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r3, r2)
            int r2 = -1 - r8
            char r2 = (char) r2
            int r8 = android.view.View.resolveSize(r10, r10)
            int r8 = 546 - r8
            byte r9 = (byte) r10
            int r11 = r9 + -1
            byte r11 = (byte) r11
            int r13 = r11 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r9, r11, r13, r15)
            r9 = r15[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = 1547979425(0x5c444aa1, float:2.21004603E17)
            r37 = 0
            r34 = r2
            r35 = r8
            java.lang.Object r2 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x0833:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r8 = 0
            long r33 = r2.getLong(r8)
            int r2 = (r33 > r24 ? 1 : (r33 == r24 ? 0 : -1))
            if (r2 == 0) goto L_0x091e
            r35 = 2010(0x7da, double:9.93E-321)
            long r33 = r33 + r35
            java.lang.Class r2 = java.lang.Class.forName(r4)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r1, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r2 = r2.invoke(r8, r9)
            java.lang.Long r2 = (java.lang.Long) r2
            long r8 = r2.longValue()
            int r2 = (r33 > r8 ? 1 : (r33 == r8 ? 0 : -1))
            if (r2 < 0) goto L_0x091e
            r2 = -1928768238(0xffffffff8d095512, float:-4.2318784E-31)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x089d
            long r8 = android.os.SystemClock.uptimeMillis()
            r36 = 1569853756(0x5d92113c, float:1.31565747E18)
            r37 = 0
            int r2 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            int r33 = r2 + 23
            int r2 = android.text.TextUtils.getCapsMode(r3, r10, r10)
            char r2 = (char) r2
            float r8 = android.util.TypedValue.complexToFraction(r10, r0, r0)
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            int r8 = r8 + 546
            r9 = 3
            byte r11 = (byte) r9
            r9 = 4
            int r13 = r11 + -4
            byte r9 = (byte) r13
            int r13 = r9 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r11, r9, r13, r15)
            r9 = r15[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r2
            r35 = r8
            java.lang.Object r2 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x089d:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r8 = 0
            java.lang.Object r2 = r2.get(r8)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r8 = 5
            java.lang.Object[] r9 = new java.lang.Object[r8]
            int[] r8 = new int[r12]
            r9[r10] = r8
            int[] r11 = new int[r12]
            r9[r12] = r11
            int[] r13 = new int[r12]
            r15 = 4
            r9[r15] = r13
            r13 = r2[r12]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r15 = r2[r10]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r22 = 2
            r28 = r2[r22]
            java.util.List r28 = (java.util.List) r28
            r31 = 3
            r2 = r2[r31]
            java.util.List r2 = (java.util.List) r2
            int[] r11 = (int[]) r11
            r11[r10] = r13
            int[] r8 = (int[]) r8
            r8[r10] = r15
            r9[r22] = r28
            r9[r31] = r2
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r7 = r2.totalMemory()
            int r2 = (int) r7
            r7 = 206344681(0xc4c91e9, float:1.5759497E-31)
            r8 = r7 | r2
            int r8 = ~r8
            r13 = 4460800(0x441100, float:6.250912E-39)
            r8 = r8 | r13
            int r8 = r8 * -502
            r13 = 89533955(0x5562e03, float:1.0070683E-35)
            int r8 = r8 + r13
            int r13 = ~r2
            r15 = 260044283(0xf7ff5fb, float:1.2619845E-29)
            r13 = r13 | r15
            int r13 = ~r13
            int r13 = r13 * -502
            int r13 = r13 + r8
            r8 = -255583484(0xfffffffff0c41b04, float:-4.8553377E29)
            r2 = r2 | r8
            int r2 = ~r2
            r2 = r2 | r7
            r7 = 502(0x1f6, float:7.03E-43)
            r8 = 1815450016(0x6c3591a0, float:8.780131E26)
            int r2 = android.support.v4.media.session.h.k(r2, r7, r13, r8)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r7 = 4
            r8 = r9[r7]
            int[] r8 = (int[]) r8
            r8[r10] = r2
            goto L_0x0a62
        L_0x091e:
            java.lang.Class r2 = java.lang.Class.forName(r5)
            java.lang.Class[] r7 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r14, r7)
            r7 = 0
            java.lang.Object r2 = r2.invoke(r7, r7)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x0945
            boolean r7 = r2 instanceof android.content.ContextWrapper
            if (r7 != 0) goto L_0x0936
            goto L_0x093f
        L_0x0936:
            r7 = r2
            android.content.ContextWrapper r7 = (android.content.ContextWrapper) r7
            android.content.Context r7 = r7.getBaseContext()
            if (r7 == 0) goto L_0x0944
        L_0x093f:
            android.content.Context r2 = r2.getApplicationContext()
            goto L_0x0945
        L_0x0944:
            r2 = 0
        L_0x0945:
            int r7 = f10266r
            int r7 = r7 + 9
            int r7 = r7 % 128
            f10261l = r7
            r7 = 4
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x2072 }
            r7 = 1815450016(0x6c3591a0, float:8.780131E26)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x2072 }
            r9 = 3
            r8[r9] = r7     // Catch:{ all -> 0x2072 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x2072 }
            r9 = 2
            r8[r9] = r7     // Catch:{ all -> 0x2072 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x2072 }
            r8[r12] = r7     // Catch:{ all -> 0x2072 }
            r8[r10] = r2     // Catch:{ all -> 0x2072 }
            byte[] r7 = $$d     // Catch:{ all -> 0x2072 }
            r2 = 8
            byte r9 = r7[r2]     // Catch:{ all -> 0x2072 }
            int r9 = -r9
            byte r9 = (byte) r9     // Catch:{ all -> 0x2072 }
            r13 = 111(0x6f, float:1.56E-43)
            byte r15 = r7[r13]     // Catch:{ all -> 0x2072 }
            int r13 = -r15
            short r13 = (short) r13     // Catch:{ all -> 0x2072 }
            r15 = 56
            byte r27 = r7[r15]     // Catch:{ all -> 0x2072 }
            int r15 = r27 + -1
            byte r15 = (byte) r15     // Catch:{ all -> 0x2072 }
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch:{ all -> 0x2072 }
            v(r9, r13, r15, r2)     // Catch:{ all -> 0x2072 }
            r2 = r2[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x2072 }
            java.lang.Class r9 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x2072 }
            r2 = 8
            byte r13 = r7[r2]     // Catch:{ all -> 0x2072 }
            int r13 = -r13
            byte r13 = (byte) r13     // Catch:{ all -> 0x2072 }
            r15 = r13 | 33
            short r15 = (short) r15     // Catch:{ all -> 0x2072 }
            r16 = 11
            byte r7 = r7[r16]     // Catch:{ all -> 0x2072 }
            int r7 = -r7
            byte r7 = (byte) r7     // Catch:{ all -> 0x2072 }
            java.lang.Object[] r2 = new java.lang.Object[r12]     // Catch:{ all -> 0x2072 }
            v(r13, r15, r7, r2)     // Catch:{ all -> 0x2072 }
            r2 = r2[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x2072 }
            r7 = 4
            java.lang.Class[] r13 = new java.lang.Class[r7]     // Catch:{ all -> 0x2072 }
            r13[r10] = r6     // Catch:{ all -> 0x2072 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x2072 }
            r13[r12] = r7     // Catch:{ all -> 0x2072 }
            r15 = 2
            r13[r15] = r7     // Catch:{ all -> 0x2072 }
            r15 = 3
            r13[r15] = r7     // Catch:{ all -> 0x2072 }
            java.lang.reflect.Method r2 = r9.getMethod(r2, r13)     // Catch:{ all -> 0x2072 }
            r7 = 0
            java.lang.Object r2 = r2.invoke(r7, r8)     // Catch:{ all -> 0x2072 }
            r9 = r2
            java.lang.Object[] r9 = (java.lang.Object[]) r9     // Catch:{ all -> 0x2072 }
            r2 = -1928768238(0xffffffff8d095512, float:-4.2318784E-31)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x09ff
            float r2 = android.media.AudioTrack.getMinVolume()
            r36 = 1569853756(0x5d92113c, float:1.31565747E18)
            r37 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            int r33 = r2 + 24
            int r2 = android.graphics.Color.argb(r10, r10, r10, r10)
            char r2 = (char) r2
            float r7 = android.util.TypedValue.complexToFraction(r10, r0, r0)
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            int r7 = r7 + 546
            r8 = 3
            byte r13 = (byte) r8
            r8 = 4
            int r15 = r13 + -4
            byte r8 = (byte) r15
            int r15 = r8 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r11 = new java.lang.Object[r12]
            u(r13, r8, r15, r11)
            r8 = r11[r10]
            r38 = r8
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r2
            r35 = r7
            java.lang.Object r2 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x09ff:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r7 = 0
            r2.set(r7, r9)
            java.lang.Class r2 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x207a }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x207a }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r1, r8)     // Catch:{ Exception -> 0x207a }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x207a }
            java.lang.Object r2 = r2.invoke(r7, r8)     // Catch:{ Exception -> 0x207a }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x207a }
            long r7 = r2.longValue()     // Catch:{ Exception -> 0x207a }
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            r7 = -1931538801(0xffffffff8cdf0e8f, float:-3.4367352E-31)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)
            if (r7 != 0) goto L_0x0a5c
            float r7 = android.util.TypedValue.complexToFraction(r10, r0, r0)
            r36 = 1547979425(0x5c444aa1, float:2.21004603E17)
            r37 = 0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            int r33 = r7 + 24
            int r7 = android.text.TextUtils.getOffsetBefore(r3, r10)
            char r7 = (char) r7
            int r8 = android.view.KeyEvent.keyCodeFromString(r3)
            int r8 = r8 + 546
            byte r11 = (byte) r10
            int r13 = r11 + -1
            byte r13 = (byte) r13
            int r15 = r13 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r0 = new java.lang.Object[r12]
            u(r11, r13, r15, r0)
            r0 = r0[r10]
            r38 = r0
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r7
            r35 = r8
            java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x0a5c:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r0 = 0
            r7.set(r0, r2)
        L_0x0a62:
            r0 = r9[r10]
            int[] r0 = (int[]) r0
            r0 = r0[r10]
            r2 = r9[r12]
            int[] r2 = (int[]) r2
            r2 = r2[r10]
            if (r2 != r0) goto L_0x0af6
            int r0 = f10266r
            int r0 = r0 + 65
            int r0 = r0 % 128
            f10261l = r0
            r0 = 5
            java.lang.Object[] r2 = new java.lang.Object[r0]
            int[] r0 = new int[r12]
            r2[r10] = r0
            int[] r7 = new int[r12]
            r2[r12] = r7
            int[] r8 = new int[r12]
            r11 = 4
            r2[r11] = r8
            r8 = r9[r11]
            int[] r8 = (int[]) r8
            r8 = r8[r10]
            r11 = r9[r12]
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            r13 = r9[r10]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r15 = 2
            r22 = r9[r15]
            java.util.List r22 = (java.util.List) r22
            r31 = 3
            r9 = r9[r31]
            java.util.List r9 = (java.util.List) r9
            int[] r7 = (int[]) r7
            r7[r10] = r11
            int[] r0 = (int[]) r0
            r0[r10] = r13
            r2[r15] = r22
            r2[r31] = r9
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r12 = r0.maxMemory()
            int r0 = (int) r12
            int r9 = ~r0
            r11 = -441711726(0xffffffffe5ac0392, float:-1.0153911E23)
            r12 = r11 | r9
            int r12 = ~r12
            r13 = 392472923(0x1764a95b, float:7.388453E-25)
            r15 = r13 | r0
            int r15 = ~r15
            r12 = r12 | r15
            int r12 = r12 * 217
            r15 = 887157059(0x34e0f143, float:4.1898792E-7)
            int r12 = r12 + r15
            r0 = r0 | r11
            int r0 = ~r0
            r11 = 135484452(0x8135424, float:4.433511E-34)
            r0 = r0 | r11
            int r0 = r0 * 217
            int r0 = r0 + r12
            r9 = r9 | r13
            int r9 = ~r9
            r11 = 441711725(0x1a53fc6d, float:4.3837685E-23)
            r9 = r9 | r11
            r11 = 217(0xd9, float:3.04E-43)
            int r0 = android.support.v4.media.session.h.k(r9, r11, r0, r8)
            int r8 = r0 << 13
            r0 = r0 ^ r8
            int r8 = r0 >>> 17
            r0 = r0 ^ r8
            r8 = 5
            int r9 = r0 << 5
            r0 = r0 ^ r9
            r8 = 4
            r2 = r2[r8]
            int[] r2 = (int[]) r2
            r2[r10] = r0
            goto L_0x0c70
        L_0x0af6:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r7 = 1
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x0271 }
            r11[r10] = r9     // Catch:{ all -> 0x0271 }
            r12 = 1978288609(0x75ea49e1, float:5.9399214E32)
            java.lang.Object r12 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x0271 }
            if (r12 != 0) goto L_0x0b39
            float r12 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0271 }
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            int r33 = r12 + 24
            int r12 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0271 }
            int r12 = r12 >> 16
            int r12 = 14782 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0271 }
            int r13 = android.text.TextUtils.getTrimmedLength(r3)     // Catch:{ all -> 0x0271 }
            int r13 = 3071 - r13
            java.lang.String r38 = "c"
            r7 = 1
            java.lang.Class[] r15 = new java.lang.Class[r7]     // Catch:{ all -> 0x0271 }
            java.lang.Class<java.lang.Object[]> r34 = java.lang.Object[].class
            r15[r10] = r34     // Catch:{ all -> 0x0271 }
            r36 = -1519317553(0xffffffffa5710dcf, float:-2.0908096E-16)
            r37 = 0
            r34 = r12
            r35 = r13
            r39 = r15
            java.lang.Object r12 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0271 }
        L_0x0b39:
            java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x0271 }
            r13 = 0
            java.lang.Object r11 = r12.invoke(r13, r11)     // Catch:{ all -> 0x0271 }
            r8.add(r11)
            r7 = 1
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x0271 }
            r11[r10] = r9     // Catch:{ all -> 0x0271 }
            r12 = -2097823969(0xffffffff82f5bf1f, float:-3.6109213E-37)
            java.lang.Object r12 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x0271 }
            if (r12 != 0) goto L_0x0b80
            long r12 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0271 }
            int r15 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            int r33 = r15 + 23
            int r12 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0271 }
            int r12 = r12 >> 16
            int r12 = 14782 - r12
            char r12 = (char) r12     // Catch:{ all -> 0x0271 }
            int r13 = android.view.View.MeasureSpec.getSize(r10)     // Catch:{ all -> 0x0271 }
            int r13 = 3071 - r13
            java.lang.String r38 = "e"
            r7 = 1
            java.lang.Class[] r15 = new java.lang.Class[r7]     // Catch:{ all -> 0x0271 }
            java.lang.Class<java.lang.Object[]> r34 = java.lang.Object[].class
            r15[r10] = r34     // Catch:{ all -> 0x0271 }
            r36 = 1383004977(0x526efb31, float:2.56604127E11)
            r37 = 0
            r34 = r12
            r35 = r13
            r39 = r15
            java.lang.Object r12 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0271 }
        L_0x0b80:
            java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12     // Catch:{ all -> 0x0271 }
            r13 = 0
            java.lang.Object r11 = r12.invoke(r13, r11)     // Catch:{ all -> 0x0271 }
            r8.add(r11)
            r0 = r0 ^ r2
            long r11 = (long) r0
            r33 = -8898863059796230144(0x8480e33200000000, double:-5.545223206049026E-287)
            long r11 = r11 ^ r33
            r0 = 2
            java.lang.Object[] r8 = new java.lang.Object[r0]     // Catch:{ all -> 0x2070 }
            r33 = -2071928006(0xffffffff8480e33a, double:NaN)
            java.lang.Long r0 = java.lang.Long.valueOf(r33)     // Catch:{ all -> 0x2070 }
            r2 = 1
            r8[r2] = r0     // Catch:{ all -> 0x2070 }
            java.lang.Long r0 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x2070 }
            r8[r10] = r0     // Catch:{ all -> 0x2070 }
            byte[] r0 = $$d     // Catch:{ all -> 0x2070 }
            r2 = 8
            byte r11 = r0[r2]     // Catch:{ all -> 0x2070 }
            int r11 = -r11
            byte r11 = (byte) r11     // Catch:{ all -> 0x2070 }
            r12 = r11 | 33
            short r12 = (short) r12     // Catch:{ all -> 0x2070 }
            r13 = 5
            byte r15 = r0[r13]     // Catch:{ all -> 0x2070 }
            int r13 = -r15
            byte r13 = (byte) r13     // Catch:{ all -> 0x2070 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r11, r12, r13, r15)     // Catch:{ all -> 0x2070 }
            r11 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x2070 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x2070 }
            r12 = 284(0x11c, float:3.98E-43)
            byte r13 = r0[r12]     // Catch:{ all -> 0x2070 }
            int r12 = -r13
            byte r12 = (byte) r12     // Catch:{ all -> 0x2070 }
            r13 = 52
            short r13 = (short) r13     // Catch:{ all -> 0x2070 }
            r15 = 11
            byte r0 = r0[r15]     // Catch:{ all -> 0x2070 }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x2070 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r12, r13, r0, r15)     // Catch:{ all -> 0x2070 }
            r0 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x2070 }
            r12 = 2
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x2070 }
            java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ all -> 0x2070 }
            r13[r10] = r12     // Catch:{ all -> 0x2070 }
            r7 = 1
            r13[r7] = r12     // Catch:{ all -> 0x2070 }
            java.lang.reflect.Method r0 = r11.getMethod(r0, r13)     // Catch:{ all -> 0x2070 }
            r11 = 0
            r0.invoke(r11, r8)     // Catch:{ all -> 0x2070 }
            r0 = 5
            java.lang.Object[] r8 = new java.lang.Object[r0]
            int[] r0 = new int[r7]
            r8[r10] = r0
            int[] r11 = new int[r7]
            r8[r7] = r11
            int[] r12 = new int[r7]
            r13 = 4
            r8[r13] = r12
            r12 = r9[r13]
            int[] r12 = (int[]) r12
            r12 = r12[r10]
            r13 = r9[r7]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r15 = r9[r10]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r22 = 2
            r27 = r9[r22]
            java.util.List r27 = (java.util.List) r27
            r31 = 3
            r9 = r9[r31]
            java.util.List r9 = (java.util.List) r9
            int[] r11 = (int[]) r11
            r11[r10] = r13
            int[] r0 = (int[]) r0
            r0[r10] = r15
            r8[r22] = r27
            r8[r31] = r9
            int r0 = android.os.Process.myTid()
            int r9 = ~r0
            r11 = -83887129(0xfffffffffafffbe7, float:-6.6457244E35)
            r11 = r11 | r9
            int r11 = ~r11
            r13 = -980531560(0xffffffffc58e4698, float:-4552.824)
            r13 = r13 | r0
            int r13 = ~r13
            r11 = r11 | r13
            r13 = 520(0x208, float:7.29E-43)
            int r11 = r11 * 520
            r13 = -1630707191(0xffffffff9ecd6209, float:-2.1745766E-20)
            int r11 = r11 + r13
            r13 = 980531559(0x3a71b967, float:9.2210475E-4)
            r13 = r13 | r9
            int r13 = ~r13
            r15 = 1029770361(0x3d610c79, float:0.054943535)
            r0 = r0 | r15
            int r0 = ~r0
            r13 = r13 | r0
            int r13 = r13 * -1040
            int r13 = r13 + r11
            r11 = -1029770362(0xffffffffc29ef386, float:-79.47563)
            r9 = r9 | r11
            int r9 = ~r9
            r11 = -1064418688(0xffffffffc08e4280, float:-4.4456177)
            r9 = r9 | r11
            r0 = r0 | r9
            r9 = 520(0x208, float:7.29E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r9, r13, r12)
            int r9 = r0 << 13
            r0 = r0 ^ r9
            int r9 = r0 >>> 17
            r0 = r0 ^ r9
            r9 = 5
            int r11 = r0 << 5
            r0 = r0 ^ r11
            r9 = 4
            r8 = r8[r9]
            int[] r8 = (int[]) r8
            r8[r10] = r0
        L_0x0c70:
            r0 = -1482540161(0xffffffffa7a23b7f, float:-4.502854E-15)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0cb4
            int r0 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r0 = (byte) r0
            int r33 = r0 + 25
            double r8 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r10)
            r11 = 0
            r36 = 2000256849(0x77397f51, float:3.7623328E33)
            r37 = 0
            int r0 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            char r0 = (char) r0
            int r8 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r8 = (byte) r8
            int r8 = 783 - r8
            r9 = 2
            byte r11 = (byte) r9
            r9 = 3
            int r12 = r11 + -3
            byte r9 = (byte) r12
            r7 = 1
            int r12 = r9 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r7]
            u(r11, r9, r12, r13)
            r9 = r13[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r0
            r35 = r8
            java.lang.Object r0 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x0cb4:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r8 = 0
            long r11 = r0.getLong(r8)
            int r0 = (r11 > r24 ? 1 : (r11 == r24 ? 0 : -1))
            if (r0 == 0) goto L_0x0d92
            r33 = 1874(0x752, double:9.26E-321)
            long r11 = r11 + r33
            java.lang.Class r0 = java.lang.Class.forName(r4)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r0 = r0.invoke(r8, r9)
            java.lang.Long r0 = (java.lang.Long) r0
            long r8 = r0.longValue()
            int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r0 < 0) goto L_0x0d92
            r0 = -1481616640(0xffffffffa7b05300, float:-4.89398E-15)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0d1e
            r0 = 16777240(0x1000018, float:2.3509954E-38)
            int r8 = android.graphics.Color.rgb(r10, r10, r10)
            int r33 = r8 + r0
            int r0 = android.text.TextUtils.indexOf(r3, r3, r10, r10)
            char r0 = (char) r0
            int r8 = android.view.View.combineMeasuredStates(r10, r10)
            int r8 = 784 - r8
            r9 = 3
            byte r11 = (byte) r9
            r9 = 4
            int r12 = r11 + -4
            byte r9 = (byte) r12
            r7 = 1
            int r12 = r9 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r7]
            u(r11, r9, r12, r13)
            r9 = r13[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = 1999312686(0x772b172e, float:3.4701285E33)
            r37 = 0
            r34 = r0
            r35 = r8
            java.lang.Object r0 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x0d1e:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r8 = 0
            java.lang.Object r0 = r0.get(r8)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r8 = 3
            java.lang.Object[] r9 = new java.lang.Object[r8]
            r7 = 1
            int[] r8 = new int[r7]
            r9[r10] = r8
            int[] r8 = new int[r7]
            r9[r7] = r8
            int[] r11 = new int[r7]
            r12 = 2
            r9[r12] = r11
            r13 = r0[r7]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r0 = r0[r12]
            int[] r0 = (int[]) r0
            r0 = r0[r10]
            int[] r8 = (int[]) r8
            r8[r10] = r13
            int[] r11 = (int[]) r11
            r11[r10] = r0
            int r0 = android.support.v4.media.session.h.h()
            r8 = -628072048(0xffffffffda906190, float:-2.03198339E16)
            r11 = r8 | r0
            int r11 = ~r11
            r12 = 6586470(0x648066, float:9.22961E-39)
            r11 = r11 | r12
            r12 = -1349837159(0xffffffffaf8b1e99, float:-2.5305694E-10)
            r12 = r12 | r0
            int r12 = ~r12
            r11 = r11 | r12
            int r11 = r11 * -880
            r12 = -1218712571(0xffffffffb75bec05, float:-1.310837E-5)
            int r11 = r11 + r12
            int r12 = ~r0
            r8 = r8 | r12
            int r8 = ~r8
            r12 = 1349837158(0x5074e166, float:1.64336497E10)
            r8 = r8 | r12
            r12 = 628072047(0x256f9e6f, float:2.0783625E-16)
            r0 = r0 | r12
            int r0 = ~r0
            r8 = r8 | r0
            int r8 = r8 * -880
            int r8 = r8 + r11
            r11 = 880(0x370, float:1.233E-42)
            r12 = 133744689(0x7f8c831, float:3.7432555E-34)
            int r0 = android.support.v4.media.session.h.k(r0, r11, r8, r12)
            int r8 = r0 << 13
            r0 = r0 ^ r8
            int r8 = r0 >>> 17
            r0 = r0 ^ r8
            r8 = 5
            int r11 = r0 << 5
            r0 = r0 ^ r11
            r8 = r9[r10]
            int[] r8 = (int[]) r8
            r8[r10] = r0
        L_0x0d8f:
            r0 = 2
            goto L_0x0f31
        L_0x0d92:
            java.lang.Class r0 = java.lang.Class.forName(r5)
            java.lang.Class[] r8 = new java.lang.Class[r10]
            java.lang.reflect.Method r0 = r0.getMethod(r14, r8)
            r8 = 0
            java.lang.Object r0 = r0.invoke(r8, r8)
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x0db9
            boolean r8 = r0 instanceof android.content.ContextWrapper
            if (r8 == 0) goto L_0x0db5
            r8 = r0
            android.content.ContextWrapper r8 = (android.content.ContextWrapper) r8
            android.content.Context r8 = r8.getBaseContext()
            if (r8 == 0) goto L_0x0db3
            goto L_0x0db5
        L_0x0db3:
            r0 = 0
            goto L_0x0db9
        L_0x0db5:
            android.content.Context r0 = r0.getApplicationContext()
        L_0x0db9:
            int r8 = android.text.TextUtils.indexOf(r3, r3, r10)
            int r8 = r8 + -106
            byte r8 = (byte) r8
            r9 = -2009472942(0xffffffff8839e052, float:-5.59351E-34)
            int r11 = android.widget.ExpandableListView.getPackedPositionChild(r20)
            int r34 = r11 + r9
            int r9 = android.graphics.Color.alpha(r10)
            int r35 = -60 - r9
            int r9 = android.graphics.ImageFormat.getBitsPerPixel(r10)
            int r9 = -43 - r9
            short r9 = (short) r9
            r11 = 0
            float r12 = android.util.TypedValue.complexToFraction(r10, r11, r11)
            r13 = -120820037(0xfffffffff8cc6ebb, float:-3.3171076E34)
            int r12 = (r12 > r11 ? 1 : (r12 == r11 ? 0 : -1))
            int r37 = r13 - r12
            r7 = 1
            java.lang.Object[] r11 = new java.lang.Object[r7]
            r33 = r8
            r36 = r9
            r38 = r11
            q(r33, r34, r35, r36, r37, r38)
            r8 = r11[r10]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = r8.intern()
            r9 = 5
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x0271 }
            r9 = 144(0x90, float:2.02E-43)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0271 }
            r12 = 4
            r11[r12] = r9     // Catch:{ all -> 0x0271 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0271 }
            r12 = 3
            r11[r12] = r9     // Catch:{ all -> 0x0271 }
            r9 = 133744689(0x7f8c831, float:3.7432555E-34)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0271 }
            r12 = 2
            r11[r12] = r9     // Catch:{ all -> 0x0271 }
            r7 = 1
            r11[r7] = r8     // Catch:{ all -> 0x0271 }
            r11[r10] = r0     // Catch:{ all -> 0x0271 }
            r8 = -487019631(0xffffffffe2f8ab91, float:-2.2935776E21)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0271 }
            if (r8 != 0) goto L_0x0e70
            long r8 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0271 }
            int r12 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            int r33 = 25 - r12
            int r8 = android.graphics.Color.argb(r10, r10, r10, r10)     // Catch:{ all -> 0x0271 }
            char r8 = (char) r8     // Catch:{ all -> 0x0271 }
            float r9 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0271 }
            r12 = 0
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            int r9 = r9 + 783
            r12 = 2
            byte r13 = (byte) r12     // Catch:{ all -> 0x0271 }
            r12 = 3
            int r15 = r13 + -3
            byte r12 = (byte) r15     // Catch:{ all -> 0x0271 }
            r7 = 1
            int r15 = r12 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x0271 }
            java.lang.Object[] r2 = new java.lang.Object[r7]     // Catch:{ all -> 0x0271 }
            u(r13, r12, r15, r2)     // Catch:{ all -> 0x0271 }
            r2 = r2[r10]     // Catch:{ all -> 0x0271 }
            r38 = r2
            java.lang.String r38 = (java.lang.String) r38     // Catch:{ all -> 0x0271 }
            r2 = 5
            java.lang.Class[] r12 = new java.lang.Class[r2]     // Catch:{ all -> 0x0271 }
            r12[r10] = r6     // Catch:{ all -> 0x0271 }
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            r7 = 1
            r12[r7] = r2     // Catch:{ all -> 0x0271 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0271 }
            r13 = 2
            r12[r13] = r2     // Catch:{ all -> 0x0271 }
            r13 = 3
            r12[r13] = r2     // Catch:{ all -> 0x0271 }
            r13 = 4
            r12[r13] = r2     // Catch:{ all -> 0x0271 }
            r36 = 845410239(0x3263efbf, float:1.3267651E-8)
            r37 = 0
            r34 = r8
            r35 = r9
            r39 = r12
            java.lang.Object r8 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0271 }
        L_0x0e70:
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0271 }
            r2 = 0
            java.lang.Object r8 = r8.invoke(r2, r11)     // Catch:{ all -> 0x0271 }
            r9 = r8
            java.lang.Object[] r9 = (java.lang.Object[]) r9     // Catch:{ all -> 0x0271 }
            if (r0 == 0) goto L_0x0d8f
            r0 = -1481616640(0xffffffffa7b05300, float:-4.89398E-15)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0ebf
            int r0 = android.view.ViewConfiguration.getTouchSlop()
            r2 = 8
            int r0 = r0 >> r2
            int r33 = 24 - r0
            int r0 = android.graphics.Color.blue(r10)
            char r0 = (char) r0
            int r8 = android.view.ViewConfiguration.getPressedStateDuration()
            int r8 = r8 >> 16
            int r8 = r8 + 784
            r11 = 3
            byte r12 = (byte) r11
            r11 = 4
            int r13 = r12 + -4
            byte r11 = (byte) r13
            r7 = 1
            int r13 = r11 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r7]
            u(r12, r11, r13, r15)
            r11 = r15[r10]
            r38 = r11
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = 1999312686(0x772b172e, float:3.4701285E33)
            r37 = 0
            r34 = r0
            r35 = r8
            java.lang.Object r0 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x0ebf:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r8 = 0
            r0.set(r8, r9)
            java.lang.Class r0 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x0f2b }
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x0f2b }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r11)     // Catch:{ Exception -> 0x0f2b }
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0f2b }
            java.lang.Object r0 = r0.invoke(r8, r11)     // Catch:{ Exception -> 0x0f2b }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x0f2b }
            long r11 = r0.longValue()     // Catch:{ Exception -> 0x0f2b }
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            r8 = -1482540161(0xffffffffa7a23b7f, float:-4.502854E-15)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)
            if (r8 != 0) goto L_0x0f23
            long r11 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r36 = 2000256849(0x77397f51, float:3.7623328E33)
            r37 = 0
            int r8 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            int r33 = 25 - r8
            long r11 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r8 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            r7 = 1
            int r12 = 1 - r8
            char r8 = (char) r12
            int r11 = android.text.TextUtils.indexOf(r3, r3)
            int r11 = 784 - r11
            r12 = 2
            byte r13 = (byte) r12
            r12 = 3
            int r15 = r13 + -3
            byte r12 = (byte) r15
            int r15 = r12 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r2 = new java.lang.Object[r7]
            u(r13, r12, r15, r2)
            r2 = r2[r10]
            r38 = r2
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r8
            r35 = r11
            java.lang.Object r8 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x0f23:
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
            r2 = 0
            r8.set(r2, r0)
            goto L_0x0d8f
        L_0x0f2b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x0f31:
            r2 = r9[r0]
            r0 = r2
            int[] r0 = (int[]) r0
            r0 = r0[r10]
            r7 = 1
            r8 = r9[r7]
            r11 = r8
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            if (r11 != r0) goto L_0x0f9f
            int[] r0 = new int[r7]
            int[] r11 = new int[r7]
            int[] r12 = new int[r7]
            r13 = 3
            java.lang.Object[] r15 = new java.lang.Object[r13]
            r15[r10] = r0
            r15[r7] = r11
            r0 = 2
            r15[r0] = r12
            r9 = r9[r10]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            int[] r8 = (int[]) r8
            r8 = r8[r10]
            int[] r2 = (int[]) r2
            r2 = r2[r10]
            r11 = r15[r7]
            int[] r11 = (int[]) r11
            r11[r10] = r8
            r8 = r15[r0]
            int[] r8 = (int[]) r8
            r8[r10] = r2
            r0 = 111974156(0x6ac970c, float:6.492115E-35)
            int r0 = android.support.v4.media.session.h.i(r0)
            r2 = -643535874(0xffffffffd9a46bfe, float:-5.7850794E15)
            r2 = r2 | r0
            int r2 = ~r2
            r8 = 542315521(0x20531401, float:1.7879014E-19)
            r2 = r2 | r8
            int r2 = r2 * -566
            r8 = -309151221(0xffffffffed92ba0b, float:-5.6762154E27)
            int r2 = r2 + r8
            r8 = -101220353(0xfffffffff9f77fff, float:-1.6063667E35)
            r0 = r0 | r8
            int r0 = ~r0
            r8 = 566(0x236, float:7.93E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r8, r2, r9)
            int r2 = r0 << 13
            r0 = r0 ^ r2
            int r2 = r0 >>> 17
            r0 = r0 ^ r2
            r2 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r2 = r15[r10]
            int[] r2 = (int[]) r2
            r2[r10] = r0
            goto L_0x107d
        L_0x0f9f:
            r0 = r0 ^ r11
            long r11 = (long) r0
            r33 = 511423097627213824(0x718f09900000000, double:1.80084996581598E-274)
            long r11 = r11 ^ r33
            r0 = 2
            java.lang.Object[] r8 = new java.lang.Object[r0]     // Catch:{ all -> 0x2070 }
            r33 = 119206041(0x71af099, double:5.88956096E-316)
            java.lang.Long r0 = java.lang.Long.valueOf(r33)     // Catch:{ all -> 0x2070 }
            r2 = 1
            r8[r2] = r0     // Catch:{ all -> 0x2070 }
            java.lang.Long r0 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x2070 }
            r8[r10] = r0     // Catch:{ all -> 0x2070 }
            byte[] r0 = $$d     // Catch:{ all -> 0x2070 }
            r2 = 8
            byte r11 = r0[r2]     // Catch:{ all -> 0x2070 }
            int r11 = -r11
            byte r11 = (byte) r11     // Catch:{ all -> 0x2070 }
            r12 = 52
            short r12 = (short) r12     // Catch:{ all -> 0x2070 }
            r13 = 56
            byte r15 = r0[r13]     // Catch:{ all -> 0x2070 }
            r7 = 1
            int r15 = r15 - r7
            byte r13 = (byte) r15     // Catch:{ all -> 0x2070 }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r11, r12, r13, r15)     // Catch:{ all -> 0x2070 }
            r11 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x2070 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x2070 }
            r2 = 8
            byte r12 = r0[r2]     // Catch:{ all -> 0x2070 }
            int r12 = -r12
            byte r12 = (byte) r12     // Catch:{ all -> 0x2070 }
            r13 = r12 | 33
            short r13 = (short) r13     // Catch:{ all -> 0x2070 }
            r15 = 11
            byte r0 = r0[r15]     // Catch:{ all -> 0x2070 }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x2070 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r12, r13, r0, r15)     // Catch:{ all -> 0x2070 }
            r0 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x2070 }
            r12 = 2
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x2070 }
            java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ all -> 0x2070 }
            r13[r10] = r12     // Catch:{ all -> 0x2070 }
            r7 = 1
            r13[r7] = r12     // Catch:{ all -> 0x2070 }
            java.lang.reflect.Method r0 = r11.getMethod(r0, r13)     // Catch:{ all -> 0x2070 }
            r11 = 0
            r0.invoke(r11, r8)     // Catch:{ all -> 0x2070 }
            int[] r0 = new int[r7]
            int[] r8 = new int[r7]
            int[] r11 = new int[r7]
            r12 = 3
            java.lang.Object[] r13 = new java.lang.Object[r12]
            r13[r10] = r0
            r13[r7] = r8
            r0 = 2
            r13[r0] = r11
            r8 = r9[r10]
            int[] r8 = (int[]) r8
            r8 = r8[r10]
            r11 = r9[r7]
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            r9 = r9[r0]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            r12 = r13[r7]
            int[] r12 = (int[]) r12
            r12[r10] = r11
            r11 = r13[r0]
            int[] r11 = (int[]) r11
            r11[r10] = r9
            int r0 = android.os.Process.myTid()
            r9 = -932958143(0xffffffffc8643041, float:-233665.02)
            r9 = r9 | r0
            int r9 = ~r9
            int r11 = ~r0
            r12 = 1044951063(0x3e48b017, float:0.19598423)
            r12 = r12 | r11
            int r12 = ~r12
            r9 = r9 | r12
            int r9 = r9 * -1808
            r12 = -479443571(0xffffffffe36c458d, float:-4.3584433E21)
            int r9 = r9 + r12
            r12 = -906526743(0xffffffffc9f77fe9, float:-2027517.1)
            r12 = r12 | r0
            int r12 = ~r12
            r15 = 932958142(0x379bcfbe, float:1.8574177E-5)
            r15 = r15 | r11
            r27 = 1071382463(0x3fdbffbf, float:1.7187423)
            r11 = r11 | r27
            int r11 = ~r11
            r11 = r11 | r12
            int r11 = r11 * 904
            int r11 = r11 + r9
            r9 = -1044951064(0xffffffffc1b74fe8, float:-22.914017)
            r0 = r0 | r9
            int r0 = ~r0
            r9 = 26431400(0x1934fa8, float:5.4113573E-38)
            r0 = r0 | r9
            int r9 = ~r15
            r0 = r0 | r9
            r9 = 904(0x388, float:1.267E-42)
            int r0 = android.support.v4.media.session.h.k(r0, r9, r11, r8)
            int r8 = r0 << 13
            r0 = r0 ^ r8
            int r8 = r0 >>> 17
            r0 = r0 ^ r8
            r8 = 5
            int r9 = r0 << 5
            r0 = r0 ^ r9
            r8 = r13[r10]
            int[] r8 = (int[]) r8
            r8[r10] = r0
        L_0x107d:
            r0 = 477707906(0x1c793e82, float:8.246798E-22)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x10c2
            float r0 = android.media.AudioTrack.getMinVolume()
            r36 = -857572692(0xffffffffcce27aac, float:-1.1874032E8)
            r37 = 0
            r8 = 0
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            int r33 = 24 - r0
            long r11 = android.os.SystemClock.elapsedRealtimeNanos()
            int r0 = (r11 > r20 ? 1 : (r11 == r20 ? 0 : -1))
            r7 = 1
            int r12 = 1 - r0
            char r0 = (char) r12
            float r9 = android.util.TypedValue.complexToFloat(r10)
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            int r8 = 1202 - r9
            byte r9 = (byte) r10
            int r11 = r9 + -1
            byte r11 = (byte) r11
            int r12 = r11 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r7]
            u(r9, r11, r12, r13)
            r9 = r13[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r0
            r35 = r8
            java.lang.Object r0 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x10c2:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r8 = 0
            long r11 = r0.getLong(r8)
            int r0 = (r11 > r24 ? 1 : (r11 == r24 ? 0 : -1))
            if (r0 == 0) goto L_0x11b3
            r33 = 1992(0x7c8, double:9.84E-321)
            long r11 = r11 + r33
            java.lang.Class r0 = java.lang.Class.forName(r4)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r0 = r0.invoke(r8, r9)
            java.lang.Long r0 = (java.lang.Long) r0
            long r8 = r0.longValue()
            int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r0 < 0) goto L_0x11b3
            r0 = 481401990(0x1cb19c86, float:1.1753338E-21)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x112f
            int r0 = android.view.ViewConfiguration.getWindowTouchSlop()
            r2 = 8
            int r0 = r0 >> r2
            int r33 = 24 - r0
            int r0 = android.os.Process.getGidForName(r3)
            r7 = 1
            int r0 = r0 + r7
            char r0 = (char) r0
            int r8 = android.graphics.Color.green(r10)
            int r8 = 1202 - r8
            byte[] r9 = $$a
            int r9 = r9.length
            byte r9 = (byte) r9
            r11 = 5
            int r12 = r9 + -5
            byte r11 = (byte) r12
            int r12 = r11 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r7]
            u(r9, r11, r12, r13)
            r9 = r13[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = -869607256(0xffffffffcc2ad8a8, float:-4.4786336E7)
            r37 = 0
            r34 = r0
            r35 = r8
            java.lang.Object r0 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x112f:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r8 = 0
            java.lang.Object r0 = r0.get(r8)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r8 = 5
            java.lang.Object[] r9 = new java.lang.Object[r8]
            r7 = 1
            int[] r8 = new int[r7]
            r9[r10] = r8
            int[] r11 = new int[r7]
            r9[r7] = r11
            int[] r12 = new int[r7]
            r13 = 2
            r9[r13] = r12
            r12 = r0[r10]
            int[] r12 = (int[]) r12
            r12 = r12[r10]
            r13 = r0[r7]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r15 = 4
            r27 = r0[r15]
            java.lang.String r27 = (java.lang.String) r27
            r31 = 3
            r0 = r0[r31]
            java.lang.String r0 = (java.lang.String) r0
            int[] r8 = (int[]) r8
            r8[r10] = r12
            int[] r11 = (int[]) r11
            r11[r10] = r13
            r9[r15] = r27
            r9[r31] = r0
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            long r11 = r0.getId()
            int r0 = (int) r11
            int r0 = ~r0
            r8 = -852680389(0xffffffffcd2d213b, float:-1.8153976E8)
            r8 = r8 | r0
            r11 = -819072517(0xffffffffcf2df1fb, float:-2.9183168E9)
            r11 = r11 | r0
            int r11 = ~r11
            r12 = -237883618(0xfffffffff1d22f1e, float:-2.081562E30)
            r12 = r12 | r0
            r13 = -204275746(0xfffffffff3d2ffde, float:-3.3434202E31)
            r0 = r0 | r13
            int r0 = ~r0
            r0 = r0 | r11
            int r0 = r0 * -184
            r11 = -2004717299(0xffffffff8882710d, float:-7.8506685E-34)
            int r0 = r0 + r11
            r11 = 33607872(0x200d0c0, float:9.463863E-38)
            int r8 = ~r8
            r8 = r8 | r11
            int r11 = ~r12
            r8 = r8 | r11
            r11 = 184(0xb8, float:2.58E-43)
            r12 = 1494672246(0x5916e376, float:2.6544589E15)
            int r0 = android.support.v4.media.session.h.k(r8, r11, r0, r12)
            int r8 = r0 << 13
            r0 = r0 ^ r8
            int r8 = r0 >>> 17
            r0 = r0 ^ r8
            r8 = 5
            int r11 = r0 << 5
            r0 = r0 ^ r11
            r8 = 2
            r11 = r9[r8]
            int[] r11 = (int[]) r11
            r11[r10] = r0
        L_0x11b0:
            r0 = 1
            goto L_0x130c
        L_0x11b3:
            java.lang.Class r0 = java.lang.Class.forName(r5)
            java.lang.Class[] r8 = new java.lang.Class[r10]
            java.lang.reflect.Method r0 = r0.getMethod(r14, r8)
            r8 = 0
            java.lang.Object r0 = r0.invoke(r8, r8)
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x11dd
            int r8 = f10261l
            int r8 = r8 + 17
            int r8 = r8 % 128
            f10266r = r8
            boolean r8 = r0 instanceof android.content.ContextWrapper
            if (r8 == 0) goto L_0x11df
            r8 = r0
            android.content.ContextWrapper r8 = (android.content.ContextWrapper) r8
            android.content.Context r8 = r8.getBaseContext()
            if (r8 == 0) goto L_0x11dc
            goto L_0x11df
        L_0x11dc:
            r0 = 0
        L_0x11dd:
            r8 = 4
            goto L_0x11e4
        L_0x11df:
            android.content.Context r0 = r0.getApplicationContext()
            goto L_0x11dd
        L_0x11e4:
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x2072 }
            r8 = 288272094(0x112eaede, float:1.3780065E-28)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x2072 }
            r11 = 3
            r9[r11] = r8     // Catch:{ all -> 0x2072 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x2072 }
            r11 = 2
            r9[r11] = r8     // Catch:{ all -> 0x2072 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x2072 }
            r7 = 1
            r9[r7] = r8     // Catch:{ all -> 0x2072 }
            r9[r10] = r0     // Catch:{ all -> 0x2072 }
            byte[] r8 = $$d     // Catch:{ all -> 0x2072 }
            r2 = 8
            byte r11 = r8[r2]     // Catch:{ all -> 0x2072 }
            int r11 = -r11
            byte r11 = (byte) r11     // Catch:{ all -> 0x2072 }
            r12 = 113(0x71, float:1.58E-43)
            byte r12 = r8[r12]     // Catch:{ all -> 0x2072 }
            int r12 = -r12
            short r12 = (short) r12     // Catch:{ all -> 0x2072 }
            r13 = 11
            r15 = r12 & 11
            byte r13 = (byte) r15     // Catch:{ all -> 0x2072 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2072 }
            v(r11, r12, r13, r15)     // Catch:{ all -> 0x2072 }
            r11 = r15[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x2072 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x2072 }
            r12 = 56
            byte r13 = r8[r12]     // Catch:{ all -> 0x2072 }
            byte r12 = (byte) r13     // Catch:{ all -> 0x2072 }
            r13 = 90
            short r13 = (short) r13     // Catch:{ all -> 0x2072 }
            r15 = 11
            byte r8 = r8[r15]     // Catch:{ all -> 0x2072 }
            int r8 = -r8
            byte r8 = (byte) r8     // Catch:{ all -> 0x2072 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2072 }
            v(r12, r13, r8, r15)     // Catch:{ all -> 0x2072 }
            r8 = r15[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x2072 }
            r12 = 4
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x2072 }
            r13[r10] = r6     // Catch:{ all -> 0x2072 }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x2072 }
            r7 = 1
            r13[r7] = r12     // Catch:{ all -> 0x2072 }
            r15 = 2
            r13[r15] = r12     // Catch:{ all -> 0x2072 }
            r15 = 3
            r13[r15] = r12     // Catch:{ all -> 0x2072 }
            java.lang.reflect.Method r8 = r11.getMethod(r8, r13)     // Catch:{ all -> 0x2072 }
            r11 = 0
            java.lang.Object r8 = r8.invoke(r11, r9)     // Catch:{ all -> 0x2072 }
            r9 = r8
            java.lang.Object[] r9 = (java.lang.Object[]) r9     // Catch:{ all -> 0x2072 }
            if (r0 == 0) goto L_0x11b0
            r0 = 481401990(0x1cb19c86, float:1.1753338E-21)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x129a
            int r0 = android.view.ViewConfiguration.getWindowTouchSlop()
            r2 = 8
            int r0 = r0 >> r2
            int r33 = r0 + 24
            int r0 = android.view.View.resolveSize(r10, r10)
            char r0 = (char) r0
            int r8 = android.text.TextUtils.getCapsMode(r3, r10, r10)
            int r8 = 1202 - r8
            byte[] r11 = $$a
            int r11 = r11.length
            byte r11 = (byte) r11
            r12 = 5
            int r13 = r11 + -5
            byte r12 = (byte) r13
            r7 = 1
            int r13 = r12 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r7]
            u(r11, r12, r13, r15)
            r11 = r15[r10]
            r38 = r11
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = -869607256(0xffffffffcc2ad8a8, float:-4.4786336E7)
            r37 = 0
            r34 = r0
            r35 = r8
            java.lang.Object r0 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x129a:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r8 = 0
            r0.set(r8, r9)
            java.lang.Class r0 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x1306 }
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x1306 }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r11)     // Catch:{ Exception -> 0x1306 }
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1306 }
            java.lang.Object r0 = r0.invoke(r8, r11)     // Catch:{ Exception -> 0x1306 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x1306 }
            long r11 = r0.longValue()     // Catch:{ Exception -> 0x1306 }
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
            r8 = 477707906(0x1c793e82, float:8.246798E-22)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)
            if (r8 != 0) goto L_0x12fe
            r8 = -16777192(0xffffffffff000018, float:-1.7014167E38)
            int r11 = android.graphics.Color.rgb(r10, r10, r10)
            int r33 = r8 - r11
            int r8 = android.view.ViewConfiguration.getScrollBarSize()
            r2 = 8
            int r8 = r8 >> r2
            char r8 = (char) r8
            int r11 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r11 = r11 >> 16
            int r11 = r11 + 1202
            byte r12 = (byte) r10
            r7 = 1
            int r13 = r12 + -1
            byte r13 = (byte) r13
            int r15 = r13 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r2 = new java.lang.Object[r7]
            u(r12, r13, r15, r2)
            r2 = r2[r10]
            r38 = r2
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = -857572692(0xffffffffcce27aac, float:-1.1874032E8)
            r37 = 0
            r34 = r8
            r35 = r11
            java.lang.Object r8 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x12fe:
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
            r2 = 0
            r8.set(r2, r0)
            goto L_0x11b0
        L_0x1306:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x130c:
            r2 = r9[r0]
            int[] r2 = (int[]) r2
            r2 = r2[r10]
            r7 = r9[r10]
            int[] r7 = (int[]) r7
            r8 = r7[r10]
            if (r8 != r2) goto L_0x1397
            r7 = 5
            java.lang.Object[] r2 = new java.lang.Object[r7]
            int[] r8 = new int[r0]
            r2[r10] = r8
            int[] r11 = new int[r0]
            r2[r0] = r11
            int[] r7 = new int[r0]
            r12 = 2
            r2[r12] = r7
            r7 = r9[r12]
            int[] r7 = (int[]) r7
            r12 = r7[r10]
            r7 = r9[r10]
            int[] r7 = (int[]) r7
            r13 = r7[r10]
            r15 = r9[r0]
            int[] r15 = (int[]) r15
            r0 = r15[r10]
            r15 = 4
            r18 = r9[r15]
            java.lang.String r18 = (java.lang.String) r18
            r31 = 3
            r9 = r9[r31]
            java.lang.String r9 = (java.lang.String) r9
            int[] r8 = (int[]) r8
            r8[r10] = r13
            int[] r11 = (int[]) r11
            r11[r10] = r0
            r2[r15] = r18
            r2[r31] = r9
            int r0 = android.os.Process.myTid()
            int r8 = ~r0
            r9 = 1056964453(0x3effff65, float:0.49999538)
            r9 = r9 | r8
            int r9 = r9 * -369
            r11 = -218243974(0xfffffffff2fddc7a, float:-1.00564797E31)
            int r9 = r9 + r11
            r11 = -775075429(0xffffffffd1cd499b, float:-1.10212899E11)
            r11 = r11 | r8
            int r11 = ~r11
            r13 = 315488577(0x12cdf941, float:1.2998765E-27)
            r11 = r11 | r13
            int r11 = r11 * -369
            int r11 = r11 + r9
            r9 = 775075428(0x2e32b664, float:4.063451E-11)
            r0 = r0 | r9
            int r0 = ~r0
            r9 = 281889025(0x10cd4901, float:8.0970723E-29)
            r0 = r0 | r9
            r9 = -741475877(0xffffffffd3cdf9db, float:-1.76932035E12)
            r8 = r8 | r9
            int r8 = ~r8
            r0 = r0 | r8
            r8 = 369(0x171, float:5.17E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r8, r11, r12)
            int r8 = r0 << 13
            r0 = r0 ^ r8
            int r8 = r0 >>> 17
            r0 = r0 ^ r8
            r8 = 5
            int r9 = r0 << 5
            r0 = r0 ^ r9
            r8 = 2
            r2 = r2[r8]
            int[] r2 = (int[]) r2
            r2[r10] = r0
            r0 = r3
            goto L_0x1486
        L_0x1397:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r11 = 4
            r12 = r9[r11]
            java.lang.String r12 = (java.lang.String) r12
            r0.add(r12)
            r11 = 3
            r12 = r9[r11]
            java.lang.String r12 = (java.lang.String) r12
            r0.add(r12)
            r0 = r2 ^ r8
            long r11 = (long) r0
            r33 = 6834809752816451584(0x5eda1f4200000000, double:8.350374952704467E148)
            long r11 = r11 ^ r33
            r0 = 2
            java.lang.Object[] r8 = new java.lang.Object[r0]     // Catch:{ all -> 0x2070 }
            r33 = 1591353186(0x5eda1f62, double:7.862329396E-315)
            java.lang.Long r0 = java.lang.Long.valueOf(r33)     // Catch:{ all -> 0x2070 }
            r2 = 1
            r8[r2] = r0     // Catch:{ all -> 0x2070 }
            java.lang.Long r0 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x2070 }
            r8[r10] = r0     // Catch:{ all -> 0x2070 }
            byte[] r0 = $$d     // Catch:{ all -> 0x2070 }
            r2 = 8
            byte r11 = r0[r2]     // Catch:{ all -> 0x2070 }
            int r11 = -r11
            byte r11 = (byte) r11     // Catch:{ all -> 0x2070 }
            r12 = r11 | 88
            short r12 = (short) r12     // Catch:{ all -> 0x2070 }
            r13 = 56
            byte r15 = r0[r13]     // Catch:{ all -> 0x2070 }
            r7 = 1
            int r15 = r15 - r7
            byte r13 = (byte) r15     // Catch:{ all -> 0x2070 }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r11, r12, r13, r15)     // Catch:{ all -> 0x2070 }
            r11 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x2070 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x2070 }
            r12 = 284(0x11c, float:3.98E-43)
            byte r12 = r0[r12]     // Catch:{ all -> 0x2070 }
            int r12 = -r12
            byte r12 = (byte) r12     // Catch:{ all -> 0x2070 }
            r13 = 52
            short r13 = (short) r13     // Catch:{ all -> 0x2070 }
            r15 = 11
            byte r0 = r0[r15]     // Catch:{ all -> 0x2070 }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x2070 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r12, r13, r0, r15)     // Catch:{ all -> 0x2070 }
            r0 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x2070 }
            r12 = 2
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x2070 }
            java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ all -> 0x2070 }
            r13[r10] = r12     // Catch:{ all -> 0x2070 }
            r7 = 1
            r13[r7] = r12     // Catch:{ all -> 0x2070 }
            java.lang.reflect.Method r0 = r11.getMethod(r0, r13)     // Catch:{ all -> 0x2070 }
            r11 = 0
            r0.invoke(r11, r8)     // Catch:{ all -> 0x2070 }
            r0 = 5
            java.lang.Object[] r8 = new java.lang.Object[r0]
            int[] r0 = new int[r7]
            r8[r10] = r0
            int[] r11 = new int[r7]
            r8[r7] = r11
            int[] r12 = new int[r7]
            r13 = 2
            r8[r13] = r12
            r12 = r9[r13]
            int[] r12 = (int[]) r12
            r12 = r12[r10]
            r13 = r9[r10]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r15 = r9[r7]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r18 = 4
            r27 = r9[r18]
            java.lang.String r27 = (java.lang.String) r27
            r31 = 3
            r9 = r9[r31]
            java.lang.String r9 = (java.lang.String) r9
            int[] r0 = (int[]) r0
            r0[r10] = r13
            int[] r11 = (int[]) r11
            r11[r10] = r15
            r8[r18] = r27
            r8[r31] = r9
            r0 = r3
            long r2 = android.os.SystemClock.uptimeMillis()
            int r3 = (int) r2
            r2 = -264787992(0xfffffffff037a7e8, float:-2.2735497E29)
            r2 = r2 | r3
            int r2 = ~r2
            r9 = 17321990(0x1085006, float:2.503667E-38)
            r2 = r2 | r9
            int r2 = r2 * 104
            r9 = -658942819(0xffffffffd8b9549d, float:-1.6301845E15)
            int r2 = r2 + r9
            int r9 = ~r3
            r11 = 1073242015(0x3ff85f9f, float:1.9404181)
            r9 = r9 | r11
            int r9 = ~r9
            int r9 = r9 * -104
            int r9 = r9 + r2
            r2 = 104(0x68, float:1.46E-43)
            r11 = 825776014(0x3138578e, float:2.6825293E-9)
            r3 = r3 | r11
            int r2 = android.support.v4.media.session.h.k(r3, r2, r9, r12)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r9 = r2 << 5
            r2 = r2 ^ r9
            r3 = 2
            r8 = r8[r3]
            int[] r8 = (int[]) r8
            r8[r10] = r2
        L_0x1486:
            r2 = -1156629318(0xffffffffbb0f3cba, float:-0.0021856264)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x14c8
            int r2 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r2 = r2 >> 16
            int r33 = 24 - r2
            int r2 = android.view.KeyEvent.getDeadChar(r10, r10)
            char r2 = (char) r2
            long r8 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r36 = 1804892308(0x6b947894, float:3.5898087E26)
            r37 = 0
            int r3 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            int r3 = r3 + 521
            r8 = 2
            byte r9 = (byte) r8
            r8 = 3
            int r11 = r9 + -3
            byte r8 = (byte) r11
            r7 = 1
            int r12 = r8 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r7]
            u(r9, r8, r11, r12)
            r8 = r12[r10]
            r38 = r8
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r2
            r35 = r3
            java.lang.Object r2 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x14c8:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r3 = 0
            long r8 = r2.getLong(r3)
            int r2 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            if (r2 == 0) goto L_0x15b8
            r11 = 1909(0x775, double:9.43E-321)
            long r8 = r8 + r11
            java.lang.Class r2 = java.lang.Class.forName(r4)
            java.lang.Class[] r11 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r1, r11)
            java.lang.Object[] r11 = new java.lang.Object[r10]
            java.lang.Object r2 = r2.invoke(r3, r11)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            int r11 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r11 < 0) goto L_0x15b8
            r2 = -1158476360(0xffffffffbaf30db8, float:-0.0018543517)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x1532
            int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r2 = r2 >> 16
            int r33 = r2 + 24
            long r2 = android.os.SystemClock.currentThreadTimeMillis()
            r36 = 1785219478(0x6a684996, float:7.0204572E25)
            r37 = 0
            int r8 = (r2 > r24 ? 1 : (r2 == r24 ? 0 : -1))
            r2 = 1
            int r12 = 1 - r8
            char r3 = (char) r12
            int r7 = android.graphics.Color.argb(r10, r10, r10, r10)
            int r8 = r7 + 522
            byte r9 = (byte) r10
            int r7 = r9 + -1
            byte r11 = (byte) r7
            int r12 = r11 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r2]
            u(r9, r11, r12, r13)
            r2 = r13[r10]
            r38 = r2
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r3
            r35 = r8
            java.lang.Object r2 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x1532:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r3 = 0
            java.lang.Object r2 = r2.get(r3)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r3 = 4
            java.lang.Object[] r8 = new java.lang.Object[r3]
            r3 = 1
            int[] r7 = new int[r3]
            r8[r10] = r7
            int[] r7 = new int[r3]
            r9 = 2
            r8[r9] = r7
            int[] r11 = new int[r3]
            r12 = 3
            r8[r12] = r11
            r13 = r2[r12]
            int[] r13 = (int[]) r13
            r12 = r13[r10]
            r13 = r2[r9]
            int[] r13 = (int[]) r13
            r9 = r13[r10]
            r2 = r2[r3]
            java.lang.String r2 = (java.lang.String) r2
            int[] r11 = (int[]) r11
            r11[r10] = r12
            int[] r7 = (int[]) r7
            r7[r10] = r9
            r8[r3] = r2
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            long r2 = r2.getId()
            int r3 = (int) r2
            int r2 = ~r3
            r9 = -10912007(0xffffffffff597ef9, float:-2.8910175E38)
            r9 = r9 | r2
            int r9 = ~r9
            r11 = 1118803215(0x42af950f, float:87.79113)
            r11 = r11 | r3
            int r11 = ~r11
            r9 = r9 | r11
            r11 = 520(0x208, float:7.29E-43)
            int r9 = r9 * 520
            r11 = 1740794653(0x67c26b1d, float:1.83623E24)
            int r9 = r9 + r11
            r11 = -1118803216(0xffffffffbd506af0, float:-0.050883234)
            r11 = r11 | r2
            int r11 = ~r11
            r12 = 234285510(0xdf6e9c6, float:1.5217199E-30)
            r3 = r3 | r12
            int r3 = ~r3
            r11 = r11 | r3
            int r11 = r11 * -1040
            int r11 = r11 + r9
            r9 = -234285511(0xfffffffff2091639, float:-2.715284E30)
            r2 = r2 | r9
            int r2 = ~r2
            r9 = 1107891209(0x42091409, float:34.269566)
            r2 = r2 | r9
            r2 = r2 | r3
            r3 = 1318309615(0x4e93ceef, float:1.23990618E9)
            r9 = 520(0x208, float:7.29E-43)
            int r2 = android.support.v4.media.session.h.k(r2, r9, r11, r3)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r9 = r2 << 5
            r2 = r2 ^ r9
            r3 = r8[r10]
            int[] r3 = (int[]) r3
            r3[r10] = r2
        L_0x15b5:
            r2 = 2
            goto L_0x170c
        L_0x15b8:
            java.lang.Class r2 = java.lang.Class.forName(r5)
            java.lang.Class[] r3 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r14, r3)
            r3 = 0
            java.lang.Object r2 = r2.invoke(r3, r3)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x15e0
            boolean r3 = r2 instanceof android.content.ContextWrapper
            if (r3 == 0) goto L_0x15dc
            r3 = r2
            android.content.ContextWrapper r3 = (android.content.ContextWrapper) r3
            android.content.Context r3 = r3.getBaseContext()
            if (r3 == 0) goto L_0x15d9
            goto L_0x15dc
        L_0x15d9:
            r2 = 4
            r3 = 0
            goto L_0x15e2
        L_0x15dc:
            android.content.Context r2 = r2.getApplicationContext()
        L_0x15e0:
            r3 = r2
            r2 = 4
        L_0x15e2:
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x2072 }
            r2 = 1318309615(0x4e93ceef, float:1.23990618E9)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x2072 }
            r9 = 3
            r8[r9] = r2     // Catch:{ all -> 0x2072 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x2072 }
            r9 = 2
            r8[r9] = r2     // Catch:{ all -> 0x2072 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x2072 }
            r7 = 1
            r8[r7] = r2     // Catch:{ all -> 0x2072 }
            r8[r10] = r3     // Catch:{ all -> 0x2072 }
            byte[] r9 = $$d     // Catch:{ all -> 0x2072 }
            r2 = 8
            byte r11 = r9[r2]     // Catch:{ all -> 0x2072 }
            int r11 = -r11
            byte r11 = (byte) r11     // Catch:{ all -> 0x2072 }
            int r12 = $$e     // Catch:{ all -> 0x2072 }
            r12 = r12 | 100
            short r12 = (short) r12     // Catch:{ all -> 0x2072 }
            r13 = 56
            byte r15 = r9[r13]     // Catch:{ all -> 0x2072 }
            r7 = 1
            int r15 = r15 - r7
            byte r13 = (byte) r15     // Catch:{ all -> 0x2072 }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2072 }
            v(r11, r12, r13, r15)     // Catch:{ all -> 0x2072 }
            r11 = r15[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x2072 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x2072 }
            r12 = 56
            byte r13 = r9[r12]     // Catch:{ all -> 0x2072 }
            byte r12 = (byte) r13     // Catch:{ all -> 0x2072 }
            r13 = 90
            short r13 = (short) r13     // Catch:{ all -> 0x2072 }
            r15 = 11
            byte r9 = r9[r15]     // Catch:{ all -> 0x2072 }
            int r9 = -r9
            byte r9 = (byte) r9     // Catch:{ all -> 0x2072 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2072 }
            v(r12, r13, r9, r15)     // Catch:{ all -> 0x2072 }
            r9 = r15[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x2072 }
            r12 = 4
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x2072 }
            r13[r10] = r6     // Catch:{ all -> 0x2072 }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x2072 }
            r7 = 1
            r13[r7] = r12     // Catch:{ all -> 0x2072 }
            r15 = 2
            r13[r15] = r12     // Catch:{ all -> 0x2072 }
            r15 = 3
            r13[r15] = r12     // Catch:{ all -> 0x2072 }
            java.lang.reflect.Method r9 = r11.getMethod(r9, r13)     // Catch:{ all -> 0x2072 }
            r11 = 0
            java.lang.Object r8 = r9.invoke(r11, r8)     // Catch:{ all -> 0x2072 }
            java.lang.Object[] r8 = (java.lang.Object[]) r8     // Catch:{ all -> 0x2072 }
            if (r3 == 0) goto L_0x15b5
            int r3 = f10261l
            int r3 = r3 + 57
            int r3 = r3 % 128
            f10266r = r3
            r3 = -1158476360(0xffffffffbaf30db8, float:-0.0018543517)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x169d
            int r3 = android.text.TextUtils.getOffsetAfter(r0, r10)
            int r33 = r3 + 24
            int r3 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r3 = r3 >> 16
            char r3 = (char) r3
            int r9 = android.view.ViewConfiguration.getScrollBarSize()
            r2 = 8
            int r9 = r9 >> r2
            int r9 = 522 - r9
            byte r11 = (byte) r10
            r7 = 1
            int r12 = r11 + -1
            byte r12 = (byte) r12
            int r13 = r12 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r7]
            u(r11, r12, r13, r15)
            r11 = r15[r10]
            r38 = r11
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = 1785219478(0x6a684996, float:7.0204572E25)
            r37 = 0
            r34 = r3
            r35 = r9
            java.lang.Object r3 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x169d:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r9 = 0
            r3.set(r9, r8)
            java.lang.Class r3 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x1706 }
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x1706 }
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r1, r11)     // Catch:{ Exception -> 0x1706 }
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1706 }
            java.lang.Object r3 = r3.invoke(r9, r11)     // Catch:{ Exception -> 0x1706 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ Exception -> 0x1706 }
            long r11 = r3.longValue()     // Catch:{ Exception -> 0x1706 }
            java.lang.Long r3 = java.lang.Long.valueOf(r11)
            r9 = -1156629318(0xffffffffbb0f3cba, float:-0.0021856264)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r9)
            if (r9 != 0) goto L_0x16fe
            float r9 = android.view.ViewConfiguration.getScrollFriction()
            r36 = 1804892308(0x6b947894, float:3.5898087E26)
            r37 = 0
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r33 = 25 - r9
            int r9 = android.view.View.resolveSize(r10, r10)
            char r9 = (char) r9
            int r11 = android.text.TextUtils.indexOf(r0, r0, r10)
            int r11 = 522 - r11
            r12 = 2
            byte r13 = (byte) r12
            r12 = 3
            int r15 = r13 + -3
            byte r12 = (byte) r15
            r7 = 1
            int r15 = r12 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r2 = new java.lang.Object[r7]
            u(r13, r12, r15, r2)
            r2 = r2[r10]
            r38 = r2
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r9
            r35 = r11
            java.lang.Object r9 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x16fe:
            java.lang.reflect.Field r9 = (java.lang.reflect.Field) r9
            r2 = 0
            r9.set(r2, r3)
            goto L_0x15b5
        L_0x1706:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x170c:
            r3 = r8[r2]
            int[] r3 = (int[]) r3
            r3 = r3[r10]
            r9 = 3
            r11 = r8[r9]
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            if (r11 != r3) goto L_0x1789
            r12 = 4
            java.lang.Object[] r3 = new java.lang.Object[r12]
            r7 = 1
            int[] r11 = new int[r7]
            r3[r10] = r11
            int[] r11 = new int[r7]
            r3[r2] = r11
            int[] r12 = new int[r7]
            r3[r9] = r12
            r13 = r8[r10]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r15 = r8[r9]
            int[] r15 = (int[]) r15
            r9 = r15[r10]
            r15 = r8[r2]
            int[] r15 = (int[]) r15
            r2 = r15[r10]
            r8 = r8[r7]
            java.lang.String r8 = (java.lang.String) r8
            int[] r12 = (int[]) r12
            r12[r10] = r9
            int[] r11 = (int[]) r11
            r11[r10] = r2
            r3[r7] = r8
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r8 = r2.maxMemory()
            int r2 = (int) r8
            r8 = -203378439(0xfffffffff3e0b0f9, float:-3.5603758E31)
            r8 = r8 | r2
            int r8 = ~r8
            r9 = 67571462(0x4070f06, float:1.5876072E-36)
            r8 = r8 | r9
            int r9 = r8 * 992
            r11 = 235979301(0xe10c225, float:1.7842848E-30)
            int r9 = r9 + r11
            int r11 = ~r2
            r12 = 1285517263(0x4c9f6fcf, float:8.3590776E7)
            r11 = r11 | r12
            int r11 = ~r11
            r8 = r8 | r11
            int r8 = r8 * -496
            int r8 = r8 + r9
            r9 = 496(0x1f0, float:6.95E-43)
            r11 = 1149710287(0x44872fcf, float:1081.494)
            r2 = r2 | r11
            int r2 = android.support.v4.media.session.h.k(r2, r9, r8, r13)
            int r8 = r2 << 13
            r2 = r2 ^ r8
            int r8 = r2 >>> 17
            r2 = r2 ^ r8
            r8 = 5
            int r9 = r2 << 5
            r2 = r2 ^ r9
            r3 = r3[r10]
            int[] r3 = (int[]) r3
            r3[r10] = r2
            goto L_0x18a7
        L_0x1789:
            java.lang.Class r2 = java.lang.Class.forName(r5)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r14, r9)
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r9)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x17c5
            boolean r9 = r2 instanceof android.content.ContextWrapper
            r7 = 1
            r9 = r9 ^ r7
            if (r9 == r7) goto L_0x17c1
            int r9 = f10266r
            int r9 = r9 + 29
            int r12 = r9 % 128
            f10261l = r12
            r12 = 2
            int r9 = r9 % r12
            if (r9 != 0) goto L_0x17ba
            r9 = r2
            android.content.ContextWrapper r9 = (android.content.ContextWrapper) r9
            android.content.Context r9 = r9.getBaseContext()
            if (r9 == 0) goto L_0x17b8
            goto L_0x17c1
        L_0x17b8:
            r2 = 0
            goto L_0x17c5
        L_0x17ba:
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            r2.getBaseContext()
            r0 = 0
            throw r0
        L_0x17c1:
            android.content.Context r2 = r2.getApplicationContext()
        L_0x17c5:
            android.os.Looper r9 = android.os.Looper.myLooper()
            if (r9 != 0) goto L_0x17cc
            r2 = 0
        L_0x17cc:
            r3 = r3 ^ r11
            long r11 = (long) r3
            r33 = -6029278680717459456(0xac53b2fc00000000, double:-3.689003235237455E-95)
            long r11 = r11 ^ r33
            r3 = 3
            java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch:{ all -> 0x2070 }
            r33 = -1403800840(0xffffffffac53b2f8, double:NaN)
            java.lang.Long r3 = java.lang.Long.valueOf(r33)     // Catch:{ all -> 0x2070 }
            r13 = 2
            r9[r13] = r3     // Catch:{ all -> 0x2070 }
            java.lang.Long r3 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x2070 }
            r7 = 1
            r9[r7] = r3     // Catch:{ all -> 0x2070 }
            r9[r10] = r2     // Catch:{ all -> 0x2070 }
            byte[] r3 = $$d     // Catch:{ all -> 0x2070 }
            r2 = 8
            byte r11 = r3[r2]     // Catch:{ all -> 0x2070 }
            int r11 = -r11
            byte r11 = (byte) r11     // Catch:{ all -> 0x2070 }
            r12 = 3
            byte r13 = r3[r12]     // Catch:{ all -> 0x2070 }
            r7 = 1
            int r13 = r13 + r7
            short r12 = (short) r13     // Catch:{ all -> 0x2070 }
            r13 = 56
            byte r15 = r3[r13]     // Catch:{ all -> 0x2070 }
            int r15 = r15 - r7
            byte r13 = (byte) r15     // Catch:{ all -> 0x2070 }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r11, r12, r13, r15)     // Catch:{ all -> 0x2070 }
            r11 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x2070 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x2070 }
            r12 = 56
            byte r13 = r3[r12]     // Catch:{ all -> 0x2070 }
            r7 = 1
            int r13 = r13 - r7
            byte r12 = (byte) r13     // Catch:{ all -> 0x2070 }
            r13 = 111(0x6f, float:1.56E-43)
            byte r15 = r3[r13]     // Catch:{ all -> 0x2070 }
            int r13 = -r15
            short r13 = (short) r13     // Catch:{ all -> 0x2070 }
            r15 = 11
            byte r3 = r3[r15]     // Catch:{ all -> 0x2070 }
            int r3 = -r3
            byte r3 = (byte) r3     // Catch:{ all -> 0x2070 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r12, r13, r3, r15)     // Catch:{ all -> 0x2070 }
            r3 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x2070 }
            r12 = 3
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x2070 }
            r13[r10] = r6     // Catch:{ all -> 0x2070 }
            java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ all -> 0x2070 }
            r7 = 1
            r13[r7] = r12     // Catch:{ all -> 0x2070 }
            r15 = 2
            r13[r15] = r12     // Catch:{ all -> 0x2070 }
            java.lang.reflect.Method r3 = r11.getMethod(r3, r13)     // Catch:{ all -> 0x2070 }
            r11 = 0
            r3.invoke(r11, r9)     // Catch:{ all -> 0x2070 }
            r3 = 4
            java.lang.Object[] r9 = new java.lang.Object[r3]
            int[] r3 = new int[r7]
            r9[r10] = r3
            int[] r3 = new int[r7]
            r9[r15] = r3
            int[] r11 = new int[r7]
            r12 = 3
            r9[r12] = r11
            r13 = r8[r10]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r18 = r8[r12]
            int[] r18 = (int[]) r18
            r12 = r18[r10]
            r18 = r8[r15]
            int[] r18 = (int[]) r18
            r15 = r18[r10]
            r8 = r8[r7]
            java.lang.String r8 = (java.lang.String) r8
            int[] r11 = (int[]) r11
            r11[r10] = r12
            int[] r3 = (int[]) r3
            r3[r10] = r15
            r9[r7] = r8
            int r3 = android.support.v4.media.session.h.h()
            r8 = -671604550(0xffffffffd7f820ba, float:-5.45638886E14)
            r11 = r8 | r3
            int r11 = ~r11
            r12 = 671522560(0x28069f00, float:7.472972E-15)
            r11 = r11 | r12
            int r11 = r11 * 345
            r12 = -1606053432(0xffffffffa04591c8, float:-1.6734784E-19)
            int r11 = r11 + r12
            int r12 = ~r3
            r8 = r8 | r12
            int r8 = ~r8
            r12 = 9961616(0x980090, float:1.3959197E-38)
            r8 = r8 | r12
            int r8 = r8 * 345
            int r8 = r8 + r11
            r11 = -671522561(0xffffffffd7f960ff, float:-5.48389981E14)
            r3 = r3 | r11
            int r3 = ~r3
            r11 = 345(0x159, float:4.83E-43)
            int r3 = android.support.v4.media.session.h.k(r3, r11, r8, r13)
            int r8 = r3 << 13
            r3 = r3 ^ r8
            int r8 = r3 >>> 17
            r3 = r3 ^ r8
            r8 = 5
            int r11 = r3 << 5
            r3 = r3 ^ r11
            r8 = r9[r10]
            int[] r8 = (int[]) r8
            r8[r10] = r3
        L_0x18a7:
            r3 = -1151088192(0xffffffffbb63c9c0, float:-0.0034757704)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x18ef
            r8 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r0, r8, r10, r10)
            int r33 = r3 + 25
            int r3 = android.view.ViewConfiguration.getTouchSlop()
            r2 = 8
            int r3 = r3 >> r2
            char r3 = (char) r3
            int r8 = android.os.Process.getThreadPriority(r10)
            int r8 = r8 + 20
            r9 = 6
            int r8 = r8 >> r9
            int r8 = 522 - r8
            int r9 = $$b
            r9 = r9 & 26
            byte r9 = (byte) r9
            r11 = -1
            byte r12 = (byte) r11
            r7 = 1
            int r13 = r12 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r7]
            u(r9, r12, r13, r15)
            r9 = r15[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = 1811451374(0x6bf88dee, float:6.009677E26)
            r37 = 0
            r34 = r3
            r35 = r8
            java.lang.Object r3 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x18ef:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r8 = 0
            long r12 = r3.getLong(r8)
            int r3 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r3 == 0) goto L_0x19d1
            r27 = 2049(0x801, double:1.0123E-320)
            long r12 = r12 + r27
            java.lang.Class r3 = java.lang.Class.forName(r4)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r1, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r3 = r3.invoke(r8, r9)
            java.lang.Long r3 = (java.lang.Long) r3
            long r8 = r3.longValue()
            int r3 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x19d1
            r3 = -1153858755(0xffffffffbb39833d, float:-0.0028306984)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x195b
            int r3 = android.graphics.Color.alpha(r10)
            int r33 = r3 + 24
            r3 = 48
            int r8 = android.text.TextUtils.indexOf(r0, r3)
            r3 = 1
            int r8 = r8 + r3
            char r8 = (char) r8
            int r7 = android.view.ViewConfiguration.getTouchSlop()
            r2 = 8
            int r7 = r7 >> r2
            int r9 = r7 + 522
            r7 = 5
            byte r12 = (byte) r7
            r7 = -1
            byte r13 = (byte) r7
            int r7 = r13 + 1
            byte r15 = (byte) r7
            java.lang.Object[] r7 = new java.lang.Object[r3]
            r3 = r7
            u(r12, r13, r15, r3)
            r3 = r3[r10]
            r38 = r3
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = 1805829907(0x6ba2c713, float:3.9357217E26)
            r37 = 0
            r34 = r8
            r35 = r9
            java.lang.Object r3 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x195b:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r8 = 0
            java.lang.Object r3 = r3.get(r8)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            r8 = 4
            java.lang.Object[] r9 = new java.lang.Object[r8]
            r7 = 1
            int[] r8 = new int[r7]
            r9[r10] = r8
            int[] r8 = new int[r7]
            r12 = 2
            r9[r12] = r8
            int[] r13 = new int[r7]
            r15 = 3
            r9[r15] = r13
            r18 = r3[r15]
            int[] r18 = (int[]) r18
            r15 = r18[r10]
            r18 = r3[r12]
            int[] r18 = (int[]) r18
            r12 = r18[r10]
            r3 = r3[r7]
            java.lang.String r3 = (java.lang.String) r3
            int[] r13 = (int[]) r13
            r13[r10] = r15
            int[] r8 = (int[]) r8
            r8[r10] = r12
            r9[r7] = r3
            int r3 = android.support.v4.media.session.h.h()
            r8 = 834619845(0x31bf49c5, float:5.5672182E-9)
            r8 = r8 | r3
            int r8 = ~r8
            r12 = -1073708502(0xffffffffc000822a, float:-2.0079446)
            r8 = r8 | r12
            r12 = 518468880(0x1ee73510, float:2.4480022E-20)
            r12 = r12 | r3
            int r12 = ~r12
            r8 = r8 | r12
            int r8 = r8 * -744
            r12 = -322575411(0xffffffffecc5e3cd, float:-1.9138732E27)
            int r8 = r8 + r12
            int r12 = ~r3
            r13 = 279380224(0x10a70100, float:6.5871426E-29)
            r12 = r12 | r13
            int r12 = r12 * 744
            int r12 = r12 + r8
            r8 = 744(0x2e8, float:1.043E-42)
            r13 = 1073708501(0x3fff7dd5, float:1.9960276)
            r3 = r3 | r13
            r13 = -113501719(0xfffffffff93c19e9, float:-6.1042333E34)
            int r3 = android.support.v4.media.session.h.k(r3, r8, r12, r13)
            int r8 = r3 << 13
            r3 = r3 ^ r8
            int r8 = r3 >>> 17
            r3 = r3 ^ r8
            r8 = 5
            int r12 = r3 << 5
            r3 = r3 ^ r12
            r8 = r9[r10]
            int[] r8 = (int[]) r8
            r8[r10] = r3
        L_0x19ce:
            r2 = 2
            goto L_0x1ad5
        L_0x19d1:
            r3 = 2
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x2072 }
            r3 = -113501719(0xfffffffff93c19e9, float:-6.1042333E34)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x2072 }
            r7 = 1
            r8[r7] = r3     // Catch:{ all -> 0x2072 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x2072 }
            r8[r10] = r3     // Catch:{ all -> 0x2072 }
            byte[] r3 = $$d     // Catch:{ all -> 0x2072 }
            r2 = 8
            byte r9 = r3[r2]     // Catch:{ all -> 0x2072 }
            int r12 = -r9
            byte r12 = (byte) r12     // Catch:{ all -> 0x2072 }
            r13 = r12 | 145(0x91, float:2.03E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x2072 }
            int r9 = -r9
            byte r9 = (byte) r9     // Catch:{ all -> 0x2072 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2072 }
            v(r12, r13, r9, r15)     // Catch:{ all -> 0x2072 }
            r9 = r15[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x2072 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x2072 }
            r2 = 8
            byte r12 = r3[r2]     // Catch:{ all -> 0x2072 }
            int r12 = -r12
            byte r12 = (byte) r12     // Catch:{ all -> 0x2072 }
            r13 = r12 | 33
            short r13 = (short) r13     // Catch:{ all -> 0x2072 }
            r15 = 11
            byte r3 = r3[r15]     // Catch:{ all -> 0x2072 }
            int r3 = -r3
            byte r3 = (byte) r3     // Catch:{ all -> 0x2072 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2072 }
            v(r12, r13, r3, r15)     // Catch:{ all -> 0x2072 }
            r3 = r15[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x2072 }
            r12 = 2
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x2072 }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x2072 }
            r13[r10] = r12     // Catch:{ all -> 0x2072 }
            r7 = 1
            r13[r7] = r12     // Catch:{ all -> 0x2072 }
            java.lang.reflect.Method r3 = r9.getMethod(r3, r13)     // Catch:{ all -> 0x2072 }
            r9 = 0
            java.lang.Object r3 = r3.invoke(r9, r8)     // Catch:{ all -> 0x2072 }
            r9 = r3
            java.lang.Object[] r9 = (java.lang.Object[]) r9     // Catch:{ all -> 0x2072 }
            r3 = -1153858755(0xffffffffbb39833d, float:-0.0028306984)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x1a6c
            int r3 = android.view.View.resolveSize(r10, r10)
            int r33 = 24 - r3
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r10)
            r8 = -1
            int r3 = -1 - r3
            char r3 = (char) r3
            int r11 = android.graphics.ImageFormat.getBitsPerPixel(r10)
            int r12 = r11 + 523
            r11 = 5
            byte r13 = (byte) r11
            byte r15 = (byte) r8
            r7 = 1
            int r8 = r15 + 1
            byte r8 = (byte) r8
            java.lang.Object[] r2 = new java.lang.Object[r7]
            u(r13, r15, r8, r2)
            r2 = r2[r10]
            r38 = r2
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = 1805829907(0x6ba2c713, float:3.9357217E26)
            r37 = 0
            r34 = r3
            r35 = r12
            java.lang.Object r3 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x1a6c:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r2 = 0
            r3.set(r2, r9)
            java.lang.Class r3 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x2074 }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x2074 }
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r1, r8)     // Catch:{ Exception -> 0x2074 }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x2074 }
            java.lang.Object r3 = r3.invoke(r2, r8)     // Catch:{ Exception -> 0x2074 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ Exception -> 0x2074 }
            long r2 = r3.longValue()     // Catch:{ Exception -> 0x2074 }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r3 = -1151088192(0xffffffffbb63c9c0, float:-0.0034757704)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x1acd
            long r12 = android.view.ViewConfiguration.getZoomControlsTimeout()
            r36 = 1811451374(0x6bf88dee, float:6.009677E26)
            r37 = 0
            int r3 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            int r33 = r3 + 23
            int r3 = android.view.View.resolveSizeAndState(r10, r10, r10)
            char r3 = (char) r3
            int r8 = android.graphics.Color.red(r10)
            int r8 = r8 + 522
            int r12 = $$b
            r12 = r12 & 26
            byte r12 = (byte) r12
            r11 = -1
            byte r13 = (byte) r11
            r7 = 1
            int r15 = r13 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r11 = new java.lang.Object[r7]
            u(r12, r13, r15, r11)
            r11 = r11[r10]
            r38 = r11
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r3
            r35 = r8
            java.lang.Object r3 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x1acd:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r8 = 0
            r3.set(r8, r2)
            goto L_0x19ce
        L_0x1ad5:
            r3 = r9[r2]
            int[] r3 = (int[]) r3
            r3 = r3[r10]
            r8 = 3
            r11 = r9[r8]
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            if (r11 != r3) goto L_0x1b4d
            r12 = 4
            java.lang.Object[] r3 = new java.lang.Object[r12]
            r7 = 1
            int[] r11 = new int[r7]
            r3[r10] = r11
            int[] r11 = new int[r7]
            r3[r2] = r11
            int[] r12 = new int[r7]
            r3[r8] = r12
            r13 = r9[r10]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r15 = r9[r8]
            int[] r15 = (int[]) r15
            r8 = r15[r10]
            r15 = r9[r2]
            int[] r15 = (int[]) r15
            r2 = r15[r10]
            r9 = r9[r7]
            java.lang.String r9 = (java.lang.String) r9
            int[] r12 = (int[]) r12
            r12[r10] = r8
            int[] r11 = (int[]) r11
            r11[r10] = r2
            r3[r7] = r9
            int r2 = android.os.Process.myTid()
            int r8 = ~r2
            r9 = -946090726(0xffffffffc79bcd1a, float:-79770.2)
            r9 = r9 | r8
            int r9 = ~r9
            r11 = -406998001(0xffffffffe7bdb40f, float:-1.7916975E24)
            r11 = r11 | r2
            int r11 = ~r11
            r9 = r9 | r11
            int r9 = r9 * 210
            r11 = 211079131(0xc94cfdb, float:2.292811E-31)
            int r9 = r9 + r11
            r11 = -149777(0xfffffffffffdb6ef, float:NaN)
            r8 = r8 | r11
            int r8 = ~r8
            r11 = -539242502(0xffffffffdfdbcffa, float:-3.1678307E19)
            r2 = r2 | r11
            int r2 = ~r2
            r2 = r2 | r8
            r8 = 210(0xd2, float:2.94E-43)
            int r2 = android.support.v4.media.session.h.k(r2, r8, r9, r13)
            int r8 = r2 << 13
            r2 = r2 ^ r8
            int r8 = r2 >>> 17
            r2 = r2 ^ r8
            r8 = 5
            int r9 = r2 << 5
            r2 = r2 ^ r9
            r3 = r3[r10]
            int[] r3 = (int[]) r3
            r3[r10] = r2
            goto L_0x1c7b
        L_0x1b4d:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r7 = 1
            r8 = r9[r7]
            java.lang.String r8 = (java.lang.String) r8
            r2.add(r8)
            java.lang.Class r2 = java.lang.Class.forName(r5)
            java.lang.Class[] r8 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r14, r8)
            r8 = 0
            java.lang.Object r2 = r2.invoke(r8, r8)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x1b81
            boolean r8 = r2 instanceof android.content.ContextWrapper
            if (r8 == 0) goto L_0x1b7d
            r8 = r2
            android.content.ContextWrapper r8 = (android.content.ContextWrapper) r8
            android.content.Context r8 = r8.getBaseContext()
            if (r8 == 0) goto L_0x1b7b
            goto L_0x1b7d
        L_0x1b7b:
            r2 = 0
            goto L_0x1b81
        L_0x1b7d:
            android.content.Context r2 = r2.getApplicationContext()
        L_0x1b81:
            android.os.Looper r8 = android.os.Looper.myLooper()
            if (r8 != 0) goto L_0x1b97
            int r2 = f10266r
            int r2 = r2 + 49
            int r8 = r2 % 128
            f10261l = r8
            r8 = 2
            int r2 = r2 % r8
            if (r2 != 0) goto L_0x1b95
            r2 = 0
            goto L_0x1b97
        L_0x1b95:
            r2 = 0
            throw r2
        L_0x1b97:
            r3 = r3 ^ r11
            long r11 = (long) r3
            r33 = -2291952762855882752(0xe031591b00000000, double:-2.325995668813191E155)
            long r11 = r11 ^ r33
            r3 = 3
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x2070 }
            r33 = -533636853(0xffffffffe031590b, double:NaN)
            java.lang.Long r3 = java.lang.Long.valueOf(r33)     // Catch:{ all -> 0x2070 }
            r13 = 2
            r8[r13] = r3     // Catch:{ all -> 0x2070 }
            java.lang.Long r3 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x2070 }
            r7 = 1
            r8[r7] = r3     // Catch:{ all -> 0x2070 }
            r8[r10] = r2     // Catch:{ all -> 0x2070 }
            byte[] r3 = $$d     // Catch:{ all -> 0x2070 }
            r2 = 8
            byte r11 = r3[r2]     // Catch:{ all -> 0x2070 }
            int r11 = -r11
            byte r11 = (byte) r11     // Catch:{ all -> 0x2070 }
            r12 = 3
            byte r13 = r3[r12]     // Catch:{ all -> 0x2070 }
            r7 = 1
            int r13 = r13 + r7
            short r12 = (short) r13     // Catch:{ all -> 0x2070 }
            r13 = 56
            byte r15 = r3[r13]     // Catch:{ all -> 0x2070 }
            int r15 = r15 - r7
            byte r13 = (byte) r15     // Catch:{ all -> 0x2070 }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r11, r12, r13, r15)     // Catch:{ all -> 0x2070 }
            r11 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x2070 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x2070 }
            r12 = 56
            byte r13 = r3[r12]     // Catch:{ all -> 0x2070 }
            r7 = 1
            int r13 = r13 - r7
            byte r12 = (byte) r13     // Catch:{ all -> 0x2070 }
            r13 = 111(0x6f, float:1.56E-43)
            byte r15 = r3[r13]     // Catch:{ all -> 0x2070 }
            int r13 = -r15
            short r13 = (short) r13     // Catch:{ all -> 0x2070 }
            r15 = 11
            byte r3 = r3[r15]     // Catch:{ all -> 0x2070 }
            int r3 = -r3
            byte r3 = (byte) r3     // Catch:{ all -> 0x2070 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r12, r13, r3, r15)     // Catch:{ all -> 0x2070 }
            r3 = r15[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x2070 }
            r12 = 3
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x2070 }
            r13[r10] = r6     // Catch:{ all -> 0x2070 }
            java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ all -> 0x2070 }
            r7 = 1
            r13[r7] = r12     // Catch:{ all -> 0x2070 }
            r15 = 2
            r13[r15] = r12     // Catch:{ all -> 0x2070 }
            java.lang.reflect.Method r3 = r11.getMethod(r3, r13)     // Catch:{ all -> 0x2070 }
            r11 = 0
            r3.invoke(r11, r8)     // Catch:{ all -> 0x2070 }
            r3 = 4
            java.lang.Object[] r8 = new java.lang.Object[r3]
            int[] r3 = new int[r7]
            r8[r10] = r3
            int[] r3 = new int[r7]
            r8[r15] = r3
            int[] r11 = new int[r7]
            r12 = 3
            r8[r12] = r11
            r13 = r9[r10]
            int[] r13 = (int[]) r13
            r13 = r13[r10]
            r18 = r9[r12]
            int[] r18 = (int[]) r18
            r12 = r18[r10]
            r18 = r9[r15]
            int[] r18 = (int[]) r18
            r15 = r18[r10]
            r9 = r9[r7]
            java.lang.String r9 = (java.lang.String) r9
            int[] r11 = (int[]) r11
            r11[r10] = r12
            int[] r3 = (int[]) r3
            r3[r10] = r15
            r8[r7] = r9
            long r11 = android.os.SystemClock.elapsedRealtime()
            int r3 = (int) r11
            int r9 = ~r3
            r11 = -693373511(0xffffffffd6abf5b9, float:-9.453593E13)
            r11 = r11 | r9
            int r11 = ~r11
            r12 = 558891014(0x21500006, float:7.047317E-19)
            r11 = r11 | r12
            int r11 = r11 * 168
            r12 = 1667449613(0x6363430d, float:4.1922424E21)
            int r11 = r11 + r12
            r12 = -558891015(0xffffffffdeaffff9, float:-6.3410644E18)
            r12 = r12 | r3
            int r12 = ~r12
            int r12 = r12 * 168
            int r12 = r12 + r11
            r11 = -659715216(0xffffffffd8ad8b70, float:-1.52651513E15)
            r9 = r9 | r11
            int r9 = ~r9
            r11 = 100824201(0x6027489, float:2.45359E-35)
            r9 = r9 | r11
            r11 = -134482497(0xfffffffff7fbf5bf, float:-1.02207096E34)
            r3 = r3 | r11
            int r3 = ~r3
            r3 = r3 | r9
            r9 = 168(0xa8, float:2.35E-43)
            int r3 = android.support.v4.media.session.h.k(r3, r9, r12, r13)
            int r9 = r3 << 13
            r3 = r3 ^ r9
            int r9 = r3 >>> 17
            r3 = r3 ^ r9
            r9 = 5
            int r11 = r3 << 5
            r3 = r3 ^ r11
            r8 = r8[r10]
            int[] r8 = (int[]) r8
            r8[r10] = r3
        L_0x1c7b:
            r3 = -1154782276(0xffffffffbb2b6bbc, float:-0.0026156744)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x1cc4
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r3 = r3 >> 16
            int r33 = 24 - r3
            r3 = 48
            int r8 = android.text.TextUtils.indexOf(r0, r3, r10, r10)
            r3 = -1
            int r8 = -1 - r8
            char r3 = (char) r8
            long r8 = android.os.SystemClock.elapsedRealtimeNanos()
            r36 = 1806708626(0x6bb02f92, float:4.2599118E26)
            r37 = 0
            int r12 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            int r8 = r12 + 521
            byte[] r9 = $$a
            int r9 = r9.length
            byte r9 = (byte) r9
            r12 = 5
            int r13 = r9 + -5
            byte r12 = (byte) r13
            r7 = 1
            int r13 = r12 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r15 = new java.lang.Object[r7]
            u(r9, r12, r13, r15)
            r9 = r15[r10]
            r38 = r9
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r3
            r35 = r8
            java.lang.Object r3 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x1cc4:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r8 = 0
            long r12 = r3.getLong(r8)
            int r3 = (r12 > r24 ? 1 : (r12 == r24 ? 0 : -1))
            if (r3 == 0) goto L_0x1dad
            r20 = 1993(0x7c9, double:9.847E-321)
            long r12 = r12 + r20
            java.lang.Class r3 = java.lang.Class.forName(r4)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r1, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r3 = r3.invoke(r8, r9)
            java.lang.Long r3 = (java.lang.Long) r3
            long r8 = r3.longValue()
            int r3 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x1dad
            r0 = -1152935234(0xffffffffbb479abe, float:-0.0030457224)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1d30
            r0 = 16777240(0x1000018, float:2.3509954E-38)
            int r1 = android.graphics.Color.rgb(r10, r10, r10)
            int r33 = r1 + r0
            r0 = 48
            char r1 = android.text.AndroidCharacter.getMirror(r0)
            int r13 = 48 - r1
            char r0 = (char) r13
            int r1 = android.view.View.combineMeasuredStates(r10, r10)
            int r1 = 522 - r1
            r3 = 6
            byte r3 = (byte) r3
            r4 = -1
            byte r4 = (byte) r4
            r7 = 1
            int r12 = r4 + 1
            byte r8 = (byte) r12
            java.lang.Object[] r9 = new java.lang.Object[r7]
            u(r3, r4, r8, r9)
            r3 = r9[r10]
            r38 = r3
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r36 = 1809637008(0x6bdcde90, float:5.340294E26)
            r37 = 0
            r34 = r0
            r35 = r1
            java.lang.Object r0 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x1d30:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 4
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r1 = 1
            int[] r4 = new int[r1]
            r3[r10] = r4
            int[] r4 = new int[r1]
            r7 = 2
            r3[r7] = r4
            int[] r8 = new int[r1]
            r9 = 3
            r3[r9] = r8
            r11 = r0[r9]
            int[] r11 = (int[]) r11
            r9 = r11[r10]
            r11 = r0[r7]
            int[] r11 = (int[]) r11
            r7 = r11[r10]
            r0 = r0[r1]
            java.lang.String r0 = (java.lang.String) r0
            int[] r8 = (int[]) r8
            r8[r10] = r9
            int[] r4 = (int[]) r4
            r4[r10] = r7
            r3[r1] = r0
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r0 = r0.maxMemory()
            int r1 = (int) r0
            int r0 = ~r1
            r4 = 701440770(0x29cf2302, float:9.1987195E-14)
            r4 = r4 | r0
            int r4 = ~r4
            r8 = 101734609(0x61058d1, float:2.7148642E-35)
            r4 = r4 | r8
            int r4 = r4 * -108
            r8 = -558819201(0xffffffffdeb1187f, float:-6.3805446E18)
            int r4 = r4 + r8
            r8 = -651647956(0xffffffffd928a42c, float:-2.96676906E15)
            r8 = r8 | r1
            int r8 = ~r8
            r9 = 151527424(0x9082000, float:1.638545E-33)
            r8 = r8 | r9
            r11 = 651647955(0x26d75bd3, float:1.4943511E-15)
            r0 = r0 | r11
            int r0 = ~r0
            r0 = r0 | r8
            int r0 = r0 * 54
            int r0 = r0 + r4
            r4 = 54
            r1 = r1 | r9
            r8 = -1289592772(0xffffffffb322603c, float:-3.780609E-8)
            int r0 = android.support.v4.media.session.h.k(r1, r4, r0, r8)
            int r1 = r0 << 13
            r0 = r0 ^ r1
            int r1 = r0 >>> 17
            r0 = r0 ^ r1
            r1 = 5
            int r4 = r0 << 5
            r0 = r0 ^ r4
            r1 = r3[r10]
            int[] r1 = (int[]) r1
            r1[r10] = r0
        L_0x1daa:
            r0 = 2
            goto L_0x1efa
        L_0x1dad:
            java.lang.Class r3 = java.lang.Class.forName(r5)
            java.lang.Class[] r8 = new java.lang.Class[r10]
            java.lang.reflect.Method r3 = r3.getMethod(r14, r8)
            r8 = 0
            java.lang.Object r3 = r3.invoke(r8, r8)
            android.content.Context r3 = (android.content.Context) r3
            if (r3 == 0) goto L_0x1dcf
            boolean r8 = r3 instanceof android.content.ContextWrapper
            if (r8 == 0) goto L_0x1dd1
            r8 = r3
            android.content.ContextWrapper r8 = (android.content.ContextWrapper) r8
            android.content.Context r8 = r8.getBaseContext()
            if (r8 == 0) goto L_0x1dce
            goto L_0x1dd1
        L_0x1dce:
            r3 = 0
        L_0x1dcf:
            r8 = 3
            goto L_0x1dd6
        L_0x1dd1:
            android.content.Context r3 = r3.getApplicationContext()
            goto L_0x1dcf
        L_0x1dd6:
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x2072 }
            r8 = -1289592772(0xffffffffb322603c, float:-3.780609E-8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x2072 }
            r12 = 2
            r9[r12] = r8     // Catch:{ all -> 0x2072 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x2072 }
            r7 = 1
            r9[r7] = r8     // Catch:{ all -> 0x2072 }
            r9[r10] = r3     // Catch:{ all -> 0x2072 }
            byte[] r8 = $$d     // Catch:{ all -> 0x2072 }
            r2 = 8
            byte r12 = r8[r2]     // Catch:{ all -> 0x2072 }
            int r12 = -r12
            byte r12 = (byte) r12     // Catch:{ all -> 0x2072 }
            r13 = r12 | 165(0xa5, float:2.31E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x2072 }
            r15 = 11
            r2 = r13 & 11
            byte r2 = (byte) r2     // Catch:{ all -> 0x2072 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2072 }
            v(r12, r13, r2, r15)     // Catch:{ all -> 0x2072 }
            r2 = r15[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x2072 }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x2072 }
            r12 = 56
            byte r13 = r8[r12]     // Catch:{ all -> 0x2072 }
            r7 = 1
            int r13 = r13 - r7
            byte r12 = (byte) r13     // Catch:{ all -> 0x2072 }
            r13 = 111(0x6f, float:1.56E-43)
            byte r13 = r8[r13]     // Catch:{ all -> 0x2072 }
            int r13 = -r13
            short r13 = (short) r13     // Catch:{ all -> 0x2072 }
            r15 = 11
            byte r8 = r8[r15]     // Catch:{ all -> 0x2072 }
            int r8 = -r8
            byte r8 = (byte) r8     // Catch:{ all -> 0x2072 }
            r7 = 1
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x2072 }
            v(r12, r13, r8, r15)     // Catch:{ all -> 0x2072 }
            r8 = r15[r10]     // Catch:{ all -> 0x2072 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x2072 }
            r12 = 3
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x2072 }
            r13[r10] = r6     // Catch:{ all -> 0x2072 }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x2072 }
            r7 = 1
            r13[r7] = r12     // Catch:{ all -> 0x2072 }
            r15 = 2
            r13[r15] = r12     // Catch:{ all -> 0x2072 }
            java.lang.reflect.Method r2 = r2.getMethod(r8, r13)     // Catch:{ all -> 0x2072 }
            r8 = 0
            java.lang.Object r2 = r2.invoke(r8, r9)     // Catch:{ all -> 0x2072 }
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x2072 }
            if (r3 == 0) goto L_0x1ef7
            r3 = -1152935234(0xffffffffbb479abe, float:-0.0030457224)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x1e85
            r8 = 48
            int r0 = android.text.TextUtils.indexOf(r0, r8, r10, r10)
            int r33 = 23 - r0
            float r0 = android.media.AudioTrack.getMaxVolume()
            r36 = 1809637008(0x6bdcde90, float:5.340294E26)
            r37 = 0
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            r7 = 1
            int r12 = 1 - r0
            char r0 = (char) r12
            float r8 = android.util.TypedValue.complexToFloat(r10)
            int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            int r3 = 522 - r8
            r8 = 6
            byte r8 = (byte) r8
            r9 = -1
            byte r9 = (byte) r9
            int r12 = r9 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r7]
            u(r8, r9, r11, r12)
            r8 = r12[r10]
            r38 = r8
            java.lang.String r38 = (java.lang.String) r38
            r39 = 0
            r34 = r0
            r35 = r3
            java.lang.Object r3 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)
        L_0x1e85:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r0 = 0
            r3.set(r0, r2)
            java.lang.Class r3 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x1ef1 }
            java.lang.Class[] r4 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x1ef1 }
            java.lang.reflect.Method r1 = r3.getDeclaredMethod(r1, r4)     // Catch:{ Exception -> 0x1ef1 }
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1ef1 }
            java.lang.Object r1 = r1.invoke(r0, r3)     // Catch:{ Exception -> 0x1ef1 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x1ef1 }
            long r0 = r1.longValue()     // Catch:{ Exception -> 0x1ef1 }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = -1154782276(0xffffffffbb2b6bbc, float:-0.0026156744)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)
            if (r1 != 0) goto L_0x1eea
            r3 = 0
            float r1 = android.graphics.PointF.length(r3, r3)
            r35 = 1806708626(0x6bb02f92, float:4.2599118E26)
            r36 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r32 = r1 + 24
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 >> 16
            char r1 = (char) r1
            int r3 = android.view.View.resolveSizeAndState(r10, r10, r10)
            int r3 = 522 - r3
            byte[] r4 = $$a
            int r4 = r4.length
            byte r4 = (byte) r4
            r8 = 5
            int r9 = r4 + -5
            byte r8 = (byte) r9
            r7 = 1
            int r12 = r8 + 1
            byte r9 = (byte) r12
            java.lang.Object[] r11 = new java.lang.Object[r7]
            u(r4, r8, r9, r11)
            r4 = r11[r10]
            r37 = r4
            java.lang.String r37 = (java.lang.String) r37
            r38 = 0
            r33 = r1
            r34 = r3
            java.lang.Object r1 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)
        L_0x1eea:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r3 = 0
            r1.set(r3, r0)
            goto L_0x1ef7
        L_0x1ef1:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x1ef7:
            r3 = r2
            goto L_0x1daa
        L_0x1efa:
            r1 = r3[r0]
            int[] r1 = (int[]) r1
            r1 = r1[r10]
            r2 = 3
            r4 = r3[r2]
            int[] r4 = (int[]) r4
            r4 = r4[r10]
            if (r4 != r1) goto L_0x1f6c
            r8 = 4
            java.lang.Object[] r1 = new java.lang.Object[r8]
            r4 = 1
            int[] r5 = new int[r4]
            r1[r10] = r5
            int[] r5 = new int[r4]
            r1[r0] = r5
            int[] r6 = new int[r4]
            r1[r2] = r6
            r7 = r3[r10]
            int[] r7 = (int[]) r7
            r7 = r7[r10]
            r2 = r3[r2]
            int[] r2 = (int[]) r2
            r2 = r2[r10]
            r0 = r3[r0]
            int[] r0 = (int[]) r0
            r0 = r0[r10]
            r3 = r3[r4]
            java.lang.String r3 = (java.lang.String) r3
            int[] r6 = (int[]) r6
            r6[r10] = r2
            int[] r5 = (int[]) r5
            r5[r10] = r0
            r1[r4] = r3
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r2 = r0.maxMemory()
            int r0 = (int) r2
            r2 = 560902749(0x216eb25d, float:8.08736E-19)
            r0 = r0 | r2
            int r0 = ~r0
            r2 = 240746021(0xe597e25, float:2.6808051E-30)
            r2 = r2 | r0
            int r2 = r2 * -658
            r3 = 171380655(0xa370faf, float:8.814079E-33)
            int r2 = r2 + r3
            r3 = 658(0x292, float:9.22E-43)
            r4 = 236014624(0xe114c20, float:1.7909283E-30)
            r0 = r0 | r4
            int r0 = android.support.v4.media.session.h.k(r0, r3, r2, r7)
            int r2 = r0 << 13
            r0 = r0 ^ r2
            int r2 = r0 >>> 17
            r0 = r0 ^ r2
            r2 = 5
            int r2 = r0 << 5
            r0 = r0 ^ r2
            r1 = r1[r10]
            int[] r1 = (int[]) r1
            r1[r10] = r0
            return
        L_0x1f6c:
            java.lang.Class r0 = java.lang.Class.forName(r5)
            java.lang.Class[] r2 = new java.lang.Class[r10]
            java.lang.reflect.Method r0 = r0.getMethod(r14, r2)
            r2 = 0
            java.lang.Object r0 = r0.invoke(r2, r2)
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x1f93
            boolean r2 = r0 instanceof android.content.ContextWrapper
            if (r2 == 0) goto L_0x1f8f
            r2 = r0
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            if (r2 == 0) goto L_0x1f8d
            goto L_0x1f8f
        L_0x1f8d:
            r0 = 0
            goto L_0x1f93
        L_0x1f8f:
            android.content.Context r0 = r0.getApplicationContext()
        L_0x1f93:
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 != 0) goto L_0x1f9a
            r0 = 0
        L_0x1f9a:
            r1 = r1 ^ r4
            long r1 = (long) r1
            r4 = 4287968449222672384(0x3b81ec9600000000, double:4.744486658166823E-22)
            long r1 = r1 ^ r4
            r4 = 3
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x2070 }
            r8 = 998370966(0x3b81ee96, double:4.93260796E-315)
            java.lang.Long r4 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x2070 }
            r8 = 2
            r5[r8] = r4     // Catch:{ all -> 0x2070 }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x2070 }
            r2 = 1
            r5[r2] = r1     // Catch:{ all -> 0x2070 }
            r5[r10] = r0     // Catch:{ all -> 0x2070 }
            byte[] r0 = $$d     // Catch:{ all -> 0x2070 }
            r1 = 8
            byte r1 = r0[r1]     // Catch:{ all -> 0x2070 }
            int r1 = -r1
            byte r1 = (byte) r1     // Catch:{ all -> 0x2070 }
            r2 = r1 | 184(0xb8, float:2.58E-43)
            short r2 = (short) r2     // Catch:{ all -> 0x2070 }
            r4 = 5
            byte r8 = r0[r4]     // Catch:{ all -> 0x2070 }
            int r4 = -r8
            byte r4 = (byte) r4     // Catch:{ all -> 0x2070 }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r1, r2, r4, r8)     // Catch:{ all -> 0x2070 }
            r1 = r8[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x2070 }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x2070 }
            r2 = 56
            byte r2 = r0[r2]     // Catch:{ all -> 0x2070 }
            byte r2 = (byte) r2     // Catch:{ all -> 0x2070 }
            r4 = 90
            short r4 = (short) r4     // Catch:{ all -> 0x2070 }
            r8 = 11
            byte r0 = r0[r8]     // Catch:{ all -> 0x2070 }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x2070 }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x2070 }
            v(r2, r4, r0, r8)     // Catch:{ all -> 0x2070 }
            r0 = r8[r10]     // Catch:{ all -> 0x2070 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x2070 }
            r2 = 3
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ all -> 0x2070 }
            r4[r10] = r6     // Catch:{ all -> 0x2070 }
            java.lang.Class r2 = java.lang.Long.TYPE     // Catch:{ all -> 0x2070 }
            r6 = 1
            r4[r6] = r2     // Catch:{ all -> 0x2070 }
            r7 = 2
            r4[r7] = r2     // Catch:{ all -> 0x2070 }
            java.lang.reflect.Method r0 = r1.getMethod(r0, r4)     // Catch:{ all -> 0x2070 }
            r1 = 0
            r0.invoke(r1, r5)     // Catch:{ all -> 0x2070 }
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int[] r1 = new int[r6]
            r0[r10] = r1
            int[] r1 = new int[r6]
            r0[r7] = r1
            int[] r2 = new int[r6]
            r4 = 3
            r0[r4] = r2
            r5 = r3[r10]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r4 = r3[r4]
            int[] r4 = (int[]) r4
            r4 = r4[r10]
            r7 = r3[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r10]
            r3 = r3[r6]
            java.lang.String r3 = (java.lang.String) r3
            int[] r2 = (int[]) r2
            r2[r10] = r4
            int[] r1 = (int[]) r1
            r1[r10] = r7
            r0[r6] = r3
            int r1 = java.lang.Thread.activeCount()
            r2 = -151528961(0xfffffffff6f7d9ff, float:-2.5135133E33)
            r2 = r2 | r1
            int r2 = ~r2
            int r2 = r2 * 623
            r3 = -100070336(0xfffffffffa090c40, float:-1.7789828E35)
            int r2 = r2 + r3
            int r3 = ~r1
            r4 = 638671045(0x261158c5, float:5.0427286E-16)
            r3 = r3 | r4
            int r3 = r3 * -623
            int r3 = r3 + r2
            r2 = -432973321(0xffffffffe63159f7, float:-2.093796E23)
            r2 = r2 | r1
            int r2 = ~r2
            r4 = 151528960(0x9082600, float:1.6388272E-33)
            r2 = r2 | r4
            r4 = 920115405(0x36d7d8cd, float:6.4327382E-6)
            r1 = r1 | r4
            int r1 = ~r1
            r1 = r1 | r2
            r2 = 623(0x26f, float:8.73E-43)
            int r1 = android.support.v4.media.session.h.k(r1, r2, r3, r5)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            r2 = 5
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r0 = r0[r10]
            int[] r0 = (int[]) r0
            r0[r10] = r1
            return
        L_0x2070:
            r0 = move-exception
            goto L_0x208e
        L_0x2072:
            r0 = move-exception
            goto L_0x2080
        L_0x2074:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x207a:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x2080:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x2087
            throw r1
        L_0x2087:
            throw r0
        L_0x2088:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x208e:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x2095
            throw r1
        L_0x2095:
            throw r0
        L_0x2096:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x209c:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x20a3
            throw r1
        L_0x20a3:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.f():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0030 A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0032 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized void g() {
        /*
            java.lang.Class<com.facetec.sdk.bu> r0 = com.facetec.sdk.bu.class
            monitor-enter(r0)
            int r1 = f10266r     // Catch:{ all -> 0x001a }
            int r1 = r1 + 123
            int r2 = r1 % 128
            f10261l = r2     // Catch:{ all -> 0x001a }
            int r1 = r1 % 2
            r2 = 0
            if (r1 != 0) goto L_0x0035
            int r1 = f10254d     // Catch:{ all -> 0x001a }
            r3 = 1
            if (r1 != 0) goto L_0x001c
            boolean r4 = f10256f     // Catch:{ all -> 0x001a }
            if (r4 == r3) goto L_0x0024
            goto L_0x001c
        L_0x001a:
            r1 = move-exception
            goto L_0x0038
        L_0x001c:
            boolean r1 = com.facetec.sdk.cp.c((int) r1)     // Catch:{ all -> 0x001a }
            if (r1 == 0) goto L_0x0024
            f10256f = r3     // Catch:{ all -> 0x001a }
        L_0x0024:
            int r1 = f10266r     // Catch:{ all -> 0x001a }
            int r1 = r1 + 25
            int r3 = r1 % 128
            f10261l = r3     // Catch:{ all -> 0x001a }
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x0032
            monitor-exit(r0)
            return
        L_0x0032:
            throw r2     // Catch:{ all -> 0x0033 }
        L_0x0033:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x001a }
        L_0x0035:
            throw r2     // Catch:{ all -> 0x0036 }
        L_0x0036:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x001a }
        L_0x0038:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.g():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v208, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v209, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v43, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v247, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v118, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v180, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v284, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v74, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v185, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v297, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x063e, code lost:
        if ((r2 instanceof android.content.ContextWrapper) != false) goto L_0x0646;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0644, code lost:
        if ((!(r2 instanceof android.content.ContextWrapper)) != true) goto L_0x0646;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x1729  */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x178f  */
    /* JADX WARNING: Removed duplicated region for block: B:304:0x1864  */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x18c5  */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x1980  */
    /* JADX WARNING: Removed duplicated region for block: B:332:0x1ab8  */
    /* JADX WARNING: Removed duplicated region for block: B:401:0x1fc3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void h() {
        /*
            r4 = 6
            java.lang.Class<android.content.Context> r6 = android.content.Context.class
            r10 = 0
            r11 = 5
            r12 = 1
            java.lang.String r13 = ""
            r14 = 48
            int r15 = android.text.TextUtils.lastIndexOf(r13, r14, r10)
            int r15 = -r15
            int r0 = android.text.TextUtils.lastIndexOf(r13, r14, r10)
            int r0 = r0 + 239
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r5 = (byte) r5
            int r19 = r5 + 23
            java.lang.Object[] r5 = new java.lang.Object[r12]
            java.lang.String r17 = "\b￾\u000b\u0001\u000f\f\u0006\u0001ￋ\f\u0010ￋ￰\u0016\u0010\u0011\u0002\n￠\t\f\u0000"
            r20 = 0
            r16 = r15
            r18 = r0
            r21 = r5
            s(r16, r17, r18, r19, r20, r21)
            r0 = r5[r10]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
            r15 = 8
            int r5 = r5 >> r15
            int r5 = r5 + 64
            byte r5 = (byte) r5
            r16 = -2009472983(0xffffffff8839e029, float:-5.593491E-34)
            int r17 = android.view.MotionEvent.axisFromString(r13)
            int r17 = r16 - r17
            int r16 = android.view.ViewConfiguration.getLongPressTimeout()
            int r16 = r16 >> 16
            int r18 = -60 - r16
            int r16 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r16 = r16 >> 24
            int r3 = -120 - r16
            short r3 = (short) r3
            int r16 = android.os.Process.getThreadPriority(r10)
            int r16 = r16 + 20
            int r16 = r16 >> 6
            r19 = -120820035(0xfffffffff8cc6ebd, float:-3.317108E34)
            int r20 = r16 + r19
            java.lang.Object[] r4 = new java.lang.Object[r12]
            r16 = r5
            r19 = r3
            r21 = r4
            q(r16, r17, r18, r19, r20, r21)
            r3 = r4[r10]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            int r4 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r4 = r4 >> 16
            int r4 = 67 - r4
            byte r4 = (byte) r4
            int r5 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r5 = r5 >> 16
            r16 = -2009472968(0xffffffff8839e038, float:-5.593498E-34)
            int r17 = r16 - r5
            int r5 = android.view.MotionEvent.axisFromString(r13)
            int r18 = r5 + -48
            int r5 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r5 = r5 >> 16
            int r5 = r5 + 127
            short r5 = (short) r5
            r16 = -120820039(0xfffffffff8cc6eb9, float:-3.3171071E34)
            int r19 = android.text.TextUtils.indexOf(r13, r13, r10)
            int r20 = r16 - r19
            java.lang.Object[] r1 = new java.lang.Object[r12]
            r16 = r4
            r19 = r5
            r21 = r1
            q(r16, r17, r18, r19, r20, r21)
            r1 = r1[r10]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            int r4 = android.text.TextUtils.getOffsetAfter(r13, r10)
            int r16 = 16 - r4
            int r4 = android.view.View.getDefaultSize(r10, r10)
            int r4 = 245 - r4
            int r5 = android.view.ViewConfiguration.getTapTimeout()
            int r5 = r5 >> 16
            int r19 = 18 - r5
            java.lang.Object[] r5 = new java.lang.Object[r12]
            java.lang.String r17 = "\b\b￻\u0004\nￗ\u0006\u0006\u0002￿￹￷\n￿\u0005\u0004￹\u000b"
            r20 = 0
            r18 = r4
            r21 = r5
            s(r16, r17, r18, r19, r20, r21)
            r4 = r5[r10]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            r5 = 477707906(0x1c793e82, float:8.246798E-22)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x011a
            int r5 = android.graphics.Color.red(r10)
            int r22 = r5 + 24
            int r5 = android.view.View.MeasureSpec.getSize(r10)
            char r5 = (char) r5
            int r14 = android.graphics.Color.red(r10)
            int r14 = 1202 - r14
            byte r2 = (byte) r10
            int r15 = r2 + -1
            byte r15 = (byte) r15
            int r9 = r15 + 1
            byte r9 = (byte) r9
            java.lang.Object[] r7 = new java.lang.Object[r12]
            u(r2, r15, r9, r7)
            r2 = r7[r10]
            r27 = r2
            java.lang.String r27 = (java.lang.String) r27
            r28 = 0
            r25 = -857572692(0xffffffffcce27aac, float:-1.1874032E8)
            r26 = 0
            r23 = r5
            r24 = r14
            java.lang.Object r5 = com.facetec.sdk.jf.c(r22, r23, r24, r25, r26, r27, r28)
        L_0x011a:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r2 = 0
            long r14 = r5.getLong(r2)
            r22 = -1
            r24 = 0
            int r26 = (r14 > r22 ? 1 : (r14 == r22 ? 0 : -1))
            if (r26 == 0) goto L_0x0201
            r26 = 1984(0x7c0, double:9.8E-321)
            long r14 = r14 + r26
            java.lang.Class r5 = java.lang.Class.forName(r0)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r3, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r5 = r5.invoke(r2, r9)
            java.lang.Long r5 = (java.lang.Long) r5
            long r28 = r5.longValue()
            int r5 = (r14 > r28 ? 1 : (r14 == r28 ? 0 : -1))
            if (r5 < 0) goto L_0x0201
            r5 = 481401990(0x1cb19c86, float:1.1753338E-21)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x018b
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r31 = -869607256(0xffffffffcc2ad8a8, float:-4.4786336E7)
            r32 = 0
            int r5 = (r14 > r24 ? 1 : (r14 == r24 ? 0 : -1))
            int r28 = r5 + 23
            int r5 = android.os.Process.myPid()
            int r5 = r5 >> 22
            char r5 = (char) r5
            long r14 = android.os.SystemClock.elapsedRealtimeNanos()
            int r9 = (r14 > r24 ? 1 : (r14 == r24 ? 0 : -1))
            int r9 = 1203 - r9
            byte[] r14 = $$a
            int r14 = r14.length
            byte r14 = (byte) r14
            int r15 = r14 + -5
            byte r15 = (byte) r15
            int r7 = r15 + 1
            byte r7 = (byte) r7
            java.lang.Object[] r8 = new java.lang.Object[r12]
            u(r14, r15, r7, r8)
            r7 = r8[r10]
            r33 = r7
            java.lang.String r33 = (java.lang.String) r33
            r34 = 0
            r29 = r5
            r30 = r9
            java.lang.Object r5 = com.facetec.sdk.jf.c(r28, r29, r30, r31, r32, r33, r34)
        L_0x018b:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            java.lang.Object r5 = r5.get(r2)
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            java.lang.Object[] r7 = new java.lang.Object[r11]
            int[] r8 = new int[r12]
            r7[r10] = r8
            int[] r9 = new int[r12]
            r7[r12] = r9
            int[] r14 = new int[r12]
            r15 = 2
            r7[r15] = r14
            r14 = r5[r10]
            int[] r14 = (int[]) r14
            r14 = r14[r10]
            r15 = r5[r12]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r20 = 4
            r28 = r5[r20]
            java.lang.String r28 = (java.lang.String) r28
            r19 = 3
            r5 = r5[r19]
            java.lang.String r5 = (java.lang.String) r5
            int[] r8 = (int[]) r8
            r8[r10] = r14
            int[] r9 = (int[]) r9
            r9[r10] = r15
            r7[r20] = r28
            r7[r19] = r5
            int r5 = android.os.Process.myUid()
            int r8 = ~r5
            r9 = 1073716735(0x3fff9dff, float:1.9970092)
            r8 = r8 | r9
            int r8 = ~r8
            int r8 = r8 * -116
            r9 = -860808991(0xffffffffccb118e1, float:-9.2849928E7)
            int r8 = r8 + r9
            r9 = 935040423(0x37bb95a7, float:2.2361824E-5)
            r9 = r9 | r5
            int r9 = r9 * 116
            int r9 = r9 + r8
            r8 = -155523583(0xfffffffff6bae601, float:-1.8953755E33)
            r5 = r5 | r8
            int r5 = ~r5
            r8 = 16847270(0x10111a6, float:2.370622E-38)
            r5 = r5 | r8
            r8 = 116(0x74, float:1.63E-43)
            r14 = -51679(0xffffffffffff3621, float:NaN)
            int r5 = android.support.v4.media.session.h.k(r5, r8, r9, r14)
            int r8 = r5 << 13
            r5 = r5 ^ r8
            int r8 = r5 >>> 17
            r5 = r5 ^ r8
            int r8 = r5 << 5
            r5 = r5 ^ r8
            r8 = 2
            r9 = r7[r8]
            int[] r9 = (int[]) r9
            r9[r10] = r5
            goto L_0x0354
        L_0x0201:
            java.lang.Class r5 = java.lang.Class.forName(r1)
            java.lang.Class[] r7 = new java.lang.Class[r10]
            java.lang.reflect.Method r5 = r5.getMethod(r4, r7)
            java.lang.Object r5 = r5.invoke(r2, r2)
            android.content.Context r5 = (android.content.Context) r5
            if (r5 == 0) goto L_0x022a
            boolean r7 = r5 instanceof android.content.ContextWrapper
            if (r7 == 0) goto L_0x022c
            int r7 = f10261l
            int r7 = r7 + 77
            int r7 = r7 % 128
            f10266r = r7
            r7 = r5
            android.content.ContextWrapper r7 = (android.content.ContextWrapper) r7
            android.content.Context r7 = r7.getBaseContext()
            if (r7 == 0) goto L_0x0229
            goto L_0x022c
        L_0x0229:
            r5 = r2
        L_0x022a:
            r7 = 4
            goto L_0x0231
        L_0x022c:
            android.content.Context r5 = r5.getApplicationContext()
            goto L_0x022a
        L_0x0231:
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x1fc1 }
            r7 = -51679(0xffffffffffff3621, float:NaN)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x1fc1 }
            r9 = 3
            r8[r9] = r7     // Catch:{ all -> 0x1fc1 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x1fc1 }
            r9 = 2
            r8[r9] = r7     // Catch:{ all -> 0x1fc1 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x1fc1 }
            r8[r12] = r7     // Catch:{ all -> 0x1fc1 }
            r8[r10] = r5     // Catch:{ all -> 0x1fc1 }
            byte[] r7 = $$d     // Catch:{ all -> 0x1fc1 }
            r9 = 8
            byte r14 = r7[r9]     // Catch:{ all -> 0x1fc1 }
            int r9 = -r14
            byte r9 = (byte) r9     // Catch:{ all -> 0x1fc1 }
            r14 = r9 | 201(0xc9, float:2.82E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x1fc1 }
            r15 = r14 & 7
            byte r15 = (byte) r15     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r11 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fc1 }
            v(r9, r14, r15, r11)     // Catch:{ all -> 0x1fc1 }
            r9 = r11[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x1fc1 }
            r11 = 56
            byte r14 = r7[r11]     // Catch:{ all -> 0x1fc1 }
            int r14 = r14 - r12
            byte r11 = (byte) r14     // Catch:{ all -> 0x1fc1 }
            r14 = 111(0x6f, float:1.56E-43)
            byte r15 = r7[r14]     // Catch:{ all -> 0x1fc1 }
            int r14 = -r15
            short r14 = (short) r14     // Catch:{ all -> 0x1fc1 }
            r15 = 11
            byte r7 = r7[r15]     // Catch:{ all -> 0x1fc1 }
            int r7 = -r7
            byte r7 = (byte) r7     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fc1 }
            v(r11, r14, r7, r15)     // Catch:{ all -> 0x1fc1 }
            r7 = r15[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x1fc1 }
            r11 = 4
            java.lang.Class[] r14 = new java.lang.Class[r11]     // Catch:{ all -> 0x1fc1 }
            r14[r10] = r6     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x1fc1 }
            r14[r12] = r11     // Catch:{ all -> 0x1fc1 }
            r15 = 2
            r14[r15] = r11     // Catch:{ all -> 0x1fc1 }
            r15 = 3
            r14[r15] = r11     // Catch:{ all -> 0x1fc1 }
            java.lang.reflect.Method r7 = r9.getMethod(r7, r14)     // Catch:{ all -> 0x1fc1 }
            java.lang.Object r7 = r7.invoke(r2, r8)     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch:{ all -> 0x1fc1 }
            if (r5 == 0) goto L_0x0354
            r5 = 481401990(0x1cb19c86, float:1.1753338E-21)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x02e6
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r5 = r5 >> 16
            int r35 = r5 + 24
            r5 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r13, r5, r10, r10)
            r5 = -1
            int r8 = -1 - r8
            char r5 = (char) r8
            r8 = 0
            float r9 = android.graphics.PointF.length(r8, r8)
            r38 = -869607256(0xffffffffcc2ad8a8, float:-4.4786336E7)
            r39 = 0
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            int r8 = r9 + 1202
            byte[] r9 = $$a
            int r9 = r9.length
            byte r9 = (byte) r9
            r11 = 5
            int r14 = r9 + -5
            byte r11 = (byte) r14
            int r14 = r11 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r9, r11, r14, r15)
            r9 = r15[r10]
            r40 = r9
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r5
            r37 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x02e6:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r5.set(r2, r7)
            java.lang.Class r5 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x034e }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x034e }
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r3, r8)     // Catch:{ Exception -> 0x034e }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x034e }
            java.lang.Object r5 = r5.invoke(r2, r8)     // Catch:{ Exception -> 0x034e }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ Exception -> 0x034e }
            long r8 = r5.longValue()     // Catch:{ Exception -> 0x034e }
            java.lang.Long r5 = java.lang.Long.valueOf(r8)
            r8 = 477707906(0x1c793e82, float:8.246798E-22)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)
            if (r8 != 0) goto L_0x0347
            int r8 = android.view.ViewConfiguration.getTapTimeout()
            int r8 = r8 >> 16
            int r35 = r8 + 24
            float r8 = android.media.AudioTrack.getMinVolume()
            r38 = -857572692(0xffffffffcce27aac, float:-1.1874032E8)
            r39 = 0
            r9 = 0
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            char r8 = (char) r8
            long r14 = android.widget.ExpandableListView.getPackedPositionForGroup(r10)
            int r9 = (r14 > r24 ? 1 : (r14 == r24 ? 0 : -1))
            int r9 = r9 + 1202
            byte r11 = (byte) r10
            int r14 = r11 + -1
            byte r14 = (byte) r14
            int r15 = r14 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r2 = new java.lang.Object[r12]
            u(r11, r14, r15, r2)
            r2 = r2[r10]
            r40 = r2
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r8
            r37 = r9
            java.lang.Object r8 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0347:
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
            r2 = 0
            r8.set(r2, r5)
            goto L_0x0354
        L_0x034e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x0354:
            r2 = r7[r12]
            int[] r2 = (int[]) r2
            r2 = r2[r10]
            r5 = r7[r10]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            if (r5 != r2) goto L_0x03e7
            r8 = 5
            java.lang.Object[] r2 = new java.lang.Object[r8]
            int[] r5 = new int[r12]
            r2[r10] = r5
            int[] r8 = new int[r12]
            r2[r12] = r8
            int[] r9 = new int[r12]
            r11 = 2
            r2[r11] = r9
            r9 = r7[r11]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            r11 = r7[r10]
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            r14 = r7[r12]
            int[] r14 = (int[]) r14
            r14 = r14[r10]
            r15 = 4
            r20 = r7[r15]
            java.lang.String r20 = (java.lang.String) r20
            r19 = 3
            r7 = r7[r19]
            java.lang.String r7 = (java.lang.String) r7
            int[] r5 = (int[]) r5
            r5[r10] = r11
            int[] r8 = (int[]) r8
            r8[r10] = r14
            r2[r15] = r20
            r2[r19] = r7
            int r5 = android.support.v4.media.session.h.h()
            int r7 = ~r5
            r8 = -33837073(0xfffffffffdfbafef, float:-4.1818716E37)
            r8 = r8 | r7
            int r8 = ~r8
            r11 = -1011876358(0xffffffffc3affdfa, float:-351.9842)
            r11 = r11 | r5
            int r11 = ~r11
            r8 = r8 | r11
            r11 = -11013505(0xffffffffff57f27f, float:-2.8704313E38)
            r11 = r11 | r5
            int r11 = ~r11
            r8 = r8 | r11
            r11 = 765(0x2fd, float:1.072E-42)
            int r8 = r8 * 765
            r11 = -1074100525(0xffffffffbffa86d3, float:-1.9572395)
            int r8 = r8 + r11
            r11 = -1045713430(0xffffffffc1abadea, float:-21.459919)
            r14 = r11 | r7
            int r14 = ~r14
            r15 = 33837072(0x2045010, float:9.720805E-38)
            r14 = r14 | r15
            int r14 = r14 * 1530
            int r14 = r14 + r8
            r5 = r5 | r11
            int r5 = ~r5
            r8 = -11013505(0xffffffffff57f27f, float:-2.8704313E38)
            r7 = r7 | r8
            int r7 = ~r7
            r5 = r5 | r7
            r7 = 765(0x2fd, float:1.072E-42)
            int r5 = android.support.v4.media.session.h.k(r5, r7, r14, r9)
            int r7 = r5 << 13
            r5 = r5 ^ r7
            int r7 = r5 >>> 17
            r5 = r5 ^ r7
            r7 = 5
            int r8 = r5 << 5
            r5 = r5 ^ r8
            r7 = 2
            r2 = r2[r7]
            int[] r2 = (int[]) r2
            r2[r10] = r5
            goto L_0x04e5
        L_0x03e7:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r9 = 4
            r11 = r7[r9]
            java.lang.String r11 = (java.lang.String) r11
            r8.add(r11)
            r9 = 3
            r11 = r7[r9]
            java.lang.String r11 = (java.lang.String) r11
            r8.add(r11)
            r2 = r2 ^ r5
            long r8 = (long) r2
            r14 = -8259746182117457920(0x8d5f7c9c00000000, double:-2.8821158880578883E-244)
            long r8 = r8 ^ r14
            r2 = 2
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x1fb9 }
            r14 = -1923121988(0xffffffff8d5f7cbc, double:NaN)
            java.lang.Long r2 = java.lang.Long.valueOf(r14)     // Catch:{ all -> 0x1fb9 }
            r5[r12] = r2     // Catch:{ all -> 0x1fb9 }
            java.lang.Long r2 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x1fb9 }
            r5[r10] = r2     // Catch:{ all -> 0x1fb9 }
            byte[] r2 = $$d     // Catch:{ all -> 0x1fb9 }
            r8 = 8
            byte r9 = r2[r8]     // Catch:{ all -> 0x1fb9 }
            int r8 = -r9
            byte r8 = (byte) r8     // Catch:{ all -> 0x1fb9 }
            r9 = r8 | 220(0xdc, float:3.08E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x1fb9 }
            r11 = 284(0x11c, float:3.98E-43)
            byte r14 = r2[r11]     // Catch:{ all -> 0x1fb9 }
            int r11 = -r14
            byte r11 = (byte) r11     // Catch:{ all -> 0x1fb9 }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r8, r9, r11, r14)     // Catch:{ all -> 0x1fb9 }
            r8 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x1fb9 }
            r9 = 284(0x11c, float:3.98E-43)
            byte r11 = r2[r9]     // Catch:{ all -> 0x1fb9 }
            int r9 = -r11
            byte r9 = (byte) r9     // Catch:{ all -> 0x1fb9 }
            r11 = 52
            short r11 = (short) r11     // Catch:{ all -> 0x1fb9 }
            r14 = 11
            byte r2 = r2[r14]     // Catch:{ all -> 0x1fb9 }
            int r2 = -r2
            byte r2 = (byte) r2     // Catch:{ all -> 0x1fb9 }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r9, r11, r2, r14)     // Catch:{ all -> 0x1fb9 }
            r2 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1fb9 }
            r9 = 2
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r9 = java.lang.Long.TYPE     // Catch:{ all -> 0x1fb9 }
            r11[r10] = r9     // Catch:{ all -> 0x1fb9 }
            r11[r12] = r9     // Catch:{ all -> 0x1fb9 }
            java.lang.reflect.Method r2 = r8.getMethod(r2, r11)     // Catch:{ all -> 0x1fb9 }
            r8 = 0
            r2.invoke(r8, r5)     // Catch:{ all -> 0x1fb9 }
            r2 = 5
            java.lang.Object[] r5 = new java.lang.Object[r2]
            int[] r2 = new int[r12]
            r5[r10] = r2
            int[] r8 = new int[r12]
            r5[r12] = r8
            int[] r9 = new int[r12]
            r11 = 2
            r5[r11] = r9
            r9 = r7[r11]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            r11 = r7[r10]
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            r14 = r7[r12]
            int[] r14 = (int[]) r14
            r14 = r14[r10]
            r15 = 4
            r20 = r7[r15]
            java.lang.String r20 = (java.lang.String) r20
            r19 = 3
            r7 = r7[r19]
            java.lang.String r7 = (java.lang.String) r7
            int[] r2 = (int[]) r2
            r2[r10] = r11
            int[] r8 = (int[]) r8
            r8[r10] = r14
            r5[r15] = r20
            r5[r19] = r7
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r7 = r2.totalMemory()
            int r2 = (int) r7
            int r7 = ~r2
            r8 = -67194931(0xfffffffffbfeafcd, float:-2.6448181E36)
            r8 = r8 | r7
            int r8 = ~r8
            r11 = -820905538(0xffffffffcf11f9be, float:-2.44906342E9)
            r11 = r11 | r2
            int r11 = ~r11
            r8 = r8 | r11
            r11 = -135268609(0xfffffffff7eff6ff, float:-9.73413E33)
            r11 = r11 | r2
            int r11 = ~r11
            r8 = r8 | r11
            r11 = 765(0x2fd, float:1.072E-42)
            int r8 = r8 * 765
            r11 = -759268883(0xffffffffd2be79ed, float:-4.09044681E11)
            int r8 = r8 + r11
            r11 = -888100468(0xffffffffcb10a98c, float:-9480588.0)
            r14 = r11 | r7
            int r14 = ~r14
            r15 = 67194930(0x4015032, float:1.5200701E-36)
            r14 = r14 | r15
            int r14 = r14 * 1530
            int r14 = r14 + r8
            r2 = r2 | r11
            int r2 = ~r2
            r8 = -135268609(0xfffffffff7eff6ff, float:-9.73413E33)
            r7 = r7 | r8
            int r7 = ~r7
            r2 = r2 | r7
            r7 = 765(0x2fd, float:1.072E-42)
            int r2 = android.support.v4.media.session.h.k(r2, r7, r14, r9)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r7 = 2
            r5 = r5[r7]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x04e5:
            r2 = -1156629318(0xffffffffbb0f3cba, float:-0.0021856264)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x0526
            int r2 = android.view.View.getDefaultSize(r10, r10)
            int r35 = 24 - r2
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r2 >> 24
            char r2 = (char) r2
            int r5 = android.view.KeyEvent.getMaxKeyCode()
            int r5 = r5 >> 16
            int r5 = r5 + 522
            r7 = 2
            byte r8 = (byte) r7
            r7 = 3
            int r9 = r8 + -3
            byte r7 = (byte) r9
            int r9 = r7 + 1
            byte r9 = (byte) r9
            java.lang.Object[] r11 = new java.lang.Object[r12]
            u(r8, r7, r9, r11)
            r7 = r11[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = 1804892308(0x6b947894, float:3.5898087E26)
            r39 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0526:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            long r7 = r2.getLong(r5)
            int r2 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r2 == 0) goto L_0x0619
            r14 = 1977(0x7b9, double:9.77E-321)
            long r7 = r7 + r14
            java.lang.Class r2 = java.lang.Class.forName(r0)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r2 = r2.invoke(r5, r9)
            java.lang.Long r2 = (java.lang.Long) r2
            long r14 = r2.longValue()
            int r2 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r2 < 0) goto L_0x0619
            r2 = -1158476360(0xffffffffbaf30db8, float:-0.0018543517)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x0591
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r2 = (byte) r2
            r5 = 25
            int r35 = r2 + 25
            int r2 = android.view.ViewConfiguration.getTapTimeout()
            int r2 = r2 >> 16
            char r2 = (char) r2
            float r5 = android.util.TypedValue.complexToFloat(r10)
            r38 = 1785219478(0x6a684996, float:7.0204572E25)
            r39 = 0
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r5 = 522 - r5
            byte r7 = (byte) r10
            int r8 = r7 + -1
            byte r8 = (byte) r8
            int r9 = r8 + 1
            byte r9 = (byte) r9
            java.lang.Object[] r11 = new java.lang.Object[r12]
            u(r7, r8, r9, r11)
            r7 = r11[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0591:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            java.lang.Object r2 = r2.get(r5)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r5 = 4
            java.lang.Object[] r7 = new java.lang.Object[r5]
            int[] r5 = new int[r12]
            r7[r10] = r5
            int[] r5 = new int[r12]
            r8 = 2
            r7[r8] = r5
            int[] r9 = new int[r12]
            r11 = 3
            r7[r11] = r9
            r14 = r2[r11]
            int[] r14 = (int[]) r14
            r11 = r14[r10]
            r14 = r2[r8]
            int[] r14 = (int[]) r14
            r8 = r14[r10]
            r2 = r2[r12]
            java.lang.String r2 = (java.lang.String) r2
            int[] r9 = (int[]) r9
            r9[r10] = r11
            int[] r5 = (int[]) r5
            r5[r10] = r8
            r7[r12] = r2
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            int r2 = r2.getPriority()
            int r5 = ~r2
            r8 = -660324189(0xffffffffd8a440a3, float:-1.44478016E15)
            r8 = r8 | r5
            int r8 = ~r8
            r9 = 558546776(0x214abf58, float:6.8693503E-19)
            r8 = r8 | r9
            r9 = -692764538(0xffffffffd6b54086, float:-9.9644365E13)
            r11 = r9 | r5
            int r11 = ~r11
            r8 = r8 | r11
            r11 = 794541949(0x2f5bbf7d, float:1.9985964E-10)
            r11 = r11 | r2
            int r11 = ~r11
            r8 = r8 | r11
            int r8 = r8 * -84
            r11 = -951575367(0xffffffffc7481cb9, float:-51228.723)
            int r8 = r8 + r11
            r2 = r2 | r9
            int r2 = ~r2
            r9 = 660324188(0x275bbf5c, float:3.0496091E-15)
            r2 = r2 | r9
            r9 = 692764537(0x294abf79, float:4.5019086E-14)
            r5 = r5 | r9
            int r5 = ~r5
            r2 = r2 | r5
            int r2 = r2 * -84
            int r2 = r2 + r8
            r8 = -794541950(0xffffffffd0a44082, float:-2.20455281E10)
            r5 = r5 | r8
            r8 = 84
            r9 = 1074331856(0x400900d0, float:2.1406746)
            int r2 = android.support.v4.media.session.h.k(r5, r8, r2, r9)
            int r5 = r2 << 13
            r2 = r2 ^ r5
            int r5 = r2 >>> 17
            r2 = r2 ^ r5
            r5 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r7[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x0616:
            r2 = 2
            goto L_0x0774
        L_0x0619:
            java.lang.Class r2 = java.lang.Class.forName(r1)
            java.lang.Class[] r5 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)
            r5 = 0
            java.lang.Object r2 = r2.invoke(r5, r5)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x0651
            int r5 = f10266r
            int r5 = r5 + 47
            int r7 = r5 % 128
            f10261l = r7
            r7 = 2
            int r5 = r5 % r7
            if (r5 == 0) goto L_0x0641
            boolean r5 = r2 instanceof android.content.ContextWrapper
            r7 = 25
            int r8 = r7 / 0
            if (r5 == 0) goto L_0x0653
            goto L_0x0646
        L_0x0641:
            boolean r5 = r2 instanceof android.content.ContextWrapper
            r5 = r5 ^ r12
            if (r5 == r12) goto L_0x0653
        L_0x0646:
            r5 = r2
            android.content.ContextWrapper r5 = (android.content.ContextWrapper) r5
            android.content.Context r5 = r5.getBaseContext()
            if (r5 == 0) goto L_0x0650
            goto L_0x0653
        L_0x0650:
            r2 = 0
        L_0x0651:
            r5 = 4
            goto L_0x0658
        L_0x0653:
            android.content.Context r2 = r2.getApplicationContext()
            goto L_0x0651
        L_0x0658:
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x1fc1 }
            r5 = 1074331856(0x400900d0, float:2.1406746)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x1fc1 }
            r8 = 3
            r7[r8] = r5     // Catch:{ all -> 0x1fc1 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x1fc1 }
            r8 = 2
            r7[r8] = r5     // Catch:{ all -> 0x1fc1 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x1fc1 }
            r7[r12] = r5     // Catch:{ all -> 0x1fc1 }
            r7[r10] = r2     // Catch:{ all -> 0x1fc1 }
            byte[] r5 = $$d     // Catch:{ all -> 0x1fc1 }
            r8 = 8
            byte r9 = r5[r8]     // Catch:{ all -> 0x1fc1 }
            int r8 = -r9
            byte r8 = (byte) r8     // Catch:{ all -> 0x1fc1 }
            r11 = r8 | 241(0xf1, float:3.38E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x1fc1 }
            int r9 = -r9
            byte r9 = (byte) r9     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fc1 }
            v(r8, r11, r9, r14)     // Catch:{ all -> 0x1fc1 }
            r8 = r14[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x1fc1 }
            r9 = 284(0x11c, float:3.98E-43)
            byte r11 = r5[r9]     // Catch:{ all -> 0x1fc1 }
            int r11 = r11 + r12
            byte r9 = (byte) r11     // Catch:{ all -> 0x1fc1 }
            r11 = r9 | 263(0x107, float:3.69E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x1fc1 }
            r14 = 11
            byte r5 = r5[r14]     // Catch:{ all -> 0x1fc1 }
            int r5 = -r5
            byte r5 = (byte) r5     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fc1 }
            v(r9, r11, r5, r14)     // Catch:{ all -> 0x1fc1 }
            r5 = r14[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1fc1 }
            r9 = 4
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x1fc1 }
            r11[r10] = r6     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x1fc1 }
            r11[r12] = r9     // Catch:{ all -> 0x1fc1 }
            r14 = 2
            r11[r14] = r9     // Catch:{ all -> 0x1fc1 }
            r14 = 3
            r11[r14] = r9     // Catch:{ all -> 0x1fc1 }
            java.lang.reflect.Method r5 = r8.getMethod(r5, r11)     // Catch:{ all -> 0x1fc1 }
            r8 = 0
            java.lang.Object r5 = r5.invoke(r8, r7)     // Catch:{ all -> 0x1fc1 }
            r7 = r5
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch:{ all -> 0x1fc1 }
            if (r2 == 0) goto L_0x0616
            r2 = -1158476360(0xffffffffbaf30db8, float:-0.0018543517)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x0705
            int r2 = android.os.Process.myTid()
            int r2 = r2 >> 22
            int r35 = r2 + 24
            long r8 = android.os.Process.getElapsedCpuTime()
            r38 = 1785219478(0x6a684996, float:7.0204572E25)
            r39 = 0
            int r2 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            r5 = -1
            int r2 = r2 + r5
            char r2 = (char) r2
            int r5 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r5 = r5 >> 16
            int r5 = r5 + 522
            byte r8 = (byte) r10
            int r9 = r8 + -1
            byte r9 = (byte) r9
            int r11 = r9 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r14 = new java.lang.Object[r12]
            u(r8, r9, r11, r14)
            r8 = r14[r10]
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0705:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            r2.set(r5, r7)
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x076e }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x076e }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r8)     // Catch:{ Exception -> 0x076e }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x076e }
            java.lang.Object r2 = r2.invoke(r5, r8)     // Catch:{ Exception -> 0x076e }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x076e }
            long r8 = r2.longValue()     // Catch:{ Exception -> 0x076e }
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r5 = -1156629318(0xffffffffbb0f3cba, float:-0.0021856264)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x0766
            int r5 = android.view.KeyEvent.keyCodeFromString(r13)
            int r35 = r5 + 24
            int r5 = android.graphics.Color.blue(r10)
            char r5 = (char) r5
            int r8 = android.os.Process.getThreadPriority(r10)
            int r8 = r8 + 20
            r9 = 6
            int r8 = r8 >> r9
            int r8 = r8 + 522
            r9 = 2
            byte r11 = (byte) r9
            r9 = 3
            int r14 = r11 + -3
            byte r9 = (byte) r14
            int r14 = r9 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r11, r9, r14, r15)
            r9 = r15[r10]
            r40 = r9
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = 1804892308(0x6b947894, float:3.5898087E26)
            r39 = 0
            r36 = r5
            r37 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0766:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r8 = 0
            r5.set(r8, r2)
            goto L_0x0616
        L_0x076e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x0774:
            r5 = r7[r2]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r8 = 3
            r9 = r7[r8]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            if (r9 != r5) goto L_0x07f0
            r11 = 4
            java.lang.Object[] r5 = new java.lang.Object[r11]
            int[] r9 = new int[r12]
            r5[r10] = r9
            int[] r9 = new int[r12]
            r5[r2] = r9
            int[] r11 = new int[r12]
            r5[r8] = r11
            r14 = r7[r10]
            int[] r14 = (int[]) r14
            r14 = r14[r10]
            r15 = r7[r8]
            int[] r15 = (int[]) r15
            r8 = r15[r10]
            r15 = r7[r2]
            int[] r15 = (int[]) r15
            r2 = r15[r10]
            r7 = r7[r12]
            java.lang.String r7 = (java.lang.String) r7
            int[] r11 = (int[]) r11
            r11[r10] = r8
            int[] r9 = (int[]) r9
            r9[r10] = r2
            r5[r12] = r7
            long r7 = android.os.SystemClock.uptimeMillis()
            int r2 = (int) r7
            r7 = 718456001(0x2ad2c4c1, float:3.744002E-13)
            r7 = r7 | r2
            int r7 = ~r7
            r8 = -802422486(0xffffffffd02c012a, float:-1.15430298E10)
            r7 = r7 | r8
            r8 = 634632724(0x25d3ba14, float:3.6728757E-16)
            r8 = r8 | r2
            int r8 = ~r8
            r7 = r7 | r8
            int r7 = r7 * -744
            r8 = -322575411(0xffffffffecc5e3cd, float:-1.9138732E27)
            int r7 = r7 + r8
            int r8 = ~r2
            r9 = 550666240(0x20d28000, float:3.5660087E-19)
            r8 = r8 | r9
            int r8 = r8 * 744
            int r8 = r8 + r7
            r7 = 744(0x2e8, float:1.043E-42)
            r9 = 802422485(0x2fd3fed5, float:3.8561745E-10)
            r2 = r2 | r9
            int r2 = android.support.v4.media.session.h.k(r2, r7, r8, r14)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r5[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
            goto L_0x090a
        L_0x07f0:
            java.lang.Class r2 = java.lang.Class.forName(r1)
            java.lang.Class[] r8 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r4, r8)
            r8 = 0
            java.lang.Object r2 = r2.invoke(r8, r8)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x082a
            boolean r8 = r2 instanceof android.content.ContextWrapper
            if (r8 == 0) goto L_0x0826
            int r8 = f10266r
            int r8 = r8 + 67
            int r11 = r8 % 128
            f10261l = r11
            r11 = 2
            int r8 = r8 % r11
            if (r8 != 0) goto L_0x081f
            r8 = r2
            android.content.ContextWrapper r8 = (android.content.ContextWrapper) r8
            android.content.Context r8 = r8.getBaseContext()
            if (r8 == 0) goto L_0x081d
            goto L_0x0826
        L_0x081d:
            r2 = 0
            goto L_0x082a
        L_0x081f:
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            r2.getBaseContext()
            r0 = 0
            throw r0
        L_0x0826:
            android.content.Context r2 = r2.getApplicationContext()
        L_0x082a:
            android.os.Looper r8 = android.os.Looper.myLooper()
            if (r8 != 0) goto L_0x0839
            int r2 = f10261l
            int r2 = r2 + 109
            int r2 = r2 % 128
            f10266r = r2
            r2 = 0
        L_0x0839:
            r5 = r5 ^ r9
            long r8 = (long) r5
            r14 = -5593075608792858624(0xb261675e00000000, double:-5.164336054826849E-66)
            long r8 = r8 ^ r14
            r5 = 3
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x1fb9 }
            r14 = -1302239398(0xffffffffb261675a, double:NaN)
            java.lang.Long r5 = java.lang.Long.valueOf(r14)     // Catch:{ all -> 0x1fb9 }
            r14 = 2
            r11[r14] = r5     // Catch:{ all -> 0x1fb9 }
            java.lang.Long r5 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x1fb9 }
            r11[r12] = r5     // Catch:{ all -> 0x1fb9 }
            r11[r10] = r2     // Catch:{ all -> 0x1fb9 }
            byte[] r2 = $$d     // Catch:{ all -> 0x1fb9 }
            r5 = 8
            byte r8 = r2[r5]     // Catch:{ all -> 0x1fb9 }
            int r5 = -r8
            byte r5 = (byte) r5     // Catch:{ all -> 0x1fb9 }
            r8 = 184(0xb8, float:2.58E-43)
            r9 = r5 | 184(0xb8, float:2.58E-43)
            short r8 = (short) r9     // Catch:{ all -> 0x1fb9 }
            r9 = 5
            byte r14 = r2[r9]     // Catch:{ all -> 0x1fb9 }
            int r9 = -r14
            byte r9 = (byte) r9     // Catch:{ all -> 0x1fb9 }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r5, r8, r9, r14)     // Catch:{ all -> 0x1fb9 }
            r5 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x1fb9 }
            r8 = 56
            byte r9 = r2[r8]     // Catch:{ all -> 0x1fb9 }
            byte r8 = (byte) r9     // Catch:{ all -> 0x1fb9 }
            r9 = 90
            short r9 = (short) r9     // Catch:{ all -> 0x1fb9 }
            r14 = 11
            byte r2 = r2[r14]     // Catch:{ all -> 0x1fb9 }
            int r2 = -r2
            byte r2 = (byte) r2     // Catch:{ all -> 0x1fb9 }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r8, r9, r2, r14)     // Catch:{ all -> 0x1fb9 }
            r2 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1fb9 }
            r8 = 3
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x1fb9 }
            r9[r10] = r6     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r8 = java.lang.Long.TYPE     // Catch:{ all -> 0x1fb9 }
            r9[r12] = r8     // Catch:{ all -> 0x1fb9 }
            r14 = 2
            r9[r14] = r8     // Catch:{ all -> 0x1fb9 }
            java.lang.reflect.Method r2 = r5.getMethod(r2, r9)     // Catch:{ all -> 0x1fb9 }
            r5 = 0
            r2.invoke(r5, r11)     // Catch:{ all -> 0x1fb9 }
            r2 = 4
            java.lang.Object[] r5 = new java.lang.Object[r2]
            int[] r2 = new int[r12]
            r5[r10] = r2
            int[] r2 = new int[r12]
            r5[r14] = r2
            int[] r8 = new int[r12]
            r9 = 3
            r5[r9] = r8
            r11 = r7[r10]
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            r15 = r7[r9]
            int[] r15 = (int[]) r15
            r9 = r15[r10]
            r15 = r7[r14]
            int[] r15 = (int[]) r15
            r14 = r15[r10]
            r7 = r7[r12]
            java.lang.String r7 = (java.lang.String) r7
            int[] r8 = (int[]) r8
            r8[r10] = r9
            int[] r2 = (int[]) r2
            r2[r10] = r14
            r5[r12] = r7
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            int r2 = r2.getPriority()
            r7 = -701515543(0xffffffffd62fb8e9, float:-4.8302179E13)
            int r8 = ~r2
            r7 = r7 | r8
            int r7 = ~r7
            r8 = 101068969(0x60630a9, float:2.523835E-35)
            r8 = r8 | r7
            r9 = 701515542(0x29d04716, float:9.249387E-14)
            r9 = r9 | r2
            int r9 = ~r9
            r8 = r8 | r9
            int r8 = r8 * -338
            r9 = 1154661879(0x44d2bdf7, float:1685.9364)
            int r8 = r8 + r9
            r9 = 802584511(0x2fd677bf, float:3.9011458E-10)
            r2 = r2 | r9
            int r2 = ~r2
            r2 = r2 | r7
            r7 = 338(0x152, float:4.74E-43)
            int r2 = android.support.v4.media.session.h.k(r2, r7, r8, r11)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r5[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x090a:
            r2 = -1151088192(0xffffffffbb63c9c0, float:-0.0034757704)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x094d
            int r2 = android.view.View.resolveSizeAndState(r10, r10, r10)
            int r35 = 24 - r2
            long r7 = android.os.Process.getElapsedCpuTime()
            r38 = 1811451374(0x6bf88dee, float:6.009677E26)
            r39 = 0
            int r2 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            int r2 = 1 - r2
            char r2 = (char) r2
            r5 = -16776694(0xffffffffff00020a, float:-1.7015177E38)
            int r7 = android.graphics.Color.rgb(r10, r10, r10)
            int r37 = r5 - r7
            int r5 = $$b
            r5 = r5 & 26
            byte r5 = (byte) r5
            r7 = -1
            byte r8 = (byte) r7
            int r7 = r8 + 1
            byte r7 = (byte) r7
            java.lang.Object[] r9 = new java.lang.Object[r12]
            u(r5, r8, r7, r9)
            r5 = r9[r10]
            r40 = r5
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x094d:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            long r7 = r2.getLong(r5)
            int r2 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r2 == 0) goto L_0x0a26
            r14 = 2011(0x7db, double:9.936E-321)
            long r7 = r7 + r14
            java.lang.Class r2 = java.lang.Class.forName(r0)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r2 = r2.invoke(r5, r9)
            java.lang.Long r2 = (java.lang.Long) r2
            long r14 = r2.longValue()
            int r2 = (r7 > r14 ? 1 : (r7 == r14 ? 0 : -1))
            if (r2 < 0) goto L_0x0a26
            r2 = -1153858755(0xffffffffbb39833d, float:-0.0028306984)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x09b8
            long r7 = android.widget.ExpandableListView.getPackedPositionForGroup(r10)
            r38 = 1805829907(0x6ba2c713, float:3.9357217E26)
            r39 = 0
            int r2 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            int r35 = r2 + 24
            long r7 = android.os.SystemClock.elapsedRealtimeNanos()
            int r2 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            int r2 = 1 - r2
            char r2 = (char) r2
            r5 = 48
            int r7 = android.text.TextUtils.indexOf(r13, r5, r10, r10)
            int r5 = r7 + 523
            r7 = 5
            byte r8 = (byte) r7
            r7 = -1
            byte r9 = (byte) r7
            int r7 = r9 + 1
            byte r7 = (byte) r7
            java.lang.Object[] r11 = new java.lang.Object[r12]
            u(r8, r9, r7, r11)
            r7 = r11[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x09b8:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            java.lang.Object r2 = r2.get(r5)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r5 = 4
            java.lang.Object[] r7 = new java.lang.Object[r5]
            int[] r5 = new int[r12]
            r7[r10] = r5
            int[] r5 = new int[r12]
            r8 = 2
            r7[r8] = r5
            int[] r9 = new int[r12]
            r11 = 3
            r7[r11] = r9
            r14 = r2[r11]
            int[] r14 = (int[]) r14
            r11 = r14[r10]
            r14 = r2[r8]
            int[] r14 = (int[]) r14
            r8 = r14[r10]
            r2 = r2[r12]
            java.lang.String r2 = (java.lang.String) r2
            int[] r9 = (int[]) r9
            r9[r10] = r11
            int[] r5 = (int[]) r5
            r5[r10] = r8
            r7[r12] = r2
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r8 = r2.totalMemory()
            int r2 = (int) r8
            int r5 = ~r2
            r8 = -134486033(0xfffffffff7fbe7ef, float:-1.0218521E34)
            r5 = r5 | r8
            int r5 = ~r5
            int r5 = r5 * 130
            r8 = -228689357(0xfffffffff25e7a33, float:-4.4066177E30)
            int r5 = r5 + r8
            r8 = -134486033(0xfffffffff7fbe7ef, float:-1.0218521E34)
            r2 = r2 | r8
            int r2 = ~r2
            r8 = 637560321(0x26006601, float:4.454716E-16)
            r2 = r2 | r8
            r8 = 130(0x82, float:1.82E-43)
            r9 = 838803977(0x31ff2209, float:7.425346E-9)
            int r2 = android.support.v4.media.session.h.k(r2, r8, r5, r9)
            int r5 = r2 << 13
            r2 = r2 ^ r5
            int r5 = r2 >>> 17
            r2 = r2 ^ r5
            r5 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r7[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x0a23:
            r2 = 2
            goto L_0x0b2b
        L_0x0a26:
            r2 = 2
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x1fc1 }
            r2 = 838803977(0x31ff2209, float:7.425346E-9)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x1fc1 }
            r5[r12] = r2     // Catch:{ all -> 0x1fc1 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x1fc1 }
            r5[r10] = r2     // Catch:{ all -> 0x1fc1 }
            byte[] r2 = $$d     // Catch:{ all -> 0x1fc1 }
            r7 = 8
            byte r8 = r2[r7]     // Catch:{ all -> 0x1fc1 }
            int r7 = -r8
            byte r7 = (byte) r7     // Catch:{ all -> 0x1fc1 }
            r8 = r7 | 261(0x105, float:3.66E-43)
            short r8 = (short) r8     // Catch:{ all -> 0x1fc1 }
            r9 = r8 & 11
            byte r9 = (byte) r9     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r11 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fc1 }
            v(r7, r8, r9, r11)     // Catch:{ all -> 0x1fc1 }
            r7 = r11[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x1fc1 }
            r8 = 284(0x11c, float:3.98E-43)
            byte r9 = r2[r8]     // Catch:{ all -> 0x1fc1 }
            int r9 = r9 + r12
            byte r8 = (byte) r9     // Catch:{ all -> 0x1fc1 }
            r9 = r8 | 263(0x107, float:3.69E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x1fc1 }
            r11 = 11
            byte r2 = r2[r11]     // Catch:{ all -> 0x1fc1 }
            int r2 = -r2
            byte r2 = (byte) r2     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r11 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fc1 }
            v(r8, r9, r2, r11)     // Catch:{ all -> 0x1fc1 }
            r2 = r11[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1fc1 }
            r8 = 2
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x1fc1 }
            r9[r10] = r8     // Catch:{ all -> 0x1fc1 }
            r9[r12] = r8     // Catch:{ all -> 0x1fc1 }
            java.lang.reflect.Method r2 = r7.getMethod(r2, r9)     // Catch:{ all -> 0x1fc1 }
            r7 = 0
            java.lang.Object r2 = r2.invoke(r7, r5)     // Catch:{ all -> 0x1fc1 }
            r7 = r2
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch:{ all -> 0x1fc1 }
            r2 = -1153858755(0xffffffffbb39833d, float:-0.0028306984)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x0ac1
            int r2 = android.view.ViewConfiguration.getTapTimeout()
            int r2 = r2 >> 16
            int r35 = r2 + 24
            long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()
            r38 = 1805829907(0x6ba2c713, float:3.9357217E26)
            r39 = 0
            int r2 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            int r2 = 1 - r2
            char r2 = (char) r2
            int r5 = android.text.TextUtils.indexOf(r13, r13, r10)
            int r5 = r5 + 522
            r8 = 5
            byte r9 = (byte) r8
            r8 = -1
            byte r11 = (byte) r8
            int r8 = r11 + 1
            byte r8 = (byte) r8
            java.lang.Object[] r14 = new java.lang.Object[r12]
            u(r9, r11, r8, r14)
            r8 = r14[r10]
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0ac1:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            r2.set(r5, r7)
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x1fef }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x1fef }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r8)     // Catch:{ Exception -> 0x1fef }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1fef }
            java.lang.Object r2 = r2.invoke(r5, r8)     // Catch:{ Exception -> 0x1fef }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x1fef }
            long r8 = r2.longValue()     // Catch:{ Exception -> 0x1fef }
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r5 = -1151088192(0xffffffffbb63c9c0, float:-0.0034757704)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x0b23
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r5 = r5 >> 16
            int r35 = r5 + 24
            int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r5 = r5 >> 16
            char r5 = (char) r5
            int r8 = android.os.Process.getGidForName(r13)
            int r8 = 521 - r8
            int r9 = $$b
            r9 = r9 & 26
            byte r9 = (byte) r9
            r11 = -1
            byte r14 = (byte) r11
            int r11 = r14 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r9, r14, r11, r15)
            r9 = r15[r10]
            r40 = r9
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = 1811451374(0x6bf88dee, float:6.009677E26)
            r39 = 0
            r36 = r5
            r37 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0b23:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r8 = 0
            r5.set(r8, r2)
            goto L_0x0a23
        L_0x0b2b:
            r5 = r7[r2]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r8 = 3
            r9 = r7[r8]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            if (r9 != r5) goto L_0x0b9a
            r11 = 4
            java.lang.Object[] r5 = new java.lang.Object[r11]
            int[] r9 = new int[r12]
            r5[r10] = r9
            int[] r9 = new int[r12]
            r5[r2] = r9
            int[] r11 = new int[r12]
            r5[r8] = r11
            r14 = r7[r10]
            int[] r14 = (int[]) r14
            r14 = r14[r10]
            r15 = r7[r8]
            int[] r15 = (int[]) r15
            r8 = r15[r10]
            r15 = r7[r2]
            int[] r15 = (int[]) r15
            r2 = r15[r10]
            r7 = r7[r12]
            java.lang.String r7 = (java.lang.String) r7
            int[] r11 = (int[]) r11
            r11[r10] = r8
            int[] r9 = (int[]) r9
            r9[r10] = r2
            r5[r12] = r7
            long r7 = android.os.SystemClock.elapsedRealtime()
            int r2 = (int) r7
            r7 = 600161751(0x23c5bdd7, float:2.1439183E-17)
            r8 = r2 | r7
            int r8 = ~r8
            r9 = 752926974(0x2ce0c0fe, float:6.3878893E-12)
            r8 = r8 | r9
            r11 = 56
            int r8 = r8 * 56
            r15 = 646598717(0x268a503d, float:9.597422E-16)
            int r8 = r8 + r15
            int r2 = ~r2
            r2 = r2 | r9
            int r2 = ~r2
            r2 = r2 | r7
            int r2 = android.support.v4.media.session.h.k(r2, r11, r8, r14)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r5[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
            goto L_0x0ca8
        L_0x0b9a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r8 = r7[r12]
            java.lang.String r8 = (java.lang.String) r8
            r2.add(r8)
            java.lang.Class r2 = java.lang.Class.forName(r1)
            java.lang.Class[] r8 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r4, r8)
            r8 = 0
            java.lang.Object r2 = r2.invoke(r8, r8)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x0bcd
            boolean r8 = r2 instanceof android.content.ContextWrapper
            if (r8 == 0) goto L_0x0bc9
            r8 = r2
            android.content.ContextWrapper r8 = (android.content.ContextWrapper) r8
            android.content.Context r8 = r8.getBaseContext()
            if (r8 == 0) goto L_0x0bc7
            goto L_0x0bc9
        L_0x0bc7:
            r2 = 0
            goto L_0x0bcd
        L_0x0bc9:
            android.content.Context r2 = r2.getApplicationContext()
        L_0x0bcd:
            android.os.Looper r8 = android.os.Looper.myLooper()
            if (r8 != 0) goto L_0x0bd4
            r2 = 0
        L_0x0bd4:
            r5 = r5 ^ r9
            long r8 = (long) r5
            r14 = 26454632016379904(0x5dfc5900000000, double:6.67204706981832E-307)
            long r8 = r8 ^ r14
            r5 = 3
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x1fb9 }
            r14 = 6159433(0x5dfc49, double:3.043164E-317)
            java.lang.Long r5 = java.lang.Long.valueOf(r14)     // Catch:{ all -> 0x1fb9 }
            r14 = 2
            r11[r14] = r5     // Catch:{ all -> 0x1fb9 }
            java.lang.Long r5 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x1fb9 }
            r11[r12] = r5     // Catch:{ all -> 0x1fb9 }
            r11[r10] = r2     // Catch:{ all -> 0x1fb9 }
            byte[] r2 = $$d     // Catch:{ all -> 0x1fb9 }
            r5 = 8
            byte r8 = r2[r5]     // Catch:{ all -> 0x1fb9 }
            int r5 = -r8
            byte r5 = (byte) r5     // Catch:{ all -> 0x1fb9 }
            r8 = 3
            byte r9 = r2[r8]     // Catch:{ all -> 0x1fb9 }
            int r9 = r9 + r12
            short r8 = (short) r9     // Catch:{ all -> 0x1fb9 }
            r9 = 56
            byte r14 = r2[r9]     // Catch:{ all -> 0x1fb9 }
            int r14 = r14 - r12
            byte r9 = (byte) r14     // Catch:{ all -> 0x1fb9 }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r5, r8, r9, r14)     // Catch:{ all -> 0x1fb9 }
            r5 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x1fb9 }
            r8 = 56
            byte r9 = r2[r8]     // Catch:{ all -> 0x1fb9 }
            int r9 = r9 - r12
            byte r8 = (byte) r9     // Catch:{ all -> 0x1fb9 }
            r9 = 111(0x6f, float:1.56E-43)
            byte r14 = r2[r9]     // Catch:{ all -> 0x1fb9 }
            int r9 = -r14
            short r9 = (short) r9     // Catch:{ all -> 0x1fb9 }
            r14 = 11
            byte r2 = r2[r14]     // Catch:{ all -> 0x1fb9 }
            int r2 = -r2
            byte r2 = (byte) r2     // Catch:{ all -> 0x1fb9 }
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r8, r9, r2, r14)     // Catch:{ all -> 0x1fb9 }
            r2 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1fb9 }
            r8 = 3
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x1fb9 }
            r9[r10] = r6     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r8 = java.lang.Long.TYPE     // Catch:{ all -> 0x1fb9 }
            r9[r12] = r8     // Catch:{ all -> 0x1fb9 }
            r14 = 2
            r9[r14] = r8     // Catch:{ all -> 0x1fb9 }
            java.lang.reflect.Method r2 = r5.getMethod(r2, r9)     // Catch:{ all -> 0x1fb9 }
            r5 = 0
            r2.invoke(r5, r11)     // Catch:{ all -> 0x1fb9 }
            r2 = 4
            java.lang.Object[] r5 = new java.lang.Object[r2]
            int[] r2 = new int[r12]
            r5[r10] = r2
            int[] r2 = new int[r12]
            r5[r14] = r2
            int[] r8 = new int[r12]
            r9 = 3
            r5[r9] = r8
            r11 = r7[r10]
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            r15 = r7[r9]
            int[] r15 = (int[]) r15
            r9 = r15[r10]
            r15 = r7[r14]
            int[] r15 = (int[]) r15
            r14 = r15[r10]
            r7 = r7[r12]
            java.lang.String r7 = (java.lang.String) r7
            int[] r8 = (int[]) r8
            r8[r10] = r9
            int[] r2 = (int[]) r2
            r2[r10] = r14
            r5[r12] = r7
            int r2 = android.os.Process.myTid()
            int r7 = ~r2
            r8 = 1148122958(0x446ef74e, float:955.86414)
            r9 = r7 | r8
            int r9 = ~r9
            r14 = -1283454928(0xffffffffb3800830, float:-5.961954E-8)
            r9 = r9 | r14
            r15 = -69633799(0xfffffffffbd978f9, float:-2.258364E36)
            r12 = r15 | r2
            int r12 = ~r12
            r9 = r9 | r12
            int r9 = r9 * 717
            r12 = -1645081382(0xffffffff9df20cda, float:-6.4070155E-21)
            int r9 = r9 + r12
            r7 = r7 | r15
            int r7 = ~r7
            r7 = r7 | r14
            r2 = r2 | r8
            int r2 = ~r2
            r2 = r2 | r7
            r7 = 717(0x2cd, float:1.005E-42)
            int r2 = android.support.v4.media.session.h.k(r2, r7, r9, r11)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r5[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x0ca8:
            r2 = -1154782276(0xffffffffbb2b6bbc, float:-0.0026156744)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x0cee
            long r7 = android.widget.ExpandableListView.getPackedPositionForGroup(r10)
            r38 = 1806708626(0x6bb02f92, float:4.2599118E26)
            r39 = 0
            int r2 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            int r35 = r2 + 24
            r2 = 48
            char r5 = android.text.AndroidCharacter.getMirror(r2)
            int r5 = r5 + -48
            char r5 = (char) r5
            int r7 = android.text.TextUtils.lastIndexOf(r13, r2)
            int r2 = r7 + 523
            byte[] r7 = $$a
            int r7 = r7.length
            byte r7 = (byte) r7
            r8 = 5
            int r9 = r7 + -5
            byte r8 = (byte) r9
            r9 = 1
            int r12 = r8 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r9]
            u(r7, r8, r11, r12)
            r7 = r12[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r5
            r37 = r2
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0cee:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            long r7 = r2.getLong(r5)
            int r2 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r2 == 0) goto L_0x0dca
            r11 = 1868(0x74c, double:9.23E-321)
            long r7 = r7 + r11
            java.lang.Class r2 = java.lang.Class.forName(r0)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r2 = r2.invoke(r5, r9)
            java.lang.Long r2 = (java.lang.Long) r2
            long r11 = r2.longValue()
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x0dca
            r2 = -1152935234(0xffffffffbb479abe, float:-0.0030457224)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x0d56
            long r7 = android.widget.ExpandableListView.getPackedPositionForGroup(r10)
            r38 = 1809637008(0x6bdcde90, float:5.340294E26)
            r39 = 0
            int r2 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            int r35 = 24 - r2
            int r2 = android.view.KeyEvent.normalizeMetaState(r10)
            char r2 = (char) r2
            int r5 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r5 = r5 >> 24
            int r5 = r5 + 522
            r7 = 6
            byte r8 = (byte) r7
            r7 = -1
            byte r9 = (byte) r7
            r7 = 1
            int r12 = r9 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r7]
            u(r8, r9, r11, r12)
            r7 = r12[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0d56:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            java.lang.Object r2 = r2.get(r5)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r5 = 4
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r5 = 1
            int[] r8 = new int[r5]
            r7[r10] = r8
            int[] r8 = new int[r5]
            r9 = 2
            r7[r9] = r8
            int[] r11 = new int[r5]
            r12 = 3
            r7[r12] = r11
            r14 = r2[r12]
            int[] r14 = (int[]) r14
            r12 = r14[r10]
            r14 = r2[r9]
            int[] r14 = (int[]) r14
            r9 = r14[r10]
            r2 = r2[r5]
            java.lang.String r2 = (java.lang.String) r2
            int[] r11 = (int[]) r11
            r11[r10] = r12
            int[] r8 = (int[]) r8
            r8[r10] = r9
            r7[r5] = r2
            int r2 = android.os.Process.myUid()
            int r5 = ~r2
            r8 = -872082825(0xffffffffcc051277, float:-3.488406E7)
            r5 = r5 | r8
            int r5 = ~r5
            r9 = 481005901(0x1cab914d, float:1.135339E-21)
            r5 = r5 | r9
            int r5 = r5 * -235
            r11 = -1426371061(0xffffffffaafb4e0b, float:-4.464071E-13)
            int r5 = r5 + r11
            r8 = r8 | r2
            int r8 = ~r8
            r8 = r8 | r9
            int r8 = r8 * -470
            int r8 = r8 + r5
            r5 = -592473217(0xffffffffdcaf937f, float:-3.95362357E17)
            r2 = r2 | r5
            int r2 = ~r2
            r5 = 201396293(0xc011045, float:9.942694E-32)
            r2 = r2 | r5
            r5 = 235(0xeb, float:3.3E-43)
            r9 = 2017062887(0x7839efe7, float:1.5085011E34)
            int r2 = android.support.v4.media.session.h.k(r2, r5, r8, r9)
            int r5 = r2 << 13
            r2 = r2 ^ r5
            int r5 = r2 >>> 17
            r2 = r2 ^ r5
            r5 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r7[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x0dc7:
            r2 = 2
            goto L_0x0f0c
        L_0x0dca:
            java.lang.Class r2 = java.lang.Class.forName(r1)
            java.lang.Class[] r5 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)
            r5 = 0
            java.lang.Object r2 = r2.invoke(r5, r5)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x0dec
            boolean r5 = r2 instanceof android.content.ContextWrapper
            if (r5 == 0) goto L_0x0dee
            r5 = r2
            android.content.ContextWrapper r5 = (android.content.ContextWrapper) r5
            android.content.Context r5 = r5.getBaseContext()
            if (r5 == 0) goto L_0x0deb
            goto L_0x0dee
        L_0x0deb:
            r2 = 0
        L_0x0dec:
            r5 = 3
            goto L_0x0df3
        L_0x0dee:
            android.content.Context r2 = r2.getApplicationContext()
            goto L_0x0dec
        L_0x0df3:
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x1fc1 }
            r5 = 2017062887(0x7839efe7, float:1.5085011E34)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x1fc1 }
            r8 = 2
            r7[r8] = r5     // Catch:{ all -> 0x1fc1 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x1fc1 }
            r8 = 1
            r7[r8] = r5     // Catch:{ all -> 0x1fc1 }
            r7[r10] = r2     // Catch:{ all -> 0x1fc1 }
            byte[] r5 = $$d     // Catch:{ all -> 0x1fc1 }
            r8 = 8
            byte r9 = r5[r8]     // Catch:{ all -> 0x1fc1 }
            int r8 = -r9
            byte r8 = (byte) r8     // Catch:{ all -> 0x1fc1 }
            r9 = r8 | 280(0x118, float:3.92E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x1fc1 }
            r11 = 56
            byte r12 = r5[r11]     // Catch:{ all -> 0x1fc1 }
            r11 = 1
            int r12 = r12 - r11
            byte r12 = (byte) r12     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ all -> 0x1fc1 }
            v(r8, r9, r12, r14)     // Catch:{ all -> 0x1fc1 }
            r8 = r14[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x1fc1 }
            r9 = 284(0x11c, float:3.98E-43)
            byte r11 = r5[r9]     // Catch:{ all -> 0x1fc1 }
            r9 = 1
            int r11 = r11 + r9
            byte r11 = (byte) r11     // Catch:{ all -> 0x1fc1 }
            r12 = r11 | 263(0x107, float:3.69E-43)
            short r12 = (short) r12     // Catch:{ all -> 0x1fc1 }
            r14 = 11
            byte r5 = r5[r14]     // Catch:{ all -> 0x1fc1 }
            int r5 = -r5
            byte r5 = (byte) r5     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r14 = new java.lang.Object[r9]     // Catch:{ all -> 0x1fc1 }
            v(r11, r12, r5, r14)     // Catch:{ all -> 0x1fc1 }
            r5 = r14[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1fc1 }
            r9 = 3
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x1fc1 }
            r11[r10] = r6     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x1fc1 }
            r12 = 1
            r11[r12] = r9     // Catch:{ all -> 0x1fc1 }
            r12 = 2
            r11[r12] = r9     // Catch:{ all -> 0x1fc1 }
            java.lang.reflect.Method r5 = r8.getMethod(r5, r11)     // Catch:{ all -> 0x1fc1 }
            r8 = 0
            java.lang.Object r5 = r5.invoke(r8, r7)     // Catch:{ all -> 0x1fc1 }
            r7 = r5
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch:{ all -> 0x1fc1 }
            if (r2 == 0) goto L_0x0dc7
            r2 = -1152935234(0xffffffffbb479abe, float:-0.0030457224)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x0e9c
            int r2 = android.text.TextUtils.getOffsetBefore(r13, r10)
            int r35 = 24 - r2
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r2 = r2 >> 16
            char r2 = (char) r2
            int r5 = android.os.Process.getThreadPriority(r10)
            int r5 = r5 + 20
            r8 = 6
            int r5 = r5 >> r8
            int r5 = r5 + 522
            byte r9 = (byte) r8
            r8 = -1
            byte r11 = (byte) r8
            r8 = 1
            int r12 = r11 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r14 = new java.lang.Object[r8]
            u(r9, r11, r12, r14)
            r8 = r14[r10]
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = 1809637008(0x6bdcde90, float:5.340294E26)
            r39 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0e9c:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            r2.set(r5, r7)
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x0f06 }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x0f06 }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r8)     // Catch:{ Exception -> 0x0f06 }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x0f06 }
            java.lang.Object r2 = r2.invoke(r5, r8)     // Catch:{ Exception -> 0x0f06 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x0f06 }
            long r8 = r2.longValue()     // Catch:{ Exception -> 0x0f06 }
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r5 = -1154782276(0xffffffffbb2b6bbc, float:-0.0026156744)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x0efe
            long r8 = android.os.SystemClock.elapsedRealtime()
            r38 = 1806708626(0x6bb02f92, float:4.2599118E26)
            r39 = 0
            int r5 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            int r35 = r5 + 23
            int r5 = android.text.TextUtils.indexOf(r13, r13, r10)
            char r5 = (char) r5
            int r8 = android.view.View.MeasureSpec.getMode(r10)
            int r8 = r8 + 522
            byte[] r9 = $$a
            int r9 = r9.length
            byte r9 = (byte) r9
            r11 = 5
            int r12 = r9 + -5
            byte r11 = (byte) r12
            r12 = 1
            int r14 = r11 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r9, r11, r14, r15)
            r9 = r15[r10]
            r40 = r9
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r5
            r37 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x0efe:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r8 = 0
            r5.set(r8, r2)
            goto L_0x0dc7
        L_0x0f06:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x0f0c:
            r5 = r7[r2]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r8 = 3
            r9 = r7[r8]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            if (r9 != r5) goto L_0x0f8f
            r11 = 4
            java.lang.Object[] r5 = new java.lang.Object[r11]
            r9 = 1
            int[] r11 = new int[r9]
            r5[r10] = r11
            int[] r11 = new int[r9]
            r5[r2] = r11
            int[] r12 = new int[r9]
            r5[r8] = r12
            r14 = r7[r10]
            int[] r14 = (int[]) r14
            r14 = r14[r10]
            r15 = r7[r8]
            int[] r15 = (int[]) r15
            r8 = r15[r10]
            r15 = r7[r2]
            int[] r15 = (int[]) r15
            r2 = r15[r10]
            r7 = r7[r9]
            java.lang.String r7 = (java.lang.String) r7
            int[] r12 = (int[]) r12
            r12[r10] = r8
            int[] r11 = (int[]) r11
            r11[r10] = r2
            r5[r9] = r7
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r7 = r2.totalMemory()
            int r2 = (int) r7
            int r7 = ~r2
            r8 = 770963638(0x2df3f8b6, float:2.7736351E-11)
            r8 = r8 | r7
            int r8 = ~r8
            r9 = 33555977(0x2000609, float:9.405687E-38)
            r8 = r8 | r9
            int r8 = r8 * -108
            r9 = 1063378071(0x3f61dc97, float:0.8822722)
            int r8 = r8 + r9
            r9 = -582125088(0xffffffffdd4d79e0, float:-9.2538197E17)
            r9 = r9 | r2
            int r9 = ~r9
            r11 = 222394528(0xd4178a0, float:5.9617914E-31)
            r9 = r9 | r11
            r12 = 582125087(0x22b2861f, float:4.8389003E-18)
            r7 = r7 | r12
            int r7 = ~r7
            r7 = r7 | r9
            int r7 = r7 * 54
            int r7 = r7 + r8
            r8 = 54
            r2 = r2 | r11
            int r2 = android.support.v4.media.session.h.k(r2, r8, r7, r14)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r5[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
            goto L_0x1093
        L_0x0f8f:
            java.lang.Class r2 = java.lang.Class.forName(r1)
            java.lang.Class[] r8 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r4, r8)
            r8 = 0
            java.lang.Object r2 = r2.invoke(r8, r8)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x0fb6
            boolean r8 = r2 instanceof android.content.ContextWrapper
            if (r8 == 0) goto L_0x0fb2
            r8 = r2
            android.content.ContextWrapper r8 = (android.content.ContextWrapper) r8
            android.content.Context r8 = r8.getBaseContext()
            if (r8 == 0) goto L_0x0fb0
            goto L_0x0fb2
        L_0x0fb0:
            r2 = 0
            goto L_0x0fb6
        L_0x0fb2:
            android.content.Context r2 = r2.getApplicationContext()
        L_0x0fb6:
            android.os.Looper r8 = android.os.Looper.myLooper()
            if (r8 != 0) goto L_0x0fbd
            r2 = 0
        L_0x0fbd:
            r5 = r5 ^ r9
            long r8 = (long) r5
            r11 = -2916539005963075584(0xd7865f3a00000000, double:-4.304203348231889E113)
            long r8 = r8 ^ r11
            r5 = 3
            java.lang.Object[] r11 = new java.lang.Object[r5]     // Catch:{ all -> 0x1fb9 }
            r14 = -679060166(0xffffffffd7865d3a, double:NaN)
            java.lang.Long r5 = java.lang.Long.valueOf(r14)     // Catch:{ all -> 0x1fb9 }
            r12 = 2
            r11[r12] = r5     // Catch:{ all -> 0x1fb9 }
            java.lang.Long r5 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x1fb9 }
            r8 = 1
            r11[r8] = r5     // Catch:{ all -> 0x1fb9 }
            r11[r10] = r2     // Catch:{ all -> 0x1fb9 }
            byte[] r2 = $$d     // Catch:{ all -> 0x1fb9 }
            r5 = 8
            byte r8 = r2[r5]     // Catch:{ all -> 0x1fb9 }
            int r5 = -r8
            byte r5 = (byte) r5     // Catch:{ all -> 0x1fb9 }
            r8 = 184(0xb8, float:2.58E-43)
            r9 = r5 | 184(0xb8, float:2.58E-43)
            short r8 = (short) r9     // Catch:{ all -> 0x1fb9 }
            r9 = 5
            byte r12 = r2[r9]     // Catch:{ all -> 0x1fb9 }
            int r9 = -r12
            byte r9 = (byte) r9     // Catch:{ all -> 0x1fb9 }
            r12 = 1
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r5, r8, r9, r14)     // Catch:{ all -> 0x1fb9 }
            r5 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x1fb9 }
            r8 = 56
            byte r9 = r2[r8]     // Catch:{ all -> 0x1fb9 }
            byte r8 = (byte) r9     // Catch:{ all -> 0x1fb9 }
            r9 = 90
            short r9 = (short) r9     // Catch:{ all -> 0x1fb9 }
            r12 = 11
            byte r2 = r2[r12]     // Catch:{ all -> 0x1fb9 }
            int r2 = -r2
            byte r2 = (byte) r2     // Catch:{ all -> 0x1fb9 }
            r12 = 1
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r8, r9, r2, r14)     // Catch:{ all -> 0x1fb9 }
            r2 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1fb9 }
            r8 = 3
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x1fb9 }
            r9[r10] = r6     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r8 = java.lang.Long.TYPE     // Catch:{ all -> 0x1fb9 }
            r12 = 1
            r9[r12] = r8     // Catch:{ all -> 0x1fb9 }
            r14 = 2
            r9[r14] = r8     // Catch:{ all -> 0x1fb9 }
            java.lang.reflect.Method r2 = r5.getMethod(r2, r9)     // Catch:{ all -> 0x1fb9 }
            r5 = 0
            r2.invoke(r5, r11)     // Catch:{ all -> 0x1fb9 }
            r2 = 4
            java.lang.Object[] r5 = new java.lang.Object[r2]
            int[] r2 = new int[r12]
            r5[r10] = r2
            int[] r2 = new int[r12]
            r5[r14] = r2
            int[] r8 = new int[r12]
            r9 = 3
            r5[r9] = r8
            r11 = r7[r10]
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            r15 = r7[r9]
            int[] r15 = (int[]) r15
            r9 = r15[r10]
            r15 = r7[r14]
            int[] r15 = (int[]) r15
            r14 = r15[r10]
            r7 = r7[r12]
            java.lang.String r7 = (java.lang.String) r7
            int[] r8 = (int[]) r8
            r8[r10] = r9
            int[] r2 = (int[]) r2
            r2[r10] = r14
            r5[r12] = r7
            int r2 = java.lang.Thread.activeCount()
            r7 = 1046216127(0x3e5bfdbf, float:0.21483515)
            r7 = r7 | r2
            int r7 = ~r7
            int r7 = r7 * -301
            r8 = -1187715958(0xffffffffb934e48a, float:-1.7251275E-4)
            int r7 = r7 + r8
            r8 = -979107136(0xffffffffc5a402c0, float:-5248.3438)
            r9 = r8 | r2
            int r9 = ~r9
            int r12 = ~r2
            r14 = 373981590(0x164a8196, float:1.635832E-25)
            r12 = r12 | r14
            int r12 = ~r12
            r9 = r9 | r12
            int r9 = r9 * -301
            int r9 = r9 + r7
            r7 = -373981591(0xffffffffe9b57e69, float:-2.7426566E25)
            r2 = r2 | r7
            int r2 = ~r2
            r2 = r2 | r8
            r7 = 301(0x12d, float:4.22E-43)
            int r2 = android.support.v4.media.session.h.k(r2, r7, r9, r11)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r5[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x1093:
            r2 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x10d8
            int r2 = android.text.TextUtils.getTrimmedLength(r13)
            int r35 = 23 - r2
            float r2 = android.util.TypedValue.complexToFloat(r10)
            r5 = 46014(0xb3be, float:6.448E-41)
            r38 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r39 = 0
            r7 = 0
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            int r2 = r2 + r5
            char r2 = (char) r2
            int r5 = android.text.TextUtils.getOffsetAfter(r13, r10)
            int r5 = 901 - r5
            r7 = 3
            byte r8 = (byte) r7
            r7 = 4
            int r9 = r8 + -4
            byte r7 = (byte) r9
            r9 = 1
            int r12 = r7 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r9]
            u(r8, r7, r11, r12)
            r7 = r12[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x10d8:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            long r7 = r2.getLong(r5)
            int r2 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r2 == 0) goto L_0x11b1
            r11 = 1980(0x7bc, double:9.782E-321)
            long r7 = r7 + r11
            java.lang.Class r2 = java.lang.Class.forName(r0)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r2 = r2.invoke(r5, r9)
            java.lang.Long r2 = (java.lang.Long) r2
            long r11 = r2.longValue()
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x11b1
            r2 = 1708790370(0x65da1262, float:1.28726875E23)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x1147
            int r2 = android.text.TextUtils.getOffsetAfter(r13, r10)
            int r35 = 23 - r2
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r2 = r2 >> 16
            r5 = 46014(0xb3be, float:6.448E-41)
            int r2 = r2 + r5
            char r2 = (char) r2
            int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
            r7 = 8
            int r5 = r5 >> r7
            int r5 = r5 + 901
            r7 = 2
            byte r8 = (byte) r7
            r7 = 3
            int r9 = r8 + -3
            byte r7 = (byte) r9
            r9 = 1
            int r12 = r7 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r9]
            u(r8, r7, r11, r12)
            r7 = r12[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r39 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x1147:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            java.lang.Object r2 = r2.get(r5)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r5 = 4
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r5 = 1
            int[] r8 = new int[r5]
            r7[r5] = r8
            int[] r8 = new int[r5]
            r9 = 2
            r7[r9] = r8
            int[] r11 = new int[r5]
            r5 = 3
            r7[r5] = r11
            r12 = r2[r5]
            int[] r12 = (int[]) r12
            r5 = r12[r10]
            r12 = r2[r9]
            int[] r12 = (int[]) r12
            r9 = r12[r10]
            r2 = r2[r10]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r11 = (int[]) r11
            r11[r10] = r5
            int[] r8 = (int[]) r8
            r8[r10] = r9
            r7[r10] = r2
            int r2 = android.os.Process.myTid()
            int r2 = ~r2
            r5 = -16842889(0xfffffffffefeff77, float:-1.6947518E38)
            r5 = r5 | r2
            int r5 = ~r5
            r8 = 270678272(0x10223900, float:3.1992778E-29)
            r5 = r5 | r8
            int r5 = r5 * -828
            r8 = -23864997(0xfffffffffe93d95b, float:-9.826254E37)
            int r5 = r5 + r8
            r8 = -16842889(0xfffffffffefeff77, float:-1.6947518E38)
            r2 = r2 | r8
            r8 = -828(0xfffffffffffffcc4, float:NaN)
            r9 = 785230423(0x2ecdaa57, float:9.352579E-11)
            int r2 = android.support.v4.media.session.h.k(r2, r8, r5, r9)
            int r5 = r2 << 13
            r2 = r2 ^ r5
            int r5 = r2 >>> 17
            r2 = r2 ^ r5
            r5 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = 1
            r8 = r7[r5]
            int[] r8 = (int[]) r8
            r8[r10] = r2
        L_0x11ae:
            r2 = 2
            goto L_0x12ba
        L_0x11b1:
            r5 = 1
            r2 = 1873358819(0x6fa92fe3, float:1.0472172E29)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x11f9 }
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x11f9 }
            r7[r10] = r2     // Catch:{ all -> 0x11f9 }
            r2 = -1014050091(0xffffffffc38ed2d5, float:-285.64713)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x11f9 }
            if (r2 != 0) goto L_0x11fc
            long r8 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x11f9 }
            int r2 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            int r35 = 23 - r2
            long r8 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x11f9 }
            int r2 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            r5 = 1
            int r12 = 1 - r2
            char r2 = (char) r12     // Catch:{ all -> 0x11f9 }
            r8 = 0
            float r9 = android.graphics.PointF.length(r8, r8)     // Catch:{ all -> 0x11f9 }
            int r9 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            int r8 = r9 + 879
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch:{ all -> 0x11f9 }
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x11f9 }
            r9[r10] = r5     // Catch:{ all -> 0x11f9 }
            r38 = 320182011(0x131596fb, float:1.8880883E-27)
            r39 = 0
            r40 = 0
            r36 = r2
            r37 = r8
            r41 = r9
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x11f9 }
            goto L_0x11fc
        L_0x11f9:
            r0 = move-exception
            goto L_0x1fe7
        L_0x11fc:
            java.lang.reflect.Constructor r2 = (java.lang.reflect.Constructor) r2     // Catch:{ all -> 0x11f9 }
            java.lang.Object r2 = r2.newInstance(r7)     // Catch:{ all -> 0x11f9 }
            java.lang.Object[] r7 = com.facetec.sdk.an.e$596e44df(r2)
            r2 = 1708790370(0x65da1262, float:1.28726875E23)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x124e
            int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r2 = r2 >> 16
            int r35 = r2 + 23
            long r8 = android.os.Process.getElapsedCpuTime()
            r2 = 46015(0xb3bf, float:6.4481E-41)
            r38 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r39 = 0
            int r5 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            int r2 = r2 - r5
            char r2 = (char) r2
            r5 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r13, r5)
            int r5 = r8 + 902
            r8 = 2
            byte r9 = (byte) r8
            r8 = 3
            int r11 = r9 + -3
            byte r8 = (byte) r11
            r11 = 1
            int r12 = r8 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r14 = new java.lang.Object[r11]
            u(r9, r8, r12, r14)
            r8 = r14[r10]
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x124e:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            r2.set(r5, r7)
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x1fe1 }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x1fe1 }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r8)     // Catch:{ Exception -> 0x1fe1 }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1fe1 }
            java.lang.Object r2 = r2.invoke(r5, r8)     // Catch:{ Exception -> 0x1fe1 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x1fe1 }
            long r8 = r2.longValue()     // Catch:{ Exception -> 0x1fe1 }
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r5 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x12b2
            int r5 = android.text.TextUtils.getOffsetAfter(r13, r10)
            int r35 = 23 - r5
            r5 = 46014(0xb3be, float:6.448E-41)
            int r8 = android.view.View.resolveSize(r10, r10)
            int r8 = r8 + r5
            char r5 = (char) r8
            long r8 = android.os.SystemClock.uptimeMillis()
            r38 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r39 = 0
            int r11 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            int r8 = 902 - r11
            r9 = 3
            byte r11 = (byte) r9
            r9 = 4
            int r12 = r11 + -4
            byte r9 = (byte) r12
            r12 = 1
            int r14 = r9 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r11, r9, r14, r15)
            r9 = r15[r10]
            r40 = r9
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r5
            r37 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x12b2:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r8 = 0
            r5.set(r8, r2)
            goto L_0x11ae
        L_0x12ba:
            r5 = r7[r2]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r8 = 3
            r9 = r7[r8]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            if (r9 != r5) goto L_0x1339
            r11 = 4
            java.lang.Object[] r5 = new java.lang.Object[r11]
            r9 = 1
            int[] r11 = new int[r9]
            r5[r9] = r11
            int[] r11 = new int[r9]
            r5[r2] = r11
            int[] r12 = new int[r9]
            r5[r8] = r12
            r14 = r7[r9]
            int[] r14 = (int[]) r14
            r9 = r14[r10]
            r14 = r7[r8]
            int[] r14 = (int[]) r14
            r8 = r14[r10]
            r14 = r7[r2]
            int[] r14 = (int[]) r14
            r2 = r14[r10]
            r7 = r7[r10]
            java.lang.String[] r7 = (java.lang.String[]) r7
            int[] r12 = (int[]) r12
            r12[r10] = r8
            int[] r11 = (int[]) r11
            r11[r10] = r2
            r5[r10] = r7
            int r2 = android.support.v4.media.session.h.h()
            int r7 = ~r2
            r8 = 66896610(0x3fcc2e2, float:1.4855972E-36)
            r11 = r8 | r7
            int r11 = ~r11
            r12 = -320731995(0xffffffffece204a5, float:-2.1859133E27)
            r14 = r12 | r2
            int r14 = ~r14
            r11 = r11 | r14
            r14 = 320731994(0x131dfb5a, float:1.9940112E-27)
            r15 = r7 | r14
            int r15 = ~r15
            r11 = r11 | r15
            int r11 = r11 * 959
            r15 = 445406030(0x1a8c5b4e, float:5.8050154E-23)
            int r11 = r11 + r15
            r7 = r7 | r12
            int r7 = ~r7
            r8 = r8 | r2
            int r8 = ~r8
            r7 = r7 | r8
            r2 = r2 | r14
            int r2 = ~r2
            r2 = r2 | r7
            r7 = 959(0x3bf, float:1.344E-42)
            int r2 = android.support.v4.media.session.h.k(r2, r7, r11, r9)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r7 = 1
            r5 = r5[r7]
            int[] r5 = (int[]) r5
            r5[r10] = r2
            goto L_0x1428
        L_0x1339:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r8 = r7[r10]
            java.lang.String[] r8 = (java.lang.String[]) r8
            if (r8 == 0) goto L_0x1350
            r11 = 0
        L_0x1345:
            int r12 = r8.length
            if (r11 >= r12) goto L_0x1350
            r12 = r8[r11]
            r2.add(r12)
            r12 = 1
            int r11 = r11 + r12
            goto L_0x1345
        L_0x1350:
            r2 = r5 ^ r9
            long r8 = (long) r2
            r11 = 5803435307290329088(0x5089f1aa00000000, double:9.61315197261595E79)
            long r8 = r8 ^ r11
            r2 = 2
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x1fb9 }
            r11 = 1351217576(0x5089f1a8, double:6.675901844E-315)
            java.lang.Long r2 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x1fb9 }
            r11 = 1
            r5[r11] = r2     // Catch:{ all -> 0x1fb9 }
            java.lang.Long r2 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x1fb9 }
            r5[r10] = r2     // Catch:{ all -> 0x1fb9 }
            byte[] r2 = $$d     // Catch:{ all -> 0x1fb9 }
            r8 = 8
            byte r9 = r2[r8]     // Catch:{ all -> 0x1fb9 }
            int r8 = -r9
            byte r8 = (byte) r8     // Catch:{ all -> 0x1fb9 }
            r9 = 284(0x11c, float:3.98E-43)
            byte r9 = r2[r9]     // Catch:{ all -> 0x1fb9 }
            short r9 = (short) r9     // Catch:{ all -> 0x1fb9 }
            r11 = 5
            byte r12 = r2[r11]     // Catch:{ all -> 0x1fb9 }
            int r11 = -r12
            byte r11 = (byte) r11     // Catch:{ all -> 0x1fb9 }
            r12 = 1
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r8, r9, r11, r14)     // Catch:{ all -> 0x1fb9 }
            r8 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x1fb9 }
            r9 = 56
            byte r11 = r2[r9]     // Catch:{ all -> 0x1fb9 }
            r9 = 1
            int r11 = r11 - r9
            byte r9 = (byte) r11     // Catch:{ all -> 0x1fb9 }
            r11 = 111(0x6f, float:1.56E-43)
            byte r12 = r2[r11]     // Catch:{ all -> 0x1fb9 }
            int r11 = -r12
            short r11 = (short) r11     // Catch:{ all -> 0x1fb9 }
            r12 = 11
            byte r2 = r2[r12]     // Catch:{ all -> 0x1fb9 }
            int r2 = -r2
            byte r2 = (byte) r2     // Catch:{ all -> 0x1fb9 }
            r12 = 1
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r9, r11, r2, r14)     // Catch:{ all -> 0x1fb9 }
            r2 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1fb9 }
            r9 = 2
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r9 = java.lang.Long.TYPE     // Catch:{ all -> 0x1fb9 }
            r11[r10] = r9     // Catch:{ all -> 0x1fb9 }
            r12 = 1
            r11[r12] = r9     // Catch:{ all -> 0x1fb9 }
            java.lang.reflect.Method r2 = r8.getMethod(r2, r11)     // Catch:{ all -> 0x1fb9 }
            r8 = 0
            r2.invoke(r8, r5)     // Catch:{ all -> 0x1fb9 }
            r2 = 4
            java.lang.Object[] r5 = new java.lang.Object[r2]
            int[] r2 = new int[r12]
            r5[r12] = r2
            int[] r2 = new int[r12]
            r8 = 2
            r5[r8] = r2
            int[] r9 = new int[r12]
            r11 = 3
            r5[r11] = r9
            r14 = r7[r12]
            int[] r14 = (int[]) r14
            r12 = r14[r10]
            r14 = r7[r11]
            int[] r14 = (int[]) r14
            r11 = r14[r10]
            r14 = r7[r8]
            int[] r14 = (int[]) r14
            r8 = r14[r10]
            r7 = r7[r10]
            java.lang.String[] r7 = (java.lang.String[]) r7
            int[] r9 = (int[]) r9
            r9[r10] = r11
            int[] r2 = (int[]) r2
            r2[r10] = r8
            r5[r10] = r7
            long r7 = android.os.SystemClock.elapsedRealtime()
            int r2 = (int) r7
            r7 = 466150850(0x1bc8e5c2, float:3.3235702E-22)
            r8 = r2 | r7
            int r8 = r8 * -859
            r9 = -1059150570(0xffffffffc0dea516, float:-6.957652)
            int r8 = r8 + r9
            int r9 = ~r2
            r7 = r7 | r9
            int r7 = ~r7
            r11 = -323502209(0xffffffffecb7bf7f, float:-1.7771019E27)
            r2 = r2 | r11
            int r2 = ~r2
            r2 = r2 | r7
            int r2 = r2 * 859
            int r2 = r2 + r8
            r7 = 212315466(0xca7ad4a, float:2.5834719E-31)
            r7 = r7 | r9
            int r7 = ~r7
            r8 = -535817675(0xffffffffe0101235, float:-4.1525673E19)
            r7 = r7 | r8
            r8 = 859(0x35b, float:1.204E-42)
            int r2 = android.support.v4.media.session.h.k(r7, r8, r2, r12)
            int r7 = r2 << 13
            r2 = r2 ^ r7
            int r7 = r2 >>> 17
            r2 = r2 ^ r7
            r7 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r7 = 1
            r5 = r5[r7]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x1428:
            r2 = -1482540161(0xffffffffa7a23b7f, float:-4.502854E-15)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x146b
            r5 = 0
            float r2 = android.util.TypedValue.complexToFraction(r10, r5, r5)
            r38 = 2000256849(0x77397f51, float:3.7623328E33)
            r39 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            int r35 = r2 + 24
            int r2 = android.text.TextUtils.getOffsetAfter(r13, r10)
            char r2 = (char) r2
            int r5 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r5 = r5 >> 16
            int r5 = r5 + 784
            r7 = 2
            byte r8 = (byte) r7
            r7 = 3
            int r9 = r8 + -3
            byte r7 = (byte) r9
            r9 = 1
            int r12 = r7 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r9]
            u(r8, r7, r11, r12)
            r7 = r12[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x146b:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            long r7 = r2.getLong(r5)
            int r2 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r2 == 0) goto L_0x1567
            int r2 = f10261l
            int r2 = r2 + 39
            int r5 = r2 % 128
            f10266r = r5
            r5 = 2
            int r2 = r2 % r5
            if (r2 != 0) goto L_0x14a2
            r11 = 1976(0x7b8, double:9.763E-321)
            long r7 = r7 ^ r11
            java.lang.Class r2 = java.lang.Class.forName(r0)
            java.lang.Class[] r5 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r5)
            r5 = 1
            java.lang.Object[] r9 = new java.lang.Object[r5]
            r5 = 0
            java.lang.Object r2 = r2.invoke(r5, r9)
            java.lang.Long r2 = (java.lang.Long) r2
            long r11 = r2.longValue()
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x1567
            goto L_0x14c0
        L_0x14a2:
            r11 = 1976(0x7b8, double:9.763E-321)
            long r7 = r7 + r11
            java.lang.Class r2 = java.lang.Class.forName(r0)
            java.lang.Class[] r5 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r5)
            java.lang.Object[] r5 = new java.lang.Object[r10]
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r5)
            java.lang.Long r2 = (java.lang.Long) r2
            long r11 = r2.longValue()
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x1567
        L_0x14c0:
            r2 = -1481616640(0xffffffffa7b05300, float:-4.89398E-15)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x1502
            r5 = 48
            int r2 = android.text.TextUtils.indexOf(r13, r5, r10)
            r5 = 25
            int r35 = r2 + 25
            int r2 = android.text.TextUtils.getCapsMode(r13, r10, r10)
            char r2 = (char) r2
            int r5 = android.text.TextUtils.getCapsMode(r13, r10, r10)
            int r5 = r5 + 784
            r7 = 3
            byte r8 = (byte) r7
            r7 = 4
            int r9 = r8 + -4
            byte r7 = (byte) r9
            r9 = 1
            int r12 = r7 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r9]
            u(r8, r7, r11, r12)
            r7 = r12[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = 1999312686(0x772b172e, float:3.4701285E33)
            r39 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x1502:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            java.lang.Object r2 = r2.get(r5)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r5 = 3
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r5 = 1
            int[] r8 = new int[r5]
            r7[r10] = r8
            int[] r8 = new int[r5]
            r7[r5] = r8
            int[] r9 = new int[r5]
            r11 = 2
            r7[r11] = r9
            r12 = r2[r5]
            int[] r12 = (int[]) r12
            r5 = r12[r10]
            r2 = r2[r11]
            int[] r2 = (int[]) r2
            r2 = r2[r10]
            int[] r8 = (int[]) r8
            r8[r10] = r5
            int[] r9 = (int[]) r9
            r9[r10] = r2
            int r2 = java.lang.Thread.activeCount()
            r5 = -1772453848(0xffffffff965a8028, float:-1.7650339E-25)
            r8 = r5 | r2
            int r8 = ~r8
            r9 = 1704689705(0x659b8029, float:9.179137E22)
            r8 = r8 | r9
            int r8 = r8 * 398
            r9 = -576503387(0xffffffffdda341a5, float:-1.47048314E18)
            int r8 = r8 + r9
            int r2 = ~r2
            r2 = r2 | r5
            int r2 = ~r2
            r5 = 1704689705(0x659b8029, float:9.179137E22)
            r2 = r2 | r5
            r5 = 398(0x18e, float:5.58E-43)
            r9 = -649976975(0xffffffffd9422371, float:-3.41531961E15)
            int r2 = android.support.v4.media.session.h.k(r2, r5, r8, r9)
            int r5 = r2 << 13
            r2 = r2 ^ r5
            int r5 = r2 >>> 17
            r2 = r2 ^ r5
            r5 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = r7[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x1564:
            r2 = 2
            goto L_0x1718
        L_0x1567:
            java.lang.Class r2 = java.lang.Class.forName(r1)
            java.lang.Class[] r5 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)
            r5 = 0
            java.lang.Object r2 = r2.invoke(r5, r5)
            android.content.Context r2 = (android.content.Context) r2
            if (r2 == 0) goto L_0x15a1
            boolean r5 = r2 instanceof android.content.ContextWrapper
            if (r5 == 0) goto L_0x159d
            int r5 = f10266r
            int r5 = r5 + 101
            int r7 = r5 % 128
            f10261l = r7
            r7 = 2
            int r5 = r5 % r7
            if (r5 != 0) goto L_0x1596
            r5 = r2
            android.content.ContextWrapper r5 = (android.content.ContextWrapper) r5
            android.content.Context r5 = r5.getBaseContext()
            if (r5 == 0) goto L_0x1594
            goto L_0x159d
        L_0x1594:
            r2 = 0
            goto L_0x15a1
        L_0x1596:
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            r2.getBaseContext()
            r0 = 0
            throw r0
        L_0x159d:
            android.content.Context r2 = r2.getApplicationContext()
        L_0x15a1:
            int r5 = android.view.KeyEvent.keyCodeFromString(r13)
            int r5 = -106 - r5
            byte r5 = (byte) r5
            r7 = -2009472943(0xffffffff8839e051, float:-5.5935095E-34)
            int r8 = android.view.View.resolveSize(r10, r10)
            int r36 = r8 + r7
            r7 = 0
            float r8 = android.graphics.PointF.length(r7, r7)
            int r8 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            int r37 = r8 + -60
            r7 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r13, r7, r10, r10)
            int r8 = r8 + -41
            short r7 = (short) r8
            r8 = -120820037(0xfffffffff8cc6ebb, float:-3.3171076E34)
            int r9 = android.view.View.MeasureSpec.getMode(r10)
            int r39 = r8 - r9
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            r35 = r5
            r38 = r7
            r40 = r9
            q(r35, r36, r37, r38, r39, r40)
            r5 = r9[r10]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            r7 = 5
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x11f9 }
            r7 = 144(0x90, float:2.02E-43)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x11f9 }
            r9 = 4
            r8[r9] = r7     // Catch:{ all -> 0x11f9 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x11f9 }
            r9 = 3
            r8[r9] = r7     // Catch:{ all -> 0x11f9 }
            r7 = -649976975(0xffffffffd9422371, float:-3.41531961E15)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x11f9 }
            r9 = 2
            r8[r9] = r7     // Catch:{ all -> 0x11f9 }
            r7 = 1
            r8[r7] = r5     // Catch:{ all -> 0x11f9 }
            r8[r10] = r2     // Catch:{ all -> 0x11f9 }
            r5 = -487019631(0xffffffffe2f8ab91, float:-2.2935776E21)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x11f9 }
            if (r5 != 0) goto L_0x165b
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r10)     // Catch:{ all -> 0x11f9 }
            int r35 = 23 - r5
            r5 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r5)     // Catch:{ all -> 0x11f9 }
            int r7 = r7 + -48
            char r5 = (char) r7     // Catch:{ all -> 0x11f9 }
            int r7 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x11f9 }
            int r7 = r7 >> 16
            int r7 = 784 - r7
            r9 = 2
            byte r11 = (byte) r9     // Catch:{ all -> 0x11f9 }
            r9 = 3
            int r12 = r11 + -3
            byte r9 = (byte) r12     // Catch:{ all -> 0x11f9 }
            r12 = 1
            int r14 = r9 + 1
            byte r14 = (byte) r14     // Catch:{ all -> 0x11f9 }
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ all -> 0x11f9 }
            u(r11, r9, r14, r15)     // Catch:{ all -> 0x11f9 }
            r9 = r15[r10]     // Catch:{ all -> 0x11f9 }
            r40 = r9
            java.lang.String r40 = (java.lang.String) r40     // Catch:{ all -> 0x11f9 }
            r9 = 5
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x11f9 }
            r11[r10] = r6     // Catch:{ all -> 0x11f9 }
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            r12 = 1
            r11[r12] = r9     // Catch:{ all -> 0x11f9 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x11f9 }
            r12 = 2
            r11[r12] = r9     // Catch:{ all -> 0x11f9 }
            r12 = 3
            r11[r12] = r9     // Catch:{ all -> 0x11f9 }
            r12 = 4
            r11[r12] = r9     // Catch:{ all -> 0x11f9 }
            r38 = 845410239(0x3263efbf, float:1.3267651E-8)
            r39 = 0
            r36 = r5
            r37 = r7
            r41 = r11
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x11f9 }
        L_0x165b:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x11f9 }
            r7 = 0
            java.lang.Object r5 = r5.invoke(r7, r8)     // Catch:{ all -> 0x11f9 }
            r7 = r5
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch:{ all -> 0x11f9 }
            if (r2 == 0) goto L_0x1564
            r2 = -1481616640(0xffffffffa7b05300, float:-4.89398E-15)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x16a5
            int r2 = android.text.TextUtils.indexOf(r13, r13, r10, r10)
            int r35 = r2 + 24
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r10, r10)
            char r2 = (char) r2
            int r5 = android.graphics.drawable.Drawable.resolveOpacity(r10, r10)
            int r5 = 784 - r5
            r8 = 3
            byte r9 = (byte) r8
            r8 = 4
            int r11 = r9 + -4
            byte r8 = (byte) r11
            r11 = 1
            int r12 = r8 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r14 = new java.lang.Object[r11]
            u(r9, r8, r12, r14)
            r8 = r14[r10]
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = 1999312686(0x772b172e, float:3.4701285E33)
            r39 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x16a5:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            r2.set(r5, r7)
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x1712 }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x1712 }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r8)     // Catch:{ Exception -> 0x1712 }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1712 }
            java.lang.Object r2 = r2.invoke(r5, r8)     // Catch:{ Exception -> 0x1712 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x1712 }
            long r8 = r2.longValue()     // Catch:{ Exception -> 0x1712 }
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r5 = -1482540161(0xffffffffa7a23b7f, float:-4.502854E-15)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x170a
            long r8 = android.os.Process.getElapsedCpuTime()
            r38 = 2000256849(0x77397f51, float:3.7623328E33)
            r39 = 0
            int r5 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            r8 = 25
            int r35 = 25 - r5
            r5 = 0
            float r8 = android.graphics.PointF.length(r5, r5)
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            char r5 = (char) r8
            int r8 = android.view.View.resolveSize(r10, r10)
            int r8 = 784 - r8
            r9 = 2
            byte r11 = (byte) r9
            r9 = 3
            int r12 = r11 + -3
            byte r9 = (byte) r12
            r12 = 1
            int r14 = r9 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r12]
            u(r11, r9, r14, r15)
            r9 = r15[r10]
            r40 = r9
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r5
            r37 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x170a:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r8 = 0
            r5.set(r8, r2)
            goto L_0x1564
        L_0x1712:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x1718:
            r5 = r7[r2]
            r2 = r5
            int[] r2 = (int[]) r2
            r2 = r2[r10]
            r8 = 1
            r9 = r7[r8]
            r11 = r9
            int[] r11 = (int[]) r11
            r11 = r11[r10]
            if (r11 != r2) goto L_0x178f
            int r2 = f10266r
            int r2 = r2 + r8
            int r2 = r2 % 128
            f10261l = r2
            int[] r2 = new int[r8]
            int[] r11 = new int[r8]
            int[] r12 = new int[r8]
            r14 = 3
            java.lang.Object[] r15 = new java.lang.Object[r14]
            r15[r10] = r2
            r15[r8] = r11
            r2 = 2
            r15[r2] = r12
            r7 = r7[r10]
            int[] r7 = (int[]) r7
            r7 = r7[r10]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r11 = r15[r8]
            int[] r11 = (int[]) r11
            r11[r10] = r9
            r8 = r15[r2]
            int[] r8 = (int[]) r8
            r8[r10] = r5
            long r8 = android.os.SystemClock.uptimeMillis()
            int r2 = (int) r8
            r5 = -1785309703(0xffffffff959655f9, float:-6.072016E-26)
            r5 = r5 | r2
            int r5 = ~r5
            r8 = 192599503(0xb7ad5cf, float:4.83091E-32)
            r5 = r5 | r8
            int r5 = r5 * -366
            r8 = 1464567913(0x574b8869, float:2.23786738E14)
            int r5 = r5 + r8
            r8 = -1610689025(0xffffffff9ffed5ff, float:-1.0792721E-19)
            r2 = r2 | r8
            int r2 = ~r2
            r8 = 17978825(0x11255c9, float:2.6877513E-38)
            r2 = r2 | r8
            r8 = 366(0x16e, float:5.13E-43)
            int r2 = android.support.v4.media.session.h.k(r2, r8, r5, r7)
            int r5 = r2 << 13
            r2 = r2 ^ r5
            int r5 = r2 >>> 17
            r2 = r2 ^ r5
            r5 = 5
            int r7 = r2 << 5
            r2 = r2 ^ r7
            r5 = r15[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
            goto L_0x185b
        L_0x178f:
            r2 = r2 ^ r11
            long r8 = (long) r2
            r11 = -2133399543998316544(0xe264a46b00000000, double:-9.509656358296525E165)
            long r8 = r8 ^ r11
            r2 = 2
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x1fb9 }
            r11 = -496589717(0xffffffffe266a46b, double:NaN)
            java.lang.Long r2 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x1fb9 }
            r11 = 1
            r5[r11] = r2     // Catch:{ all -> 0x1fb9 }
            java.lang.Long r2 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x1fb9 }
            r5[r10] = r2     // Catch:{ all -> 0x1fb9 }
            byte[] r2 = $$d     // Catch:{ all -> 0x1fb9 }
            r8 = 8
            byte r9 = r2[r8]     // Catch:{ all -> 0x1fb9 }
            int r8 = -r9
            byte r8 = (byte) r8     // Catch:{ all -> 0x1fb9 }
            int r9 = $$e     // Catch:{ all -> 0x1fb9 }
            r9 = r9 | 292(0x124, float:4.09E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x1fb9 }
            r11 = 5
            byte r12 = r2[r11]     // Catch:{ all -> 0x1fb9 }
            int r11 = -r12
            byte r11 = (byte) r11     // Catch:{ all -> 0x1fb9 }
            r12 = 1
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r8, r9, r11, r14)     // Catch:{ all -> 0x1fb9 }
            r8 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x1fb9 }
            r9 = 56
            byte r11 = r2[r9]     // Catch:{ all -> 0x1fb9 }
            r9 = 1
            int r11 = r11 - r9
            byte r9 = (byte) r11     // Catch:{ all -> 0x1fb9 }
            r11 = 111(0x6f, float:1.56E-43)
            byte r11 = r2[r11]     // Catch:{ all -> 0x1fb9 }
            int r11 = -r11
            short r11 = (short) r11     // Catch:{ all -> 0x1fb9 }
            r12 = 11
            byte r2 = r2[r12]     // Catch:{ all -> 0x1fb9 }
            int r2 = -r2
            byte r2 = (byte) r2     // Catch:{ all -> 0x1fb9 }
            r12 = 1
            java.lang.Object[] r14 = new java.lang.Object[r12]     // Catch:{ all -> 0x1fb9 }
            v(r9, r11, r2, r14)     // Catch:{ all -> 0x1fb9 }
            r2 = r14[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1fb9 }
            r9 = 2
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r9 = java.lang.Long.TYPE     // Catch:{ all -> 0x1fb9 }
            r11[r10] = r9     // Catch:{ all -> 0x1fb9 }
            r12 = 1
            r11[r12] = r9     // Catch:{ all -> 0x1fb9 }
            java.lang.reflect.Method r2 = r8.getMethod(r2, r11)     // Catch:{ all -> 0x1fb9 }
            r8 = 0
            r2.invoke(r8, r5)     // Catch:{ all -> 0x1fb9 }
            int[] r2 = new int[r12]
            int[] r5 = new int[r12]
            int[] r8 = new int[r12]
            r9 = 3
            java.lang.Object[] r11 = new java.lang.Object[r9]
            r11[r10] = r2
            r11[r12] = r5
            r2 = 2
            r11[r2] = r8
            r5 = r7[r10]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r8 = r7[r12]
            int[] r8 = (int[]) r8
            r8 = r8[r10]
            r7 = r7[r2]
            int[] r7 = (int[]) r7
            r7 = r7[r10]
            r9 = r11[r12]
            int[] r9 = (int[]) r9
            r9[r10] = r8
            r8 = r11[r2]
            int[] r8 = (int[]) r8
            r8[r10] = r7
            long r7 = android.os.SystemClock.elapsedRealtime()
            int r2 = (int) r7
            int r7 = ~r2
            r8 = -1252254692(0xffffffffb55c1c1c, float:-8.199729E-7)
            r7 = r7 | r8
            int r7 = ~r7
            r9 = 1084448769(0x40a36001, float:5.105469)
            r7 = r7 | r9
            int r7 = r7 * -245
            r9 = 2145933690(0x7fe8597a, float:NaN)
            int r7 = r7 + r9
            r2 = r2 | r8
            int r2 = ~r2
            int r8 = r2 * -245
            int r8 = r8 + r7
            r7 = 245(0xf5, float:3.43E-43)
            r9 = 725654514(0x2b409bf2, float:6.842852E-13)
            r2 = r2 | r9
            int r2 = android.support.v4.media.session.h.k(r2, r7, r8, r5)
            int r5 = r2 << 13
            r2 = r2 ^ r5
            int r5 = r2 >>> 17
            r2 = r2 ^ r5
            r5 = 5
            int r7 = r2 << 5
            r2 = r2 ^ r7
            r5 = r11[r10]
            int[] r5 = (int[]) r5
            r5[r10] = r2
        L_0x185b:
            r2 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x189d
            long r7 = android.widget.ExpandableListView.getPackedPositionForGroup(r10)
            r38 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r39 = 0
            int r2 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            int r35 = r2 + 24
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r2 = r2 >> 16
            char r2 = (char) r2
            long r7 = android.widget.ExpandableListView.getPackedPositionForChild(r10, r10)
            int r5 = (r7 > r24 ? 1 : (r7 == r24 ? 0 : -1))
            int r5 = r5 + 618
            byte r7 = (byte) r10
            r8 = 1
            int r9 = r7 + -1
            byte r9 = (byte) r9
            int r12 = r9 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r8]
            u(r7, r9, r11, r12)
            r7 = r12[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x189d:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            long r7 = r2.getLong(r5)
            int r2 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r2 == 0) goto L_0x1980
            r11 = 1935(0x78f, double:9.56E-321)
            long r7 = r7 + r11
            java.lang.Class r2 = java.lang.Class.forName(r0)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r2 = r2.invoke(r5, r9)
            java.lang.Long r2 = (java.lang.Long) r2
            long r11 = r2.longValue()
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x1980
            r2 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x1903
            int r2 = android.text.TextUtils.indexOf(r13, r13)
            int r35 = r2 + 24
            int r2 = android.view.View.combineMeasuredStates(r10, r10)
            char r2 = (char) r2
            int r5 = android.widget.ExpandableListView.getPackedPositionGroup(r24)
            int r5 = 617 - r5
            r7 = 2
            byte r8 = (byte) r7
            r7 = 3
            int r9 = r8 + -3
            byte r7 = (byte) r9
            r9 = 1
            int r12 = r7 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r9]
            u(r8, r7, r11, r12)
            r7 = r12[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r39 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x1903:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            java.lang.Object r2 = r2.get(r5)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r5 = 4
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r5 = 1
            int[] r8 = new int[r5]
            r7[r5] = r8
            int[] r9 = new int[r5]
            r11 = 2
            r7[r11] = r9
            int[] r9 = new int[r5]
            r11 = 3
            r7[r11] = r9
            r12 = r2[r5]
            int[] r12 = (int[]) r12
            r5 = r12[r10]
            r12 = r2[r11]
            int[] r12 = (int[]) r12
            r11 = r12[r10]
            r2 = r2[r10]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r8 = (int[]) r8
            r8[r10] = r5
            int[] r9 = (int[]) r9
            r9[r10] = r11
            r7[r10] = r2
            int r2 = java.lang.Thread.activeCount()
            r5 = -1575105(0xffffffffffe7f73f, float:NaN)
            int r8 = ~r2
            r5 = r5 | r8
            int r5 = ~r5
            r8 = 1335753983(0x4f9dfcff, float:5.3012065E9)
            r8 = r8 | r2
            int r8 = ~r8
            r5 = r5 | r8
            int r5 = r5 * -272
            r8 = -625537681(0xffffffffdab70d6f, float:-2.57623456E16)
            int r5 = r5 + r8
            r8 = -136080582(0xfffffffff7e3933a, float:-9.231543E33)
            r8 = r8 | r2
            int r8 = ~r8
            r9 = 134505477(0x8046405, float:3.9839877E-34)
            r8 = r8 | r9
            int r8 = r8 * -272
            int r8 = r8 + r5
            r5 = 136080581(0x81c6cc5, float:4.70724E-34)
            r2 = r2 | r5
            int r2 = ~r2
            r5 = 1201248506(0x479998fa, float:78641.95)
            r2 = r2 | r5
            r5 = 272(0x110, float:3.81E-43)
            r9 = 1660578995(0x62fa6cb3, float:2.3097593E21)
            int r2 = android.support.v4.media.session.h.k(r2, r5, r8, r9)
            int r5 = r2 << 13
            r2 = r2 ^ r5
            int r5 = r2 >>> 17
            r2 = r2 ^ r5
            r5 = 5
            int r8 = r2 << 5
            r2 = r2 ^ r8
            r5 = 2
            r8 = r7[r5]
            int[] r8 = (int[]) r8
            r8[r10] = r2
        L_0x197d:
            r2 = 3
            goto L_0x1aa9
        L_0x1980:
            r5 = 2
            r2 = 3
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x11f9 }
            r2 = 1660578995(0x62fa6cb3, float:2.3097593E21)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x11f9 }
            r7[r5] = r2     // Catch:{ all -> 0x11f9 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x11f9 }
            r5 = 1
            r7[r5] = r2     // Catch:{ all -> 0x11f9 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x11f9 }
            r7[r10] = r2     // Catch:{ all -> 0x11f9 }
            r2 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x11f9 }
            if (r2 != 0) goto L_0x19ef
            float r2 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x11f9 }
            r5 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            int r35 = r2 + 24
            long r8 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x11f9 }
            int r2 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            r5 = -1
            int r2 = r2 + r5
            char r2 = (char) r2     // Catch:{ all -> 0x11f9 }
            int r5 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x11f9 }
            r8 = 8
            int r5 = r5 >> r8
            int r5 = r5 + 617
            r8 = 2
            byte r9 = (byte) r8     // Catch:{ all -> 0x11f9 }
            r8 = 3
            int r11 = r9 + -3
            byte r8 = (byte) r11     // Catch:{ all -> 0x11f9 }
            r11 = 1
            int r12 = r8 + 1
            byte r12 = (byte) r12     // Catch:{ all -> 0x11f9 }
            java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ all -> 0x11f9 }
            u(r9, r8, r12, r14)     // Catch:{ all -> 0x11f9 }
            r8 = r14[r10]     // Catch:{ all -> 0x11f9 }
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40     // Catch:{ all -> 0x11f9 }
            r8 = 3
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x11f9 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x11f9 }
            r9[r10] = r8     // Catch:{ all -> 0x11f9 }
            r11 = 1
            r9[r11] = r8     // Catch:{ all -> 0x11f9 }
            r11 = 2
            r9[r11] = r8     // Catch:{ all -> 0x11f9 }
            r38 = 89278354(0x5524792, float:9.887298E-36)
            r39 = 0
            r36 = r2
            r37 = r5
            r41 = r9
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x11f9 }
        L_0x19ef:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x11f9 }
            r5 = 0
            java.lang.Object r2 = r2.invoke(r5, r7)     // Catch:{ all -> 0x11f9 }
            r7 = r2
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch:{ all -> 0x11f9 }
            r2 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x1a3c
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r2 = (byte) r2
            r5 = 25
            int r35 = r2 + 25
            int r2 = android.text.TextUtils.indexOf(r13, r13, r10, r10)
            char r2 = (char) r2
            long r8 = android.os.SystemClock.elapsedRealtime()
            r38 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r39 = 0
            int r5 = (r8 > r24 ? 1 : (r8 == r24 ? 0 : -1))
            int r5 = r5 + 616
            r8 = 2
            byte r9 = (byte) r8
            r8 = 3
            int r11 = r9 + -3
            byte r8 = (byte) r11
            r11 = 1
            int r12 = r8 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r14 = new java.lang.Object[r11]
            u(r9, r8, r12, r14)
            r8 = r14[r10]
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x1a3c:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            r2.set(r5, r7)
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x1fdb }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x1fdb }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r8)     // Catch:{ Exception -> 0x1fdb }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1fdb }
            java.lang.Object r2 = r2.invoke(r5, r8)     // Catch:{ Exception -> 0x1fdb }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x1fdb }
            long r8 = r2.longValue()     // Catch:{ Exception -> 0x1fdb }
            java.lang.Long r2 = java.lang.Long.valueOf(r8)
            r5 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x1aa1
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r5 = (byte) r5
            r8 = 25
            int r35 = r5 + 25
            r5 = 48
            char r8 = android.text.AndroidCharacter.getMirror(r5)
            int r14 = 48 - r8
            char r5 = (char) r14
            long r8 = android.os.SystemClock.currentThreadTimeMillis()
            r38 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r39 = 0
            int r11 = (r8 > r22 ? 1 : (r8 == r22 ? 0 : -1))
            int r8 = r11 + 616
            byte r9 = (byte) r10
            r11 = 1
            int r12 = r9 + -1
            byte r12 = (byte) r12
            int r14 = r12 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r11]
            u(r9, r12, r14, r15)
            r9 = r15[r10]
            r40 = r9
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r36 = r5
            r37 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x1aa1:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r8 = 0
            r5.set(r8, r2)
            goto L_0x197d
        L_0x1aa9:
            r5 = r7[r2]
            int[] r5 = (int[]) r5
            r2 = r5[r10]
            r5 = 1
            r8 = r7[r5]
            int[] r8 = (int[]) r8
            r8 = r8[r10]
            if (r8 != r2) goto L_0x1fc3
            r2 = 4
            java.lang.Object[] r8 = new java.lang.Object[r2]
            int[] r2 = new int[r5]
            r8[r5] = r2
            int[] r9 = new int[r5]
            r11 = 2
            r8[r11] = r9
            int[] r9 = new int[r5]
            r12 = 3
            r8[r12] = r9
            r14 = r7[r11]
            int[] r14 = (int[]) r14
            r11 = r14[r10]
            r14 = r7[r5]
            int[] r14 = (int[]) r14
            r5 = r14[r10]
            r14 = r7[r12]
            int[] r14 = (int[]) r14
            r12 = r14[r10]
            r7 = r7[r10]
            java.lang.String[] r7 = (java.lang.String[]) r7
            int[] r2 = (int[]) r2
            r2[r10] = r5
            int[] r9 = (int[]) r9
            r9[r10] = r12
            r8[r10] = r7
            long r14 = android.os.SystemClock.uptimeMillis()
            int r2 = (int) r14
            int r5 = ~r2
            r7 = 752401058(0x2cd8baa2, float:6.1598096E-12)
            r7 = r7 | r5
            int r7 = ~r7
            r9 = 33898781(0x205411d, float:9.789983E-38)
            r7 = r7 | r9
            r9 = 184(0xb8, float:2.58E-43)
            int r7 = r7 * 184
            r12 = 2087595351(0x7c6e2d57, float:4.946745E36)
            int r7 = r7 + r12
            r12 = 201371810(0xc00b0a2, float:9.913915E-32)
            r2 = r2 | r12
            int r2 = r2 * -184
            int r2 = r2 + r7
            r7 = -584928030(0xffffffffdd22b4e2, float:-7.3276526E17)
            r5 = r5 | r7
            int r5 = ~r5
            int r2 = android.support.v4.media.session.h.k(r5, r9, r2, r11)
            int r5 = r2 << 13
            r2 = r2 ^ r5
            int r5 = r2 >>> 17
            r2 = r2 ^ r5
            r5 = 5
            int r7 = r2 << 5
            r2 = r2 ^ r7
            r5 = 2
            r7 = r8[r5]
            int[] r7 = (int[]) r7
            r7[r10] = r2
            int r2 = f10266r
            r7 = 3
            int r2 = r2 + r7
            int r7 = r2 % 128
            f10261l = r7
            int r2 = r2 % r5
            if (r2 == 0) goto L_0x1b6f
            r0 = -1931538801(0xffffffff8cdf0e8f, float:-3.4367352E-31)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1b68
            int r0 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r0 = (byte) r0
            r1 = 25
            int r2 = r0 + 25
            long r0 = android.os.SystemClock.elapsedRealtime()
            r5 = 1547979425(0x5c444aa1, float:2.21004603E17)
            r6 = 0
            int r3 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
            r0 = -1
            int r3 = r3 + r0
            char r3 = (char) r3
            int r0 = android.view.View.resolveSizeAndState(r10, r10, r10)
            int r4 = 546 - r0
            byte r0 = (byte) r10
            r1 = 1
            int r7 = r0 + -1
            byte r7 = (byte) r7
            int r12 = r7 + 1
            byte r8 = (byte) r12
            java.lang.Object[] r1 = new java.lang.Object[r1]
            u(r0, r7, r8, r1)
            r0 = r1[r10]
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            r8 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r2, r3, r4, r5, r6, r7, r8)
        L_0x1b68:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r1 = 0
            r0.getLong(r1)
            throw r1
        L_0x1b6f:
            r2 = -1931538801(0xffffffff8cdf0e8f, float:-3.4367352E-31)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x1bad
            int r2 = android.graphics.Color.argb(r10, r10, r10, r10)
            int r35 = 24 - r2
            int r2 = android.view.View.resolveSize(r10, r10)
            char r2 = (char) r2
            int r5 = android.os.Process.myPid()
            int r5 = r5 >> 22
            int r5 = r5 + 546
            byte r7 = (byte) r10
            r8 = 1
            int r9 = r7 + -1
            byte r9 = (byte) r9
            int r12 = r9 + 1
            byte r11 = (byte) r12
            java.lang.Object[] r12 = new java.lang.Object[r8]
            u(r7, r9, r11, r12)
            r7 = r12[r10]
            r40 = r7
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = 1547979425(0x5c444aa1, float:2.21004603E17)
            r39 = 0
            r36 = r2
            r37 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x1bad:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r5 = 0
            long r7 = r2.getLong(r5)
            int r2 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r2 == 0) goto L_0x1c84
            r11 = 1937(0x791, double:9.57E-321)
            long r7 = r7 + r11
            java.lang.Class r2 = java.lang.Class.forName(r0)
            java.lang.Class[] r9 = new java.lang.Class[r10]
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r9)
            java.lang.Object[] r9 = new java.lang.Object[r10]
            java.lang.Object r2 = r2.invoke(r5, r9)
            java.lang.Long r2 = (java.lang.Long) r2
            long r11 = r2.longValue()
            int r2 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x1c84
            r0 = -1928768238(0xffffffff8d095512, float:-4.2318784E-31)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1c13
            int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r0 = r0 >> 24
            int r1 = r0 + 24
            int r0 = android.view.ViewConfiguration.getTouchSlop()
            r2 = 8
            int r0 = r0 >> r2
            char r2 = (char) r0
            int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r0 = r0 >> 24
            int r3 = 546 - r0
            r0 = 3
            byte r4 = (byte) r0
            r0 = 4
            int r5 = r4 + -4
            byte r0 = (byte) r5
            r5 = 1
            int r12 = r0 + 1
            byte r6 = (byte) r12
            java.lang.Object[] r7 = new java.lang.Object[r5]
            u(r4, r0, r6, r7)
            r0 = r7[r10]
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            r7 = 0
            r4 = 1569853756(0x5d92113c, float:1.31565747E18)
            r5 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r1, r2, r3, r4, r5, r6, r7)
        L_0x1c13:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 5
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r1 = 1
            int[] r3 = new int[r1]
            r2[r10] = r3
            int[] r4 = new int[r1]
            r2[r1] = r4
            int[] r5 = new int[r1]
            r6 = 4
            r2[r6] = r5
            r5 = r0[r1]
            int[] r5 = (int[]) r5
            r1 = r5[r10]
            r5 = r0[r10]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r6 = 2
            r7 = r0[r6]
            java.util.List r7 = (java.util.List) r7
            r8 = 3
            r0 = r0[r8]
            java.util.List r0 = (java.util.List) r0
            int[] r4 = (int[]) r4
            r4[r10] = r1
            int[] r3 = (int[]) r3
            r3[r10] = r5
            r2[r6] = r7
            r2[r8] = r0
            long r0 = android.os.SystemClock.uptimeMillis()
            int r1 = (int) r0
            r0 = -51413059(0xfffffffffcef7fbd, float:-9.948398E36)
            int r3 = ~r1
            r0 = r0 | r3
            int r0 = ~r0
            r3 = 2174256(0x212d30, float:3.046782E-39)
            r0 = r0 | r3
            int r0 = r0 * -591
            r3 = 1654570894(0x629ebf8e, float:1.4641943E21)
            int r0 = r0 + r3
            r3 = -51413059(0xfffffffffcef7fbd, float:-9.948398E36)
            r1 = r1 | r3
            r3 = 591(0x24f, float:8.28E-43)
            r4 = 881598906(0x348c21ba, float:2.610157E-7)
            int r0 = android.support.v4.media.session.h.k(r1, r3, r0, r4)
            int r1 = r0 << 13
            r0 = r0 ^ r1
            int r1 = r0 >>> 17
            r0 = r0 ^ r1
            r1 = 5
            int r3 = r0 << 5
            r0 = r0 ^ r3
            r1 = 4
            r3 = r2[r1]
            int[] r3 = (int[]) r3
            r3[r10] = r0
            goto L_0x1dd8
        L_0x1c84:
            java.lang.Class r1 = java.lang.Class.forName(r1)
            java.lang.Class[] r2 = new java.lang.Class[r10]
            java.lang.reflect.Method r1 = r1.getMethod(r4, r2)
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r2)
            android.content.Context r1 = (android.content.Context) r1
            if (r1 == 0) goto L_0x1cbb
            int r2 = f10261l
            int r4 = r2 + 29
            int r4 = r4 % 128
            f10266r = r4
            boolean r4 = r1 instanceof android.content.ContextWrapper
            if (r4 != 0) goto L_0x1ca4
            goto L_0x1cb7
        L_0x1ca4:
            int r2 = r2 + 59
            int r4 = r2 % 128
            f10266r = r4
            r4 = 2
            int r2 = r2 % r4
            if (r2 == 0) goto L_0x1cbf
            r2 = r1
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            if (r2 == 0) goto L_0x1cbd
        L_0x1cb7:
            android.content.Context r1 = r1.getApplicationContext()
        L_0x1cbb:
            r2 = 4
            goto L_0x1cc6
        L_0x1cbd:
            r1 = 0
            goto L_0x1cbb
        L_0x1cbf:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            r1.getBaseContext()
            r0 = 0
            throw r0
        L_0x1cc6:
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x1fc1 }
            r2 = 881598906(0x348c21ba, float:2.610157E-7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x1fc1 }
            r5 = 3
            r4[r5] = r2     // Catch:{ all -> 0x1fc1 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x1fc1 }
            r5 = 2
            r4[r5] = r2     // Catch:{ all -> 0x1fc1 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x1fc1 }
            r5 = 1
            r4[r5] = r2     // Catch:{ all -> 0x1fc1 }
            r4[r10] = r1     // Catch:{ all -> 0x1fc1 }
            byte[] r1 = $$d     // Catch:{ all -> 0x1fc1 }
            r2 = 8
            byte r5 = r1[r2]     // Catch:{ all -> 0x1fc1 }
            int r2 = -r5
            byte r2 = (byte) r2     // Catch:{ all -> 0x1fc1 }
            r5 = r2 | 316(0x13c, float:4.43E-43)
            short r5 = (short) r5     // Catch:{ all -> 0x1fc1 }
            r7 = 56
            byte r8 = r1[r7]     // Catch:{ all -> 0x1fc1 }
            r7 = 1
            int r8 = r8 - r7
            byte r8 = (byte) r8     // Catch:{ all -> 0x1fc1 }
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x1fc1 }
            v(r2, r5, r8, r9)     // Catch:{ all -> 0x1fc1 }
            r2 = r9[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x1fc1 }
            r5 = 56
            byte r5 = r1[r5]     // Catch:{ all -> 0x1fc1 }
            byte r5 = (byte) r5     // Catch:{ all -> 0x1fc1 }
            r7 = 90
            short r7 = (short) r7     // Catch:{ all -> 0x1fc1 }
            r8 = 11
            byte r1 = r1[r8]     // Catch:{ all -> 0x1fc1 }
            int r1 = -r1
            byte r1 = (byte) r1     // Catch:{ all -> 0x1fc1 }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x1fc1 }
            v(r5, r7, r1, r9)     // Catch:{ all -> 0x1fc1 }
            r1 = r9[r10]     // Catch:{ all -> 0x1fc1 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x1fc1 }
            r5 = 4
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ all -> 0x1fc1 }
            r7[r10] = r6     // Catch:{ all -> 0x1fc1 }
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x1fc1 }
            r6 = 1
            r7[r6] = r5     // Catch:{ all -> 0x1fc1 }
            r6 = 2
            r7[r6] = r5     // Catch:{ all -> 0x1fc1 }
            r6 = 3
            r7[r6] = r5     // Catch:{ all -> 0x1fc1 }
            java.lang.reflect.Method r1 = r2.getMethod(r1, r7)     // Catch:{ all -> 0x1fc1 }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r4)     // Catch:{ all -> 0x1fc1 }
            r2 = r1
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x1fc1 }
            r1 = -1928768238(0xffffffff8d095512, float:-4.2318784E-31)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)
            if (r1 != 0) goto L_0x1d79
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            int r35 = r1 + 24
            int r1 = android.view.KeyEvent.getMaxKeyCode()
            int r1 = r1 >> 16
            char r1 = (char) r1
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()
            int r4 = r4 >> 16
            int r4 = r4 + 546
            r5 = 3
            byte r6 = (byte) r5
            r5 = 4
            int r7 = r6 + -4
            byte r5 = (byte) r7
            r7 = 1
            int r12 = r5 + 1
            byte r8 = (byte) r12
            java.lang.Object[] r9 = new java.lang.Object[r7]
            u(r6, r5, r8, r9)
            r5 = r9[r10]
            r40 = r5
            java.lang.String r40 = (java.lang.String) r40
            r41 = 0
            r38 = 1569853756(0x5d92113c, float:1.31565747E18)
            r39 = 0
            r36 = r1
            r37 = r4
            java.lang.Object r1 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)
        L_0x1d79:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r4 = 0
            r1.set(r4, r2)
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x1fbb }
            java.lang.Class[] r1 = new java.lang.Class[r10]     // Catch:{ Exception -> 0x1fbb }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r3, r1)     // Catch:{ Exception -> 0x1fbb }
            java.lang.Object[] r1 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1fbb }
            java.lang.Object r0 = r0.invoke(r4, r1)     // Catch:{ Exception -> 0x1fbb }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x1fbb }
            long r0 = r0.longValue()     // Catch:{ Exception -> 0x1fbb }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = -1931538801(0xffffffff8cdf0e8f, float:-3.4367352E-31)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)
            if (r1 != 0) goto L_0x1dd2
            int r1 = android.os.Process.getThreadPriority(r10)
            int r1 = r1 + 20
            r3 = 6
            int r1 = r1 >> r3
            int r3 = r1 + 24
            int r1 = android.view.View.resolveSize(r10, r10)
            char r4 = (char) r1
            int r1 = android.view.View.getDefaultSize(r10, r10)
            int r5 = 546 - r1
            byte r1 = (byte) r10
            r6 = 1
            int r7 = r1 + -1
            byte r7 = (byte) r7
            int r12 = r7 + 1
            byte r8 = (byte) r12
            java.lang.Object[] r9 = new java.lang.Object[r6]
            u(r1, r7, r8, r9)
            r1 = r9[r10]
            r8 = r1
            java.lang.String r8 = (java.lang.String) r8
            r9 = 0
            r6 = 1547979425(0x5c444aa1, float:2.21004603E17)
            r7 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r3, r4, r5, r6, r7, r8, r9)
        L_0x1dd2:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r3 = 0
            r1.set(r3, r0)
        L_0x1dd8:
            r0 = r2[r10]
            int[] r0 = (int[]) r0
            r0 = r0[r10]
            r1 = 1
            r3 = r2[r1]
            int[] r3 = (int[]) r3
            r3 = r3[r10]
            if (r3 != r0) goto L_0x1e62
            r4 = 5
            java.lang.Object[] r0 = new java.lang.Object[r4]
            int[] r3 = new int[r1]
            r0[r10] = r3
            int[] r4 = new int[r1]
            r0[r1] = r4
            int[] r5 = new int[r1]
            r6 = 4
            r0[r6] = r5
            r5 = r2[r6]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r1 = r2[r1]
            int[] r1 = (int[]) r1
            r1 = r1[r10]
            r6 = r2[r10]
            int[] r6 = (int[]) r6
            r6 = r6[r10]
            r7 = 2
            r8 = r2[r7]
            java.util.List r8 = (java.util.List) r8
            r9 = 3
            r2 = r2[r9]
            java.util.List r2 = (java.util.List) r2
            int[] r4 = (int[]) r4
            r4[r10] = r1
            int[] r3 = (int[]) r3
            r3[r10] = r6
            r0[r7] = r8
            r0[r9] = r2
            long r1 = android.os.SystemClock.elapsedRealtime()
            int r2 = (int) r1
            r1 = -59552111(0xfffffffffc734e91, float:-5.0532866E36)
            r3 = r1 | r2
            int r3 = ~r3
            r4 = 9179212(0x8c104c, float:1.2862816E-38)
            r3 = r3 | r4
            r4 = -10313309(0xffffffffff62a1a3, float:-3.012448E38)
            r4 = r4 | r2
            int r4 = ~r4
            r3 = r3 | r4
            int r3 = r3 * -754
            r4 = 1188157175(0x46d1d6f7, float:26859.482)
            int r3 = r3 + r4
            r4 = -9179213(0xffffffffff73efb3, float:-3.24247E38)
            r4 = r4 | r2
            int r4 = ~r4
            int r2 = ~r2
            r6 = -1134097(0xffffffffffeeb1ef, float:NaN)
            r6 = r6 | r2
            int r6 = ~r6
            r4 = r4 | r6
            int r4 = r4 * -754
            int r4 = r4 + r3
            r3 = 754(0x2f2, float:1.057E-42)
            r1 = r1 | r2
            int r1 = android.support.v4.media.session.h.k(r1, r3, r4, r5)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            r2 = 5
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 4
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r10] = r1
            return
        L_0x1e62:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x11f9 }
            r5[r10] = r2     // Catch:{ all -> 0x11f9 }
            r4 = 1978288609(0x75ea49e1, float:5.9399214E32)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x11f9 }
            if (r4 != 0) goto L_0x1ea2
            int r4 = android.text.TextUtils.getOffsetAfter(r13, r10)     // Catch:{ all -> 0x11f9 }
            int r35 = r4 + 24
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x11f9 }
            int r4 = r4 >> 16
            int r4 = 14782 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x11f9 }
            int r6 = android.graphics.Color.red(r10)     // Catch:{ all -> 0x11f9 }
            int r6 = 3071 - r6
            java.lang.String r40 = "c"
            r7 = 1
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch:{ all -> 0x11f9 }
            java.lang.Class<java.lang.Object[]> r7 = java.lang.Object[].class
            r8[r10] = r7     // Catch:{ all -> 0x11f9 }
            r38 = -1519317553(0xffffffffa5710dcf, float:-2.0908096E-16)
            r39 = 0
            r36 = r4
            r37 = r6
            r41 = r8
            java.lang.Object r4 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x11f9 }
        L_0x1ea2:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x11f9 }
            r6 = 0
            java.lang.Object r4 = r4.invoke(r6, r5)     // Catch:{ all -> 0x11f9 }
            r1.add(r4)
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x11f9 }
            r5[r10] = r2     // Catch:{ all -> 0x11f9 }
            r4 = -2097823969(0xffffffff82f5bf1f, float:-3.6109213E-37)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x11f9 }
            if (r4 != 0) goto L_0x1ee7
            long r6 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x11f9 }
            int r4 = (r6 > r24 ? 1 : (r6 == r24 ? 0 : -1))
            int r35 = r4 + 23
            int r4 = android.view.KeyEvent.normalizeMetaState(r10)     // Catch:{ all -> 0x11f9 }
            int r4 = 14782 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x11f9 }
            int r6 = android.view.MotionEvent.axisFromString(r13)     // Catch:{ all -> 0x11f9 }
            int r6 = r6 + 3072
            java.lang.String r40 = "e"
            r7 = 1
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch:{ all -> 0x11f9 }
            java.lang.Class<java.lang.Object[]> r7 = java.lang.Object[].class
            r8[r10] = r7     // Catch:{ all -> 0x11f9 }
            r38 = 1383004977(0x526efb31, float:2.56604127E11)
            r39 = 0
            r36 = r4
            r37 = r6
            r41 = r8
            java.lang.Object r4 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x11f9 }
        L_0x1ee7:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x11f9 }
            r6 = 0
            java.lang.Object r4 = r4.invoke(r6, r5)     // Catch:{ all -> 0x11f9 }
            r1.add(r4)
            r0 = r0 ^ r3
            long r0 = (long) r0
            r3 = -4053451784478261248(0xc7bf3f1400000000, double:-4.153358821961216E37)
            long r0 = r0 ^ r3
            r3 = 2
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x1fb9 }
            r5 = -943767780(0xffffffffc7bf3f1c, double:NaN)
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x1fb9 }
            r5 = 1
            r4[r5] = r3     // Catch:{ all -> 0x1fb9 }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch:{ all -> 0x1fb9 }
            r4[r10] = r0     // Catch:{ all -> 0x1fb9 }
            byte[] r0 = $$d     // Catch:{ all -> 0x1fb9 }
            r1 = 8
            byte r3 = r0[r1]     // Catch:{ all -> 0x1fb9 }
            int r1 = -r3
            byte r1 = (byte) r1     // Catch:{ all -> 0x1fb9 }
            r3 = 337(0x151, float:4.72E-43)
            short r3 = (short) r3     // Catch:{ all -> 0x1fb9 }
            r5 = 5
            byte r6 = r0[r5]     // Catch:{ all -> 0x1fb9 }
            int r5 = -r6
            byte r5 = (byte) r5     // Catch:{ all -> 0x1fb9 }
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x1fb9 }
            v(r1, r3, r5, r7)     // Catch:{ all -> 0x1fb9 }
            r1 = r7[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x1fb9 }
            r3 = 8
            byte r3 = r0[r3]     // Catch:{ all -> 0x1fb9 }
            int r3 = -r3
            byte r3 = (byte) r3     // Catch:{ all -> 0x1fb9 }
            r5 = r3 | 33
            short r5 = (short) r5     // Catch:{ all -> 0x1fb9 }
            r6 = 11
            byte r0 = r0[r6]     // Catch:{ all -> 0x1fb9 }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x1fb9 }
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x1fb9 }
            v(r3, r5, r0, r7)     // Catch:{ all -> 0x1fb9 }
            r0 = r7[r10]     // Catch:{ all -> 0x1fb9 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x1fb9 }
            r3 = 2
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ all -> 0x1fb9 }
            java.lang.Class r3 = java.lang.Long.TYPE     // Catch:{ all -> 0x1fb9 }
            r5[r10] = r3     // Catch:{ all -> 0x1fb9 }
            r6 = 1
            r5[r6] = r3     // Catch:{ all -> 0x1fb9 }
            java.lang.reflect.Method r0 = r1.getMethod(r0, r5)     // Catch:{ all -> 0x1fb9 }
            r1 = 0
            r0.invoke(r1, r4)     // Catch:{ all -> 0x1fb9 }
            r0 = 5
            java.lang.Object[] r1 = new java.lang.Object[r0]
            int[] r0 = new int[r6]
            r1[r10] = r0
            int[] r3 = new int[r6]
            r1[r6] = r3
            int[] r4 = new int[r6]
            r5 = 4
            r1[r5] = r4
            r4 = r2[r5]
            int[] r4 = (int[]) r4
            r4 = r4[r10]
            r5 = r2[r6]
            int[] r5 = (int[]) r5
            r5 = r5[r10]
            r6 = r2[r10]
            int[] r6 = (int[]) r6
            r6 = r6[r10]
            r7 = 2
            r8 = r2[r7]
            java.util.List r8 = (java.util.List) r8
            r9 = 3
            r2 = r2[r9]
            java.util.List r2 = (java.util.List) r2
            int[] r3 = (int[]) r3
            r3[r10] = r5
            int[] r0 = (int[]) r0
            r0[r10] = r6
            r1[r7] = r8
            r1[r9] = r2
            int r0 = java.lang.Thread.activeCount()
            int r0 = ~r0
            r2 = 571266932(0x220cd774, float:1.9087598E-18)
            r0 = r0 | r2
            int r2 = r0 * 495
            r3 = 575582548(0x224eb154, float:2.8012083E-18)
            int r2 = r2 + r3
            r3 = 536892180(0x20005314, float:1.086951E-19)
            int r0 = ~r0
            r0 = r0 | r3
            r3 = 495(0x1ef, float:6.94E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r3, r2, r4)
            int r2 = r0 << 13
            r0 = r0 ^ r2
            int r2 = r0 >>> 17
            r0 = r0 ^ r2
            r2 = 5
            int r2 = r0 << 5
            r0 = r0 ^ r2
            r2 = 4
            r1 = r1[r2]
            int[] r1 = (int[]) r1
            r1[r10] = r0
            return
        L_0x1fb9:
            r0 = move-exception
            goto L_0x1ff5
        L_0x1fbb:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x1fc1:
            r0 = move-exception
            goto L_0x1ffd
        L_0x1fc3:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r7[r10]
            java.lang.String[] r1 = (java.lang.String[]) r1
            if (r1 == 0) goto L_0x1fd9
        L_0x1fce:
            int r2 = r1.length
            if (r10 >= r2) goto L_0x1fd9
            r2 = r1[r10]
            r0.add(r2)
            r2 = 1
            int r10 = r10 + r2
            goto L_0x1fce
        L_0x1fd9:
            r0 = 0
            throw r0
        L_0x1fdb:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x1fe1:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x1fe7:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x1fee
            throw r1
        L_0x1fee:
            throw r0
        L_0x1fef:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x1ff5:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x1ffc
            throw r1
        L_0x1ffc:
            throw r0
        L_0x1ffd:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x2004
            throw r1
        L_0x2004:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.h():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0074, code lost:
        if (com.facetec.sdk.cp.c(f10254d) == false) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x007d, code lost:
        if (com.facetec.sdk.cp.c(f10254d) != true) goto L_0x007f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void i() {
        /*
            boolean r0 = f10257g
            if (r0 != 0) goto L_0x0081
            java.lang.String[] r0 = android.os.Build.SUPPORTED_ABIS
            int r1 = r0.length
            r2 = 0
            r3 = 0
        L_0x0009:
            r4 = 1
            if (r3 >= r1) goto L_0x0054
            r5 = r0[r3]
            java.lang.String r5 = r5.toLowerCase()
            int r6 = android.graphics.ImageFormat.getBitsPerPixel(r2)
            int r7 = 1 - r6
            java.lang.String r6 = ""
            int r6 = android.view.KeyEvent.keyCodeFromString(r6)
            int r9 = r6 + 215
            int r6 = android.view.ViewConfiguration.getEdgeSlop()
            int r6 = r6 >> 16
            int r10 = r6 + 3
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.String r8 = "￬￪,"
            r11 = 0
            r12 = r6
            s(r7, r8, r9, r10, r11, r12)
            r6 = r6[r2]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            boolean r5 = r5.startsWith(r6)
            if (r5 == 0) goto L_0x0049
            int r0 = f10254d
            com.facetec.sdk.bu$a r1 = com.facetec.sdk.bu.a.EmulatorAbiDetected
            int r1 = r1.f10282g
            r0 = r0 | r1
            f10254d = r0
            goto L_0x0054
        L_0x0049:
            int r3 = r3 + 1
            int r4 = f10266r
            int r4 = r4 + 111
            int r4 = r4 % 128
            f10261l = r4
            goto L_0x0009
        L_0x0054:
            f10257g = r4
            int r0 = f10254d
            com.facetec.sdk.bu$a r1 = com.facetec.sdk.bu.a.EmulatorAbiDetected
            int r1 = r1.f10282g
            r0 = r0 & r1
            if (r0 <= 0) goto L_0x0081
            int r0 = f10261l
            int r0 = r0 + 97
            int r1 = r0 % 128
            f10266r = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0077
            int r0 = f10254d
            boolean r0 = com.facetec.sdk.cp.c((int) r0)
            r1 = 77
            int r1 = r1 / r2
            if (r0 != 0) goto L_0x0081
            goto L_0x007f
        L_0x0077:
            int r0 = f10254d
            boolean r0 = com.facetec.sdk.cp.c((int) r0)
            if (r0 == r4) goto L_0x0081
        L_0x007f:
            f10257g = r2
        L_0x0081:
            g()
            com.facetec.sdk.y0 r0 = new com.facetec.sdk.y0
            r1 = 6
            r0.<init>(r1)
            com.facetec.sdk.db.d(r0)
            int r0 = f10266r
            int r0 = r0 + 39
            int r1 = r0 % 128
            f10261l = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x009a
            return
        L_0x009a:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.i():void");
    }

    public static void init$0() {
        $$a = new byte[]{Framer.ENTER_FRAME_PREFIX, -71, Framer.STDIN_FRAME_PREFIX, -93};
        $$b = 44;
    }

    public static void init$1() {
        byte[] bArr = new byte[524];
        System.arraycopy("JQ7íû8Áþ÷÷ê\bû.´\bò6Áïíû8Áþ÷÷ê\bû.´\bò6Àû:¸íû8Áþ÷÷ê\bû.´\bò6¸\u0004íû8Áþ÷÷ê\bû.´\bò6¸úCºíû8Áþ÷÷ê\bû.´\bò6·öHêíû8Áþ÷÷ê\bû.´\bò6¸ðM¹íû8Áþ÷÷ê\bû.´\bò6¸\u00076»íû8Áþ÷÷ê\bû.´\bò6ÁòBéíû8Áþ÷÷ê\bû.´\bò6Àü9ê÷íû8Áþ÷÷ê\bû.´\bò6·òL¼íû8Áþ÷÷ê\bû.´\bò6¶üíû8Áþ÷÷ê\bû.´\bò6ÁìHêíû8Áþ÷÷ê\bû.´\bò6¶\u00078»7ìíû8Áþ÷÷ê\bû.´\bò6Àü9ìøíû8Áþ÷÷ê\bû.´\bò6µÿAìíû8Áþ÷÷ê\bû.´\bò6Àû:¼íû8Áþ÷÷ê\bû.´\bò6¶\u0004íû8Áþ÷÷ê\bû.´\bò6ÀóBéíû8Áþ÷÷ê\bû.´\bò6Áêíû8Áþ÷÷ê\bû.´\bò6Àü9ëõ\u000bêíû8Áþ÷÷ê\bû.´\bò6¸íû8Áþ÷÷ê\bû.´\bò6¶óL¸íû8Áþ÷÷ê\bû.´\bò6Á÷=»íû8Áþ÷÷ê\bû.´\bò6Àü9éíû8Áþ÷÷ê\bû.´\bò6Æðíû8Áþ÷÷ê\bû.´\bò6Áõíû8Áþ÷÷ê\bû.´\bò6Áìíû8Áþ÷÷ê\bû.´\bò6·öH¹".getBytes("ISO-8859-1"), 0, bArr, 0, 524);
        $$d = bArr;
        $$e = 9;
    }

    public static void init$2() {
        $$c = new byte[]{101, -51, 30, 89};
        $$f = 178;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v97, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v419, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v226, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v100, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v134, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v124, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v130, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v131, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v629, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v359, resolved type: java.lang.Object[]} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x022a, code lost:
        if ((r6 instanceof android.content.ContextWrapper) != false) goto L_0x0231;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x022f, code lost:
        if ((r6 instanceof android.content.ContextWrapper) != false) goto L_0x0231;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:321:0x1a2b A[Catch:{ all -> 0x0c1f }] */
    /* JADX WARNING: Removed duplicated region for block: B:325:0x1a83  */
    /* JADX WARNING: Removed duplicated region for block: B:331:0x1ae9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void j() {
        /*
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            r7 = 2
            r8 = 3
            r9 = 0
            r11 = 1
            int r12 = f10266r
            int r12 = r12 + 17
            int r12 = r12 % 128
            f10261l = r12
            long r12 = android.os.SystemClock.currentThreadTimeMillis()
            r14 = -1
            r0 = 0
            java.lang.String r1 = ""
            java.lang.String r19 = "\b￾\u000b\u0001\u000f\f\u0006\u0001ￋ\f\u0010ￋ￰\u0016\u0010\u0011\u0002\n￠\t\f\u0000"
            r22 = 0
            r24 = -120820035(0xfffffffff8cc6ebd, float:-3.317108E34)
            r25 = -120820039(0xfffffffff8cc6eb9, float:-3.3171071E34)
            java.lang.String r27 = "\b\b￻\u0004\nￗ\u0006\u0006\u0002￿￹￷\n￿\u0005\u0004￹\u000b"
            r30 = 0
            int r18 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r12 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r12 = r12 >> 16
            int r12 = 238 - r12
            int r13 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r13 = r13 >> 16
            int r21 = r13 + 22
            java.lang.Object[] r13 = new java.lang.Object[r11]
            r20 = r12
            r23 = r13
            s(r18, r19, r20, r21, r22, r23)
            r12 = r13[r9]
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r12 = r12.intern()
            int r13 = android.view.KeyEvent.getDeadChar(r9, r9)
            int r13 = 64 - r13
            byte r13 = (byte) r13
            r18 = -2009472982(0xffffffff8839e02a, float:-5.5934916E-34)
            int r19 = android.text.TextUtils.getOffsetBefore(r1, r9)
            int r19 = r19 + r18
            int r18 = android.os.Process.getGidForName(r1)
            int r20 = r18 + -59
            int r18 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r18 = r18 >> 16
            int r2 = -120 - r18
            short r2 = (short) r2
            int r18 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r18 = r18 >> 16
            int r22 = r18 + r24
            java.lang.Object[] r4 = new java.lang.Object[r11]
            r18 = r13
            r21 = r2
            r23 = r4
            q(r18, r19, r20, r21, r22, r23)
            r2 = r4[r9]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            int r4 = android.graphics.Color.green(r9)
            int r4 = r4 + 67
            byte r4 = (byte) r4
            r13 = -2009472968(0xffffffff8839e038, float:-5.593498E-34)
            int r18 = android.text.TextUtils.indexOf(r1, r1)
            int r19 = r13 - r18
            int r13 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r13 = r13 >> 16
            int r20 = -49 - r13
            int r13 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r13 = r13 >> 16
            int r13 = r13 + 127
            short r13 = (short) r13
            int r18 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r18 = r18 >> 16
            int r22 = r25 - r18
            java.lang.Object[] r3 = new java.lang.Object[r11]
            r18 = r4
            r21 = r13
            r23 = r3
            q(r18, r19, r20, r21, r22, r23)
            r3 = r3[r9]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            int r4 = android.view.KeyEvent.normalizeMetaState(r9)
            int r26 = 16 - r4
            int r4 = android.view.KeyEvent.getDeadChar(r9, r9)
            int r4 = r4 + 245
            int r13 = android.graphics.Color.red(r9)
            int r29 = r13 + 18
            java.lang.Object[] r13 = new java.lang.Object[r11]
            r28 = r4
            r31 = r13
            s(r26, r27, r28, r29, r30, r31)
            r4 = r13[r9]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            r13 = -1156629318(0xffffffffbb0f3cba, float:-0.0021856264)
            java.lang.Object r13 = com.facetec.sdk.jf.c((int) r13)
            if (r13 != 0) goto L_0x0120
            int r13 = android.view.KeyEvent.getDeadChar(r9, r9)
            int r32 = r13 + 24
            int r13 = android.view.ViewConfiguration.getPressedStateDuration()
            int r13 = r13 >> 16
            char r13 = (char) r13
            float r18 = android.view.ViewConfiguration.getScrollFriction()
            r35 = 1804892308(0x6b947894, float:3.5898087E26)
            r36 = 0
            int r10 = (r18 > r0 ? 1 : (r18 == r0 ? 0 : -1))
            int r10 = r10 + 521
            byte r6 = (byte) r7
            int r7 = r6 + -3
            byte r7 = (byte) r7
            int r8 = r7 + 1
            byte r8 = (byte) r8
            java.lang.Object[] r0 = new java.lang.Object[r11]
            u(r6, r7, r8, r0)
            r0 = r0[r9]
            r37 = r0
            java.lang.String r37 = (java.lang.String) r37
            r38 = 0
            r33 = r13
            r34 = r10
            java.lang.Object r13 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)
        L_0x0120:
            java.lang.reflect.Field r13 = (java.lang.reflect.Field) r13
            r0 = 0
            long r6 = r13.getLong(r0)
            r8 = -1
            r26 = 0
            r13 = 8
            int r23 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r23 == 0) goto L_0x0207
            r28 = 1871(0x74f, double:9.244E-321)
            long r6 = r6 + r28
            java.lang.Class r14 = java.lang.Class.forName(r12)
            java.lang.Class[] r15 = new java.lang.Class[r9]
            java.lang.reflect.Method r14 = r14.getDeclaredMethod(r2, r15)
            java.lang.Object[] r15 = new java.lang.Object[r9]
            java.lang.Object r14 = r14.invoke(r0, r15)
            java.lang.Long r14 = (java.lang.Long) r14
            long r14 = r14.longValue()
            int r23 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r23 < 0) goto L_0x0207
            r6 = -1158476360(0xffffffffbaf30db8, float:-0.0018543517)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)
            if (r6 != 0) goto L_0x0191
            float r6 = android.media.AudioTrack.getMaxVolume()
            r35 = 1785219478(0x6a684996, float:7.0204572E25)
            r36 = 0
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            int r32 = r6 + 23
            long r6 = android.os.SystemClock.elapsedRealtime()
            int r14 = (r6 > r26 ? 1 : (r6 == r26 ? 0 : -1))
            int r14 = r14 + r8
            char r6 = (char) r14
            int r7 = android.view.ViewConfiguration.getEdgeSlop()
            int r7 = r7 >> 16
            int r7 = r7 + 522
            byte r14 = (byte) r9
            int r15 = r14 + -1
            byte r15 = (byte) r15
            int r8 = r15 + 1
            byte r8 = (byte) r8
            java.lang.Object[] r10 = new java.lang.Object[r11]
            u(r14, r15, r8, r10)
            r8 = r10[r9]
            r37 = r8
            java.lang.String r37 = (java.lang.String) r37
            r38 = 0
            r33 = r6
            r34 = r7
            java.lang.Object r6 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)
        L_0x0191:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            java.lang.Object r6 = r6.get(r0)
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            r7 = 4
            java.lang.Object[] r8 = new java.lang.Object[r7]
            int[] r7 = new int[r11]
            r8[r9] = r7
            int[] r7 = new int[r11]
            r10 = 2
            r8[r10] = r7
            int[] r14 = new int[r11]
            r15 = 3
            r8[r15] = r14
            r20 = r6[r15]
            int[] r20 = (int[]) r20
            r15 = r20[r9]
            r31 = r6[r10]
            int[] r31 = (int[]) r31
            r10 = r31[r9]
            r6 = r6[r11]
            java.lang.String r6 = (java.lang.String) r6
            int[] r14 = (int[]) r14
            r14[r9] = r15
            int[] r7 = (int[]) r7
            r7[r9] = r10
            r8[r11] = r6
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            int r6 = r6.getPriority()
            r7 = -69213730(0xfffffffffbdfe1de, float:-2.3249267E36)
            r7 = r7 | r6
            int r7 = r7 * -627
            r10 = -663805308(0xffffffffd86f2284, float:-1.05172609E15)
            int r7 = r7 + r10
            r10 = -1262903451(0xffffffffb4b99f65, float:-3.457491E-7)
            r10 = r10 | r6
            int r10 = ~r10
            r14 = 90185275(0x5601e3b, float:1.0537982E-35)
            r10 = r10 | r14
            int r10 = r10 * -627
            int r10 = r10 + r7
            int r7 = ~r6
            r15 = 1262903450(0x4b46609a, float:1.3000858E7)
            r7 = r7 | r15
            int r7 = ~r7
            r6 = r6 | r14
            int r6 = ~r6
            r6 = r6 | r7
            r7 = 627(0x273, float:8.79E-43)
            r14 = -494056513(0xffffffffe28d4bbf, float:-1.3032245E21)
            int r6 = android.support.v4.media.session.h.k(r6, r7, r10, r14)
            int r7 = r6 << 13
            r6 = r6 ^ r7
            int r7 = r6 >>> 17
            r6 = r6 ^ r7
            r7 = 5
            int r10 = r6 << 5
            r6 = r6 ^ r10
            r7 = r8[r9]
            int[] r7 = (int[]) r7
            r7[r9] = r6
        L_0x0204:
            r0 = 2
            goto L_0x035d
        L_0x0207:
            java.lang.Class r6 = java.lang.Class.forName(r3)
            java.lang.Class[] r7 = new java.lang.Class[r9]
            java.lang.reflect.Method r6 = r6.getMethod(r4, r7)
            java.lang.Object r6 = r6.invoke(r0, r0)
            android.content.Context r6 = (android.content.Context) r6
            if (r6 == 0) goto L_0x023c
            int r7 = f10261l
            int r7 = r7 + 21
            int r8 = r7 % 128
            f10266r = r8
            r8 = 2
            int r7 = r7 % r8
            if (r7 != 0) goto L_0x022d
            boolean r7 = r6 instanceof android.content.ContextWrapper
            r8 = 46
            int r8 = r8 / r9
            if (r7 == 0) goto L_0x023e
            goto L_0x0231
        L_0x022d:
            boolean r7 = r6 instanceof android.content.ContextWrapper
            if (r7 == 0) goto L_0x023e
        L_0x0231:
            r7 = r6
            android.content.ContextWrapper r7 = (android.content.ContextWrapper) r7
            android.content.Context r7 = r7.getBaseContext()
            if (r7 == 0) goto L_0x023b
            goto L_0x023e
        L_0x023b:
            r6 = r0
        L_0x023c:
            r7 = 4
            goto L_0x0243
        L_0x023e:
            android.content.Context r6 = r6.getApplicationContext()
            goto L_0x023c
        L_0x0243:
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x20ff }
            r7 = -494056513(0xffffffffe28d4bbf, float:-1.3032245E21)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x20ff }
            r10 = 3
            r8[r10] = r7     // Catch:{ all -> 0x20ff }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x20ff }
            r10 = 2
            r8[r10] = r7     // Catch:{ all -> 0x20ff }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x20ff }
            r8[r11] = r7     // Catch:{ all -> 0x20ff }
            r8[r9] = r6     // Catch:{ all -> 0x20ff }
            byte[] r7 = $$d     // Catch:{ all -> 0x20ff }
            byte r10 = r7[r13]     // Catch:{ all -> 0x20ff }
            int r10 = -r10
            byte r10 = (byte) r10     // Catch:{ all -> 0x20ff }
            r14 = r10 | 352(0x160, float:4.93E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x20ff }
            r15 = 284(0x11c, float:3.98E-43)
            byte r31 = r7[r15]     // Catch:{ all -> 0x20ff }
            int r15 = r31 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x20ff }
            java.lang.Object[] r0 = new java.lang.Object[r11]     // Catch:{ all -> 0x20ff }
            v(r10, r14, r15, r0)     // Catch:{ all -> 0x20ff }
            r0 = r0[r9]     // Catch:{ all -> 0x20ff }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x20ff }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x20ff }
            byte r10 = r7[r13]     // Catch:{ all -> 0x20ff }
            int r10 = -r10
            byte r10 = (byte) r10     // Catch:{ all -> 0x20ff }
            r14 = r10 | 33
            short r14 = (short) r14     // Catch:{ all -> 0x20ff }
            r15 = 11
            byte r7 = r7[r15]     // Catch:{ all -> 0x20ff }
            int r7 = -r7
            byte r7 = (byte) r7     // Catch:{ all -> 0x20ff }
            java.lang.Object[] r15 = new java.lang.Object[r11]     // Catch:{ all -> 0x20ff }
            v(r10, r14, r7, r15)     // Catch:{ all -> 0x20ff }
            r7 = r15[r9]     // Catch:{ all -> 0x20ff }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x20ff }
            r10 = 4
            java.lang.Class[] r14 = new java.lang.Class[r10]     // Catch:{ all -> 0x20ff }
            r14[r9] = r5     // Catch:{ all -> 0x20ff }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x20ff }
            r14[r11] = r10     // Catch:{ all -> 0x20ff }
            r15 = 2
            r14[r15] = r10     // Catch:{ all -> 0x20ff }
            r15 = 3
            r14[r15] = r10     // Catch:{ all -> 0x20ff }
            java.lang.reflect.Method r0 = r0.getMethod(r7, r14)     // Catch:{ all -> 0x20ff }
            r7 = 0
            java.lang.Object r0 = r0.invoke(r7, r8)     // Catch:{ all -> 0x20ff }
            r8 = r0
            java.lang.Object[] r8 = (java.lang.Object[]) r8     // Catch:{ all -> 0x20ff }
            if (r6 == 0) goto L_0x0204
            r0 = -1158476360(0xffffffffbaf30db8, float:-0.0018543517)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x02eb
            int r0 = android.view.View.getDefaultSize(r9, r9)
            int r32 = 24 - r0
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            int r0 = r0 >> 16
            char r0 = (char) r0
            int r6 = android.widget.ExpandableListView.getPackedPositionChild(r26)
            int r6 = r6 + 523
            byte r7 = (byte) r9
            int r10 = r7 + -1
            byte r10 = (byte) r10
            int r14 = r10 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r11]
            u(r7, r10, r14, r15)
            r7 = r15[r9]
            r37 = r7
            java.lang.String r37 = (java.lang.String) r37
            r38 = 0
            r35 = 1785219478(0x6a684996, float:7.0204572E25)
            r36 = 0
            r33 = r0
            r34 = r6
            java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)
        L_0x02eb:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r6 = 0
            r0.set(r6, r8)
            java.lang.Class r0 = java.lang.Class.forName(r12)     // Catch:{ Exception -> 0x0357 }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ Exception -> 0x0357 }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r7)     // Catch:{ Exception -> 0x0357 }
            java.lang.Object[] r7 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x0357 }
            java.lang.Object r0 = r0.invoke(r6, r7)     // Catch:{ Exception -> 0x0357 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x0357 }
            long r6 = r0.longValue()     // Catch:{ Exception -> 0x0357 }
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            r6 = -1156629318(0xffffffffbb0f3cba, float:-0.0021856264)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)
            if (r6 != 0) goto L_0x034f
            int r6 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r6 = r6 >> 24
            int r32 = 24 - r6
            int r6 = android.view.MotionEvent.axisFromString(r1)
            r7 = -1
            int r6 = -1 - r6
            char r6 = (char) r6
            int r7 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r7 = r7 >> 16
            int r7 = r7 + 522
            r10 = 2
            byte r14 = (byte) r10
            r10 = 3
            int r15 = r14 + -3
            byte r10 = (byte) r15
            int r15 = r10 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r13 = new java.lang.Object[r11]
            u(r14, r10, r15, r13)
            r10 = r13[r9]
            r37 = r10
            java.lang.String r37 = (java.lang.String) r37
            r38 = 0
            r35 = 1804892308(0x6b947894, float:3.5898087E26)
            r36 = 0
            r33 = r6
            r34 = r7
            java.lang.Object r6 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)
        L_0x034f:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            r7 = 0
            r6.set(r7, r0)
            goto L_0x0204
        L_0x0357:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x035d:
            r6 = r8[r0]
            int[] r6 = (int[]) r6
            r0 = r6[r9]
            r6 = 3
            r7 = r8[r6]
            int[] r7 = (int[]) r7
            r7 = r7[r9]
            r10 = 56
            if (r7 != r0) goto L_0x03cd
            r13 = 4
            java.lang.Object[] r0 = new java.lang.Object[r13]
            int[] r7 = new int[r11]
            r0[r9] = r7
            int[] r7 = new int[r11]
            r13 = 2
            r0[r13] = r7
            int[] r14 = new int[r11]
            r0[r6] = r14
            r15 = r8[r9]
            int[] r15 = (int[]) r15
            r15 = r15[r9]
            r20 = r8[r6]
            int[] r20 = (int[]) r20
            r6 = r20[r9]
            r32 = r8[r13]
            int[] r32 = (int[]) r32
            r13 = r32[r9]
            r8 = r8[r11]
            java.lang.String r8 = (java.lang.String) r8
            int[] r14 = (int[]) r14
            r14[r9] = r6
            int[] r7 = (int[]) r7
            r7[r9] = r13
            r0[r11] = r8
            int r6 = android.os.Process.myUid()
            r7 = 359962051(0x157495c3, float:4.939355E-26)
            r6 = r6 | r7
            int r6 = ~r6
            r7 = 776305873(0x2e457cd1, float:4.4903473E-11)
            r7 = r7 | r6
            int r7 = r7 * -658
            r8 = 1201919719(0x47a3d6e7, float:83885.805)
            int r7 = r7 + r8
            r8 = 658(0x292, float:9.22E-43)
            r13 = 704735248(0x2a016810, float:1.1493606E-13)
            r6 = r6 | r13
            int r6 = android.support.v4.media.session.h.k(r6, r8, r7, r15)
            int r7 = r6 << 13
            r6 = r6 ^ r7
            int r7 = r6 >>> 17
            r6 = r6 ^ r7
            r7 = 5
            int r8 = r6 << 5
            r6 = r6 ^ r8
            r0 = r0[r9]
            int[] r0 = (int[]) r0
            r0[r9] = r6
            goto L_0x04c9
        L_0x03cd:
            java.lang.Class r6 = java.lang.Class.forName(r3)
            java.lang.Class[] r13 = new java.lang.Class[r9]
            java.lang.reflect.Method r6 = r6.getMethod(r4, r13)
            r13 = 0
            java.lang.Object r6 = r6.invoke(r13, r13)
            android.content.Context r6 = (android.content.Context) r6
            if (r6 == 0) goto L_0x03fc
            boolean r13 = r6 instanceof android.content.ContextWrapper
            if (r13 == 0) goto L_0x03f8
            int r13 = f10261l
            int r13 = r13 + 93
            int r13 = r13 % 128
            f10266r = r13
            r13 = r6
            android.content.ContextWrapper r13 = (android.content.ContextWrapper) r13
            android.content.Context r13 = r13.getBaseContext()
            if (r13 == 0) goto L_0x03f6
            goto L_0x03f8
        L_0x03f6:
            r6 = 0
            goto L_0x03fc
        L_0x03f8:
            android.content.Context r6 = r6.getApplicationContext()
        L_0x03fc:
            android.os.Looper r13 = android.os.Looper.myLooper()
            if (r13 != 0) goto L_0x0403
            r6 = 0
        L_0x0403:
            r0 = r0 ^ r7
            long r13 = (long) r0
            r32 = 7462596438048899072(0x679077ec00000000, double:7.337529450691957E190)
            long r13 = r13 ^ r32
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch:{ all -> 0x20fd }
            r32 = 1737521128(0x679077e8, double:8.584494983E-315)
            java.lang.Long r0 = java.lang.Long.valueOf(r32)     // Catch:{ all -> 0x20fd }
            r15 = 2
            r7[r15] = r0     // Catch:{ all -> 0x20fd }
            java.lang.Long r0 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x20fd }
            r7[r11] = r0     // Catch:{ all -> 0x20fd }
            r7[r9] = r6     // Catch:{ all -> 0x20fd }
            byte[] r0 = $$d     // Catch:{ all -> 0x20fd }
            r6 = 8
            byte r13 = r0[r6]     // Catch:{ all -> 0x20fd }
            int r6 = -r13
            byte r6 = (byte) r6     // Catch:{ all -> 0x20fd }
            r13 = r6 | 184(0xb8, float:2.58E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x20fd }
            r14 = 5
            byte r15 = r0[r14]     // Catch:{ all -> 0x20fd }
            int r14 = -r15
            byte r14 = (byte) r14     // Catch:{ all -> 0x20fd }
            java.lang.Object[] r15 = new java.lang.Object[r11]     // Catch:{ all -> 0x20fd }
            v(r6, r13, r14, r15)     // Catch:{ all -> 0x20fd }
            r6 = r15[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x20fd }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x20fd }
            byte r13 = r0[r10]     // Catch:{ all -> 0x20fd }
            byte r13 = (byte) r13     // Catch:{ all -> 0x20fd }
            r14 = 90
            short r14 = (short) r14     // Catch:{ all -> 0x20fd }
            r15 = 11
            byte r0 = r0[r15]     // Catch:{ all -> 0x20fd }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x20fd }
            java.lang.Object[] r15 = new java.lang.Object[r11]     // Catch:{ all -> 0x20fd }
            v(r13, r14, r0, r15)     // Catch:{ all -> 0x20fd }
            r0 = r15[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x20fd }
            r13 = 3
            java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x20fd }
            r14[r9] = r5     // Catch:{ all -> 0x20fd }
            java.lang.Class r13 = java.lang.Long.TYPE     // Catch:{ all -> 0x20fd }
            r14[r11] = r13     // Catch:{ all -> 0x20fd }
            r15 = 2
            r14[r15] = r13     // Catch:{ all -> 0x20fd }
            java.lang.reflect.Method r0 = r6.getMethod(r0, r14)     // Catch:{ all -> 0x20fd }
            r6 = 0
            r0.invoke(r6, r7)     // Catch:{ all -> 0x20fd }
            r0 = 4
            java.lang.Object[] r6 = new java.lang.Object[r0]
            int[] r0 = new int[r11]
            r6[r9] = r0
            int[] r0 = new int[r11]
            r6[r15] = r0
            int[] r7 = new int[r11]
            r13 = 3
            r6[r13] = r7
            r14 = r8[r9]
            int[] r14 = (int[]) r14
            r14 = r14[r9]
            r20 = r8[r13]
            int[] r20 = (int[]) r20
            r13 = r20[r9]
            r32 = r8[r15]
            int[] r32 = (int[]) r32
            r15 = r32[r9]
            r8 = r8[r11]
            java.lang.String r8 = (java.lang.String) r8
            int[] r7 = (int[]) r7
            r7[r9] = r13
            int[] r0 = (int[]) r0
            r0[r9] = r15
            r6[r11] = r8
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r7 = r0.maxMemory()
            int r0 = (int) r7
            r7 = 286144133(0x110e3685, float:1.1218625E-28)
            r0 = r0 | r7
            int r0 = ~r0
            r7 = 781614805(0x2e967ed5, float:6.84374E-11)
            r7 = r7 | r0
            int r7 = r7 * -658
            r8 = 1621008559(0x609ea0af, float:9.144263E19)
            int r7 = r7 + r8
            r8 = 658(0x292, float:9.22E-43)
            r13 = 781207632(0x2e904850, float:6.561207E-11)
            r0 = r0 | r13
            int r0 = android.support.v4.media.session.h.k(r0, r8, r7, r14)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r6 = r6[r9]
            int[] r6 = (int[]) r6
            r6[r9] = r0
        L_0x04c9:
            r0 = -1154782276(0xffffffffbb2b6bbc, float:-0.0026156744)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            r6 = 48
            if (r0 != 0) goto L_0x050f
            int r0 = android.text.TextUtils.lastIndexOf(r1, r6, r9)
            int r32 = 23 - r0
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            int r7 = android.graphics.Color.rgb(r9, r9, r9)
            int r7 = r7 + r0
            char r0 = (char) r7
            int r7 = android.view.ViewConfiguration.getEdgeSlop()
            int r7 = r7 >> 16
            int r7 = r7 + 522
            byte[] r8 = $$a
            int r8 = r8.length
            byte r8 = (byte) r8
            r13 = 5
            int r14 = r8 + -5
            byte r13 = (byte) r14
            int r14 = r13 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r11]
            u(r8, r13, r14, r15)
            r8 = r15[r9]
            r37 = r8
            java.lang.String r37 = (java.lang.String) r37
            r38 = 0
            r35 = 1806708626(0x6bb02f92, float:4.2599118E26)
            r36 = 0
            r33 = r0
            r34 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)
        L_0x050f:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r7 = 0
            long r13 = r0.getLong(r7)
            r28 = -1
            int r0 = (r13 > r28 ? 1 : (r13 == r28 ? 0 : -1))
            if (r0 == 0) goto L_0x05f3
            r32 = 2004(0x7d4, double:9.9E-321)
            long r13 = r13 + r32
            java.lang.Class r0 = java.lang.Class.forName(r12)
            java.lang.Class[] r8 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r8)
            java.lang.Object[] r8 = new java.lang.Object[r9]
            java.lang.Object r0 = r0.invoke(r7, r8)
            java.lang.Long r0 = (java.lang.Long) r0
            long r7 = r0.longValue()
            int r0 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r0 < 0) goto L_0x05f3
            r0 = -1152935234(0xffffffffbb479abe, float:-0.0030457224)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0579
            int r0 = android.text.TextUtils.indexOf(r1, r1, r9, r9)
            int r32 = 24 - r0
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            int r0 = r0 >> 16
            char r0 = (char) r0
            long r7 = android.os.Process.getElapsedCpuTime()
            r35 = 1809637008(0x6bdcde90, float:5.340294E26)
            r36 = 0
            int r13 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            int r7 = 523 - r13
            r8 = 6
            byte r13 = (byte) r8
            r8 = -1
            byte r14 = (byte) r8
            int r8 = r14 + 1
            byte r8 = (byte) r8
            java.lang.Object[] r15 = new java.lang.Object[r11]
            u(r13, r14, r8, r15)
            r8 = r15[r9]
            r37 = r8
            java.lang.String r37 = (java.lang.String) r37
            r38 = 0
            r33 = r0
            r34 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r32, r33, r34, r35, r36, r37, r38)
        L_0x0579:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r7 = 0
            java.lang.Object r0 = r0.get(r7)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r7 = 4
            java.lang.Object[] r8 = new java.lang.Object[r7]
            int[] r7 = new int[r11]
            r8[r9] = r7
            int[] r7 = new int[r11]
            r13 = 2
            r8[r13] = r7
            int[] r14 = new int[r11]
            r15 = 3
            r8[r15] = r14
            r20 = r0[r15]
            int[] r20 = (int[]) r20
            r15 = r20[r9]
            r32 = r0[r13]
            int[] r32 = (int[]) r32
            r13 = r32[r9]
            r0 = r0[r11]
            java.lang.String r0 = (java.lang.String) r0
            int[] r14 = (int[]) r14
            r14[r9] = r15
            int[] r7 = (int[]) r7
            r7[r9] = r13
            r8[r11] = r0
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r13 = r0.freeMemory()
            int r0 = (int) r13
            r7 = 941852743(0x38238847, float:3.8989147E-5)
            r7 = r7 | r0
            int r7 = ~r7
            r13 = -950271696(0xffffffffc75c0130, float:-56321.188)
            r7 = r7 | r13
            r13 = 411235982(0x1882f68e, float:3.385317E-24)
            r13 = r13 | r0
            int r13 = ~r13
            r7 = r7 | r13
            int r7 = r7 * -744
            r13 = -322575411(0xffffffffecc5e3cd, float:-1.9138732E27)
            int r7 = r7 + r13
            int r13 = ~r0
            r14 = 402817030(0x18028006, float:1.6866742E-24)
            r13 = r13 | r14
            int r13 = r13 * 744
            int r13 = r13 + r7
            r7 = 744(0x2e8, float:1.043E-42)
            r14 = 950271695(0x38a3fecf, float:7.8199075E-5)
            r0 = r0 | r14
            r14 = 1245883557(0x4a42aca5, float:3189545.2)
            int r0 = android.support.v4.media.session.h.k(r0, r7, r13, r14)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r13 = r0 << 5
            r0 = r0 ^ r13
            r7 = r8[r9]
            int[] r7 = (int[]) r7
            r7[r9] = r0
        L_0x05f0:
            r0 = 2
            goto L_0x073c
        L_0x05f3:
            java.lang.Class r0 = java.lang.Class.forName(r3)
            java.lang.Class[] r7 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getMethod(r4, r7)
            r7 = 0
            java.lang.Object r0 = r0.invoke(r7, r7)
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x061d
            int r7 = f10261l
            int r7 = r7 + 69
            int r7 = r7 % 128
            f10266r = r7
            boolean r7 = r0 instanceof android.content.ContextWrapper
            if (r7 == 0) goto L_0x061f
            r7 = r0
            android.content.ContextWrapper r7 = (android.content.ContextWrapper) r7
            android.content.Context r7 = r7.getBaseContext()
            if (r7 == 0) goto L_0x061c
            goto L_0x061f
        L_0x061c:
            r0 = 0
        L_0x061d:
            r7 = 3
            goto L_0x0624
        L_0x061f:
            android.content.Context r0 = r0.getApplicationContext()
            goto L_0x061d
        L_0x0624:
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x20ff }
            r7 = 1245883557(0x4a42aca5, float:3189545.2)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x20ff }
            r13 = 2
            r8[r13] = r7     // Catch:{ all -> 0x20ff }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x20ff }
            r8[r11] = r7     // Catch:{ all -> 0x20ff }
            r8[r9] = r0     // Catch:{ all -> 0x20ff }
            byte[] r7 = $$d     // Catch:{ all -> 0x20ff }
            r13 = 8
            byte r14 = r7[r13]     // Catch:{ all -> 0x20ff }
            int r13 = -r14
            byte r13 = (byte) r13     // Catch:{ all -> 0x20ff }
            r14 = 376(0x178, float:5.27E-43)
            short r14 = (short) r14     // Catch:{ all -> 0x20ff }
            r15 = 73
            byte r15 = r7[r15]     // Catch:{ all -> 0x20ff }
            int r15 = -r15
            byte r15 = (byte) r15     // Catch:{ all -> 0x20ff }
            java.lang.Object[] r6 = new java.lang.Object[r11]     // Catch:{ all -> 0x20ff }
            v(r13, r14, r15, r6)     // Catch:{ all -> 0x20ff }
            r6 = r6[r9]     // Catch:{ all -> 0x20ff }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x20ff }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x20ff }
            r13 = 8
            byte r14 = r7[r13]     // Catch:{ all -> 0x20ff }
            int r13 = -r14
            byte r13 = (byte) r13     // Catch:{ all -> 0x20ff }
            r14 = r13 | 33
            short r14 = (short) r14     // Catch:{ all -> 0x20ff }
            r15 = 11
            byte r7 = r7[r15]     // Catch:{ all -> 0x20ff }
            int r7 = -r7
            byte r7 = (byte) r7     // Catch:{ all -> 0x20ff }
            java.lang.Object[] r15 = new java.lang.Object[r11]     // Catch:{ all -> 0x20ff }
            v(r13, r14, r7, r15)     // Catch:{ all -> 0x20ff }
            r7 = r15[r9]     // Catch:{ all -> 0x20ff }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x20ff }
            r13 = 3
            java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x20ff }
            r14[r9] = r5     // Catch:{ all -> 0x20ff }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x20ff }
            r14[r11] = r13     // Catch:{ all -> 0x20ff }
            r15 = 2
            r14[r15] = r13     // Catch:{ all -> 0x20ff }
            java.lang.reflect.Method r6 = r6.getMethod(r7, r14)     // Catch:{ all -> 0x20ff }
            r7 = 0
            java.lang.Object r6 = r6.invoke(r7, r8)     // Catch:{ all -> 0x20ff }
            r8 = r6
            java.lang.Object[] r8 = (java.lang.Object[]) r8     // Catch:{ all -> 0x20ff }
            if (r0 == 0) goto L_0x05f0
            r0 = -1152935234(0xffffffffbb479abe, float:-0.0030457224)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x06c9
            int r0 = android.view.Gravity.getAbsoluteGravity(r9, r9)
            int r39 = r0 + 24
            int r0 = android.view.ViewConfiguration.getPressedStateDuration()
            int r0 = r0 >> 16
            char r0 = (char) r0
            double r6 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r9)
            r13 = 0
            r42 = 1809637008(0x6bdcde90, float:5.340294E26)
            r43 = 0
            int r15 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            int r6 = r15 + 522
            r7 = 6
            byte r13 = (byte) r7
            r7 = -1
            byte r14 = (byte) r7
            int r7 = r14 + 1
            byte r7 = (byte) r7
            java.lang.Object[] r15 = new java.lang.Object[r11]
            u(r13, r14, r7, r15)
            r7 = r15[r9]
            r44 = r7
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r6
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x06c9:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r6 = 0
            r0.set(r6, r8)
            java.lang.Class r0 = java.lang.Class.forName(r12)     // Catch:{ Exception -> 0x0736 }
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ Exception -> 0x0736 }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r7)     // Catch:{ Exception -> 0x0736 }
            java.lang.Object[] r7 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x0736 }
            java.lang.Object r0 = r0.invoke(r6, r7)     // Catch:{ Exception -> 0x0736 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x0736 }
            long r6 = r0.longValue()     // Catch:{ Exception -> 0x0736 }
            java.lang.Long r0 = java.lang.Long.valueOf(r6)
            r6 = -1154782276(0xffffffffbb2b6bbc, float:-0.0026156744)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)
            if (r6 != 0) goto L_0x072e
            int r6 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r6 = r6 >> 16
            int r39 = 24 - r6
            int r6 = android.view.ViewConfiguration.getEdgeSlop()
            int r6 = r6 >> 16
            char r6 = (char) r6
            long r13 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r42 = 1806708626(0x6bb02f92, float:4.2599118E26)
            r43 = 0
            int r7 = (r13 > r26 ? 1 : (r13 == r26 ? 0 : -1))
            int r7 = r7 + 521
            byte[] r13 = $$a
            int r13 = r13.length
            byte r13 = (byte) r13
            r14 = 5
            int r15 = r13 + -5
            byte r14 = (byte) r15
            int r15 = r14 + 1
            byte r15 = (byte) r15
            java.lang.Object[] r10 = new java.lang.Object[r11]
            u(r13, r14, r15, r10)
            r10 = r10[r9]
            r44 = r10
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r6
            r41 = r7
            java.lang.Object r6 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x072e:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            r7 = 0
            r6.set(r7, r0)
            goto L_0x05f0
        L_0x0736:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x073c:
            r6 = r8[r0]
            int[] r6 = (int[]) r6
            r0 = r6[r9]
            r6 = 3
            r7 = r8[r6]
            int[] r7 = (int[]) r7
            r6 = r7[r9]
            if (r6 != r0) goto L_0x07cc
            int r0 = f10266r
            int r0 = r0 + 83
            int r0 = r0 % 128
            f10261l = r0
            r0 = 4
            java.lang.Object[] r6 = new java.lang.Object[r0]
            int[] r0 = new int[r11]
            r6[r9] = r0
            int[] r0 = new int[r11]
            r7 = 2
            r6[r7] = r0
            int[] r10 = new int[r11]
            r13 = 3
            r6[r13] = r10
            r14 = r8[r9]
            int[] r14 = (int[]) r14
            r14 = r14[r9]
            r15 = r8[r13]
            int[] r15 = (int[]) r15
            r13 = r15[r9]
            r15 = r8[r7]
            int[] r15 = (int[]) r15
            r7 = r15[r9]
            r8 = r8[r11]
            java.lang.String r8 = (java.lang.String) r8
            int[] r10 = (int[]) r10
            r10[r9] = r13
            int[] r0 = (int[]) r0
            r0[r9] = r7
            r6[r11] = r8
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r7 = r0.freeMemory()
            int r0 = (int) r7
            int r7 = ~r0
            r8 = -856421919(0xffffffffccf409e1, float:-1.27946504E8)
            r8 = r8 | r7
            int r8 = ~r8
            r10 = -496666808(0xffffffffe2657748, float:-1.0582249E21)
            r10 = r10 | r0
            int r10 = ~r10
            r8 = r8 | r10
            int r8 = r8 * 1900
            r10 = 114021479(0x6cbd467, float:7.667221E-35)
            int r8 = r8 + r10
            r10 = 496666807(0x1d9a88b7, float:4.090482E-21)
            r13 = r7 | r10
            int r13 = ~r13
            r15 = 856421918(0x330bf61e, float:3.25873E-8)
            r11 = r0 | r15
            int r11 = ~r11
            r11 = r11 | r13
            int r11 = r11 * -950
            int r11 = r11 + r8
            r7 = r7 | r15
            int r7 = ~r7
            r0 = r0 | r10
            int r0 = ~r0
            r0 = r0 | r7
            r7 = 950(0x3b6, float:1.331E-42)
            int r0 = android.support.v4.media.session.h.k(r0, r7, r11, r14)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r6 = r6[r9]
            int[] r6 = (int[]) r6
            r6[r9] = r0
            goto L_0x08e6
        L_0x07cc:
            java.lang.Class r7 = java.lang.Class.forName(r3)
            java.lang.Class[] r10 = new java.lang.Class[r9]
            java.lang.reflect.Method r7 = r7.getMethod(r4, r10)
            r10 = 0
            java.lang.Object r7 = r7.invoke(r10, r10)
            android.content.Context r7 = (android.content.Context) r7
            if (r7 == 0) goto L_0x07f3
            boolean r10 = r7 instanceof android.content.ContextWrapper
            if (r10 == 0) goto L_0x07ef
            r10 = r7
            android.content.ContextWrapper r10 = (android.content.ContextWrapper) r10
            android.content.Context r10 = r10.getBaseContext()
            if (r10 == 0) goto L_0x07ed
            goto L_0x07ef
        L_0x07ed:
            r7 = 0
            goto L_0x07f3
        L_0x07ef:
            android.content.Context r7 = r7.getApplicationContext()
        L_0x07f3:
            android.os.Looper r10 = android.os.Looper.myLooper()
            if (r10 != 0) goto L_0x0809
            int r7 = f10266r
            int r7 = r7 + 99
            int r10 = r7 % 128
            f10261l = r10
            r10 = 2
            int r7 = r7 % r10
            if (r7 == 0) goto L_0x0808
            r7 = 68
            int r7 = r7 / r9
        L_0x0808:
            r7 = 0
        L_0x0809:
            r0 = r0 ^ r6
            long r10 = (long) r0
            r13 = -4492654792274870272(0xc1a6e24500000000, double:-1.91963776E8)
            long r10 = r10 ^ r13
            r0 = 3
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch:{ all -> 0x20fd }
            r13 = -1046028219(0xffffffffc1a6e045, double:NaN)
            java.lang.Long r0 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x20fd }
            r13 = 2
            r6[r13] = r0     // Catch:{ all -> 0x20fd }
            java.lang.Long r0 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x20fd }
            r10 = 1
            r6[r10] = r0     // Catch:{ all -> 0x20fd }
            r6[r9] = r7     // Catch:{ all -> 0x20fd }
            byte[] r0 = $$d     // Catch:{ all -> 0x20fd }
            r7 = 8
            byte r10 = r0[r7]     // Catch:{ all -> 0x20fd }
            int r7 = -r10
            byte r7 = (byte) r7     // Catch:{ all -> 0x20fd }
            r10 = 3
            byte r11 = r0[r10]     // Catch:{ all -> 0x20fd }
            r10 = 1
            int r11 = r11 + r10
            short r11 = (short) r11     // Catch:{ all -> 0x20fd }
            r13 = 56
            byte r14 = r0[r13]     // Catch:{ all -> 0x20fd }
            int r14 = r14 - r10
            byte r13 = (byte) r14     // Catch:{ all -> 0x20fd }
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch:{ all -> 0x20fd }
            v(r7, r11, r13, r14)     // Catch:{ all -> 0x20fd }
            r7 = r14[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x20fd }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x20fd }
            r10 = 56
            byte r11 = r0[r10]     // Catch:{ all -> 0x20fd }
            r10 = 1
            int r11 = r11 - r10
            byte r10 = (byte) r11     // Catch:{ all -> 0x20fd }
            r11 = 111(0x6f, float:1.56E-43)
            byte r13 = r0[r11]     // Catch:{ all -> 0x20fd }
            int r11 = -r13
            short r11 = (short) r11     // Catch:{ all -> 0x20fd }
            r13 = 11
            byte r0 = r0[r13]     // Catch:{ all -> 0x20fd }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x20fd }
            r13 = 1
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x20fd }
            v(r10, r11, r0, r14)     // Catch:{ all -> 0x20fd }
            r0 = r14[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x20fd }
            r10 = 3
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x20fd }
            r11[r9] = r5     // Catch:{ all -> 0x20fd }
            java.lang.Class r10 = java.lang.Long.TYPE     // Catch:{ all -> 0x20fd }
            r13 = 1
            r11[r13] = r10     // Catch:{ all -> 0x20fd }
            r14 = 2
            r11[r14] = r10     // Catch:{ all -> 0x20fd }
            java.lang.reflect.Method r0 = r7.getMethod(r0, r11)     // Catch:{ all -> 0x20fd }
            r7 = 0
            r0.invoke(r7, r6)     // Catch:{ all -> 0x20fd }
            r0 = 4
            java.lang.Object[] r6 = new java.lang.Object[r0]
            int[] r0 = new int[r13]
            r6[r9] = r0
            int[] r0 = new int[r13]
            r6[r14] = r0
            int[] r7 = new int[r13]
            r10 = 3
            r6[r10] = r7
            r11 = r8[r9]
            int[] r11 = (int[]) r11
            r11 = r11[r9]
            r15 = r8[r10]
            int[] r15 = (int[]) r15
            r10 = r15[r9]
            r15 = r8[r14]
            int[] r15 = (int[]) r15
            r14 = r15[r9]
            r8 = r8[r13]
            java.lang.String r8 = (java.lang.String) r8
            int[] r7 = (int[]) r7
            r7[r9] = r10
            int[] r0 = (int[]) r0
            r0[r9] = r14
            r6[r13] = r8
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            int r0 = r0.getPriority()
            r7 = -780979759(0xffffffffd17331d1, float:-6.5282052E10)
            r7 = r7 | r0
            int r7 = ~r7
            r8 = 570982438(0x22088026, float:1.8499278E-18)
            r7 = r7 | r8
            r8 = 104(0x68, float:1.46E-43)
            int r7 = r7 * 104
            r8 = -1929185203(0xffffffff8d02f84d, float:-4.0358224E-31)
            int r7 = r7 + r8
            int r8 = ~r0
            r10 = 782106287(0x2e9dfeaf, float:7.184774E-11)
            r8 = r8 | r10
            int r8 = ~r8
            int r8 = r8 * -104
            int r8 = r8 + r7
            r7 = 572108967(0x2219b0a7, float:2.0828886E-18)
            r0 = r0 | r7
            r7 = 104(0x68, float:1.46E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r7, r8, r11)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r6 = r6[r9]
            int[] r6 = (int[]) r6
            r6[r9] = r0
        L_0x08e6:
            r0 = -1931538801(0xffffffff8cdf0e8f, float:-3.4367352E-31)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0929
            int r0 = android.view.ViewConfiguration.getTapTimeout()
            int r0 = r0 >> 16
            int r39 = 24 - r0
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            r42 = 1547979425(0x5c444aa1, float:2.21004603E17)
            r43 = 0
            r6 = 0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            r6 = -1
            int r0 = r0 + r6
            char r0 = (char) r0
            int r6 = android.widget.ExpandableListView.getPackedPositionType(r26)
            int r6 = 546 - r6
            byte r7 = (byte) r9
            r8 = 1
            int r10 = r7 + -1
            byte r10 = (byte) r10
            int r11 = r10 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r13 = new java.lang.Object[r8]
            u(r7, r10, r11, r13)
            r7 = r13[r9]
            r44 = r7
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r6
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x0929:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r6 = 0
            long r7 = r0.getLong(r6)
            r10 = -1
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x0a18
            r10 = 1955(0x7a3, double:9.66E-321)
            long r7 = r7 + r10
            java.lang.Class r0 = java.lang.Class.forName(r12)
            java.lang.Class[] r10 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r10)
            java.lang.Object[] r10 = new java.lang.Object[r9]
            java.lang.Object r0 = r0.invoke(r6, r10)
            java.lang.Long r0 = (java.lang.Long) r0
            long r10 = r0.longValue()
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 < 0) goto L_0x0a18
            r0 = -1928768238(0xffffffff8d095512, float:-4.2318784E-31)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0999
            float r0 = android.util.TypedValue.complexToFloat(r9)
            r42 = 1569853756(0x5d92113c, float:1.31565747E18)
            r43 = 0
            r6 = 0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            int r39 = r0 + 24
            int r0 = android.os.Process.getGidForName(r1)
            r7 = -1
            int r8 = -1 - r0
            char r0 = (char) r8
            float r7 = android.media.AudioTrack.getMaxVolume()
            int r7 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            int r6 = 547 - r7
            r7 = 3
            byte r8 = (byte) r7
            r7 = 4
            int r10 = r8 + -4
            byte r7 = (byte) r10
            r10 = 1
            int r11 = r7 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r13 = new java.lang.Object[r10]
            u(r8, r7, r11, r13)
            r7 = r13[r9]
            r44 = r7
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r6
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x0999:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r6 = 0
            java.lang.Object r0 = r0.get(r6)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r6 = 5
            java.lang.Object[] r7 = new java.lang.Object[r6]
            r6 = 1
            int[] r8 = new int[r6]
            r7[r9] = r8
            int[] r10 = new int[r6]
            r7[r6] = r10
            int[] r11 = new int[r6]
            r13 = 4
            r7[r13] = r11
            r11 = r0[r6]
            int[] r11 = (int[]) r11
            r6 = r11[r9]
            r11 = r0[r9]
            int[] r11 = (int[]) r11
            r11 = r11[r9]
            r13 = 2
            r14 = r0[r13]
            java.util.List r14 = (java.util.List) r14
            r15 = 3
            r0 = r0[r15]
            java.util.List r0 = (java.util.List) r0
            int[] r10 = (int[]) r10
            r10[r9] = r6
            int[] r8 = (int[]) r8
            r8[r9] = r11
            r7[r13] = r14
            r7[r15] = r0
            int r0 = android.os.Process.myPid()
            int r6 = ~r0
            r8 = -136993562(0xfffffffff7d5a4e6, float:-8.666436E33)
            r10 = r8 | r6
            int r10 = ~r10
            r11 = 87754759(0x53b0807, float:8.794172E-36)
            r13 = r11 | r0
            int r13 = ~r13
            r10 = r10 | r13
            int r10 = r10 * 217
            r13 = -1708478089(0xffffffff9a2ab177, float:-3.529853E-23)
            int r10 = r10 + r13
            r0 = r0 | r8
            int r0 = ~r0
            r8 = 134239000(0x8005318, float:3.8616275E-34)
            r0 = r0 | r8
            int r0 = r0 * 217
            int r0 = r0 + r10
            r6 = r6 | r11
            int r6 = ~r6
            r8 = 136993561(0x82a5b19, float:5.12646E-34)
            r6 = r6 | r8
            r8 = 217(0xd9, float:3.04E-43)
            r10 = -1032549279(0xffffffffc2748c61, float:-61.13709)
            int r0 = android.support.v4.media.session.h.k(r6, r8, r0, r10)
            int r6 = r0 << 13
            r0 = r0 ^ r6
            int r6 = r0 >>> 17
            r0 = r0 ^ r6
            r6 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r6 = 4
            r8 = r7[r6]
            int[] r8 = (int[]) r8
            r8[r9] = r0
            goto L_0x0b5e
        L_0x0a18:
            java.lang.Class r0 = java.lang.Class.forName(r3)
            java.lang.Class[] r6 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getMethod(r4, r6)
            r6 = 0
            java.lang.Object r0 = r0.invoke(r6, r6)
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x0a3a
            boolean r6 = r0 instanceof android.content.ContextWrapper
            if (r6 == 0) goto L_0x0a3c
            r6 = r0
            android.content.ContextWrapper r6 = (android.content.ContextWrapper) r6
            android.content.Context r6 = r6.getBaseContext()
            if (r6 == 0) goto L_0x0a39
            goto L_0x0a3c
        L_0x0a39:
            r0 = 0
        L_0x0a3a:
            r6 = 4
            goto L_0x0a41
        L_0x0a3c:
            android.content.Context r0 = r0.getApplicationContext()
            goto L_0x0a3a
        L_0x0a41:
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x20ff }
            r6 = -1032549279(0xffffffffc2748c61, float:-61.13709)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x20ff }
            r8 = 3
            r7[r8] = r6     // Catch:{ all -> 0x20ff }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x20ff }
            r8 = 2
            r7[r8] = r6     // Catch:{ all -> 0x20ff }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x20ff }
            r8 = 1
            r7[r8] = r6     // Catch:{ all -> 0x20ff }
            r7[r9] = r0     // Catch:{ all -> 0x20ff }
            byte[] r0 = $$d     // Catch:{ all -> 0x20ff }
            r6 = 8
            byte r8 = r0[r6]     // Catch:{ all -> 0x20ff }
            int r6 = -r8
            byte r6 = (byte) r6     // Catch:{ all -> 0x20ff }
            r8 = 392(0x188, float:5.5E-43)
            short r8 = (short) r8     // Catch:{ all -> 0x20ff }
            r10 = 56
            byte r11 = r0[r10]     // Catch:{ all -> 0x20ff }
            r10 = 1
            int r11 = r11 - r10
            byte r11 = (byte) r11     // Catch:{ all -> 0x20ff }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x20ff }
            v(r6, r8, r11, r13)     // Catch:{ all -> 0x20ff }
            r6 = r13[r9]     // Catch:{ all -> 0x20ff }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x20ff }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x20ff }
            r8 = 56
            byte r10 = r0[r8]     // Catch:{ all -> 0x20ff }
            r8 = 1
            int r10 = r10 - r8
            byte r8 = (byte) r10     // Catch:{ all -> 0x20ff }
            r10 = 111(0x6f, float:1.56E-43)
            byte r11 = r0[r10]     // Catch:{ all -> 0x20ff }
            int r10 = -r11
            short r10 = (short) r10     // Catch:{ all -> 0x20ff }
            r11 = 11
            byte r0 = r0[r11]     // Catch:{ all -> 0x20ff }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x20ff }
            r11 = 1
            java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x20ff }
            v(r8, r10, r0, r13)     // Catch:{ all -> 0x20ff }
            r0 = r13[r9]     // Catch:{ all -> 0x20ff }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x20ff }
            r8 = 4
            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x20ff }
            r10[r9] = r5     // Catch:{ all -> 0x20ff }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x20ff }
            r11 = 1
            r10[r11] = r8     // Catch:{ all -> 0x20ff }
            r11 = 2
            r10[r11] = r8     // Catch:{ all -> 0x20ff }
            r11 = 3
            r10[r11] = r8     // Catch:{ all -> 0x20ff }
            java.lang.reflect.Method r0 = r6.getMethod(r0, r10)     // Catch:{ all -> 0x20ff }
            r6 = 0
            java.lang.Object r0 = r0.invoke(r6, r7)     // Catch:{ all -> 0x20ff }
            r7 = r0
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch:{ all -> 0x20ff }
            r0 = -1928768238(0xffffffff8d095512, float:-4.2318784E-31)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0af9
            int r0 = android.view.ViewConfiguration.getPressedStateDuration()
            int r0 = r0 >> 16
            int r39 = r0 + 24
            int r0 = android.view.ViewConfiguration.getEdgeSlop()
            int r0 = r0 >> 16
            char r0 = (char) r0
            long r10 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r42 = 1569853756(0x5d92113c, float:1.31565747E18)
            r43 = 0
            int r6 = (r10 > r26 ? 1 : (r10 == r26 ? 0 : -1))
            int r6 = r6 + 545
            r8 = 3
            byte r10 = (byte) r8
            r8 = 4
            int r11 = r10 + -4
            byte r8 = (byte) r11
            r11 = 1
            int r13 = r8 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r14 = new java.lang.Object[r11]
            u(r10, r8, r13, r14)
            r8 = r14[r9]
            r44 = r8
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r6
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x0af9:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r6 = 0
            r0.set(r6, r7)
            java.lang.Class r0 = java.lang.Class.forName(r12)     // Catch:{ Exception -> 0x211b }
            java.lang.Class[] r8 = new java.lang.Class[r9]     // Catch:{ Exception -> 0x211b }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r8)     // Catch:{ Exception -> 0x211b }
            java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x211b }
            java.lang.Object r0 = r0.invoke(r6, r8)     // Catch:{ Exception -> 0x211b }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x211b }
            long r10 = r0.longValue()     // Catch:{ Exception -> 0x211b }
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            r6 = -1931538801(0xffffffff8cdf0e8f, float:-3.4367352E-31)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)
            if (r6 != 0) goto L_0x0b58
            float r6 = android.view.ViewConfiguration.getScrollFriction()
            r42 = 1547979425(0x5c444aa1, float:2.21004603E17)
            r43 = 0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            int r39 = 25 - r6
            int r6 = android.text.TextUtils.getOffsetBefore(r1, r9)
            char r6 = (char) r6
            int r8 = android.text.TextUtils.indexOf(r1, r1, r9)
            int r8 = 546 - r8
            byte r10 = (byte) r9
            r11 = 1
            int r13 = r10 + -1
            byte r13 = (byte) r13
            int r14 = r13 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r11]
            u(r10, r13, r14, r15)
            r10 = r15[r9]
            r44 = r10
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r6
            r41 = r8
            java.lang.Object r6 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x0b58:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            r8 = 0
            r6.set(r8, r0)
        L_0x0b5e:
            r0 = r7[r9]
            int[] r0 = (int[]) r0
            r0 = r0[r9]
            r6 = 1
            r8 = r7[r6]
            int[] r8 = (int[]) r8
            r8 = r8[r9]
            if (r8 != r0) goto L_0x0bdf
            r10 = 5
            java.lang.Object[] r0 = new java.lang.Object[r10]
            int[] r8 = new int[r6]
            r0[r9] = r8
            int[] r10 = new int[r6]
            r0[r6] = r10
            int[] r11 = new int[r6]
            r13 = 4
            r0[r13] = r11
            r11 = r7[r13]
            int[] r11 = (int[]) r11
            r11 = r11[r9]
            r13 = r7[r6]
            int[] r13 = (int[]) r13
            r6 = r13[r9]
            r13 = r7[r9]
            int[] r13 = (int[]) r13
            r13 = r13[r9]
            r14 = 2
            r15 = r7[r14]
            java.util.List r15 = (java.util.List) r15
            r21 = 3
            r7 = r7[r21]
            java.util.List r7 = (java.util.List) r7
            int[] r10 = (int[]) r10
            r10[r9] = r6
            int[] r8 = (int[]) r8
            r8[r9] = r13
            r0[r14] = r15
            r0[r21] = r7
            r6 = 962812475(0x39635a3b, float:2.168202E-4)
            int r6 = android.support.v4.media.session.h.i(r6)
            int r6 = ~r6
            r7 = -522491524(0xffffffffe0db697c, float:-1.26482434E20)
            r7 = r7 | r6
            int r7 = ~r7
            r8 = 50369666(0x3009482, float:3.77863E-37)
            r7 = r7 | r8
            int r7 = r7 * -241
            r8 = 942370343(0x382b6e27, float:4.0872164E-5)
            int r7 = r7 + r8
            r8 = -472121858(0xffffffffe3dbfdfe, float:-8.116278E21)
            r6 = r6 | r8
            int r6 = ~r6
            r8 = -523622388(0xffffffffe0ca280c, float:-1.1653525E20)
            r6 = r6 | r8
            r8 = 241(0xf1, float:3.38E-43)
            int r6 = android.support.v4.media.session.h.k(r6, r8, r7, r11)
            int r7 = r6 << 13
            r6 = r6 ^ r7
            int r7 = r6 >>> 17
            r6 = r6 ^ r7
            r7 = 5
            int r8 = r6 << 5
            r6 = r6 ^ r8
            r7 = 4
            r0 = r0[r7]
            int[] r0 = (int[]) r0
            r0[r9] = r6
            goto L_0x0d51
        L_0x0bdf:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r10 = 1
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0c1f }
            r11[r9] = r7     // Catch:{ all -> 0x0c1f }
            r10 = 1978288609(0x75ea49e1, float:5.9399214E32)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0c1f }
            if (r10 != 0) goto L_0x0c22
            int r10 = android.graphics.Color.red(r9)     // Catch:{ all -> 0x0c1f }
            int r39 = r10 + 24
            int r10 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0c1f }
            byte r10 = (byte) r10     // Catch:{ all -> 0x0c1f }
            int r10 = r10 + 14783
            char r10 = (char) r10     // Catch:{ all -> 0x0c1f }
            int r13 = android.graphics.Color.green(r9)     // Catch:{ all -> 0x0c1f }
            int r13 = r13 + 3071
            java.lang.String r44 = "c"
            r14 = 1
            java.lang.Class[] r15 = new java.lang.Class[r14]     // Catch:{ all -> 0x0c1f }
            java.lang.Class<java.lang.Object[]> r14 = java.lang.Object[].class
            r15[r9] = r14     // Catch:{ all -> 0x0c1f }
            r42 = -1519317553(0xffffffffa5710dcf, float:-2.0908096E-16)
            r43 = 0
            r40 = r10
            r41 = r13
            r45 = r15
            java.lang.Object r10 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)     // Catch:{ all -> 0x0c1f }
            goto L_0x0c22
        L_0x0c1f:
            r0 = move-exception
            goto L_0x2113
        L_0x0c22:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0c1f }
            r13 = 0
            java.lang.Object r10 = r10.invoke(r13, r11)     // Catch:{ all -> 0x0c1f }
            r6.add(r10)
            r10 = 1
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x0c1f }
            r11[r9] = r7     // Catch:{ all -> 0x0c1f }
            r10 = -2097823969(0xffffffff82f5bf1f, float:-3.6109213E-37)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0c1f }
            if (r10 != 0) goto L_0x0c6e
            int r10 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0c1f }
            int r10 = r10 >> 16
            int r39 = r10 + 24
            int r10 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0c1f }
            int r10 = r10 + 20
            r13 = 6
            int r10 = r10 >> r13
            int r10 = 14782 - r10
            char r10 = (char) r10     // Catch:{ all -> 0x0c1f }
            int r14 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0c1f }
            int r14 = r14 + 20
            int r14 = r14 >> r13
            int r13 = 3071 - r14
            java.lang.String r44 = "e"
            r14 = 1
            java.lang.Class[] r15 = new java.lang.Class[r14]     // Catch:{ all -> 0x0c1f }
            java.lang.Class<java.lang.Object[]> r14 = java.lang.Object[].class
            r15[r9] = r14     // Catch:{ all -> 0x0c1f }
            r42 = 1383004977(0x526efb31, float:2.56604127E11)
            r43 = 0
            r40 = r10
            r41 = r13
            r45 = r15
            java.lang.Object r10 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)     // Catch:{ all -> 0x0c1f }
        L_0x0c6e:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0c1f }
            r13 = 0
            java.lang.Object r10 = r10.invoke(r13, r11)     // Catch:{ all -> 0x0c1f }
            r6.add(r10)
            r0 = r0 ^ r8
            long r10 = (long) r0
            r13 = -705529106573295616(0xf635750400000000, double:-2.6392900637167788E261)
            long r10 = r10 ^ r13
            r0 = 2
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch:{ all -> 0x20fd }
            r13 = -164268788(0xfffffffff635750c, double:NaN)
            java.lang.Long r0 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x20fd }
            r8 = 1
            r6[r8] = r0     // Catch:{ all -> 0x20fd }
            java.lang.Long r0 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x20fd }
            r6[r9] = r0     // Catch:{ all -> 0x20fd }
            byte[] r0 = $$d     // Catch:{ all -> 0x20fd }
            r8 = 8
            byte r10 = r0[r8]     // Catch:{ all -> 0x20fd }
            int r8 = -r10
            byte r8 = (byte) r8     // Catch:{ all -> 0x20fd }
            r10 = r8 | 409(0x199, float:5.73E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x20fd }
            r11 = r10 & 7
            byte r11 = (byte) r11     // Catch:{ all -> 0x20fd }
            r13 = 1
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x20fd }
            v(r8, r10, r11, r14)     // Catch:{ all -> 0x20fd }
            r8 = r14[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x20fd }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x20fd }
            r10 = 284(0x11c, float:3.98E-43)
            byte r11 = r0[r10]     // Catch:{ all -> 0x20fd }
            r10 = 1
            int r11 = r11 + r10
            byte r11 = (byte) r11     // Catch:{ all -> 0x20fd }
            r13 = r11 | 263(0x107, float:3.69E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x20fd }
            r14 = 11
            byte r0 = r0[r14]     // Catch:{ all -> 0x20fd }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x20fd }
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch:{ all -> 0x20fd }
            v(r11, r13, r0, r14)     // Catch:{ all -> 0x20fd }
            r0 = r14[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x20fd }
            r10 = 2
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x20fd }
            java.lang.Class r10 = java.lang.Long.TYPE     // Catch:{ all -> 0x20fd }
            r11[r9] = r10     // Catch:{ all -> 0x20fd }
            r13 = 1
            r11[r13] = r10     // Catch:{ all -> 0x20fd }
            java.lang.reflect.Method r0 = r8.getMethod(r0, r11)     // Catch:{ all -> 0x20fd }
            r8 = 0
            r0.invoke(r8, r6)     // Catch:{ all -> 0x20fd }
            r0 = 5
            java.lang.Object[] r6 = new java.lang.Object[r0]
            int[] r0 = new int[r13]
            r6[r9] = r0
            int[] r8 = new int[r13]
            r6[r13] = r8
            int[] r10 = new int[r13]
            r11 = 4
            r6[r11] = r10
            r10 = r7[r11]
            int[] r10 = (int[]) r10
            r10 = r10[r9]
            r11 = r7[r13]
            int[] r11 = (int[]) r11
            r11 = r11[r9]
            r13 = r7[r9]
            int[] r13 = (int[]) r13
            r13 = r13[r9]
            r14 = 2
            r15 = r7[r14]
            java.util.List r15 = (java.util.List) r15
            r21 = 3
            r7 = r7[r21]
            java.util.List r7 = (java.util.List) r7
            int[] r8 = (int[]) r8
            r8[r9] = r11
            int[] r0 = (int[]) r0
            r0[r9] = r13
            r6[r14] = r15
            r6[r21] = r7
            long r7 = android.os.SystemClock.uptimeMillis()
            int r0 = (int) r7
            r7 = 230553566(0xdbdf7de, float:1.1707696E-30)
            r7 = r7 | r0
            int r7 = ~r7
            int r7 = r7 * 623
            r8 = 1090329090(0x40fd1a02, float:7.909425)
            int r7 = r7 + r8
            int r8 = ~r0
            r11 = 143393984(0x88c04c0, float:8.42706E-34)
            r8 = r8 | r11
            int r8 = r8 * -623
            int r8 = r8 + r7
            r7 = 162354374(0x9ad54c6, float:4.1727956E-33)
            r7 = r7 | r0
            int r7 = ~r7
            r11 = -230553567(0xfffffffff2420821, float:-3.8431948E30)
            r7 = r7 | r11
            r11 = 211593176(0xc9ca7d8, float:2.4136623E-31)
            r0 = r0 | r11
            int r0 = ~r0
            r0 = r0 | r7
            r7 = 623(0x26f, float:8.73E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r7, r8, r10)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r7 = 4
            r6 = r6[r7]
            int[] r6 = (int[]) r6
            r6[r9] = r0
        L_0x0d51:
            r0 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0d9b
            int r0 = android.os.Process.myPid()
            int r0 = r0 >> 22
            int r39 = 23 - r0
            float r0 = android.media.AudioTrack.getMinVolume()
            r42 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r43 = 0
            r6 = 0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            r6 = 46014(0xb3be, float:6.448E-41)
            int r0 = r6 - r0
            char r0 = (char) r0
            int r6 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r6 = r6 >> 16
            int r6 = 901 - r6
            r7 = 3
            byte r8 = (byte) r7
            r7 = 4
            int r10 = r8 + -4
            byte r7 = (byte) r10
            r10 = 1
            int r11 = r7 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r13 = new java.lang.Object[r10]
            u(r8, r7, r11, r13)
            r7 = r13[r9]
            r44 = r7
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r6
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x0d9b:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r6 = 0
            long r7 = r0.getLong(r6)
            r10 = -1
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x0e82
            r10 = 1988(0x7c4, double:9.82E-321)
            long r7 = r7 + r10
            java.lang.Class r0 = java.lang.Class.forName(r12)
            java.lang.Class[] r10 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r10)
            java.lang.Object[] r10 = new java.lang.Object[r9]
            java.lang.Object r0 = r0.invoke(r6, r10)
            java.lang.Long r0 = (java.lang.Long) r0
            long r10 = r0.longValue()
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 < 0) goto L_0x0e82
            int r0 = f10266r
            int r0 = r0 + 59
            int r0 = r0 % 128
            f10261l = r0
            r0 = 1708790370(0x65da1262, float:1.28726875E23)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0e11
            int r0 = android.view.KeyEvent.keyCodeFromString(r1)
            int r39 = r0 + 23
            int r0 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r0 = r0 >> 16
            r6 = 46014(0xb3be, float:6.448E-41)
            int r0 = r0 + r6
            char r0 = (char) r0
            int r6 = android.graphics.Color.argb(r9, r9, r9, r9)
            int r6 = r6 + 901
            r7 = 2
            byte r8 = (byte) r7
            r7 = 3
            int r10 = r8 + -3
            byte r7 = (byte) r10
            r10 = 1
            int r11 = r7 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r13 = new java.lang.Object[r10]
            u(r8, r7, r11, r13)
            r7 = r13[r9]
            r44 = r7
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r43 = 0
            r40 = r0
            r41 = r6
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x0e11:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r6 = 0
            java.lang.Object r0 = r0.get(r6)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r6 = 4
            java.lang.Object[] r7 = new java.lang.Object[r6]
            r6 = 1
            int[] r8 = new int[r6]
            r7[r6] = r8
            int[] r8 = new int[r6]
            r10 = 2
            r7[r10] = r8
            int[] r11 = new int[r6]
            r6 = 3
            r7[r6] = r11
            r13 = r0[r6]
            int[] r13 = (int[]) r13
            r6 = r13[r9]
            r13 = r0[r10]
            int[] r13 = (int[]) r13
            r10 = r13[r9]
            r0 = r0[r9]
            java.lang.String[] r0 = (java.lang.String[]) r0
            int[] r11 = (int[]) r11
            r11[r9] = r6
            int[] r8 = (int[]) r8
            r8[r9] = r10
            r7[r9] = r0
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r10 = r0.maxMemory()
            int r0 = (int) r10
            int r6 = ~r0
            r8 = 536975480(0x20019878, float:1.0977173E-19)
            r6 = r6 | r8
            int r6 = r6 * 1324
            r8 = -281463619(0xffffffffef3934bd, float:-5.7318483E28)
            int r6 = r6 + r8
            r8 = 738958078(0x2c0b9afe, float:1.9839126E-12)
            r8 = r8 | r0
            int r8 = ~r8
            r10 = -485122695(0xffffffffe3159d79, float:-2.759912E21)
            r0 = r0 | r10
            int r0 = ~r0
            r0 = r0 | r8
            r8 = -1324(0xfffffffffffffad4, float:NaN)
            r10 = -835596416(0xffffffffce31cf80, float:-7.4579149E8)
            int r0 = android.support.v4.media.session.h.k(r0, r8, r6, r10)
            int r6 = r0 << 13
            r0 = r0 ^ r6
            int r6 = r0 >>> 17
            r0 = r0 ^ r6
            r6 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r6 = 1
            r8 = r7[r6]
            int[] r8 = (int[]) r8
            r8[r9] = r0
        L_0x0e7f:
            r0 = 2
            goto L_0x0f7b
        L_0x0e82:
            r6 = 1
            r0 = -1506330834(0xffffffffa637372e, float:-6.356566E-16)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0c1f }
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0c1f }
            r7[r9] = r0     // Catch:{ all -> 0x0c1f }
            r0 = -1014050091(0xffffffffc38ed2d5, float:-285.64713)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0c1f }
            if (r0 != 0) goto L_0x0ec2
            int r0 = android.view.View.getDefaultSize(r9, r9)     // Catch:{ all -> 0x0c1f }
            int r39 = r0 + 22
            int r0 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0c1f }
            int r0 = r0 >> 16
            char r0 = (char) r0     // Catch:{ all -> 0x0c1f }
            int r6 = android.text.TextUtils.getOffsetAfter(r1, r9)     // Catch:{ all -> 0x0c1f }
            int r6 = r6 + 879
            r8 = 1
            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x0c1f }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0c1f }
            r10[r9] = r8     // Catch:{ all -> 0x0c1f }
            r42 = 320182011(0x131596fb, float:1.8880883E-27)
            r43 = 0
            r44 = 0
            r40 = r0
            r41 = r6
            r45 = r10
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)     // Catch:{ all -> 0x0c1f }
        L_0x0ec2:
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0     // Catch:{ all -> 0x0c1f }
            java.lang.Object r0 = r0.newInstance(r7)     // Catch:{ all -> 0x0c1f }
            java.lang.Object[] r7 = com.facetec.sdk.bm.b$596e44df(r0)
            r0 = 1708790370(0x65da1262, float:1.28726875E23)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0f10
            int r0 = android.view.View.getDefaultSize(r9, r9)
            int r39 = 23 - r0
            int r0 = android.os.Process.myPid()
            int r0 = r0 >> 22
            r6 = 46014(0xb3be, float:6.448E-41)
            int r0 = r0 + r6
            char r0 = (char) r0
            int r6 = android.text.TextUtils.indexOf(r1, r1, r9)
            int r6 = r6 + 901
            r8 = 2
            byte r10 = (byte) r8
            r8 = 3
            int r11 = r10 + -3
            byte r8 = (byte) r11
            r11 = 1
            int r13 = r8 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r14 = new java.lang.Object[r11]
            u(r10, r8, r13, r14)
            r8 = r14[r9]
            r44 = r8
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r43 = 0
            r40 = r0
            r41 = r6
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x0f10:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r6 = 0
            r0.set(r6, r7)
            java.lang.Class r0 = java.lang.Class.forName(r12)     // Catch:{ Exception -> 0x210d }
            java.lang.Class[] r8 = new java.lang.Class[r9]     // Catch:{ Exception -> 0x210d }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r8)     // Catch:{ Exception -> 0x210d }
            java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x210d }
            java.lang.Object r0 = r0.invoke(r6, r8)     // Catch:{ Exception -> 0x210d }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x210d }
            long r10 = r0.longValue()     // Catch:{ Exception -> 0x210d }
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            r6 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)
            if (r6 != 0) goto L_0x0f73
            int r6 = android.view.KeyEvent.getDeadChar(r9, r9)
            int r39 = r6 + 23
            int r6 = android.text.TextUtils.indexOf(r1, r1, r9)
            r8 = 46014(0xb3be, float:6.448E-41)
            int r6 = r8 - r6
            char r6 = (char) r6
            int r8 = android.text.TextUtils.indexOf(r1, r1, r9)
            int r8 = r8 + 901
            r10 = 3
            byte r11 = (byte) r10
            r10 = 4
            int r13 = r11 + -4
            byte r10 = (byte) r13
            r13 = 1
            int r14 = r10 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r13]
            u(r11, r10, r14, r15)
            r10 = r15[r9]
            r44 = r10
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r43 = 0
            r40 = r6
            r41 = r8
            java.lang.Object r6 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x0f73:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            r8 = 0
            r6.set(r8, r0)
            goto L_0x0e7f
        L_0x0f7b:
            r6 = r7[r0]
            int[] r6 = (int[]) r6
            r6 = r6[r9]
            r8 = 3
            r10 = r7[r8]
            int[] r10 = (int[]) r10
            r10 = r10[r9]
            if (r10 != r6) goto L_0x0ffd
            r11 = 4
            java.lang.Object[] r6 = new java.lang.Object[r11]
            r10 = 1
            int[] r11 = new int[r10]
            r6[r10] = r11
            int[] r11 = new int[r10]
            r6[r0] = r11
            int[] r13 = new int[r10]
            r6[r8] = r13
            r14 = r7[r10]
            int[] r14 = (int[]) r14
            r10 = r14[r9]
            r14 = r7[r8]
            int[] r14 = (int[]) r14
            r8 = r14[r9]
            r14 = r7[r0]
            int[] r14 = (int[]) r14
            r0 = r14[r9]
            r7 = r7[r9]
            java.lang.String[] r7 = (java.lang.String[]) r7
            int[] r13 = (int[]) r13
            r13[r9] = r8
            int[] r11 = (int[]) r11
            r11[r9] = r0
            r6[r9] = r7
            int r0 = android.support.v4.media.session.h.h()
            r7 = 423450940(0x193d593c, float:9.789092E-24)
            r7 = r7 | r0
            int r7 = ~r7
            int r8 = ~r0
            r11 = -287393801(0xffffffffeedeb7f7, float:-3.4464036E28)
            r11 = r11 | r8
            int r11 = ~r11
            r7 = r7 | r11
            int r7 = r7 * -406
            r11 = 31104577(0x1da9e41, float:8.0307636E-38)
            int r7 = r7 + r11
            r11 = 964680124(0x397fd9bc, float:2.4399807E-4)
            r11 = r11 | r8
            int r11 = ~r11
            int r11 = r11 * -406
            int r11 = r11 + r7
            r7 = -677286325(0xffffffffd7a16e4b, float:-3.54990154E14)
            r0 = r0 | r7
            int r0 = ~r0
            r7 = -423450941(0xffffffffe6c2a6c3, float:-4.5960765E23)
            r7 = r7 | r8
            int r7 = ~r7
            r0 = r0 | r7
            r7 = 406(0x196, float:5.69E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r7, r11, r10)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r7 = 1
            r6 = r6[r7]
            int[] r6 = (int[]) r6
            r6[r9] = r0
        L_0x0ffa:
            r0 = 2
            goto L_0x10e6
        L_0x0ffd:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r8 = r7[r9]
            java.lang.String[] r8 = (java.lang.String[]) r8
            if (r8 == 0) goto L_0x1014
            r11 = 0
        L_0x1009:
            int r13 = r8.length
            if (r11 >= r13) goto L_0x1014
            r13 = r8[r11]
            r0.add(r13)
            r13 = 1
            int r11 = r11 + r13
            goto L_0x1009
        L_0x1014:
            r0 = r6 ^ r10
            long r10 = (long) r0
            r13 = 4852330038135095296(0x4356f07600000000, double:2.58273563377664E16)
            long r10 = r10 ^ r13
            r0 = 2
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch:{ all -> 0x20fd }
            r13 = 1129771124(0x4356f074, double:5.581811E-315)
            java.lang.Long r0 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x20fd }
            r8 = 1
            r6[r8] = r0     // Catch:{ all -> 0x20fd }
            java.lang.Long r0 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x20fd }
            r6[r9] = r0     // Catch:{ all -> 0x20fd }
            byte[] r0 = $$d     // Catch:{ all -> 0x20fd }
            r8 = 8
            byte r10 = r0[r8]     // Catch:{ all -> 0x20fd }
            int r8 = -r10
            byte r8 = (byte) r8     // Catch:{ all -> 0x20fd }
            r10 = r8 | 428(0x1ac, float:6.0E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x20fd }
            r11 = 56
            byte r13 = r0[r11]     // Catch:{ all -> 0x20fd }
            r11 = 1
            int r13 = r13 - r11
            byte r13 = (byte) r13     // Catch:{ all -> 0x20fd }
            java.lang.Object[] r14 = new java.lang.Object[r11]     // Catch:{ all -> 0x20fd }
            v(r8, r10, r13, r14)     // Catch:{ all -> 0x20fd }
            r8 = r14[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x20fd }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x20fd }
            r10 = 284(0x11c, float:3.98E-43)
            byte r11 = r0[r10]     // Catch:{ all -> 0x20fd }
            r10 = 1
            int r11 = r11 + r10
            byte r11 = (byte) r11     // Catch:{ all -> 0x20fd }
            r13 = r11 | 263(0x107, float:3.69E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x20fd }
            r14 = 11
            byte r0 = r0[r14]     // Catch:{ all -> 0x20fd }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x20fd }
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch:{ all -> 0x20fd }
            v(r11, r13, r0, r14)     // Catch:{ all -> 0x20fd }
            r0 = r14[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x20fd }
            r10 = 2
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x20fd }
            java.lang.Class r10 = java.lang.Long.TYPE     // Catch:{ all -> 0x20fd }
            r11[r9] = r10     // Catch:{ all -> 0x20fd }
            r13 = 1
            r11[r13] = r10     // Catch:{ all -> 0x20fd }
            java.lang.reflect.Method r0 = r8.getMethod(r0, r11)     // Catch:{ all -> 0x20fd }
            r8 = 0
            r0.invoke(r8, r6)     // Catch:{ all -> 0x20fd }
            r0 = 4
            java.lang.Object[] r6 = new java.lang.Object[r0]
            int[] r0 = new int[r13]
            r6[r13] = r0
            int[] r0 = new int[r13]
            r8 = 2
            r6[r8] = r0
            int[] r10 = new int[r13]
            r11 = 3
            r6[r11] = r10
            r14 = r7[r13]
            int[] r14 = (int[]) r14
            r13 = r14[r9]
            r14 = r7[r11]
            int[] r14 = (int[]) r14
            r11 = r14[r9]
            r14 = r7[r8]
            int[] r14 = (int[]) r14
            r8 = r14[r9]
            r7 = r7[r9]
            java.lang.String[] r7 = (java.lang.String[]) r7
            int[] r10 = (int[]) r10
            r10[r9] = r11
            int[] r0 = (int[]) r0
            r0[r9] = r8
            r6[r9] = r7
            int r0 = java.lang.Thread.activeCount()
            r7 = 248849627(0xed524db, float:5.2544045E-30)
            r7 = r7 | r0
            int r7 = ~r7
            r8 = 287463680(0x11225900, float:1.2806972E-28)
            r7 = r7 | r8
            r8 = 104(0x68, float:1.46E-43)
            int r7 = r7 * 104
            r8 = -375240673(0xffffffffe9a2481f, float:-2.452332E25)
            int r7 = r7 + r8
            int r8 = ~r0
            r10 = -33628297(0xfffffffffdfedf77, float:-4.2348026E37)
            r8 = r8 | r10
            int r8 = ~r8
            int r8 = r8 * -104
            int r8 = r8 + r7
            r7 = 502685011(0x1df65d53, float:6.5212153E-21)
            r0 = r0 | r7
            r7 = 104(0x68, float:1.46E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r7, r8, r13)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r7 = 1
            r6 = r6[r7]
            int[] r6 = (int[]) r6
            r6[r9] = r0
            goto L_0x0ffa
        L_0x10e6:
            int r6 = android.support.v4.media.session.h.i(r0)
            r0 = -1151088192(0xffffffffbb63c9c0, float:-0.0034757704)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x112d
            int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r0 = r0 >> 16
            int r39 = r0 + 24
            int r0 = android.os.Process.myPid()
            int r0 = r0 >> 22
            char r0 = (char) r0
            int r7 = android.graphics.Color.red(r9)
            int r7 = 522 - r7
            int r8 = $$b
            r8 = r8 & 26
            byte r8 = (byte) r8
            r10 = -1
            byte r11 = (byte) r10
            r10 = 1
            int r13 = r11 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r14 = new java.lang.Object[r10]
            u(r8, r11, r13, r14)
            r8 = r14[r9]
            r44 = r8
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = 1811451374(0x6bf88dee, float:6.009677E26)
            r43 = 0
            r40 = r0
            r41 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x112d:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r7 = 0
            long r10 = r0.getLong(r7)
            r13 = -1
            int r0 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r0 == 0) goto L_0x1215
            r13 = 1877(0x755, double:9.274E-321)
            long r10 = r10 + r13
            java.lang.Class r0 = java.lang.Class.forName(r12)
            java.lang.Class[] r8 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r8)
            java.lang.Object[] r8 = new java.lang.Object[r9]
            java.lang.Object r0 = r0.invoke(r7, r8)
            java.lang.Long r0 = (java.lang.Long) r0
            long r7 = r0.longValue()
            int r0 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r0 < 0) goto L_0x1215
            r0 = -1153858755(0xffffffffbb39833d, float:-0.0028306984)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1198
            int r0 = android.os.Process.getGidForName(r1)
            int r39 = 23 - r0
            long r7 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)
            r42 = 1805829907(0x6ba2c713, float:3.9357217E26)
            r43 = 0
            int r0 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            char r0 = (char) r0
            r7 = 0
            float r8 = android.util.TypedValue.complexToFraction(r9, r7, r7)
            int r8 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            int r7 = r8 + 522
            r8 = 5
            byte r10 = (byte) r8
            r8 = -1
            byte r11 = (byte) r8
            r8 = 1
            int r13 = r11 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r14 = new java.lang.Object[r8]
            u(r10, r11, r13, r14)
            r8 = r14[r9]
            r44 = r8
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x1198:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r7 = 0
            java.lang.Object r0 = r0.get(r7)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r7 = 4
            java.lang.Object[] r8 = new java.lang.Object[r7]
            r7 = 1
            int[] r10 = new int[r7]
            r8[r9] = r10
            int[] r10 = new int[r7]
            r11 = 2
            r8[r11] = r10
            int[] r13 = new int[r7]
            r14 = 3
            r8[r14] = r13
            r15 = r0[r14]
            int[] r15 = (int[]) r15
            r14 = r15[r9]
            r15 = r0[r11]
            int[] r15 = (int[]) r15
            r11 = r15[r9]
            r0 = r0[r7]
            java.lang.String r0 = (java.lang.String) r0
            int[] r13 = (int[]) r13
            r13[r9] = r14
            int[] r10 = (int[]) r10
            r10[r9] = r11
            r8[r7] = r0
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            int r0 = r0.getPriority()
            int r7 = ~r0
            r10 = -915077730(0xffffffffc975059e, float:-1003609.9)
            r10 = r10 | r7
            int r10 = ~r10
            r11 = -438010997(0xffffffffe5e47b8b, float:-1.34872315E23)
            r10 = r10 | r11
            r13 = 915077729(0x368afa61, float:4.1418684E-6)
            r13 = r13 | r0
            int r13 = ~r13
            r10 = r10 | r13
            int r10 = r10 * -564
            r13 = -164213511(0xfffffffff6364cf9, float:-9.243742E32)
            int r10 = r10 + r13
            r13 = -135332885(0xfffffffff7eefbeb, float:-9.694345E33)
            r0 = r0 | r13
            int r0 = ~r0
            int r0 = r0 * 1128
            int r0 = r0 + r10
            r7 = r7 | r11
            int r7 = ~r7
            r10 = -1050410614(0xffffffffc164018a, float:-14.250376)
            r7 = r7 | r10
            r10 = 564(0x234, float:7.9E-43)
            r11 = 1040657678(0x3e072d0e, float:0.13200781)
            int r0 = android.support.v4.media.session.h.k(r7, r10, r0, r11)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r10 = r0 << 5
            r0 = r0 ^ r10
            r7 = r8[r9]
            int[] r7 = (int[]) r7
            r7[r9] = r0
        L_0x1212:
            r0 = 2
            goto L_0x1328
        L_0x1215:
            r0 = 2
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch:{ all -> 0x20ff }
            r0 = 1040657678(0x3e072d0e, float:0.13200781)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x20ff }
            r8 = 1
            r7[r8] = r0     // Catch:{ all -> 0x20ff }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x20ff }
            r7[r9] = r0     // Catch:{ all -> 0x20ff }
            byte[] r0 = $$d     // Catch:{ all -> 0x20ff }
            r8 = 8
            byte r10 = r0[r8]     // Catch:{ all -> 0x20ff }
            int r8 = -r10
            byte r8 = (byte) r8     // Catch:{ all -> 0x20ff }
            r10 = 449(0x1c1, float:6.29E-43)
            short r10 = (short) r10     // Catch:{ all -> 0x20ff }
            r11 = 5
            byte r13 = r0[r11]     // Catch:{ all -> 0x20ff }
            int r11 = -r13
            byte r11 = (byte) r11     // Catch:{ all -> 0x20ff }
            r13 = 1
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x20ff }
            v(r8, r10, r11, r14)     // Catch:{ all -> 0x20ff }
            r8 = r14[r9]     // Catch:{ all -> 0x20ff }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x20ff }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x20ff }
            r10 = 56
            byte r11 = r0[r10]     // Catch:{ all -> 0x20ff }
            r10 = 1
            int r11 = r11 - r10
            byte r10 = (byte) r11     // Catch:{ all -> 0x20ff }
            r11 = 111(0x6f, float:1.56E-43)
            byte r13 = r0[r11]     // Catch:{ all -> 0x20ff }
            int r11 = -r13
            short r11 = (short) r11     // Catch:{ all -> 0x20ff }
            r13 = 11
            byte r0 = r0[r13]     // Catch:{ all -> 0x20ff }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x20ff }
            r13 = 1
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x20ff }
            v(r10, r11, r0, r14)     // Catch:{ all -> 0x20ff }
            r0 = r14[r9]     // Catch:{ all -> 0x20ff }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x20ff }
            r10 = 2
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x20ff }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x20ff }
            r11[r9] = r10     // Catch:{ all -> 0x20ff }
            r13 = 1
            r11[r13] = r10     // Catch:{ all -> 0x20ff }
            java.lang.reflect.Method r0 = r8.getMethod(r0, r11)     // Catch:{ all -> 0x20ff }
            r8 = 0
            java.lang.Object r0 = r0.invoke(r8, r7)     // Catch:{ all -> 0x20ff }
            r8 = r0
            java.lang.Object[] r8 = (java.lang.Object[]) r8     // Catch:{ all -> 0x20ff }
            r0 = -1153858755(0xffffffffbb39833d, float:-0.0028306984)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x12b7
            int r0 = android.text.TextUtils.indexOf(r1, r1, r9)
            int r39 = 24 - r0
            long r10 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)
            r42 = 1805829907(0x6ba2c713, float:3.9357217E26)
            r43 = 0
            int r0 = (r10 > r26 ? 1 : (r10 == r26 ? 0 : -1))
            char r0 = (char) r0
            int r7 = android.graphics.ImageFormat.getBitsPerPixel(r9)
            int r7 = 521 - r7
            r10 = 5
            byte r11 = (byte) r10
            r10 = -1
            byte r13 = (byte) r10
            r10 = 1
            int r14 = r13 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r10]
            u(r11, r13, r14, r15)
            r10 = r15[r9]
            r44 = r10
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x12b7:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r7 = 0
            r0.set(r7, r8)
            java.lang.Class r0 = java.lang.Class.forName(r12)     // Catch:{ Exception -> 0x2107 }
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ Exception -> 0x2107 }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r10)     // Catch:{ Exception -> 0x2107 }
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x2107 }
            java.lang.Object r0 = r0.invoke(r7, r10)     // Catch:{ Exception -> 0x2107 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x2107 }
            long r10 = r0.longValue()     // Catch:{ Exception -> 0x2107 }
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            r7 = -1151088192(0xffffffffbb63c9c0, float:-0.0034757704)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)
            if (r7 != 0) goto L_0x131c
            int r7 = android.view.View.combineMeasuredStates(r9, r9)
            int r39 = 24 - r7
            int r7 = android.text.TextUtils.getOffsetAfter(r1, r9)
            char r7 = (char) r7
            int r10 = android.view.ViewConfiguration.getTouchSlop()
            r11 = 8
            int r10 = r10 >> r11
            int r10 = 522 - r10
            int r11 = $$b
            r11 = r11 & 26
            byte r11 = (byte) r11
            r13 = -1
            byte r14 = (byte) r13
            r13 = 1
            int r15 = r14 + 1
            byte r15 = (byte) r15
            r16 = r8
            java.lang.Object[] r8 = new java.lang.Object[r13]
            u(r11, r14, r15, r8)
            r8 = r8[r9]
            r44 = r8
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = 1811451374(0x6bf88dee, float:6.009677E26)
            r43 = 0
            r40 = r7
            r41 = r10
            java.lang.Object r7 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
            goto L_0x131e
        L_0x131c:
            r16 = r8
        L_0x131e:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r8 = 0
            r7.set(r8, r0)
            r8 = r16
            goto L_0x1212
        L_0x1328:
            r7 = r8[r0]
            int[] r7 = (int[]) r7
            r7 = r7[r9]
            r10 = 3
            r11 = r8[r10]
            int[] r11 = (int[]) r11
            r11 = r11[r9]
            if (r11 != r7) goto L_0x139f
            r13 = 4
            java.lang.Object[] r7 = new java.lang.Object[r13]
            r11 = 1
            int[] r13 = new int[r11]
            r7[r9] = r13
            int[] r13 = new int[r11]
            r7[r0] = r13
            int[] r14 = new int[r11]
            r7[r10] = r14
            r15 = r8[r9]
            int[] r15 = (int[]) r15
            r15 = r15[r9]
            r16 = r8[r10]
            int[] r16 = (int[]) r16
            r10 = r16[r9]
            r16 = r8[r0]
            int[] r16 = (int[]) r16
            r0 = r16[r9]
            r8 = r8[r11]
            java.lang.String r8 = (java.lang.String) r8
            int[] r14 = (int[]) r14
            r14[r9] = r10
            int[] r13 = (int[]) r13
            r13[r9] = r0
            r7[r11] = r8
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r10 = r0.totalMemory()
            int r0 = (int) r10
            r8 = -292789151(0xffffffffee8c6461, float:-2.1724626E28)
            r10 = r8 | r0
            int r10 = ~r10
            r11 = -1060299576(0xffffffffc0cd1cc8, float:-6.4097633)
            r10 = r10 | r11
            int r10 = r10 * -964
            r11 = 207412973(0xc5cdeed, float:1.7015268E-31)
            int r10 = r10 + r11
            int r0 = ~r0
            r0 = r0 | r8
            int r0 = ~r0
            r8 = 4266120(0x411888, float:5.978107E-39)
            r0 = r0 | r8
            r8 = -964(0xfffffffffffffc3c, float:NaN)
            int r0 = android.support.v4.media.session.h.k(r0, r8, r10, r15)
            int r8 = r0 << 13
            r0 = r0 ^ r8
            int r8 = r0 >>> 17
            r0 = r0 ^ r8
            r8 = 5
            int r10 = r0 << 5
            r0 = r0 ^ r10
            r7 = r7[r9]
            int[] r7 = (int[]) r7
            r7[r9] = r0
            goto L_0x14c3
        L_0x139f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10 = 1
            r13 = r8[r10]
            java.lang.String r13 = (java.lang.String) r13
            r0.add(r13)
            java.lang.Class r0 = java.lang.Class.forName(r3)
            java.lang.Class[] r10 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getMethod(r4, r10)
            r10 = 0
            java.lang.Object r0 = r0.invoke(r10, r10)
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x13db
            boolean r10 = r0 instanceof android.content.ContextWrapper
            if (r10 == 0) goto L_0x13d7
            int r10 = f10261l
            int r10 = r10 + 83
            int r10 = r10 % 128
            f10266r = r10
            r10 = r0
            android.content.ContextWrapper r10 = (android.content.ContextWrapper) r10
            android.content.Context r10 = r10.getBaseContext()
            if (r10 == 0) goto L_0x13d5
            goto L_0x13d7
        L_0x13d5:
            r0 = 0
            goto L_0x13db
        L_0x13d7:
            android.content.Context r0 = r0.getApplicationContext()
        L_0x13db:
            android.os.Looper r10 = android.os.Looper.myLooper()
            if (r10 != 0) goto L_0x13e2
            r0 = 0
        L_0x13e2:
            r7 = r7 ^ r11
            long r10 = (long) r7
            r13 = -3431284428297469952(0xd061a0fe00000000, double:-1.6330274815697213E79)
            long r10 = r10 ^ r13
            r7 = 3
            java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ all -> 0x20fd }
            r14 = -798908178(0xffffffffd061a0ee, double:NaN)
            java.lang.Long r7 = java.lang.Long.valueOf(r14)     // Catch:{ all -> 0x20fd }
            r14 = 2
            r13[r14] = r7     // Catch:{ all -> 0x20fd }
            java.lang.Long r7 = java.lang.Long.valueOf(r10)     // Catch:{ all -> 0x20fd }
            r10 = 1
            r13[r10] = r7     // Catch:{ all -> 0x20fd }
            r13[r9] = r0     // Catch:{ all -> 0x20fd }
            byte[] r0 = $$d     // Catch:{ all -> 0x20fd }
            r7 = 8
            byte r10 = r0[r7]     // Catch:{ all -> 0x20fd }
            int r7 = -r10
            byte r7 = (byte) r7     // Catch:{ all -> 0x20fd }
            r10 = 3
            byte r11 = r0[r10]     // Catch:{ all -> 0x20fd }
            r10 = 1
            int r11 = r11 + r10
            short r11 = (short) r11     // Catch:{ all -> 0x20fd }
            r14 = 56
            byte r15 = r0[r14]     // Catch:{ all -> 0x20fd }
            int r15 = r15 - r10
            byte r14 = (byte) r15     // Catch:{ all -> 0x20fd }
            java.lang.Object[] r15 = new java.lang.Object[r10]     // Catch:{ all -> 0x20fd }
            v(r7, r11, r14, r15)     // Catch:{ all -> 0x20fd }
            r7 = r15[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x20fd }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x20fd }
            r10 = 56
            byte r11 = r0[r10]     // Catch:{ all -> 0x20fd }
            r10 = 1
            int r11 = r11 - r10
            byte r10 = (byte) r11     // Catch:{ all -> 0x20fd }
            r11 = 111(0x6f, float:1.56E-43)
            byte r11 = r0[r11]     // Catch:{ all -> 0x20fd }
            int r11 = -r11
            short r11 = (short) r11     // Catch:{ all -> 0x20fd }
            r14 = 11
            byte r0 = r0[r14]     // Catch:{ all -> 0x20fd }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x20fd }
            r14 = 1
            java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x20fd }
            v(r10, r11, r0, r15)     // Catch:{ all -> 0x20fd }
            r0 = r15[r9]     // Catch:{ all -> 0x20fd }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x20fd }
            r10 = 3
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x20fd }
            r11[r9] = r5     // Catch:{ all -> 0x20fd }
            java.lang.Class r10 = java.lang.Long.TYPE     // Catch:{ all -> 0x20fd }
            r14 = 1
            r11[r14] = r10     // Catch:{ all -> 0x20fd }
            r15 = 2
            r11[r15] = r10     // Catch:{ all -> 0x20fd }
            java.lang.reflect.Method r0 = r7.getMethod(r0, r11)     // Catch:{ all -> 0x20fd }
            r7 = 0
            r0.invoke(r7, r13)     // Catch:{ all -> 0x20fd }
            r0 = 4
            java.lang.Object[] r7 = new java.lang.Object[r0]
            int[] r0 = new int[r14]
            r7[r9] = r0
            int[] r0 = new int[r14]
            r7[r15] = r0
            int[] r10 = new int[r14]
            r11 = 3
            r7[r11] = r10
            r13 = r8[r9]
            int[] r13 = (int[]) r13
            r13 = r13[r9]
            r16 = r8[r11]
            int[] r16 = (int[]) r16
            r11 = r16[r9]
            r16 = r8[r15]
            int[] r16 = (int[]) r16
            r15 = r16[r9]
            r8 = r8[r14]
            java.lang.String r8 = (java.lang.String) r8
            int[] r10 = (int[]) r10
            r10[r9] = r11
            int[] r0 = (int[]) r0
            r0[r9] = r15
            r7[r14] = r8
            int r0 = android.os.Process.myTid()
            r8 = -575209473(0xffffffffddb6ffff, float:-1.64831733E18)
            int r10 = ~r0
            r8 = r8 | r10
            int r8 = ~r8
            r10 = 777879253(0x2e5d7ed5, float:5.0362232E-11)
            r10 = r10 | r0
            int r10 = ~r10
            r8 = r8 | r10
            int r8 = r8 * -272
            r10 = 2064827653(0x7b12c505, float:7.620714E35)
            int r8 = r8 + r10
            r10 = -575215621(0xffffffffddb6e7fb, float:-1.64747235E18)
            r10 = r10 | r0
            int r10 = ~r10
            r11 = 6148(0x1804, float:8.615E-42)
            r10 = r10 | r11
            int r10 = r10 * -272
            int r10 = r10 + r8
            r8 = 575215620(0x22491804, float:2.7253293E-18)
            r0 = r0 | r8
            int r0 = ~r0
            r8 = 777873105(0x2e5d66d1, float:5.03409E-11)
            r0 = r0 | r8
            r8 = 272(0x110, float:3.81E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r8, r10, r13)
            int r8 = r0 << 13
            r0 = r0 ^ r8
            int r8 = r0 >>> 17
            r0 = r0 ^ r8
            r8 = 5
            int r10 = r0 << 5
            r0 = r0 ^ r10
            r7 = r7[r9]
            int[] r7 = (int[]) r7
            r7[r9] = r0
        L_0x14c3:
            r0 = -1482540161(0xffffffffa7a23b7f, float:-4.502854E-15)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1507
            r0 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r0)
            int r39 = r7 + -24
            char r7 = android.text.AndroidCharacter.getMirror(r0)
            int r7 = r7 + -48
            char r0 = (char) r7
            long r7 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r42 = 2000256849(0x77397f51, float:3.7623328E33)
            r43 = 0
            int r10 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            int r7 = r10 + 783
            r8 = 2
            byte r10 = (byte) r8
            r8 = 3
            int r11 = r10 + -3
            byte r8 = (byte) r11
            r11 = 1
            int r13 = r8 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r14 = new java.lang.Object[r11]
            u(r10, r8, r13, r14)
            r8 = r14[r9]
            r44 = r8
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x1507:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r7 = 0
            long r10 = r0.getLong(r7)
            r13 = -1
            int r0 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r0 == 0) goto L_0x15e1
            r13 = 2040(0x7f8, double:1.008E-320)
            long r10 = r10 + r13
            java.lang.Class r0 = java.lang.Class.forName(r12)
            java.lang.Class[] r8 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r8)
            java.lang.Object[] r8 = new java.lang.Object[r9]
            java.lang.Object r0 = r0.invoke(r7, r8)
            java.lang.Long r0 = (java.lang.Long) r0
            long r7 = r0.longValue()
            int r0 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r0 < 0) goto L_0x15e1
            r0 = -1481616640(0xffffffffa7b05300, float:-4.89398E-15)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1570
            int r0 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r0 = (byte) r0
            int r39 = r0 + 25
            int r0 = android.graphics.Color.blue(r9)
            char r0 = (char) r0
            int r7 = android.view.View.combineMeasuredStates(r9, r9)
            int r7 = 784 - r7
            r8 = 3
            byte r10 = (byte) r8
            r8 = 4
            int r11 = r10 + -4
            byte r8 = (byte) r11
            r11 = 1
            int r13 = r8 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r14 = new java.lang.Object[r11]
            u(r10, r8, r13, r14)
            r8 = r14[r9]
            r44 = r8
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = 1999312686(0x772b172e, float:3.4701285E33)
            r43 = 0
            r40 = r0
            r41 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x1570:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r7 = 0
            java.lang.Object r0 = r0.get(r7)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r7 = 3
            java.lang.Object[] r8 = new java.lang.Object[r7]
            r7 = 1
            int[] r10 = new int[r7]
            r8[r9] = r10
            int[] r10 = new int[r7]
            r8[r7] = r10
            int[] r11 = new int[r7]
            r13 = 2
            r8[r13] = r11
            r14 = r0[r7]
            int[] r14 = (int[]) r14
            r7 = r14[r9]
            r0 = r0[r13]
            int[] r0 = (int[]) r0
            r0 = r0[r9]
            int[] r10 = (int[]) r10
            r10[r9] = r7
            int[] r11 = (int[]) r11
            r11[r9] = r0
            int r0 = android.os.Process.myTid()
            int r7 = ~r0
            r10 = -134293634(0xfffffffff7fed77e, float:-1.033761E34)
            r7 = r7 | r10
            int r7 = ~r7
            r10 = 1071382461(0x3fdbffbd, float:1.718742)
            r10 = r10 | r0
            int r10 = ~r10
            r7 = r7 | r10
            int r7 = r7 * -302
            r10 = -1054901365(0xffffffffc11f7b8b, float:-9.967662)
            int r7 = r7 + r10
            r10 = -134293634(0xfffffffff7fed77e, float:-1.033761E34)
            r10 = r10 | r0
            int r10 = ~r10
            int r10 = r10 * -604
            int r10 = r10 + r7
            r7 = 937088828(0x37dad73c, float:2.6087851E-5)
            r0 = r0 | r7
            int r0 = ~r0
            r7 = 30562084(0x1d25724, float:7.726686E-38)
            r0 = r0 | r7
            r7 = 302(0x12e, float:4.23E-43)
            r11 = -320953902(0xffffffffecdea1d2, float:-2.1531657E27)
            int r0 = android.support.v4.media.session.h.k(r0, r7, r10, r11)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r10 = r0 << 5
            r0 = r0 ^ r10
            r7 = r8[r9]
            int[] r7 = (int[]) r7
            r7[r9] = r0
        L_0x15de:
            r0 = 2
            goto L_0x1790
        L_0x15e1:
            java.lang.Class r0 = java.lang.Class.forName(r3)
            java.lang.Class[] r7 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getMethod(r4, r7)
            r7 = 0
            java.lang.Object r0 = r0.invoke(r7, r7)
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x1608
            boolean r7 = r0 instanceof android.content.ContextWrapper
            if (r7 == 0) goto L_0x1604
            r7 = r0
            android.content.ContextWrapper r7 = (android.content.ContextWrapper) r7
            android.content.Context r7 = r7.getBaseContext()
            if (r7 == 0) goto L_0x1602
            goto L_0x1604
        L_0x1602:
            r0 = 0
            goto L_0x1608
        L_0x1604:
            android.content.Context r0 = r0.getApplicationContext()
        L_0x1608:
            int r7 = android.view.View.MeasureSpec.getSize(r9)
            int r7 = -106 - r7
            byte r7 = (byte) r7
            r8 = -2009472943(0xffffffff8839e051, float:-5.5935095E-34)
            int r10 = android.graphics.Color.green(r9)
            int r40 = r8 - r10
            float r8 = android.util.TypedValue.complexToFloat(r9)
            r10 = -120820037(0xfffffffff8cc6ebb, float:-3.3171076E34)
            r11 = 0
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            int r41 = -60 - r8
            r8 = 48
            int r11 = android.text.TextUtils.lastIndexOf(r1, r8, r9, r9)
            int r8 = -43 - r11
            short r8 = (short) r8
            int r11 = android.view.ViewConfiguration.getWindowTouchSlop()
            r13 = 8
            int r11 = r11 >> r13
            int r43 = r10 - r11
            r10 = 1
            java.lang.Object[] r11 = new java.lang.Object[r10]
            r39 = r7
            r42 = r8
            r44 = r11
            q(r39, r40, r41, r42, r43, r44)
            r7 = r11[r9]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = r7.intern()
            r8 = 5
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x0c1f }
            r8 = 144(0x90, float:2.02E-43)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0c1f }
            r11 = 4
            r10[r11] = r8     // Catch:{ all -> 0x0c1f }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0c1f }
            r11 = 3
            r10[r11] = r8     // Catch:{ all -> 0x0c1f }
            r8 = -320953902(0xffffffffecdea1d2, float:-2.1531657E27)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0c1f }
            r11 = 2
            r10[r11] = r8     // Catch:{ all -> 0x0c1f }
            r8 = 1
            r10[r8] = r7     // Catch:{ all -> 0x0c1f }
            r10[r9] = r0     // Catch:{ all -> 0x0c1f }
            r7 = -487019631(0xffffffffe2f8ab91, float:-2.2935776E21)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0c1f }
            if (r7 != 0) goto L_0x16c7
            int r7 = android.text.TextUtils.getOffsetBefore(r1, r9)     // Catch:{ all -> 0x0c1f }
            int r39 = r7 + 24
            float r7 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0c1f }
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            r8 = 1
            int r11 = 1 - r7
            char r7 = (char) r11     // Catch:{ all -> 0x0c1f }
            r11 = 48
            int r13 = android.text.TextUtils.lastIndexOf(r1, r11, r9)     // Catch:{ all -> 0x0c1f }
            int r11 = r13 + 785
            r13 = 2
            byte r14 = (byte) r13     // Catch:{ all -> 0x0c1f }
            r13 = 3
            int r15 = r14 + -3
            byte r13 = (byte) r15     // Catch:{ all -> 0x0c1f }
            int r15 = r13 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x0c1f }
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0c1f }
            u(r14, r13, r15, r9)     // Catch:{ all -> 0x0c1f }
            r8 = 0
            r9 = r9[r8]     // Catch:{ all -> 0x0c1f }
            r44 = r9
            java.lang.String r44 = (java.lang.String) r44     // Catch:{ all -> 0x0c1f }
            r9 = 5
            java.lang.Class[] r13 = new java.lang.Class[r9]     // Catch:{ all -> 0x0c1f }
            r13[r8] = r5     // Catch:{ all -> 0x0c1f }
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r9 = 1
            r13[r9] = r8     // Catch:{ all -> 0x0c1f }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0c1f }
            r9 = 2
            r13[r9] = r8     // Catch:{ all -> 0x0c1f }
            r9 = 3
            r13[r9] = r8     // Catch:{ all -> 0x0c1f }
            r9 = 4
            r13[r9] = r8     // Catch:{ all -> 0x0c1f }
            r42 = 845410239(0x3263efbf, float:1.3267651E-8)
            r43 = 0
            r40 = r7
            r41 = r11
            r45 = r13
            java.lang.Object r7 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)     // Catch:{ all -> 0x0c1f }
        L_0x16c7:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0c1f }
            r8 = 0
            java.lang.Object r7 = r7.invoke(r8, r10)     // Catch:{ all -> 0x0c1f }
            r8 = r7
            java.lang.Object[] r8 = (java.lang.Object[]) r8     // Catch:{ all -> 0x0c1f }
            if (r0 == 0) goto L_0x15de
            r0 = -1481616640(0xffffffffa7b05300, float:-4.89398E-15)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1718
            r7 = 0
            int r0 = android.graphics.Color.argb(r7, r7, r7, r7)
            int r39 = r0 + 24
            r0 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r1, r0, r7, r7)
            r0 = 1
            int r9 = r9 + r0
            char r7 = (char) r9
            int r9 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r9 = r9 >> 16
            int r9 = r9 + 784
            r10 = 3
            byte r11 = (byte) r10
            r10 = 4
            int r13 = r11 + -4
            byte r10 = (byte) r13
            int r13 = r10 + 1
            byte r13 = (byte) r13
            java.lang.Object[] r14 = new java.lang.Object[r0]
            u(r11, r10, r13, r14)
            r0 = 0
            r10 = r14[r0]
            r44 = r10
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = 1999312686(0x772b172e, float:3.4701285E33)
            r43 = 0
            r40 = r7
            r41 = r9
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x1718:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r7 = 0
            r0.set(r7, r8)
            java.lang.Class r0 = java.lang.Class.forName(r12)     // Catch:{ Exception -> 0x178a }
            r9 = 0
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ Exception -> 0x178a }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r10)     // Catch:{ Exception -> 0x178a }
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x178a }
            java.lang.Object r0 = r0.invoke(r7, r10)     // Catch:{ Exception -> 0x178a }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x178a }
            long r9 = r0.longValue()     // Catch:{ Exception -> 0x178a }
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            r7 = -1482540161(0xffffffffa7a23b7f, float:-4.502854E-15)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)
            if (r7 != 0) goto L_0x1782
            r9 = 0
            int r7 = android.os.Process.getThreadPriority(r9)
            int r7 = r7 + 20
            r9 = 6
            int r7 = r7 >> r9
            int r39 = 24 - r7
            int r7 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r7 = r7 >> 16
            char r7 = (char) r7
            int r9 = android.view.ViewConfiguration.getTouchSlop()
            r10 = 8
            int r9 = r9 >> r10
            int r9 = 784 - r9
            r10 = 2
            byte r11 = (byte) r10
            r10 = 3
            int r13 = r11 + -3
            byte r10 = (byte) r13
            r13 = 1
            int r14 = r10 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r13]
            u(r11, r10, r14, r15)
            r10 = 0
            r11 = r15[r10]
            r44 = r11
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = 2000256849(0x77397f51, float:3.7623328E33)
            r43 = 0
            r40 = r7
            r41 = r9
            java.lang.Object r7 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x1782:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r9 = 0
            r7.set(r9, r0)
            goto L_0x15de
        L_0x178a:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x1790:
            r7 = r8[r0]
            r0 = r7
            int[] r0 = (int[]) r0
            r9 = 0
            r0 = r0[r9]
            r10 = 1
            r11 = r8[r10]
            r13 = r11
            int[] r13 = (int[]) r13
            r13 = r13[r9]
            if (r13 != r0) goto L_0x1803
            int[] r0 = new int[r10]
            int[] r13 = new int[r10]
            int[] r14 = new int[r10]
            r17 = r5
            r15 = 3
            java.lang.Object[] r5 = new java.lang.Object[r15]
            r5[r9] = r0
            r5[r10] = r13
            r0 = 2
            r5[r0] = r14
            r8 = r8[r9]
            int[] r8 = (int[]) r8
            r8 = r8[r9]
            int[] r11 = (int[]) r11
            r11 = r11[r9]
            int[] r7 = (int[]) r7
            r7 = r7[r9]
            r13 = r5[r10]
            int[] r13 = (int[]) r13
            r13[r9] = r11
            r10 = r5[r0]
            int[] r10 = (int[]) r10
            r10[r9] = r7
            long r9 = android.os.SystemClock.uptimeMillis()
            int r0 = (int) r9
            int r0 = ~r0
            r7 = 1975418811(0x75be7fbb, float:4.829722E32)
            r7 = r7 | r0
            int r7 = ~r7
            r9 = 2490394(0x26001a, float:3.489785E-39)
            r7 = r7 | r9
            int r7 = r7 * -828
            r9 = -990776127(0xffffffffc4f1f4c1, float:-1935.6486)
            int r7 = r7 + r9
            r9 = 1975418811(0x75be7fbb, float:4.829722E32)
            r0 = r0 | r9
            int r0 = r0 * -828
            int r0 = r0 + r7
            r7 = 735763440(0x2bdadbf0, float:1.5550877E-12)
            int r0 = r0 + r7
            int r0 = r0 + r8
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r7 = 0
            r5 = r5[r7]
            int[] r5 = (int[]) r5
            r5[r7] = r0
            r5 = 0
            goto L_0x18d3
        L_0x1803:
            r17 = r5
            r0 = r0 ^ r13
            long r9 = (long) r0
            r13 = -4712460725879046144(0xbe99f9f000000000, double:-3.8707730709575117E-7)
            long r9 = r9 ^ r13
            r0 = 2
            java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch:{ all -> 0x20fd }
            r13 = -1097074192(0xffffffffbe9bf9f0, double:NaN)
            java.lang.Long r0 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x20fd }
            r7 = 1
            r5[r7] = r0     // Catch:{ all -> 0x20fd }
            java.lang.Long r0 = java.lang.Long.valueOf(r9)     // Catch:{ all -> 0x20fd }
            r7 = 0
            r5[r7] = r0     // Catch:{ all -> 0x20fd }
            byte[] r0 = $$d     // Catch:{ all -> 0x20fd }
            r7 = 8
            byte r9 = r0[r7]     // Catch:{ all -> 0x20fd }
            int r7 = -r9
            byte r7 = (byte) r7     // Catch:{ all -> 0x20fd }
            r9 = r7 | 464(0x1d0, float:6.5E-43)
            short r9 = (short) r9     // Catch:{ all -> 0x20fd }
            r10 = 5
            byte r11 = r0[r10]     // Catch:{ all -> 0x20fd }
            int r10 = -r11
            byte r10 = (byte) r10     // Catch:{ all -> 0x20fd }
            r11 = 1
            java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x20fd }
            v(r7, r9, r10, r13)     // Catch:{ all -> 0x20fd }
            r7 = 0
            r9 = r13[r7]     // Catch:{ all -> 0x20fd }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x20fd }
            java.lang.Class r7 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x20fd }
            r9 = 8
            byte r10 = r0[r9]     // Catch:{ all -> 0x20fd }
            int r9 = -r10
            byte r9 = (byte) r9     // Catch:{ all -> 0x20fd }
            r10 = r9 | 33
            short r10 = (short) r10     // Catch:{ all -> 0x20fd }
            r11 = 11
            byte r0 = r0[r11]     // Catch:{ all -> 0x20fd }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x20fd }
            r11 = 1
            java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ all -> 0x20fd }
            v(r9, r10, r0, r13)     // Catch:{ all -> 0x20fd }
            r0 = 0
            r9 = r13[r0]     // Catch:{ all -> 0x20fd }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x20fd }
            r10 = 2
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x20fd }
            java.lang.Class r10 = java.lang.Long.TYPE     // Catch:{ all -> 0x20fd }
            r11[r0] = r10     // Catch:{ all -> 0x20fd }
            r0 = 1
            r11[r0] = r10     // Catch:{ all -> 0x20fd }
            java.lang.reflect.Method r7 = r7.getMethod(r9, r11)     // Catch:{ all -> 0x20fd }
            r9 = 0
            r7.invoke(r9, r5)     // Catch:{ all -> 0x20fd }
            int[] r5 = new int[r0]
            int[] r7 = new int[r0]
            int[] r9 = new int[r0]
            r10 = 3
            java.lang.Object[] r11 = new java.lang.Object[r10]
            r10 = 0
            r11[r10] = r5
            r11[r0] = r7
            r5 = 2
            r11[r5] = r9
            r7 = r8[r10]
            int[] r7 = (int[]) r7
            r7 = r7[r10]
            r9 = r8[r0]
            int[] r9 = (int[]) r9
            r9 = r9[r10]
            r8 = r8[r5]
            int[] r8 = (int[]) r8
            r8 = r8[r10]
            r13 = r11[r0]
            int[] r13 = (int[]) r13
            r13[r10] = r9
            r0 = r11[r5]
            int[] r0 = (int[]) r0
            r0[r10] = r8
            long r8 = android.os.SystemClock.elapsedRealtime()
            int r0 = (int) r8
            r5 = -1306539337(0xffffffffb21fcab7, float:-9.30111E-9)
            r5 = r5 | r0
            int r5 = ~r5
            r8 = 134217736(0x8000008, float:3.8518636E-34)
            r5 = r5 | r8
            int r8 = ~r0
            r9 = 1843691469(0x6de47fcd, float:8.8396355E27)
            r8 = r8 | r9
            int r8 = ~r8
            r5 = r5 | r8
            int r5 = r5 * -470
            r9 = 635735685(0x25e48e85, float:3.964827E-16)
            int r5 = r5 + r9
            r9 = -1172321601(0xffffffffba1fcabf, float:-6.09558E-4)
            r0 = r0 | r9
            int r0 = ~r0
            r0 = r0 | r8
            r8 = 470(0x1d6, float:6.59E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r8, r5, r7)
            int r5 = r0 << 13
            r0 = r0 ^ r5
            int r5 = r0 >>> 17
            r0 = r0 ^ r5
            r5 = 5
            int r7 = r0 << 5
            r0 = r0 ^ r7
            r5 = 0
            r7 = r11[r5]
            int[] r7 = (int[]) r7
            r7[r5] = r0
        L_0x18d3:
            r0 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1912
            int r0 = android.text.TextUtils.indexOf(r1, r1, r5, r5)
            int r39 = r0 + 24
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r5)
            char r0 = (char) r0
            float r7 = android.util.TypedValue.complexToFloat(r5)
            r42 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r43 = 0
            r8 = 0
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            int r7 = r7 + 617
            byte r8 = (byte) r5
            r9 = 1
            int r10 = r8 + -1
            byte r10 = (byte) r10
            int r11 = r10 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r13 = new java.lang.Object[r9]
            u(r8, r10, r11, r13)
            r8 = r13[r5]
            r44 = r8
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x1912:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r5 = 0
            long r7 = r0.getLong(r5)
            r9 = -1
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto L_0x1a07
            r9 = 1946(0x79a, double:9.615E-321)
            long r7 = r7 + r9
            java.lang.Class r0 = java.lang.Class.forName(r12)
            r9 = 0
            java.lang.Class[] r10 = new java.lang.Class[r9]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r10)
            java.lang.Object[] r10 = new java.lang.Object[r9]
            java.lang.Object r0 = r0.invoke(r5, r10)
            java.lang.Long r0 = (java.lang.Long) r0
            long r10 = r0.longValue()
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 < 0) goto L_0x1a04
            r0 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x197e
            int r0 = android.text.TextUtils.getCapsMode(r1, r9, r9)
            int r39 = r0 + 24
            int r0 = android.widget.ExpandableListView.getPackedPositionChild(r26)
            r5 = -1
            int r8 = -1 - r0
            char r0 = (char) r8
            int r5 = android.view.View.resolveSizeAndState(r9, r9, r9)
            int r5 = 617 - r5
            r7 = 2
            byte r8 = (byte) r7
            r7 = 3
            int r10 = r8 + -3
            byte r7 = (byte) r10
            r10 = 1
            int r11 = r7 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r13 = new java.lang.Object[r10]
            u(r8, r7, r11, r13)
            r7 = r13[r9]
            r44 = r7
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r43 = 0
            r40 = r0
            r41 = r5
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x197e:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r5 = 0
            java.lang.Object r0 = r0.get(r5)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r5 = 4
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r5 = 1
            int[] r8 = new int[r5]
            r7[r5] = r8
            int[] r9 = new int[r5]
            r10 = 2
            r7[r10] = r9
            int[] r9 = new int[r5]
            r10 = 3
            r7[r10] = r9
            r11 = r0[r5]
            int[] r11 = (int[]) r11
            r5 = 0
            r11 = r11[r5]
            r13 = r0[r10]
            int[] r13 = (int[]) r13
            r10 = r13[r5]
            r0 = r0[r5]
            java.lang.String[] r0 = (java.lang.String[]) r0
            int[] r8 = (int[]) r8
            r8[r5] = r11
            int[] r9 = (int[]) r9
            r9[r5] = r10
            r7[r5] = r0
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            int r0 = r0.getPriority()
            int r5 = ~r0
            r8 = -431543930(0xffffffffe6472986, float:-2.3512923E23)
            r8 = r8 | r5
            int r8 = ~r8
            r9 = 134271033(0x800d039, float:3.8763363E-34)
            r8 = r8 | r9
            r9 = 905785158(0x35fd2f46, float:1.8863727E-6)
            r9 = r9 | r5
            int r9 = ~r9
            r8 = r8 | r9
            r9 = -608512263(0xffffffffdbbad6f9, float:-1.05181421E17)
            r0 = r0 | r9
            int r0 = ~r0
            r0 = r0 | r8
            int r0 = r0 * 590
            r9 = 707878217(0x2a315d49, float:1.5753123E-13)
            int r0 = r0 + r9
            int r8 = r8 * -1180
            int r8 = r8 + r0
            r0 = -905785159(0xffffffffca02d0b9, float:-2143278.2)
            r0 = r0 | r5
            int r0 = ~r0
            r9 = 431543929(0x19b8d679, float:1.9111779E-23)
            r5 = r5 | r9
            int r5 = ~r5
            r0 = r0 | r5
            r5 = 590(0x24e, float:8.27E-43)
            r9 = -616428144(0xffffffffdb420d90, float:-5.4621058E16)
            int r0 = android.support.v4.media.session.h.k(r0, r5, r8, r9)
            int r5 = r0 << 13
            r0 = r0 ^ r5
            int r5 = r0 >>> 17
            r0 = r0 ^ r5
            r5 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r5 = 2
            r8 = r7[r5]
            int[] r8 = (int[]) r8
            r9 = 0
            r8[r9] = r0
        L_0x1a01:
            r0 = 3
            goto L_0x1b27
        L_0x1a04:
            r5 = 2
        L_0x1a05:
            r0 = 3
            goto L_0x1a0a
        L_0x1a07:
            r5 = 2
            r9 = 0
            goto L_0x1a05
        L_0x1a0a:
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch:{ all -> 0x0c1f }
            r0 = -616428144(0xffffffffdb420d90, float:-5.4621058E16)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0c1f }
            r7[r5] = r0     // Catch:{ all -> 0x0c1f }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0c1f }
            r5 = 1
            r7[r5] = r0     // Catch:{ all -> 0x0c1f }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0c1f }
            r7[r9] = r0     // Catch:{ all -> 0x0c1f }
            r0 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0c1f }
            if (r0 != 0) goto L_0x1a70
            int r0 = android.graphics.Color.argb(r9, r9, r9, r9)     // Catch:{ all -> 0x0c1f }
            int r39 = r0 + 24
            int r0 = android.text.TextUtils.getCapsMode(r1, r9, r9)     // Catch:{ all -> 0x0c1f }
            char r0 = (char) r0     // Catch:{ all -> 0x0c1f }
            long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0c1f }
            int r5 = (r8 > r26 ? 1 : (r8 == r26 ? 0 : -1))
            int r5 = 618 - r5
            r8 = 2
            byte r9 = (byte) r8     // Catch:{ all -> 0x0c1f }
            r8 = 3
            int r10 = r9 + -3
            byte r8 = (byte) r10     // Catch:{ all -> 0x0c1f }
            r10 = 1
            int r11 = r8 + 1
            byte r11 = (byte) r11     // Catch:{ all -> 0x0c1f }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0c1f }
            u(r9, r8, r11, r13)     // Catch:{ all -> 0x0c1f }
            r8 = 0
            r9 = r13[r8]     // Catch:{ all -> 0x0c1f }
            r44 = r9
            java.lang.String r44 = (java.lang.String) r44     // Catch:{ all -> 0x0c1f }
            r9 = 3
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0c1f }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0c1f }
            r10[r8] = r9     // Catch:{ all -> 0x0c1f }
            r8 = 1
            r10[r8] = r9     // Catch:{ all -> 0x0c1f }
            r8 = 2
            r10[r8] = r9     // Catch:{ all -> 0x0c1f }
            r42 = 89278354(0x5524792, float:9.887298E-36)
            r43 = 0
            r40 = r0
            r41 = r5
            r45 = r10
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)     // Catch:{ all -> 0x0c1f }
        L_0x1a70:
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0c1f }
            r5 = 0
            java.lang.Object r0 = r0.invoke(r5, r7)     // Catch:{ all -> 0x0c1f }
            r7 = r0
            java.lang.Object[] r7 = (java.lang.Object[]) r7     // Catch:{ all -> 0x0c1f }
            r0 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1abf
            int r0 = android.view.KeyEvent.keyCodeFromString(r1)
            int r39 = r0 + 24
            r0 = 48
            char r5 = android.text.AndroidCharacter.getMirror(r0)
            int r5 = 48 - r5
            char r0 = (char) r5
            long r8 = android.os.SystemClock.uptimeMillis()
            r42 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r43 = 0
            int r5 = (r8 > r26 ? 1 : (r8 == r26 ? 0 : -1))
            int r5 = r5 + 616
            r8 = 2
            byte r9 = (byte) r8
            r8 = 3
            int r10 = r9 + -3
            byte r8 = (byte) r10
            r10 = 1
            int r11 = r8 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r13 = new java.lang.Object[r10]
            u(r9, r8, r11, r13)
            r8 = 0
            r9 = r13[r8]
            r44 = r9
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r40 = r0
            r41 = r5
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x1abf:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r5 = 0
            r0.set(r5, r7)
            java.lang.Class r0 = java.lang.Class.forName(r12)     // Catch:{ Exception -> 0x2101 }
            r8 = 0
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ Exception -> 0x2101 }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r9)     // Catch:{ Exception -> 0x2101 }
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x2101 }
            java.lang.Object r0 = r0.invoke(r5, r9)     // Catch:{ Exception -> 0x2101 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x2101 }
            long r8 = r0.longValue()     // Catch:{ Exception -> 0x2101 }
            java.lang.Long r0 = java.lang.Long.valueOf(r8)
            r5 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)
            if (r5 != 0) goto L_0x1b1f
            r5 = 48
            r8 = 0
            int r5 = android.text.TextUtils.indexOf(r1, r5, r8)
            int r39 = r5 + 25
            int r5 = android.widget.ExpandableListView.getPackedPositionType(r26)
            char r5 = (char) r5
            int r9 = android.graphics.Color.blue(r8)
            int r9 = r9 + 617
            byte r10 = (byte) r8
            r11 = 1
            int r13 = r10 + -1
            byte r13 = (byte) r13
            int r14 = r13 + 1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r11]
            u(r10, r13, r14, r15)
            r10 = r15[r8]
            r44 = r10
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r43 = 0
            r40 = r5
            r41 = r9
            java.lang.Object r5 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x1b1f:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r8 = 0
            r5.set(r8, r0)
            goto L_0x1a01
        L_0x1b27:
            r5 = r7[r0]
            int[] r5 = (int[]) r5
            r0 = 0
            r5 = r5[r0]
            r8 = 1
            r9 = r7[r8]
            int[] r9 = (int[]) r9
            r9 = r9[r0]
            if (r9 != r5) goto L_0x1bb6
            int r0 = f10261l
            int r0 = r0 + 101
            int r0 = r0 % 128
            f10266r = r0
            r0 = 4
            java.lang.Object[] r5 = new java.lang.Object[r0]
            int[] r0 = new int[r8]
            r5[r8] = r0
            int[] r9 = new int[r8]
            r10 = 2
            r5[r10] = r9
            int[] r9 = new int[r8]
            r11 = 3
            r5[r11] = r9
            r13 = r7[r10]
            int[] r13 = (int[]) r13
            r10 = 0
            r13 = r13[r10]
            r14 = r7[r8]
            int[] r14 = (int[]) r14
            r8 = r14[r10]
            r14 = r7[r11]
            int[] r14 = (int[]) r14
            r11 = r14[r10]
            r7 = r7[r10]
            java.lang.String[] r7 = (java.lang.String[]) r7
            int[] r0 = (int[]) r0
            r0[r10] = r8
            int[] r9 = (int[]) r9
            r9[r10] = r11
            r5[r10] = r7
            int r0 = android.support.v4.media.session.h.h()
            int r7 = ~r0
            r8 = -1080291020(0xffffffffbf9c1134, float:-1.219275)
            r8 = r8 | r7
            int r8 = ~r8
            r9 = -257038069(0xfffffffff0ade90b, float:-4.305811E29)
            r9 = r9 | r0
            int r9 = ~r9
            r8 = r8 | r9
            int r8 = r8 * 1900
            r9 = -2109951243(0xffffffff823cb2f5, float:-1.3863417E-37)
            int r8 = r8 + r9
            r9 = 257038068(0xf5216f4, float:1.035822E-29)
            r10 = r7 | r9
            int r10 = ~r10
            r11 = 1080291019(0x4063eecb, float:3.5614498)
            r14 = r0 | r11
            int r14 = ~r14
            r10 = r10 | r14
            int r10 = r10 * -950
            int r10 = r10 + r8
            r7 = r7 | r11
            int r7 = ~r7
            r0 = r0 | r9
            int r0 = ~r0
            r0 = r0 | r7
            r7 = 950(0x3b6, float:1.331E-42)
            int r0 = android.support.v4.media.session.h.k(r0, r7, r10, r13)
            int r7 = r0 << 13
            r0 = r0 ^ r7
            int r7 = r0 >>> 17
            r0 = r0 ^ r7
            r7 = 5
            int r8 = r0 << 5
            r0 = r0 ^ r8
            r7 = 2
            r5 = r5[r7]
            int[] r5 = (int[]) r5
            r8 = 0
            r5[r8] = r0
            goto L_0x1c5d
        L_0x1bb6:
            r8 = 0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5 = r7[r8]
            java.lang.String[] r5 = (java.lang.String[]) r5
            if (r5 == 0) goto L_0x1bce
            r8 = 0
        L_0x1bc3:
            int r10 = r5.length
            if (r8 >= r10) goto L_0x1bce
            r10 = r5[r8]
            r0.add(r10)
            r10 = 1
            int r8 = r8 + r10
            goto L_0x1bc3
        L_0x1bce:
            r10 = 1
            int[] r0 = new int[r9]
            int r5 = r9 + -1
            r0[r5] = r10
            int r9 = r9 * r5
            r5 = 2
            int r9 = r9 % r5
            int r9 = r9 - r10
            r0 = r0[r9]
            r8 = 0
            android.widget.Toast r0 = android.widget.Toast.makeText(r8, r0, r10)
            r0.show()
            r0 = 4
            java.lang.Object[] r8 = new java.lang.Object[r0]
            int[] r0 = new int[r10]
            r8[r10] = r0
            int[] r9 = new int[r10]
            r8[r5] = r9
            int[] r9 = new int[r10]
            r11 = 3
            r8[r11] = r9
            r13 = r7[r5]
            int[] r13 = (int[]) r13
            r5 = 0
            r13 = r13[r5]
            r14 = r7[r10]
            int[] r14 = (int[]) r14
            r10 = r14[r5]
            r14 = r7[r11]
            int[] r14 = (int[]) r14
            r11 = r14[r5]
            r7 = r7[r5]
            java.lang.String[] r7 = (java.lang.String[]) r7
            int[] r0 = (int[]) r0
            r0[r5] = r10
            int[] r9 = (int[]) r9
            r9[r5] = r11
            r8[r5] = r7
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r9 = r0.freeMemory()
            int r0 = (int) r9
            r5 = -268961857(0xffffffffeff7f7bf, float:-1.5348461E29)
            r5 = r5 | r0
            int r5 = ~r5
            int r7 = ~r0
            r9 = 1068367231(0x3fadfd7f, float:1.3592986)
            r7 = r7 | r9
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * -318
            r7 = 316782857(0x12e1b909, float:1.4245111E-27)
            int r5 = r5 + r7
            r7 = 352873794(0x15086d42, float:2.755117E-26)
            r7 = r7 | r0
            int r7 = ~r7
            r9 = 715493437(0x2aa5903d, float:2.9409973E-13)
            r7 = r7 | r9
            int r7 = r7 * -318
            int r7 = r7 + r5
            r5 = -352873795(0xffffffffeaf792bd, float:-1.49648815E26)
            r0 = r0 | r5
            int r0 = ~r0
            r5 = -984455294(0xffffffffc5526782, float:-3366.4692)
            r0 = r0 | r5
            r5 = 318(0x13e, float:4.46E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r5, r7, r13)
            int r5 = r0 << 13
            r0 = r0 ^ r5
            int r5 = r0 >>> 17
            r0 = r0 ^ r5
            r5 = 5
            int r7 = r0 << 5
            r0 = r0 ^ r7
            r5 = 2
            r7 = r8[r5]
            int[] r7 = (int[]) r7
            r5 = 0
            r7[r5] = r0
        L_0x1c5d:
            if (r6 == 0) goto L_0x1c67
            r0 = 1
            if (r6 == r0) goto L_0x1c63
            goto L_0x1c6a
        L_0x1c63:
            h()
            goto L_0x1c6a
        L_0x1c67:
            f()
        L_0x1c6a:
            r0 = 477707906(0x1c793e82, float:8.246798E-22)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1cb0
            int r0 = android.view.ViewConfiguration.getScrollBarSize()
            r5 = 8
            int r0 = r0 >> r5
            int r39 = r0 + 24
            int r0 = android.view.ViewConfiguration.getEdgeSlop()
            int r0 = r0 >> 16
            char r0 = (char) r0
            r5 = 0
            int r6 = android.os.Process.getThreadPriority(r5)
            int r6 = r6 + 20
            r7 = 6
            int r6 = r6 >> r7
            int r6 = r6 + 1202
            byte r7 = (byte) r5
            r8 = 1
            int r9 = r7 + -1
            byte r9 = (byte) r9
            int r11 = r9 + 1
            byte r10 = (byte) r11
            java.lang.Object[] r11 = new java.lang.Object[r8]
            u(r7, r9, r10, r11)
            r7 = r11[r5]
            r44 = r7
            java.lang.String r44 = (java.lang.String) r44
            r45 = 0
            r42 = -857572692(0xffffffffcce27aac, float:-1.1874032E8)
            r43 = 0
            r40 = r0
            r41 = r6
            java.lang.Object r0 = com.facetec.sdk.jf.c(r39, r40, r41, r42, r43, r44, r45)
        L_0x1cb0:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r5 = 0
            long r6 = r0.getLong(r5)
            r8 = -1
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 == 0) goto L_0x1d90
            r8 = 1974(0x7b6, double:9.753E-321)
            long r6 = r6 + r8
            java.lang.Class r0 = java.lang.Class.forName(r12)
            r8 = 0
            java.lang.Class[] r9 = new java.lang.Class[r8]
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r9)
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.Object r0 = r0.invoke(r5, r9)
            java.lang.Long r0 = (java.lang.Long) r0
            long r8 = r0.longValue()
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 < 0) goto L_0x1d90
            r0 = 481401990(0x1cb19c86, float:1.1753338E-21)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1d1a
            long r2 = android.os.SystemClock.uptimeMillis()
            r7 = -869607256(0xffffffffcc2ad8a8, float:-4.4786336E7)
            r8 = 0
            int r0 = (r2 > r26 ? 1 : (r2 == r26 ? 0 : -1))
            int r4 = r0 + 23
            int r0 = android.view.ViewConfiguration.getScrollBarSize()
            r2 = 8
            int r0 = r0 >> r2
            char r5 = (char) r0
            int r0 = android.view.MotionEvent.axisFromString(r1)
            int r6 = 1201 - r0
            byte[] r0 = $$a
            int r0 = r0.length
            byte r0 = (byte) r0
            r1 = 5
            int r2 = r0 + -5
            byte r1 = (byte) r2
            r2 = 1
            int r11 = r1 + 1
            byte r3 = (byte) r11
            java.lang.Object[] r9 = new java.lang.Object[r2]
            u(r0, r1, r3, r9)
            r0 = 0
            r1 = r9[r0]
            r9 = r1
            java.lang.String r9 = (java.lang.String) r9
            r10 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r4, r5, r6, r7, r8, r9, r10)
        L_0x1d1a:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 5
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r1 = 1
            int[] r3 = new int[r1]
            r4 = 0
            r2[r4] = r3
            int[] r5 = new int[r1]
            r2[r1] = r5
            int[] r6 = new int[r1]
            r7 = 2
            r2[r7] = r6
            r6 = r0[r4]
            int[] r6 = (int[]) r6
            r6 = r6[r4]
            r7 = r0[r1]
            int[] r7 = (int[]) r7
            r1 = r7[r4]
            r7 = 4
            r8 = r0[r7]
            java.lang.String r8 = (java.lang.String) r8
            r9 = 3
            r0 = r0[r9]
            java.lang.String r0 = (java.lang.String) r0
            int[] r3 = (int[]) r3
            r3[r4] = r6
            int[] r5 = (int[]) r5
            r5[r4] = r1
            r2[r7] = r8
            r2[r9] = r0
            long r0 = android.os.SystemClock.elapsedRealtime()
            int r1 = (int) r0
            int r0 = ~r1
            r1 = -1013233124(0xffffffffc39b4a1c, float:-310.57898)
            r1 = r1 | r0
            int r1 = ~r1
            r3 = -77330883(0xfffffffffb64063d, float:-1.1839702E36)
            r1 = r1 | r3
            int r1 = r1 * -933
            r4 = -1885973526(0xffffffff8f9653ea, float:-1.4823464E-29)
            int r1 = r1 + r4
            r0 = r0 | r3
            int r0 = ~r0
            r3 = 10176512(0x9b4800, float:1.426033E-38)
            r0 = r0 | r3
            r3 = 933(0x3a5, float:1.307E-42)
            r4 = -1427269265(0xffffffffaaed996f, float:-4.2206123E-13)
            int r0 = android.support.v4.media.session.h.k(r0, r3, r1, r4)
            int r1 = r0 << 13
            r0 = r0 ^ r1
            int r1 = r0 >>> 17
            r0 = r0 ^ r1
            r1 = 5
            int r3 = r0 << 5
            r0 = r0 ^ r3
            r1 = 2
            r3 = r2[r1]
            int[] r3 = (int[]) r3
            r5 = 0
            r3[r5] = r0
        L_0x1d8d:
            r0 = 1
            goto L_0x1f83
        L_0x1d90:
            r5 = 0
            java.lang.Class r0 = java.lang.Class.forName(r3)
            java.lang.Class[] r3 = new java.lang.Class[r5]
            java.lang.reflect.Method r0 = r0.getMethod(r4, r3)
            r3 = 0
            java.lang.Object r0 = r0.invoke(r3, r3)
            android.content.Context r0 = (android.content.Context) r0
            if (r0 == 0) goto L_0x1db3
            boolean r3 = r0 instanceof android.content.ContextWrapper
            if (r3 == 0) goto L_0x1db5
            r3 = r0
            android.content.ContextWrapper r3 = (android.content.ContextWrapper) r3
            android.content.Context r3 = r3.getBaseContext()
            if (r3 == 0) goto L_0x1db2
            goto L_0x1db5
        L_0x1db2:
            r0 = 0
        L_0x1db3:
            r3 = 4
            goto L_0x1dba
        L_0x1db5:
            android.content.Context r0 = r0.getApplicationContext()
            goto L_0x1db3
        L_0x1dba:
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x20ff }
            r3 = -68818589(0xfffffffffbe5e963, float:-2.3875393E36)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x20ff }
            r5 = 3
            r4[r5] = r3     // Catch:{ all -> 0x20ff }
            r3 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x20ff }
            r6 = 2
            r4[r6] = r5     // Catch:{ all -> 0x20ff }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x20ff }
            r6 = 1
            r4[r6] = r5     // Catch:{ all -> 0x20ff }
            r4[r3] = r0     // Catch:{ all -> 0x20ff }
            byte[] r3 = $$d     // Catch:{ all -> 0x20ff }
            r5 = 8
            byte r6 = r3[r5]     // Catch:{ all -> 0x20ff }
            int r5 = -r6
            byte r5 = (byte) r5     // Catch:{ all -> 0x20ff }
            r6 = r5 | 481(0x1e1, float:6.74E-43)
            short r6 = (short) r6     // Catch:{ all -> 0x20ff }
            r7 = 5
            byte r8 = r3[r7]     // Catch:{ all -> 0x20ff }
            int r7 = -r8
            byte r7 = (byte) r7     // Catch:{ all -> 0x20ff }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x20ff }
            v(r5, r6, r7, r9)     // Catch:{ all -> 0x20ff }
            r5 = 0
            r6 = r9[r5]     // Catch:{ all -> 0x20ff }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x20ff }
            java.lang.Class r5 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x20ff }
            r6 = 284(0x11c, float:3.98E-43)
            byte r7 = r3[r6]     // Catch:{ all -> 0x20ff }
            int r6 = -r7
            byte r6 = (byte) r6     // Catch:{ all -> 0x20ff }
            r7 = 52
            short r7 = (short) r7     // Catch:{ all -> 0x20ff }
            r8 = 11
            byte r3 = r3[r8]     // Catch:{ all -> 0x20ff }
            int r3 = -r3
            byte r3 = (byte) r3     // Catch:{ all -> 0x20ff }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x20ff }
            v(r6, r7, r3, r9)     // Catch:{ all -> 0x20ff }
            r3 = 0
            r6 = r9[r3]     // Catch:{ all -> 0x20ff }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x20ff }
            r7 = 4
            java.lang.Class[] r8 = new java.lang.Class[r7]     // Catch:{ all -> 0x20ff }
            r8[r3] = r17     // Catch:{ all -> 0x20ff }
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x20ff }
            r7 = 1
            r8[r7] = r3     // Catch:{ all -> 0x20ff }
            r7 = 2
            r8[r7] = r3     // Catch:{ all -> 0x20ff }
            r7 = 3
            r8[r7] = r3     // Catch:{ all -> 0x20ff }
            java.lang.reflect.Method r3 = r5.getMethod(r6, r8)     // Catch:{ all -> 0x20ff }
            r5 = 0
            java.lang.Object r3 = r3.invoke(r5, r4)     // Catch:{ all -> 0x20ff }
            java.lang.Object[] r3 = (java.lang.Object[]) r3     // Catch:{ all -> 0x20ff }
            if (r0 == 0) goto L_0x1f80
            int r0 = f10266r
            int r0 = r0 + 39
            int r4 = r0 % 128
            f10261l = r4
            r4 = 2
            int r0 = r0 % r4
            if (r0 == 0) goto L_0x1eda
            r0 = 481401990(0x1cb19c86, float:1.1753338E-21)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1e76
            r1 = 0
            int r0 = android.view.View.resolveSizeAndState(r1, r1, r1)
            int r4 = 24 - r0
            int r0 = android.view.View.MeasureSpec.getSize(r1)
            char r5 = (char) r0
            long r0 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r7 = -869607256(0xffffffffcc2ad8a8, float:-4.4786336E7)
            r8 = 0
            int r6 = (r0 > r26 ? 1 : (r0 == r26 ? 0 : -1))
            int r6 = r6 + 1201
            byte[] r0 = $$a
            int r0 = r0.length
            byte r0 = (byte) r0
            r1 = 5
            int r9 = r0 + -5
            byte r1 = (byte) r9
            r9 = 1
            int r11 = r1 + 1
            byte r10 = (byte) r11
            java.lang.Object[] r11 = new java.lang.Object[r9]
            u(r0, r1, r10, r11)
            r0 = 0
            r1 = r11[r0]
            r9 = r1
            java.lang.String r9 = (java.lang.String) r9
            r10 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r4, r5, r6, r7, r8, r9, r10)
        L_0x1e76:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r1 = 0
            r0.set(r1, r3)
            java.lang.Class r0 = java.lang.Class.forName(r12)     // Catch:{ Exception -> 0x1f7a }
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch:{ Exception -> 0x1f7a }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r5)     // Catch:{ Exception -> 0x1f7a }
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x1f7a }
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch:{ Exception -> 0x1f7a }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x1f7a }
            long r0 = r0.longValue()     // Catch:{ Exception -> 0x1f7a }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = 477707906(0x1c793e82, float:8.246798E-22)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)
            if (r1 != 0) goto L_0x1ed2
            int r1 = android.os.Process.myTid()
            int r1 = r1 >> 22
            int r4 = r1 + 24
            r1 = 0
            int r2 = android.graphics.Color.blue(r1)
            char r5 = (char) r2
            int r2 = android.view.ViewConfiguration.getScrollBarSize()
            r6 = 8
            int r2 = r2 >> r6
            int r6 = 1202 - r2
            byte r2 = (byte) r1
            r7 = 1
            int r8 = r2 + -1
            byte r8 = (byte) r8
            int r11 = r8 + 1
            byte r9 = (byte) r11
            java.lang.Object[] r10 = new java.lang.Object[r7]
            u(r2, r8, r9, r10)
            r2 = r10[r1]
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9
            r10 = 0
            r7 = -857572692(0xffffffffcce27aac, float:-1.1874032E8)
            r8 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r4, r5, r6, r7, r8, r9, r10)
        L_0x1ed2:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r2 = 0
            r1.set(r2, r0)
            goto L_0x1f80
        L_0x1eda:
            r0 = 481401990(0x1cb19c86, float:1.1753338E-21)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x1f1a
            int r0 = android.text.TextUtils.getTrimmedLength(r1)
            int r4 = r0 + 24
            r0 = 0
            float r5 = android.util.TypedValue.complexToFloat(r0)
            r7 = -869607256(0xffffffffcc2ad8a8, float:-4.4786336E7)
            r8 = 0
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            char r5 = (char) r0
            int r0 = android.view.ViewConfiguration.getTouchSlop()
            r6 = 8
            int r0 = r0 >> r6
            int r6 = 1202 - r0
            byte[] r0 = $$a
            int r0 = r0.length
            byte r0 = (byte) r0
            r9 = 5
            int r10 = r0 + -5
            byte r9 = (byte) r10
            r10 = 1
            int r11 = r9 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r13 = new java.lang.Object[r10]
            u(r0, r9, r11, r13)
            r0 = 0
            r9 = r13[r0]
            java.lang.String r9 = (java.lang.String) r9
            r10 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r4, r5, r6, r7, r8, r9, r10)
        L_0x1f1a:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r4 = 0
            r0.set(r4, r3)
            java.lang.Class r0 = java.lang.Class.forName(r12)     // Catch:{ Exception -> 0x1f7a }
            r5 = 0
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ Exception -> 0x1f7a }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r6)     // Catch:{ Exception -> 0x1f7a }
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x1f7a }
            java.lang.Object r0 = r0.invoke(r4, r2)     // Catch:{ Exception -> 0x1f7a }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x1f7a }
            long r4 = r0.longValue()     // Catch:{ Exception -> 0x1f7a }
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            r2 = 477707906(0x1c793e82, float:8.246798E-22)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x1f73
            r4 = 0
            int r2 = android.graphics.Color.alpha(r4)
            int r5 = r2 + 24
            int r1 = android.text.TextUtils.getCapsMode(r1, r4, r4)
            char r6 = (char) r1
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r1 = r1 >> 16
            int r7 = r1 + 1202
            byte r1 = (byte) r4
            r2 = 1
            int r8 = r1 + -1
            byte r8 = (byte) r8
            int r11 = r8 + 1
            byte r9 = (byte) r11
            java.lang.Object[] r10 = new java.lang.Object[r2]
            u(r1, r8, r9, r10)
            r1 = r10[r4]
            r10 = r1
            java.lang.String r10 = (java.lang.String) r10
            r11 = 0
            r8 = -857572692(0xffffffffcce27aac, float:-1.1874032E8)
            r9 = 0
            java.lang.Object r2 = com.facetec.sdk.jf.c(r5, r6, r7, r8, r9, r10, r11)
        L_0x1f73:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r1 = 0
            r2.set(r1, r0)
            goto L_0x1f80
        L_0x1f7a:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x1f80:
            r2 = r3
            goto L_0x1d8d
        L_0x1f83:
            r1 = r2[r0]
            int[] r1 = (int[]) r1
            r3 = 0
            r1 = r1[r3]
            r4 = r2[r3]
            int[] r4 = (int[]) r4
            r4 = r4[r3]
            if (r4 != r1) goto L_0x2002
            r5 = 5
            java.lang.Object[] r1 = new java.lang.Object[r5]
            int[] r4 = new int[r0]
            r1[r3] = r4
            int[] r5 = new int[r0]
            r1[r0] = r5
            int[] r6 = new int[r0]
            r7 = 2
            r1[r7] = r6
            r6 = r2[r7]
            int[] r6 = (int[]) r6
            r6 = r6[r3]
            r7 = r2[r3]
            int[] r7 = (int[]) r7
            r7 = r7[r3]
            r0 = r2[r0]
            int[] r0 = (int[]) r0
            r0 = r0[r3]
            r8 = 4
            r9 = r2[r8]
            java.lang.String r9 = (java.lang.String) r9
            r10 = 3
            r2 = r2[r10]
            java.lang.String r2 = (java.lang.String) r2
            int[] r4 = (int[]) r4
            r4[r3] = r7
            int[] r5 = (int[]) r5
            r5[r3] = r0
            r1[r8] = r9
            r1[r10] = r2
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            int r0 = r0.getPriority()
            r2 = -682159436(0xffffffffd75712b4, float:-2.36475329E14)
            r3 = r2 | r0
            int r3 = ~r3
            r4 = 822030097(0x30ff2f11, float:1.8567069E-9)
            r3 = r3 | r4
            int r3 = r3 * 398
            r4 = 1985962941(0x765f63bd, float:1.13271986E33)
            int r3 = r3 + r4
            int r0 = ~r0
            r0 = r0 | r2
            int r0 = ~r0
            r2 = 822030097(0x30ff2f11, float:1.8567069E-9)
            r0 = r0 | r2
            r2 = 398(0x18e, float:5.58E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r2, r3, r6)
            int r2 = r0 << 13
            r0 = r0 ^ r2
            int r2 = r0 >>> 17
            r0 = r0 ^ r2
            r2 = 5
            int r2 = r0 << 5
            r0 = r0 ^ r2
            r2 = 2
            r1 = r1[r2]
            int[] r1 = (int[]) r1
            r2 = 0
            r1[r2] = r0
            return
        L_0x2002:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3 = 4
            r5 = r2[r3]
            java.lang.String r5 = (java.lang.String) r5
            r0.add(r5)
            r3 = 3
            r5 = r2[r3]
            java.lang.String r5 = (java.lang.String) r5
            r0.add(r5)
            r0 = r1 ^ r4
            long r0 = (long) r0
            r3 = 5593549077397635072(0x4da0474000000000, double:8.571536083120995E65)
            long r0 = r0 ^ r3
            r3 = 2
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x20fd }
            r5 = 1302349664(0x4da04760, double:6.43446228E-315)
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x20fd }
            r5 = 1
            r4[r5] = r3     // Catch:{ all -> 0x20fd }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch:{ all -> 0x20fd }
            r1 = 0
            r4[r1] = r0     // Catch:{ all -> 0x20fd }
            byte[] r0 = $$d     // Catch:{ all -> 0x20fd }
            r1 = 8
            byte r1 = r0[r1]     // Catch:{ all -> 0x20fd }
            int r1 = -r1
            byte r1 = (byte) r1     // Catch:{ all -> 0x20fd }
            r3 = 500(0x1f4, float:7.0E-43)
            short r3 = (short) r3     // Catch:{ all -> 0x20fd }
            r5 = 56
            byte r5 = r0[r5]     // Catch:{ all -> 0x20fd }
            r6 = 1
            int r5 = r5 - r6
            byte r5 = (byte) r5     // Catch:{ all -> 0x20fd }
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x20fd }
            v(r1, r3, r5, r7)     // Catch:{ all -> 0x20fd }
            r1 = 0
            r3 = r7[r1]     // Catch:{ all -> 0x20fd }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x20fd }
            java.lang.Class r1 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x20fd }
            r3 = 284(0x11c, float:3.98E-43)
            byte r3 = r0[r3]     // Catch:{ all -> 0x20fd }
            int r3 = -r3
            byte r3 = (byte) r3     // Catch:{ all -> 0x20fd }
            r5 = 52
            short r5 = (short) r5     // Catch:{ all -> 0x20fd }
            r6 = 11
            byte r0 = r0[r6]     // Catch:{ all -> 0x20fd }
            int r0 = -r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x20fd }
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x20fd }
            v(r3, r5, r0, r7)     // Catch:{ all -> 0x20fd }
            r0 = 0
            r3 = r7[r0]     // Catch:{ all -> 0x20fd }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x20fd }
            r5 = 2
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x20fd }
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch:{ all -> 0x20fd }
            r6[r0] = r5     // Catch:{ all -> 0x20fd }
            r7 = 1
            r6[r7] = r5     // Catch:{ all -> 0x20fd }
            java.lang.reflect.Method r1 = r1.getMethod(r3, r6)     // Catch:{ all -> 0x20fd }
            r3 = 0
            r1.invoke(r3, r4)     // Catch:{ all -> 0x20fd }
            r1 = 5
            java.lang.Object[] r3 = new java.lang.Object[r1]
            int[] r1 = new int[r7]
            r3[r0] = r1
            int[] r4 = new int[r7]
            r3[r7] = r4
            int[] r5 = new int[r7]
            r6 = 2
            r3[r6] = r5
            r5 = r2[r6]
            int[] r5 = (int[]) r5
            r5 = r5[r0]
            r6 = r2[r0]
            int[] r6 = (int[]) r6
            r6 = r6[r0]
            r7 = r2[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r0]
            r8 = 4
            r9 = r2[r8]
            java.lang.String r9 = (java.lang.String) r9
            r10 = 3
            r2 = r2[r10]
            java.lang.String r2 = (java.lang.String) r2
            int[] r1 = (int[]) r1
            r1[r0] = r6
            int[] r4 = (int[]) r4
            r4[r0] = r7
            r3[r8] = r9
            r3[r10] = r2
            int r0 = java.lang.Thread.activeCount()
            int r1 = ~r0
            r2 = 240558080(0xe56a000, float:2.6454574E-30)
            r2 = r2 | r1
            int r2 = r2 * -192
            r4 = 25455461(0x1846b65, float:4.8643246E-38)
            int r2 = r2 + r4
            r4 = -833162976(0xffffffffce56f120, float:-9.0153165E8)
            r4 = r4 | r1
            int r4 = ~r4
            r6 = 16842950(0x10100c6, float:2.3694113E-38)
            r4 = r4 | r6
            int r4 = r4 * -384
            int r4 = r4 + r2
            r2 = -16842951(0xfffffffffefeff39, float:-1.6947455E38)
            r2 = r2 | r0
            int r2 = ~r2
            r6 = -816320026(0xffffffffcf57f1e6, float:-3.6229545E9)
            r1 = r1 | r6
            int r1 = ~r1
            r1 = r1 | r2
            r2 = 1073721055(0x3fffaedf, float:1.9975241)
            r0 = r0 | r2
            int r0 = ~r0
            r0 = r0 | r1
            r1 = 192(0xc0, float:2.69E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r1, r4, r5)
            int r1 = r0 << 13
            r0 = r0 ^ r1
            int r1 = r0 >>> 17
            r0 = r0 ^ r1
            r1 = 5
            int r1 = r0 << 5
            r0 = r0 ^ r1
            r1 = 2
            r1 = r3[r1]
            int[] r1 = (int[]) r1
            r2 = 0
            r1[r2] = r0
            return
        L_0x20fd:
            r0 = move-exception
            goto L_0x2121
        L_0x20ff:
            r0 = move-exception
            goto L_0x2129
        L_0x2101:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x2107:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x210d:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x2113:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x211a
            throw r1
        L_0x211a:
            throw r0
        L_0x211b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x2121:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x2128
            throw r1
        L_0x2128:
            throw r0
        L_0x2129:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x2130
            throw r1
        L_0x2130:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.j():void");
    }

    private static void k() {
        f10266r = (f10261l + 91) % 128;
        a((Context) null, (a) a.class.getField("b").get((Object) null));
        f10266r = (f10261l + 5) % 128;
    }

    private static void l() {
        f10266r = (f10261l + 99) % 128;
        a((Context) null, (a) a.class.getField("c").get((Object) null));
        int i6 = f10266r + 39;
        f10261l = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    private static void m() {
        int i6 = f10261l;
        f10266r = (i6 + 121) % 128;
        if (f10252b) {
            int i9 = i6 + 85;
            f10266r = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            return;
        }
        f10252b = true;
        f10266r = (i6 + 15) % 128;
        try {
            Constructor<AnonymousClass1> declaredConstructor = AnonymousClass1.class.getDeclaredConstructor((Class[]) null);
            declaredConstructor.setAccessible(true);
            Object[] objArr = {declaredConstructor.newInstance((Object[]) null)};
            Method declaredMethod = db.class.getDeclaredMethod("d", new Class[]{Runnable.class});
            declaredMethod.setAccessible(true);
            declaredMethod.invoke((Object) null, objArr);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static void o() {
        f10266r = (f10261l + 15) % 128;
        a((Context) null, (a) a.class.getField("a").get((Object) null));
        f10266r = (f10261l + 19) % 128;
    }

    private static void s(int i6, String str, int i9, int i10, boolean z9, Object[] objArr) {
        Object obj;
        Class<Object> cls;
        int i11 = i6;
        int i12 = i10;
        int i13 = 5;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        ha haVar = new ha();
        char[] cArr2 = new char[i12];
        haVar.f11776d = 0;
        $11 = ($10 + 13) % 128;
        while (true) {
            int i14 = haVar.f11776d;
            cls = Object.class;
            if (i14 >= i12) {
                break;
            }
            char c9 = cArr[i14];
            haVar.f11774a = c9;
            char c10 = (char) (i9 + c9);
            cArr2[i14] = c10;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(f10264o);
                objArr2[0] = Integer.valueOf(c10);
                Object c11 = jf.c(-46826885);
                if (c11 == null) {
                    byte b9 = (byte) i13;
                    byte b10 = (byte) (b9 - 5);
                    String $$g = $$g(b9, b10, (byte) b10);
                    Class cls2 = Integer.TYPE;
                    c11 = jf.c((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 23, (char) TextUtils.getOffsetBefore("", 0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 593, 766393941, false, $$g, new Class[]{cls2, cls2});
                }
                cArr2[i14] = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = haVar;
                objArr3[0] = haVar;
                Object c12 = jf.c(857350968);
                if (c12 == null) {
                    byte b11 = (byte) 0;
                    c12 = jf.c(24 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 641 - ((Process.getThreadPriority(0) + 20) >> 6), -478058730, false, $$g((byte) 7, b11, (byte) b11), new Class[]{cls, cls});
                }
                ((Method) c12).invoke((Object) null, objArr3);
                i13 = 5;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (i11 > 0) {
            $11 = ($10 + 119) % 128;
            haVar.f11775c = i11;
            char[] cArr3 = new char[i12];
            System.arraycopy(cArr2, 0, cArr3, 0, i12);
            int i15 = haVar.f11775c;
            System.arraycopy(cArr3, 0, cArr2, i12 - i15, i15);
            int i16 = haVar.f11775c;
            System.arraycopy(cArr3, i16, cArr2, 0, i12 - i16);
        }
        if (z9) {
            char[] cArr4 = new char[i12];
            haVar.f11776d = 0;
            while (true) {
                int i17 = haVar.f11776d;
                if (i17 >= i12) {
                    break;
                }
                cArr4[i17] = cArr2[(i12 - i17) - 1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = haVar;
                objArr4[0] = haVar;
                Object c13 = jf.c(857350968);
                if (c13 == null) {
                    byte b12 = (byte) 0;
                    c13 = jf.c(24 - Color.blue(0), (char) ((Process.getThreadPriority(0) + 20) >> 6), TextUtils.getCapsMode("", 0, 0) + 641, -478058730, false, $$g((byte) 7, b12, (byte) b12), new Class[]{cls, cls});
                }
                ((Method) c13).invoke((Object) null, objArr4);
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void u(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = $$a
            int r8 = r8 * 3
            int r8 = 1 - r8
            int r7 = r7 + 4
            int r6 = r6 + 97
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L_0x0013
            r3 = r6
            r6 = r8
            r5 = 0
            goto L_0x0027
        L_0x0013:
            r3 = 0
        L_0x0014:
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r1[r3] = r4
            int r7 = r7 + 1
            if (r5 != r8) goto L_0x0025
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L_0x0025:
            byte r3 = r0[r7]
        L_0x0027:
            int r6 = r6 + r3
            r3 = r5
            goto L_0x0014
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.u(int, short, int, java.lang.Object[]):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void v(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = 101 - r6
            byte[] r0 = $$d
            int r7 = r7 + 4
            int r1 = 23 - r8
            byte[] r1 = new byte[r1]
            int r8 = 22 - r8
            r2 = 0
            if (r0 != 0) goto L_0x0013
            r3 = r0
            r4 = 0
            r0 = r7
            goto L_0x002c
        L_0x0013:
            r3 = 0
        L_0x0014:
            byte r4 = (byte) r6
            int r7 = r7 + 1
            r1[r3] = r4
            if (r3 != r8) goto L_0x0023
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L_0x0023:
            int r3 = r3 + 1
            byte r4 = r0[r7]
            r5 = r0
            r0 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L_0x002c:
            int r7 = -r7
            int r6 = r6 + r7
            int r6 = r6 + -7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L_0x0014
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.v(short, int, short, java.lang.Object[]):void");
    }

    public static void c(Context context, String str, Exception exc) {
        f10266r = (f10261l + 35) % 128;
        e(b.UnexpectedLikelyHookingExceptionDetected, true);
        List<String> list = f10253c;
        if (!list.contains(str)) {
            f10261l = (f10266r + 15) % 128;
            list.add(str);
        }
        C0497q.d(context, C0469c.UNEXPECTED_HOOK_CHECK_ERROR, str, (Throwable) exc);
        a();
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x0230 A[Catch:{ all -> 0x0063 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0282  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x02a4  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x02ab  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void q(byte r28, int r29, int r30, short r31, int r32, java.lang.Object[] r33) {
        /*
            r2 = 2
            r3 = 0
            r4 = 1
            com.facetec.sdk.hh r5 = new com.facetec.sdk.hh
            r5.<init>()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r7 = f10258h
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x0063 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x0063 }
            r8[r4] = r7     // Catch:{ all -> 0x0063 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r30)     // Catch:{ all -> 0x0063 }
            r8[r3] = r7     // Catch:{ all -> 0x0063 }
            r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0063 }
            r10 = 48
            java.lang.String r11 = ""
            r12 = 0
            r13 = 61914(0xf1da, float:8.676E-41)
            if (r9 != 0) goto L_0x0066
            int r9 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0063 }
            int r9 = r9 >> 16
            int r14 = 24 - r9
            float r9 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x0063 }
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            int r9 = r9 + r13
            char r15 = (char) r9     // Catch:{ all -> 0x0063 }
            int r9 = android.text.TextUtils.indexOf(r11, r10)     // Catch:{ all -> 0x0063 }
            int r9 = r9 + 412
            byte r0 = (byte) r4     // Catch:{ all -> 0x0063 }
            int r1 = r0 + -1
            byte r1 = (byte) r1     // Catch:{ all -> 0x0063 }
            byte r13 = (byte) r1     // Catch:{ all -> 0x0063 }
            java.lang.String r19 = $$g(r0, r1, r13)     // Catch:{ all -> 0x0063 }
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch:{ all -> 0x0063 }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0063 }
            r0[r3] = r1     // Catch:{ all -> 0x0063 }
            r0[r4] = r1     // Catch:{ all -> 0x0063 }
            r17 = 1172566895(0x45e3f36f, float:7294.429)
            r18 = 0
            r16 = r9
            r20 = r0
            java.lang.Object r9 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x0063 }
            goto L_0x0066
        L_0x0063:
            r0 = move-exception
            goto L_0x0313
        L_0x0066:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0063 }
            r0 = 0
            java.lang.Object r1 = r9.invoke(r0, r8)     // Catch:{ all -> 0x0063 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0063 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0063 }
            r8 = -1
            if (r1 != r8) goto L_0x0080
            int r8 = $11
            int r8 = r8 + 71
            int r8 = r8 % 128
            $10 = r8
            r8 = 1
            goto L_0x0081
        L_0x0080:
            r8 = 0
        L_0x0081:
            if (r8 == r4) goto L_0x0085
            goto L_0x01eb
        L_0x0085:
            byte[] r1 = f10262m
            if (r1 == 0) goto L_0x0158
            int r9 = $11
            int r9 = r9 + 85
            int r9 = r9 % 128
            $10 = r9
            int r9 = r1.length
            byte[] r15 = new byte[r9]
            r13 = 0
        L_0x0095:
            if (r13 >= r9) goto L_0x0157
            int r14 = $10
            int r14 = r14 + 119
            int r7 = r14 % 128
            $11 = r7
            int r14 = r14 % r2
            r7 = 977406282(0x3a42094a, float:7.401897E-4)
            if (r14 != 0) goto L_0x0103
            byte r14 = r1[r13]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x0063 }
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ all -> 0x0063 }
            r2[r3] = r14     // Catch:{ all -> 0x0063 }
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0063 }
            if (r7 != 0) goto L_0x00ea
            int r7 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0063 }
            int r7 = r7 >> 16
            int r21 = r7 + 23
            int r7 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0063 }
            int r7 = r7 >> 16
            int r7 = r7 + 19788
            char r7 = (char) r7     // Catch:{ all -> 0x0063 }
            float r14 = android.util.TypedValue.complexToFloat(r3)     // Catch:{ all -> 0x0063 }
            int r14 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            int r14 = 808 - r14
            byte r12 = (byte) r3     // Catch:{ all -> 0x0063 }
            byte r10 = (byte) r12     // Catch:{ all -> 0x0063 }
            byte r0 = (byte) r10     // Catch:{ all -> 0x0063 }
            java.lang.String r26 = $$g(r12, r10, r0)     // Catch:{ all -> 0x0063 }
            java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch:{ all -> 0x0063 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0063 }
            r0[r3] = r10     // Catch:{ all -> 0x0063 }
            r24 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
            r25 = 0
            r22 = r7
            r23 = r14
            r27 = r0
            java.lang.Object r7 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x0063 }
        L_0x00ea:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0063 }
            r0 = 0
            java.lang.Object r2 = r7.invoke(r0, r2)     // Catch:{ all -> 0x0063 }
            java.lang.Byte r2 = (java.lang.Byte) r2     // Catch:{ all -> 0x0063 }
            byte r0 = r2.byteValue()     // Catch:{ all -> 0x0063 }
            r15[r13] = r0
            int r13 = r13 % r3
        L_0x00fa:
            r0 = 0
            r2 = 2
            r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
            r10 = 48
            r12 = 0
            goto L_0x0095
        L_0x0103:
            byte r0 = r1[r13]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0063 }
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ all -> 0x0063 }
            r2[r3] = r0     // Catch:{ all -> 0x0063 }
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0063 }
            if (r0 != 0) goto L_0x0146
            r7 = 48
            int r0 = android.text.TextUtils.indexOf(r11, r7, r3, r3)     // Catch:{ all -> 0x0063 }
            int r21 = r0 + 24
            int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x0063 }
            int r0 = r0 >> 24
            int r0 = 19788 - r0
            char r0 = (char) r0     // Catch:{ all -> 0x0063 }
            int r10 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x0063 }
            int r10 = 808 - r10
            byte r12 = (byte) r3     // Catch:{ all -> 0x0063 }
            byte r14 = (byte) r12     // Catch:{ all -> 0x0063 }
            byte r7 = (byte) r14     // Catch:{ all -> 0x0063 }
            java.lang.String r26 = $$g(r12, r14, r7)     // Catch:{ all -> 0x0063 }
            java.lang.Class[] r7 = new java.lang.Class[r4]     // Catch:{ all -> 0x0063 }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0063 }
            r7[r3] = r12     // Catch:{ all -> 0x0063 }
            r24 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
            r25 = 0
            r22 = r0
            r23 = r10
            r27 = r7
            java.lang.Object r0 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x0063 }
        L_0x0146:
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0063 }
            r7 = 0
            java.lang.Object r0 = r0.invoke(r7, r2)     // Catch:{ all -> 0x0063 }
            java.lang.Byte r0 = (java.lang.Byte) r0     // Catch:{ all -> 0x0063 }
            byte r0 = r0.byteValue()     // Catch:{ all -> 0x0063 }
            r15[r13] = r0
            int r13 = r13 + r4
            goto L_0x00fa
        L_0x0157:
            r1 = r15
        L_0x0158:
            if (r1 == 0) goto L_0x01c8
            byte[] r0 = f10262m
            int r1 = f10259i
            r2 = 2
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x0063 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0063 }
            r7[r4] = r1     // Catch:{ all -> 0x0063 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r29)     // Catch:{ all -> 0x0063 }
            r7[r3] = r1     // Catch:{ all -> 0x0063 }
            r1 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0063 }
            if (r1 != 0) goto L_0x01a8
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0063 }
            int r1 = r1 >> 16
            int r9 = 24 - r1
            int r1 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x0063 }
            r2 = 61914(0xf1da, float:8.676E-41)
            int r13 = r2 - r1
            char r10 = (char) r13     // Catch:{ all -> 0x0063 }
            int r1 = android.view.View.MeasureSpec.getMode(r3)     // Catch:{ all -> 0x0063 }
            int r11 = r1 + 411
            byte r1 = (byte) r4     // Catch:{ all -> 0x0063 }
            int r2 = r1 + -1
            byte r2 = (byte) r2     // Catch:{ all -> 0x0063 }
            byte r12 = (byte) r2     // Catch:{ all -> 0x0063 }
            java.lang.String r14 = $$g(r1, r2, r12)     // Catch:{ all -> 0x0063 }
            r1 = 2
            java.lang.Class[] r15 = new java.lang.Class[r1]     // Catch:{ all -> 0x0063 }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0063 }
            r15[r3] = r1     // Catch:{ all -> 0x0063 }
            r15[r4] = r1     // Catch:{ all -> 0x0063 }
            r12 = 1172566895(0x45e3f36f, float:7294.429)
            r13 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0063 }
        L_0x01a8:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0063 }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r7)     // Catch:{ all -> 0x0063 }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x0063 }
            int r1 = r1.intValue()     // Catch:{ all -> 0x0063 }
            byte r0 = r0[r1]
            long r0 = (long) r0
            r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r0 = r0 ^ r9
            int r1 = (int) r0
            byte r0 = (byte) r1
            int r1 = f10258h
            long r1 = (long) r1
            long r1 = r1 ^ r9
            int r2 = (int) r1
            int r0 = r0 + r2
            byte r1 = (byte) r0
            goto L_0x01eb
        L_0x01c8:
            short[] r0 = f10260k
            int r1 = f10259i
            long r1 = (long) r1
            r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r1 = r1 ^ r9
            int r2 = (int) r1
            int r2 = r29 + r2
            short r0 = r0[r2]
            long r0 = (long) r0
            long r0 = r0 ^ r9
            int r1 = (int) r0
            short r0 = (short) r1
            int r1 = f10258h
            long r1 = (long) r1
            long r1 = r1 ^ r9
            int r2 = (int) r1
            int r0 = r0 + r2
            short r1 = (short) r0
            int r0 = $11
            int r0 = r0 + 95
            int r0 = r0 % 128
            $10 = r0
        L_0x01eb:
            if (r1 <= 0) goto L_0x030c
            int r0 = r29 + r1
            r2 = 2
            int r0 = r0 - r2
            int r2 = f10259i
            long r9 = (long) r2
            r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r9 = r9 ^ r11
            int r2 = (int) r9
            int r0 = r0 + r2
            if (r8 == 0) goto L_0x020a
            int r2 = $10
            int r2 = r2 + 17
            int r7 = r2 % 128
            $11 = r7
            r7 = 2
            int r2 = r2 % r7
            if (r2 != 0) goto L_0x020c
        L_0x020a:
            r2 = 0
            goto L_0x020d
        L_0x020c:
            r2 = 1
        L_0x020d:
            int r0 = r0 + r2
            r5.f11806a = r0
            int r0 = f10263n
            r2 = 4
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x0063 }
            r2 = 3
            r7[r2] = r6     // Catch:{ all -> 0x0063 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0063 }
            r2 = 2
            r7[r2] = r0     // Catch:{ all -> 0x0063 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r32)     // Catch:{ all -> 0x0063 }
            r7[r4] = r0     // Catch:{ all -> 0x0063 }
            r7[r3] = r5     // Catch:{ all -> 0x0063 }
            r0 = 737241846(0x2bf16af6, float:1.7153768E-12)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x0063 }
            if (r0 != 0) goto L_0x026c
            int r0 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0063 }
            int r0 = r0 >> 8
            int r8 = 24 - r0
            int r0 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x0063 }
            int r0 = r0 >> 16
            char r9 = (char) r0     // Catch:{ all -> 0x0063 }
            int r0 = android.graphics.Color.alpha(r3)     // Catch:{ all -> 0x0063 }
            int r10 = r0 + 1178
            int r0 = $$f     // Catch:{ all -> 0x0063 }
            r0 = r0 & 15
            byte r0 = (byte) r0     // Catch:{ all -> 0x0063 }
            r2 = 2
            int r11 = r0 + -2
            byte r2 = (byte) r11     // Catch:{ all -> 0x0063 }
            byte r11 = (byte) r2     // Catch:{ all -> 0x0063 }
            java.lang.String r13 = $$g(r0, r2, r11)     // Catch:{ all -> 0x0063 }
            r0 = 4
            java.lang.Class[] r14 = new java.lang.Class[r0]     // Catch:{ all -> 0x0063 }
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            r14[r3] = r0     // Catch:{ all -> 0x0063 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0063 }
            r14[r4] = r2     // Catch:{ all -> 0x0063 }
            r11 = 2
            r14[r11] = r2     // Catch:{ all -> 0x0063 }
            r2 = 3
            r14[r2] = r0     // Catch:{ all -> 0x0063 }
            r11 = -76927272(0xfffffffffb6a2ed8, float:-1.2159476E36)
            r12 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0063 }
        L_0x026c:
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0063 }
            r2 = 0
            java.lang.Object r0 = r0.invoke(r2, r7)     // Catch:{ all -> 0x0063 }
            java.lang.StringBuilder r0 = (java.lang.StringBuilder) r0
            char r2 = r5.f11809e
            r0.append(r2)
            char r0 = r5.f11809e
            r5.f11808d = r0
            byte[] r0 = f10262m
            if (r0 == 0) goto L_0x0298
            int r2 = r0.length
            byte[] r7 = new byte[r2]
            r8 = 0
        L_0x0286:
            if (r8 >= r2) goto L_0x0297
            byte r9 = r0[r8]
            long r9 = (long) r9
            r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r9 = r9 ^ r11
            int r10 = (int) r9
            byte r9 = (byte) r10
            r7[r8] = r9
            int r8 = r8 + r4
            goto L_0x0286
        L_0x0297:
            r0 = r7
        L_0x0298:
            if (r0 == 0) goto L_0x02a4
            int r0 = $10
            int r0 = r0 + 27
            int r0 = r0 % 128
            $11 = r0
            r0 = 1
            goto L_0x02a5
        L_0x02a4:
            r0 = 0
        L_0x02a5:
            r5.f11807c = r4
        L_0x02a7:
            int r2 = r5.f11807c
            if (r2 >= r1) goto L_0x030c
            int r2 = $11
            int r7 = r2 + 109
            int r7 = r7 % 128
            $10 = r7
            if (r0 == 0) goto L_0x02df
            int r2 = r2 + 119
            int r2 = r2 % 128
            $10 = r2
            byte[] r2 = f10262m
            int r7 = r5.f11806a
            int r8 = r7 + -1
            r5.f11806a = r8
            byte r2 = r2[r7]
            long r7 = (long) r2
            r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r7 = r7 ^ r9
            int r2 = (int) r7
            byte r2 = (byte) r2
            char r7 = r5.f11808d
            int r2 = r2 + r31
            byte r2 = (byte) r2
            r2 = r2 ^ r28
            int r7 = r7 + r2
            char r2 = (char) r7
            r5.f11809e = r2
            r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            goto L_0x02fd
        L_0x02df:
            short[] r2 = f10260k
            int r7 = r5.f11806a
            int r8 = r7 + -1
            r5.f11806a = r8
            short r2 = r2[r7]
            long r7 = (long) r2
            r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r7 = r7 ^ r9
            int r2 = (int) r7
            short r2 = (short) r2
            char r7 = r5.f11808d
            int r2 = r2 + r31
            short r2 = (short) r2
            r2 = r2 ^ r28
            int r7 = r7 + r2
            char r2 = (char) r7
            r5.f11809e = r2
        L_0x02fd:
            char r2 = r5.f11809e
            r6.append(r2)
            char r2 = r5.f11809e
            r5.f11808d = r2
            int r2 = r5.f11807c
            int r2 = r2 + r4
            r5.f11807c = r2
            goto L_0x02a7
        L_0x030c:
            java.lang.String r0 = r6.toString()
            r33[r3] = r0
            return
        L_0x0313:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x031a
            throw r1
        L_0x031a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.q(byte, int, int, short, int, java.lang.Object[]):void");
    }

    public static void d() {
        f10259i = 840900639;
        f10258h = 1171865474;
        f10263n = 1122676321;
        f10262m = new byte[]{-7, 117, -28, 9, 10, -3, 2, -17, -2, -29, 114, 14, -28, 118, 8, -119, -8, 3, 17, -48, 14, 0, -8, 6, -2, 26, 43, 24, -73, 13, 4, 56, -61, -16, -13, -10, 7, -1, 6, 114, 88, 52, 78, 91, 88, 10, 119, 119, 94, 17, 72, 91, 13, 116, -42, 123, -41, 101, 63, 21, 118, -48, 102, 62, Framer.EXIT_FRAME_PREFIX, -109, 17, Framer.EXIT_FRAME_PREFIX, -36, -43, 111, -44, -23, -47, 103, 99, -49, 103, 123, -55, -55, -55, -55, -55, -55, -55};
        f10264o = -697709185;
    }

    public static synchronized void e(b bVar, boolean z9) {
        synchronized (bu.class) {
            try {
                int i6 = (f10261l + 111) % 128;
                f10266r = i6;
                if (z9) {
                    f10261l = (i6 + 109) % 128;
                    f10255e |= bVar.f10294i;
                }
                f10251a = bVar.f10294i | f10251a;
                a();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        f10266r = (f10261l + 19) % 128;
        i();
        int i6 = f10261l + 23;
        f10266r = i6 % 128;
        if (i6 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01bb, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x019e A[Catch:{ all -> 0x0083 }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01e8 A[SYNTHETIC, Splitter:B:65:0x01e8] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void a(java.lang.String r19) {
        /*
            r0 = r19
            java.lang.Class<com.facetec.sdk.bu> r1 = com.facetec.sdk.bu.class
            monitor-enter(r1)
            int r2 = r19.hashCode()     // Catch:{ all -> 0x0083 }
            r3 = 97
            r4 = 2
            r5 = -2009472982(0xffffffff8839e02a, float:-5.5934916E-34)
            r6 = 3
            r7 = 4
            r8 = 5
            r9 = 1
            r10 = 0
            if (r2 == r3) goto L_0x015c
            r3 = 104(0x68, float:1.46E-43)
            r11 = 0
            if (r2 == r3) goto L_0x012d
            r3 = 114(0x72, float:1.6E-43)
            if (r2 == r3) goto L_0x00fd
            r3 = 118(0x76, float:1.65E-43)
            if (r2 == r3) goto L_0x00c1
            r3 = 100
            if (r2 == r3) goto L_0x0086
            r3 = 101(0x65, float:1.42E-43)
            if (r2 == r3) goto L_0x002e
            goto L_0x019b
        L_0x002e:
            int r2 = android.os.Process.getThreadPriority(r10)     // Catch:{ all -> 0x0083 }
            int r2 = r2 + 20
            int r2 = r2 >> 6
            int r2 = 67 - r2
            byte r13 = (byte) r2     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = ""
            java.lang.String r3 = ""
            int r2 = android.text.TextUtils.indexOf(r2, r3, r10)     // Catch:{ all -> 0x0083 }
            int r14 = r5 - r2
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0083 }
            int r5 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            int r15 = -73 - r5
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0083 }
            int r2 = r2 >> 16
            int r2 = r2 + 7
            short r2 = (short) r2     // Catch:{ all -> 0x0083 }
            java.lang.String r3 = ""
            int r3 = android.text.TextUtils.getOffsetAfter(r3, r10)     // Catch:{ all -> 0x0083 }
            r5 = -120820035(0xfffffffff8cc6ebd, float:-3.317108E34)
            int r17 = r3 + r5
            java.lang.Object[] r3 = new java.lang.Object[r9]     // Catch:{ all -> 0x0083 }
            r16 = r2
            r18 = r3
            q(r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0083 }
            r2 = r3[r10]     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x0083 }
            boolean r0 = r0.equals(r2)     // Catch:{ all -> 0x0083 }
            if (r0 == r9) goto L_0x0078
            goto L_0x019b
        L_0x0078:
            int r0 = f10266r     // Catch:{ all -> 0x0083 }
            int r0 = r0 + 39
            int r0 = r0 % 128
            f10261l = r0     // Catch:{ all -> 0x0083 }
            r10 = 2
            goto L_0x019c
        L_0x0083:
            r0 = move-exception
            goto L_0x01f3
        L_0x0086:
            int r2 = android.os.Process.myPid()     // Catch:{ all -> 0x0083 }
            int r2 = r2 >> 22
            int r11 = r2 + 1
            java.lang.String r12 = "\u0000"
            java.lang.String r2 = ""
            r3 = 48
            int r2 = android.text.TextUtils.indexOf(r2, r3)     // Catch:{ all -> 0x0083 }
            int r13 = r2 + 240
            int r2 = android.view.View.resolveSize(r10, r10)     // Catch:{ all -> 0x0083 }
            int r14 = r2 + 1
            java.lang.Object[] r2 = new java.lang.Object[r9]     // Catch:{ all -> 0x0083 }
            r15 = 1
            r16 = r2
            s(r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0083 }
            r2 = r2[r10]     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x0083 }
            boolean r0 = r0.equals(r2)     // Catch:{ all -> 0x0083 }
            if (r0 == 0) goto L_0x019b
            int r0 = f10266r     // Catch:{ all -> 0x0083 }
            int r0 = r0 + 63
            int r0 = r0 % 128
            f10261l = r0     // Catch:{ all -> 0x0083 }
            r10 = 1
            goto L_0x019c
        L_0x00c1:
            int r2 = android.os.Process.myPid()     // Catch:{ all -> 0x0083 }
            int r2 = r2 >> 22
            int r13 = 1 - r2
            java.lang.String r14 = "\u0000"
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0083 }
            int r2 = r2 >> 16
            int r15 = 257 - r2
            long r2 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0083 }
            int r16 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            java.lang.Object[] r2 = new java.lang.Object[r9]     // Catch:{ all -> 0x0083 }
            r17 = 0
            r18 = r2
            s(r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0083 }
            r2 = r2[r10]     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x0083 }
            boolean r0 = r0.equals(r2)     // Catch:{ all -> 0x0083 }
            if (r0 != 0) goto L_0x00f2
            goto L_0x019b
        L_0x00f2:
            int r0 = f10261l     // Catch:{ all -> 0x0083 }
            int r0 = r0 + 111
            int r0 = r0 % 128
            f10266r = r0     // Catch:{ all -> 0x0083 }
            r10 = 5
            goto L_0x019c
        L_0x00fd:
            int r2 = android.view.View.MeasureSpec.getMode(r10)     // Catch:{ all -> 0x0083 }
            int r11 = 1 - r2
            java.lang.String r12 = "\u0000"
            java.lang.String r2 = ""
            int r2 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x0083 }
            int r13 = 253 - r2
            java.lang.String r2 = ""
            int r2 = android.text.TextUtils.getOffsetBefore(r2, r10)     // Catch:{ all -> 0x0083 }
            int r14 = r2 + 1
            java.lang.Object[] r2 = new java.lang.Object[r9]     // Catch:{ all -> 0x0083 }
            r15 = 0
            r16 = r2
            s(r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0083 }
            r2 = r2[r10]     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x0083 }
            boolean r0 = r0.equals(r2)     // Catch:{ all -> 0x0083 }
            if (r0 == 0) goto L_0x019b
            r10 = 4
            goto L_0x019c
        L_0x012d:
            int r2 = android.graphics.Color.green(r10)     // Catch:{ all -> 0x0083 }
            int r13 = 1 - r2
            java.lang.String r14 = "\u0000"
            int r2 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0083 }
            int r2 = r2 >> 16
            int r15 = 243 - r2
            long r2 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0083 }
            int r16 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            java.lang.Object[] r2 = new java.lang.Object[r9]     // Catch:{ all -> 0x0083 }
            r17 = 1
            r18 = r2
            s(r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0083 }
            r2 = r2[r10]     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x0083 }
            boolean r0 = r0.equals(r2)     // Catch:{ all -> 0x0083 }
            if (r0 == 0) goto L_0x019b
            r10 = 3
            goto L_0x019c
        L_0x015c:
            float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0083 }
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = -86 - r2
            byte r11 = (byte) r2     // Catch:{ all -> 0x0083 }
            int r2 = android.view.KeyEvent.getDeadChar(r10, r10)     // Catch:{ all -> 0x0083 }
            int r12 = r5 - r2
            int r2 = android.view.View.MeasureSpec.getMode(r10)     // Catch:{ all -> 0x0083 }
            int r13 = -74 - r2
            int r2 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0083 }
            int r2 = r2 >> 16
            int r2 = -66 - r2
            short r14 = (short) r2     // Catch:{ all -> 0x0083 }
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0083 }
            byte r2 = (byte) r2     // Catch:{ all -> 0x0083 }
            r3 = -120820038(0xfffffffff8cc6eba, float:-3.3171074E34)
            int r15 = r2 + r3
            java.lang.Object[] r2 = new java.lang.Object[r9]     // Catch:{ all -> 0x0083 }
            r16 = r2
            q(r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0083 }
            r2 = r2[r10]     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0083 }
            java.lang.String r2 = r2.intern()     // Catch:{ all -> 0x0083 }
            boolean r0 = r0.equals(r2)     // Catch:{ all -> 0x0083 }
            if (r0 == 0) goto L_0x019b
            goto L_0x019c
        L_0x019b:
            r10 = -1
        L_0x019c:
            if (r10 == 0) goto L_0x01e8
            if (r10 == r9) goto L_0x01dd
            if (r10 == r4) goto L_0x01d2
            if (r10 == r6) goto L_0x01c7
            if (r10 == r7) goto L_0x01bc
            if (r10 == r8) goto L_0x01a9
            goto L_0x01ba
        L_0x01a9:
            int r0 = f10254d     // Catch:{ all -> 0x0083 }
            com.facetec.sdk.bu$a r2 = com.facetec.sdk.bu.a.DexGuardVirtualEnvDetected     // Catch:{ all -> 0x0083 }
            int r2 = r2.f10282g     // Catch:{ all -> 0x0083 }
            r0 = r0 | r2
            f10254d = r0     // Catch:{ all -> 0x0083 }
            int r0 = f10266r     // Catch:{ all -> 0x0083 }
            int r0 = r0 + 91
            int r0 = r0 % 128
            f10261l = r0     // Catch:{ all -> 0x0083 }
        L_0x01ba:
            monitor-exit(r1)
            return
        L_0x01bc:
            int r0 = f10254d     // Catch:{ all -> 0x0083 }
            com.facetec.sdk.bu$a r2 = com.facetec.sdk.bu.a.DexGuardRootDetected     // Catch:{ all -> 0x0083 }
            int r2 = r2.f10282g     // Catch:{ all -> 0x0083 }
            r0 = r0 | r2
            f10254d = r0     // Catch:{ all -> 0x0083 }
            monitor-exit(r1)
            return
        L_0x01c7:
            int r0 = f10254d     // Catch:{ all -> 0x0083 }
            com.facetec.sdk.bu$a r2 = com.facetec.sdk.bu.a.DexGuardHookDetected     // Catch:{ all -> 0x0083 }
            int r2 = r2.f10282g     // Catch:{ all -> 0x0083 }
            r0 = r0 | r2
            f10254d = r0     // Catch:{ all -> 0x0083 }
            monitor-exit(r1)
            return
        L_0x01d2:
            int r0 = f10254d     // Catch:{ all -> 0x0083 }
            com.facetec.sdk.bu$a r2 = com.facetec.sdk.bu.a.DexGuardEmulatorDetected     // Catch:{ all -> 0x0083 }
            int r2 = r2.f10282g     // Catch:{ all -> 0x0083 }
            r0 = r0 | r2
            f10254d = r0     // Catch:{ all -> 0x0083 }
            monitor-exit(r1)
            return
        L_0x01dd:
            int r0 = f10254d     // Catch:{ all -> 0x0083 }
            com.facetec.sdk.bu$a r2 = com.facetec.sdk.bu.a.DexGuardDebuggerAttached     // Catch:{ all -> 0x0083 }
            int r2 = r2.f10282g     // Catch:{ all -> 0x0083 }
            r0 = r0 | r2
            f10254d = r0     // Catch:{ all -> 0x0083 }
            monitor-exit(r1)
            return
        L_0x01e8:
            int r0 = f10254d     // Catch:{ all -> 0x0083 }
            com.facetec.sdk.bu$a r2 = com.facetec.sdk.bu.a.DexGuardApkTamper     // Catch:{ all -> 0x0083 }
            int r2 = r2.f10282g     // Catch:{ all -> 0x0083 }
            r0 = r0 | r2
            f10254d = r0     // Catch:{ all -> 0x0083 }
            monitor-exit(r1)
            return
        L_0x01f3:
            monitor-exit(r1)     // Catch:{ all -> 0x0083 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bu.a(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(a aVar, Context context) {
        f10266r = (f10261l + 115) % 128;
        if (aVar == a.DexGuardDebuggerAttached) {
            if (context != null) {
                int i6 = f10266r + 87;
                f10261l = i6 % 128;
                if (i6 % 2 != 0) {
                    e.a(context);
                    throw null;
                } else if (e.a(context)) {
                    return;
                }
            } else {
                return;
            }
        }
        f10254d = aVar.f10282g | f10254d;
        g();
    }

    private static void b(Context context) {
        e(new Object[]{context}, pb.b(), oi.c.a(), -1962012235, 1962012236, ay.a.c(), qc.AnonymousClass2.c());
    }

    public static void e() {
        int i6 = f10266r + 115;
        f10261l = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 33 / 0;
        }
    }

    public static void c() {
        e(new Object[0], gd.AnonymousClass15.a(), gd.AnonymousClass15.a(), 384542242, -384542240, C0497q.AnonymousClass5.c(), FaceTecOverlayCustomization.d());
    }

    public static void a(Context context, a aVar) {
        f10261l = (f10266r + 85) % 128;
        db.d(new D(aVar, context, 18));
        f10261l = (f10266r + 121) % 128;
    }
}
