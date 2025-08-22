package V4;

import S4.B;
import a5.C0263a;
import a5.b;
import java.net.InetAddress;

public class P extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() != 9) {
            return InetAddress.getByName(aVar.x0());
        }
        aVar.v0();
        return null;
    }

    public final void c(b bVar, Object obj) {
        String str;
        InetAddress inetAddress = (InetAddress) obj;
        if (inetAddress == null) {
            str = null;
        } else {
            str = inetAddress.getHostAddress();
        }
        bVar.t0(str);
    }
}
