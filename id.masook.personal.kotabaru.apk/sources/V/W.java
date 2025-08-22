package V;

import A8.a;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;
import androidx.core.view.WindowInsetsAnimationCompat$Callback;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public final class W extends WindowInsetsAnimation.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final WindowInsetsAnimationCompat$Callback f5811a;

    /* renamed from: b  reason: collision with root package name */
    public List f5812b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f5813c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f5814d = new HashMap();

    public W(WindowInsetsAnimationCompat$Callback windowInsetsAnimationCompat$Callback) {
        super(windowInsetsAnimationCompat$Callback.a());
        this.f5811a = windowInsetsAnimationCompat$Callback;
    }

    public final Z a(WindowInsetsAnimation windowInsetsAnimation) {
        Z z9 = (Z) this.f5814d.get(windowInsetsAnimation);
        if (z9 == null) {
            z9 = new Z(0, (Interpolator) null, 0);
            if (Build.VERSION.SDK_INT >= 30) {
                z9.f5820a = new X(windowInsetsAnimation);
            }
            this.f5814d.put(windowInsetsAnimation, z9);
        }
        return z9;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f5811a.b(a(windowInsetsAnimation));
        this.f5814d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f5811a.c(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f5813c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f5813c = arrayList2;
            this.f5812b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation l5 = a.l(list.get(size));
            Z a3 = a(l5);
            a3.f5820a.d(l5.getFraction());
            this.f5813c.add(a3);
        }
        return this.f5811a.d(WindowInsetsCompat.r(windowInsets), this.f5812b).q();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        S e9 = this.f5811a.e(a(windowInsetsAnimation), new S(bounds));
        e9.getClass();
        a.n();
        return a.j(e9.f5798a.d(), e9.f5799b.d());
    }
}
