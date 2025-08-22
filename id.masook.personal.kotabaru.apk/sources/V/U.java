package V;

import A3.b;
import I0.N;
import M.c;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat$Callback;
import androidx.core.view.WindowInsetsCompat;
import java.util.Objects;

public final class U implements View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final WindowInsetsAnimationCompat$Callback f5805a;

    /* renamed from: b  reason: collision with root package name */
    public WindowInsetsCompat f5806b;

    public U(View view, WindowInsetsAnimationCompat$Callback windowInsetsAnimationCompat$Callback) {
        WindowInsetsCompat windowInsetsCompat;
        f0 f0Var;
        this.f5805a = windowInsetsAnimationCompat$Callback;
        WindowInsetsCompat z9 = ViewCompat.z(view);
        if (z9 != null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 34) {
                f0Var = new e0(z9);
            } else if (i6 >= 30) {
                f0Var = new d0(z9);
            } else if (i6 >= 29) {
                f0Var = new c0(z9);
            } else {
                f0Var = new b0(z9);
            }
            windowInsetsCompat = f0Var.b();
        } else {
            windowInsetsCompat = null;
        }
        this.f5806b = windowInsetsCompat;
    }

    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j;
        boolean z9;
        boolean z10;
        View view2 = view;
        WindowInsets windowInsets2 = windowInsets;
        if (!view.isLaidOut()) {
            this.f5806b = WindowInsetsCompat.s(windowInsets2, view2);
            return V.i(view, windowInsets);
        }
        WindowInsetsCompat s3 = WindowInsetsCompat.s(windowInsets2, view2);
        if (this.f5806b == null) {
            this.f5806b = ViewCompat.z(view);
        }
        if (this.f5806b == null) {
            this.f5806b = s3;
            return V.i(view, windowInsets);
        }
        WindowInsetsAnimationCompat$Callback j5 = V.j(view);
        if (j5 != null && Objects.equals(j5.f7253a, s3)) {
            return V.i(view, windowInsets);
        }
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        WindowInsetsCompat windowInsetsCompat = this.f5806b;
        for (int i6 = 1; i6 <= 512; i6 <<= 1) {
            c e9 = s3.e(i6);
            c e10 = windowInsetsCompat.e(i6);
            int i9 = e9.f3877a;
            int i10 = e10.f3877a;
            if (i9 > i10 || e9.f3878b > e10.f3878b || e9.f3879c > e10.f3879c || e9.f3880d > e10.f3880d) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (i9 < i10 || e9.f3878b < e10.f3878b || e9.f3879c < e10.f3879c || e9.f3880d < e10.f3880d) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z9 != z10) {
                if (z9) {
                    iArr[0] = iArr[0] | i6;
                } else {
                    iArr2[0] = iArr2[0] | i6;
                }
            }
        }
        int i11 = iArr[0];
        int i12 = iArr2[0];
        int i13 = i11 | i12;
        if (i13 == 0) {
            this.f5806b = s3;
            return V.i(view, windowInsets);
        }
        WindowInsetsCompat windowInsetsCompat2 = this.f5806b;
        if ((n0.a() & i11) != 0) {
            interpolator = V.f5807e;
        } else if ((n0.a() & i12) != 0) {
            interpolator = V.f5808f;
        } else if ((i11 & n0.d()) != 0) {
            interpolator = V.f5809g;
        } else if ((n0.d() & i12) != 0) {
            interpolator = V.f5810h;
        } else {
            interpolator = null;
        }
        if ((n0.a() & i13) != 0) {
            j = 160;
        } else {
            j = 250;
        }
        Z z11 = new Z(i13, interpolator, j);
        z11.f5820a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(z11.f5820a.a());
        c e11 = s3.e(i13);
        c e12 = windowInsetsCompat2.e(i13);
        S s9 = new S(c.b(Math.min(e11.f3877a, e12.f3877a), Math.min(e11.f3878b, e12.f3878b), Math.min(e11.f3879c, e12.f3879c), Math.min(e11.f3880d, e12.f3880d)), c.b(Math.max(e11.f3877a, e12.f3877a), Math.max(e11.f3878b, e12.f3878b), Math.max(e11.f3879c, e12.f3879c), Math.max(e11.f3880d, e12.f3880d)));
        V.f(view2, z11, s3, false);
        duration.addUpdateListener(new T(z11, s3, windowInsetsCompat2, i13, view));
        duration.addListener(new b(z11, view2, 1));
        C0206p.a(view2, new N((Object) view, (Object) z11, (Object) s9, (Object) duration, 1));
        this.f5806b = s3;
        return V.i(view, windowInsets);
    }
}
