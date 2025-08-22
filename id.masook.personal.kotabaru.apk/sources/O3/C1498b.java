package o3;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

/* renamed from: o3.b  reason: case insensitive filesystem */
public final class C1498b extends C0330b {
    public static final Parcelable.Creator<C1498b> CREATOR = new r(12);

    /* renamed from: c  reason: collision with root package name */
    public boolean f21261c;

    public C1498b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            C1498b.class.getClassLoader();
        }
        this.f21261c = parcel.readInt() != 1 ? false : true;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f21261c ? 1 : 0);
    }
}
