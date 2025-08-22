package V;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import d4.C0846b;

public class u0 extends k4.u0 {

    /* renamed from: a  reason: collision with root package name */
    public final WindowInsetsController f5881a;

    /* renamed from: b  reason: collision with root package name */
    public final Window f5882b;

    public u0(Window window, C0846b bVar) {
        this.f5881a = window.getInsetsController();
        this.f5882b = window;
    }

    public final void B(boolean z9) {
        Window window = this.f5882b;
        if (z9) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f5881a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & -17);
        }
        this.f5881a.setSystemBarsAppearance(0, 16);
    }

    public final void C(boolean z9) {
        Window window = this.f5882b;
        if (z9) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f5881a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & -8193);
        }
        this.f5881a.setSystemBarsAppearance(0, 8);
    }

    public boolean m() {
        this.f5881a.setSystemBarsAppearance(0, 0);
        if ((this.f5881a.getSystemBarsAppearance() & 8) != 0) {
            return true;
        }
        return false;
    }
}
