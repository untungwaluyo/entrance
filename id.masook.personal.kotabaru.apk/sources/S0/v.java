package s0;

import android.view.View;
import android.view.ViewGroup;

public final class v implements View.OnAttachStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ K f23125a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w f23126b;

    public v(w wVar, K k2) {
        this.f23126b = wVar;
        this.f23125a = k2;
    }

    public final void onViewAttachedToWindow(View view) {
        K k2 = this.f23125a;
        k2.k();
        C1700h.f((ViewGroup) k2.f22961c.f23076G.getParent(), this.f23126b.f23127a.F()).e();
    }

    public final void onViewDetachedFromWindow(View view) {
    }
}
