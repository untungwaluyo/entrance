package l6;

import H7.g;
import L7.d;
import L7.i;
import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import androidx.lifecycle.Q;
import d8.l;
import f8.C0965v;
import f8.C0966w;
import g6.C0995k;
import id.masook.masookpersonal.ui.aktivasi.AktivasiTokenActivity;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.FormEmailResetPasswordActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20443a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoginActivity f20444b;

    public /* synthetic */ b(LoginActivity loginActivity, int i6) {
        this.f20443a = i6;
        this.f20444b = loginActivity;
    }

    public final void onClick(View view) {
        LoginActivity loginActivity = this.f20444b;
        switch (this.f20443a) {
            case 0:
                C0995k kVar = loginActivity.f17664D;
                if (kVar != null) {
                    Editable text = kVar.f16628v.getText();
                    if (text != null && !l.N(text)) {
                        C0995k kVar2 = loginActivity.f17664D;
                        if (kVar2 != null) {
                            Editable text2 = kVar2.f16627u.getText();
                            if (text2 != null && !l.N(text2)) {
                                C0995k kVar3 = loginActivity.f17664D;
                                if (kVar3 != null) {
                                    kVar3.f16626t.f();
                                    i iVar = (i) loginActivity.f17666F.getValue();
                                    C0995k kVar4 = loginActivity.f17664D;
                                    if (kVar4 != null) {
                                        String valueOf = String.valueOf(kVar4.f16628v.getText());
                                        C0995k kVar5 = loginActivity.f17664D;
                                        if (kVar5 != null) {
                                            String valueOf2 = String.valueOf(kVar5.f16627u.getText());
                                            iVar.getClass();
                                            iVar.f20467f.k(Boolean.TRUE);
                                            C0966w.q(Q.g(iVar), (i) null, (C0965v) null, new g(iVar, valueOf, valueOf2, (d) null), 3);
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
                            }
                        } else {
                            k.m("binding");
                            throw null;
                        }
                    }
                    String string = loginActivity.getString(R.string.emptyWarning);
                    k.e(string, "getString(...)");
                    Toast.makeText(loginActivity, string, 0).show();
                    return;
                }
                k.m("binding");
                throw null;
            case 1:
                int i6 = LoginActivity.f17661J;
                if (l.D("kotabaru", "simpatika", false)) {
                    android.support.v4.media.session.i.e(loginActivity, "https://sim.masook.id/#/login?action=forgot");
                    return;
                }
                loginActivity.startActivity(V3.b.f(loginActivity, FormEmailResetPasswordActivity.class, new g[0]));
                return;
            default:
                int i9 = LoginActivity.f17661J;
                loginActivity.startActivity(V3.b.f(loginActivity, AktivasiTokenActivity.class, new g[0]));
                return;
        }
    }
}
