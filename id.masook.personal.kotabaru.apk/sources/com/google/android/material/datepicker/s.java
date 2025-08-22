package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import b3.C0362j;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

public final class s implements Comparable, Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new C0362j(13);

    /* renamed from: a  reason: collision with root package name */
    public final Calendar f14024a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14025b;

    /* renamed from: c  reason: collision with root package name */
    public final int f14026c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14027d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14028e;

    /* renamed from: f  reason: collision with root package name */
    public final long f14029f;

    /* renamed from: g  reason: collision with root package name */
    public String f14030g;

    public s(Calendar calendar) {
        calendar.set(5, 1);
        Calendar d9 = C.d(calendar);
        this.f14024a = d9;
        this.f14025b = d9.get(2);
        this.f14026c = d9.get(1);
        this.f14027d = d9.getMaximum(7);
        this.f14028e = d9.getActualMaximum(5);
        this.f14029f = d9.getTimeInMillis();
    }

    public static s b(int i6, int i9) {
        Calendar g5 = C.g((Calendar) null);
        g5.set(1, i6);
        g5.set(2, i9);
        return new s(g5);
    }

    public static s c(long j) {
        Calendar g5 = C.g((Calendar) null);
        g5.setTimeInMillis(j);
        return new s(g5);
    }

    /* renamed from: a */
    public final int compareTo(s sVar) {
        return this.f14024a.compareTo(sVar.f14024a);
    }

    public final String d() {
        String str;
        if (this.f14030g == null) {
            long timeInMillis = this.f14024a.getTimeInMillis();
            if (Build.VERSION.SDK_INT >= 24) {
                str = C.c("yMMMM", Locale.getDefault()).format(new Date(timeInMillis));
            } else {
                str = DateUtils.formatDateTime((Context) null, timeInMillis, 8228);
            }
            this.f14030g = str;
        }
        return this.f14030g;
    }

    public final int describeContents() {
        return 0;
    }

    public final int e(s sVar) {
        if (this.f14024a instanceof GregorianCalendar) {
            return (sVar.f14025b - this.f14025b) + ((sVar.f14026c - this.f14026c) * 12);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000a, code lost:
        r5 = (com.google.android.material.datepicker.s) r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof com.google.android.material.datepicker.s
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            com.google.android.material.datepicker.s r5 = (com.google.android.material.datepicker.s) r5
            int r1 = r5.f14025b
            int r3 = r4.f14025b
            if (r3 != r1) goto L_0x0019
            int r1 = r4.f14026c
            int r5 = r5.f14026c
            if (r1 != r5) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r0 = 0
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.s.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f14025b), Integer.valueOf(this.f14026c)});
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f14026c);
        parcel.writeInt(this.f14025b);
    }
}
