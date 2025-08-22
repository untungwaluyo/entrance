package org.joda.time.chrono;

import N8.a;
import N8.b;
import N8.d;
import java.util.HashMap;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalInstantException;
import org.joda.time.field.BaseDurationField;

public final class ZonedChronology extends AssembledChronology {
    private static final long serialVersionUID = -1079258847191166848L;

    public static class ZonedDurationField extends BaseDurationField {
        private static final long serialVersionUID = -485345310999208286L;
        final d iField;
        final boolean iTimeField;
        final DateTimeZone iZone;

        public ZonedDurationField(d dVar, DateTimeZone dateTimeZone) {
            super(dVar.e());
            boolean z9;
            if (dVar.h()) {
                this.iField = dVar;
                if (dVar.f() < 43200000) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                this.iTimeField = z9;
                this.iZone = dateTimeZone;
                return;
            }
            throw new IllegalArgumentException();
        }

        public final long a(int i6, long j) {
            int k2 = k(j);
            long a3 = this.iField.a(i6, j + ((long) k2));
            if (!this.iTimeField) {
                k2 = j(a3);
            }
            return a3 - ((long) k2);
        }

        public final long b(long j, long j5) {
            int k2 = k(j);
            long b9 = this.iField.b(j + ((long) k2), j5);
            if (!this.iTimeField) {
                k2 = j(b9);
            }
            return b9 - ((long) k2);
        }

        public final int c(long j, long j5) {
            int i6;
            int k2 = k(j5);
            d dVar = this.iField;
            if (this.iTimeField) {
                i6 = k2;
            } else {
                i6 = k(j);
            }
            return dVar.c(j + ((long) i6), j5 + ((long) k2));
        }

