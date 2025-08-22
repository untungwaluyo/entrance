package V;

import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;

public abstract class F {
    public static WindowInsetsCompat a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        WindowInsetsCompat r7 = WindowInsetsCompat.r(rootWindowInsets);
        r7.f7256a.r(r7);
        r7.f7256a.d(view.getRootView());
        return r7;
    }

    public static void b(View view, int i6, int i9) {
        view.setScrollIndicators(i6, i9);
    }
}
