package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.aq;
import com.facetec.sdk.fa;
import com.facetec.sdk.gd;
import com.facetec.sdk.ox;
import com.facetec.sdk.qj;
import java.lang.reflect.Method;

public final class cu extends aq {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: E  reason: collision with root package name */
    private static char[] f10637E = {50173, 50117, 50128, 50143, 50141, 50124, 50120, 50055, 50119, 50116, 50115, 50170, 50112, 50138, 50126, 50118};

    /* renamed from: F  reason: collision with root package name */
    private static char f10638F = 63031;

    /* renamed from: A  reason: collision with root package name */
    private long f10639A = -1;

    /* renamed from: B  reason: collision with root package name */
    private e f10640B = e.DEFAULT;

    /* renamed from: C  reason: collision with root package name */
    private final Handler f10641C = new Handler(Looper.getMainLooper());

    /* renamed from: D  reason: collision with root package name */
    private boolean f10642D = false;

    /* renamed from: G  reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f10643G = new ViewTreeObserver.OnGlobalLayoutListener() {
        public final void onGlobalLayout() {
            cu cuVar = cu.this;
            if (!cuVar.f10652h) {
                cuVar.f10652h = true;
                cuVar.e();
                float a3 = di.a();
                float e9 = di.e();
                int j = pl.j();
                int d9 = gd.AnonymousClass9.d();
                int intValue = ((Integer) di.c(pl.j(), -522567958, j, 522567998, new Object[0], qj.a.e(), d9)).intValue();
                int d10 = (int) (ba.d(35) * e9 * a3);
                float f9 = ((float) intValue) / 2.0f;
                int round = Math.round(f9);
                int round2 = Math.round(f9);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) cu.this.f10653i.getLayoutParams();
                layoutParams.setMargins(round, round, 0, 0);
                layoutParams.setMarginStart(round);
                layoutParams.setMarginEnd(round);
                cu.this.f10653i.setLayoutParams(layoutParams);
                cu.this.f10653i.setPadding(round2, round2, round2, round2);
                cu.this.f10653i.getLayoutParams().height = d10;
                cu.this.f10653i.getLayoutParams().width = d10;
                cu.this.f10653i.requestLayout();
            }
        }
    };

    /* renamed from: H  reason: collision with root package name */
    private final aq.c f10644H = new aq.c(new b1(this, 10));

    /* renamed from: a  reason: collision with root package name */
    RelativeLayout f10645a;

    /* renamed from: b  reason: collision with root package name */
    RelativeLayout f10646b;

    /* renamed from: c  reason: collision with root package name */
    TextView f10647c;

    /* renamed from: d  reason: collision with root package name */
    ImageView f10648d;

    /* renamed from: e  reason: collision with root package name */
    ImageView f10649e;

    /* renamed from: f  reason: collision with root package name */
    C0467b f10650f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f10651g;

    /* renamed from: h  reason: collision with root package name */
    boolean f10652h = false;

    /* renamed from: i  reason: collision with root package name */
    ImageView f10653i;
    private View j;

    /* renamed from: k  reason: collision with root package name */
    private ProgressBar f10654k;

    /* renamed from: l  reason: collision with root package name */
    private RelativeLayout f10655l;

    /* renamed from: m  reason: collision with root package name */
    private TextView f10656m;

    /* renamed from: n  reason: collision with root package name */
    private ImageView f10657n;

    /* renamed from: o  reason: collision with root package name */
    private ImageView f10658o;

    /* renamed from: p  reason: collision with root package name */
    private ImageView f10659p;

    /* renamed from: q  reason: collision with root package name */
    private RelativeLayout f10660q;

    /* renamed from: r  reason: collision with root package name */
    private TextView f10661r;

    /* renamed from: s  reason: collision with root package name */
    private ObjectAnimator f10662s;

    /* renamed from: t  reason: collision with root package name */
    private LinearLayout f10663t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f10664u = false;

    /* renamed from: v  reason: collision with root package name */
    private boolean f10665v = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f10666w = false;
    private Handler x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f10667y = false;

    /* renamed from: z  reason: collision with root package name */
    private c f10668z = c.UPLOAD_STARTED;

