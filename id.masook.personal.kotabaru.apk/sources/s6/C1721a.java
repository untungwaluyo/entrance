package s6;

import android.app.Dialog;
import android.support.v4.media.session.i;
import android.view.View;

/* renamed from: s6.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1721a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23219a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1722b f23220b;

    public /* synthetic */ C1721a(C1722b bVar, int i6) {
        this.f23219a = i6;
        this.f23220b = bVar;
    }

    public final void onClick(View view) {
        switch (this.f23219a) {
            case 0:
                Dialog dialog = this.f23220b.v0;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            case 1:
                Dialog dialog2 = this.f23220b.v0;
                if (dialog2 != null) {
                    dialog2.dismiss();
                    return;
                }
                return;
            default:
                C1722b bVar = this.f23220b;
                i.e(bVar.R(), bVar.f23228I0);
                return;
        }
    }
}
