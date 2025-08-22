package b3;

import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: b3.d  reason: case insensitive filesystem */
public final class C0344d extends a {
    public static final Parcelable.Creator<C0344d> CREATOR = new N5.a(28);

    /* renamed from: a  reason: collision with root package name */
    public final long f8486a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8487b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8488c;

    public C0344d(int i6, long j, long j5) {
        this.f8486a = j;
        this.f8487b = i6;
        this.f8488c = j5;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 8);
        parcel.writeLong(this.f8486a);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f8487b);
        e.G(parcel, 3, 8);
        parcel.writeLong(this.f8488c);
        e.F(parcel, E9);
    }
}
