package X0;

import android.view.View;
import z4.d;

public class B extends d {

    /* renamed from: r  reason: collision with root package name */
    public static boolean f6277r = true;

    public void j(View view, int i6, int i9, int i10, int i11) {
        if (f6277r) {
            try {
                A.a(view, i6, i9, i10, i11);
            } catch (NoSuchMethodError unused) {
                f6277r = false;
            }
        }
    }
}
