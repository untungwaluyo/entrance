package com.facetec.sdk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Property;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.aq;
import com.facetec.sdk.ch;
import com.facetec.sdk.dc;
import com.facetec.sdk.gd;
import com.facetec.sdk.qj;
import java.lang.reflect.Method;
import java.util.Timer;
import java.util.TimerTask;

public final class bn extends aq {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static char ad = 40753;
    private static char ae = 34356;
    private static char ag = 43070;
    private static char ah = 22720;

    /* renamed from: A  reason: collision with root package name */
    private ImageView f10131A;

    /* renamed from: B  reason: collision with root package name */
    private RelativeLayout f10132B;

    /* renamed from: C  reason: collision with root package name */
    private RelativeLayout f10133C;

    /* renamed from: D  reason: collision with root package name */
    private LinearLayout f10134D;

    /* renamed from: E  reason: collision with root package name */
    private LinearLayout f10135E;

    /* renamed from: F  reason: collision with root package name */
    private RelativeLayout f10136F;

    /* renamed from: G  reason: collision with root package name */
    private RelativeLayout f10137G;
    /* access modifiers changed from: private */

    /* renamed from: H  reason: collision with root package name */
    public ImageView f10138H;

    /* renamed from: I  reason: collision with root package name */
    private RelativeLayout f10139I;

    /* renamed from: J  reason: collision with root package name */
    private RelativeLayout f10140J;

    /* renamed from: K  reason: collision with root package name */
    private RelativeLayout f10141K;
    /* access modifiers changed from: private */

    /* renamed from: L  reason: collision with root package name */
    public LinearLayout f10142L;
    /* access modifiers changed from: private */

    /* renamed from: M  reason: collision with root package name */
    public RelativeLayout f10143M;

    /* renamed from: N  reason: collision with root package name */
    private ImageView f10144N;

    /* renamed from: O  reason: collision with root package name */
    private boolean f10145O = false;

    /* renamed from: P  reason: collision with root package name */
    private boolean f10146P = false;
    private boolean Q = false;

    /* renamed from: R  reason: collision with root package name */
    private boolean f10147R = false;

    /* renamed from: S  reason: collision with root package name */
    private RelativeLayout f10148S;

    /* renamed from: T  reason: collision with root package name */
    private Handler f10149T;

    /* renamed from: U  reason: collision with root package name */
    private Timer f10150U;

    /* renamed from: V  reason: collision with root package name */
    private boolean f10151V = false;

    /* renamed from: W  reason: collision with root package name */
    private FrameLayout f10152W;

    /* renamed from: X  reason: collision with root package name */
    private ak f10153X;

    /* renamed from: Y  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f10154Y = new ViewTreeObserver.OnGlobalLayoutListener() {
        public final void onGlobalLayout() {
            bn bnVar = bn.this;
            if (!bnVar.f10168n) {
                bnVar.f10168n = true;
                bnVar.i();
                float a3 = di.a();
                float e9 = di.e();
                int d9 = (int) (ba.d(35) * a3 * e9);
                int d10 = (int) (ba.d(50) * a3 * e9);
                int j = pl.j();
                int d11 = gd.AnonymousClass9.d();
                int intValue = ((Integer) di.c(pl.j(), -522567958, j, 522567998, new Object[0], qj.a.e(), d11)).intValue();
                float f9 = (float) intValue;
                float f10 = f9 / 2.0f;
                int round = Math.round(f10);
                int round2 = Math.round(f10);
                int i6 = (int) (20.0f * a3 * e9);
                int j5 = di.j();
                int i9 = (int) (a3 * 16.0f * e9);
                int round3 = Math.round(f10);
                bn.this.h();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bn.this.f10142L.getLayoutParams();
                layoutParams.setMargins(intValue, 0, intValue, intValue);
                bn.this.f10142L.setLayoutParams(layoutParams);
                bn.this.f10142L.requestLayout();
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) bn.this.f10143M.getLayoutParams();
                layoutParams2.setMargins(intValue, 0, intValue, intValue);
                layoutParams2.height = d10;
                bn.this.f10143M.setLayoutParams(layoutParams2);
                bn.this.f10143M.requestLayout();
                bn.this.f10161f.setLayoutParams(new LinearLayout.LayoutParams(-1, d10));
                bn.this.f10161f.requestLayout();
                new LinearLayout.LayoutParams(-1, d10).setMargins(0, 0, 0, intValue);
                float e10 = (((float) dm.e().width) * di.e()) - ((float) (intValue << 1));
                int i10 = (int) e10;
                bn.this.f10142L.getLayoutParams().width = i10;
                bn.this.f10142L.requestLayout();
                bn.this.f10160e.getLayoutParams().width = i10;
                bn.this.f10160e.requestLayout();
                float min = Math.min(Math.max((float) d10, e10 / 2.0f), (e10 - f9) / 2.0f);
                bn.this.f10164i.getLayoutParams().width = (int) ((((float) bn.this.f10158c.getWidth()) - (min * 2.0f)) / 3.0f);
                int i11 = (int) min;
                bn.this.f10162g.getLayoutParams().width = i11;
                bn.this.f10156a.getLayoutParams().width = i11;
                ((LinearLayout.LayoutParams) bn.this.f10162g.getLayoutParams()).weight = 0.0f;
                ((LinearLayout.LayoutParams) bn.this.f10156a.getLayoutParams()).weight = 0.0f;
                bn.this.f10162g.requestLayout();
                bn.this.f10156a.requestLayout();
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) bn.this.f10159d.getLayoutParams();
                layoutParams3.setMargins(round, round, 0, round);
                layoutParams3.setMarginStart(round);
                layoutParams3.setMarginEnd(round);
                bn.this.f10159d.setLayoutParams(layoutParams3);
                bn.this.f10159d.setPadding(round, round, round, round);
                bn.this.f10159d.getLayoutParams().height = d9;
                bn.this.f10159d.getLayoutParams().width = d9;
                bn.this.f10159d.requestLayout();
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) bn.this.f10138H.getLayoutParams();
                layoutParams4.width = -2;
                layoutParams4.height = -2;
                layoutParams4.setMargins(0, round, round, round);
                layoutParams4.setMarginStart(round);
                layoutParams4.setMarginEnd(round);
                bn.this.f10138H.setLayoutParams(layoutParams4);
                bn.this.f10138H.setPadding(round2, round2, round2, round2);
                bn.this.f10138H.getLayoutParams().height = d9;
                bn.this.f10138H.getLayoutParams().width = d9;
                bn.this.f10138H.requestLayout();
                if (FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT) {
                    ((RelativeLayout.LayoutParams) bn.this.f10138H.getLayoutParams()).addRule(20);
                } else {
                    ((RelativeLayout.LayoutParams) bn.this.f10138H.getLayoutParams()).addRule(21);
                }
                float f11 = (float) i6;
                bn.this.f10161f.setTextSize(2, f11);
                bn.this.f10162g.setTextSize(2, f11);
                bn.this.f10156a.setTextSize(2, f11);
                bn.this.f10160e.setTextSize(2, f11);
                bn.this.x.setTextSize(2, (float) j5);
                bn.this.f10175u.setTextSize(2, f11);
                bn.this.f10176v.setTextSize(2, f11);
                bn.this.f10175u.setPadding(round3, round3, round3, round3);
                bn.this.f10176v.setPadding(round3, round3, round3, round3);
                bn.this.f10157b.setTextSize(2, (float) i9);
                int j9 = pl.j();
                int i12 = j9;
                Object[] objArr = new Object[0];
                int intValue2 = ((Integer) di.c(pl.j(), -522567958, i12, 522567998, objArr, qj.a.e(), gd.AnonymousClass9.d())).intValue();
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) bn.this.x.getLayoutParams();
                layoutParams5.setMarginStart(intValue2);
                layoutParams5.setMarginEnd(intValue2);
                bn.this.x.setLayoutParams(layoutParams5);
                bn.this.x.requestLayout();
            }
        }
    };

    /* renamed from: Z  reason: collision with root package name */
    private TimerTask f10155Z = new dk(new B0(this, 17));
    /* access modifiers changed from: package-private */

    /* renamed from: a  reason: collision with root package name */
    public C0467b f10156a;
    private dc aa;
    private boolean ab;
    private boolean ac;

    /* renamed from: b  reason: collision with root package name */
    TextView f10157b;

    /* renamed from: c  reason: collision with root package name */
    RelativeLayout f10158c;

