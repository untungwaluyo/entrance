package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import java.util.concurrent.atomic.AtomicBoolean;

public class e0 extends B {
    public final Object b(C0263a aVar) {
        return new AtomicBoolean(aVar.p0());
    }

    public final void c(b bVar, Object obj) {
        bVar.u0(((AtomicBoolean) obj).get());
    }
}
