package V4;

import A1.c;
import S4.B;
import a5.C0263a;
import a5.b;
import android.support.v4.media.session.h;
import java.util.BitSet;
import z.e;

public class W extends B {
    public final Object b(C0263a aVar) {
        boolean z9;
        BitSet bitSet = new BitSet();
        aVar.b();
        int z0 = aVar.z0();
        int i6 = 0;
        while (z0 != 2) {
            int d9 = e.d(z0);
            if (d9 == 5 || d9 == 6) {
                int r02 = aVar.r0();
                if (r02 == 0) {
                    z9 = false;
                } else if (r02 == 1) {
                    z9 = true;
                } else {
                    StringBuilder r7 = h.r(r02, "Invalid bitset value ", ", expected 0 or 1; at path ");
                    r7.append(aVar.w(true));
                    throw new RuntimeException(r7.toString());
                }
            } else if (d9 == 7) {
                z9 = aVar.p0();
            } else {
                throw new RuntimeException("Invalid bitset value type: " + c.t(z0) + "; at path " + aVar.w(false));
            }
            if (z9) {
                bitSet.set(i6);
            }
            i6++;
            z0 = aVar.z0();
        }
        aVar.r();
        return bitSet;
    }

    public final void c(b bVar, Object obj) {
        BitSet bitSet = (BitSet) obj;
        bVar.e();
        int length = bitSet.length();
        for (int i6 = 0; i6 < length; i6++) {
            bVar.r0(bitSet.get(i6) ? 1 : 0);
        }
        bVar.p();
    }
}
