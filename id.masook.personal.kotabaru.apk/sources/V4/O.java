package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import java.net.URI;
import java.net.URISyntaxException;

public class O extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() == 9) {
            aVar.v0();
            return null;
        }
        try {
            String x02 = aVar.x0();
            if (x02.equals("null")) {
                return null;
            }
            return new URI(x02);
        } catch (URISyntaxException e9) {
            throw new RuntimeException(e9);
        }
    }

    public final void c(b bVar, Object obj) {
        String str;
        URI uri = (URI) obj;
        if (uri == null) {
            str = null;
        } else {
            str = uri.toASCIIString();
        }
        bVar.t0(str);
    }
}
