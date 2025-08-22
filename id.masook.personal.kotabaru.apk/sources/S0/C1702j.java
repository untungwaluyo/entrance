package s0;

import android.app.Dialog;
import android.content.DialogInterface;

/* renamed from: s0.j  reason: case insensitive filesystem */
public final class C1702j implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1705m f23039a;

    public C1702j(C1705m mVar) {
        this.f23039a = mVar;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        C1705m mVar = this.f23039a;
        Dialog dialog = mVar.v0;
        if (dialog != null) {
            mVar.onDismiss(dialog);
        }
    }
}
