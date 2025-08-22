package com.microsoft.clarity.g;

import V7.a;
import V7.l;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Mesh;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import android.os.Build;
import java.util.ArrayList;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.g.a  reason: case insensitive filesystem */
public final class C0724a extends Canvas {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f14802e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Picture f14803a;

    /* renamed from: b  reason: collision with root package name */
    public final C0746x f14804b;

    /* renamed from: c  reason: collision with root package name */
    public Long f14805c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f14806d = new ArrayList();

    public C0724a(Picture picture, C0746x xVar) {
        this.f14803a = picture;
        this.f14804b = xVar;
    }

    public final Bitmap a(Bitmap bitmap) {
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config h5 = Bitmap.Config.HARDWARE;
        if (config != h5) {
            return bitmap;
        }
        C0746x xVar = this.f14804b;
        xVar.getClass();
        if (bitmap.getConfig() == h5) {
            int hashCode = bitmap.hashCode();
            synchronized (xVar.f14912c) {
                C0743u uVar = (C0743u) xVar.f14911b.get(Integer.valueOf(hashCode));
                if (uVar != null) {
                    uVar.f14906c = System.currentTimeMillis();
                    bitmap = uVar.f14904a;
                } else {
                    xVar.f14910a.a(new C0744v(bitmap, xVar, hashCode), (l) null, (a) null);
                    bitmap = null;
                }
            }
        }
        if (bitmap != null) {
            return bitmap;
        }
        Long l5 = this.f14805c;
        if (l5 != null) {
            this.f14806d.add(Long.valueOf(l5.longValue()));
        }
        return null;
    }

    public final void drawArc(RectF rectF, float f9, float f10, boolean z9, Paint paint) {
        k.f(rectF, "oval");
        k.f(paint, "paint");
        try {
            super.drawArc(rectF, f9, f10, z9, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawArc(rectF, f9, f10, z9, a3);
        }
    }

    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        k.f(bitmap, "bitmap");
        k.f(matrix, "matrix");
        Bitmap a3 = a(bitmap);
        if (a3 != null) {
            try {
                super.drawBitmap(a3, matrix, paint);
            } catch (Exception unused) {
                super.drawBitmap(a3, matrix, a(paint));
            }
        }
    }

    public final void drawBitmapMesh(Bitmap bitmap, int i6, int i9, float[] fArr, int i10, int[] iArr, int i11, Paint paint) {
        Bitmap bitmap2 = bitmap;
        k.f(bitmap, "bitmap");
        float[] fArr2 = fArr;
        k.f(fArr, "verts");
        Bitmap a3 = a(bitmap);
        if (a3 != null) {
            try {
                super.drawBitmapMesh(a3, i6, i9, fArr, i10, iArr, i11, paint);
            } catch (Exception unused) {
                super.drawBitmapMesh(a3, i6, i9, fArr, i10, iArr, i11, a(paint));
            }
        }
    }

