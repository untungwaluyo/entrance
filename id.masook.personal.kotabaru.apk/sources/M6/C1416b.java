package m6;

import L7.d;
import L7.i;
import android.view.View;
import androidx.lifecycle.Q;
import d8.l;
import f8.C0965v;
import f8.C0966w;
import g6.C0985c;
import id.masook.masookpersonal.data.remote.responses.VerifikasiOtpData;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.BuatKataSandiBaruActivity;
import kotlin.jvm.internal.k;

/* renamed from: m6.b  reason: case insensitive filesystem */
public final /* synthetic */ class C1416b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20568a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BuatKataSandiBaruActivity f20569b;

    public /* synthetic */ C1416b(BuatKataSandiBaruActivity buatKataSandiBaruActivity, int i6) {
        this.f20568a = i6;
        this.f20569b = buatKataSandiBaruActivity;
    }

    public final void onClick(View view) {
        String str;
        Integer num;
        BuatKataSandiBaruActivity buatKataSandiBaruActivity = this.f20569b;
        switch (this.f20568a) {
            case 0:
                C0985c cVar = buatKataSandiBaruActivity.f17672C;
                if (cVar == null) {
                    k.m("binding");
                    throw null;
                } else if (!l.N(String.valueOf(cVar.f16544v.getText()))) {
                    C0985c cVar2 = buatKataSandiBaruActivity.f17672C;
                    if (cVar2 == null) {
                        k.m("binding");
                        throw null;
                    } else if (!l.N(String.valueOf(cVar2.f16543u.getText()))) {
                        C0985c cVar3 = buatKataSandiBaruActivity.f17672C;
                        if (cVar3 != null) {
                            String valueOf = String.valueOf(cVar3.f16544v.getText());
                            C0985c cVar4 = buatKataSandiBaruActivity.f17672C;
                            if (cVar4 == null) {
                                k.m("binding");
                                throw null;
                            } else if (valueOf.equals(String.valueOf(cVar4.f16543u.getText()))) {
                                C0985c cVar5 = buatKataSandiBaruActivity.f17672C;
                                if (cVar5 != null) {
                                    cVar5.f16542t.f();
                                    j jVar = (j) buatKataSandiBaruActivity.f17674E.getValue();
                                    VerifikasiOtpData verifikasiOtpData = buatKataSandiBaruActivity.f17675F;
                                    if (verifikasiOtpData != null) {
                                        str = verifikasiOtpData.getOtp();
                                    } else {
                                        str = null;
                                    }
                                    String valueOf2 = String.valueOf(str);
                                    VerifikasiOtpData verifikasiOtpData2 = buatKataSandiBaruActivity.f17675F;
                                    if (verifikasiOtpData2 != null) {
                                        num = verifikasiOtpData2.getUserId();
                                    } else {
                                        num = null;
                                    }
                                    String valueOf3 = String.valueOf(num);
                                    C0985c cVar6 = buatKataSandiBaruActivity.f17672C;
                                    if (cVar6 != null) {
                                        String valueOf4 = String.valueOf(cVar6.f16544v.getText());
                                        C0985c cVar7 = buatKataSandiBaruActivity.f17672C;
                                        if (cVar7 != null) {
                                            String valueOf5 = String.valueOf(cVar7.f16543u.getText());
                                            jVar.getClass();
                                            C0966w.q(Q.g(jVar), (i) null, (C0965v) null, new C1422h(jVar, valueOf2, valueOf3, valueOf4, valueOf5, (d) null), 3);
                                            return;
                                        }
                                        k.m("binding");
                                        throw null;
                                    }
                                    k.m("binding");
                                    throw null;
                                }
                                k.m("binding");
                                throw null;
                            } else {
                                return;
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            default:
                int i6 = BuatKataSandiBaruActivity.f17670G;
                buatKataSandiBaruActivity.finish();
                return;
        }
    }
}
