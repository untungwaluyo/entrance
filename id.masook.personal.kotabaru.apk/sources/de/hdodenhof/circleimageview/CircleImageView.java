package de.hdodenhof.circleimageview;

import F3.x;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import z5.C1910a;

public class CircleImageView extends ImageView {

    /* renamed from: u  reason: collision with root package name */
    public static final ImageView.ScaleType f15807u = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: v  reason: collision with root package name */
    public static final Bitmap.Config f15808v = Bitmap.Config.ARGB_8888;

    /* renamed from: a  reason: collision with root package name */
    public final RectF f15809a = new RectF();

    /* renamed from: b  reason: collision with root package name */
    public final RectF f15810b = new RectF();

    /* renamed from: c  reason: collision with root package name */
    public final Matrix f15811c = new Matrix();

    /* renamed from: d  reason: collision with root package name */
    public final Paint f15812d = new Paint();

    /* renamed from: e  reason: collision with root package name */
    public final Paint f15813e = new Paint();

    /* renamed from: f  reason: collision with root package name */
    public final Paint f15814f = new Paint();

    /* renamed from: g  reason: collision with root package name */
    public int f15815g = -16777216;

    /* renamed from: h  reason: collision with root package name */
    public int f15816h = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f15817i = 0;
    public Bitmap j;

    /* renamed from: k  reason: collision with root package name */
    public BitmapShader f15818k;

    /* renamed from: l  reason: collision with root package name */
    public int f15819l;

    /* renamed from: m  reason: collision with root package name */
    public int f15820m;

    /* renamed from: n  reason: collision with root package name */
    public float f15821n;

    /* renamed from: o  reason: collision with root package name */
    public float f15822o;

    /* renamed from: p  reason: collision with root package name */
    public ColorFilter f15823p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f15824q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f15825r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f15826s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f15827t;

