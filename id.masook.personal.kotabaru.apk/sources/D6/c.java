package D6;

import A6.d;
import A6.f;
import A6.i;
import H7.j;
import M5.b;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import androidx.recyclerview.widget.LinearLayoutManager;
import d0.C0829c;
import f8.C0965v;
import f8.C0966w;
import g6.K;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.cuti.DataKategori;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import l1.C1393f;
import v6.h;
import v6.o;
import x5.C1842a;

public final class c extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f650B0;

    /* renamed from: C0  reason: collision with root package name */
    public K f651C0;

    /* renamed from: D0  reason: collision with root package name */
    public Z f652D0;

    /* renamed from: E0  reason: collision with root package name */
    public final j f653E0 = new j(new f(this, 2));

    /* renamed from: F0  reason: collision with root package name */
    public d f654F0;

    /* renamed from: G0  reason: collision with root package name */
    public final ArrayList f655G0 = new ArrayList();

    public final void B(Bundle bundle) {
        super.B(bundle);
        c0(R.style.RoundedAlertDialog);
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        int i6 = K.f16432z;
        this.f651C0 = (K) C0829c.b(layoutInflater, R.layout.fragment_dialog_filter_jenis_cuti, viewGroup, false);
        try {
            if (C1393f.v(P())) {
                h0().t(C1393f.m(P()));
                Dialog dialog = this.v0;
                if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                    window.requestFeature(1);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        K k2 = this.f651C0;
        k.c(k2);
        View view = k2.f15545i;
        k.e(view, "getRoot(...)");
        return view;
    }

    public final void E() {
        super.E();
        g0().j.j(s());
        g0().f23769i.j(s());
        g0().f23770k.j(s());
        this.f651C0 = null;
    }

    public final void K() {
        super.K();
        L8.d.b().i(this);
    }

    public final void L() {
        super.L();
        L8.d.b().k(this);
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                h0().t(C1393f.m(P()));
                i0();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final o g0() {
        return (o) this.f653E0.getValue();
    }

    public final b h0() {
        b bVar = this.f650B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void i0() {
        String str;
        K k2 = this.f651C0;
        k.c(k2);
        R();
        k2.f16436w.setLayoutManager(new LinearLayoutManager(1));
        K k5 = this.f651C0;
        k.c(k5);
        d dVar = this.f654F0;
        if (dVar != null) {
            k5.f16436w.setAdapter(dVar);
            g0().j.d(s(), new i(new b(this, 0), 2));
            g0().f23769i.d(s(), new i(new b(this, 1), 2));
            g0().f23770k.d(s(), new i(new b(this, 2), 2));
            K k9 = this.f651C0;
            k.c(k9);
            k9.f16437y.setOnClickListener(new a(this, 0));
            K k10 = this.f651C0;
            k.c(k10);
            k10.f16433t.setOnClickListener(new a(this, 1));
            K k11 = this.f651C0;
            k.c(k11);
            k11.f16434u.setOnClickListener(new a(this, 2));
            o g0 = g0();
            Organisasi h5 = h0().h();
            if (h5 != null) {
                str = h5.getOrganisasiKode();
            } else {
                str = null;
            }
            String valueOf = String.valueOf(str);
            g0.getClass();
            C0966w.q(Q.g(g0), (L7.i) null, (C0965v) null, new h(g0, valueOf, (L7.d) null), 3);
            return;
        }
        k.m("filterJenisCutiAdapter");
        throw null;
    }

    @L8.j
    public final void onPilihFilterJenisCutiEventHandler(f fVar) {
        k.f(fVar, "event");
        ArrayList arrayList = this.f655G0;
        DataKategori dataKategori = fVar.f659a;
        if (fVar.f660b) {
            arrayList.add(dataKategori);
        } else {
            arrayList.remove(dataKategori);
        }
    }
}
