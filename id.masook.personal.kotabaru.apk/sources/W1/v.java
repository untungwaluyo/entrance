package W1;

import a2.C0261c;
import d2.m;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

public final class v implements i {

    /* renamed from: a  reason: collision with root package name */
    public final Set f6194a = Collections.newSetFromMap(new WeakHashMap());

    public final void a() {
        Iterator it = m.e(this.f6194a).iterator();
        while (it.hasNext()) {
            ((C0261c) it.next()).a();
        }
    }

    public final void c() {
        Iterator it = m.e(this.f6194a).iterator();
        while (it.hasNext()) {
            ((C0261c) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = m.e(this.f6194a).iterator();
        while (it.hasNext()) {
            ((C0261c) it.next()).d();
        }
    }
}
