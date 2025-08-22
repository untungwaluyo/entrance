package b3;

import J2.a;
import K5.e;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class C1 extends a {
    public static final Parcelable.Creator<C1> CREATOR = new C0362j(4);

    /* renamed from: a  reason: collision with root package name */
    public final long f8054a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f8055b;

    /* renamed from: c  reason: collision with root package name */
    public final String f8056c;

    /* renamed from: d  reason: collision with root package name */
    public final Bundle f8057d;

    /* renamed from: e  reason: collision with root package name */
    public final int f8058e;

    /* renamed from: f  reason: collision with root package name */
    public final long f8059f;

    /* renamed from: g  reason: collision with root package name */
    public String f8060g;

    public C1(long j, byte[] bArr, String str, Bundle bundle, int i6, long j5, String str2) {
        this.f8054a = j;
        this.f8055b = bArr;
        this.f8056c = str;
        this.f8057d = bundle;
        this.f8058e = i6;
        this.f8059f = j5;
        this.f8060g = str2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 8);
        parcel.writeLong(this.f8054a);
        byte[] bArr = this.f8055b;
        if (bArr != null) {
            int E10 = e.E(parcel, 2);
            parcel.writeByteArray(bArr);
            e.F(parcel, E10);
        }
        e.B(parcel, 3, this.f8056c);
        e.y(parcel, 4, this.f8057d);
        e.G(parcel, 5, 4);
        parcel.writeInt(this.f8058e);
        e.G(parcel, 6, 8);
        parcel.writeLong(this.f8059f);
        e.B(parcel, 7, this.f8060g);
        e.F(parcel, E9);
    }
}
