package org.joda.time.chrono;

import N8.a;
import N8.b;
import N8.c;
import N8.d;
import Q8.C0157a;
import Q8.t;
import com.google.android.gms.internal.measurement.J1;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.base.BaseDateTime;
import org.joda.time.field.DecoratedDurationField;

public final class LimitChronology extends AssembledChronology {
    private static final long serialVersionUID = 7670866536893052522L;

    /* renamed from: K  reason: collision with root package name */
    public transient LimitChronology f21505K;
    final DateTime iLowerLimit;
    final DateTime iUpperLimit;

    public class LimitDurationField extends DecoratedDurationField {
        private static final long serialVersionUID = 8049297699408782284L;

        public LimitDurationField(d dVar) {
            super(dVar, dVar.e());
        }

        public final long a(int i6, long j) {
            LimitChronology.this.U(j, (String) null);
            long a3 = j().a(i6, j);
            LimitChronology.this.U(a3, "resulting");
            return a3;
        }

        public final long b(long j, long j5) {
            LimitChronology.this.U(j, (String) null);
            long b9 = j().b(j, j5);
            LimitChronology.this.U(b9, "resulting");
            return b9;
        }

        public final int c(long j, long j5) {
            LimitChronology.this.U(j, "minuend");
            LimitChronology.this.U(j5, "subtrahend");
            return j().c(j, j5);
        }

        public final long d(long j, long j5) {
            LimitChronology.this.U(j, "minuend");
            LimitChronology.this.U(j5, "subtrahend");
            return j().d(j, j5);
        }
    }

    public class LimitException extends IllegalArgumentException {
        private static final long serialVersionUID = -5924689995607498581L;
        private final boolean iIsLow;

        public LimitException(String str, boolean z9) {
            super(str);
            this.iIsLow = z9;
        }

        public final String getMessage() {
            StringBuffer stringBuffer = new StringBuffer(85);
            stringBuffer.append("The");
            String message = super.getMessage();
            if (message != null) {
                stringBuffer.append(' ');
                stringBuffer.append(message);
            }
            stringBuffer.append(" instant is ");
            C0157a g5 = t.f4950E.g(LimitChronology.this.R());
            if (this.iIsLow) {
                stringBuffer.append("below the supported minimum of ");
                try {
                    g5.e(stringBuffer, LimitChronology.this.iLowerLimit.b(), (a) null);
                } catch (IOException unused) {
                }
            } else {
                stringBuffer.append("above the supported maximum of ");
                g5.e(stringBuffer, LimitChronology.this.iUpperLimit.b(), (a) null);
            }
            stringBuffer.append(" (");
            stringBuffer.append(LimitChronology.this.R());
            stringBuffer.append(')');
            return stringBuffer.toString();
        }

        public final String toString() {
            return "IllegalArgumentException: " + getMessage();
        }
    }

    public LimitChronology(a aVar, DateTime dateTime, DateTime dateTime2) {
        super(aVar, (Serializable) null);
        this.iLowerLimit = dateTime;
        this.iUpperLimit = dateTime2;
    }

    public static LimitChronology X(a aVar, DateTime dateTime, DateTime dateTime2) {
        if (aVar != null) {
            if (dateTime == null) {
                dateTime = null;
            }
            if (dateTime2 == null) {
                dateTime2 = null;
            }
            if (!(dateTime == null || dateTime2 == null)) {
                AtomicReference atomicReference = c.f4379a;
                if (dateTime.b() >= dateTime2.b()) {
                    throw new IllegalArgumentException("The lower limit must be come before than the upper limit");
                }
            }
            return new LimitChronology(aVar, dateTime, dateTime2);
        }
        throw new IllegalArgumentException("Must supply a chronology");
    }

