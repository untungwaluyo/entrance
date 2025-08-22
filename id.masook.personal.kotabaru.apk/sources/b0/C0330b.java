package b0;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b0.b  reason: case insensitive filesystem */
public abstract class C0330b implements Parcelable {
    public static final Parcelable.Creator<C0330b> CREATOR = new r(8);

    /* renamed from: b  reason: collision with root package name */
    public static final C0329a f7979b = new C0330b();

    /* renamed from: a  reason: collision with root package name */
    public final Parcelable f7980a;

    public C0330b() {
        this.f7980a = null;
    }

    public final int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f7980a, i6);
    }

    public C0330b(Parcelable parcelable) {
        if (parcelable != null) {
            this.f7980a = parcelable == f7979b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public C0330b(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f7980a = readParcelable == null ? f7979b : readParcelable;
    }
}
