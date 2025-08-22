package n6;

import H7.g;
import V3.b;
import android.app.Dialog;
import android.content.Intent;
import android.view.View;
import id.masook.masookpersonal.ui.MainActivity;

/* renamed from: n6.B  reason: case insensitive filesystem */
public final /* synthetic */ class C1446B implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20842a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1447C f20843b;

    public /* synthetic */ C1446B(C1447C c9, int i6) {
        this.f20842a = i6;
        this.f20843b = c9;
    }

    public final void onClick(View view) {
        C1447C c9 = this.f20843b;
        switch (this.f20842a) {
            case 0:
                Intent f9 = b.f(c9.P(), MainActivity.class, new g[]{new g("openPage", "historyPage")});
                f9.addFlags(32768);
                f9.addFlags(268435456);
                c9.Y(f9);
                return;
            case 1:
                Dialog dialog = c9.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            default:
                Dialog dialog2 = c9.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
        }
    }
}
