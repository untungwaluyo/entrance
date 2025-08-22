package S6;

import W6.e;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.masookpersonal.data.remote.models.PresensiDitolak;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import l1.C1393f;
import org.joda.time.DateTime;
import s0.C1705m;

public final class a extends C1705m {

    /* renamed from: A0  reason: collision with root package name */
    public D8.a f5355A0;

    /* renamed from: B0  reason: collision with root package name */
    public PresensiDitolak f5356B0;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_dialog_detail_presensi_ditolak, viewGroup, false);
        int i6 = R.id.alasan_presensi_ditolak;
        TextView textView = (TextView) C0540e2.n(inflate, R.id.alasan_presensi_ditolak);
        if (textView != null) {
            i6 = R.id.coverLayout;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.coverLayout)) != null) {
                i6 = R.id.ivCover;
                if (((ImageView) C0540e2.n(inflate, R.id.ivCover)) != null) {
                    i6 = R.id.jam_presensi_ditolak;
                    TextView textView2 = (TextView) C0540e2.n(inflate, R.id.jam_presensi_ditolak);
                    if (textView2 != null) {
                        i6 = R.id.lokasi_ditolak;
                        TextView textView3 = (TextView) C0540e2.n(inflate, R.id.lokasi_ditolak);
                        if (textView3 != null) {
                            i6 = R.id.oke;
                            Button button = (Button) C0540e2.n(inflate, R.id.oke);
                            if (button != null) {
                                i6 = R.id.presensiDitolakTitle;
                                if (((TextView) C0540e2.n(inflate, R.id.presensiDitolakTitle)) != null) {
                                    i6 = R.id.tgl_presensi_ditolak;
                                    TextView textView4 = (TextView) C0540e2.n(inflate, R.id.tgl_presensi_ditolak);
                                    if (textView4 != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) inflate;
                                        this.f5355A0 = new D8.a(constraintLayout, textView, textView2, textView3, button, textView4, 6);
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
        this.f5355A0 = null;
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

    public final void M(View view, Bundle bundle) {
        PresensiDitolak presensiDitolak;
        String str;
        String str2;
        k.f(view, "view");
        Bundle bundle2 = this.f23095g;
        if (bundle2 != null) {
            presensiDitolak = (PresensiDitolak) bundle2.getParcelable("presensiDitolak");
        } else {
            presensiDitolak = null;
        }
        k.c(presensiDitolak);
        this.f5356B0 = presensiDitolak;
        D8.a aVar = this.f5355A0;
        k.c(aVar);
        PresensiDitolak presensiDitolak2 = this.f5356B0;
        if (presensiDitolak2 != null) {
            String alamat = presensiDitolak2.getAlamat();
            if (alamat == null) {
                PresensiDitolak presensiDitolak3 = this.f5356B0;
                if (presensiDitolak3 != null) {
                    String latitude = presensiDitolak3.getLatitude();
                    PresensiDitolak presensiDitolak4 = this.f5356B0;
                    if (presensiDitolak4 != null) {
                        alamat = j.g(latitude, ", ", presensiDitolak4.getLongitude());
                    } else {
                        k.m("presensiDitolak");
                        throw null;
                    }
                } else {
                    k.m("presensiDitolak");
                    throw null;
                }
            }
            ((TextView) aVar.f673e).setText(alamat);
            D8.a aVar2 = this.f5355A0;
            k.c(aVar2);
            PresensiDitolak presensiDitolak5 = this.f5356B0;
            if (presensiDitolak5 != null) {
                String waktuScan = presensiDitolak5.getWaktuScan();
                if (waktuScan != null) {
                    str = e.f(waktuScan, "yyyy-MM-dd HH:mm:ss");
                } else {
                    str = null;
                }
                ((TextView) aVar2.f670b).setText(str);
                D8.a aVar3 = this.f5355A0;
                k.c(aVar3);
                PresensiDitolak presensiDitolak6 = this.f5356B0;
                if (presensiDitolak6 != null) {
                    String waktuScan2 = presensiDitolak6.getWaktuScan();
                    if (waktuScan2 != null) {
                        try {
                            String g5 = DateTime.m(waktuScan2, org.joda.time.format.a.a("yyyy-MM-dd HH:mm:ss")).g("yyyy-MM-dd HH:mm:ss");
                            k.c(g5);
                            str2 = g5.substring(11, 16);
                            k.e(str2, "substring(...)");
                        } catch (Exception e9) {
                            e9.printStackTrace();
                            str2 = "";
                        }
                    } else {
                        str2 = null;
                    }
                    ((TextView) aVar3.f672d).setText(str2);
                    D8.a aVar4 = this.f5355A0;
                    k.c(aVar4);
                    PresensiDitolak presensiDitolak7 = this.f5356B0;
                    if (presensiDitolak7 != null) {
                        String keterangan = presensiDitolak7.getKeterangan();
                        if (keterangan == null) {
                            keterangan = "-";
                        }
                        ((TextView) aVar4.f671c).setText(keterangan);
                        D8.a aVar5 = this.f5355A0;
                        k.c(aVar5);
                        ((Button) aVar5.f674f).setOnClickListener(new B6.a(this, 16));
                        return;
                    }
                    k.m("presensiDitolak");
                    throw null;
                }
                k.m("presensiDitolak");
                throw null;
            }
            k.m("presensiDitolak");
            throw null;
        }
        k.m("presensiDitolak");
        throw null;
    }
}
