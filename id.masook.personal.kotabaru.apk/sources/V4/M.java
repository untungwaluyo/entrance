package V4;

import S4.B;
import a5.C0263a;
import a5.b;

public class M extends B {
    public final Object b(C0263a aVar) {
        if (aVar.z0() != 9) {
            return new StringBuffer(aVar.x0());
        }
        aVar.v0();
        return null;
    }

    public final void c(b bVar, Object obj) {
        String str;
        StringBuffer stringBuffer = (StringBuffer) obj;
        if (stringBuffer == null) {
            str = null;
        } else {
            str = stringBuffer.toString();
        }
        bVar.t0(str);
    }
}
