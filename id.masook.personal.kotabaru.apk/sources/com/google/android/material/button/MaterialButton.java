package com.google.android.material.button;

import A1.c;
import D3.b;
import F3.j;
import F3.k;
import F3.u;
import K.e;
import M3.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.ViewCompat;
import androidx.datastore.preferences.protobuf.i0;
import b0.C0330b;
import com.bumptech.glide.d;
import g3.C0975a;
import h0.C1015a;
import id.masook.personal.kotabaru.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import o3.C1497a;
import o3.C1498b;
import o3.C1499c;
import w.C1807a;
import y3.D;

public class MaterialButton extends AppCompatButton implements Checkable, u {

    /* renamed from: F  reason: collision with root package name */
    public static final int[] f13869F = {16842911};

    /* renamed from: G  reason: collision with root package name */
    public static final int[] f13870G = {16842912};

    /* renamed from: A  reason: collision with root package name */
    public int f13871A;

    /* renamed from: B  reason: collision with root package name */
    public int f13872B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f13873C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f13874D;

    /* renamed from: E  reason: collision with root package name */
    public int f13875E;

    /* renamed from: q  reason: collision with root package name */
    public final C1499c f13876q;

    /* renamed from: s  reason: collision with root package name */
    public final LinkedHashSet f13877s = new LinkedHashSet();

    /* renamed from: t  reason: collision with root package name */
    public C1497a f13878t;

    /* renamed from: u  reason: collision with root package name */
    public PorterDuff.Mode f13879u;

    /* renamed from: v  reason: collision with root package name */
    public ColorStateList f13880v;

    /* renamed from: w  reason: collision with root package name */
    public Drawable f13881w;
    public String x;

    /* renamed from: y  reason: collision with root package name */
    public int f13882y;

