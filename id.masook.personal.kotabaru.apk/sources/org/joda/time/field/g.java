package org.joda.time.field;

import N8.d;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;

public abstract class g extends a {

    /* renamed from: b  reason: collision with root package name */
    public final long f21605b;

    /* renamed from: c  reason: collision with root package name */
    public final d f21606c;

    public g(DateTimeFieldType dateTimeFieldType, d dVar) {
        super(dateTimeFieldType);
        if (dVar.g()) {
            long f9 = dVar.f();
            this.f21605b = f9;
            if (f9 >= 1) {
                this.f21606c = dVar;
                return;
            }
            throw new IllegalArgumentException("The unit milliseconds must be at least 1");
        }
        throw new IllegalArgumentException("Unit duration field must be precise");
    }

    public final boolean A() {
        return false;
    }

    public long C(long j) {
        long j5 = this.f21605b;
        if (j >= 0) {
            return j % j5;
        }
        return (((j + 1) % j5) + j5) - 1;
    }

    public long D(long j) {
        long j5 = this.f21605b;
        if (j <= 0) {
            return j - (j % j5);
        }
        long j9 = j - 1;
        return (j9 - (j9 % j5)) + j5;
    }

    public long E(long j) {
        long j5 = this.f21605b;
        if (j >= 0) {
            return j - (j % j5);
        }
        long j9 = j + 1;
        return (j9 - (j9 % j5)) - j5;
    }

    public long I(int i6, long j) {
        J1.t(this, i6, t(), s(j, i6));
        return (((long) (i6 - c(j))) * this.f21605b) + j;
    }

    public final d l() {
        return this.f21606c;
    }

    public int t() {
        return 0;
    }
}
