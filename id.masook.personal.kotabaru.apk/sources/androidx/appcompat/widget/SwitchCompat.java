package androidx.appcompat.widget;

import X0.C0245b;
import Y.k;
import android.animation.ObjectAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.d;
import id.masook.personal.kotabaru.R;
import k4.u0;
import m.C1400a;
import n0.C1438h;
import p.C1524f0;
import p.R0;
import p.l1;
import w.C1807a;

public class SwitchCompat extends CompoundButton {

    /* renamed from: R  reason: collision with root package name */
    public static final C0245b f7063R = new C0245b(Float.class, "thumbPos", 7);

    /* renamed from: S  reason: collision with root package name */
    public static final int[] f7064S = {16842912};

    /* renamed from: A  reason: collision with root package name */
    public int f7065A;

    /* renamed from: B  reason: collision with root package name */
    public int f7066B;

    /* renamed from: C  reason: collision with root package name */
    public int f7067C;

    /* renamed from: D  reason: collision with root package name */
    public int f7068D;

    /* renamed from: E  reason: collision with root package name */
    public int f7069E;

    /* renamed from: F  reason: collision with root package name */
    public int f7070F;

    /* renamed from: G  reason: collision with root package name */
    public int f7071G;

    /* renamed from: H  reason: collision with root package name */
    public boolean f7072H;

    /* renamed from: I  reason: collision with root package name */
    public final TextPaint f7073I;

    /* renamed from: J  reason: collision with root package name */
    public final ColorStateList f7074J;

    /* renamed from: K  reason: collision with root package name */
    public StaticLayout f7075K;

    /* renamed from: L  reason: collision with root package name */
    public StaticLayout f7076L;

    /* renamed from: M  reason: collision with root package name */
    public final C1400a f7077M;

    /* renamed from: N  reason: collision with root package name */
    public ObjectAnimator f7078N;

    /* renamed from: O  reason: collision with root package name */
    public AppCompatEmojiTextHelper f7079O;

    /* renamed from: P  reason: collision with root package name */
    public R0 f7080P;
    public final Rect Q;

    /* renamed from: a  reason: collision with root package name */
    public Drawable f7081a;

    /* renamed from: b  reason: collision with root package name */
    public ColorStateList f7082b = null;

    /* renamed from: c  reason: collision with root package name */
    public PorterDuff.Mode f7083c = null;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7084d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7085e = false;

    /* renamed from: f  reason: collision with root package name */
    public Drawable f7086f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f7087g = null;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f7088h = null;

    /* renamed from: i  reason: collision with root package name */
    public boolean f7089i = false;
    public boolean j = false;

    /* renamed from: k  reason: collision with root package name */
    public int f7090k;

    /* renamed from: l  reason: collision with root package name */
    public int f7091l;

    /* renamed from: m  reason: collision with root package name */
    public int f7092m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f7093n;

    /* renamed from: o  reason: collision with root package name */
    public CharSequence f7094o;

    /* renamed from: p  reason: collision with root package name */
    public CharSequence f7095p;

    /* renamed from: q  reason: collision with root package name */
    public CharSequence f7096q;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f7097r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f7098s;

    /* renamed from: t  reason: collision with root package name */
    public int f7099t;

    /* renamed from: u  reason: collision with root package name */
    public final int f7100u;

    /* renamed from: v  reason: collision with root package name */
    public float f7101v;

    /* renamed from: w  reason: collision with root package name */
    public float f7102w;
    public final VelocityTracker x = VelocityTracker.obtain();

    /* renamed from: y  reason: collision with root package name */
    public final int f7103y;

    /* renamed from: z  reason: collision with root package name */
    public float f7104z;

