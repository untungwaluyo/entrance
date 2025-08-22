package com.google.android.gms.internal.measurement;

import J2.a;
import K5.e;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

public final class W extends a {
    public static final Parcelable.Creator<W> CREATOR = new V(1);

    /* renamed from: a  reason: collision with root package name */
    public final int f13374a;

    /* renamed from: b  reason: collision with root package name */
    public final String f13375b;

    /* renamed from: c  reason: collision with root package name */
    public final Intent f13376c;

    public W(int i6, String str, Intent intent) {
        this.f13374a = i6;
        this.f13375b = str;
        this.f13376c = intent;
    }

    public static W a(Activity activity) {
        return new W(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.google.android.gms.internal.measurement.W) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.google.android.gms.internal.measurement.W
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.google.android.gms.internal.measurement.W r5 = (com.google.android.gms.internal.measurement.W) r5
            int r1 = r5.f13374a
            int r3 = r4.f13374a
            if (r3 != r1) goto L_0x0027
            java.lang.String r1 = r4.f13375b
            java.lang.String r3 = r5.f13375b
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L_0x0027
            android.content.Intent r1 = r4.f13376c
            android.content.Intent r5 = r5.f13376c
            boolean r5 = java.util.Objects.equals(r1, r5)
            if (r5 == 0) goto L_0x0027
            return r0
        L_0x0027:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.W.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return this.f13374a;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        int E9 = e.E(parcel, 20293);
        e.G(parcel, 1, 4);
        parcel.writeInt(this.f13374a);
        e.B(parcel, 2, this.f13375b);
        e.A(parcel, 3, this.f13376c, i6);
        e.F(parcel, E9);
    }
}
