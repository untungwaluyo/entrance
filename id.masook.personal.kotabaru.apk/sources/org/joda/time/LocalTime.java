package org.joda.time;

import N8.a;
import N8.b;
import N8.c;
import O8.d;
import Q8.t;
import java.io.Serializable;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.j;
import org.joda.time.DateTimeFieldType;
import org.joda.time.chrono.ISOChronology;

public final class LocalTime extends d implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final HashSet f21425a;
    private static final long serialVersionUID = -12873158713873L;
    private final a iChronology;
    private final long iLocalMillis;

    static {
        new LocalTime(0);
        HashSet hashSet = new HashSet();
        f21425a = hashSet;
        hashSet.add(DurationFieldType.f21412l);
        hashSet.add(DurationFieldType.f21411k);
        hashSet.add(DurationFieldType.j);
        hashSet.add(DurationFieldType.f21410i);
    }

    public LocalTime(int i6) {
        ISOChronology iSOChronology = ISOChronology.f21500K;
        AtomicReference atomicReference = c.f4379a;
        if (iSOChronology == null) {
            ISOChronology.U();
        }
        long m4 = iSOChronology.m(0);
        this.iChronology = iSOChronology;
        this.iLocalMillis = m4;
    }

    public static LocalTime n(String str) {
        return t.f4978d0.a(str).m();
    }

    private Object readResolve() {
        a aVar = this.iChronology;
        if (aVar == null) {
            return new LocalTime(this.iLocalMillis, ISOChronology.f21500K);
        }
        DateTimeZone dateTimeZone = DateTimeZone.f21387a;
        DateTimeZone n5 = aVar.n();
        ((UTCDateTimeZone) dateTimeZone).getClass();
        if (!(n5 instanceof UTCDateTimeZone)) {
            return new LocalTime(this.iLocalMillis, this.iChronology.K());
        }
        return this;
    }

    public final int a(d dVar) {
        if (this == dVar) {
            return 0;
        }
        if (dVar instanceof LocalTime) {
            LocalTime localTime = (LocalTime) dVar;
            if (this.iChronology.equals(localTime.iChronology)) {
                long j = this.iLocalMillis;
                long j5 = localTime.iLocalMillis;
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
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The DateTimeFieldType must not be null");
        } else if (j(dateTimeFieldType)) {
            return dateTimeFieldType.b(this.iChronology).c(this.iLocalMillis);
        } else {
            throw new IllegalArgumentException("Field '" + dateTimeFieldType + "' is not supported");
        }
    }

    public final a c() {
        return this.iChronology;
    }

    public final b d(int i6, a aVar) {
        if (i6 == 0) {
            return aVar.q();
        }
        if (i6 == 1) {
            return aVar.x();
        }
        if (i6 == 2) {
            return aVar.C();
        }
        if (i6 == 3) {
            return aVar.v();
        }
        throw new IndexOutOfBoundsException(j.e(i6, "Invalid index: "));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.iChronology.equals(localTime.iChronology)) {
                if (this.iLocalMillis == localTime.iLocalMillis) {
                    return true;
                }
                return false;
            }
        }
        return super.equals(obj);
    }

    public final int f(int i6) {
        if (i6 == 0) {
            return this.iChronology.q().c(this.iLocalMillis);
        }
        if (i6 == 1) {
            return this.iChronology.x().c(this.iLocalMillis);
        }
        if (i6 == 2) {
            return this.iChronology.C().c(this.iLocalMillis);
        }
        if (i6 == 3) {
            return this.iChronology.v().c(this.iLocalMillis);
        }
        throw new IndexOutOfBoundsException(j.e(i6, "Invalid index: "));
    }

    public final int hashCode() {
        int hashCode = this.iChronology.q().y().hashCode();
        int c9 = this.iChronology.x().c(this.iLocalMillis);
        int hashCode2 = this.iChronology.x().y().hashCode();
        int c10 = this.iChronology.C().c(this.iLocalMillis);
        int hashCode3 = this.iChronology.C().y().hashCode();
        int c11 = this.iChronology.v().c(this.iLocalMillis);
        return this.iChronology.hashCode() + this.iChronology.v().y().hashCode() + ((c11 + ((hashCode3 + ((c10 + ((hashCode2 + ((c9 + ((hashCode + ((this.iChronology.q().c(this.iLocalMillis) + 3611) * 23)) * 23)) * 23)) * 23)) * 23)) * 23)) * 23);
    }

    public final boolean j(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            return false;
        }
        DateTimeFieldType.StandardDateTimeFieldType standardDateTimeFieldType = (DateTimeFieldType.StandardDateTimeFieldType) dateTimeFieldType;
        if (!m(standardDateTimeFieldType.x)) {
            return false;
        }
        DurationFieldType durationFieldType = standardDateTimeFieldType.f21386y;
        if (m(durationFieldType) || durationFieldType == DurationFieldType.f21408g) {
            return true;
        }
        return false;
    }

    public final int k() {
        return 4;
    }

    public final long l() {
        return this.iLocalMillis;
    }

    public final boolean m(DurationFieldType durationFieldType) {
        if (durationFieldType == null) {
            return false;
        }
        N8.d a3 = durationFieldType.a(this.iChronology);
        if (f21425a.contains(durationFieldType) || a3.f() < this.iChronology.h().f()) {
            return a3.h();
        }
        return false;
    }

    public final LocalTime o(int i6) {
        if (i6 == 0) {
            return this;
        }
        long a3 = this.iChronology.y().a(i6, this.iLocalMillis);
        if (a3 == this.iLocalMillis) {
            return this;
        }
        return new LocalTime(a3, this.iChronology);
    }

    public final String p() {
        return org.joda.time.format.a.a("HH:mm").d(this);
    }

    public final String toString() {
        return t.f4946A.d(this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LocalTime() {
        this(System.currentTimeMillis(), ISOChronology.U());
        AtomicReference atomicReference = c.f4379a;
    }

    public LocalTime(long j, a aVar) {
        AtomicReference atomicReference = c.f4379a;
        aVar = aVar == null ? ISOChronology.U() : aVar;
        long h5 = aVar.n().h(j, DateTimeZone.f21387a);
        a K9 = aVar.K();
        this.iLocalMillis = (long) K9.u().c(h5);
        this.iChronology = K9;
    }
}
