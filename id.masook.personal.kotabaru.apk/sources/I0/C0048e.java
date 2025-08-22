package I0;

import android.os.IBinder;
import android.os.Parcel;

/* renamed from: I0.e  reason: case insensitive filesystem */
public final class C0048e implements C0049f {

    /* renamed from: g  reason: collision with root package name */
    public IBinder f2289g;

    public final void I(int i6, String[] strArr) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0049f.f2295b);
            obtain.writeInt(i6);
            obtain.writeStringArray(strArr);
            this.f2289g.transact(3, obtain, (Parcel) null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final IBinder asBinder() {
        return this.f2289g;
    }

    public final void r(C0047d dVar, int i6) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0049f.f2295b);
            obtain.writeStrongInterface(dVar);
            obtain.writeInt(i6);
            this.f2289g.transact(2, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final int t(C0047d dVar, String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(C0049f.f2295b);
            obtain.writeStrongInterface(dVar);
            obtain.writeString(str);
            this.f2289g.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
