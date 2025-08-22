package org.joda.time.field;

import N8.a;
import N8.b;
import N8.d;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.chrono.JulianChronology;

public final class SkipDateTimeField extends DelegatedDateTimeField {
    private static final long serialVersionUID = -8869148464118507846L;

    /* renamed from: a  reason: collision with root package name */
    public final transient int f21587a;
    private final a iChronology;
    private final int iSkip;

    public SkipDateTimeField(JulianChronology julianChronology, b bVar) {
        super(bVar, (d) null, (DateTimeFieldType) null);
        this.iChronology = julianChronology;
        int t2 = super.t();
        if (t2 < 0) {
            this.f21587a = t2 - 1;
        } else if (t2 == 0) {
            this.f21587a = 1;
        } else {
            this.f21587a = t2;
        }
        this.iSkip = 0;
    }

    private Object readResolve() {
        return y().b(this.iChronology);
    }

    public final long I(int i6, long j) {
        J1.t(this, i6, this.f21587a, o());
        int i9 = this.iSkip;
        if (i6 <= i9) {
            if (i6 != i9) {
                i6++;
            } else {
                throw new IllegalFieldValueException(DateTimeFieldType.f21368e, Integer.valueOf(i6), (Integer) null, (Integer) null);
            }
        }
        return super.I(i6, j);
    }

    public final int c(long j) {
        int c9 = super.c(j);
        if (c9 <= this.iSkip) {
            return c9 - 1;
        }
        return c9;
    }

    public final int t() {
        return this.f21587a;
    }
}
