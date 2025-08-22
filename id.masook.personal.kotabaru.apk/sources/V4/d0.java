package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import java.util.concurrent.atomic.AtomicInteger;

public class d0 extends B {
    public final Object b(C0263a aVar) {
        try {
            return new AtomicInteger(aVar.r0());
        } catch (NumberFormatException e9) {
            throw new RuntimeException(e9);
        }
    }

    public final void c(b bVar, Object obj) {
        bVar.r0((long) ((AtomicInteger) obj).get());
    }
}
