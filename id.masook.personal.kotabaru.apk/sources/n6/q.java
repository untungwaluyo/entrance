package N6;

import D8.a;
import H7.g;
import H7.r;
import V3.b;
import V7.l;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import id.masook.masookpersonal.ui.MainActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final /* synthetic */ class q implements l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4353a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f4354b;

    public /* synthetic */ q(s sVar, int i6) {
        this.f4353a = i6;
        this.f4354b = sVar;
    }

    public final Object invoke(Object obj) {
        String str;
        r rVar = r.f2055a;
        s sVar = this.f4354b;
        switch (this.f4353a) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    a aVar = sVar.f4358C0;
                    k.c(aVar);
                    ((ProgressBar) aVar.f670b).setVisibility(0);
                } else {
                    a aVar2 = sVar.f4358C0;
                    k.c(aVar2);
                    ((ProgressBar) aVar2.f670b).setVisibility(8);
                }
                return rVar;
            case 1:
                Long l5 = (Long) obj;
                sVar.P().getWindow().clearFlags(16);
                if (l5 != null) {
                    Context R4 = sVar.R();
                    String r7 = sVar.r(R.string.successTambahAktivitas);
                    k.e(r7, "getString(...)");
                    W6.a.j(R4, r7);
                    FragmentActivity l7 = sVar.l();
                    if (l7 != null) {
                        str = l7.getClass().getSimpleName();
                    } else {
                        str = null;
                    }
                    Class<MainActivity> cls = MainActivity.class;
                    if (k.a(str, "ManualAbsensiActivity")) {
                        Intent f9 = b.f(sVar.P(), cls, new g[]{new g("internetAvailability", Boolean.valueOf(sVar.f4361F0)), new g("openPage", "uploadPage")});
                        f9.addFlags(32768);
                        f9.addFlags(268435456);
                        sVar.Y(f9);
                    } else {
                        Intent f10 = b.f(sVar.P(), cls, new g[]{new g("internetAvailability", Boolean.valueOf(sVar.f4361F0)), new g("openPage", "historyPage")});
                        f10.addFlags(32768);
                        f10.addFlags(268435456);
                        sVar.Y(f10);
                    }
                    Dialog dialog = sVar.v0;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                } else {
                    W6.a.g(sVar.R(), "GAGAL");
                    Dialog dialog2 = sVar.v0;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                    }
                }
                return rVar;
            default:
                String str2 = (String) obj;
                sVar.P().getWindow().clearFlags(16);
                k.c(str2);
                if (str2.length() > 0) {
                    W6.a.g(sVar.R(), str2);
                }
                return rVar;
        }
    }
}
