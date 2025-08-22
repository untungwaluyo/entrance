package org.joda.time.field;

import N8.a;
import N8.b;
import com.google.android.gms.internal.measurement.J1;
import java.io.Serializable;

public abstract class AbstractReadableInstantFieldProperty implements Serializable {
    private static final long serialVersionUID = 1971226328211649661L;

    public abstract a a();

    public abstract b b();

    public abstract long c();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractReadableInstantFieldProperty)) {
            return false;
        }
        AbstractReadableInstantFieldProperty abstractReadableInstantFieldProperty = (AbstractReadableInstantFieldProperty) obj;
        if (b().c(c()) != abstractReadableInstantFieldProperty.b().c(abstractReadableInstantFieldProperty.c()) || !b().y().equals(abstractReadableInstantFieldProperty.b().y()) || !J1.g(a(), abstractReadableInstantFieldProperty.a())) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return a().hashCode() + b().y().hashCode() + (b().c(c()) * 17);
    }

    public final String toString() {
        return "Property[" + b().w() + "]";
    }
}
