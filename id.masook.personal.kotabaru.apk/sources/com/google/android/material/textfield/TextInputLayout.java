package com.google.android.material.textfield;

import A3.u;
import D5.a;
import F3.f;
import F3.g;
import F3.j;
import F3.k;
import J1.C;
import K3.A;
import K3.B;
import K3.h;
import K3.m;
import K3.p;
import K3.s;
import K3.t;
import K3.v;
import K3.x;
import K3.y;
import K3.z;
import K5.e;
import M.b;
import X0.C0251h;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.protobuf.i0;
import b0.C0330b;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import com.google.android.material.internal.CheckableImageButton;
import g6.C1006w;
import h3.C1041a;
import id.masook.personal.kotabaru.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import l1.C1393f;
import p.C1524f0;
import p.r;
import w.C1807a;
import y3.C1875b;
import y3.C1876c;
import y3.D;

public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: R0  reason: collision with root package name */
    public static final int[][] f14185R0 = {new int[]{16842919}, new int[0]};

    /* renamed from: A  reason: collision with root package name */
    public ColorStateList f14186A;

    /* renamed from: A0  reason: collision with root package name */
    public int f14187A0;

    /* renamed from: B  reason: collision with root package name */
    public ColorStateList f14188B;

    /* renamed from: B0  reason: collision with root package name */
    public int f14189B0;

    /* renamed from: C  reason: collision with root package name */
    public boolean f14190C;

    /* renamed from: C0  reason: collision with root package name */
    public ColorStateList f14191C0;

    /* renamed from: D  reason: collision with root package name */
    public CharSequence f14192D;

    /* renamed from: D0  reason: collision with root package name */
    public int f14193D0;

    /* renamed from: E  reason: collision with root package name */
    public boolean f14194E;

    /* renamed from: E0  reason: collision with root package name */
    public int f14195E0;

    /* renamed from: F  reason: collision with root package name */
    public g f14196F;

    /* renamed from: F0  reason: collision with root package name */
    public int f14197F0;

    /* renamed from: G  reason: collision with root package name */
    public g f14198G;

    /* renamed from: G0  reason: collision with root package name */
    public int f14199G0;

    /* renamed from: H  reason: collision with root package name */
    public StateListDrawable f14200H;

    /* renamed from: H0  reason: collision with root package name */
    public int f14201H0;

    /* renamed from: I  reason: collision with root package name */
    public boolean f14202I;

    /* renamed from: I0  reason: collision with root package name */
    public int f14203I0;

    /* renamed from: J  reason: collision with root package name */
    public g f14204J;

    /* renamed from: J0  reason: collision with root package name */
    public boolean f14205J0;

    /* renamed from: K  reason: collision with root package name */
    public g f14206K;

    /* renamed from: K0  reason: collision with root package name */
    public final C1875b f14207K0;

    /* renamed from: L  reason: collision with root package name */
    public k f14208L;

    /* renamed from: L0  reason: collision with root package name */
    public boolean f14209L0;

    /* renamed from: M  reason: collision with root package name */
    public boolean f14210M;

    /* renamed from: M0  reason: collision with root package name */
    public boolean f14211M0;

    /* renamed from: N  reason: collision with root package name */
    public final int f14212N;

    /* renamed from: N0  reason: collision with root package name */
    public ValueAnimator f14213N0;

    /* renamed from: O  reason: collision with root package name */
    public int f14214O;

    /* renamed from: O0  reason: collision with root package name */
    public boolean f14215O0;

    /* renamed from: P  reason: collision with root package name */
    public int f14216P;

    /* renamed from: P0  reason: collision with root package name */
    public boolean f14217P0;
    public int Q;

    /* renamed from: Q0  reason: collision with root package name */
    public boolean f14218Q0;

    /* renamed from: R  reason: collision with root package name */
    public int f14219R;

    /* renamed from: S  reason: collision with root package name */
    public int f14220S;

    /* renamed from: T  reason: collision with root package name */
    public int f14221T;

    /* renamed from: U  reason: collision with root package name */
    public int f14222U;

    /* renamed from: V  reason: collision with root package name */
    public final Rect f14223V = new Rect();

    /* renamed from: W  reason: collision with root package name */
    public final Rect f14224W = new Rect();

    /* renamed from: a  reason: collision with root package name */
    public final FrameLayout f14225a;

    /* renamed from: b  reason: collision with root package name */
    public final x f14226b;

    /* renamed from: c  reason: collision with root package name */
    public final p f14227c;

    /* renamed from: d  reason: collision with root package name */
    public EditText f14228d;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f14229e;

    /* renamed from: f  reason: collision with root package name */
    public int f14230f = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f14231g = -1;

    /* renamed from: h  reason: collision with root package name */
    public int f14232h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f14233i = -1;
    public final t j = new t(this);

    /* renamed from: k  reason: collision with root package name */
    public boolean f14234k;

    /* renamed from: l  reason: collision with root package name */
    public int f14235l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f14236m;

    /* renamed from: n  reason: collision with root package name */
    public A f14237n = new C4.g(5);

    /* renamed from: o  reason: collision with root package name */
    public AppCompatTextView f14238o;

    /* renamed from: p  reason: collision with root package name */
    public int f14239p;

    /* renamed from: p0  reason: collision with root package name */
    public final RectF f14240p0 = new RectF();

    /* renamed from: q  reason: collision with root package name */
    public int f14241q;

    /* renamed from: q0  reason: collision with root package name */
    public Typeface f14242q0;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f14243r;

    /* renamed from: r0  reason: collision with root package name */
    public ColorDrawable f14244r0;

    /* renamed from: s  reason: collision with root package name */
    public boolean f14245s;

    /* renamed from: s0  reason: collision with root package name */
    public int f14246s0;

    /* renamed from: t  reason: collision with root package name */
    public AppCompatTextView f14247t;

    /* renamed from: t0  reason: collision with root package name */
    public final LinkedHashSet f14248t0 = new LinkedHashSet();

    /* renamed from: u  reason: collision with root package name */
    public ColorStateList f14249u;

    /* renamed from: u0  reason: collision with root package name */
    public ColorDrawable f14250u0;

    /* renamed from: v  reason: collision with root package name */
    public int f14251v;
    public int v0;

    /* renamed from: w  reason: collision with root package name */
    public C0251h f14252w;

    /* renamed from: w0  reason: collision with root package name */
    public Drawable f14253w0;
    public C0251h x;

    /* renamed from: x0  reason: collision with root package name */
    public ColorStateList f14254x0;

    /* renamed from: y  reason: collision with root package name */
    public ColorStateList f14255y;

    /* renamed from: y0  reason: collision with root package name */
    public ColorStateList f14256y0;

    /* renamed from: z  reason: collision with root package name */
    public ColorStateList f14257z;
    public int z0;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TextInputLayout(android.content.Context r19, android.util.AttributeSet r20) {
        /*
            r18 = this;
            r0 = r18
            r7 = r20
            r8 = 2130904312(0x7f0304f8, float:1.7415467E38)
            r9 = 2131886939(0x7f12035b, float:1.940847E38)
            r1 = r19
            android.content.Context r1 = M3.a.a(r1, r7, r8, r9)
            r0.<init>(r1, r7, r8)
            r10 = -1
            r0.f14230f = r10
            r0.f14231g = r10
            r0.f14232h = r10
            r0.f14233i = r10
            K3.t r1 = new K3.t
            r1.<init>(r0)
            r0.j = r1
            C4.g r1 = new C4.g
            r2 = 5
            r1.<init>(r2)
            r0.f14237n = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f14223V = r1
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f14224W = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f14240p0 = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f14248t0 = r1
            y3.b r1 = new y3.b
            r1.<init>(r0)
            r0.f14207K0 = r1
            r11 = 0
            r0.f14218Q0 = r11
            android.content.Context r12 = r18.getContext()
            r13 = 1
            r0.setOrientation(r13)
            r0.setWillNotDraw(r11)
            r0.setAddStatesFromChildren(r13)
            android.widget.FrameLayout r14 = new android.widget.FrameLayout
            r14.<init>(r12)
            r0.f14225a = r14
            r14.setAddStatesFromChildren(r13)
            android.view.animation.LinearInterpolator r2 = h3.C1041a.f16918a
            r1.Q = r2
            r1.h(r11)
            r1.f24416P = r2
            r1.h(r11)
            int r2 = r1.f24437g
            r3 = 8388659(0x800033, float:1.1755015E-38)
            if (r2 == r3) goto L_0x0081
            r1.f24437g = r3
            r1.h(r11)
        L_0x0081:
            int[] r3 = g3.C0975a.f16317M
            r15 = 22
            r6 = 20
            r5 = 40
            r4 = 45
            r2 = 49
            int[] r16 = new int[]{r15, r6, r5, r4, r2}
            r17 = 2131886939(0x7f12035b, float:1.940847E38)
            r1 = r12
            r15 = 49
            r2 = r20
            r4 = r8
            r5 = r17
            r6 = r16
            g6.V r1 = y3.D.i(r1, r2, r3, r4, r5, r6)
            K3.x r2 = new K3.x
            r2.<init>(r0, r1)
            r0.f14226b = r2
            java.lang.Object r3 = r1.f16483c
            android.content.res.TypedArray r3 = (android.content.res.TypedArray) r3
            r4 = 48
            boolean r4 = r3.getBoolean(r4, r13)
            r0.f14190C = r4
            r4 = 4
            java.lang.CharSequence r4 = r3.getText(r4)
            r0.setHint((java.lang.CharSequence) r4)
            r4 = 47
            boolean r4 = r3.getBoolean(r4, r13)
            r0.f14211M0 = r4
            r4 = 42
            boolean r4 = r3.getBoolean(r4, r13)
            r0.f14209L0 = r4
            r4 = 6
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L_0x00dc
            int r4 = r3.getInt(r4, r10)
            r0.setMinEms(r4)
            goto L_0x00ea
        L_0x00dc:
            r4 = 3
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L_0x00ea
            int r4 = r3.getDimensionPixelSize(r4, r10)
            r0.setMinWidth(r4)
        L_0x00ea:
            r4 = 5
            boolean r5 = r3.hasValue(r4)
            r6 = 2
            if (r5 == 0) goto L_0x00fa
            int r4 = r3.getInt(r4, r10)
            r0.setMaxEms(r4)
            goto L_0x0107
        L_0x00fa:
            boolean r4 = r3.hasValue(r6)
            if (r4 == 0) goto L_0x0107
            int r4 = r3.getDimensionPixelSize(r6, r10)
            r0.setMaxWidth(r4)
        L_0x0107:
            F3.j r4 = F3.k.c(r12, r7, r8, r9)
            F3.k r4 = r4.a()
            r0.f14208L = r4
            android.content.res.Resources r4 = r12.getResources()
            r5 = 2131101103(0x7f0605af, float:1.7814606E38)
            int r4 = r4.getDimensionPixelOffset(r5)
            r0.f14212N = r4
            r4 = 9
            int r4 = r3.getDimensionPixelOffset(r4, r11)
            r0.f14216P = r4
            android.content.res.Resources r4 = r12.getResources()
            r5 = 2131101104(0x7f0605b0, float:1.7814608E38)
            int r4 = r4.getDimensionPixelSize(r5)
            r5 = 16
            int r4 = r3.getDimensionPixelSize(r5, r4)
            r0.f14219R = r4
            android.content.res.Resources r4 = r12.getResources()
            r5 = 2131101105(0x7f0605b1, float:1.781461E38)
            int r4 = r4.getDimensionPixelSize(r5)
            r5 = 17
            int r4 = r3.getDimensionPixelSize(r5, r4)
            r0.f14220S = r4
            int r4 = r0.f14219R
            r0.Q = r4
            r4 = 13
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r4 = r3.getDimension(r4, r5)
            r7 = 12
            float r7 = r3.getDimension(r7, r5)
            r8 = 10
            float r8 = r3.getDimension(r8, r5)
            r9 = 11
            float r5 = r3.getDimension(r9, r5)
            F3.k r9 = r0.f14208L
            F3.j r9 = r9.f()
            r16 = 0
            int r17 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r17 < 0) goto L_0x017d
            F3.a r6 = new F3.a
            r6.<init>(r4)
            r9.f1235e = r6
        L_0x017d:
            int r4 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r4 < 0) goto L_0x0188
            F3.a r4 = new F3.a
            r4.<init>(r7)
            r9.f1236f = r4
        L_0x0188:
            int r4 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r4 < 0) goto L_0x0193
            F3.a r4 = new F3.a
            r4.<init>(r8)
            r9.f1237g = r4
        L_0x0193:
            int r4 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r4 < 0) goto L_0x019e
            F3.a r4 = new F3.a
            r4.<init>(r5)
            r9.f1238h = r4
        L_0x019e:
            F3.k r4 = r9.a()
            r0.f14208L = r4
            r4 = 7
            android.content.res.ColorStateList r4 = com.bumptech.glide.d.k(r12, r1, r4)
            if (r4 == 0) goto L_0x0204
            int r5 = r4.getDefaultColor()
            r0.f14193D0 = r5
            r0.f14222U = r5
            boolean r5 = r4.isStateful()
            r6 = 16843623(0x1010367, float:2.3696E-38)
            r7 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            if (r5 == 0) goto L_0x01e4
            int[] r5 = new int[]{r7}
            int r5 = r4.getColorForState(r5, r10)
            r0.f14195E0 = r5
            r5 = 16842908(0x101009c, float:2.3693995E-38)
            r7 = 16842910(0x101009e, float:2.3694E-38)
            int[] r5 = new int[]{r5, r7}
            int r5 = r4.getColorForState(r5, r10)
            r0.f14197F0 = r5
            int[] r5 = new int[]{r6, r7}
            int r4 = r4.getColorForState(r5, r10)
            r0.f14199G0 = r4
            goto L_0x020e
        L_0x01e4:
            int r4 = r0.f14193D0
            r0.f14197F0 = r4
            r4 = 2131034897(0x7f050311, float:1.7680325E38)
            android.content.res.ColorStateList r4 = K.e.d(r12, r4)
            int[] r5 = new int[]{r7}
            int r5 = r4.getColorForState(r5, r10)
            r0.f14195E0 = r5
            int[] r5 = new int[]{r6}
            int r4 = r4.getColorForState(r5, r10)
            r0.f14199G0 = r4
            goto L_0x020e
        L_0x0204:
            r0.f14222U = r11
            r0.f14193D0 = r11
            r0.f14195E0 = r11
            r0.f14197F0 = r11
            r0.f14199G0 = r11
        L_0x020e:
            boolean r4 = r3.hasValue(r13)
            if (r4 == 0) goto L_0x021c
            android.content.res.ColorStateList r4 = r1.P(r13)
            r0.f14256y0 = r4
            r0.f14254x0 = r4
        L_0x021c:
            r4 = 14
            android.content.res.ColorStateList r5 = com.bumptech.glide.d.k(r12, r1, r4)
            int r4 = r3.getColor(r4, r11)
            r0.f14189B0 = r4
            r4 = 2131034924(0x7f05032c, float:1.768038E38)
            int r4 = K.e.c(r12, r4)
            r0.z0 = r4
            r4 = 2131034925(0x7f05032d, float:1.7680381E38)
            int r4 = K.e.c(r12, r4)
            r0.f14201H0 = r4
            r4 = 2131034928(0x7f050330, float:1.7680387E38)
            int r4 = K.e.c(r12, r4)
            r0.f14187A0 = r4
            if (r5 == 0) goto L_0x0248
            r0.setBoxStrokeColorStateList(r5)
        L_0x0248:
            r4 = 15
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L_0x0257
            android.content.res.ColorStateList r4 = com.bumptech.glide.d.k(r12, r1, r4)
            r0.setBoxStrokeErrorColor(r4)
        L_0x0257:
            int r4 = r3.getResourceId(r15, r10)
            if (r4 == r10) goto L_0x0264
            int r4 = r3.getResourceId(r15, r11)
            r0.setHintTextAppearance(r4)
        L_0x0264:
            r4 = 24
            android.content.res.ColorStateList r4 = r1.P(r4)
            r0.f14186A = r4
            r4 = 25
            android.content.res.ColorStateList r4 = r1.P(r4)
            r0.f14188B = r4
            r4 = 40
            int r4 = r3.getResourceId(r4, r11)
            r5 = 35
            java.lang.CharSequence r5 = r3.getText(r5)
            r6 = 34
            int r6 = r3.getInt(r6, r13)
            r7 = 36
            boolean r7 = r3.getBoolean(r7, r11)
            r8 = 45
            int r8 = r3.getResourceId(r8, r11)
            r9 = 44
            boolean r9 = r3.getBoolean(r9, r11)
            r12 = 43
            java.lang.CharSequence r12 = r3.getText(r12)
            r15 = 57
            int r15 = r3.getResourceId(r15, r11)
            r13 = 56
            java.lang.CharSequence r13 = r3.getText(r13)
            r10 = 18
            boolean r10 = r3.getBoolean(r10, r11)
            r11 = 19
            r20 = r12
            r12 = -1
            int r11 = r3.getInt(r11, r12)
            r0.setCounterMaxLength(r11)
            r11 = 0
            r12 = 22
            int r12 = r3.getResourceId(r12, r11)
            r0.f14241q = r12
            r12 = 20
            int r12 = r3.getResourceId(r12, r11)
            r0.f14239p = r12
            r12 = 8
            int r12 = r3.getInt(r12, r11)
            r0.setBoxBackgroundMode(r12)
            r0.setErrorContentDescription(r5)
            r0.setErrorAccessibilityLiveRegion(r6)
            int r5 = r0.f14239p
            r0.setCounterOverflowTextAppearance(r5)
            r0.setHelperTextTextAppearance(r8)
            r0.setErrorTextAppearance(r4)
            int r4 = r0.f14241q
            r0.setCounterTextAppearance(r4)
            r0.setPlaceholderText(r13)
            r0.setPlaceholderTextAppearance(r15)
            r4 = 41
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L_0x0301
            android.content.res.ColorStateList r4 = r1.P(r4)
            r0.setErrorTextColor(r4)
        L_0x0301:
            r4 = 46
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L_0x0310
            android.content.res.ColorStateList r4 = r1.P(r4)
            r0.setHelperTextColor(r4)
        L_0x0310:
            r4 = 50
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L_0x031f
            android.content.res.ColorStateList r4 = r1.P(r4)
            r0.setHintTextColor(r4)
        L_0x031f:
            r4 = 23
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L_0x032e
            android.content.res.ColorStateList r4 = r1.P(r4)
            r0.setCounterTextColor(r4)
        L_0x032e:
            r4 = 21
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L_0x033d
            android.content.res.ColorStateList r4 = r1.P(r4)
            r0.setCounterOverflowTextColor(r4)
        L_0x033d:
            r4 = 58
            boolean r5 = r3.hasValue(r4)
            if (r5 == 0) goto L_0x034c
            android.content.res.ColorStateList r4 = r1.P(r4)
            r0.setPlaceholderTextColor(r4)
        L_0x034c:
            K3.p r4 = new K3.p
            r4.<init>(r0, r1)
            r0.f14227c = r4
            r5 = 0
            r6 = 1
            boolean r3 = r3.getBoolean(r5, r6)
            r1.Z()
            r1 = 2
            androidx.core.view.ViewCompat.j0(r0, r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r5 = 26
            if (r1 < r5) goto L_0x0369
            androidx.core.view.ViewCompat.k0(r0, r6)
        L_0x0369:
            r14.addView(r2)
            r14.addView(r4)
            r0.addView(r14)
            r0.setEnabled(r3)
            r0.setHelperTextEnabled(r9)
            r0.setErrorEnabled(r7)
            r0.setCounterEnabled(r10)
            r1 = r20
            r0.setHelperText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private Drawable getEditTextBoxBackground() {
        int i6;
        EditText editText = this.f14228d;
        if (!(editText instanceof AutoCompleteTextView) || C1807a.p(editText)) {
            return this.f14196F;
        }
        int o5 = e.o(this.f14228d, R.attr.colorControlHighlight);
        int i9 = this.f14214O;
        int[][] iArr = f14185R0;
        if (i9 == 2) {
            Context context = getContext();
            g gVar = this.f14196F;
            TypedValue o9 = c.o(context, "TextInputLayout", R.attr.colorSurface);
            int i10 = o9.resourceId;
            if (i10 != 0) {
                i6 = K.e.c(context, i10);
            } else {
                i6 = o9.data;
            }
            g gVar2 = new g(gVar.f1209a.f1191a);
            int t2 = e.t(0.1f, o5, i6);
            gVar2.l(new ColorStateList(iArr, new int[]{t2, 0}));
            gVar2.setTint(i6);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{t2, i6});
            g gVar3 = new g(gVar.f1209a.f1191a);
            gVar3.setTint(-1);
            return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
        } else if (i9 != 1) {
            return null;
        } else {
            g gVar4 = this.f14196F;
            int i11 = this.f14222U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{e.t(0.1f, o5, i11), i11}), gVar4, gVar4);
        }
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f14200H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f14200H = stateListDrawable;
            stateListDrawable.addState(new int[]{16842922}, getOrCreateOutlinedDropDownMenuBackground());
            this.f14200H.addState(new int[0], f(false));
        }
        return this.f14200H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f14198G == null) {
            this.f14198G = f(true);
        }
        return this.f14198G;
    }

    public static void k(ViewGroup viewGroup, boolean z9) {
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            childAt.setEnabled(z9);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z9);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f14228d == null) {
            if (getEndIconMode() != 3) {
                boolean z9 = editText instanceof TextInputEditText;
            }
            this.f14228d = editText;
            int i6 = this.f14230f;
            if (i6 != -1) {
                setMinEms(i6);
            } else {
                setMinWidth(this.f14232h);
            }
            int i9 = this.f14231g;
            if (i9 != -1) {
                setMaxEms(i9);
            } else {
                setMaxWidth(this.f14233i);
            }
            this.f14202I = false;
            i();
            setTextInputAccessibilityDelegate(new z(this));
            Typeface typeface = this.f14228d.getTypeface();
            C1875b bVar = this.f14207K0;
            bVar.m(typeface);
            float textSize = this.f14228d.getTextSize();
            if (bVar.f24438h != textSize) {
                bVar.f24438h = textSize;
                bVar.h(false);
            }
            int i10 = Build.VERSION.SDK_INT;
            float letterSpacing = this.f14228d.getLetterSpacing();
            if (bVar.f24422W != letterSpacing) {
                bVar.f24422W = letterSpacing;
                bVar.h(false);
            }
            int gravity = this.f14228d.getGravity();
            int i11 = (gravity & -113) | 48;
            if (bVar.f24437g != i11) {
                bVar.f24437g = i11;
                bVar.h(false);
            }
            if (bVar.f24435f != gravity) {
                bVar.f24435f = gravity;
                bVar.h(false);
            }
            this.f14203I0 = ViewCompat.t(editText);
            this.f14228d.addTextChangedListener(new y(this, editText));
            if (this.f14254x0 == null) {
                this.f14254x0 = this.f14228d.getHintTextColors();
            }
            if (this.f14190C) {
                if (TextUtils.isEmpty(this.f14192D)) {
                    CharSequence hint = this.f14228d.getHint();
                    this.f14229e = hint;
                    setHint(hint);
                    this.f14228d.setHint((CharSequence) null);
                }
                this.f14194E = true;
            }
            if (i10 >= 29) {
                p();
            }
            if (this.f14238o != null) {
                n(this.f14228d.getText());
            }
            r();
            this.j.b();
            this.f14226b.bringToFront();
            p pVar = this.f14227c;
            pVar.bringToFront();
            Iterator it = this.f14248t0.iterator();
            while (it.hasNext()) {
                ((m) it.next()).a(this);
            }
            pVar.m();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            u(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.f14192D)) {
            this.f14192D = charSequence;
            C1875b bVar = this.f14207K0;
            if (charSequence == null || !TextUtils.equals(bVar.f24401A, charSequence)) {
                bVar.f24401A = charSequence;
                bVar.f24402B = null;
                Bitmap bitmap = bVar.f24405E;
                if (bitmap != null) {
                    bitmap.recycle();
                    bVar.f24405E = null;
                }
                bVar.h(false);
            }
            if (!this.f14205J0) {
                j();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z9) {
        if (this.f14245s != z9) {
            if (z9) {
                AppCompatTextView appCompatTextView = this.f14247t;
                if (appCompatTextView != null) {
                    this.f14225a.addView(appCompatTextView);
                    this.f14247t.setVisibility(0);
                }
            } else {
                AppCompatTextView appCompatTextView2 = this.f14247t;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setVisibility(8);
                }
                this.f14247t = null;
            }
            this.f14245s = z9;
        }
    }

    public final void a(float f9) {
        C1875b bVar = this.f14207K0;
        if (bVar.f24428b != f9) {
            if (this.f14213N0 == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f14213N0 = valueAnimator;
                valueAnimator.setInterpolator(C1393f.u(getContext(), R.attr.motionEasingEmphasizedInterpolator, C1041a.f16919b));
                this.f14213N0.setDuration((long) C1393f.t(getContext(), R.attr.motionDurationMedium4, 167));
                this.f14213N0.addUpdateListener(new a(this, 3));
            }
            this.f14213N0.setFloatValues(new float[]{bVar.f24428b, f9});
            this.f14213N0.start();
        }
    }

    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & -113) | 16;
            FrameLayout frameLayout = this.f14225a;
            frameLayout.addView(view, layoutParams2);
            frameLayout.setLayoutParams(layoutParams);
            t();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i6, layoutParams);
    }

    public final void b() {
        ColorStateList colorStateList;
        int i6;
        int i9;
        g gVar = this.f14196F;
        if (gVar != null) {
            k kVar = gVar.f1209a.f1191a;
            k kVar2 = this.f14208L;
            if (kVar != kVar2) {
                gVar.setShapeAppearanceModel(kVar2);
            }
            if (this.f14214O == 2 && (i6 = this.Q) > -1 && (i9 = this.f14221T) != 0) {
                g gVar2 = this.f14196F;
                gVar2.f1209a.j = (float) i6;
                gVar2.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(i9);
                f fVar = gVar2.f1209a;
                if (fVar.f1194d != valueOf) {
                    fVar.f1194d = valueOf;
                    gVar2.onStateChange(gVar2.getState());
                }
            }
            int i10 = this.f14222U;
            if (this.f14214O == 1) {
                i10 = b.b(this.f14222U, e.n(getContext(), R.attr.colorSurface, 0));
            }
            this.f14222U = i10;
            this.f14196F.l(ColorStateList.valueOf(i10));
            g gVar3 = this.f14204J;
            if (!(gVar3 == null || this.f14206K == null)) {
                if (this.Q > -1 && this.f14221T != 0) {
                    if (this.f14228d.isFocused()) {
                        colorStateList = ColorStateList.valueOf(this.z0);
                    } else {
                        colorStateList = ColorStateList.valueOf(this.f14221T);
                    }
                    gVar3.l(colorStateList);
                    this.f14206K.l(ColorStateList.valueOf(this.f14221T));
                }
                invalidate();
            }
            s();
        }
    }

    public final int c() {
        float d9;
        if (!this.f14190C) {
            return 0;
        }
        int i6 = this.f14214O;
        C1875b bVar = this.f14207K0;
        if (i6 == 0) {
            d9 = bVar.d();
        } else if (i6 != 2) {
            return 0;
        } else {
            d9 = bVar.d() / 2.0f;
        }
        return (int) d9;
    }

    public final C0251h d() {
        C0251h hVar = new C0251h();
        hVar.f6337c = (long) C1393f.t(getContext(), R.attr.motionDurationShort2, 87);
        hVar.f6338d = C1393f.u(getContext(), R.attr.motionEasingLinearInterpolator, C1041a.f16918a);
        return hVar;
    }

    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i6) {
        EditText editText = this.f14228d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i6);
            return;
        }
        if (this.f14229e != null) {
            boolean z9 = this.f14194E;
            this.f14194E = false;
            CharSequence hint = editText.getHint();
            this.f14228d.setHint(this.f14229e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i6);
            } finally {
                this.f14228d.setHint(hint);
                this.f14194E = z9;
            }
        } else {
            viewStructure.setAutofillId(getAutofillId());
            onProvideAutofillStructure(viewStructure, i6);
            onProvideAutofillVirtualStructure(viewStructure, i6);
            FrameLayout frameLayout = this.f14225a;
            viewStructure.setChildCount(frameLayout.getChildCount());
            for (int i9 = 0; i9 < frameLayout.getChildCount(); i9++) {
                View childAt = frameLayout.getChildAt(i9);
                ViewStructure newChild = viewStructure.newChild(i9);
                childAt.dispatchProvideAutofillStructure(newChild, i6);
                if (childAt == this.f14228d) {
                    newChild.setHint(getHint());
                }
            }
        }
    }

    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f14217P0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f14217P0 = false;
    }

    public final void draw(Canvas canvas) {
        g gVar;
        int i6;
        Canvas canvas2 = canvas;
        super.draw(canvas);
        boolean z9 = this.f14190C;
        C1875b bVar = this.f14207K0;
        if (z9) {
            bVar.getClass();
            int save = canvas.save();
            if (bVar.f24402B != null) {
                RectF rectF = bVar.f24434e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = bVar.f24414N;
                    textPaint.setTextSize(bVar.f24407G);
                    float f9 = bVar.f24445p;
                    float f10 = bVar.f24446q;
                    float f11 = bVar.f24406F;
                    if (f11 != 1.0f) {
                        canvas2.scale(f11, f11, f9, f10);
                    }
                    if (bVar.f24433d0 <= 1 || bVar.f24403C) {
                        canvas2.translate(f9, f10);
                        bVar.f24424Y.draw(canvas2);
                    } else {
                        int alpha = textPaint.getAlpha();
                        canvas2.translate(bVar.f24445p - ((float) bVar.f24424Y.getLineStart(0)), f10);
                        float f12 = (float) alpha;
                        textPaint.setAlpha((int) (bVar.f24429b0 * f12));
                        int i9 = Build.VERSION.SDK_INT;
                        if (i9 >= 31) {
                            float f13 = bVar.f24408H;
                            float f14 = bVar.f24409I;
                            float f15 = bVar.f24410J;
                            int i10 = bVar.f24411K;
                            textPaint.setShadowLayer(f13, f14, f15, b.d(i10, (textPaint.getAlpha() * Color.alpha(i10)) / 255));
                        }
                        bVar.f24424Y.draw(canvas2);
                        textPaint.setAlpha((int) (bVar.f24427a0 * f12));
                        if (i9 >= 31) {
                            float f16 = bVar.f24408H;
                            float f17 = bVar.f24409I;
                            float f18 = bVar.f24410J;
                            int i11 = bVar.f24411K;
                            textPaint.setShadowLayer(f16, f17, f18, b.d(i11, (Color.alpha(i11) * textPaint.getAlpha()) / 255));
                        }
                        int lineBaseline = bVar.f24424Y.getLineBaseline(0);
                        CharSequence charSequence = bVar.f24431c0;
                        float f19 = (float) lineBaseline;
                        float f20 = f19;
                        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f19, textPaint);
                        if (i9 >= 31) {
                            textPaint.setShadowLayer(bVar.f24408H, bVar.f24409I, bVar.f24410J, bVar.f24411K);
                        }
                        String trim = bVar.f24431c0.toString().trim();
                        if (trim.endsWith("…")) {
                            i6 = 0;
                            trim = trim.substring(0, trim.length() - 1);
                        } else {
                            i6 = 0;
                        }
                        String str = trim;
                        textPaint.setAlpha(alpha);
                        canvas.drawText(str, 0, Math.min(bVar.f24424Y.getLineEnd(i6), str.length()), 0.0f, f20, textPaint);
                    }
                    canvas2.restoreToCount(save);
                }
            }
        }
        if (this.f14206K != null && (gVar = this.f14204J) != null) {
            gVar.draw(canvas2);
            if (this.f14228d.isFocused()) {
                Rect bounds = this.f14206K.getBounds();
                Rect bounds2 = this.f14204J.getBounds();
                float f21 = bVar.f24428b;
                int centerX = bounds2.centerX();
                bounds.left = C1041a.c(f21, centerX, bounds2.left);
                bounds.right = C1041a.c(f21, centerX, bounds2.right);
                this.f14206K.draw(canvas2);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.f14215O0
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 1
            r4.f14215O0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            y3.b r3 = r4.f14207K0
            if (r3 == 0) goto L_0x002f
            r3.f24412L = r1
            android.content.res.ColorStateList r1 = r3.f24440k
            if (r1 == 0) goto L_0x0020
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L_0x002a
        L_0x0020:
            android.content.res.ColorStateList r1 = r3.j
            if (r1 == 0) goto L_0x002f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L_0x002f
        L_0x002a:
            r3.h(r2)
            r1 = 1
            goto L_0x0030
        L_0x002f:
            r1 = 0
        L_0x0030:
            android.widget.EditText r3 = r4.f14228d
            if (r3 == 0) goto L_0x0045
            boolean r3 = androidx.core.view.ViewCompat.I(r4)
            if (r3 == 0) goto L_0x0041
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r0 = 0
        L_0x0042:
            r4.u(r0, r2)
        L_0x0045:
            r4.r()
            r4.x()
            if (r1 == 0) goto L_0x0050
            r4.invalidate()
        L_0x0050:
            r4.f14215O0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final boolean e() {
        if (!this.f14190C || TextUtils.isEmpty(this.f14192D) || !(this.f14196F instanceof h)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r7v0, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r8v0, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r9v0, types: [B8.g, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v3, types: [java.lang.Object, F3.k] */
    public final g f(boolean z9) {
        float f9;
        float f10;
        ColorStateList colorStateList;
        int i6;
        float dimensionPixelOffset = (float) getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
        if (z9) {
            f9 = dimensionPixelOffset;
        } else {
            f9 = 0.0f;
        }
        EditText editText = this.f14228d;
        if (editText instanceof v) {
            f10 = ((v) editText).getPopupElevation();
        } else {
            f10 = (float) getResources().getDimensionPixelOffset(R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        }
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        ? obj = new Object();
        ? obj2 = new Object();
        ? obj3 = new Object();
        ? obj4 = new Object();
        F3.e eVar = new F3.e(0);
        F3.e eVar2 = new F3.e(0);
        F3.e eVar3 = new F3.e(0);
        F3.e eVar4 = new F3.e(0);
        F3.a aVar = new F3.a(f9);
        F3.a aVar2 = new F3.a(f9);
        F3.a aVar3 = new F3.a(dimensionPixelOffset);
        F3.a aVar4 = new F3.a(dimensionPixelOffset);
        ? obj5 = new Object();
        obj5.f1243a = obj;
        obj5.f1244b = obj2;
        obj5.f1245c = obj3;
        obj5.f1246d = obj4;
        obj5.f1247e = aVar;
        obj5.f1248f = aVar2;
        obj5.f1249g = aVar4;
        obj5.f1250h = aVar3;
        obj5.f1251i = eVar;
        obj5.j = eVar2;
        obj5.f1252k = eVar3;
        obj5.f1253l = eVar4;
        EditText editText2 = this.f14228d;
        if (editText2 instanceof v) {
            colorStateList = ((v) editText2).getDropDownBackgroundTintList();
        } else {
            colorStateList = null;
        }
        Context context = getContext();
        if (colorStateList == null) {
            Paint paint = g.f1208w;
            TypedValue o5 = c.o(context, g.class.getSimpleName(), R.attr.colorSurface);
            int i9 = o5.resourceId;
            if (i9 != 0) {
                i6 = K.e.c(context, i9);
            } else {
                i6 = o5.data;
            }
            colorStateList = ColorStateList.valueOf(i6);
        }
        g gVar = new g();
        gVar.j(context);
        gVar.l(colorStateList);
        gVar.k(f10);
        gVar.setShapeAppearanceModel(obj5);
        f fVar = gVar.f1209a;
        if (fVar.f1197g == null) {
            fVar.f1197g = new Rect();
        }
        gVar.f1209a.f1197g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        gVar.invalidateSelf();
        return gVar;
    }

    public final int g(int i6, boolean z9) {
        int compoundPaddingLeft;
        if (!z9 && getPrefixText() != null) {
            compoundPaddingLeft = this.f14226b.a();
        } else if (!z9 || getSuffixText() == null) {
            compoundPaddingLeft = this.f14228d.getCompoundPaddingLeft();
        } else {
            compoundPaddingLeft = this.f14227c.c();
        }
        return compoundPaddingLeft + i6;
    }

    public int getBaseline() {
        EditText editText = this.f14228d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public g getBoxBackground() {
        int i6 = this.f14214O;
        if (i6 == 1 || i6 == 2) {
            return this.f14196F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f14222U;
    }

    public int getBoxBackgroundMode() {
        return this.f14214O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f14216P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean g5 = D.g(this);
        RectF rectF = this.f14240p0;
        if (g5) {
            return this.f14208L.f1250h.a(rectF);
        }
        return this.f14208L.f1249g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean g5 = D.g(this);
        RectF rectF = this.f14240p0;
        if (g5) {
            return this.f14208L.f1249g.a(rectF);
        }
        return this.f14208L.f1250h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean g5 = D.g(this);
        RectF rectF = this.f14240p0;
        if (g5) {
            return this.f14208L.f1247e.a(rectF);
        }
        return this.f14208L.f1248f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean g5 = D.g(this);
        RectF rectF = this.f14240p0;
        if (g5) {
            return this.f14208L.f1248f.a(rectF);
        }
        return this.f14208L.f1247e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f14189B0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f14191C0;
    }

    public int getBoxStrokeWidth() {
        return this.f14219R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f14220S;
    }

    public int getCounterMaxLength() {
        return this.f14235l;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (!this.f14234k || !this.f14236m || (appCompatTextView = this.f14238o) == null) {
            return null;
        }
        return appCompatTextView.getContentDescription();
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f14257z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f14255y;
    }

    public ColorStateList getCursorColor() {
        return this.f14186A;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f14188B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f14254x0;
    }

    public EditText getEditText() {
        return this.f14228d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f14227c.f3461g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f14227c.f3461g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f14227c.f3466m;
    }

    public int getEndIconMode() {
        return this.f14227c.f3463i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f14227c.f3467n;
    }

    public CheckableImageButton getEndIconView() {
        return this.f14227c.f3461g;
    }

    public CharSequence getError() {
        t tVar = this.j;
        if (tVar.f3503q) {
            return tVar.f3502p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.j.f3506t;
    }

    public CharSequence getErrorContentDescription() {
        return this.j.f3505s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.j.f3504r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f14227c.f3457c.getDrawable();
    }

    public CharSequence getHelperText() {
        t tVar = this.j;
        if (tVar.x) {
            return tVar.f3509w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.j.f3510y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.f14190C) {
            return this.f14192D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.f14207K0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        C1875b bVar = this.f14207K0;
        return bVar.e(bVar.f24440k);
    }

    public ColorStateList getHintTextColor() {
        return this.f14256y0;
    }

    public A getLengthCounter() {
        return this.f14237n;
    }

    public int getMaxEms() {
        return this.f14231g;
    }

    public int getMaxWidth() {
        return this.f14233i;
    }

    public int getMinEms() {
        return this.f14230f;
    }

    public int getMinWidth() {
        return this.f14232h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f14227c.f3461g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f14227c.f3461g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f14245s) {
            return this.f14243r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f14251v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f14249u;
    }

    public CharSequence getPrefixText() {
        return this.f14226b.f3527c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f14226b.f3526b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f14226b.f3526b;
    }

    public k getShapeAppearanceModel() {
        return this.f14208L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f14226b.f3528d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f14226b.f3528d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f14226b.f3531g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f14226b.f3532h;
    }

    public CharSequence getSuffixText() {
        return this.f14227c.f3469p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f14227c.f3470q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f14227c.f3470q;
    }

    public Typeface getTypeface() {
        return this.f14242q0;
    }

    public final int h(int i6, boolean z9) {
        int compoundPaddingRight;
        if (!z9 && getSuffixText() != null) {
            compoundPaddingRight = this.f14227c.c();
        } else if (!z9 || getPrefixText() == null) {
            compoundPaddingRight = this.f14228d.getCompoundPaddingRight();
        } else {
            compoundPaddingRight = this.f14226b.a();
        }
        return i6 - compoundPaddingRight;
    }

    /* JADX WARNING: type inference failed for: r0v37, types: [K3.h, F3.g] */
    public final void i() {
        int i6 = this.f14214O;
        if (i6 == 0) {
            this.f14196F = null;
            this.f14204J = null;
            this.f14206K = null;
        } else if (i6 == 1) {
            this.f14196F = new g(this.f14208L);
            this.f14204J = new g();
            this.f14206K = new g();
        } else if (i6 == 2) {
            if (!this.f14190C || (this.f14196F instanceof h)) {
                this.f14196F = new g(this.f14208L);
            } else {
                k kVar = this.f14208L;
                int i9 = h.f3431y;
                if (kVar == null) {
                    kVar = new k();
                }
                K3.f fVar = new K3.f(kVar, new RectF());
                ? gVar = new g((f) fVar);
                gVar.x = fVar;
                this.f14196F = gVar;
            }
            this.f14204J = null;
            this.f14206K = null;
        } else {
            throw new IllegalArgumentException(A1.c.l(new StringBuilder(), this.f14214O, " is illegal; only @BoxBackgroundMode constants are supported."));
        }
        s();
        x();
        if (this.f14214O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.f14216P = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (d.s(getContext())) {
                this.f14216P = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f14228d != null && this.f14214O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f14228d;
                ViewCompat.n0(editText, ViewCompat.x(editText), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), ViewCompat.w(this.f14228d), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (d.s(getContext())) {
                EditText editText2 = this.f14228d;
                ViewCompat.n0(editText2, ViewCompat.x(editText2), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), ViewCompat.w(this.f14228d), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.f14214O != 0) {
            t();
        }
        EditText editText3 = this.f14228d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.f14214O;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j() {
        /*
            r12 = this;
            boolean r0 = r12.e()
            if (r0 != 0) goto L_0x0007
            return
        L_0x0007:
            android.widget.EditText r0 = r12.f14228d
            int r0 = r0.getWidth()
            android.widget.EditText r1 = r12.f14228d
            int r1 = r1.getGravity()
            y3.b r2 = r12.f14207K0
            java.lang.CharSequence r3 = r2.f24401A
            boolean r3 = r2.b(r3)
            r2.f24403C = r3
            r4 = 5
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = 8388613(0x800005, float:1.175495E-38)
            r7 = 1
            r8 = 17
            android.graphics.Rect r9 = r2.f24432d
            if (r1 == r8) goto L_0x004f
            r10 = r1 & 7
            if (r10 != r7) goto L_0x002f
            goto L_0x004f
        L_0x002f:
            r10 = r1 & r6
            if (r10 == r6) goto L_0x0044
            r10 = r1 & 5
            if (r10 != r4) goto L_0x0038
            goto L_0x0044
        L_0x0038:
            if (r3 == 0) goto L_0x0040
            int r3 = r9.right
            float r3 = (float) r3
            float r10 = r2.f24425Z
            goto L_0x0054
        L_0x0040:
            int r3 = r9.left
        L_0x0042:
            float r3 = (float) r3
            goto L_0x0055
        L_0x0044:
            if (r3 == 0) goto L_0x0049
            int r3 = r9.left
            goto L_0x0042
        L_0x0049:
            int r3 = r9.right
            float r3 = (float) r3
            float r10 = r2.f24425Z
            goto L_0x0054
        L_0x004f:
            float r3 = (float) r0
            float r3 = r3 / r5
            float r10 = r2.f24425Z
            float r10 = r10 / r5
        L_0x0054:
            float r3 = r3 - r10
        L_0x0055:
            int r10 = r9.left
            float r10 = (float) r10
            float r3 = java.lang.Math.max(r3, r10)
            android.graphics.RectF r10 = r12.f14240p0
            r10.left = r3
            int r11 = r9.top
            float r11 = (float) r11
            r10.top = r11
            if (r1 == r8) goto L_0x008d
            r8 = r1 & 7
            if (r8 != r7) goto L_0x006c
            goto L_0x008d
        L_0x006c:
            r0 = r1 & r6
            if (r0 == r6) goto L_0x0081
            r0 = r1 & 5
            if (r0 != r4) goto L_0x0075
            goto L_0x0081
        L_0x0075:
            boolean r0 = r2.f24403C
            if (r0 == 0) goto L_0x007d
            int r0 = r9.right
        L_0x007b:
            float r0 = (float) r0
            goto L_0x0093
        L_0x007d:
            float r0 = r2.f24425Z
            float r0 = r0 + r3
            goto L_0x0093
        L_0x0081:
            boolean r0 = r2.f24403C
            if (r0 == 0) goto L_0x008a
            float r0 = r2.f24425Z
            float r3 = r3 + r0
            r0 = r3
            goto L_0x0093
        L_0x008a:
            int r0 = r9.right
            goto L_0x007b
        L_0x008d:
            float r0 = (float) r0
            float r0 = r0 / r5
            float r1 = r2.f24425Z
            float r1 = r1 / r5
            float r0 = r0 + r1
        L_0x0093:
            int r1 = r9.right
            float r1 = (float) r1
            float r0 = java.lang.Math.min(r0, r1)
            r10.right = r0
            int r0 = r9.top
            float r0 = (float) r0
            float r1 = r2.d()
            float r1 = r1 + r0
            r10.bottom = r1
            float r0 = r10.width()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x00f0
            float r0 = r10.height()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L_0x00b8
            goto L_0x00f0
        L_0x00b8:
            float r0 = r10.left
            int r1 = r12.f14212N
            float r1 = (float) r1
            float r0 = r0 - r1
            r10.left = r0
            float r0 = r10.right
            float r0 = r0 + r1
            r10.right = r0
            int r0 = r12.getPaddingLeft()
            int r0 = -r0
            float r0 = (float) r0
            int r1 = r12.getPaddingTop()
            int r1 = -r1
            float r1 = (float) r1
            float r2 = r10.height()
            float r2 = r2 / r5
            float r1 = r1 - r2
            int r2 = r12.Q
            float r2 = (float) r2
            float r1 = r1 + r2
            r10.offset(r0, r1)
            F3.g r0 = r12.f14196F
            K3.h r0 = (K3.h) r0
            r0.getClass()
            float r1 = r10.left
            float r2 = r10.top
            float r3 = r10.right
            float r4 = r10.bottom
            r0.s(r1, r2, r3, r4)
        L_0x00f0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.j():void");
    }

    public final void l(AppCompatTextView appCompatTextView, int i6) {
        try {
            Y.k.o(appCompatTextView, i6);
            if (Build.VERSION.SDK_INT < 23 || appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        Y.k.o(appCompatTextView, 2131886510);
        appCompatTextView.setTextColor(K.e.c(getContext(), R.color.design_error));
    }

    public final boolean m() {
        t tVar = this.j;
        if (tVar.f3501o != 1 || tVar.f3504r == null || TextUtils.isEmpty(tVar.f3502p)) {
            return false;
        }
        return true;
    }

    public final void n(Editable editable) {
        int i6;
        boolean z9;
        int i9;
        T.b bVar;
        ((C4.g) this.f14237n).getClass();
        if (editable != null) {
            i6 = editable.length();
        } else {
            i6 = 0;
        }
        boolean z10 = this.f14236m;
        int i10 = this.f14235l;
        String str = null;
        if (i10 == -1) {
            this.f14238o.setText(String.valueOf(i6));
            this.f14238o.setContentDescription((CharSequence) null);
            this.f14236m = false;
        } else {
            if (i6 > i10) {
                z9 = true;
            } else {
                z9 = false;
            }
            this.f14236m = z9;
            Context context = getContext();
            AppCompatTextView appCompatTextView = this.f14238o;
            int i11 = this.f14235l;
            if (this.f14236m) {
                i9 = R.string.character_counter_overflowed_content_description;
            } else {
                i9 = R.string.character_counter_content_description;
            }
            appCompatTextView.setContentDescription(context.getString(i9, new Object[]{Integer.valueOf(i6), Integer.valueOf(i11)}));
            if (z10 != this.f14236m) {
                o();
            }
            String str2 = T.b.f5405b;
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                bVar = T.b.f5408e;
            } else {
                bVar = T.b.f5407d;
            }
            AppCompatTextView appCompatTextView2 = this.f14238o;
            String string = getContext().getString(R.string.character_counter_pattern, new Object[]{Integer.valueOf(i6), Integer.valueOf(this.f14235l)});
            if (string == null) {
                bVar.getClass();
            } else {
                bVar.getClass();
                C c9 = T.f.f5411a;
                str = bVar.c(string).toString();
            }
            appCompatTextView2.setText(str);
        }
        if (this.f14228d != null && z10 != this.f14236m) {
            u(false, false);
            x();
            r();
        }
    }

    public final void o() {
        int i6;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f14238o;
        if (appCompatTextView != null) {
            if (this.f14236m) {
                i6 = this.f14239p;
            } else {
                i6 = this.f14241q;
            }
            l(appCompatTextView, i6);
            if (!this.f14236m && (colorStateList2 = this.f14255y) != null) {
                this.f14238o.setTextColor(colorStateList2);
            }
            if (this.f14236m && (colorStateList = this.f14257z) != null) {
                this.f14238o.setTextColor(colorStateList);
            }
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f14207K0.g(configuration);
    }

    public final void onGlobalLayout() {
        int max;
        p pVar = this.f14227c;
        pVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z9 = false;
        this.f14218Q0 = false;
        if (this.f14228d != null && this.f14228d.getMeasuredHeight() < (max = Math.max(pVar.getMeasuredHeight(), this.f14226b.getMeasuredHeight()))) {
            this.f14228d.setMinimumHeight(max);
            z9 = true;
        }
        boolean q5 = q();
        if (z9 || q5) {
            this.f14228d.post(new u((Object) this, 8));
        }
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        int i12;
        int i13;
        super.onLayout(z9, i6, i9, i10, i11);
        EditText editText = this.f14228d;
        if (editText != null) {
            ThreadLocal threadLocal = C1876c.f24455a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.f14223V;
            rect.set(0, 0, width, height);
            ThreadLocal threadLocal2 = C1876c.f24455a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            C1876c.a(this, editText, matrix);
            ThreadLocal threadLocal3 = C1876c.f24456b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            g gVar = this.f14204J;
            if (gVar != null) {
                int i14 = rect.bottom;
                gVar.setBounds(rect.left, i14 - this.f14219R, rect.right, i14);
            }
            g gVar2 = this.f14206K;
            if (gVar2 != null) {
                int i15 = rect.bottom;
                gVar2.setBounds(rect.left, i15 - this.f14220S, rect.right, i15);
            }
            if (this.f14190C) {
                float textSize = this.f14228d.getTextSize();
                C1875b bVar = this.f14207K0;
                if (bVar.f24438h != textSize) {
                    bVar.f24438h = textSize;
                    bVar.h(false);
                }
                int gravity = this.f14228d.getGravity();
                int i16 = (gravity & -113) | 48;
                if (bVar.f24437g != i16) {
                    bVar.f24437g = i16;
                    bVar.h(false);
                }
                if (bVar.f24435f != gravity) {
                    bVar.f24435f = gravity;
                    bVar.h(false);
                }
                if (this.f14228d != null) {
                    boolean g5 = D.g(this);
                    int i17 = rect.bottom;
                    Rect rect2 = this.f14224W;
                    rect2.bottom = i17;
                    int i18 = this.f14214O;
                    if (i18 == 1) {
                        rect2.left = g(rect.left, g5);
                        rect2.top = rect.top + this.f14216P;
                        rect2.right = h(rect.right, g5);
                    } else if (i18 != 2) {
                        rect2.left = g(rect.left, g5);
                        rect2.top = getPaddingTop();
                        rect2.right = h(rect.right, g5);
                    } else {
                        rect2.left = this.f14228d.getPaddingLeft() + rect.left;
                        rect2.top = rect.top - c();
                        rect2.right = rect.right - this.f14228d.getPaddingRight();
                    }
                    int i19 = rect2.left;
                    int i20 = rect2.top;
                    int i21 = rect2.right;
                    int i22 = rect2.bottom;
                    Rect rect3 = bVar.f24432d;
                    if (!(rect3.left == i19 && rect3.top == i20 && rect3.right == i21 && rect3.bottom == i22)) {
                        rect3.set(i19, i20, i21, i22);
                        bVar.f24413M = true;
                    }
                    if (this.f14228d != null) {
                        TextPaint textPaint = bVar.f24415O;
                        textPaint.setTextSize(bVar.f24438h);
                        textPaint.setTypeface(bVar.f24450u);
                        textPaint.setLetterSpacing(bVar.f24422W);
                        float f9 = -textPaint.ascent();
                        rect2.left = this.f14228d.getCompoundPaddingLeft() + rect.left;
                        if (this.f14214O != 1 || this.f14228d.getMinLines() > 1) {
                            i12 = rect.top + this.f14228d.getCompoundPaddingTop();
                        } else {
                            i12 = (int) (((float) rect.centerY()) - (f9 / 2.0f));
                        }
                        rect2.top = i12;
                        rect2.right = rect.right - this.f14228d.getCompoundPaddingRight();
                        if (this.f14214O != 1 || this.f14228d.getMinLines() > 1) {
                            i13 = rect.bottom - this.f14228d.getCompoundPaddingBottom();
                        } else {
                            i13 = (int) (((float) rect2.top) + f9);
                        }
                        rect2.bottom = i13;
                        int i23 = rect2.left;
                        int i24 = rect2.top;
                        int i25 = rect2.right;
                        Rect rect4 = bVar.f24430c;
                        if (!(rect4.left == i23 && rect4.top == i24 && rect4.right == i25 && rect4.bottom == i13)) {
                            rect4.set(i23, i24, i25, i13);
                            bVar.f24413M = true;
                        }
                        bVar.h(false);
                        if (e() && !this.f14205J0) {
                            j();
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException();
                }
                throw new IllegalStateException();
            }
        }
    }

    public final void onMeasure(int i6, int i9) {
        EditText editText;
        super.onMeasure(i6, i9);
        boolean z9 = this.f14218Q0;
        p pVar = this.f14227c;
        if (!z9) {
            pVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f14218Q0 = true;
        }
        if (!(this.f14247t == null || (editText = this.f14228d) == null)) {
            this.f14247t.setGravity(editText.getGravity());
            this.f14247t.setPadding(this.f14228d.getCompoundPaddingLeft(), this.f14228d.getCompoundPaddingTop(), this.f14228d.getCompoundPaddingRight(), this.f14228d.getCompoundPaddingBottom());
        }
        pVar.m();
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof B)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        B b9 = (B) parcelable;
        super.onRestoreInstanceState(b9.f7980a);
        setError(b9.f3413c);
        if (b9.f3414d) {
            post(new E2.e((Object) this, 8));
        }
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [java.lang.Object, F3.k] */
    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        boolean z9 = true;
        if (i6 != 1) {
            z9 = false;
        }
        if (z9 != this.f14210M) {
            F3.c cVar = this.f14208L.f1247e;
            RectF rectF = this.f14240p0;
            float a3 = cVar.a(rectF);
            float a7 = this.f14208L.f1248f.a(rectF);
            float a9 = this.f14208L.f1250h.a(rectF);
            float a10 = this.f14208L.f1249g.a(rectF);
            k kVar = this.f14208L;
            B8.g gVar = kVar.f1243a;
            B8.g gVar2 = kVar.f1244b;
            B8.g gVar3 = kVar.f1246d;
            B8.g gVar4 = kVar.f1245c;
            F3.e eVar = new F3.e(0);
            F3.e eVar2 = new F3.e(0);
            F3.e eVar3 = new F3.e(0);
            F3.e eVar4 = new F3.e(0);
            j.b(gVar2);
            j.b(gVar);
            j.b(gVar4);
            j.b(gVar3);
            F3.a aVar = new F3.a(a7);
            F3.a aVar2 = new F3.a(a3);
            F3.a aVar3 = new F3.a(a10);
            F3.a aVar4 = new F3.a(a9);
            ? obj = new Object();
            obj.f1243a = gVar2;
            obj.f1244b = gVar;
            obj.f1245c = gVar3;
            obj.f1246d = gVar4;
            obj.f1247e = aVar;
            obj.f1248f = aVar2;
            obj.f1249g = aVar4;
            obj.f1250h = aVar3;
            obj.f1251i = eVar;
            obj.j = eVar2;
            obj.f1252k = eVar3;
            obj.f1253l = eVar4;
            this.f14210M = z9;
            setShapeAppearanceModel(obj);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, K3.B, b0.b] */
    public final Parcelable onSaveInstanceState() {
        boolean z9;
        ? bVar = new C0330b(super.onSaveInstanceState());
        if (m()) {
            bVar.f3413c = getError();
        }
        p pVar = this.f14227c;
        if (pVar.f3463i == 0 || !pVar.f3461g.f14081d) {
            z9 = false;
        } else {
            z9 = true;
        }
        bVar.f3414d = z9;
        return bVar;
    }

    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f14186A;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue m4 = c.m(context, R.attr.colorControlActivated);
            if (m4 != null) {
                int i6 = m4.resourceId;
                if (i6 != 0) {
                    colorStateList2 = K.e.d(context, i6);
                } else {
                    int i9 = m4.data;
                    if (i9 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i9);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.f14228d;
        if (editText != null && editText.getTextCursorDrawable() != null) {
            Drawable mutate = d.H(this.f14228d.getTextCursorDrawable()).mutate();
            if ((m() || (this.f14238o != null && this.f14236m)) && (colorStateList = this.f14188B) != null) {
                colorStateList2 = colorStateList;
            }
            mutate.setTintList(colorStateList2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0110  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q() {
        /*
            r10 = this;
            android.widget.EditText r0 = r10.f14228d
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            android.graphics.drawable.Drawable r0 = r10.getStartIconDrawable()
            r2 = 0
            r3 = 2
            r4 = 3
            r5 = 1
            if (r0 != 0) goto L_0x0020
            java.lang.CharSequence r0 = r10.getPrefixText()
            if (r0 == 0) goto L_0x005f
            android.widget.TextView r0 = r10.getPrefixTextView()
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x005f
        L_0x0020:
            K3.x r0 = r10.f14226b
            int r6 = r0.getMeasuredWidth()
            if (r6 <= 0) goto L_0x005f
            int r0 = r0.getMeasuredWidth()
            android.widget.EditText r6 = r10.f14228d
            int r6 = r6.getPaddingLeft()
            int r0 = r0 - r6
            android.graphics.drawable.ColorDrawable r6 = r10.f14244r0
            if (r6 == 0) goto L_0x003b
            int r6 = r10.f14246s0
            if (r6 == r0) goto L_0x0047
        L_0x003b:
            android.graphics.drawable.ColorDrawable r6 = new android.graphics.drawable.ColorDrawable
            r6.<init>()
            r10.f14244r0 = r6
            r10.f14246s0 = r0
            r6.setBounds(r1, r1, r0, r5)
        L_0x0047:
            android.widget.EditText r0 = r10.f14228d
            android.graphics.drawable.Drawable[] r0 = Y.k.a(r0)
            r6 = r0[r1]
            android.graphics.drawable.ColorDrawable r7 = r10.f14244r0
            if (r6 == r7) goto L_0x0078
            android.widget.EditText r6 = r10.f14228d
            r8 = r0[r5]
            r9 = r0[r3]
            r0 = r0[r4]
            Y.k.j(r6, r7, r8, r9, r0)
            goto L_0x0076
        L_0x005f:
            android.graphics.drawable.ColorDrawable r0 = r10.f14244r0
            if (r0 == 0) goto L_0x0078
            android.widget.EditText r0 = r10.f14228d
            android.graphics.drawable.Drawable[] r0 = Y.k.a(r0)
            android.widget.EditText r6 = r10.f14228d
            r7 = r0[r5]
            r8 = r0[r3]
            r0 = r0[r4]
            Y.k.j(r6, r2, r7, r8, r0)
            r10.f14244r0 = r2
        L_0x0076:
            r0 = 1
            goto L_0x0079
        L_0x0078:
            r0 = 0
        L_0x0079:
            K3.p r6 = r10.f14227c
            boolean r7 = r6.e()
            if (r7 != 0) goto L_0x008f
            int r7 = r6.f3463i
            if (r7 == 0) goto L_0x008b
            boolean r7 = r6.d()
            if (r7 != 0) goto L_0x008f
        L_0x008b:
            java.lang.CharSequence r7 = r6.f3469p
            if (r7 == 0) goto L_0x0110
        L_0x008f:
            int r7 = r6.getMeasuredWidth()
            if (r7 <= 0) goto L_0x0110
            androidx.appcompat.widget.AppCompatTextView r7 = r6.f3470q
            int r7 = r7.getMeasuredWidth()
            android.widget.EditText r8 = r10.f14228d
            int r8 = r8.getPaddingRight()
            int r7 = r7 - r8
            boolean r8 = r6.e()
            if (r8 == 0) goto L_0x00ab
            com.google.android.material.internal.CheckableImageButton r2 = r6.f3457c
            goto L_0x00b7
        L_0x00ab:
            int r8 = r6.f3463i
            if (r8 == 0) goto L_0x00b7
            boolean r8 = r6.d()
            if (r8 == 0) goto L_0x00b7
            com.google.android.material.internal.CheckableImageButton r2 = r6.f3461g
        L_0x00b7:
            if (r2 == 0) goto L_0x00ca
            int r6 = r2.getMeasuredWidth()
            int r6 = r6 + r7
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            int r2 = r2.getMarginStart()
            int r7 = r2 + r6
        L_0x00ca:
            android.widget.EditText r2 = r10.f14228d
            android.graphics.drawable.Drawable[] r2 = Y.k.a(r2)
            android.graphics.drawable.ColorDrawable r6 = r10.f14250u0
            if (r6 == 0) goto L_0x00eb
            int r8 = r10.v0
            if (r8 == r7) goto L_0x00eb
            r10.v0 = r7
            r6.setBounds(r1, r1, r7, r5)
            android.widget.EditText r0 = r10.f14228d
            r1 = r2[r1]
            r3 = r2[r5]
            android.graphics.drawable.ColorDrawable r6 = r10.f14250u0
            r2 = r2[r4]
            Y.k.j(r0, r1, r3, r6, r2)
            goto L_0x010e
        L_0x00eb:
            if (r6 != 0) goto L_0x00f9
            android.graphics.drawable.ColorDrawable r6 = new android.graphics.drawable.ColorDrawable
            r6.<init>()
            r10.f14250u0 = r6
            r10.v0 = r7
            r6.setBounds(r1, r1, r7, r5)
        L_0x00f9:
            r3 = r2[r3]
            android.graphics.drawable.ColorDrawable r6 = r10.f14250u0
            if (r3 == r6) goto L_0x010d
            r10.f14253w0 = r3
            android.widget.EditText r0 = r10.f14228d
            r1 = r2[r1]
            r3 = r2[r5]
            r2 = r2[r4]
            Y.k.j(r0, r1, r3, r6, r2)
            goto L_0x010e
        L_0x010d:
            r5 = r0
        L_0x010e:
            r0 = r5
            goto L_0x0132
        L_0x0110:
            android.graphics.drawable.ColorDrawable r6 = r10.f14250u0
            if (r6 == 0) goto L_0x0132
            android.widget.EditText r6 = r10.f14228d
            android.graphics.drawable.Drawable[] r6 = Y.k.a(r6)
            r3 = r6[r3]
            android.graphics.drawable.ColorDrawable r7 = r10.f14250u0
            if (r3 != r7) goto L_0x012e
            android.widget.EditText r0 = r10.f14228d
            r1 = r6[r1]
            r3 = r6[r5]
            android.graphics.drawable.Drawable r7 = r10.f14253w0
            r4 = r6[r4]
            Y.k.j(r0, r1, r3, r7, r4)
            goto L_0x012f
        L_0x012e:
            r5 = r0
        L_0x012f:
            r10.f14250u0 = r2
            goto L_0x010e
        L_0x0132:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.q():boolean");
    }

    public final void r() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.f14228d;
        if (editText != null && this.f14214O == 0 && (background = editText.getBackground()) != null) {
            int[] iArr = C1524f0.f21788a;
            Drawable mutate = background.mutate();
            if (m()) {
                mutate.setColorFilter(r.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
            } else if (!this.f14236m || (appCompatTextView = this.f14238o) == null) {
                d.g(mutate);
                this.f14228d.refreshDrawableState();
            } else {
                mutate.setColorFilter(r.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    public final void s() {
        EditText editText = this.f14228d;
        if (editText != null && this.f14196F != null) {
            if ((this.f14202I || editText.getBackground() == null) && this.f14214O != 0) {
                ViewCompat.f0(this.f14228d, getEditTextBoxBackground());
                this.f14202I = true;
            }
        }
    }

    public void setBoxBackgroundColor(int i6) {
        if (this.f14222U != i6) {
            this.f14222U = i6;
            this.f14193D0 = i6;
            this.f14197F0 = i6;
            this.f14199G0 = i6;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i6) {
        setBoxBackgroundColor(K.e.c(getContext(), i6));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f14193D0 = defaultColor;
        this.f14222U = defaultColor;
        this.f14195E0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f14197F0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f14199G0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i6) {
        if (i6 != this.f14214O) {
            this.f14214O = i6;
            if (this.f14228d != null) {
                i();
            }
        }
    }

    public void setBoxCollapsedPaddingTop(int i6) {
        this.f14216P = i6;
    }

    public void setBoxCornerFamily(int i6) {
        j f9 = this.f14208L.f();
        F3.c cVar = this.f14208L.f1247e;
        B8.g c9 = i0.c(i6);
        f9.f1231a = c9;
        j.b(c9);
        f9.f1235e = cVar;
        F3.c cVar2 = this.f14208L.f1248f;
        B8.g c10 = i0.c(i6);
        f9.f1232b = c10;
        j.b(c10);
        f9.f1236f = cVar2;
        F3.c cVar3 = this.f14208L.f1250h;
        B8.g c11 = i0.c(i6);
        f9.f1234d = c11;
        j.b(c11);
        f9.f1238h = cVar3;
        F3.c cVar4 = this.f14208L.f1249g;
        B8.g c12 = i0.c(i6);
        f9.f1233c = c12;
        j.b(c12);
        f9.f1237g = cVar4;
        this.f14208L = f9.a();
        b();
    }

    public void setBoxStrokeColor(int i6) {
        if (this.f14189B0 != i6) {
            this.f14189B0 = i6;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.z0 = colorStateList.getDefaultColor();
            this.f14201H0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f14187A0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            this.f14189B0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else if (this.f14189B0 != colorStateList.getDefaultColor()) {
            this.f14189B0 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f14191C0 != colorStateList) {
            this.f14191C0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i6) {
        this.f14219R = i6;
        x();
    }

    public void setBoxStrokeWidthFocused(int i6) {
        this.f14220S = i6;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i6) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i6));
    }

    public void setBoxStrokeWidthResource(int i6) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i6));
    }

    public void setCounterEnabled(boolean z9) {
        if (this.f14234k != z9) {
            Editable editable = null;
            t tVar = this.j;
            if (z9) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null);
                this.f14238o = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_counter);
                Typeface typeface = this.f14242q0;
                if (typeface != null) {
                    this.f14238o.setTypeface(typeface);
                }
                this.f14238o.setMaxLines(1);
                tVar.a(this.f14238o, 2);
                ((ViewGroup.MarginLayoutParams) this.f14238o.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f14238o != null) {
                    EditText editText = this.f14228d;
                    if (editText != null) {
                        editable = editText.getText();
                    }
                    n(editable);
                }
            } else {
                tVar.g(this.f14238o, 2);
                this.f14238o = null;
            }
            this.f14234k = z9;
        }
    }

    public void setCounterMaxLength(int i6) {
        Editable editable;
        if (this.f14235l != i6) {
            if (i6 > 0) {
                this.f14235l = i6;
            } else {
                this.f14235l = -1;
            }
            if (this.f14234k && this.f14238o != null) {
                EditText editText = this.f14228d;
                if (editText == null) {
                    editable = null;
                } else {
                    editable = editText.getText();
                }
                n(editable);
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i6) {
        if (this.f14239p != i6) {
            this.f14239p = i6;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f14257z != colorStateList) {
            this.f14257z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i6) {
        if (this.f14241q != i6) {
            this.f14241q = i6;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f14255y != colorStateList) {
            this.f14255y = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f14186A != colorStateList) {
            this.f14186A = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f14188B != colorStateList) {
            this.f14188B = colorStateList;
            if (m() || (this.f14238o != null && this.f14236m)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f14254x0 = colorStateList;
        this.f14256y0 = colorStateList;
        if (this.f14228d != null) {
            u(false, false);
        }
    }

    public void setEnabled(boolean z9) {
        k(this, z9);
        super.setEnabled(z9);
    }

    public void setEndIconActivated(boolean z9) {
        this.f14227c.f3461g.setActivated(z9);
    }

    public void setEndIconCheckable(boolean z9) {
        this.f14227c.f3461g.setCheckable(z9);
    }

    public void setEndIconContentDescription(int i6) {
        p pVar = this.f14227c;
        CharSequence text = i6 != 0 ? pVar.getResources().getText(i6) : null;
        CheckableImageButton checkableImageButton = pVar.f3461g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i6) {
        p pVar = this.f14227c;
        Drawable n5 = i6 != 0 ? C1807a.n(pVar.getContext(), i6) : null;
        CheckableImageButton checkableImageButton = pVar.f3461g;
        checkableImageButton.setImageDrawable(n5);
        if (n5 != null) {
            ColorStateList colorStateList = pVar.f3464k;
            PorterDuff.Mode mode = pVar.f3465l;
            TextInputLayout textInputLayout = pVar.f3455a;
            B8.g.b(textInputLayout, checkableImageButton, colorStateList, mode);
            B8.g.q(textInputLayout, checkableImageButton, pVar.f3464k);
        }
    }

    public void setEndIconMinSize(int i6) {
        p pVar = this.f14227c;
        if (i6 < 0) {
            pVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        } else if (i6 != pVar.f3466m) {
            pVar.f3466m = i6;
            CheckableImageButton checkableImageButton = pVar.f3461g;
            checkableImageButton.setMinimumWidth(i6);
            checkableImageButton.setMinimumHeight(i6);
            CheckableImageButton checkableImageButton2 = pVar.f3457c;
            checkableImageButton2.setMinimumWidth(i6);
            checkableImageButton2.setMinimumHeight(i6);
        }
    }

    public void setEndIconMode(int i6) {
        this.f14227c.g(i6);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        p pVar = this.f14227c;
        View.OnLongClickListener onLongClickListener = pVar.f3468o;
        CheckableImageButton checkableImageButton = pVar.f3461g;
        checkableImageButton.setOnClickListener(onClickListener);
        B8.g.s(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        p pVar = this.f14227c;
        pVar.f3468o = onLongClickListener;
        CheckableImageButton checkableImageButton = pVar.f3461g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        B8.g.s(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        p pVar = this.f14227c;
        pVar.f3467n = scaleType;
        pVar.f3461g.setScaleType(scaleType);
        pVar.f3457c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        p pVar = this.f14227c;
        if (pVar.f3464k != colorStateList) {
            pVar.f3464k = colorStateList;
            B8.g.b(pVar.f3455a, pVar.f3461g, colorStateList, pVar.f3465l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        p pVar = this.f14227c;
        if (pVar.f3465l != mode) {
            pVar.f3465l = mode;
            B8.g.b(pVar.f3455a, pVar.f3461g, pVar.f3464k, mode);
        }
    }

    public void setEndIconVisible(boolean z9) {
        this.f14227c.h(z9);
    }

    public void setError(CharSequence charSequence) {
        t tVar = this.j;
        if (!tVar.f3503q) {
            if (!TextUtils.isEmpty(charSequence)) {
                setErrorEnabled(true);
            } else {
                return;
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            tVar.c();
            tVar.f3502p = charSequence;
            tVar.f3504r.setText(charSequence);
            int i6 = tVar.f3500n;
            if (i6 != 1) {
                tVar.f3501o = 1;
            }
            tVar.i(i6, tVar.f3501o, tVar.h(tVar.f3504r, charSequence));
            return;
        }
        tVar.f();
    }

    public void setErrorAccessibilityLiveRegion(int i6) {
        t tVar = this.j;
        tVar.f3506t = i6;
        AppCompatTextView appCompatTextView = tVar.f3504r;
        if (appCompatTextView != null) {
            ViewCompat.d0(appCompatTextView, i6);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        t tVar = this.j;
        tVar.f3505s = charSequence;
        AppCompatTextView appCompatTextView = tVar.f3504r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z9) {
        t tVar = this.j;
        if (tVar.f3503q != z9) {
            tVar.c();
            TextInputLayout textInputLayout = tVar.f3495h;
            if (z9) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(tVar.f3494g, (AttributeSet) null);
                tVar.f3504r = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_error);
                tVar.f3504r.setTextAlignment(5);
                Typeface typeface = tVar.f3487B;
                if (typeface != null) {
                    tVar.f3504r.setTypeface(typeface);
                }
                int i6 = tVar.f3507u;
                tVar.f3507u = i6;
                AppCompatTextView appCompatTextView2 = tVar.f3504r;
                if (appCompatTextView2 != null) {
                    textInputLayout.l(appCompatTextView2, i6);
                }
                ColorStateList colorStateList = tVar.f3508v;
                tVar.f3508v = colorStateList;
                AppCompatTextView appCompatTextView3 = tVar.f3504r;
                if (!(appCompatTextView3 == null || colorStateList == null)) {
                    appCompatTextView3.setTextColor(colorStateList);
                }
                CharSequence charSequence = tVar.f3505s;
                tVar.f3505s = charSequence;
                AppCompatTextView appCompatTextView4 = tVar.f3504r;
                if (appCompatTextView4 != null) {
                    appCompatTextView4.setContentDescription(charSequence);
                }
                int i9 = tVar.f3506t;
                tVar.f3506t = i9;
                AppCompatTextView appCompatTextView5 = tVar.f3504r;
                if (appCompatTextView5 != null) {
                    ViewCompat.d0(appCompatTextView5, i9);
                }
                tVar.f3504r.setVisibility(4);
                tVar.a(tVar.f3504r, 0);
            } else {
                tVar.f();
                tVar.g(tVar.f3504r, 0);
                tVar.f3504r = null;
                textInputLayout.r();
                textInputLayout.x();
            }
            tVar.f3503q = z9;
        }
    }

    public void setErrorIconDrawable(int i6) {
        p pVar = this.f14227c;
        pVar.i(i6 != 0 ? C1807a.n(pVar.getContext(), i6) : null);
        B8.g.q(pVar.f3455a, pVar.f3457c, pVar.f3458d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        p pVar = this.f14227c;
        CheckableImageButton checkableImageButton = pVar.f3457c;
        View.OnLongClickListener onLongClickListener = pVar.f3460f;
        checkableImageButton.setOnClickListener(onClickListener);
        B8.g.s(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        p pVar = this.f14227c;
        pVar.f3460f = onLongClickListener;
        CheckableImageButton checkableImageButton = pVar.f3457c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        B8.g.s(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        p pVar = this.f14227c;
        if (pVar.f3458d != colorStateList) {
            pVar.f3458d = colorStateList;
            B8.g.b(pVar.f3455a, pVar.f3457c, colorStateList, pVar.f3459e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        p pVar = this.f14227c;
        if (pVar.f3459e != mode) {
            pVar.f3459e = mode;
            B8.g.b(pVar.f3455a, pVar.f3457c, pVar.f3458d, mode);
        }
    }

    public void setErrorTextAppearance(int i6) {
        t tVar = this.j;
        tVar.f3507u = i6;
        AppCompatTextView appCompatTextView = tVar.f3504r;
        if (appCompatTextView != null) {
            tVar.f3495h.l(appCompatTextView, i6);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        t tVar = this.j;
        tVar.f3508v = colorStateList;
        AppCompatTextView appCompatTextView = tVar.f3504r;
        if (appCompatTextView != null && colorStateList != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setExpandedHintEnabled(boolean z9) {
        if (this.f14209L0 != z9) {
            this.f14209L0 = z9;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        t tVar = this.j;
        if (!isEmpty) {
            if (!tVar.x) {
                setHelperTextEnabled(true);
            }
            tVar.c();
            tVar.f3509w = charSequence;
            tVar.f3510y.setText(charSequence);
            int i6 = tVar.f3500n;
            if (i6 != 2) {
                tVar.f3501o = 2;
            }
            tVar.i(i6, tVar.f3501o, tVar.h(tVar.f3510y, charSequence));
        } else if (tVar.x) {
            setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        t tVar = this.j;
        tVar.f3486A = colorStateList;
        AppCompatTextView appCompatTextView = tVar.f3510y;
        if (appCompatTextView != null && colorStateList != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setHelperTextEnabled(boolean z9) {
        t tVar = this.j;
        if (tVar.x != z9) {
            tVar.c();
            if (z9) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(tVar.f3494g, (AttributeSet) null);
                tVar.f3510y = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_helper_text);
                tVar.f3510y.setTextAlignment(5);
                Typeface typeface = tVar.f3487B;
                if (typeface != null) {
                    tVar.f3510y.setTypeface(typeface);
                }
                tVar.f3510y.setVisibility(4);
                ViewCompat.d0(tVar.f3510y, 1);
                int i6 = tVar.f3511z;
                tVar.f3511z = i6;
                AppCompatTextView appCompatTextView2 = tVar.f3510y;
                if (appCompatTextView2 != null) {
                    Y.k.o(appCompatTextView2, i6);
                }
                ColorStateList colorStateList = tVar.f3486A;
                tVar.f3486A = colorStateList;
                AppCompatTextView appCompatTextView3 = tVar.f3510y;
                if (!(appCompatTextView3 == null || colorStateList == null)) {
                    appCompatTextView3.setTextColor(colorStateList);
                }
                tVar.a(tVar.f3510y, 1);
                tVar.f3510y.setAccessibilityDelegate(new s(tVar));
            } else {
                tVar.c();
                int i9 = tVar.f3500n;
                if (i9 == 2) {
                    tVar.f3501o = 0;
                }
                tVar.i(i9, tVar.f3501o, tVar.h(tVar.f3510y, ""));
                tVar.g(tVar.f3510y, 1);
                tVar.f3510y = null;
                TextInputLayout textInputLayout = tVar.f3495h;
                textInputLayout.r();
                textInputLayout.x();
            }
            tVar.x = z9;
        }
    }

    public void setHelperTextTextAppearance(int i6) {
        t tVar = this.j;
        tVar.f3511z = i6;
        AppCompatTextView appCompatTextView = tVar.f3510y;
        if (appCompatTextView != null) {
            Y.k.o(appCompatTextView, i6);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.f14190C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z9) {
        this.f14211M0 = z9;
    }

    public void setHintEnabled(boolean z9) {
        if (z9 != this.f14190C) {
            this.f14190C = z9;
            if (!z9) {
                this.f14194E = false;
                if (!TextUtils.isEmpty(this.f14192D) && TextUtils.isEmpty(this.f14228d.getHint())) {
                    this.f14228d.setHint(this.f14192D);
                }
                setHintInternal((CharSequence) null);
            } else {
                CharSequence hint = this.f14228d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f14192D)) {
                        setHint(hint);
                    }
                    this.f14228d.setHint((CharSequence) null);
                }
                this.f14194E = true;
            }
            if (this.f14228d != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i6) {
        C1875b bVar = this.f14207K0;
        TextInputLayout textInputLayout = bVar.f24426a;
        C3.e eVar = new C3.e(textInputLayout.getContext(), i6);
        ColorStateList colorStateList = eVar.j;
        if (colorStateList != null) {
            bVar.f24440k = colorStateList;
        }
        float f9 = eVar.f556k;
        if (f9 != 0.0f) {
            bVar.f24439i = f9;
        }
        ColorStateList colorStateList2 = eVar.f547a;
        if (colorStateList2 != null) {
            bVar.f24420U = colorStateList2;
        }
        bVar.f24418S = eVar.f551e;
        bVar.f24419T = eVar.f552f;
        bVar.f24417R = eVar.f553g;
        bVar.f24421V = eVar.f555i;
        C3.a aVar = bVar.f24453y;
        if (aVar != null) {
            aVar.f540d = true;
        }
        C1006w wVar = new C1006w((Object) bVar);
        eVar.a();
        bVar.f24453y = new C3.a(wVar, eVar.f559n);
        eVar.c(textInputLayout.getContext(), bVar.f24453y);
        bVar.h(false);
        this.f14256y0 = bVar.f24440k;
        if (this.f14228d != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f14256y0 != colorStateList) {
            if (this.f14254x0 == null) {
                C1875b bVar = this.f14207K0;
                if (bVar.f24440k != colorStateList) {
                    bVar.f24440k = colorStateList;
                    bVar.h(false);
                }
            }
            this.f14256y0 = colorStateList;
            if (this.f14228d != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(A a3) {
        this.f14237n = a3;
    }

    public void setMaxEms(int i6) {
        this.f14231g = i6;
        EditText editText = this.f14228d;
        if (editText != null && i6 != -1) {
            editText.setMaxEms(i6);
        }
    }

    public void setMaxWidth(int i6) {
        this.f14233i = i6;
        EditText editText = this.f14228d;
        if (editText != null && i6 != -1) {
            editText.setMaxWidth(i6);
        }
    }

    public void setMaxWidthResource(int i6) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    public void setMinEms(int i6) {
        this.f14230f = i6;
        EditText editText = this.f14228d;
        if (editText != null && i6 != -1) {
            editText.setMinEms(i6);
        }
    }

    public void setMinWidth(int i6) {
        this.f14232h = i6;
        EditText editText = this.f14228d;
        if (editText != null && i6 != -1) {
            editText.setMinWidth(i6);
        }
    }

    public void setMinWidthResource(int i6) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i6) {
        p pVar = this.f14227c;
        pVar.f3461g.setContentDescription(i6 != 0 ? pVar.getResources().getText(i6) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i6) {
        p pVar = this.f14227c;
        pVar.f3461g.setImageDrawable(i6 != 0 ? C1807a.n(pVar.getContext(), i6) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z9) {
        p pVar = this.f14227c;
        if (z9 && pVar.f3463i != 1) {
            pVar.g(1);
        } else if (!z9) {
            pVar.g(0);
        } else {
            pVar.getClass();
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        p pVar = this.f14227c;
        pVar.f3464k = colorStateList;
        B8.g.b(pVar.f3455a, pVar.f3461g, colorStateList, pVar.f3465l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        p pVar = this.f14227c;
        pVar.f3465l = mode;
        B8.g.b(pVar.f3455a, pVar.f3461g, pVar.f3464k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        Editable editable = null;
        if (this.f14247t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), (AttributeSet) null);
            this.f14247t = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_placeholder);
            ViewCompat.j0(this.f14247t, 2);
            C0251h d9 = d();
            this.f14252w = d9;
            d9.f6336b = 67;
            this.x = d();
            setPlaceholderTextAppearance(this.f14251v);
            setPlaceholderTextColor(this.f14249u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f14245s) {
                setPlaceholderTextEnabled(true);
            }
            this.f14243r = charSequence;
        }
        EditText editText = this.f14228d;
        if (editText != null) {
            editable = editText.getText();
        }
        v(editable);
    }

    public void setPlaceholderTextAppearance(int i6) {
        this.f14251v = i6;
        AppCompatTextView appCompatTextView = this.f14247t;
        if (appCompatTextView != null) {
            Y.k.o(appCompatTextView, i6);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f14249u != colorStateList) {
            this.f14249u = colorStateList;
            AppCompatTextView appCompatTextView = this.f14247t;
            if (appCompatTextView != null && colorStateList != null) {
                appCompatTextView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        CharSequence charSequence2;
        x xVar = this.f14226b;
        xVar.getClass();
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        xVar.f3527c = charSequence2;
        xVar.f3526b.setText(charSequence);
        xVar.e();
    }

    public void setPrefixTextAppearance(int i6) {
        Y.k.o(this.f14226b.f3526b, i6);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f14226b.f3526b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(k kVar) {
        g gVar = this.f14196F;
        if (gVar != null && gVar.f1209a.f1191a != kVar) {
            this.f14208L = kVar;
            b();
        }
    }

    public void setStartIconCheckable(boolean z9) {
        this.f14226b.f3528d.setCheckable(z9);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f14226b.f3528d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i6) {
        setStartIconDrawable(i6 != 0 ? C1807a.n(getContext(), i6) : null);
    }

    public void setStartIconMinSize(int i6) {
        x xVar = this.f14226b;
        if (i6 < 0) {
            xVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        } else if (i6 != xVar.f3531g) {
            xVar.f3531g = i6;
            CheckableImageButton checkableImageButton = xVar.f3528d;
            checkableImageButton.setMinimumWidth(i6);
            checkableImageButton.setMinimumHeight(i6);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        x xVar = this.f14226b;
        View.OnLongClickListener onLongClickListener = xVar.f3533i;
        CheckableImageButton checkableImageButton = xVar.f3528d;
        checkableImageButton.setOnClickListener(onClickListener);
        B8.g.s(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        x xVar = this.f14226b;
        xVar.f3533i = onLongClickListener;
        CheckableImageButton checkableImageButton = xVar.f3528d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        B8.g.s(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        x xVar = this.f14226b;
        xVar.f3532h = scaleType;
        xVar.f3528d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        x xVar = this.f14226b;
        if (xVar.f3529e != colorStateList) {
            xVar.f3529e = colorStateList;
            B8.g.b(xVar.f3525a, xVar.f3528d, colorStateList, xVar.f3530f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        x xVar = this.f14226b;
        if (xVar.f3530f != mode) {
            xVar.f3530f = mode;
            B8.g.b(xVar.f3525a, xVar.f3528d, xVar.f3529e, mode);
        }
    }

    public void setStartIconVisible(boolean z9) {
        this.f14226b.c(z9);
    }

    public void setSuffixText(CharSequence charSequence) {
        CharSequence charSequence2;
        p pVar = this.f14227c;
        pVar.getClass();
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        pVar.f3469p = charSequence2;
        pVar.f3470q.setText(charSequence);
        pVar.n();
    }

    public void setSuffixTextAppearance(int i6) {
        Y.k.o(this.f14227c.f3470q, i6);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f14227c.f3470q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(z zVar) {
        EditText editText = this.f14228d;
        if (editText != null) {
            ViewCompat.b0(editText, zVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f14242q0) {
            this.f14242q0 = typeface;
            this.f14207K0.m(typeface);
            t tVar = this.j;
            if (typeface != tVar.f3487B) {
                tVar.f3487B = typeface;
                AppCompatTextView appCompatTextView = tVar.f3504r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = tVar.f3510y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f14238o;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.f14214O != 1) {
            FrameLayout frameLayout = this.f14225a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int c9 = c();
            if (c9 != layoutParams.topMargin) {
                layoutParams.topMargin = c9;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z9, boolean z10) {
        boolean z11;
        boolean z12;
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        ColorStateList colorStateList2;
        int i6;
        boolean isEnabled = isEnabled();
        EditText editText = this.f14228d;
        if (editText == null || TextUtils.isEmpty(editText.getText())) {
            z11 = false;
        } else {
            z11 = true;
        }
        EditText editText2 = this.f14228d;
        if (editText2 == null || !editText2.hasFocus()) {
            z12 = false;
        } else {
            z12 = true;
        }
        ColorStateList colorStateList3 = this.f14254x0;
        C1875b bVar = this.f14207K0;
        if (colorStateList3 != null) {
            bVar.i(colorStateList3);
        }
        Editable editable = null;
        if (!isEnabled) {
            ColorStateList colorStateList4 = this.f14254x0;
            if (colorStateList4 != null) {
                i6 = colorStateList4.getColorForState(new int[]{-16842910}, this.f14201H0);
            } else {
                i6 = this.f14201H0;
            }
            bVar.i(ColorStateList.valueOf(i6));
        } else if (m()) {
            AppCompatTextView appCompatTextView2 = this.j.f3504r;
            if (appCompatTextView2 != null) {
                colorStateList2 = appCompatTextView2.getTextColors();
            } else {
                colorStateList2 = null;
            }
            bVar.i(colorStateList2);
        } else if (this.f14236m && (appCompatTextView = this.f14238o) != null) {
            bVar.i(appCompatTextView.getTextColors());
        } else if (!(!z12 || (colorStateList = this.f14256y0) == null || bVar.f24440k == colorStateList)) {
            bVar.f24440k = colorStateList;
            bVar.h(false);
        }
        p pVar = this.f14227c;
        x xVar = this.f14226b;
        if (z11 || !this.f14209L0 || (isEnabled() && z12)) {
            if (z10 || this.f14205J0) {
                ValueAnimator valueAnimator = this.f14213N0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f14213N0.cancel();
                }
                if (!z9 || !this.f14211M0) {
                    bVar.k(1.0f);
                } else {
                    a(1.0f);
                }
                this.f14205J0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f14228d;
                if (editText3 != null) {
                    editable = editText3.getText();
                }
                v(editable);
                xVar.j = false;
                xVar.e();
                pVar.f3471r = false;
                pVar.n();
            }
        } else if (z10 || !this.f14205J0) {
            ValueAnimator valueAnimator2 = this.f14213N0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f14213N0.cancel();
            }
            if (!z9 || !this.f14211M0) {
                bVar.k(0.0f);
            } else {
                a(0.0f);
            }
            if (e() && !((h) this.f14196F).x.f3430s.isEmpty() && e()) {
                ((h) this.f14196F).s(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f14205J0 = true;
            AppCompatTextView appCompatTextView3 = this.f14247t;
            if (appCompatTextView3 != null && this.f14245s) {
                appCompatTextView3.setText((CharSequence) null);
                X0.r.a(this.f14225a, this.x);
                this.f14247t.setVisibility(4);
            }
            xVar.j = true;
            xVar.e();
            pVar.f3471r = true;
            pVar.n();
        }
    }

    public final void v(Editable editable) {
        int i6;
        ((C4.g) this.f14237n).getClass();
        if (editable != null) {
            i6 = editable.length();
        } else {
            i6 = 0;
        }
        FrameLayout frameLayout = this.f14225a;
        if (i6 != 0 || this.f14205J0) {
            AppCompatTextView appCompatTextView = this.f14247t;
            if (appCompatTextView != null && this.f14245s) {
                appCompatTextView.setText((CharSequence) null);
                X0.r.a(frameLayout, this.x);
                this.f14247t.setVisibility(4);
            }
        } else if (this.f14247t != null && this.f14245s && !TextUtils.isEmpty(this.f14243r)) {
            this.f14247t.setText(this.f14243r);
            X0.r.a(frameLayout, this.f14252w);
            this.f14247t.setVisibility(0);
            this.f14247t.bringToFront();
            announceForAccessibility(this.f14243r);
        }
    }

    public final void w(boolean z9, boolean z10) {
        int defaultColor = this.f14191C0.getDefaultColor();
        int colorForState = this.f14191C0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.f14191C0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z9) {
            this.f14221T = colorForState2;
        } else if (z10) {
            this.f14221T = colorForState;
        } else {
            this.f14221T = defaultColor;
        }
    }

    public final void x() {
        boolean z9;
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.f14196F != null && this.f14214O != 0) {
            boolean z10 = false;
            if (isFocused() || ((editText2 = this.f14228d) != null && editText2.hasFocus())) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (isHovered() || ((editText = this.f14228d) != null && editText.isHovered())) {
                z10 = true;
            }
            if (!isEnabled()) {
                this.f14221T = this.f14201H0;
            } else if (m()) {
                if (this.f14191C0 != null) {
                    w(z9, z10);
                } else {
                    this.f14221T = getErrorCurrentTextColors();
                }
            } else if (!this.f14236m || (appCompatTextView = this.f14238o) == null) {
                if (z9) {
                    this.f14221T = this.f14189B0;
                } else if (z10) {
                    this.f14221T = this.f14187A0;
                } else {
                    this.f14221T = this.z0;
                }
            } else if (this.f14191C0 != null) {
                w(z9, z10);
            } else {
                this.f14221T = appCompatTextView.getCurrentTextColor();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                p();
            }
            p pVar = this.f14227c;
            pVar.l();
            CheckableImageButton checkableImageButton = pVar.f3457c;
            ColorStateList colorStateList = pVar.f3458d;
            TextInputLayout textInputLayout = pVar.f3455a;
            B8.g.q(textInputLayout, checkableImageButton, colorStateList);
            ColorStateList colorStateList2 = pVar.f3464k;
            CheckableImageButton checkableImageButton2 = pVar.f3461g;
            B8.g.q(textInputLayout, checkableImageButton2, colorStateList2);
            if (pVar.b() instanceof K3.k) {
                if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                    B8.g.b(textInputLayout, checkableImageButton2, pVar.f3464k, pVar.f3465l);
                } else {
                    Drawable mutate = d.H(checkableImageButton2.getDrawable()).mutate();
                    mutate.setTint(textInputLayout.getErrorCurrentTextColors());
                    checkableImageButton2.setImageDrawable(mutate);
                }
            }
            x xVar = this.f14226b;
            B8.g.q(xVar.f3525a, xVar.f3528d, xVar.f3529e);
            if (this.f14214O == 2) {
                int i6 = this.Q;
                if (!z9 || !isEnabled()) {
                    this.Q = this.f14219R;
                } else {
                    this.Q = this.f14220S;
                }
                if (this.Q != i6 && e() && !this.f14205J0) {
                    if (e()) {
                        ((h) this.f14196F).s(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    j();
                }
            }
            if (this.f14214O == 1) {
                if (!isEnabled()) {
                    this.f14222U = this.f14195E0;
                } else if (z10 && !z9) {
                    this.f14222U = this.f14199G0;
                } else if (z9) {
                    this.f14222U = this.f14197F0;
                } else {
                    this.f14222U = this.f14193D0;
                }
            }
            b();
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f14226b.b(drawable);
    }

    public void setHint(int i6) {
        setHint(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setStartIconContentDescription(int i6) {
        setStartIconContentDescription(i6 != 0 ? getResources().getText(i6) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f14227c.f3461g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f14227c.f3461g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f14227c.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f14227c.f3461g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        p pVar = this.f14227c;
        CheckableImageButton checkableImageButton = pVar.f3461g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = pVar.f3464k;
            PorterDuff.Mode mode = pVar.f3465l;
            TextInputLayout textInputLayout = pVar.f3455a;
            B8.g.b(textInputLayout, checkableImageButton, colorStateList, mode);
            B8.g.q(textInputLayout, checkableImageButton, pVar.f3464k);
        }
    }
}
