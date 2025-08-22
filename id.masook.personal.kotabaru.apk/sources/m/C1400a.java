package m;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import java.util.Locale;

/* renamed from: m.a  reason: case insensitive filesystem */
public final class C1400a implements TransformationMethod {

    /* renamed from: a  reason: collision with root package name */
    public Locale f20471a;

    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (charSequence != null) {
            return charSequence.toString().toUpperCase(this.f20471a);
        }
        return null;
    }

    public final void onFocusChanged(View view, CharSequence charSequence, boolean z9, int i6, Rect rect) {
    }
}
