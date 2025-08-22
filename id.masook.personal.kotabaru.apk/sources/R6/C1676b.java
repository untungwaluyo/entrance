package r6;

import M5.b;
import android.app.Dialog;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import d0.C0829c;
import g6.Y;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

/* renamed from: r6.b  reason: case insensitive filesystem */
public final class C1676b extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f22874B0;

    /* renamed from: C0  reason: collision with root package name */
    public Y f22875C0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        int i6 = Y.x;
        Y y8 = (Y) C0829c.b(layoutInflater, R.layout.fragment_info_layanan_gratis, viewGroup, false);
        Dialog dialog = this.v0;
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.requestFeature(1);
        }
        Dialog dialog2 = this.v0;
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        this.f22875C0 = y8;
        k.c(y8);
        View view = y8.f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void E() {
        super.E();
        this.f22875C0 = null;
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
                b bVar = this.f22874B0;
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
        Integer num;
        Integer k_pelanggan;
        b bVar = this.f22874B0;
        if (bVar != null) {
            Organisasi h5 = bVar.h();
            if (h5 != null) {
                num = h5.getK_pelanggan();
            } else {
                num = null;
            }
            if (num != null) {
                b bVar2 = this.f22874B0;
                if (bVar2 != null) {
                    Organisasi h9 = bVar2.h();
                    if (h9 == null || (k_pelanggan = h9.getK_pelanggan()) == null || k_pelanggan.intValue() != 4) {
                        Spanned fromHtml = Html.fromHtml("Anda saat ini menggunakan Masook Simpatika versi <span style='color:#DE2323'>Pengguna Gratis </span>. Fitur yang dapat Anda gunakan: 1) Presensi dengan tombol (bukan <i>face recognation </i>); 2) Riwayat presensi; 3) Presensi tanpa internet");
                        Y y8 = this.f22875C0;
                        k.c(y8);
                        y8.f16510w.setText(fromHtml);
                        Y y9 = this.f22875C0;
                        k.c(y9);
                        y9.f16509v.setOnClickListener(new C1675a(this, 0));
                        Y y10 = this.f22875C0;
                        k.c(y10);
                        y10.f16507t.setOnClickListener(new C1675a(this, 1));
                        return;
                    }
                } else {
                    k.m("sessionManager");
                    throw null;
                }
            }
            Spanned fromHtml2 = Html.fromHtml("Anda saat ini menggunakan Masook Simpatika versi <span style='color:#DE2323'>Instansi Gratis</span>. Fitur yang dapat Anda gunakan: 1) Presensi dengan tombol (bukan <i>face recognation</i>); 2) Riwayat presensi; 3) Presensi tanpa internet ");
            Y y11 = this.f22875C0;
            k.c(y11);
            y11.f16510w.setText(fromHtml2);
            Y y92 = this.f22875C0;
            k.c(y92);
            y92.f16509v.setOnClickListener(new C1675a(this, 0));
            Y y102 = this.f22875C0;
            k.c(y102);
            y102.f16507t.setOnClickListener(new C1675a(this, 1));
            return;
        }
        k.m("sessionManager");
        throw null;
    }
}
