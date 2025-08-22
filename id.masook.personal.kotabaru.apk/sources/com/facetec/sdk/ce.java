package com.facetec.sdk;

import K.e;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback;
import com.facetec.sdk.aq;
import com.facetec.sdk.fa;
import com.facetec.sdk.fu;
import com.facetec.sdk.gd;
import com.facetec.sdk.ox;
import com.facetec.sdk.qj;
import org.json.JSONException;
import org.json.JSONObject;

public final class ce extends aq {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: z  reason: collision with root package name */
    private static char[] f10422z = {25507, 25500, 25446, 25446, 25474, 25476, 25501, 25442, 25441, 25473, 25531, 25501, 25453, 25454, 25447, 25440, 25554, 25487, 25484, 25483, 25485, 25494, 25487, 25483, 25488};

    /* renamed from: A  reason: collision with root package name */
    private boolean f10423A = false;

    /* renamed from: B  reason: collision with root package name */
    private float f10424B = di.a();

    /* renamed from: C  reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f10425C = new ViewTreeObserver.OnGlobalLayoutListener() {
        public final void onGlobalLayout() {
            Activity activity;
            boolean z9;
            float f9;
            ViewTreeObserver viewTreeObserver = ce.this.f10430d.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (activity = ce.this.getActivity()) != null) {
                Rect rect = new Rect();
                ce.this.f10430d.getHitRect(rect);
                boolean localVisibleRect = ce.this.f10428b.getLocalVisibleRect(rect);
                if (ce.this.f10430d.getHeight() < ce.this.f10427a.getHeight()) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9 && (!localVisibleRect || ce.this.f10438m)) {
                    ce ceVar = ce.this;
                    if (ceVar.f10437l) {
                        if (!ceVar.f10438m) {
                            ceVar.f10428b.setEnabled(false);
                        }
                        viewTreeObserver.addOnScrollChangedListener(new V0(this));
                        int round = Math.round(ba.d(40) * ce.this.f10444s);
                        int round2 = Math.round(ba.d(5) * ce.this.f10444s) << 2;
                        ce.this.j.getLayoutParams().width = -2;
                        ce.this.j.getLayoutParams().height = round;
                        ((RelativeLayout.LayoutParams) ce.this.j.getLayoutParams()).setMargins(round2, 0, round2, 0);
                        ce ceVar2 = ce.this;
                        if (ceVar2.f10438m) {
                            ((RelativeLayout.LayoutParams) ceVar2.f10429c.getLayoutParams()).bottomMargin = ce.this.f10428b.getHeight() + (ce.this.f10445t << 1);
                        } else {
                            ((RelativeLayout.LayoutParams) ceVar2.f10429c.getLayoutParams()).bottomMargin = ce.this.f10445t;
                        }
                        if (FaceTecSDK.f9398a.f9360h.showScrollIndicatorImage) {
                            int round3 = Math.round(ba.d(30) * ce.this.f10444s);
                            ce.this.f10435i.getLayoutParams().width = round3;
                            ce.this.f10435i.getLayoutParams().height = round3;
                            ce.this.a(new V(ce.this, di.aN(), 2));
                        } else {
                            ce.this.f10435i.getLayoutParams().width = 0;
                            ce.this.f10435i.getLayoutParams().height = 0;
                            ce.this.f10435i.setVisibility(8);
                        }
                        ce ceVar3 = ce.this;
                        Typeface typeface = FaceTecSDK.f9398a.f9360h.scrollIndicatorFont;
                        dg.c(ceVar3.f10432f, R.string.FaceTec_idscan_ocr_confirmation_scroll_message);
                        ce.this.f10432f.setTextSize(ceVar3.f10444s * 16.0f);
                        ce ceVar4 = ce.this;
                        ceVar4.f10432f.setTextColor(ceVar4.f10439n);
                        ce.this.f10432f.setTypeface(typeface);
                        ((LinearLayout.LayoutParams) ce.this.f10432f.getLayoutParams()).setMarginEnd(ce.this.f10445t / 2);
                        float w7 = (float) di.w();
                        if (w7 == -1.0f) {
                            f9 = ((float) round) / 2.0f;
                        } else {
                            f9 = (float) Math.round(ba.d(Math.round(w7)) * ce.this.f10440o);
                        }
                        ce.this.f10434h = e.e(activity, R.drawable.facetec_scroll_down_indicator);
                        if (ce.this.f10434h != null) {
                            ((GradientDrawable) ce.this.f10434h).setStroke(Math.round(ba.d(((Integer) di.c(gd.AnonymousClass9.d(), -1823672063, gd.AnonymousClass9.d(), 1823672088, new Object[0], qn.c(), gd.AnonymousClass9.d())).intValue()) * ce.this.f10440o), dm.e(activity, di.aB()));
                            ((GradientDrawable) ce.this.f10434h).setCornerRadius(f9);
                            ce ceVar5 = ce.this;
                            ((GradientDrawable) ceVar5.f10434h).setColor(ceVar5.f10433g);
                            ce ceVar6 = ce.this;
                            ceVar6.f10429c.setBackground(ceVar6.f10434h);
                        }
                        ce.this.f10429c.setElevation(ba.d(FaceTecSDK.f9398a.f9360h.scrollIndicatorElevation));
                        ce.this.f10429c.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                        ce.this.f10429c.setClipToOutline(false);
                        ce.this.f10429c.requestLayout();
                        ce.this.f10429c.setOnClickListener(new C0482i0(this, 1));
                        ce.this.f10429c.setOnTouchListener(new W(this, 2));
                        ce.this.f10429c.setVisibility(0);
                        viewTreeObserver.removeOnGlobalLayoutListener(this);
                    }
                }
                if (!z9) {
                    ce ceVar7 = ce.this;
                    if (!ceVar7.f10438m) {
                        ((LinearLayout.LayoutParams) ce.this.f10428b.getLayoutParams()).topMargin += Math.max(0, ceVar7.f10430d.getHeight() - ce.this.f10427a.getHeight());
                        ce.this.f10428b.requestLayout();
                    }
                }
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b() {
            ce.this.f10429c.setEnabled(false);
            ce.this.f10428b.setEnabled(true);
            ce.a(ce.this);
            ce.this.f10430d.fullScroll(130);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c() {
            int scrollY = ce.this.f10430d.getScrollY();
            int height = ce.this.f10430d.getHeight() + scrollY;
            int bottom = ce.this.f10427a.getBottom();
            if (!ce.this.f10428b.isEnabled() && bottom <= height) {
                ce.this.f10428b.e(true, true);
            }
            ce ceVar = ce.this;
            if (ceVar.f10436k && scrollY > 0) {
                ce.a(ceVar);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(View view) {
            ce.this.f10430d.post(new C(this, 4));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ boolean c(View view, MotionEvent motionEvent) {
            if (!ce.this.f10429c.isEnabled()) {
                return true;
            }
            if (motionEvent.getAction() == 0) {
                ce.c(ce.this, true);
            } else if (motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > ((float) ce.this.f10429c.getWidth()) || motionEvent.getY() < 0.0f || motionEvent.getY() > ((float) ce.this.f10429c.getHeight())) {
                ce.c(ce.this, false);
            } else if (motionEvent.getAction() == 1) {
                ce.this.f10429c.performClick();
            }
            return true;
        }
    };

    /* renamed from: D  reason: collision with root package name */
    private EditText f10426D;

    /* renamed from: a  reason: collision with root package name */
    LinearLayout f10427a;

    /* renamed from: b  reason: collision with root package name */
    C0467b f10428b;

    /* renamed from: c  reason: collision with root package name */
    RelativeLayout f10429c;

    /* renamed from: d  reason: collision with root package name */
    ScrollView f10430d;

    /* renamed from: e  reason: collision with root package name */
    JSONObject f10431e;

    /* renamed from: f  reason: collision with root package name */
    TextView f10432f;

    /* renamed from: g  reason: collision with root package name */
    int f10433g;

    /* renamed from: h  reason: collision with root package name */
    Drawable f10434h;

    /* renamed from: i  reason: collision with root package name */
    ImageView f10435i;
    LinearLayout j;

    /* renamed from: k  reason: collision with root package name */
    boolean f10436k = false;

    /* renamed from: l  reason: collision with root package name */
    boolean f10437l = true;

    /* renamed from: m  reason: collision with root package name */
    boolean f10438m = true;

    /* renamed from: n  reason: collision with root package name */
    int f10439n;

    /* renamed from: o  reason: collision with root package name */
    final float f10440o;

    /* renamed from: p  reason: collision with root package name */
    private View f10441p;

    /* renamed from: q  reason: collision with root package name */
    private LinearLayout f10442q;

    /* renamed from: r  reason: collision with root package name */
    private View f10443r;

    /* renamed from: s  reason: collision with root package name */
    final float f10444s;

    /* renamed from: t  reason: collision with root package name */
    final int f10445t;

    /* renamed from: u  reason: collision with root package name */
    private RelativeLayout f10446u;

    /* renamed from: v  reason: collision with root package name */
    private View f10447v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f10448w = false;
    private boolean x = true;

