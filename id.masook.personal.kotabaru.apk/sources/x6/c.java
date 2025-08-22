package x6;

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
import id.masook.masookpersonal.data.remote.responses.GetDetailCutiResponse;
import id.masook.masookpersonal.data.remote.responses.PostApprovResponse;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.masookpersonal.ui.cuti.formPengajuan.SuccessAjukanActivity;
import kotlin.jvm.internal.k;

public final /* synthetic */ class c implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24169a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DetailCutiActivity f24170b;

    public /* synthetic */ c(DetailCutiActivity detailCutiActivity, int i6) {
        this.f24169a = i6;
        this.f24170b = detailCutiActivity;
    }

    public final Object invoke(Object obj) {
        S s3 = S.f16216a;
        r rVar = r.f2055a;
        DetailCutiActivity detailCutiActivity = this.f24170b;
        switch (this.f24169a) {
            case 0:
                String str = (String) obj;
                Dialog dialog = detailCutiActivity.f17717N;
                if (dialog != null) {
                    dialog.dismiss();
                    k.c(str);
                    a.g(detailCutiActivity, str);
                    return rVar;
                }
                k.m("dialogLoadingGet");
                throw null;
            case 1:
                int i6 = DetailCutiActivity.f17704R;
                C0966w.q(s3, (i) null, (C0965v) null, new e(detailCutiActivity, (GetDetailCutiResponse) obj, (d) null), 3);
                return rVar;
            case 2:
                String str2 = (String) obj;
                int i9 = DetailCutiActivity.f17704R;
                k.c(str2);
                a.g(detailCutiActivity, str2);
                return rVar;
            case 3:
                Boolean bool = (Boolean) obj;
                Dialog dialog2 = detailCutiActivity.f17718O;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    Dialog dialog3 = detailCutiActivity.f17717N;
                    if (dialog3 != null) {
                        dialog3.dismiss();
                        Dialog dialog4 = detailCutiActivity.f17716M;
                        if (dialog4 != null) {
                            k.c(bool);
                            a.u(detailCutiActivity, dialog4, bool.booleanValue());
                            return rVar;
                        }
                        k.m("dialogLoadingPost");
                        throw null;
                    }
                    k.m("dialogLoadingGet");
                    throw null;
                }
                k.m("dialogQuestion");
                throw null;
            default:
                PostApprovResponse postApprovResponse = (PostApprovResponse) obj;
                Class<SuccessAjukanActivity> cls = SuccessAjukanActivity.class;
                if (detailCutiActivity.f17714K) {
                    Intent intent = new Intent(detailCutiActivity, cls);
                    intent.putExtra("isApporvSucces", "1");
                    intent.putExtra("isTolakState", "1");
                    C0966w.q(s3, (i) null, (C0965v) null, new g(detailCutiActivity, intent, (d) null), 3);
                } else if (detailCutiActivity.f17715L) {
                    Intent intent2 = new Intent(detailCutiActivity, DetailCutiActivity.class);
                    intent2.putExtra("CutiID", detailCutiActivity.f17709F);
                    intent2.putExtra("Approv", "1");
                    C0966w.q(s3, (i) null, (C0965v) null, new i(detailCutiActivity, intent2, (d) null), 3);
                    a.j(detailCutiActivity, "Approval Berhasil dibatalkan");
                } else {
                    Intent intent3 = new Intent(detailCutiActivity, cls);
                    intent3.putExtra("isApporvSucces", "1");
                    intent3.putExtra("sisaPengajuan", detailCutiActivity.f17711H);
                    C0966w.q(s3, (i) null, (C0965v) null, new k(detailCutiActivity, intent3, (d) null), 3);
                }
                return rVar;
        }
    }
}
