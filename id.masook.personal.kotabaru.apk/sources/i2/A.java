package I2;

import S2.a;
import android.os.Parcel;

public final class A extends a implements C {
    public final boolean R() {
        boolean z9;
        Parcel d9 = d(g(), 7);
        int i6 = U2.a.f5568a;
        if (d9.readInt() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        d9.recycle();
        return z9;
    }
}
