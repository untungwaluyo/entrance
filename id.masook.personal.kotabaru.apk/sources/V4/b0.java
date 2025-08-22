package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import android.support.v4.media.session.h;

public class b0 extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        try {
            int r02 = aVar.r0();
            if (r02 <= 65535 && r02 >= -32768) {
                return Short.valueOf((short) r02);
            }
            StringBuilder r7 = h.r(r02, "Lossy conversion from ", " to short; at path ");
            r7.append(aVar.w(true));
            throw new RuntimeException(r7.toString());
        } catch (NumberFormatException e9) {
            throw new RuntimeException(e9);
        }
    }

    public final void c(b bVar, Object obj) {
        Number number = (Number) obj;
        if (number == null) {
            bVar.w();
        } else {
            bVar.r0((long) number.shortValue());
        }
    }
}
