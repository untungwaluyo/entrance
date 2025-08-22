package com.facetec.sdk;

import K.e;
import Y.k;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.ae;
import com.facetec.sdk.aq;
import com.facetec.sdk.ch;
import com.facetec.sdk.cr;
import com.facetec.sdk.du;
import com.facetec.sdk.fa;
import com.facetec.sdk.fd;
import com.facetec.sdk.ff;
import com.facetec.sdk.fm;
import com.facetec.sdk.gb;
import com.facetec.sdk.gd;
import com.facetec.sdk.gg;
import com.facetec.sdk.om;
import com.facetec.sdk.ox;
import com.facetec.sdk.ps;
import com.facetec.sdk.qc;
import com.facetec.sdk.qj;
import java.lang.reflect.Method;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public final class ay extends aq {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: A  reason: collision with root package name */
    private static char[] f9872A;

    /* renamed from: E  reason: collision with root package name */
    private static int f9873E = 1;

    /* renamed from: F  reason: collision with root package name */
    private static int f9874F = 0;

    /* renamed from: G  reason: collision with root package name */
    private static int f9875G;

    /* renamed from: H  reason: collision with root package name */
    private static int f9876H = 0;

    /* renamed from: I  reason: collision with root package name */
    private static char f9877I;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f9878d = false;

    /* renamed from: B  reason: collision with root package name */
    private boolean f9879B = false;

    /* renamed from: C  reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f9880C = new ViewTreeObserver.OnGlobalLayoutListener() {
        public final void onGlobalLayout() {
            ay.e(ay.this);
            if (!ay.b(ay.this)) {
                ((Boolean) ay.a(-988993929, om.AnonymousClass5.e(), 988993930, new Object[]{ay.this}, ac.a(), fd.a.a(), rc.a())).getClass();
                float a3 = di.a();
                float e9 = di.e();
                int j = pl.j();
                int d9 = gd.AnonymousClass9.d();
                int intValue = ((Integer) di.c(pl.j(), -522567958, j, 522567998, new Object[0], qj.a.e(), d9)).intValue();
                int d10 = (int) (ba.d(35) * e9 * a3);
                float f9 = ((float) intValue) / 2.0f;
                int round = Math.round(f9);
                int round2 = Math.round(f9);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ay.this.f9885e.getLayoutParams();
                layoutParams.setMargins(round, round, 0, 0);
                layoutParams.setMarginStart(round);
                layoutParams.setMarginEnd(round);
                ay.this.f9885e.setLayoutParams(layoutParams);
                ay.this.f9885e.setPadding(round2, round2, round2, round2);
                ay.this.f9885e.getLayoutParams().height = d10;
                ay.this.f9885e.getLayoutParams().width = d10;
                ay.this.f9885e.requestLayout();
            }
        }
    };

    /* renamed from: D  reason: collision with root package name */
    private final Runnable f9881D = new Q(this, 7);

    /* renamed from: a  reason: collision with root package name */
    private TextView f9882a;

    /* renamed from: b  reason: collision with root package name */
    private LinearLayout f9883b;

    /* renamed from: c  reason: collision with root package name */
    co f9884c;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f9885e;

    /* renamed from: f  reason: collision with root package name */
    private cr f9886f;

    /* renamed from: g  reason: collision with root package name */
    private a f9887g;

    /* renamed from: h  reason: collision with root package name */
    private View f9888h;

    /* renamed from: i  reason: collision with root package name */
    private cx f9889i;
    private boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    private Handler f9890k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f9891l = false;

    /* renamed from: m  reason: collision with root package name */
    private FrameLayout f9892m;

    /* renamed from: n  reason: collision with root package name */
    private Handler f9893n;

    /* renamed from: o  reason: collision with root package name */
    private Handler f9894o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f9895p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f9896q = false;

    /* renamed from: r  reason: collision with root package name */
    private cm f9897r = null;

    /* renamed from: s  reason: collision with root package name */
    private boolean f9898s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f9899t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f9900u = false;

    /* renamed from: v  reason: collision with root package name */
    private Handler f9901v;

    /* renamed from: w  reason: collision with root package name */
    private final int f9902w = ((int) ba.d(12));
    private boolean x = false;

    /* renamed from: y  reason: collision with root package name */
    private Semaphore f9903y;

    /* renamed from: z  reason: collision with root package name */
    private final ch.d f9904z = new N(this, 0);

    /* renamed from: com.facetec.sdk.ay$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f9905b;

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ int[] f9906d;

        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|(2:1|2)|3|(2:5|6)|7|9|10|(2:11|12)|13|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004e */
        static {
            /*
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation[] r0 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9906d = r0
                r1 = 1
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r2 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f9906d     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r3 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f9906d     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r3 = f9906d     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.DISABLED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r5 = 4
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.facetec.sdk.FaceTecSecurityWatermarkImage[] r3 = com.facetec.sdk.FaceTecSecurityWatermarkImage.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f9905b = r3
                com.facetec.sdk.FaceTecSecurityWatermarkImage r4 = com.facetec.sdk.FaceTecSecurityWatermarkImage.FACETEC_ZOOM     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = f9905b     // Catch:{ NoSuchFieldError -> 0x004e }
                com.facetec.sdk.FaceTecSecurityWatermarkImage r3 = com.facetec.sdk.FaceTecSecurityWatermarkImage.FACETEC     // Catch:{ NoSuchFieldError -> 0x004e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f9905b     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.facetec.sdk.FaceTecSecurityWatermarkImage r1 = com.facetec.sdk.FaceTecSecurityWatermarkImage.FACETEC_POWERED_BY     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.AnonymousClass3.<clinit>():void");
        }
    }

    public class a implements ch.a {

        /* renamed from: b  reason: collision with root package name */
        public static int f9908b;

        /* renamed from: d  reason: collision with root package name */
        public static int f9909d;

        public a() {
        }

        public static int c() {
            int i6 = f9908b;
            int i9 = i6 % 5815155;
            f9908b = i6 + 1;
            if (i9 != 0) {
                return f9909d;
            }
            int myUid = Process.myUid();
            f9909d = myUid;
            return myUid;
        }

        public final void a(cm cmVar, ci ciVar) {
            ay.c(ay.this, cmVar, ciVar);
        }

        public final void b() {
            ay.c(ay.this);
            ay.a(-893286283, op.d(), 893286288, new Object[]{ay.this}, op.d(), fe.b(), ae.a.a());
        }

        public final void d() {
            ay.c(ay.this);
            ay.g(ay.this);
        }

        public final void e() {
            ay.c(ay.this);
            ay.a(1841465096, gq.e(), -1841465092, new Object[]{ay.this}, gg.AnonymousClass3.b(), rc.a(), fe.b());
        }

        public final void a() {
            ay.c(ay.this);
            ay.d(ay.this);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$e(byte r7, int r8, short r9) {
        /*
            byte[] r0 = $$c
            int r9 = r9 + 4
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r7 = r7 * 3
            int r7 = r7 + 65
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r3 = r0
            r4 = 0
            r0 = r9
            goto L_0x002f
        L_0x0015:
            r3 = 0
        L_0x0016:
            r6 = r9
            r9 = r7
            r7 = r6
            int r4 = r3 + 1
            byte r5 = (byte) r9
            int r7 = r7 + 1
            r1[r3] = r5
            if (r4 != r8) goto L_0x0028
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L_0x0028:
            byte r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r0
            r0 = r6
        L_0x002f:
            int r7 = -r7
            int r7 = r7 + r0
            r0 = r3
            r3 = r4
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.$$e(byte, int, short):java.lang.String");
    }

    static {
        init$1();
        init$0();
        f9875G = 1;
        e();
        f9875G = (f9874F + 29) % 128;
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void J(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 4
            int r6 = r6 + 4
            int r7 = r7 * 2
            int r7 = r7 + 97
            int r8 = r8 * 2
            int r0 = 1 - r8
            byte[] r1 = $$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L_0x0019
            r7 = r6
            r3 = r8
            r4 = 0
            goto L_0x0031
        L_0x0019:
            r3 = 0
        L_0x001a:
            r5 = r7
            r7 = r6
            r6 = r5
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L_0x002c
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L_0x002c:
            byte r3 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r5
        L_0x0031:
            int r3 = -r3
            int r6 = r6 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L_0x001a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.J(byte, short, int, java.lang.Object[]):void");
    }

    private static void K(byte b9, int i6, String str, Object[] objArr) {
        Object obj;
        int i9;
        int i10 = i6;
        Class<Object> cls = Object.class;
        if (str != null) {
            obj = str.toCharArray();
            $11 = ($10 + 25) % 128;
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hc hcVar = new hc();
        char[] cArr2 = f9872A;
        char c9 = '0';
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                    Object c10 = jf.c(-1292548554);
                    if (c10 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = (byte) b10;
                        c10 = jf.c(23 - ((Process.getThreadPriority(0) + 20) >> 6), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 32491), AndroidCharacter.getMirror(c9) + 1994, 1651376664, false, $$e(b10, b11, (byte) (b11 - 1)), new Class[]{Integer.TYPE});
                    }
                    cArr3[i11] = ((Character) ((Method) c10).invoke((Object) null, objArr2)).charValue();
                    i11++;
                    c9 = '0';
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(f9877I)};
        Object c11 = jf.c(-1292548554);
        if (c11 == null) {
            byte b12 = (byte) 0;
            byte b13 = (byte) b12;
            c11 = jf.c(22 - MotionEvent.axisFromString(""), (char) ((ViewConfiguration.getTapTimeout() >> 16) + 32492), ExpandableListView.getPackedPositionChild(0) + 2043, 1651376664, false, $$e(b12, b13, (byte) (b13 - 1)), new Class[]{Integer.TYPE});
        }
        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr3)).charValue();
        char[] cArr4 = new char[i10];
        if (i10 % 2 != 0) {
            i9 = i10 - 1;
            cArr4[i9] = (char) (cArr[i9] - b9);
        } else {
            i9 = i10;
        }
        if (i9 > 1) {
            hcVar.f11792a = 0;
            $11 = ($10 + 113) % 128;
            while (true) {
                int i12 = hcVar.f11792a;
                if (i12 >= i9) {
                    break;
                }
                char c12 = cArr[i12];
                hcVar.f11796e = c12;
                char c13 = cArr[i12 + 1];
                hcVar.f11795d = c13;
                if (c12 == c13) {
                    cArr4[i12] = (char) (c12 - b9);
                    cArr4[i12 + 1] = (char) (c13 - b9);
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = hcVar;
                    objArr4[11] = Integer.valueOf(charValue);
                    objArr4[10] = hcVar;
                    objArr4[9] = hcVar;
                    objArr4[8] = Integer.valueOf(charValue);
                    objArr4[7] = hcVar;
                    objArr4[6] = hcVar;
                    objArr4[5] = Integer.valueOf(charValue);
                    objArr4[4] = hcVar;
                    objArr4[3] = hcVar;
                    objArr4[2] = Integer.valueOf(charValue);
                    objArr4[1] = hcVar;
                    objArr4[0] = hcVar;
                    Object c14 = jf.c(-732887385);
                    if (c14 == null) {
                        int i13 = (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 23;
                        Class cls2 = Integer.TYPE;
                        c14 = jf.c(i13, (char) (View.getDefaultSize(0, 0) + 6432), TextUtils.lastIndexOf("", '0', 0) + 25, 80364169, false, "C", new Class[]{cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls});
                    }
                    int intValue = ((Integer) ((Method) c14).invoke((Object) null, objArr4)).intValue();
                    int i14 = hcVar.f11797h;
                    if (intValue == i14) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = hcVar;
                        objArr5[9] = Integer.valueOf(charValue);
                        objArr5[8] = hcVar;
                        objArr5[7] = Integer.valueOf(charValue);
                        objArr5[6] = Integer.valueOf(charValue);
                        objArr5[5] = hcVar;
                        objArr5[4] = hcVar;
                        objArr5[3] = Integer.valueOf(charValue);
                        objArr5[2] = Integer.valueOf(charValue);
                        objArr5[1] = hcVar;
                        objArr5[0] = hcVar;
                        Object c15 = jf.c(-2060413198);
                        if (c15 == null) {
                            Class cls3 = Integer.TYPE;
                            c15 = jf.c(KeyEvent.getDeadChar(0, 0) + 23, (char) (View.resolveSizeAndState(0, 0, 0) + 61572), 3373 - (ViewConfiguration.getLongPressTimeout() >> 16), 1437323996, false, "z", new Class[]{cls, cls, cls3, cls3, cls, cls, cls3, cls3, cls, cls3, cls});
                        }
                        int intValue2 = ((Integer) ((Method) c15).invoke((Object) null, objArr5)).intValue();
                        int i15 = (hcVar.f11794c * charValue) + hcVar.f11797h;
                        int i16 = hcVar.f11792a;
                        cArr4[i16] = cArr2[intValue2];
                        cArr4[i16 + 1] = cArr2[i15];
                    } else {
                        int i17 = hcVar.f11793b;
                        int i18 = hcVar.f11794c;
                        if (i17 == i18) {
                            int i19 = ((hcVar.f11798i + charValue) - 1) % charValue;
                            hcVar.f11798i = i19;
                            int i20 = ((i14 + charValue) - 1) % charValue;
                            hcVar.f11797h = i20;
                            int i21 = (i18 * charValue) + i20;
                            int i22 = hcVar.f11792a;
                            cArr4[i22] = cArr2[(i17 * charValue) + i19];
                            cArr4[i22 + 1] = cArr2[i21];
                        } else {
                            int i23 = (i17 * charValue) + i14;
                            int i24 = (i18 * charValue) + hcVar.f11798i;
                            int i25 = hcVar.f11792a;
                            cArr4[i25] = cArr2[i23];
                            cArr4[i25 + 1] = cArr2[i24];
                        }
                    }
                }
                hcVar.f11792a += 2;
            }
        }
        for (int i26 = 0; i26 < i10; i26++) {
            cArr4[i26] = (char) (cArr4[i26] ^ 13722);
        }
        String str2 = new String(cArr4);
        int i27 = $11 + 33;
        $10 = i27 % 128;
        if (i27 % 2 == 0) {
            objArr[0] = str2;
            return;
        }
        throw null;
    }

    public static /* synthetic */ Object a(int i6, int i9, int i10, Object[] objArr, int i11, int i12, int i13) {
        int i14 = i10 | i12;
        int i15 = (i14 * -1605095679) + (-484454144 * i6) + (i10 * -484454144) + 743702528;
        int i16 = ~((~i12) | i10);
        int i17 = ~i10;
        int i18 = i16 | (~(i17 | i6 | i12));
        int i19 = (~(i12 | i17)) | i6;
        int i20 = -2089549824 * i13;
        int i21 = (-1434976256 * i11) + (367263744 * i9) + i20 + (-1605095679 * i19) + (1605095679 * i18) + i15;
        int i22 = (1026174006 * i11) + (2127773517 * i9) + i10 + i6 + i13;
        int i23 = i22 * i22;
        int i24 = i14 * 947;
        int i25 = i18 * -947;
        int i26 = i19 * 947;
        int i27 = i13 * 21309107;
        int i28 = i9 * 1708896471;
        int i29 = i11 * 664464834;
        int i30 = i23 * 287244288;
        int i31 = i30 + i29 + i28 + i27 + i26 + i25 + i24 + (i6 * 21308160) + (i10 * 21308160) + 1622758390;
        switch ((i31 * i31 * 966983680) + (1105526784 * i23) + i21) {
            case 1:
                boolean z9 = false;
                ay ayVar = objArr[0];
                int i32 = f9873E + 33;
                int i33 = i32 % 128;
                f9876H = i33;
                if (i32 % 2 == 0) {
                    z9 = true;
                }
                ayVar.f9898s = z9;
                f9873E = (i33 + 63) % 128;
                return Boolean.valueOf(z9);
            case 2:
                return b(objArr);
            case 3:
                return a(objArr);
            case 4:
                return c(objArr);
            case 5:
                return d(objArr);
            case 6:
                return f(objArr);
            case 7:
                return j(objArr);
            case 8:
                return g(objArr);
            default:
                return e(objArr);
        }
    }

    public static /* synthetic */ void c(ay ayVar) {
        cx cxVar;
        int i6 = f9873E + 65;
        f9876H = i6 % 128;
        int i9 = 2;
        if (i6 % 2 != 0) {
            du.e();
            cxVar = ayVar.f9889i;
            i9 = 3;
        } else {
            du.e();
            cxVar = ayVar.f9889i;
        }
        cxVar.setImportantForAccessibility(i9);
        ayVar.f9889i.setOnTouchListener((View.OnTouchListener) null);
    }

    public static ay d() {
        ay ayVar = new ay();
        int i6 = f9876H + 89;
        f9873E = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 16 / 0;
        }
        return ayVar;
    }

    public static /* synthetic */ void e(ay ayVar) {
        int i6 = f9876H + 111;
        f9873E = i6 % 128;
        int i9 = i6 % 2;
        ayVar.b();
        if (i9 == 0) {
            int i10 = 8 / 0;
        }
    }

    private ch f() {
        bg bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{this}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
        if (bgVar != null) {
            int i6 = f9876H + 63;
            f9873E = i6 % 128;
            if (i6 % 2 != 0) {
                return bgVar.f10051c;
            }
            ch chVar = bgVar.f10051c;
            throw null;
        }
        int i9 = f9873E + 19;
        f9876H = i9 % 128;
        if (i9 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object g(Object[] objArr) {
        int i6 = f9876H + 97;
        f9873E = i6 % 128;
        int i9 = i6 % 2;
        bg bgVar = (bg) objArr[0].getActivity();
        if (i9 != 0) {
            int i10 = f9873E + 123;
            f9876H = i10 % 128;
            if (i10 % 2 == 0) {
                return bgVar;
            }
            throw null;
        }
        throw null;
    }

    public static void init$0() {
        $$a = new byte[]{22, -11, 12, -109};
        $$b = 25;
    }

    public static void init$1() {
        $$c = new byte[]{17, -125, -58, 30};
        $$d = 144;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0017, code lost:
        if (r7.j == false) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001c, code lost:
        if (r7.j == false) goto L_0x001e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object j(java.lang.Object[] r7) {
        /*
            r0 = 0
            r7 = r7[r0]
            com.facetec.sdk.ay r7 = (com.facetec.sdk.ay) r7
            int r1 = f9873E
            int r1 = r1 + 107
            int r2 = r1 % 128
            f9876H = r2
            int r1 = r1 % 2
            r2 = 0
            if (r1 == 0) goto L_0x001a
            boolean r1 = r7.j
            r3 = 37
            int r3 = r3 / r0
            if (r1 != 0) goto L_0x00a1
            goto L_0x001e
        L_0x001a:
            boolean r1 = r7.j
            if (r1 != 0) goto L_0x00a1
        L_0x001e:
            android.widget.LinearLayout r1 = r7.f9883b
            r3 = 0
            r1.setAlpha(r3)
            boolean r1 = com.facetec.sdk.bd.f9994h
            if (r1 != 0) goto L_0x002e
            android.widget.LinearLayout r1 = r7.f9883b
            r1.setVisibility(r0)
            goto L_0x0034
        L_0x002e:
            android.widget.LinearLayout r1 = r7.f9883b
            r4 = 4
            r1.setVisibility(r4)
        L_0x0034:
            android.widget.TextView r1 = r7.f9882a
            r1.setAlpha(r3)
            r7.x = r0
            com.facetec.sdk.cx r1 = r7.f9889i
            r1.c(r0)
            com.facetec.sdk.cx r0 = r7.f9889i
            int r0 = r0.f()
            int r1 = r7.f9902w
            int r1 = r1 << 1
            int r0 = r0 - r1
            com.facetec.sdk.cx r1 = r7.f9889i
            android.graphics.RectF r1 = r1.f10698a
            float r1 = r1.bottom
            int r1 = (int) r1
            android.widget.LinearLayout r3 = r7.f9883b
            int r3 = r3.getHeight()
            int r1 = r1 - r3
            int r3 = r7.f9902w
            int r3 = r3 << 1
            int r1 = r1 - r3
            if (r1 < r0) goto L_0x0088
            float r1 = com.facetec.sdk.di.c()
            double r3 = (double) r1
            r5 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L_0x0088
            int r1 = f9876H
            int r1 = r1 + 49
            int r3 = r1 % 128
            f9873E = r3
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0081
            android.widget.LinearLayout r1 = r7.f9883b
            float r0 = (float) r0
            r1.setY(r0)
            goto L_0x0088
        L_0x0081:
            android.widget.LinearLayout r7 = r7.f9883b
            float r0 = (float) r0
            r7.setY(r0)
            throw r2
        L_0x0088:
            android.widget.LinearLayout r7 = r7.f9883b
            android.view.ViewPropertyAnimator r7 = r7.animate()
            r0 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r7 = r7.alpha(r0)
            r0 = 500(0x1f4, double:2.47E-321)
            android.view.ViewPropertyAnimator r7 = r7.setDuration(r0)
            android.view.ViewPropertyAnimator r7 = r7.setListener(r2)
            r7.start()
        L_0x00a1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.j(java.lang.Object[]):java.lang.Object");
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9896q = false;
        this.f9899t = false;
        this.f9895p = false;
        this.f9903y = new Semaphore(1);
        int i6 = f9876H + 125;
        f9873E = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 52 / 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0038, code lost:
        return super.onCreateAnimator(r4, r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (r5 != false) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        if (r5 == false) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.animation.Animator onCreateAnimator(int r4, boolean r5, int r6) {
        /*
            r3 = this;
            r0 = 2
            int r1 = f9873E
            int r1 = r1 + 3
            int r2 = r1 % 128
            f9876H = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L_0x0013
            r1 = 16
            int r1 = r1 / 0
            if (r5 == 0) goto L_0x0015
            goto L_0x0034
        L_0x0013:
            if (r5 != 0) goto L_0x0034
        L_0x0015:
            float[] r4 = new float[r0]
            r4 = {1065353216, 0} // fill-array
            r5 = 0
            java.lang.String r6 = "alpha"
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r5, r6, r4)
            r1 = 400(0x190, double:1.976E-321)
            android.animation.ObjectAnimator r4 = r4.setDuration(r1)
            int r6 = f9876H
            int r6 = r6 + 61
            int r1 = r6 % 128
            f9873E = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L_0x0033
            return r4
        L_0x0033:
            throw r5
        L_0x0034:
            android.animation.Animator r4 = super.onCreateAnimator(r4, r5, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.onCreateAnimator(int, boolean, int):android.animation.Animator");
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return (View) a(-1760136728, gq.e(), 1760136730, new Object[]{this, layoutInflater, viewGroup, bundle}, rc.a(), fe.b(), fd.a.a());
    }

    public final void onDestroy() {
        f9876H = (f9873E + 75) % 128;
        super.onDestroy();
        b();
        f9876H = (f9873E + 117) % 128;
    }

    public final void onPause() {
        a(-909993740, FaceTecIDScanCustomization.c(), 909993746, new Object[]{this}, ps.a.b(), om.AnonymousClass5.e(), fd.a.a());
    }

    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        View view2 = view;
        super.onViewCreated(view, bundle);
        bg bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{this}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
        ch f9 = f();
        if (f9 != null) {
            C0497q.f12654c = as.f9817k;
            a aVar = new a();
            this.f9887g = aVar;
            f9.d((ch.a) aVar);
            cv o5 = f9.o();
            int d9 = ff.AnonymousClass2.d();
            int d10 = fm.AnonymousClass4.d();
            int a3 = gd.AnonymousClass29.a();
            co coVar = (co) ch.d(om.c(), d9, -469389667, d10, 469389675, a3, new Object[]{f9});
            ci s3 = f9.s();
            cv cvVar = cv.READY_TO_START_FACESCAN_SESSION;
            if (o5 != cvVar) {
                f9.e(this.f9904z);
            }
            this.f9883b = (LinearLayout) view2.findViewById(R.id.zoomLogoContainer);
            this.f9882a = (TextView) view2.findViewById(R.id.zoomLogoText);
            String packageName = bgVar.getPackageName();
            ImageView imageView = (ImageView) view2.findViewById(R.id.securityWatermark);
            int i6 = AnonymousClass3.f9905b[FaceTecSDK.f9398a.securityWatermarkImage.ordinal()];
            if (i6 == 1) {
                imageView.setImageDrawable(e.e(getActivity(), R.drawable.facetec_internal_zoom_watermark));
            } else if (i6 == 2) {
                imageView.setImageDrawable(e.e(getActivity(), R.drawable.facetec_internal_facetec_watermark));
            } else if (i6 == 3) {
                imageView.setImageDrawable(e.e(getActivity(), R.drawable.facetec_internal_facetec_powered_by_watermark));
            }
            float a7 = di.a();
            imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, (int) (((float) dm.b().heightPixels) * di.e() * 0.15f * a7)));
            this.f9882a.setVisibility(0);
            this.f9882a.setTextSize(di.e() * 8.0f * a7);
            if (packageName.contains("com.facetec.zoomlogin")) {
                int i9 = f9876H + 9;
                f9873E = i9 % 128;
                if (i9 % 2 == 0) {
                    this.f9882a.setText("v9.7.75");
                    int i10 = 46 / 0;
                } else {
                    this.f9882a.setText("v9.7.75");
                }
            } else {
                TextView textView = this.f9882a;
                if (Build.CPU_ABI.equals("arm64-v8a")) {
                    str = " 64-bit";
                } else {
                    str = "";
                }
                textView.setText("v9.7.75".concat(str));
            }
            this.f9883b.setPadding(0, 0, 0, 12);
            this.f9889i = (cx) view2.findViewById(R.id.zoomOval);
            this.f9888h = view2.findViewById(R.id.instructionsBackground);
            this.f9885e = (ImageView) view2.findViewById(R.id.backButton);
            cr crVar = (cr) view2.findViewById(R.id.zoomProgressBar);
            this.f9886f = crVar;
            crVar.setVisibility(4);
            TextView textView2 = (TextView) crVar.findViewById(R.id.feedbackText);
            crVar.f10603b = textView2;
            textView2.setImportantForAccessibility(2);
            k.g(crVar.f10603b, 1);
            k.f(crVar.f10603b, 5, 50, 1, 2);
            int a9 = cr.a(s3);
            crVar.f10602a = s3;
            if (o5 != cvVar) {
                switch (cr.AnonymousClass5.f10614e[coVar.ordinal()]) {
                    case 1:
                        crVar.f10606e = co.FRAME_YOUR_FACE;
                        break;
                    case 2:
                        crVar.f10606e = co.FRAME_YOUR_FACE;
                        break;
                    case 3:
                        crVar.f10606e = co.WEARING_SUNGLASSES;
                        break;
                    case 4:
                        crVar.f10606e = co.BAD_POSE;
                        break;
                    case 5:
                        crVar.f10606e = co.TOO_BRIGHT;
                        break;
                    case 6:
                        crVar.f10606e = co.TOO_DARK;
                        break;
                    case 7:
                        crVar.f10606e = co.MAKING_FACE;
                        break;
                    case 8:
                        crVar.f10606e = co.HOLD_STEADY_3;
                        break;
                    case 9:
                        crVar.f10606e = co.HOLD_STEADY_2;
                        break;
                    case 10:
                        crVar.f10606e = co.HOLD_STEADY_1;
                        break;
                    case 11:
                        crVar.f10606e = co.MOVE_CLOSER;
                        break;
                    case 12:
                        crVar.f10606e = co.MOVE_AWAY;
                        break;
                }
                a9 = cr.a(crVar.f10606e);
            }
            du.e(a9);
            dg.c(crVar.f10603b, a9);
            crVar.f10603b.setTypeface(FaceTecSDK.f9398a.f9363l.textFont);
            di.b(crVar.f10603b);
            Object[] objArr = {crVar.getContext()};
            int e9 = fa.AnonymousClass11.e();
            int a10 = ga.a();
            View findViewById = crVar.findViewById(R.id.zoomFeedbackContainer);
            crVar.f10604c = findViewById;
            findViewById.setBackground((GradientDrawable) di.c(qj.a.e(), 1083736972, e9, -1083736937, objArr, ox.e.d(), a10));
            crVar.setPadding(10, 10, 10, 15);
            crVar.f10604c.setElevation(ba.d(FaceTecSDK.f9398a.f9363l.elevation));
            crVar.f10604c.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
            crVar.f10604c.setClipToOutline(false);
            crVar.f10604c.requestLayout();
            TextView textView3 = crVar.f10603b;
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView3, property, new float[]{0.0f});
            crVar.f10610i = ofFloat;
            ofFloat.setDuration(500);
            crVar.f10610i.addListener(crVar.f10607f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(crVar.f10603b, property, new float[]{1.0f});
            crVar.j = ofFloat2;
            ofFloat2.setDuration(500);
            float d11 = ba.d(di.h().height) * di.e();
            float d12 = ba.d(di.h().width) * di.e();
            crVar.f10603b.getLayoutParams().height = (int) d11;
            crVar.f10603b.getLayoutParams().width = (int) d12;
            int round = Math.round(ba.d(10) * di.e() * di.a());
            crVar.f10603b.setPadding(round, Math.round(((float) round) * 1.1f), round, round);
            crVar.f10603b.requestLayout();
            cr crVar2 = this.f9886f;
            if (crVar2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) crVar2.getLayoutParams();
                di.f();
                layoutParams.addRule(13, -1);
                layoutParams.setMargins(0, 0, 0, 0);
                crVar2.requestLayout();
            }
            FrameLayout frameLayout = (FrameLayout) view2.findViewById(R.id.transitionView);
            this.f9892m = frameLayout;
            di.a((View) frameLayout);
            this.f9890k = new Handler(Looper.getMainLooper());
            this.f9894o = new Handler();
            if (o5 == cvVar) {
                f9873E = (f9876H + 79) % 128;
                d((Context) bgVar);
            }
            if (du.d()) {
                ((FaceTecSessionActivity) bgVar).setTitle(" ");
                this.f9889i.setImportantForAccessibility(1);
                this.f9889i.setContentDescription(bgVar.getString(R.string.FaceTec_accessibility_tap_guidance));
                this.f9889i.setOnTouchListener(new W(bgVar, 4));
            }
            this.f9885e.setEnabled(true);
            if (FaceTecSDK.f9398a.f9362k.f9347c != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
                int aP = di.aP();
                if (aP == 0) {
                    aP = R.drawable.facetec_cancel;
                    C0497q.d((Context) bgVar, C0469c.CANCEL_BUTTON_RESOURCE_ID_ERROR, (String) null, (Throwable) null);
                }
                this.f9885e.setImageDrawable(e.e(bgVar, aP));
                f9873E = (f9876H + 103) % 128;
            }
            int i11 = AnonymousClass3.f9906d[FaceTecSDK.f9398a.f9362k.f9347c.ordinal()];
            if (i11 == 2) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f9885e.getLayoutParams();
                layoutParams2.removeRule(20);
                layoutParams2.addRule(21);
                this.f9885e.setLayoutParams(layoutParams2);
            } else if (i11 == 3 || i11 == 4) {
                this.f9885e.setVisibility(8);
                f9876H = (f9873E + 79) % 128;
            }
            this.f9885e.getViewTreeObserver().addOnGlobalLayoutListener(this.f9880C);
            this.f9885e.setOnClickListener(new P(this, bgVar, 0));
            this.f9885e.setOnTouchListener(new W(this, 5));
            Object[] objArr2 = {this};
            bg bgVar2 = (bg) a(-1977720292, fd.a.a(), 1977720300, objArr2, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
            if (bgVar2 != null) {
                int i12 = f9873E + 91;
                f9876H = i12 % 128;
                if (i12 % 2 == 0) {
                    bgVar2.runOnUiThread(new Q(this, 0));
                } else {
                    bgVar2.runOnUiThread(new Q(this, 0));
                    throw null;
                }
            }
            this.f9891l = false;
            this.f9889i.setVisibility(0);
            this.f9889i.setAlpha(1.0f);
            this.f9892m.setAlpha(0.0f);
            this.f9885e.setAlpha(0.0f);
            new Handler().postDelayed(new aq.c(new Q(this, 1)), 0);
        }
    }

    public static /* synthetic */ boolean b(ay ayVar) {
        int i6 = (f9873E + 91) % 128;
        f9876H = i6;
        boolean z9 = ayVar.f9898s;
        int i9 = i6 + 125;
        f9873E = i9 % 128;
        if (i9 % 2 != 0) {
            return z9;
        }
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0019, code lost:
        if (r0 != null) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0028, code lost:
        if (r0 != null) goto L_0x002a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void d(android.content.Context r6) {
        /*
            r5 = this;
            int r0 = f9876H
            int r0 = r0 + 43
            int r1 = r0 % 128
            f9873E = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L_0x001c
            java.lang.String r0 = com.facetec.sdk.as.f9818l
            com.facetec.sdk.C0497q.f12654c = r0
            r5.j = r1
            android.app.Activity r0 = r5.getActivity()
            com.facetec.sdk.bf r0 = (com.facetec.sdk.bf) r0
            if (r0 == 0) goto L_0x002e
            goto L_0x002a
        L_0x001c:
            java.lang.String r0 = com.facetec.sdk.as.f9818l
            com.facetec.sdk.C0497q.f12654c = r0
            r5.j = r1
            android.app.Activity r0 = r5.getActivity()
            com.facetec.sdk.bf r0 = (com.facetec.sdk.bf) r0
            if (r0 == 0) goto L_0x002e
        L_0x002a:
            com.facetec.sdk.bf$e r1 = com.facetec.sdk.bf.e.FACESCAN_SESSION_STARTED
            r0.f10004G = r1
        L_0x002e:
            android.os.Handler r1 = r5.f9890k
            com.facetec.sdk.aq$c r2 = new com.facetec.sdk.aq$c
            com.facetec.sdk.G r3 = new com.facetec.sdk.G
            r4 = 2
            r3.<init>(r5, r6, r0, r4)
            r2.<init>(r3)
            r3 = 20
            r1.postDelayed(r2, r3)
            com.facetec.sdk.df r6 = com.facetec.sdk.df.FACE_SCAN_UNZOOMED
            com.facetec.sdk.C0497q.b((com.facetec.sdk.df) r6)
            int r6 = f9873E
            int r6 = r6 + 1
            int r6 = r6 % 128
            f9876H = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.d(android.content.Context):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(bg bgVar, View view) {
        if (this.f9896q) {
            f9876H = (f9873E + 45) % 128;
            ao.d((Context) bgVar, ar.FT_EVENT_FACESCAN_SESSION_FAIL);
            f9873E = (f9876H + 71) % 128;
        }
        bgVar.l();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void g(bg bgVar) {
        f9876H = (f9873E + 49) % 128;
        bgVar.f();
        int i6 = f9876H + 97;
        f9873E = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private void h() {
        int i6 = f9873E + 121;
        f9876H = i6 % 128;
        if (i6 % 2 != 0) {
            this.f9889i.j();
            throw null;
        } else if (this.f9889i.j()) {
            this.f9889i.g();
            f9876H = (f9873E + 45) % 128;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(bg bgVar) {
        this.f9890k.post(new aq.c(new M(bgVar, 3)));
        int i6 = f9876H + 71;
        f9873E = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() {
        int i6 = f9876H + 69;
        f9873E = i6 % 128;
        if (i6 % 2 != 0) {
            this.f9885e.setImageResource(di.aP());
            this.f9889i.c();
            return;
        }
        this.f9885e.setImageResource(di.aP());
        this.f9889i.c();
        throw null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l() {
        f9876H = (f9873E + 61) % 128;
        this.f9886f.c();
        f9876H = (f9873E + 15) % 128;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() {
        if (cp.i() == cm.ZOOM_CLOSE) {
            f9873E = (f9876H + 123) % 128;
            du.a((bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{this}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d()), du.d.FACE_CAPTURE_MOVE_CLOSER_DELAYED);
            f9876H = (f9873E + 77) % 128;
        }
        f9873E = (f9876H + 97) % 128;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x030f  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0387  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x042c  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x046b  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x05e7 A[Catch:{ all -> 0x021e }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x063b  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x06cc  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x070b  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0778  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void n() {
        /*
            r34 = this;
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "\u0001\r\u0011\u000b\u0017\u0000\u0018\u000f\u0007\u0001\n\u0014\u0003\u0014\u0010\u0015"
            java.lang.String r2 = "\u0000\u0003\u0016\u0001\u0017\u0013\u0007\u0011\u0013\u0004\u000e\u0012\n\u0000\u0015\u0006"
            r6 = -1
            r11 = 1977515802(0x75de7f1a, float:5.6409562E32)
            r12 = 0
            r13 = 1
            int r14 = f9876H
            int r14 = r14 + 29
            int r14 = r14 % 128
            f9873E = r14
            r14 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r15 = com.facetec.sdk.jf.c((int) r14)
            r16 = 0
            java.lang.String r14 = ""
            if (r15 != 0) goto L_0x0052
            int r15 = android.text.TextUtils.getOffsetBefore(r14, r12)
            int r18 = 24 - r15
            int r15 = android.widget.ExpandableListView.getPackedPositionType(r16)
            char r15 = (char) r15
            int r19 = android.os.Process.myPid()
            int r8 = r19 >> 22
            int r8 = 617 - r8
            byte r3 = (byte) r12
            byte r4 = (byte) r3
            byte r5 = (byte) r4
            java.lang.Object[] r10 = new java.lang.Object[r13]
            J(r3, r4, r5, r10)
            r3 = r10[r12]
            r23 = r3
            java.lang.String r23 = (java.lang.String) r23
            r24 = 0
            r21 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r22 = 0
            r19 = r15
            r20 = r8
            java.lang.Object r15 = com.facetec.sdk.jf.c(r18, r19, r20, r21, r22, r23, r24)
        L_0x0052:
            java.lang.reflect.Field r15 = (java.lang.reflect.Field) r15
            r3 = 0
            long r4 = r15.getLong(r3)
            java.lang.String r8 = "\u0011\u0013\u0004\u0007\u0006\u000f\f\u0006\u0011\u0001\u000f\u0017\u0004\u0002㙅"
            java.lang.String r10 = "\u0007\u0011\f\u0015\u0003\b\u000e\u0015\u0014\b\u0017\u000e\u000f\t\u0015\u000f\u0002\u0001\u0017\u0003\u0007\u0012"
            int r19 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r19 == 0) goto L_0x016c
            r19 = 1978(0x7ba, double:9.773E-321)
            long r4 = r4 + r19
            long r19 = android.os.SystemClock.elapsedRealtimeNanos()
            int r21 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            int r6 = 121 - r21
            byte r6 = (byte) r6
            int r7 = android.os.Process.myPid()
            int r7 = r7 >> 22
            int r7 = r7 + 22
            java.lang.Object[] r9 = new java.lang.Object[r13]
            K(r6, r7, r10, r9)
            r6 = r9[r12]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Class r6 = java.lang.Class.forName(r6)
            int r7 = android.view.Gravity.getAbsoluteGravity(r12, r12)
            int r7 = r7 + 70
            byte r7 = (byte) r7
            int r9 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r9 = r9 >> 24
            int r9 = r9 + 15
            java.lang.Object[] r15 = new java.lang.Object[r13]
            K(r7, r9, r8, r15)
            r7 = r15[r12]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Class[] r9 = new java.lang.Class[r12]
            java.lang.reflect.Method r6 = r6.getDeclaredMethod(r7, r9)
            java.lang.Object[] r7 = new java.lang.Object[r12]
            java.lang.Object r6 = r6.invoke(r3, r7)
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 < 0) goto L_0x016c
            int r4 = f9873E
            int r4 = r4 + 91
            int r4 = r4 % 128
            f9876H = r4
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r11)
            if (r4 != 0) goto L_0x00f5
            int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r4 = r4 >> 16
            int r27 = 24 - r4
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()
            int r4 = r4 >> 16
            char r4 = (char) r4
            int r5 = android.text.TextUtils.getOffsetBefore(r14, r12)
            int r5 = 617 - r5
            byte r6 = (byte) r12
            int r7 = r6 + 1
            byte r7 = (byte) r7
            int r9 = r7 + -1
            byte r9 = (byte) r9
            java.lang.Object[] r15 = new java.lang.Object[r13]
            J(r6, r7, r9, r15)
            r6 = r15[r12]
            r32 = r6
            java.lang.String r32 = (java.lang.String) r32
            r33 = 0
            r30 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r31 = 0
            r28 = r4
            r29 = r5
            java.lang.Object r4 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)
        L_0x00f5:
            java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4
            java.lang.Object r4 = r4.get(r3)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r5 = 4
            java.lang.Object[] r6 = new java.lang.Object[r5]
            int[] r5 = new int[r13]
            r6[r13] = r5
            int[] r7 = new int[r13]
            r9 = 2
            r6[r9] = r7
            int[] r7 = new int[r13]
            r9 = 3
            r6[r9] = r7
            r15 = r4[r13]
            int[] r15 = (int[]) r15
            r15 = r15[r12]
            r23 = r4[r9]
            int[] r23 = (int[]) r23
            r9 = r23[r12]
            r4 = r4[r12]
            java.lang.String[] r4 = (java.lang.String[]) r4
            int[] r5 = (int[]) r5
            r5[r12] = r15
            int[] r7 = (int[]) r7
            r7[r12] = r9
            r6[r12] = r4
            int r4 = java.lang.System.identityHashCode(r34)
            r5 = -57627537(0xfffffffffc90ac6f, float:-6.009505E36)
            r5 = r5 | r4
            int r5 = ~r5
            r7 = -1279701552(0xffffffffb3b94dd0, float:-8.628888E-8)
            r5 = r5 | r7
            int r5 = r5 * -318
            r9 = -735151043(0xffffffffd42e7c3d, float:-2.99763473E12)
            int r5 = r5 + r9
            r7 = r7 | r4
            int r7 = ~r7
            int r9 = ~r4
            r15 = 1332736959(0x4f6ff3bf, float:4.02572877E9)
            r11 = r9 | r15
            int r11 = ~r11
            r7 = r7 | r11
            r11 = 318(0x13e, float:4.46E-43)
            int r7 = r7 * 318
            int r7 = r7 + r5
            r5 = -1275109424(0xffffffffb3ff5fd0, float:-1.1891791E-7)
            r5 = r5 | r9
            int r5 = ~r5
            r4 = r4 | r15
            int r4 = ~r4
            r4 = r4 | r5
            r5 = -99515545(0xfffffffffa118367, float:-1.8888705E35)
            int r4 = android.support.v4.media.session.h.k(r4, r11, r7, r5)
            int r5 = r4 << 13
            r4 = r4 ^ r5
            int r5 = r4 >>> 17
            r4 = r4 ^ r5
            int r5 = r4 << 5
            r4 = r4 ^ r5
            r5 = 2
            r7 = r6[r5]
            int[] r7 = (int[]) r7
            r7[r12] = r4
        L_0x0169:
            r3 = 3
            goto L_0x0301
        L_0x016c:
            int r4 = android.graphics.Color.blue(r12)
            int r4 = 118 - r4
            byte r4 = (byte) r4
            long r5 = android.os.Process.getElapsedCpuTime()
            int r7 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            int r7 = r7 + 15
            java.lang.Object[] r5 = new java.lang.Object[r13]
            K(r4, r7, r2, r5)
            r4 = r5[r12]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Class r4 = java.lang.Class.forName(r4)
            r5 = 48
            int r6 = android.text.TextUtils.indexOf(r14, r5)
            int r6 = r6 + 118
            byte r5 = (byte) r6
            int r6 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r6 = r6 >> 8
            int r6 = r6 + 16
            java.lang.Object[] r7 = new java.lang.Object[r13]
            K(r5, r6, r1, r7)
            r5 = r7[r12]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Class[] r6 = new java.lang.Class[r13]
            r6[r12] = r0
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)
            java.lang.Object[] r5 = new java.lang.Object[r13]
            r5[r12] = r34
            java.lang.Object r4 = r4.invoke(r3, r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r5 = 3
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x021e }
            r5 = -99515545(0xfffffffffa118367, float:-1.8888705E35)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x021e }
            r7 = 2
            r6[r7] = r5     // Catch:{ all -> 0x021e }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x021e }
            r6[r13] = r5     // Catch:{ all -> 0x021e }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x021e }
            r6[r12] = r4     // Catch:{ all -> 0x021e }
            r4 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x021e }
            if (r4 != 0) goto L_0x0221
            float r4 = android.util.TypedValue.complexToFloat(r12)     // Catch:{ all -> 0x021e }
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r27 = r4 + 24
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x021e }
            int r4 = r4 >> 16
            char r4 = (char) r4     // Catch:{ all -> 0x021e }
            int r5 = android.view.KeyEvent.getDeadChar(r12, r12)     // Catch:{ all -> 0x021e }
            int r5 = r5 + 617
            byte r7 = (byte) r12     // Catch:{ all -> 0x021e }
            int r9 = r7 + 1
            byte r9 = (byte) r9     // Catch:{ all -> 0x021e }
            int r11 = r9 + -1
            byte r11 = (byte) r11     // Catch:{ all -> 0x021e }
            java.lang.Object[] r15 = new java.lang.Object[r13]     // Catch:{ all -> 0x021e }
            J(r7, r9, r11, r15)     // Catch:{ all -> 0x021e }
            r7 = r15[r12]     // Catch:{ all -> 0x021e }
            r32 = r7
            java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x021e }
            r7 = 3
            java.lang.Class[] r9 = new java.lang.Class[r7]     // Catch:{ all -> 0x021e }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x021e }
            r9[r12] = r7     // Catch:{ all -> 0x021e }
            r9[r13] = r7     // Catch:{ all -> 0x021e }
            r11 = 2
            r9[r11] = r7     // Catch:{ all -> 0x021e }
            r30 = 89278354(0x5524792, float:9.887298E-36)
            r31 = 0
            r28 = r4
            r29 = r5
            r33 = r9
            java.lang.Object r4 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x021e }
            goto L_0x0221
        L_0x021e:
            r0 = move-exception
            goto L_0x07b7
        L_0x0221:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x021e }
            java.lang.Object r4 = r4.invoke(r3, r6)     // Catch:{ all -> 0x021e }
            r6 = r4
            java.lang.Object[] r6 = (java.lang.Object[]) r6     // Catch:{ all -> 0x021e }
            r4 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r4)
            if (r5 != 0) goto L_0x0269
            int r4 = android.view.ViewConfiguration.getScrollBarSize()
            int r4 = r4 >> 8
            int r27 = 24 - r4
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r16)
            char r4 = (char) r4
            int r5 = android.os.Process.myTid()
            int r5 = r5 >> 22
            int r5 = 617 - r5
            byte r7 = (byte) r12
            int r9 = r7 + 1
            byte r9 = (byte) r9
            int r11 = r9 + -1
            byte r11 = (byte) r11
            java.lang.Object[] r15 = new java.lang.Object[r13]
            J(r7, r9, r11, r15)
            r7 = r15[r12]
            r32 = r7
            java.lang.String r32 = (java.lang.String) r32
            r33 = 0
            r30 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r31 = 0
            r28 = r4
            r29 = r5
            java.lang.Object r5 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)
        L_0x0269:
            java.lang.reflect.Field r5 = (java.lang.reflect.Field) r5
            r5.set(r3, r6)
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ Exception -> 0x07b1 }
            int r7 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            int r4 = 121 - r7
            byte r4 = (byte) r4     // Catch:{ Exception -> 0x07b1 }
            r5 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r5)     // Catch:{ Exception -> 0x07b1 }
            int r5 = 70 - r7
            java.lang.Object[] r7 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x07b1 }
            K(r4, r5, r10, r7)     // Catch:{ Exception -> 0x07b1 }
            r4 = r7[r12]     // Catch:{ Exception -> 0x07b1 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x07b1 }
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ Exception -> 0x07b1 }
            int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ Exception -> 0x07b1 }
            int r5 = r5 >> 16
            int r5 = r5 + 70
            byte r5 = (byte) r5     // Catch:{ Exception -> 0x07b1 }
            int r7 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ Exception -> 0x07b1 }
            int r7 = r7 >> 16
            int r7 = 15 - r7
            java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x07b1 }
            K(r5, r7, r8, r9)     // Catch:{ Exception -> 0x07b1 }
            r5 = r9[r12]     // Catch:{ Exception -> 0x07b1 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x07b1 }
            java.lang.Class[] r7 = new java.lang.Class[r12]     // Catch:{ Exception -> 0x07b1 }
            java.lang.reflect.Method r4 = r4.getDeclaredMethod(r5, r7)     // Catch:{ Exception -> 0x07b1 }
            java.lang.Object[] r5 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x07b1 }
            java.lang.Object r4 = r4.invoke(r3, r5)     // Catch:{ Exception -> 0x07b1 }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ Exception -> 0x07b1 }
            long r4 = r4.longValue()     // Catch:{ Exception -> 0x07b1 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r5 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r5)
            if (r7 != 0) goto L_0x02f9
            long r25 = android.os.SystemClock.elapsedRealtimeNanos()
            r30 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r31 = 0
            int r5 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            int r27 = 25 - r5
            int r5 = android.view.MotionEvent.axisFromString(r14)
            int r5 = -1 - r5
            char r5 = (char) r5
            long r25 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r7 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            int r7 = r7 + 616
            byte r9 = (byte) r12
            byte r11 = (byte) r9
            byte r15 = (byte) r11
            java.lang.Object[] r3 = new java.lang.Object[r13]
            J(r9, r11, r15, r3)
            r3 = r3[r12]
            r32 = r3
            java.lang.String r32 = (java.lang.String) r32
            r33 = 0
            r28 = r5
            r29 = r7
            java.lang.Object r7 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)
        L_0x02f9:
            java.lang.reflect.Field r7 = (java.lang.reflect.Field) r7
            r3 = 0
            r7.set(r3, r4)
            goto L_0x0169
        L_0x0301:
            r4 = r6[r3]
            int[] r4 = (int[]) r4
            r3 = r4[r12]
            r4 = r6[r13]
            int[] r4 = (int[]) r4
            r4 = r4[r12]
            if (r4 != r3) goto L_0x0387
            r3 = 4
            java.lang.Object[] r4 = new java.lang.Object[r3]
            int[] r3 = new int[r13]
            r4[r13] = r3
            int[] r5 = new int[r13]
            r7 = 2
            r4[r7] = r5
            int[] r5 = new int[r13]
            r9 = 3
            r4[r9] = r5
            r11 = r6[r7]
            int[] r11 = (int[]) r11
            r7 = r11[r12]
            r11 = r6[r13]
            int[] r11 = (int[]) r11
            r11 = r11[r12]
            r15 = r6[r9]
            int[] r15 = (int[]) r15
            r9 = r15[r12]
            r6 = r6[r12]
            java.lang.String[] r6 = (java.lang.String[]) r6
            int[] r3 = (int[]) r3
            r3[r12] = r11
            int[] r5 = (int[]) r5
            r5[r12] = r9
            r4[r12] = r6
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            long r5 = r3.freeMemory()
            int r3 = (int) r5
            int r5 = ~r3
            r6 = -189334826(0xfffffffff4b6fad6, float:-1.1597724E32)
            r5 = r5 | r6
            int r5 = ~r5
            r6 = 1065346495(0x3f7fe5bf, float:0.9995994)
            r6 = r6 | r3
            int r6 = ~r6
            r5 = r5 | r6
            int r5 = r5 * -302
            r6 = 653716265(0x26f6eb29, float:1.7133419E-15)
            int r5 = r5 + r6
            r6 = -189334826(0xfffffffff4b6fad6, float:-1.1597724E32)
            r6 = r6 | r3
            int r6 = ~r6
            int r6 = r6 * -604
            int r6 = r6 + r5
            r5 = 876011670(0x3436e096, float:1.7031775E-7)
            r3 = r3 | r5
            int r3 = ~r3
            r5 = 604029078(0x2400c096, float:2.7918702E-17)
            r3 = r3 | r5
            r5 = 302(0x12e, float:4.23E-43)
            int r3 = android.support.v4.media.session.h.k(r3, r5, r6, r7)
            int r5 = r3 << 13
            r3 = r3 ^ r5
            int r5 = r3 >>> 17
            r3 = r3 ^ r5
            int r5 = r3 << 5
            r3 = r3 ^ r5
            r5 = 2
            r4 = r4[r5]
            int[] r4 = (int[]) r4
            r4[r12] = r3
        L_0x0382:
            r3 = 1975668760(0x75c25018, float:4.9264164E32)
            goto L_0x0426
        L_0x0387:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r5 = r6[r12]
            java.lang.String[] r5 = (java.lang.String[]) r5
            if (r5 == 0) goto L_0x03a5
            int r7 = f9876H
            int r7 = r7 + 73
            int r7 = r7 % 128
            f9873E = r7
            r7 = 0
        L_0x039b:
            int r9 = r5.length
            if (r7 >= r9) goto L_0x03a5
            r9 = r5[r7]
            r3.add(r9)
            int r7 = r7 + r13
            goto L_0x039b
        L_0x03a5:
            int[] r3 = new int[r4]
            int r5 = r4 + -1
            r3[r5] = r13
            int r4 = r4 * r5
            r5 = 2
            int r4 = r4 % r5
            int r4 = r4 - r13
            r3 = r3[r4]
            r4 = 0
            android.widget.Toast r3 = android.widget.Toast.makeText(r4, r3, r13)
            r3.show()
            r3 = 4
            java.lang.Object[] r4 = new java.lang.Object[r3]
            int[] r3 = new int[r13]
            r4[r13] = r3
            int[] r7 = new int[r13]
            r4[r5] = r7
            int[] r7 = new int[r13]
            r9 = 3
            r4[r9] = r7
            r11 = r6[r5]
            int[] r11 = (int[]) r11
            r5 = r11[r12]
            r11 = r6[r13]
            int[] r11 = (int[]) r11
            r11 = r11[r12]
            r15 = r6[r9]
            int[] r15 = (int[]) r15
            r9 = r15[r12]
            r6 = r6[r12]
            java.lang.String[] r6 = (java.lang.String[]) r6
            int[] r3 = (int[]) r3
            r3[r12] = r11
            int[] r7 = (int[]) r7
            r7[r12] = r9
            r4[r12] = r6
            int r3 = android.support.v4.media.session.h.h()
            int r3 = ~r3
            r6 = -1058355632(0xffffffffc0eac650, float:-7.336708)
            r6 = r6 | r3
            int r6 = ~r6
            r7 = -278973457(0xffffffffef5f33ef, float:-6.907794E28)
            r6 = r6 | r7
            int r6 = r6 * -933
            r9 = -1643541958(0xffffffff9e098a3a, float:-7.281304E-21)
            int r6 = r6 + r9
            r3 = r3 | r7
            int r3 = ~r3
            r7 = 10535952(0xa0c410, float:1.4764013E-38)
            r3 = r3 | r7
            int r3 = r3 * 933
            int r3 = r3 + r6
            r6 = -843435200(0xffffffffcdba3340, float:-3.90490112E8)
            int r3 = r3 + r6
            int r3 = r3 + r5
            int r5 = r3 << 13
            r3 = r3 ^ r5
            int r5 = r3 >>> 17
            r3 = r3 ^ r5
            int r5 = r3 << 5
            r3 = r3 ^ r5
            r5 = 2
            r4 = r4[r5]
            int[] r4 = (int[]) r4
            r4[r12] = r3
            int r3 = f9876H
            int r3 = r3 + 61
            int r3 = r3 % 128
            f9873E = r3
            goto L_0x0382
        L_0x0426:
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r3)
            if (r4 != 0) goto L_0x045e
            int r3 = android.view.KeyEvent.normalizeMetaState(r12)
            int r27 = 24 - r3
            int r3 = android.view.ViewConfiguration.getTapTimeout()
            int r3 = r3 >> 16
            char r3 = (char) r3
            long r4 = android.os.SystemClock.uptimeMillis()
            r30 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r31 = 0
            int r6 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            int r4 = r6 + 616
            byte r5 = (byte) r12
            byte r6 = (byte) r5
            byte r7 = (byte) r6
            java.lang.Object[] r9 = new java.lang.Object[r13]
            J(r5, r6, r7, r9)
            r5 = r9[r12]
            r32 = r5
            java.lang.String r32 = (java.lang.String) r32
            r33 = 0
            r28 = r3
            r29 = r4
            java.lang.Object r4 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)
        L_0x045e:
            java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4
            r3 = 0
            long r4 = r4.getLong(r3)
            r6 = -1
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 == 0) goto L_0x0578
            r6 = 1912(0x778, double:9.447E-321)
            long r4 = r4 + r6
            float r3 = android.util.TypedValue.complexToFloat(r12)
            r6 = 0
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r3 = r3 + 120
            byte r3 = (byte) r3
            int r6 = android.view.MotionEvent.axisFromString(r14)
            int r6 = 21 - r6
            java.lang.Object[] r7 = new java.lang.Object[r13]
            K(r3, r6, r10, r7)
            r3 = r7[r12]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Class r3 = java.lang.Class.forName(r3)
            int r6 = android.view.Gravity.getAbsoluteGravity(r12, r12)
            int r6 = r6 + 70
            byte r6 = (byte) r6
            r7 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r14, r7)
            int r7 = 14 - r9
            java.lang.Object[] r9 = new java.lang.Object[r13]
            K(r6, r7, r8, r9)
            r6 = r9[r12]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Class[] r7 = new java.lang.Class[r12]
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r6, r7)
            java.lang.Object[] r6 = new java.lang.Object[r12]
            r7 = 0
            java.lang.Object r3 = r3.invoke(r7, r6)
            java.lang.Long r3 = (java.lang.Long) r3
            long r6 = r3.longValue()
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 < 0) goto L_0x0578
            int r0 = f9873E
            int r0 = r0 + 43
            int r0 = r0 % 128
            f9876H = r0
            r0 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x04fc
            long r0 = android.widget.ExpandableListView.getPackedPositionForChild(r12, r12)
            r5 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r6 = 0
            int r2 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            int r2 = r2 + 25
            r0 = 48
            int r0 = android.text.TextUtils.indexOf(r14, r0, r12)
            int r0 = -1 - r0
            char r3 = (char) r0
            int r0 = android.view.MotionEvent.axisFromString(r14)
            int r4 = r0 + 618
            byte r0 = (byte) r12
            int r1 = r0 + 1
            byte r1 = (byte) r1
            int r7 = r1 + -1
            byte r7 = (byte) r7
            java.lang.Object[] r8 = new java.lang.Object[r13]
            J(r0, r1, r7, r8)
            r0 = r8[r12]
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7
            r8 = 0
            java.lang.Object r0 = com.facetec.sdk.jf.c(r2, r3, r4, r5, r6, r7, r8)
        L_0x04fc:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]
            int[] r1 = new int[r13]
            r2[r13] = r1
            int[] r3 = new int[r13]
            r4 = 2
            r2[r4] = r3
            int[] r3 = new int[r13]
            r4 = 3
            r2[r4] = r3
            r5 = r0[r13]
            int[] r5 = (int[]) r5
            r5 = r5[r12]
            r6 = r0[r4]
            int[] r6 = (int[]) r6
            r4 = r6[r12]
            r0 = r0[r12]
            java.lang.String[] r0 = (java.lang.String[]) r0
            int[] r1 = (int[]) r1
            r1[r12] = r5
            int[] r3 = (int[]) r3
            r3[r12] = r4
            r2[r12] = r0
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            long r0 = r0.freeMemory()
            int r1 = (int) r0
            int r0 = ~r1
            r3 = 1253051821(0x4ab00dad, float:5768918.5)
            r3 = r3 | r0
            int r3 = ~r3
            r4 = 84275218(0x505f012, float:6.297724E-36)
            r3 = r3 | r4
            int r3 = r3 * -108
            r4 = -592276337(0xffffffffdcb2948f, float:-4.02127102E17)
            int r3 = r3 + r4
            r4 = -84277267(0xfffffffffafa07ed, float:-6.491175E35)
            r4 = r4 | r1
            int r4 = ~r4
            r5 = 1253049773(0x4ab005ad, float:5767894.5)
            r4 = r4 | r5
            r6 = 84277266(0x505f812, float:6.299193E-36)
            r0 = r0 | r6
            int r0 = ~r0
            r0 = r0 | r4
            int r0 = r0 * 54
            int r0 = r0 + r3
            r3 = 54
            r1 = r1 | r5
            r4 = 1993132210(0x76ccc8b2, float:2.0767561E33)
            int r0 = android.support.v4.media.session.h.k(r1, r3, r0, r4)
            int r1 = r0 << 13
            r0 = r0 ^ r1
            int r1 = r0 >>> 17
            r0 = r0 ^ r1
            int r1 = r0 << 5
            r0 = r0 ^ r1
            r1 = 2
            r3 = r2[r1]
            int[] r3 = (int[]) r3
            r3[r12] = r0
        L_0x0575:
            r0 = 3
            goto L_0x06fd
        L_0x0578:
            int r3 = android.text.TextUtils.indexOf(r14, r14, r12)
            int r3 = 118 - r3
            byte r3 = (byte) r3
            long r4 = android.os.SystemClock.elapsedRealtimeNanos()
            int r6 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            int r4 = 17 - r6
            java.lang.Object[] r5 = new java.lang.Object[r13]
            K(r3, r4, r2, r5)
            r2 = r5[r12]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Class r2 = java.lang.Class.forName(r2)
            r3 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r14, r3)
            int r4 = r4 + 118
            byte r3 = (byte) r4
            long r4 = android.widget.ExpandableListView.getPackedPositionForChild(r12, r12)
            int r6 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            int r4 = 15 - r6
            java.lang.Object[] r5 = new java.lang.Object[r13]
            K(r3, r4, r1, r5)
            r1 = r5[r12]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Class[] r3 = new java.lang.Class[r13]
            r3[r12] = r0
            java.lang.reflect.Method r0 = r2.getMethod(r1, r3)
            java.lang.Object[] r1 = new java.lang.Object[r13]
            r1[r12] = r34
            r2 = 0
            java.lang.Object r0 = r0.invoke(r2, r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1 = 3
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x021e }
            r1 = 1993132210(0x76ccc8b2, float:2.0767561E33)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x021e }
            r3 = 2
            r2[r3] = r1     // Catch:{ all -> 0x021e }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x021e }
            r2[r13] = r1     // Catch:{ all -> 0x021e }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x021e }
            r2[r12] = r0     // Catch:{ all -> 0x021e }
            r0 = -708246596(0xffffffffd5c903bc, float:-2.76272345E13)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)     // Catch:{ all -> 0x021e }
            if (r0 != 0) goto L_0x0628
            int r0 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x021e }
            int r0 = r0 >> 24
            int r27 = r0 + 24
            int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r16)     // Catch:{ all -> 0x021e }
            char r0 = (char) r0     // Catch:{ all -> 0x021e }
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x021e }
            byte r1 = (byte) r1     // Catch:{ all -> 0x021e }
            int r1 = 616 - r1
            byte r3 = (byte) r12     // Catch:{ all -> 0x021e }
            int r4 = r3 + 1
            byte r4 = (byte) r4     // Catch:{ all -> 0x021e }
            int r5 = r4 + -1
            byte r5 = (byte) r5     // Catch:{ all -> 0x021e }
            java.lang.Object[] r6 = new java.lang.Object[r13]     // Catch:{ all -> 0x021e }
            J(r3, r4, r5, r6)     // Catch:{ all -> 0x021e }
            r3 = r6[r12]     // Catch:{ all -> 0x021e }
            r32 = r3
            java.lang.String r32 = (java.lang.String) r32     // Catch:{ all -> 0x021e }
            r3 = 3
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x021e }
            java.lang.Class r3 = java.lang.Integer.TYPE     // Catch:{ all -> 0x021e }
            r4[r12] = r3     // Catch:{ all -> 0x021e }
            r4[r13] = r3     // Catch:{ all -> 0x021e }
            r5 = 2
            r4[r5] = r3     // Catch:{ all -> 0x021e }
            r30 = 89278354(0x5524792, float:9.887298E-36)
            r31 = 0
            r28 = r0
            r29 = r1
            r33 = r4
            java.lang.Object r0 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)     // Catch:{ all -> 0x021e }
        L_0x0628:
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch:{ all -> 0x021e }
            r1 = 0
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch:{ all -> 0x021e }
            r2 = r0
            java.lang.Object[] r2 = (java.lang.Object[]) r2     // Catch:{ all -> 0x021e }
            r0 = 1977515802(0x75de7f1a, float:5.6409562E32)
            java.lang.Object r0 = com.facetec.sdk.jf.c((int) r0)
            if (r0 != 0) goto L_0x0674
            int r0 = android.view.View.getDefaultSize(r12, r12)
            int r27 = 24 - r0
            r0 = 48
            int r1 = android.text.TextUtils.indexOf(r14, r0, r12, r12)
            int r0 = -1 - r1
            char r0 = (char) r0
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            r30 = -1522189516(0xffffffffa5453b34, float:-1.7107085E-16)
            r31 = 0
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            int r1 = r1 + 616
            byte r3 = (byte) r12
            int r4 = r3 + 1
            byte r4 = (byte) r4
            int r5 = r4 + -1
            byte r5 = (byte) r5
            java.lang.Object[] r6 = new java.lang.Object[r13]
            J(r3, r4, r5, r6)
            r3 = r6[r12]
            r32 = r3
            java.lang.String r32 = (java.lang.String) r32
            r33 = 0
            r28 = r0
            r29 = r1
            java.lang.Object r0 = com.facetec.sdk.jf.c(r27, r28, r29, r30, r31, r32, r33)
        L_0x0674:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            r1 = 0
            r0.set(r1, r2)
            int r0 = android.widget.ExpandableListView.getPackedPositionGroup(r16)     // Catch:{ Exception -> 0x07ab }
            int r0 = r0 + 120
            byte r0 = (byte) r0     // Catch:{ Exception -> 0x07ab }
            r1 = 48
            int r1 = android.text.TextUtils.indexOf(r14, r1, r12)     // Catch:{ Exception -> 0x07ab }
            int r1 = r1 + 23
            java.lang.Object[] r3 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x07ab }
            K(r0, r1, r10, r3)     // Catch:{ Exception -> 0x07ab }
            r0 = r3[r12]     // Catch:{ Exception -> 0x07ab }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x07ab }
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ Exception -> 0x07ab }
            int r1 = android.os.Process.getGidForName(r14)     // Catch:{ Exception -> 0x07ab }
            int r1 = 69 - r1
            byte r1 = (byte) r1     // Catch:{ Exception -> 0x07ab }
            int r3 = android.widget.ExpandableListView.getPackedPositionGroup(r16)     // Catch:{ Exception -> 0x07ab }
            int r3 = 15 - r3
            java.lang.Object[] r4 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x07ab }
            K(r1, r3, r8, r4)     // Catch:{ Exception -> 0x07ab }
            r1 = r4[r12]     // Catch:{ Exception -> 0x07ab }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x07ab }
            java.lang.Class[] r3 = new java.lang.Class[r12]     // Catch:{ Exception -> 0x07ab }
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r1, r3)     // Catch:{ Exception -> 0x07ab }
            java.lang.Object[] r1 = new java.lang.Object[r12]     // Catch:{ Exception -> 0x07ab }
            r3 = 0
            java.lang.Object r0 = r0.invoke(r3, r1)     // Catch:{ Exception -> 0x07ab }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ Exception -> 0x07ab }
            long r0 = r0.longValue()     // Catch:{ Exception -> 0x07ab }
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r1 = 1975668760(0x75c25018, float:4.9264164E32)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)
            if (r1 != 0) goto L_0x06f5
            int r1 = android.graphics.Color.green(r12)
            int r3 = r1 + 24
            int r1 = android.view.View.MeasureSpec.getSize(r12)
            char r4 = (char) r1
            int r1 = android.os.Process.myTid()
            int r1 = r1 >> 22
            int r5 = r1 + 617
            byte r1 = (byte) r12
            byte r6 = (byte) r1
            byte r7 = (byte) r6
            java.lang.Object[] r8 = new java.lang.Object[r13]
            J(r1, r6, r7, r8)
            r1 = r8[r12]
            r8 = r1
            java.lang.String r8 = (java.lang.String) r8
            r9 = 0
            r6 = -1520888778(0xffffffffa5591436, float:-1.8828597E-16)
            r7 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r3, r4, r5, r6, r7, r8, r9)
        L_0x06f5:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            r3 = 0
            r1.set(r3, r0)
            goto L_0x0575
        L_0x06fd:
            r1 = r2[r0]
            int[] r1 = (int[]) r1
            r0 = r1[r12]
            r1 = r2[r13]
            int[] r1 = (int[]) r1
            r1 = r1[r12]
            if (r1 != r0) goto L_0x0778
            r0 = 4
            java.lang.Object[] r0 = new java.lang.Object[r0]
            int[] r1 = new int[r13]
            r0[r13] = r1
            int[] r3 = new int[r13]
            r4 = 2
            r0[r4] = r3
            int[] r3 = new int[r13]
            r5 = 3
            r0[r5] = r3
            r6 = r2[r4]
            int[] r6 = (int[]) r6
            r4 = r6[r12]
            r6 = r2[r13]
            int[] r6 = (int[]) r6
            r6 = r6[r12]
            r5 = r2[r5]
            int[] r5 = (int[]) r5
            r5 = r5[r12]
            r2 = r2[r12]
            java.lang.String[] r2 = (java.lang.String[]) r2
            int[] r1 = (int[]) r1
            r1[r12] = r6
            int[] r3 = (int[]) r3
            r3[r12] = r5
            r0[r12] = r2
            int r1 = java.lang.System.identityHashCode(r34)
            r2 = 1335752127(0x4f9df5bf, float:5.3002563E9)
            r2 = r2 | r1
            int r2 = ~r2
            int r2 = r2 * -301
            r3 = 864376712(0x33855788, float:6.209217E-8)
            int r2 = r2 + r3
            r3 = -1117352231(0xffffffffbd668ed9, float:-0.056288574)
            r5 = r3 | r1
            int r5 = ~r5
            int r6 = ~r1
            r7 = 219976857(0xd1c9499, float:4.825008E-31)
            r6 = r6 | r7
            int r6 = ~r6
            r5 = r5 | r6
            int r5 = r5 * -301
            int r5 = r5 + r2
            r2 = -219976858(0xfffffffff2e36b66, float:-9.0090155E30)
            r1 = r1 | r2
            int r1 = ~r1
            r1 = r1 | r3
            r2 = 301(0x12d, float:4.22E-43)
            int r1 = android.support.v4.media.session.h.k(r1, r2, r5, r4)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            r1 = r1 ^ r2
            int r2 = r1 << 5
            r1 = r1 ^ r2
            r2 = 2
            r0 = r0[r2]
            int[] r0 = (int[]) r0
            r0[r12] = r1
            return
        L_0x0778:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r2[r12]
            java.lang.String[] r1 = (java.lang.String[]) r1
            if (r1 == 0) goto L_0x07a9
        L_0x0783:
            int r2 = r1.length
            if (r12 >= r2) goto L_0x07a9
            int r2 = f9876H
            int r2 = r2 + 89
            int r3 = r2 % 128
            f9873E = r3
            r3 = 2
            int r2 = r2 % r3
            if (r2 != 0) goto L_0x079a
            r2 = r1[r12]
            r0.add(r2)
            int r12 = r12 + 85
            goto L_0x07a0
        L_0x079a:
            r2 = r1[r12]
            r0.add(r2)
            int r12 = r12 + r13
        L_0x07a0:
            int r2 = f9873E
            int r2 = r2 + 55
            int r2 = r2 % 128
            f9876H = r2
            goto L_0x0783
        L_0x07a9:
            r0 = 0
            throw r0
        L_0x07ab:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x07b1:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L_0x07b7:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x07be
            throw r1
        L_0x07be:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.n():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() {
        int i6 = f9873E + 117;
        f9876H = i6 % 128;
        if (i6 % 2 == 0) {
            this.f9903y.release();
            f9873E = (f9876H + 37) % 128;
            return;
        }
        this.f9903y.release();
        throw null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() {
        int i6 = f9873E + 105;
        f9876H = i6 % 128;
        int i9 = i6 % 2;
        this.f9891l = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() {
        a(832400421, gb.AnonymousClass2.c(), -832400414, new Object[]{this}, ae.a.a(), om.AnonymousClass5.e(), gb.AnonymousClass2.c());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() {
        a(1737993396, ae.a.a(), -1737993393, new Object[]{this}, rc.a(), op.d(), ps.a.b());
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        ay ayVar = objArr[0];
        f9876H = (f9873E + 99) % 128;
        ayVar.f9889i.setVisibility(0);
        ayVar.f9886f.b();
        ayVar.f9889i.animate().alpha(1.0f).setDuration(200).setListener((Animator.AnimatorListener) null).start();
        ayVar.f9892m.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
        if (FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT || FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT) {
            ayVar.f9885e.setVisibility(0);
            ayVar.f9885e.animate().alpha(1.0f).setDuration(500).setStartDelay(50).setListener((Animator.AnimatorListener) null).start();
            f9873E = (f9876H + 85) % 128;
        }
        bg bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{ayVar}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
        if (bgVar == null) {
            return null;
        }
        bgVar.f10053e.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).start();
        ayVar.f9890k.postDelayed(new aq.c(new Q(ayVar, 2)), 500);
        ayVar.f9890k.postDelayed(new aq.c(new Q(ayVar, 3)), 1150);
        int i6 = f9873E + 103;
        f9876H = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 52 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        ay ayVar = objArr[0];
        LayoutInflater layoutInflater = objArr[1];
        ViewGroup viewGroup = objArr[2];
        Bundle bundle = objArr[3];
        int i6 = f9873E + 55;
        f9876H = i6 % 128;
        View inflate = i6 % 2 != 0 ? layoutInflater.inflate(R.layout.facetec_facescan_fragment, viewGroup, true) : layoutInflater.inflate(R.layout.facetec_facescan_fragment, viewGroup, false);
        int i9 = f9873E + 75;
        f9876H = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 1 / 0;
        }
        return inflate;
    }

    public static /* synthetic */ void g(ay ayVar) {
        bg bgVar;
        if (!ayVar.f9879B) {
            int i6 = f9876H + 69;
            f9873E = i6 % 128;
            if (i6 % 2 == 0) {
                ayVar.f9879B = true;
                bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{ayVar}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
                if (!ayVar.c()) {
                    return;
                }
            } else {
                ayVar.f9879B = true;
                bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{ayVar}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
                if (!ayVar.c()) {
                    return;
                }
            }
            if (bgVar != null) {
                ayVar.c((Runnable) new aq.c(new O(ayVar, bgVar, 0)), true);
                f9876H = (f9873E + 123) % 128;
            }
        }
    }

    private void i() {
        f9873E = (f9876H + 29) % 128;
        ch f9 = f();
        if (f9 != null) {
            f9.a((ch.a) this.f9887g);
            this.f9887g = null;
        }
        int i6 = f9876H + 21;
        f9873E = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 8 / 0;
        }
    }

    private static /* synthetic */ Object f(Object[] objArr) {
        Handler handler;
        ay ayVar = objArr[0];
        super.onPause();
        Handler handler2 = ayVar.f9890k;
        if (handler2 != null) {
            int i6 = f9876H + 119;
            f9873E = i6 % 128;
            if (i6 % 2 != 0) {
                handler2.removeCallbacksAndMessages((Object) null);
            } else {
                handler2.removeCallbacksAndMessages((Object) null);
                throw null;
            }
        }
        Handler handler3 = ayVar.f9894o;
        if (handler3 != null) {
            handler3.removeCallbacksAndMessages((Object) null);
        }
        Handler handler4 = ayVar.f9893n;
        if (handler4 != null) {
            handler4.removeCallbacksAndMessages((Object) null);
        }
        cr crVar = ayVar.f9886f;
        if (!(crVar == null || (handler = crVar.f10608g) == null)) {
            f9873E = (f9876H + 49) % 128;
            handler.removeCallbacksAndMessages((Object) null);
            crVar.f10608g = null;
            f9876H = (f9873E + 75) % 128;
        }
        Handler handler5 = ayVar.f9901v;
        if (handler5 != null) {
            handler5.removeCallbacksAndMessages((Object) null);
            ayVar.f9901v = null;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean b(View view, MotionEvent motionEvent) {
        int i6;
        if (motionEvent.getAction() == 0) {
            f9876H = (f9873E + 23) % 128;
            this.f9885e.setAlpha(0.4f);
            i6 = f9876H + 57;
        } else {
            if (motionEvent.getAction() != 3 && motionEvent.getX() >= 0.0f) {
                if (motionEvent.getX() <= ((float) (this.f9885e.getLeft() + this.f9885e.getWidth() + 10))) {
                    int i9 = f9873E + 21;
                    f9876H = i9 % 128;
                    if (i9 % 2 == 0 ? motionEvent.getY() >= 0.0f : motionEvent.getY() >= 0.0f) {
                        if (motionEvent.getY() <= ((float) (this.f9885e.getTop() + this.f9885e.getHeight() + 10))) {
                            if (motionEvent.getAction() == 1) {
                                this.f9885e.setAlpha(1.0f);
                                this.f9885e.setEnabled(false);
                                if (((bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{this}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d())) == null) {
                                    int i10 = f9873E + 83;
                                    f9876H = i10 % 128;
                                    return i10 % 2 != 0;
                                }
                                this.f9885e.performClick();
                                i6 = f9876H + 27;
                            }
                            return true;
                        }
                    }
                }
            }
            this.f9885e.setAlpha(1.0f);
            return true;
        }
        f9873E = i6 % 128;
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Context context, bf bfVar) {
        f9873E = (f9876H + 17) % 128;
        ch f9 = f();
        if (f9 != null && !f9.d(context, bfVar.f10026h)) {
            bg bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{this}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
            if (bgVar != null) {
                f9876H = (f9873E + 47) % 128;
                bgVar.e(as.f9822p);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean e(Context context, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            f9876H = (f9873E + 69) % 128;
            du.a(context, du.d.BLIND_USER_ASSIST_FACESCAN_FEEDBACK);
        }
        int i6 = f9873E + 105;
        f9876H = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e(bg bgVar) {
        int i6 = f9873E + 39;
        f9876H = i6 % 128;
        int i9 = i6 % 2;
        bgVar.d();
        if (i9 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        ay ayVar = objArr[0];
        int i6 = f9876H;
        int i9 = i6 + 97;
        f9873E = i9 % 128;
        if (i9 % 2 != 0) {
            if (!ayVar.f9900u) {
                int i10 = (i6 + 1) % 128;
                f9873E = i10;
                if (ayVar.f9896q) {
                    int i11 = i10 + 33;
                    f9876H = i11 % 128;
                    int i12 = i11 % 2;
                    ayVar.f9889i.d();
                    ayVar.f9900u = true;
                }
            }
            return null;
        }
        boolean z9 = ayVar.f9900u;
        throw null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(bg bgVar) {
        f9876H = (f9873E + 109) % 128;
        bgVar.b();
        f9873E = (f9876H + 27) % 128;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(bg bgVar) {
        int i6 = f9873E + 7;
        f9876H = i6 % 128;
        int i9 = i6 % 2;
        bgVar.j();
        if (i9 != 0) {
            throw null;
        }
    }

    private void g() {
        a(632257668, FaceTecIDScanCustomization.c(), -632257668, new Object[]{this}, fa.AnonymousClass3.c(), qc.b.AnonymousClass4.d(), fe.b());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x002f, code lost:
        if (r14 != false) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x004f, code lost:
        if (r14 == false) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0054, code lost:
        r4 = 400;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void c(java.lang.Runnable r13, boolean r14) {
        /*
            r12 = this;
            r0 = 4
            r1 = 2
            r2 = 1
            r3 = 0
            int r4 = f9876H
            int r4 = r4 + 33
            int r5 = r4 % 128
            f9873E = r5
            int r4 = r4 % r1
            if (r4 != 0) goto L_0x0032
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r3] = r12
            int r10 = com.facetec.sdk.qc.b.AnonymousClass4.d()
            int r11 = com.facetec.sdk.fe.b()
            int r6 = com.facetec.sdk.FaceTecIDScanCustomization.c()
            int r9 = com.facetec.sdk.fa.AnonymousClass3.c()
            r7 = -632257668(0xffffffffda50837c, float:-1.46728409E16)
            r5 = 632257668(0x25af7c84, float:3.0442036E-16)
            a(r5, r6, r7, r8, r9, r10, r11)
            r4 = 35
            int r4 = r4 / r3
            if (r14 == 0) goto L_0x0051
            goto L_0x0054
        L_0x0032:
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r3] = r12
            int r10 = com.facetec.sdk.qc.b.AnonymousClass4.d()
            int r11 = com.facetec.sdk.fe.b()
            int r6 = com.facetec.sdk.FaceTecIDScanCustomization.c()
            int r9 = com.facetec.sdk.fa.AnonymousClass3.c()
            r7 = -632257668(0xffffffffda50837c, float:-1.46728409E16)
            r5 = 632257668(0x25af7c84, float:3.0442036E-16)
            a(r5, r6, r7, r8, r9, r10, r11)
            if (r14 != 0) goto L_0x0054
        L_0x0051:
            r4 = 300(0x12c, float:4.2E-43)
            goto L_0x0056
        L_0x0054:
            r4 = 400(0x190, float:5.6E-43)
        L_0x0056:
            com.facetec.sdk.cx r5 = r12.f9889i
            android.animation.AnimatorSet r6 = r5.f10709m
            if (r6 == 0) goto L_0x005f
            r6.cancel()
        L_0x005f:
            android.animation.AnimatorSet r6 = r5.f10705h
            if (r6 == 0) goto L_0x0066
            r6.cancel()
        L_0x0066:
            android.animation.AnimatorSet r5 = r5.f10711o
            if (r5 == 0) goto L_0x006d
            r5.cancel()
        L_0x006d:
            com.facetec.sdk.cx r5 = r12.f9889i
            com.facetec.sdk.aq$c r6 = new com.facetec.sdk.aq$c
            com.facetec.sdk.Q r7 = new com.facetec.sdk.Q
            r8 = 6
            r7.<init>(r12, r8)
            r6.<init>(r7)
            r5.b(r6, r14)
            java.util.concurrent.Semaphore r14 = r12.f9903y     // Catch:{ InterruptedException -> 0x008b }
            r14.acquire()     // Catch:{ InterruptedException -> 0x008b }
            int r14 = f9873E
            int r14 = r14 + 49
            int r14 = r14 % 128
            f9876H = r14
            goto L_0x008f
        L_0x008b:
            r14 = move-exception
            r14.printStackTrace()
        L_0x008f:
            android.widget.ImageView r14 = r12.f9885e
            r14.setVisibility(r0)
            android.view.View r14 = r12.f9888h
            r14.setVisibility(r0)
            android.widget.FrameLayout r14 = r12.f9892m
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r9[r3] = r14
            int r7 = com.facetec.sdk.eh.f()
            int r11 = com.facetec.sdk.ga.a()
            int r5 = com.facetec.sdk.rg.a()
            int r10 = com.facetec.sdk.hl.d()
            r6 = 824739903(0x3128883f, float:2.4524665E-9)
            r8 = -824739860(0xffffffffced777ec, float:-1.80748032E9)
            com.facetec.sdk.di.c(r5, r6, r7, r8, r9, r10, r11)
            android.widget.FrameLayout r14 = r12.f9892m
            android.view.ViewPropertyAnimator r14 = r14.animate()
            r5 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r14 = r14.alpha(r5)
            int r5 = r4 + 100
            long r5 = (long) r5
            android.view.ViewPropertyAnimator r14 = r14.setDuration(r5)
            r5 = 0
            android.view.ViewPropertyAnimator r14 = r14.setStartDelay(r5)
            r5 = 0
            android.view.ViewPropertyAnimator r14 = r14.setListener(r5)
            r14.start()
            android.animation.AnimatorSet r14 = new android.animation.AnimatorSet
            r14.<init>()
            long r4 = (long) r4
            android.animation.AnimatorSet r14 = r14.setDuration(r4)
            android.widget.LinearLayout r4 = r12.f9883b
            android.util.Property r5 = android.view.View.ALPHA
            r6 = 0
            float[] r7 = new float[r2]
            r7[r3] = r6
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r4, r5, r7)
            com.facetec.sdk.cr r7 = r12.f9886f
            float[] r8 = new float[r2]
            r8[r3] = r6
            android.animation.ObjectAnimator r7 = android.animation.ObjectAnimator.ofFloat(r7, r5, r8)
            android.widget.ImageView r8 = r12.f9885e
            float[] r9 = new float[r2]
            r9[r3] = r6
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r8, r5, r9)
            com.facetec.sdk.cr r6 = r12.f9886f
            android.util.Property r8 = android.view.View.TRANSLATION_Y
            int r9 = r6.getHeight()
            int r9 = -r9
            int r9 = r9 / r1
            float r9 = (float) r9
            float[] r10 = new float[r2]
            r10[r3] = r9
            android.animation.ObjectAnimator r6 = android.animation.ObjectAnimator.ofFloat(r6, r8, r10)
            android.animation.Animator[] r0 = new android.animation.Animator[r0]
            r0[r3] = r4
            r0[r2] = r7
            r0[r1] = r5
            r1 = 3
            r0[r1] = r6
            r14.playTogether(r0)
            r14.start()
            r13.run()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.c(java.lang.Runnable, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0049, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void d(com.facetec.sdk.co r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = f9876H     // Catch:{ all -> 0x003c }
            int r0 = r0 + 21
            int r1 = r0 % 128
            f9873E = r1     // Catch:{ all -> 0x003c }
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x004a
            r3.h()     // Catch:{ all -> 0x003c }
            com.facetec.sdk.cr r0 = r3.f9886f     // Catch:{ all -> 0x003c }
            com.facetec.sdk.co r1 = r0.f10606e     // Catch:{ all -> 0x003c }
            if (r4 == r1) goto L_0x0048
            boolean r1 = r0.f10609h     // Catch:{ all -> 0x003c }
            if (r1 == 0) goto L_0x001b
            goto L_0x0048
        L_0x001b:
            r0.f10606e = r4     // Catch:{ all -> 0x003c }
            int r4 = com.facetec.sdk.cr.a((com.facetec.sdk.co) r4)     // Catch:{ all -> 0x003c }
            boolean r1 = r0.f10609h     // Catch:{ all -> 0x003c }
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == r2) goto L_0x0028
            goto L_0x003e
        L_0x0028:
            int r1 = r0.f10605d     // Catch:{ all -> 0x003c }
            if (r4 == r1) goto L_0x003e
            r0.f10605d = r4     // Catch:{ all -> 0x003c }
            r1 = 0
            r0.f10609h = r1     // Catch:{ all -> 0x003c }
            com.facetec.sdk.du.e((int) r4)     // Catch:{ all -> 0x003c }
            android.widget.TextView r4 = r0.f10603b     // Catch:{ all -> 0x003c }
            int r0 = r0.f10605d     // Catch:{ all -> 0x003c }
            com.facetec.sdk.dg.c(r4, r0)     // Catch:{ all -> 0x003c }
            goto L_0x003e
        L_0x003c:
            r4 = move-exception
            goto L_0x0055
        L_0x003e:
            int r4 = f9876H     // Catch:{ all -> 0x003c }
            int r4 = r4 + 105
            int r4 = r4 % 128
            f9873E = r4     // Catch:{ all -> 0x003c }
            monitor-exit(r3)
            return
        L_0x0048:
            monitor-exit(r3)
            return
        L_0x004a:
            r3.h()     // Catch:{ all -> 0x003c }
            com.facetec.sdk.cr r4 = r3.f9886f     // Catch:{ all -> 0x003c }
            com.facetec.sdk.co r4 = r4.f10606e     // Catch:{ all -> 0x003c }
            r4 = 0
            throw r4     // Catch:{ all -> 0x0053 }
        L_0x0053:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x003c }
        L_0x0055:
            monitor-exit(r3)     // Catch:{ all -> 0x003c }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.d(com.facetec.sdk.co):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(bg bgVar) {
        this.f9890k.post(new aq.c(new M(bgVar, 2)));
        int i6 = f9876H + 9;
        f9873E = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private bg j() {
        return (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{this}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0050, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized void a(com.facetec.sdk.cm r3, com.facetec.sdk.ci r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            com.facetec.sdk.cm r0 = com.facetec.sdk.cm.ZOOM_FAR     // Catch:{ all -> 0x0016 }
            r1 = 0
            if (r3 != r0) goto L_0x001e
            int r3 = f9873E     // Catch:{ all -> 0x0016 }
            int r3 = r3 + 23
            int r0 = r3 % 128
            f9876H = r0     // Catch:{ all -> 0x0016 }
            int r3 = r3 % 2
            if (r3 != 0) goto L_0x0018
            r2.h()     // Catch:{ all -> 0x0016 }
            goto L_0x001e
        L_0x0016:
            r3 = move-exception
            goto L_0x0051
        L_0x0018:
            r2.h()     // Catch:{ all -> 0x0016 }
            throw r1     // Catch:{ all -> 0x001c }
        L_0x001c:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0016 }
        L_0x001e:
            com.facetec.sdk.ci r3 = com.facetec.sdk.ci.HOLD_STEADY     // Catch:{ all -> 0x0016 }
            if (r4 != r3) goto L_0x002a
            com.facetec.sdk.cx r3 = r2.f9889i     // Catch:{ all -> 0x0016 }
            r3.d()     // Catch:{ all -> 0x0016 }
            r3 = 1
            r2.f9900u = r3     // Catch:{ all -> 0x0016 }
        L_0x002a:
            com.facetec.sdk.cr r3 = r2.f9886f     // Catch:{ all -> 0x0016 }
            com.facetec.sdk.ci r0 = r3.f10602a     // Catch:{ all -> 0x0016 }
            if (r4 == r0) goto L_0x004f
            boolean r0 = r3.f10609h     // Catch:{ all -> 0x0016 }
            if (r0 == 0) goto L_0x0035
            goto L_0x004f
        L_0x0035:
            r3.f10602a = r4     // Catch:{ all -> 0x0016 }
            int r4 = com.facetec.sdk.cr.a((com.facetec.sdk.ci) r4)     // Catch:{ all -> 0x0016 }
            r3.c((int) r4)     // Catch:{ all -> 0x0016 }
            int r3 = f9876H     // Catch:{ all -> 0x0016 }
            int r3 = r3 + 103
            int r4 = r3 % 128
            f9873E = r4     // Catch:{ all -> 0x0016 }
            int r3 = r3 % 2
            if (r3 == 0) goto L_0x004c
            monitor-exit(r2)
            return
        L_0x004c:
            throw r1     // Catch:{ all -> 0x004d }
        L_0x004d:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0016 }
        L_0x004f:
            monitor-exit(r2)
            return
        L_0x0051:
            monitor-exit(r2)     // Catch:{ all -> 0x0016 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.a(com.facetec.sdk.cm, com.facetec.sdk.ci):void");
    }

    public static void e() {
        f9872A = new char[]{50154, 50116, 50120, 50112, 50115, 50138, 50145, 50171, 50122, 50137, 50153, 50125, 50119, 50170, 50126, 50113, 50124, 50114, 50117, 50128, 50141, 50143, 50139, 50118, 50055};
        f9877I = 63030;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r2.f9885e != null) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0017, code lost:
        if (r2.f9885e != null) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void b() {
        /*
            r2 = this;
            int r0 = f9873E
            int r0 = r0 + 13
            int r1 = r0 % 128
            f9876H = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0015
            android.widget.ImageView r0 = r2.f9885e
            r1 = 35
            int r1 = r1 / 0
            if (r0 == 0) goto L_0x0024
            goto L_0x0019
        L_0x0015:
            android.widget.ImageView r0 = r2.f9885e
            if (r0 == 0) goto L_0x0024
        L_0x0019:
            android.widget.ImageView r0 = r2.f9885e
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r2.f9880C
            r0.removeOnGlobalLayoutListener(r1)
        L_0x0024:
            int r0 = f9873E
            int r0 = r0 + 81
            int r1 = r0 % 128
            f9876H = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0034
            r0 = 22
            int r0 = r0 / 0
        L_0x0034:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.b():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(bg bgVar) {
        this.f9890k.post(new aq.c(new M(bgVar, 1)));
        int i6 = f9873E + 113;
        f9876H = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void d(ay ayVar) {
        f9873E = (f9876H + 65) % 128;
        bf bfVar = (bf) ayVar.getActivity();
        if (bfVar != null) {
            int i6 = f9873E + 109;
            f9876H = i6 % 128;
            if (i6 % 2 == 0) {
                bfVar.f10011N.b();
            } else {
                bfVar.f10011N.b();
                throw null;
            }
        }
        bg bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{ayVar}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
        if (!ayVar.c() || bgVar == null) {
            int i9 = f9873E + 107;
            f9876H = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 2 / 0;
                return;
            }
            return;
        }
        ayVar.i();
        bz.d(bgVar);
        if (ayVar.f9896q) {
            ao.d((Context) bgVar, ar.FT_EVENT_FACESCAN_SESSION_FAIL);
        }
        ayVar.c((Runnable) new aq.c(new O(ayVar, bgVar, 2)), false);
    }

    public final void a() {
        Semaphore semaphore;
        if (c() && (semaphore = this.f9903y) != null) {
            f9873E = (f9876H + 5) % 128;
            try {
                if (semaphore.tryAcquire(2000, TimeUnit.MILLISECONDS)) {
                    this.f9903y.release();
                    f9876H = (f9873E + 3) % 128;
                }
            } catch (InterruptedException e9) {
                e9.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: private */
    public void c(cv cvVar, cs csVar, co coVar, cn cnVar) {
        if (cvVar == cv.TIMEOUT_GO_TO_RETRY) {
            ch f9 = f();
            if (f9 != null) {
                int i6 = f9873E + 21;
                f9876H = i6 % 128;
                if (i6 % 2 != 0) {
                    f9.j();
                    f9.b(this.f9904z);
                    int i9 = 97 / 0;
                } else {
                    f9.j();
                    f9.b(this.f9904z);
                }
            }
            bg bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{this}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
            if (bgVar != null) {
                bgVar.h();
                f9873E = (f9876H + 117) % 128;
            }
        } else if (!this.f9891l || cvVar == cv.DETECTING_LIGHT_MODE) {
        } else {
            if (cvVar != cv.DETECTING_FACE_FEEDBACK) {
                ch f10 = f();
                if (f10 != null) {
                    f10.j();
                    f10.b(this.f9904z);
                    f9876H = (f9873E + 15) % 128;
                }
                d((Context) (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{this}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d()));
            } else if (c() && !this.j) {
                int i10 = f9876H + 107;
                f9873E = i10 % 128;
                if (i10 % 2 == 0) {
                    this.f9884c = coVar;
                    d(coVar);
                    int i11 = 97 / 0;
                    return;
                }
                this.f9884c = coVar;
                d(coVar);
            }
        }
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        ay ayVar = objArr[0];
        bf bfVar = (bf) ayVar.getActivity();
        if (bfVar != null) {
            f9876H = (f9873E + 67) % 128;
            bfVar.f10011N.b();
        }
        bg bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{ayVar}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
        if (ayVar.c()) {
            int i6 = f9876H + 107;
            f9873E = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            } else if (bgVar != null) {
                ayVar.i();
                bz.d(bgVar);
                if (ayVar.f9896q) {
                    ao.d((Context) bgVar, ar.FT_EVENT_FACESCAN_SESSION_FAIL);
                    f9876H = (f9873E + 89) % 128;
                }
                ayVar.c((Runnable) new aq.c(new O(ayVar, bgVar, 1)), false);
                return null;
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008e, code lost:
        if (r2 != com.facetec.sdk.ci.f10536d) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0093, code lost:
        if (r2 != com.facetec.sdk.ci.f10536d) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010e, code lost:
        if (r0.f9889i.j() == false) goto L_0x011d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x011b, code lost:
        if (r0.f9889i.j() == false) goto L_0x011d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void c(com.facetec.sdk.ay r22, com.facetec.sdk.cm r23, com.facetec.sdk.ci r24) {
        /*
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = 2
            r4 = 0
            r5 = 1
            java.lang.Object[] r9 = new java.lang.Object[r5]
            r9[r4] = r0
            int r11 = com.facetec.sdk.qc.b.AnonymousClass4.d()
            int r12 = com.facetec.sdk.qc.b.AnonymousClass4.d()
            int r7 = com.facetec.sdk.fd.a.a()
            int r10 = com.facetec.sdk.om.AnonymousClass5.e()
            r20 = -1977720292(0xffffffff8a1e621c, float:-7.6258756E-33)
            r21 = 1977720300(0x75e19dec, float:5.7200675E32)
            r6 = r20
            r8 = r21
            java.lang.Object r6 = a(r6, r7, r8, r9, r10, r11, r12)
            com.facetec.sdk.bg r6 = (com.facetec.sdk.bg) r6
            boolean r7 = r22.c()
            if (r7 == 0) goto L_0x01cb
            int r7 = f9876H
            int r7 = r7 + 57
            int r8 = r7 % 128
            f9873E = r8
            int r7 = r7 % r3
            if (r7 != 0) goto L_0x0044
            int r7 = r3 / 0
            if (r6 != 0) goto L_0x0048
            goto L_0x01cb
        L_0x0044:
            if (r6 != 0) goto L_0x0048
            goto L_0x01cb
        L_0x0048:
            com.facetec.sdk.cx r7 = r0.f9889i
            boolean r7 = r7.j()
            r8 = 0
            if (r7 == 0) goto L_0x007a
            com.facetec.sdk.ci r7 = com.facetec.sdk.ci.HOLD_STEADY
            if (r2 != r7) goto L_0x007a
            boolean r7 = r0.x
            if (r7 != 0) goto L_0x007a
            android.widget.TextView r7 = r0.f9882a
            android.view.ViewPropertyAnimator r7 = r7.animate()
            r9 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r7 = r7.alpha(r9)
            r9 = 500(0x1f4, double:2.47E-321)
            android.view.ViewPropertyAnimator r7 = r7.setDuration(r9)
            r9 = 0
            android.view.ViewPropertyAnimator r7 = r7.setStartDelay(r9)
            android.view.ViewPropertyAnimator r7 = r7.setListener(r8)
            r7.start()
            r0.x = r5
        L_0x007a:
            boolean r7 = r0.f9896q
            if (r7 != 0) goto L_0x00b2
            int r7 = f9876H
            int r7 = r7 + 19
            int r9 = r7 % 128
            f9873E = r9
            int r7 = r7 % r3
            if (r7 != 0) goto L_0x0091
            com.facetec.sdk.ci r7 = com.facetec.sdk.ci.FACE_NOT_FOUND
            r9 = 41
            int r9 = r9 / r4
            if (r2 == r7) goto L_0x00b2
            goto L_0x0095
        L_0x0091:
            com.facetec.sdk.ci r7 = com.facetec.sdk.ci.FACE_NOT_FOUND
            if (r2 == r7) goto L_0x00b2
        L_0x0095:
            r0.f9896q = r5
            boolean r7 = r0.f9899t
            if (r7 != 0) goto L_0x00af
            int r7 = f9873E
            int r7 = r7 + 109
            int r9 = r7 % 128
            f9876H = r9
            int r7 = r7 % r3
            if (r7 == 0) goto L_0x00ac
            r0.f9899t = r4
        L_0x00a8:
            com.facetec.sdk.bz.e((android.content.Context) r6)
            goto L_0x00af
        L_0x00ac:
            r0.f9899t = r5
            goto L_0x00a8
        L_0x00af:
            r6.i()
        L_0x00b2:
            boolean r6 = r22.c()
            if (r6 != 0) goto L_0x00ba
            goto L_0x01c3
        L_0x00ba:
            boolean r6 = r0.j
            if (r6 != 0) goto L_0x01c3
            com.facetec.sdk.cm r6 = r0.f9897r
            if (r6 == r1) goto L_0x00f2
            int r7 = f9873E
            int r7 = r7 + 103
            int r9 = r7 % 128
            f9876H = r9
            int r7 = r7 % r3
            if (r7 != 0) goto L_0x00f1
            if (r6 == 0) goto L_0x00ec
            java.lang.Object[] r12 = new java.lang.Object[r5]
            r12[r4] = r0
            int r14 = com.facetec.sdk.qc.b.AnonymousClass4.d()
            int r15 = com.facetec.sdk.fe.b()
            int r10 = com.facetec.sdk.FaceTecIDScanCustomization.c()
            int r13 = com.facetec.sdk.fa.AnonymousClass3.c()
            r11 = -632257668(0xffffffffda50837c, float:-1.46728409E16)
            r9 = 632257668(0x25af7c84, float:3.0442036E-16)
            a(r9, r10, r11, r12, r13, r14, r15)
        L_0x00ec:
            r0.f9897r = r1
            r0.f9900u = r4
            goto L_0x00f2
        L_0x00f1:
            throw r8
        L_0x00f2:
            com.facetec.sdk.cm r6 = com.facetec.sdk.cm.ZOOM_CLOSE
            if (r1 != r6) goto L_0x01c0
            int r6 = f9873E
            int r6 = r6 + 115
            int r7 = r6 % 128
            f9876H = r7
            int r6 = r6 % r3
            if (r6 == 0) goto L_0x0111
            java.lang.String r3 = com.facetec.sdk.as.f9820n
            com.facetec.sdk.C0497q.f12654c = r3
            com.facetec.sdk.cx r3 = r0.f9889i
            boolean r3 = r3.j()
            r6 = 45
            int r6 = r6 / r4
            if (r3 != 0) goto L_0x01c0
            goto L_0x011d
        L_0x0111:
            java.lang.String r3 = com.facetec.sdk.as.f9820n
            com.facetec.sdk.C0497q.f12654c = r3
            com.facetec.sdk.cx r3 = r0.f9889i
            boolean r3 = r3.j()
            if (r3 != 0) goto L_0x01c0
        L_0x011d:
            com.facetec.sdk.Q r3 = new com.facetec.sdk.Q
            r6 = 4
            r3.<init>(r0, r6)
            com.facetec.sdk.db.d(r3)
            com.facetec.sdk.cx r3 = r0.f9889i
            r3.setOvalHasExpanded(r5)
            android.animation.AnimatorSet r6 = r3.f10709m
            r3.d(r6)
            boolean r3 = com.facetec.sdk.du.d()
            if (r3 == 0) goto L_0x015f
            java.lang.Object[] r3 = new java.lang.Object[r5]
            r3[r4] = r0
            int r18 = com.facetec.sdk.qc.b.AnonymousClass4.d()
            int r19 = com.facetec.sdk.qc.b.AnonymousClass4.d()
            int r14 = com.facetec.sdk.fd.a.a()
            int r17 = com.facetec.sdk.om.AnonymousClass5.e()
            r13 = r20
            r15 = r21
            r16 = r3
            java.lang.Object r3 = a(r13, r14, r15, r16, r17, r18, r19)
            com.facetec.sdk.bg r3 = (com.facetec.sdk.bg) r3
            int r6 = com.facetec.sdk.R.string.FaceTec_accessibility_feedback_move_phone_closer
            java.lang.String r6 = r0.getString(r6)
            com.facetec.sdk.du.b(r3, r6)
        L_0x015f:
            com.facetec.sdk.FaceTecCustomization r3 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecVocalGuidanceCustomization r3 = r3.vocalGuidanceCustomization
            com.facetec.sdk.FaceTecVocalGuidanceCustomization$VocalGuidanceMode r3 = r3.mode
            com.facetec.sdk.FaceTecVocalGuidanceCustomization$VocalGuidanceMode r6 = com.facetec.sdk.FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE
            if (r3 != r6) goto L_0x019c
            java.lang.Object[] r3 = new java.lang.Object[r5]
            r3[r4] = r0
            int r18 = com.facetec.sdk.qc.b.AnonymousClass4.d()
            int r19 = com.facetec.sdk.qc.b.AnonymousClass4.d()
            int r14 = com.facetec.sdk.fd.a.a()
            int r17 = com.facetec.sdk.om.AnonymousClass5.e()
            r13 = r20
            r15 = r21
            r16 = r3
            java.lang.Object r3 = a(r13, r14, r15, r16, r17, r18, r19)
            com.facetec.sdk.bg r3 = (com.facetec.sdk.bg) r3
            com.facetec.sdk.du$d r4 = com.facetec.sdk.du.d.FACE_CAPTURE_MOVE_CLOSER_AUTOMATIC
            com.facetec.sdk.du.a(r3, r4)
            android.os.Handler r3 = new android.os.Handler
            r3.<init>()
            r0.f9901v = r3
            java.lang.Runnable r4 = r0.f9881D
            r5 = 4500(0x1194, double:2.2233E-320)
            r3.postDelayed(r4, r5)
        L_0x019c:
            com.facetec.sdk.FaceTecCustomization r3 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecFeedbackCustomization r3 = r3.f9363l
            boolean r3 = r3.enablePulsatingText
            if (r3 == 0) goto L_0x01bb
            android.os.Handler r3 = new android.os.Handler
            r3.<init>()
            r0.f9893n = r3
            com.facetec.sdk.aq$c r4 = new com.facetec.sdk.aq$c
            com.facetec.sdk.Q r5 = new com.facetec.sdk.Q
            r6 = 5
            r5.<init>(r0, r6)
            r4.<init>(r5)
            r5 = 3000(0xbb8, double:1.482E-320)
            r3.postDelayed(r4, r5)
        L_0x01bb:
            com.facetec.sdk.df r3 = com.facetec.sdk.df.FACE_SCAN_ZOOMED
            com.facetec.sdk.C0497q.b((com.facetec.sdk.df) r3)
        L_0x01c0:
            r22.a(r23, r24)
        L_0x01c3:
            int r0 = f9876H
            int r0 = r0 + 117
            int r0 = r0 % 128
            f9873E = r0
        L_0x01cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ay.c(com.facetec.sdk.ay, com.facetec.sdk.cm, com.facetec.sdk.ci):void");
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        ay ayVar = objArr[0];
        ayVar.f9879B = false;
        bf bfVar = (bf) ayVar.getActivity();
        if (bfVar != null) {
            int i6 = f9873E + 89;
            f9876H = i6 % 128;
            if (i6 % 2 == 0) {
                bfVar.f10011N.b();
            } else {
                bfVar.f10011N.b();
                throw null;
            }
        }
        bg bgVar = (bg) a(-1977720292, fd.a.a(), 1977720300, new Object[]{ayVar}, om.AnonymousClass5.e(), qc.b.AnonymousClass4.d(), qc.b.AnonymousClass4.d());
        if (bgVar != null) {
            ayVar.i();
            if (ayVar.f9899t) {
                f9873E = (f9876H + 113) % 128;
                bz.b((Context) bgVar);
                ayVar.f9899t = false;
            }
            if (ayVar.f9895p) {
                int i9 = f9876H;
                int i10 = i9 + 89;
                f9873E = i10 % 128;
                int i11 = i10 % 2;
                try {
                    ayVar.f9895p = false;
                    f9873E = (i9 + 35) % 128;
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
            }
            ao.d((Context) bgVar, ar.FT_EVENT_FACESCAN_SESSION_SUCCESS);
            ayVar.f9890k.post(new M(bgVar, 0));
        }
        return null;
    }
}