    /* renamed from: y  reason: collision with root package name */
    private TextView f10449y;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r6, byte r7, int r8) {
        /*
            byte[] r0 = $$a
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r6 = r6 * 5
            int r6 = r6 + 114
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L_0x0017
            r3 = r0
            r4 = 0
            r0 = r7
            goto L_0x002f
        L_0x0017:
            r3 = 0
        L_0x0018:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L_0x0027
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0027:
            byte r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r0
            r0 = r5
        L_0x002f:
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r0
            r0 = r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ce.$$c(short, byte, int):java.lang.String");
    }

    static {
        init$0();
    }

    public ce() {
        float e9 = di.e();
        this.f10440o = e9;
        this.f10444s = this.f10424B * e9;
        int j5 = pl.j();
        int d9 = gd.AnonymousClass9.d();
        this.f10445t = ((Integer) di.c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d9)).intValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v13, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void E(boolean r27, java.lang.String r28, int[] r29, java.lang.Object[] r30) {
        /*
            r0 = r28
            r1 = 2
            r2 = 0
            r3 = 1
            java.lang.String r4 = ""
            if (r0 == 0) goto L_0x000f
            java.lang.String r5 = "ISO-8859-1"
            byte[] r0 = r0.getBytes(r5)
        L_0x000f:
            byte[] r0 = (byte[]) r0
            com.facetec.sdk.hd r5 = new com.facetec.sdk.hd
            r5.<init>()
            r6 = r29[r2]
            r7 = r29[r3]
            r8 = r29[r1]
            r9 = 3
            r9 = r29[r9]
            char[] r10 = f10422z
            r11 = 0
            if (r10 == 0) goto L_0x0095
            int r14 = r10.length
            char[] r15 = new char[r14]
            r1 = 0
        L_0x0029:
            if (r1 >= r14) goto L_0x0093
            char r16 = r10[r1]
            java.lang.Integer r16 = java.lang.Integer.valueOf(r16)     // Catch:{ all -> 0x0074 }
            java.lang.Object[] r13 = new java.lang.Object[r3]     // Catch:{ all -> 0x0074 }
            r13[r2] = r16     // Catch:{ all -> 0x0074 }
            r16 = 127723732(0x79ce8d4, float:2.3609115E-34)
            java.lang.Object r16 = com.facetec.sdk.jf.c((int) r16)     // Catch:{ all -> 0x0074 }
            if (r16 != 0) goto L_0x0077
            long r16 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0074 }
            int r18 = (r16 > r11 ? 1 : (r16 == r11 ? 0 : -1))
            int r19 = 32 - r18
            int r11 = android.graphics.Color.argb(r2, r2, r2, r2)     // Catch:{ all -> 0x0074 }
            int r11 = r11 + 16304
            char r11 = (char) r11     // Catch:{ all -> 0x0074 }
            int r12 = android.view.View.combineMeasuredStates(r2, r2)     // Catch:{ all -> 0x0074 }
            int r12 = r12 + 1100
            byte r3 = (byte) r2     // Catch:{ all -> 0x0074 }
            byte r2 = (byte) r3     // Catch:{ all -> 0x0074 }
            r26 = r10
            byte r10 = (byte) r2     // Catch:{ all -> 0x0074 }
            java.lang.String r24 = $$c(r3, r2, r10)     // Catch:{ all -> 0x0074 }
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x0074 }
            java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0074 }
            r10 = 0
            r3[r10] = r2     // Catch:{ all -> 0x0074 }
            r22 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
            r23 = 0
            r20 = r11
            r21 = r12
            r25 = r3
            java.lang.Object r16 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0074 }
            goto L_0x0079
        L_0x0074:
            r0 = move-exception
            goto L_0x01c0
        L_0x0077:
            r26 = r10
        L_0x0079:
            r2 = r16
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0074 }
            r3 = 0
            java.lang.Object r2 = r2.invoke(r3, r13)     // Catch:{ all -> 0x0074 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0074 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0074 }
            r15[r1] = r2
            r2 = 1
            int r1 = r1 + r2
            r10 = r26
            r2 = 0
            r3 = 1
            r11 = 0
            goto L_0x0029
        L_0x0093:
            r10 = r15
            goto L_0x0097
        L_0x0095:
            r26 = r10
        L_0x0097:
            char[] r1 = new char[r7]
            r2 = 0
            java.lang.System.arraycopy(r10, r6, r1, r2, r7)
            if (r0 == 0) goto L_0x01c9
            char[] r3 = new char[r7]
            r5.f11799a = r2
            r2 = 0
        L_0x00a4:
            int r6 = r5.f11799a
            if (r6 >= r7) goto L_0x01c8
            byte r10 = r0[r6]
            r11 = 48
            r12 = 1
            if (r10 != r12) goto L_0x0107
            char r10 = r1[r6]
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0074 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0074 }
            r14[r12] = r2     // Catch:{ all -> 0x0074 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0074 }
            r10 = 0
            r14[r10] = r2     // Catch:{ all -> 0x0074 }
            r2 = 1156791717(0x44f33da5, float:1945.9264)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0074 }
            if (r2 != 0) goto L_0x00f7
            int r2 = android.view.View.resolveSizeAndState(r10, r10, r10)     // Catch:{ all -> 0x0074 }
            int r19 = r2 + 24
            int r2 = android.graphics.Color.red(r10)     // Catch:{ all -> 0x0074 }
            char r2 = (char) r2     // Catch:{ all -> 0x0074 }
            int r10 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0074 }
            int r10 = r10 >> 16
            int r21 = r10 + 48
            java.lang.String r24 = "s"
            r10 = 2
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0074 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0074 }
            r12 = 0
            r11[r12] = r10     // Catch:{ all -> 0x0074 }
            r12 = 1
            r11[r12] = r10     // Catch:{ all -> 0x0074 }
            r22 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
            r23 = 0
            r20 = r2
            r25 = r11
            java.lang.Object r2 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0074 }
        L_0x00f7:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0074 }
            r10 = 0
            java.lang.Object r2 = r2.invoke(r10, r14)     // Catch:{ all -> 0x0074 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0074 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0074 }
            r3[r6] = r2
            goto L_0x015f
        L_0x0107:
            char r10 = r1[r6]
            r12 = 2
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0074 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0074 }
            r12 = 1
            r13[r12] = r2     // Catch:{ all -> 0x0074 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)     // Catch:{ all -> 0x0074 }
            r10 = 0
            r13[r10] = r2     // Catch:{ all -> 0x0074 }
            r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0074 }
            if (r2 != 0) goto L_0x0150
            int r2 = android.text.TextUtils.lastIndexOf(r4, r11, r10)     // Catch:{ all -> 0x0074 }
            int r19 = 23 - r2
            int r2 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0074 }
            int r2 = r2 >> 16
            char r2 = (char) r2     // Catch:{ all -> 0x0074 }
            int r10 = android.text.TextUtils.indexOf(r4, r4)     // Catch:{ all -> 0x0074 }
            int r21 = 48 - r10
            java.lang.String r24 = "q"
            r10 = 2
            java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0074 }
            java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0074 }
            r12 = 0
            r11[r12] = r10     // Catch:{ all -> 0x0074 }
            r12 = 1
            r11[r12] = r10     // Catch:{ all -> 0x0074 }
            r22 = 196969229(0xbbd830d, float:7.2997335E-32)
            r23 = 0
            r20 = r2
            r25 = r11
            java.lang.Object r2 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0074 }
        L_0x0150:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0074 }
            r10 = 0
            java.lang.Object r2 = r2.invoke(r10, r13)     // Catch:{ all -> 0x0074 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0074 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0074 }
            r3[r6] = r2
        L_0x015f:
            int r2 = r5.f11799a
            char r2 = r3[r2]
            r6 = 2
            java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ all -> 0x0074 }
            r6 = 1
            r10[r6] = r5     // Catch:{ all -> 0x0074 }
            r6 = 0
            r10[r6] = r5     // Catch:{ all -> 0x0074 }
            r6 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0074 }
            if (r6 != 0) goto L_0x01b8
            float r6 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0074 }
            r11 = 0
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            int r19 = 24 - r6
            long r12 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0074 }
            r14 = 0
            int r6 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            r12 = 1
            int r6 = 1 - r6
            char r6 = (char) r6     // Catch:{ all -> 0x0074 }
            r13 = 0
            float r16 = android.util.TypedValue.complexToFloat(r13)     // Catch:{ all -> 0x0074 }
            int r11 = (r16 > r11 ? 1 : (r16 == r11 ? 0 : -1))
            int r11 = 617 - r11
            int r13 = $$b     // Catch:{ all -> 0x0074 }
            r13 = r13 & r12
            byte r13 = (byte) r13     // Catch:{ all -> 0x0074 }
            int r14 = r13 + -1
            byte r14 = (byte) r14     // Catch:{ all -> 0x0074 }
            byte r15 = (byte) r14     // Catch:{ all -> 0x0074 }
            java.lang.String r24 = $$c(r13, r14, r15)     // Catch:{ all -> 0x0074 }
            r13 = 2
            java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x0074 }
            java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
            r15 = 0
            r14[r15] = r13     // Catch:{ all -> 0x0074 }
            r14[r12] = r13     // Catch:{ all -> 0x0074 }
            r22 = 1187926963(0x46ce53b3, float:26409.85)
            r23 = 0
            r20 = r6
            r21 = r11
            r25 = r14
            java.lang.Object r6 = com.facetec.sdk.jf.c(r19, r20, r21, r22, r23, r24, r25)     // Catch:{ all -> 0x0074 }
        L_0x01b8:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0074 }
            r11 = 0
            r6.invoke(r11, r10)     // Catch:{ all -> 0x0074 }
            goto L_0x00a4
        L_0x01c0:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x01c7
            throw r1
        L_0x01c7:
            throw r0
        L_0x01c8:
            r1 = r3
        L_0x01c9:
            if (r9 <= 0) goto L_0x01da
            char[] r0 = new char[r7]
            r2 = 0
            java.lang.System.arraycopy(r1, r2, r0, r2, r7)
            int r3 = r7 - r9
            java.lang.System.arraycopy(r0, r2, r1, r3, r9)
            java.lang.System.arraycopy(r0, r9, r1, r2, r3)
            goto L_0x01db
        L_0x01da:
            r2 = 0
        L_0x01db:
            if (r27 == 0) goto L_0x01f0
            char[] r0 = new char[r7]
        L_0x01df:
            r5.f11799a = r2
            int r2 = r5.f11799a
            if (r2 >= r7) goto L_0x01ef
            int r3 = r7 - r2
            r4 = 1
            int r3 = r3 - r4
            char r3 = r1[r3]
            r0[r2] = r3
            int r2 = r2 + r4
            goto L_0x01df
        L_0x01ef:
            r1 = r0
        L_0x01f0:
            if (r8 <= 0) goto L_0x0205
            r0 = 0
        L_0x01f3:
            r5.f11799a = r0
            int r0 = r5.f11799a
            if (r0 >= r7) goto L_0x0205
            char r2 = r1[r0]
            r3 = 2
            r4 = r29[r3]
            int r2 = r2 - r4
            char r2 = (char) r2
            r1[r0] = r2
            r2 = 1
            int r0 = r0 + r2
            goto L_0x01f3
        L_0x0205:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r1 = 0
            r30[r1] = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ce.E(boolean, java.lang.String, int[], java.lang.Object[]):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(aq.c cVar) {
        this.f10446u.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).start();
        this.f10428b.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).start();
        this.f10430d.animate().alpha(0.0f).setDuration(500).setStartDelay(0).setListener((Animator.AnimatorListener) null).withEndAction(cVar).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean c(View view, MotionEvent motionEvent) {
        EditText editText;
        if (motionEvent.getAction() == 0 && (editText = this.f10426D) != null && editText.isFocused()) {
            Rect rect = new Rect();
            this.f10426D.getGlobalVisibleRect(rect);
            if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                this.f10426D.clearFocus();
                d(view);
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f10432f.animate().alpha(0.0f).setStartDelay(2000).setDuration(300).setListener((Animator.AnimatorListener) null).withEndAction(new S0(this, 5)).start();
    }

    public static ce e(JSONObject jSONObject) {
        ce ceVar = new ce();
        Bundle bundle = new Bundle();
        bundle.putString("ocrDataJSONString", jSONObject.toString());
        ceVar.setArguments(bundle);
        return ceVar;
    }

    public static void init$0() {
        $$a = new byte[]{103, -24, 58, -98};
        $$b = 167;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.facetec_ocr_confirmation_fragment, viewGroup, false);
        this.f10443r = inflate;
        return inflate;
    }

    public final void onDestroy() {
        super.onDestroy();
        ScrollView scrollView = this.f10430d;
        if (scrollView != null) {
            scrollView.getViewTreeObserver().removeOnGlobalLayoutListener(this.f10425C);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        boolean z9;
        int i6;
        String string;
        super.onViewCreated(view, bundle);
        Activity activity = getActivity();
        try {
            if (!(getArguments() == null || (string = getArguments().getString("ocrDataJSONString")) == null)) {
                this.f10431e = new JSONObject(string);
            }
        } catch (JSONException e9) {
            e9.printStackTrace();
        }
        this.f10441p = view.findViewById(R.id.backgroundView);
        this.f10428b = (C0467b) view.findViewById(R.id.confirmButton);
        this.f10430d = (ScrollView) view.findViewById(R.id.mainContentScrollView);
        this.f10427a = (LinearLayout) view.findViewById(R.id.scrollableContentLayout);
        this.f10442q = (LinearLayout) view.findViewById(R.id.dynamicContentLayout);
        this.f10449y = (TextView) view.findViewById(R.id.mainHeaderTextView);
        this.f10447v = view.findViewById(R.id.mainHeaderDividerLineView);
        this.f10429c = (RelativeLayout) view.findViewById(R.id.scrollDownIndicatorLayout);
        this.j = (LinearLayout) view.findViewById(R.id.scrollDownIndicatorContentLayout);
        this.f10432f = (TextView) view.findViewById(R.id.scrollDownIndicatorTextView);
        this.f10435i = (ImageView) view.findViewById(R.id.scrollDownIndicatorImageView);
        this.f10446u = (RelativeLayout) view.findViewById(R.id.outsetActionButtonLayout);
        FaceTecOCRConfirmationCustomization faceTecOCRConfirmationCustomization = FaceTecSDK.f9398a.f9360h;
        this.f10438m = faceTecOCRConfirmationCustomization.enableFixedConfirmButton;
        this.x = faceTecOCRConfirmationCustomization.enableScrollIndicatorTextAnimation;
        this.f10437l = faceTecOCRConfirmationCustomization.enableScrollIndicator;
        if (faceTecOCRConfirmationCustomization.customScrollIndicatorAnimation == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f10448w = z9;
        this.f10439n = dm.e(getActivity(), di.aF());
        Activity activity2 = getActivity();
        int c9 = qn.c();
        int d9 = ox.e.d();
        this.f10433g = dm.e(activity2, ((Integer) di.c(fu.e.c(), -2133187066, c9, 2133187088, new Object[0], qj.a.e(), d9)).intValue());
        int round = Math.round(this.f10444s * 20.0f);
        Typeface typeface = FaceTecSDK.f9398a.f9360h.mainHeaderFont;
        int d10 = hl.d();
        int a3 = ga.a();
        int e10 = dm.e(activity, ((Integer) di.c(rg.a(), -1711397322, d10, 1711397337, new Object[0], qn.c(), a3)).intValue());
        int c10 = fu.e.c();
        int e11 = fa.AnonymousClass11.e();
        int round2 = Math.round(ba.d(((Integer) di.c(eh.f(), 1066413070, c10, -1066413060, new Object[0], fa.AnonymousClass11.e(), e11)).intValue()));
        if (round2 == 0) {
            i6 = 0;
        } else {
            i6 = 1;
        }
        int max = Math.max(i6, Math.round(((float) round2) * this.f10440o));
        int e12 = dm.e(activity, di.av());
        dg.c(this.f10449y, R.string.FaceTec_idscan_ocr_confirmation_main_header);
        this.f10449y.setTextColor(e10);
        this.f10449y.setTypeface(typeface);
        this.f10449y.setTextSize((float) round);
        ((LinearLayout.LayoutParams) this.f10449y.getLayoutParams()).setMargins(0, 0, 0, this.f10445t);
        this.f10447v.getLayoutParams().height = max;
        int i9 = this.f10445t;
        ((LinearLayout.LayoutParams) this.f10447v.getLayoutParams()).setMargins(i9, 0, i9, 0);
        this.f10447v.setBackgroundColor(e12);
        int round3 = Math.round(ba.d(50) * this.f10444s);
        this.f10428b.getLayoutParams().height = round3;
        if (this.f10438m) {
            this.f10427a.removeView(this.f10428b);
            this.f10446u.addView(this.f10428b);
            this.f10446u.setVisibility(0);
            int i10 = this.f10445t;
            ((RelativeLayout.LayoutParams) this.f10428b.getLayoutParams()).setMargins(i10, 0, i10, i10);
        } else {
            int i11 = this.f10445t;
            ((LinearLayout.LayoutParams) this.f10428b.getLayoutParams()).setMargins(i11, i11 << 1, i11, 0);
        }
        dg.c(this.f10428b, R.string.FaceTec_action_confirm);
        this.f10428b.setEnabled(true);
        this.f10428b.b();
        this.f10428b.b((Runnable) new aq.c(new S0(this, 0)));
        if (this.f10438m) {
            int i12 = this.f10445t;
            ((RelativeLayout.LayoutParams) this.f10430d.getLayoutParams()).setMargins(0, i12, 0, (i12 << 1) + round3);
        } else {
            int i13 = this.f10445t;
            ((RelativeLayout.LayoutParams) this.f10430d.getLayoutParams()).setMargins(0, i13, 0, i13);
        }
        Object[] objArr = {this.f10441p};
        di.c(hk.d(), -1108524839, rg.a(), 1108524865, objArr, fa.AnonymousClass11.e(), eh.f());
        this.f10441p.getBackground().setAlpha(di.aW());
        Drawable e13 = e.e(activity, R.drawable.facetec_scrollbar_vertical_track);
        Drawable e14 = e.e(activity, R.drawable.facetec_scrollbar_vertical_thumb);
        int a7 = dm.a(e10, 128);
        int round4 = Math.round(ba.d(10) * this.f10444s);
        int round5 = Math.round(ba.d(5) * this.f10444s);
        if (e13 != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) e13;
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius((float) round5);
        }
        if (e14 != null) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) e14;
            gradientDrawable2.setColor(a7);
            gradientDrawable2.setCornerRadius((float) round5);
        }
        this.f10427a.setScrollBarSize(round4);
        if (Build.VERSION.SDK_INT >= 29) {
            this.f10427a.setVerticalScrollbarTrackDrawable(e13);
            this.f10427a.setVerticalScrollbarThumbDrawable(e14);
        }
        this.f10427a.setOnTouchListener(new W(this, 6));
        a(new G(this, getActivity(), this.f10431e, 9));
        a(new S0(this, 1));
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v12, resolved type: java.lang.Object[]} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0492 A[LOOP:2: B:85:0x048c->B:87:0x0492, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x04c0 A[LOOP:3: B:89:0x04ba->B:91:0x04c0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x04db  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void b(android.content.Context r44, org.json.JSONObject r45) {
        /*
            r43 = this;
            r9 = r43
            r0 = r44
            java.lang.String r14 = "uiFieldDescriptionText"
            java.lang.String r15 = "fieldFriendlyName"
            java.lang.String r8 = "groupFriendlyName"
            r1 = 30
            float r1 = com.facetec.sdk.ba.d((int) r1)
            float r2 = r9.f10444s
            float r1 = r1 * r2
            int r7 = java.lang.Math.round(r1)
            r1 = 100
            float r1 = com.facetec.sdk.ba.d((int) r1)
            float r2 = r9.f10444s
            float r1 = r1 * r2
            int r6 = java.lang.Math.round(r1)
            r1 = 1098907648(0x41800000, float:16.0)
            float r2 = r9.f10444s
            float r2 = r2 * r1
            int r5 = java.lang.Math.round(r2)
            r1 = 1094713344(0x41400000, float:12.0)
            float r2 = r9.f10444s
            float r2 = r2 * r1
            int r4 = java.lang.Math.round(r2)
            com.facetec.sdk.FaceTecCustomization r1 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecOCRConfirmationCustomization r1 = r1.f9360h
            android.graphics.Typeface r3 = r1.sectionHeaderFont
            r2 = 0
            java.lang.Integer r16 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            int r19 = com.facetec.sdk.hq.c()
            int r23 = com.facetec.sdk.eh.f()
            int r17 = com.facetec.sdk.fa.AnonymousClass11.e()
            int r22 = com.facetec.sdk.pl.j()
            r18 = 669514337(0x27e7fa61, float:6.438684E-15)
            r20 = -669514304(0xffffffffd81805c0, float:-6.6860185E14)
            r21 = r1
            java.lang.Object r1 = com.facetec.sdk.di.c(r17, r18, r19, r20, r21, r22, r23)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = com.facetec.sdk.dm.e(r0, r1)
            com.facetec.sdk.FaceTecCustomization r10 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecOCRConfirmationCustomization r10 = r10.f9360h
            android.graphics.Typeface r10 = r10.fieldLabelFont
            int r11 = com.facetec.sdk.di.au()
            int r11 = com.facetec.sdk.dm.e(r0, r11)
            com.facetec.sdk.FaceTecCustomization r12 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecOCRConfirmationCustomization r12 = r12.f9360h
            android.graphics.Typeface r12 = r12.inputFieldFont
            int r13 = com.facetec.sdk.di.aw()
            int r13 = com.facetec.sdk.dm.e(r0, r13)
            int r2 = com.facetec.sdk.di.d((android.content.Context) r44)
            int r2 = com.facetec.sdk.dm.e(r0, r2)
            int r22 = com.facetec.sdk.di.t()
            float r22 = com.facetec.sdk.ba.d((int) r22)
            r23 = r12
            int r12 = java.lang.Math.round(r22)
            r22 = r2
            if (r12 != 0) goto L_0x00a5
            r2 = 0
            goto L_0x00a6
        L_0x00a5:
            r2 = 1
        L_0x00a6:
            float r12 = (float) r12
            r25 = r13
            float r13 = r9.f10440o
            float r12 = r12 * r13
            int r12 = java.lang.Math.round(r12)
            int r2 = java.lang.Math.max(r2, r12)
            int r12 = com.facetec.sdk.di.J()
            float r12 = com.facetec.sdk.ba.d((int) r12)
            int r12 = java.lang.Math.round(r12)
            if (r12 != 0) goto L_0x00c5
            r13 = 0
            goto L_0x00c6
        L_0x00c5:
            r13 = 1
        L_0x00c6:
            float r12 = (float) r12
            r26 = r7
            float r7 = r9.f10440o
            float r12 = r12 * r7
            int r7 = java.lang.Math.round(r12)
            int r7 = java.lang.Math.max(r13, r7)
            int r12 = com.facetec.sdk.di.aA()
            int r12 = com.facetec.sdk.dm.e(r0, r12)
            int r13 = com.facetec.sdk.di.ax()
            int r13 = com.facetec.sdk.dm.e(r0, r13)
            r27 = r10
            int r10 = com.facetec.sdk.R.drawable.facetec_ocr_input_background
            android.graphics.drawable.Drawable r10 = K.e.e(r0, r10)
            android.graphics.drawable.LayerDrawable r10 = (android.graphics.drawable.LayerDrawable) r10
            r34 = r11
            if (r10 == 0) goto L_0x0121
            int r11 = com.facetec.sdk.R.id.gradientDrawable
            android.graphics.drawable.Drawable r11 = r10.findDrawableByLayerId(r11)
            android.graphics.drawable.GradientDrawable r11 = (android.graphics.drawable.GradientDrawable) r11
            r11.setStroke(r2, r12)
            float r7 = (float) r7
            r11.setCornerRadius(r7)
            r11.setColor(r13)
            com.facetec.sdk.FaceTecCustomization r7 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecOCRConfirmationCustomization r7 = r7.f9360h
            boolean r7 = r7.showInputFieldBottomBorderOnly
            if (r7 == 0) goto L_0x0121
            int r2 = -r2
            r33 = 0
            r29 = 0
            r28 = r10
            r30 = r2
            r31 = r2
            r32 = r2
            r28.setLayerInset(r29, r30, r31, r32, r33)
            r2 = 0
            r11.setCornerRadius(r2)
        L_0x0121:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.String r2 = "groups"
            r7 = r45
            org.json.JSONArray r12 = r7.optJSONArray(r2)     // Catch:{ JSONException -> 0x0417 }
            if (r12 != 0) goto L_0x0131
            return
        L_0x0131:
            r13 = 0
        L_0x0132:
            int r2 = r12.length()     // Catch:{ JSONException -> 0x0417 }
            if (r13 >= r2) goto L_0x0469
            org.json.JSONObject r2 = r12.optJSONObject(r13)     // Catch:{ JSONException -> 0x0417 }
            if (r2 != 0) goto L_0x013f
            return
        L_0x013f:
            java.lang.String r7 = "fields"
            org.json.JSONArray r7 = r2.optJSONArray(r7)     // Catch:{ JSONException -> 0x0417 }
            if (r7 != 0) goto L_0x0148
            return
        L_0x0148:
            int r28 = r7.length()     // Catch:{ JSONException -> 0x0417 }
            if (r28 <= 0) goto L_0x041d
            r45 = r12
            java.lang.String r12 = "groupKey"
            java.lang.String r12 = r2.optString(r12)     // Catch:{ JSONException -> 0x0417 }
            java.lang.String r2 = r2.optString(r8)     // Catch:{ JSONException -> 0x0417 }
            r28 = r13
            r13 = 0
            java.lang.String r2 = r9.a(r12, r13, r8, r2)     // Catch:{ JSONException -> 0x0417 }
            com.facetec.sdk.ax r13 = new com.facetec.sdk.ax     // Catch:{ JSONException -> 0x0417 }
            r13.<init>(r0)     // Catch:{ JSONException -> 0x0417 }
            r30 = r8
            android.widget.LinearLayout$LayoutParams r8 = new android.widget.LinearLayout$LayoutParams     // Catch:{ JSONException -> 0x0417 }
            r31 = r10
            r10 = -2
            r8.<init>(r10, r10)     // Catch:{ JSONException -> 0x0417 }
            int r10 = r9.f10445t     // Catch:{ JSONException -> 0x0417 }
            r33 = r11
            float r11 = (float) r10
            r35 = 1073741824(0x40000000, float:2.0)
            float r11 = r11 / r35
            int r11 = java.lang.Math.round(r11)     // Catch:{ JSONException -> 0x01c4 }
            r8.setMargins(r10, r10, r10, r11)     // Catch:{ JSONException -> 0x01c4 }
            r10 = 17
            r8.gravity = r10     // Catch:{ JSONException -> 0x01c4 }
            r13.setLayoutParams(r8)     // Catch:{ JSONException -> 0x01c4 }
            float r8 = (float) r5     // Catch:{ JSONException -> 0x01c4 }
            r13.setTextSize(r8)     // Catch:{ JSONException -> 0x01c4 }
            r13.setText(r2)     // Catch:{ JSONException -> 0x01c4 }
            r13.setTextColor(r1)     // Catch:{ JSONException -> 0x01c4 }
            r13.setTypeface(r3)     // Catch:{ JSONException -> 0x01c4 }
            android.widget.LinearLayout r2 = r9.f10442q     // Catch:{ JSONException -> 0x01c4 }
            r2.addView(r13)     // Catch:{ JSONException -> 0x01c4 }
            r10 = 0
            r11 = 0
        L_0x019b:
            int r2 = r7.length()     // Catch:{ JSONException -> 0x01c4 }
            if (r10 >= r2) goto L_0x03eb
            org.json.JSONObject r2 = r7.getJSONObject(r10)     // Catch:{ JSONException -> 0x01c4 }
            java.lang.String r8 = "fieldKey"
            java.lang.String r8 = r2.optString(r8)     // Catch:{ JSONException -> 0x01c4 }
            r35 = r1
            java.lang.String r1 = r2.optString(r15)     // Catch:{ JSONException -> 0x01c4 }
            java.lang.String r1 = r9.a(r12, r8, r15, r1)     // Catch:{ JSONException -> 0x01c4 }
            r36 = r3
            java.lang.String r3 = r2.optString(r14)     // Catch:{ JSONException -> 0x01c4 }
            java.lang.String r3 = r9.a(r12, r8, r14, r3)     // Catch:{ JSONException -> 0x01c4 }
            if (r3 != 0) goto L_0x01cf
            java.lang.String r3 = ""
            goto L_0x01cf
        L_0x01c4:
            r0 = move-exception
            r26 = r4
            r12 = r33
        L_0x01c9:
            r23 = 0
            r27 = 1
            goto L_0x0471
        L_0x01cf:
            java.lang.String r8 = "scannedValue"
            java.lang.String r8 = r2.optString(r8)     // Catch:{ JSONException -> 0x01c4 }
            android.content.res.Resources r37 = r43.getResources()     // Catch:{ JSONException -> 0x01c4 }
            r38 = r5
            android.content.res.Configuration r5 = r37.getConfiguration()     // Catch:{ JSONException -> 0x01c4 }
            java.util.Locale r5 = r5.locale     // Catch:{ JSONException -> 0x01c4 }
            java.lang.String r5 = r8.toUpperCase(r5)     // Catch:{ JSONException -> 0x01c4 }
            java.lang.String r8 = "uiEditable"
            boolean r2 = r2.optBoolean(r8)     // Catch:{ JSONException -> 0x01c4 }
            if (r2 == 0) goto L_0x039d
            android.widget.LinearLayout r8 = new android.widget.LinearLayout     // Catch:{ JSONException -> 0x01c4 }
            r8.<init>(r0)     // Catch:{ JSONException -> 0x01c4 }
            r2 = 0
            r8.setOrientation(r2)     // Catch:{ JSONException -> 0x01c4 }
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams     // Catch:{ JSONException -> 0x01c4 }
            r37 = r7
            r7 = -1
            r39 = r12
            r12 = -2
            r2.<init>(r7, r12)     // Catch:{ JSONException -> 0x01c4 }
            int r12 = r9.f10445t     // Catch:{ JSONException -> 0x01c4 }
            r20 = 4
            int r7 = r12 / 4
            r41 = r14
            int r14 = r12 / 4
            r2.setMargins(r12, r7, r12, r14)     // Catch:{ JSONException -> 0x01c4 }
            r8.setLayoutParams(r2)     // Catch:{ JSONException -> 0x01c4 }
            com.facetec.sdk.ax r2 = new com.facetec.sdk.ax     // Catch:{ JSONException -> 0x01c4 }
            r2.<init>(r0)     // Catch:{ JSONException -> 0x01c4 }
            android.widget.LinearLayout$LayoutParams r7 = new android.widget.LinearLayout$LayoutParams     // Catch:{ JSONException -> 0x01c4 }
            r12 = -2
            r7.<init>(r6, r12)     // Catch:{ JSONException -> 0x01c4 }
            r14 = 0
            r7.setMargins(r14, r14, r14, r14)     // Catch:{ JSONException -> 0x01c4 }
            int r14 = r9.f10445t     // Catch:{ JSONException -> 0x01c4 }
            r19 = 2
            int r14 = r14 / 2
            r7.setMarginEnd(r14)     // Catch:{ JSONException -> 0x01c4 }
            r2.setLayoutParams(r7)     // Catch:{ JSONException -> 0x01c4 }
            float r7 = (float) r4     // Catch:{ JSONException -> 0x01c4 }
            r2.setTextSize(r7)     // Catch:{ JSONException -> 0x01c4 }
            r2.setText(r1)     // Catch:{ JSONException -> 0x01c4 }
            r14 = r34
            r2.setTextColor(r14)     // Catch:{ JSONException -> 0x01c4 }
            r1 = r27
            r2.setTypeface(r1)     // Catch:{ JSONException -> 0x01c4 }
            r12 = 1
            r2.setMaxLines(r12)     // Catch:{ JSONException -> 0x01c4 }
            r2.setSingleLine(r12)     // Catch:{ JSONException -> 0x01c4 }
            android.text.TextUtils$TruncateAt r12 = android.text.TextUtils.TruncateAt.END     // Catch:{ JSONException -> 0x01c4 }
            r2.setEllipsize(r12)     // Catch:{ JSONException -> 0x01c4 }
            r12 = 5
            r2.setTextDirection(r12)     // Catch:{ JSONException -> 0x01c4 }
            r12 = r33
            r12.add(r2)     // Catch:{ JSONException -> 0x0398 }
            r8.addView(r2)     // Catch:{ JSONException -> 0x0398 }
            android.widget.EditText r2 = new android.widget.EditText     // Catch:{ JSONException -> 0x0398 }
            r2.<init>(r0)     // Catch:{ JSONException -> 0x0398 }
            int r0 = r9.f10445t     // Catch:{ JSONException -> 0x0398 }
            r20 = 4
            int r0 = r0 / 4
            r27 = r1
            r24 = 1
            int r1 = r0 << 1
            r2.setPadding(r0, r1, r0, r1)     // Catch:{ JSONException -> 0x0398 }
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams     // Catch:{ JSONException -> 0x0398 }
            r1 = r26
            r26 = r4
            r4 = -1
            r0.<init>(r4, r1)     // Catch:{ JSONException -> 0x0388 }
            r4 = 0
            r0.setMargins(r4, r4, r4, r4)     // Catch:{ JSONException -> 0x0388 }
            r2.setLayoutParams(r0)     // Catch:{ JSONException -> 0x0388 }
            r0 = r25
            r2.setTextColor(r0)     // Catch:{ JSONException -> 0x0388 }
            r2.setTextSize(r7)     // Catch:{ JSONException -> 0x0388 }
            r4 = r22
            r2.setHintTextColor(r4)     // Catch:{ JSONException -> 0x0388 }
            r2.setText(r5)     // Catch:{ JSONException -> 0x0388 }
            r2.setHint(r3)     // Catch:{ JSONException -> 0x0388 }
            r7 = r23
            r2.setTypeface(r7)     // Catch:{ JSONException -> 0x0388 }
            r5 = r31
            r2.setBackground(r5)     // Catch:{ JSONException -> 0x0388 }
            r3 = 5
            r2.setTextDirection(r3)     // Catch:{ JSONException -> 0x0388 }
            android.text.InputFilter[] r3 = r2.getFilters()     // Catch:{ JSONException -> 0x0388 }
            r25 = r0
            int r0 = r3.length     // Catch:{ JSONException -> 0x0388 }
            r22 = 1
            int r0 = r0 + 1
            android.text.InputFilter[] r0 = new android.text.InputFilter[r0]     // Catch:{ JSONException -> 0x0388 }
            r22 = r1
            int r1 = r3.length     // Catch:{ JSONException -> 0x0388 }
            r23 = r4
            r31 = r5
            r4 = 5
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x038b }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x038b }
            r4 = 4
            r5[r4] = r1     // Catch:{ all -> 0x038b }
            r1 = 3
            r5[r1] = r16     // Catch:{ all -> 0x038b }
            r1 = 2
            r5[r1] = r0     // Catch:{ all -> 0x038b }
            r1 = 1
            r5[r1] = r16     // Catch:{ all -> 0x038b }
            r4 = 0
            r5[r4] = r3     // Catch:{ all -> 0x038b }
            java.lang.String r1 = "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000"
            r21 = r6
            r6 = 25
            r33 = r7
            r7 = 16
            int[] r6 = new int[]{r4, r7, r6, r4}     // Catch:{ all -> 0x038b }
            r40 = r8
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x038b }
            E(r4, r1, r6, r8)     // Catch:{ all -> 0x038b }
            r1 = r8[r4]     // Catch:{ all -> 0x038b }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x038b }
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ all -> 0x038b }
            java.lang.String r6 = "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000"
            r7 = 9
            r8 = 6
            r42 = r14
            r14 = 16
            int[] r7 = new int[]{r14, r7, r4, r8}     // Catch:{ all -> 0x038b }
            r14 = 1
            java.lang.Object[] r8 = new java.lang.Object[r14]     // Catch:{ all -> 0x038b }
            E(r4, r6, r7, r8)     // Catch:{ all -> 0x038b }
            r6 = r8[r4]     // Catch:{ all -> 0x038b }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x038b }
            r14 = 5
            java.lang.Class[] r7 = new java.lang.Class[r14]     // Catch:{ all -> 0x038b }
            java.lang.Class<java.lang.Object> r8 = java.lang.Object.class
            r7[r4] = r8     // Catch:{ all -> 0x038b }
            java.lang.Class r18 = java.lang.Integer.TYPE     // Catch:{ all -> 0x038b }
            r24 = 1
            r7[r24] = r18     // Catch:{ all -> 0x038b }
            r19 = 2
            r7[r19] = r8     // Catch:{ all -> 0x038b }
            r17 = 3
            r7[r17] = r18     // Catch:{ all -> 0x038b }
            r20 = 4
            r7[r20] = r18     // Catch:{ all -> 0x038b }
            java.lang.reflect.Method r1 = r1.getMethod(r6, r7)     // Catch:{ all -> 0x038b }
            r8 = 0
            r1.invoke(r8, r5)     // Catch:{ all -> 0x038b }
            int r1 = r3.length     // Catch:{ JSONException -> 0x0388 }
            android.text.InputFilter$AllCaps r3 = new android.text.InputFilter$AllCaps     // Catch:{ JSONException -> 0x0388 }
            r3.<init>()     // Catch:{ JSONException -> 0x0388 }
            r0[r1] = r3     // Catch:{ JSONException -> 0x0388 }
            r2.setFilters(r0)     // Catch:{ JSONException -> 0x0388 }
            r0 = 4096(0x1000, float:5.74E-42)
            r2.setInputType(r0)     // Catch:{ JSONException -> 0x0388 }
            r0 = 6
            r2.setImeOptions(r0)     // Catch:{ JSONException -> 0x0388 }
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.f9398a     // Catch:{ JSONException -> 0x0388 }
            com.facetec.sdk.FaceTecOCRConfirmationCustomization r0 = r0.f9360h     // Catch:{ JSONException -> 0x0388 }
            android.graphics.Typeface r6 = r0.inputFieldFont     // Catch:{ JSONException -> 0x0388 }
            android.graphics.Typeface r5 = r0.inputFieldPlaceholderFont     // Catch:{ JSONException -> 0x0388 }
            if (r6 == r5) goto L_0x033b
            r3 = 1
            goto L_0x033c
        L_0x033b:
            r3 = 0
        L_0x033c:
            com.facetec.sdk.ce$5 r0 = new com.facetec.sdk.ce$5     // Catch:{ JSONException -> 0x0388 }
            r7 = r22
            r22 = r27
            r18 = r35
            r1 = r0
            r29 = r2
            r24 = r23
            r23 = 0
            r27 = 1
            r2 = r43
            r34 = r36
            r4 = r29
            r35 = r31
            r31 = r38
            r36 = r33
            r33 = r7
            r7 = r28
            r38 = r8
            r14 = r40
            r8 = r10
            r1.<init>(r3, r4, r5, r6, r7, r8)     // Catch:{ JSONException -> 0x0385 }
            r1 = r29
            r1.addTextChangedListener(r0)     // Catch:{ JSONException -> 0x0385 }
            com.facetec.sdk.T0 r0 = new com.facetec.sdk.T0     // Catch:{ JSONException -> 0x0385 }
            r0.<init>(r9, r1)     // Catch:{ JSONException -> 0x0385 }
            r1.setOnFocusChangeListener(r0)     // Catch:{ JSONException -> 0x0385 }
            com.facetec.sdk.U0 r0 = new com.facetec.sdk.U0     // Catch:{ JSONException -> 0x0385 }
            r0.<init>(r9, r1)     // Catch:{ JSONException -> 0x0385 }
            r1.setOnEditorActionListener(r0)     // Catch:{ JSONException -> 0x0385 }
            r14.addView(r1)     // Catch:{ JSONException -> 0x0385 }
            android.widget.LinearLayout r0 = r9.f10442q     // Catch:{ JSONException -> 0x0385 }
            r0.addView(r14)     // Catch:{ JSONException -> 0x0385 }
            int r11 = r11 + 1
            goto L_0x03c7
        L_0x0385:
            r0 = move-exception
            goto L_0x0471
        L_0x0388:
            r0 = move-exception
            goto L_0x01c9
        L_0x038b:
            r0 = move-exception
            r23 = 0
            r27 = 1
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ JSONException -> 0x0385 }
            if (r1 == 0) goto L_0x0397
            throw r1     // Catch:{ JSONException -> 0x0385 }
        L_0x0397:
            throw r0     // Catch:{ JSONException -> 0x0385 }
        L_0x0398:
            r0 = move-exception
            r26 = r4
            goto L_0x01c9
        L_0x039d:
            r21 = r6
            r37 = r7
            r39 = r12
            r41 = r14
            r24 = r22
            r22 = r27
            r12 = r33
            r42 = r34
            r18 = r35
            r34 = r36
            r17 = 3
            r19 = 2
            r20 = 4
            r27 = 1
            r36 = r23
            r33 = r26
            r35 = r31
            r31 = r38
            r23 = 0
            r38 = 0
            r26 = r4
        L_0x03c7:
            int r10 = r10 + 1
            r0 = r44
            r1 = r18
            r6 = r21
            r27 = r22
            r22 = r24
            r4 = r26
            r5 = r31
            r26 = r33
            r3 = r34
            r31 = r35
            r23 = r36
            r7 = r37
            r14 = r41
            r34 = r42
            r33 = r12
            r12 = r39
            goto L_0x019b
        L_0x03eb:
            r18 = r1
            r21 = r6
            r41 = r14
            r24 = r22
            r36 = r23
            r22 = r27
            r35 = r31
            r12 = r33
            r42 = r34
            r17 = 3
            r19 = 2
            r20 = 4
            r23 = 0
            r27 = 1
            r34 = r3
            r31 = r5
            r33 = r26
            r26 = r4
            if (r11 != 0) goto L_0x0446
            android.widget.LinearLayout r0 = r9.f10442q     // Catch:{ JSONException -> 0x0385 }
            r0.removeView(r13)     // Catch:{ JSONException -> 0x0385 }
            goto L_0x0446
        L_0x0417:
            r0 = move-exception
            r26 = r4
            r12 = r11
            goto L_0x01c9
        L_0x041d:
            r18 = r1
            r31 = r5
            r21 = r6
            r30 = r8
            r35 = r10
            r45 = r12
            r28 = r13
            r41 = r14
            r24 = r22
            r36 = r23
            r33 = r26
            r22 = r27
            r42 = r34
            r17 = 3
            r19 = 2
            r20 = 4
            r23 = 0
            r27 = 1
            r34 = r3
            r26 = r4
            r12 = r11
        L_0x0446:
            int r13 = r28 + 1
            r0 = r44
            r11 = r12
            r1 = r18
            r6 = r21
            r27 = r22
            r22 = r24
            r4 = r26
            r8 = r30
            r5 = r31
            r26 = r33
            r3 = r34
            r10 = r35
            r23 = r36
            r14 = r41
            r34 = r42
            r12 = r45
            goto L_0x0132
        L_0x0469:
            r26 = r4
            r12 = r11
            r23 = 0
            r27 = 1
            goto L_0x0474
        L_0x0471:
            r0.printStackTrace()
        L_0x0474:
            float r0 = com.facetec.sdk.ba.e((int) r26)
            int r0 = java.lang.Math.round(r0)
            r1 = 120(0x78, float:1.68E-43)
            float r1 = com.facetec.sdk.ba.d((int) r1)
            float r2 = r9.f10444s
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)
            r2 = 0
            r3 = 0
        L_0x048c:
            int r4 = r12.size()
            if (r2 >= r4) goto L_0x04b5
            java.lang.Object r4 = r12.get(r2)
            android.widget.TextView r4 = (android.widget.TextView) r4
            java.lang.CharSequence r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            com.facetec.sdk.FaceTecCustomization r5 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecOCRConfirmationCustomization r5 = r5.f9360h
            android.graphics.Typeface r5 = r5.fieldLabelFont
            com.facetec.sdk.ba$e r4 = com.facetec.sdk.ba.d((java.lang.String) r4, (int) r0, (android.graphics.Typeface) r5)
            int r4 = r4.d()
            int r3 = java.lang.Math.max(r3, r4)
            int r2 = r2 + 1
            goto L_0x048c
        L_0x04b5:
            int r0 = java.lang.Math.min(r1, r3)
            r2 = 0
        L_0x04ba:
            int r1 = r12.size()
            if (r2 >= r1) goto L_0x04cf
            java.lang.Object r1 = r12.get(r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            r1.width = r0
            int r2 = r2 + 1
            goto L_0x04ba
        L_0x04cf:
            android.widget.ScrollView r0 = r9.f10430d
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            boolean r1 = r0.isAlive()
            if (r1 == 0) goto L_0x04e0
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r9.f10425C
            r0.addOnGlobalLayoutListener(r1)
        L_0x04e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ce.b(android.content.Context, org.json.JSONObject):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f() {
        if (this.f10429c.getVisibility() == 0) {
            this.f10429c.animate().alpha(1.0f).setDuration(500).setListener((Animator.AnimatorListener) null).withEndAction(new S0(this, 8)).start();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.f10428b.e(false, true);
        a(new D(this, new aq.c(new S0(this, 6)), 11));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        if (!this.f10436k) {
            this.f10436k = true;
            dm.a(this.f10435i);
            if (this.x) {
                g();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() {
        this.f10446u.animate().alpha(1.0f).setDuration(500).setStartDelay(1000).setListener((Animator.AnimatorListener) null).start();
        this.f10428b.animate().alpha(1.0f).setDuration(500).setStartDelay(1000).setListener((Animator.AnimatorListener) null).start();
        this.f10430d.animate().alpha(1.0f).setDuration(500).setStartDelay(1000).setListener((Animator.AnimatorListener) null).withEndAction(new S0(this, 3)).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() {
        bf bfVar = (bf) getActivity();
        if (bfVar != null) {
            bfVar.c(this.f10431e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.f10439n = intValue;
        this.f10432f.setTextColor(intValue);
        this.f10432f.postInvalidate();
        if (this.f10448w) {
            this.f10435i.setColorFilter(this.f10439n, PorterDuff.Mode.SRC_IN);
            this.f10435i.postInvalidate();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public void g() {
        if (this.f10436k) {
            a(new S0(this, 7));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(int i6) {
        AnonymousClass3 r02 = new Animatable2Compat$AnimationCallback() {
            /* access modifiers changed from: private */
            public /* synthetic */ void b() {
                dm.a(ce.this.f10435i);
            }

            public final void onAnimationEnd(Drawable drawable) {
                ce.this.a(new C(this, 5));
            }
        };
        if (i6 != 0) {
            dm.a(this.f10435i, i6, r02, false);
        } else {
            this.f10435i.setColorFilter(di.aF(), PorterDuff.Mode.SRC_IN);
            dm.a(this.f10435i, R.drawable.facetec_animated_double_down_chevron, r02, false);
        }
        this.f10435i.setVisibility(0);
    }

    /* JADX WARNING: Removed duplicated region for block: B:87:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21) {
        /*
            r17 = this;
            r1 = r17
            r2 = r18
            r3 = r19
            r0 = r20
            r4 = r21
            org.json.JSONObject r5 = com.facetec.sdk.bh.j
            r6 = 0
            if (r5 == 0) goto L_0x01ce
            java.lang.String r7 = "groups"
            org.json.JSONArray r5 = r5.optJSONArray(r7)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r7 = "\" key-value pair in the group object with a \"groupKey\" value of \""
            java.lang.String r8 = "\" key-value pair in the field object with a \"fieldKey\" value of \""
            java.lang.String r9 = "\" for this OCR string. Please make sure your OCR Localization and Text Customization JSON is valid and up-to-date with the specifications from the latest version of the FaceTec SDK."
            java.lang.String r10 = "OCR Localization and Text Customization Error: OCR Localization and Text Customization JSON is missing a valid \""
            if (r5 != 0) goto L_0x0029
            java.lang.String r5 = "OCR Localization and Text Customization Error: OCR Localization and Text Customization JSON is missing \"groups\" key. Falling back to use internal default values for all OCR strings. Please make sure your OCR Localization and Text Customization JSON is valid and up-to-date with the specifications from the latest version of the FaceTec SDK."
            r1.b((java.lang.String) r5)     // Catch:{ JSONException -> 0x0026 }
            goto L_0x0173
        L_0x0026:
            r0 = move-exception
            goto L_0x01c6
        L_0x0029:
            int r11 = r5.length()     // Catch:{ JSONException -> 0x0026 }
            if (r11 != 0) goto L_0x0036
            java.lang.String r5 = "OCR Localization and Text Customization Error: OCR Localization and Text Customization JSON has an empty array for the value of the \"groups\" key. Falling back to use internal default values for all OCR strings. Please make sure your OCR Localization and Text Customization JSON is valid and up-to-date with the specifications from the latest version of the FaceTec SDK."
            r1.b((java.lang.String) r5)     // Catch:{ JSONException -> 0x0026 }
            goto L_0x0173
        L_0x0036:
            r12 = 0
        L_0x0037:
            int r13 = r5.length()     // Catch:{ JSONException -> 0x0026 }
            if (r12 >= r13) goto L_0x0173
            org.json.JSONObject r13 = r5.getJSONObject(r12)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r14 = "groupKey"
            java.lang.String r14 = b((org.json.JSONObject) r13, (java.lang.String) r14)     // Catch:{ JSONException -> 0x0026 }
            if (r14 == 0) goto L_0x004f
            boolean r15 = r14.isEmpty()     // Catch:{ JSONException -> 0x0026 }
            if (r15 == 0) goto L_0x0053
        L_0x004f:
            r16 = r5
            goto L_0x0168
        L_0x0053:
            boolean r14 = r14.equals(r2)     // Catch:{ JSONException -> 0x0026 }
            if (r14 == 0) goto L_0x00c4
            if (r3 != 0) goto L_0x008b
            java.lang.String r6 = b((org.json.JSONObject) r13, (java.lang.String) r0)     // Catch:{ JSONException -> 0x0026 }
            if (r6 != 0) goto L_0x0087
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0083 }
            r6.<init>(r10)     // Catch:{ JSONException -> 0x0083 }
            r6.append(r0)     // Catch:{ JSONException -> 0x0083 }
            r6.append(r7)     // Catch:{ JSONException -> 0x0083 }
            r6.append(r2)     // Catch:{ JSONException -> 0x0083 }
            java.lang.String r14 = "\". Falling back to use \"groupKey\" value of \""
            r6.append(r14)     // Catch:{ JSONException -> 0x0083 }
            r6.append(r2)     // Catch:{ JSONException -> 0x0083 }
            r6.append(r9)     // Catch:{ JSONException -> 0x0083 }
            java.lang.String r6 = r6.toString()     // Catch:{ JSONException -> 0x0083 }
            com.facetec.sdk.aw.c(r6)     // Catch:{ JSONException -> 0x0083 }
            r6 = r2
            goto L_0x0087
        L_0x0083:
            r0 = move-exception
            r6 = r2
            goto L_0x01c6
        L_0x0087:
            boolean r14 = r1.f10423A     // Catch:{ JSONException -> 0x0026 }
            if (r14 != 0) goto L_0x0173
        L_0x008b:
            java.lang.String r14 = "fields"
            org.json.JSONArray r13 = r13.optJSONArray(r14)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r14 = "\". Falling back to use internal default values for all OCR strings in this group's fields. Please make sure your OCR Localization and Text Customization JSON is valid and up-to-date with the specifications from the latest version of the FaceTec SDK."
            if (r13 != 0) goto L_0x00aa
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r15 = "OCR Localization and Text Customization Error: OCR Localization and Text Customization JSON is missing a valid \"fields\" key-value pair in the group object with a \"groupKey\" value of \""
            r13.<init>(r15)     // Catch:{ JSONException -> 0x0026 }
            r13.append(r2)     // Catch:{ JSONException -> 0x0026 }
            r13.append(r14)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r13 = r13.toString()     // Catch:{ JSONException -> 0x0026 }
            r1.b((java.lang.String) r13)     // Catch:{ JSONException -> 0x0026 }
            goto L_0x00c4
        L_0x00aa:
            int r15 = r13.length()     // Catch:{ JSONException -> 0x0026 }
            if (r15 != 0) goto L_0x00c8
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r15 = "OCR Localization and Text Customization Error: OCR Localization and Text Customization JSON has an empty array for the value of the \"fields\" key in the group object with a \"groupKey\" value of \""
            r13.<init>(r15)     // Catch:{ JSONException -> 0x0026 }
            r13.append(r2)     // Catch:{ JSONException -> 0x0026 }
            r13.append(r14)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r13 = r13.toString()     // Catch:{ JSONException -> 0x0026 }
            r1.b((java.lang.String) r13)     // Catch:{ JSONException -> 0x0026 }
        L_0x00c4:
            r16 = r5
            goto L_0x016d
        L_0x00c8:
            r14 = 0
        L_0x00c9:
            int r15 = r13.length()     // Catch:{ JSONException -> 0x0026 }
            if (r14 >= r15) goto L_0x00c4
            org.json.JSONObject r15 = r13.getJSONObject(r14)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r11 = "fieldKey"
            java.lang.String r11 = b((org.json.JSONObject) r15, (java.lang.String) r11)     // Catch:{ JSONException -> 0x0026 }
            if (r11 == 0) goto L_0x00e1
            boolean r16 = r11.isEmpty()     // Catch:{ JSONException -> 0x0026 }
            if (r16 == 0) goto L_0x00e5
        L_0x00e1:
            r16 = r5
            goto L_0x015d
        L_0x00e5:
            boolean r11 = r11.equals(r3)     // Catch:{ JSONException -> 0x0026 }
            if (r11 == 0) goto L_0x015a
            java.lang.String r6 = b((org.json.JSONObject) r15, (java.lang.String) r0)     // Catch:{ JSONException -> 0x0026 }
            if (r6 != 0) goto L_0x012a
            java.lang.String r11 = "uiFieldDescriptionText"
            boolean r11 = r0.equals(r11)     // Catch:{ JSONException -> 0x0026 }
            if (r11 == 0) goto L_0x012a
            java.lang.String r11 = "fieldFriendlyName"
            java.lang.String r6 = b((org.json.JSONObject) r15, (java.lang.String) r11)     // Catch:{ JSONException -> 0x0026 }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0026 }
            r15.<init>(r10)     // Catch:{ JSONException -> 0x0026 }
            r15.append(r0)     // Catch:{ JSONException -> 0x0026 }
            r15.append(r8)     // Catch:{ JSONException -> 0x0026 }
            r15.append(r3)     // Catch:{ JSONException -> 0x0026 }
            r16 = r5
            java.lang.String r5 = "\". Falling back to use \""
            r15.append(r5)     // Catch:{ JSONException -> 0x0026 }
            r15.append(r11)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r5 = "\" value of \""
            r15.append(r5)     // Catch:{ JSONException -> 0x0026 }
            r15.append(r6)     // Catch:{ JSONException -> 0x0026 }
            r15.append(r9)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r5 = r15.toString()     // Catch:{ JSONException -> 0x0026 }
            com.facetec.sdk.aw.c(r5)     // Catch:{ JSONException -> 0x0026 }
            goto L_0x012d
        L_0x012a:
            r16 = r5
            r11 = r0
        L_0x012d:
            if (r6 != 0) goto L_0x0155
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0151 }
            r5.<init>(r10)     // Catch:{ JSONException -> 0x0151 }
            r5.append(r11)     // Catch:{ JSONException -> 0x0151 }
            r5.append(r8)     // Catch:{ JSONException -> 0x0151 }
            r5.append(r3)     // Catch:{ JSONException -> 0x0151 }
            java.lang.String r6 = "\". Falling back to use \"fieldKey\" value of \""
            r5.append(r6)     // Catch:{ JSONException -> 0x0151 }
            r5.append(r3)     // Catch:{ JSONException -> 0x0151 }
            r5.append(r9)     // Catch:{ JSONException -> 0x0151 }
            java.lang.String r5 = r5.toString()     // Catch:{ JSONException -> 0x0151 }
            com.facetec.sdk.aw.c(r5)     // Catch:{ JSONException -> 0x0151 }
            r6 = r3
            goto L_0x0155
        L_0x0151:
            r0 = move-exception
            r6 = r3
            goto L_0x01c6
        L_0x0155:
            boolean r5 = r1.f10423A     // Catch:{ JSONException -> 0x0026 }
            if (r5 != 0) goto L_0x016d
            goto L_0x0162
        L_0x015a:
            r16 = r5
            goto L_0x0162
        L_0x015d:
            java.lang.String r5 = "OCR Localization and Text Customization Error: OCR Localization and Text Customization JSON is missing a valid \"fieldKey\" key-value pair from an object in the \"fields\" array. Falling back to use internal default value for this OCR string. Please make sure your OCR Localization and Text Customization JSON is valid and up-to-date with the specifications from the latest version of the FaceTec SDK."
            r1.b((java.lang.String) r5)     // Catch:{ JSONException -> 0x0026 }
        L_0x0162:
            int r14 = r14 + 1
            r5 = r16
            goto L_0x00c9
        L_0x0168:
            java.lang.String r5 = "OCR Localization and Text Customization Error: OCR Localization and Text Customization JSON is missing a valid \"groupKey\" key-value pair from an object in the \"groups\" array. Falling back to use internal default value for this OCR string. Please make sure your OCR Localization and Text Customization JSON is valid and up-to-date with the specifications from the latest version of the FaceTec SDK."
            r1.b((java.lang.String) r5)     // Catch:{ JSONException -> 0x0026 }
        L_0x016d:
            int r12 = r12 + 1
            r5 = r16
            goto L_0x0037
        L_0x0173:
            if (r6 != 0) goto L_0x01be
            java.lang.String r5 = "\". Falling back to use internal default value of \""
            if (r3 != 0) goto L_0x0198
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0026 }
            r3.<init>(r10)     // Catch:{ JSONException -> 0x0026 }
            r3.append(r0)     // Catch:{ JSONException -> 0x0026 }
            r3.append(r7)     // Catch:{ JSONException -> 0x0026 }
            r3.append(r2)     // Catch:{ JSONException -> 0x0026 }
            r3.append(r5)     // Catch:{ JSONException -> 0x0026 }
            r3.append(r4)     // Catch:{ JSONException -> 0x0026 }
            r3.append(r9)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r0 = r3.toString()     // Catch:{ JSONException -> 0x0026 }
            com.facetec.sdk.aw.c(r0)     // Catch:{ JSONException -> 0x0026 }
            goto L_0x01be
        L_0x0198:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0026 }
            r7.<init>(r10)     // Catch:{ JSONException -> 0x0026 }
            r7.append(r0)     // Catch:{ JSONException -> 0x0026 }
            r7.append(r8)     // Catch:{ JSONException -> 0x0026 }
            r7.append(r3)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r0 = "\" within the \"fields\" array of the group object with a \"groupKey\" value of \""
            r7.append(r0)     // Catch:{ JSONException -> 0x0026 }
            r7.append(r2)     // Catch:{ JSONException -> 0x0026 }
            r7.append(r5)     // Catch:{ JSONException -> 0x0026 }
            r7.append(r4)     // Catch:{ JSONException -> 0x0026 }
            r7.append(r9)     // Catch:{ JSONException -> 0x0026 }
            java.lang.String r0 = r7.toString()     // Catch:{ JSONException -> 0x0026 }
            com.facetec.sdk.aw.c(r0)     // Catch:{ JSONException -> 0x0026 }
        L_0x01be:
            boolean r0 = r1.f10423A     // Catch:{ JSONException -> 0x0026 }
            if (r0 != 0) goto L_0x01ce
            r0 = 1
            r1.f10423A = r0     // Catch:{ JSONException -> 0x0026 }
            goto L_0x01ce
        L_0x01c6:
            r0.printStackTrace()
            java.lang.String r0 = "OCR Localization and Text Customization Error: OCR Localization and Text Customization JSON is in an invalid format. Falling back to use internal default values for all OCR strings. Please make sure your OCR Localization and Text Customization JSON is valid and up-to-date with the specifications from the latest version of the FaceTec SDK."
            r1.b((java.lang.String) r0)
        L_0x01ce:
            if (r6 != 0) goto L_0x01d1
            goto L_0x01d2
        L_0x01d1:
            r4 = r6
        L_0x01d2:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ce.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.f10433g = intValue;
        ((GradientDrawable) this.f10434h).setColor(intValue);
        this.f10429c.setBackground(this.f10434h);
        this.f10429c.postInvalidate();
    }

    private void d(View view) {
        ((InputMethodManager) getActivity().getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f10435i.setImageDrawable((Drawable) null);
        this.f10429c.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean c(EditText editText, TextView textView, int i6, KeyEvent keyEvent) {
        if (editText == null) {
            return false;
        }
        editText.setCursorVisible(false);
        if (keyEvent != null && keyEvent.getKeyCode() == 66) {
            d((View) textView);
        }
        return false;
    }

    public static /* synthetic */ void c(ce ceVar, boolean z9) {
        int intValue;
        Activity activity;
        int aF;
        int i6 = ceVar.f10433g;
        Activity activity2 = ceVar.getActivity();
        if (z9) {
            intValue = di.ay();
        } else {
            int c9 = qn.c();
            int d9 = ox.e.d();
            intValue = ((Integer) di.c(fu.e.c(), -2133187066, c9, 2133187088, new Object[0], qj.a.e(), d9)).intValue();
        }
        int e9 = dm.e(activity2, intValue);
        int i9 = ceVar.f10439n;
        if (z9) {
            activity = ceVar.getActivity();
            aF = di.aE();
        } else {
            activity = ceVar.getActivity();
            aF = di.aF();
        }
        int e10 = dm.e(activity, aF);
        if (i6 != e9) {
            ValueAnimator ofObject = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i6), Integer.valueOf(e9)});
            ofObject.setDuration(200);
            ofObject.addUpdateListener(new R0(ceVar, 1));
            ofObject.start();
        }
        if (i9 != e10) {
            ValueAnimator ofObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{Integer.valueOf(i9), Integer.valueOf(e10)});
            ofObject2.setDuration(200);
            ofObject2.addUpdateListener(new R0(ceVar, 0));
            ofObject2.start();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(EditText editText, View view, boolean z9) {
        if (editText != null) {
            if (z9) {
                this.f10426D = editText;
                editText.setCursorVisible(true);
                return;
            }
            this.f10426D = null;
            editText.setCursorVisible(false);
        }
    }

    public static /* synthetic */ void a(ce ceVar) {
        ceVar.f10436k = false;
        ceVar.f10429c.animate().alpha(0.0f).setDuration(300).setListener((Animator.AnimatorListener) null).withEndAction(new S0(ceVar, 2)).start();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b() {
        this.f10432f.animate().alpha(1.0f).setStartDelay(0).setDuration(300).setListener((Animator.AnimatorListener) null).withEndAction(new S0(this, 4)).start();
    }

    private void b(String str) {
        if (!this.f10423A) {
            aw.c(str);
        }
    }

    private static String b(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }
}
