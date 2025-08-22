package t6;

import D8.a;
import M5.b;
import W6.e;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.internal.measurement.C0540e2;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l1.C1393f;
import x5.C1842a;

/* renamed from: t6.a  reason: case insensitive filesystem */
public final class C1741a extends C1842a {

    /* renamed from: B0  reason: collision with root package name */
    public b f23349B0;

    /* renamed from: C0  reason: collision with root package name */
    public a f23350C0;

    /* renamed from: D0  reason: collision with root package name */
    public final boolean f23351D0 = true;

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        String str;
        String tgl_berlaku_akhir;
        Window window;
        k.f(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_langganan_baru_notification, viewGroup, false);
        int i6 = R.id.btnLogout;
        Button button = (Button) C0540e2.n(inflate, R.id.btnLogout);
        if (button != null) {
            i6 = R.id.coverLayoutLanggananBaru;
            if (((ConstraintLayout) C0540e2.n(inflate, R.id.coverLayoutLanggananBaru)) != null) {
                i6 = R.id.notifLanggananBaruDesc;
                TextView textView = (TextView) C0540e2.n(inflate, R.id.notifLanggananBaruDesc);
                if (textView != null) {
                    i6 = R.id.notifLanggananBaruDesc2;
                    if (((TextView) C0540e2.n(inflate, R.id.notifLanggananBaruDesc2)) != null) {
                        i6 = R.id.notifLanggananBaruDescThx;
                        if (((TextView) C0540e2.n(inflate, R.id.notifLanggananBaruDescThx)) != null) {
                            i6 = R.id.notifLanggananBaruImg;
                            if (((ImageView) C0540e2.n(inflate, R.id.notifLanggananBaruImg)) != null) {
                                i6 = R.id.notifLanggananBaruTgl;
                                TextView textView2 = (TextView) C0540e2.n(inflate, R.id.notifLanggananBaruTgl);
                                if (textView2 != null) {
                                    i6 = R.id.notifLanggananBaruTitle;
                                    if (((TextView) C0540e2.n(inflate, R.id.notifLanggananBaruTitle)) != null) {
                                        i6 = R.id.titleWarning;
                                        TextView textView3 = (TextView) C0540e2.n(inflate, R.id.titleWarning);
                                        if (textView3 != null) {
                                            this.f23350C0 = new a((ConstraintLayout) inflate, button, textView, textView2, textView3, 8);
                                            Dialog dialog = this.v0;
                                            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                                                window.requestFeature(1);
                                            }
                                            Dialog dialog2 = this.v0;
                                            if (dialog2 != null) {
                                                dialog2.setCanceledOnTouchOutside(false);
                                            }
                                            b bVar = this.f23349B0;
                                            Boolean bool = null;
                                            if (bVar != null) {
                                                Organisasi h5 = bVar.h();
                                                if (h5 == null || (tgl_berlaku_akhir = h5.getTgl_berlaku_akhir()) == null) {
                                                    str = null;
                                                } else {
                                                    str = e.f(tgl_berlaku_akhir, "yyyy-MM-dd HH:mm:ss");
                                                }
                                                b bVar2 = this.f23349B0;
                                                if (bVar2 != null) {
                                                    Organisasi h9 = bVar2.h();
                                                    if (h9 != null) {
                                                        bool = h9.is_langganan();
                                                    }
                                                    if (bool != null) {
                                                        a aVar = this.f23350C0;
                                                        k.c(aVar);
                                                        ((TextView) aVar.f673e).setText(r(R.string.notifLanggananBaruDesc1));
                                                        a aVar2 = this.f23350C0;
                                                        k.c(aVar2);
                                                        ((TextView) aVar2.f674f).setText(str);
                                                        a aVar3 = this.f23350C0;
                                                        k.c(aVar3);
                                                        ((TextView) aVar3.f674f).setVisibility(0);
                                                    } else {
                                                        a aVar4 = this.f23350C0;
                                                        k.c(aVar4);
                                                        ((TextView) aVar4.f673e).setText(r(R.string.notifLanggananBaruDesc1TidakBerlangganan));
                                                        a aVar5 = this.f23350C0;
                                                        k.c(aVar5);
                                                        ((TextView) aVar5.f674f).setVisibility(8);
                                                        a aVar6 = this.f23350C0;
                                                        k.c(aVar6);
                                                        ((TextView) aVar6.f670b).setVisibility(8);
                                                    }
                                                    a aVar7 = this.f23350C0;
                                                    k.c(aVar7);
                                                    ((Button) aVar7.f672d).setOnClickListener(new B6.a(this, 25));
                                                    a aVar8 = this.f23350C0;
                                                    k.c(aVar8);
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) aVar8.f671c;
                                                    k.e(constraintLayout, "getRoot(...)");
                                                    return constraintLayout;
                                                }
                                                k.m("sessionManager");
                                                throw null;
                                            }
                                            k.m("sessionManager");
                                            throw null;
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

    public final void E() {
        super.E();
        this.f23350C0 = null;
    }

    public final void I() {
        Window window;
        this.f23074E = true;
        try {
            if (C1393f.v(P())) {
                b bVar = this.f23349B0;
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

    public final void onDismiss(DialogInterface dialogInterface) {
        k.f(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (this.f23351D0) {
            P().finish();
        }
    }
}
