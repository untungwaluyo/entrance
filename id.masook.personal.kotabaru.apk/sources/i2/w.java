package I2;

import A3.m;
import F2.b;
import J2.a;
import K5.e;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

public final class w extends a {
    public static final Parcelable.Creator<w> CREATOR = new m(16);

    /* renamed from: a  reason: collision with root package name */
    public final int f2561a;

    /* renamed from: b  reason: collision with root package name */
    public final IBinder f2562b;

    /* renamed from: c  reason: collision with root package name */
    public final b f2563c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2564d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2565e;

    public w(int i6, IBinder iBinder, b bVar, boolean z9, boolean z10) {
        this.f2561a = i6;
        this.f2562b = iBinder;
        this.f2563c = bVar;
        this.f2564d = z9;
        this.f2565e = z10;
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (this.f2563c.equals(wVar.f2563c)) {
            Object obj3 = null;
            IBinder iBinder = this.f2562b;
            if (iBinder == null) {
                obj2 = null;
            } else {
                int i6 = C0069a.f2474h;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof C0079k) {
                    obj2 = (C0079k) queryLocalInterface;
                } else {
                    obj2 = new S2.a(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                }
            }
            IBinder iBinder2 = wVar.f2562b;
            if (iBinder2 != null) {
                int i9 = C0069a.f2474h;
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface2 instanceof C0079k) {
                    obj3 = (C0079k) queryLocalInterface2;
                } else {
                    obj3 = new S2.a(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                }
            }
            if (D.j(obj2, obj3)) {
                return true;
            }
        }
        return false;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f2561a);
        e.z(parcel, 2, this.f2562b);
        e.A(parcel, 3, this.f2563c, i6);
        e.G(parcel, 4, 4);
        parcel.writeInt(this.f2564d ? 1 : 0);
        e.G(parcel, 5, 4);
        parcel.writeInt(this.f2565e ? 1 : 0);
        e.F(parcel, E9);
    }
}
