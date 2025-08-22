package com.google.android.material.datepicker;

import android.os.Bundle;

/* renamed from: com.google.android.material.datepicker.a  reason: case insensitive filesystem */
public final class C0646a {

    /* renamed from: f  reason: collision with root package name */
    public static final long f13929f = C.a(s.b(1900, 0).f14029f);

    /* renamed from: g  reason: collision with root package name */
    public static final long f13930g = C.a(s.b(2100, 11).f14029f);

    /* renamed from: a  reason: collision with root package name */
    public long f13931a;

    /* renamed from: b  reason: collision with root package name */
    public long f13932b;

    /* renamed from: c  reason: collision with root package name */
    public Long f13933c;

    /* renamed from: d  reason: collision with root package name */
    public int f13934d;

    /* renamed from: e  reason: collision with root package name */
    public C0650e f13935e;

    public final C0647b a() {
        s c9;
        Bundle bundle = new Bundle();
        bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f13935e);
        s c10 = s.c(this.f13931a);
        s c11 = s.c(this.f13932b);
        C0650e eVar = (C0650e) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l5 = this.f13933c;
        if (l5 == null) {
            c9 = null;
        } else {
            c9 = s.c(l5.longValue());
        }
        return new C0647b(c10, c11, eVar, c9, this.f13934d);
    }
}
