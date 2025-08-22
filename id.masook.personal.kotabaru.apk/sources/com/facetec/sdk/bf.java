package com.facetec.sdk;

import I.C0034c;
import M.c;
import V.n0;
import android.animation.Animator;
import android.app.Activity;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.WindowInsetsCompat;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.facetec.sdk.C0497q;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.aq;
import com.facetec.sdk.au;
import com.facetec.sdk.bg;
import com.facetec.sdk.bn;
import com.facetec.sdk.bu;
import com.facetec.sdk.by;
import com.facetec.sdk.cu;
import com.facetec.sdk.dc;
import com.facetec.sdk.du;
import com.facetec.sdk.fa;
import com.facetec.sdk.fv;
import com.facetec.sdk.gd;
import com.facetec.sdk.gk;
import com.facetec.sdk.ox;
import com.facetec.sdk.pe;
import com.facetec.sdk.qc;
import com.facetec.sdk.qj;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import org.json.JSONObject;

abstract class bf extends bg implements C0034c, dc.b {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static char[] aM = {2984, 2971, 2989, 2975, 2970, 2960, 3035, 2974, 3006, 2944, 2973, 2988, 2964, 3022, 2965, 2990, 2966, 2969, 3007, 2967, 2947, 2962, 2993, 2961};
    private static int aN = 0;
    private static int aO = 11143689;
    private static boolean aP = true;
    private static boolean aQ = true;
    private static int aS = 1;

    /* renamed from: A  reason: collision with root package name */
    bn f9998A;

    /* renamed from: B  reason: collision with root package name */
    FaceTecSessionResult f9999B;

    /* renamed from: C  reason: collision with root package name */
    FaceTecIDScanNextStep f10000C = FaceTecIDScanNextStep.SELECTION_SCREEN;

    /* renamed from: D  reason: collision with root package name */
    boolean f10001D = false;

    /* renamed from: E  reason: collision with root package name */
    boolean f10002E = false;

    /* renamed from: F  reason: collision with root package name */
    protected boolean f10003F;

    /* renamed from: G  reason: collision with root package name */
    e f10004G = e.NOT_STARTED;

    /* renamed from: H  reason: collision with root package name */
    Bitmap f10005H;

    /* renamed from: I  reason: collision with root package name */
    boolean f10006I = false;

    /* renamed from: J  reason: collision with root package name */
    da f10007J;

    /* renamed from: K  reason: collision with root package name */
    View f10008K;

    /* renamed from: L  reason: collision with root package name */
    ImageView f10009L;

    /* renamed from: M  reason: collision with root package name */
    private volatile ce f10010M;

    /* renamed from: N  reason: collision with root package name */
    bx f10011N;

    /* renamed from: O  reason: collision with root package name */
    private volatile bq f10012O;

    /* renamed from: P  reason: collision with root package name */
    private volatile byte[] f10013P;
    private volatile byte[][] Q;

    /* renamed from: R  reason: collision with root package name */
    private volatile byte[][] f10014R;

    /* renamed from: S  reason: collision with root package name */
    private volatile C0465a f10015S;

    /* renamed from: T  reason: collision with root package name */
    private boolean f10016T = false;

    /* renamed from: U  reason: collision with root package name */
    private boolean f10017U = false;

    /* renamed from: V  reason: collision with root package name */
    private volatile dd f10018V;

    /* renamed from: W  reason: collision with root package name */
    private boolean f10019W = false;

    /* renamed from: X  reason: collision with root package name */
    private boolean f10020X = false;

    /* renamed from: Y  reason: collision with root package name */
    private boolean f10021Y = false;

    /* renamed from: Z  reason: collision with root package name */
    private boolean f10022Z = false;
    private boolean aA = false;
    private bp aB = new bp();
    private Timer aC;
    private TimerTask aD;
    private TimerTask aE;
    private Timer aF;
    private JSONObject aG = null;
    private boolean aH = false;
    private final Object aI = new Object();
    private cq aJ;
    private boolean aK = false;
    private cu.e aL = cu.e.DEFAULT;
    private boolean aa = false;
    private boolean ab = false;
    private boolean ac = false;
    private boolean ad = false;
    private boolean ae = false;
    private boolean af = false;
    private boolean ag = false;
    private boolean ah = false;
    private boolean ai = false;
    private boolean aj = false;
    private boolean ak = false;
    private boolean al = false;
    private ah am;
    private boolean an = false;
    private boolean ao = false;
    private View ap;
    private int aq;
    private RelativeLayout ar;
    private RelativeLayout as;
    private RelativeLayout at;
    private RelativeLayout au;
    private boolean av = false;
    private LinearLayout aw;
    private int ax = 0;
    private String ay;
    private FaceTecIDScanResult az;

    /* renamed from: b  reason: collision with root package name */
    private volatile ay f10023b;

    /* renamed from: f  reason: collision with root package name */
    volatile cw f10024f;

    /* renamed from: g  reason: collision with root package name */
    volatile bt f10025g;

    /* renamed from: h  reason: collision with root package name */
    String f10026h = "";

    /* renamed from: i  reason: collision with root package name */
    private volatile cu f10027i;
    boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    float f10028k;

    /* renamed from: l  reason: collision with root package name */
    C0491n f10029l;

    /* renamed from: m  reason: collision with root package name */
    boolean f10030m = false;

    /* renamed from: n  reason: collision with root package name */
    float f10031n;

    /* renamed from: o  reason: collision with root package name */
    String f10032o;

    /* renamed from: p  reason: collision with root package name */
    int f10033p = 0;

    /* renamed from: q  reason: collision with root package name */
    boolean f10034q = false;

    /* renamed from: r  reason: collision with root package name */
    by f10035r;

    /* renamed from: s  reason: collision with root package name */
    boolean f10036s = false;

    /* renamed from: t  reason: collision with root package name */
    boolean f10037t = false;

    /* renamed from: u  reason: collision with root package name */
    RelativeLayout f10038u;

    /* renamed from: v  reason: collision with root package name */
    RelativeLayout f10039v;

    /* renamed from: w  reason: collision with root package name */
    View f10040w;
    RelativeLayout x;

    /* renamed from: y  reason: collision with root package name */
    ImageView f10041y;

    /* renamed from: z  reason: collision with root package name */
    String f10042z;

