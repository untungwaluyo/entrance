package m6;

import H5.b;
import L7.d;
import L7.i;
import android.view.View;
import androidx.lifecycle.Q;
import d8.l;
import f8.C0965v;
import f8.C0966w;
import g6.C1007x;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.VerifikasiOtpActivity;
import kotlin.jvm.internal.k;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20611a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VerifikasiOtpActivity f20612b;

    public /* synthetic */ m(VerifikasiOtpActivity verifikasiOtpActivity, int i6) {
        this.f20611a = i6;
        this.f20612b = verifikasiOtpActivity;
    }

    public final void onClick(View view) {
        VerifikasiOtpActivity verifikasiOtpActivity = this.f20612b;
        switch (this.f20611a) {
            case 0:
                if (verifikasiOtpActivity.f17692I == 0) {
                    b bVar = verifikasiOtpActivity.f17689F;
                    if (bVar != null) {
                        bVar.show();
                    }
                    j r7 = verifikasiOtpActivity.r();
                    String str = verifikasiOtpActivity.f17693J;
                    r7.getClass();
                    k.f(str, "email");
                    C0966w.q(Q.g(r7), (i) null, (C0965v) null, new C1421g(r7, str, (d) null), 3);
                    return;
                }
                return;
            case 1:
                C1007x xVar = verifikasiOtpActivity.f17686C;
                if (xVar == null) {
                    k.m("binding");
                    throw null;
                } else if (!l.N(String.valueOf(xVar.f16773u.getText()))) {
                    C1007x xVar2 = verifikasiOtpActivity.f17686C;
                    if (xVar2 != null) {
                        xVar2.f16772t.f();
                        j r9 = verifikasiOtpActivity.r();
                        C1007x xVar3 = verifikasiOtpActivity.f17686C;
                        if (xVar3 != null) {
                            String valueOf = String.valueOf(xVar3.f16773u.getText());
                            r9.getClass();
                            C0966w.q(Q.g(r9), (i) null, (C0965v) null, new i(r9, valueOf, (d) null), 3);
                            return;
                        }
                        k.m("binding");
                        throw null;
                    }
                    k.m("binding");
                    throw null;
                } else {
                    return;
                }
            default:
                int i6 = VerifikasiOtpActivity.f17684K;
                verifikasiOtpActivity.finish();
                return;
        }
    }
}
