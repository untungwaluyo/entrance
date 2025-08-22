package R6;

import B6.a;
import M5.b;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import g6.J;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

public final class j extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f5086B0;

    /* renamed from: C0  reason: collision with root package name */
    public J f5087C0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_tidak_dilokasi, viewGroup, false);
        int i6 = R.id.btnOke;
        Button button = (Button) C0540e2.n(inflate, R.id.btnOke);
        if (button != null) {
            i6 = R.id.coverLayout;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.coverLayout)) != null) {
                i6 = R.id.desc;
                if (((TextView) C0540e2.n(inflate, R.id.desc)) != null) {
                    i6 = R.id.ivCover;
                    if (((ImageView) C0540e2.n(inflate, R.id.ivCover)) != null) {
                        i6 = R.id.maaf;
                        if (((TextView) C0540e2.n(inflate, R.id.maaf)) != null) {
                            i6 = R.id.thx;
                            if (((TextView) C0540e2.n(inflate, R.id.thx)) != null) {
                                i6 = R.id.title;
                                if (((TextView) C0540e2.n(inflate, R.id.title)) != null) {
                                    this.f5087C0 = new J((ConstraintLayout) inflate, button);
                                    try {
                                        if (C1393f.v(P())) {
                                            b bVar = this.f5086B0;
                                            if (bVar != null) {
                                                bVar.t(C1393f.m(P()));
                                                Dialog dialog = this.v0;
                                                if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                                                    window.requestFeature(1);
                                                }
                                                Dialog dialog2 = this.v0;
                                                if (dialog2 != null) {
                                                    dialog2.setCanceledOnTouchOutside(true);
                                                }
                                                J j = this.f5087C0;
                                                k.c(j);
                                                j.f16431b.setOnClickListener(new a(this, 15));
                                            } else {
                                                k.m("sessionManager");
                                                throw null;
                                            }
                                        }
                                    } catch (Exception e9) {
                                        e9.printStackTrace();
                                    }
                                    J j5 = this.f5087C0;
                                    k.c(j5);
                                    ConstraintLayout constraintLayout = j5.f16430a;
                                    k.e(constraintLayout, "getRoot(...)");
                                    return constraintLayout;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public final void E() {
        super.E();
        this.f5087C0 = null;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                b bVar = this.f5086B0;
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
