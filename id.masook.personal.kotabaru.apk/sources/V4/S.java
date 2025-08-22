package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import android.support.v4.media.session.h;
import java.util.Currency;

public class S extends B {
    public final Object b(C0263a aVar) {
        String x02 = aVar.x0();
        try {
            return Currency.getInstance(x02);
        } catch (IllegalArgumentException e9) {
            StringBuilder s3 = h.s("Failed parsing '", x02, "' as Currency; at path ");
            s3.append(aVar.w(true));
            throw new RuntimeException(s3.toString(), e9);
        }
    }

    public final void c(b bVar, Object obj) {
        bVar.t0(((Currency) obj).getCurrencyCode());
    }
}
