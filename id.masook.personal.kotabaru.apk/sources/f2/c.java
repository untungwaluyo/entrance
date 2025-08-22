package F2;

import I2.D;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

public class c extends DialogFragment {

    /* renamed from: a  reason: collision with root package name */
    public AlertDialog f1135a;

    /* renamed from: b  reason: collision with root package name */
    public DialogInterface.OnCancelListener f1136b;

    /* renamed from: c  reason: collision with root package name */
    public AlertDialog f1137c;

    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f1136b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        AlertDialog alertDialog = this.f1135a;
        if (alertDialog != null) {
            return alertDialog;
        }
        setShowsDialog(false);
        if (this.f1137c == null) {
            Activity activity = getActivity();
            D.g(activity);
            this.f1137c = new AlertDialog.Builder(activity).create();
        }
        return this.f1137c;
    }
}
