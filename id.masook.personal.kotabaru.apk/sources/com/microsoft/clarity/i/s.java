package com.microsoft.clarity.i;

import com.microsoft.clarity.l.a;
import com.microsoft.clarity.models.telemetry.ErrorType;
import kotlin.jvm.internal.k;

public final class s implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f15041a;

    public s(t tVar) {
        this.f15041a = tVar;
    }

    public final void a(Exception exc, ErrorType errorType) {
        k.f(exc, "exception");
        k.f(errorType, "errorType");
        t tVar = this.f15041a;
        tVar.getClass();
        tVar.f15044c.a(exc, errorType, tVar.f15043b.a());
    }
}
