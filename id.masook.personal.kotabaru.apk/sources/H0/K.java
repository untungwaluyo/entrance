package H0;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.material.carousel.CarouselLayoutManager;

public final class K extends F {

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ int f1573p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ Object f1574q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(Object obj, Context context, int i6) {
        super(context);
        this.f1573p = i6;
        this.f1574q = obj;
    }

    public int b(View view, int i6) {
        switch (this.f1573p) {
            case 1:
                ((CarouselLayoutManager) this.f1574q).getClass();
                return 0;
            default:
                return super.b(view, i6);
        }
    }

    public int c(View view, int i6) {
        switch (this.f1573p) {
            case 1:
                ((CarouselLayoutManager) this.f1574q).getClass();
                return 0;
            default:
                return super.c(view, i6);
        }
    }

    public float d(DisplayMetrics displayMetrics) {
        switch (this.f1573p) {
            case 0:
                return 100.0f / ((float) displayMetrics.densityDpi);
            default:
                return super.d(displayMetrics);
        }
    }

    public int e(int i6) {
        switch (this.f1573p) {
            case 0:
                return Math.min(100, super.e(i6));
            default:
                return super.e(i6);
        }
    }

    public PointF f(int i6) {
        switch (this.f1573p) {
            case 1:
                ((CarouselLayoutManager) this.f1574q).getClass();
                return null;
            default:
                return super.f(i6);
        }
    }

    public void h(View view, i0 i0Var) {
        switch (this.f1573p) {
            case 0:
                L l5 = (L) this.f1574q;
                int[] b9 = l5.b(l5.f1575a.getLayoutManager(), view);
                int i6 = b9[0];
                int i9 = b9[1];
                int ceil = (int) Math.ceil(((double) e(Math.max(Math.abs(i6), Math.abs(i9)))) / 0.3356d);
                if (ceil > 0) {
                    DecelerateInterpolator decelerateInterpolator = this.f1561i;
                    i0Var.f1671a = i6;
                    i0Var.f1672b = i9;
                    i0Var.f1673c = ceil;
                    i0Var.f1675e = decelerateInterpolator;
                    i0Var.f1676f = true;
                    return;
                }
                return;
            default:
                super.h(view, i0Var);
                return;
        }
    }
}
