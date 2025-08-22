package B1;

import M.d;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import q1.C1603a;
import z.e;

public final class k {

    /* renamed from: B  reason: collision with root package name */
    public static final Matrix f361B = new Matrix();

    /* renamed from: A  reason: collision with root package name */
    public a f362A;

    /* renamed from: a  reason: collision with root package name */
    public Canvas f363a;

    /* renamed from: b  reason: collision with root package name */
    public j f364b;

    /* renamed from: c  reason: collision with root package name */
    public int f365c;

    /* renamed from: d  reason: collision with root package name */
    public RectF f366d;

    /* renamed from: e  reason: collision with root package name */
    public RectF f367e;

    /* renamed from: f  reason: collision with root package name */
    public Rect f368f;

    /* renamed from: g  reason: collision with root package name */
    public RectF f369g;

    /* renamed from: h  reason: collision with root package name */
    public RectF f370h;

    /* renamed from: i  reason: collision with root package name */
    public Rect f371i;
    public RectF j;

    /* renamed from: k  reason: collision with root package name */
    public C1603a f372k;

    /* renamed from: l  reason: collision with root package name */
    public Bitmap f373l;

    /* renamed from: m  reason: collision with root package name */
    public Canvas f374m;

    /* renamed from: n  reason: collision with root package name */
    public Rect f375n;

    /* renamed from: o  reason: collision with root package name */
    public C1603a f376o;

    /* renamed from: p  reason: collision with root package name */
    public Matrix f377p;

    /* renamed from: q  reason: collision with root package name */
    public float[] f378q;

    /* renamed from: r  reason: collision with root package name */
    public Bitmap f379r;

    /* renamed from: s  reason: collision with root package name */
    public Bitmap f380s;

    /* renamed from: t  reason: collision with root package name */
    public Canvas f381t;

    /* renamed from: u  reason: collision with root package name */
    public Canvas f382u;

    /* renamed from: v  reason: collision with root package name */
    public C1603a f383v;

    /* renamed from: w  reason: collision with root package name */
    public BlurMaskFilter f384w;
    public float x = 0.0f;

    /* renamed from: y  reason: collision with root package name */
    public RenderNode f385y;

    /* renamed from: z  reason: collision with root package name */
    public RenderNode f386z;

    public static Bitmap a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    public static boolean d(Bitmap bitmap, RectF rectF) {
        if (bitmap != null && rectF.width() < ((float) bitmap.getWidth()) && rectF.height() < ((float) bitmap.getHeight()) && rectF.width() >= ((float) bitmap.getWidth()) * 0.75f && rectF.height() >= ((float) bitmap.getHeight()) * 0.75f) {
            return false;
        }
        return true;
    }

    public final RectF b(RectF rectF, a aVar) {
        if (this.f367e == null) {
            this.f367e = new RectF();
        }
        if (this.f369g == null) {
            this.f369g = new RectF();
        }
        this.f367e.set(rectF);
        this.f367e.offsetTo(rectF.left + aVar.f334b, rectF.top + aVar.f335c);
        RectF rectF2 = this.f367e;
        float f9 = aVar.f333a;
        rectF2.inset(-f9, -f9);
        this.f369g.set(rectF);
        this.f367e.union(this.f369g);
        return this.f367e;
    }