    /* renamed from: d  reason: collision with root package name */
    ImageView f10159d;
    /* access modifiers changed from: package-private */

    /* renamed from: e  reason: collision with root package name */
    public C0467b f10160e;
    /* access modifiers changed from: package-private */

    /* renamed from: f  reason: collision with root package name */
    public C0467b f10161f;
    /* access modifiers changed from: package-private */

    /* renamed from: g  reason: collision with root package name */
    public C0467b f10162g;

    /* renamed from: h  reason: collision with root package name */
    c f10163h = c.FRONT;

    /* renamed from: i  reason: collision with root package name */
    View f10164i;
    bv j;

    /* renamed from: k  reason: collision with root package name */
    bf f10165k;

    /* renamed from: l  reason: collision with root package name */
    final ch.b f10166l = new E0(this);

    /* renamed from: m  reason: collision with root package name */
    boolean f10167m = false;

    /* renamed from: n  reason: collision with root package name */
    boolean f10168n = false;

    /* renamed from: o  reason: collision with root package name */
    boolean f10169o = false;

    /* renamed from: p  reason: collision with root package name */
    private bl f10170p;

    /* renamed from: q  reason: collision with root package name */
    private RelativeLayout f10171q;

    /* renamed from: r  reason: collision with root package name */
    private RelativeLayout f10172r;

    /* renamed from: s  reason: collision with root package name */
    private br f10173s;

    /* renamed from: t  reason: collision with root package name */
    private RelativeLayout f10174t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public TextView f10175u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public TextView f10176v;

    /* renamed from: w  reason: collision with root package name */
    private RelativeLayout f10177w;
    /* access modifiers changed from: private */
    public TextView x;

    /* renamed from: y  reason: collision with root package name */
    private ImageView f10178y;

    /* renamed from: z  reason: collision with root package name */
    private LinearLayout f10179z;

