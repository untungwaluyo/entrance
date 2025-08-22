package p0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import n0.C1438h;

public final class i implements TransformationMethod {

    /* renamed from: a  reason: collision with root package name */
    public final TransformationMethod f21963a;

    public i(TransformationMethod transformationMethod) {
        this.f21963a = transformationMethod;
    }

    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f21963a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || C1438h.a().b() != 1) {
            return charSequence;
        }
        C1438h a3 = C1438h.a();
        a3.getClass();
        return a3.e(charSequence, 0, charSequence.length());
    }

    public final void onFocusChanged(View view, CharSequence charSequence, boolean z9, int i6, Rect rect) {
        TransformationMethod transformationMethod = this.f21963a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z9, i6, rect);
        }
    }
}
