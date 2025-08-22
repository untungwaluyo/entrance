package l6;

import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import s0.C1705m;

public final class j extends C1705m {

    /* renamed from: A0  reason: collision with root package name */
    public final boolean f20470A0 = true;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_mocking_gps, viewGroup, false);
        try {
            if (!C1393f.v(P())) {
                return inflate;
            }
            k.m("sessionManager");
            throw null;
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void I() {
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        try {
            if (this.f20470A0) {
                P().finish();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }
}
