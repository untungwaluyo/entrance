package org.joda.time.base;

import java.io.Serializable;
import org.joda.time.DurationFieldType;
import org.joda.time.PeriodType;

public abstract class BaseSingleFieldPeriod implements Comparable<BaseSingleFieldPeriod>, Serializable {
    private static final long serialVersionUID = 9386874258972L;
    private volatile int iPeriod;

    public BaseSingleFieldPeriod(int i6) {
        this.iPeriod = i6;
    }

    public abstract DurationFieldType a();

    public abstract PeriodType b();

    public final int c() {
        return this.iPeriod;
    }

    public final int compareTo(Object obj) {
        BaseSingleFieldPeriod baseSingleFieldPeriod = (BaseSingleFieldPeriod) obj;
        if (baseSingleFieldPeriod.getClass() == getClass()) {
            int i6 = baseSingleFieldPeriod.iPeriod;
            int i9 = this.iPeriod;
            if (i9 > i6) {
                return 1;
            }
            if (i9 < i6) {
                return -1;
            }
            return 0;
        }
        throw new ClassCastException(getClass() + " cannot be compared to " + baseSingleFieldPeriod.getClass());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseSingleFieldPeriod)) {
            return false;
        }
        BaseSingleFieldPeriod baseSingleFieldPeriod = (BaseSingleFieldPeriod) obj;
        if (baseSingleFieldPeriod.b() == b() && baseSingleFieldPeriod.iPeriod == this.iPeriod) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode() + ((459 + this.iPeriod) * 27);
    }
}
