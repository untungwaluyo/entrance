package V2;

import P3.d;
import android.os.Parcel;

public abstract class A extends d implements B {
    public A() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", 3);
    }

    public final boolean Q(Parcel parcel, int i6) {
        if (i6 == 1) {
            C0218c.c(parcel);
            m((y) C0218c.a(parcel, y.CREATOR));
        } else if (i6 != 2) {
            return false;
        } else {
            a();
        }
        return true;
    }
}
