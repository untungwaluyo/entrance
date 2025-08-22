package org.joda.time;

import N8.a;
import N8.b;
import N8.c;
import O8.d;
import P8.e;
import P8.g;
import Q8.t;
import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.j;
import org.joda.time.DateTimeFieldType;
import org.joda.time.chrono.ISOChronology;

public final class LocalDate extends d implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final HashSet f21423b;
    private static final long serialVersionUID = -8775358157899L;

    /* renamed from: a  reason: collision with root package name */
    public transient int f21424a;
    private final a iChronology;
    private final long iLocalMillis;

    static {
        HashSet hashSet = new HashSet();
        f21423b = hashSet;
        hashSet.add(DurationFieldType.f21408g);
        hashSet.add(DurationFieldType.f21407f);
        hashSet.add(DurationFieldType.f21406e);
        hashSet.add(DurationFieldType.f21404c);
        hashSet.add(DurationFieldType.f21405d);
        hashSet.add(DurationFieldType.f21403b);
        hashSet.add(DurationFieldType.f21402a);
    }

    public LocalDate(int i6, int i9, int i10) {
        ISOChronology iSOChronology = ISOChronology.f21500K;
        AtomicReference atomicReference = c.f4379a;
        a K9 = (iSOChronology == null ? ISOChronology.U() : iSOChronology).K();
        long l5 = K9.l(i6, i9, i10, 0);
        this.iChronology = K9;
        this.iLocalMillis = l5;
    }

    private Object readResolve() {
        a aVar = this.iChronology;
        if (aVar == null) {
            return new LocalDate(this.iLocalMillis, ISOChronology.f21500K);
        }
        DateTimeZone dateTimeZone = DateTimeZone.f21387a;
        DateTimeZone n5 = aVar.n();
        ((UTCDateTimeZone) dateTimeZone).getClass();
        if (!(n5 instanceof UTCDateTimeZone)) {
            return new LocalDate(this.iLocalMillis, this.iChronology.K());
        }
        return this;
    }

    public final int a(d dVar) {
        if (this == dVar) {
            return 0;
        }
        if (dVar instanceof LocalDate) {
            LocalDate localDate = (LocalDate) dVar;
            if (this.iChronology.equals(localDate.iChronology)) {
                long j = this.iLocalMillis;
                long j5 = localDate.iLocalMillis;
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
            return aVar.M();
        }
        if (i6 == 1) {
            return aVar.z();
        }
        if (i6 == 2) {
            return aVar.e();
        }
        throw new IndexOutOfBoundsException(j.e(i6, "Invalid index: "));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDate) {
            LocalDate localDate = (LocalDate) obj;
            if (this.iChronology.equals(localDate.iChronology)) {
                if (this.iLocalMillis == localDate.iLocalMillis) {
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
        throw new IndexOutOfBoundsException(j.e(i6, "Invalid index: "));
    }

    public final int hashCode() {
        int i6 = this.f21424a;
        if (i6 != 0) {
            return i6;
        }
        int hashCode = super.hashCode();
        this.f21424a = hashCode;
        return hashCode;
    }

    public final boolean j(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            return false;
        }
        HashSet hashSet = f21423b;
        DurationFieldType durationFieldType = ((DateTimeFieldType.StandardDateTimeFieldType) dateTimeFieldType).x;
        if (hashSet.contains(durationFieldType) || durationFieldType.a(this.iChronology).f() >= this.iChronology.h().f()) {
            return dateTimeFieldType.b(this.iChronology).B();
        }
        return false;
    }

    public final int k() {
        return 3;
    }

    public final long l() {
        return this.iLocalMillis;
    }

    public final int m() {
        return this.iChronology.M().c(this.iLocalMillis);
    }

    public final String toString() {
        return t.f4989o.d(this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LocalDate() {
        this(System.currentTimeMillis(), ISOChronology.U());
        AtomicReference atomicReference = c.f4379a;
    }

    public LocalDate(long j, a aVar) {
        AtomicReference atomicReference = c.f4379a;
        aVar = aVar == null ? ISOChronology.U() : aVar;
        long h5 = aVar.n().h(j, DateTimeZone.f21387a);
        a K9 = aVar.K();
        this.iLocalMillis = K9.e().E(h5);
        this.iChronology = K9;
    }

    public LocalDate(Date date) {
        D8.a aVar = P8.c.f4656a;
        g gVar = (g) ((e) aVar.f672d).b(date.getClass());
        if (gVar != null) {
            a a3 = gVar.a(date);
            AtomicReference atomicReference = c.f4379a;
            a K9 = a3.K();
            this.iChronology = K9;
            int[] c9 = gVar.c(this, date, a3, t.f4974b0);
            this.iLocalMillis = K9.l(c9[0], c9[1], c9[2], 0);
            return;
        }
        throw new IllegalArgumentException("No partial converter found for type: ".concat(date.getClass().getName()));
    }
}