    /* renamed from: com.facetec.sdk.cu$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10669b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f10670c;

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f10671e;

        /* JADX WARNING: Can't wrap try/catch for region: R(33:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|28|29|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(34:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|28|29|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Can't wrap try/catch for region: R(35:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|28|29|31|32|33|34|35|36|37|38|40) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x005a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0064 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0089 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0093 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x009d */
        static {
            /*
                com.facetec.sdk.cu$e[] r0 = com.facetec.sdk.cu.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10670c = r0
                r1 = 1
                com.facetec.sdk.cu$e r2 = com.facetec.sdk.cu.e.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f10670c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.cu$e r3 = com.facetec.sdk.cu.e.FRONT_SIDE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f10670c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.cu$e r4 = com.facetec.sdk.cu.e.BACK_SIDE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f10670c     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.cu$e r5 = com.facetec.sdk.cu.e.USER_CONFIRMED_INFO     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r4 = f10670c     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.cu$e r5 = com.facetec.sdk.cu.e.NFC     // Catch:{ NoSuchFieldError -> 0x003e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r6 = 5
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r4 = f10670c     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.cu$e r5 = com.facetec.sdk.cu.e.SKIPPED_NFC     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r6 = 6
                r4[r5] = r6     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                com.facetec.sdk.cu$c[] r4 = com.facetec.sdk.cu.c.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f10671e = r4
                com.facetec.sdk.cu$c r5 = com.facetec.sdk.cu.c.UPLOAD_STARTED     // Catch:{ NoSuchFieldError -> 0x005a }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                int[] r4 = f10671e     // Catch:{ NoSuchFieldError -> 0x0064 }
                com.facetec.sdk.cu$c r5 = com.facetec.sdk.cu.c.STILL_UPLOADING     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                int[] r4 = f10671e     // Catch:{ NoSuchFieldError -> 0x006e }
                com.facetec.sdk.cu$c r5 = com.facetec.sdk.cu.c.UPLOAD_COMPLETE_AWAITING_RESPONSE     // Catch:{ NoSuchFieldError -> 0x006e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r4[r5] = r2     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                int[] r4 = f10671e     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.facetec.sdk.cu$c r5 = com.facetec.sdk.cu.c.UPLOAD_COMPLETE_AWAITING_PROCESSING     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation[] r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f10669b = r4
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r5 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT     // Catch:{ NoSuchFieldError -> 0x0089 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0089 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0089 }
            L_0x0089:
                int[] r1 = f10669b     // Catch:{ NoSuchFieldError -> 0x0093 }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT     // Catch:{ NoSuchFieldError -> 0x0093 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0093 }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0093 }
            L_0x0093:
                int[] r0 = f10669b     // Catch:{ NoSuchFieldError -> 0x009d }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r1 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM     // Catch:{ NoSuchFieldError -> 0x009d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009d }
            L_0x009d:
                int[] r0 = f10669b     // Catch:{ NoSuchFieldError -> 0x00a7 }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r1 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.DISABLED     // Catch:{ NoSuchFieldError -> 0x00a7 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a7 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x00a7 }
            L_0x00a7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cu.AnonymousClass1.<clinit>():void");
        }
    }

    public enum c {
        UPLOAD_STARTED,
        STILL_UPLOADING,
        UPLOAD_COMPLETE_AWAITING_RESPONSE,
        UPLOAD_COMPLETE_AWAITING_PROCESSING
    }

    public enum e {
        DEFAULT,
        FRONT_SIDE,
        BACK_SIDE,
        USER_CONFIRMED_INFO,
        NFC,
        SKIPPED_NFC
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r6, byte r7, byte r8) {
        /*
            int r7 = r7 * 4
            int r7 = r7 + 1
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r8 = r8 * 4
            int r8 = 65 - r8
            byte[] r0 = $$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r3 = r8
            r4 = 0
            r8 = r7
            goto L_0x0027
        L_0x0017:
            r3 = 0
        L_0x0018:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L_0x0025
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0025:
            byte r3 = r0[r6]
        L_0x0027:
            int r8 = r8 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cu.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
    }

    public static cu a(boolean z9, e eVar) {
        cu cuVar = new cu();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isIDScan", z9);
        bundle.putSerializable("uploadType", eVar);
        cuVar.setArguments(bundle);
        return cuVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        if (!this.f10667y) {
            ProgressBar progressBar = this.f10654k;
            if (progressBar == null || ((double) (((float) progressBar.getProgress()) / ((float) this.f10654k.getMax()))) < 0.9d) {
                this.f10651g.setText(str);
                try {
                    Object[] objArr = new Object[1];
                    I((byte) ((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 123), TextUtils.indexOf("", "", 0) + 16, "\u000e\n\u0002\u0007\u0005\u0003\u0004\n\u000f\u0006\n\u0003\f\u0005\t\r", objArr);
                    Class<?> cls = Class.forName((String) objArr[0]);
                    Object[] objArr2 = new Object[1];
                    I((byte) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 38), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 7, "\n\u0004\u000b\f\u0004\u0000\r\t", objArr2);
                    this.f10639A = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() / 1000000;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
        }
    }

    public static void init$0() {
        $$a = new byte[]{85, 75, Byte.MIN_VALUE, -73};
        $$b = 139;
    }

    public final RelativeLayout d() {
        return this.f10660q;
    }

    public final void e() {
        ImageView imageView = this.f10653i;
        if (imageView != null) {
            imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this.f10643G);
        }
        this.f10643G = null;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Handler handler = new Handler();
        this.x = handler;
        handler.postDelayed(this.f10644H, 600000);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.facetec_results_fragment, viewGroup, false);
    }

    public final void onDestroy() {
        super.onDestroy();
        e();
    }

    public final void onViewCreated(View view, Bundle bundle) {
        boolean z9;
        View view2 = view;
        super.onViewCreated(view, bundle);
        this.f10664u = getArguments().getBoolean("isIDScan");
        this.f10640B = (e) getArguments().get("uploadType");
        this.f10668z = c.UPLOAD_STARTED;
        this.f10649e = (ImageView) view2.findViewById(R.id.activityIndicatorImageView);
        this.f10654k = (ProgressBar) view2.findViewById(R.id.uploadProgressBar);
        this.f10651g = (TextView) view2.findViewById(R.id.progressTextView);
        this.f10656m = (TextView) view2.findViewById(R.id.resultTextView);
        this.j = view2.findViewById(R.id.zoomResultBackground);
        this.f10660q = (RelativeLayout) view2.findViewById(R.id.progressBarLayout);
        this.f10646b = (RelativeLayout) view2.findViewById(R.id.zoomResultLayout);
        this.f10655l = (RelativeLayout) view2.findViewById(R.id.zoomResultContainer);
        this.f10658o = (ImageView) view2.findViewById(R.id.resultAnimationBackground);
        this.f10657n = (ImageView) view2.findViewById(R.id.resultAnimationForeground);
        this.f10663t = (LinearLayout) view2.findViewById(R.id.devModeTagLayout);
        this.f10661r = (TextView) view2.findViewById(R.id.devModeTagTextView);
        this.f10659p = (ImageView) view2.findViewById(R.id.devModeTagImageView);
        this.f10648d = (ImageView) view2.findViewById(R.id.nfcIcon);
        this.f10647c = (TextView) view2.findViewById(R.id.nfcStatus);
        this.f10645a = (RelativeLayout) view2.findViewById(R.id.nfcLayout);
        this.f10653i = (ImageView) view2.findViewById(R.id.nfcBackButton);
        C0497q.e((Context) getActivity(), C0469c.RESULT_SCREEN_SHOWN, this.f10640B);
        if (c()) {
            this.f10653i.setEnabled(true);
            if (FaceTecSDK.f9398a.f9362k.f9347c != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
                this.f10653i.setImageDrawable(K.e.e(getActivity(), di.aP()));
            }
            int i6 = AnonymousClass1.f10669b[FaceTecSDK.f9398a.f9362k.f9347c.ordinal()];
            if (i6 == 2) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f10653i.getLayoutParams();
                layoutParams.removeRule(20);
                layoutParams.addRule(21);
                this.f10653i.setLayoutParams(layoutParams);
            } else if (i6 == 3 || i6 == 4) {
                this.f10653i.setVisibility(8);
            }
            this.f10653i.getViewTreeObserver().addOnGlobalLayoutListener(this.f10643G);
            this.f10653i.setOnClickListener(new f1(this, 0));
            this.f10653i.setOnTouchListener(new g1(this, 0));
        }
        if (bh.c() && FaceTecSDK.f9398a.f9354b && !getActivity().getPackageName().contains("com.facetec.zoomlogin") && !getActivity().getPackageName().contains("om.facetec.photoidmatchtester")) {
            float a3 = di.a() * di.e();
            this.f10661r.setTypeface(FaceTecSDK.f9398a.f9361i.messageFont);
            this.f10661r.setTextSize(2, 14.0f * a3);
            di.c(this.f10661r);
            this.f10659p.setColorFilter(di.S(), PorterDuff.Mode.SRC_IN);
            this.f10659p.getLayoutParams().height = (int) (ba.d(18) * a3);
            this.f10659p.getLayoutParams().width = (int) (ba.d(18) * a3);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f10663t.getLayoutParams();
            int j5 = pl.j();
            int d9 = gd.AnonymousClass9.d();
            layoutParams2.bottomMargin = ((Integer) di.c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d9)).intValue();
            layoutParams2.height = (int) (ba.d(26) * a3);
            this.f10663t.setLayoutParams(layoutParams2);
            this.f10663t.requestLayout();
            this.f10663t.setOnClickListener(new f1(this, 1));
            this.f10663t.setOnTouchListener(new g1(this, 1));
            this.f10663t.setVisibility(0);
        }
        Object[] objArr = {this.j};
        di.c(rg.a(), 824739903, eh.f(), -824739860, objArr, hl.d(), ga.a());
        if (!this.f10664u) {
            this.j.getBackground().setAlpha(di.aW());
        }
        float a7 = di.a() * di.e();
        float bh = di.bh();
        int j9 = pl.j();
        int d10 = gd.AnonymousClass9.d();
        int intValue = ((Integer) di.c(pl.j(), -522567958, j9, 522567998, new Object[0], qj.a.e(), d10)).intValue();
        int round = Math.round(ba.d(80) * bh * a7);
        int round2 = Math.round(ba.d(130) * a7);
        int round3 = Math.round(ba.d(-55) * a7);
        int round4 = Math.round(ba.d(6) * a7);
        int round5 = Math.round(ba.d(50) * a7);
        C0467b bVar = (C0467b) view2.findViewById(R.id.nfcSkipButton);
        this.f10650f = bVar;
        bVar.d();
        this.f10650f.setText(dg.b(R.string.FaceTec_action_skip_nfc));
        this.f10650f.setEnabled(false);
        this.f10650f.b((Runnable) new aq.c(new b1(this, 14)));
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f10650f.getLayoutParams();
        layoutParams3.height = round5;
        layoutParams3.setMargins(intValue, 0, intValue, intValue);
        this.f10650f.setLayoutParams(layoutParams3);
        this.f10655l.setTranslationY((float) round3);
        FrameLayout frameLayout = (FrameLayout) view2.findViewById(R.id.resultFrame);
        frameLayout.getLayoutParams().height = round;
        frameLayout.getLayoutParams().width = round;
        this.f10648d.getLayoutParams().height = round2;
        LayerDrawable layerDrawable = (LayerDrawable) getResources().getDrawable(R.drawable.facetec_progress_bar);
        layerDrawable.mutate();
        Drawable drawable = layerDrawable.getDrawable(0);
        LayerDrawable layerDrawable2 = (LayerDrawable) ((ScaleDrawable) layerDrawable.getDrawable(1)).getDrawable();
        Drawable findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(R.id.progressFill);
        Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.progressGlow);
        float f9 = ((float) round4) / 2.0f;
        ((GradientDrawable) drawable).setCornerRadius(f9);
        ((GradientDrawable) findDrawableByLayerId).setCornerRadius(f9);
        ((GradientDrawable) findDrawableByLayerId2).setCornerRadius(f9);
        di.d(this.f10654k, drawable);
        di.c(this.f10654k, findDrawableByLayerId, findDrawableByLayerId2);
        this.f10654k.setProgressDrawable(layerDrawable);
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.f10654k.getLayoutParams();
        layoutParams4.height = round4;
        layoutParams4.topMargin = intValue;
        this.f10654k.setLayoutParams(layoutParams4);
        this.f10654k.setVisibility(0);
        di.c(this.f10651g);
        di.c(this.f10656m);
        di.c(this.f10647c);
        this.f10651g.setTypeface(FaceTecSDK.f9398a.f9361i.messageFont);
        this.f10656m.setTypeface(FaceTecSDK.f9398a.f9361i.messageFont);
        this.f10647c.setTypeface(FaceTecSDK.f9398a.f9361i.messageFont);
        if (this.f10664u) {
            this.f10651g.setText(b(this.f10668z, this.f10640B));
        } else {
            dg.c(this.f10651g, R.string.FaceTec_result_facescan_upload_message);
            this.f10656m.setImportantForAccessibility(1);
            this.f10651g.setImportantForAccessibility(1);
            TextView textView = this.f10651g;
            textView.setContentDescription(textView.getText().toString());
            this.f10651g.performAccessibilityAction(64, (Bundle) null);
            this.f10651g.sendAccessibilityEvent(8);
        }
        float f10 = a7 * 24.0f;
        this.f10651g.setTextSize(2, f10);
        this.f10647c.setTextSize(2, f10);
        this.f10656m.setTextSize(2, f10);
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.f10651g.getLayoutParams();
        layoutParams5.topMargin = intValue;
        layoutParams5.leftMargin = intValue;
        layoutParams5.rightMargin = intValue;
        this.f10651g.setLayoutParams(layoutParams5);
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) this.f10656m.getLayoutParams();
        layoutParams6.topMargin = intValue;
        layoutParams6.leftMargin = intValue;
        layoutParams6.rightMargin = intValue;
        this.f10656m.setLayoutParams(layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) this.f10647c.getLayoutParams();
        layoutParams7.topMargin = intValue;
        layoutParams7.leftMargin = intValue;
        layoutParams7.rightMargin = intValue;
        this.f10647c.setLayoutParams(layoutParams7);
        ViewGroup.LayoutParams layoutParams8 = this.f10649e.getLayoutParams();
        layoutParams8.height = round;
        layoutParams8.width = round;
        this.f10649e.setLayoutParams(layoutParams8);
        int d11 = ox.e.d();
        int d12 = hl.d();
        int intValue2 = ((Integer) di.c(fa.AnonymousClass11.e(), -1476736468, d11, 1476736476, new Object[0], qj.a.e(), d12)).intValue();
        int bi = di.bi();
        if (bi != 0) {
            a(new V(this, bi, 3));
            this.f10649e.setVisibility(0);
        } else if (intValue2 != 0) {
            this.f10649e.setImageResource(intValue2);
            this.f10649e.clearAnimation();
            this.f10649e.setVisibility(0);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration((long) FaceTecSDK.f9398a.f9361i.customActivityIndicatorRotationInterval);
            rotateAnimation.setRepeatCount(-1);
            this.f10649e.startAnimation(rotateAnimation);
        } else {
            a(new b1(this, 0));
        }
        if (!this.f10664u || FaceTecCustomization.f9352t == null) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.f10665v = z9;
        if (z9) {
            this.f10641C.post(new aq.c(new b1(this, 1)));
        }
        if (FaceTecSDK.f9398a.f9361i.showUploadProgressBar) {
            this.f10654k.setVisibility(0);
            a(new b1(this, 2));
        } else {
            this.f10654k.setVisibility(4);
        }
        a(new b1(this, 3));
        C0497q.b(df.RESULT_UPLOAD);
        this.f10642D = ((FaceTecSessionActivity) getActivity()).f10034q;
    }

    private static void I(byte b9, int i6, String str, Object[] objArr) {
        int i9;
        int i10 = i6;
        Class<Object> cls = Object.class;
        char[] cArr = (char[]) (str != null ? str.toCharArray() : str);
        hc hcVar = new hc();
        char[] cArr2 = f10637E;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i11])};
                    Object c9 = jf.c(-1292548554);
                    if (c9 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = (byte) b10;
                        c9 = jf.c((ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 23, (char) (Gravity.getAbsoluteGravity(0, 0) + 32492), ((Process.getThreadPriority(0) + 20) >> 6) + 2042, 1651376664, false, $$c(b10, b11, (byte) b11), new Class[]{Integer.TYPE});
                    }
                    cArr3[i11] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                    i11++;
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
        Object[] objArr3 = {Integer.valueOf(f10638F)};
        Object c10 = jf.c(-1292548554);
        if (c10 == null) {
            byte b12 = (byte) 0;
            byte b13 = (byte) b12;
            c10 = jf.c((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 22, (char) (32492 - TextUtils.indexOf("", "", 0)), 2042 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 1651376664, false, $$c(b12, b13, (byte) b13), new Class[]{Integer.TYPE});
        }
        char charValue = ((Character) ((Method) c10).invoke((Object) null, objArr3)).charValue();
        char[] cArr4 = new char[i10];
        if (i10 % 2 != 0) {
            i9 = i10 - 1;
            cArr4[i9] = (char) (cArr[i9] - b9);
        } else {
            i9 = i10;
        }
        if (i9 > 1) {
            hcVar.f11792a = 0;
            while (true) {
                int i12 = hcVar.f11792a;
                if (i12 >= i9) {
                    break;
                }
                char c11 = cArr[i12];
                hcVar.f11796e = c11;
                char c12 = cArr[i12 + 1];
                hcVar.f11795d = c12;
                if (c11 == c12) {
                    cArr4[i12] = (char) (c11 - b9);
                    cArr4[i12 + 1] = (char) (c12 - b9);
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
                    Object c13 = jf.c(-732887385);
                    if (c13 == null) {
                        int myPid = (Process.myPid() >> 22) + 24;
                        Class cls2 = Integer.TYPE;
                        c13 = jf.c(myPid, (char) (6432 - TextUtils.indexOf("", "", 0)), (KeyEvent.getMaxKeyCode() >> 16) + 24, 80364169, false, "C", new Class[]{cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls, cls, cls2, cls});
                    }
                    int intValue = ((Integer) ((Method) c13).invoke((Object) null, objArr4)).intValue();
                    int i13 = hcVar.f11797h;
                    if (intValue == i13) {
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
                        Object c14 = jf.c(-2060413198);
                        if (c14 == null) {
                            Class cls3 = Integer.TYPE;
                            c14 = jf.c((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 22, (char) ((Process.myPid() >> 22) + 61572), 3373 - (ViewConfiguration.getTapTimeout() >> 16), 1437323996, false, "z", new Class[]{cls, cls, cls3, cls3, cls, cls, cls3, cls3, cls, cls3, cls});
                        }
                        int intValue2 = ((Integer) ((Method) c14).invoke((Object) null, objArr5)).intValue();
                        int i14 = (hcVar.f11794c * charValue) + hcVar.f11797h;
                        int i15 = hcVar.f11792a;
                        cArr4[i15] = cArr2[intValue2];
                        cArr4[i15 + 1] = cArr2[i14];
                    } else {
                        int i16 = hcVar.f11793b;
                        int i17 = hcVar.f11794c;
                        if (i16 == i17) {
                            int i18 = ((hcVar.f11798i + charValue) - 1) % charValue;
                            hcVar.f11798i = i18;
                            int i19 = ((i13 + charValue) - 1) % charValue;
                            hcVar.f11797h = i19;
                            int i20 = (i17 * charValue) + i19;
                            int i21 = hcVar.f11792a;
                            cArr4[i21] = cArr2[(i16 * charValue) + i18];
                            cArr4[i21 + 1] = cArr2[i20];
                        } else {
                            int i22 = (i16 * charValue) + i13;
                            int i23 = (i17 * charValue) + hcVar.f11798i;
                            int i24 = hcVar.f11792a;
                            cArr4[i24] = cArr2[i22];
                            cArr4[i24 + 1] = cArr2[i23];
                        }
                    }
                }
                hcVar.f11792a += 2;
            }
        }
        for (int i25 = 0; i25 < i10; i25++) {
            cArr4[i25] = (char) (cArr4[i25] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    private void b(aq.c cVar) {
        this.f10641C.postDelayed(cVar, a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f10653i.setAlpha(0.4f);
        } else {
            if (motionEvent.getAction() != 3 && motionEvent.getX() >= 0.0f) {
                if (motionEvent.getX() <= ((float) (this.f10653i.getLeft() + this.f10653i.getWidth() + 10)) && motionEvent.getY() >= 0.0f) {
                    if (motionEvent.getY() <= ((float) (this.f10653i.getTop() + this.f10653i.getHeight() + 10))) {
                        if (motionEvent.getAction() == 1) {
                            this.f10653i.setAlpha(1.0f);
                            this.f10653i.performClick();
                        }
                    }
                }
            }
            this.f10653i.setAlpha(1.0f);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f() {
        this.f10668z = c.UPLOAD_COMPLETE_AWAITING_RESPONSE;
        b(new aq.c(new b1(this, 4)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        if (!this.f10667y) {
            this.f10641C.removeCallbacksAndMessages((Object) null);
            this.f10641C.postDelayed(new aq.c(new b1(this, 13)), 500);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        dm.a(this.f10649e, R.drawable.facetec_animated_activity_indicator_vector_drawable, (Animatable2Compat$AnimationCallback) null, true);
        this.f10649e.setColorFilter(di.U(), PorterDuff.Mode.SRC_IN);
        this.f10649e.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() {
        if (this.f10641C != null && !this.f10667y) {
            c(true);
            if (c() && FaceTecSDK.f9398a.f9361i.showUploadProgressBar) {
                a(new b1(this, 5));
            }
            this.f10641C.postDelayed(new aq.c(new b1(this, 6)), 3000);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() {
        if (!this.f10667y) {
            this.f10641C.removeCallbacksAndMessages((Object) null);
            this.f10668z = c.STILL_UPLOADING;
            c(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.f10651g.setText(b(this.f10668z, this.f10640B));
        this.f10651g.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() {
        if (!this.f10667y) {
            this.f10641C.removeCallbacksAndMessages((Object) null);
            e(new aq.c(new b1(this, 11)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(Runnable runnable) {
        RelativeLayout relativeLayout = this.f10655l;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() {
        this.f10655l.animate().alpha(1.0f).setDuration(500).setStartDelay(0).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).start();
        this.f10663t.animate().alpha(1.0f).setDuration(500).setStartDelay(0).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() {
        bg bgVar = (bg) getActivity();
        if (bgVar != null) {
            bgVar.p();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q() {
        ProgressBar progressBar = this.f10654k;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(progressBar, "progress", new int[]{progressBar.getProgress(), 3000});
        this.f10662s = ofInt;
        ofInt.setDuration(3000);
        this.f10662s.start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() {
        if (!this.f10667y) {
            this.f10641C.removeCallbacksAndMessages((Object) null);
            this.f10668z = c.UPLOAD_STARTED;
            c(false);
            this.f10641C.postDelayed(new aq.c(new b1(this, 8)), this.f10664u ? 8000 : 6000);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) getActivity();
        if (faceTecSessionActivity != null) {
            faceTecSessionActivity.f10035r.c();
        }
    }

    public final void g(Runnable runnable) {
        if (c()) {
            this.f10663t.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
            this.f10646b.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
            this.f10651g.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
            this.f10649e.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new d1(this, runnable, 2))).start();
        }
    }

    private String b(c cVar, e eVar) {
        if (!this.f10664u) {
            return dg.b(R.string.FaceTec_result_facescan_upload_message);
        }
        if (FaceTecCustomization.f9352t == null) {
            return dg.b(R.string.FaceTec_result_idscan_upload_message);
        }
        dp dpVar = dp.UNKNOWN;
        int i6 = AnonymousClass1.f10670c[eVar.ordinal()];
        if (i6 == 2) {
            int i9 = AnonymousClass1.f10671e[cVar.ordinal()];
            if (i9 == 1) {
                dpVar = dp.IDSCAN_FRONT_SIDE_UPLOAD_STARTED;
            } else if (i9 == 2) {
                dpVar = dp.IDSCAN_FRONT_SIDE_STILL_UPLOADING;
            } else if (i9 == 3) {
                dpVar = dp.IDSCAN_FRONT_SIDE_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i9 == 4) {
                dpVar = dp.IDSCAN_FRONT_SIDE_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        } else if (i6 == 3) {
            int i10 = AnonymousClass1.f10671e[cVar.ordinal()];
            if (i10 == 1) {
                dpVar = dp.IDSCAN_BACK_SIDE_UPLOAD_STARTED;
            } else if (i10 == 2) {
                dpVar = dp.IDSCAN_BACK_SIDE_STILL_UPLOADING;
            } else if (i10 == 3) {
                dpVar = dp.IDSCAN_BACK_SIDE_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i10 == 4) {
                dpVar = dp.IDSCAN_BACK_SIDE_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        } else if (i6 == 4) {
            int i11 = AnonymousClass1.f10671e[cVar.ordinal()];
            if (i11 == 1) {
                dpVar = dp.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_STARTED;
            } else if (i11 == 2) {
                dpVar = dp.IDSCAN_USER_CONFIRMED_INFO_STILL_UPLOADING;
            } else if (i11 == 3) {
                dpVar = dp.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i11 == 4) {
                dpVar = dp.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        } else if (i6 == 5) {
            int i12 = AnonymousClass1.f10671e[cVar.ordinal()];
            if (i12 == 1) {
                dpVar = dp.NFC_UPLOAD_STARTED;
            } else if (i12 == 2) {
                dpVar = dp.NFC_STILL_UPLOADING;
            } else if (i12 == 3) {
                dpVar = dp.NFC_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i12 == 4) {
                dpVar = dp.NFC_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        } else if (i6 == 6) {
            int i13 = AnonymousClass1.f10671e[cVar.ordinal()];
            if (i13 == 1) {
                dpVar = dp.SKIPPED_NFC_UPLOAD_STARTED;
            } else if (i13 == 2) {
                dpVar = dp.SKIPPED_NFC_STILL_UPLOADING;
            } else if (i13 == 3) {
                dpVar = dp.SKIPPED_NFC_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i13 == 4) {
                dpVar = dp.SKIPPED_NFC_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        }
        int e9 = qj.a.e();
        String str = (String) di.c(pl.j(), -133887489, e9, 133887516, new Object[]{dpVar}, gd.AnonymousClass8.d(), gd.AnonymousClass8.d());
        if (str != null) {
            return str;
        }
        if (cVar == c.UPLOAD_COMPLETE_AWAITING_PROCESSING) {
            return b(c.UPLOAD_COMPLETE_AWAITING_RESPONSE, eVar);
        }
        if (cVar == c.UPLOAD_COMPLETE_AWAITING_RESPONSE || cVar == c.STILL_UPLOADING) {
            return b(c.UPLOAD_STARTED, eVar);
        }
        if (!this.f10664u) {
            return dg.b(R.string.FaceTec_result_facescan_upload_message);
        }
        if (eVar == e.NFC) {
            return dg.b(R.string.FaceTec_result_nfc_upload_message);
        }
        return dg.b(R.string.FaceTec_result_idscan_upload_message);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(Runnable runnable) {
        this.f10663t.setVisibility(8);
        this.f10646b.setVisibility(8);
        this.f10651g.setVisibility(8);
        this.f10649e.setVisibility(4);
        this.f10645a.setAlpha(0.0f);
        this.f10660q.setAlpha(0.0f);
        this.f10660q.setVisibility(0);
        this.f10645a.setVisibility(0);
        if (!this.f10642D) {
            this.f10650f.setVisibility(0);
        }
        runnable.run();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(Runnable runnable) {
        e(new aq.c(runnable));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(Runnable runnable) {
        this.f10663t.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).start();
        dm.a((View) this.f10655l, 0.0f, (Runnable) new d1(this, runnable, 3));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(Runnable runnable) {
        a(new d1(this, runnable, 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.f10641C.removeCallbacksAndMessages((Object) null);
        if (!this.f10667y) {
            this.f10668z = c.UPLOAD_COMPLETE_AWAITING_PROCESSING;
            c(true);
            this.f10641C.postDelayed(new aq.c(new b1(this, 9)), 1000);
        }
    }

    public final void e(String str) {
        if (c() && !this.f10665v) {
            b(new aq.c(new D(this, str, 19)));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        ((FaceTecSessionActivity) getActivity()).l();
    }

    private void c(boolean z9) {
        this.f10641C.removeCallbacksAndMessages((Object) null);
        b(new aq.c(new F0(2, this, z9)));
    }

    private void e(aq.c cVar) {
        if (!c() || this.f10654k.getProgress() == this.f10654k.getMax() || !FaceTecSDK.f9398a.f9361i.showUploadProgressBar) {
            cVar.run();
        } else {
            a(new c1(this, cVar, 1));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(aq.c cVar) {
        ObjectAnimator objectAnimator = this.f10662s;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.f10662s = null;
        }
        ProgressBar progressBar = this.f10654k;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(progressBar, "progress", new int[]{progressBar.getProgress(), this.f10654k.getMax()});
        ofInt.setDuration(500);
        ofInt.addListener(new Z(cVar, 3));
        ofInt.start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f10663t.setAlpha(0.4f);
        } else {
            if (motionEvent.getAction() != 3 && motionEvent.getX() >= 0.0f) {
                if (motionEvent.getX() <= ((float) (this.f10663t.getLeft() + this.f10663t.getWidth() + 10)) && motionEvent.getY() >= 0.0f && motionEvent.getY() <= ((float) (this.f10663t.getHeight() + 10))) {
                    if (motionEvent.getAction() == 1) {
                        this.f10663t.performClick();
                    }
                }
            }
            this.f10663t.setAlpha(1.0f);
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(aq.c cVar, Animator animator) {
        if (cVar != null) {
            cVar.run();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g() {
        this.f10641C.removeCallbacksAndMessages((Object) null);
        this.f10667y = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        this.f10663t.setEnabled(false);
        this.f10663t.setClickable(false);
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://dev.facetec.com/removing-development-mode-watermark")));
    }

    public final void c(boolean z9, boolean z10, String str, Runnable runnable) {
        if (getActivity() != null && c()) {
            TextView textView = this.f10651g;
            if (textView != null) {
                textView.setImportantForAccessibility(2);
            }
            b();
            if (!this.f10664u) {
                if (str == null) {
                    str = dg.b(R.string.FaceTec_result_success_message);
                }
                this.f10656m.setText(str);
                if (z9) {
                    this.f10656m.setContentDescription(str);
                    this.f10656m.performAccessibilityAction(64, (Bundle) null);
                    this.f10656m.sendAccessibilityEvent(8);
                    this.f10656m.announceForAccessibility(str);
                }
            } else if (z9) {
                if (str == null) {
                    str = dg.b(R.string.FaceTec_result_success_message);
                }
                this.f10656m.setText(str);
            } else {
                if (str == null) {
                    str = dg.b(R.string.FaceTec_result_idscan_unsuccess_message);
                }
                this.f10656m.setText(str);
            }
            this.f10667y = true;
            b((Runnable) new aq.c(new C0504t0(this, z9, runnable, z10)));
        }
    }

    private void e(boolean z9, aq.c cVar) {
        if (getActivity() == null || !c()) {
            return;
        }
        int aS = z9 ? di.aS() : ((Integer) di.c(hq.c(), 1784347203, gd.AnonymousClass9.d(), -1784347167, new Object[0], hq.c(), gd.AnonymousClass8.d())).intValue();
        boolean z10 = aS != 0;
        int intValue = z9 ? ((Integer) di.c(ox.e.d(), 734205496, rg.a(), -734205494, new Object[0], pl.j(), ox.e.d())).intValue() : di.bg();
        a(new e1(this, z10, intValue != 0, intValue, aS, z9, cVar));
    }

    public final void d(float f9) {
        if (c()) {
            float progress = ((float) this.f10654k.getProgress()) / ((float) this.f10654k.getMax());
            if (f9 <= 1.0f && progress < f9) {
                if (f9 == 1.0f && !this.f10666w) {
                    this.f10666w = true;
                    if (this.f10665v) {
                        this.f10641C.post(new aq.c(new b1(this, 12)));
                    }
                }
                float f10 = (f9 * 10000.0f) - 1000.0f;
                if (f10 > ((float) this.f10654k.getProgress())) {
                    ObjectAnimator objectAnimator = this.f10662s;
                    if (objectAnimator != null) {
                        objectAnimator.end();
                        this.f10662s = null;
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        this.f10654k.setProgress(Math.round(f10), true);
                    } else {
                        this.f10654k.setProgress(Math.round(f10));
                    }
                }
                this.x.removeCallbacks(this.f10644H);
                this.x.postDelayed(this.f10644H, 600000);
            }
        }
    }

    private long a() {
        if (this.f10639A != -1) {
            try {
                Object[] objArr = new Object[1];
                I((byte) (124 - Color.red(0)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 16, "\u000e\n\u0002\u0007\u0005\u0003\u0004\n\u000f\u0006\n\u0003\f\u0005\t\r", objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                I((byte) (Color.blue(0) + 39), TextUtils.lastIndexOf("", '0', 0, 0) + 9, "\n\u0004\u000b\f\u0004\u0000\r\t", objArr2);
                long longValue = (((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() / 1000000) - this.f10639A;
                if (longValue < 1000) {
                    return 1000 - longValue;
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(boolean z9, boolean z10, int i6, int i9, boolean z11, aq.c cVar) {
        this.f10646b.setVisibility(0);
        if (z9 || z10) {
            this.f10658o.setImageDrawable((Drawable) null);
            this.f10658o.clearColorFilter();
            this.f10658o.invalidate();
        }
        this.f10657n.clearColorFilter();
        this.f10657n.invalidate();
        if (z10) {
            dm.a(this.f10657n, i6, (Animatable2Compat$AnimationCallback) null, false);
        } else {
            if (z9) {
                this.f10658o.setImageResource(i9);
                this.f10658o.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(0).setStartDelay(0).setListener((Animator.AnimatorListener) null).start();
                this.f10658o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(500).setStartDelay(0).setInterpolator(new DecelerateInterpolator()).setListener((Animator.AnimatorListener) null).start();
            } else {
                this.f10658o.setColorFilter(((Integer) di.c(ox.e.d(), 124075417, hq.c(), -124075393, new Object[]{getActivity()}, gd.AnonymousClass8.d(), hq.c())).intValue(), PorterDuff.Mode.SRC_IN);
                dm.a(this.f10658o, R.drawable.facetec_animated_result_background, (Animatable2Compat$AnimationCallback) null, true);
            }
            int i10 = z11 ? R.drawable.facetec_animated_success_foreground : R.drawable.facetec_animated_unsuccess_foreground;
            this.f10657n.setColorFilter(di.m((Context) getActivity()), PorterDuff.Mode.SRC_IN);
            dm.a(this.f10657n, i10, (Animatable2Compat$AnimationCallback) null, false);
        }
        dm.a(this.f10657n);
        dm.a((View) this.f10660q, 0.0f, (Runnable) null);
        dm.a((View) this.f10646b, 1.0f, (Runnable) new c1(this, cVar, 2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(Runnable runnable) {
        this.j.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).withEndAction(runnable).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(aq.c cVar) {
        this.f10654k.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(cVar).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(int i6, int i9, aq.c cVar) {
        this.f10646b.setVisibility(0);
        this.f10658o.setImageDrawable((Drawable) null);
        this.f10658o.clearColorFilter();
        this.f10658o.invalidate();
        this.f10657n.clearColorFilter();
        this.f10657n.invalidate();
        if (i6 != 0) {
            dm.a(this.f10657n, i6, (Animatable2Compat$AnimationCallback) null, true);
        } else {
            Drawable e9 = K.e.e(getActivity(), i9);
            this.f10657n.setColorFilter(dm.e(getActivity(), di.S()), PorterDuff.Mode.SRC_IN);
            this.f10657n.setImageDrawable(e9);
        }
        dm.a((View) this.f10660q, 0.0f, (Runnable) null);
        dm.a((View) this.f10646b, 1.0f, (Runnable) new c1(this, cVar, 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(boolean z9) {
        if (this.f10651g != null) {
            String b9 = b(this.f10668z, this.f10640B);
            if (!b9.equals(this.f10651g.getText().toString())) {
                if (!z9) {
                    this.f10651g.setText(b9);
                    try {
                        Object[] objArr = new Object[1];
                        I((byte) (View.combineMeasuredStates(0, 0) + 124), 16 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\u000e\n\u0002\u0007\u0005\u0003\u0004\n\u000f\u0006\n\u0003\f\u0005\t\r", objArr);
                        Class<?> cls = Class.forName((String) objArr[0]);
                        Object[] objArr2 = new Object[1];
                        I((byte) (39 - Color.alpha(0)), 8 - View.MeasureSpec.getMode(0), "\n\u0004\u000b\f\u0004\u0000\r\t", objArr2);
                        this.f10639A = ((Long) cls.getMethod((String) objArr2[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() / 1000000;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                } else {
                    Object[] objArr3 = new Object[1];
                    I((byte) (124 - TextUtils.getCapsMode("", 0, 0)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 16, "\u000e\n\u0002\u0007\u0005\u0003\u0004\n\u000f\u0006\n\u0003\f\u0005\t\r", objArr3);
                    Class<?> cls2 = Class.forName((String) objArr3[0]);
                    Object[] objArr4 = new Object[1];
                    I((byte) (39 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), TextUtils.indexOf("", '0', 0) + 9, "\n\u0004\u000b\f\u0004\u0000\r\t", objArr4);
                    this.f10639A = (((Long) cls2.getMethod((String) objArr4[0], (Class[]) null).invoke((Object) null, (Object[]) null)).longValue() / 1000000) + 1000;
                    this.f10651g.animate().alpha(0.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new b1(this, 7))).start();
                }
            }
        }
    }

    public final void e(Runnable runnable) {
        if (c()) {
            this.f10646b.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(runnable)).start();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(aq.c cVar) {
        this.f10649e.setImageDrawable((Drawable) null);
        this.f10656m.animate().alpha(1.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).start();
        aq.e(cVar, (long) di.i());
    }

    public final void d(boolean z9, String str, Runnable runnable) {
        c(z9, false, str, runnable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(int i6) {
        dm.a(this.f10649e, i6, new Animatable2Compat$AnimationCallback() {
            public final void onAnimationEnd(Drawable drawable) {
                cu.this.a(new C(this, 7));
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void a() {
                dm.a(cu.this.f10649e);
            }
        }, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(aq.c cVar) {
        this.f10656m.animate().alpha(1.0f).setDuration((long) di.n()).setStartDelay(0).setListener((Animator.AnimatorListener) null).start();
        aq.e(cVar, (long) di.n());
    }

    public final void c(Runnable runnable) {
        if (c()) {
            aq.e(new aq.c(new d1(this, runnable, 1)), 500);
        }
    }

    public final void d(Runnable runnable) {
        if (getActivity() != null) {
            a(new d1(this, runnable, 5));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(boolean z9, Runnable runnable, boolean z10) {
        if (z9) {
            e(true, new aq.c(runnable));
        } else if (z10) {
            aq.c cVar = new aq.c(runnable);
            if (getActivity() != null && c()) {
                a(new i1(this, di.bj(), R.drawable.facetec_internal_warning, cVar, 2));
            }
        } else if (this.f10664u) {
            e(false, new aq.c(runnable));
        } else {
            d((Runnable) new aq.c(runnable));
        }
    }

    private void b() {
        this.x.removeCallbacks(this.f10644H);
        this.f10641C.removeCallbacksAndMessages((Object) null);
    }

    public final void b(Runnable runnable) {
        if (c()) {
            b();
            this.f10667y = true;
            b(new aq.c(new d1(this, runnable, 4)));
        }
    }
}
