package l6;

import H7.r;
import K.e;
import V7.a;
import androidx.lifecycle.Z;
import g6.C0995k;
import id.masook.masookpersonal.ui.auth.LoginActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;

/* renamed from: l6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1399a implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20441a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoginActivity f20442b;

    public /* synthetic */ C1399a(LoginActivity loginActivity, int i6) {
        this.f20441a = i6;
        this.f20442b = loginActivity;
    }

    public final Object invoke() {
        switch (this.f20441a) {
            case 0:
                LoginActivity loginActivity = this.f20442b;
                Z z9 = loginActivity.f17665E;
                if (z9 != null) {
                    C1613b bVar = new C1613b(loginActivity.f(), z9, loginActivity.e());
                    d a3 = u.a(i.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (i) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            case 1:
                LoginActivity loginActivity2 = this.f20442b;
                C0995k kVar = loginActivity2.f17664D;
                if (kVar != null) {
                    kVar.f16626t.setBackground(e.e(loginActivity2.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            default:
                LoginActivity loginActivity3 = this.f20442b;
                C0995k kVar2 = loginActivity3.f17664D;
                if (kVar2 != null) {
                    kVar2.f16626t.setBackground(e.e(loginActivity3.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
        }
    }
}
