package org.joda.time.field;

import N8.d;
import java.io.Serializable;
import java.util.HashMap;
import org.joda.time.DurationFieldType;

public final class UnsupportedDurationField extends d implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static HashMap f21590a = null;
    private static final long serialVersionUID = -6390301302770925357L;
    private final DurationFieldType iType;

    public UnsupportedDurationField(DurationFieldType durationFieldType) {
        this.iType = durationFieldType;
    }

    public static synchronized UnsupportedDurationField j(DurationFieldType durationFieldType) {
        UnsupportedDurationField unsupportedDurationField;
        synchronized (UnsupportedDurationField.class) {
            try {
                HashMap hashMap = f21590a;
                if (hashMap == null) {
                    f21590a = new HashMap(7);
                    unsupportedDurationField = null;
                } else {
                    unsupportedDurationField = (UnsupportedDurationField) hashMap.get(durationFieldType);
                }
                if (unsupportedDurationField == null) {
                    unsupportedDurationField = new UnsupportedDurationField(durationFieldType);
                    f21590a.put(durationFieldType, unsupportedDurationField);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return unsupportedDurationField;
    }

    private Object readResolve() {
        return j(this.iType);
    }

    public final long a(int i6, long j) {
        throw k();
    }

    public final long b(long j, long j5) {
        throw k();
    }

    public final int c(long j, long j5) {
        throw k();
    }

    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        d dVar = (d) obj;
        return 0;
    }

    public final long d(long j, long j5) {
        throw k();
    }

    public final DurationFieldType e() {
        return this.iType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnsupportedDurationField)) {
            return false;
        }
        UnsupportedDurationField unsupportedDurationField = (UnsupportedDurationField) obj;
        if (unsupportedDurationField.iType.b() != null) {
            return unsupportedDurationField.iType.b().equals(this.iType.b());
        }
        if (this.iType.b() == null) {
            return true;
        }
        return false;
    }

    public final long f() {
        return 0;
    }

    public final boolean g() {
        return true;
    }

    public final boolean h() {
        return false;
    }

    public final int hashCode() {
        return this.iType.b().hashCode();
    }

    public final UnsupportedOperationException k() {
        return new UnsupportedOperationException(this.iType + " field is unsupported");
    }

    public final String toString() {
        return "UnsupportedDurationField[" + this.iType.b() + ']';
    }
}
