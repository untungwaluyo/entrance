package org.joda.time.field;

import N8.d;
import org.joda.time.DurationFieldType;

public class ScaledDurationField extends DecoratedDurationField {
    private static final long serialVersionUID = -3205227092378684157L;
    private final int iScalar = 100;

    public ScaledDurationField(d dVar, DurationFieldType durationFieldType) {
        super(dVar, durationFieldType);
    }

    public final long a(int i6, long j) {
        return j().b(j, ((long) i6) * ((long) this.iScalar));
    }

    public final long b(long j, long j5) {
        int i6 = this.iScalar;
        if (i6 != -1) {
            if (i6 == 0) {
                j5 = 0;
            } else if (i6 != 1) {
                long j9 = (long) i6;
                long j10 = j5 * j9;
                if (j10 / j9 == j5) {
                    j5 = j10;
                } else {
                    throw new ArithmeticException("Multiplication overflows a long: " + j5 + " * " + i6);
                }
            }
        } else if (j5 != Long.MIN_VALUE) {
            j5 = -j5;
        } else {
            throw new ArithmeticException("Multiplication overflows a long: " + j5 + " * " + i6);
        }
        return j().b(j, j5);
    }

    public final int c(long j, long j5) {
        return j().c(j, j5) / this.iScalar;
    }

    public final long d(long j, long j5) {
        return j().d(j, j5) / ((long) this.iScalar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScaledDurationField)) {
            return false;
        }
        ScaledDurationField scaledDurationField = (ScaledDurationField) obj;
        if (j().equals(scaledDurationField.j()) && e() == scaledDurationField.e() && this.iScalar == scaledDurationField.iScalar) {
            return true;
        }
        return false;
    }

    public final long f() {
        return j().f() * ((long) this.iScalar);
    }

    public final int hashCode() {
        long j = (long) this.iScalar;
        return j().hashCode() + e().hashCode() + ((int) (j ^ (j >>> 32)));
    }
}
