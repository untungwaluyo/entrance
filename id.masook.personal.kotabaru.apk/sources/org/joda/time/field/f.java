package org.joda.time.field;

import N8.d;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;

public class f extends g {

    /* renamed from: d  reason: collision with root package name */
    public final int f21603d;

    /* renamed from: e  reason: collision with root package name */
    public final d f21604e;

    public f(DateTimeFieldType dateTimeFieldType, d dVar, d dVar2) {
        super(dateTimeFieldType, dVar);
        if (dVar2.g()) {
            int f9 = (int) (dVar2.f() / this.f21605b);
            this.f21603d = f9;
            if (f9 >= 2) {
                this.f21604e = dVar2;
                return;
            }
            throw new IllegalArgumentException("The effective range must be at least 2");
        }
        throw new IllegalArgumentException("Range duration field must be precise");
    }

    public final long I(int i6, long j) {
        J1.t(this, i6, 0, this.f21603d - 1);
        return (((long) (i6 - c(j))) * this.f21605b) + j;
    }

    public final int c(long j) {
        int i6 = this.f21603d;
        long j5 = this.f21605b;
        if (j >= 0) {
            return (int) ((j / j5) % ((long) i6));
        }
        return (i6 - 1) + ((int) (((j + 1) / j5) % ((long) i6)));
    }

    public final int o() {
        return this.f21603d - 1;
    }

    public final d x() {
        return this.f21604e;
    }
}
