package r6;

import M5.b;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import d0.C0829c;
import g6.C0982a0;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

/* renamed from: r6.d  reason: case insensitive filesystem */
public final class C1678d extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f22878B0;

    /* renamed from: C0  reason: collision with root package name */
    public C0982a0 f22879C0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        int i6 = C0982a0.x;
        C0982a0 a0Var = (C0982a0) C0829c.b(layoutInflater, R.layout.fragment_info_status_lisensi, viewGroup, false);
        k.e(a0Var, "inflate(...)");
        Dialog dialog = this.v0;
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.requestFeature(1);
        }
        Dialog dialog2 = this.v0;
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        this.f22879C0 = a0Var;
        View view = a0Var.f15545i;
        k.e(view, "getRoot(...)");
        return view;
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
                b bVar = this.f22878B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    C0982a0 a0Var = this.f22879C0;
                    if (a0Var != null) {
                        a0Var.f16524v.setOnClickListener(new C1677c(this, 0));
                        C0982a0 a0Var2 = this.f22879C0;
                        if (a0Var2 != null) {
                            a0Var2.f16522t.setOnClickListener(new C1677c(this, 1));
                            return;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                }
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
