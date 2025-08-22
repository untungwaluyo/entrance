package o;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import i.C1080g;

public final class l implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, v {

    /* renamed from: a  reason: collision with root package name */
    public C f21080a;

    /* renamed from: b  reason: collision with root package name */
    public C1080g f21081b;

    /* renamed from: c  reason: collision with root package name */
    public g f21082c;

    public final void b(k kVar, boolean z9) {
        C1080g gVar;
        if ((z9 || kVar == this.f21080a) && (gVar = this.f21081b) != null) {
            gVar.dismiss();
        }
    }

    public final boolean i(k kVar) {
        return false;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        g gVar = this.f21082c;
        if (gVar.f21050f == null) {
            gVar.f21050f = new f(gVar);
        }
        this.f21080a.q(gVar.f21050f.getItem(i6), (w) null, 0);
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f21082c.b(this.f21080a, true);
    }

    public final boolean onKey(DialogInterface dialogInterface, int i6, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        C c9 = this.f21080a;
        if (i6 == 82 || i6 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f21081b.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f21081b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                c9.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return c9.performShortcut(i6, keyEvent, 0);
    }
}
