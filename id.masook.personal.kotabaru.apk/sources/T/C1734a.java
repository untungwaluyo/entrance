package t;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: t.a  reason: case insensitive filesystem */
public final class C1734a extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public float f23322a;

    /* renamed from: b  reason: collision with root package name */
    public final Paint f23323b;

    /* renamed from: c  reason: collision with root package name */
    public final RectF f23324c;

    /* renamed from: d  reason: collision with root package name */
    public final Rect f23325d;

    /* renamed from: e  reason: collision with root package name */
    public float f23326e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f23327f = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f23328g = true;

    /* renamed from: h  reason: collision with root package name */
    public ColorStateList f23329h;

    /* renamed from: i  reason: collision with root package name */
    public PorterDuffColorFilter f23330i;
    public ColorStateList j;

    /* renamed from: k  reason: collision with root package name */
    public PorterDuff.Mode f23331k = PorterDuff.Mode.SRC_IN;

    public C1734a(ColorStateList colorStateList, float f9) {
        this.f23322a = f9;
        Paint paint = new Paint(5);
        this.f23323b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f23329h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f23329h.getDefaultColor()));
        this.f23324c = new RectF();
        this.f23325d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f23324c;
        rectF.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
        Rect rect2 = this.f23325d;
        rect2.set(rect);
        if (this.f23327f) {
            rect2.inset((int) Math.ceil((double) C1735b.a(this.f23326e, this.f23322a, this.f23328g)), (int) Math.ceil((double) C1735b.b(this.f23326e, this.f23322a, this.f23328g)));
            rectF.set(rect2);
        }
    }

    public final void draw(Canvas canvas) {
        boolean z9;
        Paint paint = this.f23323b;
        if (this.f23330i == null || paint.getColorFilter() != null) {
            z9 = false;
        } else {
            paint.setColorFilter(this.f23330i);
            z9 = true;
        }
        RectF rectF = this.f23324c;
        float f9 = this.f23322a;
        canvas.drawRoundRect(rectF, f9, f9, paint);
        if (z9) {
            paint.setColorFilter((ColorFilter) null);
        }
    }

    public final int getOpacity() {
        return -3;
    }

    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f23325d, this.f23322a);
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.j;
        if ((colorStateList2 == null || !colorStateList2.isStateful()) && (((colorStateList = this.f23329h) == null || !colorStateList.isStateful()) && !super.isStateful())) {
            return false;
        }
        return true;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    public final boolean onStateChange(int[] iArr) {
        boolean z9;
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f23329h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f23323b;
        if (colorForState != paint.getColor()) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.j;
        if (colorStateList2 == null || (mode = this.f23331k) == null) {
            return z9;
        }
        this.f23330i = a(colorStateList2, mode);
        return true;
    }

    public final void setAlpha(int i6) {
        this.f23323b.setAlpha(i6);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f23323b.setColorFilter(colorFilter);
    }

    public final void setTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        this.f23330i = a(colorStateList, this.f23331k);
        invalidateSelf();
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        this.f23331k = mode;
        this.f23330i = a(this.j, mode);
        invalidateSelf();
    }
}
