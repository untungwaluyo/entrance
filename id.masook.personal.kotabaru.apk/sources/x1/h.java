package x1;

import B1.a;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import io.sentry.internal.debugmeta.c;
import p1.u;
import p1.y;
import q1.C1603a;
import s1.e;
import s1.r;

public final class h extends b {

    /* renamed from: D  reason: collision with root package name */
    public final RectF f24033D = new RectF();

    /* renamed from: E  reason: collision with root package name */
    public final C1603a f24034E;

    /* renamed from: F  reason: collision with root package name */
    public final float[] f24035F;

    /* renamed from: G  reason: collision with root package name */
    public final Path f24036G;

    /* renamed from: H  reason: collision with root package name */
    public final e f24037H;

    /* renamed from: I  reason: collision with root package name */
    public r f24038I;

    /* renamed from: J  reason: collision with root package name */
    public r f24039J;

    public h(u uVar, e eVar) {
        super(uVar, eVar);
        C1603a aVar = new C1603a();
        this.f24034E = aVar;
        this.f24035F = new float[8];
        this.f24036G = new Path();
        this.f24037H = eVar;
        aVar.setAlpha(0);
        aVar.setStyle(Paint.Style.FILL);
        aVar.setColor(eVar.f24017l);
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        super.a(rectF, matrix, z9);
        RectF rectF2 = this.f24033D;
        e eVar = this.f24037H;
        rectF2.set(0.0f, 0.0f, (float) eVar.j, (float) eVar.f24016k);
        this.f23975n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        super.f(colorFilter, cVar);
        if (colorFilter == y.f22104F) {
            this.f24038I = new r(cVar, (Object) null);
        } else if (colorFilter == 1) {
            this.f24039J = new r(cVar, (Object) null);
        }
    }

    public final void k(Canvas canvas, Matrix matrix, int i6, a aVar) {
        Integer num;
        int i9;
        e eVar = this.f24037H;
        int alpha = Color.alpha(eVar.f24017l);
        if (alpha != 0) {
            r rVar = this.f24039J;
            if (rVar == null) {
                num = null;
            } else {
                num = (Integer) rVar.e();
            }
            C1603a aVar2 = this.f24034E;
            if (num != null) {
                aVar2.setColor(num.intValue());
            } else {
                aVar2.setColor(eVar.f24017l);
            }
            e eVar2 = this.f23984w.j;
            if (eVar2 == null) {
                i9 = 100;
            } else {
                i9 = ((Integer) eVar2.e()).intValue();
            }
            int i10 = (int) ((((((float) alpha) / 255.0f) * ((float) i9)) / 100.0f) * (((float) i6) / 255.0f) * 255.0f);
            aVar2.setAlpha(i10);
            if (aVar == null) {
                aVar2.clearShadowLayer();
            } else if (Color.alpha(aVar.f336d) > 0) {
                aVar2.setShadowLayer(Math.max(aVar.f333a, Float.MIN_VALUE), aVar.f334b, aVar.f335c, aVar.f336d);
            } else {
                aVar2.clearShadowLayer();
            }
            r rVar2 = this.f24038I;
            if (rVar2 != null) {
                aVar2.setColorFilter((ColorFilter) rVar2.e());
            }
            if (i10 > 0) {
                float[] fArr = this.f24035F;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                float f9 = (float) eVar.j;
                fArr[2] = f9;
                fArr[3] = 0.0f;
                fArr[4] = f9;
                float f10 = (float) eVar.f24016k;
                fArr[5] = f10;
                fArr[6] = 0.0f;
                fArr[7] = f10;
                matrix.mapPoints(fArr);
                Path path = this.f24036G;
                path.reset();
                path.moveTo(fArr[0], fArr[1]);
                path.lineTo(fArr[2], fArr[3]);
                path.lineTo(fArr[4], fArr[5]);
                path.lineTo(fArr[6], fArr[7]);
                path.lineTo(fArr[0], fArr[1]);
                path.close();
                canvas.drawPath(path, aVar2);
            }
        }
    }
}
