package y3;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;
import g3.C0975a;

/* renamed from: y3.e  reason: case insensitive filesystem */
public abstract class C1878e extends LinearLayoutCompat {

    /* renamed from: p  reason: collision with root package name */
    public Drawable f24461p;

    /* renamed from: q  reason: collision with root package name */
    public final Rect f24462q = new Rect();

    /* renamed from: r  reason: collision with root package name */
    public final Rect f24463r = new Rect();

    /* renamed from: s  reason: collision with root package name */
    public int f24464s = 119;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f24465t = true;

    /* renamed from: u  reason: collision with root package name */
    public boolean f24466u = false;

    public C1878e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        int[] iArr = C0975a.f16331n;
        D.a(context, attributeSet, 0, 0);
        D.b(context, attributeSet, iArr, 0, 0, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        this.f24464s = obtainStyledAttributes.getInt(1, this.f24464s);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f24465t = obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.recycle();
    }

    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f24461p;
        if (drawable != null) {
            if (this.f24466u) {
                this.f24466u = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z9 = this.f24465t;
                Rect rect = this.f24462q;
                if (z9) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i6 = this.f24464s;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f24463r;
                Gravity.apply(i6, intrinsicWidth, intrinsicHeight, rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    public final void drawableHotspotChanged(float f9, float f10) {
        super.drawableHotspotChanged(f9, f10);
        Drawable drawable = this.f24461p;
        if (drawable != null) {
            drawable.setHotspot(f9, f10);
        }
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f24461p;
        if (drawable != null && drawable.isStateful()) {
            this.f24461p.setState(getDrawableState());
        }
    }

    public Drawable getForeground() {
        return this.f24461p;
    }

    public int getForegroundGravity() {
        return this.f24464s;
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f24461p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public final void onLayout(boolean z9, int i6, int i9, int i10, int i11) {
        super.onLayout(z9, i6, i9, i10, i11);
        this.f24466u = z9 | this.f24466u;
    }

    public final void onSizeChanged(int i6, int i9, int i10, int i11) {
        super.onSizeChanged(i6, i9, i10, i11);
        this.f24466u = true;
    }

    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f24461p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
                unscheduleDrawable(this.f24461p);
            }
            this.f24461p = drawable;
            this.f24466u = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f24464s == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    public void setForegroundGravity(int i6) {
        if (this.f24464s != i6) {
            if ((8388615 & i6) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & 112) == 0) {
                i6 |= 48;
            }
            this.f24464s = i6;
            if (i6 == 119 && this.f24461p != null) {
                this.f24461p.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable) || drawable == this.f24461p) {
            return true;
        }
        return false;
    }
}
