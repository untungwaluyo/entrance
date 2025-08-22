package F3;

import E3.a;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

public final class p extends t {

    /* renamed from: c  reason: collision with root package name */
    public final r f1269c;

    /* renamed from: d  reason: collision with root package name */
    public final float f1270d;

    /* renamed from: e  reason: collision with root package name */
    public final float f1271e;

    public p(r rVar, float f9, float f10) {
        this.f1269c = rVar;
        this.f1270d = f9;
        this.f1271e = f10;
    }

    public final void a(Matrix matrix, a aVar, int i6, Canvas canvas) {
        a aVar2 = aVar;
        int i9 = i6;
        Canvas canvas2 = canvas;
        r rVar = this.f1269c;
        float f9 = rVar.f1280c;
        float f10 = this.f1271e;
        float f11 = rVar.f1279b;
        float f12 = this.f1270d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot((double) (f9 - f10), (double) (f11 - f12)), 0.0f);
        Matrix matrix2 = this.f1283a;
        matrix2.set(matrix);
        matrix2.preTranslate(f12, f10);
        matrix2.preRotate(b());
        aVar.getClass();
        rectF.bottom += (float) i9;
        rectF.offset(0.0f, (float) (-i9));
        int[] iArr = a.f992i;
        iArr[0] = aVar2.f1000f;
        iArr[1] = aVar2.f999e;
        iArr[2] = aVar2.f998d;
        Paint paint = aVar2.f997c;
        float f13 = rectF.left;
        paint.setShader(new LinearGradient(f13, rectF.top, f13, rectF.bottom, iArr, a.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas2.concat(matrix2);
        canvas2.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        r rVar = this.f1269c;
        return (float) Math.toDegrees(Math.atan((double) ((rVar.f1280c - this.f1271e) / (rVar.f1279b - this.f1270d))));
    }
}
