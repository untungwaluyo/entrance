package com.google.android.gms.common.api;

import A3.m;
import I2.D;
import J2.a;
import K5.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new m(7);

    /* renamed from: a  reason: collision with root package name */
    public final int f13185a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13186b;

    public Scope(int i6, String str) {
        D.e(str, "scopeUri must not be null or empty");
        this.f13185a = i6;
        this.f13186b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f13186b.equals(((Scope) obj).f13186b);
    }

    public final int hashCode() {
        return this.f13186b.hashCode();
    }

    public final String toString() {
        return this.f13186b;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f13185a);
        e.B(parcel, 2, this.f13186b);
        e.F(parcel, E9);
    }
}
