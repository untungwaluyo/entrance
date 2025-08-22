package O6;

import android.view.View;
import e7.e;
import h0.C1015a;
import id.masook.masookpersonal.ui.presensi.presensi2D.Presensi2DActivity;
import java.io.File;
import kotlin.jvm.internal.k;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4517a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Presensi2DActivity f4518b;

    public /* synthetic */ c(Presensi2DActivity presensi2DActivity, int i6) {
        this.f4517a = i6;
        this.f4518b = presensi2DActivity;
    }

    public final void onClick(View view) {
        Presensi2DActivity presensi2DActivity = this.f4518b;
        switch (this.f4517a) {
            case 0:
                e eVar = presensi2DActivity.f17861L;
                if (eVar != null) {
                    C1015a d9 = eVar.d();
                    File file = presensi2DActivity.f17862M;
                    if (file != null) {
                        d9.i(file);
                        C1015a.j(d9).d0(new b(presensi2DActivity, 10));
                        return;
                    }
                    k.m("dest");
                    throw null;
                }
                k.m("fotoapparat");
                throw null;
            default:
                int i6 = Presensi2DActivity.f17850p0;
                presensi2DActivity.v();
                return;
        }
    }
}
