package V;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import androidx.core.view.WindowInsetsAnimationCompat$Callback;
import androidx.core.view.WindowInsetsCompat;
import id.masook.personal.kotabaru.R;
import java.util.List;
import u0.C1750a;

public final class V extends Y {

    /* renamed from: e  reason: collision with root package name */
    public static final PathInterpolator f5807e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: f  reason: collision with root package name */
    public static final C1750a f5808f = new C1750a(0);

    /* renamed from: g  reason: collision with root package name */
    public static final DecelerateInterpolator f5809g = new DecelerateInterpolator(1.5f);

    /* renamed from: h  reason: collision with root package name */
    public static final AccelerateInterpolator f5810h = new AccelerateInterpolator(1.5f);

    public static void e(View view, Z z9) {
        WindowInsetsAnimationCompat$Callback j = j(view);
        if (j != null) {
            j.b(z9);
            if (j.a() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                e(viewGroup.getChildAt(i6), z9);
            }
        }
    }

    public static void f(View view, Z z9, WindowInsetsCompat windowInsetsCompat, boolean z10) {
        WindowInsetsAnimationCompat$Callback j = j(view);
        if (j != null) {
            j.f7253a = windowInsetsCompat;
            if (!z10) {
                j.c(z9);
                if (j.a() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                f(viewGroup.getChildAt(i6), z9, windowInsetsCompat, z10);
            }
        }
    }

    public static void g(View view, WindowInsetsCompat windowInsetsCompat, List list) {
        WindowInsetsAnimationCompat$Callback j = j(view);
        if (j != null) {
            windowInsetsCompat = j.d(windowInsetsCompat, list);
            if (j.a() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                g(viewGroup.getChildAt(i6), windowInsetsCompat, list);
            }
        }
    }

    public static void h(View view, Z z9, S s3) {
        WindowInsetsAnimationCompat$Callback j = j(view);
        if (j != null) {
            j.e(z9, s3);
            if (j.a() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                h(viewGroup.getChildAt(i6), z9, s3);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        if (view.getTag(R.id.tag_on_apply_window_listener) != null) {
            return windowInsets;
        }
        return view.onApplyWindowInsets(windowInsets);
    }

    public static WindowInsetsAnimationCompat$Callback j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof U) {
            return ((U) tag).f5805a;
        }
        return null;
    }
}
