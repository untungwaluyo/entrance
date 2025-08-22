package H0;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

public final class h0 extends C0330b {
    public static final Parcelable.Creator<h0> CREATOR = new r(4);

    /* renamed from: c  reason: collision with root package name */
    public Parcelable f1667c;

    public h0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f1667c = parcel.readParcelable(classLoader == null ? Y.class.getClassLoader() : classLoader);
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeParcelable(this.f1667c, 0);
    }
}
