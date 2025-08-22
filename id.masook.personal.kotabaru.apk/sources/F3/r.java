package F3;

import android.graphics.Matrix;
import android.graphics.Path;

public final class r extends s {

    /* renamed from: b  reason: collision with root package name */
    public float f1279b;

    /* renamed from: c  reason: collision with root package name */
    public float f1280c;

    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f1281a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f1279b, this.f1280c);
        path.transform(matrix);
    }
}
