package S4;

import U4.h;
import a5.C0263a;

/* 'enum' modifier removed */
public final class y extends z {
    public y() {
        super("BIG_DECIMAL", 3);
    }

    public final Number a(C0263a aVar) {
        String x02 = aVar.x0();
        try {
            return h.j(x02);
        } catch (NumberFormatException e9) {
            StringBuilder s3 = android.support.v4.media.session.h.s("Cannot parse ", x02, "; at path ");
            s3.append(aVar.w(true));
            throw new RuntimeException(s3.toString(), e9);
        }
    }
}
