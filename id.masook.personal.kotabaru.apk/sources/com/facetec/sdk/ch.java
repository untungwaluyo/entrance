package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.media.AudioTrack;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.C0497q;
import com.facetec.sdk.bu;
import com.facetec.sdk.fa;
import com.facetec.sdk.ff;
import com.facetec.sdk.fm;
import com.facetec.sdk.fz;
import com.facetec.sdk.gd;
import com.facetec.sdk.od;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

final class ch {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: E  reason: collision with root package name */
    private static int f10471E;

    /* renamed from: G  reason: collision with root package name */
    private static int f10472G;

    /* renamed from: I  reason: collision with root package name */
    private static /* synthetic */ boolean f10473I = true;

    /* renamed from: J  reason: collision with root package name */
    private static int f10474J;

    /* renamed from: K  reason: collision with root package name */
    private static int f10475K;

    /* renamed from: L  reason: collision with root package name */
    private static byte[] f10476L;

    /* renamed from: M  reason: collision with root package name */
    private static short[] f10477M;

    /* renamed from: N  reason: collision with root package name */
    private static char[] f10478N;

    /* renamed from: O  reason: collision with root package name */
    private static boolean f10479O;

    /* renamed from: P  reason: collision with root package name */
    private static int f10480P;
    private static char Q;

    /* renamed from: R  reason: collision with root package name */
    private static boolean f10481R;

    /* renamed from: S  reason: collision with root package name */
    private static long f10482S;

    /* renamed from: T  reason: collision with root package name */
    private static int f10483T = 0;

    /* renamed from: U  reason: collision with root package name */
    private static char[] f10484U;

    /* renamed from: V  reason: collision with root package name */
    private static int f10485V;

    /* renamed from: W  reason: collision with root package name */
    private static int f10486W;

    /* renamed from: X  reason: collision with root package name */
    private static int f10487X = 1;

    /* renamed from: Y  reason: collision with root package name */
    private static final int f10488Y = 0;

    /* renamed from: Z  reason: collision with root package name */
    private static final byte[] f10489Z = null;

    /* renamed from: c  reason: collision with root package name */
    static volatile String f10490c = "";

    /* renamed from: d  reason: collision with root package name */
    static volatile String f10491d = "";
    private static ch j = null;

    /* renamed from: A  reason: collision with root package name */
    private Date f10492A = null;

    /* renamed from: B  reason: collision with root package name */
    private TimerTask f10493B = null;

    /* renamed from: C  reason: collision with root package name */
    private final boolean f10494C;

    /* renamed from: D  reason: collision with root package name */
    private final Semaphore f10495D = new Semaphore(1);

    /* renamed from: F  reason: collision with root package name */
    private boolean f10496F = false;

    /* renamed from: H  reason: collision with root package name */
    private final Runnable[] f10497H = {new W0(this, 2), new W0(this, 3), new W0(this, 4), new W0(this, 5), new W0(this, 6)};

    /* renamed from: a  reason: collision with root package name */
    final ab f10498a;

    /* renamed from: b  reason: collision with root package name */
    boolean f10499b = false;

    /* renamed from: e  reason: collision with root package name */
    boolean f10500e = false;

    /* renamed from: f  reason: collision with root package name */
    private final ExecutorService f10501f;

    /* renamed from: g  reason: collision with root package name */
    private final ArrayList<WeakReference<b>> f10502g;

    /* renamed from: h  reason: collision with root package name */
    private final ArrayList<WeakReference<d>> f10503h;

    /* renamed from: i  reason: collision with root package name */
    private final ArrayList<WeakReference<a>> f10504i;

    /* renamed from: k  reason: collision with root package name */
    private ck f10505k;

    /* renamed from: l  reason: collision with root package name */
    private ci f10506l;

    /* renamed from: m  reason: collision with root package name */
    private cm f10507m;

    /* renamed from: n  reason: collision with root package name */
    private final WeakReference<Activity> f10508n;

    /* renamed from: o  reason: collision with root package name */
    private final ExecutorService f10509o;

    /* renamed from: p  reason: collision with root package name */
    private cn f10510p;

    /* renamed from: q  reason: collision with root package name */
    private cl f10511q;

    /* renamed from: r  reason: collision with root package name */
    private co f10512r;

    /* renamed from: s  reason: collision with root package name */
    private cv f10513s;

    /* renamed from: t  reason: collision with root package name */
    private cs f10514t;

    /* renamed from: u  reason: collision with root package name */
    private e f10515u;

    /* renamed from: v  reason: collision with root package name */
    private int f10516v = 0;

    /* renamed from: w  reason: collision with root package name */
    private int f10517w;
    private final Object x = new Object();

    /* renamed from: y  reason: collision with root package name */
    private c f10518y = c.NOT_STARTED;

    /* renamed from: z  reason: collision with root package name */
    private final Timer f10519z = new Timer();

    /* renamed from: com.facetec.sdk.ch$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f10520c;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.ch$c[] r0 = com.facetec.sdk.ch.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10520c = r0
                com.facetec.sdk.ch$c r1 = com.facetec.sdk.ch.c.NOT_STARTED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10520c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.ch$c r1 = com.facetec.sdk.ch.c.FINISHED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10520c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.ch$c r1 = com.facetec.sdk.ch.c.WAITING_TO_FINISH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10520c     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.ch$c r1 = com.facetec.sdk.ch.c.PRE_SESSION     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10520c     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.ch$c r1 = com.facetec.sdk.ch.c.PROCESSING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.AnonymousClass3.<clinit>():void");
        }
    }

    public interface a {
        void a();

        void a(cm cmVar, ci ciVar);

        void b();

        void d();

        void e();
    }

    @FunctionalInterface
    public interface b {
        void onIDScanProgress(ck ckVar, cl clVar);
    }

    public enum c {
        NOT_STARTED,
        PRE_SESSION,
        PROCESSING,
        ID_SCAN,
        WAITING_TO_FINISH,
        FINISHED
    }

    @FunctionalInterface
    public interface d {
        void onPreSessionProgress(cv cvVar, cs csVar, co coVar, cn cnVar);
    }

    public static class e {

        /* renamed from: c  reason: collision with root package name */
        public static int f10528c;

        /* renamed from: e  reason: collision with root package name */
        public static int f10529e;

        /* renamed from: a  reason: collision with root package name */
        final byte[] f10530a;

        /* renamed from: b  reason: collision with root package name */
        final int f10531b;

        /* renamed from: d  reason: collision with root package name */
        final int f10532d;

        public e(byte[] bArr, int i6, int i9) {
            this.f10530a = bArr;
            this.f10531b = i6;
            this.f10532d = i9;
        }

