package org.joda.time.base;

import N8.c;
import O8.a;
import P8.e;
import P8.f;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.BuddhistChronology;
import org.joda.time.chrono.ISOChronology;

public abstract class BaseDateTime extends a implements Serializable {
    private static final long serialVersionUID = -6728882245981L;
    private volatile N8.a iChronology;
    private volatile long iMillis;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public BaseDateTime() {
        this(System.currentTimeMillis(), (N8.a) ISOChronology.U());
        AtomicReference atomicReference = c.f4379a;
    }

    public final N8.a a() {
        return this.iChronology;
    }

    public final long b() {
        return this.iMillis;
    }

    public final void h() {
        if (this.iMillis == Long.MIN_VALUE || this.iMillis == Long.MAX_VALUE) {
            this.iChronology = this.iChronology.K();
        }
    }

    public void i(N8.a aVar) {
        AtomicReference atomicReference = c.f4379a;
        if (aVar == null) {
            aVar = ISOChronology.U();
        }
        this.iChronology = aVar;
    }

    public void j(long j) {
        this.iMillis = j;
    }

    public BaseDateTime(long j, DateTimeZone dateTimeZone) {
        this(j, (N8.a) ISOChronology.V(dateTimeZone));
    }

    public BaseDateTime(long j, N8.a aVar) {
        AtomicReference atomicReference = c.f4379a;
        this.iChronology = aVar == null ? ISOChronology.U() : aVar;
        this.iMillis = j;
        h();
    }

    public BaseDateTime(Object obj) {
        D8.a aVar = P8.c.f4656a;
        f fVar = (f) ((e) aVar.f671c).b(obj.getClass());
        if (fVar != null) {
            N8.a a3 = fVar.a(obj);
            AtomicReference atomicReference = c.f4379a;
            this.iChronology = a3;
            this.iMillis = fVar.d(obj, (N8.a) null);
            h();
            return;
        }
        throw new IllegalArgumentException("No instant converter found for type: ".concat(obj.getClass().getName()));
    }

    public BaseDateTime(BuddhistChronology buddhistChronology) {
        AtomicReference atomicReference = c.f4379a;
        this.iChronology = buddhistChronology;
        this.iMillis = this.iChronology.k(1);
        h();
    }
}
