package p6;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import io.sentry.android.core.Z;

/* renamed from: p6.b  reason: case insensitive filesystem */
public final /* synthetic */ class C1590b implements DialogInterface.OnShowListener {
    public final void onShow(DialogInterface dialogInterface) {
        new Handler(Looper.getMainLooper()).postDelayed(new Z(dialogInterface, 18), 0);
    }
}