    public CircleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1910a.f24698a, 0, 0);
        this.f15816h = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f15815g = obtainStyledAttributes.getColor(0, -16777216);
        this.f15826s = obtainStyledAttributes.getBoolean(1, false);
        this.f15817i = obtainStyledAttributes.getColor(3, 0);
        obtainStyledAttributes.recycle();
        super.setScaleType(f15807u);
        this.f15824q = true;
        setOutlineProvider(new x(this, 3));
        if (this.f15825r) {
            b();
            this.f15825r = false;
        }
    }

    public final void a() {
        Bitmap bitmap;
        Bitmap bitmap2 = null;
        if (this.f15827t) {
            this.j = null;
        } else {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                if (drawable instanceof BitmapDrawable) {
                    bitmap2 = ((BitmapDrawable) drawable).getBitmap();
                } else {
                    try {
                        boolean z9 = drawable instanceof ColorDrawable;
                        Bitmap.Config config = f15808v;
                        if (z9) {
                            bitmap = Bitmap.createBitmap(2, 2, config);
                        } else {
                            bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), config);
                        }
                        Canvas canvas = new Canvas(bitmap);
                        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        drawable.draw(canvas);
                        bitmap2 = bitmap;
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                }
            }
            this.j = bitmap2;
        }
        b();
    }

    public final void b() {
        float f9;
        float f10;
        int i6;
        if (!this.f15824q) {
            this.f15825r = true;
        } else if (getWidth() != 0 || getHeight() != 0) {
            if (this.j == null) {
                invalidate();
                return;
            }
            Bitmap bitmap = this.j;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f15818k = new BitmapShader(bitmap, tileMode, tileMode);
            Paint paint = this.f15812d;
            paint.setAntiAlias(true);
            paint.setDither(true);
            paint.setFilterBitmap(true);
            paint.setShader(this.f15818k);
            Paint.Style style = Paint.Style.STROKE;
            Paint paint2 = this.f15813e;
            paint2.setStyle(style);
            paint2.setAntiAlias(true);
            paint2.setColor(this.f15815g);
            paint2.setStrokeWidth((float) this.f15816h);
            Paint.Style style2 = Paint.Style.FILL;
            Paint paint3 = this.f15814f;
            paint3.setStyle(style2);
            paint3.setAntiAlias(true);
            paint3.setColor(this.f15817i);
            this.f15820m = this.j.getHeight();
            this.f15819l = this.j.getWidth();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int min = Math.min(width, height);
            float paddingLeft = (((float) (width - min)) / 2.0f) + ((float) getPaddingLeft());
            float paddingTop = (((float) (height - min)) / 2.0f) + ((float) getPaddingTop());
            float f11 = (float) min;
            RectF rectF = new RectF(paddingLeft, paddingTop, paddingLeft + f11, f11 + paddingTop);
            RectF rectF2 = this.f15810b;
            rectF2.set(rectF);
            this.f15822o = Math.min((rectF2.height() - ((float) this.f15816h)) / 2.0f, (rectF2.width() - ((float) this.f15816h)) / 2.0f);
            RectF rectF3 = this.f15809a;
            rectF3.set(rectF2);
            if (!this.f15826s && (i6 = this.f15816h) > 0) {
                float f12 = ((float) i6) - 1.0f;
                rectF3.inset(f12, f12);
            }
            this.f15821n = Math.min(rectF3.height() / 2.0f, rectF3.width() / 2.0f);
            if (paint != null) {
                paint.setColorFilter(this.f15823p);
            }
            Matrix matrix = this.f15811c;
            matrix.set((Matrix) null);
            float f13 = 0.0f;
            if (rectF3.height() * ((float) this.f15819l) > rectF3.width() * ((float) this.f15820m)) {
                f10 = rectF3.height() / ((float) this.f15820m);
                f13 = (rectF3.width() - (((float) this.f15819l) * f10)) * 0.5f;
                f9 = 0.0f;
            } else {
                f10 = rectF3.width() / ((float) this.f15819l);
                f9 = (rectF3.height() - (((float) this.f15820m) * f10)) * 0.5f;
            }
            matrix.setScale(f10, f10);
            matrix.postTranslate(((float) ((int) (f13 + 0.5f))) + rectF3.left, ((float) ((int) (f9 + 0.5f))) + rectF3.top);
            this.f15818k.setLocalMatrix(matrix);
            invalidate();
        }
    }

    public int getBorderColor() {
        return this.f15815g;
    }

    public int getBorderWidth() {
        return this.f15816h;
    }

    public int getCircleBackgroundColor() {
        return this.f15817i;
    }

    public ColorFilter getColorFilter() {
        return this.f15823p;
    }

    public ImageView.ScaleType getScaleType() {
        return f15807u;
    }

    public final void onDraw(Canvas canvas) {
        if (this.f15827t) {
            super.onDraw(canvas);
        } else if (this.j != null) {
            int i6 = this.f15817i;
            RectF rectF = this.f15809a;
            if (i6 != 0) {
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), this.f15821n, this.f15814f);
            }
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), this.f15821n, this.f15812d);
            if (this.f15816h > 0) {
                RectF rectF2 = this.f15810b;
                canvas.drawCircle(rectF2.centerX(), rectF2.centerY(), this.f15822o, this.f15813e);
            }
        }
    }

    public final void onSizeChanged(int i6, int i9, int i10, int i11) {
        super.onSizeChanged(i6, i9, i10, i11);
        b();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x003a, code lost:
        if ((java.lang.Math.pow((double) (r1 - r2.centerY()), 2.0d) + java.lang.Math.pow((double) (r0 - r2.centerX()), 2.0d)) <= java.lang.Math.pow((double) r7.f15822o, 2.0d)) goto L_0x003c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.f15827t
            if (r0 == 0) goto L_0x0009
            boolean r8 = super.onTouchEvent(r8)
            return r8
        L_0x0009:
            float r0 = r8.getX()
            float r1 = r8.getY()
            android.graphics.RectF r2 = r7.f15810b
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L_0x001a
            goto L_0x003c
        L_0x001a:
            float r3 = r2.centerX()
            float r0 = r0 - r3
            double r3 = (double) r0
            r5 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r3 = java.lang.Math.pow(r3, r5)
            float r0 = r2.centerY()
            float r1 = r1 - r0
            double r0 = (double) r1
            double r0 = java.lang.Math.pow(r0, r5)
            double r0 = r0 + r3
            float r2 = r7.f15822o
            double r2 = (double) r2
            double r2 = java.lang.Math.pow(r2, r5)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 > 0) goto L_0x0044
        L_0x003c:
            boolean r8 = super.onTouchEvent(r8)
            if (r8 == 0) goto L_0x0044
            r8 = 1
            goto L_0x0045
        L_0x0044:
            r8 = 0
        L_0x0045:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: de.hdodenhof.circleimageview.CircleImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAdjustViewBounds(boolean z9) {
        if (z9) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(int i6) {
        if (i6 != this.f15815g) {
            this.f15815g = i6;
            this.f15813e.setColor(i6);
            invalidate();
        }
    }

    public void setBorderOverlay(boolean z9) {
        if (z9 != this.f15826s) {
            this.f15826s = z9;
            b();
        }
    }

    public void setBorderWidth(int i6) {
        if (i6 != this.f15816h) {
            this.f15816h = i6;
            b();
        }
    }

    public void setCircleBackgroundColor(int i6) {
        if (i6 != this.f15817i) {
            this.f15817i = i6;
            this.f15814f.setColor(i6);
            invalidate();
        }
    }

    public void setCircleBackgroundColorResource(int i6) {
        setCircleBackgroundColor(getContext().getResources().getColor(i6));
    }

    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.f15823p) {
            this.f15823p = colorFilter;
            Paint paint = this.f15812d;
            if (paint != null) {
                paint.setColorFilter(colorFilter);
            }
            invalidate();
        }
    }

    public void setDisableCircularTransformation(boolean z9) {
        if (this.f15827t != z9) {
            this.f15827t = z9;
            a();
        }
    }

    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        a();
    }

    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        a();
    }

    public void setImageResource(int i6) {
        super.setImageResource(i6);
        a();
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        a();
    }

    public final void setPadding(int i6, int i9, int i10, int i11) {
        super.setPadding(i6, i9, i10, i11);
        b();
    }

    public final void setPaddingRelative(int i6, int i9, int i10, int i11) {
        super.setPaddingRelative(i6, i9, i10, i11);
        b();
    }

    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != f15807u) {
            throw new IllegalArgumentException("ScaleType " + scaleType + " not supported.");
        }
    }
}
