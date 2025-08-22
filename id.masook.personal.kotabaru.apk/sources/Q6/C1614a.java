package q6;

import H7.g;
import V3.b;
import android.app.Dialog;
import android.view.View;
import id.masook.masookpersonal.ui.enrollUser.Enroll2DActivity;

/* renamed from: q6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1614a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22365a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1615b f22366b;

    public /* synthetic */ C1614a(C1615b bVar, int i6) {
        this.f22365a = i6;
        this.f22366b = bVar;
    }

    public final void onClick(View view) {
        switch (this.f22365a) {
            case 0:
                Dialog dialog = this.f22366b.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            case 1:
                Dialog dialog2 = this.f22366b.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
            default:
                C1615b bVar = this.f22366b;
                Dialog dialog3 = bVar.v0;
                if (dialog3 != null) {
                    dialog3.dismiss();
                }
                bVar.Y(b.f(bVar.P(), Enroll2DActivity.class, new g[0]));
                return;
        }
    }
}