        public static int e() {
            int i6 = f10529e;
            int i9 = i6 % 8576123;
            f10529e = i6 + 1;
            if (i9 != 0) {
                return f10528c;
            }
            int myPid = Process.myPid();
            f10528c = myPid;
            return myPid;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$e(int r6, int r7, byte r8) {
        /*
            int r7 = r7 * 3
            int r0 = 1 - r7
            int r8 = 119 - r8
            int r6 = r6 + 4
            byte[] r1 = $$c
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L_0x0015
            r8 = r6
            r4 = r7
            r3 = 0
            goto L_0x002a
        L_0x0015:
            r3 = 0
        L_0x0016:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L_0x0023
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0023:
            int r3 = r3 + 1
            byte r4 = r1[r6]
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
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.$$e(int, int, byte):java.lang.String");
    }

    static {
        init$1();
        init$0();
        p();
        f10485V = 0;
        f10486W = 1;
        q();
        r();
        t();
        f10486W = (f10485V + 107) % 128;
        f10485V = (f10486W + 27) % 128;
    }

    private ch(Activity activity) {
        this.f10508n = new WeakReference<>(activity);
        this.f10501f = Executors.newSingleThreadExecutor();
        this.f10509o = Executors.newSingleThreadExecutor();
        this.f10503h = new ArrayList<>(2);
        this.f10504i = new ArrayList<>(2);
        this.f10502g = new ArrayList<>(2);
        this.f10498a = new ab(activity);
        this.f10494C = bh.c();
        v();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x02c8  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x033a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void A() {
        /*
            r33 = this;
            r3 = 1977515802(0x75de7f1a, float:5.6409562E32)
            r4 = 12
            r5 = 15
            r8 = 0
            r9 = 1
            int r10 = f10483T
            int r10 = r10 + 25
            int r10 = r10 % 128
            f10487X = r10
            r10 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r11 = com.facetec.sdk.jf.c((int) r10)
            r12 = 48
            java.lang.String r13 = ""
            if (r11 != 0) goto L_0x004f
            int r11 = android.text.TextUtils.indexOf(r13, r13, r8)
            int r14 = r11 + 24
            int r11 = android.text.TextUtils.indexOf(r13, r12, r8, r8)
            int r11 = -1 - r11
            char r15 = (char) r11
            int r11 = android.view.View.MeasureSpec.getMode(r8)
            int r11 = 617 - r11
            byte r10 = (byte) r9
            int r0 = -r10
            byte r0 = (byte) r0
            int r1 = r0 + 1
            byte r1 = (byte) r1
            java.lang.Object[] r2 = new java.lang.Object[r9]
            ad(r10, r0, r1, r2)
            r0 = r2[r8]
            r19 = r0
            java.lang.String r19 = (java.lang.String) r19
            r20 = 0
            r17 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r18 = 0
            r16 = r11
            java.lang.Object r11 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)
        L_0x004f:
            java.lang.reflect.Field r11 = (java.lang.reflect.Field) r11
            r0 = 0
            long r1 = r11.getLong(r0)
            r10 = -1
            java.lang.String r14 = "\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001"
            java.lang.String r15 = "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001"
            r6 = 37
            r18 = 0
            r7 = 22
            int r25 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r25 == 0) goto L_0x014b
            int r10 = f10487X
            int r10 = r10 + 69
            int r10 = r10 % 128
            f10483T = r10
            r10 = 1881(0x759, double:9.293E-321)
            long r1 = r1 + r10
            int[] r10 = new int[]{r8, r7, r8, r8}
            java.lang.Object[] r11 = new java.lang.Object[r9]
            af(r9, r15, r10, r11)
            r10 = r11[r8]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Class r10 = java.lang.Class.forName(r10)
            int[] r11 = new int[]{r7, r5, r6, r4}
            java.lang.Object[] r4 = new java.lang.Object[r9]
            af(r8, r14, r11, r4)
            r4 = r4[r8]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Class[] r11 = new java.lang.Class[r8]
            java.lang.reflect.Method r4 = r10.getDeclaredMethod(r4, r11)
            java.lang.Object[] r10 = new java.lang.Object[r8]
            java.lang.Object r4 = r4.invoke(r0, r10)
            java.lang.Long r4 = (java.lang.Long) r4
            long r10 = r4.longValue()
            int r4 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r4 < 0) goto L_0x014b
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r3)
            if (r1 != 0) goto L_0x00df
            long r1 = android.os.SystemClock.uptimeMillis()
            r28 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r29 = 0
            int r3 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            int r25 = 25 - r3
            int r1 = android.text.TextUtils.getTrimmedLength(r13)
            char r1 = (char) r1
            int r2 = android.text.TextUtils.indexOf(r13, r12, r8, r8)
            int r2 = r2 + 618
            byte r3 = (byte) r8
            int r4 = r3 + -1
            byte r4 = (byte) r4
            int r5 = r4 + 1
            byte r5 = (byte) r5
            java.lang.Object[] r6 = new java.lang.Object[r9]
            ad(r3, r4, r5, r6)
            r3 = r6[r8]
            r30 = r3
            java.lang.String r30 = (java.lang.String) r30
            r31 = 0
            r26 = r1
            r27 = r2
            java.lang.Object r1 = com.facetec.sdk.jf.c(r25, r26, r27, r28, r29, r30, r31)
        L_0x00df:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            java.lang.Object r1 = r1.get(r0)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r2 = 4
            java.lang.Object[] r3 = new java.lang.Object[r2]
            int[] r2 = new int[r9]
            r3[r9] = r2
            int[] r4 = new int[r9]
            r5 = 2
            r3[r5] = r4
            int[] r4 = new int[r9]
            r5 = 3
            r3[r5] = r4
            r6 = r1[r9]
            int[] r6 = (int[]) r6
            r6 = r6[r8]
            r7 = r1[r5]
            int[] r7 = (int[]) r7
            r5 = r7[r8]
            r1 = r1[r8]
            java.lang.String[] r1 = (java.lang.String[]) r1
            int[] r2 = (int[]) r2
            r2[r8] = r6
            int[] r4 = (int[]) r4
            r4[r8] = r5
            r3[r8] = r1
            int r1 = java.lang.System.identityHashCode(r33)
            int r2 = ~r1
            r4 = -460074743(0xffffffffe493d109, float:-2.1813872E22)
            r5 = r4 | r2
            int r5 = ~r5
            r6 = 877254345(0x3449d6c9, float:1.8797722E-7)
            r7 = r1 | r6
            int r7 = ~r7
            r5 = r5 | r7
            r7 = 959(0x3bf, float:1.344E-42)
            int r5 = r5 * 959
            r10 = 1980610795(0x760db8eb, float:7.186176E32)
            int r5 = r5 + r10
            r1 = r1 | r4
            int r1 = ~r1
            r2 = r2 | r6
            int r2 = ~r2
            r1 = r1 | r2
            r2 = -1289147162(0xffffffffb3292ce6, float:-3.9389214E-8)
            int r1 = android.support.v4.media.session.h.k(r1, r7, r5, r2)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r4 = r3[r2]
            int[] r4 = (int[]) r4
            r4[r8] = r1
        L_0x0148:
            r1 = 3
            goto L_0x02ba
        L_0x014b:
            r1 = 109(0x6d, float:1.53E-43)
            r2 = 16
            int[] r1 = new int[]{r6, r2, r1, r8}
            java.lang.Object[] r4 = new java.lang.Object[r9]
            java.lang.String r10 = "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001"
            af(r9, r10, r1, r4)
            r1 = r4[r8]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Class r1 = java.lang.Class.forName(r1)
            r4 = 10
            r10 = 53
            int[] r2 = new int[]{r10, r2, r8, r4}
            java.lang.Object[] r4 = new java.lang.Object[r9]
            java.lang.String r10 = "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001"
            af(r8, r10, r2, r4)
            r2 = r4[r8]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Class[] r4 = new java.lang.Class[r9]
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            r4[r8] = r10
            java.lang.reflect.Method r1 = r1.getMethod(r2, r4)
            java.lang.Object[] r2 = new java.lang.Object[r9]
            r2[r8] = r33
            java.lang.Object r1 = r1.invoke(r0, r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2 = 3
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x01f6 }
            r2 = -1289147162(0xffffffffb3292ce6, float:-3.9389214E-8)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x01f6 }
            r10 = 2
            r4[r10] = r2     // Catch:{ all -> 0x01f6 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x01f6 }
            r4[r9] = r2     // Catch:{ all -> 0x01f6 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x01f6 }
            r4[r8] = r1     // Catch:{ all -> 0x01f6 }
            r1 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x01f6 }
            if (r1 != 0) goto L_0x01f9
            int r1 = android.os.Process.myTid()     // Catch:{ all -> 0x01f6 }
            int r1 = r1 >> r7
            int r26 = 24 - r1
            float r1 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x01f6 }
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r1 = r1 + -1
            char r1 = (char) r1     // Catch:{ all -> 0x01f6 }
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x01f6 }
            int r2 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            int r2 = r2 + 616
            byte r10 = (byte) r8     // Catch:{ all -> 0x01f6 }
            int r11 = r10 + -1
            byte r11 = (byte) r11     // Catch:{ all -> 0x01f6 }
            int r12 = r11 + 1
            byte r12 = (byte) r12     // Catch:{ all -> 0x01f6 }
            java.lang.Object[] r5 = new java.lang.Object[r9]     // Catch:{ all -> 0x01f6 }
            ad(r10, r11, r12, r5)     // Catch:{ all -> 0x01f6 }
            r5 = r5[r8]     // Catch:{ all -> 0x01f6 }
            r31 = r5
            java.lang.String r31 = (java.lang.String) r31     // Catch:{ all -> 0x01f6 }
            r5 = 3
            java.lang.Class[] r10 = new java.lang.Class[r5]     // Catch:{ all -> 0x01f6 }
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x01f6 }
            r10[r8] = r5     // Catch:{ all -> 0x01f6 }
            r10[r9] = r5     // Catch:{ all -> 0x01f6 }
            r11 = 2
            r10[r11] = r5     // Catch:{ all -> 0x01f6 }
            r29 = 89278354(0x5524792, float:9.887298E-36)
            r30 = 0
            r27 = r1
            r28 = r2
            r32 = r10
            java.lang.Object r1 = com.facetec.sdk.jf.c(r26, r27, r28, r29, r30, r31, r32)     // Catch:{ all -> 0x01f6 }
            goto L_0x01f9
        L_0x01f6:
            r0 = move-exception
            goto L_0x03d3
        L_0x01f9:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x01f6 }
            java.lang.Object r1 = r1.invoke(r0, r4)     // Catch:{ all -> 0x01f6 }
            java.lang.Object[] r1 = (java.lang.Object[]) r1     // Catch:{ all -> 0x01f6 }
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r3)
            if (r2 != 0) goto L_0x023b
            long r2 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r29 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r30 = 0
            int r4 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            int r26 = r4 + 23
            int r2 = android.graphics.Color.argb(r8, r8, r8, r8)
            char r2 = (char) r2
            int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r18)
            int r3 = 617 - r3
            byte r4 = (byte) r8
            int r5 = r4 + -1
            byte r5 = (byte) r5
            int r10 = r5 + 1
            byte r10 = (byte) r10
            java.lang.Object[] r11 = new java.lang.Object[r9]
            ad(r4, r5, r10, r11)
            r4 = r11[r8]
            r31 = r4
            java.lang.String r31 = (java.lang.String) r31
            r32 = 0
            r27 = r2
            r28 = r3
            java.lang.Object r2 = com.facetec.sdk.jf.c(r26, r27, r28, r29, r30, r31, r32)
        L_0x023b:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r2.set(r0, r1)
            int[] r2 = new int[]{r8, r7, r8, r8}     // Catch:{ Exception -> 0x03cd }
            java.lang.Object[] r3 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x03cd }
            af(r9, r15, r2, r3)     // Catch:{ Exception -> 0x03cd }
            r2 = r3[r8]     // Catch:{ Exception -> 0x03cd }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x03cd }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ Exception -> 0x03cd }
            r3 = 15
            r4 = 12
            int[] r3 = new int[]{r7, r3, r6, r4}     // Catch:{ Exception -> 0x03cd }
            java.lang.Object[] r4 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x03cd }
            af(r8, r14, r3, r4)     // Catch:{ Exception -> 0x03cd }
            r3 = r4[r8]     // Catch:{ Exception -> 0x03cd }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x03cd }
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ Exception -> 0x03cd }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r4)     // Catch:{ Exception -> 0x03cd }
            java.lang.Object[] r3 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x03cd }
            java.lang.Object r2 = r2.invoke(r0, r3)     // Catch:{ Exception -> 0x03cd }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x03cd }
            long r2 = r2.longValue()     // Catch:{ Exception -> 0x03cd }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r3 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x02b2
            int r3 = android.widget.ExpandableListView.getPackedPositionType(r18)
            int r21 = 24 - r3
            int r3 = android.text.TextUtils.indexOf(r13, r13, r8, r8)
            char r3 = (char) r3
            int r4 = android.graphics.Color.red(r8)
            int r4 = r4 + 617
            byte r5 = (byte) r9
            int r6 = -r5
            byte r6 = (byte) r6
            int r7 = r6 + 1
            byte r7 = (byte) r7
            java.lang.Object[] r10 = new java.lang.Object[r9]
            ad(r5, r6, r7, r10)
            r5 = r10[r8]
            r26 = r5
            java.lang.String r26 = (java.lang.String) r26
            r27 = 0
            r24 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r25 = 0
            r22 = r3
            r23 = r4
            java.lang.Object r3 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
        L_0x02b2:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r3.set(r0, r2)
            r3 = r1
            goto L_0x0148
        L_0x02ba:
            r2 = r3[r1]
            int[] r2 = (int[]) r2
            r1 = r2[r8]
            r2 = r3[r9]
            int[] r2 = (int[]) r2
            r2 = r2[r8]
            if (r2 != r1) goto L_0x033a
            r1 = 4
            java.lang.Object[] r0 = new java.lang.Object[r1]
            int[] r1 = new int[r9]
            r0[r9] = r1
            int[] r2 = new int[r9]
            r4 = 2
            r0[r4] = r2
            int[] r2 = new int[r9]
            r5 = 3
            r0[r5] = r2
            r6 = r3[r4]
            int[] r6 = (int[]) r6
            r4 = r6[r8]
            r6 = r3[r9]
            int[] r6 = (int[]) r6
            r6 = r6[r8]
            r5 = r3[r5]
            int[] r5 = (int[]) r5
            r5 = r5[r8]
            r3 = r3[r8]
            java.lang.String[] r3 = (java.lang.String[]) r3
            int[] r1 = (int[]) r1
            r1[r8] = r6
            int[] r2 = (int[]) r2
            r2[r8] = r5
            r0[r8] = r3
            int r1 = java.lang.System.identityHashCode(r33)
            r2 = -407756907(0xffffffffe7b21f95, float:-1.6823276E24)
            r3 = r2 | r1
            int r3 = ~r3
            r5 = 134594602(0x805c02a, float:4.024912E-34)
            r3 = r3 | r5
            r5 = 929572181(0x37682555, float:1.383697E-5)
            r5 = r5 | r1
            int r5 = ~r5
            r3 = r3 | r5
            int r3 = r3 * -754
            r5 = -1269364327(0xffffffffb4570999, float:-2.0026927E-7)
            int r3 = r3 + r5
            r5 = -134594603(0xfffffffff7fa3fd5, float:-1.01513194E34)
            r5 = r5 | r1
            int r5 = ~r5
            int r1 = ~r1
            r6 = 1064166783(0x3f6de57f, float:0.9292831)
            r6 = r6 | r1
            int r6 = ~r6
            r5 = r5 | r6
            int r5 = r5 * -754
            int r5 = r5 + r3
            r3 = 754(0x2f2, float:1.057E-42)
            r1 = r1 | r2
            int r1 = android.support.v4.media.session.h.k(r1, r3, r5, r4)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r8] = r1
            return
        L_0x033a:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4 = r3[r8]
            java.lang.String[] r4 = (java.lang.String[]) r4
            if (r4 == 0) goto L_0x0350
            r5 = 0
        L_0x0346:
            int r6 = r4.length
            if (r5 >= r6) goto L_0x0350
            r6 = r4[r5]
            r1.add(r6)
            int r5 = r5 + r9
            goto L_0x0346
        L_0x0350:
            int[] r1 = new int[r2]
            int r4 = r2 + -1
            r1[r4] = r9
            int r2 = r2 * r4
            r4 = 2
            int r2 = r2 % r4
            int r2 = r2 - r9
            r1 = r1[r2]
            android.widget.Toast r0 = android.widget.Toast.makeText(r0, r1, r9)
            r0.show()
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int[] r1 = new int[r9]
            r0[r9] = r1
            int[] r2 = new int[r9]
            r0[r4] = r2
            int[] r2 = new int[r9]
            r5 = 3
            r0[r5] = r2
            r6 = r3[r4]
            int[] r6 = (int[]) r6
            r4 = r6[r8]
            r6 = r3[r9]
            int[] r6 = (int[]) r6
            r6 = r6[r8]
            r5 = r3[r5]
            int[] r5 = (int[]) r5
            r5 = r5[r8]
            r3 = r3[r8]
            java.lang.String[] r3 = (java.lang.String[]) r3
            int[] r1 = (int[]) r1
            r1[r8] = r6
            int[] r2 = (int[]) r2
            r2[r8] = r5
            r0[r8] = r3
            int r1 = java.lang.System.identityHashCode(r33)
            int r2 = ~r1
            r3 = -1026206321(0xffffffffc2d5558f, float:-106.66711)
            r3 = r3 | r2
            int r3 = ~r3
            r5 = 757112880(0x2d20a030, float:9.130516E-12)
            r3 = r3 | r5
            r5 = -42029328(0xfffffffffd7eaef0, float:-2.1158265E37)
            r1 = r1 | r5
            int r1 = ~r1
            r3 = r3 | r1
            int r3 = r3 * -713
            r5 = 90794152(0x56968a8, float:1.097483E-35)
            int r3 = r3 + r5
            int r1 = r1 * 1426
            int r1 = r1 + r3
            r3 = -311122768(0xffffffffed74a4b0, float:-4.7320898E27)
            r2 = r2 | r3
            int r2 = ~r2
            r3 = 713(0x2c9, float:9.99E-43)
            int r1 = android.support.v4.media.session.h.k(r2, r3, r1, r4)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r8] = r1
            return
        L_0x03cd:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x03d3:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x03da
            throw r1
        L_0x03da:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.A():void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x02df  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x035e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void B() {
        /*
            r32 = this;
            r3 = 48
            r4 = 1977515802(0x75de7f1a, float:5.6409562E32)
            r5 = 12
            r8 = 0
            r9 = 1
            int r10 = f10483T
            int r10 = r10 + 41
            int r10 = r10 % 128
            f10487X = r10
            r10 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r11 = com.facetec.sdk.jf.c((int) r10)
            java.lang.String r12 = ""
            if (r11 != 0) goto L_0x004e
            int r11 = android.view.MotionEvent.axisFromString(r12)
            int r13 = 23 - r11
            r11 = 16777216(0x1000000, float:2.3509887E-38)
            int r14 = android.graphics.Color.rgb(r8, r8, r8)
            int r14 = r14 + r11
            char r14 = (char) r14
            int r11 = android.view.ViewConfiguration.getScrollBarSize()
            int r11 = r11 >> 8
            int r15 = 617 - r11
            byte r11 = (byte) r9
            int r0 = -r11
            byte r0 = (byte) r0
            int r10 = r0 + 1
            byte r10 = (byte) r10
            java.lang.Object[] r1 = new java.lang.Object[r9]
            ad(r11, r0, r10, r1)
            r0 = r1[r8]
            r18 = r0
            java.lang.String r18 = (java.lang.String) r18
            r19 = 0
            r16 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r17 = 0
            java.lang.Object r11 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)
        L_0x004e:
            java.lang.reflect.Field r11 = (java.lang.reflect.Field) r11
            r0 = 0
            long r10 = r11.getLong(r0)
            r1 = 15
            java.lang.String r13 = "\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001"
            java.lang.String r14 = "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001"
            r15 = -1
            r7 = 37
            r6 = 22
            int r22 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r22 == 0) goto L_0x0158
            r22 = 1889(0x761, double:9.333E-321)
            long r10 = r10 + r22
            int[] r15 = new int[]{r8, r6, r8, r8}
            java.lang.Object[] r2 = new java.lang.Object[r9]
            af(r9, r14, r15, r2)
            r2 = r2[r8]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Class r2 = java.lang.Class.forName(r2)
            int[] r15 = new int[]{r6, r1, r7, r5}
            java.lang.Object[] r1 = new java.lang.Object[r9]
            af(r8, r13, r15, r1)
            r1 = r1[r8]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Class[] r15 = new java.lang.Class[r8]
            java.lang.reflect.Method r1 = r2.getDeclaredMethod(r1, r15)
            java.lang.Object[] r2 = new java.lang.Object[r8]
            java.lang.Object r1 = r1.invoke(r0, r2)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r15 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r15 < 0) goto L_0x0158
            int r1 = f10487X
            int r1 = r1 + 105
            int r1 = r1 % 128
            f10483T = r1
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r4)
            if (r1 != 0) goto L_0x00dd
            int r1 = android.text.TextUtils.indexOf(r12, r3, r8, r8)
            int r22 = r1 + 25
            int r1 = android.view.Gravity.getAbsoluteGravity(r8, r8)
            char r1 = (char) r1
            int r2 = android.view.View.getDefaultSize(r8, r8)
            int r2 = r2 + 617
            byte r3 = (byte) r8
            int r4 = r3 + -1
            byte r4 = (byte) r4
            int r5 = r4 + 1
            byte r5 = (byte) r5
            java.lang.Object[] r6 = new java.lang.Object[r9]
            ad(r3, r4, r5, r6)
            r3 = r6[r8]
            r27 = r3
            java.lang.String r27 = (java.lang.String) r27
            r28 = 0
            r25 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r26 = 0
            r23 = r1
            r24 = r2
            java.lang.Object r1 = com.facetec.sdk.jf.c(r22, r23, r24, r25, r26, r27, r28)
        L_0x00dd:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            java.lang.Object r1 = r1.get(r0)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r2 = 4
            java.lang.Object[] r3 = new java.lang.Object[r2]
            int[] r2 = new int[r9]
            r3[r9] = r2
            int[] r4 = new int[r9]
            r5 = 2
            r3[r5] = r4
            int[] r4 = new int[r9]
            r5 = 3
            r3[r5] = r4
            r6 = r1[r9]
            int[] r6 = (int[]) r6
            r6 = r6[r8]
            r7 = r1[r5]
            int[] r7 = (int[]) r7
            r5 = r7[r8]
            r1 = r1[r8]
            java.lang.String[] r1 = (java.lang.String[]) r1
            int[] r2 = (int[]) r2
            r2[r8] = r6
            int[] r4 = (int[]) r4
            r4[r8] = r5
            r3[r8] = r1
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            long r1 = r1.maxMemory()
            int r2 = (int) r1
            int r1 = ~r2
            r4 = 611173688(0x246dc538, float:5.1558234E-17)
            r4 = r4 | r1
            int r4 = ~r4
            r5 = 184549511(0xb000087, float:2.46523E-32)
            r4 = r4 | r5
            int r4 = r4 * -108
            r5 = 312766105(0x12a46e99, float:1.03771195E-27)
            int r4 = r4 + r5
            r5 = -726155400(0xffffffffd4b7bf78, float:-6.3135306E12)
            r5 = r5 | r2
            int r5 = ~r5
            r6 = 69567800(0x4258538, float:1.9456828E-36)
            r5 = r5 | r6
            r7 = 726155399(0x2b484087, float:7.1143823E-13)
            r1 = r1 | r7
            int r1 = ~r1
            r1 = r1 | r5
            r5 = 54
            int r1 = r1 * 54
            int r1 = r1 + r4
            r2 = r2 | r6
            r4 = 101247602(0x608ea72, float:2.5751E-35)
            int r1 = android.support.v4.media.session.h.k(r2, r5, r1, r4)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r4 = r3[r2]
            int[] r4 = (int[]) r4
            r4[r8] = r1
        L_0x0155:
            r1 = 3
            goto L_0x02d1
        L_0x0158:
            r1 = 109(0x6d, float:1.53E-43)
            r2 = 16
            int[] r1 = new int[]{r7, r2, r1, r8}
            java.lang.Object[] r10 = new java.lang.Object[r9]
            java.lang.String r11 = "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001"
            af(r9, r11, r1, r10)
            r1 = r10[r8]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Class r1 = java.lang.Class.forName(r1)
            r10 = 53
            r11 = 10
            int[] r10 = new int[]{r10, r2, r8, r11}
            java.lang.Object[] r11 = new java.lang.Object[r9]
            java.lang.String r15 = "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001"
            af(r8, r15, r10, r11)
            r10 = r11[r8]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Class[] r11 = new java.lang.Class[r9]
            java.lang.Class<java.lang.Object> r15 = java.lang.Object.class
            r11[r8] = r15
            java.lang.reflect.Method r1 = r1.getMethod(r10, r11)
            java.lang.Object[] r10 = new java.lang.Object[r9]
            r10[r8] = r32
            java.lang.Object r1 = r1.invoke(r0, r10)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r10 = 3
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x01fe }
            r10 = 101247602(0x608ea72, float:2.5751E-35)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x01fe }
            r15 = 2
            r11[r15] = r10     // Catch:{ all -> 0x01fe }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x01fe }
            r11[r9] = r10     // Catch:{ all -> 0x01fe }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x01fe }
            r11[r8] = r1     // Catch:{ all -> 0x01fe }
            r1 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x01fe }
            if (r1 != 0) goto L_0x0201
            int r1 = android.text.TextUtils.indexOf(r12, r3)     // Catch:{ all -> 0x01fe }
            int r25 = 23 - r1
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x01fe }
            int r1 = r1 >> r2
            char r1 = (char) r1     // Catch:{ all -> 0x01fe }
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x01fe }
            int r2 = r3 >> 16
            int r2 = r2 + 617
            byte r3 = (byte) r8     // Catch:{ all -> 0x01fe }
            int r10 = r3 + -1
            byte r10 = (byte) r10     // Catch:{ all -> 0x01fe }
            int r15 = r10 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x01fe }
            java.lang.Object[] r5 = new java.lang.Object[r9]     // Catch:{ all -> 0x01fe }
            ad(r3, r10, r15, r5)     // Catch:{ all -> 0x01fe }
            r3 = r5[r8]     // Catch:{ all -> 0x01fe }
            r30 = r3
            java.lang.String r30 = (java.lang.String) r30     // Catch:{ all -> 0x01fe }
            r3 = 3
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ all -> 0x01fe }
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x01fe }
            r5[r8] = r3     // Catch:{ all -> 0x01fe }
            r5[r9] = r3     // Catch:{ all -> 0x01fe }
            r10 = 2
            r5[r10] = r3     // Catch:{ all -> 0x01fe }
            r28 = 89278354(0x5524792, float:9.887298E-36)
            r29 = 0
            r26 = r1
            r27 = r2
            r31 = r5
            java.lang.Object r1 = com.facetec.sdk.jf.c(r25, r26, r27, r28, r29, r30, r31)     // Catch:{ all -> 0x01fe }
            goto L_0x0201
        L_0x01fe:
            r0 = move-exception
            goto L_0x03f8
        L_0x0201:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x01fe }
            java.lang.Object r1 = r1.invoke(r0, r11)     // Catch:{ all -> 0x01fe }
            r3 = r1
            java.lang.Object[] r3 = (java.lang.Object[]) r3     // Catch:{ all -> 0x01fe }
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r4)
            if (r1 != 0) goto L_0x024c
            int r1 = android.text.TextUtils.indexOf(r12, r12, r8, r8)
            int r25 = 24 - r1
            long r1 = android.os.SystemClock.currentThreadTimeMillis()
            r28 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r29 = 0
            r4 = -1
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            int r10 = r10 + -1
            char r1 = (char) r10
            long r4 = android.view.ViewConfiguration.getZoomControlsTimeout()
            r10 = 0
            int r2 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            int r2 = r2 + 616
            byte r4 = (byte) r8
            int r5 = r4 + -1
            byte r5 = (byte) r5
            int r10 = r5 + 1
            byte r10 = (byte) r10
            java.lang.Object[] r11 = new java.lang.Object[r9]
            ad(r4, r5, r10, r11)
            r4 = r11[r8]
            r30 = r4
            java.lang.String r30 = (java.lang.String) r30
            r31 = 0
            r26 = r1
            r27 = r2
            java.lang.Object r1 = com.facetec.sdk.jf.c(r25, r26, r27, r28, r29, r30, r31)
        L_0x024c:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r1.set(r0, r3)
            int[] r1 = new int[]{r8, r6, r8, r8}     // Catch:{ Exception -> 0x03f2 }
            java.lang.Object[] r2 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x03f2 }
            af(r9, r14, r1, r2)     // Catch:{ Exception -> 0x03f2 }
            r1 = r2[r8]     // Catch:{ Exception -> 0x03f2 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x03f2 }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ Exception -> 0x03f2 }
            r2 = 15
            r4 = 12
            int[] r2 = new int[]{r6, r2, r7, r4}     // Catch:{ Exception -> 0x03f2 }
            java.lang.Object[] r4 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x03f2 }
            af(r8, r13, r2, r4)     // Catch:{ Exception -> 0x03f2 }
            r2 = r4[r8]     // Catch:{ Exception -> 0x03f2 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x03f2 }
            java.lang.Class[] r4 = new java.lang.Class[r8]     // Catch:{ Exception -> 0x03f2 }
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r4)     // Catch:{ Exception -> 0x03f2 }
            java.lang.Object[] r2 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x03f2 }
            java.lang.Object r1 = r1.invoke(r0, r2)     // Catch:{ Exception -> 0x03f2 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x03f2 }
            long r1 = r1.longValue()     // Catch:{ Exception -> 0x03f2 }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x02ca
            int r2 = android.view.ViewConfiguration.getTouchSlop()
            int r2 = r2 >> 8
            int r20 = 24 - r2
            int r2 = android.os.Process.getGidForName(r12)
            int r2 = -1 - r2
            char r2 = (char) r2
            float r4 = android.media.AudioTrack.getMaxVolume()
            r5 = 0
            r23 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r24 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = r4 + 616
            byte r5 = (byte) r9
            int r6 = -r5
            byte r6 = (byte) r6
            int r7 = r6 + 1
            byte r7 = (byte) r7
            java.lang.Object[] r10 = new java.lang.Object[r9]
            ad(r5, r6, r7, r10)
            r5 = r10[r8]
            r25 = r5
            java.lang.String r25 = (java.lang.String) r25
            r26 = 0
            r21 = r2
            r22 = r4
            java.lang.Object r2 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)
        L_0x02ca:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r2.set(r0, r1)
            goto L_0x0155
        L_0x02d1:
            r2 = r3[r1]
            int[] r2 = (int[]) r2
            r1 = r2[r8]
            r2 = r3[r9]
            int[] r2 = (int[]) r2
            r2 = r2[r8]
            if (r2 != r1) goto L_0x035e
            r1 = 4
            java.lang.Object[] r0 = new java.lang.Object[r1]
            int[] r1 = new int[r9]
            r0[r9] = r1
            int[] r2 = new int[r9]
            r4 = 2
            r0[r4] = r2
            int[] r2 = new int[r9]
            r5 = 3
            r0[r5] = r2
            r6 = r3[r4]
            int[] r6 = (int[]) r6
            r4 = r6[r8]
            r6 = r3[r9]
            int[] r6 = (int[]) r6
            r6 = r6[r8]
            r5 = r3[r5]
            int[] r5 = (int[]) r5
            r5 = r5[r8]
            r3 = r3[r8]
            java.lang.String[] r3 = (java.lang.String[]) r3
            int[] r1 = (int[]) r1
            r1[r8] = r6
            int[] r2 = (int[]) r2
            r2[r8] = r5
            r0[r8] = r3
            long r1 = android.os.Process.getElapsedCpuTime()
            int r2 = (int) r1
            r1 = -548917193(0xffffffffdf483037, float:-1.442509E19)
            r1 = r1 | r2
            int r1 = ~r1
            int r3 = ~r2
            r5 = 788411895(0x2efe35f7, float:1.1560169E-10)
            r5 = r5 | r3
            int r5 = ~r5
            r1 = r1 | r5
            r5 = 548917192(0x20b7cfc8, float:3.1138904E-19)
            r5 = r5 | r3
            int r5 = ~r5
            r1 = r1 | r5
            int r1 = r1 * -516
            r6 = -1982853373(0xffffffff89d00f03, float:-5.0088296E-33)
            int r1 = r1 + r6
            r6 = -548799937(0xffffffffdf49fa3f, float:-1.4554014E19)
            r2 = r2 | r6
            int r2 = ~r2
            r6 = -239611960(0xfffffffff1b7cfc8, float:-1.8203824E30)
            r3 = r3 | r6
            int r3 = ~r3
            r2 = r2 | r3
            r3 = 516(0x204, float:7.23E-43)
            int r2 = r2 * 516
            int r2 = r2 + r1
            r1 = 239611959(0xe483037, float:2.4675118E-30)
            r1 = r1 | r5
            int r1 = android.support.v4.media.session.h.k(r1, r3, r2, r4)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r8] = r1
            int r0 = f10487X
            int r0 = r0 + 47
            int r0 = r0 % 128
            f10483T = r0
            return
        L_0x035e:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4 = r3[r8]
            java.lang.String[] r4 = (java.lang.String[]) r4
            if (r4 == 0) goto L_0x037c
            int r5 = f10487X
            int r5 = r5 + 49
            int r5 = r5 % 128
            f10483T = r5
            r5 = 0
        L_0x0372:
            int r6 = r4.length
            if (r5 >= r6) goto L_0x037c
            r6 = r4[r5]
            r1.add(r6)
            int r5 = r5 + r9
            goto L_0x0372
        L_0x037c:
            int r1 = r2 + -1
            int r1 = r1 * r2
            r4 = 2
            int r1 = r1 % r4
            int r2 = r2 / r1
            android.widget.Toast r0 = android.widget.Toast.makeText(r0, r2, r8)
            r0.show()
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int[] r1 = new int[r9]
            r0[r9] = r1
            int[] r2 = new int[r9]
            r0[r4] = r2
            int[] r2 = new int[r9]
            r5 = 3
            r0[r5] = r2
            r6 = r3[r4]
            int[] r6 = (int[]) r6
            r4 = r6[r8]
            r6 = r3[r9]
            int[] r6 = (int[]) r6
            r6 = r6[r8]
            r5 = r3[r5]
            int[] r5 = (int[]) r5
            r5 = r5[r8]
            r3 = r3[r8]
            java.lang.String[] r3 = (java.lang.String[]) r3
            int[] r1 = (int[]) r1
            r1[r8] = r6
            int[] r2 = (int[]) r2
            r2[r8] = r5
            r0[r8] = r3
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            long r1 = r1.freeMemory()
            int r2 = (int) r1
            int r1 = ~r2
            r2 = -474882536(0xffffffffe3b1de18, float:-6.5621545E21)
            r2 = r2 | r1
            int r2 = ~r2
            r3 = -862446553(0xffffffffcc981c27, float:-7.9749432E7)
            r2 = r2 | r3
            int r2 = r2 * -933
            r5 = 517354090(0x1ed6326a, float:2.2678982E-20)
            int r2 = r2 + r5
            r1 = r1 | r3
            int r1 = ~r1
            r3 = 589414936(0x2321c218, float:8.7689284E-18)
            r1 = r1 | r3
            int r1 = r1 * 933
            int r1 = r1 + r2
            r2 = -852096000(0xffffffffcd360c00, float:-1.90889984E8)
            int r1 = r1 + r2
            int r1 = r1 + r4
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r8] = r1
            return
        L_0x03f2:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x03f8:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x03ff
            throw r1
        L_0x03ff:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.B():void");
    }

    private dk C() {
        dk dkVar = new dk(new C(new WeakReference(this), 6));
        int i6 = f10487X + 19;
        f10483T = i6 % 128;
        if (i6 % 2 == 0) {
            return dkVar;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0185, code lost:
        r2.f10906g = r0;
        r2.b(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0243, code lost:
        r0 = r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.Runnable D() {
        /*
            r17 = this;
            com.facetec.sdk.dr r2 = new com.facetec.sdk.dr
            r3 = r17
            r2.<init>(r3)
            byte[] r4 = f10489Z
            r5 = 27
            byte r5 = r4[r5]
            byte r5 = (byte) r5
            r6 = r5 | 158(0x9e, float:2.21E-43)
            short r6 = (short) r6
            r7 = 1334(0x536, float:1.87E-42)
            short r7 = (short) r7
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            ag(r5, r6, r7, r9)
            r5 = 0
            r6 = r9[r5]
            java.lang.String r6 = (java.lang.String) r6
            r7 = 33
            byte r7 = r4[r7]
            byte r7 = (byte) r7
            short r9 = (short) r7
            r10 = 1175(0x497, float:1.647E-42)
            r11 = r9 | 1175(0x497, float:1.647E-42)
            short r11 = (short) r11
            java.lang.Object[] r12 = new java.lang.Object[r8]
            ag(r7, r9, r11, r12)
            r7 = r12[r5]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            r9[r5] = r7     // Catch:{ all -> 0x0129 }
            r7 = 219(0xdb, float:3.07E-43)
            byte r11 = r4[r7]     // Catch:{ all -> 0x0129 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0129 }
            r12 = 194(0xc2, float:2.72E-43)
            byte r13 = r4[r12]     // Catch:{ all -> 0x0129 }
            short r13 = (short) r13     // Catch:{ all -> 0x0129 }
            short r10 = (short) r10     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r11, r13, r10, r14)     // Catch:{ all -> 0x0129 }
            r11 = r14[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0129 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0129 }
            r13 = 215(0xd7, float:3.01E-43)
            byte r13 = r4[r13]     // Catch:{ all -> 0x0129 }
            int r13 = -r13
            byte r13 = (byte) r13     // Catch:{ all -> 0x0129 }
            r14 = 28
            byte r15 = r4[r14]     // Catch:{ all -> 0x0129 }
            short r15 = (short) r15     // Catch:{ all -> 0x0129 }
            r14 = 1160(0x488, float:1.626E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r1 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r13, r15, r14, r1)     // Catch:{ all -> 0x0129 }
            r1 = r1[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0129 }
            byte r13 = r4[r7]     // Catch:{ all -> 0x0129 }
            byte r13 = (byte) r13     // Catch:{ all -> 0x0129 }
            byte r4 = r4[r12]     // Catch:{ all -> 0x0129 }
            short r4 = (short) r4     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r13, r4, r10, r14)     // Catch:{ all -> 0x0129 }
            r4 = r14[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0129 }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x0129 }
            java.lang.Class[] r13 = new java.lang.Class[r8]     // Catch:{ all -> 0x0129 }
            r13[r5] = r4     // Catch:{ all -> 0x0129 }
            java.lang.reflect.Method r1 = r11.getMethod(r1, r13)     // Catch:{ all -> 0x0129 }
            java.lang.Object r1 = r1.invoke(r6, r9)     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r1 = (java.lang.Object[]) r1     // Catch:{ all -> 0x0129 }
            int r4 = r1.length
            int[] r4 = new int[r4]
            r6 = 0
        L_0x008b:
            int r9 = r1.length
            r13 = 8
            if (r6 >= r9) goto L_0x012c
            r9 = r1[r6]
            java.lang.Object[] r15 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            r15[r5] = r9     // Catch:{ all -> 0x0129 }
            byte[] r9 = f10489Z     // Catch:{ all -> 0x0129 }
            byte r11 = r9[r7]     // Catch:{ all -> 0x0129 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0129 }
            r16 = 201(0xc9, float:2.82E-43)
            byte r0 = r9[r16]     // Catch:{ all -> 0x0129 }
            short r0 = (short) r0     // Catch:{ all -> 0x0129 }
            r14 = 1156(0x484, float:1.62E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r11, r0, r14, r12)     // Catch:{ all -> 0x0129 }
            r0 = r12[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0129 }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x0129 }
            r11 = 74
            byte r11 = (byte) r11     // Catch:{ all -> 0x0129 }
            byte r12 = r9[r13]     // Catch:{ all -> 0x0129 }
            short r12 = (short) r12     // Catch:{ all -> 0x0129 }
            r13 = 1140(0x474, float:1.597E-42)
            short r13 = (short) r13     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r7 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r11, r12, r13, r7)     // Catch:{ all -> 0x0129 }
            r7 = r7[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0129 }
            r11 = 219(0xdb, float:3.07E-43)
            byte r12 = r9[r11]     // Catch:{ all -> 0x0129 }
            byte r11 = (byte) r12     // Catch:{ all -> 0x0129 }
            r12 = 194(0xc2, float:2.72E-43)
            byte r13 = r9[r12]     // Catch:{ all -> 0x0129 }
            short r13 = (short) r13     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r11, r13, r10, r12)     // Catch:{ all -> 0x0129 }
            r11 = r12[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x0129 }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x0129 }
            java.lang.Class[] r12 = new java.lang.Class[r8]     // Catch:{ all -> 0x0129 }
            r12[r5] = r11     // Catch:{ all -> 0x0129 }
            java.lang.reflect.Method r0 = r0.getMethod(r7, r12)     // Catch:{ all -> 0x0129 }
            r7 = 0
            java.lang.Object r0 = r0.invoke(r7, r15)     // Catch:{ all -> 0x0129 }
            r7 = 219(0xdb, float:3.07E-43)
            byte r11 = r9[r7]     // Catch:{ all -> 0x0129 }
            byte r7 = (byte) r11     // Catch:{ all -> 0x0129 }
            byte r11 = r9[r16]     // Catch:{ all -> 0x0129 }
            short r11 = (short) r11     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r7, r11, r14, r12)     // Catch:{ all -> 0x0129 }
            r7 = r12[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0129 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0129 }
            int r11 = f10488Y     // Catch:{ all -> 0x0129 }
            r12 = 2
            int r11 = r11 >>> r12
            byte r11 = (byte) r11     // Catch:{ all -> 0x0129 }
            r12 = 13
            byte r9 = r9[r12]     // Catch:{ all -> 0x0129 }
            short r9 = (short) r9     // Catch:{ all -> 0x0129 }
            r12 = 1134(0x46e, float:1.589E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r13 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r11, r9, r12, r13)     // Catch:{ all -> 0x0129 }
            r9 = r13[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0129 }
            r11 = 0
            java.lang.reflect.Method r7 = r7.getMethod(r9, r11)     // Catch:{ all -> 0x0129 }
            java.lang.Object r0 = r7.invoke(r0, r11)     // Catch:{ all -> 0x0129 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x0129 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x0129 }
            r4[r6] = r0
            int r6 = r6 + r8
            r7 = 219(0xdb, float:3.07E-43)
            r12 = 194(0xc2, float:2.72E-43)
            goto L_0x008b
        L_0x0129:
            r0 = move-exception
            goto L_0x02b6
        L_0x012c:
            r0 = 0
        L_0x012d:
            int r1 = r0 + 1
            r0 = r4[r0]
            int r0 = r2.b(r0)
            r6 = 18
            r7 = 7
            r9 = 4
            r10 = 172(0xac, float:2.41E-43)
            r11 = 6
            r12 = 3
            switch(r0) {
                case -17: goto L_0x02a9;
                case -16: goto L_0x0290;
                case -15: goto L_0x0285;
                case -14: goto L_0x027a;
                case -13: goto L_0x026b;
                case -12: goto L_0x0260;
                case -11: goto L_0x0255;
                case -10: goto L_0x0246;
                case -9: goto L_0x0232;
                case -8: goto L_0x0225;
                case -7: goto L_0x021b;
                case -6: goto L_0x0214;
                case -5: goto L_0x020d;
                case -4: goto L_0x019b;
                case -3: goto L_0x018b;
                case -2: goto L_0x014a;
                case -1: goto L_0x0147;
                default: goto L_0x0140;
            }
        L_0x0140:
            r0 = 13
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            goto L_0x0243
        L_0x0147:
            r0 = 11
            goto L_0x012d
        L_0x014a:
            byte[] r0 = f10489Z     // Catch:{ all -> 0x0129 }
            r6 = 219(0xdb, float:3.07E-43)
            byte r7 = r0[r6]     // Catch:{ all -> 0x0129 }
            byte r6 = (byte) r7     // Catch:{ all -> 0x0129 }
            byte r7 = r0[r10]     // Catch:{ all -> 0x0129 }
            int r7 = -r7
            short r7 = (short) r7     // Catch:{ all -> 0x0129 }
            r9 = 1090(0x442, float:1.527E-42)
            r10 = r7 | 1090(0x442, float:1.527E-42)
            short r9 = (short) r10     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r6, r7, r9, r10)     // Catch:{ all -> 0x0129 }
            r6 = r10[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0129 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0129 }
            r7 = 1199(0x4af, float:1.68E-42)
            byte r7 = r0[r7]     // Catch:{ all -> 0x0129 }
            int r7 = r7 + r8
            byte r7 = (byte) r7     // Catch:{ all -> 0x0129 }
            byte r0 = r0[r13]     // Catch:{ all -> 0x0129 }
            short r0 = (short) r0     // Catch:{ all -> 0x0129 }
            r9 = 1090(0x442, float:1.527E-42)
            short r10 = (short) r9     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r7, r0, r10, r9)     // Catch:{ all -> 0x0129 }
            r0 = r9[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0129 }
            r14 = 0
            java.lang.reflect.Method r0 = r6.getMethod(r0, r14)     // Catch:{ all -> 0x0129 }
            java.lang.Object r0 = r0.invoke(r14, r14)     // Catch:{ all -> 0x0129 }
        L_0x0185:
            r2.f10906g = r0
            r2.b(r8)
            goto L_0x0140
        L_0x018b:
            r14 = 0
            r2.f10903d = r8
            r2.b(r12)
            r2.b(r9)
            java.lang.Object r0 = r2.f10905f
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0
            java.lang.Runnable[] r0 = r0.f10497H
            goto L_0x0185
        L_0x019b:
            r14 = 0
            r2.f10903d = r12
            r2.b(r12)
            r2.b(r9)
            java.lang.Object r0 = r2.f10905f
            r2.b(r11)
            int r6 = r2.f10900a
            r2.b(r11)
            int r9 = r2.f10900a
            r11 = 2
            java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0129 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0129 }
            r12[r8] = r9     // Catch:{ all -> 0x0129 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0129 }
            r12[r5] = r6     // Catch:{ all -> 0x0129 }
            byte[] r6 = f10489Z     // Catch:{ all -> 0x0129 }
            r9 = 219(0xdb, float:3.07E-43)
            byte r11 = r6[r9]     // Catch:{ all -> 0x0129 }
            byte r11 = (byte) r11     // Catch:{ all -> 0x0129 }
            byte r10 = r6[r10]     // Catch:{ all -> 0x0129 }
            int r10 = -r10
            short r10 = (short) r10     // Catch:{ all -> 0x0129 }
            r15 = 1090(0x442, float:1.527E-42)
            r9 = r10 | 1090(0x442, float:1.527E-42)
            short r9 = (short) r9     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r11, r10, r9, r14)     // Catch:{ all -> 0x0129 }
            r9 = r14[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0129 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x0129 }
            r10 = 66
            byte r10 = (byte) r10     // Catch:{ all -> 0x0129 }
            byte r6 = r6[r13]     // Catch:{ all -> 0x0129 }
            short r6 = (short) r6     // Catch:{ all -> 0x0129 }
            r11 = 1084(0x43c, float:1.519E-42)
            short r11 = (short) r11     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ all -> 0x0129 }
            ag(r10, r6, r11, r14)     // Catch:{ all -> 0x0129 }
            r6 = r14[r5]     // Catch:{ all -> 0x0129 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0129 }
            r10 = 2
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0129 }
            java.lang.Class r14 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0129 }
            r11[r5] = r14     // Catch:{ all -> 0x0129 }
            r11[r8] = r14     // Catch:{ all -> 0x0129 }
            java.lang.reflect.Method r6 = r9.getMethod(r6, r11)     // Catch:{ all -> 0x0129 }
            java.lang.Object r0 = r6.invoke(r0, r12)     // Catch:{ all -> 0x0129 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x0129 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x0129 }
            r2.f10903d = r0
            r2.b(r7)
            r0 = 13
            goto L_0x0243
        L_0x020d:
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r0 = 16
            goto L_0x012d
        L_0x0214:
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r0 = 26
            goto L_0x012d
        L_0x021b:
            r0 = 13
            r2.b(r0)
            java.lang.Object r0 = r2.f10905f
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            return r0
        L_0x0225:
            r0 = 13
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            int r6 = f10483T
            r2.f10903d = r6
            r2.b(r7)
            goto L_0x0243
        L_0x0232:
            r0 = 13
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r2.f10903d = r8
            r2.b(r12)
            r2.b(r11)
            int r6 = r2.f10900a
            f10487X = r6
        L_0x0243:
            r0 = r1
            goto L_0x012d
        L_0x0246:
            r0 = 13
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r2.b(r6)
            int r6 = r2.f10900a
            if (r6 != 0) goto L_0x0243
            r1 = 24
            goto L_0x0243
        L_0x0255:
            r0 = 13
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r1 = 25
            r0 = 25
            goto L_0x012d
        L_0x0260:
            r0 = 13
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r1 = 14
            r0 = 14
            goto L_0x012d
        L_0x026b:
            r0 = 13
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r2.b(r6)
            int r6 = r2.f10900a
            if (r6 != 0) goto L_0x0243
            r1 = 35
            goto L_0x0243
        L_0x027a:
            r0 = 13
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r1 = 50
            r0 = 50
            goto L_0x012d
        L_0x0285:
            r0 = 13
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r1 = 48
            r0 = 48
            goto L_0x012d
        L_0x0290:
            r0 = 13
            r1 = 28
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r2.b(r1)
            int r6 = r2.f10900a
            r7 = 36
            if (r6 == r11) goto L_0x02a6
            r9 = 44
            if (r6 == r9) goto L_0x02a5
            goto L_0x02a6
        L_0x02a5:
            r7 = 1
        L_0x02a6:
            r0 = r7
            goto L_0x012d
        L_0x02a9:
            r0 = 13
            r1 = 28
            r10 = 2
            r15 = 1090(0x442, float:1.527E-42)
            r6 = 47
            r0 = 47
            goto L_0x012d
        L_0x02b6:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x02bd
            throw r1
        L_0x02bd:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.D():java.lang.Runnable");
    }

    private static void E() {
        int a3 = gd.AnonymousClass4.a();
        int e9 = FaceTecSize.e();
        int a7 = bu.AnonymousClass1.a();
        d(FaceTecSize.e(), a3, 1687556829, e9, -1687556829, a7, new Object[0]);
    }

    private void F() {
        int d9 = po.d();
        int b9 = ec.b();
        int a3 = bu.AnonymousClass1.a();
        d(ff.AnonymousClass2.d(), d9, 1375085096, b9, -1375085093, a3, new Object[]{this});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0027, code lost:
        r0 = ((com.facetec.sdk.bf) r7.f10508n.get()).f10029l;
        r3 = com.facetec.sdk.C0497q.f12656e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0036, code lost:
        if (r3 != 1) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0038, code lost:
        r2 = f10487X + 67;
        f10483T = r2 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0041, code lost:
        if ((r2 % 2) == 0) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0043, code lost:
        com.facetec.sdk.cp.E("waypoint", 1);
        r1 = new com.facetec.sdk.Y0(r0, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004c, code lost:
        com.facetec.sdk.db.d(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0050, code lost:
        com.facetec.sdk.cp.E("waypoint", 1);
        r1 = new com.facetec.sdk.Y0(r0, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005c, code lost:
        if (r3 <= 10) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005e, code lost:
        r3 = f10483T + 81;
        f10487X = r3 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0067, code lost:
        if ((r3 % 2) != 0) goto L_0x0079;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0069, code lost:
        com.facetec.sdk.cp.E("waypoint", 5);
        r1 = new com.facetec.sdk.Y0(r0, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0073, code lost:
        com.facetec.sdk.db.d(r1);
        com.facetec.sdk.C0497q.f12655d = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0079, code lost:
        com.facetec.sdk.cp.E("waypoint", 2);
        r1 = new com.facetec.sdk.Y0(r0, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0083, code lost:
        com.facetec.sdk.C0497q.f12656e++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0088, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (com.facetec.sdk.C0497q.f12655d == false) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (com.facetec.sdk.C0497q.f12655d == false) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void G() {
        /*
            r7 = this;
            int r0 = f10487X
            int r0 = r0 + 7
            int r1 = r0 % 128
            f10483T = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 0
            if (r0 == 0) goto L_0x0015
            boolean r0 = com.facetec.sdk.C0497q.f12655d
            r3 = 50
            int r3 = r3 / r2
            if (r0 != 0) goto L_0x0027
            goto L_0x0019
        L_0x0015:
            boolean r0 = com.facetec.sdk.C0497q.f12655d
            if (r0 != 0) goto L_0x0027
        L_0x0019:
            int r0 = f10483T
            int r0 = r0 + 21
            int r2 = r0 % 128
            f10487X = r2
            int r0 = r0 % r1
            if (r0 == 0) goto L_0x0025
            return
        L_0x0025:
            r0 = 0
            throw r0
        L_0x0027:
            java.lang.ref.WeakReference<android.app.Activity> r0 = r7.f10508n
            java.lang.Object r0 = r0.get()
            com.facetec.sdk.bf r0 = (com.facetec.sdk.bf) r0
            com.facetec.sdk.n r0 = r0.f10029l
            int r3 = com.facetec.sdk.C0497q.f12656e
            java.lang.String r4 = "waypoint"
            r5 = 1
            if (r3 != r5) goto L_0x005a
            int r2 = f10487X
            int r2 = r2 + 67
            int r3 = r2 % 128
            f10483T = r3
            int r2 = r2 % r1
            if (r2 == 0) goto L_0x0050
            com.facetec.sdk.cp.E(r4, r5)
            com.facetec.sdk.Y0 r1 = new com.facetec.sdk.Y0
            r2 = 0
            r1.<init>(r0, r2)
        L_0x004c:
            com.facetec.sdk.db.d(r1)
            goto L_0x0083
        L_0x0050:
            com.facetec.sdk.cp.E(r4, r5)
            com.facetec.sdk.Y0 r1 = new com.facetec.sdk.Y0
            r2 = 0
            r1.<init>(r0, r2)
            goto L_0x004c
        L_0x005a:
            r6 = 10
            if (r3 <= r6) goto L_0x0083
            int r3 = f10483T
            int r3 = r3 + 81
            int r6 = r3 % 128
            f10487X = r6
            int r3 = r3 % r1
            if (r3 != 0) goto L_0x0079
            r1 = 5
            com.facetec.sdk.cp.E(r4, r1)
            com.facetec.sdk.Y0 r1 = new com.facetec.sdk.Y0
            r3 = 1
            r1.<init>(r0, r3)
        L_0x0073:
            com.facetec.sdk.db.d(r1)
            com.facetec.sdk.C0497q.f12655d = r2
            goto L_0x0083
        L_0x0079:
            com.facetec.sdk.cp.E(r4, r1)
            com.facetec.sdk.Y0 r1 = new com.facetec.sdk.Y0
            r3 = 1
            r1.<init>(r0, r3)
            goto L_0x0073
        L_0x0083:
            int r0 = com.facetec.sdk.C0497q.f12656e
            int r0 = r0 + r5
            com.facetec.sdk.C0497q.f12656e = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.G():void");
    }

    /* access modifiers changed from: private */
    public void H() {
        JSONObject a3 = this.f10498a.b().a();
        Object[] objArr = new Object[1];
        ai((byte) KeyEvent.keyCodeFromString(""), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 933908594, -119 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (short) (-47 - ExpandableListView.getPackedPositionGroup(0)), -330740460 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr);
        String optString = a3.optString(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        ai((byte) Drawable.resolveOpacity(0, 0), (ViewConfiguration.getTapTimeout() >> 16) - 933908590, -119 - ((Process.getThreadPriority(0) + 20) >> 6), (short) (TextUtils.indexOf("", '0', 0, 0) - 46), -330740459 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr2);
        String optString2 = a3.optString(((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        aj((int[]) null, (String) null, 126 - ExpandableListView.getPackedPositionChild(0), "", objArr3);
        String optString3 = a3.optString(((String) objArr3[0]).intern());
        Object[] objArr4 = new Object[1];
        aj((int[]) null, (String) null, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 127, "", objArr4);
        String optString4 = a3.optString(((String) objArr4[0]).intern());
        Object[] objArr5 = new Object[1];
        aj((int[]) null, (String) null, KeyEvent.normalizeMetaState(0) + 127, "", objArr5);
        String optString5 = a3.optString(((String) objArr5[0]).intern());
        Object[] objArr6 = new Object[1];
        aj((int[]) null, (String) null, 126 - TextUtils.indexOf("", '0', 0), "", objArr6);
        String optString6 = a3.optString(((String) objArr6[0]).intern());
        Object[] objArr7 = new Object[1];
        aj((int[]) null, (String) null, 127 - ((Process.getThreadPriority(0) + 20) >> 6), "", objArr7);
        String optString7 = a3.optString(((String) objArr7[0]).intern());
        Object[] objArr8 = new Object[1];
        aj((int[]) null, (String) null, 127 - ExpandableListView.getPackedPositionGroup(0), "", objArr8);
        String optString8 = a3.optString(((String) objArr8[0]).intern());
        Object[] objArr9 = new Object[1];
        ai((byte) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getTouchSlop() >> 8) - 933908587, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) - 119, (short) ((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) - 90), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 330740469, objArr9);
        String optString9 = a3.optString(((String) objArr9[0]).intern());
        Object[] objArr10 = new Object[1];
        String str = optString8;
        aj((int[]) null, (String) null, 127 - TextUtils.indexOf("", "", 0, 0), "", objArr10);
        String optString10 = a3.optString(((String) objArr10[0]).intern());
        Object[] objArr11 = new Object[1];
        aj((int[]) null, (String) null, 127 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), "", objArr11);
        String optString11 = a3.optString(((String) objArr11[0]).intern());
        Object[] objArr12 = new Object[1];
        ai((byte) TextUtils.getCapsMode("", 0, 0), -933908582 - (ViewConfiguration.getScrollDefaultDelay() >> 16), -119 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (short) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 10), AndroidCharacter.getMirror('0') - 45858, objArr12);
        String optString12 = a3.optString(((String) objArr12[0]).intern());
        Object[] objArr13 = new Object[1];
        String str2 = optString11;
        aj((int[]) null, (String) null, 127 - (ViewConfiguration.getWindowTouchSlop() >> 8), "", objArr13);
        String optString13 = a3.optString(((String) objArr13[0]).intern());
        Object[] objArr14 = new Object[1];
        ai((byte) TextUtils.getTrimmedLength(""), View.getDefaultSize(0, 0) - 933908593, View.MeasureSpec.makeMeasureSpec(0, 0) - 119, (short) (-47 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getEdgeSlop() >> 16) - 330740460, objArr14);
        cp.c(((String) objArr14[0]).intern(), optString);
        Object[] objArr15 = new Object[1];
        aj((int[]) null, (String) null, TextUtils.getOffsetBefore("", 0) + 127, "", objArr15);
        cp.c(((String) objArr15[0]).intern(), optString3);
        Object[] objArr16 = new Object[1];
        ai((byte) (ExpandableListView.getPackedPositionChild(0) + 1), -933908590 - (ViewConfiguration.getTouchSlop() >> 8), -119 - (ViewConfiguration.getEdgeSlop() >> 16), (short) (-47 - Color.green(0)), -330740460 - Process.getGidForName(""), objArr16);
        cp.c(((String) objArr16[0]).intern(), optString2);
        Object[] objArr17 = new Object[1];
        aj((int[]) null, (String) null, KeyEvent.keyCodeFromString("") + 127, "", objArr17);
        cp.c(((String) objArr17[0]).intern(), optString4);
        Object[] objArr18 = new Object[1];
        aj((int[]) null, (String) null, 127 - View.combineMeasuredStates(0, 0), "", objArr18);
        cp.c(((String) objArr18[0]).intern(), optString5);
        Object[] objArr19 = new Object[1];
        aj((int[]) null, (String) null, 127 - (KeyEvent.getMaxKeyCode() >> 16), "", objArr19);
        cp.c(((String) objArr19[0]).intern(), optString6);
        Object[] objArr20 = new Object[1];
        aj((int[]) null, (String) null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), "", objArr20);
        cp.c(((String) objArr20[0]).intern(), optString7);
        Object[] objArr21 = new Object[1];
        aj((int[]) null, (String) null, Color.rgb(0, 0, 0) + 16777343, "", objArr21);
        cp.c(((String) objArr21[0]).intern(), str);
        Object[] objArr22 = new Object[1];
        ai((byte) (ViewConfiguration.getTouchSlop() >> 8), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 933908588, -120 - ImageFormat.getBitsPerPixel(0), (short) (-90 - (ViewConfiguration.getTapTimeout() >> 16)), -330740468 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr22);
        cp.E(((String) objArr22[0]).intern(), Integer.parseInt(optString9));
        Object[] objArr23 = new Object[1];
        aj((int[]) null, (String) null, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "", objArr23);
        cp.E(((String) objArr23[0]).intern(), Integer.parseInt(optString10));
        Object[] objArr24 = new Object[1];
        aj((int[]) null, (String) null, (ViewConfiguration.getLongPressTimeout() >> 16) + 127, "", objArr24);
        cp.E(((String) objArr24[0]).intern(), Integer.parseInt(str2));
        Object[] objArr25 = new Object[1];
        ai((byte) (-1 - ExpandableListView.getPackedPositionChild(0)), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 933908583, Gravity.getAbsoluteGravity(0, 0) - 119, (short) (ExpandableListView.getPackedPositionChild(0) + 11), ((byte) KeyEvent.getModifierMetaStateMask()) - 330740465, objArr25);
        cp.E(((String) objArr25[0]).intern(), Integer.parseInt(optString12));
        Object[] objArr26 = new Object[1];
        aj((int[]) null, (String) null, 127 - Gravity.getAbsoluteGravity(0, 0), "", objArr26);
        cp.E(((String) objArr26[0]).intern(), Integer.parseInt(optString13));
        try {
            Object[] objArr27 = new Object[1];
            ai((byte) TextUtils.indexOf("", ""), -933908592 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), -119 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), (short) (Gravity.getAbsoluteGravity(0, 0) - 47), -330740460 + (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr27);
            a3.put(((String) objArr27[0]).intern(), new ArrayList().toString());
            Object[] objArr28 = new Object[1];
            aj((int[]) null, (String) null, 126 - MotionEvent.axisFromString(""), "", objArr28);
            a3.put(((String) objArr28[0]).intern(), new ArrayList().toString());
            Object[] objArr29 = new Object[1];
            aj((int[]) null, (String) null, 126 - MotionEvent.axisFromString(""), "", objArr29);
            a3.put(((String) objArr29[0]).intern(), new ArrayList().toString());
            Object[] objArr30 = new Object[1];
            aj((int[]) null, (String) null, TextUtils.getCapsMode("", 0, 0) + 127, "", objArr30);
            a3.put(((String) objArr30[0]).intern(), new ArrayList().toString());
            f10483T = (f10487X + 25) % 128;
        } catch (JSONException unused) {
        }
        Object[] objArr31 = new Object[1];
        aj((int[]) null, (String) null, 128 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), "", objArr31);
        cp.K(((String) objArr31[0]).intern(), a3.toString());
        f10487X = (f10483T + 45) % 128;
    }

    private void I() {
        int i6 = f10487X + 121;
        f10483T = i6 % 128;
        int i9 = i6 % 2;
        this.f10496F = false;
        this.f10495D.release();
        int i10 = f10483T + 85;
        f10487X = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    private synchronized void J() {
        Activity activity = this.f10508n.get();
        if (activity == null) {
            int i6 = f10483T + 31;
            f10487X = i6 % 128;
            if (i6 % 2 == 0) {
                int i9 = 89 / 0;
                return;
            }
            return;
        }
        cm cmVar = this.f10507m;
        if (cmVar == cm.PROCESSING_COMPLETE_STILL_COMPUTING) {
            int i10 = f10483T + 109;
            f10487X = i10 % 128;
            if (i10 % 2 != 0) {
                activity.runOnUiThread(new W0(this, 7));
                int i11 = f10483T + 119;
                f10487X = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
                return;
            }
            activity.runOnUiThread(new W0(this, 7));
            throw null;
        } else if (cmVar == cm.PROCESSING_COMPLETE_TIMED_OUT) {
            activity.runOnUiThread(new W0(this, 8));
        } else if (cmVar == cm.PROCESSING_COMPLETE_RETRY) {
            f10483T = (f10487X + 1) % 128;
            activity.runOnUiThread(new W0(this, 9));
        } else if (cmVar == cm.PROCESSING_COMPLETE_SUCCESS) {
            f10487X = (f10483T + 87) % 128;
            activity.runOnUiThread(new W0(this, 10));
        } else {
            activity.runOnUiThread(new W0(this, 11));
        }
    }

    private synchronized List<a> K() {
        f10487X = (f10483T + 123) % 128;
        List<a> d9 = d(this.f10504i);
        int i6 = f10483T + 73;
        f10487X = i6 % 128;
        if (i6 % 2 != 0) {
            return d9;
        }
        int i9 = 88 / 0;
        return d9;
    }

    private synchronized void L() {
        try {
            int i6 = f10487X + 115;
            f10483T = i6 % 128;
            if (i6 % 2 == 0) {
                Activity activity = this.f10508n.get();
                if (activity != null) {
                    activity.runOnUiThread(new W0(this, 12));
                    int i9 = f10487X + 83;
                    f10483T = i9 % 128;
                    if (i9 % 2 != 0) {
                        throw null;
                    }
                    return;
                }
                return;
            }
            Activity activity2 = this.f10508n.get();
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void M() {
        int d9 = po.d();
        int d10 = fm.AnonymousClass4.d();
        int d11 = fm.AnonymousClass4.d();
        d(fm.AnonymousClass4.d(), d9, 539043700, d10, -539043694, d11, new Object[]{this});
    }

    private synchronized void N() {
        try {
            int i6 = f10483T + 121;
            f10487X = i6 % 128;
            if (i6 % 2 != 0) {
                Activity activity = this.f10508n.get();
                if (activity == null) {
                    int i9 = f10483T + 125;
                    f10487X = i9 % 128;
                    if (i9 % 2 == 0) {
                        throw null;
                    }
                    return;
                }
                activity.runOnUiThread(new W0(this, 0));
                return;
            }
            Activity activity2 = this.f10508n.get();
            throw null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void O() {
        for (a d9 : K()) {
            f10483T = (f10487X + 91) % 128;
            d9.d();
            f10487X = (f10483T + 107) % 128;
        }
    }

    private synchronized List<d> P() {
        int i6 = f10487X + 67;
        f10483T = i6 % 128;
        if (i6 % 2 == 0) {
        } else {
            d(this.f10503h);
            throw null;
        }
        return d(this.f10503h);
    }

    private synchronized void Q() {
        f10483T = (f10487X + 111) % 128;
        for (a b9 : K()) {
            f10483T = (f10487X + 9) % 128;
            b9.b();
        }
    }

    private synchronized void R() {
        try {
            int i6 = f10483T + 91;
            f10487X = i6 % 128;
            if (i6 % 2 != 0) {
                Iterator<a> it = K().iterator();
                while (it.hasNext()) {
                    int i9 = f10483T + 117;
                    f10487X = i9 % 128;
                    if (i9 % 2 == 0) {
                        it.next().a();
                        int i10 = 24 / 0;
                    } else {
                        it.next().a();
                    }
                }
            } else {
                K().iterator();
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized List<b> S() {
        List<b> d9;
        f10487X = (f10483T + 45) % 128;
        d9 = d(this.f10502g);
        f10483T = (f10487X + 31) % 128;
        return d9;
    }

    private synchronized void T() {
        try {
            f10487X = (f10483T + 85) % 128;
            Iterator<b> it = S().iterator();
            while (it.hasNext()) {
                int i6 = f10487X + 1;
                f10483T = i6 % 128;
                if (i6 % 2 == 0) {
                    it.next().onIDScanProgress(this.f10505k, this.f10511q);
                } else {
                    it.next().onIDScanProgress(this.f10505k, this.f10511q);
                    throw null;
                }
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    private synchronized void U() {
        try {
            Iterator<a> it = K().iterator();
            while (it.hasNext()) {
                int i6 = f10483T + 53;
                f10487X = i6 % 128;
                if (i6 % 2 == 0) {
                    it.next().e();
                    int i9 = 74 / 0;
                } else {
                    it.next().e();
                }
            }
            f10483T = (f10487X + 91) % 128;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    private synchronized void V() {
        try {
            for (a a3 : K()) {
                a3.a(this.f10507m, this.f10506l);
                f10487X = (f10483T + 69) % 128;
            }
            int i6 = f10483T + 71;
            f10487X = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W() {
        int i6 = f10483T + 47;
        f10487X = i6 % 128;
        int i9 = i6 % 2;
        V();
        if (i9 == 0) {
            throw null;
        }
    }

    private synchronized void X() {
        Iterator<d> it;
        try {
            int i6 = f10483T + 47;
            f10487X = i6 % 128;
            if (i6 % 2 == 0) {
                it = P().iterator();
                int i9 = 40 / 0;
            } else {
                it = P().iterator();
            }
            while (it.hasNext()) {
                f10483T = (f10487X + 13) % 128;
                it.next().onPreSessionProgress(this.f10513s, this.f10514t, this.f10512r, this.f10510p);
                f10483T = (f10487X + 31) % 128;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y() {
        f10483T = (f10487X + 59) % 128;
        U();
        int i6 = f10487X + 1;
        f10483T = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z() {
        int i6 = f10483T + 27;
        f10487X = i6 % 128;
        int i9 = i6 % 2;
        R();
        if (i9 == 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aa() {
        f10487X = (f10483T + 123) % 128;
        O();
        f10483T = (f10487X + 121) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ab() {
        int i6 = f10487X + 99;
        f10483T = i6 % 128;
        int i9 = i6 % 2;
        Q();
        if (i9 != 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ac() {
        f10487X = (f10483T + 85) % 128;
        X();
        int i6 = f10483T + 25;
        f10487X = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void ad(byte r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 2
            int r6 = 99 - r6
            int r8 = r8 * 2
            int r0 = 1 - r8
            int r7 = r7 + 4
            byte[] r1 = $$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L_0x0017
            r3 = r1
            r4 = 0
            r1 = r7
            goto L_0x0030
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r6
            int r7 = r7 + 1
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L_0x0029
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L_0x0029:
            byte r3 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r1
            r1 = r5
        L_0x0030:
            int r6 = r6 + r7
            r7 = r1
            r1 = r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.ad(byte, int, byte, java.lang.Object[]):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ae() {
        f10483T = (f10487X + 9) % 128;
        T();
        int i6 = f10487X + 13;
        f10483T = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v30, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v31, resolved type: java.lang.String} */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00c0, code lost:
        r0 = r1[r5];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r1 = new java.lang.Object[2];
        r1[1] = java.lang.Integer.valueOf(r2);
        r1[0] = java.lang.Integer.valueOf(r0);
        r0 = com.facetec.sdk.jf.c(1156791717);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00d6, code lost:
        if (r0 != null) goto L_0x0107;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00d8, code lost:
        r8 = android.graphics.Color.argb(0, 0, 0, 0) + 48;
        r2 = java.lang.Integer.TYPE;
        r0 = com.facetec.sdk.jf.c((android.view.ViewConfiguration.getDoubleTapTimeout() >> 16) + 24, (char) (1 - (android.os.SystemClock.currentThreadTimeMillis() > -1 ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1))), r8, -1805092469, false, "s", new java.lang.Class[]{r2, r2});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0114, code lost:
        r3[r5] = ((java.lang.Character) ((java.lang.reflect.Method) r0).invoke((java.lang.Object) null, r1)).charValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0116, code lost:
        throw null;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void af(boolean r25, java.lang.String r26, int[] r27, java.lang.Object[] r28) {
        /*
            r0 = r26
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
            r5 = r27[r2]
            r6 = r27[r3]
            r7 = r27[r1]
            r8 = 3
            r8 = r27[r8]
            char[] r9 = f10484U
            r10 = -1
            java.lang.String r11 = ""
            if (r9 == 0) goto L_0x0099
            int r13 = r9.length
            char[] r14 = new char[r13]
            r15 = 0
        L_0x0028:
            if (r15 >= r13) goto L_0x0097
            char r16 = r9[r15]
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)     // Catch:{ all -> 0x0078 }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ all -> 0x0078 }
            r1[r2] = r16     // Catch:{ all -> 0x0078 }
            r16 = 127723732(0x79ce8d4, float:2.3609115E-34)
            java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x0078 }
            if (r16 != 0) goto L_0x007b
            int r16 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0078 }
            int r16 = r16 >> 8
            int r17 = 31 - r16
            int r12 = android.os.Process.getGidForName(r11)     // Catch:{ all -> 0x0078 }
            int r12 = r12 + 16305
            char r12 = (char) r12     // Catch:{ all -> 0x0078 }
            int r3 = android.graphics.Color.green(r2)     // Catch:{ all -> 0x0078 }
            int r3 = 1100 - r3
            byte r2 = (byte) r10     // Catch:{ all -> 0x0078 }
            r24 = r9
            r10 = 1
            int r9 = r2 + 1
            byte r9 = (byte) r9     // Catch:{ all -> 0x0078 }
            int r10 = r9 + 5
            byte r10 = (byte) r10     // Catch:{ all -> 0x0078 }
            java.lang.String r22 = $$e(r2, r9, r10)     // Catch:{ all -> 0x0078 }
            r2 = 1
            java.lang.Class[] r9 = new java.lang.Class[r2]     // Catch:{ all -> 0x0078 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0078 }
            r10 = 0
            r9[r10] = r2     // Catch:{ all -> 0x0078 }
            r20 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
            r21 = 0
            r18 = r12
            r19 = r3
            r23 = r9
            java.lang.Object r16 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0078 }
            goto L_0x007d
        L_0x0078:
            r0 = move-exception
            goto L_0x022a
        L_0x007b:
            r24 = r9
        L_0x007d:
            r2 = r16
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0078 }
            r3 = 0
            java.lang.Object r1 = r2.invoke(r3, r1)     // Catch:{ all -> 0x0078 }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x0078 }
            char r1 = r1.charValue()     // Catch:{ all -> 0x0078 }
            r14[r15] = r1
            r1 = 1
            int r15 = r15 + r1
            r9 = r24
            r1 = 2
            r2 = 0
            r3 = 1
            r10 = -1
            goto L_0x0028
        L_0x0097:
            r9 = r14
            goto L_0x009b
        L_0x0099:
            r24 = r9
        L_0x009b:
            char[] r1 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r9, r5, r1, r2, r6)
            if (r0 == 0) goto L_0x0233
            char[] r3 = new char[r6]
            r4.f11799a = r2
            r2 = 0
        L_0x00a8:
            int r5 = r4.f11799a
            if (r5 >= r6) goto L_0x0232
            byte r9 = r0[r5]
            r10 = 1
            if (r9 != r10) goto L_0x016c
            int r9 = $10
            int r9 = r9 + 27
            int r10 = r9 % 128
            $11 = r10
            r10 = 2
            int r9 = r9 % r10
            r12 = 1156791717(0x44f33da5, float:1945.9264)
            if (r9 != 0) goto L_0x0117
            char r0 = r1[r5]
            java.lang.Object[] r1 = new java.lang.Object[r10]     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0078 }
            r4 = 1
            r1[r4] = r2     // Catch:{ all -> 0x0078 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x0078 }
            r2 = 0
            r1[r2] = r0     // Catch:{ all -> 0x0078 }
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x0078 }
            if (r0 != 0) goto L_0x0107
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0078 }
            int r0 = r0 >> 16
            int r6 = r0 + 24
            long r7 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0078 }
            r9 = -1
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r2 = 1
            int r0 = 1 - r0
            char r7 = (char) r0     // Catch:{ all -> 0x0078 }
            r0 = 0
            int r2 = android.graphics.Color.argb(r0, r0, r0, r0)     // Catch:{ all -> 0x0078 }
            int r8 = r2 + 48
            java.lang.String r11 = "s"
            r2 = 2
            java.lang.Class[] r12 = new java.lang.Class[r2]     // Catch:{ all -> 0x0078 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0078 }
            r12[r0] = r2     // Catch:{ all -> 0x0078 }
            r0 = 1
            r12[r0] = r2     // Catch:{ all -> 0x0078 }
            r9 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
            r10 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0078 }
        L_0x0107:
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x0078 }
            r2 = 0
            java.lang.Object r0 = r0.invoke(r2, r1)     // Catch:{ all -> 0x0078 }
            java.lang.Character r0 = (java.lang.Character) r0     // Catch:{ all -> 0x0078 }
            char r0 = r0.charValue()     // Catch:{ all -> 0x0078 }
            r3[r5] = r0
            throw r2
        L_0x0117:
            char r9 = r1[r5]
            r10 = 2
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0078 }
            r10 = 1
            r13[r10] = r2     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0078 }
            r9 = 0
            r13[r9] = r2     // Catch:{ all -> 0x0078 }
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r12)     // Catch:{ all -> 0x0078 }
            if (r2 != 0) goto L_0x015c
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0078 }
            int r2 = r2 >> 8
            int r17 = r2 + 24
            int r2 = android.view.View.resolveSize(r9, r9)     // Catch:{ all -> 0x0078 }
            char r2 = (char) r2     // Catch:{ all -> 0x0078 }
            int r10 = android.text.TextUtils.getCapsMode(r11, r9, r9)     // Catch:{ all -> 0x0078 }
            int r19 = 48 - r10
            java.lang.String r22 = "s"
            r10 = 2
            java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x0078 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0078 }
            r12[r9] = r10     // Catch:{ all -> 0x0078 }
            r9 = 1
            r12[r9] = r10     // Catch:{ all -> 0x0078 }
            r20 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
            r21 = 0
            r18 = r2
            r23 = r12
            java.lang.Object r2 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0078 }
        L_0x015c:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0078 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r13)     // Catch:{ all -> 0x0078 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0078 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0078 }
            r3[r5] = r2
            goto L_0x01d1
        L_0x016c:
            char r9 = r1[r5]
            r10 = 2
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0078 }
            r10 = 1
            r12[r10] = r2     // Catch:{ all -> 0x0078 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0078 }
            r9 = 0
            r12[r9] = r2     // Catch:{ all -> 0x0078 }
            r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0078 }
            if (r2 != 0) goto L_0x01ba
            int r2 = android.graphics.Color.rgb(r9, r9, r9)     // Catch:{ all -> 0x0078 }
            r9 = -16777192(0xffffffffff000018, float:-1.7014167E38)
            int r17 = r9 - r2
            int r2 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0078 }
            int r2 = r2 >> 8
            char r2 = (char) r2     // Catch:{ all -> 0x0078 }
            int r9 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0078 }
            int r9 = r9 >> 16
            int r19 = r9 + 48
            java.lang.String r22 = "q"
            r9 = 2
            java.lang.Class[] r10 = new java.lang.Class[r9]     // Catch:{ all -> 0x0078 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0078 }
            r13 = 0
            r10[r13] = r9     // Catch:{ all -> 0x0078 }
            r13 = 1
            r10[r13] = r9     // Catch:{ all -> 0x0078 }
            r20 = 196969229(0xbbd830d, float:7.2997335E-32)
            r21 = 0
            r18 = r2
            r23 = r10
            java.lang.Object r2 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0078 }
        L_0x01ba:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0078 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r12)     // Catch:{ all -> 0x0078 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0078 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0078 }
            r3[r5] = r2
            int r2 = $11
            int r2 = r2 + 117
            int r2 = r2 % 128
            $10 = r2
        L_0x01d1:
            int r2 = r4.f11799a
            char r2 = r3[r2]
            r5 = 2
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0078 }
            r5 = 1
            r9[r5] = r4     // Catch:{ all -> 0x0078 }
            r5 = 0
            r9[r5] = r4     // Catch:{ all -> 0x0078 }
            r10 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0078 }
            if (r10 != 0) goto L_0x0222
            int r10 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0078 }
            int r10 = r10 >> 16
            int r17 = 24 - r10
            int r10 = android.view.KeyEvent.getDeadChar(r5, r5)     // Catch:{ all -> 0x0078 }
            char r5 = (char) r10     // Catch:{ all -> 0x0078 }
            long r12 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x0078 }
            r14 = 0
            int r10 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r10 = r10 + 616
            r12 = -1
            byte r13 = (byte) r12     // Catch:{ all -> 0x0078 }
            r14 = 1
            int r15 = r13 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x0078 }
            byte r12 = (byte) r15     // Catch:{ all -> 0x0078 }
            java.lang.String r22 = $$e(r13, r15, r12)     // Catch:{ all -> 0x0078 }
            r12 = 2
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0078 }
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            r15 = 0
            r13[r15] = r12     // Catch:{ all -> 0x0078 }
            r13[r14] = r12     // Catch:{ all -> 0x0078 }
            r20 = 1187926963(0x46ce53b3, float:26409.85)
            r21 = 0
            r18 = r5
            r19 = r10
            r23 = r13
            java.lang.Object r10 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0078 }
        L_0x0222:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0078 }
            r5 = 0
            r10.invoke(r5, r9)     // Catch:{ all -> 0x0078 }
            goto L_0x00a8
        L_0x022a:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0231
            throw r1
        L_0x0231:
            throw r0
        L_0x0232:
            r1 = r3
        L_0x0233:
            if (r8 <= 0) goto L_0x024b
            char[] r0 = new char[r6]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r6)
            int r3 = r6 - r8
            java.lang.System.arraycopy(r0, r2, r1, r3, r8)
            java.lang.System.arraycopy(r0, r8, r1, r2, r3)
            int r0 = $10
            int r0 = r0 + 95
            int r0 = r0 % 128
            $11 = r0
        L_0x024b:
            if (r25 == 0) goto L_0x0261
            char[] r0 = new char[r6]
            r2 = 0
        L_0x0250:
            r4.f11799a = r2
            int r2 = r4.f11799a
            if (r2 >= r6) goto L_0x0260
            int r3 = r6 - r2
            r5 = 1
            int r3 = r3 - r5
            char r3 = r1[r3]
            r0[r2] = r3
            int r2 = r2 + r5
            goto L_0x0250
        L_0x0260:
            r1 = r0
        L_0x0261:
            if (r7 <= 0) goto L_0x0276
            r0 = 0
        L_0x0264:
            r4.f11799a = r0
            int r0 = r4.f11799a
            if (r0 >= r6) goto L_0x0276
            char r2 = r1[r0]
            r3 = 2
            r5 = r27[r3]
            int r2 = r2 - r5
            char r2 = (char) r2
            r1[r0] = r2
            r2 = 1
            int r0 = r0 + r2
            goto L_0x0264
        L_0x0276:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r28[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.af(boolean, java.lang.String, int[], java.lang.Object[]):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void ag(byte r4, int r5, short r6, java.lang.Object[] r7) {
        /*
            byte[] r0 = f10489Z
            int r1 = r5 + 1
            int r4 = r4 + 44
            int r6 = 1337 - r6
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L_0x000f
            r3 = r5
            goto L_0x0023
        L_0x000f:
            int r2 = r2 + 1
            byte r3 = (byte) r4
            r1[r2] = r3
            int r6 = r6 + 1
            if (r2 != r5) goto L_0x0021
            java.lang.String r4 = new java.lang.String
            r5 = 0
            r4.<init>(r1, r5)
            r7[r5] = r4
            return
        L_0x0021:
            byte r3 = r0[r6]
        L_0x0023:
            int r3 = -r3
            int r4 = r4 + r3
            goto L_0x000f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.ag(byte, int, short, java.lang.Object[]):void");
    }

    /* JADX WARNING: type inference failed for: r34v0, types: [java.lang.String] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void ah(int r30, java.lang.String r31, char r32, java.lang.String r33, java.lang.String r34, java.lang.Object[] r35) {
        /*
            r1 = 2
            r2 = 0
            r3 = 1
            if (r34 == 0) goto L_0x001a
            int r4 = $10
            int r4 = r4 + 91
            int r4 = r4 % 128
            $11 = r4
            char[] r4 = r34.toCharArray()
            int r5 = $10
            int r5 = r5 + 11
            int r5 = r5 % 128
            $11 = r5
            goto L_0x001c
        L_0x001a:
            r4 = r34
        L_0x001c:
            char[] r4 = (char[]) r4
            if (r33 == 0) goto L_0x002c
            int r5 = $10
            int r5 = r5 + r3
            int r5 = r5 % 128
            $11 = r5
            char[] r5 = r33.toCharArray()
            goto L_0x002e
        L_0x002c:
            r5 = r33
        L_0x002e:
            char[] r5 = (char[]) r5
            if (r31 == 0) goto L_0x003f
            int r6 = $10
            int r6 = r6 + 5
            int r6 = r6 % 128
            $11 = r6
            char[] r6 = r31.toCharArray()
            goto L_0x0041
        L_0x003f:
            r6 = r31
        L_0x0041:
            char[] r6 = (char[]) r6
            com.facetec.sdk.he r7 = new com.facetec.sdk.he
            r7.<init>()
            int r8 = r5.length
            char[] r9 = new char[r8]
            int r10 = r6.length
            char[] r11 = new char[r10]
            java.lang.System.arraycopy(r5, r2, r9, r2, r8)
            java.lang.System.arraycopy(r6, r2, r11, r2, r10)
            char r5 = r9[r2]
            r5 = r5 ^ r32
            char r5 = (char) r5
            r9[r2] = r5
            char r5 = r11[r1]
            r6 = r30
            char r6 = (char) r6
            int r5 = r5 + r6
            char r5 = (char) r5
            r11[r1] = r5
            int r5 = r4.length
            char[] r6 = new char[r5]
            r7.f11801c = r2
        L_0x0069:
            int r8 = r7.f11801c
            if (r8 >= r5) goto L_0x022c
            java.lang.Object[] r8 = new java.lang.Object[r3]     // Catch:{ all -> 0x00ae }
            r8[r2] = r7     // Catch:{ all -> 0x00ae }
            r10 = 1595978595(0x5f20b363, float:1.1579708E19)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x00ae }
            java.lang.String r12 = ""
            java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
            r14 = 0
            if (r10 != 0) goto L_0x00b1
            int r10 = android.text.TextUtils.getOffsetAfter(r12, r2)     // Catch:{ all -> 0x00ae }
            int r16 = r10 + 24
            int r10 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x00ae }
            int r10 = r10 >> 16
            r17 = 36130(0x8d22, float:5.0629E-41)
            int r10 = r10 + r17
            char r10 = (char) r10     // Catch:{ all -> 0x00ae }
            long r17 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x00ae }
            int r19 = (r17 > r14 ? 1 : (r17 == r14 ? 0 : -1))
            int r18 = 121 - r19
            java.lang.String r21 = "N"
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch:{ all -> 0x00ae }
            r1[r2] = r13     // Catch:{ all -> 0x00ae }
            r19 = -1883506867(0xffffffff8fbbf74d, float:-1.853488E-29)
            r20 = 0
            r17 = r10
            r22 = r1
            java.lang.Object r10 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x00ae }
            goto L_0x00b1
        L_0x00ae:
            r0 = move-exception
            goto L_0x0224
        L_0x00b1:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x00ae }
            r1 = 0
            java.lang.Object r8 = r10.invoke(r1, r8)     // Catch:{ all -> 0x00ae }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x00ae }
            int r8 = r8.intValue()     // Catch:{ all -> 0x00ae }
            java.lang.Object[] r10 = new java.lang.Object[r3]     // Catch:{ all -> 0x00ae }
            r10[r2] = r7     // Catch:{ all -> 0x00ae }
            r16 = 2112844323(0x7def7223, float:3.9784765E37)
            java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x00ae }
            r0 = -1
            if (r16 != 0) goto L_0x0102
            int r16 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x00ae }
            int r16 = r16 >> 8
            int r23 = 24 - r16
            long r18 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00ae }
            int r16 = (r18 > r14 ? 1 : (r18 == r14 ? 0 : -1))
            int r1 = 1 - r16
            char r1 = (char) r1     // Catch:{ all -> 0x00ae }
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r14)     // Catch:{ all -> 0x00ae }
            int r2 = r2 + 523
            byte r14 = (byte) r0     // Catch:{ all -> 0x00ae }
            int r15 = r14 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x00ae }
            r0 = r15 | 42
            byte r0 = (byte) r0     // Catch:{ all -> 0x00ae }
            java.lang.String r28 = $$e(r14, r15, r0)     // Catch:{ all -> 0x00ae }
            java.lang.Class[] r0 = new java.lang.Class[r3]     // Catch:{ all -> 0x00ae }
            r14 = 0
            r0[r14] = r13     // Catch:{ all -> 0x00ae }
            r26 = -1384892915(0xffffffffad74360d, float:-1.3881796E-11)
            r27 = 0
            r24 = r1
            r25 = r2
            r29 = r0
            java.lang.Object r16 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ all -> 0x00ae }
        L_0x0102:
            r0 = r16
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x00ae }
            r1 = 0
            java.lang.Object r0 = r0.invoke(r1, r10)     // Catch:{ all -> 0x00ae }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x00ae }
            int r0 = r0.intValue()     // Catch:{ all -> 0x00ae }
            int r1 = r7.f11801c
            int r1 = r1 % 4
            char r1 = r9[r1]
            int r1 = r1 * 32718
            char r2 = r11[r8]
            r10 = 3
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch:{ all -> 0x00ae }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x00ae }
            r10 = 2
            r14[r10] = r2     // Catch:{ all -> 0x00ae }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00ae }
            r14[r3] = r1     // Catch:{ all -> 0x00ae }
            r1 = 0
            r14[r1] = r7     // Catch:{ all -> 0x00ae }
            r2 = 377803504(0x1684d2f0, float:2.145887E-25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x00ae }
            if (r2 != 0) goto L_0x017c
            int r2 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x00ae }
            int r2 = r2 >> 16
            int r23 = 24 - r2
            int r2 = android.os.Process.getThreadPriority(r1)     // Catch:{ all -> 0x00ae }
            int r2 = r2 + 20
            int r2 = r2 >> 6
            r10 = 65173(0xfe95, float:9.1327E-41)
            int r10 = r10 - r2
            char r2 = (char) r10     // Catch:{ all -> 0x00ae }
            int r10 = android.graphics.Color.alpha(r1)     // Catch:{ all -> 0x00ae }
            int r1 = r10 + 713
            r10 = -1
            byte r15 = (byte) r10     // Catch:{ all -> 0x00ae }
            int r10 = r15 + 1
            byte r10 = (byte) r10     // Catch:{ all -> 0x00ae }
            r3 = r10 | 36
            byte r3 = (byte) r3     // Catch:{ all -> 0x00ae }
            java.lang.String r28 = $$e(r15, r10, r3)     // Catch:{ all -> 0x00ae }
            r3 = 3
            java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch:{ all -> 0x00ae }
            r15 = 0
            r10[r15] = r13     // Catch:{ all -> 0x00ae }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00ae }
            r15 = 1
            r10[r15] = r13     // Catch:{ all -> 0x00ae }
            r15 = 2
            r10[r15] = r13     // Catch:{ all -> 0x00ae }
            r26 = -971008290(0xffffffffc61f96de, float:-10213.717)
            r27 = 0
            r24 = r2
            r25 = r1
            r29 = r10
            java.lang.Object r2 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ all -> 0x00ae }
            goto L_0x017d
        L_0x017c:
            r3 = 3
        L_0x017d:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x00ae }
            r1 = 0
            r2.invoke(r1, r14)     // Catch:{ all -> 0x00ae }
            char r1 = r9[r0]
            int r1 = r1 * 32718
            char r2 = r11[r8]
            r8 = 2
            java.lang.Object[] r10 = new java.lang.Object[r8]     // Catch:{ all -> 0x00ae }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x00ae }
            r8 = 1
            r10[r8] = r2     // Catch:{ all -> 0x00ae }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x00ae }
            r2 = 0
            r10[r2] = r1     // Catch:{ all -> 0x00ae }
            r1 = 860370357(0x334835b5, float:4.6614975E-8)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00ae }
            if (r1 != 0) goto L_0x01e5
            r1 = 48
            int r1 = android.text.TextUtils.indexOf(r12, r1)     // Catch:{ all -> 0x00ae }
            int r23 = r1 + 25
            int r1 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x00ae }
            int r1 = r1 >> 8
            char r1 = (char) r1     // Catch:{ all -> 0x00ae }
            r2 = 0
            long r12 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)     // Catch:{ all -> 0x00ae }
            r14 = 0
            int r2 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r2 = 616 - r2
            r8 = -1
            byte r8 = (byte) r8     // Catch:{ all -> 0x00ae }
            r12 = 1
            int r13 = r8 + 1
            byte r12 = (byte) r13     // Catch:{ all -> 0x00ae }
            r13 = r12 | 40
            byte r13 = (byte) r13     // Catch:{ all -> 0x00ae }
            java.lang.String r28 = $$e(r8, r12, r13)     // Catch:{ all -> 0x00ae }
            r8 = 2
            java.lang.Class[] r12 = new java.lang.Class[r8]     // Catch:{ all -> 0x00ae }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00ae }
            r14 = 0
            r12[r14] = r13     // Catch:{ all -> 0x00ae }
            r14 = 1
            r12[r14] = r13     // Catch:{ all -> 0x00ae }
            r26 = -472682085(0xffffffffe3d3719b, float:-7.800898E21)
            r27 = 0
            r24 = r1
            r25 = r2
            r29 = r12
            java.lang.Object r1 = com.facetec.sdk.jf.c(r23, r24, r25, r26, r27, r28, r29)     // Catch:{ all -> 0x00ae }
            goto L_0x01e6
        L_0x01e5:
            r8 = 2
        L_0x01e6:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x00ae }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r10)     // Catch:{ all -> 0x00ae }
            java.lang.Character r1 = (java.lang.Character) r1     // Catch:{ all -> 0x00ae }
            char r1 = r1.charValue()     // Catch:{ all -> 0x00ae }
            r11[r0] = r1
            char r1 = r7.f11800b
            r9[r0] = r1
            int r0 = r7.f11801c
            char r2 = r4[r0]
            r1 = r1 ^ r2
            long r1 = (long) r1
            long r12 = f10482S
            r14 = -2903899044647999177(0xd7b347345428e937, double:-2.967177653669072E114)
            long r12 = r12 ^ r14
            long r1 = r1 ^ r12
            int r10 = f10480P
            long r12 = (long) r10
            long r12 = r12 ^ r14
            int r10 = (int) r12
            long r12 = (long) r10
            long r1 = r1 ^ r12
            char r10 = Q
            long r12 = (long) r10
            long r12 = r12 ^ r14
            int r10 = (int) r12
            char r10 = (char) r10
            long r12 = (long) r10
            long r1 = r1 ^ r12
            int r2 = (int) r1
            char r1 = (char) r2
            r6[r0] = r1
            r1 = 1
            int r0 = r0 + r1
            r7.f11801c = r0
            r1 = 2
            r2 = 0
            r3 = 1
            goto L_0x0069
        L_0x0224:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x022b
            throw r1
        L_0x022b:
            throw r0
        L_0x022c:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r6)
            r1 = 0
            r35[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.ah(int, java.lang.String, char, java.lang.String, java.lang.String, java.lang.Object[]):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0089, code lost:
        if (r8 != null) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008e, code lost:
        if (r8 != null) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x01b0, code lost:
        if (r9 != false) goto L_0x01c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x01c2, code lost:
        if (r9 != false) goto L_0x01c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01c6, code lost:
        r1 = 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void ai(byte r26, int r27, int r28, short r29, int r30, java.lang.Object[] r31) {
        /*
            r2 = 2
            r3 = 0
            r4 = 1
            com.facetec.sdk.hh r5 = new com.facetec.sdk.hh
            r5.<init>()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r7 = f10472G
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x005f }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x005f }
            r8[r4] = r7     // Catch:{ all -> 0x005f }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r28)     // Catch:{ all -> 0x005f }
            r8[r3] = r7     // Catch:{ all -> 0x005f }
            r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x005f }
            java.lang.String r10 = ""
            r11 = -1
            if (r9 != 0) goto L_0x0062
            int r9 = android.text.TextUtils.indexOf(r10, r10)     // Catch:{ all -> 0x005f }
            int r12 = r9 + 24
            int r9 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x005f }
            int r9 = r9 >> 8
            r13 = 61914(0xf1da, float:8.676E-41)
            int r13 = r13 - r9
            char r13 = (char) r13     // Catch:{ all -> 0x005f }
            int r9 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x005f }
            int r14 = r9 + 411
            byte r9 = (byte) r11     // Catch:{ all -> 0x005f }
            int r15 = r9 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x005f }
            r0 = r15 | 44
            byte r0 = (byte) r0     // Catch:{ all -> 0x005f }
            java.lang.String r17 = $$e(r9, r15, r0)     // Catch:{ all -> 0x005f }
            java.lang.Class[] r0 = new java.lang.Class[r2]     // Catch:{ all -> 0x005f }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005f }
            r0[r3] = r9     // Catch:{ all -> 0x005f }
            r0[r4] = r9     // Catch:{ all -> 0x005f }
            r15 = 1172566895(0x45e3f36f, float:7294.429)
            r16 = 0
            r18 = r0
            java.lang.Object r9 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x005f }
            goto L_0x0062
        L_0x005f:
            r0 = move-exception
            goto L_0x02bb
        L_0x0062:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x005f }
            r0 = 0
            java.lang.Object r8 = r9.invoke(r0, r8)     // Catch:{ all -> 0x005f }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x005f }
            int r8 = r8.intValue()     // Catch:{ all -> 0x005f }
            if (r8 != r11) goto L_0x0073
            r9 = 1
            goto L_0x0074
        L_0x0073:
            r9 = 0
        L_0x0074:
            if (r9 == 0) goto L_0x0193
            int r8 = $11
            int r8 = r8 + 63
            int r15 = r8 % 128
            $10 = r15
            int r8 = r8 % r2
            r16 = 0
            if (r8 == 0) goto L_0x008c
            byte[] r8 = f10476L
            r18 = 59
            int r18 = r18 / 0
            if (r8 == 0) goto L_0x00fc
            goto L_0x0090
        L_0x008c:
            byte[] r8 = f10476L
            if (r8 == 0) goto L_0x00fc
        L_0x0090:
            int r1 = r8.length
            byte[] r13 = new byte[r1]
            int r15 = r15 + 71
            int r15 = r15 % 128
            $11 = r15
            r14 = 0
        L_0x009a:
            if (r14 >= r1) goto L_0x00fb
            byte r15 = r8[r14]
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch:{ all -> 0x005f }
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x005f }
            r12[r3] = r15     // Catch:{ all -> 0x005f }
            r15 = 977406282(0x3a42094a, float:7.401897E-4)
            java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x005f }
            if (r15 != 0) goto L_0x00e4
            int r15 = android.widget.ExpandableListView.getPackedPositionChild(r16)     // Catch:{ all -> 0x005f }
            int r19 = r15 + 24
            int r15 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x005f }
            int r15 = r15 + 19788
            char r15 = (char) r15     // Catch:{ all -> 0x005f }
            int r20 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x005f }
            int r7 = r20 >> 16
            int r7 = 808 - r7
            byte r2 = (byte) r11     // Catch:{ all -> 0x005f }
            int r11 = r2 + 1
            byte r11 = (byte) r11     // Catch:{ all -> 0x005f }
            r0 = r11 | 43
            byte r0 = (byte) r0     // Catch:{ all -> 0x005f }
            java.lang.String r24 = $$e(r2, r11, r0)     // Catch:{ all -> 0x005f }
            java.lang.Class[] r0 = new java.lang.Class[r4]     // Catch:{ all -> 0x005f }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005f }
            r0[r3] = r2     // Catch:{ all -> 0x005f }
            r22 = -354857628(0xffffffffead94d64, float:-1.31351185E26)
            r23 = 0
            r20 = r15
            r21 = r7
            r25 = r0
            java.lang.Object r15 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005f }
        L_0x00e4:
            java.lang.reflect.Method r15 = (java.lang.reflect.Method) r15     // Catch:{ all -> 0x005f }
            r0 = 0
            java.lang.Object r2 = r15.invoke(r0, r12)     // Catch:{ all -> 0x005f }
            java.lang.Byte r2 = (java.lang.Byte) r2     // Catch:{ all -> 0x005f }
            byte r0 = r2.byteValue()     // Catch:{ all -> 0x005f }
            r13[r14] = r0
            int r14 = r14 + r4
            r0 = 0
            r2 = 2
            r7 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
            r11 = -1
            goto L_0x009a
        L_0x00fb:
            r8 = r13
        L_0x00fc:
            if (r8 == 0) goto L_0x0178
            byte[] r0 = f10476L
            int r1 = f10471E
            r2 = 2
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x005f }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x005f }
            r7[r4] = r1     // Catch:{ all -> 0x005f }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r27)     // Catch:{ all -> 0x005f }
            r7[r3] = r1     // Catch:{ all -> 0x005f }
            r1 = -1787250879(0xffffffff9578b741, float:-5.0227763E-26)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x005f }
            if (r1 != 0) goto L_0x0158
            r2 = 48
            int r1 = android.text.TextUtils.indexOf(r10, r2, r3, r3)     // Catch:{ all -> 0x005f }
            int r19 = 23 - r1
            long r1 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x005f }
            r8 = 61913(0xf1d9, float:8.6759E-41)
            int r10 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            int r10 = r10 + r8
            char r1 = (char) r10     // Catch:{ all -> 0x005f }
            int r2 = android.graphics.Color.rgb(r3, r3, r3)     // Catch:{ all -> 0x005f }
            r8 = 16777627(0x100019b, float:2.351104E-38)
            int r21 = r2 + r8
            r2 = -1
            byte r8 = (byte) r2     // Catch:{ all -> 0x005f }
            int r2 = r8 + 1
            byte r2 = (byte) r2     // Catch:{ all -> 0x005f }
            r10 = r2 | 44
            byte r10 = (byte) r10     // Catch:{ all -> 0x005f }
            java.lang.String r24 = $$e(r8, r2, r10)     // Catch:{ all -> 0x005f }
            r2 = 2
            java.lang.Class[] r8 = new java.lang.Class[r2]     // Catch:{ all -> 0x005f }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005f }
            r8[r3] = r2     // Catch:{ all -> 0x005f }
            r8[r4] = r2     // Catch:{ all -> 0x005f }
            r22 = 1172566895(0x45e3f36f, float:7294.429)
            r23 = 0
            r20 = r1
            r25 = r8
            java.lang.Object r1 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x005f }
        L_0x0158:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x005f }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r7)     // Catch:{ all -> 0x005f }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x005f }
            int r1 = r1.intValue()     // Catch:{ all -> 0x005f }
            byte r0 = r0[r1]
            long r0 = (long) r0
            r7 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r0 = r0 ^ r7
            int r1 = (int) r0
            byte r0 = (byte) r1
            int r1 = f10472G
            long r1 = (long) r1
            long r1 = r1 ^ r7
            int r2 = (int) r1
            int r0 = r0 + r2
            byte r8 = (byte) r0
            goto L_0x0193
        L_0x0178:
            short[] r0 = f10477M
            int r1 = f10471E
            long r1 = (long) r1
            r7 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r1 = r1 ^ r7
            int r2 = (int) r1
            int r2 = r27 + r2
            short r0 = r0[r2]
            long r0 = (long) r0
            long r0 = r0 ^ r7
            int r1 = (int) r0
            short r0 = (short) r1
            int r1 = f10472G
            long r1 = (long) r1
            long r1 = r1 ^ r7
            int r2 = (int) r1
            int r0 = r0 + r2
            short r8 = (short) r0
        L_0x0193:
            if (r8 <= 0) goto L_0x02b4
            int r0 = $11
            int r0 = r0 + 9
            int r1 = r0 % 128
            $10 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 == 0) goto L_0x01b3
            int r0 = r27 >> r8
            r1 = 3
            int r0 = r0 % r1
            int r1 = f10471E
            long r1 = (long) r1
            r10 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r1 = r1 % r10
            int r2 = (int) r1
            int r0 = r0 << r2
            if (r9 == 0) goto L_0x01c6
            goto L_0x01c4
        L_0x01b3:
            r10 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            int r0 = r27 + r8
            r1 = 2
            int r0 = r0 - r1
            int r1 = f10471E
            long r1 = (long) r1
            long r1 = r1 ^ r10
            int r2 = (int) r1
            int r0 = r0 + r2
            if (r9 == 0) goto L_0x01c6
        L_0x01c4:
            r1 = 1
            goto L_0x01c7
        L_0x01c6:
            r1 = 0
        L_0x01c7:
            int r0 = r0 + r1
            r5.f11806a = r0
            int r0 = f10475K
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x005f }
            r1 = 3
            r2[r1] = r6     // Catch:{ all -> 0x005f }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x005f }
            r1 = 2
            r2[r1] = r0     // Catch:{ all -> 0x005f }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r30)     // Catch:{ all -> 0x005f }
            r2[r4] = r0     // Catch:{ all -> 0x005f }
            r2[r3] = r5     // Catch:{ all -> 0x005f }
            r0 = 737241846(0x2bf16af6, float:1.7153768E-12)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x005f }
            if (r0 != 0) goto L_0x0222
            r1 = 48
            char r0 = android.text.AndroidCharacter.getMirror(r1)     // Catch:{ all -> 0x005f }
            int r9 = 72 - r0
            int r0 = android.view.View.combineMeasuredStates(r3, r3)     // Catch:{ all -> 0x005f }
            char r10 = (char) r0     // Catch:{ all -> 0x005f }
            int r0 = android.graphics.Color.alpha(r3)     // Catch:{ all -> 0x005f }
            int r11 = 1178 - r0
            r0 = -1
            byte r0 = (byte) r0     // Catch:{ all -> 0x005f }
            int r1 = r0 + 1
            byte r1 = (byte) r1     // Catch:{ all -> 0x005f }
            r7 = r1 | 45
            byte r7 = (byte) r7     // Catch:{ all -> 0x005f }
            java.lang.String r14 = $$e(r0, r1, r7)     // Catch:{ all -> 0x005f }
            r0 = 4
            java.lang.Class[] r15 = new java.lang.Class[r0]     // Catch:{ all -> 0x005f }
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            r15[r3] = r0     // Catch:{ all -> 0x005f }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x005f }
            r15[r4] = r1     // Catch:{ all -> 0x005f }
            r7 = 2
            r15[r7] = r1     // Catch:{ all -> 0x005f }
            r1 = 3
            r15[r1] = r0     // Catch:{ all -> 0x005f }
            r12 = -76927272(0xfffffffffb6a2ed8, float:-1.2159476E36)
            r13 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x005f }
        L_0x0222:
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x005f }
            r1 = 0
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch:{ all -> 0x005f }
            java.lang.StringBuilder r0 = (java.lang.StringBuilder) r0
            char r1 = r5.f11809e
            r0.append(r1)
            char r0 = r5.f11809e
            r5.f11808d = r0
            byte[] r0 = f10476L
            if (r0 == 0) goto L_0x024e
            int r1 = r0.length
            byte[] r2 = new byte[r1]
            r7 = 0
        L_0x023c:
            if (r7 >= r1) goto L_0x024d
            byte r9 = r0[r7]
            long r9 = (long) r9
            r11 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r9 = r9 ^ r11
            int r10 = (int) r9
            byte r9 = (byte) r10
            r2[r7] = r9
            int r7 = r7 + r4
            goto L_0x023c
        L_0x024d:
            r0 = r2
        L_0x024e:
            if (r0 == 0) goto L_0x025a
            int r0 = $10
            int r0 = r0 + 19
            int r0 = r0 % 128
            $11 = r0
            r0 = 1
            goto L_0x025b
        L_0x025a:
            r0 = 0
        L_0x025b:
            r5.f11807c = r4
        L_0x025d:
            int r1 = r5.f11807c
            if (r1 >= r8) goto L_0x02b4
            if (r0 == 0) goto L_0x0287
            byte[] r1 = f10476L
            int r2 = r5.f11806a
            int r7 = r2 + -1
            r5.f11806a = r7
            byte r1 = r1[r2]
            long r1 = (long) r1
            r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r1 = r1 ^ r9
            int r2 = (int) r1
            byte r1 = (byte) r2
            char r2 = r5.f11808d
            int r1 = r1 + r29
            byte r1 = (byte) r1
            r1 = r1 ^ r26
            int r2 = r2 + r1
            char r1 = (char) r2
            r5.f11809e = r1
            r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            goto L_0x02a5
        L_0x0287:
            short[] r1 = f10477M
            int r2 = r5.f11806a
            int r7 = r2 + -1
            r5.f11806a = r7
            short r1 = r1[r2]
            long r1 = (long) r1
            r9 = 3910055978826547145(0x36434f3245d93fc9, double:2.6424001669981006E-47)
            long r1 = r1 ^ r9
            int r2 = (int) r1
            short r1 = (short) r2
            char r2 = r5.f11808d
            int r1 = r1 + r29
            short r1 = (short) r1
            r1 = r1 ^ r26
            int r2 = r2 + r1
            char r1 = (char) r2
            r5.f11809e = r1
        L_0x02a5:
            char r1 = r5.f11809e
            r6.append(r1)
            char r1 = r5.f11809e
            r5.f11808d = r1
            int r1 = r5.f11807c
            int r1 = r1 + r4
            r5.f11807c = r1
            goto L_0x025d
        L_0x02b4:
            java.lang.String r0 = r6.toString()
            r31[r3] = r0
            return
        L_0x02bb:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x02c2
            throw r1
        L_0x02c2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.ai(byte, int, int, short, int, java.lang.Object[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void aj(int[] r24, java.lang.String r25, int r26, java.lang.String r27, java.lang.Object[] r28) {
        /*
            r0 = r24
            r1 = r27
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x000e
            java.lang.String r5 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r5)
        L_0x000e:
            byte[] r1 = (byte[]) r1
            if (r25 == 0) goto L_0x0017
            char[] r5 = r25.toCharArray()
            goto L_0x0019
        L_0x0017:
            r5 = r25
        L_0x0019:
            char[] r5 = (char[]) r5
            com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
            r6.<init>()
            char[] r7 = f10478N
            r8 = 0
            r10 = 0
            r11 = -1
            if (r7 == 0) goto L_0x0094
            int r13 = r7.length
            char[] r14 = new char[r13]
            r15 = 0
        L_0x002c:
            if (r15 >= r13) goto L_0x0093
            char r16 = r7[r15]
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)     // Catch:{ all -> 0x0079 }
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch:{ all -> 0x0079 }
            r2[r3] = r16     // Catch:{ all -> 0x0079 }
            r16 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
            java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x0079 }
            if (r16 != 0) goto L_0x007c
            long r17 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0079 }
            int r16 = (r17 > r8 ? 1 : (r17 == r8 ? 0 : -1))
            int r17 = 24 - r16
            float r16 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0079 }
            int r8 = (r16 > r10 ? 1 : (r16 == r10 ? 0 : -1))
            int r8 = 7054 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x0079 }
            int r9 = android.view.View.resolveSize(r3, r3)     // Catch:{ all -> 0x0079 }
            int r9 = r9 + 1710
            byte r10 = (byte) r11     // Catch:{ all -> 0x0079 }
            int r11 = r10 + 1
            byte r11 = (byte) r11     // Catch:{ all -> 0x0079 }
            r12 = r11 | 53
            byte r12 = (byte) r12     // Catch:{ all -> 0x0079 }
            java.lang.String r22 = $$e(r10, r11, r12)     // Catch:{ all -> 0x0079 }
            java.lang.Class[] r10 = new java.lang.Class[r4]     // Catch:{ all -> 0x0079 }
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0079 }
            r10[r3] = r11     // Catch:{ all -> 0x0079 }
            r20 = 327672258(0x1387e1c2, float:3.4301405E-27)
            r21 = 0
            r18 = r8
            r19 = r9
            r23 = r10
            java.lang.Object r16 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0079 }
            goto L_0x007c
        L_0x0079:
            r0 = move-exception
            goto L_0x025e
        L_0x007c:
            r8 = r16
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0079 }
            r9 = 0
            java.lang.Object r2 = r8.invoke(r9, r2)     // Catch:{ all -> 0x0079 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0079 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0079 }
            r14[r15] = r2
            int r15 = r15 + r4
            r8 = 0
            r10 = 0
            r11 = -1
            goto L_0x002c
        L_0x0093:
            r7 = r14
        L_0x0094:
            int r2 = f10474J
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0079 }
            java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x0079 }
            r8[r3] = r2     // Catch:{ all -> 0x0079 }
            r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0079 }
            if (r2 != 0) goto L_0x00ce
            long r9 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0079 }
            r11 = -1
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r9 = r2 + 23
            int r2 = android.view.View.resolveSizeAndState(r3, r3, r3)     // Catch:{ all -> 0x0079 }
            int r2 = 10665 - r2
            char r10 = (char) r2     // Catch:{ all -> 0x0079 }
            int r2 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x0079 }
            int r11 = r2 + 237
            java.lang.String r14 = "D"
            java.lang.Class[] r15 = new java.lang.Class[r4]     // Catch:{ all -> 0x0079 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0079 }
            r15[r3] = r2     // Catch:{ all -> 0x0079 }
            r12 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
            r13 = 0
            java.lang.Object r2 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0079 }
        L_0x00ce:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0079 }
            r9 = 0
            java.lang.Object r2 = r2.invoke(r9, r8)     // Catch:{ all -> 0x0079 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0079 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0079 }
            boolean r8 = f10481R
            r9 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.String r10 = ""
            java.lang.Class<java.lang.Object> r11 = java.lang.Object.class
            if (r8 == r4) goto L_0x01ec
            boolean r1 = f10479O
            if (r1 == 0) goto L_0x01c7
            int r0 = r5.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r3
        L_0x00f1:
            int r1 = r6.f11811a
            int r8 = r6.f11812c
            if (r1 >= r8) goto L_0x01b1
            int r12 = $11
            int r12 = r12 + 57
            int r13 = r12 % 128
            $10 = r13
            r13 = 2
            int r12 = r12 % r13
            if (r12 == 0) goto L_0x0158
            int r8 = r8 / r1
            char r8 = r5[r8]
            int r8 = r8 - r26
            char r8 = r7[r8]
            int r8 = r8 >> r2
            char r8 = (char) r8
            r0[r1] = r8
            java.lang.Object[] r1 = new java.lang.Object[r13]     // Catch:{ all -> 0x0079 }
            r1[r4] = r6     // Catch:{ all -> 0x0079 }
            r1[r3] = r6     // Catch:{ all -> 0x0079 }
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0079 }
            if (r8 != 0) goto L_0x0151
            int r8 = android.text.TextUtils.indexOf(r10, r10, r3, r3)     // Catch:{ all -> 0x0079 }
            int r17 = 24 - r8
            r12 = 0
            int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r12)     // Catch:{ all -> 0x0079 }
            char r8 = (char) r8     // Catch:{ all -> 0x0079 }
            int r14 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0079 }
            int r14 = r14 >> 16
            int r14 = r14 + 1489
            r15 = -1
            byte r12 = (byte) r15     // Catch:{ all -> 0x0079 }
            int r13 = r12 + 1
            byte r13 = (byte) r13     // Catch:{ all -> 0x0079 }
            r15 = r13 | 46
            byte r15 = (byte) r15     // Catch:{ all -> 0x0079 }
            java.lang.String r22 = $$e(r12, r13, r15)     // Catch:{ all -> 0x0079 }
            r12 = 2
            java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0079 }
            r13[r3] = r11     // Catch:{ all -> 0x0079 }
            r13[r4] = r11     // Catch:{ all -> 0x0079 }
            r20 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r21 = 0
            r18 = r8
            r19 = r14
            r23 = r13
            java.lang.Object r8 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0079 }
        L_0x0151:
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0079 }
            r12 = 0
            r8.invoke(r12, r1)     // Catch:{ all -> 0x0079 }
            goto L_0x00f1
        L_0x0158:
            int r8 = r8 - r4
            int r8 = r8 - r1
            char r8 = r5[r8]
            int r8 = r8 - r26
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r0[r1] = r8
            r1 = 2
            java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch:{ all -> 0x0079 }
            r8[r4] = r6     // Catch:{ all -> 0x0079 }
            r8[r3] = r6     // Catch:{ all -> 0x0079 }
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0079 }
            if (r1 != 0) goto L_0x01a9
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x0079 }
            int r1 = r1 >> 16
            int r17 = 24 - r1
            int r1 = android.text.TextUtils.getOffsetBefore(r10, r3)     // Catch:{ all -> 0x0079 }
            char r1 = (char) r1     // Catch:{ all -> 0x0079 }
            r12 = 0
            float r13 = android.util.TypedValue.complexToFraction(r3, r12, r12)     // Catch:{ all -> 0x0079 }
            int r13 = (r13 > r12 ? 1 : (r13 == r12 ? 0 : -1))
            int r13 = r13 + 1489
            r14 = -1
            byte r15 = (byte) r14     // Catch:{ all -> 0x0079 }
            int r14 = r15 + 1
            byte r14 = (byte) r14     // Catch:{ all -> 0x0079 }
            r12 = r14 | 46
            byte r12 = (byte) r12     // Catch:{ all -> 0x0079 }
            java.lang.String r22 = $$e(r15, r14, r12)     // Catch:{ all -> 0x0079 }
            r12 = 2
            java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x0079 }
            r14[r3] = r11     // Catch:{ all -> 0x0079 }
            r14[r4] = r11     // Catch:{ all -> 0x0079 }
            r20 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r21 = 0
            r18 = r1
            r19 = r13
            r23 = r14
            java.lang.Object r1 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0079 }
        L_0x01a9:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0079 }
            r12 = 0
            r1.invoke(r12, r8)     // Catch:{ all -> 0x0079 }
            goto L_0x00f1
        L_0x01b1:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            int r0 = $11
            int r0 = r0 + 31
            int r2 = r0 % 128
            $10 = r2
            r2 = 2
            int r0 = r0 % r2
            if (r0 != 0) goto L_0x01c5
            r28[r3] = r1
            return
        L_0x01c5:
            r0 = 0
            throw r0
        L_0x01c7:
            int r1 = r0.length
            r6.f11812c = r1
            char[] r1 = new char[r1]
            r6.f11811a = r3
        L_0x01ce:
            int r5 = r6.f11811a
            int r8 = r6.f11812c
            if (r5 >= r8) goto L_0x01e4
            int r8 = r8 - r4
            int r8 = r8 - r5
            r8 = r0[r8]
            int r8 = r8 - r26
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r1[r5] = r8
            int r5 = r5 + r4
            r6.f11811a = r5
            goto L_0x01ce
        L_0x01e4:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r28[r3] = r0
            return
        L_0x01ec:
            int r0 = r1.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r3
        L_0x01f3:
            int r5 = r6.f11811a
            int r8 = r6.f11812c
            if (r5 >= r8) goto L_0x0256
            int r8 = r8 - r4
            int r8 = r8 - r5
            byte r8 = r1[r8]
            int r8 = r8 + r26
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r0[r5] = r8
            r5 = 2
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x0079 }
            r8[r4] = r6     // Catch:{ all -> 0x0079 }
            r8[r3] = r6     // Catch:{ all -> 0x0079 }
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0079 }
            if (r5 != 0) goto L_0x024a
            int r5 = android.view.View.MeasureSpec.getSize(r3)     // Catch:{ all -> 0x0079 }
            int r17 = r5 + 24
            r5 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r10, r5, r3)     // Catch:{ all -> 0x0079 }
            r12 = -1
            int r5 = -1 - r5
            char r5 = (char) r5     // Catch:{ all -> 0x0079 }
            int r13 = android.text.TextUtils.getOffsetBefore(r10, r3)     // Catch:{ all -> 0x0079 }
            int r13 = r13 + 1489
            byte r14 = (byte) r12     // Catch:{ all -> 0x0079 }
            int r15 = r14 + 1
            byte r15 = (byte) r15     // Catch:{ all -> 0x0079 }
            r9 = r15 | 46
            byte r9 = (byte) r9     // Catch:{ all -> 0x0079 }
            java.lang.String r22 = $$e(r14, r15, r9)     // Catch:{ all -> 0x0079 }
            r9 = 2
            java.lang.Class[] r14 = new java.lang.Class[r9]     // Catch:{ all -> 0x0079 }
            r14[r3] = r11     // Catch:{ all -> 0x0079 }
            r14[r4] = r11     // Catch:{ all -> 0x0079 }
            r20 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r21 = 0
            r18 = r5
            r19 = r13
            r23 = r14
            java.lang.Object r5 = com.facetec.sdk.jf.c(r17, r18, r19, r20, r21, r22, r23)     // Catch:{ all -> 0x0079 }
            goto L_0x024c
        L_0x024a:
            r9 = 2
            r12 = -1
        L_0x024c:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0079 }
            r13 = 0
            r5.invoke(r13, r8)     // Catch:{ all -> 0x0079 }
            r9 = 2077780618(0x7bd86a8a, float:2.247394E36)
            goto L_0x01f3
        L_0x0256:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r28[r3] = r1
            return
        L_0x025e:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0265
            throw r1
        L_0x0265:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.aj(int[], java.lang.String, int, java.lang.String, java.lang.Object[]):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(boolean z9) {
        boolean z10;
        int i6 = f10487X + 41;
        f10483T = i6 % 128;
        if (i6 % 2 != 0) {
            f();
            this.f10498a.b(z9);
            z10 = true;
        } else {
            f();
            this.f10498a.b(z9);
            z10 = false;
        }
        this.f10499b = z10;
    }

    public static /* synthetic */ Object d(int i6, int i9, int i10, int i11, int i12, int i13, Object[] objArr) {
        int i14 = (1745420935 * i12) + (-223937157 * i10) + 1943797760;
        int i15 = ~((~i12) | i10);
        int i16 = ~((~i9) | i10);
        int i17 = i15 | i16;
        int i18 = i16 | (~((~i10) | i12)) | i15;
        int i19 = -1162804602 * i18;
        int i20 = (-1368915968 * i6) + (-1631584256 * i13) + (-1386741760 * i11) + i19 + (1162804602 * i15) + (i17 * 1162804602) + i14;
        int i21 = (2073254503 * i6) + (-1814252664 * i13) + i10 + i12 + i11;
        int i22 = i21 * i21;
        int i23 = i17 * -594;
        int i24 = i15 * -594;
        int i25 = i18 * 594;
        int i26 = i11 * -1919121629;
        int i27 = i13 * -390511720;
        int i28 = i6 * 1804971285;
        int i29 = i22 * 255066112;
        int i30 = i29 + i28 + i27 + i26 + i25 + i24 + i23 + (i12 * -1919121035) + (i10 * -1919122223) + 1408767311;
        switch ((i30 * i30 * 379846656) + (-1053032448 * i22) + i20) {
            case 1:
                return e(objArr);
            case 2:
                ch chVar = objArr[0];
                if (cd.e(objArr[1])) {
                    cp.z();
                    f10487X = (f10483T + 97) % 128;
                }
                if (!chVar.f10494C) {
                    return null;
                }
                cp.C();
                f10487X = (f10483T + 11) % 128;
                return null;
            case 3:
                return b(objArr);
            case 4:
                return a(objArr);
            case 5:
                return c(objArr);
            case 6:
                return i(objArr);
            case 7:
                return h(objArr);
            case 8:
                return j(objArr);
            case 9:
                ch chVar2 = objArr[0];
                int i31 = f10487X;
                f10483T = (i31 + 91) % 128;
                ab abVar = chVar2.f10498a;
                if (abVar == null) {
                    return null;
                }
                f10483T = (i31 + 51) % 128;
                if (!abVar.d()) {
                    return null;
                }
                chVar2.f10498a.d(chVar2.f10499b, new W0(chVar2, 1));
                return null;
            default:
                return d(objArr);
        }
    }

    public static void init$0() {
        $$a = new byte[]{38, 81, 29, Framer.STDIN_REQUEST_FRAME_PREFIX};
        $$b = 236;
    }

    public static void init$1() {
        $$c = new byte[]{101, -51, 30, 89};
        $$d = 81;
    }

    private boolean y() {
        boolean z9;
        synchronized (this.x) {
            try {
                c cVar = this.f10518y;
                if (!(cVar == c.PRE_SESSION || cVar == c.PROCESSING)) {
                    if (cVar == c.ID_SCAN) {
                    }
                    z9 = false;
                }
                if (!this.f10496F) {
                    z9 = true;
                }
                z9 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    private void z() {
        synchronized (this.f10519z) {
            try {
                this.f10492A = null;
                TimerTask timerTask = this.f10493B;
                if (timerTask != null) {
                    timerTask.cancel();
                    this.f10493B = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void a() {
        synchronized (ch.class) {
            f10483T = (f10487X + 57) % 128;
            ch chVar = j;
            if (chVar != null) {
                int d9 = po.d();
                int b9 = ec.b();
                int a3 = bu.AnonymousClass1.a();
                d(ff.AnonymousClass2.d(), d9, 1375085096, b9, -1375085093, a3, new Object[]{chVar});
                j = null;
                f10483T = (f10487X + 77) % 128;
            }
        }
    }

    public static synchronized ch e(Activity activity) {
        ch chVar;
        synchronized (ch.class) {
            int i6 = f10487X + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
            f10483T = i6 % 128;
            if (i6 % 2 == 0) {
                if (j == null) {
                    j = new ch(activity);
                    boolean a3 = cp.a((Context) activity);
                    if (!f10473I) {
                        int i9 = f10483T + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
                        f10487X = i9 % 128;
                        if (i9 % 2 == 0) {
                            throw null;
                        } else if (!a3) {
                            throw new AssertionError();
                        }
                    }
                }
                chVar = j;
                f10483T = (f10487X + 51) % 128;
            } else {
                throw null;
            }
        }
        return chVar;
    }

    public static void g() {
        f10483T = (f10487X + 79) % 128;
        f10490c = UUID.randomUUID().toString();
        int i6 = f10483T + 99;
        f10487X = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 72 / 0;
        }
    }

    private static /* synthetic */ Object h(Object[] objArr) {
        WeakReference weakReference = objArr[0];
        int i6 = f10483T + 77;
        f10487X = i6 % 128;
        if (i6 % 2 != 0) {
            ch chVar = (ch) weakReference.get();
            if (chVar != null) {
                int d9 = po.d();
                int d10 = fm.AnonymousClass4.d();
                int d11 = fm.AnonymousClass4.d();
                d(fm.AnonymousClass4.d(), d9, 539043700, d10, -539043694, d11, new Object[]{chVar});
            }
            f10483T = (f10487X + 81) % 128;
            return null;
        }
        ch chVar2 = (ch) weakReference.get();
        throw null;
    }

    public static boolean n() {
        int i6 = f10483T + 69;
        f10487X = i6 % 128;
        if (i6 % 2 != 0) {
            return cp.W();
        }
        cp.W();
        throw null;
    }

    public static void p() {
        byte[] bArr = new byte[1345];
        System.arraycopy("&sy\u0017ü\u0005ÿû\u0006ú\u0006ÿú\u0007÷\tÿù\bô\fÿú\u0007ó\rû\u0001\u0004ÿø\tû\u0000\u0005ûÿ\u0006ÿ÷\nûý\bÿö\u000bÿõ\fûü\tûû\nÿô\rûú\u000bûø\rÿü\u0001\u0004ÿü\u0000\u0005ÿüÿ\u0006ÿüÿ\u0006ÿõ\fú\u0002\u0004ú\u0001\u0005ú\u0000\u0006ûø\rÿô\rúÿ\u0007ÿüþ\u0007ÿüý\bÿüü\tÿû\u0006úþ\búý\tÿú\u0007÷\tÿù\búü\núý\tÿú\u0007úû\u000bÿø\tÿüû\núù\rÿüú\u000bù\u0003\u0004ÿüú\të\u00153Â\u000bó\u00079Ûß\u0002\tû\u0007\u0003\u0004\u0003õ\të\u00153Â\u000bó\u00079åÛú\u000fþ\u0002ó\u0015õ÷\u0010\u0016éûú\u001eõõ÷\u0010\të\u00153¹\u0001\u000bý>Ëô\u0001\u000bî\u0003\u0000\r÷úFÚìö\r\u0004ý\u0018Ý\f\u0002õ\u001añó\nõ\u0002î\u0003\u0000\r÷ú\tí\u0004+Ûúü\u0005úý\tÿû\u0006ÿú\u0007ÿù\bÿø\tÿ÷\núý\tÿö\u000bÿõ\fÿô\rÿü\u0001\u0004úý\tÿö\u000bÿü\u0000\u0005ÿüÿ\u0006ÿüþ\u0007ÿüý\búý\tù\u0000\u0007ÿüü\tÿüû\nÿüú\u000búþ\bÿüù\fÿüø\rúý\tÿû\u0002\u0004ÿû\u0001\u0005ÿû\u0000\u0006ÿûÿ\u0007úý\tÿö\u000bÿü\u0000\u0005ÿûþ\bÿûý\tÿûü\núþ\bÿûû\u000bùþ\tÿûú\fú\u0001\u0005ùý\nÿûù\rÿú\u0003\u0004ÿú\u0002\u0005úý\tÿû\u0002\u0004ÿú\u0001\u0006ÿú\u0000\u0007ÿú\u0002\u0005úþ\bÿúÿ\bùþ\tÿúþ\tùü\u000bÿúý\nÿúü\u000bÿúû\fùû\fÿúú\rÿúû\fÿù\u0004\u0004úý\tùú\rÿù\u0003\u0005ÿù\u0002\u0006ÿù\u0001\u0007úý\tÿüü\tÿù\u0000\bÿùÿ\tÿùþ\núþ\bÿùý\u000bùþ\tÿùü\fÿüû\nÿù\u0004\u0004úý\tù\u0000\u0007ÿû\u0002\u0004úþ\bø\u0003\u0005ÿùû\rø\u0002\u0006ÿø\u0005\u0004úý\tÿø\u0004\u0005ÿø\u0003\u0006ÿø\u0002\u0007ø\u0001\u0007ÿø\u0001\bø\u0000\bÿø\u0000\tÿøÿ\nøÿ\tÿøþ\u000búý\tÿû\u0006ÿøý\føþ\nÿøü\røý\u000bÿ÷\u0006\u0004ÿ÷\u0005\u0005ÿ÷\u0004\u0006ÿ÷\u0003\u0007øü\fÿ÷\u0002\bøû\r÷\u0005\u0004ÿ÷\u0001\tùþ\tÿüù\fúý\tÿú\u0007ÿ÷\u0000\n÷\u0004\u0005ÿ÷ÿ\u000bÿ÷þ\føü\fÿ÷ý\rÿö\u0007\u0004øü\fÿ÷\u0002\b÷\u0003\u0006÷\u0005\u0004ÿ÷\u0001\tÿö\u0007\u0004úþ\bÿüù\fû\u0000\u0005ûÿ\u0006ÿö\u0006\u0005ûú\u000b÷\u0002\u0007ÿûú\fû\u0000\u0005ûø\røÿ\tÿúþ\tûú\u000búÿ\u0007øÿ\tÿùý\u000bûú\u000bûú\u000bûÿ\u0006ÿü\u0001\u0004ÿö\u0005\u0006÷\u0001\bø\u0003\u0005÷\u0000\tûø\rÿö\u0004\u0007ûú\u000bûø\rÿö\u0003\bÿö\u0002\tÿö\u0001\nÿö\u0000\u000bùû\f÷\u0005\u0004÷ÿ\nøÿ\tÿöÿ\fÿúû\fÿù\u0004\u0004ÿöþ\r÷þ\u000bø\u0003\u0005ûû\nÿõ\b\u0004úÿ\u0007ÿõ\u0007\u0005ÿõ\u0006\u0006ÿõ\u0005\u0007ÿõ\u0005\u0007ÿö\u0005\u0006÷ý\fø\u0003\u0005ú\u0001\u0005÷ü\rÿö\u0004\u0007úÿ\u0007ÿõ\u0004\bÿõ\u0003\tÿõ\u0002\nÿö\u0000\u000búý\tÿö\u000bÿü\u0000\u0005ö\u0006\u0004ö\u0005\u0005ÿõ\u0001\u000bÿûý\tÿûü\nÿöþ\rö\u0004\u0006ø\u0003\u0005ú\u0001\u0005ú\u0000\u0006ûø\rÿõ\b\u0004ûú\u000bûø\rÿõ\u0000\fÿõÿ\rÿô\t\u0004ÿô\t\u0004ÿöþ\rö\u0003\u0007ø\u0003\u0005ú\u0001\u0005÷ü\rÿõ\b\u0004ûú\u000bûø\rÿô\b\u0005ÿô\u0007\u0006ÿô\u0006\u0007ö\u0002\bøÿ\tÿü\u0001\u0004ÿö\u0005\u0006ö\u0001\tø\u0003\u0005ú\u0001\u0005ú\u0000\u0006ûø\rÿö\u0004\u0007ûú\u000bûø\rÿô\u0005\bÿô\u0004\tÿô\u0003\nÿô\u0003\nÿô\u0002\u000bö\u0000\nÿô\u0001\föÿ\u000bÿô\u0001\fÿô\u0000\rúþ\bÿü\u0001\u0000\u0004ùþ\tÿü\u0001\u0000\u0004ÿü\u0001ÿ\u0005ùþ\tÿü\u0001þ\u0006úþ\bÿü\u0001þ\u0006ÿü\u0001ý\u0007öþ\fÿü\u0001ü\böý\rÿü\u0001ü\të\u00153Â\u000bó\u00079é×ù\bý\u000eûû\rõó\nò\u0003\u0006\u00056¿üEìÍ\fý\b@Î\u0011óÿ\nú\u0001\u000fùì\u0016ûú\të\u00153¹\u0001\u000bý>Úëü\bó\u0010û\u0003\u0001ï\t\u0007$Í.Ýñ\u0013\u0001\u0012ñí\u000f\të\u00153¹\u0001\u000bý>Úëü\bó\u001eóî\b\të\u00153¹\u0001\u000bý>íßïÿ\u0002\u0011þï1Ô\u0003\u0000\u0007\u0002ï\u000bú\u0001÷\u0007\u0004ï\të\u00153¹\u0001\u000bý>Ëô\u0001\u000bî\u0003\u0000\r÷úFéÍ\u0013\u0002î\u0001\u0005ý\u001fîóü\r\u0006þ\u000bó\u0001\u0010õø\t".getBytes("ISO-8859-1"), 0, bArr, 0, 1345);
        f10489Z = bArr;
        f10488Y = 244;
    }

    public static void q() {
        f10484U = new char[]{25559, 25477, 25483, 25487, 25525, 25530, 25483, 25486, 25489, 25492, 25476, 25506, 25522, 25491, 25516, 25515, 25476, 25486, 25490, 25481, 25483, 25477, 25512, 25460, 25459, 25451, 25442, 25442, 25450, 25449, 25463, 25457, 25458, 25452, 25448, 25455, 25449, 25487, 25396, 25403, 25346, 25345, 25393, 25423, 25429, 25397, 25398, 25393, 25432, 25430, 25402, 25402, 25392, 25560, 25492, 25474, 25526, 25480, 25487, 25527, 25531, 25483, 25478, 25477, 25476, 25478, 25483, 25491, 25484};
    }

    public static void r() {
        int i6 = f10483T + 121;
        f10487X = i6 % 128;
        int i9 = i6 % 2;
        f10482S = -2903899044647999177L;
        f10480P = 1411967287;
        Q = 18749;
        if (i9 == 0) {
            int i10 = 26 / 0;
        }
    }

    public static void t() {
        int i6 = f10483T;
        f10471E = 1920167864;
        f10472G = 1171865535;
        f10475K = 1450151063;
        f10476L = new byte[]{68, -27, -24, 68, -18, -20, 70, -85, -111, -107, -100, 70, 117, 55, Framer.STDIN_FRAME_PREFIX, -55};
        f10478N = new char[]{2666, 2657, 2665, 2662, 2660, 2663, 2670, 2644, 2705, 2704, 2711, 2646};
        f10474J = 11143874;
        f10479O = true;
        f10481R = true;
        int i9 = i6 + 5;
        f10487X = i9 % 128;
        if (i9 % 2 == 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x02d4  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0338  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u() {
        /*
            r28 = this;
            r3 = 0
            r4 = 1
            r5 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r5)
            r7 = 0
            r9 = 0
            java.lang.String r11 = ""
            if (r6 != 0) goto L_0x0045
            r6 = 48
            int r6 = android.text.TextUtils.lastIndexOf(r11, r6)
            int r12 = r6 + 25
            int r6 = android.widget.ExpandableListView.getPackedPositionChild(r9)
            int r6 = -1 - r6
            char r13 = (char) r6
            double r14 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r3)
            r6 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r16 = 0
            int r5 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            int r14 = r5 + 617
            byte r5 = (byte) r4
            int r15 = -r5
            byte r15 = (byte) r15
            int r7 = r15 + 1
            byte r7 = (byte) r7
            java.lang.Object[] r8 = new java.lang.Object[r4]
            ad(r5, r15, r7, r8)
            r5 = r8[r3]
            r17 = r5
            java.lang.String r17 = (java.lang.String) r17
            r18 = 0
            r15 = r6
            java.lang.Object r6 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)
        L_0x0045:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            r5 = 0
            long r6 = r6.getLong(r5)
            r12 = -1
            r14 = 1977515802(0x75de7f1a, float:5.6409562E32)
            r15 = 12
            r0 = 15
            java.lang.String r2 = "\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001"
            java.lang.String r1 = "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001"
            r8 = 37
            r9 = 22
            int r10 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r10 == 0) goto L_0x0156
            r12 = 1866(0x74a, double:9.22E-321)
            long r6 = r6 + r12
            int[] r10 = new int[]{r3, r9, r3, r3}
            java.lang.Object[] r12 = new java.lang.Object[r4]
            af(r4, r1, r10, r12)
            r10 = r12[r3]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Class r10 = java.lang.Class.forName(r10)
            int[] r12 = new int[]{r9, r0, r8, r15}
            java.lang.Object[] r13 = new java.lang.Object[r4]
            af(r3, r2, r12, r13)
            r12 = r13[r3]
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Class[] r13 = new java.lang.Class[r3]
            java.lang.reflect.Method r10 = r10.getDeclaredMethod(r12, r13)
            java.lang.Object[] r12 = new java.lang.Object[r3]
            java.lang.Object r10 = r10.invoke(r5, r12)
            java.lang.Long r10 = (java.lang.Long) r10
            long r12 = r10.longValue()
            int r10 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r10 < 0) goto L_0x0156
            int r0 = f10483T
            int r0 = r0 + 25
            int r0 = r0 % 128
            f10487X = r0
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r14)
            if (r0 != 0) goto L_0x00d7
            long r0 = android.widget.ExpandableListView.getPackedPositionForGroup(r3)
            r9 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r10 = 0
            r6 = 0
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            int r6 = r2 + 24
            int r0 = android.graphics.Color.alpha(r3)
            char r7 = (char) r0
            int r0 = android.view.ViewConfiguration.getTouchSlop()
            int r0 = r0 >> 8
            int r8 = 617 - r0
            byte r0 = (byte) r3
            int r1 = r0 + -1
            byte r1 = (byte) r1
            int r2 = r1 + 1
            byte r2 = (byte) r2
            java.lang.Object[] r11 = new java.lang.Object[r4]
            ad(r0, r1, r2, r11)
            r0 = r11[r3]
            r11 = r0
            java.lang.String r11 = (java.lang.String) r11
            r12 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r6, r7, r8, r9, r10, r11, r12)
        L_0x00d7:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            java.lang.Object r0 = r0.get(r5)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]
            int[] r1 = new int[r4]
            r2[r4] = r1
            int[] r5 = new int[r4]
            r6 = 2
            r2[r6] = r5
            int[] r5 = new int[r4]
            r6 = 3
            r2[r6] = r5
            r7 = r0[r4]
            int[] r7 = (int[]) r7
            r7 = r7[r3]
            r8 = r0[r6]
            int[] r8 = (int[]) r8
            r6 = r8[r3]
            r0 = r0[r3]
            java.lang.String[] r0 = (java.lang.String[]) r0
            int[] r1 = (int[]) r1
            r1[r3] = r7
            int[] r5 = (int[]) r5
            r5[r3] = r6
            r2[r3] = r0
            int r0 = java.lang.System.identityHashCode(r28)
            int r1 = ~r0
            r5 = -144684998(0xfffffffff760483a, float:-4.548982E33)
            r6 = r5 | r1
            int r6 = ~r6
            r7 = -1192644091(0xffffffffb8e9b205, float:-1.11434645E-4)
            r7 = r7 | r0
            int r7 = ~r7
            r6 = r6 | r7
            int r6 = r6 * 1150
            r8 = 1172250046(0x45df1dbe, float:7139.718)
            int r6 = r6 + r8
            r8 = 1192644090(0x47164dfa, float:38477.977)
            r8 = r8 | r1
            int r8 = ~r8
            r7 = r7 | r8
            int r7 = r7 * -575
            int r7 = r7 + r6
            r0 = r0 | r5
            int r0 = ~r0
            r5 = 144684997(0x89fb7c5, float:9.612668E-34)
            r1 = r1 | r5
            int r1 = ~r1
            r0 = r0 | r1
            r1 = 575(0x23f, float:8.06E-43)
            r5 = 914015631(0x367ac58f, float:3.7367897E-6)
            int r0 = android.support.v4.media.session.h.k(r0, r1, r7, r5)
            int r1 = r0 << 13
            r0 = r0 ^ r1
            int r1 = r0 >>> 17
            r0 = r0 ^ r1
            int r1 = r0 << 5
            r0 = r0 ^ r1
            r1 = 2
            r5 = r2[r1]
            int[] r5 = (int[]) r5
            r5[r3] = r0
            int r0 = f10487X
            int r0 = r0 + 123
            int r0 = r0 % 128
            f10483T = r0
        L_0x0153:
            r0 = 3
            goto L_0x02c6
        L_0x0156:
            r6 = 109(0x6d, float:1.53E-43)
            r7 = 16
            int[] r6 = new int[]{r8, r7, r6, r3}
            java.lang.Object[] r10 = new java.lang.Object[r4]
            java.lang.String r12 = "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001"
            af(r4, r12, r6, r10)
            r6 = r10[r3]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Class r6 = java.lang.Class.forName(r6)
            r10 = 53
            r12 = 10
            int[] r10 = new int[]{r10, r7, r3, r12}
            java.lang.Object[] r12 = new java.lang.Object[r4]
            java.lang.String r13 = "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001"
            af(r3, r13, r10, r12)
            r10 = r12[r3]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Class[] r12 = new java.lang.Class[r4]
            java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
            r12[r3] = r13
            java.lang.reflect.Method r6 = r6.getMethod(r10, r12)
            java.lang.Object[] r10 = new java.lang.Object[r4]
            r10[r3] = r28
            java.lang.Object r6 = r6.invoke(r5, r10)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r10 = 3
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x01fe }
            r10 = 914015631(0x367ac58f, float:3.7367897E-6)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x01fe }
            r13 = 2
            r12[r13] = r10     // Catch:{ all -> 0x01fe }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x01fe }
            r12[r4] = r10     // Catch:{ all -> 0x01fe }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x01fe }
            r12[r3] = r6     // Catch:{ all -> 0x01fe }
            r6 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x01fe }
            if (r6 != 0) goto L_0x0201
            int r6 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x01fe }
            int r6 = r6 >> r7
            int r21 = r6 + 24
            int r6 = android.graphics.Color.alpha(r3)     // Catch:{ all -> 0x01fe }
            char r6 = (char) r6     // Catch:{ all -> 0x01fe }
            double r22 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r3)     // Catch:{ all -> 0x01fe }
            r19 = 0
            int r10 = (r22 > r19 ? 1 : (r22 == r19 ? 0 : -1))
            int r10 = r10 + 617
            byte r13 = (byte) r3     // Catch:{ all -> 0x01fe }
            int r7 = r13 + -1
            byte r7 = (byte) r7     // Catch:{ all -> 0x01fe }
            int r0 = r7 + 1
            byte r0 = (byte) r0     // Catch:{ all -> 0x01fe }
            java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x01fe }
            ad(r13, r7, r0, r8)     // Catch:{ all -> 0x01fe }
            r0 = r8[r3]     // Catch:{ all -> 0x01fe }
            r26 = r0
            java.lang.String r26 = (java.lang.String) r26     // Catch:{ all -> 0x01fe }
            r0 = 3
            java.lang.Class[] r7 = new java.lang.Class[r0]     // Catch:{ all -> 0x01fe }
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch:{ all -> 0x01fe }
            r7[r3] = r0     // Catch:{ all -> 0x01fe }
            r7[r4] = r0     // Catch:{ all -> 0x01fe }
            r8 = 2
            r7[r8] = r0     // Catch:{ all -> 0x01fe }
            r24 = 89278354(0x5524792, float:9.887298E-36)
            r25 = 0
            r22 = r6
            r23 = r10
            r27 = r7
            java.lang.Object r6 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x01fe }
            goto L_0x0201
        L_0x01fe:
            r0 = move-exception
            goto L_0x036a
        L_0x0201:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x01fe }
            java.lang.Object r0 = r6.invoke(r5, r12)     // Catch:{ all -> 0x01fe }
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch:{ all -> 0x01fe }
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r14)
            if (r6 != 0) goto L_0x0244
            float r6 = android.util.TypedValue.complexToFloat(r3)
            r7 = 0
            r24 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r25 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            int r21 = 24 - r6
            int r6 = android.graphics.Color.argb(r3, r3, r3, r3)
            char r6 = (char) r6
            int r7 = android.text.TextUtils.indexOf(r11, r11, r3)
            int r7 = r7 + 617
            byte r8 = (byte) r3
            int r10 = r8 + -1
            byte r10 = (byte) r10
            int r12 = r10 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r4]
            ad(r8, r10, r12, r13)
            r8 = r13[r3]
            r26 = r8
            java.lang.String r26 = (java.lang.String) r26
            r27 = 0
            r22 = r6
            r23 = r7
            java.lang.Object r6 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
        L_0x0244:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            r6.set(r5, r0)
            int[] r6 = new int[]{r3, r9, r3, r3}     // Catch:{ Exception -> 0x0364 }
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x0364 }
            af(r4, r1, r6, r7)     // Catch:{ Exception -> 0x0364 }
            r1 = r7[r3]     // Catch:{ Exception -> 0x0364 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x0364 }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ Exception -> 0x0364 }
            r6 = 15
            r7 = 37
            int[] r6 = new int[]{r9, r6, r7, r15}     // Catch:{ Exception -> 0x0364 }
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x0364 }
            af(r3, r2, r6, r7)     // Catch:{ Exception -> 0x0364 }
            r2 = r7[r3]     // Catch:{ Exception -> 0x0364 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x0364 }
            java.lang.Class[] r6 = new java.lang.Class[r3]     // Catch:{ Exception -> 0x0364 }
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r6)     // Catch:{ Exception -> 0x0364 }
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0364 }
            java.lang.Object r1 = r1.invoke(r5, r2)     // Catch:{ Exception -> 0x0364 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x0364 }
            long r1 = r1.longValue()     // Catch:{ Exception -> 0x0364 }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x02be
            int r2 = android.view.ViewConfiguration.getPressedStateDuration()
            r6 = 16
            int r2 = r2 >> r6
            int r21 = 24 - r2
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            char r2 = (char) r2
            int r6 = android.view.MotionEvent.axisFromString(r11)
            int r6 = r6 + 618
            byte r7 = (byte) r4
            int r8 = -r7
            byte r8 = (byte) r8
            int r9 = r8 + 1
            byte r9 = (byte) r9
            java.lang.Object[] r10 = new java.lang.Object[r4]
            ad(r7, r8, r9, r10)
            r7 = r10[r3]
            r26 = r7
            java.lang.String r26 = (java.lang.String) r26
            r27 = 0
            r24 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r25 = 0
            r22 = r2
            r23 = r6
            java.lang.Object r2 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
        L_0x02be:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r2.set(r5, r1)
            r2 = r0
            goto L_0x0153
        L_0x02c6:
            r1 = r2[r0]
            int[] r1 = (int[]) r1
            r0 = r1[r3]
            r1 = r2[r4]
            int[] r1 = (int[]) r1
            r1 = r1[r3]
            if (r1 != r0) goto L_0x0338
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int[] r1 = new int[r4]
            r0[r4] = r1
            int[] r5 = new int[r4]
            r6 = 2
            r0[r6] = r5
            int[] r5 = new int[r4]
            r7 = 3
            r0[r7] = r5
            r8 = r2[r6]
            int[] r8 = (int[]) r8
            r6 = r8[r3]
            r4 = r2[r4]
            int[] r4 = (int[]) r4
            r4 = r4[r3]
            r7 = r2[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r3]
            r2 = r2[r3]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r1 = (int[]) r1
            r1[r3] = r4
            int[] r5 = (int[]) r5
            r5[r3] = r7
            r0[r3] = r2
            long r1 = android.os.SystemClock.uptimeMillis()
            int r2 = (int) r1
            r1 = -953639115(0xffffffffc7289f35, float:-43167.207)
            r1 = r1 | r2
            int r1 = ~r1
            r4 = -383689974(0xffffffffe9215b0a, float:-1.2191686E25)
            r1 = r1 | r4
            int r1 = r1 * -948
            r4 = 483235459(0x1ccd9683, float:1.3604668E-21)
            int r1 = r1 + r4
            r4 = -282468545(0xffffffffef29df3f, float:-5.2572855E28)
            int r2 = ~r2
            r2 = r2 | r4
            int r2 = ~r2
            int r2 = r2 * -948
            int r2 = r2 + r1
            r1 = -614541500(0xffffffffdb5ed744, float:-6.2724132E16)
            int r2 = r2 + r1
            int r2 = r2 + r6
            int r1 = r2 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r3] = r1
            return
        L_0x0338:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2 = r2[r3]
            java.lang.String[] r2 = (java.lang.String[]) r2
            if (r2 == 0) goto L_0x035a
            int r5 = f10483T
            int r5 = r5 + 25
            int r6 = r5 % 128
            f10487X = r6
            r6 = 2
            int r5 = r5 % r6
            if (r5 != 0) goto L_0x0350
            r3 = 1
        L_0x0350:
            int r5 = r2.length
            if (r3 >= r5) goto L_0x035a
            r5 = r2[r3]
            r0.add(r5)
            int r3 = r3 + r4
            goto L_0x0350
        L_0x035a:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.<init>(r1)
            throw r0
        L_0x0364:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x036a:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0371
            throw r1
        L_0x0371:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.u():void");
    }

    private static synchronized void v() {
        synchronized (ch.class) {
            f10487X = (f10483T + 79) % 128;
            f10491d = UUID.randomUUID().toString();
            f10487X = (f10483T + 83) % 128;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x02ba  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0336  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void w() {
        /*
            r26 = this;
            r5 = 0
            r6 = 1
            r7 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r7)
            r9 = 0
            java.lang.String r10 = ""
            if (r8 != 0) goto L_0x003e
            int r8 = android.text.TextUtils.indexOf(r10, r10, r5)
            int r11 = 24 - r8
            float r8 = android.view.ViewConfiguration.getScrollFriction()
            r14 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r15 = 0
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            int r8 = 1 - r8
            char r12 = (char) r8
            int r8 = android.text.TextUtils.indexOf(r10, r10, r5, r5)
            int r13 = 617 - r8
            byte r8 = (byte) r6
            int r0 = -r8
            byte r0 = (byte) r0
            int r1 = r0 + 1
            byte r1 = (byte) r1
            java.lang.Object[] r9 = new java.lang.Object[r6]
            ad(r8, r0, r1, r9)
            r0 = r9[r5]
            r16 = r0
            java.lang.String r16 = (java.lang.String) r16
            r17 = 0
            java.lang.Object r8 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)
        L_0x003e:
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
            r0 = 0
            long r8 = r8.getLong(r0)
            r11 = -1
            r14 = 1977515802(0x75de7f1a, float:5.6409562E32)
            r15 = 12
            r7 = 15
            java.lang.String r2 = "\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001"
            java.lang.String r1 = "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001"
            r4 = 37
            r3 = 16
            r13 = 22
            int r18 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r18 == 0) goto L_0x013e
            int r11 = f10487X
            int r11 = r11 + 21
            int r11 = r11 % 128
            f10483T = r11
            r11 = 1896(0x768, double:9.367E-321)
            long r8 = r8 + r11
            int[] r11 = new int[]{r5, r13, r5, r5}
            java.lang.Object[] r12 = new java.lang.Object[r6]
            af(r6, r1, r11, r12)
            r11 = r12[r5]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Class r11 = java.lang.Class.forName(r11)
            int[] r12 = new int[]{r13, r7, r4, r15}
            java.lang.Object[] r7 = new java.lang.Object[r6]
            af(r5, r2, r12, r7)
            r7 = r7[r5]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Class[] r12 = new java.lang.Class[r5]
            java.lang.reflect.Method r7 = r11.getDeclaredMethod(r7, r12)
            java.lang.Object[] r11 = new java.lang.Object[r5]
            java.lang.Object r7 = r7.invoke(r0, r11)
            java.lang.Long r7 = (java.lang.Long) r7
            long r11 = r7.longValue()
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 < 0) goto L_0x013e
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r14)
            if (r1 != 0) goto L_0x00d3
            double r1 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r5)
            r7 = 0
            r12 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r13 = 0
            int r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            int r9 = r4 + 24
            int r1 = android.view.ViewConfiguration.getTouchSlop()
            int r1 = r1 >> 8
            char r10 = (char) r1
            int r1 = android.view.ViewConfiguration.getPressedStateDuration()
            int r1 = r1 >> r3
            int r11 = 617 - r1
            byte r1 = (byte) r5
            int r2 = r1 + -1
            byte r2 = (byte) r2
            int r3 = r2 + 1
            byte r3 = (byte) r3
            java.lang.Object[] r4 = new java.lang.Object[r6]
            ad(r1, r2, r3, r4)
            r1 = r4[r5]
            r14 = r1
            java.lang.String r14 = (java.lang.String) r14
            r15 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)
        L_0x00d3:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            java.lang.Object r1 = r1.get(r0)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r2 = 4
            java.lang.Object[] r3 = new java.lang.Object[r2]
            int[] r2 = new int[r6]
            r3[r6] = r2
            int[] r4 = new int[r6]
            r7 = 2
            r3[r7] = r4
            int[] r4 = new int[r6]
            r7 = 3
            r3[r7] = r4
            r8 = r1[r6]
            int[] r8 = (int[]) r8
            r8 = r8[r5]
            r9 = r1[r7]
            int[] r9 = (int[]) r9
            r7 = r9[r5]
            r1 = r1[r5]
            java.lang.String[] r1 = (java.lang.String[]) r1
            int[] r2 = (int[]) r2
            r2[r5] = r8
            int[] r4 = (int[]) r4
            r4[r5] = r7
            r3[r5] = r1
            long r1 = android.os.SystemClock.elapsedRealtime()
            int r2 = (int) r1
            r1 = -309921120(0xffffffffed86faa0, float:-5.221747E27)
            r4 = r1 | r2
            int r4 = ~r4
            r7 = -1027407969(0xffffffffc2c2ff9f, float:-97.49926)
            r4 = r4 | r7
            r7 = -964(0xfffffffffffffc3c, float:NaN)
            int r4 = r4 * -964
            r8 = 1169740343(0x45b8d237, float:5914.277)
            int r4 = r4 + r8
            int r2 = ~r2
            r1 = r1 | r2
            int r1 = ~r1
            r2 = 37750047(0x240051f, float:1.4107402E-37)
            r1 = r1 | r2
            r2 = 2044476447(0x79dc3c1f, float:1.4294059E35)
            int r1 = android.support.v4.media.session.h.k(r1, r7, r4, r2)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r4 = r3[r2]
            int[] r4 = (int[]) r4
            r4[r5] = r1
        L_0x013b:
            r1 = 3
            goto L_0x02ac
        L_0x013e:
            r7 = 109(0x6d, float:1.53E-43)
            int[] r7 = new int[]{r4, r3, r7, r5}
            java.lang.Object[] r8 = new java.lang.Object[r6]
            java.lang.String r9 = "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001"
            af(r6, r9, r7, r8)
            r7 = r8[r5]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Class r7 = java.lang.Class.forName(r7)
            r8 = 53
            r9 = 10
            int[] r8 = new int[]{r8, r3, r5, r9}
            java.lang.Object[] r9 = new java.lang.Object[r6]
            java.lang.String r11 = "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001"
            af(r5, r11, r8, r9)
            r8 = r9[r5]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Class[] r9 = new java.lang.Class[r6]
            java.lang.Class<java.lang.Object> r11 = java.lang.Object.class
            r9[r5] = r11
            java.lang.reflect.Method r7 = r7.getMethod(r8, r9)
            java.lang.Object[] r8 = new java.lang.Object[r6]
            r8[r5] = r26
            java.lang.Object r7 = r7.invoke(r0, r8)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r8 = 3
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x01df }
            r8 = 2044476447(0x79dc3c1f, float:1.4294059E35)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x01df }
            r11 = 2
            r9[r11] = r8     // Catch:{ all -> 0x01df }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x01df }
            r9[r6] = r8     // Catch:{ all -> 0x01df }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x01df }
            r9[r5] = r7     // Catch:{ all -> 0x01df }
            r7 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x01df }
            if (r7 != 0) goto L_0x01e2
            int r7 = android.text.TextUtils.indexOf(r10, r10, r5, r5)     // Catch:{ all -> 0x01df }
            int r19 = r7 + 24
            int r7 = android.text.TextUtils.getOffsetAfter(r10, r5)     // Catch:{ all -> 0x01df }
            char r7 = (char) r7     // Catch:{ all -> 0x01df }
            int r8 = android.graphics.Color.alpha(r5)     // Catch:{ all -> 0x01df }
            int r8 = r8 + 617
            byte r11 = (byte) r5     // Catch:{ all -> 0x01df }
            int r12 = r11 + -1
            byte r12 = (byte) r12     // Catch:{ all -> 0x01df }
            int r4 = r12 + 1
            byte r4 = (byte) r4     // Catch:{ all -> 0x01df }
            java.lang.Object[] r15 = new java.lang.Object[r6]     // Catch:{ all -> 0x01df }
            ad(r11, r12, r4, r15)     // Catch:{ all -> 0x01df }
            r4 = r15[r5]     // Catch:{ all -> 0x01df }
            r24 = r4
            java.lang.String r24 = (java.lang.String) r24     // Catch:{ all -> 0x01df }
            r4 = 3
            java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x01df }
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch:{ all -> 0x01df }
            r11[r5] = r4     // Catch:{ all -> 0x01df }
            r11[r6] = r4     // Catch:{ all -> 0x01df }
            r12 = 2
            r11[r12] = r4     // Catch:{ all -> 0x01df }
            r22 = 89278354(0x5524792, float:9.887298E-36)
            r23 = 0
            r20 = r7
            r21 = r8
            r25 = r11
            java.lang.Object r7 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x01df }
            goto L_0x01e2
        L_0x01df:
            r0 = move-exception
            goto L_0x0352
        L_0x01e2:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x01df }
            java.lang.Object r4 = r7.invoke(r0, r9)     // Catch:{ all -> 0x01df }
            java.lang.Object[] r4 = (java.lang.Object[]) r4     // Catch:{ all -> 0x01df }
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r14)
            if (r7 != 0) goto L_0x0227
            int r7 = android.graphics.Color.argb(r5, r5, r5, r5)
            int r19 = 24 - r7
            r7 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r10, r7)
            int r8 = r8 + r6
            char r7 = (char) r8
            int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r3 = r8 >> 16
            int r3 = r3 + 617
            byte r8 = (byte) r5
            int r9 = r8 + -1
            byte r9 = (byte) r9
            int r11 = r9 + 1
            byte r11 = (byte) r11
            java.lang.Object[] r12 = new java.lang.Object[r6]
            ad(r8, r9, r11, r12)
            r8 = r12[r5]
            r24 = r8
            java.lang.String r24 = (java.lang.String) r24
            r25 = 0
            r22 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r23 = 0
            r20 = r7
            r21 = r3
            java.lang.Object r7 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)
        L_0x0227:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r7.set(r0, r4)
            int[] r3 = new int[]{r5, r13, r5, r5}     // Catch:{ Exception -> 0x034c }
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x034c }
            af(r6, r1, r3, r7)     // Catch:{ Exception -> 0x034c }
            r1 = r7[r5]     // Catch:{ Exception -> 0x034c }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x034c }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ Exception -> 0x034c }
            r3 = 12
            r7 = 15
            r8 = 37
            int[] r3 = new int[]{r13, r7, r8, r3}     // Catch:{ Exception -> 0x034c }
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x034c }
            af(r5, r2, r3, r7)     // Catch:{ Exception -> 0x034c }
            r2 = r7[r5]     // Catch:{ Exception -> 0x034c }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x034c }
            java.lang.Class[] r3 = new java.lang.Class[r5]     // Catch:{ Exception -> 0x034c }
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r3)     // Catch:{ Exception -> 0x034c }
            java.lang.Object[] r2 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x034c }
            java.lang.Object r1 = r1.invoke(r0, r2)     // Catch:{ Exception -> 0x034c }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ Exception -> 0x034c }
            long r1 = r1.longValue()     // Catch:{ Exception -> 0x034c }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x02a4
            r3 = 48
            int r2 = android.text.TextUtils.indexOf(r10, r3)
            int r7 = r2 + 25
            long r2 = android.os.SystemClock.elapsedRealtimeNanos()
            r8 = 0
            r10 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r11 = 0
            int r12 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            int r2 = 1 - r12
            char r8 = (char) r2
            r2 = 0
            float r3 = android.util.TypedValue.complexToFraction(r5, r2, r2)
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            int r9 = 617 - r2
            byte r2 = (byte) r6
            int r3 = -r2
            byte r3 = (byte) r3
            int r12 = r3 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r6]
            ad(r2, r3, r12, r13)
            r2 = r13[r5]
            r12 = r2
            java.lang.String r12 = (java.lang.String) r12
            r13 = 0
            java.lang.Object r2 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)
        L_0x02a4:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r2.set(r0, r1)
            r3 = r4
            goto L_0x013b
        L_0x02ac:
            r2 = r3[r1]
            int[] r2 = (int[]) r2
            r1 = r2[r5]
            r2 = r3[r6]
            int[] r2 = (int[]) r2
            r2 = r2[r5]
            if (r2 != r1) goto L_0x0336
            int r0 = f10487X
            int r0 = r0 + 83
            int r0 = r0 % 128
            f10483T = r0
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int[] r1 = new int[r6]
            r0[r6] = r1
            int[] r2 = new int[r6]
            r4 = 2
            r0[r4] = r2
            int[] r2 = new int[r6]
            r7 = 3
            r0[r7] = r2
            r8 = r3[r4]
            int[] r8 = (int[]) r8
            r4 = r8[r5]
            r6 = r3[r6]
            int[] r6 = (int[]) r6
            r6 = r6[r5]
            r7 = r3[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r5]
            r3 = r3[r5]
            java.lang.String[] r3 = (java.lang.String[]) r3
            int[] r1 = (int[]) r1
            r1[r5] = r6
            int[] r2 = (int[]) r2
            r2[r5] = r7
            r0[r5] = r3
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            long r1 = r1.freeMemory()
            int r2 = (int) r1
            int r1 = ~r2
            r3 = 1068758399(0x3fb3f57f, float:1.4059294)
            r6 = r1 | r3
            int r3 = ~r6
            r6 = 268570688(0x10021040, float:2.5650498E-29)
            r3 = r3 | r6
            r6 = 220(0xdc, float:3.08E-43)
            int r3 = r3 * 220
            r6 = 599327811(0x23b90443, float:2.0059545E-17)
            int r3 = r3 + r6
            r6 = 318935404(0x1302916c, float:1.6480005E-27)
            r1 = r1 | r6
            int r1 = ~r1
            r6 = 1018393683(0x3cb37453, float:0.021906054)
            r1 = r1 | r6
            int r1 = r1 * -440
            int r1 = r1 + r3
            r3 = 1068758399(0x3fb3f57f, float:1.4059294)
            r2 = r2 | r3
            r3 = 220(0xdc, float:3.08E-43)
            int r1 = android.support.v4.media.session.h.k(r2, r3, r1, r4)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r5] = r1
            return
        L_0x0336:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = r3[r5]
            java.lang.String[] r2 = (java.lang.String[]) r2
            if (r2 == 0) goto L_0x034b
        L_0x0341:
            int r3 = r2.length
            if (r5 >= r3) goto L_0x034b
            r3 = r2[r5]
            r1.add(r3)
            int r5 = r5 + r6
            goto L_0x0341
        L_0x034b:
            throw r0
        L_0x034c:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x0352:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0359
            throw r1
        L_0x0359:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.w():void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x02c6  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0335  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void x() {
        /*
            r28 = this;
            r2 = 1977515802(0x75de7f1a, float:5.6409562E32)
            r5 = 0
            r6 = 1
            r7 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r7)
            java.lang.String r9 = ""
            if (r8 != 0) goto L_0x003f
            float r8 = android.util.TypedValue.complexToFloat(r5)
            r10 = 0
            r14 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r15 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            int r11 = r8 + 24
            int r8 = android.text.TextUtils.getTrimmedLength(r9)
            char r12 = (char) r8
            int r8 = android.graphics.Color.blue(r5)
            int r13 = r8 + 617
            byte r8 = (byte) r6
            int r10 = -r8
            byte r10 = (byte) r10
            int r7 = r10 + 1
            byte r7 = (byte) r7
            java.lang.Object[] r0 = new java.lang.Object[r6]
            ad(r8, r10, r7, r0)
            r0 = r0[r5]
            r16 = r0
            java.lang.String r16 = (java.lang.String) r16
            r17 = 0
            java.lang.Object r8 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)
        L_0x003f:
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8
            r0 = 0
            long r7 = r8.getLong(r0)
            r10 = -1
            r12 = 12
            r13 = 15
            java.lang.String r14 = "\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001"
            java.lang.String r15 = "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001"
            r1 = 4
            r4 = 37
            r3 = 22
            int r18 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r18 == 0) goto L_0x0149
            r10 = 1946(0x79a, double:9.615E-321)
            long r7 = r7 + r10
            int[] r10 = new int[]{r5, r3, r5, r5}
            java.lang.Object[] r11 = new java.lang.Object[r6]
            af(r6, r15, r10, r11)
            r10 = r11[r5]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Class r10 = java.lang.Class.forName(r10)
            int[] r11 = new int[]{r3, r13, r4, r12}
            java.lang.Object[] r12 = new java.lang.Object[r6]
            af(r5, r14, r11, r12)
            r11 = r12[r5]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Class[] r12 = new java.lang.Class[r5]
            java.lang.reflect.Method r10 = r10.getDeclaredMethod(r11, r12)
            java.lang.Object[] r11 = new java.lang.Object[r5]
            java.lang.Object r10 = r10.invoke(r0, r11)
            java.lang.Long r10 = (java.lang.Long) r10
            long r10 = r10.longValue()
            int r12 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r12 < 0) goto L_0x0149
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x00ce
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r2 = r2 >> 24
            int r18 = 24 - r2
            r2 = 48
            int r2 = android.text.TextUtils.indexOf(r9, r2, r5, r5)
            int r2 = -1 - r2
            char r2 = (char) r2
            int r3 = android.graphics.Color.red(r5)
            int r3 = 617 - r3
            byte r4 = (byte) r5
            int r7 = r4 + -1
            byte r7 = (byte) r7
            int r8 = r7 + 1
            byte r8 = (byte) r8
            java.lang.Object[] r9 = new java.lang.Object[r6]
            ad(r4, r7, r8, r9)
            r4 = r9[r5]
            r23 = r4
            java.lang.String r23 = (java.lang.String) r23
            r24 = 0
            r21 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r22 = 0
            r19 = r2
            r20 = r3
            java.lang.Object r2 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)
        L_0x00ce:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            java.lang.Object r2 = r2.get(r0)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Object[] r3 = new java.lang.Object[r1]
            int[] r4 = new int[r6]
            r3[r6] = r4
            int[] r7 = new int[r6]
            r8 = 2
            r3[r8] = r7
            int[] r7 = new int[r6]
            r8 = 3
            r3[r8] = r7
            r9 = r2[r6]
            int[] r9 = (int[]) r9
            r9 = r9[r5]
            r10 = r2[r8]
            int[] r10 = (int[]) r10
            r8 = r10[r5]
            r2 = r2[r5]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r4 = (int[]) r4
            r4[r5] = r9
            int[] r7 = (int[]) r7
            r7[r5] = r8
            r3[r5] = r2
            int r2 = java.lang.System.identityHashCode(r28)
            int r2 = ~r2
            r4 = 761111226(0x2d5da2ba, float:1.2598528E-11)
            r4 = r4 | r2
            r7 = 794682303(0x2f5de3bf, float:2.0180745E-10)
            r7 = r7 | r2
            int r7 = ~r7
            r8 = 52
            int r7 = r7 * 52
            r8 = 312808699(0x12a514fb, float:1.0418136E-27)
            int r7 = r7 + r8
            r8 = -576217862(0xffffffffdda79cfa, float:-1.5097254E18)
            r8 = r8 | r2
            int r8 = ~r8
            r9 = 33571077(0x2004105, float:9.422614E-38)
            r8 = r8 | r9
            int r4 = ~r4
            r4 = r4 | r8
            int r4 = r4 * -52
            int r4 = r4 + r7
            r7 = -761111227(0xffffffffd2a25d45, float:-3.48674753E11)
            r2 = r2 | r7
            int r2 = ~r2
            r7 = 218464442(0xd0580ba, float:4.113874E-31)
            r2 = r2 | r7
            r7 = 52
            r8 = 209700758(0xc7fc796, float:1.9704546E-31)
            int r2 = android.support.v4.media.session.h.k(r2, r7, r4, r8)
            int r4 = r2 << 13
            r2 = r2 ^ r4
            int r4 = r2 >>> 17
            r2 = r2 ^ r4
            int r4 = r2 << 5
            r2 = r2 ^ r4
            r4 = 2
            r7 = r3[r4]
            int[] r7 = (int[]) r7
            r7[r5] = r2
        L_0x0146:
            r1 = 3
            goto L_0x02b8
        L_0x0149:
            r7 = 109(0x6d, float:1.53E-43)
            r8 = 16
            int[] r7 = new int[]{r4, r8, r7, r5}
            java.lang.Object[] r10 = new java.lang.Object[r6]
            java.lang.String r11 = "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001"
            af(r6, r11, r7, r10)
            r7 = r10[r5]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Class r7 = java.lang.Class.forName(r7)
            r10 = 53
            r11 = 10
            int[] r10 = new int[]{r10, r8, r5, r11}
            java.lang.Object[] r11 = new java.lang.Object[r6]
            java.lang.String r12 = "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001"
            af(r5, r12, r10, r11)
            r10 = r11[r5]
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Class[] r11 = new java.lang.Class[r6]
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            r11[r5] = r12
            java.lang.reflect.Method r7 = r7.getMethod(r10, r11)
            java.lang.Object[] r10 = new java.lang.Object[r6]
            r10[r5] = r28
            java.lang.Object r7 = r7.invoke(r0, r10)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r10 = 3
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x01f0 }
            r10 = 209700758(0xc7fc796, float:1.9704546E-31)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x01f0 }
            r12 = 2
            r11[r12] = r10     // Catch:{ all -> 0x01f0 }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x01f0 }
            r11[r6] = r10     // Catch:{ all -> 0x01f0 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x01f0 }
            r11[r5] = r7     // Catch:{ all -> 0x01f0 }
            r7 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x01f0 }
            r19 = 0
            if (r7 != 0) goto L_0x01f3
            int r7 = android.view.KeyEvent.keyCodeFromString(r9)     // Catch:{ all -> 0x01f0 }
            int r21 = 24 - r7
            int r7 = android.graphics.Color.alpha(r5)     // Catch:{ all -> 0x01f0 }
            char r7 = (char) r7     // Catch:{ all -> 0x01f0 }
            long r9 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x01f0 }
            int r12 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            int r9 = r12 + 617
            byte r10 = (byte) r5     // Catch:{ all -> 0x01f0 }
            int r12 = r10 + -1
            byte r12 = (byte) r12     // Catch:{ all -> 0x01f0 }
            int r1 = r12 + 1
            byte r1 = (byte) r1     // Catch:{ all -> 0x01f0 }
            java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch:{ all -> 0x01f0 }
            ad(r10, r12, r1, r4)     // Catch:{ all -> 0x01f0 }
            r1 = r4[r5]     // Catch:{ all -> 0x01f0 }
            r26 = r1
            java.lang.String r26 = (java.lang.String) r26     // Catch:{ all -> 0x01f0 }
            r1 = 3
            java.lang.Class[] r4 = new java.lang.Class[r1]     // Catch:{ all -> 0x01f0 }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x01f0 }
            r4[r5] = r1     // Catch:{ all -> 0x01f0 }
            r4[r6] = r1     // Catch:{ all -> 0x01f0 }
            r10 = 2
            r4[r10] = r1     // Catch:{ all -> 0x01f0 }
            r24 = 89278354(0x5524792, float:9.887298E-36)
            r25 = 0
            r22 = r7
            r23 = r9
            r27 = r4
            java.lang.Object r7 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x01f0 }
            goto L_0x01f3
        L_0x01f0:
            r0 = move-exception
            goto L_0x03ed
        L_0x01f3:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x01f0 }
            java.lang.Object r1 = r7.invoke(r0, r11)     // Catch:{ all -> 0x01f0 }
            java.lang.Object[] r1 = (java.lang.Object[]) r1     // Catch:{ all -> 0x01f0 }
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)
            if (r2 != 0) goto L_0x023c
            int r2 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r2 = r2 >> r8
            int r21 = r2 + 24
            long r7 = android.os.SystemClock.elapsedRealtime()
            r24 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r25 = 0
            int r2 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            int r2 = r2 + -1
            char r2 = (char) r2
            int r4 = android.os.Process.getThreadPriority(r5)
            int r4 = r4 + 20
            int r4 = r4 >> 6
            int r4 = 617 - r4
            byte r7 = (byte) r5
            int r8 = r7 + -1
            byte r8 = (byte) r8
            int r9 = r8 + 1
            byte r9 = (byte) r9
            java.lang.Object[] r10 = new java.lang.Object[r6]
            ad(r7, r8, r9, r10)
            r7 = r10[r5]
            r26 = r7
            java.lang.String r26 = (java.lang.String) r26
            r27 = 0
            r22 = r2
            r23 = r4
            java.lang.Object r2 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
        L_0x023c:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            r2.set(r0, r1)
            int[] r2 = new int[]{r5, r3, r5, r5}     // Catch:{ Exception -> 0x03e7 }
            java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x03e7 }
            af(r6, r15, r2, r4)     // Catch:{ Exception -> 0x03e7 }
            r2 = r4[r5]     // Catch:{ Exception -> 0x03e7 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x03e7 }
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ Exception -> 0x03e7 }
            r4 = 12
            r7 = 37
            int[] r3 = new int[]{r3, r13, r7, r4}     // Catch:{ Exception -> 0x03e7 }
            java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch:{ Exception -> 0x03e7 }
            af(r5, r14, r3, r4)     // Catch:{ Exception -> 0x03e7 }
            r3 = r4[r5]     // Catch:{ Exception -> 0x03e7 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x03e7 }
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch:{ Exception -> 0x03e7 }
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r4)     // Catch:{ Exception -> 0x03e7 }
            java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x03e7 }
            java.lang.Object r2 = r2.invoke(r0, r3)     // Catch:{ Exception -> 0x03e7 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ Exception -> 0x03e7 }
            long r2 = r2.longValue()     // Catch:{ Exception -> 0x03e7 }
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r3 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)
            if (r3 != 0) goto L_0x02b0
            int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r3 = r3 >> 24
            int r7 = r3 + 24
            int r3 = android.graphics.Color.argb(r5, r5, r5, r5)
            char r8 = (char) r3
            long r3 = android.os.SystemClock.elapsedRealtime()
            r10 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r11 = 0
            int r9 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            int r9 = r9 + 616
            byte r3 = (byte) r6
            int r4 = -r3
            byte r4 = (byte) r4
            int r12 = r4 + 1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r6]
            ad(r3, r4, r12, r13)
            r3 = r13[r5]
            r12 = r3
            java.lang.String r12 = (java.lang.String) r12
            r13 = 0
            java.lang.Object r3 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)
        L_0x02b0:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3
            r3.set(r0, r2)
            r3 = r1
            goto L_0x0146
        L_0x02b8:
            r2 = r3[r1]
            int[] r2 = (int[]) r2
            r1 = r2[r5]
            r2 = r3[r6]
            int[] r2 = (int[]) r2
            r2 = r2[r5]
            if (r2 != r1) goto L_0x0335
            r1 = 4
            java.lang.Object[] r0 = new java.lang.Object[r1]
            int[] r1 = new int[r6]
            r0[r6] = r1
            int[] r2 = new int[r6]
            r4 = 2
            r0[r4] = r2
            int[] r2 = new int[r6]
            r7 = 3
            r0[r7] = r2
            r8 = r3[r4]
            int[] r8 = (int[]) r8
            r4 = r8[r5]
            r6 = r3[r6]
            int[] r6 = (int[]) r6
            r6 = r6[r5]
            r7 = r3[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r5]
            r3 = r3[r5]
            java.lang.String[] r3 = (java.lang.String[]) r3
            int[] r1 = (int[]) r1
            r1[r5] = r6
            int[] r2 = (int[]) r2
            r2[r5] = r7
            r0[r5] = r3
            int r1 = java.lang.System.identityHashCode(r28)
            int r1 = ~r1
            r2 = -797080690(0xffffffffd07d838e, float:-1.70130289E10)
            r2 = r2 | r1
            r3 = -260076594(0xfffffffff07f8bce, float:-3.1635076E29)
            r3 = r3 | r1
            int r3 = ~r3
            r6 = -540248399(0xffffffffdfcc76b1, float:-2.9466316E19)
            r6 = r6 | r1
            r7 = -3244303(0xffffffffffce7ef1, float:NaN)
            r1 = r1 | r7
            int r1 = ~r1
            r1 = r1 | r3
            int r1 = r1 * -184
            r3 = 81912951(0x4e1e477, float:5.3107058E-36)
            int r1 = r1 + r3
            r3 = 537004096(0x20020840, float:1.1014158E-19)
            int r2 = ~r2
            r2 = r2 | r3
            int r3 = ~r6
            r2 = r2 | r3
            int r2 = r2 * 184
            int r2 = r2 + r1
            r1 = 1230910280(0x495e3348, float:910132.5)
            int r2 = r2 + r1
            int r2 = r2 + r4
            int r1 = r2 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r5] = r1
            return
        L_0x0335:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4 = r3[r5]
            java.lang.String[] r4 = (java.lang.String[]) r4
            if (r4 == 0) goto L_0x0359
            int r7 = f10487X
            int r7 = r7 + 113
            int r7 = r7 % 128
            f10483T = r7
            int r7 = r7 + 107
            int r7 = r7 % 128
            f10487X = r7
            r7 = 0
        L_0x034f:
            int r8 = r4.length
            if (r7 >= r8) goto L_0x0359
            r8 = r4[r7]
            r1.add(r8)
            int r7 = r7 + r6
            goto L_0x034f
        L_0x0359:
            int r1 = r2 + -1
            int r1 = r1 * r2
            r4 = 2
            int r1 = r1 % r4
            int r2 = r2 / r1
            android.widget.Toast r0 = android.widget.Toast.makeText(r0, r2, r5)
            r0.show()
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int[] r1 = new int[r6]
            r0[r6] = r1
            int[] r2 = new int[r6]
            r0[r4] = r2
            int[] r2 = new int[r6]
            r7 = 3
            r0[r7] = r2
            r8 = r3[r4]
            int[] r8 = (int[]) r8
            r4 = r8[r5]
            r6 = r3[r6]
            int[] r6 = (int[]) r6
            r6 = r6[r5]
            r7 = r3[r7]
            int[] r7 = (int[]) r7
            r7 = r7[r5]
            r3 = r3[r5]
            java.lang.String[] r3 = (java.lang.String[]) r3
            int[] r1 = (int[]) r1
            r1[r5] = r6
            int[] r2 = (int[]) r2
            r2[r5] = r7
            r0[r5] = r3
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            long r1 = r1.freeMemory()
            int r2 = (int) r1
            int r1 = ~r2
            r3 = 411062045(0x18804f1d, float:3.316711E-24)
            r3 = r3 | r1
            int r3 = r3 * -757
            r6 = -2125797002(0xffffffff814ae976, float:-3.726904E-38)
            int r3 = r3 + r6
            r6 = -657830051(0xffffffffd8ca4f5d, float:-1.77953769E15)
            r6 = r6 | r2
            int r6 = ~r6
            int r6 = r6 * 1514
            int r6 = r6 + r3
            r3 = -926267043(0xffffffffc8ca495d, float:-414282.9)
            r1 = r1 | r3
            int r1 = ~r1
            r3 = 268436992(0x10000600, float:2.524817E-29)
            r1 = r1 | r3
            r3 = 1068892095(0x3fb5ffbf, float:1.4218673)
            r2 = r2 | r3
            int r2 = ~r2
            r1 = r1 | r2
            r2 = 757(0x2f5, float:1.061E-42)
            int r1 = android.support.v4.media.session.h.k(r1, r2, r6, r4)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r5] = r1
            int r0 = f10483T
            int r0 = r0 + 125
            int r1 = r0 % 128
            f10487X = r1
            int r0 = r0 % r2
            if (r0 != 0) goto L_0x03e6
            r0 = 46
            int r0 = r0 / r5
        L_0x03e6:
            return
        L_0x03e7:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x03ed:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x03f4
            throw r1
        L_0x03f4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.x():void");
    }

    public final void b() {
        int i6 = f10487X;
        f10483T = (i6 + 23) % 128;
        ab abVar = this.f10498a;
        if (abVar == null) {
            f10483T = (i6 + 103) % 128;
        } else {
            abVar.c();
        }
    }

    public final void f() {
        int i6 = (f10487X + 91) % 128;
        f10483T = i6;
        ab abVar = this.f10498a;
        if (abVar != null) {
            f10487X = (i6 + 123) % 128;
            abVar.f();
        }
        f10487X = (f10483T + 23) % 128;
    }

    public final e i() {
        int i6 = f10483T + 49;
        f10487X = i6 % 128;
        if (i6 % 2 != 0) {
            return this.f10515u;
        }
        throw null;
    }

    public final synchronized void j() {
        boolean z9;
        db.d(D());
        synchronized (this.x) {
            try {
                c cVar = this.f10518y;
                if (!(cVar == c.PRE_SESSION || cVar == c.PROCESSING)) {
                    if (cVar != c.WAITING_TO_FINISH) {
                        z9 = false;
                    }
                }
                this.f10518y = c.FINISHED;
                z9 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z9) {
            cp.h(true);
        }
    }

    public final synchronized void k() {
        synchronized (this) {
            synchronized (this.x) {
                try {
                    c cVar = this.f10518y;
                    if (cVar != c.PROCESSING) {
                        if (cVar == c.WAITING_TO_FINISH) {
                        }
                    }
                    this.f10518y = c.FINISHED;
                } catch (Throwable th) {
                    throw th;
                }
            }
            db.d(D());
            z();
            int a3 = bu.AnonymousClass1.a();
            int a7 = bu.AnonymousClass1.a();
            int b9 = at.b();
            d(bu.AnonymousClass1.a(), a3, -332282558, a7, 332282567, b9, new Object[]{this});
            d(FaceTecSize.e(), gd.AnonymousClass4.a(), 1687556829, FaceTecSize.e(), -1687556829, bu.AnonymousClass1.a(), new Object[0]);
            this.f10503h.clear();
            this.f10504i.clear();
        }
    }

    public final co l() {
        Object[] objArr = {this};
        return (co) d(om.c(), ff.AnonymousClass2.d(), -469389667, fm.AnonymousClass4.d(), 469389675, gd.AnonymousClass29.a(), objArr);
    }

    public final void m() {
        synchronized (this.x) {
            try {
                c cVar = this.f10518y;
                if (!(cVar == c.PRE_SESSION || cVar == c.PROCESSING)) {
                    if (cVar == c.ID_SCAN) {
                    }
                }
                this.f10518y = c.WAITING_TO_FINISH;
            } catch (Throwable th) {
                throw th;
            }
        }
        z();
        ArrayList<WeakReference<d>> arrayList = this.f10503h;
        try {
            byte[] bArr = f10489Z;
            short s3 = (short) 66;
            Object[] objArr = new Object[1];
            ag((byte) bArr[219], (short) (-bArr[191]), s3, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            short s9 = (short) bArr[28];
            Object[] objArr2 = new Object[1];
            ag((byte) (bArr[1199] + 1), s9, (short) (s9 | 35), objArr2);
            cls.getMethod((String) objArr2[0], (Class[]) null).invoke(arrayList, (Object[]) null);
            ArrayList<WeakReference<a>> arrayList2 = this.f10504i;
            Object[] objArr3 = new Object[1];
            ag((byte) bArr[219], (short) (-bArr[191]), s3, objArr3);
            Class<?> cls2 = Class.forName((String) objArr3[0]);
            short s10 = (short) bArr[28];
            Object[] objArr4 = new Object[1];
            ag((byte) (bArr[1199] + 1), s10, (short) (s10 | 35), objArr4);
            cls2.getMethod((String) objArr4[0], (Class[]) null).invoke(arrayList2, (Object[]) null);
            ArrayList<WeakReference<b>> arrayList3 = this.f10502g;
            Object[] objArr5 = new Object[1];
            ag((byte) bArr[219], (short) (-bArr[191]), s3, objArr5);
            Class<?> cls3 = Class.forName((String) objArr5[0]);
            short s11 = (short) bArr[28];
            Object[] objArr6 = new Object[1];
            ag((byte) (bArr[1199] + 1), s11, (short) (s11 | 35), objArr6);
            cls3.getMethod((String) objArr6[0], (Class[]) null).invoke(arrayList3, (Object[]) null);
            ExecutorService executorService = this.f10501f;
            short s12 = (short) (-bArr[238]);
            Object[] objArr7 = new Object[1];
            ag((byte) bArr[219], s12, (short) s12, objArr7);
            Class<?> cls4 = Class.forName((String) objArr7[0]);
            Object[] objArr8 = new Object[1];
            ag((byte) (-bArr[215]), (short) bArr[13], (short) bArr[33], objArr8);
            cls4.getMethod((String) objArr8[0], (Class[]) null).invoke(executorService, (Object[]) null);
            ExecutorService executorService2 = this.f10509o;
            short s13 = (short) (-bArr[238]);
            Object[] objArr9 = new Object[1];
            ag((byte) bArr[219], s13, (short) s13, objArr9);
            Class<?> cls5 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            ag((byte) (-bArr[215]), (short) bArr[13], (short) bArr[33], objArr10);
            cls5.getMethod((String) objArr10[0], (Class[]) null).invoke(executorService2, (Object[]) null);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final cv o() {
        cv cvVar;
        int i6 = f10483T + 71;
        f10487X = i6 % 128;
        if (i6 % 2 == 0) {
            cvVar = cp.h();
            this.f10513s = cvVar;
            int i9 = 71 / 0;
        } else {
            cvVar = cp.h();
            this.f10513s = cvVar;
        }
        int i10 = f10483T + 45;
        f10487X = i10 % 128;
        if (i10 % 2 != 0) {
            return cvVar;
        }
        throw null;
    }

    public final ci s() {
        f10483T = (f10487X + 125) % 128;
        ci s3 = cp.s();
        this.f10506l = s3;
        f10487X = (f10483T + 5) % 128;
        return s3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001a, code lost:
        if (r7.f10492A != null) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001c, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001d, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001e, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0020, code lost:
        r2 = new java.util.Date().getTime() - r7.f10492A.getTime();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0030, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0036, code lost:
        if (r2 <= 615000) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0038, code lost:
        com.facetec.sdk.C0493o.d(new java.lang.Throwable("Phoenix hang was detected"));
        r7.b(false);
        r7.f10507m = com.facetec.sdk.cm.f10566d;
        r7.J();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x004c, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004e, code lost:
        throw r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0015, code lost:
        r1 = r7.f10519z;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
        monitor-enter(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object i(java.lang.Object[] r7) {
        /*
            r0 = 0
            r7 = r7[r0]
            com.facetec.sdk.ch r7 = (com.facetec.sdk.ch) r7
            java.lang.Object r1 = r7.x
            monitor-enter(r1)
            com.facetec.sdk.ch$c r2 = r7.f10518y     // Catch:{ all -> 0x004f }
            com.facetec.sdk.ch$c r3 = com.facetec.sdk.ch.c.FINISHED     // Catch:{ all -> 0x004f }
            r4 = 0
            if (r2 == r3) goto L_0x0051
            com.facetec.sdk.ch$c r3 = com.facetec.sdk.ch.c.WAITING_TO_FINISH     // Catch:{ all -> 0x004f }
            if (r2 != r3) goto L_0x0014
            goto L_0x0051
        L_0x0014:
            monitor-exit(r1)
            java.util.Timer r1 = r7.f10519z
            monitor-enter(r1)
            java.util.Date r2 = r7.f10492A     // Catch:{ all -> 0x001e }
            if (r2 != 0) goto L_0x0020
            monitor-exit(r1)     // Catch:{ all -> 0x001e }
            return r4
        L_0x001e:
            r7 = move-exception
            goto L_0x004d
        L_0x0020:
            java.util.Date r2 = new java.util.Date     // Catch:{ all -> 0x001e }
            r2.<init>()     // Catch:{ all -> 0x001e }
            long r2 = r2.getTime()     // Catch:{ all -> 0x001e }
            java.util.Date r5 = r7.f10492A     // Catch:{ all -> 0x001e }
            long r5 = r5.getTime()     // Catch:{ all -> 0x001e }
            long r2 = r2 - r5
            monitor-exit(r1)     // Catch:{ all -> 0x001e }
            r5 = 615000(0x96258, double:3.038504E-318)
            int r1 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r1 <= 0) goto L_0x004c
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r2 = "Phoenix hang was detected"
            r1.<init>(r2)
            com.facetec.sdk.C0493o.d(r1)
            r7.b((boolean) r0)
            com.facetec.sdk.cm r0 = com.facetec.sdk.cm.PROCESSING_COMPLETE_TIMED_OUT
            r7.f10507m = r0
            r7.J()
        L_0x004c:
            return r4
        L_0x004d:
            monitor-exit(r1)
            throw r7
        L_0x004f:
            r7 = move-exception
            goto L_0x0053
        L_0x0051:
            monitor-exit(r1)     // Catch:{ all -> 0x004f }
            return r4
        L_0x0053:
            monitor-exit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.i(java.lang.Object[]):java.lang.Object");
    }

    public final synchronized void b(d dVar) {
        f10487X = (f10483T + 1) % 128;
        a(dVar, this.f10503h);
        f10487X = (f10483T + 1) % 128;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        ch chVar = objArr[0];
        boolean booleanValue = objArr[1].booleanValue();
        int i6 = f10483T + 113;
        f10487X = i6 % 128;
        if (i6 % 2 != 0) {
            if (!(chVar.f10498a == null || chVar.f10518y == c.ID_SCAN)) {
                int a3 = bu.AnonymousClass1.a();
                int a7 = bu.AnonymousClass1.a();
                int b9 = at.b();
                d(bu.AnonymousClass1.a(), a3, -332282558, a7, 332282567, b9, new Object[]{chVar});
                db.d(new F0(1, chVar, booleanValue));
                f10487X = (f10483T + 99) % 128;
            }
            return null;
        }
        ab abVar = chVar.f10498a;
        throw null;
    }

    public final synchronized void c(b bVar) {
        this.f10502g.add(new WeakReference(bVar));
        f10487X = (f10483T + 11) % 128;
    }

    public final synchronized void h() {
        boolean z9;
        db.d(D());
        synchronized (this.x) {
            try {
                c cVar = this.f10518y;
                if (!(cVar == c.ID_SCAN || cVar == c.PRE_SESSION || cVar == c.PROCESSING)) {
                    if (cVar != c.WAITING_TO_FINISH) {
                        z9 = false;
                    }
                }
                this.f10518y = c.FINISHED;
                z9 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z9) {
            cp.i(false);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(Context context) {
        int i6 = f10487X + 75;
        f10483T = i6 % 128;
        if (i6 % 2 == 0) {
            C0485k.e(context);
            int i9 = f10483T + 89;
            f10487X = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            return;
        }
        C0485k.e(context);
        throw null;
    }

    public final synchronized void b(b bVar) {
        int i6 = f10487X + 41;
        f10483T = i6 % 128;
        if (i6 % 2 == 0) {
            a(bVar, this.f10502g);
        } else {
            a(bVar, this.f10502g);
            throw null;
        }
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        f10483T = (f10487X + 83) % 128;
        co k2 = cp.k();
        objArr[0].f10512r = k2;
        int i6 = f10487X + 77;
        f10483T = i6 % 128;
        if (i6 % 2 == 0) {
            return k2;
        }
        throw null;
    }

    public final synchronized void a(a aVar) {
        f10487X = (f10483T + 69) % 128;
        a(aVar, this.f10504i);
        int i6 = f10483T + 37;
        f10487X = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 41 / 0;
        }
    }

    public final void e() {
        int i6 = f10483T;
        f10487X = (i6 + 59) % 128;
        ab abVar = this.f10498a;
        if (abVar != null) {
            f10487X = (i6 + 107) % 128;
            if (this.f10518y != c.ID_SCAN) {
                abVar.b(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(Context context) {
        if (this.f10494C) {
            f10483T = (f10487X + 9) % 128;
            C0485k.a(context);
            f10487X = (f10483T + 119) % 128;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0040, code lost:
        if (r6 >= 4) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0042, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0043, code lost:
        r1.G();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r3 = new java.lang.Object[1];
        ah(1 - (android.view.ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), "\u0000\u0000\u0000\u0000", (char) (39858 - (android.view.ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (android.view.ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "즴❶녍䮛", "Θ␎쀐ｴ黇ಁ﷣❖ꦣ鉔谟䮛勀춹?", r3);
        r3 = java.lang.Class.forName((java.lang.String) r3[0]);
        r2 = new java.lang.Object[1];
        ah((android.view.ViewConfiguration.getDoubleTapTimeout() >> 16) - 1742123769, "\u0000\u0000\u0000\u0000", (char) ((android.view.ViewConfiguration.getScrollBarSize() >> 8) + 51375), "ߧ⥍꾘뷈", "頚䈬팎ਮ됝梢ⅅ⋹ⵔ係忤쥷?ົ", r2);
        r2 = ((java.lang.Long) r3.getMethod((java.lang.String) r2[0], (java.lang.Class[]) null).invoke((java.lang.Object) null, (java.lang.Object[]) null)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00a6, code lost:
        com.facetec.sdk.cp.j(r4, r2, r5.booleanValue(), r8, r9, r10, true);
        r1.f10513s = com.facetec.sdk.cp.h();
        r1.f10514t = com.facetec.sdk.cp.g();
        r1.f10512r = com.facetec.sdk.cp.k();
        r1.f10510p = (com.facetec.sdk.cn) com.facetec.sdk.cp.c(new java.lang.Object[0], -2087273966, com.facetec.sdk.bl.b.e(), com.facetec.sdk.pq.e(), com.facetec.sdk.pp.a(), com.facetec.sdk.fa.AnonymousClass12.e(), 2087273969);
        r1.L();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00e4, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00e5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00e6, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00ea, code lost:
        if (r1 != null) goto L_0x00ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00ec, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00ed, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003b, code lost:
        r6 = r1.f10517w + 1;
        r1.f10517w = r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object c(java.lang.Object[] r19) {
        /*
            r0 = 0
            r1 = r19[r0]
            com.facetec.sdk.ch r1 = (com.facetec.sdk.ch) r1
            r2 = 1
            r3 = r19[r2]
            r4 = r3
            byte[] r4 = (byte[]) r4
            r3 = 2
            r3 = r19[r3]
            java.lang.Number r3 = (java.lang.Number) r3
            int r8 = r3.intValue()
            r3 = 3
            r3 = r19[r3]
            java.lang.Number r3 = (java.lang.Number) r3
            int r9 = r3.intValue()
            r3 = 4
            r5 = r19[r3]
            java.lang.Number r5 = (java.lang.Number) r5
            int r10 = r5.intValue()
            r5 = 5
            r5 = r19[r5]
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            java.lang.Object r6 = r1.x
            monitor-enter(r6)
            com.facetec.sdk.ch$c r7 = r1.f10518y     // Catch:{ all -> 0x0037 }
            com.facetec.sdk.ch$c r11 = com.facetec.sdk.ch.c.PRE_SESSION     // Catch:{ all -> 0x0037 }
            r12 = 0
            if (r7 == r11) goto L_0x003a
            monitor-exit(r6)     // Catch:{ all -> 0x0037 }
            return r12
        L_0x0037:
            r0 = move-exception
            goto L_0x00ee
        L_0x003a:
            monitor-exit(r6)
            int r6 = r1.f10517w
            int r6 = r6 + r2
            r1.f10517w = r6
            if (r6 >= r3) goto L_0x0043
            return r12
        L_0x0043:
            r1.G()
            long r6 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x00e5 }
            r13 = 0
            int r3 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            int r13 = 1 - r3
            java.lang.String r14 = "\u0000\u0000\u0000\u0000"
            float r3 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x00e5 }
            r6 = 0
            r7 = 39858(0x9bb2, float:5.5853E-41)
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r7 = r7 - r3
            char r15 = (char) r7     // Catch:{ all -> 0x00e5 }
            java.lang.String r16 = "즴❶녍䮛"
            java.lang.String r17 = "Θ␎쀐ｴ黇ಁ﷣❖ꦣ鉔谟䮛勀춹?"
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x00e5 }
            r18 = r3
            ah(r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x00e5 }
            r3 = r3[r0]     // Catch:{ all -> 0x00e5 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x00e5 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x00e5 }
            int r6 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x00e5 }
            int r6 = r6 >> 16
            r7 = -1742123769(0xffffffff98294d07, float:-2.1881627E-24)
            int r13 = r6 + r7
            java.lang.String r14 = "\u0000\u0000\u0000\u0000"
            int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x00e5 }
            int r6 = r6 >> 8
            r7 = 51375(0xc8af, float:7.1992E-41)
            int r6 = r6 + r7
            char r15 = (char) r6     // Catch:{ all -> 0x00e5 }
            java.lang.String r16 = "ߧ⥍꾘뷈"
            java.lang.String r17 = "頚䈬팎ਮ됝梢ⅅ⋹ⵔ係忤쥷?ົ"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x00e5 }
            r18 = r2
            ah(r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x00e5 }
            r2 = r2[r0]     // Catch:{ all -> 0x00e5 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x00e5 }
            java.lang.reflect.Method r2 = r3.getMethod(r2, r12)     // Catch:{ all -> 0x00e5 }
            java.lang.Object r2 = r2.invoke(r12, r12)     // Catch:{ all -> 0x00e5 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x00e5 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x00e5 }
            boolean r7 = r5.booleanValue()
            r11 = 1
            r5 = r2
            com.facetec.sdk.cp.j(r4, r5, r7, r8, r9, r10, r11)
            com.facetec.sdk.cv r2 = com.facetec.sdk.cp.h()
            r1.f10513s = r2
            com.facetec.sdk.cs r2 = com.facetec.sdk.cp.g()
            r1.f10514t = r2
            com.facetec.sdk.co r2 = com.facetec.sdk.cp.k()
            r1.f10512r = r2
            java.lang.Object[] r3 = new java.lang.Object[r0]
            int r5 = com.facetec.sdk.bl.b.e()
            int r7 = com.facetec.sdk.pp.a()
            int r6 = com.facetec.sdk.pq.e()
            int r8 = com.facetec.sdk.fa.AnonymousClass12.e()
            r9 = 2087273969(0x7c6945f1, float:4.844895E36)
            r4 = -2087273966(0xffffffff8396ba12, float:-8.858927E-37)
            java.lang.Object r0 = com.facetec.sdk.cp.c(r3, r4, r5, r6, r7, r8, r9)
            com.facetec.sdk.cn r0 = (com.facetec.sdk.cn) r0
            r1.f10510p = r0
            r1.L()
            return r12
        L_0x00e5:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x00ed
            throw r1
        L_0x00ed:
            throw r0
        L_0x00ee:
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.c(java.lang.Object[]):java.lang.Object");
    }

    private synchronized <T> void a(T t2, ArrayList<WeakReference<T>> arrayList) {
        try {
            Iterator<WeakReference<T>> it = arrayList.iterator();
            while (it.hasNext()) {
                f10483T = (f10487X + 87) % 128;
                if (it.next().get() == t2) {
                    it.remove();
                }
            }
            int i6 = f10487X + 3;
            f10483T = i6 % 128;
            if (i6 % 2 != 0) {
                int i9 = 26 / 0;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public static synchronized void d() {
        synchronized (ch.class) {
            try {
                if (j == null) {
                    f10487X = (f10483T + 5) % 128;
                    cp.b();
                }
                int i6 = f10487X + 71;
                f10483T = i6 % 128;
                if (i6 % 2 != 0) {
                    int i9 = 41 / 0;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final synchronized void b(boolean z9) {
        boolean z10;
        synchronized (this) {
            synchronized (this.x) {
                try {
                    c cVar = this.f10518y;
                    if (cVar != c.PROCESSING) {
                        if (cVar != c.WAITING_TO_FINISH) {
                            z10 = false;
                        }
                    }
                    this.f10518y = c.FINISHED;
                    z10 = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            db.d(D());
            z();
            int a3 = bu.AnonymousClass1.a();
            int a7 = bu.AnonymousClass1.a();
            int b9 = at.b();
            d(bu.AnonymousClass1.a(), a3, -332282558, a7, 332282567, b9, new Object[]{this});
            d(FaceTecSize.e(), gd.AnonymousClass4.a(), 1687556829, FaceTecSize.e(), -1687556829, bu.AnonymousClass1.a(), new Object[0]);
            if (z10) {
                cp.b(z9);
            }
        }
    }

    public final synchronized void e(d dVar) {
        this.f10503h.add(new WeakReference(dVar));
        int i6 = f10487X + 71;
        f10483T = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final synchronized void d(a aVar) {
        this.f10504i.add(new WeakReference(aVar));
        int i6 = f10487X + 49;
        f10483T = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 72 / 0;
        }
    }

    private static void e(Context context) {
        f10487X = (f10483T + 39) % 128;
        cp.L(as.aq, FaceTecSDK.f9401d);
        cp.L(as.ao, FaceTecSDK.f9403f);
        cp.L(as.ar, FaceTecSDK.f9404h);
        cp.O(f10491d);
        cp.R(ap.a());
        cp.P(ap.a(context));
        bu.a();
        cp.J(as.ae, ((PowerManager) context.getSystemService("power")).isPowerSaveMode());
        f10487X = (f10483T + 105) % 128;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final synchronized boolean d(android.content.Context r24, java.lang.String r25) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            r2 = 3
            r3 = 145(0x91, float:2.03E-43)
            r4 = 8
            r5 = 2
            r6 = 0
            r7 = 1
            monitor-enter(r23)
            r1.f10517w = r6     // Catch:{ all -> 0x006a }
            int[] r8 = com.facetec.sdk.ch.AnonymousClass3.f10520c     // Catch:{ all -> 0x006a }
            com.facetec.sdk.ch$c r9 = r1.f10518y     // Catch:{ all -> 0x006a }
            byte[] r10 = f10489Z     // Catch:{ all -> 0x022e }
            r11 = 219(0xdb, float:3.07E-43)
            byte r12 = r10[r11]     // Catch:{ all -> 0x022e }
            byte r12 = (byte) r12     // Catch:{ all -> 0x022e }
            r13 = 25
            byte r13 = r10[r13]     // Catch:{ all -> 0x022e }
            short r13 = (short) r13     // Catch:{ all -> 0x022e }
            int r14 = f10488Y     // Catch:{ all -> 0x022e }
            r15 = r14 & 943(0x3af, float:1.321E-42)
            short r15 = (short) r15     // Catch:{ all -> 0x022e }
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x022e }
            ag(r12, r13, r15, r11)     // Catch:{ all -> 0x022e }
            r11 = r11[r6]     // Catch:{ all -> 0x022e }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x022e }
            java.lang.Class r11 = java.lang.Class.forName(r11)     // Catch:{ all -> 0x022e }
            r12 = 67
            byte r12 = (byte) r12     // Catch:{ all -> 0x022e }
            byte r13 = r10[r4]     // Catch:{ all -> 0x022e }
            short r13 = (short) r13     // Catch:{ all -> 0x022e }
            r15 = r13 | 145(0x91, float:2.03E-43)
            short r15 = (short) r15     // Catch:{ all -> 0x022e }
            java.lang.Object[] r3 = new java.lang.Object[r7]     // Catch:{ all -> 0x022e }
            ag(r12, r13, r15, r3)     // Catch:{ all -> 0x022e }
            r3 = r3[r6]     // Catch:{ all -> 0x022e }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x022e }
            r12 = 0
            java.lang.reflect.Method r3 = r11.getMethod(r3, r12)     // Catch:{ all -> 0x022e }
            java.lang.Object r3 = r3.invoke(r9, r12)     // Catch:{ all -> 0x022e }
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch:{ all -> 0x022e }
            int r3 = r3.intValue()     // Catch:{ all -> 0x022e }
            r3 = r8[r3]     // Catch:{ all -> 0x006a }
            if (r3 == r7) goto L_0x0073
            if (r3 == r5) goto L_0x0073
            if (r3 == r2) goto L_0x005f
            r8 = 4
            if (r3 == r8) goto L_0x0073
            goto L_0x019d
        L_0x005f:
            boolean r3 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x006a }
            if (r3 == 0) goto L_0x006d
            com.facetec.sdk.cp.b((boolean) r7)     // Catch:{ all -> 0x006a }
            com.facetec.sdk.cp.e((java.lang.String) r25)     // Catch:{ all -> 0x006a }
            goto L_0x006d
        L_0x006a:
            r0 = move-exception
            goto L_0x0237
        L_0x006d:
            com.facetec.sdk.ch$c r3 = com.facetec.sdk.ch.c.PROCESSING     // Catch:{ all -> 0x006a }
            r1.f10518y = r3     // Catch:{ all -> 0x006a }
            goto L_0x019d
        L_0x0073:
            boolean r3 = com.facetec.sdk.cp.e((java.lang.String) r25)     // Catch:{ all -> 0x006a }
            if (r3 != 0) goto L_0x007b
            monitor-exit(r23)
            return r6
        L_0x007b:
            com.facetec.sdk.ch$c r3 = com.facetec.sdk.ch.c.PROCESSING     // Catch:{ all -> 0x006a }
            r1.f10518y = r3     // Catch:{ all -> 0x006a }
            java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch:{ all -> 0x006a }
            r3[r6] = r1     // Catch:{ all -> 0x006a }
            r3[r7] = r0     // Catch:{ all -> 0x006a }
            int r17 = com.facetec.sdk.fz.d.d()     // Catch:{ all -> 0x006a }
            int r19 = com.facetec.sdk.po.d()     // Catch:{ all -> 0x006a }
            int r21 = com.facetec.sdk.bp.d()     // Catch:{ all -> 0x006a }
            int r16 = com.facetec.sdk.bp.d()     // Catch:{ all -> 0x006a }
            r18 = -632207104(0xffffffffda514900, float:-1.47271336E16)
            r20 = 632207106(0x25aeb702, float:3.03082E-16)
            r22 = r3
            d(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x006a }
            com.facetec.sdk.du.c()     // Catch:{ all -> 0x006a }
            boolean r3 = r1.f10494C     // Catch:{ all -> 0x006a }
            if (r3 == 0) goto L_0x00aa
            com.facetec.sdk.C0485k.a()     // Catch:{ all -> 0x006a }
        L_0x00aa:
            com.facetec.sdk.C0485k.c()     // Catch:{ all -> 0x006a }
            com.facetec.sdk.C0485k.d()     // Catch:{ all -> 0x006a }
            java.lang.String r3 = com.facetec.sdk.as.f9802U     // Catch:{ all -> 0x006a }
            int r8 = com.facetec.sdk.bh.h(r24)     // Catch:{ all -> 0x006a }
            com.facetec.sdk.cp.E(r3, r8)     // Catch:{ all -> 0x006a }
            boolean r3 = com.facetec.sdk.C0473e.d()     // Catch:{ all -> 0x006a }
            if (r3 == 0) goto L_0x00c7
            com.facetec.sdk.L r3 = new com.facetec.sdk.L     // Catch:{ all -> 0x006a }
            r3.<init>(r0, r4)     // Catch:{ all -> 0x006a }
            com.facetec.sdk.db.d(r3)     // Catch:{ all -> 0x006a }
        L_0x00c7:
            java.lang.String r3 = com.facetec.sdk.as.ac     // Catch:{ all -> 0x006a }
            boolean r8 = com.facetec.sdk.bd.f9994h     // Catch:{ all -> 0x006a }
            com.facetec.sdk.cp.M(r3, r8)     // Catch:{ all -> 0x006a }
            boolean r3 = com.facetec.sdk.bd.f9994h     // Catch:{ all -> 0x006a }
            java.lang.String r8 = com.facetec.sdk.as.ac     // Catch:{ all -> 0x006a }
            com.facetec.sdk.cp.L(r8, r3)     // Catch:{ all -> 0x006a }
            java.lang.String r3 = com.facetec.sdk.as.f9827u     // Catch:{ all -> 0x006a }
            int r8 = com.facetec.sdk.C0485k.f11942d     // Catch:{ all -> 0x006a }
            com.facetec.sdk.cp.L(r3, r8)     // Catch:{ all -> 0x006a }
            java.lang.String r3 = com.facetec.sdk.as.f9829w     // Catch:{ all -> 0x006a }
            r8 = 220(0xdc, float:3.08E-43)
            byte r9 = r10[r8]     // Catch:{ all -> 0x006a }
            int r9 = -r9
            byte r9 = (byte) r9     // Catch:{ all -> 0x006a }
            byte r11 = r10[r2]     // Catch:{ all -> 0x006a }
            short r11 = (short) r11     // Catch:{ all -> 0x006a }
            r13 = 145(0x91, float:2.03E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x006a }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x006a }
            ag(r9, r11, r13, r15)     // Catch:{ all -> 0x006a }
            r9 = r15[r6]     // Catch:{ all -> 0x006a }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x006a }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x006a }
            byte r11 = r10[r6]     // Catch:{ all -> 0x006a }
            int r11 = r11 + r7
            byte r11 = (byte) r11     // Catch:{ all -> 0x006a }
            byte r15 = r10[r4]     // Catch:{ all -> 0x006a }
            short r15 = (short) r15     // Catch:{ all -> 0x006a }
            int r5 = r14 >>> 1
            short r5 = (short) r5     // Catch:{ all -> 0x006a }
            java.lang.Object[] r4 = new java.lang.Object[r7]     // Catch:{ all -> 0x006a }
            ag(r11, r15, r5, r4)     // Catch:{ all -> 0x006a }
            r4 = r4[r6]     // Catch:{ all -> 0x006a }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x006a }
            java.lang.reflect.Field r4 = r9.getField(r4)     // Catch:{ all -> 0x006a }
            int r4 = r4.getInt(r12)     // Catch:{ all -> 0x006a }
            com.facetec.sdk.cp.E(r3, r4)     // Catch:{ all -> 0x006a }
            java.lang.String r3 = com.facetec.sdk.as.f9829w     // Catch:{ all -> 0x006a }
            byte r4 = r10[r8]     // Catch:{ all -> 0x006a }
            int r4 = -r4
            byte r4 = (byte) r4     // Catch:{ all -> 0x006a }
            byte r9 = r10[r2]     // Catch:{ all -> 0x006a }
            short r9 = (short) r9     // Catch:{ all -> 0x006a }
            java.lang.Object[] r11 = new java.lang.Object[r7]     // Catch:{ all -> 0x006a }
            ag(r4, r9, r13, r11)     // Catch:{ all -> 0x006a }
            r4 = r11[r6]     // Catch:{ all -> 0x006a }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x006a }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x006a }
            byte r9 = r10[r6]     // Catch:{ all -> 0x006a }
            int r9 = r9 + r7
            byte r9 = (byte) r9     // Catch:{ all -> 0x006a }
            r11 = 8
            byte r15 = r10[r11]     // Catch:{ all -> 0x006a }
            short r11 = (short) r15     // Catch:{ all -> 0x006a }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x006a }
            ag(r9, r11, r5, r15)     // Catch:{ all -> 0x006a }
            r9 = r15[r6]     // Catch:{ all -> 0x006a }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x006a }
            java.lang.reflect.Field r4 = r4.getField(r9)     // Catch:{ all -> 0x006a }
            int r4 = r4.getInt(r12)     // Catch:{ all -> 0x006a }
            com.facetec.sdk.cp.L(r3, r4)     // Catch:{ all -> 0x006a }
            com.facetec.sdk.C0485k.j()     // Catch:{ all -> 0x006a }
            com.facetec.sdk.D r3 = new com.facetec.sdk.D     // Catch:{ all -> 0x006a }
            r4 = 12
            r3.<init>(r1, r0, r4)     // Catch:{ all -> 0x006a }
            com.facetec.sdk.db.d(r3)     // Catch:{ all -> 0x006a }
            byte r3 = r10[r8]     // Catch:{ all -> 0x006a }
            int r3 = -r3
            byte r3 = (byte) r3     // Catch:{ all -> 0x006a }
            byte r4 = r10[r2]     // Catch:{ all -> 0x006a }
            short r4 = (short) r4     // Catch:{ all -> 0x006a }
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x006a }
            ag(r3, r4, r13, r8)     // Catch:{ all -> 0x006a }
            r3 = r8[r6]     // Catch:{ all -> 0x006a }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x006a }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x006a }
            byte r4 = r10[r6]     // Catch:{ all -> 0x006a }
            int r4 = r4 + r7
            byte r4 = (byte) r4     // Catch:{ all -> 0x006a }
            r8 = 8
            byte r8 = r10[r8]     // Catch:{ all -> 0x006a }
            short r8 = (short) r8     // Catch:{ all -> 0x006a }
            java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ all -> 0x006a }
            ag(r4, r8, r5, r9)     // Catch:{ all -> 0x006a }
            r4 = r9[r6]     // Catch:{ all -> 0x006a }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x006a }
            java.lang.reflect.Field r3 = r3.getField(r4)     // Catch:{ all -> 0x006a }
            int r3 = r3.getInt(r12)     // Catch:{ all -> 0x006a }
            r4 = 23
            if (r3 < r4) goto L_0x0191
            com.facetec.sdk.L r3 = new com.facetec.sdk.L     // Catch:{ all -> 0x006a }
            r4 = 9
            r3.<init>(r0, r4)     // Catch:{ all -> 0x006a }
            com.facetec.sdk.db.e(r3)     // Catch:{ all -> 0x006a }
        L_0x0191:
            com.facetec.sdk.C0485k.h()     // Catch:{ all -> 0x006a }
            com.facetec.sdk.C0485k.f()     // Catch:{ all -> 0x006a }
            com.facetec.sdk.C0485k.e()     // Catch:{ all -> 0x006a }
            com.facetec.sdk.C0485k.g()     // Catch:{ all -> 0x006a }
        L_0x019d:
            java.util.Timer r3 = r1.f10519z     // Catch:{ all -> 0x006a }
            monitor-enter(r3)     // Catch:{ all -> 0x006a }
            r23.z()     // Catch:{ all -> 0x0221 }
            com.facetec.sdk.dk r4 = r23.C()     // Catch:{ all -> 0x0221 }
            r1.f10493B = r4     // Catch:{ all -> 0x0221 }
            java.util.Timer r5 = r1.f10519z     // Catch:{ all -> 0x0221 }
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x0223 }
            r11 = 10000(0x2710, double:4.9407E-320)
            java.lang.Long r9 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x0223 }
            r11 = 2
            r8[r11] = r9     // Catch:{ all -> 0x0223 }
            r11 = 60
            java.lang.Long r9 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x0223 }
            r8[r7] = r9     // Catch:{ all -> 0x0223 }
            r8[r6] = r4     // Catch:{ all -> 0x0223 }
            r4 = 219(0xdb, float:3.07E-43)
            byte r9 = r10[r4]     // Catch:{ all -> 0x0223 }
            byte r4 = (byte) r9     // Catch:{ all -> 0x0223 }
            r9 = 1188(0x4a4, float:1.665E-42)
            byte r9 = r10[r9]     // Catch:{ all -> 0x0223 }
            short r9 = (short) r9     // Catch:{ all -> 0x0223 }
            r11 = r14 & 383(0x17f, float:5.37E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x0223 }
            java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x0223 }
            ag(r4, r9, r11, r12)     // Catch:{ all -> 0x0223 }
            r4 = r12[r6]     // Catch:{ all -> 0x0223 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0223 }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x0223 }
            r9 = 215(0xd7, float:3.01E-43)
            byte r9 = r10[r9]     // Catch:{ all -> 0x0223 }
            int r9 = -r9
            byte r9 = (byte) r9     // Catch:{ all -> 0x0223 }
            r11 = 1250(0x4e2, float:1.752E-42)
            byte r12 = r10[r11]     // Catch:{ all -> 0x0223 }
            short r12 = (short) r12     // Catch:{ all -> 0x0223 }
            r13 = 102(0x66, float:1.43E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x0223 }
            java.lang.Object[] r15 = new java.lang.Object[r7]     // Catch:{ all -> 0x0223 }
            ag(r9, r12, r13, r15)     // Catch:{ all -> 0x0223 }
            r9 = r15[r6]     // Catch:{ all -> 0x0223 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0223 }
            r12 = 219(0xdb, float:3.07E-43)
            byte r12 = r10[r12]     // Catch:{ all -> 0x0223 }
            byte r12 = (byte) r12     // Catch:{ all -> 0x0223 }
            byte r10 = r10[r11]     // Catch:{ all -> 0x0223 }
            short r10 = (short) r10     // Catch:{ all -> 0x0223 }
            r11 = r14 & 351(0x15f, float:4.92E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x0223 }
            java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ all -> 0x0223 }
            ag(r12, r10, r11, r13)     // Catch:{ all -> 0x0223 }
            r10 = r13[r6]     // Catch:{ all -> 0x0223 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0223 }
            java.lang.Class r10 = java.lang.Class.forName(r10)     // Catch:{ all -> 0x0223 }
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x0223 }
            r2[r6] = r10     // Catch:{ all -> 0x0223 }
            java.lang.Class r6 = java.lang.Long.TYPE     // Catch:{ all -> 0x0223 }
            r2[r7] = r6     // Catch:{ all -> 0x0223 }
            r10 = 2
            r2[r10] = r6     // Catch:{ all -> 0x0223 }
            java.lang.reflect.Method r2 = r4.getMethod(r9, r2)     // Catch:{ all -> 0x0223 }
            r2.invoke(r5, r8)     // Catch:{ all -> 0x0223 }
            monitor-exit(r3)     // Catch:{ all -> 0x0221 }
            e((android.content.Context) r24)     // Catch:{ all -> 0x006a }
            monitor-exit(r23)
            return r7
        L_0x0221:
            r0 = move-exception
            goto L_0x022c
        L_0x0223:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x0221 }
            if (r2 == 0) goto L_0x022b
            throw r2     // Catch:{ all -> 0x0221 }
        L_0x022b:
            throw r0     // Catch:{ all -> 0x0221 }
        L_0x022c:
            monitor-exit(r3)     // Catch:{ all -> 0x006a }
            throw r0     // Catch:{ all -> 0x006a }
        L_0x022e:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x006a }
            if (r2 == 0) goto L_0x0236
            throw r2     // Catch:{ all -> 0x006a }
        L_0x0236:
            throw r0     // Catch:{ all -> 0x006a }
        L_0x0237:
            monitor-exit(r23)     // Catch:{ all -> 0x006a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.d(android.content.Context, java.lang.String):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v1, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(byte[] r26, int r27, int r28, int r29, java.lang.Boolean r30) {
        /*
            r25 = this;
            r8 = r25
            r0 = r26
            r4 = r27
            r5 = r28
            r3 = 4
            r6 = 5
            r9 = 1
            r10 = 25
            com.facetec.sdk.ch$e r11 = new com.facetec.sdk.ch$e
            r11.<init>(r0, r4, r5)
            r8.f10515u = r11
            java.util.Timer r11 = r8.f10519z
            monitor-enter(r11)
            java.util.Date r12 = r8.f10492A     // Catch:{ all -> 0x0023 }
            if (r12 != 0) goto L_0x0026
            java.util.Date r12 = new java.util.Date     // Catch:{ all -> 0x0023 }
            r12.<init>()     // Catch:{ all -> 0x0023 }
            r8.f10492A = r12     // Catch:{ all -> 0x0023 }
            goto L_0x0026
        L_0x0023:
            r0 = move-exception
            goto L_0x0154
        L_0x0026:
            monitor-exit(r11)     // Catch:{ all -> 0x0023 }
            java.util.concurrent.ExecutorService r11 = r8.f10509o
            boolean r11 = r11.isShutdown()
            if (r11 != 0) goto L_0x0126
            com.facetec.sdk.ch$c r11 = r8.f10518y
            com.facetec.sdk.ch$c r12 = com.facetec.sdk.ch.c.ID_SCAN
            if (r11 == r12) goto L_0x0126
            com.facetec.sdk.ab r11 = r8.f10498a
            boolean r11 = r11.e()
            if (r11 == 0) goto L_0x0126
            int r11 = r0.length
            if (r11 <= 0) goto L_0x0126
            if (r4 > r10) goto L_0x0044
            if (r5 <= r10) goto L_0x0126
        L_0x0044:
            if (r4 > r10) goto L_0x004b
            if (r5 > r10) goto L_0x004b
            r12 = r0
            goto L_0x0118
        L_0x004b:
            int r11 = r0.length
            double r11 = (double) r11
            int r13 = r4 * r5
            double r13 = (double) r13
            double r11 = r11 / r13
            double r11 = java.lang.Math.floor(r11)
            int r11 = (int) r11
            int r12 = r11 * 625
            byte[] r12 = new byte[r12]
            int r13 = r4 + -25
            double r13 = (double) r13
            r15 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r13 = r13 / r15
            double r13 = java.lang.Math.floor(r13)
            int r13 = (int) r13
            double r7 = (double) r4
            int r14 = r5 + -25
            double r1 = (double) r14
            double r1 = r1 / r15
            double r1 = r1 * r7
            double r1 = java.lang.Math.floor(r1)
            int r1 = (int) r1
            int r1 = r1 * r11
            int r13 = r13 * r11
            int r13 = r13 + r1
            r1 = 0
        L_0x0077:
            if (r1 >= r10) goto L_0x0116
            int r2 = r4 * r1
            int r2 = r2 * r11
            int r2 = r2 + r13
            int r7 = r1 * 25
            int r7 = r7 * r11
            int r8 = r11 * 25
            java.lang.Object[] r15 = new java.lang.Object[r6]     // Catch:{ all -> 0x010d }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x010d }
            r15[r3] = r8     // Catch:{ all -> 0x010d }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x010d }
            r8 = 3
            r15[r8] = r7     // Catch:{ all -> 0x010d }
            r7 = 2
            r15[r7] = r12     // Catch:{ all -> 0x010d }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x010d }
            r15[r9] = r2     // Catch:{ all -> 0x010d }
            r2 = 0
            r15[r2] = r0     // Catch:{ all -> 0x010d }
            int r19 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ all -> 0x010d }
            java.lang.String r20 = "\u0000\u0000\u0000\u0000"
            java.lang.String r7 = ""
            java.lang.String r8 = ""
            int r7 = android.text.TextUtils.indexOf(r7, r8, r2, r2)     // Catch:{ all -> 0x010d }
            r2 = 39857(0x9bb1, float:5.5852E-41)
            int r2 = r2 - r7
            char r2 = (char) r2     // Catch:{ all -> 0x010d }
            java.lang.String r22 = "즴❶녍䮛"
            java.lang.String r23 = "Θ␎쀐ｴ黇ಁ﷣❖ꦣ鉔谟䮛勀춹?"
            java.lang.Object[] r7 = new java.lang.Object[r9]     // Catch:{ all -> 0x010d }
            r21 = r2
            r24 = r7
            ah(r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x010d }
            r2 = 0
            r7 = r7[r2]     // Catch:{ all -> 0x010d }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x010d }
            java.lang.Class r2 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x010d }
            int r7 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x010d }
            byte r7 = (byte) r7     // Catch:{ all -> 0x010d }
            r8 = 1743315566(0x67e8e26e, float:2.1995318E24)
            int r19 = r7 + r8
            java.lang.String r20 = "\u0000\u0000\u0000\u0000"
            java.lang.String r7 = ""
            r8 = 0
            int r7 = android.text.TextUtils.getOffsetAfter(r7, r8)     // Catch:{ all -> 0x010d }
            char r7 = (char) r7     // Catch:{ all -> 0x010d }
            java.lang.String r22 = "淫쵧ꡯ"
            java.lang.String r23 = "脃張廊覨鍱짜䟮㶂"
            java.lang.Object[] r8 = new java.lang.Object[r9]     // Catch:{ all -> 0x010d }
            r21 = r7
            r24 = r8
            ah(r19, r20, r21, r22, r23, r24)     // Catch:{ all -> 0x010d }
            r7 = 0
            r8 = r8[r7]     // Catch:{ all -> 0x010d }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x010d }
            java.lang.Class[] r14 = new java.lang.Class[r6]     // Catch:{ all -> 0x010d }
            java.lang.Class<java.lang.Object> r16 = java.lang.Object.class
            r14[r7] = r16     // Catch:{ all -> 0x010d }
            java.lang.Class r17 = java.lang.Integer.TYPE     // Catch:{ all -> 0x010d }
            r14[r9] = r17     // Catch:{ all -> 0x010d }
            r18 = 2
            r14[r18] = r16     // Catch:{ all -> 0x010d }
            r16 = 3
            r14[r16] = r17     // Catch:{ all -> 0x010d }
            r14[r3] = r17     // Catch:{ all -> 0x010d }
            java.lang.reflect.Method r2 = r2.getMethod(r8, r14)     // Catch:{ all -> 0x010d }
            r8 = 0
            r2.invoke(r8, r15)     // Catch:{ all -> 0x010d }
            int r1 = r1 + r9
            goto L_0x0077
        L_0x010d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0115
            throw r1
        L_0x0115:
            throw r0
        L_0x0116:
            r8 = r25
        L_0x0118:
            java.util.concurrent.ExecutorService r1 = r8.f10509o     // Catch:{ RejectedExecutionException -> 0x0125 }
            com.facetec.sdk.D r2 = new com.facetec.sdk.D     // Catch:{ RejectedExecutionException -> 0x0125 }
            r3 = 13
            r2.<init>(r8, r12, r3)     // Catch:{ RejectedExecutionException -> 0x0125 }
            r1.execute(r2)     // Catch:{ RejectedExecutionException -> 0x0125 }
            goto L_0x0126
        L_0x0125:
        L_0x0126:
            boolean r1 = r25.y()
            if (r1 != 0) goto L_0x012d
            return
        L_0x012d:
            java.util.concurrent.Semaphore r1 = r8.f10495D
            boolean r1 = r1.tryAcquire()
            if (r1 != 0) goto L_0x0136
            return
        L_0x0136:
            r8.f10496F = r9
            java.util.concurrent.ExecutorService r9 = r8.f10501f     // Catch:{ RejectedExecutionException -> 0x0150 }
            com.facetec.sdk.X0 r10 = new com.facetec.sdk.X0     // Catch:{ RejectedExecutionException -> 0x0150 }
            r1 = r10
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch:{ RejectedExecutionException -> 0x0150 }
            r9.execute(r10)     // Catch:{ RejectedExecutionException -> 0x0150 }
            return
        L_0x0150:
            r25.I()
            return
        L_0x0154:
            monitor-exit(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.a(byte[], int, int, int, java.lang.Boolean):void");
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        TimeUnit timeUnit;
        ch chVar = objArr[0];
        int i6 = f10487X + 7;
        f10483T = i6 % 128;
        if (i6 % 2 != 0) {
            chVar.m();
            chVar.b(false);
            try {
                ExecutorService executorService = chVar.f10501f;
                timeUnit = TimeUnit.SECONDS;
                executorService.awaitTermination(2, timeUnit);
            } catch (InterruptedException unused) {
            }
        } else {
            chVar.m();
            chVar.b(true);
            ExecutorService executorService2 = chVar.f10501f;
            timeUnit = TimeUnit.SECONDS;
            executorService2.awaitTermination(2, timeUnit);
        }
        chVar.f10509o.awaitTermination(2, timeUnit);
        f10483T = (f10487X + 7) % 128;
        chVar.z();
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001b, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:?, code lost:
        r3 = new java.lang.Object[1];
        ah(android.graphics.Color.green(0), "\u0000\u0000\u0000\u0000", (char) ((android.view.ViewConfiguration.getLongPressTimeout() >> 16) + 39857), "즴❶녍䮛", "Θ␎쀐ｴ黇ಁ﷣❖ꦣ鉔谟䮛勀춹?", r3);
        r3 = java.lang.Class.forName((java.lang.String) r3[0]);
        r4 = new java.lang.Object[1];
        ah(-1742123769 - (android.view.ViewConfiguration.getPressedStateDuration() >> 16), "\u0000\u0000\u0000\u0000", (char) (51375 - (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16)), "ߧ⥍꾘뷈", "頚䈬팎ਮ됝梢ⅅ⋹ⵔ係忤쥷?ົ", r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0074, code lost:
        com.facetec.sdk.cp.j(r15, ((java.lang.Long) r3.getMethod((java.lang.String) r4[0], (java.lang.Class[]) null).invoke((java.lang.Object) null, (java.lang.Object[]) null)).longValue(), r19.booleanValue(), r16, r17, r18, false);
        r1.f10507m = com.facetec.sdk.cp.i();
        r1.f10506l = com.facetec.sdk.cp.s();
        r3 = r1.f10507m;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0093, code lost:
        if (r3 != com.facetec.sdk.cm.f10565c) goto L_0x0097;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0095, code lost:
        r1.f10499b = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0097, code lost:
        r4 = com.facetec.sdk.cm.f10563a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0099, code lost:
        if (r3 == r4) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x009d, code lost:
        if (r3 != com.facetec.sdk.cm.f10564b) goto L_0x00a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x009f, code lost:
        r1.f10518y = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a3, code lost:
        if (r3 == com.facetec.sdk.cm.f10566d) goto L_0x00ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00a5, code lost:
        if (r3 == r4) goto L_0x00ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a9, code lost:
        if (r3 != com.facetec.sdk.cm.f10564b) goto L_0x00cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00ab, code lost:
        r1.f10518y = r5;
        r7 = com.facetec.sdk.bu.AnonymousClass1.a();
        r9 = com.facetec.sdk.bu.AnonymousClass1.a();
        r11 = com.facetec.sdk.at.b();
        d(com.facetec.sdk.bu.AnonymousClass1.a(), r7, -332282558, r9, 332282567, r11, new java.lang.Object[]{r1});
        com.facetec.sdk.C0485k.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00cd, code lost:
        J();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00d0, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00d1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00d2, code lost:
        r2 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00d6, code lost:
        if (r2 != null) goto L_0x00d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00d8, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00d9, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0013, code lost:
        r3 = r1.f10517w + 1;
        r1.f10517w = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        if (r3 >= 4) goto L_0x001c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c(byte[] r15, int r16, int r17, int r18, java.lang.Boolean r19) {
        /*
            r14 = this;
            r1 = r14
            r0 = 0
            r2 = 1
            java.lang.Object r3 = r1.x
            monitor-enter(r3)
            com.facetec.sdk.ch$c r4 = r1.f10518y     // Catch:{ all -> 0x00da }
            com.facetec.sdk.ch$c r5 = com.facetec.sdk.ch.c.FINISHED     // Catch:{ all -> 0x00da }
            if (r4 == r5) goto L_0x00dc
            com.facetec.sdk.ch$c r5 = com.facetec.sdk.ch.c.WAITING_TO_FINISH     // Catch:{ all -> 0x00da }
            if (r4 != r5) goto L_0x0012
            goto L_0x00dc
        L_0x0012:
            monitor-exit(r3)
            int r3 = r1.f10517w
            int r3 = r3 + r2
            r1.f10517w = r3
            r4 = 4
            if (r3 >= r4) goto L_0x001c
            return
        L_0x001c:
            int r6 = android.graphics.Color.green(r0)     // Catch:{ all -> 0x00d1 }
            java.lang.String r7 = "\u0000\u0000\u0000\u0000"
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x00d1 }
            int r3 = r3 >> 16
            r4 = 39857(0x9bb1, float:5.5852E-41)
            int r3 = r3 + r4
            char r8 = (char) r3     // Catch:{ all -> 0x00d1 }
            java.lang.String r9 = "즴❶녍䮛"
            java.lang.String r10 = "Θ␎쀐ｴ黇ಁ﷣❖ꦣ鉔谟䮛勀춹?"
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch:{ all -> 0x00d1 }
            r11 = r3
            ah(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x00d1 }
            r3 = r3[r0]     // Catch:{ all -> 0x00d1 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x00d1 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x00d1 }
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x00d1 }
            int r4 = r4 >> 16
            r6 = -1742123769(0xffffffff98294d07, float:-2.1881627E-24)
            int r7 = r6 - r4
            java.lang.String r8 = "\u0000\u0000\u0000\u0000"
            int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x00d1 }
            int r4 = r4 >> 16
            r6 = 51375(0xc8af, float:7.1992E-41)
            int r6 = r6 - r4
            char r9 = (char) r6     // Catch:{ all -> 0x00d1 }
            java.lang.String r10 = "ߧ⥍꾘뷈"
            java.lang.String r11 = "頚䈬팎ਮ됝梢ⅅ⋹ⵔ係忤쥷?ົ"
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x00d1 }
            r12 = r4
            ah(r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x00d1 }
            r4 = r4[r0]     // Catch:{ all -> 0x00d1 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x00d1 }
            r6 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r4, r6)     // Catch:{ all -> 0x00d1 }
            java.lang.Object r3 = r3.invoke(r6, r6)     // Catch:{ all -> 0x00d1 }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x00d1 }
            long r7 = r3.longValue()     // Catch:{ all -> 0x00d1 }
            boolean r9 = r19.booleanValue()
            r13 = 0
            r6 = r15
            r10 = r16
            r11 = r17
            r12 = r18
            com.facetec.sdk.cp.j(r6, r7, r9, r10, r11, r12, r13)
            com.facetec.sdk.cm r3 = com.facetec.sdk.cp.i()
            r1.f10507m = r3
            com.facetec.sdk.ci r3 = com.facetec.sdk.cp.s()
            r1.f10506l = r3
            com.facetec.sdk.cm r3 = r1.f10507m
            com.facetec.sdk.cm r4 = com.facetec.sdk.cm.ZOOM_CLOSE
            if (r3 != r4) goto L_0x0097
            r1.f10499b = r2
        L_0x0097:
            com.facetec.sdk.cm r4 = com.facetec.sdk.cm.PROCESSING_COMPLETE_RETRY
            if (r3 == r4) goto L_0x009f
            com.facetec.sdk.cm r6 = com.facetec.sdk.cm.PROCESSING_COMPLETE_SUCCESS
            if (r3 != r6) goto L_0x00a1
        L_0x009f:
            r1.f10518y = r5
        L_0x00a1:
            com.facetec.sdk.cm r6 = com.facetec.sdk.cm.PROCESSING_COMPLETE_TIMED_OUT
            if (r3 == r6) goto L_0x00ab
            if (r3 == r4) goto L_0x00ab
            com.facetec.sdk.cm r4 = com.facetec.sdk.cm.PROCESSING_COMPLETE_SUCCESS
            if (r3 != r4) goto L_0x00cd
        L_0x00ab:
            r1.f10518y = r5
            java.lang.Object[] r12 = new java.lang.Object[r2]
            r12[r0] = r1
            int r7 = com.facetec.sdk.bu.AnonymousClass1.a()
            int r9 = com.facetec.sdk.bu.AnonymousClass1.a()
            int r11 = com.facetec.sdk.at.b()
            int r6 = com.facetec.sdk.bu.AnonymousClass1.a()
            r8 = -332282558(0xffffffffec31c542, float:-8.596456E26)
            r10 = 332282567(0x13ce3ac7, float:5.205967E-27)
            d(r6, r7, r8, r9, r10, r11, r12)
            com.facetec.sdk.C0485k.b()
        L_0x00cd:
            r14.J()
            return
        L_0x00d1:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()
            if (r2 == 0) goto L_0x00d9
            throw r2
        L_0x00d9:
            throw r0
        L_0x00da:
            r0 = move-exception
            goto L_0x00de
        L_0x00dc:
            monitor-exit(r3)     // Catch:{ all -> 0x00da }
            return
        L_0x00de:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.c(byte[], int, int, int, java.lang.Boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0067, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void e(android.content.Context r17, boolean r18, java.lang.String r19) {
        /*
            r16 = this;
            r1 = r16
            r0 = 2
            r2 = 3
            r3 = 1
            r4 = 0
            monitor-enter(r16)
            r1.f10517w = r4     // Catch:{ all -> 0x00f3 }
            java.lang.Runnable r5 = r16.D()     // Catch:{ all -> 0x00f3 }
            com.facetec.sdk.db.d(r5)     // Catch:{ all -> 0x00f3 }
            int[] r5 = com.facetec.sdk.ch.AnonymousClass3.f10520c     // Catch:{ all -> 0x00f3 }
            com.facetec.sdk.ch$c r6 = r1.f10518y     // Catch:{ all -> 0x00f3 }
            byte[] r7 = f10489Z     // Catch:{ all -> 0x0102 }
            r8 = 219(0xdb, float:3.07E-43)
            byte r9 = r7[r8]     // Catch:{ all -> 0x0102 }
            byte r9 = (byte) r9     // Catch:{ all -> 0x0102 }
            r10 = 25
            byte r10 = r7[r10]     // Catch:{ all -> 0x0102 }
            short r10 = (short) r10     // Catch:{ all -> 0x0102 }
            int r11 = f10488Y     // Catch:{ all -> 0x0102 }
            r12 = r11 & 943(0x3af, float:1.321E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x0102 }
            java.lang.Object[] r13 = new java.lang.Object[r3]     // Catch:{ all -> 0x0102 }
            ag(r9, r10, r12, r13)     // Catch:{ all -> 0x0102 }
            r9 = r13[r4]     // Catch:{ all -> 0x0102 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x0102 }
            java.lang.Class r9 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x0102 }
            r10 = 67
            byte r10 = (byte) r10     // Catch:{ all -> 0x0102 }
            r12 = 8
            byte r12 = r7[r12]     // Catch:{ all -> 0x0102 }
            short r12 = (short) r12     // Catch:{ all -> 0x0102 }
            r13 = r12 | 145(0x91, float:2.03E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x0102 }
            java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x0102 }
            ag(r10, r12, r13, r14)     // Catch:{ all -> 0x0102 }
            r10 = r14[r4]     // Catch:{ all -> 0x0102 }
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x0102 }
            r12 = 0
            java.lang.reflect.Method r9 = r9.getMethod(r10, r12)     // Catch:{ all -> 0x0102 }
            java.lang.Object r6 = r9.invoke(r6, r12)     // Catch:{ all -> 0x0102 }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ all -> 0x0102 }
            int r6 = r6.intValue()     // Catch:{ all -> 0x0102 }
            r5 = r5[r6]     // Catch:{ all -> 0x00f3 }
            if (r5 == r3) goto L_0x0068
            if (r5 == r0) goto L_0x0068
            if (r5 == r2) goto L_0x0066
            r6 = 4
            if (r5 == r6) goto L_0x0066
            r6 = 5
            if (r5 == r6) goto L_0x0064
            goto L_0x0074
        L_0x0064:
            monitor-exit(r16)
            return
        L_0x0066:
            monitor-exit(r16)
            return
        L_0x0068:
            boolean r5 = com.facetec.sdk.cp.g(r18, r19)     // Catch:{ all -> 0x00f3 }
            if (r5 != 0) goto L_0x0070
            monitor-exit(r16)
            return
        L_0x0070:
            com.facetec.sdk.ch$c r5 = com.facetec.sdk.ch.c.ID_SCAN     // Catch:{ all -> 0x00f3 }
            r1.f10518y = r5     // Catch:{ all -> 0x00f3 }
        L_0x0074:
            java.util.Timer r5 = r1.f10519z     // Catch:{ all -> 0x00f3 }
            monitor-enter(r5)     // Catch:{ all -> 0x00f3 }
            r16.z()     // Catch:{ all -> 0x00f5 }
            com.facetec.sdk.dk r6 = r16.C()     // Catch:{ all -> 0x00f5 }
            r1.f10493B = r6     // Catch:{ all -> 0x00f5 }
            java.util.Timer r9 = r1.f10519z     // Catch:{ all -> 0x00f5 }
            java.lang.Object[] r10 = new java.lang.Object[r2]     // Catch:{ all -> 0x00f7 }
            r12 = 10000(0x2710, double:4.9407E-320)
            java.lang.Long r12 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x00f7 }
            r10[r0] = r12     // Catch:{ all -> 0x00f7 }
            r12 = 60
            java.lang.Long r12 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x00f7 }
            r10[r3] = r12     // Catch:{ all -> 0x00f7 }
            r10[r4] = r6     // Catch:{ all -> 0x00f7 }
            byte r6 = r7[r8]     // Catch:{ all -> 0x00f7 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x00f7 }
            r12 = 1188(0x4a4, float:1.665E-42)
            byte r12 = r7[r12]     // Catch:{ all -> 0x00f7 }
            short r12 = (short) r12     // Catch:{ all -> 0x00f7 }
            r13 = r11 & 383(0x17f, float:5.37E-43)
            short r13 = (short) r13     // Catch:{ all -> 0x00f7 }
            java.lang.Object[] r14 = new java.lang.Object[r3]     // Catch:{ all -> 0x00f7 }
            ag(r6, r12, r13, r14)     // Catch:{ all -> 0x00f7 }
            r6 = r14[r4]     // Catch:{ all -> 0x00f7 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x00f7 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x00f7 }
            r12 = 215(0xd7, float:3.01E-43)
            byte r12 = r7[r12]     // Catch:{ all -> 0x00f7 }
            int r12 = -r12
            byte r12 = (byte) r12     // Catch:{ all -> 0x00f7 }
            r13 = 1250(0x4e2, float:1.752E-42)
            byte r14 = r7[r13]     // Catch:{ all -> 0x00f7 }
            short r14 = (short) r14     // Catch:{ all -> 0x00f7 }
            r15 = 102(0x66, float:1.43E-43)
            short r15 = (short) r15     // Catch:{ all -> 0x00f7 }
            java.lang.Object[] r0 = new java.lang.Object[r3]     // Catch:{ all -> 0x00f7 }
            ag(r12, r14, r15, r0)     // Catch:{ all -> 0x00f7 }
            r0 = r0[r4]     // Catch:{ all -> 0x00f7 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00f7 }
            byte r8 = r7[r8]     // Catch:{ all -> 0x00f7 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x00f7 }
            byte r7 = r7[r13]     // Catch:{ all -> 0x00f7 }
            short r7 = (short) r7     // Catch:{ all -> 0x00f7 }
            r11 = r11 & 351(0x15f, float:4.92E-43)
            short r11 = (short) r11     // Catch:{ all -> 0x00f7 }
            java.lang.Object[] r12 = new java.lang.Object[r3]     // Catch:{ all -> 0x00f7 }
            ag(r8, r7, r11, r12)     // Catch:{ all -> 0x00f7 }
            r7 = r12[r4]     // Catch:{ all -> 0x00f7 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x00f7 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x00f7 }
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch:{ all -> 0x00f7 }
            r2[r4] = r7     // Catch:{ all -> 0x00f7 }
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch:{ all -> 0x00f7 }
            r2[r3] = r4     // Catch:{ all -> 0x00f7 }
            r3 = 2
            r2[r3] = r4     // Catch:{ all -> 0x00f7 }
            java.lang.reflect.Method r0 = r6.getMethod(r0, r2)     // Catch:{ all -> 0x00f7 }
            r0.invoke(r9, r10)     // Catch:{ all -> 0x00f7 }
            monitor-exit(r5)     // Catch:{ all -> 0x00f5 }
            e((android.content.Context) r17)     // Catch:{ all -> 0x00f3 }
            monitor-exit(r16)
            return
        L_0x00f3:
            r0 = move-exception
            goto L_0x010b
        L_0x00f5:
            r0 = move-exception
            goto L_0x0100
        L_0x00f7:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x00f5 }
            if (r2 == 0) goto L_0x00ff
            throw r2     // Catch:{ all -> 0x00f5 }
        L_0x00ff:
            throw r0     // Catch:{ all -> 0x00f5 }
        L_0x0100:
            monitor-exit(r5)     // Catch:{ all -> 0x00f3 }
            throw r0     // Catch:{ all -> 0x00f3 }
        L_0x0102:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x00f3 }
            if (r2 == 0) goto L_0x010a
            throw r2     // Catch:{ all -> 0x00f3 }
        L_0x010a:
            throw r0     // Catch:{ all -> 0x00f3 }
        L_0x010b:
            monitor-exit(r16)     // Catch:{ all -> 0x00f3 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.e(android.content.Context, boolean, java.lang.String):void");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001d, code lost:
        if (r10.f10518y == com.facetec.sdk.ch.c.f10522b) goto L_0x001f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void b(byte[] r11, int r12, int r13, int r14, java.lang.Boolean r15) {
        /*
            r10 = this;
            r0 = 0
            r1 = 2
            int r2 = f10483T
            int r2 = r2 + 73
            int r3 = r2 % 128
            f10487X = r3
            int r2 = r2 % r1
            if (r2 != 0) goto L_0x0019
            com.facetec.sdk.ch$c r2 = r10.f10518y     // Catch:{ all -> 0x0017 }
            com.facetec.sdk.ch$c r3 = com.facetec.sdk.ch.c.PRE_SESSION     // Catch:{ all -> 0x0017 }
            r4 = 55
            int r4 = r4 / r0
            if (r2 != r3) goto L_0x0068
            goto L_0x001f
        L_0x0017:
            r11 = move-exception
            goto L_0x0079
        L_0x0019:
            com.facetec.sdk.ch$c r2 = r10.f10518y     // Catch:{ all -> 0x0017 }
            com.facetec.sdk.ch$c r3 = com.facetec.sdk.ch.c.PRE_SESSION     // Catch:{ all -> 0x0017 }
            if (r2 != r3) goto L_0x0068
        L_0x001f:
            int r2 = f10487X
            int r2 = r2 + 53
            int r2 = r2 % 128
            f10483T = r2
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x0017 }
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x0017 }
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x0017 }
            r2 = 6
            java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x0017 }
            r9[r0] = r10     // Catch:{ all -> 0x0017 }
            r0 = 1
            r9[r0] = r11     // Catch:{ all -> 0x0017 }
            r9[r1] = r12     // Catch:{ all -> 0x0017 }
            r11 = 3
            r9[r11] = r13     // Catch:{ all -> 0x0017 }
            r11 = 4
            r9[r11] = r14     // Catch:{ all -> 0x0017 }
            r11 = 5
            r9[r11] = r15     // Catch:{ all -> 0x0017 }
            int r4 = com.facetec.sdk.ec.b()     // Catch:{ all -> 0x0017 }
            int r6 = com.facetec.sdk.ec.b()     // Catch:{ all -> 0x0017 }
            int r8 = com.facetec.sdk.FaceTecSize.e()     // Catch:{ all -> 0x0017 }
            int r3 = com.facetec.sdk.fa.AnonymousClass14.d()     // Catch:{ all -> 0x0017 }
            r5 = 766009516(0x2da860ac, float:1.914232E-11)
            r7 = -766009511(0xffffffffd2579f59, float:-2.31522845E11)
            d(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0017 }
            int r11 = f10487X
            int r11 = r11 + 93
            int r11 = r11 % 128
            f10483T = r11
            goto L_0x0075
        L_0x0068:
            com.facetec.sdk.ch$c r0 = r10.f10518y     // Catch:{ all -> 0x0017 }
            com.facetec.sdk.ch$c r1 = com.facetec.sdk.ch.c.ID_SCAN     // Catch:{ all -> 0x0017 }
            if (r0 != r1) goto L_0x0072
            r10.e(r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0017 }
            goto L_0x0075
        L_0x0072:
            r10.c(r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0017 }
        L_0x0075:
            r10.I()
            return
        L_0x0079:
            r11.printStackTrace()     // Catch:{ all -> 0x0080 }
            r10.I()
            return
        L_0x0080:
            r11 = move-exception
            r10.I()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.b(byte[], int, int, int, java.lang.Boolean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(byte[] bArr) {
        f10483T = (f10487X + 75) % 128;
        ab abVar = this.f10498a;
        if (abVar != null) {
            abVar.c(bArr);
            int i6 = f10483T + 71;
            f10487X = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
        }
    }

    private void a(Context context) {
        int d9 = fz.d.d();
        int d10 = po.d();
        int d11 = bp.d();
        d(bp.d(), d9, -632207104, d10, 632207106, d11, new Object[]{this, context});
    }

    private void a(boolean z9) {
        int d9 = po.d();
        int b9 = od.d.b();
        int c9 = om.c();
        d(po.d(), d9, 185755979, b9, -185755975, c9, new Object[]{this, Boolean.valueOf(z9)});
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(C0491n nVar) {
        int a3 = gd.AnonymousClass4.a();
        int d9 = fa.AnonymousClass14.d();
        int e9 = FaceTecSize.e();
        d(fm.AnonymousClass4.d(), a3, -1983379206, d9, 1983379207, e9, new Object[]{nVar});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0015, code lost:
        if (r0 >= 4) goto L_0x0018;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0017, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0018, code lost:
        com.facetec.sdk.cp.l(r9, r13.booleanValue(), r10, r11, r12, false);
        r8.f10505k = (com.facetec.sdk.ck) com.facetec.sdk.cp.c(new java.lang.Object[0], -649910073, com.facetec.sdk.ga.b.e(), com.facetec.sdk.pd.e(), com.facetec.sdk.pd.e(), com.facetec.sdk.ea.b.c(), 649910074);
        r8.f10511q = com.facetec.sdk.cp.x();
        N();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x000e, code lost:
        r0 = r8.f10517w + 1;
        r8.f10517w = r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void e(byte[] r9, int r10, int r11, int r12, java.lang.Boolean r13) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.x
            monitor-enter(r0)
            com.facetec.sdk.ch$c r1 = r8.f10518y     // Catch:{ all -> 0x000b }
            com.facetec.sdk.ch$c r2 = com.facetec.sdk.ch.c.ID_SCAN     // Catch:{ all -> 0x000b }
            if (r1 == r2) goto L_0x000d
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return
        L_0x000b:
            r9 = move-exception
            goto L_0x004f
        L_0x000d:
            monitor-exit(r0)
            int r0 = r8.f10517w
            int r0 = r0 + 1
            r8.f10517w = r0
            r1 = 4
            if (r0 >= r1) goto L_0x0018
            return
        L_0x0018:
            boolean r3 = r13.booleanValue()
            r7 = 0
            r2 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            com.facetec.sdk.cp.l(r2, r3, r4, r5, r6, r7)
            r9 = 0
            java.lang.Object[] r0 = new java.lang.Object[r9]
            int r2 = com.facetec.sdk.ga.b.e()
            int r4 = com.facetec.sdk.pd.e()
            int r3 = com.facetec.sdk.pd.e()
            int r5 = com.facetec.sdk.ea.b.c()
            r6 = 649910074(0x26bcd73a, float:1.3103458E-15)
            r1 = -649910073(0xffffffffd94328c7, float:-3.43327848E15)
            java.lang.Object r9 = com.facetec.sdk.cp.c(r0, r1, r2, r3, r4, r5, r6)
            com.facetec.sdk.ck r9 = (com.facetec.sdk.ck) r9
            r8.f10505k = r9
            com.facetec.sdk.cl r9 = com.facetec.sdk.cp.x()
            r8.f10511q = r9
            r8.N()
            return
        L_0x004f:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.e(byte[], int, int, int, java.lang.Boolean):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v31, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v35, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v39, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v40, resolved type: java.lang.Object} */
    /* JADX WARNING: type inference failed for: r8v1 */
    /* JADX WARNING: type inference failed for: r8v43 */
    /* JADX WARNING: type inference failed for: r8v49 */
    /* JADX WARNING: type inference failed for: r8v67 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x02eb, code lost:
        r0 = 73;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x03c8, code lost:
        r11.b(7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x03cb, code lost:
        r4 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x0517, code lost:
        r0 = 130;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x016a, code lost:
        r11.b(1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x01c5, code lost:
        r11.b(7);
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x03f6 A[Catch:{ all -> 0x03e0, all -> 0x03d4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x03f7 A[Catch:{ all -> 0x03e0, all -> 0x03d4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x0755  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x075e  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x0768  */
    /* JADX WARNING: Removed duplicated region for block: B:281:0x0773 A[Catch:{ all -> 0x0131 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized boolean c(android.content.Context r27, boolean r28) {
        /*
            r26 = this;
            r1 = r26
            r0 = 1175(0x497, float:1.647E-42)
            r9 = 0
            r10 = 1
            monitor-enter(r26)
            com.facetec.sdk.dr r11 = new com.facetec.sdk.dr     // Catch:{ all -> 0x012e }
            r12 = r27
            r13 = r28
            r11.<init>(r1, r12, r13)     // Catch:{ all -> 0x012e }
            byte[] r12 = f10489Z     // Catch:{ all -> 0x012e }
            r13 = 27
            byte r13 = r12[r13]     // Catch:{ all -> 0x012e }
            byte r13 = (byte) r13     // Catch:{ all -> 0x012e }
            r14 = 914(0x392, float:1.281E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x012e }
            r15 = 1078(0x436, float:1.51E-42)
            short r15 = (short) r15     // Catch:{ all -> 0x012e }
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x012e }
            ag(r13, r14, r15, r3)     // Catch:{ all -> 0x012e }
            r3 = r3[r9]     // Catch:{ all -> 0x012e }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x012e }
            r13 = 33
            byte r13 = r12[r13]     // Catch:{ all -> 0x012e }
            byte r13 = (byte) r13     // Catch:{ all -> 0x012e }
            short r14 = (short) r13     // Catch:{ all -> 0x012e }
            r15 = r14 | 1175(0x497, float:1.647E-42)
            short r15 = (short) r15     // Catch:{ all -> 0x012e }
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ all -> 0x012e }
            ag(r13, r14, r15, r4)     // Catch:{ all -> 0x012e }
            r4 = r4[r9]     // Catch:{ all -> 0x012e }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x012e }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            r13[r9] = r4     // Catch:{ all -> 0x0131 }
            r4 = 219(0xdb, float:3.07E-43)
            byte r14 = r12[r4]     // Catch:{ all -> 0x0131 }
            byte r14 = (byte) r14     // Catch:{ all -> 0x0131 }
            r15 = 194(0xc2, float:2.72E-43)
            byte r5 = r12[r15]     // Catch:{ all -> 0x0131 }
            short r5 = (short) r5     // Catch:{ all -> 0x0131 }
            short r0 = (short) r0     // Catch:{ all -> 0x0131 }
            java.lang.Object[] r7 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            ag(r14, r5, r0, r7)     // Catch:{ all -> 0x0131 }
            r5 = r7[r9]     // Catch:{ all -> 0x0131 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0131 }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x0131 }
            r7 = 215(0xd7, float:3.01E-43)
            byte r7 = r12[r7]     // Catch:{ all -> 0x0131 }
            int r7 = -r7
            byte r7 = (byte) r7     // Catch:{ all -> 0x0131 }
            r14 = 28
            byte r2 = r12[r14]     // Catch:{ all -> 0x0131 }
            short r2 = (short) r2     // Catch:{ all -> 0x0131 }
            r14 = 1160(0x488, float:1.626E-42)
            short r14 = (short) r14     // Catch:{ all -> 0x0131 }
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            ag(r7, r2, r14, r6)     // Catch:{ all -> 0x0131 }
            r2 = r6[r9]     // Catch:{ all -> 0x0131 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0131 }
            byte r6 = r12[r4]     // Catch:{ all -> 0x0131 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x0131 }
            byte r7 = r12[r15]     // Catch:{ all -> 0x0131 }
            short r7 = (short) r7     // Catch:{ all -> 0x0131 }
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            ag(r6, r7, r0, r12)     // Catch:{ all -> 0x0131 }
            r6 = r12[r9]     // Catch:{ all -> 0x0131 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0131 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x0131 }
            java.lang.Class[] r7 = new java.lang.Class[r10]     // Catch:{ all -> 0x0131 }
            r7[r9] = r6     // Catch:{ all -> 0x0131 }
            java.lang.reflect.Method r2 = r5.getMethod(r2, r7)     // Catch:{ all -> 0x0131 }
            java.lang.Object r2 = r2.invoke(r3, r13)     // Catch:{ all -> 0x0131 }
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x0131 }
            int r3 = r2.length     // Catch:{ all -> 0x012e }
            int[] r3 = new int[r3]     // Catch:{ all -> 0x012e }
            r5 = 0
        L_0x0090:
            int r6 = r2.length     // Catch:{ all -> 0x012e }
            r12 = 8
            if (r5 >= r6) goto L_0x0134
            r6 = r2[r5]     // Catch:{ all -> 0x012e }
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            r14[r9] = r6     // Catch:{ all -> 0x0131 }
            byte[] r6 = f10489Z     // Catch:{ all -> 0x0131 }
            byte r7 = r6[r4]     // Catch:{ all -> 0x0131 }
            byte r7 = (byte) r7     // Catch:{ all -> 0x0131 }
            r17 = 201(0xc9, float:2.82E-43)
            byte r8 = r6[r17]     // Catch:{ all -> 0x0131 }
            short r8 = (short) r8     // Catch:{ all -> 0x0131 }
            r13 = 1156(0x484, float:1.62E-42)
            short r13 = (short) r13     // Catch:{ all -> 0x0131 }
            java.lang.Object[] r15 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            ag(r7, r8, r13, r15)     // Catch:{ all -> 0x0131 }
            r7 = r15[r9]     // Catch:{ all -> 0x0131 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0131 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0131 }
            r8 = 74
            byte r8 = (byte) r8     // Catch:{ all -> 0x0131 }
            byte r12 = r6[r12]     // Catch:{ all -> 0x0131 }
            short r12 = (short) r12     // Catch:{ all -> 0x0131 }
            r15 = 1140(0x474, float:1.597E-42)
            short r15 = (short) r15     // Catch:{ all -> 0x0131 }
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            ag(r8, r12, r15, r4)     // Catch:{ all -> 0x0131 }
            r4 = r4[r9]     // Catch:{ all -> 0x0131 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0131 }
            r8 = 219(0xdb, float:3.07E-43)
            byte r12 = r6[r8]     // Catch:{ all -> 0x0131 }
            byte r8 = (byte) r12     // Catch:{ all -> 0x0131 }
            r12 = 194(0xc2, float:2.72E-43)
            byte r15 = r6[r12]     // Catch:{ all -> 0x0131 }
            short r15 = (short) r15     // Catch:{ all -> 0x0131 }
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            ag(r8, r15, r0, r12)     // Catch:{ all -> 0x0131 }
            r8 = r12[r9]     // Catch:{ all -> 0x0131 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x0131 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x0131 }
            java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x0131 }
            r12[r9] = r8     // Catch:{ all -> 0x0131 }
            java.lang.reflect.Method r4 = r7.getMethod(r4, r12)     // Catch:{ all -> 0x0131 }
            r7 = 0
            java.lang.Object r4 = r4.invoke(r7, r14)     // Catch:{ all -> 0x0131 }
            r7 = 219(0xdb, float:3.07E-43)
            byte r8 = r6[r7]     // Catch:{ all -> 0x0131 }
            byte r7 = (byte) r8     // Catch:{ all -> 0x0131 }
            byte r8 = r6[r17]     // Catch:{ all -> 0x0131 }
            short r8 = (short) r8     // Catch:{ all -> 0x0131 }
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            ag(r7, r8, r13, r12)     // Catch:{ all -> 0x0131 }
            r7 = r12[r9]     // Catch:{ all -> 0x0131 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x0131 }
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch:{ all -> 0x0131 }
            int r8 = f10488Y     // Catch:{ all -> 0x0131 }
            r12 = 2
            int r8 = r8 >>> r12
            byte r8 = (byte) r8     // Catch:{ all -> 0x0131 }
            r12 = 13
            byte r6 = r6[r12]     // Catch:{ all -> 0x0131 }
            short r6 = (short) r6     // Catch:{ all -> 0x0131 }
            r12 = 1134(0x46e, float:1.589E-42)
            short r12 = (short) r12     // Catch:{ all -> 0x0131 }
            java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ all -> 0x0131 }
            ag(r8, r6, r12, r13)     // Catch:{ all -> 0x0131 }
            r6 = r13[r9]     // Catch:{ all -> 0x0131 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0131 }
            r8 = 0
            java.lang.reflect.Method r6 = r7.getMethod(r6, r8)     // Catch:{ all -> 0x0131 }
            java.lang.Object r4 = r6.invoke(r4, r8)     // Catch:{ all -> 0x0131 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ all -> 0x0131 }
            int r4 = r4.intValue()     // Catch:{ all -> 0x0131 }
            r3[r5] = r4     // Catch:{ all -> 0x012e }
            int r5 = r5 + r10
            r4 = 219(0xdb, float:3.07E-43)
            r15 = 194(0xc2, float:2.72E-43)
            goto L_0x0090
        L_0x012e:
            r0 = move-exception
            goto L_0x077c
        L_0x0131:
            r0 = move-exception
            goto L_0x0774
        L_0x0134:
            r0 = 0
        L_0x0135:
            int r2 = r0 + 1
            r0 = r3[r0]     // Catch:{ all -> 0x016e }
            int r0 = r11.b(r0)     // Catch:{ all -> 0x016e }
            r4 = 25
            r5 = 31
            r13 = 40
            r14 = 6
            r15 = 7
            r6 = 18
            r7 = 3
            r8 = 4
            switch(r0) {
                case -104: goto L_0x0742;
                case -103: goto L_0x0726;
                case -102: goto L_0x0719;
                case -101: goto L_0x06ff;
                case -100: goto L_0x06f2;
                case -99: goto L_0x06da;
                case -98: goto L_0x06cd;
                case -97: goto L_0x06b3;
                case -96: goto L_0x06ae;
                case -95: goto L_0x06a1;
                case -94: goto L_0x068d;
                case -93: goto L_0x0680;
                case -92: goto L_0x0673;
                case -91: goto L_0x065f;
                case -90: goto L_0x0652;
                case -89: goto L_0x0645;
                case -88: goto L_0x0631;
                case -87: goto L_0x0618;
                case -86: goto L_0x0612;
                case -85: goto L_0x0605;
                case -84: goto L_0x05f1;
                case -83: goto L_0x05e4;
                case -82: goto L_0x05d7;
                case -81: goto L_0x05c3;
                case -80: goto L_0x05ab;
                case -79: goto L_0x059a;
                case -78: goto L_0x057f;
                case -77: goto L_0x056f;
                case -76: goto L_0x0565;
                case -75: goto L_0x055b;
                case -74: goto L_0x0543;
                case -73: goto L_0x052f;
                case -72: goto L_0x0520;
                case -71: goto L_0x051b;
                case -70: goto L_0x0515;
                case -69: goto L_0x04fe;
                case -68: goto L_0x04f3;
                case -67: goto L_0x04b2;
                case -66: goto L_0x0495;
                case -65: goto L_0x0467;
                case -64: goto L_0x0459;
                case -63: goto L_0x0450;
                case -62: goto L_0x0447;
                case -61: goto L_0x0437;
                case -60: goto L_0x041c;
                case -59: goto L_0x03ff;
                case -58: goto L_0x037f;
                case -57: goto L_0x0379;
                case -56: goto L_0x0365;
                case -55: goto L_0x0351;
                case -54: goto L_0x034b;
                case -53: goto L_0x0345;
                case -52: goto L_0x032d;
                case -51: goto L_0x0327;
                case -50: goto L_0x0311;
                case -49: goto L_0x02fb;
                case -48: goto L_0x02f7;
                case -47: goto L_0x02f3;
                case -46: goto L_0x02ef;
                case -45: goto L_0x02eb;
                case -44: goto L_0x02e0;
                case -43: goto L_0x02dc;
                case -42: goto L_0x02d8;
                case -41: goto L_0x02cd;
                case -40: goto L_0x02c9;
                case -39: goto L_0x02be;
                case -38: goto L_0x02ba;
                case -37: goto L_0x02b6;
                case -36: goto L_0x02ab;
                case -35: goto L_0x02a7;
                case -34: goto L_0x02a3;
                case -33: goto L_0x029f;
                case -32: goto L_0x0294;
                case -31: goto L_0x0290;
                case -30: goto L_0x028c;
                case -29: goto L_0x0281;
                case -28: goto L_0x027d;
                case -27: goto L_0x0279;
                case -26: goto L_0x0275;
                case -25: goto L_0x0271;
                case -24: goto L_0x0266;
                case -23: goto L_0x0262;
                case -22: goto L_0x025e;
                case -21: goto L_0x0253;
                case -20: goto L_0x0241;
                case -19: goto L_0x023c;
                case -18: goto L_0x0230;
                case -17: goto L_0x022c;
                case -16: goto L_0x01ed;
                case -15: goto L_0x01dc;
                case -14: goto L_0x01d8;
                case -13: goto L_0x01d4;
                case -12: goto L_0x01c9;
                case -11: goto L_0x01b3;
                case -10: goto L_0x01b0;
                case -9: goto L_0x01ad;
                case -8: goto L_0x01a1;
                case -7: goto L_0x0190;
                case -6: goto L_0x018d;
                case -5: goto L_0x018a;
                case -4: goto L_0x0181;
                case -3: goto L_0x017c;
                case -2: goto L_0x015a;
                case -1: goto L_0x0157;
                default: goto L_0x014c;
            }     // Catch:{ all -> 0x016e }
        L_0x014c:
            r4 = 0
            r5 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            goto L_0x05c0
        L_0x0157:
            r0 = 132(0x84, float:1.85E-43)
            goto L_0x0135
        L_0x015a:
            r11.f10903d = r10     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch$c r0 = r0.f10518y     // Catch:{ all -> 0x016e }
            r11.f10906g = r0     // Catch:{ all -> 0x016e }
        L_0x016a:
            r11.b(r10)     // Catch:{ all -> 0x016e }
            goto L_0x014c
        L_0x016e:
            r0 = move-exception
            r4 = 0
            r5 = 28
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            goto L_0x0751
        L_0x017c:
            com.facetec.sdk.ch$c r0 = com.facetec.sdk.ch.c.PRE_SESSION     // Catch:{ all -> 0x016e }
            r11.f10906g = r0     // Catch:{ all -> 0x016e }
            goto L_0x016a
        L_0x0181:
            r11.b(r5)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 6
            goto L_0x0135
        L_0x018a:
            r0 = 225(0xe1, float:3.15E-43)
            goto L_0x0135
        L_0x018d:
            r0 = 25
            goto L_0x0135
        L_0x0190:
            r11.f10903d = r10     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ab r0 = r0.f10498a     // Catch:{ all -> 0x016e }
            r11.f10906g = r0     // Catch:{ all -> 0x016e }
            goto L_0x016a
        L_0x01a1:
            r0 = 32
            r11.b(r0)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 11
            goto L_0x0135
        L_0x01ad:
            r0 = 12
            goto L_0x0135
        L_0x01b0:
            r0 = 23
            goto L_0x0135
        L_0x01b3:
            r11.f10903d = r10     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ab r0 = (com.facetec.sdk.ab) r0     // Catch:{ all -> 0x016e }
            boolean r0 = r0.d()     // Catch:{ all -> 0x016e }
            r11.f10903d = r0     // Catch:{ all -> 0x016e }
        L_0x01c5:
            r11.b(r15)     // Catch:{ all -> 0x016e }
            goto L_0x014c
        L_0x01c9:
            r11.b(r6)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 17
            goto L_0x0135
        L_0x01d4:
            r0 = 246(0xf6, float:3.45E-43)
            goto L_0x0135
        L_0x01d8:
            r0 = 244(0xf4, float:3.42E-43)
            goto L_0x0135
        L_0x01dc:
            r11.f10903d = r10     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x016e }
            boolean r0 = r0.f10500e     // Catch:{ all -> 0x016e }
            r11.f10903d = r0     // Catch:{ all -> 0x016e }
            goto L_0x01c5
        L_0x01ed:
            r4 = 2
            r11.f10903d = r4     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x016e }
            r11.b(r14)     // Catch:{ all -> 0x016e }
            int r4 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r4 == 0) goto L_0x0203
            r4 = 1
            goto L_0x0204
        L_0x0203:
            r4 = 0
        L_0x0204:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch:{ all -> 0x016e }
            r5 = 2
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x016e }
            r6[r9] = r0     // Catch:{ all -> 0x016e }
            r6[r10] = r4     // Catch:{ all -> 0x016e }
            int r20 = com.facetec.sdk.po.d()     // Catch:{ all -> 0x016e }
            int r22 = com.facetec.sdk.od.d.b()     // Catch:{ all -> 0x016e }
            int r24 = com.facetec.sdk.om.c()     // Catch:{ all -> 0x016e }
            int r19 = com.facetec.sdk.po.d()     // Catch:{ all -> 0x016e }
            r21 = 185755979(0xb12694b, float:2.819779E-32)
            r23 = -185755975(0xfffffffff4ed96b9, float:-1.5058977E32)
            r25 = r6
            d(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x016e }
            goto L_0x014c
        L_0x022c:
            r0 = 211(0xd3, float:2.96E-43)
            goto L_0x0135
        L_0x0230:
            r0 = 34
            r11.b(r0)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 == 0) goto L_0x023a
            r9 = 1
        L_0x023a:
            monitor-exit(r26)
            return r9
        L_0x023c:
            v()     // Catch:{ all -> 0x016e }
            goto L_0x014c
        L_0x0241:
            r11.f10903d = r10     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x016e }
            int r0 = r0.f10516v     // Catch:{ all -> 0x016e }
            r11.f10903d = r0     // Catch:{ all -> 0x016e }
            goto L_0x01c5
        L_0x0253:
            r11.b(r6)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 30
            goto L_0x0135
        L_0x025e:
            r0 = 241(0xf1, float:3.38E-43)
            goto L_0x0135
        L_0x0262:
            r0 = 239(0xef, float:3.35E-43)
            goto L_0x0135
        L_0x0266:
            r11.b(r6)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 36
            goto L_0x0135
        L_0x0271:
            r0 = 37
            goto L_0x0135
        L_0x0275:
            r0 = 39
            goto L_0x0135
        L_0x0279:
            r0 = 135(0x87, float:1.89E-43)
            goto L_0x0135
        L_0x027d:
            r0 = 41
            goto L_0x0135
        L_0x0281:
            r11.b(r6)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 45
            goto L_0x0135
        L_0x028c:
            r0 = 198(0xc6, float:2.77E-43)
            goto L_0x0135
        L_0x0290:
            r0 = 53
            goto L_0x0135
        L_0x0294:
            r11.b(r6)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 50
            goto L_0x0135
        L_0x029f:
            r0 = 51
            goto L_0x0135
        L_0x02a3:
            r0 = 138(0x8a, float:1.93E-43)
            goto L_0x0135
        L_0x02a7:
            r0 = 55
            goto L_0x0135
        L_0x02ab:
            r11.b(r6)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 58
            goto L_0x0135
        L_0x02b6:
            r0 = 150(0x96, float:2.1E-43)
            goto L_0x0135
        L_0x02ba:
            r0 = 63
            goto L_0x0135
        L_0x02be:
            r11.b(r6)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 62
            goto L_0x0135
        L_0x02c9:
            r0 = 79
            goto L_0x0135
        L_0x02cd:
            r11.b(r6)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 67
            goto L_0x0135
        L_0x02d8:
            r0 = 256(0x100, float:3.59E-43)
            goto L_0x0135
        L_0x02dc:
            r0 = 254(0xfe, float:3.56E-43)
            goto L_0x0135
        L_0x02e0:
            r11.b(r13)     // Catch:{ all -> 0x016e }
            int r0 = r11.f10900a     // Catch:{ all -> 0x016e }
            if (r0 != 0) goto L_0x05c0
            r0 = 72
            goto L_0x0135
        L_0x02eb:
            r0 = 73
            goto L_0x0135
        L_0x02ef:
            r0 = 75
            goto L_0x0135
        L_0x02f3:
            r0 = 77
            goto L_0x0135
        L_0x02f7:
            r0 = 142(0x8e, float:1.99E-43)
            goto L_0x0135
        L_0x02fb:
            r4 = 2
            r11.f10903d = r4     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x016e }
            r11.b(r14)     // Catch:{ all -> 0x016e }
            int r4 = r11.f10900a     // Catch:{ all -> 0x016e }
            r0.f10516v = r4     // Catch:{ all -> 0x016e }
            goto L_0x014c
        L_0x0311:
            r4 = 2
            r11.f10903d = r4     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x016e }
            r11.b(r14)     // Catch:{ all -> 0x016e }
            int r4 = r11.f10900a     // Catch:{ all -> 0x016e }
            r0.f10517w = r4     // Catch:{ all -> 0x016e }
            goto L_0x014c
        L_0x0327:
            com.facetec.sdk.cv r0 = com.facetec.sdk.cv.DETECTING_LIGHT_MODE     // Catch:{ all -> 0x016e }
            r11.f10906g = r0     // Catch:{ all -> 0x016e }
            goto L_0x016a
        L_0x032d:
            r4 = 2
            r11.f10903d = r4     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r4 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.cv r4 = (com.facetec.sdk.cv) r4     // Catch:{ all -> 0x016e }
            r0.f10513s = r4     // Catch:{ all -> 0x016e }
            goto L_0x014c
        L_0x0345:
            java.lang.String r0 = "Session is waiting to finish"
            r11.f10906g = r0     // Catch:{ all -> 0x016e }
            goto L_0x016a
        L_0x034b:
            java.lang.String r0 = "Session Finished"
            r11.f10906g = r0     // Catch:{ all -> 0x016e }
            goto L_0x016a
        L_0x0351:
            r11.f10903d = r10     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x016e }
            java.lang.Runnable r0 = r0.D()     // Catch:{ all -> 0x016e }
            r11.f10906g = r0     // Catch:{ all -> 0x016e }
            goto L_0x016a
        L_0x0365:
            r11.f10903d = r10     // Catch:{ all -> 0x016e }
            r11.b(r7)     // Catch:{ all -> 0x016e }
            r11.b(r8)     // Catch:{ all -> 0x016e }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x016e }
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch:{ all -> 0x016e }
            com.facetec.sdk.db r0 = com.facetec.sdk.db.d(r0)     // Catch:{ all -> 0x016e }
            r11.f10906g = r0     // Catch:{ all -> 0x016e }
            goto L_0x016a
        L_0x0379:
            int[] r0 = com.facetec.sdk.ch.AnonymousClass3.f10520c     // Catch:{ all -> 0x016e }
            r11.f10906g = r0     // Catch:{ all -> 0x016e }
            goto L_0x016a
        L_0x037f:
            r11.f10903d = r10     // Catch:{ all -> 0x03f8 }
            r11.b(r7)     // Catch:{ all -> 0x03f8 }
            r11.b(r8)     // Catch:{ all -> 0x03f8 }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x03f8 }
            byte[] r5 = f10489Z     // Catch:{ all -> 0x03ea }
            r18 = 219(0xdb, float:3.07E-43)
            byte r6 = r5[r18]     // Catch:{ all -> 0x03e5 }
            byte r6 = (byte) r6     // Catch:{ all -> 0x03e5 }
            byte r4 = r5[r4]     // Catch:{ all -> 0x03e5 }
            short r4 = (short) r4     // Catch:{ all -> 0x03e5 }
            int r7 = f10488Y     // Catch:{ all -> 0x03e5 }
            r7 = r7 & 943(0x3af, float:1.321E-42)
            short r7 = (short) r7     // Catch:{ all -> 0x03e5 }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ all -> 0x03e5 }
            ag(r6, r4, r7, r8)     // Catch:{ all -> 0x03e5 }
            r4 = r8[r9]     // Catch:{ all -> 0x03e5 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x03e5 }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x03e5 }
            r13 = 67
            byte r6 = (byte) r13
            byte r5 = r5[r12]     // Catch:{ all -> 0x03e2 }
            short r5 = (short) r5     // Catch:{ all -> 0x03e2 }
            r7 = r5 | 145(0x91, float:2.03E-43)
            short r7 = (short) r7     // Catch:{ all -> 0x03e2 }
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ all -> 0x03e2 }
            ag(r6, r5, r7, r8)     // Catch:{ all -> 0x03e2 }
            r5 = r8[r9]     // Catch:{ all -> 0x03e2 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x03e2 }
            r8 = 0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r8)     // Catch:{ all -> 0x03e0 }
            java.lang.Object r0 = r4.invoke(r0, r8)     // Catch:{ all -> 0x03e0 }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x03e0 }
            int r0 = r0.intValue()     // Catch:{ all -> 0x03e0 }
            r11.f10903d = r0     // Catch:{ all -> 0x03d4 }
        L_0x03c8:
            r11.b(r15)     // Catch:{ all -> 0x03d4 }
        L_0x03cb:
            r4 = r8
        L_0x03cc:
            r5 = 13
            r8 = 67
            r16 = 2
            goto L_0x05c0
        L_0x03d4:
            r0 = move-exception
        L_0x03d5:
            r4 = r8
        L_0x03d6:
            r5 = 28
            r7 = 13
            r8 = 67
        L_0x03dc:
            r16 = 2
            goto L_0x0751
        L_0x03e0:
            r0 = move-exception
            goto L_0x03f0
        L_0x03e2:
            r0 = move-exception
            r8 = 0
            goto L_0x03f0
        L_0x03e5:
            r0 = move-exception
            r8 = 0
            r13 = 67
            goto L_0x03f0
        L_0x03ea:
            r0 = move-exception
            r8 = 0
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
        L_0x03f0:
            java.lang.Throwable r4 = r0.getCause()     // Catch:{ all -> 0x03d4 }
            if (r4 == 0) goto L_0x03f7
            throw r4     // Catch:{ all -> 0x03d4 }
        L_0x03f7:
            throw r0     // Catch:{ all -> 0x03d4 }
        L_0x03f8:
            r0 = move-exception
            r8 = 0
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            goto L_0x03d5
        L_0x03ff:
            r4 = 28
            r8 = 0
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r4)     // Catch:{ all -> 0x03d4 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x03d4 }
            if (r0 == r10) goto L_0x0418
            r2 = 2
            if (r0 == r2) goto L_0x0418
            if (r0 == r7) goto L_0x0414
            goto L_0x0517
        L_0x0414:
            r0 = 124(0x7c, float:1.74E-43)
            goto L_0x0135
        L_0x0418:
            r0 = 103(0x67, float:1.44E-43)
            goto L_0x0135
        L_0x041c:
            r8 = 0
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.f10903d = r10     // Catch:{ all -> 0x03d4 }
            r11.b(r7)     // Catch:{ all -> 0x03d4 }
            r11.b(r14)     // Catch:{ all -> 0x03d4 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x03d4 }
            if (r0 == 0) goto L_0x042f
            r0 = 1
            goto L_0x0430
        L_0x042f:
            r0 = 0
        L_0x0430:
            boolean r0 = com.facetec.sdk.cp.c((boolean) r0)     // Catch:{ all -> 0x03d4 }
            r11.f10903d = r0     // Catch:{ all -> 0x03d4 }
            goto L_0x03c8
        L_0x0437:
            r8 = 0
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r6)     // Catch:{ all -> 0x03d4 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x03d4 }
            if (r0 != 0) goto L_0x05c0
            r0 = 107(0x6b, float:1.5E-43)
            goto L_0x0135
        L_0x0447:
            r8 = 0
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 108(0x6c, float:1.51E-43)
            goto L_0x0135
        L_0x0450:
            r8 = 0
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 115(0x73, float:1.61E-43)
            goto L_0x0135
        L_0x0459:
            r8 = 0
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            com.facetec.sdk.c r0 = com.facetec.sdk.C0469c.PRE_SESSION_START_ERROR     // Catch:{ all -> 0x03d4 }
            r11.f10906g = r0     // Catch:{ all -> 0x03d4 }
            r11.b(r10)     // Catch:{ all -> 0x03d4 }
            goto L_0x03cb
        L_0x0467:
            r4 = 0
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.f10903d = r8     // Catch:{ all -> 0x0492 }
            r11.b(r7)     // Catch:{ all -> 0x0492 }
            r11.b(r8)     // Catch:{ all -> 0x0492 }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x0492 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x0492 }
            r11.b(r8)     // Catch:{ all -> 0x0492 }
            java.lang.Object r5 = r11.f10905f     // Catch:{ all -> 0x0492 }
            com.facetec.sdk.c r5 = (com.facetec.sdk.C0469c) r5     // Catch:{ all -> 0x0492 }
            r11.b(r8)     // Catch:{ all -> 0x0492 }
            java.lang.Object r6 = r11.f10905f     // Catch:{ all -> 0x0492 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0492 }
            r11.b(r8)     // Catch:{ all -> 0x0492 }
            java.lang.Object r7 = r11.f10905f     // Catch:{ all -> 0x0492 }
            java.lang.Throwable r7 = (java.lang.Throwable) r7     // Catch:{ all -> 0x0492 }
            com.facetec.sdk.C0497q.d((android.content.Context) r0, (com.facetec.sdk.C0469c) r5, (java.lang.String) r6, (java.lang.Throwable) r7)     // Catch:{ all -> 0x0492 }
            goto L_0x03cc
        L_0x0492:
            r0 = move-exception
            goto L_0x03d6
        L_0x0495:
            r4 = 0
            r5 = 2
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.f10903d = r5     // Catch:{ all -> 0x0492 }
            r11.b(r7)     // Catch:{ all -> 0x0492 }
            r11.b(r8)     // Catch:{ all -> 0x0492 }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x0492 }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x0492 }
            r11.b(r8)     // Catch:{ all -> 0x0492 }
            java.lang.Object r5 = r11.f10905f     // Catch:{ all -> 0x0492 }
            com.facetec.sdk.ch$c r5 = (com.facetec.sdk.ch.c) r5     // Catch:{ all -> 0x0492 }
            r0.f10518y = r5     // Catch:{ all -> 0x0492 }
            goto L_0x03cc
        L_0x04b2:
            r4 = 0
            r5 = 2
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.f10903d = r5     // Catch:{ all -> 0x04ef }
            r11.b(r7)     // Catch:{ all -> 0x04ef }
            r11.b(r8)     // Catch:{ all -> 0x04ef }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x04ef }
            com.facetec.sdk.ch r0 = (com.facetec.sdk.ch) r0     // Catch:{ all -> 0x04ef }
            r11.b(r8)     // Catch:{ all -> 0x04ef }
            java.lang.Object r5 = r11.f10905f     // Catch:{ all -> 0x04ef }
            android.content.Context r5 = (android.content.Context) r5     // Catch:{ all -> 0x04ef }
            r6 = 2
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0492 }
            r7[r9] = r0     // Catch:{ all -> 0x0492 }
            r7[r10] = r5     // Catch:{ all -> 0x0492 }
            int r20 = com.facetec.sdk.fz.d.d()     // Catch:{ all -> 0x0492 }
            int r22 = com.facetec.sdk.po.d()     // Catch:{ all -> 0x0492 }
            int r24 = com.facetec.sdk.bp.d()     // Catch:{ all -> 0x0492 }
            int r19 = com.facetec.sdk.bp.d()     // Catch:{ all -> 0x0492 }
            r21 = -632207104(0xffffffffda514900, float:-1.47271336E16)
            r23 = 632207106(0x25aeb702, float:3.03082E-16)
            r25 = r7
            d(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0492 }
            goto L_0x03cc
        L_0x04ef:
            r0 = move-exception
            r6 = 2
            goto L_0x03d6
        L_0x04f3:
            r4 = 0
            r6 = 2
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            com.facetec.sdk.du.c()     // Catch:{ all -> 0x0492 }
            goto L_0x03cc
        L_0x04fe:
            r4 = 0
            r6 = 2
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.f10903d = r10     // Catch:{ all -> 0x0492 }
            r11.b(r7)     // Catch:{ all -> 0x0492 }
            r11.b(r8)     // Catch:{ all -> 0x0492 }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x0492 }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x0492 }
            e((android.content.Context) r0)     // Catch:{ all -> 0x0492 }
            goto L_0x03cc
        L_0x0515:
            r18 = 219(0xdb, float:3.07E-43)
        L_0x0517:
            r0 = 130(0x82, float:1.82E-43)
            goto L_0x0135
        L_0x051b:
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 1
            goto L_0x0135
        L_0x0520:
            r4 = 0
            r6 = 2
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            int r0 = f10487X     // Catch:{ all -> 0x0492 }
            r11.f10903d = r0     // Catch:{ all -> 0x0492 }
            r11.b(r15)     // Catch:{ all -> 0x0492 }
            goto L_0x03cc
        L_0x052f:
            r4 = 0
            r6 = 2
            r13 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.f10903d = r10     // Catch:{ all -> 0x0492 }
            r11.b(r7)     // Catch:{ all -> 0x0492 }
            r11.b(r14)     // Catch:{ all -> 0x0492 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x0492 }
            f10483T = r0     // Catch:{ all -> 0x0492 }
            goto L_0x03cc
        L_0x0543:
            r4 = 0
            r6 = 2
            r8 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r13)     // Catch:{ all -> 0x0554 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x0554 }
            if (r0 != 0) goto L_0x05c0
            r0 = 160(0xa0, float:2.24E-43)
            goto L_0x0135
        L_0x0554:
            r0 = move-exception
            r5 = 28
            r7 = 13
            goto L_0x03dc
        L_0x055b:
            r4 = 0
            r6 = 2
            r8 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 251(0xfb, float:3.52E-43)
            goto L_0x0135
        L_0x0565:
            r4 = 0
            r6 = 2
            r8 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 249(0xf9, float:3.49E-43)
            goto L_0x0135
        L_0x056f:
            r4 = 0
            r5 = 13
            r6 = 2
            r8 = 67
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r5)     // Catch:{ all -> 0x0554 }
            java.lang.Object r0 = r11.f10905f     // Catch:{ all -> 0x0554 }
            java.lang.Throwable r0 = (java.lang.Throwable) r0     // Catch:{ all -> 0x0554 }
            throw r0     // Catch:{ all -> 0x0554 }
        L_0x057f:
            r4 = 0
            r5 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r6)     // Catch:{ all -> 0x0593 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x0593 }
            if (r0 != 0) goto L_0x05c0
            r0 = 168(0xa8, float:2.35E-43)
            goto L_0x0135
        L_0x0593:
            r0 = move-exception
            r5 = 28
            r7 = 13
            goto L_0x0751
        L_0x059a:
            r4 = 0
            r5 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            int r0 = f10483T     // Catch:{ all -> 0x0593 }
            r11.f10903d = r0     // Catch:{ all -> 0x0593 }
            r11.b(r15)     // Catch:{ all -> 0x0593 }
            goto L_0x05c0
        L_0x05ab:
            r4 = 0
            r5 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.f10903d = r10     // Catch:{ all -> 0x0593 }
            r11.b(r7)     // Catch:{ all -> 0x0593 }
            r11.b(r14)     // Catch:{ all -> 0x0593 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x0593 }
            f10487X = r0     // Catch:{ all -> 0x0593 }
        L_0x05c0:
            r0 = r2
            goto L_0x0135
        L_0x05c3:
            r4 = 0
            r5 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r6)     // Catch:{ all -> 0x0593 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x0593 }
            if (r0 != 0) goto L_0x05c0
            r0 = 177(0xb1, float:2.48E-43)
            goto L_0x0135
        L_0x05d7:
            r4 = 0
            r5 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 178(0xb2, float:2.5E-43)
            goto L_0x0135
        L_0x05e4:
            r4 = 0
            r5 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 68
            goto L_0x0135
        L_0x05f1:
            r4 = 0
            r5 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r13)     // Catch:{ all -> 0x0593 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x0593 }
            if (r0 != 0) goto L_0x05c0
            r0 = 188(0xbc, float:2.63E-43)
            goto L_0x0135
        L_0x0605:
            r4 = 0
            r5 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 190(0xbe, float:2.66E-43)
            goto L_0x0135
        L_0x0612:
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 31
            goto L_0x0135
        L_0x0618:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r6)     // Catch:{ all -> 0x062c }
            int r0 = r11.f10900a     // Catch:{ all -> 0x062c }
            if (r0 != 0) goto L_0x05c0
            r0 = 197(0xc5, float:2.76E-43)
            goto L_0x0135
        L_0x062c:
            r0 = move-exception
            r5 = 28
            goto L_0x0751
        L_0x0631:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r6)     // Catch:{ all -> 0x062c }
            int r0 = r11.f10900a     // Catch:{ all -> 0x062c }
            if (r0 != 0) goto L_0x05c0
            r0 = 209(0xd1, float:2.93E-43)
            goto L_0x0135
        L_0x0645:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 210(0xd2, float:2.94E-43)
            goto L_0x0135
        L_0x0652:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 46
            goto L_0x0135
        L_0x065f:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r6)     // Catch:{ all -> 0x062c }
            int r0 = r11.f10900a     // Catch:{ all -> 0x062c }
            if (r0 != 0) goto L_0x05c0
            r0 = 221(0xdd, float:3.1E-43)
            goto L_0x0135
        L_0x0673:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 222(0xde, float:3.11E-43)
            goto L_0x0135
        L_0x0680:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 146(0x92, float:2.05E-43)
            goto L_0x0135
        L_0x068d:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r13)     // Catch:{ all -> 0x062c }
            int r0 = r11.f10900a     // Catch:{ all -> 0x062c }
            if (r0 != 0) goto L_0x05c0
            r0 = 236(0xec, float:3.31E-43)
            goto L_0x0135
        L_0x06a1:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 237(0xed, float:3.32E-43)
            goto L_0x0135
        L_0x06ae:
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 7
            goto L_0x0135
        L_0x06b3:
            r4 = 0
            r5 = 28
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r5)     // Catch:{ all -> 0x062c }
            int r0 = r11.f10900a     // Catch:{ all -> 0x062c }
            r2 = 43
            if (r0 == r2) goto L_0x06c9
            goto L_0x0275
        L_0x06c9:
            r0 = 179(0xb3, float:2.51E-43)
            goto L_0x0135
        L_0x06cd:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 238(0xee, float:3.34E-43)
            goto L_0x0135
        L_0x06da:
            r4 = 0
            r5 = 28
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r5)     // Catch:{ all -> 0x062c }
            int r0 = r11.f10900a     // Catch:{ all -> 0x062c }
            if (r0 == 0) goto L_0x06ee
            goto L_0x01b0
        L_0x06ee:
            r0 = 18
            goto L_0x0135
        L_0x06f2:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 243(0xf3, float:3.4E-43)
            goto L_0x0135
        L_0x06ff:
            r4 = 0
            r5 = 28
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r5)     // Catch:{ all -> 0x062c }
            int r0 = r11.f10900a     // Catch:{ all -> 0x062c }
            if (r0 == 0) goto L_0x0715
            r0 = 162(0xa2, float:2.27E-43)
            goto L_0x0135
        L_0x0715:
            r0 = 59
            goto L_0x0135
        L_0x0719:
            r4 = 0
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 248(0xf8, float:3.48E-43)
            goto L_0x0135
        L_0x0726:
            r4 = 0
            r5 = 28
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r11.b(r5)     // Catch:{ all -> 0x0740 }
            int r0 = r11.f10900a     // Catch:{ all -> 0x0740 }
            r2 = 47
            if (r0 == r2) goto L_0x073c
            goto L_0x02eb
        L_0x073c:
            r0 = 169(0xa9, float:2.37E-43)
            goto L_0x0135
        L_0x0740:
            r0 = move-exception
            goto L_0x0751
        L_0x0742:
            r4 = 0
            r5 = 28
            r7 = 13
            r8 = 67
            r16 = 2
            r18 = 219(0xdb, float:3.07E-43)
            r0 = 253(0xfd, float:3.55E-43)
            goto L_0x0135
        L_0x0751:
            r6 = 163(0xa3, float:2.28E-43)
            if (r2 < r6) goto L_0x075e
            r6 = 169(0xa9, float:2.37E-43)
            if (r2 > r6) goto L_0x0760
            r2 = 161(0xa1, float:2.26E-43)
            r13 = 198(0xc6, float:2.77E-43)
            goto L_0x076a
        L_0x075e:
            r6 = 169(0xa9, float:2.37E-43)
        L_0x0760:
            r13 = 193(0xc1, float:2.7E-43)
            if (r2 < r13) goto L_0x0773
            r13 = 198(0xc6, float:2.77E-43)
            if (r2 > r13) goto L_0x0773
            r2 = 189(0xbd, float:2.65E-43)
        L_0x076a:
            r11.f10906g = r0     // Catch:{ all -> 0x012e }
            r0 = 70
            r11.b(r0)     // Catch:{ all -> 0x012e }
            goto L_0x05c0
        L_0x0773:
            throw r0     // Catch:{ all -> 0x012e }
        L_0x0774:
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ all -> 0x012e }
            if (r2 == 0) goto L_0x077b
            throw r2     // Catch:{ all -> 0x012e }
        L_0x077b:
            throw r0     // Catch:{ all -> 0x012e }
        L_0x077c:
            monitor-exit(r26)     // Catch:{ all -> 0x012e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ch.c(android.content.Context, boolean):boolean");
    }

    public final void c() {
        int a3 = bu.AnonymousClass1.a();
        int a7 = bu.AnonymousClass1.a();
        int b9 = at.b();
        d(bu.AnonymousClass1.a(), a3, -332282558, a7, 332282567, b9, new Object[]{this});
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        C0491n nVar = objArr[0];
        if (nVar != null) {
            int i6 = f10487X + 33;
            f10483T = i6 % 128;
            if (i6 % 2 == 0) {
                nVar.b(f10491d, C0497q.e.WAYPOINT_UPLOAD);
            } else {
                nVar.b(f10491d, C0497q.e.WAYPOINT_UPLOAD);
                throw null;
            }
        }
        f10483T = (f10487X + 17) % 128;
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e(WeakReference weakReference) {
        int a3 = bu.AnonymousClass1.a();
        int d9 = bp.d();
        int e9 = FaceTecSize.e();
        d(po.d(), a3, -469656241, d9, 469656248, e9, new Object[]{weakReference});
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        f10487X = (f10483T + 9) % 128;
        C0485k.b();
        int i6 = f10483T + 13;
        f10487X = i6 % 128;
        if (i6 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(C0491n nVar) {
        if (nVar != null) {
            f10483T = (f10487X + 19) % 128;
            nVar.b(f10491d, C0497q.e.WAYPOINT_UPLOAD);
        }
        int i6 = f10483T + 13;
        f10487X = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 58 / 0;
        }
    }

    private synchronized <T> List<T> d(ArrayList<WeakReference<T>> arrayList) {
        ArrayList arrayList2;
        arrayList2 = new ArrayList(arrayList.size());
        Iterator<WeakReference<T>> it = arrayList.iterator();
        while (!(!it.hasNext())) {
            f10483T = (f10487X + 123) % 128;
            Object obj = it.next().get();
            if (obj != null) {
                arrayList2.add(obj);
                f10487X = (f10483T + 89) % 128;
            }
        }
        return arrayList2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(Context context) {
        Iterator<UsbDevice> it;
        String str;
        av.c("UMT");
        av.b("UMT");
        av.c("UDT");
        HashMap<String, UsbDevice> deviceList = ((UsbManager) context.getApplicationContext().getSystemService("usb")).getDeviceList();
        av.b("UDT");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        Iterator<UsbDevice> it2 = deviceList.values().iterator();
        boolean z9 = false;
        while (it2.hasNext()) {
            UsbDevice next = it2.next();
            if (next != null) {
                f10487X = (f10483T + 19) % 128;
                String deviceName = next.getDeviceName();
                String valueOf = String.valueOf(next.getDeviceClass());
                String str2 = "FT_NULL";
                if (next.getManufacturerName() != null) {
                    str = next.getManufacturerName().trim();
                } else {
                    f10483T = (f10487X + 47) % 128;
                    str = str2;
                }
                if (next.getProductName() != null) {
                    str2 = next.getProductName().trim();
                }
                sb.append(deviceName);
                byte[] bArr = f10489Z;
                byte b9 = (byte) bArr[33];
                short s3 = (short) b9;
                it = it2;
                Object[] objArr = new Object[1];
                ag(b9, s3, (short) (s3 | 1175), objArr);
                sb.append((String) objArr[0]);
                sb2.append(valueOf);
                byte b10 = (byte) bArr[33];
                short s9 = (short) b10;
                Object[] objArr2 = new Object[1];
                ag(b10, s9, (short) (s9 | 1175), objArr2);
                sb2.append((String) objArr2[0]);
                sb3.append(str);
                byte b11 = (byte) bArr[33];
                short s10 = (short) b11;
                Object[] objArr3 = new Object[1];
                ag(b11, s10, (short) (s10 | 1175), objArr3);
                sb3.append((String) objArr3[0]);
                sb4.append(str2);
                byte b12 = (byte) bArr[33];
                short s11 = (short) b12;
                Object[] objArr4 = new Object[1];
                ag(b12, s11, (short) (s11 | 1175), objArr4);
                sb4.append((String) objArr4[0]);
                f10483T = (f10487X + 125) % 128;
                z9 = true;
            } else {
                it = it2;
            }
            it2 = it;
        }
        cp.M(as.f9784B, z9);
        cp.H(as.f9787E, sb.toString());
        cp.H(as.f9791I, sb2.toString());
        cp.H(as.f9788F, sb3.toString());
        cp.H(as.f9789G, sb4.toString());
        cp.H(as.f9792J, String.valueOf(av.e("UMT")));
        cp.H(as.f9796N, String.valueOf(av.e("UDT")));
    }

    private void d(byte[] bArr, int i6, int i9, int i10, Boolean bool) {
        int b9 = ec.b();
        int b10 = ec.b();
        int e9 = FaceTecSize.e();
        d(fa.AnonymousClass14.d(), b9, 766009516, b10, -766009511, e9, new Object[]{this, bArr, Integer.valueOf(i6), Integer.valueOf(i9), Integer.valueOf(i10), bool});
    }
}
