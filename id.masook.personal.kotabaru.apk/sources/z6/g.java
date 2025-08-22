package z6;

import W6.a;
import android.content.Intent;
import android.view.View;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import id.masook.masookpersonal.data.remote.models.cuti.DataPostAjukanCuti;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.masookpersonal.ui.cuti.formPengajuan.SuccessAjukanActivity;
import kotlin.jvm.internal.k;
import y1.C1868e;

public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24711a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SuccessAjukanActivity f24712b;

    public /* synthetic */ g(SuccessAjukanActivity successAjukanActivity, int i6) {
        this.f24711a = i6;
        this.f24712b = successAjukanActivity;
    }

    public final void onClick(View view) {
        SuccessAjukanActivity successAjukanActivity = this.f24712b;
        switch (this.f24711a) {
            case 0:
                if (k.a(successAjukanActivity.f17748D, "1") || k.a(successAjukanActivity.f17748D, "2")) {
                    a.f6250c = "1";
                }
                successAjukanActivity.t();
                return;
            default:
                int i6 = SuccessAjukanActivity.f17745H;
                Intent intent = new Intent(successAjukanActivity, DetailCutiActivity.class);
                C1868e eVar = U8.a.f5785a;
                DataPostAjukanCuti e9 = successAjukanActivity.r().e();
                if (e9 != null) {
                    e9.getCutiId();
                }
                eVar.getClass();
                C1868e.j(new Object[0]);
                Integer num = null;
                if (k.a(successAjukanActivity.f17748D, "1") || k.a(successAjukanActivity.f17748D, "2")) {
                    DataDetailCuti b9 = successAjukanActivity.r().b();
                    if (b9 != null) {
                        num = b9.getCutiId();
                    }
                    intent.putExtra("CutiID", String.valueOf(num));
                    intent.putExtra("Approv", "2");
                } else {
                    DataPostAjukanCuti e10 = successAjukanActivity.r().e();
                    if (e10 != null) {
                        num = e10.getCutiId();
                    }
                    intent.putExtra("CutiID", String.valueOf(num));
                }
                successAjukanActivity.startActivity(intent);
                successAjukanActivity.finish();
                return;
        }
    }
}
