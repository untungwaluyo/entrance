package V4;

import S4.B;
import a5.C0263a;
import a5.b;

public class Z extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() != 9) {
            return Boolean.valueOf(aVar.x0());
        }
        aVar.v0();
        return null;
    }

    public final void c(b bVar, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            str = "null";
        } else {
            str = bool.toString();
        }
        bVar.t0(str);
    }
}
