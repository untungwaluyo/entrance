package V;

import M.c;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.core.view.WindowInsetsCompat;
import java.util.Collections;

public final class T implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Z f5800a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WindowInsetsCompat f5801b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ WindowInsetsCompat f5802c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5803d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ View f5804e;

    public T(Z z9, WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int i6, View view) {
        this.f5800a = z9;
        this.f5801b = windowInsetsCompat;
        this.f5802c = windowInsetsCompat2;
        this.f5803d = i6;
        this.f5804e = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        f0 f0Var;
        float f9;
        Z z9;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        Z z10 = this.f5800a;
        z10.f5820a.d(animatedFraction);
        float b9 = z10.f5820a.b();
        PathInterpolator pathInterpolator = V.f5807e;
        int i6 = Build.VERSION.SDK_INT;
        WindowInsetsCompat windowInsetsCompat = this.f5801b;
        if (i6 >= 34) {
            f0Var = new e0(windowInsetsCompat);
        } else if (i6 >= 30) {
            f0Var = new d0(windowInsetsCompat);
        } else if (i6 >= 29) {
            f0Var = new c0(windowInsetsCompat);
        } else {
            f0Var = new b0(windowInsetsCompat);
        }
        int i9 = 1;
        while (i9 <= 512) {
            if ((this.f5803d & i9) == 0) {
                f0Var.c(i9, windowInsetsCompat.e(i9));
                f9 = b9;
                z9 = z10;
            } else {
                c e9 = windowInsetsCompat.e(i9);
                c e10 = this.f5802c.e(i9);
                float f10 = 1.0f - b9;
                f9 = b9;
                z9 = z10;
                f0Var.c(i9, WindowInsetsCompat.n(e9, (int) (((double) (((float) (e9.f3877a - e10.f3877a)) * f10)) + 0.5d), (int) (((double) (((float) (e9.f3878b - e10.f3878b)) * f10)) + 0.5d), (int) (((double) (((float) (e9.f3879c - e10.f3879c)) * f10)) + 0.5d), (int) (((double) (((float) (e9.f3880d - e10.f3880d)) * f10)) + 0.5d)));
            }
            i9 <<= 1;
            b9 = f9;
            z10 = z9;
        }
        V.g(this.f5804e, f0Var.b(), Collections.singletonList(z10));
    }
}
