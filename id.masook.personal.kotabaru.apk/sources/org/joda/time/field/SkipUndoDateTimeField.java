package org.joda.time.field;

import N8.a;
import N8.b;
import N8.d;
import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;
import org.joda.time.chrono.BuddhistChronology;

public final class SkipUndoDateTimeField extends DelegatedDateTimeField {
    private static final long serialVersionUID = -5875876968979L;

    /* renamed from: a  reason: collision with root package name */
    public final transient int f21588a;
    private final a iChronology;
    private final int iSkip;

    public SkipUndoDateTimeField(BuddhistChronology buddhistChronology, b bVar) {
        super(bVar, (d) null, (DateTimeFieldType) null);
        this.iChronology = buddhistChronology;
        int t2 = super.t();
        if (t2 < 0) {
            this.f21588a = t2 + 1;
        } else if (t2 == 1) {
            this.f21588a = 0;
        } else {
            this.f21588a = t2;
        }
        this.iSkip = 0;
    }

    private Object readResolve() {
        return y().b(this.iChronology);
    }

    public final long I(int i6, long j) {
        J1.t(this, i6, this.f21588a, o());
        if (i6 <= this.iSkip) {
            i6--;
        }
        return super.I(i6, j);
    }

    public final int c(long j) {
        int c9 = super.c(j);
        if (c9 < this.iSkip) {
            return c9 + 1;
        }
        return c9;
    }

    public final int t() {
        return this.f21588a;
    }
}
