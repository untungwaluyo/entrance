package r6;

import android.app.Dialog;
import android.view.View;

/* renamed from: r6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1675a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22872a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1676b f22873b;

    public /* synthetic */ C1675a(C1676b bVar, int i6) {
        this.f22872a = i6;
        this.f22873b = bVar;
    }

    public final void onClick(View view) {
        switch (this.f22872a) {
            case 0:
                Dialog dialog = this.f22873b.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            default:
                Dialog dialog2 = this.f22873b.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
        }
    }
}
