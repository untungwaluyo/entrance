package androidx.core.view;

import V.q0;
import android.os.Build;
import android.view.View;
import android.view.Window;
import d4.C0846b;
import k4.u0;

public final class WindowInsetsControllerCompat {

    /* renamed from: a  reason: collision with root package name */
    public final u0 f7257a;

    public WindowInsetsControllerCompat(Window window, View view) {
        C0846b bVar = new C0846b(view);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 35) {
            this.f7257a = new V.u0(window, bVar);
        } else if (i6 >= 30) {
            this.f7257a = new V.u0(window, bVar);
        } else if (i6 >= 26) {
            this.f7257a = new q0(window, bVar);
        } else if (i6 >= 23) {
            this.f7257a = new q0(window, bVar);
        } else {
            this.f7257a = new q0(window, bVar);
        }
    }

    public boolean a() {
        return this.f7257a.m();
    }

    public void b(boolean z9) {
        this.f7257a.B(z9);
    }

    public void c(boolean z9) {
        this.f7257a.C(z9);
    }
}
