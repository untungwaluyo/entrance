package com.microsoft.clarity.a;

import H7.r;
import com.microsoft.clarity.i.t;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class D extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public static final D f14624a = new D();

    public D() {
        super(1);
    }

    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        k.f(exc, "it");
        t tVar = G.f14627a;
        G.a(exc, ErrorType.StartNewClaritySession);
        return r.f2055a;
    }
}
