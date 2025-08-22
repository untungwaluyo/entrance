package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import android.support.v4.media.session.h;
import java.util.UUID;

public class Q extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        String x02 = aVar.x0();
        try {
            return UUID.fromString(x02);
        } catch (IllegalArgumentException e9) {
            StringBuilder s3 = h.s("Failed parsing '", x02, "' as UUID; at path ");
            s3.append(aVar.w(true));
            throw new RuntimeException(s3.toString(), e9);
        }
    }

    public final void c(b bVar, Object obj) {
        String str;
        UUID uuid = (UUID) obj;
        if (uuid == null) {
            str = null;
        } else {
            str = uuid.toString();
        }
        bVar.t0(str);
    }
}
