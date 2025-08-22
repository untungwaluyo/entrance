package u6;

import B6.a;
import L8.d;
import M5.b;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import d0.C0829c;
import d8.l;
import g6.g0;
import id.masook.masookpersonal.data.remote.models.TipePresensi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

/* renamed from: u6.c  reason: case insensitive filesystem */
public final class C1777c extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f23489B0;

    /* renamed from: C0  reason: collision with root package name */
    public g0 f23490C0;

    /* renamed from: D0  reason: collision with root package name */
    public C1776b f23491D0;

    /* renamed from: E0  reason: collision with root package name */
    public String f23492E0 = "metodePresensiBiometrik";

    /* renamed from: F0  reason: collision with root package name */
    public String f23493F0 = "0.0";

    /* renamed from: G0  reason: collision with root package name */
    public String f23494G0 = "0.0";

    public final void B(Bundle bundle) {
        super.B(bundle);
        c0(R.style.RoundedAlertDialog);
        Bundle bundle2 = this.f23095g;
        if (bundle2 != null) {
            this.f23492E0 = String.valueOf(bundle2.getString("pilihTipePresensiRef"));
            this.f23493F0 = String.valueOf(bundle2.getString("latitude"));
            this.f23494G0 = String.valueOf(bundle2.getString("longitude"));
        }
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        int i6 = g0.f16590y;
        g0 g0Var = (g0) C0829c.b(layoutInflater, R.layout.fragment_pilihan_tipe_presensi, viewGroup, false);
        k.e(g0Var, "inflate(...)");
        Dialog dialog = this.v0;
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.requestFeature(1);
        }
        Dialog dialog2 = this.v0;
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        this.f23490C0 = g0Var;
        View view = g0().f15545i;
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

    public final void K() {
        super.K();
        d.b().i(this);
    }

    public final void L() {
        d.b().k(this);
        super.L();
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                b bVar = this.f23489B0;
                if (bVar != null) {
                    bVar.t(C1393f.m(P()));
                    h0();
                    return;
                }
                k.m("sessionManager");
                throw null;
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final g0 g0() {
        g0 g0Var = this.f23490C0;
        if (g0Var != null) {
            return g0Var;
        }
        k.m("binding");
        throw null;
    }

    public final void h0() {
        int i6;
        String str;
        List<TipePresensi> tipePresensi;
        String str2;
        g0 g0 = g0();
        int i9 = 8;
        if (l.D("kotabaruProduction", "simpatika", true)) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        g0.f16593v.setVisibility(i6);
        g0 g02 = g0();
        b bVar = this.f23489B0;
        ArrayList arrayList = null;
        if (bVar != null) {
            User i10 = bVar.i();
            if (i10 != null && !i10.getPresensiBiometrik()) {
                i9 = 0;
            }
            g02.f16591t.setVisibility(i9);
            String str3 = this.f23493F0;
            if ((str3 == null || l.N(str3) || k.a(this.f23493F0, "0.0")) && ((str2 = this.f23494G0) == null || l.N(str2) || k.a(this.f23494G0, "0.0"))) {
                str = "Lokasi Presensi Anda Tidak Ditemukan";
            } else {
                str = j.g(this.f23493F0, ", ", this.f23494G0);
            }
            g0().x.setText(str);
            g0 g03 = g0();
            R();
            g03.f16594w.setLayoutManager(new LinearLayoutManager(1));
            g0 g04 = g0();
            C1776b bVar2 = this.f23491D0;
            if (bVar2 != null) {
                g04.f16594w.setAdapter(bVar2);
                C1776b bVar3 = this.f23491D0;
                if (bVar3 != null) {
                    b bVar4 = this.f23489B0;
                    if (bVar4 != null) {
                        User i11 = bVar4.i();
                        if (!(i11 == null || (tipePresensi = i11.getTipePresensi()) == null)) {
                            arrayList = new ArrayList();
                            for (T next : tipePresensi) {
                                if (((TipePresensi) next).isVisible()) {
                                    arrayList.add(next);
                                }
                            }
                        }
                        bVar3.k(arrayList);
                        g0 g05 = g0();
                        g05.f16592u.setOnClickListener(new a(this, 27));
                        return;
                    }
                    k.m("sessionManager");
                    throw null;
                }
                k.m("pilihanTipePresensiAdapter");
                throw null;
            }
            k.m("pilihanTipePresensiAdapter");
            throw null;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        P().getWindow().clearFlags(16);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [n6.z, java.lang.Object] */
    @L8.j
    public final void onTipePresensiTerpilihEventHandler(C1778d dVar) {
        k.f(dVar, "event");
        d b9 = d.b();
        String str = this.f23492E0;
        TipePresensi tipePresensi = dVar.f23495a;
        k.f(tipePresensi, "tipePresensi");
        k.f(str, "tipePresensiRef");
        ? obj = new Object();
        obj.f20957a = tipePresensi;
        obj.f20958b = str;
        b9.e(obj);
        Dialog dialog = this.v0;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
