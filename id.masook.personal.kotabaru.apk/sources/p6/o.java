package P6;

import A6.i;
import B6.a;
import H7.j;
import I7.s;
import L5.f;
import L5.g;
import L8.d;
import M5.b;
import M6.h;
import N6.n;
import W6.e;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Z;
import com.google.android.gms.internal.measurement.C0540e2;
import g6.C0997m;
import id.masook.masookpersonal.data.remote.models.KonfigNotifikasi;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import id.masook.personal.kotabaru.R;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import k4.u0;
import kotlin.jvm.internal.k;
import l1.C1393f;
import n6.C1465r;
import p6.C1596h;
import x5.C1842a;

public final class o extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f4635B0;

    /* renamed from: C0  reason: collision with root package name */
    public C0997m f4636C0;

    /* renamed from: D0  reason: collision with root package name */
    public Z f4637D0;

    /* renamed from: E0  reason: collision with root package name */
    public final j f4638E0 = new j(new n(this, 0));

    /* renamed from: F0  reason: collision with root package name */
    public final j f4639F0 = new j(new n(this, 1));

    /* renamed from: G0  reason: collision with root package name */
    public final Handler f4640G0 = new Handler(Looper.getMainLooper());

    /* renamed from: H0  reason: collision with root package name */
    public Timer f4641H0;

    /* renamed from: I0  reason: collision with root package name */
    public int f4642I0 = 5;

    /* renamed from: J0  reason: collision with root package name */
    public boolean f4643J0;

    /* renamed from: K0  reason: collision with root package name */
    public Button f4644K0;

    /* renamed from: L0  reason: collision with root package name */
    public String f4645L0 = "";

    /* renamed from: M0  reason: collision with root package name */
    public f f4646M0;

    /* renamed from: N0  reason: collision with root package name */
    public List f4647N0 = s.f2836a;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        String str;
        String str2;
        String str3;
        String str4;
        Konfigurasi konfigurasi;
        String a3;
        Window window;
        Window window2;
        LayoutInflater layoutInflater2 = layoutInflater;
        j jVar = this.f4639F0;
        k.f(layoutInflater2, "inflater");
        View inflate = layoutInflater2.inflate(R.layout.fragment_success_scan_absen, viewGroup, false);
        int i6 = R.id.attributeLokasi;
        TextView textView = (TextView) C0540e2.n(inflate, R.id.attributeLokasi);
        if (textView != null) {
            i6 = R.id.attributeUserSuccess;
            TextView textView2 = (TextView) C0540e2.n(inflate, R.id.attributeUserSuccess);
            if (textView2 != null) {
                i6 = R.id.attributetitleLokasi;
                TextView textView3 = (TextView) C0540e2.n(inflate, R.id.attributetitleLokasi);
                if (textView3 != null) {
                    i6 = R.id.btn_oke_success_scan;
                    Button button = (Button) C0540e2.n(inflate, R.id.btn_oke_success_scan);
                    if (button != null) {
                        i6 = R.id.desc_success;
                        TextView textView4 = (TextView) C0540e2.n(inflate, R.id.desc_success);
                        if (textView4 != null) {
                            i6 = R.id.hariDanTanggalAbsenSuccess;
                            TextView textView5 = (TextView) C0540e2.n(inflate, R.id.hariDanTanggalAbsenSuccess);
                            if (textView5 != null) {
                                i6 = R.id.imgPresensiSucces;
                                if (((ImageView) C0540e2.n(inflate, R.id.imgPresensiSucces)) != null) {
                                    i6 = R.id.jamAbsenSuccess;
                                    TextView textView6 = (TextView) C0540e2.n(inflate, R.id.jamAbsenSuccess);
                                    if (textView6 != null) {
                                        i6 = R.id.namaUserSuccess;
                                        TextView textView7 = (TextView) C0540e2.n(inflate, R.id.namaUserSuccess);
                                        if (textView7 != null) {
                                            i6 = R.id.presensiUserSuccessAbsen;
                                            ImageView imageView = (ImageView) C0540e2.n(inflate, R.id.presensiUserSuccessAbsen);
                                            if (imageView != null) {
                                                i6 = R.id.statusLabel;
                                                TextView textView8 = (TextView) C0540e2.n(inflate, R.id.statusLabel);
                                                if (textView8 != null) {
                                                    i6 = R.id.statusLabelWrapper;
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) C0540e2.n(inflate, R.id.statusLabelWrapper);
                                                    if (constraintLayout != null) {
                                                        i6 = R.id.titleSuccessScan;
                                                        TextView textView9 = (TextView) C0540e2.n(inflate, R.id.titleSuccessScan);
                                                        if (textView9 != null) {
                                                            i6 = R.id.tvDescSuccesAbsen;
                                                            if (((TextView) C0540e2.n(inflate, R.id.tvDescSuccesAbsen)) != null) {
                                                                i6 = R.id.tvtitleSuccesAbsen;
                                                                if (((TextView) C0540e2.n(inflate, R.id.tvtitleSuccesAbsen)) != null) {
                                                                    this.f4636C0 = new C0997m((ConstraintLayout) inflate, textView, textView2, textView3, button, textView4, textView5, textView6, textView7, imageView, textView8, constraintLayout, textView9);
                                                                    try {
                                                                        if (C1393f.v(P())) {
                                                                            g0().t(C1393f.m(P()));
                                                                            Dialog dialog = this.v0;
                                                                            if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
                                                                                window2.requestFeature(1);
                                                                            }
                                                                            Dialog dialog2 = this.v0;
                                                                            if (dialog2 != null) {
                                                                                dialog2.setCanceledOnTouchOutside(false);
                                                                            }
                                                                            Dialog dialog3 = this.v0;
                                                                            if (!(dialog3 == null || (window = dialog3.getWindow()) == null)) {
                                                                                window.setLayout(-1, -2);
                                                                            }
                                                                            this.f4643J0 = Q().getBoolean("isInternetAvailable");
                                                                            User i9 = g0().i();
                                                                            j jVar2 = this.f4638E0;
                                                                            if (i9 != null) {
                                                                                Integer userId = i9.getUserId();
                                                                                if (userId != null) {
                                                                                    ((C1465r) jVar2.getValue()).f(userId.intValue());
                                                                                }
                                                                            }
                                                                            ((C1465r) jVar2.getValue()).f20934o.d(s(), new i(new m(this, 0), 12));
                                                                            ((C1596h) jVar.getValue()).e();
                                                                            ((C1596h) jVar.getValue()).f22231i.d(s(), new i(new m(this, 1), 12));
                                                                            C0997m mVar = this.f4636C0;
                                                                            k.c(mVar);
                                                                            ImageView imageView2 = (ImageView) mVar.f16647e;
                                                                            C0997m mVar2 = this.f4636C0;
                                                                            k.c(mVar2);
                                                                            TextView textView10 = (TextView) mVar2.f16652k;
                                                                            C0997m mVar3 = this.f4636C0;
                                                                            k.c(mVar3);
                                                                            TextView textView11 = (TextView) mVar3.f16645c;
                                                                            C0997m mVar4 = this.f4636C0;
                                                                            k.c(mVar4);
                                                                            TextView textView12 = mVar4.f16644b;
                                                                            C0997m mVar5 = this.f4636C0;
                                                                            k.c(mVar5);
                                                                            TextView textView13 = (TextView) mVar5.f16646d;
                                                                            C0997m mVar6 = this.f4636C0;
                                                                            k.c(mVar6);
                                                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) mVar6.f16653l;
                                                                            C0997m mVar7 = this.f4636C0;
                                                                            k.c(mVar7);
                                                                            TextView textView14 = (TextView) mVar7.f16643a;
                                                                            C0997m mVar8 = this.f4636C0;
                                                                            k.c(mVar8);
                                                                            TextView textView15 = (TextView) mVar8.f16654m;
                                                                            C0997m mVar9 = this.f4636C0;
                                                                            k.c(mVar9);
                                                                            TextView textView16 = (TextView) mVar9.j;
                                                                            C0997m mVar10 = this.f4636C0;
                                                                            k.c(mVar10);
                                                                            TextView textView17 = (TextView) mVar10.f16649g;
                                                                            C0997m mVar11 = this.f4636C0;
                                                                            k.c(mVar11);
                                                                            this.f4644K0 = (Button) mVar11.f16650h;
                                                                            String string = Q().getString("waktuScan");
                                                                            String str5 = "";
                                                                            if (string == null) {
                                                                                string = str5;
                                                                            }
                                                                            this.f4645L0 = string;
                                                                            N5.b c9 = g0().c();
                                                                            if (c9 != null && c9.c()) {
                                                                                textView13.setVisibility(0);
                                                                                textView12.setVisibility(0);
                                                                                N5.b c10 = g0().c();
                                                                                if (!(c10 == null || (a3 = c10.a()) == null)) {
                                                                                    str5 = a3;
                                                                                }
                                                                                textView12.setText(str5);
                                                                            }
                                                                            e.n(imageView2, g0().j());
                                                                            String string2 = Q().getString("userStatusLabel");
                                                                            if (k.a(string2, r(R.string.berhasil))) {
                                                                                constraintLayout2.setBackground(K.e.e(R(), R.drawable.bg_success_rounded_outline));
                                                                            } else if (k.a(string2, r(R.string.datangTepatWaktu))) {
                                                                                constraintLayout2.setBackground(K.e.e(R(), R.drawable.bg_success_rounded_outline));
                                                                            } else if (k.a(string2, r(R.string.datangTerlambat))) {
                                                                                constraintLayout2.setBackground(K.e.e(R(), R.drawable.bg_fail_rounded_outline));
                                                                            } else if (k.a(string2, r(R.string.pulangSebelumWaktunya))) {
                                                                                constraintLayout2.setBackground(K.e.e(R(), R.drawable.bg_warning_rounded_outline));
                                                                            } else if (k.a(string2, r(R.string.pulangTepatWaktu))) {
                                                                                constraintLayout2.setBackground(K.e.e(R(), R.drawable.bg_success_rounded_outline));
                                                                            }
                                                                            String string3 = Q().getString("userStatusLabel");
                                                                            if (k.a(string3, r(R.string.berhasil))) {
                                                                                textView14.setTextColor(K.e.c(R(), R.color.toastSuccessBgColor));
                                                                            } else if (k.a(string3, r(R.string.datangTepatWaktu))) {
                                                                                textView14.setTextColor(K.e.c(R(), R.color.toastSuccessBgColor));
                                                                            } else if (k.a(string3, r(R.string.datangTerlambat))) {
                                                                                textView14.setTextColor(K.e.c(R(), R.color.colorRedWarning));
                                                                            } else if (k.a(string3, r(R.string.pulangSebelumWaktunya))) {
                                                                                textView14.setTextColor(K.e.c(R(), R.color.toastWarningBgColor));
                                                                            } else if (k.a(string3, r(R.string.pulangTepatWaktu))) {
                                                                                textView14.setTextColor(K.e.c(R(), R.color.toastSuccessBgColor));
                                                                            }
                                                                            Bundle bundle = this.f23095g;
                                                                            if (bundle != null) {
                                                                                str = bundle.getString("userName");
                                                                            } else {
                                                                                str = null;
                                                                            }
                                                                            textView10.setText(str);
                                                                            Bundle bundle2 = this.f23095g;
                                                                            if (bundle2 != null) {
                                                                                str2 = bundle2.getString("userAttribute");
                                                                            } else {
                                                                                str2 = null;
                                                                            }
                                                                            textView11.setText(str2);
                                                                            Bundle bundle3 = this.f23095g;
                                                                            if (bundle3 != null) {
                                                                                str3 = bundle3.getString("userStatusLabel");
                                                                            } else {
                                                                                str3 = null;
                                                                            }
                                                                            textView14.setText(str3);
                                                                            Bundle bundle4 = this.f23095g;
                                                                            if (bundle4 != null) {
                                                                                str4 = bundle4.getString("absenDataTitle");
                                                                            } else {
                                                                                str4 = null;
                                                                            }
                                                                            textView15.setText(str4);
                                                                            textView16.setText(e.i(this.f4645L0));
                                                                            textView17.setText(e.f(this.f4645L0, "yyyy-MM-dd HH:mm:ss"));
                                                                            User i10 = g0().i();
                                                                            if (i10 == null || (konfigurasi = i10.getKonfigurasi()) == null || !konfigurasi.isActivity()) {
                                                                                C0997m mVar12 = this.f4636C0;
                                                                                k.c(mVar12);
                                                                                ((TextView) mVar12.f16648f).setText(r(R.string.success_scan_desc_without_activity));
                                                                            } else {
                                                                                C0997m mVar13 = this.f4636C0;
                                                                                k.c(mVar13);
                                                                                ((TextView) mVar13.f16648f).setText(r(R.string.success_scan_desc_with_activity));
                                                                            }
                                                                            Button button2 = this.f4644K0;
                                                                            if (button2 != null) {
                                                                                button2.setText("(" + this.f4642I0 + ") Oke");
                                                                                Button button3 = this.f4644K0;
                                                                                if (button3 != null) {
                                                                                    button3.setOnClickListener(new a(this, 14));
                                                                                    h hVar = new h(this, 2);
                                                                                    Timer timer = new Timer(false);
                                                                                    this.f4641H0 = timer;
                                                                                    timer.schedule(hVar, 1000, 1000);
                                                                                } else {
                                                                                    k.m("btnOke");
                                                                                    throw null;
                                                                                }
                                                                            } else {
                                                                                k.m("btnOke");
                                                                                throw null;
                                                                            }
                                                                        }
                                                                    } catch (Exception e9) {
                                                                        e9.printStackTrace();
                                                                    }
                                                                    C0997m mVar14 = this.f4636C0;
                                                                    k.c(mVar14);
                                                                    ConstraintLayout constraintLayout3 = (ConstraintLayout) mVar14.f16651i;
                                                                    k.e(constraintLayout3, "getRoot(...)");
                                                                    return constraintLayout3;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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

    public final void D() {
        this.f23074E = true;
        Timer timer = this.f4641H0;
        if (timer != null) {
            timer.cancel();
        }
    }

    public final void E() {
        super.E();
        ((C1465r) this.f4638E0.getValue()).f20934o.j(s());
        ((C1596h) this.f4639F0.getValue()).f22231i.j(s());
        this.f4636C0 = null;
    }

    public final void H() {
        this.f23074E = true;
        Timer timer = this.f4641H0;
        if (timer != null) {
            timer.cancel();
        }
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

    public final b g0() {
        b bVar = this.f4635B0;
        if (bVar != null) {
            return bVar;
        }
        k.m("sessionManager");
        throw null;
    }

    public final void h0() {
        Boolean bool;
        Object obj;
        KonfigNotifikasi notifikasi;
        Konfigurasi konfigurasi;
        double d9;
        Timer timer = this.f4641H0;
        if (timer != null) {
            timer.cancel();
        }
        Iterator it = this.f4647N0.iterator();
        while (true) {
            bool = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String str = ((g) obj).f3771f;
            if (str != null) {
                d9 = Double.parseDouble(str);
            } else {
                d9 = 0.0d;
            }
            if (d9 < 100.0d) {
                break;
            }
        }
        if (((g) obj) != null) {
            g0().n("1");
        }
        g0().u((g) u0.k(R(), this.f4646M0, this.f4647N0, 0).f2048b);
        User i6 = g0().i();
        if (i6 != null && (konfigurasi = i6.getKonfigurasi()) != null && konfigurasi.isActivity()) {
            d.b().e(new n(true));
        } else if (g0().g() != null) {
            Y(new Intent(P(), WebviewActivity.class));
            P().finish();
        } else {
            d.b().e(new n(false));
            FragmentActivity P9 = P();
            H7.g gVar = new H7.g("internetAvailability", Boolean.valueOf(this.f4643J0));
            User i9 = g0().i();
            if (!(i9 == null || (notifikasi = i9.getNotifikasi()) == null)) {
                bool = Boolean.valueOf(notifikasi.isEnroll2d());
            }
            Intent f9 = V3.b.f(P9, MainActivity.class, new H7.g[]{gVar, new H7.g("showNotifEnroll2D", bool)});
            f9.addFlags(32768);
            f9.addFlags(268435456);
            Y(f9);
        }
        Dialog dialog = this.v0;
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
