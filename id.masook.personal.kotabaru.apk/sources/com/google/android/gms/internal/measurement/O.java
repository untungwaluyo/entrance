package com.google.android.gms.internal.measurement;

import S2.a;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

public final class O extends a implements Q {
    public O(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", 3);
    }

    public final int f() {
        Parcel e9 = e(g(), 2);
        int readInt = e9.readInt();
        e9.recycle();
        return readInt;
    }

    public final void u(long j, Bundle bundle, String str, String str2) {
        Parcel g5 = g();
        g5.writeString(str);
        g5.writeString(str2);
        C0636y.b(g5, bundle);
        g5.writeLong(j);
        P(g5, 1);
    }
}
