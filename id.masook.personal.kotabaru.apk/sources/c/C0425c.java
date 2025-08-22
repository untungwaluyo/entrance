package c;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: c.c  reason: case insensitive filesystem */
public final class C0425c extends Binder implements C0424b {

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ int f8908h = 0;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C0426d f8909g;

    public C0425c(C0426d dVar) {
        this.f8909g = dVar;
        attachInterface(this, C0424b.f8907f);
    }

    public final void N(int i6, Bundle bundle) {
        this.f8909g.a(i6, bundle);
    }

    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i9) {
        Object obj;
        String str = C0424b.f8907f;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        } else if (i6 != 1) {
            return super.onTransact(i6, parcel, parcel2, i9);
        } else {
            int readInt = parcel.readInt();
            Parcelable.Creator creator = Bundle.CREATOR;
            if (parcel.readInt() != 0) {
                obj = creator.createFromParcel(parcel);
            } else {
                obj = null;
            }
            N(readInt, (Bundle) obj);
            return true;
        }
    }

    public final IBinder asBinder() {
        return this;
    }
}
