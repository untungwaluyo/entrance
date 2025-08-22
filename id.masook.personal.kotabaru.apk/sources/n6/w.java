package n6;

import L8.d;
import android.app.Dialog;
import android.view.View;

public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f20948a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y f20949b;

    public /* synthetic */ w(y yVar, int i6) {
        this.f20948a = i6;
        this.f20949b = yVar;
    }

    public final void onClick(View view) {
        switch (this.f20948a) {
            case 0:
                Dialog dialog = this.f20949b.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            default:
                d.b().e(new Object());
                Dialog dialog2 = this.f20949b.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
        }
    }
}
