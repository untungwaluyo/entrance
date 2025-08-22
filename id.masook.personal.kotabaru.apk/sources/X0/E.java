package X0;

import android.graphics.Matrix;
import android.view.View;

public final class E extends D {
    public final float i(View view) {
        return view.getTransitionAlpha();
    }

    public final void j(View view, int i6, int i9, int i10, int i11) {
        view.setLeftTopRightBottom(i6, i9, i10, i11);
    }

    public final void l(View view, float f9) {
        view.setTransitionAlpha(f9);
    }

    public final void m(View view, int i6) {
        view.setTransitionVisibility(i6);
    }

    public final void n(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    public final void p(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
