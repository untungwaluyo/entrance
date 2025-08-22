package K;

import J.b;
import J.c;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.core.content.UnusedAppRestrictionsBackportService;

public final class i extends Binder implements c {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ UnusedAppRestrictionsBackportService f3269g;

    public i(UnusedAppRestrictionsBackportService unusedAppRestrictionsBackportService) {
        this.f3269g = unusedAppRestrictionsBackportService;
        attachInterface(this, c.f2934d);
    }

    /* JADX WARNING: type inference failed for: r5v3, types: [java.lang.Object, J.a] */
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i9) {
        b bVar;
        String str = c.f2934d;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        } else if (i6 != 1) {
            return super.onTransact(i6, parcel, parcel2, i9);
        } else {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                bVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(b.f2933c);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof b)) {
                    ? obj = new Object();
                    obj.f2932g = readStrongBinder;
                    bVar = obj;
                } else {
                    bVar = (b) queryLocalInterface;
                }
            }
            if (bVar != null) {
                this.f3269g.a();
            }
            return true;
        }
    }

    public final IBinder asBinder() {
        return this;
    }
}
