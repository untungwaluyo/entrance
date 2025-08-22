package com.facetec.sdk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.aq;
import com.facetec.sdk.bf;
import com.facetec.sdk.bg;
import com.facetec.sdk.cb;
import com.facetec.sdk.ch;
import com.facetec.sdk.gd;
import com.facetec.sdk.ox;
import com.facetec.sdk.pe;
import com.facetec.sdk.qj;

abstract class bc extends aq {

    /* renamed from: A  reason: collision with root package name */
    private aq.c f9953A = null;

    /* renamed from: B  reason: collision with root package name */
    private Runnable f9954B;

    /* renamed from: C  reason: collision with root package name */
    private cb f9955C;

    /* renamed from: D  reason: collision with root package name */
    private Handler f9956D = new Handler(Looper.getMainLooper());

    /* renamed from: E  reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f9957E = new ViewTreeObserver.OnGlobalLayoutListener() {
        public final void onGlobalLayout() {
            bc bcVar = bc.this;
            if (!bcVar.f9971n) {
                bcVar.f9971n = true;
                float a3 = di.a() * di.e();
                int d9 = (int) (ba.d(35) * a3);
                int j = pl.j();
                int d10 = gd.AnonymousClass9.d();
                int intValue = ((Integer) di.c(pl.j(), -522567958, j, 522567998, new Object[0], qj.a.e(), d10)).intValue();
                float f9 = ((float) intValue) / 2.0f;
                int round = Math.round(f9);
                int round2 = Math.round(f9);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bc.this.f9966h.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, intValue);
                bc.this.f9966h.setLayoutParams(layoutParams);
                bc.this.f9960b.setLayoutParams(new LinearLayout.LayoutParams((int) ((((float) dm.e().width) * di.e()) - ((float) (intValue << 1))), (int) (ba.d(50) * a3)));
                bc.this.f9960b.requestLayout();
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) bc.this.f9959a.getLayoutParams();
                layoutParams2.setMargins(round, round, 0, 0);
                layoutParams2.setMarginStart(round);
                layoutParams2.setMarginEnd(round);
                bc.this.f9959a.setLayoutParams(layoutParams2);
                bc.this.f9959a.setPadding(round2, round2, round2, round2);
                bc.this.f9959a.getLayoutParams().height = d9;
                bc.this.f9959a.getLayoutParams().width = d9;
                bc.this.f9959a.requestLayout();
                bc.this.f9964f.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).start();
            }
        }
    };

    /* renamed from: F  reason: collision with root package name */
    private final cb.c f9958F = new C0476f0(this);

    /* renamed from: a  reason: collision with root package name */
    protected ImageView f9959a;

    /* renamed from: b  reason: collision with root package name */
    protected C0467b f9960b;

    /* renamed from: c  reason: collision with root package name */
    protected RelativeLayout f9961c;

    /* renamed from: d  reason: collision with root package name */
    protected ViewGroup f9962d;

    /* renamed from: e  reason: collision with root package name */
    protected az f9963e;

    /* renamed from: f  reason: collision with root package name */
    protected View f9964f;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f9965g = false;

    /* renamed from: h  reason: collision with root package name */
    protected ViewGroup f9966h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f9967i = false;
    protected Animator j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f9968k = false;

    /* renamed from: l  reason: collision with root package name */
    private TextView f9969l;

    /* renamed from: m  reason: collision with root package name */
    private ImageView f9970m;

    /* renamed from: n  reason: collision with root package name */
    boolean f9971n = false;

    /* renamed from: o  reason: collision with root package name */
    private TextView f9972o;

    /* renamed from: p  reason: collision with root package name */
    private ImageView f9973p;

    /* renamed from: q  reason: collision with root package name */
    private TextView f9974q;

    /* renamed from: r  reason: collision with root package name */
    private TextView f9975r;

    /* renamed from: s  reason: collision with root package name */
    private TextView f9976s;

