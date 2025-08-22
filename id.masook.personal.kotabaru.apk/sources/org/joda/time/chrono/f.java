package org.joda.time.chrono;

import org.joda.time.DateTimeZone;
import org.joda.time.Instant;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final DateTimeZone f21545a;

    /* renamed from: b  reason: collision with root package name */
    public final Instant f21546b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21547c;

    public f(DateTimeZone dateTimeZone, Instant instant, int i6) {
        this.f21545a = dateTimeZone;
        this.f21546b = instant;
        this.f21547c = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        Instant instant = fVar.f21546b;
        Instant instant2 = this.f21546b;
        if (instant2 == null) {
            if (instant != null) {
                return false;
            }
        } else if (!instant2.equals(instant)) {
            return false;
        }
        if (this.f21547c != fVar.f21547c) {
            return false;
        }
        DateTimeZone dateTimeZone = fVar.f21545a;
        DateTimeZone dateTimeZone2 = this.f21545a;
        if (dateTimeZone2 == null) {
            if (dateTimeZone != null) {
                return false;
            }
        } else if (!dateTimeZone2.equals(dateTimeZone)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        Instant instant = this.f21546b;
        if (instant == null) {
            i6 = 0;
        } else {
            i6 = instant.hashCode();
        }
        int i10 = (((i6 + 31) * 31) + this.f21547c) * 31;
        DateTimeZone dateTimeZone = this.f21545a;
        if (dateTimeZone != null) {
            i9 = dateTimeZone.hashCode();
        }
        return i10 + i9;
    }
}
