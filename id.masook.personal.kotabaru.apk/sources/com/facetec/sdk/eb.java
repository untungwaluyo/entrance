package com.facetec.sdk;

import android.os.SystemClock;
import java.lang.reflect.Field;
import java.util.Objects;

public final class eb {

    /* renamed from: a  reason: collision with root package name */
    public static int f11105a;

    /* renamed from: c  reason: collision with root package name */
    public static int f11106c;

    /* renamed from: b  reason: collision with root package name */
    private final Field f11107b;

    public eb(Field field) {
        Objects.requireNonNull(field);
        this.f11107b = field;
    }

    public static int e() {
        int i6 = f11105a;
        int i9 = i6 % 5335085;
        f11105a = i6 + 1;
        if (i9 != 0) {
            return f11106c;
        }
        int elapsedRealtime = (int) SystemClock.elapsedRealtime();
        f11106c = elapsedRealtime;
        return elapsedRealtime;
    }

    public final String toString() {
        return this.f11107b.toString();
    }
}
