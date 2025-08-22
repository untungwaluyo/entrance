package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import java.net.URL;

public class N extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        String x02 = aVar.x0();
        if (x02.equals("null")) {
            return null;
        }
        return new URL(x02);
    }

    public final void c(b bVar, Object obj) {
        String str;
        URL url = (URL) obj;
        if (url == null) {
            str = null;
        } else {
            str = url.toExternalForm();
        }
        bVar.t0(str);
    }
}
