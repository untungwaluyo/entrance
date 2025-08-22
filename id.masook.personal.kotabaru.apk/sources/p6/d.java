package P6;

import B6.a;
import M5.b;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

public final class d extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f4603B0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_gagal3x_scan, viewGroup, false);
        try {
            if (C1393f.v(P())) {
                b bVar = this.f4603B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    Dialog dialog = this.v0;
                    if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                        window.requestFeature(1);
                    }
                    ((Button) inflate.findViewById(R.id.closeBtnGagalScan)).setOnClickListener(new a(this, 13));
                } else {
                    k.m("sessionManager");
                    throw null;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        return inflate;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                b bVar = this.f4603B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    Dialog dialog = this.v0;
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setLayout(-1, -2);
                        return;
                    }
                    return;
                }
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
