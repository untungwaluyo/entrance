package x3;

import F3.c;
import F3.k;
import F3.l;
import F3.m;
import U1.b;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.datastore.preferences.protobuf.i0;
import y1.C1868e;

/* renamed from: x3.a  reason: case insensitive filesystem */
public final class C1837a extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final m f24067a = l.f1254a;

    /* renamed from: b  reason: collision with root package name */
    public final Paint f24068b;

    /* renamed from: c  reason: collision with root package name */
    public final Path f24069c = new Path();

    /* renamed from: d  reason: collision with root package name */
    public final Rect f24070d = new Rect();

    /* renamed from: e  reason: collision with root package name */
    public final RectF f24071e = new RectF();

    /* renamed from: f  reason: collision with root package name */
    public final RectF f24072f = new RectF();

    /* renamed from: g  reason: collision with root package name */
    public final b f24073g = new b(this);

    /* renamed from: h  reason: collision with root package name */
    public float f24074h;

    /* renamed from: i  reason: collision with root package name */
    public int f24075i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public int f24076k;

    /* renamed from: l  reason: collision with root package name */
    public int f24077l;

    /* renamed from: m  reason: collision with root package name */
    public int f24078m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f24079n = true;

    /* renamed from: o  reason: collision with root package name */
    public k f24080o;

    /* renamed from: p  reason: collision with root package name */
    public ColorStateList f24081p;

    public C1837a(k kVar) {
        this.f24080o = kVar;
        Paint paint = new Paint(1);
        this.f24068b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void draw(Canvas canvas) {
        boolean z9 = this.f24079n;
        Paint paint = this.f24068b;
        Rect rect = this.f24070d;
        if (z9) {
            copyBounds(rect);
            float height = this.f24074h / ((float) rect.height());
            paint.setShader(new LinearGradient(0.0f, (float) rect.top, 0.0f, (float) rect.bottom, new int[]{M.b.b(this.f24075i, this.f24078m), M.b.b(this.j, this.f24078m), M.b.b(M.b.d(this.j, 0), this.f24078m), M.b.b(M.b.d(this.f24077l, 0), this.f24078m), M.b.b(this.f24077l, this.f24078m), M.b.b(this.f24076k, this.f24078m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP));
            this.f24079n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f24071e;
        rectF.set(rect);
        c cVar = this.f24080o.f1247e;
        RectF rectF2 = this.f24072f;
        rectF2.set(getBounds());
        float min = Math.min(cVar.a(rectF2), rectF.width() / 2.0f);
        k kVar = this.f24080o;
        rectF2.set(getBounds());
        if (kVar.e(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, min, min, paint);
        }
    }

    public final Drawable.ConstantState getConstantState() {
        return this.f24073g;
    }

    public final int getOpacity() {
        if (this.f24074h > 0.0f) {
            return -3;
        }
        return -2;
    }

    public final void getOutline(Outline outline) {
        k kVar = this.f24080o;
        RectF rectF = this.f24072f;
        rectF.set(getBounds());
        if (kVar.e(rectF)) {
            c cVar = this.f24080o.f1247e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), cVar.a(rectF));
            return;
        }
        Rect rect = this.f24070d;
        copyBounds(rect);
        RectF rectF2 = this.f24071e;
        rectF2.set(rect);
        k kVar2 = this.f24080o;
        Path path = this.f24069c;
        this.f24067a.a(kVar2, 1.0f, rectF2, (C1868e) null, path);
        i0.u(outline, path);
    }

    public final boolean getPadding(Rect rect) {
        k kVar = this.f24080o;
        RectF rectF = this.f24072f;
        rectF.set(getBounds());
        if (!kVar.e(rectF)) {
            return true;
        }
        int round = Math.round(this.f24074h);
        rect.set(round, round, round, round);
        return true;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList = this.f24081p;
        if ((colorStateList == null || !colorStateList.isStateful()) && !super.isStateful()) {
            return false;
        }
        return true;
    }

    public final void onBoundsChange(Rect rect) {
        this.f24079n = true;
    }

    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f24081p;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f24078m)) == this.f24078m)) {
            this.f24079n = true;
            this.f24078m = colorForState;
        }
        if (this.f24079n) {
            invalidateSelf();
        }
        return this.f24079n;
    }

    public final void setAlpha(int i6) {
        this.f24068b.setAlpha(i6);
        invalidateSelf();
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f24068b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
