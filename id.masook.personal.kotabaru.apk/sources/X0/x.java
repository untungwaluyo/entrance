package X0;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import z4.d;

public abstract class x {

    /* renamed from: a  reason: collision with root package name */
    public static final d f6369a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0245b f6370b = new C0245b(Float.class, "translationAlpha", 5);

    static {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            f6369a = new d(16);
        } else if (i6 >= 23) {
            f6369a = new d(16);
        } else if (i6 >= 22) {
            f6369a = new d(16);
        } else {
            f6369a = new d(16);
        }
        new C0245b(Rect.class, "clipBounds", 6);
    }

    public static void a(View view, int i6, int i9, int i10, int i11) {
        f6369a.j(view, i6, i9, i10, i11);
    }

    public static void b(View view, int i6) {
        f6369a.m(view, i6);
    }
}
