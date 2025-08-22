package org.joda.time.field;

import org.joda.time.DurationFieldType;

final class ImpreciseDateTimeField$LinkedDurationField extends BaseDurationField {
    private static final long serialVersionUID = -203813474600094134L;
    final /* synthetic */ d this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ImpreciseDateTimeField$LinkedDurationField(d dVar, DurationFieldType durationFieldType) {
        super(durationFieldType);
        this.this$0 = dVar;
    }

    public final long a(int i6, long j) {
        return this.this$0.a(i6, j);
    }

    public final long b(long j, long j5) {
        return this.this$0.b(j, j5);
    }

    public final int c(long j, long j5) {
        return this.this$0.j(j, j5);
    }

    public final long d(long j, long j5) {
        return this.this$0.k(j, j5);
    }

    public final long f() {
        return this.this$0.f21598b;
    }

    public final boolean g() {
        return false;
    }
}
