package H6;

import android.view.View;
import e7.e;
import h0.C1015a;
import id.masook.masookpersonal.ui.enrollUser.Enroll2DActivity;
import java.io.File;
import kotlin.jvm.internal.k;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2022a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Enroll2DActivity f2023b;

    public /* synthetic */ i(Enroll2DActivity enroll2DActivity, int i6) {
        this.f2022a = i6;
        this.f2023b = enroll2DActivity;
    }

    public final void onClick(View view) {
        Enroll2DActivity enroll2DActivity = this.f2023b;
        switch (this.f2022a) {
            case 0:
                e eVar = enroll2DActivity.f17804I;
                if (eVar != null) {
                    C1015a d9 = eVar.d();
                    File file = enroll2DActivity.f17805J;
                    if (file != null) {
                        d9.i(file);
                        C1015a.j(d9).d0(new j(enroll2DActivity, 4));
                        return;
                    }
                    k.m("dest");
                    throw null;
                }
                k.m("fotoapparat");
                throw null;
            default:
                int i6 = Enroll2DActivity.f17796L;
                enroll2DActivity.s();
                return;
        }
    }
}
