package F2;

import I2.D;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import s0.C1705m;

public class i extends C1705m {

    /* renamed from: A0  reason: collision with root package name */
    public AlertDialog f1153A0;

    /* renamed from: B0  reason: collision with root package name */
    public DialogInterface.OnCancelListener f1154B0;

    /* renamed from: C0  reason: collision with root package name */
    public AlertDialog f1155C0;

    public final Dialog b0() {
        AlertDialog alertDialog = this.f1153A0;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.f23050r0 = false;
        if (this.f1155C0 == null) {
            Context n5 = n();
            D.g(n5);
            this.f1155C0 = new AlertDialog.Builder(n5).create();
        }
        return this.f1155C0;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f1154B0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
