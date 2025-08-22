package com.microsoft.clarity.i;

import com.microsoft.clarity.l.a;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.k;

/* renamed from: com.microsoft.clarity.i.b  reason: case insensitive filesystem */
public final class C0750b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f14978a;

    public C0750b(r rVar) {
        this.f14978a = rVar;
    }

    public final void a(Exception exc, ErrorType errorType) {
        k.f(exc, "exception");
        k.f(errorType, "errorType");
        r.a(this.f14978a, exc, errorType);
    }
}
