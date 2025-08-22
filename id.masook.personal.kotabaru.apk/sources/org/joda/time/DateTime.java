package org.joda.time;

import N8.a;
import Q8.C0157a;
import Q8.t;
import java.io.Serializable;
import org.joda.time.base.BaseDateTime;
import org.joda.time.chrono.ISOChronology;

public final class DateTime extends BaseDateTime implements Serializable {
    private static final long serialVersionUID = -5171125899451703815L;

    public DateTime(long j) {
        super(j, (a) ISOChronology.U());
    }

    public static DateTime l(String str) {
        C0157a aVar = t.e0;
        if (!aVar.f4895d) {
            aVar = new C0157a(aVar.f4892a, aVar.f4893b, aVar.f4894c, true, aVar.f4896e, (DateTimeZone) null);
        }
        return m(str, aVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: org.joda.time.base.BaseDateTime} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: org.joda.time.DateTime} */
    /* JADX WARNING: type inference failed for: r5v4, types: [org.joda.time.base.BaseDateTime, org.joda.time.DateTime] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.joda.time.DateTime m(java.lang.String r5, Q8.C0157a r6) {
        /*
            Q8.v r0 = r6.f4893b
            if (r0 == 0) goto L_0x0074
            r1 = 0
            N8.a r1 = r6.f(r1)
            Q8.q r2 = new Q8.q
            java.util.Locale r3 = r6.f4894c
            r2.<init>(r1, r3)
            r3 = 0
            int r0 = r0.d(r2, r5, r3)
            if (r0 < 0) goto L_0x0069
            int r3 = r5.length()
            if (r0 < r3) goto L_0x006a
            long r3 = r2.b(r5)
            boolean r5 = r6.f4895d
            if (r5 == 0) goto L_0x0036
            java.lang.Integer r5 = r2.f4938e
            if (r5 == 0) goto L_0x0036
            int r5 = r5.intValue()
            org.joda.time.DateTimeZone r5 = org.joda.time.DateTimeZone.d(r5)
            N8.a r1 = r1.L(r5)
            goto L_0x003e
        L_0x0036:
            org.joda.time.DateTimeZone r5 = r2.f4937d
            if (r5 == 0) goto L_0x003e
            N8.a r1 = r1.L(r5)
        L_0x003e:
            org.joda.time.DateTime r5 = new org.joda.time.DateTime
            r5.<init>((long) r3, (N8.a) r1)
            org.joda.time.DateTimeZone r6 = r6.f4897f
            if (r6 == 0) goto L_0x0068
            N8.a r0 = r5.a()
            N8.a r6 = r0.L(r6)
            java.util.concurrent.atomic.AtomicReference r0 = N8.c.f4379a
            if (r6 != 0) goto L_0x0057
            org.joda.time.chrono.ISOChronology r6 = org.joda.time.chrono.ISOChronology.U()
        L_0x0057:
            N8.a r0 = r5.a()
            if (r6 != r0) goto L_0x005e
            goto L_0x0068
        L_0x005e:
            org.joda.time.DateTime r0 = new org.joda.time.DateTime
            long r1 = r5.b()
            r0.<init>((long) r1, (N8.a) r6)
            r5 = r0
        L_0x0068:
            return r5
        L_0x0069:
            int r0 = ~r0
        L_0x006a:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = Q8.s.c(r0, r5)
            r6.<init>(r5)
            throw r6
        L_0x0074:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            java.lang.String r6 = "Parsing not supported"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.DateTime.m(java.lang.String, Q8.a):org.joda.time.DateTime");
    }

    public final DateTime c() {
        return this;
    }

    public final DateTime k(int i6) {
        if (i6 == 0) {
            return this;
        }
        return n(a().h().i(i6, b()));
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [org.joda.time.base.BaseDateTime, org.joda.time.DateTime] */
    public final DateTime n(long j) {
        if (j == b()) {
            return this;
        }
        return new BaseDateTime(j, a());
    }

    public DateTime() {
    }
}
