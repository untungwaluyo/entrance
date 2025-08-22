package org.joda.time;

import N8.a;
import O8.c;
import java.io.Serializable;
import org.joda.time.chrono.ISOChronology;

public final class Instant extends c implements Serializable {
    private static final long serialVersionUID = 3299096530934209741L;
    private final long iMillis;

    static {
        new Instant(0);
    }

    public Instant(long j) {
        this.iMillis = j;
    }

    public final a a() {
        return ISOChronology.f21500K;
    }

    public final long b() {
        return this.iMillis;
    }

    public final Instant d() {
        return this;
    }
}
