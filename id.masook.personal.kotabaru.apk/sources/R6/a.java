package R6;

import I2.C0075g;
import android.view.View;
import android.widget.ProgressBar;
import id.masook.masookpersonal.ui.presensi.selectLocation.SelectLocActivity;
import kotlin.jvm.internal.k;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5055a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SelectLocActivity f5056b;

    public /* synthetic */ a(SelectLocActivity selectLocActivity, int i6) {
        this.f5055a = i6;
        this.f5056b = selectLocActivity;
    }

    public final void onClick(View view) {
        SelectLocActivity selectLocActivity = this.f5056b;
        switch (this.f5055a) {
            case 0:
                int i6 = SelectLocActivity.f17917M;
                try {
                    C0075g gVar = selectLocActivity.f17919C;
                    if (gVar != null) {
                        ((ProgressBar) gVar.f2502d).setVisibility(0);
                        selectLocActivity.s().b(selectLocActivity);
                        selectLocActivity.w();
                        return;
                    }
                    k.m("binding");
                    throw null;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            default:
                int i9 = SelectLocActivity.f17917M;
                try {
                    selectLocActivity.onBackPressed();
                    return;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
        }
    }
}
