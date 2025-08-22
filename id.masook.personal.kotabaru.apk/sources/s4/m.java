package S4;

import V4.C0241x;
import a5.C0263a;
import a5.b;

public class m extends C0241x {

    /* renamed from: a  reason: collision with root package name */
    public B f5295a = null;

    public final Object b(C0263a aVar) {
        B b9 = this.f5295a;
        if (b9 != null) {
            return b9.b(aVar);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    public final void c(b bVar, Object obj) {
        B b9 = this.f5295a;
        if (b9 != null) {
            b9.c(bVar, obj);
            return;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    public final B d() {
        B b9 = this.f5295a;
        if (b9 != null) {
            return b9;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }
}
