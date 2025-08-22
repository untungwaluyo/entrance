package y6;

import L7.d;
import L7.i;
import android.app.Dialog;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.Q;
import d8.l;
import f8.C0965v;
import f8.C0966w;
import g6.C1000p;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import id.masook.masookpersonal.data.remote.models.cuti.DataDetailCuti;
import id.masook.masookpersonal.ui.cuti.formPembatalan.PembatalanCutiActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;
import v6.m;
import v6.o;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24533a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PembatalanCutiActivity f24534b;

    public /* synthetic */ b(PembatalanCutiActivity pembatalanCutiActivity, int i6) {
        this.f24533a = i6;
        this.f24534b = pembatalanCutiActivity;
    }

    public final void onClick(View view) {
        String str;
        Integer num;
        String str2;
        PembatalanCutiActivity pembatalanCutiActivity = this.f24534b;
        switch (this.f24533a) {
            case 0:
                int i6 = PembatalanCutiActivity.f17720H;
                pembatalanCutiActivity.onBackPressed();
                return;
            case 1:
                Dialog dialog = pembatalanCutiActivity.f17726G;
                if (dialog != null) {
                    dialog.show();
                    Dialog dialog2 = pembatalanCutiActivity.f17726G;
                    if (dialog2 != null) {
                        Button button = (Button) dialog2.findViewById(R.id.btnAskAjukanCuti);
                        Dialog dialog3 = pembatalanCutiActivity.f17726G;
                        if (dialog3 != null) {
                            Button button2 = (Button) dialog3.findViewById(R.id.btnAskBatalAjukan);
                            Dialog dialog4 = pembatalanCutiActivity.f17726G;
                            if (dialog4 != null) {
                                TextView textView = (TextView) dialog4.findViewById(R.id.tvtitleAskAJukan);
                                Dialog dialog5 = pembatalanCutiActivity.f17726G;
                                if (dialog5 != null) {
                                    textView.setText(pembatalanCutiActivity.getString(R.string.title_batal_cuti));
                                    ((TextView) dialog5.findViewById(R.id.tvAskDescKirimCuti)).setText(pembatalanCutiActivity.getString(R.string.desc_batal_cuti));
                                    button.setText(pembatalanCutiActivity.getString(R.string.title_button_batal_cuti));
                                    button.setOnClickListener(new b(pembatalanCutiActivity, 2));
                                    button2.setOnClickListener(new b(pembatalanCutiActivity, 3));
                                    return;
                                }
                                k.m("dialogQuestion");
                                throw null;
                            }
                            k.m("dialogQuestion");
                            throw null;
                        }
                        k.m("dialogQuestion");
                        throw null;
                    }
                    k.m("dialogQuestion");
                    throw null;
                }
                k.m("dialogQuestion");
                throw null;
            case 2:
                int i9 = PembatalanCutiActivity.f17720H;
                o oVar = (o) pembatalanCutiActivity.f17723D.getValue();
                Organisasi h5 = pembatalanCutiActivity.r().h();
                if (h5 != null) {
                    str = h5.getOrganisasiKode();
                } else {
                    str = null;
                }
                String valueOf = String.valueOf(str);
                DataDetailCuti b9 = pembatalanCutiActivity.r().b();
                if (b9 != null) {
                    num = b9.getCutiId();
                } else {
                    num = null;
                }
                String valueOf2 = String.valueOf(num);
                C1000p pVar = pembatalanCutiActivity.f17721B;
                if (pVar != null) {
                    Editable text = ((AppCompatEditText) pVar.f16681b).getText();
                    if (text == null || l.N(text)) {
                        str2 = null;
                    } else {
                        C1000p pVar2 = pembatalanCutiActivity.f17721B;
                        if (pVar2 != null) {
                            str2 = l.e0(String.valueOf(((AppCompatEditText) pVar2.f16681b).getText())).toString();
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    }
                    oVar.getClass();
                    C0966w.q(Q.g(oVar), (i) null, (C0965v) null, new m(oVar, valueOf, valueOf2, str2, (d) null), 3);
                    return;
                }
                k.m("binding");
                throw null;
            default:
                Dialog dialog6 = pembatalanCutiActivity.f17726G;
                if (dialog6 != null) {
                    dialog6.dismiss();
                    return;
                } else {
                    k.m("dialogQuestion");
                    throw null;
                }
        }
    }
}
