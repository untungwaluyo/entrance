package org.joda.time.chrono;

import N8.a;
import N8.d;
import Q8.C0157a;
import Q8.t;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeZone;
import org.joda.time.Instant;
import org.joda.time.field.DecoratedDurationField;

public final class GJChronology extends AssembledChronology {

    /* renamed from: K  reason: collision with root package name */
    public static final Instant f21496K = new Instant(-12219292800000L);

    /* renamed from: L  reason: collision with root package name */
    public static final ConcurrentHashMap f21497L = new ConcurrentHashMap();
    private static final long serialVersionUID = -2545574827706931671L;
    private Instant iCutoverInstant;
    private long iCutoverMillis;
    /* access modifiers changed from: private */
    public long iGapDuration;
    /* access modifiers changed from: private */
    public GregorianChronology iGregorianChronology;
    private JulianChronology iJulianChronology;

    public static class LinkedDurationField extends DecoratedDurationField {
        private static final long serialVersionUID = 4097975388007713084L;
        private final h iField;

        public LinkedDurationField(d dVar, h hVar) {
            super(dVar, dVar.e());
            this.iField = hVar;
        }

        public final long a(int i6, long j) {
            return this.iField.a(i6, j);
        }

        public final long b(long j, long j5) {
            return this.iField.b(j, j5);
        }

        public final int c(long j, long j5) {
            return this.iField.j(j, j5);
        }

        public final long d(long j, long j5) {
            return this.iField.k(j, j5);
        }
    }

    public static long W(long j, a aVar, a aVar2) {
        return aVar2.u().I(aVar.u().c(j), aVar2.f().I(aVar.f().c(j), aVar2.F().I(aVar.F().c(j), aVar2.H().I(aVar.H().c(j), 0))));
    }

