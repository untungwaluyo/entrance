package s0;

import android.app.Dialog;
import android.view.View;

/* renamed from: s0.l  reason: case insensitive filesystem */
public final class C1704l extends u {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1707o f23041a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1705m f23042b;

    public C1704l(C1705m mVar, C1707o oVar) {
        this.f23042b = mVar;
        this.f23041a = oVar;
    }

    public final View c(int i6) {
        C1707o oVar = this.f23041a;
        if (oVar.d()) {
            return oVar.c(i6);
        }
        Dialog dialog = this.f23042b.v0;
        if (dialog != null) {
            return dialog.findViewById(i6);
        }
        return null;
    }

    public final boolean d() {
        if (this.f23041a.d() || this.f23042b.z0) {
            return true;
        }
        return false;
    }
}
