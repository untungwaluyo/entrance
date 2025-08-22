package s0;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: s0.i  reason: case insensitive filesystem */
public final class C1701i implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1705m f23038a;

    public C1701i(C1705m mVar) {
        this.f23038a = mVar;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        C1705m mVar = this.f23038a;
        Dialog dialog = mVar.v0;
        if (dialog != null) {
            mVar.onCancel(dialog);
        }
    }
}