    /* renamed from: z  reason: collision with root package name */
    public int f13883z;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.materialButtonStyle, 2131887132), attributeSet, R.attr.materialButtonStyle);
        boolean z9 = false;
        this.f13873C = false;
        this.f13874D = false;
        Context context2 = getContext();
        TypedArray h5 = D.h(context2, attributeSet, C0975a.f16334q, R.attr.materialButtonStyle, 2131887132, new int[0]);
        this.f13872B = h5.getDimensionPixelSize(12, 0);
        int i6 = h5.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f13879u = D.j(i6, mode);
        this.f13880v = d.j(getContext(), h5, 14);
        this.f13881w = d.o(getContext(), h5, 10);
        this.f13875E = h5.getInteger(11, 1);
        this.f13882y = h5.getDimensionPixelSize(13, 0);
        C1499c cVar = new C1499c(this, k.c(context2, attributeSet, R.attr.materialButtonStyle, 2131887132).a());
        this.f13876q = cVar;
        cVar.f21266c = h5.getDimensionPixelOffset(1, 0);
        cVar.f21267d = h5.getDimensionPixelOffset(2, 0);
        cVar.f21268e = h5.getDimensionPixelOffset(3, 0);
        cVar.f21269f = h5.getDimensionPixelOffset(4, 0);
        if (h5.hasValue(8)) {
            int dimensionPixelSize = h5.getDimensionPixelSize(8, -1);
            cVar.f21270g = dimensionPixelSize;
            float f9 = (float) dimensionPixelSize;
            j f10 = cVar.f21265b.f();
            f10.f1235e = new F3.a(f9);
            f10.f1236f = new F3.a(f9);
            f10.f1237g = new F3.a(f9);
            f10.f1238h = new F3.a(f9);
            cVar.c(f10.a());
            cVar.f21278p = true;
        }
        cVar.f21271h = h5.getDimensionPixelSize(20, 0);
        cVar.f21272i = D.j(h5.getInt(7, -1), mode);
        cVar.j = d.j(getContext(), h5, 6);
        cVar.f21273k = d.j(getContext(), h5, 19);
        cVar.f21274l = d.j(getContext(), h5, 16);
        cVar.f21279q = h5.getBoolean(5, false);
        cVar.f21282t = h5.getDimensionPixelSize(9, 0);
        cVar.f21280r = h5.getBoolean(21, true);
        int x9 = ViewCompat.x(this);
        int paddingTop = getPaddingTop();
        int w7 = ViewCompat.w(this);
        int paddingBottom = getPaddingBottom();
        if (h5.hasValue(0)) {
            cVar.f21277o = true;
            setSupportBackgroundTintList(cVar.j);
            setSupportBackgroundTintMode(cVar.f21272i);
        } else {
            cVar.e();
        }
        ViewCompat.n0(this, x9 + cVar.f21266c, paddingTop + cVar.f21268e, w7 + cVar.f21267d, paddingBottom + cVar.f21269f);
        h5.recycle();
        setCompoundDrawablePadding(this.f13872B);
        i(this.f13881w != null ? true : z9);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (textAlignment != 4) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (gravity == 5 || gravity == 8388613) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_NORMAL;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f9 = 0.0f;
        for (int i6 = 0; i6 < lineCount; i6++) {
            f9 = Math.max(f9, getLayout().getLineWidth(i6));
        }
        return (int) Math.ceil((double) f9);
    }

    public final boolean f() {
        C1499c cVar = this.f13876q;
        if (cVar == null || !cVar.f21279q) {
            return false;
        }
        return true;
    }

    public final boolean g() {
        C1499c cVar = this.f13876q;
        if (cVar == null || cVar.f21277o) {
            return false;
        }
        return true;
    }

    public String getA11yClassName() {
        Class cls;
        if (!TextUtils.isEmpty(this.x)) {
            return this.x;
        }
        if (f()) {
            cls = CompoundButton.class;
        } else {
            cls = Button.class;
        }
        return cls.getName();
    }

    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (g()) {
            return this.f13876q.f21270g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f13881w;
    }

    public int getIconGravity() {
        return this.f13875E;
    }

    public int getIconPadding() {
        return this.f13872B;
    }

    public int getIconSize() {
        return this.f13882y;
    }

    public ColorStateList getIconTint() {
        return this.f13880v;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f13879u;
    }

    public int getInsetBottom() {
        return this.f13876q.f21269f;
    }

    public int getInsetTop() {
        return this.f13876q.f21268e;
    }

    public ColorStateList getRippleColor() {
        if (g()) {
            return this.f13876q.f21274l;
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        if (g()) {
            return this.f13876q.f21265b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (g()) {
            return this.f13876q.f21273k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (g()) {
            return this.f13876q.f21271h;
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        if (g()) {
            return this.f13876q.j;
        }
        return super.getSupportBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        if (g()) {
            return this.f13876q.f21272i;
        }
        return super.getSupportBackgroundTintMode();
    }

    public final void h() {
        int i6 = this.f13875E;
        boolean z9 = true;
        if (!(i6 == 1 || i6 == 2)) {
            z9 = false;
        }
        if (z9) {
            Y.k.j(this, this.f13881w, (Drawable) null, (Drawable) null, (Drawable) null);
        } else if (i6 == 3 || i6 == 4) {
            Y.k.j(this, (Drawable) null, (Drawable) null, this.f13881w, (Drawable) null);
        } else if (i6 == 16 || i6 == 32) {
            Y.k.j(this, (Drawable) null, this.f13881w, (Drawable) null, (Drawable) null);
        }
    }

    public final void i(boolean z9) {
        Drawable drawable = this.f13881w;
        if (drawable != null) {
            Drawable mutate = d.H(drawable).mutate();
            this.f13881w = mutate;
            mutate.setTintList(this.f13880v);
            PorterDuff.Mode mode = this.f13879u;
            if (mode != null) {
                this.f13881w.setTintMode(mode);
            }
            int i6 = this.f13882y;
            if (i6 == 0) {
                i6 = this.f13881w.getIntrinsicWidth();
            }
            int i9 = this.f13882y;
            if (i9 == 0) {
                i9 = this.f13881w.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f13881w;
            int i10 = this.f13883z;
            int i11 = this.f13871A;
            drawable2.setBounds(i10, i11, i6 + i10, i9 + i11);
            this.f13881w.setVisible(true, z9);
        }
        if (z9) {
            h();
            return;
        }
        Drawable[] a3 = Y.k.a(this);
        Drawable drawable3 = a3[0];
        Drawable drawable4 = a3[1];
        Drawable drawable5 = a3[2];
        int i12 = this.f13875E;
        if (((i12 == 1 || i12 == 2) && drawable3 != this.f13881w) || (((i12 == 3 || i12 == 4) && drawable5 != this.f13881w) || ((i12 == 16 || i12 == 32) && drawable4 != this.f13881w))) {
            h();
        }
    }

    public final boolean isChecked() {
        return this.f13873C;
    }

    public final void j(int i6, int i9) {
        boolean z9;
        boolean z10;
        if (this.f13881w != null && getLayout() != null) {
            int i10 = this.f13875E;
            boolean z11 = true;
            if (i10 == 1 || i10 == 2) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9 || i10 == 3 || i10 == 4) {
                this.f13871A = 0;
                Layout.Alignment actualTextAlignment = getActualTextAlignment();
                int i11 = this.f13875E;
                if (i11 == 1 || i11 == 3 || ((i11 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i11 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
                    this.f13883z = 0;
                    i(false);
                    return;
                }
                int i12 = this.f13882y;
                if (i12 == 0) {
                    i12 = this.f13881w.getIntrinsicWidth();
                }
                int textLayoutWidth = ((((i6 - getTextLayoutWidth()) - ViewCompat.w(this)) - i12) - this.f13872B) - ViewCompat.x(this);
                if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
                    textLayoutWidth /= 2;
                }
                if (ViewCompat.s(this) == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.f13875E != 4) {
                    z11 = false;
                }
                if (z10 != z11) {
                    textLayoutWidth = -textLayoutWidth;
                }
                if (this.f13883z != textLayoutWidth) {
                    this.f13883z = textLayoutWidth;
                    i(false);
                }
            } else if (i10 == 16 || i10 == 32) {
                this.f13883z = 0;
                if (i10 == 16) {
                    this.f13871A = 0;
                    i(false);
                    return;
                }
                int i13 = this.f13882y;
                if (i13 == 0) {
                    i13 = this.f13881w.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i9 - getTextHeight()) - getPaddingTop()) - i13) - this.f13872B) - getPaddingBottom()) / 2);
                if (this.f13871A != max) {
                    this.f13871A = max;
                    i(false);
                }
            }
        }
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g()) {
            i0.v(this, this.f13876q.b(false));
        }
    }

    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (f()) {
            View.mergeDrawableStates(onCreateDrawableState, f13869F);
        }
        if (this.f13873C) {
            View.mergeDrawableStates(onCreateDrawableState, f13870G);
        }
        return onCreateDrawableState;
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f13873C);
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(f());
        accessibilityNodeInfo.setChecked(this.f13873C);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        C1499c cVar;
        super.onLayout(z9, i6, i9, i10, i11);
        if (Build.VERSION.SDK_INT == 21 && (cVar = this.f13876q) != null) {
            int i12 = i11 - i9;
            int i13 = i10 - i6;
            Drawable drawable = cVar.f21275m;
            if (drawable != null) {
                drawable.setBounds(cVar.f21266c, cVar.f21268e, i13 - cVar.f21267d, i12 - cVar.f21269f);
            }
        }
        j(getMeasuredWidth(), getMeasuredHeight());
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C1498b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1498b bVar = (C1498b) parcelable;
        super.onRestoreInstanceState(bVar.f7980a);
        setChecked(bVar.f21261c);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, o3.b, b0.b] */
    public final Parcelable onSaveInstanceState() {
        ? bVar = new C0330b(super.onSaveInstanceState());
        bVar.f21261c = this.f13873C;
        return bVar;
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
        super.onTextChanged(charSequence, i6, i9, i10);
        j(getMeasuredWidth(), getMeasuredHeight());
    }

    public final boolean performClick() {
        if (this.f13876q.f21280r) {
            toggle();
        }
        return super.performClick();
    }

    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f13881w != null) {
            if (this.f13881w.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.x = str;
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundColor(int i6) {
        if (g()) {
            C1499c cVar = this.f13876q;
            if (cVar.b(false) != null) {
                cVar.b(false).setTint(i6);
                return;
            }
            return;
        }
        super.setBackgroundColor(i6);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (!g()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable != getBackground()) {
            C1499c cVar = this.f13876q;
            cVar.f21277o = true;
            ColorStateList colorStateList = cVar.j;
            MaterialButton materialButton = cVar.f21264a;
            materialButton.setSupportBackgroundTintList(colorStateList);
            materialButton.setSupportBackgroundTintMode(cVar.f21272i);
            super.setBackgroundDrawable(drawable);
        } else {
            getBackground().setState(drawable.getState());
        }
    }

    public void setBackgroundResource(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = C1807a.n(getContext(), i6);
        } else {
            drawable = null;
        }
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z9) {
        if (g()) {
            this.f13876q.f21279q = z9;
        }
    }

    public void setChecked(boolean z9) {
        if (f() && isEnabled() && this.f13873C != z9) {
            this.f13873C = z9;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z10 = this.f13873C;
                if (!materialButtonToggleGroup.f13890f) {
                    materialButtonToggleGroup.b(getId(), z10);
                }
            }
            if (!this.f13874D) {
                this.f13874D = true;
                Iterator it = this.f13877s.iterator();
                if (!it.hasNext()) {
                    this.f13874D = false;
                    return;
                }
                throw c.f(it);
            }
        }
    }

    public void setCornerRadius(int i6) {
        if (g()) {
            C1499c cVar = this.f13876q;
            if (!cVar.f21278p || cVar.f21270g != i6) {
                cVar.f21270g = i6;
                cVar.f21278p = true;
                float f9 = (float) i6;
                j f10 = cVar.f21265b.f();
                f10.f1235e = new F3.a(f9);
                f10.f1236f = new F3.a(f9);
                f10.f1237g = new F3.a(f9);
                f10.f1238h = new F3.a(f9);
                cVar.c(f10.a());
            }
        }
    }

    public void setCornerRadiusResource(int i6) {
        if (g()) {
            setCornerRadius(getResources().getDimensionPixelSize(i6));
        }
    }

    public void setElevation(float f9) {
        super.setElevation(f9);
        if (g()) {
            this.f13876q.b(false).k(f9);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f13881w != drawable) {
            this.f13881w = drawable;
            i(true);
            j(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i6) {
        if (this.f13875E != i6) {
            this.f13875E = i6;
            j(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i6) {
        if (this.f13872B != i6) {
            this.f13872B = i6;
            setCompoundDrawablePadding(i6);
        }
    }

    public void setIconResource(int i6) {
        Drawable drawable;
        if (i6 != 0) {
            drawable = C1807a.n(getContext(), i6);
        } else {
            drawable = null;
        }
        setIcon(drawable);
    }

    public void setIconSize(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        } else if (this.f13882y != i6) {
            this.f13882y = i6;
            i(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f13880v != colorStateList) {
            this.f13880v = colorStateList;
            i(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f13879u != mode) {
            this.f13879u = mode;
            i(false);
        }
    }

    public void setIconTintResource(int i6) {
        setIconTint(e.d(getContext(), i6));
    }

    public void setInsetBottom(int i6) {
        C1499c cVar = this.f13876q;
        cVar.d(cVar.f21268e, i6);
    }

    public void setInsetTop(int i6) {
        C1499c cVar = this.f13876q;
        cVar.d(i6, cVar.f21269f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(C1497a aVar) {
        this.f13878t = aVar;
    }

    public void setPressed(boolean z9) {
        C1497a aVar = this.f13878t;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((C1015a) aVar).f16829a).invalidate();
        }
        super.setPressed(z9);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (g()) {
            C1499c cVar = this.f13876q;
            if (cVar.f21274l != colorStateList) {
                cVar.f21274l = colorStateList;
                boolean z9 = C1499c.f21262u;
                MaterialButton materialButton = cVar.f21264a;
                if (z9 && (materialButton.getBackground() instanceof RippleDrawable)) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(D3.d.c(colorStateList));
                } else if (!z9 && (materialButton.getBackground() instanceof b)) {
                    ((b) materialButton.getBackground()).setTintList(D3.d.c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i6) {
        if (g()) {
            setRippleColor(e.d(getContext(), i6));
        }
    }

    public void setShapeAppearanceModel(k kVar) {
        if (g()) {
            this.f13876q.c(kVar);
            return;
        }
        throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
    }

    public void setShouldDrawSurfaceColorStroke(boolean z9) {
        if (g()) {
            C1499c cVar = this.f13876q;
            cVar.f21276n = z9;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (g()) {
            C1499c cVar = this.f13876q;
            if (cVar.f21273k != colorStateList) {
                cVar.f21273k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i6) {
        if (g()) {
            setStrokeColor(e.d(getContext(), i6));
        }
    }

    public void setStrokeWidth(int i6) {
        if (g()) {
            C1499c cVar = this.f13876q;
            if (cVar.f21271h != i6) {
                cVar.f21271h = i6;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i6) {
        if (g()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i6));
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (g()) {
            C1499c cVar = this.f13876q;
            if (cVar.j != colorStateList) {
                cVar.j = colorStateList;
                if (cVar.b(false) != null) {
                    cVar.b(false).setTintList(cVar.j);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (g()) {
            C1499c cVar = this.f13876q;
            if (cVar.f21272i != mode) {
                cVar.f21272i = mode;
                if (cVar.b(false) != null && cVar.f21272i != null) {
                    cVar.b(false).setTintMode(cVar.f21272i);
                    return;
                }
                return;
            }
            return;
        }
        super.setSupportBackgroundTintMode(mode);
    }

    public void setTextAlignment(int i6) {
        super.setTextAlignment(i6);
        j(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z9) {
        this.f13876q.f21280r = z9;
    }

    public final void toggle() {
        setChecked(!this.f13873C);
    }
}
