package com.google.android.gms.internal.measurement;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.x  reason: case insensitive filesystem */
public abstract class C0631x extends Binder implements IInterface {
    public C0631x(String str) {
        attachInterface(this, str);
    }

    public IBinder asBinder() {
        return this;
    }

    public abstract boolean d(int i6, Parcel parcel, Parcel parcel2);

    public boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i9) {
        if (i6 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i6, parcel, parcel2, i9)) {
            return true;
        }
        return d(i6, parcel, parcel2);
    }
}
