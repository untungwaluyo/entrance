package I2;

import A3.m;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: I2.q  reason: case insensitive filesystem */
public final class C0085q extends a {
    public static final Parcelable.Creator<C0085q> CREATOR = new m(17);

    /* renamed from: a  reason: collision with root package name */
    public final int f2543a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2544b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2545c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2546d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2547e;

    public C0085q(int i6, boolean z9, boolean z10, int i9, int i10) {
        this.f2543a = i6;
        this.f2544b = z9;
        this.f2545c = z10;
        this.f2546d = i9;
        this.f2547e = i10;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f2543a);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f2544b ? 1 : 0);
        e.G(parcel, 3, 4);
        parcel.writeInt(this.f2545c ? 1 : 0);
        e.G(parcel, 4, 4);
        parcel.writeInt(this.f2546d);
        e.G(parcel, 5, 4);
        parcel.writeInt(this.f2547e);
        e.F(parcel, E9);
    }
}
