package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;
import java.util.Arrays;

/* renamed from: com.google.android.material.datepicker.e  reason: case insensitive filesystem */
public final class C0650e implements Parcelable {
    public static final Parcelable.Creator<C0650e> CREATOR = new C0362j(12);

    /* renamed from: a  reason: collision with root package name */
    public final long f13953a;

    public C0650e(long j) {
        this.f13953a = j;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0650e) && this.f13953a == ((C0650e) obj).f13953a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f13953a)});
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeLong(this.f13953a);
    }
}
