package V4;

import S4.B;
import U4.h;
import a5.C0263a;
import a5.b;
import java.math.BigInteger;

public class I extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        String x02 = aVar.x0();
        try {
            h.d(x02);
            return new BigInteger(x02);
        } catch (NumberFormatException e9) {
            StringBuilder s3 = android.support.v4.media.session.h.s("Failed parsing '", x02, "' as BigInteger; at path ");
            s3.append(aVar.w(true));
            throw new RuntimeException(s3.toString(), e9);
        }
    }

    public final void c(b bVar, Object obj) {
        bVar.s0((BigInteger) obj);
    }
}
