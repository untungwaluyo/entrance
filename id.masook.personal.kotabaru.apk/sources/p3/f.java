package P3;

import O3.h;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class f implements h, IInterface {

    /* renamed from: g  reason: collision with root package name */
    public final IBinder f4548g;

    public f(IBinder iBinder) {
        this.f4548g = iBinder;
    }

    public final IBinder asBinder() {
        return this.f4548g;
    }

    public final void h(String str, Bundle bundle, h hVar) {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        obtain.writeString(str);
        int i6 = e.f4547a;
        obtain.writeInt(1);
        bundle.writeToParcel(obtain, 0);
        obtain.writeStrongBinder(hVar);
        try {
            this.f4548g.transact(2, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
