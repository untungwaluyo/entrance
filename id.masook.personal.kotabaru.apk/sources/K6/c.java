package K6;

import M5.b;
import S4.n;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.view.View;
import id.masook.masookpersonal.data.remote.models.Organisasi;
import l1.C1393f;
import n6.C1465r;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3584a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f3585b;

    public /* synthetic */ c(f fVar, int i6) {
        this.f3584a = i6;
        this.f3585b = fVar;
    }

    public final void onClick(View view) {
        switch (this.f3584a) {
            case 0:
                Dialog dialog = this.f3585b.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            default:
                f fVar = this.f3585b;
                Organisasi organisasi = fVar.f3597I0;
                if (organisasi != null) {
                    try {
                        if (C1393f.v(fVar.P())) {
                            fVar.g0().t(C1393f.m(fVar.P()));
                            b g0 = fVar.g0();
                            String f9 = new n().f(organisasi);
                            SharedPreferences.Editor edit = g0.f4130c.edit();
                            edit.putString("organisasi", f9);
                            edit.apply();
                            ((C1465r) fVar.f3595G0.getValue()).g(String.valueOf(organisasi.getOrganisasiKode()));
                            return;
                        }
                        return;
                    } catch (Exception e9) {
                        e9.printStackTrace();
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
