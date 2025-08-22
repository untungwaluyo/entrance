package org.joda.time;

import K5.h;
import N8.a;
import N8.c;
import Q8.u;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.base.BaseSingleFieldPeriod;
import org.joda.time.chrono.ISOChronology;

public final class Days extends BaseSingleFieldPeriod {

    /* renamed from: a  reason: collision with root package name */
    public static final Days f21392a = new BaseSingleFieldPeriod(0);

    /* renamed from: b  reason: collision with root package name */
    public static final Days f21393b = new BaseSingleFieldPeriod(1);

    /* renamed from: c  reason: collision with root package name */
    public static final Days f21394c = new BaseSingleFieldPeriod(2);

    /* renamed from: d  reason: collision with root package name */
    public static final Days f21395d = new BaseSingleFieldPeriod(3);

    /* renamed from: e  reason: collision with root package name */
    public static final Days f21396e = new BaseSingleFieldPeriod(4);

    /* renamed from: f  reason: collision with root package name */
    public static final Days f21397f = new BaseSingleFieldPeriod(5);

    /* renamed from: g  reason: collision with root package name */
    public static final Days f21398g = new BaseSingleFieldPeriod(6);

    /* renamed from: h  reason: collision with root package name */
    public static final Days f21399h = new BaseSingleFieldPeriod(7);

    /* renamed from: i  reason: collision with root package name */
    public static final Days f21400i = new BaseSingleFieldPeriod(Integer.MAX_VALUE);
    public static final Days j = new BaseSingleFieldPeriod(Integer.MIN_VALUE);
    private static final long serialVersionUID = 87525275727380865L;

    /* JADX WARNING: type inference failed for: r0v0, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v1, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v2, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v3, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v4, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v5, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v6, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v7, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v8, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v9, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    static {
        h a3 = u.a();
        PeriodType.a();
        a3.getClass();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [org.joda.time.Days, org.joda.time.base.BaseSingleFieldPeriod] */
    public static Days d(int i6) {
        if (i6 == Integer.MIN_VALUE) {
            return j;
        }
        if (i6 == Integer.MAX_VALUE) {
            return f21400i;
        }
        switch (i6) {
            case 0:
                return f21392a;
            case 1:
                return f21393b;
            case 2:
                return f21394c;
            case 3:
                return f21395d;
            case 4:
                return f21396e;
            case 5:
                return f21397f;
            case 6:
                return f21398g;
            case 7:
                return f21399h;
            default:
                return new BaseSingleFieldPeriod(i6);
        }
    }

    public static Days e(LocalDate localDate, LocalDate localDate2) {
        a c9 = localDate.c();
        AtomicReference atomicReference = c.f4379a;
        if (c9 == null) {
            c9 = ISOChronology.U();
        }
        return d(c9.h().c(localDate2.l(), localDate.l()));
    }

    private Object readResolve() {
        return d(c());
    }

    public final DurationFieldType a() {
        return DurationFieldType.f21408g;
    }

    public final PeriodType b() {
        return PeriodType.a();
    }

    public final String toString() {
        return "P" + String.valueOf(c()) + "D";
    }
}
