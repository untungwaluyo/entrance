package L1;

import J1.n;
import J1.z;
import d2.j;

public final class e extends j {

    /* renamed from: d  reason: collision with root package name */
    public n f3694d;

    public final int b(Object obj) {
        z zVar = (z) obj;
        if (zVar == null) {
            return 1;
        }
        return zVar.c();
    }

    public final void c(Object obj, Object obj2) {
        H1.e eVar = (H1.e) obj;
        z zVar = (z) obj2;
        n nVar = this.f3694d;
        if (nVar != null && zVar != null) {
            nVar.f3044e.f(zVar, true);
        }
    }

    public final void f(int i6) {
        long j;
        if (i6 >= 40) {
            e(0);
        } else if (i6 >= 20 || i6 == 15) {
            synchronized (this) {
                j = this.f15665a;
            }
            e(j / 2);
        }
    }
}
