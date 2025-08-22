package I6;

import L8.d;
import android.app.Dialog;
import android.view.View;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2722a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f2723b;

    public /* synthetic */ h(i iVar, int i6) {
        this.f2722a = i6;
        this.f2723b = iVar;
    }

    public final void onClick(View view) {
        switch (this.f2722a) {
            case 0:
                d.b().e(new Object());
                Dialog dialog = this.f2723b.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            default:
                Dialog dialog2 = this.f2723b.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
        }
    }
}
