package com.google.android.gms.internal.measurement;

import J1.C;

/* renamed from: com.google.android.gms.internal.measurement.t3  reason: case insensitive filesystem */
public final class C0615t3 implements C0610s3 {

    /* renamed from: a  reason: collision with root package name */
    public static final N1 f13647a;

    /* renamed from: b  reason: collision with root package name */
    public static final N1 f13648b;

    /* renamed from: c  reason: collision with root package name */
    public static final N1 f13649c;

    static {
        C c9 = new C(M1.a(), true, true);
        c9.h("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f13647a = c9.h("measurement.audience.refresh_event_count_filters_timestamp", false);
        f13648b = c9.h("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f13649c = c9.h("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }
}
