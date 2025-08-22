package m6;

import B5.a;
import H5.b;
import H7.g;
import H7.r;
import V7.l;
import android.app.AlertDialog;
import g6.C1007x;
import id.masook.masookpersonal.data.remote.responses.VerifikasiOtpData;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.BuatKataSandiBaruActivity;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.VerifikasiOtpActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import l6.e;

public final /* synthetic */ class n implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20613a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VerifikasiOtpActivity f20614b;

    public /* synthetic */ n(VerifikasiOtpActivity verifikasiOtpActivity, int i6) {
        this.f20613a = i6;
        this.f20614b = verifikasiOtpActivity;
    }

    public final Object invoke(Object obj) {
        r rVar = r.f2055a;
        VerifikasiOtpActivity verifikasiOtpActivity = this.f20614b;
        switch (this.f20613a) {
            case 0:
                String str = (String) obj;
                b bVar = verifikasiOtpActivity.f17689F;
                if (bVar != null) {
                    bVar.dismiss();
                }
                k.c(str);
                AlertDialog.Builder builder = new AlertDialog.Builder(verifikasiOtpActivity);
                builder.setTitle("Terjadi Kesalahan");
                builder.setMessage(str);
                builder.setPositiveButton(17039370, new a(new e(15), 0));
                k.e(builder.show(), "show(...)");
                return rVar;
            case 1:
                int i6 = VerifikasiOtpActivity.f17684K;
                if (((Boolean) obj).booleanValue()) {
                    b bVar2 = verifikasiOtpActivity.f17689F;
                    if (bVar2 != null) {
                        bVar2.show();
                    }
                } else {
                    b bVar3 = verifikasiOtpActivity.f17689F;
                    if (bVar3 != null) {
                        bVar3.dismiss();
                    }
                }
                return rVar;
            case 2:
                int i9 = VerifikasiOtpActivity.f17684K;
                if (((Boolean) obj).booleanValue()) {
                    verifikasiOtpActivity.f17692I = 120;
                    verifikasiOtpActivity.t();
                    C1007x xVar = verifikasiOtpActivity.f17686C;
                    if (xVar != null) {
                        xVar.f16776y.setTextColor(K.e.c(verifikasiOtpActivity.getApplicationContext(), R.color.colorGrey));
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                return rVar;
            case 3:
                String str2 = (String) obj;
                C1007x xVar2 = verifikasiOtpActivity.f17686C;
                if (xVar2 != null) {
                    xVar2.f16772t.c(new l(verifikasiOtpActivity, 2));
                    k.c(str2);
                    AlertDialog.Builder builder2 = new AlertDialog.Builder(verifikasiOtpActivity);
                    builder2.setTitle("Terjadi Kesalahan");
                    builder2.setMessage(str2);
                    builder2.setPositiveButton(17039370, new a(new e(14), 0));
                    k.e(builder2.show(), "show(...)");
                    return rVar;
                }
                k.m("binding");
                throw null;
            case 4:
                int i10 = VerifikasiOtpActivity.f17684K;
                if (!((Boolean) obj).booleanValue()) {
                    C1007x xVar3 = verifikasiOtpActivity.f17686C;
                    if (xVar3 != null) {
                        xVar3.f16772t.c(new l(verifikasiOtpActivity, 1));
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                return rVar;
            default:
                VerifikasiOtpData verifikasiOtpData = (VerifikasiOtpData) obj;
                int i11 = VerifikasiOtpActivity.f17684K;
                if (verifikasiOtpData.getUserId() != null) {
                    C1007x xVar4 = verifikasiOtpActivity.f17686C;
                    if (xVar4 != null) {
                        xVar4.f16772t.c(new l(verifikasiOtpActivity, 3));
                        verifikasiOtpActivity.startActivity(V3.b.f(verifikasiOtpActivity, BuatKataSandiBaruActivity.class, new g[]{new g("dataVerifikasiOtpExtra", verifikasiOtpData)}));
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                return rVar;
        }
    }
}
