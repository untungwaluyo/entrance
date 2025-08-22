package m6;

import H7.r;
import K.e;
import V7.a;
import androidx.lifecycle.Z;
import g6.C0985c;
import id.masook.masookpersonal.ui.auth.lupaKataSandi.BuatKataSandiBaruActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;

/* renamed from: m6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1415a implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20566a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BuatKataSandiBaruActivity f20567b;

    public /* synthetic */ C1415a(BuatKataSandiBaruActivity buatKataSandiBaruActivity, int i6) {
        this.f20566a = i6;
        this.f20567b = buatKataSandiBaruActivity;
    }

    public final Object invoke() {
        switch (this.f20566a) {
            case 0:
                BuatKataSandiBaruActivity buatKataSandiBaruActivity = this.f20567b;
                C0985c cVar = buatKataSandiBaruActivity.f17672C;
                if (cVar != null) {
                    cVar.f16542t.setBackground(e.e(buatKataSandiBaruActivity.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            case 1:
                BuatKataSandiBaruActivity buatKataSandiBaruActivity2 = this.f20567b;
                Z z9 = buatKataSandiBaruActivity2.f17673D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(buatKataSandiBaruActivity2.f(), z9, buatKataSandiBaruActivity2.e());
                    d a3 = u.a(j.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (j) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            case 2:
                BuatKataSandiBaruActivity buatKataSandiBaruActivity3 = this.f20567b;
                C0985c cVar2 = buatKataSandiBaruActivity3.f17672C;
                if (cVar2 != null) {
                    cVar2.f16542t.setBackground(e.e(buatKataSandiBaruActivity3.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            default:
                BuatKataSandiBaruActivity buatKataSandiBaruActivity4 = this.f20567b;
                C0985c cVar3 = buatKataSandiBaruActivity4.f17672C;
                if (cVar3 != null) {
                    cVar3.f16542t.setBackground(e.e(buatKataSandiBaruActivity4.getApplicationContext(), R.drawable.bg_primary_circle));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
        }
    }
}