    public final a K() {
        return L(DateTimeZone.f21387a);
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [org.joda.time.base.BaseDateTime, O8.c, org.joda.time.MutableDateTime] */
    /* JADX WARNING: type inference failed for: r2v5, types: [org.joda.time.base.BaseDateTime, O8.c, org.joda.time.MutableDateTime] */
    public final a L(DateTimeZone dateTimeZone) {
        LimitChronology limitChronology;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        if (dateTimeZone == n()) {
            return this;
        }
        DateTimeZone dateTimeZone2 = DateTimeZone.f21387a;
        if (dateTimeZone == dateTimeZone2 && (limitChronology = this.f21505K) != null) {
            return limitChronology;
        }
        DateTime dateTime = this.iLowerLimit;
        if (dateTime != null) {
            ? baseDateTime = new BaseDateTime(dateTime.b(), dateTime.a().n());
            baseDateTime.k(dateTimeZone);
            dateTime = baseDateTime.c();
        }
        DateTime dateTime2 = this.iUpperLimit;
        if (dateTime2 != null) {
            ? baseDateTime2 = new BaseDateTime(dateTime2.b(), dateTime2.a().n());
            baseDateTime2.k(dateTimeZone);
            dateTime2 = baseDateTime2.c();
        }
        LimitChronology X2 = X(R().L(dateTimeZone), dateTime, dateTime2);
        if (dateTimeZone == dateTimeZone2) {
            this.f21505K = X2;
        }
        return X2;
    }

    public final void Q(a aVar) {
        HashMap hashMap = new HashMap();
        aVar.f21525l = W(aVar.f21525l, hashMap);
        aVar.f21524k = W(aVar.f21524k, hashMap);
        aVar.j = W(aVar.j, hashMap);
        aVar.f21523i = W(aVar.f21523i, hashMap);
        aVar.f21522h = W(aVar.f21522h, hashMap);
        aVar.f21521g = W(aVar.f21521g, hashMap);
        aVar.f21520f = W(aVar.f21520f, hashMap);
        aVar.f21519e = W(aVar.f21519e, hashMap);
        aVar.f21518d = W(aVar.f21518d, hashMap);
        aVar.f21517c = W(aVar.f21517c, hashMap);
        aVar.f21516b = W(aVar.f21516b, hashMap);
        aVar.f21515a = W(aVar.f21515a, hashMap);
        aVar.f21510E = V(aVar.f21510E, hashMap);
        aVar.f21511F = V(aVar.f21511F, hashMap);
        aVar.f21512G = V(aVar.f21512G, hashMap);
        aVar.f21513H = V(aVar.f21513H, hashMap);
        aVar.f21514I = V(aVar.f21514I, hashMap);
        aVar.x = V(aVar.x, hashMap);
        aVar.f21537y = V(aVar.f21537y, hashMap);
        aVar.f21538z = V(aVar.f21538z, hashMap);
        aVar.f21509D = V(aVar.f21509D, hashMap);
        aVar.f21506A = V(aVar.f21506A, hashMap);
        aVar.f21507B = V(aVar.f21507B, hashMap);
        aVar.f21508C = V(aVar.f21508C, hashMap);
        aVar.f21526m = V(aVar.f21526m, hashMap);
        aVar.f21527n = V(aVar.f21527n, hashMap);
        aVar.f21528o = V(aVar.f21528o, hashMap);
        aVar.f21529p = V(aVar.f21529p, hashMap);
        aVar.f21530q = V(aVar.f21530q, hashMap);
        aVar.f21531r = V(aVar.f21531r, hashMap);
        aVar.f21532s = V(aVar.f21532s, hashMap);
        aVar.f21534u = V(aVar.f21534u, hashMap);
        aVar.f21533t = V(aVar.f21533t, hashMap);
        aVar.f21535v = V(aVar.f21535v, hashMap);
        aVar.f21536w = V(aVar.f21536w, hashMap);
    }

    public final void U(long j, String str) {
        DateTime dateTime = this.iLowerLimit;
        if (dateTime == null || j >= dateTime.b()) {
            DateTime dateTime2 = this.iUpperLimit;
            if (dateTime2 != null && j >= dateTime2.b()) {
                throw new LimitException(str, false);
            }
            return;
        }
        throw new LimitException(str, true);
    }

    public final b V(b bVar, HashMap hashMap) {
        if (bVar == null || !bVar.B()) {
            return bVar;
        }
        if (hashMap.containsKey(bVar)) {
            return (b) hashMap.get(bVar);
        }
        n nVar = new n(this, bVar, W(bVar.l(), hashMap), W(bVar.x(), hashMap), W(bVar.m(), hashMap));
        hashMap.put(bVar, nVar);
        return nVar;
    }

    public final d W(d dVar, HashMap hashMap) {
        if (dVar == null || !dVar.h()) {
            return dVar;
        }
        if (hashMap.containsKey(dVar)) {
            return (d) hashMap.get(dVar);
        }
        LimitDurationField limitDurationField = new LimitDurationField(dVar);
        hashMap.put(dVar, limitDurationField);
        return limitDurationField;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LimitChronology)) {
            return false;
        }
        LimitChronology limitChronology = (LimitChronology) obj;
        if (!R().equals(limitChronology.R()) || !J1.g(this.iLowerLimit, limitChronology.iLowerLimit) || !J1.g(this.iUpperLimit, limitChronology.iUpperLimit)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        DateTime dateTime = this.iLowerLimit;
        int i9 = 0;
        if (dateTime != null) {
            i6 = dateTime.hashCode();
        } else {
            i6 = 0;
        }
        int i10 = i6 + 317351877;
        DateTime dateTime2 = this.iUpperLimit;
        if (dateTime2 != null) {
            i9 = dateTime2.hashCode();
        }
        return (R().hashCode() * 7) + i10 + i9;
    }

    public final long k(int i6) {
        long k2 = R().k(i6);
        U(k2, "resulting");
        return k2;
    }

    public final long l(int i6, int i9, int i10, int i11) {
        long l5 = R().l(i6, i9, i10, i11);
        U(l5, "resulting");
        return l5;
    }

    public final long m(long j) {
        U(j, (String) null);
        long m4 = R().m(j);
        U(m4, "resulting");
        return m4;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LimitChronology[");
        sb.append(R().toString());
        sb.append(", ");
        DateTime dateTime = this.iLowerLimit;
        String str2 = "NoLimit";
        if (dateTime == null) {
            str = str2;
        } else {
            dateTime.getClass();
            str = t.f4950E.c(dateTime);
        }
        sb.append(str);
        sb.append(", ");
        DateTime dateTime2 = this.iUpperLimit;
        if (dateTime2 != null) {
            dateTime2.getClass();
            str2 = t.f4950E.c(dateTime2);
        }
        sb.append(str2);
        sb.append(']');
        return sb.toString();
    }
}