    public final void drawCircle(float f9, float f10, float f11, Paint paint) {
        k.f(paint, "paint");
        try {
            super.drawCircle(f9, f10, f11, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawCircle(f9, f10, f11, a3);
        }
    }

    public final void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        k.f(rectF, "outer");
        k.f(fArr, "outerRadii");
        k.f(rectF2, "inner");
        k.f(fArr2, "innerRadii");
        k.f(paint, "paint");
        try {
            super.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, a3);
        }
    }

    public final void drawGlyphs(int[] iArr, int i6, float[] fArr, int i9, int i10, Font font, Paint paint) {
        int[] iArr2 = iArr;
        k.f(iArr, "glyphIds");
        float[] fArr2 = fArr;
        k.f(fArr, "positions");
        Font font2 = font;
        k.f(font, "font");
        k.f(paint, "paint");
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                super.drawGlyphs(iArr, i6, fArr, i9, i10, font, paint);
            } catch (Exception unused) {
                Paint a3 = a(paint);
                k.c(a3);
                super.drawGlyphs(iArr, i6, fArr, i9, i10, font, a3);
            }
        }
    }

    public final void drawLine(float f9, float f10, float f11, float f12, Paint paint) {
        k.f(paint, "paint");
        try {
            super.drawLine(f9, f10, f11, f12, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawLine(f9, f10, f11, f12, a3);
        }
    }

    public final void drawLines(float[] fArr, Paint paint) {
        k.f(fArr, "pts");
        k.f(paint, "paint");
        try {
            super.drawLines(fArr, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawLines(fArr, a3);
        }
    }

    public final void drawMesh(Mesh mesh, BlendMode blendMode, Paint paint) {
        k.f(mesh, "mesh");
        k.f(paint, "paint");
    }

    public final void drawOval(RectF rectF, Paint paint) {
        k.f(rectF, "oval");
        k.f(paint, "paint");
        try {
            super.drawOval(rectF, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawOval(rectF, a3);
        }
    }

    public final void drawPaint(Paint paint) {
        k.f(paint, "paint");
        try {
            super.drawPaint(paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawPaint(a3);
        }
    }

    public final void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        k.f(ninePatch, "patch");
        k.f(rect, "dst");
        if (Build.VERSION.SDK_INT >= 31 && ninePatch.getBitmap().getConfig() != Bitmap.Config.HARDWARE) {
            try {
                super.drawPatch(ninePatch, rect, paint);
            } catch (Exception unused) {
                Paint a3 = a(paint);
                k.c(a3);
                super.drawPatch(ninePatch, rect, a3);
            }
        }
    }

    public final void drawPath(Path path, Paint paint) {
        k.f(path, "path");
        k.f(paint, "paint");
        try {
            super.drawPath(path, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawPath(path, a3);
        }
    }

    public final void drawPicture(Picture picture) {
        k.f(picture, "picture");
        if (!picture.equals(this.f14803a)) {
            super.drawPicture(picture);
        }
    }

    public final void drawPoint(float f9, float f10, Paint paint) {
        k.f(paint, "paint");
        try {
            super.drawPoint(f9, f10, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawPoint(f9, f10, a3);
        }
    }

    public final void drawPoints(float[] fArr, Paint paint) {
        k.f(fArr, "pts");
        k.f(paint, "paint");
        try {
            super.drawPoints(fArr, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawPoints(fArr, a3);
        }
    }

    public final void drawPosText(char[] cArr, int i6, int i9, float[] fArr, Paint paint) {
        k.f(cArr, "text");
        k.f(fArr, "pos");
        k.f(paint, "paint");
        try {
            super.drawPosText(cArr, i6, i9, fArr, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawPosText(cArr, i6, i9, fArr, a3);
        }
    }

    public final void drawRect(Rect rect, Paint paint) {
        k.f(rect, "r");
        k.f(paint, "paint");
        try {
            super.drawRect(rect, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawRect(rect, a3);
        }
    }

    public final void drawRenderNode(RenderNode renderNode) {
        k.f(renderNode, "renderNode");
    }

    public final void drawRoundRect(RectF rectF, float f9, float f10, Paint paint) {
        k.f(rectF, "rect");
        k.f(paint, "paint");
        try {
            super.drawRoundRect(rectF, f9, f10, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawRoundRect(rectF, f9, f10, a3);
        }
    }

    public final void drawText(String str, float f9, float f10, Paint paint) {
        k.f(str, "text");
        k.f(paint, "paint");
        try {
            super.drawText(str, f9, f10, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawText(str, f9, f10, a3);
        }
    }

    public final void drawTextOnPath(String str, Path path, float f9, float f10, Paint paint) {
        k.f(str, "text");
        k.f(path, "path");
        k.f(paint, "paint");
        try {
            super.drawTextOnPath(str, path, f9, f10, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawTextOnPath(str, path, f9, f10, a3);
        }
    }

    public final void drawTextRun(CharSequence charSequence, int i6, int i9, int i10, int i11, float f9, float f10, boolean z9, Paint paint) {
        CharSequence charSequence2 = charSequence;
        k.f(charSequence, "text");
        k.f(paint, "paint");
        try {
            super.drawTextRun(charSequence, i6, i9, i10, i11, f9, f10, z9, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawTextRun(charSequence, i6, i9, i10, i11, f9, f10, z9, a3);
        }
    }

    public final void drawVertices(Canvas.VertexMode vertexMode, int i6, float[] fArr, int i9, float[] fArr2, int i10, int[] iArr, int i11, short[] sArr, int i12, int i13, Paint paint) {
        Canvas.VertexMode vertexMode2 = vertexMode;
        k.f(vertexMode, "mode");
        k.f(fArr, "verts");
        k.f(paint, "paint");
        try {
            super.drawVertices(vertexMode, i6, fArr, i9, fArr2, i10, iArr, i11, sArr, i12, i13, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawVertices(vertexMode, i6, fArr, i9, fArr2, i10, iArr, i11, sArr, i12, i13, a3);
        }
    }

    public final void setBitmap(Bitmap bitmap) {
    }

    public final void drawArc(float f9, float f10, float f11, float f12, float f13, float f14, boolean z9, Paint paint) {
        k.f(paint, "paint");
        try {
            super.drawArc(f9, f10, f11, f12, f13, f14, z9, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawArc(f9, f10, f11, f12, f13, f14, z9, a3);
        }
    }

    public final void drawLines(float[] fArr, int i6, int i9, Paint paint) {
        k.f(fArr, "pts");
        k.f(paint, "paint");
        try {
            super.drawLines(fArr, i6, i9, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawLines(fArr, i6, i9, a3);
        }
    }

    public final void drawOval(float f9, float f10, float f11, float f12, Paint paint) {
        k.f(paint, "paint");
        try {
            super.drawOval(f9, f10, f11, f12, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawOval(f9, f10, f11, f12, a3);
        }
    }

    public final void drawPoints(float[] fArr, int i6, int i9, Paint paint) {
        k.f(paint, "paint");
        try {
            super.drawPoints(fArr, i6, i9, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawPoints(fArr, i6, i9, a3);
        }
    }

    public final void drawPosText(String str, float[] fArr, Paint paint) {
        k.f(str, "text");
        k.f(fArr, "pos");
        k.f(paint, "paint");
        try {
            super.drawPosText(str, fArr, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawPosText(str, fArr, a3);
        }
    }

    public final void drawRect(RectF rectF, Paint paint) {
        k.f(rectF, "rect");
        k.f(paint, "paint");
        try {
            super.drawRect(rectF, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawRect(rectF, a3);
        }
    }

    public final void drawRoundRect(float f9, float f10, float f11, float f12, float f13, float f14, Paint paint) {
        k.f(paint, "paint");
        try {
            super.drawRoundRect(f9, f10, f11, f12, f13, f14, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawRoundRect(f9, f10, f11, f12, f13, f14, a3);
        }
    }

    public final void drawText(char[] cArr, int i6, int i9, float f9, float f10, Paint paint) {
        k.f(cArr, "text");
        k.f(paint, "paint");
        try {
            super.drawText(cArr, i6, i9, f9, f10, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawText(cArr, i6, i9, f9, f10, a3);
        }
    }

    public final void drawTextOnPath(char[] cArr, int i6, int i9, Path path, float f9, float f10, Paint paint) {
        char[] cArr2 = cArr;
        k.f(cArr, "text");
        Path path2 = path;
        k.f(path, "path");
        k.f(paint, "paint");
        try {
            super.drawTextOnPath(cArr, i6, i9, path, f9, f10, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawTextOnPath(cArr, i6, i9, path, f9, f10, a3);
        }
    }

    public final void drawBitmap(Bitmap bitmap, float f9, float f10, Paint paint) {
        k.f(bitmap, "bitmap");
        Bitmap a3 = a(bitmap);
        if (a3 != null) {
            try {
                super.drawBitmap(a3, f9, f10, paint);
            } catch (Exception unused) {
                super.drawBitmap(a3, f9, f10, a(paint));
            }
        }
    }

    public final void drawDoubleRoundRect(RectF rectF, float f9, float f10, RectF rectF2, float f11, float f12, Paint paint) {
        RectF rectF3 = rectF;
        k.f(rectF, "outer");
        RectF rectF4 = rectF2;
        k.f(rectF2, "inner");
        k.f(paint, "paint");
        try {
            super.drawDoubleRoundRect(rectF, f9, f10, rectF2, f11, f12, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawDoubleRoundRect(rectF, f9, f10, rectF2, f11, f12, a3);
        }
    }

    public final void drawPicture(Picture picture, Rect rect) {
        k.f(picture, "picture");
        k.f(rect, "dst");
        if (!picture.equals(this.f14803a)) {
            super.drawPicture(picture, rect);
        }
    }

    public final void drawTextRun(char[] cArr, int i6, int i9, int i10, int i11, float f9, float f10, boolean z9, Paint paint) {
        char[] cArr2 = cArr;
        k.f(cArr, "text");
        k.f(paint, "paint");
        try {
            super.drawTextRun(cArr, i6, i9, i10, i11, f9, f10, z9, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawTextRun(cArr, i6, i9, i10, i11, f9, f10, z9, a3);
        }
    }

    public final void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        k.f(ninePatch, "patch");
        k.f(rectF, "dst");
        if (Build.VERSION.SDK_INT >= 31 && ninePatch.getBitmap().getConfig() != Bitmap.Config.HARDWARE) {
            try {
                super.drawPatch(ninePatch, rectF, paint);
            } catch (Exception unused) {
                Paint a3 = a(paint);
                k.c(a3);
                super.drawPatch(ninePatch, rectF, a3);
            }
        }
    }

    public final void drawRect(float f9, float f10, float f11, float f12, Paint paint) {
        k.f(paint, "paint");
        try {
            super.drawRect(f9, f10, f11, f12, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawRect(f9, f10, f11, f12, a3);
        }
    }

    public final void drawText(String str, int i6, int i9, float f9, float f10, Paint paint) {
        k.f(str, "text");
        k.f(paint, "paint");
        try {
            super.drawText(str, i6, i9, f9, f10, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawText(str, i6, i9, f9, f10, a3);
        }
    }

    public final void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        k.f(bitmap, "bitmap");
        k.f(rect2, "dst");
        Bitmap a3 = a(bitmap);
        if (a3 != null) {
            try {
                super.drawBitmap(a3, rect, rect2, paint);
            } catch (Exception unused) {
                super.drawBitmap(a3, rect, rect2, a(paint));
            }
        }
    }

    public final void drawPicture(Picture picture, RectF rectF) {
        k.f(picture, "picture");
        k.f(rectF, "dst");
        if (!picture.equals(this.f14803a)) {
            super.drawPicture(picture, rectF);
        }
    }

    public final void drawText(CharSequence charSequence, int i6, int i9, float f9, float f10, Paint paint) {
        k.f(charSequence, "text");
        k.f(paint, "paint");
        try {
            super.drawText(charSequence, i6, i9, f9, f10, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawText(charSequence, i6, i9, f9, f10, a3);
        }
    }

    public final void drawTextRun(MeasuredText measuredText, int i6, int i9, int i10, int i11, float f9, float f10, boolean z9, Paint paint) {
        MeasuredText measuredText2 = measuredText;
        k.f(measuredText, "text");
        k.f(paint, "paint");
        try {
            super.drawTextRun(measuredText, i6, i9, i10, i11, f9, f10, z9, paint);
        } catch (Exception unused) {
            Paint a3 = a(paint);
            k.c(a3);
            super.drawTextRun(measuredText, i6, i9, i10, i11, f9, f10, z9, a3);
        }
    }

    public final void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        k.f(bitmap, "bitmap");
        k.f(rectF, "dst");
        Bitmap a3 = a(bitmap);
        if (a3 != null) {
            try {
                super.drawBitmap(a3, rect, rectF, paint);
            } catch (Exception unused) {
                super.drawBitmap(a3, rect, rectF, a(paint));
            }
        }
    }

    public final void drawBitmap(int[] iArr, int i6, int i9, int i10, int i11, int i12, int i13, boolean z9, Paint paint) {
        int[] iArr2 = iArr;
        k.f(iArr, "colors");
        try {
            super.drawBitmap(iArr, i6, i9, i10, i11, i12, i13, z9, paint);
        } catch (Exception unused) {
            super.drawBitmap(iArr, i6, i9, i10, i11, i12, i13, z9, a(paint));
        }
    }

    public static Paint a(Paint paint) {
        if ((paint != null ? paint.getShader() : null) == null) {
            return paint;
        }
        Paint paint2 = new Paint();
        paint2.set(paint);
        paint2.setShader((Shader) null);
        return paint2;
    }

    public final void drawBitmap(int[] iArr, int i6, int i9, float f9, float f10, int i10, int i11, boolean z9, Paint paint) {
        int[] iArr2 = iArr;
        k.f(iArr, "colors");
        try {
            super.drawBitmap(iArr, i6, i9, f9, f10, i10, i11, z9, paint);
        } catch (Exception unused) {
            super.drawBitmap(iArr, i6, i9, f9, f10, i10, i11, z9, a(paint));
        }
    }
}
