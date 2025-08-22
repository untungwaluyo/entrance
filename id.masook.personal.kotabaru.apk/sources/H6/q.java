package H6;

import B6.a;
import M5.b;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import d0.C0829c;
import g6.i0;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

public final class q extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f2042B0;

    /* renamed from: C0  reason: collision with root package name */
    public i0 f2043C0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        int i6 = i0.f16604v;
        i0 i0Var = (i0) C0829c.b(layoutInflater, R.layout.fragment_success_enroll_2d, viewGroup, false);
        Dialog dialog = this.v0;
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.requestFeature(1);
        }
        Dialog dialog2 = this.v0;
        if (dialog2 != null) {
            dialog2.setCancelable(false);
        }
        this.f2043C0 = i0Var;
        k.c(i0Var);
        View view = i0Var.f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void E() {
        super.E();
        this.f2043C0 = null;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        Dialog dialog = this.v0;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -2);
        }
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                b bVar = this.f2042B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    i0 i0Var = this.f2043C0;
                    k.c(i0Var);
                    i0Var.f16605t.setOnClickListener(new a(this, 4));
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