    /* JADX WARNING: type inference failed for: r0v15, types: [m.a, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0110, code lost:
        r3 = K.e.d(r14, (r3 = r1.getResourceId(3, 0)));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SwitchCompat(android.content.Context r14, android.util.AttributeSet r15) {
        /*
            r13 = this;
            r7 = 2130904223(0x7f03049f, float:1.7415286E38)
            r13.<init>(r14, r15, r7)
            r8 = 0
            r13.f7082b = r8
            r13.f7083c = r8
            r9 = 0
            r13.f7084d = r9
            r13.f7085e = r9
            r13.f7087g = r8
            r13.f7088h = r8
            r13.f7089i = r9
            r13.j = r9
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r13.x = r0
            r10 = 1
            r13.f7072H = r10
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r13.Q = r0
            android.content.Context r0 = r13.getContext()
            p.S0.a(r13, r0)
            android.text.TextPaint r11 = new android.text.TextPaint
            r11.<init>(r10)
            r13.f7073I = r11
            android.content.res.Resources r0 = r13.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            r11.density = r0
            int[] r2 = h.C1014a.x
            g6.V r12 = g6.V.X(r14, r15, r2, r7)
            r6 = 0
            java.lang.Object r0 = r12.f16483c
            r4 = r0
            android.content.res.TypedArray r4 = (android.content.res.TypedArray) r4
            r0 = r13
            r1 = r14
            r3 = r15
            r5 = r7
            androidx.core.view.ViewCompat.a0(r0, r1, r2, r3, r4, r5, r6)
            r0 = 2
            android.graphics.drawable.Drawable r1 = r12.Q(r0)
            r13.f7081a = r1
            if (r1 == 0) goto L_0x0061
            r1.setCallback(r13)
        L_0x0061:
            r1 = 11
            android.graphics.drawable.Drawable r1 = r12.Q(r1)
            r13.f7086f = r1
            if (r1 == 0) goto L_0x006e
            r1.setCallback(r13)
        L_0x006e:
            java.lang.Object r1 = r12.f16483c
            android.content.res.TypedArray r1 = (android.content.res.TypedArray) r1
            java.lang.CharSequence r2 = r1.getText(r9)
            r13.setTextOnInternal(r2)
            java.lang.CharSequence r2 = r1.getText(r10)
            r13.setTextOffInternal(r2)
            r2 = 3
            boolean r3 = r1.getBoolean(r2, r10)
            r13.f7098s = r3
            r3 = 8
            int r3 = r1.getDimensionPixelSize(r3, r9)
            r13.f7090k = r3
            r3 = 5
            int r3 = r1.getDimensionPixelSize(r3, r9)
            r13.f7091l = r3
            r3 = 6
            int r3 = r1.getDimensionPixelSize(r3, r9)
            r13.f7092m = r3
            r3 = 4
            boolean r3 = r1.getBoolean(r3, r9)
            r13.f7093n = r3
            r3 = 9
            android.content.res.ColorStateList r3 = r12.P(r3)
            if (r3 == 0) goto L_0x00b0
            r13.f7082b = r3
            r13.f7084d = r10
        L_0x00b0:
            r3 = 10
            r4 = -1
            int r3 = r1.getInt(r3, r4)
            android.graphics.PorterDuff$Mode r3 = p.C1524f0.c(r3, r8)
            android.graphics.PorterDuff$Mode r5 = r13.f7083c
            if (r5 == r3) goto L_0x00c3
            r13.f7083c = r3
            r13.f7085e = r10
        L_0x00c3:
            boolean r3 = r13.f7084d
            if (r3 != 0) goto L_0x00cb
            boolean r3 = r13.f7085e
            if (r3 == 0) goto L_0x00ce
        L_0x00cb:
            r13.a()
        L_0x00ce:
            r3 = 12
            android.content.res.ColorStateList r3 = r12.P(r3)
            if (r3 == 0) goto L_0x00da
            r13.f7087g = r3
            r13.f7089i = r10
        L_0x00da:
            r3 = 13
            int r3 = r1.getInt(r3, r4)
            android.graphics.PorterDuff$Mode r3 = p.C1524f0.c(r3, r8)
            android.graphics.PorterDuff$Mode r5 = r13.f7088h
            if (r5 == r3) goto L_0x00ec
            r13.f7088h = r3
            r13.j = r10
        L_0x00ec:
            boolean r3 = r13.f7089i
            if (r3 != 0) goto L_0x00f4
            boolean r3 = r13.j
            if (r3 == 0) goto L_0x00f7
        L_0x00f4:
            r13.b()
        L_0x00f7:
            r3 = 7
            int r1 = r1.getResourceId(r3, r9)
            if (r1 == 0) goto L_0x01b8
            int[] r3 = h.C1014a.f16827y
            android.content.res.TypedArray r1 = r14.obtainStyledAttributes(r1, r3)
            boolean r3 = r1.hasValue(r2)
            if (r3 == 0) goto L_0x0117
            int r3 = r1.getResourceId(r2, r9)
            if (r3 == 0) goto L_0x0117
            android.content.res.ColorStateList r3 = K.e.d(r14, r3)
            if (r3 == 0) goto L_0x0117
            goto L_0x011b
        L_0x0117:
            android.content.res.ColorStateList r3 = r1.getColorStateList(r2)
        L_0x011b:
            if (r3 == 0) goto L_0x0120
            r13.f7074J = r3
            goto L_0x0126
        L_0x0120:
            android.content.res.ColorStateList r3 = r13.getTextColors()
            r13.f7074J = r3
        L_0x0126:
            int r3 = r1.getDimensionPixelSize(r9, r9)
            if (r3 == 0) goto L_0x013b
            float r3 = (float) r3
            float r5 = r11.getTextSize()
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x013b
            r11.setTextSize(r3)
            r13.requestLayout()
        L_0x013b:
            int r3 = r1.getInt(r10, r4)
            int r4 = r1.getInt(r0, r4)
            if (r3 == r10) goto L_0x0151
            if (r3 == r0) goto L_0x014e
            if (r3 == r2) goto L_0x014b
            r2 = r8
            goto L_0x0153
        L_0x014b:
            android.graphics.Typeface r2 = android.graphics.Typeface.MONOSPACE
            goto L_0x0153
        L_0x014e:
            android.graphics.Typeface r2 = android.graphics.Typeface.SERIF
            goto L_0x0153
        L_0x0151:
            android.graphics.Typeface r2 = android.graphics.Typeface.SANS_SERIF
        L_0x0153:
            r3 = 0
            if (r4 <= 0) goto L_0x0180
            if (r2 != 0) goto L_0x015d
            android.graphics.Typeface r2 = android.graphics.Typeface.defaultFromStyle(r4)
            goto L_0x0161
        L_0x015d:
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r4)
        L_0x0161:
            r13.setSwitchTypeface(r2)
            if (r2 == 0) goto L_0x016b
            int r2 = r2.getStyle()
            goto L_0x016c
        L_0x016b:
            r2 = 0
        L_0x016c:
            int r2 = ~r2
            r2 = r2 & r4
            r4 = r2 & 1
            if (r4 == 0) goto L_0x0173
            goto L_0x0174
        L_0x0173:
            r10 = 0
        L_0x0174:
            r11.setFakeBoldText(r10)
            r0 = r0 & r2
            if (r0 == 0) goto L_0x017c
            r3 = -1098907648(0xffffffffbe800000, float:-0.25)
        L_0x017c:
            r11.setTextSkewX(r3)
            goto L_0x0189
        L_0x0180:
            r11.setFakeBoldText(r9)
            r11.setTextSkewX(r3)
            r13.setSwitchTypeface(r2)
        L_0x0189:
            r0 = 14
            boolean r0 = r1.getBoolean(r0, r9)
            if (r0 == 0) goto L_0x01a9
            m.a r0 = new m.a
            android.content.Context r2 = r13.getContext()
            r0.<init>()
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            java.util.Locale r2 = r2.locale
            r0.f20471a = r2
            r13.f7077M = r0
            goto L_0x01ab
        L_0x01a9:
            r13.f7077M = r8
        L_0x01ab:
            java.lang.CharSequence r0 = r13.f7094o
            r13.setTextOnInternal(r0)
            java.lang.CharSequence r0 = r13.f7096q
            r13.setTextOffInternal(r0)
            r1.recycle()
        L_0x01b8:
            androidx.appcompat.widget.AppCompatTextHelper r0 = new androidx.appcompat.widget.AppCompatTextHelper
            r0.<init>(r13)
            r0.f(r15, r7)
            r12.Z()
            android.view.ViewConfiguration r14 = android.view.ViewConfiguration.get(r14)
            int r0 = r14.getScaledTouchSlop()
            r13.f7100u = r0
            int r14 = r14.getScaledMinimumFlingVelocity()
            r13.f7103y = r14
            androidx.appcompat.widget.AppCompatEmojiTextHelper r14 = r13.getEmojiTextViewHelper()
            r14.b(r15, r7)
            r13.refreshDrawableState()
            boolean r14 = r13.isChecked()
            r13.setChecked(r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f7079O == null) {
            this.f7079O = new AppCompatEmojiTextHelper(this);
        }
        return this.f7079O;
    }

    private boolean getTargetCheckedState() {
        if (this.f7104z > 0.5f) {
            return true;
        }
        return false;
    }

    private int getThumbOffset() {
        float f9;
        boolean z9 = l1.f21858a;
        if (getLayoutDirection() == 1) {
            f9 = 1.0f - this.f7104z;
        } else {
            f9 = this.f7104z;
        }
        return (int) ((f9 * ((float) getThumbScrollRange())) + 0.5f);
    }

    private int getThumbScrollRange() {
        Rect rect;
        Drawable drawable = this.f7086f;
        if (drawable == null) {
            return 0;
        }
        Rect rect2 = this.Q;
        drawable.getPadding(rect2);
        Drawable drawable2 = this.f7081a;
        if (drawable2 != null) {
            rect = C1524f0.b(drawable2);
        } else {
            rect = C1524f0.f21790c;
        }
        return ((((this.f7065A - this.f7067C) - rect2.left) - rect2.right) - rect.left) - rect.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f7096q = charSequence;
        AppCompatEmojiTextHelper emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod E9 = ((u0) emojiTextViewHelper.f6959b.f16829a).E(this.f7077M);
        if (E9 != null) {
            charSequence = E9.getTransformation(charSequence, this);
        }
        this.f7097r = charSequence;
        this.f7076L = null;
        if (this.f7098s) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f7094o = charSequence;
        AppCompatEmojiTextHelper emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod E9 = ((u0) emojiTextViewHelper.f6959b.f16829a).E(this.f7077M);
        if (E9 != null) {
            charSequence = E9.getTransformation(charSequence, this);
        }
        this.f7095p = charSequence;
        this.f7075K = null;
        if (this.f7098s) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f7081a;
        if (drawable == null) {
            return;
        }
        if (this.f7084d || this.f7085e) {
            Drawable mutate = d.H(drawable).mutate();
            this.f7081a = mutate;
            if (this.f7084d) {
                mutate.setTintList(this.f7082b);
            }
            if (this.f7085e) {
                this.f7081a.setTintMode(this.f7083c);
            }
            if (this.f7081a.isStateful()) {
                this.f7081a.setState(getDrawableState());
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f7086f;
        if (drawable == null) {
            return;
        }
        if (this.f7089i || this.j) {
            Drawable mutate = d.H(drawable).mutate();
            this.f7086f = mutate;
            if (this.f7089i) {
                mutate.setTintList(this.f7087g);
            }
            if (this.j) {
                this.f7086f.setTintMode(this.f7088h);
            }
            if (this.f7086f.isStateful()) {
                this.f7086f.setState(getDrawableState());
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f7094o);
        setTextOffInternal(this.f7096q);
        requestLayout();
    }

    public final void d() {
        if (this.f7080P == null && ((u0) this.f7079O.f6959b.f16829a).o() && C1438h.f20740k != null) {
            C1438h a3 = C1438h.a();
            int b9 = a3.b();
            if (b9 == 3 || b9 == 0) {
                R0 r02 = new R0(this);
                this.f7080P = r02;
                a3.f(r02);
            }
        }
    }

    public final void draw(Canvas canvas) {
        Rect rect;
        int i6;
        int i9;
        int i10 = this.f7068D;
        int i11 = this.f7069E;
        int i12 = this.f7070F;
        int i13 = this.f7071G;
        int thumbOffset = getThumbOffset() + i10;
        Drawable drawable = this.f7081a;
        if (drawable != null) {
            rect = C1524f0.b(drawable);
        } else {
            rect = C1524f0.f21790c;
        }
        Drawable drawable2 = this.f7086f;
        Rect rect2 = this.Q;
        if (drawable2 != null) {
            drawable2.getPadding(rect2);
            int i14 = rect2.left;
            thumbOffset += i14;
            if (rect != null) {
                int i15 = rect.left;
                if (i15 > i14) {
                    i10 += i15 - i14;
                }
                int i16 = rect.top;
                int i17 = rect2.top;
                if (i16 > i17) {
                    i6 = (i16 - i17) + i11;
                } else {
                    i6 = i11;
                }
                int i18 = rect.right;
                int i19 = rect2.right;
                if (i18 > i19) {
                    i12 -= i18 - i19;
                }
                int i20 = rect.bottom;
                int i21 = rect2.bottom;
                if (i20 > i21) {
                    i9 = i13 - (i20 - i21);
                    this.f7086f.setBounds(i10, i6, i12, i9);
                }
            } else {
                i6 = i11;
            }
            i9 = i13;
            this.f7086f.setBounds(i10, i6, i12, i9);
        }
        Drawable drawable3 = this.f7081a;
        if (drawable3 != null) {
            drawable3.getPadding(rect2);
            int i22 = thumbOffset - rect2.left;
            int i23 = thumbOffset + this.f7067C + rect2.right;
            this.f7081a.setBounds(i22, i11, i23, i13);
            Drawable background = getBackground();
            if (background != null) {
                background.setHotspotBounds(i22, i11, i23, i13);
            }
        }
        super.draw(canvas);
    }

    public final void drawableHotspotChanged(float f9, float f10) {
        super.drawableHotspotChanged(f9, f10);
        Drawable drawable = this.f7081a;
        if (drawable != null) {
            drawable.setHotspot(f9, f10);
        }
        Drawable drawable2 = this.f7086f;
        if (drawable2 != null) {
            drawable2.setHotspot(f9, f10);
        }
    }

    public final void drawableStateChanged() {
        boolean z9;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f7081a;
        if (drawable == null || !drawable.isStateful()) {
            z9 = false;
        } else {
            z9 = drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f7086f;
        if (drawable2 != null && drawable2.isStateful()) {
            z9 |= drawable2.setState(drawableState);
        }
        if (z9) {
            invalidate();
        }
    }

    public int getCompoundPaddingLeft() {
        boolean z9 = l1.f21858a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f7065A;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingLeft + this.f7092m;
        }
        return compoundPaddingLeft;
    }

    public int getCompoundPaddingRight() {
        boolean z9 = l1.f21858a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f7065A;
        if (!TextUtils.isEmpty(getText())) {
            return compoundPaddingRight + this.f7092m;
        }
        return compoundPaddingRight;
    }

    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return k.q(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f7098s;
    }

    public boolean getSplitTrack() {
        return this.f7093n;
    }

    public int getSwitchMinWidth() {
        return this.f7091l;
    }

    public int getSwitchPadding() {
        return this.f7092m;
    }

    public CharSequence getTextOff() {
        return this.f7096q;
    }

    public CharSequence getTextOn() {
        return this.f7094o;
    }

    public Drawable getThumbDrawable() {
        return this.f7081a;
    }

    public final float getThumbPosition() {
        return this.f7104z;
    }

    public int getThumbTextPadding() {
        return this.f7090k;
    }

    public ColorStateList getThumbTintList() {
        return this.f7082b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f7083c;
    }

    public Drawable getTrackDrawable() {
        return this.f7086f;
    }

    public ColorStateList getTrackTintList() {
        return this.f7087g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f7088h;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f7081a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f7086f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f7078N;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            this.f7078N.end();
            this.f7078N = null;
        }
    }

    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f7064S);
        }
        return onCreateDrawableState;
    }

    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        int i6;
        super.onDraw(canvas);
        Drawable drawable = this.f7086f;
        Rect rect = this.Q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i9 = this.f7069E;
        int i10 = this.f7071G;
        int i11 = i9 + rect.top;
        int i12 = i10 - rect.bottom;
        Drawable drawable2 = this.f7081a;
        if (drawable != null) {
            if (!this.f7093n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect b9 = C1524f0.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += b9.left;
                rect.right -= b9.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        if (getTargetCheckedState()) {
            staticLayout = this.f7075K;
        } else {
            staticLayout = this.f7076L;
        }
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f7074J;
            TextPaint textPaint = this.f7073I;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                i6 = bounds.left + bounds.right;
            } else {
                i6 = getWidth();
            }
            canvas.translate((float) ((i6 / 2) - (staticLayout.getWidth() / 2)), (float) (((i11 + i12) / 2) - (staticLayout.getHeight() / 2)));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            if (isChecked()) {
                charSequence = this.f7094o;
            } else {
                charSequence = this.f7096q;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                CharSequence text = accessibilityNodeInfo.getText();
                if (TextUtils.isEmpty(text)) {
                    accessibilityNodeInfo.setText(charSequence);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(text);
                sb.append(' ');
                sb.append(charSequence);
                accessibilityNodeInfo.setText(sb);
            }
        }
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        super.onLayout(z9, i6, i9, i10, i11);
        int i17 = 0;
        if (this.f7081a != null) {
            Drawable drawable = this.f7086f;
            Rect rect = this.Q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect b9 = C1524f0.b(this.f7081a);
            i12 = Math.max(0, b9.left - rect.left);
            i17 = Math.max(0, b9.right - rect.right);
        } else {
            i12 = 0;
        }
        boolean z10 = l1.f21858a;
        if (getLayoutDirection() == 1) {
            i14 = getPaddingLeft() + i12;
            i13 = ((this.f7065A + i14) - i12) - i17;
        } else {
            i13 = (getWidth() - getPaddingRight()) - i17;
            i14 = (i13 - this.f7065A) + i12 + i17;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop = getPaddingTop();
            int i18 = this.f7066B;
            int height = (((getHeight() + paddingTop) - getPaddingBottom()) / 2) - (i18 / 2);
            int i19 = height;
            i15 = i18 + height;
            i16 = i19;
        } else if (gravity != 80) {
            i16 = getPaddingTop();
            i15 = this.f7066B + i16;
        } else {
            i15 = getHeight() - getPaddingBottom();
            i16 = i15 - this.f7066B;
        }
        this.f7068D = i14;
        this.f7069E = i16;
        this.f7071G = i15;
        this.f7070F = i13;
    }

    public final void onMeasure(int i6, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = 0;
        if (this.f7098s) {
            StaticLayout staticLayout = this.f7075K;
            TextPaint textPaint = this.f7073I;
            if (staticLayout == null) {
                CharSequence charSequence = this.f7095p;
                if (charSequence != null) {
                    i15 = (int) Math.ceil((double) Layout.getDesiredWidth(charSequence, textPaint));
                } else {
                    i15 = 0;
                }
                this.f7075K = new StaticLayout(charSequence, textPaint, i15, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.f7076L == null) {
                CharSequence charSequence2 = this.f7097r;
                if (charSequence2 != null) {
                    i14 = (int) Math.ceil((double) Layout.getDesiredWidth(charSequence2, textPaint));
                } else {
                    i14 = 0;
                }
                this.f7076L = new StaticLayout(charSequence2, textPaint, i14, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f7081a;
        Rect rect = this.Q;
        if (drawable != null) {
            drawable.getPadding(rect);
            i11 = (this.f7081a.getIntrinsicWidth() - rect.left) - rect.right;
            i10 = this.f7081a.getIntrinsicHeight();
        } else {
            i11 = 0;
            i10 = 0;
        }
        if (this.f7098s) {
            i12 = (this.f7090k * 2) + Math.max(this.f7075K.getWidth(), this.f7076L.getWidth());
        } else {
            i12 = 0;
        }
        this.f7067C = Math.max(i12, i11);
        Drawable drawable2 = this.f7086f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i16 = this.f7086f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i17 = rect.left;
        int i18 = rect.right;
        Drawable drawable3 = this.f7081a;
        if (drawable3 != null) {
            Rect b9 = C1524f0.b(drawable3);
            i17 = Math.max(i17, b9.left);
            i18 = Math.max(i18, b9.right);
        }
        if (this.f7072H) {
            i13 = Math.max(this.f7091l, (this.f7067C * 2) + i17 + i18);
        } else {
            i13 = this.f7091l;
        }
        int max = Math.max(i16, i10);
        this.f7065A = i13;
        this.f7066B = max;
        super.onMeasure(i6, i9);
        if (getMeasuredHeight() < max) {
            setMeasuredDimension(getMeasuredWidthAndState(), max);
        }
    }

    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence charSequence;
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        if (isChecked()) {
            charSequence = this.f7094o;
        } else {
            charSequence = this.f7096q;
        }
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r1 != 3) goto L_0x0147;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            android.view.VelocityTracker r0 = r9.x
            r0.addMovement(r10)
            int r1 = r10.getActionMasked()
            int r2 = r9.f7100u
            r3 = 1
            if (r1 == 0) goto L_0x00fb
            r4 = 3
            r5 = 0
            r6 = 2
            if (r1 == r3) goto L_0x0091
            if (r1 == r6) goto L_0x0019
            if (r1 == r4) goto L_0x0091
            goto L_0x0147
        L_0x0019:
            int r0 = r9.f7099t
            if (r0 == r3) goto L_0x0062
            if (r0 == r6) goto L_0x0021
            goto L_0x0147
        L_0x0021:
            float r10 = r10.getX()
            int r0 = r9.getThumbScrollRange()
            float r1 = r9.f7101v
            float r1 = r10 - r1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L_0x0034
            float r0 = (float) r0
            float r1 = r1 / r0
            goto L_0x003f
        L_0x0034:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x003b
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L_0x003f
        L_0x003b:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
        L_0x003f:
            boolean r0 = p.l1.f21858a
            int r0 = r9.getLayoutDirection()
            if (r0 != r3) goto L_0x0048
            float r1 = -r1
        L_0x0048:
            float r0 = r9.f7104z
            float r1 = r1 + r0
            int r4 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r4 >= 0) goto L_0x0050
            goto L_0x0058
        L_0x0050:
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x0057
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L_0x0058
        L_0x0057:
            r5 = r1
        L_0x0058:
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x0061
            r9.f7101v = r10
            r9.setThumbPosition(r5)
        L_0x0061:
            return r3
        L_0x0062:
            float r0 = r10.getX()
            float r1 = r10.getY()
            float r4 = r9.f7101v
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            float r2 = (float) r2
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L_0x0083
            float r4 = r9.f7102w
            float r4 = r1 - r4
            float r4 = java.lang.Math.abs(r4)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0147
        L_0x0083:
            r9.f7099t = r6
            android.view.ViewParent r10 = r9.getParent()
            r10.requestDisallowInterceptTouchEvent(r3)
            r9.f7101v = r0
            r9.f7102w = r1
            return r3
        L_0x0091:
            int r1 = r9.f7099t
            r2 = 0
            if (r1 != r6) goto L_0x00f5
            r9.f7099t = r2
            int r1 = r10.getAction()
            if (r1 != r3) goto L_0x00a6
            boolean r1 = r9.isEnabled()
            if (r1 == 0) goto L_0x00a6
            r1 = 1
            goto L_0x00a7
        L_0x00a6:
            r1 = 0
        L_0x00a7:
            boolean r6 = r9.isChecked()
            if (r1 == 0) goto L_0x00db
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r1)
            float r0 = r0.getXVelocity()
            float r1 = java.lang.Math.abs(r0)
            int r7 = r9.f7103y
            float r7 = (float) r7
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 <= 0) goto L_0x00d6
            boolean r1 = p.l1.f21858a
            int r1 = r9.getLayoutDirection()
            if (r1 != r3) goto L_0x00d1
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L_0x00cf
        L_0x00cd:
            r0 = 1
            goto L_0x00dc
        L_0x00cf:
            r0 = 0
            goto L_0x00dc
        L_0x00d1:
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x00cf
            goto L_0x00cd
        L_0x00d6:
            boolean r0 = r9.getTargetCheckedState()
            goto L_0x00dc
        L_0x00db:
            r0 = r6
        L_0x00dc:
            if (r0 == r6) goto L_0x00e1
            r9.playSoundEffect(r2)
        L_0x00e1:
            r9.setChecked(r0)
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r10)
            r0.setAction(r4)
            super.onTouchEvent(r0)
            r0.recycle()
            super.onTouchEvent(r10)
            return r3
        L_0x00f5:
            r9.f7099t = r2
            r0.clear()
            goto L_0x0147
        L_0x00fb:
            float r0 = r10.getX()
            float r1 = r10.getY()
            boolean r4 = r9.isEnabled()
            if (r4 == 0) goto L_0x0147
            android.graphics.drawable.Drawable r4 = r9.f7081a
            if (r4 != 0) goto L_0x010e
            goto L_0x0147
        L_0x010e:
            int r4 = r9.getThumbOffset()
            android.graphics.drawable.Drawable r5 = r9.f7081a
            android.graphics.Rect r6 = r9.Q
            r5.getPadding(r6)
            int r5 = r9.f7069E
            int r5 = r5 - r2
            int r7 = r9.f7068D
            int r7 = r7 + r4
            int r7 = r7 - r2
            int r4 = r9.f7067C
            int r4 = r4 + r7
            int r8 = r6.left
            int r4 = r4 + r8
            int r6 = r6.right
            int r4 = r4 + r6
            int r4 = r4 + r2
            int r6 = r9.f7071G
            int r6 = r6 + r2
            float r2 = (float) r7
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0147
            float r2 = (float) r4
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0147
            float r2 = (float) r5
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0147
            float r2 = (float) r6
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 >= 0) goto L_0x0147
            r9.f7099t = r3
            r9.f7101v = r0
            r9.f7102w = r1
        L_0x0147:
            boolean r10 = super.onTouchEvent(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().c(z9);
    }

    public void setChecked(boolean z9) {
        super.setChecked(z9);
        boolean isChecked = isChecked();
        if (isChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                CharSequence charSequence = this.f7094o;
                if (charSequence == null) {
                    charSequence = getResources().getString(R.string.abc_capital_on);
                }
                ViewCompat.r0(this, charSequence);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f7096q;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(R.string.abc_capital_off);
            }
            ViewCompat.r0(this, charSequence2);
        }
        float f9 = 0.0f;
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.f7078N;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            if (isChecked) {
                f9 = 1.0f;
            }
            setThumbPosition(f9);
            return;
        }
        if (isChecked) {
            f9 = 1.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f7063R, new float[]{f9});
        this.f7078N = ofFloat;
        ofFloat.setDuration(250);
        this.f7078N.setAutoCancel(true);
        this.f7078N.start();
    }

    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(k.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z9) {
        getEmojiTextViewHelper().d(z9);
        setTextOnInternal(this.f7094o);
        setTextOffInternal(this.f7096q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z9) {
        this.f7072H = z9;
        invalidate();
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z9) {
        if (this.f7098s != z9) {
            this.f7098s = z9;
            requestLayout();
            if (z9) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z9) {
        this.f7093n = z9;
        invalidate();
    }

    public void setSwitchMinWidth(int i6) {
        this.f7091l = i6;
        requestLayout();
    }

    public void setSwitchPadding(int i6) {
        this.f7092m = i6;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.f7073I;
        if ((textPaint.getTypeface() != null && !textPaint.getTypeface().equals(typeface)) || (textPaint.getTypeface() == null && typeface != null)) {
            textPaint.setTypeface(typeface);
            requestLayout();
            invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (!isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f7096q;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(R.string.abc_capital_off);
            }
            ViewCompat.r0(this, charSequence2);
        }
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence2 = this.f7094o;
            if (charSequence2 == null) {
                charSequence2 = getResources().getString(R.string.abc_capital_on);
            }
            ViewCompat.r0(this, charSequence2);
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f7081a;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f7081a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f9) {
        this.f7104z = f9;
        invalidate();
    }

    public void setThumbResource(int i6) {
        setThumbDrawable(C1807a.n(getContext(), i6));
    }

    public void setThumbTextPadding(int i6) {
        this.f7090k = i6;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f7082b = colorStateList;
        this.f7084d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f7083c = mode;
        this.f7085e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f7086f;
        if (drawable2 != null) {
            drawable2.setCallback((Drawable.Callback) null);
        }
        this.f7086f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i6) {
        setTrackDrawable(C1807a.n(getContext(), i6));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f7087g = colorStateList;
        this.f7089i = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f7088h = mode;
        this.j = true;
        b();
    }

    public final void toggle() {
        setChecked(!isChecked());
    }

    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f7081a || drawable == this.f7086f) {
            return true;
        }
        return false;
    }
}
