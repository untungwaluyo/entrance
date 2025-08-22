package b3;

import I2.C0073e;
import android.os.IBinder;
import android.os.IInterface;

public final class U extends C0073e {
    public final int f() {
        return 12451000;
    }

    public final /* synthetic */ IInterface o(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        if (queryLocalInterface instanceof K) {
            return (K) queryLocalInterface;
        }
        return new I(iBinder);
    }

    public final String u() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    public final String v() {
        return "com.google.android.gms.measurement.START";
    }
}
