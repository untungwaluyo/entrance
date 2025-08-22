package I6;

import I4.w;
import M5.b;
import S4.n;
import W6.e;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.measurement.C0540e2;
import d8.l;
import id.masook.masookpersonal.data.remote.responses.AktivitasModel;
import id.masook.masookpersonal.data.remote.responses.DataItemRiwayatPresensiByDate;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.joda.time.DateTime;
import org.joda.time.format.a;
import x5.C1842a;

public final class i extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f2724B0;

    /* renamed from: C0  reason: collision with root package name */
    public String f2725C0 = "";

    /* renamed from: D0  reason: collision with root package name */
    public w f2726D0;

    /* renamed from: E0  reason: collision with root package name */
    public C0098b f2727E0;

    public final void B(Bundle bundle) {
        super.B(bundle);
        c0(R.style.RoundedAlertDialog);
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_riwayat_catatan, viewGroup, false);
        int i6 = R.id.btnTambahAktivitas;
        AppCompatButton appCompatButton = (AppCompatButton) C0540e2.n(inflate, R.id.btnTambahAktivitas);
        if (appCompatButton != null) {
            i6 = R.id.clBodyContainer;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.clBodyContainer)) != null) {
                i6 = R.id.clContainerHeaderAktivitas;
                if (((ConstraintLayout) C0540e2.n(inflate, R.id.clContainerHeaderAktivitas)) != null) {
                    i6 = R.id.imgClose;
                    ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.imgClose);
                    if (imageView != null) {
                        i6 = R.id.imgHeader;
                        if (((ImageView) C0540e2.n(inflate, R.id.imgHeader)) != null) {
                            i6 = R.id.rvBodyAktivitas;
                            RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvBodyAktivitas);
                            if (recyclerView != null) {
                                i6 = R.id.tvDateCatatan;
                                TextView textView = (TextView) C0540e2.n(inflate, R.id.tvDateCatatan);
                                if (textView != null) {
                                    i6 = R.id.tvtitleAktivitas;
                                    if (((TextView) C0540e2.n(inflate, R.id.tvtitleAktivitas)) != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                        this.f2726D0 = new w(constraintLayout, appCompatButton, imageView, recyclerView, textView, 20);
                                        k.e(constraintLayout, "getRoot(...)");
                                        return constraintLayout;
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
        this.f2726D0 = null;
    }

    public final void M(View view, Bundle bundle) {
        k.f(view, "view");
        try {
            if (C1393f.v(P())) {
                b bVar = this.f2724B0;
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
        DataItemRiwayatPresensiByDate dataItemRiwayatPresensiByDate;
        this.f2725C0 = String.valueOf(Q().getString("tglAktivitas"));
        w wVar = this.f2726D0;
        k.c(wVar);
        R();
        ((RecyclerView) wVar.f2685d).setLayoutManager(new LinearLayoutManager(1));
        w wVar2 = this.f2726D0;
        k.c(wVar2);
        C0098b bVar = this.f2727E0;
        ArrayList<AktivitasModel> arrayList = null;
        if (bVar != null) {
            ((RecyclerView) wVar2.f2685d).setAdapter(bVar);
            C0098b bVar2 = this.f2727E0;
            if (bVar2 != null) {
                b bVar3 = this.f2724B0;
                if (bVar3 != null) {
                    String string = bVar3.f4130c.getString("AktivitasPresnsi", (String) null);
                    if (string == null || l.N(string)) {
                        dataItemRiwayatPresensiByDate = null;
                    } else {
                        dataItemRiwayatPresensiByDate = (DataItemRiwayatPresensiByDate) new n().b(DataItemRiwayatPresensiByDate.class, string);
                    }
                    if (dataItemRiwayatPresensiByDate != null) {
                        arrayList = dataItemRiwayatPresensiByDate.getAktivitas();
                    }
                    bVar2.k(arrayList);
                    if (!k.a(this.f2725C0, a.a("yyyy-MM-dd").c(new DateTime()))) {
                        w wVar3 = this.f2726D0;
                        k.c(wVar3);
                        ((AppCompatButton) wVar3.f2683b).setVisibility(8);
                    }
                    String f9 = e.f(this.f2725C0, "yyyy-MM-dd");
                    w wVar4 = this.f2726D0;
                    k.c(wVar4);
                    ((TextView) wVar4.f2686e).setText(f9);
                    w wVar5 = this.f2726D0;
                    k.c(wVar5);
                    ((AppCompatButton) wVar5.f2683b).setOnClickListener(new h(this, 0));
                    w wVar6 = this.f2726D0;
                    k.c(wVar6);
                    ((ImageView) wVar6.f2684c).setOnClickListener(new h(this, 1));
                    return;
                }
                k.m("sessionManager");
                throw null;
            }
            k.m("adapter");
            throw null;
        }
        k.m("adapter");
        throw null;
    }
}
