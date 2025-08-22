package com.google.android.gms.internal.measurement;

import J2.a;
import K5.e;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

public final class U extends a {
    public static final Parcelable.Creator<U> CREATOR = new V(0);

    /* renamed from: a  reason: collision with root package name */
    public final long f13346a;

    /* renamed from: b  reason: collision with root package name */
    public final long f13347b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f13348c;

    /* renamed from: d  reason: collision with root package name */
    public final Bundle f13349d;

    /* renamed from: e  reason: collision with root package name */
    public final String f13350e;

    public U(long j, long j5, boolean z9, Bundle bundle, String str) {
        this.f13346a = j;
        this.f13347b = j5;
        this.f13348c = z9;
        this.f13349d = bundle;
        this.f13350e = str;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 8);
        parcel.writeLong(this.f13346a);
        e.G(parcel, 2, 8);
        parcel.writeLong(this.f13347b);
        e.G(parcel, 3, 4);
        parcel.writeInt(this.f13348c ? 1 : 0);
        e.y(parcel, 7, this.f13349d);
        e.B(parcel, 8, this.f13350e);
        e.F(parcel, E9);
    }
}
