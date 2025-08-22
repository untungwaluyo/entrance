package y3;

import A3.r;
import android.os.Parcel;
import android.os.Parcelable;
import b0.C0330b;

/* renamed from: y3.a  reason: case insensitive filesystem */
public final class C1874a extends C0330b {
    public static final Parcelable.Creator<C1874a> CREATOR = new r(15);

    /* renamed from: c  reason: collision with root package name */
    public boolean f24400c;

    public C1874a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f24400c = parcel.readInt() != 1 ? false : true;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        super.writeToParcel(parcel, i6);
        parcel.writeInt(this.f24400c ? 1 : 0);
    }
}
