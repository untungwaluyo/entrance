package b;

import android.app.Notification;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: b.a  reason: case insensitive filesystem */
public final class C0327a implements C0328b {

    /* renamed from: g  reason: collision with root package name */
    public IBinder f7977g;

    public final IBinder asBinder() {
        return this.f7977g;
    }

    public final void d(String str, Notification notification) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0328b.f7978e);
            obtain.writeString(str);
            obtain.writeInt(0);
            obtain.writeString((String) null);
            obtain.writeInt(1);
            notification.writeToParcel(obtain, 0);
            this.f7977g.transact(1, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