        public final long d(long j, long j5) {
            int i6;
            int k2 = k(j5);
            d dVar = this.iField;
            if (this.iTimeField) {
                i6 = k2;
            } else {
                i6 = k(j);
            }
            return dVar.d(j + ((long) i6), j5 + ((long) k2));
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ZonedDurationField)) {
                return false;
            }
            ZonedDurationField zonedDurationField = (ZonedDurationField) obj;
            if (!this.iField.equals(zonedDurationField.iField) || !this.iZone.equals(zonedDurationField.iZone)) {
                return false;
            }
            return true;
        }

        public final long f() {
            return this.iField.f();
        }

        public final boolean g() {
            if (this.iTimeField) {
                return this.iField.g();
            }
            if (!this.iField.g() || !this.iZone.q()) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return this.iField.hashCode() ^ this.iZone.hashCode();
        }

        public final int j(long j) {
            int m4 = this.iZone.m(j);
            long j5 = (long) m4;
            if (((j - j5) ^ j) >= 0 || (j ^ j5) >= 0) {
                return m4;
            }
            throw new ArithmeticException("Subtracting time zone offset caused overflow");
        }

        public final int k(long j) {
            int l5 = this.iZone.l(j);
            long j5 = (long) l5;
            if (((j + j5) ^ j) >= 0 || (j ^ j5) < 0) {
                return l5;
            }
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.ZonedChronology] */
    public static ZonedChronology W(AssembledChronology assembledChronology, DateTimeZone dateTimeZone) {
        if (assembledChronology != null) {
            a K9 = assembledChronology.K();
            if (K9 == null) {
                throw new IllegalArgumentException("UTC chronology must not be null");
            } else if (dateTimeZone != null) {
                return new AssembledChronology(K9, dateTimeZone);
            } else {
                throw new IllegalArgumentException("DateTimeZone must not be null");
            }
        } else {
            throw new IllegalArgumentException("Must supply a chronology");
        }
    }

    public final a L(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        if (dateTimeZone == S()) {
            return this;
        }
        if (dateTimeZone == DateTimeZone.f21387a) {
            return R();
        }
        return new AssembledChronology(R(), dateTimeZone);
    }

    public final void Q(a aVar) {
        HashMap hashMap = new HashMap();
        aVar.f21525l = V(aVar.f21525l, hashMap);
        aVar.f21524k = V(aVar.f21524k, hashMap);
        aVar.j = V(aVar.j, hashMap);
        aVar.f21523i = V(aVar.f21523i, hashMap);
        aVar.f21522h = V(aVar.f21522h, hashMap);
        aVar.f21521g = V(aVar.f21521g, hashMap);
        aVar.f21520f = V(aVar.f21520f, hashMap);
        aVar.f21519e = V(aVar.f21519e, hashMap);
        aVar.f21518d = V(aVar.f21518d, hashMap);
        aVar.f21517c = V(aVar.f21517c, hashMap);
        aVar.f21516b = V(aVar.f21516b, hashMap);
        aVar.f21515a = V(aVar.f21515a, hashMap);
        aVar.f21510E = U(aVar.f21510E, hashMap);
        aVar.f21511F = U(aVar.f21511F, hashMap);
        aVar.f21512G = U(aVar.f21512G, hashMap);
        aVar.f21513H = U(aVar.f21513H, hashMap);
        aVar.f21514I = U(aVar.f21514I, hashMap);
        aVar.x = U(aVar.x, hashMap);
        aVar.f21537y = U(aVar.f21537y, hashMap);
        aVar.f21538z = U(aVar.f21538z, hashMap);
        aVar.f21509D = U(aVar.f21509D, hashMap);
        aVar.f21506A = U(aVar.f21506A, hashMap);
        aVar.f21507B = U(aVar.f21507B, hashMap);
        aVar.f21508C = U(aVar.f21508C, hashMap);
        aVar.f21526m = U(aVar.f21526m, hashMap);
        aVar.f21527n = U(aVar.f21527n, hashMap);
        aVar.f21528o = U(aVar.f21528o, hashMap);
        aVar.f21529p = U(aVar.f21529p, hashMap);
        aVar.f21530q = U(aVar.f21530q, hashMap);
        aVar.f21531r = U(aVar.f21531r, hashMap);
        aVar.f21532s = U(aVar.f21532s, hashMap);
        aVar.f21534u = U(aVar.f21534u, hashMap);
        aVar.f21533t = U(aVar.f21533t, hashMap);
        aVar.f21535v = U(aVar.f21535v, hashMap);
        aVar.f21536w = U(aVar.f21536w, hashMap);
    }

    public final b U(b bVar, HashMap hashMap) {
        if (bVar == null || !bVar.B()) {
            return bVar;
        }
        if (hashMap.containsKey(bVar)) {
            return (b) hashMap.get(bVar);
        }
        o oVar = new o(bVar, (DateTimeZone) S(), V(bVar.l(), hashMap), V(bVar.x(), hashMap), V(bVar.m(), hashMap));
        hashMap.put(bVar, oVar);
        return oVar;
    }

    public final d V(d dVar, HashMap hashMap) {
        if (dVar == null || !dVar.h()) {
            return dVar;
        }
        if (hashMap.containsKey(dVar)) {
            return (d) hashMap.get(dVar);
        }
        ZonedDurationField zonedDurationField = new ZonedDurationField(dVar, (DateTimeZone) S());
        hashMap.put(dVar, zonedDurationField);
        return zonedDurationField;
    }

    public final long X(long j) {
        if (j == Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        if (j == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        DateTimeZone dateTimeZone = (DateTimeZone) S();
        int m4 = dateTimeZone.m(j);
        long j5 = j - ((long) m4);
        if (j > 604800000 && j5 < 0) {
            return Long.MAX_VALUE;
        }
        if (j < -604800000 && j5 > 0) {
            return Long.MIN_VALUE;
        }
        if (m4 == dateTimeZone.l(j5)) {
            return j5;
        }
        throw new IllegalInstantException(j, dateTimeZone.g());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZonedChronology)) {
            return false;
        }
        ZonedChronology zonedChronology = (ZonedChronology) obj;
        if (!R().equals(zonedChronology.R()) || !((DateTimeZone) S()).equals((DateTimeZone) zonedChronology.S())) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (R().hashCode() * 7) + (((DateTimeZone) S()).hashCode() * 11) + 326565;
    }

    public final long k(int i6) {
        return X(R().k(i6));
    }

    public final long l(int i6, int i9, int i10, int i11) {
        return X(R().l(i6, i9, i10, i11));
    }

    public final long m(long j) {
        return X(R().m(j + ((long) ((DateTimeZone) S()).l(j))));
    }

    public final DateTimeZone n() {
        return (DateTimeZone) S();
    }

    public final String toString() {
        return "ZonedChronology[" + R() + ", " + ((DateTimeZone) S()).g() + ']';
    }
}
