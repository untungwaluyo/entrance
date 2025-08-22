package U6;

import L7.d;
import L7.i;
import W6.a;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.Q;
import d8.l;
import f8.C0965v;
import f8.C0966w;
import g6.C0981a;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.personal.kotabaru.R;
import java.util.List;
import kotlin.jvm.internal.k;
import l1.C1393f;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5729a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f5730b;

    public /* synthetic */ e(g gVar, int i6) {
        this.f5729a = i6;
        this.f5730b = gVar;
    }

    public final void onClick(View view) {
        String str;
        User i6;
        String str2;
        switch (this.f5729a) {
            case 0:
                Dialog dialog = this.f5730b.f5737E0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                } else {
                    k.m("dialogQuestion");
                    throw null;
                }
            case 1:
                g gVar = this.f5730b;
                if (!gVar.f5750y0) {
                    C0981a aVar = gVar.f5739X;
                    k.c(aVar);
                    ((ProgressBar) aVar.f16521i).setVisibility(8);
                    Context R4 = gVar.R();
                    String r7 = gVar.r(R.string.noInternetServices);
                    k.e(r7, "getString(...)");
                    a.g(R4, r7);
                    return;
                } else if (!gVar.f5746t0.isEmpty() || !gVar.f5749x0.isEmpty()) {
                    C0981a aVar2 = gVar.f5739X;
                    k.c(aVar2);
                    ((ProgressBar) aVar2.f16521i).setVisibility(0);
                    C0981a aVar3 = gVar.f5739X;
                    k.c(aVar3);
                    ((ImageView) aVar3.f16517e).setVisibility(4);
                    C0981a aVar4 = gVar.f5739X;
                    k.c(aVar4);
                    ((TextView) aVar4.f16513a).setText(gVar.r(R.string.mengupload));
                    if (!l.D("kotabaruProduction", "simpatika", true) || (i6 = gVar.Z().i()) == null || i6.getPresensiBiometrik()) {
                        List list = gVar.f5746t0;
                        try {
                            if (C1393f.v(gVar.P())) {
                                gVar.Z().t(C1393f.m(gVar.P()));
                                o a02 = gVar.a0();
                                Organisasi h5 = gVar.Z().h();
                                if (h5 != null) {
                                    str = h5.getOrganisasiKode();
                                } else {
                                    str = null;
                                }
                                String valueOf = String.valueOf(str);
                                a02.getClass();
                                k.f(list, "presensiManuals");
                                C0966w.q(Q.g(a02), (i) null, (C0965v) null, new n(a02, valueOf, list, (d) null), 3);
                                return;
                            }
                            return;
                        } catch (Exception e9) {
                            e9.printStackTrace();
                            return;
                        }
                    } else {
                        List list2 = gVar.f5749x0;
                        try {
                            if (C1393f.v(gVar.P())) {
                                gVar.Z().t(C1393f.m(gVar.P()));
                                o a03 = gVar.a0();
                                Organisasi h9 = gVar.Z().h();
                                if (h9 != null) {
                                    str2 = h9.getOrganisasiKode();
                                } else {
                                    str2 = null;
                                }
                                String valueOf2 = String.valueOf(str2);
                                a03.getClass();
                                k.f(list2, "presensiNonBiometrik");
                                C0966w.q(Q.g(a03), (i) null, (C0965v) null, new m(a03, valueOf2, list2, (d) null), 3);
                                return;
                            }
                            return;
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            return;
                        }
                    }
                } else {
                    Context R9 = gVar.R();
                    String r9 = gVar.r(R.string.upload_presensi_empty);
                    k.e(r9, "getString(...)");
                    a.g(R9, r9);
                    return;
                }
            default:
                g gVar2 = this.f5730b;
                Dialog dialog2 = gVar2.f5737E0;
                if (dialog2 != null) {
                    dialog2.show();
                    Dialog dialog3 = gVar2.f5737E0;
                    if (dialog3 != null) {
                        ((Button) dialog3.findViewById(R.id.btnMengertiUpload)).setOnClickListener(new e(gVar2, 0));
                        return;
                    } else {
                        k.m("dialogQuestion");
                        throw null;
                    }
                } else {
                    k.m("dialogQuestion");
                    throw null;
                }
        }
    }
}
