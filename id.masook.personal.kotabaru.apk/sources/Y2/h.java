package Y2;

import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;

public final class h extends a {
    public static final Parcelable.Creator<h> CREATOR = new N5.a(16);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6484a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f6485b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6486c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f6487d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f6488e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f6489f;

    public h(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f6484a = z9;
        this.f6485b = z10;
        this.f6486c = z11;
        this.f6487d = z12;
        this.f6488e = z13;
        this.f6489f = z14;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f6484a ? 1 : 0);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f6485b ? 1 : 0);
        e.G(parcel, 3, 4);
        parcel.writeInt(this.f6486c ? 1 : 0);
        e.G(parcel, 4, 4);
        parcel.writeInt(this.f6487d ? 1 : 0);
        e.G(parcel, 5, 4);
        parcel.writeInt(this.f6488e ? 1 : 0);
        e.G(parcel, 6, 4);
        parcel.writeInt(this.f6489f ? 1 : 0);
        e.F(parcel, E9);
    }
}
