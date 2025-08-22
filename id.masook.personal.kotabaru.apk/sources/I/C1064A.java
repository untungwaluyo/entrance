package i;

import android.app.Dialog;
import s0.C1705m;

/* renamed from: i.A  reason: case insensitive filesystem */
public class C1064A extends C1705m {
    public Dialog b0() {
        return new C1099z(n(), this.f23048p0);
    }

    public final void d0(Dialog dialog, int i6) {
        if (dialog instanceof C1099z) {
            C1099z zVar = (C1099z) dialog;
            if (!(i6 == 1 || i6 == 2)) {
                if (i6 == 3) {
                    dialog.getWindow().addFlags(24);
                } else {
                    return;
                }
            }
            zVar.e().f(1);
            return;
        }
        super.d0(dialog, i6);
    }
}
