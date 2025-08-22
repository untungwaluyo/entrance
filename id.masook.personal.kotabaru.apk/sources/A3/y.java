package A3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

public final class y extends C0330b {
    public static final Parcelable.Creator<y> CREATOR = new r(1);

    /* renamed from: c  reason: collision with root package name */
    public Bundle f127c;

    public y(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f127c = parcel.readBundle(classLoader);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeBundle(this.f127c);
    }
}
