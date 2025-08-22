package I0;

import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.jvm.internal.k;

public final class r0 extends C0051h {

    /* renamed from: b  reason: collision with root package name */
    public final C0057n f2397b;

    /* renamed from: c  reason: collision with root package name */
    public final WeakReference f2398c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r0(C0057n nVar, T t2) {
        super(t2.f2307a);
        k.f(t2, "delegate");
        this.f2397b = nVar;
        this.f2398c = new WeakReference(t2);
    }

    public final void a(Set set) {
        k.f(set, "tables");
        C0051h hVar = (C0051h) this.f2398c.get();
        if (hVar == null) {
            this.f2397b.d(this);
        } else {
            hVar.a(set);
        }
    }
}
