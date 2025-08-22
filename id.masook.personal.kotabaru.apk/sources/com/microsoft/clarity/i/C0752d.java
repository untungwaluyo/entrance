package com.microsoft.clarity.i;

import com.microsoft.clarity.l.a;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.i.d  reason: case insensitive filesystem */
public final class C0752d implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f14980a;

    public C0752d(r rVar) {
        this.f14980a = rVar;
    }

    public final void a(Exception exc, ErrorType errorType) {
        k.f(exc, "exception");
        k.f(errorType, "errorType");
        r.a(this.f14980a, exc, errorType);
    }
}
