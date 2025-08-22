package B6;

import D6.c;
import F6.e;
import android.view.View;
import id.masook.masookpersonal.ui.cuti.riwayat.cuti.RiwayatCutiActivity;
import java.util.HashMap;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f425a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RiwayatCutiActivity f426b;

    public /* synthetic */ d(RiwayatCutiActivity riwayatCutiActivity, int i6) {
        this.f425a = i6;
        this.f426b = riwayatCutiActivity;
    }

    public final void onClick(View view) {
        RiwayatCutiActivity riwayatCutiActivity = this.f426b;
        switch (this.f425a) {
            case 0:
                int i6 = RiwayatCutiActivity.f17763M;
                riwayatCutiActivity.onBackPressed();
                return;
            case 1:
                riwayatCutiActivity.f17768F = 0;
                new c().f0(riwayatCutiActivity.n(), c.class.getSimpleName());
                return;
            case 2:
                int i9 = RiwayatCutiActivity.f17763M;
                new E6.c().f0(riwayatCutiActivity.n(), E6.c.class.getSimpleName());
                return;
            case 3:
                int i10 = RiwayatCutiActivity.f17763M;
                new e().f0(riwayatCutiActivity.n(), e.class.getSimpleName());
                return;
            default:
                int i11 = RiwayatCutiActivity.f17763M;
                riwayatCutiActivity.t().s(new HashMap());
                L8.d b9 = L8.d.b();
                new HashMap();
                b9.e(new Object());
                return;
        }
    }
}
