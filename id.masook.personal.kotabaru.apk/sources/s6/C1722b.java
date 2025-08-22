package s6;

import A1.c;
import I2.C0075g;
import M5.b;
import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

/* renamed from: s6.b  reason: case insensitive filesystem */
public final class C1722b extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f23221B0;

    /* renamed from: C0  reason: collision with root package name */
    public C0075g f23222C0;

    /* renamed from: D0  reason: collision with root package name */
    public Boolean f23223D0;

    /* renamed from: E0  reason: collision with root package name */
    public Integer f23224E0;

    /* renamed from: F0  reason: collision with root package name */
    public Integer f23225F0;

    /* renamed from: G0  reason: collision with root package name */
    public String f23226G0 = "Perhatian!";

    /* renamed from: H0  reason: collision with root package name */
    public String f23227H0 = "";

    /* renamed from: I0  reason: collision with root package name */
    public String f23228I0 = "";

    public final void B(Bundle bundle) {
        super.B(bundle);
        Bundle bundle2 = this.f23095g;
        if (bundle2 != null) {
            this.f23223D0 = Boolean.valueOf(bundle2.getBoolean("lastMonthPeriode"));
            this.f23224E0 = Integer.valueOf(bundle2.getInt("batasTanggal"));
            this.f23225F0 = Integer.valueOf(bundle2.getInt("jumlahAbsen"));
        }
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_notifikasi_info_pegawai, viewGroup, false);
        int i6 = R.id.btnLihatDetailNotifikasiPegawai;
        AppCompatButton appCompatButton = (AppCompatButton) C0540e2.n(inflate, R.id.btnLihatDetailNotifikasiPegawai);
        if (appCompatButton != null) {
            i6 = R.id.btnTutupNotifikasiPegawai;
            AppCompatButton appCompatButton2 = (AppCompatButton) C0540e2.n(inflate, R.id.btnTutupNotifikasiPegawai);
            if (appCompatButton2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                i6 = R.id.ivCloseNotifikasiInfoPegawai;
                AppCompatImageView appCompatImageView = (AppCompatImageView) C0540e2.n(inflate, R.id.ivCloseNotifikasiInfoPegawai);
                if (appCompatImageView != null) {
                    i6 = R.id.ivIllustrasiNotifikasiInfoPegawai;
                    if (((AppCompatImageView) C0540e2.n(inflate, R.id.ivIllustrasiNotifikasiInfoPegawai)) != null) {
                        i6 = R.id.tvDeskripsiNotifikasInfoPegawai;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) C0540e2.n(inflate, R.id.tvDeskripsiNotifikasInfoPegawai);
                        if (appCompatTextView != null) {
                            i6 = R.id.tvTitleNotifikasInfoPegawai;
                            AppCompatTextView appCompatTextView2 = (AppCompatTextView) C0540e2.n(inflate, R.id.tvTitleNotifikasInfoPegawai);
                            if (appCompatTextView2 != null) {
                                this.f23222C0 = new C0075g(constraintLayout, appCompatButton, appCompatButton2, appCompatImageView, appCompatTextView, appCompatTextView2);
                                Dialog dialog = this.v0;
                                if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                                    window.requestFeature(1);
                                }
                                Dialog dialog2 = this.v0;
                                if (dialog2 != null) {
                                    dialog2.setCanceledOnTouchOutside(true);
                                }
                                C0075g gVar = this.f23222C0;
                                k.c(gVar);
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) gVar.f2499a;
                                k.e(constraintLayout2, "getRoot(...)");
                                return constraintLayout2;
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
        this.f23222C0 = null;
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
                b bVar = this.f23221B0;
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
        String str;
        String str2;
        Spanned spanned;
        C0075g gVar = this.f23222C0;
        k.c(gVar);
        ((AppCompatImageView) gVar.f2502d).setOnClickListener(new C1721a(this, 0));
        C0075g gVar2 = this.f23222C0;
        k.c(gVar2);
        ((AppCompatButton) gVar2.f2501c).setOnClickListener(new C1721a(this, 1));
        Boolean bool = this.f23223D0;
        Boolean bool2 = Boolean.TRUE;
        if (k.a(bool, bool2)) {
            str = "Perhatian!";
        } else {
            str = "Informasi";
        }
        this.f23226G0 = str;
        C0075g gVar3 = this.f23222C0;
        k.c(gVar3);
        ((AppCompatTextView) gVar3.f2504f).setText(this.f23226G0);
        if (k.a(this.f23223D0, bool2)) {
            str2 = "Saat ini terdeteksi ada <b>" + this.f23225F0 + " pegawai</b> yang statusnya masih <b>tanpa keterangan</b>, segera hubungi pegawai yang bersangkutan untuk melakukan klaim presensi paling lambat <b>tanggal " + this.f23224E0 + " setiap bulannya</b>.";
        } else {
            str2 = "Terdeteksi bahwa periode sebelumnya, dari periode saat ini berjalan, belum tersedia di instansi Anda. Silakan membuat periode terlebih dahulu<br /><br />terima kasih";
        }
        this.f23227H0 = str2;
        C0075g gVar4 = this.f23222C0;
        k.c(gVar4);
        if (Build.VERSION.SDK_INT >= 24) {
            spanned = Html.fromHtml(this.f23227H0, 63);
        } else {
            spanned = Html.fromHtml(this.f23227H0);
        }
        ((AppCompatTextView) gVar4.f2503e).setText(spanned);
        String str3 = null;
        if (k.a(this.f23223D0, bool2)) {
            C0075g gVar5 = this.f23222C0;
            k.c(gVar5);
            ((AppCompatButton) gVar5.f2500b).setText("Lihat Daftar Pegawai");
            b bVar = this.f23221B0;
            if (bVar != null) {
                Organisasi h5 = bVar.h();
                if (h5 != null) {
                    str3 = h5.getOrganisasiKode();
                }
                this.f23228I0 = c.k("https://sim.masook.id/#/organisasi/", str3, "/laporan/bulanan");
            } else {
                k.m("sessionManager");
                throw null;
            }
        } else {
            C0075g gVar6 = this.f23222C0;
            k.c(gVar6);
            ((AppCompatButton) gVar6.f2500b).setText("Buat Periode");
            b bVar2 = this.f23221B0;
            if (bVar2 != null) {
                Organisasi h9 = bVar2.h();
                if (h9 != null) {
                    str3 = h9.getOrganisasiKode();
                }
                this.f23228I0 = c.k("https://sim.masook.id/#/organisasi/", str3, "/periode");
            } else {
                k.m("sessionManager");
                throw null;
            }
        }
        C0075g gVar7 = this.f23222C0;
        k.c(gVar7);
        ((AppCompatButton) gVar7.f2500b).setOnClickListener(new C1721a(this, 2));
    }
}
