package androidx.versionedparcelable;

import N5.a;
import Y0.b;
import Y0.c;
import android.os.Parcel;
import android.os.Parcelable;

public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a(10);

    /* renamed from: a  reason: collision with root package name */
    public final c f7898a;

    public ParcelImpl(Parcel parcel) {
        this.f7898a = new b(parcel).h();
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        new b(parcel).k(this.f7898a);
    }
}
