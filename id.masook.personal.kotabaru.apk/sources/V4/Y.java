package V4;

import S4.B;
import a5.C0263a;
import a5.b;

public class Y extends B {
    public final Object b(C0263a aVar) {
        int z0 = aVar.z0();
        if (z0 == 9) {
            aVar.v0();
            return null;
        } else if (z0 == 6) {
            return Boolean.valueOf(Boolean.parseBoolean(aVar.x0()));
        } else {
            return Boolean.valueOf(aVar.p0());
        }
    }

    public final void c(b bVar, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            bVar.w();
            return;
        }
        bVar.v0();
        bVar.b();
        if (bool.booleanValue()) {
            str = "true";
        } else {
            str = "false";
        }
        bVar.f6714a.write(str);
    }
}
