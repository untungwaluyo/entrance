package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

public abstract class RoundedBitmapDrawable extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f7230a;

    /* renamed from: b  reason: collision with root package name */
    public final int f7231b = 160;

    /* renamed from: c  reason: collision with root package name */
    public final int f7232c = 119;

    /* renamed from: d  reason: collision with root package name */
    public final Paint f7233d = new Paint(3);

    /* renamed from: e  reason: collision with root package name */
    public final BitmapShader f7234e;

    /* renamed from: f  reason: collision with root package name */
    public final Matrix f7235f = new Matrix();

    /* renamed from: g  reason: collision with root package name */
    public final Rect f7236g = new Rect();

    /* renamed from: h  reason: collision with root package name */
    public final RectF f7237h = new RectF();

    /* renamed from: i  reason: collision with root package name */
    public boolean f7238i = true;
    public final int j;

    /* renamed from: k  reason: collision with root package name */
    public final int f7239k;

    public RoundedBitmapDrawable(Resources resources, Bitmap bitmap) {
        if (resources != null) {
            this.f7231b = resources.getDisplayMetrics().densityDpi;
        }
        this.f7230a = bitmap;
        if (bitmap != null) {
            int i6 = this.f7231b;
            this.j = bitmap.getScaledWidth(i6);
            this.f7239k = bitmap.getScaledHeight(i6);
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f7234e = new BitmapShader(bitmap, tileMode, tileMode);
            return;
        }
        this.f7239k = -1;
        this.j = -1;
        this.f7234e = null;
    }

    public void a(int i6, int i9, int i10, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    public final void b() {
        if (this.f7238i) {
            a(this.f7232c, this.j, this.f7239k, getBounds(), this.f7236g);
            RectF rectF = this.f7237h;
            rectF.set(this.f7236g);
            BitmapShader bitmapShader = this.f7234e;
            if (bitmapShader != null) {
                Matrix matrix = this.f7235f;
                matrix.setTranslate(rectF.left, rectF.top);
                float width = rectF.width();
                Bitmap bitmap = this.f7230a;
                matrix.preScale(width / ((float) bitmap.getWidth()), rectF.height() / ((float) bitmap.getHeight()));
                bitmapShader.setLocalMatrix(matrix);
                this.f7233d.setShader(bitmapShader);
            }
            this.f7238i = false;
        }
    }

    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.f7230a;
        if (bitmap != null) {
            b();
            Paint paint = this.f7233d;
            if (paint.getShader() == null) {
                canvas.drawBitmap(bitmap, (Rect) null, this.f7236g, paint);
            } else {
                canvas.drawRoundRect(this.f7237h, 0.0f, 0.0f, paint);
            }
        }
    }

    public final int getAlpha() {
        return this.f7233d.getAlpha();
    }

    public final ColorFilter getColorFilter() {
        return this.f7233d.getColorFilter();
    }

    public final int getIntrinsicHeight() {
        return this.f7239k;
    }

    public final int getIntrinsicWidth() {
        return this.j;
    }

    public final int getOpacity() {
        Bitmap bitmap;
        if (this.f7232c != 119 || (bitmap = this.f7230a) == null || bitmap.hasAlpha() || this.f7233d.getAlpha() < 255) {
            return -3;
        }
        return -1;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f7238i = true;
    }

    public final void setAlpha(int i6) {
        Paint paint = this.f7233d;
        if (i6 != paint.getAlpha()) {
            paint.setAlpha(i6);
            invalidateSelf();
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f7233d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final void setDither(boolean z9) {
        this.f7233d.setDither(z9);
        invalidateSelf();
    }

    public final void setFilterBitmap(boolean z9) {
        this.f7233d.setFilterBitmap(z9);
        invalidateSelf();
    }
}
