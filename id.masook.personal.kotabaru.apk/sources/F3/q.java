package F3;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

public final class q extends s {

    /* renamed from: h  reason: collision with root package name */
    public static final RectF f1272h = new RectF();

    /* renamed from: b  reason: collision with root package name */
    public final float f1273b;

    /* renamed from: c  reason: collision with root package name */
    public final float f1274c;

    /* renamed from: d  reason: collision with root package name */
    public final float f1275d;

    /* renamed from: e  reason: collision with root package name */
    public final float f1276e;

    /* renamed from: f  reason: collision with root package name */
    public float f1277f;

    /* renamed from: g  reason: collision with root package name */
    public float f1278g;

    public q(float f9, float f10, float f11, float f12) {
        this.f1273b = f9;
        this.f1274c = f10;
        this.f1275d = f11;
        this.f1276e = f12;
    }

    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f1281a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = f1272h;
        rectF.set(this.f1273b, this.f1274c, this.f1275d, this.f1276e);
        path.arcTo(rectF, this.f1277f, this.f1278g, false);
        path.transform(matrix);
    }
}
