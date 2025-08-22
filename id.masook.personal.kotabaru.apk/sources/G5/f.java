package G5;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import io.sentry.internal.debugmeta.c;
import org.xml.sax.Attributes;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final float f1454a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1455b;

    /* renamed from: c  reason: collision with root package name */
    public float f1456c;

    /* renamed from: d  reason: collision with root package name */
    public float f1457d;

    /* renamed from: e  reason: collision with root package name */
    public final String[] f1458e;

    /* renamed from: f  reason: collision with root package name */
    public final TextPaint f1459f = null;

    /* renamed from: g  reason: collision with root package name */
    public final TextPaint f1460g = null;

    /* renamed from: h  reason: collision with root package name */
    public String f1461h;

    /* renamed from: i  reason: collision with root package name */
    public final int f1462i = 0;
    public final int j = 0;

    /* renamed from: k  reason: collision with root package name */
    public final RectF f1463k = new RectF();

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ g f1464l;

    public f(g gVar, Attributes attributes, f fVar) {
        Paint paint;
        Paint paint2;
        float f9;
        String[] strArr;
        float f10;
        this.f1464l = gVar;
        a.c("id", attributes);
        String c9 = a.c("x", attributes);
        float f11 = 0.0f;
        if (c9 == null || (!c9.contains(",") && !c9.contains(" "))) {
            if (fVar != null) {
                f9 = fVar.f1454a;
            } else {
                f9 = 0.0f;
            }
            this.f1454a = a.d(c9, Float.valueOf(f9)).floatValue();
            if (fVar != null) {
                strArr = fVar.f1458e;
            } else {
                strArr = null;
            }
            this.f1458e = strArr;
        } else {
            if (fVar != null) {
                f10 = fVar.f1454a;
            } else {
                f10 = 0.0f;
            }
            this.f1454a = f10;
            this.f1458e = c9.split("[, ]");
        }
        this.f1455b = a.d(a.c("y", attributes), Float.valueOf(fVar != null ? fVar.f1455b : f11)).floatValue();
        this.f1461h = null;
        c cVar = new c(attributes);
        if (gVar.c(cVar, (RectF) null)) {
            TextPaint textPaint = new TextPaint((fVar == null || (paint2 = fVar.f1460g) == null) ? gVar.f1475h : paint2);
            this.f1460g = textPaint;
            textPaint.setLinearText(true);
            g.a(gVar, attributes, cVar, textPaint);
        }
        if (gVar.g(cVar, (RectF) null)) {
            TextPaint textPaint2 = new TextPaint((fVar == null || (paint = fVar.f1459f) == null) ? gVar.f1471d : paint);
            this.f1459f = textPaint2;
            textPaint2.setLinearText(true);
            g.a(gVar, attributes, cVar, textPaint2);
        }
        String c10 = a.c("text-align", attributes);
        c10 = c10 == null ? cVar.l("text-align") : c10;
        if (c10 == null && fVar != null) {
            this.f1462i = fVar.f1462i;
        } else if ("center".equals(c10)) {
            this.f1462i = 1;
        } else if ("right".equals(c10)) {
            this.f1462i = 2;
        }
        String c11 = a.c("alignment-baseline", attributes);
        c11 = c11 == null ? cVar.l("alignment-baseline") : c11;
        if (c11 == null && fVar != null) {
            this.j = fVar.j;
        } else if ("middle".equals(c11)) {
            this.j = 1;
        } else if ("top".equals(c11)) {
            this.j = 2;
        }
    }

    public final void a(Canvas canvas, f fVar, boolean z9) {
        TextPaint textPaint;
        int i6;
        int i9 = 0;
        if (z9) {
            textPaint = fVar.f1460g;
        } else {
            textPaint = fVar.f1459f;
        }
        g gVar = this.f1464l;
        gVar.f1468a.getClass();
        String[] strArr = fVar.f1458e;
        float f9 = fVar.f1455b;
        if (strArr == null || strArr.length <= 0) {
            canvas.drawText(fVar.f1461h, fVar.f1454a + fVar.f1456c, f9 + fVar.f1457d, textPaint);
        } else {
            Float d9 = a.d(strArr[0], (Float) null);
            Float valueOf = Float.valueOf(0.0f);
            if (d9 != null) {
                float floatValue = d9.floatValue();
                int i10 = 0;
                while (true) {
                    if (i10 >= fVar.f1461h.length()) {
                        i9 = i10;
                        break;
                    } else if (i10 < strArr.length && ((i6 = i10 + 1) >= strArr.length || (valueOf = a.d(strArr[i6], (Float) null)) != null)) {
                        canvas.drawText(new String(new char[]{fVar.f1461h.charAt(i10)}), floatValue + fVar.f1456c, fVar.f1457d + f9, textPaint);
                        floatValue = valueOf.floatValue();
                        i10 = i6;
                    }
                }
                i9 = i10 - 1;
            }
            if (i9 < fVar.f1461h.length()) {
                canvas.drawText(fVar.f1461h.substring(i9), this.f1454a + fVar.f1456c, f9 + fVar.f1457d, textPaint);
            }
        }
        gVar.i();
    }
}
