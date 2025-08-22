package k6;

import H7.r;
import K.e;
import V7.a;
import androidx.lifecycle.Z;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import id.masook.masookpersonal.ui.aktivasi.AktivasiTokenActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;

/* renamed from: k6.g  reason: case insensitive filesystem */
public final /* synthetic */ class C1371g implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20257a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AktivasiTokenActivity f20258b;

    public /* synthetic */ C1371g(AktivasiTokenActivity aktivasiTokenActivity, int i6) {
        this.f20257a = i6;
        this.f20258b = aktivasiTokenActivity;
    }

    public final Object invoke() {
        switch (this.f20257a) {
            case 0:
                AktivasiTokenActivity aktivasiTokenActivity = this.f20258b;
                Z z9 = aktivasiTokenActivity.f17659D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(aktivasiTokenActivity.f(), z9, aktivasiTokenActivity.e());
                    d a3 = u.a(C1370f.class);
                    String c9 = a3.c();
                    if (c9 != null) {
                        return (C1370f) bVar.m(a3, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(c9));
                    }
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                k.m("viewModelFactory");
                throw null;
            case 1:
                AktivasiTokenActivity aktivasiTokenActivity2 = this.f20258b;
                D8.a aVar = aktivasiTokenActivity2.f17658C;
                if (aVar != null) {
                    ((CircularProgressButton) aVar.f672d).setBackground(e.e(aktivasiTokenActivity2.getApplicationContext(), R.drawable.bg_primary_rounded_fill));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            default:
                AktivasiTokenActivity aktivasiTokenActivity3 = this.f20258b;
                D8.a aVar2 = aktivasiTokenActivity3.f17658C;
                if (aVar2 != null) {
                    ((CircularProgressButton) aVar2.f672d).setBackground(e.e(aktivasiTokenActivity3.getApplicationContext(), R.drawable.bg_primary_rounded_fill));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
        }
    }
}
