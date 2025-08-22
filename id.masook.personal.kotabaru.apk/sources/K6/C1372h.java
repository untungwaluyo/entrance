package k6;

import D8.a;
import H7.g;
import H7.r;
import V3.b;
import V7.l;
import android.content.Context;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import id.masook.masookpersonal.data.remote.responses.DataTokenAktivasi;
import id.masook.masookpersonal.ui.aktivasi.AktivasiAkunActivity;
import id.masook.masookpersonal.ui.aktivasi.AktivasiTokenActivity;
import kotlin.jvm.internal.k;

/* renamed from: k6.h  reason: case insensitive filesystem */
public final /* synthetic */ class C1372h implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20259a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AktivasiTokenActivity f20260b;

    public /* synthetic */ C1372h(AktivasiTokenActivity aktivasiTokenActivity, int i6) {
        this.f20259a = i6;
        this.f20260b = aktivasiTokenActivity;
    }

    public final Object invoke(Object obj) {
        r rVar = r.f2055a;
        AktivasiTokenActivity aktivasiTokenActivity = this.f20260b;
        switch (this.f20259a) {
            case 0:
                String str = (String) obj;
                a aVar = aktivasiTokenActivity.f17658C;
                if (aVar != null) {
                    ((CircularProgressButton) aVar.f672d).c(new C1371g(aktivasiTokenActivity, 1));
                    k.c(str);
                    if (!d8.l.N(str)) {
                        Context applicationContext = aktivasiTokenActivity.getApplicationContext();
                        k.e(applicationContext, "getApplicationContext(...)");
                        W6.a.g(applicationContext, str);
                    }
                    return rVar;
                }
                k.m("binding");
                throw null;
            default:
                DataTokenAktivasi dataTokenAktivasi = (DataTokenAktivasi) obj;
                a aVar2 = aktivasiTokenActivity.f17658C;
                if (aVar2 != null) {
                    ((CircularProgressButton) aVar2.f672d).c(new C1371g(aktivasiTokenActivity, 2));
                    if (dataTokenAktivasi != null) {
                        aktivasiTokenActivity.startActivity(b.f(aktivasiTokenActivity, AktivasiAkunActivity.class, new g[]{new g("tokenAktivasi", dataTokenAktivasi.getToken())}));
                    }
                    return rVar;
                }
                k.m("binding");
                throw null;
        }
    }
}
