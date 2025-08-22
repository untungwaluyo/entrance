package B1;

import android.graphics.Color;
import android.graphics.Matrix;
import q1.C1603a;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public float f333a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public float f334b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    public float f335c = 0.0f;

    /* renamed from: d  reason: collision with root package name */
    public int f336d = 0;

    /* renamed from: e  reason: collision with root package name */
    public float[] f337e;

    public a(a aVar) {
        this.f333a = aVar.f333a;
        this.f334b = aVar.f334b;
        this.f335c = aVar.f335c;
        this.f336d = aVar.f336d;
        this.f337e = null;
    }

    public final void a(int i6, C1603a aVar) {
        int alpha = Color.alpha(this.f336d);
        int c9 = g.c(i6);
        Matrix matrix = m.f388a;
        int i9 = (int) ((((((float) alpha) / 255.0f) * ((float) c9)) / 255.0f) * 255.0f);
        if (i9 > 0) {
            aVar.setShadowLayer(Math.max(this.f333a, Float.MIN_VALUE), this.f334b, this.f335c, Color.argb(i9, Color.red(this.f336d), Color.green(this.f336d), Color.blue(this.f336d)));
            return;
        }
        aVar.clearShadowLayer();
    }

    public final void b(int i6) {
        this.f336d = Color.argb(Math.round(((float) (g.c(i6) * Color.alpha(this.f336d))) / 255.0f), Color.red(this.f336d), Color.green(this.f336d), Color.blue(this.f336d));
    }

    public final void c(Matrix matrix) {
        if (this.f337e == null) {
            this.f337e = new float[2];
        }
        float[] fArr = this.f337e;
        fArr[0] = this.f334b;
        fArr[1] = this.f335c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f337e;
        this.f334b = fArr2[0];
        this.f335c = fArr2[1];
        this.f333a = matrix.mapRadius(this.f333a);
    }
}
