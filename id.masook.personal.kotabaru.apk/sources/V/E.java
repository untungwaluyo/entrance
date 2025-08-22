package V;

import M.c;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;
import id.masook.personal.kotabaru.R;

public abstract class E {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static WindowInsetsCompat b(View view, WindowInsetsCompat windowInsetsCompat, Rect rect) {
        WindowInsets q5 = windowInsetsCompat.q();
        if (q5 != null) {
            return WindowInsetsCompat.s(view.computeSystemWindowInsets(q5, rect), view);
        }
        rect.setEmpty();
        return windowInsetsCompat;
    }

    public static ColorStateList c(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode d(View view) {
        return view.getBackgroundTintMode();
    }

    public static float e(View view) {
        return view.getElevation();
    }

    public static WindowInsetsCompat f(View view) {
        f0 f0Var;
        if (!a0.f5825d || !view.isAttachedToWindow()) {
            return null;
        }
        try {
            Object obj = a0.f5822a.get(view.getRootView());
            if (obj == null) {
                return null;
            }
            Rect rect = (Rect) a0.f5823b.get(obj);
            Rect rect2 = (Rect) a0.f5824c.get(obj);
            if (rect == null || rect2 == null) {
                return null;
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 34) {
                f0Var = new e0();
            } else if (i6 >= 30) {
                f0Var = new d0();
            } else if (i6 >= 29) {
                f0Var = new c0();
            } else {
                f0Var = new b0();
            }
            f0Var.e(c.b(rect.left, rect.top, rect.right, rect.bottom));
            f0Var.g(c.b(rect2.left, rect2.top, rect2.right, rect2.bottom));
            WindowInsetsCompat b9 = f0Var.b();
            b9.f7256a.r(b9);
            b9.f7256a.d(view.getRootView());
            return b9;
        } catch (IllegalAccessException e9) {
            e9.getMessage();
            return null;
        }
    }

    public static String g(View view) {
        return view.getTransitionName();
    }

    public static float h(View view) {
        return view.getZ();
    }

    public static boolean i(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static void j(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void k(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void l(View view, float f9) {
        view.setElevation(f9);
    }

    public static void m(View view, C0204n nVar) {
        D d9;
        if (nVar != null) {
            d9 = new D(view, nVar);
        } else {
            d9 = null;
        }
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, d9);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) == null) {
            if (d9 != null) {
                view.setOnApplyWindowInsetsListener(d9);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            }
        }
    }

    public static void n(View view) {
        view.stopNestedScroll();
    }
}
