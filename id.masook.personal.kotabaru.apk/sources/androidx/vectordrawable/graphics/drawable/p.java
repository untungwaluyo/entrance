package androidx.vectordrawable.graphics.drawable;

import L.b;
import L.c;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.bumptech.glide.d;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import u.e;

public final class p extends g {
    public static final PorterDuff.Mode j = PorterDuff.Mode.SRC_IN;

    /* renamed from: b  reason: collision with root package name */
    public n f7890b;

    /* renamed from: c  reason: collision with root package name */
    public PorterDuffColorFilter f7891c;

    /* renamed from: d  reason: collision with root package name */
    public ColorFilter f7892d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7893e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f7894f = true;

    /* renamed from: g  reason: collision with root package name */
    public final float[] f7895g = new float[9];

    /* renamed from: h  reason: collision with root package name */
    public final Matrix f7896h = new Matrix();

    /* renamed from: i  reason: collision with root package name */
    public final Rect f7897i = new Rect();

    /* JADX WARNING: type inference failed for: r0v5, types: [android.graphics.drawable.Drawable$ConstantState, androidx.vectordrawable.graphics.drawable.n] */
    public p() {
        ? constantState = new Drawable.ConstantState();
        constantState.f7880c = null;
        constantState.f7881d = j;
        constantState.f7879b = new m();
        this.f7890b = constantState;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final boolean canApplyTheme() {
        Drawable drawable = this.f7839a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    public final void draw(Canvas canvas) {
        Paint paint;
        Canvas canvas2 = canvas;
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.draw(canvas2);
            return;
        }
        Rect rect = this.f7897i;
        copyBounds(rect);
        if (rect.width() > 0 && rect.height() > 0) {
            ColorFilter colorFilter = this.f7892d;
            if (colorFilter == null) {
                colorFilter = this.f7891c;
            }
            Matrix matrix = this.f7896h;
            canvas2.getMatrix(matrix);
            float[] fArr = this.f7895g;
            matrix.getValues(fArr);
            float abs = Math.abs(fArr[0]);
            float abs2 = Math.abs(fArr[4]);
            float abs3 = Math.abs(fArr[1]);
            float abs4 = Math.abs(fArr[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (((float) rect.width()) * abs));
            int min2 = Math.min(2048, (int) (((float) rect.height()) * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas2.translate((float) rect.left, (float) rect.top);
                if (isAutoMirrored() && d.p(this) == 1) {
                    canvas2.translate((float) rect.width(), 0.0f);
                    canvas2.scale(-1.0f, 1.0f);
                }
                rect.offsetTo(0, 0);
                n nVar = this.f7890b;
                Bitmap bitmap = nVar.f7883f;
                if (!(bitmap != null && min == bitmap.getWidth() && min2 == nVar.f7883f.getHeight())) {
                    nVar.f7883f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    nVar.f7887k = true;
                }
                if (!this.f7894f) {
                    n nVar2 = this.f7890b;
                    nVar2.f7883f.eraseColor(0);
                    Canvas canvas3 = new Canvas(nVar2.f7883f);
                    m mVar = nVar2.f7879b;
                    mVar.a(mVar.f7870g, m.f7863p, canvas3, min, min2);
                } else {
                    n nVar3 = this.f7890b;
                    if (!(!nVar3.f7887k && nVar3.f7884g == nVar3.f7880c && nVar3.f7885h == nVar3.f7881d && nVar3.j == nVar3.f7882e && nVar3.f7886i == nVar3.f7879b.getRootAlpha())) {
                        n nVar4 = this.f7890b;
                        nVar4.f7883f.eraseColor(0);
                        Canvas canvas4 = new Canvas(nVar4.f7883f);
                        m mVar2 = nVar4.f7879b;
                        mVar2.a(mVar2.f7870g, m.f7863p, canvas4, min, min2);
                        n nVar5 = this.f7890b;
                        nVar5.f7884g = nVar5.f7880c;
                        nVar5.f7885h = nVar5.f7881d;
                        nVar5.f7886i = nVar5.f7879b.getRootAlpha();
                        nVar5.j = nVar5.f7882e;
                        nVar5.f7887k = false;
                    }
                }
                n nVar6 = this.f7890b;
                if (nVar6.f7879b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (nVar6.f7888l == null) {
                        Paint paint2 = new Paint();
                        nVar6.f7888l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    nVar6.f7888l.setAlpha(nVar6.f7879b.getRootAlpha());
                    nVar6.f7888l.setColorFilter(colorFilter);
                    paint = nVar6.f7888l;
                }
                canvas2.drawBitmap(nVar6.f7883f, (Rect) null, rect, paint);
                canvas2.restoreToCount(save);
            }
        }
    }

    public final int getAlpha() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.f7890b.f7879b.getRootAlpha();
    }

    public final int getChangingConfigurations() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.f7890b.getChangingConfigurations();
    }

    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getColorFilter();
        }
        return this.f7892d;
    }

