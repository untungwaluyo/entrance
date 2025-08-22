package org.joda.time.field;

import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DurationFieldType;

public class PreciseDurationField extends BaseDurationField {
    private static final long serialVersionUID = -8346152187724495365L;
    private final long iUnitMillis;

    public PreciseDurationField(DurationFieldType durationFieldType, long j) {
        super(durationFieldType);
        this.iUnitMillis = j;
    }

    public final long a(int i6, long j) {
        return J1.p(j, ((long) i6) * this.iUnitMillis);
    }

    public final long b(long j, long j5) {
        long j9 = this.iUnitMillis;
        if (j9 != 1) {
            if (j5 == 1) {
                j5 = j9;
            } else {
                long j10 = 0;
                if (!(j5 == 0 || j9 == 0)) {
                    j10 = j5 * j9;
                    if (j10 / j9 != j5 || ((j5 == Long.MIN_VALUE && j9 == -1) || (j9 == Long.MIN_VALUE && j5 == -1))) {
                        throw new ArithmeticException("Multiplication overflows a long: " + j5 + " * " + j9);
                    }
                }
                j5 = j10;
            }
        }
        return J1.p(j, j5);
    }

    public final long d(long j, long j5) {
        return J1.q(j, j5) / this.iUnitMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreciseDurationField)) {
            return false;
        }
        PreciseDurationField preciseDurationField = (PreciseDurationField) obj;
        if (e() == preciseDurationField.e() && this.iUnitMillis == preciseDurationField.iUnitMillis) {
            return true;
        }
        return false;
    }

    public final long f() {
        return this.iUnitMillis;
    }

    public final boolean g() {
        return true;
    }

    public final int hashCode() {
        long j = this.iUnitMillis;
        return e().hashCode() + ((int) (j ^ (j >>> 32)));
    }
}
