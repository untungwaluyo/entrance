package s0;

import android.view.View;

/* renamed from: s0.o  reason: case insensitive filesystem */
public final class C1707o extends u {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1709q f23058a;

    public C1707o(C1709q qVar) {
        this.f23058a = qVar;
    }

    public final View c(int i6) {
        C1709q qVar = this.f23058a;
        View view = qVar.f23076G;
        if (view != null) {
            return view.findViewById(i6);
        }
        throw new IllegalStateException("Fragment " + qVar + " does not have a view");
    }

    public final boolean d() {
        if (this.f23058a.f23076G != null) {
            return true;
        }
        return false;
    }
}
