package t6;

import B6.a;
import M5.b;
import W6.e;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

/* renamed from: t6.b  reason: case insensitive filesystem */
public final class C1742b extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f23352B0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        String tgl_berlaku_akhir;
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_perpanjangan_langganan_notification, viewGroup, false);
        Dialog dialog = this.v0;
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.requestFeature(1);
        }
        Dialog dialog2 = this.v0;
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        b bVar = this.f23352B0;
        String str = null;
        if (bVar != null) {
            Organisasi h5 = bVar.h();
            if (!(h5 == null || (tgl_berlaku_akhir = h5.getTgl_berlaku_akhir()) == null)) {
                str = e.f(tgl_berlaku_akhir, "yyyy-MM-dd HH:mm:ss");
            }
            ((TextView) inflate.findViewById(R.id.notifPerpanjanganLanggananTgl)).setText(str);
            ((ImageView) inflate.findViewById(R.id.closeBtnNotifPerpanjangan)).setOnClickListener(new a(this, 26));
            return inflate;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                b bVar = this.f23352B0;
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
