package W6;

import android.app.Dialog;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f6271a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Dialog f6272b;

    public /* synthetic */ g(boolean z9, Dialog dialog) {
        this.f6271a = z9;
        this.f6272b = dialog;
    }

    public final void run() {
        boolean z9 = this.f6271a;
        Dialog dialog = this.f6272b;
        if (z9) {
            if (!dialog.isShowing()) {
                dialog.show();
            }
        } else if (dialog.isShowing()) {
            dialog.dismiss();
        }
    }
}
