package com.google.android.gms.internal.measurement;

import J1.C;

/* renamed from: com.google.android.gms.internal.measurement.h3  reason: case insensitive filesystem */
public final class C0556h3 implements C0551g3 {

    /* renamed from: a  reason: collision with root package name */
    public static final N1 f13552a;

    /* renamed from: b  reason: collision with root package name */
    public static final N1 f13553b;

    static {
        C c9 = new C(M1.a(), true, true);
        c9.h("measurement.set_default_event_parameters_with_backfill.client.dev", false);
        c9.h("measurement.set_default_event_parameters_with_backfill.service", true);
        c9.g(0, "measurement.id.set_default_event_parameters.fix_service_request_ordering");
        f13552a = c9.h("measurement.set_default_event_parameters.fix_app_update_logging", true);
        f13553b = c9.h("measurement.set_default_event_parameters.fix_service_request_ordering", false);
        c9.h("measurement.set_default_event_parameters.fix_subsequent_launches", true);
    }
}
