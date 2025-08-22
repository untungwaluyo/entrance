package h3;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* renamed from: h3.c  reason: case insensitive filesystem */
public final class C1043c extends Property {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f16923a = new Matrix();

    public C1043c() {
        super(Matrix.class, "imageMatrixProperty");
    }

    public final Object get(Object obj) {
        Matrix matrix = this.f16923a;
        matrix.set(((ImageView) obj).getImageMatrix());
        return matrix;
    }

    public final void set(Object obj, Object obj2) {
        ((ImageView) obj).setImageMatrix((Matrix) obj2);
    }
}
