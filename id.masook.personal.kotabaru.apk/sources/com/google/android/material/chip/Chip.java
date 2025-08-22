package com.google.android.material.chip;

import C3.e;
import F3.k;
import F3.u;
import J1.C;
import N.f;
import V.C0192b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.datastore.preferences.protobuf.i0;
import h3.C1044d;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import r3.C1671a;
import r3.b;
import r3.c;
import r3.d;
import w.C1807a;
import y3.C1872A;
import y3.C1879f;
import y3.C1880g;

public class Chip extends AppCompatCheckBox implements c, u, C1880g {
    public static final Rect x = new Rect();

    /* renamed from: y  reason: collision with root package name */
    public static final int[] f13897y = {16842913};

    /* renamed from: z  reason: collision with root package name */
    public static final int[] f13898z = {16842911};

    /* renamed from: e  reason: collision with root package name */
    public d f13899e;

    /* renamed from: f  reason: collision with root package name */
    public InsetDrawable f13900f;

    /* renamed from: g  reason: collision with root package name */
    public RippleDrawable f13901g;

    /* renamed from: h  reason: collision with root package name */
    public View.OnClickListener f13902h;

    /* renamed from: i  reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f13903i;
    public C1879f j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f13904k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f13905l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f13906m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f13907n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f13908o;

    /* renamed from: p  reason: collision with root package name */
    public int f13909p;

    /* renamed from: q  reason: collision with root package name */
    public int f13910q;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f13911r;

    /* renamed from: s  reason: collision with root package name */
    public final b f13912s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f13913t;

    /* renamed from: u  reason: collision with root package name */
    public final Rect f13914u = new Rect();

    /* renamed from: v  reason: collision with root package name */
    public final RectF f13915v = new RectF();

