package c;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: c.a  reason: case insensitive filesystem */
public final class C0423a implements C0424b {

    /* renamed from: g  reason: collision with root package name */
    public IBinder f8906g;

    public final void N(int i6, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0424b.f8907f);
            obtain.writeInt(i6);
            if (bundle != null) {
                obtain.writeInt(1);
                bundle.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f8906g.transact(1, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.f8906g;
    }
}
