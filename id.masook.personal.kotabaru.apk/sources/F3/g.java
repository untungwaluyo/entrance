package F3;

import E3.a;
import K5.e;
import M.b;
import N.d;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import androidx.datastore.preferences.protobuf.i0;
import java.util.BitSet;
import java.util.Objects;
import v3.C1797a;
import y1.C1868e;

public class g extends Drawable implements d, u {

    /* renamed from: w  reason: collision with root package name */
    public static final Paint f1208w;

    /* renamed from: a  reason: collision with root package name */
    public f f1209a;

    /* renamed from: b  reason: collision with root package name */
    public final t[] f1210b;

    /* renamed from: c  reason: collision with root package name */
    public final t[] f1211c;

    /* renamed from: d  reason: collision with root package name */
    public final BitSet f1212d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1213e;

    /* renamed from: f  reason: collision with root package name */
    public final Matrix f1214f;

    /* renamed from: g  reason: collision with root package name */
    public final Path f1215g;

    /* renamed from: h  reason: collision with root package name */
    public final Path f1216h;

    /* renamed from: i  reason: collision with root package name */
    public final RectF f1217i;
    public final RectF j;

    /* renamed from: k  reason: collision with root package name */
    public final Region f1218k;

    /* renamed from: l  reason: collision with root package name */
    public final Region f1219l;

    /* renamed from: m  reason: collision with root package name */
    public k f1220m;

    /* renamed from: n  reason: collision with root package name */
    public final Paint f1221n;

    /* renamed from: o  reason: collision with root package name */
    public final Paint f1222o;

    /* renamed from: p  reason: collision with root package name */
    public final a f1223p;

    /* renamed from: q  reason: collision with root package name */
    public final C1868e f1224q;

    /* renamed from: r  reason: collision with root package name */
    public final m f1225r;

    /* renamed from: s  reason: collision with root package name */
    public PorterDuffColorFilter f1226s;

    /* renamed from: t  reason: collision with root package name */
    public PorterDuffColorFilter f1227t;

    /* renamed from: u  reason: collision with root package name */
    public final RectF f1228u;

    /* renamed from: v  reason: collision with root package name */
    public final boolean f1229v;

