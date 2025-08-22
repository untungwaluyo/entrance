package m6;

import H7.r;
import K.e;
import V7.a;
import androidx.lifecycle.Z;
import g6.C1007x;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.VerifikasiOtpActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;

public final /* synthetic */ class l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20609a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VerifikasiOtpActivity f20610b;

    public /* synthetic */ l(VerifikasiOtpActivity verifikasiOtpActivity, int i6) {
        this.f20609a = i6;
        this.f20610b = verifikasiOtpActivity;
    }

    public final Object invoke() {
        switch (this.f20609a) {
            case 0:
                VerifikasiOtpActivity verifikasiOtpActivity = this.f20610b;
                Z z9 = verifikasiOtpActivity.f17687D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(verifikasiOtpActivity.f(), z9, verifikasiOtpActivity.e());
                    d a3 = u.a(j.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (j) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            case 1:
                VerifikasiOtpActivity verifikasiOtpActivity2 = this.f20610b;
                C1007x xVar = verifikasiOtpActivity2.f17686C;
                if (xVar != null) {
                    xVar.f16772t.setBackground(e.e(verifikasiOtpActivity2.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            case 2:
                VerifikasiOtpActivity verifikasiOtpActivity3 = this.f20610b;
                C1007x xVar2 = verifikasiOtpActivity3.f17686C;
                if (xVar2 != null) {
                    xVar2.f16772t.setBackground(e.e(verifikasiOtpActivity3.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            default:
                VerifikasiOtpActivity verifikasiOtpActivity4 = this.f20610b;
                C1007x xVar3 = verifikasiOtpActivity4.f17686C;
                if (xVar3 != null) {
                    xVar3.f16772t.setBackground(e.e(verifikasiOtpActivity4.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
        }
    }
}
