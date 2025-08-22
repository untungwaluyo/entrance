package m6;

import B5.a;
import H7.g;
import H7.r;
import V3.b;
import V7.l;
import android.app.AlertDialog;
import g6.C0992h;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.FormEmailResetPasswordActivity;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.VerifikasiOtpActivity;
import kotlin.jvm.internal.k;
import l6.e;

/* renamed from: m6.e  reason: case insensitive filesystem */
public final /* synthetic */ class C1419e implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20574a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FormEmailResetPasswordActivity f20575b;

    public /* synthetic */ C1419e(FormEmailResetPasswordActivity formEmailResetPasswordActivity, int i6) {
        this.f20574a = i6;
        this.f20575b = formEmailResetPasswordActivity;
    }

    public final Object invoke(Object obj) {
        r rVar = r.f2055a;
        FormEmailResetPasswordActivity formEmailResetPasswordActivity = this.f20575b;
        switch (this.f20574a) {
            case 0:
                String str = (String) obj;
                C0992h hVar = formEmailResetPasswordActivity.f17678C;
                if (hVar != null) {
                    hVar.f16596t.c(new C1418d(formEmailResetPasswordActivity, 3));
                    k.c(str);
                    AlertDialog.Builder builder = new AlertDialog.Builder(formEmailResetPasswordActivity);
                    builder.setTitle("Terjadi Kesalahan");
                    builder.setMessage(str);
                    builder.setPositiveButton(17039370, new a(new e(4), 0));
                    k.e(builder.show(), "show(...)");
                    return rVar;
                }
                k.m("binding");
                throw null;
            case 1:
                int i6 = FormEmailResetPasswordActivity.f17676F;
                if (!((Boolean) obj).booleanValue()) {
                    C0992h hVar2 = formEmailResetPasswordActivity.f17678C;
                    if (hVar2 != null) {
                        hVar2.f16596t.c(new C1418d(formEmailResetPasswordActivity, 2));
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                return rVar;
            default:
                int i9 = FormEmailResetPasswordActivity.f17676F;
                if (((Boolean) obj).booleanValue()) {
                    C0992h hVar3 = formEmailResetPasswordActivity.f17678C;
                    if (hVar3 != null) {
                        hVar3.f16596t.c(new C1418d(formEmailResetPasswordActivity, 1));
                        C0992h hVar4 = formEmailResetPasswordActivity.f17678C;
                        if (hVar4 != null) {
                            formEmailResetPasswordActivity.startActivity(b.f(formEmailResetPasswordActivity, VerifikasiOtpActivity.class, new g[]{new g("emailOtpExtra", String.valueOf(hVar4.f16597u.getText()))}));
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    } else {
                        k.m("binding");
                        throw null;
                    }
                }
                return rVar;
        }
    }
}
