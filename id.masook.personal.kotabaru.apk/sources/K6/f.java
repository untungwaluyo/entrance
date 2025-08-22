package K6;

import H7.j;
import H7.r;
import I2.C0075g;
import I7.o;
import I7.s;
import L7.d;
import L7.i;
import M5.b;
import M5.c;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Q;
import androidx.lifecycle.Z;
import com.google.android.gms.internal.measurement.C0540e2;
import f8.C0965v;
import f8.C0966w;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import l1.C1393f;
import n6.C1465r;
import x5.C1842a;

public final class f extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f3590B0;

    /* renamed from: C0  reason: collision with root package name */
    public c f3591C0;

    /* renamed from: D0  reason: collision with root package name */
    public C0075g f3592D0;

    /* renamed from: E0  reason: collision with root package name */
    public Z f3593E0;

    /* renamed from: F0  reason: collision with root package name */
    public final j f3594F0 = new j(new a(this, 0));

    /* renamed from: G0  reason: collision with root package name */
    public final j f3595G0 = new j(new a(this, 1));

    /* renamed from: H0  reason: collision with root package name */
    public List f3596H0 = s.f2836a;

    /* renamed from: I0  reason: collision with root package name */
    public Organisasi f3597I0;

    public final void B(Bundle bundle) {
        super.B(bundle);
        c0(R.style.RoundedAlertDialog);
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_search_organisasi, viewGroup, false);
        int i6 = R.id.btnPilihOrganisasi;
        AppCompatButton appCompatButton = (AppCompatButton) C0540e2.n(inflate, R.id.btnPilihOrganisasi);
        if (appCompatButton != null) {
            i6 = R.id.clContainer;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clContainer)) != null) {
                i6 = R.id.clPilihOrganisasiTitleContainer;
                if (((ConstraintLayout) C0540e2.n(inflate, R.id.clPilihOrganisasiTitleContainer)) != null) {
                    i6 = R.id.closeBtn;
                    ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.closeBtn);
                    if (imageView != null) {
                        i6 = R.id.spinDaftarOrganisasi;
                        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) C0540e2.n(inflate, R.id.spinDaftarOrganisasi);
                        if (appCompatSpinner != null) {
                            i6 = R.id.tvDaftarOrganisasiDesc;
                            AppCompatTextView appCompatTextView = (AppCompatTextView) C0540e2.n(inflate, R.id.tvDaftarOrganisasiDesc);
                            if (appCompatTextView != null) {
                                i6 = R.id.tvDaftarOrganisasiSpinTitle;
                                AppCompatTextView appCompatTextView2 = (AppCompatTextView) C0540e2.n(inflate, R.id.tvDaftarOrganisasiSpinTitle);
                                if (appCompatTextView2 != null) {
                                    i6 = R.id.tvPilihOrganisasiTitle;
                                    if (((TextView) C0540e2.n(inflate, R.id.tvPilihOrganisasiTitle)) != null) {
                                        this.f3592D0 = new C0075g((ScrollView) inflate, appCompatButton, imageView, appCompatSpinner, appCompatTextView, appCompatTextView2);
                                        try {
                                            if (C1393f.v(P())) {
                                                g0().t(C1393f.m(P()));
                                                Dialog dialog = this.v0;
                                                if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                                                    window.requestFeature(1);
                                                }
                                                Dialog dialog2 = this.v0;
                                                if (dialog2 != null) {
                                                    dialog2.setCanceledOnTouchOutside(false);
                                                }
                                            }
                                        } catch (Exception e9) {
                                            e9.printStackTrace();
                                        }
                                        C0075g gVar = this.f3592D0;
                                        k.c(gVar);
                                        ScrollView scrollView = (ScrollView) gVar.f2499a;
                                        k.e(scrollView, "getRoot(...)");
                                        return scrollView;
                                    }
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
        j jVar = this.f3594F0;
        ((h) jVar.getValue()).f3604d.j(s());
        ((h) jVar.getValue()).f3605e.j(s());
        ((C1465r) this.f3595G0.getValue()).f20928h.j(s());
        this.f3592D0 = null;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                g0().t(C1393f.m(P()));
                Dialog dialog = this.v0;
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setLayout(-1, -2);
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public final void M(View view, Bundle bundle) {
        Integer num;
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                g0().t(C1393f.m(P()));
                String string = Q().getString("intentName");
                k.c(string);
                if (string.equals("homeFragment")) {
                    Organisasi h5 = g0().h();
                    if (h5 != null) {
                        num = h5.getOrganisasiId();
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        C0075g gVar = this.f3592D0;
                        k.c(gVar);
                        ((ImageView) gVar.f2501c).setVisibility(0);
                    }
                }
                h hVar = (h) this.f3594F0.getValue();
                c cVar = this.f3591C0;
                if (cVar != null) {
                    String a3 = cVar.a();
                    k.c(a3);
                    String concat = "Bearer ".concat(a3);
                    hVar.getClass();
                    k.f(concat, "token");
                    try {
                        hVar.f3606f.k(Boolean.TRUE);
                        C0966w.q(Q.g(hVar), (i) null, (C0965v) null, new g(hVar, concat, (d) null), 3);
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                    h0();
                    C0075g gVar2 = this.f3592D0;
                    k.c(gVar2);
                    ((ImageView) gVar2.f2501c).setOnClickListener(new c(this, 0));
                    C0075g gVar3 = this.f3592D0;
                    k.c(gVar3);
                    ((AppCompatButton) gVar3.f2500b).setOnClickListener(new c(this, 1));
                    return;
                }
                k.m("tokenHolder");
                throw null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final b g0() {
        b bVar = this.f3590B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void h0() {
        j jVar = this.f3594F0;
        ((h) jVar.getValue()).f3604d.d(s(), new A6.i(new b(this, 0), 6));
        ((h) jVar.getValue()).f3605e.d(s(), new A6.i(new b(this, 1), 6));
        ((C1465r) this.f3595G0.getValue()).f20928h.d(s(), new A6.i(new b(this, 2), 6));
    }

    public final void i0(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(o.L(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(arrayList.add((Organisasi) it.next())));
            }
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(R(), 17367048, arrayList);
        List list2 = this.f3596H0;
        ArrayList arrayList3 = new ArrayList(o.L(list2));
        int i6 = 0;
        int i9 = 0;
        for (Object next : list2) {
            int i10 = i9 + 1;
            Integer num = null;
            if (i9 >= 0) {
                Integer organisasiId = ((Organisasi) next).getOrganisasiId();
                Organisasi h5 = g0().h();
                if (h5 != null) {
                    num = h5.getOrganisasiId();
                }
                if (k.a(organisasiId, num)) {
                    i6 = i9;
                }
                arrayList3.add(r.f2055a);
                i9 = i10;
            } else {
                V3.b.K();
                throw null;
            }
        }
        arrayAdapter.setDropDownViewResource(R.layout.custom_simple_spinner_dropdown_item);
        C0075g gVar = this.f3592D0;
        k.c(gVar);
        ((AppCompatSpinner) gVar.f2502d).setAdapter((SpinnerAdapter) arrayAdapter);
        C0075g gVar2 = this.f3592D0;
        k.c(gVar2);
        ((AppCompatSpinner) gVar2.f2502d).setSelection(i6);
        C0075g gVar3 = this.f3592D0;
        k.c(gVar3);
        ((AppCompatSpinner) gVar3.f2502d).setOnItemSelectedListener(new e(this, 0));
        C0075g gVar4 = this.f3592D0;
        k.c(gVar4);
        ((AppCompatTextView) gVar4.f2504f).setVisibility(0);
        C0075g gVar5 = this.f3592D0;
        k.c(gVar5);
        ((AppCompatSpinner) gVar5.f2502d).setVisibility(0);
    }
}
