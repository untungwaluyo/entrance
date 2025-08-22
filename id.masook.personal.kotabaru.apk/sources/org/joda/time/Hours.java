package org.joda.time;

import K5.h;
import Q8.u;
import org.joda.time.base.BaseSingleFieldPeriod;

public final class Hours extends BaseSingleFieldPeriod {

    /* renamed from: a  reason: collision with root package name */
    public static final Hours f21413a = new BaseSingleFieldPeriod(0);

    /* renamed from: b  reason: collision with root package name */
    public static final Hours f21414b = new BaseSingleFieldPeriod(1);

    /* renamed from: c  reason: collision with root package name */
    public static final Hours f21415c = new BaseSingleFieldPeriod(2);

    /* renamed from: d  reason: collision with root package name */
    public static final Hours f21416d = new BaseSingleFieldPeriod(3);

    /* renamed from: e  reason: collision with root package name */
    public static final Hours f21417e = new BaseSingleFieldPeriod(4);

    /* renamed from: f  reason: collision with root package name */
    public static final Hours f21418f = new BaseSingleFieldPeriod(5);

    /* renamed from: g  reason: collision with root package name */
    public static final Hours f21419g = new BaseSingleFieldPeriod(6);

    /* renamed from: h  reason: collision with root package name */
    public static final Hours f21420h = new BaseSingleFieldPeriod(7);

    /* renamed from: i  reason: collision with root package name */
    public static final Hours f21421i = new BaseSingleFieldPeriod(8);
    public static final Hours j = new BaseSingleFieldPeriod(Integer.MAX_VALUE);

    /* renamed from: k  reason: collision with root package name */
    public static final Hours f21422k = new BaseSingleFieldPeriod(Integer.MIN_VALUE);
    private static final long serialVersionUID = 87525275727380864L;

    /* JADX WARNING: type inference failed for: r0v0, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v1, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v2, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v3, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v4, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v5, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v6, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v7, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v8, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v9, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    /* JADX WARNING: type inference failed for: r0v10, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    static {
        h a3 = u.a();
        PeriodType.b();
        a3.getClass();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [org.joda.time.Hours, org.joda.time.base.BaseSingleFieldPeriod] */
    public static Hours d(int i6) {
        if (i6 == Integer.MIN_VALUE) {
            return f21422k;
        }
        if (i6 == Integer.MAX_VALUE) {
            return j;
        }
        switch (i6) {
            case 0:
                return f21413a;
            case 1:
                return f21414b;
            case 2:
                return f21415c;
            case 3:
                return f21416d;
            case 4:
                return f21417e;
            case 5:
                return f21418f;
            case 6:
                return f21419g;
            case 7:
                return f21420h;
            case 8:
                return f21421i;
            default:
                return new BaseSingleFieldPeriod(i6);
        }
    }

    private Object readResolve() {
        return d(c());
    }

    public final DurationFieldType a() {
        return DurationFieldType.f21410i;
    }

    public final PeriodType b() {
        return PeriodType.b();
    }

    public final String toString() {
        return "PT" + String.valueOf(c()) + "H";
    }
}
