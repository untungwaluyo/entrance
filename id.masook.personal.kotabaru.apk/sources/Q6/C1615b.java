package q6;

import M5.b;
import N5.d;
import S4.n;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import d0.C0829c;
import g6.e0;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.joda.time.LocalDate;
import org.joda.time.format.a;
import x5.C1842a;

/* renamed from: q6.b  reason: case insensitive filesystem */
public final class C1615b extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f22367B0;

    /* renamed from: C0  reason: collision with root package name */
    public e0 f22368C0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        int i6 = e0.x;
        e0 e0Var = (e0) C0829c.b(layoutInflater, R.layout.fragment_notifikasi_enroll_2d, viewGroup, false);
        Dialog dialog = this.v0;
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.requestFeature(1);
        }
        Dialog dialog2 = this.v0;
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        this.f22368C0 = e0Var;
        k.c(e0Var);
        View view = e0Var.f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void E() {
        super.E();
        this.f22368C0 = null;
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
                b bVar = this.f22367B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    g0();
                    return;
                }
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void g0() {
        e0 e0Var = this.f22368C0;
        k.c(e0Var);
        e0Var.f16585w.setOnClickListener(new C1614a(this, 0));
        e0 e0Var2 = this.f22368C0;
        k.c(e0Var2);
        e0Var2.f16583u.setOnClickListener(new C1614a(this, 1));
        e0 e0Var3 = this.f22368C0;
        k.c(e0Var3);
        e0Var3.f16582t.setOnClickListener(new C1614a(this, 2));
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        b bVar = this.f22367B0;
        if (bVar != null) {
            String f9 = new n().f(new d(a.a("yyyy-MM-dd").d(new LocalDate()), true));
            SharedPreferences.Editor edit = bVar.f4130c.edit();
            edit.putString("popupNotifikasiEnroll2D", f9);
            edit.apply();
            super.onDismiss(dialogInterface);
            return;
        }
        k.m("sessionManager");
        throw null;
    }
}