    /* renamed from: t  reason: collision with root package name */
    private TextView f9977t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f9978u = false;

    /* renamed from: v  reason: collision with root package name */
    private Handler f9979v;

    /* renamed from: w  reason: collision with root package name */
    private Animator f9980w;
    private View x;

    /* renamed from: y  reason: collision with root package name */
    private AnimatorSet f9981y;

    /* renamed from: z  reason: collision with root package name */
    private ch.d f9982z;

    /* renamed from: com.facetec.sdk.bc$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9984a;

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ int[] f9985d;

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f9986e;

        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|(2:1|2)|3|(2:5|6)|7|9|10|(2:11|12)|13|15|16|17|18|19|20|21|23|24|(3:25|26|28)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0069 */
        static {
            /*
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation[] r0 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9986e = r0
                r1 = 1
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r2 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f9986e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r3 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f9986e     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r3 = f9986e     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.DISABLED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r5 = 4
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.facetec.sdk.cs[] r3 = com.facetec.sdk.cs.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f9985d = r3
                com.facetec.sdk.cs r4 = com.facetec.sdk.cs.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r3 = f9985d     // Catch:{ NoSuchFieldError -> 0x004e }
                com.facetec.sdk.cs r4 = com.facetec.sdk.cs.DARK_AS_POSSIBLE     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r3 = f9985d     // Catch:{ NoSuchFieldError -> 0x0058 }
                com.facetec.sdk.cs r4 = com.facetec.sdk.cs.BRIGHT_AS_POSSIBLE     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                com.facetec.sdk.cn[] r2 = com.facetec.sdk.cn.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f9984a = r2
                com.facetec.sdk.cn r3 = com.facetec.sdk.cn.ENABLE     // Catch:{ NoSuchFieldError -> 0x0069 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0069 }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0069 }
            L_0x0069:
                int[] r1 = f9984a     // Catch:{ NoSuchFieldError -> 0x0073 }
                com.facetec.sdk.cn r2 = com.facetec.sdk.cn.DISABLE     // Catch:{ NoSuchFieldError -> 0x0073 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0073 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0073 }
            L_0x0073:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bc.AnonymousClass5.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() {
        cb cbVar;
        bf j5 = j();
        if (j5 == null) {
            cbVar = null;
        } else {
            cbVar = new cb(j5);
        }
        this.f9955C = cbVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() {
        if (c()) {
            C0467b bVar = this.f9960b;
            if (!bVar.f9925e && !this.f9978u && bVar.isEnabled()) {
                this.f9960b.e(true, false);
            }
        }
        this.f9979v.postDelayed(this.f9954B, 5000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C() {
        ch q5 = q();
        cb cbVar = this.f9955C;
        if (cbVar != null && q5 != null) {
            cbVar.d(this.f9958F, q5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() {
        boolean z9;
        p();
        if (j() != null && !j().f10003F) {
            boolean h5 = h();
            if (this.f9967i || du.d()) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean isEnabled = this.f9960b.isEnabled();
            if (h5 && z9 && isEnabled) {
                z();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() {
        bf j5 = j();
        if (j5 != null) {
            j5.f10011N.c(Boolean.TRUE);
        }
    }

    private void a(cn cnVar) {
        if (h()) {
            if (!du.d()) {
                int i6 = AnonymousClass5.f9984a[cnVar.ordinal()];
                if (i6 != 1) {
                    if (i6 == 2 && this.f9960b.isEnabled() && !this.f9967i) {
                        this.f9960b.e(false, true);
                    }
                } else if (!this.f9960b.isEnabled()) {
                    this.f9960b.e(true, true);
                }
            } else if (!this.f9960b.isEnabled()) {
                this.f9960b.e(true, true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Context context, boolean z9) {
        ch q5 = q();
        if (q5 != null) {
            N n5 = new N(this, 1);
            this.f9982z = n5;
            q5.e((ch.d) n5);
            if (!q5.c(context, z9) && j() != null) {
                Object[] objArr = {j(), as.f9828v};
                int c9 = ox.d.c();
                bf.e(pe.c.a(), ey.h(), -1761426436, pe.c.a(), objArr, c9, 1761426443);
            }
        }
    }

    private aq.c r() {
        return new aq.c(new C0474e0(this, 1));
    }

    private void s() {
        y();
        ch q5 = q();
        if (q5 != null) {
            q5.b(this.f9982z);
            this.f9982z = null;
        }
    }

    public static void t() {
        bx.f10309a = false;
        cp.A(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() {
        if (getActivity() != null) {
            e(true);
            this.f9959a.setEnabled(true);
            this.f9960b.setEnabled(true);
            a();
        }
    }

    private void v() {
        if (j() != null) {
            db.d(new C0474e0(this, 4));
        }
    }

    private void w() {
        Handler handler = new Handler();
        this.f9979v = handler;
        C0474e0 e0Var = new C0474e0(this, 0);
        this.f9954B = e0Var;
        handler.post(e0Var);
    }

    /* access modifiers changed from: private */
    /* renamed from: x */
    public void z() {
        this.f9978u = true;
        this.f9959a.setEnabled(false);
        e(false);
        this.f9960b.e(false, true);
        this.j = ObjectAnimator.ofFloat((Object) null, "alpha", new float[]{1.0f, 0.0f}).setDuration(1000);
        m();
    }

    private void y() {
        cb cbVar = this.f9955C;
        if (cbVar != null) {
            cbVar.e();
            this.f9955C = null;
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public final void d(Runnable runnable, int i6) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.f9981y = animatorSet;
        animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(this.f9962d, View.ALPHA, new float[]{1.0f, 0.0f})});
        this.f9981y.setDuration((long) i6);
        this.f9981y.addListener(new C0480h0(runnable, 0));
        this.f9981y.start();
    }

