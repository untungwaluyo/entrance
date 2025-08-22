package m6;

import H7.g;
import L7.d;
import L7.i;
import V3.b;
import W6.a;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import androidx.lifecycle.Q;
import d8.l;
import f8.C0965v;
import f8.C0966w;
import g6.C0992h;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.FormEmailResetPasswordActivity;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.VerifikasiOtpActivity;
import kotlin.jvm.internal.k;

/* renamed from: m6.f  reason: case insensitive filesystem */
public final /* synthetic */ class C1420f implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FormEmailResetPasswordActivity f20577b;

    public /* synthetic */ C1420f(FormEmailResetPasswordActivity formEmailResetPasswordActivity, int i6) {
        this.f20576a = i6;
        this.f20577b = formEmailResetPasswordActivity;
    }

    public final void onClick(View view) {
        FormEmailResetPasswordActivity formEmailResetPasswordActivity = this.f20577b;
        switch (this.f20576a) {
            case 0:
                C0992h hVar = formEmailResetPasswordActivity.f17678C;
                if (hVar != null) {
                    Editable text = hVar.f16597u.getText();
                    if (text == null || l.N(text)) {
                        Context applicationContext = formEmailResetPasswordActivity.getApplicationContext();
                        k.e(applicationContext, "getApplicationContext(...)");
                        a.i(applicationContext, "Email wajib diisi");
                        return;
                    }
                    C0992h hVar2 = formEmailResetPasswordActivity.f17678C;
                    if (hVar2 != null) {
                        hVar2.f16596t.f();
                        j jVar = (j) formEmailResetPasswordActivity.f17680E.getValue();
                        C0992h hVar3 = formEmailResetPasswordActivity.f17678C;
                        if (hVar3 != null) {
                            String valueOf = String.valueOf(hVar3.f16597u.getText());
                            jVar.getClass();
                            C0966w.q(Q.g(jVar), (i) null, (C0965v) null, new C1421g(jVar, valueOf, (d) null), 3);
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
            case 1:
                int i6 = FormEmailResetPasswordActivity.f17676F;
                formEmailResetPasswordActivity.startActivity(b.f(formEmailResetPasswordActivity, VerifikasiOtpActivity.class, new g[0]));
                return;
            default:
                int i9 = FormEmailResetPasswordActivity.f17676F;
                formEmailResetPasswordActivity.finish();
                return;
        }
    }
}
