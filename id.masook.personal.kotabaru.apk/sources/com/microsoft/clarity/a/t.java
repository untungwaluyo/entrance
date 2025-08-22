package com.microsoft.clarity.a;

import H7.r;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class t extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public static final t f14678a = new t();

    public t() {
        super(1);
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        com.microsoft.clarity.i.t tVar = G.f14627a;
        G.a(exc, ErrorType.SettingCustomSessionId);
        return r.f2055a;
    }
}
