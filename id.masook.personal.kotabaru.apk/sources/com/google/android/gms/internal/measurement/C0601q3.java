package com.google.android.gms.internal.measurement;

import J1.C;

/* renamed from: com.google.android.gms.internal.measurement.q3  reason: case insensitive filesystem */
public final class C0601q3 implements C0596p3 {

    /* renamed from: a  reason: collision with root package name */
    public static final N1 f13610a;

    /* renamed from: b  reason: collision with root package name */
    public static final N1 f13611b;

    static {
        C c9 = new C(M1.a(), true, true);
        c9.h("measurement.collection.event_safelist", true);
        f13610a = c9.h("measurement.service.store_null_safelist", true);
        f13611b = c9.h("measurement.service.store_safelist", true);
    }
}
