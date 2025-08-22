package I0;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: I0.c  reason: case insensitive filesystem */
public final class C0046c implements C0047d {

    /* renamed from: g  reason: collision with root package name */
    public IBinder f2281g;

    public final IBinder asBinder() {
        return this.f2281g;
    }

    public final void s(String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0047d.f2286a);
            obtain.writeStringArray(strArr);
            this.f2281g.transact(1, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }
}
