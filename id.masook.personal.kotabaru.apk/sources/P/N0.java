package p;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

public final class N0 extends C0330b {
    public static final Parcelable.Creator<N0> CREATOR = new r(13);

    /* renamed from: c  reason: collision with root package name */
    public boolean f21691c;

    public N0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f21691c = ((Boolean) parcel.readValue((ClassLoader) null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f21691c + "}";
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeValue(Boolean.valueOf(this.f21691c));
    }
}
