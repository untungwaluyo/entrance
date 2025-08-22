package I2;

import A3.m;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: I2.h  reason: case insensitive filesystem */
public final class C0076h extends a {
    public static final Parcelable.Creator<C0076h> CREATOR = new m(19);

    /* renamed from: a  reason: collision with root package name */
    public final C0085q f2505a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2506b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2507c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f2508d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2509e;

    /* renamed from: f  reason: collision with root package name */
    public final int[] f2510f;

    public C0076h(C0085q qVar, boolean z9, boolean z10, int[] iArr, int i6, int[] iArr2) {
        this.f2505a = qVar;
        this.f2506b = z9;
        this.f2507c = z10;
        this.f2508d = iArr;
        this.f2509e = i6;
        this.f2510f = iArr2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.A(parcel, 1, this.f2505a, i6);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f2506b ? 1 : 0);
        e.G(parcel, 3, 4);
        parcel.writeInt(this.f2507c ? 1 : 0);
        int[] iArr = this.f2508d;
        if (iArr != null) {
            int E10 = e.E(parcel, 4);
            parcel.writeIntArray(iArr);
            e.F(parcel, E10);
        }
        e.G(parcel, 5, 4);
        parcel.writeInt(this.f2509e);
        int[] iArr2 = this.f2510f;
        if (iArr2 != null) {
            int E11 = e.E(parcel, 6);
            parcel.writeIntArray(iArr2);
            e.F(parcel, E11);
        }
        e.F(parcel, E9);
    }
}
