package R2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public final class b implements d, IInterface {

    /* renamed from: g  reason: collision with root package name */
    public final IBinder f5020g;

    public b(IBinder iBinder) {
        this.f5020g = iBinder;
    }

    public final IBinder asBinder() {
        return this.f5020g;
    }

    public final Parcel d(Parcel parcel, int i6) {
        parcel = Parcel.obtain();
        try {
            this.f5020g.transact(i6, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e9) {
            throw e9;
        } finally {
            parcel.recycle();
        }
    }
}
