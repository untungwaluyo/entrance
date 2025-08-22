package l3;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

public final class g extends C0330b {
    public static final Parcelable.Creator<g> CREATOR = new r(10);

    /* renamed from: c  reason: collision with root package name */
    public int f20431c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f20432d;

    public g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        boolean z9;
        this.f20431c = parcel.readInt();
        if (parcel.readInt() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f20432d = z9;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f20431c);
        parcel.writeInt(this.f20432d ? 1 : 0);
    }
}