    static {
        Paint paint = new Paint(1);
        f1208w = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public final void b(RectF rectF, Path path) {
        f fVar = this.f1209a;
        this.f1225r.a(fVar.f1191a, fVar.f1199i, rectF, this.f1224q, path);
        if (this.f1209a.f1198h != 1.0f) {
            Matrix matrix = this.f1214f;
            matrix.reset();
            float f9 = this.f1209a.f1198h;
            matrix.setScale(f9, f9, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f1228u, true);
    }

    public final int c(int i6) {
        float f9;
        int i9;
        f fVar = this.f1209a;
        float f10 = fVar.f1202m + 0.0f + fVar.f1201l;
        C1797a aVar = fVar.f1192b;
        if (aVar == null || !aVar.f23673a || b.d(i6, 255) != aVar.f23676d) {
            return i6;
        }
        float f11 = aVar.f23677e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            f9 = 0.0f;
        } else {
            f9 = Math.min(((((float) Math.log1p((double) (f10 / f11))) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        }
        int alpha = Color.alpha(i6);
        int t2 = e.t(f9, b.d(i6, 255), aVar.f23674b);
        if (f9 > 0.0f && (i9 = aVar.f23675c) != 0) {
            t2 = b.b(b.d(i9, C1797a.f23672f), t2);
        }
        return b.d(t2, alpha);
    }

    public final void d(Canvas canvas) {
        this.f1212d.cardinality();
        int i6 = this.f1209a.f1205p;
        Path path = this.f1215g;
        a aVar = this.f1223p;
        if (i6 != 0) {
            canvas.drawPath(path, aVar.f995a);
        }
        for (int i9 = 0; i9 < 4; i9++) {
            t tVar = this.f1210b[i9];
            int i10 = this.f1209a.f1204o;
            Matrix matrix = t.f1282b;
            tVar.a(matrix, aVar, i10, canvas);
            this.f1211c[i9].a(matrix, aVar, this.f1209a.f1204o, canvas);
        }
        if (this.f1229v) {
            f fVar = this.f1209a;
            int sin = (int) (Math.sin(Math.toRadians((double) fVar.f1206q)) * ((double) fVar.f1205p));
            int h5 = h();
            canvas.translate((float) (-sin), (float) (-h5));
            canvas.drawPath(path, f1208w);
            canvas.translate((float) sin, (float) h5);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00f3, code lost:
        if (r1 < 29) goto L_0x00f5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void draw(android.graphics.Canvas r19) {
        /*
            r18 = this;
            r6 = r18
            r7 = r19
            android.graphics.Paint r8 = r6.f1221n
            android.graphics.PorterDuffColorFilter r0 = r6.f1226s
            r8.setColorFilter(r0)
            int r9 = r8.getAlpha()
            F3.f r0 = r6.f1209a
            int r0 = r0.f1200k
            int r1 = r0 >>> 7
            int r0 = r0 + r1
            int r0 = r0 * r9
            int r0 = r0 >>> 8
            r8.setAlpha(r0)
            android.graphics.Paint r10 = r6.f1222o
            android.graphics.PorterDuffColorFilter r0 = r6.f1227t
            r10.setColorFilter(r0)
            F3.f r0 = r6.f1209a
            float r0 = r0.j
            r10.setStrokeWidth(r0)
            int r11 = r10.getAlpha()
            F3.f r0 = r6.f1209a
            int r0 = r0.f1200k
            int r1 = r0 >>> 7
            int r0 = r0 + r1
            int r0 = r0 * r11
            int r0 = r0 >>> 8
            r10.setAlpha(r0)
            boolean r0 = r6.f1213e
            android.graphics.Path r3 = r6.f1215g
            if (r0 == 0) goto L_0x00cf
            boolean r0 = r18.i()
            r1 = 0
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == 0) goto L_0x0052
            float r0 = r10.getStrokeWidth()
            float r0 = r0 / r2
            goto L_0x0053
        L_0x0052:
            r0 = 0
        L_0x0053:
            float r0 = -r0
            F3.f r4 = r6.f1209a
            F3.k r4 = r4.f1191a
            F3.j r5 = r4.f()
            F3.c r12 = r4.f1247e
            boolean r13 = r12 instanceof F3.h
            if (r13 == 0) goto L_0x0063
            goto L_0x0069
        L_0x0063:
            F3.b r13 = new F3.b
            r13.<init>(r0, r12)
            r12 = r13
        L_0x0069:
            r5.f1235e = r12
            F3.c r12 = r4.f1248f
            boolean r13 = r12 instanceof F3.h
            if (r13 == 0) goto L_0x0072
            goto L_0x0078
        L_0x0072:
            F3.b r13 = new F3.b
            r13.<init>(r0, r12)
            r12 = r13
        L_0x0078:
            r5.f1236f = r12
            F3.c r12 = r4.f1250h
            boolean r13 = r12 instanceof F3.h
            if (r13 == 0) goto L_0x0081
            goto L_0x0087
        L_0x0081:
            F3.b r13 = new F3.b
            r13.<init>(r0, r12)
            r12 = r13
        L_0x0087:
            r5.f1238h = r12
            F3.c r4 = r4.f1249g
            boolean r12 = r4 instanceof F3.h
            if (r12 == 0) goto L_0x0090
            goto L_0x0096
        L_0x0090:
            F3.b r12 = new F3.b
            r12.<init>(r0, r4)
            r4 = r12
        L_0x0096:
            r5.f1237g = r4
            F3.k r13 = r5.a()
            r6.f1220m = r13
            F3.f r0 = r6.f1209a
            float r14 = r0.f1199i
            android.graphics.RectF r15 = r6.j
            android.graphics.RectF r0 = r18.g()
            r15.set(r0)
            boolean r0 = r18.i()
            if (r0 == 0) goto L_0x00b7
            float r0 = r10.getStrokeWidth()
            float r1 = r0 / r2
        L_0x00b7:
            r15.inset(r1, r1)
            android.graphics.Path r0 = r6.f1216h
            r16 = 0
            F3.m r12 = r6.f1225r
            r17 = r0
            r12.a(r13, r14, r15, r16, r17)
            android.graphics.RectF r0 = r18.g()
            r6.b(r0, r3)
            r0 = 0
            r6.f1213e = r0
        L_0x00cf:
            F3.f r0 = r6.f1209a
            int r1 = r0.f1203n
            r2 = 1
            if (r1 == r2) goto L_0x019e
            int r2 = r0.f1204o
            if (r2 <= 0) goto L_0x019e
            r2 = 2
            if (r1 == r2) goto L_0x00f5
            int r1 = android.os.Build.VERSION.SDK_INT
            F3.k r0 = r0.f1191a
            android.graphics.RectF r4 = r18.g()
            boolean r0 = r0.e(r4)
            if (r0 != 0) goto L_0x019e
            boolean r0 = r3.isConvex()
            if (r0 != 0) goto L_0x019e
            r0 = 29
            if (r1 >= r0) goto L_0x019e
        L_0x00f5:
            r19.save()
            F3.f r0 = r6.f1209a
            int r1 = r0.f1205p
            double r4 = (double) r1
            int r0 = r0.f1206q
            double r0 = (double) r0
            double r0 = java.lang.Math.toRadians(r0)
            double r0 = java.lang.Math.sin(r0)
            double r0 = r0 * r4
            int r0 = (int) r0
            int r1 = r18.h()
            float r0 = (float) r0
            float r1 = (float) r1
            r7.translate(r0, r1)
            boolean r0 = r6.f1229v
            if (r0 != 0) goto L_0x0120
            r18.d(r19)
            r19.restore()
            goto L_0x019e
        L_0x0120:
            android.graphics.RectF r0 = r6.f1228u
            float r1 = r0.width()
            android.graphics.Rect r4 = r18.getBounds()
            int r4 = r4.width()
            float r4 = (float) r4
            float r1 = r1 - r4
            int r1 = (int) r1
            float r4 = r0.height()
            android.graphics.Rect r5 = r18.getBounds()
            int r5 = r5.height()
            float r5 = (float) r5
            float r4 = r4 - r5
            int r4 = (int) r4
            if (r1 < 0) goto L_0x0196
            if (r4 < 0) goto L_0x0196
            float r5 = r0.width()
            int r5 = (int) r5
            F3.f r12 = r6.f1209a
            int r12 = r12.f1204o
            int r5 = android.support.v4.media.session.h.k(r12, r2, r5, r1)
            float r0 = r0.height()
            int r0 = (int) r0
            F3.f r12 = r6.f1209a
            int r12 = r12.f1204o
            int r0 = android.support.v4.media.session.h.k(r12, r2, r0, r4)
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r5, r0, r2)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r0)
            android.graphics.Rect r5 = r18.getBounds()
            int r5 = r5.left
            F3.f r12 = r6.f1209a
            int r12 = r12.f1204o
            int r5 = r5 - r12
            int r5 = r5 - r1
            float r1 = (float) r5
            android.graphics.Rect r5 = r18.getBounds()
            int r5 = r5.top
            F3.f r12 = r6.f1209a
            int r12 = r12.f1204o
            int r5 = r5 - r12
            int r5 = r5 - r4
            float r4 = (float) r5
            float r5 = -r1
            float r12 = -r4
            r2.translate(r5, r12)
            r6.d(r2)
            r2 = 0
            r7.drawBitmap(r0, r1, r4, r2)
            r0.recycle()
            r19.restore()
            goto L_0x019e
        L_0x0196:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Invalid shadow bounds. Check that the treatments result in a valid path."
            r0.<init>(r1)
            throw r0
        L_0x019e:
            F3.f r0 = r6.f1209a
            android.graphics.Paint$Style r1 = r0.f1207r
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL_AND_STROKE
            if (r1 == r2) goto L_0x01aa
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
            if (r1 != r2) goto L_0x01b8
        L_0x01aa:
            F3.k r4 = r0.f1191a
            android.graphics.RectF r5 = r18.g()
            r0 = r18
            r1 = r19
            r2 = r8
            r0.e(r1, r2, r3, r4, r5)
        L_0x01b8:
            boolean r0 = r18.i()
            if (r0 == 0) goto L_0x01c1
            r18.f(r19)
        L_0x01c1:
            r8.setAlpha(r9)
            r10.setAlpha(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F3.g.draw(android.graphics.Canvas):void");
    }

    public final void e(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (kVar.e(rectF)) {
            float a3 = kVar.f1248f.a(rectF) * this.f1209a.f1199i;
            canvas.drawRoundRect(rectF, a3, a3, paint);
            return;
        }
        canvas.drawPath(path, paint);
    }

    public void f(Canvas canvas) {
        float f9;
        Paint paint = this.f1222o;
        Path path = this.f1216h;
        k kVar = this.f1220m;
        RectF rectF = this.j;
        rectF.set(g());
        if (i()) {
            f9 = paint.getStrokeWidth() / 2.0f;
        } else {
            f9 = 0.0f;
        }
        rectF.inset(f9, f9);
        e(canvas, paint, path, kVar, rectF);
    }

    public final RectF g() {
        RectF rectF = this.f1217i;
        rectF.set(getBounds());
        return rectF;
    }

    public int getAlpha() {
        return this.f1209a.f1200k;
    }

    public final Drawable.ConstantState getConstantState() {
        return this.f1209a;
    }

    public int getOpacity() {
        return -3;
    }

    public void getOutline(Outline outline) {
        f fVar = this.f1209a;
        if (fVar.f1203n != 2) {
            if (fVar.f1191a.e(g())) {
                outline.setRoundRect(getBounds(), this.f1209a.f1191a.f1247e.a(g()) * this.f1209a.f1199i);
                return;
            }
            RectF g5 = g();
            Path path = this.f1215g;
            b(g5, path);
            i0.u(outline, path);
        }
    }

    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f1209a.f1197g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f1218k;
        region.set(bounds);
        RectF g5 = g();
        Path path = this.f1215g;
        b(g5, path);
        Region region2 = this.f1219l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final int h() {
        f fVar = this.f1209a;
        return (int) (Math.cos(Math.toRadians((double) fVar.f1206q)) * ((double) fVar.f1205p));
    }

    public final boolean i() {
        Paint.Style style = this.f1209a.f1207r;
        if ((style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f1222o.getStrokeWidth() > 0.0f) {
            return true;
        }
        return false;
    }

    public final void invalidateSelf() {
        this.f1213e = true;
        super.invalidateSelf();
    }

    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        if (!super.isStateful() && ((colorStateList = this.f1209a.f1195e) == null || !colorStateList.isStateful())) {
            this.f1209a.getClass();
            ColorStateList colorStateList3 = this.f1209a.f1194d;
            if ((colorStateList3 == null || !colorStateList3.isStateful()) && ((colorStateList2 = this.f1209a.f1193c) == null || !colorStateList2.isStateful())) {
                return false;
            }
        }
        return true;
    }

    public final void j(Context context) {
        this.f1209a.f1192b = new C1797a(context);
        r();
    }

    public final void k(float f9) {
        f fVar = this.f1209a;
        if (fVar.f1202m != f9) {
            fVar.f1202m = f9;
            r();
        }
    }

    public final void l(ColorStateList colorStateList) {
        f fVar = this.f1209a;
        if (fVar.f1193c != colorStateList) {
            fVar.f1193c = colorStateList;
            onStateChange(getState());
        }
    }

    public final void m(float f9) {
        f fVar = this.f1209a;
        if (fVar.f1199i != f9) {
            fVar.f1199i = f9;
            this.f1213e = true;
            invalidateSelf();
        }
    }

    public Drawable mutate() {
        this.f1209a = new f(this.f1209a);
        return this;
    }

    public final void n(Paint.Style style) {
        this.f1209a.f1207r = style;
        super.invalidateSelf();
    }

    public final void o(int i6) {
        f fVar = this.f1209a;
        if (fVar.f1203n != i6) {
            fVar.f1203n = i6;
            super.invalidateSelf();
        }
    }

    public final void onBoundsChange(Rect rect) {
        this.f1213e = true;
        super.onBoundsChange(rect);
    }

    public boolean onStateChange(int[] iArr) {
        boolean z9;
        boolean p5 = p(iArr);
        boolean q5 = q();
        if (p5 || q5) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            invalidateSelf();
        }
        return z9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r5.f1221n;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
        r2 = r5.f1222o;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p(int[] r6) {
        /*
            r5 = this;
            F3.f r0 = r5.f1209a
            android.content.res.ColorStateList r0 = r0.f1193c
            r1 = 1
            if (r0 == 0) goto L_0x001c
            android.graphics.Paint r0 = r5.f1221n
            int r2 = r0.getColor()
            F3.f r3 = r5.f1209a
            android.content.res.ColorStateList r3 = r3.f1193c
            int r3 = r3.getColorForState(r6, r2)
            if (r2 == r3) goto L_0x001c
            r0.setColor(r3)
            r0 = 1
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            F3.f r2 = r5.f1209a
            android.content.res.ColorStateList r2 = r2.f1194d
            if (r2 == 0) goto L_0x0037
            android.graphics.Paint r2 = r5.f1222o
            int r3 = r2.getColor()
            F3.f r4 = r5.f1209a
            android.content.res.ColorStateList r4 = r4.f1194d
            int r6 = r4.getColorForState(r6, r3)
            if (r3 == r6) goto L_0x0037
            r2.setColor(r6)
            goto L_0x0038
        L_0x0037:
            r1 = r0
        L_0x0038:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: F3.g.p(int[]):boolean");
    }

    public final boolean q() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f1226s;
        PorterDuffColorFilter porterDuffColorFilter4 = this.f1227t;
        f fVar = this.f1209a;
        ColorStateList colorStateList = fVar.f1195e;
        PorterDuff.Mode mode = fVar.f1196f;
        Paint paint = this.f1221n;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int c9 = c(color);
            if (c9 != color) {
                porterDuffColorFilter2 = new PorterDuffColorFilter(c9, PorterDuff.Mode.SRC_IN);
            } else {
                porterDuffColorFilter2 = null;
            }
            porterDuffColorFilter = porterDuffColorFilter2;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(c(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.f1226s = porterDuffColorFilter;
        this.f1209a.getClass();
        this.f1227t = null;
        this.f1209a.getClass();
        if (!Objects.equals(porterDuffColorFilter3, this.f1226s) || !Objects.equals(porterDuffColorFilter4, this.f1227t)) {
            return true;
        }
        return false;
    }

    public final void r() {
        f fVar = this.f1209a;
        float f9 = fVar.f1202m + 0.0f;
        fVar.f1204o = (int) Math.ceil((double) (0.75f * f9));
        this.f1209a.f1205p = (int) Math.ceil((double) (f9 * 0.25f));
        q();
        super.invalidateSelf();
    }

    public void setAlpha(int i6) {
        f fVar = this.f1209a;
        if (fVar.f1200k != i6) {
            fVar.f1200k = i6;
            super.invalidateSelf();
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f1209a.getClass();
        super.invalidateSelf();
    }

    public final void setShapeAppearanceModel(k kVar) {
        this.f1209a.f1191a = kVar;
        invalidateSelf();
    }

    public final void setTint(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    public void setTintList(ColorStateList colorStateList) {
        this.f1209a.f1195e = colorStateList;
        q();
        super.invalidateSelf();
    }

    public void setTintMode(PorterDuff.Mode mode) {
        f fVar = this.f1209a;
        if (fVar.f1196f != mode) {
            fVar.f1196f = mode;
            q();
            super.invalidateSelf();
        }
    }

    public g(Context context, AttributeSet attributeSet, int i6, int i9) {
        this(k.c(context, attributeSet, i6, i9).a());
    }

    public g(k kVar) {
        this(new f(kVar));
    }

    public g(f fVar) {
        m mVar;
        this.f1210b = new t[4];
        this.f1211c = new t[4];
        this.f1212d = new BitSet(8);
        this.f1214f = new Matrix();
        this.f1215g = new Path();
        this.f1216h = new Path();
        this.f1217i = new RectF();
        this.j = new RectF();
        this.f1218k = new Region();
        this.f1219l = new Region();
        Paint paint = new Paint(1);
        this.f1221n = paint;
        Paint paint2 = new Paint(1);
        this.f1222o = paint2;
        this.f1223p = new a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            mVar = l.f1254a;
        } else {
            mVar = new m();
        }
        this.f1225r = mVar;
        this.f1228u = new RectF();
        this.f1229v = true;
        this.f1209a = fVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        q();
        p(getState());
        this.f1224q = new C1868e(this, 2);
    }
}
