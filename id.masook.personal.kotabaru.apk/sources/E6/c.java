package E6;

import M5.b;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import d0.C0829c;
import g6.M;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

public final class c extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f1031B0;

    /* renamed from: C0  reason: collision with root package name */
    public M f1032C0;

    /* renamed from: D0  reason: collision with root package name */
    public String f1033D0;

    public final void B(Bundle bundle) {
        super.B(bundle);
        c0(R.style.RoundedAlertDialog);
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        int i6 = M.f16440B;
        this.f1032C0 = (M) C0829c.b(layoutInflater, R.layout.fragment_dialog_filter_status_cuti, viewGroup, false);
        try {
            if (C1393f.v(P())) {
                g0().t(C1393f.m(P()));
                Dialog dialog = this.v0;
                if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                    window.requestFeature(1);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        M m4 = this.f1032C0;
        k.c(m4);
        View view = m4.f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void E() {
        super.E();
        this.f1032C0 = null;
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                g0().t(C1393f.m(P()));
                h0();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final b g0() {
        b bVar = this.f1031B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void h0() {
        String str = (String) g0().f().get("k_status[0]");
        if (str != null) {
            switch (str.hashCode()) {
                case 52:
                    if (str.equals("4")) {
                        M m4 = this.f1032C0;
                        k.c(m4);
                        m4.f16444v.setChecked(true);
                        break;
                    }
                    break;
                case 53:
                    if (str.equals("5")) {
                        M m9 = this.f1032C0;
                        k.c(m9);
                        m9.x.setChecked(true);
                        break;
                    }
                    break;
                case 54:
                    if (str.equals("6")) {
                        M m10 = this.f1032C0;
                        k.c(m10);
                        m10.f16446y.setChecked(true);
                        break;
                    }
                    break;
                case 56:
                    if (str.equals("8")) {
                        M m11 = this.f1032C0;
                        k.c(m11);
                        m11.f16445w.setChecked(true);
                        break;
                    }
                    break;
            }
        }
        M m12 = this.f1032C0;
        k.c(m12);
        m12.f16447z.setOnCheckedChangeListener(new a(this));
        M m13 = this.f1032C0;
        k.c(m13);
        m13.f16441A.setOnClickListener(new b(this, 0));
        M m14 = this.f1032C0;
        k.c(m14);
        m14.f16442t.setOnClickListener(new b(this, 1));
        M m15 = this.f1032C0;
        k.c(m15);
        m15.f16443u.setOnClickListener(new b(this, 2));
    }
}
