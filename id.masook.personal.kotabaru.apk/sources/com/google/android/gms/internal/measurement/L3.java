package com.google.android.gms.internal.measurement;

import J1.C;

public final class L3 implements K3 {

    /* renamed from: a  reason: collision with root package name */
    public static final N1 f13279a;

    /* renamed from: b  reason: collision with root package name */
    public static final N1 f13280b;

    /* renamed from: c  reason: collision with root package name */
    public static final N1 f13281c;

    /* renamed from: d  reason: collision with root package name */
    public static final N1 f13282d;

    /* renamed from: e  reason: collision with root package name */
    public static final N1 f13283e;

    /* renamed from: f  reason: collision with root package name */
    public static final N1 f13284f;

    static {
        C c9 = new C(M1.a(), true, true);
        f13279a = c9.h("measurement.test.boolean_flag", false);
        f13280b = c9.g(-1, "measurement.test.cached_long_flag");
        Double valueOf = Double.valueOf(-3.0d);
        Object obj = N1.f13295g;
        f13281c = new N1(c9, "measurement.test.double_flag", valueOf, 2);
        f13282d = c9.g(-2, "measurement.test.int_flag");
        f13283e = c9.g(-1, "measurement.test.long_flag");
        f13284f = c9.j("measurement.test.string_flag", "---");
    }
}
