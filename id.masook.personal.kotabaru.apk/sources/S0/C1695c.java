package s0;

import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;
import java.util.ArrayList;

/* renamed from: s0.c  reason: case insensitive filesystem */
public final class C1695c implements Parcelable {
    public static final Parcelable.Creator<C1695c> CREATOR = new C0362j(26);

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f23019a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f23020b;

    public C1695c(Parcel parcel) {
        this.f23019a = parcel.createStringArrayList();
        this.f23020b = parcel.createTypedArrayList(C1694b.CREATOR);
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f23019a);
        parcel.writeTypedList(this.f23020b);
    }
}
