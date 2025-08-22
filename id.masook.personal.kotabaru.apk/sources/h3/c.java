package H3;

import F3.k;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.d;

public abstract class c extends FrameLayout {

    /* renamed from: i  reason: collision with root package name */
    public static final b f1982i = new b(0);

    /* renamed from: a  reason: collision with root package name */
    public final k f1983a;

    /* renamed from: b  reason: collision with root package name */
    public int f1984b;

    /* renamed from: c  reason: collision with root package name */
    public final float f1985c;

    /* renamed from: d  reason: collision with root package name */
    public final float f1986d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1987e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1988f;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f1989g;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f1990h;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: F3.g} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: android.graphics.drawable.GradientDrawable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            r0 = 0
            android.content.Context r5 = M3.a.a(r5, r6, r0, r0)
            r4.<init>(r5, r6)
            android.content.Context r5 = r4.getContext()
            int[] r1 = g3.C0975a.f16313I
            android.content.res.TypedArray r1 = r5.obtainStyledAttributes(r6, r1)
            r2 = 6
            boolean r3 = r1.hasValue(r2)
            if (r3 == 0) goto L_0x0021
            int r2 = r1.getDimensionPixelSize(r2, r0)
            float r2 = (float) r2
            androidx.core.view.ViewCompat.i0(r4, r2)
        L_0x0021:
            r2 = 2
            int r2 = r1.getInt(r2, r0)
            r4.f1984b = r2
            r2 = 8
            boolean r2 = r1.hasValue(r2)
            if (r2 != 0) goto L_0x0038
            r2 = 9
            boolean r2 = r1.hasValue(r2)
            if (r2 == 0) goto L_0x0042
        L_0x0038:
            F3.j r6 = F3.k.c(r5, r6, r0, r0)
            F3.k r6 = r6.a()
            r4.f1983a = r6
        L_0x0042:
            r6 = 3
            r2 = 1065353216(0x3f800000, float:1.0)
            float r6 = r1.getFloat(r6, r2)
            r4.f1985c = r6
            r6 = 4
            android.content.res.ColorStateList r5 = com.bumptech.glide.d.j(r5, r1, r6)
            r4.setBackgroundTintList(r5)
            r5 = 5
            r6 = -1
            int r5 = r1.getInt(r5, r6)
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r5 = y3.D.j(r5, r3)
            r4.setBackgroundTintMode(r5)
            r5 = 1
            float r2 = r1.getFloat(r5, r2)
            r4.f1986d = r2
            int r2 = r1.getDimensionPixelSize(r0, r6)
            r4.f1987e = r2
            r2 = 7
            int r6 = r1.getDimensionPixelSize(r2, r6)
            r4.f1988f = r6
            r1.recycle()
            H3.b r6 = f1982i
            r4.setOnTouchListener(r6)
            r4.setFocusable(r5)
            android.graphics.drawable.Drawable r5 = r4.getBackground()
            if (r5 != 0) goto L_0x00e1
            float r5 = r4.getBackgroundOverlayColorAlpha()
            r6 = 2130903354(0x7f03013a, float:1.7413524E38)
            int r6 = K5.e.o(r4, r6)
            r1 = 2130903331(0x7f030123, float:1.7413477E38)
            int r1 = K5.e.o(r4, r1)
            int r5 = K5.e.t(r5, r6, r1)
            F3.k r6 = r4.f1983a
            if (r6 == 0) goto L_0x00b0
            int r0 = H3.d.f1991a
            F3.g r0 = new F3.g
            r0.<init>((F3.k) r6)
            android.content.res.ColorStateList r5 = android.content.res.ColorStateList.valueOf(r5)
            r0.l(r5)
            goto L_0x00cc
        L_0x00b0:
            android.content.res.Resources r6 = r4.getResources()
            int r1 = H3.d.f1991a
            r1 = 2131101090(0x7f0605a2, float:1.781458E38)
            float r6 = r6.getDimension(r1)
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            r1.setShape(r0)
            r1.setCornerRadius(r6)
            r1.setColor(r5)
            r0 = r1
        L_0x00cc:
            android.content.res.ColorStateList r5 = r4.f1989g
            if (r5 == 0) goto L_0x00da
            android.graphics.drawable.Drawable r5 = com.bumptech.glide.d.H(r0)
            android.content.res.ColorStateList r6 = r4.f1989g
            r5.setTintList(r6)
            goto L_0x00de
        L_0x00da:
            android.graphics.drawable.Drawable r5 = com.bumptech.glide.d.H(r0)
        L_0x00de:
            androidx.core.view.ViewCompat.f0(r4, r5)
        L_0x00e1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H3.c.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public float getActionTextColorAlpha() {
        return this.f1986d;
    }

    public int getAnimationMode() {
        return this.f1984b;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f1985c;
    }

    public int getMaxInlineActionWidth() {
        return this.f1988f;
    }

    public int getMaxWidth() {
        return this.f1987e;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewCompat.Z(this);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
    }

    public void onMeasure(int i6, int i9) {
        super.onMeasure(i6, i9);
        int i10 = this.f1987e;
        if (i10 > 0 && getMeasuredWidth() > i10) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), i9);
        }
    }

    public void setAnimationMode(int i6) {
        this.f1984b = i6;
    }

    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    public void setBackgroundDrawable(Drawable drawable) {
        if (!(drawable == null || this.f1989g == null)) {
            drawable = d.H(drawable.mutate());
            drawable.setTintList(this.f1989g);
            drawable.setTintMode(this.f1990h);
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f1989g = colorStateList;
        if (getBackground() != null) {
            Drawable H8 = d.H(getBackground().mutate());
            H8.setTintList(colorStateList);
            H8.setTintMode(this.f1990h);
            if (H8 != getBackground()) {
                super.setBackgroundDrawable(H8);
            }
        }
    }

    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f1990h = mode;
        if (getBackground() != null) {
            Drawable H8 = d.H(getBackground().mutate());
            H8.setTintMode(mode);
            if (H8 != getBackground()) {
                super.setBackgroundDrawable(H8);
            }
        }
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        b bVar;
        if (onClickListener != null) {
            bVar = null;
        } else {
            bVar = f1982i;
        }
        setOnTouchListener(bVar);
        super.setOnClickListener(onClickListener);
    }

    private void setBaseTransientBottomBar(d dVar) {
    }
}
