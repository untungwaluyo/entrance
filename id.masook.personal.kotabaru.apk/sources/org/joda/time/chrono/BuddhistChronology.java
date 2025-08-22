package org.joda.time.chrono;

import N8.a;
import N8.b;
import N8.d;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.field.DelegatedDateTimeField;
import org.joda.time.field.SkipUndoDateTimeField;
import org.joda.time.field.UnsupportedDurationField;
import org.joda.time.field.c;
import org.joda.time.field.e;
import org.joda.time.field.h;

public final class BuddhistChronology extends AssembledChronology {

    /* renamed from: K  reason: collision with root package name */
    public static final i f21493K = new i();

    /* renamed from: L  reason: collision with root package name */
    public static final ConcurrentHashMap f21494L = new ConcurrentHashMap();

    /* renamed from: M  reason: collision with root package name */
    public static final BuddhistChronology f21495M = U(DateTimeZone.f21387a);
    private static final long serialVersionUID = -3474595157769370126L;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: org.joda.time.chrono.AssembledChronology} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: org.joda.time.chrono.BuddhistChronology} */
    /* JADX WARNING: type inference failed for: r1v2, types: [org.joda.time.chrono.AssembledChronology, N8.a, org.joda.time.chrono.BuddhistChronology] */
    /* JADX WARNING: type inference failed for: r3v2, types: [org.joda.time.base.BaseDateTime, org.joda.time.DateTime] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.joda.time.chrono.BuddhistChronology U(org.joda.time.DateTimeZone r5) {
        /*
            if (r5 != 0) goto L_0x0006
            org.joda.time.DateTimeZone r5 = org.joda.time.DateTimeZone.f()
        L_0x0006:
            java.util.concurrent.ConcurrentHashMap r0 = f21494L
            java.lang.Object r1 = r0.get(r5)
            org.joda.time.chrono.BuddhistChronology r1 = (org.joda.time.chrono.BuddhistChronology) r1
            if (r1 != 0) goto L_0x0036
            org.joda.time.chrono.BuddhistChronology r1 = new org.joda.time.chrono.BuddhistChronology
            r2 = 0
            r3 = 4
            org.joda.time.chrono.GJChronology r3 = org.joda.time.chrono.GJChronology.X(r5, r2, r3)
            r1.<init>(r3, r2)
            org.joda.time.DateTime r3 = new org.joda.time.DateTime
            r3.<init>((org.joda.time.chrono.BuddhistChronology) r1)
            org.joda.time.chrono.BuddhistChronology r4 = new org.joda.time.chrono.BuddhistChronology
            org.joda.time.chrono.LimitChronology r1 = org.joda.time.chrono.LimitChronology.X(r1, r3, r2)
            java.lang.String r2 = ""
            r4.<init>(r1, r2)
            java.lang.Object r5 = r0.putIfAbsent(r5, r4)
            r1 = r5
            org.joda.time.chrono.BuddhistChronology r1 = (org.joda.time.chrono.BuddhistChronology) r1
            if (r1 == 0) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r1 = r4
        L_0x0036:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.chrono.BuddhistChronology.U(org.joda.time.DateTimeZone):org.joda.time.chrono.BuddhistChronology");
    }

    private Object readResolve() {
        a R4 = R();
        if (R4 == null) {
            return f21495M;
        }
        return U(R4.n());
    }

    public final a K() {
        return f21495M;
    }

    public final a L(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        if (dateTimeZone == n()) {
            return this;
        }
        return U(dateTimeZone);
    }

    public final void Q(a aVar) {
        if (S() == null) {
            aVar.f21525l = UnsupportedDurationField.j(DurationFieldType.f21402a);
            e eVar = new e(new SkipUndoDateTimeField(this, aVar.f21510E), 543);
            aVar.f21510E = eVar;
            aVar.f21511F = new DelegatedDateTimeField(eVar, aVar.f21525l, DateTimeFieldType.f21365b);
            aVar.f21507B = new e(new SkipUndoDateTimeField(this, aVar.f21507B), 543);
            c cVar = new c(new e(aVar.f21511F, 99), aVar.f21525l);
            aVar.f21513H = cVar;
            aVar.f21524k = cVar.f21594d;
            aVar.f21512G = new e(new h(cVar), DateTimeFieldType.f21367d, 1);
            b bVar = aVar.f21507B;
            d dVar = aVar.f21524k;
            aVar.f21508C = new e(new h(bVar, dVar), DateTimeFieldType.f21372i, 1);
            aVar.f21514I = f21493K;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BuddhistChronology) {
            return n().equals(((BuddhistChronology) obj).n());
        }
        return false;
    }

    public final int hashCode() {
        return n().hashCode() + 499287079;
    }

    public final String toString() {
        DateTimeZone n5 = n();
        if (n5 == null) {
            return "BuddhistChronology";
        }
        return "BuddhistChronology[" + n5.g() + ']';
    }
}
