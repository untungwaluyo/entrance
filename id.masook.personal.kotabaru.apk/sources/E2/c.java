package E2;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C0540e2;

public final class c implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f947a;

    public /* synthetic */ c(int i6) {
        this.f947a = i6;
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.f947a) {
            case 0:
                int H8 = C0540e2.H(parcel);
                Intent intent = null;
                while (parcel.dataPosition() < H8) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        C0540e2.F(parcel, readInt);
                    } else {
                        intent = (Intent) C0540e2.g(parcel, readInt, Intent.CREATOR);
                    }
                }
                C0540e2.m(parcel, H8);
                return new a(intent);
            default:
                return new h(parcel.readStrongBinder());
        }
    }

    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f947a) {
            case 0:
                return new a[i6];
            default:
                return new h[i6];
        }
    }
}
