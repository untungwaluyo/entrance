package org.joda.time.field;

import N8.d;
import org.joda.time.DurationFieldType;

public abstract class DecoratedDurationField extends BaseDurationField {
    private static final long serialVersionUID = 8019982251647420015L;
    private final d iField;

    public DecoratedDurationField(d dVar, DurationFieldType durationFieldType) {
        super(durationFieldType);
        if (dVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        } else if (dVar.h()) {
            this.iField = dVar;
        } else {
            throw new IllegalArgumentException("The field must be supported");
        }
    }

    public long f() {
        return this.iField.f();
    }

    public final boolean g() {
        return this.iField.g();
    }

    public final d j() {
        return this.iField;
    }
}
