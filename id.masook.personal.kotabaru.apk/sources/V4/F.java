package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import android.support.v4.media.session.h;

public class F extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        String x02 = aVar.x0();
        if (x02.length() == 1) {
            return Character.valueOf(x02.charAt(0));
        }
        StringBuilder s3 = h.s("Expecting character, got: ", x02, "; at ");
        s3.append(aVar.w(true));
        throw new RuntimeException(s3.toString());
    }

    public final void c(b bVar, Object obj) {
        String str;
        Character ch = (Character) obj;
        if (ch == null) {
            str = null;
        } else {
            str = String.valueOf(ch);
        }
        bVar.t0(str);
    }
}
