package V;

import android.view.View;
import android.view.WindowInsets;

public abstract class C {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i6 = M.f5793a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static WindowInsets b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void c(View view) {
        view.requestApplyInsets();
    }
}
