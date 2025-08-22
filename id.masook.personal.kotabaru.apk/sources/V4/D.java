package V4;

import S4.B;
import a5.C0263a;
import a5.b;

public class D extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() != 9) {
            return Float.valueOf((float) aVar.q0());
        }
        aVar.v0();
        return null;
    }

    public final void c(b bVar, Object obj) {
        Number number = (Number) obj;
        if (number == null) {
            bVar.w();
            return;
        }
        if (!(number instanceof Float)) {
            number = Float.valueOf(number.floatValue());
        }
        bVar.s0(number);
    }
}
