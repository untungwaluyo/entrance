package N6;

import H7.g;
import V3.b;
import V7.l;
import W6.a;
import android.content.Context;
import android.content.Intent;
import id.masook.masookpersonal.data.remote.models.Konfigurasi;
import id.masook.masookpersonal.data.remote.models.User;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.masookpersonal.ui.webview.WebviewActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final /* synthetic */ class r implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f4355a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f4356b;

    public /* synthetic */ r(s sVar, boolean z9) {
        this.f4355a = sVar;
        this.f4356b = z9;
    }

    public final Object invoke(Object obj) {
        User i6;
        Konfigurasi konfigurasi;
        Integer num = (Integer) obj;
        s sVar = this.f4355a;
        sVar.P().getWindow().clearFlags(16);
        if (num != null && num.intValue() == 200) {
            Context applicationContext = sVar.R().getApplicationContext();
            k.e(applicationContext, "getApplicationContext(...)");
            String r7 = sVar.r(R.string.successTambahAktivitas);
            k.e(r7, "getString(...)");
            a.j(applicationContext, r7);
            if (sVar.h0().g() != null) {
                sVar.h0().v("tambahAktivitasFragment");
                sVar.Y(new Intent(sVar.P(), WebviewActivity.class));
                sVar.P().finish();
            } else {
                Class<MainActivity> cls = MainActivity.class;
                if (this.f4356b || !((i6 = sVar.h0().i()) == null || (konfigurasi = i6.getKonfigurasi()) == null || !konfigurasi.isRadius())) {
                    Intent f9 = b.f(sVar.P(), cls, new g[]{new g("internetAvailability", Boolean.valueOf(sVar.f4361F0))});
                    f9.addFlags(32768);
                    f9.addFlags(268435456);
                    sVar.Y(f9);
                } else {
                    Intent f10 = b.f(sVar.P(), cls, new g[]{new g("internetAvailability", Boolean.valueOf(sVar.f4361F0)), new g("openPage", "historyPage")});
                    f10.addFlags(32768);
                    f10.addFlags(268435456);
                    sVar.Y(f10);
                }
            }
        }
        return H7.r.f2055a;
    }
}
