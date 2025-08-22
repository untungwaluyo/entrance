package x3;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.support.v4.media.session.h;

public final class d implements TypeEvaluator {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f24088a = new float[9];

    /* renamed from: b  reason: collision with root package name */
    public final float[] f24089b = new float[9];

    /* renamed from: c  reason: collision with root package name */
    public final Matrix f24090c = new Matrix();

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i f24091d;

    public d(i iVar) {
        this.f24091d = iVar;
    }

    public final Object evaluate(float f9, Object obj, Object obj2) {
        this.f24091d.f24134p = f9;
        float[] fArr = this.f24088a;
        ((Matrix) obj).getValues(fArr);
        float[] fArr2 = this.f24089b;
        ((Matrix) obj2).getValues(fArr2);
        for (int i6 = 0; i6 < 9; i6++) {
            float f10 = fArr2[i6];
            float f11 = fArr[i6];
            fArr2[i6] = h.g(f10, f11, f9, f11);
        }
        Matrix matrix = this.f24090c;
        matrix.setValues(fArr2);
        return matrix;
    }
}
