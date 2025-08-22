package V4;

import S4.B;
import a5.C0263a;
import a5.b;

public class c0 extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        try {
            return Integer.valueOf(aVar.r0());
        } catch (NumberFormatException e9) {
            throw new RuntimeException(e9);
        }
    }

    public final void c(b bVar, Object obj) {
        Number number = (Number) obj;
        if (number == null) {
            bVar.w();
        } else {
            bVar.r0((long) number.intValue());
        }
    }
}