    /* renamed from: w  reason: collision with root package name */
    public final C1671a f13916w = new C1671a(this, 0);

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Chip(android.content.Context r17, android.util.AttributeSet r18) {
        /*
            r16 = this;
            r0 = r16
            r7 = r18
            r8 = 2130903259(0x7f0300db, float:1.741333E38)
            r1 = 2131887146(0x7f12042a, float:1.940889E38)
            r2 = r17
            android.content.Context r1 = M3.a.a(r2, r7, r8, r1)
            r0.<init>(r1, r7, r8)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.f13914u = r1
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f13915v = r1
            r3.a r1 = new r3.a
            r2 = 0
            r1.<init>(r0, r2)
            r0.f13916w = r1
            android.content.Context r9 = r16.getContext()
            r10 = 1
            r11 = 8388627(0x800013, float:1.175497E-38)
            if (r7 != 0) goto L_0x0034
            goto L_0x0082
        L_0x0034:
            java.lang.String r1 = "http://schemas.android.com/apk/res/android"
            java.lang.String r2 = "background"
            r7.getAttributeValue(r1, r2)
            java.lang.String r2 = "drawableLeft"
            java.lang.String r2 = r7.getAttributeValue(r1, r2)
            if (r2 != 0) goto L_0x03aa
            java.lang.String r2 = "drawableStart"
            java.lang.String r2 = r7.getAttributeValue(r1, r2)
            if (r2 != 0) goto L_0x03a2
            java.lang.String r2 = "drawableEnd"
            java.lang.String r2 = r7.getAttributeValue(r1, r2)
            java.lang.String r3 = "Please set end drawable using R.attr#closeIcon."
            if (r2 != 0) goto L_0x039c
            java.lang.String r2 = "drawableRight"
            java.lang.String r2 = r7.getAttributeValue(r1, r2)
            if (r2 != 0) goto L_0x0396
            java.lang.String r2 = "singleLine"
            boolean r2 = r7.getAttributeBooleanValue(r1, r2, r10)
            if (r2 == 0) goto L_0x038e
            java.lang.String r2 = "lines"
            int r2 = r7.getAttributeIntValue(r1, r2, r10)
            if (r2 != r10) goto L_0x038e
            java.lang.String r2 = "minLines"
            int r2 = r7.getAttributeIntValue(r1, r2, r10)
            if (r2 != r10) goto L_0x038e
            java.lang.String r2 = "maxLines"
            int r2 = r7.getAttributeIntValue(r1, r2, r10)
            if (r2 != r10) goto L_0x038e
            java.lang.String r2 = "gravity"
            r7.getAttributeIntValue(r1, r2, r11)
        L_0x0082:
            r3.d r12 = new r3.d
            r12.<init>(r9, r7)
            int[] r13 = g3.C0975a.f16324f
            r14 = 0
            int[] r6 = new int[r14]
            android.content.Context r1 = r12.f22852t0
            r5 = 2131887146(0x7f12042a, float:1.940889E38)
            r2 = r18
            r3 = r13
            r4 = r8
            android.content.res.TypedArray r1 = y3.D.h(r1, r2, r3, r4, r5, r6)
            r15 = 37
            boolean r2 = r1.hasValue(r15)
            r12.f22841T0 = r2
            r2 = 24
            android.content.Context r3 = r12.f22852t0
            android.content.res.ColorStateList r2 = com.bumptech.glide.d.j(r3, r1, r2)
            android.content.res.ColorStateList r4 = r12.x
            if (r4 == r2) goto L_0x00b6
            r12.x = r2
            int[] r2 = r12.getState()
            r12.onStateChange(r2)
        L_0x00b6:
            r2 = 11
            android.content.res.ColorStateList r2 = com.bumptech.glide.d.j(r3, r1, r2)
            android.content.res.ColorStateList r4 = r12.f22856y
            if (r4 == r2) goto L_0x00c9
            r12.f22856y = r2
            int[] r2 = r12.getState()
            r12.onStateChange(r2)
        L_0x00c9:
            r2 = 19
            r4 = 0
            float r2 = r1.getDimension(r2, r4)
            float r5 = r12.f22858z
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L_0x00de
            r12.f22858z = r2
            r12.invalidateSelf()
            r12.z()
        L_0x00de:
            r2 = 12
            boolean r5 = r1.hasValue(r2)
            if (r5 == 0) goto L_0x00ed
            float r2 = r1.getDimension(r2, r4)
            r12.F(r2)
        L_0x00ed:
            r2 = 22
            android.content.res.ColorStateList r2 = com.bumptech.glide.d.j(r3, r1, r2)
            r12.K(r2)
            r6 = 23
            float r2 = r1.getDimension(r6, r4)
            r12.L(r2)
            r2 = 36
            android.content.res.ColorStateList r2 = com.bumptech.glide.d.j(r3, r1, r2)
            r12.U(r2)
            r2 = 5
            java.lang.CharSequence r2 = r1.getText(r2)
            if (r2 != 0) goto L_0x0111
            java.lang.String r2 = ""
        L_0x0111:
            java.lang.CharSequence r5 = r12.f22811E
            boolean r5 = android.text.TextUtils.equals(r5, r2)
            y3.A r11 = r12.z0
            if (r5 != 0) goto L_0x0125
            r12.f22811E = r2
            r11.f24384e = r10
            r12.invalidateSelf()
            r12.z()
        L_0x0125:
            boolean r2 = r1.hasValue(r14)
            if (r2 == 0) goto L_0x0137
            int r2 = r1.getResourceId(r14, r14)
            if (r2 == 0) goto L_0x0137
            C3.e r5 = new C3.e
            r5.<init>(r3, r2)
            goto L_0x0138
        L_0x0137:
            r5 = 0
        L_0x0138:
            float r2 = r5.f556k
            float r2 = r1.getDimension(r10, r2)
            r5.f556k = r2
            int r2 = android.os.Build.VERSION.SDK_INT
            r15 = 2
            if (r2 >= r6) goto L_0x014b
            android.content.res.ColorStateList r6 = com.bumptech.glide.d.j(r3, r1, r15)
            r5.j = r6
        L_0x014b:
            r11.b(r5, r3)
            r5 = 3
            int r6 = r1.getInt(r5, r14)
            if (r6 == r10) goto L_0x0164
            if (r6 == r15) goto L_0x015f
            if (r6 == r5) goto L_0x015a
            goto L_0x0168
        L_0x015a:
            android.text.TextUtils$TruncateAt r5 = android.text.TextUtils.TruncateAt.END
            r12.f22835Q0 = r5
            goto L_0x0168
        L_0x015f:
            android.text.TextUtils$TruncateAt r5 = android.text.TextUtils.TruncateAt.MIDDLE
            r12.f22835Q0 = r5
            goto L_0x0168
        L_0x0164:
            android.text.TextUtils$TruncateAt r5 = android.text.TextUtils.TruncateAt.START
            r12.f22835Q0 = r5
        L_0x0168:
            r5 = 18
            boolean r5 = r1.getBoolean(r5, r14)
            r12.J(r5)
            java.lang.String r5 = "http://schemas.android.com/apk/res-auto"
            if (r7 == 0) goto L_0x018e
            java.lang.String r6 = "chipIconEnabled"
            java.lang.String r6 = r7.getAttributeValue(r5, r6)
            if (r6 == 0) goto L_0x018e
            java.lang.String r6 = "chipIconVisible"
            java.lang.String r6 = r7.getAttributeValue(r5, r6)
            if (r6 != 0) goto L_0x018e
            r6 = 15
            boolean r6 = r1.getBoolean(r6, r14)
            r12.J(r6)
        L_0x018e:
            r6 = 14
            android.graphics.drawable.Drawable r6 = com.bumptech.glide.d.o(r3, r1, r6)
            r12.G(r6)
            r6 = 17
            boolean r11 = r1.hasValue(r6)
            if (r11 == 0) goto L_0x01a6
            android.content.res.ColorStateList r6 = com.bumptech.glide.d.j(r3, r1, r6)
            r12.I(r6)
        L_0x01a6:
            r6 = 16
            r11 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r6 = r1.getDimension(r6, r11)
            r12.H(r6)
            r6 = 31
            boolean r6 = r1.getBoolean(r6, r14)
            r12.R(r6)
            if (r7 == 0) goto L_0x01d5
            java.lang.String r6 = "closeIconEnabled"
            java.lang.String r6 = r7.getAttributeValue(r5, r6)
            if (r6 == 0) goto L_0x01d5
            java.lang.String r6 = "closeIconVisible"
            java.lang.String r6 = r7.getAttributeValue(r5, r6)
            if (r6 != 0) goto L_0x01d5
            r6 = 26
            boolean r6 = r1.getBoolean(r6, r14)
            r12.R(r6)
        L_0x01d5:
            r6 = 25
            android.graphics.drawable.Drawable r6 = com.bumptech.glide.d.o(r3, r1, r6)
            r12.M(r6)
            r6 = 30
            android.content.res.ColorStateList r6 = com.bumptech.glide.d.j(r3, r1, r6)
            r12.Q(r6)
            r6 = 28
            float r6 = r1.getDimension(r6, r4)
            r12.O(r6)
            r6 = 6
            boolean r6 = r1.getBoolean(r6, r14)
            r12.B(r6)
            r6 = 10
            boolean r6 = r1.getBoolean(r6, r14)
            r12.E(r6)
            if (r7 == 0) goto L_0x021c
            java.lang.String r6 = "checkedIconEnabled"
            java.lang.String r6 = r7.getAttributeValue(r5, r6)
            if (r6 == 0) goto L_0x021c
            java.lang.String r6 = "checkedIconVisible"
            java.lang.String r5 = r7.getAttributeValue(r5, r6)
            if (r5 != 0) goto L_0x021c
            r5 = 8
            boolean r5 = r1.getBoolean(r5, r14)
            r12.E(r5)
        L_0x021c:
            r5 = 7
            android.graphics.drawable.Drawable r5 = com.bumptech.glide.d.o(r3, r1, r5)
            r12.C(r5)
            r5 = 9
            boolean r6 = r1.hasValue(r5)
            if (r6 == 0) goto L_0x0233
            android.content.res.ColorStateList r5 = com.bumptech.glide.d.j(r3, r1, r5)
            r12.D(r5)
        L_0x0233:
            r5 = 39
            h3.d r5 = h3.C1044d.a(r3, r1, r5)
            r12.f22842U = r5
            r5 = 33
            h3.d r3 = h3.C1044d.a(r3, r1, r5)
            r12.f22843V = r3
            r3 = 21
            float r3 = r1.getDimension(r3, r4)
            float r5 = r12.f22844W
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0257
            r12.f22844W = r3
            r12.invalidateSelf()
            r12.z()
        L_0x0257:
            r3 = 35
            float r3 = r1.getDimension(r3, r4)
            r12.T(r3)
            r3 = 34
            float r3 = r1.getDimension(r3, r4)
            r12.S(r3)
            r3 = 41
            float r3 = r1.getDimension(r3, r4)
            float r5 = r12.f22847Z
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x027d
            r12.f22847Z = r3
            r12.invalidateSelf()
            r12.z()
        L_0x027d:
            r3 = 40
            float r3 = r1.getDimension(r3, r4)
            float r5 = r12.f22848p0
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x0291
            r12.f22848p0 = r3
            r12.invalidateSelf()
            r12.z()
        L_0x0291:
            r3 = 29
            float r3 = r1.getDimension(r3, r4)
            r12.P(r3)
            r3 = 27
            float r3 = r1.getDimension(r3, r4)
            r12.N(r3)
            r3 = 13
            float r3 = r1.getDimension(r3, r4)
            float r4 = r12.f22851s0
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 == 0) goto L_0x02b7
            r12.f22851s0 = r3
            r12.invalidateSelf()
            r12.z()
        L_0x02b7:
            r3 = 4
            r4 = 2147483647(0x7fffffff, float:NaN)
            int r3 = r1.getDimensionPixelSize(r3, r4)
            r12.f22839S0 = r3
            r1.recycle()
            int[] r6 = new int[r14]
            r11 = 2131887146(0x7f12042a, float:1.940889E38)
            y3.D.a(r9, r7, r8, r11)
            r1 = r9
            r5 = r2
            r2 = r18
            r3 = r13
            r4 = r8
            r10 = r5
            r5 = r11
            r15 = 23
            y3.D.b(r1, r2, r3, r4, r5, r6)
            android.content.res.TypedArray r1 = r9.obtainStyledAttributes(r7, r13, r8, r11)
            r2 = 32
            boolean r2 = r1.getBoolean(r2, r14)
            r0.f13908o = r2
            android.content.Context r2 = r16.getContext()
            r3 = 48
            float r2 = y3.D.e(r2, r3)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            r3 = 20
            float r2 = r1.getDimension(r3, r2)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            int r2 = (int) r2
            r0.f13910q = r2
            r1.recycle()
            r0.setChipDrawable(r12)
            float r1 = androidx.core.view.ViewCompat.n(r16)
            r12.k(r1)
            int[] r6 = new int[r14]
            r11 = 2131887146(0x7f12042a, float:1.940889E38)
            y3.D.a(r9, r7, r8, r11)
            r1 = r9
            r2 = r18
            r3 = r13
            r4 = r8
            r5 = r11
            y3.D.b(r1, r2, r3, r4, r5, r6)
            android.content.res.TypedArray r1 = r9.obtainStyledAttributes(r7, r13, r8, r11)
            if (r10 >= r15) goto L_0x032f
            r2 = 2
            android.content.res.ColorStateList r2 = com.bumptech.glide.d.j(r9, r1, r2)
            r0.setTextColor(r2)
        L_0x032f:
            r2 = 37
            boolean r2 = r1.hasValue(r2)
            r1.recycle()
            r3.b r1 = new r3.b
            r1.<init>(r0, r0)
            r0.f13912s = r1
            r16.e()
            if (r2 != 0) goto L_0x034d
            F3.x r1 = new F3.x
            r2 = 2
            r1.<init>(r0, r2)
            r0.setOutlineProvider(r1)
        L_0x034d:
            boolean r1 = r0.f13904k
            r0.setChecked(r1)
            java.lang.CharSequence r1 = r12.f22811E
            r0.setText(r1)
            android.text.TextUtils$TruncateAt r1 = r12.f22835Q0
            r0.setEllipsize(r1)
            r16.h()
            r3.d r1 = r0.f13899e
            boolean r1 = r1.f22837R0
            if (r1 != 0) goto L_0x036c
            r1 = 1
            r0.setLines(r1)
            r0.setHorizontallyScrolling(r1)
        L_0x036c:
            r1 = 8388627(0x800013, float:1.175497E-38)
            r0.setGravity(r1)
            r16.g()
            boolean r1 = r0.f13908o
            if (r1 == 0) goto L_0x037e
            int r1 = r0.f13910q
            r0.setMinHeight(r1)
        L_0x037e:
            int r1 = androidx.core.view.ViewCompat.s(r16)
            r0.f13909p = r1
            D6.d r1 = new D6.d
            r2 = 2
            r1.<init>(r0, r2)
            super.setOnCheckedChangeListener(r1)
            return
        L_0x038e:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Chip does not support multi-line text"
            r1.<init>(r2)
            throw r1
        L_0x0396:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            r1.<init>(r3)
            throw r1
        L_0x039c:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            r1.<init>(r3)
            throw r1
        L_0x03a2:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Please set start drawable using R.attr#chipIcon."
            r1.<init>(r2)
            throw r1
        L_0x03aa:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Please set left drawable using R.attr#chipIcon."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.f13915v;
        rectF.setEmpty();
        if (c() && this.f13902h != null) {
            d dVar = this.f13899e;
            Rect bounds = dVar.getBounds();
            rectF.setEmpty();
            if (dVar.X()) {
                float f9 = dVar.f22851s0 + dVar.f22850r0 + dVar.f22831O + dVar.f22849q0 + dVar.f22848p0;
                if (com.bumptech.glide.d.p(dVar) == 0) {
                    float f10 = (float) bounds.right;
                    rectF.right = f10;
                    rectF.left = f10 - f9;
                } else {
                    float f11 = (float) bounds.left;
                    rectF.left = f11;
                    rectF.right = f11 + f9;
                }
                rectF.top = (float) bounds.top;
                rectF.bottom = (float) bounds.bottom;
            }
        }
        return rectF;
    }

    /* access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        Rect rect = this.f13914u;
        rect.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return rect;
    }

    private e getTextAppearance() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.z0.f24386g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z9) {
        if (this.f13906m != z9) {
            this.f13906m = z9;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z9) {
        if (this.f13905l != z9) {
            this.f13905l = z9;
            refreshDrawableState();
        }
    }

    public final void b(int i6) {
        int i9;
        int i10;
        this.f13910q = i6;
        if (!this.f13908o) {
            InsetDrawable insetDrawable = this.f13900f;
            if (insetDrawable == null) {
                f();
            } else if (insetDrawable != null) {
                this.f13900f = null;
                setMinWidth(0);
                setMinHeight((int) getChipMinHeight());
                f();
            }
        } else {
            int max = Math.max(0, i6 - ((int) this.f13899e.f22858z));
            int max2 = Math.max(0, i6 - this.f13899e.getIntrinsicWidth());
            if (max2 > 0 || max > 0) {
                if (max2 > 0) {
                    i9 = max2 / 2;
                } else {
                    i9 = 0;
                }
                if (max > 0) {
                    i10 = max / 2;
                } else {
                    i10 = 0;
                }
                if (this.f13900f != null) {
                    Rect rect = new Rect();
                    this.f13900f.getPadding(rect);
                    if (rect.top == i10 && rect.bottom == i10 && rect.left == i9 && rect.right == i9) {
                        f();
                        return;
                    }
                }
                if (getMinHeight() != i6) {
                    setMinHeight(i6);
                }
                if (getMinWidth() != i6) {
                    setMinWidth(i6);
                }
                this.f13900f = new InsetDrawable(this.f13899e, i9, i10, i9, i10);
                f();
                return;
            }
            InsetDrawable insetDrawable2 = this.f13900f;
            if (insetDrawable2 == null) {
                f();
            } else if (insetDrawable2 != null) {
                this.f13900f = null;
                setMinWidth(0);
                setMinHeight((int) getChipMinHeight());
                f();
            }
        }
    }

    public final boolean c() {
        d dVar = this.f13899e;
        if (dVar != null) {
            Drawable drawable = dVar.f22825L;
            if (drawable == null) {
                drawable = null;
            } else if (drawable instanceof N.e) {
                drawable = ((f) ((N.e) drawable)).f4158f;
            }
            if (drawable != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        d dVar = this.f13899e;
        if (dVar == null || !dVar.Q) {
            return false;
        }
        return true;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i6;
        int i9;
        if (!this.f13913t) {
            return super.dispatchHoverEvent(motionEvent);
        }
        b bVar = this.f13912s;
        AccessibilityManager accessibilityManager = bVar.f8919e;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x9 = motionEvent.getX();
                float y8 = motionEvent.getY();
                Chip chip = bVar.f22800n;
                if (!chip.c() || !chip.getCloseIconTouchBounds().contains(x9, y8)) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
                int i10 = bVar.j;
                if (i10 != i6) {
                    bVar.j = i6;
                    bVar.h(i6, 128);
                    bVar.h(i10, 256);
                }
                if (i6 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && (i9 = bVar.j) != Integer.MIN_VALUE) {
                if (i9 == Integer.MIN_VALUE) {
                    return true;
                }
                bVar.j = Integer.MIN_VALUE;
                bVar.h(i9, 256);
                return true;
            }
        }
        if (super.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f13913t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = this.f13912s;
        bVar.getClass();
        int i6 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i9 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i9 = 33;
                                } else if (keyCode == 21) {
                                    i9 = 17;
                                } else if (keyCode != 22) {
                                    i9 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                int i10 = 0;
                                while (i6 < repeatCount && bVar.d(i9, (Rect) null)) {
                                    i6++;
                                    i10 = 1;
                                }
                                i6 = i10;
                                break;
                            }
                            break;
                        case 23:
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i11 = bVar.f8923i;
                    if (i11 != Integer.MIN_VALUE) {
                        Chip chip = bVar.f22800n;
                        if (i11 == 0) {
                            boolean performClick = chip.performClick();
                        } else if (i11 == 1) {
                            chip.playSoundEffect(0);
                            View.OnClickListener onClickListener = chip.f13902h;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                            }
                            if (chip.f13913t) {
                                chip.f13912s.h(1, 1);
                            }
                        }
                    }
                    i6 = 1;
                }
            } else if (keyEvent.hasNoModifiers()) {
                i6 = bVar.d(2, (Rect) null);
            } else if (keyEvent.hasModifiers(1)) {
                i6 = bVar.d(1, (Rect) null);
            }
        }
        if (i6 == 0 || bVar.f8923i == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    public final void drawableStateChanged() {
        int i6;
        super.drawableStateChanged();
        d dVar = this.f13899e;
        boolean z9 = false;
        if (dVar != null && d.y(dVar.f22825L)) {
            d dVar2 = this.f13899e;
            int isEnabled = isEnabled();
            if (this.f13907n) {
                isEnabled++;
            }
            if (this.f13906m) {
                isEnabled++;
            }
            if (this.f13905l) {
                isEnabled++;
            }
            if (isChecked()) {
                isEnabled++;
            }
            int[] iArr = new int[isEnabled];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i6 = 1;
            } else {
                i6 = 0;
            }
            if (this.f13907n) {
                iArr[i6] = 16842908;
                i6++;
            }
            if (this.f13906m) {
                iArr[i6] = 16843623;
                i6++;
            }
            if (this.f13905l) {
                iArr[i6] = 16842919;
                i6++;
            }
            if (isChecked()) {
                iArr[i6] = 16842913;
            }
            if (!Arrays.equals(dVar2.f22830N0, iArr)) {
                dVar2.f22830N0 = iArr;
                if (dVar2.X()) {
                    z9 = dVar2.A(dVar2.getState(), iArr);
                }
            }
        }
        if (z9) {
            invalidate();
        }
    }

    public final void e() {
        d dVar;
        if (!c() || (dVar = this.f13899e) == null || !dVar.f22823K || this.f13902h == null) {
            ViewCompat.b0(this, (C0192b) null);
            this.f13913t = false;
            return;
        }
        ViewCompat.b0(this, this.f13912s);
        this.f13913t = true;
    }

    public final void f() {
        this.f13901g = new RippleDrawable(D3.d.c(this.f13899e.f22809D), getBackgroundDrawable(), (Drawable) null);
        this.f13899e.getClass();
        ViewCompat.f0(this, this.f13901g);
        g();
    }

    public final void g() {
        d dVar;
        if (!TextUtils.isEmpty(getText()) && (dVar = this.f13899e) != null) {
            int v9 = (int) (dVar.v() + dVar.f22851s0 + dVar.f22848p0);
            d dVar2 = this.f13899e;
            int u9 = (int) (dVar2.u() + dVar2.f22844W + dVar2.f22847Z);
            if (this.f13900f != null) {
                Rect rect = new Rect();
                this.f13900f.getPadding(rect);
                u9 += rect.left;
                v9 += rect.right;
            }
            ViewCompat.n0(this, u9, getPaddingTop(), v9, getPaddingBottom());
        }
    }

    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f13911r)) {
            return this.f13911r;
        }
        if (d()) {
            ViewParent parent = getParent();
            if (!(parent instanceof ChipGroup) || !((ChipGroup) parent).f13920h.f5258a) {
                return "android.widget.Button";
            }
            return "android.widget.RadioButton";
        } else if (isClickable()) {
            return "android.widget.Button";
        } else {
            return "android.view.View";
        }
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f13900f;
        if (insetDrawable == null) {
            return this.f13899e;
        }
        return insetDrawable;
    }

    public Drawable getCheckedIcon() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22838S;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22840T;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22856y;
        }
        return null;
    }

    public float getChipCornerRadius() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return Math.max(0.0f, dVar.w());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f13899e;
    }

    public float getChipEndPadding() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22851s0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        d dVar = this.f13899e;
        if (dVar == null || (drawable = dVar.f22815G) == null) {
            return null;
        }
        if (drawable instanceof N.e) {
            drawable = ((f) ((N.e) drawable)).f4158f;
        }
        return drawable;
    }

    public float getChipIconSize() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22819I;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22817H;
        }
        return null;
    }

    public float getChipMinHeight() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22858z;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22844W;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22805B;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22807C;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        d dVar = this.f13899e;
        if (dVar == null || (drawable = dVar.f22825L) == null) {
            return null;
        }
        if (drawable instanceof N.e) {
            drawable = ((f) ((N.e) drawable)).f4158f;
        }
        return drawable;
    }

    public CharSequence getCloseIconContentDescription() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22833P;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22850r0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22831O;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22849q0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22829N;
        }
        return null;
    }

    public TextUtils.TruncateAt getEllipsize() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22835Q0;
        }
        return null;
    }

    public final void getFocusedRect(Rect rect) {
        if (this.f13913t) {
            b bVar = this.f13912s;
            if (bVar.f8923i == 1 || bVar.f8922h == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public C1044d getHideMotionSpec() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22843V;
        }
        return null;
    }

    public float getIconEndPadding() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22846Y;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22845X;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22809D;
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        return this.f13899e.f1209a.f1191a;
    }

    public C1044d getShowMotionSpec() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22842U;
        }
        return null;
    }

    public float getTextEndPadding() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22848p0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        d dVar = this.f13899e;
        if (dVar != null) {
            return dVar.f22847Z;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        d dVar = this.f13899e;
        if (dVar != null) {
            paint.drawableState = dVar.getState();
        }
        e textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f13916w);
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i0.v(this, this.f13899e);
    }

    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f13897y);
        }
        if (d()) {
            View.mergeDrawableStates(onCreateDrawableState, f13898z);
        }
        return onCreateDrawableState;
    }

    public final void onFocusChanged(boolean z9, int i6, Rect rect) {
        super.onFocusChanged(z9, i6, rect);
        if (this.f13913t) {
            b bVar = this.f13912s;
            int i9 = bVar.f8923i;
            if (i9 != Integer.MIN_VALUE) {
                bVar.a(i9);
            }
            if (z9) {
                bVar.d(i6, rect);
            }
        }
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i6;
        int i9;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(d());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            AccessibilityNodeInfoCompat F02 = AccessibilityNodeInfoCompat.F0(accessibilityNodeInfo);
            if (chipGroup.f24459c) {
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i10 >= chipGroup.getChildCount()) {
                        i11 = -1;
                        break;
                    }
                    View childAt = chipGroup.getChildAt(i10);
                    if ((childAt instanceof Chip) && chipGroup.getChildAt(i10).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        }
                        i11++;
                    }
                    i10++;
                }
                i6 = i11;
            } else {
                i6 = -1;
            }
            Object tag = getTag(R.id.row_index_key);
            if (!(tag instanceof Integer)) {
                i9 = -1;
            } else {
                i9 = ((Integer) tag).intValue();
            }
            F02.e0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(i9, 1, i6, 1, false, isChecked()));
        }
    }

    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i6) {
        if (!getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) || !isEnabled()) {
            return super.onResolvePointerIcon(motionEvent, i6);
        }
        return PointerIcon.getSystemIcon(getContext(), 1002);
    }

    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        if (this.f13909p != i6) {
            this.f13909p = i6;
            g();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001e, code lost:
        if (r0 != 3) goto L_0x0050;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0059 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x004a
            if (r0 == r3) goto L_0x002c
            r4 = 2
            if (r0 == r4) goto L_0x0021
            r1 = 3
            if (r0 == r1) goto L_0x0045
            goto L_0x0050
        L_0x0021:
            boolean r0 = r5.f13905l
            if (r0 == 0) goto L_0x0050
            if (r1 != 0) goto L_0x002a
            r5.setCloseIconPressed(r2)
        L_0x002a:
            r0 = 1
            goto L_0x0051
        L_0x002c:
            boolean r0 = r5.f13905l
            if (r0 == 0) goto L_0x0045
            r5.playSoundEffect(r2)
            android.view.View$OnClickListener r0 = r5.f13902h
            if (r0 == 0) goto L_0x003a
            r0.onClick(r5)
        L_0x003a:
            boolean r0 = r5.f13913t
            if (r0 == 0) goto L_0x0043
            r3.b r0 = r5.f13912s
            r0.h(r3, r3)
        L_0x0043:
            r0 = 1
            goto L_0x0046
        L_0x0045:
            r0 = 0
        L_0x0046:
            r5.setCloseIconPressed(r2)
            goto L_0x0051
        L_0x004a:
            if (r1 == 0) goto L_0x0050
            r5.setCloseIconPressed(r3)
            goto L_0x002a
        L_0x0050:
            r0 = 0
        L_0x0051:
            if (r0 != 0) goto L_0x0059
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L_0x005a
        L_0x0059:
            r2 = 1
        L_0x005a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f13911r = charSequence;
    }

    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f13901g) {
            super.setBackground(drawable);
        }
    }

    public void setBackgroundColor(int i6) {
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f13901g) {
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundResource(int i6) {
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }

    public void setCheckable(boolean z9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.B(z9);
        }
    }

    public void setCheckableResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.B(dVar.f22852t0.getResources().getBoolean(i6));
        }
    }

    public void setChecked(boolean z9) {
        d dVar = this.f13899e;
        if (dVar == null) {
            this.f13904k = z9;
        } else if (dVar.Q) {
            super.setChecked(z9);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.C(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z9) {
        setCheckedIconVisible(z9);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i6) {
        setCheckedIconVisible(i6);
    }

    public void setCheckedIconResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.C(C1807a.n(dVar.f22852t0, i6));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.D(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.D(K.e.d(dVar.f22852t0, i6));
        }
    }

    public void setCheckedIconVisible(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.E(dVar.f22852t0.getResources().getBoolean(i6));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        d dVar = this.f13899e;
        if (dVar != null && dVar.f22856y != colorStateList) {
            dVar.f22856y = colorStateList;
            dVar.onStateChange(dVar.getState());
        }
    }

    public void setChipBackgroundColorResource(int i6) {
        ColorStateList d9;
        d dVar = this.f13899e;
        if (dVar != null && dVar.f22856y != (d9 = K.e.d(dVar.f22852t0, i6))) {
            dVar.f22856y = d9;
            dVar.onStateChange(dVar.getState());
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.F(f9);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.F(dVar.f22852t0.getResources().getDimension(i6));
        }
    }

    public void setChipDrawable(d dVar) {
        d dVar2 = this.f13899e;
        if (dVar2 != dVar) {
            if (dVar2 != null) {
                dVar2.f22834P0 = new WeakReference((Object) null);
            }
            this.f13899e = dVar;
            dVar.f22837R0 = false;
            dVar.f22834P0 = new WeakReference(this);
            b(this.f13910q);
        }
    }

    public void setChipEndPadding(float f9) {
        d dVar = this.f13899e;
        if (dVar != null && dVar.f22851s0 != f9) {
            dVar.f22851s0 = f9;
            dVar.invalidateSelf();
            dVar.z();
        }
    }

    public void setChipEndPaddingResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            float dimension = dVar.f22852t0.getResources().getDimension(i6);
            if (dVar.f22851s0 != dimension) {
                dVar.f22851s0 = dimension;
                dVar.invalidateSelf();
                dVar.z();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.G(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z9) {
        setChipIconVisible(z9);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i6) {
        setChipIconVisible(i6);
    }

    public void setChipIconResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.G(C1807a.n(dVar.f22852t0, i6));
        }
    }

    public void setChipIconSize(float f9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.H(f9);
        }
    }

    public void setChipIconSizeResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.H(dVar.f22852t0.getResources().getDimension(i6));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.I(colorStateList);
        }
    }

    public void setChipIconTintResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.I(K.e.d(dVar.f22852t0, i6));
        }
    }

    public void setChipIconVisible(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.J(dVar.f22852t0.getResources().getBoolean(i6));
        }
    }

    public void setChipMinHeight(float f9) {
        d dVar = this.f13899e;
        if (dVar != null && dVar.f22858z != f9) {
            dVar.f22858z = f9;
            dVar.invalidateSelf();
            dVar.z();
        }
    }

    public void setChipMinHeightResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            float dimension = dVar.f22852t0.getResources().getDimension(i6);
            if (dVar.f22858z != dimension) {
                dVar.f22858z = dimension;
                dVar.invalidateSelf();
                dVar.z();
            }
        }
    }

    public void setChipStartPadding(float f9) {
        d dVar = this.f13899e;
        if (dVar != null && dVar.f22844W != f9) {
            dVar.f22844W = f9;
            dVar.invalidateSelf();
            dVar.z();
        }
    }

    public void setChipStartPaddingResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            float dimension = dVar.f22852t0.getResources().getDimension(i6);
            if (dVar.f22844W != dimension) {
                dVar.f22844W = dimension;
                dVar.invalidateSelf();
                dVar.z();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.K(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.K(K.e.d(dVar.f22852t0, i6));
        }
    }

    public void setChipStrokeWidth(float f9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.L(f9);
        }
    }

    public void setChipStrokeWidthResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.L(dVar.f22852t0.getResources().getDimension(i6));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i6) {
        setText(getResources().getString(i6));
    }

    public void setCloseIcon(Drawable drawable) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.M(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        T.b bVar;
        d dVar = this.f13899e;
        if (dVar != null && dVar.f22833P != charSequence) {
            String str = T.b.f5405b;
            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
                bVar = T.b.f5408e;
            } else {
                bVar = T.b.f5407d;
            }
            bVar.getClass();
            C c9 = T.f.f5411a;
            dVar.f22833P = bVar.c(charSequence);
            dVar.invalidateSelf();
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z9) {
        setCloseIconVisible(z9);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i6) {
        setCloseIconVisible(i6);
    }

    public void setCloseIconEndPadding(float f9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.N(f9);
        }
    }

    public void setCloseIconEndPaddingResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.N(dVar.f22852t0.getResources().getDimension(i6));
        }
    }

    public void setCloseIconResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.M(C1807a.n(dVar.f22852t0, i6));
        }
        e();
    }

    public void setCloseIconSize(float f9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.O(f9);
        }
    }

    public void setCloseIconSizeResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.O(dVar.f22852t0.getResources().getDimension(i6));
        }
    }

    public void setCloseIconStartPadding(float f9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.P(f9);
        }
    }

    public void setCloseIconStartPaddingResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.P(dVar.f22852t0.getResources().getDimension(i6));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.Q(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.Q(K.e.d(dVar.f22852t0, i6));
        }
    }

    public void setCloseIconVisible(int i6) {
        setCloseIconVisible(getResources().getBoolean(i6));
    }

    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i6, int i9, int i10, int i11) {
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i10 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i6, i9, i10, i11);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(int i6, int i9, int i10, int i11) {
        if (i6 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (i10 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i6, i9, i10, i11);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public void setElevation(float f9) {
        super.setElevation(f9);
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.k(f9);
        }
    }

    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f13899e != null) {
            if (truncateAt != TextUtils.TruncateAt.MARQUEE) {
                super.setEllipsize(truncateAt);
                d dVar = this.f13899e;
                if (dVar != null) {
                    dVar.f22835Q0 = truncateAt;
                    return;
                }
                return;
            }
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z9) {
        this.f13908o = z9;
        b(this.f13910q);
    }

    public void setGravity(int i6) {
        if (i6 == 8388627) {
            super.setGravity(i6);
        }
    }

    public void setHideMotionSpec(C1044d dVar) {
        d dVar2 = this.f13899e;
        if (dVar2 != null) {
            dVar2.f22843V = dVar;
        }
    }

    public void setHideMotionSpecResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.f22843V = C1044d.b(dVar.f22852t0, i6);
        }
    }

    public void setIconEndPadding(float f9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.S(f9);
        }
    }

    public void setIconEndPaddingResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.S(dVar.f22852t0.getResources().getDimension(i6));
        }
    }

    public void setIconStartPadding(float f9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.T(f9);
        }
    }

    public void setIconStartPaddingResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.T(dVar.f22852t0.getResources().getDimension(i6));
        }
    }

    public void setInternalOnCheckedChangeListener(C1879f fVar) {
        this.j = fVar;
    }

    public void setLayoutDirection(int i6) {
        if (this.f13899e != null) {
            super.setLayoutDirection(i6);
        }
    }

    public void setLines(int i6) {
        if (i6 <= 1) {
            super.setLines(i6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxLines(int i6) {
        if (i6 <= 1) {
            super.setMaxLines(i6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setMaxWidth(int i6) {
        super.setMaxWidth(i6);
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.f22839S0 = i6;
        }
    }

    public void setMinLines(int i6) {
        if (i6 <= 1) {
            super.setMinLines(i6);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f13903i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f13902h = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.U(colorStateList);
        }
        this.f13899e.getClass();
        f();
    }

    public void setRippleColorResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.U(K.e.d(dVar.f22852t0, i6));
            this.f13899e.getClass();
            f();
        }
    }

    public void setShapeAppearanceModel(k kVar) {
        this.f13899e.setShapeAppearanceModel(kVar);
    }

    public void setShowMotionSpec(C1044d dVar) {
        d dVar2 = this.f13899e;
        if (dVar2 != null) {
            dVar2.f22842U = dVar;
        }
    }

    public void setShowMotionSpecResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.f22842U = C1044d.b(dVar.f22852t0, i6);
        }
    }

    public void setSingleLine(boolean z9) {
        if (z9) {
            super.setSingleLine(z9);
            return;
        }
        throw new UnsupportedOperationException("Chip does not support multi-line text");
    }

    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        CharSequence charSequence2;
        d dVar = this.f13899e;
        if (dVar != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            if (dVar.f22837R0) {
                charSequence2 = null;
            } else {
                charSequence2 = charSequence;
            }
            super.setText(charSequence2, bufferType);
            d dVar2 = this.f13899e;
            if (dVar2 != null && !TextUtils.equals(dVar2.f22811E, charSequence)) {
                dVar2.f22811E = charSequence;
                dVar2.z0.f24384e = true;
                dVar2.invalidateSelf();
                dVar2.z();
            }
        }
    }

    public void setTextAppearance(e eVar) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.z0.b(eVar, dVar.f22852t0);
        }
        h();
    }

    public void setTextAppearanceResource(int i6) {
        setTextAppearance(getContext(), i6);
    }

    public void setTextEndPadding(float f9) {
        d dVar = this.f13899e;
        if (dVar != null && dVar.f22848p0 != f9) {
            dVar.f22848p0 = f9;
            dVar.invalidateSelf();
            dVar.z();
        }
    }

    public void setTextEndPaddingResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            float dimension = dVar.f22852t0.getResources().getDimension(i6);
            if (dVar.f22848p0 != dimension) {
                dVar.f22848p0 = dimension;
                dVar.invalidateSelf();
                dVar.z();
            }
        }
    }

    public final void setTextSize(int i6, float f9) {
        super.setTextSize(i6, f9);
        d dVar = this.f13899e;
        if (dVar != null) {
            float applyDimension = TypedValue.applyDimension(i6, f9, getResources().getDisplayMetrics());
            C1872A a3 = dVar.z0;
            e eVar = a3.f24386g;
            if (eVar != null) {
                eVar.f556k = applyDimension;
                a3.f24380a.setTextSize(applyDimension);
                dVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f9) {
        d dVar = this.f13899e;
        if (dVar != null && dVar.f22847Z != f9) {
            dVar.f22847Z = f9;
            dVar.invalidateSelf();
            dVar.z();
        }
    }

    public void setTextStartPaddingResource(int i6) {
        d dVar = this.f13899e;
        if (dVar != null) {
            float dimension = dVar.f22852t0.getResources().getDimension(i6);
            if (dVar.f22847Z != dimension) {
                dVar.f22847Z = dimension;
                dVar.invalidateSelf();
                dVar.z();
            }
        }
    }

    public void setCloseIconVisible(boolean z9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.R(z9);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.E(z9);
        }
    }

    public void setChipIconVisible(boolean z9) {
        d dVar = this.f13899e;
        if (dVar != null) {
            dVar.J(z9);
        }
    }

    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
    }

    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        d dVar = this.f13899e;
        if (dVar != null) {
            Context context2 = dVar.f22852t0;
            dVar.z0.b(new e(context2, i6), context2);
        }
        h();
    }

    public void setTextAppearance(int i6) {
        super.setTextAppearance(i6);
        d dVar = this.f13899e;
        if (dVar != null) {
            Context context = dVar.f22852t0;
            dVar.z0.b(new e(context, i6), context);
        }
        h();
    }
}
