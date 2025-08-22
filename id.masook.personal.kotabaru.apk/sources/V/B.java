package V;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import java.util.Map;
import java.util.WeakHashMap;

public final class B implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final WeakHashMap f5788a = new WeakHashMap();

    public final void onGlobalLayout() {
        boolean z9;
        int i6;
        if (Build.VERSION.SDK_INT < 28) {
            for (Map.Entry entry : this.f5788a.entrySet()) {
                View view = (View) entry.getKey();
                boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
                if (!view.isShown() || view.getWindowVisibility() != 0) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (booleanValue != z9) {
                    if (z9) {
                        i6 = 16;
                    } else {
                        i6 = 32;
                    }
                    ViewCompat.M(view, i6);
                    entry.setValue(Boolean.valueOf(z9));
                }
            }
        }
    }

    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public final void onViewDetachedFromWindow(View view) {
    }
}
