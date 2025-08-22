package m6;

import H7.r;
import K.e;
import V7.a;
import androidx.lifecycle.Z;
import g6.C0992h;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.FormEmailResetPasswordActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;

/* renamed from: m6.d  reason: case insensitive filesystem */
public final /* synthetic */ class C1418d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20572a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FormEmailResetPasswordActivity f20573b;

    public /* synthetic */ C1418d(FormEmailResetPasswordActivity formEmailResetPasswordActivity, int i6) {
        this.f20572a = i6;
        this.f20573b = formEmailResetPasswordActivity;
    }

    public final Object invoke() {
        switch (this.f20572a) {
            case 0:
                FormEmailResetPasswordActivity formEmailResetPasswordActivity = this.f20573b;
                Z z9 = formEmailResetPasswordActivity.f17679D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(formEmailResetPasswordActivity.f(), z9, formEmailResetPasswordActivity.e());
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
                FormEmailResetPasswordActivity formEmailResetPasswordActivity2 = this.f20573b;
                C0992h hVar = formEmailResetPasswordActivity2.f17678C;
                if (hVar != null) {
                    hVar.f16596t.setBackground(e.e(formEmailResetPasswordActivity2.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            case 2:
                FormEmailResetPasswordActivity formEmailResetPasswordActivity3 = this.f20573b;
                C0992h hVar2 = formEmailResetPasswordActivity3.f17678C;
                if (hVar2 != null) {
                    hVar2.f16596t.setBackground(e.e(formEmailResetPasswordActivity3.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            default:
                FormEmailResetPasswordActivity formEmailResetPasswordActivity4 = this.f20573b;
                C0992h hVar3 = formEmailResetPasswordActivity4.f17678C;
                if (hVar3 != null) {
                    hVar3.f16596t.setBackground(e.e(formEmailResetPasswordActivity4.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
        }
    }
}