    /* JADX WARNING: type inference failed for: r10v1, types: [org.joda.time.chrono.AssembledChronology] */
    /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.Object[], java.io.Serializable] */
    /* JADX WARNING: type inference failed for: r6v7, types: [org.joda.time.chrono.AssembledChronology] */
    /* JADX WARNING: type inference failed for: r3v2, types: [java.lang.Object[], java.io.Serializable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.joda.time.chrono.GJChronology X(org.joda.time.DateTimeZone r8, O8.c r9, int r10) {
        /*
            r0 = 2
            r1 = 1
            r2 = 0
            r3 = 3
            java.util.concurrent.atomic.AtomicReference r4 = N8.c.f4379a
            if (r8 != 0) goto L_0x000c
            org.joda.time.DateTimeZone r8 = org.joda.time.DateTimeZone.f()
        L_0x000c:
            if (r9 != 0) goto L_0x0011
            org.joda.time.Instant r9 = f21496K
            goto L_0x0029
        L_0x0011:
            org.joda.time.Instant r9 = r9.d()
            org.joda.time.LocalDate r4 = new org.joda.time.LocalDate
            long r5 = r9.b()
            r7 = 4
            org.joda.time.chrono.GregorianChronology r7 = org.joda.time.chrono.GregorianChronology.v0(r8, r7)
            r4.<init>(r5, r7)
            int r4 = r4.m()
            if (r4 <= 0) goto L_0x0079
        L_0x0029:
            org.joda.time.chrono.f r4 = new org.joda.time.chrono.f
            r4.<init>(r8, r9, r10)
            java.util.concurrent.ConcurrentHashMap r5 = f21497L
            java.lang.Object r6 = r5.get(r4)
            org.joda.time.chrono.GJChronology r6 = (org.joda.time.chrono.GJChronology) r6
            if (r6 != 0) goto L_0x0078
            org.joda.time.DateTimeZone r6 = org.joda.time.DateTimeZone.f21387a
            if (r8 != r6) goto L_0x0053
            org.joda.time.chrono.GJChronology r6 = new org.joda.time.chrono.GJChronology
            org.joda.time.chrono.JulianChronology r7 = org.joda.time.chrono.JulianChronology.v0(r8, r10)
            org.joda.time.chrono.GregorianChronology r8 = org.joda.time.chrono.GregorianChronology.v0(r8, r10)
            r10 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r7
            r3[r1] = r8
            r3[r0] = r9
            r6.<init>(r10, r3)
            goto L_0x006f
        L_0x0053:
            org.joda.time.chrono.GJChronology r9 = X(r6, r9, r10)
            org.joda.time.chrono.GJChronology r10 = new org.joda.time.chrono.GJChronology
            org.joda.time.chrono.ZonedChronology r8 = org.joda.time.chrono.ZonedChronology.W(r9, r8)
            org.joda.time.chrono.JulianChronology r6 = r9.iJulianChronology
            org.joda.time.chrono.GregorianChronology r7 = r9.iGregorianChronology
            org.joda.time.Instant r9 = r9.iCutoverInstant
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r3[r2] = r6
            r3[r1] = r7
            r3[r0] = r9
            r10.<init>(r8, r3)
            r6 = r10
        L_0x006f:
            java.lang.Object r8 = r5.putIfAbsent(r4, r6)
            org.joda.time.chrono.GJChronology r8 = (org.joda.time.chrono.GJChronology) r8
            if (r8 == 0) goto L_0x0078
            r6 = r8
        L_0x0078:
            return r6
        L_0x0079:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Cutover too early. Must be on or after 0001-01-01."
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.chrono.GJChronology.X(org.joda.time.DateTimeZone, O8.c, int):org.joda.time.chrono.GJChronology");
    }

    private Object readResolve() {
        return X(n(), this.iCutoverInstant, this.iGregorianChronology.i0());
    }

    public final a K() {
        return L(DateTimeZone.f21387a);
    }

    public final a L(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        if (dateTimeZone == n()) {
            return this;
        }
        return X(dateTimeZone, this.iCutoverInstant, this.iGregorianChronology.i0());
    }

    public final void Q(a aVar) {
        Object[] objArr = (Object[]) S();
        JulianChronology julianChronology = (JulianChronology) objArr[0];
        GregorianChronology gregorianChronology = (GregorianChronology) objArr[1];
        Instant instant = (Instant) objArr[2];
        this.iCutoverMillis = instant.b();
        this.iJulianChronology = julianChronology;
        this.iGregorianChronology = gregorianChronology;
        this.iCutoverInstant = instant;
        if (R() == null) {
            if (julianChronology.i0() == gregorianChronology.i0()) {
                long j = this.iCutoverMillis;
                this.iGapDuration = j - b0(j);
                aVar.a(gregorianChronology);
                if (gregorianChronology.f21460n.c(this.iCutoverMillis) == 0) {
                    aVar.f21526m = new g(this, julianChronology.f21459m, aVar.f21526m, this.iCutoverMillis);
                    aVar.f21527n = new g(this, julianChronology.f21460n, aVar.f21527n, this.iCutoverMillis);
                    aVar.f21528o = new g(this, julianChronology.f21461o, aVar.f21528o, this.iCutoverMillis);
                    aVar.f21529p = new g(this, julianChronology.f21462p, aVar.f21529p, this.iCutoverMillis);
                    aVar.f21530q = new g(this, julianChronology.f21463q, aVar.f21530q, this.iCutoverMillis);
                    aVar.f21531r = new g(this, julianChronology.f21464r, aVar.f21531r, this.iCutoverMillis);
                    aVar.f21532s = new g(this, julianChronology.f21465s, aVar.f21532s, this.iCutoverMillis);
                    aVar.f21534u = new g(this, julianChronology.f21467u, aVar.f21534u, this.iCutoverMillis);
                    aVar.f21533t = new g(this, julianChronology.f21466t, aVar.f21533t, this.iCutoverMillis);
                    aVar.f21535v = new g(this, julianChronology.f21468v, aVar.f21535v, this.iCutoverMillis);
                    aVar.f21536w = new g(this, julianChronology.f21469w, aVar.f21536w, this.iCutoverMillis);
                }
                aVar.f21514I = new g(this, julianChronology.f21446I, aVar.f21514I, this.iCutoverMillis);
                h hVar = new h(this, julianChronology.f21442E, aVar.f21510E, this.iCutoverMillis);
                aVar.f21510E = hVar;
                d dVar = hVar.f21552f;
                aVar.j = dVar;
                aVar.f21511F = new h(this, julianChronology.f21443F, aVar.f21511F, dVar, this.iCutoverMillis, false);
                h hVar2 = new h(this, julianChronology.f21445H, aVar.f21513H, this.iCutoverMillis);
                aVar.f21513H = hVar2;
                d dVar2 = hVar2.f21552f;
                aVar.f21524k = dVar2;
                aVar.f21512G = new h(this, julianChronology.f21444G, aVar.f21512G, aVar.j, dVar2, this.iCutoverMillis);
                h hVar3 = new h(this, julianChronology.f21441D, aVar.f21509D, (d) null, aVar.j, this.iCutoverMillis);
                aVar.f21509D = hVar3;
                aVar.f21523i = hVar3.f21552f;
                h hVar4 = new h(this, julianChronology.f21439B, aVar.f21507B, (d) null, this.iCutoverMillis, true);
                aVar.f21507B = hVar4;
                d dVar3 = hVar4.f21552f;
                aVar.f21522h = dVar3;
                aVar.f21508C = new h(this, julianChronology.f21440C, aVar.f21508C, dVar3, aVar.f21524k, this.iCutoverMillis);
                aVar.f21538z = new g(this, julianChronology.f21471z, aVar.f21538z, aVar.j, gregorianChronology.f21442E.D(this.iCutoverMillis), false);
                aVar.f21506A = new g(this, julianChronology.f21438A, aVar.f21506A, aVar.f21522h, gregorianChronology.f21439B.D(this.iCutoverMillis), true);
                g gVar = new g(this, julianChronology.f21470y, aVar.f21537y, this.iCutoverMillis);
                gVar.f21553g = aVar.f21523i;
                aVar.f21537y = gVar;
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public final long Y(long j) {
        return W(j, this.iGregorianChronology, this.iJulianChronology);
    }

    public final long Z(long j) {
        GregorianChronology gregorianChronology = this.iGregorianChronology;
        return this.iJulianChronology.l(gregorianChronology.M().c(j), gregorianChronology.z().c(j), gregorianChronology.e().c(j), gregorianChronology.u().c(j));
    }

    public final long a0(long j) {
        return W(j, this.iJulianChronology, this.iGregorianChronology);
    }

    public final long b0(long j) {
        JulianChronology julianChronology = this.iJulianChronology;
        return this.iGregorianChronology.l(julianChronology.M().c(j), julianChronology.z().c(j), julianChronology.e().c(j), julianChronology.u().c(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GJChronology)) {
            return false;
        }
        GJChronology gJChronology = (GJChronology) obj;
        if (this.iCutoverMillis == gJChronology.iCutoverMillis && this.iGregorianChronology.i0() == gJChronology.iGregorianChronology.i0() && n().equals(gJChronology.n())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.iCutoverInstant.hashCode() + this.iGregorianChronology.i0() + n().hashCode() + 25025;
    }

    public final long k(int i6) {
        a R4 = R();
        if (R4 != null) {
            return R4.k(i6);
        }
        long k2 = this.iGregorianChronology.k(i6);
        if (k2 < this.iCutoverMillis) {
            k2 = this.iJulianChronology.k(i6);
            if (k2 >= this.iCutoverMillis) {
                throw new IllegalArgumentException("Specified date does not exist");
            }
        }
        return k2;
    }

    public final long l(int i6, int i9, int i10, int i11) {
        a R4 = R();
        if (R4 != null) {
            return R4.l(i6, i9, i10, i11);
        }
        long l5 = this.iGregorianChronology.l(i6, i9, i10, i11);
        if (l5 < this.iCutoverMillis) {
            l5 = this.iJulianChronology.l(i6, i9, i10, i11);
            if (l5 >= this.iCutoverMillis) {
                throw new IllegalArgumentException("Specified date does not exist");
            }
        }
        return l5;
    }

    public final DateTimeZone n() {
        a R4 = R();
        if (R4 != null) {
            return R4.n();
        }
        return DateTimeZone.f21387a;
    }

    public final String toString() {
        C0157a aVar;
        StringBuffer stringBuffer = new StringBuffer(60);
        stringBuffer.append("GJChronology[");
        stringBuffer.append(n().g());
        if (this.iCutoverMillis != f21496K.b()) {
            stringBuffer.append(",cutover=");
            DateTimeZone dateTimeZone = DateTimeZone.f21387a;
            if (((AssembledChronology) L(dateTimeZone)).f21471z.C(this.iCutoverMillis) == 0) {
                aVar = t.f4989o;
            } else {
                aVar = t.f4950E;
            }
            try {
                aVar.g(L(dateTimeZone)).e(stringBuffer, this.iCutoverMillis, (a) null);
            } catch (IOException unused) {
            }
        }
        if (this.iGregorianChronology.i0() != 4) {
            stringBuffer.append(",mdfw=");
            stringBuffer.append(this.iGregorianChronology.i0());
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }
}
