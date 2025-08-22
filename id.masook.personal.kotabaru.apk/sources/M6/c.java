package M6;

import M5.b;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;
import y1.C1867d;

public final class c extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f4136B0;

    /* renamed from: C0  reason: collision with root package name */
    public C1867d f4137C0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        Window window2;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_presensi_non_biometrik_alert_dialog, viewGroup, false);
        int i6 = R.id.tvBody1;
        if (((TextView) C0540e2.n(inflate, R.id.tvBody1)) != null) {
            i6 = R.id.tvBody2;
            if (((TextView) C0540e2.n(inflate, R.id.tvBody2)) != null) {
                i6 = R.id.tvTitle;
                if (((TextView) C0540e2.n(inflate, R.id.tvTitle)) != null) {
                    this.f4137C0 = new C1867d((LinearLayout) inflate, 27);
                    try {
                        if (C1393f.v(P())) {
                            b bVar = this.f4136B0;
                            if (bVar != null) {
                                bVar.t(C1393f.m(P()));
                                Dialog dialog = this.v0;
                                if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
                                    window2.requestFeature(1);
                                }
                                Dialog dialog2 = this.v0;
                                if (dialog2 != null) {
                                    dialog2.setCanceledOnTouchOutside(false);
                                }
                                Dialog dialog3 = this.v0;
                                if (!(dialog3 == null || (window = dialog3.getWindow()) == null)) {
                                    window.setBackgroundDrawable(new ColorDrawable(0));
                                }
                            } else {
                                k.m("sessionManager");
                                throw null;
                            }
                        }
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                    C1867d dVar = this.f4137C0;
                    k.c(dVar);
                    return (LinearLayout) dVar.f24375b;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                b bVar = this.f4136B0;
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
