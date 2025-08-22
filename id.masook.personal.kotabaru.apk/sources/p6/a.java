package P6;

import H7.g;
import L8.d;
import V3.b;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import id.masook.masookpersonal.ui.presensi.presensiManual.ManualAbsensiActivity;
import java.util.Timer;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4596a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f4597b;

    public /* synthetic */ a(b bVar, int i6) {
        this.f4596a = i6;
        this.f4597b = bVar;
    }

    public final void onClick(View view) {
        Double d9;
        Double d10;
        Boolean bool;
        b bVar = this.f4597b;
        switch (this.f4596a) {
            case 0:
                Timer timer = bVar.f4601E0;
                if (timer != null) {
                    timer.cancel();
                }
                Dialog dialog = bVar.v0;
                if (dialog != null) {
                    dialog.dismiss();
                }
                FragmentActivity P9 = bVar.P();
                FragmentActivity P10 = bVar.P();
                g gVar = new g("dariGagal3xScan", "ScanAbsenUserActivity");
                Bundle bundle = bVar.f23095g;
                String str = null;
                if (bundle != null) {
                    d9 = Double.valueOf(bundle.getDouble("latitude"));
                } else {
                    d9 = null;
                }
                g gVar2 = new g("latitude", d9);
                Bundle bundle2 = bVar.f23095g;
                if (bundle2 != null) {
                    d10 = Double.valueOf(bundle2.getDouble("longitude"));
                } else {
                    d10 = null;
                }
                g gVar3 = new g("longitude", d10);
                Bundle bundle3 = bVar.f23095g;
                if (bundle3 != null) {
                    bool = Boolean.valueOf(bundle3.getBoolean("internetAvailability"));
                } else {
                    bool = null;
                }
                g gVar4 = new g("internetAvailability", bool);
                Bundle bundle4 = bVar.f23095g;
                if (bundle4 != null) {
                    str = bundle4.getString("tipePresensiTerpilih");
                }
                P9.startActivity(b.f(P10, ManualAbsensiActivity.class, new g[]{gVar, gVar2, gVar3, gVar4, new g("tipePresensiTerpilih", str)}));
                return;
            default:
                Timer timer2 = bVar.f4601E0;
                if (timer2 != null) {
                    timer2.cancel();
                }
                Dialog dialog2 = bVar.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
                d.b().e(new Object());
                return;
        }
    }
}
