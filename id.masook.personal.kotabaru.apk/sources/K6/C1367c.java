package k6;

import H7.r;
import K.e;
import V7.a;
import androidx.lifecycle.Z;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import g6.C0981a;
import id.masook.masookpersonal.ui.aktivasi.AktivasiAkunActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;
import q4.C1613b;

/* renamed from: k6.c  reason: case insensitive filesystem */
public final /* synthetic */ class C1367c implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20238a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AktivasiAkunActivity f20239b;

    public /* synthetic */ C1367c(AktivasiAkunActivity aktivasiAkunActivity, int i6) {
        this.f20238a = i6;
        this.f20239b = aktivasiAkunActivity;
    }

    public final Object invoke() {
        switch (this.f20238a) {
            case 0:
                AktivasiAkunActivity aktivasiAkunActivity = this.f20239b;
                Z z9 = aktivasiAkunActivity.f17653D;
                if (z9 != null) {
                    C1613b bVar = new C1613b(aktivasiAkunActivity.f(), z9, aktivasiAkunActivity.e());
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
                AktivasiAkunActivity aktivasiAkunActivity2 = this.f20239b;
                C0981a aVar = aktivasiAkunActivity2.f17652C;
                if (aVar != null) {
                    ((CircularProgressButton) aVar.f16518f).setBackground(e.e(aktivasiAkunActivity2.getApplicationContext(), R.drawable.bg_primary_rounded_fill));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            default:
                AktivasiAkunActivity aktivasiAkunActivity3 = this.f20239b;
                C0981a aVar2 = aktivasiAkunActivity3.f17652C;
                if (aVar2 != null) {
                    ((CircularProgressButton) aVar2.f16518f).setBackground(e.e(aktivasiAkunActivity3.getApplicationContext(), R.drawable.bg_primary_rounded_fill));
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
        }
    }
}
