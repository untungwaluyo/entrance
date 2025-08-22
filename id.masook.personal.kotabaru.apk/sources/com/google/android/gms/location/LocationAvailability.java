package com.google.android.gms.location;

import J2.a;
import K5.e;
import Y2.j;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

public final class LocationAvailability extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new N5.a(11);

    /* renamed from: a  reason: collision with root package name */
    public final int f13733a;

    /* renamed from: b  reason: collision with root package name */
    public final int f13734b;

    /* renamed from: c  reason: collision with root package name */
    public final long f13735c;

    /* renamed from: d  reason: collision with root package name */
    public final int f13736d;

    /* renamed from: e  reason: collision with root package name */
    public final j[] f13737e;

    public LocationAvailability(int i6, int i9, int i10, long j, j[] jVarArr) {
        this.f13736d = i6 < 1000 ? 0 : CloseCodes.NORMAL_CLOSURE;
        this.f13733a = i9;
        this.f13734b = i10;
        this.f13735c = j;
        this.f13737e = jVarArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r7 = (com.google.android.gms.location.LocationAvailability) r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.google.android.gms.location.LocationAvailability
            r1 = 0
            if (r0 == 0) goto L_0x002d
            com.google.android.gms.location.LocationAvailability r7 = (com.google.android.gms.location.LocationAvailability) r7
            int r0 = r7.f13733a
            int r2 = r6.f13733a
            if (r2 != r0) goto L_0x002d
            int r0 = r6.f13734b
            int r2 = r7.f13734b
            if (r0 != r2) goto L_0x002d
            long r2 = r6.f13735c
            long r4 = r7.f13735c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x002d
            int r0 = r6.f13736d
            int r2 = r7.f13736d
            if (r0 != r2) goto L_0x002d
            Y2.j[] r0 = r6.f13737e
            Y2.j[] r7 = r7.f13737e
            boolean r7 = java.util.Arrays.equals(r0, r7)
            if (r7 == 0) goto L_0x002d
            r7 = 1
            return r7
        L_0x002d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.location.LocationAvailability.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f13736d)});
    }

    public final String toString() {
        boolean z9;
        if (this.f13736d < 1000) {
            z9 = true;
        } else {
            z9 = false;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(z9).length() + 22);
        sb.append("LocationAvailability[");
        sb.append(z9);
        sb.append("]");
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        int i9 = 1;
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f13733a);
        e.G(parcel, 2, 4);
        parcel.writeInt(this.f13734b);
        e.G(parcel, 3, 8);
        parcel.writeLong(this.f13735c);
        e.G(parcel, 4, 4);
        int i10 = this.f13736d;
        parcel.writeInt(i10);
        e.C(parcel, 5, this.f13737e, i6);
        if (i10 >= 1000) {
            i9 = 0;
        }
        e.G(parcel, 6, 4);
        parcel.writeInt(i9);
        e.F(parcel, E9);
    }
}
