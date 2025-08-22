package com.google.android.gms.internal.measurement;

import S2.a;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

public final class K extends a implements L {
    public K(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", 3);
    }

    public final void p(Bundle bundle) {
        Parcel g5 = g();
        C0636y.b(g5, bundle);
        P(g5, 1);
    }
}
