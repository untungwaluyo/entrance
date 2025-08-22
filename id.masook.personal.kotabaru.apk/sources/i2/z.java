package I2;

import A3.m;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class z implements IInterface {

    /* renamed from: g  reason: collision with root package name */
    public final IBinder f2572g;

    public z(IBinder iBinder) {
        this.f2572g = iBinder;
    }

    public final IBinder asBinder() {
        return this.f2572g;
    }

    public final void d(G g5, C0077i iVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(g5);
            obtain.writeInt(1);
            m.a(iVar, obtain, 0);
            this.f2572g.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
