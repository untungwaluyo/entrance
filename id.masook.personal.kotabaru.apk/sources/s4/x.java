package S4;

import a5.C0263a;
import android.support.v4.media.session.h;
import java.io.IOException;

/* 'enum' modifier removed */
public final class x extends z {
    public x() {
        super("LONG_OR_DOUBLE", 2);
    }

    public static Double b(String str, C0263a aVar) {
        try {
            Double valueOf = Double.valueOf(str);
            if (!valueOf.isInfinite()) {
                if (valueOf.isNaN()) {
                }
                return valueOf;
            }
            if (aVar.f6710o != 1) {
                throw new IOException("JSON forbids NaN and infinities: " + valueOf + "; at path " + aVar.w(true));
            }
            return valueOf;
        } catch (NumberFormatException e9) {
            StringBuilder s3 = h.s("Cannot parse ", str, "; at path ");
            s3.append(aVar.w(true));
            throw new RuntimeException(s3.toString(), e9);
        }
    }

    public final Number a(C0263a aVar) {
        String x02 = aVar.x0();
        if (x02.indexOf(46) >= 0) {
            return b(x02, aVar);
        }
        try {
            return Long.valueOf(Long.parseLong(x02));
        } catch (NumberFormatException unused) {
            return b(x02, aVar);
        }
    }
}
