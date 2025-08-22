package A3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

public final class s extends C0330b {
    public static final Parcelable.Creator<s> CREATOR = new r(0);

    /* renamed from: c  reason: collision with root package name */
    public Bundle f116c;

    public s(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f116c = parcel.readBundle(classLoader == null ? s.class.getClassLoader() : classLoader);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeBundle(this.f116c);
    }
}
