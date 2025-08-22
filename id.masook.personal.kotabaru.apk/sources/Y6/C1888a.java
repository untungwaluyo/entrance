package y6;

import H7.r;
import L7.d;
import L7.i;
import V7.l;
import W6.a;
import android.app.Dialog;
import android.content.Intent;
import f8.C0965v;
import f8.C0966w;
import f8.S;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import id.masook.masookpersonal.data.remote.responses.PostApprovResponse;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.masookpersonal.ui.cuti.formPembatalan.PembatalanCutiActivity;
import kotlin.jvm.internal.k;

/* renamed from: y6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1888a implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24531a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PembatalanCutiActivity f24532b;

    public /* synthetic */ C1888a(PembatalanCutiActivity pembatalanCutiActivity, int i6) {
        this.f24531a = i6;
        this.f24532b = pembatalanCutiActivity;
    }

    public final Object invoke(Object obj) {
        Integer num;
        switch (this.f24531a) {
            case 0:
                Boolean bool = (Boolean) obj;
                PembatalanCutiActivity pembatalanCutiActivity = this.f24532b;
                Dialog dialog = pembatalanCutiActivity.f17726G;
                if (dialog != null) {
                    dialog.dismiss();
                    Dialog dialog2 = pembatalanCutiActivity.f17725F;
                    if (dialog2 != null) {
                        k.c(bool);
                        a.u(pembatalanCutiActivity, dialog2, bool.booleanValue());
                        return r.f2055a;
                    }
                    k.m("dialogLoading");
                    throw null;
                }
                k.m("dialogQuestion");
                throw null;
            case 1:
                String str = (String) obj;
                PembatalanCutiActivity pembatalanCutiActivity2 = this.f24532b;
                Dialog dialog3 = pembatalanCutiActivity2.f17726G;
                if (dialog3 != null) {
                    dialog3.dismiss();
                    k.c(str);
                    a.g(pembatalanCutiActivity2, str);
                    return r.f2055a;
                }
                k.m("dialogQuestion");
                throw null;
            default:
                PostApprovResponse postApprovResponse = (PostApprovResponse) obj;
                PembatalanCutiActivity pembatalanCutiActivity3 = this.f24532b;
                Dialog dialog4 = pembatalanCutiActivity3.f17726G;
                if (dialog4 != null) {
                    dialog4.dismiss();
                    Intent intent = new Intent(pembatalanCutiActivity3, DetailCutiActivity.class);
                    DataDetailCuti b9 = pembatalanCutiActivity3.r().b();
                    if (b9 != null) {
                        num = b9.getCutiId();
                    } else {
                        num = null;
                    }
                    intent.putExtra("CutiID", String.valueOf(num));
                    a.j(pembatalanCutiActivity3, "Ajuan Berhasil dibatalkan");
                    C0966w.q(S.f16216a, (i) null, (C0965v) null, new d(pembatalanCutiActivity3, intent, (d) null), 3);
                    return r.f2055a;
                }
                k.m("dialogQuestion");
                throw null;
        }
    }
}
