package com.microsoft.clarity.a;

import com.microsoft.clarity.i.t;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class r extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public static final r f14676a = new r();

    public r() {
        super(1);
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        t tVar = G.f14627a;
        G.a(exc, ErrorType.SendingCustomEvent);
        return H7.r.f2055a;
    }
}
