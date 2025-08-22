package d3;

import J2.a;
import K5.e;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;

/* renamed from: d3.b  reason: case insensitive filesystem */
public final class C0842b extends a {
    public static final Parcelable.Creator<C0842b> CREATOR = new C0362j(15);

    /* renamed from: a  reason: collision with root package name */
    public final int f15679a;

    /* renamed from: b  reason: collision with root package name */
    public final int f15680b;

    /* renamed from: c  reason: collision with root package name */
    public final Intent f15681c;

    public C0842b(int i6, int i9, Intent intent) {
        this.f15679a = i6;
        this.f15680b = i9;
        this.f15681c = intent;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f15679a);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f15680b);
        e.A(parcel, 3, this.f15681c, i6);
        e.F(parcel, E9);
    }
}
