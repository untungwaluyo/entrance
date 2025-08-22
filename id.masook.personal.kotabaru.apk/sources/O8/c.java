package O8;

import N8.a;
import Q8.t;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTime;
import org.joda.time.Instant;
import org.joda.time.base.BaseDateTime;

public abstract class c implements Comparable {
    public abstract a a();

    public abstract long b();

    /* JADX WARNING: type inference failed for: r0v0, types: [org.joda.time.base.BaseDateTime, org.joda.time.DateTime] */
    public DateTime c() {
        BaseDateTime baseDateTime = (BaseDateTime) this;
        return new BaseDateTime(baseDateTime.b(), baseDateTime.a().n());
    }

    public final int compareTo(Object obj) {
        int i6;
        c cVar = (c) obj;
        if (this == cVar || b() == cVar.b()) {
            return 0;
        }
        if (i6 < 0) {
            return -1;
        }
        return 1;
    }

    public Instant d() {
        return new Instant(b());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (b() != cVar.b() || !J1.g(a(), cVar.a())) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return a().hashCode() + ((int) (b() ^ (b() >>> 32)));
    }

    public String toString() {
        return t.f4950E.c(this);
    }
}
