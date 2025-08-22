package O8;

import N8.a;
import N8.b;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;
import org.joda.time.LocalTime;

public abstract class d implements Comparable {
    private static final long serialVersionUID = 276453175381783L;

    /* renamed from: a */
    public int compareTo(d dVar) {
        if (this == dVar) {
            return 0;
        }
        if (k() == dVar.k()) {
            int k2 = k();
            int i6 = 0;
            while (i6 < k2) {
                if (e(i6) == dVar.e(i6)) {
                    i6++;
                } else {
                    throw new ClassCastException("ReadablePartial objects must have matching field types");
                }
            }
            int k5 = k();
            for (int i9 = 0; i9 < k5; i9++) {
                if (f(i9) > dVar.f(i9)) {
                    return 1;
                }
                if (f(i9) < dVar.f(i9)) {
                    return -1;
                }
            }
            return 0;
        }
        throw new ClassCastException("ReadablePartial objects must have matching field types");
    }

    public abstract int b(DateTimeFieldType dateTimeFieldType);

    public abstract a c();

    public abstract b d(int i6, a aVar);

    public final DateTimeFieldType e(int i6) {
        return d(i6, c()).y();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (k() != dVar.k()) {
            return false;
        }
        int k2 = k();
        for (int i6 = 0; i6 < k2; i6++) {
            if (f(i6) != dVar.f(i6) || e(i6) != dVar.e(i6)) {
                return false;
            }
        }
        return J1.g(c(), dVar.c());
    }

    public abstract int f(int i6);

    public final boolean g(LocalTime localTime) {
        if (localTime == null) {
            throw new IllegalArgumentException("Partial cannot be null");
        } else if (compareTo(localTime) > 0) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean h(LocalTime localTime) {
        if (localTime == null) {
            throw new IllegalArgumentException("Partial cannot be null");
        } else if (compareTo(localTime) < 0) {
            return true;
        } else {
            return false;
        }
    }

    public int hashCode() {
        int k2 = k();
        int i6 = 157;
        for (int i9 = 0; i9 < k2; i9++) {
            int f9 = f(i9);
            i6 = e(i9).hashCode() + ((f9 + (i6 * 23)) * 23);
        }
        return c().hashCode() + i6;
    }

    public final boolean i(LocalTime localTime) {
        if (localTime == null) {
            throw new IllegalArgumentException("Partial cannot be null");
        } else if (compareTo(localTime) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public abstract boolean j(DateTimeFieldType dateTimeFieldType);

    public abstract int k();
}
