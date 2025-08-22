package com.google.android.gms.internal.measurement;

import Y3.b;
import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.i0  reason: case insensitive filesystem */
public final class C0558i0 extends C0631x implements Q {

    /* renamed from: g  reason: collision with root package name */
    public final b f13557g;

    public C0558i0(b bVar) {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        this.f13557g = bVar;
    }

    public final boolean d(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            long readLong = parcel.readLong();
            C0636y.d(parcel);
            u(readLong, (Bundle) C0636y.a(parcel, Bundle.CREATOR), readString, readString2);
            parcel2.writeNoException();
        } else if (i6 != 2) {
            return false;
        } else {
            int identityHashCode = System.identityHashCode(this.f13557g);
            parcel2.writeNoException();
            parcel2.writeInt(identityHashCode);
        }
        return true;
    }

    public final int f() {
        return System.identityHashCode(this.f13557g);
    }

    public final void u(long j, Bundle bundle, String str, String str2) {
        this.f13557g.a(j, bundle, str, str2);
    }
}
