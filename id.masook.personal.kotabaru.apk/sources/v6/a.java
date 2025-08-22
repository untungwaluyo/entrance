package V6;

import android.app.Dialog;
import android.view.View;
import id.masook.masookpersonal.ui.webview.WebviewActivity;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6142a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Dialog f6143b;

    public /* synthetic */ a(Dialog dialog, int i6) {
        this.f6142a = i6;
        this.f6143b = dialog;
    }

    public final void onClick(View view) {
        Dialog dialog = this.f6143b;
        switch (this.f6142a) {
            case 0:
                int i6 = WebviewActivity.f17939J;
                dialog.dismiss();
                return;
            case 1:
                int i9 = WebviewActivity.f17939J;
                dialog.dismiss();
                return;
            case 2:
                dialog.dismiss();
                return;
            default:
                dialog.dismiss();
                return;
        }
    }
}
