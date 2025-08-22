package org.joda.time.field;

import com.google.android.gms.internal.measurement.J1;
import org.joda.time.DateTimeFieldType;

public abstract class d extends a {

    /* renamed from: b  reason: collision with root package name */
    public final long f21598b;

    /* renamed from: c  reason: collision with root package name */
    public final N8.d f21599c;

    public d(DateTimeFieldType dateTimeFieldType, long j) {
        super(dateTimeFieldType);
        this.f21598b = j;
        this.f21599c = new ImpreciseDateTimeField$LinkedDurationField(this, dateTimeFieldType.a());
    }

    public final int j(long j, long j5) {
        return J1.r(k(j, j5));
    }

    public final N8.d l() {
        return this.f21599c;
    }
}
