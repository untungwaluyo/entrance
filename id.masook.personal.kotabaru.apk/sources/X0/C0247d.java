package X0;

import O2.a;
import android.view.ViewGroup;

/* renamed from: X0.d  reason: case insensitive filesystem */
public final class C0247d extends o {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6302a = false;

    /* renamed from: b  reason: collision with root package name */
    public final ViewGroup f6303b;

    public C0247d(ViewGroup viewGroup) {
        this.f6303b = viewGroup;
    }

    public final void a(n nVar) {
        a.l(this.f6303b, false);
        this.f6302a = true;
    }

    public final void d() {
        a.l(this.f6303b, false);
    }

    public final void e() {
        a.l(this.f6303b, true);
    }

    public final void g(n nVar) {
        if (!this.f6302a) {
            a.l(this.f6303b, false);
        }
        nVar.z(this);
    }
}
