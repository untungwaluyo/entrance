package p;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

public final class b1 extends C0330b {
    public static final Parcelable.Creator<b1> CREATOR = new r(14);

    /* renamed from: c  reason: collision with root package name */
    public int f21760c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f21761d;

    public b1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        boolean z9;
        this.f21760c = parcel.readInt();
        if (parcel.readInt() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f21761d = z9;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f21760c);
        parcel.writeInt(this.f21761d ? 1 : 0);
    }
}
