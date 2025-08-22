package I6;

import a1.C0254a;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import s0.C1689E;
import s0.C1693a;
import s0.C1709q;
import s0.L;

public final class B extends C0254a {

    /* renamed from: b  reason: collision with root package name */
    public final C1689E f2698b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2699c;

    /* renamed from: d  reason: collision with root package name */
    public C1693a f2700d = null;

    /* renamed from: e  reason: collision with root package name */
    public C1709q f2701e = null;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2702f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f2703g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f2704h;

    public B(C1689E e9) {
        this.f2698b = e9;
        this.f2699c = 1;
        this.f2703g = new ArrayList();
        this.f2704h = new ArrayList();
    }

    public final void a(C1709q qVar) {
        if (this.f2700d == null) {
            C1689E e9 = this.f2698b;
            e9.getClass();
            this.f2700d = new C1693a(e9);
        }
        C1693a aVar = this.f2700d;
        aVar.getClass();
        C1689E e10 = qVar.f23106s;
        if (e10 == null || e10 == aVar.f23003p) {
            aVar.b(new L(6, qVar));
            if (qVar.equals(this.f2701e)) {
                this.f2701e = null;
                return;
            }
            return;
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + qVar.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: finally extract failed */
    public final void b() {
        C1693a aVar = this.f2700d;
        if (aVar != null) {
            if (!this.f2702f) {
                try {
                    this.f2702f = true;
                    if (!aVar.f22995g) {
                        aVar.f23003p.z(aVar, true);
                        this.f2702f = false;
                    } else {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                } catch (Throwable th) {
                    this.f2702f = false;
                    throw th;
                }
            }
            this.f2700d = null;
        }
    }

    public final void d(ViewPager viewPager) {
        if (viewPager.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }

    public final void e(C1709q qVar, String str) {
        this.f2703g.add(qVar);
        this.f2704h.add(str);
    }
}
