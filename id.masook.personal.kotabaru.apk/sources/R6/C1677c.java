package r6;

import android.app.Dialog;
import android.view.View;

/* renamed from: r6.c  reason: case insensitive filesystem */
public final /* synthetic */ class C1677c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22876a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1678d f22877b;

    public /* synthetic */ C1677c(C1678d dVar, int i6) {
        this.f22876a = i6;
        this.f22877b = dVar;
    }

    public final void onClick(View view) {
        switch (this.f22876a) {
            case 0:
                Dialog dialog = this.f22877b.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            default:
                Dialog dialog2 = this.f22877b.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
        }
    }
}
