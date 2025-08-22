package X0;

import android.os.Build;
import android.view.View;

public class D extends B {

    /* renamed from: s  reason: collision with root package name */
    public static boolean f6278s = true;

    public void m(View view, int i6) {
        if (Build.VERSION.SDK_INT == 28) {
            super.m(view, i6);
        } else if (f6278s) {
            try {
                C.a(view, i6);
            } catch (NoSuchMethodError unused) {
                f6278s = false;
            }
        }
    }
}
