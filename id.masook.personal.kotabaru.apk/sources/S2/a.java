package S2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

public abstract class a implements IInterface {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f5269g;

    /* renamed from: h  reason: collision with root package name */
    public final IBinder f5270h;

    /* renamed from: i  reason: collision with root package name */
    public final String f5271i;

    public /* synthetic */ a(IBinder iBinder, String str, int i6) {
        this.f5269g = i6;
        this.f5270h = iBinder;
        this.f5271i = str;
    }

    public Parcel O(Parcel parcel, int i6) {
        parcel = Parcel.obtain();
        try {
            this.f5270h.transact(i6, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e9) {
            throw e9;
        } finally {
            parcel.recycle();
        }
    }

    public void P(Parcel parcel, int i6) {
        switch (this.f5269g) {
            case 2:
                Parcel obtain = Parcel.obtain();
                try {
                    this.f5270h.transact(i6, parcel, obtain, 0);
                    obtain.readException();
                    return;
                } finally {
                    parcel.recycle();
                    obtain.recycle();
                }
            default:
                Parcel obtain2 = Parcel.obtain();
                try {
                    this.f5270h.transact(i6, parcel, obtain2, 0);
                    obtain2.readException();
                    return;
                } finally {
                    parcel.recycle();
                    obtain2.recycle();
                }
        }
    }

    public void Q(Parcel parcel) {
        try {
            this.f5270h.transact(2, parcel, (Parcel) null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public final IBinder asBinder() {
        switch (this.f5269g) {
            case 0:
                return this.f5270h;
            case 1:
                return this.f5270h;
            case 2:
                return this.f5270h;
            default:
                return this.f5270h;
        }
    }

    public Parcel d(Parcel parcel, int i6) {
        parcel = Parcel.obtain();
        try {
            this.f5270h.transact(i6, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e9) {
            throw e9;
        } finally {
            parcel.recycle();
        }
    }

    public Parcel e(Parcel parcel, int i6) {
        parcel = Parcel.obtain();
        try {
            this.f5270h.transact(i6, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e9) {
            throw e9;
        } finally {
            parcel.recycle();
        }
    }

    public Parcel g() {
        switch (this.f5269g) {
            case 1:
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(this.f5271i);
                return obtain;
            case 2:
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(this.f5271i);
                return obtain2;
            default:
                Parcel obtain3 = Parcel.obtain();
                obtain3.writeInterfaceToken(this.f5271i);
                return obtain3;
        }
    }
}
