package org.joda.time;

import N8.a;
import N8.b;
import N8.c;
import O8.d;
import Q8.t;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.j;
import org.joda.time.chrono.ISOChronology;

public final class LocalDateTime extends d implements Serializable {
    private static final long serialVersionUID = -268716875315837168L;
    private final a iChronology;
    private final long iLocalMillis;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LocalDateTime() {
        this(System.currentTimeMillis(), ISOChronology.U());
        AtomicReference atomicReference = c.f4379a;
    }

    private Object readResolve() {
        a aVar = this.iChronology;
        if (aVar == null) {
            return new LocalDateTime(this.iLocalMillis, ISOChronology.f21500K);
        }
        DateTimeZone dateTimeZone = DateTimeZone.f21387a;
        DateTimeZone n5 = aVar.n();
        ((UTCDateTimeZone) dateTimeZone).getClass();
        if (!(n5 instanceof UTCDateTimeZone)) {
            return new LocalDateTime(this.iLocalMillis, this.iChronology.K());
        }
        return this;
    }

    public final int a(d dVar) {
        if (this == dVar) {
            return 0;
        }
        if (dVar instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) dVar;
            if (this.iChronology.equals(localDateTime.iChronology)) {
                long j = this.iLocalMillis;
                long j5 = localDateTime.iLocalMillis;
                if (j < j5) {
                    return -1;
                }
                if (j == j5) {
                    return 0;
                }
                return 1;
            }
        }
        return super.compareTo(dVar);
    }

    public final int b(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return dateTimeFieldType.b(this.iChronology).c(this.iLocalMillis);
        }
        throw new IllegalArgumentException("The DateTimeFieldType must not be null");
    }

    public final a c() {
        return this.iChronology;
    }

    public final b d(int i6, a aVar) {
        if (i6 == 0) {
            return aVar.M();
        }
        if (i6 == 1) {
            return aVar.z();
        }
        if (i6 == 2) {
            return aVar.e();
        }
        if (i6 == 3) {
            return aVar.u();
        }
        throw new IndexOutOfBoundsException(j.e(i6, "Invalid index: "));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.iChronology.equals(localDateTime.iChronology)) {
                if (this.iLocalMillis == localDateTime.iLocalMillis) {
                    return true;
                }
                return false;
            }
        }
        return super.equals(obj);
    }

    public final int f(int i6) {
        if (i6 == 0) {
            return this.iChronology.M().c(this.iLocalMillis);
        }
        if (i6 == 1) {
            return this.iChronology.z().c(this.iLocalMillis);
        }
        if (i6 == 2) {
            return this.iChronology.e().c(this.iLocalMillis);
        }
        if (i6 == 3) {
            return this.iChronology.u().c(this.iLocalMillis);
        }
        throw new IndexOutOfBoundsException(j.e(i6, "Invalid index: "));
    }

    public final int hashCode() {
        int hashCode = this.iChronology.M().y().hashCode();
        int c9 = this.iChronology.z().c(this.iLocalMillis);
        int hashCode2 = this.iChronology.z().y().hashCode();
        int c10 = this.iChronology.e().c(this.iLocalMillis);
        int hashCode3 = this.iChronology.e().y().hashCode();
        int c11 = this.iChronology.u().c(this.iLocalMillis);
        return this.iChronology.hashCode() + this.iChronology.u().y().hashCode() + ((c11 + ((hashCode3 + ((c10 + ((hashCode2 + ((c9 + ((hashCode + ((this.iChronology.M().c(this.iLocalMillis) + 3611) * 23)) * 23)) * 23)) * 23)) * 23)) * 23)) * 23);
    }

    public final boolean j(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            return false;
        }
        return dateTimeFieldType.b(this.iChronology).B();
    }

    public final int k() {
        return 4;
    }

    public final LocalDate l() {
        return new LocalDate(this.iLocalMillis, this.iChronology);
    }

    public final LocalTime m() {
        return new LocalTime(this.iLocalMillis, this.iChronology);
    }

    public final String toString() {
        return t.f4950E.d(this);
    }

    public LocalDateTime(long j, a aVar) {
        AtomicReference atomicReference = c.f4379a;
        aVar = aVar == null ? ISOChronology.U() : aVar;
        this.iLocalMillis = aVar.n().h(j, DateTimeZone.f21387a);
        this.iChronology = aVar.K();
    }
}
