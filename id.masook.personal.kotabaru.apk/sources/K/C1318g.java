package k;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.h;
import android.util.AttributeSet;
import com.bumptech.glide.d;
import h.C1014a;
import id.masook.personal.kotabaru.R;

/* renamed from: k.g  reason: case insensitive filesystem */
public final class C1318g extends Drawable {

    /* renamed from: m  reason: collision with root package name */
    public static final float f19853m = ((float) Math.toRadians(45.0d));

    /* renamed from: a  reason: collision with root package name */
    public final Paint f19854a;

    /* renamed from: b  reason: collision with root package name */
    public final float f19855b;

    /* renamed from: c  reason: collision with root package name */
    public final float f19856c;

    /* renamed from: d  reason: collision with root package name */
    public final float f19857d;

    /* renamed from: e  reason: collision with root package name */
    public final float f19858e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f19859f;

    /* renamed from: g  reason: collision with root package name */
    public final Path f19860g = new Path();

    /* renamed from: h  reason: collision with root package name */
    public final int f19861h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f19862i = false;
    public float j;

    /* renamed from: k  reason: collision with root package name */
    public final float f19863k;

    /* renamed from: l  reason: collision with root package name */
    public final int f19864l = 2;

    public C1318g(Context context) {
        Paint paint = new Paint();
        this.f19854a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes((AttributeSet) null, C1014a.f16817n, R.attr.drawerArrowStyle, 2131886301);
        int color = obtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = obtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.f19863k = (float) (Math.cos((double) f19853m) * ((double) (dimension / 2.0f)));
            invalidateSelf();
        }
        boolean z9 = obtainStyledAttributes.getBoolean(6, true);
        if (this.f19859f != z9) {
            this.f19859f = z9;
            invalidateSelf();
        }
        float round = (float) Math.round(obtainStyledAttributes.getDimension(5, 0.0f));
        if (round != this.f19858e) {
            this.f19858e = round;
            invalidateSelf();
        }
        this.f19861h = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f19856c = (float) Math.round(obtainStyledAttributes.getDimension(2, 0.0f));
        this.f19855b = (float) Math.round(obtainStyledAttributes.getDimension(0, 0.0f));
        this.f19857d = obtainStyledAttributes.getDimension(1, 0.0f);
        obtainStyledAttributes.recycle();
    }

    public static float a(float f9, float f10, float f11) {
        return h.g(f10, f9, f11, f9);
    }

    public final void draw(Canvas canvas) {
        float f9;
        float f10;
        int i6;
        Canvas canvas2 = canvas;
        Rect bounds = getBounds();
        int i9 = this.f19864l;
        boolean z9 = false;
        if (i9 != 0 && (i9 == 1 || (i9 == 3 ? d.p(this) == 0 : d.p(this) == 1))) {
            z9 = true;
        }
        float f11 = this.f19855b;
        float sqrt = (float) Math.sqrt((double) (f11 * f11 * 2.0f));
        float f12 = this.j;
        float f13 = this.f19856c;
        float a3 = a(f13, sqrt, f12);
        float a7 = a(f13, this.f19857d, this.j);
        float round = (float) Math.round(a(0.0f, this.f19863k, this.j));
        float a9 = a(0.0f, f19853m, this.j);
        if (z9) {
            f9 = 0.0f;
        } else {
            f9 = -180.0f;
        }
        if (z9) {
            f10 = 180.0f;
        } else {
            f10 = 0.0f;
        }
        float a10 = a(f9, f10, this.j);
        double d9 = (double) a3;
        float f14 = a10;
        double d10 = (double) a9;
        boolean z10 = z9;
        float round2 = (float) Math.round(Math.cos(d10) * d9);
        float round3 = (float) Math.round(Math.sin(d10) * d9);
        Path path = this.f19860g;
        path.rewind();
        float f15 = this.f19858e;
        Paint paint = this.f19854a;
        float a11 = a(paint.getStrokeWidth() + f15, -this.f19863k, this.j);
        float f16 = (-a7) / 2.0f;
        path.moveTo(f16 + round, 0.0f);
        path.rLineTo(a7 - (round * 2.0f), 0.0f);
        path.moveTo(f16, a11);
        path.rLineTo(round2, round3);
        path.moveTo(f16, -a11);
        path.rLineTo(round2, -round3);
        path.close();
        canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        float height = ((float) bounds.height()) - (3.0f * strokeWidth);
        float f17 = this.f19858e;
        float centerX = (float) bounds.centerX();
        canvas2.translate(centerX, (strokeWidth * 1.5f) + f17 + ((float) ((((int) (height - (2.0f * f17))) / 4) * 2)));
        if (this.f19859f) {
            if (this.f19862i ^ z10) {
                i6 = -1;
            } else {
                i6 = 1;
            }
            canvas2.rotate(f14 * ((float) i6));
        } else if (z10) {
            canvas2.rotate(180.0f);
        }
        canvas2.drawPath(path, paint);
        canvas.restore();
    }

    public final int getIntrinsicHeight() {
        return this.f19861h;
    }

    public final int getIntrinsicWidth() {
        return this.f19861h;
    }

    public final int getOpacity() {
        return -3;
    }

    public final void setAlpha(int i6) {
        Paint paint = this.f19854a;
        if (i6 != paint.getAlpha()) {
            paint.setAlpha(i6);
            invalidateSelf();
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f19854a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
