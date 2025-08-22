package H0;

import G.h;
import android.view.View;
import java.util.concurrent.ExecutorService;

/* renamed from: H0.c  reason: case insensitive filesystem */
public abstract class C0005c {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f1625a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static ExecutorService f1626b;

    /* renamed from: c  reason: collision with root package name */
    public static final h f1627c = new h(1);

    public static int c(k0 k0Var, J j, View view, View view2, Y y8, boolean z9) {
        if (y8.v() == 0 || k0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z9) {
            return Math.abs(Y.G(view) - Y.G(view2)) + 1;
        }
        return Math.min(j.n(), j.d(view2) - j.g(view));
    }

    public static int d(k0 k0Var, J j, View view, View view2, Y y8, boolean z9, boolean z10) {
        int i6;
        if (y8.v() == 0 || k0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(Y.G(view), Y.G(view2));
        int max = Math.max(Y.G(view), Y.G(view2));
        if (z10) {
            i6 = Math.max(0, (k0Var.b() - max) - 1);
        } else {
            i6 = Math.max(0, min);
        }
        if (!z9) {
            return i6;
        }
        return Math.round((((float) i6) * (((float) Math.abs(j.d(view2) - j.g(view))) / ((float) (Math.abs(Y.G(view) - Y.G(view2)) + 1)))) + ((float) (j.m() - j.g(view))));
    }

    public static int e(k0 k0Var, J j, View view, View view2, Y y8, boolean z9) {
        if (y8.v() == 0 || k0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z9) {
            return k0Var.b();
        }
        return (int) ((((float) (j.d(view2) - j.g(view))) / ((float) (Math.abs(Y.G(view) - Y.G(view2)) + 1))) * ((float) k0Var.b()));
    }

    public abstract boolean a(Object obj, Object obj2);

    public abstract boolean b(Object obj, Object obj2);
}
