package C4;

import D4.b;
import f3.C0933j;

public final class h implements k {

    /* renamed from: a  reason: collision with root package name */
    public final l f580a;

    /* renamed from: b  reason: collision with root package name */
    public final C0933j f581b;

    public h(l lVar, C0933j jVar) {
        this.f580a = lVar;
        this.f581b = jVar;
    }

    public final boolean a(b bVar) {
        if (bVar.f632b != 4 || this.f580a.a(bVar)) {
            return false;
        }
        String str = bVar.f633c;
        if (str != null) {
            this.f581b.a(new a(bVar.f635e, bVar.f636f, str));
            return true;
        }
        throw new NullPointerException("Null token");
    }

    public final boolean b(Exception exc) {
        this.f581b.b(exc);
        return true;
    }
}
