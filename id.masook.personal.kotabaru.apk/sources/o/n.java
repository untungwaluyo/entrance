package o;

import android.view.ActionProvider;
import io.sentry.C1261v1;

public final class n implements ActionProvider.VisibilityListener {

    /* renamed from: a  reason: collision with root package name */
    public C1261v1 f21110a;

    /* renamed from: b  reason: collision with root package name */
    public final ActionProvider f21111b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ r f21112c;

    public n(r rVar, ActionProvider actionProvider) {
        this.f21112c = rVar;
        this.f21111b = actionProvider;
    }

    public final void onActionProviderVisibilityChanged(boolean z9) {
        C1261v1 v1Var = this.f21110a;
        if (v1Var != null) {
            k kVar = ((m) v1Var.f19476a).f21098n;
            kVar.f21065h = true;
            kVar.p(true);
        }
    }
}