    public final Drawable.ConstantState getConstantState() {
        if (this.f7839a != null && Build.VERSION.SDK_INT >= 24) {
            return new o(this.f7839a.getConstantState());
        }
        this.f7890b.f7878a = getChangingConfigurations();
        return this.f7890b;
    }

    public final int getIntrinsicHeight() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.f7890b.f7879b.f7872i;
    }

    public final int getIntrinsicWidth() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.f7890b.f7879b.f7871h;
    }

    public final int getOpacity() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
        }
    }

    public final void invalidateSelf() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    public final boolean isAutoMirrored() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.f7890b.f7882e;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            n nVar = this.f7890b;
            if (nVar != null) {
                m mVar = nVar.f7879b;
                if (mVar.f7876n == null) {
                    mVar.f7876n = Boolean.valueOf(mVar.f7870g.a());
                }
                if (mVar.f7876n.booleanValue() || ((colorStateList = this.f7890b.f7880c) != null && colorStateList.isStateful())) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [android.graphics.drawable.Drawable$ConstantState, androidx.vectordrawable.graphics.drawable.n] */
    public final Drawable mutate() {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f7893e && super.mutate() == this) {
            n nVar = this.f7890b;
            ? constantState = new Drawable.ConstantState();
            constantState.f7880c = null;
            constantState.f7881d = j;
            if (nVar != null) {
                constantState.f7878a = nVar.f7878a;
                m mVar = new m(nVar.f7879b);
                constantState.f7879b = mVar;
                if (nVar.f7879b.f7868e != null) {
                    mVar.f7868e = new Paint(nVar.f7879b.f7868e);
                }
                if (nVar.f7879b.f7867d != null) {
                    constantState.f7879b.f7867d = new Paint(nVar.f7879b.f7867d);
                }
                constantState.f7880c = nVar.f7880c;
                constantState.f7881d = nVar.f7881d;
                constantState.f7882e = nVar.f7882e;
            }
            this.f7890b = constantState;
            this.f7893e = true;
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public final boolean onStateChange(int[] iArr) {
        boolean z9;
        PorterDuff.Mode mode;
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        n nVar = this.f7890b;
        ColorStateList colorStateList = nVar.f7880c;
        if (colorStateList == null || (mode = nVar.f7881d) == null) {
            z9 = false;
        } else {
            this.f7891c = a(colorStateList, mode);
            invalidateSelf();
            z9 = true;
        }
        m mVar = nVar.f7879b;
        if (mVar.f7876n == null) {
            mVar.f7876n = Boolean.valueOf(mVar.f7870g.a());
        }
        if (mVar.f7876n.booleanValue()) {
            boolean b9 = nVar.f7879b.f7870g.b(iArr);
            nVar.f7887k |= b9;
            if (b9) {
                invalidateSelf();
                return true;
            }
        }
        return z9;
    }

    public final void scheduleSelf(Runnable runnable, long j5) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j5);
        } else {
            super.scheduleSelf(runnable, j5);
        }
    }

    public final void setAlpha(int i6) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setAlpha(i6);
        } else if (this.f7890b.f7879b.getRootAlpha() != i6) {
            this.f7890b.f7879b.setRootAlpha(i6);
            invalidateSelf();
        }
    }

    public final void setAutoMirrored(boolean z9) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setAutoMirrored(z9);
        } else {
            this.f7890b.f7882e = z9;
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f7892d = colorFilter;
        invalidateSelf();
    }

    public final void setTint(int i6) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setTint(i6);
        } else {
            setTintList(ColorStateList.valueOf(i6));
        }
    }

    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        n nVar = this.f7890b;
        if (nVar.f7880c != colorStateList) {
            nVar.f7880c = colorStateList;
            this.f7891c = a(colorStateList, nVar.f7881d);
            invalidateSelf();
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        n nVar = this.f7890b;
        if (nVar.f7881d != mode) {
            nVar.f7881d = mode;
            this.f7891c = a(nVar.f7880c, mode);
            invalidateSelf();
        }
    }

    public final boolean setVisible(boolean z9, boolean z10) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            return drawable.setVisible(z9, z10);
        }
        return super.setVisible(z9, z10);
    }

    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX WARNING: type inference failed for: r9v32, types: [java.lang.Object, androidx.vectordrawable.graphics.drawable.l, androidx.vectordrawable.graphics.drawable.i] */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i6;
        int i9;
        m mVar;
        int i10;
        int i11;
        Paint.Cap cap;
        int i12;
        Resources resources2 = resources;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        Drawable drawable = this.f7839a;
        if (drawable != null) {
            drawable.inflate(resources2, xmlPullParser2, attributeSet2, theme2);
            return;
        }
        n nVar = this.f7890b;
        nVar.f7879b = new m();
        TypedArray g5 = b.g(resources2, theme2, attributeSet2, a.f7819a);
        n nVar2 = this.f7890b;
        m mVar2 = nVar2.f7879b;
        if (!b.d(xmlPullParser2, "tintMode")) {
            i6 = -1;
        } else {
            i6 = g5.getInt(6, -1);
        }
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i13 = 3;
        if (i6 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i6 != 5) {
            if (i6 != 9) {
                switch (i6) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        nVar2.f7881d = mode;
        ColorStateList colorStateList = null;
        if (b.d(xmlPullParser2, "tint")) {
            TypedValue typedValue = new TypedValue();
            g5.getValue(1, typedValue);
            int i14 = typedValue.type;
            if (i14 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            } else if (i14 < 28 || i14 > 31) {
                Resources resources3 = g5.getResources();
                int resourceId = g5.getResourceId(1, 0);
                ThreadLocal threadLocal = c.f3637a;
                try {
                    colorStateList = c.a(resources3, resources3.getXml(resourceId), theme2);
                } catch (Exception unused) {
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            nVar2.f7880c = colorStateList2;
        }
        boolean z9 = nVar2.f7882e;
        if (b.d(xmlPullParser2, "autoMirrored")) {
            z9 = g5.getBoolean(5, z9);
        }
        nVar2.f7882e = z9;
        float f9 = mVar2.j;
        if (b.d(xmlPullParser2, "viewportWidth")) {
            f9 = g5.getFloat(7, f9);
        }
        mVar2.j = f9;
        float f10 = mVar2.f7873k;
        if (b.d(xmlPullParser2, "viewportHeight")) {
            f10 = g5.getFloat(8, f10);
        }
        mVar2.f7873k = f10;
        if (mVar2.j <= 0.0f) {
            throw new XmlPullParserException(g5.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (f10 > 0.0f) {
            mVar2.f7871h = g5.getDimension(3, mVar2.f7871h);
            float dimension = g5.getDimension(2, mVar2.f7872i);
            mVar2.f7872i = dimension;
            if (mVar2.f7871h <= 0.0f) {
                throw new XmlPullParserException(g5.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension > 0.0f) {
                float alpha = mVar2.getAlpha();
                if (b.d(xmlPullParser2, "alpha")) {
                    alpha = g5.getFloat(4, alpha);
                }
                mVar2.setAlpha(alpha);
                String string = g5.getString(0);
                if (string != null) {
                    mVar2.f7875m = string;
                    mVar2.f7877o.put(string, mVar2);
                }
                g5.recycle();
                nVar.f7878a = getChangingConfigurations();
                nVar.f7887k = true;
                n nVar3 = this.f7890b;
                m mVar3 = nVar3.f7879b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(mVar3.f7870g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z10 = true;
                for (int i15 = 1; eventType != i15 && (xmlPullParser.getDepth() >= depth || eventType != i13); i15 = 1) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        j jVar = (j) arrayDeque.peek();
                        boolean equals = "path".equals(name);
                        e eVar = mVar3.f7877o;
                        mVar = mVar3;
                        if (equals) {
                            ? lVar = new l();
                            lVar.f7841e = 0.0f;
                            lVar.f7843g = 1.0f;
                            lVar.f7844h = 1.0f;
                            lVar.f7845i = 0.0f;
                            lVar.j = 1.0f;
                            lVar.f7846k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            lVar.f7847l = cap2;
                            Paint.Join join = Paint.Join.MITER;
                            lVar.f7848m = join;
                            i9 = depth;
                            lVar.f7849n = 4.0f;
                            TypedArray g9 = b.g(resources2, theme2, attributeSet2, a.f7821c);
                            if (b.d(xmlPullParser2, "pathData")) {
                                Paint.Cap cap3 = cap2;
                                String string2 = g9.getString(0);
                                if (string2 != null) {
                                    lVar.f7861b = string2;
                                }
                                String string3 = g9.getString(2);
                                if (string3 != null) {
                                    lVar.f7860a = V3.b.h(string3);
                                }
                                lVar.f7842f = b.b(g9, xmlPullParser2, theme2, "fillColor", 1);
                                float f11 = lVar.f7844h;
                                if (b.d(xmlPullParser2, "fillAlpha")) {
                                    f11 = g9.getFloat(12, f11);
                                }
                                lVar.f7844h = f11;
                                if (!b.d(xmlPullParser2, "strokeLineCap")) {
                                    i11 = -1;
                                } else {
                                    i11 = g9.getInt(8, -1);
                                }
                                Paint.Cap cap4 = lVar.f7847l;
                                if (i11 != 0) {
                                    cap = i11 != 1 ? i11 != 2 ? cap4 : Paint.Cap.SQUARE : Paint.Cap.ROUND;
                                } else {
                                    cap = cap3;
                                }
                                lVar.f7847l = cap;
                                if (!b.d(xmlPullParser2, "strokeLineJoin")) {
                                    i12 = -1;
                                } else {
                                    i12 = g9.getInt(9, -1);
                                }
                                Paint.Join join2 = lVar.f7848m;
                                if (i12 != 0) {
                                    Paint.Join join3 = join2;
                                    if (i12 == 1) {
                                        join = Paint.Join.ROUND;
                                    } else if (i12 != 2) {
                                        join = join3;
                                    } else {
                                        join = Paint.Join.BEVEL;
                                    }
                                }
                                lVar.f7848m = join;
                                float f12 = lVar.f7849n;
                                if (b.d(xmlPullParser2, "strokeMiterLimit")) {
                                    f12 = g9.getFloat(10, f12);
                                }
                                lVar.f7849n = f12;
                                lVar.f7840d = b.b(g9, xmlPullParser2, theme2, "strokeColor", 3);
                                float f13 = lVar.f7843g;
                                if (b.d(xmlPullParser2, "strokeAlpha")) {
                                    f13 = g9.getFloat(11, f13);
                                }
                                lVar.f7843g = f13;
                                float f14 = lVar.f7841e;
                                if (b.d(xmlPullParser2, "strokeWidth")) {
                                    f14 = g9.getFloat(4, f14);
                                }
                                lVar.f7841e = f14;
                                float f15 = lVar.j;
                                if (b.d(xmlPullParser2, "trimPathEnd")) {
                                    f15 = g9.getFloat(6, f15);
                                }
                                lVar.j = f15;
                                float f16 = lVar.f7846k;
                                if (b.d(xmlPullParser2, "trimPathOffset")) {
                                    f16 = g9.getFloat(7, f16);
                                }
                                lVar.f7846k = f16;
                                float f17 = lVar.f7845i;
                                if (b.d(xmlPullParser2, "trimPathStart")) {
                                    f17 = g9.getFloat(5, f17);
                                }
                                lVar.f7845i = f17;
                                int i16 = lVar.f7862c;
                                if (b.d(xmlPullParser2, "fillType")) {
                                    i16 = g9.getInt(13, i16);
                                }
                                lVar.f7862c = i16;
                            }
                            g9.recycle();
                            jVar.f7851b.add(lVar);
                            if (lVar.getPathName() != null) {
                                eVar.put(lVar.getPathName(), lVar);
                            }
                            nVar3.f7878a = nVar3.f7878a;
                            z10 = false;
                        } else {
                            i9 = depth;
                            if ("clip-path".equals(name)) {
                                l lVar2 = new l();
                                if (b.d(xmlPullParser2, "pathData")) {
                                    TypedArray g10 = b.g(resources2, theme2, attributeSet2, a.f7822d);
                                    String string4 = g10.getString(0);
                                    if (string4 != null) {
                                        lVar2.f7861b = string4;
                                    }
                                    String string5 = g10.getString(1);
                                    if (string5 != null) {
                                        lVar2.f7860a = V3.b.h(string5);
                                    }
                                    if (!b.d(xmlPullParser2, "fillType")) {
                                        i10 = 0;
                                    } else {
                                        i10 = g10.getInt(2, 0);
                                    }
                                    lVar2.f7862c = i10;
                                    g10.recycle();
                                }
                                jVar.f7851b.add(lVar2);
                                if (lVar2.getPathName() != null) {
                                    eVar.put(lVar2.getPathName(), lVar2);
                                }
                                nVar3.f7878a = nVar3.f7878a;
                            } else if ("group".equals(name)) {
                                j jVar2 = new j();
                                TypedArray g11 = b.g(resources2, theme2, attributeSet2, a.f7820b);
                                float f18 = jVar2.f7852c;
                                if (b.d(xmlPullParser2, "rotation")) {
                                    f18 = g11.getFloat(5, f18);
                                }
                                jVar2.f7852c = f18;
                                jVar2.f7853d = g11.getFloat(1, jVar2.f7853d);
                                jVar2.f7854e = g11.getFloat(2, jVar2.f7854e);
                                float f19 = jVar2.f7855f;
                                if (b.d(xmlPullParser2, "scaleX")) {
                                    f19 = g11.getFloat(3, f19);
                                }
                                jVar2.f7855f = f19;
                                float f20 = jVar2.f7856g;
                                if (b.d(xmlPullParser2, "scaleY")) {
                                    f20 = g11.getFloat(4, f20);
                                }
                                jVar2.f7856g = f20;
                                float f21 = jVar2.f7857h;
                                if (b.d(xmlPullParser2, "translateX")) {
                                    f21 = g11.getFloat(6, f21);
                                }
                                jVar2.f7857h = f21;
                                float f22 = jVar2.f7858i;
                                if (b.d(xmlPullParser2, "translateY")) {
                                    f22 = g11.getFloat(7, f22);
                                }
                                jVar2.f7858i = f22;
                                String string6 = g11.getString(0);
                                if (string6 != null) {
                                    jVar2.f7859k = string6;
                                }
                                jVar2.c();
                                g11.recycle();
                                jVar.f7851b.add(jVar2);
                                arrayDeque.push(jVar2);
                                if (jVar2.getGroupName() != null) {
                                    eVar.put(jVar2.getGroupName(), jVar2);
                                }
                                nVar3.f7878a = nVar3.f7878a;
                            }
                        }
                        i13 = 3;
                    } else {
                        mVar = mVar3;
                        i9 = depth;
                        i13 = 3;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    mVar3 = mVar;
                    depth = i9;
                }
                if (!z10) {
                    this.f7891c = a(nVar.f7880c, nVar.f7881d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            } else {
                throw new XmlPullParserException(g5.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(g5.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    public p(n nVar) {
        this.f7890b = nVar;
        this.f7891c = a(nVar.f7880c, nVar.f7881d);
    }
}
