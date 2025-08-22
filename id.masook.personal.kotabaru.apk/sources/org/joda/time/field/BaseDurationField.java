package org.joda.time.field;

import N8.d;
import com.google.android.gms.internal.measurement.J1;
import java.io.Serializable;
import org.joda.time.DurationFieldType;

public abstract class BaseDurationField extends d implements Serializable {
    private static final long serialVersionUID = -2554245107589433218L;
    private final DurationFieldType iType;

    public BaseDurationField(DurationFieldType durationFieldType) {
        if (durationFieldType != null) {
            this.iType = durationFieldType;
            return;
        }
        throw new IllegalArgumentException("The type must not be null");
    }

    public int c(long j, long j5) {
        return J1.r(d(j, j5));
    }

    public final int compareTo(Object obj) {
        int i6 = (f() > ((d) obj).f() ? 1 : (f() == ((d) obj).f() ? 0 : -1));
        if (i6 == 0) {
            return 0;
        }
        if (i6 < 0) {
            return -1;
        }
        return 1;
    }

    public final DurationFieldType e() {
        return this.iType;
    }

    public final boolean h() {
        return true;
    }

    public final String toString() {
        return "DurationField[" + this.iType.b() + ']';
    }
}