    public abstract void e();

    public final void e(boolean z9) {
        if (c() && FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            this.f9973p.setEnabled(z9);
        }
    }

    public abstract void g();

    public abstract boolean h();

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public Animator onCreateAnimator(int i6, boolean z9, int i9) {
        Animator animator;
        Animator animator2;
        if (z9 && (animator2 = this.f9980w) != null) {
            return animator2;
        }
        if (z9 || (animator = this.j) == null) {
            return super.onCreateAnimator(i6, z9, i9);
        }
        return animator;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.facetec_guidance_fragment, viewGroup, false);
        this.x = inflate;
        return inflate;
    }

    public void onDestroy() {
        super.onDestroy();
        y();
        C0467b bVar = this.f9960b;
        if (bVar != null) {
            bVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.f9957E);
        }
    }

    public void onPause() {
        Runnable runnable;
        super.onPause();
        this.x.removeCallbacks((Runnable) null);
        AnimatorSet animatorSet = this.f9981y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        Handler handler = this.f9979v;
        if (handler != null && (runnable = this.f9954B) != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ay.f9878d = false;
        this.f9964f = view.findViewById(R.id.centerContentView);
        this.f9963e = (az) view.findViewById(R.id.zoomDialogBackground);
        this.f9966h = (ViewGroup) view.findViewById(R.id.bottomLayout);
        this.f9962d = (ViewGroup) view.findViewById(R.id.zoomDialogForeground);
        this.f9959a = (ImageView) view.findViewById(R.id.backButton);
        this.f9972o = (TextView) view.findViewById(R.id.zoomDialogIconSubtext);
        this.f9970m = (ImageView) view.findViewById(R.id.iconImageView);
        this.f9969l = (TextView) view.findViewById(R.id.zoomDialogHeader);
        this.f9976s = (TextView) view.findViewById(R.id.messageView1);
        this.f9975r = (TextView) view.findViewById(R.id.messageView2);
        this.f9974q = (TextView) view.findViewById(R.id.zoomDialogText3);
        this.f9977t = (TextView) view.findViewById(R.id.zoomDialogText4);
        this.f9960b = (C0467b) view.findViewById(R.id.zoomDialogActionButton);
        this.f9961c = (RelativeLayout) view.findViewById(R.id.guidanceTransitionView);
        bf j5 = j();
        if (q() != null && j5 != null && j5.a() == bg.d.GRANTED && !this.f9965g) {
            b((Context) j5, this.f9968k);
        }
        this.f9973p = j5.f10041y;
        l();
    }

    private void p() {
        this.f9956D.removeCallbacksAndMessages((Object) null);
        this.f9953A = null;
    }

    private ch q() {
        bf j5 = j();
        if (j5 != null) {
            return j5.f10051c;
        }
        return null;
    }

    public final void b(boolean z9, int i6, int i9) {
        ImageView f9;
        if (c() && (f9 = f()) != null) {
            float f10 = z9 ? 1.0f : 0.0f;
            int i10 = 0;
            if (i6 == 0 && i9 == 0) {
                f9.setAlpha(f10);
                if (!z9) {
                    i10 = 8;
                }
                f9.setVisibility(i10);
                return;
            }
            if (z9) {
                f9.setVisibility(0);
            }
            f9.animate().alpha(f10).setDuration((long) i6).setStartDelay((long) i9).setListener((Animator.AnimatorListener) null).withEndAction(new aq.c(new C0478g0(0, this, f9, z9))).start();
        }
    }

    public final ImageView f() {
        if (FaceTecSDK.f9398a.f9362k.f9347c == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            return this.f9973p;
        }
        if (FaceTecSDK.f9398a.f9362k.f9347c != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            return this.f9959a;
        }
        return null;
    }

    public final bg i() {
        return (bg) getActivity();
    }

    public final bf j() {
        return (bf) getActivity();
    }

    public final void k() {
        ImageView imageView = this.f9959a;
        if (imageView != null && FaceTecSDK.f9398a.f9362k.f9347c != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            imageView.setImageResource(di.aP());
        }
    }

    public void l() {
        this.f9959a.setEnabled(false);
        e(false);
        if (FaceTecSDK.f9398a.f9362k.f9347c != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            this.f9959a.setImageResource(di.aP());
        }
        int i6 = AnonymousClass5.f9986e[FaceTecSDK.f9398a.f9362k.f9347c.ordinal()];
        if (i6 == 2) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f9959a.getLayoutParams();
            layoutParams.removeRule(20);
            layoutParams.addRule(21);
            this.f9959a.setLayoutParams(layoutParams);
        } else if (i6 == 3 || i6 == 4) {
            this.f9959a.setVisibility(8);
        }
        float a3 = di.a() * di.e();
        di.c((View) this.f9961c);
        this.f9972o.setTypeface(bm.f10122a);
        float f9 = 20.0f * a3;
        this.f9972o.setTextSize(2, f9);
        di.a(this.f9972o);
        this.f9972o.setLineSpacing(0.0f, 1.1f);
        this.f9969l.setTypeface(bm.f10125d);
        di.a(this.f9969l);
        this.f9969l.setTypeface(bm.f10125d);
        this.f9969l.setTextSize(2, a3 * 28.0f);
        this.f9969l.setLineSpacing(0.0f, 1.1f);
        this.f9976s.setTypeface(bm.f10122a);
        this.f9975r.setTypeface(bm.f10122a);
        this.f9974q.setTypeface(bm.f10122a);
        this.f9977t.setTypeface(bm.f10122a);
        this.f9976s.setTextSize(2, f9);
        this.f9975r.setTextSize(2, f9);
        this.f9974q.setTextSize(2, f9);
        this.f9977t.setTextSize(2, f9);
        this.f9976s.setLineSpacing(0.0f, 1.1f);
        this.f9975r.setLineSpacing(0.0f, 1.1f);
        this.f9974q.setLineSpacing(0.0f, 1.1f);
        this.f9977t.setLineSpacing(0.0f, 1.1f);
        di.a(this.f9976s);
        di.a(this.f9975r);
        di.a(this.f9974q);
        di.a(this.f9977t);
        this.f9960b.setEnabled(false);
        this.f9960b.a();
        this.f9960b.setAlpha(0.0f);
        this.f9964f.setAlpha(0.0f);
        b(false, 0, 0);
        this.f9960b.getViewTreeObserver().addOnGlobalLayoutListener(this.f9957E);
        ba.c(getActivity());
        this.f9959a.setOnClickListener(new C0482i0(this, 0));
        this.f9959a.setOnTouchListener(new W(this, 1));
        this.f9960b.b((Runnable) new aq.c(new C0474e0(this, 2)));
        this.x.post(new aq.c(new C0474e0(this, 3)));
    }

    public void m() {
        d();
    }

    public final void n() {
        this.f9978u = false;
    }

    public final void o() {
        if (c()) {
            C0467b bVar = this.f9960b;
            if (bVar == null || this.f9959a == null) {
                C0497q.d((Context) j(), C0469c.NON_FATAL_ERROR, "XML views are null unexpectedly. [0]", (Throwable) null);
            } else {
                bVar.e();
            }
            e();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(boolean z9, ImageView imageView) {
        if (c() && !z9) {
            imageView.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public void a(cv cvVar, cs csVar, co coVar, cn cnVar) {
        bf j5;
        if (!this.f9978u && c() && (j5 = j()) != null) {
            if (cvVar == cv.TIMEOUT_GO_TO_RETRY) {
                if (j5.f10051c == null || !ch.n() || !h()) {
                    a(cnVar);
                    s();
                    j5.h();
                    return;
                }
                s();
                r().run();
            } else if (cvVar == cv.DETECTING_LIGHT_MODE) {
                a(cnVar);
                int i6 = AnonymousClass5.f9985d[csVar.ordinal()];
                if (i6 == 2) {
                    j5.f10011N.c();
                } else if (i6 == 3) {
                    j5.f10011N.c(Boolean.FALSE);
                }
                if (cnVar == cn.ENABLE) {
                    boolean h5 = h();
                    boolean z9 = this.f9967i;
                    boolean isEnabled = this.f9960b.isEnabled();
                    boolean z10 = this.f9953A != null;
                    if (h5 && z9 && isEnabled && !z10) {
                        p();
                        aq.c r7 = r();
                        this.f9953A = r7;
                        this.f9956D.postDelayed(r7, 2000);
                        return;
                    }
                    return;
                }
                p();
            } else {
                s();
            }
        }
    }

    public final void b(Context context, boolean z9) {
        bf j5 = j();
        if (j5 != null) {
            j5.f10004G = bf.e.PRE_SESSION_STARTED;
        }
        d(new C0478g0(this, context, z9), 20);
        w();
        if (FaceTecSDK.f9399b == FaceTecSDK.c.NORMAL) {
            if (q() != null) {
                v();
            }
            d(new C0474e0(this, 5), 185);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        this.f9959a.setAlpha(1.0f);
        this.f9959a.setEnabled(false);
        e(false);
        this.f9960b.e(false, true);
        b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f9959a.setAlpha(0.4f);
        } else {
            if (motionEvent.getAction() != 3 && motionEvent.getX() >= 0.0f) {
                if (motionEvent.getX() <= ((float) (this.f9959a.getLeft() + this.f9959a.getWidth() + 10)) && motionEvent.getY() >= 0.0f) {
                    if (motionEvent.getY() <= ((float) (this.f9959a.getTop() + this.f9959a.getHeight() + 10))) {
                        if (motionEvent.getAction() == 1) {
                            this.f9959a.performClick();
                        }
                    }
                }
            }
            this.f9959a.setAlpha(1.0f);
        }
        return true;
    }
}
