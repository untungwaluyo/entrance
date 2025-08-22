package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import b3.C0362j;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Objects;

/* renamed from: com.google.android.material.datepicker.b  reason: case insensitive filesystem */
public final class C0647b implements Parcelable {
    public static final Parcelable.Creator<C0647b> CREATOR = new C0362j(11);

    /* renamed from: a  reason: collision with root package name */
    public final s f13936a;

    /* renamed from: b  reason: collision with root package name */
    public final s f13937b;

    /* renamed from: c  reason: collision with root package name */
    public final C0650e f13938c;

    /* renamed from: d  reason: collision with root package name */
    public s f13939d;

    /* renamed from: e  reason: collision with root package name */
    public final int f13940e;

    /* renamed from: f  reason: collision with root package name */
    public final int f13941f;

    /* renamed from: g  reason: collision with root package name */
    public final int f13942g;

    public C0647b(s sVar, s sVar2, C0650e eVar, s sVar3, int i6) {
        Objects.requireNonNull(sVar, "start cannot be null");
        Objects.requireNonNull(sVar2, "end cannot be null");
        Objects.requireNonNull(eVar, "validator cannot be null");
        this.f13936a = sVar;
        this.f13937b = sVar2;
        this.f13939d = sVar3;
        this.f13940e = i6;
        this.f13938c = eVar;
        if (sVar3 != null && sVar.f14024a.compareTo(sVar3.f14024a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        } else if (sVar3 != null && sVar3.f14024a.compareTo(sVar2.f14024a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        } else if (i6 < 0 || i6 > C.g((Calendar) null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        } else {
            this.f13942g = sVar.e(sVar2) + 1;
            this.f13941f = (sVar2.f14026c - sVar.f14026c) + 1;
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0647b)) {
            return false;
        }
        C0647b bVar = (C0647b) obj;
        if (!this.f13936a.equals(bVar.f13936a) || !this.f13937b.equals(bVar.f13937b) || !Objects.equals(this.f13939d, bVar.f13939d) || this.f13940e != bVar.f13940e || !this.f13938c.equals(bVar.f13938c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        s sVar = this.f13939d;
        Integer valueOf = Integer.valueOf(this.f13940e);
        C0650e eVar = this.f13938c;
        return Arrays.hashCode(new Object[]{this.f13936a, this.f13937b, sVar, valueOf, eVar});
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f13936a, 0);
        parcel.writeParcelable(this.f13937b, 0);
        parcel.writeParcelable(this.f13939d, 0);
        parcel.writeParcelable(this.f13938c, 0);
        parcel.writeInt(this.f13940e);
    }
}
