package org.joda.time.field;

import N8.d;
import com.google.android.gms.internal.measurement.J1;
import java.io.Serializable;
import org.joda.time.DurationFieldType;

public final class MillisDurationField extends d implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final MillisDurationField f21586a = new MillisDurationField();
    private static final long serialVersionUID = 2656707858124633367L;

    private MillisDurationField() {
    }

    private Object readResolve() {
        return f21586a;
    }

    public final long a(int i6, long j) {
        return J1.p(j, (long) i6);
    }

    public final long b(long j, long j5) {
        return J1.p(j, j5);
    }

    public final int c(long j, long j5) {
        return J1.r(J1.q(j, j5));
    }

    public final int compareTo(Object obj) {
        int i6 = (1 > ((d) obj).f() ? 1 : (1 == ((d) obj).f() ? 0 : -1));
        if (i6 == 0) {
            return 0;
        }
        if (i6 < 0) {
            return -1;
        }
        return 1;
    }

    public final long d(long j, long j5) {
        return J1.q(j, j5);
    }

    public final DurationFieldType e() {
        return DurationFieldType.f21412l;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof MillisDurationField)) {
            return false;
        }
        ((MillisDurationField) obj).getClass();
        return true;
    }

    public final long f() {
        return 1;
    }

    public final boolean g() {
        return true;
    }

    public final boolean h() {
        return true;
    }

    public final int hashCode() {
        return (int) 1;
    }

    public final String toString() {
        return "DurationField[millis]";
    }
}
