package F3;

import E3.a;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

public final class o extends t {

    /* renamed from: c  reason: collision with root package name */
    public final q f1268c;

    public o(q qVar) {
        this.f1268c = qVar;
    }

    public final void a(Matrix matrix, a aVar, int i6, Canvas canvas) {
        boolean z9;
        a aVar2 = aVar;
        int i9 = i6;
        Canvas canvas2 = canvas;
        q qVar = this.f1268c;
        float f9 = qVar.f1277f;
        float f10 = qVar.f1278g;
        RectF rectF = new RectF(qVar.f1273b, qVar.f1274c, qVar.f1275d, qVar.f1276e);
        aVar.getClass();
        if (f10 < 0.0f) {
            z9 = true;
        } else {
            z9 = false;
        }
        Path path = aVar2.f1001g;
        int[] iArr = a.f993k;
        if (z9) {
            iArr[0] = 0;
            iArr[1] = aVar2.f1000f;
            iArr[2] = aVar2.f999e;
            iArr[3] = aVar2.f998d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f9, f10);
            path.close();
            float f11 = (float) (-i9);
            rectF.inset(f11, f11);
            iArr[0] = 0;
            iArr[1] = aVar2.f998d;
            iArr[2] = aVar2.f999e;
            iArr[3] = aVar2.f1000f;
        }
        float width = rectF.width() / 2.0f;
        if (width > 0.0f) {
            float f12 = 1.0f - (((float) i9) / width);
            float[] fArr = a.f994l;
            fArr[1] = f12;
            fArr[2] = ((1.0f - f12) / 2.0f) + f12;
            RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP);
            Paint paint = aVar2.f996b;
            paint.setShader(radialGradient);
            canvas.save();
            canvas2.concat(matrix);
            canvas2.scale(1.0f, rectF.height() / rectF.width());
            if (!z9) {
                canvas2.clipPath(path, Region.Op.DIFFERENCE);
                canvas2.drawPath(path, aVar2.f1002h);
            }
            canvas.drawArc(rectF, f9, f10, true, paint);
            canvas.restore();
        }
    }
}
