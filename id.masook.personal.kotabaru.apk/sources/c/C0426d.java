package c;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import b3.C0362j;

/* renamed from: c.d  reason: case insensitive filesystem */
public class C0426d implements Parcelable {
    public static final Parcelable.Creator<C0426d> CREATOR = new C0362j(10);

    /* renamed from: a  reason: collision with root package name */
    public C0424b f8910a;

    public final void b(int i6, Bundle bundle) {
        C0424b bVar = this.f8910a;
        if (bVar != null) {
            try {
                bVar.N(i6, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        synchronized (this) {
            try {
                if (this.f8910a == null) {
                    this.f8910a = new C0425c(this);
                }
                parcel.writeStrongBinder(this.f8910a.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(int i6, Bundle bundle) {
    }
}