    /* renamed from: com.facetec.sdk.bf$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10043a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|(3:13|14|16)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|16) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.FaceTecSDKStatus[] r0 = com.facetec.sdk.FaceTecSDKStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10043a = r0
                com.facetec.sdk.FaceTecSDKStatus r1 = com.facetec.sdk.FaceTecSDKStatus.INVALID_DEVICE_KEY_IDENTIFIER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10043a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.FaceTecSDKStatus r1 = com.facetec.sdk.FaceTecSDKStatus.NETWORK_ISSUES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10043a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.FaceTecSDKStatus r1 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_LOCKED_OUT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10043a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.FaceTecSDKStatus r1 = com.facetec.sdk.FaceTecSDKStatus.ENCRYPTION_KEY_INVALID     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10043a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.FaceTecSDKStatus r1 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_IN_LANDSCAPE_MODE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10043a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.FaceTecSDKStatus r1 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_IN_REVERSE_PORTRAIT_MODE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10043a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.facetec.sdk.FaceTecSDKStatus r1 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_NOT_SUPPORTED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.AnonymousClass1.<clinit>():void");
        }
    }

    @FunctionalInterface
    public interface d {
        byte[] getIdScanBytes(String str);
    }

    public enum e {
        NOT_STARTED,
        PRE_SESSION_STARTED,
        FACESCAN_SESSION_STARTED
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$g(int r6, short r7, short r8) {
        /*
            int r8 = r8 * 7
            int r8 = r8 + 66
            int r7 = r7 * 2
            int r7 = 3 - r7
            int r6 = r6 * 4
            int r0 = r6 + 1
            byte[] r1 = $$c
            byte[] r0 = new byte[r0]
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L_0x0017
            r4 = r6
            r8 = r7
            goto L_0x002b
        L_0x0017:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L_0x0024
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0024:
            int r3 = r3 + 1
            byte r4 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L_0x002b:
            int r7 = r7 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.$$g(int, short, short):java.lang.String");
    }

    static {
        init$2();
        init$1();
        init$0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(cw cwVar) {
        int i6 = aS + 85;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            isFinishing();
            throw null;
        } else if (isFinishing()) {
            aN = (aS + 61) % 128;
        } else {
            getFragmentManager().beginTransaction().replace(this.aq, cwVar, "RetryFaceScan").commitAllowingStateLoss();
            this.f10024f = cwVar;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aA() {
        aS = (aN + 125) % 128;
        if (!F()) {
            int b9 = gk.AnonymousClass1.b();
            int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard;
            int e9 = fa.AnonymousClass5.e();
            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, i6, -1614597918, e9, new Object[]{this}, b9, 1614597919);
            int i9 = aS + 79;
            aN = i9 % 128;
            if (i9 % 2 != 0) {
                throw null;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aB() {
        aN = (aS + 25) % 128;
        e(this.az.getStatus());
        int i6 = aN + 15;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aC() {
        RelativeLayout relativeLayout;
        float f9;
        int i6 = aN + 91;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            this.au.setVisibility(1);
            relativeLayout = this.au;
            f9 = 2.0f;
        } else {
            this.au.setVisibility(0);
            relativeLayout = this.au;
            f9 = 1.0f;
        }
        relativeLayout.setAlpha(f9);
        int i9 = aN + 23;
        aS = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 77 / 0;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aD() {
        int i6 = aS + 51;
        aN = i6 % 128;
        int i9 = i6 % 2;
        R();
        if (i9 != 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aE() {
        int i6 = aN;
        aS = (i6 + 69) % 128;
        C0491n nVar = this.f10029l;
        if (nVar != null) {
            int i9 = i6 + 119;
            aS = i9 % 128;
            if (i9 % 2 != 0) {
                nVar.d();
            } else {
                nVar.d();
                throw null;
            }
        }
        aN = (aS + 103) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aF() {
        aS = (aN + 69) % 128;
        Object[] objArr = {this, Boolean.TRUE};
        int b9 = gd.AnonymousClass6.b();
        e(ox.d.c(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation, -1643045847, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().widthPixels, objArr, b9, 1643045861);
        aS = (aN + 41) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aG() {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode;
        int a3 = qc.c.a();
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode;
        e(gd.AnonymousClass19.b(), a3, -1707580037, i9, new Object[]{this}, i6, 1707580040);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aH() {
        if (!I()) {
            this.ap.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new C0502s0(this, 6)).start();
            if (!this.j) {
                aS = (aN + 43) % 128;
                int c9 = ox.d.c();
                int e9 = fa.AnonymousClass5.e();
                int h5 = ey.h();
                e(gk.AnonymousClass1.b(), e9, -2106554964, h5, new Object[]{this, 0}, c9, 2106554968);
                aN = (aS + 27) % 128;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aI() {
        aS = (aN + 37) % 128;
        int c9 = au.AnonymousClass3.c();
        int e9 = by.AnonymousClass5.e();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().densityDpi;
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard, e9, -1110421543, i6, new Object[]{this}, c9, 1110421555);
        int i9 = aN + 103;
        aS = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 67 / 0;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aJ() {
        aS = (aN + 125) % 128;
        getFragmentManager().beginTransaction().replace(this.aq, this.f10027i, "Results").addToBackStack("zoom").commitAllowingStateLoss();
        int i6 = aS + 121;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 70 / 0;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aK() {
        int i6 = aN + 117;
        aS = i6 % 128;
        if (i6 % 2 != 0) {
            int b9 = gk.AnonymousClass1.b();
            int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard;
            int e9 = fa.AnonymousClass5.e();
            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, i9, -1614597918, e9, new Object[]{this}, b9, 1614597919);
            return;
        }
        int b10 = gk.AnonymousClass1.b();
        int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard;
        int e10 = fa.AnonymousClass5.e();
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, i10, -1614597918, e10, new Object[]{this}, b10, 1614597919);
        throw null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aL() {
        int i6 = aN;
        aS = (i6 + 125) % 128;
        ImageView imageView = this.f10041y;
        if (imageView != null) {
            int i9 = i6 + 1;
            aS = i9 % 128;
            int i10 = i9 % 2;
            imageView.setEnabled(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aM() {
        int i6 = aN + 91;
        aS = i6 % 128;
        if (i6 % 2 != 0) {
            this.f9998A.j();
        } else {
            this.f9998A.j();
            throw null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x038f  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x03fc  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x04d4  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0518  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0678 A[Catch:{ all -> 0x029d }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x06cc  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x074f  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0799  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0815  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void aN() {
        /*
            r36 = this;
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            java.lang.String r2 = ""
            java.lang.String r3 = ""
            java.lang.String r7 = "currentApplication"
            java.lang.String r8 = "android.app.ActivityThread"
            r10 = 0
            r11 = 2
            r12 = 1
            int r13 = aS
            int r13 = r13 + 19
            int r14 = r13 % 128
            aN = r14
            int r13 = r13 % r11
            r14 = 0
            r16 = 1975668760(0x75c25018, float:4.9264164E32)
            r0 = 0
            if (r13 == 0) goto L_0x0076
            java.lang.Object[] r1 = new java.lang.Object[r10]
            int r19 = com.facetec.sdk.pd.e()
            int r21 = com.facetec.sdk.pd.e()
            int r20 = com.facetec.sdk.pp.a()
            int r22 = com.facetec.sdk.pd.e()
            r23 = 82657233(0x4ed3fd1, float:5.577704E-36)
            r18 = -82657233(0xfffffffffb12c02f, float:-7.619733E35)
            r17 = r1
            com.facetec.sdk.cp.c(r17, r18, r19, r20, r21, r22, r23)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r16)
            if (r1 != 0) goto L_0x0070
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r1 = r1 >> 16
            int r2 = r1 + 24
            long r3 = android.os.Process.getElapsedCpuTime()
            r5 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r6 = 0
            int r1 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            int r1 = 1 - r1
            char r3 = (char) r1
            int r1 = android.graphics.Color.green(r10)
            int r4 = r1 + 617
            byte r1 = (byte) r10
            byte r7 = (byte) r1
            int r8 = r7 + -1
            byte r8 = (byte) r8
            java.lang.Object[] r9 = new java.lang.Object[r12]
            aW(r1, r7, r8, r9)
            r1 = r9[r10]
            r7 = r1
            java.lang.String r7 = (java.lang.String) r7
            r8 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r2, r3, r4, r5, r6, r7, r8)
        L_0x0070:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r1.getLong(r0)
            throw r0
        L_0x0076:
            java.lang.Object[] r13 = new java.lang.Object[r10]
            int r19 = com.facetec.sdk.pd.e()
            int r21 = com.facetec.sdk.pd.e()
            int r20 = com.facetec.sdk.pp.a()
            int r22 = com.facetec.sdk.pd.e()
            r23 = 82657233(0x4ed3fd1, float:5.577704E-36)
            r18 = -82657233(0xfffffffffb12c02f, float:-7.619733E35)
            r17 = r13
            com.facetec.sdk.cp.c(r17, r18, r19, r20, r21, r22, r23)
            java.lang.Object r13 = com.facetec.sdk.jf.c((int) r16)
            java.lang.String r4 = ""
            if (r13 != 0) goto L_0x00cf
            int r13 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r13 = r13 >> 16
            int r18 = 24 - r13
            int r13 = android.text.TextUtils.getTrimmedLength(r4)
            char r13 = (char) r13
            long r19 = android.widget.ExpandableListView.getPackedPositionForChild(r10, r10)
            r21 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r22 = 0
            int r9 = (r19 > r14 ? 1 : (r19 == r14 ? 0 : -1))
            int r9 = r9 + 618
            byte r14 = (byte) r10
            byte r15 = (byte) r14
            int r11 = r15 + -1
            byte r11 = (byte) r11
            java.lang.Object[] r5 = new java.lang.Object[r12]
            aW(r14, r15, r11, r5)
            r5 = r5[r10]
            r23 = r5
            java.lang.String r23 = (java.lang.String) r23
            r24 = 0
            r19 = r13
            r20 = r9
            java.lang.Object r13 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)
        L_0x00cf:
            java.lang.reflect.Field r13 = (java.lang.reflect.Field) r13
            long r5 = r13.getLong(r0)
            java.lang.String r11 = ""
            java.lang.String r13 = ""
            r15 = 0
            r19 = -1
            int r21 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r21 == 0) goto L_0x01f8
            int r19 = aN
            int r14 = r19 + 113
            int r14 = r14 % 128
            aS = r14
            r21 = 1998(0x7ce, double:9.87E-321)
            long r5 = r5 + r21
            float r14 = android.util.TypedValue.complexToFraction(r10, r15, r15)
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r14 = 127 - r14
            java.lang.Object[] r15 = new java.lang.Object[r12]
            aX(r0, r0, r14, r13, r15)
            r14 = r15[r10]
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Class r14 = java.lang.Class.forName(r14)
            int r15 = android.os.Process.myTid()
            int r15 = r15 >> 22
            int r15 = 127 - r15
            java.lang.Object[] r9 = new java.lang.Object[r12]
            aX(r0, r0, r15, r11, r9)
            r9 = r9[r10]
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Class[] r15 = new java.lang.Class[r10]
            java.lang.reflect.Method r9 = r14.getDeclaredMethod(r9, r15)
            java.lang.Object[] r14 = new java.lang.Object[r10]
            java.lang.Object r9 = r9.invoke(r0, r14)
            java.lang.Long r9 = (java.lang.Long) r9
            long r14 = r9.longValue()
            int r9 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r9 < 0) goto L_0x01f8
            r5 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r5)
            if (r6 != 0) goto L_0x016b
            float r5 = android.util.TypedValue.complexToFloat(r10)
            r32 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r33 = 0
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r29 = 24 - r5
            int r5 = android.view.ViewConfiguration.getScrollBarSize()
            int r5 = r5 >> 8
            char r5 = (char) r5
            int r6 = android.os.Process.myTid()
            int r6 = r6 >> 22
            int r6 = 617 - r6
            r9 = 2
            byte r14 = (byte) r9
            int r15 = r14 + -2
            byte r9 = (byte) r15
            int r15 = r9 + -1
            byte r15 = (byte) r15
            java.lang.Object[] r0 = new java.lang.Object[r12]
            aW(r14, r9, r15, r0)
            r0 = r0[r10]
            r34 = r0
            java.lang.String r34 = (java.lang.String) r34
            r35 = 0
            r30 = r5
            r31 = r6
            java.lang.Object r6 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)
        L_0x016b:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            r0 = 0
            java.lang.Object r5 = r6.get(r0)
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            r0 = 4
            java.lang.Object[] r6 = new java.lang.Object[r0]
            int[] r0 = new int[r12]
            r6[r12] = r0
            int[] r9 = new int[r12]
            r14 = 2
            r6[r14] = r9
            int[] r9 = new int[r12]
            r14 = 3
            r6[r14] = r9
            r15 = r5[r12]
            int[] r15 = (int[]) r15
            r15 = r15[r10]
            r23 = r5[r14]
            int[] r23 = (int[]) r23
            r14 = r23[r10]
            r5 = r5[r10]
            java.lang.String[] r5 = (java.lang.String[]) r5
            int[] r0 = (int[]) r0
            r0[r10] = r15
            int[] r9 = (int[]) r9
            r9[r10] = r14
            r6[r10] = r5
            java.lang.Class r0 = java.lang.Class.forName(r8)
            java.lang.Class[] r5 = new java.lang.Class[r10]
            java.lang.reflect.Method r0 = r0.getMethod(r7, r5)
            r5 = 0
            java.lang.Object r0 = r0.invoke(r5, r5)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.uiMode
            int r5 = ~r0
            r9 = 557395427(0x21392de3, float:6.274117E-19)
            r9 = r9 | r5
            int r9 = ~r9
            r14 = 239391260(0xe44d21c, float:2.426003E-30)
            r14 = r14 | r9
            int r14 = r14 * -712
            r15 = 870761031(0x33e6c247, float:1.07455485E-7)
            int r14 = r14 + r15
            r15 = -239391261(0xfffffffff1bb2de3, float:-1.8537335E30)
            r5 = r5 | r15
            int r5 = ~r5
            r15 = 796786687(0x2f7dffff, float:2.3101164E-10)
            r0 = r0 | r15
            int r0 = ~r0
            r0 = r0 | r5
            int r0 = r0 * -712
            int r0 = r0 + r14
            r5 = 712(0x2c8, float:9.98E-43)
            r14 = -779933661(0xffffffffd1832823, float:-7.0414262E10)
            r9 = r9 | r14
            r14 = 1039392311(0x3df3de37, float:0.119076185)
            int r0 = android.support.v4.media.session.h.k(r9, r5, r0, r14)
            int r5 = r0 << 13
            r0 = r0 ^ r5
            int r5 = r0 >>> 17
            r0 = r0 ^ r5
            int r5 = r0 << 5
            r0 = r0 ^ r5
            r5 = 2
            r9 = r6[r5]
            int[] r9 = (int[]) r9
            r9[r10] = r0
        L_0x01f5:
            r0 = 3
            goto L_0x0380
        L_0x01f8:
            r0 = 48
            int r5 = android.text.TextUtils.indexOf(r4, r0, r10)
            int r0 = 126 - r5
            java.lang.Object[] r5 = new java.lang.Object[r12]
            r6 = 0
            aX(r6, r6, r0, r3, r5)
            r0 = r5[r10]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Class r0 = java.lang.Class.forName(r0)
            int r5 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r5 = r5 >> 16
            int r5 = r5 + 127
            java.lang.Object[] r9 = new java.lang.Object[r12]
            aX(r6, r6, r5, r2, r9)
            r5 = r9[r10]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Class[] r9 = new java.lang.Class[r12]
            r9[r10] = r1
            java.lang.reflect.Method r0 = r0.getMethod(r5, r9)
            java.lang.Object[] r5 = new java.lang.Object[r12]
            r5[r10] = r36
            java.lang.Object r0 = r0.invoke(r6, r5)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r5 = 3
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x029d }
            r5 = 1039392311(0x3df3de37, float:0.119076185)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x029d }
            r9 = 2
            r6[r9] = r5     // Catch:{ all -> 0x029d }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x029d }
            r6[r12] = r5     // Catch:{ all -> 0x029d }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x029d }
            r6[r10] = r0     // Catch:{ all -> 0x029d }
            r0 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x029d }
            if (r5 != 0) goto L_0x02a0
            int r0 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x029d }
            byte r0 = (byte) r0     // Catch:{ all -> 0x029d }
            int r29 = r0 + 25
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x029d }
            int r0 = r0 >> 16
            char r0 = (char) r0     // Catch:{ all -> 0x029d }
            int r5 = android.os.Process.myPid()     // Catch:{ all -> 0x029d }
            int r5 = r5 >> 22
            int r5 = r5 + 617
            r9 = 2
            byte r14 = (byte) r9     // Catch:{ all -> 0x029d }
            int r15 = r14 + -2
            byte r9 = (byte) r15     // Catch:{ all -> 0x029d }
            int r15 = r9 + -1
            byte r15 = (byte) r15     // Catch:{ all -> 0x029d }
            java.lang.Object[] r10 = new java.lang.Object[r12]     // Catch:{ all -> 0x029d }
            aW(r14, r9, r15, r10)     // Catch:{ all -> 0x029d }
            r9 = 0
            r10 = r10[r9]     // Catch:{ all -> 0x029d }
            r34 = r10
            java.lang.String r34 = (java.lang.String) r34     // Catch:{ all -> 0x029d }
            r10 = 3
            java.lang.Class[] r14 = new java.lang.Class[r10]     // Catch:{ all -> 0x029d }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x029d }
            r14[r9] = r10     // Catch:{ all -> 0x029d }
            r14[r12] = r10     // Catch:{ all -> 0x029d }
            r9 = 2
            r14[r9] = r10     // Catch:{ all -> 0x029d }
            r32 = 89278354(0x5524792, float:9.887298E-36)
            r33 = 0
            r30 = r0
            r31 = r5
            r35 = r14
            java.lang.Object r5 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)     // Catch:{ all -> 0x029d }
            goto L_0x02a0
        L_0x029d:
            r0 = move-exception
            goto L_0x08e6
        L_0x02a0:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x029d }
            r0 = 0
            java.lang.Object r5 = r5.invoke(r0, r6)     // Catch:{ all -> 0x029d }
            r6 = r5
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch:{ all -> 0x029d }
            r0 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r0)
            if (r5 != 0) goto L_0x02ec
            r0 = 0
            int r5 = android.text.TextUtils.indexOf(r4, r4, r0, r0)
            int r29 = 24 - r5
            r9 = 0
            int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r9)
            char r0 = (char) r0
            int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r5 = r5 >> 16
            int r5 = 617 - r5
            r9 = 2
            byte r10 = (byte) r9
            int r14 = r10 + -2
            byte r9 = (byte) r14
            int r14 = r9 + -1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r12]
            aW(r10, r9, r14, r15)
            r9 = 0
            r10 = r15[r9]
            r34 = r10
            java.lang.String r34 = (java.lang.String) r34
            r35 = 0
            r32 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r33 = 0
            r30 = r0
            r31 = r5
            java.lang.Object r5 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)
        L_0x02ec:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r0 = 0
            r5.set(r0, r6)
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ Exception -> 0x08e0 }
            int r5 = r5 >> 16
            int r5 = r5 + 127
            java.lang.Object[] r9 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x08e0 }
            aX(r0, r0, r5, r13, r9)     // Catch:{ Exception -> 0x08e0 }
            r0 = 0
            r5 = r9[r0]     // Catch:{ Exception -> 0x08e0 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x08e0 }
            java.lang.Class r0 = java.lang.Class.forName(r5)     // Catch:{ Exception -> 0x08e0 }
            r5 = 48
            int r9 = android.text.TextUtils.indexOf(r4, r5)     // Catch:{ Exception -> 0x08e0 }
            int r5 = 126 - r9
            java.lang.Object[] r9 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x08e0 }
            r10 = 0
            aX(r10, r10, r5, r11, r9)     // Catch:{ Exception -> 0x08e0 }
            r5 = 0
            r9 = r9[r5]     // Catch:{ Exception -> 0x08e0 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x08e0 }
            java.lang.Class[] r10 = new java.lang.Class[r5]     // Catch:{ Exception -> 0x08e0 }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r9, r10)     // Catch:{ Exception -> 0x08e0 }
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x08e0 }
            r5 = 0
            java.lang.Object r0 = r0.invoke(r5, r9)     // Catch:{ Exception -> 0x08e0 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x08e0 }
            long r9 = r0.longValue()     // Catch:{ Exception -> 0x08e0 }
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r16)
            if (r5 != 0) goto L_0x0374
            int r5 = android.view.ViewConfiguration.getTouchSlop()
            int r5 = r5 >> 8
            int r29 = r5 + 24
            r5 = 48
            r9 = 0
            int r10 = android.text.TextUtils.indexOf(r4, r5, r9)
            int r10 = r10 + r12
            char r5 = (char) r10
            int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r10 = r10 >> 16
            int r10 = 617 - r10
            byte r14 = (byte) r9
            byte r15 = (byte) r14
            int r9 = r15 + -1
            byte r9 = (byte) r9
            r23 = r6
            java.lang.Object[] r6 = new java.lang.Object[r12]
            aW(r14, r15, r9, r6)
            r9 = 0
            r6 = r6[r9]
            r34 = r6
            java.lang.String r34 = (java.lang.String) r34
            r35 = 0
            r32 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r33 = 0
            r30 = r5
            r31 = r10
            java.lang.Object r5 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)
            goto L_0x0376
        L_0x0374:
            r23 = r6
        L_0x0376:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r6 = 0
            r5.set(r6, r0)
            r6 = r23
            goto L_0x01f5
        L_0x0380:
            r5 = r6[r0]
            int[] r5 = (int[]) r5
            r0 = 0
            r5 = r5[r0]
            r9 = r6[r12]
            int[] r9 = (int[]) r9
            r9 = r9[r0]
            if (r9 != r5) goto L_0x03fc
            r5 = 4
            java.lang.Object[] r9 = new java.lang.Object[r5]
            int[] r5 = new int[r12]
            r9[r12] = r5
            int[] r10 = new int[r12]
            r14 = 2
            r9[r14] = r10
            int[] r10 = new int[r12]
            r15 = 3
            r9[r15] = r10
            r17 = r6[r14]
            int[] r17 = (int[]) r17
            r14 = r17[r0]
            r17 = r6[r12]
            int[] r17 = (int[]) r17
            r17 = r17[r0]
            r23 = r6[r15]
            int[] r23 = (int[]) r23
            r15 = r23[r0]
            r6 = r6[r0]
            java.lang.String[] r6 = (java.lang.String[]) r6
            int[] r5 = (int[]) r5
            r5[r0] = r17
            int[] r10 = (int[]) r10
            r10[r0] = r15
            r9[r0] = r6
            int r0 = java.lang.System.identityHashCode(r36)
            int r5 = ~r0
            r6 = -501545397(0xffffffffe21b064b, float:-7.149247E20)
            r5 = r5 | r6
            int r5 = ~r5
            r10 = 835783691(0x31d10c0b, float:6.0840697E-9)
            r5 = r5 | r10
            int r5 = r5 * -235
            r15 = 917723693(0x36b35a2d, float:5.3451135E-6)
            int r5 = r5 + r15
            r6 = r6 | r0
            int r6 = ~r6
            r6 = r6 | r10
            int r6 = r6 * -470
            int r6 = r6 + r5
            r5 = -203747765(0xfffffffff3db0e4b, float:-3.4710782E31)
            r0 = r0 | r5
            int r0 = ~r0
            r5 = 537986059(0x2011040b, float:1.2283315E-19)
            r0 = r0 | r5
            r5 = 235(0xeb, float:3.3E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r5, r6, r14)
            int r5 = r0 << 13
            r0 = r0 ^ r5
            int r5 = r0 >>> 17
            r0 = r0 ^ r5
            int r5 = r0 << 5
            r0 = r0 ^ r5
            r5 = 2
            r6 = r9[r5]
            int[] r6 = (int[]) r6
            r5 = 0
            r6[r5] = r0
            goto L_0x04aa
        L_0x03fc:
            r5 = 0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10 = r6[r5]
            java.lang.String[] r10 = (java.lang.String[]) r10
            if (r10 == 0) goto L_0x0413
            r5 = 0
        L_0x0409:
            int r14 = r10.length
            if (r5 >= r14) goto L_0x0413
            r14 = r10[r5]
            r0.add(r14)
            int r5 = r5 + r12
            goto L_0x0409
        L_0x0413:
            int[] r0 = new int[r9]
            int r5 = r9 + -1
            r0[r5] = r12
            int r9 = r9 * r5
            r5 = 2
            int r9 = r9 % r5
            int r9 = r9 - r12
            r0 = r0[r9]
            r9 = 0
            android.widget.Toast r0 = android.widget.Toast.makeText(r9, r0, r12)
            r0.show()
            r0 = 4
            java.lang.Object[] r9 = new java.lang.Object[r0]
            int[] r0 = new int[r12]
            r9[r12] = r0
            int[] r10 = new int[r12]
            r9[r5] = r10
            int[] r10 = new int[r12]
            r14 = 3
            r9[r14] = r10
            r15 = r6[r5]
            int[] r15 = (int[]) r15
            r5 = 0
            r15 = r15[r5]
            r17 = r6[r12]
            int[] r17 = (int[]) r17
            r17 = r17[r5]
            r23 = r6[r14]
            int[] r23 = (int[]) r23
            r14 = r23[r5]
            r6 = r6[r5]
            java.lang.String[] r6 = (java.lang.String[]) r6
            int[] r0 = (int[]) r0
            r0[r5] = r17
            int[] r10 = (int[]) r10
            r10[r5] = r14
            r9[r5] = r6
            java.lang.Class r0 = java.lang.Class.forName(r8)
            java.lang.Class[] r6 = new java.lang.Class[r5]
            java.lang.reflect.Method r0 = r0.getMethod(r7, r6)
            r5 = 0
            java.lang.Object r0 = r0.invoke(r5, r5)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.densityDpi
            int r5 = ~r0
            r6 = -581855554(0xffffffffdd5196be, float:-9.4390421E17)
            r5 = r5 | r6
            int r5 = ~r5
            r10 = 755473534(0x2d079c7e, float:7.70861E-12)
            r5 = r5 | r10
            int r5 = r5 * -235
            r14 = -775294018(0xffffffffd1c9f3be, float:-1.08422218E11)
            int r5 = r5 + r14
            r6 = r6 | r0
            int r6 = ~r6
            r6 = r6 | r10
            int r6 = r6 * -470
            int r6 = r6 + r5
            r5 = -44589314(0xfffffffffd579efe, float:-1.7913097E37)
            r0 = r0 | r5
            int r0 = ~r0
            r5 = 218207294(0xd01943e, float:3.9929634E-31)
            r0 = r0 | r5
            r5 = 235(0xeb, float:3.3E-43)
            int r0 = android.support.v4.media.session.h.k(r0, r5, r6, r15)
            int r5 = r0 << 13
            r0 = r0 ^ r5
            int r5 = r0 >>> 17
            r0 = r0 ^ r5
            int r5 = r0 << 5
            r0 = r0 ^ r5
            r5 = 2
            r6 = r9[r5]
            int[] r6 = (int[]) r6
            r5 = 0
            r6[r5] = r0
        L_0x04aa:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            int r31 = com.facetec.sdk.fa.AnonymousClass12.e()
            int r33 = com.facetec.sdk.ea.b.c()
            int r32 = com.facetec.sdk.el.r()
            int r34 = com.facetec.sdk.bl.b.e()
            r35 = -1027463069(0xffffffffc2c22863, float:-97.07888)
            r30 = 1027463071(0x3d3dd79f, float:0.04634821)
            r29 = r0
            com.facetec.sdk.cp.c(r29, r30, r31, r32, r33, r34, r35)
            boolean r0 = com.facetec.sdk.C0473e.d()
            com.facetec.sdk.cp.F(r0)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r16)
            if (r0 != 0) goto L_0x050b
            int r0 = android.view.ViewConfiguration.getTapTimeout()
            int r0 = r0 >> 16
            int r29 = 24 - r0
            r0 = 48
            char r5 = android.text.AndroidCharacter.getMirror(r0)
            int r14 = 48 - r5
            char r5 = (char) r14
            r6 = 0
            int r9 = android.text.TextUtils.lastIndexOf(r4, r0, r6, r6)
            int r0 = 616 - r9
            byte r9 = (byte) r6
            byte r10 = (byte) r9
            int r14 = r10 + -1
            byte r14 = (byte) r14
            java.lang.Object[] r15 = new java.lang.Object[r12]
            aW(r9, r10, r14, r15)
            r9 = r15[r6]
            r34 = r9
            java.lang.String r34 = (java.lang.String) r34
            r35 = 0
            r32 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r33 = 0
            r30 = r5
            r31 = r0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)
        L_0x050b:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r5 = 0
            long r9 = r0.getLong(r5)
            r5 = -1
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x0617
            int r0 = aN
            int r0 = r0 + 99
            int r0 = r0 % 128
            aS = r0
            r5 = 1900(0x76c, double:9.387E-321)
            long r9 = r9 + r5
            r0 = 0
            int r5 = android.view.View.combineMeasuredStates(r0, r0)
            int r5 = 127 - r5
            java.lang.Object[] r6 = new java.lang.Object[r12]
            r14 = 0
            aX(r14, r14, r5, r13, r6)
            r5 = r6[r0]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Class r5 = java.lang.Class.forName(r5)
            long r22 = android.view.ViewConfiguration.getZoomControlsTimeout()
            r25 = 0
            int r6 = (r22 > r25 ? 1 : (r22 == r25 ? 0 : -1))
            int r6 = r6 + 126
            java.lang.Object[] r15 = new java.lang.Object[r12]
            aX(r14, r14, r6, r11, r15)
            r6 = r15[r0]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Class[] r15 = new java.lang.Class[r0]
            java.lang.reflect.Method r5 = r5.getDeclaredMethod(r6, r15)
            java.lang.Object[] r6 = new java.lang.Object[r0]
            java.lang.Object r0 = r5.invoke(r14, r6)
            java.lang.Long r0 = (java.lang.Long) r0
            long r5 = r0.longValue()
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 < 0) goto L_0x0617
            int r0 = aN
            int r0 = r0 + 105
            int r0 = r0 % 128
            aS = r0
            r0 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x05ad
            r1 = 0
            float r0 = android.util.TypedValue.complexToFloat(r1)
            r30 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r31 = 0
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            int r27 = 24 - r0
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            int r0 = r0 + -1
            char r0 = (char) r0
            int r2 = android.view.KeyEvent.normalizeMetaState(r1)
            int r2 = 617 - r2
            r3 = 2
            byte r4 = (byte) r3
            int r5 = r4 + -2
            byte r3 = (byte) r5
            int r5 = r3 + -1
            byte r5 = (byte) r5
            java.lang.Object[] r6 = new java.lang.Object[r12]
            aW(r4, r3, r5, r6)
            r3 = r6[r1]
            r32 = r3
            java.lang.String r32 = (java.lang.String) r32
            r33 = 0
            r28 = r0
            r29 = r2
            java.lang.Object r0 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)
        L_0x05ad:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]
            int[] r1 = new int[r12]
            r2[r12] = r1
            int[] r3 = new int[r12]
            r4 = 2
            r2[r4] = r3
            int[] r3 = new int[r12]
            r4 = 3
            r2[r4] = r3
            r5 = r0[r12]
            int[] r5 = (int[]) r5
            r6 = 0
            r5 = r5[r6]
            r9 = r0[r4]
            int[] r9 = (int[]) r9
            r4 = r9[r6]
            r0 = r0[r6]
            java.lang.String[] r0 = (java.lang.String[]) r0
            int[] r1 = (int[]) r1
            r1[r6] = r5
            int[] r3 = (int[]) r3
            r3[r6] = r4
            r2[r6] = r0
            int r0 = java.lang.System.identityHashCode(r36)
            r1 = -1054310193(0xffffffffc12880cf, float:-10.531447)
            r1 = r1 | r0
            int r1 = ~r1
            r3 = 771848496(0x2e017930, float:2.943884E-11)
            r1 = r1 | r3
            int r1 = r1 * -283
            r3 = 727121359(0x2b56fdcf, float:7.6380303E-13)
            int r1 = r1 + r3
            r3 = -282461697(0xffffffffef29f9ff, float:-5.2605193E28)
            r0 = r0 | r3
            int r0 = ~r0
            r3 = 283(0x11b, float:3.97E-43)
            r4 = 905155804(0x35f394dc, float:1.8148235E-6)
            int r0 = android.support.v4.media.session.h.k(r0, r3, r1, r4)
            int r1 = r0 << 13
            r0 = r0 ^ r1
            int r1 = r0 >>> 17
            r0 = r0 ^ r1
            int r1 = r0 << 5
            r0 = r0 ^ r1
            r1 = 2
            r3 = r2[r1]
            int[] r3 = (int[]) r3
            r5 = 0
            r3[r5] = r0
        L_0x0614:
            r0 = 3
            goto L_0x078a
        L_0x0617:
            r5 = 0
            int r0 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r0 = r0 >> 16
            int r0 = 127 - r0
            java.lang.Object[] r6 = new java.lang.Object[r12]
            r9 = 0
            aX(r9, r9, r0, r3, r6)
            r0 = r6[r5]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Class r0 = java.lang.Class.forName(r0)
            r3 = 48
            char r6 = android.text.AndroidCharacter.getMirror(r3)
            int r6 = r6 + 79
            java.lang.Object[] r3 = new java.lang.Object[r12]
            aX(r9, r9, r6, r2, r3)
            r2 = r3[r5]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Class[] r3 = new java.lang.Class[r12]
            r3[r5] = r1
            java.lang.reflect.Method r0 = r0.getMethod(r2, r3)
            java.lang.Object[] r1 = new java.lang.Object[r12]
            r1[r5] = r36
            java.lang.Object r0 = r0.invoke(r9, r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1 = 3
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x029d }
            r1 = 905155804(0x35f394dc, float:1.8148235E-6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x029d }
            r3 = 2
            r2[r3] = r1     // Catch:{ all -> 0x029d }
            r1 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x029d }
            r2[r12] = r3     // Catch:{ all -> 0x029d }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x029d }
            r2[r1] = r0     // Catch:{ all -> 0x029d }
            r0 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x029d }
            if (r0 != 0) goto L_0x06b9
            int r0 = android.text.TextUtils.getOffsetBefore(r4, r1)     // Catch:{ all -> 0x029d }
            int r27 = r0 + 24
            int r0 = android.graphics.drawable.Drawable.resolveOpacity(r1, r1)     // Catch:{ all -> 0x029d }
            char r0 = (char) r0     // Catch:{ all -> 0x029d }
            int r3 = android.graphics.Color.rgb(r1, r1, r1)     // Catch:{ all -> 0x029d }
            r1 = -16776599(0xffffffffff000269, float:-1.701537E38)
            int r29 = r1 - r3
            r1 = 2
            byte r3 = (byte) r1     // Catch:{ all -> 0x029d }
            int r5 = r3 + -2
            byte r1 = (byte) r5     // Catch:{ all -> 0x029d }
            int r5 = r1 + -1
            byte r5 = (byte) r5     // Catch:{ all -> 0x029d }
            java.lang.Object[] r6 = new java.lang.Object[r12]     // Catch:{ all -> 0x029d }
            aW(r3, r1, r5, r6)     // Catch:{ all -> 0x029d }
            r1 = 0
            r3 = r6[r1]     // Catch:{ all -> 0x029d }
            r32 = r3
            java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x029d }
            r3 = 3
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ all -> 0x029d }
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x029d }
            r5[r1] = r3     // Catch:{ all -> 0x029d }
            r5[r12] = r3     // Catch:{ all -> 0x029d }
            r1 = 2
            r5[r1] = r3     // Catch:{ all -> 0x029d }
            r30 = 89278354(0x5524792, float:9.887298E-36)
            r31 = 0
            r28 = r0
            r33 = r5
            java.lang.Object r0 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x029d }
        L_0x06b9:
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x029d }
            r1 = 0
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch:{ all -> 0x029d }
            r2 = r0
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x029d }
            r0 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0706
            int r0 = android.view.ViewConfiguration.getScrollBarSize()
            int r0 = r0 >> 8
            int r27 = r0 + 24
            r0 = 0
            float r1 = android.util.TypedValue.complexToFloat(r0)
            r30 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r31 = 0
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            char r0 = (char) r0
            int r1 = android.view.KeyEvent.keyCodeFromString(r4)
            int r1 = 617 - r1
            r3 = 2
            byte r5 = (byte) r3
            int r6 = r5 + -2
            byte r3 = (byte) r6
            int r6 = r3 + -1
            byte r6 = (byte) r6
            java.lang.Object[] r9 = new java.lang.Object[r12]
            aW(r5, r3, r6, r9)
            r3 = 0
            r5 = r9[r3]
            r32 = r5
            java.lang.String r32 = (java.lang.String) r32
            r33 = 0
            r28 = r0
            r29 = r1
            java.lang.Object r0 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)
        L_0x0706:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r1 = 0
            r0.set(r1, r2)
            r0 = 48
            r3 = 0
            int r0 = android.text.TextUtils.lastIndexOf(r4, r0, r3)     // Catch:{ Exception -> 0x08da }
            int r0 = r0 + 128
            java.lang.Object[] r5 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x08da }
            aX(r1, r1, r0, r13, r5)     // Catch:{ Exception -> 0x08da }
            r0 = r5[r3]     // Catch:{ Exception -> 0x08da }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x08da }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x08da }
            int r1 = android.graphics.Color.argb(r3, r3, r3, r3)     // Catch:{ Exception -> 0x08da }
            int r1 = r1 + 127
            java.lang.Object[] r5 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x08da }
            r6 = 0
            aX(r6, r6, r1, r11, r5)     // Catch:{ Exception -> 0x08da }
            r1 = r5[r3]     // Catch:{ Exception -> 0x08da }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x08da }
            java.lang.Class[] r5 = new java.lang.Class[r3]     // Catch:{ Exception -> 0x08da }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r5)     // Catch:{ Exception -> 0x08da }
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x08da }
            r3 = 0
            java.lang.Object r0 = r0.invoke(r3, r1)     // Catch:{ Exception -> 0x08da }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x08da }
            long r0 = r0.longValue()     // Catch:{ Exception -> 0x08da }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r16)
            if (r1 != 0) goto L_0x0782
            int r1 = android.os.Process.getGidForName(r4)
            int r27 = r1 + 25
            r3 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r3)
            char r1 = (char) r1
            r3 = 0
            int r4 = android.view.KeyEvent.normalizeMetaState(r3)
            int r4 = 617 - r4
            byte r5 = (byte) r3
            byte r6 = (byte) r5
            int r9 = r6 + -1
            byte r9 = (byte) r9
            java.lang.Object[] r10 = new java.lang.Object[r12]
            aW(r5, r6, r9, r10)
            r5 = r10[r3]
            r32 = r5
            java.lang.String r32 = (java.lang.String) r32
            r33 = 0
            r30 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r31 = 0
            r28 = r1
            r29 = r4
            java.lang.Object r1 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)
        L_0x0782:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r3 = 0
            r1.set(r3, r0)
            goto L_0x0614
        L_0x078a:
            r1 = r2[r0]
            int[] r1 = (int[]) r1
            r0 = 0
            r1 = r1[r0]
            r3 = r2[r12]
            int[] r3 = (int[]) r3
            r3 = r3[r0]
            if (r3 != r1) goto L_0x0815
            int r0 = aN
            int r0 = r0 + 105
            int r0 = r0 % 128
            aS = r0
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int[] r1 = new int[r12]
            r0[r12] = r1
            int[] r3 = new int[r12]
            r4 = 2
            r0[r4] = r3
            int[] r3 = new int[r12]
            r5 = 3
            r0[r5] = r3
            r6 = r2[r4]
            int[] r6 = (int[]) r6
            r4 = 0
            r6 = r6[r4]
            r7 = r2[r12]
            int[] r7 = (int[]) r7
            r7 = r7[r4]
            r5 = r2[r5]
            int[] r5 = (int[]) r5
            r5 = r5[r4]
            r2 = r2[r4]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r1 = (int[]) r1
            r1[r4] = r7
            int[] r3 = (int[]) r3
            r3[r4] = r5
            r0[r4] = r2
            int r1 = java.lang.System.identityHashCode(r36)
            int r2 = ~r1
            r3 = 1216786749(0x4886b13d, float:275849.9)
            r3 = r3 | r2
            int r3 = ~r3
            r4 = 120145026(0x7294482, float:1.273428E-34)
            r3 = r3 | r4
            int r3 = r3 * -1188
            r5 = 1786354767(0x6a799c4f, float:7.544017E25)
            int r3 = r3 + r5
            r5 = -1216786750(0xffffffffb7794ec2, float:-1.4859894E-5)
            r1 = r1 | r5
            int r1 = ~r1
            r1 = r1 | r4
            r4 = 120542338(0x72f5482, float:1.3190371E-34)
            r4 = r4 | r2
            int r4 = ~r4
            r1 = r1 | r4
            int r1 = r1 * 594
            int r1 = r1 + r3
            r2 = r2 | r5
            int r2 = ~r2
            r3 = 1216389437(0x4880a13d, float:263433.9)
            r2 = r2 | r3
            r2 = r2 | r4
            r3 = 594(0x252, float:8.32E-43)
            int r1 = android.support.v4.media.session.h.k(r2, r3, r1, r6)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r4 = 0
            r0[r4] = r1
            return
        L_0x0815:
            r4 = 0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r2[r4]
            java.lang.String[] r1 = (java.lang.String[]) r1
            if (r1 == 0) goto L_0x0848
            int r4 = aS
            int r4 = r4 + 123
            int r4 = r4 % 128
            aN = r4
            r4 = 0
        L_0x082a:
            int r5 = r1.length
            if (r4 >= r5) goto L_0x0848
            int r5 = aN
            int r5 = r5 + 83
            int r6 = r5 % 128
            aS = r6
            r6 = 2
            int r5 = r5 % r6
            if (r5 != 0) goto L_0x0841
            r5 = r1[r4]
            r0.add(r5)
            int r4 = r4 + 118
            goto L_0x082a
        L_0x0841:
            r5 = r1[r4]
            r0.add(r5)
            int r4 = r4 + r12
            goto L_0x082a
        L_0x0848:
            int[] r0 = new int[r3]
            int r1 = r3 + -1
            r0[r1] = r12
            int r3 = r3 * r1
            r1 = 2
            int r3 = r3 % r1
            int r3 = r3 - r12
            r0 = r0[r3]
            r3 = 0
            android.widget.Toast r0 = android.widget.Toast.makeText(r3, r0, r12)
            r0.show()
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int[] r3 = new int[r12]
            r0[r12] = r3
            int[] r4 = new int[r12]
            r0[r1] = r4
            int[] r4 = new int[r12]
            r5 = 3
            r0[r5] = r4
            r6 = r2[r1]
            int[] r6 = (int[]) r6
            r1 = 0
            r6 = r6[r1]
            r9 = r2[r12]
            int[] r9 = (int[]) r9
            r9 = r9[r1]
            r5 = r2[r5]
            int[] r5 = (int[]) r5
            r5 = r5[r1]
            r2 = r2[r1]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r3 = (int[]) r3
            r3[r1] = r9
            int[] r4 = (int[]) r4
            r4[r1] = r5
            r0[r1] = r2
            java.lang.Class r2 = java.lang.Class.forName(r8)
            java.lang.Class[] r3 = new java.lang.Class[r1]
            java.lang.reflect.Method r1 = r2.getMethod(r7, r3)
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r2)
            android.content.Context r1 = (android.content.Context) r1
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.getLayoutDirection()
            r2 = -805520776(0xffffffffcffcba78, float:-8.4801577E9)
            r3 = r2 | r1
            int r3 = ~r3
            r4 = 800163263(0x2fb185bf, float:3.2291145E-10)
            r3 = r3 | r4
            int r3 = r3 * 262
            r4 = 1309328075(0x4e0ac2cb, float:5.8200544E8)
            int r3 = r3 + r4
            int r1 = ~r1
            r1 = r1 | r2
            int r1 = ~r1
            r2 = 800163263(0x2fb185bf, float:3.2291145E-10)
            r1 = r1 | r2
            r2 = 262(0x106, float:3.67E-43)
            int r1 = android.support.v4.media.session.h.k(r1, r2, r3, r6)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r2 = 0
            r0[r2] = r1
            return
        L_0x08da:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x08e0:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x08e6:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x08ed
            throw r1
        L_0x08ed:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.aN():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aO() {
        int h5 = ey.h();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation;
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp;
        e(pe.c.a(), i6, -121532949, i9, new Object[]{this}, h5, 121532960);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aP() {
        int d9 = gd.AnonymousClass23.d();
        int b9 = gk.AnonymousClass1.b();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation;
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().mcc, b9, -269575099, i6, new Object[]{this}, d9, 269575108);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aQ() {
        aS = (aN + 21) % 128;
        if (a() == bg.d.GRANTED && !this.j) {
            this.au.setVisibility(0);
            this.au.setAlpha(1.0f);
            if (this.aK) {
                ah ahVar = this.am;
                if (ahVar == null) {
                    d("Transition in Main Interface");
                    return;
                } else {
                    ahVar.e((Runnable) new C0502s0(this, 1));
                    aS = (aN + 19) % 128;
                }
            }
            int i6 = aN + 1;
            aS = i6 % 128;
            if (i6 % 2 == 0) {
                int i9 = 72 / 0;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aR() {
        aS = (aN + 5) % 128;
        if (!F()) {
            int i6 = aS + 87;
            aN = i6 % 128;
            if (i6 % 2 != 0) {
                int i9 = 87 / 0;
                if (this.f9998A == null) {
                    return;
                }
            } else if (this.f9998A == null) {
                return;
            }
            runOnUiThread(new C0486k0(this, 29));
            aS = (aN + 103) % 128;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aS() {
        int i6;
        int i9 = aN + 31;
        aS = i9 % 128;
        if (i9 % 2 == 0) {
            int h5 = ey.h();
            int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboardHidden;
            int c9 = ox.d.c();
            e(gd.AnonymousClass23.d(), i10, -1387842014, c9, new Object[]{this}, h5, 1387842038);
            i6 = 912;
        } else {
            int h9 = ey.h();
            int i11 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboardHidden;
            int c10 = ox.d.c();
            e(gd.AnonymousClass23.d(), i11, -1387842014, c10, new Object[]{this}, h9, 1387842038);
            i6 = CloseCodes.NORMAL_CLOSURE;
        }
        d(i6);
        int i12 = aS + 113;
        aN = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aT() {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().heightPixels;
        int a3 = qc.c.a();
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().heightPixels;
        e(gd.AnonymousClass23.d(), a3, -1587903531, i9, new Object[]{this}, i6, 1587903546);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aU() {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().widthPixels;
        int a3 = pe.c.a();
        int b9 = gk.AnonymousClass1.b();
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenWidthDp, a3, 1793243431, b9, new Object[]{this}, i6, -1793243406);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aV() {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().densityDpi;
        int d9 = gd.AnonymousClass23.d();
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenLayout;
        e(ey.h(), d9, -607390268, i9, new Object[]{this}, i6, 607390278);
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void aW(byte r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 1
            int r5 = r5 + 97
            byte[] r0 = $$a
            int r7 = r7 + 4
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L_0x0013
            r4 = r5
            r5 = r6
            r3 = 0
            goto L_0x0027
        L_0x0013:
            r3 = 0
        L_0x0014:
            byte r4 = (byte) r5
            int r7 = r7 + 1
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L_0x0025
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L_0x0025:
            byte r4 = r0[r7]
        L_0x0027:
            int r5 = r5 + r4
            goto L_0x0014
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.aW(byte, short, short, java.lang.Object[]):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v26, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v27, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void aX(java.lang.String r23, int[] r24, int r25, java.lang.String r26, java.lang.Object[] r27) {
        /*
            r0 = r24
            r1 = r26
            r3 = 0
            r4 = 1
            int r5 = $11
            int r5 = r5 + 97
            int r5 = r5 % 128
            $10 = r5
            if (r1 == 0) goto L_0x0016
            java.lang.String r5 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r5)
        L_0x0016:
            byte[] r1 = (byte[]) r1
            if (r23 == 0) goto L_0x001f
            char[] r5 = r23.toCharArray()
            goto L_0x0021
        L_0x001f:
            r5 = r23
        L_0x0021:
            char[] r5 = (char[]) r5
            com.facetec.sdk.hj r6 = new com.facetec.sdk.hj
            r6.<init>()
            char[] r7 = aM
            r8 = 0
            if (r7 == 0) goto L_0x009e
            int r11 = r7.length
            char[] r12 = new char[r11]
            int r13 = $10
            int r13 = r13 + 31
            int r13 = r13 % 128
            $11 = r13
            r13 = 0
        L_0x003a:
            if (r13 >= r11) goto L_0x009d
            char r14 = r7[r13]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x0087 }
            java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch:{ all -> 0x0087 }
            r15[r3] = r14     // Catch:{ all -> 0x0087 }
            r14 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
            java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x0087 }
            if (r14 != 0) goto L_0x008a
            long r16 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0087 }
            int r14 = (r16 > r8 ? 1 : (r16 == r8 ? 0 : -1))
            int r16 = r14 + 22
            float r14 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0087 }
            r17 = 0
            int r14 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            int r14 = 7054 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x0087 }
            int r17 = android.os.Process.myTid()     // Catch:{ all -> 0x0087 }
            int r2 = r17 >> 22
            int r2 = 1710 - r2
            byte r8 = (byte) r3     // Catch:{ all -> 0x0087 }
            byte r9 = (byte) r8     // Catch:{ all -> 0x0087 }
            byte r10 = (byte) r9     // Catch:{ all -> 0x0087 }
            java.lang.String r21 = $$g(r8, r9, r10)     // Catch:{ all -> 0x0087 }
            java.lang.Class[] r8 = new java.lang.Class[r4]     // Catch:{ all -> 0x0087 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0087 }
            r8[r3] = r9     // Catch:{ all -> 0x0087 }
            r19 = 327672258(0x1387e1c2, float:3.4301405E-27)
            r20 = 0
            r17 = r14
            r18 = r2
            r22 = r8
            java.lang.Object r14 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0087 }
            goto L_0x008a
        L_0x0087:
            r0 = move-exception
            goto L_0x0268
        L_0x008a:
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x0087 }
            r2 = 0
            java.lang.Object r8 = r14.invoke(r2, r15)     // Catch:{ all -> 0x0087 }
            java.lang.Character r8 = (java.lang.Character) r8     // Catch:{ all -> 0x0087 }
            char r2 = r8.charValue()     // Catch:{ all -> 0x0087 }
            r12[r13] = r2
            int r13 = r13 + r4
            r8 = 0
            goto L_0x003a
        L_0x009d:
            r7 = r12
        L_0x009e:
            int r2 = aO
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0087 }
            java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x0087 }
            r8[r3] = r2     // Catch:{ all -> 0x0087 }
            r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0087 }
            java.lang.String r9 = ""
            if (r2 != 0) goto L_0x00dc
            int r2 = android.view.KeyEvent.keyCodeFromString(r9)     // Catch:{ all -> 0x0087 }
            int r10 = 24 - r2
            long r11 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0087 }
            r13 = 0
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r2 = r2 + 10664
            char r11 = (char) r2     // Catch:{ all -> 0x0087 }
            int r2 = android.text.TextUtils.indexOf(r9, r9)     // Catch:{ all -> 0x0087 }
            int r12 = 237 - r2
            java.lang.String r15 = "D"
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x0087 }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0087 }
            r2[r3] = r13     // Catch:{ all -> 0x0087 }
            r13 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
            r14 = 0
            r16 = r2
            java.lang.Object r2 = com.facetec.sdk.jf.c(r10, r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0087 }
        L_0x00dc:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0087 }
            r10 = 0
            java.lang.Object r2 = r2.invoke(r10, r8)     // Catch:{ all -> 0x0087 }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x0087 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x0087 }
            boolean r8 = aQ
            r10 = 48
            r11 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            if (r8 == 0) goto L_0x015b
            int r0 = r1.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r3
        L_0x00fb:
            int r5 = r6.f11811a
            int r8 = r6.f11812c
            if (r5 >= r8) goto L_0x0153
            int r8 = r8 - r4
            int r8 = r8 - r5
            byte r8 = r1[r8]
            int r8 = r8 + r25
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r0[r5] = r8
            r5 = 2
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x0087 }
            r8[r4] = r6     // Catch:{ all -> 0x0087 }
            r8[r3] = r6     // Catch:{ all -> 0x0087 }
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x0087 }
            if (r5 != 0) goto L_0x0147
            int r5 = android.text.TextUtils.lastIndexOf(r9, r10, r3)     // Catch:{ all -> 0x0087 }
            int r13 = r5 + 25
            int r5 = android.view.KeyEvent.normalizeMetaState(r3)     // Catch:{ all -> 0x0087 }
            char r14 = (char) r5     // Catch:{ all -> 0x0087 }
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0087 }
            byte r5 = (byte) r5     // Catch:{ all -> 0x0087 }
            int r15 = 1488 - r5
            byte r5 = (byte) r3     // Catch:{ all -> 0x0087 }
            byte r10 = (byte) r5     // Catch:{ all -> 0x0087 }
            int r11 = r10 + 1
            byte r11 = (byte) r11     // Catch:{ all -> 0x0087 }
            java.lang.String r18 = $$g(r5, r10, r11)     // Catch:{ all -> 0x0087 }
            r5 = 2
            java.lang.Class[] r10 = new java.lang.Class[r5]     // Catch:{ all -> 0x0087 }
            r10[r3] = r12     // Catch:{ all -> 0x0087 }
            r10[r4] = r12     // Catch:{ all -> 0x0087 }
            r16 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r17 = 0
            r19 = r10
            java.lang.Object r5 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0087 }
        L_0x0147:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0087 }
            r10 = 0
            r5.invoke(r10, r8)     // Catch:{ all -> 0x0087 }
            r10 = 48
            r11 = 2077780618(0x7bd86a8a, float:2.247394E36)
            goto L_0x00fb
        L_0x0153:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r27[r3] = r1
            return
        L_0x015b:
            boolean r1 = aP
            if (r1 == 0) goto L_0x022b
            int r0 = r5.length
            r6.f11812c = r0
            char[] r0 = new char[r0]
            r6.f11811a = r3
        L_0x0166:
            int r1 = r6.f11811a
            int r8 = r6.f11812c
            if (r1 >= r8) goto L_0x0223
            int r10 = $11
            int r10 = r10 + 123
            int r11 = r10 % 128
            $10 = r11
            r11 = 2
            int r10 = r10 % r11
            if (r10 == 0) goto L_0x01cf
            int r8 = r8 % r4
            int r8 = r8 >> r1
            char r8 = r5[r8]
            int r8 = r8 >>> r25
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r0[r1] = r8
            r1 = 2
            java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch:{ all -> 0x0087 }
            r8[r4] = r6     // Catch:{ all -> 0x0087 }
            r8[r3] = r6     // Catch:{ all -> 0x0087 }
            r1 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0087 }
            if (r10 != 0) goto L_0x01c6
            r11 = 48
            int r1 = android.text.TextUtils.lastIndexOf(r9, r11, r3)     // Catch:{ all -> 0x0087 }
            int r13 = r1 + 25
            int r1 = android.os.Process.getGidForName(r9)     // Catch:{ all -> 0x0087 }
            int r1 = r1 + r4
            char r14 = (char) r1     // Catch:{ all -> 0x0087 }
            r21 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r21)     // Catch:{ all -> 0x0087 }
            int r15 = 1489 - r1
            byte r1 = (byte) r3     // Catch:{ all -> 0x0087 }
            byte r10 = (byte) r1     // Catch:{ all -> 0x0087 }
            int r11 = r10 + 1
            byte r11 = (byte) r11     // Catch:{ all -> 0x0087 }
            java.lang.String r18 = $$g(r1, r10, r11)     // Catch:{ all -> 0x0087 }
            r1 = 2
            java.lang.Class[] r10 = new java.lang.Class[r1]     // Catch:{ all -> 0x0087 }
            r10[r3] = r12     // Catch:{ all -> 0x0087 }
            r10[r4] = r12     // Catch:{ all -> 0x0087 }
            r16 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r17 = 0
            r19 = r10
            java.lang.Object r10 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0087 }
            goto L_0x01c8
        L_0x01c6:
            r21 = 0
        L_0x01c8:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0087 }
            r1 = 0
            r10.invoke(r1, r8)     // Catch:{ all -> 0x0087 }
            goto L_0x0166
        L_0x01cf:
            r21 = 0
            int r8 = r8 - r4
            int r8 = r8 - r1
            char r8 = r5[r8]
            int r8 = r8 - r25
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r0[r1] = r8
            r1 = 2
            java.lang.Object[] r8 = new java.lang.Object[r1]     // Catch:{ all -> 0x0087 }
            r8[r4] = r6     // Catch:{ all -> 0x0087 }
            r8[r3] = r6     // Catch:{ all -> 0x0087 }
            r1 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Object r10 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0087 }
            if (r10 != 0) goto L_0x021b
            int r10 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0087 }
            int r10 = r10 >> 16
            int r13 = r10 + 24
            int r10 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x0087 }
            char r14 = (char) r10     // Catch:{ all -> 0x0087 }
            int r10 = android.view.KeyEvent.getDeadChar(r3, r3)     // Catch:{ all -> 0x0087 }
            int r15 = r10 + 1489
            byte r10 = (byte) r3     // Catch:{ all -> 0x0087 }
            byte r11 = (byte) r10     // Catch:{ all -> 0x0087 }
            int r1 = r11 + 1
            byte r1 = (byte) r1     // Catch:{ all -> 0x0087 }
            java.lang.String r18 = $$g(r10, r11, r1)     // Catch:{ all -> 0x0087 }
            r1 = 2
            java.lang.Class[] r10 = new java.lang.Class[r1]     // Catch:{ all -> 0x0087 }
            r10[r3] = r12     // Catch:{ all -> 0x0087 }
            r10[r4] = r12     // Catch:{ all -> 0x0087 }
            r16 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r17 = 0
            r19 = r10
            java.lang.Object r10 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0087 }
        L_0x021b:
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0087 }
            r1 = 0
            r10.invoke(r1, r8)     // Catch:{ all -> 0x0087 }
            goto L_0x0166
        L_0x0223:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r27[r3] = r1
            return
        L_0x022b:
            int r1 = r0.length
            r6.f11812c = r1
            char[] r1 = new char[r1]
            r6.f11811a = r3
        L_0x0232:
            int r5 = r6.f11811a
            int r8 = r6.f11812c
            if (r5 >= r8) goto L_0x0260
            int r9 = $11
            int r9 = r9 + r4
            int r10 = r9 % 128
            $10 = r10
            r10 = 2
            int r9 = r9 % r10
            if (r9 == 0) goto L_0x0252
            int r8 = r8 >> r4
            int r8 = r8 % r5
            r8 = r0[r8]
            int r8 = r8 % r25
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r1[r5] = r8
        L_0x024f:
            r6.f11811a = r5
            goto L_0x0232
        L_0x0252:
            int r8 = r8 - r4
            int r8 = r8 - r5
            r8 = r0[r8]
            int r8 = r8 - r25
            char r8 = r7[r8]
            int r8 = r8 - r2
            char r8 = (char) r8
            r1[r5] = r8
            int r5 = r5 + r4
            goto L_0x024f
        L_0x0260:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r27[r3] = r0
            return
        L_0x0268:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x026f
            throw r1
        L_0x026f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.aX(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aY() {
        int i6 = aN + 79;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 52 / 0;
            if (isFinishing()) {
                return;
            }
        } else if (isFinishing()) {
            return;
        }
        E();
        aN = (aS + 45) % 128;
    }

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void aZ(int r4, byte r5, int r6, java.lang.Object[] r7) {
        /*
            int r5 = r5 * 19
            int r5 = 23 - r5
            int r4 = r4 * 2
            int r4 = 101 - r4
            byte[] r0 = $$d
            int r6 = r6 * 19
            int r1 = 20 - r6
            byte[] r1 = new byte[r1]
            int r6 = 19 - r6
            r2 = -1
            if (r0 != 0) goto L_0x0017
            r3 = r6
            goto L_0x0029
        L_0x0017:
            int r2 = r2 + 1
            byte r3 = (byte) r4
            r1[r2] = r3
            if (r2 != r6) goto L_0x0027
            java.lang.String r4 = new java.lang.String
            r5 = 0
            r4.<init>(r1, r5)
            r7[r5] = r4
            return
        L_0x0027:
            byte r3 = r0[r5]
        L_0x0029:
            int r3 = -r3
            int r4 = r4 + r3
            int r4 = r4 + 2
            int r5 = r5 + 1
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.aZ(int, byte, int, java.lang.Object[]):void");
    }

    private void aa() {
        int i6 = aN + 15;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            isFinishing();
            throw null;
        } else if (isFinishing()) {
            aS = (aN + 73) % 128;
        } else {
            getFragmentManager().beginTransaction().remove(this.f10027i).commitAllowingStateLoss();
            this.f10027i = null;
        }
    }

    private void ab() {
        int i6 = aN;
        aS = (i6 + 89) % 128;
        this.ag = true;
        if (this.ax == 1) {
            aS = (i6 + 111) % 128;
            a((Runnable) new C0502s0(this, 10));
            return;
        }
        Object[] objArr = {this};
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenWidthDp;
        if (((Boolean) e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().heightPixels, -14627108, fa.AnonymousClass5.e(), objArr, i9, 14627128)).booleanValue()) {
            int i10 = aS + 67;
            aN = i10 % 128;
            if (i10 % 2 == 0) {
                this.f10027i.b((Runnable) new C0502s0(this, 10));
            } else {
                this.f10027i.b((Runnable) new C0502s0(this, 10));
                throw null;
            }
        } else {
            K();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0013, code lost:
        if (r3.aC != null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (r3.aC != null) goto L_0x001a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void ac() {
        /*
            r3 = this;
            int r0 = aS
            int r0 = r0 + 49
            int r1 = r0 % 128
            aN = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L_0x0016
            java.util.Timer r0 = r3.aC
            r2 = 93
            int r2 = r2 / 0
            if (r0 == 0) goto L_0x0021
            goto L_0x001a
        L_0x0016:
            java.util.Timer r0 = r3.aC
            if (r0 == 0) goto L_0x0021
        L_0x001a:
            java.util.Timer r0 = r3.aC
            r0.cancel()
            r3.aC = r1
        L_0x0021:
            java.util.TimerTask r0 = r3.aD
            if (r0 == 0) goto L_0x0032
            int r2 = aS
            int r2 = r2 + 115
            int r2 = r2 % 128
            aN = r2
            r0.cancel()
            r3.aD = r1
        L_0x0032:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.ac():void");
    }

    private void ad() {
        int i6 = aN + 47;
        aS = i6 % 128;
        if (i6 % 2 != 0) {
            this.Q = null;
            this.f10014R = null;
            this.f10013P = null;
            int i9 = aN + 39;
            aS = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            return;
        }
        this.Q = null;
        this.f10014R = null;
        this.f10013P = null;
        throw null;
    }

    private void ae() {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboardHidden;
        int h5 = ey.h();
        int layoutDirection = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().getLayoutDirection();
        e(au.AnonymousClass3.c(), h5, 913940320, layoutDirection, new Object[]{this}, i6, -913940307);
    }

    private void af() {
        aS = (aN + 13) % 128;
        ImageView imageView = this.f10041y;
        if (imageView != null && FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            imageView.setEnabled(false);
            this.f10041y.animate().alpha(0.0f).setDuration(300).setStartDelay(0).setListener((Animator.AnimatorListener) null).withEndAction((Runnable) null).start();
            aS = (aN + 97) % 128;
        }
        int i6 = aN + 75;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private boolean ag() {
        if (this.f10012O == null || !this.f10012O.c()) {
            int i6 = aN + 79;
            aS = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            throw null;
        }
        aS = (aN + 65) % 128;
        return true;
    }

    private boolean ah() {
        if (this.f10025g == null || !this.f10025g.c()) {
            int i6 = aS + 81;
            aN = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            throw null;
        }
        int i9 = (aN + 55) % 128;
        aS = i9;
        aN = (i9 + 125) % 128;
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ai() {
        aS = (aN + 47) % 128;
        this.au.setVisibility(4);
        if (this.f10027i != null) {
            int i6 = aN + 71;
            aS = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            } else if (this.f9998A != null) {
                this.f10027i.d(true, this.ay, new C0486k0(this, 28));
            }
        }
        int i9 = aS + 19;
        aN = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 62 / 0;
        }
    }

    private boolean aj() {
        Object[] objArr = {this};
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenWidthDp;
        return ((Boolean) e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().heightPixels, -14627108, fa.AnonymousClass5.e(), objArr, i6, 14627128)).booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ak() {
        int i6 = aN + 57;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            this.f10035r.e(true, true);
        } else {
            this.f10035r.e(false, false);
        }
        int i9 = aS + 99;
        aN = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 41 / 0;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void al() {
        aN = (aS + 109) % 128;
        this.f10027i.e((Runnable) new C0502s0(this, 0));
        int i6 = aN + 65;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 82 / 0;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void am() {
        aS = (aN + 5) % 128;
        getFragmentManager().beginTransaction().remove(this.f10027i).commitAllowingStateLoss();
        this.f10027i = null;
        cu.e eVar = cu.e.SKIPPED_NFC;
        this.aL = eVar;
        this.f10027i = cu.a(true, eVar);
        getFragmentManager().beginTransaction().add(this.aq, this.f10027i, "Results").commitAllowingStateLoss();
        c((d) new C0494o0(this, 1));
        aN = (aS + 89) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void an() {
        int e9 = fa.AnonymousClass5.e();
        int c9 = ox.d.c();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode;
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().heightPixels, c9, 851791682, i6, new Object[]{this}, e9, -851791674);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ao() {
        if (dy.e(this)) {
            aN = (aS + 57) % 128;
            this.f10035r.e(false, true);
            ac();
            aN = (aS + 111) % 128;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ap() {
        int i6 = aN + 27;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            e(this.az.getStatus());
            int i9 = 9 / 0;
            return;
        }
        e(this.az.getStatus());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aq() {
        ImageView imageView;
        boolean z9 = true;
        int i6 = aN + 1;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            imageView = this.f10041y;
            z9 = false;
        } else {
            imageView = this.f10041y;
        }
        imageView.setEnabled(z9);
        aS = (aN + 3) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ar() {
        this.f10022Z = true;
        if (this.az.getStatus() != null) {
            aN = (aS + 69) % 128;
            C0497q.d((Context) this, C0469c.ID_SCAN_CALLBACK_CALLED, this.az.getStatus().toString(), (Throwable) null);
            aS = (aN + 51) % 128;
        }
        FaceTecSessionActivity.f9418i.processIDScanWhileFaceTecSDKWaits(this.az, new bw(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void as() {
        int i6 = aS + 47;
        aN = i6 % 128;
        int i9 = i6 % 2;
        aa();
        if (i9 != 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void at() {
        aN = (aS + 5) % 128;
        if (!F() && this.f10027i != null) {
            if (this.f10027i != null) {
                int i6 = aN + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
                aS = i6 % 128;
                if (i6 % 2 == 0) {
                    this.f10027i.d((Runnable) new C0486k0(this, 18));
                    int i9 = 70 / 0;
                    return;
                }
                this.f10027i.d((Runnable) new C0486k0(this, 18));
                return;
            }
            int h5 = ey.h();
            int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboardHidden;
            int c9 = ox.d.c();
            e(gd.AnonymousClass23.d(), i10, -1387842014, c9, new Object[]{this}, h5, 1387842038);
            int i11 = aS + 17;
            aN = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void au() {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().mnc;
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode;
        int h5 = ey.h();
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().touchscreen, i9, -1193393575, h5, new Object[]{this}, i6, 1193393596);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void av() {
        int i6 = aN + 81;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            this.f10021Y = false;
            this.f10024f = (cw) getFragmentManager().findFragmentByTag("RetryFaceScan");
            if (this.f10024f == null) {
                return;
            }
        } else {
            this.f10021Y = false;
            this.f10024f = (cw) getFragmentManager().findFragmentByTag("RetryFaceScan");
            if (this.f10024f == null) {
                return;
            }
        }
        if (this.f10024f.f10692o != null) {
            int i9 = aS + 33;
            aN = i9 % 128;
            if (i9 % 2 == 0) {
                cz czVar = this.f10024f.f10692o;
                if (czVar.f10741m == null) {
                    int i10 = aS + 55;
                    aN = i10 % 128;
                    if (i10 % 2 == 0) {
                        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) czVar.getActivity();
                        if (faceTecSessionActivity != null) {
                            czVar.f10741m = faceTecSessionActivity.f10005H;
                            czVar.f10733d.setAlpha(0.0f);
                            czVar.a();
                            czVar.f10733d.animate().alpha(1.0f).setDuration(400).setListener((Animator.AnimatorListener) null);
                            return;
                        }
                        return;
                    }
                    FaceTecSessionActivity faceTecSessionActivity2 = (FaceTecSessionActivity) czVar.getActivity();
                    throw null;
                }
                return;
            }
            Bitmap bitmap = this.f10024f.f10692o.f10741m;
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void aw() {
        aS = (aN + 93) % 128;
        ch chVar = this.f10051c;
        if (chVar != null) {
            chVar.f();
        }
        try {
            this.f10013P = cp.q();
        } catch (Exception e9) {
            ba.d(e9.getMessage());
        }
        if (bh.e() && !(!this.f10020X)) {
            aN = (aS + 3) % 128;
            this.Q = cp.d(this, true);
            this.f10014R = cp.b(this, true);
            if (this.f10014R.length > 0) {
                this.f10005H = BitmapFactory.decodeByteArray(this.f10014R[0], 0, this.f10014R[0].length);
            }
        }
        if (bh.c()) {
            int i6 = aS + 61;
            aN = i6 % 128;
            if (i6 % 2 == 0) {
                C0491n nVar = this.f10029l;
                if (nVar != null) {
                    nVar.d();
                }
            } else {
                throw null;
            }
        }
        if (this.f10023b != null) {
            this.f10023b.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ax() {
        int i6 = aN + 23;
        aS = i6 % 128;
        int i9 = i6 % 2;
        J();
        if (i9 == 0) {
            int i10 = 74 / 0;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ay() {
        int i6 = aN + 25;
        aS = i6 % 128;
        int i9 = i6 % 2;
        L();
        if (i9 == 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0043, code lost:
        d((com.facetec.sdk.FaceTecIDScanNextStep) null, true, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (com.facetec.sdk.bd.f9987a == false) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
        if (com.facetec.sdk.bd.f9987a == false) goto L_0x001f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void az() {
        /*
            r6 = this;
            com.facetec.sdk.cu r0 = r6.f10027i
            if (r0 == 0) goto L_0x0046
            int r0 = aN
            int r0 = r0 + 95
            int r1 = r0 % 128
            aS = r1
            int r0 = r0 % 2
            r2 = 0
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L_0x001b
            boolean r0 = com.facetec.sdk.bd.f9987a
            r5 = 94
            int r5 = r5 / r2
            if (r0 != 0) goto L_0x0043
            goto L_0x001f
        L_0x001b:
            boolean r0 = com.facetec.sdk.bd.f9987a
            if (r0 != 0) goto L_0x0043
        L_0x001f:
            int r1 = r1 + 27
            int r0 = r1 % 128
            aN = r0
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0036
            com.facetec.sdk.cu r0 = r6.f10027i
            com.facetec.sdk.k0 r1 = new com.facetec.sdk.k0
            r2 = 19
            r1.<init>(r6, r2)
            r0.d(r4, r3, r1)
            goto L_0x0042
        L_0x0036:
            com.facetec.sdk.cu r0 = r6.f10027i
            com.facetec.sdk.k0 r1 = new com.facetec.sdk.k0
            r4 = 19
            r1.<init>(r6, r4)
            r0.d(r2, r3, r1)
        L_0x0042:
            return
        L_0x0043:
            r6.d(r3, r4, r4)
        L_0x0046:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.az():void");
    }

    private void b(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        if (this.f10027i == null) {
            aN = (aS + 115) % 128;
            e(faceTecIDScanNextStep, false);
            this.aa = false;
            aS = (aN + 109) % 128;
            return;
        }
        this.f10027i.a(new C0484j0(this, faceTecIDScanNextStep, 4));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void ba() {
        int i6 = aN + 47;
        aS = i6 % 128;
        if (i6 % 2 != 0) {
            du.e((Context) this);
            aS = (aN + 31) % 128;
            return;
        }
        du.e((Context) this);
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x0108  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object c(java.lang.Object[] r26) {
        /*
            r1 = 1
            r0 = 2
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = r26[r2]
            com.facetec.sdk.bf r4 = (com.facetec.sdk.bf) r4
            com.facetec.sdk.du.h()
            boolean r5 = r4.f10016T
            r11 = 0
            if (r5 != 0) goto L_0x0015
            goto L_0x0083
        L_0x0015:
            int r5 = aN
            int r5 = r5 + 101
            int r5 = r5 % 128
            aS = r5
            boolean r6 = r4.f10003F
            if (r6 != 0) goto L_0x0083
            int r5 = r5 + 71
            int r6 = r5 % 128
            aN = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L_0x003e
            r4.f10016T = r1     // Catch:{ all -> 0x003b }
            com.facetec.sdk.ch r5 = com.facetec.sdk.ch.e((android.app.Activity) r4)     // Catch:{ all -> 0x003b }
            r4.f10051c = r5     // Catch:{ all -> 0x003b }
            r4.T()     // Catch:{ all -> 0x003b }
            com.facetec.sdk.ah r5 = r4.am     // Catch:{ all -> 0x003b }
        L_0x0037:
            r5.e()     // Catch:{ all -> 0x003b }
            goto L_0x0083
        L_0x003b:
            r0 = move-exception
            r6 = r0
            goto L_0x004c
        L_0x003e:
            r4.f10016T = r2     // Catch:{ all -> 0x003b }
            com.facetec.sdk.ch r5 = com.facetec.sdk.ch.e((android.app.Activity) r4)     // Catch:{ all -> 0x003b }
            r4.f10051c = r5     // Catch:{ all -> 0x003b }
            r4.T()     // Catch:{ all -> 0x003b }
            com.facetec.sdk.ah r5 = r4.am     // Catch:{ all -> 0x003b }
            goto L_0x0037
        L_0x004c:
            com.facetec.sdk.c r7 = com.facetec.sdk.C0469c.SEVERE_ERROR
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR
            r0.append(r3)
            java.lang.String r5 = ": "
            r0.append(r5)
            java.lang.String r5 = r6.getMessage()
            r0.append(r5)
            java.lang.String r8 = r0.toString()
            boolean r0 = com.facetec.sdk.ah.f9633a
            if (r0 != 0) goto L_0x0076
            int r0 = aS
            int r0 = r0 + 89
            int r0 = r0 % 128
            aN = r0
            r9 = 1
            goto L_0x0077
        L_0x0076:
            r9 = 0
        L_0x0077:
            int r10 = r3.ordinal()
            r5 = r4
            com.facetec.sdk.C0497q.d(r5, r6, r7, r8, r9, r10)
            r4.e((com.facetec.sdk.FaceTecSessionStatus) r3)
            return r11
        L_0x0083:
            boolean r5 = r4.ad
            if (r5 == 0) goto L_0x009d
            boolean r5 = com.facetec.sdk.bz.f(r4)
            if (r5 == 0) goto L_0x009a
            com.facetec.sdk.FaceTecSessionStatus r0 = com.facetec.sdk.FaceTecSessionStatus.LOCKED_OUT
            r4.e((com.facetec.sdk.FaceTecSessionStatus) r0)
            int r0 = aS
            int r0 = r0 + r1
            int r0 = r0 % 128
            aN = r0
            return r11
        L_0x009a:
            com.facetec.sdk.bz.e((android.content.Context) r4)
        L_0x009d:
            com.facetec.sdk.cw r5 = r4.f10024f
            java.lang.String r6 = "RetryFaceScan"
            if (r5 == 0) goto L_0x00bc
            int r5 = aS
            int r5 = r5 + 125
            int r5 = r5 % 128
            aN = r5
            android.app.FragmentManager r5 = r4.getFragmentManager()
            android.app.Fragment r5 = r5.findFragmentByTag(r6)
            if (r5 != 0) goto L_0x00b6
            goto L_0x00bc
        L_0x00b6:
            com.facetec.sdk.cw r5 = r4.f10024f
            r5.b((android.content.Context) r4, (boolean) r1)
            goto L_0x00fc
        L_0x00bc:
            com.facetec.sdk.cw r5 = r4.f10024f
            if (r5 != 0) goto L_0x00c6
            com.facetec.sdk.cw r5 = com.facetec.sdk.cw.s()
            r4.f10024f = r5
        L_0x00c6:
            boolean r5 = r4.ad
            if (r5 == r1) goto L_0x00de
            android.app.FragmentManager r5 = r4.getFragmentManager()
            android.app.FragmentTransaction r5 = r5.beginTransaction()
            int r7 = r4.aq
            com.facetec.sdk.cw r8 = r4.f10024f
            android.app.FragmentTransaction r5 = r5.replace(r7, r8, r6)
            r5.commitAllowingStateLoss()
            goto L_0x00fc
        L_0x00de:
            int r5 = aS
            int r5 = r5 + 37
            int r7 = r5 % 128
            aN = r7
            int r5 = r5 % r0
            if (r5 != 0) goto L_0x015c
            android.app.FragmentManager r5 = r4.getFragmentManager()
            android.app.FragmentTransaction r5 = r5.beginTransaction()
            int r7 = r4.aq
            com.facetec.sdk.cw r8 = r4.f10024f
            android.app.FragmentTransaction r5 = r5.add(r7, r8, r6)
            r5.commitAllowingStateLoss()
        L_0x00fc:
            r4.ad = r2
            com.facetec.sdk.FaceTecCustomization r5 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecCancelButtonCustomization r5 = r5.f9362k
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r5 = r5.f9347c
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r6 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM
            if (r5 != r6) goto L_0x0156
            int r5 = aS
            int r5 = r5 + 61
            int r6 = r5 % 128
            aN = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L_0x0135
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r2] = r4
            r0[r1] = r3
            int r17 = com.facetec.sdk.ox.d.c()
            int r13 = com.facetec.sdk.fa.AnonymousClass5.e()
            int r15 = com.facetec.sdk.ey.h()
            int r12 = com.facetec.sdk.gk.AnonymousClass1.b()
            r18 = 2106554968(0x7d8f7a58, float:2.3839356E37)
            r14 = -2106554964(0xffffffff827085ac, float:-1.7670777E-37)
            r16 = r0
            e(r12, r13, r14, r15, r16, r17, r18)
            goto L_0x0156
        L_0x0135:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r2] = r4
            r0[r1] = r3
            int r24 = com.facetec.sdk.ox.d.c()
            int r20 = com.facetec.sdk.fa.AnonymousClass5.e()
            int r22 = com.facetec.sdk.ey.h()
            int r19 = com.facetec.sdk.gk.AnonymousClass1.b()
            r25 = 2106554968(0x7d8f7a58, float:2.3839356E37)
            r21 = -2106554964(0xffffffff827085ac, float:-1.7670777E-37)
            r23 = r0
            e(r19, r20, r21, r22, r23, r24, r25)
        L_0x0156:
            r0 = 1000(0x3e8, float:1.401E-42)
            r4.d((int) r0)
            return r11
        L_0x015c:
            android.app.FragmentManager r0 = r4.getFragmentManager()
            android.app.FragmentTransaction r0 = r0.beginTransaction()
            int r1 = r4.aq
            com.facetec.sdk.cw r2 = r4.f10024f
            android.app.FragmentTransaction r0 = r0.add(r1, r2, r6)
            r0.commitAllowingStateLoss()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.c(java.lang.Object[]):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat d(View view, WindowInsetsCompat windowInsetsCompat) {
        aN = (aS + 33) % 128;
        c e9 = windowInsetsCompat.e(n0.d());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = e9.f3878b;
        marginLayoutParams.leftMargin = e9.f3877a;
        marginLayoutParams.bottomMargin = e9.f3880d;
        marginLayoutParams.rightMargin = e9.f3879c;
        view.setLayoutParams(marginLayoutParams);
        WindowInsetsCompat windowInsetsCompat2 = WindowInsetsCompat.f7255b;
        aN = (aS + 59) % 128;
        return windowInsetsCompat2;
    }

    public static /* synthetic */ Object e(int i6, int i9, int i10, int i11, Object[] objArr, int i12, int i13) {
        ViewPropertyAnimator listener;
        C0486k0 k0Var;
        String str;
        ch chVar;
        int i14 = ~i13;
        int i15 = ~i12;
        int i16 = ~(i14 | i15);
        int i17 = ~i10;
        int i18 = ~(i17 | i15);
        int i19 = i16 | i18 | (~(i13 | i10 | i12));
        int i20 = i14 | i17;
        int i21 = (~i20) | i16 | i18;
        int i22 = (~(i12 | i10)) | (~(i20 | i15)) | (~(i13 | i12));
        int i23 = 1449656320 * i9;
        int i24 = (423624704 * i6) + (-16252928 * i11) + i23 + (1881159201 * i22) + (-532648894 * i21) + (-1881159201 * i19) + (-431502880 * i10) + (i13 * -431502880) + 875560960;
        int i25 = (-427515960 * i6) + (-298151579 * i11) + i13 + i10 + i9;
        int i26 = i25 * i25;
        int i27 = i21 * 846;
        int i28 = i22 * 423;
        int i29 = i9 * -2003554617;
        int i30 = i11 * 1812671363;
        int i31 = i6 * -1519508360;
        int i32 = i26 * -1288372224;
        int i33 = i32 + i31 + i30 + i29 + i28 + i27 + (i19 * -423) + (i10 * -2003555040) + ((i13 * -2003555040) - 1632655964);
        switch ((i33 * i33 * -1796407296) + (1109590016 * i26) + i24) {
            case 1:
                return c(objArr);
            case 2:
                return e(objArr);
            case 3:
                return a(objArr);
            case 4:
                bf bfVar = objArr[0];
                int intValue = objArr[1].intValue();
                int i34 = aN;
                aS = (i34 + 11) % 128;
                ImageView imageView = bfVar.f10041y;
                if (imageView == null) {
                    return null;
                }
                aS = (i34 + 65) % 128;
                if (FaceTecSDK.f9398a.f9362k.f9347c != FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
                    return null;
                }
                int i35 = aN + 67;
                aS = i35 % 128;
                if (i35 % 2 == 0) {
                    listener = imageView.animate().alpha(1.0f).setDuration(500).setStartDelay((long) intValue).setListener((Animator.AnimatorListener) null);
                    k0Var = new C0486k0(bfVar, 24);
                } else {
                    listener = imageView.animate().alpha(1.0f).setDuration(500).setStartDelay((long) intValue).setListener((Animator.AnimatorListener) null);
                    k0Var = new C0486k0(bfVar, 24);
                }
                listener.withEndAction(k0Var).start();
                return null;
            case 5:
                return d(objArr);
            case 6:
                bf bfVar2 = objArr[0];
                aS = (aN + 29) % 128;
                bfVar2.W();
                bfVar2.O();
                aN = (aS + 91) % 128;
                return null;
            case 7:
                return b(objArr);
            case 8:
                return h(objArr);
            case 9:
                int i36 = aN + 35;
                aS = i36 % 128;
                objArr[0].f10039v.animate().alpha(i36 % 2 == 0 ? 2.0f : 0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
                return null;
            case 10:
                return f(objArr);
            case 11:
                return j(objArr);
            case 12:
                return i(objArr);
            case 13:
                return g(objArr);
            case 14:
                return k(objArr);
            case 15:
                return l(objArr);
            case 16:
                return n(objArr);
            case 17:
                bf bfVar3 = objArr[0];
                boolean booleanValue = objArr[1].booleanValue();
                if (!booleanValue) {
                    str = di.b(cf.FINISHED_WITH_ERROR, bfVar3.ao);
                    aN = (aS + 97) % 128;
                } else {
                    aS = (aN + 59) % 128;
                    str = di.b(cf.FINISHED_WITH_SUCCESS, bfVar3.ao);
                }
                bfVar3.f10027i.d(new C0478g0(2, bfVar3, str, booleanValue), 500);
                return null;
            case 18:
                return m(objArr);
            case 19:
                return o(objArr);
            case 20:
                return p(objArr);
            case 21:
                bf bfVar4 = objArr[0];
                bfVar4.f10019W = false;
                FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY;
                FaceTecSessionResult faceTecSessionResult = new FaceTecSessionResult(faceTecSessionStatus, bfVar4.Q, bfVar4.f10014R, bfVar4.f10013P);
                faceTecSessionResult.b(ch.f10491d);
                if (FaceTecSessionActivity.f9417b != null) {
                    aS = (aN + 83) % 128;
                    bfVar4.ab = true;
                    bfVar4.f9999B = faceTecSessionResult;
                    if (faceTecSessionResult.getStatus() != null) {
                        aN = (aS + 111) % 128;
                        C0497q.d((Context) bfVar4, C0469c.FACESCAN_CALLBACK_CALLED, bfVar4.f9999B.getStatus().toString(), (Throwable) null);
                        aS = (aN + 45) % 128;
                    }
                    FaceTecSessionActivity.f9417b.processSessionWhileFaceTecSDKWaits(faceTecSessionResult, new be(bfVar4));
                    return null;
                }
                bfVar4.d(faceTecSessionStatus);
                return null;
            case 22:
                bf bfVar5 = objArr[0];
                boolean booleanValue2 = objArr[1].booleanValue();
                int i37 = aN + 75;
                aS = i37 % 128;
                if (i37 % 2 == 0) {
                    bfVar5.j(booleanValue2);
                    chVar = bfVar5.f10051c;
                    chVar.f10500e = false;
                } else {
                    bfVar5.j(booleanValue2);
                    chVar = bfVar5.f10051c;
                    chVar.f10500e = true;
                }
                chVar.k();
                return null;
            case 23:
                bf bfVar6 = objArr[0];
                FaceTecIDScanNextStep faceTecIDScanNextStep = objArr[1];
                if (bfVar6.f10027i == null) {
                    return null;
                }
                int i38 = (aS + 93) % 128;
                aN = i38;
                if (!bd.f9987a) {
                    aS = (i38 + 51) % 128;
                    bfVar6.f10027i.d(true, FaceTecCustomization.overrideResultScreenSuccessMessage, new C0484j0(bfVar6, faceTecIDScanNextStep, 3));
                    return null;
                }
                bfVar6.d(faceTecIDScanNextStep, true, false);
                aN = (aS + 29) % 128;
                return null;
            case 24:
                bf bfVar7 = objArr[0];
                aN = (aS + 55) % 128;
                bfVar7.aA = false;
                bfVar7.getFragmentManager().beginTransaction().replace(bfVar7.aq, bfVar7.f9998A, "IDScan").commitAllowingStateLoss();
                bfVar7.f10051c.c(bfVar7.f9998A.f10166l);
                bfVar7.f9998A.d(new C0486k0(bfVar7, 25), 100);
                aS = (aN + 25) % 128;
                return null;
            case 25:
                return s(objArr);
            case 26:
                return q(objArr);
            default:
                bf bfVar8 = objArr[0];
                aN = (aS + 37) % 128;
                db.d(new C0486k0(bfVar8, 22)).c(new C0486k0(bfVar8, 23));
                aS = (aN + 63) % 128;
                return null;
        }
    }

    private static /* synthetic */ Object f(Object[] objArr) {
        aN = (aS + 13) % 128;
        objArr[0].R();
        int i6 = aS + 103;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 74 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object g(Object[] objArr) {
        bf bfVar = objArr[0];
        bfVar.av = true;
        bfVar.f10042z = UUID.randomUUID().toString();
        bfVar.f10051c.c(bfVar.f9998A.f10166l);
        bfVar.getFragmentManager().beginTransaction().replace(bfVar.aq, bfVar.f9998A, "IDScan").commitAllowingStateLoss();
        if (bfVar.j) {
            aS = (aN + 73) % 128;
            bfVar.a(C0497q.e.USER_WAS_SUCCESSFUL, true);
        }
        int i6 = aN + 105;
        aS = i6 % 128;
        if (i6 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        cu cuVar = this.f10027i;
        cu cuVar2 = this.f10027i;
        Objects.requireNonNull(cuVar2);
        cuVar.d((Runnable) new aq.c(new C0484j0(this, faceTecIDScanNextStep, 2)));
        aN = (aS + 83) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        aN = (aS + 107) % 128;
        if (isFinishing()) {
            int i6 = aS + 87;
            aN = i6 % 128;
            if (i6 % 2 != 0) {
                int i9 = 25 / 0;
                return;
            }
            return;
        }
        e(faceTecIDScanNextStep, false);
        this.aa = false;
        this.f10027i.c((Runnable) new C0486k0(this, 26));
    }

    public static void init$0() {
        $$a = new byte[]{Framer.EXIT_FRAME_PREFIX, Framer.EXIT_FRAME_PREFIX, -15, 55};
        $$b = HttpStatus.HTTP_SWITCHING_PROTOCOLS;
    }

    public static void init$1() {
        $$d = new byte[]{108, -57, -11, 48, -10, 4, 65, -54, 7, 0, 0, -13, 17, 4, 55, -67, 17, -5, 63, -55, 5, 66, -14};
        $$e = 93;
    }

    public static void init$2() {
        $$c = new byte[]{118, 11, 29, -8};
        $$f = 204;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ byte[] j(String str) {
        int i6 = aN + 31;
        aS = i6 % 128;
        int i9 = i6 % 2;
        return cp.s(str, this.f10042z, "", bh.j((Context) this).getBoolean(as.aa, false));
    }

    private static /* synthetic */ Object k(Object[] objArr) {
        boolean z9 = false;
        bf bfVar = objArr[0];
        boolean booleanValue = objArr[1].booleanValue();
        synchronized (bfVar) {
            try {
                ch chVar = bfVar.f10051c;
                if (chVar != null) {
                    chVar.m();
                    if (booleanValue) {
                        ch.a();
                        bfVar.f10051c = null;
                    } else {
                        z9 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z9) {
            Thread thread = new Thread(new C0502s0(bfVar, 3));
            thread.setPriority(10);
            thread.start();
        }
        return null;
    }

    private static /* synthetic */ Object l(Object[] objArr) {
        int i6 = aN + 31;
        aS = i6 % 128;
        int i9 = i6 % 2;
        objArr[0].d(0);
        int i10 = aN + 81;
        aS = i10 % 128;
        if (i10 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object n(Object[] objArr) {
        bf bfVar = objArr[0];
        aS = (aN + 95) % 128;
        du.h();
        bfVar.c(C0497q.e.SESSION_TIMEOUT);
        bfVar.ad();
        try {
            Object[] objArr2 = {bfVar, Boolean.FALSE};
            int b9 = al.b();
            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, -2026569841, au.AnonymousClass3.c(), objArr2, b9, 2026569863);
            bfVar.a(400);
            aS = (aN + 27) % 128;
            return null;
        } catch (Throwable th) {
            Throwable th2 = th;
            C0469c cVar = C0469c.SEVERE_ERROR;
            StringBuilder sb = new StringBuilder();
            FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR;
            sb.append(faceTecSessionStatus);
            sb.append(": ");
            sb.append(th2.getMessage());
            C0497q.d(bfVar, th2, cVar, sb.toString(), true, faceTecSessionStatus.ordinal());
            bfVar.e(faceTecSessionStatus);
            return null;
        }
    }

    private static /* synthetic */ Object s(Object[] objArr) {
        bf bfVar = objArr[0];
        if (bfVar.isFinishing()) {
            return null;
        }
        dd ddVar = bfVar.f10018V;
        if (bh.c()) {
            aN = (aS + 109) % 128;
            try {
                FaceTecSize a3 = dm.a((Activity) ddVar.f10780e.get());
                double d9 = (double) dm.d().width;
                double d10 = (double) dm.d().height;
                double d11 = d10 / d9;
                int i6 = a3.width;
                String str = "%.2f";
                double d12 = ((double) a3.height) / ((double) i6);
                if (Math.abs(d9 - ((double) i6)) <= 0.0d) {
                    return null;
                }
                C0469c cVar = C0469c.UNEXPECTED_ACTIVITY_WINDOW_SIZE;
                StringBuilder sb = new StringBuilder("AS: ");
                sb.append(a3.width);
                sb.append("x");
                sb.append(a3.height);
                sb.append(" (");
                Object[] objArr2 = {Double.valueOf(d12)};
                String str2 = str;
                sb.append(String.format(str2, objArr2));
                sb.append(") | SS: ");
                sb.append(d9);
                sb.append("x");
                sb.append(d10);
                sb.append(" (");
                sb.append(String.format(str2, new Object[]{Double.valueOf(d11)}));
                sb.append(")");
                C0497q.d((Context) ddVar.f10780e.get(), cVar, sb.toString(), (Throwable) null);
                return null;
            } catch (Exception e9) {
                C0497q.d((Context) ddVar.f10780e.get(), C0469c.UNEXPECTED_ACTIVITY_WINDOW_SIZE, "Error getting diagnostic data.", (Throwable) e9);
            }
        }
        aN = (aS + 5) % 128;
        return null;
    }

    public void attachBaseContext(Context context) {
        aS = (aN + 51) % 128;
        super.attachBaseContext(context);
        int i6 = aS + 7;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 19 / 0;
        }
    }

    public final synchronized void m() {
        int i6 = aS + 91;
        aN = i6 % 128;
        if (i6 % 2 == 0) {
            c(C0497q.e.USER_CANCELLED);
            C0469c cVar = C0469c.NON_FATAL_ERROR;
            FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.USER_CANCELLED;
            C0497q.d((Context) this, cVar, faceTecSessionStatus.toString(), (Throwable) null);
            c(faceTecSessionStatus, (FaceTecIDScanStatus) null);
        } else {
            c(C0497q.e.USER_CANCELLED);
            C0469c cVar2 = C0469c.NON_FATAL_ERROR;
            FaceTecSessionStatus faceTecSessionStatus2 = FaceTecSessionStatus.USER_CANCELLED;
            C0497q.d((Context) this, cVar2, faceTecSessionStatus2.toString(), (Throwable) null);
            c(faceTecSessionStatus2, (FaceTecIDScanStatus) null);
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0066, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void o() {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            monitor-enter(r10)
            com.facetec.sdk.c r2 = com.facetec.sdk.C0469c.NON_FATAL_ERROR     // Catch:{ all -> 0x0063 }
            com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.USER_CANCELLED     // Catch:{ all -> 0x0063 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0063 }
            r4 = 0
            com.facetec.sdk.C0497q.d((android.content.Context) r10, (com.facetec.sdk.C0469c) r2, (java.lang.String) r3, (java.lang.Throwable) r4)     // Catch:{ all -> 0x0063 }
            com.facetec.sdk.ch r2 = r10.f10051c     // Catch:{ all -> 0x0063 }
            if (r2 != 0) goto L_0x0015
            monitor-exit(r10)
            return
        L_0x0015:
            r2.j()     // Catch:{ all -> 0x0063 }
            com.facetec.sdk.ch r2 = r10.f10051c     // Catch:{ all -> 0x0063 }
            r2.b((boolean) r1)     // Catch:{ all -> 0x0063 }
            com.facetec.sdk.ch r2 = r10.f10051c     // Catch:{ all -> 0x0063 }
            boolean r2 = r2.c(r10, r0)     // Catch:{ all -> 0x0063 }
            r2 = r2 ^ r1
            if (r2 == r1) goto L_0x0027
            goto L_0x0059
        L_0x0027:
            int r2 = aS     // Catch:{ all -> 0x0063 }
            int r2 = r2 + 115
            int r2 = r2 % 128
            aN = r2     // Catch:{ all -> 0x0063 }
            r2 = 2
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch:{ all -> 0x0063 }
            r7[r0] = r10     // Catch:{ all -> 0x0063 }
            java.lang.String r0 = com.facetec.sdk.as.f9825s     // Catch:{ all -> 0x0063 }
            r7[r1] = r0     // Catch:{ all -> 0x0063 }
            int r8 = com.facetec.sdk.ox.d.c()     // Catch:{ all -> 0x0063 }
            int r4 = com.facetec.sdk.ey.h()     // Catch:{ all -> 0x0063 }
            int r6 = com.facetec.sdk.pe.c.a()     // Catch:{ all -> 0x0063 }
            int r3 = com.facetec.sdk.pe.c.a()     // Catch:{ all -> 0x0063 }
            r9 = 1761426443(0x68fd3c0b, float:9.5669305E24)
            r5 = -1761426436(0xffffffff9702c3fc, float:-4.2252633E-25)
            e(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0063 }
            int r0 = aN     // Catch:{ all -> 0x0063 }
            int r0 = r0 + 103
            int r0 = r0 % 128
            aS = r0     // Catch:{ all -> 0x0063 }
        L_0x0059:
            com.facetec.sdk.cw r0 = r10.f10024f     // Catch:{ all -> 0x0063 }
            if (r0 == 0) goto L_0x0065
            com.facetec.sdk.cw r0 = r10.f10024f     // Catch:{ all -> 0x0063 }
            r0.p()     // Catch:{ all -> 0x0063 }
            goto L_0x0065
        L_0x0063:
            r0 = move-exception
            goto L_0x0067
        L_0x0065:
            monitor-exit(r10)
            return
        L_0x0067:
            monitor-exit(r10)     // Catch:{ all -> 0x0063 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.o():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:116:0x01fa, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a3, code lost:
        if (ag() != false) goto L_0x01f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x010f, code lost:
        if (r12.ai != false) goto L_0x0111;
     */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x014a A[Catch:{ all -> 0x0090 }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0153 A[Catch:{ all -> 0x0090 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void onBackPressed() {
        /*
            r12 = this;
            r0 = 15
            r1 = 0
            r2 = 1
            monitor-enter(r12)
            boolean r3 = r12.I()     // Catch:{ all -> 0x0090 }
            if (r3 == 0) goto L_0x000d
            monitor-exit(r12)
            return
        L_0x000d:
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch:{ all -> 0x0090 }
            r8[r1] = r12     // Catch:{ all -> 0x0090 }
            java.lang.String r3 = "android.app.ActivityThread"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0090 }
            java.lang.String r4 = "currentApplication"
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch:{ all -> 0x0090 }
            java.lang.reflect.Method r3 = r3.getMethod(r4, r5)     // Catch:{ all -> 0x0090 }
            r11 = 0
            java.lang.Object r3 = r3.invoke(r11, r11)     // Catch:{ all -> 0x0090 }
            android.content.Context r3 = (android.content.Context) r3     // Catch:{ all -> 0x0090 }
            android.content.res.Resources r3 = r3.getResources()     // Catch:{ all -> 0x0090 }
            android.content.res.Configuration r3 = r3.getConfiguration()     // Catch:{ all -> 0x0090 }
            int r9 = r3.screenWidthDp     // Catch:{ all -> 0x0090 }
            java.lang.String r3 = "android.app.ActivityThread"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0090 }
            java.lang.String r4 = "currentApplication"
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch:{ all -> 0x0090 }
            java.lang.reflect.Method r3 = r3.getMethod(r4, r5)     // Catch:{ all -> 0x0090 }
            java.lang.Object r3 = r3.invoke(r11, r11)     // Catch:{ all -> 0x0090 }
            android.content.Context r3 = (android.content.Context) r3     // Catch:{ all -> 0x0090 }
            android.content.res.Resources r3 = r3.getResources()     // Catch:{ all -> 0x0090 }
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()     // Catch:{ all -> 0x0090 }
            int r5 = r3.heightPixels     // Catch:{ all -> 0x0090 }
            int r7 = com.facetec.sdk.fa.AnonymousClass5.e()     // Catch:{ all -> 0x0090 }
            java.lang.String r3 = "android.app.ActivityThread"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x0090 }
            java.lang.String r4 = "currentApplication"
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch:{ all -> 0x0090 }
            java.lang.reflect.Method r3 = r3.getMethod(r4, r6)     // Catch:{ all -> 0x0090 }
            java.lang.Object r3 = r3.invoke(r11, r11)     // Catch:{ all -> 0x0090 }
            android.content.Context r3 = (android.content.Context) r3     // Catch:{ all -> 0x0090 }
            android.content.res.Resources r3 = r3.getResources()     // Catch:{ all -> 0x0090 }
            android.content.res.Configuration r3 = r3.getConfiguration()     // Catch:{ all -> 0x0090 }
            int r4 = r3.uiMode     // Catch:{ all -> 0x0090 }
            r10 = 14627128(0xdf3138, float:2.0496972E-38)
            r6 = -14627108(0xffffffffff20cedc, float:-2.1375055E38)
            java.lang.Object r3 = e(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0090 }
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch:{ all -> 0x0090 }
            boolean r3 = r3.booleanValue()     // Catch:{ all -> 0x0090 }
            if (r3 != 0) goto L_0x01f9
            com.facetec.sdk.ce r3 = r12.f10010M     // Catch:{ all -> 0x0090 }
            if (r3 == 0) goto L_0x0093
            com.facetec.sdk.ce r3 = r12.f10010M     // Catch:{ all -> 0x0090 }
            boolean r3 = r3.c()     // Catch:{ all -> 0x0090 }
            if (r3 == 0) goto L_0x0093
            goto L_0x01f9
        L_0x0090:
            r0 = move-exception
            goto L_0x01fb
        L_0x0093:
            int r3 = aN     // Catch:{ all -> 0x0090 }
            int r3 = r3 + r0
            int r4 = r3 % 128
            aS = r4     // Catch:{ all -> 0x0090 }
            int r3 = r3 % 2
            if (r3 != 0) goto L_0x00a9
            boolean r3 = r12.ag()     // Catch:{ all -> 0x0090 }
            int r0 = r0 / r1
            if (r3 == 0) goto L_0x00b1
            goto L_0x01f9
        L_0x00a7:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0090 }
        L_0x00a9:
            boolean r0 = r12.ag()     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x00b1
            goto L_0x01f9
        L_0x00b1:
            android.widget.ImageView r0 = r12.f10041y     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x00c9
            int r3 = aS     // Catch:{ all -> 0x0090 }
            int r3 = r3 + 81
            int r3 = r3 % 128
            aN = r3     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.FaceTecCustomization r3 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.FaceTecCancelButtonCustomization r3 = r3.f9362k     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r3 = r3.f9347c     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM     // Catch:{ all -> 0x0090 }
            if (r3 != r4) goto L_0x00c9
            goto L_0x0148
        L_0x00c9:
            com.facetec.sdk.cw r0 = r12.f10024f     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x00e2
            int r0 = aS     // Catch:{ all -> 0x0090 }
            int r0 = r0 + 83
            int r0 = r0 % 128
            aN = r0     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.cw r0 = r12.f10024f     // Catch:{ all -> 0x0090 }
            boolean r0 = r0.c()     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x00e2
            com.facetec.sdk.cw r0 = r12.f10024f     // Catch:{ all -> 0x0090 }
            android.widget.ImageView r0 = r0.f9959a     // Catch:{ all -> 0x0090 }
            goto L_0x0148
        L_0x00e2:
            boolean r0 = r12.ah()     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x00f5
            int r0 = aS     // Catch:{ all -> 0x0090 }
            int r0 = r0 + 87
            int r0 = r0 % 128
            aN = r0     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.bt r0 = r12.f10025g     // Catch:{ all -> 0x0090 }
            android.widget.ImageView r0 = r0.f9959a     // Catch:{ all -> 0x0090 }
            goto L_0x0148
        L_0x00f5:
            com.facetec.sdk.cu r0 = r12.f10027i     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x011e
            com.facetec.sdk.cu r0 = r12.f10027i     // Catch:{ all -> 0x0090 }
            boolean r0 = r0.c()     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x011e
            boolean r0 = r12.f10036s     // Catch:{ all -> 0x0090 }
            if (r0 != 0) goto L_0x0111
            int r0 = aS     // Catch:{ all -> 0x0090 }
            int r0 = r0 + 89
            int r0 = r0 % 128
            aN = r0     // Catch:{ all -> 0x0090 }
            boolean r0 = r12.ai     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x011e
        L_0x0111:
            int r0 = aN     // Catch:{ all -> 0x0090 }
            int r0 = r0 + 113
            int r0 = r0 % 128
            aS = r0     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.cu r0 = r12.f10027i     // Catch:{ all -> 0x0090 }
            android.widget.ImageView r0 = r0.f10653i     // Catch:{ all -> 0x0090 }
            goto L_0x0148
        L_0x011e:
            com.facetec.sdk.ay r0 = r12.f10023b     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x012c
            com.facetec.sdk.ay r0 = r12.f10023b     // Catch:{ all -> 0x0090 }
            boolean r0 = r0.c()     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x012c
            r0 = 1
            goto L_0x012d
        L_0x012c:
            r0 = 0
        L_0x012d:
            if (r0 == r2) goto L_0x0144
            boolean r0 = r12.av     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x0142
            int r0 = aS     // Catch:{ all -> 0x0090 }
            int r0 = r0 + 59
            int r0 = r0 % 128
            aN = r0     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.bn r0 = r12.f9998A     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x0142
            android.widget.ImageView r0 = r0.f10159d     // Catch:{ all -> 0x0090 }
            goto L_0x0148
        L_0x0142:
            r0 = r11
            goto L_0x0148
        L_0x0144:
            com.facetec.sdk.ay r0 = r12.f10023b     // Catch:{ all -> 0x0090 }
            android.widget.ImageView r0 = r0.f9885e     // Catch:{ all -> 0x0090 }
        L_0x0148:
            if (r0 != 0) goto L_0x0153
            com.facetec.sdk.c r0 = com.facetec.sdk.C0469c.DEFINITELY_BUG_IF_SEEN     // Catch:{ all -> 0x0090 }
            java.lang.String r1 = "Unexpected Scenario: isCancelButtonVisibleAndEnabled -> cancelButton == null "
            com.facetec.sdk.C0497q.d((android.content.Context) r12, (com.facetec.sdk.C0469c) r0, (java.lang.String) r1, (java.lang.Throwable) r11)     // Catch:{ all -> 0x0090 }
            goto L_0x01f9
        L_0x0153:
            int r3 = r0.getVisibility()     // Catch:{ all -> 0x0090 }
            if (r3 != 0) goto L_0x01f9
            float r3 = r0.getAlpha()     // Catch:{ all -> 0x0090 }
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x01f9
            boolean r0 = r0.isEnabled()     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x01f9
            boolean r0 = r12.ai     // Catch:{ all -> 0x0090 }
            if (r0 != 0) goto L_0x01f4
            boolean r0 = r12.av     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x01a3
            int r0 = aN     // Catch:{ all -> 0x0090 }
            int r3 = r0 + 59
            int r3 = r3 % 128
            aS = r3     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.bn r3 = r12.f9998A     // Catch:{ all -> 0x0090 }
            if (r3 == 0) goto L_0x01a3
            int r0 = r0 + 87
            int r0 = r0 % 128
            aS = r0     // Catch:{ all -> 0x0090 }
            boolean r0 = r3.c()     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x019c
            com.facetec.sdk.b r0 = r3.f10161f     // Catch:{ all -> 0x0090 }
            r0.e((boolean) r1, (boolean) r2)     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.b r0 = r3.f10162g     // Catch:{ all -> 0x0090 }
            r0.e((boolean) r1, (boolean) r2)     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.b r0 = r3.f10156a     // Catch:{ all -> 0x0090 }
            r0.e((boolean) r1, (boolean) r2)     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.b r0 = r3.f10160e     // Catch:{ all -> 0x0090 }
            r0.e((boolean) r1, (boolean) r2)     // Catch:{ all -> 0x0090 }
        L_0x019c:
            com.facetec.sdk.FaceTecIDScanStatus r0 = com.facetec.sdk.FaceTecIDScanStatus.USER_CANCELED     // Catch:{ all -> 0x0090 }
            r12.e((com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ all -> 0x0090 }
            monitor-exit(r12)
            return
        L_0x01a3:
            boolean r0 = r12.c()     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x01b3
            r12.a((boolean) r1)     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.FaceTecSessionStatus r0 = com.facetec.sdk.FaceTecSessionStatus.CAMERA_PERMISSION_DENIED     // Catch:{ all -> 0x0090 }
            r12.d((com.facetec.sdk.FaceTecSessionStatus) r0)     // Catch:{ all -> 0x0090 }
            monitor-exit(r12)
            return
        L_0x01b3:
            com.facetec.sdk.cw r0 = r12.f10024f     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x01d4
            android.app.FragmentManager r0 = r12.getFragmentManager()     // Catch:{ all -> 0x0090 }
            java.lang.String r1 = "RetryFaceScan"
            android.app.Fragment r0 = r0.findFragmentByTag(r1)     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x01d4
            android.app.FragmentManager r0 = r12.getFragmentManager()     // Catch:{ all -> 0x0090 }
            java.lang.String r1 = "RetryFaceScan"
            android.app.Fragment r0 = r0.findFragmentByTag(r1)     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.bc r0 = (com.facetec.sdk.bc) r0     // Catch:{ all -> 0x0090 }
            r0.g()     // Catch:{ all -> 0x0090 }
            monitor-exit(r12)
            return
        L_0x01d4:
            boolean r0 = r12.ah()     // Catch:{ all -> 0x0090 }
            if (r0 == 0) goto L_0x01f4
            com.facetec.sdk.bg$d r0 = r12.a()     // Catch:{ all -> 0x0090 }
            com.facetec.sdk.bg$d r1 = com.facetec.sdk.bg.d.GRANTED     // Catch:{ all -> 0x0090 }
            if (r0 == r1) goto L_0x01ef
            int r0 = aS     // Catch:{ all -> 0x0090 }
            int r0 = r0 + 73
            int r0 = r0 % 128
            aN = r0     // Catch:{ all -> 0x0090 }
            r12.t()     // Catch:{ all -> 0x0090 }
            monitor-exit(r12)
            return
        L_0x01ef:
            r12.n()     // Catch:{ all -> 0x0090 }
            monitor-exit(r12)
            return
        L_0x01f4:
            r12.l()     // Catch:{ all -> 0x0090 }
            monitor-exit(r12)
            return
        L_0x01f9:
            monitor-exit(r12)
            return
        L_0x01fb:
            monitor-exit(r12)     // Catch:{ all -> 0x0090 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.onBackPressed():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0309, code lost:
        if (r4 == com.facetec.sdk.FaceTecSDKStatus.DEVICE_LOCKED_OUT) goto L_0x030b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x0415, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void onCreate(android.os.Bundle r13) {
        /*
            r12 = this;
            monitor-enter(r12)
            r0 = 0
            super.onCreate(r0)     // Catch:{ all -> 0x0010 }
            r1 = 0
            if (r13 == 0) goto L_0x0013
            r12.setResult(r1)     // Catch:{ all -> 0x0010 }
            r12.finish()     // Catch:{ all -> 0x0010 }
            monitor-exit(r12)
            return
        L_0x0010:
            r13 = move-exception
            goto L_0x048b
        L_0x0013:
            com.facetec.sdk.bx r13 = new com.facetec.sdk.bx     // Catch:{ all -> 0x0010 }
            r13.<init>(r12)     // Catch:{ all -> 0x0010 }
            r12.f10011N = r13     // Catch:{ all -> 0x0010 }
            int r13 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0010 }
            r2 = 26
            if (r13 == r2) goto L_0x0037
            int r3 = aN     // Catch:{ all -> 0x0010 }
            int r3 = r3 + 11
            int r4 = r3 % 128
            aS = r4     // Catch:{ all -> 0x0010 }
            int r3 = r3 % 2
            if (r3 != 0) goto L_0x0032
            r3 = 54
            r12.setRequestedOrientation(r3)     // Catch:{ all -> 0x0010 }
            goto L_0x0037
        L_0x0032:
            r3 = 12
            r12.setRequestedOrientation(r3)     // Catch:{ all -> 0x0010 }
        L_0x0037:
            com.facetec.sdk.dg.c((android.app.Activity) r12)     // Catch:{ all -> 0x0010 }
            boolean r3 = com.facetec.sdk.dm.f10840d     // Catch:{ all -> 0x0010 }
            if (r3 == 0) goto L_0x0041
            com.facetec.sdk.dm.d(r12)     // Catch:{ all -> 0x0010 }
        L_0x0041:
            com.facetec.sdk.di.bo()     // Catch:{ all -> 0x0010 }
            android.content.Intent r4 = r12.getIntent()     // Catch:{ all -> 0x0010 }
            java.lang.String r5 = "facetec.idScanOnlyMode"
            boolean r4 = r4.getBooleanExtra(r5, r1)     // Catch:{ all -> 0x0010 }
            r12.j = r4     // Catch:{ all -> 0x0010 }
            com.facetec.sdk.FaceTecFaceScanProcessor r5 = com.facetec.sdk.FaceTecSessionActivity.f9417b     // Catch:{ all -> 0x0010 }
            if (r5 != 0) goto L_0x0063
            if (r4 != 0) goto L_0x0063
            java.lang.String r13 = "FaceTecSessionActivity must be launched with the constructor FaceTecSDK.createAndLaunchSession(...)."
            com.facetec.sdk.aw.c(r13)     // Catch:{ all -> 0x0010 }
            r12.setResult(r1)     // Catch:{ all -> 0x0010 }
            r12.finish()     // Catch:{ all -> 0x0010 }
            monitor-exit(r12)
            return
        L_0x0063:
            com.facetec.sdk.c r4 = com.facetec.sdk.C0469c.FULL_SESSION_START     // Catch:{ all -> 0x0010 }
            com.facetec.sdk.C0497q.d((android.content.Context) r12, (com.facetec.sdk.C0469c) r4, (java.lang.String) r0, (java.lang.Throwable) r0)     // Catch:{ all -> 0x0010 }
            android.view.Window r4 = r12.getWindow()     // Catch:{ all -> 0x0010 }
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            r4.clearFlags(r5)     // Catch:{ all -> 0x0010 }
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r4.addFlags(r5)     // Catch:{ all -> 0x0010 }
            com.facetec.sdk.FaceTecCustomization r4 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ all -> 0x0010 }
            boolean r4 = r4.f9357e     // Catch:{ all -> 0x0010 }
            if (r4 != 0) goto L_0x0085
            android.view.Window r4 = r12.getWindow()     // Catch:{ all -> 0x0010 }
            r5 = 8192(0x2000, float:1.14794E-41)
            r4.addFlags(r5)     // Catch:{ all -> 0x0010 }
        L_0x0085:
            int r4 = com.facetec.sdk.FaceTecCustomization.activityThemeId     // Catch:{ all -> 0x0010 }
            if (r4 == 0) goto L_0x008c
            r12.setTheme(r4)     // Catch:{ all -> 0x0010 }
        L_0x008c:
            android.content.Intent r4 = r12.getIntent()     // Catch:{ all -> 0x0010 }
            java.lang.String r5 = "facetec.serverSessionToken"
            java.lang.String r4 = r4.getStringExtra(r5)     // Catch:{ all -> 0x0010 }
            r12.f10026h = r4     // Catch:{ all -> 0x0010 }
            if (r4 == 0) goto L_0x009f
            java.lang.String r4 = r4.trim()     // Catch:{ all -> 0x0010 }
            goto L_0x00a1
        L_0x009f:
            java.lang.String r4 = ""
        L_0x00a1:
            r12.f10026h = r4     // Catch:{ all -> 0x0010 }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x0010 }
            if (r4 == 0) goto L_0x00b0
            com.facetec.sdk.FaceTecSessionStatus r13 = com.facetec.sdk.FaceTecSessionStatus.SESSION_EXPIRED     // Catch:{ all -> 0x0010 }
            r12.c((com.facetec.sdk.FaceTecSessionStatus) r13, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ all -> 0x0010 }
            monitor-exit(r12)
            return
        L_0x00b0:
            int r4 = com.facetec.sdk.R.layout.facetec_main_activity     // Catch:{ all -> 0x0010 }
            r12.setContentView(r4)     // Catch:{ all -> 0x0010 }
            boolean r4 = com.facetec.sdk.bh.c()     // Catch:{ all -> 0x0010 }
            if (r4 == 0) goto L_0x00cc
            android.content.IntentFilter r4 = new android.content.IntentFilter     // Catch:{ all -> 0x0010 }
            java.lang.String r5 = "android.intent.action.SCREEN_OFF"
            r4.<init>(r5)     // Catch:{ all -> 0x0010 }
            com.facetec.sdk.cq r5 = new com.facetec.sdk.cq     // Catch:{ all -> 0x0010 }
            r5.<init>(r12)     // Catch:{ all -> 0x0010 }
            r12.aJ = r5     // Catch:{ all -> 0x0010 }
            r12.registerReceiver(r5, r4)     // Catch:{ all -> 0x0010 }
        L_0x00cc:
            int r4 = com.facetec.sdk.R.id.signupContainer     // Catch:{ all -> 0x0010 }
            r12.aq = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.ftMainLayout     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            r12.ap = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.contentLayout     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4     // Catch:{ all -> 0x0010 }
            r12.ar = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.frameShadowView     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            r12.f10040w = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.outerContainer     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4     // Catch:{ all -> 0x0010 }
            r12.x = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.faceScanCameraContainer     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4     // Catch:{ all -> 0x0010 }
            r12.au = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.faceScanCameraTransitionView     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4     // Catch:{ all -> 0x0010 }
            r12.f10039v = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.faceScanCameraLayout     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4     // Catch:{ all -> 0x0010 }
            r12.at = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.signupContainer     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4     // Catch:{ all -> 0x0010 }
            r12.as = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.borderCover     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4     // Catch:{ all -> 0x0010 }
            r12.f10038u = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.brandingLogoContainer     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4     // Catch:{ all -> 0x0010 }
            r12.aw = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.brandingLogoBottom     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            android.widget.ImageView r4 = (android.widget.ImageView) r4     // Catch:{ all -> 0x0010 }
            r12.f10009L = r4     // Catch:{ all -> 0x0010 }
            int r4 = com.facetec.sdk.R.id.overlayBackgroundView     // Catch:{ all -> 0x0010 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ all -> 0x0010 }
            r12.f10008K = r4     // Catch:{ all -> 0x0010 }
            java.lang.String r4 = " "
            r12.setTitle(r4)     // Catch:{ all -> 0x0010 }
            r4 = 35
            if (r13 < r4) goto L_0x0166
            int r13 = aN     // Catch:{ all -> 0x0010 }
            int r13 = r13 + 109
            int r13 = r13 % 128
            aS = r13     // Catch:{ all -> 0x0010 }
            android.widget.RelativeLayout r13 = r12.ar     // Catch:{ all -> 0x0010 }
            com.facetec.sdk.l0 r4 = new com.facetec.sdk.l0     // Catch:{ all -> 0x0010 }
            r5 = 0
            r4.<init>(r5)     // Catch:{ all -> 0x0010 }
            androidx.core.view.ViewCompat.m0(r13, r4)     // Catch:{ all -> 0x0010 }
            int r13 = aS     // Catch:{ all -> 0x0010 }
            int r13 = r13 + 7
            int r13 = r13 % 128
            aN = r13     // Catch:{ all -> 0x0010 }
        L_0x0166:
            android.view.View r13 = r12.ap     // Catch:{ all -> 0x0010 }
            com.facetec.sdk.bf$2 r4 = new com.facetec.sdk.bf$2     // Catch:{ all -> 0x0010 }
            r4.<init>()     // Catch:{ all -> 0x0010 }
            r13.setAccessibilityDelegate(r4)     // Catch:{ all -> 0x0010 }
            r13 = 1
            com.facetec.sdk.FaceTecCustomization r4 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecCustomization r4 = com.facetec.sdk.di.e((com.facetec.sdk.FaceTecCustomization) r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecSDK.setCustomization(r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecCustomization r4 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecGuidanceCustomization r4 = r4.j     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.graphics.Typeface r4 = r4.subtextFont     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.bm.f10122a = r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecCustomization r4 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecGuidanceCustomization r4 = r4.j     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.graphics.Typeface r5 = r4.buttonFont     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.graphics.Typeface r4 = r4.headerFont     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.bm.f10125d = r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r4 = com.facetec.sdk.R.id.backgroundCover     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.widget.RelativeLayout r4 = (android.widget.RelativeLayout) r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.f10052d = r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r5 = 0
            r4.setAlpha(r5)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecCustomization r4 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecFrameCustomization r4 = r4.f9366o     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r4 = r4.backgroundColor     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r4 != 0) goto L_0x01da
            int r4 = aS     // Catch:{ all -> 0x0010 }
            int r4 = r4 + 53
            int r5 = r4 % 128
            aN = r5     // Catch:{ all -> 0x0010 }
            int r4 = r4 % 2
            if (r4 != 0) goto L_0x01ca
            android.widget.RelativeLayout r4 = r12.f10052d     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.content.res.Resources r5 = r12.getResources()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r6 = com.facetec.sdk.R.color.facetec_outline_shadow_dark     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r5 = r5.getColor(r6)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r4.setBackgroundColor(r5)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x01e7
        L_0x01be:
            r1 = move-exception
            r3 = r1
            goto L_0x0416
        L_0x01c2:
            r1 = move-exception
            r3 = r1
            goto L_0x043d
        L_0x01c6:
            r1 = move-exception
            r3 = r1
            goto L_0x0464
        L_0x01ca:
            android.widget.RelativeLayout r1 = r12.f10052d     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.content.res.Resources r2 = r12.getResources()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r3 = com.facetec.sdk.R.color.facetec_outline_shadow_dark     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r2 = r2.getColor(r3)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r1.setBackgroundColor(r2)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            throw r0     // Catch:{ all -> 0x01be }
        L_0x01da:
            android.widget.RelativeLayout r5 = r12.f10052d     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r5.setBackgroundColor(r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r4 = aN     // Catch:{ all -> 0x0010 }
            int r4 = r4 + 103
            int r4 = r4 % 128
            aS = r4     // Catch:{ all -> 0x0010 }
        L_0x01e7:
            int r4 = com.facetec.sdk.R.id.backgroundColor     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.f10053e = r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r4 = com.facetec.sdk.R.id.backgroundColor     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.view.View r4 = r12.findViewById(r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.di.a((android.view.View) r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            android.os.Handler r4 = new android.os.Handler     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r4.<init>()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.f10049a = r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.dd r4 = new com.facetec.sdk.dd     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r4.<init>(r12)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.f10018V = r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.dd r4 = r12.f10018V     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.ref.WeakReference<com.facetec.sdk.bg> r4 = r4.f10780e     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.Object r4 = r4.get()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecSessionActivity r4 = (com.facetec.sdk.FaceTecSessionActivity) r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.Object[] r9 = new java.lang.Object[r1]     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r7 = com.facetec.sdk.qj.a.e()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r11 = com.facetec.sdk.gd.AnonymousClass8.d()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r5 = com.facetec.sdk.hl.d()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r10 = com.facetec.sdk.eh.f()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r6 = -643129085(0xffffffffd9aaa103, float:-6.0034725E15)
            r8 = 643129127(0x26555f27, float:7.4028176E-16)
            java.lang.Object r4 = com.facetec.sdk.di.c(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r4 = r4.intValue()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r5 = com.facetec.sdk.di.aV()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecCustomization r6 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecOverlayCustomization r7 = r6.f9358f     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r7 = r7.brandingImage     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r7 == 0) goto L_0x023f
            goto L_0x0241
        L_0x023f:
            int r7 = com.facetec.sdk.R.drawable.facetec_your_app_logo     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
        L_0x0241:
            com.facetec.sdk.FaceTecCancelButtonCustomization r6 = r6.f9362k     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r8 = r6.customImage     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r8 == 0) goto L_0x0248
            goto L_0x024a
        L_0x0248:
            int r8 = com.facetec.sdk.R.drawable.facetec_cancel     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
        L_0x024a:
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r6 = r6.f9347c     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r9 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.DISABLED     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r6 == r9) goto L_0x0254
            if (r8 != 0) goto L_0x0254
            r6 = 1
            goto L_0x0255
        L_0x0254:
            r6 = 0
        L_0x0255:
            com.facetec.sdk.FaceTecFaceScanProcessor r9 = com.facetec.sdk.FaceTecSessionActivity.f9417b     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r9 == 0) goto L_0x025e
            if (r5 == 0) goto L_0x025d
            if (r7 != 0) goto L_0x025e
        L_0x025d:
            r6 = 1
        L_0x025e:
            if (r4 != 0) goto L_0x0261
            r6 = 1
        L_0x0261:
            if (r6 == 0) goto L_0x0265
            r4 = 0
            goto L_0x0276
        L_0x0265:
            com.facetec.sdk.FaceTecCustomization r6 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecGuidanceCustomization r9 = r6.j     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r9.retryScreenIdealImage = r4     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r9.cameraPermissionsScreenImage = r5     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecOverlayCustomization r4 = r6.f9358f     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r4.brandingImage = r7     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecCancelButtonCustomization r4 = r6.f9362k     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r4.customImage = r8     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r4 = 1
        L_0x0276:
            if (r4 != 0) goto L_0x027d
            com.facetec.sdk.FaceTecSessionStatus r4 = com.facetec.sdk.FaceTecSessionStatus.MISSING_GUIDANCE_IMAGES     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.c((com.facetec.sdk.FaceTecSessionStatus) r4, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
        L_0x027d:
            com.facetec.sdk.FaceTecSDKStatus r4 = com.facetec.sdk.bh.b((android.content.Context) r12)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.INITIALIZED     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r4 == r5) goto L_0x0350
            int r3 = aS     // Catch:{ all -> 0x0010 }
            int r3 = r3 + 79
            int r5 = r3 % 128
            aN = r5     // Catch:{ all -> 0x0010 }
            int r3 = r3 % 2
            if (r3 != 0) goto L_0x034f
            com.facetec.sdk.FaceTecSDKStatus r3 = com.facetec.sdk.FaceTecSDKStatus.NEVER_INITIALIZED     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r4 != r3) goto L_0x0297
            r3 = 0
            goto L_0x0298
        L_0x0297:
            r3 = 1
        L_0x0298:
            if (r3 == r13) goto L_0x02c0
            boolean r1 = r12.j     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r1 == 0) goto L_0x02b0
            int r1 = aS     // Catch:{ all -> 0x0010 }
            int r1 = r1 + 27
            int r1 = r1 % 128
            aN = r1     // Catch:{ all -> 0x0010 }
            com.facetec.sdk.FaceTecIDScanStatus r1 = com.facetec.sdk.FaceTecIDScanStatus.INITIALIZATION_NOT_COMPLETED     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.String r2 = r1.toString()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.c((com.facetec.sdk.FaceTecIDScanStatus) r1)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x02b9
        L_0x02b0:
            com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.INITIALIZATION_NOT_COMPLETED     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.String r2 = r1.toString()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.c((com.facetec.sdk.FaceTecSessionStatus) r1, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
        L_0x02b9:
            com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.NON_FATAL_ERROR     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.C0497q.d((android.content.Context) r12, (com.facetec.sdk.C0469c) r1, (java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            monitor-exit(r12)
            return
        L_0x02c0:
            int[] r3 = com.facetec.sdk.bf.AnonymousClass1.f10043a     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r5 = r4.ordinal()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r3 = r3[r5]     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            switch(r3) {
                case 1: goto L_0x02df;
                case 2: goto L_0x02dc;
                case 3: goto L_0x02d9;
                case 4: goto L_0x02d6;
                case 5: goto L_0x02d3;
                case 6: goto L_0x02d0;
                case 7: goto L_0x02cd;
                default: goto L_0x02cb;
            }     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
        L_0x02cb:
            r3 = r0
            goto L_0x02e1
        L_0x02cd:
            com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.DEVICE_NOT_SUPPORTED     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x02e1
        L_0x02d0:
            com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.REVERSE_PORTRAIT_NOT_ALLOWED     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x02e1
        L_0x02d3:
            com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.LANDSCAPE_MODE_NOT_ALLOWED     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x02e1
        L_0x02d6:
            com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.ENCRYPTION_KEY_INVALID     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x02e1
        L_0x02d9:
            com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.LOCKED_OUT     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x02e1
        L_0x02dc:
            com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.NON_PRODUCTION_MODE_NETWORK_REQUIRED     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x02e1
        L_0x02df:
            com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.NON_PRODUCTION_MODE_KEY_INVALID     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
        L_0x02e1:
            boolean r5 = r12.j     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r5 == 0) goto L_0x031b
            int r5 = aN     // Catch:{ all -> 0x0010 }
            int r5 = r5 + 93
            int r6 = r5 % 128
            aS = r6     // Catch:{ all -> 0x0010 }
            int r5 = r5 % 2
            if (r5 != 0) goto L_0x02f3
            r5 = 0
            goto L_0x02f4
        L_0x02f3:
            r5 = 1
        L_0x02f4:
            if (r5 == 0) goto L_0x0304
            com.facetec.sdk.FaceTecSDKStatus r1 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_LOCKED_OUT     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r5 = 71
            if (r4 != r1) goto L_0x02ff
            r1 = 71
            goto L_0x0301
        L_0x02ff:
            r1 = 24
        L_0x0301:
            if (r1 == r5) goto L_0x030b
            goto L_0x031b
        L_0x0304:
            com.facetec.sdk.FaceTecSDKStatus r5 = com.facetec.sdk.FaceTecSDKStatus.DEVICE_LOCKED_OUT     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r6 = 80
            int r6 = r6 / r1
            if (r4 != r5) goto L_0x031b
        L_0x030b:
            com.facetec.sdk.FaceTecIDScanStatus r1 = com.facetec.sdk.FaceTecIDScanStatus.LOCKED_OUT     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.c r2 = com.facetec.sdk.C0469c.NON_FATAL_ERROR     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.String r3 = r1.toString()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.C0497q.d((android.content.Context) r12, (com.facetec.sdk.C0469c) r2, (java.lang.String) r3, (java.lang.Throwable) r0)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.c((com.facetec.sdk.FaceTecIDScanStatus) r1)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            monitor-exit(r12)
            return
        L_0x031b:
            r1 = 38
            if (r3 == 0) goto L_0x0321
            r2 = 38
        L_0x0321:
            if (r2 == r1) goto L_0x0341
            com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.SEVERE_ERROR     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.String r3 = "Couldn't start session with status: "
            r2.<init>(r3)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.String r3 = r4.name()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r2.append(r3)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.String r2 = r2.toString()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.C0497q.d((android.content.Context) r12, (com.facetec.sdk.C0469c) r1, (java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.c((com.facetec.sdk.FaceTecSessionStatus) r1, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            monitor-exit(r12)
            return
        L_0x0341:
            com.facetec.sdk.c r1 = com.facetec.sdk.C0469c.NON_FATAL_ERROR     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.String r2 = r3.toString()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.C0497q.d((android.content.Context) r12, (com.facetec.sdk.C0469c) r1, (java.lang.String) r2, (java.lang.Throwable) r0)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.c((com.facetec.sdk.FaceTecSessionStatus) r3, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            monitor-exit(r12)
            return
        L_0x034f:
            throw r0     // Catch:{ all -> 0x01be }
        L_0x0350:
            com.facetec.sdk.du.a((com.facetec.sdk.bf) r12)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.ch r2 = com.facetec.sdk.ch.e((android.app.Activity) r12)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.f10051c = r2     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.k0 r2 = new com.facetec.sdk.k0     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r4 = 8
            r2.<init>(r12, r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.db.d(r2)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.n r2 = new com.facetec.sdk.n     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r2.<init>(r12)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r12.f10029l = r2     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.ch.g()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.FaceTecCustomization r2 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.f9369s     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.cp.D(r2)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.String r2 = com.facetec.sdk.bh.b()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.String r4 = com.facetec.sdk.bh.f10061b     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.cp.a(r2, r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.ch r2 = r12.f10051c     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r2.e()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r10 = com.facetec.sdk.FaceTecOverlayCustomization.d()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r5 = com.facetec.sdk.gd.AnonymousClass15.a()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r6 = com.facetec.sdk.gd.AnonymousClass15.a()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            int r9 = com.facetec.sdk.C0497q.AnonymousClass5.c()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r8 = -384542240(0xffffffffe91459e0, float:-1.120909E25)
            r7 = 384542242(0x16eba622, float:3.8071142E-25)
            com.facetec.sdk.bu.e(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.k0 r2 = new com.facetec.sdk.k0     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r4 = 9
            r2.<init>(r12, r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.db.d(r2)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.ah.f9634b = r1     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.ah.d((android.app.Activity) r12)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            boolean r1 = com.facetec.sdk.bd.f9994h     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r1 == r13) goto L_0x03bc
            int r1 = aS     // Catch:{ all -> 0x0010 }
            int r1 = r1 + 29
            int r1 = r1 % 128
            aN = r1     // Catch:{ all -> 0x0010 }
            com.facetec.sdk.ah.a((android.content.Context) r12)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x03bf
        L_0x03bc:
            com.facetec.sdk.ah.d((android.content.Context) r12)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
        L_0x03bf:
            com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_VERIFY_SESSION_START     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.k0 r2 = new com.facetec.sdk.k0     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r4 = 10
            r2.<init>(r12, r4)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.ao.e(r12, r1, r2)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.k0 r1 = new com.facetec.sdk.k0     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r2 = 11
            r1.<init>(r12, r2)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.db.e(r1)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r3 == 0) goto L_0x03e5
            android.view.View r1 = r12.ap     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.k0 r2 = new com.facetec.sdk.k0     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r3 = 12
            r2.<init>(r12, r3)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r1.post(r2)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            monitor-exit(r12)
            return
        L_0x03e5:
            r12.E()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            boolean r1 = com.facetec.sdk.bh.c()     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            if (r1 == 0) goto L_0x0414
            int r1 = aS     // Catch:{ all -> 0x0010 }
            int r1 = r1 + 21
            int r2 = r1 % 128
            aN = r2     // Catch:{ all -> 0x0010 }
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x0407
            android.view.View r1 = r12.ap     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.k0 r2 = new com.facetec.sdk.k0     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r3 = 13
            r2.<init>(r12, r3)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r1.post(r2)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            goto L_0x0414
        L_0x0407:
            android.view.View r1 = r12.ap     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            com.facetec.sdk.k0 r2 = new com.facetec.sdk.k0     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r3 = 13
            r2.<init>(r12, r3)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            r1.post(r2)     // Catch:{ am -> 0x01c6, at -> 0x01c2 }
            throw r0     // Catch:{ all -> 0x01be }
        L_0x0414:
            monitor-exit(r12)
            return
        L_0x0416:
            com.facetec.sdk.c r4 = com.facetec.sdk.C0469c.SEVERE_ERROR     // Catch:{ all -> 0x0010 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0010 }
            java.lang.String r2 = "Unknown error: "
            r1.<init>(r2)     // Catch:{ all -> 0x0010 }
            java.lang.String r2 = r3.getMessage()     // Catch:{ all -> 0x0010 }
            r1.append(r2)     // Catch:{ all -> 0x0010 }
            java.lang.String r5 = r1.toString()     // Catch:{ all -> 0x0010 }
            boolean r1 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x0010 }
            r6 = r1 ^ 1
            com.facetec.sdk.FaceTecSessionStatus r13 = com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR     // Catch:{ all -> 0x0010 }
            int r7 = r13.ordinal()     // Catch:{ all -> 0x0010 }
            r2 = r12
            com.facetec.sdk.C0497q.d(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0010 }
            r12.c((com.facetec.sdk.FaceTecSessionStatus) r13, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ all -> 0x0010 }
            monitor-exit(r12)
            return
        L_0x043d:
            com.facetec.sdk.c r4 = com.facetec.sdk.C0469c.SEVERE_ERROR     // Catch:{ all -> 0x0010 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0010 }
            java.lang.String r2 = "FTInternalException: "
            r1.<init>(r2)     // Catch:{ all -> 0x0010 }
            java.lang.String r2 = r3.getMessage()     // Catch:{ all -> 0x0010 }
            r1.append(r2)     // Catch:{ all -> 0x0010 }
            java.lang.String r5 = r1.toString()     // Catch:{ all -> 0x0010 }
            boolean r1 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x0010 }
            r6 = r1 ^ 1
            com.facetec.sdk.FaceTecSessionStatus r13 = com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR     // Catch:{ all -> 0x0010 }
            int r7 = r13.ordinal()     // Catch:{ all -> 0x0010 }
            r2 = r12
            com.facetec.sdk.C0497q.d(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0010 }
            r12.c((com.facetec.sdk.FaceTecSessionStatus) r13, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ all -> 0x0010 }
            monitor-exit(r12)
            return
        L_0x0464:
            com.facetec.sdk.c r4 = com.facetec.sdk.C0469c.CAMERA_ERROR     // Catch:{ all -> 0x0010 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0010 }
            java.lang.String r2 = "FTCameraException: "
            r1.<init>(r2)     // Catch:{ all -> 0x0010 }
            java.lang.String r2 = r3.getMessage()     // Catch:{ all -> 0x0010 }
            r1.append(r2)     // Catch:{ all -> 0x0010 }
            java.lang.String r5 = r1.toString()     // Catch:{ all -> 0x0010 }
            boolean r1 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x0010 }
            r6 = r1 ^ 1
            com.facetec.sdk.FaceTecSessionStatus r13 = com.facetec.sdk.FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE     // Catch:{ all -> 0x0010 }
            int r7 = r13.ordinal()     // Catch:{ all -> 0x0010 }
            r2 = r12
            com.facetec.sdk.C0497q.d(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0010 }
            r12.c((com.facetec.sdk.FaceTecSessionStatus) r13, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ all -> 0x0010 }
            monitor-exit(r12)
            return
        L_0x048b:
            monitor-exit(r12)     // Catch:{ all -> 0x0010 }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.onCreate(android.os.Bundle):void");
    }

    public void onDestroy() {
        super.onDestroy();
        if (!(!dm.f10840d)) {
            dm.d((bf) null);
        }
        du.b();
        du.a();
        FaceTecSDK.f9399b = FaceTecSDK.c.NORMAL;
        e eVar = this.f10004G;
        if (eVar == e.PRE_SESSION_STARTED) {
            cp.h(true);
        } else if (eVar == e.FACESCAN_SESSION_STARTED) {
            cp.b(true);
        }
        this.f10004G = e.NOT_STARTED;
        Handler handler = this.f10049a;
        if (handler != null) {
            int i6 = aN + 31;
            aS = i6 % 128;
            if (i6 % 2 == 0) {
                handler.removeCallbacksAndMessages((Object) null);
                int i9 = 26 / 0;
            } else {
                handler.removeCallbacksAndMessages((Object) null);
            }
        }
        bx bxVar = this.f10011N;
        if (bxVar != null) {
            int i10 = aN + 97;
            aS = i10 % 128;
            if (i10 % 2 == 0) {
                bxVar.a();
                int i11 = 98 / 0;
            } else {
                bxVar.a();
            }
        }
        R();
        du.h();
        Z();
        N();
        cq cqVar = this.aJ;
        if (cqVar != null) {
            int i12 = aS + 21;
            aN = i12 % 128;
            if (i12 % 2 != 0) {
                unregisterReceiver(cqVar);
                int i13 = 78 / 0;
                return;
            }
            unregisterReceiver(cqVar);
        }
    }

    public void onNewIntent(Intent intent) {
        dy dyVar;
        super.onNewIntent(intent);
        by byVar = this.f10035r;
        if (!(byVar == null || (dyVar = byVar.f10323c) == null)) {
            this.f10036s = true;
            if (dyVar.d(intent, byVar.f10322b)) {
                int i6 = aN + 55;
                aS = i6 % 128;
                if (i6 % 2 == 0) {
                    this.f10035r.d();
                    int i9 = 69 / 0;
                } else {
                    this.f10035r.d();
                }
            }
        }
        int i10 = aN + 11;
        aS = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    public void onPause() {
        aS = (aN + 35) % 128;
        super.onPause();
        C0497q.d((Context) this, C0469c.FACETEC_SESSION_ACTIVITY_ON_PAUSE, (String) null, (Throwable) null);
        if (a() == bg.d.GRANTED) {
            ac();
            if (this.ai) {
                this.an = true;
            } else if (!ah.f9633a) {
                if (isFinishing()) {
                    db.d(new C0486k0(this, 4));
                    aN = (aS + 73) % 128;
                } else if (!c()) {
                    c(false);
                }
                du.h();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        if (r7 == 0) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e3, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void onRequestPermissionsResult(int r7, java.lang.String[] r8, int[] r9) {
        /*
            r6 = this;
            monitor-enter(r6)
            int r0 = aS     // Catch:{ all -> 0x0018 }
            int r0 = r0 + 63
            int r1 = r0 % 128
            aN = r1     // Catch:{ all -> 0x0018 }
            int r0 = r0 % 2
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x001b
            super.onRequestPermissionsResult(r7, r8, r9)     // Catch:{ all -> 0x0018 }
            r6.a((boolean) r2)     // Catch:{ all -> 0x0018 }
            if (r7 != 0) goto L_0x00e2
            goto L_0x0023
        L_0x0018:
            r7 = move-exception
            goto L_0x00e4
        L_0x001b:
            super.onRequestPermissionsResult(r7, r8, r9)     // Catch:{ all -> 0x0018 }
            r6.a((boolean) r1)     // Catch:{ all -> 0x0018 }
            if (r7 != 0) goto L_0x00e2
        L_0x0023:
            android.content.SharedPreferences r7 = com.facetec.sdk.bh.j((android.content.Context) r6)     // Catch:{ all -> 0x0018 }
            android.content.SharedPreferences$Editor r7 = r7.edit()     // Catch:{ all -> 0x0018 }
            java.lang.String r8 = "cameraPermissionsShown"
            r7.putBoolean(r8, r2)     // Catch:{ all -> 0x0018 }
            r7.apply()     // Catch:{ all -> 0x0018 }
            int r7 = r9.length     // Catch:{ all -> 0x0018 }
            r8 = 0
            if (r7 != r2) goto L_0x00bf
            r7 = r9[r1]     // Catch:{ all -> 0x0018 }
            if (r7 != 0) goto L_0x00bf
            r6.X()     // Catch:{ Exception -> 0x0094 }
            int r7 = aS     // Catch:{ all -> 0x0018 }
            int r9 = r7 + 31
            int r9 = r9 % 128
            aN = r9     // Catch:{ all -> 0x0018 }
            boolean r9 = r6.j     // Catch:{ all -> 0x0018 }
            if (r9 != 0) goto L_0x008d
            int r7 = r7 + 35
            int r9 = r7 % 128
            aN = r9     // Catch:{ all -> 0x0018 }
            int r7 = r7 % 2
            if (r7 != 0) goto L_0x0081
            com.facetec.sdk.k0 r7 = new com.facetec.sdk.k0     // Catch:{ all -> 0x0018 }
            r8 = 5
            r7.<init>(r6, r8)     // Catch:{ all -> 0x0018 }
            r6.runOnUiThread(r7)     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.ah r7 = r6.am     // Catch:{ all -> 0x0018 }
            if (r7 != 0) goto L_0x0068
            java.lang.String r7 = "Request Permission Result"
            r6.d((java.lang.String) r7)     // Catch:{ all -> 0x0018 }
            monitor-exit(r6)
            return
        L_0x0068:
            r6.aK = r2     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.k0 r8 = new com.facetec.sdk.k0     // Catch:{ all -> 0x0018 }
            r9 = 6
            r8.<init>(r6, r9)     // Catch:{ all -> 0x0018 }
            r7.e((java.lang.Runnable) r8)     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.ah r7 = r6.am     // Catch:{ all -> 0x0018 }
            r7.e()     // Catch:{ all -> 0x0018 }
            int r7 = aN     // Catch:{ all -> 0x0018 }
            int r7 = r7 + 93
            int r7 = r7 % 128
            aS = r7     // Catch:{ all -> 0x0018 }
            goto L_0x008d
        L_0x0081:
            com.facetec.sdk.k0 r7 = new com.facetec.sdk.k0     // Catch:{ all -> 0x0018 }
            r9 = 5
            r7.<init>(r6, r9)     // Catch:{ all -> 0x0018 }
            r6.runOnUiThread(r7)     // Catch:{ all -> 0x0018 }
            throw r8     // Catch:{ all -> 0x008b }
        L_0x008b:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0018 }
        L_0x008d:
            com.facetec.sdk.bt r7 = r6.f10025g     // Catch:{ all -> 0x0018 }
            r7.r()     // Catch:{ all -> 0x0018 }
            monitor-exit(r6)
            return
        L_0x0094:
            r1 = move-exception
            com.facetec.sdk.c r7 = com.facetec.sdk.C0469c.SEVERE_ERROR     // Catch:{ all -> 0x0018 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0018 }
            java.lang.String r0 = "Camera Permission Request Error: "
            r9.<init>(r0)     // Catch:{ all -> 0x0018 }
            java.lang.String r0 = r1.getMessage()     // Catch:{ all -> 0x0018 }
            r9.append(r0)     // Catch:{ all -> 0x0018 }
            java.lang.String r3 = r9.toString()     // Catch:{ all -> 0x0018 }
            boolean r9 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x0018 }
            r4 = r9 ^ 1
            com.facetec.sdk.FaceTecSessionStatus r9 = com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR     // Catch:{ all -> 0x0018 }
            int r5 = r9.ordinal()     // Catch:{ all -> 0x0018 }
            r0 = r6
            r2 = r7
            com.facetec.sdk.C0497q.d(r0, r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.FaceTecSessionStatus r7 = com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR     // Catch:{ all -> 0x0018 }
            r6.c((com.facetec.sdk.FaceTecSessionStatus) r7, (com.facetec.sdk.FaceTecIDScanStatus) r8)     // Catch:{ all -> 0x0018 }
            monitor-exit(r6)
            return
        L_0x00bf:
            boolean r7 = r6.j     // Catch:{ all -> 0x0018 }
            if (r7 == r2) goto L_0x00d2
            com.facetec.sdk.c r7 = com.facetec.sdk.C0469c.NON_FATAL_ERROR     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.FaceTecSessionStatus r9 = com.facetec.sdk.FaceTecSessionStatus.CAMERA_PERMISSION_DENIED     // Catch:{ all -> 0x0018 }
            java.lang.String r0 = r9.toString()     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.C0497q.d((android.content.Context) r6, (com.facetec.sdk.C0469c) r7, (java.lang.String) r0, (java.lang.Throwable) r8)     // Catch:{ all -> 0x0018 }
            r6.c((com.facetec.sdk.FaceTecSessionStatus) r9, (com.facetec.sdk.FaceTecIDScanStatus) r8)     // Catch:{ all -> 0x0018 }
            goto L_0x00e2
        L_0x00d2:
            com.facetec.sdk.c r7 = com.facetec.sdk.C0469c.NON_FATAL_ERROR     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.FaceTecIDScanStatus r9 = com.facetec.sdk.FaceTecIDScanStatus.CAMERA_PERMISSION_DENIED     // Catch:{ all -> 0x0018 }
            java.lang.String r0 = r9.toString()     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.C0497q.d((android.content.Context) r6, (com.facetec.sdk.C0469c) r7, (java.lang.String) r0, (java.lang.Throwable) r8)     // Catch:{ all -> 0x0018 }
            r6.c((com.facetec.sdk.FaceTecIDScanStatus) r9)     // Catch:{ all -> 0x0018 }
            monitor-exit(r6)
            return
        L_0x00e2:
            monitor-exit(r6)
            return
        L_0x00e4:
            monitor-exit(r6)     // Catch:{ all -> 0x0018 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0147, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x005b, code lost:
        if (r11.ai == false) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0062, code lost:
        if (r11.ai == false) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00a5, code lost:
        if (r11.f9998A != null) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00ac, code lost:
        if (r11.f9998A != null) goto L_0x00ae;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void onResume() {
        /*
            r11 = this;
            r0 = 1
            r1 = 0
            monitor-enter(r11)
            super.onResume()     // Catch:{ all -> 0x002e }
            com.facetec.sdk.c r2 = com.facetec.sdk.C0469c.FACETEC_SESSION_ACTIVITY_ON_RESUME     // Catch:{ all -> 0x002e }
            r3 = 0
            com.facetec.sdk.C0497q.d((android.content.Context) r11, (com.facetec.sdk.C0469c) r2, (java.lang.String) r3, (java.lang.Throwable) r3)     // Catch:{ all -> 0x002e }
            com.facetec.sdk.bg$d r2 = r11.a()     // Catch:{ all -> 0x002e }
            com.facetec.sdk.bg$d r4 = com.facetec.sdk.bg.d.GRANTED     // Catch:{ all -> 0x002e }
            if (r2 == r4) goto L_0x0016
            monitor-exit(r11)
            return
        L_0x0016:
            r11.f10003F = r1     // Catch:{ all -> 0x002e }
            com.facetec.sdk.ah r2 = r11.am     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0031
            int r4 = aN     // Catch:{ all -> 0x002e }
            int r4 = r4 + 89
            int r4 = r4 % 128
            aS = r4     // Catch:{ all -> 0x002e }
            boolean r4 = r2 instanceof com.facetec.sdk.ak     // Catch:{ all -> 0x002e }
            if (r4 == 0) goto L_0x0031
            com.facetec.sdk.ak r2 = (com.facetec.sdk.ak) r2     // Catch:{ all -> 0x002e }
            r2.k()     // Catch:{ all -> 0x002e }
            goto L_0x0031
        L_0x002e:
            r0 = move-exception
            goto L_0x0173
        L_0x0031:
            com.facetec.sdk.bn r2 = r11.f9998A     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0046
            com.facetec.sdk.ah r2 = r2.b()     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0046
            com.facetec.sdk.bn r2 = r11.f9998A     // Catch:{ all -> 0x002e }
            com.facetec.sdk.ah r2 = r2.b()     // Catch:{ all -> 0x002e }
            com.facetec.sdk.ak r2 = (com.facetec.sdk.ak) r2     // Catch:{ all -> 0x002e }
            r2.k()     // Catch:{ all -> 0x002e }
        L_0x0046:
            boolean r2 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x006f
            int r2 = aN     // Catch:{ all -> 0x002e }
            int r2 = r2 + 101
            int r4 = r2 % 128
            aS = r4     // Catch:{ all -> 0x002e }
            int r2 = r2 % 2
            if (r2 != 0) goto L_0x0060
            boolean r2 = r11.ai     // Catch:{ all -> 0x002e }
            r4 = 97
            int r4 = r4 / r1
            if (r2 != 0) goto L_0x006f
            goto L_0x0064
        L_0x005e:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x002e }
        L_0x0060:
            boolean r2 = r11.ai     // Catch:{ all -> 0x002e }
            if (r2 != 0) goto L_0x006f
        L_0x0064:
            com.facetec.sdk.bn r2 = r11.f9998A     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x006f
            boolean r4 = r2.f10167m     // Catch:{ all -> 0x002e }
            if (r4 != 0) goto L_0x006f
            r2.f()     // Catch:{ all -> 0x002e }
        L_0x006f:
            boolean r2 = r11.an     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x007a
            r11.an = r1     // Catch:{ all -> 0x002e }
            r11.D()     // Catch:{ all -> 0x002e }
            monitor-exit(r11)
            return
        L_0x007a:
            boolean r2 = r11.f10016T     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x0171
            int r2 = aS     // Catch:{ all -> 0x002e }
            int r4 = r2 + 25
            int r5 = r4 % 128
            aN = r5     // Catch:{ all -> 0x002e }
            int r4 = r4 % 2
            if (r4 != 0) goto L_0x016e
            boolean r4 = r11.ao     // Catch:{ all -> 0x002e }
            if (r4 == 0) goto L_0x0090
            monitor-exit(r11)
            return
        L_0x0090:
            r11.f10016T = r1     // Catch:{ all -> 0x002e }
            boolean r4 = r11.av     // Catch:{ all -> 0x002e }
            if (r4 == 0) goto L_0x00bd
            int r2 = r2 + 117
            int r4 = r2 % 128
            aN = r4     // Catch:{ all -> 0x002e }
            int r2 = r2 % 2
            if (r2 == 0) goto L_0x00aa
            com.facetec.sdk.bn r2 = r11.f9998A     // Catch:{ all -> 0x002e }
            r4 = 34
            int r4 = r4 / r1
            if (r2 == 0) goto L_0x00bd
            goto L_0x00ae
        L_0x00a8:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x002e }
        L_0x00aa:
            com.facetec.sdk.bn r2 = r11.f9998A     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x00bd
        L_0x00ae:
            com.facetec.sdk.bn r2 = r11.f9998A     // Catch:{ all -> 0x002e }
            boolean r2 = r2.c()     // Catch:{ all -> 0x002e }
            if (r2 == 0) goto L_0x00bd
            com.facetec.sdk.bn r0 = r11.f9998A     // Catch:{ all -> 0x002e }
            r0.E()     // Catch:{ all -> 0x002e }
            monitor-exit(r11)
            return
        L_0x00bd:
            com.facetec.sdk.ch r2 = com.facetec.sdk.ch.e((android.app.Activity) r11)     // Catch:{ all -> 0x00d0 }
            r11.f10051c = r2     // Catch:{ all -> 0x00d0 }
            boolean r2 = r11.aa     // Catch:{ all -> 0x00d0 }
            if (r2 != 0) goto L_0x00d3
            r11.T()     // Catch:{ all -> 0x00d0 }
            com.facetec.sdk.ah r2 = r11.am     // Catch:{ all -> 0x00d0 }
            r2.e()     // Catch:{ all -> 0x00d0 }
            goto L_0x00d3
        L_0x00d0:
            r1 = move-exception
            r5 = r1
            goto L_0x0148
        L_0x00d3:
            boolean r2 = r11.I()     // Catch:{ all -> 0x00d0 }
            if (r2 != 0) goto L_0x0146
            boolean r2 = r11.aa     // Catch:{ all -> 0x00d0 }
            if (r2 == 0) goto L_0x00df
            monitor-exit(r11)
            return
        L_0x00df:
            boolean r2 = r11.ad     // Catch:{ all -> 0x00d0 }
            if (r2 == 0) goto L_0x00e5
            monitor-exit(r11)
            return
        L_0x00e5:
            com.facetec.sdk.bn r2 = r11.f9998A     // Catch:{ all -> 0x00d0 }
            if (r2 == 0) goto L_0x00ef
            boolean r2 = r11.aA     // Catch:{ all -> 0x00d0 }
            if (r2 == 0) goto L_0x00ef
            monitor-exit(r11)
            return
        L_0x00ef:
            boolean r2 = r11.ah     // Catch:{ all -> 0x00d0 }
            if (r2 == 0) goto L_0x00f5
            monitor-exit(r11)
            return
        L_0x00f5:
            java.lang.Object[] r8 = new java.lang.Object[r0]     // Catch:{ all -> 0x00d0 }
            r8[r1] = r11     // Catch:{ all -> 0x00d0 }
            int r9 = com.facetec.sdk.gk.AnonymousClass1.b()     // Catch:{ all -> 0x00d0 }
            java.lang.String r2 = "android.app.ActivityThread"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x00d0 }
            java.lang.String r4 = "currentApplication"
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch:{ all -> 0x00d0 }
            java.lang.reflect.Method r2 = r2.getMethod(r4, r5)     // Catch:{ all -> 0x00d0 }
            java.lang.Object r2 = r2.invoke(r3, r3)     // Catch:{ all -> 0x00d0 }
            android.content.Context r2 = (android.content.Context) r2     // Catch:{ all -> 0x00d0 }
            android.content.res.Resources r2 = r2.getResources()     // Catch:{ all -> 0x00d0 }
            android.content.res.Configuration r2 = r2.getConfiguration()     // Catch:{ all -> 0x00d0 }
            int r5 = r2.keyboard     // Catch:{ all -> 0x00d0 }
            int r7 = com.facetec.sdk.fa.AnonymousClass5.e()     // Catch:{ all -> 0x00d0 }
            java.lang.String r2 = "android.app.ActivityThread"
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x00d0 }
            java.lang.String r4 = "currentApplication"
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch:{ all -> 0x00d0 }
            java.lang.reflect.Method r1 = r2.getMethod(r4, r1)     // Catch:{ all -> 0x00d0 }
            java.lang.Object r1 = r1.invoke(r3, r3)     // Catch:{ all -> 0x00d0 }
            android.content.Context r1 = (android.content.Context) r1     // Catch:{ all -> 0x00d0 }
            android.content.res.Resources r1 = r1.getResources()     // Catch:{ all -> 0x00d0 }
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch:{ all -> 0x00d0 }
            int r4 = r1.smallestScreenWidthDp     // Catch:{ all -> 0x00d0 }
            r10 = 1614597919(0x603ccf1f, float:5.442051E19)
            r6 = -1614597918(0xffffffff9fc330e2, float:-8.266658E-20)
            e(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x00d0 }
        L_0x0146:
            monitor-exit(r11)
            return
        L_0x0148:
            com.facetec.sdk.c r6 = com.facetec.sdk.C0469c.SEVERE_ERROR     // Catch:{ all -> 0x002e }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x002e }
            java.lang.String r2 = "Unknown error: "
            r1.<init>(r2)     // Catch:{ all -> 0x002e }
            java.lang.String r2 = r5.getMessage()     // Catch:{ all -> 0x002e }
            r1.append(r2)     // Catch:{ all -> 0x002e }
            java.lang.String r7 = r1.toString()     // Catch:{ all -> 0x002e }
            boolean r1 = com.facetec.sdk.ah.f9633a     // Catch:{ all -> 0x002e }
            r8 = r1 ^ 1
            com.facetec.sdk.FaceTecSessionStatus r0 = com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR     // Catch:{ all -> 0x002e }
            int r9 = r0.ordinal()     // Catch:{ all -> 0x002e }
            r4 = r11
            com.facetec.sdk.C0497q.d(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x002e }
            r11.c((com.facetec.sdk.FaceTecSessionStatus) r0, (com.facetec.sdk.FaceTecIDScanStatus) r3)     // Catch:{ all -> 0x002e }
            goto L_0x0171
        L_0x016e:
            throw r3     // Catch:{ all -> 0x016f }
        L_0x016f:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x002e }
        L_0x0171:
            monitor-exit(r11)
            return
        L_0x0173:
            monitor-exit(r11)     // Catch:{ all -> 0x002e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.onResume():void");
    }

    public void onStart() {
        int i6 = aN + 33;
        aS = i6 % 128;
        int i9 = i6 % 2;
        super.onStart();
        if (i9 == 0) {
            throw null;
        }
    }

    public void onStop() {
        super.onStop();
        if (a() != bg.d.GRANTED) {
            int i6 = aS + 123;
            aN = i6 % 128;
            if (i6 % 2 != 0) {
                int i9 = 29 / 0;
            }
        } else if (!this.al) {
            by byVar = this.f10035r;
            if (byVar != null) {
                aS = (aN + 85) % 128;
                byVar.b();
            }
            this.f10003F = true;
            if (!ah.f9633a && !this.aa && !this.ad) {
                aS = (aN + 75) % 128;
                if (!this.ab) {
                    Object[] objArr = {this, Boolean.TRUE};
                    int b9 = gd.AnonymousClass6.b();
                    e(ox.d.c(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation, -1643045847, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().widthPixels, objArr, b9, 1643045861);
                    du.h();
                    ah ahVar = this.am;
                    if (ahVar != null) {
                        int i10 = aN + 99;
                        aS = i10 % 128;
                        if (i10 % 2 == 0) {
                            boolean z9 = ahVar instanceof ak;
                            throw null;
                        } else if (ahVar instanceof ak) {
                            return;
                        }
                    }
                    if (!this.al) {
                        R();
                        aN = (aS + 61) % 128;
                    }
                }
            }
        }
    }

    public void onWindowFocusChanged(boolean z9) {
        this.al = z9;
        C0497q.d((Context) this, C0469c.FACETEC_SESSION_ACTIVITY_ON_WINDOW_FOCUS_CHANGED, "Has Focus: ".concat(String.valueOf(z9)), (Throwable) null);
        if (a() == bg.d.GRANTED) {
            if (!z9) {
                if (!c() && !isFinishing()) {
                    c(z9);
                }
            } else if (!I()) {
                synchronized (this) {
                    try {
                        boolean z10 = this.aa;
                        if (z10 && !this.j) {
                            b(FaceTecIDScanNextStep.SELECTION_SCREEN);
                        } else if (!z10 || !this.j || this.av) {
                            if (!this.ad) {
                                if (!this.f10016T || this.f10003F || this.j || this.av) {
                                    if (this.f9998A != null && this.aA) {
                                        V();
                                    } else if (this.ah) {
                                        L();
                                    } else if (this.ae) {
                                        J();
                                    } else if (this.ag) {
                                        K();
                                    }
                                }
                            }
                            int b9 = gk.AnonymousClass1.b();
                            int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard;
                            int e9 = fa.AnonymousClass5.e();
                            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, i6, -1614597918, e9, new Object[]{this}, b9, 1614597919);
                        } else {
                            u();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final synchronized void p() {
        int i6 = aN;
        aS = (i6 + 11) % 128;
        if (this.av) {
            int i9 = i6 + 109;
            aS = i9 % 128;
            if (i9 % 2 != 0) {
                e(FaceTecIDScanStatus.SUCCESS);
            } else {
                e(FaceTecIDScanStatus.SUCCESS);
                throw null;
            }
        } else {
            d(FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY);
            aS = (aN + 7) % 128;
        }
    }

    public final synchronized void r() {
        Object[] objArr = {this, Boolean.FALSE};
        int b9 = gd.AnonymousClass6.b();
        e(ox.d.c(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation, -1643045847, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().widthPixels, objArr, b9, 1643045861);
        C0469c cVar = C0469c.NON_FATAL_ERROR;
        FaceTecIDScanStatus faceTecIDScanStatus = FaceTecIDScanStatus.LANDSCAPE_MODE_NOT_ALLOWED;
        C0497q.d((Context) this, cVar, faceTecIDScanStatus.toString(), (Throwable) null);
        if (this.av) {
            int i6 = aN;
            int i9 = i6 + 111;
            aS = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            } else if (!this.j) {
                c(this.f9999B.getStatus(), faceTecIDScanStatus);
            } else {
                aS = (i6 + 123) % 128;
                c((FaceTecSessionStatus) null, faceTecIDScanStatus);
                int i10 = aS + 43;
                aN = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 45 / 0;
                }
            }
        } else {
            c(FaceTecSessionStatus.LANDSCAPE_MODE_NOT_ALLOWED, (FaceTecIDScanStatus) null);
        }
    }

    public final void t() {
        int i6 = aN;
        int i9 = i6 + 91;
        aS = i9 % 128;
        if (i9 % 2 == 0) {
            throw null;
        } else if (this.j) {
            int i10 = i6 + 93;
            aS = i10 % 128;
            if (i10 % 2 != 0) {
                c(FaceTecIDScanStatus.CAMERA_PERMISSION_DENIED);
            } else {
                c(FaceTecIDScanStatus.CAMERA_PERMISSION_DENIED);
                throw null;
            }
        } else {
            d(FaceTecSessionStatus.CAMERA_PERMISSION_DENIED);
        }
    }

    public final void w() {
        if (!isFinishing()) {
            aN = (aS + 73) % 128;
            bn bnVar = this.f9998A;
            if (bnVar != null) {
                if (bnVar.f10163h == bn.c.FRONT) {
                    this.aL = cu.e.FRONT_SIDE;
                } else {
                    this.aL = cu.e.BACK_SIDE;
                }
                if (!isFinishing()) {
                    int i6 = aN + 61;
                    aS = i6 % 128;
                    if (i6 % 2 != 0) {
                        bn bnVar2 = this.f9998A;
                        if (bnVar2 != null) {
                            this.f10051c.b(bnVar2.f10166l);
                            getFragmentManager().beginTransaction().remove(this.f9998A).commitAllowingStateLoss();
                            this.f9998A = null;
                            aN = (aS + 77) % 128;
                        }
                    } else {
                        throw null;
                    }
                }
                this.f10027i = cu.a(true, this.aL);
                getFragmentManager().beginTransaction().add(this.aq, this.f10027i, "Results").commitAllowingStateLoss();
                if (FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
                    af();
                }
                c((d) new C0494o0(this, 0));
            }
        }
    }

    private synchronized void E() {
        int i6;
        if (!this.ak) {
            this.ak = true;
            di.b();
            di.b(this.f10008K);
            di.c((View) this.f10039v);
            float g5 = ah.g();
            FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.f10018V.f10780e.get();
            int d9 = (int) (ba.d(di.o()) * di.e());
            int d10 = hk.d();
            int e9 = qj.a.e();
            ((Integer) di.c(rg.a(), 2127029000, d10, -2127028968, new Object[0], gd.AnonymousClass9.d(), e9)).getClass();
            if (di.e() < 1.0f) {
                int i9 = dm.e().width;
                if (dm.f10840d) {
                    i6 = dm.e().height;
                    aN = (aS + 21) % 128;
                } else {
                    i6 = (int) (((double) i9) * ((double) g5));
                }
                try {
                    float e10 = di.e();
                    float f9 = (float) i9;
                    faceTecSessionActivity.f10031n = e10 * f9;
                    faceTecSessionActivity.f10028k = ((float) i6) * e10;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) faceTecSessionActivity.f10031n, (int) faceTecSessionActivity.f10028k);
                    float f10 = faceTecSessionActivity.f10031n;
                    layoutParams.setMargins(((int) (f9 - f10)) / 2, (d9 / 2) + 10, ((int) (f9 - f10)) / 2, 0);
                    faceTecSessionActivity.x.setLayoutParams(layoutParams);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(((int) faceTecSessionActivity.f10031n) + d9, ((int) faceTecSessionActivity.f10028k) + d9);
                    float f11 = faceTecSessionActivity.f10031n;
                    float f12 = (float) d9;
                    layoutParams2.setMargins(((int) (f9 - (f11 + f12))) / 2, 10, ((int) (f9 - (f11 + f12))) / 2, 0);
                    faceTecSessionActivity.f10038u.setLayoutParams(layoutParams2);
                    ((View) faceTecSessionActivity.f10040w.getParent()).setLayoutParams(layoutParams2);
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) faceTecSessionActivity.f10031n, (int) faceTecSessionActivity.f10028k);
                    layoutParams3.setMargins(0, 0, 0, 0);
                    faceTecSessionActivity.at.setLayoutParams(layoutParams3);
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) faceTecSessionActivity.f10031n, (int) faceTecSessionActivity.f10028k);
                    layoutParams4.setMargins(0, 0, 0, 0);
                    faceTecSessionActivity.as.setLayoutParams(layoutParams4);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    float d11 = ba.d(di.B()) * e10;
                    gradientDrawable.setCornerRadius(d11);
                    int e11 = dm.e(faceTecSessionActivity, FaceTecSDK.f9398a.f9366o.borderColor);
                    gradientDrawable.setStroke(d9, e11);
                    faceTecSessionActivity.x.setBackground(gradientDrawable);
                    faceTecSessionActivity.f10038u.setBackground(gradientDrawable);
                    RelativeLayout relativeLayout = faceTecSessionActivity.x;
                    ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
                    relativeLayout.setOutlineProvider(viewOutlineProvider);
                    faceTecSessionActivity.x.setClipToOutline(true);
                    if (FaceTecSDK.f9398a.f9366o.elevation > 0) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setCornerRadius(d11);
                        gradientDrawable2.setStroke(d9, e11);
                        gradientDrawable2.setColor(dm.e(faceTecSessionActivity, di.T()));
                        faceTecSessionActivity.f10040w.setBackground(gradientDrawable2);
                        faceTecSessionActivity.f10040w.setElevation(ba.d(FaceTecSDK.f9398a.f9366o.elevation));
                        faceTecSessionActivity.f10040w.setOutlineProvider(viewOutlineProvider);
                        faceTecSessionActivity.f10040w.setClipToOutline(false);
                        faceTecSessionActivity.f10040w.requestLayout();
                    }
                } catch (am e12) {
                    am amVar = e12;
                    C0469c cVar = C0469c.CAMERA_ERROR;
                    StringBuilder sb = new StringBuilder("FTCameraException: ");
                    sb.append(amVar.getMessage());
                    FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE;
                    C0497q.d(this, amVar, cVar, sb.toString(), !ah.f9633a, faceTecSessionStatus.ordinal());
                    c(faceTecSessionStatus, (FaceTecIDScanStatus) null);
                    return;
                }
            }
            FaceTecSessionActivity faceTecSessionActivity2 = (FaceTecSessionActivity) this.f10018V.f10780e.get();
            FaceTecOverlayCustomization faceTecOverlayCustomization = FaceTecSDK.f9398a.f9358f;
            int i10 = faceTecOverlayCustomization.brandingImage;
            if (i10 != 0 && faceTecOverlayCustomization.showBrandingImage) {
                aS = (aN + 115) % 128;
                faceTecSessionActivity2.f10009L.setImageDrawable(K.e.e(faceTecSessionActivity2, i10));
                faceTecSessionActivity2.f10009L.setVisibility(0);
                float f13 = faceTecSessionActivity2.f10031n;
                if (f13 > 0.0f) {
                    faceTecSessionActivity2.f10009L.setMaxWidth((int) f13);
                } else {
                    faceTecSessionActivity2.f10009L.setMaxWidth(dm.e().width);
                    aS = (aN + 5) % 128;
                }
                if ((dm.b(faceTecSessionActivity2).getConfiguration().screenLayout & 15) >= 3) {
                    faceTecSessionActivity2.aw.setWeightSum(1.0f);
                    faceTecSessionActivity2.f10009L.setMaxHeight((int) ba.d(50));
                    LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) faceTecSessionActivity2.f10009L.getLayoutParams();
                    layoutParams5.topMargin = (int) ba.d(15);
                    layoutParams5.gravity = 48;
                    faceTecSessionActivity2.f10009L.setLayoutParams(layoutParams5);
                    faceTecSessionActivity2.f10009L.requestLayout();
                    faceTecSessionActivity2.aw.requestLayout();
                }
            }
            this.f10018V.a();
            if (a() == bg.d.GRANTED) {
                X();
            }
            Q();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
        if (isFinishing() != false) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001b, code lost:
        if (isFinishing() == false) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean F() {
        /*
            r3 = this;
            int r0 = aS
            int r0 = r0 + 75
            int r1 = r0 % 128
            aN = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L_0x0017
            boolean r0 = r3.isFinishing()
            r2 = 86
            int r2 = r2 / r1
            if (r0 == 0) goto L_0x001d
            goto L_0x0025
        L_0x0017:
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto L_0x0025
        L_0x001d:
            boolean r0 = r3.hasWindowFocus()
            if (r0 != 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            return r1
        L_0x0025:
            int r0 = aN
            int r0 = r0 + 71
            int r0 = r0 % 128
            aS = r0
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.F():boolean");
    }

    /* access modifiers changed from: private */
    public void G() {
        aN = (aS + 113) % 128;
        if (bh.c()) {
            d(FaceTecSessionStatus.NON_PRODUCTION_MODE_NETWORK_REQUIRED);
            aN = (aS + 15) % 128;
        }
    }

    private void H() {
        int b9 = gk.AnonymousClass1.b();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard;
        int e9 = fa.AnonymousClass5.e();
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, i6, -1614597918, e9, new Object[]{this}, b9, 1614597919);
    }

    private synchronized boolean I() {
        int i6 = aS + 27;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        } else if (!this.f10017U && !isFinishing()) {
            return false;
        } else {
            int i9 = aS + 123;
            aN = i9 % 128;
            if (i9 % 2 == 0) {
                return true;
            }
            throw null;
        }
    }

    private void J() {
        aN = (aS + 87) % 128;
        if (F()) {
            aN = (aS + 67) % 128;
            return;
        }
        this.ae = false;
        FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
        this.f10015S = new C0465a();
        beginTransaction.setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).add(this.aq, this.f10015S, "AdditionalReview").commitAllowingStateLoss();
        d((int) CloseCodes.NORMAL_CLOSURE);
        C0497q.b(df.RESULT_ADDITIONAL_REVIEW);
    }

    /* access modifiers changed from: private */
    public void K() {
        int i6 = aS + 49;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 5 / 0;
            if (F()) {
                return;
            }
        } else if (F()) {
            return;
        }
        this.ag = false;
        this.aA = true;
        FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
        this.f10012O = new bq();
        beginTransaction.setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).add(this.aq, this.f10012O, "IDFeedback").commitAllowingStateLoss();
        d((int) CloseCodes.NORMAL_CLOSURE);
        C0497q.b(df.RESULT_ID_FEEDBACK);
        int i10 = aN + 119;
        aS = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    private void L() {
        if (F()) {
            aN = (aS + 25) % 128;
            return;
        }
        this.ah = false;
        FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
        this.f10010M = ce.e(this.aG);
        beginTransaction.setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).add(this.aq, this.f10010M, "OCRConfirmation").commitAllowingStateLoss();
        d((int) CloseCodes.NORMAL_CLOSURE);
        C0497q.b(df.RESULT_OCR);
        aN = (aS + 121) % 128;
    }

    private void M() {
        int h5 = ey.h();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboardHidden;
        int c9 = ox.d.c();
        e(gd.AnonymousClass23.d(), i6, -1387842014, c9, new Object[]{this}, h5, 1387842038);
    }

    private void N() {
        aS = (aN + 35) % 128;
        this.f10023b = null;
        this.f10025g = null;
        this.f10024f = null;
        this.f10027i = null;
        this.f10010M = null;
        this.f10015S = null;
        this.f10012O = null;
        int i6 = aS + 31;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    private synchronized void O() {
        float f9;
        aN = (aS + 29) % 128;
        if (!I()) {
            if (this.am == null) {
                aS = (aN + 47) % 128;
                d("Start FaceScan");
                return;
            }
            ImageView imageView = this.f10041y;
            if (imageView != null) {
                imageView.setEnabled(false);
                new Handler(Looper.getMainLooper()).postDelayed(new C0486k0(this, 20), 800);
            }
            this.am.e();
            if (FaceTecSDK.c()) {
                bx bxVar = this.f10011N;
                if (!bxVar.f10312d) {
                    aN = (aS + HttpStatus.HTTP_SWITCHING_PROTOCOLS) % 128;
                    bxVar.f10312d = true;
                    bxVar.f10311c = false;
                    bxVar.f10310b = false;
                    float a3 = bxVar.j.a();
                    if (bxVar.j.f10785d) {
                        f9 = 0.55f;
                    } else {
                        aS = (aN + 67) % 128;
                        f9 = 0.8f;
                    }
                    bxVar.c(a3, f9, 0);
                }
            }
            FragmentTransaction beginTransaction = getFragmentManager().beginTransaction();
            if (this.f10025g == null) {
                if (this.f10024f == null) {
                    beginTransaction.setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).replace(this.aq, this.f10023b, "FaceScan").commitAllowingStateLoss();
                    du.b(this);
                }
            }
            beginTransaction.replace(this.aq, this.f10023b, "FaceScan").commitAllowingStateLoss();
            this.f10025g = null;
            this.f10024f = null;
            aS = (aN + 119) % 128;
            du.b(this);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x02f5  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x036e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void P() {
        /*
            r28 = this;
            r0 = 46015(0xb3bf, float:6.4481E-41)
            r1 = 3
            r2 = 2
            r3 = 0
            r4 = 1
            int r5 = aN
            int r5 = r5 + 5
            int r6 = r5 % 128
            aS = r6
            int r5 = r5 % r2
            r6 = 0
            r8 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.String r9 = ""
            r10 = 0
            if (r5 != 0) goto L_0x0059
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r8)
            if (r0 != 0) goto L_0x0053
            int r0 = android.text.TextUtils.getTrimmedLength(r9)
            int r11 = r0 + 23
            long r8 = android.os.SystemClock.elapsedRealtimeNanos()
            r0 = 46013(0xb3bd, float:6.4478E-41)
            r14 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r15 = 0
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            int r2 = r2 + r0
            char r12 = (char) r2
            int r0 = android.graphics.Color.red(r3)
            int r13 = r0 + 901
            byte r0 = (byte) r1
            int r1 = r0 + -3
            byte r1 = (byte) r1
            int r2 = r1 + -1
            byte r2 = (byte) r2
            java.lang.Object[] r4 = new java.lang.Object[r4]
            aW(r0, r1, r2, r4)
            r0 = r4[r3]
            r16 = r0
            java.lang.String r16 = (java.lang.String) r16
            r17 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)
        L_0x0053:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r0.getLong(r10)
            throw r10
        L_0x0059:
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r8)
            r11 = 48
            if (r5 != 0) goto L_0x0095
            int r5 = android.text.TextUtils.indexOf(r9, r11)
            int r12 = r5 + 24
            r5 = 46014(0xb3be, float:6.448E-41)
            int r13 = android.view.View.resolveSizeAndState(r3, r3, r3)
            int r5 = r5 - r13
            char r13 = (char) r5
            int r5 = android.os.Process.myTid()
            int r5 = r5 >> 22
            int r14 = 901 - r5
            byte r5 = (byte) r1
            int r15 = r5 + -3
            byte r15 = (byte) r15
            int r6 = r15 + -1
            byte r6 = (byte) r6
            java.lang.Object[] r7 = new java.lang.Object[r4]
            aW(r5, r15, r6, r7)
            r5 = r7[r3]
            r17 = r5
            java.lang.String r17 = (java.lang.String) r17
            r18 = 0
            r15 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r16 = 0
            java.lang.Object r5 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)
        L_0x0095:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            long r5 = r5.getLong(r10)
            r12 = -1
            r7 = 1708790370(0x65da1262, float:1.28726875E23)
            java.lang.String r14 = ""
            java.lang.String r15 = ""
            r8 = 4
            r17 = 9
            int r18 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1))
            if (r18 == 0) goto L_0x0190
            r12 = 1939(0x793, double:9.58E-321)
            long r5 = r5 + r12
            int r12 = android.view.View.MeasureSpec.getMode(r3)
            int r12 = r12 + 127
            java.lang.Object[] r13 = new java.lang.Object[r4]
            aX(r10, r10, r12, r15, r13)
            r12 = r13[r3]
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Class r12 = java.lang.Class.forName(r12)
            int r13 = android.text.TextUtils.lastIndexOf(r9, r11, r3, r3)
            int r13 = 126 - r13
            java.lang.Object[] r11 = new java.lang.Object[r4]
            aX(r10, r10, r13, r14, r11)
            r11 = r11[r3]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Class[] r13 = new java.lang.Class[r3]
            java.lang.reflect.Method r11 = r12.getDeclaredMethod(r11, r13)
            java.lang.Object[] r12 = new java.lang.Object[r3]
            java.lang.Object r11 = r11.invoke(r10, r12)
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            int r13 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r13 < 0) goto L_0x0190
            int r5 = aN
            int r5 = r5 + 9
            int r5 = r5 % 128
            aS = r5
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r7)
            if (r5 != 0) goto L_0x0129
            int r5 = android.view.ViewConfiguration.getScrollBarSize()
            int r5 = r5 >> 8
            int r18 = r5 + 23
            int r5 = android.view.MotionEvent.axisFromString(r9)
            int r5 = r5 + r0
            char r0 = (char) r5
            int r5 = android.view.View.MeasureSpec.getMode(r3)
            int r5 = 901 - r5
            byte r6 = (byte) r2
            int r7 = r6 + -2
            byte r7 = (byte) r7
            int r9 = r7 + -1
            byte r9 = (byte) r9
            java.lang.Object[] r11 = new java.lang.Object[r4]
            aW(r6, r7, r9, r11)
            r6 = r11[r3]
            r23 = r6
            java.lang.String r23 = (java.lang.String) r23
            r24 = 0
            r21 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r22 = 0
            r19 = r0
            r20 = r5
            java.lang.Object r5 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)
        L_0x0129:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            java.lang.Object r0 = r5.get(r10)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.Object[] r5 = new java.lang.Object[r8]
            int[] r6 = new int[r4]
            r5[r4] = r6
            int[] r6 = new int[r4]
            r5[r2] = r6
            int[] r7 = new int[r4]
            r5[r1] = r7
            r9 = r0[r1]
            int[] r9 = (int[]) r9
            r9 = r9[r3]
            r11 = r0[r2]
            int[] r11 = (int[]) r11
            r11 = r11[r3]
            r0 = r0[r3]
            java.lang.String[] r0 = (java.lang.String[]) r0
            int[] r7 = (int[]) r7
            r7[r3] = r9
            int[] r6 = (int[]) r6
            r6[r3] = r11
            r5[r3] = r0
            int r0 = java.lang.System.identityHashCode(r28)
            int r0 = ~r0
            r6 = -489580887(0xffffffffe2d196a9, float:-1.9331129E21)
            r6 = r6 | r0
            int r6 = ~r6
            r7 = 287459584(0x11224900, float:1.2802042E-28)
            r6 = r6 | r7
            int r6 = r6 * -241
            r7 = -1944474522(0xffffffff8c19ac66, float:-1.183857E-31)
            int r6 = r6 + r7
            r7 = -202121303(0xfffffffff3f3dfa9, float:-3.8643326E31)
            r0 = r0 | r7
            int r0 = ~r0
            r7 = -523205087(0xffffffffe0d08621, float:-1.2020587E20)
            r0 = r0 | r7
            r7 = 241(0xf1, float:3.38E-43)
            r9 = -445850041(0xffffffffe56cde47, float:-6.9911174E22)
            int r0 = android.support.v4.media.session.h.k(r0, r7, r6, r9)
            int r6 = r0 << 13
            r0 = r0 ^ r6
            int r6 = r0 >>> 17
            r0 = r0 ^ r6
            int r6 = r0 << 5
            r0 = r0 ^ r6
            r6 = r5[r4]
            int[] r6 = (int[]) r6
            r6[r3] = r0
            goto L_0x02e7
        L_0x0190:
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r5 = r5 >> 16
            int r5 = r5 + 127
            java.lang.Object[] r6 = new java.lang.Object[r4]
            java.lang.String r11 = ""
            aX(r10, r10, r5, r11, r6)
            r5 = r6[r3]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Class r5 = java.lang.Class.forName(r5)
            int r6 = android.text.TextUtils.getTrimmedLength(r9)
            int r6 = 127 - r6
            java.lang.Object[] r11 = new java.lang.Object[r4]
            java.lang.String r12 = ""
            aX(r10, r10, r6, r12, r11)
            r6 = r11[r3]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Class[] r11 = new java.lang.Class[r4]
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            r11[r3] = r12
            java.lang.reflect.Method r5 = r5.getMethod(r6, r11)
            java.lang.Object[] r6 = new java.lang.Object[r4]
            r6[r3] = r28
            java.lang.Object r5 = r5.invoke(r10, r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r6 = -995461662(0xffffffffc4aa75e2, float:-1363.6838)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x020f }
            java.lang.Object[] r11 = new java.lang.Object[r4]     // Catch:{ all -> 0x020f }
            r11[r3] = r6     // Catch:{ all -> 0x020f }
            r6 = -1014050091(0xffffffffc38ed2d5, float:-285.64713)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x020f }
            if (r6 != 0) goto L_0x0212
            int r6 = android.view.View.resolveSizeAndState(r3, r3, r3)     // Catch:{ all -> 0x020f }
            int r21 = r6 + 22
            int r6 = android.text.TextUtils.getOffsetAfter(r9, r3)     // Catch:{ all -> 0x020f }
            char r6 = (char) r6     // Catch:{ all -> 0x020f }
            int r12 = android.os.Process.myTid()     // Catch:{ all -> 0x020f }
            int r12 = r12 >> 22
            int r12 = r12 + 879
            java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ all -> 0x020f }
            java.lang.Class r22 = java.lang.Integer.TYPE     // Catch:{ all -> 0x020f }
            r13[r3] = r22     // Catch:{ all -> 0x020f }
            r24 = 320182011(0x131596fb, float:1.8880883E-27)
            r25 = 0
            r26 = 0
            r22 = r6
            r23 = r12
            r27 = r13
            java.lang.Object r6 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)     // Catch:{ all -> 0x020f }
            goto L_0x0212
        L_0x020f:
            r0 = move-exception
            goto L_0x046c
        L_0x0212:
            java.lang.reflect.Constructor r6 = (java.lang.reflect.Constructor) r6     // Catch:{ all -> 0x020f }
            java.lang.Object r6 = r6.newInstance(r11)     // Catch:{ all -> 0x020f }
            java.lang.Object[] r5 = com.facetec.sdk.fa.e$7a2981e8(r5, r6)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r7)
            if (r6 != 0) goto L_0x025e
            double r6 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r3)
            r11 = 0
            r24 = -1254009268(0xffffffffb541564c, float:-7.202368E-7)
            r25 = 0
            int r13 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            int r21 = r13 + 23
            r6 = 45966(0xb38e, float:6.4412E-41)
            r7 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r7)
            int r7 = r7 + r6
            char r6 = (char) r7
            int r7 = android.view.MotionEvent.axisFromString(r9)
            int r7 = r7 + 902
            byte r9 = (byte) r2
            int r11 = r9 + -2
            byte r11 = (byte) r11
            int r12 = r11 + -1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r4]
            aW(r9, r11, r12, r13)
            r9 = r13[r3]
            r26 = r9
            java.lang.String r26 = (java.lang.String) r26
            r27 = 0
            r22 = r6
            r23 = r7
            java.lang.Object r6 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
        L_0x025e:
            java.lang.reflect.Field r6 = (java.lang.reflect.Field) r6
            r6.set(r10, r5)
            int r6 = android.graphics.Color.red(r3)     // Catch:{ Exception -> 0x0466 }
            int r6 = r6 + 127
            java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x0466 }
            aX(r10, r10, r6, r15, r7)     // Catch:{ Exception -> 0x0466 }
            r6 = r7[r3]     // Catch:{ Exception -> 0x0466 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x0466 }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ Exception -> 0x0466 }
            float r7 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ Exception -> 0x0466 }
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r7 = 128 - r7
            java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x0466 }
            aX(r10, r10, r7, r14, r9)     // Catch:{ Exception -> 0x0466 }
            r7 = r9[r3]     // Catch:{ Exception -> 0x0466 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x0466 }
            java.lang.Class[] r9 = new java.lang.Class[r3]     // Catch:{ Exception -> 0x0466 }
            java.lang.reflect.Method r6 = r6.getDeclaredMethod(r7, r9)     // Catch:{ Exception -> 0x0466 }
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x0466 }
            java.lang.Object r6 = r6.invoke(r10, r7)     // Catch:{ Exception -> 0x0466 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ Exception -> 0x0466 }
            long r6 = r6.longValue()     // Catch:{ Exception -> 0x0466 }
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r7 = 1709713891(0x65e829e3, float:1.3704521E23)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)
            if (r7 != 0) goto L_0x02e2
            int r7 = android.os.Process.myPid()
            int r7 = r7 >> 22
            int r21 = 23 - r7
            long r11 = android.os.Process.getElapsedCpuTime()
            r24 = -1250726451(0xffffffffb5736dcd, float:-9.0684335E-7)
            r25 = 0
            r13 = 0
            int r7 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r0 = r0 - r7
            char r0 = (char) r0
            int r7 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r7 = r7 >> 16
            int r7 = r7 + 901
            byte r9 = (byte) r1
            int r11 = r9 + -3
            byte r11 = (byte) r11
            int r12 = r11 + -1
            byte r12 = (byte) r12
            java.lang.Object[] r13 = new java.lang.Object[r4]
            aW(r9, r11, r12, r13)
            r9 = r13[r3]
            r26 = r9
            java.lang.String r26 = (java.lang.String) r26
            r27 = 0
            r22 = r0
            r23 = r7
            java.lang.Object r7 = com.facetec.sdk.jf.c(r21, r22, r23, r24, r25, r26, r27)
        L_0x02e2:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r7.set(r10, r6)
        L_0x02e7:
            r0 = r5[r2]
            int[] r0 = (int[]) r0
            r0 = r0[r3]
            r6 = r5[r1]
            int[] r6 = (int[]) r6
            r6 = r6[r3]
            if (r6 != r0) goto L_0x036e
            java.lang.Object[] r0 = new java.lang.Object[r8]
            int[] r6 = new int[r4]
            r0[r4] = r6
            int[] r6 = new int[r4]
            r0[r2] = r6
            int[] r7 = new int[r4]
            r0[r1] = r7
            r8 = r5[r4]
            int[] r8 = (int[]) r8
            r8 = r8[r3]
            r1 = r5[r1]
            int[] r1 = (int[]) r1
            r1 = r1[r3]
            r2 = r5[r2]
            int[] r2 = (int[]) r2
            r2 = r2[r3]
            r5 = r5[r3]
            java.lang.String[] r5 = (java.lang.String[]) r5
            int[] r7 = (int[]) r7
            r7[r3] = r1
            int[] r6 = (int[]) r6
            r6[r3] = r2
            r0[r3] = r5
            int r1 = java.lang.System.identityHashCode(r28)
            int r2 = ~r1
            r5 = -934025472(0xffffffffc853e700, float:-216988.0)
            r6 = r5 | r2
            int r6 = ~r6
            r7 = 680190087(0x288ae087, float:1.5418451E-14)
            r9 = r7 | r2
            int r9 = ~r9
            r6 = r6 | r9
            int r6 = r6 * -867
            r9 = 1285780348(0x4ca3737c, float:8.5695456E7)
            int r6 = r6 + r9
            r5 = r5 | r1
            int r5 = ~r5
            r9 = 388241528(0x17241878, float:5.302214E-25)
            r5 = r5 | r9
            r7 = r7 | r1
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * -1734
            int r5 = r5 + r6
            r6 = -388241529(0xffffffffe8dbe787, float:-8.3077535E24)
            r2 = r2 | r6
            int r2 = ~r2
            r6 = -545783944(0xffffffffdf77ff78, float:-1.7870134E19)
            r6 = r6 | r1
            int r6 = ~r6
            r2 = r2 | r6
            r6 = 1068431615(0x3faef8ff, float:1.3669738)
            r1 = r1 | r6
            int r1 = ~r1
            r1 = r1 | r2
            r2 = 867(0x363, float:1.215E-42)
            int r1 = android.support.v4.media.session.h.k(r1, r2, r5, r8)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r0 = r0[r4]
            int[] r0 = (int[]) r0
            r0[r3] = r1
            return
        L_0x036e:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r9 = r5[r3]
            java.lang.String[] r9 = (java.lang.String[]) r9
            if (r9 == 0) goto L_0x038c
            int r11 = aS
            int r11 = r11 + 25
            int r11 = r11 % 128
            aN = r11
            r11 = 0
        L_0x0382:
            int r12 = r9.length
            if (r11 >= r12) goto L_0x038c
            r12 = r9[r11]
            r7.add(r12)
            int r11 = r11 + r4
            goto L_0x0382
        L_0x038c:
            r0 = r0 ^ r6
            long r6 = (long) r0
            r11 = 5051229934958149632(0x461992dd00000000, double:5.065390117241649E29)
            long r6 = r6 ^ r11
            int r0 = aS
            int r0 = r0 + 89
            int r0 = r0 % 128
            aN = r0
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch:{ all -> 0x045d }
            r11 = 1176081119(0x461992df, double:5.810612776E-315)
            java.lang.Long r9 = java.lang.Long.valueOf(r11)     // Catch:{ all -> 0x045d }
            r0[r4] = r9     // Catch:{ all -> 0x045d }
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x045d }
            r0[r3] = r6     // Catch:{ all -> 0x045d }
            int r6 = $$e     // Catch:{ all -> 0x045d }
            r6 = r6 & r1
            byte r6 = (byte) r6     // Catch:{ all -> 0x045d }
            byte r7 = (byte) r6     // Catch:{ all -> 0x045d }
            byte[] r9 = $$d     // Catch:{ all -> 0x045d }
            byte r11 = r9[r17]     // Catch:{ all -> 0x045d }
            byte r11 = (byte) r11     // Catch:{ all -> 0x045d }
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x045d }
            aZ(r6, r7, r11, r12)     // Catch:{ all -> 0x045d }
            r6 = r12[r3]     // Catch:{ all -> 0x045d }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x045d }
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x045d }
            byte r7 = r9[r17]     // Catch:{ all -> 0x045d }
            byte r7 = (byte) r7     // Catch:{ all -> 0x045d }
            byte r9 = (byte) r7     // Catch:{ all -> 0x045d }
            int r11 = r9 + 1
            byte r11 = (byte) r11     // Catch:{ all -> 0x045d }
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch:{ all -> 0x045d }
            aZ(r7, r9, r11, r12)     // Catch:{ all -> 0x045d }
            r7 = r12[r3]     // Catch:{ all -> 0x045d }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x045d }
            java.lang.Class[] r9 = new java.lang.Class[r2]     // Catch:{ all -> 0x045d }
            java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ all -> 0x045d }
            r9[r3] = r11     // Catch:{ all -> 0x045d }
            r9[r4] = r11     // Catch:{ all -> 0x045d }
            java.lang.reflect.Method r6 = r6.getMethod(r7, r9)     // Catch:{ all -> 0x045d }
            r6.invoke(r10, r0)     // Catch:{ all -> 0x045d }
            java.lang.Object[] r0 = new java.lang.Object[r8]
            int[] r6 = new int[r4]
            r0[r4] = r6
            int[] r6 = new int[r4]
            r0[r2] = r6
            int[] r7 = new int[r4]
            r0[r1] = r7
            r8 = r5[r4]
            int[] r8 = (int[]) r8
            r8 = r8[r3]
            r1 = r5[r1]
            int[] r1 = (int[]) r1
            r1 = r1[r3]
            r2 = r5[r2]
            int[] r2 = (int[]) r2
            r2 = r2[r3]
            r5 = r5[r3]
            java.lang.String[] r5 = (java.lang.String[]) r5
            int[] r7 = (int[]) r7
            r7[r3] = r1
            int[] r6 = (int[]) r6
            r6[r3] = r2
            r0[r3] = r5
            java.lang.String r1 = "android.app.ActivityThread"
            java.lang.Class r1 = java.lang.Class.forName(r1)
            java.lang.String r2 = "currentApplication"
            java.lang.Class[] r5 = new java.lang.Class[r3]
            java.lang.reflect.Method r1 = r1.getMethod(r2, r5)
            java.lang.Object r1 = r1.invoke(r10, r10)
            android.content.Context r1 = (android.content.Context) r1
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.mcc
            r2 = 220931978(0xd2b278a, float:5.2741037E-31)
            r2 = r2 | r1
            int r2 = ~r2
            r5 = 474767362(0x1c4c6002, float:6.7622025E-22)
            r2 = r2 | r5
            int r2 = r2 * -366
            r5 = 1354020983(0x50b4b877, float:2.42559037E10)
            int r2 = r2 + r5
            r5 = 493840266(0x1d6f678a, float:3.1684915E-21)
            r1 = r1 | r5
            int r1 = ~r1
            r5 = 201859074(0xc082002, float:1.0486691E-31)
            r1 = r1 | r5
            r5 = 366(0x16e, float:5.13E-43)
            int r1 = android.support.v4.media.session.h.k(r1, r5, r2, r8)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r0 = r0[r4]
            int[] r0 = (int[]) r0
            r0[r3] = r1
            return
        L_0x045d:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0465
            throw r1
        L_0x0465:
            throw r0
        L_0x0466:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x046c:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x0473
            throw r1
        L_0x0473:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.P():void");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:31|32|33|34|(5:36|37|38|39|40)|41|42) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004b, code lost:
        if (r7.j == false) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0052, code lost:
        if (r7.j == false) goto L_0x0054;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x0086 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void Q() {
        /*
            r7 = this;
            monitor-enter(r7)
            com.facetec.sdk.bg$d r0 = r7.a()     // Catch:{ all -> 0x002e }
            com.facetec.sdk.cp.d()     // Catch:{ all -> 0x002e }
            com.facetec.sdk.bx r1 = r7.f10011N     // Catch:{ all -> 0x002e }
            float r2 = r1.e()     // Catch:{ all -> 0x002e }
            r1.f10313e = r2     // Catch:{ all -> 0x002e }
            r3 = 1060320052(0x3f333334, float:0.70000005)
            r4 = 1
            r5 = 0
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0036
            int r3 = aS     // Catch:{ all -> 0x002e }
            int r3 = r3 + 7
            int r6 = r3 % 128
            aN = r6     // Catch:{ all -> 0x002e }
            int r3 = r3 % 2
            r6 = 1058642330(0x3f19999a, float:0.6)
            if (r3 == 0) goto L_0x0031
            r1.f10311c = r5     // Catch:{ all -> 0x002e }
            r1.c(r2, r6, r4)     // Catch:{ all -> 0x002e }
            goto L_0x0036
        L_0x002e:
            r0 = move-exception
            goto L_0x00b7
        L_0x0031:
            r1.f10311c = r4     // Catch:{ all -> 0x002e }
            r1.c(r2, r6, r5)     // Catch:{ all -> 0x002e }
        L_0x0036:
            com.facetec.sdk.bg$d r1 = com.facetec.sdk.bg.d.GRANTED     // Catch:{ all -> 0x002e }
            if (r0 != r1) goto L_0x0090
            int r1 = aS     // Catch:{ all -> 0x002e }
            int r2 = r1 + 67
            int r3 = r2 % 128
            aN = r3     // Catch:{ all -> 0x002e }
            int r2 = r2 % 2
            if (r2 == 0) goto L_0x0050
            boolean r2 = r7.j     // Catch:{ all -> 0x002e }
            r3 = 42
            int r3 = r3 / r5
            if (r2 != 0) goto L_0x0090
            goto L_0x0054
        L_0x004e:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x002e }
        L_0x0050:
            boolean r2 = r7.j     // Catch:{ all -> 0x002e }
            if (r2 != 0) goto L_0x0090
        L_0x0054:
            int r1 = r1 + 81
            int r2 = r1 % 128
            aN = r2     // Catch:{ all -> 0x002e }
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x008c
            com.facetec.sdk.ah r1 = r7.am     // Catch:{ all -> 0x002e }
            if (r1 != 0) goto L_0x0069
            java.lang.String r0 = "Begin Verification"
            r7.d((java.lang.String) r0)     // Catch:{ all -> 0x002e }
            monitor-exit(r7)
            return
        L_0x0069:
            r7.aK = r4     // Catch:{ all -> 0x002e }
            boolean r1 = r7.aj     // Catch:{ Exception -> 0x0086 }
            if (r1 == 0) goto L_0x0086
            int r2 = r2 + 11
            int r2 = r2 % 128
            aS = r2     // Catch:{ all -> 0x002e }
            android.widget.RelativeLayout r1 = r7.au     // Catch:{ Exception -> 0x0086 }
            r1.setVisibility(r5)     // Catch:{ Exception -> 0x0086 }
            com.facetec.sdk.ah r1 = r7.am     // Catch:{ Exception -> 0x0086 }
            com.facetec.sdk.s0 r2 = new com.facetec.sdk.s0     // Catch:{ Exception -> 0x0086 }
            r3 = 11
            r2.<init>(r7, r3)     // Catch:{ Exception -> 0x0086 }
            r1.e((java.lang.Runnable) r2)     // Catch:{ Exception -> 0x0086 }
        L_0x0086:
            com.facetec.sdk.ah r1 = r7.am     // Catch:{ all -> 0x002e }
            r1.e()     // Catch:{ all -> 0x002e }
            goto L_0x0090
        L_0x008c:
            r0 = 0
            throw r0     // Catch:{ all -> 0x008e }
        L_0x008e:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x002e }
        L_0x0090:
            boolean r1 = com.facetec.sdk.bh.c()     // Catch:{ all -> 0x002e }
            com.facetec.sdk.C0497q.f12655d = r1     // Catch:{ all -> 0x002e }
            com.facetec.sdk.C0497q.f12656e = r5     // Catch:{ all -> 0x002e }
            boolean r1 = r7.j     // Catch:{ all -> 0x002e }
            com.facetec.sdk.bt r0 = com.facetec.sdk.bt.c(r0, r1)     // Catch:{ all -> 0x002e }
            r7.f10025g = r0     // Catch:{ all -> 0x002e }
            android.app.FragmentManager r0 = r7.getFragmentManager()     // Catch:{ all -> 0x002e }
            android.app.FragmentTransaction r0 = r0.beginTransaction()     // Catch:{ all -> 0x002e }
            int r1 = r7.aq     // Catch:{ all -> 0x002e }
            com.facetec.sdk.bt r2 = r7.f10025g     // Catch:{ all -> 0x002e }
            java.lang.String r3 = "PreEnroll"
            android.app.FragmentTransaction r0 = r0.replace(r1, r2, r3)     // Catch:{ all -> 0x002e }
            r0.commitAllowingStateLoss()     // Catch:{ all -> 0x002e }
            monitor-exit(r7)
            return
        L_0x00b7:
            monitor-exit(r7)     // Catch:{ all -> 0x002e }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.Q():void");
    }

    private void R() {
        ah ahVar;
        synchronized (this.aI) {
            ahVar = this.am;
            this.am = null;
        }
        if (ahVar != null) {
            C0497q.d((Context) this, C0469c.SESSION_CAMERA_CLEANUP_CALLED, (String) null, (Throwable) null);
            ahVar.d();
        }
    }

    /* access modifiers changed from: private */
    public void S() {
        int c9 = au.AnonymousClass3.c();
        int e9 = by.AnonymousClass5.e();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().densityDpi;
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard, e9, -1110421543, i6, new Object[]{this}, c9, 1110421555);
    }

    private synchronized void T() {
        boolean z9;
        try {
            aS = (aN + 31) % 128;
            this.f10023b = ay.d();
            if (this.am == null) {
                int i6 = aS + 79;
                aN = i6 % 128;
                if (i6 % 2 != 0) {
                    this.am = ah.b(this.au, this, true, false);
                    C0497q.d((Context) this, C0469c.FACESCAN_CAMERA_CREATED, (String) null, (Throwable) null);
                    z9 = this.am instanceof ae;
                } else {
                    this.am = ah.b(this.au, this, false, false);
                    C0497q.d((Context) this, C0469c.FACESCAN_CAMERA_CREATED, (String) null, (Throwable) null);
                    z9 = this.am instanceof ae;
                }
                this.aj = z9;
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    private void U() {
        View view;
        int i6 = (aS + 41) % 128;
        aN = i6;
        ah ahVar = this.am;
        if (ahVar != null) {
            aS = (i6 + 19) % 128;
            view = ahVar.a();
            aS = (aN + 87) % 128;
        } else {
            view = null;
        }
        di.c(rg.a(), 824739903, eh.f(), -824739860, new Object[]{this.f10039v}, hl.d(), ga.a());
        this.f10039v.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new D(this, view, 5)).start();
        R();
    }

    private void V() {
        this.aA = true;
        if (this.f9998A != null) {
            aN = (aS + 77) % 128;
            if (!F()) {
                a(this.aB, this.ay);
                return;
            }
        }
        aN = (aS + 109) % 128;
    }

    private void W() {
        boolean z9;
        int i6 = aN + 7;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            cp.Q(du.d());
            z9 = false;
        } else {
            cp.Q(du.d());
            z9 = true;
        }
        ay.f9878d = z9;
        C0497q.d((Context) this, C0469c.PRE_SESSION_PHASE_2_START, (String) null, (Throwable) null);
    }

    private synchronized void X() {
        try {
            if (FaceTecSessionActivity.f9417b != null) {
                int i6 = aN + 47;
                aS = i6 % 128;
                if (i6 % 2 == 0) {
                    T();
                    int i9 = 17 / 0;
                    return;
                }
                T();
                return;
            }
            boolean z9 = this.j;
            if (!z9) {
                C0497q.d((Context) this, C0469c.UNEXPECTED_EARLY_EXIT_FACESCAN, "Error when setting up primary fragment", (Throwable) null);
                c(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR, FaceTecIDScanStatus.UNSUCCESS);
                return;
            }
            int i10 = aN + 25;
            aS = i10 % 128;
            this.f9998A = i10 % 2 == 0 ? bn.b(true, z9) : bn.b(false, z9);
            aS = (aN + 49) % 128;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    private void Y() {
        int a3 = pe.c.a();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().densityDpi;
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenHeightDp;
        e(qc.c.a(), i6, 652398764, i9, new Object[]{this}, a3, -652398764);
    }

    private void Z() {
        aS = (aN + 103) % 128;
        Timer timer = this.aF;
        if (timer != null) {
            timer.cancel();
            this.aF = null;
        }
        TimerTask timerTask = this.aE;
        if (timerTask != null) {
            int i6 = aS + 109;
            aN = i6 % 128;
            if (i6 % 2 != 0) {
                timerTask.cancel();
                this.aE = null;
                int i9 = 11 / 0;
                return;
            }
            timerTask.cancel();
            this.aE = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(String str) {
        int i6 = aS + 21;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 86 / 0;
            if (this.f10027i == null) {
                return;
            }
        } else if (this.f10027i == null) {
            return;
        }
        this.f10027i.e(str);
        aN = (aS + 49) % 128;
    }

    private static /* synthetic */ Object q(Object[] objArr) {
        bf bfVar = objArr[0];
        int i6 = aN + 39;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            bfVar.f10007J = null;
            bfVar.f10023b = ay.d();
            bfVar.f10020X = true;
        } else {
            bfVar.f10007J = null;
            bfVar.f10023b = ay.d();
            bfVar.f10020X = false;
        }
        bfVar.W();
        bfVar.O();
        int i9 = aN + 123;
        aS = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 81 / 0;
        }
        return null;
    }

    public final void A() {
        int e9 = by.AnonymousClass5.e();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().navigationHidden;
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp;
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenHeightDp, i6, -1814608935, i9, new Object[]{this}, e9, 1814608953);
    }

    public final void B() {
        aS = (aN + 53) % 128;
        a(C0497q.e.USER_WAS_SUCCESSFUL, false);
        if (bd.f9987a) {
            d((FaceTecIDScanNextStep) null, false, false);
        } else if (this.f10015S != null || this.f10027i == null) {
            e(this.az.getStatus());
        } else {
            a((Runnable) new C0486k0(this, 16));
            aS = (aN + 51) % 128;
        }
    }

    public final void C() {
        aN = (aS + 17) % 128;
        C0497q.d((Context) this, C0469c.DEVELOPER_USED_ID_SCAN_CALLBACK, "cancel", (Throwable) null);
        e(this.az.getStatus());
        int i6 = aN + 19;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 79 / 0;
        }
    }

    public final void D() {
        ac();
        this.aD = new dk(new C0486k0(this, 15));
        Timer timer = new Timer();
        this.aC = timer;
        timer.scheduleAtFixedRate(this.aD, 250, 500);
        aN = (aS + 23) % 128;
    }

    public final void u() {
        aS = (aN + 39) % 128;
        e(this.f10000C, true);
        this.aa = true;
        aS = (aN + 87) % 128;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0062, code lost:
        if (r14.f10049a != null) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x00b4, code lost:
        if (r14.f10049a != null) goto L_0x00b6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v() {
        /*
            r14 = this;
            r0 = 1
            r1 = 0
            r2 = 2
            int r3 = aS
            int r3 = r3 + 39
            int r4 = r3 % 128
            aN = r4
            int r3 = r3 % r2
            java.lang.String r4 = "currentApplication"
            java.lang.String r5 = "android.app.ActivityThread"
            r6 = 0
            if (r3 == 0) goto L_0x0065
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r1] = r14
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r11[r0] = r3
            int r12 = com.facetec.sdk.gd.AnonymousClass6.b()
            java.lang.Class r0 = java.lang.Class.forName(r5)
            java.lang.Class[] r3 = new java.lang.Class[r1]
            java.lang.reflect.Method r0 = r0.getMethod(r4, r3)
            java.lang.Object r0 = r0.invoke(r6, r6)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r8 = r0.orientation
            java.lang.Class r0 = java.lang.Class.forName(r5)
            java.lang.Class[] r1 = new java.lang.Class[r1]
            java.lang.reflect.Method r0 = r0.getMethod(r4, r1)
            java.lang.Object r0 = r0.invoke(r6, r6)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r10 = r0.widthPixels
            int r7 = com.facetec.sdk.ox.d.c()
            r13 = 1643045861(0x61eee3e5, float:5.5084333E20)
            r9 = -1643045847(0xffffffff9e111c29, float:-7.6820595E-21)
            e(r7, r8, r9, r10, r11, r12, r13)
            android.os.Handler r0 = r14.f10049a
            if (r0 == 0) goto L_0x00cd
            goto L_0x00b6
        L_0x0065:
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r1] = r14
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r11[r0] = r3
            int r12 = com.facetec.sdk.gd.AnonymousClass6.b()
            java.lang.Class r0 = java.lang.Class.forName(r5)
            java.lang.Class[] r3 = new java.lang.Class[r1]
            java.lang.reflect.Method r0 = r0.getMethod(r4, r3)
            java.lang.Object r0 = r0.invoke(r6, r6)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r8 = r0.orientation
            java.lang.Class r0 = java.lang.Class.forName(r5)
            java.lang.Class[] r1 = new java.lang.Class[r1]
            java.lang.reflect.Method r0 = r0.getMethod(r4, r1)
            java.lang.Object r0 = r0.invoke(r6, r6)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r10 = r0.widthPixels
            int r7 = com.facetec.sdk.ox.d.c()
            r13 = 1643045861(0x61eee3e5, float:5.5084333E20)
            r9 = -1643045847(0xffffffff9e111c29, float:-7.6820595E-21)
            e(r7, r8, r9, r10, r11, r12, r13)
            android.os.Handler r0 = r14.f10049a
            if (r0 == 0) goto L_0x00cd
        L_0x00b6:
            int r0 = aN
            int r0 = r0 + 111
            int r1 = r0 % 128
            aS = r1
            int r0 = r0 % r2
            if (r0 == 0) goto L_0x00c7
            android.os.Handler r0 = r14.f10049a
            r0.removeCallbacks(r6)
            goto L_0x00cd
        L_0x00c7:
            android.os.Handler r0 = r14.f10049a
            r0.removeCallbacks(r6)
            throw r6
        L_0x00cd:
            boolean r0 = r14.f10020X
            if (r0 == 0) goto L_0x00de
            int r0 = aS
            int r0 = r0 + 119
            int r0 = r0 % 128
            aN = r0
            com.facetec.sdk.q$e r0 = com.facetec.sdk.C0497q.e.USER_CANCELLED
            r14.c((com.facetec.sdk.C0497q.e) r0)
        L_0x00de:
            com.facetec.sdk.FaceTecSessionStatus r0 = com.facetec.sdk.FaceTecSessionStatus.USER_CANCELLED_VIA_CLICKABLE_READY_SCREEN_SUBTEXT
            r14.c((com.facetec.sdk.FaceTecSessionStatus) r0, (com.facetec.sdk.FaceTecIDScanStatus) r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.v():void");
    }

    public final void x() {
        int i6;
        if (this.af) {
            int i9 = aS + 105;
            aN = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 74 / 0;
                return;
            }
            return;
        }
        this.af = true;
        if (!this.j) {
            i6 = 400;
        } else {
            int i11 = aN + 107;
            aS = i11 % 128;
            i6 = i11 % 2 == 0 ? 11 : 50;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new C0502s0(this, 5), (long) i6);
    }

    public final void y() {
        aS = (aN + 115) % 128;
        C0497q.d((Context) this, C0469c.DEVELOPER_USED_FACESCAN_CALLBACK, "retry", (Throwable) null);
        this.f10017U = false;
        this.f10019W = false;
        this.ab = false;
        ch chVar = this.f10051c;
        if (chVar != null) {
            chVar.f10500e = false;
            chVar.b(true);
            aN = (aS + 31) % 128;
        }
        this.ad = true;
        runOnUiThread(new C0486k0(this, 21));
    }

    public final void z() {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().navigationHidden;
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation;
        int d9 = fv.AnonymousClass4.d();
        e(gd.AnonymousClass19.b(), i9, 400563106, d9, new Object[]{this}, i6, -400563101);
    }

    public final void h() {
        boolean z9;
        aN = (aS + 65) % 128;
        du.h();
        if (ay.f9878d) {
            aS = (aN + 1) % 128;
            c(C0497q.e.PRE_SESSION_PHASE_2_TIMEOUT);
        } else {
            c(C0497q.e.PRE_SESSION_PHASE_1_TIMEOUT);
        }
        ad();
        try {
            if (cp.b(this, false).length != 0) {
                z9 = true;
            } else {
                aN = (aS + 87) % 128;
                z9 = false;
            }
            j(false);
            this.f10051c.j();
            this.f10024f = (cw) getFragmentManager().findFragmentByTag("RetryFaceScan");
            this.f10025g = (bt) getFragmentManager().findFragmentByTag("PreEnroll");
            if (this.f10024f != null) {
                if (this.f10024f.r()) {
                    if (!this.f10024f.r() || z9) {
                        this.f10024f.b(false, HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 0);
                        this.f10024f.f9961c.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
                    }
                }
                this.f10024f.b((Context) this, true);
                return;
            } else if (this.f10025g != null) {
                if (!z9) {
                    int i6 = aS + 33;
                    aN = i6 % 128;
                    if (i6 % 2 != 0) {
                        this.f10025g.b((Context) this, true);
                        return;
                    } else {
                        this.f10025g.b((Context) this, true);
                        return;
                    }
                } else {
                    this.f10025g.b(false, HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 0);
                    this.f10025g.f9961c.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
                }
            }
            a((int) HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
        } catch (Throwable th) {
            Throwable th2 = th;
            C0469c cVar = C0469c.SEVERE_ERROR;
            StringBuilder sb = new StringBuilder();
            FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR;
            sb.append(faceTecSessionStatus);
            sb.append(": ");
            sb.append(th2.getMessage());
            C0497q.d(this, th2, cVar, sb.toString(), true, faceTecSessionStatus.ordinal());
            e(faceTecSessionStatus);
        }
    }

    public final synchronized void l() {
        try {
            Handler handler = this.f10049a;
            if (handler != null) {
                handler.removeCallbacks((Runnable) null);
            }
            if (this.av) {
                Object[] objArr = {this, Boolean.FALSE};
                int b9 = gd.AnonymousClass6.b();
                e(ox.d.c(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation, -1643045847, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().widthPixels, objArr, b9, 1643045861);
                if (this.j) {
                    int i6 = aN + 21;
                    aS = i6 % 128;
                    if (i6 % 2 == 0) {
                        c(FaceTecSessionStatus.USER_CANCELLED, FaceTecIDScanStatus.USER_CANCELED);
                        int i9 = 12 / 0;
                        return;
                    }
                    c(FaceTecSessionStatus.USER_CANCELLED, FaceTecIDScanStatus.USER_CANCELED);
                } else if (this.f10020X) {
                    c(C0497q.e.USER_CANCELLED);
                    c(this.f9999B.getStatus(), FaceTecIDScanStatus.USER_CANCELED);
                } else {
                    c(this.f9999B.getStatus(), FaceTecIDScanStatus.USER_CANCELED);
                }
            } else {
                c(C0497q.e.USER_CANCELLED);
                j(false);
                ch chVar = this.f10051c;
                if (chVar == null) {
                    C0497q.d((Context) this, C0469c.PHOENIX_HANDLER_UNEXPECTED_NULL, "Coming from onUserCancelled(). Activity State Info: ", (Throwable) null);
                    aN = (aS + 71) % 128;
                } else {
                    chVar.f10500e = true;
                    chVar.f10499b = true;
                    e eVar = this.f10004G;
                    if (eVar == e.PRE_SESSION_STARTED) {
                        chVar.j();
                    } else if (eVar == e.FACESCAN_SESSION_STARTED) {
                        chVar.b(true);
                    }
                }
                try {
                    a(400);
                } catch (Throwable th) {
                    C0469c cVar = C0469c.SEVERE_ERROR;
                    StringBuilder sb = new StringBuilder("Unknown error: ");
                    sb.append(th.getMessage());
                    C0497q.d(this, th, cVar, sb.toString(), true, FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
                    c(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR, (FaceTecIDScanStatus) null);
                }
            }
        } catch (Throwable th2) {
            while (true) {
                throw th2;
            }
        }
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        bf bfVar = objArr[0];
        aN = (aS + 11) % 128;
        if (!bfVar.F()) {
            int i6 = aN + 97;
            aS = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            } else if (bfVar.f9998A != null) {
                int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().navigationHidden;
                int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation;
                int d9 = fv.AnonymousClass4.d();
                e(gd.AnonymousClass19.b(), i10, 400563106, d9, new Object[]{bfVar}, i9, -400563101);
                return null;
            }
        }
        return null;
    }

    private void a(int i6) {
        aN = (aS + 79) % 128;
        if (isFinishing()) {
            int i9 = aS + 61;
            aN = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 14 / 0;
                return;
            }
            return;
        }
        this.f10049a.postDelayed(new D(this, cw.s(), 4), (long) i6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        aN = (aS + 89) % 128;
        a(faceTecIDScanNextStep);
        int i6 = aS + 35;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 44 / 0;
        }
    }

    private static /* synthetic */ Object i(Object[] objArr) {
        bf bfVar = objArr[0];
        int i6 = aS + 79;
        int i9 = i6 % 128;
        aN = i9;
        if (i6 % 2 != 0) {
            boolean z9 = bfVar.aK;
            throw null;
        } else if (!bfVar.aK) {
            int i10 = i9 + 7;
            aS = i10 % 128;
            if (i10 % 2 != 0) {
                return null;
            }
            throw null;
        } else {
            bfVar.aK = false;
            bfVar.runOnUiThread(new C0502s0(bfVar, 12));
            return null;
        }
    }

    public final synchronized void b() {
        try {
            aS = (aN + 45) % 128;
            ap.b((Context) this);
            c(C0497q.e.USER_WAS_SUCCESSFUL);
            cp.J(as.ah, ((PowerManager) getSystemService("power")).isPowerSaveMode());
            ad();
            bz.c((Context) this);
            aN = (aS + 39) % 128;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        this.f10017U = true;
        this.f10019W = true;
        if (FaceTecSDK.f9398a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
            du.a(this, du.d.UPLOADING);
        }
        try {
            int a3 = pe.c.a();
            int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().densityDpi;
            int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenHeightDp;
            e(qc.c.a(), i6, 652398764, i9, new Object[]{this}, a3, -652398764);
            aN = (aS + 111) % 128;
        } catch (Throwable th2) {
            Throwable th3 = th2;
            C0469c cVar = C0469c.ASYNC_FACE_SCAN_SUCCESS_TASK_ERROR;
            String message = th3.getMessage();
            FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR;
            C0497q.d(this, th3, cVar, message, true, faceTecSessionStatus.ordinal());
            e(faceTecSessionStatus);
        }
    }

    public final void f() {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard;
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation;
        int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp;
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().mcc, i9, -608963874, i10, new Object[]{this}, i6, 608963890);
    }

    private static /* synthetic */ Object p(Object[] objArr) {
        boolean z9 = false;
        bf bfVar = objArr[0];
        int i6 = aN + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
        aS = i6 % 128;
        if (i6 % 2 != 0) {
            if (bfVar.f10027i != null && bfVar.f10027i.c() && (!bfVar.f10036s)) {
                int i9 = (aS + 121) % 128;
                aN = i9;
                if (!bfVar.ai) {
                    int i10 = i9 + 65;
                    aS = i10 % 128;
                    if (i10 % 2 != 0) {
                        z9 = true;
                    }
                    return Boolean.valueOf(z9);
                }
            }
            int i11 = aN + 45;
            aS = i11 % 128;
            if (i11 % 2 != 0) {
                return Boolean.FALSE;
            }
            throw null;
        }
        cu cuVar = bfVar.f10027i;
        throw null;
    }

    private void d(String str) {
        Throwable th = new Throwable("FaceTec SDK has experienced an unexpected camera error.");
        C0469c cVar = C0469c.CAMERA_ERROR;
        String concat = "FaceScan: camera is null unexpectedly. From: ".concat(String.valueOf(str));
        FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR;
        C0497q.d(this, th, cVar, concat, true, faceTecSessionStatus.ordinal());
        c(faceTecSessionStatus, (FaceTecIDScanStatus) null);
        aN = (aS + 33) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(boolean z9) {
        aS = (aN + 53) % 128;
        this.f10027i.e((Runnable) new C0500r0(this, z9, 1));
        aN = (aS + 21) % 128;
    }

    private static /* synthetic */ Object m(Object[] objArr) {
        bf bfVar = objArr[0];
        int i6 = aS + 1;
        aN = i6 % 128;
        if (i6 % 2 == 0) {
            bfVar.f10027i.d(new C0492n0(bfVar, di.b(cf.SKIPPED, bfVar.ao), 1), 500);
            return null;
        }
        bfVar.f10027i.d(new C0492n0(bfVar, di.b(cf.SKIPPED, bfVar.ao), 1), 500);
        throw null;
    }

    public final void n() {
        aS = (aN + 43) % 128;
        j(false);
        c(C0497q.e.USER_CANCELLED);
        C0469c cVar = C0469c.NON_FATAL_ERROR;
        FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.USER_CANCELLED;
        C0497q.d((Context) this, cVar, faceTecSessionStatus.toString(), (Throwable) null);
        c(faceTecSessionStatus, (FaceTecIDScanStatus) null);
        aS = (aN + 65) % 128;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        bf bfVar = objArr[0];
        int i6 = aS + 91;
        aN = i6 % 128;
        Object[] objArr2 = new Object[1];
        if (i6 % 2 == 0) {
            objArr2[0] = bfVar;
            int c9 = au.AnonymousClass3.c();
            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard, by.AnonymousClass5.e(), -1110421543, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().densityDpi, objArr2, c9, 1110421555);
            int i9 = aN + 67;
            aS = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 88 / 0;
            }
            return null;
        }
        objArr2[0] = bfVar;
        int c10 = au.AnonymousClass3.c();
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard, by.AnonymousClass5.e(), -1110421543, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().densityDpi, objArr2, c10, 1110421555);
        throw null;
    }

    public final synchronized void j() {
        aS = (aN + 67) % 128;
        c(C0497q.e.USER_FAILED);
        ad();
        try {
            Object[] objArr = {this, Boolean.TRUE};
            int b9 = al.b();
            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, -2026569841, au.AnonymousClass3.c(), objArr, b9, 2026569863);
            this.f10024f = cw.s();
            this.f10023b.d(new C0502s0(this, 4), 400);
            aN = (aS + 49) % 128;
        } catch (Throwable th) {
            Throwable th2 = th;
            C0469c cVar = C0469c.SEVERE_ERROR;
            StringBuilder sb = new StringBuilder();
            FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR;
            sb.append(faceTecSessionStatus);
            sb.append(": ");
            sb.append(th2.getMessage());
            C0497q.d(this, th2, cVar, sb.toString(), true, faceTecSessionStatus.ordinal());
            e(faceTecSessionStatus);
        }
    }

    public final void k() {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().mcc;
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenHeightDp;
        int c9 = au.AnonymousClass3.c();
        e(gd.AnonymousClass6.b(), i9, 1970162140, c9, new Object[]{this}, i6, -1970162134);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001c, code lost:
        if (com.facetec.sdk.FaceTecSessionActivity.f9418i == null) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x002b, code lost:
        if (r4 != com.facetec.sdk.FaceTecIDScanNextStep.SKIP) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002d, code lost:
        r4 = aN + 19;
        aS = r4 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0037, code lost:
        if ((r4 % 2) == 0) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0039, code lost:
        c(r3.f9999B.getStatus(), com.facetec.sdk.FaceTecIDScanStatus.SKIPPED);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0045, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        c(r3.f9999B.getStatus(), com.facetec.sdk.FaceTecIDScanStatus.SKIPPED);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0055, code lost:
        r3.f10017U = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0059, code lost:
        if (r3.f10051c == null) goto L_0x0067;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x005f, code lost:
        if (hasWindowFocus() != false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0062, code lost:
        b(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0066, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0068, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0013, code lost:
        if (com.facetec.sdk.FaceTecSessionActivity.f9418i == null) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void a(com.facetec.sdk.FaceTecIDScanNextStep r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = aS     // Catch:{ all -> 0x0018 }
            int r0 = r0 + 107
            int r1 = r0 % 128
            aN = r1     // Catch:{ all -> 0x0018 }
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L_0x001a
            com.facetec.sdk.FaceTecIDScanProcessor r0 = com.facetec.sdk.FaceTecSessionActivity.f9418i     // Catch:{ all -> 0x0018 }
            r2 = 47
            int r2 = r2 / r1
            if (r0 != 0) goto L_0x0029
            goto L_0x001e
        L_0x0016:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0018 }
        L_0x0018:
            r4 = move-exception
            goto L_0x0069
        L_0x001a:
            com.facetec.sdk.FaceTecIDScanProcessor r0 = com.facetec.sdk.FaceTecSessionActivity.f9418i     // Catch:{ all -> 0x0018 }
            if (r0 != 0) goto L_0x0029
        L_0x001e:
            com.facetec.sdk.FaceTecSessionResult r4 = r3.f9999B     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.FaceTecSessionStatus r4 = r4.getStatus()     // Catch:{ all -> 0x0018 }
            r3.d((com.facetec.sdk.FaceTecSessionStatus) r4)     // Catch:{ all -> 0x0018 }
            monitor-exit(r3)
            return
        L_0x0029:
            com.facetec.sdk.FaceTecIDScanNextStep r0 = com.facetec.sdk.FaceTecIDScanNextStep.SKIP     // Catch:{ all -> 0x0018 }
            if (r4 != r0) goto L_0x0055
            int r4 = aN     // Catch:{ all -> 0x0018 }
            int r4 = r4 + 19
            int r0 = r4 % 128
            aS = r0     // Catch:{ all -> 0x0018 }
            int r4 = r4 % 2
            if (r4 == 0) goto L_0x0046
            com.facetec.sdk.FaceTecSessionResult r4 = r3.f9999B     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.FaceTecSessionStatus r4 = r4.getStatus()     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.FaceTecIDScanStatus r0 = com.facetec.sdk.FaceTecIDScanStatus.SKIPPED     // Catch:{ all -> 0x0018 }
            r3.c((com.facetec.sdk.FaceTecSessionStatus) r4, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ all -> 0x0018 }
            monitor-exit(r3)
            return
        L_0x0046:
            com.facetec.sdk.FaceTecSessionResult r4 = r3.f9999B     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.FaceTecSessionStatus r4 = r4.getStatus()     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.FaceTecIDScanStatus r0 = com.facetec.sdk.FaceTecIDScanStatus.SKIPPED     // Catch:{ all -> 0x0018 }
            r3.c((com.facetec.sdk.FaceTecSessionStatus) r4, (com.facetec.sdk.FaceTecIDScanStatus) r0)     // Catch:{ all -> 0x0018 }
            r4 = 0
            throw r4     // Catch:{ all -> 0x0053 }
        L_0x0053:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0018 }
        L_0x0055:
            r3.f10017U = r1     // Catch:{ all -> 0x0018 }
            com.facetec.sdk.ch r0 = r3.f10051c     // Catch:{ all -> 0x0018 }
            if (r0 == 0) goto L_0x0067
            boolean r0 = r3.hasWindowFocus()     // Catch:{ all -> 0x0018 }
            if (r0 != 0) goto L_0x0062
            goto L_0x0067
        L_0x0062:
            r3.b((com.facetec.sdk.FaceTecIDScanNextStep) r4)     // Catch:{ all -> 0x0018 }
            monitor-exit(r3)
            return
        L_0x0067:
            monitor-exit(r3)
            return
        L_0x0069:
            monitor-exit(r3)     // Catch:{ all -> 0x0018 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.a(com.facetec.sdk.FaceTecIDScanNextStep):void");
    }

    public synchronized void q() {
        try {
            int i6 = aN + 85;
            aS = i6 % 128;
            if (i6 % 2 == 0) {
                this.f9998A.a();
                int i9 = 88 / 0;
            } else {
                this.f9998A.a();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b4, code lost:
        if (r4.f10240p != false) goto L_0x00bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00b9, code lost:
        if (r4.f10240p != false) goto L_0x00bb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00c0, code lost:
        if (r4.f10228c == false) goto L_0x00c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00c2, code lost:
        r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_PASSPORT_NFC_NEXT;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00c5, code lost:
        r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_FRONT_SIDE_NFC_NEXT;
     */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0129  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object o(java.lang.Object[] r11) {
        /*
            r0 = 0
            r1 = r11[r0]
            com.facetec.sdk.bf r1 = (com.facetec.sdk.bf) r1
            r2 = 1
            r11 = r11[r2]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String r11 = com.facetec.sdk.cp.U(r11, r2)
            r3 = 0
            com.facetec.sdk.bs r4 = new com.facetec.sdk.bs     // Catch:{ Exception -> 0x0239 }
            int r5 = r1.ax     // Catch:{ Exception -> 0x0239 }
            r4.<init>(r1, r11, r5)     // Catch:{ Exception -> 0x0239 }
            boolean r11 = r4.f10229d     // Catch:{ Exception -> 0x0239 }
            r1.f10034q = r11     // Catch:{ Exception -> 0x0239 }
            int r11 = r4.f10227b
            r1.ax = r11
            boolean r11 = r4.j
            boolean r5 = r1.j
            com.facetec.sdk.bn r11 = com.facetec.sdk.bn.b(r11, r5)
            r1.f9998A = r11
            boolean r11 = r4.f10241q
            r1.f10001D = r11
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.UNKNOWN
            boolean r5 = r4.f10232g
            r6 = 5
            r7 = 4
            r8 = 3
            r9 = 2
            if (r5 != 0) goto L_0x006a
            boolean r11 = r4.f10233h
            if (r11 == 0) goto L_0x003e
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_RETRY_ID_TYPE_NOT_SUPPORTED
            goto L_0x00c7
        L_0x003e:
            boolean r11 = r4.f10231f
            if (r11 != 0) goto L_0x0046
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_RETRY_ID_NOT_FULLY_VISIBLE
            goto L_0x00c7
        L_0x0046:
            boolean r11 = r4.f10234i
            if (r11 != 0) goto L_0x005e
            boolean r11 = r4.f10236l
            if (r11 == 0) goto L_0x005e
            boolean r11 = r4.f10240p
            if (r11 != 0) goto L_0x005e
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_RETRY_FACE_DID_NOT_MATCH
            int r5 = aS
            int r5 = r5 + 23
        L_0x0058:
            int r5 = r5 % 128
            aN = r5
            goto L_0x00c7
        L_0x005e:
            boolean r11 = r4.f10235k
            if (r11 == 0) goto L_0x0066
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_RETRY_BARCODE_NOT_READ
            goto L_0x00c7
        L_0x0066:
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_RETRY_OCR_RESULTS_NOT_GOOD_ENOUGH
            goto L_0x00c7
        L_0x006a:
            int r5 = r4.f10227b
            if (r5 != r2) goto L_0x0071
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_FRONT_SIDE_BACK_NEXT
            goto L_0x00c7
        L_0x0071:
            if (r5 != r8) goto L_0x0096
            boolean r11 = r1.ai
            if (r11 == 0) goto L_0x0085
            boolean r11 = r1.f10002E
            if (r11 == 0) goto L_0x0082
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SKIP_OR_ERROR_NFC
            int r5 = aS
            int r5 = r5 + 83
            goto L_0x0058
        L_0x0082:
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_NFC
            goto L_0x00c7
        L_0x0085:
            boolean r11 = r4.f10240p
            if (r11 == 0) goto L_0x008c
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_BACK_SIDE
            goto L_0x00c7
        L_0x008c:
            boolean r11 = r4.f10228c
            if (r11 == 0) goto L_0x0093
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_PASSPORT
            goto L_0x00c7
        L_0x0093:
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_FRONT_SIDE
            goto L_0x00c7
        L_0x0096:
            if (r5 != r7) goto L_0x00a2
            boolean r11 = r4.f10239o
            if (r11 == 0) goto L_0x009f
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_ADDITIONAL_REVIEW
            goto L_0x00c7
        L_0x009f:
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_USER_CONFIRMATION
            goto L_0x00c7
        L_0x00a2:
            if (r5 != r6) goto L_0x00c7
            int r11 = aN
            int r11 = r11 + 107
            int r5 = r11 % 128
            aS = r5
            int r11 = r11 % r9
            if (r11 != 0) goto L_0x00b7
            boolean r11 = r4.f10240p
            r5 = 15
            int r5 = r5 / r0
            if (r11 == 0) goto L_0x00be
            goto L_0x00bb
        L_0x00b7:
            boolean r11 = r4.f10240p
            if (r11 == 0) goto L_0x00be
        L_0x00bb:
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_BACK_SIDE_NFC_NEXT
            goto L_0x00c7
        L_0x00be:
            boolean r11 = r4.f10228c
            if (r11 == 0) goto L_0x00c5
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_PASSPORT_NFC_NEXT
            goto L_0x00c7
        L_0x00c5:
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_FRONT_SIDE_NFC_NEXT
        L_0x00c7:
            int r5 = r4.f10227b
            if (r5 != r8) goto L_0x00ed
            int r5 = aS
            int r5 = r5 + 61
            int r10 = r5 % 128
            aN = r10
            int r5 = r5 % r9
            if (r5 != 0) goto L_0x00ec
            boolean r5 = r1.ai
            if (r5 == 0) goto L_0x00ed
            boolean r11 = r1.f10002E
            if (r11 == 0) goto L_0x00e9
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SKIP_OR_ERROR_NFC
            int r5 = aN
            int r5 = r5 + 37
            int r5 = r5 % 128
            aS = r5
            goto L_0x00ed
        L_0x00e9:
            com.facetec.sdk.ct r11 = com.facetec.sdk.ct.IDSCAN_SUCCESS_NFC
            goto L_0x00ed
        L_0x00ec:
            throw r3
        L_0x00ed:
            java.lang.String r11 = com.facetec.sdk.di.c((com.facetec.sdk.ct) r11)
            r1.ay = r11
            int r11 = r4.f10227b
            if (r11 != r7) goto L_0x0129
            boolean r11 = r4.f10238n
            if (r11 != 0) goto L_0x0113
            int r11 = aN
            int r11 = r11 + 123
            int r11 = r11 % 128
            aS = r11
            android.content.SharedPreferences r11 = com.facetec.sdk.bh.j((android.content.Context) r1)
            android.content.SharedPreferences$Editor r11 = r11.edit()
            java.lang.String r3 = com.facetec.sdk.as.aa
            r11.putBoolean(r3, r0)
            r11.apply()
        L_0x0113:
            boolean r11 = r4.f10239o
            if (r11 == 0) goto L_0x0123
            r1.ae = r2
            com.facetec.sdk.k0 r11 = new com.facetec.sdk.k0
            r0 = 1
            r11.<init>(r1, r0)
            r1.a((java.lang.Runnable) r11)
            goto L_0x0126
        L_0x0123:
            r1.B()
        L_0x0126:
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            return r11
        L_0x0129:
            if (r11 != 0) goto L_0x013a
            com.facetec.sdk.bv r11 = com.facetec.sdk.bv.FRONT
            com.facetec.sdk.bn$c r2 = com.facetec.sdk.bn.c.FRONT
            com.facetec.sdk.bp r11 = com.facetec.sdk.bp.b(r0, r11, r2)
            r1.aB = r11
            r1.V()
            goto L_0x0236
        L_0x013a:
            if (r11 != r2) goto L_0x0172
            int r11 = aN
            int r11 = r11 + 33
            int r11 = r11 % 128
            aS = r11
            com.facetec.sdk.bv r11 = com.facetec.sdk.bv.BACK
            com.facetec.sdk.bn$c r0 = com.facetec.sdk.bn.c.BACK
            com.facetec.sdk.bp r11 = com.facetec.sdk.bp.b(r2, r11, r0)
            r1.aB = r11
            com.facetec.sdk.FaceTecCustomization r11 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecIDScanCustomization r11 = r11.f9359g
            boolean r11 = r11.disableIDFeedbackScreen
            if (r11 != 0) goto L_0x016d
            int r11 = aN
            int r11 = r11 + 29
            int r0 = r11 % 128
            aS = r0
            int r11 = r11 % r9
            if (r11 != 0) goto L_0x0167
            r1.ab()
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            return r11
        L_0x0167:
            r1.ab()
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        L_0x016d:
            r1.V()
            goto L_0x0236
        L_0x0172:
            if (r11 != r9) goto L_0x019d
            com.facetec.sdk.bv r11 = com.facetec.sdk.bv.BACK
            com.facetec.sdk.bn$c r2 = com.facetec.sdk.bn.c.BACK
            com.facetec.sdk.bp r11 = com.facetec.sdk.bp.b(r0, r11, r2)
            r1.aB = r11
            boolean r11 = r4.f10237m
            if (r11 == 0) goto L_0x0198
            int r11 = aN
            int r11 = r11 + 9
            int r11 = r11 % 128
            aS = r11
            com.facetec.sdk.FaceTecCustomization r11 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecIDScanCustomization r11 = r11.f9359g
            boolean r11 = r11.disableIDFeedbackScreen
            if (r11 != 0) goto L_0x0198
            r1.ab()
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        L_0x0198:
            r1.V()
            goto L_0x0236
        L_0x019d:
            if (r11 != r8) goto L_0x01ea
            com.facetec.sdk.ch r11 = r1.f10051c
            if (r11 == 0) goto L_0x01d2
            int r0 = aN
            int r0 = r0 + 7
            int r3 = r0 % 128
            aS = r3
            int r0 = r0 % r9
            if (r0 != 0) goto L_0x01c2
            r11.h()
            org.json.JSONObject r11 = r4.f10226a
            r1.aG = r11
            r1.ah = r2
            com.facetec.sdk.k0 r11 = new com.facetec.sdk.k0
            r0 = 2
            r11.<init>(r1, r0)
        L_0x01bd:
            r1.a((java.lang.Runnable) r11)
            goto L_0x0236
        L_0x01c2:
            r11.h()
            org.json.JSONObject r11 = r4.f10226a
            r1.aG = r11
            r1.ah = r2
            com.facetec.sdk.k0 r11 = new com.facetec.sdk.k0
            r0 = 2
            r11.<init>(r1, r0)
            goto L_0x01bd
        L_0x01d2:
            com.facetec.sdk.c r11 = com.facetec.sdk.C0469c.UNEXPECTED_NULL
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "phoenixHandler is null inside onIDScanResultNextStep(). Session is finished: "
            r0.<init>(r2)
            boolean r2 = r1.isFinishing()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.facetec.sdk.C0497q.d((android.content.Context) r1, (com.facetec.sdk.C0469c) r11, (java.lang.String) r0, (java.lang.Throwable) r3)
            goto L_0x0236
        L_0x01ea:
            if (r11 != r6) goto L_0x0233
            org.json.JSONObject r11 = r4.f10230e
            java.lang.String r3 = "hasNFC"
            boolean r11 = r11.optBoolean(r3)
            if (r11 != r2) goto L_0x0202
            org.json.JSONObject r11 = r4.f10230e
            java.lang.String r3 = "isPassport"
            boolean r11 = r11.optBoolean(r3)
            if (r11 != 0) goto L_0x0202
            r1.ao = r2
        L_0x0202:
            org.json.JSONObject r11 = r4.f10226a
            java.lang.String r3 = "mrzKey"
            java.lang.String r11 = r11.optString(r3)
            r1.f10032o = r11
            com.facetec.sdk.by r11 = r1.f10035r
            if (r11 != 0) goto L_0x021b
            com.facetec.sdk.by r11 = new com.facetec.sdk.by
            com.facetec.sdk.cu r3 = r1.f10027i
            boolean r4 = r1.ao
            r11.<init>(r3, r4, r1)
            r1.f10035r = r11
        L_0x021b:
            r1.f10033p = r0
            r1.R()
            r1.ai = r2
            r1.f10022Z = r0
            com.facetec.sdk.k0 r11 = new com.facetec.sdk.k0
            r0 = 3
            r11.<init>(r1, r0)
            r1.runOnUiThread(r11)
            com.facetec.sdk.df r11 = com.facetec.sdk.df.NFC_START
            com.facetec.sdk.C0497q.b((com.facetec.sdk.df) r11)
            goto L_0x0236
        L_0x0233:
            r1.C()
        L_0x0236:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        L_0x0239:
            r11 = move-exception
            boolean r0 = r11 instanceof org.json.JSONException
            if (r0 == 0) goto L_0x0245
            r11.printStackTrace()
            r1.e((com.facetec.sdk.FaceTecIDScanStatus) r3)
            goto L_0x0248
        L_0x0245:
            r1.C()
        L_0x0248:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.o(java.lang.Object[]):java.lang.Object");
    }

    public final synchronized void d() {
        try {
            ah ahVar = this.am;
            if (ahVar != null) {
                ahVar.c();
            }
            cp.f();
            if (FaceTecSessionActivity.f9417b != null) {
                aN = (aS + 99) % 128;
                this.f10027i = cu.a(false, this.aL);
                if (FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
                    int i6 = aN + 109;
                    aS = i6 % 128;
                    if (i6 % 2 == 0) {
                        af();
                        int i9 = 93 / 0;
                    } else {
                        af();
                    }
                }
                this.f10023b.d(new C0486k0(this, 27), 400);
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final void g() {
        int b9 = gd.AnonymousClass19.b();
        int b10 = gd.AnonymousClass6.b();
        int b11 = gk.AnonymousClass1.b();
        e(au.AnonymousClass3.c(), b10, 728461679, b11, new Object[]{this}, b9, -728461653);
    }

    public final void i() {
        aN = (aS + 107) % 128;
        this.f10020X = true;
        this.am.f();
        db.d(new C0514y0(4));
        int i6 = aS + 105;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 75 / 0;
        }
    }

    public final boolean s() {
        int i6 = aN + 115;
        aS = i6 % 128;
        if (i6 % 2 != 0) {
            return this.f10016T;
        }
        int i9 = 55 / 0;
        return this.f10016T;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(String str) {
        int i6 = aS + 69;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            this.f10027i.c(false, false, str, new C0502s0(this, 13));
        } else {
            this.f10027i.c(false, true, str, new C0502s0(this, 13));
        }
        int i9 = aN + 27;
        aS = i9 % 128;
        if (i9 % 2 == 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(boolean z9) {
        aS = (aN + 47) % 128;
        getFragmentManager().beginTransaction().remove(this.f10027i).commitAllowingStateLoss();
        this.f10027i = null;
        cu.e eVar = cu.e.NFC;
        this.aL = eVar;
        this.f10027i = cu.a(true, eVar);
        getFragmentManager().beginTransaction().add(this.aq, this.f10027i, "Results").commitAllowingStateLoss();
        c((d) new C0508v0(this, z9));
        int i6 = aN + 69;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private void j(boolean z9) {
        int i6 = aN;
        int i9 = (i6 & 25) + (i6 | 25);
        int i10 = i9 % 128;
        aS = i10;
        if (i9 % 2 == 0) {
            throw null;
        } else if (this.f10021Y) {
            aN = (i10 + 97) % 128;
        } else {
            this.f10021Y = true;
            du.h();
            db.d(new C0500r0(this, z9, 2)).c(new C0502s0(this, 9));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01ec, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0143 A[Catch:{ all -> 0x014e }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x016c A[SYNTHETIC, Splitter:B:55:0x016c] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0196 A[SYNTHETIC, Splitter:B:66:0x0196] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01b0 A[Catch:{ all -> 0x006d }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01c9 A[SYNTHETIC, Splitter:B:83:0x01c9] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void b(com.facetec.sdk.FaceTecSessionStatus r14, com.facetec.sdk.FaceTecIDScanStatus r15) {
        /*
            r13 = this;
            r0 = 2
            r1 = 0
            r2 = 7
            r3 = 1
            monitor-enter(r13)
            boolean r4 = r13.f10019W     // Catch:{ all -> 0x006d }
            if (r4 == r3) goto L_0x01eb
            int r4 = aS     // Catch:{ all -> 0x006d }
            int r4 = r4 + 117
            int r4 = r4 % 128
            aN = r4     // Catch:{ all -> 0x006d }
            boolean r4 = r13.ac     // Catch:{ all -> 0x006d }
            if (r4 == 0) goto L_0x0017
            goto L_0x01eb
        L_0x0017:
            r13.ac = r3     // Catch:{ all -> 0x006d }
            com.facetec.sdk.k0 r4 = new com.facetec.sdk.k0     // Catch:{ all -> 0x006d }
            r4.<init>(r13, r2)     // Catch:{ all -> 0x006d }
            com.facetec.sdk.db.d(r4)     // Catch:{ all -> 0x006d }
            com.facetec.sdk.du.h()     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecFaceScanProcessor r4 = com.facetec.sdk.FaceTecSessionActivity.f9417b     // Catch:{ all -> 0x006d }
            r5 = 0
            if (r4 == 0) goto L_0x0080
            int r4 = aN     // Catch:{ all -> 0x006d }
            int r4 = r4 + 117
            int r4 = r4 % 128
            aS = r4     // Catch:{ all -> 0x006d }
            boolean r6 = r13.ab     // Catch:{ all -> 0x006d }
            r6 = r6 ^ r3
            if (r6 == r3) goto L_0x0037
            goto L_0x0080
        L_0x0037:
            int r4 = r4 + 119
            int r6 = r4 % 128
            aN = r6     // Catch:{ all -> 0x006d }
            int r4 = r4 % r0
            if (r4 != 0) goto L_0x007d
            boolean r4 = r13.j     // Catch:{ all -> 0x006d }
            if (r4 != 0) goto L_0x0080
            boolean r4 = r13.f10006I     // Catch:{ all -> 0x006d }
            if (r4 != 0) goto L_0x0080
            com.facetec.sdk.FaceTecSessionResult r2 = new com.facetec.sdk.FaceTecSessionResult     // Catch:{ all -> 0x006d }
            byte[][] r4 = r13.Q     // Catch:{ all -> 0x006d }
            byte[][] r6 = r13.f10014R     // Catch:{ all -> 0x006d }
            byte[] r7 = r13.f10013P     // Catch:{ all -> 0x006d }
            r2.<init>(r14, r4, r6, r7)     // Catch:{ all -> 0x006d }
            r13.f9999B = r2     // Catch:{ all -> 0x006d }
            r13.ab = r3     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecSessionStatus r2 = r2.getStatus()     // Catch:{ all -> 0x006d }
            if (r2 == 0) goto L_0x0070
            com.facetec.sdk.c r2 = com.facetec.sdk.C0469c.FACESCAN_CALLBACK_CALLED     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecSessionResult r4 = r13.f9999B     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecSessionStatus r4 = r4.getStatus()     // Catch:{ all -> 0x006d }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x006d }
            com.facetec.sdk.C0497q.d((android.content.Context) r13, (com.facetec.sdk.C0469c) r2, (java.lang.String) r4, (java.lang.Throwable) r5)     // Catch:{ all -> 0x006d }
            goto L_0x0070
        L_0x006d:
            r14 = move-exception
            goto L_0x01ed
        L_0x0070:
            com.facetec.sdk.FaceTecFaceScanProcessor r2 = com.facetec.sdk.FaceTecSessionActivity.f9417b     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecSessionResult r4 = r13.f9999B     // Catch:{ all -> 0x006d }
            com.facetec.sdk.be r6 = new com.facetec.sdk.be     // Catch:{ all -> 0x006d }
            r6.<init>(r13)     // Catch:{ all -> 0x006d }
            r2.processSessionWhileFaceTecSDKWaits(r4, r6)     // Catch:{ all -> 0x006d }
            goto L_0x00e1
        L_0x007d:
            throw r5     // Catch:{ all -> 0x007e }
        L_0x007e:
            r14 = move-exception
            throw r14     // Catch:{ all -> 0x006d }
        L_0x0080:
            com.facetec.sdk.FaceTecIDScanProcessor r4 = com.facetec.sdk.FaceTecSessionActivity.f9418i     // Catch:{ all -> 0x006d }
            if (r4 == 0) goto L_0x00e1
            int r4 = aS     // Catch:{ all -> 0x006d }
            int r4 = r4 + r2
            int r4 = r4 % 128
            aN = r4     // Catch:{ all -> 0x006d }
            boolean r2 = r13.f10022Z     // Catch:{ all -> 0x006d }
            if (r2 != 0) goto L_0x00e1
            int r4 = r4 + 115
            int r4 = r4 % 128
            aS = r4     // Catch:{ all -> 0x006d }
            boolean r2 = r13.f10006I     // Catch:{ all -> 0x006d }
            if (r2 != 0) goto L_0x00e1
            com.facetec.sdk.FaceTecIDScanResult r2 = new com.facetec.sdk.FaceTecIDScanResult     // Catch:{ all -> 0x006d }
            r2.<init>((com.facetec.sdk.FaceTecIDScanStatus) r15)     // Catch:{ all -> 0x006d }
            r13.az = r2     // Catch:{ all -> 0x006d }
            r13.f10022Z = r3     // Catch:{ all -> 0x006d }
            com.facetec.sdk.q$e r4 = com.facetec.sdk.C0497q.e.USER_WAS_SUCCESSFUL     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecIDScanStatus r2 = r2.getStatus()     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecIDScanStatus r6 = com.facetec.sdk.FaceTecIDScanStatus.USER_CANCELED     // Catch:{ all -> 0x006d }
            if (r2 != r6) goto L_0x00af
            com.facetec.sdk.q$e r4 = com.facetec.sdk.C0497q.e.USER_CANCELLED     // Catch:{ all -> 0x006d }
            goto L_0x00bb
        L_0x00af:
            com.facetec.sdk.FaceTecIDScanResult r2 = r13.az     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecIDScanStatus r2 = r2.getStatus()     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecIDScanStatus r6 = com.facetec.sdk.FaceTecIDScanStatus.CONTEXT_SWITCH     // Catch:{ all -> 0x006d }
            if (r2 != r6) goto L_0x00bb
            com.facetec.sdk.q$e r4 = com.facetec.sdk.C0497q.e.SESSION_CONTEXT_SWITCH     // Catch:{ all -> 0x006d }
        L_0x00bb:
            r13.a((com.facetec.sdk.C0497q.e) r4, (boolean) r1)     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecIDScanResult r2 = r13.az     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecIDScanStatus r2 = r2.getStatus()     // Catch:{ all -> 0x006d }
            if (r2 == 0) goto L_0x00d5
            com.facetec.sdk.c r2 = com.facetec.sdk.C0469c.ID_SCAN_CALLBACK_CALLED     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecIDScanResult r4 = r13.az     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecIDScanStatus r4 = r4.getStatus()     // Catch:{ all -> 0x006d }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x006d }
            com.facetec.sdk.C0497q.d((android.content.Context) r13, (com.facetec.sdk.C0469c) r2, (java.lang.String) r4, (java.lang.Throwable) r5)     // Catch:{ all -> 0x006d }
        L_0x00d5:
            com.facetec.sdk.FaceTecIDScanProcessor r2 = com.facetec.sdk.FaceTecSessionActivity.f9418i     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecIDScanResult r4 = r13.az     // Catch:{ all -> 0x006d }
            com.facetec.sdk.bw r6 = new com.facetec.sdk.bw     // Catch:{ all -> 0x006d }
            r6.<init>(r13)     // Catch:{ all -> 0x006d }
            r2.processIDScanWhileFaceTecSDKWaits(r4, r6)     // Catch:{ all -> 0x006d }
        L_0x00e1:
            r13.f10017U = r3     // Catch:{ all -> 0x006d }
            android.content.Intent r2 = new android.content.Intent     // Catch:{ all -> 0x006d }
            r2.<init>()     // Catch:{ all -> 0x006d }
            java.lang.Object[] r10 = new java.lang.Object[r0]     // Catch:{ all -> 0x014e }
            r10[r1] = r13     // Catch:{ all -> 0x014e }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x014e }
            r10[r3] = r0     // Catch:{ all -> 0x014e }
            int r11 = com.facetec.sdk.gd.AnonymousClass6.b()     // Catch:{ all -> 0x014e }
            java.lang.String r0 = "android.app.ActivityThread"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x014e }
            java.lang.String r4 = "currentApplication"
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch:{ all -> 0x014e }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r6)     // Catch:{ all -> 0x014e }
            java.lang.Object r0 = r0.invoke(r5, r5)     // Catch:{ all -> 0x014e }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x014e }
            android.content.res.Resources r0 = r0.getResources()     // Catch:{ all -> 0x014e }
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch:{ all -> 0x014e }
            int r7 = r0.orientation     // Catch:{ all -> 0x014e }
            java.lang.String r0 = "android.app.ActivityThread"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ all -> 0x014e }
            java.lang.String r4 = "currentApplication"
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch:{ all -> 0x014e }
            java.lang.reflect.Method r0 = r0.getMethod(r4, r6)     // Catch:{ all -> 0x014e }
            java.lang.Object r0 = r0.invoke(r5, r5)     // Catch:{ all -> 0x014e }
            android.content.Context r0 = (android.content.Context) r0     // Catch:{ all -> 0x014e }
            android.content.res.Resources r0 = r0.getResources()     // Catch:{ all -> 0x014e }
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()     // Catch:{ all -> 0x014e }
            int r9 = r0.widthPixels     // Catch:{ all -> 0x014e }
            int r6 = com.facetec.sdk.ox.d.c()     // Catch:{ all -> 0x014e }
            r12 = 1643045861(0x61eee3e5, float:5.5084333E20)
            r8 = -1643045847(0xffffffff9e111c29, float:-7.6820595E-21)
            e(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x014e }
            boolean r0 = com.facetec.sdk.bh.c()     // Catch:{ all -> 0x014e }
            if (r0 == 0) goto L_0x0150
            com.facetec.sdk.k0 r0 = new com.facetec.sdk.k0     // Catch:{ all -> 0x014e }
            r4 = 17
            r0.<init>(r13, r4)     // Catch:{ all -> 0x014e }
            com.facetec.sdk.db.d(r0)     // Catch:{ all -> 0x014e }
            goto L_0x0150
        L_0x014e:
            r0 = move-exception
            goto L_0x0181
        L_0x0150:
            com.facetec.sdk.ao.a((android.content.Context) r13, (com.facetec.sdk.FaceTecSessionStatus) r14)     // Catch:{ all -> 0x014e }
            com.facetec.sdk.FaceTecSessionResult r0 = new com.facetec.sdk.FaceTecSessionResult     // Catch:{ all -> 0x014e }
            byte[][] r4 = r13.Q     // Catch:{ all -> 0x014e }
            byte[][] r6 = r13.f10014R     // Catch:{ all -> 0x014e }
            byte[] r7 = r13.f10013P     // Catch:{ all -> 0x014e }
            r0.<init>(r14, r4, r6, r7)     // Catch:{ all -> 0x014e }
            java.lang.String r4 = com.facetec.sdk.ch.f10491d     // Catch:{ all -> 0x014e }
            r0.b(r4)     // Catch:{ all -> 0x014e }
            java.lang.String r4 = "facetecsdk.signup.sessionResult"
            r2.putExtra(r4, r0)     // Catch:{ all -> 0x014e }
            com.facetec.sdk.FaceTecIDScanProcessor r4 = com.facetec.sdk.FaceTecSessionActivity.f9418i     // Catch:{ all -> 0x014e }
            if (r4 == 0) goto L_0x017e
            int r4 = aN     // Catch:{ all -> 0x006d }
            int r4 = r4 + 107
            int r4 = r4 % 128
            aS = r4     // Catch:{ all -> 0x006d }
            r13.R()     // Catch:{ all -> 0x014e }
            java.lang.String r4 = "facetecsdk.signup.idScanResult"
            com.facetec.sdk.FaceTecIDScanResult r6 = r13.az     // Catch:{ all -> 0x014e }
            r2.putExtra(r4, r6)     // Catch:{ all -> 0x014e }
        L_0x017e:
            r13.f9999B = r0     // Catch:{ all -> 0x014e }
            goto L_0x0184
        L_0x0181:
            com.facetec.sdk.C0493o.d(r0)     // Catch:{ all -> 0x006d }
        L_0x0184:
            com.facetec.sdk.FaceTecSessionActivity.f9417b = r5     // Catch:{ all -> 0x006d }
            com.facetec.sdk.FaceTecSessionActivity.f9418i = r5     // Catch:{ all -> 0x006d }
            r0 = -1
            r13.setResult(r0, r2)     // Catch:{ all -> 0x006d }
            r13.finish()     // Catch:{ all -> 0x006d }
            r13.N()     // Catch:{ all -> 0x006d }
            boolean r2 = r13.aj     // Catch:{ Exception -> 0x01a7 }
            if (r2 == 0) goto L_0x01ab
            int r2 = aS     // Catch:{ all -> 0x006d }
            int r4 = r2 + 43
            int r4 = r4 % 128
            aN = r4     // Catch:{ all -> 0x006d }
            if (r15 != 0) goto L_0x01ab
            int r2 = r2 + 73
            int r2 = r2 % 128
            aN = r2     // Catch:{ all -> 0x006d }
            goto L_0x01ac
        L_0x01a7:
            r15 = move-exception
            com.facetec.sdk.C0493o.d(r15)     // Catch:{ all -> 0x006d }
        L_0x01ab:
            r3 = 0
        L_0x01ac:
            com.facetec.sdk.FaceTecSessionStatus r15 = com.facetec.sdk.FaceTecSessionStatus.SESSION_UNSUCCESSFUL     // Catch:{ all -> 0x006d }
            if (r14 != r15) goto L_0x01c9
            com.facetec.sdk.FaceTecCustomization r14 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ all -> 0x006d }
            int r14 = r14.exitAnimationUnsuccessResourceID     // Catch:{ all -> 0x006d }
            if (r14 != r0) goto L_0x01c4
            if (r3 == 0) goto L_0x01c3
            int r14 = aN     // Catch:{ all -> 0x006d }
            int r14 = r14 + 31
            int r14 = r14 % 128
            aS = r14     // Catch:{ all -> 0x006d }
            int r14 = com.facetec.sdk.R.anim.facetec_fade_out     // Catch:{ all -> 0x006d }
            goto L_0x01c4
        L_0x01c3:
            r14 = 0
        L_0x01c4:
            r13.overridePendingTransition(r1, r14)     // Catch:{ all -> 0x006d }
            monitor-exit(r13)
            return
        L_0x01c9:
            com.facetec.sdk.FaceTecSessionStatus r15 = com.facetec.sdk.FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY     // Catch:{ all -> 0x006d }
            if (r14 != r15) goto L_0x01e6
            com.facetec.sdk.FaceTecCustomization r14 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ all -> 0x006d }
            int r14 = r14.exitAnimationSuccessResourceID     // Catch:{ all -> 0x006d }
            if (r14 != r0) goto L_0x01e1
            if (r3 == 0) goto L_0x01e0
            int r14 = aN     // Catch:{ all -> 0x006d }
            int r14 = r14 + 77
            int r14 = r14 % 128
            aS = r14     // Catch:{ all -> 0x006d }
            int r14 = com.facetec.sdk.R.anim.facetec_fade_out     // Catch:{ all -> 0x006d }
            goto L_0x01e1
        L_0x01e0:
            r14 = 0
        L_0x01e1:
            r13.overridePendingTransition(r1, r14)     // Catch:{ all -> 0x006d }
            monitor-exit(r13)
            return
        L_0x01e6:
            r13.overridePendingTransition(r1, r1)     // Catch:{ all -> 0x006d }
            monitor-exit(r13)
            return
        L_0x01eb:
            monitor-exit(r13)
            return
        L_0x01ed:
            monitor-exit(r13)     // Catch:{ all -> 0x006d }
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.b(com.facetec.sdk.FaceTecSessionStatus, com.facetec.sdk.FaceTecIDScanStatus):void");
    }

    public final void d(FaceTecSessionStatus faceTecSessionStatus) {
        int i6 = aS + 77;
        aN = i6 % 128;
        if (i6 % 2 == 0) {
            b(faceTecSessionStatus, (FaceTecIDScanStatus) null);
            aN = (aS + 23) % 128;
            return;
        }
        b(faceTecSessionStatus, (FaceTecIDScanStatus) null);
        throw null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(boolean z9) {
        C0491n nVar;
        aS = (aN + 77) % 128;
        if (bh.e()) {
            this.Q = cp.d(this, false);
            this.f10014R = cp.b(this, false);
            if (this.f10014R.length > 0) {
                this.f10005H = BitmapFactory.decodeByteArray(this.f10014R[0], 0, this.f10014R[0].length);
            }
        }
        try {
            if (bh.c()) {
                aN = (aS + 79) % 128;
                if (z9) {
                    FaceTecSessionResult faceTecSessionResult = new FaceTecSessionResult(FaceTecSessionStatus.SESSION_UNSUCCESSFUL, this.Q, this.f10014R, cp.q());
                    faceTecSessionResult.b(ch.f10491d);
                    C0491n nVar2 = this.f10029l;
                    if (nVar2 != null) {
                        nVar2.c(faceTecSessionResult, bh.f10061b);
                    }
                }
            }
        } catch (Exception unused) {
        }
        if (bh.c() && (nVar = this.f10029l) != null) {
            nVar.d();
        }
        if (this.f10023b != null) {
            this.f10023b.a();
            aS = (aN + 59) % 128;
        }
    }

    public final void a(String str) {
        int i6 = aN + 31;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            runOnUiThread(new C0492n0(this, str, 0));
            int i9 = 44 / 0;
        } else {
            runOnUiThread(new C0492n0(this, str, 0));
        }
        int i10 = aS + 17;
        aN = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        bf bfVar = objArr[0];
        int i6 = aN + 3;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            C0497q.d((Context) bfVar, C0469c.ID_FEEDBACK_SHOWN, (String) null, (Throwable) null);
            bfVar.V();
            int i9 = 14 / 0;
        } else {
            C0497q.d((Context) bfVar, C0469c.ID_FEEDBACK_SHOWN, (String) null, (Throwable) null);
            bfVar.V();
        }
        aN = (aS + 13) % 128;
        return null;
    }

    private void a(Runnable runnable) {
        C0496p0 p0Var;
        int i6 = aN + 49;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            C0497q.d((Context) this, C0469c.DEVELOPER_USED_ID_SCAN_CALLBACK, "succeed", (Throwable) null);
            p0Var = new C0496p0(this, runnable, 1);
        } else {
            C0497q.d((Context) this, C0469c.DEVELOPER_USED_ID_SCAN_CALLBACK, "succeed", (Throwable) null);
            p0Var = new C0496p0(this, runnable, 1);
        }
        runOnUiThread(p0Var);
        aS = (aN + 43) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(boolean z9, Runnable runnable) {
        int i6 = aN + 29;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        } else if (this.f10027i != null) {
            int i9 = aS + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
            aN = i9 % 128;
            if (i9 % 2 == 0) {
                this.f10027i.d(z9, this.ay, new C0496p0(this, runnable, 0));
            } else {
                this.f10027i.d(z9, this.ay, new C0496p0(this, runnable, 0));
                throw null;
            }
        }
    }

    private void a(bp bpVar, String str) {
        aN = (aS + 115) % 128;
        C0497q.d((Context) this, C0469c.DEVELOPER_USED_ID_SCAN_CALLBACK, "retry", (Throwable) null);
        boolean z9 = false;
        this.f10022Z = false;
        bn bnVar = this.f9998A;
        if (!bpVar.f10195c) {
            aS = (aN + HttpStatus.HTTP_SWITCHING_PROTOCOLS) % 128;
            z9 = true;
        }
        bnVar.f10169o = z9;
        bnVar.j = bpVar.f10194b;
        bnVar.f10163h = bpVar.f10196d;
        runOnUiThread(new G(this, bpVar, str, 5));
        aN = (aS + 27) % 128;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0026, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c(boolean r14) {
        /*
            r13 = this;
            r0 = 0
            r1 = 1
            r2 = 2
            monitor-enter(r13)
            int r3 = aS     // Catch:{ all -> 0x0022 }
            int r3 = r3 + 59
            int r4 = r3 % 128
            aN = r4     // Catch:{ all -> 0x0022 }
            int r3 = r3 % r2
            r5 = 0
            if (r3 != 0) goto L_0x0154
            boolean r3 = r13.av     // Catch:{ all -> 0x0022 }
            if (r3 == 0) goto L_0x0027
            com.facetec.sdk.bn r14 = r13.f9998A     // Catch:{ all -> 0x0022 }
            if (r14 == 0) goto L_0x0025
            int r4 = r4 + 69
            int r4 = r4 % 128
            aS = r4     // Catch:{ all -> 0x0022 }
            r14.g()     // Catch:{ all -> 0x0022 }
            goto L_0x0025
        L_0x0022:
            r14 = move-exception
            goto L_0x0157
        L_0x0025:
            monitor-exit(r13)
            return
        L_0x0027:
            boolean r3 = r13.f10016T     // Catch:{ all -> 0x0022 }
            if (r3 == 0) goto L_0x002d
            monitor-exit(r13)
            return
        L_0x002d:
            r13.f10016T = r1     // Catch:{ all -> 0x0022 }
            com.facetec.sdk.ah.d((boolean) r14)     // Catch:{ all -> 0x0022 }
            boolean r14 = r13.f10017U     // Catch:{ all -> 0x0022 }
            if (r14 == 0) goto L_0x0038
            monitor-exit(r13)
            return
        L_0x0038:
            boolean r14 = r13.av     // Catch:{ all -> 0x0022 }
            if (r14 != 0) goto L_0x0147
            boolean r14 = r13.j     // Catch:{ all -> 0x0022 }
            if (r14 == 0) goto L_0x0042
            goto L_0x0147
        L_0x0042:
            com.facetec.sdk.bg$d r14 = r13.a()     // Catch:{ all -> 0x0022 }
            com.facetec.sdk.bg$d r3 = com.facetec.sdk.bg.d.GRANTED     // Catch:{ all -> 0x0022 }
            if (r14 == r3) goto L_0x0068
            int r14 = aN     // Catch:{ all -> 0x0022 }
            int r14 = r14 + 93
            int r1 = r14 % 128
            aS = r1     // Catch:{ all -> 0x0022 }
            int r14 = r14 % r2
            if (r14 != 0) goto L_0x0061
            com.facetec.sdk.FaceTecSessionStatus r14 = com.facetec.sdk.FaceTecSessionStatus.CONTEXT_SWITCH     // Catch:{ all -> 0x0022 }
            r13.c((com.facetec.sdk.FaceTecSessionStatus) r14, (com.facetec.sdk.FaceTecIDScanStatus) r5)     // Catch:{ all -> 0x0022 }
            r14 = 31
            int r14 = r14 / r0
            goto L_0x0132
        L_0x005f:
            r14 = move-exception
            throw r14     // Catch:{ all -> 0x0022 }
        L_0x0061:
            com.facetec.sdk.FaceTecSessionStatus r14 = com.facetec.sdk.FaceTecSessionStatus.CONTEXT_SWITCH     // Catch:{ all -> 0x0022 }
            r13.c((com.facetec.sdk.FaceTecSessionStatus) r14, (com.facetec.sdk.FaceTecIDScanStatus) r5)     // Catch:{ all -> 0x0022 }
            goto L_0x0132
        L_0x0068:
            boolean r14 = r13.I()     // Catch:{ all -> 0x0022 }
            if (r14 == r1) goto L_0x0132
            int r14 = aN     // Catch:{ all -> 0x0022 }
            int r14 = r14 + 95
            int r3 = r14 % 128
            aS = r3     // Catch:{ all -> 0x0022 }
            int r14 = r14 % r2
            if (r14 != 0) goto L_0x00d7
            java.lang.Object[] r10 = new java.lang.Object[r2]     // Catch:{ all -> 0x0022 }
            r10[r0] = r13     // Catch:{ all -> 0x0022 }
            java.lang.Boolean r14 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0022 }
            r10[r1] = r14     // Catch:{ all -> 0x0022 }
            int r11 = com.facetec.sdk.gd.AnonymousClass6.b()     // Catch:{ all -> 0x0022 }
            java.lang.String r14 = "android.app.ActivityThread"
            java.lang.Class r14 = java.lang.Class.forName(r14)     // Catch:{ all -> 0x0022 }
            java.lang.String r1 = "currentApplication"
            java.lang.Class[] r2 = new java.lang.Class[r0]     // Catch:{ all -> 0x0022 }
            java.lang.reflect.Method r14 = r14.getMethod(r1, r2)     // Catch:{ all -> 0x0022 }
            java.lang.Object r14 = r14.invoke(r5, r5)     // Catch:{ all -> 0x0022 }
            android.content.Context r14 = (android.content.Context) r14     // Catch:{ all -> 0x0022 }
            android.content.res.Resources r14 = r14.getResources()     // Catch:{ all -> 0x0022 }
            android.content.res.Configuration r14 = r14.getConfiguration()     // Catch:{ all -> 0x0022 }
            int r7 = r14.orientation     // Catch:{ all -> 0x0022 }
            java.lang.String r14 = "android.app.ActivityThread"
            java.lang.Class r14 = java.lang.Class.forName(r14)     // Catch:{ all -> 0x0022 }
            java.lang.String r1 = "currentApplication"
            java.lang.Class[] r2 = new java.lang.Class[r0]     // Catch:{ all -> 0x0022 }
            java.lang.reflect.Method r14 = r14.getMethod(r1, r2)     // Catch:{ all -> 0x0022 }
            java.lang.Object r14 = r14.invoke(r5, r5)     // Catch:{ all -> 0x0022 }
            android.content.Context r14 = (android.content.Context) r14     // Catch:{ all -> 0x0022 }
            android.content.res.Resources r14 = r14.getResources()     // Catch:{ all -> 0x0022 }
            android.util.DisplayMetrics r14 = r14.getDisplayMetrics()     // Catch:{ all -> 0x0022 }
            int r9 = r14.widthPixels     // Catch:{ all -> 0x0022 }
            int r6 = com.facetec.sdk.ox.d.c()     // Catch:{ all -> 0x0022 }
            r12 = 1643045861(0x61eee3e5, float:5.5084333E20)
            r8 = -1643045847(0xffffffff9e111c29, float:-7.6820595E-21)
            e(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0022 }
            com.facetec.sdk.q$e r14 = com.facetec.sdk.C0497q.e.SESSION_CONTEXT_SWITCH     // Catch:{ all -> 0x0022 }
            r13.c((com.facetec.sdk.C0497q.e) r14)     // Catch:{ all -> 0x0022 }
        L_0x00d3:
            r13.j((boolean) r0)     // Catch:{ all -> 0x0022 }
            goto L_0x0132
        L_0x00d7:
            java.lang.Object[] r10 = new java.lang.Object[r2]     // Catch:{ all -> 0x0022 }
            r10[r0] = r13     // Catch:{ all -> 0x0022 }
            java.lang.Boolean r14 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0022 }
            r10[r1] = r14     // Catch:{ all -> 0x0022 }
            int r11 = com.facetec.sdk.gd.AnonymousClass6.b()     // Catch:{ all -> 0x0022 }
            java.lang.String r14 = "android.app.ActivityThread"
            java.lang.Class r14 = java.lang.Class.forName(r14)     // Catch:{ all -> 0x0022 }
            java.lang.String r1 = "currentApplication"
            java.lang.Class[] r2 = new java.lang.Class[r0]     // Catch:{ all -> 0x0022 }
            java.lang.reflect.Method r14 = r14.getMethod(r1, r2)     // Catch:{ all -> 0x0022 }
            java.lang.Object r14 = r14.invoke(r5, r5)     // Catch:{ all -> 0x0022 }
            android.content.Context r14 = (android.content.Context) r14     // Catch:{ all -> 0x0022 }
            android.content.res.Resources r14 = r14.getResources()     // Catch:{ all -> 0x0022 }
            android.content.res.Configuration r14 = r14.getConfiguration()     // Catch:{ all -> 0x0022 }
            int r7 = r14.orientation     // Catch:{ all -> 0x0022 }
            java.lang.String r14 = "android.app.ActivityThread"
            java.lang.Class r14 = java.lang.Class.forName(r14)     // Catch:{ all -> 0x0022 }
            java.lang.String r1 = "currentApplication"
            java.lang.Class[] r2 = new java.lang.Class[r0]     // Catch:{ all -> 0x0022 }
            java.lang.reflect.Method r14 = r14.getMethod(r1, r2)     // Catch:{ all -> 0x0022 }
            java.lang.Object r14 = r14.invoke(r5, r5)     // Catch:{ all -> 0x0022 }
            android.content.Context r14 = (android.content.Context) r14     // Catch:{ all -> 0x0022 }
            android.content.res.Resources r14 = r14.getResources()     // Catch:{ all -> 0x0022 }
            android.util.DisplayMetrics r14 = r14.getDisplayMetrics()     // Catch:{ all -> 0x0022 }
            int r9 = r14.widthPixels     // Catch:{ all -> 0x0022 }
            int r6 = com.facetec.sdk.ox.d.c()     // Catch:{ all -> 0x0022 }
            r12 = 1643045861(0x61eee3e5, float:5.5084333E20)
            r8 = -1643045847(0xffffffff9e111c29, float:-7.6820595E-21)
            e(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ all -> 0x0022 }
            com.facetec.sdk.q$e r14 = com.facetec.sdk.C0497q.e.SESSION_CONTEXT_SWITCH     // Catch:{ all -> 0x0022 }
            r13.c((com.facetec.sdk.C0497q.e) r14)     // Catch:{ all -> 0x0022 }
            goto L_0x00d3
        L_0x0132:
            com.facetec.sdk.c r14 = com.facetec.sdk.C0469c.NON_FATAL_ERROR     // Catch:{ all -> 0x0022 }
            com.facetec.sdk.FaceTecSessionStatus r0 = com.facetec.sdk.FaceTecSessionStatus.CONTEXT_SWITCH     // Catch:{ all -> 0x0022 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0022 }
            com.facetec.sdk.C0497q.d((android.content.Context) r13, (com.facetec.sdk.C0469c) r14, (java.lang.String) r0, (java.lang.Throwable) r5)     // Catch:{ all -> 0x0022 }
            int r14 = aS     // Catch:{ all -> 0x0022 }
            int r14 = r14 + 121
            int r14 = r14 % 128
            aN = r14     // Catch:{ all -> 0x0022 }
            monitor-exit(r13)
            return
        L_0x0147:
            com.facetec.sdk.c r14 = com.facetec.sdk.C0469c.NON_FATAL_ERROR     // Catch:{ all -> 0x0022 }
            com.facetec.sdk.FaceTecIDScanStatus r0 = com.facetec.sdk.FaceTecIDScanStatus.CONTEXT_SWITCH     // Catch:{ all -> 0x0022 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0022 }
            com.facetec.sdk.C0497q.d((android.content.Context) r13, (com.facetec.sdk.C0469c) r14, (java.lang.String) r0, (java.lang.Throwable) r5)     // Catch:{ all -> 0x0022 }
            monitor-exit(r13)
            return
        L_0x0154:
            throw r5     // Catch:{ all -> 0x0155 }
        L_0x0155:
            r14 = move-exception
            throw r14     // Catch:{ all -> 0x0022 }
        L_0x0157:
            monitor-exit(r13)     // Catch:{ all -> 0x0022 }
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.c(boolean):void");
    }

    private void d(int i6) {
        aS = (aN + 3) % 128;
        if (this.f10027i == null || isFinishing()) {
            int i9 = aN + 99;
            aS = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 55 / 0;
            }
        } else if (i6 == 0) {
            aa();
        } else {
            this.f10027i.e((Runnable) new C0486k0(this, 14), (long) i6);
        }
    }

    private static /* synthetic */ Object h(Object[] objArr) {
        bf bfVar = objArr[0];
        int i6 = aS + 1;
        aN = i6 % 128;
        Object[] objArr2 = new Object[1];
        if (i6 % 2 == 0) {
            objArr2[0] = bfVar;
            int b9 = gk.AnonymousClass1.b();
            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard, -1614597918, fa.AnonymousClass5.e(), objArr2, b9, 1614597919);
            aS = (aN + 13) % 128;
            return null;
        }
        objArr2[0] = bfVar;
        int b10 = gk.AnonymousClass1.b();
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboard, -1614597918, fa.AnonymousClass5.e(), objArr2, b10, 1614597919);
        throw null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ byte[] h(String str) {
        aS = (aN + 93) % 128;
        byte[] r7 = cp.r(str, this.f10042z, false, true, bh.j((Context) this).getBoolean(as.aa, false));
        int i6 = aN + 63;
        aS = i6 % 128;
        if (i6 % 2 != 0) {
            return r7;
        }
        throw null;
    }

    private void d(FaceTecIDScanNextStep faceTecIDScanNextStep, boolean z9, boolean z10) {
        Z();
        C0497q.f12657f = 0;
        this.aE = new dk(new C0504t0(this, z9, z10, faceTecIDScanNextStep));
        Timer timer = new Timer();
        this.aF = timer;
        timer.scheduleAtFixedRate(this.aE, 0, 1000);
        aS = (aN + 63) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ byte[] a(JSONObject jSONObject, String str) {
        aS = (aN + 119) % 128;
        boolean z9 = bh.j((Context) this).getBoolean(as.aa, false);
        byte[] s3 = cp.s(str, this.f10042z, jSONObject.toString(), z9);
        int i6 = aS + 93;
        aN = i6 % 128;
        if (i6 % 2 == 0) {
            return s3;
        }
        throw null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str, C0497q.e eVar) {
        int i6 = (aS + 65) % 128;
        aN = i6;
        ch chVar = this.f10051c;
        if (chVar != null) {
            int i9 = i6 + 21;
            aS = i9 % 128;
            if (i9 % 2 == 0) {
                chVar.f10498a.a();
                throw null;
            } else if (chVar.f10498a.a()) {
                chVar.f();
            }
        }
        C0491n nVar = this.f10029l;
        if (nVar != null) {
            nVar.b(str, eVar);
            aN = (aS + 3) % 128;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(String str, d dVar) {
        aN = (aS + 113) % 128;
        this.az.f9383c = str;
        byte[][] u9 = cp.u();
        byte[][] v9 = cp.v();
        FaceTecIDScanResult faceTecIDScanResult = this.az;
        if (u9 != null) {
            aS = (aN + 117) % 128;
            int i6 = 0;
            while (i6 < u9.length) {
                faceTecIDScanResult.f9384d.add(Base64.encodeToString(u9[i6], 2));
                i6++;
                aS = (aN + 69) % 128;
            }
        }
        FaceTecIDScanResult faceTecIDScanResult2 = this.az;
        if (v9 != null) {
            aS = (aN + 49) % 128;
            for (byte[] encodeToString : v9) {
                faceTecIDScanResult2.f9381a.add(Base64.encodeToString(encodeToString, 2));
            }
        }
        this.az.f9385e = dVar.getIdScanBytes(str);
    }

    private synchronized void e(FaceTecSessionStatus faceTecSessionStatus) {
        int i6 = aS + 35;
        aN = i6 % 128;
        if (i6 % 2 == 0) {
            c(faceTecSessionStatus, (FaceTecIDScanStatus) null);
            aS = (aN + 47) % 128;
        } else {
            c(faceTecSessionStatus, (FaceTecIDScanStatus) null);
            throw null;
        }
    }

    private void a(C0497q.e eVar, boolean z9) {
        aS = (aN + 83) % 128;
        if (bh.c()) {
            db.d(new C0490m0(this, eVar, ch.f10491d, this.f10042z, z9));
            int i6 = aS + 7;
            aN = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
        }
    }

    public final void e(FaceTecIDScanStatus faceTecIDScanStatus) {
        aS = (aN + 47) % 128;
        b(FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY, faceTecIDScanStatus);
        aS = (aN + 89) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        int i6 = aS;
        int i9 = i6 + 113;
        aN = i9 % 128;
        if (i9 % 2 == 0) {
            if (view != null) {
                aN = (i6 + 27) % 128;
                view.setVisibility(4);
            }
            this.at.setVisibility(4);
            return;
        }
        throw null;
    }

    private synchronized void c(FaceTecIDScanStatus faceTecIDScanStatus) {
        try {
            this.f10017U = true;
            this.f10019W = false;
            ch chVar = this.f10051c;
            if (chVar != null) {
                aS = (aN + 61) % 128;
                int a3 = bu.AnonymousClass1.a();
                int a7 = bu.AnonymousClass1.a();
                int b9 = at.b();
                ch.d(bu.AnonymousClass1.a(), a3, -332282558, a7, 332282567, b9, new Object[]{chVar});
                aN = (aS + 119) % 128;
            }
            e(faceTecIDScanStatus);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        int h5 = ey.h();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().navigation;
        int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().heightPixels;
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().navigation, i6, -1425154619, i9, new Object[]{this, faceTecIDScanNextStep}, h5, 1425154642);
    }

    public final void d(boolean z9) {
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().widthPixels;
        int e9 = fa.AnonymousClass5.e();
        int c9 = au.AnonymousClass3.c();
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboardHidden, e9, 1874719792, c9, new Object[]{this, Boolean.valueOf(z9)}, i6, -1874719775);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r2.f10027i != null) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (r2.f10027i != null) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void e(float r3) {
        /*
            r2 = this;
            int r0 = aN
            int r0 = r0 + 77
            int r1 = r0 % 128
            aS = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0015
            com.facetec.sdk.cu r0 = r2.f10027i
            r1 = 14
            int r1 = r1 / 0
            if (r0 == 0) goto L_0x001e
            goto L_0x0019
        L_0x0015:
            com.facetec.sdk.cu r0 = r2.f10027i
            if (r0 == 0) goto L_0x001e
        L_0x0019:
            com.facetec.sdk.cu r0 = r2.f10027i
            r0.d((float) r3)
        L_0x001e:
            int r3 = aN
            int r3 = r3 + 103
            int r3 = r3 % 128
            aS = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.e(float):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(bp bpVar, String str) {
        if (!ag()) {
            Object[] objArr = {this};
            int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenWidthDp;
            if (!(!((Boolean) e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().heightPixels, -14627108, fa.AnonymousClass5.e(), objArr, i6, 14627128)).booleanValue())) {
                this.f10027i.d(bpVar.f10195c, str, new C0502s0(this, 8));
            }
        } else if (!F()) {
            int i9 = aN + 59;
            aS = i9 % 128;
            if (i9 % 2 != 0) {
                if (ag()) {
                    aN = (aS + 13) % 128;
                    if (!this.f10012O.f10197a) {
                        this.f10012O.b((Runnable) new C0502s0(this, 7));
                        return;
                    }
                }
                int h5 = ey.h();
                int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboardHidden;
                int c9 = ox.d.c();
                e(gd.AnonymousClass23.d(), i10, -1387842014, c9, new Object[]{this}, h5, 1387842038);
                return;
            }
            ag();
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        if (r10.f10051c != null) goto L_0x001e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004e A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0062 A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0067 A[SYNTHETIC, Splitter:B:28:0x0067] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void c(com.facetec.sdk.FaceTecSessionStatus r11, com.facetec.sdk.FaceTecIDScanStatus r12) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            monitor-enter(r10)
            int r2 = aS     // Catch:{ all -> 0x0016 }
            int r3 = r2 + 29
            int r4 = r3 % 128
            aN = r4     // Catch:{ all -> 0x0016 }
            int r3 = r3 % 2
            if (r3 == 0) goto L_0x0018
            r10.f10019W = r0     // Catch:{ all -> 0x0016 }
            com.facetec.sdk.ch r3 = r10.f10051c     // Catch:{ all -> 0x0016 }
            if (r3 == 0) goto L_0x0047
            goto L_0x001e
        L_0x0016:
            r11 = move-exception
            goto L_0x008c
        L_0x0018:
            r10.f10019W = r0     // Catch:{ all -> 0x0016 }
            com.facetec.sdk.ch r3 = r10.f10051c     // Catch:{ all -> 0x0016 }
            if (r3 == 0) goto L_0x0047
        L_0x001e:
            int r2 = r2 + 23
            int r2 = r2 % 128
            aN = r2     // Catch:{ all -> 0x0016 }
            if (r12 != 0) goto L_0x0047
            com.facetec.sdk.ch r2 = r10.f10051c     // Catch:{ all -> 0x0016 }
            r2.f10500e = r1     // Catch:{ all -> 0x0016 }
            java.lang.Object[] r9 = new java.lang.Object[r1]     // Catch:{ all -> 0x0016 }
            r9[r0] = r2     // Catch:{ all -> 0x0016 }
            int r4 = com.facetec.sdk.bu.AnonymousClass1.a()     // Catch:{ all -> 0x0016 }
            int r6 = com.facetec.sdk.bu.AnonymousClass1.a()     // Catch:{ all -> 0x0016 }
            int r8 = com.facetec.sdk.at.b()     // Catch:{ all -> 0x0016 }
            int r3 = com.facetec.sdk.bu.AnonymousClass1.a()     // Catch:{ all -> 0x0016 }
            r5 = -332282558(0xffffffffec31c542, float:-8.596456E26)
            r7 = 332282567(0x13ce3ac7, float:5.205967E-27)
            com.facetec.sdk.ch.d(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0016 }
        L_0x0047:
            boolean r2 = r10.I()     // Catch:{ all -> 0x0016 }
            r2 = r2 ^ r1
            if (r2 == r1) goto L_0x005e
            int r2 = aS     // Catch:{ all -> 0x0016 }
            int r2 = r2 + 43
            int r2 = r2 % 128
            aN = r2     // Catch:{ all -> 0x0016 }
            com.facetec.sdk.FaceTecIDScanStatus r2 = com.facetec.sdk.FaceTecIDScanStatus.SKIPPED     // Catch:{ all -> 0x0016 }
            if (r12 == r2) goto L_0x005e
            r10.ab = r0     // Catch:{ all -> 0x0016 }
            monitor-exit(r10)
            return
        L_0x005e:
            boolean r2 = r10.av     // Catch:{ all -> 0x0016 }
            if (r2 == 0) goto L_0x0067
            r10.e((com.facetec.sdk.FaceTecIDScanStatus) r12)     // Catch:{ all -> 0x0016 }
            monitor-exit(r10)
            return
        L_0x0067:
            r10.f10017U = r1     // Catch:{ all -> 0x0016 }
            r10.f10019W = r0     // Catch:{ all -> 0x0016 }
            com.facetec.sdk.FaceTecIDScanStatus r0 = com.facetec.sdk.FaceTecIDScanStatus.SKIPPED     // Catch:{ all -> 0x0016 }
            if (r12 != r0) goto L_0x0087
            int r0 = aS     // Catch:{ all -> 0x0016 }
            int r0 = r0 + 95
            int r1 = r0 % 128
            aN = r1     // Catch:{ all -> 0x0016 }
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0080
            r10.b((com.facetec.sdk.FaceTecSessionStatus) r11, (com.facetec.sdk.FaceTecIDScanStatus) r12)     // Catch:{ all -> 0x0016 }
            monitor-exit(r10)
            return
        L_0x0080:
            r10.b((com.facetec.sdk.FaceTecSessionStatus) r11, (com.facetec.sdk.FaceTecIDScanStatus) r12)     // Catch:{ all -> 0x0016 }
            r11 = 0
            throw r11     // Catch:{ all -> 0x0085 }
        L_0x0085:
            r11 = move-exception
            throw r11     // Catch:{ all -> 0x0016 }
        L_0x0087:
            r10.d((com.facetec.sdk.FaceTecSessionStatus) r11)     // Catch:{ all -> 0x0016 }
            monitor-exit(r10)
            return
        L_0x008c:
            monitor-exit(r10)     // Catch:{ all -> 0x0016 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.c(com.facetec.sdk.FaceTecSessionStatus, com.facetec.sdk.FaceTecIDScanStatus):void");
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        aS = (aN + 91) % 128;
        objArr[0].a(objArr[1]);
        int i6 = aS + 69;
        aN = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private void e(FaceTecIDScanNextStep faceTecIDScanNextStep, boolean z9) {
        ch chVar = this.f10051c;
        if (chVar != null) {
            chVar.b();
            U();
            if (this.f10023b != null) {
                int i6 = aS + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
                aN = i6 % 128;
                if (i6 % 2 == 0) {
                    if (getFragmentManager().findFragmentByTag("FaceScan") != null) {
                        getFragmentManager().beginTransaction().remove(this.f10023b).commitAllowingStateLoss();
                    }
                    this.f10023b = null;
                } else {
                    getFragmentManager().findFragmentByTag("FaceScan");
                    throw null;
                }
            }
            if (this.f9998A == null) {
                this.f9998A = bn.b(false, this.j);
            }
            if (!this.j) {
                this.f9999B = new FaceTecSessionResult(this.f9999B.getStatus(), this.Q, this.f10014R, this.f10013P);
                if (this.f10004G == e.FACESCAN_SESSION_STARTED) {
                    int i9 = aN + 23;
                    aS = i9 % 128;
                    int i10 = i9 % 2;
                    this.f10051c.b(true);
                }
            }
            this.f10000C = faceTecIDScanNextStep;
            this.f9998A.a(z9);
            this.f9998A.b(this.f10030m);
            int i11 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().keyboardHidden;
            int h5 = ey.h();
            int layoutDirection = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().getLayoutDirection();
            e(au.AnonymousClass3.c(), h5, 913940320, layoutDirection, new Object[]{this}, i11, -913940307);
        }
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        boolean z9;
        bf bfVar = objArr[0];
        C0469c cVar = C0469c.SEVERE_ERROR;
        StringBuilder sb = new StringBuilder();
        FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR;
        sb.append(faceTecSessionStatus);
        sb.append(": ");
        sb.append(objArr[1]);
        String obj = sb.toString();
        if (!ah.f9633a) {
            aS = (aN + 21) % 128;
            z9 = true;
        } else {
            aN = (aS + 97) % 128;
            z9 = false;
        }
        C0497q.d(bfVar, (Throwable) null, cVar, obj, z9, faceTecSessionStatus.ordinal());
        bfVar.c(faceTecSessionStatus, (FaceTecIDScanStatus) null);
        int i6 = aS + 45;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 23 / 0;
        }
        return null;
    }

    public final void b(String str) {
        String str2;
        int i6 = (aS + 63) % 128;
        aN = i6;
        if (str != null) {
            aS = (i6 + 5) % 128;
            str2 = str;
        } else {
            aS = (i6 + 23) % 128;
            str2 = "";
        }
        if (this.av) {
            Throwable th = new Throwable(str2);
            C0469c cVar = C0469c.UNEXPECTED_EARLY_EXIT_IDSCAN;
            String concat = "IDScan Camera Error: ".concat(String.valueOf(str));
            FaceTecIDScanStatus faceTecIDScanStatus = FaceTecIDScanStatus.CAMERA_ERROR;
            C0497q.d(this, th, cVar, concat, false, faceTecIDScanStatus.ordinal());
            e(faceTecIDScanStatus);
            int i9 = aS + 57;
            aN = i9 % 128;
            if (i9 % 2 != 0) {
                throw null;
            }
            return;
        }
        Throwable th2 = new Throwable(str2);
        C0469c cVar2 = C0469c.UNEXPECTED_EARLY_EXIT_FACESCAN;
        String concat2 = "FaceScan Camera Error: ".concat(String.valueOf(str));
        FaceTecSessionStatus faceTecSessionStatus = FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE;
        C0497q.d(this, th2, cVar2, concat2, true, faceTecSessionStatus.ordinal());
        c(faceTecSessionStatus, (FaceTecIDScanStatus) null);
    }

    public final void c(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        C0497q.d((Context) this, C0469c.DEVELOPER_USED_FACESCAN_CALLBACK, "succeed", (Throwable) null);
        if (FaceTecSDK.f9398a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
            du.a(this, du.d.SUCCESS);
        } else if (!du.f10948a) {
            aN = (aS + 109) % 128;
            SharedPreferences.Editor edit = du.f10952e.edit();
            edit.putBoolean("facetecMoveCloserSoundHasBeenPlayed", true);
            edit.apply();
        }
        if (FaceTecSessionActivity.f9418i != null) {
            this.aa = true;
            aS = (aN + 31) % 128;
        }
        runOnUiThread(new C0484j0(this, faceTecIDScanNextStep, 0));
        int i6 = aS + 73;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 74 / 0;
        }
    }

    public final void b(float f9) {
        aS = (aN + 43) % 128;
        runOnUiThread(new C0498q0(this, f9));
        aN = (aS + 59) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(C0497q.e eVar, String str, String str2, boolean z9) {
        int i6 = (aN + 47) % 128;
        aS = i6;
        C0491n nVar = this.f10029l;
        if (nVar != null) {
            aN = (i6 + 111) % 128;
            nVar.d(eVar, str, str2, this.j, z9);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0062, code lost:
        if (r4.optInt(com.facetec.sdk.cy.f10729d) == 1) goto L_0x0064;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(java.lang.String r4, com.facetec.sdk.FaceTecIDScanNextStep r5) {
        /*
            r3 = this;
            r0 = 0
            java.lang.String r4 = com.facetec.sdk.cp.U(r4, r0)
            boolean r1 = r4.isEmpty()
            if (r1 == 0) goto L_0x001d
            int r4 = aS
            int r4 = r4 + 79
            int r4 = r4 % 128
            aN = r4
            com.facetec.sdk.c r4 = com.facetec.sdk.C0469c.SCAN_RESULT_BLOB_DECODE_ERROR
            r5 = 0
            com.facetec.sdk.C0497q.d((android.content.Context) r3, (com.facetec.sdk.C0469c) r4, (java.lang.String) r5, (java.lang.Throwable) r5)
            r3.y()
            return r0
        L_0x001d:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0075 }
            r1.<init>(r4)     // Catch:{ JSONException -> 0x0075 }
            java.lang.String r4 = "success"
            boolean r4 = r1.optBoolean(r4, r0)     // Catch:{ JSONException -> 0x0075 }
            r2 = 1
            if (r4 == 0) goto L_0x003f
            int r4 = aS
            int r4 = r4 + 53
            int r1 = r4 % 128
            aN = r1
            int r4 = r4 % 2
            if (r4 == 0) goto L_0x003b
            r3.c((com.facetec.sdk.FaceTecIDScanNextStep) r5)     // Catch:{ JSONException -> 0x0075 }
            return r0
        L_0x003b:
            r3.c((com.facetec.sdk.FaceTecIDScanNextStep) r5)     // Catch:{ JSONException -> 0x0075 }
            return r2
        L_0x003f:
            java.lang.String r4 = com.facetec.sdk.cy.f10728b     // Catch:{ JSONException -> 0x0075 }
            org.json.JSONObject r4 = r1.optJSONObject(r4)     // Catch:{ JSONException -> 0x0075 }
            if (r4 == 0) goto L_0x006f
            int r5 = aN
            int r5 = r5 + 63
            int r1 = r5 % 128
            aS = r1
            int r5 = r5 % 2
            if (r5 != 0) goto L_0x005c
            java.lang.String r5 = com.facetec.sdk.cy.f10729d     // Catch:{ JSONException -> 0x0075 }
            int r4 = r4.optInt(r5)     // Catch:{ JSONException -> 0x0075 }
            if (r4 != r2) goto L_0x006f
            goto L_0x0064
        L_0x005c:
            java.lang.String r5 = com.facetec.sdk.cy.f10729d     // Catch:{ JSONException -> 0x0075 }
            int r4 = r4.optInt(r5)     // Catch:{ JSONException -> 0x0075 }
            if (r4 != r2) goto L_0x006f
        L_0x0064:
            boolean r4 = r3.aH     // Catch:{ JSONException -> 0x0075 }
            if (r4 != 0) goto L_0x006f
            com.facetec.sdk.da r4 = com.facetec.sdk.da.BLURRY_ONLY     // Catch:{ JSONException -> 0x0075 }
            r3.f10007J = r4     // Catch:{ JSONException -> 0x0075 }
            r3.aH = r2     // Catch:{ JSONException -> 0x0075 }
            goto L_0x0071
        L_0x006f:
            r3.aH = r0     // Catch:{ JSONException -> 0x0075 }
        L_0x0071:
            r3.y()     // Catch:{ JSONException -> 0x0075 }
            return r0
        L_0x0075:
            r3.y()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.b(java.lang.String, com.facetec.sdk.FaceTecIDScanNextStep):boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        Object[] objArr = {this, faceTecIDScanNextStep};
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().navigationHidden;
        e(gd.AnonymousClass23.d(), by.AnonymousClass5.e(), -1646719654, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp, objArr, i6, 1646719656);
    }

    public final void e(int i6) {
        int c9 = ox.d.c();
        int e9 = fa.AnonymousClass5.e();
        int h5 = ey.h();
        e(gk.AnonymousClass1.b(), e9, -2106554964, h5, new Object[]{this, Integer.valueOf(i6)}, c9, 2106554968);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Runnable runnable) {
        if (!F() && runnable != null) {
            int i6 = aS + 59;
            aN = i6 % 128;
            if (i6 % 2 != 0) {
                runnable.run();
                int i9 = 43 / 0;
            } else {
                runnable.run();
            }
            aS = (aN + 23) % 128;
        }
    }

    private void e(boolean z9) {
        Object[] objArr = {this, Boolean.valueOf(z9)};
        int b9 = gd.AnonymousClass6.b();
        e(ox.d.c(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().orientation, -1643045847, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getDisplayMetrics().widthPixels, objArr, b9, 1643045861);
    }

    public final void e(String str) {
        int c9 = ox.d.c();
        int h5 = ey.h();
        int a3 = pe.c.a();
        e(pe.c.a(), h5, -1761426436, a3, new Object[]{this, str}, c9, 1761426443);
    }

    public final void c(JSONObject jSONObject) {
        aS = (aN + 3) % 128;
        d(0);
        cu.e eVar = cu.e.USER_CONFIRMED_INFO;
        this.aL = eVar;
        this.f10027i = cu.a(true, eVar);
        getFragmentManager().beginTransaction().setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).add(this.aq, this.f10027i, "Results").commitAllowingStateLoss();
        c((d) new C0506u0(this, jSONObject));
        int i6 = aS + 1;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0040, code lost:
        if (r6.f10027i != null) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0045, code lost:
        if (r6.f10027i != null) goto L_0x0047;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void b(boolean r7, boolean r8, com.facetec.sdk.FaceTecIDScanNextStep r9) {
        /*
            r6 = this;
            boolean r0 = com.facetec.sdk.C0497q.f12652a
            boolean r1 = com.facetec.sdk.bd.f9989c
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0020
            int r1 = aN
            int r1 = r1 + 41
            int r5 = r1 % 128
            aS = r5
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x001f
            if (r0 == 0) goto L_0x001d
            boolean r0 = com.facetec.sdk.C0497q.f12658g
            if (r0 == 0) goto L_0x001d
            r0 = 1
            goto L_0x0020
        L_0x001d:
            r0 = 0
            goto L_0x0020
        L_0x001f:
            throw r2
        L_0x0020:
            r1 = 300(0x12c, float:4.2E-43)
            if (r0 != 0) goto L_0x002d
            int r0 = com.facetec.sdk.C0497q.f12657f
            if (r0 < r1) goto L_0x0029
            goto L_0x002d
        L_0x0029:
            int r0 = r0 + r3
            com.facetec.sdk.C0497q.f12657f = r0
            return
        L_0x002d:
            if (r7 == 0) goto L_0x0092
            int r7 = aN
            int r7 = r7 + 39
            int r0 = r7 % 128
            aS = r0
            int r7 = r7 % 2
            if (r7 != 0) goto L_0x0043
            com.facetec.sdk.cu r7 = r6.f10027i
            r0 = 70
            int r0 = r0 / r4
            if (r7 == 0) goto L_0x00b7
            goto L_0x0047
        L_0x0043:
            com.facetec.sdk.cu r7 = r6.f10027i
            if (r7 == 0) goto L_0x00b7
        L_0x0047:
            int r7 = com.facetec.sdk.C0497q.f12657f
            if (r7 < r1) goto L_0x0050
            java.lang.String r0 = "f"
            com.facetec.sdk.C0497q.e((android.content.Context) r6, (java.lang.String) r0, (int) r7)
        L_0x0050:
            if (r8 == 0) goto L_0x0084
            int r7 = aS
            int r7 = r7 + 121
            int r7 = r7 % 128
            aN = r7
            boolean r7 = r6.F()
            if (r7 != 0) goto L_0x006d
            com.facetec.sdk.cu r7 = r6.f10027i
            com.facetec.sdk.s0 r8 = new com.facetec.sdk.s0
            r9 = 14
            r8.<init>(r6, r9)
            r7.d(r4, r2, r8)
            goto L_0x00b7
        L_0x006d:
            int r7 = aN
            int r7 = r7 + 37
            int r8 = r7 % 128
            aS = r8
            int r7 = r7 % 2
            if (r7 != 0) goto L_0x0080
            r6.Z()
            r7 = 23
            int r7 = r7 / r4
            goto L_0x0083
        L_0x0080:
            r6.Z()
        L_0x0083:
            return
        L_0x0084:
            com.facetec.sdk.cu r7 = r6.f10027i
            java.lang.String r8 = com.facetec.sdk.FaceTecCustomization.overrideResultScreenSuccessMessage
            com.facetec.sdk.j0 r0 = new com.facetec.sdk.j0
            r1 = 1
            r0.<init>(r6, r9, r1)
            r7.d(r3, r8, r0)
            goto L_0x00b7
        L_0x0092:
            int r7 = com.facetec.sdk.C0497q.f12657f
            if (r7 < r1) goto L_0x009b
            java.lang.String r8 = "i"
            com.facetec.sdk.C0497q.e((android.content.Context) r6, (java.lang.String) r8, (int) r7)
        L_0x009b:
            com.facetec.sdk.a r7 = r6.f10015S
            if (r7 != 0) goto L_0x00ae
            com.facetec.sdk.cu r7 = r6.f10027i
            if (r7 != 0) goto L_0x00a4
            goto L_0x00ae
        L_0x00a4:
            com.facetec.sdk.k0 r7 = new com.facetec.sdk.k0
            r8 = 0
            r7.<init>(r6, r8)
            r6.a((java.lang.Runnable) r7)
            goto L_0x00b7
        L_0x00ae:
            com.facetec.sdk.FaceTecIDScanResult r7 = r6.az
            com.facetec.sdk.FaceTecIDScanStatus r7 = r7.getStatus()
            r6.e((com.facetec.sdk.FaceTecIDScanStatus) r7)
        L_0x00b7:
            r6.Z()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bf.b(boolean, boolean, com.facetec.sdk.FaceTecIDScanNextStep):void");
    }

    private void c(d dVar) {
        String obj = UUID.randomUUID().toString();
        this.az = new FaceTecIDScanResult(FaceTecIDScanStatus.SUCCESS);
        db.d(new G(this, obj, dVar, 4)).c(new C0502s0(this, 2));
        int i6 = aN + 89;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(boolean z9, String str) {
        aN = (aS + 63) % 128;
        this.f10027i.c(z9, z9, str, new C0500r0(this, z9, 0));
        int i6 = aS + 9;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    private void c(C0497q.e eVar) {
        int i6 = aS + 87;
        aN = i6 % 128;
        if (i6 % 2 != 0) {
            bh.c();
            throw null;
        } else if (bh.c()) {
            db.d(new G(this, ch.f10491d, eVar, 3));
            aS = (aN + 125) % 128;
        }
    }

    public final boolean c(String str) {
        Object[] objArr = {this, str};
        int c9 = ox.d.c();
        return ((Boolean) e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().screenWidthDp, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode, -1366196779, fa.AnonymousClass5.e(), objArr, c9, 1366196798)).booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ byte[] b(boolean z9, String str) {
        int i6 = aN + 63;
        aS = i6 % 128;
        if (i6 % 2 == 0) {
            return cp.r(str, this.f10042z, z9, true, bh.j((Context) this).getBoolean(as.aa, false));
        }
        return cp.r(str, this.f10042z, z9, false, bh.j((Context) this).getBoolean(as.aa, false));
    }

    private void b(boolean z9) {
        int b9 = al.b();
        int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().smallestScreenWidthDp;
        int c9 = au.AnonymousClass3.c();
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke((Object) null, (Object[]) null)).getResources().getConfiguration().uiMode, i6, -2026569841, c9, new Object[]{this, Boolean.valueOf(z9)}, b9, 2026569863);
    }
}
