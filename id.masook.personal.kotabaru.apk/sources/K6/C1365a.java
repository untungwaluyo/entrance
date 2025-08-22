package k6;

import H7.r;
import V7.l;
import W6.a;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import g6.C0981a;
import id.masook.masookpersonal.data.remote.responses.DataAktivasiUser;
import id.masook.masookpersonal.ui.aktivasi.AktivasiAkunActivity;
import kotlin.jvm.internal.k;

/* renamed from: k6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1365a implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20234a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AktivasiAkunActivity f20235b;

    public /* synthetic */ C1365a(AktivasiAkunActivity aktivasiAkunActivity, int i6) {
        this.f20234a = i6;
        this.f20235b = aktivasiAkunActivity;
    }

    public final Object invoke(Object obj) {
        switch (this.f20234a) {
            case 0:
                String str = (String) obj;
                AktivasiAkunActivity aktivasiAkunActivity = this.f20235b;
                C0981a aVar = aktivasiAkunActivity.f17652C;
                if (aVar != null) {
                    ((CircularProgressButton) aVar.f16518f).c(new C1367c(aktivasiAkunActivity, 2));
                    k.c(str);
                    if (!d8.l.N(str)) {
                        Context applicationContext = aktivasiAkunActivity.getApplicationContext();
                        k.e(applicationContext, "getApplicationContext(...)");
                        a.g(applicationContext, str);
                    }
                    return r.f2055a;
                }
                k.m("binding");
                throw null;
            default:
                DataAktivasiUser dataAktivasiUser = (DataAktivasiUser) obj;
                AktivasiAkunActivity aktivasiAkunActivity2 = this.f20235b;
                C0981a aVar2 = aktivasiAkunActivity2.f17652C;
                if (aVar2 != null) {
                    ((CircularProgressButton) aVar2.f16518f).c(new C1367c(aktivasiAkunActivity2, 1));
                    C0981a aVar3 = aktivasiAkunActivity2.f17652C;
                    if (aVar3 != null) {
                        ((ConstraintLayout) aVar3.f16514b).animate().alpha(0.0f).setDuration(600);
                        C0981a aVar4 = aktivasiAkunActivity2.f17652C;
                        if (aVar4 != null) {
                            ((ConstraintLayout) aVar4.f16519g).animate().alpha(1.0f).setDuration(600);
                            return r.f2055a;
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
    }
}
