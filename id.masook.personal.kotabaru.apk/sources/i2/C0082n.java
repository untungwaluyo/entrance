package I2;

import A3.m;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: I2.n  reason: case insensitive filesystem */
public final class C0082n extends a {
    public static final Parcelable.Creator<C0082n> CREATOR = new m(14);

    /* renamed from: a  reason: collision with root package name */
    public final int f2528a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2529b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2530c;

    /* renamed from: d  reason: collision with root package name */
    public final long f2531d;

    /* renamed from: e  reason: collision with root package name */
    public final long f2532e;

    /* renamed from: f  reason: collision with root package name */
    public final String f2533f;

    /* renamed from: g  reason: collision with root package name */
    public final String f2534g;

    /* renamed from: h  reason: collision with root package name */
    public final int f2535h;

    /* renamed from: i  reason: collision with root package name */
    public final int f2536i;

    public C0082n(int i6, int i9, int i10, long j, long j5, String str, String str2, int i11, int i12) {
        this.f2528a = i6;
        this.f2529b = i9;
        this.f2530c = i10;
        this.f2531d = j;
        this.f2532e = j5;
        this.f2533f = str;
        this.f2534g = str2;
        this.f2535h = i11;
        this.f2536i = i12;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f2528a);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f2529b);
        e.G(parcel, 3, 4);
        parcel.writeInt(this.f2530c);
        e.G(parcel, 4, 8);
        parcel.writeLong(this.f2531d);
        e.G(parcel, 5, 8);
        parcel.writeLong(this.f2532e);
        e.B(parcel, 6, this.f2533f);
        e.B(parcel, 7, this.f2534g);
        e.G(parcel, 8, 4);
        parcel.writeInt(this.f2535h);
        e.G(parcel, 9, 4);
        parcel.writeInt(this.f2536i);
        e.F(parcel, E9);
    }
}
