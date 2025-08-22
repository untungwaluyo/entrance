package org.joda.time;

import K5.h;
import N8.a;
import N8.b;
import N8.c;
import N8.d;
import Q8.u;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.base.BaseSingleFieldPeriod;
import org.joda.time.chrono.BaseChronology;
import org.joda.time.chrono.ISOChronology;

public final class Minutes extends BaseSingleFieldPeriod {

    /* renamed from: a  reason: collision with root package name */
    public static final Minutes f21426a = new BaseSingleFieldPeriod(0);

    /* renamed from: b  reason: collision with root package name */
    public static final Minutes f21427b = new BaseSingleFieldPeriod(1);

    /* renamed from: c  reason: collision with root package name */
    public static final Minutes f21428c = new BaseSingleFieldPeriod(2);

    /* renamed from: d  reason: collision with root package name */
    public static final Minutes f21429d = new BaseSingleFieldPeriod(3);

    /* renamed from: e  reason: collision with root package name */
    public static final Minutes f21430e = new BaseSingleFieldPeriod(Integer.MAX_VALUE);

    /* renamed from: f  reason: collision with root package name */
    public static final Minutes f21431f = new BaseSingleFieldPeriod(Integer.MIN_VALUE);
    private static final long serialVersionUID = 87525275727380863L;

    /* JADX WARNING: type inference failed for: r0v0, types: [org.joda.time.Minutes, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v1, types: [org.joda.time.Minutes, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v2, types: [org.joda.time.Minutes, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v3, types: [org.joda.time.Minutes, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v4, types: [org.joda.time.Minutes, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v5, types: [org.joda.time.Minutes, org.joda.time.base.BaseSingleFieldPeriod] */
    static {
        h a3 = u.a();
        PeriodType.c();
        a3.getClass();
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [org.joda.time.Minutes, org.joda.time.base.BaseSingleFieldPeriod] */
    public static Minutes d(int i6) {
        if (i6 == Integer.MIN_VALUE) {
            return f21431f;
        }
        if (i6 == Integer.MAX_VALUE) {
            return f21430e;
        }
        if (i6 == 0) {
            return f21426a;
        }
        if (i6 == 1) {
            return f21427b;
        }
        if (i6 == 2) {
            return f21428c;
        }
        if (i6 != 3) {
            return new BaseSingleFieldPeriod(i6);
        }
        return f21429d;
    }

    public static Minutes e(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        Minutes minutes = f21426a;
        if (localDateTime.k() == localDateTime2.k()) {
            int k2 = localDateTime.k();
            int i6 = 0;
            while (i6 < k2) {
                if (localDateTime.e(i6) == localDateTime2.e(i6)) {
                    i6++;
                } else {
                    throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
                }
            }
            AtomicReference atomicReference = c.f4379a;
            DurationFieldType durationFieldType = null;
            int i9 = 0;
            while (i9 < localDateTime.k()) {
                b d9 = localDateTime.d(i9, localDateTime.c());
                if (i9 <= 0 || (d9.x() != null && d9.x().e() == durationFieldType)) {
                    durationFieldType = d9.l().e();
                    i9++;
                } else {
                    throw new IllegalArgumentException("ReadablePartial objects must be contiguous");
                }
            }
            a c9 = localDateTime.c();
            if (c9 == null) {
                c9 = ISOChronology.U();
            }
            a K9 = c9.K();
            long E9 = K9.E(localDateTime, 63072000000L);
            long E10 = K9.E(localDateTime2, 63072000000L);
            BaseChronology baseChronology = (BaseChronology) K9;
            int[] iArr = new int[1];
            if (E9 != E10) {
                int i10 = 0;
                while (i10 < 1) {
                    if (i10 == 0) {
                        d a3 = minutes.a().a(baseChronology);
                        int c10 = a3.c(E10, E9);
                        if (c10 != 0) {
                            E9 = a3.a(c10, E9);
                        }
                        iArr[i10] = c10;
                        i10++;
                    } else {
                        throw new IndexOutOfBoundsException(String.valueOf(i10));
                    }
                }
            }
            return d(iArr[0]);
        }
        throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
    }

    private Object readResolve() {
        return d(c());
    }

    public final DurationFieldType a() {
        return DurationFieldType.j;
    }

    public final PeriodType b() {
        return PeriodType.c();
    }

    public final String toString() {
        return "PT" + String.valueOf(c()) + "M";
    }
}
