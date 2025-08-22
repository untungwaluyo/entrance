package org.joda.time.field;

import N8.d;
import org.joda.time.DateTimeFieldType;

public abstract class b extends a {

    /* renamed from: b  reason: collision with root package name */
    public final N8.b f21592b;

    public b(N8.b bVar, DateTimeFieldType dateTimeFieldType) {
        super(dateTimeFieldType);
        if (bVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        } else if (bVar.B()) {
            this.f21592b = bVar;
        } else {
            throw new IllegalArgumentException("The field must be supported");
        }
    }

    public final boolean A() {
        return this.f21592b.A();
    }

    public d l() {
        return this.f21592b.l();
    }

    public int o() {
        return this.f21592b.o();
    }

    public int t() {
        return this.f21592b.t();
    }

    public d x() {
        return this.f21592b.x();
    }
}