    public final void c() {
        float f9;
        C1603a aVar;
        float f10;
        if (this.f363a == null || this.f364b == null || this.f378q == null || this.f366d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int d9 = e.d(this.f365c);
        if (d9 == 0) {
            this.f363a.restore();
        } else if (d9 != 1) {
            float f11 = 1.0f;
            if (d9 != 2) {
                if (d9 == 3) {
                    if (this.f385y != null) {
                        int i6 = Build.VERSION.SDK_INT;
                        if (i6 >= 29) {
                            this.f363a.save();
                            Canvas canvas = this.f363a;
                            float[] fArr = this.f378q;
                            canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                            this.f385y.endRecording();
                            if (this.f364b.d()) {
                                Canvas canvas2 = this.f363a;
                                a aVar2 = (a) this.f364b.f360b;
                                if (this.f385y == null || this.f386z == null) {
                                    throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
                                } else if (i6 >= 31) {
                                    float[] fArr2 = this.f378q;
                                    if (fArr2 != null) {
                                        f10 = fArr2[0];
                                    } else {
                                        f10 = 1.0f;
                                    }
                                    if (fArr2 != null) {
                                        f11 = fArr2[4];
                                    }
                                    a aVar3 = this.f362A;
                                    if (!(aVar3 != null && aVar2.f333a == aVar3.f333a && aVar2.f334b == aVar3.f334b && aVar2.f335c == aVar3.f335c && aVar2.f336d == aVar3.f336d)) {
                                        RenderEffect f12 = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(aVar2.f336d, PorterDuff.Mode.SRC_IN));
                                        float f13 = aVar2.f333a;
                                        if (f13 > 0.0f) {
                                            float f14 = ((f10 + f11) * f13) / 2.0f;
                                            f12 = RenderEffect.createBlurEffect(f14, f14, f12, Shader.TileMode.CLAMP);
                                        }
                                        this.f386z.setRenderEffect(f12);
                                        this.f362A = aVar2;
                                    }
                                    RectF b9 = b(this.f366d, aVar2);
                                    RectF rectF = new RectF(b9.left * f10, b9.top * f11, b9.right * f10, b9.bottom * f11);
                                    this.f386z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
                                    RecordingCanvas b10 = this.f386z.beginRecording((int) rectF.width(), (int) rectF.height());
                                    b10.translate((aVar2.f334b * f10) + (-rectF.left), (aVar2.f335c * f11) + (-rectF.top));
                                    b10.drawRenderNode(this.f385y);
                                    this.f386z.endRecording();
                                    canvas2.save();
                                    canvas2.translate(rectF.left, rectF.top);
                                    canvas2.drawRenderNode(this.f386z);
                                    canvas2.restore();
                                } else {
                                    throw new RuntimeException("RenderEffect is not supported on API level <31");
                                }
                            }
                            this.f363a.drawRenderNode(this.f385y);
                            this.f363a.restore();
                        } else {
                            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                        }
                    } else {
                        throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                    }
                }
            } else if (this.f373l != null) {
                if (this.f364b.d()) {
                    Canvas canvas3 = this.f363a;
                    a aVar4 = (a) this.f364b.f360b;
                    RectF rectF2 = this.f366d;
                    if (rectF2 == null || this.f373l == null) {
                        throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
                    }
                    RectF b11 = b(rectF2, aVar4);
                    if (this.f368f == null) {
                        this.f368f = new Rect();
                    }
                    this.f368f.set((int) Math.floor((double) b11.left), (int) Math.floor((double) b11.top), (int) Math.ceil((double) b11.right), (int) Math.ceil((double) b11.bottom));
                    float[] fArr3 = this.f378q;
                    if (fArr3 != null) {
                        f9 = fArr3[0];
                    } else {
                        f9 = 1.0f;
                    }
                    if (fArr3 != null) {
                        f11 = fArr3[4];
                    }
                    if (this.f370h == null) {
                        this.f370h = new RectF();
                    }
                    this.f370h.set(b11.left * f9, b11.top * f11, b11.right * f9, b11.bottom * f11);
                    if (this.f371i == null) {
                        this.f371i = new Rect();
                    }
                    this.f371i.set(0, 0, Math.round(this.f370h.width()), Math.round(this.f370h.height()));
                    if (d(this.f379r, this.f370h)) {
                        Bitmap bitmap = this.f379r;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        Bitmap bitmap2 = this.f380s;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        this.f379r = a(this.f370h, Bitmap.Config.ARGB_8888);
                        this.f380s = a(this.f370h, Bitmap.Config.ALPHA_8);
                        this.f381t = new Canvas(this.f379r);
                        this.f382u = new Canvas(this.f380s);
                    } else {
                        Canvas canvas4 = this.f381t;
                        if (canvas4 == null || this.f382u == null || (aVar = this.f376o) == null) {
                            throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
                        }
                        canvas4.drawRect(this.f371i, aVar);
                        this.f382u.drawRect(this.f371i, this.f376o);
                    }
                    if (this.f380s != null) {
                        if (this.f383v == null) {
                            this.f383v = new C1603a(1, 0);
                        }
                        RectF rectF3 = this.f366d;
                        this.f382u.drawBitmap(this.f373l, (float) Math.round((rectF3.left - b11.left) * f9), (float) Math.round((rectF3.top - b11.top) * f11), (Paint) null);
                        if (this.f384w == null || this.x != aVar4.f333a) {
                            float f15 = ((f9 + f11) * aVar4.f333a) / 2.0f;
                            if (f15 > 0.0f) {
                                this.f384w = new BlurMaskFilter(f15, BlurMaskFilter.Blur.NORMAL);
                            } else {
                                this.f384w = null;
                            }
                            this.x = aVar4.f333a;
                        }
                        this.f383v.setColor(aVar4.f336d);
                        if (aVar4.f333a > 0.0f) {
                            this.f383v.setMaskFilter(this.f384w);
                        } else {
                            this.f383v.setMaskFilter((MaskFilter) null);
                        }
                        this.f383v.setFilterBitmap(true);
                        this.f381t.drawBitmap(this.f380s, (float) Math.round(aVar4.f334b * f9), (float) Math.round(aVar4.f335c * f11), this.f383v);
                        canvas3.drawBitmap(this.f379r, this.f371i, this.f368f, this.f372k);
                    } else {
                        throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
                    }
                }
                if (this.f375n == null) {
                    this.f375n = new Rect();
                }
                this.f375n.set(0, 0, (int) (this.f366d.width() * this.f378q[0]), (int) (this.f366d.height() * this.f378q[4]));
                this.f363a.drawBitmap(this.f373l, this.f375n, this.f366d, this.f372k);
            } else {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
        } else {
            this.f363a.restore();
        }
        this.f363a = null;
    }

    public final Canvas e(Canvas canvas, RectF rectF, j jVar) {
        Canvas canvas2 = canvas;
        RectF rectF2 = rectF;
        j jVar2 = jVar;
        if (this.f363a == null) {
            if (this.f378q == null) {
                this.f378q = new float[9];
            }
            if (this.f377p == null) {
                this.f377p = new Matrix();
            }
            canvas2.getMatrix(this.f377p);
            this.f377p.getValues(this.f378q);
            float[] fArr = this.f378q;
            float f9 = fArr[0];
            int i6 = 4;
            float f10 = fArr[4];
            if (this.j == null) {
                this.j = new RectF();
            }
            this.j.set(rectF2.left * f9, rectF2.top * f10, rectF2.right * f9, rectF2.bottom * f10);
            this.f363a = canvas2;
            this.f364b = jVar2;
            if (jVar2.f359a >= 255 && !jVar.d()) {
                i6 = 1;
            } else if (!jVar.d()) {
                i6 = 2;
            } else {
                int i9 = Build.VERSION.SDK_INT;
                if (i9 < 29 || !canvas.isHardwareAccelerated() || i9 <= 31) {
                    i6 = 3;
                }
            }
            this.f365c = i6;
            if (this.f366d == null) {
                this.f366d = new RectF();
            }
            this.f366d.set((float) ((int) rectF2.left), (float) ((int) rectF2.top), (float) ((int) rectF2.right), (float) ((int) rectF2.bottom));
            if (this.f372k == null) {
                this.f372k = new C1603a();
            }
            this.f372k.reset();
            int d9 = e.d(this.f365c);
            if (d9 == 0) {
                canvas.save();
                return canvas2;
            } else if (d9 != 1) {
                Matrix matrix = f361B;
                if (d9 == 2) {
                    if (this.f376o == null) {
                        C1603a aVar = new C1603a();
                        this.f376o = aVar;
                        aVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    }
                    if (d(this.f373l, this.j)) {
                        Bitmap bitmap = this.f373l;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        this.f373l = a(this.j, Bitmap.Config.ARGB_8888);
                        this.f374m = new Canvas(this.f373l);
                    } else {
                        Canvas canvas3 = this.f374m;
                        if (canvas3 != null) {
                            canvas3.setMatrix(matrix);
                            this.f374m.drawRect(-1.0f, -1.0f, this.j.width() + 1.0f, this.j.height() + 1.0f, this.f376o);
                        } else {
                            throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                        }
                    }
                    d.a(0, this.f372k);
                    this.f372k.setColorFilter((ColorFilter) null);
                    this.f372k.setAlpha(jVar2.f359a);
                    Canvas canvas4 = this.f374m;
                    canvas4.scale(f9, f10);
                    canvas4.translate(-rectF2.left, -rectF2.top);
                    return canvas4;
                } else if (d9 != 3) {
                    throw new RuntimeException("Invalid render strategy for OffscreenLayer");
                } else if (Build.VERSION.SDK_INT >= 29) {
                    if (this.f385y == null) {
                        this.f385y = h.c();
                    }
                    if (jVar.d() && this.f386z == null) {
                        this.f386z = h.w();
                        this.f362A = null;
                    }
                    this.f385y.setAlpha(((float) jVar2.f359a) / 255.0f);
                    if (jVar.d()) {
                        RenderNode renderNode = this.f386z;
                        if (renderNode != null) {
                            renderNode.setAlpha(((float) jVar2.f359a) / 255.0f);
                        } else {
                            throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                        }
                    }
                    this.f385y.setHasOverlappingRendering(true);
                    RenderNode renderNode2 = this.f385y;
                    RectF rectF3 = this.j;
                    renderNode2.setPosition((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                    RecordingCanvas b9 = this.f385y.beginRecording((int) this.j.width(), (int) this.j.height());
                    b9.setMatrix(matrix);
                    b9.scale(f9, f10);
                    b9.translate(-rectF2.left, -rectF2.top);
                    return b9;
                } else {
                    throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                }
            } else {
                this.f372k.setAlpha(jVar2.f359a);
                this.f372k.setColorFilter((ColorFilter) null);
                m.e(canvas2, rectF2, this.f372k, 31);
                return canvas2;
            }
        } else {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
    }
}