    /* renamed from: com.facetec.sdk.bn$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10185a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10186b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f10187c;

        /* JADX WARNING: Can't wrap try/catch for region: R(24:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|28|30) */
        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|28|30) */
        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|28|30) */
        /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x005e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0068 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0072 */
        static {
            /*
                com.facetec.sdk.ck[] r0 = com.facetec.sdk.ck.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10185a = r0
                r1 = 1
                com.facetec.sdk.ck r2 = com.facetec.sdk.ck.KEEP_SCANNING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f10185a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.ck r3 = com.facetec.sdk.ck.END_SCAN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f10185a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.ck r4 = com.facetec.sdk.ck.PRESENT_MANUAL_CAPTURE_BUTTON     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                com.facetec.sdk.cl[] r3 = com.facetec.sdk.cl.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f10187c = r3
                com.facetec.sdk.cl r4 = com.facetec.sdk.cl.ID_IMAGE_HOLD_STEADY     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r3 = f10187c     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.facetec.sdk.cl r4 = com.facetec.sdk.cl.ID_IMAGE_FACE_NOT_FOUND     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r3 = f10187c     // Catch:{ NoSuchFieldError -> 0x004d }
                com.facetec.sdk.cl r4 = com.facetec.sdk.cl.ID_IMAGE_BLURRY     // Catch:{ NoSuchFieldError -> 0x004d }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation[] r3 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f10186b = r3
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT     // Catch:{ NoSuchFieldError -> 0x005e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                int[] r1 = f10186b     // Catch:{ NoSuchFieldError -> 0x0068 }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r3 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT     // Catch:{ NoSuchFieldError -> 0x0068 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0068 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0068 }
            L_0x0068:
                int[] r0 = f10186b     // Catch:{ NoSuchFieldError -> 0x0072 }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r1 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0072 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0072 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0072 }
            L_0x0072:
                int[] r0 = f10186b     // Catch:{ NoSuchFieldError -> 0x007d }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r1 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.DISABLED     // Catch:{ NoSuchFieldError -> 0x007d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bn.AnonymousClass5.<clinit>():void");
        }
    }

    public enum c {
        FRONT,
        BACK
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r5, int r6, short r7) {
        /*
            int r6 = r6 + 4
            byte[] r0 = $$a
            int r5 = r5 * 4
            int r1 = r5 + 1
            int r7 = r7 * 4
            int r7 = 117 - r7
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L_0x0014
            r3 = r5
            r7 = r6
            goto L_0x0029
        L_0x0014:
            r4 = r7
            r7 = r6
            r6 = r4
        L_0x0017:
            int r2 = r2 + 1
            byte r3 = (byte) r6
            int r7 = r7 + 1
            r1[r2] = r3
            if (r2 != r5) goto L_0x0027
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            return r5
        L_0x0027:
            byte r3 = r0[r7]
        L_0x0029:
            int r6 = r6 + r3
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bn.$$c(short, int, short):java.lang.String");
    }

    static {
        init$0();
    }

    private static void af(String str, int i6, Object[] objArr) {
        Object obj;
        int i9 = 1;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hi hiVar = new hi();
        char[] cArr2 = new char[cArr.length];
        hiVar.f11810a = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = hiVar.f11810a;
            if (i10 < cArr.length) {
                cArr3[0] = cArr[i10];
                cArr3[i9] = cArr[i10 + i9];
                int i11 = 58224;
                int i12 = 0;
                while (i12 < 16) {
                    char c9 = cArr3[i9];
                    char c10 = cArr3[0];
                    char[] cArr4 = cArr;
                    int i13 = (c10 + i11) ^ ((c10 << 4) + ((char) ((int) (((long) ae) ^ -3091661611424409753L))));
                    int i14 = c10 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(ad);
                        objArr2[2] = Integer.valueOf(i14);
                        objArr2[1] = Integer.valueOf(i13);
                        objArr2[0] = Integer.valueOf(c9);
                        Object c11 = jf.c(1517008257);
                        if (c11 == null) {
                            int i15 = 25 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                            Class cls = Integer.TYPE;
                            char offsetBefore = (char) (TextUtils.getOffsetBefore("", 0) + 636);
                            c11 = jf.c(i15, offsetBefore, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 95, -1963920977, false, "x", new Class[]{cls, cls, cls, cls});
                        }
                        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                        cArr3[1] = charValue;
                        char c12 = cArr3[0];
                        int i16 = (charValue + i11) ^ ((charValue << 4) + ((char) ((int) (((long) ah) ^ -3091661611424409753L))));
                        int i17 = charValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(ag);
                        objArr3[2] = Integer.valueOf(i17);
                        objArr3[1] = Integer.valueOf(i16);
                        objArr3[0] = Integer.valueOf(c12);
                        Object c13 = jf.c(1517008257);
                        if (c13 == null) {
                            int resolveSizeAndState = 96 - View.resolveSizeAndState(0, 0, 0);
                            Class cls2 = Integer.TYPE;
                            c13 = jf.c(24 - (Process.myPid() >> 22), (char) (636 - View.MeasureSpec.getMode(0)), resolveSizeAndState, -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
                        }
                        cArr3[0] = ((Character) ((Method) c13).invoke((Object) null, objArr3)).charValue();
                        i11 -= 40503;
                        i9 = 1;
                        i12++;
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
                int i18 = hiVar.f11810a;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = hiVar;
                objArr4[0] = hiVar;
                Object c14 = jf.c(-1573561634);
                if (c14 == null) {
                    byte b9 = (byte) 0;
                    byte b10 = (byte) (b9 - 1);
                    String $$c = $$c(b9, b10, (byte) (b10 + 1));
                    Class<Object> cls3 = Object.class;
                    c14 = jf.c((Process.myPid() >> 22) + 24, (char) (TextUtils.lastIndexOf("", '0') + 11928), 1971 - TextUtils.indexOf("", "", 0), 1924013808, false, $$c, new Class[]{cls3, cls3});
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

    public static void init$0() {
        $$a = new byte[]{66, 93, -22, -50};
        $$b = 59;
    }

    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f10165k = (bf) activity;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.facetec_idscan_fragment, viewGroup, false);
    }

    public final void onDestroy() {
        super.onDestroy();
        g();
        t();
        i();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x04b7, code lost:
        if (r6 != 4) goto L_0x04dc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onViewCreated(android.view.View r23, android.os.Bundle r24) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = 21
            r3 = 2
            r4 = 0
            r5 = 1
            super.onViewCreated(r23, r24)
            android.os.Handler r6 = new android.os.Handler
            r6.<init>()
            r0.f10149T = r6
            int r6 = com.facetec.sdk.R.id.idTypeLayout
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10171q = r6
            int r6 = com.facetec.sdk.R.id.cameraLayout
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10172r = r6
            int r6 = com.facetec.sdk.R.id.idCaptureFrameView
            android.view.View r6 = r1.findViewById(r6)
            com.facetec.sdk.br r6 = (com.facetec.sdk.br) r6
            r0.f10173s = r6
            int r6 = com.facetec.sdk.R.id.reviewInstructionsText
            android.view.View r6 = r1.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            r0.f10176v = r6
            int r6 = com.facetec.sdk.R.id.captureInstructionsText
            android.view.View r6 = r1.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            r0.f10175u = r6
            int r6 = com.facetec.sdk.R.id.tapToFocusMessageText
            android.view.View r6 = r1.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            r0.f10157b = r6
            int r6 = com.facetec.sdk.R.id.reviewImageView
            android.view.View r6 = r1.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0.f10178y = r6
            int r6 = com.facetec.sdk.R.id.takePictureButton
            android.view.View r6 = r1.findViewById(r6)
            com.facetec.sdk.b r6 = (com.facetec.sdk.C0467b) r6
            r0.f10160e = r6
            int r6 = com.facetec.sdk.R.id.retakePictureButton
            android.view.View r6 = r1.findViewById(r6)
            com.facetec.sdk.b r6 = (com.facetec.sdk.C0467b) r6
            r0.f10156a = r6
            int r6 = com.facetec.sdk.R.id.acceptPictureButton
            android.view.View r6 = r1.findViewById(r6)
            com.facetec.sdk.b r6 = (com.facetec.sdk.C0467b) r6
            r0.f10162g = r6
            int r6 = com.facetec.sdk.R.id.shutterEffectContainer
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10132B = r6
            int r6 = com.facetec.sdk.R.id.reviewButtonsContainer
            android.view.View r6 = r1.findViewById(r6)
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r0.f10134D = r6
            int r6 = com.facetec.sdk.R.id.flashButton
            android.view.View r6 = r1.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0.f10138H = r6
            int r6 = com.facetec.sdk.R.id.parentLayout
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10158c = r6
            int r6 = com.facetec.sdk.R.id.cameraContainer
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10139I = r6
            int r6 = com.facetec.sdk.R.id.parentInterfaceLayout
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10174t = r6
            int r6 = com.facetec.sdk.R.id.cancelButton
            android.view.View r6 = r1.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0.f10159d = r6
            int r6 = com.facetec.sdk.R.id.continueButton
            android.view.View r6 = r1.findViewById(r6)
            com.facetec.sdk.b r6 = (com.facetec.sdk.C0467b) r6
            r0.f10161f = r6
            int r6 = com.facetec.sdk.R.id.selectionHeader
            android.view.View r6 = r1.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            r0.x = r6
            int r6 = com.facetec.sdk.R.id.selectionButtonLayout
            android.view.View r6 = r1.findViewById(r6)
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r0.f10142L = r6
            int r6 = com.facetec.sdk.R.id.interfaceButtonLayout
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10143M = r6
            int r6 = com.facetec.sdk.R.id.idTypeLayoutBackground
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10140J = r6
            int r6 = com.facetec.sdk.R.id.idTypeLayoutContent
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10141K = r6
            int r6 = com.facetec.sdk.R.id.cameraTransitionView
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10177w = r6
            int r6 = com.facetec.sdk.R.id.selectionDocumentImageLayout
            android.view.View r6 = r1.findViewById(r6)
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r0.f10179z = r6
            int r6 = com.facetec.sdk.R.id.selectionDocumentImage
            android.view.View r6 = r1.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0.f10131A = r6
            int r6 = com.facetec.sdk.R.id.instructionsContainer
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10133C = r6
            int r6 = com.facetec.sdk.R.id.selectionMainLayout
            android.view.View r6 = r1.findViewById(r6)
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r0.f10135E = r6
            int r6 = com.facetec.sdk.R.id.focusAnimationView
            android.view.View r6 = r1.findViewById(r6)
            com.facetec.sdk.bl r6 = (com.facetec.sdk.bl) r6
            r0.f10170p = r6
            int r6 = com.facetec.sdk.R.id.reviewButtonSeparator
            android.view.View r6 = r1.findViewById(r6)
            r0.f10164i = r6
            int r6 = com.facetec.sdk.R.id.focusMessageContainer
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10136F = r6
            int r6 = com.facetec.sdk.R.id.croppedFrame
            android.view.View r6 = r1.findViewById(r6)
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r0.f10137G = r6
            int r6 = com.facetec.sdk.R.id.securingCameraFragmentContainer
            android.view.View r6 = r1.findViewById(r6)
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r0.f10152W = r6
            int r6 = com.facetec.sdk.R.id.mainBrandingImageView
            android.view.View r6 = r1.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0.f10144N = r6
            int r6 = com.facetec.sdk.R.id.mainTransitionView
            android.view.View r1 = r1.findViewById(r6)
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            r0.f10148S = r1
            com.facetec.sdk.FaceTecCustomization r1 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecIDScanCustomization r1 = r1.f9359g
            int r6 = r1.selectionScreenDocumentImage
            if (r6 == 0) goto L_0x0178
            goto L_0x017a
        L_0x0178:
            int r6 = com.facetec.sdk.R.drawable.facetec_document
        L_0x017a:
            int r7 = r1.activeTorchButtonImage
            if (r7 == 0) goto L_0x017f
            goto L_0x0181
        L_0x017f:
            int r7 = com.facetec.sdk.R.drawable.facetec_active_torch
        L_0x0181:
            int r8 = r1.inactiveTorchButtonImage
            if (r8 == 0) goto L_0x0186
            goto L_0x0188
        L_0x0186:
            int r8 = com.facetec.sdk.R.drawable.facetec_inactive_torch
        L_0x0188:
            r1.selectionScreenDocumentImage = r6
            r1.activeTorchButtonImage = r7
            r1.inactiveTorchButtonImage = r8
            android.os.Bundle r1 = r22.getArguments()
            java.lang.String r6 = "overzoomedDocument"
            boolean r1 = r1.getBoolean(r6)
            android.os.Bundle r6 = r22.getArguments()
            java.lang.String r7 = "isStandaloneIDScan"
            boolean r6 = r6.getBoolean(r7)
            r0.Q = r6
            android.widget.RelativeLayout r6 = r0.f10158c
            java.lang.Object[] r11 = new java.lang.Object[r5]
            r11[r4] = r6
            int r9 = com.facetec.sdk.eh.f()
            int r13 = com.facetec.sdk.ga.a()
            int r7 = com.facetec.sdk.rg.a()
            int r12 = com.facetec.sdk.hl.d()
            r15 = 824739903(0x3128883f, float:2.4524665E-9)
            r17 = -824739860(0xffffffffced777ec, float:-1.80748032E9)
            r8 = r15
            r10 = r17
            com.facetec.sdk.di.c(r7, r8, r9, r10, r11, r12, r13)
            android.widget.RelativeLayout r6 = r0.f10148S
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r7[r4] = r6
            int r16 = com.facetec.sdk.eh.f()
            int r20 = com.facetec.sdk.ga.a()
            int r14 = com.facetec.sdk.rg.a()
            int r19 = com.facetec.sdk.hl.d()
            r18 = r7
            com.facetec.sdk.di.c(r14, r15, r16, r17, r18, r19, r20)
            android.widget.TextView r6 = r0.x
            com.facetec.sdk.FaceTecCustomization r7 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecIDScanCustomization r7 = r7.f9359g
            android.graphics.Typeface r7 = r7.headerFont
            r6.setTypeface(r7)
            android.widget.TextView r6 = r0.f10176v
            com.facetec.sdk.FaceTecCustomization r7 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecIDScanCustomization r7 = r7.f9359g
            android.graphics.Typeface r7 = r7.subtextFont
            r6.setTypeface(r7)
            android.widget.TextView r6 = r0.f10175u
            com.facetec.sdk.FaceTecCustomization r7 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecIDScanCustomization r7 = r7.f9359g
            android.graphics.Typeface r7 = r7.subtextFont
            r6.setTypeface(r7)
            android.widget.TextView r6 = r0.f10157b
            com.facetec.sdk.FaceTecCustomization r7 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecIDScanCustomization r7 = r7.f9359g
            android.graphics.Typeface r7 = r7.captureScreenFocusMessageFont
            r6.setTypeface(r7)
            android.widget.TextView r6 = r0.x
            r7 = 0
            r8 = 1066192077(0x3f8ccccd, float:1.1)
            r6.setLineSpacing(r7, r8)
            android.widget.TextView r6 = r0.x
            int r7 = com.facetec.sdk.R.string.FaceTec_idscan_type_selection_header
            com.facetec.sdk.dg.c(r6, r7)
            com.facetec.sdk.b r6 = r0.f10161f
            int r7 = com.facetec.sdk.R.string.FaceTec_action_continue
            com.facetec.sdk.dg.c(r6, r7)
            float r6 = com.facetec.sdk.di.a()
            float r7 = com.facetec.sdk.di.e()
            float r6 = r6 * r7
            android.widget.ImageView r7 = r0.f10144N
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            r8 = 18
            float r8 = com.facetec.sdk.ba.d((int) r8)
            float r8 = r8 * r6
            int r8 = java.lang.Math.round(r8)
            r7.height = r8
            android.widget.ImageView r7 = r0.f10144N
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r7 = (android.widget.RelativeLayout.LayoutParams) r7
            java.lang.Object[] r12 = new java.lang.Object[r4]
            int r10 = com.facetec.sdk.pl.j()
            int r14 = com.facetec.sdk.gd.AnonymousClass9.d()
            int r8 = com.facetec.sdk.pl.j()
            int r13 = com.facetec.sdk.qj.a.e()
            r16 = -522567958(0xffffffffe0da3eea, float:-1.2581011E20)
            r18 = 522567998(0x1f25c13e, float:3.5099955E-20)
            r9 = r16
            r11 = r18
            java.lang.Object r8 = com.facetec.sdk.di.c(r8, r9, r10, r11, r12, r13, r14)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            r7.topMargin = r8
            android.app.Activity r7 = r22.getActivity()
            int r7 = com.facetec.sdk.di.e((android.content.Context) r7)
            com.facetec.sdk.bf r8 = r0.f10165k
            android.graphics.drawable.Drawable r7 = K.e.e(r8, r7)
            android.app.Activity r8 = r22.getActivity()
            int r8 = com.facetec.sdk.di.a((android.content.Context) r8)
            com.facetec.sdk.bf r9 = r0.f10165k
            android.graphics.drawable.Drawable r8 = K.e.e(r9, r8)
            boolean r9 = r0.Q
            r10 = 8
            if (r9 == 0) goto L_0x02ef
            r8 = 187(0xbb, float:2.62E-43)
            r9 = 255(0xff, float:3.57E-43)
            int r8 = android.graphics.Color.argb(r9, r8, r8, r8)
            android.widget.ImageView r11 = r0.f10144N
            r11.setImageDrawable(r7)
            android.widget.ImageView r7 = r0.f10144N
            r7.setVisibility(r4)
            com.facetec.sdk.FaceTecCustomization r7 = com.facetec.sdk.FaceTecSDK.f9398a
            boolean r7 = r7.f9356d
            if (r7 != 0) goto L_0x0307
            com.facetec.sdk.bf r7 = r0.f10165k
            java.util.ArrayList r11 = new java.util.ArrayList
            com.facetec.sdk.bf r12 = r0.f10165k
            int r12 = com.facetec.sdk.di.b((android.content.Context) r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r8)
            java.lang.Integer[] r14 = new java.lang.Integer[r3]
            r14[r4] = r12
            r14[r5] = r13
            java.util.List r12 = java.util.Arrays.asList(r14)
            r11.<init>(r12)
            boolean r7 = com.facetec.sdk.di.b((android.content.Context) r7, (java.util.List<java.lang.Integer>) r11)
            if (r7 == 0) goto L_0x02e7
            r7 = 68
            int r7 = android.graphics.Color.argb(r9, r7, r7, r7)
            android.widget.ImageView r8 = r0.f10144N
            android.graphics.PorterDuff$Mode r9 = android.graphics.PorterDuff.Mode.SRC_IN
            r8.setColorFilter(r7, r9)
            java.util.Locale.getDefault()
            java.lang.String r7 = "FaceTec SDK Customization Alert: Your ID Scan Capture Screen background color has been detected as too similar to ID Scan watermark image tint. The ID Scan watermark image tint color will be adjusted for visibility."
            com.facetec.sdk.aw.c(r7)
            goto L_0x0307
        L_0x02e7:
            android.widget.ImageView r7 = r0.f10144N
            android.graphics.PorterDuff$Mode r9 = android.graphics.PorterDuff.Mode.SRC_IN
            r7.setColorFilter(r8, r9)
            goto L_0x0307
        L_0x02ef:
            com.facetec.sdk.FaceTecCustomization r7 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecIDScanCustomization r7 = r7.f9359g
            boolean r7 = r7.showFaceMatchToIDBrandingImage
            if (r7 == 0) goto L_0x0302
            android.widget.ImageView r7 = r0.f10144N
            r7.setImageDrawable(r8)
            android.widget.ImageView r7 = r0.f10144N
            r7.setVisibility(r4)
            goto L_0x0307
        L_0x0302:
            android.widget.ImageView r7 = r0.f10144N
            r7.setVisibility(r10)
        L_0x0307:
            int r7 = com.facetec.sdk.di.aJ()
            com.facetec.sdk.FaceTecCustomization r8 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecIDScanCustomization r8 = r8.f9359g
            boolean r8 = r8.showSelectionScreenDocumentImage
            if (r8 == 0) goto L_0x0356
            if (r7 == 0) goto L_0x0356
            r8 = 78
            float r8 = com.facetec.sdk.ba.d((int) r8)
            float r8 = r8 * r6
            int r6 = java.lang.Math.round(r8)
            java.lang.Object[] r8 = new java.lang.Object[r4]
            int r17 = com.facetec.sdk.pl.j()
            int r21 = com.facetec.sdk.gd.AnonymousClass9.d()
            int r15 = com.facetec.sdk.pl.j()
            int r20 = com.facetec.sdk.qj.a.e()
            r19 = r8
            java.lang.Object r8 = com.facetec.sdk.di.c(r15, r16, r17, r18, r19, r20, r21)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            float r8 = (float) r8
            int r8 = java.lang.Math.round(r8)
            android.widget.ImageView r9 = r0.f10131A
            com.facetec.sdk.bf r11 = r0.f10165k
            android.graphics.drawable.Drawable r7 = K.e.e(r11, r7)
            r9.setImageDrawable(r7)
            android.widget.ImageView r7 = r0.f10131A
            r7.setVisibility(r4)
            r7 = 1
            goto L_0x035e
        L_0x0356:
            android.widget.ImageView r6 = r0.f10131A
            r6.setVisibility(r10)
            r6 = 0
            r7 = 0
            r8 = 0
        L_0x035e:
            android.widget.LinearLayout r9 = r0.f10179z
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r9 = (android.widget.LinearLayout.LayoutParams) r9
            r9.height = r6
            if (r7 == 0) goto L_0x036c
            r6 = r8
            goto L_0x036d
        L_0x036c:
            r6 = 0
        L_0x036d:
            r9.topMargin = r6
            r9.bottomMargin = r8
            android.widget.LinearLayout r6 = r0.f10179z
            r6.setLayoutParams(r9)
            com.facetec.sdk.bf r6 = r0.f10165k
            int r7 = com.facetec.sdk.R.drawable.facetec_idscan_capture_instructions_background
            android.graphics.drawable.Drawable r6 = K.e.e(r6, r7)
            com.facetec.sdk.bf r7 = r0.f10165k
            android.widget.TextView r8 = r0.f10175u
            int r9 = com.facetec.sdk.di.aC()
            com.facetec.sdk.dm.c(r7, r8, r6, r9)
            com.facetec.sdk.bf r7 = r0.f10165k
            int r8 = com.facetec.sdk.di.aI()
            int r14 = com.facetec.sdk.dm.e(r7, r8)
            com.facetec.sdk.bf r11 = r0.f10165k
            android.widget.TextView r12 = r0.f10175u
            int r7 = com.facetec.sdk.di.x()
            float r7 = com.facetec.sdk.ba.d((int) r7)
            float r8 = com.facetec.sdk.di.e()
            float r7 = r7 * r8
            int r15 = (int) r7
            int r7 = com.facetec.sdk.di.G()
            float r7 = com.facetec.sdk.ba.d((int) r7)
            float r8 = com.facetec.sdk.di.e()
            float r7 = r7 * r8
            int r7 = (int) r7
            double r7 = (double) r7
            r13 = r6
            r16 = r7
            com.facetec.sdk.dm.a(r11, r12, r13, r14, r15, r16)
            android.widget.TextView r7 = r0.f10175u
            r7.setBackground(r6)
            com.facetec.sdk.bf r6 = r0.f10165k
            int r7 = com.facetec.sdk.R.drawable.facetec_idscan_review_instructions_background
            android.graphics.drawable.Drawable r6 = K.e.e(r6, r7)
            com.facetec.sdk.bf r7 = r0.f10165k
            android.widget.TextView r8 = r0.f10176v
            int r9 = com.facetec.sdk.di.aG()
            com.facetec.sdk.dm.c(r7, r8, r6, r9)
            com.facetec.sdk.bf r7 = r0.f10165k
            int r8 = com.facetec.sdk.di.aD()
            int r14 = com.facetec.sdk.dm.e(r7, r8)
            com.facetec.sdk.bf r11 = r0.f10165k
            android.widget.TextView r12 = r0.f10176v
            int r7 = com.facetec.sdk.di.y()
            float r7 = com.facetec.sdk.ba.d((int) r7)
            float r8 = com.facetec.sdk.di.e()
            float r7 = r7 * r8
            int r15 = (int) r7
            int r7 = com.facetec.sdk.di.E()
            float r7 = com.facetec.sdk.ba.d((int) r7)
            float r8 = com.facetec.sdk.di.e()
            float r7 = r7 * r8
            int r7 = (int) r7
            double r7 = (double) r7
            r13 = r6
            r16 = r7
            com.facetec.sdk.dm.a(r11, r12, r13, r14, r15, r16)
            android.widget.TextView r7 = r0.f10176v
            r7.setBackground(r6)
            android.widget.TextView r6 = r0.x
            com.facetec.sdk.di.d((android.widget.TextView) r6)
            android.widget.TextView r6 = r0.f10175u
            java.lang.Object[] r15 = new java.lang.Object[r5]
            r15[r4] = r6
            int r13 = com.facetec.sdk.fu.e.c()
            int r17 = com.facetec.sdk.fa.AnonymousClass11.e()
            int r11 = com.facetec.sdk.pl.j()
            int r16 = com.facetec.sdk.fu.e.c()
            r12 = -86710362(0xfffffffffad4e7a6, float:-5.5273266E35)
            r14 = 86710374(0x52b1866, float:8.044863E-36)
            com.facetec.sdk.di.c(r11, r12, r13, r14, r15, r16, r17)
            android.widget.TextView r6 = r0.f10176v
            com.facetec.sdk.di.e((android.widget.TextView) r6)
            android.widget.TextView r6 = r0.f10157b
            com.facetec.sdk.di.i((android.widget.TextView) r6)
            android.widget.TextView r6 = r0.f10157b
            int r7 = com.facetec.sdk.R.string.FaceTec_idscan_capture_tap_to_focus_message
            com.facetec.sdk.dg.c(r6, r7)
            android.widget.RelativeLayout r6 = r0.f10140J
            com.facetec.sdk.di.h((android.view.View) r6)
            android.widget.RelativeLayout r6 = r0.f10177w
            com.facetec.sdk.bf r7 = r0.f10165k
            int r7 = com.facetec.sdk.di.b((android.content.Context) r7)
            r6.setBackgroundColor(r7)
            com.facetec.sdk.b r6 = r0.f10160e
            r6.d()
            com.facetec.sdk.b r6 = r0.f10156a
            r6.d()
            com.facetec.sdk.b r6 = r0.f10162g
            r6.d()
            com.facetec.sdk.b r6 = r0.f10161f
            r6.d()
            com.facetec.sdk.b r6 = r0.f10160e
            int r7 = com.facetec.sdk.R.string.FaceTec_action_take_photo
            com.facetec.sdk.dg.c(r6, r7)
            com.facetec.sdk.b r6 = r0.f10156a
            int r7 = com.facetec.sdk.R.string.FaceTec_action_retake_photo
            com.facetec.sdk.dg.c(r6, r7)
            com.facetec.sdk.b r6 = r0.f10162g
            int r7 = com.facetec.sdk.R.string.FaceTec_action_accept_photo
            com.facetec.sdk.dg.c(r6, r7)
            boolean r6 = com.facetec.sdk.di.bp()
            if (r6 == 0) goto L_0x04a3
            android.widget.ImageView r6 = r0.f10159d
            com.facetec.sdk.bf r7 = r0.f10165k
            int r8 = com.facetec.sdk.di.aP()
            android.graphics.drawable.Drawable r7 = K.e.e(r7, r8)
            r6.setImageDrawable(r7)
            android.widget.ImageView r6 = r0.f10159d
            com.facetec.sdk.D0 r7 = new com.facetec.sdk.D0
            r7.<init>(r0, r5)
            r6.setOnClickListener(r7)
            android.widget.ImageView r6 = r0.f10159d
            com.facetec.sdk.C0 r7 = new com.facetec.sdk.C0
            r7.<init>(r0, r5)
            r6.setOnTouchListener(r7)
        L_0x04a3:
            int[] r6 = com.facetec.sdk.bn.AnonymousClass5.f10186b
            com.facetec.sdk.FaceTecCustomization r7 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecCancelButtonCustomization r7 = r7.f9362k
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r7 = r7.f9347c
            int r7 = r7.ordinal()
            r6 = r6[r7]
            if (r6 == r3) goto L_0x04c7
            r3 = 3
            if (r6 == r3) goto L_0x04ba
            r3 = 4
            if (r6 == r3) goto L_0x04c1
            goto L_0x04dc
        L_0x04ba:
            com.facetec.sdk.bf r3 = r0.f10165k
            android.widget.ImageView r3 = r3.f10041y
            r3.setVisibility(r4)
        L_0x04c1:
            android.widget.ImageView r3 = r0.f10159d
            r3.setVisibility(r10)
            goto L_0x04dc
        L_0x04c7:
            android.widget.ImageView r3 = r0.f10159d
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r3 = (android.widget.RelativeLayout.LayoutParams) r3
            r6 = 20
            r3.removeRule(r6)
            r3.addRule(r2)
            android.widget.ImageView r6 = r0.f10159d
            r6.setLayoutParams(r3)
        L_0x04dc:
            android.widget.ImageView r3 = r0.f10159d
            android.view.ViewTreeObserver r3 = r3.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r6 = r0.f10154Y
            r3.addOnGlobalLayoutListener(r6)
            r22.h()
            boolean r3 = r0.ac
            if (r3 != 0) goto L_0x04fd
            r22.E()
            android.widget.RelativeLayout r3 = r0.f10148S
            r6 = 1065353216(0x3f800000, float:1.0)
            r3.setAlpha(r6)
            android.widget.RelativeLayout r3 = r0.f10148S
            r3.setVisibility(r4)
        L_0x04fd:
            if (r1 == 0) goto L_0x0533
            com.facetec.sdk.br r1 = r0.f10173s
            com.facetec.sdk.br$e r3 = com.facetec.sdk.br.e.SMALL_FOR_OVERZOOMED
            r1.f10213e = r3
            r1.e()
            android.graphics.Paint r3 = r1.f10212d
            int r4 = r1.f10209a
            float r4 = (float) r4
            int r4 = java.lang.Math.round(r4)
            float r4 = (float) r4
            r3.setStrokeWidth(r4)
            int r3 = com.facetec.sdk.di.L()
            float r3 = com.facetec.sdk.ba.d((int) r3)
            float r4 = com.facetec.sdk.di.e()
            float r3 = r3 * r4
            int r3 = java.lang.Math.round(r3)
            r1.f10211c = r3
            float r3 = r1.f10210b
            r1.f10214f = r3
            r1.d((boolean) r5)
            r1.c()
        L_0x0533:
            com.facetec.sdk.B0 r1 = new com.facetec.sdk.B0
            r1.<init>(r0, r2)
            r0.a(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bn.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() {
        this.f10165k.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() {
        this.f10138H.setImageResource(di.aL());
        this.f10174t.setVisibility(0);
        this.f10175u.setVisibility(0);
        int j5 = pl.j();
        int d9 = gd.AnonymousClass9.d();
        int intValue = ((Integer) di.c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d9)).intValue();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f10133C.getLayoutParams();
        float f9 = (float) intValue;
        layoutParams.topMargin = (int) ((this.f10173s.b().top - ((float) this.f10133C.getHeight())) - f9);
        this.f10133C.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f10136F.getLayoutParams();
        layoutParams2.topMargin = (int) (this.f10173s.b().bottom + f9);
        this.f10136F.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f10137G.getLayoutParams();
        layoutParams3.height = (int) (((double) this.f10137G.getWidth()) / 1.59d);
        this.f10137G.setLayoutParams(layoutParams3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C() {
        ak akVar = this.f10153X;
        if (akVar != null) {
            akVar.e((Runnable) new B0(this, 11));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() {
        if (this.j == bv.BACK) {
            this.f10163h = c.BACK;
            dg.c(this.f10175u, R.string.FaceTec_idscan_capture_id_back_instruction_message);
        } else {
            this.f10163h = c.FRONT;
            dg.c(this.f10175u, R.string.FaceTec_idscan_capture_id_front_instruction_message);
        }
        this.f10177w.setAlpha(1.0f);
        this.f10141K.setVisibility(8);
        this.f10171q.setVisibility(4);
        this.f10174t.setVisibility(0);
        d(false);
        ak akVar = this.f10153X;
        if (akVar == null) {
            c(3);
            return;
        }
        akVar.e();
        m();
        cp.k(this.f10169o, false);
        this.f10149T.postDelayed(new B0(this, 18), 800);
        k();
        o();
        this.f10148S.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).withEndAction(new B0(this, 19)).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F() {
        RelativeLayout relativeLayout = this.f10177w;
        if (relativeLayout != null) {
            relativeLayout.animate().alpha(0.0f).setDuration(500).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).start();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G() {
        this.f10160e.e(true, true);
        this.f10138H.setEnabled(true);
        this.f10159d.setEnabled(true);
        this.f10167m = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() {
        c(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() {
        this.f10152W.setVisibility(8);
        getFragmentManager().beginTransaction().remove(this.aa).commitAllowingStateLoss();
        this.aa = null;
        l();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N() {
        bf bfVar = this.f10165k;
        if (bfVar != null) {
            bfVar.x();
        }
        if (this.ac) {
            boolean z9 = this.f10151V;
            dc dcVar = new dc();
            this.aa = dcVar;
            dcVar.f10769a = (dc.b) getActivity();
            getChildFragmentManager().beginTransaction().replace(R.id.securingCameraFragmentContainer, this.aa).addToBackStack((String) null).commitAllowingStateLoss();
            int i6 = 0;
            this.f10152W.setVisibility(0);
            int i9 = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
            if (!z9) {
                i9 = 1;
                i6 = HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
            }
            this.f10152W.animate().alpha(1.0f).setDuration((long) i9).setStartDelay(0).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new V(this, i6, 1)));
            return;
        }
        l();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(int i6) {
        d(new B0(this, 15), (long) i6);
        dc dcVar = this.aa;
        Handler handler = dcVar.f10773e;
        if (handler != null) {
            handler.removeCallbacks(dcVar.f10770b);
        }
        Handler handler2 = new Handler();
        dcVar.f10773e = handler2;
        handler2.postDelayed(dcVar.f10770b, (long) (i6 + CloseCodes.NORMAL_CLOSURE));
    }

    public static bn b(boolean z9, boolean z10) {
        bn bnVar = new bn();
        Bundle bundle = new Bundle();
        bundle.putBoolean("overzoomedDocument", z9);
        bundle.putBoolean("isStandaloneIDScan", z10);
        bnVar.setArguments(bundle);
        return bnVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d(View view, MotionEvent motionEvent) {
        if (this.f10145O && motionEvent.getAction() == 0 && this.f10173s.b().contains(motionEvent.getX(), motionEvent.getY())) {
            try {
                if (this.f10153X != null) {
                    t();
                    this.ab = true;
                    this.f10153X.b((ViewGroup) this.f10139I);
                    this.f10170p.e(motionEvent.getX(), motionEvent.getY());
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(boolean z9) {
        d(false);
        int i6 = this.ac ? 0 : HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
        this.f10171q.setVisibility(0);
        float d9 = ba.d(20) * di.a() * di.e();
        if (z9) {
            this.f10135E.setTranslationY(-d9);
            this.f10142L.setTranslationY(d9);
            long j5 = (long) i6;
            this.f10135E.animate().alpha(1.0f).translationY(0.0f).setDuration(500).setStartDelay(j5).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).start();
            this.f10142L.animate().alpha(1.0f).translationY(0.0f).setDuration(500).setStartDelay(j5).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).start();
        }
        o();
        if (FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            this.f10165k.e(i6);
        } else if (FaceTecSDK.f9398a.f9362k.f9347c != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            this.f10159d.animate().alpha(1.0f).setDuration(500).setStartDelay((long) i6).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).start();
        }
        this.f10148S.animate().alpha(0.0f).setDuration(500).setStartDelay((long) i6).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(boolean z9) {
        int i6;
        int i9 = 0;
        if (z9) {
            i6 = 4;
        } else {
            this.f10157b.animate().alpha(1.0f).setDuration(100);
            this.f10144N.animate().alpha(1.0f).setDuration(100);
            i6 = 0;
            i9 = 4;
        }
        this.f10134D.setVisibility(i9);
        this.f10178y.setVisibility(i9);
        this.f10176v.setVisibility(i9);
        this.f10138H.setVisibility(i6);
        if (this.f10169o) {
            this.f10160e.setVisibility(i6);
        } else {
            this.f10160e.setVisibility(4);
        }
        this.f10175u.setVisibility(i6);
    }

    private void k() {
        if (getActivity() != null) {
            getActivity().runOnUiThread(new B0(this, 12));
        }
    }

    private void l() {
        boolean z9 = this.f10165k.f10000C == FaceTecIDScanNextStep.SELECTION_SCREEN && this.f10163h != c.BACK && this.j == null;
        if (getActivity() != null) {
            getActivity().runOnUiThread(new A0(this, z9, 0));
        }
        C0497q.b(df.ID_SCAN_START);
    }

    private void m() {
        t();
        this.f10155Z = new dk(new B0(this, 0));
        Timer timer = new Timer();
        this.f10150U = timer;
        timer.scheduleAtFixedRate(this.f10155Z, 6000, 6000);
    }

    /* access modifiers changed from: private */
    /* renamed from: n */
    public void z() {
        ak akVar = this.f10153X;
        if (akVar != null) {
            akVar.e(false, (ViewGroup) this.f10139I);
        }
    }

    private void o() {
        this.f10160e.b((Runnable) new B0(this, 4));
        this.f10156a.b((Runnable) new B0(this, 5));
        this.f10162g.b((Runnable) new B0(this, 7));
        this.f10161f.b((Runnable) new B0(this, 8));
        this.f10138H.setOnClickListener(new D0(this, 0));
    }

    private void p() {
        d(true);
        if (getActivity() != null) {
            getActivity().runOnUiThread(new B0(this, 10));
        }
    }

    /* access modifiers changed from: private */
    public void q() {
        if (this.f10153X == null) {
            c(8);
            return;
        }
        this.f10162g.e(false, true);
        this.f10156a.e(false, true);
        this.f10159d.setEnabled(false);
        this.f10146P = false;
        this.f10138H.setImageResource(di.aL());
        this.f10138H.setEnabled(false);
        this.f10156a.e(false, true);
        this.f10162g.e(false, true);
        this.f10160e.e(false, true);
        if (getActivity() != null) {
            getActivity().runOnUiThread(new B0(this, 13));
        }
        this.f10173s.d((Runnable) new B0(this, 14));
        db.e(new B0(this, 16));
    }

    /* access modifiers changed from: private */
    public void r() {
        ch chVar = this.f10165k.f10051c;
        if (chVar != null) {
            this.f10161f.e(false, true);
            dg.c(this.f10175u, R.string.FaceTec_idscan_capture_id_front_instruction_message);
            k();
            m();
            this.f10167m = true;
            boolean b9 = dy.b(this.f10165k);
            bg bgVar = (bg) getActivity();
            try {
                chVar.e(bgVar, b9, ((bf) getActivity()).f10026h);
                getActivity().runOnUiThread(new B0(this, 1));
            } catch (NullPointerException unused) {
                C0497q.d((Context) bgVar, C0469c.PHOENIX_HANDLER_UNEXPECTED_NULL, "phoenixHandler is null unexpectedly. Check Activity State Info to see if session has finished", (Throwable) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() {
        this.f10160e.setAlpha(0.0f);
        this.f10160e.setVisibility(0);
        this.f10160e.animate().alpha(1.0f).setDuration(200).setListener((Animator.AnimatorListener) null).start();
    }

    private void t() {
        Timer timer = this.f10150U;
        if (timer != null) {
            timer.cancel();
            this.f10150U = null;
        }
        TimerTask timerTask = this.f10155Z;
        if (timerTask != null) {
            timerTask.cancel();
            this.f10155Z = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.f10162g.e(true, true);
        this.f10156a.e(true, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v() {
        this.f10171q.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new B0(this, 6)).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.f10171q.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() {
        String str;
        bf bfVar = this.f10165k;
        if (bfVar.j) {
            str = bfVar.f10042z;
        } else {
            str = ch.f10491d;
        }
        C0497q.e(getActivity(), this.f10153X.f9691k, false, this.f10163h, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() {
        float d9 = ba.d(20) * di.a() * di.e();
        AnimatorSet animatorSet = new AnimatorSet();
        RelativeLayout relativeLayout = this.f10143M;
        Property property = View.TRANSLATION_Y;
        animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(relativeLayout, property, new float[]{d9}), ObjectAnimator.ofFloat(this.f10133C, property, new float[]{-d9})});
        animatorSet.setDuration(500);
        animatorSet.start();
        AnimatorSet animatorSet2 = new AnimatorSet();
        RelativeLayout relativeLayout2 = this.f10143M;
        Property property2 = View.ALPHA;
        animatorSet2.playTogether(new Animator[]{ObjectAnimator.ofFloat(relativeLayout2, property2, new float[]{0.0f}), ObjectAnimator.ofFloat(this.f10133C, property2, new float[]{0.0f}), ObjectAnimator.ofFloat(this.f10157b, property2, new float[]{0.0f}), ObjectAnimator.ofFloat(this.f10138H, property2, new float[]{0.0f}), ObjectAnimator.ofFloat(this.f10159d, property2, new float[]{0.0f}), ObjectAnimator.ofFloat(this.f10144N, property2, new float[]{0.0f}), ObjectAnimator.ofFloat(this.f10148S, property2, new float[]{0.0f})});
        animatorSet2.setDuration(500);
        animatorSet2.start();
        ImageView imageView = this.f10165k.f10041y;
        if (imageView != null) {
            imageView.animate().alpha(0.0f).setDuration(500).start();
        }
    }

    public final void e() {
        if (c()) {
            dc dcVar = this.aa;
            if (dcVar != null) {
                dcVar.f10771c = true;
                dcVar.d();
            }
            this.f10139I.setOnTouchListener(new C0(this, 0));
        }
    }

    public final void h() {
        int round = Math.round((ba.d(di.B()) * di.e()) / 2.0f);
        this.f10172r.setPadding(round, round, round, round);
        this.f10178y.setPadding(round, round, round, round);
    }

    public final void i() {
        ImageView imageView = this.f10159d;
        if (imageView != null) {
            imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this.f10154Y);
        }
        this.f10154Y = null;
    }

    public final void j() {
        if (c()) {
            C0467b bVar = this.f10160e;
            if (bVar != null) {
                bVar.setEnabled(false);
            }
            e((Runnable) new B0(this, 20), 100);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean c(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f10159d.setAlpha(0.4f);
        } else {
            if (motionEvent.getAction() != 3 && motionEvent.getX() >= 0.0f) {
                if (motionEvent.getX() <= ((float) (this.f10159d.getLeft() + this.f10159d.getWidth() + 10)) && motionEvent.getY() >= 0.0f) {
                    if (motionEvent.getY() <= ((float) (this.f10159d.getTop() + this.f10159d.getHeight() + 10))) {
                        if (motionEvent.getAction() == 1) {
                            this.f10159d.performClick();
                        }
                    }
                }
            }
            this.f10159d.setAlpha(1.0f);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(boolean z9) {
        this.f10132B.setVisibility(4);
        if (!z9) {
            this.f10157b.animate().alpha(0.0f).setDuration(100);
            this.f10144N.animate().alpha(0.0f).setDuration(100);
        }
    }

    /* access modifiers changed from: private */
    public void e(boolean z9) {
        if (!z9) {
            this.f10153X.b(true);
            cp.o();
        }
        this.f10145O = false;
        if (z9) {
            q();
        } else {
            p();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(boolean z9) {
        this.f10162g.e(false, true);
        this.f10156a.e(false, true);
        this.f10160e.e(false, true);
        this.f10160e.setVisibility(4);
        this.f10132B.setVisibility(0);
        this.f10149T.postDelayed(new A0(this, z9, 1), 100);
    }

    public final void b(boolean z9) {
        this.f10151V = z9;
    }

    public final void a(boolean z9) {
        this.ac = z9;
    }

    public final ah b() {
        return this.f10153X;
    }

    /* renamed from: d */
    public final void E() {
        try {
            this.f10153X = (ak) ah.b(this.f10139I, this.f10165k, true, true);
        } catch (am e9) {
            am amVar = e9;
            C0493o.d(amVar);
            bf bfVar = this.f10165k;
            C0469c cVar = C0469c.CAMERA_ERROR;
            StringBuilder sb = new StringBuilder("IDScanCameraSetupError with message: ");
            sb.append(amVar.getMessage());
            String obj = sb.toString();
            FaceTecIDScanStatus faceTecIDScanStatus = FaceTecIDScanStatus.CAMERA_ERROR;
            C0497q.d(bfVar, amVar, cVar, obj, false, faceTecIDScanStatus.ordinal());
            bf bfVar2 = this.f10165k;
            bfVar2.c(bfVar2.f9999B.getStatus(), faceTecIDScanStatus);
        }
        this.f10153X.e((Runnable) new aq.c(new B0(this, 3)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        view.setEnabled(true);
        this.f10160e.e(true, true);
    }

    public final void a() {
        if (c()) {
            this.f10152W.animate().alpha(0.0f).setDuration(500).withEndAction(new aq.c(new B0(this, 9))).start();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f10159d.setEnabled(false);
        this.f10162g.e(false, true);
        this.f10156a.e(false, true);
        this.f10160e.e(false, true);
        this.f10165k.e(FaceTecIDScanStatus.USER_CANCELED);
    }

    private void c(final boolean z9) {
        if ((!bd.j || this.f10153X.f9650n) && this.f10153X.f9692m) {
            t();
            this.f10167m = false;
            if (getActivity() != null) {
                getActivity().runOnUiThread(new A0(this, z9, 3));
                ak akVar = this.f10153X;
                if (akVar == null) {
                    c(9);
                    return;
                }
                if (this.f10146P) {
                    akVar.a(false);
                }
                if (bd.j) {
                    try {
                        Object[] objArr = new Object[1];
                        af("﮾뿥鼇ᓭ簘⏘闉갳⇶顩鞪뼷恥쳺ᯞ", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 15, objArr);
                        Class<?> cls = Class.forName((String) objArr[0]);
                        Object[] objArr2 = new Object[1];
                        af("쯼ᔭ腊??ⅺ雡푴偻ꏷ쎼弱ꄰ櫐", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 17, objArr2);
                        final long longValue = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue();
                        this.f10153X.a((Camera.PictureCallback) new Camera.PictureCallback() {
                            private static final byte[] $$a = null;
                            private static final int $$b = 0;

                            /* renamed from: a  reason: collision with root package name */
                            private static long f10180a = 3860944378460944438L;

                            /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
                            /* Code decompiled incorrectly, please refer to instructions dump. */
                            private static java.lang.String $$c(byte r5, byte r6, byte r7) {
                                /*
                                    int r6 = r6 * 4
                                    int r6 = r6 + 4
                                    byte[] r0 = $$a
                                    int r5 = r5 * 3
                                    int r1 = 1 - r5
                                    int r7 = r7 * 4
                                    int r7 = r7 + 70
                                    byte[] r1 = new byte[r1]
                                    r2 = 0
                                    int r5 = 0 - r5
                                    if (r0 != 0) goto L_0x0018
                                    r4 = r6
                                    r3 = 0
                                    goto L_0x0028
                                L_0x0018:
                                    r3 = 0
                                L_0x0019:
                                    byte r4 = (byte) r7
                                    r1[r3] = r4
                                    if (r3 != r5) goto L_0x0024
                                    java.lang.String r5 = new java.lang.String
                                    r5.<init>(r1, r2)
                                    return r5
                                L_0x0024:
                                    byte r4 = r0[r6]
                                    int r3 = r3 + 1
                                L_0x0028:
                                    int r6 = r6 + 1
                                    int r7 = r7 + r4
                                    goto L_0x0019
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bn.AnonymousClass3.$$c(byte, byte, byte):java.lang.String");
                            }

                            static {
                                init$0();
                            }

                            private static void b(String str, int i6, Object[] objArr) {
                                Object obj;
                                Class<Object> cls;
                                char c9 = 2;
                                if (str != null) {
                                    obj = str.toCharArray();
                                } else {
                                    obj = str;
                                }
                                char[] cArr = (char[]) obj;
                                hf hfVar = new hf();
                                hfVar.f11803d = i6;
                                int length = cArr.length;
                                long[] jArr = new long[length];
                                hfVar.f11802a = 0;
                                while (true) {
                                    int i9 = hfVar.f11802a;
                                    cls = Object.class;
                                    if (i9 >= cArr.length) {
                                        break;
                                    }
                                    char c10 = cArr[i9];
                                    try {
                                        Object[] objArr2 = new Object[3];
                                        objArr2[c9] = hfVar;
                                        objArr2[1] = hfVar;
                                        objArr2[0] = Integer.valueOf(c10);
                                        Object c11 = jf.c(-1044989401);
                                        if (c11 == null) {
                                            byte b9 = (byte) 0;
                                            byte b10 = (byte) b9;
                                            c11 = jf.c(24 - Color.argb(0, 0, 0, 0), (char) (62215 - Drawable.resolveOpacity(0, 0)), (KeyEvent.getMaxKeyCode() >> 16) + 1591, 288226825, false, $$c(b9, b10, (byte) b10), new Class[]{Integer.TYPE, cls, cls});
                                        }
                                        jArr[i9] = ((Long) ((Method) c11).invoke((Object) null, objArr2)).longValue() ^ (f10180a ^ 4993223195589676842L);
                                        Object[] objArr3 = new Object[2];
                                        objArr3[1] = hfVar;
                                        objArr3[0] = hfVar;
                                        Object c12 = jf.c(263167737);
                                        if (c12 == null) {
                                            c12 = jf.c((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 24, (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 10665), 236 - MotionEvent.axisFromString(""), -550184233, false, "H", new Class[]{cls, cls});
                                        }
                                        ((Method) c12).invoke((Object) null, objArr3);
                                        c9 = 2;
                                    } catch (Throwable th) {
                                        Throwable cause = th.getCause();
                                        if (cause != null) {
                                            throw cause;
                                        }
                                        throw th;
                                    }
                                }
                                char[] cArr2 = new char[length];
                                hfVar.f11802a = 0;
                                while (true) {
                                    int i10 = hfVar.f11802a;
                                    if (i10 < cArr.length) {
                                        cArr2[i10] = (char) ((int) jArr[i10]);
                                        Object[] objArr4 = new Object[2];
                                        objArr4[1] = hfVar;
                                        objArr4[0] = hfVar;
                                        Object c13 = jf.c(263167737);
                                        if (c13 == null) {
                                            c13 = jf.c(24 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (10665 - (Process.myTid() >> 22)), 237 - Gravity.getAbsoluteGravity(0, 0), -550184233, false, "H", new Class[]{cls, cls});
                                        }
                                        ((Method) c13).invoke((Object) null, objArr4);
                                    } else {
                                        objArr[0] = new String(cArr2);
                                        return;
                                    }
                                }
                            }

                            /* access modifiers changed from: private */
                            public /* synthetic */ void e(boolean z9) {
                                bn.this.e(z9);
                            }

                            public static void init$0() {
                                $$a = new byte[]{91, 112, 4, -124};
                                $$b = 189;
                            }

                            public final void onPictureTaken(byte[] bArr, Camera camera) {
                                al alVar = ah.f9642l;
                                cp.l(bArr, false, alVar.f9706b, alVar.f9707c, ah.f9638f, true);
                                try {
                                    Object[] objArr = new Object[1];
                                    b("띶拶ᱼ㟜鳇똿憿ᬣ㛑鮜뗫潧᫣㑔", 54666 - TextUtils.indexOf("", '0'), objArr);
                                    Class<?> cls = Class.forName((String) objArr[0]);
                                    Object[] objArr2 = new Object[1];
                                    b("띿꬚辈욵㥍ᷚ灭哭띺꬇辠욧㤺᷈灟", 7284 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), objArr2);
                                    C0497q.d((Context) bn.this.f10165k, C0469c.ID_SCAN_BACK_CAMERA_TAKEPHOTO_API_ELAPSED_TIME, Long.toString(((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() - longValue), (Throwable) null);
                                    bn.this.a(new F0(0, this, z9));
                                } catch (Throwable th) {
                                    Throwable cause = th.getCause();
                                    if (cause != null) {
                                        throw cause;
                                    }
                                    throw th;
                                }
                            }
                        });
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                } else {
                    e(z9);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void e(ck ckVar, cl clVar) {
        int i6 = AnonymousClass5.f10185a[ckVar.ordinal()];
        if (i6 == 1) {
            this.f10147R = false;
            if (AnonymousClass5.f10187c[clVar.ordinal()] == 3 && this.ab) {
                this.f10153X.e(true, (ViewGroup) this.f10139I);
            }
        } else if (i6 != 2) {
            if (i6 == 3 && this.f10167m && this.f10160e.getVisibility() != 0) {
                this.f10169o = true;
                a(new B0(this, 2));
            }
        } else if (!this.f10147R) {
            this.f10147R = true;
            c(true);
        }
    }

    public final void g() {
        ak akVar = this.f10153X;
        if (akVar != null) {
            akVar.a(false);
            ImageView imageView = this.f10138H;
            if (imageView != null) {
                imageView.setImageResource(di.aL());
            }
        }
        this.f10146P = false;
    }

    private void d(boolean z9) {
        this.f10145O = !z9;
        dg.c(this.f10176v, R.string.FaceTec_idscan_review_id_front_instruction_message);
        if (getActivity() != null) {
            getActivity().runOnUiThread(new A0(this, z9, 2));
        }
    }

    public final void f() {
        if (c()) {
            if (this.f10153X == null) {
                c(7);
                return;
            }
            cp.k(true, true);
            this.f10167m = true;
            m();
            this.f10153X.e();
            if (this.f10146P) {
                this.f10153X.a(true);
            }
            d(false);
            this.f10156a.e(false, true);
            this.f10162g.e(false, true);
            this.f10160e.e(true, true);
            this.f10160e.setVisibility(0);
            c cVar = this.f10163h;
            if (cVar == c.FRONT) {
                dg.c(this.f10175u, R.string.FaceTec_idscan_capture_id_front_instruction_message);
            } else if (cVar == c.BACK) {
                dg.c(this.f10175u, R.string.FaceTec_idscan_capture_id_back_instruction_message);
            }
        }
    }

    /* access modifiers changed from: private */
    public void d(View view) {
        if (this.f10153X == null) {
            c(6);
            return;
        }
        view.setEnabled(false);
        this.f10160e.e(false, true);
        view.postDelayed(new D(this, view, 16), 1000);
        boolean z9 = this.f10146P;
        this.f10146P = !z9;
        if (!z9) {
            this.f10138H.setImageResource(di.aK());
        } else {
            this.f10138H.setImageResource(di.aL());
        }
        this.f10153X.a(this.f10146P);
    }

    private void c(int i6) {
        C0493o.d(new Throwable("FaceTec SDK has experienced an unexpected camera error."));
        bf bfVar = this.f10165k;
        if (bfVar != null) {
            FaceTecSessionResult faceTecSessionResult = bfVar.f9999B;
            if (faceTecSessionResult != null) {
                bfVar.c(faceTecSessionResult.getStatus(), FaceTecIDScanStatus.CAMERA_ERROR);
                C0497q.d((Context) this.f10165k, C0469c.CAMERA_ERROR, "IDScan: FaceTecSDK Camera is null unexpectedly ".concat(String.valueOf(i6)), (Throwable) null);
                return;
            }
            bfVar.c(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR, FaceTecIDScanStatus.CAMERA_ERROR);
            C0497q.d((Context) this.f10165k, C0469c.SESSION_RESULT_UNEXPECTED_NULL, "latestSessionResult is null unexpectedly. Check Activity State Info to see if session has finished", (Throwable) null);
        }
    }
}
