package C4;

import D4.b;
import f3.C0933j;

public final class i implements k {

    /* renamed from: a  reason: collision with root package name */
    public final C0933j f582a;

    public i(C0933j jVar) {
        this.f582a = jVar;
    }

    public final boolean a(b bVar) {
        int i6 = bVar.f632b;
        if (i6 != 3 && i6 != 4 && i6 != 5) {
            return false;
        }
        this.f582a.c(bVar.f631a);
        return true;
    }

    public final boolean b(Exception exc) {
        return false;
    }
}
