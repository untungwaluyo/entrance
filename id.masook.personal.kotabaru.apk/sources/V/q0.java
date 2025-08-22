package V;

import android.view.View;
import android.view.Window;
import d4.C0846b;
import k4.u0;

public class q0 extends u0 {

    /* renamed from: a  reason: collision with root package name */
    public final Window f5878a;

    public q0(Window window, C0846b bVar) {
        this.f5878a = window;
    }

    public final void F(int i6) {
        View decorView = this.f5878a.getDecorView();
        decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
    }

    public final void G(int i6) {
        View decorView = this.f5878a.getDecorView();
        decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
    }
}
