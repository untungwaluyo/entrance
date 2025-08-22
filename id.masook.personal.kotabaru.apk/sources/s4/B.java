package S4;

import a5.C0263a;
import a5.b;

public abstract class B {
    public final A a() {
        if (!(this instanceof A)) {
            return new A(this);
        }
        return (A) this;
    }

    public abstract Object b(C0263a aVar);

    public abstract void c(b bVar, Object obj);
}
