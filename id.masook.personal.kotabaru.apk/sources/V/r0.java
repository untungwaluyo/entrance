package V;

import android.view.Window;

public class r0 extends q0 {
    public final void C(boolean z9) {
        if (z9) {
            Window window = this.f5878a;
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            F(8192);
            return;
        }
        G(8192);
    }

    public final boolean m() {
        if ((this.f5878a.getDecorView().getSystemUiVisibility() & 8192) != 0) {
            return true;
        }
        return false;
    }
}
